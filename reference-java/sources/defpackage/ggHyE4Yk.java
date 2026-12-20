package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ggHyE4Yk implements f84bunf {
    public final f84bunf f6rOkeW;
    public final f84bunf whjgU;

    public ggHyE4Yk(f84bunf f84bunfVar, f84bunf f84bunfVar2) {
        f84bunfVar.getClass();
        f84bunfVar2.getClass();
        this.f6rOkeW = f84bunfVar;
        this.whjgU = f84bunfVar2;
    }

    @Override // defpackage.f84bunf
    public final f84bunf AAWjF6fH(int i) {
        if (i < 0) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.f6rOkeW;
        }
        if (i2 == 1) {
            return this.whjgU;
        }
        Analytics_xd5R7wH.UgSSdblux("Unreached");
        return null;
    }

    @Override // defpackage.f84bunf
    public final List ADIKda(int i) {
        if (i >= 0) {
            return iSrlW8ZYG.ADIKda;
        }
        MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.f84bunf
    public final String HFMOOd6dn(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.f84bunf
    public final boolean QVd7WzeM(int i) {
        if (i >= 0) {
            return false;
        }
        MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return false;
    }

    @Override // defpackage.f84bunf
    public final int UgSSdblux() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ggHyE4Yk)) {
            return false;
        }
        ggHyE4Yk gghye4yk = (ggHyE4Yk) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, gghye4yk.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, gghye4yk.whjgU);
    }

    @Override // defpackage.f84bunf
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.f84bunf
    public final String f6rOkeW() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.f84bunf
    public final List getAnnotations() {
        return iSrlW8ZYG.ADIKda;
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + ((this.f6rOkeW.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.f84bunf
    public final EffectDef_t4HKSl2w l844Z() {
        return nFoYqD.HFMOOd6dn;
    }

    @Override // defpackage.f84bunf
    public final boolean pCMOplmOO() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f6rOkeW + ", " + this.whjgU + ')';
    }

    @Override // defpackage.f84bunf
    public final int ul9uLJUM(String str) {
        str.getClass();
        Integer wDcZsq = IfHYK.wDcZsq(10, str);
        if (wDcZsq != null) {
            return wDcZsq.intValue();
        }
        Analytics_hLre3N.wZgCypW(str.concat(" Net_is not a valid map index"));
        return 0;
    }
}
