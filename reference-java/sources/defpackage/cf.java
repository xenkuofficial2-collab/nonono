package defpackage;

/* loaded from: classes2.dex */
public final class cf {
    public static final cf whjgU;
    public final h41 f6rOkeW;

    static {
        d41 d41Var = h41.AAWjF6fH;
        whjgU = new cf(l51.yzolvGg);
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
    }

    public cf(l51 l51Var) {
        this.f6rOkeW = h41.O6GpiiET(l51Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cf.class != obj.getClass()) {
            return false;
        }
        return this.f6rOkeW.equals(((cf) obj).f6rOkeW);
    }

    public final boolean f6rOkeW(int i) {
        int i2 = 0;
        while (true) {
            h41 h41Var = this.f6rOkeW;
            if (i2 >= h41Var.size()) {
                return false;
            }
            je jeVar = (je) h41Var.get(i2);
            boolean[] zArr = jeVar.l844Z;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (jeVar.whjgU.ezDzCv6 == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }
}
