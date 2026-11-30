// web/game.js
// danielgarcia.it — Dialog that plays the game of a project
// ─────────────────────────────────────────────────────────────────────────────
// The Play link of a card leads to the game alone (/jeux/skyburst/), which is
// what happens without JavaScript. Here it opens the dialog of the game
// instead and only then loads the game, in a frame; closing the dialog
// (Escape, even from inside the game, the cross or a click around it)
// removes the frame, which stops the game, its sound and its work. The full
// screen button shows the frame alone on the screen. The link stays hidden on
// a phone (web/_media.scss): the game is played on a keyboard.

for (const dialog of document.querySelectorAll("dialog.game")) {
  const stage = dialog.querySelector(".game-stage");

  const open = (event) => {
    event.preventDefault();
    const frame = document.createElement("iframe");
    frame.src = dialog.dataset.src;
    frame.title = dialog.dataset.frame;
    frame.allow = "fullscreen; autoplay";
    // Once the game page is there, the keyboard goes to it, not to the page around
    frame.addEventListener("load", () => frame.focus());
    stage.replaceChildren(frame);
    dialog.showModal();
  };

  for (const link of document.querySelectorAll(`a[aria-controls='${dialog.id}']`)) {
    link.addEventListener("click", open);
  }

  dialog.addEventListener("close", () => stage.replaceChildren());

  // A click outside the box lands on the dialog element itself (its backdrop)
  dialog.addEventListener("click", (event) => {
    if (event.target === dialog) {
      dialog.close();
    }
  });

  dialog.querySelector(".game-fullscreen").addEventListener("click", () => {
    const frame = stage.querySelector("iframe");
    if (frame) {
      frame.requestFullscreen().then(() => frame.focus(), () => {});
    }
  });
}
