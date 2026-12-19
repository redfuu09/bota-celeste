package com.redfu.botaceleste;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;

import java.util.Map;

public class BotaCelesteMod implements ModInitializer {
    public static final String MOD_ID = "bota_celeste";

    private static final ResourceKey<EquipmentAsset> CELESTIAL_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MOD_ID, "celestial"));

    private static final ArmorMaterial CELESTIAL_MATERIAL = new ArmorMaterial(
            37,
            Map.of(ArmorType.BOOTS, 3),
            15,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            3.0F,
            0.1F,
            ItemTags.REPAIRS_NETHERITE_ARMOR,
            CELESTIAL_ASSET);

    public static final Item CELESTIAL_BOOTS = register("celestial_boots",
            new Item.Properties()
                    .humanoidArmor(CELESTIAL_MATERIAL, ArmorType.BOOTS)
                    .rarity(Rarity.EPIC)
                    .fireResistant());

    private static Item register(String path, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, path));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    @Override
    public void onInitialize() {
        CreativeModeTabEvents.modifyOutputEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("combat")))
                .register(entries -> entries.accept(CELESTIAL_BOOTS));

        // Chance de aparecer nos baus da cidade do End
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (source.isBuiltin() && BuiltInLootTables.END_CITY_TREASURE.equals(key)) {
                LootPool.Builder pool = LootPool.lootPool()
                        .setRolls(Holder.direct(new ConstantValue(1)))
                        .when(LootItemRandomChanceCondition.randomChance(0.15F))
                        .add(LootItem.lootTableItem(CELESTIAL_BOOTS));
                tableBuilder.withPool(pool);
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(BotaCelesteMod::tickFlight);
    }

    private static void tickFlight(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) {
                continue;
            }
            boolean wearing = player.getItemBySlot(EquipmentSlot.FEET).is(CELESTIAL_BOOTS);
            boolean hasFood = player.getFoodData().getFoodLevel() > 0;
            boolean canFly = wearing && hasFood;

            if (canFly && !player.getAbilities().mayfly) {
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
            } else if (!canFly && player.getAbilities().mayfly) {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }

            // Voar gasta fome: exaustao continua enquanto estiver voando
            if (wearing && player.getAbilities().flying) {
                player.getFoodData().addExhaustion(0.02F);
            }
        }
    }
}
