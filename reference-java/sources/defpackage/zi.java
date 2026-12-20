package defpackage;

/* loaded from: classes2.dex */
public final class zi {
    public static final zi ul9uLJUM = new zi(1.0f, 0, 0);
    public final float ezDzCv6;
    public final int f6rOkeW;
    public final int whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
    }

    public zi(float f, int i, int i2) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zi) {
            zi ziVar = (zi) obj;
            if (this.f6rOkeW == ziVar.f6rOkeW && this.whjgU == ziVar.whjgU && this.ezDzCv6 == ziVar.ezDzCv6) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.ezDzCv6) + ((((this.f6rOkeW + 217) * 31) + this.whjgU) * 31);
    }
}
