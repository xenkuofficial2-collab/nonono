package defpackage;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PoseTrack_ZdhyOTyW9 {
    public static final gAiD2uB AAWjF6fH;
    public static List ADIKda;
    public static final WorkMgr_w0 HFMOOd6dn;
    public static final LIeL0w QVd7WzeM;
    public static final Graphics_Hew5naon UgSSdblux;
    public static long l844Z;
    public static List pCMOplmOO;
    public static w4hUodR9v ul9uLJUM;
    public static final nPYtsYGf f6rOkeW = new nPYtsYGf(2);
    public static final GLRender_lv1 whjgU = new GLRender_lv1(24, (byte) 0);
    public static final Object ezDzCv6 = new Object();

    /* JADX WARN: Type inference failed for: r3v2, types: [int[], java.Ads_io.Serializable] */
    static {
        char c = 0;
        w4hUodR9v w4huodr9v = w4hUodR9v.yzolvGg;
        ul9uLJUM = w4huodr9v;
        l844Z = 2L;
        Graphics_Hew5naon hew5naon = new Graphics_Hew5naon();
        hew5naon.QVd7WzeM = new long[16];
        hew5naon.ETXmI = new int[16];
        ?? r3 = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            r3[i] = i2;
            i = i2;
        }
        hew5naon.yzolvGg = r3;
        UgSSdblux = hew5naon;
        WorkMgr_w0 w0Var = new WorkMgr_w0(c, 14);
        w0Var.QVd7WzeM = new int[16];
        w0Var.ETXmI = new LFZQT[16];
        HFMOOd6dn = w0Var;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        pCMOplmOO = isrlw8zyg;
        ADIKda = isrlw8zyg;
        long j = l844Z;
        l844Z = 1 + j;
        gAiD2uB gaid2ub = new gAiD2uB(j, w4huodr9v, null, new KdoVZ(29));
        ul9uLJUM = ul9uLJUM.yzolvGg(gaid2ub.whjgU);
        AAWjF6fH = gaid2ub;
        QVd7WzeM = new LIeL0w(0);
    }

    public static final ImoO6 AAWjF6fH(ImoO6 imoO6, pXEiAqk pxeiaqk) {
        ImoO6 rj2oTU;
        ImoO6 rj2oTU2 = rj2oTU(imoO6, pxeiaqk.HFMOOd6dn(), pxeiaqk.ul9uLJUM());
        if (rj2oTU2 != null) {
            return rj2oTU2;
        }
        synchronized (ezDzCv6) {
            rj2oTU = rj2oTU(imoO6, pxeiaqk.HFMOOd6dn(), pxeiaqk.ul9uLJUM());
        }
        if (rj2oTU != null) {
            return rj2oTU;
        }
        qLct9R1Ik();
        throw null;
    }

    public static final ImoO6 ADIKda(ImoO6 imoO6) {
        ImoO6 rj2oTU;
        pXEiAqk QVd7WzeM2 = QVd7WzeM();
        ImoO6 rj2oTU2 = rj2oTU(imoO6, QVd7WzeM2.HFMOOd6dn(), QVd7WzeM2.ul9uLJUM());
        if (rj2oTU2 != null) {
            return rj2oTU2;
        }
        synchronized (ezDzCv6) {
            pXEiAqk QVd7WzeM3 = QVd7WzeM();
            rj2oTU = rj2oTU(imoO6, QVd7WzeM3.HFMOOd6dn(), QVd7WzeM3.ul9uLJUM());
        }
        if (rj2oTU != null) {
            return rj2oTU;
        }
        qLct9R1Ik();
        throw null;
    }

    public static final dLG4I ETXmI(dLG4I dlg4i, dLG4I dlg4i2, boolean Ads_z) {
        if (!Ads_z) {
            dlg4i2 = null;
        }
        return (dlg4i == null || dlg4i2 == null || dlg4i == dlg4i2) ? dlg4i == null ? dlg4i2 : dlg4i : new TQlw2bve4(dlg4i, dlg4i2, 1);
    }

    public static final void HFMOOd6dn() {
        WorkMgr_w0 w0Var = HFMOOd6dn;
        int i = w0Var.AAWjF6fH;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            LFZQT lfzqt = ((LFZQT[]) w0Var.ETXmI)[i2];
            Object obj = lfzqt != null ? lfzqt.get() : null;
            if (obj != null && K9OlLG((SyU8I) obj)) {
                if (i3 != i2) {
                    ((LFZQT[]) w0Var.ETXmI)[i3] = lfzqt;
                    int[] iArr = (int[]) w0Var.QVd7WzeM;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            ((LFZQT[]) w0Var.ETXmI)[i4] = null;
            ((int[]) w0Var.QVd7WzeM)[i4] = 0;
        }
        if (i3 != i) {
            w0Var.AAWjF6fH = i3;
        }
    }

    public static final boolean K9OlLG(SyU8I syU8I) {
        ImoO6 imoO6;
        long j = l844Z;
        Graphics_Hew5naon hew5naon = UgSSdblux;
        if (hew5naon.ADIKda > 0) {
            j = ((long[]) hew5naon.QVd7WzeM)[0];
        }
        ImoO6 imoO62 = null;
        ImoO6 imoO63 = null;
        int i = 0;
        for (ImoO6 l844Z2 = syU8I.l844Z(); l844Z2 != null; l844Z2 = l844Z2.whjgU) {
            long j2 = l844Z2.f6rOkeW;
            if (j2 != 0) {
                if (EffectDef_kpF3wsvz.lfEweIeJ(j2, j) >= 0) {
                    i++;
                } else if (imoO62 == null) {
                    i++;
                    imoO62 = l844Z2;
                } else {
                    if (EffectDef_kpF3wsvz.lfEweIeJ(l844Z2.f6rOkeW, imoO62.f6rOkeW) < 0) {
                        imoO6 = imoO62;
                        imoO62 = l844Z2;
                    } else {
                        imoO6 = l844Z2;
                    }
                    if (imoO63 == null) {
                        imoO63 = syU8I.l844Z();
                        ImoO6 imoO64 = imoO63;
                        while (true) {
                            if (imoO63 == null) {
                                imoO63 = imoO64;
                                break;
                            }
                            if (EffectDef_kpF3wsvz.lfEweIeJ(imoO63.f6rOkeW, j) >= 0) {
                                break;
                            }
                            if (EffectDef_kpF3wsvz.lfEweIeJ(imoO64.f6rOkeW, imoO63.f6rOkeW) < 0) {
                                imoO64 = imoO63;
                            }
                            imoO63 = imoO63.whjgU;
                        }
                    }
                    imoO62.f6rOkeW = 0L;
                    imoO62.f6rOkeW(imoO63);
                    imoO62 = imoO6;
                }
            }
        }
        return i > 1;
    }

    public static final ImoO6 LjzdkTaiR(ImoO6 imoO6, SyU8I syU8I, pXEiAqk pxeiaqk) {
        ImoO6 rj2oTU;
        if (pxeiaqk.UgSSdblux()) {
            pxeiaqk.LyrUgTu(syU8I);
        }
        long HFMOOd6dn2 = pxeiaqk.HFMOOd6dn();
        ImoO6 rj2oTU2 = rj2oTU(imoO6, HFMOOd6dn2, pxeiaqk.ul9uLJUM());
        if (rj2oTU2 == null) {
            qLct9R1Ik();
            throw null;
        }
        if (rj2oTU2.f6rOkeW == pxeiaqk.HFMOOd6dn()) {
            return rj2oTU2;
        }
        synchronized (ezDzCv6) {
            rj2oTU = rj2oTU(syU8I.l844Z(), HFMOOd6dn2, pxeiaqk.ul9uLJUM());
            if (rj2oTU == null) {
                qLct9R1Ik();
                throw null;
            }
            if (rj2oTU.f6rOkeW != HFMOOd6dn2) {
                ImoO6 yzolvGg = yzolvGg(rj2oTU, syU8I);
                yzolvGg.f6rOkeW(rj2oTU);
                yzolvGg.f6rOkeW = pxeiaqk.HFMOOd6dn();
                rj2oTU = yzolvGg;
            }
        }
        if (rj2oTU2.f6rOkeW != 1) {
            pxeiaqk.LyrUgTu(syU8I);
        }
        return rj2oTU;
    }

    public static final void LyrUgTu(pXEiAqk pxeiaqk, SyU8I syU8I) {
        pxeiaqk.rGxYDgGQl(pxeiaqk.pCMOplmOO() + 1);
        dLG4I ADIKda2 = pxeiaqk.ADIKda();
        if (ADIKda2 != null) {
            ADIKda2.invoke(syU8I);
        }
    }

    public static final void O6GpiiET(int i) {
        Graphics_Hew5naon hew5naon = UgSSdblux;
        int i2 = ((int[]) hew5naon.yzolvGg)[i];
        hew5naon.whjgU(i2, hew5naon.ADIKda - 1);
        hew5naon.ADIKda--;
        long[] jArr = (long[]) hew5naon.QVd7WzeM;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (EffectDef_kpF3wsvz.lfEweIeJ(jArr[i4], j) <= 0) {
                break;
            }
            hew5naon.whjgU(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = (long[]) hew5naon.QVd7WzeM;
        int i5 = hew5naon.ADIKda >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < hew5naon.ADIKda && EffectDef_kpF3wsvz.lfEweIeJ(jArr2[i6], jArr2[i7]) < 0) {
                if (EffectDef_kpF3wsvz.lfEweIeJ(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                hew5naon.whjgU(i6, i2);
                i2 = i6;
            } else {
                if (EffectDef_kpF3wsvz.lfEweIeJ(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                hew5naon.whjgU(i7, i2);
                i2 = i7;
            }
        }
        ((int[]) hew5naon.yzolvGg)[i] = hew5naon.AAWjF6fH;
        hew5naon.AAWjF6fH = i;
    }

    public static final pXEiAqk QVd7WzeM() {
        pXEiAqk pxeiaqk = (pXEiAqk) whjgU.get();
        return pxeiaqk == null ? AAWjF6fH : pxeiaqk;
    }

    public static final Object UgSSdblux(dLG4I dlg4i) {
        Kbp5XgXS7 kbp5XgXS7;
        Object v1apS;
        gAiD2uB gaid2ub = AAWjF6fH;
        synchronized (ezDzCv6) {
            try {
                kbp5XgXS7 = gaid2ub.pCMOplmOO;
                if (kbp5XgXS7 != null) {
                    QVd7WzeM.addAndGet(1);
                }
                v1apS = v1apS(gaid2ub, dlg4i);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kbp5XgXS7 != null) {
            try {
                List list = pCMOplmOO;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((HZG6iE9) list.get(i)).invoke(new VBnGb(kbp5XgXS7), gaid2ub);
                }
            } finally {
                QVd7WzeM.addAndGet(-1);
            }
        }
        synchronized (ezDzCv6) {
            HFMOOd6dn();
            if (kbp5XgXS7 != null) {
                Object[] objArr = kbp5XgXS7.whjgU;
                long[] jArr = kbp5XgXS7.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    VqSO4Lt((SyU8I) objArr[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return v1apS;
    }

    public static final void VqSO4Lt(SyU8I syU8I) {
        if (K9OlLG(syU8I)) {
            WorkMgr_w0 w0Var = HFMOOd6dn;
            int i = w0Var.AAWjF6fH;
            int identityHashCode = System.identityHashCode(syU8I);
            int i2 = -1;
            if (i > 0) {
                int i3 = w0Var.AAWjF6fH - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > i3) {
                        i2 = -(i4 + 1);
                        break;
                    }
                    int i5 = (i4 + i3) >>> 1;
                    int i6 = ((int[]) w0Var.QVd7WzeM)[i5];
                    if (i6 < identityHashCode) {
                        i4 = i5 + 1;
                    } else if (i6 > identityHashCode) {
                        i3 = i5 - 1;
                    } else {
                        LFZQT lfzqt = ((LFZQT[]) w0Var.ETXmI)[i5];
                        if (syU8I != (lfzqt != null ? lfzqt.get() : null)) {
                            for (int i7 = i5 - 1; -1 < i7 && ((int[]) w0Var.QVd7WzeM)[i7] == identityHashCode; i7--) {
                                LFZQT lfzqt2 = ((LFZQT[]) w0Var.ETXmI)[i7];
                                if ((lfzqt2 != null ? lfzqt2.get() : null) == syU8I) {
                                    i2 = i7;
                                    break;
                                }
                            }
                            i5++;
                            int Ads_i8 = w0Var.AAWjF6fH;
                            while (true) {
                                if (i5 >= Ads_i8) {
                                    i2 = -(w0Var.AAWjF6fH + 1);
                                    break;
                                } else {
                                    if (((int[]) w0Var.QVd7WzeM)[i5] != identityHashCode) {
                                        i2 = -(i5 + 1);
                                        break;
                                    }
                                    LFZQT lfzqt3 = ((LFZQT[]) w0Var.ETXmI)[i5];
                                    if ((lfzqt3 != null ? lfzqt3.get() : null) == syU8I) {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                        }
                        i2 = i5;
                    }
                }
                if (i2 >= 0) {
                    return;
                }
            }
            int UI_i9 = -(i2 + 1);
            LFZQT[] lfzqtArr = (LFZQT[]) w0Var.ETXmI;
            int length = lfzqtArr.length;
            if (i == length) {
                int i10 = length * 2;
                LFZQT[] lfzqtArr2 = new LFZQT[i10];
                int[] iArr = new int[i10];
                int i11 = UI_i9 + 1;
                System.arraycopy(lfzqtArr, UI_i9, lfzqtArr2, i11, i - UI_i9);
                System.arraycopy((LFZQT[]) w0Var.ETXmI, 0, lfzqtArr2, 0, UI_i9);
                vgE25n5N.EdgpIq(i11, UI_i9, i, (int[]) w0Var.QVd7WzeM, iArr);
                vgE25n5N.Je7HgT(0, UI_i9, 6, (int[]) w0Var.QVd7WzeM, iArr);
                w0Var.ETXmI = lfzqtArr2;
                w0Var.QVd7WzeM = iArr;
            } else {
                int i12 = UI_i9 + 1;
                System.arraycopy(lfzqtArr, UI_i9, lfzqtArr, i12, i - UI_i9);
                int[] iArr2 = (int[]) w0Var.QVd7WzeM;
                vgE25n5N.EdgpIq(i12, UI_i9, i, iArr2, iArr2);
            }
            ((LFZQT[]) w0Var.ETXmI)[UI_i9] = new LFZQT(syU8I);
            ((int[]) w0Var.QVd7WzeM)[UI_i9] = identityHashCode;
            w0Var.AAWjF6fH++;
        }
    }

    public static final HashMap ezDzCv6(long j, PoseTrack_aFXv5A afxv5a, w4hUodR9v w4huodr9v) {
        long[] jArr;
        w4hUodR9v w4huodr9v2;
        long[] jArr2;
        w4hUodR9v w4huodr9v3;
        int i;
        ImoO6 rj2oTU;
        long j2 = j;
        Kbp5XgXS7 kYyJL6z = afxv5a.kYyJL6z();
        if (kYyJL6z != null) {
            w4hUodR9v ETXmI = afxv5a.ul9uLJUM().yzolvGg(afxv5a.HFMOOd6dn()).ETXmI(afxv5a.AAWjF6fH);
            Object[] objArr = kYyJL6z.whjgU;
            long[] jArr3 = kYyJL6z.f6rOkeW;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i2 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j3 = jArr3[i2];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j3 & 255) < 128) {
                                SyU8I syU8I = (SyU8I) objArr[(i2 << 3) + i5];
                                ImoO6 l844Z2 = syU8I.l844Z();
                                jArr2 = jArr3;
                                i = i3;
                                ImoO6 rj2oTU2 = rj2oTU(l844Z2, j2, w4huodr9v);
                                if (rj2oTU2 == null || (rj2oTU = rj2oTU(l844Z2, j2, ETXmI)) == null || rj2oTU2.equals(rj2oTU)) {
                                    w4huodr9v3 = ETXmI;
                                } else {
                                    w4huodr9v3 = ETXmI;
                                    ImoO6 rj2oTU3 = rj2oTU(l844Z2, afxv5a.HFMOOd6dn(), afxv5a.ul9uLJUM());
                                    if (rj2oTU3 == null) {
                                        qLct9R1Ik();
                                        throw null;
                                    }
                                    ImoO6 UgSSdblux2 = syU8I.UgSSdblux(rj2oTU, rj2oTU2, rj2oTU3);
                                    if (UgSSdblux2 == null) {
                                        return null;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(rj2oTU2, UgSSdblux2);
                                    hashMap = hashMap;
                                }
                            } else {
                                jArr2 = jArr3;
                                w4huodr9v3 = ETXmI;
                                i = i3;
                            }
                            j3 >>= i;
                            i5++;
                            j2 = j;
                            i3 = i;
                            jArr3 = jArr2;
                            ETXmI = w4huodr9v3;
                        }
                        jArr = jArr3;
                        w4huodr9v2 = ETXmI;
                        if (i4 != i3) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        w4huodr9v2 = ETXmI;
                    }
                    if (i2 == length) {
                        return hashMap;
                    }
                    i2++;
                    j2 = j;
                    jArr3 = jArr;
                    ETXmI = w4huodr9v2;
                }
            }
        }
        return null;
    }

    public static final void f6rOkeW() {
        UgSSdblux(f6rOkeW);
    }

    public static final w4hUodR9v l844Z(w4hUodR9v w4huodr9v, long j, long j2) {
        while (EffectDef_kpF3wsvz.lfEweIeJ(j, j2) < 0) {
            w4huodr9v = w4huodr9v.yzolvGg(j);
            j++;
        }
        return w4huodr9v;
    }

    public static final pXEiAqk pCMOplmOO(pXEiAqk pxeiaqk, dLG4I dlg4i, boolean Ads_z) {
        boolean z2 = pxeiaqk instanceof PoseTrack_aFXv5A;
        if (z2 || pxeiaqk == null) {
            return new maaRXE(z2 ? (PoseTrack_aFXv5A) pxeiaqk : null, dlg4i, null, false, Ads_z);
        }
        return new wQffzH(pxeiaqk, dlg4i, false, Ads_z);
    }

    public static final void qLct9R1Ik() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final ImoO6 rGxYDgGQl(ImoO6 imoO6, SyU8I syU8I) {
        ImoO6 rj2oTU;
        pXEiAqk QVd7WzeM2 = QVd7WzeM();
        dLG4I l844Z2 = QVd7WzeM2.l844Z();
        if (l844Z2 != null) {
            l844Z2.invoke(syU8I);
        }
        ImoO6 rj2oTU2 = rj2oTU(imoO6, QVd7WzeM2.HFMOOd6dn(), QVd7WzeM2.ul9uLJUM());
        if (rj2oTU2 != null) {
            return rj2oTU2;
        }
        synchronized (ezDzCv6) {
            pXEiAqk QVd7WzeM3 = QVd7WzeM();
            ImoO6 l844Z3 = syU8I.l844Z();
            l844Z3.getClass();
            rj2oTU = rj2oTU(l844Z3, QVd7WzeM3.HFMOOd6dn(), QVd7WzeM3.ul9uLJUM());
            if (rj2oTU == null) {
                qLct9R1Ik();
                throw null;
            }
        }
        return rj2oTU;
    }

    public static final ImoO6 rj2oTU(ImoO6 imoO6, long j, w4hUodR9v w4huodr9v) {
        ImoO6 imoO62 = null;
        while (imoO6 != null) {
            long j2 = imoO6.f6rOkeW;
            if (j2 != 0 && EffectDef_kpF3wsvz.lfEweIeJ(j2, j) <= 0 && !w4huodr9v.pCMOplmOO(j2) && (imoO62 == null || EffectDef_kpF3wsvz.lfEweIeJ(imoO62.f6rOkeW, imoO6.f6rOkeW) < 0)) {
                imoO62 = imoO6;
            }
            imoO6 = imoO6.whjgU;
        }
        if (imoO62 != null) {
            return imoO62;
        }
        return null;
    }

    public static final void ul9uLJUM(pXEiAqk pxeiaqk) {
        long j;
        if (ul9uLJUM.pCMOplmOO(pxeiaqk.HFMOOd6dn())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot Net_is not open: snapshotId=");
        sb.append(pxeiaqk.HFMOOd6dn());
        sb.append(", disposed=");
        sb.append(pxeiaqk.ezDzCv6);
        sb.append(", applied=");
        PoseTrack_aFXv5A afxv5a = pxeiaqk instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) pxeiaqk : null;
        sb.append(afxv5a != null ? Boolean.valueOf(afxv5a.yzolvGg) : "read-only");
        sb.append(", lowestPin=");
        synchronized (ezDzCv6) {
            Graphics_Hew5naon hew5naon = UgSSdblux;
            j = hew5naon.ADIKda > 0 ? ((long[]) hew5naon.QVd7WzeM)[0] : -1L;
        }
        sb.append(j);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final Object v1apS(gAiD2uB gaid2ub, dLG4I dlg4i) {
        long j = gaid2ub.whjgU;
        Object invoke = dlg4i.invoke(ul9uLJUM.UgSSdblux(j));
        long j2 = l844Z;
        l844Z = 1 + j2;
        w4hUodR9v UgSSdblux2 = ul9uLJUM.UgSSdblux(j);
        ul9uLJUM = UgSSdblux2;
        gaid2ub.whjgU = j2;
        gaid2ub.f6rOkeW = UgSSdblux2;
        gaid2ub.HFMOOd6dn = 0;
        gaid2ub.pCMOplmOO = null;
        gaid2ub.wZgCypW();
        ul9uLJUM = ul9uLJUM.yzolvGg(j2);
        return invoke;
    }

    public static final ImoO6 wZgCypW(ImoO6 imoO6, DjU2dy5 djU2dy5, pXEiAqk pxeiaqk, ImoO6 imoO62) {
        ImoO6 yzolvGg;
        if (pxeiaqk.UgSSdblux()) {
            pxeiaqk.LyrUgTu(djU2dy5);
        }
        long HFMOOd6dn2 = pxeiaqk.HFMOOd6dn();
        if (imoO62.f6rOkeW == HFMOOd6dn2) {
            return imoO62;
        }
        synchronized (ezDzCv6) {
            yzolvGg = yzolvGg(imoO6, djU2dy5);
        }
        yzolvGg.f6rOkeW = HFMOOd6dn2;
        if (imoO62.f6rOkeW != 1) {
            pxeiaqk.LyrUgTu(djU2dy5);
        }
        return yzolvGg;
    }

    public static final dLG4I whjgU(dLG4I dlg4i, dLG4I dlg4i2) {
        return (dlg4i == null || dlg4i2 == null || dlg4i == dlg4i2) ? dlg4i == null ? dlg4i2 : dlg4i : new TQlw2bve4(dlg4i, dlg4i2, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImoO6 yzolvGg(ImoO6 imoO6, SyU8I syU8I) {
        ImoO6 l844Z2 = syU8I.l844Z();
        long j = l844Z;
        Graphics_Hew5naon hew5naon = UgSSdblux;
        if (hew5naon.ADIKda > 0) {
            j = ((long[]) hew5naon.QVd7WzeM)[0];
        }
        long j2 = j - 1;
        ImoO6 imoO62 = null;
        ImoO6 imoO63 = null;
        while (true) {
            if (l844Z2 == null) {
                break;
            }
            long j3 = l844Z2.f6rOkeW;
            if (j3 == 0) {
                break;
            }
            if (j3 != 0 && EffectDef_kpF3wsvz.lfEweIeJ(j3, j2) <= 0 && !w4hUodR9v.yzolvGg.pCMOplmOO(j3)) {
                if (imoO63 == null) {
                    imoO63 = l844Z2;
                } else if (EffectDef_kpF3wsvz.lfEweIeJ(l844Z2.f6rOkeW, imoO63.f6rOkeW) >= 0) {
                    imoO62 = imoO63;
                }
            }
            l844Z2 = l844Z2.whjgU;
        }
        if (imoO62 != null) {
            imoO62.f6rOkeW = Long.MAX_VALUE;
            return imoO62;
        }
        ImoO6 whjgU2 = imoO6.whjgU(Long.MAX_VALUE);
        whjgU2.whjgU = syU8I.l844Z();
        syU8I.pCMOplmOO(whjgU2);
        return whjgU2;
    }
}
