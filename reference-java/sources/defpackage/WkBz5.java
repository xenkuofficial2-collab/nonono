package defpackage;

/* loaded from: classes.dex */
public final class WkBz5 implements Pis48 {
    public final Pis48 ezDzCv6;
    public final LZbDahwo4 whjgU;

    public WkBz5(LZbDahwo4 lZbDahwo4, Pis48 pis48) {
        this.whjgU = lZbDahwo4;
        this.ezDzCv6 = pis48;
    }

    @Override // defpackage.Pis48
    public final float f6rOkeW(float f, float f2, float f3) {
        float f6rOkeW = this.ezDzCv6.f6rOkeW(f, f2, f3);
        boolean Ads_z = false;
        if (f <= TimelineKeyframeEngine.ezDzCv6 ? f + f2 <= TimelineKeyframeEngine.ezDzCv6 : f + f2 > f3) {
            Ads_z = true;
        }
        float abs = Math.abs(f6rOkeW);
        LZbDahwo4 lZbDahwo4 = this.whjgU;
        if (abs == TimelineKeyframeEngine.ezDzCv6 || !Ads_z) {
            if (Math.abs(lZbDahwo4.UgSSdblux) < 1.0E-6d) {
                return TimelineKeyframeEngine.ezDzCv6;
            }
            float f4 = lZbDahwo4.UgSSdblux * (-1.0f);
            if (((Boolean) lZbDahwo4.rDKpR1.getValue()).booleanValue()) {
                f4 += lZbDahwo4.K9OlLG();
            }
            return EffectDef_p54LN8d.j8bBm6Bc(f4, -f3, f3);
        }
        float f5 = lZbDahwo4.UgSSdblux * (-1.0f);
        while (f6rOkeW > TimelineKeyframeEngine.ezDzCv6 && f5 < f6rOkeW) {
            f5 += lZbDahwo4.K9OlLG();
        }
        while (f6rOkeW < TimelineKeyframeEngine.ezDzCv6 && f5 > f6rOkeW) {
            f5 -= lZbDahwo4.K9OlLG();
        }
        return f5;
    }
}
