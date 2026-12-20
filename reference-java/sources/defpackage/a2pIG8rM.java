package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a2pIG8rM {
    public final ArrayList f6rOkeW;

    public a2pIG8rM(ArrayList arrayList) {
        this.f6rOkeW = arrayList;
    }

    public static final long whjgU(Model3D_eCfmV ecfmv, a2pIG8rM a2pig8rm, int i) {
        return EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj((EffectDef_p54LN8d.j8bBm6Bc(ecfmv.Wfzx5PyIL((String) a2pig8rm.f6rOkeW.get(i)), TimelineKeyframeEngine.ezDzCv6, 1.0f) <= 0.0031308f ? r2 * 12.92f : (((float) Math.pow(r2, 0.4166666567325592d)) * 1.055f) - 0.055f) * 255.0f), 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a2pIG8rM) && this.f6rOkeW.equals(((a2pIG8rM) obj).f6rOkeW);
    }

    public final long f6rOkeW(Model3D_eCfmV ecfmv) {
        return whjgU(ecfmv, this, 2) | ((this.f6rOkeW.size() == 4 ? ModelVideoImportPipeline.JYycKj(ecfmv.Wfzx5PyIL((String) r0.get(3)) * 255.0f) : 255L) << 24) | (whjgU(ecfmv, this, 0) << 16) | (whjgU(ecfmv, this, 1) << 8);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return "Edit3DColor(channels=" + this.f6rOkeW + ")";
    }
}
