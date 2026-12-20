package defpackage;

/* loaded from: classes.dex */
public final class dsWbGlE extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ dsWbGlE(int i, Skjdi skjdi, int i2) {
        super(i, skjdi);
        this.ADIKda = i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new dsWbGlE(2, skjdi, 0);
            case 1:
                return new dsWbGlE(2, skjdi, 1);
            case 2:
                return new dsWbGlE(2, skjdi, 2);
            case 3:
                return new dsWbGlE(2, skjdi, 3);
            case 4:
                dsWbGlE dswbgle = new dsWbGlE(2, skjdi, 4);
                dswbgle.AAWjF6fH = ((Number) obj).intValue();
                return dswbgle;
            case 5:
                dsWbGlE dswbgle2 = new dsWbGlE(2, skjdi, 5);
                dswbgle2.AAWjF6fH = ((Number) obj).intValue();
                return dswbgle2;
            default:
                return new dsWbGlE(2, skjdi, 6);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((dsWbGlE) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((dsWbGlE) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((dsWbGlE) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((dsWbGlE) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((dsWbGlE) create(Integer.valueOf(((Number) obj).intValue()), (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((dsWbGlE) create(Integer.valueOf(((Number) obj).intValue()), (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((dsWbGlE) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x00d1, code lost:
    
        if (r8.l844Z(r7) == r5) goto L65;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                BillingSubscriptionManager zrEd352 = BillingSubscriptionManager.f6rOkeW;
                this.AAWjF6fH = 2;
                if (BillingSubscriptionManager.f6rOkeW(this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd353 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    obj = zrEd353.l844Z(this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                if (!EffectDef_kpF3wsvz.efpUr(obj, Boolean.TRUE)) {
                    return rHta768t;
                }
                BillingSubscriptionManager.yzolvGg.VqSO4Lt(NwOykyBI.f6rOkeW);
                return rHta768t;
            case 2:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd354 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    return zrEd354.l844Z(this) == chvqd ? chvqd : rHta768t;
                }
                if (i4 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    BillingSubscriptionManager zrEd355 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    return BillingSubscriptionManager.f6rOkeW(this) == chvqd ? chvqd : rHta768t;
                }
                if (i5 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Boolean.valueOf(this.AAWjF6fH > 0);
            case 5:
                int i6 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Boolean.valueOf(i6 > 0);
            default:
                int i7 = this.AAWjF6fH;
                if (i7 != 0) {
                    if (i7 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                BillingSubscriptionManager zrEd356 = BillingSubscriptionManager.f6rOkeW;
                this.AAWjF6fH = 1;
                Object l844Z = zrEd356.l844Z(this);
                return l844Z == chvqd ? chvqd : l844Z;
        }
    }
}
