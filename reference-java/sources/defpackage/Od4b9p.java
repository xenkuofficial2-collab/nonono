package defpackage;

/* loaded from: classes.dex */
public final class Od4b9p implements Pis48 {
    @Override // defpackage.Pis48
    public final float f6rOkeW(float f, float f2, float f3) {
        float abs = Math.abs((f2 + f) - f);
        boolean Ads_z = abs <= f3;
        float f4 = (0.3f * f3) - (TimelineKeyframeEngine.ezDzCv6 * abs);
        float f5 = f3 - f4;
        if (Ads_z && f5 < abs) {
            f4 = f3 - abs;
        }
        return f - f4;
    }
}
