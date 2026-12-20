package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class tCjCjJDw9 {
    public final nYA1WYP AAWjF6fH;
    public final int ADIKda;
    public final Map HFMOOd6dn;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final kwxop ul9uLJUM;
    public final int whjgU;

    public tCjCjJDw9(int i, int i2, int i3, kwxop kwxopVar, int i4, int i5, Map map, int i6, int i7, nYA1WYP nya1wyp) {
        map.getClass();
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = kwxopVar;
        this.l844Z = i4;
        this.UgSSdblux = i5;
        this.HFMOOd6dn = map;
        this.pCMOplmOO = i6;
        this.ADIKda = i7;
        this.AAWjF6fH = nya1wyp;
    }

    public static tCjCjJDw9 f6rOkeW(tCjCjJDw9 tcjcjjdw9, kwxop kwxopVar) {
        int i = tcjcjjdw9.f6rOkeW;
        int i2 = tcjcjjdw9.whjgU;
        int i3 = tcjcjjdw9.ezDzCv6;
        int i4 = tcjcjjdw9.l844Z;
        int i5 = tcjcjjdw9.UgSSdblux;
        Map map = tcjcjjdw9.HFMOOd6dn;
        int i6 = tcjcjjdw9.pCMOplmOO;
        int i7 = tcjcjjdw9.ADIKda;
        nYA1WYP nya1wyp = tcjcjjdw9.AAWjF6fH;
        kwxopVar.getClass();
        map.getClass();
        return new tCjCjJDw9(i, i2, i3, kwxopVar, i4, i5, map, i6, i7, nya1wyp);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tCjCjJDw9)) {
            return false;
        }
        tCjCjJDw9 tcjcjjdw9 = (tCjCjJDw9) obj;
        return this.f6rOkeW == tcjcjjdw9.f6rOkeW && this.whjgU == tcjcjjdw9.whjgU && this.ezDzCv6 == tcjcjjdw9.ezDzCv6 && this.ul9uLJUM.equals(tcjcjjdw9.ul9uLJUM) && this.l844Z == tcjcjjdw9.l844Z && this.UgSSdblux == tcjcjjdw9.UgSSdblux && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, tcjcjjdw9.HFMOOd6dn) && this.pCMOplmOO == tcjcjjdw9.pCMOplmOO && this.ADIKda == tcjcjjdw9.ADIKda && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, tcjcjjdw9.AAWjF6fH);
    }

    public final int hashCode() {
        int ezDzCv6 = lwH0w.ezDzCv6(this.ADIKda, lwH0w.ezDzCv6(this.pCMOplmOO, cJndfciT.LyrUgTu(this.HFMOOd6dn, lwH0w.ezDzCv6(this.UgSSdblux, lwH0w.ezDzCv6(this.l844Z, (this.ul9uLJUM.hashCode() + lwH0w.ezDzCv6(this.ezDzCv6, lwH0w.ezDzCv6(this.whjgU, Integer.hashCode(this.f6rOkeW) * 31, 31), 31)) * 31, 31), 31), 31), 31), 31);
        nYA1WYP nya1wyp = this.AAWjF6fH;
        return ezDzCv6 + (nya1wyp == null ? 0 : nya1wyp.hashCode());
    }

    public final String toString() {
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("Draw(vbo=", ", ibo=", this.f6rOkeW, ", count=", this.whjgU);
        qLct9R1Ik.append(this.ezDzCv6);
        qLct9R1Ik.append(", material=");
        qLct9R1Ik.append(this.ul9uLJUM);
        qLct9R1Ik.append(", texture=");
        H6OWkXZ5h.nccOKIk2y(this.l844Z, this.UgSSdblux, ", emissiveTexture=", ", dataTextures=", qLct9R1Ik);
        qLct9R1Ik.append(this.HFMOOd6dn);
        qLct9R1Ik.append(", skinVbo=");
        qLct9R1Ik.append(this.pCMOplmOO);
        qLct9R1Ik.append(", piece=");
        qLct9R1Ik.append(this.ADIKda);
        qLct9R1Ik.append(", morph=");
        qLct9R1Ik.append(this.AAWjF6fH);
        qLct9R1Ik.append(")");
        return qLct9R1Ik.toString();
    }
}
