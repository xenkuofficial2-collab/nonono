package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class aauWYXH implements DzgBfVgY {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ BiWD0 ADIKda;
    public final /* synthetic */ p6aM5 ETXmI;
    public final ZD4P9q HFMOOd6dn;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ r6tv99dhV QVd7WzeM;
    public final dLG4I UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final yLL1s l844Z;
    public final /* synthetic */ kgYC8Hg pCMOplmOO;
    public final String ul9uLJUM;
    public final /* synthetic */ N1yj0Kke wZgCypW;
    public final String whjgU;
    public final /* synthetic */ VBnHPl yzolvGg;

    public aauWYXH(kgYC8Hg kgyc8hg, clnTCv2M clntcv2m, BiWD0 biWD0, String str, r6tv99dhV r6tv99dhv, p6aM5 p6am5, VBnHPl vBnHPl, long j, N1yj0Kke n1yj0Kke) {
        this.pCMOplmOO = kgyc8hg;
        this.ADIKda = biWD0;
        this.AAWjF6fH = str;
        this.QVd7WzeM = r6tv99dhv;
        this.ETXmI = p6am5;
        this.yzolvGg = vBnHPl;
        this.LyrUgTu = j;
        this.wZgCypW = n1yj0Kke;
        String f6rOkeW = m89cWBg3t.f6rOkeW(kgyc8hg);
        this.f6rOkeW = f6rOkeW;
        this.whjgU = f6rOkeW;
        this.ezDzCv6 = EffectDef_a21.UhKhm3qDn(kgyc8hg, clntcv2m);
        this.ul9uLJUM = clntcv2m.FVqNx();
        this.l844Z = new yLL1s(ModelVideoImportPipeline.JYycKj(kgyc8hg.ezDzCv6()), ModelVideoImportPipeline.JYycKj(kgyc8hg.whjgU()), 1);
        kgYC8Hg kgyc8hg2 = kgYC8Hg.ANGLE;
        this.UgSSdblux = kgyc8hg == kgyc8hg2 ? new KdoVZ(15) : new KdoVZ(16);
        this.HFMOOd6dn = kgyc8hg == kgyc8hg2 ? ZD4P9q.UgSSdblux : null;
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        int JYycKj = ModelVideoImportPipeline.JYycKj(O6GpiiET(j));
        yLL1s yll1s = this.l844Z;
        return EffectDef_p54LN8d.Nz1TwXGk(JYycKj, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        float O6GpiiET = O6GpiiET(j);
        BiWD0 biWD0 = this.ADIKda;
        String str = this.AAWjF6fH;
        String str2 = this.f6rOkeW;
        List nRQYckxJL = DepthMeshTextureRenderer.nRQYckxJL(biWD0.ADIKda(str, str2), j, O6GpiiET, j2);
        biWD0.UgSSdblux(str, str2, nRQYckxJL);
        if (nRQYckxJL.isEmpty()) {
            this.yzolvGg.invoke(new PIA2h9l(this.pCMOplmOO, O6GpiiET, 3));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    public final float O6GpiiET(long j) {
        kgYC8Hg kgyc8hg = this.pCMOplmOO;
        kgyc8hg.getClass();
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(this.QVd7WzeM.UgSSdblux(this.AAWjF6fH, m89cWBg3t.f6rOkeW(kgyc8hg)), j, this.ETXmI.whjgU(kgyc8hg)), kgyc8hg.ezDzCv6(), kgyc8hg.whjgU());
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.wZgCypW.invoke(this.f6rOkeW, this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.ADIKda.ADIKda(this.AAWjF6fH, this.f6rOkeW)) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        kgYC8Hg kgyc8hg = this.pCMOplmOO;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(i, kgyc8hg.ezDzCv6(), kgyc8hg.whjgU());
        BiWD0 biWD0 = this.ADIKda;
        String str = this.AAWjF6fH;
        String str2 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str, str2);
        if (ADIKda.isEmpty()) {
            this.yzolvGg.invoke(new PIA2h9l(kgyc8hg, j8bBm6Bc, 3));
        } else {
            biWD0.UgSSdblux(str, str2, DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, j8bBm6Bc, d24Zke.LINEAR, this.LyrUgTu));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.UgSSdblux;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.ezDzCv6;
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
        return !this.ADIKda.ADIKda(this.AAWjF6fH, this.f6rOkeW).isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.l844Z;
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
