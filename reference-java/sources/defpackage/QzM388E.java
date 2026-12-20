package defpackage;

/* loaded from: classes.dex */
public final class QzM388E {
    public boolean UgSSdblux;
    public Graphics_gbgYnTns ezDzCv6;
    public Graphics_gbgYnTns f6rOkeW;
    public long l844Z;
    public Graphics_gbgYnTns ul9uLJUM;
    public long whjgU;

    public final void f6rOkeW(long j) {
        Graphics_gbgYnTns gbgyntns = this.ul9uLJUM;
        if (gbgyntns != null && j - this.l844Z >= 15000) {
            if (gbgyntns != null) {
                try {
                    gbgyntns.close();
                } catch (Throwable unused) {
                }
            }
            this.ul9uLJUM = null;
        }
        Graphics_gbgYnTns gbgyntns2 = this.f6rOkeW;
        if (gbgyntns2 == null || j - this.whjgU < 60000) {
            return;
        }
        if (gbgyntns2 != null) {
            try {
                gbgyntns2.close();
            } catch (Throwable unused2) {
            }
        }
        this.f6rOkeW = null;
        Object obj = yBY4Y.f6rOkeW;
        yBY4Y.AAWjF6fH = false;
    }
}
