package defpackage;

/* loaded from: classes.dex */
public final class xEkD7CmO extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ long AAWjF6fH;
    public /* synthetic */ XaeDjnlqw ADIKda;
    public final /* synthetic */ MpAp3zo ETXmI;
    public final /* synthetic */ DataModel_TXEfk3 K9OlLG;
    public final /* synthetic */ DataModel_EyVXRY LyrUgTu;
    public final /* synthetic */ Graphics_uIY5Upc QVd7WzeM;
    public final /* synthetic */ DataModel_EyVXRY VqSO4Lt;
    public final /* synthetic */ DataModel_EyVXRY wZgCypW;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public xEkD7CmO(Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, long j, DataModel_EyVXRY eyVXRY, DataModel_EyVXRY eyVXRY2, DataModel_TXEfk3 tXEfk3, DataModel_EyVXRY eyVXRY3, Skjdi skjdi) {
        super(3, skjdi);
        this.QVd7WzeM = uiy5upc;
        this.ETXmI = mpAp3zo;
        this.yzolvGg = j;
        this.LyrUgTu = eyVXRY;
        this.wZgCypW = eyVXRY2;
        this.K9OlLG = tXEfk3;
        this.VqSO4Lt = eyVXRY3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        XaeDjnlqw xaeDjnlqw = this.ADIKda;
        long j = this.AAWjF6fH;
        UI_s6jImW7A.rGxYDgGQl(obj);
        this.QVd7WzeM.HFMOOd6dn(this.ETXmI.f6rOkeW, xaeDjnlqw, j);
        long j2 = this.yzolvGg;
        DataModel_EyVXRY eyVXRY = this.LyrUgTu;
        if (j < j2) {
            eyVXRY.ADIKda = new Long(j);
        } else {
            if (j != j2) {
                this.VqSO4Lt.ADIKda = new Long(j);
                throw new d1bFw6BF();
            }
            this.wZgCypW.ADIKda = eyVXRY.ADIKda;
            this.K9OlLG.ADIKda = true;
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        DataModel_TXEfk3 tXEfk3 = this.K9OlLG;
        DataModel_EyVXRY eyVXRY = this.VqSO4Lt;
        xEkD7CmO xekd7cmo = new xEkD7CmO(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, tXEfk3, eyVXRY, (Skjdi) obj3);
        xekd7cmo.ADIKda = (XaeDjnlqw) obj;
        xekd7cmo.AAWjF6fH = longValue;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        xekd7cmo.invokeSuspend(rHta768t);
        return rHta768t;
    }
}
