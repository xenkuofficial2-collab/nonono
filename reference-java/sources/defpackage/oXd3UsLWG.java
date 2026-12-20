package defpackage;

/* loaded from: classes.dex */
public final class oXd3UsLWG implements jpJVk {
    public final eN7m3vlA ezDzCv6;
    public final int ul9uLJUM;
    public final eN7m3vlA whjgU;

    public oXd3UsLWG(eN7m3vlA en7m3vla, eN7m3vlA en7m3vla2, int i) {
        en7m3vla.getClass();
        en7m3vla2.getClass();
        this.whjgU = en7m3vla;
        this.ezDzCv6 = en7m3vla2;
        this.ul9uLJUM = i;
    }

    public static oXd3UsLWG ul9uLJUM(oXd3UsLWG oxd3uslwg, eN7m3vlA en7m3vla, eN7m3vlA en7m3vla2, int i) {
        if ((i & 1) != 0) {
            en7m3vla = oxd3uslwg.whjgU;
        }
        if ((i & 2) != 0) {
            en7m3vla2 = oxd3uslwg.ezDzCv6;
        }
        int i2 = oxd3uslwg.ul9uLJUM;
        en7m3vla.getClass();
        en7m3vla2.getClass();
        return new oXd3UsLWG(en7m3vla, en7m3vla2, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oXd3UsLWG)) {
            return false;
        }
        oXd3UsLWG oxd3uslwg = (oXd3UsLWG) obj;
        return EffectDef_kpF3wsvz.efpUr(this.whjgU, oxd3uslwg.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, oxd3uslwg.ezDzCv6) && this.ul9uLJUM == oxd3uslwg.ul9uLJUM;
    }

    @Override // defpackage.jpJVk
    public final jpJVk ezDzCv6() {
        eN7m3vlA en7m3vla = this.ezDzCv6;
        eN7m3vlA en7m3vla2 = new eN7m3vlA(1.0f - en7m3vla.f6rOkeW, 1.0f - en7m3vla.whjgU);
        eN7m3vlA en7m3vla3 = this.whjgU;
        return ul9uLJUM(this, en7m3vla2, new eN7m3vlA(1.0f - en7m3vla3.f6rOkeW, 1.0f - en7m3vla3.whjgU), 4);
    }

    @Override // defpackage.jpJVk
    public final boolean f6rOkeW(jpJVk jpjvk) {
        jpjvk.getClass();
        if (!(jpjvk instanceof oXd3UsLWG)) {
            return false;
        }
        oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
        eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
        eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
        if (this.ul9uLJUM != oxd3uslwg.ul9uLJUM) {
            return false;
        }
        eN7m3vlA en7m3vla3 = this.whjgU;
        if (Math.abs(en7m3vla3.f6rOkeW - en7m3vla2.f6rOkeW) >= 0.01f || Math.abs(en7m3vla3.whjgU - en7m3vla2.whjgU) >= 0.01f) {
            return false;
        }
        eN7m3vlA en7m3vla4 = this.ezDzCv6;
        return Math.abs(en7m3vla4.f6rOkeW - en7m3vla.f6rOkeW) < 0.01f && Math.abs(en7m3vla4.whjgU - en7m3vla.whjgU) < 0.01f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ul9uLJUM) + ((this.ezDzCv6.hashCode() + (this.whjgU.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bezier(p1=");
        sb.append(this.whjgU);
        sb.append(", Ads_p2=");
        sb.append(this.ezDzCv6);
        sb.append(", power=");
        return lwH0w.QVd7WzeM(")", this.ul9uLJUM, sb);
    }

    @Override // defpackage.jpJVk
    public final float whjgU(float f) {
        eN7m3vlA en7m3vla = this.whjgU;
        float f2 = en7m3vla.f6rOkeW;
        float f3 = en7m3vla.whjgU;
        eN7m3vlA en7m3vla2 = this.ezDzCv6;
        float f4 = en7m3vla2.f6rOkeW;
        float f5 = en7m3vla2.whjgU;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(this.ul9uLJUM, 1, 3);
        for (int i = 0; i < Nz1TwXGk; i++) {
            f = DepthMeshTextureRenderer.v1apS(f2, f3, f4, f5, f);
        }
        return f;
    }
}
