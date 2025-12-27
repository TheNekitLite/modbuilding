package net.thenekitlite.eimod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.thenekitlite.eimod.EImod;


public class EIItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EImod.MOD_ID);


    //Accessories
    public static final RegistryObject<Item> DIAMOND_EARINGS = ITEMS.register("diamond_earings",
    ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DIAMOND_PEDANT = ITEMS.register("diamond_pedant",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> EMERALD_EARINGS = ITEMS.register("emerald_earings",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> EMERALD_PEDANT = ITEMS.register("emerald_pedant",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RUBY_EARINGS = ITEMS.register("ruby_earings",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RUBY_PEDANT = ITEMS.register("ruby_pedant",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SAPPHIRE_EARINGS = ITEMS.register("sapphire_earings",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SAPPHIRE_PEDANT = ITEMS.register("sapphire_pedant",
            ()-> new Item(new Item.Properties()));

    //Energy things
    public static final RegistryObject<Item> ENERGY_CRYSTAL = ITEMS.register("energy_crystal",
            ()-> new Item(new Item.Properties()));


    // Ingots
    public static final RegistryObject<Item> ALUMINIUM_INGOT = ITEMS.register("aluminium_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_INGOT = ITEMS.register("bronze_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PLATINUM_INGOT = ITEMS.register("platinum_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SILVER_INGOT = ITEMS.register("silver_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_INGOT = ITEMS.register("steel_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TIN_INGOT = ITEMS.register("tin_ingot",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_INGOT = ITEMS.register("titanium_ingot",
            ()-> new Item(new Item.Properties()));


    //Minerals
    public static final RegistryObject<Item> COKE_COAL = ITEMS.register("coke_coal",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RUBY = ITEMS.register("ruby",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SAPPHIRE = ITEMS.register("sapphire",
            ()-> new Item(new Item.Properties()));


    //Raw minerals
    public static final RegistryObject<Item> RAW_ALUMINIUM = ITEMS.register("raw_aluminium",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_DIAMOND = ITEMS.register("raw_diamond",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_EMERALD = ITEMS.register("raw_emerald",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_PLATINUM = ITEMS.register("raw_platinum",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_RUBY = ITEMS.register("raw_ruby",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_SAPPHIRE = ITEMS.register("raw_sapphire",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_SILVER = ITEMS.register("raw_silver",
            ()-> new Item(new Item.Properties()));

    //Vanilla tools type
    public static final RegistryObject<Item> BRONZE_AXE = ITEMS.register("bronze_axe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_HOE = ITEMS.register("bronze_hoe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_PAXEL = ITEMS.register("bronze_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_PICKAXE = ITEMS.register("bronze_pickaxe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_SHOVEL = ITEMS.register("bronze_shovel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BRONZE_SWORD = ITEMS.register("bronze_sword",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DIAMOND_PAXEL = ITEMS.register("diamond_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENHANCED_BOW = ITEMS.register("enhanced_bow",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GOLDEN_PAXEL = ITEMS.register("golden_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> IRON_PAXEL = ITEMS.register("iron_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> NETHERITE_PAXEL = ITEMS.register("netherite_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_AXE = ITEMS.register("steel_axe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_HOE = ITEMS.register("steel_hoe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_PAXEL = ITEMS.register("steel_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_PICKAXE = ITEMS.register("steel_pickaxe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_SHOVEL = ITEMS.register("steel_shovel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STEEL_SWORD = ITEMS.register("steel_sword",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_AXE = ITEMS.register("titanium_axe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_HOE = ITEMS.register("titanium_hoe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_PAXEL = ITEMS.register("titanium_paxel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_PICKAXE = ITEMS.register("titanium_pickaxe",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_SHOVEL = ITEMS.register("titanium_shovel",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANIUM_SWORD = ITEMS.register("titanium_sword",
            ()-> new Item(new Item.Properties()));



    public static final RegistryObject<Item> CRASHER_BOWL = ITEMS.register("crasher_bowl",
            ()-> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);

    }

}
