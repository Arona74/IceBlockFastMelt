package io.arona74.iceblockfastmelt.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FrostedIceBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(FrostedIceBlock.class)
public class FrostedIceBlockMixin {
    
    /**
     * Overrides the default frosted ice melting behavior to make ice melt faster when no players are nearby.
     * When a player is within 4 blocks, ice melts at normal speed. When no player is nearby, ice melts much faster.
     * 
     * @author arona74
     * @reason Accelerate frosted ice melting when no player nearby to prevent long ice bridges
     */
    @Overwrite
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        // Get the current age of the frosted ice
        int age = state.get(FrostedIceBlock.AGE);
        
        // Check if there are any players nearby (within 4 blocks)
        boolean playerNearby = world.getPlayers().stream()
            .anyMatch(player -> player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 16); // 4^2 = 16
        
        if (playerNearby) {
            // If player is nearby, melt slowly (normal behavior)
            if (age < 3) {
                world.setBlockState(pos, state.with(FrostedIceBlock.AGE, age + 1), 2);
                world.scheduleBlockTick(pos, state.getBlock(), 60 + random.nextInt(40));
            } else {
                // Melt to water
                world.setBlockState(pos, Blocks.WATER.getDefaultState());
                world.updateNeighbor(pos, Blocks.WATER, pos);
            }
        } else {
            // If no player nearby, melt much faster
            if (age < 3) {
                world.setBlockState(pos, state.with(FrostedIceBlock.AGE, age + 1), 2);
                world.scheduleBlockTick(pos, state.getBlock(), 2 + random.nextInt(3)); // Very fast: 2-5 ticks
            } else {
                // Melt to water immediately
                world.setBlockState(pos, Blocks.WATER.getDefaultState());
                world.updateNeighbor(pos, Blocks.WATER, pos);
            }
        }
    }
}