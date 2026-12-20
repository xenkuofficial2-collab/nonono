package defpackage;

import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class VNaCvmTkS implements f84bunf, VUoe0yO {
    public final Set ezDzCv6;
    public final f84bunf f6rOkeW;
    public final String whjgU;

    public VNaCvmTkS(f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        this.f6rOkeW = f84bunfVar;
        this.whjgU = f84bunfVar.f6rOkeW() + '?';
        this.ezDzCv6 = EffectDef_IbZHUkiv.efpUr(f84bunfVar);
    }

    @Override // defpackage.f84bunf
    public final f84bunf AAWjF6fH(int i) {
        return this.f6rOkeW.AAWjF6fH(i);
    }

    @Override // defpackage.f84bunf
    public final List ADIKda(int i) {
        return this.f6rOkeW.ADIKda(i);
    }

    @Override // defpackage.f84bunf
    public final String HFMOOd6dn(int i) {
        return this.f6rOkeW.HFMOOd6dn(i);
    }

    @Override // defpackage.f84bunf
    public final boolean QVd7WzeM(int i) {
        return this.f6rOkeW.QVd7WzeM(i);
    }

    @Override // defpackage.f84bunf
    public final int UgSSdblux() {
        return this.f6rOkeW.UgSSdblux();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VNaCvmTkS) {
            return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((VNaCvmTkS) obj).f6rOkeW);
        }
        return false;
    }

    @Override // defpackage.f84bunf
    public final boolean ezDzCv6() {
        return true;
    }

    @Override // defpackage.f84bunf
    public final String f6rOkeW() {
        return this.whjgU;
    }

    @Override // defpackage.f84bunf
    public final List getAnnotations() {
        return this.f6rOkeW.getAnnotations();
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() * 31;
    }

    @Override // defpackage.f84bunf
    public final EffectDef_t4HKSl2w l844Z() {
        return this.f6rOkeW.l844Z();
    }

    @Override // defpackage.f84bunf
    public final boolean pCMOplmOO() {
        return this.f6rOkeW.pCMOplmOO();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6rOkeW);
        sb.append('?');
        return sb.toString();
    }

    @Override // defpackage.f84bunf
    public final int ul9uLJUM(String str) {
        str.getClass();
        return this.f6rOkeW.ul9uLJUM(str);
    }

    @Override // defpackage.VUoe0yO
    public final Set whjgU() {
        return this.ezDzCv6;
    }
}
