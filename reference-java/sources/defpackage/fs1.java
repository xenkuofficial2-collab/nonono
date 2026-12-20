package defpackage;

/* loaded from: classes2.dex */
public final class fs1 extends ro1 {
    @Override // defpackage.ro1
    public final void ETXmI(Object obj, long j, float f) {
        this.f6rOkeW.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.ro1
    public final void UgSSdblux(Object obj, long j, boolean Ads_z) {
        if (is1.l844Z) {
            is1.UgSSdblux(obj, j, Ads_z);
        } else {
            is1.HFMOOd6dn(obj, j, Ads_z);
        }
    }

    @Override // defpackage.ro1
    public final float ezDzCv6(long j, Object obj) {
        return Float.intBitsToFloat(this.f6rOkeW.getInt(obj, j));
    }

    @Override // defpackage.ro1
    public final double f6rOkeW(long j, Object obj) {
        return Double.longBitsToDouble(this.f6rOkeW.getLong(obj, j));
    }

    @Override // defpackage.ro1
    public final void pCMOplmOO(Object obj, long j, double d) {
        this.f6rOkeW.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.ro1
    public final boolean wZgCypW(long j, Object obj) {
        return is1.l844Z ? is1.QVd7WzeM(j, obj) : is1.ETXmI(j, obj);
    }
}
