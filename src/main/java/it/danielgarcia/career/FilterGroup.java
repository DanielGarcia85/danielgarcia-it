// src/main/java/it/danielgarcia/career/FilterGroup.java

package it.danielgarcia.career;

/**
 * One filter of the projects page, as written in data/career/&lt;lang&gt;.yml: its
 * name, the name of its parameter in the address, and the hint of its search field.
 *
 * @param key    the field of {@link ProjectFilters} it reads (language, framework, database, infra, domain)
 * @param label  the name of the filter, on its button
 * @param param  the name of the filter in the address of the page (/projets/?langage=python)
 * @param search the hint shown in the empty search field of the filter
 */
public record FilterGroup(String key, String label, String param, String search) {

    /**
     * Rejects a key that is not a field of {@link ProjectFilters} and a parameter that
     * would not stay readable in an address.
     */
    public FilterGroup {
        if (!ProjectFilters.KEYS.contains(key)) {
            throw new IllegalArgumentException("filters: unknown key " + key);
        }
        if (param == null || !param.matches("[a-z]+(-[a-z]+)*")) {
            throw new IllegalArgumentException("filters: " + key + ": parameter must be lower case words with hyphens (" + param + ")");
        }
    }
}
