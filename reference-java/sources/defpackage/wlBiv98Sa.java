package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class wlBiv98Sa extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public float ETXmI;
    public int K9OlLG;
    public final /* synthetic */ xIoW1C LjzdkTaiR;
    public float LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public long QVd7WzeM;
    public int VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL efpUr;
    public final /* synthetic */ long kYyJL6z;
    public final /* synthetic */ bcOBOeMNL nccOKIk2y;
    public /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ float rGxYDgGQl;
    public final /* synthetic */ int rj2oTU;
    public final /* synthetic */ bcOBOeMNL u7AVZt5;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public final /* synthetic */ bcOBOeMNL wG8XtF;
    public int wZgCypW;
    public float yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public wlBiv98Sa(int i, float f, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, xIoW1C xiow1c, long j, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, Skjdi skjdi) {
        super(2, skjdi);
        this.rj2oTU = i;
        this.rGxYDgGQl = f;
        this.O6GpiiET = bcoboemnl;
        this.v1apS = bcoboemnl2;
        this.LjzdkTaiR = xiow1c;
        this.kYyJL6z = j;
        this.u7AVZt5 = bcoboemnl3;
        this.nccOKIk2y = bcoboemnl4;
        this.efpUr = bcoboemnl5;
        this.wG8XtF = bcoboemnl6;
    }

    public static final float QVd7WzeM(long j, NwW454 nwW454, bcOBOeMNL bcoboemnl, xIoW1C xiow1c, long j2, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, float f) {
        GXIrryl0 ezDzCv6;
        DataModel_yluye pCMOplmOO = PoseTrack_uoUWWh.pCMOplmOO(f, (List) bcoboemnl.getValue());
        if (pCMOplmOO == null || (ezDzCv6 = PoseTrack_uoUWWh.ezDzCv6(j2, ((GXIrryl0) pCMOplmOO.ADIKda).f6rOkeW, j, xiow1c, bcoboemnl2, bcoboemnl3, bcoboemnl4)) == null) {
            return Float.MAX_VALUE;
        }
        long j3 = ezDzCv6.f6rOkeW;
        GXIrryl0 ezDzCv62 = PoseTrack_uoUWWh.ezDzCv6(j2, ((GXIrryl0) pCMOplmOO.AAWjF6fH).f6rOkeW, j, xiow1c, bcoboemnl2, bcoboemnl3, bcoboemnl4);
        if (ezDzCv62 == null) {
            return Float.MAX_VALUE;
        }
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(ezDzCv62.f6rOkeW, j3);
        float UgSSdblux = GXIrryl0.UgSSdblux(HFMOOd6dn);
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (UgSSdblux >= 0.001f) {
            f2 = EffectDef_p54LN8d.j8bBm6Bc(v9PYFr2V.ezDzCv6(Float.intBitsToFloat((int) (GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, j3) & 4294967295L)), Float.intBitsToFloat((int) (HFMOOd6dn >> 32)) * Float.intBitsToFloat((int) (GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, j3) >> 32)), (int) (HFMOOd6dn & 4294967295L)) / GXIrryl0.UgSSdblux(HFMOOd6dn), TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        return GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, GXIrryl0.pCMOplmOO(j3, GXIrryl0.ADIKda(HFMOOd6dn, f2))));
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        wlBiv98Sa wlbiv98sa = new wlBiv98Sa(this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, skjdi);
        wlbiv98sa.qLct9R1Ik = obj;
        return wlbiv98sa;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((wlBiv98Sa) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0198 A[Catch: all -> 0x01b3, TryCatch #0 {all -> 0x01b3, blocks: (B:10:0x018a, B:11:0x0192, B:13:0x0198, B:18:0x01bb, B:24:0x01c4, B:26:0x01c8, B:30:0x01de, B:32:0x01f2, B:34:0x0200, B:35:0x020c, B:36:0x0217, B:38:0x015a), top: B:9:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01de A[Catch: all -> 0x01b3, TryCatch #0 {all -> 0x01b3, blocks: (B:10:0x018a, B:11:0x0192, B:13:0x0198, B:18:0x01bb, B:24:0x01c4, B:26:0x01c8, B:30:0x01de, B:32:0x01f2, B:34:0x0200, B:35:0x020c, B:36:0x0217, B:38:0x015a), top: B:9:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x017c -> B:9:0x018a). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        RHta768t rHta768t;
        bcOBOeMNL bcoboemnl;
        shc8cS shc8cs;
        cHVQD chvqd;
        int i;
        int i2;
        wlBiv98Sa wlbiv98sa;
        float f;
        float QVd7WzeM;
        IGCTEN igcten;
        float JYycKj;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        NwW454 nwW454;
        int i3;
        long j;
        Object obj2;
        Throwable th;
        ?? r15;
        Object whjgU2;
        cHVQD chvqd2;
        int i4;
        NwW454 nwW4542;
        Iterator it;
        IGCTEN igcten2 = (IGCTEN) this.qLct9R1Ik;
        int i5 = this.VqSO4Lt;
        bcOBOeMNL bcoboemnl4 = this.efpUr;
        bcOBOeMNL bcoboemnl5 = this.nccOKIk2y;
        bcOBOeMNL bcoboemnl6 = this.u7AVZt5;
        xIoW1C xiow1c = this.LjzdkTaiR;
        bcOBOeMNL bcoboemnl7 = this.v1apS;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl8 = this.O6GpiiET;
        bcOBOeMNL bcoboemnl9 = this.wG8XtF;
        int i6 = this.rj2oTU;
        cHVQD chvqd3 = cHVQD.ADIKda;
        if (i5 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.qLct9R1Ik = igcten2;
            this.VqSO4Lt = 1;
            whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
            if (whjgU == chvqd3) {
                return chvqd3;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i7 = this.K9OlLG;
                int Ads_i8 = this.wZgCypW;
                float f2 = this.LyrUgTu;
                float f3 = this.yzolvGg;
                float f4 = this.ETXmI;
                long j2 = this.QVd7WzeM;
                NwW454 nwW4543 = this.AAWjF6fH;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    float f5 = f3;
                    float f6 = f2;
                    rHta768t = rHta768t2;
                    xIoW1C xiow1c2 = xiow1c;
                    chvqd2 = chvqd3;
                    long j3 = j2;
                    bcoboemnl3 = bcoboemnl9;
                    bcoboemnl = bcoboemnl8;
                    int UI_i9 = Ads_i8;
                    IGCTEN igcten3 = igcten2;
                    NwW454 nwW4544 = nwW4543;
                    whjgU2 = obj;
                    wlbiv98sa = this;
                    i2 = i6;
                    bcoboemnl2 = bcoboemnl7;
                    i3 = i7;
                    i = 1;
                    try {
                        Iterator it2 = ((X2nRp) whjgU2).f6rOkeW.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                i4 = i3;
                                nwW4542 = null;
                                break;
                            }
                            ?? next = it2.next();
                            it = it2;
                            nwW4542 = next;
                            i4 = i3;
                            if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) next).f6rOkeW, nwW4544.f6rOkeW)) {
                                break;
                            }
                            it2 = it;
                            i3 = i4;
                        }
                        NwW454 nwW4545 = nwW4542;
                        if (nwW4545 == null || !nwW4545.ul9uLJUM) {
                            bcoboemnl3.setValue(null);
                            return rHta768t;
                        }
                        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(nwW4545.ezDzCv6, nwW4544.ezDzCv6)) > wlbiv98sa.rGxYDgGQl) {
                            i4 = i;
                        }
                        if (i4 != 0) {
                            bcOBOeMNL bcoboemnl10 = bcoboemnl4;
                            bcOBOeMNL bcoboemnl11 = bcoboemnl5;
                            GXIrryl0 UgSSdblux = PoseTrack_uoUWWh.UgSSdblux(wlbiv98sa.kYyJL6z, nwW4545.ezDzCv6, j3, xiow1c2, bcoboemnl6, bcoboemnl10, bcoboemnl11);
                            bcoboemnl4 = bcoboemnl10;
                            bcoboemnl5 = bcoboemnl11;
                            if (UgSSdblux != null) {
                                float HFMOOd6dn = PoseTrack_uoUWWh.HFMOOd6dn(UgSSdblux.f6rOkeW, (List) bcoboemnl2.getValue());
                                if (UI_i9 != 0) {
                                    JsI7OgD jsI7OgD = (JsI7OgD) bcoboemnl.getValue();
                                    jsI7OgD.whjgU(jsI7OgD.l844Z, HFMOOd6dn, i2);
                                } else {
                                    JsI7OgD jsI7OgD2 = (JsI7OgD) bcoboemnl.getValue();
                                    jsI7OgD2.whjgU(jsI7OgD2.UgSSdblux, HFMOOd6dn, i2);
                                }
                            }
                        }
                        nwW4545.f6rOkeW();
                        j = j3;
                        xiow1c = xiow1c2;
                        chvqd = chvqd2;
                        nwW454 = nwW4544;
                        JYycKj = f6;
                        QVd7WzeM = f5;
                        igcten = igcten3;
                        f = f4;
                        r15 = UI_i9;
                        i3 = i4;
                        wlbiv98sa.qLct9R1Ik = igcten;
                        wlbiv98sa.AAWjF6fH = nwW454;
                        wlbiv98sa.QVd7WzeM = j;
                        wlbiv98sa.ETXmI = f;
                        wlbiv98sa.yzolvGg = QVd7WzeM;
                        wlbiv98sa.LyrUgTu = JYycKj;
                        wlbiv98sa.wZgCypW = r15;
                        wlbiv98sa.K9OlLG = i3;
                        NwW454 nwW4546 = nwW454;
                        wlbiv98sa.VqSO4Lt = 2;
                        whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, wlbiv98sa);
                        float UI_f7 = f;
                        chvqd2 = chvqd;
                        if (whjgU2 == chvqd2) {
                            return chvqd2;
                        }
                        igcten3 = igcten;
                        UI_i9 = r15;
                        nwW4544 = nwW4546;
                        f4 = UI_f7;
                        f6 = JYycKj;
                        xiow1c2 = xiow1c;
                        f5 = QVd7WzeM;
                        j3 = j;
                        Iterator it22 = ((X2nRp) whjgU2).f6rOkeW.iterator();
                        while (true) {
                            if (it22.hasNext()) {
                            }
                            it22 = it;
                            i3 = i4;
                        }
                        NwW454 nwW45452 = nwW4542;
                        if (nwW45452 == null) {
                            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(nwW45452.ezDzCv6, nwW4544.ezDzCv6)) > wlbiv98sa.rGxYDgGQl) {
                            }
                            if (i4 != 0) {
                            }
                            nwW45452.f6rOkeW();
                            j = j3;
                            xiow1c = xiow1c2;
                            chvqd = chvqd2;
                            nwW454 = nwW4544;
                            JYycKj = f6;
                            QVd7WzeM = f5;
                            igcten = igcten3;
                            f = f4;
                            r15 = UI_i9;
                            i3 = i4;
                            wlbiv98sa.qLct9R1Ik = igcten;
                            wlbiv98sa.AAWjF6fH = nwW454;
                            wlbiv98sa.QVd7WzeM = j;
                            wlbiv98sa.ETXmI = f;
                            wlbiv98sa.yzolvGg = QVd7WzeM;
                            wlbiv98sa.LyrUgTu = JYycKj;
                            wlbiv98sa.wZgCypW = r15;
                            wlbiv98sa.K9OlLG = i3;
                            NwW454 nwW45462 = nwW454;
                            wlbiv98sa.VqSO4Lt = 2;
                            whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, wlbiv98sa);
                            float f72 = f;
                            chvqd2 = chvqd;
                            if (whjgU2 == chvqd2) {
                            }
                        }
                        bcoboemnl3.setValue(null);
                        return rHta768t;
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = null;
                        bcoboemnl3.setValue(obj2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bcoboemnl3 = bcoboemnl9;
                    obj2 = null;
                    bcoboemnl3.setValue(obj2);
                    throw th;
                }
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        }
        NwW454 nwW4547 = (NwW454) whjgU;
        long j4 = igcten2.LyrUgTu.lfEweIeJ;
        long floatToRawIntBits = (Float.floatToRawIntBits((int) (j4 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j4 >> 32)) << 32);
        JsI7OgD jsI7OgD3 = (JsI7OgD) bcoboemnl8.getValue();
        Gygsa5xIX gygsa5xIX = jsI7OgD3.l844Z;
        Gygsa5xIX gygsa5xIX2 = jsI7OgD3.UgSSdblux;
        shc8cS shc8cs2 = jsI7OgD3.ul9uLJUM;
        rHta768t = rHta768t2;
        float f8 = jsI7OgD3.HFMOOd6dn;
        bcoboemnl = bcoboemnl8;
        long j5 = jsI7OgD3.pCMOplmOO;
        float ETXmI = gygsa5xIX.ETXmI(j5) + f8;
        shc8cS shc8cs3 = shc8cS.PERCENTAGE;
        if (shc8cs2 == shc8cs3) {
            shc8cs = shc8cs2;
            ETXmI = (ETXmI / 100.0f) * i6;
        } else {
            shc8cs = shc8cs2;
        }
        chvqd = chvqd3;
        shc8cS shc8cs4 = shc8cs;
        i = 1;
        float QVd7WzeM2 = QVd7WzeM(floatToRawIntBits, nwW4547, bcoboemnl7, xiow1c, this.kYyJL6z, bcoboemnl6, bcoboemnl5, bcoboemnl4, ETXmI);
        float ETXmI2 = gygsa5xIX2.ETXmI(j5) + f8;
        if (shc8cs4 == shc8cs3) {
            i2 = i6;
            ETXmI2 = (ETXmI2 / 100.0f) * i2;
        } else {
            i2 = i6;
        }
        wlbiv98sa = this;
        f = QVd7WzeM2;
        QVd7WzeM = QVd7WzeM(floatToRawIntBits, nwW4547, bcoboemnl7, xiow1c, wlbiv98sa.kYyJL6z, bcoboemnl6, bcoboemnl5, bcoboemnl4, ETXmI2);
        igcten = igcten2;
        JYycKj = igcten.JYycKj(22.0f);
        if (Math.min(f, QVd7WzeM) > JYycKj) {
            return rHta768t;
        }
        boolean Ads_z = f <= QVd7WzeM;
        nwW4547.f6rOkeW();
        bcoboemnl2 = bcoboemnl7;
        bcoboemnl3 = bcoboemnl9;
        bcoboemnl3.setValue(Boolean.valueOf(Ads_z));
        jsI7OgD3.ADIKda.invoke((Ads_z ? jsI7OgD3.l844Z : gygsa5xIX2).f6rOkeW);
        nwW454 = nwW4547;
        i3 = 0;
        j = floatToRawIntBits;
        r15 = Ads_z;
        wlbiv98sa.qLct9R1Ik = igcten;
        wlbiv98sa.AAWjF6fH = nwW454;
        wlbiv98sa.QVd7WzeM = j;
        wlbiv98sa.ETXmI = f;
        wlbiv98sa.yzolvGg = QVd7WzeM;
        wlbiv98sa.LyrUgTu = JYycKj;
        wlbiv98sa.wZgCypW = r15;
        wlbiv98sa.K9OlLG = i3;
        NwW454 nwW454622 = nwW454;
        wlbiv98sa.VqSO4Lt = 2;
        whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, wlbiv98sa);
        float f722 = f;
        chvqd2 = chvqd;
        if (whjgU2 == chvqd2) {
        }
    }
}
