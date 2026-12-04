/*
 * Miguel Lozano Pinilla
 * KeyboardController.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.controller;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.creature.Inventory;
import com.miguellozano.heirloom.model.geometry.Direction;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.Map;

/**
 * Turns the keys pressed by the player into commands of the game.
 */
public final class KeyboardController {

    private static final int NO_MODIFIERS = 0;
    private static final Map<Integer, Direction> MOVEMENT_KEYS = Map.of(
            KeyEvent.VK_UP, Direction.NORTH,
            KeyEvent.VK_W, Direction.NORTH,
            KeyEvent.VK_DOWN, Direction.SOUTH,
            KeyEvent.VK_S, Direction.SOUTH,
            KeyEvent.VK_RIGHT, Direction.EAST,
            KeyEvent.VK_D, Direction.EAST,
            KeyEvent.VK_LEFT, Direction.WEST,
            KeyEvent.VK_A, Direction.WEST);

    private final Game game;

    /**
     * Creates a controller that drives the given game.
     */
    public KeyboardController(Game game) {
        this.game = game;
    }

    /**
     * Registers every key binding on a component, active while its window has the focus.
     */
    public void bindTo(JComponent component) {
        MOVEMENT_KEYS.forEach((key, direction) ->
                bind(component, keyPress(key), () -> game.moveHero(direction)));
        bind(component, keyPress(KeyEvent.VK_SPACE), game::rest);
        bind(component, keyPress(KeyEvent.VK_ENTER), game::descendStairs);
        bind(component, KeyStroke.getKeyStroke('>'), game::descendStairs);
        bind(component, keyPress(KeyEvent.VK_R), game::restart);
        bindInventoryKeys(component);
    }

    /**
     * Binds the number keys, from 1 onwards, to the inventory slots.
     */
    private void bindInventoryKeys(JComponent component) {
        for (int i = 0; i < Inventory.CAPACITY; i++) {
            int slot = i;
            bind(component, keyPress(KeyEvent.VK_1 + i), () -> game.useItem(slot));
        }
    }

    /**
     * Returns the stroke of a key pressed with no modifier.
     */
    private static KeyStroke keyPress(int keyCode) {
        return KeyStroke.getKeyStroke(keyCode, NO_MODIFIERS);
    }

    /**
     * Makes a key stroke run a command whenever the window of the component has the focus.
     */
    private static void bind(JComponent component, KeyStroke key, Runnable command) {
        component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(key, key);
        component.getActionMap().put(key, new CommandAction(command));
    }

    /**
     * Swing action that runs a command of the game.
     */
    @SuppressWarnings("serial")
    private static final class CommandAction extends AbstractAction {

        private final Runnable command;

        /**
         * Creates an action that runs the given command.
         */
        CommandAction(Runnable command) {
            this.command = command;
        }

        /**
         * Runs the command.
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            command.run();
        }
    }
}
