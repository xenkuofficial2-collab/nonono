package defpackage;

/* loaded from: classes.dex */
public final class MNZe8pj6q {
    public final int f6rOkeW;

    public final boolean equals(Object obj) {
        if (obj instanceof MNZe8pj6q) {
            return this.f6rOkeW == ((MNZe8pj6q) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        int i = this.f6rOkeW;
        return i == 1 ? "Linearity.Linear" : i == 2 ? "Linearity.FontHinting" : i == 3 ? "Linearity.None" : "Invalid";
    }
}
