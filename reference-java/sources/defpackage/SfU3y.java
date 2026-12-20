package defpackage;

/* loaded from: classes.dex */
public final class SfU3y implements HCC68jVF {
    public final ECyBJ4 ADIKda;

    public SfU3y(ECyBJ4 eCyBJ4) {
        this.ADIKda = eCyBJ4;
    }

    @Override // defpackage.HCC68jVF
    public final boolean ADIKda() {
        return this.ADIKda.LjzdkTaiR.VlVBNV4cW().v1apS;
    }

    @Override // defpackage.HCC68jVF
    public final void ETXmI(float[] fArr) {
        this.ADIKda.LjzdkTaiR.ETXmI(fArr);
    }

    @Override // defpackage.HCC68jVF
    public final long HyZdy(HCC68jVF hCC68jVF, long j) {
        return whjgU(hCC68jVF, j);
    }

    @Override // defpackage.HCC68jVF
    public final long K9OlLG() {
        ECyBJ4 eCyBJ4 = this.ADIKda;
        return (eCyBJ4.ADIKda << 32) | (eCyBJ4.AAWjF6fH & 4294967295L);
    }

    @Override // defpackage.HCC68jVF
    public final G47j96X NypfFTf(HCC68jVF hCC68jVF, boolean Ads_z) {
        return this.ADIKda.LjzdkTaiR.NypfFTf(hCC68jVF, Ads_z);
    }

    @Override // defpackage.HCC68jVF
    public final long YjE2wtb2(long j) {
        return GXIrryl0.pCMOplmOO(this.ADIKda.LjzdkTaiR.YjE2wtb2(j), f6rOkeW());
    }

    public final long f6rOkeW() {
        ECyBJ4 eCyBJ4 = this.ADIKda;
        ECyBJ4 nxY6Wnl = EffectDef_yk.nxY6Wnl(eCyBJ4);
        return GXIrryl0.HFMOOd6dn(whjgU(nxY6Wnl.nccOKIk2y, 0L), eCyBJ4.LjzdkTaiR.soZGydHlB(nxY6Wnl.LjzdkTaiR, 0L));
    }

    @Override // defpackage.HCC68jVF
    public final HCC68jVF lfEweIeJ() {
        ECyBJ4 yAWRFT8N;
        if (!ADIKda()) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        S5IhT s5IhT = ((S5IhT) this.ADIKda.LjzdkTaiR.LjzdkTaiR.HyZdy.yzolvGg).u7AVZt5;
        if (s5IhT == null || (yAWRFT8N = s5IhT.yAWRFT8N()) == null) {
            return null;
        }
        return yAWRFT8N.nccOKIk2y;
    }

    @Override // defpackage.HCC68jVF
    public final long rj2oTU(long j) {
        return this.ADIKda.LjzdkTaiR.rj2oTU(GXIrryl0.pCMOplmOO(0L, f6rOkeW()));
    }

    @Override // defpackage.HCC68jVF
    public final long udFZ2CUi(long j) {
        return GXIrryl0.pCMOplmOO(this.ADIKda.LjzdkTaiR.udFZ2CUi(j), f6rOkeW());
    }

    @Override // defpackage.HCC68jVF
    public final long ul9uLJUM(long j) {
        return this.ADIKda.LjzdkTaiR.ul9uLJUM(GXIrryl0.pCMOplmOO(j, f6rOkeW()));
    }

    @Override // defpackage.HCC68jVF
    public final long w1oFEcp8(long j) {
        return this.ADIKda.LjzdkTaiR.w1oFEcp8(GXIrryl0.pCMOplmOO(j, f6rOkeW()));
    }

    @Override // defpackage.HCC68jVF
    public final void wZgCypW(HCC68jVF hCC68jVF, float[] fArr) {
        this.ADIKda.LjzdkTaiR.wZgCypW(hCC68jVF, fArr);
    }

    public final long whjgU(HCC68jVF hCC68jVF, long j) {
        boolean Ads_z = hCC68jVF instanceof SfU3y;
        ECyBJ4 eCyBJ4 = this.ADIKda;
        if (!Ads_z) {
            ECyBJ4 nxY6Wnl = EffectDef_yk.nxY6Wnl(eCyBJ4);
            S5IhT s5IhT = nxY6Wnl.LjzdkTaiR;
            long whjgU = whjgU(nxY6Wnl.nccOKIk2y, j);
            float f = (int) (nxY6Wnl.kYyJL6z & 4294967295L);
            long HFMOOd6dn = GXIrryl0.HFMOOd6dn(whjgU, (4294967295L & Float.floatToRawIntBits(f)) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
            if (!s5IhT.VlVBNV4cW().v1apS) {
                C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
            }
            s5IhT.JN3AEsbZ();
            S5IhT s5IhT2 = s5IhT.u7AVZt5;
            if (s5IhT2 != null) {
                s5IhT = s5IhT2;
            }
            return GXIrryl0.pCMOplmOO(HFMOOd6dn, s5IhT.soZGydHlB(hCC68jVF, 0L));
        }
        ECyBJ4 eCyBJ42 = ((SfU3y) hCC68jVF).ADIKda;
        S5IhT s5IhT3 = eCyBJ42.LjzdkTaiR;
        s5IhT3.JN3AEsbZ();
        ECyBJ4 yAWRFT8N = eCyBJ4.LjzdkTaiR.VyNX2(s5IhT3).yAWRFT8N();
        if (yAWRFT8N != null) {
            long whjgU2 = Lk9JHt1hY.whjgU(Lk9JHt1hY.ezDzCv6(eCyBJ42.SVzd8(yAWRFT8N, false), EffectDef_AzTh91e.EdgpIq(j)), eCyBJ4.SVzd8(yAWRFT8N, false));
            return (Float.floatToRawIntBits((int) (whjgU2 >> 32)) << 32) | (Float.floatToRawIntBits((int) (whjgU2 & 4294967295L)) & 4294967295L);
        }
        ECyBJ4 nxY6Wnl2 = EffectDef_yk.nxY6Wnl(eCyBJ42);
        long ezDzCv6 = Lk9JHt1hY.ezDzCv6(Lk9JHt1hY.ezDzCv6(eCyBJ42.SVzd8(nxY6Wnl2, false), nxY6Wnl2.kYyJL6z), EffectDef_AzTh91e.EdgpIq(j));
        ECyBJ4 nxY6Wnl3 = EffectDef_yk.nxY6Wnl(eCyBJ4);
        long whjgU3 = Lk9JHt1hY.whjgU(ezDzCv6, Lk9JHt1hY.ezDzCv6(eCyBJ4.SVzd8(nxY6Wnl3, false), nxY6Wnl3.kYyJL6z));
        long floatToRawIntBits = Float.floatToRawIntBits((int) (whjgU3 >> 32));
        long floatToRawIntBits2 = Float.floatToRawIntBits((int) (whjgU3 & 4294967295L)) & 4294967295L;
        S5IhT s5IhT4 = nxY6Wnl3.LjzdkTaiR.u7AVZt5;
        s5IhT4.getClass();
        S5IhT s5IhT5 = nxY6Wnl2.LjzdkTaiR.u7AVZt5;
        s5IhT5.getClass();
        return s5IhT4.soZGydHlB(s5IhT5, floatToRawIntBits2 | (floatToRawIntBits << 32));
    }
}
