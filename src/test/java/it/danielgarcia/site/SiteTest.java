// src/test/java/it/danielgarcia/site/SiteTest.java
package it.danielgarcia.site;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import io.quarkiverse.roq.testing.RoqAndRoll;
import io.quarkiverse.roq.testing.RoqLinks;
import io.quarkus.test.junit.QuarkusTest;

/**
 * SiteTest — tests of the generated site, as Nginx will serve it.
 * <p>
 * ───────────────────────────────────────────────────────────────────────────
 * <p>
 * {@code @RoqAndRoll} generates the site into target/roq, serves those files on
 * port 8082 and points RestAssured at that server: every test reads the real
 * output, not the running Quarkus application.
 * <p>
 * The tests check the structure of the pages, by the identifiers of their
 * sections and the addresses of their links, never the texts of the data: the
 * data have their own tests. Each test runs once per language.
 */
@QuarkusTest
@RoqAndRoll
class SiteTest {

    @ParameterizedTest
    @CsvSource({
            "/,    fr, /cv/daniel-garcia-cv-fr.pdf, /projets/,     /a-propos/",
            "/en/, en, /cv/daniel-garcia-cv-en.pdf, /en/projects/, /en/about/"
    })
    void homePage(String path, String language, String cv, String projectsPage, String aboutPage) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<html lang=\"" + language + "\">"))
                .body(containsString("id=\"profile-name\""))
                .body(containsString("id=\"compact-profile\" hidden"))
                .body(containsString("href=\"" + cv + "\""))
                .body(containsString("id=\"projects\""))
                .body(containsString("id=\"details-marketech\""))
                .body(not(containsString("id=\"project-projet-bi-covid\"")))
                .body(containsString("<a class=\"button button-highlight\" href=\"" + projectsPage + "\">"))
                .body(containsString("id=\"career\""))
                .body(containsString("id=\"education\""))
                .body(containsString("id=\"certifications\""))
                .body(containsString("id=\"skills\""))
                .body(containsString("id=\"languages\""))
                .body(containsString("id=\"about\""))
                .body(containsString("<a class=\"button button-highlight\" href=\"" + aboutPage + "\">"))
                .body(containsString("href=\"mailto:"))
                .body(containsString("/static/bundle/app-"));
    }

    @ParameterizedTest
    @CsvSource({
            "/projets/,     fr, langage,  language",
            "/en/projects/, en, language, langage"
    })
    void projectsPage(String path, String language, String param, String otherParam) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<html lang=\"" + language + "\">"))
                .body(not(containsString("id=\"compact-profile\" hidden")))
                .body(containsString("id=\"featured-projects\""))
                .body(containsString("id=\"project-marketech\""))
                .body(containsString("id=\"other-projects\""))
                .body(containsString("id=\"project-projet-bi-covid\""))
                .body(containsString("class=\"project-filters\""))
                .body(containsString("data-param=\"" + param + "\" data-other-param=\"" + otherParam + "\""))
                .body(containsString("data-language=\"python typescript\""))
                .body(containsString("id=\"details-danielgarcia-it\""))
                .body(containsString("class=\"card-logo\""))
                .body(containsString("/images/projets/ge-trouve/principale-800.webp 800w"))
                .body(containsString("id=\"carousel-skyburst\""))
                .body(containsString("04-partie.webm"))
                .body(containsString("id=\"game-skyburst\" class=\"game\""))
                .body(containsString("aria-controls=\"game-skyburst\""))
                .body(not(containsString("%tests%")))
                .body(containsString("class=\"filter-separator\""));
    }

    @ParameterizedTest
    @CsvSource({
            "/a-propos/, fr",
            "/en/about/, en"
    })
    void aboutPage(String path, String language) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<html lang=\"" + language + "\">"))
                .body(containsString("href=\"" + path + "\" aria-current=\"page\""))
                .body(containsString("id=\"technologies\""))
                .body(containsString("id=\"delivery\""))
                .body(containsString("id=\"backups\""))
                .body(containsString("id=\"source-code\""))
                .body(containsString("<details class=\"terminal\">"))
                .body(containsString("Tests run: "))
                .body(not(containsString("%tests%")))
                .body(not(containsString("%skipped%")));
    }

    @ParameterizedTest
    @CsvSource({
            "/confidentialite/, fr",
            "/en/privacy/,      en"
    })
    void privacyPage(String path, String language) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<html lang=\"" + language + "\">"))
                .body(containsString("id=\"summary\""))
                .body(containsString("id=\"logs\""))
                .body(containsString("id=\"email\""))
                .body(containsString("class=\"updated\""))
                .body(containsString("href=\"mailto:"));
    }

    @ParameterizedTest
    @CsvSource({
            "/404.html,    fr",
            "/en/404.html, en"
    })
    void notFoundPage(String path, String language) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<html lang=\"" + language + "\">"));
    }

    @ParameterizedTest
    @CsvSource({
            "/,                 /,    /confidentialite/",
            "/projets/,         /,    /confidentialite/",
            "/a-propos/,        /,    /confidentialite/",
            "/confidentialite/, /,    /confidentialite/",
            "/404.html,         /,    /confidentialite/",
            "/en/,              /en/, /en/privacy/",
            "/en/projects/,     /en/, /en/privacy/",
            "/en/about/,        /en/, /en/privacy/",
            "/en/privacy/,      /en/, /en/privacy/",
            "/en/404.html,      /en/, /en/privacy/"
    })
    void headerAndFooter(String path, String home, String privacy) {
        given().get(path).then()
                .statusCode(200)
                .body(containsString("<a class=\"skip-link\" href=\"#content\">"))
                .body(containsString("<main id=\"content\">"))
                .body(containsString("id=\"compact-profile\""))
                .body(containsString("id=\"menu\""))
                .body(containsString("href=\"" + home + "#projects\""))
                .body(containsString("<script src=\"/theme.js\"></script>"))
                .body(containsString("<link rel=\"icon\" href=\"/favicon.svg\" type=\"image/svg+xml\">"))
                .body(containsString("id=\"theme-switch\""))
                .body(containsString("id=\"menu-button\""))
                .body(containsString("href=\"" + home + "#certifications\""))
                .body(containsString("<footer>"))
                .body(containsString("class=\"footer-legal\""))
                .body(containsString("class=\"footer-version\""))
                .body(containsString("© 20"))
                .body(containsString("href=\"" + privacy + "\""))
                .body(containsString("target=\"_blank\" rel=\"noopener\">"))
                .body(containsString("class=\"visually-hidden\""));
    }

    @Test
    void iconsAreServed() {
        for (String file : new String[] { "/favicon.ico", "/favicon.svg", "/apple-touch-icon.png" }) {
            given().head(file).then().statusCode(200);
        }
    }

    @Test
    void gameIsServed() {
        given().get("/jeux/skyburst/").then()
                .statusCode(200)
                .body(containsString("Build/SkyBurst_Web.loader.js"))
                .body(containsString("jouer.js"));
        for (String file : new String[] { "jouer.js", "jouer.css", "Build/SkyBurst_Web.loader.js",
                "Build/SkyBurst_Web.framework.js", "Build/SkyBurst_Web.wasm", "Build/SkyBurst_Web.data" }) {
            given().head("/jeux/skyburst/" + file).then().statusCode(200);
        }
    }

    @Test
    void noBrokenInternalLink() {
        // The link checker builds file URIs without encoding '#', so under a path that
        // contains '#' every link looks broken: the check is skipped there.
        assumeFalse(System.getProperty("user.dir").contains("#"),
                "Project path contains '#': the link checker cannot read it");
        assertTrue(RoqLinks.checkInternal().isEmpty(), "Broken internal links: see the test log");
    }
}
