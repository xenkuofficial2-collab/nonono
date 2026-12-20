package defpackage;

/* loaded from: classes.dex */
public final class inlxaV extends ml5g8EE implements dLG4I {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ FfwSpBk QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ inlxaV(FfwSpBk ffwSpBk, Skjdi skjdi, int i) {
        super(1, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = ffwSpBk;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        int i = this.ADIKda;
        FfwSpBk ffwSpBk = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new inlxaV(ffwSpBk, skjdi, 0);
            default:
                return new inlxaV(ffwSpBk, skjdi, 1);
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = (Skjdi) obj;
        switch (i) {
        }
        return ((inlxaV) create(skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (defpackage.FfwSpBk.whjgU(UI_r6, r8) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (UI_r6.qLct9R1Ik(r8) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005c, code lost:
    
        if (UI_r6.qLct9R1Ik(r8) == r4) goto L31;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        FfwSpBk ffwSpBk = this.QVd7WzeM;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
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
                this.AAWjF6fH = 2;
                if (FfwSpBk.whjgU(ffwSpBk, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ffwSpBk.efpUr = true;
                        return rHta768t;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                this.AAWjF6fH = 2;
                break;
        }
    }
}
