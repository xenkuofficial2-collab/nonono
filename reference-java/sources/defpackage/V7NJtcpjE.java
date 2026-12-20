package defpackage;

/* loaded from: classes.dex */
public final class V7NJtcpjE {
    public static final float[] UgSSdblux = {0.25f, 0.33333334f, 0.5f, 0.6666667f, 1.0f, 1.5f, 2.0f, 3.0f, 4.0f, 6.0f, 8.0f};
    public final DataModel_V5wTnZ ezDzCv6;
    public final DataModel_j7erPF f6rOkeW = new DataModel_j7erPF(1.0f);
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(new GXIrryl0(0));
    public long ul9uLJUM = 0;
    public long l844Z = 0;

    public V7NJtcpjE(boolean Ads_z) {
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
    }

    public final void HFMOOd6dn(long j, float f) {
        DataModel_j7erPF j7erpf = this.f6rOkeW;
        if (f == j7erpf.HFMOOd6dn()) {
            return;
        }
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j, GXIrryl0.ADIKda(GXIrryl0.HFMOOd6dn(j, f6rOkeW()), f / j7erpf.HFMOOd6dn()));
        j7erpf.ADIKda(f);
        if (!whjgU()) {
            HFMOOd6dn = EffectDef_mkhcLAB.YjE2wtb2(f, HFMOOd6dn, this.ul9uLJUM, this.l844Z);
        }
        l844Z(HFMOOd6dn);
    }

    public final void UgSSdblux(boolean Ads_z) {
        this.ezDzCv6.setValue(Boolean.valueOf(Ads_z));
        if (Ads_z) {
            return;
        }
        l844Z(EffectDef_mkhcLAB.YjE2wtb2(this.f6rOkeW.HFMOOd6dn(), f6rOkeW(), this.ul9uLJUM, this.l844Z));
    }

    public final void ezDzCv6(long j) {
        if (whjgU()) {
            l844Z(GXIrryl0.pCMOplmOO(f6rOkeW(), j));
            return;
        }
        DataModel_j7erPF j7erpf = this.f6rOkeW;
        if (j7erpf.HFMOOd6dn() > 1.0f) {
            l844Z(EffectDef_mkhcLAB.YjE2wtb2(j7erpf.HFMOOd6dn(), GXIrryl0.pCMOplmOO(f6rOkeW(), j), this.ul9uLJUM, this.l844Z));
        }
    }

    public final long f6rOkeW() {
        return ((GXIrryl0) this.whjgU.getValue()).f6rOkeW;
    }

    public final void l844Z(long j) {
        this.whjgU.setValue(new GXIrryl0(j));
    }

    public final void ul9uLJUM(long j, float f) {
        if (whjgU()) {
            long j2 = this.ul9uLJUM;
            long floatToRawIntBits = Float.floatToRawIntBits(((int) (j2 >> 32)) / 2.0f);
            HFMOOd6dn(GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(((int) (j2 & 4294967295L)) / 2.0f) & 4294967295L) | (floatToRawIntBits << 32)), EffectDef_p54LN8d.j8bBm6Bc(f, 0.25f, 8.0f));
        }
    }

    public final boolean whjgU() {
        return ((Boolean) this.ezDzCv6.getValue()).booleanValue();
    }
}
