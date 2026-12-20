package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class HwgMhIkM implements DzgBfVgY {
    public final /* synthetic */ HZG6iE9 AAWjF6fH;
    public final /* synthetic */ long ADIKda;
    public final /* synthetic */ Float HFMOOd6dn;
    public final /* synthetic */ r6tv99dhV UgSSdblux;
    public final /* synthetic */ String ezDzCv6;
    public final String f6rOkeW;
    public final /* synthetic */ String l844Z;
    public final /* synthetic */ dLG4I pCMOplmOO;
    public final /* synthetic */ BiWD0 ul9uLJUM;
    public final yLL1s whjgU = new yLL1s(0, Math.round(200.0f), 1);

    public HwgMhIkM(long j, dLG4I dlg4i, HZG6iE9 hZG6iE9, BiWD0 biWD0, r6tv99dhV r6tv99dhv, Float f, String str, String str2) {
        this.ezDzCv6 = str;
        this.ul9uLJUM = biWD0;
        this.l844Z = str2;
        this.UgSSdblux = r6tv99dhv;
        this.HFMOOd6dn = f;
        this.pCMOplmOO = dlg4i;
        this.ADIKda = j;
        this.AAWjF6fH = hZG6iE9;
        this.f6rOkeW = str;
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
        int round = Math.round(O6GpiiET(j) * 100.0f);
        yLL1s yll1s = this.whjgU;
        return EffectDef_p54LN8d.Nz1TwXGk(round, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        BiWD0 biWD0 = this.ul9uLJUM;
        String str = this.l844Z;
        List ADIKda = biWD0.ADIKda(str, "audio:volume");
        float O6GpiiET = O6GpiiET(j);
        List nRQYckxJL = DepthMeshTextureRenderer.nRQYckxJL(ADIKda, j, O6GpiiET, j2);
        biWD0.UgSSdblux(str, "audio:volume", nRQYckxJL);
        if (nRQYckxJL.isEmpty()) {
            this.pCMOplmOO.invoke(Float.valueOf(O6GpiiET));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    public final float O6GpiiET(long j) {
        List UgSSdblux = this.UgSSdblux.UgSSdblux(this.l844Z, "audio:volume");
        Float f = this.HFMOOd6dn;
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, j, f != null ? f.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 2.0f);
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.AAWjF6fH.invoke("audio:volume", this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.ul9uLJUM.ADIKda(this.l844Z, "audio:volume")) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(i / 100.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f);
        BiWD0 biWD0 = this.ul9uLJUM;
        String str = this.l844Z;
        List ADIKda = biWD0.ADIKda(str, "audio:volume");
        if (ADIKda.isEmpty()) {
            this.pCMOplmOO.invoke(Float.valueOf(j8bBm6Bc));
        } else {
            biWD0.UgSSdblux(str, "audio:volume", DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, j8bBm6Bc, d24Zke.LINEAR, this.ADIKda));
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return new Graphics_Owk69U7t(18);
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return "audio:volume";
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
        return !this.ul9uLJUM.ADIKda(this.l844Z, "audio:volume").isEmpty();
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
