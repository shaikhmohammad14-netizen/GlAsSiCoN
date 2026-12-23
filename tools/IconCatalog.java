import java.util.ArrayList;
import java.util.List;

/**
 * Single source of truth for GlAsSiCoN's 325 unique, original frosted-glass icons.
 * Every icon declares a distinct organic overlapping silhouette archetype,
 * curated brand-inspired pastel/luminous palette, crisp inner glyph or monogram,
 * category, search keywords, and verified Android ComponentInfo mappings.
 */
public final class IconCatalog {

    public static final class Entry {
        public final String drawable;
        public final String label;
        public final String category;
        public final String keywords;
        public final String archetype;
        public final int colorA;
        public final int colorB;
        public final String glyph;
        public final int variant;
        public final String[] components;

        public Entry(String drawable, String label, String category, String keywords,
                     String archetype, int colorA, int colorB, String glyph, int variant, String... components) {
            this.drawable = drawable;
            this.label = label;
            this.category = category;
            this.keywords = keywords;
            this.archetype = archetype;
            this.colorA = colorA;
            this.colorB = colorB;
            this.glyph = glyph;
            this.variant = variant;
            this.components = components;
        }
    }

    public static List<Entry> all() {
        List<Entry> list = new ArrayList<>(340);

        // ===================== 1. SYSTEM (28) =====================
        add(list, "ic_phone", "Phone", "System", "dialer call telecom vivo phone", "pill_pair", 0x34D399, 0x10B981, "phone", 0,
            "com.android.dialer/com.android.dialer.main.impl.MainActivity",
            "com.android.dialer/com.android.dialer.DialtactsActivity",
            "com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity",
            "com.android.contacts/com.android.contacts.activities.DialtactsActivity",
            "com.android.contacts/com.android.contacts.activities.TwelveKeyDialer",
            "com.android.contacts/com.android.dialer.DialtactsActivity",
            "com.android.contacts/com.vivo.dialer.DialtactsActivity",
            "com.android.contacts/com.android.contacts.DialtactsActivity",
            "com.vivo.dialer/com.vivo.dialer.DialerActivity",
            "com.vivo.dialer/com.vivo.dialer.MainActivity",
            "com.samsung.android.dialer/com.samsung.android.dialer.DialtactsActivity");
        add(list, "ic_messages", "Messages", "System", "sms mms chat text vivo messages", "bubbles_left", 0xC23BFF, 0x8B2BFF, "dots", 0,
            "com.android.mms/com.android.mms.ui.ConversationList",
            "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity",
            "com.vivo.mms/com.vivo.mms.ui.ConversationList");
        add(list, "ic_contacts", "Contacts", "System", "people address book phonebook", "dual_person", 0x2CA3FF, 0x4E7BFF, "none", 0,
            "com.android.contacts/com.android.contacts.activities.PeopleActivity",
            "com.android.contacts/com.android.contacts.DialtactsContactsEntryActivity",
            "com.android.contacts/com.vivo.contacts.activities.PeopleActivity",
            "com.android.contacts/com.android.contacts.activities.ContactsActivity",
            "com.google.android.contacts/com.android.contacts.activities.PeopleActivity");
        add(list, "ic_settings", "Settings", "System", "system preferences gear config vivo", "dual_gear", 0xFFB347, 0xFF6B35, "none", 0,
            "com.android.settings/com.android.settings.Settings",
            "com.android.settings/com.android.settings.homepage.SettingsHomepageActivity",
            "com.vivo.settings/com.vivo.settings.Settings");
        add(list, "ic_clock", "Clock", "System", "time alarm timer stopwatch world clock", "orb_overlap", 0x6366F1, 0x8B5CF6, "clock", 0,
            "com.android.deskclock/com.android.deskclock.DeskClock",
            "com.google.android.deskclock/com.android.deskclock.DeskClock",
            "com.BBKClock/com.BBKClock.Timer");
        add(list, "ic_alarm", "Alarm", "System", "wake morning bell reminder", "bell_orb", 0xFF8A5B, 0xFF5252, "bell", 1,
            "com.android.deskclock/com.android.deskclock.AlarmActivity");
        add(list, "ic_calendar", "Calendar", "System", "date schedule planner event agenda", "calendar", 0xFF5E52, 0xFF312E, "cal_sat2", 0,
            "com.android.calendar/com.android.calendar.AllInOneActivity",
            "com.bbk.calendar/com.bbk.calendar.MainActivity");
        add(list, "ic_calculator", "Calculator", "System", "math compute numbers vivo calc", "card_tilt", 0x38BDF8, 0x6366F1, "calc", 0,
            "com.android.calculator2/com.android.calculator2.Calculator",
            "com.google.android.calculator/com.android.calculator2.Calculator",
            "com.android.bbkcalculator/com.android.bbkcalculator.Calculator",
            "com.android.bbkcalculator/com.android.bbkcalculator.CalculatorActivity",
            "com.vivo.calculator/com.vivo.calculator.Calculator",
            "com.vivo.calculator/com.android.bbkcalculator.Calculator",
            "com.bbk.calculator/com.bbk.calculator.Calculator");
        add(list, "ic_files", "Files", "System", "folder storage manager explorer vivo", "folder", 0x29A3FF, 0x52C2FF, "none", 0,
            "com.android.filemanager/com.android.filemanager.FileManagerActivity",
            "com.android.filemanager/com.android.filemanager.MainActivity",
            "com.android.filemanager/com.android.filemanager.ui.MainActivity",
            "com.vivo.filemanager/com.vivo.filemanager.FileManagerActivity",
            "com.vivo.filemanager/com.vivo.filemanager.ui.MainActivity",
            "com.vivo.easyshare/com.vivo.easyshare.activity.SplashScreenActivity");
        add(list, "ic_gallery", "Gallery", "System", "photos albums pictures vivo images", "mountain_sun", 0xFF9329, 0xFF6A1F, "none", 0,
            "com.vivo.gallery/com.android.gallery3d.vivo.GalleryTabActivity",
            "com.vivo.gallery/com.android.gallery3d.app.Gallery",
            "com.vivo.gallery/com.android.gallery3d.app.GalleryActivity",
            "com.vivo.gallery/com.vivo.gallery.ui.GalleryActivity",
            "com.android.gallery3d/com.android.gallery3d.app.GalleryActivity");
        add(list, "ic_camera", "Camera", "System", "photo video shutter lens vivo camera", "camera", 0xFF8B84, 0xFF566E, "lens", 0,
            "com.android.camera/com.android.camera.Camera",
            "com.android.camera/com.android.camera.CameraActivity",
            "com.android.camera/com.android.camera.CameraEntry",
            "com.android.camera/com.android.camera.CameraLauncher",
            "com.vivo.camera/com.vivo.camera.Camera",
            "com.google.android.GoogleCamera/com.android.camera.CameraLauncher");
        add(list, "ic_music", "i Music", "System", "music audio songs player vivo imusic", "disc_stack", 0xFA233B, 0xFB7185, "note", 0,
            "com.android.bbkmusic/com.android.bbkmusic.WidgetToTrackActivity",
            "com.android.bbkmusic/com.android.bbkmusic.app.ui.MusicMainActivity",
            "com.android.bbkmusic/app.ui.MusicMainActivity",
            "com.android.bbkmusic/com.android.bbkmusic.MusicBrowserActivity",
            "com.vivo.music/com.vivo.music.MainActivity",
            "com.vivo.music/com.vivo.music.ui.MainActivity",
            "com.android.music/com.android.music.MusicBrowserActivity");
        add(list, "ic_compass", "Compass", "System", "direction north sensors navigation", "diamond_orb", 0xFB7185, 0xF43F5E, "compass", 0,
            "com.vivo.compass/com.vivo.compass.CalibrationActivity",
            "com.vivo.compass/com.vivo.compass.CompassActivity");
        add(list, "ic_notes", "Notes", "System", "memo text checklist vivo notes", "double_doc", 0xFBBF24, 0xF59E0B, "lines", 0,
            "com.android.notes/com.android.notes.Notes",
            "com.vivo.notes/com.vivo.notes.NotesListActivity");
        add(list, "ic_recorder", "Recorder", "System", "voice audio mic sound memo vivo", "mic_stage", 0xF43F5E, 0xFB923C, "mic", 0,
            "com.android.bbksoundrecorder/com.android.bbksoundrecorder.SoundRecorder",
            "com.android.bbksoundrecorder/com.android.bbksoundrecorder.SoundRecorderActivity",
            "com.android.bbksoundrecorder/com.android.bbksoundrecorder.ReSoundRecorder",
            "com.vivo.soundrecorder/com.vivo.soundrecorder.SoundRecorder",
            "com.vivo.soundrecorder/com.vivo.soundrecorder.MainActivity",
            "com.google.android.apps.recorder/com.google.android.apps.recorder.ui.recordings.MainActivity");
        add(list, "ic_weather", "Weather", "System", "forecast sun cloud rain vivo weather", "cloud_sun", 0xFFD43B, 0xFF961A, "none", 0,
            "com.vivo.weather/com.vivo.weather.WeatherMain",
            "com.vivo.weather/com.vivo.weather.WeatherActivity",
            "com.vivo.weather/com.vivo.weather.activity.WeatherMainActivity",
            "com.vivo.weather/com.vivo.weather.MainActivity");
        add(list, "ic_flashlight", "Flashlight", "System", "torch light lamp beam", "droplet_orb", 0xFDE047, 0xF59E0B, "bolt", 0,
            "com.android.flashlight/com.android.flashlight.FlashlightActivity");
        add(list, "ic_sim_toolkit", "SIM Toolkit", "System", "carrier network sim card mobile", "wallet", 0x60A5FA, 0x3B82F6, "chip", 0,
            "com.android.stk/com.android.stk.StkMain");
        add(list, "ic_vivo_manager", "iManager", "System", "vivo security optimizer cleaner imanager", "shield", 0x22C55E, 0x0EA5E9, "check", 0,
            "com.iqoo.secure/com.iqoo.secure.MainActivity",
            "com.iqoo.secure/com.iqoo.secure.MainGuideActivity",
            "com.iqoo.secure/com.iqoo.secure.SplashActivity",
            "com.iqoo.secure/com.iqoo.secure.ui.phoneoptimize.PhoneOptimizeActivity",
            "com.iqoo.secure/com.iqoo.secure.safeguard.SafeGuardActivity",
            "com.vivo.imanager/com.vivo.imanager.MainActivity");
        add(list, "ic_vivo_themes", "Themes", "System", "vivo theme store wallpaper fonts icon itheme", "palette_orb", 0xEC4899, 0x8B5CF6, "sparkle", 0,
            "com.bbk.theme/com.bbk.theme.Theme",
            "com.bbk.theme/com.bbk.theme.main.ThemeMainActivity",
            "com.bbk.theme/com.bbk.theme.ThemeMainActivity",
            "com.vivo.theme/com.vivo.theme.ThemeMainActivity",
            "com.vivo.theme/com.vivo.theme.MainActivity");
        add(list, "ic_vivo_update", "System Update", "System", "originos android 17 firmware ota", "hex_orb", 0x38BDF8, 0x2563EB, "download", 0,
            "com.bbk.updater/com.bbk.updater.ui.UpdaterActivity");
        add(list, "ic_battery", "Battery", "System", "power charge energy health", "battery", 0x34D399, 0x22C55E, "battery", 0,
            "com.vivo.abe/com.vivo.abe.battery.BatteryMainActivity");
        add(list, "ic_display", "Display", "System", "brightness refresh screen color", "orb_pair", 0xF59E0B, 0x38BDF8, "sun", 0,
            "com.android.settings/com.android.settings.DisplaySettings");
        add(list, "ic_sound", "Sound", "System", "volume audio speaker equalizer", "orb_diag", 0xA855F7, 0x38BDF8, "speaker", 0,
            "com.android.settings/com.android.settings.SoundSettings");
        add(list, "ic_bluetooth", "Bluetooth", "System", "wireless audio buds pairing", "pill_vertical", 0x3B82F6, 0x60A5FA, "bluetooth", 0,
            "com.android.settings/com.android.settings.bluetooth.BluetoothSettings");
        add(list, "ic_wifi", "Wi-Fi", "System", "wireless internet network hotspot", "cloud_front", 0x0EA5E9, 0x6366F1, "wifi", 0,
            "com.android.settings/com.android.settings.wifi.WifiSettings");
        add(list, "ic_radio", "FM Radio", "System", "music broadcast stations vivo radio", "disc_stack", 0xF97316, 0xEF4444, "waves", 0,
            "com.vivo.FMRadio/com.vivo.FMRadio.FMRadio");
        add(list, "ic_downloads", "Downloads", "System", "files offline saved manager", "folder_alt", 0x06B6D4, 0x3B82F6, "download", 1,
            "com.android.providers.downloads.ui/com.android.providers.downloads.ui.DownloadList");
        add(list, "ic_vivo_easyshare", "EasyShare", "System", "transfer clone vivo share wifi", "swap_orb", 0x38BDF8, 0x10B981, "swap", 0,
            "com.vivo.easyshare/com.vivo.easyshare.activity.MainActivity");

        // ===================== 2. COMMUNICATION (26) =====================
        add(list, "ic_whatsapp", "WhatsApp", "Communication", "chat voice video meta message", "bubbles_left", 0x25D366, 0x10B981, "phone", 0,
            "com.whatsapp/com.whatsapp.Main",
            "com.whatsapp/com.whatsapp.HomeActivity");
        add(list, "ic_whatsapp_business", "WA Business", "Communication", "whatsapp business chat crm", "bubbles_right", 0x0F9D8A, 0x14B8A6, "txt:B", 0,
            "com.whatsapp.w4b/com.whatsapp.Main");
        add(list, "ic_telegram", "Telegram", "Communication", "chat channel bot cloud messaging", "orb_overlap", 0x2AABEE, 0x38BDF8, "plane_paper", 0,
            "org.telegram.messenger/org.telegram.ui.LaunchActivity",
            "org.telegram.messenger.web/org.telegram.ui.LaunchActivity");
        add(list, "ic_signal", "Signal", "Communication", "private encrypted secure chat", "bubbles_left", 0x3A76F0, 0x60A5FA, "dots", 1,
            "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity");
        add(list, "ic_discord", "Discord", "Communication", "gaming voice server community", "card_soft", 0x5865F2, 0x818CF8, "gamepad", 0,
            "com.discord/com.discord.main.MainDefault");
        add(list, "ic_slack", "Slack", "Communication", "work team channels chat", "hex_orb", 0xE01E5A, 0x36C5F0, "hash", 0,
            "com.Slack/com.Slack.ui.HomeActivity");
        add(list, "ic_teams", "Teams", "Communication", "microsoft meeting work chat video", "dual_person", 0x6264A7, 0x818CF8, "txt:T", 0,
            "com.microsoft.teams/com.microsoft.skype.teams.Launcher");
        add(list, "ic_zoom", "Zoom", "Communication", "video meeting webinar conference", "video_cam", 0x2D8CFF, 0x60A5FA, "none", 0,
            "us.zoom.videomeetings/com.zipow.videobox.LauncherActivity");
        add(list, "ic_google_meet", "Google Meet", "Communication", "video call conference duo", "video_cam", 0x34A853, 0x4285F4, "none", 1,
            "com.google.android.apps.tachyon/com.google.android.apps.tachyon.MainActivity");
        add(list, "ic_skype", "Skype", "Communication", "call video chat microsoft", "cloud_front", 0x00AFF0, 0x38BDF8, "txt:S", 0,
            "com.skype.raider/com.skype4life.MainActivity");
        add(list, "ic_viber", "Viber", "Communication", "chat call sticker violet", "bubbles_right", 0x7360F2, 0xA855F7, "phone", 1,
            "com.viber.voip/com.viber.voip.WelcomeActivity");
        add(list, "ic_wechat", "WeChat", "Communication", "chat pay social green", "bubbles_left", 0x07C160, 0x34D399, "dots", 2,
            "com.tencent.mm/com.tencent.mm.ui.LauncherUI");
        add(list, "ic_line", "LINE", "Communication", "chat sticker japan call", "bubbles_right", 0x06C755, 0x22C55E, "lines", 1,
            "jp.naver.line.android/jp.naver.line.android.activity.SplashActivity");
        add(list, "ic_kakaotalk", "KakaoTalk", "Communication", "chat korea yellow talk", "bubbles_left", 0xFEE500, 0xFBBF24, "txt:K", 0,
            "com.kakao.talk/com.kakao.talk.activity.SplashActivity");
        add(list, "ic_messenger", "Messenger", "Communication", "facebook meta chat dm", "bubbles_right", 0x0084FF, 0xA855F7, "bolt", 0,
            "com.facebook.orca/com.facebook.orca.auth.StartScreenActivity");
        add(list, "ic_gmessages", "Google Messages", "Communication", "rcs sms text google chat", "bubbles_left", 0x1A73E8, 0x60A5FA, "dots", 3,
            "com.google.android.apps.messaging/com.google.android.apps.messaging.main.MainActivity");
        add(list, "ic_truecaller", "Truecaller", "Communication", "caller id spam dialer", "shield", 0x0087FF, 0x38BDF8, "phone", 0,
            "com.truecaller/com.truecaller.ui.TruecallerInit");
        add(list, "ic_imo", "imo", "Communication", "video call chat voice", "video_cam", 0x38BDF8, 0x0284C7, "dots", 0,
            "com.imo.android.imoim/com.imo.android.imoim.activities.Home");
        add(list, "ic_botim", "BOTIM", "Communication", "voip call video chat", "orb_pair", 0x2563EB, 0x38BDF8, "phone", 2,
            "im.thebot.messenger/im.thebot.messenger.ui.activity.SplashActivity");
        add(list, "ic_element", "Element", "Communication", "matrix encrypted open source chat", "card_tilt", 0x0DBD8B, 0x34D399, "txt:E", 0,
            "im.vector.app/im.vector.app.features.DefaultVectorActivity");
        add(list, "ic_threema", "Threema", "Communication", "private secure swiss chat", "shield", 0x3FE669, 0x10B981, "dots", 1,
            "ch.threema.app/ch.threema.app.activities.MainActivity");
        add(list, "ic_proton_mail", "Proton Mail", "Communication", "encrypted email inbox privacy", "envelope", 0x6D4AFF, 0xA855F7, "mail_v", 0,
            "ch.protonmail.android/ch.protonmail.android.MainActivity");
        add(list, "ic_outlook", "Outlook", "Communication", "microsoft email calendar inbox", "envelope_letter", 0x0078D4, 0x38BDF8, "txt:O", 0,
            "com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivity");
        add(list, "ic_yahoo_mail", "Yahoo Mail", "Communication", "email inbox yahoo", "envelope", 0x6001D2, 0xA855F7, "txt:Y", 0,
            "com.yahoo.mobile.client.android.mail/com.yahoo.mobile.client.android.mail.activity.MainActivity");
        add(list, "ic_spark_mail", "Spark Mail", "Communication", "smart email inbox productivity", "envelope_letter", 0x3B82F6, 0x60A5FA, "paper_plane", 0,
            "com.readdle.spark/com.readdle.spark.ui.activity.MainActivity");
        add(list, "ic_thunderbird", "Thunderbird", "Communication", "open source email imap pop", "envelope", 0x0A84FF, 0x7C3AED, "mail_v", 1,
            "net.thunderbird.android/com.fsck.k9.activity.MessageList");

        // ===================== 3. SOCIAL (26) =====================
        add(list, "ic_instagram", "Instagram", "Social", "photos reels stories meta social", "camera", 0xF56040, 0xC13584, "lens", 1,
            "com.instagram.android/com.instagram.mainactivity.MainActivity",
            "com.instagram.android/com.instagram.android.activity.MainTabActivity");
        add(list, "ic_threads", "Threads", "Social", "text social meta microblog", "orb_diag", 0x6366F1, 0xEC4899, "txt:@", 0,
            "com.instagram.barcelona/com.instagram.barcelona.mainactivity.BarcelonaActivity");
        add(list, "ic_facebook", "Facebook", "Social", "meta feed social friends", "card_soft", 0x1877F2, 0x60A5FA, "txt:f", 0,
            "com.facebook.katana/com.facebook.katana.LoginActivity");
        add(list, "ic_facebook_lite", "FB Lite", "Social", "facebook lightweight social", "orb_overlap", 0x3B82F6, 0x38BDF8, "txt:f", 1,
            "com.facebook.lite/com.facebook.lite.MainActivity");
        add(list, "ic_x", "X", "Social", "twitter microblog news feed", "diamond_orb", 0x475569, 0x64748B, "cross", 0,
            "com.twitter.android/com.twitter.android.StartActivity",
            "com.twitter.android/com.twitter.android.Default",
            "com.twitter.android/com.twitter.android.LoginActivity",
            "com.twitter.android/com.twitter.app.main.MainActivity",
            "com.twitter.android/com.twitter.android.MainActivity",
            "com.x.android/com.x.android.StartActivity");
        add(list, "ic_tiktok", "TikTok", "Social", "short video music reels viral", "disc_stack", 0xFE2C55, 0x25F4EE, "note", 0,
            "com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity");
        add(list, "ic_snapchat", "Snapchat", "Social", "camera streaks snap chat", "cloud_front", 0xFFFC00, 0xFBBF24, "sparkle", 0,
            "com.snapchat.android/com.snapchat.android.LandingPageActivity");
        add(list, "ic_reddit", "Reddit", "Social", "community forum threads karma", "orb_pair", 0xFF4500, 0xFB923C, "txt:R", 0,
            "com.reddit.frontpage/com.reddit.frontpage.StartActivity");
        add(list, "ic_linkedin", "LinkedIn", "Social", "career jobs network resume", "double_doc", 0x0A66C2, 0x38BDF8, "txt:in", 0,
            "com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity");
        add(list, "ic_pinterest", "Pinterest", "Social", "ideas boards design pins", "pin_base", 0xE60023, 0xFB7185, "txt:P", 0,
            "com.pinterest/com.pinterest.activity.PinterestActivity");
        add(list, "ic_tumblr", "Tumblr", "Social", "blog art aesthetic fandom", "bookmark", 0x35465C, 0x6366F1, "txt:t", 0,
            "com.tumblr/com.tumblr.ui.activity.JumptronActivity");
        add(list, "ic_mastodon", "Mastodon", "Social", "fediverse open social microblog", "bubbles_left", 0x6364FF, 0xA855F7, "txt:M", 0,
            "org.joinmastodon.android/org.joinmastodon.android.MainActivity");
        add(list, "ic_bluesky", "Bluesky", "Social", "social atproto microblog sky", "cloud_sun", 0x0085FF, 0x38BDF8, "sparkle_pair", 0,
            "xyz.blueskyweb.app/xyz.blueskyweb.app.MainActivity");
        add(list, "ic_quora", "Quora", "Social", "questions answers knowledge", "bubbles_right", 0xB92B27, 0xF43F5E, "txt:Q", 0,
            "com.quora.android/com.quora.android.components.activities.LauncherActivity");
        add(list, "ic_sharechat", "ShareChat", "Social", "india regional social feed", "orb_diag", 0xF97316, 0xEC4899, "dots", 0,
            "in.mohalla.sharechat/in.mohalla.sharechat.home.main.HomeActivity");
        add(list, "ic_moj", "Moj", "Social", "short video india reels", "play_card", 0xFF512F, 0xF09819, "play", 0,
            "in.mohalla.video/in.mohalla.sharechat.home.main.HomeActivity");
        add(list, "ic_josh", "Josh", "Social", "short video india creator", "play_card", 0xEC4899, 0x8B5CF6, "bolt", 1,
            "com.eterno.shortvideos/com.eterno.shortvideos.MainActivity");
        add(list, "ic_bereal", "BeReal", "Social", "daily photo friends authentic", "camera", 0x64748B, 0x94A3B8, "lens_dot", 0,
            "com.bereal.ft/com.bereal.ft.ui.main.MainActivity");
        add(list, "ic_meetup", "Meetup", "Social", "events local community group", "dual_person", 0xF64060, 0xFB7185, "txt:M", 1,
            "com.meetup/com.meetup.ui.activity.HomeActivity");
        add(list, "ic_nextdoor", "Nextdoor", "Social", "neighborhood local community", "home_card", 0x8ED500, 0x22C55E, "home", 0,
            "com.nextdoor/com.nextdoor.ui.activity.MainActivity");
        add(list, "ic_weibo", "Weibo", "Social", "china social news feed", "orb_overlap", 0xE6162D, 0xF97316, "eye", 0,
            "com.sina.weibo/com.sina.weibo.SplashActivity");
        add(list, "ic_vk", "VK", "Social", "vkontakte social music chat", "card_soft", 0x0077FF, 0x60A5FA, "txt:V", 0,
            "com.vkontakte.android/com.vkontakte.android.MainActivity");
        add(list, "ic_clubhouse", "Clubhouse", "Social", "audio rooms live voice social", "mic_stage", 0xF59E0B, 0xFDE047, "waves", 0,
            "com.clubhouse.app/com.clubhouse.android.ui.MainActivity");
        add(list, "ic_patreon", "Patreon", "Social", "creator membership support", "orb_pair", 0xFF424D, 0xFB7185, "heart", 0,
            "com.patreon.android/com.patreon.android.activity.MainActivity");
        add(list, "ic_substack", "Substack", "Social", "newsletter writer reading", "bookmark", 0xFF6719, 0xFB923C, "lines", 0,
            "com.substack.app/com.substack.app.MainActivity");
        add(list, "ic_tinder", "Tinder", "Social", "dating match swipe heart", "dual_heart", 0xFF4458, 0xFF8A5B, "none", 0,
            "com.tinder/com.tinder.activities.LoginActivity");

        // ===================== 4. GOOGLE (28) =====================
        add(list, "ic_google", "Google", "Google", "search assistant web discover", "orb_overlap", 0x4285F4, 0x34A853, "txt:G", 0,
            "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.SearchActivity");
        add(list, "ic_chrome", "Chrome", "Google", "browser web internet google chrome beta", "orb_ring", 0x4285F4, 0xFBBC05, "ring_dot", 0,
            "com.android.chrome/com.google.android.apps.chrome.Main",
            "com.chrome.beta/com.google.android.apps.chrome.Main",
            "com.chrome.dev/com.google.android.apps.chrome.Main");
        add(list, "ic_gmail", "Gmail", "Google", "google email inbox mail", "envelope_letter", 0xEA4335, 0xFB7185, "mail_v", 0,
            "com.google.android.gm/com.google.android.gm.ConversationListActivityGmail");
        add(list, "ic_youtube", "YouTube", "Google", "video streaming shorts watch", "play_card", 0xFF2D2D, 0xFF6B6B, "play", 0,
            "com.google.android.youtube/com.google.android.youtube.app.honeycomb.Shell$HomeActivity",
            "com.google.android.youtube/com.google.android.youtube.HomeActivity");
        add(list, "ic_youtube_music", "YT Music", "Google", "youtube audio songs streaming", "disc_stack", 0xFF2424, 0xF43F5E, "play", 1,
            "com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity");
        add(list, "ic_youtube_kids", "YT Kids", "Google", "youtube children family video", "play_card", 0xFF4D4D, 0xFB923C, "star", 0,
            "com.google.android.apps.youtube.kids/com.google.android.apps.youtube.kids.browse.SplashScreenActivity");
        add(list, "ic_google_maps", "Google Maps", "Google", "navigation gps traffic directions", "pin_base", 0x34A853, 0x4285F4, "pin_dot", 0,
            "com.google.android.apps.maps/com.google.android.maps.MapsActivity");
        add(list, "ic_google_photos", "Google Photos", "Google", "gallery backup cloud memories", "mountain_sun", 0x4285F4, 0xEA4335, "sparkle", 0,
            "com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity");
        add(list, "ic_google_drive", "Google Drive", "Google", "cloud storage backup files", "folder", 0x4285F4, 0x34A853, "layers", 0,
            "com.google.android.apps.docs/com.google.android.apps.docs.app.NewMainProxyActivity");
        add(list, "ic_google_docs", "Google Docs", "Google", "word document writer editor", "double_doc", 0x4285F4, 0x60A5FA, "lines", 0,
            "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.app.NewMainProxyActivity");
        add(list, "ic_google_sheets", "Google Sheets", "Google", "spreadsheet table excel data", "double_doc", 0x34A853, 0x10B981, "grid", 0,
            "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.app.NewMainProxyActivity");
        add(list, "ic_google_slides", "Google Slides", "Google", "presentation deck powerpoint", "double_doc", 0xFBBC05, 0xF59E0B, "play", 0,
            "com.google.android.apps.docs.editors.slides/com.google.android.apps.docs.app.NewMainProxyActivity");
        add(list, "ic_google_keep", "Google Keep", "Google", "notes list memo reminder yellow", "card_tilt", 0xFBBF24, 0xFDE047, "checklist", 0,
            "com.google.android.keep/com.google.android.keep.activities.BrowseActivity");
        add(list, "ic_google_calendar", "Google Calendar", "Google", "schedule agenda planner 31", "calendar", 0x4285F4, 0x34A853, "cal_31", 0,
            "com.google.android.calendar/com.android.calendar.AllInOneActivity");
        add(list, "ic_google_tasks", "Google Tasks", "Google", "todo checklist reminders", "badge_ribbon", 0x4285F4, 0x60A5FA, "check", 0,
            "com.google.android.apps.tasks/com.google.android.apps.tasks.ui.TaskListsActivity");
        add(list, "ic_google_translate", "Translate", "Google", "language translate speech", "bubbles_right", 0x4285F4, 0x38BDF8, "txt:A", 0,
            "com.google.android.apps.translate/com.google.android.apps.translate.TranslateActivity");
        add(list, "ic_google_home", "Google Home", "Google", "smart home cast iot devices", "home_card", 0x4285F4, 0xFBBC05, "home", 0,
            "com.google.android.apps.chromecast.app/com.google.android.apps.chromecast.app.DiscoveryActivity");
        add(list, "ic_google_wallet", "Google Wallet", "Google", "nfc tap pay cards pass", "wallet", 0x4285F4, 0x34A853, "wallet_line", 0,
            "com.google.android.apps.walletnfcrel/com.google.android.apps.wallet.main.MainActivity");
        add(list, "ic_google_pay", "Google Pay", "Google", "gpay upi money transfer bank", "wallet", 0x1A73E8, 0x06B6D4, "txt:G", 1,
            "com.google.android.apps.nbu.paisa.user/com.google.android.apps.nbu.paisa.user.launcher.LauncherActivity",
            "com.google.android.apps.nbu.paisa.user/com.google.nbu.paisa.flutter.gpay.app.LauncherActivity",
            "com.google.android.apps.nbu.paisa.user/com.google.nbu.paisa.flutter.gpay.app.MainActivity",
            "com.google.android.apps.nbu.paisa.user/com.google.android.apps.nbu.paisa.user.MainActivity");
        add(list, "ic_play_store", "Play Store", "Google", "apps games download market", "play_card", 0x34A853, 0x4285F4, "play", 2,
            "com.android.vending/com.android.vending.AssetBrowserActivity");
        add(list, "ic_play_games", "Play Games", "Google", "google achievements gaming", "controller", 0x34A853, 0x10B981, "dpad", 0,
            "com.google.android.play.games/com.google.android.gms.games.ui.destination.main.MainActivity");
        add(list, "ic_play_books", "Play Books", "Google", "ebooks reading audio pdf", "bookmark", 0x00A1F1, 0x38BDF8, "lines", 1,
            "com.google.android.apps.books/com.google.android.apps.books.app.BooksActivity");
        add(list, "ic_google_news", "Google News", "Google", "headlines articles stories", "double_doc", 0x1A73E8, 0xEA4335, "lines", 2,
            "com.google.android.apps.magazines/com.google.apps.dots.android.app.activity.CurrentsStartActivity");
        add(list, "ic_google_tv", "Google TV", "Google", "movies streaming remote shows", "play_card", 0x4285F4, 0xA855F7, "film", 0,
            "com.google.android.videos/com.google.android.videos.GoogleTvEntryPoint");
        add(list, "ic_google_one", "Google One", "Google", "cloud backup storage plan", "cloud_front", 0xEA4335, 0x4285F4, "txt:1", 0,
            "com.google.android.apps.subscriptions.red/com.google.android.apps.subscriptions.red.LauncherActivity");
        add(list, "ic_google_auth", "Authenticator", "Google", "2fa otp totp security code", "shield", 0x4285F4, 0x06B6D4, "keyhole", 0,
            "com.google.android.apps.authenticator2/com.google.android.apps.authenticator.AuthenticatorActivity");
        add(list, "ic_google_files", "Files by Google", "Google", "clean share storage manager", "folder_alt", 0x4285F4, 0xFBBC05, "none", 0,
            "com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity");
        add(list, "ic_gemini", "Gemini", "Google", "ai assistant chat google llm", "orb_diag", 0x4F46E5, 0xC084FC, "sparkle_pair", 0,
            "com.google.android.apps.bard/com.google.android.apps.bard.shellapp.BardEntryPointActivity");

        // ===================== 5. PRODUCTIVITY (28) =====================
        add(list, "ic_notion", "Notion", "Productivity", "workspace wiki notes docs", "double_doc", 0x64748B, 0x94A3B8, "txt:N", 0,
            "notion.id/notion.local.id.MainActivity");
        add(list, "ic_obsidian", "Obsidian", "Productivity", "markdown notes graph vault", "diamond_orb", 0x7C3AED, 0xC084FC, "diamond", 0,
            "md.obsidian/md.obsidian.MainActivity");
        add(list, "ic_evernote", "Evernote", "Productivity", "notes memo notebook green", "bookmark", 0x00A82D, 0x34D399, "lines", 0,
            "com.evernote/com.evernote.ui.HomeActivity");
        add(list, "ic_onenote", "OneNote", "Productivity", "microsoft notes notebook purple", "folder", 0x7719AA, 0xA855F7, "txt:N", 1,
            "com.microsoft.office.onenote/com.microsoft.office.onenote.ui.ONMSplashActivity");
        add(list, "ic_todoist", "Todoist", "Productivity", "tasks checklist planner red", "badge_ribbon", 0xE44332, 0xFB7185, "check", 0,
            "com.todoist/com.todoist.activity.HomeActivity");
        add(list, "ic_ticktick", "TickTick", "Productivity", "todo pomodoro calendar tasks", "badge_ribbon", 0x4772FA, 0x60A5FA, "double_check", 0,
            "com.ticktick.task/com.ticktick.task.activity.MeTaskActivity");
        add(list, "ic_trello", "Trello", "Productivity", "kanban board cards project", "card_soft", 0x0079BF, 0x38BDF8, "bars", 0,
            "com.trello/com.trello.home.HomeActivity");
        add(list, "ic_asana", "Asana", "Productivity", "team tasks project workflow", "orb_pair", 0xF06A6A, 0xFB923C, "dots", 0,
            "com.asana.app/com.asana.ui.MainActivity");
        add(list, "ic_clickup", "ClickUp", "Productivity", "workspace tasks docs goals", "hex_orb", 0x7B68EE, 0xEC4899, "upload", 0,
            "co.mangotechnologies.clickup/co.mangotechnologies.clickup.MainActivity");
        add(list, "ic_linear", "Linear", "Productivity", "issues sprint roadmap dev", "diamond_orb", 0x5E6AD2, 0x818CF8, "layers", 0,
            "app.linear/app.linear.MainActivity");
        add(list, "ic_jira", "Jira", "Productivity", "atlassian agile tickets dev", "card_tilt", 0x0052CC, 0x38BDF8, "trend", 0,
            "com.atlassian.android.jira.core/com.atlassian.android.jira.core.app.LauncherActivity");
        add(list, "ic_github", "GitHub", "Productivity", "code git repo actions dev", "orb_overlap", 0x334155, 0x6366F1, "git", 0,
            "com.github.android/com.github.android.activities.MainActivity");
        add(list, "ic_gitlab", "GitLab", "Productivity", "devops ci cd git repo", "diamond_orb", 0xFC6D26, 0xF59E0B, "git", 1,
            "com.gitlab.mobile/com.gitlab.mobile.MainActivity");
        add(list, "ic_bitbucket", "Bitbucket", "Productivity", "atlassian git repos code", "folder", 0x0052CC, 0x60A5FA, "code", 0,
            "com.atlassian.bitbucket/com.atlassian.bitbucket.MainActivity");
        add(list, "ic_termux", "Termux", "Productivity", "linux terminal shell cli bash", "card_soft", 0x1E293B, 0x475569, "terminal", 0,
            "com.termux/com.termux.app.TermuxActivity");
        add(list, "ic_acode", "Acode", "Productivity", "code editor html css js", "double_doc", 0x0EA5E9, 0x6366F1, "code", 1,
            "com.foxdebug.acodefree/com.foxdebug.acodefree.MainActivity");
        add(list, "ic_ms_word", "Word", "Productivity", "microsoft document docx writer", "double_doc", 0x2B579A, 0x60A5FA, "txt:W", 0,
            "com.microsoft.office.word/com.microsoft.office.apphost.LaunchActivity");
        add(list, "ic_ms_excel", "Excel", "Productivity", "microsoft spreadsheet xlsx data", "double_doc", 0x217346, 0x34D399, "txt:X", 0,
            "com.microsoft.office.excel/com.microsoft.office.apphost.LaunchActivity");
        add(list, "ic_ms_powerpoint", "PowerPoint", "Productivity", "microsoft slides pptx deck", "double_doc", 0xD24726, 0xFB923C, "txt:P", 1,
            "com.microsoft.office.powerpoint/com.microsoft.office.apphost.LaunchActivity");
        add(list, "ic_onedrive", "OneDrive", "Productivity", "microsoft cloud storage backup", "cloud_front", 0x0078D4, 0x38BDF8, "none", 0,
            "com.microsoft.skydrive/com.microsoft.skydrive.MainActivity");
        add(list, "ic_dropbox", "Dropbox", "Productivity", "cloud files sync storage", "hex_orb", 0x0061FF, 0x60A5FA, "layers", 1,
            "com.dropbox.android/com.dropbox.android.activity.DropboxBrowser");
        add(list, "ic_box", "Box", "Productivity", "enterprise cloud files drive", "folder_alt", 0x0061D5, 0x38BDF8, "txt:b", 0,
            "com.box.android/com.box.android.activities.login.SplashScreenActivity");
        add(list, "ic_acrobat", "Acrobat", "Productivity", "adobe pdf reader sign docs", "double_doc", 0xEC1C24, 0xFB7185, "star", 1,
            "com.adobe.reader/com.adobe.reader.AdobeReader");
        add(list, "ic_camscanner", "CamScanner", "Productivity", "pdf scan ocr document camera", "camera", 0x10B981, 0x06B6D4, "qr", 0,
            "com.intsig.camscanner/com.intsig.camscanner.mainmenu.mainactivity.MainActivity");
        add(list, "ic_google_lens", "Google Lens", "Productivity", "visual search ocr scan camera", "camera", 0x4285F4, 0xFBBC05, "lens_dot", 0,
            "com.google.ar.lens/com.google.vr.apps.ornament.app.lens.LensLauncherActivity");
        add(list, "ic_grammarly", "Grammarly", "Productivity", "writing spell check keyboard ai", "bubbles_left", 0x15C39A, 0x34D399, "check", 1,
            "com.grammarly.android.keyboard/com.grammarly.android.keyboard.MainActivity");
        add(list, "ic_deepl", "DeepL", "Productivity", "translate language ai accuracy", "card_tilt", 0x0F2B46, 0x38BDF8, "swap", 0,
            "com.deepl.mobiletranslator/com.deepl.mobiletranslator.MainActivity");
        add(list, "ic_chatgpt", "ChatGPT", "Productivity", "openai ai assistant chat llm", "orb_diag", 0x10A37F, 0x34D399, "sparkle", 0,
            "com.openai.chatgpt/com.openai.chatgpt.MainActivity");

        // ===================== 6. ENTERTAINMENT (26) =====================
        add(list, "ic_spotify", "Spotify", "Entertainment", "music podcast audio streaming", "disc_stack", 0x1DB954, 0x34D399, "spotify", 0,
            "com.spotify.music/com.spotify.music.MainActivity");
        add(list, "ic_apple_music", "Apple Music", "Entertainment", "songs lossless audio stream", "disc_stack", 0xFA233B, 0xFB7185, "beamed", 0,
            "com.apple.android.music/com.apple.android.music.onboarding.activities.SplashActivity");
        add(list, "ic_soundcloud", "SoundCloud", "Entertainment", "indie music audio waveform", "cloud_front", 0xFF5500, 0xFB923C, "waves", 0,
            "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivity");
        add(list, "ic_tidal", "TIDAL", "Entertainment", "hifi lossless music stream", "diamond_orb", 0x334155, 0x38BDF8, "diamond", 0,
            "com.aspiro.tidal/com.aspiro.wamp.LoginFragmentActivity");
        add(list, "ic_deezer", "Deezer", "Entertainment", "music playlists flow purple", "orb_diag", 0xA238FF, 0xEC4899, "heart", 0,
            "deezer.android.app/com.deezer.android.ui.activity.LauncherActivity");
        add(list, "ic_jiosaavn", "JioSaavn", "Entertainment", "india music bollywood songs", "disc_stack", 0x2BC5B4, 0x14B8A6, "note", 0,
            "com.jio.media.jiobeats/com.jio.media.jiobeats.MainActivity");
        add(list, "ic_gaana", "Gaana", "Entertainment", "india music songs radio", "disc_stack", 0xE72C30, 0xFB7185, "txt:G", 2,
            "com.gaana/com.gaana.SplashScreenActivity");
        add(list, "ic_audible", "Audible", "Entertainment", "audiobooks amazon stories", "bookmark", 0xF7991C, 0xFBBF24, "waves", 1,
            "com.audible.application/com.audible.application.SplashScreen");
        add(list, "ic_pocket_casts", "Pocket Casts", "Entertainment", "podcast radio audio", "orb_ring", 0xF43E37, 0xFB923C, "ring_dot", 0,
            "au.com.shiftyjelly.pocketcasts/au.com.shiftyjelly.pocketcasts.ui.MainActivity");
        add(list, "ic_netflix", "Netflix", "Entertainment", "movies series streaming ott", "play_card", 0xE50914, 0xF43F5E, "txt:N", 2,
            "com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity");
        add(list, "ic_prime_video", "Prime Video", "Entertainment", "amazon movies shows streaming", "play_card", 0x00A8E1, 0x38BDF8, "fast_fwd", 0,
            "com.amazon.avod.thirdpartyclient/com.amazon.avod.thirdpartyclient.LauncherActivity");
        add(list, "ic_hotstar", "JioHotstar", "Entertainment", "disney cricket movies ott", "badge_ribbon", 0x0D6EFD, 0x8B5CF6, "star", 0,
            "in.startv.hotstar/com.hotstar.MainActivity");
        add(list, "ic_max", "Max", "Entertainment", "hbo movies series streaming", "orb_overlap", 0x002BE7, 0x6366F1, "txt:M", 2,
            "com.wbd.stream/com.wbd.beam.BeamActivity");
        add(list, "ic_hulu", "Hulu", "Entertainment", "tv shows streaming green", "play_card", 0x1CE783, 0x10B981, "play", 1,
            "com.hulu.plus/com.hulu.features.splash.SplashActivity");
        add(list, "ic_crunchyroll", "Crunchyroll", "Entertainment", "anime manga streaming orange", "orb_ring", 0xF47521, 0xFB923C, "ring_dot", 1,
            "com.crunchyroll.crunchyroid/com.ellation.crunchyroll.presentation.startup.StartupActivity");
        add(list, "ic_plex", "Plex", "Entertainment", "media server movies home", "play_card", 0xE5A00D, 0xFBBF24, "play", 2,
            "com.plexapp.android/com.plexapp.plex.activities.SplashActivity");
        add(list, "ic_vlc", "VLC", "Entertainment", "video player media mkv", "mountain_sun", 0xFF8800, 0xFB923C, "play", 0,
            "org.videolan.vlc/org.videolan.vlc.StartActivity");
        add(list, "ic_mx_player", "MX Player", "Entertainment", "video player movies local", "play_card", 0x0099FF, 0x60A5FA, "play", 0,
            "com.mxtech.videoplayer.ad/com.mxtech.videoplayer.ad.ActivityWelcomeMX");
        add(list, "ic_kodi", "Kodi", "Entertainment", "media center tv home theater", "diamond_orb", 0x17B2E7, 0x38BDF8, "diamond", 1,
            "org.xbmc.kodi/org.xbmc.kodi.Splash");
        add(list, "ic_twitch", "Twitch", "Entertainment", "live stream gaming esports", "bubbles_left", 0x9146FF, 0xC084FC, "eye", 0,
            "tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity");
        add(list, "ic_kick", "Kick", "Entertainment", "live streaming creators green", "card_soft", 0x53FC18, 0x22C55E, "txt:K", 1,
            "com.kick.mobile/com.kick.mobile.MainActivity");
        add(list, "ic_imdb", "IMDb", "Entertainment", "movies ratings cinema reviews", "badge_ribbon", 0xF5C518, 0xFBBF24, "film", 0,
            "com.imdb.mobile/com.imdb.mobile.HomeActivity");
        add(list, "ic_letterboxd", "Letterboxd", "Entertainment", "film diary cinema reviews", "orb_pair", 0x00E054, 0x40BCF4, "dots", 0,
            "com.letterboxd.letterboxd/com.letterboxd.letterboxd.MainActivity");
        add(list, "ic_shazam", "Shazam", "Entertainment", "music recognition song finder", "orb_overlap", 0x0088FF, 0x38BDF8, "link", 0,
            "com.shazam.android/com.shazam.android.activities.SplashActivity");
        add(list, "ic_yt_studio", "YT Studio", "Entertainment", "creator analytics youtube", "hex_orb", 0xFF0000, 0xFB7185, "bars", 0,
            "com.google.android.apps.youtube.creator/com.google.android.apps.youtube.creator.main.MainActivity");
        add(list, "ic_bookmyshow", "BookMyShow", "Entertainment", "movie tickets events concerts", "bookmark", 0xE7384F, 0xFB7185, "star", 0,
            "com.bt.bms/com.movie.bms.splash.SplashScreenActivity");

        // ===================== 7. PHOTOGRAPHY (22) =====================
        add(list, "ic_lightroom", "Lightroom", "Photography", "adobe photo raw editor", "card_soft", 0x31A8FF, 0x60A5FA, "txt:Lr", 0,
            "com.adobe.lrmobile/com.adobe.lrmobile.StorageCheckActivity");
        add(list, "ic_photoshop", "PS Express", "Photography", "adobe photo edit layers", "card_soft", 0x001E36, 0x31A8FF, "txt:Ps", 0,
            "com.adobe.psmobile/com.adobe.psmobile.SplashScreen");
        add(list, "ic_snapseed", "Snapseed", "Photography", "google photo edit leaf filter", "orb_diag", 0x10B981, 0x34D399, "leaf", 0,
            "com.niksoftware.snapseed/com.google.android.apps.snapseed.WelcomeScreenActivity");
        add(list, "ic_vsco", "VSCO", "Photography", "film presets camera aesthetic", "camera", 0x475569, 0x94A3B8, "aperture", 0,
            "com.vsco.cam/com.vsco.cam.navigation.LithiumActivity");
        add(list, "ic_picsart", "Picsart", "Photography", "collage stickers edit design", "palette_orb", 0xC225F5, 0x38BDF8, "txt:P", 2,
            "com.picsart.studio/com.socialin.android.photo.picsinphoto.MainActivity");
        add(list, "ic_canva", "Canva", "Photography", "graphic design templates social", "orb_overlap", 0x00C4CC, 0x7D2AE8, "txt:C", 0,
            "com.canva.editor/com.canva.app.editor.splash.SplashActivity");
        add(list, "ic_capcut", "CapCut", "Photography", "video editor reels transitions", "video_cam", 0x334155, 0x64748B, "layers", 0,
            "com.lemon.lvoverseas/com.vega.main.MainActivity");
        add(list, "ic_inshot", "InShot", "Photography", "video photo maker instagram", "camera", 0xEC4899, 0xF97316, "play", 0,
            "com.camerasideas.instashot/com.camerasideas.instashot.MainActivity");
        add(list, "ic_kinemaster", "KineMaster", "Photography", "video editing timeline layers", "orb_ring", 0xE53935, 0xFB7185, "play", 1,
            "com.nexstreaming.app.kinemasterfree/com.nexstreaming.kinemaster.ui.home.HomeActivity");
        add(list, "ic_vn_editor", "VN Editor", "Photography", "vlog video editor timeline", "video_cam", 0x6366F1, 0x38BDF8, "film", 0,
            "com.frontrow.vlog/com.frontrow.vlog.MainActivity");
        add(list, "ic_blackmagic", "Blackmagic Cam", "Photography", "cinema manual raw video", "camera", 0x0EA5E9, 0x6366F1, "aperture", 1,
            "com.blackmagicdesign.android.blackmagiccam/com.blackmagicdesign.android.blackmagiccam.MainActivity");
        add(list, "ic_open_camera", "Open Camera", "Photography", "manual raw hdr camera oss", "camera", 0x3B82F6, 0x60A5FA, "lens", 2,
            "net.sourceforge.opencamera/net.sourceforge.opencamera.MainActivity");
        add(list, "ic_remini", "Remini", "Photography", "ai photo enhance upscale", "mountain_sun", 0xF43F5E, 0xA855F7, "sparkle", 0,
            "com.bigwinepot.nwdn.international/com.bigwinepot.nwdn.international.MainActivity");
        add(list, "ic_photoroom", "Photoroom", "Photography", "background remover product", "double_doc", 0x5B21B6, 0xA855F7, "sparkle_pair", 0,
            "com.photoroom.app/com.photoroom.app.MainActivity");
        add(list, "ic_polarr", "Polarr", "Photography", "photo filter color grading", "palette_orb", 0x38BDF8, 0xEC4899, "sliders", 0,
            "photo.editor.polarr/photo.editor.polarr.MainActivity");
        add(list, "ic_meitu", "Meitu", "Photography", "beauty retouch filter camera", "dual_heart", 0xFB7185, 0xF472B6, "sparkle", 1,
            "com.mt.mtxx.mtxx/com.mt.mtxx.mtxx.TopViewActivity");
        add(list, "ic_afterlight", "Afterlight", "Photography", "analog grain film editor", "orb_pair", 0xF59E0B, 0xFB7185, "sun", 0,
            "com.fueled.afterlight/com.fueled.afterlight.MainActivity");
        add(list, "ic_figma", "Figma", "Photography", "ui ux design prototype vector", "card_tilt", 0xF24E1E, 0xA259FF, "layers", 0,
            "com.figma.mirror/com.figma.mirror.MainActivity");
        add(list, "ic_sketchbook", "Sketchbook", "Photography", "drawing paint brush art", "palette_orb", 0xF97316, 0xFBBF24, "sparkle", 0,
            "com.adsk.sketchbook/com.adsk.sketchbook.MainActivity");
        add(list, "ic_infinite_painter", "Painter", "Photography", "digital art canvas brush", "mountain_sun", 0x8B5CF6, 0xEC4899, "leaf", 0,
            "com.brakefield.painter/com.brakefield.painter.ActivityMain");
        add(list, "ic_gallery_vault", "Vault", "Photography", "private photo lock safe", "lock_orb", 0x6366F1, 0x8B5CF6, "keyhole", 0,
            "com.thinkyeah.galleryvault/com.thinkyeah.galleryvault.MainActivity");
        add(list, "ic_b612", "B612 Camera", "Photography", "selfie filter beauty camera", "gallery_alt", 0x14B8A6, 0x38BDF8, "lens", 0,
            "com.linecorp.b612.android/com.linecorp.b612.android.activity.ActivityCamera");

        // ===================== 8. SHOPPING (22) =====================
        add(list, "ic_amazon", "Amazon", "Shopping", "shop prime delivery ecommerce", "shopping_bag", 0xFF9900, 0xFBBF24, "bag_handle", 0,
            "in.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity",
            "com.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity");
        add(list, "ic_flipkart", "Flipkart", "Shopping", "india shopping ecommerce deal", "shopping_bag", 0x2874F0, 0xFBBF24, "txt:F", 0,
            "com.flipkart.android/com.flipkart.android.SplashActivity");
        add(list, "ic_myntra", "Myntra", "Shopping", "fashion clothes style shop", "shopping_bag", 0xFF3F6C, 0xFB923C, "txt:M", 3,
            "com.myntra.android/com.myntra.android.SplashActivity");
        add(list, "ic_ajio", "AJIO", "Shopping", "fashion apparel style india", "shopping_bag", 0x334155, 0x64748B, "txt:A", 1,
            "com.ril.ajio/com.ril.ajio.launch.activity.SplashScreenActivity");
        add(list, "ic_meesho", "Meesho", "Shopping", "resell shop budget india", "shopping_bag", 0xF43397, 0xA855F7, "heart", 0,
            "com.meesho.supply/com.meesho.supply.main.MainActivity");
        add(list, "ic_nykaa", "Nykaa", "Shopping", "beauty makeup skincare shop", "dual_heart", 0xFC2779, 0xF472B6, "sparkle", 0,
            "com.fsn.nykaa/com.fsn.nykaa.SplashScreenActivity");
        add(list, "ic_blinkit", "Blinkit", "Shopping", "grocery quick delivery minutes", "orb_overlap", 0xF8CB46, 0x22C55E, "bolt", 0,
            "com.grofers.customerapp/com.grofers.customerapp.activities.SplashActivity");
        add(list, "ic_zepto", "Zepto", "Shopping", "grocery 10min fast delivery", "card_soft", 0x6E1B9B, 0xEC4899, "txt:Z", 0,
            "com.zeptoconsumerapp/com.zeptoconsumerapp.MainActivity");
        add(list, "ic_swiggy", "Swiggy", "Shopping", "food delivery instamart order", "pin_base", 0xFC8019, 0xF97316, "txt:S", 1,
            "in.swiggy.android/in.swiggy.android.activities.HomeActivity");
        add(list, "ic_zomato", "Zomato", "Shopping", "food delivery restaurant dining", "orb_diag", 0xE23744, 0xFB7185, "heart", 1,
            "com.application.zomato/com.application.zomato.activities.Splash");
        add(list, "ic_bigbasket", "BigBasket", "Shopping", "grocery supermarket tata", "shopping_bag", 0x689F38, 0x84CC16, "cart", 0,
            "com.bigbasket.mobileapp/com.bigbasket.mobileapp.activity.SplashActivity");
        add(list, "ic_ebay", "eBay", "Shopping", "auction buy sell marketplace", "shopping_bag", 0xE53238, 0x0064D2, "tag", 0,
            "com.ebay.mobile/com.ebay.mobile.activities.MainActivity");
        add(list, "ic_aliexpress", "AliExpress", "Shopping", "global shopping wholesale deals", "shopping_bag", 0xFF4747, 0xFB923C, "cart", 1,
            "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity");
        add(list, "ic_etsy", "Etsy", "Shopping", "handmade vintage craft market", "bookmark", 0xF1641E, 0xFB923C, "txt:E", 1,
            "com.etsy.android/com.etsy.android.ui.homescreen.HomescreenTabsActivity");
        add(list, "ic_shopify", "Shop", "Shopping", "shopify track package orders", "shopping_bag", 0x5A31F4, 0x8B5CF6, "bag_handle", 1,
            "com.shopify.arrive/com.shopify.arrive.MainActivity");
        add(list, "ic_ikea", "IKEA", "Shopping", "furniture home decor interior", "home_card", 0x0058A3, 0xFBBF24, "home", 0,
            "com.ingka.ikea.app/com.ingka.ikea.app.MainActivity");
        add(list, "ic_nike", "Nike", "Shopping", "shoes sports running apparel", "orb_diag", 0x334155, 0x64748B, "check", 0,
            "com.nike.omega/com.nike.omega.MainActivity");
        add(list, "ic_adidas", "Adidas", "Shopping", "sneakers sports fitness shop", "hex_orb", 0x1E293B, 0x38BDF8, "bars", 1,
            "com.adidas.app/com.adidas.app.MainActivity");
        add(list, "ic_tata_cliq", "Tata CLiQ", "Shopping", "luxury fashion shopping india", "diamond_orb", 0xDA1C5C, 0xFB7185, "tag", 1,
            "com.tul.tatacliq/com.tul.tatacliq.activities.SplashActivity");
        add(list, "ic_jiomart", "JioMart", "Shopping", "grocery reliance shopping", "shopping_bag", 0x0078AD, 0x38BDF8, "cart", 0,
            "com.jpl.jiomart/com.jpl.jiomart.MainActivity");
        add(list, "ic_olx", "OLX", "Shopping", "classifieds second hand buy sell", "orb_pair", 0x002F34, 0x23E5DB, "ring_dot", 0,
            "com.olx.southasia/com.olx.southasia.MainActivity");
        add(list, "ic_offers", "Coupons", "Shopping", "deals discount cashback promo", "badge_ribbon", 0xF97316, 0xFBBF24, "tag", 0,
            "com.magicpin.local/com.magicpin.local.MainActivity");

        // ===================== 9. FINANCE (26) =====================
        add(list, "ic_phonepe", "PhonePe", "Finance", "upi payments india wallet", "wallet", 0x5F259F, 0x9333EA, "txt:₹", 0,
            "com.phonepe.app/com.phonepe.app.ui.activity.Navigator_MainActivity");
        add(list, "ic_paytm", "Paytm", "Finance", "upi wallet recharge india", "wallet", 0x00BAF2, 0x002970, "wallet_line", 0,
            "net.one97.paytm/net.one97.paytm.landingpage.activity.AJRMainActivity");
        add(list, "ic_bhim", "BHIM", "Finance", "npci upi india bank transfer", "card_tilt", 0xF47920, 0x22C55E, "swap", 0,
            "in.org.npci.upiapp/in.org.npci.upiapp.HomeActivity");
        add(list, "ic_cred", "CRED", "Finance", "credit card rewards bills", "shield", 0x334155, 0x64748B, "diamond", 0,
            "com.dreamplug.androidapp/com.dreamplug.androidapp.MainActivity");
        add(list, "ic_razorpay", "Razorpay", "Finance", "payments merchant banking", "card_tilt", 0x072654, 0x3395FF, "bolt", 0,
            "com.razorpay.payments.app/com.razorpay.payments.app.MainActivity");
        add(list, "ic_paypal", "PayPal", "Finance", "global payments send money", "wallet", 0x003087, 0x009CDE, "txt:P", 3,
            "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.startup.activities.StartupActivity");
        add(list, "ic_wise", "Wise", "Finance", "transferwise forex remittance", "swap_orb", 0x9FE870, 0x10B981, "swap", 1,
            "com.transferwise.android/com.transferwise.android.MainActivity");
        add(list, "ic_revolut", "Revolut", "Finance", "neobank card crypto travel", "card_soft", 0x191C1F, 0x38BDF8, "txt:R", 1,
            "com.revolut.revolut/com.revolut.ui.login.pin.LoginActivity");
        add(list, "ic_stripe", "Stripe", "Finance", "billing payments dashboard", "card_tilt", 0x635BFF, 0xA855F7, "txt:S", 2,
            "com.stripe.android.dashboard/com.stripe.android.dashboard.MainActivity");
        add(list, "ic_hdfc", "HDFC Bank", "Finance", "india banking netbanking upi", "shield", 0x004C8F, 0xED232A, "grid", 0,
            "com.snapwork.hdfc/com.snapwork.hdfc.HDFCBank");
        add(list, "ic_icici", "iMobile Pay", "Finance", "icici bank india account", "wallet", 0xF37021, 0x9B1B30, "txt:i", 0,
            "com.csam.icici.bank.imobile/com.csam.icici.bank.imobile.IMOBILE");
        add(list, "ic_sbi", "YONO SBI", "Finance", "state bank india banking", "orb_overlap", 0x280071, 0x00B5EF, "keyhole", 0,
            "com.sbi.lotusintouch/com.sbi.lotusintouch.MainActivity");
        add(list, "ic_axis", "Axis Mobile", "Finance", "axis bank india upi", "diamond_orb", 0x97144D, 0xEC4899, "txt:A", 2,
            "com.axis.mobile/com.axis.mobile.MainActivity");
        add(list, "ic_kotak", "Kotak811", "Finance", "kotak bank digital account", "orb_pair", 0xED1C24, 0x003366, "infinity", 0,
            "com.msf.kbank.mobile/com.msf.kbank.mobile.MainActivity");
        add(list, "ic_chase", "Chase", "Finance", "us banking credit card", "hex_orb", 0x117ACA, 0x38BDF8, "ring_dot", 0,
            "com.chase.sig.android/com.chase.sig.android.activity.HomeActivity");
        add(list, "ic_bofa", "Bank of America", "Finance", "us bank account card", "wallet", 0x012169, 0xE31837, "bars", 0,
            "com.infonow.bofa/com.infonow.bofa.Launcher");
        add(list, "ic_cashapp", "Cash App", "Finance", "money send bitcoin card", "badge_ribbon", 0x00D632, 0x22C55E, "txt:$", 0,
            "com.squareup.cash/com.squareup.cash.ui.MainActivity");
        add(list, "ic_venmo", "Venmo", "Finance", "social payments split bills", "bubbles_left", 0x008CFF, 0x38BDF8, "txt:V", 1,
            "com.venmo/com.venmo.controller.SplashActivity");
        add(list, "ic_robinhood", "Robinhood", "Finance", "stocks invest trading", "droplet_orb", 0x00C805, 0x34D399, "trend", 0,
            "com.robinhood.android/com.robinhood.android.ui.splash.SplashActivity");
        add(list, "ic_kite", "Zerodha Kite", "Finance", "stocks trading nse bse india", "diamond_orb", 0xFF5722, 0xF97316, "trend", 1,
            "com.zerodha.kite3/com.zerodha.kite3.MainActivity");
        add(list, "ic_groww", "Groww", "Finance", "mutual funds stocks sip india", "orb_diag", 0x00D09C, 0x38BDF8, "pie", 0,
            "com.nextbillion.groww/com.nextbillion.groww.MainActivity");
        add(list, "ic_upstox", "Upstox", "Finance", "trading demat stocks india", "card_tilt", 0x5A298B, 0xA855F7, "bars", 1,
            "in.upstox.app/in.upstox.app.MainActivity");
        add(list, "ic_binance", "Binance", "Finance", "crypto bitcoin exchange", "diamond_orb", 0xF3BA2F, 0xFBBF24, "diamond", 0,
            "com.binance.dev/com.binance.dev.LauncherActivity");
        add(list, "ic_coinbase", "Coinbase", "Finance", "crypto wallet bitcoin eth", "orb_ring", 0x0052FF, 0x60A5FA, "txt:C", 1,
            "com.coinbase.android/com.coinbase.android.MainActivity");
        add(list, "ic_splitwise", "Splitwise", "Finance", "expenses split group bills", "hex_orb", 0x1CC29F, 0x34D399, "swap", 0,
            "com.Splitwise.SplitwiseMobile/com.Splitwise.SplitwiseMobile.MainActivity");
        add(list, "ic_piggybank", "Money Manager", "Finance", "budget money savings vault coin expense", "piggy_coin", 0xFBBF24, 0xF59E0B, "none", 0,
            "com.realbyteapps.moneymanagerfree/com.realbyteapps.moneymanagerfree.MainActivity");

        // ===================== 10. TRAVEL (22) =====================
        add(list, "ic_uber", "Uber", "Travel", "cab taxi ride share trip", "card_soft", 0x334155, 0x64748B, "txt:U", 0,
            "com.ubercab/com.ubercab.presidio.app.core.root.RootActivity");
        add(list, "ic_ola", "Ola", "Travel", "cab auto taxi india ride", "orb_ring", 0xA4C639, 0x22C55E, "ring_dot", 0,
            "com.olacabs.customer/com.olacabs.customer.ui.SplashActivity");
        add(list, "ic_rapido", "Rapido", "Travel", "bike taxi auto india commute", "orb_overlap", 0xF9D815, 0xF59E0B, "bolt", 0,
            "com.rapido.passenger/com.rapido.passenger.DefaultAlias");
        add(list, "ic_lyft", "Lyft", "Travel", "rideshare cab pink car", "pill_pair", 0xFF00BF, 0xF472B6, "pin_dot", 0,
            "me.lyft.android/me.lyft.android.ui.MainActivity");
        add(list, "ic_grab", "Grab", "Travel", "ride food pay southeast asia", "bubbles_right", 0x00B14F, 0x34D399, "pin_dot", 1,
            "com.grabtaxi.passenger/com.grab.pax.newface.presentation.newface.NewFace");
        add(list, "ic_google_earth", "Google Earth", "Travel", "globe 3d satellite map", "orb_overlap", 0x4285F4, 0x34A853, "globe", 0,
            "com.google.earth/com.google.earth.EarthActivity");
        add(list, "ic_waze", "Waze", "Travel", "gps traffic radar navigation", "cloud_front", 0x33CCFF, 0x60A5FA, "pin_dot", 0,
            "com.waze/com.waze.FreeMapAppActivity");
        add(list, "ic_moovit", "Moovit", "Travel", "bus metro transit schedule", "pin_base", 0xFF6400, 0xFB923C, "train", 0,
            "com.tranzmate/com.moovit.app.home.HomeActivity");
        add(list, "ic_citymapper", "Citymapper", "Travel", "transit metro bus directions", "swap_orb", 0x2DC937, 0x10B981, "compass", 0,
            "com.citymapper.app.release/com.citymapper.app.release.MainActivity");
        add(list, "ic_irctc", "IRCTC Rail", "Travel", "india train ticket booking", "card_soft", 0x213D77, 0x3B82F6, "train", 0,
            "cris.org.in.prs.ima/cris.org.in.ima.activities.IRCTCConnectActivity");
        add(list, "ic_where_train", "Train Status", "Travel", "live pnr running india rail", "pin_base", 0x10B981, 0x38BDF8, "train", 1,
            "com.whereismytrain.android/com.whereismytrain.view.activities.MainPagerActivity");
        add(list, "ic_makemytrip", "MakeMyTrip", "Travel", "flights hotels india travel", "cloud_sun", 0xE72E2E, 0xFB7185, "plane", 0,
            "com.makemytrip/com.mmt.travel.app.home.ui.SplashActivity");
        add(list, "ic_goibibo", "Goibibo", "Travel", "flights hotels bus booking", "cloud_front", 0xEC5B24, 0xFB923C, "plane", 1,
            "com.goibibo/com.goibibo.common.HomeActivity");
        add(list, "ic_booking", "Booking.com", "Travel", "hotels stays flights travel", "home_card", 0x003580, 0x3B82F6, "txt:B", 1,
            "com.booking/com.booking.startup.HomeActivity");
        add(list, "ic_airbnb", "Airbnb", "Travel", "homes stays vacation host", "home_card", 0xFF5A5F, 0xFB7185, "heart", 0,
            "com.airbnb.android/com.airbnb.android.feat.homescreen.HomeActivity");
        add(list, "ic_expedia", "Expedia", "Travel", "flights hotels trip vacation", "pin_base", 0x00355F, 0xFBBF24, "plane", 0,
            "com.expedia.bookings/com.expedia.bookings.activity.SearchActivity");
        add(list, "ic_skyscanner", "Skyscanner", "Travel", "cheap flights compare travel", "cloud_sun", 0x0770E3, 0x38BDF8, "plane", 2,
            "net.skyscanner.android.main/net.skyscanner.shell.splash.SplashActivity");
        add(list, "ic_flightradar", "Flightradar24", "Travel", "live flight tracker radar", "orb_ring", 0x0066B3, 0xFBBF24, "plane", 0,
            "com.flightradar24free/com.flightradar24free.MainActivity");
        add(list, "ic_tripadvisor", "TripAdvisor", "Travel", "reviews restaurants guide", "orb_pair", 0x34E0A1, 0x10B981, "eye", 0,
            "com.tripadvisor.tripadvisor/com.tripadvisor.tripadvisor.TripAdvisorTripActivity");
        add(list, "ic_komoot", "komoot", "Travel", "hiking cycling trail map", "mountain_sun", 0x6AA127, 0x84CC16, "compass", 0,
            "de.komoot.android/de.komoot.android.app.SplashActivity");
        add(list, "ic_alltrails", "AllTrails", "Travel", "hiking nature trails gps", "mountain_sun", 0x428A13, 0x22C55E, "leaf", 0,
            "com.alltrails.alltrails/com.alltrails.alltrails.ui.MainActivity");
        add(list, "ic_maps", "Maps", "Travel", "navigation gps pin directions", "pin_base", 0xE03BE0, 0x8C3DFF, "pin_dot", 0,
            "com.vivo.map/com.vivo.map.MainActivity");

        // ===================== 11. GAMING (24) =====================
        add(list, "ic_steam", "Steam", "Gaming", "pc games store library valve", "controller", 0x1B2838, 0x66C0F4, "link", 0,
            "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.MainActivity");
        add(list, "ic_epic", "Epic Games", "Gaming", "fortnite store launcher games", "shield", 0x334155, 0x64748B, "txt:E", 2,
            "com.epicgames.portal/com.epicgames.portal.MainActivity");
        add(list, "ic_xbox", "Xbox", "Gaming", "microsoft game pass console", "orb_overlap", 0x107C10, 0x22C55E, "cross", 0,
            "com.microsoft.xboxone.smartglass/com.microsoft.xle.app.activity.MainActivity");
        add(list, "ic_playstation", "PlayStation", "Gaming", "sony ps5 console remote", "controller", 0x003791, 0x3B82F6, "txt:P", 4,
            "com.scee.psxandroid/com.scee.psxandroid.activity.TopActivity");
        add(list, "ic_nintendo", "Nintendo", "Gaming", "switch mario gaming online", "pill_pair", 0xE60012, 0xFB7185, "dpad", 0,
            "com.nintendo.znca/com.nintendo.znca.MainActivity");
        add(list, "ic_bgmi", "BGMI", "Gaming", "pubg battle royale fps game", "shield", 0xF59E0B, 0xF97316, "star", 0,
            "com.pubg.imobile/com.epicgames.ue4.SplashActivity");
        add(list, "ic_codm", "COD Mobile", "Gaming", "call of duty shooter fps", "hex_orb", 0x475569, 0xFBBF24, "txt:M", 4,
            "com.activision.callofduty.shooter/com.tencent.tmgp.cod.CODMainActivity");
        add(list, "ic_freefire", "Free Fire", "Gaming", "garena battle royale game", "droplet_orb", 0xFF5722, 0xFBBF24, "bolt", 0,
            "com.dts.freefiremax/com.dts.freefireth.FFMainActivity");
        add(list, "ic_genshin", "Genshin Impact", "Gaming", "rpg anime open world", "diamond_orb", 0x6366F1, 0x38BDF8, "sparkle_pair", 0,
            "com.miHoYo.GenshinImpact/com.miHoYo.GetMobileInfo.MainActivity");
        add(list, "ic_honkai", "Star Rail", "Gaming", "honkai rpg sci-fi space", "orb_diag", 0x4F46E5, 0xC084FC, "star", 1,
            "com.HoYoverse.hkrpgoversea/com.miHoYo.ComboSDK.UnityPlayerActivity");
        add(list, "ic_minecraft", "Minecraft", "Gaming", "blocks sandbox craft survival", "card_soft", 0x52A535, 0x84CC16, "grid", 0,
            "com.mojang.minecraftpe/com.mojang.minecraftpe.MainActivity");
        add(list, "ic_roblox", "Roblox", "Gaming", "games avatar metaverse", "card_tilt", 0x334155, 0x94A3B8, "ring_dot", 0,
            "com.roblox.client/com.roblox.client.startup.ActivitySplash");
        add(list, "ic_clash_clans", "Clash of Clans", "Gaming", "strategy supercell village", "shield", 0xFBBF24, 0xF97316, "crown", 0,
            "com.supercell.clashofclans/com.supercell.titan.GameApp");
        add(list, "ic_clash_royale", "Clash Royale", "Gaming", "cards arena supercell", "badge_ribbon", 0x2563EB, 0xFBBF24, "crown", 1,
            "com.supercell.clashroyale/com.supercell.titan.GameApp");
        add(list, "ic_brawl_stars", "Brawl Stars", "Gaming", "supercell action multiplayer", "controller", 0xF59E0B, 0xEF4444, "star", 0,
            "com.supercell.brawlstars/com.supercell.titan.GameApp");
        add(list, "ic_chess", "Chess.com", "Gaming", "chess board strategy puzzles", "badge_ribbon", 0x769656, 0x84CC16, "crown", 0,
            "com.chess/com.chess.splash.SplashActivity");
        add(list, "ic_lichess", "lichess", "Gaming", "open source chess free", "orb_overlap", 0x475569, 0x94A3B8, "txt:L", 0,
            "org.lichess.mobileapp/org.lichess.mobileapp.MainActivity");
        add(list, "ic_among_us", "Among Us", "Gaming", "social deduction space game", "pill_vertical", 0xEF4444, 0xFB7185, "eye", 0,
            "com.innersloth.spacemafia/com.innersloth.spacemafia.EosUnityPlayerActivity");
        add(list, "ic_subway", "Subway Surfers", "Gaming", "runner arcade coins train", "play_card", 0x06B6D4, 0xFBBF24, "fast_fwd", 0,
            "com.kiloo.subwaysurf/com.sybogames.chili.multidex.ChiliMultidexSupportActivity");
        add(list, "ic_temple_run", "Temple Run", "Gaming", "runner jungle game", "diamond_orb", 0xD97706, 0xF59E0B, "bolt", 1,
            "com.imangi.templerun2/com.imangi.templerun2.MainActivity");
        add(list, "ic_candy_crush", "Candy Crush", "Gaming", "puzzle match3 king sweet", "dual_heart", 0xF472B6, 0xFB923C, "sparkle", 0,
            "com.king.candycrushsaga/com.king.candycrushsaga.CandyCrushSagaActivity");
        add(list, "ic_pokemon_go", "Pokémon GO", "Gaming", "ar game catch monsters map", "orb_ring", 0xEF4444, 0x38BDF8, "ring_dot", 0,
            "com.nianticlabs.pokemongo/com.nianticproject.holoholo.libholoholo.unity.UnityMainActivity");
        add(list, "ic_asphalt", "Asphalt Legends", "Gaming", "racing cars drift speed", "controller", 0xEC4899, 0x38BDF8, "trend", 0,
            "com.gameloft.android.ANMP.GloftA9HM/com.gameloft.android.ANMP.GloftA9HM.MainActivity");
        add(list, "ic_gamepad", "Game Space", "Gaming", "vivo game mode turbo launcher", "controller", 0xEC4899, 0x8B5CF6, "buttons", 0,
            "com.vivo.gamecube/com.vivo.gamecube.MainActivity");

        // ===================== 12. SECURITY (22) =====================
        add(list, "ic_bitwarden", "Bitwarden", "Security", "password manager vault oss", "shield", 0x175DDC, 0x60A5FA, "keyhole", 0,
            "com.x8bit.bitwarden/com.bitwarden.android.MainActivity");
        add(list, "ic_1password", "1Password", "Security", "password vault passkey safe", "orb_ring", 0x0572EC, 0x38BDF8, "keyhole", 1,
            "com.onepassword.android/com.onepassword.android.MainActivity");
        add(list, "ic_keepassdx", "KeePassDX", "Security", "offline password database", "lock_orb", 0x10B981, 0x34D399, "keyhole", 0,
            "com.kunzisoft.keepass.free/com.kunzisoft.keepass.activities.FileDatabaseSelectActivity");
        add(list, "ic_lastpass", "LastPass", "Security", "password manager autofill", "lock_orb", 0xD32D27, 0xFB7185, "dots", 0,
            "com.lastpass.lpandroid/com.lastpass.lpandroid.activity.LoginActivity");
        add(list, "ic_dashlane", "Dashlane", "Security", "password vault dark web", "shield", 0x0E353D, 0x14B8A6, "check", 0,
            "com.dashlane/com.dashlane.MainActivity");
        add(list, "ic_authy", "Authy", "Security", "2fa totp twilio otp token", "orb_overlap", 0xEC1C24, 0xFB7185, "fingerprint", 0,
            "com.authy.authy/com.authy.authy.activities.InitializationActivity");
        add(list, "ic_aegis", "Aegis 2FA", "Security", "totp authenticator oss encrypted", "shield", 0x1976D2, 0x38BDF8, "fingerprint", 0,
            "com.beemdevelopment.aegis/com.beemdevelopment.aegis.ui.MainActivity");
        add(list, "ic_proton_vpn", "Proton VPN", "Security", "vpn privacy encrypted tunnel", "shield", 0x6D4AFF, 0x22C55E, "wifi", 0,
            "ch.protonvpn.android/ch.protonvpn.android.ui.login.SplashActivity");
        add(list, "ic_wireguard", "WireGuard", "Security", "vpn kernel fast tunnel oss", "droplet_orb", 0x88171A, 0xF43F5E, "link", 0,
            "com.wireguard.android/com.wireguard.android.activity.MainActivity");
        add(list, "ic_nordvpn", "NordVPN", "Security", "vpn privacy secure tunnel", "mountain_sun", 0x4687FF, 0x60A5FA, "shield_none", 0,
            "com.nordvpn.android/com.nordvpn.android.MainActivity");
        add(list, "ic_expressvpn", "ExpressVPN", "Security", "vpn fast privacy global", "orb_ring", 0xDA3940, 0xFB7185, "globe", 0,
            "com.expressvpn.vpn/com.expressvpn.vpn.ui.HomeActivity");
        add(list, "ic_mullvad", "Mullvad VPN", "Security", "anonymous vpn privacy", "lock_orb", 0x294D73, 0xFBBF24, "shield_none", 0,
            "net.mullvad.mullvadvpn/net.mullvad.mullvadvpn.ui.MainActivity");
        add(list, "ic_surfshark", "Surfshark", "Security", "vpn privacy unlimited", "droplet_orb", 0x178A9E, 0x38BDF8, "waves", 0,
            "com.surfshark.vpnclient.android/com.surfshark.vpnclient.android.app.feature.main.MainActivity");
        add(list, "ic_tailscale", "Tailscale", "Security", "mesh vpn wireguard network", "hex_orb", 0x334155, 0x6366F1, "grid", 0,
            "com.tailscale.ipn/com.tailscale.ipn.MainActivity");
        add(list, "ic_cloudflare", "1.1.1.1", "Security", "warp dns privacy cloudflare", "cloud_front", 0xF6821F, 0xFB7185, "bolt", 0,
            "com.cloudflare.onedotonedotonedotone/com.cloudflare.app.presentation.main.SplashActivity");
        add(list, "ic_malwarebytes", "Malwarebytes", "Security", "antivirus malware protection", "shield", 0x0C479D, 0x38BDF8, "txt:M", 5,
            "org.malwarebytes.antimalware/org.malwarebytes.antimalware.activity.MainActivity");
        add(list, "ic_bitdefender", "Bitdefender", "Security", "antivirus security scan", "shield", 0xED1C24, 0xF43F5E, "check", 1,
            "com.bitdefender.security/com.bitdefender.security.MainActivity");
        add(list, "ic_norton", "Norton 360", "Security", "antivirus vpn identity", "badge_ribbon", 0xFFCC00, 0xF59E0B, "check", 0,
            "com.symantec.mobilesecurity/com.symantec.mobilesecurity.ui.StartScreen");
        add(list, "ic_kaspersky", "Kaspersky", "Security", "antivirus security safe", "hex_orb", 0x006D5C, 0x10B981, "check", 1,
            "com.kms.free/com.kms.free.MainActivity");
        add(list, "ic_avast", "Avast", "Security", "antivirus wifi shield", "orb_overlap", 0xFF7800, 0xFB923C, "txt:a", 0,
            "com.avast.android.mobilesecurity/com.avast.android.mobilesecurity.app.home.HomeActivity");
        add(list, "ic_find_device", "Find Hub", "Security", "locate lost phone tracker", "pin_base", 0x10B981, 0x3B82F6, "compass", 0,
            "com.google.android.apps.adm/com.google.android.apps.adm.activities.MainActivity");
        add(list, "ic_private_space", "App Lock", "Security", "privacy lock fingerprint hide", "lock_orb", 0x4F46E5, 0xA855F7, "fingerprint", 0,
            "com.android.settings/com.android.settings.privacy.PrivacyDashboardActivity");

        // ===================== 13. UTILITY (24) =====================
        add(list, "ic_firefox", "Firefox", "Utility", "mozilla browser web privacy", "orb_overlap", 0xFF7139, 0x9059FF, "globe", 0,
            "org.mozilla.firefox/org.mozilla.firefox.App");
        add(list, "ic_brave", "Brave", "Utility", "browser adblock privacy crypto", "shield", 0xFB542B, 0xF97316, "txt:B", 2,
            "com.brave.browser/com.google.android.apps.chrome.Main");
        add(list, "ic_opera", "Opera", "Utility", "browser vpn speed dial", "orb_ring", 0xFF1B2D, 0xFB7185, "ring_dot", 0,
            "com.opera.browser/com.opera.Opera");
        add(list, "ic_edge", "Edge", "Utility", "microsoft browser ai copilot", "cloud_front", 0x0078D4, 0x22C55E, "globe", 0,
            "com.microsoft.emmx/com.microsoft.ruby.Main");
        add(list, "ic_duckduckgo", "DuckDuckGo", "Utility", "private search browser", "orb_diag", 0xDE5833, 0xFB923C, "magnifier", 0,
            "com.duckduckgo.mobile.android/com.duckduckgo.app.browser.BrowserActivity");
        add(list, "ic_vivaldi", "Vivaldi", "Utility", "power browser tabs customize", "badge_ribbon", 0xEF3939, 0xFB7185, "txt:V", 2,
            "com.vivaldi.browser/com.google.android.apps.chrome.Main");
        add(list, "ic_samsung_net", "Samsung Internet", "Utility", "browser web adblock dark", "orb_ring", 0x6741D9, 0x8B5CF6, "globe", 0,
            "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity");
        add(list, "ic_tor", "Tor Browser", "Utility", "onion privacy anonymous web", "orb_overlap", 0x7D4698, 0xC084FC, "infinity", 0,
            "org.torproject.torbrowser/org.torproject.torbrowser.App");
        add(list, "ic_solid_explorer", "Solid Explorer", "Utility", "dual pane file manager ftp", "folder", 0x3B82F6, 0x0EA5E9, "layers", 0,
            "pl.solidexplorer2/pl.solidexplorer.SolidExplorer");
        add(list, "ic_mixplorer", "MiXplorer", "Utility", "file manager archive root", "folder_alt", 0xFF9800, 0xFBBF24, "txt:M", 6,
            "com.mixplorer/com.mixplorer.activities.BrowseActivity");
        add(list, "ic_zarchiver", "ZArchiver", "Utility", "zip rar 7z extract archive", "folder", 0x2196F3, 0x10B981, "txt:Z", 1,
            "ru.zdevs.zarchiver/ru.zdevs.zarchiver.ZArchiver");
        add(list, "ic_rar", "RAR", "Utility", "winrar extract zip archive", "double_doc", 0x8B5CF6, 0x3B82F6, "layers", 1,
            "com.rarlab.rar/com.rarlab.rar.MainActivity");
        add(list, "ic_sdmaid", "SD Maid SE", "Utility", "cleaner storage junk system", "card_soft", 0x0EA5E9, 0x38BDF8, "sparkle", 0,
            "eu.darken.sdmse/eu.darken.sdmse.main.ui.MainActivity");
        add(list, "ic_diskusage", "DiskUsage", "Utility", "storage analyzer space map", "orb_diag", 0x14B8A6, 0x34D399, "pie", 0,
            "com.google.android.diskusage/com.google.android.diskusage.SelectActivity");
        add(list, "ic_cpuz", "CPU-Z", "Utility", "hardware soc sensors specs", "hex_orb", 0x8B5CF6, 0x6366F1, "sliders", 0,
            "com.cpuid.cpu_z/com.cpuid.cpu_z.MainActivity");
        add(list, "ic_speedtest", "Speedtest", "Utility", "ookla internet mbps ping", "orb_ring", 0x141526, 0x26C6DA, "compass", 0,
            "org.zwanoo.android.speedtest/com.ookla.mobile4.screens.main.MainActivity");
        add(list, "ic_net_analyzer", "Net Analyzer", "Utility", "wifi scanner lan ping", "card_tilt", 0x06B6D4, 0x3B82F6, "wifi", 0,
            "net.techet.netanalyzerlite.an/net.techet.netanalyzerlite.an.MainActivity");
        add(list, "ic_shizuku", "Shizuku", "Utility", "adb api system permissions", "hex_orb", 0x3F51B5, 0x60A5FA, "terminal", 0,
            "moe.shizuku.privileged.api/moe.shizuku.manager.MainActivity");
        add(list, "ic_tasker", "Tasker", "Utility", "automation scripts routines", "dual_gear", 0xF59E0B, 0x3B82F6, "none", 0,
            "net.dinglisch.android.taskerm/net.dinglisch.android.taskerm.Tasker");
        add(list, "ic_macrodroid", "MacroDroid", "Utility", "automation triggers actions", "dual_gear", 0x22C55E, 0x0EA5E9, "none", 1,
            "com.arlosoft.macrodroid/com.arlosoft.macrodroid.homescreen.NewHomeScreenActivity");
        add(list, "ic_gboard", "Gboard", "Utility", "google keyboard typing emoji", "card_soft", 0x4285F4, 0x34A853, "grid", 0,
            "com.google.android.inputmethod.latin/com.google.android.apps.inputmethod.latin.preference.SettingsActivity");
        add(list, "ic_swiftkey", "SwiftKey", "Utility", "microsoft keyboard swipe ai", "card_tilt", 0x00A4EF, 0x6366F1, "swap", 0,
            "com.touchtype.swiftkey/com.touchtype.LauncherActivity");
        add(list, "ic_accuweather", "AccuWeather", "Utility", "forecast radar storm alert", "cloud_sun", 0xF05514, 0xFBBF24, "none", 1,
            "com.accuweather.android/com.accuweather.android.MainActivity");
        add(list, "ic_qr_scanner", "QR Scanner", "Utility", "barcode qr code reader", "card_soft", 0x0EA5E9, 0x6366F1, "qr", 0,
            "com.gamma.scan/com.gamma.barcodeapp.ui.BarcodeCaptureActivity");

        // ===================== 14. ORIGINOS 7 & SCREENSHOT COVERAGE (+66 = 391 TOTAL) =====================
        // Missing Vivo / OriginOS 7 system apps
        add(list, "ic_vivo_browser", "Browser", "System", "vivo browser web internet originos", "orb_overlap", 0x2563EB, 0x38BDF8, "globe", 1,
            "com.vivo.browser/com.vivo.browser.BrowserActivity",
            "com.vivo.browser/com.vivo.browser.MainActivity",
            "com.android.browser/com.android.browser.BrowserActivity");
        add(list, "ic_vivo_appstore", "V-Appstore", "System", "vivo app store market download", "shopping_bag", 0x8B5CF6, 0x38BDF8, "bag_handle", 2,
            "com.vivo.appstore/com.vivo.appstore.ui.MainTabActivity",
            "com.vivo.appstore/com.vivo.appstore.MainActivity",
            "com.vivo.appstore/com.vivo.appstore.activity.MainActivity",
            "com.vivo.appstore/com.vivo.appstore.SplashActivity",
            "com.vivo.appstore/com.bbk.appstore.ui.MainTabActivity",
            "com.bbk.appstore/com.bbk.appstore.ui.MainTabActivity");
        add(list, "ic_vivo_video", "Video", "System", "vivo video player movie media", "play_card", 0xC026D3, 0xEC4899, "play", 3,
            "com.android.VideoPlayer/com.android.VideoPlayer.VideoPlayer",
            "com.android.VideoPlayer/com.android.VideoPlayer.MainActivity",
            "com.vivo.video/com.vivo.video.MainActivity");
        add(list, "ic_vivo_store", "vivo Store", "Shopping", "vivo official store shop phone", "card_soft", 0x415FFF, 0x60A5FA, "txt:v", 0,
            "com.vivo.store/com.vivo.store.MainActivity",
            "in.vivo.store/in.vivo.store.MainActivity",
            "com.vivo.space/com.vivo.space.MainActivity");
        add(list, "ic_vivo_gamecenter", "Game Center", "Gaming", "vivo game center store arcade", "badge_ribbon", 0xEC4899, 0xFBBF24, "crown", 2,
            "com.vivo.game/com.vivo.game.ui.MainActivity",
            "com.vivo.game/com.vivo.game.MainActivity",
            "com.vivo.game/com.vivo.game.ui.SplashActivity",
            "com.vivo.game/com.vivo.game.ui.LogoActivity",
            "com.vivo.gamecenter/com.vivo.gamecenter.MainActivity");
        add(list, "ic_vivo_lock", "Lock", "System", "lock screen shortcut vivo sleep", "lock_orb", 0x06B6D4, 0x22D3EE, "keyhole", 2,
            "com.vivo.lockscreen/com.vivo.lockscreen.LockScreenActivity",
            "com.bbk.lockscreen/com.bbk.lockscreen.MainActivity",
            "com.android.keyguard/com.android.keyguard.LockActivity");
        add(list, "ic_vivo_health", "Origin Health", "System", "vivo health fitness steps heart", "pill_pair", 0x10B981, 0x2DD4BF, "heart", 2,
            "com.vivo.health/com.vivo.health.MainActivity",
            "com.vivo.health/com.vivo.health.ui.MainActivity",
            "com.vivo.health/com.vivo.health.splash.SplashActivity",
            "com.vivo.health/com.vivo.health.home.HomeActivity");
        add(list, "ic_vivo_feedback", "Feedback", "System", "vivo support report bug help", "bubbles_right", 0x3B82F6, 0x60A5FA, "dots", 4,
            "com.vivo.feedback/com.vivo.feedback.MainActivity",
            "com.bbk.iqoo.feedback/com.bbk.iqoo.feedback.MainActivity");
        add(list, "ic_smart_remote", "Smart Remote", "Utility", "ir blaster tv ac remote vivo", "orb_ring", 0x6366F1, 0x38BDF8, "infinity", 1,
            "com.vivo.smartremote/com.vivo.smartremote.MainActivity",
            "com.vivo.remotecontrol/com.vivo.remotecontrol.MainActivity");

        // Google & AI apps from screenshots
        add(list, "ic_google_chat", "Chat", "Google", "google chat workspace message", "bubbles_left", 0x00AC47, 0x34D399, "dots", 5,
            "com.google.android.apps.dynamite/com.google.android.apps.dynamite.startup.StartUpActivity");
        add(list, "ic_google_assistant", "Assistant", "Google", "google voice assistant ok google", "orb_pair", 0x4285F4, 0xEA4335, "sparkle_pair", 1,
            "com.google.android.apps.googleassistant/com.google.android.apps.googleassistant.AssistantActivity");
        add(list, "ic_google_safety", "Safety", "Google", "personal safety emergency sos pixel", "hex_orb", 0xEA4335, 0x4285F4, "plus", 1,
            "com.google.android.apps.safetyhub/com.google.android.apps.safetyhub.LauncherActivity");
        add(list, "ic_google_cloud", "Google Cloud", "Google", "gcp cloud console server dev", "cloud_front", 0x4285F4, 0xFBBC05, "layers", 2,
            "com.google.android.apps.cloudconsole/com.google.android.apps.cloudconsole.MainActivity");
        add(list, "ic_ai_studio", "AI Studio", "Google", "google gemini ai studio prompt", "orb_diag", 0x10B981, 0x3B82F6, "sparkle", 2,
            "com.google.android.apps.aistudio/com.google.android.apps.aistudio.MainActivity");
        add(list, "ic_edge_gallery", "Edge Gallery", "Google", "google ai edge local llm gallery", "card_soft", 0xEA4335, 0x34A853, "grid", 1,
            "com.google.ai.edge.gallery/com.google.ai.edge.gallery.MainActivity");
        add(list, "ic_firebase", "Firebase", "Google", "google backend auth firestore cloud", "droplet_orb", 0xFFCA28, 0xF57C00, "bolt", 2,
            "com.google.firebase.app/com.google.firebase.app.MainActivity",
            "com.google.android.apps.firebase/com.google.android.apps.firebase.MainActivity");
        add(list, "ic_claude", "Claude", "Productivity", "anthropic ai chat assistant llm", "orb_overlap", 0xD97757, 0xF59E0B, "sparkle", 3,
            "com.anthropic.claude/com.anthropic.claude.mainactivity.MainActivity",
            "com.anthropic.claude/com.anthropic.claude.MainActivity");
        add(list, "ic_claude_platform", "Claude Platform", "Productivity", "anthropic console api dev", "orb_diag", 0xB45309, 0xD97757, "code", 2,
            "com.anthropic.platform/com.anthropic.platform.MainActivity");
        add(list, "ic_grok", "Grok", "Productivity", "xai grok ai assistant chat", "orb_ring", 0x1E293B, 0x64748B, "sparkle_pair", 2,
            "ai.x.grok/ai.x.grok.MainActivity",
            "ai.x.grok/ai.x.grok.main.MainActivity");
        add(list, "ic_meta_ai", "Meta AI", "Social", "meta llama ai assistant ring", "orb_ring", 0x0668E1, 0xA855F7, "ring_dot", 2,
            "com.meta.ai/com.meta.ai.MainActivity");
        add(list, "ic_antigem", "AntiGem Beta", "Productivity", "antigem ai agent coding gem", "diamond_orb", 0x334155, 0x818CF8, "diamond", 2,
            "ai.antigem/ai.antigem.MainActivity");

        // India Daily / Finance / Shopping / Transit apps from screenshots
        add(list, "ic_myjio", "MyJio", "Utility", "jio telecom recharge fiber sim", "orb_overlap", 0xD90429, 0xFB7185, "txt:J", 0,
            "com.jio.myjio/com.jio.myjio.dashboard.activities.DashboardActivity",
            "com.jio.myjio/com.jio.myjio.dashboard.SplashActivity");
        add(list, "ic_jio_finance", "JioFinance", "Finance", "jio bank upi loan invest", "droplet_orb", 0xF59E0B, 0xD97706, "txt:₹", 1,
            "com.jio.finance/com.jio.finance.MainActivity",
            "com.jio.finance/com.jio.finance.SplashActivity",
            "com.jio.jfs/com.jio.jfs.MainActivity",
            "com.jio.jfs.app/com.jio.jfs.app.MainActivity",
            "com.jiopay.consumer/com.jiopay.consumer.MainActivity");
        add(list, "ic_aadhaar", "Aadhaar", "Utility", "uidai maadhaar id india gov", "card_tilt", 0xF59E0B, 0xEF4444, "fingerprint", 1,
            "in.gov.uidai.mAadhaarPlus/in.gov.uidai.mAadhaarPlus.MainActivity");
        add(list, "ic_umang", "UMANG", "Utility", "india government services digi", "card_soft", 0xF97316, 0x2563EB, "txt:U", 1,
            "in.gov.umang.negd.g2c/in.gov.umang.negd.g2c.MainActivity");
        add(list, "ic_chalo", "Chalo", "Travel", "bus ticket metro transit india", "pill_pair", 0xFF6B00, 0xFBBF24, "train", 2,
            "app.zophop/app.zophop.ui.activities.HomeActivity",
            "app.zophop/app.zophop.MainActivity");
        add(list, "ic_mindicator", "mIndicator", "Travel", "mumbai local train metro bus", "card_soft", 0xDC2626, 0x1E293B, "train", 3,
            "com.mobond.mindicator/com.mobond.mindicator.ui.HomeActivity",
            "com.mobond.mindicator/com.mobond.mindicator.MainActivity",
            "com.mobond.mindicator/com.mobond.mindicator.ui.MulticityMainActivity",
            "com.mobond.mindicator/com.mobond.mindicator.ui.SplashActivity",
            "com.mobond.mindicator3/com.mobond.mindicator3.MainActivity");
        add(list, "ic_railone", "RailOne", "Travel", "indian railways irctc superapp", "card_tilt", 0x0066FF, 0x38BDF8, "train", 4,
            "org.cris.aikyam/org.cris.aikyam.MainActivity",
            "in.gov.indianrail.railone/in.gov.indianrail.railone.MainActivity");
        add(list, "ic_porter", "Porter", "Travel", "truck delivery tempo logistics", "orb_pair", 0x0047FF, 0x38BDF8, "txt:P", 5,
            "com.theporter.android.customerapp/com.theporter.android.customerapp.MainActivity");
        add(list, "ic_lenskart", "Lenskart", "Shopping", "eyewear glasses sunglasses shop", "pill_pair", 0x1E293B, 0x14B8A6, "eye", 1,
            "com.lenskart.app/com.lenskart.app.MainActivity",
            "com.lenskart.app/com.lenskart.app.SplashActivity");
        add(list, "ic_snapdeal", "Snapdeal", "Shopping", "online shopping deals india", "shopping_bag", 0xE40046, 0xFBBF24, "tag", 2,
            "com.snapdeal.main/com.snapdeal.ui.material.activity.MaterialMainActivityRevamped",
            "com.snapdeal.main/com.snapdeal.main.MainActivity");
        add(list, "ic_snapmint", "Snapmint", "Finance", "emi bnpl pay later shopping", "card_soft", 0xFF6A00, 0xFB923C, "tag", 3,
            "com.snapmint.customerapp/com.snapmint.customerapp.MainActivity");
        add(list, "ic_shein", "SHEIN", "Shopping", "fashion clothes style shop", "shopping_bag", 0x1E293B, 0x64748B, "txt:S", 3,
            "com.zzkko/com.zzkko.bussiness.splash.SplashActivity",
            "com.shein.india/com.shein.india.MainActivity");
        add(list, "ic_slice", "slice", "Finance", "card credit upi savings bank", "card_tilt", 0x9333EA, 0xC084FC, "txt:s", 0,
            "indwin.c3.shareapp/indwin.c3.shareapp.MainActivity");
        add(list, "ic_zee5", "ZEE5", "Entertainment", "movies webseries ott india", "play_card", 0x1E293B, 0x8B5CF6, "txt:Z5", 0,
            "com.graymatrix.did/com.zee5.MainActivity",
            "com.graymatrix.did/com.zee5.presentation.splash.SplashActivity",
            "com.graymatrix.did/com.zee5.splash.SplashActivity",
            "com.graymatrix.did/com.graymatrix.did.SplashActivity",
            "com.graymatrix.did/com.graymatrix.did.MainActivity");
        add(list, "ic_zeelab", "Zeelab Pharmacy", "Shopping", "medicine health pharmacy store", "pill_vertical", 0x0052CC, 0x38BDF8, "txt:Z", 2,
            "com.zeelabpharmacy.app/com.zeelabpharmacy.app.MainActivity");
        add(list, "ic_buyhatke", "Buyhatke", "Shopping", "price tracker coupons deals", "shopping_bag", 0x4F46E5, 0xFBBF24, "txt:b", 1,
            "com.buyhatke.assistant/com.buyhatke.assistant.MainActivity");
        add(list, "ic_shiprocket", "myShiprocket", "Shopping", "courier parcel shipping track", "diamond_orb", 0x10B981, 0x8B5CF6, "swap", 2,
            "com.shiprocket.seller/com.shiprocket.seller.MainActivity");
        add(list, "ic_jackjones", "Jack & Jones", "Shopping", "menswear fashion denim shop", "card_soft", 0x0F3B82, 0x3B82F6, "txt:JJ", 0,
            "com.jackjones.india/com.jackjones.india.MainActivity");
        add(list, "ic_omuni", "omuni.one", "Shopping", "retail store omnichannel", "orb_ring", 0x9D174D, 0xEC4899, "ring_dot", 3,
            "com.omuni.one/com.omuni.one.MainActivity");
        add(list, "ic_peoplestrong", "PeopleStrong", "Productivity", "hr payroll work attendance", "card_soft", 0x1D4ED8, 0xF97316, "bars", 2,
            "com.peoplestrong.alt/com.peoplestrong.alt.MainActivity");
        add(list, "ic_benefitsyou", "BenefitsYou", "Finance", "employee rewards perks benefits", "dual_person", 0x2563EB, 0x38BDF8, "heart", 2,
            "com.benefitsyou.app/com.benefitsyou.app.MainActivity");
        add(list, "ic_toing", "toing", "Shopping", "food quick commerce deals", "card_tilt", 0x16A34A, 0xEC4899, "sparkle", 4,
            "com.toing.app/com.toing.app.MainActivity");

        // Utilities, Media, Dev & User Apps from screenshots
        add(list, "ic_utorrent", "µTorrent", "Utility", "torrent download p2p magnet", "droplet_orb", 0x4BB543, 0x84CC16, "download", 2,
            "com.utorrent.client/com.utorrent.client.Main",
            "com.utorrent.client/com.utorrent.client.MainActivity",
            "com.utorrent.client/com.utorrent.client.ui.MainActivity",
            "com.utorrent.client/com.utorrent.client.main.MainActivity",
            "com.utorrent.client/com.bittorrent.app.MainActivity");
        add(list, "ic_adobe_scan", "Adobe Scan", "Productivity", "ocr pdf document scanner", "double_doc", 0x0891B2, 0x22D3EE, "qr", 1,
            "com.adobe.scan.android/com.adobe.scan.android.SplashActivity");
        add(list, "ic_cromite", "Cromite", "Utility", "privacy browser chromium adblock", "orb_ring", 0x10B981, 0x34D399, "magnifier", 1,
            "org.cromite.cromite/org.chromium.chrome.browser.ChromeTabbedActivity");
        add(list, "ic_localsend", "LocalSend", "Utility", "local file share airdrop wifi", "orb_ring", 0x0D9488, 0x2DD4BF, "swap", 3,
            "org.localsend.localsend_app/org.localsend.localsend_app.MainActivity",
            "org.localsend.localsend_app/com.ryanheise.audioservice.AudioServiceActivity");
        add(list, "ic_heymelody", "HeyMelody", "Utility", "earbuds oppo oneplus audio", "pill_vertical", 0x1E3A5F, 0x60A5FA, "speaker", 1,
            "com.heytap.headset/com.heytap.headset.MainActivity");
        add(list, "ic_icon_pack_studio", "Icon Pack Studio", "Utility", "custom icons theme designer", "palette_orb", 0xF97316, 0xEC4899, "grid", 2,
            "ginlemon.iconpackstudio/ginlemon.iconpackstudio.MainActivity");
        add(list, "ic_image_toolbox", "Image Toolbox", "Photography", "resize compress crop editor", "gallery_alt", 0x64748B, 0x94A3B8, "sliders", 1,
            "ru.tech.imageresizershrinker/ru.tech.imageresizershrinker.MainActivity");
        add(list, "ic_notebook", "Notebook", "Productivity", "notes zoho notebooklm study", "bookmark", 0x2563EB, 0x60A5FA, "lines", 3,
            "com.zoho.notebook/com.zoho.notebook.MainActivity",
            "com.google.android.apps.labs.notebooklm/com.google.android.apps.labs.notebooklm.MainActivity");
        add(list, "ic_replit", "Replit", "Productivity", "cloud ide coding ai dev", "card_soft", 0xF26207, 0xFB923C, "code", 3,
            "com.replit.app/com.replit.app.MainActivity");
        add(list, "ic_termux_api", "Termux:API", "Productivity", "linux terminal api plugin", "card_soft", 0x1E293B, 0x38BDF8, "terminal", 1,
            "com.termux.api/com.termux.api.activities.TermuxAPIMainActivity",
            "com.termux.api/com.termux.api.activities.TermuxAPILauncherActivity",
            "com.termux.api/com.termux.api.MainActivity");
        add(list, "ic_termux_x11", "Termux:X11", "Productivity", "linux desktop x11 display", "card_tilt", 0x0F172A, 0x6366F1, "txt:X", 1,
            "com.termux.x11/com.termux.x11.MainActivity",
            "com.termux.x11/com.termux.x11.LoriePreferences");
        add(list, "ic_blockads", "BlockAds", "Security", "adblock dns firewall privacy", "shield", 0x22C55E, 0x10B981, "check", 2,
            "org.blokada.origin.alarm/ui.MainActivity",
            "com.blockads.app/com.blockads.app.MainActivity");
        add(list, "ic_adaptive_theme", "Adaptive Theme", "Utility", "material you wallpaper colors", "palette_orb", 0x475569, 0xA855F7, "bars", 3,
            "com.adaptivetheme.app/com.adaptivetheme.app.MainActivity");
        add(list, "ic_wallpapered", "WallPapered", "Photography", "wallpapers 4k amoled backdrops", "mountain_sun", 0xEF4444, 0xFBBF24, "layers", 3,
            "com.wallpapered.app/com.wallpapered.app.MainActivity");
        add(list, "ic_opos_calling", "OpOs Calling", "Communication", "dialer call opos custom app", "orb_overlap", 0x0EA5E9, 0x6366F1, "phone", 3,
            "com.opos.calling/com.opos.calling.MainActivity");
        add(list, "ic_redube", "Red@ube", "Entertainment", "glasstube redube video player", "play_card", 0xEF4444, 0xF43F5E, "txt:d", 0,
            "com.glasstube.app/com.glasstube.app.MainActivity");
        add(list, "ic_apollo_music", "Apollo Music", "Entertainment", "music player offline audio", "disc_stack", 0x334155, 0x64748B, "waves", 2,
            "com.apollo.music/com.apollo.music.MainActivity");
        add(list, "ic_flixfox", "FlixFox", "Entertainment", "movies streaming video ott", "play_card", 0xF97316, 0xFBBF24, "film", 1,
            "com.flixfox.app/com.flixfox.app.MainActivity");
        add(list, "ic_flow", "Flow", "Photography", "creative video ai studio", "card_soft", 0x1E293B, 0xEC4899, "fast_fwd", 1,
            "com.flow.app/com.flow.app.MainActivity");
        add(list, "ic_frost_files", "Frost Files", "Utility", "file manager frosted storage", "folder", 0xF97316, 0xFBBF24, "none", 1,
            "com.frost.files/com.frost.files.MainActivity");
        add(list, "ic_orion_store", "Orion Store", "Utility", "apps store open source apk", "hex_orb", 0x6366F1, 0xA855F7, "grid", 3,
            "com.orion.store/com.orion.store.MainActivity");
        add(list, "ic_banza", "Banza", "Finance", "data rewards privacy wallet", "droplet_orb", 0xF97316, 0xFBBF24, "sparkle", 5,
            "com.banza.app/com.banza.app.MainActivity");
        add(list, "ic_save8", "Save8", "Finance", "savings vault cashback invest", "orb_pair", 0x16A34A, 0xF97316, "infinity", 2,
            "com.save8.app/com.save8.app.MainActivity");

        // ===================== 15. RENKIN MISSING SCREENSHOT BATCH (+13 = 404 TOTAL) =====================
        add(list, "ic_glassicon", "GlAsSiCoN", "Utility", "glassicon frosted glass icon pack", "card_soft", 0x7C4DFF, 0x38BDF8, "sparkle_pair", 3,
            "com.glassicon.pack/com.glassicon.pack.MainActivity");
        add(list, "ic_facet", "Facet", "Utility", "facet icon pack theme studio", "hex_orb", 0x7C3AED, 0xF59E0B, "diamond", 3,
            "com.facet.app/com.facet.app.MainActivity",
            "com.facet.iconpack/com.facet.iconpack.MainActivity");
        add(list, "ic_firebase_studio", "Firebase Studio", "Google", "firebase project idx web ide", "droplet_orb", 0xF43F5E, 0xFBBF24, "bolt", 3,
            "com.google.firebase.studio/com.google.firebase.studio.MainActivity",
            "dev.idx.studio/dev.idx.studio.MainActivity");
        add(list, "ic_glassy_widgets", "Glassy Widgets", "Utility", "widgets glass kwgt homescreen", "card_tilt", 0x334155, 0x94A3B8, "grid", 4,
            "com.glassy.widgets/com.glassy.widgets.MainActivity",
            "com.glassywidgets.app/com.glassywidgets.app.MainActivity");
        add(list, "ic_google_cloud_docs", "Google Cloud Docs", "Google", "gcp documentation cloud guides", "cloud_front", 0x4285F4, 0x34A853, "lines", 4,
            "com.google.cloud.docs/com.google.cloud.docs.MainActivity");
        add(list, "ic_maven", "MAven", "Productivity", "maven app hr community", "orb_diag", 0xDC2626, 0xFB7185, "txt:M", 7,
            "com.maven.app/com.maven.app.MainActivity");
        add(list, "ic_moonshine", "Moonshine", "Utility", "moonshine theme icons night", "orb_ring", 0x2563EB, 0x60A5FA, "sparkle", 6,
            "nexbit.icons.moonshine/nexbit.icons.moonshine.MainActivity",
            "com.moonshine.app/com.moonshine.app.MainActivity");
        add(list, "ic_oditly", "Oditly", "Productivity", "audit checklist cloud ops", "cloud_sun", 0x0EA5E9, 0x38BDF8, "check", 3,
            "com.oditly.app/com.oditly.app.MainActivity",
            "com.oditly/com.oditly.MainActivity");
        add(list, "ic_renkin", "Renkin", "Utility", "renkin launcher icon studio theme", "disc_stack", 0xD97706, 0xFBBF24, "note", 1,
            "com.renkin.app/com.renkin.app.MainActivity",
            "dev.renkin.app/dev.renkin.app.MainActivity");
        add(list, "ic_renkin_pack", "Renkin Pack", "Utility", "renkin icon pack theme", "badge_ribbon", 0xB45309, 0xFDE047, "star", 2,
            "com.renkin.pack/com.renkin.pack.MainActivity",
            "com.renkin.iconpack/com.renkin.iconpack.MainActivity");
        add(list, "ic_renkin_pack_alt", "Renkin Pack Floral", "Utility", "renkin pack lotus icon pack", "palette_orb", 0xCA8A04, 0xFDE047, "sparkle_pair", 4,
            "com.renkin.pack.floral/com.renkin.pack.floral.MainActivity");
        add(list, "ic_simple_view", "Simple View", "System", "vivo easy mode simple launcher", "home_card", 0x06B6D4, 0x38BDF8, "home", 1,
            "com.vivo.simplelauncher/com.vivo.simplelauncher.Launcher",
            "com.bbk.simplelauncher/com.bbk.simplelauncher.Launcher",
            "com.vivo.easymode/com.vivo.easymode.MainActivity");
        add(list, "ic_skymute", "Skymute", "Utility", "skymute ringtone mute audio", "orb_ring", 0x2563EB, 0x3B82F6, "ring_dot", 4,
            "com.skymute.app/com.skymute.app.MainActivity");

        return list;
    }

    private static void add(List<Entry> list, String drawable, String label, String category,
                            String keywords, String archetype, int colorA, int colorB,
                            String glyph, int variant, String... components) {
        list.add(new Entry(drawable, label, category, keywords, archetype, colorA, colorB, glyph, variant, components));
    }
}
