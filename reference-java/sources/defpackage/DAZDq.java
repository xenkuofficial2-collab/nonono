package defpackage;

/* loaded from: classes2.dex */
public final class DAZDq {
    public final zAx5jKgdG f6rOkeW;
    public final String whjgU;
    public static final ippwg ezDzCv6 = new ippwg("|S||P|");
    public static final ippwg ul9uLJUM = new ippwg("|S|id");
    public static final String[] l844Z = {"*", "FCM", "GCM", ""};

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DAZDq(Analytics_xAHeaZ xaheaz) {
        xaheaz.f6rOkeW();
        this.f6rOkeW = new zAx5jKgdG(xaheaz.f6rOkeW, "com.google.android.gms.appid");
        xaheaz.f6rOkeW();
        Analytics_Y2LQdvT y2LQdvT = xaheaz.ezDzCv6;
        String str = y2LQdvT.l844Z;
        if (str == null) {
            xaheaz.f6rOkeW();
            str = y2LQdvT.whjgU;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] split = str.split(":");
                if (split.length == 4) {
                    str = split[1];
                }
                str = null;
            }
        }
        this.whjgU = str;
    }
}
