<p align="center">
  <img src="docs/logo.svg" width="380" alt="danielgarcia.it">
</p>

<p align="center">
  <em>My CV and portfolio, in French and English: a static site generated in Java, tested on
  every build and deployed to my own server by a CI/CD pipeline.</em>
</p>

<p align="center">
  <a href="https://github.com/DanielGarcia85/danielgarcia-it/actions/workflows/build-and-publish-image.yml"><img src="https://img.shields.io/github/actions/workflow/status/DanielGarcia85/danielgarcia-it/build-and-publish-image.yml?branch=main&style=flat&label=CI" alt="CI status"></a>
  <a href="LICENSE"><img src="https://img.shields.io/github/license/DanielGarcia85/danielgarcia-it?style=flat" alt="License: MIT"></a>
  <a href="pom.xml"><img src="https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fraw.githubusercontent.com%2FDanielGarcia85%2Fdanielgarcia-it%2Fmain%2Fpom.xml&query=%2F%2F*%5Blocal-name()%3D%27maven.compiler.release%27%5D&label=Java&color=ED8B00&logo=openjdk&logoColor=white&style=flat" alt="Java version, read from pom.xml"></a>
  <a href="pom.xml"><img src="https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fraw.githubusercontent.com%2FDanielGarcia85%2Fdanielgarcia-it%2Fmain%2Fpom.xml&query=%2F%2F*%5Blocal-name()%3D%27quarkus.platform.version%27%5D&label=Quarkus&color=4695EB&logo=quarkus&logoColor=white&style=flat" alt="Quarkus version, read from pom.xml"></a>
  <a href="pom.xml"><img src="https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fraw.githubusercontent.com%2FDanielGarcia85%2Fdanielgarcia-it%2Fmain%2Fpom.xml&query=%2F%2F*%5Blocal-name()%3D%27roq.version%27%5D&label=Roq&color=0B6878&style=flat" alt="Roq version, read from pom.xml"></a>
  <img src="https://img.shields.io/badge/Docker-ghcr.io-2496ED?style=flat&logo=docker&logoColor=white" alt="Docker image on ghcr.io">
  <a href="https://danielgarcia.it"><img src="https://img.shields.io/badge/live-danielgarcia.it-0B6878?style=flat" alt="Live site: danielgarcia.it"></a>
</p>

<p align="center">
  <a href="https://danielgarcia.it">Live site</a> ·
  <a href="#features">Features</a> ·
  <a href="#how-it-works">How it works</a> ·
  <a href="#diagrams">Diagrams</a> ·
  <a href="#continuous-deployment">Deployment</a> ·
  <a href="#running-locally">Run it locally</a>
</p>

