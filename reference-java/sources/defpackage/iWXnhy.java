package defpackage;

/* loaded from: classes.dex */
public final class iWXnhy {
    public final DataModel_ku1nCC8J f6rOkeW = new DataModel_ku1nCC8J();

    public static void whjgU(iWXnhy iwxnhy, HZG6iE9 hZG6iE9, PoseTrack_I5TUgJER i5TUgJER, OeH2scV0n oeH2scV0n, int i) {
        if ((i & 8) != 0) {
            i5TUgJER = null;
        }
        iwxnhy.f6rOkeW.add(new PoseTrack_I5TUgJER(new Ebpcyvb(hZG6iE9, i5TUgJER, oeH2scV0n), true, 424163756));
    }

    public final void f6rOkeW(Aq0YUbgp aq0YUbgp, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1320309496);
        int i2 = (a9wpCYS.HFMOOd6dn(aq0YUbgp) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(this) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
            int size = ku1ncc8j.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((GDlMcAC) ku1ncc8j.get(i3)).whjgU(aq0YUbgp, a9wpCYS, Integer.valueOf(i2 & 14));
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(this, aq0YUbgp, i, 3);
        }
    }
}
