package defpackage;

/* loaded from: classes.dex */
public final class JhtXb5L extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ X6v89H4g ETXmI;
    public final /* synthetic */ GDlMcAC QVd7WzeM;
    public final /* synthetic */ NwW454 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ JhtXb5L(GDlMcAC gDlMcAC, X6v89H4g x6v89H4g, NwW454 nwW454, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = gDlMcAC;
        this.ETXmI = x6v89H4g;
        this.yzolvGg = nwW454;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new JhtXb5L(this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi, 0);
            case 1:
                return new JhtXb5L(this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi, 1);
            default:
                return new JhtXb5L(this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi, 2);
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
        return ((JhtXb5L) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        NwW454 nwW454 = this.yzolvGg;
        X6v89H4g x6v89H4g = this.ETXmI;
        GDlMcAC gDlMcAC = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GXIrryl0 gXIrryl0 = new GXIrryl0(nwW454.ezDzCv6);
                    this.AAWjF6fH = 1;
                    if (gDlMcAC.whjgU(x6v89H4g, gXIrryl0, this) == chvqd) {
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
                    GXIrryl0 gXIrryl02 = new GXIrryl0(nwW454.ezDzCv6);
                    this.AAWjF6fH = 1;
                    if (gDlMcAC.whjgU(x6v89H4g, gXIrryl02, this) == chvqd) {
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
                    GXIrryl0 gXIrryl03 = new GXIrryl0(nwW454.ezDzCv6);
                    this.AAWjF6fH = 1;
                    if (gDlMcAC.whjgU(x6v89H4g, gXIrryl03, this) == chvqd) {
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
}
