# CARVIX — Fabric 1.21.11

CARVIX is a client-side Fabric mod with a Right Shift control screen and a starter observation-mode controller.

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18+
- Fabric API for 1.21.11
- Java 21 (for building)

## Build on GitHub (no local Gradle installation)
1. Create a new **public or private** GitHub repository.
2. Upload all files and folders from this project to the repository root (keep `.github/workflows/build.yml`).
3. Open the repository's **Actions** tab.
4. Select **Build CARVIX**, then **Run workflow** (or push a commit).
5. Open the completed workflow run and download the **CARVIX-...** artifact.
6. Extract the artifact ZIP. Copy the `carvix-1.0.0.jar` file into `.minecraft/mods`.
7. Install Fabric Loader and the matching Fabric API for Minecraft 1.21.11.

## Controls
- **Right Shift** — open/close CARVIX.
- **Enable AI** — starts observation mode.
- **Stop AI** — disables it.

## Current scope and safety
This is a working project foundation, not yet a full autonomous player. It currently opens the UI and observes whether a world/player is available. It does not automatically mine, navigate, send chat messages, or execute server commands. Those features require explicit server-rule compatibility work; CARVIX will not include anti-cheat bypasses or hidden automation.

## AI provider configuration
Never commit API keys into Java source, Gradle files, or the repository. If an AI provider is added, store the key locally (outside Git) and load it at runtime. Revoke any keys previously posted publicly and issue replacements.
