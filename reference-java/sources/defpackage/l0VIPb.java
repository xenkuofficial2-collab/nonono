package defpackage;

/* loaded from: classes.dex */
public final class l0VIPb implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ TnDAL ADIKda;
    public final /* synthetic */ PoseTrack_I5TUgJER ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ zFzmRRpJ wZgCypW;
    public final /* synthetic */ k9aSAXlAz yzolvGg;

    public l0VIPb(TnDAL tnDAL, boolean Ads_z, boolean z2, PoseTrack_I5TUgJER i5TUgJER, k9aSAXlAz k9asaxlaz, float f, zFzmRRpJ zfzmrrpj) {
        this.ADIKda = tnDAL;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = i5TUgJER;
        this.yzolvGg = k9asaxlaz;
        this.LyrUgTu = f;
        this.wZgCypW = zfzmrrpj;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
            TnDAL tnDAL = this.ADIKda;
            boolean Ads_z = this.AAWjF6fH;
            boolean z2 = this.QVd7WzeM;
            PoseTrack_H1c8nLXvv.f6rOkeW(this.ETXmI, this.yzolvGg, !Ads_z ? tnDAL.UgSSdblux : !z2 ? tnDAL.whjgU : tnDAL.QVd7WzeM, !Ads_z ? tnDAL.HFMOOd6dn : !z2 ? tnDAL.ezDzCv6 : tnDAL.ETXmI, !Ads_z ? tnDAL.pCMOplmOO : !z2 ? tnDAL.ul9uLJUM : tnDAL.yzolvGg, this.LyrUgTu, this.wZgCypW, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
