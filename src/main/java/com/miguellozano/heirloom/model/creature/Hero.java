/*
 * Miguel Lozano Pinilla
 * Hero.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.Consumable;
import com.miguellozano.heirloom.model.item.Equipment;
import com.miguellozano.heirloom.model.item.EquipmentSlot;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The adventurer controlled by the player. Grows stronger by gaining experience and wearing
 * better equipment, and is offered every item he steps on.
 */
public final class Hero extends Creature {

    private static final Stats INITIAL_STATS = new Stats(30, 5, 1);
    private static final Stats LEVEL_UP_BONUS = new Stats(6, 1, 0);
    private static final int EXPERIENCE_PER_LEVEL = 10;

    private final Inventory inventory = new Inventory();
    private final Map<EquipmentSlot, Equipment> equipment = new EnumMap<>(EquipmentSlot.class);
    private Stats naturalStats = INITIAL_STATS;
    private int level = 1;
    private int experience = 0;

    /**
     * Creates a level 1 hero at a position, unequipped and in full health.
     */
    public Hero(Position position) {
        super(position, INITIAL_STATS.maxHealth());
    }

    /**
     * Returns "you", since messages are addressed to the player.
     */
    @Override
    public String name() {
        return "you";
    }

    /**
     * Returns the natural statistics plus the bonuses of the equipment worn.
     */
    @Override
    public Stats stats() {
        return equipment.values().stream()
                .map(Equipment::bonus)
                .reduce(naturalStats, Stats::plus);
    }

    /**
     * Returns the experience level, starting at 1.
     */
    public int level() {
        return level;
    }

    /**
     * Returns the experience gathered towards the next level.
     */
    public int experience() {
        return experience;
    }

    /**
     * Returns the experience needed to reach the next level.
     */
    public int experienceToNextLevel() {
        return level * EXPERIENCE_PER_LEVEL;
    }

    /**
     * Returns the consumables carried, as a read-only list.
     */
    public List<Consumable> items() {
        return inventory.items();
    }

    /**
     * Returns the item in an inventory slot, counting from zero, if there is one.
     */
    public Optional<Consumable> itemAt(int slot) {
        return inventory.itemAt(slot);
    }

    /**
     * Returns the equipment worn in a slot, if any.
     */
    public Optional<Equipment> equipmentIn(EquipmentSlot slot) {
        return Optional.ofNullable(equipment.get(slot));
    }

    /**
     * Tells whether there is room in the inventory for one more item.
     */
    public boolean canCarryMore() {
        return !inventory.isFull();
    }

    /**
     * Keeps an item in the inventory, which must have room for it.
     */
    public void store(Consumable item) {
        inventory.add(item);
    }

    /**
     * Takes an item out of the inventory and applies its effect.
     */
    public void use(Consumable item, World world) {
        inventory.remove(item);
        item.use(this, world);
    }

    /**
     * Wears a piece of equipment, leaving behind the one it replaces, if any.
     */
    public void equip(Equipment piece) {
        equipment.put(piece.slot(), piece);
    }

    /**
     * Adds experience points and levels up as many times as they allow.
     */
    public void gainExperience(int points, World world) {
        experience += points;
        while (experience >= experienceToNextLevel()) {
            experience -= experienceToNextLevel();
            levelUp(world);
        }
    }

    /**
     * Looks at the item lying on the cell just entered, if there is one.
     */
    @Override
    protected void inspectFloor(World world) {
        world.itemAt(position()).ifPresent(item -> item.offerTo(this, world));
    }

    /**
     * Ends the game with the hero's defeat.
     */
    @Override
    protected void die(World world) {
        world.log("you die...");
        world.declareDefeat();
    }

    /**
     * Raises the level and the statistics, healing as much as the maximum health grows.
     */
    private void levelUp(World world) {
        level++;
        naturalStats = naturalStats.plus(LEVEL_UP_BONUS);
        heal(LEVEL_UP_BONUS.maxHealth());
        world.log("you reach level " + level + " and feel stronger!");
    }
}
