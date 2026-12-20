package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class VlEiRPE {
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int whjgU;
    public static final yLL1s ul9uLJUM = new yLL1s(-720, 720, 1);
    public static final yLL1s l844Z = new yLL1s(-90, 90, 1);
    public static final yLL1s UgSSdblux = new yLL1s(25, 400, 1);

    public VlEiRPE(int i, int i2, int i3) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
    }

    public static VlEiRPE whjgU(VlEiRPE vlEiRPE, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = vlEiRPE.f6rOkeW;
        }
        if ((i4 & 2) != 0) {
            i2 = vlEiRPE.whjgU;
        }
        if ((i4 & 4) != 0) {
            i3 = vlEiRPE.ezDzCv6;
        }
        vlEiRPE.getClass();
        return new VlEiRPE(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VlEiRPE)) {
            return false;
        }
        VlEiRPE vlEiRPE = (VlEiRPE) obj;
        return this.f6rOkeW == vlEiRPE.f6rOkeW && this.whjgU == vlEiRPE.whjgU && this.ezDzCv6 == vlEiRPE.ezDzCv6;
    }

    public final ixiNe f6rOkeW(float f) {
        float f2 = this.f6rOkeW;
        float f3 = this.whjgU;
        float tan = (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
        double radians = Math.toRadians(f3);
        double radians2 = Math.toRadians(f2);
        double d = (this.ezDzCv6 / 100.0f) * tan;
        return new ixiNe(((float) (Math.sin(radians2) * Math.cos(radians) * d)) + TimelineKeyframeEngine.ezDzCv6, ((float) (Math.sin(radians) * (-r14))) + TimelineKeyframeEngine.ezDzCv6, (tan - (((float) (Math.cos(radians2) * (Math.cos(radians) * d))) + TimelineKeyframeEngine.ezDzCv6)) + TimelineKeyframeEngine.ezDzCv6, f3, f2, TimelineKeyframeEngine.ezDzCv6, 1.0f, Token.CATCH);
    }

    public final int hashCode() {
        return Integer.hashCode(this.ezDzCv6) + lwH0w.ezDzCv6(this.whjgU, Integer.hashCode(this.f6rOkeW) * 31, 31);
    }

    public final String toString() {
        return lwH0w.QVd7WzeM(")", this.ezDzCv6, lwH0w.qLct9R1Ik("SceneOrbit(yawDeg=", ", pitchDeg=", this.f6rOkeW, ", distancePercent=", this.whjgU));
    }
}
