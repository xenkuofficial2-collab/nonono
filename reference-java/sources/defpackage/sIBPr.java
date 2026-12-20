package defpackage;

/* loaded from: classes.dex */
public final class sIBPr {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ sIBPr(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public final void f6rOkeW() {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                a9wpCYS.efpUr--;
                break;
            default:
                rKDzJOU rkdzjou = (rKDzJOU) obj;
                rkdzjou.AAWjF6fH--;
                break;
        }
    }

    public final void whjgU() {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                ((PoseTrack_A9wpCYS) obj).efpUr++;
                break;
            default:
                ((rKDzJOU) obj).AAWjF6fH++;
                break;
        }
    }
}
