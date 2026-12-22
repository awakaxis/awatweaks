package net.awakaxis.awatweaks;

import net.awakaxis.awatweaks.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class AwaTweaks {

    public static final TagKey<Block> C_ORES = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "ores"));
    public static final TagKey<Biome> FREEZE_BIOMES = TagKey.create(Registries.BIOME, id("freeze_biomes"));
    public static final TagKey<Biome> NO_FREEZE_PRECIPITATION = TagKey.create(Registries.BIOME, id("no_freeze_precipitation"));

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.ID, path);
    }

    public static void init() {
        Constants.LOGGER.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
    }
}