package defpackage;

/* loaded from: classes2.dex */
public final class o21 extends DataModel_j21 {
    public final Object ADIKda;

    public o21(Object obj) {
        this.ADIKda = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o21) {
            return this.ADIKda.equals(((o21) obj).ADIKda);
        }
        return false;
    }

    @Override // defpackage.DataModel_j21
    public final Object f6rOkeW() {
        return this.ADIKda;
    }

    public final int hashCode() {
        return this.ADIKda.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.ADIKda.toString();
        return lwH0w.LyrUgTu("Optional.Ads_of(", obj, ")", new StringBuilder(obj.length() + 13));
    }

    @Override // defpackage.DataModel_j21
    public final DataModel_j21 whjgU(h21 h21Var) {
        Object apply = h21Var.apply(this.ADIKda);
        PoseTrack_ATPsxy9L.tGbU5au(apply, "the Function passed to Optional.transform() must not return null.");
        return new o21(apply);
    }
}
