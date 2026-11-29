// src/main/java/it/danielgarcia/career/ProjectFilters.java

package it.danielgarcia.career;

import java.util.List;

/**
 * The values of a project in each filter of the projects page. They are chosen by
 * hand, not taken from the stack: a filter is only useful if its values are shared
 * by several projects and are the words a recruiter types. The values are the same
 * in every language, except the domains, which are translated.
 *
 * @param language  the programming languages
 * @param framework the frameworks, libraries and tools
 * @param database  the databases
 * @param infra     the infrastructure and DevOps tools
 * @param domain    the domains of the project (Web, Desktop application), translated
 */
public record ProjectFilters(List<String> language, List<String> framework, List<String> database, List<String> infra, List<String> domain) {

    /** The keys of the filters, in display order; each one is a field of this record. */
    public static final List<String> KEYS = List.of("language", "framework", "database", "infra", "domain");

    /**
     * Replaces a missing list with an empty one, so that a project without a database
     * can leave the field out.
     */
    public ProjectFilters {
        language = language == null ? List.of() : List.copyOf(language);
        framework = framework == null ? List.of() : List.copyOf(framework);
        database = database == null ? List.of() : List.copyOf(database);
        infra = infra == null ? List.of() : List.copyOf(infra);
        domain = domain == null ? List.of() : List.copyOf(domain);
    }

    /** No value in any filter: a project without the field. */
    static final ProjectFilters NONE = new ProjectFilters(null, null, null, null, null);

    /**
     * Returns the values of one filter.
     *
     * @param key one of {@link #KEYS}
     * @return the values of the project in this filter, possibly empty
     */
    public List<String> values(String key) {
        return switch (key) {
            case "language" -> language;
            case "framework" -> framework;
            case "database" -> database;
            case "infra" -> infra;
            case "domain" -> domain;
            default -> throw new IllegalArgumentException("unknown filter: " + key);
        };
    }
}
