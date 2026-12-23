# GlAsSiCoN Installation Guide

## Target Device
- **Model**: Vivo V70 Elite (`V2548`)
- **OS**: Android 17 (API 37) / OriginOS 7
- **Min Supported OS**: Android 8.0 (API 26)

## 1. Install the APK
1. Transfer or open `GlAsSiCoN-debug.apk` (or your signed release APK) on your phone.
2. When prompted, allow **Install unknown apps** for your file manager.
3. Tap **Install**, then **Open** to launch the GlAsSiCoN dashboard.

## 2. Apply on Vivo OriginOS 7 (Native System Settings)
On OriginOS 7 builds that include native third-party icon pack support:
1. Open **Settings**.
2. Navigate to **Home screen, lock screen & wallpaper → Icons**.
3. Select **GlAsSiCoN** from the installed third-party icon pack list.
4. Confirm **Apply**.

> **Note:** Vivo does not expose a documented public Android intent allowing third-party apps to silently switch the stock OriginOS icon pack in one tap. The **Apply** screen in GlAsSiCoN opens system Settings safely instead of claiming unsupported automation.

## 3. Apply via Supported Third-Party Launchers
If your regional OriginOS build does not yet expose the native third-party icon pack toggle (or on OriginOS 6 and earlier):
1. Install any supported launcher (e.g., **Nova Launcher**, **Lawnchair**, **Niagara Launcher**, **Smart Launcher 6**, **Hyperion**, **Action**, **Apex**, **ADW**, **Kvaesitso**, **POCO Launcher**).
2. Open the launcher's icon/theme settings (or tap it inside GlAsSiCoN's **Apply** tab).
3. Choose **GlAsSiCoN**.
4. You can also long-press any individual home screen icon to pick a custom icon via GlAsSiCoN's built-in `IconPickerActivity`.
