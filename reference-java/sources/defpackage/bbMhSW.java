package defpackage;

/* loaded from: classes2.dex */
public final class bbMhSW {
    public static final bbMhSW AAWjF6fH;
    public static final bbMhSW ADIKda;
    public static final bbMhSW pCMOplmOO = new bbMhSW(320, 50, "320x50_mb");
    public int HFMOOd6dn;
    public boolean UgSSdblux;
    public final String ezDzCv6;
    public final int f6rOkeW;
    public int l844Z;
    public boolean ul9uLJUM;
    public final int whjgU;

    static {
        new bbMhSW(468, 60, "468x60_as");
        new bbMhSW(320, 100, "320x100_as");
        new bbMhSW(728, 90, "728x90_as");
        new bbMhSW(300, 250, "300x250_as");
        new bbMhSW(160, 600, "160x600_as");
        new bbMhSW(-1, -2, "smart_banner");
        ADIKda = new bbMhSW(-3, -4, "fluid");
        AAWjF6fH = new bbMhSW(0, 0, "invalid");
        new bbMhSW(50, 50, "50x50_mb");
    }

    public bbMhSW(int i, int i2, String str) {
        if (i < 0 && i != -1 && i != -3) {
            Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("Invalid width for AdSize: ", i, new StringBuilder(String.valueOf(i).length() + 26)));
            throw null;
        }
        if (i2 < 0 && i2 != -2 && i2 != -4) {
            Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("Invalid height for AdSize: ", i2, new StringBuilder(String.valueOf(i2).length() + 27)));
            throw null;
        }
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = str;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bbMhSW)) {
            return false;
        }
        bbMhSW bbmhsw = (bbMhSW) obj;
        return this.f6rOkeW == bbmhsw.f6rOkeW && this.whjgU == bbmhsw.whjgU && this.ezDzCv6.equals(bbmhsw.ezDzCv6);
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode();
    }

    public final String toString() {
        return this.ezDzCv6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bbMhSW(int i, int i2) {
        this(i, i2, x81uH1X.wZgCypW(new StringBuilder(String.valueOf(r1).length() + String.valueOf(r0).length() + 1 + 3), r0, "x", r1, "_as"));
        String valueOf;
        if (i == -1) {
            valueOf = "FULL";
        } else {
            valueOf = String.valueOf(i);
        }
        String valueOf2 = i2 == -2 ? "AUTO" : String.valueOf(i2);
    }
}
