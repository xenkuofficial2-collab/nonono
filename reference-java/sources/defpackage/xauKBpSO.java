package defpackage;

/* loaded from: classes.dex */
public final class xauKBpSO {
    public final int f6rOkeW;

    public static String f6rOkeW(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Characters" : i == 2 ? "Words" : i == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xauKBpSO) {
            return this.f6rOkeW == ((xauKBpSO) obj).f6rOkeW;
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
