package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class lZYtqcA {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new nbi91E(0.45f, 0.02f, 0.22f, 0.9f, 0.9f, 1.0f), new nbi91E(-0.35f, 0.035f, 0.28f, 1.0f, 0.85f, 0.6f), new nbi91E(-0.7f, 0.06f, 0.18f, 0.6f, 0.9f, 1.0f), new nbi91E(-1.0f, 0.025f, 0.32f, 1.0f, 0.6f, 0.9f), new nbi91E(-1.35f, 0.09f, 0.1f, 0.7f, 1.0f, 0.7f));

    public static boolean ezDzCv6(S3jQSesO s3jQSesO) {
        if (s3jQSesO.whjgU.f6rOkeW) {
            return true;
        }
        MfuBd mfuBd = s3jQSesO.l844Z;
        return mfuBd.f6rOkeW && mfuBd.whjgU > TimelineKeyframeEngine.ezDzCv6;
    }

    public static boolean f6rOkeW(S3jQSesO s3jQSesO) {
        YhinQsE yhinQsE = s3jQSesO.ezDzCv6;
        if (yhinQsE.f6rOkeW && yhinQsE.l844Z > TimelineKeyframeEngine.ezDzCv6) {
            return true;
        }
        IIWYE iiwye = s3jQSesO.ul9uLJUM;
        if (iiwye.f6rOkeW && iiwye.ezDzCv6 > TimelineKeyframeEngine.ezDzCv6) {
            return true;
        }
        MfuBd mfuBd = s3jQSesO.l844Z;
        return mfuBd.f6rOkeW && mfuBd.whjgU > TimelineKeyframeEngine.ezDzCv6;
    }

    public static boolean ul9uLJUM(float f) {
        return f >= 0.05f;
    }

    public static float whjgU(float f, float f2, float f3) {
        return f3 <= f2 ? TimelineKeyframeEngine.ezDzCv6 : EffectDef_p54LN8d.j8bBm6Bc((f - f2) / (f3 - f2), TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }
}
