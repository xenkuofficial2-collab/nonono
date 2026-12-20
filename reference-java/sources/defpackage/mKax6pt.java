package defpackage;

/* loaded from: classes.dex */
public final class mKax6pt extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ PoseTrack_dlRYbzBTh QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ mKax6pt(PoseTrack_dlRYbzBTh dlrybzbth, int i) {
        super(2);
        this.AAWjF6fH = i;
        this.QVd7WzeM = dlrybzbth;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_dlRYbzBTh dlrybzbth = this.QVd7WzeM;
        switch (i) {
            case 0:
                dlrybzbth.f6rOkeW().AAWjF6fH = (jzU7eHT) obj2;
                break;
            case 1:
                PoseTrack_U0mTbV f6rOkeW = dlrybzbth.f6rOkeW();
                ((MKA2OqNGg) obj).tGbU5au(new TX74c(f6rOkeW, (HZG6iE9) obj2, f6rOkeW.kYyJL6z));
                break;
            default:
                MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) obj;
                w3qLGIUo8 w3qlgiuo8 = dlrybzbth.f6rOkeW;
                PoseTrack_U0mTbV u0mTbV = mKA2OqNGg.nxY6Wnl;
                if (u0mTbV == null) {
                    u0mTbV = new PoseTrack_U0mTbV(mKA2OqNGg, w3qlgiuo8);
                    mKA2OqNGg.nxY6Wnl = u0mTbV;
                }
                dlrybzbth.whjgU = u0mTbV;
                dlrybzbth.f6rOkeW().l844Z();
                PoseTrack_U0mTbV f6rOkeW2 = dlrybzbth.f6rOkeW();
                if (f6rOkeW2.QVd7WzeM != w3qlgiuo8) {
                    f6rOkeW2.QVd7WzeM = w3qlgiuo8;
                    f6rOkeW2.UgSSdblux(false);
                    MKA2OqNGg.Je7HgT(f6rOkeW2.ADIKda, false, 7);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
