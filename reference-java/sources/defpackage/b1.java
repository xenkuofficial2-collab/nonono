package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public final class b1 {
    public static final b1 ul9uLJUM = new b1(1.0f, 1.0f);
    public final int ezDzCv6;
    public final float f6rOkeW;
    public final float whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public b1(float f, float f2) {
        PoseTrack_ATPsxy9L.IexGxNR(f > TimelineKeyframeEngine.ezDzCv6);
        PoseTrack_ATPsxy9L.IexGxNR(f2 > TimelineKeyframeEngine.ezDzCv6);
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b1.class == obj.getClass()) {
            b1 b1Var = (b1) obj;
            if (this.f6rOkeW == b1Var.f6rOkeW && this.whjgU == b1Var.whjgU) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.whjgU) + ((Float.floatToRawIntBits(this.f6rOkeW) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f6rOkeW), Float.valueOf(this.whjgU)};
        String str = to0.f6rOkeW;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
