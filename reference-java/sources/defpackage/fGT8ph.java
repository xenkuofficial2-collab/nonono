package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fGT8ph extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ long AAWjF6fH;
    public /* synthetic */ XaeDjnlqw ADIKda;
    public final /* synthetic */ DataModel_TXEfk3 ETXmI;
    public final /* synthetic */ DataModel_TXEfk3 LyrUgTu;
    public final /* synthetic */ ArrayList QVd7WzeM;
    public final /* synthetic */ TNPcmWcQq yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public fGT8ph(ArrayList arrayList, DataModel_TXEfk3 tXEfk3, TNPcmWcQq tNPcmWcQq, DataModel_TXEfk3 tXEfk32, Skjdi skjdi) {
        super(3, skjdi);
        this.QVd7WzeM = arrayList;
        this.ETXmI = tXEfk3;
        this.yzolvGg = tNPcmWcQq;
        this.LyrUgTu = tXEfk32;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        XaeDjnlqw xaeDjnlqw = this.ADIKda;
        long j = this.AAWjF6fH;
        UI_s6jImW7A.rGxYDgGQl(obj);
        if (UnMKhv.yzolvGg(this.yzolvGg, this.LyrUgTu)) {
            throw new d1bFw6BF();
        }
        ArrayList arrayList = this.QVd7WzeM;
        if (arrayList.size() == 8) {
            arrayList.remove(0);
            this.ETXmI.ADIKda = true;
        }
        arrayList.add(new DataModel_yluye(xaeDjnlqw, new Long(j)));
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        TNPcmWcQq tNPcmWcQq = this.yzolvGg;
        DataModel_TXEfk3 tXEfk3 = this.LyrUgTu;
        fGT8ph fgt8ph = new fGT8ph(this.QVd7WzeM, this.ETXmI, tNPcmWcQq, tXEfk3, (Skjdi) obj3);
        fgt8ph.ADIKda = (XaeDjnlqw) obj;
        fgt8ph.AAWjF6fH = longValue;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        fgt8ph.invokeSuspend(rHta768t);
        return rHta768t;
    }
}
