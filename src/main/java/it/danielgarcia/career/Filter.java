// src/main/java/it/danielgarcia/career/Filter.java

package it.danielgarcia.career;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

/**
 * One filter of the projects page, ready for the template: its definition, the name
 * of the same filter in the address of the other language, and its values in display
 * order. Built by {@link Career#filters(String)}.
 *
 * @param key        the field of {@link ProjectFilters} it reads
 * @param label      the name of the filter, on its button
 * @param param      the name of the filter in the address of the page
 * @param otherParam the name of the same filter in the address of the page in the other language
 * @param search     the hint shown in the empty search field
 * @param values     the values, the frequent ones first, then the others in alphabetical order
 */
public record Filter(String key, String label, String param, String otherParam, String search, List<Value> values) {

    /** A value shared by at least this many projects is shown at the top of its list. */
    static final int FREQUENT = 2;

    /**
     * One value of a filter.
     *
     * @param slug            the value in the address of the page (python, csharp, donnees-et-bi)
     * @param label           the value as shown
     * @param otherSlug       the same value in the address of the page in the other language
     * @param total           the number of projects that have this value
     * @param separatorBefore {@code true} for the first value after the frequent ones, which a thin line separates from them
     */
    public record Value(String slug, String label, String otherSlug, int total, boolean separatorBefore) {
    }

    /**
     * Turns a value into the word used for it in the address of the page: lower case,
     * without accents, words joined by hyphens ("Données et BI" gives donnees-et-bi,
     * "C#" csharp, ".NET" net, "CI/CD" ci-cd, "Newtonsoft.Json" newtonsoft-json).
     *
     * @param label the value as shown
     * @return the value as written in the address
     */
    public static String slug(String label) {
        String plain = Normalizer.normalize(label, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        String slug = plain.toLowerCase(Locale.ROOT)
                .replace("#", "sharp")
                .replace("+", "plus")
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        if (slug.isEmpty()) {
            throw new IllegalArgumentException("filters: no address word for the value " + label);
        }
        return slug;
    }
}
