// src/test/java/it/danielgarcia/site/TestCountListener.java

package it.danielgarcia.site;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

/**
 * Counts the tests as Maven does (every test run, the skipped ones included, and
 * each case of a parameterized test) and, at the end of a run where they all
 * passed, writes the numbers into data/tests.yml, which the site quotes.
 * <p>
 * Registered with JUnit by META-INF/services, so it is told of every run, but it
 * writes only in a full Maven build: the file comes from the configuration of
 * Surefire in pom.xml, and a run limited by -Dtest leaves it alone. A run from an
 * IDE or the continuous tests of quarkus:dev, which may run only some tests,
 * therefore never change the file.
 */
public class TestCountListener implements TestExecutionListener {

    /** The system property, set by Surefire, that names the file to write. */
    static final String FILE = "danielgarcia.tests.file";

    /** The system property, set by Surefire, that holds the -Dtest filter of the run, if any. */
    static final String FILTER = "danielgarcia.tests.filter";

    // Shared by every run of the build: the totals are those of the whole build
    private static final AtomicInteger PASSED = new AtomicInteger();
    private static final AtomicInteger SKIPPED = new AtomicInteger();
    private static final AtomicInteger FAILED = new AtomicInteger();

    @Override
    public void executionSkipped(TestIdentifier test, String reason) {
        if (test.isTest()) {
            SKIPPED.incrementAndGet();
        }
    }

    @Override
    public void executionFinished(TestIdentifier test, TestExecutionResult result) {
        if (!test.isTest()) {
            return;
        }
        switch (result.getStatus()) {
            case SUCCESSFUL -> PASSED.incrementAndGet();
            // A test stopped by an assumption: Maven counts it as skipped
            case ABORTED -> SKIPPED.incrementAndGet();
            case FAILED -> FAILED.incrementAndGet();
        }
    }

    @Override
    public void testPlanExecutionFinished(TestPlan plan) {
        String file = System.getProperty(FILE);
        String filter = System.getProperty(FILTER, "");
        // Unset, Maven leaves the expression itself: ${test}
        boolean filtered = !filter.isBlank() && !filter.startsWith("${");
        if (file == null || file.isBlank() || filtered || FAILED.get() > 0 || PASSED.get() == 0) {
            return;
        }
        int run = PASSED.get() + SKIPPED.get();
        Path path = Path.of(file);
        try {
            String content = Files.readString(path, StandardCharsets.UTF_8);
            String updated = content
                    .replaceFirst("(?m)^run: .*$", "run: " + run)
                    .replaceFirst("(?m)^skipped: .*$", "skipped: " + SKIPPED.get());
            if (!updated.equals(content)) {
                Files.writeString(path, updated, StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("tests: cannot update " + path, e);
        }
    }
}
