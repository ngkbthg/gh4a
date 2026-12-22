<img alt="Octodroid" align="right" src="https://raw.githubusercontent.com/slapperwan/gh4a/master/app/src/main/res/drawable-xxhdpi/octodroid.png">

OctoDroid
=========
This application provides access to [GitHub](https://github.com/) and lets you stay connected with your network

About this Fork
---------------
This fork of OctoDroid changes nothing else and only adds:
1. A **Use system font** toggle in Settings (replaces custom condensed fonts and WebView Roboto override with the device default font)
2. **Color scheme** customizations in Settings — 21 Day & Night palettes: Default (Green), Blue, Indigo, Teal, Purple, Red, Orange, Pink, Monochrome, Pure Black (AMOLED), Gruvbox Material, Catppuccin, Everforest, Tokyo Night, Nord, Dracula, Solarized, Rosé Pine, One Dark, Kanagawa, and Monokai

All other existing OctoDroid functionality is kept intact.

Download
--------
[<img src="https://f-droid.org/badge/get-it-on.png" alt="Get it on F-Droid" height="80px">](https://f-droid.org/packages/com.gh4a/)

Main features
-------------

### Repository
* List repositories
* Watch/unwatch repository
* View branches/tags
* View pull requests
* View contributors
* View watchers/networks
* View issues

### User
* View basic information
* Activity feeds
* Follow/unfollow user
* View public/watched repositories
* View followers/following
* View organizations (if type is user)
* View members (if type is organization)

### Issue
* List issues
* Filter by label, assignee or milestone
* Create/edit/close/reopen issue
* Comment on issue
* Manage labels
* Manage milestones

### Commit
* View commit (shows files changed/added/deleted)
* Diff viewer with colorized HTML
* View commit history on each file

### Tree/File browser
* Browse source code
* View code with syntax highlighting

### Gist
* List public gists
* View gist content

### Explore Github
* Public timeline
* Trending repos (today, week, month, forever)
* GitHub blog

*..and many more*

How to Build Octodroid
----------------------
- Ensure Android SDK platform and build-tools are installed
- Register an application for your OctoDroid usage under your [GitHub settings](https://github.com/settings/developers)
  * naming is up to you
  * callback URL must be gh4a://oauth
- Create a client.properties file with the following content:
```
ClientId="<CLIENT ID DISPLAYED IN APPLICATION SETTINGS>"
ClientSecret="<CLIENT SECRET DISPLAYED IN APPLICATION SETTINGS>"
```

- Build using Gradle

```bash
./gradlew assembleDebug
```

- To get a full list of available tasks

```bash
./gradlew tasks
```

GitHub Actions & Release Secrets
--------------------------------
The workflow in `.github/workflows/release.yml` runs unit tests, builds the signed release APK, and uploads it to GitHub Releases. It triggers on pushing a `v*` tag or manually via **Actions -> Build and Release APK -> Run workflow** (`workflow_dispatch`, with an optional `tag` input defaulting to `v<versionName>` from `app/build.gradle`).

Configure the following repository secrets under **Settings -> Secrets and variables -> Actions**:

| Secret | Description |
| --- | --- |
| `GH_CLIENT_ID` | GitHub OAuth App client ID (callback URL: `gh4a://oauth`) |
| `GH_CLIENT_SECRET` | GitHub OAuth App client secret |
| `KEYSTORE_BASE64` | Base64-encoded release signing keystore (`.jks` or `.keystore`) |
| `KEYSTORE_PASSWORD` | Password for the release keystore |
| `KEY_ALIAS` | Key alias inside the release keystore |
| `KEY_PASSWORD` | Password for the signing key |

To generate a release keystore and encode it for `KEYSTORE_BASE64`:

```bash
keytool -genkeypair -v \
  -keystore release.keystore \
  -storetype PKCS12 \
  -alias octodroid \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000

base64 -w 0 release.keystore
```

**Fallback behavior when secrets are missing:**
- If `GH_CLIENT_ID` / `GH_CLIENT_SECRET` are not set, the build still succeeds with empty OAuth credentials (and logs a warning). Personal access token login continues to work.
- If any of the four signing secrets are missing, the workflow generates an ephemeral keystore so the build still produces a signed installable `.apk` (and logs a warning). APKs signed with different ephemeral keys cannot be installed as upgrades over each other.

Open Source Libraries
---------------------
* [android-gif-drawable](https://github.com/koral--/android-gif-drawable)
* [AndroidSVG](https://github.com/BigBadaboom/androidsvg)
* [AndroidX](https://github.com/androidx/androidx)
* [emoji-java](https://github.com/vdurmont/emoji-java)
* [GitHubSdk](https://github.com/maniac103/GitHubSdk)
* [HoloColorPicker](https://github.com/LarsWerkman/HoloColorPicker)
* [MarkdownEdit](https://github.com/Tunous/MarkdownEdit)
* [Material Design Icons](https://github.com/google/material-design-icons)
* [PrettyTime](https://github.com/ocpsoft/prettytime)
* [Recycler Fast Scroll](https://github.com/pluscubed/recycler-fast-scroll)
* [Retrofit](https://github.com/square/retrofit)
* [RxAndroid](https://github.com/ReactiveX/RxAndroid)
* [RxJava](https://github.com/ReactiveX/RxJava)
* [RxLoader](https://github.com/maniac103/RxLoader)
* [SmoothProgressBar](https://github.com/castorflex/SmoothProgressBar)

Contributions
-------------
* [kageiit](https://github.com/kageiit) - Improvements and bug fixes
* [maniac103](https://github.com/maniac103) - Improvements, bug fixes and new features
* [ARoiD](https://github.com/ARoiD) - Testing
* [extremis (Steven Mautone)](https://github.com/extremis) - OctoDroid name and the new icon
* [zquestz](https://github.com/zquestz) - Thanks for the application icon
* [cketti](https://github.com/cketti)
* [Tunous](https://github.com/Tunous) - Improvements, bug fixes and new features
