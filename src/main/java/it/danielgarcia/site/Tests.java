// src/main/java/it/danielgarcia/site/Tests.java

package it.danielgarcia.site;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.quarkiverse.roq.data.runtime.annotations.DataMapping;

/**
 * The number of tests of the last full local build, read from data/tests.yml,
 * for the texts that quote it, where it stands out as a number that follows
 * the build: {cdi:tests.badge(text, title)} in a text in Markdown,
 * {cdi:tests.parts(text)} in a line of a terminal. The file is written by
 * the tests themselves (TestCountListener, under src/test) at the end of every
 * ./mvnw verify where they all pass, then committed with the rest: the image,
 * built without running the tests again, uses the committed number.
 *
 * @param run     the number of tests run, the skipped ones included, as Maven counts them
 * @param skipped the number of skipped tests
 */
@DataMapping(value = "tests", required = true)
public record Tests(int run, int skipped) {

    /** The mark replaced by the number of tests run. */
    static final String RUN = "%tests%";

    /** The mark replaced by the number of skipped tests. */
    static final String SKIPPED = "%skipped%";

    /** Either mark. */
    private static final Pattern MARK = Pattern.compile(RUN + "|" + SKIPPED);

    /**
     * A piece of a text: plain text, or one of the numbers.
     *
     * @param text  the text of the piece
     * @param count true when the piece is a number of tests
     */
    public record Part(String text, boolean count) {
    }

    /**
     * Rejects numbers that no build can give.
     */
    public Tests {
        if (run < 1 || skipped < 0 || skipped > run) {
            throw new IllegalArgumentException("tests: impossible numbers (run " + run + ", skipped " + skipped + ")");
        }
    }

    /**
     * Cuts a text at its marks, for a line of a terminal: the template writes
     * each number in its own color, and escapes every piece as usual.
     *
     * @param text a line of a terminal of the data
     * @return the pieces in order, each mark replaced by its number
     */
    public List<Part> parts(String text) {
        List<Part> parts = new ArrayList<>();
        Matcher matcher = MARK.matcher(text);
        int start = 0;
        while (matcher.find()) {
            if (matcher.start() > start) {
                parts.add(new Part(text.substring(start, matcher.start()), false));
            }
            parts.add(new Part(number(matcher.group()), true));
            start = matcher.end();
        }
        if (start < text.length()) {
            parts.add(new Part(text.substring(start), false));
        }
        return parts;
    }

    /**
     * Replaces the marks of a text in Markdown with a badge around each number,
     * for a highlight of a project. A text without marks is returned as it is.
     *
     * @param text  a text of the data in Markdown
     * @param title the tooltip of the badge, in the language of the page
     * @return the text with the badges, in Markdown with inline HTML
     */
    public String badge(String text, String title) {
        return MARK.matcher(text).replaceAll(mark ->
                "<span class=\"live-count\" title=\"" + title + "\">" + number(mark.group()) + "</span>");
    }

    /**
     * Returns the number that a mark stands for.
     *
     * @param mark %tests% or %skipped%
     * @return the number of tests run, or of skipped tests
     */
    private String number(String mark) {
        return Integer.toString(RUN.equals(mark) ? run : skipped);
    }
}
