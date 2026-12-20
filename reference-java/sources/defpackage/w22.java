package defpackage;

/* loaded from: classes2.dex */
public final class w22 extends ro1 {
    @Override // defpackage.ro1
    public final void HFMOOd6dn(Object obj, long j, byte Ads_b) {
        if (x22.HFMOOd6dn) {
            x22.ezDzCv6(obj, j, Ads_b);
        } else {
            x22.ul9uLJUM(obj, j, Ads_b);
        }
    }

    @Override // defpackage.ro1
    public final boolean K9OlLG(long j, Object obj) {
        return x22.HFMOOd6dn ? x22.yzolvGg(j, obj) : x22.LyrUgTu(j, obj);
    }

    @Override // defpackage.ro1
    public final void LyrUgTu(Object obj, long j, float f) {
        this.f6rOkeW.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.ro1
    public final void QVd7WzeM(Object obj, long j, double d) {
        this.f6rOkeW.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.ro1
    public final void UgSSdblux(Object obj, long j, boolean Ads_z) {
        if (x22.HFMOOd6dn) {
            x22.ezDzCv6(obj, j, Ads_z ? (byte) 1 : (byte) 0);
        } else {
            x22.ul9uLJUM(obj, j, Ads_z ? (byte) 1 : (byte) 0);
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
}
