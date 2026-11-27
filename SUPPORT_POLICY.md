# Support Policy — Release App

## 1. Minimum supported OS (minSdk)
- Current minSdk: 24 (Android 7.0).
- minSdk is raised once a year, only when the share of devices on the dropped
  version falls below 2% (checked in Play Console / Firebase Analytics).
- Users are notified in the changelog one release before the change.

## 2. Dependency and targetSdk update schedule
- Dependencies are reviewed monthly (Dependabot or manual check).
- Security patches are applied within 7 days.
- targetSdk is raised every year to meet Google Play requirements
  (usually before the end of August); the exact deadline is checked in Play Console.

## 3. Version lifecycle
- LTS: the latest MAJOR version receives bug and security fixes for 12 months.
- Previous MINOR versions: fixes only through the next MINOR release.
- EOL: versions older than 12 months are not supported; users are asked to update.

## 4. Backups
- Keystore: encrypted copy in two separate places (private cloud + offline drive).
  Passwords are stored in a password manager, never in the repository.
- Repository: hosted on GitHub; a mirror/archive is created before every MAJOR release.
- mapping.txt: stored for every released version.

## 5. Incident and vulnerability response
1. Detection: Crashlytics alerts, user reports, security reports.
2. Triage within the SLA (P1: 4 hours).
3. Halt the rollout, enable a kill switch / feature flag if available.
4. Fix, test, release a hotfix with an increased versionCode.
5. Notify users in the release notes and close the related issues.
6. Post-incident review: record the cause, recovery time and prevention steps.