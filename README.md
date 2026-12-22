# OctoDroid (Fork)

A minimal fork of [OctoDroid (`slapperwan/gh4a`)](https://github.com/slapperwan/gh4a). It changes nothing else and keeps all existing OctoDroid functionality intact — see the upstream repository for features, build instructions, libraries, and credits.

## Changes

1. **Use system font** toggle in Settings — replaces custom condensed fonts and the WebView Roboto override with the device default font.
2. **Color scheme** customizations in Settings — 21 Day & Night palettes with themed window, list, card, drawer, and Markdown preview surfaces, and hardcoded green UI references replaced:
   - Default (Green), Blue, Indigo, Teal, Purple, Red, Orange, Pink, Monochrome
   - Pure Black (AMOLED), Gruvbox Material, Catppuccin, Everforest, Tokyo Night, Nord, Dracula, Solarized, Rosé Pine, One Dark, Kanagawa, Monokai
3. **GitHub Actions release workflow** (`.github/workflows/release.yml`) — runs unit tests, builds the signed release `.apk`, and uploads it to GitHub Releases on `v*` tags or manual `workflow_dispatch`.

## Release Secrets

Configure these under **Settings → Secrets and variables → Actions**:

| Secret | Description |
| --- | --- |
| `GH_CLIENT_ID` | GitHub OAuth App client ID (callback URL: `gh4a://oauth`) |
| `GH_CLIENT_SECRET` | GitHub OAuth App client secret |
| `KEYSTORE_BASE64` | Base64-encoded release signing keystore |
| `KEYSTORE_PASSWORD` | Password for the release keystore |
| `KEY_ALIAS` | Key alias inside the release keystore |
| `KEY_PASSWORD` | Password for the signing key |

If OAuth secrets are unset, the build succeeds with empty OAuth credentials (token login still works). If any signing secret is unset, the workflow generates an ephemeral keystore so the build still produces an installable `.apk`.
