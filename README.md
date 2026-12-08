# Mindcraft Fabric Companion

Planned Fabric 1.21.11 companion for Emergent Garden's Mindcraft.

## Goals

- In-game setup GUI available through Mod Menu.
- First-run wizard that detects or installs a compatible Node.js runtime.
- Automatic download and setup of the Mindcraft/Mineflayer package.
- Local configuration for bot name, server, model, Groq API key, and behavior.
- Start, stop, reload, and setup actions from the GUI.
- Groq API-key help link and instructions.

Mindcraft remains a Node.js/Mineflayer process; the Fabric component is the user-friendly launcher and configuration UI.

## Safety defaults

Coding mode is disabled by default. API keys are stored locally and are never sent to chat or written to normal logs.

## Groq key instructions

The in-game help button opens `https://console.groq.com/keys`. The wizard explains: sign in or create a Groq account, open API Keys, create a key, and paste it into the masked local field.
