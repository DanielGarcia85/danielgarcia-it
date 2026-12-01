// src/main/java/it/danielgarcia/career/Control.java

package it.danielgarcia.career;

import java.util.List;

/**
 * One command of a game that plays on this site: the keys that give it and what it
 * does, shown under the game (Project.controls).
 *
 * @param keys   the keys, any of which gives the command (an arrow and a letter, or Space)
 * @param action what the command does, in the language of the page
 */
public record Control(List<String> keys, String action) {

    /** Rejects a command without a key or without an action. */
    public Control {
        if (keys == null || keys.isEmpty() || action == null || action.isBlank()) {
            throw new IllegalArgumentException("controls: every command needs keys and an action");
        }
        keys = List.copyOf(keys);
    }
}
