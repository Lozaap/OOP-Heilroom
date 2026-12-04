/*
 * Miguel Lozano Pinilla
 * ChaseBehaviorTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.behavior;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.AsciiLevels;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests of the behavior of the monsters that chase the hero, such as rats.
 */
class ChaseBehaviorTest {

    /**
     * Checks that a monster in sight walks towards the hero.
     */
    @Test
    void approachTheHeroInSight() {
        Game game = AsciiLevels.game("#@....r#");
        Monster rat = game.level().monsters().getFirst();

        game.rest();
        assertEquals(new Position(5, 0), rat.position());
    }

    /**
     * Checks that a monster next to the hero attacks it.
     */
    @Test
    void attackTheHeroWhenNextToIt() {
        Game game = AsciiLevels.game("#@r#");
        Hero hero = game.hero();
        Monster rat = game.level().monsters().getFirst();
        int damage = rat.stats().attack() - hero.stats().defense();

        game.rest();
        assertEquals(hero.stats().maxHealth() - damage, hero.health());
    }

    /**
     * Checks that a monster that cannot see the hero stays where it is.
     */
    @Test
    void waitWhileTheHeroIsHidden() {
        Game game = AsciiLevels.game(
                "#######",
                "#@.#.r#",
                "#######");
        Monster rat = game.level().monsters().getFirst();
        Position start = rat.position();

        game.rest();
        assertEquals(start, rat.position());
    }
}
