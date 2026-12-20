package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ZBJonTSW implements DzgBfVgY {
    public final String AAWjF6fH;
    public final String ADIKda;
    public final int ETXmI;
    public final String HFMOOd6dn;
    public final PoseTrack_XWtVkYo K9OlLG;
    public final int LyrUgTu;
    public final int QVd7WzeM;
    public final List UgSSdblux;
    public final wrznDVW ezDzCv6;
    public final AdiWBdA f6rOkeW;
    public final String l844Z;
    public final String pCMOplmOO;
    public final fGWhN ul9uLJUM;
    public final yLL1s wZgCypW;
    public final WcEWMG whjgU;
    public final int yzolvGg;

    public ZBJonTSW(AdiWBdA adiWBdA, WcEWMG wcEWMG, wrznDVW wrzndvw, fGWhN fgwhn, String str, List list, String str2) {
        wrzndvw.getClass();
        fgwhn.getClass();
        this.f6rOkeW = adiWBdA;
        this.whjgU = wcEWMG;
        this.ezDzCv6 = wrzndvw;
        this.ul9uLJUM = fgwhn;
        this.l844Z = str;
        this.UgSSdblux = list;
        this.HFMOOd6dn = str2;
        String str3 = fgwhn.f6rOkeW;
        String ETXmI = x81uH1X.ETXmI(str3, "param:", str3, ":value");
        this.pCMOplmOO = ETXmI;
        this.ADIKda = ETXmI;
        this.AAWjF6fH = fgwhn.whjgU;
        int wG8XtF = PoseTrack_HQZUzW.wG8XtF(fgwhn);
        this.QVd7WzeM = wG8XtF;
        int LjzdkTaiR = PoseTrack_HQZUzW.LjzdkTaiR(wG8XtF);
        this.ETXmI = LjzdkTaiR;
        float f = LjzdkTaiR;
        int JYycKj = ModelVideoImportPipeline.JYycKj(fgwhn.ezDzCv6 * f);
        this.yzolvGg = JYycKj;
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(fgwhn.ul9uLJUM * f);
        int i = JYycKj + 1;
        JYycKj2 = JYycKj2 < i ? i : JYycKj2;
        this.LyrUgTu = JYycKj2;
        this.wZgCypW = new yLL1s(JYycKj, JYycKj2, 1);
        this.K9OlLG = new PoseTrack_XWtVkYo(14, this);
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
        return EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(this.f6rOkeW.UgSSdblux(this.ezDzCv6, this.ul9uLJUM, j) * this.ETXmI), this.yzolvGg, this.LyrUgTu);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        this.f6rOkeW.yzolvGg(this.ezDzCv6, this.ul9uLJUM);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        String str = this.ezDzCv6.f6rOkeW;
        str.getClass();
        String str2 = this.pCMOplmOO;
        str2.getClass();
        ((GDlMcAC) this.whjgU.K9OlLG.getValue()).whjgU(str, str2, this.l844Z);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.f6rOkeW.LyrUgTu(this.ezDzCv6, this.ul9uLJUM)) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        this.f6rOkeW.qLct9R1Ik(this.ezDzCv6, this.ul9uLJUM, i / this.ETXmI);
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.K9OlLG;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return this.whjgU.ezDzCv6.whjgU(this.ezDzCv6.f6rOkeW, this.pCMOplmOO) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return !this.f6rOkeW.LyrUgTu(this.ezDzCv6, this.ul9uLJUM).isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.wZgCypW;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        AdiWBdA adiWBdA = this.f6rOkeW;
        WcEWMG wcEWMG = adiWBdA.f6rOkeW;
        wrznDVW wrzndvw = this.ezDzCv6;
        wrzndvw.getClass();
        fGWhN fgwhn = this.ul9uLJUM;
        fgwhn.getClass();
        if (adiWBdA.whjgU.f6rOkeW() != null || adiWBdA.LyrUgTu(wrzndvw, fgwhn).isEmpty()) {
            return;
        }
        Object ADIKda = wcEWMG.ADIKda();
        String str = wrzndvw.f6rOkeW;
        String str2 = fgwhn.f6rOkeW;
        adiWBdA.VqSO4Lt(str, x81uH1X.ETXmI(str2, "param:", str2, ":value"), iSrlW8ZYG.ADIKda);
        wcEWMG.whjgU(ADIKda);
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        String str = this.ezDzCv6.f6rOkeW;
        str.getClass();
        String str2 = this.pCMOplmOO;
        str2.getClass();
        ((GDlMcAC) this.whjgU.VqSO4Lt.getValue()).whjgU(str, str2, this.l844Z);
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return this.UgSSdblux;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
