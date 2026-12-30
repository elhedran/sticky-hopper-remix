package io.github.elhedran.stickyhopperremix.test;

import static io.github.elhedran.stickyhopperremix.test.Hoppers.NORMAL;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.STICKY;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.at;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.chest;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.expectSlots;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.expectTotal;
import static io.github.elhedran.stickyhopperremix.test.Hoppers.place;

import java.util.List;
import java.util.stream.IntStream;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

/** Everything else about the block: what can take from it, and that it is otherwise a normal hopper. */
public class BlockTest {
	private static final BlockPos HOPPER = new BlockPos(3, 3, 3);

	@GameTest(maxTicks = 300)
	public void ac2AHopperBelowPullsEveryItem(GameTestHelper helper) {
		Container below = place(helper, NORMAL, HOPPER.below(), Direction.DOWN);
		Container hopper = place(helper, STICKY, HOPPER, Direction.EAST, new ItemStack(Items.STONE, 3), new ItemStack(Items.DIRT, 1));
		helper.runAfterDelay(100, () -> {
			expectTotal(helper, hopper, 0, "sticky hopper");
			expectTotal(helper, below, 4, "hopper below");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void ac2AHopperMinecartBelowPullsEveryItem(GameTestHelper helper) {
		helper.setBlock(HOPPER.below(2), Blocks.STONE);
		helper.setBlock(HOPPER.below(), Blocks.RAIL);
		Container hopper = place(helper, STICKY, HOPPER, Direction.EAST, new ItemStack(Items.STONE, 3), new ItemStack(Items.DIRT, 1));
		Container minecart = helper.spawn(EntityTypes.HOPPER_MINECART, HOPPER.below());
		helper.runAfterDelay(100, () -> {
			expectTotal(helper, hopper, 0, "sticky hopper");
			expectTotal(helper, minecart, 4, "hopper minecart");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void ac3AnEmptySlotAcceptsAnyItem(GameTestHelper helper) {
		chest(helper, HOPPER.above(), new ItemStack(Items.DIRT, 2), new ItemStack(Items.IRON_SWORD));
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 1));
		helper.runAfterDelay(100, () -> {
			expectSlots(helper, hopper, 1, 2, 1, 0, 0);
			helper.assertTrue(hopper.getItem(1).is(Items.DIRT) && hopper.getItem(2).is(Items.IRON_SWORD), "the wrong items are in the slots");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 700)
	public void ac3TheSameItemCanTakeTwoSlotsAndKeepsOneInEach(GameTestHelper helper) {
		Container source = chest(helper, HOPPER.above(), new ItemStack(Items.STONE, 2));
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 64));
		helper.startSequence()
			.thenIdle(60)
			.thenExecute(() -> {
				expectTotal(helper, source, 0, "chest above");
				expectSlots(helper, hopper, 64, 2, 0, 0, 0);
				chest(helper, HOPPER.below());
			})
			.thenIdle(550)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 1, 1, 0, 0, 0);
				expectTotal(helper, at(helper, HOPPER.below()), 64, "chest below");
			})
			.thenSucceed();
	}

	@GameTest(maxTicks = 300)
	public void ac4FiveUnstackableItemsBlockItUntilOneIsTaken(GameTestHelper helper) {
		Container target = chest(helper, HOPPER.below());
		Container source = chest(helper, HOPPER.above(), new ItemStack(Items.STONE, 1));
		ItemStack[] swords = IntStream.range(0, 5).mapToObj(slot -> new ItemStack(Items.IRON_SWORD)).toArray(ItemStack[]::new);
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, swords);
		helper.startSequence()
			.thenIdle(100)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 1, 1, 1, 1, 1);
				expectTotal(helper, target, 0, "chest below");
				expectTotal(helper, source, 1, "chest above");
				hopper.removeItem(2, 1);
			})
			.thenIdle(40)
			.thenExecute(() -> {
				helper.assertTrue(hopper.getItem(2).is(Items.STONE), "the free slot didn't take the next item");
				expectTotal(helper, target, 0, "chest below");
			})
			.thenSucceed();
	}

	@GameTest
	public void ac5ClicksWorkAsInANormalHopper(GameTestHelper helper) {
		List<ItemStack> sticky = clickAround(helper, STICKY, HOPPER);
		List<ItemStack> normal = clickAround(helper, NORMAL, HOPPER.east(2));
		helper.assertTrue(ItemStack.listMatches(sticky, normal), "sticky: " + sticky + ", normal: " + normal);
		helper.succeed();
	}

	/** Takes the last item by clicking and by shift-clicking, puts one back, and drags across slots. */
	private static List<ItemStack> clickAround(GameTestHelper helper, Block block, BlockPos pos) {
		Container hopper = place(helper, block, pos, Direction.EAST,
			new ItemStack(Items.STONE, 1), new ItemStack(Items.DIRT, 1), new ItemStack(Items.SAND, 9));
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		AbstractContainerMenu menu = new HopperMenu(1, player.getInventory(), hopper);

		menu.clicked(0, 0, ContainerInput.PICKUP, player);
		helper.assertTrue(hopper.getItem(0).isEmpty() && menu.getCarried().is(Items.STONE), "clicking didn't take the last item");
		menu.clicked(4, 0, ContainerInput.PICKUP, player);
		menu.clicked(1, 0, ContainerInput.QUICK_MOVE, player);
		helper.assertTrue(hopper.getItem(1).isEmpty() && player.getInventory().contains(new ItemStack(Items.DIRT)), "shift-clicking didn't take the last item");

		menu.clicked(2, 0, ContainerInput.PICKUP, player);
		menu.clicked(-999, AbstractContainerMenu.getQuickcraftMask(0, 0), ContainerInput.QUICK_CRAFT, player);
		for (int slot : new int[] {0, 1, 3}) {
			menu.clicked(slot, AbstractContainerMenu.getQuickcraftMask(1, 0), ContainerInput.QUICK_CRAFT, player);
		}
		menu.clicked(-999, AbstractContainerMenu.getQuickcraftMask(2, 0), ContainerInput.QUICK_CRAFT, player);
		expectSlots(helper, hopper, 3, 3, 0, 3, 1);
		return menu.getItems().stream().map(ItemStack::copy).toList();
	}

	@GameTest
	public void ac6AComparatorReadsTheSameAsForANormalHopper(GameTestHelper helper) {
		int[][] contents = {{}, {1}, {1, 1, 1, 1, 1}, {64, 1}, {64, 64, 64, 64, 64}};
		for (int[] counts : contents) {
			ItemStack[] sticky = IntStream.of(counts).mapToObj(count -> new ItemStack(Items.STONE, count)).toArray(ItemStack[]::new);
			ItemStack[] normal = IntStream.of(counts).mapToObj(count -> new ItemStack(Items.STONE, count)).toArray(ItemStack[]::new);
			place(helper, STICKY, HOPPER, Direction.DOWN, sticky);
			place(helper, NORMAL, HOPPER.east(2), Direction.DOWN, normal);
			helper.assertValueEqual(signal(helper, HOPPER), signal(helper, HOPPER.east(2)), "signal for " + counts.length + " filled slots");
			helper.setBlock(HOPPER, Blocks.AIR);
			helper.setBlock(HOPPER.east(2), Blocks.AIR);
		}
		place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 1));
		helper.assertValueEqual(signal(helper, HOPPER), 1, "signal for one held item");
		helper.succeed();
	}

	private static int signal(GameTestHelper helper, BlockPos pos) {
		return helper.getBlockState(pos).getAnalogOutputSignal(helper.getLevel(), helper.absolutePos(pos), Direction.NORTH);
	}

	@GameTest(maxTicks = 300)
	public void ac7ARedstoneSignalLocksIt(GameTestHelper helper) {
		Container chest = chest(helper, HOPPER.below());
		helper.setBlock(HOPPER.east(), Blocks.REDSTONE_BLOCK);
		Container hopper = place(helper, STICKY, HOPPER, Direction.DOWN, new ItemStack(Items.STONE, 3));
		helper.startSequence()
			.thenIdle(60)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 3);
				helper.setBlock(HOPPER.east(), Blocks.AIR);
			})
			.thenIdle(60)
			.thenExecute(() -> {
				expectSlots(helper, hopper, 1);
				expectTotal(helper, chest, 2, "chest");
			})
			.thenSucceed();
	}

	@GameTest
	public void ac7RedstoneDustStaysOnTop(GameTestHelper helper) {
		place(helper, STICKY, HOPPER, Direction.DOWN);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.placeAt(player, new ItemStack(Items.REDSTONE), HOPPER, Direction.UP);
		// A change next to the dust makes it check again whether it can stay.
		helper.setBlock(HOPPER.east(), Blocks.STONE);
		helper.runAfterDelay(5, () -> {
			helper.assertBlockPresent(Blocks.REDSTONE_WIRE, HOPPER.above());
			helper.succeed();
		});
	}

	@GameTest
	public void ac9APickaxeMinesItAndItDropsEverything(GameTestHelper helper) {
		place(helper, NORMAL, HOPPER.east(2), Direction.EAST);
		place(helper, STICKY, HOPPER, Direction.EAST, new ItemStack(Items.STONE, 1), new ItemStack(Items.DIRT, 5));
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.gameMode.changeGameModeForPlayer(GameType.SURVIVAL);
		for (ItemStack tool : List.of(ItemStack.EMPTY, new ItemStack(Items.IRON_PICKAXE))) {
			player.setItemInHand(InteractionHand.MAIN_HAND, tool);
			helper.assertValueEqual(mining(helper, player, HOPPER), mining(helper, player, HOPPER.east(2)), "mining speed with " + tool);
		}
		BlockPos pos = helper.absolutePos(HOPPER);
		player.setPos(pos.getX() + 0.5, pos.getY() + 3, pos.getZ() + 0.5);
		helper.assertTrue(player.gameMode.destroyBlock(pos), "it couldn't be mined");
		helper.assertItemEntityCountIs(StickyHopperRemix.STICKY_HOPPER_ITEM, HOPPER, 2, 1);
		helper.assertItemEntityCountIs(Items.STONE, HOPPER, 2, 1);
		helper.assertItemEntityCountIs(Items.DIRT, HOPPER, 2, 5);
		player.discard();
		helper.succeed();
	}

	private static float mining(GameTestHelper helper, Player player, BlockPos pos) {
		return helper.getBlockState(pos).getDestroyProgress(player, helper.getLevel(), helper.absolutePos(pos));
	}

	/** The single player test saves and reopens a whole world. This one also runs on a server. */
	@GameTest
	public void ac10ItKeepsItsContentsWhenSavedAndLoaded(GameTestHelper helper) {
		place(helper, STICKY, HOPPER, Direction.EAST, new ItemStack(Items.STONE, 1), ItemStack.EMPTY, new ItemStack(Items.DIRT, 7));
		var registries = helper.getLevel().registryAccess();
		BlockPos pos = helper.absolutePos(HOPPER);
		BlockState state = helper.getBlockState(HOPPER);
		BlockEntity loaded = BlockEntity.loadStatic(pos, state, helper.getLevel().getBlockEntity(pos).saveWithFullMetadata(registries), registries);
		expectSlots(helper, (Container) loaded, 1, 0, 7, 0, 0);
		helper.succeed();
	}

	@GameTest
	public void ac11ASlimeballAboveAHopperCraftsOne(GameTestHelper helper) {
		ItemStack slime = new ItemStack(Items.SLIME_BALL);
		ItemStack hopper = new ItemStack(Items.HOPPER);
		ItemStack result = craft(helper, slime, hopper);
		helper.assertTrue(result.is(StickyHopperRemix.STICKY_HOPPER_ITEM) && result.getCount() == 1, "it crafted " + result);
		helper.assertTrue(craft(helper, hopper, slime).isEmpty(), "it also crafts upside down");
		helper.succeed();
	}

	private static ItemStack craft(GameTestHelper helper, ItemStack top, ItemStack bottom) {
		CraftingInput input = CraftingInput.of(1, 2, List.of(top, bottom));
		return helper.getLevel().recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
			.map(recipe -> recipe.value().assemble(input)).orElse(ItemStack.EMPTY);
	}

	/** The single player test checks the block's name, because only the client has the words for it. */
	@GameTest
	public void ac15TheModNameAndBlockIdAreRight(GameTestHelper helper) {
		String name = FabricLoader.getInstance().getModContainer(StickyHopperRemix.MOD_ID).orElseThrow().getMetadata().getName();
		helper.assertValueEqual(name, "Sticky Hopper Remix", "mod name");
		String id = "sticky_hopper_remix:sticky_hopper";
		helper.assertValueEqual(BuiltInRegistries.BLOCK.getKey(STICKY).toString(), id, "block id");
		helper.assertValueEqual(BuiltInRegistries.ITEM.getKey(StickyHopperRemix.STICKY_HOPPER_ITEM).toString(), id, "item id");
		helper.assertTrue(STICKY.defaultBlockState().getValue(HopperBlock.ENABLED), "it starts locked");
		helper.succeed();
	}
}
