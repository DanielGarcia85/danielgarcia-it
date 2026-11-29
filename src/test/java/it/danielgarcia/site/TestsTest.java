// src/test/java/it/danielgarcia/site/TestsTest.java

package it.danielgarcia.site;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Checks the replacement of the marks by the number of tests, and that impossible
 * numbers are rejected. Without Quarkus: the record is built by hand.
 */
class TestsTest {

    @Test
    void marksAreReplacedAndImpossibleNumbersRejected() {
        Tests tests = new Tests(45, 1);
        assertEquals("[INFO] Tests run: 45, Failures: 0, Errors: 0, Skipped: 1",
                tests.fill("[INFO] Tests run: %tests%, Failures: 0, Errors: 0, Skipped: %skipped%"));
        assertEquals("no mark", tests.fill("no mark"));
        assertThrows(IllegalArgumentException.class, () -> new Tests(0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Tests(3, 4));
    }
}
