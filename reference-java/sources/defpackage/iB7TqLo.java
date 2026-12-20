package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class iB7TqLo implements sYfYW {
    public final int f6rOkeW;

    public iB7TqLo(int i) {
        this.f6rOkeW = i;
        if (i > 0) {
            return;
        }
        DpV6Uo.f6rOkeW("Provided count should be larger than zero");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iB7TqLo) {
            return this.f6rOkeW == ((iB7TqLo) obj).f6rOkeW;
        }
        return false;
    }

    @Override // defpackage.sYfYW
    public final ArrayList f6rOkeW(RIs4oPKOG rIs4oPKOG, int i, int i2) {
        return EffectDef_IbZHUkiv.K9OlLG(i, this.f6rOkeW, i2);
    }

    public final int hashCode() {
        return -this.f6rOkeW;
    }
}
