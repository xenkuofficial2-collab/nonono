package defpackage;

import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class UIZMtGUH {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("twist|roll|helper|corrective");
    public static final H2ruV whjgU = new H2ruV(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    public static final H2ruV ezDzCv6 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
    public static final H2ruV ul9uLJUM = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
    public static final H2ruV l844Z = new H2ruV(TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6);

    public static boolean ezDzCv6(AQxJ86p36 aQxJ86p36, String str) {
        aQxJ86p36.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = aQxJ86p36.whjgU;
        Ary37 ary37 = (Ary37) linkedHashMap.get(str);
        if (ary37 != null) {
            String str2 = ary37.ezDzCv6;
            if (str2 == null || !linkedHashMap.containsKey(str2)) {
                return true;
            }
            X6fMYNBX whjgU2 = aQxJ86p36.whjgU();
            if (whjgU2 != null) {
                String str3 = whjgU2.f6rOkeW;
                int i = 0;
                while (str3 != null) {
                    int i2 = i + 1;
                    if (i > aQxJ86p36.f6rOkeW.size()) {
                        break;
                    }
                    if (str3.equals(str)) {
                        return true;
                    }
                    Ary37 ary372 = (Ary37) linkedHashMap.get(str3);
                    str3 = ary372 != null ? ary372.ezDzCv6 : null;
                    i = i2;
                }
            }
        }
        return false;
    }

    public static final H2ruV f6rOkeW(H2ruV h2ruV) {
        float sqrt = (float) Math.sqrt(whjgU(h2ruV, h2ruV));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt < 1.0E-6f) {
            return null;
        }
        return h2ruV.l844Z(1.0f / sqrt);
    }

    public static float whjgU(H2ruV h2ruV, H2ruV h2ruV2) {
        return (h2ruV.ezDzCv6 * h2ruV2.ezDzCv6) + (h2ruV.whjgU * h2ruV2.whjgU) + (h2ruV.f6rOkeW * h2ruV2.f6rOkeW);
    }
}
