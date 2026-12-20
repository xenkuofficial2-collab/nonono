package defpackage;

/* loaded from: classes.dex */
public final class uTtkg extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ DataModel_fWKegs AAWjF6fH;
    public final /* synthetic */ ulLZ5hwB ETXmI;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ PoseTrack_T9qRd QVd7WzeM;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uTtkg(DataModel_fWKegs fwkegs, PoseTrack_T9qRd t9qRd, ulLZ5hwB ullz5hwb, long j, long j2) {
        super(0);
        this.AAWjF6fH = fwkegs;
        this.QVd7WzeM = t9qRd;
        this.ETXmI = ullz5hwb;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        PoseTrack_T9qRd t9qRd = this.QVd7WzeM;
        this.AAWjF6fH.ADIKda = t9qRd.getPositionProvider().UgSSdblux(this.ETXmI, this.yzolvGg, t9qRd.getParentLayoutDirection(), this.LyrUgTu);
        return RHta768t.f6rOkeW;
    }
}
