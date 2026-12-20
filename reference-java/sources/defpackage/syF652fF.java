package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class syF652fF extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public long ETXmI;
    public int K9OlLG;
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public long LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public long QVd7WzeM;
    public int VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL kYyJL6z;
    public final /* synthetic */ bcOBOeMNL nccOKIk2y;
    public int qLct9R1Ik;
    public final /* synthetic */ float rGxYDgGQl;
    public /* synthetic */ Object rj2oTU;
    public final /* synthetic */ bcOBOeMNL u7AVZt5;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public long wZgCypW;
    public long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public syF652fF(float f, Skjdi skjdi, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6) {
        super(2, skjdi);
        this.rGxYDgGQl = f;
        this.O6GpiiET = bcoboemnl;
        this.v1apS = bcoboemnl2;
        this.LjzdkTaiR = bcoboemnl3;
        this.kYyJL6z = bcoboemnl4;
        this.u7AVZt5 = bcoboemnl5;
        this.nccOKIk2y = bcoboemnl6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        syF652fF syf652ff = new syF652fF(this.rGxYDgGQl, skjdi, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y);
        syf652ff.rj2oTU = obj;
        return syf652ff;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((syF652fF) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0197 A[Catch: all -> 0x015b, TryCatch #2 {all -> 0x015b, blocks: (B:10:0x0147, B:12:0x014d, B:18:0x018d, B:19:0x0191, B:21:0x0197, B:26:0x01ba, B:29:0x01c2, B:31:0x01c9, B:35:0x01dd, B:37:0x0201, B:39:0x0209, B:47:0x0232, B:48:0x0258, B:49:0x025e, B:51:0x0264, B:53:0x026e, B:59:0x0275, B:60:0x0279, B:62:0x027f, B:66:0x0119, B:82:0x0246, B:83:0x0249, B:84:0x024a, B:85:0x0251, B:90:0x0160, B:91:0x0166, B:93:0x016c, B:95:0x017a, B:98:0x0181, B:99:0x0184, B:79:0x0244, B:42:0x0211, B:46:0x022f, B:74:0x0240, B:75:0x0243), top: B:9:0x0147, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01c9 A[Catch: all -> 0x015b, TryCatch #2 {all -> 0x015b, blocks: (B:10:0x0147, B:12:0x014d, B:18:0x018d, B:19:0x0191, B:21:0x0197, B:26:0x01ba, B:29:0x01c2, B:31:0x01c9, B:35:0x01dd, B:37:0x0201, B:39:0x0209, B:47:0x0232, B:48:0x0258, B:49:0x025e, B:51:0x0264, B:53:0x026e, B:59:0x0275, B:60:0x0279, B:62:0x027f, B:66:0x0119, B:82:0x0246, B:83:0x0249, B:84:0x024a, B:85:0x0251, B:90:0x0160, B:91:0x0166, B:93:0x016c, B:95:0x017a, B:98:0x0181, B:99:0x0184, B:79:0x0244, B:42:0x0211, B:46:0x022f, B:74:0x0240, B:75:0x0243), top: B:9:0x0147, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0264 A[Catch: all -> 0x015b, LOOP:1: B:49:0x025e->B:51:0x0264, LOOP_END, TryCatch #2 {all -> 0x015b, blocks: (B:10:0x0147, B:12:0x014d, B:18:0x018d, B:19:0x0191, B:21:0x0197, B:26:0x01ba, B:29:0x01c2, B:31:0x01c9, B:35:0x01dd, B:37:0x0201, B:39:0x0209, B:47:0x0232, B:48:0x0258, B:49:0x025e, B:51:0x0264, B:53:0x026e, B:59:0x0275, B:60:0x0279, B:62:0x027f, B:66:0x0119, B:82:0x0246, B:83:0x0249, B:84:0x024a, B:85:0x0251, B:90:0x0160, B:91:0x0166, B:93:0x016c, B:95:0x017a, B:98:0x0181, B:99:0x0184, B:79:0x0244, B:42:0x0211, B:46:0x022f, B:74:0x0240, B:75:0x0243), top: B:9:0x0147, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0275 A[Catch: all -> 0x015b, TryCatch #2 {all -> 0x015b, blocks: (B:10:0x0147, B:12:0x014d, B:18:0x018d, B:19:0x0191, B:21:0x0197, B:26:0x01ba, B:29:0x01c2, B:31:0x01c9, B:35:0x01dd, B:37:0x0201, B:39:0x0209, B:47:0x0232, B:48:0x0258, B:49:0x025e, B:51:0x0264, B:53:0x026e, B:59:0x0275, B:60:0x0279, B:62:0x027f, B:66:0x0119, B:82:0x0246, B:83:0x0249, B:84:0x024a, B:85:0x0251, B:90:0x0160, B:91:0x0166, B:93:0x016c, B:95:0x017a, B:98:0x0181, B:99:0x0184, B:79:0x0244, B:42:0x0211, B:46:0x022f, B:74:0x0240, B:75:0x0243), top: B:9:0x0147, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016c A[Catch: all -> 0x015b, TryCatch #2 {all -> 0x015b, blocks: (B:10:0x0147, B:12:0x014d, B:18:0x018d, B:19:0x0191, B:21:0x0197, B:26:0x01ba, B:29:0x01c2, B:31:0x01c9, B:35:0x01dd, B:37:0x0201, B:39:0x0209, B:47:0x0232, B:48:0x0258, B:49:0x025e, B:51:0x0264, B:53:0x026e, B:59:0x0275, B:60:0x0279, B:62:0x027f, B:66:0x0119, B:82:0x0246, B:83:0x0249, B:84:0x024a, B:85:0x0251, B:90:0x0160, B:91:0x0166, B:93:0x016c, B:95:0x017a, B:98:0x0181, B:99:0x0184, B:79:0x0244, B:42:0x0211, B:46:0x022f, B:74:0x0240, B:75:0x0243), top: B:9:0x0147, inners: #0, #3 }] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [PoseTrack_aFXv5A] */
    /* JADX WARN: Type inference failed for: r11v7, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x013b -> B:9:0x0147). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bcOBOeMNL bcoboemnl;
        long j;
        Throwable th;
        Object whjgU;
        cHVQD chvqd;
        bcOBOeMNL bcoboemnl2;
        String str;
        NwW454 nwW454;
        int i;
        int i2;
        long j2;
        long j3;
        long j4;
        RHta768t rHta768t;
        bcOBOeMNL bcoboemnl3;
        long j5;
        long j6;
        bcOBOeMNL bcoboemnl4;
        Throwable th2;
        Object whjgU2;
        cHVQD chvqd2;
        IGCTEN igcten;
        long j7;
        long j8;
        int i3;
        long j9;
        NwW454 nwW4542;
        long j10;
        Iterator it;
        List list;
        int i4;
        int i5;
        int i6;
        Throwable th3;
        long j11;
        String str2;
        bcOBOeMNL bcoboemnl5;
        Iterator it2;
        ?? r11;
        PoseTrack_aFXv5A YjE2wtb2;
        pXEiAqk AAWjF6fH;
        syF652fF syf652ff = this;
        IGCTEN igcten2 = (IGCTEN) syf652ff.rj2oTU;
        int i7 = syf652ff.qLct9R1Ik;
        bcOBOeMNL bcoboemnl6 = syf652ff.kYyJL6z;
        bcOBOeMNL bcoboemnl7 = syf652ff.LjzdkTaiR;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl8 = syf652ff.nccOKIk2y;
        bcOBOeMNL bcoboemnl9 = syf652ff.v1apS;
        cHVQD chvqd3 = cHVQD.ADIKda;
        if (i7 == 0) {
            bcoboemnl = bcoboemnl9;
            j = 4294967295L;
            th = null;
            UI_s6jImW7A.rGxYDgGQl(obj);
            syf652ff.rj2oTU = igcten2;
            syf652ff.qLct9R1Ik = 1;
            whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, syf652ff);
            if (whjgU == chvqd3) {
                return chvqd3;
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int Ads_i8 = syf652ff.VqSO4Lt;
                int UI_i9 = syf652ff.K9OlLG;
                bcoboemnl = bcoboemnl9;
                long j12 = syf652ff.wZgCypW;
                j = 4294967295L;
                long j13 = syf652ff.LyrUgTu;
                th = null;
                long j14 = syf652ff.yzolvGg;
                long j15 = syf652ff.ETXmI;
                long j16 = syf652ff.QVd7WzeM;
                NwW454 nwW4543 = syf652ff.AAWjF6fH;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    chvqd = chvqd3;
                    whjgU2 = obj;
                    igcten = igcten2;
                    j7 = j14;
                    j9 = j15;
                    nwW4542 = nwW4543;
                    bcoboemnl2 = bcoboemnl7;
                    j10 = j16;
                    i2 = UI_i9;
                    i3 = Ads_i8;
                    rHta768t = rHta768t2;
                    str = "pointX";
                    bcoboemnl3 = bcoboemnl8;
                    j8 = j12;
                } catch (Throwable th4) {
                    th2 = th4;
                    bcoboemnl4 = bcoboemnl8;
                    bcoboemnl4.setValue(Boolean.FALSE);
                    throw th2;
                }
                try {
                    List list2 = ((X2nRp) whjgU2).f6rOkeW;
                    if (list2 == null && list2.isEmpty()) {
                        list = list2;
                        i4 = 0;
                    } else {
                        it = list2.iterator();
                        int i10 = 0;
                        while (it.hasNext()) {
                            List list3 = list2;
                            if (((NwW454) it.next()).ul9uLJUM && (i10 = i10 + 1) < 0) {
                                oq9Xze3p.VIhQS3();
                                throw th;
                            }
                            list2 = list3;
                        }
                        list = list2;
                        i4 = i10;
                    }
                    long j17 = j9;
                    if (i4 > 1) {
                        i3 = 1;
                    }
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            i5 = i3;
                            i6 = i2;
                            th3 = th;
                            break;
                        }
                        ?? next = it3.next();
                        th3 = next;
                        i5 = i3;
                        i6 = i2;
                        if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) next).f6rOkeW, nwW4542.f6rOkeW)) {
                            break;
                        }
                        i2 = i6;
                        i3 = i5;
                    }
                    NwW454 nwW4544 = (NwW454) th3;
                    if (i5 == 0 && nwW4544 != null) {
                        long j18 = nwW4544.ezDzCv6;
                        if (nwW4544.ul9uLJUM) {
                            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j18, nwW4542.ezDzCv6)) > syf652ff.rGxYDgGQl) {
                                i6 = 1;
                            }
                            if (i6 != 0) {
                                bcoboemnl5 = bcoboemnl2;
                                long pCMOplmOO = GXIrryl0.pCMOplmOO(j13, GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(GXIrryl0.pCMOplmOO(j18, j7), j8), EffectDef_kg2B870dM.UgSSdblux(j10, bcoboemnl5, bcoboemnl6)));
                                KOgPpo kOgPpo = (KOgPpo) bcoboemnl.getValue();
                                pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                                ?? r0 = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : th;
                                if (r0 == 0 || (YjE2wtb2 = r0.YjE2wtb2((r11 = th), r11)) == null) {
                                    throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                }
                                try {
                                    try {
                                        AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                        str2 = str;
                                        kOgPpo.QVd7WzeM(str2, Float.intBitsToFloat((int) (pCMOplmOO >> 32)));
                                        kOgPpo.QVd7WzeM("pointY", Float.intBitsToFloat((int) (pCMOplmOO & j)));
                                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                                        YjE2wtb2.LjzdkTaiR().wZgCypW();
                                        i2 = i6;
                                        it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            ((NwW454) it2.next()).f6rOkeW();
                                        }
                                        if (list.isEmpty()) {
                                            Iterator it4 = list.iterator();
                                            while (it4.hasNext()) {
                                                if (((NwW454) it4.next()).ul9uLJUM) {
                                                    syf652ff = this;
                                                    bcoboemnl2 = bcoboemnl5;
                                                    str = str2;
                                                    j5 = j13;
                                                    j6 = j11;
                                                    th = null;
                                                    j2 = j7;
                                                    j4 = j10;
                                                    nwW454 = nwW4542;
                                                    j3 = j17;
                                                    i = i5;
                                                    igcten2 = igcten;
                                                    syf652ff.rj2oTU = igcten2;
                                                    syf652ff.AAWjF6fH = nwW454;
                                                    syf652ff.QVd7WzeM = j4;
                                                    syf652ff.ETXmI = j3;
                                                    syf652ff.yzolvGg = j2;
                                                    syf652ff.LyrUgTu = j5;
                                                    syf652ff.wZgCypW = j6;
                                                    syf652ff.K9OlLG = i2;
                                                    syf652ff.VqSO4Lt = i;
                                                    long j19 = j4;
                                                    syf652ff.qLct9R1Ik = 2;
                                                    whjgU2 = igcten2.whjgU(gLc475y7.AAWjF6fH, syf652ff);
                                                    chvqd2 = chvqd;
                                                    if (whjgU2 != chvqd2) {
                                                        return chvqd2;
                                                    }
                                                    igcten = igcten2;
                                                    chvqd = chvqd2;
                                                    j7 = j2;
                                                    j13 = j5;
                                                    j8 = j6;
                                                    i3 = i;
                                                    j9 = j3;
                                                    nwW4542 = nwW454;
                                                    j10 = j19;
                                                    List list22 = ((X2nRp) whjgU2).f6rOkeW;
                                                    if (list22 == null) {
                                                    }
                                                    it = list22.iterator();
                                                    int i102 = 0;
                                                    while (it.hasNext()) {
                                                    }
                                                    list = list22;
                                                    i4 = i102;
                                                    long j172 = j9;
                                                    if (i4 > 1) {
                                                    }
                                                    Iterator it32 = list.iterator();
                                                    while (true) {
                                                        if (it32.hasNext()) {
                                                        }
                                                        i2 = i6;
                                                        i3 = i5;
                                                    }
                                                    NwW454 nwW45442 = (NwW454) th3;
                                                    if (i5 == 0) {
                                                        long j182 = nwW45442.ezDzCv6;
                                                        if (nwW45442.ul9uLJUM) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        bcoboemnl3.setValue(Boolean.FALSE);
                                        return rHta768t;
                                    } catch (Throwable th5) {
                                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                                        throw th5;
                                    }
                                    j11 = j8;
                                } finally {
                                }
                            }
                        }
                    }
                    j11 = j8;
                    str2 = str;
                    bcoboemnl5 = bcoboemnl2;
                    i2 = i6;
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                    }
                    if (list.isEmpty()) {
                    }
                    bcoboemnl3.setValue(Boolean.FALSE);
                    return rHta768t;
                } catch (Throwable th6) {
                    th2 = th6;
                    bcoboemnl4 = bcoboemnl3;
                    bcoboemnl4.setValue(Boolean.FALSE);
                    throw th2;
                }
            }
            bcoboemnl = bcoboemnl9;
            j = 4294967295L;
            th = null;
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        }
        NwW454 nwW4545 = (NwW454) whjgU;
        long j20 = igcten2.LyrUgTu.lfEweIeJ;
        long floatToRawIntBits = (Float.floatToRawIntBits((int) (j20 & j)) & j) | (Float.floatToRawIntBits((int) (j20 >> 32)) << 32);
        chvqd = chvqd3;
        long HFMOOd6dn = EffectDef_kg2B870dM.HFMOOd6dn(syf652ff.O6GpiiET, bcoboemnl, bcoboemnl7, bcoboemnl6, syf652ff.u7AVZt5, floatToRawIntBits, igcten2.JYycKj(24.0f));
        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(HFMOOd6dn, nwW4545.ezDzCv6)) > igcten2.JYycKj(24.0f)) {
            return rHta768t2;
        }
        long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(HFMOOd6dn, nwW4545.ezDzCv6);
        long pCMOplmOO2 = ((KOgPpo) bcoboemnl.getValue()).pCMOplmOO();
        nwW4545.f6rOkeW();
        bcoboemnl8.setValue(Boolean.TRUE);
        ((KOgPpo) bcoboemnl.getValue()).AAWjF6fH("pointX");
        bcoboemnl2 = bcoboemnl7;
        str = "pointX";
        nwW454 = nwW4545;
        i = 0;
        i2 = 0;
        j2 = HFMOOd6dn2;
        j3 = HFMOOd6dn;
        j4 = floatToRawIntBits;
        rHta768t = rHta768t2;
        bcoboemnl3 = bcoboemnl8;
        j5 = pCMOplmOO2;
        j6 = j3;
        syf652ff.rj2oTU = igcten2;
        syf652ff.AAWjF6fH = nwW454;
        syf652ff.QVd7WzeM = j4;
        syf652ff.ETXmI = j3;
        syf652ff.yzolvGg = j2;
        syf652ff.LyrUgTu = j5;
        syf652ff.wZgCypW = j6;
        syf652ff.K9OlLG = i2;
        syf652ff.VqSO4Lt = i;
        long j192 = j4;
        syf652ff.qLct9R1Ik = 2;
        whjgU2 = igcten2.whjgU(gLc475y7.AAWjF6fH, syf652ff);
        chvqd2 = chvqd;
        if (whjgU2 != chvqd2) {
        }
    }
}
