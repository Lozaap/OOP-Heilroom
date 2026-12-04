/*
 * Miguel Lozano Pinilla
 * Behavior.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.behavior;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.creature.Monster;

/**
 * Strategy that decides what a monster does on its turn.
 */
public interface Behavior {

    /**
     * Returns the action that the monster takes this turn.
     */
    Action nextAction(Monster monster, World world);
}
