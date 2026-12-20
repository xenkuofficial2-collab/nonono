package defpackage;

/* loaded from: classes.dex */
public final class AHkuHVK extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ double ETXmI;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public AHkuHVK(bcOBOeMNL bcoboemnl, double d, int i, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = d;
        this.yzolvGg = i;
        this.LyrUgTu = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new AHkuHVK(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((AHkuHVK) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int intValue;
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            Integer num = (Integer) bcoboemnl.getValue();
            if (num != null) {
                intValue = num.intValue();
                this.ADIKda = intValue;
                this.AAWjF6fH = 1;
                Object nccOKIk2y = EffectDef_vg0.nccOKIk2y(350L, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (nccOKIk2y == chvqd) {
                    return chvqd;
                }
            }
            return rHta768t;
        }
        if (i != 1) {
            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        intValue = this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        bcoboemnl.setValue(null);
        dLG4I dlg4i = (dLG4I) this.LyrUgTu.getValue();
        double d = intValue / this.ETXmI;
        double pow = Math.pow(10.0d, this.yzolvGg);
        dlg4i.invoke(Double.valueOf(Math.rint(d * pow) / pow));
        return rHta768t;
    }
}
