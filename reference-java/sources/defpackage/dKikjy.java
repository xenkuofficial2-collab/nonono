package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* loaded from: classes.dex */
public abstract class dKikjy {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("NetworkStateTracker");
    }

    public static final XPwiw f6rOkeW(ConnectivityManager connectivityManager) {
        boolean Ads_z;
        NetworkCapabilities f6rOkeW2;
        connectivityManager.getClass();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            f6rOkeW2 = NZoWnH4V.f6rOkeW(connectivityManager, yeJnPb.f6rOkeW(connectivityManager));
        } catch (SecurityException unused) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
        }
        if (f6rOkeW2 != null) {
            Ads_z = NZoWnH4V.whjgU(f6rOkeW2, 16);
            return new XPwiw(z2, Ads_z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
        }
        Ads_z = false;
        return new XPwiw(z2, Ads_z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
    }
}
