package defpackage;

/* loaded from: classes.dex */
public final class i54hsDt implements BjKJWH {
    public static final WorkMgr_kKz4q ADIKda = new WorkMgr_kKz4q(new UvFCBjnK9(18), 11, new zlCKpv(20));
    public final DataModel_rDGEZzxE f6rOkeW;
    public float l844Z;
    public final DataModel_rDGEZzxE whjgU = new DataModel_rDGEZzxE(0);
    public final fz3a4 ezDzCv6 = new fz3a4();
    public final DataModel_rDGEZzxE ul9uLJUM = new DataModel_rDGEZzxE(Integer.MAX_VALUE);
    public final R7rNW UgSSdblux = new R7rNW(new AuFPSN(this, 2));
    public final RYpepIW HFMOOd6dn = EffectDef_lpDEzQ097.rj2oTU(new uFMbmaI(this, 1));
    public final RYpepIW pCMOplmOO = EffectDef_lpDEzQ097.rj2oTU(new uFMbmaI(this, 2));

    public i54hsDt(int i) {
        this.f6rOkeW = new DataModel_rDGEZzxE(i);
    }

    @Override // defpackage.BjKJWH
    public final boolean ezDzCv6() {
        return ((Boolean) this.HFMOOd6dn.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return this.UgSSdblux.f6rOkeW();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return this.UgSSdblux.l844Z(f);
    }

    @Override // defpackage.BjKJWH
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        Object ul9uLJUM = this.UgSSdblux.ul9uLJUM(thEksu, hZG6iE9, zoQjxgQI);
        return ul9uLJUM == cHVQD.ADIKda ? ul9uLJUM : RHta768t.f6rOkeW;
    }

    @Override // defpackage.BjKJWH
    public final boolean whjgU() {
        return ((Boolean) this.pCMOplmOO.getValue()).booleanValue();
    }
}
