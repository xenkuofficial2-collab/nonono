package defpackage;

import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.UintMap;

/* loaded from: classes2.dex */
public final class I6KXN4LPd {
    public UintMap AAWjF6fH;
    public UintMap ADIKda;
    public int HFMOOd6dn;
    public byte[] QVd7WzeM;
    public ObjToIntMap UgSSdblux;
    public ObjToIntMap ezDzCv6;
    public TqnzqG f6rOkeW;
    public ObjToIntMap l844Z;
    public int pCMOplmOO;
    public ObjToIntMap ul9uLJUM;
    public UintMap whjgU;

    public static int l844Z(int i, int i2, String str) {
        int i3 = 65535;
        if ((i2 - i) * 3 > 65535) {
            while (i != i2) {
                char charAt = str.charAt(i);
                i3 = (charAt == 0 || charAt > 127) ? charAt < 2047 ? i3 - 2 : i3 - 3 : i3 - 1;
                if (i3 < 0) {
                    return i;
                }
                i++;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final short ezDzCv6(String str) {
        boolean Ads_z;
        ObjToIntMap objToIntMap = this.ezDzCv6;
        int i = objToIntMap.get(str, -1);
        if (i == -1) {
            int length = str.length();
            if (length <= 65535) {
                ul9uLJUM((length * 3) + 3);
                int i2 = this.HFMOOd6dn;
                this.QVd7WzeM[i2] = 1;
                int i3 = i2 + 3;
                TqnzqG tqnzqG = this.f6rOkeW;
                char[] cArr = tqnzqG.wG8XtF;
                if (length > cArr.length) {
                    int length2 = cArr.length * 2;
                    if (length > length2) {
                        length2 = length;
                    }
                    tqnzqG.wG8XtF = new char[length2];
                }
                char[] cArr2 = tqnzqG.wG8XtF;
                str.getChars(0, length, cArr2, 0);
                for (int i4 = 0; i4 != length; i4++) {
                    char c = cArr2[i4];
                    if (c == 0 || c > 127) {
                        byte[] bArr = this.QVd7WzeM;
                        if (c > 2047) {
                            bArr[i3] = (byte) ((c >> '\f') | 224);
                            int i5 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((c >> 6) & 63) | Token.CATCH);
                            i3 += 3;
                            bArr[i5] = (byte) ((c & '?') | Token.CATCH);
                        } else {
                            int i6 = i3 + 1;
                            bArr[i3] = (byte) ((c >> 6) | 192);
                            i3 += 2;
                            bArr[i6] = (byte) ((c & '?') | Token.CATCH);
                        }
                    } else {
                        this.QVd7WzeM[i3] = (byte) c;
                        i3++;
                    }
                }
                int i7 = this.HFMOOd6dn;
                int Ads_i8 = i3 - (i7 + 3);
                if (Ads_i8 <= 65535) {
                    byte[] bArr2 = this.QVd7WzeM;
                    bArr2[i7 + 1] = (byte) (Ads_i8 >>> 8);
                    bArr2[i7 + 2] = (byte) Ads_i8;
                    this.HFMOOd6dn = i3;
                    i = this.pCMOplmOO;
                    this.pCMOplmOO = i + 1;
                    objToIntMap.put(str, i);
                    Ads_z = false;
                    if (Ads_z) {
                        Analytics_hLre3N.wZgCypW("Too big string");
                        return (short) 0;
                    }
                }
            }
            Ads_z = true;
            if (Ads_z) {
            }
        }
        this.ADIKda.put(i, str);
        this.AAWjF6fH.put(i, 1);
        return (short) i;
    }

    public final short f6rOkeW(String str) {
        String str2;
        ObjToIntMap objToIntMap = this.UgSSdblux;
        int i = objToIntMap.get(str, -1);
        if (i == -1) {
            if (str.indexOf(46) > 0) {
                String replace = str.replace('.', '/');
                int i2 = objToIntMap.get(replace, -1);
                if (i2 != -1) {
                    objToIntMap.put(str, i2);
                }
                str2 = replace;
                i = i2;
            } else {
                str2 = str;
            }
            if (i == -1) {
                short ezDzCv6 = ezDzCv6(str2);
                ul9uLJUM(3);
                byte[] bArr = this.QVd7WzeM;
                int i3 = this.HFMOOd6dn;
                int i4 = i3 + 1;
                this.HFMOOd6dn = i4;
                bArr[i3] = 7;
                this.HFMOOd6dn = TqnzqG.IexGxNR(bArr, ezDzCv6, i4);
                i = this.pCMOplmOO;
                this.pCMOplmOO = i + 1;
                objToIntMap.put(str2, i);
                if (!str.equals(str2)) {
                    objToIntMap.put(str, i);
                }
            }
        }
        this.ADIKda.put(i, str);
        this.AAWjF6fH.put(i, 7);
        return (short) i;
    }

    public final void ul9uLJUM(int i) {
        int i2 = this.HFMOOd6dn;
        int i3 = i2 + i;
        byte[] bArr = this.QVd7WzeM;
        if (i3 > bArr.length) {
            int length = bArr.length * 2;
            if (i2 + i > length) {
                length = i2 + i;
            }
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.QVd7WzeM = bArr2;
        }
    }

    public final short whjgU(String str, String str2) {
        short ezDzCv6 = ezDzCv6(str);
        short ezDzCv62 = ezDzCv6(str2);
        ul9uLJUM(5);
        byte[] bArr = this.QVd7WzeM;
        int i = this.HFMOOd6dn;
        int i2 = i + 1;
        this.HFMOOd6dn = i2;
        bArr[i] = 12;
        int IexGxNR = TqnzqG.IexGxNR(bArr, ezDzCv6, i2);
        this.HFMOOd6dn = IexGxNR;
        this.HFMOOd6dn = TqnzqG.IexGxNR(this.QVd7WzeM, ezDzCv62, IexGxNR);
        this.AAWjF6fH.put(this.pCMOplmOO, 12);
        int i3 = this.pCMOplmOO;
        this.pCMOplmOO = i3 + 1;
        return (short) i3;
    }
}
