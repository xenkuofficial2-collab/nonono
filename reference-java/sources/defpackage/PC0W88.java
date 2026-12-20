package defpackage;

/* loaded from: classes.dex */
public final class PC0W88 extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ XaeDjnlqw AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Graphics_uIY5Upc ETXmI;
    public final /* synthetic */ DataModel_EyVXRY LyrUgTu;
    public /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PC0W88(long j, Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, DataModel_EyVXRY eyVXRY, Skjdi skjdi) {
        super(3, skjdi);
        this.yzolvGg = j;
        this.ETXmI = uiy5upc;
        this.wZgCypW = mpAp3zo;
        this.LyrUgTu = eyVXRY;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        DataModel_EyVXRY eyVXRY = this.LyrUgTu;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        long j = this.yzolvGg;
        Object obj2 = this.wZgCypW;
        Graphics_uIY5Upc uiy5upc = this.ETXmI;
        switch (i) {
            case 0:
                XaeDjnlqw xaeDjnlqw = this.AAWjF6fH;
                long j2 = this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (j2 == j) {
                    uiy5upc.HFMOOd6dn(((MpAp3zo) obj2).f6rOkeW, xaeDjnlqw, j2);
                    eyVXRY.ADIKda = xaeDjnlqw;
                }
                return rHta768t;
            default:
                XaeDjnlqw xaeDjnlqw2 = this.AAWjF6fH;
                long j3 = this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                uiy5upc.HFMOOd6dn((String) obj2, xaeDjnlqw2, j3);
                if (!EffectDef_swMCD5Wa.wG8XtF(j3, j)) {
                    return rHta768t;
                }
                eyVXRY.ADIKda = new Long(j3);
                throw new d1bFw6BF();
        }
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.wZgCypW;
        XaeDjnlqw xaeDjnlqw = (XaeDjnlqw) obj;
        long longValue = ((Number) obj2).longValue();
        Skjdi skjdi = (Skjdi) obj3;
        switch (i) {
            case 0:
                DataModel_EyVXRY eyVXRY = this.LyrUgTu;
                PC0W88 pc0w88 = new PC0W88(this.yzolvGg, this.ETXmI, (MpAp3zo) obj4, eyVXRY, skjdi);
                pc0w88.AAWjF6fH = xaeDjnlqw;
                pc0w88.QVd7WzeM = longValue;
                pc0w88.invokeSuspend(rHta768t);
                break;
            default:
                long j = this.yzolvGg;
                DataModel_EyVXRY eyVXRY2 = this.LyrUgTu;
                PC0W88 pc0w882 = new PC0W88(this.ETXmI, (String) obj4, j, eyVXRY2, skjdi);
                pc0w882.AAWjF6fH = xaeDjnlqw;
                pc0w882.QVd7WzeM = longValue;
                pc0w882.invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PC0W88(Graphics_uIY5Upc uiy5upc, String str, long j, DataModel_EyVXRY eyVXRY, Skjdi skjdi) {
        super(3, skjdi);
        this.ETXmI = uiy5upc;
        this.wZgCypW = str;
        this.yzolvGg = j;
        this.LyrUgTu = eyVXRY;
    }
}
