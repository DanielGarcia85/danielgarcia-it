// src/main/java/it/danielgarcia/site/ProjectImages.java

package it.danielgarcia.site;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import it.danielgarcia.career.Project;
import it.danielgarcia.career.ProjectMedia;

/**
 * The images of the projects, for the templates: {cdi:images.of(project, lang)}.
 * They are files in public/images/projets/&lt;id&gt;/, listed when the site is
 * generated, so that an image added to a folder appears without touching the code:
 * <ul>
 * <li>logo.svg, logo.webp or logo.png: the logo, on the card and in the large card;</li>
 * <li>principale.webp and principale-800.webp: the main image of the large card,
 * 1600 and 800 pixels wide;</li>
 * <li>carrousel/: the other images (.webp) and videos (.webm, .mp4), in the order of their
 * names (01-…, 02-…); a .webp with the same name as a video is its poster.</li>
 * </ul>
 * A project shown with other screens in each language puts the main image in
 * &lt;lang&gt;/ and the others in carrousel/&lt;lang&gt;/. Every image is described in
 * the media field of the project, in data/career/&lt;lang&gt;.yml: an image without a
 * description stops the generation, with its name.
 */
@Named("images")
@ApplicationScoped
public class ProjectImages {

    /** The folder of the images, from the root of the project. */
    static final Path ROOT = Path.of("public", "images", "projets");

    /** The address of that folder on the site. */
    static final String URL = "/images/projets/";

    /** The names a logo can have, in order of preference. */
    private static final List<String> LOGOS = List.of("logo.svg", "logo.webp", "logo.png");

    /**
     * The images of a project in one language.
     *
     * @param logo    the address of the logo, or {@code null}
     * @param main    the address of the main image (1600 pixels), or {@code null}
     * @param main800 the address of its 800 pixels version
     * @param mainAlt the description of the main image
     * @param slides  the main image then the others, in order, for the carousel
     */
    public record Gallery(String logo, String main, String main800, String mainAlt, List<Slide> slides) {

        /**
         * Returns the label of the button that opens the carousel, from the texts of
         * the language: the one for a single other image, the one for a carousel
         * with a video, or the general one; %n becomes the number of the others.
         *
         * @param more  the general text, with %n
         * @param one   the text for a single other image
         * @param video the text when the others include a video, with %n
         * @return the label of the button
         */
        public String label(String more, String one, String video) {
            int others = slides.size() - 1;
            boolean withVideo = slides.stream().anyMatch(Slide::video);
            String text = others == 1 && !withVideo ? one : withVideo ? video : more;
            return text.replace("%n", Integer.toString(others));
        }
    }

    /**
     * One image or video of the carousel.
     *
     * @param src    the address of the file
     * @param alt    its description
     * @param poster for a video, the address of the image shown before it plays, or {@code null}
     * @param video  true for a video
     */
    public record Slide(String src, String alt, String poster, boolean video) {

        /**
         * Returns the image of the thumbnail: the poster of a video, or the image itself.
         *
         * @return the address of the thumbnail image
         */
        public String thumbnail() {
            return poster != null ? poster : src;
        }

        /**
         * Returns the media type of a video, from the extension of its file.
         *
         * @return video/mp4 for an .mp4 file, video/webm otherwise
         */
        public String type() {
            return src.endsWith(".mp4") ? "video/mp4" : "video/webm";
        }
    }

    /**
     * Returns the images of a project in a language.
     *
     * @param project  the project
     * @param language the language code (fr, en)
     * @return its images; empty if its folder does not exist
     */
    public Gallery of(Project project, String language) {
        Path folder = ROOT.resolve(project.id());
        ProjectMedia media = project.media();
        String logo = LOGOS.stream().filter(name -> Files.isRegularFile(folder.resolve(name)))
                .map(name -> URL + project.id() + "/" + name).findFirst().orElse(null);
        Path mainFolder = Files.isDirectory(folder.resolve(language)) ? folder.resolve(language) : folder;
        if (!Files.isRegularFile(mainFolder.resolve("principale.webp"))) {
            return new Gallery(logo, null, null, null, List.of());
        }
        if (media == null || media.main() == null || media.main().isBlank()) {
            throw new IllegalStateException("images: " + project.id() + " (" + language + "): principale.webp has no description (media.main)");
        }
        String mainUrl = url(mainFolder.resolve("principale.webp"));
        String main800 = Files.isRegularFile(mainFolder.resolve("principale-800.webp")) ? url(mainFolder.resolve("principale-800.webp")) : mainUrl;

        List<Slide> slides = new ArrayList<>();
        slides.add(new Slide(mainUrl, media.main(), null, false));
        Path carousel = folder.resolve("carrousel");
        if (Files.isDirectory(carousel.resolve(language))) {
            carousel = carousel.resolve(language);
        }
        for (Path file : files(carousel)) {
            String name = file.getFileName().toString();
            String stem = name.substring(0, name.lastIndexOf('.'));
            boolean video = name.endsWith(".webm") || name.endsWith(".mp4");
            if (!video && (Files.exists(carousel.resolve(stem + ".webm")) || Files.exists(carousel.resolve(stem + ".mp4")))) {
                continue; // the poster of a video
            }
            String alt = media.carousel().get(name);
            if (alt == null || alt.isBlank()) {
                throw new IllegalStateException("images: " + project.id() + " (" + language + "): " + name + " has no description (media.carousel)");
            }
            Path poster = carousel.resolve(stem + ".webp");
            slides.add(new Slide(url(file), alt, video && Files.isRegularFile(poster) ? url(poster) : null, video));
        }
        return new Gallery(logo, mainUrl, main800, media.main(), List.copyOf(slides));
    }

    /**
     * Returns the names of the files of the carousel of a project in a language, for
     * the tests: images and videos, posters included.
     *
     * @param project  the project
     * @param language the language code
     * @return the names of the files, sorted; empty without a carousel
     */
    public List<String> carouselFiles(Project project, String language) {
        Path carousel = ROOT.resolve(project.id()).resolve("carrousel");
        if (Files.isDirectory(carousel.resolve(language))) {
            carousel = carousel.resolve(language);
        }
        return files(carousel).stream().map(file -> file.getFileName().toString()).toList();
    }

    /** The images and videos of a folder, sorted by name; none if it does not exist. */
    private static List<Path> files(Path folder) {
        if (!Files.isDirectory(folder)) {
            return List.of();
        }
        try (Stream<Path> list = Files.list(folder)) {
            return list.filter(Files::isRegularFile)
                    .filter(file -> file.getFileName().toString().matches("(?i).+\\.(webp|webm|mp4)"))
                    .sorted().toList();
        } catch (IOException e) {
            throw new UncheckedIOException("images: cannot list " + folder, e);
        }
    }

    /** The address on the site of a file of the folder of the images. */
    private static String url(Path file) {
        return URL + ROOT.relativize(file).toString().replace('\\', '/');
    }
}
