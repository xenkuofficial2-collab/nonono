package defpackage;

/* loaded from: classes.dex */
public final class DCywwuP2j extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH = 1;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ cSqHlS8T QVd7WzeM;
    public final /* synthetic */ G03L4g yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public DCywwuP2j(Graphics_x1Yof7A x1yof7a, cSqHlS8T csqhls8t, HZG6iE9 hZG6iE9) {
        super(2);
        this.yzolvGg = x1yof7a;
        this.QVd7WzeM = csqhls8t;
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        HZG6iE9 hZG6iE9 = this.ETXmI;
        cSqHlS8T csqhls8t = this.QVd7WzeM;
        G03L4g g03L4g = this.yzolvGg;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    RyRPy.f6rOkeW((Graphics_x1Yof7A) g03L4g, csqhls8t, hZG6iE9, a9wpCYS, 0);
                    break;
                }
            default:
                ((Number) obj2).intValue();
                RyRPy.f6rOkeW(g03L4g, csqhls8t, hZG6iE9, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public DCywwuP2j(G03L4g g03L4g, cSqHlS8T csqhls8t, HZG6iE9 hZG6iE9, int i) {
        super(2);
        this.yzolvGg = g03L4g;
        this.QVd7WzeM = csqhls8t;
        this.ETXmI = hZG6iE9;
    }
}
