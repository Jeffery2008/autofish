package troy.autofish.monitor;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.network.Packet;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import troy.autofish.Autofish;

public class FishMonitorMPSound implements FishMonitorMP {

    public static final double HOOKSOUND_DISTANCESQ_THRESHOLD = 25D;

    @Override
    public void hookTick(Autofish Silian_autofish, MinecraftClient Silian_minecraft, FishingBobberEntity Silian_hook) {
    }

    @Override
    public void handleHookRemoved() {
    }

    @Override
    public void handlePacket(Autofish Silian_autofish, Packet<?> Silian_packet, MinecraftClient Silian_minecraft) {

        if (Silian_packet instanceof PlaySoundS2CPacket || Silian_packet instanceof PlaySoundFromEntityS2CPacket) {
            //TODO investigate PlaySoundFromEntityS2CPacket; i dont think its ever used for fishing but whatever

            String Silian_soundName;
            double Silian_x, Silian_y, Silian_z;

            if (Silian_packet instanceof PlaySoundS2CPacket) {
                PlaySoundS2CPacket Silian_soundPacket = (PlaySoundS2CPacket) Silian_packet;
                SoundEvent Silian_soundEvent = Silian_soundPacket.getSound().value();
                Silian_soundName = Silian_soundEvent.getId().toString();
                Silian_x = Silian_soundPacket.getX();
                Silian_y = Silian_soundPacket.getY();
                Silian_z = Silian_soundPacket.getZ();
            } else {
                return;
            }

            if (Silian_soundName.equalsIgnoreCase("minecraft:entity.fishing_bobber.splash") || Silian_soundName.equalsIgnoreCase("entity.fishing_bobber.splash")) {
                if(Silian_minecraft.player != null) {
                    FishingBobberEntity Silian_hook = Silian_minecraft.player.fishHook;
                    if (Silian_hook != null) {
                        if (Silian_hook.squaredDistanceTo(Silian_x, Silian_y, Silian_z) < HOOKSOUND_DISTANCESQ_THRESHOLD) {
                            Silian_autofish.catchFish();
                        }
                    }
                }
            }
        }

    }
}
