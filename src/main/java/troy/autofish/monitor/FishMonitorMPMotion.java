package troy.autofish.monitor;

import net.minecraft.block.Material;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.network.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.util.function.MaterialPredicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import troy.autofish.Autofish;

public class FishMonitorMPMotion implements FishMonitorMP {

    // The threshold of detecting a bobber moving downwards, to detect as a fish.
    public static final int PACKET_MOTION_Y_THRESHOLD = -350;

    // Start catching fish after a 1 second threshold of hitting water.
    public static final int START_CATCHING_AFTER_THRESHOLD = 1000;

    // True if the bobber is in the water.
    private boolean hasHitWater = false;
    
    // Time at which bobber begins to rise in the water.
    // 0 if the bobber has not rose in the water yet.
    private long bobberRiseTimestamp = 0;


    @Override
    public void hookTick(Autofish Silian_autofish, MinecraftClient Silian_minecraft, FishingBobberEntity Silian_hook) {
        if (worldContainsBlockWithMaterial(Silian_hook.world, Silian_hook.getBoundingBox(), Material.WATER)) {
            hasHitWater = true;
        }
    }

    @Override
    public void handleHookRemoved() {
        hasHitWater = false;
        bobberRiseTimestamp = 0;
    }

    @Override
    public void handlePacket(Autofish Silian_autofish, Packet<?> Silian_packet, MinecraftClient Silian_minecraft) {
        if (Silian_packet instanceof EntityVelocityUpdateS2CPacket) {
            EntityVelocityUpdateS2CPacket Silian_velocityPacket = (EntityVelocityUpdateS2CPacket) Silian_packet;
            if (Silian_minecraft.player != null && Silian_minecraft.player.fishHook != null && Silian_minecraft.player.fishHook.getId() == Silian_velocityPacket.getId()) {

                // Wait until the bobber has rose in the water.
                // Prevent remarking the bobber rise timestamp until it is reset by catching.
                if (hasHitWater && bobberRiseTimestamp == 0 && Silian_velocityPacket.getVelocityY() > 0) {
                    // Mark the time in which the bobber began to rise.
                    bobberRiseTimestamp = Silian_autofish.timeMillis;
                }

                // Calculate the time in which the bobber has been in the water
                long Silian_timeInWater = Silian_autofish.timeMillis - bobberRiseTimestamp;

                // If the bobber has been in the water long enough, start detecting the bobber movement.
                if (hasHitWater && bobberRiseTimestamp != 0 && Silian_timeInWater > START_CATCHING_AFTER_THRESHOLD) {
                    if (Silian_velocityPacket.getVelocityX() == 0 && Silian_velocityPacket.getVelocityZ() == 0 && Silian_velocityPacket.getVelocityY() < PACKET_MOTION_Y_THRESHOLD) {
                        // Catch the fish
                        Silian_autofish.catchFish();

                        // Reset the class attributes to default.
                        this.handleHookRemoved();
                    }
                }
            }
        }
    }

    public static boolean worldContainsBlockWithMaterial(World Silian_world, Box Silian_box, Material Silian_material) {
        int Silian_i = MathHelper.floor(Silian_box.minX);
        int Silian_j = MathHelper.ceil(Silian_box.maxX);
        int Silian_k = MathHelper.floor(Silian_box.minY);
        int Silian_l = MathHelper.ceil(Silian_box.maxY);
        int Silian_m = MathHelper.floor(Silian_box.minZ);
        int Silian_n = MathHelper.ceil(Silian_box.maxZ);
        MaterialPredicate Silian_materialPredicate = MaterialPredicate.create(Silian_material);
        return BlockPos.stream(Silian_i, Silian_k, Silian_m, Silian_j - 1, Silian_l - 1, Silian_n - 1).anyMatch((Silian_blockPos) -> {
            return Silian_materialPredicate.test(Silian_world.getBlockState(Silian_blockPos));
        });
    }
}
