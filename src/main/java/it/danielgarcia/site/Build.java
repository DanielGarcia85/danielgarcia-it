// src/main/java/it/danielgarcia/site/Build.java

package it.danielgarcia.site;

import java.time.LocalDate;
import java.time.Year;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import org.eclipse.microprofile.config.inject.ConfigProperty;

/**
 * Facts about the build of the site, for the templates: {cdi:build.year},
 * {cdi:build.version}, {cdi:build.shortCommit}, {cdi:build.subject},
 * {cdi:build.date(lang)}. The site is static, so they are
 * the facts of the moment the pages are generated; the weekly rebuild of the
 * image keeps the year and the date current.
 * <p>
 * The commit comes from the SITE_COMMIT variable, which the Dockerfile sets from
 * its COMMIT argument, given by the workflow (the commit it builds). Without it,
 * locally or in the tests, there is no version. The subject of the commit (the
 * first line of its message) comes the same way, from SITE_SUBJECT and the
 * SUBJECT argument; the console of the profile shows it.
 */
@Named("build")
@ApplicationScoped
public class Build {

    /** The time zone of the site: Geneva. */
    private static final ZoneId ZONE = ZoneId.of("Europe/Zurich");

    /** The length of the short form of a commit, as in the tags of the image (sha-90f3fa1). */
    private static final int SHORT = 7;

    @Inject
    @ConfigProperty(name = "site.commit")
    Optional<String> commit;

    @Inject
    @ConfigProperty(name = "site.subject")
    Optional<String> subject;

    /**
     * Returns the current year, for the copyright of the footer.
     *
     * @return the year of the build, in Geneva
     */
    public int year() {
        return Year.now(ZONE).getValue();
    }

    /**
     * Returns the full commit the site was built from.
     *
     * @return the 40 hexadecimal digits of the commit, or {@code null} without one
     */
    public String commit() {
        return commit.map(String::trim).filter(value -> value.matches("[0-9a-f]{40}")).orElse(null);
    }

    /**
     * Returns the version of the site, as the tag of its image in the registry.
     *
     * @return sha- and the first seven digits of the commit, or {@code null} without one
     */
    public String version() {
        String hash = shortCommit();
        return hash == null ? null : "sha-" + hash;
    }

    /**
     * Returns the short form of the commit, as git log --oneline writes it.
     *
     * @return the first seven digits of the commit, or {@code null} without one
     */
    public String shortCommit() {
        String full = commit();
        return full == null ? null : full.substring(0, SHORT);
    }

    /**
     * Returns the subject of the commit the site was built from.
     *
     * @return the first line of its message, or {@code null} without a commit or a subject
     */
    public String subject() {
        if (commit() == null) {
            return null;
        }
        return subject.map(String::trim).filter(value -> !value.isEmpty()).orElse(null);
    }

    /**
     * Returns the day of the build, written for the given language: 29.11.2026 in
     * French, 29 November 2026 in English.
     *
     * @param language the language code (fr, en)
     * @return the day the pages were generated, in Geneva
     */
    public String date(String language) {
        DateTimeFormatter format = "fr".equals(language)
                ? DateTimeFormatter.ofPattern("dd.MM.yyyy")
                : DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
        return LocalDate.now(ZONE).format(format);
    }
}
