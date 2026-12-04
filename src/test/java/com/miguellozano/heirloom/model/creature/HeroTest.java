/*
 * Miguel Lozano Pinilla
 * HeroTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.AsciiLevels;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.Equipment;
import com.miguellozano.heirloom.model.item.EquipmentSlot;
import com.miguellozano.heirloom.model.item.ItemType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the hero's health, experience and equipment.
 */
class HeroTest {

    private static final int DAMAGE = 10;
    private static final int LETHAL_DAMAGE = 1000;
    private static final int SWORD_BONUS = 4;
    private static final int SECOND_LEVEL = 2;

    /**
     * Checks that healing never raises health over the maximum.
     */
    @Test
    void neverHealOverTheMaximum() {
        Game game = AsciiLevels.game("#@.#");
        Hero hero = game.hero();

        hero.takeDamage(DAMAGE, game);
        hero.heal(LETHAL_DAMAGE);
        assertEquals(hero.stats().maxHealth(), hero.health());
    }

    /**
     * Checks that the dead stay dead, however much they are healed.
     */
    @Test
    void keepTheDeadDead() {
        Game game = AsciiLevels.game("#@.#");
        Hero hero = game.hero();

        hero.takeDamage(LETHAL_DAMAGE, game);
        hero.heal(DAMAGE);
        assertFalse(hero.isAlive());
    }

    /**
     * Checks that enough experience raises the level and the statistics.
     */
    @Test
    void levelUpWithExperience() {
        Game game = AsciiLevels.game("#@.#");
        Hero hero = game.hero();
        Stats before = hero.stats();

        hero.gainExperience(hero.experienceToNextLevel(), game);
        assertEquals(SECOND_LEVEL, hero.level());
        assertEquals(0, hero.experience());
        assertTrue(hero.stats().maxHealth() > before.maxHealth());
        assertTrue(hero.stats().attack() > before.attack());
    }

    /**
     * Checks that the bonuses of the equipment add up to the natural statistics.
     */
    @Test
    void addTheBonusesOfTheEquipment() {
        Hero hero = new Hero(Position.ORIGIN);
        int naturalAttack = hero.stats().attack();

        hero.equip(new Equipment(ItemType.SWORD, EquipmentSlot.WEAPON,
                Stats.attackBonus(SWORD_BONUS)));
        assertEquals(naturalAttack + SWORD_BONUS, hero.stats().attack());
    }
}
