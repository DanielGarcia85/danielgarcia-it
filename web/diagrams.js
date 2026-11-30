// web/diagrams.js
// danielgarcia.it — Opens a diagram of the About page in a dialog, and zooms it
// ─────────────────────────────────────────────────────────────────────────────
// The links at the end of some sections lead to the SVG files of
// public/diagrams/. With JavaScript, a link opens its diagram in the one dialog
// of the page instead, under the text of the link as a title, fitted to the
// width of the dialog (never larger than its real size). A click, or Enter,
// on the diagram shows it twice as large, around the point clicked, to scroll
// in both directions; a second click fits it again. The browser closes the dialog with Escape or the cross;
// a click on the dimmed page around it closes it too.

const dialog = document.querySelector("dialog.diagram");

if (dialog) {
  const title = dialog.querySelector("#diagram-title");
  const view = dialog.querySelector(".diagram-view");
  const image = view.querySelector("img");

  // Fits the diagram, or shows it twice as large as fitted, keeping the
  // point (x, y), a fraction of the image, under the same place of the view
  const zoom = (on, x = 0.5, y = 0.5, left = view.clientWidth / 2, top = view.clientHeight / 2) => {
    image.style.width = on ? `${image.offsetWidth * 2}px` : "";
    view.classList.toggle("zoomed", on);
    view.setAttribute("aria-pressed", String(on));
    view.scrollLeft = x * image.offsetWidth - left;
    view.scrollTop = y * image.offsetHeight - top;
  };

  for (const link of document.querySelectorAll("a[data-diagram]")) {
    link.addEventListener("click", (event) => {
      event.preventDefault();
      title.textContent = link.textContent.trim();
      image.alt = title.textContent;
      image.src = link.href;
      zoom(false);
      dialog.showModal();
    });
  }

  view.addEventListener("click", (event) => {
    const box = image.getBoundingClientRect();
    const frame = view.getBoundingClientRect();
    zoom(!view.classList.contains("zoomed"),
      (event.clientX - box.left) / box.width, (event.clientY - box.top) / box.height,
      event.clientX - frame.left, event.clientY - frame.top);
  });

  view.addEventListener("keydown", (event) => {
    if (event.key === "Enter" || event.key === " ") {
      event.preventDefault();
      zoom(!view.classList.contains("zoomed"));
    }
  });

  // A click outside the box lands on the dialog element itself (its backdrop)
  dialog.addEventListener("click", (event) => {
    if (event.target === dialog) {
      dialog.close();
    }
  });
}
