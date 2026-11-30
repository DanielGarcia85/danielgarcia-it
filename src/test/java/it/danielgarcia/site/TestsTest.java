// src/test/java/it/danielgarcia/site/TestsTest.java

package it.danielgarcia.site;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Checks the replacement of the marks by the number of tests, in a line of a
 * terminal and in a text in Markdown, and that impossible numbers are rejected. Without Quarkus: the record is built by hand.
 */
class TestsTest {

    @Test
    void marksAreReplacedAndImpossibleNumbersRejected() {
        Tests tests = new Tests(45, 1);
        assertEquals(List.of(new Tests.Part("Tests run: ", false), new Tests.Part("45", true),
                new Tests.Part(", Skipped: ", false), new Tests.Part("1", true)),
                tests.parts("Tests run: %tests%, Skipped: %skipped%"));
        assertEquals(List.of(new Tests.Part("no mark", false)), tests.parts("no mark"));
        assertEquals("the <span class=\"live-count\" title=\"Tests\">45</span> tests",
                tests.badge("the %tests% tests", "Tests"));
        assertEquals("no mark", tests.badge("no mark", "Tests"));
        assertThrows(IllegalArgumentException.class, () -> new Tests(0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Tests(3, 4));
    }
}
