package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class sWY41Kc implements DzgBfVgY {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ Qcmk62 ADIKda;
    public final /* synthetic */ String HFMOOd6dn;
    public final /* synthetic */ HZG6iE9 QVd7WzeM;
    public final /* synthetic */ BiWD0 UgSSdblux;
    public final yLL1s ezDzCv6;
    public final String f6rOkeW;
    public final /* synthetic */ String l844Z;
    public final /* synthetic */ r6tv99dhV pCMOplmOO;
    public final /* synthetic */ boolean ul9uLJUM;
    public final String whjgU;

    public sWY41Kc(boolean Ads_z, String str, String str2, BiWD0 biWD0, String str3, r6tv99dhV r6tv99dhv, Qcmk62 qcmk62, dLG4I dlg4i, HZG6iE9 hZG6iE9) {
        this.ul9uLJUM = Ads_z;
        this.l844Z = str2;
        this.UgSSdblux = biWD0;
        this.HFMOOd6dn = str3;
        this.pCMOplmOO = r6tv99dhv;
        this.ADIKda = qcmk62;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = hZG6iE9;
        this.f6rOkeW = Ads_z ? "camera:angle_ui" : "camera:zoom";
        this.whjgU = Ads_z ? str : str2;
        this.ezDzCv6 = Ads_z ? new yLL1s(5, 120, 1) : new yLL1s(Math.round(D99DO.f6rOkeW * 100.0f), Math.round(D99DO.whjgU * 100.0f), 1);
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        float f6rOkeW;
        boolean Ads_z = this.ul9uLJUM;
        Qcmk62 qcmk62 = this.ADIKda;
        String str = this.HFMOOd6dn;
        r6tv99dhV r6tv99dhv = this.pCMOplmOO;
        if (Ads_z) {
            float f = D99DO.f6rOkeW;
            f6rOkeW = (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(D99DO.f6rOkeW(r6tv99dhv, str, qcmk62, j), 0.05f, 20.0f))) * 2.0d);
        } else {
            float f2 = D99DO.f6rOkeW;
            f6rOkeW = D99DO.f6rOkeW(r6tv99dhv, str, qcmk62, j) * 100.0f;
        }
        int round = Math.round(f6rOkeW);
        yLL1s yll1s = this.ezDzCv6;
        return EffectDef_p54LN8d.Nz1TwXGk(round, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        float f = D99DO.f6rOkeW;
        Qcmk62 qcmk62 = this.ADIKda;
        r6tv99dhV r6tv99dhv = this.pCMOplmOO;
        String str = this.HFMOOd6dn;
        float f6rOkeW = D99DO.f6rOkeW(r6tv99dhv, str, qcmk62, j);
        BiWD0 biWD0 = this.UgSSdblux;
        List nRQYckxJL = DepthMeshTextureRenderer.nRQYckxJL(biWD0.ADIKda(str, "camera:zoom"), j, f6rOkeW * 100.0f, j2);
        biWD0.UgSSdblux(str, "camera:zoom", nRQYckxJL);
        if (nRQYckxJL.isEmpty()) {
            this.AAWjF6fH.invoke(Float.valueOf(f6rOkeW));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.QVd7WzeM.invoke("camera:zoom", this.l844Z);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.UgSSdblux.ADIKda(this.HFMOOd6dn, "camera:zoom")) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        float f;
        yLL1s yll1s = this.ezDzCv6;
        float Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, yll1s.ADIKda, yll1s.AAWjF6fH);
        if (this.ul9uLJUM) {
            f = (float) (Math.tan(Math.toRadians(20.0d)) / Math.tan(Math.toRadians(EffectDef_p54LN8d.j8bBm6Bc(Nz1TwXGk, 1.0f, 179.0f) / 2.0d)));
        } else {
            f = Nz1TwXGk / 100.0f;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, D99DO.f6rOkeW, D99DO.whjgU);
        BiWD0 biWD0 = this.UgSSdblux;
        String str = this.HFMOOd6dn;
        List ADIKda = biWD0.ADIKda(str, "camera:zoom");
        if (ADIKda.isEmpty()) {
            this.AAWjF6fH.invoke(Float.valueOf(j8bBm6Bc));
        } else {
            biWD0.UgSSdblux(str, "camera:zoom", DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, j8bBm6Bc * 100.0f, d24Zke.LINEAR, 1L));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return new Graphics_Owk69U7t(18);
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.f6rOkeW;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return !this.UgSSdblux.ADIKda(this.HFMOOd6dn, "camera:zoom").isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
