package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ONYEj7 extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ long AAWjF6fH;
    public /* synthetic */ XaeDjnlqw ADIKda;
    public final /* synthetic */ MpAp3zo ETXmI;
    public final /* synthetic */ DataModel_EyVXRY K9OlLG;
    public final /* synthetic */ long LjzdkTaiR;
    public final /* synthetic */ DataModel_EyVXRY LyrUgTu;
    public final /* synthetic */ DataModel_fWKegs O6GpiiET;
    public final /* synthetic */ Graphics_uIY5Upc QVd7WzeM;
    public final /* synthetic */ TNPcmWcQq VqSO4Lt;
    public final /* synthetic */ PoseTrack_o4Evb kYyJL6z;
    public final /* synthetic */ DataModel_TXEfk3 qLct9R1Ik;
    public final /* synthetic */ DataModel_xFIPftT rGxYDgGQl;
    public final /* synthetic */ ArrayList rj2oTU;
    public final /* synthetic */ Graphics_Ug6F1ApM u7AVZt5;
    public final /* synthetic */ Integer v1apS;
    public final /* synthetic */ DataModel_fWKegs wZgCypW;
    public final /* synthetic */ EXaioM yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ONYEj7(Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, EXaioM eXaioM, DataModel_EyVXRY eyVXRY, DataModel_fWKegs fwkegs, DataModel_EyVXRY eyVXRY2, TNPcmWcQq tNPcmWcQq, DataModel_TXEfk3 tXEfk3, ArrayList arrayList, DataModel_xFIPftT xfipftt, DataModel_fWKegs fwkegs2, Integer num, long j, PoseTrack_o4Evb o4evb, Graphics_Ug6F1ApM ug6F1ApM, Skjdi skjdi) {
        super(3, skjdi);
        this.QVd7WzeM = uiy5upc;
        this.ETXmI = mpAp3zo;
        this.yzolvGg = eXaioM;
        this.LyrUgTu = eyVXRY;
        this.wZgCypW = fwkegs;
        this.K9OlLG = eyVXRY2;
        this.VqSO4Lt = tNPcmWcQq;
        this.qLct9R1Ik = tXEfk3;
        this.rj2oTU = arrayList;
        this.rGxYDgGQl = xfipftt;
        this.O6GpiiET = fwkegs2;
        this.v1apS = num;
        this.LjzdkTaiR = j;
        this.kYyJL6z = o4evb;
        this.u7AVZt5 = ug6F1ApM;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        XaeDjnlqw xaeDjnlqw = this.ADIKda;
        long j = this.AAWjF6fH;
        UI_s6jImW7A.rGxYDgGQl(obj);
        if (UnMKhv.yzolvGg(this.VqSO4Lt, this.qLct9R1Ik)) {
            throw new d1bFw6BF();
        }
        DataModel_EyVXRY eyVXRY = this.LyrUgTu;
        DataModel_yluye ul9uLJUM = this.QVd7WzeM.ul9uLJUM(this.ETXmI, this.yzolvGg, xaeDjnlqw, j, (vAoclda6) eyVXRY.ADIKda, null);
        TLjlLQ tLjlLQ = (TLjlLQ) ul9uLJUM.ADIKda;
        eyVXRY.ADIKda = (vAoclda6) ul9uLJUM.AAWjF6fH;
        DataModel_fWKegs fwkegs = this.wZgCypW;
        UnMKhv.QVd7WzeM(this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, tLjlLQ, true, j - fwkegs.ADIKda);
        fwkegs.ADIKda = j;
        DataModel_EyVXRY eyVXRY2 = this.K9OlLG;
        eyVXRY2.ADIKda = dihi0xo.whjgU((dihi0xo) eyVXRY2.ADIKda, 0L, j, 1);
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        PoseTrack_o4Evb o4evb = this.kYyJL6z;
        Graphics_Ug6F1ApM ug6F1ApM = this.u7AVZt5;
        ONYEj7 oNYEj7 = new ONYEj7(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, o4evb, ug6F1ApM, (Skjdi) obj3);
        oNYEj7.ADIKda = (XaeDjnlqw) obj;
        oNYEj7.AAWjF6fH = longValue;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        oNYEj7.invokeSuspend(rHta768t);
        return rHta768t;
    }
}
