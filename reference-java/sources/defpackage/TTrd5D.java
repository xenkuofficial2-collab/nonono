package defpackage;

/* loaded from: classes.dex */
public final class TTrd5D extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ fz3a4 ETXmI;
    public final /* synthetic */ Vn6PGL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public TTrd5D(fz3a4 fz3a4Var, Vn6PGL vn6PGL, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 2;
        this.ETXmI = fz3a4Var;
        this.QVd7WzeM = vn6PGL;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Vn6PGL vn6PGL = this.QVd7WzeM;
        fz3a4 fz3a4Var = this.ETXmI;
        switch (i) {
            case 0:
                return new TTrd5D(vn6PGL, fz3a4Var, skjdi, 0);
            case 1:
                return new TTrd5D(vn6PGL, fz3a4Var, skjdi, 1);
            default:
                return new TTrd5D(fz3a4Var, vn6PGL, skjdi);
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
        return ((TTrd5D) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Vn6PGL vn6PGL = this.QVd7WzeM;
        fz3a4 fz3a4Var = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PHSQKfgDR pHSQKfgDR = new PHSQKfgDR(vn6PGL);
                    this.AAWjF6fH = 1;
                    if (fz3a4Var.f6rOkeW(pHSQKfgDR, this) == chvqd) {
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
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    RGoCLKT rGoCLKT = new RGoCLKT(vn6PGL);
                    this.AAWjF6fH = 1;
                    if (fz3a4Var.f6rOkeW(rGoCLKT, this) == chvqd) {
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
            default:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    if (fz3a4Var.f6rOkeW(vn6PGL, this) == chvqd) {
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
        }
        return chvqd;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ TTrd5D(Vn6PGL vn6PGL, fz3a4 fz3a4Var, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = vn6PGL;
        this.ETXmI = fz3a4Var;
    }
}
