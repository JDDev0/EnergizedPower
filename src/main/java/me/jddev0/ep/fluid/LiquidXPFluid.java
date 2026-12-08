package me.jddev0.ep.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public class LiquidXPFluid extends BaseFlowingFluid {
    public LiquidXPFluid(Properties properties, @Nullable Supplier<? extends LiquidBlock> block) {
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
        return 2;
    }

    @Override
    public int getTickDelay(LevelReader world) {
        return 10;
    }

    @Override
    public boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, FluidState other, Direction direction) {
        return direction == Direction.DOWN && !other.is(Tags.Fluids.EXPERIENCE);
    }
}
