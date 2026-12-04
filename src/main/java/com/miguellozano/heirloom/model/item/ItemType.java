/*
 * Miguel Lozano Pinilla
 * ItemType.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.Names;
import com.miguellozano.heirloom.model.creature.Stats;
import com.miguellozano.heirloom.model.dungeon.Rarity;

import java.util.function.Function;

/**
 * Catalogue of items: where they appear and how to build them. Each type acts as a factory
 * of the right subclass of {@link Item}.
 */
public enum ItemType {

    // Columns: rarity (minimum depth, weight) and the way to build the item.
    HEALING_POTION(new Rarity(1, 30), HealingPotion::new),
    LIGHTNING_SCROLL(new Rarity(1, 12), LightningScroll::new),
    TELEPORT_SCROLL(new Rarity(2, 8), TeleportScroll::new),
    DAGGER(new Rarity(1, 8), weapon(2)),
    SWORD(new Rarity(2, 8), weapon(4)),
    WAR_AXE(new Rarity(4, 6), weapon(6)),
    LEATHER_ARMOR(new Rarity(1, 8), armor(1)),
    CHAIN_MAIL(new Rarity(3, 6), armor(3));

    private final Rarity rarity;
    private final Function<ItemType, Item> constructor;

    /**
     * Creates a type of item with its rarity and the way to build it.
     */
    ItemType(Rarity rarity, Function<ItemType, Item> constructor) {
        this.rarity = rarity;
        this.constructor = constructor;
    }

    /**
     * Returns how often these items appear and from which depth on.
     */
    public Rarity rarity() {
        return rarity;
    }

    /**
     * Returns the name used in messages, such as "war axe".
     */
    public String displayName() {
        return Names.displayName(this);
    }

    /**
     * Returns a brand new item of this type.
     */
    public Item newItem() {
        return constructor.apply(this);
    }

    /**
     * Returns the way to build a weapon that raises attack by the given bonus.
     */
    private static Function<ItemType, Item> weapon(int attackBonus) {
        return type -> new Equipment(type, EquipmentSlot.WEAPON, Stats.attackBonus(attackBonus));
    }

    /**
     * Returns the way to build an armor that raises defense by the given bonus.
     */
    private static Function<ItemType, Item> armor(int defenseBonus) {
        return type -> new Equipment(type, EquipmentSlot.ARMOR, Stats.defenseBonus(defenseBonus));
    }
}
