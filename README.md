# GlAsSiCoN

**GlAsSiCoN** is a pure native Kotlin + Jetpack Compose Android **icon-pack application** (not a launcher) featuring **324 unique, original frosted-glass 3D icons** crafted specifically with **Vivo V70 Elite (`V2548`), Android 17 (API 37), OriginOS 7** in mind.

## Highlights
- **324 unique transparent RGBA PNG icons** (`256×256`, `drawable-nodpi`) — zero duplicates, zero placeholders, verified unique SHA-256 hashes.
- **Signature Visual Style**: Soft inflated 3D pillow geometry, milky translucent frosted glass front layers, Gaussian-diffused pastel colors bleeding & refracting inside overlapping organic silhouettes, delicate Fresnel edge rim highlights, soft studio shadows — **no rounded-square container tiles**, no flat vectors, no neon, no emojis.
- **13 Categories**: System, Communication, Social, Google, Productivity, Entertainment, Photography, Shopping, Finance, Travel, Gaming, Security, Utility.
- **Native Jetpack Compose Dashboard**:
  - Searchable offline gallery with real-time filtering & favorites
  - Light Mode, Dark Mode, and Ambient Gradient Mode
  - Individual icon preview sheet with backdrop switcher, 5 shape previews (`Freeform`, `Circle`, `Squircle`, `Rounded`, `Teardrop`), zoom slider (48–136 dp), and one-tap component mapping copy
  - Honest Vivo OriginOS 7 compatibility & apply guide
- **Full Icon-Pack Resources**: `appfilter.xml`, `drawable.xml`, `appmap.xml`, `theme_resources.xml`, `icon_pack.xml`, `icons_catalog.json`, plus standalone `IconPickerActivity`.
- **Privacy First**: Zero `INTERNET` permission, zero ads, zero billing, zero analytics, zero `QUERY_ALL_PACKAGES`.

## Reproducible Asset Pipeline
```bash
javac tools/GlassIconEngine.java tools/IconGlyphs.java tools/IconCatalog.java tools/GenerateAllIcons.java
java -Djava.awt.headless=true -cp tools GenerateAllIcons .
```
Generates all 324 icons, launcher mipmaps, showcase sheets, and XML/JSON metadata from `tools/IconCatalog.java` as the single source of truth.

## Build & Verify
```bash
./gradlew testDebugUnitTest lintDebug assembleDebug
```

## Documentation
- [Installation Guide](INSTALL_GUIDE.md)
- [Vivo OriginOS 7 Compatibility Report](COMPATIBILITY_REPORT.md)
- [Release Signing Configuration](RELEASE_SIGNING.md)
