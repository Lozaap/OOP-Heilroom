/*
 * Miguel Lozano Pinilla
 * Monster.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.geometry.Position;

/**
 * Hostile creature whose statistics and behavior come from its type.
 */
public class Monster extends Creature {

    private final MonsterType type;

    /**
     * Creates a monster of the given type, in full health, at a position.
     */
    public Monster(MonsterType type, Position position) {
        super(position, type.stats().maxHealth());
        this.type = type;
    }

    /**
     * Returns the type of the monster.
     */
    public MonsterType type() {
        return type;
    }

    /**
     * Returns the name of the type preceded by "the", such as "the rat".
     */
    @Override
    public String name() {
        return "the " + type.displayName();
    }

    /**
     * Returns the statistics shared by every monster of the same type.
     */
    @Override
    public Stats stats() {
        return type.stats();
    }

    /**
     * Returns the action that the behavior of its type chooses for this turn.
     */
    public Action nextAction(World world) {
        return type.behavior().nextAction(this, world);
    }

    /**
     * Leaves the level and rewards the hero with experience.
     */
    @Override
    protected void die(World world) {
        world.log(name() + " dies.");
        world.removeMonster(this);
        world.hero().gainExperience(type.experience(), world);
    }
}
