package defpackage;

/* loaded from: classes2.dex */
public final class b72 {
    public static final b72 ul9uLJUM = new b72(new b9[0]);
    public int ezDzCv6;
    public final int f6rOkeW;
    public final l51 whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
    }

    public b72(b9... b9VarArr) {
        this.whjgU = h41.v1apS(b9VarArr);
        this.f6rOkeW = b9VarArr.length;
        int i = 0;
        while (i < this.whjgU.ETXmI) {
            int i2 = i + 1;
            int i3 = i2;
            while (true) {
                l51 l51Var = this.whjgU;
                if (i3 < l51Var.ETXmI) {
                    if (((b9) l51Var.get(i)).equals(this.whjgU.get(i3))) {
                        EffectDef_ZbzY8.VIhQS3("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                    }
                    i3++;
                }
            }
            i = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b72.class != obj.getClass()) {
            return false;
        }
        b72 b72Var = (b72) obj;
        return this.f6rOkeW == b72Var.f6rOkeW && this.whjgU.equals(b72Var.whjgU);
    }

    public final b9 f6rOkeW(int i) {
        return (b9) this.whjgU.get(i);
    }

    public final int hashCode() {
        int i = this.ezDzCv6;
        if (i != 0) {
            return i;
        }
        int hashCode = this.whjgU.hashCode();
        this.ezDzCv6 = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.whjgU.toString();
    }
}
