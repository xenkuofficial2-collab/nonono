package defpackage;

/* loaded from: classes.dex */
public final class rEyZdt6 {
    public final DataModel_V5wTnZ f6rOkeW;
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(0);
    public final DataModel_V5wTnZ ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk("16:9");
    public final DataModel_V5wTnZ ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
    public final DataModel_V5wTnZ l844Z = EffectDef_lpDEzQ097.Nz1TwXGk("16");
    public final DataModel_V5wTnZ UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk("10");
    public final DataModel_V5wTnZ HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk("1080p");
    public final DataModel_V5wTnZ pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(30);

    public rEyZdt6(String str) {
        this.f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(str);
    }

    public final String f6rOkeW() {
        Integer JDp16 = IfHYK.JDp16((String) this.l844Z.getValue());
        if (JDp16 != null) {
            int intValue = JDp16.intValue();
            if (1 > intValue || intValue >= 1000) {
                JDp16 = null;
            }
            if (JDp16 != null) {
                int intValue2 = JDp16.intValue();
                Integer JDp162 = IfHYK.JDp16((String) this.UgSSdblux.getValue());
                if (JDp162 != null) {
                    int intValue3 = JDp162.intValue();
                    if (1 > intValue3 || intValue3 >= 1000) {
                        JDp162 = null;
                    }
                    if (JDp162 != null) {
                        return intValue2 + ":" + JDp162.intValue();
                    }
                }
            }
        }
        return null;
    }

    public final int whjgU() {
        return ((Number) this.pCMOplmOO.getValue()).intValue();
    }
}
