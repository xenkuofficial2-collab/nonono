package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* loaded from: classes2.dex */
public final class toFKcDWS9 implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ Runnable f6rOkeW;

    public toFKcDWS9(dFMsijD dfmsijd, Runnable runnable) {
        this.f6rOkeW = runnable;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean Ads_z) {
        this.f6rOkeW.run();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean Ads_z) {
        this.f6rOkeW.run();
    }
}
