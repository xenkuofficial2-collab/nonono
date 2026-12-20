package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class YwQUeZ {
    public final /* synthetic */ PoseTrack_mLnolHr ezDzCv6;
    public final int f6rOkeW;
    public final ArrayList whjgU = new ArrayList();

    public YwQUeZ(PoseTrack_mLnolHr mlnolhr, int i) {
        this.ezDzCv6 = mlnolhr;
        this.f6rOkeW = i;
    }

    public final void f6rOkeW(int i) {
        PoseTrack_mLnolHr mlnolhr = this.ezDzCv6;
        dFMsijD dfmsijd = mlnolhr.ezDzCv6;
        if (dfmsijd == null) {
            return;
        }
        this.whjgU.add(new PoseTrack_AOioOsi(dfmsijd, i, mlnolhr.whjgU, null));
    }
}
