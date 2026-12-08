package me.jddev0.ep.mixin.dispenser;

import com.llamalad7.mixinextras.sugar.Local;
import me.jddev0.ep.item.EPItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.ShearDispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShearDispenseBehavior.class)
public abstract class ShearDispenseBehaviorMixin {
    @Inject(method = "execute", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/core/dispenser/ShearDispenseBehavior;tryShearBeehive(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;)Z"),
            cancellable = true)
    private void injectExecute(final BlockSource source, final ItemStack dispensed,
                               CallbackInfoReturnable<DispenseBehavior.DispenseResult> cir,
                               @Local final ServerLevel level, @Local final BlockPos pos) {
        if(tryCraftCableInsulator(level, pos)) {
            dispensed.hurtAndBreak(1, level, null, itemStack -> {});
            cir.setReturnValue(DispenseBehavior.DispenseResult.success(dispensed));
        }
    }

    private static boolean tryCraftCableInsulator(ServerLevel level, BlockPos blockPos) {
        BlockState blockstate = level.getBlockState(blockPos);
        if(blockstate.is(BlockTags.WOOL)) {
            level.destroyBlock(blockPos, false, null);

            ItemEntity itemEntity = new ItemEntity(level, blockPos.getX() + .5, blockPos.getY() + .5, blockPos.getZ() + .5,
                    new ItemStack(EPItems.CABLE_INSULATOR.get(), 18), 0, 0, 0);
            itemEntity.setPickUpDelay(20);
            level.addFreshEntity(itemEntity);

            level.playSound(null, blockPos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.f, 1.f);

            return true;
        }

        return false;
    }
}
