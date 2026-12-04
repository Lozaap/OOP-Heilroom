/*
 * Miguel Lozano Pinilla
 * Main.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom;

import com.miguellozano.heirloom.controller.KeyboardController;
import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.view.GameWindow;

import javax.swing.SwingUtilities;
import java.util.Random;

/**
 * Starts Heirloom: builds the model, the view and the controller, and connects them.
 */
public final class Main {

    /**
     * Prevents instantiation: this class only starts the game.
     */
    private Main() {
    }

    /**
     * Launches the game on the Swing event dispatch thread.
     */
    public static void main(String[] arguments) {
        SwingUtilities.invokeLater(Main::launch);
    }

    /**
     * Connects the model, the view and the controller and shows the window.
     */
    private static void launch() {
        Game game = new Game(new Random());
        GameWindow window = new GameWindow(game);

        game.addObserver(window);
        new KeyboardController(game).bindTo(window.keyboardTarget());
        window.show();
    }
}
