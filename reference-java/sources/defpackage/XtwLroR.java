package defpackage;

/* loaded from: classes.dex */
public final class XtwLroR {
    public final int f6rOkeW;

    public static String f6rOkeW(int i) {
        return i == 1 ? "Ltr" : i == 2 ? "Rtl" : i == 3 ? "Content" : i == 4 ? "ContentOrLtr" : i == 5 ? "ContentOrRtl" : i == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof XtwLroR) {
            return this.f6rOkeW == ((XtwLroR) obj).f6rOkeW;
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
