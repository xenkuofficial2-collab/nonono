package defpackage;

/* loaded from: classes2.dex */
public final class YXHoPRu {
    public final int f6rOkeW;
    public final boolean whjgU;

    public YXHoPRu(int i, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YXHoPRu)) {
            return false;
        }
        YXHoPRu yXHoPRu = (YXHoPRu) obj;
        return this.f6rOkeW == yXHoPRu.f6rOkeW && this.whjgU == yXHoPRu.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + (Integer.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        return "Progress(percent=" + this.f6rOkeW + ", paused=" + this.whjgU + ")";
    }
}
