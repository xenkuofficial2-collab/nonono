package defpackage;

/* loaded from: classes.dex */
public final class SZcY8lIx {
    public final int f6rOkeW;

    public /* synthetic */ SZcY8lIx(int i) {
        this.f6rOkeW = i;
    }

    public static final /* synthetic */ SZcY8lIx f6rOkeW() {
        return new SZcY8lIx(3);
    }

    public static String whjgU(int i) {
        return i == 1 ? "Left" : i == 2 ? "Right" : i == 3 ? "Center" : i == 4 ? "Justify" : i == 5 ? "Start" : i == 6 ? "End" : i == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SZcY8lIx) {
            return this.f6rOkeW == ((SZcY8lIx) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return whjgU(this.f6rOkeW);
    }
}
