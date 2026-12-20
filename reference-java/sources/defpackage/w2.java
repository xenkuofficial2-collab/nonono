package defpackage;

import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.Serializable;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class w2 {
    public int HFMOOd6dn = 1;
    public q2 UgSSdblux;
    public double ezDzCv6;
    public Object f6rOkeW;
    public ArrayList l844Z;
    public b2 ul9uLJUM;
    public long whjgU;

    public static w2 AAWjF6fH(w2 w2Var) {
        int[] iArr = {1154349542, 1365661854, 772762753, -35647458, -1399059520, 905919471, 65677639, 1759726503, 552812661};
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int Ads_i8 = iArr[6];
        int UI_i9 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, Ads_i8);
        int i10 = UI_i9 % 552812661;
        try {
            int i11 = w2Var.HFMOOd6dn;
            int i12 = (i10 ^ QVd7WzeM) + i11;
            if (i11 == 0) {
                throw null;
            }
            switch (i12) {
                case 0:
                    return new w2();
                case 1:
                    return f6rOkeW(w2Var.ETXmI());
                case 2:
                    return whjgU(w2Var.yzolvGg());
                case 3:
                    return ul9uLJUM(w2Var.LyrUgTu());
                case 4:
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = (ArrayList) w2Var.wZgCypW();
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        arrayList.add(AAWjF6fH((w2) obj));
                    }
                    return l844Z(arrayList);
                case 5:
                    return UgSSdblux(w2Var.K9OlLG());
                case 6:
                    return ezDzCv6(w2Var.VqSO4Lt());
                default:
                    throw new AssertionError(a2.f6rOkeW("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
            }
        } catch (u2 e) {
            throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
        }
    }

    public static w2 HFMOOd6dn(Object obj) {
        if (obj instanceof Long) {
            return whjgU(((Long) obj).longValue());
        }
        if (obj instanceof Boolean) {
            return whjgU(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Integer) {
            return whjgU(((Integer) obj).intValue());
        }
        if (obj instanceof Double) {
            return ezDzCv6(((Double) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return ezDzCv6(((Float) obj).floatValue());
        }
        if (obj instanceof Short) {
            return whjgU(((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return whjgU(((Byte) obj).byteValue());
        }
        if (obj instanceof b2) {
            return ul9uLJUM((b2) obj);
        }
        if (obj instanceof String) {
            return ul9uLJUM(b2.l844Z(((String) obj).getBytes(Charset.forName(a2.f6rOkeW("Hn2H4l0=")))));
        }
        if (!(obj instanceof ArrayList)) {
            return f6rOkeW(obj);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) obj;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(HFMOOd6dn(arrayList2.get(i)));
        }
        return l844Z(arrayList);
    }

    public static w2 UgSSdblux(q2 q2Var) {
        w2 w2Var = new w2();
        int[] iArr = {1315209188, 67133601, 1612794668, 612376713, 2023183116, -774012042, 5007439, 661761152, 474613996};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 474613996) ^ QVd7WzeM;
        w2Var.UgSSdblux = q2Var;
        return w2Var;
    }

    public static w2 ezDzCv6(double d) {
        w2 w2Var = new w2();
        int[] iArr = {76065818, 1629326670, 912768099, 1092092300, 784816880, -1349977414, 434065736, 1884661237, 1605908235};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 1605908235) ^ QVd7WzeM;
        w2Var.ezDzCv6 = d;
        return w2Var;
    }

    public static w2 f6rOkeW(Object obj) {
        w2 w2Var = new w2();
        int[] iArr = {572660336, 1963204074, 810270723, 1168973800, 12304897, -1027511958, 1433925857, 2084420925, 1937477084};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 1937477084) ^ QVd7WzeM;
        w2Var.f6rOkeW = obj;
        return w2Var;
    }

    public static w2 l844Z(ArrayList arrayList) {
        w2 w2Var = new w2();
        int[] iArr = {231602422, 370241669, 619070592, 319896591, 694865338, 1425770340, 39950860, 555996658, 324763920};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 324763920) ^ QVd7WzeM;
        w2Var.l844Z = arrayList;
        return w2Var;
    }

    public static w2 ul9uLJUM(b2 b2Var) {
        w2 w2Var = new w2();
        int[] iArr = {1143408282, 544368152, 1884037077, 79323401, 1472762119, -801477845, 201305624, 1470503465, 1402586708};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 1402586708) ^ QVd7WzeM;
        w2Var.ul9uLJUM = b2Var;
        return w2Var;
    }

    public static w2 whjgU(long j) {
        w2 w2Var = new w2();
        int[] iArr = {269455306, 1628467785, 508432336, 1769894153, 149815616, -1737813993, 468055906, 524872353, 327254586};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        w2Var.qLct9R1Ik();
        w2Var.HFMOOd6dn = (Ads_i8 % 327254586) ^ QVd7WzeM;
        w2Var.whjgU = j;
        return w2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01f4, code lost:
    
        if (r18.equals(java.lang.Object.class) != false) goto L150;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ADIKda(Class cls) {
        int i = this.HFMOOd6dn;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        Class cls2 = Double.TYPE;
        Class cls3 = Short.TYPE;
        Class cls4 = Byte.TYPE;
        Class cls5 = Long.TYPE;
        Class cls6 = Integer.TYPE;
        Class cls7 = Float.TYPE;
        switch (i2) {
            case 0:
                break;
            case 1:
                return ETXmI();
            case 2:
                long yzolvGg = yzolvGg();
                if (!cls.equals(Byte.class) && !cls.equals(cls4)) {
                    if (cls.equals(Short.class) || cls.equals(cls3)) {
                        return Short.valueOf((short) ((((int) yzolvGg) << 16) >> 16));
                    }
                    if (cls.equals(Integer.class) || cls.equals(cls6)) {
                        return Integer.valueOf(Math.toIntExact(yzolvGg));
                    }
                    if (!cls.equals(Long.class) && !cls.equals(cls5)) {
                        if (cls.equals(Float.class) || cls.equals(cls7)) {
                            return Float.valueOf(yzolvGg);
                        }
                        if (cls.equals(Double.class) || cls.equals(cls2)) {
                            return Double.valueOf(yzolvGg);
                        }
                        if (!cls.equals(Boolean.class) && !cls.equals(Boolean.TYPE)) {
                            if (!cls.equals(Character.class) && !cls.equals(Character.TYPE)) {
                                break;
                            }
                        } else {
                            return Boolean.valueOf(yzolvGg != 0);
                        }
                    }
                    return Long.valueOf(yzolvGg);
                }
                return Byte.valueOf((byte) ((((int) yzolvGg) << 24) >> 24));
            case 3:
                b2 LyrUgTu = LyrUgTu();
                if (cls.equals(b2.class)) {
                    return LyrUgTu;
                }
                if (cls.equals(Object.class) || cls.equals(String.class)) {
                    return LyrUgTu.ezDzCv6();
                }
                if (cls.equals(byte[].class)) {
                    return LyrUgTu.f6rOkeW();
                }
                break;
            case 4:
                if (cls.equals(ArrayList.class) || cls.equals(Object.class) || cls.equals(AbstractList.class) || cls.equals(AbstractCollection.class) || cls.equals(Serializable.class) || cls.equals(Cloneable.class) || cls.equals(Iterable.class) || cls.equals(Collection.class) || cls.equals(List.class) || cls.equals(RandomAccess.class)) {
                    return pCMOplmOO();
                }
                if (cls.isArray()) {
                    List wZgCypW = wZgCypW();
                    Class<?> componentType = cls.getComponentType();
                    ArrayList arrayList = (ArrayList) wZgCypW;
                    Object newInstance = Array.newInstance(componentType, arrayList.size());
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        Array.set(newInstance, i3, ((w2) arrayList.get(i3)).ADIKda(componentType));
                    }
                    return newInstance;
                }
                break;
            case 5:
                return K9OlLG();
            case 6:
                double VqSO4Lt = VqSO4Lt();
                if (cls.equals(Float.class) || cls.equals(cls7)) {
                    return Float.valueOf((float) VqSO4Lt);
                }
                if (cls.equals(Integer.class) || cls.equals(cls6)) {
                    return Integer.valueOf((int) VqSO4Lt);
                }
                if (cls.equals(Long.class) || cls.equals(cls5)) {
                    return Long.valueOf((long) VqSO4Lt);
                }
                if (cls.equals(Byte.class) || cls.equals(cls4)) {
                    return Byte.valueOf((byte) ((((int) VqSO4Lt) << 24) >> 24));
                }
                if (cls.equals(Short.class) || cls.equals(cls3)) {
                    return Short.valueOf((short) ((((int) VqSO4Lt) << 16) >> 16));
                }
                if (cls.equals(Double.class) || cls.equals(cls2) || cls.equals(Object.class)) {
                    return Double.valueOf(VqSO4Lt);
                }
                break;
            default:
                throw new AssertionError(a2.f6rOkeW("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
        }
        throw new u2();
    }

    public final Object ETXmI() {
        int[] iArr = {427355115, 404248040, 1318670750, 874677346, 1819730563, -970011213, 126401947, 1858504292, 235745791};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 235745791) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.f6rOkeW;
    }

    public final q2 K9OlLG() {
        int[] iArr = {672139932, 1821026951, 1629321417, 214090246, 828986457, -1439766056, 580508860, 1579068977, 395191309};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 395191309) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.UgSSdblux;
    }

    public final b2 LyrUgTu() {
        int[] iArr = {2059344234, 1917530355, 739411611, 1399403104, 95815174, 2094390031, 51245830, 1312994984, 1140384172};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 1140384172) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.ul9uLJUM;
    }

    public final void QVd7WzeM(ByteArrayOutputStream byteArrayOutputStream) {
        long[] jArr = {1269833163, 1628598594, 308676977, 1629286434, 15633520, 3337700125L, 1402923307, 613197917, 297598514};
        int i = 0;
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = (((((~j) & j2) | j3) + ((j & j4) | j5)) - j6) + j7;
        long j10 = j8 % 297598514;
        int i2 = this.HFMOOd6dn;
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        int i4 = 19;
        switch (i3) {
            case 0:
            case 1:
            case 5:
                throw new u2();
            case 2:
                Graphics_gYOzq72AO.wDcZsq(yzolvGg(), new gUgBW1mY(i4, byteArrayOutputStream), true);
                return;
            case 3:
                byte[] bArr = LyrUgTu().f6rOkeW;
                Graphics_gYOzq72AO.wDcZsq(bArr.length * (j9 ^ j10), new gUgBW1mY(i4, byteArrayOutputStream), true);
                byteArrayOutputStream.write(bArr);
                return;
            case 4:
                ArrayList arrayList = (ArrayList) wZgCypW();
                Graphics_gYOzq72AO.wDcZsq(arrayList.size(), new gUgBW1mY(i4, byteArrayOutputStream), true);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w2) obj).QVd7WzeM(byteArrayOutputStream);
                }
                return;
            case 6:
                long doubleToRawLongBits = Double.doubleToRawLongBits(VqSO4Lt());
                ByteBuffer allocate = ByteBuffer.allocate(8);
                allocate.order(ByteOrder.LITTLE_ENDIAN);
                allocate.putLong(doubleToRawLongBits);
                byte[] array = allocate.array();
                int length = array.length;
                while (i < length) {
                    byteArrayOutputStream.write(array[i]);
                    i++;
                }
                int length2 = allocate.array().length;
                return;
            default:
                return;
        }
    }

    public final double VqSO4Lt() {
        int[] iArr = {1714636915, 1758565445, 174653454, 1653642817, 38095532, -1976041400, 596516649, 1804289383, 846930886};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 846930886) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.ezDzCv6;
    }

    public final Object pCMOplmOO() {
        int[] iArr = {172154289, 1050326876, 843682288, -858640882, -228026365, 881347074, 13857144, 514820752, 473891334};
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int Ads_i8 = iArr[6];
        int UI_i9 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, Ads_i8);
        int i10 = this.HFMOOd6dn;
        int i11 = ((UI_i9 % 473891334) ^ QVd7WzeM) + i10;
        if (i10 == 0) {
            throw null;
        }
        switch (i11) {
            case 0:
            case 5:
                throw new u2();
            case 1:
                return ETXmI();
            case 2:
                return Long.valueOf(yzolvGg());
            case 3:
                return LyrUgTu().f6rOkeW();
            case 4:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) wZgCypW();
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    arrayList.add(((w2) obj).pCMOplmOO());
                }
                return arrayList;
            case 6:
                return Double.valueOf(VqSO4Lt());
            default:
                throw new AssertionError(a2.f6rOkeW("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
        }
    }

    public final void qLct9R1Ik() {
        this.HFMOOd6dn = 1;
        this.whjgU = 0L;
        this.f6rOkeW = null;
        this.ul9uLJUM = null;
        this.l844Z = null;
        this.UgSSdblux = null;
    }

    public final void rj2oTU(int i) {
        if (i != this.HFMOOd6dn) {
            throw new u2();
        }
    }

    public final List wZgCypW() {
        int[] iArr = {1435218189, 1093276829, 949583962, 1092752517, 575966040, -2054938211, 262178224, 1891252715, 1250801052};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 1250801052) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.l844Z;
    }

    public final long yzolvGg() {
        int[] iArr = {1646478179, 763209928, 1529626135, 609321208, 1403807536, -1382063087, 25624641, 1388803074, 733327814};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        rj2oTU((iArr[7] % 733327814) ^ cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7));
        return this.whjgU;
    }
}
