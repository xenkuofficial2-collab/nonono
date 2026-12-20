package defpackage;

/* loaded from: classes.dex */
public final class Y09XYd5v {
    public final MqzS0vao ezDzCv6;
    public final int f6rOkeW;
    public final JFQRMx ul9uLJUM;
    public final int whjgU;

    public Y09XYd5v(int i, int i2, MqzS0vao mqzS0vao, JFQRMx jFQRMx) {
        mqzS0vao.getClass();
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = mqzS0vao;
        this.ul9uLJUM = jFQRMx;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Y09XYd5v) {
            Y09XYd5v y09XYd5v = (Y09XYd5v) obj;
            return this.f6rOkeW == y09XYd5v.f6rOkeW && this.whjgU == y09XYd5v.whjgU && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, y09XYd5v.ezDzCv6) && this.ul9uLJUM == y09XYd5v.ul9uLJUM;
        }
        return false;
    }

    public final P3kFyK0g4 f6rOkeW(Long l) {
        boolean Ads_z;
        MqzS0vao mqzS0vao;
        boolean z2;
        MqzS0vao mqzS0vao2 = this.ezDzCv6;
        int i = mqzS0vao2.f6rOkeW;
        int i2 = mqzS0vao2.whjgU;
        int i3 = mqzS0vao2.UgSSdblux;
        boolean z3 = false;
        int i4 = this.f6rOkeW;
        boolean Ads_z4 = true;
        int i5 = this.whjgU;
        if (i == i4 && i2 == i5) {
            Ads_z = false;
        } else {
            Ads_z = false;
            z3 = true;
        }
        if (mqzS0vao2.QVd7WzeM < i3) {
            mqzS0vao = mqzS0vao2;
            z2 = true;
        } else {
            mqzS0vao = mqzS0vao2;
            z2 = Ads_z;
        }
        if (!this.ul9uLJUM.AAWjF6fH || Math.min(i4, i5) <= 720) {
            Ads_z4 = Ads_z;
        }
        MqzS0vao mqzS0vao3 = mqzS0vao;
        return new P3kFyK0g4(i4, i5, i, i2, i3, z3, z2, Ads_z4, l, mqzS0vao3.HFMOOd6dn, mqzS0vao3.ADIKda);
    }

    public final int hashCode() {
        return this.ul9uLJUM.hashCode() + ((this.ezDzCv6.hashCode() + lwH0w.ezDzCv6(this.whjgU, Integer.hashCode(this.f6rOkeW) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("ExportDevicePlan(pickedWidth=", ", pickedHeight=", this.f6rOkeW, ", adjusted=", this.whjgU);
        qLct9R1Ik.append(this.ezDzCv6);
        qLct9R1Ik.append(", config=");
        qLct9R1Ik.append(this.ul9uLJUM);
        qLct9R1Ik.append(")");
        return qLct9R1Ik.toString();
    }
}
