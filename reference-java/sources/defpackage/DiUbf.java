package defpackage;

/* loaded from: classes.dex */
public final class DiUbf {
    public final DataModel_V5wTnZ AAWjF6fH;
    public final DataModel_V5wTnZ ADIKda;
    public final DataModel_V5wTnZ ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public final DataModel_V5wTnZ QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_V5wTnZ ezDzCv6;
    public final String f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final String whjgU;

    public DiUbf(String str, QWR0q2V qWR0q2V, String str2) {
        str.getClass();
        qWR0q2V.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(qWR0q2V);
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        Boolean bool = Boolean.FALSE;
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(new GXIrryl0(0L));
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        this.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(JUSbAW.ADIKda);
        this.QVd7WzeM = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    }

    public final void UgSSdblux(xDn4fNikm xdn4fnikm) {
        this.l844Z.setValue(null);
        if (!EffectDef_kpF3wsvz.efpUr(xdn4fnikm, whjgU())) {
            this.UgSSdblux.setValue(null);
        }
        this.ul9uLJUM.setValue(xdn4fnikm);
    }

    public final QWR0q2V ezDzCv6() {
        return (QWR0q2V) this.ezDzCv6.getValue();
    }

    public final boolean f6rOkeW() {
        return ((Boolean) this.QVd7WzeM.getValue()).booleanValue();
    }

    public final void l844Z(long j) {
        this.pCMOplmOO.setValue(new GXIrryl0(j));
    }

    public final boolean ul9uLJUM(xDn4fNikm xdn4fnikm, VlqFMIt vlqFMIt) {
        return !EffectDef_kpF3wsvz.efpUr((xDn4fNikm) this.UgSSdblux.getValue(), xdn4fnikm) && vlqFMIt.whjgU() && vlqFMIt.ezDzCv6() && EffectDef_wUzRf.HyZdy(vlqFMIt);
    }

    public final xDn4fNikm whjgU() {
        return (xDn4fNikm) this.ul9uLJUM.getValue();
    }
}
