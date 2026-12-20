package defpackage;

/* loaded from: classes.dex */
public final class uDIdQEC extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ eVkqRTI ETXmI;
    public final /* synthetic */ YWKho QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ uDIdQEC(YWKho yWKho, eVkqRTI evkqrti, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = yWKho;
        this.ETXmI = evkqrti;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        eVkqRTI evkqrti = this.ETXmI;
        YWKho yWKho = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new uDIdQEC(yWKho, evkqrti, skjdi, 0);
            default:
                return new uDIdQEC(yWKho, evkqrti, skjdi, 1);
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
        return ((uDIdQEC) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        eVkqRTI evkqrti = this.ETXmI;
        YWKho yWKho = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay = yWKho.l844Z;
                    Float f = new Float(KwOucc.f6rOkeW.f6rOkeW(evkqrti.ezDzCv6));
                    this.AAWjF6fH = 1;
                    if (trrdpay.l844Z(this, f) == chvqd) {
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
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay2 = yWKho.l844Z;
                    Float f2 = new Float(KwOucc.f6rOkeW.f6rOkeW(evkqrti.ezDzCv6));
                    this.AAWjF6fH = 1;
                    if (trrdpay2.l844Z(this, f2) == chvqd) {
                        break;
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
        }
        return chvqd;
    }
}
