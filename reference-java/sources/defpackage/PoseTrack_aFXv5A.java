package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class PoseTrack_aFXv5A extends pXEiAqk {
    public static final int[] LyrUgTu = new int[0];
    public w4hUodR9v AAWjF6fH;
    public ArrayList ADIKda;
    public int ETXmI;
    public int HFMOOd6dn;
    public int[] QVd7WzeM;
    public final dLG4I UgSSdblux;
    public final dLG4I l844Z;
    public Kbp5XgXS7 pCMOplmOO;
    public boolean yzolvGg;

    public PoseTrack_aFXv5A(long j, w4hUodR9v w4huodr9v, dLG4I dlg4i, dLG4I dlg4i2) {
        super(j, w4huodr9v);
        this.l844Z = dlg4i;
        this.UgSSdblux = dlg4i2;
        this.AAWjF6fH = w4hUodR9v.yzolvGg;
        this.QVd7WzeM = LyrUgTu;
        this.ETXmI = 1;
    }

    @Override // defpackage.pXEiAqk
    public dLG4I ADIKda() {
        return this.UgSSdblux;
    }

    @Override // defpackage.pXEiAqk
    public void ETXmI() {
        if (this.ETXmI <= 0) {
            brlA9J.f6rOkeW("Ads_no pending nested snapshots");
        }
        int i = this.ETXmI - 1;
        this.ETXmI = i;
        if (i != 0 || this.yzolvGg) {
            return;
        }
        Kbp5XgXS7 kYyJL6z = kYyJL6z();
        if (kYyJL6z != null) {
            if (this.yzolvGg) {
                brlA9J.whjgU("Unsupported operation on a snapshot that has been applied");
            }
            wG8XtF(null);
            long HFMOOd6dn = HFMOOd6dn();
            Object[] objArr = kYyJL6z.whjgU;
            long[] jArr = kYyJL6z.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (ImoO6 l844Z = ((SyU8I) objArr[(i2 << 3) + i4]).l844Z(); l844Z != null; l844Z = l844Z.whjgU) {
                                    long j2 = l844Z.f6rOkeW;
                                    if (j2 == HFMOOd6dn || BVWVeKmIb.IlzY9q(this.AAWjF6fH, Long.valueOf(j2))) {
                                        nPYtsYGf npytsygf = PoseTrack_ZdhyOTyW9.f6rOkeW;
                                        l844Z.f6rOkeW = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        f6rOkeW();
    }

    @Override // defpackage.pXEiAqk
    public final void K9OlLG() {
        int length = this.QVd7WzeM.length;
        for (int i = 0; i < length; i++) {
            PoseTrack_ZdhyOTyW9.O6GpiiET(this.QVd7WzeM[i]);
        }
        wZgCypW();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[LOOP:1: B:31:0x00a9->B:32:0x00ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:37:0x00ba, B:39:0x00ca, B:42:0x00d6, B:44:0x00e2, B:46:0x00ec, B:48:0x00f2, B:50:0x0100, B:56:0x0111, B:59:0x011b, B:61:0x0125, B:63:0x012f, B:65:0x0135, B:67:0x013f, B:73:0x0147, B:75:0x014a, B:77:0x014e, B:79:0x0155, B:81:0x0161, B:87:0x0108), top: B:36:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014e A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:37:0x00ba, B:39:0x00ca, B:42:0x00d6, B:44:0x00e2, B:46:0x00ec, B:48:0x00f2, B:50:0x0100, B:56:0x0111, B:59:0x011b, B:61:0x0125, B:63:0x012f, B:65:0x0135, B:67:0x013f, B:73:0x0147, B:75:0x014a, B:77:0x014e, B:79:0x0155, B:81:0x0161, B:87:0x0108), top: B:36:0x00ba }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PoseTrack_HQZUzW LjzdkTaiR() {
        HashMap hashMap;
        List list;
        Kbp5XgXS7 kbp5XgXS7;
        long j;
        long j2;
        ArrayList arrayList;
        int size;
        int i;
        Kbp5XgXS7 kYyJL6z = kYyJL6z();
        if (kYyJL6z != null) {
            long j3 = PoseTrack_ZdhyOTyW9.AAWjF6fH.whjgU;
            hashMap = PoseTrack_ZdhyOTyW9.ezDzCv6(j3, this, PoseTrack_ZdhyOTyW9.ul9uLJUM.UgSSdblux(j3));
        } else {
            hashMap = null;
        }
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            try {
                PoseTrack_ZdhyOTyW9.ul9uLJUM(this);
                if (kYyJL6z != null && kYyJL6z.ul9uLJUM != 0) {
                    gAiD2uB gaid2ub = PoseTrack_ZdhyOTyW9.AAWjF6fH;
                    PoseTrack_HQZUzW nccOKIk2y = nccOKIk2y(PoseTrack_ZdhyOTyW9.l844Z, kYyJL6z, hashMap, PoseTrack_ZdhyOTyW9.ul9uLJUM.UgSSdblux(gaid2ub.whjgU));
                    if (!nccOKIk2y.equals(ym5o5.AAWjF6fH)) {
                        return nccOKIk2y;
                    }
                    whjgU();
                    kbp5XgXS7 = gaid2ub.pCMOplmOO;
                    PoseTrack_ZdhyOTyW9.v1apS(gaid2ub, PoseTrack_ZdhyOTyW9.f6rOkeW);
                    wG8XtF(null);
                    gaid2ub.pCMOplmOO = null;
                    list = PoseTrack_ZdhyOTyW9.pCMOplmOO;
                    this.yzolvGg = true;
                    if (kbp5XgXS7 != null) {
                        VBnGb vBnGb = new VBnGb(kbp5XgXS7);
                        if (!kbp5XgXS7.HFMOOd6dn()) {
                            int size2 = list.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((HZG6iE9) list.get(i2)).invoke(vBnGb, this);
                            }
                        }
                    }
                    if (kYyJL6z != null && kYyJL6z.pCMOplmOO()) {
                        VBnGb vBnGb2 = new VBnGb(kYyJL6z);
                        size = list.size();
                        for (i = 0; i < size; i++) {
                            ((HZG6iE9) list.get(i)).invoke(vBnGb2, this);
                        }
                    }
                    synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                        try {
                            K9OlLG();
                            PoseTrack_ZdhyOTyW9.HFMOOd6dn();
                            if (kbp5XgXS7 != null) {
                                Object[] objArr = kbp5XgXS7.whjgU;
                                long[] jArr = kbp5XgXS7.f6rOkeW;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i3 = 0;
                                    j = 128;
                                    while (true) {
                                        long j4 = jArr[i3];
                                        j2 = 255;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i5 = 0; i5 < i4; i5++) {
                                                if ((j4 & 255) < 128) {
                                                    PoseTrack_ZdhyOTyW9.VqSO4Lt((SyU8I) objArr[(i3 << 3) + i5]);
                                                }
                                                j4 >>= 8;
                                            }
                                            if (i4 != 8) {
                                                break;
                                            }
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    if (kYyJL6z != null) {
                                        Object[] objArr2 = kYyJL6z.whjgU;
                                        long[] jArr2 = kYyJL6z.f6rOkeW;
                                        int length2 = jArr2.length - 2;
                                        if (length2 >= 0) {
                                            int i6 = 0;
                                            while (true) {
                                                long j5 = jArr2[i6];
                                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                    for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
                                                        if ((j5 & j2) < j) {
                                                            PoseTrack_ZdhyOTyW9.VqSO4Lt((SyU8I) objArr2[(i6 << 3) + Ads_i8]);
                                                        }
                                                        j5 >>= 8;
                                                    }
                                                    if (i7 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i6 == length2) {
                                                    break;
                                                }
                                                i6++;
                                            }
                                        }
                                    }
                                    arrayList = this.ADIKda;
                                    if (arrayList != null) {
                                        int size3 = arrayList.size();
                                        for (int UI_i9 = 0; UI_i9 < size3; UI_i9++) {
                                            PoseTrack_ZdhyOTyW9.VqSO4Lt((SyU8I) arrayList.get(UI_i9));
                                        }
                                    }
                                    this.ADIKda = null;
                                }
                            }
                            j = 128;
                            j2 = 255;
                            if (kYyJL6z != null) {
                            }
                            arrayList = this.ADIKda;
                            if (arrayList != null) {
                            }
                            this.ADIKda = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return ym5o5.AAWjF6fH;
                }
                whjgU();
                gAiD2uB gaid2ub2 = PoseTrack_ZdhyOTyW9.AAWjF6fH;
                Kbp5XgXS7 kbp5XgXS72 = gaid2ub2.pCMOplmOO;
                PoseTrack_ZdhyOTyW9.v1apS(gaid2ub2, PoseTrack_ZdhyOTyW9.f6rOkeW);
                if (kbp5XgXS72 == null || !kbp5XgXS72.pCMOplmOO()) {
                    list = isrlw8zyg;
                    kbp5XgXS7 = null;
                } else {
                    list = PoseTrack_ZdhyOTyW9.pCMOplmOO;
                    kbp5XgXS7 = kbp5XgXS72;
                }
                this.yzolvGg = true;
                if (kbp5XgXS7 != null) {
                }
                if (kYyJL6z != null) {
                    VBnGb vBnGb22 = new VBnGb(kYyJL6z);
                    size = list.size();
                    while (i < size) {
                    }
                }
                synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.pXEiAqk
    public void LyrUgTu(SyU8I syU8I) {
        Kbp5XgXS7 kYyJL6z = kYyJL6z();
        if (kYyJL6z == null) {
            Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
            kYyJL6z = new Kbp5XgXS7();
            wG8XtF(kYyJL6z);
        }
        kYyJL6z.f6rOkeW(syU8I);
    }

    @Override // defpackage.pXEiAqk
    public pXEiAqk O6GpiiET(dLG4I dlg4i) {
        OXpZ8 oXpZ8;
        if (this.ezDzCv6) {
            brlA9J.f6rOkeW("Cannot use a disposed snapshot");
        }
        if (this.yzolvGg && this.ul9uLJUM < 0) {
            brlA9J.whjgU("Unsupported operation on a disposed or applied snapshot");
        }
        long HFMOOd6dn = HFMOOd6dn();
        efpUr(HFMOOd6dn());
        Object obj = PoseTrack_ZdhyOTyW9.ezDzCv6;
        synchronized (obj) {
            long j = PoseTrack_ZdhyOTyW9.l844Z;
            PoseTrack_ZdhyOTyW9.l844Z = j + 1;
            PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.yzolvGg(j);
            oXpZ8 = new OXpZ8(j, PoseTrack_ZdhyOTyW9.l844Z(ul9uLJUM(), HFMOOd6dn + 1, j), PoseTrack_ZdhyOTyW9.ETXmI(dlg4i, l844Z(), true), this);
        }
        if (this.yzolvGg || this.ezDzCv6) {
            return oXpZ8;
        }
        long HFMOOd6dn2 = HFMOOd6dn();
        synchronized (obj) {
            long j2 = PoseTrack_ZdhyOTyW9.l844Z;
            PoseTrack_ZdhyOTyW9.l844Z = j2 + 1;
            rj2oTU(j2);
            PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.yzolvGg(HFMOOd6dn());
        }
        qLct9R1Ik(PoseTrack_ZdhyOTyW9.l844Z(ul9uLJUM(), HFMOOd6dn2 + 1, HFMOOd6dn()));
        return oXpZ8;
    }

    @Override // defpackage.pXEiAqk
    public void QVd7WzeM() {
        this.ETXmI++;
    }

    @Override // defpackage.pXEiAqk
    public boolean UgSSdblux() {
        return false;
    }

    public PoseTrack_aFXv5A YjE2wtb2(dLG4I dlg4i, dLG4I dlg4i2) {
        JTDrq1 jTDrq1;
        if (this.ezDzCv6) {
            brlA9J.f6rOkeW("Cannot use a disposed snapshot");
        }
        if (this.yzolvGg && this.ul9uLJUM < 0) {
            brlA9J.whjgU("Unsupported operation on a disposed or applied snapshot");
        }
        efpUr(HFMOOd6dn());
        Object obj = PoseTrack_ZdhyOTyW9.ezDzCv6;
        synchronized (obj) {
            long j = PoseTrack_ZdhyOTyW9.l844Z;
            PoseTrack_ZdhyOTyW9.l844Z = j + 1;
            PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.yzolvGg(j);
            w4hUodR9v ul9uLJUM = ul9uLJUM();
            qLct9R1Ik(ul9uLJUM.yzolvGg(j));
            jTDrq1 = new JTDrq1(j, PoseTrack_ZdhyOTyW9.l844Z(ul9uLJUM, HFMOOd6dn() + 1, j), PoseTrack_ZdhyOTyW9.ETXmI(dlg4i, l844Z(), true), PoseTrack_ZdhyOTyW9.whjgU(dlg4i2, ADIKda()), this);
        }
        if (this.yzolvGg || this.ezDzCv6) {
            return jTDrq1;
        }
        long HFMOOd6dn = HFMOOd6dn();
        synchronized (obj) {
            long j2 = PoseTrack_ZdhyOTyW9.l844Z;
            PoseTrack_ZdhyOTyW9.l844Z = j2 + 1;
            rj2oTU(j2);
            PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.yzolvGg(HFMOOd6dn());
        }
        qLct9R1Ik(PoseTrack_ZdhyOTyW9.l844Z(ul9uLJUM(), HFMOOd6dn + 1, HFMOOd6dn()));
        return jTDrq1;
    }

    public final void efpUr(long j) {
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            this.AAWjF6fH = this.AAWjF6fH.yzolvGg(j);
        }
    }

    @Override // defpackage.pXEiAqk
    public void ezDzCv6() {
        if (this.ezDzCv6) {
            return;
        }
        this.ezDzCv6 = true;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            wZgCypW();
        }
        ETXmI();
    }

    public Kbp5XgXS7 kYyJL6z() {
        return this.pCMOplmOO;
    }

    public final PoseTrack_HQZUzW nccOKIk2y(long j, Kbp5XgXS7 kbp5XgXS7, HashMap hashMap, w4hUodR9v w4huodr9v) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        w4hUodR9v w4huodr9v2;
        Object[] objArr;
        long[] jArr;
        w4hUodR9v w4huodr9v3;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        ArrayList arrayList4;
        ImoO6 UgSSdblux;
        w4hUodR9v ETXmI = ul9uLJUM().yzolvGg(HFMOOd6dn()).ETXmI(this.AAWjF6fH);
        Object[] objArr3 = kbp5XgXS7.whjgU;
        long[] jArr3 = kbp5XgXS7.f6rOkeW;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            SyU8I syU8I = (SyU8I) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            ImoO6 l844Z = syU8I.l844Z();
                            i = i4;
                            ArrayList arrayList5 = arrayList3;
                            ImoO6 rj2oTU = PoseTrack_ZdhyOTyW9.rj2oTU(l844Z, j, w4huodr9v);
                            if (rj2oTU == null) {
                                arrayList4 = arrayList2;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayList2;
                                j2 = j3;
                                ImoO6 rj2oTU2 = PoseTrack_ZdhyOTyW9.rj2oTU(l844Z, HFMOOd6dn(), ETXmI);
                                if (rj2oTU2 != null && rj2oTU2.f6rOkeW != 1 && !rj2oTU.equals(rj2oTU2)) {
                                    w4huodr9v3 = ETXmI;
                                    ImoO6 rj2oTU3 = PoseTrack_ZdhyOTyW9.rj2oTU(l844Z, HFMOOd6dn(), ul9uLJUM());
                                    if (rj2oTU3 == null) {
                                        PoseTrack_ZdhyOTyW9.qLct9R1Ik();
                                        throw null;
                                    }
                                    if (hashMap == null || (UgSSdblux = (ImoO6) hashMap.get(rj2oTU)) == null) {
                                        UgSSdblux = syU8I.UgSSdblux(rj2oTU2, rj2oTU, rj2oTU3);
                                    }
                                    if (UgSSdblux == null) {
                                        return new y48ZQbJL(this);
                                    }
                                    if (!UgSSdblux.equals(rj2oTU3)) {
                                        if (UgSSdblux.equals(rj2oTU)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new DataModel_yluye(syU8I, rj2oTU.whjgU(HFMOOd6dn())));
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(syU8I);
                                            arrayList3 = arrayList6;
                                        } else {
                                            arrayList3 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList3.add(!UgSSdblux.equals(rj2oTU2) ? new DataModel_yluye(syU8I, UgSSdblux) : new DataModel_yluye(syU8I, rj2oTU2.whjgU(HFMOOd6dn())));
                                            arrayList2 = arrayList4;
                                        }
                                    }
                                    arrayList3 = arrayList5;
                                    arrayList2 = arrayList4;
                                }
                            }
                            w4huodr9v3 = ETXmI;
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList4;
                        } else {
                            w4huodr9v3 = ETXmI;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        ETXmI = w4huodr9v3;
                    }
                    w4huodr9v2 = ETXmI;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    w4huodr9v2 = ETXmI;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList3;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                ETXmI = w4huodr9v2;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            v1apS();
            int size = arrayList3.size();
            for (int i5 = 0; i5 < size; i5++) {
                DataModel_yluye yluyeVar = (DataModel_yluye) arrayList3.get(i5);
                SyU8I syU8I2 = (SyU8I) yluyeVar.ADIKda;
                ImoO6 imoO6 = (ImoO6) yluyeVar.AAWjF6fH;
                imoO6.f6rOkeW = j;
                synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                    imoO6.whjgU = syU8I2.l844Z();
                    syU8I2.pCMOplmOO(imoO6);
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                kbp5XgXS7.ETXmI((SyU8I) arrayList2.get(i6));
            }
            ArrayList arrayList7 = this.ADIKda;
            if (arrayList7 != null) {
                arrayList2 = BVWVeKmIb.UwABhz(arrayList2, arrayList7);
            }
            this.ADIKda = arrayList2;
        }
        return ym5o5.AAWjF6fH;
    }

    @Override // defpackage.pXEiAqk
    public int pCMOplmOO() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.pXEiAqk
    public void rGxYDgGQl(int i) {
        this.HFMOOd6dn = i;
    }

    @Override // defpackage.pXEiAqk
    /* renamed from: u7AVZt5, reason: merged with bridge method [inline-methods] */
    public dLG4I l844Z() {
        return this.l844Z;
    }

    public final void v1apS() {
        efpUr(HFMOOd6dn());
        if (this.yzolvGg || this.ezDzCv6) {
            return;
        }
        long HFMOOd6dn = HFMOOd6dn();
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            long j = PoseTrack_ZdhyOTyW9.l844Z;
            PoseTrack_ZdhyOTyW9.l844Z = j + 1;
            rj2oTU(j);
            PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.yzolvGg(HFMOOd6dn());
        }
        qLct9R1Ik(PoseTrack_ZdhyOTyW9.l844Z(ul9uLJUM(), HFMOOd6dn + 1, HFMOOd6dn()));
    }

    public void wG8XtF(Kbp5XgXS7 kbp5XgXS7) {
        this.pCMOplmOO = kbp5XgXS7;
    }

    @Override // defpackage.pXEiAqk
    public final void whjgU() {
        PoseTrack_ZdhyOTyW9.ul9uLJUM = PoseTrack_ZdhyOTyW9.ul9uLJUM.UgSSdblux(HFMOOd6dn()).l844Z(this.AAWjF6fH);
    }

    @Override // defpackage.pXEiAqk
    public void yzolvGg() {
        if (this.yzolvGg || this.ezDzCv6) {
            return;
        }
        v1apS();
    }
}
