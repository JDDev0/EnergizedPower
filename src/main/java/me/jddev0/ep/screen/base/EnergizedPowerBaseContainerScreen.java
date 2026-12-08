package me.jddev0.ep.screen.base;

import com.mojang.blaze3d.platform.InputConstants;
import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.client.rendering.FluidTankRenderState;
import me.jddev0.ep.networking.ModMessages;
import me.jddev0.ep.networking.packet.InsertExtractFluidFromFluidMeterC2SPacket;
import me.jddev0.ep.util.CapabilityUtil;
import me.jddev0.ep.util.FluidRenderUtils;
import me.jddev0.ep.util.FluidUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureHandle;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import org.joml.Matrix3x2f;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class EnergizedPowerBaseContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {
    protected final Identifier MACHINE_SPRITES_TEXTURE = EPAPI.id("textures/gui/container/sprites/machine_sprites.png");

    public EnergizedPowerBaseContainerScreen(T menu, Inventory inventory, Component titleComponent) {
        super(menu, inventory, titleComponent);
    }

    public EnergizedPowerBaseContainerScreen(T menu, Inventory inventory, Component titleComponent,
                                             int imageWidth, int imageHeight) {
        super(menu, inventory, titleComponent, imageWidth, imageHeight);
    }

    @Override
    public final void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        extractTooltip(graphics, graphics.mouseX(), graphics.mouseY());
    }

    /**
     * Compatibility method to match 26.3.x and lower
     */
    protected void extractTooltip(GuiGraphicsExtractor drawContext, int mouseX, int mouseY) {}

    @Override
    public final void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);

        extractBackground(graphics, graphics.mouseX(), graphics.mouseY(), graphics.partialTicks());
    }

    /**
     * Compatibility method to match 26.3.x and lower
     */
    protected void extractBackground(GuiGraphicsExtractor drawContext, int mouseX, int mouseY, float partialTicks) {}

    protected void renderFluidMeterContent(GuiGraphicsExtractor guiGraphics, FluidStack fluidStack, int tankCapacity, int x, int y,
                                         int w, int h) {
        guiGraphics.pose().pushMatrix();

        guiGraphics.pose().translate(x, y);

        renderFluidStack(guiGraphics, fluidStack, tankCapacity, w, h);

        guiGraphics.pose().popMatrix();
    }

    private void renderFluidStack(GuiGraphicsExtractor guiGraphics, FluidStack fluidStack, int tankCapacity, int w, int h) {
        if(fluidStack.isEmpty())
            return;

        Fluid fluid = fluidStack.getFluid();
        TextureAtlasSprite stillFluidSprite = FluidRenderUtils.getStillSprite(fluidStack);

        int fluidColorTint = FluidRenderUtils.getTintColor(fluidStack);

        int fluidMeterPos = tankCapacity == -1 || (fluidStack.getAmount() > 0 && fluidStack.getAmount() == tankCapacity)?
                0:(h - ((fluidStack.getAmount() <= 0 || tankCapacity == 0)?0:
                (Math.min(fluidStack.getAmount(), tankCapacity - 1) * h / tankCapacity + 1)));

        for(int yOffset = h;yOffset > fluidMeterPos;yOffset -= 16) {
            for(int xOffset = 0;xOffset < w;xOffset += 16) {
                int width = Math.min(w - xOffset, 16);
                int height = Math.min(yOffset - fluidMeterPos, 16);

                float u0 = stillFluidSprite.getU0();
                float u1 = stillFluidSprite.getU1();
                float v0 = stillFluidSprite.getV0();
                float v1 = stillFluidSprite.getV1();
                u1 = u1 - ((16 - width) / 16.f * (u1 - u0));
                v0 = v0 - ((16 - height) / 16.f * (v0 - v1));

                TextureHandle abstractTexture = this.minecraft.getTextureManager().getTexture(stillFluidSprite.atlasLocation());
                guiGraphics.guiRenderState.addGuiElement(new FluidTankRenderState(
                        GuiPipeline.TEXTURED, TextureSetup.singleTexture(abstractTexture.textureView(), abstractTexture.sampler()),
                        new Matrix3x2f(guiGraphics.pose()),
                        xOffset, yOffset, width, height,
                        u0, u1, v0, v1, fluidColorTint,
                        guiGraphics.scissorStack.peek()
                ));
            }
        }
    }

    protected void renderFluidMeterContentTooltip(GuiGraphicsExtractor guiGraphics, FluidStack fluid, int tankCapacity, int mouseX, int mouseY) {
        boolean fluidEmpty = fluid.isEmpty();

        int fluidAmount = fluidEmpty?0:fluid.getAmount();

        List<Component> tooltipComponents = new ArrayList<>(3);

        Component tooltipComponent = Component.translatable("tooltip.energizedpower.fluid_meter.content_amount.txt",
                FluidUtils.getFluidAmountWithPrefix(fluidAmount), FluidUtils.getFluidAmountWithPrefix(tankCapacity));

        if(!fluidEmpty) {
            tooltipComponent = Component.translatable(fluid.getDescriptionId()).append(" ").
                    append(tooltipComponent);
        }

        tooltipComponents.add(tooltipComponent);

        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.energizedpower.fluid_meter.insert_fluid.txt").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        tooltipComponents.add(Component.translatable("tooltip.energizedpower.fluid_meter.extract_fluid.txt").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));

        guiGraphics.setTooltipForNextFrame(font, tooltipComponents, Optional.empty(), mouseX, mouseY);
    }

    protected boolean handleFluidMeterClick(BlockPos blockPos, int tank, int mouseButton) {
        ItemStack carriedItemStack = menu.getCarried();

        ResourceHandler<FluidResource> fluidStorage = CapabilityUtil.getItemCapabilityReadOnly(Capabilities.Fluid.ITEM, carriedItemStack);
        if(fluidStorage != null && fluidStorage.size() > 0) {
            boolean insertExtract;
            if(mouseButton == InputConstants.MOUSE_BUTTON_LEFT) {
                insertExtract = true;
            }else if(mouseButton == InputConstants.MOUSE_BUTTON_RIGHT) {
                insertExtract = false;
            }else {
                return false;
            }

            ModMessages.sendToServer(new InsertExtractFluidFromFluidMeterC2SPacket(blockPos, tank, insertExtract));
            return true;
        }

        return false;
    }
}
