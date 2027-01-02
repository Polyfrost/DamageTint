# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Changed

- Settings that do nothing because Damage Tint, Fade In or Fade Out is off are grayed out

### Fixed

- Fixed the game crashing on startup when an old config has a malformed damage tint color

## [3.9.0] - 2026-12-24

### Added

- Added OverflowAnimations' hit color options to the DamageTint config when OverflowAnimations is installed

### Fixed

- Fixed changing Hit Color Style in OverflowAnimations replacing the DamageTint color

## [3.8.0] - 2026-12-20

### Added

- Added blend modes
- Added a live preview
- Added Fade In Damage Tint, with its own duration
- Added support for Minecraft 26.4.1

### Changed

- Made fades smooth by default. Set Fade Smoothing to Per Tick for the old stepped look
- Updated to OneConfig 1.12.1

## [3.7.5] - 2026-12-09

### Added

- Added support for Minecraft 26.4

### Changed

- Updated to OneConfig 1.11.2

### Removed

- Dropped support for Minecraft 1.21.4–1.21.10

## [3.7.4] - 2026-11-17

### Changed

- Updated to OneConfig 1.8.0

## [3.7.3] - 2026-11-13

### Fixed

- Fixed the saved tint color not applying after a restart or profile switch

## [3.7.2] - 2026-10-02

### Added

- Added support for Minecraft 1.8.9
- Added a blocked hit tint color on 1.8.9

### Changed

- Changed the default critical hit tint to gold

## [3.7.1] - 2026-09-29

### Changed

- Improved entity rendering performance
- Improved compatibility with other mods that modify entity overlays

### Fixed

- Fixed critical hit color not applying on Minecraft 26.3

## [3.7.0] - 2026-09-15

### Added

- Added support for Minecraft 26.3

## [3.6.1] - 2026-08-15

### Fixed

- Fixed the game crashing when rendering an ender dragon on 1.21.4+

## [3.6.0] - 2026-08-15

### Added

- Added separate damage tint colors per damage type (melee, mace, ranged, explosion, magic, critical hits), toggleable in the config

### Fixed

- Fade damage tint now works on ender dragons

## [3.5.2] - 2026-08-08

### Fixed

- Fixed a crash on launch for players who upgraded from 3.5.0 to 3.5.1

## [3.5.1] - 2026-08-07

### Added

- Added a fade duration setting
- Added an option to fade out dead entities

### Changed

- Made the defaults accurate to vanilla

### Fixed

- Fixed damage tint color inaccuracies
- Fixed chroma damage tint color not working
- Restored the vanilla damage tint when the mod is disabled

## [3.5.0] - 2026-07-16

### Added

- Initial stable release for 1.21.1–26.2
- Added an option to fade out the damage tint

### Changed

- Updated to OneConfig v1

### Removed

- Dropped support for Forge 1.8.9

## [3.4.2-beta.1] - 2026-06-20

### Added

- Full support for 1.21.1–26.1.2

## [3.3.0] - 2023-11-21

### Added

- Added OneConfig
- Added a mod icon

### Removed

- Removed OneCore / Essential

## [3.2.0] - 2022-01-14

### Changed

- Rebranded from Qalcyo to W-OVERFLOW
- Optimized the mixin
- Updated the updater

## [3.1.0] - 2021-10-06

### Added

- Added chroma
- Added a fade option

## [3.0.1] - 2021-10-05

### Fixed

- Fixed the config not initializing

## [3.0.0] - 2021-10-05

### Added

- Initial release
