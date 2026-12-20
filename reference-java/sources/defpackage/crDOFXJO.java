package defpackage;

/* loaded from: classes.dex */
public final class crDOFXJO {
    public final t1 ADIKda;
    public gmEdy1 HFMOOd6dn;
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_V5wTnZ ezDzCv6;
    public final DataModel_V5wTnZ f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final DataModel_j7erPF ul9uLJUM;
    public final DataModel_V5wTnZ whjgU;

    public crDOFXJO() {
        QN0A0bX qN0A0bX = QN0A0bX.f6rOkeW;
        this.whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(qN0A0bX);
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.ul9uLJUM = new DataModel_j7erPF(1.0f);
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(u3kuG.ADIKda);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(ZrjUVK.ADIKda);
        t1 t1Var = new t1();
        t1Var.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        t1Var.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(qN0A0bX);
        t1Var.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        t1Var.yzolvGg = EffectDef_lpDEzQ097.Nz1TwXGk(t1.wZgCypW);
        t1Var.LyrUgTu = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        this.ADIKda = t1Var;
    }

    public final JHD6Z5iL UgSSdblux(String str) {
        str.getClass();
        if (str.equals(whjgU())) {
            return (JHD6Z5iL) this.ezDzCv6.getValue();
        }
        return null;
    }

    public final void ezDzCv6(String str) {
        gmEdy1 gmedy1 = this.HFMOOd6dn;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.HFMOOd6dn = null;
        this.f6rOkeW.setValue(str);
        this.whjgU.setValue(QN0A0bX.f6rOkeW);
        this.ezDzCv6.setValue(null);
        this.ul9uLJUM.ADIKda(1.0f);
        this.l844Z.setValue(Boolean.FALSE);
        this.UgSSdblux.setValue(u3kuG.ADIKda);
    }

    public final lbPc7RGt0 f6rOkeW() {
        return this.HFMOOd6dn;
    }

    public final void l844Z(WGVkoH wGVkoH) {
        this.whjgU.setValue(wGVkoH);
    }

    public final void ul9uLJUM() {
        this.HFMOOd6dn = null;
    }

    public final String whjgU() {
        return (String) this.f6rOkeW.getValue();
    }
}
