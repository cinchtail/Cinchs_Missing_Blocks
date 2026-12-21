package net.cinchtail.cinchsmissingblocks.pack;

import net.cinchtail.cinchsmissingblocks.config.ModConfigs;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.cinchtail.cinchsmissingblocks.CinchsMissingBlocksNeoForge.MOD_ID;

public final class ModBuiltinPacks {
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private ModBuiltinPacks() {}

    public static void register(AddPackFindersEvent event, String modId) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            if (ModConfigs.enableTuffBrickPillar && !ModConfigs.configMissing) {
                addPack(event, modId, "tuff_pillar_textures", PackType.CLIENT_RESOURCES,
                        "Tuff Pillar Textures", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Tuff Pillar textures disabled by config");
            }

            addPack(event, modId, "cinchs_double_slabs", PackType.CLIENT_RESOURCES,
                    "Cinch's Double Slabs",
                    ModConfigs.doubleSlabsPackDefaultEnabled && !ModConfigs.configMissing
                            ? PackSource.DEFAULT
                            : PackSource.BUILT_IN,
                    false);

            addPack(event, modId, "cinchs_classic_calcite", PackType.CLIENT_RESOURCES,
                    "Cinch's Classic Calcite",
                    PackSource.DEFAULT, false);
        }

        if (event.getPackType() == PackType.SERVER_DATA) {
            if (ModConfigs.enableTuffBrickPillar && !ModConfigs.configMissing) {
                addPack(event, modId, "tuff_pillar_recipes", PackType.SERVER_DATA,
                        "Tuff Pillar Recipes", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Tuff Pillar recipes disabled by config");
            }

            if (ModConfigs.enableReworkedDeepslateRecipes || ModConfigs.configMissing) {
                addPack(event, modId, "reworked_deepslate_recipes", PackType.SERVER_DATA,
                        "Reworked Deepslate Recipes", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Reworked deepslate recipes disabled by config");
            }

            if (ModConfigs.enableCorrectedCobbledDrops && !ModConfigs.configMissing) {
                addPack(event, modId, "corrected_cobbled_drops", PackType.SERVER_DATA,
                        "Corrected Cobbled Drops", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Corrected Cobble Drops loot tables disabled by config");
            }

            if (ModConfigs.enableTerracottaVariants || ModConfigs.configMissing) {
                addPack(event, modId, "terracotta_variants_recipes", PackType.SERVER_DATA,
                        "Terracotta Variants Recipes", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Terracotta variants disabled by config (Recipes)");
            }

            if (ModConfigs.enableConcreteWalls || ModConfigs.configMissing) {
                addPack(event, modId, "concrete_walls_recipes", PackType.SERVER_DATA,
                        "Concrete Walls Recipes", PackSource.BUILT_IN, true);
            } else {
                LOGGER.info("Concrete walls disabled by config (Recipes)");
            }
        }
    }

    private static void addPack(AddPackFindersEvent event, String modId, String folder, PackType type,
                                String displayName, PackSource source, boolean alwaysActive) {
        event.addPackFinders(
                Identifier.fromNamespaceAndPath(modId, "resourcepacks/" + folder),
                type,
                Component.literal(displayName),
                source,
                alwaysActive,
                Pack.Position.TOP
        );
    }
}