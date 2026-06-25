/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.daystilldeath.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.mcreator.daystilldeath.item.TeddyBearItem;
import net.mcreator.daystilldeath.DaystilldeathMod;

public class DaystilldeathModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, DaystilldeathMod.MODID);
	public static final RegistryObject<Item> TEDDY_BEAR;
	static {
		TEDDY_BEAR = REGISTRY.register("teddy_bear", TeddyBearItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}