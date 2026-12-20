package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class ak1 {
    public static final ak1 pCMOplmOO;
    public int HFMOOd6dn;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final byte[] ul9uLJUM;
    public final int whjgU;

    static {
        int i = -1;
        pCMOplmOO = new ak1(1, 2, 3, null, i, i);
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ ak1(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = bArr;
        this.l844Z = i4;
        this.UgSSdblux = i5;
    }

    public static String HFMOOd6dn(int i) {
        return i != -1 ? i != 1 ? i != 2 ? H6OWkXZ5h.wZgCypW("Undefined color range ", i, new StringBuilder(String.valueOf(i).length() + 22)) : "Limited range" : "Full range" : "Unset color range";
    }

    public static String UgSSdblux(int i) {
        return i != -1 ? i != 10 ? i != 1 ? i != 2 ? i != 3 ? i != 6 ? i != 7 ? H6OWkXZ5h.wZgCypW("Undefined color transfer ", i, new StringBuilder(String.valueOf(i).length() + 25)) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static int ezDzCv6(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public static boolean f6rOkeW(ak1 ak1Var) {
        if (ak1Var == null) {
            return true;
        }
        int i = ak1Var.f6rOkeW;
        if (i != -1 && i != 1 && i != 2) {
            return false;
        }
        int i2 = ak1Var.whjgU;
        if (i2 != -1 && i2 != 2) {
            return false;
        }
        int i3 = ak1Var.ezDzCv6;
        if ((i3 != -1 && i3 != 3) || ak1Var.ul9uLJUM != null) {
            return false;
        }
        int i4 = ak1Var.UgSSdblux;
        if (i4 != -1 && i4 != 8) {
            return false;
        }
        int i5 = ak1Var.l844Z;
        return i5 == -1 || i5 == 8;
    }

    public static String l844Z(int i) {
        return i != -1 ? i != 6 ? i != 1 ? i != 2 ? H6OWkXZ5h.wZgCypW("Undefined color space ", i, new StringBuilder(String.valueOf(i).length() + 22)) : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static int whjgU(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ak1.class == obj.getClass()) {
            ak1 ak1Var = (ak1) obj;
            if (this.f6rOkeW == ak1Var.f6rOkeW && this.whjgU == ak1Var.whjgU && this.ezDzCv6 == ak1Var.ezDzCv6 && Arrays.equals(this.ul9uLJUM, ak1Var.ul9uLJUM) && this.l844Z == ak1Var.l844Z && this.UgSSdblux == ak1Var.UgSSdblux) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.HFMOOd6dn;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((Arrays.hashCode(this.ul9uLJUM) + ((((((this.f6rOkeW + 527) * 31) + this.whjgU) * 31) + this.ezDzCv6) * 31)) * 31) + this.l844Z) * 31) + this.UgSSdblux;
        this.HFMOOd6dn = hashCode;
        return hashCode;
    }

    public final String toString() {
        String l844Z = l844Z(this.f6rOkeW);
        String HFMOOd6dn = HFMOOd6dn(this.whjgU);
        String UgSSdblux = UgSSdblux(this.ezDzCv6);
        int i = this.l844Z;
        String QVd7WzeM = i != -1 ? lwH0w.QVd7WzeM("bit Luma", i, new StringBuilder(String.valueOf(i).length() + 8)) : "NA";
        int i2 = this.UgSSdblux;
        String QVd7WzeM2 = i2 != -1 ? lwH0w.QVd7WzeM("bit Chroma", i2, new StringBuilder(String.valueOf(i2).length() + 10)) : "NA";
        boolean Ads_z = this.ul9uLJUM != null;
        StringBuilder sb = new StringBuilder(cJndfciT.efpUr(cJndfciT.efpUr(cJndfciT.efpUr(cJndfciT.efpUr(l844Z.length() + 12, 2, HFMOOd6dn) + UgSSdblux.length() + 2, 2, String.valueOf(Ads_z)), 2, QVd7WzeM), 1, QVd7WzeM2));
        sb.append("ColorInfo(");
        sb.append(l844Z);
        sb.append(", ");
        sb.append(HFMOOd6dn);
        sb.append(", ");
        sb.append(UgSSdblux);
        sb.append(", ");
        sb.append(Ads_z);
        x81uH1X.O6GpiiET(sb, ", ", QVd7WzeM, ", ", QVd7WzeM2);
        sb.append(")");
        return sb.toString();
    }

    public final boolean ul9uLJUM() {
        return (this.f6rOkeW == -1 || this.whjgU == -1 || this.ezDzCv6 == -1) ? false : true;
    }
}
