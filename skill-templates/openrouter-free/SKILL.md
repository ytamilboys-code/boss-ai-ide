---
name: openrouter-free
description: Configure and use OpenRouter's free model route safely in BOSS AI.
---
# OpenRouter Free Models

Help the user configure a free OpenRouter model in BOSS AI without assuming a model is permanently free or available.

1. Open **Settings → Claude Code → Providers → OpenRouter**, add the user's own API key, and save it in the app's provider settings. Never ask the user to paste a key into chat or a project file.
2. Refresh the model list and choose a currently available free model, or `openrouter/free` where the provider lists it. Check the model's current tool-calling and context support before recommending it.
3. Select the model in the chat model picker. Explain that free routes may change models, rate limits, availability, and capabilities over time.
4. For OpenCode, use **Settings → OpenCode → Providers → OpenRouter** and its existing model picker.
5. Do not claim a free model is guaranteed to remain free or suitable for sensitive data. Keep the user's project instructions and tool approvals intact.
