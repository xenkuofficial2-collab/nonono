package defpackage;

/* loaded from: classes.dex */
public final class WBBd5wyS {
    public final int f6rOkeW;

    public final boolean equals(Object obj) {
        if (obj instanceof WBBd5wyS) {
            return this.f6rOkeW == ((WBBd5wyS) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        int i = this.f6rOkeW;
        return i == 0 ? "None" : i == 1 ? "Weight" : i == 2 ? "Style" : i == 65535 ? "All" : "Invalid";
    }
}
