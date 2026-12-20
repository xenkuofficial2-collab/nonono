package defpackage;

/* loaded from: classes2.dex */
public final class i41 {
    public final Object ezDzCv6;
    public final Object f6rOkeW;
    public final Object whjgU;

    public i41(Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = obj;
        this.whjgU = obj2;
        this.ezDzCv6 = obj3;
    }

    public final IllegalArgumentException f6rOkeW() {
        Object obj = this.f6rOkeW;
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(this.whjgU);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(this.ezDzCv6);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        StringBuilder sb = new StringBuilder(length + 33 + length2 + 5 + valueOf3.length() + 1 + valueOf4.length());
        x81uH1X.O6GpiiET(sb, "Multiple entries with same key: ", valueOf, "=", valueOf2);
        return new IllegalArgumentException(x81uH1X.wZgCypW(sb, " and ", valueOf3, "=", valueOf4));
    }
}
