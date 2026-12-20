package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_iCb8AHiE extends WPeoRG implements iYGErAw52 {
    public float LjzdkTaiR;

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.LjzdkTaiR) : udni3or.ezDzCv6(i);
    }

    public final long GzHHoVv(long j, boolean Ads_z) {
        int AAWjF6fH = uj7tU9.AAWjF6fH(j);
        int round = Math.round(AAWjF6fH / this.LjzdkTaiR);
        if (round <= 0) {
            return 0L;
        }
        if (!Ads_z || MediaCodec_X5PRUel.ADIKda(j, AAWjF6fH, round)) {
            return (AAWjF6fH << 32) | (round & 4294967295L);
        }
        return 0L;
    }

    public final long MknLd6D(long j, boolean Ads_z) {
        int ADIKda = uj7tU9.ADIKda(j);
        int round = Math.round(ADIKda * this.LjzdkTaiR);
        if (round <= 0) {
            return 0L;
        }
        if (!Ads_z || MediaCodec_X5PRUel.ADIKda(j, round, ADIKda)) {
            return (round << 32) | (ADIKda & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.LjzdkTaiR) : udni3or.ABtCvv(i);
    }

    public final long SVzd8(long j, boolean Ads_z) {
        int round;
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        if (HFMOOd6dn == Integer.MAX_VALUE || (round = Math.round(HFMOOd6dn * this.LjzdkTaiR)) <= 0) {
            return 0L;
        }
        if (!Ads_z || MediaCodec_X5PRUel.ADIKda(j, round, HFMOOd6dn)) {
            return (round << 32) | (HFMOOd6dn & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.LjzdkTaiR) : udni3or.qLct9R1Ik(i);
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        long tDwmhV29 = tDwmhV29(j, true);
        if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
            tDwmhV29 = SVzd8(j, true);
            if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                tDwmhV29 = GzHHoVv(j, true);
                if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                    tDwmhV29 = MknLd6D(j, true);
                    if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                        tDwmhV29 = tDwmhV29(j, false);
                        if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                            tDwmhV29 = SVzd8(j, false);
                            if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                                tDwmhV29 = GzHHoVv(j, false);
                                if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                                    tDwmhV29 = MknLd6D(j, false);
                                    if (YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
                                        tDwmhV29 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!YycEtMW9G.f6rOkeW(tDwmhV29, 0L)) {
            int i = (int) (tDwmhV29 >> 32);
            int i2 = (int) (4294967295L & tDwmhV29);
            if (!((i >= 0) & (i2 >= 0))) {
                Fdx0M1wO.f6rOkeW("width and height must be >= 0");
            }
            j = WbezOwy.pCMOplmOO(i, i, i2, i2);
        }
        uOT3x3828 efpUr = udni3or.efpUr(j);
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new KkLmx(efpUr, 0));
    }

    public final long tDwmhV29(long j, boolean Ads_z) {
        int round;
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        if (pCMOplmOO == Integer.MAX_VALUE || (round = Math.round(pCMOplmOO / this.LjzdkTaiR)) <= 0) {
            return 0L;
        }
        if (!Ads_z || MediaCodec_X5PRUel.ADIKda(j, pCMOplmOO, round)) {
            return (pCMOplmOO << 32) | (round & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.LjzdkTaiR) : udni3or.VqSO4Lt(i);
    }
}
