package defpackage;

/* loaded from: classes.dex */
public final class FIMN2b8H extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ RbHtkTk ETXmI;
    public final /* synthetic */ clnTCv2M QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ FIMN2b8H(RbHtkTk rbHtkTk, clnTCv2M clntcv2m, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = rbHtkTk;
        this.QVd7WzeM = clntcv2m;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new FIMN2b8H(this.QVd7WzeM, this.ETXmI, skjdi, 0);
            case 1:
                return new FIMN2b8H(this.QVd7WzeM, this.ETXmI, skjdi, 1);
            case 2:
                return new FIMN2b8H(this.ETXmI, this.QVd7WzeM, skjdi, 2);
            default:
                return new FIMN2b8H(this.ETXmI, this.QVd7WzeM, skjdi, 3);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((FIMN2b8H) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return ((FIMN2b8H) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0072, code lost:
    
        if (r10 == r5) goto L43;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String XYLT2vRPP;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        clnTCv2M clntcv2m = this.QVd7WzeM;
        RbHtkTk rbHtkTk = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                    BillingSubscriptionManager.UgSSdblux();
                    umV09vRkO umv09vrko = BillingSubscriptionManager.LyrUgTu;
                    be7B4w be7b4w = new be7B4w(clntcv2m, 4, rbHtkTk);
                    this.AAWjF6fH = 1;
                    umv09vrko.ADIKda.f6rOkeW(be7b4w, this);
                    break;
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Analytics_xd5R7wH.AAWjF6fH();
                    }
                    break;
                }
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd352 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    obj = zrEd352.l844Z(this);
                    break;
                } else if (i3 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else if (i3 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                Boolean bool = (Boolean) obj;
                if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE)) {
                    XYLT2vRPP = clntcv2m.xMBzv2();
                } else if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.FALSE)) {
                    XYLT2vRPP = clntcv2m.BLW58Hib();
                } else if (bool == null) {
                    XYLT2vRPP = clntcv2m.XYLT2vRPP();
                } else {
                    Analytics_hLre3N.ADIKda();
                }
                this.AAWjF6fH = 2;
                if (RbHtkTk.whjgU(rbHtkTk, XYLT2vRPP, this) != chvqd) {
                }
                break;
            case 2:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    String r9phQ = clntcv2m.r9phQ();
                    this.AAWjF6fH = 1;
                    if (RbHtkTk.whjgU(rbHtkTk, r9phQ, this) == chvqd) {
                        break;
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            default:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    String r9phQ2 = clntcv2m.r9phQ();
                    this.AAWjF6fH = 1;
                    if (RbHtkTk.whjgU(rbHtkTk, r9phQ2, this) == chvqd) {
                        break;
                    }
                } else if (i5 != 1) {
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

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ FIMN2b8H(clnTCv2M clntcv2m, RbHtkTk rbHtkTk, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = clntcv2m;
        this.ETXmI = rbHtkTk;
    }
}
