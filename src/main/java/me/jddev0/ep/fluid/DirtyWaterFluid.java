package me.jddev0.ep.fluid;

import me.jddev0.ep.registry.tags.CommonFluidTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public class DirtyWaterFluid extends BaseFlowingFluid {
    public DirtyWaterFluid(Properties properties, @Nullable Supplier<? extends LiquidBlock> block) {
        super(properties, block);
    }

    @Override
    protected boolean canConvertToSource(ServerLevel world) {
        return false;
    }

    public int getSlopeFindDistance(LevelReader world) {
        return 4;
    }

    @Override
    protected int getDropOff(LevelReader world) {
        return 1;
    }

    @Override
    public int getTickDelay(LevelReader world) {
        return 5;
    }

    @Override
    public boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, FluidState other, Direction direction) {
        return direction == Direction.DOWN && !other.is(CommonFluidTags.DIRTY_WATER);
    }
}
