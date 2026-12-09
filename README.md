# RAIHAN CODE AI — Android starter

Black & Gold Android starter app for the planned all-in-one creative studio.

## Included starter screens
- Claude AI Chat (UI placeholder)
- Claude Code (UI placeholder)
- 3D Cartoon Maker (UI placeholder)
- AI Video Maker (UI placeholder)
- Photo to 3D (UI placeholder)
- Code Editor, GitHub Connect, Cloud Rendering (UI placeholders)

**Important:** This is a starter APK project, not a finished AI service. The feature cards are currently informational placeholders. Real Claude features require an authorized Anthropic API integration through a secure backend. Do not put API keys in the Android app or public GitHub repository. Video and image-to-3D features also require a supported provider/backend. Blender rendering can use your existing GitHub Actions workflow.

## Build APK with GitHub Actions
1. Upload the contents of this ZIP to the root of your `Raihan-ai` repository. Keep your existing Blender files and `.github/workflows` folder; merge the new workflow file into that folder.
2. Open **Actions** in GitHub.
3. Choose **Build RAIHAN CODE AI APK** and press **Run workflow**.
4. When the run succeeds, download the `RAIHAN-CODE-AI-APK` artifact. Extract the ZIP artifact to get `app-debug.apk`.
5. Transfer `app-debug.apk` to your Android phone and install it. Android may ask you to allow installation from that source.

## Local build
Requires JDK 17 and Gradle 8.9+:
```bash
gradle assembleDebug
```

## Package
`com.raihan.codeai`
