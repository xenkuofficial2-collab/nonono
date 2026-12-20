package defpackage;

/* loaded from: classes.dex */
public final class Uohzf extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public long QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uohzf(J6Ksu1 j6Ksu1, String str, long j, daAp3zg daap3zg, FfwSpBk ffwSpBk, fcjID4v fcjid4v, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = j6Ksu1;
        this.yzolvGg = str;
        this.QVd7WzeM = j;
        this.LyrUgTu = daap3zg;
        this.wZgCypW = ffwSpBk;
        this.K9OlLG = fcjid4v;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        switch (i) {
            case 0:
                return new Uohzf((R7ZJN) obj5, (Model3D_eCfmV) obj4, (bcOBOeMNL) obj3, (DataModel_j7erPF) obj2, skjdi);
            default:
                return new Uohzf((J6Ksu1) this.ETXmI, (String) obj5, this.QVd7WzeM, (daAp3zg) obj4, (FfwSpBk) obj3, (fcjID4v) obj2, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Uohzf) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0171  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0148 -> B:32:0x014b). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        R7ZJN r7zjn;
        Object QVd7WzeM;
        long longValue;
        Object obj2;
        int i = this.ADIKda;
        Object obj3 = this.LyrUgTu;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.K9OlLG;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) obj6;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    r7zjn = (R7ZJN) obj5;
                    if (r7zjn != null) {
                        int i3 = Timeline_L4D3H2.whjgU;
                        if (((Boolean) bcoboemnl.getValue()).booleanValue() && r7zjn.ezDzCv6 > TimelineKeyframeEngine.ezDzCv6) {
                            tSurZN tsurzn = new tSurZN(12);
                            this.ETXmI = r7zjn;
                            this.AAWjF6fH = 1;
                            QVd7WzeM = EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(tsurzn, this);
                            if (QVd7WzeM == chvqd) {
                            }
                        }
                    }
                } else if (i2 == 1) {
                    r7zjn = (R7ZJN) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    QVd7WzeM = obj;
                } else if (i2 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    longValue = this.QVd7WzeM;
                    r7zjn = (R7ZJN) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Object QVd7WzeM2 = obj;
                    long longValue2 = ((Number) QVd7WzeM2).longValue();
                    int i4 = Timeline_L4D3H2.whjgU;
                    float HFMOOd6dn = j7erpf.HFMOOd6dn();
                    HsZSY hsZSY = ((Model3D_eCfmV) obj3).ul9uLJUM.qLct9R1Ik;
                    float f = (((longValue2 - longValue) / 1.0E9f) * hsZSY.whjgU) + HFMOOd6dn;
                    if (hsZSY.ezDzCv6) {
                        float f2 = r7zjn.ezDzCv6;
                        if (f > f2) {
                            f = f2;
                        }
                        if (f >= f2) {
                            bcoboemnl.setValue(Boolean.FALSE);
                        }
                    } else {
                        f %= r7zjn.ezDzCv6;
                    }
                    j7erpf.ADIKda(f);
                    longValue = longValue2;
                    int i5 = Timeline_L4D3H2.whjgU;
                    if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                        tSurZN tsurzn2 = new tSurZN(13);
                        this.ETXmI = r7zjn;
                        this.QVd7WzeM = longValue;
                        this.AAWjF6fH = 2;
                        QVd7WzeM2 = EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(tsurzn2, this);
                        if (QVd7WzeM2 == chvqd) {
                        }
                        long longValue22 = ((Number) QVd7WzeM2).longValue();
                        int i42 = Timeline_L4D3H2.whjgU;
                        float HFMOOd6dn2 = j7erpf.HFMOOd6dn();
                        HsZSY hsZSY2 = ((Model3D_eCfmV) obj3).ul9uLJUM.qLct9R1Ik;
                        float f3 = (((longValue22 - longValue) / 1.0E9f) * hsZSY2.whjgU) + HFMOOd6dn2;
                        if (hsZSY2.ezDzCv6) {
                        }
                        j7erpf.ADIKda(f3);
                        longValue = longValue22;
                        int UI_i52 = Timeline_L4D3H2.whjgU;
                        if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                        }
                    }
                    break;
                }
                longValue = ((Number) QVd7WzeM).longValue();
                int i522 = Timeline_L4D3H2.whjgU;
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                }
                break;
            default:
                fcjID4v fcjid4v = (fcjID4v) obj6;
                String str = (String) obj5;
                FfwSpBk ffwSpBk = (FfwSpBk) obj4;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    J6Ksu1 j6Ksu1 = (J6Ksu1) this.ETXmI;
                    long j = this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    j6Ksu1.getClass();
                    if (str.length() == 0 || daAp3zg.ezDzCv6(j)) {
                        obj2 = null;
                    } else {
                        obj2 = EffectDef_kpF3wsvz.K54fJgGL(j6Ksu1.f6rOkeW, new S0zrp61M(j6Ksu1, new V9dTzQ(str, j, j6Ksu1, null), skjdi, 15), this);
                    }
                    if (obj2 == chvqd) {
                    }
                } else if (i6 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    obj2 = obj;
                }
                daAp3zg daap3zg = (daAp3zg) obj2;
                if (daap3zg != null) {
                    long j2 = daap3zg.f6rOkeW;
                    long HFMOOd6dn3 = PoseTrack_ATPsxy9L.HFMOOd6dn(fcjid4v.ETXmI((int) (j2 >> 32)), fcjid4v.ETXmI((int) (j2 & 4294967295L)));
                    if (!daAp3zg.f6rOkeW(HFMOOd6dn3, (daAp3zg) obj3) && EffectDef_kpF3wsvz.efpUr(ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH, str) && fcjid4v == ffwSpBk.whjgU) {
                        ffwSpBk.ezDzCv6.invoke(FfwSpBk.l844Z(ffwSpBk.yzolvGg().f6rOkeW, HFMOOd6dn3));
                        ffwSpBk.v1apS = new daAp3zg(HFMOOd6dn3);
                    }
                }
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uohzf(R7ZJN r7zjn, Model3D_eCfmV ecfmv, bcOBOeMNL bcoboemnl, DataModel_j7erPF j7erpf, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = r7zjn;
        this.LyrUgTu = ecfmv;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = j7erpf;
    }
}
