package net.thenekitlite.eimod.item.custom;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.thenekitlite.eimod.EImod;
//import net.thenekitlite.eimod.block.EIBlocks;
import net.thenekitlite.eimod.item.EIItems;

public class EICreativeModTabs {
    public static final DeferredRegister<CreativeModeTab>  CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EImod.MOD_ID);


    public static RegistryObject<CreativeModeTab> EI_ACCESSORIES_TAB = CREATIVE_MODE_TABS.register("ei_accessories_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(EIItems.DIAMOND_EARINGS.get()))
                    .title(Component.translatable("creativetab.ei_accessories_tab"))
                    .displayItems((pParameters, pOutput) -> {


                        //Accessories
                        pOutput.accept(EIItems.DIAMOND_EARINGS.get());
                        pOutput.accept(EIItems.DIAMOND_PEDANT.get());
                        pOutput.accept(EIItems.EMERALD_EARINGS.get());
                        pOutput.accept(EIItems.EMERALD_PEDANT.get());
                        pOutput.accept(EIItems.RUBY_EARINGS.get());
                        pOutput.accept(EIItems.RUBY_PEDANT.get());
                        pOutput.accept(EIItems.SAPPHIRE_EARINGS.get());
                        pOutput.accept(EIItems.SAPPHIRE_PEDANT.get());

                    })
                    .build());
/*
    public static RegistryObject<CreativeModeTab> EI_BLOCKS_TAB = CREATIVE_MODE_TABS.register ("ei_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(EIBlocks.ALUMINIUM_BLOCK.get()))
                    .title(Component.translatable("creativetab.ei_blocks_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        //Blocks
                        pOutput.accept(EIBlocks.ALUMINIUM_BLOCK.get());


                    })
                    .build());

*/


    public static RegistryObject<CreativeModeTab> EI_INGREDIENTS_TAB = CREATIVE_MODE_TABS.register("ei_ingredients_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(EIItems.RUBY.get()))
                    .title(Component.translatable("creativetab.ei_ingredients_tab"))
                    .displayItems((pParameters, pOutput) -> {


                        //Ingots
                        pOutput.accept(EIItems.ALUMINIUM_INGOT.get());
                        pOutput.accept(EIItems.BRONZE_INGOT.get());
                        pOutput.accept(EIItems.PLATINUM_INGOT.get());
                        pOutput.accept(EIItems.SILVER_INGOT.get());
                        pOutput.accept(EIItems.STEEL_INGOT.get());
                        pOutput.accept(EIItems.TIN_INGOT.get());
                        pOutput.accept(EIItems.TITANIUM_INGOT.get());


                        //Minerals
                        pOutput.accept(EIItems.COKE_COAL.get());
                        pOutput.accept(EIItems.RUBY.get());
                        pOutput.accept(EIItems.SAPPHIRE.get());


                        //Raw minerals
                        pOutput.accept(EIItems.RAW_ALUMINIUM.get());
                        pOutput.accept(EIItems.RAW_DIAMOND.get());
                        pOutput.accept(EIItems.RAW_EMERALD.get());
                        pOutput.accept(EIItems.RAW_PLATINUM.get());
                        pOutput.accept(EIItems.RAW_RUBY.get());
                        pOutput.accept(EIItems.RAW_SAPPHIRE.get());
                        pOutput.accept(EIItems.RAW_SILVER.get());

                    })
                    .build());

    public static RegistryObject<CreativeModeTab> EI_ENERGETICS_TAB = CREATIVE_MODE_TABS.register("ei_energetics_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(EIItems.ENERGY_CRYSTAL.get()))
                    .title(Component.translatable("creativetab.ei_energetics_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        //Energy capacitors
                        pOutput.accept(EIItems.ENERGY_CRYSTAL.get());

                    })
                    .build());

    public static RegistryObject<CreativeModeTab> EI_TOOLS_TAB = CREATIVE_MODE_TABS.register("ei_tools_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(EIItems.IRON_PAXEL.get()))
                    .title(Component.translatable("creativetab.ei_tools_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        //Vanilla tools type
                        pOutput.accept(EIItems.BRONZE_AXE.get());
                        pOutput.accept(EIItems.BRONZE_HOE.get());
                        pOutput.accept(EIItems.BRONZE_PAXEL.get());
                        pOutput.accept(EIItems.BRONZE_PICKAXE.get());
                        pOutput.accept(EIItems.BRONZE_SHOVEL.get());
                        pOutput.accept(EIItems.BRONZE_SWORD.get());
                        pOutput.accept(EIItems.DIAMOND_PAXEL.get());
                        pOutput.accept(EIItems.ENHANCED_BOW.get());
                        pOutput.accept(EIItems.GOLDEN_PAXEL.get());
                        pOutput.accept(EIItems.IRON_PAXEL.get());
                        pOutput.accept(EIItems.NETHERITE_PAXEL.get());
                        pOutput.accept(EIItems.STEEL_AXE.get());
                        pOutput.accept(EIItems.STEEL_HOE.get());
                        pOutput.accept(EIItems.STEEL_PAXEL.get());
                        pOutput.accept(EIItems.STEEL_PICKAXE.get());
                        pOutput.accept(EIItems.STEEL_SHOVEL.get());
                        pOutput.accept(EIItems.STEEL_SWORD.get());
                        pOutput.accept(EIItems.TITANIUM_AXE.get());
                        pOutput.accept(EIItems.TITANIUM_HOE.get());
                        pOutput.accept(EIItems.TITANIUM_PAXEL.get());
                        pOutput.accept(EIItems.TITANIUM_PICKAXE.get());
                        pOutput.accept(EIItems.TITANIUM_SHOVEL.get());
                        pOutput.accept(EIItems.TITANIUM_SWORD.get());

                        pOutput.accept(EIItems.CRASHER_BOWL.get());


                        //Energy powered tools type


                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
