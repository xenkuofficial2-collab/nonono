package defpackage;

/* loaded from: classes.dex */
public final class P3kFyK0g4 {
    public final int AAWjF6fH;
    public final Long ADIKda;
    public final boolean HFMOOd6dn;
    public final int QVd7WzeM;
    public final boolean UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final boolean pCMOplmOO;
    public final int ul9uLJUM;
    public final int whjgU;

    public P3kFyK0g4(int i, int i2, int i3, int i4, int i5, boolean Ads_z, boolean z2, boolean z3, Long l, int i6, int i7) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = i4;
        this.l844Z = i5;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = z2;
        this.pCMOplmOO = z3;
        this.ADIKda = l;
        this.AAWjF6fH = i6;
        this.QVd7WzeM = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P3kFyK0g4)) {
            return false;
        }
        P3kFyK0g4 p3kFyK0g4 = (P3kFyK0g4) obj;
        return this.f6rOkeW == p3kFyK0g4.f6rOkeW && this.whjgU == p3kFyK0g4.whjgU && this.ezDzCv6 == p3kFyK0g4.ezDzCv6 && this.ul9uLJUM == p3kFyK0g4.ul9uLJUM && this.l844Z == p3kFyK0g4.l844Z && this.UgSSdblux == p3kFyK0g4.UgSSdblux && this.HFMOOd6dn == p3kFyK0g4.HFMOOd6dn && this.pCMOplmOO == p3kFyK0g4.pCMOplmOO && EffectDef_kpF3wsvz.efpUr(this.ADIKda, p3kFyK0g4.ADIKda) && this.AAWjF6fH == p3kFyK0g4.AAWjF6fH && this.QVd7WzeM == p3kFyK0g4.QVd7WzeM;
    }

    public final Long f6rOkeW() {
        return this.ADIKda;
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg(cJndfciT.yzolvGg(cJndfciT.yzolvGg(lwH0w.ezDzCv6(this.l844Z, lwH0w.ezDzCv6(this.ul9uLJUM, lwH0w.ezDzCv6(this.ezDzCv6, lwH0w.ezDzCv6(this.whjgU, Integer.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31, this.UgSSdblux), 31, this.HFMOOd6dn), 31, this.pCMOplmOO);
        Long l = this.ADIKda;
        return Integer.hashCode(this.QVd7WzeM) + lwH0w.ezDzCv6(this.AAWjF6fH, (yzolvGg + (l == null ? 0 : l.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("ExportPlanInfo(pickedWidth=", ", pickedHeight=", this.f6rOkeW, ", width=", this.whjgU);
        H6OWkXZ5h.nccOKIk2y(this.ezDzCv6, this.ul9uLJUM, ", height=", ", fps=", qLct9R1Ik);
        qLct9R1Ik.append(this.l844Z);
        qLct9R1Ik.append(", sizeLimited=");
        qLct9R1Ik.append(this.UgSSdblux);
        qLct9R1Ik.append(", slowerThanRealtime=");
        qLct9R1Ik.append(this.HFMOOd6dn);
        qLct9R1Ik.append(", lowRamRisk=");
        qLct9R1Ik.append(this.pCMOplmOO);
        qLct9R1Ik.append(", estimatedMs=");
        qLct9R1Ik.append(this.ADIKda);
        qLct9R1Ik.append(", bitRate=");
        qLct9R1Ik.append(this.AAWjF6fH);
        qLct9R1Ik.append(", requestedBitRate=");
        return lwH0w.QVd7WzeM(")", this.QVd7WzeM, qLct9R1Ik);
    }
}
