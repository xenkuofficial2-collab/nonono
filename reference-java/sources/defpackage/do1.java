package defpackage;

/* loaded from: classes2.dex */
public final class do1 {
    public final Object[] ezDzCv6;
    public final hm1 f6rOkeW;
    public final int ul9uLJUM;
    public final String whjgU;

    public do1(hm1 hm1Var, String str, Object[] objArr) {
        this.f6rOkeW = hm1Var;
        this.whjgU = str;
        this.ezDzCv6 = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.ul9uLJUM = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 < 55296) {
                this.ul9uLJUM = i | (charAt2 << i3);
                return;
            } else {
                i |= (charAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    public final int f6rOkeW() {
        int i = this.ul9uLJUM;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
