package defpackage;

/* loaded from: classes.dex */
public final class SbVl8T extends ml5g8EE implements HZG6iE9 {
    public float AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public /* synthetic */ Object ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public SbVl8T(UI_iu0 iu0Var, float f, OKFRHO okfrho, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = iu0Var;
        this.AAWjF6fH = f;
        this.yzolvGg = okfrho;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                return new SbVl8T((UI_iu0) this.ETXmI, this.AAWjF6fH, (OKFRHO) obj2, skjdi);
            default:
                SbVl8T sbVl8T = new SbVl8T((makpzB) obj2, skjdi);
                sbVl8T.ETXmI = obj;
                return sbVl8T;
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
        return ((SbVl8T) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        float wDcZsq;
        umLoksz umloksz;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.QVd7WzeM;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = 1;
                    if (trRDpaY.ezDzCv6((trRDpaY) ((UI_iu0) this.ETXmI).QVd7WzeM, new Float(this.AAWjF6fH), (OKFRHO) obj2, null, this, 12) == chvqd) {
                        break;
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            default:
                int i3 = this.QVd7WzeM;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz2 = (umLoksz) this.ETXmI;
                    wDcZsq = EffectDef_L2rF0s4.wDcZsq(umloksz2.wZgCypW());
                    umloksz = umloksz2;
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    wDcZsq = this.AAWjF6fH;
                    umloksz = (umLoksz) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                while (EffectDef_VVuLd.JDp16(umloksz)) {
                    PIA2h9l pIA2h9l = new PIA2h9l((makpzB) obj2, wDcZsq, 6);
                    this.ETXmI = umloksz;
                    this.AAWjF6fH = wDcZsq;
                    this.QVd7WzeM = 1;
                    if (EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(pIA2h9l, this) == chvqd) {
                        break;
                    }
                }
                break;
        }
        return chvqd;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public SbVl8T(makpzB makpzb, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = makpzb;
    }
}
