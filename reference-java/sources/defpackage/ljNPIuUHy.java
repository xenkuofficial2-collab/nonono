package defpackage;

/* loaded from: classes.dex */
public final class ljNPIuUHy {
    public gmEdy1 AAWjF6fH;
    public final DataModel_V5wTnZ ADIKda;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public gmEdy1 QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final XhCyHgS5Z ezDzCv6;
    public final umLoksz f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final GLRender_Bf9bOH ul9uLJUM;
    public final VOBpJf whjgU;

    public ljNPIuUHy(String str, umLoksz umloksz, VOBpJf vOBpJf, XhCyHgS5Z xhCyHgS5Z, GLRender_Bf9bOH bf9bOH) {
        umloksz.getClass();
        this.f6rOkeW = umloksz;
        this.whjgU = vOBpJf;
        this.ezDzCv6 = xhCyHgS5Z;
        this.ul9uLJUM = bf9bOH;
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(str);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    }

    public final void ezDzCv6(boolean Ads_z) {
        this.pCMOplmOO.setValue(Boolean.valueOf(Ads_z));
    }

    public final void f6rOkeW(String str, dLG4I dlg4i, GDlMcAC gDlMcAC) {
        str.getClass();
        if (((Boolean) this.pCMOplmOO.getValue()).booleanValue() || ((Float) this.HFMOOd6dn.getValue()) != null) {
            return;
        }
        ezDzCv6(true);
        ul9uLJUM(null);
        this.QVd7WzeM = EffectDef_kpF3wsvz.udFZ2CUi(this.f6rOkeW, null, null, new Graphics_DH2cbX(this, str, gDlMcAC, dlg4i, null), 3);
    }

    public final void ul9uLJUM(String str) {
        this.ADIKda.setValue(str);
    }

    public final void whjgU(Float f) {
        this.HFMOOd6dn.setValue(f);
    }
}
