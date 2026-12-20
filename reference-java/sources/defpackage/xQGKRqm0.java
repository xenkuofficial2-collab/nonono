package defpackage;

/* loaded from: classes.dex */
public final class xQGKRqm0 extends ml5g8EE implements HZG6iE9 {
    public double AAWjF6fH;
    public double ADIKda;
    public long ETXmI;
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public double QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rj2oTU;
    public final /* synthetic */ long wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public xQGKRqm0(long j, long j2, int i, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = j;
        this.wZgCypW = j2;
        this.K9OlLG = i;
        this.VqSO4Lt = bcoboemnl;
        this.qLct9R1Ik = bcoboemnl2;
        this.rj2oTU = bcoboemnl3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new xQGKRqm0(this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((xQGKRqm0) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00cd, code lost:
    
        if (r1 == r8) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00cd -> B:6:0x00d0). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        double d;
        bcOBOeMNL bcoboemnl;
        double d2;
        Object QVd7WzeM;
        double d3;
        double d4;
        long longValue;
        double d5;
        double d6;
        int i = this.yzolvGg;
        bcOBOeMNL bcoboemnl2 = this.VqSO4Lt;
        bcOBOeMNL bcoboemnl3 = this.qLct9R1Ik;
        long j = this.wZgCypW;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            int i2 = Timeline_L4D3H2.whjgU;
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                long j2 = this.LyrUgTu;
                if (j2 > j) {
                    int i3 = this.K9OlLG;
                    if (i3 < 1) {
                        i3 = 1;
                    }
                    d = 1000.0d / i3;
                    double d7 = j2 - j;
                    bcoboemnl = bcoboemnl2;
                    d2 = ((Model3D_eCfmV) bcoboemnl2.getValue()).ezDzCv6;
                    if (d2 >= j2 - d || d2 < j) {
                        d2 = j;
                    }
                    tSurZN tsurzn = new tSurZN(14);
                    this.ADIKda = d;
                    this.AAWjF6fH = d7;
                    this.QVd7WzeM = d2;
                    this.yzolvGg = 1;
                    QVd7WzeM = EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(tsurzn, this);
                    if (QVd7WzeM != chvqd) {
                        d3 = d7;
                    }
                    return chvqd;
                }
            }
            return RHta768t.f6rOkeW;
        }
        if (i != 1) {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            longValue = this.ETXmI;
            d6 = this.QVd7WzeM;
            d4 = this.AAWjF6fH;
            d5 = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            Object QVd7WzeM2 = obj;
            bcoboemnl = bcoboemnl2;
            long longValue2 = ((Number) QVd7WzeM2).longValue();
            double d8 = ((longValue2 - longValue) / 1000000.0d) + d6;
            long j3 = this.LyrUgTu;
            double Ads_d9 = j3;
            if (d8 > Ads_d9) {
                d8 = ((d8 - Ads_d9) % d4) + j;
            }
            long j4 = this.wZgCypW;
            bcOBOeMNL bcoboemnl4 = bcoboemnl3;
            double Graphics_d10 = d5;
            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE((long) ((((long) ((d8 - r3) / Graphics_d10)) * Graphics_d10) + j4), j4, j3);
            Model3D_eCfmV ecfmv = (Model3D_eCfmV) bcoboemnl.getValue();
            if (ecfmv.ezDzCv6 != BeCsUfuE) {
                int i4 = Timeline_L4D3H2.whjgU;
                ((dLG4I) this.rj2oTU.getValue()).invoke(ecfmv.Jtx7w0m(BeCsUfuE));
            }
            d6 = d8;
            longValue = longValue2;
            bcoboemnl3 = bcoboemnl4;
            d5 = Graphics_d10;
            int i5 = Timeline_L4D3H2.whjgU;
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                tSurZN tsurzn2 = new tSurZN(15);
                this.ADIKda = d5;
                this.AAWjF6fH = d4;
                this.QVd7WzeM = d6;
                this.ETXmI = longValue;
                this.yzolvGg = 2;
                QVd7WzeM2 = EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(tsurzn2, this);
            }
            return RHta768t.f6rOkeW;
        }
        double UI_d11 = this.QVd7WzeM;
        d3 = this.AAWjF6fH;
        d = this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        bcoboemnl = bcoboemnl2;
        d2 = UI_d11;
        QVd7WzeM = obj;
        d4 = d3;
        longValue = ((Number) QVd7WzeM).longValue();
        d5 = d;
        d6 = d2;
        int UI_i52 = Timeline_L4D3H2.whjgU;
        if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
        }
        return RHta768t.f6rOkeW;
    }
}
