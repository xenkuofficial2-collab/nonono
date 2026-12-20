package defpackage;

/* loaded from: classes.dex */
public final class axyRfDbMm implements btlXW {
    public final Object ezDzCv6;
    public int f6rOkeW;
    public final boolean whjgU;

    public axyRfDbMm(int i, boolean Ads_z, float[] fArr) {
        this.f6rOkeW = i;
        this.ezDzCv6 = fArr;
        this.whjgU = Ads_z;
    }

    public long ezDzCv6(int i) {
        long j = 0;
        if (this.f6rOkeW + i > ((byte[]) this.ezDzCv6).length) {
            Analytics_hLre3N.wZgCypW("Truncated PLY");
            return 0L;
        }
        int i2 = 0;
        while (true) {
            int i3 = this.f6rOkeW;
            if (i2 >= i) {
                this.f6rOkeW = i3 + i;
                return j;
            }
            j |= (r1[i3 + (this.whjgU ? i2 : (i - 1) - i2)] & 255) << (i2 * 8);
            i2++;
        }
    }

    @Override // defpackage.btlXW
    public double whjgU(S4qHje s4qHje) {
        s4qHje.getClass();
        switch (s4qHje) {
            case CHAR:
                return (byte) ezDzCv6(1);
            case UCHAR:
                return ezDzCv6(1);
            case SHORT:
                return (short) ezDzCv6(2);
            case USHORT:
                return ezDzCv6(2);
            case INT:
                return (int) ezDzCv6(4);
            case UINT:
                return ezDzCv6(4);
            case FLOAT:
                return Float.intBitsToFloat((int) ezDzCv6(4));
            case DOUBLE:
                return Double.longBitsToDouble(ezDzCv6(8));
            default:
                Analytics_hLre3N.ADIKda();
                return 0.0d;
        }
    }

    public axyRfDbMm(byte[] bArr, int i, boolean Ads_z) {
        this.ezDzCv6 = bArr;
        this.whjgU = Ads_z;
        this.f6rOkeW = i;
    }
}