This repository holds the source code of [danielgarcia.it](https://danielgarcia.it), my CV and
portfolio site: my career, my projects and my skills, readable on the home page, with a large
card for every project. The site is also a project in its own right: I built it and run it like
a real software product, with automated tests, a Docker image, continuous deployment, a
protected `main` branch and monitored backups.

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/screenshots/home-dark.webp">
    <img src="docs/screenshots/home-light.webp" width="760" alt="Home page of danielgarcia.it: profile with photo, links and a console, then the first project cards">
  </picture>
</p>

---

## About the project

A personal project, from the first line of code to its operation in production: design,
development, deployment on my own server and day-to-day running. I started it in autumn 2026,
after my Bachelor in Business Information Technology at HEG Geneva, to apply for full stack,
DevOps and software engineering positions.

Two readers guided every choice. A recruiter, who needs to understand in a few seconds who I am
and what I have built. Then a developer or a technical lead, who opens a project, then the
code: this repository is meant to answer the questions that reader asks.

## Features

- **Two languages**: French at the root, English under `/en/`, with translated addresses
  (`/projets/`, `/en/projects/`). The `FR | EN` switch leads to the same page in the other
  language and brings the reader back to the section they were reading. No automatic redirect.
- **Home page**: profile, featured projects, career (experience, education, certifications),
  skills and spoken languages, and a panel that explains how the site is built.
- **Project cards** that open into **large cards** (native `<dialog>`): presentation, main
  image, highlights, frame and role, skills, links to the code, the live site, a download or the
  game. An address such as `/en/projects/#ge-trouve` opens the card directly.
- **Image carousel** with keyboard navigation, light videos loaded only when played.
- **A playable game**: SkyBurst, one of my projects, built with Unity and exported for the web,
  runs in a dialog from its card (desktop only, it is played with a keyboard).
- **Projects page with filters**: language, framework, database, infrastructure and domain.
  Each value shows how many projects would remain, the choice lives in the address so it can be
  shared, and it survives a change of language.
- **About page**: how the site works, with terminals that replay the real commands and the
  architecture diagrams, which open in a dialog and zoom.
- **Light and dark themes**, following the system setting, with a button to switch.
- **Readable without JavaScript**: all the content is in the generated HTML; the scripts only
  add comfort (dialogs, menu, filters).
- **Accessibility first**: keyboard use, visible focus, a skip link, contrast of at least 4.5:1
  in both themes, a typeface designed for legibility, reduced motion respected.
- **The footer shows the version**: the commit the image was built from, linked to GitHub, and
  the date of the build.

## Tech stack

| Layer | Technologies |
|---|---|
| Generation | Java 25 (Eclipse Temurin), Quarkus, Roq (static site generator built on Quarkus), Qute templates, Maven through the Maven Wrapper |
| Data | YAML files, one per language, read and checked at build time by Java records |
| Interface | HTML and Sass written by hand, a few small scripts in plain JavaScript, no framework and no library. The Quarkus Web Bundler compiles and bundles them during the Maven build, without Node or npm. Fonts: Atkinson Hyperlegible Next and Mono, self-hosted |
| Tests | JUnit, RestAssured and the Roq testing library, on the generated site |
| Delivery | Docker (two-stage image, served by Nginx), GitHub Actions, GitHub Container Registry (ghcr.io), Dependabot |
| Operations | Linux VPS at Infomaniak (Switzerland), Docker Compose, Nginx reverse proxy with Let's Encrypt, systemd timers, restic backups to Swiss Backup, Healthchecks.io |

Every dependency and Maven plugin is pinned to an exact version in [`pom.xml`](pom.xml), the
Maven version in [`.mvn/wrapper/maven-wrapper.properties`](.mvn/wrapper/maven-wrapper.properties),
and the GitHub Actions by full commit. The Docker base images follow their patch releases
(`eclipse-temurin:25-jdk-noble`, `nginx:stable-alpine`) and are refreshed by the weekly rebuild.

## How it works

The site is **static**: every page is generated once, at build time, then served as is. There
is no database and no code running on each visit.

<details>
<summary><b>Diagram: how the pages are built from the data</b> (click to expand)</summary>

![Overview: from the YAML data and the templates to the generated pages](public/diagrams/pages-from-data.svg)

</details>

- **The content is data.** My career, projects, contact details and the texts of the About and
  privacy pages live in YAML files under `data/`, one per language (`fr.yml`, `en.yml`). Roq reads
  them into **Java records** (`@DataMapping`), whose compact constructors check every entry: a
  missing field, an end date before its start, a link without `https://` or an unknown key
  **makes the build fail**, before the error can reach production.
- **Both languages are checked against each other.** Tests compare the French and English files:
  same entries, same order, same dates, links and filters. A forgotten translation fails the
  build.
- **One layout for every page.** `templates/layouts/page.html` holds the `<head>`, the header,
  `<main>` and the footer. Each page in `content/` only declares its title, description,
  language (`lang`) and the address of its translation (`translation`) in its front matter, then
  includes its sections from `templates/partials/`. The interface texts (menu, buttons, labels)
  come from `data/i18n/`.
- **Images are found, not listed.** `ProjectImages` lists the files of
  `public/images/projets/<id>/` at build time: adding an image to a project needs no code, only
  its description in both languages, which the build requires.
- **The build knows its version.** The workflow passes the commit and its subject to the
  Docker build; the `Build` bean shows them in the footer and in the console of the profile.
- **Numbers that follow the code.** A JUnit listener writes the number of tests of the last full
  run to `data/tests.yml`; the texts that quote it (the About page, the card of this project)
  read it from there.
- **The style is written by hand** in Sass, one file per part of the page, with every colour in a
  single file of tokens (`web/_tokens.scss`), which a test enforces.

## Diagrams

All drawn from the code, in [`public/diagrams/`](public/diagrams). The site serves them too: they
open from the [About page](https://danielgarcia.it/en/about/). The overview comes first; it
points to two detailed diagrams.

| Diagram | What it shows |
|---|---|
| [How the pages are built from the data](public/diagrams/pages-from-data.svg) | Overview: the YAML data, the Java records that check it, the templates and the generated pages. |
| [From the YAML data to Java records](public/diagrams/yaml-to-java-records.svg) | Detail: the Maven phases, how Roq reads a YAML file into records, and where the build fails on bad data. |
| [How a page is rendered and its language chosen](public/diagrams/page-rendering-and-i18n.svg) | Detail: a page from its front matter to the HTML, through the layout, the partials and the files of its language. |
| [From the command to the HTML pages](public/diagrams/build-and-run.svg) | What starts when a command is typed: the Maven Wrapper, Maven, the JVM, Quarkus and Roq. |
| [From a commit to production](public/diagrams/ci-cd-and-deployment.svg) | The workflow, the pull request to `main`, the images on ghcr.io, and how the server updates itself. |
| [The server and its operation](public/diagrams/server-and-operations.svg) | What surrounds the container on the server: firewalls, reverse proxy, timers, backups and monitoring. |

## Continuous deployment

<details>
<summary><b>Diagram: from a commit to production</b> (click to expand)</summary>

![From a commit to production: workflow, pull request, images on ghcr.io and the server update](public/diagrams/ci-cd-and-deployment.svg)

</details>

- I work on `develop`. Every push that changes what goes into the image runs the workflow
  ([`build-and-publish-image.yml`](.github/workflows/build-and-publish-image.yml)): the `test`
  job runs `./mvnw verify`, then the `build` job builds the Docker image, to check that it still
  builds, without publishing it.
- **A release is a pull request from `develop` to `main`.** A ruleset protects `main`: no direct
  push, no force push, no deletion, and a merge only through a pull request whose `test` and
  `build` checks have passed. It applies to me too.
- The merge into `main` is my last action. The workflow tests the site again, builds the image
  and publishes it on ghcr.io under two tags: `sha-<commit>`, which never changes, and `latest`.
- **The server pulls, GitHub never connects to it.** A systemd timer checks every two minutes
  whether `latest` has changed; if so, it pulls the image, replaces the container and removes
  the old image. The server holds no copy of the code and no GitHub token. The site is down for a
  second or two.
- **Every Monday**, the image of `main` is rebuilt from the latest base images, tested and
  published again, so the site gets the security fixes of Nginx, Alpine and Java even when I do
  not touch it. If the rebuild fails, nothing is published.
- **Dependabot** opens a pull request to `develop` for every update of the Maven dependencies,
  of the Maven Wrapper and of the GitHub Actions. I review each one before merging it; nothing
  merges on its own.
- **Rolling back** is one line on the server (`IMAGE_TAG=sha-<commit>`): the next run of the
  timer puts that version back online.
- The server configuration (the Compose file, the systemd units, the reverse proxy) is backed up
  every night with restic, encrypted, to Infomaniak's Swiss Backup. A failed or missing backup
  raises an alert, and the restore is tested every quarter.

## Security choices

- **No backend, nothing to inject into**: the image contains Nginx and the generated pages only.
  No Java, no database, no secret.
- **A strict Content Security Policy** on every response: scripts, styles, fonts and images
  come from the site itself, `object-src 'none'`, and the site can only be framed by itself.
  WebAssembly is allowed only under `/jeux/`, the folder of the game. Also `nosniff`, a
  `Referrer-Policy`, and no Nginx version in the headers.
- **HTTPS only**, with HSTS, set by the reverse proxy of the server, the only entry point.
- **Nothing from outside**: no CDN, no external font, no analytics, no cookie. The only browser
  storage is the chosen theme (`localStorage`) and, during a change of language, the position in
  the page (`sessionStorage`), as the privacy page explains.
- **No secret anywhere**: the workflow only uses the temporary `GITHUB_TOKEN`, with
  `contents: read` by default and `packages: write` for the build job only. The actions are
  pinned by full commit.
- **Personal data kept to the minimum**: the pages show my city and a professional e-mail
  address, never a phone number or a postal address. The names of my references stay out of the
  pages.
- **The server is closed by default**: SSH with a key only, two firewalls, fail2ban and
  automatic security updates. The name and address of the server, and its system configuration,
  are not in this repository.

## Running locally

Requirements: Git and a JDK 25 (Eclipse Temurin, for example). The Maven Wrapper downloads
Maven and the dependencies on the first run.

```bash
git clone https://github.com/DanielGarcia85/danielgarcia-it.git
cd danielgarcia-it

./mvnw quarkus:dev                    # development mode with live reload: http://localhost:8080
./mvnw clean verify                   # the tests (they generate and serve the whole site)

# Generate the static site into target/roq/
QUARKUS_ROQ_GENERATOR_BATCH=true ./mvnw package quarkus:run
```

On Windows, use `.\mvnw.cmd`, and set the variable with
`$env:QUARKUS_ROQ_GENERATOR_BATCH = "true"` before the generation.

**The Docker image**, as it runs in production:

```bash
docker build -t danielgarcia-it:local .
docker run --rm -p 8088:80 danielgarcia-it:local    # http://localhost:8088
```

## Tests

The tests start Quarkus, let Roq generate the whole site, serve the generated files as Nginx
will, and check them as a visitor would. They run on every build: locally, in GitHub Actions on
every push and pull request, and in a local Docker build.

| Test | What it checks |
|---|---|
| `SiteTest` | Every page in both languages: status, language, sections, header, menu, footer, links to the CV and between pages, the game and its files, and every internal link of the site |
| `CareerTest` | Both languages have the same entries in the same order; entries are complete, summaries short enough, filters consistent; bad links are refused |
| `ContactTest`, `AboutTest`, `PrivacyTest` | The same structure in both languages for the other data |
| `ProjectImagesTest` | Every image is described in both languages, and every description has its image |
| `ColorTokensTest` | No colour value in the styles and templates outside `web/_tokens.scss` (brand icons excepted) |
| `FrenchSpacesTest` | Non-breaking spaces before `:` `;` `!` `?` and inside `« »` in the French texts |
| `TestsTest` | The replacement of the test counts in the texts |

The tests check **the structure, never the wording**: a sentence can be rewritten without
touching a test, but a section that disappears is caught. The number of tests of the last full
run is in [`data/tests.yml`](data/tests.yml).

## Repository structure

```
danielgarcia-it/
├── .github/
│   ├── workflows/build-and-publish-image.yml   test, build and publish the image
│   └── dependabot.yml                          weekly updates of Maven and the actions
├── config/application.properties               Quarkus and Roq settings
├── content/                                    one file per page (French at the root, English under en/)
├── data/
│   ├── career/, contact/, about/, privacy/     the content, fr.yml and en.yml
│   ├── i18n/                                   the interface texts, fr.yml and en.yml
│   └── tests.yml                               number of tests, written by the tests
├── templates/
│   ├── layouts/page.html                       the one page layout
│   └── partials/                               header, footer, sections, cards, icons
├── web/                                        Sass, scripts and fonts, bundled at build time
├── public/                                     served as is: CV in PDF, images, diagrams, the game
├── src/
│   ├── main/java/it/danielgarcia/              records of the data, images, build information
│   └── test/java/it/danielgarcia/              the tests
├── docs/                                       visual direction, mockups, logo and screenshots
├── Dockerfile, nginx.conf                      the image: Maven build, then Nginx
├── docker-compose.yml                          the container on the server
└── pom.xml, mvnw, mvnw.cmd, .mvn/              the build
```

## Known limitations

- The JavaScript has no automated tests (it would need a real browser); I check it by hand.
- The link check is skipped when the path of the project contains a `#`, which the link checker
  cannot read; it always runs in GitHub Actions and in Docker.
- No HTML validation or Lighthouse run in the pipeline yet.
- Every response is sent with `Cache-Control: no-cache`: the fingerprinted files of the bundle
  could be cached for a long time, which is not done yet.
- The CVs in PDF (`public/cv/`) are not generated from the data: I edit them separately and keep
  them in line with the site by hand.
- The images published on ghcr.io pile up (one per release, one per Monday); nothing cleans
  them yet.
- The Web build of SkyBurst is in the repository (`public/jeux/`); its largest file stays below
  GitHub's file size limit, but it makes a clone heavier.
- GitHub may delay or skip the Monday rebuild when its runners are busy.

## Use of AI

I built this site with the help of Claude (Anthropic) as a development assistant.

## License

- **Code**: [MIT](LICENSE), © 2026 Daniel Garcia.
- **Content**: all rights reserved, not covered by the MIT license: the texts of the site
  (`content/`, `data/`), my photo, the CVs in PDF (`public/cv/`), the images of my projects
  (`public/images/`) and the Web build of SkyBurst (`public/jeux/`).
- **Sound effects of SkyBurst**: from the Unity Asset Store, used in the game under the Asset
  Store EULA; they are not mine and are not covered by the licenses above.
- **Fonts**: Atkinson Hyperlegible Next and Mono, by the Braille Institute of America, under the
  SIL Open Font License 1.1 (`web/_fonts/OFL.txt`).
