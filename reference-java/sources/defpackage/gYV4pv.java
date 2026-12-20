package defpackage;

/* loaded from: classes.dex */
public final class gYV4pv extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ VYxHGpMK ETXmI;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ YwNa7r yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public gYV4pv(VYxHGpMK vYxHGpMK, YwNa7r ywNa7r, Object obj, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = vYxHGpMK;
        this.yzolvGg = ywNa7r;
        this.QVd7WzeM = obj;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        YwNa7r ywNa7r = this.yzolvGg;
        VYxHGpMK vYxHGpMK = this.ETXmI;
        switch (i) {
            case 0:
                return new gYV4pv(vYxHGpMK, ywNa7r, this.QVd7WzeM, skjdi);
            default:
                gYV4pv gyv4pv = new gYV4pv(vYxHGpMK, ywNa7r, skjdi);
                gyv4pv.QVd7WzeM = obj;
                return gyv4pv;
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
        return ((gYV4pv) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GDlMcAC gDlMcAC = this.ETXmI.yzolvGg;
                    Object obj2 = this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    if (gDlMcAC.whjgU(this.yzolvGg, obj2, this) == chvqd) {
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
                    umLoksz umloksz = (umLoksz) this.QVd7WzeM;
                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                    VYxHGpMK vYxHGpMK = this.ETXmI;
                    nioH8zx nioh8zx = vYxHGpMK.ETXmI;
                    pZwpSa pzwpsa = new pZwpSa(eyVXRY, umloksz, vYxHGpMK, this.yzolvGg, 0);
                    this.AAWjF6fH = 1;
                    if (nioh8zx.f6rOkeW(pzwpsa, this) == chvqd) {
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

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public gYV4pv(VYxHGpMK vYxHGpMK, YwNa7r ywNa7r, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = vYxHGpMK;
        this.yzolvGg = ywNa7r;
    }
}
