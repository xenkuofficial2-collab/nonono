package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Qbalv extends o8cH9EtO {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public X2nRp HFMOOd6dn;
    public S5IhT UgSSdblux;
    public final WPeoRG ezDzCv6;
    public final Zrgxi l844Z;
    public boolean pCMOplmOO;
    public final cKY9DFPM ul9uLJUM;

    public Qbalv(WPeoRG wPeoRG) {
        this.ezDzCv6 = wPeoRG;
        cKY9DFPM cky9dfpm = new cKY9DFPM();
        cky9dfpm.whjgU = new long[2];
        this.ul9uLJUM = cky9dfpm;
        this.l844Z = new Zrgxi(2);
        this.ADIKda = true;
        this.AAWjF6fH = true;
    }

    public final void UgSSdblux(long j, V4v3QFHZ v4v3QFHZ) {
        cKY9DFPM cky9dfpm = this.ul9uLJUM;
        if (cky9dfpm.whjgU(j) && v4v3QFHZ.UgSSdblux(this) < 0) {
            cky9dfpm.ezDzCv6(j);
            this.l844Z.l844Z(j);
        }
        vu2EyTO vu2eyto = this.f6rOkeW;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((Qbalv) objArr[i2]).UgSSdblux(j, v4v3QFHZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void ezDzCv6() {
        vu2EyTO vu2eyto = this.f6rOkeW;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((Qbalv) objArr[i2]).ezDzCv6();
        }
        QHaOL qHaOL = this.ezDzCv6;
        ?? r1 = 0;
        while (qHaOL != 0) {
            if (qHaOL instanceof S75vzb) {
                ((S75vzb) qHaOL).jFnKp();
            } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                WPeoRG wPeoRG = qHaOL.kYyJL6z;
                int i3 = 0;
                r1 = r1;
                qHaOL = qHaOL;
                while (wPeoRG != null) {
                    if ((wPeoRG.QVd7WzeM & 16) != 0) {
                        i3++;
                        r1 = r1;
                        if (i3 == 1) {
                            qHaOL = wPeoRG;
                        } else {
                            if (r1 == 0) {
                                r1 = new vu2EyTO(new WPeoRG[16]);
                            }
                            if (qHaOL != 0) {
                                r1.ezDzCv6(qHaOL);
                                qHaOL = 0;
                            }
                            r1.ezDzCv6(wPeoRG);
                        }
                    }
                    wPeoRG = wPeoRG.LyrUgTu;
                    r1 = r1;
                    qHaOL = qHaOL;
                }
                if (i3 == 1) {
                }
            }
            qHaOL = EffectDef_ts0.j8bBm6Bc(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // defpackage.o8cH9EtO
    public final boolean f6rOkeW(Zrgxi zrgxi, HCC68jVF hCC68jVF, JFQRMx jFQRMx, boolean Ads_z) {
        cKY9DFPM cky9dfpm;
        Zrgxi zrgxi2;
        Object obj;
        boolean z2;
        boolean z3;
        X2nRp x2nRp;
        int i;
        int i2;
        boolean Ads_z4;
        int i3;
        boolean z5;
        int i4;
        int i5;
        NwW454 nwW454;
        boolean f6rOkeW = super.f6rOkeW(zrgxi, hCC68jVF, jFQRMx, Ads_z);
        QHaOL qHaOL = this.ezDzCv6;
        boolean z6 = true;
        if (qHaOL.v1apS) {
            ?? r8 = 0;
            while (qHaOL != 0) {
                if (qHaOL instanceof S75vzb) {
                    this.UgSSdblux = EffectDef_ts0.rinpGNjq6((S75vzb) qHaOL, 16);
                } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                    WPeoRG wPeoRG = qHaOL.kYyJL6z;
                    int i6 = 0;
                    qHaOL = qHaOL;
                    r8 = r8;
                    while (wPeoRG != null) {
                        if ((wPeoRG.QVd7WzeM & 16) != 0) {
                            i6++;
                            r8 = r8;
                            if (i6 == 1) {
                                qHaOL = wPeoRG;
                            } else {
                                if (r8 == 0) {
                                    r8 = new vu2EyTO(new WPeoRG[16]);
                                }
                                if (qHaOL != 0) {
                                    r8.ezDzCv6(qHaOL);
                                    qHaOL = 0;
                                }
                                r8.ezDzCv6(wPeoRG);
                            }
                        }
                        wPeoRG = wPeoRG.LyrUgTu;
                        qHaOL = qHaOL;
                        r8 = r8;
                    }
                    if (i6 == 1) {
                    }
                }
                qHaOL = EffectDef_ts0.j8bBm6Bc(r8);
            }
            if (this.UgSSdblux != null) {
                int UgSSdblux = zrgxi.UgSSdblux();
                int i7 = 0;
                while (true) {
                    cky9dfpm = this.ul9uLJUM;
                    zrgxi2 = this.l844Z;
                    if (i7 >= UgSSdblux) {
                        break;
                    }
                    long ezDzCv6 = zrgxi.ezDzCv6(i7);
                    NwW454 nwW4542 = (NwW454) zrgxi.HFMOOd6dn(i7);
                    if (cky9dfpm.whjgU(ezDzCv6)) {
                        boolean z7 = z6;
                        long j = nwW4542.HFMOOd6dn;
                        List list = nwW4542.QVd7WzeM;
                        long j2 = nwW4542.ezDzCv6;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            List list2 = iSrlW8ZYG.ADIKda;
                            Ads_z4 = f6rOkeW;
                            ArrayList arrayList = new ArrayList((list == null ? list2 : list).size());
                            List list3 = list == null ? list2 : list;
                            i3 = UgSSdblux;
                            int size = list3.size();
                            i4 = i7;
                            int Ads_i8 = 0;
                            while (Ads_i8 < size) {
                                List list4 = list3;
                                TecYJ tecYJ = (TecYJ) list3.get(Ads_i8);
                                Zrgxi zrgxi3 = zrgxi2;
                                long j3 = ezDzCv6;
                                long j4 = tecYJ.whjgU;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    nwW454 = nwW4542;
                                    long j5 = tecYJ.f6rOkeW;
                                    i5 = size;
                                    S5IhT s5IhT = this.UgSSdblux;
                                    s5IhT.getClass();
                                    arrayList.add(new TecYJ(j5, s5IhT.soZGydHlB(hCC68jVF, j4), tecYJ.ezDzCv6));
                                } else {
                                    i5 = size;
                                    nwW454 = nwW4542;
                                }
                                Ads_i8++;
                                size = i5;
                                list3 = list4;
                                zrgxi2 = zrgxi3;
                                ezDzCv6 = j3;
                                nwW4542 = nwW454;
                            }
                            Zrgxi zrgxi4 = zrgxi2;
                            long j6 = ezDzCv6;
                            S5IhT s5IhT2 = this.UgSSdblux;
                            s5IhT2.getClass();
                            long soZGydHlB = s5IhT2.soZGydHlB(hCC68jVF, j);
                            S5IhT s5IhT3 = this.UgSSdblux;
                            s5IhT3.getClass();
                            NwW454 nwW4543 = new NwW454(nwW4542.f6rOkeW, nwW4542.whjgU, s5IhT3.soZGydHlB(hCC68jVF, j2), nwW4542.ul9uLJUM, nwW4542.l844Z, nwW4542.UgSSdblux, soZGydHlB, nwW4542.pCMOplmOO, nwW4542.ADIKda, arrayList, nwW4542.AAWjF6fH, nwW4542.ETXmI);
                            NwW454 nwW4544 = nwW4542.wZgCypW;
                            if (nwW4544 == null) {
                                nwW4544 = nwW4542;
                            }
                            nwW4543.wZgCypW = nwW4544;
                            NwW454 nwW4545 = nwW4542.wZgCypW;
                            if (nwW4545 != null) {
                                nwW4542 = nwW4545;
                            }
                            nwW4543.wZgCypW = nwW4542;
                            zrgxi4.ul9uLJUM(j6, nwW4543);
                        } else {
                            Ads_z4 = f6rOkeW;
                            i3 = UgSSdblux;
                            i4 = i7;
                            z5 = z7;
                        }
                    } else {
                        Ads_z4 = f6rOkeW;
                        i3 = UgSSdblux;
                        z5 = z6;
                        i4 = i7;
                    }
                    i7 = i4 + 1;
                    UgSSdblux = i3;
                    z6 = z5;
                    f6rOkeW = Ads_z4;
                }
                boolean z8 = f6rOkeW;
                boolean z9 = z6;
                if (zrgxi2.UgSSdblux() == 0) {
                    cky9dfpm.f6rOkeW = 0;
                    this.f6rOkeW.ADIKda();
                    return z9;
                }
                int UI_i9 = cky9dfpm.f6rOkeW;
                while (true) {
                    UI_i9--;
                    if (-1 >= UI_i9) {
                        break;
                    }
                    long j7 = cky9dfpm.whjgU[UI_i9];
                    if (zrgxi.ADIKda) {
                        int i10 = zrgxi.ETXmI;
                        long[] jArr = zrgxi.AAWjF6fH;
                        Object[] objArr = zrgxi.QVd7WzeM;
                        int i11 = 0;
                        for (int i12 = 0; i12 < i10; i12++) {
                            Object obj2 = objArr[i12];
                            if (obj2 != EffectDef_wUzRf.VqSO4Lt) {
                                if (i12 != i11) {
                                    jArr[i11] = jArr[i12];
                                    objArr[i11] = obj2;
                                    objArr[i12] = null;
                                }
                                i11++;
                            }
                        }
                        zrgxi.ADIKda = false;
                        zrgxi.ETXmI = i11;
                    }
                    if (EffectDef_AzTh91e.AAWjF6fH(zrgxi.ETXmI, j7, zrgxi.AAWjF6fH) < 0 && UI_i9 < (i2 = cky9dfpm.f6rOkeW)) {
                        int i13 = i2 - 1;
                        int i14 = UI_i9;
                        while (i14 < i13) {
                            long[] jArr2 = cky9dfpm.whjgU;
                            int i15 = i14 + 1;
                            jArr2[i14] = jArr2[i15];
                            i14 = i15;
                        }
                        cky9dfpm.f6rOkeW--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(zrgxi2.UgSSdblux());
                int UgSSdblux2 = zrgxi2.UgSSdblux();
                for (int i16 = 0; i16 < UgSSdblux2; i16++) {
                    arrayList2.add(zrgxi2.HFMOOd6dn(i16));
                }
                X2nRp x2nRp2 = new X2nRp(arrayList2, jFQRMx);
                int size2 = arrayList2.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i17);
                    if (jFQRMx.f6rOkeW(((NwW454) obj).f6rOkeW)) {
                        break;
                    }
                    i17++;
                }
                NwW454 nwW4546 = (NwW454) obj;
                if (nwW4546 != null) {
                    boolean z10 = nwW4546.ul9uLJUM;
                    if (Ads_z) {
                        z2 = false;
                        if (!this.ADIKda && (z10 || nwW4546.pCMOplmOO)) {
                            S5IhT s5IhT4 = this.UgSSdblux;
                            s5IhT4.getClass();
                            long j8 = s5IhT4.QVd7WzeM;
                            long j9 = nwW4546.ezDzCv6;
                            float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            int i18 = (int) (j8 >> 32);
                            this.ADIKda = !((intBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z9 : false) | (intBitsToFloat2 < TimelineKeyframeEngine.ezDzCv6 ? z9 : false) | (intBitsToFloat > ((float) i18) ? z9 : false) | (intBitsToFloat < TimelineKeyframeEngine.ezDzCv6 ? z9 : false));
                        }
                    } else {
                        z2 = false;
                        this.ADIKda = false;
                    }
                    boolean z11 = this.ADIKda;
                    boolean z12 = this.pCMOplmOO;
                    if (z11 == z12 || !((i = x2nRp2.l844Z) == 3 || i == 4 || i == 5)) {
                        int i19 = x2nRp2.l844Z;
                        if (i19 == 4 && z12 && !this.AAWjF6fH) {
                            x2nRp2.l844Z = 3;
                        } else if (i19 == 5 && z11 && z10) {
                            x2nRp2.l844Z = 3;
                        }
                    } else {
                        x2nRp2.l844Z = z11 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z8 && x2nRp2.l844Z == 3 && (x2nRp = this.HFMOOd6dn) != null) {
                    ?? r1 = x2nRp.f6rOkeW;
                    int size3 = r1.size();
                    ?? r4 = x2nRp2.f6rOkeW;
                    if (size3 == r4.size()) {
                        int size4 = r4.size();
                        for (?? r5 = z2; r5 < size4; r5++) {
                            if (GXIrryl0.ul9uLJUM(((NwW454) r1.get(r5)).ezDzCv6, ((NwW454) r4.get(r5)).ezDzCv6)) {
                            }
                        }
                        z3 = z2;
                        this.HFMOOd6dn = x2nRp2;
                        return z3;
                    }
                }
                z3 = z9;
                this.HFMOOd6dn = x2nRp2;
                return z3;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r0v3, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r6v10, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean l844Z(JFQRMx jFQRMx, boolean Ads_z) {
        if (this.l844Z.UgSSdblux() == 0) {
            return false;
        }
        QHaOL qHaOL = this.ezDzCv6;
        if (!qHaOL.v1apS) {
            return false;
        }
        X2nRp x2nRp = this.HFMOOd6dn;
        x2nRp.getClass();
        S5IhT s5IhT = this.UgSSdblux;
        s5IhT.getClass();
        long j = s5IhT.QVd7WzeM;
        QHaOL qHaOL2 = qHaOL;
        ?? r7 = 0;
        while (qHaOL2 != 0) {
            if (qHaOL2 instanceof S75vzb) {
                ((S75vzb) qHaOL2).efpUr(x2nRp, gLc475y7.ADIKda, j);
            } else if ((qHaOL2.QVd7WzeM & 16) != 0 && (qHaOL2 instanceof QHaOL)) {
                WPeoRG wPeoRG = qHaOL2.kYyJL6z;
                int i = 0;
                qHaOL2 = qHaOL2;
                r7 = r7;
                while (wPeoRG != null) {
                    if ((wPeoRG.QVd7WzeM & 16) != 0) {
                        i++;
                        r7 = r7;
                        if (i == 1) {
                            qHaOL2 = wPeoRG;
                        } else {
                            if (r7 == 0) {
                                r7 = new vu2EyTO(new WPeoRG[16]);
                            }
                            if (qHaOL2 != 0) {
                                r7.ezDzCv6(qHaOL2);
                                qHaOL2 = 0;
                            }
                            r7.ezDzCv6(wPeoRG);
                        }
                    }
                    wPeoRG = wPeoRG.LyrUgTu;
                    qHaOL2 = qHaOL2;
                    r7 = r7;
                }
                if (i == 1) {
                }
            }
            qHaOL2 = EffectDef_ts0.j8bBm6Bc(r7);
        }
        if (qHaOL.v1apS) {
            vu2EyTO vu2eyto = this.f6rOkeW;
            Object[] objArr = vu2eyto.ADIKda;
            int i2 = vu2eyto.QVd7WzeM;
            for (int i3 = 0; i3 < i2; i3++) {
                Qbalv qbalv = (Qbalv) objArr[i3];
                this.UgSSdblux.getClass();
                qbalv.l844Z(jFQRMx, Ads_z);
            }
        }
        if (qHaOL.v1apS) {
            ?? r13 = 0;
            while (qHaOL != 0) {
                if (qHaOL instanceof S75vzb) {
                    ((S75vzb) qHaOL).efpUr(x2nRp, gLc475y7.AAWjF6fH, j);
                } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                    WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                    int i4 = 0;
                    qHaOL = qHaOL;
                    r13 = r13;
                    while (wPeoRG2 != null) {
                        if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                            i4++;
                            r13 = r13;
                            if (i4 == 1) {
                                qHaOL = wPeoRG2;
                            } else {
                                if (r13 == 0) {
                                    r13 = new vu2EyTO(new WPeoRG[16]);
                                }
                                if (qHaOL != 0) {
                                    r13.ezDzCv6(qHaOL);
                                    qHaOL = 0;
                                }
                                r13.ezDzCv6(wPeoRG2);
                            }
                        }
                        wPeoRG2 = wPeoRG2.LyrUgTu;
                        qHaOL = qHaOL;
                        r13 = r13;
                    }
                    if (i4 == 1) {
                    }
                }
                qHaOL = EffectDef_ts0.j8bBm6Bc(r13);
            }
        }
        return true;
    }

    public final String toString() {
        return "Node(modifierNode=" + this.ezDzCv6 + ", children=" + this.f6rOkeW + ", pointerIds=" + this.ul9uLJUM + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean ul9uLJUM(JFQRMx jFQRMx) {
        Zrgxi zrgxi = this.l844Z;
        boolean Ads_z = false;
        Ads_z = false;
        if (zrgxi.UgSSdblux() != 0) {
            WPeoRG wPeoRG = this.ezDzCv6;
            if (wPeoRG.v1apS) {
                X2nRp x2nRp = this.HFMOOd6dn;
                x2nRp.getClass();
                S5IhT s5IhT = this.UgSSdblux;
                s5IhT.getClass();
                long j = s5IhT.QVd7WzeM;
                QHaOL qHaOL = wPeoRG;
                ?? r8 = 0;
                while (qHaOL != 0) {
                    if (qHaOL instanceof S75vzb) {
                        ((S75vzb) qHaOL).efpUr(x2nRp, gLc475y7.QVd7WzeM, j);
                    } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                        WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                        int i = 0;
                        qHaOL = qHaOL;
                        r8 = r8;
                        while (wPeoRG2 != null) {
                            if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                                i++;
                                r8 = r8;
                                if (i == 1) {
                                    qHaOL = wPeoRG2;
                                } else {
                                    if (r8 == 0) {
                                        r8 = new vu2EyTO(new WPeoRG[16]);
                                    }
                                    if (qHaOL != 0) {
                                        r8.ezDzCv6(qHaOL);
                                        qHaOL = 0;
                                    }
                                    r8.ezDzCv6(wPeoRG2);
                                }
                            }
                            wPeoRG2 = wPeoRG2.LyrUgTu;
                            qHaOL = qHaOL;
                            r8 = r8;
                        }
                        if (i == 1) {
                        }
                    }
                    qHaOL = EffectDef_ts0.j8bBm6Bc(r8);
                }
                if (wPeoRG.v1apS) {
                    vu2EyTO vu2eyto = this.f6rOkeW;
                    Object[] objArr = vu2eyto.ADIKda;
                    int i2 = vu2eyto.QVd7WzeM;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((Qbalv) objArr[i3]).ul9uLJUM(jFQRMx);
                    }
                }
                Ads_z = true;
            }
        }
        whjgU(jFQRMx);
        zrgxi.f6rOkeW();
        this.UgSSdblux = null;
        return Ads_z;
    }

    @Override // defpackage.o8cH9EtO
    public final void whjgU(JFQRMx jFQRMx) {
        super.whjgU(jFQRMx);
        X2nRp x2nRp = this.HFMOOd6dn;
        if (x2nRp == null) {
            return;
        }
        this.pCMOplmOO = this.ADIKda;
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            NwW454 nwW454 = (NwW454) list.get(i);
            boolean Ads_z = nwW454.ul9uLJUM;
            long j = nwW454.f6rOkeW;
            boolean f6rOkeW = jFQRMx.f6rOkeW(j);
            boolean z2 = this.ADIKda;
            if ((!Ads_z && !f6rOkeW) || (!Ads_z && !z2)) {
                this.ul9uLJUM.ezDzCv6(j);
            }
        }
        this.ADIKda = false;
        this.AAWjF6fH = x2nRp.l844Z == 5;
    }
}
