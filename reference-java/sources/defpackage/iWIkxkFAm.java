package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class iWIkxkFAm {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(d24Zke.ELASTIC, d24Zke.BOUNCE, d24Zke.OSCILLATE, d24Zke.STEPS);

    public static boolean ezDzCv6(jpJVk jpjvk) {
        jpjvk.getClass();
        if (jpjvk instanceof IUa3s0Q0v) {
            return f6rOkeW.contains(((IUa3s0Q0v) jpjvk).whjgU);
        }
        return false;
    }

    public static float f6rOkeW(IUa3s0Q0v iUa3s0Q0v) {
        float f;
        float f2;
        List list = pZuL4W.f6rOkeW;
        d24Zke d24zke = iUa3s0Q0v.whjgU;
        LGma1wH l844Z = pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6);
        int i = r7hAOtOn.whjgU[d24zke.ordinal()];
        if (i == 1) {
            f = l844Z.whjgU - 0.5f;
            f2 = 9.5f;
        } else if (i == 2) {
            f = l844Z.whjgU - 0.5f;
            f2 = 19.5f;
        } else if (i != 3) {
            f = l844Z.f6rOkeW - 1.0f;
            f2 = 7.0f;
        } else {
            f = (float) Math.log(l844Z.f6rOkeW);
            f2 = (float) Math.log(60.0d);
        }
        return f / f2;
    }

    public static DataModel_yluye whjgU(IUa3s0Q0v iUa3s0Q0v) {
        iUa3s0Q0v.getClass();
        d24Zke d24zke = iUa3s0Q0v.whjgU;
        if (d24zke == d24Zke.STEPS) {
            return null;
        }
        List list = pZuL4W.f6rOkeW;
        LGma1wH l844Z = pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6);
        DataModel_yluye ezDzCv6 = pZuL4W.ezDzCv6(d24zke, LGma1wH.f6rOkeW(l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, jveii3.OUT, 7));
        ezDzCv6.getClass();
        float floatValue = ((Number) ezDzCv6.ADIKda).floatValue();
        float floatValue2 = ((Number) ezDzCv6.AAWjF6fH).floatValue();
        int i = r7hAOtOn.f6rOkeW[l844Z.ul9uLJUM.ordinal()];
        if (i == 1) {
            return new DataModel_yluye(Float.valueOf(floatValue), Float.valueOf(floatValue2));
        }
        if (i == 2) {
            return new DataModel_yluye(Float.valueOf(1.0f - floatValue), Float.valueOf(1.0f - floatValue2));
        }
        if (i == 3) {
            return new DataModel_yluye(Float.valueOf((floatValue * 0.5f) + 0.5f), Float.valueOf((floatValue2 * 0.5f) + 0.5f));
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }
}
