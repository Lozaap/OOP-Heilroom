/*
 * Miguel Lozano Pinilla
 * Creature.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.geometry.Position;

/**
 * Living being that occupies a cell of the dungeon and can fight. Subclasses decide their
 * statistics and what their death means.
 */
public abstract class Creature {

    private Position position;
    private int health;

    /**
     * Creates a creature at a position with the given health.
     */
    protected Creature(Position position, int health) {
        this.position = position;
        this.health = health;
    }

    /**
     * Returns the name used in messages, such as "you" or "the rat".
     */
    public abstract String name();

    /**
     * Returns the current combat statistics, bonuses included.
     */
    public abstract Stats stats();

    /**
     * Returns the cell where the creature stands.
     */
    public Position position() {
        return position;
    }

    /**
     * Returns the current health points.
     */
    public int health() {
        return health;
    }

    /**
     * Tells whether the creature still has health left.
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Moves the creature to a destination and lets it react to the cell it lands on.
     */
    public void moveTo(Position destination, World world) {
        position = destination;
        inspectFloor(world);
    }

    /**
     * Restores health without going over the maximum. The dead cannot be healed.
     */
    public void heal(int amount) {
        if (isAlive()) {
            health = Math.min(stats().maxHealth(), health + amount);
        }
    }

    /**
     * Loses health and dies if it runs out. The dead take no more damage.
     */
    public void takeDamage(int damage, World world) {
        if (isAlive()) {
            health = Math.max(0, health - damage);
            if (!isAlive()) {
                die(world);
            }
        }
    }

    /**
     * Reacts to the cell the creature has just entered. By default, nothing happens.
     */
    protected void inspectFloor(World world) {
    }

    /**
     * Carries out the consequences of the creature's death.
     */
    protected abstract void die(World world);
}
