package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class JPznM1 {
    public final A9fVfH659 UgSSdblux;
    public final cGMDuv8 ezDzCv6;
    public final float[] f6rOkeW;
    public final yCftPInf l844Z;
    public final float ul9uLJUM;
    public final float[] whjgU;

    public JPznM1(float[] fArr, float[] fArr2, cGMDuv8 cgmduv8, float f, yCftPInf ycftpinf, A9fVfH659 a9fVfH659) {
        this.f6rOkeW = fArr;
        this.whjgU = fArr2;
        this.ezDzCv6 = cgmduv8;
        this.ul9uLJUM = f;
        this.l844Z = ycftpinf;
        this.UgSSdblux = a9fVfH659;
    }

    public static JPznM1 f6rOkeW(JPznM1 jPznM1, float[] fArr, float[] fArr2, cGMDuv8 cgmduv8, float f, yCftPInf ycftpinf, A9fVfH659 a9fVfH659, int i) {
        if ((i & 1) != 0) {
            fArr = jPznM1.f6rOkeW;
        }
        float[] fArr3 = fArr;
        if ((i & 2) != 0) {
            fArr2 = jPznM1.whjgU;
        }
        float[] fArr4 = fArr2;
        if ((i & 4) != 0) {
            cgmduv8 = jPznM1.ezDzCv6;
        }
        cGMDuv8 cgmduv82 = cgmduv8;
        if ((i & 8) != 0) {
            f = jPznM1.ul9uLJUM;
        }
        float f2 = f;
        if ((i & 16) != 0) {
            ycftpinf = jPznM1.l844Z;
        }
        yCftPInf ycftpinf2 = ycftpinf;
        if ((i & 32) != 0) {
            a9fVfH659 = jPznM1.UgSSdblux;
        }
        jPznM1.getClass();
        return new JPznM1(fArr3, fArr4, cgmduv82, f2, ycftpinf2, a9fVfH659);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JPznM1)) {
            return false;
        }
        JPznM1 jPznM1 = (JPznM1) obj;
        return this.f6rOkeW.equals(jPznM1.f6rOkeW) && this.whjgU.equals(jPznM1.whjgU) && this.ezDzCv6.equals(jPznM1.ezDzCv6) && Float.compare(this.ul9uLJUM, jPznM1.ul9uLJUM) == 0 && EffectDef_kpF3wsvz.efpUr(this.l844Z, jPznM1.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, jPznM1.UgSSdblux);
    }

    public final float[] ezDzCv6() {
        return this.f6rOkeW;
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.ul9uLJUM, (this.ezDzCv6.hashCode() + ((Arrays.hashCode(this.whjgU) + (Arrays.hashCode(this.f6rOkeW) * 31)) * 31)) * 31, 31);
        yCftPInf ycftpinf = this.l844Z;
        int hashCode = (whjgU + (ycftpinf == null ? 0 : ycftpinf.hashCode())) * 31;
        A9fVfH659 a9fVfH659 = this.UgSSdblux;
        return hashCode + (a9fVfH659 != null ? a9fVfH659.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelShadingContext(modelView=", Arrays.toString(this.f6rOkeW), ", normal=", Arrays.toString(this.whjgU), ", lighting=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", tangentSign=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", environment=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", shadow=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final cGMDuv8 whjgU() {
        return this.ezDzCv6;
    }
}
