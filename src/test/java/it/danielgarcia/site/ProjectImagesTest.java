// src/test/java/it/danielgarcia/site/ProjectImagesTest.java

package it.danielgarcia.site;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import jakarta.inject.Inject;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

import it.danielgarcia.career.Career;
import it.danielgarcia.career.Project;

/**
 * ProjectImagesTest — checks that the images of the projects, in
 * public/images/projets/, and their descriptions, in the media field of
 * data/career/&lt;lang&gt;.yml, match in both languages: every image is described
 * and every description has its image.
 */
@QuarkusTest
class ProjectImagesTest {

    @Inject
    Career career;

    @Inject
    ProjectImages images;

    @Test
    void everyImageIsDescribedInBothLanguages() {
        for (String language : List.of("fr", "en")) {
            for (Project project : career.get(language).projects()) {
                String where = project.id() + " (" + language + ")";
                ProjectImages.Gallery gallery = assertDoesNotThrow(() -> images.of(project, language), where);
                if (project.media() == null) {
                    assertEquals(null, gallery.main(), where + ": principale.webp without media in the data");
                    continue;
                }
                assertNotNull(gallery.main(), where + ": media in the data, but no principale.webp");
                // Every description of the carousel has its file
                List<String> files = images.carouselFiles(project, language);
                for (String name : project.media().carousel().keySet()) {
                    assertTrue(files.contains(name), where + ": " + name + " is described but missing");
                }
                // One slide for the main image and one per described file
                assertEquals(project.media().carousel().size() + 1, gallery.slides().size(), where + ": slides");
            }
        }
    }

    @Test
    void everyFolderBelongsToAProject() {
        Set<String> ids = new TreeSet<>();
        career.get("fr").projects().forEach(project -> ids.add(project.id()));
        assertDoesNotThrow(() -> {
            try (var folders = Files.list(ProjectImages.ROOT)) {
                folders.filter(Files::isDirectory).map(Path::getFileName).map(Path::toString)
                        .forEach(name -> assertTrue(ids.contains(name), "public/images/projets/" + name + ": no project with this id"));
            }
        });
    }

    @Test
    void theButtonSaysHowManyOtherImages() {
        ProjectImages.Gallery two = new ProjectImages.Gallery(null, "a", "a", "a", List.of(
                new ProjectImages.Slide("a", "a", null, false), new ProjectImages.Slide("b", "b", null, false)));
        assertEquals("one", two.label("%n others", "one", "%n with video"));
        ProjectImages.Gallery video = new ProjectImages.Gallery(null, "a", "a", "a", List.of(
                new ProjectImages.Slide("a", "a", null, false), new ProjectImages.Slide("b", "b", null, false),
                new ProjectImages.Slide("c", "c", "p", true)));
        assertEquals("2 with video", video.label("%n others", "one", "%n with video"));
    }
}
