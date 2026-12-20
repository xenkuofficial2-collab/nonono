package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class Timeline_cbgfb implements DzgBfVgY {
    public final /* synthetic */ lHeGSFXII AAWjF6fH;
    public final /* synthetic */ HsZSY ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ OeH2scV0n HFMOOd6dn;
    public final /* synthetic */ HZG6iE9 LyrUgTu;
    public final /* synthetic */ r6tv99dhV QVd7WzeM;
    public final /* synthetic */ wrznDVW UgSSdblux;
    public final GLRender_SUeOQ7x ezDzCv6;
    public final String f6rOkeW;
    public final /* synthetic */ BiWD0 l844Z;
    public final /* synthetic */ int pCMOplmOO;
    public final /* synthetic */ String ul9uLJUM;
    public final yLL1s whjgU;
    public final /* synthetic */ long yzolvGg;

    public Timeline_cbgfb(String str, long j, BiWD0 biWD0, wrznDVW wrzndvw, OeH2scV0n oeH2scV0n, int i, HsZSY hsZSY, lHeGSFXII lhegsfxii, r6tv99dhV r6tv99dhv, long j2, long j3, HZG6iE9 hZG6iE9) {
        this.ul9uLJUM = str;
        this.l844Z = biWD0;
        this.UgSSdblux = wrzndvw;
        this.HFMOOd6dn = oeH2scV0n;
        this.pCMOplmOO = i;
        this.ADIKda = hsZSY;
        this.AAWjF6fH = lhegsfxii;
        this.QVd7WzeM = r6tv99dhv;
        this.ETXmI = j2;
        this.yzolvGg = j3;
        this.LyrUgTu = hZG6iE9;
        this.f6rOkeW = str;
        this.whjgU = new yLL1s(0, (int) Math.round((j * i) / 1000.0d), 1);
        this.ezDzCv6 = new GLRender_SUeOQ7x(i, 20);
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
        int round = (int) Math.round((O6GpiiET(j) * this.pCMOplmOO) / 1000.0d);
        yLL1s yll1s = this.whjgU;
        return EffectDef_p54LN8d.Nz1TwXGk(round, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        wrznDVW wrzndvw = this.UgSSdblux;
        String str = wrzndvw.f6rOkeW;
        BiWD0 biWD0 = this.l844Z;
        List ADIKda = biWD0.ADIKda(str, "time:remap");
        if (ADIKda.isEmpty()) {
            ADIKda = EffectDef_s4NUsDJA4.ADIKda(wrzndvw, this.yzolvGg);
        }
        biWD0.UgSSdblux(wrzndvw.f6rOkeW, "time:remap", DepthMeshTextureRenderer.nRQYckxJL(ADIKda, j, O6GpiiET(j), j2));
        this.HFMOOd6dn.f6rOkeW();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    public final long O6GpiiET(long j) {
        r6tv99dhV r6tv99dhv = this.QVd7WzeM;
        wrznDVW wrzndvw = this.UgSSdblux;
        HsZSY hsZSY = this.ADIKda;
        if (hsZSY == null || this.AAWjF6fH != null) {
            return Timeline_t78RT.vm8bbaTX(r6tv99dhv, wrzndvw, j);
        }
        long round = Math.round(Timeline_an1.EdgpIq(r6tv99dhv, wrzndvw.f6rOkeW, wrzndvw.pCMOplmOO, hsZSY, j, null) != null ? r9.floatValue() : Timeline_an1.DeqBrqJkz(hsZSY, wrzndvw.pCMOplmOO, j));
        if (round < 0) {
            return 0L;
        }
        return round;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.LyrUgTu.invoke("time:remap", this.ul9uLJUM);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.l844Z.ADIKda(this.UgSSdblux.f6rOkeW, "time:remap")) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        wrznDVW wrzndvw = this.UgSSdblux;
        String str = wrzndvw.f6rOkeW;
        BiWD0 biWD0 = this.l844Z;
        List ADIKda = biWD0.ADIKda(str, "time:remap");
        if (ADIKda.isEmpty()) {
            ADIKda = EffectDef_s4NUsDJA4.ADIKda(wrzndvw, this.yzolvGg);
        }
        List list = ADIKda;
        yLL1s yll1s = this.whjgU;
        biWD0.UgSSdblux(wrzndvw.f6rOkeW, "time:remap", DepthMeshTextureRenderer.QVd7WzeM(list, j, Math.round((EffectDef_p54LN8d.Nz1TwXGk(i, yll1s.ADIKda, yll1s.AAWjF6fH) * 1000.0d) / this.pCMOplmOO), d24Zke.LINEAR, this.ETXmI));
        this.HFMOOd6dn.f6rOkeW();
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return "time:remap";
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.f6rOkeW;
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
        return !this.l844Z.ADIKda(this.UgSSdblux.f6rOkeW, "time:remap").isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.whjgU;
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
