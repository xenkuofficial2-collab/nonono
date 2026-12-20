package defpackage;

/* loaded from: classes2.dex */
public final class l9 {
    public final int ezDzCv6;
    public final long f6rOkeW;
    public final String whjgU;

    public l9(int i, long j, String str) {
        this.f6rOkeW = j;
        this.whjgU = str;
        this.ezDzCv6 = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l9)) {
            return false;
        }
        l9 l9Var = (l9) obj;
        return l9Var.f6rOkeW == this.f6rOkeW && l9Var.ezDzCv6 == this.ezDzCv6;
    }

    public final int hashCode() {
        return (int) this.f6rOkeW;
    }
}
