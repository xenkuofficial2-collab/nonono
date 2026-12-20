package defpackage;

/* loaded from: classes.dex */
public final class YgFZlYP extends WPeoRG implements iYGErAw52, PncqM {
    public bMLWfak7N LjzdkTaiR;
    public float efpUr;
    public boolean kYyJL6z;
    public pb3dsSK nccOKIk2y;
    public nLLrn971 u7AVZt5;
    public pI9VjHN wG8XtF;

    public static boolean MknLd6D(long j) {
        return !gGXc3OEx.f6rOkeW(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean tDwmhV29(long j) {
        return !gGXc3OEx.f6rOkeW(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        if (!SVzd8()) {
            return udni3or.ezDzCv6(i);
        }
        long GzHHoVv = GzHHoVv(WbezOwy.whjgU(0, i, 0, 13));
        return Math.max(uj7tU9.ADIKda(GzHHoVv), udni3or.ezDzCv6(i));
    }

    public final long GzHHoVv(long j) {
        boolean Ads_z = false;
        boolean z2 = uj7tU9.ul9uLJUM(j) && uj7tU9.ezDzCv6(j);
        if (uj7tU9.UgSSdblux(j) && uj7tU9.l844Z(j)) {
            Ads_z = true;
        }
        if ((!SVzd8() && z2) || Ads_z) {
            return uj7tU9.f6rOkeW(j, uj7tU9.pCMOplmOO(j), 0, uj7tU9.HFMOOd6dn(j), 0, 10);
        }
        long ul9uLJUM = this.LjzdkTaiR.ul9uLJUM();
        int round = MknLd6D(ul9uLJUM) ? Math.round(Float.intBitsToFloat((int) (ul9uLJUM >> 32))) : uj7tU9.AAWjF6fH(j);
        int round2 = tDwmhV29(ul9uLJUM) ? Math.round(Float.intBitsToFloat((int) (ul9uLJUM & 4294967295L))) : uj7tU9.ADIKda(j);
        int HFMOOd6dn = WbezOwy.HFMOOd6dn(round, j);
        long floatToRawIntBits = (Float.floatToRawIntBits(WbezOwy.UgSSdblux(round2, j)) & 4294967295L) | (Float.floatToRawIntBits(HFMOOd6dn) << 32);
        if (SVzd8()) {
            long floatToRawIntBits2 = (Float.floatToRawIntBits(!MknLd6D(this.LjzdkTaiR.ul9uLJUM()) ? Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.LjzdkTaiR.ul9uLJUM() >> 32))) << 32) | (Float.floatToRawIntBits(!tDwmhV29(this.LjzdkTaiR.ul9uLJUM()) ? Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.LjzdkTaiR.ul9uLJUM() & 4294967295L))) & 4294967295L);
            floatToRawIntBits = (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) == TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) == TimelineKeyframeEngine.ezDzCv6) ? 0L : EffectDef_z3JbSK.VqSO4Lt(floatToRawIntBits2, this.nccOKIk2y.ul9uLJUM(floatToRawIntBits2, floatToRawIntBits));
        }
        return uj7tU9.f6rOkeW(j, WbezOwy.HFMOOd6dn(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))), j), 0, WbezOwy.UgSSdblux(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        if (!SVzd8()) {
            return udni3or.ABtCvv(i);
        }
        long GzHHoVv = GzHHoVv(WbezOwy.whjgU(0, i, 0, 13));
        return Math.max(uj7tU9.ADIKda(GzHHoVv), udni3or.ABtCvv(i));
    }

    public final boolean SVzd8() {
        return this.kYyJL6z && this.LjzdkTaiR.ul9uLJUM() != 9205357640488583168L;
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        if (!SVzd8()) {
            return udni3or.qLct9R1Ik(i);
        }
        long GzHHoVv = GzHHoVv(WbezOwy.whjgU(0, 0, i, 7));
        return Math.max(uj7tU9.AAWjF6fH(GzHHoVv), udni3or.qLct9R1Ik(i));
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
        long ul9uLJUM = this.LjzdkTaiR.ul9uLJUM();
        long floatToRawIntBits = (Float.floatToRawIntBits(MknLd6D(ul9uLJUM) ? Float.intBitsToFloat((int) (ul9uLJUM >> 32)) : Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(tDwmhV29(ul9uLJUM) ? Float.intBitsToFloat((int) (ul9uLJUM & 4294967295L)) : Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L))) & 4294967295L);
        long VqSO4Lt = (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)) == TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) == TimelineKeyframeEngine.ezDzCv6) ? 0L : EffectDef_z3JbSK.VqSO4Lt(floatToRawIntBits, this.nccOKIk2y.ul9uLJUM(floatToRawIntBits, iPZeZUvD1.l844Z()));
        long f6rOkeW = this.u7AVZt5.f6rOkeW((Math.round(Float.intBitsToFloat((int) (VqSO4Lt >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (VqSO4Lt & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L))) & 4294967295L), t77yt68.getLayoutDirection());
        float f = (int) (f6rOkeW >> 32);
        float f2 = (int) (f6rOkeW & 4294967295L);
        ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(f, f2);
        try {
            this.LjzdkTaiR.ezDzCv6(t77yt68, VqSO4Lt, this.efpUr, this.wG8XtF);
            ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(-f, -f2);
            t77yt68.whjgU();
        } catch (Throwable th) {
            ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        uOT3x3828 efpUr = udni3or.efpUr(GzHHoVv(j));
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new Pun4SFwFZ(efpUr, 4));
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.LjzdkTaiR + ", sizeToIntrinsics=" + this.kYyJL6z + ", alignment=" + this.u7AVZt5 + ", alpha=" + this.efpUr + ", colorFilter=" + this.wG8XtF + ')';
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        if (!SVzd8()) {
            return udni3or.VqSO4Lt(i);
        }
        long GzHHoVv = GzHHoVv(WbezOwy.whjgU(0, 0, i, 7));
        return Math.max(uj7tU9.AAWjF6fH(GzHHoVv), udni3or.VqSO4Lt(i));
    }
}
