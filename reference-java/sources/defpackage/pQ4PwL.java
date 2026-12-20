package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.Surface;

/* loaded from: classes2.dex */
public final class pQ4PwL {
    public long AAWjF6fH;
    public long ETXmI;
    public float HFMOOd6dn;
    public long K9OlLG;
    public long LyrUgTu;
    public long QVd7WzeM;
    public float UgSSdblux;
    public long VqSO4Lt;
    public K1Vd47E ezDzCv6;
    public final Context f6rOkeW;
    public Surface l844Z;
    public boolean ul9uLJUM;
    public long wZgCypW;
    public boolean whjgU;
    public long yzolvGg;
    public float pCMOplmOO = 1.0f;
    public int ADIKda = 0;

    public pQ4PwL(Context context) {
        this.f6rOkeW = context;
    }

    public final void ezDzCv6() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.l844Z) == null || this.ADIKda == Integer.MIN_VALUE || this.HFMOOd6dn == TimelineKeyframeEngine.ezDzCv6 || !surface.isValid()) {
            return;
        }
        this.HFMOOd6dn = TimelineKeyframeEngine.ezDzCv6;
        try {
            this.l844Z.setFrameRate(TimelineKeyframeEngine.ezDzCv6, 0);
        } catch (IllegalStateException e) {
            EffectDef_ZbzY8.VIhQS3("Failed to call Surface.setFrameRate", e);
        }
    }

    public final void f6rOkeW() {
        this.wZgCypW = -1L;
        this.ETXmI = -1L;
        this.LyrUgTu = -9223372036854775807L;
        this.AAWjF6fH = 0L;
        this.QVd7WzeM = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(boolean Ads_z) {
        Surface surface;
        float f;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.l844Z) == null || this.ADIKda == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        try {
            if (this.ul9uLJUM) {
                float f2 = this.UgSSdblux;
                if (f2 != -1.0f) {
                    f = f2 * this.pCMOplmOO;
                    if (Ads_z && this.HFMOOd6dn == f) {
                        return;
                    }
                    this.HFMOOd6dn = f;
                    this.l844Z.setFrameRate(f, f != TimelineKeyframeEngine.ezDzCv6 ? 0 : 1);
                    return;
                }
            }
            this.l844Z.setFrameRate(f, f != TimelineKeyframeEngine.ezDzCv6 ? 0 : 1);
            return;
        } catch (IllegalStateException e) {
            EffectDef_ZbzY8.VIhQS3("Failed to call Surface.setFrameRate", e);
            return;
        }
        f = 0.0f;
        if (Ads_z) {
        }
        this.HFMOOd6dn = f;
    }
}
