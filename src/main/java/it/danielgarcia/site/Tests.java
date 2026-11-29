// src/main/java/it/danielgarcia/site/Tests.java

package it.danielgarcia.site;

import io.quarkiverse.roq.data.runtime.annotations.DataMapping;

/**
 * The number of tests of the last full local build, read from data/tests.yml,
 * for the texts that quote it: {cdi:tests.fill(text)}. The file is written by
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

    /**
     * Rejects numbers that no build can give.
     */
    public Tests {
        if (run < 1 || skipped < 0 || skipped > run) {
            throw new IllegalArgumentException("tests: impossible numbers (run " + run + ", skipped " + skipped + ")");
        }
    }

    /**
     * Replaces the marks of a text with the numbers: %tests% with the tests run,
     * %skipped% with the skipped ones. A text without marks is returned as it is.
     *
     * @param text a text of the data, such as a line of a terminal or a highlight
     * @return the text with the numbers
     */
    public String fill(String text) {
        return text.replace(RUN, Integer.toString(run)).replace(SKIPPED, Integer.toString(skipped));
    }
}
