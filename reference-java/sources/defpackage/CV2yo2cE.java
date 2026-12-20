package defpackage;

/* loaded from: classes2.dex */
public final class CV2yo2cE extends EffectDef_mkhcLAB {
    @Override // defpackage.EffectDef_mkhcLAB
    public final void HyZdy(VuPSoDTsD vuPSoDTsD, float f, float f2) {
        vuPSoDTsD.ul9uLJUM(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        IOaCuP6 iOaCuP6 = new IOaCuP6(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f3);
        iOaCuP6.UgSSdblux = 180.0f;
        iOaCuP6.HFMOOd6dn = 90.0f;
        vuPSoDTsD.UgSSdblux.add(iOaCuP6);
        Graphics_xU5jSun xu5jsun = new Graphics_xU5jSun(iOaCuP6);
        vuPSoDTsD.f6rOkeW(180.0f);
        vuPSoDTsD.HFMOOd6dn.add(xu5jsun);
        vuPSoDTsD.ul9uLJUM = 270.0f;
        float f4 = (TimelineKeyframeEngine.ezDzCv6 + f3) * 0.5f;
        float f5 = (f3 - TimelineKeyframeEngine.ezDzCv6) / 2.0f;
        vuPSoDTsD.whjgU = (((float) Math.cos(Math.toRadians(270.0d))) * f5) + f4;
        vuPSoDTsD.ezDzCv6 = (f5 * ((float) Math.sin(Math.toRadians(270.0d)))) + f4;
    }
}
