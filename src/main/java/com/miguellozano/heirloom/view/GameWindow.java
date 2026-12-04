/*
 * Miguel Lozano Pinilla
 * GameWindow.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.GameObserver;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;

/**
 * Main window of the game, made of the map, the side panel and the message log. It observes
 * the game and repaints itself after every change.
 */
public final class GameWindow implements GameObserver {

    private static final String TITLE = "Heirloom";

    private final JFrame frame = new JFrame(TITLE);

    /**
     * Builds the window for the given game, still hidden.
     */
    public GameWindow(Game game) {
        JPanel content = new JPanel(new BorderLayout());

        content.add(new MapPanel(game), BorderLayout.CENTER);
        content.add(new SidePanel(game), BorderLayout.EAST);
        content.add(new LogPanel(game), BorderLayout.SOUTH);
        frame.setContentPane(content);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    /**
     * Returns the component that should listen to the keyboard.
     */
    public JComponent keyboardTarget() {
        return frame.getRootPane();
    }

    /**
     * Shows the window on screen.
     */
    public void show() {
        frame.setVisible(true);
    }

    /**
     * Repaints the window so that it reflects the new state of the game.
     */
    @Override
    public void update() {
        frame.repaint();
    }
}
