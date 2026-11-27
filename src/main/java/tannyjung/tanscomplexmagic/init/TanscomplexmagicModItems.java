/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package tannyjung.tanscomplexmagic.init;

import tannyjung.tanscomplexmagic.item.*;
import tannyjung.tanscomplexmagic.TanscomplexmagicMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public class TanscomplexmagicModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TanscomplexmagicMod.MODID);
	public static final DeferredItem<Item> TARGET_ARROW;
	public static final DeferredItem<Item> USER_BOOK;
	public static final DeferredItem<Item> USER_BOOK_OPEN;
	public static final DeferredItem<Item> SPELL_HEALING_CIRCLE;
	public static final DeferredItem<Item> REJUVENATING_MUSHROOM;
	public static final DeferredItem<Item> SPELL_TELEPORT_CIRCLE;
	public static final DeferredItem<Item> BOW;
	public static final DeferredItem<Item> BOW_1;
	public static final DeferredItem<Item> BOW_2;
	public static final DeferredItem<Item> BOW_3;
	public static final DeferredItem<Item> BOW_ARROW_SPAWN_EGG;
	public static final DeferredItem<Item> ANCHOR;
	public static final DeferredItem<Item> KNIGHT_SWORD;
	public static final DeferredItem<Item> FORGOTTEN_SWORD;
	public static final DeferredItem<Item> SWORD_KNIGHT;
	public static final DeferredItem<Item> CREATIVE_MANA;
	public static final DeferredItem<Item> SPELL_A_1_CARD_1;
	public static final DeferredItem<Item> SPELL_A_1_CARD_10;
	public static final DeferredItem<Item> SPELL_A_1_CARD_11;
	public static final DeferredItem<Item> SPELL_A_1_CARD_12;
	public static final DeferredItem<Item> SPELL_A_1_CARD_13;
	public static final DeferredItem<Item> SPELL_A_1_CARD_2;
	public static final DeferredItem<Item> SPELL_A_1_CARD_3;
	public static final DeferredItem<Item> SPELL_A_1_CARD_4;
	public static final DeferredItem<Item> SPELL_A_1_CARD_5;
	public static final DeferredItem<Item> SPELL_A_1_CARD_6;
	public static final DeferredItem<Item> SPELL_A_1_CARD_7;
	public static final DeferredItem<Item> SPELL_A_1_CARD_8;
	public static final DeferredItem<Item> SPELL_A_1_CARD_9;
	static {
		TARGET_ARROW = block(TanscomplexmagicModBlocks.TARGET_ARROW);
		USER_BOOK = REGISTRY.register("user_book", UserBookItem::new);
		USER_BOOK_OPEN = REGISTRY.register("user_book_open", UserBookOpenItem::new);
		SPELL_HEALING_CIRCLE = block(TanscomplexmagicModBlocks.SPELL_HEALING_CIRCLE);
		REJUVENATING_MUSHROOM = block(TanscomplexmagicModBlocks.REJUVENATING_MUSHROOM);
		SPELL_TELEPORT_CIRCLE = block(TanscomplexmagicModBlocks.SPELL_TELEPORT_CIRCLE);
		BOW = REGISTRY.register("bow", BowItem::new);
		BOW_1 = REGISTRY.register("bow_1", Bow1Item::new);
		BOW_2 = REGISTRY.register("bow_2", Bow2Item::new);
		BOW_3 = REGISTRY.register("bow_3", Bow3Item::new);
		BOW_ARROW_SPAWN_EGG = REGISTRY.register("bow_arrow_spawn_egg", () -> new DeferredSpawnEggItem(TanscomplexmagicModEntities.BOW_ARROW, -1, -1, new Item.Properties()));
		ANCHOR = REGISTRY.register("anchor", AnchorItem::new);
		KNIGHT_SWORD = REGISTRY.register("knight_sword", KnightSwordItem::new);
		FORGOTTEN_SWORD = REGISTRY.register("forgotten_sword", ForgottenSwordItem::new);
		SWORD_KNIGHT = block(TanscomplexmagicModBlocks.SWORD_KNIGHT);
		CREATIVE_MANA = REGISTRY.register("creative_mana", CreativeManaItem::new);
		SPELL_A_1_CARD_1 = REGISTRY.register("spell_a_1_card_1", SpellA1Card1Item::new);
		SPELL_A_1_CARD_10 = REGISTRY.register("spell_a_1_card_10", SpellA1Card10Item::new);
		SPELL_A_1_CARD_11 = REGISTRY.register("spell_a_1_card_11", SpellA1Card11Item::new);
		SPELL_A_1_CARD_12 = REGISTRY.register("spell_a_1_card_12", SpellA1Card12Item::new);
		SPELL_A_1_CARD_13 = REGISTRY.register("spell_a_1_card_13", SpellA1Card13Item::new);
		SPELL_A_1_CARD_2 = REGISTRY.register("spell_a_1_card_2", SpellA1Card2Item::new);
		SPELL_A_1_CARD_3 = REGISTRY.register("spell_a_1_card_3", SpellA1Card3Item::new);
		SPELL_A_1_CARD_4 = REGISTRY.register("spell_a_1_card_4", SpellA1Card4Item::new);
		SPELL_A_1_CARD_5 = REGISTRY.register("spell_a_1_card_5", SpellA1Card5Item::new);
		SPELL_A_1_CARD_6 = REGISTRY.register("spell_a_1_card_6", SpellA1Card6Item::new);
		SPELL_A_1_CARD_7 = REGISTRY.register("spell_a_1_card_7", SpellA1Card7Item::new);
		SPELL_A_1_CARD_8 = REGISTRY.register("spell_a_1_card_8", SpellA1Card8Item::new);
		SPELL_A_1_CARD_9 = REGISTRY.register("spell_a_1_card_9", SpellA1Card9Item::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}