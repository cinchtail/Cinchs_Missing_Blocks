package net.cinchtail.cinchsmissingblocks.item;

import net.cinchtail.cinchsmissingblocks.CinchsMissingBlocksFabric;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static net.cinchtail.cinchsmissingblocks.CinchsMissingBlocksFabric.MOD_ID;

public class ModItems {

    public static final Item RED_NETHER_BRICK = registerItem("red_nether_brick", new Item(new Item.Settings()));
    public static final Item BLUE_NETHER_BRICK = registerItem("blue_nether_brick", new Item(new Item.Settings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(CinchsMissingBlocksFabric.MOD_ID, name), item);
    }
    public static void registerModItems() {
        CinchsMissingBlocksFabric.LOGGER.info("Registering ModItems for " + MOD_ID);
    }
}