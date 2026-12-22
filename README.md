# Coloring Kids — لوّن والعب
Kids coloring app (12 pages, characters, tap-fill, brush, eraser, PNG save).
Package: com.bndtsstudio.coloringkids
## Build
Push triggers GitHub Actions (.github/workflows/build-apk.yml) building release APK artifact.
## Secrets (Settings > Secrets and variables > Actions) — never commit these
- APPODEAL_APP_KEY: Coloring Kids Appodeal key (COPPA/child-directed)
- KEYSTORE_BASE64: base64 of release keystore (optional; without it APK is unsigned)
- KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD
