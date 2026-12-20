package defpackage;

/* loaded from: classes.dex */
public final class FaHIGPC extends WPeoRG implements iYGErAw52 {
    public zFzmRRpJ LjzdkTaiR;

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        float whjgU = this.LjzdkTaiR.whjgU(fcxfHPJn.getLayoutDirection());
        float ul9uLJUM = this.LjzdkTaiR.ul9uLJUM();
        float ezDzCv6 = this.LjzdkTaiR.ezDzCv6(fcxfHPJn.getLayoutDirection());
        float f6rOkeW = this.LjzdkTaiR.f6rOkeW();
        if (!((Float.compare(whjgU, TimelineKeyframeEngine.ezDzCv6) >= 0) & (Float.compare(ul9uLJUM, TimelineKeyframeEngine.ezDzCv6) >= 0) & (Float.compare(ezDzCv6, TimelineKeyframeEngine.ezDzCv6) >= 0) & (Float.compare(f6rOkeW, TimelineKeyframeEngine.ezDzCv6) >= 0))) {
            v5QFy.f6rOkeW("Padding must be non-negative");
        }
        int tbvUv = fcxfHPJn.tbvUv(whjgU);
        int tbvUv2 = fcxfHPJn.tbvUv(ezDzCv6) + tbvUv;
        int tbvUv3 = fcxfHPJn.tbvUv(ul9uLJUM);
        int tbvUv4 = fcxfHPJn.tbvUv(f6rOkeW) + tbvUv3;
        uOT3x3828 efpUr = udni3or.efpUr(WbezOwy.ADIKda(j, -tbvUv2, -tbvUv4));
        return fcxfHPJn.Kw4VCW3(WbezOwy.HFMOOd6dn(efpUr.ADIKda + tbvUv2, j), WbezOwy.UgSSdblux(efpUr.AAWjF6fH + tbvUv4, j), LQieKsISC.ADIKda, new BGFxbl(efpUr, tbvUv, tbvUv3, 2));
    }
}
