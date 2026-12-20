package defpackage;

/* loaded from: classes.dex */
public final class jVKWiU extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public DataModel_TXEfk3 ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ dLG4I K9OlLG;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ OeH2scV0n QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ float wZgCypW;
    public final /* synthetic */ float yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public jVKWiU(OeH2scV0n oeH2scV0n, float f, float f2, float f3, float f4, dLG4I dlg4i, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = oeH2scV0n;
        this.ETXmI = f;
        this.yzolvGg = f2;
        this.LyrUgTu = f3;
        this.wZgCypW = f4;
        this.K9OlLG = dlg4i;
        this.VqSO4Lt = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new jVKWiU(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((jVKWiU) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008a, code lost:
    
        if (defpackage.TimelineKeyframeEngine.kYyJL6z(r2, r3, r17) == UI_r6) goto L19;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DataModel_TXEfk3 tXEfk3;
        int i = this.AAWjF6fH;
        OeH2scV0n oeH2scV0n = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            final DataModel_fWKegs fwkegs = new DataModel_fWKegs();
            fwkegs.ADIKda = ((Number) oeH2scV0n.f6rOkeW()).longValue();
            final DataModel_TXEfk3 tXEfk32 = new DataModel_TXEfk3();
            G4tDHF71Z f6rOkeW = EffectDef_ts0.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, this.ETXmI, 28);
            httcPZQ httcpzq = new httcPZQ(new oz6QaakP());
            final OeH2scV0n oeH2scV0n2 = this.QVd7WzeM;
            final float f = this.yzolvGg;
            final float f2 = this.LyrUgTu;
            final float f3 = this.wZgCypW;
            final dLG4I dlg4i = this.K9OlLG;
            final bcOBOeMNL bcoboemnl = this.VqSO4Lt;
            dLG4I dlg4i2 = new dLG4I() { // from class: s0Zj7
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj2) {
                    C7xUxTg c7xUxTg = (C7xUxTg) obj2;
                    OeH2scV0n oeH2scV0n3 = OeH2scV0n.this;
                    long longValue = ((Number) oeH2scV0n3.f6rOkeW()).longValue();
                    DataModel_fWKegs fwkegs2 = fwkegs;
                    long j = fwkegs2.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (longValue != j) {
                        tXEfk32.ADIKda = true;
                        c7xUxTg.f6rOkeW();
                        return rHta768t;
                    }
                    float floatValue = (((Number) c7xUxTg.l844Z.getValue()).floatValue() * f2) + f;
                    float f4 = f3;
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, f4);
                    Float valueOf = Float.valueOf(j8bBm6Bc);
                    float f5 = TimelineKeyframeEngine.f6rOkeW;
                    bcoboemnl.setValue(valueOf);
                    dlg4i.invoke(Long.valueOf((long) j8bBm6Bc));
                    fwkegs2.ADIKda = ((Number) oeH2scV0n3.f6rOkeW()).longValue();
                    if (j8bBm6Bc > TimelineKeyframeEngine.ezDzCv6 && j8bBm6Bc < f4) {
                        return rHta768t;
                    }
                    c7xUxTg.f6rOkeW();
                    return rHta768t;
                }
            };
            this.ADIKda = tXEfk32;
            this.AAWjF6fH = 1;
            if (EffectDef_L2rF0s4.LjzdkTaiR(f6rOkeW, httcpzq, false, dlg4i2, this) != chvqd) {
                tXEfk3 = tXEfk32;
            }
            return chvqd;
        }
        if (i != 1) {
            if (i == 2) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                return RHta768t.f6rOkeW;
            }
            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tXEfk3 = this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        boolean Ads_z = tXEfk3.ADIKda;
        bcOBOeMNL bcoboemnl2 = this.VqSO4Lt;
        if (Ads_z) {
            float f4 = TimelineKeyframeEngine.f6rOkeW;
            bcoboemnl2.setValue(null);
        } else {
            this.ADIKda = null;
            this.AAWjF6fH = 2;
        }
        return RHta768t.f6rOkeW;
    }
}
