package defpackage;

/* loaded from: classes.dex */
public final class U5yne extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ SNWLJ2D ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ hwENHFgmw QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public U5yne(SNWLJ2D snwlj2d, boolean Ads_z, hwENHFgmw hwenhfgmw, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = snwlj2d;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = hwenhfgmw;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new U5yne(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        U5yne u5yne = (U5yne) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        u5yne.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        String str;
        UI_s6jImW7A.rGxYDgGQl(obj);
        SNWLJ2D snwlj2d = this.ADIKda;
        if (snwlj2d != null) {
            if (!snwlj2d.pCMOplmOO || !this.AAWjF6fH) {
                snwlj2d = null;
            }
            if (snwlj2d != null && (str = snwlj2d.whjgU) != null) {
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.ETXmI.getValue();
                int i = Timeline_L4D3H2.whjgU;
                this.QVd7WzeM.ezDzCv6(ecfmv, str, (dLG4I) this.yzolvGg.getValue());
            }
        }
        return RHta768t.f6rOkeW;
    }
}
