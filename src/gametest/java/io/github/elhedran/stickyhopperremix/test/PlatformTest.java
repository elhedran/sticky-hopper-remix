package io.github.elhedran.stickyhopperremix.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.gametest.framework.GameTestHelper;

import io.github.elhedran.stickyhopperremix.StickyHopperRemix;

public class PlatformTest {
	private static final FabricLoader LOADER = FabricLoader.getInstance();

	@GameTest
	public void ac16RunsOnFabricForMinecraft26_4_1(GameTestHelper helper) {
		check(LOADER.isModLoaded(StickyHopperRemix.MOD_ID), "the mod isn't loaded");
		String minecraft = LOADER.getModContainer("minecraft").orElseThrow().getMetadata().getVersion().getFriendlyString();
		check(minecraft.equals("26.4.1"), "this is Minecraft " + minecraft);
		helper.succeed();
	}

	@GameTest
	public void ac17LithiumIsInstalledOnlyWhenExpected(GameTestHelper helper) {
		boolean expected = Boolean.getBoolean("sticky_hopper_remix.expectLithium");
		check(LOADER.isModLoaded("lithium") == expected, "expected Lithium installed: " + expected);
		helper.succeed();
	}

	private static void check(boolean passed, String problem) {
		if (!passed) {
			throw new AssertionError(problem);
		}
	}
}
