/*
 * Miguel Lozano Pinilla
 * Action.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.action;

import com.miguellozano.heirloom.model.World;

/**
 * Something that a creature does on its turn. The hero's actions come from the player and the
 * monsters' actions from their behaviors, but the game carries out all of them alike.
 */
public interface Action {

    /**
     * Tells whether the action can be carried out right now.
     */
    boolean isPossible(World world);

    /**
     * Carries out the action. It is only called when the action is possible.
     */
    void perform(World world);
}
