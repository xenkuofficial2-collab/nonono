package defpackage;

/* loaded from: classes.dex */
public final class NfspF extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ PoseTrack_UqI6Edatb AAWjF6fH;
    public final /* synthetic */ Analytics_BvM6dqV ETXmI;
    public final /* synthetic */ UI_DmxMdT QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public NfspF(PoseTrack_UqI6Edatb uqI6Edatb, UI_DmxMdT dmxMdT, Analytics_BvM6dqV bvM6dqV) {
        super(0);
        this.AAWjF6fH = uqI6Edatb;
        this.QVd7WzeM = dmxMdT;
        this.ETXmI = bvM6dqV;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        UI_DmxMdT dmxMdT = this.QVd7WzeM;
        PoseTrack_UqI6Edatb uqI6Edatb = this.AAWjF6fH;
        uqI6Edatb.removeOnAttachStateChangeListener(dmxMdT);
        EffectDef_ahYTF0COw.BeCsUfuE(uqI6Edatb).f6rOkeW.remove(this.ETXmI);
        return RHta768t.f6rOkeW;
    }
}
