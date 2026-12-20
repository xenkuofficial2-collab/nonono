package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class RIdNLSu implements dLG4I {
    public final /* synthetic */ FfwSpBk AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ RIdNLSu(FfwSpBk ffwSpBk, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ffwSpBk;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        G47j96X g47j96X;
        HCC68jVF ezDzCv6;
        char c;
        long j;
        float f;
        HCC68jVF ezDzCv62;
        HCC68jVF ezDzCv63;
        HCC68jVF ezDzCv64;
        HCC68jVF ezDzCv65;
        int i = this.ADIKda;
        FfwSpBk ffwSpBk = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new tG95z(8, ffwSpBk);
            case 1:
                ffwSpBk.VqSO4Lt();
                return RHta768t.f6rOkeW;
            default:
                HCC68jVF hCC68jVF = (HCC68jVF) obj;
                JA4Hu jA4Hu = ffwSpBk.ul9uLJUM;
                G47j96X g47j96X2 = G47j96X.l844Z;
                if (jA4Hu != null) {
                    if (jA4Hu.K9OlLG) {
                        jA4Hu = null;
                    }
                    if (jA4Hu != null) {
                        fcjID4v fcjid4v = ffwSpBk.whjgU;
                        long j2 = ffwSpBk.yzolvGg().whjgU;
                        int i2 = daAp3zg.ezDzCv6;
                        int rGxYDgGQl = fcjid4v.rGxYDgGQl((int) (j2 >> 32));
                        int rGxYDgGQl2 = ffwSpBk.whjgU.rGxYDgGQl((int) (ffwSpBk.yzolvGg().whjgU & 4294967295L));
                        JA4Hu jA4Hu2 = ffwSpBk.ul9uLJUM;
                        long j3 = 0;
                        long w1oFEcp8 = (jA4Hu2 == null || (ezDzCv65 = jA4Hu2.ezDzCv6()) == null) ? 0L : ezDzCv65.w1oFEcp8(ffwSpBk.QVd7WzeM(true));
                        JA4Hu jA4Hu3 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu3 != null && (ezDzCv64 = jA4Hu3.ezDzCv6()) != null) {
                            j3 = ezDzCv64.w1oFEcp8(ffwSpBk.QVd7WzeM(false));
                        }
                        JA4Hu jA4Hu4 = ffwSpBk.ul9uLJUM;
                        float f2 = TimelineKeyframeEngine.ezDzCv6;
                        if (jA4Hu4 == null || (ezDzCv63 = jA4Hu4.ezDzCv6()) == null) {
                            c = ' ';
                            j = j3;
                            f = 0.0f;
                        } else {
                            c = ' ';
                            j = j3;
                            f = Float.intBitsToFloat((int) (ezDzCv63.w1oFEcp8((Float.floatToRawIntBits(jA4Hu.ul9uLJUM() != null ? r4.f6rOkeW.ezDzCv6(rGxYDgGQl).whjgU : 0.0f) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32)) & 4294967295L));
                        }
                        JA4Hu jA4Hu5 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu5 != null && (ezDzCv62 = jA4Hu5.ezDzCv6()) != null) {
                            f2 = Float.intBitsToFloat((int) (ezDzCv62.w1oFEcp8((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << c) | (Float.floatToRawIntBits(jA4Hu.ul9uLJUM() != null ? r7.f6rOkeW.ezDzCv6(rGxYDgGQl2).whjgU : 0.0f) & 4294967295L)) & 4294967295L));
                        }
                        int i3 = (int) (w1oFEcp8 >> c);
                        int i4 = (int) (j >> c);
                        g47j96X = new G47j96X(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), Math.min(f, f2), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), (jA4Hu.f6rOkeW.HFMOOd6dn.f6rOkeW() * 25.0f) + Math.max(Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)), Float.intBitsToFloat((int) (j & 4294967295L))));
                        JA4Hu jA4Hu6 = ffwSpBk.ul9uLJUM;
                        ezDzCv6 = jA4Hu6 == null ? jA4Hu6.ezDzCv6() : null;
                        if (ezDzCv6 == null) {
                            return (ezDzCv6.ADIKda() && hCC68jVF.ADIKda()) ? PoseTrack_RG1xsfDXV.ezDzCv6(hCC68jVF.HyZdy(Timeline_lEaEuxc.v1apS(ezDzCv6), g47j96X.ul9uLJUM()), g47j96X.ezDzCv6()) : g47j96X2;
                        }
                        DpV6Uo.ul9uLJUM("Required value was null.");
                        Analytics_xd5R7wH.AAWjF6fH();
                        return null;
                    }
                }
                g47j96X = g47j96X2;
                JA4Hu jA4Hu62 = ffwSpBk.ul9uLJUM;
                if (jA4Hu62 == null) {
                }
                if (ezDzCv6 == null) {
                }
                break;
        }
    }
}
