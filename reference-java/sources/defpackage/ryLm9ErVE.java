package defpackage;

/* loaded from: classes.dex */
public final class ryLm9ErVE extends IllegalArgumentException {
    public final VF0DVqz AAWjF6fH;
    public final ODAl9zR2E ADIKda;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ryLm9ErVE(ODAl9zR2E oDAl9zR2E, Exception exc, VF0DVqz vF0DVqz, int i) {
        super(oDAl9zR2E.name(), exc);
        exc = (i & 2) != 0 ? null : exc;
        vF0DVqz = (i & 4) != 0 ? null : vF0DVqz;
        this.ADIKda = oDAl9zR2E;
        this.AAWjF6fH = vF0DVqz;
    }
}
