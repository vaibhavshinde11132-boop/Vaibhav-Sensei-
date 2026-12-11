# Vaibhav Japanese Sensei — Android
A lightweight Android WebView APK wrapper around the existing Vaibhav Japanese Sensei HTML learning app.

## Build APK
- Push to `main` or run **Actions → Build Vaibhav Sensei APK → Run workflow**.
- Download `vaibhav-sensei-apk` from the completed workflow run, extract the ZIP, and install `app-debug.apk`.
- Push a tag such as `v1.0.0` to publish the APK as a GitHub Release asset.
- The workflow fails if the APK is 40 MB or larger.

## App
- Name: Vaibhav Sensei; application ID: `com.vaibhav.sensei`.
- Android shell: WebView; bundled page: `app/src/main/assets/index.html`.
- The current source contains a starter-sized vocabulary/quiz set, not 1,000 words, 1,000 sentences, and 1,000 questions.

## Authentication and tokens
There is no app sign-in, OAuth, cookie session, JWT, or app-token flow in this codebase. Study content is local. The AI helper makes a direct HTTPS POST to Google's Gemini Generative Language API. Its `apiKey` variable is an empty placeholder; no credential is included, stored, or refreshed. Never place a real Gemini key in the HTML/APK because APK assets can be extracted. For production AI access, proxy requests through a backend and keep `GEMINI_API_KEY` in server-side secrets.

## Offline limitations
The page is packaged locally and local progress is persisted by the web app, but the HTML still loads Tailwind CSS, fonts, and icons from CDNs; AI translation also needs Gemini internet access. Thus this initial APK is not fully offline-first on first launch. A fully offline release needs those assets bundled locally and larger learning databases added.
