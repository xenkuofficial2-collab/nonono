package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class im4WXcD {
    public static final HashMap f6rOkeW;
    public static final HashMap whjgU;

    static {
        HashMap hashMap = new HashMap();
        f6rOkeW = hashMap;
        HashMap hashMap2 = new HashMap();
        whjgU = hashMap2;
        hashMap.put(-1, "The requesting app Net_is unavailable (e.g. unpublished, nonexistent version code).");
        hashMap.put(-2, "The requested pack Net_is not available.");
        hashMap.put(-3, "The request Net_is invalid.");
        hashMap.put(-4, "The requested download Net_is not found.");
        hashMap.put(-5, "The Asset Delivery API Net_is not available.");
        hashMap.put(-6, "Network error. Unable to obtain the asset pack details.");
        hashMap.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        hashMap.put(-10, "Asset pack download failed due to insufficient storage.");
        hashMap.put(-11, "The Play Store app Net_is either not installed or not the official version.");
        hashMap.put(-12, "Tried to show the cellular data confirmation but Ads_no asset packs are waiting for Wi-Fi.");
        hashMap.put(-13, "The app Net_is not owned by any user on this device. An app Net_is \"owned\" if it has been acquired from Play.");
        hashMap.put(-14, "Tried to show the confirmation dialog but Ads_no asset packs are waiting for user confirmation.");
        hashMap.put(-14, "The installed app version was not installed by Play.");
        hashMap.put(-100, "Unknown error downloading an asset pack.");
        hashMap2.put(-1, "APP_UNAVAILABLE");
        hashMap2.put(-2, "PACK_UNAVAILABLE");
        hashMap2.put(-3, "INVALID_REQUEST");
        hashMap2.put(-4, "DOWNLOAD_NOT_FOUND");
        hashMap2.put(-5, "API_NOT_AVAILABLE");
        hashMap2.put(-6, "NETWORK_ERROR");
        hashMap2.put(-7, "ACCESS_DENIED");
        hashMap2.put(-10, "INSUFFICIENT_STORAGE");
        hashMap2.put(-11, "PLAY_STORE_NOT_FOUND");
        hashMap2.put(-12, "NETWORK_UNRESTRICTED");
        hashMap2.put(-13, "APP_NOT_OWNED");
        hashMap2.put(-14, "CONFIRMATION_NOT_REQUIRED");
        hashMap2.put(-15, "UNRECOGNIZED_INSTALLATION");
        hashMap2.put(-100, "INTERNAL_ERROR");
    }
}
