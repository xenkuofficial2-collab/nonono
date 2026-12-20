package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class UP8VG implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ boolean ETXmI;
    public final /* synthetic */ int LyrUgTu;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ OeH2scV0n yzolvGg;

    public /* synthetic */ UP8VG(PKZt48 pKZt48, String str, boolean Ads_z, boolean z2, OeH2scV0n oeH2scV0n, int i) {
        this.wZgCypW = pKZt48;
        this.AAWjF6fH = str;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = z2;
        this.yzolvGg = oeH2scV0n;
        this.LyrUgTu = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.wZgCypW;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                EffectDef_wMIEmhTEE.f6rOkeW((Integer) obj3, this.QVd7WzeM, this.LyrUgTu, this.ETXmI, this.AAWjF6fH, this.yzolvGg, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                break;
            default:
                ((Integer) obj2).getClass();
                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(this.LyrUgTu | 1);
                Timeline_xc1.ezDzCv6((PKZt48) obj3, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ UP8VG(Integer num, boolean Ads_z, int i, boolean z2, String str, OeH2scV0n oeH2scV0n, int i2) {
        this.wZgCypW = num;
        this.QVd7WzeM = Ads_z;
        this.LyrUgTu = i;
        this.ETXmI = z2;
        this.AAWjF6fH = str;
        this.yzolvGg = oeH2scV0n;
    }
}
