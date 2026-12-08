package me.jddev0.ep.item;

import me.jddev0.ep.entity.AbstractMinecartBatteryBox;
import me.jddev0.ep.util.EnergyUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.function.Consumer;

public abstract class AbstractBatteryBoxMinecartItem<T extends AbstractMinecartBatteryBox> extends Item {
    private final int capacity;
    private final int maxTransfer;

    public AbstractBatteryBoxMinecartItem(Properties properties, int capacity, int maxTransfer) {
        super(properties);

        this.capacity = capacity;
        this.maxTransfer = maxTransfer;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> components, TooltipFlag tooltipFlag) {
        if(Minecraft.getInstance().hasShiftDown()) {
            components.accept(Component.translatable("tooltip.energizedpower.capacity.txt",
                            EnergyUtils.getEnergyWithPrefix(capacity)).
                    withStyle(ChatFormatting.GRAY));
            components.accept(Component.translatable("tooltip.energizedpower.transfer_rate.txt",
                            EnergyUtils.getEnergyWithPrefix(maxTransfer)).
                    withStyle(ChatFormatting.GRAY));
        }else {
            components.accept(Component.translatable("tooltip.energizedpower.shift_details.txt").withStyle(ChatFormatting.YELLOW));
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        Level level = useOnContext.getLevel();
        BlockPos blockPos = useOnContext.getClickedPos();
        BlockState blockState = level.getBlockState(blockPos);
        if(!blockState.is(BlockTags.RAILS))
            return InteractionResult.FAIL;

        ItemStack itemStack = useOnContext.getItemInHand();
        if(!level.isClientSide()) {
            RailShape railShape = blockState.getBlock() instanceof BaseRailBlock?
                    ((BaseRailBlock)blockState.getBlock()).getRailDirection(blockState, level, blockPos, null):
                    RailShape.NORTH_SOUTH;
            double yOffset = railShape.isSlope()?.5:0.;

            T minecartBatteryBox = crateMinecartEntity(level, blockPos.getX() + .5, blockPos.getY() + .0625 + yOffset, blockPos.getZ() + .5);
            if(itemStack.has(DataComponents.CUSTOM_NAME))
                minecartBatteryBox.setCustomName(itemStack.getHoverName());

            level.addFreshEntity(minecartBatteryBox);
            level.gameEvent(GameEvent.ENTITY_PLACE, blockPos, GameEvent.Context.of(useOnContext.getPlayer(),
                    level.getBlockState(blockPos.below())));
        }

        itemStack.shrink(1);
        return level.isClientSide()?InteractionResult.SUCCESS:InteractionResult.SUCCESS_SERVER;
    }

    protected abstract T crateMinecartEntity(Level level, double x, double y, double z);
}
