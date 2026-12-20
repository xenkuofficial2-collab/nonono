package defpackage;

/* loaded from: classes.dex */
public final class wiscaxPx {
    public final int f6rOkeW;

    public final boolean equals(Object obj) {
        if (obj instanceof wiscaxPx) {
            return this.f6rOkeW == ((wiscaxPx) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        int i = this.f6rOkeW;
        return i == 0 ? "Button" : i == 1 ? "Checkbox" : i == 2 ? "Switch" : i == 3 ? "RadioButton" : i == 4 ? "Tab" : i == 5 ? "Image" : i == 6 ? "DropdownList" : i == 7 ? "Picker" : i == 8 ? "Carousel" : "Unknown";
    }
}
