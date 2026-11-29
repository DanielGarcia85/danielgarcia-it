// src/main/java/it/danielgarcia/career/Career.java

package it.danielgarcia.career;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import io.quarkiverse.roq.data.runtime.annotations.DataMapping;

/**
 * The content of the career section of the site, in every language, read from the data/career directory.
 *
 * @param byLanguage the content of each language, keyed by the language code taken from the file name (fr, en)
 */
@DataMapping(value = "career", type = DataMapping.Type.OBJECT_DIR, required = true)
public record Career(Map<String, CareerContent> byLanguage) {

    /**
     * Returns the content in the given language.
     *
     * @param language the language code, as used in the front matter of the pages (fr, en)
     * @return the content in this language, or {@code null} if there is no file for it
     */
    public CareerContent get(String language) {
        return byLanguage.get(language);
    }

    /**
     * Returns the filters of the projects page in the given language, with their values
     * and how many projects have each one. A value shared by at least two projects comes
     * first, the most shared first; the others follow in alphabetical order. Each value
     * also carries its word in the address of the other language, so that the language
     * switch keeps the filter: the values of the two languages are matched by their
     * place in the data, the same project and the same position in its list.
     *
     * @param language the language code (fr, en)
     * @return the filters, in the order of the data file
     */
    public List<Filter> filters(String language) {
        CareerContent content = get(language);
        String otherLanguage = byLanguage.keySet().stream().filter(code -> !code.equals(language)).findFirst().orElse(language);
        CareerContent other = get(otherLanguage);
        Collator collator = Collator.getInstance(Locale.forLanguageTag(language));
        collator.setStrength(Collator.SECONDARY);
        Comparator<String> alphabetical = Comparator.comparing(Career::sortKey, collator);

        List<Filter> filters = new ArrayList<>();
        for (int g = 0; g < content.filters().size(); g++) {
            FilterGroup group = content.filters().get(g);
            FilterGroup otherGroup = other.filters().get(g);
            Map<String, Integer> totals = new LinkedHashMap<>();
            Map<String, String> translations = new HashMap<>();
            for (int p = 0; p < content.projects().size(); p++) {
                List<String> values = content.projects().get(p).filtersOrNone().values(group.key());
                List<String> otherValues = other.projects().get(p).filtersOrNone().values(group.key());
                for (int v = 0; v < values.size(); v++) {
                    totals.merge(values.get(v), 1, Integer::sum);
                    translations.putIfAbsent(values.get(v), v < otherValues.size() ? otherValues.get(v) : values.get(v));
                }
            }
            List<String> frequent = totals.keySet().stream().filter(value -> totals.get(value) >= Filter.FREQUENT)
                    .sorted(Comparator.comparing((String value) -> -totals.get(value)).thenComparing(alphabetical)).toList();
            List<String> rare = totals.keySet().stream().filter(value -> totals.get(value) < Filter.FREQUENT)
                    .sorted(alphabetical).toList();
            List<Filter.Value> values = new ArrayList<>();
            for (String value : frequent) {
                values.add(new Filter.Value(Filter.slug(value), value, Filter.slug(translations.get(value)), totals.get(value), false));
            }
            for (int r = 0; r < rare.size(); r++) {
                String value = rare.get(r);
                values.add(new Filter.Value(Filter.slug(value), value, Filter.slug(translations.get(value)), totals.get(value),
                        r == 0 && !frequent.isEmpty()));
            }
            filters.add(new Filter(group.key(), group.label(), group.param(), otherGroup.param(), group.search(), List.copyOf(values)));
        }
        return filters;
    }

    /**
     * The text a value is sorted by: without the signs before its first letter, so that
     * .NET sorts with the N.
     */
    private static String sortKey(String value) {
        return value.replaceFirst("^[^\\p{L}\\p{N}]+", "");
    }
}
