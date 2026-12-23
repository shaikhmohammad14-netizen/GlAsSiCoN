# GlAsSiCoN Compatibility Report — Vivo V70 Elite (V2548) / OriginOS 7

*Prepared without fabricating or claiming unsupported private OS integrations.*

## Summary Matrix

| Environment | Support Status | Details & Evidence |
| --- | --- | --- |
| **Vivo V70 Elite (V2548), OriginOS 7 (Android 17)** | **Native Settings Support (Build-Dependent)** | Updated OriginOS 7 builds introduced native third-party icon pack selection under **Settings → Home screen, lock screen & wallpaper → Icons**. Direct programmatic one-tap apply is **not** exposed via a documented public API, so GlAsSiCoN intentionally opens Settings honestly rather than claiming automatic apply. |
| **OriginOS 6 & earlier / FuntouchOS** | **Third-Party Launcher Required** | Older Vivo stock launchers do not parse standard `appfilter.xml` icon-pack APKs and rely on Vivo's proprietary `.itz` theme store format. Use Nova, Lawnchair, Niagara, or Smart Launcher 6 instead. |
| **Nova Launcher** | **Full Support** | Declares `com.novalauncher.THEME` + `com.teslacoilsw.launcher.THEME` intent filters, `<meta-data>` pointing to `@xml/appfilter`, and safe apply intent check. |
| **Lawnchair / Niagara / Smart Launcher 6** | **Full Support** | Declares `app.lawnchair.ICONPACK`, `ch.deletescape.lawnchair.ICONPACK`, `bitpit.launcher.THEME`, `ginlemon.smartlauncher.THEMES`, plus `res/values/icon_pack.xml`, `res/xml/drawable.xml`, and `res/xml/appmap.xml`. |
| **ADW / Apex / Action / Poco / Hyperion / Solo / Sony / TSF** | **Full Discovery & Picker Support** | Declares standard launcher theme intent filters and standalone `IconPickerActivity` (`org.adw.launcher.icons.ACTION_PICK_ICON`, `ACTION_PICK`, `ACTION_GET_CONTENT`). |
| **Android 17 (API 37) Large-Screen Resizability** | **Compliant** | `android:resizeableActivity="true"`, `GridCells.Adaptive(minSize = 86.dp)`, edge-to-edge `safeDrawing` window insets, `enableOnBackInvokedCallback="true"`. |
| **Permissions & Privacy** | **Zero Sensitive Permissions** | No `INTERNET`, no `READ/WRITE_EXTERNAL_STORAGE`, no `AD_ID`, no `QUERY_ALL_PACKAGES`. Uses a minimal `<queries>` manifest block strictly for discovering supported launchers. |

## Important Honest Disclaimers
1. **System icon package variance:** Vivo/BBK system package names and launcher activities (e.g., `com.vivo.dialer`, `com.bbk.calendar`, `com.vivo.gallery`, `com.iqoo.secure`) can vary across regional China/India/Global OriginOS ROM builds. Standard AOSP and Google app component entries are mapped alongside known Vivo/BBK mappings.
2. **No `.itz` injection:** Converting APKs into proprietary Vivo `.itz` theme files or using privileged Shizuku/ADB hacks is intentionally excluded to keep GlAsSiCoN safe, pure, and non-invasive.
3. **No custom launcher:** GlAsSiCoN strictly implements an icon pack + companion Compose gallery/preview dashboard.
