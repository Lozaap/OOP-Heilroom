/*
 * Miguel Lozano Pinilla
 * Equipment.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Stats;

/**
 * Weapon or armor that improves the hero's statistics while worn. The hero puts it on as soon
 * as he finds it, as long as it beats what he wears in the same slot.
 */
public final class Equipment extends Item {

    private final EquipmentSlot slot;
    private final Stats bonus;

    /**
     * Creates a piece of equipment that is worn in a slot and grants a bonus.
     */
    public Equipment(ItemType type, EquipmentSlot slot, Stats bonus) {
        super(type);
        this.slot = slot;
        this.bonus = bonus;
    }

    /**
     * Returns the slot where the piece is worn.
     */
    public EquipmentSlot slot() {
        return slot;
    }

    /**
     * Returns the statistics that the piece adds while worn.
     */
    public Stats bonus() {
        return bonus;
    }

    /**
     * Puts the piece on, replacing the old one, if it is an upgrade. Otherwise, leaves it.
     */
    @Override
    public void offerTo(Hero hero, World world) {
        if (isUpgradeFor(hero)) {
            hero.equip(this);
            world.removeItemAt(hero.position());
            world.log("you equip the " + name() + ".");
        } else {
            world.log("you leave the " + name() + " behind: what you wear is better.");
        }
    }

    /**
     * Tells whether the piece beats the one that the hero wears in its slot, if any.
     */
    private boolean isUpgradeFor(Hero hero) {
        return hero.equipmentIn(slot).map(worn -> power() > worn.power()).orElse(true);
    }

    /**
     * Returns the sum of all the bonuses, used to compare pieces of the same slot.
     */
    private int power() {
        return bonus.maxHealth() + bonus.attack() + bonus.defense();
    }
}
