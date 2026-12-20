package defpackage;

/* loaded from: classes2.dex */
public final class OUxVA6 {
    public final int f6rOkeW;

    public final boolean equals(Object obj) {
        if (obj instanceof OUxVA6) {
            return this.f6rOkeW == ((OUxVA6) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        int i = this.f6rOkeW;
        return i == 0 ? "Argb8888" : i == 1 ? "Alpha8" : i == 2 ? "Rgb565" : i == 3 ? "F16" : i == 4 ? "Gpu" : "Unknown";
    }
}
