package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class xfhvHLAM {
    public boolean ezDzCv6;
    public final HCC68jVF f6rOkeW;
    public boolean l844Z;
    public boolean ul9uLJUM;
    public boolean whjgU;
    public final V4v3QFHZ UgSSdblux = new V4v3QFHZ();
    public final o8cH9EtO HFMOOd6dn = new o8cH9EtO();
    public final Jj0Ta0fwS pCMOplmOO = new Jj0Ta0fwS(10);

    public xfhvHLAM(HCC68jVF hCC68jVF) {
        this.f6rOkeW = hCC68jVF;
    }

    public final void ezDzCv6() {
        if (this.whjgU) {
            this.ezDzCv6 = true;
            return;
        }
        o8cH9EtO o8ch9eto = this.HFMOOd6dn;
        vu2EyTO vu2eyto = o8ch9eto.f6rOkeW;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((Qbalv) objArr[i2]).ezDzCv6();
        }
        if (this.ul9uLJUM) {
            this.ul9uLJUM = true;
        } else {
            o8ch9eto.f6rOkeW.ADIKda();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    public final void f6rOkeW(long j, List list, boolean Ads_z) {
        long[] jArr;
        int i;
        Qbalv qbalv;
        Qbalv qbalv2;
        Jj0Ta0fwS jj0Ta0fwS = this.pCMOplmOO;
        jj0Ta0fwS.f6rOkeW();
        int size = list.size();
        o8cH9EtO o8ch9eto = this.HFMOOd6dn;
        o8cH9EtO o8ch9eto2 = o8ch9eto;
        boolean z2 = true;
        for (int i2 = 0; i2 < size; i2++) {
            WPeoRG wPeoRG = (WPeoRG) list.get(i2);
            if (wPeoRG.v1apS) {
                wPeoRG.O6GpiiET = new Ws0Rd(this, 6, wPeoRG);
                if (z2) {
                    vu2EyTO vu2eyto = o8ch9eto2.f6rOkeW;
                    ?? r14 = vu2eyto.ADIKda;
                    int i3 = vu2eyto.QVd7WzeM;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            qbalv2 = 0;
                            break;
                        }
                        qbalv2 = r14[i4];
                        if (EffectDef_kpF3wsvz.efpUr(((Qbalv) qbalv2).ezDzCv6, wPeoRG)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    qbalv = qbalv2;
                    if (qbalv != null) {
                        qbalv.ADIKda = true;
                        qbalv.ul9uLJUM.f6rOkeW(j);
                        Object ul9uLJUM = jj0Ta0fwS.ul9uLJUM(j);
                        if (ul9uLJUM == null) {
                            ul9uLJUM = new V4v3QFHZ();
                            jj0Ta0fwS.HFMOOd6dn(j, ul9uLJUM);
                        }
                        ((V4v3QFHZ) ul9uLJUM).f6rOkeW(qbalv);
                        o8ch9eto2 = qbalv;
                    } else {
                        z2 = false;
                    }
                }
                qbalv = new Qbalv(wPeoRG);
                qbalv.ul9uLJUM.f6rOkeW(j);
                Object ul9uLJUM2 = jj0Ta0fwS.ul9uLJUM(j);
                if (ul9uLJUM2 == null) {
                    ul9uLJUM2 = new V4v3QFHZ();
                    jj0Ta0fwS.HFMOOd6dn(j, ul9uLJUM2);
                }
                ((V4v3QFHZ) ul9uLJUM2).f6rOkeW(qbalv);
                o8ch9eto2.f6rOkeW.ezDzCv6(qbalv);
                o8ch9eto2 = qbalv;
            }
        }
        if (!Ads_z) {
            return;
        }
        long[] jArr2 = jj0Ta0fwS.whjgU;
        Object[] objArr = jj0Ta0fwS.ezDzCv6;
        long[] jArr3 = jj0Ta0fwS.f6rOkeW;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j2 = jArr3[i5];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int Ads_i8 = 0;
                while (Ads_i8 < i7) {
                    if ((255 & j2) < 128) {
                        int UI_i9 = (i5 << 3) + Ads_i8;
                        long j3 = jArr2[UI_i9];
                        V4v3QFHZ v4v3QFHZ = (V4v3QFHZ) objArr[UI_i9];
                        vu2EyTO vu2eyto2 = o8ch9eto.f6rOkeW;
                        Object[] objArr2 = vu2eyto2.ADIKda;
                        int i10 = vu2eyto2.QVd7WzeM;
                        i = i6;
                        int i11 = 0;
                        while (i11 < i10) {
                            ((Qbalv) objArr2[i11]).UgSSdblux(j3, v4v3QFHZ);
                            i11++;
                            jArr2 = jArr2;
                        }
                    } else {
                        i = i6;
                    }
                    j2 >>= i;
                    Ads_i8++;
                    i6 = i;
                    jArr2 = jArr2;
                }
                jArr = jArr2;
                if (i7 != i6) {
                    return;
                }
            } else {
                jArr = jArr2;
            }
            if (i5 == length) {
                return;
            }
            i5++;
            jArr2 = jArr;
        }
    }

    public final void ul9uLJUM(WPeoRG wPeoRG) {
        if (this.whjgU) {
            this.l844Z = true;
            this.UgSSdblux.f6rOkeW(wPeoRG);
            return;
        }
        o8cH9EtO o8ch9eto = this.HFMOOd6dn;
        V4v3QFHZ v4v3QFHZ = o8ch9eto.whjgU;
        v4v3QFHZ.ezDzCv6();
        v4v3QFHZ.f6rOkeW(o8ch9eto);
        while (v4v3QFHZ.pCMOplmOO()) {
            o8cH9EtO o8ch9eto2 = (o8cH9EtO) v4v3QFHZ.AAWjF6fH(v4v3QFHZ.whjgU - 1);
            int i = 0;
            while (true) {
                vu2EyTO vu2eyto = o8ch9eto2.f6rOkeW;
                if (i < vu2eyto.QVd7WzeM) {
                    Qbalv qbalv = (Qbalv) vu2eyto.ADIKda[i];
                    if (EffectDef_kpF3wsvz.efpUr(qbalv.ezDzCv6, wPeoRG)) {
                        o8ch9eto2.f6rOkeW.ETXmI(qbalv);
                        qbalv.ezDzCv6();
                    } else {
                        v4v3QFHZ.f6rOkeW(qbalv);
                        i++;
                    }
                }
            }
        }
    }

    public final boolean whjgU(JFQRMx jFQRMx, boolean Ads_z) {
        Zrgxi zrgxi = (Zrgxi) jFQRMx.QVd7WzeM;
        HCC68jVF hCC68jVF = this.f6rOkeW;
        o8cH9EtO o8ch9eto = this.HFMOOd6dn;
        boolean f6rOkeW = o8ch9eto.f6rOkeW(zrgxi, hCC68jVF, jFQRMx, Ads_z);
        vu2EyTO vu2eyto = o8ch9eto.f6rOkeW;
        if (!f6rOkeW) {
            return false;
        }
        boolean z2 = true;
        this.whjgU = true;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((Qbalv) objArr[i2]).l844Z(jFQRMx, Ads_z) || z3;
        }
        Object[] objArr2 = vu2eyto.ADIKda;
        int i3 = vu2eyto.QVd7WzeM;
        boolean Ads_z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            Ads_z4 = ((Qbalv) objArr2[i4]).ul9uLJUM(jFQRMx) || Ads_z4;
        }
        o8ch9eto.whjgU(jFQRMx);
        if (!Ads_z4 && !z3) {
            z2 = false;
        }
        this.whjgU = false;
        if (this.l844Z) {
            this.l844Z = false;
            V4v3QFHZ v4v3QFHZ = this.UgSSdblux;
            int i5 = v4v3QFHZ.whjgU;
            for (int i6 = 0; i6 < i5; i6++) {
                ul9uLJUM((WPeoRG) v4v3QFHZ.l844Z(i6));
            }
            v4v3QFHZ.ezDzCv6();
        }
        if (this.ezDzCv6) {
            this.ezDzCv6 = false;
            ezDzCv6();
        }
        if (this.ul9uLJUM) {
            this.ul9uLJUM = false;
            o8ch9eto.f6rOkeW.ADIKda();
        }
        return z2;
    }
}
