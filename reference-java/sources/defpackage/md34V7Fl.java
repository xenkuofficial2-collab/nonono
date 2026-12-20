package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class md34V7Fl implements Iterable, ySPXLQfd {
    public final int AAWjF6fH;
    public final C5oBVE ADIKda;
    public final PoseTrack_ATPsxy9L QVd7WzeM;

    public md34V7Fl(C5oBVE c5oBVE, int i, qQOP4G qqop4g, PoseTrack_ATPsxy9L aTPsxy9L) {
        this.ADIKda = c5oBVE;
        this.AAWjF6fH = i;
        this.QVd7WzeM = aTPsxy9L;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new DBaLE(this.ADIKda, this.AAWjF6fH, null, this.QVd7WzeM);
    }
}
