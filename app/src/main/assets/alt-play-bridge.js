function launchAltGame(config = {}) {
  const payload = JSON.stringify({
    version: config.version || "1.21.1",
    loader: config.loader || "Fabric",
    ramMb: config.ramMb || 3072
  });

  if (window.AndroidLauncher && typeof window.AndroidLauncher.launchGame === "function") {
    window.AndroidLauncher.launchGame(payload);
  } else {
    console.error("AndroidLauncher.launchGame is not connected.");
  }
}

document.querySelector(".alt-play-btn")?.addEventListener("click", () => {
  launchAltGame({ version: "1.21.1", loader: "Fabric", ramMb: 3072 });
});
