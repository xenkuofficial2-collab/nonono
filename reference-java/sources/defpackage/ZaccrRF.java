package defpackage;

/* loaded from: classes.dex */
public final class ZaccrRF extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public DataModel_xFIPftT ADIKda;
    public final /* synthetic */ DataModel_xFIPftT ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ boolean wZgCypW;
    public final /* synthetic */ gJtZui6 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ZaccrRF(DataModel_xFIPftT xfipftt, gJtZui6 gjtzui6, Object obj, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = xfipftt;
        this.yzolvGg = gjtzui6;
        this.LyrUgTu = obj;
        this.wZgCypW = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        ZaccrRF zaccrRF = new ZaccrRF(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, skjdi);
        zaccrRF.QVd7WzeM = obj;
        return zaccrRF;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ZaccrRF) create((bYFdA) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (UI_r6.whjgU(r2, r8) == r7) goto L16;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bYFdA byfda;
        DataModel_xFIPftT xfipftt;
        int i = this.AAWjF6fH;
        Object obj2 = this.LyrUgTu;
        gJtZui6 gjtzui6 = this.yzolvGg;
        DataModel_xFIPftT xfipftt2 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            bYFdA byfda2 = (bYFdA) this.QVd7WzeM;
            mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
            this.QVd7WzeM = byfda2;
            this.ADIKda = xfipftt2;
            this.AAWjF6fH = 1;
            Object ezDzCv6 = HFMOOd6dn.ezDzCv6(this);
            if (ezDzCv6 != chvqd) {
                byfda = byfda2;
                obj = ezDzCv6;
                xfipftt = xfipftt2;
            }
            return chvqd;
        }
        if (i != 1) {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            if (this.wZgCypW) {
                gjtzui6.pCMOplmOO.K9OlLG(new r2SHe6(obj2, obj2 != null ? obj2.hashCode() : 0, xfipftt2.ADIKda));
            }
            return RHta768t.f6rOkeW;
        }
        xfipftt = this.ADIKda;
        byfda = (bYFdA) this.QVd7WzeM;
        UI_s6jImW7A.rGxYDgGQl(obj);
        xfipftt.ADIKda = ((Number) obj).intValue();
        this.QVd7WzeM = null;
        this.ADIKda = null;
        this.AAWjF6fH = 2;
    }
}
