package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class C6NYz8x {
    public final List f6rOkeW;
    public final boolean whjgU;

    public /* synthetic */ C6NYz8x(int i) {
        this(iSrlW8ZYG.ADIKda, (i & 2) != 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6NYz8x)) {
            return false;
        }
        C6NYz8x c6NYz8x = (C6NYz8x) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, c6NYz8x.f6rOkeW) && this.whjgU == c6NYz8x.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "Edit3DMorphState(targets=" + this.f6rOkeW + ", loading=" + this.whjgU + ")";
    }

    public C6NYz8x(List list, boolean Ads_z) {
        this.f6rOkeW = list;
        this.whjgU = Ads_z;
    }
}
