package defpackage;

/* loaded from: classes.dex */
public final class Bljd0Etj extends ml5g8EE implements vcdmTr {
    public /* synthetic */ QG0kz0 AAWjF6fH;
    public int ADIKda;
    public /* synthetic */ tCoDq ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public /* synthetic */ jwwjB QVd7WzeM;
    public final /* synthetic */ PwOUBh wZgCypW;
    public final /* synthetic */ dBb5moj yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Bljd0Etj(dBb5moj dbb5moj, float f, PwOUBh pwOUBh, Skjdi skjdi) {
        super(4, skjdi);
        this.yzolvGg = dbb5moj;
        this.LyrUgTu = f;
        this.wZgCypW = pwOUBh;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        int i2 = 1;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            QG0kz0 qG0kz0 = this.AAWjF6fH;
            float ul9uLJUM = this.QVd7WzeM.ul9uLJUM(this.ETXmI);
            if (!Float.isNaN(ul9uLJUM)) {
                DataModel_aPtHE apthe = new DataModel_aPtHE();
                dBb5moj dbb5moj = this.yzolvGg;
                float HFMOOd6dn = Float.isNaN(((DataModel_j7erPF) dbb5moj.ul9uLJUM.AAWjF6fH).HFMOOd6dn()) ? TimelineKeyframeEngine.ezDzCv6 : ((DataModel_j7erPF) dbb5moj.ul9uLJUM.AAWjF6fH).HFMOOd6dn();
                apthe.ADIKda = HFMOOd6dn;
                zR5WOX zr5wox = new zR5WOX(qG0kz0, apthe, i2);
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ADIKda = 1;
                Object rGxYDgGQl = EffectDef_L2rF0s4.rGxYDgGQl(HFMOOd6dn, ul9uLJUM, this.LyrUgTu, this.wZgCypW, zr5wox, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (rGxYDgGQl == chvqd) {
                    return chvqd;
                }
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        float f = this.LyrUgTu;
        PwOUBh pwOUBh = this.wZgCypW;
        Bljd0Etj bljd0Etj = new Bljd0Etj(this.yzolvGg, f, pwOUBh, (Skjdi) obj4);
        bljd0Etj.AAWjF6fH = (QG0kz0) obj;
        bljd0Etj.QVd7WzeM = (jwwjB) obj2;
        bljd0Etj.ETXmI = (tCoDq) obj3;
        return bljd0Etj.invokeSuspend(RHta768t.f6rOkeW);
    }
}
