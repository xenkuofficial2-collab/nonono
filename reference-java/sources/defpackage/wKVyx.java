package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class wKVyx extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public long ETXmI;
    public final /* synthetic */ XNqlM46 K9OlLG;
    public /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ DataModel_rDGEZzxE rj2oTU;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public wKVyx(bcOBOeMNL bcoboemnl, XNqlM46 xNqlM46, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl4, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = xNqlM46;
        this.VqSO4Lt = bcoboemnl2;
        this.qLct9R1Ik = bcoboemnl3;
        this.rj2oTU = rdgezzxe;
        this.rGxYDgGQl = bcoboemnl4;
    }

    public static final void QVd7WzeM(long j, NwW454 nwW454, int i, IGCTEN igcten, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, long j2) {
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(GXIrryl0.pCMOplmOO(j, j2), nwW454.ezDzCv6);
        DataModel_yluye yluyeVar = (DataModel_yluye) ((List) bcoboemnl.getValue()).get(i);
        DzgBfVgY dzgBfVgY = (DzgBfVgY) yluyeVar.ADIKda;
        DzgBfVgY dzgBfVgY2 = (DzgBfVgY) yluyeVar.AAWjF6fH;
        float JYycKj = igcten.JYycKj(6.0f);
        float intBitsToFloat = Float.intBitsToFloat((int) (HFMOOd6dn >> 32));
        float f = ((int) (((YycEtMW9G) bcoboemnl2.getValue()).f6rOkeW >> 32)) - JYycKj;
        if (f < JYycKj) {
            f = JYycKj;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, JYycKj, f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (HFMOOd6dn & 4294967295L));
        float f2 = ((int) (((YycEtMW9G) bcoboemnl2.getValue()).f6rOkeW & 4294967295L)) - JYycKj;
        if (f2 < JYycKj) {
            f2 = JYycKj;
        }
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat2, JYycKj, f2);
        dzgBfVgY.f6rOkeW(EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj((((j8bBm6Bc / ((int) (((YycEtMW9G) bcoboemnl2.getValue()).f6rOkeW >> 32))) - 0.15f) / 0.7f) * 1000.0f), dzgBfVgY.rGxYDgGQl()), ((Number) bcoboemnl3.getValue()).longValue());
        dzgBfVgY2.f6rOkeW(EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj((((j8bBm6Bc2 / ((int) (((YycEtMW9G) bcoboemnl2.getValue()).f6rOkeW & 4294967295L))) - 0.15f) / 0.7f) * 1000.0f), dzgBfVgY2.rGxYDgGQl()), ((Number) bcoboemnl3.getValue()).longValue());
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        wKVyx wkvyx = new wKVyx(this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, skjdi);
        wkvyx.LyrUgTu = obj;
        return wkvyx;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((wKVyx) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        NwW454 nwW454;
        Object next;
        RHta768t rHta768t;
        cHVQD chvqd;
        Integer num;
        int intValue;
        long f6rOkeW;
        Object l844Z;
        cHVQD chvqd2;
        NwW454 nwW4542;
        final IGCTEN igcten = (IGCTEN) this.LyrUgTu;
        int i = this.yzolvGg;
        final bcOBOeMNL bcoboemnl = this.VqSO4Lt;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        final bcOBOeMNL bcoboemnl2 = this.wZgCypW;
        cHVQD chvqd3 = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.LyrUgTu = igcten;
            this.yzolvGg = 1;
            whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
            if (whjgU == chvqd3) {
                return chvqd3;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t2;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f6rOkeW = this.ETXmI;
                intValue = this.QVd7WzeM;
                nwW454 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                l844Z = obj;
                rHta768t = rHta768t2;
                chvqd2 = chvqd3;
                final long j = f6rOkeW;
                final int i2 = intValue;
                nwW4542 = (NwW454) l844Z;
                if (nwW4542 != null) {
                    this.rj2oTU.ADIKda(i2);
                    ((dLG4I) this.rGxYDgGQl.getValue()).invoke(((DzgBfVgY) ((DataModel_yluye) ((List) bcoboemnl2.getValue()).get(i2)).ADIKda).getKey());
                    QVd7WzeM(j, nwW454, i2, igcten, bcoboemnl2, this.qLct9R1Ik, bcoboemnl, nwW4542.ezDzCv6);
                    long j2 = nwW4542.f6rOkeW;
                    final NwW454 nwW4543 = nwW454;
                    final bcOBOeMNL bcoboemnl3 = this.qLct9R1Ik;
                    dLG4I dlg4i = new dLG4I() { // from class: uwTvpsp92
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj2) {
                            NwW454 nwW4544 = (NwW454) obj2;
                            nwW4544.f6rOkeW();
                            wKVyx.QVd7WzeM(j, nwW4543, i2, igcten, bcoboemnl2, bcoboemnl3, bcoboemnl, nwW4544.ezDzCv6);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    this.LyrUgTu = null;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = i2;
                    this.ETXmI = j;
                    this.yzolvGg = 3;
                    if (StY3WZPBH.ETXmI(igcten, j2, dlg4i, this) == chvqd2) {
                        return chvqd2;
                    }
                }
                return rHta768t;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        }
        nwW454 = (NwW454) whjgU;
        vga4y9f vga4y9fVar = (vga4y9f) oq9Xze3p.udFZ2CUi((List) bcoboemnl2.getValue()).iterator();
        boolean Ads_z = vga4y9fVar.QVd7WzeM;
        XNqlM46 xNqlM46 = this.K9OlLG;
        bcOBOeMNL bcoboemnl4 = this.qLct9R1Ik;
        if (Ads_z) {
            next = vga4y9fVar.next();
            if (vga4y9fVar.QVd7WzeM) {
                rHta768t = rHta768t2;
                chvqd = chvqd3;
                float UgSSdblux = GXIrryl0.UgSSdblux(GXIrryl0.HFMOOd6dn(PoseTrack_ZxLEdimD.f6rOkeW(xNqlM46, bcoboemnl2, bcoboemnl, bcoboemnl4, ((Number) next).intValue()), nwW454.ezDzCv6));
                do {
                    Object next2 = vga4y9fVar.next();
                    float UgSSdblux2 = GXIrryl0.UgSSdblux(GXIrryl0.HFMOOd6dn(PoseTrack_ZxLEdimD.f6rOkeW(xNqlM46, bcoboemnl2, bcoboemnl, bcoboemnl4, ((Number) next2).intValue()), nwW454.ezDzCv6));
                    if (Float.compare(UgSSdblux, UgSSdblux2) > 0) {
                        UgSSdblux = UgSSdblux2;
                        next = next2;
                    }
                } while (vga4y9fVar.QVd7WzeM);
                num = (Integer) next;
                if (num != null) {
                    intValue = num.intValue();
                    if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(PoseTrack_ZxLEdimD.f6rOkeW(xNqlM46, bcoboemnl2, bcoboemnl, bcoboemnl4, intValue), nwW454.ezDzCv6)) <= igcten.JYycKj(18.0f) && ((int) (((YycEtMW9G) bcoboemnl4.getValue()).f6rOkeW >> 32)) > 0 && ((int) (((YycEtMW9G) bcoboemnl4.getValue()).f6rOkeW & 4294967295L)) > 0) {
                        f6rOkeW = PoseTrack_ZxLEdimD.f6rOkeW(xNqlM46, bcoboemnl2, bcoboemnl, bcoboemnl4, intValue);
                        nwW454.f6rOkeW();
                        long j3 = nwW454.f6rOkeW;
                        kqX6QuKU kqx6quku = new kqX6QuKU(1);
                        this.LyrUgTu = igcten;
                        this.AAWjF6fH = nwW454;
                        this.QVd7WzeM = intValue;
                        this.ETXmI = f6rOkeW;
                        this.yzolvGg = 2;
                        l844Z = StY3WZPBH.l844Z(igcten, j3, kqx6quku, this);
                        chvqd2 = chvqd;
                        if (l844Z == chvqd2) {
                            return chvqd2;
                        }
                        final long j4 = f6rOkeW;
                        final int i22 = intValue;
                        nwW4542 = (NwW454) l844Z;
                        if (nwW4542 != null) {
                        }
                    }
                }
                return rHta768t;
            }
            rHta768t = rHta768t2;
        } else {
            rHta768t = rHta768t2;
            next = null;
        }
        chvqd = chvqd3;
        num = (Integer) next;
        if (num != null) {
        }
        return rHta768t;
    }
}
