// src/main/java/it/danielgarcia/about/Diagram.java

package it.danielgarcia.about;

import java.util.Objects;

/**
 * A diagram of the repository, linked at the end of a section of the About page:
 * the file in docs/diagrams/, opened on GitHub, and the text of the link.
 *
 * @param file  the name of the file in docs/diagrams/, such as ci-cd-and-deployment.svg
 * @param title the text of the link, in the language of the page
 */
public record Diagram(String file, String title) {

    /**
     * Checks the name of the file and the title.
     */
    public Diagram {
        if (file == null || !file.matches("[a-z0-9]+(-[a-z0-9]+)*\\.svg")) {
            throw new IllegalArgumentException("about: a diagram must be the name of an SVG file of docs/diagrams/ (" + file + ")");
        }
        Objects.requireNonNull(title, "about: diagram " + file + " has no title");
    }
}
