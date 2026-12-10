package com.example.sound;

import com.example.VisualMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final SoundEvent GAS_EXPLODE = registerSoundEvent("gas_explode");

    public static final SoundEvent TROPEL_ALARM = registerSoundEvent("tropel_alarm");

    public static final SoundEvent SMAD_APPEARS = registerSoundEvent("smad_appears");

    public static final SoundEvent SMAD_DIES = registerSoundEvent("smad_dies");

    public static final SoundEvent TANK_HIT = registerSoundEvent("tank_hit");

    public static final SoundEvent SMAD_TALKS = registerSoundEvent("smad_talks");

    public static final SoundEvent TANK_DIES = registerSoundEvent("tank_dies");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(VisualMod.MOD_ID, name);

        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    public static void initialize() {
    }
}