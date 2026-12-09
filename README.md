# URCLAIM Free Mod GDPS

Android-first starter project for a free Geometry Dash private-server client and community.

## Current status
This repository is a starter Android app and CI build scaffold. It is **not yet a working Geometry Dash client or GDPS server**. The actual game client requires a legally obtained game installation and a compatible server implementation/API. This project does not include proprietary Geometry Dash assets or game files.

## Build an APK
Push to `main` or run **Actions → Build Android APK → Run workflow**. The workflow uploads a debug APK as an Actions artifact.

## Planned work
- [ ] Configure a compatible GDPS backend and database
- [ ] Connect account registration/login to that backend
- [ ] Implement level upload/download endpoints
- [ ] Add a moderator application form and private review dashboard
- [ ] Integrate a lawful, compatible game client
- [ ] Add free mod features that do not bypass online protections

## Android
The starter app targets Android 14+ compatible devices (min SDK 23). Build output is an installable starter APK, not the Geometry Dash game itself.
