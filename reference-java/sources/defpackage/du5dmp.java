package defpackage;

/* loaded from: classes.dex */
public final class du5dmp extends RuntimeException {
    public final Throwable AAWjF6fH;
    public final int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public du5dmp(int i, Throwable th) {
        super(th);
        if (i == 0) {
            throw null;
        }
        this.ADIKda = i;
        this.AAWjF6fH = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.AAWjF6fH;
    }
}
