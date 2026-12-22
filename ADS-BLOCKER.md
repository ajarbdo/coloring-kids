# Coloring Kids v1.1 with ads — status 2026-12-21

Integration DONE in code (not yet built/signed):
- Appodeal SDK 3.10.0.0 (same as Poker), banner bottom with 56dp reserved space (canvas never covered)
- Interstitial only after «Sاليت!» (+3s), none in first 60s, max 1 per 3 minutes
- COPPA: Appodeal.setChildDirectedTreatment(true) before initialize
- Permissions: INTERNET + ACCESS_NETWORK_STATE
- versionCode 2 / versionName 1.1, privacy policy + listing updated for ads
- App key injected at build time: gradle assembleRelease -PappodealAppKey=<KEY>

BLOCKER 1 (exact): No Appodeal app key for com.bndtsstudio.coloringkids.
The Poker key must NOT be reused (different app, not child-directed, revenue/policy misattribution).
Needed: in Appodeal dashboard (Abdo login, free, no payment) create new app
"Coloring Kids", Android, package com.bndtsstudio.coloringkids, not live in store,
child-directed/COPPA ON, banner + interstitial enabled, copy its App Key.
Parent/browser agent can do this in PC Chrome with Abdo logged in; key goes to build command, not chat.

BLOCKER 2: Gradle build currently dies ("Could not receive a message from the daemon")
— VM memory was 7.8/8 GB used by other work at build time. Retry build when memory frees;
Poker built fine with same setup (gh4 gradle home, offline m2 cache).

Then: sign with hidden_files/coloring-kids.keystore (same signer as v1.0),
verify apksigner, name coloring-kids-v1.1-ads.apk, do not click own ads.
