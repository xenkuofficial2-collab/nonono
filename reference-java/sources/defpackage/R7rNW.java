package defpackage;

/* loaded from: classes.dex */
public final class R7rNW implements BjKJWH {
    public final DataModel_V5wTnZ UgSSdblux;
    public final dLG4I f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final RnsX1Q whjgU = new RnsX1Q(this);
    public final LhQ5LrUVs ezDzCv6 = new LhQ5LrUVs();

    public R7rNW(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
        Boolean bool = Boolean.FALSE;
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return ((Boolean) this.ul9uLJUM.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return ((Number) this.f6rOkeW.invoke(Float.valueOf(f))).floatValue();
    }

    @Override // defpackage.BjKJWH
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new WorkMgr_AkL4EL2G4(this, thEksu, hZG6iE9, (Skjdi) null, 13), zoQjxgQI);
        return AAWjF6fH == cHVQD.ADIKda ? AAWjF6fH : RHta768t.f6rOkeW;
    }
}
