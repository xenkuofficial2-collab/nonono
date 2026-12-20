package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class h4H6InyB extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ h4H6InyB(Object obj, Object obj2, Object obj3, Object obj4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = obj3;
        this.K9OlLG = obj4;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.K9OlLG;
        switch (i) {
            case 0:
                h4H6InyB h4h6inyb = new h4H6InyB((ptLakm) this.yzolvGg, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) obj4, skjdi, 0);
                h4h6inyb.ETXmI = obj;
                return h4h6inyb;
            case 1:
                h4H6InyB h4h6inyb2 = new h4H6InyB((dLG4I) this.yzolvGg, (OeH2scV0n) obj3, (OeH2scV0n) obj2, (HZG6iE9) obj4, skjdi, 1);
                h4h6inyb2.ETXmI = obj;
                return h4h6inyb2;
            default:
                h4H6InyB h4h6inyb3 = new h4H6InyB((umLoksz) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi);
                h4h6inyb3.ETXmI = obj;
                return h4h6inyb3;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        IGCTEN igcten = (IGCTEN) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((h4H6InyB) create(igcten, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0189, code lost:
    
        if (r7 != r8) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x017c, code lost:
    
        if (r7 == r8) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
    
        if (r4.ul9uLJUM == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        if (r4 == r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r2 == r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0119, code lost:
    
        if (r0 == r8) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[Catch: CancellationException -> 0x00b8, TryCatch #1 {CancellationException -> 0x00b8, blocks: (B:40:0x00b1, B:42:0x011d, B:44:0x0125, B:46:0x0131, B:48:0x013d, B:50:0x0140, B:53:0x0143, B:55:0x0149, B:60:0x00c5, B:62:0x00f6, B:64:0x00fa, B:70:0x00cf, B:72:0x00e7, B:76:0x00dc), top: B:34:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0189 -> B:78:0x018e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0077 -> B:11:0x007b). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        Object whjgU2;
        CancellationException cancellationException;
        int i;
        Object obj2;
        IGCTEN igcten;
        Object whjgU3;
        Object ul9uLJUM;
        NwW454 nwW454;
        Object ETXmI;
        Object whjgU4;
        lbPc7RGt0 udFZ2CUi;
        Object whjgU5;
        h4H6InyB h4h6inyb = this;
        int i2 = h4h6inyb.AAWjF6fH;
        boolean Ads_z = false;
        boolean z2 = 0;
        gLc475y7 glc475y7 = gLc475y7.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = h4h6inyb.K9OlLG;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj4 = h4h6inyb.LyrUgTu;
        int i3 = 2;
        Object obj5 = h4h6inyb.wZgCypW;
        boolean z3 = true;
        z3 = true;
        CancellationException cancellationException2 = null;
        switch (i2) {
            case 0:
                ptLakm ptlakm = (ptLakm) h4h6inyb.yzolvGg;
                IGCTEN igcten2 = (IGCTEN) h4h6inyb.ETXmI;
                int i4 = h4h6inyb.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    h4h6inyb.ETXmI = igcten2;
                    h4h6inyb.QVd7WzeM = 1;
                    whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, h4h6inyb);
                    break;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        whjgU2 = obj;
                        X2nRp x2nRp = (X2nRp) whjgU2;
                        List list = x2nRp.f6rOkeW;
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((NwW454) it.next()).whjgU()) {
                                    return rHta768t;
                                }
                            }
                        }
                        if (list == null || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            int i5 = z2;
                            while (it2.hasNext()) {
                                CancellationException cancellationException3 = cancellationException2;
                                if (((NwW454) it2.next()).ul9uLJUM && (i5 = i5 + 1) < 0) {
                                    oq9Xze3p.VIhQS3();
                                    throw cancellationException3;
                                }
                                cancellationException2 = cancellationException3;
                            }
                            cancellationException = cancellationException2;
                            i = i5;
                        } else {
                            cancellationException = cancellationException2;
                            i = z2;
                        }
                        if (i >= i3) {
                            ptlakm.QVd7WzeM = z3;
                            float qLct9R1Ik = PoseTrack_m6rBuRHqC.qLct9R1Ik(x2nRp);
                            obj2 = obj5;
                            long K9OlLG = PoseTrack_m6rBuRHqC.K9OlLG(x2nRp);
                            long LyrUgTu = PoseTrack_m6rBuRHqC.LyrUgTu(x2nRp, z2);
                            if (qLct9R1Ik != 1.0f) {
                                ((HZG6iE9) ((bcOBOeMNL) obj4).getValue()).invoke(new Float(((Number) ((bcOBOeMNL) obj2).getValue()).floatValue() * qLct9R1Ik), new GXIrryl0(LyrUgTu));
                            }
                            if (!GXIrryl0.ul9uLJUM(K9OlLG, 0L)) {
                                ((dLG4I) ((bcOBOeMNL) obj3).getValue()).invoke(new GXIrryl0(K9OlLG));
                            }
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((NwW454) it3.next()).f6rOkeW();
                            }
                        } else {
                            obj2 = obj5;
                        }
                        if (list != null && list.isEmpty()) {
                            return rHta768t;
                        }
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            if (((NwW454) it4.next()).ul9uLJUM) {
                                h4h6inyb = this;
                                obj5 = obj2;
                                cancellationException2 = cancellationException;
                                Ads_z = false;
                                i3 = 2;
                                z3 = true;
                                h4h6inyb.ETXmI = igcten2;
                                h4h6inyb.QVd7WzeM = i3;
                                whjgU2 = igcten2.whjgU(glc475y7, h4h6inyb);
                                z2 = Ads_z;
                                break;
                            }
                        }
                        return rHta768t;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                ptlakm.QVd7WzeM = false;
                h4h6inyb.ETXmI = igcten2;
                h4h6inyb.QVd7WzeM = i3;
                whjgU2 = igcten2.whjgU(glc475y7, h4h6inyb);
                z2 = Ads_z;
                break;
            case 1:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj5;
                int i6 = h4h6inyb.QVd7WzeM;
                try {
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                IGCTEN igcten3 = (IGCTEN) h4h6inyb.ETXmI;
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                igcten = igcten3;
                                ETXmI = obj;
                                if (!((Boolean) ETXmI).booleanValue()) {
                                    oeH2scV0n.f6rOkeW();
                                    return rHta768t;
                                }
                                List list2 = igcten.LyrUgTu.wG8XtF.f6rOkeW;
                                int size = list2.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    NwW454 nwW4542 = (NwW454) list2.get(i7);
                                    if (EffectDef_AzTh91e.LyrUgTu(nwW4542)) {
                                        nwW4542.f6rOkeW();
                                    }
                                }
                                ((OeH2scV0n) obj4).f6rOkeW();
                                return rHta768t;
                            }
                            igcten = (IGCTEN) h4h6inyb.ETXmI;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            ul9uLJUM = obj;
                            nwW454 = (NwW454) ul9uLJUM;
                            if (nwW454 != null) {
                                return rHta768t;
                            }
                            ((dLG4I) h4h6inyb.yzolvGg).invoke(new GXIrryl0(nwW454.ezDzCv6));
                            long j = nwW454.f6rOkeW;
                            yw3oPFkX yw3opfkx = new yw3oPFkX(z3 ? 1 : 0, (HZG6iE9) obj3);
                            h4h6inyb.ETXmI = igcten;
                            h4h6inyb.QVd7WzeM = 3;
                            ETXmI = StY3WZPBH.ETXmI(igcten, j, yw3opfkx, h4h6inyb);
                            break;
                        } else {
                            igcten = (IGCTEN) h4h6inyb.ETXmI;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            whjgU3 = obj;
                        }
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        igcten = (IGCTEN) h4h6inyb.ETXmI;
                        h4h6inyb.ETXmI = igcten;
                        h4h6inyb.QVd7WzeM = 1;
                        whjgU3 = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, h4h6inyb);
                        if (whjgU3 == chvqd) {
                            return chvqd;
                        }
                    }
                    long j2 = ((NwW454) whjgU3).f6rOkeW;
                    h4h6inyb.ETXmI = igcten;
                    h4h6inyb.QVd7WzeM = 2;
                    ul9uLJUM = StY3WZPBH.ul9uLJUM(igcten, j2, h4h6inyb);
                    if (ul9uLJUM == chvqd) {
                        return chvqd;
                    }
                    nwW454 = (NwW454) ul9uLJUM;
                    if (nwW454 != null) {
                    }
                } catch (CancellationException e) {
                    oeH2scV0n.f6rOkeW();
                    throw e;
                }
            default:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
                IGCTEN igcten4 = (IGCTEN) h4h6inyb.ETXmI;
                int Ads_i8 = h4h6inyb.QVd7WzeM;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    h4h6inyb.ETXmI = igcten4;
                    h4h6inyb.QVd7WzeM = 1;
                    whjgU4 = PvRAL9.whjgU(igcten4, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, h4h6inyb);
                    break;
                } else {
                    if (Ads_i8 != 1) {
                        if (Ads_i8 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        udFZ2CUi = (lbPc7RGt0) h4h6inyb.yzolvGg;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            whjgU5 = obj;
                            NwW454 nwW4543 = (NwW454) BVWVeKmIb.Jtx7w0m(((X2nRp) whjgU5).f6rOkeW);
                            if (nwW4543 != null) {
                                nwW4543.f6rOkeW();
                                break;
                            }
                            return rHta768t;
                        } finally {
                            udFZ2CUi.f6rOkeW(null);
                            bcoboemnl2.setValue(Boolean.FALSE);
                        }
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU4 = obj;
                }
                ((NwW454) whjgU4).f6rOkeW();
                bcoboemnl2.setValue(Boolean.TRUE);
                ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW();
                udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj3, null, null, new XV0gxQ(bcoboemnl, (Skjdi) null), 3);
                h4h6inyb.ETXmI = igcten4;
                h4h6inyb.yzolvGg = udFZ2CUi;
                h4h6inyb.QVd7WzeM = 2;
                whjgU5 = igcten4.whjgU(glc475y7, h4h6inyb);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public h4H6InyB(umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = 2;
        this.K9OlLG = umloksz;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
    }
}
