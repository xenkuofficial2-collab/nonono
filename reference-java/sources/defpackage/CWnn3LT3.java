package defpackage;

/* loaded from: classes2.dex */
public final class CWnn3LT3 {
    public final int ezDzCv6;
    public final oOwmwT f6rOkeW;
    public final int whjgU;

    public CWnn3LT3(oOwmwT oowmwt, int i, int i2) {
        EffectDef_IbZHUkiv.rDKpR1(oowmwt, "Null dependency anInterface.");
        this.f6rOkeW = oowmwt;
        this.whjgU = i;
        this.ezDzCv6 = i2;
    }

    public static CWnn3LT3 f6rOkeW(oOwmwT oowmwt) {
        return new CWnn3LT3(oowmwt, 1, 0);
    }

    public static CWnn3LT3 whjgU(Class cls) {
        return new CWnn3LT3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CWnn3LT3)) {
            return false;
        }
        CWnn3LT3 cWnn3LT3 = (CWnn3LT3) obj;
        return this.f6rOkeW.equals(cWnn3LT3.f6rOkeW) && this.whjgU == cWnn3LT3.whjgU && this.ezDzCv6 == cWnn3LT3.ezDzCv6;
    }

    public final int hashCode() {
        return this.ezDzCv6 ^ ((((this.f6rOkeW.hashCode() ^ 1000003) * 1000003) ^ this.whjgU) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f6rOkeW);
        sb.append(", type=");
        int i = this.whjgU;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i2 = this.ezDzCv6;
        if (i2 == 0) {
            str = "direct";
        } else if (i2 == 1) {
            str = "provider";
        } else {
            if (i2 != 2) {
                throw new AssertionError(lwH0w.pCMOplmOO(i2, "Unsupported injection: "));
            }
            str = "deferred";
        }
        return H6OWkXZ5h.rGxYDgGQl(str, "}", sb);
    }

    public CWnn3LT3(int i, int i2, Class cls) {
        this(oOwmwT.f6rOkeW(cls), i, i2);
    }
}
