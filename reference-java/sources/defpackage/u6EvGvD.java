package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class u6EvGvD implements o3CWQvii {
    public final List f6rOkeW;

    public u6EvGvD(List list) {
        list.getClass();
        this.f6rOkeW = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u6EvGvD) && EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((u6EvGvD) obj).f6rOkeW);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return "Success(components=" + this.f6rOkeW + ")";
    }
}
