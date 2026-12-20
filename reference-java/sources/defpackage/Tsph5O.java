package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class Tsph5O implements DzgBfVgY {
    public final /* synthetic */ HZG6iE9 AAWjF6fH;
    public final /* synthetic */ long ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ r6tv99dhV HFMOOd6dn;
    public final Object QVd7WzeM;
    public final /* synthetic */ BiWD0 UgSSdblux;
    public final String ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ String l844Z;
    public final /* synthetic */ dLG4I pCMOplmOO;
    public final yLL1s ul9uLJUM;
    public final String whjgU;
    public final /* synthetic */ Object yzolvGg;

    public Tsph5O(String str, clnTCv2M clntcv2m, BiWD0 biWD0, wrznDVW wrzndvw, r6tv99dhV r6tv99dhv, LRzXLP lRzXLP, dLG4I dlg4i, long j, HZG6iE9 hZG6iE9) {
        this.f6rOkeW = 1;
        this.l844Z = str;
        this.UgSSdblux = biWD0;
        this.ETXmI = wrzndvw;
        this.HFMOOd6dn = r6tv99dhv;
        this.yzolvGg = lRzXLP;
        this.pCMOplmOO = dlg4i;
        this.ADIKda = j;
        this.AAWjF6fH = hZG6iE9;
        this.whjgU = str;
        this.ezDzCv6 = EffectDef_kpF3wsvz.efpUr(str, "textpath:first") ? clntcv2m.pKfbhz1() : clntcv2m.jjXrY();
        this.ul9uLJUM = new yLL1s(-10000, 10000, 1);
        this.QVd7WzeM = new jIrlR(3);
    }

    private final void LjzdkTaiR() {
    }

    private final void O6GpiiET() {
    }

    private final void kYyJL6z() {
    }

    private final void v1apS() {
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        switch (this.f6rOkeW) {
        }
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        switch (this.f6rOkeW) {
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        switch (this.f6rOkeW) {
            case 0:
                return EffectDef_p54LN8d.Nz1TwXGk(Math.round(u7AVZt5(j) * 100.0f), 0, 100);
            default:
                return ModelVideoImportPipeline.JYycKj(nccOKIk2y(j));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        switch (this.f6rOkeW) {
        }
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        int i = this.f6rOkeW;
        dLG4I dlg4i = this.pCMOplmOO;
        String str = this.l844Z;
        Object obj = this.ETXmI;
        BiWD0 biWD0 = this.UgSSdblux;
        switch (i) {
            case 0:
                String str2 = (String) obj;
                List ADIKda = biWD0.ADIKda(str2, str);
                float u7AVZt5 = u7AVZt5(j);
                List nRQYckxJL = DepthMeshTextureRenderer.nRQYckxJL(ADIKda, j, u7AVZt5, j2);
                biWD0.UgSSdblux(str2, str, nRQYckxJL);
                if (nRQYckxJL.isEmpty()) {
                    dlg4i.invoke(Float.valueOf(u7AVZt5));
                    break;
                }
                break;
            default:
                float nccOKIk2y = nccOKIk2y(j);
                List nRQYckxJL2 = DepthMeshTextureRenderer.nRQYckxJL(efpUr(), j, nccOKIk2y, j2);
                biWD0.UgSSdblux(((wrznDVW) obj).f6rOkeW, str, nRQYckxJL2);
                if (nRQYckxJL2.isEmpty()) {
                    dlg4i.invoke(new PIA2h9l(str, nccOKIk2y, 5));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        switch (this.f6rOkeW) {
        }
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        int i = this.f6rOkeW;
        String str = this.l844Z;
        HZG6iE9 hZG6iE9 = this.AAWjF6fH;
        switch (i) {
            case 0:
                hZG6iE9.invoke(str, (String) this.QVd7WzeM);
                break;
            default:
                hZG6iE9.invoke(str, this.ezDzCv6);
                break;
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        switch (this.f6rOkeW) {
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        switch (this.f6rOkeW) {
            case 0:
                if (DepthMeshTextureRenderer.jFnKp(j, j2, this.UgSSdblux.ADIKda((String) this.ETXmI, this.l844Z)) != null) {
                    break;
                }
                break;
            default:
                if (DepthMeshTextureRenderer.jFnKp(j, j2, efpUr()) != null) {
                    break;
                }
                break;
        }
        return true;
    }

    public List efpUr() {
        return this.UgSSdblux.ADIKda(((wrznDVW) this.ETXmI).f6rOkeW, this.l844Z);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        switch (this.f6rOkeW) {
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        int i2 = this.f6rOkeW;
        Object obj = this.ETXmI;
        BiWD0 biWD0 = this.UgSSdblux;
        dLG4I dlg4i = this.pCMOplmOO;
        String str = this.l844Z;
        switch (i2) {
            case 0:
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(i / 100.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                String str2 = (String) obj;
                List ADIKda = biWD0.ADIKda(str2, str);
                if (!ADIKda.isEmpty()) {
                    biWD0.UgSSdblux(str2, str, DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, j8bBm6Bc, d24Zke.LINEAR, this.ADIKda));
                    break;
                } else {
                    dlg4i.invoke(Float.valueOf(j8bBm6Bc));
                    break;
                }
            default:
                float IexGxNR = EffectDef_p54LN8d.IexGxNR(i, this.ul9uLJUM);
                if (!efpUr().isEmpty()) {
                    biWD0.UgSSdblux(((wrznDVW) obj).f6rOkeW, str, DepthMeshTextureRenderer.QVd7WzeM(efpUr(), j, IexGxNR, d24Zke.LINEAR, this.ADIKda));
                    break;
                } else {
                    dlg4i.invoke(new PIA2h9l(str, IexGxNR, 5));
                    break;
                }
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        switch (this.f6rOkeW) {
            case 0:
                return new Graphics_Owk69U7t(18);
            default:
                return (jIrlR) this.QVd7WzeM;
        }
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        int i = this.f6rOkeW;
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        switch (this.f6rOkeW) {
        }
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        int i = this.f6rOkeW;
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        switch (this.f6rOkeW) {
        }
        return false;
    }

    public float nccOKIk2y(long j) {
        String str = ((wrznDVW) this.ETXmI).f6rOkeW;
        LRzXLP lRzXLP = (LRzXLP) this.yzolvGg;
        str.getClass();
        String str2 = this.l844Z;
        str2.getClass();
        List UgSSdblux = this.HFMOOd6dn.UgSSdblux(str, str2);
        List list = MSKXjlT.f6rOkeW;
        return DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, j, str2.equals("textpath:first") ? lRzXLP.l844Z : lRzXLP.UgSSdblux);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        boolean isEmpty;
        switch (this.f6rOkeW) {
            case 0:
                isEmpty = this.UgSSdblux.ADIKda((String) this.ETXmI, this.l844Z).isEmpty();
                break;
            default:
                isEmpty = efpUr().isEmpty();
                break;
        }
        return !isEmpty;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        switch (this.f6rOkeW) {
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        switch (this.f6rOkeW) {
        }
        return this.ul9uLJUM;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        int i = this.f6rOkeW;
    }

    public float u7AVZt5(long j) {
        String str = (String) this.ETXmI;
        Float f = (Float) this.yzolvGg;
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(this.HFMOOd6dn.UgSSdblux(str, this.l844Z), j, f != null ? f.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        int i = this.f6rOkeW;
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        int i = this.f6rOkeW;
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        switch (this.f6rOkeW) {
        }
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        int i = this.f6rOkeW;
        return xvIt4wS4.ADIKda;
    }

    public Tsph5O(String str, String str2, BiWD0 biWD0, String str3, r6tv99dhV r6tv99dhv, Float f, dLG4I dlg4i, long j, HZG6iE9 hZG6iE9) {
        this.f6rOkeW = 0;
        this.l844Z = str;
        this.QVd7WzeM = str2;
        this.UgSSdblux = biWD0;
        this.ETXmI = str3;
        this.HFMOOd6dn = r6tv99dhv;
        this.yzolvGg = f;
        this.pCMOplmOO = dlg4i;
        this.ADIKda = j;
        this.AAWjF6fH = hZG6iE9;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        this.ul9uLJUM = new yLL1s(0, 100, 1);
    }
}
