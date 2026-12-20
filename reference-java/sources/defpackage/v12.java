package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class v12 implements h22 {
    public static final int[] HFMOOd6dn = new int[0];
    public static final Unsafe pCMOplmOO = x22.ADIKda();
    public final lz1 UgSSdblux;
    public final tz1 ezDzCv6;
    public final int[] f6rOkeW;
    public final int l844Z;
    public final int[] ul9uLJUM;
    public final Object[] whjgU;

    public v12(int[] iArr, Object[] objArr, tz1 tz1Var, int[] iArr2, int i, lz1 lz1Var, lz1 lz1Var2) {
        this.f6rOkeW = iArr;
        this.whjgU = objArr;
        this.ul9uLJUM = iArr2;
        this.l844Z = i;
        this.UgSSdblux = lz1Var;
        this.ezDzCv6 = tz1Var;
    }

    public static boolean ADIKda(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof q02) {
            return ((q02) obj).l844Z();
        }
        return true;
    }

    public static int ETXmI(long j, Object obj) {
        return ((Integer) x22.pCMOplmOO(j, obj)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static v12 QVd7WzeM(a22 a22Var, lz1 lz1Var, lz1 lz1Var2) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char charAt3;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int Ads_i8;
        char charAt6;
        int UI_i9;
        int i10;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        int i14;
        int i15;
        Object[] objArr;
        int i16;
        int i17;
        int i18;
        int objectFieldOffset;
        int i19;
        String str;
        char c;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        Field VqSO4Lt;
        char charAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field VqSO4Lt2;
        Object obj2;
        Field VqSO4Lt3;
        int i30;
        char charAt10;
        int i31;
        int i32;
        char charAt11;
        int i33;
        char charAt12;
        int i34;
        char charAt13;
        if (!(a22Var instanceof a22)) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        String str2 = a22Var.whjgU;
        int length = str2.length();
        char c2 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (str2.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int charAt14 = str2.charAt(i);
        if (charAt14 >= 55296) {
            int i37 = charAt14 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                charAt13 = str2.charAt(i36);
                if (charAt13 < 55296) {
                    break;
                }
                i37 |= (charAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            charAt14 = i37 | (charAt13 << i38);
            i36 = i34;
        }
        if (charAt14 == 0) {
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            i4 = 0;
            iArr = HFMOOd6dn;
            i3 = 0;
        } else {
            int i39 = i36 + 1;
            int charAt15 = str2.charAt(i36);
            if (charAt15 >= 55296) {
                int i40 = charAt15 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    charAt8 = str2.charAt(i39);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i40 |= (charAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                charAt15 = i40 | (charAt8 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int charAt16 = str2.charAt(i39);
            if (charAt16 >= 55296) {
                int i43 = charAt16 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    charAt7 = str2.charAt(i42);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i43 |= (charAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                charAt16 = i43 | (charAt7 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            if (str2.charAt(i42) >= 55296) {
                while (true) {
                    i10 = i45 + 1;
                    if (str2.charAt(i45) < 55296) {
                        break;
                    }
                    i45 = i10;
                }
                i45 = i10;
            }
            int i46 = i45 + 1;
            if (str2.charAt(i45) >= 55296) {
                while (true) {
                    UI_i9 = i46 + 1;
                    if (str2.charAt(i46) < 55296) {
                        break;
                    }
                    i46 = UI_i9;
                }
                i46 = UI_i9;
            }
            int i47 = i46 + 1;
            charAt = str2.charAt(i46);
            if (charAt >= 55296) {
                int i48 = charAt & 8191;
                int i49 = 13;
                while (true) {
                    Ads_i8 = i47 + 1;
                    charAt6 = str2.charAt(i47);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i48 |= (charAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = Ads_i8;
                }
                charAt = i48 | (charAt6 << i49);
                i47 = Ads_i8;
            }
            int i50 = i47 + 1;
            charAt2 = str2.charAt(i47);
            if (charAt2 >= 55296) {
                int DataModel_i51 = charAt2 & 8191;
                int UI_i52 = 13;
                while (true) {
                    i7 = i50 + 1;
                    charAt5 = str2.charAt(i50);
                    if (charAt5 < 55296) {
                        break;
                    }
                    DataModel_i51 |= (charAt5 & 8191) << UI_i52;
                    UI_i52 += 13;
                    i50 = i7;
                }
                charAt2 = DataModel_i51 | (charAt5 << UI_i52);
                i50 = i7;
            }
            int i53 = i50 + 1;
            int charAt17 = str2.charAt(i50);
            if (charAt17 >= 55296) {
                int i54 = charAt17 & 8191;
                int i55 = 13;
                while (true) {
                    i6 = i53 + 1;
                    charAt4 = str2.charAt(i53);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i54 |= (charAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i6;
                }
                charAt17 = i54 | (charAt4 << i55);
                i53 = i6;
            }
            int i56 = i53 + 1;
            int charAt18 = str2.charAt(i53);
            if (charAt18 >= 55296) {
                int i57 = charAt18 & 8191;
                int i58 = 13;
                while (true) {
                    i5 = i56 + 1;
                    charAt3 = str2.charAt(i56);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i57 |= (charAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i5;
                }
                charAt18 = i57 | (charAt3 << i58);
                i56 = i5;
            }
            int i59 = charAt18 + charAt2 + charAt17;
            i2 = charAt15 + charAt15 + charAt16;
            i3 = charAt15;
            i36 = i56;
            iArr = new int[i59];
            i4 = charAt18;
        }
        Unsafe unsafe = pCMOplmOO;
        Object[] objArr2 = a22Var.ezDzCv6;
        Class<?> cls = a22Var.f6rOkeW.getClass();
        int i60 = charAt2 + i4;
        int i61 = charAt + charAt;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr3 = new Object[i61];
        int i62 = i4;
        int i63 = 0;
        int i64 = 0;
        while (i36 < length) {
            int i65 = i36 + 1;
            int charAt19 = str2.charAt(i36);
            if (charAt19 >= c2) {
                int i66 = charAt19 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i33 = i67 + 1;
                    charAt12 = str2.charAt(i67);
                    if (charAt12 < c2) {
                        break;
                    }
                    i66 |= (charAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i33;
                }
                charAt19 = i66 | (charAt12 << i68);
                i13 = i33;
            } else {
                i13 = i65;
            }
            int i69 = i13 + 1;
            int charAt20 = str2.charAt(i13);
            if (charAt20 >= c2) {
                int i70 = charAt20 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i32 = i71 + 1;
                    charAt11 = str2.charAt(i71);
                    i14 = length;
                    if (charAt11 < 55296) {
                        break;
                    }
                    i70 |= (charAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i32;
                    length = i14;
                }
                charAt20 = i70 | (charAt11 << i72);
                i15 = i32;
            } else {
                i14 = length;
                i15 = i69;
            }
            if ((charAt20 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i73 = charAt20 & 255;
            int i74 = charAt19;
            int i75 = charAt20 & 2048;
            if (i73 >= 51) {
                int i76 = i15 + 1;
                int charAt21 = str2.charAt(i15);
                if (charAt21 >= 55296) {
                    int i77 = charAt21 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i30 = i78 + 1;
                        charAt10 = str2.charAt(i78);
                        i31 = i77;
                        if (charAt10 < 55296) {
                            break;
                        }
                        i77 = i31 | ((charAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i30;
                    }
                    charAt21 = i31 | (charAt10 << i79);
                    i27 = i30;
                } else {
                    i27 = i76;
                }
                int i80 = charAt21;
                int i81 = i73 - 51;
                int i82 = i27;
                if (i81 == 9 || i81 == 17) {
                    i28 = i2 + 1;
                    int i83 = i64 / 3;
                    objArr3[i83 + i83 + 1] = objArr2[i2];
                } else {
                    if (i81 == 12) {
                        if (a22Var.f6rOkeW() == 1 || i75 != 0) {
                            i28 = i2 + 1;
                            int i84 = i64 / 3;
                            objArr3[i84 + i84 + 1] = objArr2[i2];
                        } else {
                            i29 = 0;
                            int i85 = i80 + i80;
                            obj = objArr2[i85];
                            int i86 = i29;
                            if (obj instanceof Field) {
                                VqSO4Lt2 = (Field) obj;
                            } else {
                                VqSO4Lt2 = VqSO4Lt(cls, (String) obj);
                                objArr2[i85] = VqSO4Lt2;
                            }
                            int i87 = i3;
                            objArr = objArr3;
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(VqSO4Lt2);
                            int i88 = i85 + 1;
                            obj2 = objArr2[i88];
                            if (obj2 instanceof Field) {
                                VqSO4Lt3 = (Field) obj2;
                            } else {
                                VqSO4Lt3 = VqSO4Lt(cls, (String) obj2);
                                objArr2[i88] = VqSO4Lt3;
                            }
                            i16 = i87;
                            i18 = i86;
                            str = str2;
                            i17 = i2;
                            i22 = 0;
                            c = 55296;
                            i19 = (int) unsafe.objectFieldOffset(VqSO4Lt3);
                            i23 = objectFieldOffset2;
                            i20 = i82;
                        }
                    }
                    i29 = i75;
                    int i852 = i80 + i80;
                    obj = objArr2[i852];
                    int i862 = i29;
                    if (obj instanceof Field) {
                    }
                    int i872 = i3;
                    objArr = objArr3;
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(VqSO4Lt2);
                    int i882 = i852 + 1;
                    obj2 = objArr2[i882];
                    if (obj2 instanceof Field) {
                    }
                    i16 = i872;
                    i18 = i862;
                    str = str2;
                    i17 = i2;
                    i22 = 0;
                    c = 55296;
                    i19 = (int) unsafe.objectFieldOffset(VqSO4Lt3);
                    i23 = objectFieldOffset22;
                    i20 = i82;
                }
                i2 = i28;
                i29 = i75;
                int i8522 = i80 + i80;
                obj = objArr2[i8522];
                int i8622 = i29;
                if (obj instanceof Field) {
                }
                int i8722 = i3;
                objArr = objArr3;
                int objectFieldOffset222 = (int) unsafe.objectFieldOffset(VqSO4Lt2);
                int i8822 = i8522 + 1;
                obj2 = objArr2[i8822];
                if (obj2 instanceof Field) {
                }
                i16 = i8722;
                i18 = i8622;
                str = str2;
                i17 = i2;
                i22 = 0;
                c = 55296;
                i19 = (int) unsafe.objectFieldOffset(VqSO4Lt3);
                i23 = objectFieldOffset222;
                i20 = i82;
            } else {
                int i89 = i3;
                objArr = objArr3;
                int i90 = i2 + 1;
                Field VqSO4Lt4 = VqSO4Lt(cls, (String) objArr2[i2]);
                i16 = i89;
                if (i73 == 9 || i73 == 17) {
                    i17 = i90;
                    int i91 = i64 / 3;
                    objArr[i91 + i91 + 1] = VqSO4Lt4.getType();
                } else {
                    if (i73 == 27) {
                        i24 = i90;
                        i25 = 1;
                        i26 = i2 + 2;
                    } else if (i73 == 49) {
                        i26 = i2 + 2;
                        i24 = i90;
                        i25 = 1;
                    } else {
                        if (i73 == 12 || i73 == 30 || i73 == 44) {
                            i17 = i90;
                            if (a22Var.f6rOkeW() == 1 || i75 != 0) {
                                i26 = i2 + 2;
                                int i92 = i64 / 3;
                                objArr[i92 + i92 + 1] = objArr2[i17];
                                i17 = i26;
                            }
                        } else if (i73 == 50) {
                            int i93 = i2 + 2;
                            int i94 = i62 + 1;
                            iArr[i62] = i64;
                            int i95 = i64 / 3;
                            int i96 = i95 + i95;
                            objArr[i96] = objArr2[i90];
                            if (i75 != 0) {
                                objArr[i96 + 1] = objArr2[i93];
                                i18 = i75;
                                i62 = i94;
                                i17 = i2 + 3;
                                objectFieldOffset = (int) unsafe.objectFieldOffset(VqSO4Lt4);
                                i19 = 1048575;
                                if ((charAt20 & 4096) != 0 || i73 > 17) {
                                    str = str2;
                                    c = 55296;
                                    i20 = i15;
                                    DataModel_i21 = 0;
                                } else {
                                    int i97 = i15 + 1;
                                    int charAt22 = str2.charAt(i15);
                                    if (charAt22 >= 55296) {
                                        int i98 = charAt22 & 8191;
                                        int i99 = 13;
                                        while (true) {
                                            i20 = i97 + 1;
                                            charAt9 = str2.charAt(i97);
                                            if (charAt9 < 55296) {
                                                break;
                                            }
                                            i98 |= (charAt9 & 8191) << i99;
                                            i99 += 13;
                                            i97 = i20;
                                        }
                                        charAt22 = i98 | (charAt9 << i99);
                                    } else {
                                        i20 = i97;
                                    }
                                    int i100 = (charAt22 / 32) + i16 + i16;
                                    Object obj3 = objArr2[i100];
                                    if (obj3 instanceof Field) {
                                        VqSO4Lt = (Field) obj3;
                                    } else {
                                        VqSO4Lt = VqSO4Lt(cls, (String) obj3);
                                        objArr2[i100] = VqSO4Lt;
                                    }
                                    str = str2;
                                    DataModel_i21 = charAt22 % 32;
                                    i19 = (int) unsafe.objectFieldOffset(VqSO4Lt);
                                    c = 55296;
                                }
                                if (i73 >= 18 && i73 <= 49) {
                                    iArr[i60] = objectFieldOffset;
                                    i60++;
                                }
                                i22 = DataModel_i21;
                                i23 = objectFieldOffset;
                            } else {
                                i62 = i94;
                                i17 = i93;
                            }
                        } else {
                            i17 = i90;
                        }
                        i18 = 0;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(VqSO4Lt4);
                        i19 = 1048575;
                        if ((charAt20 & 4096) != 0) {
                        }
                        str = str2;
                        c = 55296;
                        i20 = i15;
                        DataModel_i21 = 0;
                        if (i73 >= 18) {
                            iArr[i60] = objectFieldOffset;
                            i60++;
                        }
                        i22 = DataModel_i21;
                        i23 = objectFieldOffset;
                    }
                    int i101 = i64 / 3;
                    objArr[i101 + i101 + i25] = objArr2[i24];
                    i17 = i26;
                }
                i18 = i75;
                objectFieldOffset = (int) unsafe.objectFieldOffset(VqSO4Lt4);
                i19 = 1048575;
                if ((charAt20 & 4096) != 0) {
                }
                str = str2;
                c = 55296;
                i20 = i15;
                DataModel_i21 = 0;
                if (i73 >= 18) {
                }
                i22 = DataModel_i21;
                i23 = objectFieldOffset;
            }
            int i102 = i64 + 1;
            iArr2[i64] = i74;
            int i103 = i64 + 2;
            int i104 = i22;
            iArr2[i102] = ((charAt20 & 512) != 0 ? 536870912 : 0) | ((charAt20 & 256) != 0 ? 268435456 : 0) | (i18 != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | i23;
            i64 += 3;
            iArr2[i103] = (i104 << 20) | i19;
            str2 = str;
            i36 = i20;
            length = i14;
            i3 = i16;
            i2 = i17;
            c2 = c;
            objArr3 = objArr;
        }
        return new v12(iArr2, objArr3, a22Var.f6rOkeW, iArr, i4, lz1Var, lz1Var2);
    }

    public static Field VqSO4Lt(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("Field ", str, " for ", name, " not found. Known fields are ");
            kYyJL6z.append(arrays);
            throw new RuntimeException(kYyJL6z.toString(), e);
        }
    }

    public static long wZgCypW(long j, Object obj) {
        return ((Long) x22.pCMOplmOO(j, obj)).longValue();
    }

    public static int yzolvGg(int i) {
        return (i >>> 20) & 255;
    }

    public final boolean AAWjF6fH(int i, int i2, Object obj) {
        return x22.l844Z((long) (this.f6rOkeW[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ea, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        UI_r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r1 = UI_r6 + r1;
     */
    @Override // defpackage.h22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(q02 q02Var) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i5 >= iArr.length) {
                q02Var.zzc.getClass();
                return (i6 * 53) + 506991;
            }
            int LyrUgTu = LyrUgTu(i5);
            int i7 = 1048575 & LyrUgTu;
            int yzolvGg = yzolvGg(LyrUgTu);
            int Ads_i8 = iArr[i5];
            long j = i7;
            int UI_i9 = 1237;
            int i10 = 37;
            switch (yzolvGg) {
                case 0:
                    i = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(x22.ezDzCv6.f6rOkeW(j, q02Var));
                    Charset charset = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(x22.ezDzCv6.ezDzCv6(j, q02Var));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = x22.UgSSdblux(j, q02Var);
                    Charset charset2 = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = x22.UgSSdblux(j, q02Var);
                    Charset charset3 = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = x22.UgSSdblux(j, q02Var);
                    Charset charset4 = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean K9OlLG = x22.ezDzCv6.K9OlLG(j, q02Var);
                    Charset charset5 = y02.f6rOkeW;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) x22.pCMOplmOO(j, q02Var)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object pCMOplmOO2 = x22.pCMOplmOO(j, q02Var);
                    if (pCMOplmOO2 != null) {
                        i10 = pCMOplmOO2.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = x22.UgSSdblux(j, q02Var);
                    Charset charset6 = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = x22.l844Z(j, q02Var);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = x22.UgSSdblux(j, q02Var);
                    Charset charset7 = y02.f6rOkeW;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object pCMOplmOO3 = x22.pCMOplmOO(j, q02Var);
                    if (pCMOplmOO3 != null) {
                        i10 = pCMOplmOO3.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case Token.NEW /* 30 */:
                case Token.DELPROP /* 31 */:
                case 32:
                case Token.GETPROP /* 33 */:
                case Token.GETPROPNOWARN /* 34 */:
                case Token.SETPROP /* 35 */:
                case Token.GETELEM /* 36 */:
                case Token.SETELEM /* 37 */:
                case Token.CALL /* 38 */:
                case Token.NAME /* 39 */:
                case Token.NUMBER /* 40 */:
                case Token.STRING /* 41 */:
                case Token.NULL /* 42 */:
                case Token.THIS /* 43 */:
                case Token.FALSE /* 44 */:
                case 45:
                case Token.SHEQ /* 46 */:
                case Token.SHNE /* 47 */:
                case Token.REGEXP /* 48 */:
                case Token.BINDNAME /* 49 */:
                    i2 = i6 * 53;
                    floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case Token.THROW /* 50 */:
                    i2 = i6 * 53;
                    floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case Token.RETHROW /* 51 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) x22.pCMOplmOO(j, q02Var)).doubleValue());
                        Charset charset8 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.IN /* 52 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) x22.pCMOplmOO(j, q02Var)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.INSTANCEOF /* 53 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = wZgCypW(j, q02Var);
                        Charset charset9 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.LOCAL_LOAD /* 54 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = wZgCypW(j, q02Var);
                        Charset charset10 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.GETVAR /* 55 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.SETVAR /* 56 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = wZgCypW(j, q02Var);
                        Charset charset11 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.CATCH_SCOPE /* 57 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) x22.pCMOplmOO(j, q02Var)).booleanValue();
                        Charset charset12 = y02.f6rOkeW;
                        break;
                    }
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) x22.pCMOplmOO(j, q02Var)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.ENUM_NEXT /* 62 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.ENUM_ID /* 63 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.THISFN /* 64 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.RETURN_RESULT /* 65 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = wZgCypW(j, q02Var);
                        Charset charset13 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.ARRAYLIT /* 66 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ETXmI(j, q02Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case Token.OBJECTLIT /* 67 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = wZgCypW(j, q02Var);
                        Charset charset14 = y02.f6rOkeW;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case Token.GET_REF /* 68 */:
                    if (!AAWjF6fH(Ads_i8, i5, q02Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = x22.pCMOplmOO(j, q02Var).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    public final h22 K9OlLG(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.whjgU;
        h22 h22Var = (h22) objArr[i3];
        if (h22Var != null) {
            return h22Var;
        }
        h22 f6rOkeW = y12.ezDzCv6.f6rOkeW((Class) objArr[i3 + 1]);
        objArr[i3] = f6rOkeW;
        return f6rOkeW;
    }

    public final boolean LjzdkTaiR(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? v1apS(i, obj) : (i3 & i4) != 0;
    }

    public final int LyrUgTu(int i) {
        return this.f6rOkeW[i + 1];
    }

    public final boolean O6GpiiET(q02 q02Var, q02 q02Var2, int i) {
        return v1apS(i, q02Var) == v1apS(i, q02Var2);
    }

    @Override // defpackage.h22
    public final q02 UgSSdblux() {
        return (q02) ((q02) this.ezDzCv6).UgSSdblux(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
    
        r9 = defpackage.np0.HFMOOd6dn(r12 << 3, 8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r9 = defpackage.np0.HFMOOd6dn(r12 << 3, 4, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0161, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0169, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b4, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bc, code lost:
    
        if (r0.AAWjF6fH(r12, r2, r1) != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x034b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x034f  */
    @Override // defpackage.h22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int ezDzCv6(tz1 tz1Var) {
        int i;
        int i2;
        int efpUr;
        int wG8XtF;
        int i3;
        int i4;
        int efpUr2;
        int pCMOplmOO2;
        int i5;
        int efpUr3;
        int i6;
        int i7;
        int pCMOplmOO3;
        int Ads_i8;
        int UI_i9;
        int efpUr4;
        int i10;
        int size;
        int LyrUgTu;
        int efpUr5;
        int efpUr6;
        int efpUr7;
        int size2;
        int efpUr8;
        int i11;
        int i12;
        int i13;
        Iterator it;
        int wG8XtF2;
        int pCMOplmOO4;
        int efpUr9;
        int efpUr10;
        int wG8XtF3;
        int pCMOplmOO5;
        int efpUr11;
        int efpUr12;
        int wG8XtF4;
        int efpUr13;
        int pCMOplmOO6;
        int ETXmI;
        int efpUr14;
        v12 v12Var = this;
        tz1 tz1Var2 = tz1Var;
        Unsafe unsafe = pCMOplmOO;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = v12Var.f6rOkeW;
            if (i16 >= iArr.length) {
                r22 r22Var = ((q02) tz1Var).zzc;
                int i19 = r22Var.ezDzCv6;
                if (i19 == -1) {
                    r22Var.ezDzCv6 = 0;
                    i = 0;
                } else {
                    i = i19;
                }
                return i + i18;
            }
            int LyrUgTu2 = v12Var.LyrUgTu(i16);
            int yzolvGg = yzolvGg(LyrUgTu2);
            int i20 = iArr[i16];
            int DataModel_i21 = iArr[i16 + 2];
            int i22 = DataModel_i21 & i14;
            int i23 = 1;
            if (yzolvGg <= 17) {
                if (i22 != i15) {
                    i17 = i22 == i14 ? 0 : unsafe.getInt(tz1Var2, i22);
                    i15 = i22;
                }
                i2 = 1 << (DataModel_i21 >>> 20);
            } else {
                i2 = 0;
            }
            int i24 = LyrUgTu2 & i14;
            if (yzolvGg >= n02.AAWjF6fH.ADIKda) {
                n02.QVd7WzeM.getClass();
            }
            long j = i24;
            int i25 = 4;
            int i26 = 8;
            switch (yzolvGg) {
                case 0:
                    if (!v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    i3 = i20 << 3;
                    i4 = 8;
                    i18 = np0.HFMOOd6dn(i3, i4, i18);
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 1:
                    if (!v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    i3 = i20 << 3;
                    i4 = 4;
                    i18 = np0.HFMOOd6dn(i3, i4, i18);
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 2:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        long j2 = unsafe.getLong(tz1Var2, j);
                        efpUr = yz1.efpUr(i20 << 3);
                        wG8XtF = yz1.wG8XtF(j2);
                        i6 = wG8XtF + efpUr;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 3:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        long j3 = unsafe.getLong(tz1Var2, j);
                        efpUr = yz1.efpUr(i20 << 3);
                        wG8XtF = yz1.wG8XtF(j3);
                        i6 = wG8XtF + efpUr;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 4:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        long j4 = unsafe.getInt(tz1Var2, j);
                        efpUr = yz1.efpUr(i20 << 3);
                        wG8XtF = yz1.wG8XtF(j4);
                        i6 = wG8XtF + efpUr;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 5:
                    if (!v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    i3 = i20 << 3;
                    i4 = 8;
                    i18 = np0.HFMOOd6dn(i3, i4, i18);
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 6:
                    if (!v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    i3 = i20 << 3;
                    i4 = 4;
                    i18 = np0.HFMOOd6dn(i3, i4, i18);
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 7:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i3 = i20 << 3;
                        i4 = 1;
                        i18 = np0.HFMOOd6dn(i3, i4, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 8:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        int i27 = i20 << 3;
                        Object object = unsafe.getObject(tz1Var2, j);
                        if (object instanceof xz1) {
                            efpUr2 = yz1.efpUr(i27);
                            pCMOplmOO2 = ((xz1) object).pCMOplmOO();
                            i18 = np0.pCMOplmOO(pCMOplmOO2, pCMOplmOO2, efpUr2, i18);
                            i16 += 3;
                            v12Var = this;
                            tz1Var2 = tz1Var;
                            i14 = 1048575;
                        } else {
                            efpUr = yz1.efpUr(i27);
                            wG8XtF = yz1.nccOKIk2y((String) object);
                            i6 = wG8XtF + efpUr;
                            i18 += i6;
                            i16 += 3;
                            v12Var = this;
                            tz1Var2 = tz1Var;
                            i14 = 1048575;
                        }
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 9:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        Object object2 = unsafe.getObject(tz1Var2, j);
                        h22 K9OlLG = v12Var.K9OlLG(i16);
                        lz1 lz1Var = i22.f6rOkeW;
                        int efpUr15 = yz1.efpUr(i20 << 3);
                        int whjgU = ((tz1) object2).whjgU(K9OlLG);
                        i18 = np0.pCMOplmOO(whjgU, whjgU, efpUr15, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 10:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        xz1 xz1Var = (xz1) unsafe.getObject(tz1Var2, j);
                        efpUr2 = yz1.efpUr(i20 << 3);
                        pCMOplmOO2 = xz1Var.pCMOplmOO();
                        i18 = np0.pCMOplmOO(pCMOplmOO2, pCMOplmOO2, efpUr2, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 11:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i5 = unsafe.getInt(tz1Var2, j);
                        efpUr3 = yz1.efpUr(i20 << 3);
                        i18 = np0.HFMOOd6dn(i5, efpUr3, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 12:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        long j5 = unsafe.getInt(tz1Var2, j);
                        efpUr = yz1.efpUr(i20 << 3);
                        wG8XtF = yz1.wG8XtF(j5);
                        i6 = wG8XtF + efpUr;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 13:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i3 = i20 << 3;
                        i4 = 4;
                        i18 = np0.HFMOOd6dn(i3, i4, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 14:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        i3 = i20 << 3;
                        i4 = 8;
                        i18 = np0.HFMOOd6dn(i3, i4, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 15:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        int i28 = unsafe.getInt(tz1Var2, j);
                        efpUr3 = yz1.efpUr(i20 << 3);
                        i5 = (i28 >> 31) ^ (i28 + i28);
                        i18 = np0.HFMOOd6dn(i5, efpUr3, i18);
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 16:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        long j6 = unsafe.getLong(tz1Var2, j);
                        efpUr = yz1.efpUr(i20 << 3);
                        wG8XtF = yz1.wG8XtF((j6 >> 63) ^ (j6 + j6));
                        i6 = wG8XtF + efpUr;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 17:
                    if (v12Var.LjzdkTaiR(tz1Var2, i16, i15, i17, i2)) {
                        tz1 tz1Var3 = (tz1) unsafe.getObject(tz1Var2, j);
                        h22 K9OlLG2 = v12Var.K9OlLG(i16);
                        lz1 lz1Var2 = i22.f6rOkeW;
                        int efpUr16 = yz1.efpUr(i20 << 3);
                        i6 = tz1Var3.whjgU(K9OlLG2) + efpUr16 + efpUr16;
                        i18 += i6;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                case 18:
                    i7 = i15;
                    pCMOplmOO3 = i22.pCMOplmOO((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 19:
                    i7 = i15;
                    pCMOplmOO3 = i22.HFMOOd6dn((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 20:
                    i7 = i15;
                    Ads_i8 = i17;
                    UI_i9 = 0;
                    List list = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var3 = i22.f6rOkeW;
                    if (list.size() != 0) {
                        efpUr4 = (yz1.efpUr(i20 << 3) * list.size()) + i22.AAWjF6fH(list);
                        i18 += efpUr4;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr4 = UI_i9;
                    i18 += efpUr4;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 21:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list2 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var4 = i22.f6rOkeW;
                    size = list2.size();
                    if (size != 0) {
                        LyrUgTu = i22.LyrUgTu(list2);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 22:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list3 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var5 = i22.f6rOkeW;
                    size = list3.size();
                    if (size != 0) {
                        LyrUgTu = i22.ADIKda(list3);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 23:
                    i7 = i15;
                    pCMOplmOO3 = i22.pCMOplmOO((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 24:
                    i7 = i15;
                    pCMOplmOO3 = i22.HFMOOd6dn((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 25:
                    i7 = i15;
                    Ads_i8 = i17;
                    UI_i9 = 0;
                    List list4 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var6 = i22.f6rOkeW;
                    int size3 = list4.size();
                    if (size3 != 0) {
                        efpUr4 = (yz1.efpUr(i20 << 3) + 1) * size3;
                        i18 += efpUr4;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr4 = UI_i9;
                    i18 += efpUr4;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 26:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list5 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var7 = i22.f6rOkeW;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        efpUr6 = yz1.efpUr(i20 << 3) * size4;
                        for (int i29 = 0; i29 < size4; i29++) {
                            Object obj = list5.get(i29);
                            if (obj instanceof xz1) {
                                int pCMOplmOO7 = ((xz1) obj).pCMOplmOO();
                                efpUr6 = np0.HFMOOd6dn(pCMOplmOO7, pCMOplmOO7, efpUr6);
                            } else {
                                efpUr6 = yz1.nccOKIk2y((String) obj) + efpUr6;
                            }
                        }
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 27:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list6 = (List) unsafe.getObject(tz1Var2, j);
                    h22 K9OlLG3 = v12Var.K9OlLG(i16);
                    lz1 lz1Var8 = i22.f6rOkeW;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        efpUr7 = 0;
                    } else {
                        efpUr7 = yz1.efpUr(i20 << 3) * size5;
                        for (int i30 = 0; i30 < size5; i30++) {
                            int whjgU2 = ((tz1) list6.get(i30)).whjgU(K9OlLG3);
                            efpUr7 = np0.HFMOOd6dn(whjgU2, whjgU2, efpUr7);
                        }
                    }
                    i18 += efpUr7;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 28:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list7 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var9 = i22.f6rOkeW;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        efpUr6 = yz1.efpUr(i20 << 3) * size6;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int pCMOplmOO8 = ((xz1) list7.get(i31)).pCMOplmOO();
                            efpUr6 = np0.HFMOOd6dn(pCMOplmOO8, pCMOplmOO8, efpUr6);
                        }
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 29:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list8 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var10 = i22.f6rOkeW;
                    size = list8.size();
                    if (size != 0) {
                        LyrUgTu = i22.yzolvGg(list8);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.NEW /* 30 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list9 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var11 = i22.f6rOkeW;
                    size = list9.size();
                    if (size != 0) {
                        LyrUgTu = i22.UgSSdblux(list9);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.DELPROP /* 31 */:
                    i7 = i15;
                    pCMOplmOO3 = i22.HFMOOd6dn((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 32:
                    i7 = i15;
                    pCMOplmOO3 = i22.pCMOplmOO((List) unsafe.getObject(tz1Var2, j), i20);
                    i18 += pCMOplmOO3;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.GETPROP /* 33 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list10 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var12 = i22.f6rOkeW;
                    size = list10.size();
                    if (size != 0) {
                        LyrUgTu = i22.QVd7WzeM(list10);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.GETPROPNOWARN /* 34 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    i10 = 0;
                    List list11 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var13 = i22.f6rOkeW;
                    size = list11.size();
                    if (size != 0) {
                        LyrUgTu = i22.ETXmI(list11);
                        efpUr5 = yz1.efpUr(i20 << 3);
                        efpUr6 = (efpUr5 * size) + LyrUgTu;
                        i18 += efpUr6;
                        i17 = Ads_i8;
                        i15 = i7;
                        i16 += 3;
                        v12Var = this;
                        tz1Var2 = tz1Var;
                        i14 = 1048575;
                    }
                    efpUr6 = i10;
                    i18 += efpUr6;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.SETPROP /* 35 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list12 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var14 = i22.f6rOkeW;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.GETELEM /* 36 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list13 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var15 = i22.f6rOkeW;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.SETELEM /* 37 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.AAWjF6fH((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.CALL /* 38 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.LyrUgTu((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.NAME /* 39 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.ADIKda((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.NUMBER /* 40 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list14 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var16 = i22.f6rOkeW;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.STRING /* 41 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list15 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var17 = i22.f6rOkeW;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.NULL /* 42 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list16 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var18 = i22.f6rOkeW;
                    size2 = list16.size();
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.THIS /* 43 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.yzolvGg((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.FALSE /* 44 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.UgSSdblux((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case 45:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list17 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var19 = i22.f6rOkeW;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.SHEQ /* 46 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list18 = (List) unsafe.getObject(tz1Var2, j);
                    lz1 lz1Var20 = i22.f6rOkeW;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.SHNE /* 47 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.QVd7WzeM((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.REGEXP /* 48 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    size2 = i22.ETXmI((List) unsafe.getObject(tz1Var2, j));
                    if (size2 > 0) {
                        efpUr8 = yz1.efpUr(i20 << 3);
                        i18 = np0.pCMOplmOO(size2, efpUr8, size2, i18);
                    }
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.BINDNAME /* 49 */:
                    i7 = i15;
                    Ads_i8 = i17;
                    List list19 = (List) unsafe.getObject(tz1Var2, j);
                    h22 K9OlLG4 = v12Var.K9OlLG(i16);
                    lz1 lz1Var21 = i22.f6rOkeW;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (int i32 = 0; i32 < size7; i32++) {
                            tz1 tz1Var4 = (tz1) list19.get(i32);
                            int efpUr17 = yz1.efpUr(i20 << 3);
                            i11 += tz1Var4.whjgU(K9OlLG4) + efpUr17 + efpUr17;
                        }
                    }
                    i18 += i11;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.THROW /* 50 */:
                    int i33 = i16 / 3;
                    p12 p12Var = (p12) unsafe.getObject(tz1Var2, j);
                    n12 n12Var = (n12) v12Var.whjgU[i33 + i33];
                    if (!p12Var.isEmpty()) {
                        Iterator it2 = p12Var.entrySet().iterator();
                        i12 = 0;
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i34 = i23;
                            uy1 uy1Var = n12Var.f6rOkeW;
                            int i35 = i25;
                            int efpUr18 = yz1.efpUr(i20 << 3);
                            int i36 = i26;
                            b32 b32Var = (b32) uy1Var.ADIKda;
                            b32 b32Var2 = (b32) uy1Var.AAWjF6fH;
                            int i37 = m02.ezDzCv6;
                            int efpUr19 = yz1.efpUr(i36);
                            int i38 = i15;
                            b32 b32Var3 = b32.yzolvGg;
                            if (b32Var == b32Var3) {
                                efpUr19 += efpUr19;
                            }
                            i32 i32Var = i32.ADIKda;
                            switch (b32Var.ordinal()) {
                                case 0:
                                    i13 = i17;
                                    it = it2;
                                    ((Double) key).getClass();
                                    wG8XtF2 = i36;
                                    int i39 = wG8XtF2 + efpUr19;
                                    int efpUr20 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                        efpUr20 += efpUr20;
                                    }
                                    switch (b32Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            wG8XtF3 = i36;
                                            int i40 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40, i40, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 1:
                                            ((Float) value).getClass();
                                            wG8XtF3 = i35;
                                            int i402 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402, i402, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 2:
                                            wG8XtF3 = yz1.wG8XtF(((Long) value).longValue());
                                            int i4022 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i4022, i4022, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 3:
                                            wG8XtF3 = yz1.wG8XtF(((Long) value).longValue());
                                            int i40222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40222, i40222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 4:
                                            wG8XtF3 = yz1.wG8XtF(((Integer) value).intValue());
                                            int i402222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402222, i402222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 5:
                                            ((Long) value).getClass();
                                            wG8XtF3 = i36;
                                            int i4022222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i4022222, i4022222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 6:
                                            ((Integer) value).getClass();
                                            wG8XtF3 = i35;
                                            int i40222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40222222, i40222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            wG8XtF3 = i34;
                                            int i402222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402222222, i402222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 8:
                                            if (value instanceof xz1) {
                                                pCMOplmOO5 = ((xz1) value).pCMOplmOO();
                                                efpUr11 = yz1.efpUr(pCMOplmOO5);
                                                wG8XtF3 = pCMOplmOO5 + efpUr11;
                                                int i4022222222 = wG8XtF3 + efpUr20 + i39;
                                                i12 = np0.pCMOplmOO(i4022222222, i4022222222, efpUr18, i12);
                                                i17 = i13;
                                                i23 = i34;
                                                i26 = i36;
                                                i25 = i35;
                                                i15 = i38;
                                                it2 = it;
                                            } else {
                                                wG8XtF3 = yz1.nccOKIk2y((String) value);
                                                int i40222222222 = wG8XtF3 + efpUr20 + i39;
                                                i12 = np0.pCMOplmOO(i40222222222, i40222222222, efpUr18, i12);
                                                i17 = i13;
                                                i23 = i34;
                                                i26 = i36;
                                                i25 = i35;
                                                i15 = i38;
                                                it2 = it;
                                            }
                                        case 9:
                                            wG8XtF3 = ((tz1) value).ezDzCv6();
                                            int i402222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402222222222, i402222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 10:
                                            pCMOplmOO5 = ((tz1) value).ezDzCv6();
                                            efpUr11 = yz1.efpUr(pCMOplmOO5);
                                            wG8XtF3 = pCMOplmOO5 + efpUr11;
                                            int i4022222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i4022222222222, i4022222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 11:
                                            if (value instanceof xz1) {
                                                pCMOplmOO5 = ((xz1) value).pCMOplmOO();
                                                efpUr11 = yz1.efpUr(pCMOplmOO5);
                                            } else {
                                                pCMOplmOO5 = ((byte[]) value).length;
                                                efpUr11 = yz1.efpUr(pCMOplmOO5);
                                            }
                                            wG8XtF3 = pCMOplmOO5 + efpUr11;
                                            int i40222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40222222222222, i40222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 12:
                                            wG8XtF3 = yz1.efpUr(((Integer) value).intValue());
                                            int i402222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402222222222222, i402222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 13:
                                            wG8XtF3 = yz1.wG8XtF(((Integer) value).intValue());
                                            int i4022222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i4022222222222222, i4022222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 14:
                                            ((Integer) value).getClass();
                                            wG8XtF3 = i35;
                                            int i40222222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40222222222222222, i40222222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 15:
                                            ((Long) value).getClass();
                                            wG8XtF3 = i36;
                                            int i402222222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i402222222222222222, i402222222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            wG8XtF3 = yz1.efpUr((intValue >> 31) ^ (intValue + intValue));
                                            int i4022222222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i4022222222222222222, i4022222222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            wG8XtF3 = yz1.wG8XtF((longValue + longValue) ^ (longValue >> 63));
                                            int i40222222222222222222 = wG8XtF3 + efpUr20 + i39;
                                            i12 = np0.pCMOplmOO(i40222222222222222222, i40222222222222222222, efpUr18, i12);
                                            i17 = i13;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i15 = i38;
                                            it2 = it;
                                        default:
                                            MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                case 1:
                                    i13 = i17;
                                    it = it2;
                                    ((Float) key).getClass();
                                    wG8XtF2 = i35;
                                    int i392 = wG8XtF2 + efpUr19;
                                    int efpUr202 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 2:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = yz1.wG8XtF(((Long) key).longValue());
                                    int i3922 = wG8XtF2 + efpUr19;
                                    int efpUr2022 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 3:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = yz1.wG8XtF(((Long) key).longValue());
                                    int i39222 = wG8XtF2 + efpUr19;
                                    int efpUr20222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 4:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = yz1.wG8XtF(((Integer) key).intValue());
                                    int i392222 = wG8XtF2 + efpUr19;
                                    int efpUr202222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 5:
                                    i13 = i17;
                                    it = it2;
                                    ((Long) key).getClass();
                                    wG8XtF2 = i36;
                                    int i3922222 = wG8XtF2 + efpUr19;
                                    int efpUr2022222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 6:
                                    i13 = i17;
                                    it = it2;
                                    ((Integer) key).getClass();
                                    wG8XtF2 = i35;
                                    int i39222222 = wG8XtF2 + efpUr19;
                                    int efpUr20222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 7:
                                    i13 = i17;
                                    it = it2;
                                    ((Boolean) key).getClass();
                                    wG8XtF2 = i34;
                                    int i392222222 = wG8XtF2 + efpUr19;
                                    int efpUr202222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 8:
                                    i13 = i17;
                                    it = it2;
                                    if (key instanceof xz1) {
                                        pCMOplmOO4 = ((xz1) key).pCMOplmOO();
                                        efpUr9 = yz1.efpUr(pCMOplmOO4);
                                        wG8XtF2 = pCMOplmOO4 + efpUr9;
                                        int i3922222222 = wG8XtF2 + efpUr19;
                                        int efpUr2022222222 = yz1.efpUr(16);
                                        if (b32Var2 == b32Var3) {
                                        }
                                        switch (b32Var2.ordinal()) {
                                        }
                                    } else {
                                        wG8XtF2 = yz1.nccOKIk2y((String) key);
                                        int i39222222222 = wG8XtF2 + efpUr19;
                                        int efpUr20222222222 = yz1.efpUr(16);
                                        if (b32Var2 == b32Var3) {
                                        }
                                        switch (b32Var2.ordinal()) {
                                        }
                                    }
                                case 9:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = ((tz1) key).ezDzCv6();
                                    int i392222222222 = wG8XtF2 + efpUr19;
                                    int efpUr202222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 10:
                                    i13 = i17;
                                    it = it2;
                                    pCMOplmOO4 = ((tz1) key).ezDzCv6();
                                    efpUr9 = yz1.efpUr(pCMOplmOO4);
                                    wG8XtF2 = pCMOplmOO4 + efpUr9;
                                    int i3922222222222 = wG8XtF2 + efpUr19;
                                    int efpUr2022222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 11:
                                    i13 = i17;
                                    it = it2;
                                    if (key instanceof xz1) {
                                        pCMOplmOO4 = ((xz1) key).pCMOplmOO();
                                        efpUr9 = yz1.efpUr(pCMOplmOO4);
                                    } else {
                                        pCMOplmOO4 = ((byte[]) key).length;
                                        efpUr9 = yz1.efpUr(pCMOplmOO4);
                                    }
                                    wG8XtF2 = pCMOplmOO4 + efpUr9;
                                    int i39222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr20222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 12:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = yz1.efpUr(((Integer) key).intValue());
                                    int i392222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr202222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 13:
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = yz1.wG8XtF(((Integer) key).intValue());
                                    int i3922222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr2022222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = i35;
                                    int i39222222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr20222222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = i36;
                                    int i392222222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr202222222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    efpUr10 = yz1.efpUr((intValue2 >> 31) ^ (intValue2 + intValue2));
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = efpUr10;
                                    int i3922222222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr2022222222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    efpUr10 = yz1.wG8XtF((longValue2 + longValue2) ^ (longValue2 >> 63));
                                    i13 = i17;
                                    it = it2;
                                    wG8XtF2 = efpUr10;
                                    int i39222222222222222222 = wG8XtF2 + efpUr19;
                                    int efpUr20222222222222222222 = yz1.efpUr(16);
                                    if (b32Var2 == b32Var3) {
                                    }
                                    switch (b32Var2.ordinal()) {
                                    }
                                default:
                                    MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    } else {
                        i12 = 0;
                    }
                    i7 = i15;
                    Ads_i8 = i17;
                    i18 += i12;
                    i17 = Ads_i8;
                    i15 = i7;
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.RETHROW /* 51 */:
                    break;
                case Token.IN /* 52 */:
                    break;
                case Token.INSTANCEOF /* 53 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        long wZgCypW = wZgCypW(j, tz1Var2);
                        efpUr12 = yz1.efpUr(i20 << 3);
                        wG8XtF4 = yz1.wG8XtF(wZgCypW);
                        i18 += wG8XtF4 + efpUr12;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.LOCAL_LOAD /* 54 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        long wZgCypW2 = wZgCypW(j, tz1Var2);
                        efpUr12 = yz1.efpUr(i20 << 3);
                        wG8XtF4 = yz1.wG8XtF(wZgCypW2);
                        i18 += wG8XtF4 + efpUr12;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.GETVAR /* 55 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        long ETXmI2 = ETXmI(j, tz1Var2);
                        efpUr12 = yz1.efpUr(i20 << 3);
                        wG8XtF4 = yz1.wG8XtF(ETXmI2);
                        i18 += wG8XtF4 + efpUr12;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.SETVAR /* 56 */:
                    break;
                case Token.CATCH_SCOPE /* 57 */:
                    break;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        i18 = np0.HFMOOd6dn(i20 << 3, 1, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        int i41 = i20 << 3;
                        Object object3 = unsafe.getObject(tz1Var2, j);
                        if (object3 instanceof xz1) {
                            efpUr13 = yz1.efpUr(i41);
                            pCMOplmOO6 = ((xz1) object3).pCMOplmOO();
                            i18 = np0.pCMOplmOO(pCMOplmOO6, pCMOplmOO6, efpUr13, i18);
                        } else {
                            efpUr12 = yz1.efpUr(i41);
                            wG8XtF4 = yz1.nccOKIk2y((String) object3);
                            i18 += wG8XtF4 + efpUr12;
                        }
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        Object object4 = unsafe.getObject(tz1Var2, j);
                        h22 K9OlLG5 = v12Var.K9OlLG(i16);
                        lz1 lz1Var22 = i22.f6rOkeW;
                        int efpUr21 = yz1.efpUr(i20 << 3);
                        int whjgU3 = ((tz1) object4).whjgU(K9OlLG5);
                        i18 = np0.pCMOplmOO(whjgU3, whjgU3, efpUr21, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        xz1 xz1Var2 = (xz1) unsafe.getObject(tz1Var2, j);
                        efpUr13 = yz1.efpUr(i20 << 3);
                        pCMOplmOO6 = xz1Var2.pCMOplmOO();
                        i18 = np0.pCMOplmOO(pCMOplmOO6, pCMOplmOO6, efpUr13, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.ENUM_NEXT /* 62 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        ETXmI = ETXmI(j, tz1Var2);
                        efpUr14 = yz1.efpUr(i20 << 3);
                        i18 = np0.HFMOOd6dn(ETXmI, efpUr14, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.ENUM_ID /* 63 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        long ETXmI3 = ETXmI(j, tz1Var2);
                        efpUr12 = yz1.efpUr(i20 << 3);
                        wG8XtF4 = yz1.wG8XtF(ETXmI3);
                        i18 += wG8XtF4 + efpUr12;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.THISFN /* 64 */:
                    break;
                case Token.RETURN_RESULT /* 65 */:
                    break;
                case Token.ARRAYLIT /* 66 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        int ETXmI4 = ETXmI(j, tz1Var2);
                        efpUr14 = yz1.efpUr(i20 << 3);
                        ETXmI = (ETXmI4 >> 31) ^ (ETXmI4 + ETXmI4);
                        i18 = np0.HFMOOd6dn(ETXmI, efpUr14, i18);
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.OBJECTLIT /* 67 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        long wZgCypW3 = wZgCypW(j, tz1Var2);
                        efpUr12 = yz1.efpUr(i20 << 3);
                        wG8XtF4 = yz1.wG8XtF((wZgCypW3 >> 63) ^ (wZgCypW3 + wZgCypW3));
                        i18 += wG8XtF4 + efpUr12;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                case Token.GET_REF /* 68 */:
                    if (v12Var.AAWjF6fH(i20, i16, tz1Var2)) {
                        tz1 tz1Var5 = (tz1) unsafe.getObject(tz1Var2, j);
                        h22 K9OlLG6 = v12Var.K9OlLG(i16);
                        lz1 lz1Var23 = i22.f6rOkeW;
                        int efpUr22 = yz1.efpUr(i20 << 3);
                        i18 += tz1Var5.whjgU(K9OlLG6) + efpUr22 + efpUr22;
                    }
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
                default:
                    i16 += 3;
                    v12Var = this;
                    tz1Var2 = tz1Var;
                    i14 = 1048575;
            }
            return 0;
        }
    }

    @Override // defpackage.h22
    public final void f6rOkeW(Object obj) {
        if (!ADIKda(obj)) {
            return;
        }
        if (obj instanceof q02) {
            q02 q02Var = (q02) obj;
            q02Var.ul9uLJUM();
            q02Var.zza = 0;
            q02Var.AAWjF6fH();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                this.UgSSdblux.getClass();
                r22 r22Var = ((q02) obj).zzc;
                if (r22Var.ul9uLJUM) {
                    r22Var.ul9uLJUM = false;
                    return;
                }
                return;
            }
            int LyrUgTu = LyrUgTu(i);
            int i2 = 1048575 & LyrUgTu;
            int yzolvGg = yzolvGg(LyrUgTu);
            long j = i2;
            if (yzolvGg != 9) {
                if (yzolvGg != 60 && yzolvGg != 68) {
                    switch (yzolvGg) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case Token.NEW /* 30 */:
                        case Token.DELPROP /* 31 */:
                        case 32:
                        case Token.GETPROP /* 33 */:
                        case Token.GETPROPNOWARN /* 34 */:
                        case Token.SETPROP /* 35 */:
                        case Token.GETELEM /* 36 */:
                        case Token.SETELEM /* 37 */:
                        case Token.CALL /* 38 */:
                        case Token.NAME /* 39 */:
                        case Token.NUMBER /* 40 */:
                        case Token.STRING /* 41 */:
                        case Token.NULL /* 42 */:
                        case Token.THIS /* 43 */:
                        case Token.FALSE /* 44 */:
                        case 45:
                        case Token.SHEQ /* 46 */:
                        case Token.SHNE /* 47 */:
                        case Token.REGEXP /* 48 */:
                        case Token.BINDNAME /* 49 */:
                            uz1 uz1Var = (uz1) ((w02) x22.pCMOplmOO(j, obj));
                            if (!uz1Var.ADIKda) {
                                break;
                            } else {
                                uz1Var.ADIKda = false;
                                break;
                            }
                        case Token.THROW /* 50 */:
                            Unsafe unsafe = pCMOplmOO;
                            Object object = unsafe.getObject(obj, j);
                            if (object == null) {
                                break;
                            } else {
                                ((p12) object).ADIKda = false;
                                unsafe.putObject(obj, j, object);
                                break;
                            }
                    }
                } else if (AAWjF6fH(iArr[i], i, obj)) {
                    K9OlLG(i).f6rOkeW(pCMOplmOO.getObject(obj, j));
                }
                i += 3;
            }
            if (v1apS(i, obj)) {
                K9OlLG(i).f6rOkeW(pCMOplmOO.getObject(obj, j));
            }
            i += 3;
        }
    }

    @Override // defpackage.h22
    public final boolean l844Z(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.l844Z) {
            int i7 = this.ul9uLJUM[i5];
            int[] iArr = this.f6rOkeW;
            int Ads_i8 = iArr[i7];
            int LyrUgTu = LyrUgTu(i7);
            int UI_i9 = iArr[i7 + 2];
            int i10 = UI_i9 & 1048575;
            int i11 = 1 << (UI_i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = pCMOplmOO.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & LyrUgTu) == 0 || LjzdkTaiR(obj, i2, i, i3, i11)) {
                int yzolvGg = yzolvGg(LyrUgTu);
                if (yzolvGg == 9 || yzolvGg == 17) {
                    if (LjzdkTaiR(obj, i2, i, i3, i11) && !K9OlLG(i2).l844Z(x22.pCMOplmOO(LyrUgTu & 1048575, obj))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (yzolvGg != 27) {
                        if (yzolvGg == 60 || yzolvGg == 68) {
                            if (AAWjF6fH(Ads_i8, i2, obj) && !K9OlLG(i2).l844Z(x22.pCMOplmOO(LyrUgTu & 1048575, obj))) {
                            }
                            i5++;
                            i6 = i;
                            i4 = i3;
                        } else if (yzolvGg != 49) {
                            if (yzolvGg != 50) {
                                continue;
                            } else {
                                p12 p12Var = (p12) x22.pCMOplmOO(LyrUgTu & 1048575, obj);
                                if (p12Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i13 = i2 / 3;
                                    if (((b32) ((n12) this.whjgU[i13 + i13]).f6rOkeW.AAWjF6fH).ADIKda == i32.VqSO4Lt) {
                                        h22 h22Var = null;
                                        for (Object obj2 : p12Var.values()) {
                                            if (h22Var == null) {
                                                h22Var = y12.ezDzCv6.f6rOkeW(obj2.getClass());
                                            }
                                            if (!h22Var.l844Z(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i5++;
                            i6 = i;
                            i4 = i3;
                        }
                    }
                    List list = (List) x22.pCMOplmOO(LyrUgTu & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        h22 K9OlLG = K9OlLG(i2);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (K9OlLG.l844Z(list.get(i14))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036d  */
    @Override // defpackage.h22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(Object obj, Billing_jm jmVar) {
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean Ads_z;
        int i6;
        int i7;
        int wG8XtF;
        int pCMOplmOO2;
        int efpUr;
        int efpUr2;
        int wG8XtF2;
        int pCMOplmOO3;
        int efpUr3;
        v12 v12Var = this;
        yz1 yz1Var = (yz1) jmVar.AAWjF6fH;
        Unsafe unsafe = pCMOplmOO;
        int Ads_i8 = 1048575;
        int UI_i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr2 = v12Var.f6rOkeW;
            if (i10 >= iArr2.length) {
                r22 r22Var = ((q02) obj).zzc;
                return;
            }
            int LyrUgTu = v12Var.LyrUgTu(i10);
            int yzolvGg = yzolvGg(LyrUgTu);
            int i12 = iArr2[i10];
            if (yzolvGg <= 17) {
                int i13 = iArr2[i10 + 2];
                int i14 = i13 & Ads_i8;
                if (i14 != UI_i9) {
                    i11 = i14 == Ads_i8 ? 0 : unsafe.getInt(obj, i14);
                    UI_i9 = i14;
                }
                iArr = iArr2;
                i = 1 << (i13 >>> 20);
            } else {
                iArr = iArr2;
                i = 0;
            }
            long j = LyrUgTu & Ads_i8;
            int i15 = 1;
            int i16 = 2;
            switch (yzolvGg) {
                case 0:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.jFnKp(i12, Double.doubleToRawLongBits(x22.ezDzCv6.f6rOkeW(j, obj)));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 1:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.IexGxNR(i12, Float.floatToRawIntBits(x22.ezDzCv6.ezDzCv6(j, obj)));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 2:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.UhKhm3qDn(i12, unsafe.getLong(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 3:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.UhKhm3qDn(i12, unsafe.getLong(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 4:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.DeqBrqJkz(i12, unsafe.getInt(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 5:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.jFnKp(i12, unsafe.getLong(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 6:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.IexGxNR(i12, unsafe.getInt(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 7:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        byte K9OlLG = x22.ezDzCv6.K9OlLG(j, obj);
                        yz1Var.wDcZsq(11);
                        yz1Var.lfEweIeJ(i12 << 3);
                        byte[] bArr = yz1Var.QVd7WzeM;
                        int i17 = yz1Var.yzolvGg;
                        bArr[i17] = K9OlLG;
                        yz1Var.yzolvGg = i17 + 1;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 8:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            yz1Var.w1oFEcp8((i12 << 3) | 2);
                            yz1Var.vnhhF08tq((String) object);
                        } else {
                            yz1Var.w1oFEcp8((i12 << 3) | 2);
                            yz1Var.Nz1TwXGk((xz1) object);
                        }
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 9:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        jmVar.yzolvGg(i12, unsafe.getObject(obj, j), v12Var.K9OlLG(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 10:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        xz1 xz1Var = (xz1) unsafe.getObject(obj, j);
                        yz1Var.w1oFEcp8((i12 << 3) | 2);
                        yz1Var.Nz1TwXGk(xz1Var);
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 11:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.NypfFTf(i12, unsafe.getInt(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 12:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.DeqBrqJkz(i12, unsafe.getInt(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 13:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.IexGxNR(i12, unsafe.getInt(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 14:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        yz1Var.jFnKp(i12, unsafe.getLong(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 15:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        int i18 = unsafe.getInt(obj, j);
                        yz1Var.NypfFTf(i12, (i18 >> 31) ^ (i18 + i18));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 16:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        yz1Var.UhKhm3qDn(i12, (j2 >> 63) ^ (j2 + j2));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 17:
                    if (v12Var.LjzdkTaiR(obj, i10, UI_i9, i11, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        yz1Var.udFZ2CUi(i12, 3);
                        v12Var.K9OlLG(i10).pCMOplmOO((tz1) object2, jmVar);
                        yz1Var.udFZ2CUi(i12, 4);
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 18:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.VqSO4Lt(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 19:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.O6GpiiET(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 20:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.LjzdkTaiR(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 21:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.ul9uLJUM(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 22:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.v1apS(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 23:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.rGxYDgGQl(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 24:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.rj2oTU(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 25:
                    i2 = UI_i9;
                    i3 = i11;
                    i22.K9OlLG(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 26:
                    i4 = UI_i9;
                    i5 = i11;
                    int i19 = iArr[i10];
                    List list = (List) unsafe.getObject(obj, j);
                    lz1 lz1Var = i22.f6rOkeW;
                    if (list != null && !list.isEmpty()) {
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            String str = (String) list.get(i20);
                            yz1Var.w1oFEcp8((i19 << 3) | 2);
                            yz1Var.vnhhF08tq(str);
                        }
                    }
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                    break;
                case 27:
                    i4 = UI_i9;
                    i5 = i11;
                    int DataModel_i21 = iArr[i10];
                    List list2 = (List) unsafe.getObject(obj, j);
                    h22 K9OlLG2 = v12Var.K9OlLG(i10);
                    lz1 lz1Var2 = i22.f6rOkeW;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            jmVar.yzolvGg(DataModel_i21, list2.get(i22), K9OlLG2);
                        }
                    }
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                    break;
                case 28:
                    i4 = UI_i9;
                    i5 = i11;
                    int i23 = iArr[i10];
                    List list3 = (List) unsafe.getObject(obj, j);
                    lz1 lz1Var3 = i22.f6rOkeW;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i24 = 0; i24 < list3.size(); i24++) {
                            xz1 xz1Var2 = (xz1) list3.get(i24);
                            yz1Var.w1oFEcp8((i23 << 3) | 2);
                            yz1Var.Nz1TwXGk(xz1Var2);
                        }
                    }
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                    break;
                case 29:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.ezDzCv6(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.NEW /* 30 */:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.qLct9R1Ik(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.DELPROP /* 31 */:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.kYyJL6z(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 32:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.u7AVZt5(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.GETPROP /* 33 */:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.f6rOkeW(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.GETPROPNOWARN /* 34 */:
                    i2 = UI_i9;
                    i3 = i11;
                    Ads_z = false;
                    i22.whjgU(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, false);
                    UI_i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.SETPROP /* 35 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.VqSO4Lt(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.GETELEM /* 36 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.O6GpiiET(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.SETELEM /* 37 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.LjzdkTaiR(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.CALL /* 38 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.ul9uLJUM(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.NAME /* 39 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.v1apS(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.NUMBER /* 40 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.rGxYDgGQl(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.STRING /* 41 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.rj2oTU(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.NULL /* 42 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.K9OlLG(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.THIS /* 43 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.ezDzCv6(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.FALSE /* 44 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.qLct9R1Ik(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case 45:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.kYyJL6z(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.SHEQ /* 46 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.u7AVZt5(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.SHNE /* 47 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.f6rOkeW(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.REGEXP /* 48 */:
                    i4 = UI_i9;
                    i5 = i11;
                    i22.whjgU(iArr[i10], (List) unsafe.getObject(obj, j), jmVar, true);
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.BINDNAME /* 49 */:
                    i4 = UI_i9;
                    i5 = i11;
                    int i25 = iArr[i10];
                    List list4 = (List) unsafe.getObject(obj, j);
                    h22 K9OlLG3 = v12Var.K9OlLG(i10);
                    lz1 lz1Var4 = i22.f6rOkeW;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            tz1 tz1Var = (tz1) list4.get(i26);
                            yz1Var.udFZ2CUi(i25, 3);
                            K9OlLG3.pCMOplmOO(tz1Var, jmVar);
                            yz1Var.udFZ2CUi(i25, 4);
                        }
                    }
                    UI_i9 = i4;
                    i11 = i5;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                    break;
                case Token.THROW /* 50 */:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        int i27 = i10 / 3;
                        uy1 uy1Var = ((n12) v12Var.whjgU[i27 + i27]).f6rOkeW;
                        b32 b32Var = (b32) uy1Var.AAWjF6fH;
                        b32 b32Var2 = (b32) uy1Var.ADIKda;
                        for (Map.Entry entry : ((p12) object3).entrySet()) {
                            yz1Var.udFZ2CUi(i12, i16);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i28 = m02.ezDzCv6;
                            int efpUr4 = yz1.efpUr(8);
                            b32 b32Var3 = b32.yzolvGg;
                            if (b32Var2 == b32Var3) {
                                efpUr4 += efpUr4;
                            }
                            i32 i32Var = i32.ADIKda;
                            switch (b32Var2.ordinal()) {
                                case 0:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    ((Double) key).getClass();
                                    wG8XtF = 8;
                                    int i29 = wG8XtF + efpUr4;
                                    int efpUr5 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                        efpUr5 += efpUr5;
                                    }
                                    switch (b32Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            wG8XtF2 = 8;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2);
                                            m02.whjgU(yz1Var, b32Var, 2, value2);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 1:
                                            ((Float) value).getClass();
                                            wG8XtF2 = 4;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22 = entry.getKey();
                                            Object value22 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22);
                                            m02.whjgU(yz1Var, b32Var, 2, value22);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 2:
                                            wG8XtF2 = yz1.wG8XtF(((Long) value).longValue());
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key222 = entry.getKey();
                                            Object value222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key222);
                                            m02.whjgU(yz1Var, b32Var, 2, value222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 3:
                                            wG8XtF2 = yz1.wG8XtF(((Long) value).longValue());
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2222 = entry.getKey();
                                            Object value2222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2222);
                                            m02.whjgU(yz1Var, b32Var, 2, value2222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 4:
                                            wG8XtF2 = yz1.wG8XtF(((Integer) value).intValue());
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22222 = entry.getKey();
                                            Object value22222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22222);
                                            m02.whjgU(yz1Var, b32Var, 2, value22222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 5:
                                            ((Long) value).getClass();
                                            wG8XtF2 = 8;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key222222 = entry.getKey();
                                            Object value222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 6:
                                            ((Integer) value).getClass();
                                            wG8XtF2 = 4;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2222222 = entry.getKey();
                                            Object value2222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value2222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            wG8XtF2 = i15;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22222222 = entry.getKey();
                                            Object value22222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value22222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 8:
                                            if (value instanceof xz1) {
                                                pCMOplmOO3 = ((xz1) value).pCMOplmOO();
                                                efpUr3 = yz1.efpUr(pCMOplmOO3);
                                                wG8XtF2 = pCMOplmOO3 + efpUr3;
                                                yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                                Object key222222222 = entry.getKey();
                                                Object value222222222 = entry.getValue();
                                                m02.whjgU(yz1Var, b32Var2, i15, key222222222);
                                                m02.whjgU(yz1Var, b32Var, 2, value222222222);
                                                i16 = 2;
                                                UI_i9 = i6;
                                                i11 = i7;
                                                i15 = 1;
                                            } else {
                                                wG8XtF2 = yz1.nccOKIk2y((String) value);
                                                yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                                Object key2222222222 = entry.getKey();
                                                Object value2222222222 = entry.getValue();
                                                m02.whjgU(yz1Var, b32Var2, i15, key2222222222);
                                                m02.whjgU(yz1Var, b32Var, 2, value2222222222);
                                                i16 = 2;
                                                UI_i9 = i6;
                                                i11 = i7;
                                                i15 = 1;
                                            }
                                        case 9:
                                            wG8XtF2 = ((tz1) value).ezDzCv6();
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22222222222 = entry.getKey();
                                            Object value22222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value22222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 10:
                                            pCMOplmOO3 = ((tz1) value).ezDzCv6();
                                            efpUr3 = yz1.efpUr(pCMOplmOO3);
                                            wG8XtF2 = pCMOplmOO3 + efpUr3;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key222222222222 = entry.getKey();
                                            Object value222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 11:
                                            if (value instanceof xz1) {
                                                pCMOplmOO3 = ((xz1) value).pCMOplmOO();
                                                efpUr3 = yz1.efpUr(pCMOplmOO3);
                                            } else {
                                                pCMOplmOO3 = ((byte[]) value).length;
                                                efpUr3 = yz1.efpUr(pCMOplmOO3);
                                            }
                                            wG8XtF2 = pCMOplmOO3 + efpUr3;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2222222222222 = entry.getKey();
                                            Object value2222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value2222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 12:
                                            wG8XtF2 = yz1.efpUr(((Integer) value).intValue());
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22222222222222 = entry.getKey();
                                            Object value22222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value22222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 13:
                                            wG8XtF2 = yz1.wG8XtF(((Integer) value).intValue());
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key222222222222222 = entry.getKey();
                                            Object value222222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key222222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value222222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 14:
                                            ((Integer) value).getClass();
                                            wG8XtF2 = 4;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2222222222222222 = entry.getKey();
                                            Object value2222222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2222222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value2222222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 15:
                                            ((Long) value).getClass();
                                            wG8XtF2 = 8;
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key22222222222222222 = entry.getKey();
                                            Object value22222222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key22222222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value22222222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            wG8XtF2 = yz1.efpUr((intValue >> 31) ^ (intValue + intValue));
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key222222222222222222 = entry.getKey();
                                            Object value222222222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key222222222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value222222222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            wG8XtF2 = yz1.wG8XtF((longValue + longValue) ^ (longValue >> 63));
                                            yz1Var.w1oFEcp8(wG8XtF2 + efpUr5 + i29);
                                            Object key2222222222222222222 = entry.getKey();
                                            Object value2222222222222222222 = entry.getValue();
                                            m02.whjgU(yz1Var, b32Var2, i15, key2222222222222222222);
                                            m02.whjgU(yz1Var, b32Var, 2, value2222222222222222222);
                                            i16 = 2;
                                            UI_i9 = i6;
                                            i11 = i7;
                                            i15 = 1;
                                        default:
                                            MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                case 1:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    ((Float) key).getClass();
                                    wG8XtF = 4;
                                    int i292 = wG8XtF + efpUr4;
                                    int efpUr52 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 2:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = yz1.wG8XtF(((Long) key).longValue());
                                    int i2922 = wG8XtF + efpUr4;
                                    int efpUr522 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 3:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = yz1.wG8XtF(((Long) key).longValue());
                                    int i29222 = wG8XtF + efpUr4;
                                    int efpUr5222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 4:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = yz1.wG8XtF(((Integer) key).intValue());
                                    int i292222 = wG8XtF + efpUr4;
                                    int efpUr52222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 5:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    ((Long) key).getClass();
                                    wG8XtF = 8;
                                    int i2922222 = wG8XtF + efpUr4;
                                    int efpUr522222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 6:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    ((Integer) key).getClass();
                                    wG8XtF = 4;
                                    int i29222222 = wG8XtF + efpUr4;
                                    int efpUr5222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 7:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    ((Boolean) key).getClass();
                                    wG8XtF = i15;
                                    int i292222222 = wG8XtF + efpUr4;
                                    int efpUr52222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 8:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    if (key instanceof xz1) {
                                        pCMOplmOO2 = ((xz1) key).pCMOplmOO();
                                        efpUr = yz1.efpUr(pCMOplmOO2);
                                        wG8XtF = pCMOplmOO2 + efpUr;
                                        int i2922222222 = wG8XtF + efpUr4;
                                        int efpUr522222222 = yz1.efpUr(16);
                                        if (b32Var == b32Var3) {
                                        }
                                        switch (b32Var.ordinal()) {
                                        }
                                    } else {
                                        wG8XtF = yz1.nccOKIk2y((String) key);
                                        int i29222222222 = wG8XtF + efpUr4;
                                        int efpUr5222222222 = yz1.efpUr(16);
                                        if (b32Var == b32Var3) {
                                        }
                                        switch (b32Var.ordinal()) {
                                        }
                                    }
                                case 9:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = ((tz1) key).ezDzCv6();
                                    int i292222222222 = wG8XtF + efpUr4;
                                    int efpUr52222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 10:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    pCMOplmOO2 = ((tz1) key).ezDzCv6();
                                    efpUr = yz1.efpUr(pCMOplmOO2);
                                    wG8XtF = pCMOplmOO2 + efpUr;
                                    int i2922222222222 = wG8XtF + efpUr4;
                                    int efpUr522222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 11:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    if (key instanceof xz1) {
                                        pCMOplmOO2 = ((xz1) key).pCMOplmOO();
                                        efpUr = yz1.efpUr(pCMOplmOO2);
                                    } else {
                                        pCMOplmOO2 = ((byte[]) key).length;
                                        efpUr = yz1.efpUr(pCMOplmOO2);
                                    }
                                    wG8XtF = pCMOplmOO2 + efpUr;
                                    int i29222222222222 = wG8XtF + efpUr4;
                                    int efpUr5222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 12:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = yz1.efpUr(((Integer) key).intValue());
                                    int i292222222222222 = wG8XtF + efpUr4;
                                    int efpUr52222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 13:
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = yz1.wG8XtF(((Integer) key).intValue());
                                    int i2922222222222222 = wG8XtF + efpUr4;
                                    int efpUr522222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = 4;
                                    int i29222222222222222 = wG8XtF + efpUr4;
                                    int efpUr5222222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = 8;
                                    int i292222222222222222 = wG8XtF + efpUr4;
                                    int efpUr52222222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    efpUr2 = yz1.efpUr((intValue2 + intValue2) ^ (intValue2 >> 31));
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = efpUr2;
                                    int i2922222222222222222 = wG8XtF + efpUr4;
                                    int efpUr522222222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    efpUr2 = yz1.wG8XtF((longValue2 + longValue2) ^ (longValue2 >> 63));
                                    i6 = UI_i9;
                                    i7 = i11;
                                    wG8XtF = efpUr2;
                                    int i29222222222222222222 = wG8XtF + efpUr4;
                                    int efpUr5222222222222222222 = yz1.efpUr(16);
                                    if (b32Var == b32Var3) {
                                    }
                                    switch (b32Var.ordinal()) {
                                    }
                                default:
                                    MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.RETHROW /* 51 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.jFnKp(i12, Double.doubleToRawLongBits(((Double) x22.pCMOplmOO(j, obj)).doubleValue()));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.IN /* 52 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.IexGxNR(i12, Float.floatToRawIntBits(((Float) x22.pCMOplmOO(j, obj)).floatValue()));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.INSTANCEOF /* 53 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.UhKhm3qDn(i12, wZgCypW(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.LOCAL_LOAD /* 54 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.UhKhm3qDn(i12, wZgCypW(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.GETVAR /* 55 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.DeqBrqJkz(i12, ETXmI(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.SETVAR /* 56 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.jFnKp(i12, wZgCypW(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.CATCH_SCOPE /* 57 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.IexGxNR(i12, ETXmI(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        byte booleanValue = ((Boolean) x22.pCMOplmOO(j, obj)).booleanValue();
                        yz1Var.wDcZsq(11);
                        yz1Var.lfEweIeJ(i12 << 3);
                        byte[] bArr2 = yz1Var.QVd7WzeM;
                        int i30 = yz1Var.yzolvGg;
                        bArr2[i30] = booleanValue;
                        yz1Var.yzolvGg = i30 + 1;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            yz1Var.w1oFEcp8((i12 << 3) | 2);
                            yz1Var.vnhhF08tq((String) object4);
                        } else {
                            yz1Var.w1oFEcp8((i12 << 3) | 2);
                            yz1Var.Nz1TwXGk((xz1) object4);
                        }
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        jmVar.yzolvGg(i12, unsafe.getObject(obj, j), v12Var.K9OlLG(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        xz1 xz1Var3 = (xz1) unsafe.getObject(obj, j);
                        yz1Var.w1oFEcp8((i12 << 3) | 2);
                        yz1Var.Nz1TwXGk(xz1Var3);
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_NEXT /* 62 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.NypfFTf(i12, ETXmI(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ENUM_ID /* 63 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.DeqBrqJkz(i12, ETXmI(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.THISFN /* 64 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.IexGxNR(i12, ETXmI(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.RETURN_RESULT /* 65 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        yz1Var.jFnKp(i12, wZgCypW(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.ARRAYLIT /* 66 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        int ETXmI = ETXmI(j, obj);
                        yz1Var.NypfFTf(i12, (ETXmI >> 31) ^ (ETXmI + ETXmI));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.OBJECTLIT /* 67 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        long wZgCypW = wZgCypW(j, obj);
                        yz1Var.UhKhm3qDn(i12, (wZgCypW >> 63) ^ (wZgCypW + wZgCypW));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                case Token.GET_REF /* 68 */:
                    if (v12Var.AAWjF6fH(i12, i10, obj)) {
                        Object object5 = unsafe.getObject(obj, j);
                        yz1Var.udFZ2CUi(i12, 3);
                        v12Var.K9OlLG(i10).pCMOplmOO((tz1) object5, jmVar);
                        yz1Var.udFZ2CUi(i12, 4);
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
                default:
                    i10 += 3;
                    Ads_i8 = 1048575;
                    v12Var = this;
            }
            return;
        }
    }

    public final void qLct9R1Ik(Object obj, int i, Object obj2) {
        if (v1apS(i, obj2)) {
            int LyrUgTu = LyrUgTu(i) & 1048575;
            Unsafe unsafe = pCMOplmOO;
            long j = LyrUgTu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                Analytics_BvM6dqV.ul9uLJUM(this.f6rOkeW[i], obj2);
                return;
            }
            h22 K9OlLG = K9OlLG(i);
            if (!v1apS(i, obj)) {
                if (ADIKda(object)) {
                    q02 UgSSdblux = K9OlLG.UgSSdblux();
                    K9OlLG.ul9uLJUM(UgSSdblux, object);
                    unsafe.putObject(obj, j, UgSSdblux);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                rGxYDgGQl(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!ADIKda(object2)) {
                q02 UgSSdblux2 = K9OlLG.UgSSdblux();
                K9OlLG.ul9uLJUM(UgSSdblux2, object2);
                unsafe.putObject(obj, j, UgSSdblux2);
                object2 = UgSSdblux2;
            }
            K9OlLG.ul9uLJUM(object2, object);
        }
    }

    public final void rGxYDgGQl(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        x22.AAWjF6fH(j, obj, (1 << (i2 >>> 20)) | x22.l844Z(j, obj));
    }

    public final void rj2oTU(Object obj, int i, Object obj2) {
        int[] iArr = this.f6rOkeW;
        int i2 = iArr[i];
        if (AAWjF6fH(i2, i, obj2)) {
            int LyrUgTu = LyrUgTu(i) & 1048575;
            Unsafe unsafe = pCMOplmOO;
            long j = LyrUgTu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                Analytics_BvM6dqV.ul9uLJUM(iArr[i], obj2);
                return;
            }
            h22 K9OlLG = K9OlLG(i);
            if (!AAWjF6fH(i2, i, obj)) {
                if (ADIKda(object)) {
                    q02 UgSSdblux = K9OlLG.UgSSdblux();
                    K9OlLG.ul9uLJUM(UgSSdblux, object);
                    unsafe.putObject(obj, j, UgSSdblux);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                x22.AAWjF6fH(iArr[i + 2] & 1048575, obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!ADIKda(object2)) {
                q02 UgSSdblux2 = K9OlLG.UgSSdblux();
                K9OlLG.ul9uLJUM(UgSSdblux2, object2);
                unsafe.putObject(obj, j, UgSSdblux2);
                object2 = UgSSdblux2;
            }
            K9OlLG.ul9uLJUM(object2, object);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.h22
    public final void ul9uLJUM(Object obj, Object obj2) {
        Object obj3;
        if (!ADIKda(obj)) {
            Analytics_hLre3N.wZgCypW("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                i22.wZgCypW(obj, obj2);
                return;
            }
            int LyrUgTu = LyrUgTu(i);
            int i2 = LyrUgTu & 1048575;
            int yzolvGg = yzolvGg(LyrUgTu);
            int i3 = iArr[i];
            long j = i2;
            switch (yzolvGg) {
                case 0:
                    if (v1apS(i, obj2)) {
                        ro1 ro1Var = x22.ezDzCv6;
                        obj3 = obj;
                        ro1Var.QVd7WzeM(obj3, j, ro1Var.f6rOkeW(j, obj2));
                        rGxYDgGQl(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (v1apS(i, obj2)) {
                        ro1 ro1Var2 = x22.ezDzCv6;
                        ro1Var2.LyrUgTu(obj, j, ro1Var2.ezDzCv6(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (v1apS(i, obj2)) {
                        x22.QVd7WzeM(j, x22.UgSSdblux(j, obj2), obj);
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (v1apS(i, obj2)) {
                        x22.QVd7WzeM(j, x22.UgSSdblux(j, obj2), obj);
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (v1apS(i, obj2)) {
                        x22.QVd7WzeM(j, x22.UgSSdblux(j, obj2), obj);
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (v1apS(i, obj2)) {
                        ro1 ro1Var3 = x22.ezDzCv6;
                        ro1Var3.UgSSdblux(obj, j, ro1Var3.K9OlLG(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (v1apS(i, obj2)) {
                        x22.ETXmI(obj, j, x22.pCMOplmOO(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    qLct9R1Ik(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (v1apS(i, obj2)) {
                        x22.ETXmI(obj, j, x22.pCMOplmOO(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (v1apS(i, obj2)) {
                        x22.QVd7WzeM(j, x22.UgSSdblux(j, obj2), obj);
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (v1apS(i, obj2)) {
                        x22.AAWjF6fH(j, obj, x22.l844Z(j, obj2));
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (v1apS(i, obj2)) {
                        x22.QVd7WzeM(j, x22.UgSSdblux(j, obj2), obj);
                        rGxYDgGQl(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    qLct9R1Ik(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case Token.NEW /* 30 */:
                case Token.DELPROP /* 31 */:
                case 32:
                case Token.GETPROP /* 33 */:
                case Token.GETPROPNOWARN /* 34 */:
                case Token.SETPROP /* 35 */:
                case Token.GETELEM /* 36 */:
                case Token.SETELEM /* 37 */:
                case Token.CALL /* 38 */:
                case Token.NAME /* 39 */:
                case Token.NUMBER /* 40 */:
                case Token.STRING /* 41 */:
                case Token.NULL /* 42 */:
                case Token.THIS /* 43 */:
                case Token.FALSE /* 44 */:
                case 45:
                case Token.SHEQ /* 46 */:
                case Token.SHNE /* 47 */:
                case Token.REGEXP /* 48 */:
                case Token.BINDNAME /* 49 */:
                    w02 w02Var = (w02) x22.pCMOplmOO(j, obj);
                    w02 w02Var2 = (w02) x22.pCMOplmOO(j, obj2);
                    int size = w02Var.size();
                    int size2 = w02Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((uz1) w02Var).ADIKda) {
                            w02Var = w02Var.whjgU(size2 + size);
                        }
                        w02Var.addAll(w02Var2);
                    }
                    if (size > 0) {
                        w02Var2 = w02Var;
                    }
                    x22.ETXmI(obj, j, w02Var2);
                    obj3 = obj;
                    break;
                case Token.THROW /* 50 */:
                    lz1 lz1Var = i22.f6rOkeW;
                    p12 p12Var = (p12) x22.pCMOplmOO(j, obj);
                    p12 p12Var2 = (p12) x22.pCMOplmOO(j, obj2);
                    if (!p12Var2.isEmpty()) {
                        if (!p12Var.ADIKda) {
                            if (p12Var.isEmpty()) {
                                p12Var = new p12();
                            } else {
                                p12 p12Var3 = new p12(p12Var);
                                p12Var3.ADIKda = true;
                                p12Var = p12Var3;
                            }
                        }
                        p12Var.f6rOkeW();
                        if (!p12Var2.isEmpty()) {
                            p12Var.putAll(p12Var2);
                        }
                    }
                    x22.ETXmI(obj, j, p12Var);
                    obj3 = obj;
                    break;
                case Token.RETHROW /* 51 */:
                case Token.IN /* 52 */:
                case Token.INSTANCEOF /* 53 */:
                case Token.LOCAL_LOAD /* 54 */:
                case Token.GETVAR /* 55 */:
                case Token.SETVAR /* 56 */:
                case Token.CATCH_SCOPE /* 57 */:
                case Token.ENUM_INIT_KEYS /* 58 */:
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (AAWjF6fH(i3, i, obj2)) {
                        x22.ETXmI(obj, j, x22.pCMOplmOO(j, obj2));
                        x22.AAWjF6fH(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    rj2oTU(obj, i, obj2);
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                case Token.ENUM_NEXT /* 62 */:
                case Token.ENUM_ID /* 63 */:
                case Token.THISFN /* 64 */:
                case Token.RETURN_RESULT /* 65 */:
                case Token.ARRAYLIT /* 66 */:
                case Token.OBJECTLIT /* 67 */:
                    if (AAWjF6fH(i3, i, obj2)) {
                        x22.ETXmI(obj, j, x22.pCMOplmOO(j, obj2));
                        x22.AAWjF6fH(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case Token.GET_REF /* 68 */:
                    rj2oTU(obj, i, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    public final boolean v1apS(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & x22.l844Z(j, obj)) != 0;
        }
        int LyrUgTu = LyrUgTu(i);
        long j2 = LyrUgTu & 1048575;
        switch (yzolvGg(LyrUgTu)) {
            case 0:
                if (Double.doubleToRawLongBits(x22.ezDzCv6.f6rOkeW(j2, obj)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(x22.ezDzCv6.ezDzCv6(j2, obj)) != 0) {
                }
                break;
            case 2:
                if (x22.UgSSdblux(j2, obj) != 0) {
                }
                break;
            case 3:
                if (x22.UgSSdblux(j2, obj) != 0) {
                }
                break;
            case 4:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 5:
                if (x22.UgSSdblux(j2, obj) != 0) {
                }
                break;
            case 6:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object pCMOplmOO2 = x22.pCMOplmOO(j2, obj);
                if (!(pCMOplmOO2 instanceof String)) {
                    if (!(pCMOplmOO2 instanceof xz1)) {
                        Analytics_hLre3N.whjgU();
                        break;
                    } else if (!xz1.QVd7WzeM.equals(pCMOplmOO2)) {
                    }
                } else if (!((String) pCMOplmOO2).isEmpty()) {
                }
                break;
            case 9:
                if (x22.pCMOplmOO(j2, obj) != null) {
                }
                break;
            case 10:
                if (!xz1.QVd7WzeM.equals(x22.pCMOplmOO(j2, obj))) {
                }
                break;
            case 11:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 12:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 13:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 14:
                if (x22.UgSSdblux(j2, obj) != 0) {
                }
                break;
            case 15:
                if (x22.l844Z(j2, obj) != 0) {
                }
                break;
            case 16:
                if (x22.UgSSdblux(j2, obj) != 0) {
                }
                break;
            case 17:
                if (x22.pCMOplmOO(j2, obj) != null) {
                }
                break;
            default:
                Analytics_hLre3N.whjgU();
                break;
        }
        return false;
    }

    @Override // defpackage.h22
    public final boolean whjgU(q02 q02Var, q02 q02Var2) {
        boolean l844Z;
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i < iArr.length) {
                int LyrUgTu = LyrUgTu(i);
                long j = LyrUgTu & 1048575;
                switch (yzolvGg(LyrUgTu)) {
                    case 0:
                        if (!O6GpiiET(q02Var, q02Var2, i)) {
                            break;
                        } else {
                            ro1 ro1Var = x22.ezDzCv6;
                            if (Double.doubleToLongBits(ro1Var.f6rOkeW(j, q02Var)) != Double.doubleToLongBits(ro1Var.f6rOkeW(j, q02Var2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!O6GpiiET(q02Var, q02Var2, i)) {
                            break;
                        } else {
                            ro1 ro1Var2 = x22.ezDzCv6;
                            if (Float.floatToIntBits(ro1Var2.ezDzCv6(j, q02Var)) != Float.floatToIntBits(ro1Var2.ezDzCv6(j, q02Var2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.UgSSdblux(j, q02Var) == x22.UgSSdblux(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.UgSSdblux(j, q02Var) == x22.UgSSdblux(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.UgSSdblux(j, q02Var) == x22.UgSSdblux(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!O6GpiiET(q02Var, q02Var2, i)) {
                            break;
                        } else {
                            ro1 ro1Var3 = x22.ezDzCv6;
                            if (ro1Var3.K9OlLG(j, q02Var) != ro1Var3.K9OlLG(j, q02Var2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (O6GpiiET(q02Var, q02Var2, i) && i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (O6GpiiET(q02Var, q02Var2, i) && i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (O6GpiiET(q02Var, q02Var2, i) && i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.UgSSdblux(j, q02Var) == x22.UgSSdblux(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.l844Z(j, q02Var) == x22.l844Z(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (O6GpiiET(q02Var, q02Var2, i) && x22.UgSSdblux(j, q02Var) == x22.UgSSdblux(j, q02Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (O6GpiiET(q02Var, q02Var2, i) && i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case Token.NEW /* 30 */:
                    case Token.DELPROP /* 31 */:
                    case 32:
                    case Token.GETPROP /* 33 */:
                    case Token.GETPROPNOWARN /* 34 */:
                    case Token.SETPROP /* 35 */:
                    case Token.GETELEM /* 36 */:
                    case Token.SETELEM /* 37 */:
                    case Token.CALL /* 38 */:
                    case Token.NAME /* 39 */:
                    case Token.NUMBER /* 40 */:
                    case Token.STRING /* 41 */:
                    case Token.NULL /* 42 */:
                    case Token.THIS /* 43 */:
                    case Token.FALSE /* 44 */:
                    case 45:
                    case Token.SHEQ /* 46 */:
                    case Token.SHNE /* 47 */:
                    case Token.REGEXP /* 48 */:
                    case Token.BINDNAME /* 49 */:
                        l844Z = i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2));
                        break;
                    case Token.THROW /* 50 */:
                        l844Z = i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2));
                        break;
                    case Token.RETHROW /* 51 */:
                    case Token.IN /* 52 */:
                    case Token.INSTANCEOF /* 53 */:
                    case Token.LOCAL_LOAD /* 54 */:
                    case Token.GETVAR /* 55 */:
                    case Token.SETVAR /* 56 */:
                    case Token.CATCH_SCOPE /* 57 */:
                    case Token.ENUM_INIT_KEYS /* 58 */:
                    case Token.ENUM_INIT_VALUES /* 59 */:
                    case Token.ENUM_INIT_ARRAY /* 60 */:
                    case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    case Token.ENUM_NEXT /* 62 */:
                    case Token.ENUM_ID /* 63 */:
                    case Token.THISFN /* 64 */:
                    case Token.RETURN_RESULT /* 65 */:
                    case Token.ARRAYLIT /* 66 */:
                    case Token.OBJECTLIT /* 67 */:
                    case Token.GET_REF /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (x22.l844Z(j2, q02Var) == x22.l844Z(j2, q02Var2) && i22.l844Z(x22.pCMOplmOO(j, q02Var), x22.pCMOplmOO(j, q02Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (l844Z) {
                    i += 3;
                }
            } else if (q02Var.zzc.equals(q02Var2.zzc)) {
                return true;
            }
        }
        return false;
    }
}
