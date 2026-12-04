/*
 * Miguel Lozano Pinilla
 * Boss.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.geometry.Position;

/**
 * The crypt keeper, last guardian of the heirloom. Defeating it wins the game.
 */
public final class Boss extends Monster {

    /**
     * Creates the crypt keeper at a position.
     */
    public Boss(Position position) {
        super(MonsterType.CRYPT_KEEPER, position);
    }

    /**
     * Dies like any other monster and, in doing so, hands the victory to the hero.
     */
    @Override
    protected void die(World world) {
        super.die(world);
        world.log("the heirloom shines among the dust. It is yours at last!");
        world.declareVictory();
    }
}
