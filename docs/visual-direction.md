# Visual direction

The directions of the look of danielgarcia.it, and what is in place. They guide every style of
the site, but they are directions, not rules to apply to the letter: when the site and this
file disagree after a choice made on the real pages, the site is right, and this file follows.

The mockups of `docs/mockups/` show these rules applied: `home.html` for the home page, and the
two ideas kept for later (see [Kept for later](#kept-for-later)). Their texts are examples: the
content of the site comes from `data/contact/` and `data/career/`, which are authoritative.

## Direction

**Accessibility first.** Every choice is made so that the site is easy to read, to use with a
keyboard or a screen reader, and on a phone, and can be justified by that. On top of it, a
style with energy: a large name, a petrol gradient, colored marks, and a few nods to the
terminal (my DevOps side), never as decoration alone.

## Structure

### Grid

- `<main>` is a grid of three columns: the content in the middle column, 1320 px wide at most
  with 24 px gutters on each side; the bands that cross the whole width (the profile) span all
  three. The header and the footer align their content the same way.
- Running text is never wider than 80 characters.
- The reading order is always the order of the HTML. Under 760 px wide, the projects go to one
  per row; under 900 px, the skills go to two columns.

### Header

- One header for the whole site, always at the top of the screen, 68 px high, separated from
  the page by a thin line (`--line`) across the whole width. It always stays on one line.
- **On the right, the menu, which never moves**: Profile, Projects, Career, Skills, About,
  then the FR | EN switch and the light / dark button. On the projects page and the About page,
  the entry of the page is bold and underlined (`aria-current="page"`).
  - Profile goes back to the top of the home page. About leads to the About page itself; the
    panel "About this site" at the end of the home page also leads there.
  - Career opens a small submenu of its three parts (Professional experience, Education,
    Certifications), just under the header, with the rule of the cards at the top. It closes
    after a choice, with Escape, with a click outside or when the focus leaves it. In the list
    of the "Menu" button, it opens in place, indented. Without JavaScript, Career leads to the
    section.
  - The menu marks the section being read: underline in `--accent` and bold, with
    `aria-current="location"`. An entry that was clicked stays marked as long as its section is
    on screen, even when the section is too short to reach the top.
  - The FR | EN switch is a pair of buttons in one frame; the current language is filled
    (`--accent-fill`, white text, `--accent-edge` border) and bold. It leads to the same page in
    the other language (the French and English pages, each with its own `lang`), at the same
    place in the page: the same section, part or project. In the mockup, it swaps the texts in
    place.
  - The light / dark button names the theme it switches to ("Dark" in the light theme, "Light"
    in the dark one). The buttons have a fixed width, so that nothing moves when the language or
    the theme changes.
- **On the left, the compact profile**: small round photo (40 px), name, title, then GitHub,
  LinkedIn, e-mail and CV. On the home page, it is hidden while the buttons of the large profile
  are on screen, and appears as soon as they leave it; while hidden, its links are out of the
  keyboard order (they are already in the large profile). On the other pages, it is always
  there.
- When the room gets short, the compact profile gives up its parts, one at a time, never the
  menu: first its title, then its buttons, then its photo; the name always stays. It does so
  only when the name would be cut or the profile would run under the menu: the room depends on
  the language and on the size of the text, so it is measured (`web/header.js`), not set by
  fixed widths. Under 910 px, the menu entries fold into a "Menu" button, which opens them as a
  list under the header (`aria-expanded`); the buttons of the profile then stay gone, so that
  nothing comes back while the window narrows. Without JavaScript, fixed widths do the same work.
- The site has **three animations only**: the appearance of the compact profile (a fade of
  0.2 s), the lift of a project card on hover (0.2 s) and the triangle of a folded terminal,
  all turned off when the visitor asks for reduced motion (`prefers-reduced-motion`).
- Without JavaScript, nothing breaks: the compact profile stays hidden on the home page and the
  menu stays reachable.
- The header never hides the element that has the keyboard focus (WCAG 2.4.11):
  `scroll-padding-top` keeps it below. On a low screen or under strong zoom, the header stops
  being fixed.
- A "Skip to content" link is the first element of the page, visible when it gets the focus.

### Footer

A dark band across the whole width, in the colors of the console, under a thick accent rule,
in small text (choice of Daniel, 27.11.2026, in the spirit of MarkeTech): on the left, a link to
the source code of the site, and under it, in the mono font, the version in production and the
day of the build ("Version `sha-90f3fa1` · construite le 29.11.2026", the version linked to its
commit on GitHub; "Version de développement" for a local build); on the right, the privacy page
and the copyright, "© <year> Daniel Garcia", the year of the build. No LinkedIn there: the
footer is about the site itself; the profiles are in the header. On a phone, the parts stack.

### Home page, in this order

Every text of the home page comes from `data/contact/<lang>.yml` and `data/career/<lang>.yml`.

1. **Profile**, visible without scrolling, on a band with the gradient (see [Style](#style)), in
   two columns:
   - on the left, the text: the round photo (176 px, a white edge and a soft shadow) on the
     left of the name in large type and of the title in `--accent`, their bottoms aligned, the
     photo rising above them; then the three paragraphs of the profile (with their links), and
     four buttons: GitHub, LinkedIn, the e-mail address, CV (PDF) in yellow;
   - on the right, in the halo, a console window, as high as the text column, with rounded
     corners, in a dark petrol close to the halo: a title bar `daniel@vps: ~`, then these
     commands and their results:

     ```
     $ whoami                          daniel-garcia
     $ cat role.txt                    the title
     $ ls projets/                     the featured projects, without this site
     $ cat stack.txt                   docker docker-compose github-actions git
                                       linux nginx caddy bitbucket-pipelines
                                       java quarkus python django vue
     $ git log -1 --oneline            the commit in production and its subject
     $ curl -sI https://danielgarcia.it   HTTP/2 200
     $ _
     ```

     The stack puts DevOps first. The commit is real data of the site, the same as in the
     footer; a line too long for the console ends with an ellipsis. The console is a picture of
     the site, not a terminal: it is read as text, and its title bar is hidden from screen
     readers.
   - Under 940 px wide, the console goes away, so that it never covers the name; the text takes
     a single column and the photo stands centered beside the name. Under 640 px, the photo
     shrinks to 96 px.
2. **Projects**, the largest section: the featured projects as cards, **two per row**, the last
   one alone on its row if they are odd. Each card has the logo of the project, small in its top
   right corner (none for this site), its name, its summary, its stack as tags, and its links
   (Code, Site, Play, Download), only those that exist. A download whose file is not published
   yet stays visible but disabled: faded, not a link, with "Coming soon" as a tooltip and for
   screen readers. On hover, the card lifts slightly; hovering never opens anything. A click
   anywhere on the card, or on its "Details" button, opens a **large card** (a native modal
   `<dialog>`) on the same page: the description and the main image first, then the
   highlights; on the right, the context (team projects always give the size of the team and my
   exact role), the client, the date ("Built"), the grade, the skills and the links. It closes
   with Escape, its red cross at the top right or a click around it. While it is open, as while
   any dialog of the site is open (carousel, game, diagram), the page behind it does not scroll,
   and the room of the scrollbar is kept, so that nothing shifts. A number that follows the
   build (the number of tests of the last build, on the card of this site) stands out in a small
   badge, with a green light. Under the cards, a link to the projects page.
3. **Career**, in three parts with their own titles: **Professional experience** first, then
   **Education**, then **Certifications**. Each title is a band on `--surface` with a 6 px
   `--accent-fill` rule on the left, the text in `--accent`. Each part is a list, most recent
   first, separated by thin `--line` rules; each line has its dates (as on the CV, 11/2026),
   always on one line, in `--accent` and in bold, the position, the degree or the certification
   in bold, the employer, the school or the issuer in `--muted`, the summary, and a "Details"
   button on the right. On hover, the line takes `--surface` and an accent rule on the left,
   without animation. A click on a line opens the same large card as the projects: the
   description, the tasks or the highlights and the skills on the left; the period, the place,
   the mention, the grade, the documents available on request and, for a certification, a link
   to the training on the right. The name of a referee is never shown. One menu entry (Career)
   leads to all three, through its submenu.
4. **Skills**: the groups of skills, in their order, in four columns (two under 900 px, one on
   a narrow phone), each under its name in `--accent` with a rule, the skills as square tags;
   then the spoken languages on one row with their level in `--muted`. No levels for the
   skills, no bars, no percentages.
5. **About this site**: a panel on `--surface`, with the rule of the cards at the top, as far
   from the section above as a section title, its title at the size of the other titles and its
   text across the whole width: the pipeline in a few sentences (`main` in yellow on a gray chip,
   black in the dark theme), one console line with the release command, and a yellow button "How
   it's built" to the About page.

There is no Contact section: the e-mail address is a button of the profile, next to GitHub,
LinkedIn and the CV. No phone number, no postal address.

**Sticky titles**: on screens wider than 760 px, while the header is sticky, the titles of
Projects, Career and Skills stay under the header until the end of their section, and the
titles of the three parts of the career under the title of Career until the end of their part,
on the color of the page. A link of the menu stops a section with its title right under the
header. Not on a phone, where two stacked titles would take too much of the screen.

### Projects page

`/projets/` and `/en/projects/`, in two groups:

- **Featured projects**: the same cards and large cards as on the home page;
- **Other projects**, in their order of importance: compact cards, without a large card, with
  the context, the role, the date, then the skills and the stack under their own headings.

**Filters** (choices of Daniel, 28.11.2026), on the right of the title from 1000 px wide,
under it below: five compact buttons (15 px text), Language, Frameworks and libraries, Database, Infra
and DevOps, Domain. Each opens a panel with a search field (the typed letters marked on the
name tint) and its values with checkboxes: the values shared by at least two projects first,
the most shared first, a thin line, then the others in alphabetical order. The number next to
a value is the number of projects left if it were chosen with the other filters; a value that
would leave none is greyed out. Within one list the values add up, between lists they
combine. Under the buttons: a tag per chosen value (removed with its cross), "2 projets sur 13"
and "Tout effacer". The bar of the filters stays under the header while the page scrolls, and
the title of each group under the bar until the end of its group. The choice is in the address (`/projets/?langage=python&domaine=web`,
`/en/projects/?language=python&domain=web`) and follows a language switch. The values are
chosen by hand per project (`filters` in `data/career`), not taken from the stack. Hidden
without JavaScript, where every project is shown.

No detailed page per project (choice of Daniel, 27.11.2026): the large cards are enough.

**Images of the projects** (choices of Daniel, 29.11.2026). The logo of a project, 36 px in the
top right corner of its card without changing its height, and 48 px next to the title of its
large card. In the large card, between the description and the highlights, the main image across
the left column, its description under it in small grey italics, and a button that opens the
carousel ("Voir les 3 autres images"). The carousel is a second dialog, the size of the large
card, in the colors of the console: the title and the counter ("3 / 4") at the top, the image
between two arrows, its description, then the thumbnails, the one shown framed in yellow;
arrows of the keyboard, Escape. A video (SkyBurst) is a slide like the others, loaded only when
it plays. An image of the carousel opens alone in a new tab, to zoom on it on a phone. The files
are in `public/images/projets/<id>/` (`logo.*`, `principale.webp` and `principale-800.webp`,
`carrousel/01-….webp`; a language folder `fr/`, `en/` for projects shown in both languages);
an image added there appears by itself, but must be described in the `media` field of the
project in both data files, or the build fails. `/projets/#<id>` opens the large card of a
project. The card of this site has no logo and no image.

**Play** (SkyBurst): the link leads to the game alone (`/jeux/skyburst/`), which is what happens
without JavaScript. With it, a third dialog, the size of a large card, in the colors of the
console, loads the game in a frame and unloads it when it closes; under it, its commands as keys
(`<kbd>`); a full screen button and a link to the game alone in a tab. Hidden on touch screens:
the game is played on a keyboard.

### About and privacy pages

Every section is a card on `--surface` with a thick yellow rule on the left and its number
(01, 02…) in large, faint figures at the top right, decoration only. The About page opens with a
larger introduction across the whole width; its technologies are four cards in the look of the
console; some sections end with a terminal, open (the source code) or folded under a line "Show
in the terminal" (a native `<details>`, with a yellow triangle). Three sections (source code,
delivery, server) end with links to the diagrams of `public/diagrams/`: each opens in a dialog,
fitted to its width, then twice as large around the point clicked; without JavaScript, the link
opens the file. The privacy page shows the date of its last update in muted text under its
title.

## Style

One style, two themes, switched by the button in the header. Both themes share every shape and
every layout; the button only changes the values of the color tokens.

- **The gradient of the profile is horizontal only, across the whole width**: a veil of the
  dark petrol halo (`#12313A`, the same in both themes) mixed into `--paper`, faint on the left
  under the text, growing slowly, then faster and faster towards the right edge, as a curve. It
  ends on a straight line at the bottom of the band, with no vertical fade. Under the text, the
  tint never passes 15 %, which keeps the links (`#0B6878`) at a contrast of at least 4.5:1.
  The halo, on the right, is 512 px wide at most, 40 % of the screen at most, so that it narrows
  smoothly with the screen; it is where the console stands. Under 940 px, the curve moves right
  with the text, with more steps so that it stays smooth. Under 640 px, the text takes the whole
  width and runs over the halo: a deliberate exception to the contrast rule, accepted for the
  look (the end of some lines falls to about 2:1, the links to about 1.5:1).

Shapes common to both themes:

- Square corners everywhere, except the round photos and the consoles (profile, panel "About
  this site", About page: 8 px); a terminal open under its line stays square where they meet.
- Buttons with a 2 px border: outlined in `--ink` (GitHub, LinkedIn, theme, language), filled in
  yellow (CV), or filled in `--accent-fill` with white text and an `--accent-edge` border (main
  action of a section, current language).
- Icons before the text of the GitHub, LinkedIn and CV buttons, 20 px: the official GitHub mark
  and the LinkedIn "In" icon, untouched except for their size, and a document icon drawn for the
  site. They are decoration (`aria-hidden`): the text of the button gives its name. The GitHub
  mark and the document icon take the color of the text (`currentColor`).
- Project cards and the "About this site" panel on `--surface`, with a thin `--line`
  border and a 6 px `--accent-fill` rule at the top.
- **Large cards**, in the style of the About page: the line under the title (summary, employer,
  school) in `--muted-strong`; their titles (Overview, Highlights, Tasks) preceded by a `#` in
  `--accent`, in the color of the text over a thin `--line` rule; square yellow markers; leads
  in bold in the color of the text; the facts column on `--surface` with a 3 px `--accent-fill`
  rule on the left, its skills on the tint of the names, a role in several parts as a list with
  small square markers in `--accent`. Yellow, in the column, only for the documents available on
  request (a 6 px yellow rule).
- **Emphasis**, on three levels, written in Markdown in the data (About and privacy pages, large
  cards, summaries of the other projects): a key idea or fact in **bold**, in the color of the
  text, one or two per card; a command, a setting or a name from the code in the mono font in a
  thin frame (in the consoles of the technologies: yellow, without a frame); the name of a
  technology, a product, a service or a protocol upright on a light tint of the accent, at its
  first mention in a text and in every item of a list. Not too much: only what shows a skill.
- **Footer**: see "Footer" above.
- Technologies as square tags (14 px, `--line` border), in the normal font.
- Section titles preceded by `#`, in the mono font and in `--accent`, as a Markdown heading (a
  nod to the terminal), with a thin `--line` rule under them across the content. The `#` is
  decoration: hidden from screen readers, so that they do not read "hash". No section numbers.
- The mono font only where there is real code: the console, commands, the commit, the `#`.
- Links underlined, with the underline 3 px below the text.

Default theme: the one of the visitor's system (`prefers-color-scheme`); the button overrides it.

## Accessibility

WCAG 2.2, level AA, in both themes:

- Text: contrast of at least 4.5:1 with its background; large text (24 px, or about 18.5 px
  bold): 3:1 (1.4.3).
- Interface components, their states and the focus indicator: 3:1 (1.4.11). The focus is always
  visible: a 3 px outline in `--accent`, 3 px away from the element.
- No information by color alone (1.4.1): **links are always underlined**, the current menu entry
  and the current language are also bold, errors are said in words.
- The focus is never hidden by the header (2.4.11).
- Real text everywhere, never an image of text; correct heading structure; alternative text for
  every meaningful image; usable with a keyboard, with a screen reader and on a phone.
- Nothing moves by itself: the carousel of the images changes only on a click or a key, its
  video plays only when asked; no smooth scrolling, no parallax.

Lighthouse bases its accessibility scoring on axe (Deque) assessments; the target is a score of
100 in both themes.

## Typography

**Atkinson Hyperlegible Next**, with **Atkinson Hyperlegible Mono** for code. Designed by the
Braille Institute for legibility: every character differs from the others, even for low vision.

- Version 2.001, SIL Open Font License 1.1, no Reserved Font Name. Sources:
  `googlefonts/atkinson-hyperlegible-next` and `googlefonts/atkinson-hyperlegible-next-mono` on
  GitHub.
- Self-hosted, as variable WOFF2 files (weights 200 to 800), in `web/_fonts/`: the files
  `AtkinsonHyperlegibleNext[wght]` and `AtkinsonHyperlegibleMono[wght]` of the sources, renamed
  `AtkinsonHyperlegibleNext-Variable.woff2` and `AtkinsonHyperlegibleMono-Variable.woff2` (no
  brackets in the names), plus their italics only if the content needs them.
- The license travels with the files: `OFL.txt` next to them in the repository. The fonts are
  credited on the About page and in the License section of the README. The name of the Braille
  Institute is never used to promote the site, only to credit its work.
- **Slashed zero**: the zero of the font is slashed, with no alternative. Kept on purpose: it
  tells 0 from O. Option kept open: take the zero alone from another font with `unicode-range`,
  if the real pages show that it disturbs.
- Missing characters: the narrow no-break space (U+202F), replaced by the no-break space
  (U+00A0), and the arrow (U+2192), not used.
- Scale:

  | Element | Size |
  |---|---|
  | Body | 18 px, line height 1.6 |
  | Name in the profile | 40 to 72 px, following the width of the screen |
  | Title in the profile | 26 px, bold |
  | Section titles | 40 px |
  | Card titles | 22 px |
  | Menu | 16 px |
  | Buttons of the header, footer | 15 px |
  | Console | 15 px, line height 1.7 |
  | Tags, title of the console, compact title | 14 px |

  Small text is never under 14 px.

## Colors

Each color is a token named by its role. Palette **Leman**: petrol blue, cool neutrals.

| Token | Role | Light | Dark |
|---|---|---|---|
| `--paper` | page | `#F7F9FA` | `#0E1418` |
| `--surface` | cards, panels | `#ECF0F2` | `#162027` |
| `--ink` | text | `#0F1B22` | `#E4ECF0` |
| `--muted` | secondary text | `#4E5A61` | `#A7B4BC` |
| `--line` | borders, separators | `#77858E` | `#6B7B85` |
| `--accent` | colored text and marks | `#0B6878` | `#4BA0AF` |
| `--accent-fill` | filled backgrounds | `#0B6878` | `#0B6878` |
| `--on-accent-fill` | text on `--accent-fill` | `#FFFFFF` | `#FFFFFF` |
| `--accent-edge` | border of filled elements | `#4BA0AF` | `#4BA0AF` |

So between the two themes, the accent changes only for the text and the marks
(`--accent`); filled elements are exactly the same in both.

Where each accent token is used, and nowhere else:

- `--accent`: links, the profile title, the `#`, the dates of the career, the titles of its
  parts and of the groups of skills, the underline of the current menu entry, the focus
  indicator.
- `--accent-fill`: filled buttons (main action of a section, current language), the rule at the
  top of the cards and panels, the rule on the left of the career titles.
- `--accent-edge`: the border of filled buttons and of the current language.

Lowest contrast, light / dark:

| Pair | Light | Dark |
|---|---|---|
| Text on page and surface | 6.2 | 7.8 |
| `--accent` on page and surface | 5.6 | 5.5 |
| `--line` against page and surface | 3.3 | 3.8 |
| White on `--accent-fill` | 6.4 | 6.4 |
| Filled element against the page | 5.6 (fill) | 5.5 (edge) |

Colors of the style that are not part of the palette, checked against the same thresholds:

| Use | Color | Contrast |
|---|---|---|
| Halo of the profile, both themes | `#12313A` | the text of the profile keeps its contrast at every width |
| CV button, text on it | `#F2C14E`, `#0F1B22` | 10.4 |
| Console: background, text, results | `#0E1418`, `#E4ECF0`, `#C9D4DA` | 15.5, 12.3 |
| Console: prompt `$`, commands | `#4BA0AF`, `#F2C14E` | 6.1, 11.1 |
| Console: success, secondary results | `#7FE0A0`, `#A7B4BC` | 11.5, 8.7 |
| Word of code in a sentence, light theme (yellow on it; black in the dark theme) | `#3A4852` | 5.6 |
| Name of a product, a service or a technology (About, privacy, large cards): tint behind the text | accent at 14 %, on the card | text keeps its own contrast |
| Line under the title of a large card (`--muted-strong`) | between `--muted` and `--ink` | higher than `--muted` |
| Console: title bar, separators | `#2E3D47` | decoration |
| Console of the profile: background, title bar | `#123039`, `#24505C` | text 11.6, results 9.2, prompt 4.6, commands 8.3, success 8.7 |
| Edge and shadow of the photo of the profile | white at 85 %, black at 28 % | decoration |
| Light of a number that follows the build | `#2E9E5B` | decoration, the number keeps the text color |

The consoles look the same in both themes.

### Rules

- Two exceptions. The colors of a brand logo stay those of the brand, written in the logo itself
  (the LinkedIn blue `#0A66C2` and white): the test of the color values skips
  `templates/partials/icons/`. The page of the game (`public/jeux/skyburst/jouer.css`), served
  as it is without the style of the site, repeats the values of the tokens it needs.
- **No color value outside the file of the color tokens, `web/_tokens.scss`.** The rest of the
  CSS uses only the roles (`var(--accent)`), never a code such as `#0B6878`. A test
  (`ColorTokensTest`) fails if a color value appears anywhere else in `web/` or `templates/`, so
  that the CI enforces it on every push.
- Changing the palette means changing the values of this file only, in both themes, after
  checking their contrasts. Then, by hand, the elements that do not read the CSS:
  - the diagrams of `public/diagrams/`;
  - the social preview image of the repository;
  - the favicon;
  - the `theme-color` meta tag.

### Alternatives

Six other palettes, already checked against the same thresholds. Any of them can replace Leman
by changing the token values, then checking again the colors that are not part of the palette
(halo, yellow, console). For each of them, `--accent-fill` takes the light accent in both
themes, `--on-accent-fill` is white, and `--accent-edge` takes the dark accent in both themes.

| Palette | White on fill | Fill against light page | Edge against dark page |
|---|---|---|---|
| Swiss red | 5.9 | 5.1 | 6.1 |
| Fir | 6.5 | 5.5 | 9.0 |
| Blue | 7.2 | 6.2 | 8.2 |
| Signal | 5.7 | 5.0 | 8.2 |
| Plum | 8.5 | 7.4 | 7.7 |
| Graphite | 8.9 | 7.3 | 6.9 |

#### Swiss red (warm neutrals, Swiss red accent)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#FAFAF7` | `#121212` |
| `--surface` | `#F0EFEA` | `#1C1C1B` |
| `--ink` | `#141414` | `#EDEDE8` |
| `--muted` | `#55534E` | `#B5B3AC` |
| `--line` | `#8A8780` | `#77746D` |
| `--accent` | `#C8102E` | `#FF6B6B` |

Lowest contrast, light / dark: text 6.7 / 8.1; accent 5.1 / 6.1; borders 3.1 / 3.7.

#### Fir (warm neutrals, deep green accent)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#F8F7F2` | `#111412` |
| `--surface` | `#EEECE4` | `#1A1E1B` |
| `--ink` | `#161A17` | `#E8ECE7` |
| `--muted` | `#545750` | `#AEB4AD` |
| `--line` | `#7F827A` | `#727A73` |
| `--accent` | `#1D6B47` | `#5FD39A` |

Lowest contrast, light / dark: text 6.2 / 8.0; accent 5.5 / 9.0; borders 3.3 / 3.8.

#### Blue (warm neutrals, blue accent)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#FAFAF7` | `#121212` |
| `--surface` | `#F0EFEA` | `#1C1C1B` |
| `--ink` | `#141414` | `#EDEDE8` |
| `--muted` | `#55534E` | `#B5B3AC` |
| `--line` | `#8A8780` | `#77746D` |
| `--accent` | `#1F4FBF` | `#8DB4FF` |

Lowest contrast, light / dark: text 6.7 / 8.1; accent 6.2 / 8.2; borders 3.1 / 3.7.

#### Signal (warm neutrals, orange of Swiss posters)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#FBFAF8` | `#131211` |
| `--surface` | `#F1EFEB` | `#1D1B19` |
| `--ink` | `#121212` | `#EFECE8` |
| `--muted` | `#56524D` | `#B8B2AA` |
| `--line` | `#8B8680` | `#7A746D` |
| `--accent` | `#B4400A` | `#FF9A52` |

Lowest contrast, light / dark: text 6.7 / 8.2; accent 5.0 / 8.2; borders 3.1 / 3.7.

#### Plum (grey neutrals, dark violet accent)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#FAF9FA` | `#131215` |
| `--surface` | `#F0EEF1` | `#1C1A1F` |
| `--ink` | `#17141A` | `#ECE9EF` |
| `--muted` | `#56515B` | `#B4AEBA` |
| `--line` | `#8A8590` | `#77717E` |
| `--accent` | `#6A2C9E` | `#C59BF0` |

Lowest contrast, light / dark: text 6.7 / 8.0; accent 7.4 / 7.7; borders 3.1 / 3.7.

#### Graphite (near-monochrome, burgundy accent)

| Token | Light | Dark |
|---|---|---|
| `--paper` | `#F5F5F4` | `#161616` |
| `--surface` | `#E9E9E7` | `#202020` |
| `--ink` | `#1C1C1C` | `#E6E6E4` |
| `--muted` | `#4F4F4D` | `#ABABA8` |
| `--line` | `#7E7E7B` | `#727270` |
| `--accent` | `#8C1D40` | `#F08AA8` |

Lowest contrast, light / dark: text 6.8 / 7.1; accent 7.3 / 6.9; borders 3.3 / 3.4.

## Kept for later

Two alternative versions of the site, not planned, that a button on the CV could open one day.
Their mockups already use the fonts and the color tokens of the site, and both would follow its
accessibility rules:

- **The pull request** (`docs/mockups/idea-pull-request.html`): the CV written as a merge
  request addressed to the recruiting team, with its description, its changes and its checks.
  It takes the idea of a code review, without copying the look of any product.
- **The commit game** (`docs/mockups/idea-commit-game.html`, a still picture, not playable): a
  commit to move through the steps of the pipeline (commit, tests, build, deploy), each step
  revealing a part of the CV, with a direct link to the CV for those who do not want to play.

## Mockups

`docs/mockups/` holds the mockups, as self-contained HTML pages: open them in a browser. They
embed the two fonts, so the license of the fonts (`OFL.txt`) is next to them. They show the rules
of this file applied, with placeholder images and example data; they are not the code of the
site.
