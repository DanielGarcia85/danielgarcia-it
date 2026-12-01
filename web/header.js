// web/header.js
// danielgarcia.it — The compact profile of the header: when it shows, and
// what it keeps when the room gets short.
// On the home page, it shows once the links of the large profile have left
// the screen; the header covers the top of the screen, so a link under it
// counts as gone. On every page, it gives up its title, then its buttons,
// then its photo, one step at a time, only when the name would be cut or the
// profile would run under the menu (data-fit, read by web/_header.scss).
// Once the menu folds into its button, the buttons stay gone: the profile
// never takes back a part it gave up while the window narrows.

const header = document.querySelector("header");
const compactProfile = document.getElementById("compact-profile");
const profileLinks = document.querySelector("#profile .button-list");
const menuButton = document.getElementById("menu-button");

// The steps: the title gone, then the buttons, then the photo (only the name left)
const NO_BUTTONS = 2;
const LAST_STEP = 3;

// True when the name and the title are whole and nothing overflows (1 px for rounding)
const fits = () => {
  if (compactProfile.scrollWidth > compactProfile.clientWidth + 1) {
    return false;
  }
  return [...compactProfile.querySelectorAll("p")].every((p) => p.offsetParent === null || p.scrollWidth <= p.clientWidth + 1);
};

// Starts from the full profile, then gives up one part at a time until it fits
const fit = () => {
  if (compactProfile.hidden) {
    return;
  }
  const menuFolded = menuButton && getComputedStyle(menuButton).display !== "none";
  let step = menuFolded ? NO_BUTTONS : 0;
  compactProfile.dataset.fit = step;
  while (!fits() && step < LAST_STEP) {
    step++;
    compactProfile.dataset.fit = step;
  }
};

if (header && compactProfile) {
  new ResizeObserver(fit).observe(header);
  document.fonts.ready.then(fit);

  if (profileLinks) {
    new IntersectionObserver(([entry]) => {
      compactProfile.hidden = entry.isIntersecting;
      fit();
    }, { rootMargin: `-${header.offsetHeight}px 0px 0px 0px` }).observe(profileLinks);
  }
}
