package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class jXGss {
    public final FwjSc f6rOkeW;
    public final List whjgU;

    public jXGss(FwjSc fwjSc, List list) {
        fwjSc.getClass();
        list.getClass();
        this.f6rOkeW = fwjSc;
        this.whjgU = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jXGss)) {
            return false;
        }
        jXGss jxgss = (jXGss) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, jxgss.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, jxgss.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "PluginShelfGroup(pack=" + this.f6rOkeW + ", specs=" + this.whjgU + ")";
    }
}
