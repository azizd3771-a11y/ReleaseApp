# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.1.0] - 2026-11-27
### Added
- "+5" button.
### Fixed
- "Test crash" button is now visible only in debug builds.

## [1.0.1] - 2026-11-27
### Added
- Firebase Crashlytics and Analytics.

## [1.0.0] - 2026-11-27
### Added
- Release build with R8 minification and resource shrinking.
- Release signing configuration with upload keystore.
- Privacy policy and store listing materials.

## [0.1.0] - 2026-11-20
### Added
- Counter screen with Click and Reset buttons.
- Build variants: debug, staging, release.
- API URL and keys moved to local.properties.

## [1.2.1] - 2026-11-27
### Fixed
- Crash on 4th click (division by zero) introduced in 1.2.0.

## [1.2.0] - 2026-11-27 [WITHDRAWN]
### Changed
- New click logic (contained a critical bug, never reached production).