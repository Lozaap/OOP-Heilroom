/*
 * Miguel Lozano Pinilla
 * ItemTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.AsciiLevels;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of what happens when the hero finds and uses each kind of item.
 */
class ItemTest {

    private static final int FIRST_SLOT = 0;
    private static final int DAMAGE = 10;

    /**
     * Checks that stepping on a consumable puts it in the inventory.
     */
    @Test
    void pickUpConsumables() {
        Game game = AsciiLevels.game("#@!#");

        game.moveHero(Direction.EAST);
        assertEquals(ItemType.HEALING_POTION, game.hero().items().getFirst().type());
        assertTrue(game.level().itemAt(new Position(2, 0)).isEmpty());
    }

    /**
     * Checks that stepping on an upgrade puts it on, and on anything worse leaves it behind.
     */
    @Test
    void wearOnlyBetterEquipment() {
        Game game = AsciiLevels.game("#@/)#");

        game.moveHero(Direction.EAST);
        game.moveHero(Direction.EAST);
        assertEquals(ItemType.SWORD, wornWeapon(game.hero()));
        assertTrue(game.level().itemAt(new Position(3, 0)).isPresent());
    }

    /**
     * Checks that a potion can only be drunk when the hero is hurt, and that it heals him.
     */
    @Test
    void drinkPotionsOnlyWhenHurt() {
        Game game = AsciiLevels.game("#@!#");
        Hero hero = game.hero();

        game.moveHero(Direction.EAST);
        assertFalse(hero.itemAt(FIRST_SLOT).orElseThrow().isUsableIn(game));
        hero.takeDamage(DAMAGE, game);
        game.useItem(FIRST_SLOT);
        assertTrue(hero.items().isEmpty());
        assertTrue(hero.health() > hero.stats().maxHealth() - DAMAGE);
    }

    /**
     * Checks that a lightning scroll strikes the nearest monster in sight.
     */
    @Test
    void strikeTheNearestMonsterInSight() {
        Game game = AsciiLevels.game("#@?...o#");
        Monster orc = game.level().monsters().getFirst();

        game.moveHero(Direction.EAST);
        game.useItem(FIRST_SLOT);
        assertTrue(orc.health() < orc.stats().maxHealth());
        assertTrue(game.hero().items().isEmpty());
    }

    /**
     * Checks that a lightning scroll is kept while there is no monster in sight.
     */
    @Test
    void keepScrollsWithoutTargets() {
        Game game = AsciiLevels.game("#@?#");

        game.moveHero(Direction.EAST);
        game.useItem(FIRST_SLOT);
        assertEquals(1, game.hero().items().size());
    }

    /**
     * Returns the type of the weapon that the hero wears.
     */
    private static ItemType wornWeapon(Hero hero) {
        return hero.equipmentIn(EquipmentSlot.WEAPON).orElseThrow().type();
    }
}
