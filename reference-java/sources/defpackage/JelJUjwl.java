package defpackage;

/* loaded from: classes2.dex */
public final class JelJUjwl extends iDKvz {
    public final /* synthetic */ CU1uagGB ETXmI;
    public final PoseTrack_fPHcPXCO QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public JelJUjwl(CU1uagGB cU1uagGB, long j, PoseTrack_fPHcPXCO fphcpxco) {
        super(j);
        this.ETXmI = cU1uagGB;
        this.QVd7WzeM = fphcpxco;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.QVd7WzeM.JDp16(this.ETXmI);
    }

    @Override // defpackage.iDKvz
    public final String toString() {
        return super.toString() + this.QVd7WzeM;
    }
}
