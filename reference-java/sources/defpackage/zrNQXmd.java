package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zrNQXmd {
    public final HashMap f6rOkeW;
    public final HashMap whjgU;

    public zrNQXmd(HashMap hashMap, HashMap hashMap2) {
        this.f6rOkeW = hashMap;
        this.whjgU = hashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zrNQXmd)) {
            return false;
        }
        zrNQXmd zrnqxmd = (zrNQXmd) obj;
        return this.f6rOkeW.equals(zrnqxmd.f6rOkeW) && this.whjgU.equals(zrnqxmd.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "BlendValues(opacity=" + this.f6rOkeW + ", strength=" + this.whjgU + ")";
    }
}
