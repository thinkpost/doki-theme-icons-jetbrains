# Project Notes

## Release workflow (user preference)

- For minor updates: commit locally and build the zip, but **do NOT push git tags or create GitHub releases** unless the user explicitly asks.
- Only push tags / create releases when the user says the update is a release-worthy version or explicitly requests it.

## Build environment (Windows, no system JDK)

- Build with PhpStorm's bundled JBR 25:
  `JAVA_HOME='D:/Program Files/JetBrains/PhpStorm 2026.3.0.1/jbr' ./gradlew buildPlugin -x buildSearchableOptions`
- Output: `build/distributions/doki-theme-icons-jetbrains-<version>.zip`
- `buildSrc` depends on `io.unthrottled.doki.build.jvm:doki-build-source-jvm:88.0.5` (GitHub Packages, auth-required).
  It is published to `mavenLocal()` from source; if `~/.m2` is cleaned, rebuild it from
  `tmp/doki-build-source-jvm-88.0.5-src` or provide `GITHUB_TOKEN`/`GITHUB_ACTOR`.
- Network: direct github.com file downloads often fail; use `https://gh-proxy.com/https://github.com/...`
  or `https://gh-proxy.com/https://raw.githubusercontent.com/...` for raw files. `api.github.com` works directly.

## Icon mapping knowledge (2026.3)

- Icon replacement = path mappings in `src/main/resources/*.path.mappings.json` (original path -> doki SVG in `doki/icons`).
- The new UI loads icons from `/expui/...` paths; classic `/toolwindows/...` mappings alone do not cover stripes.
- Platform's own classic<->expui correspondence: `PlatformIconMappings.json` inside `intellij.platform.icons.jar`.
- Third-party plugin tool window icon paths can be extracted from plugin jars
  (parse `<toolWindow icon="...">` in plugin.xml, then resolve `XxxIcons.class` constant pool strings;
  some plugins resolve icon paths at runtime, e.g. Qoder CN via `ProductDefinition`).
- Analysis scratch files live in `tmp/iconwork/` (gitignored, not needed for builds).

## Brand icon recoloring (third-party plugins)

- `BrandedIconColorizerProvider.kt` rewrites fill/stroke/stop-color of whitelisted icon paths to the
  theme's `iconAccent` color, keeping original shapes. Do NOT add shape mappings for these paths.
- To adapt another plugin's tool window icon: find its jars under
  `%APPDATA%/JetBrains/PhpStorm2026.3/plugins/<plugin>/lib`, extract `<toolWindow icon="...">` from
  plugin.xml, resolve class constants to `*.svg` strings in the icon class constant pool, then add the
  svg file suffixes (including `_dark` and `@20x20` variants) to `BRANDED_ICON_SUFFIXES`.
- Only safe for monochrome icons (all current entries are single-color `#6C707E`/`#CED0D6`/`#0F0D0C`);
  multi-color logos would be flattened to a single accent silhouette.

## Two-tone icon artwork (iconSource fork)

- The icon artwork source of truth is the `iconSource/` clone (upstream `doki-theme/doki-theme-icons`,
  frozen upstream since 2023-03). The build WIPES `src/main/resources/doki/icons` and re-copies
  used icons from `iconSource/icons/{exported,generated,oneOffs}` — never edit resources directly.
- Local two-tone conversions are committed in the iconSource clone's own git (commit 5cc155a).
  NOT pushed anywhere — upstream is read-only. If the clone is ever re-created, the artwork is lost;
  consider forking `doki-theme/doki-theme-icons` to the thinkpost org and pushing there.
- Conversion tooling + render-preview loop in `tmp/iconwork/` (svgpath.py splitter, convert.py,
  batch*.py configs, render_sheet.py + headless Edge screenshots).
