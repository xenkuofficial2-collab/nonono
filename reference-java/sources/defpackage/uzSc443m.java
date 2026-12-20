package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class uzSc443m extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ uzSc443m(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.LyrUgTu;
        switch (i) {
            case 0:
                uzSc443m uzsc443m = new uzSc443m((URTwCe9Pt) this.yzolvGg, (HZG6iE9) obj2, skjdi, 0);
                uzsc443m.ETXmI = obj;
                return uzsc443m;
            case 1:
                uzSc443m uzsc443m2 = new uzSc443m((FHdArsFQ3) obj2, skjdi, 1);
                uzsc443m2.ETXmI = obj;
                return uzsc443m2;
            case 2:
                uzSc443m uzsc443m3 = new uzSc443m((GLRender_N2FX9) obj2, skjdi, 2);
                uzsc443m3.yzolvGg = obj;
                return uzsc443m3;
            case 3:
                uzSc443m uzsc443m4 = new uzSc443m((WBOC9) this.yzolvGg, (OeH2scV0n) obj2, skjdi, 3);
                uzsc443m4.ETXmI = obj;
                return uzsc443m4;
            default:
                uzSc443m uzsc443m5 = new uzSc443m((gLc475y7) this.yzolvGg, (DataModel_EyVXRY) obj2, skjdi, 4);
                uzsc443m5.ETXmI = obj;
                return uzsc443m5;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
        }
        return ((uzSc443m) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:157|158|139|140|141|142) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01b9, code lost:
    
        if (r3 != r7) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x019e, code lost:
    
        if (r2 == r7) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x023f, code lost:
    
        if (r0 != r7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0242, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0249, code lost:
    
        r17.ETXmI = UI_r6;
        r17.QVd7WzeM = 3;
        r0 = defpackage.EffectDef_a21.lfEweIeJ(UI_r6, r2, r17);
        UI_r6 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0251, code lost:
    
        if (r0 == r7) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0255, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (UI_r6 != r7) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        if (r3 == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [HZG6iE9] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [IGCTEN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [IGCTEN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x023f -> B:109:0x0222). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0251 -> B:109:0x0222). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a4 -> B:8:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0160 -> B:68:0x0161). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01b9 -> B:82:0x01bd). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IGCTEN igcten;
        IGCTEN igcten2;
        int i;
        Object whjgU;
        IGCTEN igcten3;
        NwW454 nwW454;
        Object whjgU2;
        ju7kUcQ ju7kucq;
        Object f6rOkeW;
        Object whjgU3;
        long j;
        G47j96X g47j96X;
        IGCTEN igcten4;
        Object obj2;
        Object whjgU4;
        int i2 = this.AAWjF6fH;
        gLc475y7 glc475y7 = gLc475y7.QVd7WzeM;
        int i3 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ?? UI_r6 = "call to 'resume' before 'invoke' with coroutine";
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj3 = this.LyrUgTu;
        switch (i2) {
            case 0:
                URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) this.yzolvGg;
                int i4 = this.QVd7WzeM;
                try {
                } catch (CancellationException e) {
                    e = e;
                    if (!EffectDef_gFtJR2g0.nRQYckxJL(uRTwCe9Pt)) {
                    }
                }
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UI_r6 = (IGCTEN) this.ETXmI;
                } else if (i4 == 1) {
                    IGCTEN igcten5 = (IGCTEN) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UI_r6 = igcten5;
                    this.ETXmI = UI_r6;
                    this.QVd7WzeM = 2;
                    Object lfEweIeJ = EffectDef_a21.lfEweIeJ(UI_r6, glc475y7, this);
                    UI_r6 = UI_r6;
                    break;
                } else {
                    if (i4 == 2) {
                        IGCTEN igcten6 = (IGCTEN) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        igcten = igcten6;
                    } else {
                        if (i4 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        IGCTEN igcten7 = (IGCTEN) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        igcten = igcten7;
                    }
                    UI_r6 = igcten;
                }
                if (!EffectDef_gFtJR2g0.nRQYckxJL(uRTwCe9Pt)) {
                    return rHta768t;
                }
                this.ETXmI = UI_r6;
                this.QVd7WzeM = 1;
                Object invoke = ((HZG6iE9) obj3).invoke(UI_r6, this);
                UI_r6 = UI_r6;
                if (invoke == chvqd) {
                    return chvqd;
                }
                this.ETXmI = UI_r6;
                this.QVd7WzeM = 2;
                Object lfEweIeJ2 = EffectDef_a21.lfEweIeJ(UI_r6, glc475y7, this);
                UI_r6 = UI_r6;
                break;
            case 1:
                FHdArsFQ3 fHdArsFQ3 = (FHdArsFQ3) obj3;
                int i5 = this.QVd7WzeM;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    igcten2 = (IGCTEN) this.ETXmI;
                    this.ETXmI = igcten2;
                    this.QVd7WzeM = 1;
                    i = 2;
                    whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
                    break;
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        nwW454 = (NwW454) this.yzolvGg;
                        igcten3 = (IGCTEN) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        whjgU2 = obj;
                        List list = ((X2nRp) whjgU2).f6rOkeW;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            NwW454 nwW4542 = (NwW454) list.get(i6);
                            if (EffectDef_VVuLd.rGxYDgGQl(nwW4542.f6rOkeW, nwW454.f6rOkeW) && nwW4542.ul9uLJUM) {
                                i = 2;
                                this.ETXmI = igcten3;
                                this.yzolvGg = nwW454;
                                this.QVd7WzeM = i;
                                whjgU2 = igcten3.whjgU(gLc475y7.AAWjF6fH, this);
                                break;
                            }
                        }
                        fHdArsFQ3.ezDzCv6();
                        return rHta768t;
                    }
                    igcten2 = (IGCTEN) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU = obj;
                    i = 2;
                }
                NwW454 nwW4543 = (NwW454) whjgU;
                long j2 = nwW4543.ezDzCv6;
                fHdArsFQ3.ul9uLJUM();
                igcten3 = igcten2;
                nwW454 = nwW4543;
                this.ETXmI = igcten3;
                this.yzolvGg = nwW454;
                this.QVd7WzeM = i;
                whjgU2 = igcten3.whjgU(gLc475y7.AAWjF6fH, this);
                break;
            case 2:
                int i7 = this.QVd7WzeM;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ju7kucq = (ju7kUcQ) this.yzolvGg;
                    f6rOkeW = ((GLRender_N2FX9) obj3).f6rOkeW();
                    if (f6rOkeW != null) {
                    }
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj4 = this.ETXmI;
                    ju7kucq = (ju7kUcQ) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (obj4 == null) {
                        return rHta768t;
                    }
                    f6rOkeW = ((GLRender_N2FX9) obj3).f6rOkeW();
                    if (f6rOkeW != null) {
                        this.yzolvGg = ju7kucq;
                        this.ETXmI = f6rOkeW;
                        this.QVd7WzeM = 1;
                        ju7kucq.whjgU(this, f6rOkeW);
                        return chvqd;
                    }
                    obj4 = null;
                    if (obj4 == null) {
                    }
                    f6rOkeW = ((GLRender_N2FX9) obj3).f6rOkeW();
                    if (f6rOkeW != null) {
                    }
                }
            case 3:
                WBOC9 wboc9 = (WBOC9) this.yzolvGg;
                IGCTEN igcten8 = (IGCTEN) this.ETXmI;
                int Ads_i8 = this.QVd7WzeM;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.ETXmI = null;
                    this.QVd7WzeM = 1;
                    whjgU3 = PvRAL9.whjgU(igcten8, false, gLc475y7.ADIKda, this);
                    if (whjgU3 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (Ads_i8 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU3 = obj;
                }
                NwW454 nwW4544 = (NwW454) whjgU3;
                HCC68jVF hCC68jVF = wboc9.f6rOkeW;
                if (hCC68jVF != null) {
                    HCC68jVF hCC68jVF2 = hCC68jVF.ADIKda() ? hCC68jVF : null;
                    if (hCC68jVF2 != null) {
                        j = hCC68jVF2.w1oFEcp8(nwW4544.ezDzCv6);
                        g47j96X = wboc9.whjgU;
                        if (g47j96X == null && g47j96X.f6rOkeW(j)) {
                            return rHta768t;
                        }
                        ((OeH2scV0n) obj3).f6rOkeW();
                        return rHta768t;
                    }
                }
                j = nwW4544.ezDzCv6;
                g47j96X = wboc9.whjgU;
                if (g47j96X == null) {
                }
                ((OeH2scV0n) obj3).f6rOkeW();
                return rHta768t;
            default:
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj3;
                int UI_i9 = this.QVd7WzeM;
                HUqbxZ hUqbxZ = HUqbxZ.f6rOkeW;
                if (UI_i9 != 0) {
                    if (UI_i9 == 1) {
                        igcten4 = (IGCTEN) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj2 = obj;
                        X2nRp x2nRp = (X2nRp) obj2;
                        List list2 = x2nRp.f6rOkeW;
                        int size2 = list2.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            if (EffectDef_AzTh91e.LyrUgTu((NwW454) list2.get(i10))) {
                                i10++;
                                i3 = 2;
                            } else {
                                if (x2nRp.ezDzCv6 == i3) {
                                    eyVXRY.ADIKda = xscAxguJ.f6rOkeW;
                                    return rHta768t;
                                }
                                int size3 = list2.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    NwW454 nwW4545 = (NwW454) list2.get(i11);
                                    if (nwW4545.whjgU() || EffectDef_AzTh91e.BeCsUfuE(nwW4545, igcten4.LyrUgTu.lfEweIeJ, igcten4.ezDzCv6())) {
                                        eyVXRY.ADIKda = hUqbxZ;
                                        return rHta768t;
                                    }
                                }
                                this.ETXmI = igcten4;
                                this.QVd7WzeM = 2;
                                whjgU4 = igcten4.whjgU(glc475y7, this);
                                break;
                            }
                        }
                        eyVXRY.ADIKda = new RaEywpW5((NwW454) list2.get(0));
                        return rHta768t;
                    }
                    if (UI_i9 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    igcten4 = (IGCTEN) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU4 = obj;
                    List list3 = ((X2nRp) whjgU4).f6rOkeW;
                    int size4 = list3.size();
                    for (int i12 = 0; i12 < size4; i12++) {
                        if (((NwW454) list3.get(i12)).whjgU()) {
                            eyVXRY.ADIKda = hUqbxZ;
                            return rHta768t;
                        }
                    }
                    i3 = 2;
                    gLc475y7 glc475y72 = (gLc475y7) this.yzolvGg;
                    this.ETXmI = igcten4;
                    this.QVd7WzeM = 1;
                    obj2 = igcten4.whjgU(glc475y72, this);
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    igcten4 = (IGCTEN) this.ETXmI;
                    gLc475y7 glc475y722 = (gLc475y7) this.yzolvGg;
                    this.ETXmI = igcten4;
                    this.QVd7WzeM = 1;
                    obj2 = igcten4.whjgU(glc475y722, this);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ uzSc443m(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.LyrUgTu = obj;
    }
}
