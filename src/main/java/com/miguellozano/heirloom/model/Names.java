/*
 * Miguel Lozano Pinilla
 * Names.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import java.util.Locale;

/**
 * Turns identifiers into names that can be shown to the player.
 */
public final class Names {

    /**
     * Prevents instantiation: this class only offers static methods.
     */
    private Names() {
    }

    /**
     * Returns the readable name of an enum constant, such as "crypt keeper" for CRYPT_KEEPER.
     */
    public static String displayName(Enum<?> constant) {
        return constant.name().toLowerCase(Locale.ROOT).replace('_', ' ');
    }
}
