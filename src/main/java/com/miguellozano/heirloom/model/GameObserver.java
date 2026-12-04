/*
 * Miguel Lozano Pinilla
 * GameObserver.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

/**
 * Observer that wants to know whenever the state of the game changes, such as the view.
 */
public interface GameObserver {

    /**
     * Reacts to a change in the state of the game.
     */
    void update();
}
