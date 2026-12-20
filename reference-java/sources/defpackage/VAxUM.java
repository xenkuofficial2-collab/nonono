package defpackage;

/* loaded from: classes.dex */
public final class VAxUM {
    public final int f6rOkeW;

    public final boolean equals(Object obj) {
        if (obj instanceof VAxUM) {
            return this.f6rOkeW == ((VAxUM) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        int i = this.f6rOkeW;
        return i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
