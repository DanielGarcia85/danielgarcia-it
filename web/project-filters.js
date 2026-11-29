// web/project-filters.js
// danielgarcia.it — Filters of the projects page
// ─────────────────────────────────────────────────────────────────────────────
// The lists, their values and their totals are already in the HTML; this
// script shows them (they stay hidden without JavaScript, where every project
// is shown) and makes them work. Inside one list the chosen values add up
// (Python or C#); from one list to another they combine (Python and Web). Next
// to each value, the number of projects that would remain if it were chosen
// with the other lists as they are; a value that would leave none is greyed
// out and cannot be chosen. The choice is written in the address of the page
// (/projets/?langage=python&domaine=web), so that it can be shared, and in the
// link to the other language, with the names of that language. The height
// of the bar of the filters, which grows with the tags of the choice, goes
// in --bar-height, where the titles of the groups stop (web/_filters.scss).

const filters = document.querySelector(".project-filters");

if (filters) {
  const groups = [...filters.querySelectorAll(".filter")];
  const cards = [...document.querySelectorAll("main article.card")];
  const sections = [...document.querySelectorAll("main section")];
  const status = document.querySelector(".filter-status");
  const tags = status.querySelector(".filter-tags");
  const count = status.querySelector(".filter-count");
  const otherLanguage = document.querySelector(".language-switch a:not([aria-current])");

  // The values chosen in each list, by key of the list
  const chosen = () => Object.fromEntries(groups.map((group) => [
    group.dataset.key,
    [...group.querySelectorAll("input[type=checkbox]:checked")].map((box) => box.value)
  ]));

  // A card matches a choice if, for every list with a chosen value, it has one of them
  const matches = (card, choice, except = null) =>
    Object.entries(choice).every(([key, values]) => key === except || values.length === 0
      || card.dataset[key].split(" ").some((value) => values.includes(value)));

  // Without accents and in lower case, for the search
  const plain = (text) => text.normalize("NFD").replace(/\p{M}/gu, "").toLowerCase();

  const update = () => {
    const choice = chosen();

    // The cards, and the sections left without any card
    let shown = 0;
    for (const card of cards) {
      card.hidden = !matches(card, choice);
      shown += card.hidden ? 0 : 1;
    }
    for (const section of sections) {
      section.hidden = !section.querySelector("article.card:not([hidden])");
    }

    // The number next to each value, the values that would leave no project, the badges
    for (const group of groups) {
      const key = group.dataset.key;
      const others = cards.filter((card) => matches(card, choice, key));
      for (const box of group.querySelectorAll("input[type=checkbox]")) {
        const total = others.filter((card) => card.dataset[key].split(" ").includes(box.value)).length;
        box.closest("li").querySelector(".filter-total").textContent = total;
        box.disabled = total === 0 && !box.checked;
        box.closest("li").classList.toggle("filter-empty", box.disabled);
      }
      const badge = group.querySelector(".filter-badge");
      badge.textContent = choice[key].length;
      badge.hidden = choice[key].length === 0;
    }

    // The tags of the chosen values, the number of projects shown
    tags.replaceChildren();
    for (const group of groups) {
      for (const box of group.querySelectorAll("input[type=checkbox]:checked")) {
        const button = document.createElement("button");
        button.type = "button";
        button.className = "filter-tag";
        const hidden = document.createElement("span");
        hidden.className = "visually-hidden";
        hidden.textContent = `${status.dataset.remove} `;
        const name = document.createElement("b");
        name.textContent = group.dataset.label;
        button.append(hidden, name, ` ${box.closest("label").querySelector(".filter-name").textContent}`);
        button.addEventListener("click", () => {
          box.checked = false;
          update();
          // The tag is gone: the focus goes to the first tag left, or to the first list
          (tags.querySelector("button") || groups[0].querySelector(".filter-button")).focus();
        });
        const item = document.createElement("li");
        item.append(button);
        tags.append(item);
      }
    }
    const any = Object.values(choice).some((values) => values.length > 0);
    status.hidden = !any;
    const text = shown === 0 ? status.dataset.none : shown === 1 ? status.dataset.one : status.dataset.many;
    count.textContent = any ? text.replace("{n}", shown).replace("{total}", cards.length) : "";

    // The address of this page and of the same page in the other language
    const here = new URLSearchParams();
    const there = new URLSearchParams();
    for (const group of groups) {
      const boxes = [...group.querySelectorAll("input[type=checkbox]:checked")];
      if (boxes.length > 0) {
        here.set(group.dataset.param, boxes.map((box) => box.value).join(","));
        there.set(group.dataset.otherParam, boxes.map((box) => box.dataset.other).join(","));
      }
    }
    const query = (params) => (params.toString() ? `?${params.toString().replaceAll("%2C", ",")}` : "");
    history.replaceState(null, "", `${location.pathname}${query(here)}${location.hash}`);
    if (otherLanguage) {
      const link = new URL(otherLanguage.href);
      otherLanguage.href = `${link.pathname}${query(there)}`;
    }
  };

  // Opening and closing the lists: one open at a time, closed by Escape or a click elsewhere
  const close = (group, focus = false) => {
    const button = group.querySelector(".filter-button");
    if (button.getAttribute("aria-expanded") === "true") {
      button.setAttribute("aria-expanded", "false");
      group.querySelector(".filter-panel").hidden = true;
      if (focus) {
        button.focus();
      }
    }
  };

  for (const group of groups) {
    const button = group.querySelector(".filter-button");
    const panel = group.querySelector(".filter-panel");
    const search = panel.querySelector("input[type=search]");
    const none = panel.querySelector(".filter-none");
    const separator = panel.querySelector(".filter-separator");

    button.addEventListener("click", () => {
      const open = button.getAttribute("aria-expanded") === "true";
      groups.forEach((other) => close(other));
      if (!open) {
        button.setAttribute("aria-expanded", "true");
        panel.hidden = false;
        search.focus({ preventScroll: true });
      }
    });

    group.addEventListener("keydown", (event) => {
      if (event.key === "Escape") {
        close(group, true);
      }
    });

    group.addEventListener("focusout", (event) => {
      if (!group.contains(event.relatedTarget) && event.relatedTarget) {
        close(group);
      }
    });

    // The search: only the values that contain the text, the text marked in them
    search.addEventListener("input", () => {
      const wanted = plain(search.value.trim());
      let found = 0;
      for (const name of panel.querySelectorAll(".filter-name")) {
        const label = name.textContent;
        const at = wanted ? plain(label).indexOf(wanted) : -1;
        const visible = !wanted || at >= 0;
        name.closest("li").hidden = !visible;
        found += visible ? 1 : 0;
        if (at >= 0) {
          const mark = document.createElement("mark");
          mark.textContent = label.slice(at, at + wanted.length);
          name.replaceChildren(label.slice(0, at), mark, label.slice(at + wanted.length));
        } else {
          name.replaceChildren(label);
        }
      }
      none.hidden = found > 0;
      if (separator) {
        separator.hidden = Boolean(wanted);
      }
    });

    panel.addEventListener("change", update);
  }

  document.addEventListener("click", (event) => {
    for (const group of groups) {
      if (!group.contains(event.target)) {
        close(group);
      }
    }
  });

  status.querySelector(".filter-clear").addEventListener("click", () => {
    for (const box of filters.querySelectorAll("input[type=checkbox]:checked")) {
      box.checked = false;
    }
    update();
    groups[0].querySelector(".filter-button").focus();
  });

  // The choice written in the address when the page opens
  const params = new URLSearchParams(location.search);
  for (const group of groups) {
    const values = (params.get(group.dataset.param) || "").split(",");
    for (const box of group.querySelectorAll("input[type=checkbox]")) {
      box.checked = values.includes(box.value);
    }
  }

  filters.hidden = false;
  update();

  const bar = document.querySelector(".projects-bar");
  new ResizeObserver(() => {
    document.documentElement.style.setProperty("--bar-height", `${bar.offsetHeight}px`);
  }).observe(bar);
}
