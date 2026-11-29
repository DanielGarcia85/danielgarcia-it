// web/carousel.js
// danielgarcia.it — Carousel of the images of a project
// ─────────────────────────────────────────────────────────────────────────────
// The images and the videos are already in the HTML, hidden, in a dialog
// placed exactly over the large card, at its width and its height: this script
// opens it from the button under the main image, on the first of the other
// images, then shows one image at a time.
// The arrows of the screen and of the keyboard go to the previous or the next
// one, around the ends; a thumbnail goes to its image. Escape, the cross or a
// click around it closes the carousel and leaves the large card open. A video
// stops when it is no longer shown. Nothing loads before the carousel opens:
// its images are lazy in a closed dialog, and the poster of a video is set then.

for (const button of document.querySelectorAll("button[aria-controls^='carousel-']")) {
  const dialog = document.getElementById(button.getAttribute("aria-controls"));
  const slides = [...dialog.querySelectorAll(".carousel-slides > li")];
  const thumbs = [...dialog.querySelectorAll(".carousel-thumbs button")];
  const count = dialog.querySelector(".carousel-count");
  const card = button.closest("dialog");
  let current = 0;

  const show = (index) => {
    current = (index + slides.length) % slides.length;
    slides.forEach((slide, i) => {
      slide.hidden = i !== current;
      const video = slide.querySelector("video");
      if (video && i !== current) {
        video.pause();
      }
    });
    thumbs.forEach((thumb, i) => thumb.setAttribute("aria-current", i === current ? "true" : "false"));
    count.textContent = `${current + 1} / ${slides.length}`;
  };

  // Exactly over the large card: same width by the CSS, same height from here
  const fit = () => {
    dialog.style.height = `${card.getBoundingClientRect().height}px`;
  };

  button.addEventListener("click", () => {
    // The poster of a video is only set now, so that nothing loads before
    for (const video of dialog.querySelectorAll("video[data-poster]")) {
      video.poster = video.dataset.poster;
      video.removeAttribute("data-poster");
    }
    show(1);
    dialog.showModal();
    fit();
  });

  window.addEventListener("resize", () => {
    if (dialog.open) {
      fit();
    }
  });

  dialog.querySelector(".carousel-previous").addEventListener("click", () => show(current - 1));
  dialog.querySelector(".carousel-next").addEventListener("click", () => show(current + 1));
  thumbs.forEach((thumb, i) => thumb.addEventListener("click", () => show(i)));

  dialog.addEventListener("keydown", (event) => {
    // The arrows keep their own meaning in a playing video's controls
    if (event.target.closest("video")) {
      return;
    }
    if (event.key === "ArrowLeft") {
      event.preventDefault();
      show(current - 1);
    } else if (event.key === "ArrowRight") {
      event.preventDefault();
      show(current + 1);
    }
  });

  // A click outside the box lands on the dialog element itself (its backdrop)
  dialog.addEventListener("click", (event) => {
    if (event.target === dialog) {
      dialog.close();
    }
  });

  dialog.addEventListener("close", () => {
    for (const video of dialog.querySelectorAll("video")) {
      video.pause();
    }
  });
}
