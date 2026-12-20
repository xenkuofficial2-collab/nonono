package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class b2 {
    public static final b2 whjgU = new b2(new byte[0]);
    public final byte[] f6rOkeW;

    public b2(byte[] bArr) {
        this.f6rOkeW = bArr;
    }

    public static int UgSSdblux(byte Ads_b) {
        int[] iArr = {2107654819, 15074090, 1957914693, -2142502098, -1902504939, -100121615, 100669, 1835342733, 837626799};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        return Ads_b & ((iArr[7] % 837626799) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
    }

    public static b2 l844Z(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        if (length == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr3, 0, length);
            bArr2 = bArr3;
        }
        return new b2(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b2) {
            return Arrays.equals(this.f6rOkeW, ((b2) obj).f6rOkeW);
        }
        return false;
    }

    public final String ezDzCv6() {
        Charset forName = Charset.forName(a2.f6rOkeW("Hn2H4l0="));
        byte[] bArr = this.f6rOkeW;
        return new String(bArr, 0, bArr.length, forName);
    }

    public final byte[] f6rOkeW() {
        byte[] bArr = this.f6rOkeW;
        int length = bArr.length;
        if (length == 0) {
            return new byte[0];
        }
        if (length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final int hashCode() {
        return Integer.hashCode(Arrays.hashCode(this.f6rOkeW));
    }

    public final String toString() {
        int[] iArr = {936621968, 262671172, 1099388327, 506341952, 1363551406, -1491858486, 110389885, 989492335, 981766422};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        String arrays = Arrays.toString(this.f6rOkeW);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + ((Ads_i8 % 981766422) ^ QVd7WzeM));
        sb.append(a2.f6rOkeW("CVC1qiQNJHikW0iU1TIPZA=="));
        sb.append(arrays);
        sb.append(a2.f6rOkeW("Ng=="));
        return sb.toString();
    }

    public final b2 ul9uLJUM(b2 b2Var) {
        byte[] bArr = b2Var.f6rOkeW;
        int length = bArr.length;
        byte[] bArr2 = this.f6rOkeW;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2 + length];
        System.arraycopy(bArr2, 0, bArr3, 0, length2);
        System.arraycopy(bArr, 0, bArr3, length2, length);
        return l844Z(bArr3);
    }

    public final byte whjgU(int i) {
        byte[] bArr = this.f6rOkeW;
        int length = bArr.length;
        if (((length - (i + 1)) | i) >= 0) {
            return bArr[i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(np0.ezDzCv6(i, 11));
            sb.append(a2.f6rOkeW("Akelqh1fajntGgo="));
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(length, np0.ezDzCv6(i, 18)));
        String f6rOkeW = a2.f6rOkeW("Akelqh1faDmxRUSK1T9GeQ==");
        String f6rOkeW2 = a2.f6rOkeW("Zwk=");
        sb2.append(f6rOkeW);
        sb2.append(i);
        sb2.append(f6rOkeW2);
        sb2.append(length);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }
}
