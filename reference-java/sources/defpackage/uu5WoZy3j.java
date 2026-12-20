package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class uu5WoZy3j {
    public static final int[] f6rOkeW;
    public static final ObpsH whjgU;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Low", "Medium", "High");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Result", "Motion Vectors");
        f6rOkeW = new int[]{8, 16, 32};
        whjgU = new ObpsH("pixel_motion_blur", "Pixel Motion Blur", "Blur", oq9Xze3p.w1oFEcp8(new uPO8W("blurAmount", "Blur Amount", 0.5f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704), new uPO8W("motionSensitivity", "Motion Sensitivity", 0.7f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704), Graphics_eUIIUBuip.rj2oTU("quality", "Quality", w1oFEcp8, 1, null, 16), Graphics_eUIIUBuip.rj2oTU("view", "View", w1oFEcp82, 0, null, 16)), null, null, v9PYFr2V.rj2oTU("blurAmount", 1.0f), null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, rNQUL1DZ.SOURCE, null, null, null, 0, null, null, null, 134086576);
    }

    public static ObpsH f6rOkeW() {
        return whjgU;
    }

    public static final float whjgU(String str, Map map) {
        Float f = (Float) map.get(str);
        if (f != null) {
            return f.floatValue();
        }
        uPO8W l844Z = whjgU.l844Z(str);
        l844Z.getClass();
        return l844Z.ezDzCv6;
    }
}
