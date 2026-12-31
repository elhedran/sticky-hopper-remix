package io.github.elhedran.stickyhopperremix;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class StickyHopperRemix implements ModInitializer {
	public static final String MOD_ID = "sticky_hopper_remix";

	private static final Identifier STICKY_HOPPER_ID = Identifier.fromNamespaceAndPath(MOD_ID, "sticky_hopper");
	private static final ResourceKey<Block> BLOCK_KEY = ResourceKey.create(Registries.BLOCK, STICKY_HOPPER_ID);
	private static final ResourceKey<Item> ITEM_KEY = ResourceKey.create(Registries.ITEM, STICKY_HOPPER_ID);

	/** A vanilla hopper block. Only {@link StickyRule} makes it behave differently. */
	public static final Block STICKY_HOPPER = Registry.register(
		BuiltInRegistries.BLOCK, BLOCK_KEY, new HopperBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HOPPER).setId(BLOCK_KEY))
	);
	public static final Item STICKY_HOPPER_ITEM = Registry.register(
		BuiltInRegistries.ITEM,
		ITEM_KEY,
		new BlockItem(
			STICKY_HOPPER, new Item.Properties().setId(ITEM_KEY).useBlockDescriptionPrefix().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
		)
	);

	@Override
	public void onInitialize() {
		// It keeps its items in a vanilla hopper block entity, so whatever works with hoppers works with it.
		BlockEntityTypes.HOPPER.addValidBlock(STICKY_HOPPER);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(output -> output.insertAfter(Items.HOPPER, STICKY_HOPPER_ITEM));
		addLargerArt();
	}

	/** Lists the larger sizes of the slime art in the game's resource pack menu, switched off. */
	private static void addLargerArt() {
		var mod = FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow();
		for (int size : new int[] {32, 64, 128}) {
			Identifier pack = Identifier.fromNamespaceAndPath(MOD_ID, "slime_" + size);
			ResourceLoader.registerBuiltinPack(pack, mod, Component.translatable(pack.toLanguageKey("resourcePack", "name")), PackActivationType.NORMAL);
		}
	}
}
