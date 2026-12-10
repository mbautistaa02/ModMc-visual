
package com.example.entity;

import com.example.sound.ModSounds;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import com.example.sound.ModSounds;

import static net.fabricmc.fabric.api.networking.v1.PlayerLookup.level;
import static net.minecraft.world.level.block.entity.BeaconBlockEntity.playSound;

public class TanquetaSpawner {

    private static int ticks = 0;

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {

            ticks++;
            if (ticks < 10) return;
            ticks = 0;

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                Level level = player.level();
                BlockPos center = player.blockPosition();

                for (BlockPos pos : BlockPos.betweenClosed(
                        center.offset(-4, -3, -4),
                        center.offset(4, 4, 4)
                )) {
                    if (level.getBlockState(pos).is(Blocks.CARVED_PUMPKIN)) {
                        trySpawn(level, pos);
                    }
                }
            }
        });
    }

    public static void trySpawn(Level level, BlockPos pumpkinPos) {

        if (level.isClientSide()) return;

        BlockPos redstonePos = pumpkinPos.below();
        BlockPos ironPos = redstonePos.below();

        boolean valid =
                level.getBlockState(pumpkinPos).is(Blocks.CARVED_PUMPKIN) &&
                        level.getBlockState(redstonePos).is(Blocks.REDSTONE_BLOCK) &&
                        level.getBlockState(ironPos).is(Blocks.IRON_BLOCK);

        if (!valid) return;

        TanquetaEntity tanqueta = new TanquetaEntity(
                ModEntities.TANQUETA,
                level
        );

        tanqueta.setPos(
                ironPos.getX() + 0.5,
                ironPos.getY() + 1.0,
                ironPos.getZ() + 0.5
        );

        level.addFreshEntity(tanqueta);

        level.playSound(
                null,
                pumpkinPos,
                ModSounds.TROPEL_ALARM,
                SoundSource.BLOCKS,
                1.0F,
                1.0F
        );

        level.removeBlock(pumpkinPos, false);
        level.removeBlock(redstonePos, false);
        level.removeBlock(ironPos, false);
    }

}
