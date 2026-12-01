// public/jeux/skyburst/jouer.js
// danielgarcia.it — Starts SkyBurst in the canvas of the page
// ─────────────────────────────────────────────────────────────────────────────
// createUnityInstance comes from Build/SkyBurst_Web.loader.js, the loader of
// the Unity build. The bar follows the download; once the game runs, it takes
// the keyboard. If it cannot start, the page says so, with the reason given
// by the browser, and points to WebGL 2 when it is missing: Unity draws with
// it, and a browser or an extension can turn it off. Escape closes the dialog of the
// projects page when the game is shown in it (same site: the page can reach
// its frame); alone in a tab, the browser keeps it for leaving full screen.

const canvas = document.getElementById("game");
const progress = document.querySelector(".game-progress");

const fail = (reason) => {
  progress.hidden = true;
  document.querySelector(".game-error").hidden = false;
  document.querySelector(".game-webgl").hidden = Boolean(document.createElement("canvas").getContext("webgl2"));
  document.querySelector(".game-reason").textContent = String(reason || "");
  console.error(reason);
};

createUnityInstance(canvas, {
  dataUrl: "Build/SkyBurst_Web.data",
  frameworkUrl: "Build/SkyBurst_Web.framework.js",
  codeUrl: "Build/SkyBurst_Web.wasm",
  streamingAssetsUrl: "StreamingAssets",
  companyName: "DanielGarcia",
  productName: "Sky Burst",
  productVersion: "1.0",
  showBanner: (message, type) => {
    console.warn(`Unity ${type || "info"}: ${message}`);
    if (type === "error") {
      fail(message);
    }
  }
}, (value) => {
  progress.value = value;
}).then(() => {
  progress.hidden = true;
  canvas.focus();
}).catch(fail);

addEventListener("keydown", (event) => {
  const dialog = window.frameElement && window.frameElement.closest("dialog");
  if (event.key === "Escape" && dialog) {
    dialog.close();
  }
});

// A click on the game gives it the keyboard back
canvas.addEventListener("pointerdown", () => canvas.focus());
