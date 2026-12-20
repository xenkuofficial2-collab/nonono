package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class jOxFQv implements DzgBfVgY {
    public final /* synthetic */ l7wYZH AAWjF6fH;
    public final dLG4I ADIKda;
    public final /* synthetic */ String ETXmI;
    public final iSrlW8ZYG HFMOOd6dn;
    public final /* synthetic */ dLG4I K9OlLG;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ VYOb3qYYf QVd7WzeM;
    public final xvIt4wS4 UgSSdblux;
    public final /* synthetic */ long VqSO4Lt;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final yLL1s l844Z;
    public final boolean pCMOplmOO;
    public final /* synthetic */ HZG6iE9 qLct9R1Ik;
    public final String ul9uLJUM;
    public final /* synthetic */ r6tv99dhV wZgCypW;
    public final String whjgU;
    public final /* synthetic */ BiWD0 yzolvGg;

    public jOxFQv(l7wYZH l7wyzh, VYOb3qYYf vYOb3qYYf, clnTCv2M clntcv2m, String str, BiWD0 biWD0, String str2, r6tv99dhV r6tv99dhv, dLG4I dlg4i, long j, HZG6iE9 hZG6iE9) {
        this.AAWjF6fH = l7wyzh;
        this.QVd7WzeM = vYOb3qYYf;
        this.ETXmI = str;
        this.yzolvGg = biWD0;
        this.LyrUgTu = str2;
        this.wZgCypW = r6tv99dhv;
        this.K9OlLG = dlg4i;
        this.VqSO4Lt = j;
        this.qLct9R1Ik = hZG6iE9;
        String str3 = l7wyzh.f6rOkeW;
        str3.getClass();
        vYOb3qYYf.getClass();
        String rj2oTU = H6OWkXZ5h.rj2oTU("mask:", str3, ":", vYOb3qYYf.getId());
        this.f6rOkeW = rj2oTU;
        this.whjgU = rj2oTU;
        this.ezDzCv6 = Timeline_an1.vnhhF08tq(vYOb3qYYf, clntcv2m);
        this.ul9uLJUM = str;
        this.l844Z = new yLL1s(ModelVideoImportPipeline.JYycKj(vYOb3qYYf.ul9uLJUM()), ModelVideoImportPipeline.JYycKj(vYOb3qYYf.ezDzCv6()), 1);
        this.UgSSdblux = xvIt4wS4.ADIKda;
        this.HFMOOd6dn = iSrlW8ZYG.ADIKda;
        this.pCMOplmOO = true;
        this.ADIKda = luIRjL3A.f6rOkeW[vYOb3qYYf.l844Z().ordinal()] == 1 ? new qvLrDS(8) : new qvLrDS(9);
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
        int JYycKj = ModelVideoImportPipeline.JYycKj(EffectDef_wUzRf.OR3ZV9Ue(this.wZgCypW, this.LyrUgTu, this.AAWjF6fH, this.QVd7WzeM, j));
        yLL1s yll1s = this.l844Z;
        return EffectDef_p54LN8d.Nz1TwXGk(JYycKj, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return this.ul9uLJUM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [BiWD0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        ?? QVd7WzeM;
        ?? r1 = this.yzolvGg;
        String str = this.LyrUgTu;
        String str2 = this.f6rOkeW;
        List ADIKda = r1.ADIKda(str, str2);
        float OR3ZV9Ue = EffectDef_wUzRf.OR3ZV9Ue(this.wZgCypW, str, this.AAWjF6fH, this.QVd7WzeM, j);
        AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(j, j2, ADIKda);
        if (jFnKp != null) {
            QVd7WzeM = new ArrayList();
            for (Object obj : ADIKda) {
                if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj).ADIKda, jFnKp.ADIKda)) {
                    QVd7WzeM.add(obj);
                }
            }
        } else {
            QVd7WzeM = DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, OR3ZV9Ue, d24Zke.LINEAR, j2);
        }
        r1.UgSSdblux(str, str2, QVd7WzeM);
        if (QVd7WzeM.isEmpty()) {
            this.K9OlLG.invoke(new g9Dzl(this.QVd7WzeM, OR3ZV9Ue, 0));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.qLct9R1Ik.invoke(this.f6rOkeW, this.ETXmI + " · " + this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.yzolvGg.ADIKda(this.LyrUgTu, this.f6rOkeW)) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        VYOb3qYYf vYOb3qYYf = this.QVd7WzeM;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(i, vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6());
        BiWD0 biWD0 = this.yzolvGg;
        String str = this.LyrUgTu;
        String str2 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str, str2);
        if (!ADIKda.isEmpty()) {
            biWD0.UgSSdblux(str, str2, DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, j8bBm6Bc, d24Zke.LINEAR, this.VqSO4Lt));
        } else {
            this.K9OlLG.invoke(new g9Dzl(vYOb3qYYf, j8bBm6Bc, 1));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.ADIKda;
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
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return !this.yzolvGg.ADIKda(this.LyrUgTu, this.f6rOkeW).isEmpty();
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
        return this.UgSSdblux;
    }
}
