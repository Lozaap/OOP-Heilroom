/*
 * Miguel Lozano Pinilla
 * MessageLog.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Chronological record of the messages that tell the player what happens in the game.
 */
public final class MessageLog {

    private final List<String> messages = new ArrayList<>();

    /**
     * Adds a message, making sure that it starts with a capital letter.
     */
    public void add(String message) {
        messages.add(Character.toUpperCase(message.charAt(0)) + message.substring(1));
    }

    /**
     * Returns up to the given number of latest messages, the oldest first.
     */
    public List<String> latestMessages(int count) {
        int start = Math.max(0, messages.size() - count);
        return List.copyOf(messages.subList(start, messages.size()));
    }

    /**
     * Removes every message.
     */
    public void clear() {
        messages.clear();
    }
}
