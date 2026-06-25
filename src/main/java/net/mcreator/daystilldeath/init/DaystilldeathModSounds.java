/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.daystilldeath.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.daystilldeath.DaystilldeathMod;

public class DaystilldeathModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DaystilldeathMod.MODID);
	public static final RegistryObject<SoundEvent> VOICE1 = REGISTRY.register("voice1", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("daystilldeath", "voice1")));
	public static final RegistryObject<SoundEvent> VOICE2 = REGISTRY.register("voice2", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("daystilldeath", "voice2")));
	public static final RegistryObject<SoundEvent> VOICE3 = REGISTRY.register("voice3", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("daystilldeath", "voice3")));
	public static final RegistryObject<SoundEvent> VOICE4 = REGISTRY.register("voice4", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("daystilldeath", "voice4")));
	public static final RegistryObject<SoundEvent> VOICE5 = REGISTRY.register("voice5", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("daystilldeath", "voice5")));
}