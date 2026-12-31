package com.pandemic;

import java.util.Map;
import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.GenerationStep;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;

/** New ores, what they smelt into and what that makes. */
public final class Minerals {
	private static final TagKey<Item> REPAIRS = TagKey.create(Registries.ITEM, Pandemic.id("repairs_titanium"));
	private static final ResourceKey<EquipmentAsset> ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Pandemic.id("titanium"));
	// Between iron and netherite.
	private static final ToolMaterial TOOLS = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1200, 8.0F, 2.5F, 12, REPAIRS);
	private static final ArmorMaterial ARMOUR = new ArmorMaterial(28,
			Map.of(ArmorType.HELMET, 3, ArmorType.CHESTPLATE, 8, ArmorType.LEGGINGS, 6, ArmorType.BOOTS, 3),
			12, SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.05F, REPAIRS, ASSET);

	public static final Block TITANIUM_ORE = ore("titanium_ore", 0);
	public static final Block DEEPSLATE_TITANIUM_ORE = ore("deepslate_titanium_ore", 0);
	public static final Block SULFUR_ORE = ore("sulfur_ore", 0);
	public static final Block URANIUM_ORE = ore("uranium_ore", 9);

	public static final Item RAW_TITANIUM = item("raw_titanium", Item::new, new Item.Properties());
	public static final Item TITANIUM_INGOT = item("titanium_ingot", Item::new, new Item.Properties());
	public static final Item SULFUR = item("sulfur", Item::new, new Item.Properties());
	public static final Item URANIUM_SHARD = item("uranium_shard", Item::new, new Item.Properties());
	public static final Item SWORD = item("titanium_sword", Item::new, new Item.Properties().sword(TOOLS, 3.0F, -2.3F));
	public static final Item PICKAXE = item("titanium_pickaxe", Item::new, new Item.Properties().pickaxe(TOOLS, 1.0F, -2.8F));
	public static final Item AXE = item("titanium_axe", Item::new, new Item.Properties().axe(TOOLS, 5.5F, -3.0F));
	public static final Item HELMET = armour("titanium_helmet", ArmorType.HELMET);
	public static final Item CHESTPLATE = armour("titanium_chestplate", ArmorType.CHESTPLATE);
	public static final Item LEGGINGS = armour("titanium_leggings", ArmorType.LEGGINGS);
	public static final Item BOOTS = armour("titanium_boots", ArmorType.BOOTS);
	public static final Item URANIUM_BLADE = item("uranium_blade", Item::new, new Item.Properties().sword(TOOLS, 6.0F, -2.3F));

	private Minerals() { }

	private static <T extends Item> T item(String name, Function<Item.Properties, T> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Pandemic.id(name));
		T item = factory.apply(properties.setId(key));
		Registry.register(BuiltInRegistries.ITEM, key, item);
		return item;
	}

	private static Item armour(String name, ArmorType type) {
		return item(name, Item::new, new Item.Properties().humanoidArmor(ARMOUR, type).durability(type.getDurability(28)));
	}

	private static Block ore(String name, int light) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Pandemic.id(name));
		Block block = new Block(BlockBehaviour.Properties.of().strength(3.5F, 3.0F).requiresCorrectToolForDrops()
				.sound(SoundType.STONE).lightLevel(state -> light).setId(key));
		Registry.register(BuiltInRegistries.BLOCK, key, block);
		item(name, p -> new BlockItem(block, p), new Item.Properties().useBlockDescriptionPrefix());
		return block;
	}

	public static void register() {
		for (String name : new String[] {"ore_titanium", "ore_sulfur", "ore_uranium"}) {
			BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
					ResourceKey.create(Registries.PLACED_FEATURE, Pandemic.id(name)));
		}
		// The uranium blade leaves its victim sick and glowing.
		ServerLivingEntityEvents.AFTER_DAMAGE.register((victim, source, base, taken, blocked) -> {
			if (source.getEntity() instanceof Player player && source.getDirectEntity() == player
					&& player.getMainHandItem().is(URANIUM_BLADE)) {
				victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1), player);
				victim.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), player);
			}
		});
	}
}
