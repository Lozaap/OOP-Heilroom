/*
 * Miguel Lozano Pinilla
 * WaitAction.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.action;

import com.miguellozano.heirloom.model.World;

/**
 * Lets the turn go by without doing anything.
 */
public final class WaitAction implements Action {

    /**
     * Tells that waiting is always possible.
     */
    @Override
    public boolean isPossible(World world) {
        return true;
    }

    /**
     * Does nothing: waiting only lets the turn go by.
     */
    @Override
    public void perform(World world) {
    }
}
