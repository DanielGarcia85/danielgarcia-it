// src/main/java/it/danielgarcia/career/ProjectMedia.java

package it.danielgarcia.career;

import java.util.Map;

/**
 * The descriptions of the images of a project, as written in data/career/&lt;lang&gt;.yml.
 * The images themselves are files in public/images/projets/&lt;id&gt;/ (see
 * {@link it.danielgarcia.site.ProjectImages}): an image added there must be described
 * here, in every language, or the build fails.
 *
 * @param main     the description of the main image (principale.webp), shown under it
 * @param carousel the description of each other image or video, by file name (01-suite-reponse.webp)
 */
public record ProjectMedia(String main, Map<String, String> carousel) {

    /**
     * Replaces a missing list of descriptions with an empty one.
     */
    public ProjectMedia {
        carousel = carousel == null ? Map.of() : Map.copyOf(carousel);
    }
}
