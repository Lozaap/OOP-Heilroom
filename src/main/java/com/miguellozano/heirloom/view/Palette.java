/*
 * Miguel Lozano Pinilla
 * Palette.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import java.awt.Color;

/**
 * Colors of the interface. The colors of the pixel art live in {@link Sprite}.
 */
final class Palette {

    static final Color BACKGROUND = new Color(0x0F0B16);
    static final Color PANEL = new Color(0x171221);
    static final Color SEPARATOR = new Color(0x2C2340);
    static final Color FOG = new Color(0xA00F0B16, true);
    static final Color OVERLAY = new Color(0xD20F0B16, true);
    static final Color TEXT = new Color(0xEDE8F5);
    static final Color TEXT_DIM = new Color(0x9A90AD);
    static final Color TEXT_FAINT = new Color(0x5E556E);
    static final Color GOLD = new Color(0xE8B13A);
    static final Color HEALTH = new Color(0xDB4450);
    static final Color HEALTH_MISSING = new Color(0x3A1F2A);
    static final Color EXPERIENCE = new Color(0x4A82DB);
    static final Color EXPERIENCE_MISSING = new Color(0x1C2640);

    /**
     * Prevents instantiation: this class only holds constants.
     */
    private Palette() {
    }
}
