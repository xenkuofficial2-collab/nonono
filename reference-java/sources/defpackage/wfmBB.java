package defpackage;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class wfmBB extends hO6b4 {
    public final /* synthetic */ int whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ wfmBB(Unsafe unsafe, int i) {
        super(unsafe);
        this.whjgU = i;
    }

    @Override // defpackage.hO6b4
    public final void AAWjF6fH(Object obj, long j, boolean Ads_z) {
        switch (this.whjgU) {
            case 0:
                if (!HXfQI.HFMOOd6dn) {
                    HXfQI.ETXmI(obj, j, Ads_z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    HXfQI.QVd7WzeM(obj, j, Ads_z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!HXfQI.HFMOOd6dn) {
                    HXfQI.ETXmI(obj, j, Ads_z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    HXfQI.QVd7WzeM(obj, j, Ads_z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // defpackage.hO6b4
    public final void ETXmI(Object obj, long j, double d) {
        switch (this.whjgU) {
            case 0:
                wZgCypW(j, Double.doubleToLongBits(d), obj);
                break;
            default:
                wZgCypW(j, Double.doubleToLongBits(d), obj);
                break;
        }
    }

    @Override // defpackage.hO6b4
    public final void QVd7WzeM(Object obj, long j, byte Ads_b) {
        switch (this.whjgU) {
            case 0:
                if (!HXfQI.HFMOOd6dn) {
                    HXfQI.ETXmI(obj, j, Ads_b);
                    break;
                } else {
                    HXfQI.QVd7WzeM(obj, j, Ads_b);
                    break;
                }
            default:
                if (!HXfQI.HFMOOd6dn) {
                    HXfQI.ETXmI(obj, j, Ads_b);
                    break;
                } else {
                    HXfQI.QVd7WzeM(obj, j, Ads_b);
                    break;
                }
        }
    }

    @Override // defpackage.hO6b4
    public final boolean ezDzCv6(long j, Object obj) {
        switch (this.whjgU) {
            case 0:
                if (!HXfQI.HFMOOd6dn) {
                    break;
                } else {
                    break;
                }
            default:
                if (!HXfQI.HFMOOd6dn) {
                    break;
                } else {
                    break;
                }
        }
        return HXfQI.ezDzCv6(j, obj);
    }

    @Override // defpackage.hO6b4
    public final float l844Z(long j, Object obj) {
        switch (this.whjgU) {
        }
        return Float.intBitsToFloat(UgSSdblux(j, obj));
    }

    @Override // defpackage.hO6b4
    public final boolean qLct9R1Ik() {
        switch (this.whjgU) {
        }
        return false;
    }

    @Override // defpackage.hO6b4
    public final double ul9uLJUM(long j, Object obj) {
        switch (this.whjgU) {
        }
        return Double.longBitsToDouble(HFMOOd6dn(j, obj));
    }

    @Override // defpackage.hO6b4
    public final void yzolvGg(Object obj, long j, float f) {
        switch (this.whjgU) {
            case 0:
                LyrUgTu(j, obj, Float.floatToIntBits(f));
                break;
            default:
                LyrUgTu(j, obj, Float.floatToIntBits(f));
                break;
        }
    }
}
