package defpackage;

/* loaded from: classes.dex */
public final class PgWMtC extends WPeoRG implements eMW3Cfj, zDXvvp {
    public m2OfPOg7 LjzdkTaiR;
    public boolean YjE2wtb2;
    public final PoseTrack_J2kBrMUc2 kYyJL6z;
    public Pis48 nccOKIk2y;
    public boolean rDKpR1;
    public boolean u7AVZt5;
    public boolean wDcZsq;
    public HCC68jVF wG8XtF;
    public final g6 efpUr = new g6(3);
    public long JDp16 = 0;

    public PgWMtC(m2OfPOg7 m2ofpog7, PoseTrack_J2kBrMUc2 j2kBrMUc2, boolean Ads_z, Pis48 pis48) {
        this.LjzdkTaiR = m2ofpog7;
        this.kYyJL6z = j2kBrMUc2;
        this.u7AVZt5 = Ads_z;
        this.nccOKIk2y = pis48;
    }

    public static final float SVzd8(PgWMtC pgWMtC, Pis48 pis48) {
        float f;
        G47j96X g47j96X;
        int compare;
        if (YycEtMW9G.f6rOkeW(pgWMtC.JDp16, 0L)) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        vu2EyTO vu2eyto = (vu2EyTO) pgWMtC.efpUr.AAWjF6fH;
        int i = vu2eyto.QVd7WzeM - 1;
        Object[] objArr = vu2eyto.ADIKda;
        if (i < objArr.length) {
            g47j96X = null;
            while (true) {
                if (i < 0) {
                    f = TimelineKeyframeEngine.ezDzCv6;
                    break;
                }
                G47j96X g47j96X2 = (G47j96X) ((uwbHlO) objArr[i]).f6rOkeW.f6rOkeW();
                if (g47j96X2 != null) {
                    long ezDzCv6 = g47j96X2.ezDzCv6();
                    long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(pgWMtC.JDp16);
                    f = TimelineKeyframeEngine.ezDzCv6;
                    int ordinal = pgWMtC.LjzdkTaiR.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(Float.intBitsToFloat((int) (ezDzCv6 & 4294967295L)), Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)));
                    } else {
                        if (ordinal != 1) {
                            Analytics_hLre3N.ADIKda();
                            return TimelineKeyframeEngine.ezDzCv6;
                        }
                        compare = Float.compare(Float.intBitsToFloat((int) (ezDzCv6 >> 32)), Float.intBitsToFloat((int) (w1oFEcp8 >> 32)));
                    }
                    if (compare <= 0) {
                        g47j96X = g47j96X2;
                    } else if (g47j96X == null) {
                        g47j96X = g47j96X2;
                    }
                }
                i--;
            }
        } else {
            f = TimelineKeyframeEngine.ezDzCv6;
            g47j96X = null;
        }
        if (g47j96X == null) {
            G47j96X tDwmhV29 = pgWMtC.YjE2wtb2 ? pgWMtC.tDwmhV29() : null;
            if (tDwmhV29 == null) {
                return f;
            }
            g47j96X = tDwmhV29;
        }
        long w1oFEcp82 = EffectDef_VVuLd.w1oFEcp8(pgWMtC.JDp16);
        int ordinal2 = pgWMtC.LjzdkTaiR.ordinal();
        if (ordinal2 == 0) {
            float f2 = g47j96X.whjgU;
            return pis48.f6rOkeW(f2, g47j96X.ul9uLJUM - f2, Float.intBitsToFloat((int) (w1oFEcp82 & 4294967295L)));
        }
        if (ordinal2 == 1) {
            float f3 = g47j96X.f6rOkeW;
            return pis48.f6rOkeW(f3, g47j96X.ezDzCv6 - f3, Float.intBitsToFloat((int) (w1oFEcp82 >> 32)));
        }
        Analytics_hLre3N.ADIKda();
        return f;
    }

    public final void GzHHoVv() {
        Pis48 pis48 = this.nccOKIk2y;
        if (pis48 == null) {
            pis48 = (Pis48) GLRender_Nah0nt.u7AVZt5(this, HyRUnH.f6rOkeW);
        }
        Pis48 pis482 = pis48;
        if (this.rDKpR1) {
            DpV6Uo.ezDzCv6("launchAnimation called when previous animation was running");
        }
        Pis48 pis483 = this.nccOKIk2y;
        if (pis483 == null) {
            pis483 = (Pis48) GLRender_Nah0nt.u7AVZt5(this, HyRUnH.f6rOkeW);
        }
        pis483.getClass();
        Pis48.f6rOkeW.getClass();
        Hf7UDa hf7UDa = new Hf7UDa(oCFP8JDZL.whjgU);
        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, Pi26iq7t.ETXmI, new S0zrp61M(this, hf7UDa, pis482, null, 3), 1);
    }

    public final boolean MknLd6D(G47j96X g47j96X, long j) {
        long VyNX2 = VyNX2(g47j96X, j);
        return Math.abs(Float.intBitsToFloat((int) (VyNX2 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (VyNX2 & 4294967295L))) <= 0.5f;
    }

    public final long VyNX2(G47j96X g47j96X, long j) {
        long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(j);
        int ordinal = this.LjzdkTaiR.ordinal();
        if (ordinal == 0) {
            Pis48 pis48 = this.nccOKIk2y;
            if (pis48 == null) {
                pis48 = (Pis48) GLRender_Nah0nt.u7AVZt5(this, HyRUnH.f6rOkeW);
            }
            float f = g47j96X.whjgU;
            float f6rOkeW = pis48.f6rOkeW(f, g47j96X.ul9uLJUM - f, Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)));
            return (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f6rOkeW) & 4294967295L);
        }
        if (ordinal != 1) {
            Analytics_hLre3N.ADIKda();
            return 0L;
        }
        Pis48 pis482 = this.nccOKIk2y;
        if (pis482 == null) {
            pis482 = (Pis48) GLRender_Nah0nt.u7AVZt5(this, HyRUnH.f6rOkeW);
        }
        float f2 = g47j96X.f6rOkeW;
        return (Float.floatToRawIntBits(pis482.f6rOkeW(f2, g47j96X.ezDzCv6 - f2, Float.intBitsToFloat((int) (w1oFEcp8 >> 32)))) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    @Override // defpackage.zDXvvp
    public final void rj2oTU(long j) {
        int rDKpR1;
        G47j96X tDwmhV29;
        long j2 = this.JDp16;
        this.JDp16 = j;
        int ordinal = this.LjzdkTaiR.ordinal();
        if (ordinal == 0) {
            rDKpR1 = EffectDef_kpF3wsvz.rDKpR1((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (ordinal != 1) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            rDKpR1 = EffectDef_kpF3wsvz.rDKpR1((int) (j >> 32), (int) (j2 >> 32));
        }
        if (rDKpR1 >= 0 || this.rDKpR1 || this.YjE2wtb2 || (tDwmhV29 = tDwmhV29()) == null || !MknLd6D(tDwmhV29, j2)) {
            return;
        }
        this.wDcZsq = true;
    }

    public final G47j96X tDwmhV29() {
        if (this.v1apS) {
            S5IhT oi1me3gJ = EffectDef_ts0.oi1me3gJ(this);
            HCC68jVF hCC68jVF = this.wG8XtF;
            if (hCC68jVF != null) {
                if (!hCC68jVF.ADIKda()) {
                    hCC68jVF = null;
                }
                if (hCC68jVF != null) {
                    return oi1me3gJ.NypfFTf(hCC68jVF, false);
                }
            }
        }
        return null;
    }
}
