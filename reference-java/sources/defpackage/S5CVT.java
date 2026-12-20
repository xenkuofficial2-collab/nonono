package defpackage;

/* loaded from: classes.dex */
public final class S5CVT {
    public final int f6rOkeW;

    public static String f6rOkeW(int i) {
        return i == 1 ? "Hyphens.None" : i == 2 ? "Hyphens.Auto" : i == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S5CVT) {
            return this.f6rOkeW == ((S5CVT) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return f6rOkeW(this.f6rOkeW);
    }
}
