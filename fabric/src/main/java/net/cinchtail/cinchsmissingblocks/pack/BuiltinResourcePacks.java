package net.cinchtail.cinchsmissingblocks.pack;

import net.cinchtail.cinchsmissingblocks.config.ModConfigs;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.cinchtail.cinchsmissingblocks.CinchsMissingBlocks.MOD_ID;

public class BuiltinResourcePacks {

    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final String TUFF_PILLARS = "tuff_pillar_textures";
    public static final String DOUBLE_SLABS = "cinchs_double_slabs";
    public static final String CLASSIC_CALCITE = "cinchs_classic_calcite";

    public static void registerBuiltinPacks(String modId) {

        FabricLoader.getInstance().getModContainer(modId).ifPresent(container -> {

            if (ModConfigs.enableTuffBrickPillar && !ModConfigs.configMissing) {
                ResourceManagerHelper.registerBuiltinResourcePack(
                        Identifier.fromNamespaceAndPath(modId, TUFF_PILLARS),
                        container,
                        Component.literal("Cinch's Tuff Pillars"),
                        ResourcePackActivationType.ALWAYS_ENABLED
                );
            } else {
                LOGGER.info("Tuff Pillar textures disabled by config");
            }

            ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.fromNamespaceAndPath(modId, DOUBLE_SLABS),
                    container,
                    Component.literal("Cinch's Double Slabs"),
                    ModConfigs.doubleSlabsPackDefaultEnabled && !ModConfigs.configMissing
                            ? ResourcePackActivationType.DEFAULT_ENABLED
                            : ResourcePackActivationType.NORMAL
            );

            ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.fromNamespaceAndPath(modId, CLASSIC_CALCITE),
                    container,
                    Component.literal("Cinch's Classic Calcite"),
                    ResourcePackActivationType.NORMAL
            );
        });
    }
}