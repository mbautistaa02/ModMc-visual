package com.example;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import com.example.entity.ModEntities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.level.block.Blocks;
import com.example.entity.TanquetaSpawner;
import com.example.sound.ModSounds;


public class VisualMod implements ModInitializer {
	public static final String MOD_ID = "visualmod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModItems.initialize();
		ModEntities.initialize();
		ModSounds.initialize();

		TanquetaSpawner.register();
		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
