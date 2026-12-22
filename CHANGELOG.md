<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Changelog for Doki Theme Icons: JetBrains

## [Unreleased]

#  88.5-1.6.7 [Theme-Adaptive Two-Tone Icons]

- The two-tone icons converted from monochrome artwork now follow the active doki theme: their base color uses the theme palette and updates when switching themes, details stay white
- Plugin upgrades now automatically invalidate stale entries in the persistent icon cache


#  88.5-1.6.6 [Two-Tone Icons]

- Converted all monochrome icons to two-tone artwork (terminal, problems, run, debug, settings, locks, database, ratings, ...)
- Third-party plugin brand icons (Qoder CN, Tencent Cloud CodeBuddy, Laravel Idea, Kilo Code, JetBrains Air) keep their original shapes and are now rendered as two-tone icons instead of a single flat color
- Unified the converted icons to a fixed blue + white color scheme that stays consistent across all themes
- Fixed the Qoder CN status bar icon rendering oversized


#  88.5-1.6.5 [Brand Icon Recoloring & Settings Fix]

- Third-party plugin tool window icons (Qoder CN, Tencent Cloud CodeBuddy, Laravel Idea, Kilo Code, JetBrains Air) now keep their original shape and are re-colored with the current theme's accent color instead of being replaced
- Fixed branded icons not being re-colored because of stale entries in the persistent icon cache
- Fixed the settings Apply button staying disabled after the first apply
- Fixed settings change listeners not reacting because of the same state aliasing issue


#  88.5-1.6.4 [New UI Icon Mappings]

- Added icon mappings for the new UI `/expui` icon paths, so tool window stripe icons (Project, Run, Debug, Commit, TODO, Problems, Terminal, Services, ...) are themed again
- Added icon mappings for bundled plugin tool windows (Terminal, Makefile, Database, GitHub/GitLab merge & pull requests, Remote Host)
- Added icon mappings for some third-party plugin tool windows

#  88.5-1.6.3 [Centered Update Notification]

- The update notification is now shown centered in the IDE window

#  88.5-1.6.2 [2026.3 Build Support]

- Lowest supported version is now 2026.3
- Compiles to the 2026.3 build
- Bundled the Jackson JSON library, which is no longer shipped by the platform in all IDEs

#  88.5-1.6.0 [2025.1 Build Support]

- Lowest supported version is now 2025.1
- Compiles to the 2025.1 build

#  88.5-1.5.0 [2024.3 Build Support]

- Lowest supported version is now 2024.3
- Compiles to the 2024.3 build

## 88.5-1.4.0 [2024.2 Build Support]

### Added
- Initial 2024.2 build support.

## 88.5-1.1.0 [2023.3 Build Support]

### Added
- Initial 2023.3 build support.

## 88.5-1.0.13 [2023.2 Build Support]

### Added
- Initial 2023.2 build support.

## 88.5-1.0.12 [Mnemonic Bookmarks]

### Added
- Mnemonic Bookmarks

## 88.3-1.0.11 [Maintenance]

### Fixed

- References to internal JetBrains SDK APIs. 

## 88.3-1.0.10 [Settings Menu Restoration]

### Fixed

- Settings menu not showing up.

## 88.3-1.0.9 [More Icons]

### Added
- Python Icon
- More UI Icon mappings.


## 88.3-1.0.8 [EXP UI Fix]

### Fixed

- Icon theming not working in run widget of the new UI.

## 88.3-1.0.7 [EXP UI Fix]

### Fixed

- The VSC Branch icon on the EXP UI.

## 88.3-1.0.6 [More Icons]

### Added

- dll, so, dylib, java.class files, & .iml file icons.

## 88.3-1.0.5 [Initial 2023.1 Build Support]

### Added

- Initial 2023.1 build support

## 88.3-1.0.4 [Misc Icons]

### Added
- More debugging Icons
- TSX Icon
- Java file Icon
- CSS Icon

## 88.3-1.0.3 [Start Up Fix]

### Fixed
- Issue on plugin startup for IDEs with non-JetBrains java runtimes.

## 88.3-1.0.2 [Platform SDK Migration]

### Removed
- Some usages of internal platform APIs 

## 88.3-1.0.1 [More UI Icons]

### Added
- More UI icon mappings.

## 88.3-1.0.0 [Initial Release]

### Added
- Initial scaffold created from [IntelliJ Platform Plugin Template](https://github.com/JetBrains/intellij-platform-plugin-template)
