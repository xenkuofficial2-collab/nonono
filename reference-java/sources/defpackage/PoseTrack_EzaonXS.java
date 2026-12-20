package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_EzaonXS {
    public final long f6rOkeW;
    public final Avma1e whjgU;

    public PoseTrack_EzaonXS() {
        long ezDzCv6 = Timeline_an1.ezDzCv6(4284900966L);
        Avma1e f6rOkeW = MediaCodec_X5PRUel.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, 3);
        this.f6rOkeW = ezDzCv6;
        this.whjgU = f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!PoseTrack_EzaonXS.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        PoseTrack_EzaonXS ezaonXS = (PoseTrack_EzaonXS) obj;
        return FLGa5.ul9uLJUM(this.f6rOkeW, ezaonXS.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, ezaonXS.whjgU);
    }

    public final int hashCode() {
        int i = FLGa5.LyrUgTu;
        return this.whjgU.hashCode() + (Long.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        lwH0w.v1apS(this.f6rOkeW, ", drawPadding=", sb);
        sb.append(this.whjgU);
        sb.append(')');
        return sb.toString();
    }
}
