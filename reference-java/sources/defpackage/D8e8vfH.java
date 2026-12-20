package defpackage;

/* loaded from: classes.dex */
public final class D8e8vfH extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ VJuqY7Vsp QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ D8e8vfH(VJuqY7Vsp vJuqY7Vsp, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = vJuqY7Vsp;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        VJuqY7Vsp vJuqY7Vsp = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new D8e8vfH(vJuqY7Vsp, skjdi, 0);
            default:
                return new D8e8vfH(vJuqY7Vsp, skjdi, 1);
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
        return ((D8e8vfH) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        VJuqY7Vsp vJuqY7Vsp = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_x1Yof7A x1yof7a = vJuqY7Vsp.ADIKda;
                    this.AAWjF6fH = 1;
                    Object HFMOOd6dn = x1yof7a.efpUr.HFMOOd6dn(this);
                    if (HFMOOd6dn != chvqd) {
                        HFMOOd6dn = rHta768t;
                    }
                    if (HFMOOd6dn == chvqd) {
                        break;
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_x1Yof7A x1yof7a2 = vJuqY7Vsp.ADIKda;
                    this.AAWjF6fH = 1;
                    Object l844Z = x1yof7a2.wG8XtF.l844Z(this);
                    if (l844Z != chvqd) {
                        l844Z = rHta768t;
                    }
                    if (l844Z == chvqd) {
                        break;
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
        }
        return chvqd;
    }
}
