package defpackage;

/* loaded from: classes.dex */
public final class BZyFQYq extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ WQHbpS ETXmI;
    public final /* synthetic */ Graphics_a7iScCOR0 LyrUgTu;
    public final /* synthetic */ WQHbpS QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ BZyFQYq(WQHbpS wQHbpS, WQHbpS wQHbpS2, Object obj, int i, Graphics_a7iScCOR0 a7isccor0, int i2) {
        super(1);
        this.AAWjF6fH = i2;
        this.QVd7WzeM = wQHbpS;
        this.ETXmI = wQHbpS2;
        this.wZgCypW = obj;
        this.yzolvGg = i;
        this.LyrUgTu = a7isccor0;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        Graphics_a7iScCOR0 a7isccor0 = this.LyrUgTu;
        int i2 = this.yzolvGg;
        Object obj2 = this.wZgCypW;
        WQHbpS wQHbpS = this.ETXmI;
        WQHbpS wQHbpS2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                NSIHD nsihd = (NSIHD) obj;
                if (wQHbpS2 != ((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(wQHbpS)).getFocusOwner()).pCMOplmOO) {
                    return Boolean.TRUE;
                }
                boolean ABtCvv = EffectDef_AzTh91e.ABtCvv(wQHbpS, (WQHbpS) obj2, i2, a7isccor0);
                Boolean valueOf = Boolean.valueOf(ABtCvv);
                if (ABtCvv || !nsihd.f6rOkeW()) {
                    return valueOf;
                }
                return null;
            default:
                NSIHD nsihd2 = (NSIHD) obj;
                if (wQHbpS2 != ((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(wQHbpS)).getFocusOwner()).pCMOplmOO) {
                    return Boolean.TRUE;
                }
                boolean rDKpR1 = EffectDef_BglaSBzKQ.rDKpR1(i2, a7isccor0, wQHbpS, (G47j96X) obj2);
                Boolean valueOf2 = Boolean.valueOf(rDKpR1);
                if (rDKpR1 || !nsihd2.f6rOkeW()) {
                    return valueOf2;
                }
                return null;
        }
    }
}
