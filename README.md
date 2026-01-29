# AdminPermMod — Quick setup: rename & update

This repository is a template. Before using or publishing the mod, you MUST rename the placeholder package/folder and update the manifests and Gradle settings.

Replace tokens:
- `YOURNAME` → your Java package / username (e.g. `alice` or `com.alice`'s short id)
- `MODNAME` → module name (default: `AdminPermMod`)

Steps
1) Rename the package folder

- Path to change: `src/main/java/com/YOURNAME` → `src/main/java/com/<yourname>`
- Windows PowerShell example (run from repo root):

```powershell
Rename-Item -Path "src\main\java\com\YOURNAME" -NewName "yourname"
```

- In VS Code: right-click the `YOURNAME` folder under `src/main/java/com` and use Refactor → Rename. Then run a project-wide search/replace of `package com.YOURNAME` → `package com.yourname` if needed.

2) Update Java package declarations

- Update `package` lines at the top of all Java files to match the new folder, e.g. `package com.yourname.AdminPermMod;`
- PowerShell bulk replace example (run from repo root):

```powershell
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object {
  (Get-Content $_.FullName) -replace 'package com\.YOURNAME', 'package com.yourname' | Set-Content $_.FullName
}
```

3) Update manifest.json files

- There are manifest files in `src/main/Resources/manifest.json` and `resources/main/manifest.json` (or similar). Replace the template placeholders with your values. Use the following template as an example:

```json
{
  "Group": "com.yourname",
  "Name": "AdminPermMod",
  "Version": "1.1",
  "Description": "A clock HUD mod that displays in-game time",
  "Authors": [ { "Name": "yourname" } ],
  "Main": "com.yourname.AdminPermMod",
  "IncludesAssetPack": true
}
```

- Ensure the `Main` field matches your Java main/mod entry-class package (package + class name).

4) Update `build.gradle.kts`

- Open `build.gradle.kts` and replace any `YOURNAME` occurrences with your package id.
- Common fields to update:
  - `group = "com.yourname"`
  - `version = "1.0"` (or desired)
  - If your Gradle script sets a `mainClass` or manifest `Main-Class`, update it to the full class name: `com.yourname.AdminPermMod` (or the actual main class).

- Quick PowerShell search/replace (run from repo root):

```powershell
# Replace placeholders in build files
(Get-Content build.gradle.kts) -replace 'YOURNAME', 'yourname' | Set-Content build.gradle.kts
```

5) Clean up build artifacts (optional)

- Remove compiled folders to avoid stale package remnants:

```powershell
Remove-Item -Recurse -Force build\ classes\* , build\libs\* -ErrorAction SilentlyContinue
```

6) Build and test

- From repo root:

```powershell
./gradlew.bat clean build
```

Notes & tips
- Use a Java-aware refactor (IDE) to rename packages so imports update automatically.
- Double-check all manifest `Main` / `Group` values match your new package name.
- If you plan to publish the mod, ensure the `Group` is a valid reverse-domain identifier you control (e.g. `com.example`).

If you want, I can also:
- run a safe search-and-replace in the repo to rename `YOURNAME` → your chosen value, or
- update the `manifest.json` and `build.gradle.kts` directly if you provide the new `YOURNAME` and `MODNAME` values.

---
Generated from project template on 2026-01-29.
