package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class v07j7V1Mg extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public DataModel_TXEfk3 ETXmI;
    public float K9OlLG;
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public float LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public DataModel_fWKegs QVd7WzeM;
    public long VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL efpUr;
    public final /* synthetic */ DataModel_rDGEZzxE kYyJL6z;
    public final /* synthetic */ bcOBOeMNL nccOKIk2y;
    public int qLct9R1Ik;
    public final /* synthetic */ kOZGlkKc rGxYDgGQl;
    public /* synthetic */ Object rj2oTU;
    public final /* synthetic */ bcOBOeMNL u7AVZt5;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public final /* synthetic */ bcOBOeMNL wG8XtF;
    public float wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public v07j7V1Mg(kOZGlkKc kozglkkc, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, Skjdi skjdi) {
        super(2, skjdi);
        this.rGxYDgGQl = kozglkkc;
        this.O6GpiiET = bcoboemnl;
        this.v1apS = bcoboemnl2;
        this.LjzdkTaiR = bcoboemnl3;
        this.kYyJL6z = rdgezzxe;
        this.u7AVZt5 = bcoboemnl4;
        this.nccOKIk2y = bcoboemnl5;
        this.efpUr = bcoboemnl6;
        this.wG8XtF = bcoboemnl7;
    }

    public static final void QVd7WzeM(IGCTEN igcten, long j, float f, float f2, bcOBOeMNL bcoboemnl, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl2, long j2) {
        float intBitsToFloat = (Float.intBitsToFloat((int) (j2 >> 32)) - (((int) (igcten.LyrUgTu.lfEweIeJ >> 32)) / 2.0f)) - Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (j2 & 4294967295L)) - (((int) (igcten.LyrUgTu.lfEweIeJ & 4294967295L)) / 2.0f)) - Float.intBitsToFloat((int) (j & 4294967295L));
        int size = ((List) bcoboemnl.getValue()).size();
        int i = -1;
        if (size > 0 && intBitsToFloat2 < TimelineKeyframeEngine.ezDzCv6) {
            double d = intBitsToFloat;
            float hypot = (float) Math.hypot(d, intBitsToFloat2);
            if (hypot >= f && hypot <= f2) {
                i = EffectDef_p54LN8d.Nz1TwXGk((int) ((180.0f - ((((float) Math.atan2(-intBitsToFloat2, d)) * 180.0f) / 3.1415927f)) / (180.0f / size)), 0, size - 1);
            }
        }
        if (i != rdgezzxe.HFMOOd6dn()) {
            rdgezzxe.ADIKda(i);
            dLG4I dlg4i = (dLG4I) bcoboemnl2.getValue();
            tvjmYNh9j tvjmynh9j = (tvjmYNh9j) BVWVeKmIb.rhcemTaC((List) bcoboemnl.getValue(), i);
            dlg4i.invoke(tvjmynh9j != null ? Long.valueOf(tvjmynh9j.whjgU) : null);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        v07j7V1Mg v07j7v1mg = new v07j7V1Mg(this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, skjdi);
        v07j7v1mg.rj2oTU = obj;
        return v07j7v1mg;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((v07j7V1Mg) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x009b, code lost:
    
        if (r1 == r10) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0236 A[Catch: all -> 0x0220, TRY_LEAVE, TryCatch #0 {all -> 0x0220, blocks: (B:19:0x020c, B:24:0x022d, B:33:0x0236), top: B:18:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0308  */
    /* JADX WARN: Type inference failed for: r14v11, types: [DataModel_TXEfk3, DataModel_fWKegs] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x02d4 -> B:72:0x02d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01f1 -> B:11:0x004c). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        bcOBOeMNL bcoboemnl;
        DataModel_TXEfk3 tXEfk3;
        Object ADIKda;
        DataModel_fWKegs fwkegs;
        NwW454 nwW454;
        int i;
        cHVQD chvqd;
        gLc475y7 glc475y7;
        RHta768t rHta768t;
        char c;
        boolean Ads_z;
        DataModel_fWKegs fwkegs2;
        NwW454 nwW4542;
        DataModel_TXEfk3 tXEfk32;
        int i2;
        float JYycKj;
        float JYycKj2;
        gLc475y7 glc475y72;
        long j;
        DataModel_rDGEZzxE rdgezzxe;
        long j2;
        cHVQD chvqd2;
        Object obj2;
        bcOBOeMNL bcoboemnl2;
        float f;
        NwW454 nwW4543;
        int i3;
        Object whjgU2;
        Iterator it;
        DataModel_TXEfk3 tXEfk33;
        Object obj3;
        NwW454 nwW4544;
        bcOBOeMNL bcoboemnl3;
        Object obj4;
        ?? r14;
        gLc475y7 glc475y73;
        Object whjgU3;
        Object obj5;
        Iterator it2;
        float f2;
        IGCTEN igcten;
        Object obj6;
        NwW454 nwW4545;
        bcOBOeMNL bcoboemnl4;
        long j3;
        IGCTEN igcten2;
        tvjmYNh9j tvjmynh9j;
        IGCTEN igcten3 = (IGCTEN) this.rj2oTU;
        int i4 = this.qLct9R1Ik;
        gLc475y7 glc475y74 = gLc475y7.AAWjF6fH;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl5 = this.efpUr;
        bcOBOeMNL bcoboemnl6 = this.O6GpiiET;
        bcOBOeMNL bcoboemnl7 = this.u7AVZt5;
        DataModel_rDGEZzxE rdgezzxe2 = this.kYyJL6z;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        Skjdi skjdi = null;
        cHVQD chvqd3 = cHVQD.ADIKda;
        if (i4 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.rj2oTU = igcten3;
            this.qLct9R1Ik = 1;
            whjgU = PvRAL9.whjgU(igcten3, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else if (i4 == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    i2 = this.yzolvGg;
                    tXEfk32 = this.ETXmI;
                    fwkegs2 = this.QVd7WzeM;
                    nwW4542 = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    chvqd = chvqd3;
                    glc475y7 = glc475y74;
                    whjgU2 = obj;
                    rHta768t = rHta768t2;
                    c = ' ';
                    it = ((X2nRp) whjgU2).f6rOkeW.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            tXEfk33 = tXEfk32;
                            obj3 = null;
                            break;
                        }
                        obj3 = it.next();
                        tXEfk33 = tXEfk32;
                        if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj3).f6rOkeW, nwW4542.f6rOkeW)) {
                            break;
                        }
                        tXEfk32 = tXEfk33;
                    }
                    nwW4544 = (NwW454) obj3;
                    if (nwW4544 == null) {
                        Ads_z = true;
                    } else {
                        fwkegs2.ADIKda = nwW4544.ezDzCv6;
                        if (nwW4544.ul9uLJUM) {
                            tXEfk32 = tXEfk33;
                            this.rj2oTU = igcten3;
                            this.AAWjF6fH = nwW4542;
                            this.QVd7WzeM = fwkegs2;
                            this.ETXmI = tXEfk32;
                            this.yzolvGg = i2;
                            this.qLct9R1Ik = 3;
                            whjgU2 = igcten3.whjgU(glc475y7, this);
                            if (whjgU2 == chvqd) {
                                return chvqd;
                            }
                            it = ((X2nRp) whjgU2).f6rOkeW.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                }
                                tXEfk32 = tXEfk33;
                            }
                            nwW4544 = (NwW454) obj3;
                            if (nwW4544 == null) {
                            }
                        } else {
                            Ads_z = true;
                            tXEfk33.ADIKda = true;
                        }
                    }
                    fwkegs = fwkegs2;
                    tXEfk3 = tXEfk33;
                    boolean z2 = (Float.intBitsToFloat((int) (fwkegs.ADIKda >> c)) >= TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (fwkegs.ADIKda & 4294967295L)) < TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (fwkegs.ADIKda >> c)) > ((float) ((int) (igcten3.LyrUgTu.lfEweIeJ >> c))) || Float.intBitsToFloat((int) (fwkegs.ADIKda & 4294967295L)) > ((float) ((int) (igcten3.LyrUgTu.lfEweIeJ & 4294967295L)))) ? false : Ads_z;
                    if (tXEfk3.ADIKda && z2) {
                        ((OeH2scV0n) this.v1apS.getValue()).f6rOkeW();
                    }
                    return rHta768t;
                }
                if (i4 != 4) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = this.VqSO4Lt;
                JYycKj2 = this.K9OlLG;
                JYycKj = this.wZgCypW;
                f = this.LyrUgTu;
                int i5 = this.yzolvGg;
                nwW4543 = this.AAWjF6fH;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    chvqd2 = chvqd3;
                    glc475y73 = glc475y74;
                    bcoboemnl2 = bcoboemnl6;
                    rHta768t = rHta768t2;
                    i3 = i5;
                    obj5 = null;
                    rdgezzxe = rdgezzxe2;
                    whjgU3 = obj;
                    float f4 = JYycKj;
                    float f5 = f;
                    it2 = ((X2nRp) whjgU3).f6rOkeW.iterator();
                    obj2 = obj5;
                    while (true) {
                        if (it2.hasNext()) {
                            f2 = JYycKj2;
                            igcten = igcten3;
                            bcoboemnl3 = bcoboemnl7;
                            obj6 = null;
                            break;
                        }
                        try {
                            try {
                                obj6 = it2.next();
                                f2 = JYycKj2;
                                igcten = igcten3;
                                if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj6).f6rOkeW, nwW4543.f6rOkeW)) {
                                    break;
                                }
                                JYycKj2 = f2;
                                igcten3 = igcten;
                                bcoboemnl7 = bcoboemnl3;
                                obj2 = null;
                            } catch (Throwable th) {
                                th = th;
                                obj4 = null;
                                bcoboemnl3.setValue(Boolean.FALSE);
                                rdgezzxe.ADIKda(-1);
                                ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                                throw th;
                            }
                            bcoboemnl3 = bcoboemnl7;
                        } catch (Throwable th2) {
                            th = th2;
                            bcoboemnl3 = bcoboemnl7;
                        }
                    }
                    nwW4545 = (NwW454) obj6;
                    if (nwW4545 != null) {
                        tvjmynh9j = null;
                        obj4 = null;
                    } else {
                        try {
                            try {
                                QVd7WzeM(igcten2, j3, f5, f4, bcoboemnl2, this.kYyJL6z, bcoboemnl4, nwW4545.ezDzCv6);
                                if (nwW4545.ul9uLJUM) {
                                    nwW4545.f6rOkeW();
                                    JYycKj2 = f2;
                                    glc475y72 = glc475y73;
                                    igcten3 = igcten2;
                                    JYycKj = f4;
                                    r14 = 0;
                                    j2 = j3;
                                    bcoboemnl7 = bcoboemnl3;
                                    f = f5;
                                    this.rj2oTU = igcten3;
                                    this.AAWjF6fH = nwW4543;
                                    this.QVd7WzeM = r14;
                                    this.ETXmI = r14;
                                    this.yzolvGg = i3;
                                    this.LyrUgTu = f;
                                    this.wZgCypW = JYycKj;
                                    this.K9OlLG = JYycKj2;
                                    this.VqSO4Lt = j2;
                                    this.qLct9R1Ik = 4;
                                    glc475y73 = glc475y72;
                                    whjgU3 = igcten3.whjgU(glc475y73, this);
                                    obj5 = r14;
                                    if (whjgU3 == chvqd2) {
                                        return chvqd2;
                                    }
                                    float f42 = JYycKj;
                                    float f52 = f;
                                    it2 = ((X2nRp) whjgU3).f6rOkeW.iterator();
                                    obj2 = obj5;
                                    while (true) {
                                        if (it2.hasNext()) {
                                        }
                                        JYycKj2 = f2;
                                        igcten3 = igcten;
                                        bcoboemnl7 = bcoboemnl3;
                                        obj2 = null;
                                    }
                                    nwW4545 = (NwW454) obj6;
                                    if (nwW4545 != null) {
                                    }
                                } else {
                                    tvjmynh9j = (tvjmYNh9j) BVWVeKmIb.rhcemTaC((List) bcoboemnl2.getValue(), rdgezzxe.HFMOOd6dn());
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bcoboemnl3.setValue(Boolean.FALSE);
                                rdgezzxe.ADIKda(-1);
                                ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                                throw th;
                            }
                            bcoboemnl5 = bcoboemnl4;
                        } catch (Throwable th4) {
                            th = th4;
                            bcoboemnl5 = bcoboemnl4;
                        }
                        bcoboemnl4 = bcoboemnl5;
                        j3 = j2;
                        igcten2 = igcten;
                        obj4 = null;
                    }
                    bcoboemnl3.setValue(Boolean.FALSE);
                    rdgezzxe.ADIKda(-1);
                    ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                    if (tvjmynh9j != null) {
                        ((dLG4I) this.wG8XtF.getValue()).invoke(new Long(tvjmynh9j.whjgU));
                        return rHta768t;
                    }
                    return rHta768t;
                } catch (Throwable th5) {
                    th = th5;
                    rdgezzxe = rdgezzxe2;
                    bcoboemnl3 = bcoboemnl7;
                    obj4 = null;
                    bcoboemnl3.setValue(Boolean.FALSE);
                    rdgezzxe.ADIKda(-1);
                    ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                    throw th;
                }
            }
            tXEfk3 = this.ETXmI;
            fwkegs = this.QVd7WzeM;
            NwW454 nwW4546 = this.AAWjF6fH;
            UI_s6jImW7A.rGxYDgGQl(obj);
            ADIKda = obj;
            nwW454 = nwW4546;
            bcoboemnl = bcoboemnl6;
            i = ADIKda != null ? 1 : 0;
            if (i != 0 || ((List) bcoboemnl.getValue()).isEmpty()) {
                chvqd = chvqd3;
                glc475y7 = glc475y74;
                rHta768t = rHta768t2;
                c = ' ';
                if (i != 0) {
                    Ads_z = true;
                    if (Float.intBitsToFloat((int) (fwkegs.ADIKda >> c)) >= TimelineKeyframeEngine.ezDzCv6) {
                    }
                    if (tXEfk3.ADIKda) {
                    }
                    return rHta768t;
                }
                fwkegs2 = fwkegs;
                nwW4542 = nwW454;
                tXEfk32 = tXEfk3;
                i2 = i;
                this.rj2oTU = igcten3;
                this.AAWjF6fH = nwW4542;
                this.QVd7WzeM = fwkegs2;
                this.ETXmI = tXEfk32;
                this.yzolvGg = i2;
                this.qLct9R1Ik = 3;
                whjgU2 = igcten3.whjgU(glc475y7, this);
                if (whjgU2 == chvqd) {
                }
                it = ((X2nRp) whjgU2).f6rOkeW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                    tXEfk32 = tXEfk33;
                }
                nwW4544 = (NwW454) obj3;
                if (nwW4544 == null) {
                }
                fwkegs = fwkegs2;
                tXEfk3 = tXEfk33;
                if (Float.intBitsToFloat((int) (fwkegs.ADIKda >> c)) >= TimelineKeyframeEngine.ezDzCv6) {
                }
                if (tXEfk3.ADIKda) {
                    ((OeH2scV0n) this.v1apS.getValue()).f6rOkeW();
                }
                return rHta768t;
            }
            float JYycKj3 = igcten3.JYycKj(38.0f);
            JYycKj = igcten3.JYycKj(100.0f);
            JYycKj2 = igcten3.JYycKj(4.0f);
            HCC68jVF hCC68jVF = this.rGxYDgGQl.f6rOkeW;
            try {
                try {
                    if (hCC68jVF != null) {
                        if (!hCC68jVF.ADIKda()) {
                            hCC68jVF = null;
                        }
                        if (hCC68jVF != null) {
                            HCC68jVF v1apS = Timeline_lEaEuxc.v1apS(hCC68jVF);
                            glc475y72 = glc475y74;
                            float K9OlLG = ((int) (hCC68jVF.K9OlLG() >> 32)) / 2.0f;
                            rHta768t = rHta768t2;
                            long HyZdy = v1apS.HyZdy(hCC68jVF, (Float.floatToRawIntBits(((int) (hCC68jVF.K9OlLG() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(K9OlLG) << 32));
                            float intBitsToFloat = Float.intBitsToFloat((int) (HyZdy >> 32));
                            float K9OlLG2 = (int) (v1apS.K9OlLG() >> 32);
                            float f6 = JYycKj + JYycKj2;
                            float j8bBm6Bc = (K9OlLG2 < f6 * 2.0f ? K9OlLG2 / 2.0f : EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, f6, K9OlLG2 - f6)) - intBitsToFloat;
                            float intBitsToFloat2 = f6 - Float.intBitsToFloat((int) (HyZdy & 4294967295L));
                            if (intBitsToFloat2 >= TimelineKeyframeEngine.ezDzCv6) {
                                f3 = intBitsToFloat2;
                            }
                            j = (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                            GXIrryl0 gXIrryl0 = new GXIrryl0(j);
                            bcOBOeMNL bcoboemnl8 = this.LjzdkTaiR;
                            bcoboemnl8.setValue(gXIrryl0);
                            long j4 = ((GXIrryl0) bcoboemnl8.getValue()).f6rOkeW;
                            rdgezzxe2.ADIKda(-1);
                            bcoboemnl7.setValue(Boolean.TRUE);
                            ((K77fg) this.nccOKIk2y.getValue()).f6rOkeW(0);
                            j2 = j4;
                            chvqd2 = chvqd3;
                            obj2 = null;
                            rdgezzxe = rdgezzxe2;
                            bcOBOeMNL bcoboemnl9 = bcoboemnl;
                            QVd7WzeM(igcten3, j2, JYycKj3, JYycKj, bcoboemnl9, this.kYyJL6z, bcoboemnl5, fwkegs.ADIKda);
                            bcoboemnl2 = bcoboemnl9;
                            f = JYycKj3;
                            nwW4543 = nwW454;
                            i3 = i;
                            r14 = obj2;
                            this.rj2oTU = igcten3;
                            this.AAWjF6fH = nwW4543;
                            this.QVd7WzeM = r14;
                            this.ETXmI = r14;
                            this.yzolvGg = i3;
                            this.LyrUgTu = f;
                            this.wZgCypW = JYycKj;
                            this.K9OlLG = JYycKj2;
                            this.VqSO4Lt = j2;
                            this.qLct9R1Ik = 4;
                            glc475y73 = glc475y72;
                            whjgU3 = igcten3.whjgU(glc475y73, this);
                            obj5 = r14;
                            if (whjgU3 == chvqd2) {
                            }
                            float f422 = JYycKj;
                            float f522 = f;
                            it2 = ((X2nRp) whjgU3).f6rOkeW.iterator();
                            obj2 = obj5;
                            while (true) {
                                if (it2.hasNext()) {
                                }
                                JYycKj2 = f2;
                                igcten3 = igcten;
                                bcoboemnl7 = bcoboemnl3;
                                obj2 = null;
                            }
                            nwW4545 = (NwW454) obj6;
                            if (nwW4545 != null) {
                            }
                            bcoboemnl3.setValue(Boolean.FALSE);
                            rdgezzxe.ADIKda(-1);
                            ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                            if (tvjmynh9j != null) {
                            }
                            return rHta768t;
                        }
                    }
                    QVd7WzeM(igcten3, j2, JYycKj3, JYycKj, bcoboemnl9, this.kYyJL6z, bcoboemnl5, fwkegs.ADIKda);
                    bcoboemnl2 = bcoboemnl9;
                    f = JYycKj3;
                    nwW4543 = nwW454;
                    i3 = i;
                    r14 = obj2;
                    this.rj2oTU = igcten3;
                    this.AAWjF6fH = nwW4543;
                    this.QVd7WzeM = r14;
                    this.ETXmI = r14;
                    this.yzolvGg = i3;
                    this.LyrUgTu = f;
                    this.wZgCypW = JYycKj;
                    this.K9OlLG = JYycKj2;
                    this.VqSO4Lt = j2;
                    this.qLct9R1Ik = 4;
                    glc475y73 = glc475y72;
                    whjgU3 = igcten3.whjgU(glc475y73, this);
                    obj5 = r14;
                    if (whjgU3 == chvqd2) {
                    }
                    float f4222 = JYycKj;
                    float f5222 = f;
                    it2 = ((X2nRp) whjgU3).f6rOkeW.iterator();
                    obj2 = obj5;
                    while (true) {
                        if (it2.hasNext()) {
                        }
                        JYycKj2 = f2;
                        igcten3 = igcten;
                        bcoboemnl7 = bcoboemnl3;
                        obj2 = null;
                    }
                    nwW4545 = (NwW454) obj6;
                    if (nwW4545 != null) {
                    }
                    bcoboemnl3.setValue(Boolean.FALSE);
                    rdgezzxe.ADIKda(-1);
                    ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                    if (tvjmynh9j != null) {
                    }
                    return rHta768t;
                } catch (Throwable th6) {
                    th = th6;
                    obj4 = obj2;
                    bcoboemnl3 = bcoboemnl7;
                    bcoboemnl3.setValue(Boolean.FALSE);
                    rdgezzxe.ADIKda(-1);
                    ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                    throw th;
                }
                j2 = j4;
                chvqd2 = chvqd3;
                obj2 = null;
                rdgezzxe = rdgezzxe2;
                bcOBOeMNL bcoboemnl92 = bcoboemnl;
            } catch (Throwable th7) {
                th = th7;
                rdgezzxe = rdgezzxe2;
                bcoboemnl3 = bcoboemnl7;
                obj4 = null;
                bcoboemnl3.setValue(Boolean.FALSE);
                rdgezzxe.ADIKda(-1);
                ((dLG4I) bcoboemnl5.getValue()).invoke(obj4);
                throw th;
            }
            glc475y72 = glc475y74;
            rHta768t = rHta768t2;
            j = 0;
            GXIrryl0 gXIrryl02 = new GXIrryl0(j);
            bcOBOeMNL bcoboemnl82 = this.LjzdkTaiR;
            bcoboemnl82.setValue(gXIrryl02);
            long j42 = ((GXIrryl0) bcoboemnl82.getValue()).f6rOkeW;
            rdgezzxe2.ADIKda(-1);
            bcoboemnl7.setValue(Boolean.TRUE);
            ((K77fg) this.nccOKIk2y.getValue()).f6rOkeW(0);
        }
        NwW454 nwW4547 = (NwW454) whjgU;
        DataModel_fWKegs fwkegs3 = new DataModel_fWKegs();
        bcoboemnl = bcoboemnl6;
        fwkegs3.ADIKda = nwW4547.ezDzCv6;
        DataModel_TXEfk3 tXEfk34 = new DataModel_TXEfk3();
        cS32FiX94 cs32fix94 = new cS32FiX94(fwkegs3, tXEfk34, nwW4547, skjdi, 2);
        tXEfk3 = tXEfk34;
        this.rj2oTU = igcten3;
        this.AAWjF6fH = nwW4547;
        this.QVd7WzeM = fwkegs3;
        this.ETXmI = tXEfk3;
        this.qLct9R1Ik = 2;
        ADIKda = igcten3.ADIKda(280L, cs32fix94, this);
        if (ADIKda != chvqd3) {
            fwkegs = fwkegs3;
            nwW454 = nwW4547;
            if (ADIKda != null) {
            }
            if (i != 0) {
            }
            chvqd = chvqd3;
            glc475y7 = glc475y74;
            rHta768t = rHta768t2;
            c = ' ';
            if (i != 0) {
            }
        }
        return chvqd3;
    }
}
