package defpackage;

import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final class n62 implements u62 {
    public final /* synthetic */ p62 ezDzCv6;
    public final int f6rOkeW;
    public final boolean whjgU;

    public /* synthetic */ n62(p62 p62Var, int i, boolean Ads_z) {
        this.ezDzCv6 = p62Var;
        this.f6rOkeW = i;
        this.whjgU = Ads_z;
    }

    @Override // defpackage.u62
    public final void ETXmI() {
        IOException iOException;
        int i = this.f6rOkeW;
        p62 p62Var = this.ezDzCv6;
        yc0 yc0Var = p62Var.YjE2wtb2[i].HFMOOd6dn;
        if (yc0Var != null) {
            throw ((e42) yc0Var.AAWjF6fH);
        }
        int i2 = p62Var.HyZdy == 7 ? 6 : 3;
        UI_un0 un0Var = p62Var.qLct9R1Ik;
        IOException iOException2 = (IOException) un0Var.ETXmI;
        if (iOException2 != null) {
            throw iOException2;
        }
        iVNFQzFR ivnfqzfr = (iVNFQzFR) un0Var.QVd7WzeM;
        if (ivnfqzfr != null && (iOException = ivnfqzfr.QVd7WzeM) != null && ivnfqzfr.ETXmI > i2) {
            throw iOException;
        }
    }

    @Override // defpackage.u62
    public final boolean UgSSdblux() {
        p62 p62Var = this.ezDzCv6;
        m62 m62Var = p62Var.u7AVZt5;
        return !m62Var.ezDzCv6() && p62Var.YjE2wtb2[this.f6rOkeW].wZgCypW(m62Var.f6rOkeW());
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x004a, code lost:
    
        if (r7 == (-1)) goto L27;
     */
    @Override // defpackage.u62
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f6rOkeW(long j) {
        boolean Ads_z;
        int i;
        p62 p62Var = this.ezDzCv6;
        int i2 = this.f6rOkeW;
        m62 m62Var = p62Var.u7AVZt5;
        if (m62Var.ezDzCv6()) {
            return 0;
        }
        p62Var.wZgCypW(i2);
        t62 t62Var = p62Var.YjE2wtb2[i2];
        boolean f6rOkeW = m62Var.f6rOkeW();
        synchronized (t62Var) {
            int i3 = t62Var.qLct9R1Ik;
            int ETXmI = t62Var.ETXmI(i3);
            int i4 = t62Var.qLct9R1Ik;
            int i5 = t62Var.wZgCypW;
            Ads_z = true;
            if ((i4 != i5) && j >= t62Var.yzolvGg[ETXmI]) {
                i = (j <= t62Var.v1apS || !f6rOkeW) ? t62Var.AAWjF6fH(ETXmI, j, i5 - i3, true) : i5 - i3;
            }
            i = 0;
        }
        synchronized (t62Var) {
            if (i >= 0) {
                try {
                    if (t62Var.qLct9R1Ik + i <= t62Var.wZgCypW) {
                        PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
                        t62Var.qLct9R1Ik += i;
                    }
                } finally {
                }
            }
            Ads_z = false;
            PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
            t62Var.qLct9R1Ik += i;
        }
        if (i != 0) {
            return i;
        }
        p62Var.VqSO4Lt(i2);
        return 0;
    }

    @Override // defpackage.u62
    public final int l844Z() {
        return this.whjgU ? 4 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0116, code lost:
    
        if (r1 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c9, code lost:
    
        if (r5.u7AVZt5 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00cb, code lost:
    
        if (r16 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ce, code lost:
    
        r4 = r5.wG8XtF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d0, code lost:
    
        if (r4 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d2, code lost:
    
        if (r7 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d6, code lost:
    
        if (r4 == r5.UgSSdblux) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00d8, code lost:
    
        r5.ADIKda(r4, EffectDef_r20);
     */
    @Override // defpackage.u62
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(ax1 ax1Var, xs1 xs1Var, int i) {
        boolean Ads_z;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        int i4;
        p62 p62Var = this.ezDzCv6;
        int i5 = this.f6rOkeW;
        m62 m62Var = p62Var.u7AVZt5;
        if (m62Var.ezDzCv6()) {
            return -3;
        }
        p62Var.wZgCypW(i5);
        t62 t62Var = p62Var.YjE2wtb2[i5];
        boolean f6rOkeW = m62Var.f6rOkeW();
        t62Var.getClass();
        boolean Ads_z4 = (i & 2) != 0;
        Graphics_dVNAZ1rfE dvnaz1rfe = t62Var.whjgU;
        synchronized (t62Var) {
            try {
                int i6 = t62Var.K9OlLG;
                int i7 = t62Var.qLct9R1Ik;
                int Ads_i8 = i6 + i7;
                int UI_i9 = t62Var.LjzdkTaiR;
                if (UI_i9 == -1 || Ads_i8 < UI_i9) {
                    Ads_z = true;
                    z2 = false;
                } else {
                    Ads_z = true;
                    z2 = true;
                }
                i2 = -4;
                if (i7 != t62Var.wZgCypW ? Ads_z : false) {
                    if (!((UI_i9 != -1 || (i4 = t62Var.kYyJL6z) == -1 || i6 + i7 < i4) ? false : Ads_z) && !z2) {
                        i42 i42Var = ((s62) t62Var.ezDzCv6.lfEweIeJ(Ads_i8)).f6rOkeW;
                        if (!Ads_z4 && i42Var == t62Var.UgSSdblux) {
                            int ETXmI = t62Var.ETXmI(t62Var.qLct9R1Ik);
                            if (t62Var.HFMOOd6dn != null) {
                                int i10 = t62Var.ETXmI[ETXmI];
                                z3 = false;
                            } else {
                                z3 = Ads_z;
                            }
                            if (z3) {
                                int i11 = t62Var.ETXmI[ETXmI];
                                xs1Var.f6rOkeW = i11;
                                if (t62Var.qLct9R1Ik == t62Var.wZgCypW - 1 && (f6rOkeW || t62Var.u7AVZt5)) {
                                    xs1Var.f6rOkeW = 536870912 | i11;
                                }
                                xs1Var.l844Z = t62Var.yzolvGg[ETXmI];
                                dvnaz1rfe.QVd7WzeM = t62Var.QVd7WzeM[ETXmI];
                                dvnaz1rfe.AAWjF6fH = t62Var.AAWjF6fH[ETXmI];
                                dvnaz1rfe.ETXmI = t62Var.LyrUgTu[ETXmI];
                                i3 = -4;
                            }
                            i3 = -3;
                        }
                        t62Var.ADIKda(i42Var, ax1Var);
                        i3 = -5;
                    }
                }
                xs1Var.f6rOkeW = 4;
                xs1Var.l844Z = Long.MIN_VALUE;
                i3 = -4;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 != -4) {
            i2 = i3;
        } else if (!xs1Var.ezDzCv6(4)) {
            int i12 = i & 1;
            if ((i & 4) == 0) {
                MediaCodec_rgehlSVK rgehlsvk = t62Var.f6rOkeW;
                if (i12 != 0) {
                    MediaCodec_rgehlSVK.ul9uLJUM((uJBfz2bD) rgehlsvk.l844Z, xs1Var, dvnaz1rfe, (xi0) rgehlsvk.ezDzCv6);
                } else {
                    rgehlsvk.l844Z = MediaCodec_rgehlSVK.ul9uLJUM((uJBfz2bD) rgehlsvk.l844Z, xs1Var, dvnaz1rfe, (xi0) rgehlsvk.ezDzCv6);
                    t62Var.qLct9R1Ik++;
                }
            }
        }
        if (i2 == -3) {
            p62Var.VqSO4Lt(i5);
        }
        return i2;
    }
}
