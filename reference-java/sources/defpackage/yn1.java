package defpackage;

import java.Ads_io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class yn1 implements ho1 {
    public static final int[] AAWjF6fH = new int[0];
    public static final Unsafe QVd7WzeM = so1.pCMOplmOO();
    public final int ADIKda;
    public final int[] HFMOOd6dn;
    public final boolean UgSSdblux;
    public final int ezDzCv6;
    public final int[] f6rOkeW;
    public final hm1 l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final Object[] whjgU;

    public yn1(int[] iArr, Object[] objArr, int i, int i2, hm1 hm1Var, int[] iArr2, int i3, int i4, bb1 bb1Var) {
        this.f6rOkeW = iArr;
        this.whjgU = objArr;
        this.ezDzCv6 = i;
        this.ul9uLJUM = i2;
        this.UgSSdblux = hm1Var instanceof en1;
        this.HFMOOd6dn = iArr2;
        this.pCMOplmOO = i3;
        this.ADIKda = i4;
        this.l844Z = hm1Var;
    }

    public static boolean ETXmI(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof en1) {
            return ((en1) obj).pCMOplmOO();
        }
        return true;
    }

    public static final int LjzdkTaiR(byte[] bArr, int i, int i2, vo1 vo1Var, Class cls, kk0 kk0Var) {
        vo1 vo1Var2 = vo1.QVd7WzeM;
        switch (vo1Var.ordinal()) {
            case 0:
                int i3 = i + 8;
                kk0Var.ezDzCv6 = Double.valueOf(Double.longBitsToDouble(EffectDef_s4NUsDJA4.lfEweIeJ(i, bArr)));
                return i3;
            case 1:
                int i4 = i + 4;
                kk0Var.ezDzCv6 = Float.valueOf(Float.intBitsToFloat(EffectDef_s4NUsDJA4.YjE2wtb2(i, bArr)));
                return i4;
            case 2:
            case 3:
                int efpUr = EffectDef_s4NUsDJA4.efpUr(bArr, i, kk0Var);
                kk0Var.ezDzCv6 = Long.valueOf(kk0Var.whjgU);
                return efpUr;
            case 4:
            case 12:
            case 13:
                int rGxYDgGQl = EffectDef_s4NUsDJA4.rGxYDgGQl(bArr, i, kk0Var);
                kk0Var.ezDzCv6 = Integer.valueOf(kk0Var.f6rOkeW);
                return rGxYDgGQl;
            case 5:
            case 15:
                int i5 = i + 8;
                kk0Var.ezDzCv6 = Long.valueOf(EffectDef_s4NUsDJA4.lfEweIeJ(i, bArr));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                kk0Var.ezDzCv6 = Integer.valueOf(EffectDef_s4NUsDJA4.YjE2wtb2(i, bArr));
                return i6;
            case 7:
                int efpUr2 = EffectDef_s4NUsDJA4.efpUr(bArr, i, kk0Var);
                kk0Var.ezDzCv6 = Boolean.valueOf(kk0Var.whjgU != 0);
                return efpUr2;
            case 8:
                int u7AVZt5 = EffectDef_s4NUsDJA4.u7AVZt5(i, bArr.length, kk0Var, bArr);
                int i7 = kk0Var.f6rOkeW;
                if (i7 == 0) {
                    kk0Var.ezDzCv6 = "";
                    return u7AVZt5;
                }
                kk0Var.ezDzCv6 = uo1.ul9uLJUM(bArr, u7AVZt5, i7);
                return u7AVZt5 + i7;
            case 9:
            default:
                MLInfer_w0AmcI.QVd7WzeM("unsupported field type.");
                return 0;
            case 10:
                ho1 f6rOkeW = bo1.whjgU.f6rOkeW(cls);
                en1 f6rOkeW2 = f6rOkeW.f6rOkeW();
                int vnhhF08tq = EffectDef_s4NUsDJA4.vnhhF08tq(f6rOkeW2, f6rOkeW, bArr, i, i2, kk0Var);
                f6rOkeW.ezDzCv6(f6rOkeW2);
                kk0Var.ezDzCv6 = f6rOkeW2;
                return vnhhF08tq;
            case 11:
                return EffectDef_s4NUsDJA4.IexGxNR(bArr, i, kk0Var);
            case 16:
                int rGxYDgGQl2 = EffectDef_s4NUsDJA4.rGxYDgGQl(bArr, i, kk0Var);
                int Ads_i8 = kk0Var.f6rOkeW;
                kk0Var.ezDzCv6 = Integer.valueOf((-(Ads_i8 & 1)) ^ (Ads_i8 >>> 1));
                return rGxYDgGQl2;
            case 17:
                int efpUr3 = EffectDef_s4NUsDJA4.efpUr(bArr, i, kk0Var);
                long j = kk0Var.whjgU;
                kk0Var.ezDzCv6 = Long.valueOf((-(j & 1)) ^ (j >>> 1));
                return efpUr3;
        }
    }

    public static int LyrUgTu(long j, Object obj) {
        return ((Integer) so1.UgSSdblux(j, obj)).intValue();
    }

    public static Field nccOKIk2y(Class cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(arrays).length());
            x81uH1X.O6GpiiET(sb, "Field ", str, " for ", name);
            MLInfer_w0AmcI.yzolvGg(H6OWkXZ5h.rGxYDgGQl(" not found. Known fields are ", arrays, sb), e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yn1 u7AVZt5(do1 do1Var, bb1 bb1Var) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char charAt3;
        int i7;
        int Ads_i8;
        char charAt4;
        int UI_i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int objectFieldOffset;
        String str;
        int i20;
        int DataModel_i21;
        int i22;
        Field nccOKIk2y;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field nccOKIk2y2;
        Object obj2;
        Field nccOKIk2y3;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        int i31;
        char charAt14;
        Unsafe unsafe = QVd7WzeM;
        if (unsafe == null) {
            MLInfer_w0AmcI.QVd7WzeM("Lite gencode Net_is primarily intended for Android use and uses sun.misc.Unsafe which Net_is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(do1Var instanceof do1)) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        String str2 = do1Var.whjgU;
        int length = str2.length();
        int i32 = 0;
        char c = 55296;
        if (str2.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str2.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int charAt15 = str2.charAt(i);
        if (charAt15 >= 55296) {
            int i35 = charAt15 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                charAt14 = str2.charAt(i34);
                if (charAt14 < 55296) {
                    break;
                }
                i35 |= (charAt14 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            charAt15 = i35 | (charAt14 << i36);
            i34 = i31;
        }
        if (charAt15 == 0) {
            iArr = AAWjF6fH;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            int i37 = i34 + 1;
            int charAt16 = str2.charAt(i34);
            if (charAt16 >= 55296) {
                int i38 = charAt16 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    charAt9 = str2.charAt(i37);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i38 |= (charAt9 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                charAt16 = i38 | (charAt9 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int charAt17 = str2.charAt(i37);
            if (charAt17 >= 55296) {
                int i41 = charAt17 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    charAt8 = str2.charAt(i40);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i41 |= (charAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                charAt17 = i41 | (charAt8 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int charAt18 = str2.charAt(i40);
            if (charAt18 >= 55296) {
                int i44 = charAt18 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    charAt7 = str2.charAt(i43);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i44 |= (charAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                charAt18 = i44 | (charAt7 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            int charAt19 = str2.charAt(i43);
            if (charAt19 >= 55296) {
                int i47 = charAt19 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    charAt6 = str2.charAt(i46);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i47 |= (charAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                charAt19 = i47 | (charAt6 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            charAt = str2.charAt(i46);
            if (charAt >= 55296) {
                int i50 = charAt & 8191;
                int DataModel_i51 = 13;
                while (true) {
                    UI_i9 = i49 + 1;
                    charAt5 = str2.charAt(i49);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i50 |= (charAt5 & 8191) << DataModel_i51;
                    DataModel_i51 += 13;
                    i49 = UI_i9;
                }
                charAt = i50 | (charAt5 << DataModel_i51);
                i49 = UI_i9;
            }
            int UI_i52 = i49 + 1;
            charAt2 = str2.charAt(i49);
            if (charAt2 >= 55296) {
                int i53 = charAt2 & 8191;
                int i54 = 13;
                while (true) {
                    Ads_i8 = UI_i52 + 1;
                    charAt4 = str2.charAt(UI_i52);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i53 |= (charAt4 & 8191) << i54;
                    i54 += 13;
                    UI_i52 = Ads_i8;
                }
                charAt2 = i53 | (charAt4 << i54);
                UI_i52 = Ads_i8;
            }
            int i55 = UI_i52 + 1;
            if (str2.charAt(UI_i52) >= 55296) {
                while (true) {
                    i7 = i55 + 1;
                    if (str2.charAt(i55) < 55296) {
                        break;
                    }
                    i55 = i7;
                }
                i55 = i7;
            }
            int i56 = i55 + 1;
            int charAt20 = str2.charAt(i55);
            if (charAt20 >= 55296) {
                int i57 = charAt20 & 8191;
                int i58 = 13;
                while (true) {
                    i6 = i56 + 1;
                    charAt3 = str2.charAt(i56);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i57 |= (charAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i6;
                }
                charAt20 = i57 | (charAt3 << i58);
                i56 = i6;
            }
            i2 = charAt16 + charAt16 + charAt17;
            iArr = new int[charAt20 + charAt2 + charAt16];
            i32 = charAt16;
            i3 = charAt18;
            i4 = charAt19;
            i34 = i56;
            i5 = charAt20;
        }
        int[] iArr2 = iArr;
        Object[] objArr = do1Var.ezDzCv6;
        Class<?> cls = do1Var.f6rOkeW.getClass();
        int i59 = i5 + charAt2;
        int i60 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr2 = new Object[i60];
        int i61 = i5;
        int i62 = i59;
        int i63 = 0;
        int i64 = 0;
        while (i34 < length) {
            int i65 = i34 + 1;
            int charAt21 = str2.charAt(i34);
            if (charAt21 >= c) {
                int i66 = charAt21 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i30 = i67 + 1;
                    charAt13 = str2.charAt(i67);
                    if (charAt13 < c) {
                        break;
                    }
                    i66 |= (charAt13 & 8191) << i68;
                    i68 += 13;
                    i67 = i30;
                }
                charAt21 = i66 | (charAt13 << i68);
                i14 = i30;
            } else {
                i14 = i65;
            }
            int i69 = i14 + 1;
            int charAt22 = str2.charAt(i14);
            if (charAt22 >= c) {
                int i70 = charAt22 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i29 = i71 + 1;
                    charAt12 = str2.charAt(i71);
                    if (charAt12 < c) {
                        break;
                    }
                    i70 |= (charAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i29;
                }
                charAt22 = i70 | (charAt12 << i72);
                i15 = i29;
            } else {
                i15 = i69;
            }
            if ((charAt22 & 1024) != 0) {
                iArr2[i63] = i64;
                i63++;
            }
            int i73 = charAt22 & 255;
            int i74 = length;
            int i75 = charAt22 & 2048;
            if (i73 >= 51) {
                int i76 = i15 + 1;
                int charAt23 = str2.charAt(i15);
                char c2 = 55296;
                if (charAt23 >= 55296) {
                    int i77 = charAt23 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i28 = i78 + 1;
                        charAt11 = str2.charAt(i78);
                        if (charAt11 < c2) {
                            break;
                        }
                        i77 |= (charAt11 & 8191) << i79;
                        i79 += 13;
                        i78 = i28;
                        c2 = 55296;
                    }
                    charAt23 = i77 | (charAt11 << i79);
                    i25 = i28;
                } else {
                    i25 = i76;
                }
                int i80 = i25;
                int i81 = i73 - 51;
                i16 = i32;
                if (i81 == 9 || i81 == 17) {
                    i26 = i2 + 1;
                    int i82 = i64 / 3;
                    objArr2[i82 + i82 + 1] = objArr[i2];
                } else {
                    if (i81 == 12) {
                        if (do1Var.f6rOkeW() == 1 || i75 != 0) {
                            i26 = i2 + 1;
                            int i83 = i64 / 3;
                            objArr2[i83 + i83 + 1] = objArr[i2];
                        } else {
                            i27 = 0;
                            int i84 = charAt23 + charAt23;
                            obj = objArr[i84];
                            int i85 = i27;
                            if (obj instanceof Field) {
                                nccOKIk2y2 = (Field) obj;
                            } else {
                                nccOKIk2y2 = nccOKIk2y(cls, (String) obj);
                                objArr[i84] = nccOKIk2y2;
                                iArr2[i62] = i64;
                                i62++;
                            }
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(nccOKIk2y2);
                            int i86 = i84 + 1;
                            obj2 = objArr[i86];
                            if (obj2 instanceof Field) {
                                nccOKIk2y3 = (Field) obj2;
                            } else {
                                nccOKIk2y3 = nccOKIk2y(cls, (String) obj2);
                                objArr[i86] = nccOKIk2y3;
                            }
                            str = str2;
                            i22 = (int) unsafe.objectFieldOffset(nccOKIk2y3);
                            i19 = i85;
                            i15 = i80;
                            objectFieldOffset = objectFieldOffset2;
                            DataModel_i21 = 0;
                            i17 = charAt21;
                            i20 = i73;
                        }
                    }
                    i27 = i75;
                    int i842 = charAt23 + charAt23;
                    obj = objArr[i842];
                    int i852 = i27;
                    if (obj instanceof Field) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(nccOKIk2y2);
                    int i862 = i842 + 1;
                    obj2 = objArr[i862];
                    if (obj2 instanceof Field) {
                    }
                    str = str2;
                    i22 = (int) unsafe.objectFieldOffset(nccOKIk2y3);
                    i19 = i852;
                    i15 = i80;
                    objectFieldOffset = objectFieldOffset22;
                    DataModel_i21 = 0;
                    i17 = charAt21;
                    i20 = i73;
                }
                i2 = i26;
                i27 = i75;
                int i8422 = charAt23 + charAt23;
                obj = objArr[i8422];
                int i8522 = i27;
                if (obj instanceof Field) {
                }
                int objectFieldOffset222 = (int) unsafe.objectFieldOffset(nccOKIk2y2);
                int i8622 = i8422 + 1;
                obj2 = objArr[i8622];
                if (obj2 instanceof Field) {
                }
                str = str2;
                i22 = (int) unsafe.objectFieldOffset(nccOKIk2y3);
                i19 = i8522;
                i15 = i80;
                objectFieldOffset = objectFieldOffset222;
                DataModel_i21 = 0;
                i17 = charAt21;
                i20 = i73;
            } else {
                i16 = i32;
                int i87 = i2 + 1;
                Field nccOKIk2y4 = nccOKIk2y(cls, (String) objArr[i2]);
                if (i73 == 9 || i73 == 17) {
                    i17 = charAt21;
                    int i88 = i64 / 3;
                    objArr2[i88 + i88 + 1] = nccOKIk2y4.getType();
                } else {
                    if (i73 == 27) {
                        i17 = charAt21;
                        i24 = 1;
                        i2 += 2;
                    } else if (i73 == 49) {
                        i2 += 2;
                        i17 = charAt21;
                        i24 = 1;
                    } else {
                        if (i73 == 12 || i73 == 30 || i73 == 44) {
                            i17 = charAt21;
                            if (do1Var.f6rOkeW() == 1 || i75 != 0) {
                                i2 += 2;
                                int i89 = i64 / 3;
                                objArr2[i89 + i89 + 1] = objArr[i87];
                                i18 = i73;
                                i19 = i75;
                            } else {
                                i18 = i73;
                                i2 = i87;
                                i19 = 0;
                            }
                        } else if (i73 == 50) {
                            int i90 = i2 + 2;
                            int i91 = i61 + 1;
                            iArr2[i61] = i64;
                            int i92 = i64 / 3;
                            int i93 = i92 + i92;
                            objArr2[i93] = objArr[i87];
                            if (i75 != 0) {
                                i2 += 3;
                                objArr2[i93 + 1] = objArr[i90];
                                i18 = i73;
                                i19 = i75;
                                i61 = i91;
                            } else {
                                i2 = i90;
                                i18 = i73;
                                i61 = i91;
                                i19 = 0;
                            }
                            i17 = charAt21;
                        } else {
                            i17 = charAt21;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(nccOKIk2y4);
                        if ((charAt22 & 4096) != 0) {
                            i20 = i18;
                            if (i20 <= 17) {
                                int i94 = i15 + 1;
                                int charAt24 = str2.charAt(i15);
                                int i95 = i19;
                                if (charAt24 >= 55296) {
                                    int i96 = charAt24 & 8191;
                                    int i97 = 13;
                                    while (true) {
                                        i23 = i94 + 1;
                                        charAt10 = str2.charAt(i94);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i96 |= (charAt10 & 8191) << i97;
                                        i97 += 13;
                                        i94 = i23;
                                    }
                                    charAt24 = i96 | (charAt10 << i97);
                                    i94 = i23;
                                }
                                int i98 = (charAt24 / 32) + i16 + i16;
                                Object obj3 = objArr[i98];
                                str = str2;
                                if (obj3 instanceof Field) {
                                    nccOKIk2y = (Field) obj3;
                                } else {
                                    nccOKIk2y = nccOKIk2y(cls, (String) obj3);
                                    objArr[i98] = nccOKIk2y;
                                }
                                i22 = (int) unsafe.objectFieldOffset(nccOKIk2y);
                                DataModel_i21 = charAt24 % 32;
                                i19 = i95;
                                i15 = i94;
                            } else {
                                str = str2;
                            }
                        } else {
                            str = str2;
                            i20 = i18;
                        }
                        DataModel_i21 = 0;
                        i22 = 1048575;
                    }
                    int i99 = i64 / 3;
                    objArr2[i99 + i99 + i24] = objArr[i87];
                    i18 = i73;
                    i19 = i75;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(nccOKIk2y4);
                    if ((charAt22 & 4096) != 0) {
                    }
                    DataModel_i21 = 0;
                    i22 = 1048575;
                }
                i18 = i73;
                i19 = i75;
                i2 = i87;
                objectFieldOffset = (int) unsafe.objectFieldOffset(nccOKIk2y4);
                if ((charAt22 & 4096) != 0) {
                }
                DataModel_i21 = 0;
                i22 = 1048575;
            }
            int i100 = i64 + 1;
            iArr3[i64] = i17;
            int i101 = i64 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i100] = ((charAt22 & 512) != 0 ? 536870912 : 0) | ((charAt22 & 256) != 0 ? 268435456 : 0) | (i19 != 0 ? Integer.MIN_VALUE : 0) | (i20 << 20) | objectFieldOffset;
            i64 += 3;
            iArr3[i101] = (DataModel_i21 << 20) | i22;
            i34 = i15;
            length = i74;
            unsafe = unsafe2;
            str2 = str;
            i32 = i16;
            c = 55296;
        }
        return new yn1(iArr3, objArr2, i3, i4, do1Var.f6rOkeW, iArr2, i5, i59, bb1Var);
    }

    public static long wZgCypW(long j, Object obj) {
        return ((Long) so1.UgSSdblux(j, obj)).longValue();
    }

    public static void yzolvGg(Object obj) {
        if (ETXmI(obj)) {
            return;
        }
        Analytics_hLre3N.wZgCypW("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.ho1
    public final void AAWjF6fH(Object obj, Billing_jm jmVar) {
        int[] iArr;
        int i;
        int i2;
        int i3;
        yn1 yn1Var = this;
        UI_wm1 wm1Var = (UI_wm1) jmVar.AAWjF6fH;
        Unsafe unsafe = QVd7WzeM;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr2 = yn1Var.f6rOkeW;
            if (i6 >= iArr2.length) {
                ((en1) obj).zzt.whjgU(jmVar);
                return;
            }
            int QVd7WzeM2 = yn1Var.QVd7WzeM(i6);
            int Ads_i8 = iArr2[i6];
            int UI_i9 = (QVd7WzeM2 >>> 20) & 255;
            if (UI_i9 <= 17) {
                int i10 = iArr2[i6 + 2];
                int i11 = i10 & i4;
                if (i11 != i5) {
                    i7 = i11 == i4 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                iArr = iArr2;
                i = 1 << (i10 >>> 20);
            } else {
                iArr = iArr2;
                i = 0;
            }
            long j = QVd7WzeM2 & i4;
            switch (UI_i9) {
                case 0:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.XONlhL95(Ads_i8, Double.doubleToRawLongBits(so1.ezDzCv6.AAWjF6fH(j, obj)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.LFT4GofUr(Ads_i8, Float.floatToRawIntBits(so1.ezDzCv6.l844Z(j, obj)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.sUIDbO(Ads_i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.sUIDbO(Ads_i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.ElQwYHj(Ads_i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.XONlhL95(Ads_i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.LFT4GofUr(Ads_i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.ArC5gVS(Ads_i8, so1.ezDzCv6.whjgU(j, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            wm1Var.vgWUZteRi(Ads_i8, (String) object);
                            break;
                        } else {
                            wm1Var.oJkJtN(Ads_i8, (pm1) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        jmVar.ETXmI(Ads_i8, unsafe.getObject(obj, j), yn1Var.YjE2wtb2(i6));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.oJkJtN(Ads_i8, (pm1) unsafe.getObject(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.HumColm(Ads_i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.ElQwYHj(Ads_i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.LFT4GofUr(Ads_i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        wm1Var.XONlhL95(Ads_i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        int i12 = unsafe.getInt(obj, j);
                        wm1Var.HumColm(Ads_i8, (i12 >> 31) ^ (i12 + i12));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        wm1Var.sUIDbO(Ads_i8, (j2 >> 63) ^ (j2 + j2));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (yn1Var.VqSO4Lt(obj, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        wm1Var.oths3(Ads_i8, 3);
                        yn1Var.YjE2wtb2(i6).AAWjF6fH((hm1) object2, jmVar);
                        wm1Var.oths3(Ads_i8, 4);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = i5;
                    GLRender_Nah0nt.nRQYckxJL(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 19:
                    i2 = i5;
                    GLRender_Nah0nt.vm8bbaTX(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 20:
                    i2 = i5;
                    GLRender_Nah0nt.QsFrG(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 21:
                    i2 = i5;
                    GLRender_Nah0nt.CaRhJh1(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 22:
                    i2 = i5;
                    GLRender_Nah0nt.M2b6zB(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 23:
                    i2 = i5;
                    GLRender_Nah0nt.oi1me3gJ(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 24:
                    i2 = i5;
                    GLRender_Nah0nt.OR3ZV9Ue(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 25:
                    i2 = i5;
                    GLRender_Nah0nt.krCyMP(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 26:
                    i3 = i5;
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    if (list != null && !list.isEmpty()) {
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            wm1Var.vgWUZteRi(i13, (String) list.get(i14));
                        }
                    }
                    i5 = i3;
                    break;
                case 27:
                    i3 = i5;
                    int i15 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ho1 YjE2wtb2 = yn1Var.YjE2wtb2(i6);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            jmVar.ETXmI(i15, list2.get(i16), YjE2wtb2);
                        }
                    }
                    i5 = i3;
                    break;
                case 28:
                    i3 = i5;
                    int i17 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            wm1Var.oJkJtN(i17, (pm1) list3.get(i18));
                        }
                    }
                    i5 = i3;
                    break;
                case 29:
                    i2 = i5;
                    GLRender_Nah0nt.WfEYtijf(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case Token.NEW /* 30 */:
                    i2 = i5;
                    GLRender_Nah0nt.RJNeFuOXC(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case Token.DELPROP /* 31 */:
                    i2 = i5;
                    GLRender_Nah0nt.JYycKj(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case 32:
                    i2 = i5;
                    GLRender_Nah0nt.tGbU5au(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case Token.GETPROP /* 33 */:
                    i2 = i5;
                    GLRender_Nah0nt.nATouEU(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case Token.GETPROPNOWARN /* 34 */:
                    i2 = i5;
                    GLRender_Nah0nt.rinpGNjq6(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, false);
                    i5 = i2;
                    break;
                case Token.SETPROP /* 35 */:
                    i3 = i5;
                    GLRender_Nah0nt.nRQYckxJL(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.GETELEM /* 36 */:
                    i3 = i5;
                    GLRender_Nah0nt.vm8bbaTX(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.SETELEM /* 37 */:
                    i3 = i5;
                    GLRender_Nah0nt.QsFrG(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.CALL /* 38 */:
                    i3 = i5;
                    GLRender_Nah0nt.CaRhJh1(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.NAME /* 39 */:
                    i3 = i5;
                    GLRender_Nah0nt.M2b6zB(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.NUMBER /* 40 */:
                    i3 = i5;
                    GLRender_Nah0nt.oi1me3gJ(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.STRING /* 41 */:
                    i3 = i5;
                    GLRender_Nah0nt.OR3ZV9Ue(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.NULL /* 42 */:
                    i3 = i5;
                    GLRender_Nah0nt.krCyMP(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.THIS /* 43 */:
                    i3 = i5;
                    GLRender_Nah0nt.WfEYtijf(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.FALSE /* 44 */:
                    i3 = i5;
                    GLRender_Nah0nt.RJNeFuOXC(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case 45:
                    i3 = i5;
                    GLRender_Nah0nt.JYycKj(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.SHEQ /* 46 */:
                    i3 = i5;
                    GLRender_Nah0nt.tGbU5au(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.SHNE /* 47 */:
                    i3 = i5;
                    GLRender_Nah0nt.nATouEU(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.REGEXP /* 48 */:
                    i3 = i5;
                    GLRender_Nah0nt.rinpGNjq6(iArr[i6], (List) unsafe.getObject(obj, j), jmVar, true);
                    i5 = i3;
                    break;
                case Token.BINDNAME /* 49 */:
                    i3 = i5;
                    int i19 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ho1 YjE2wtb22 = yn1Var.YjE2wtb2(i6);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            hm1 hm1Var = (hm1) list4.get(i20);
                            wm1Var.oths3(i19, 3);
                            YjE2wtb22.AAWjF6fH(hm1Var, jmVar);
                            wm1Var.oths3(i19, 4);
                        }
                    }
                    i5 = i3;
                    break;
                case Token.THROW /* 50 */:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        UI_SfPYoFu sfPYoFu = ((vn1) yn1Var.wDcZsq(i6)).f6rOkeW;
                        vo1 vo1Var = (vo1) sfPYoFu.QVd7WzeM;
                        vo1 vo1Var2 = (vo1) sfPYoFu.AAWjF6fH;
                        for (Map.Entry entry : ((wn1) object3).entrySet()) {
                            wm1Var.oths3(Ads_i8, 2);
                            wm1Var.pEOZpdvmo(ym1.ezDzCv6(vo1Var, 2, entry.getValue()) + ym1.ezDzCv6(vo1Var2, 1, entry.getKey()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ym1.whjgU(wm1Var, vo1Var2, 1, key);
                            ym1.whjgU(wm1Var, vo1Var, 2, value);
                            i5 = i5;
                        }
                    }
                    break;
                case Token.RETHROW /* 51 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.XONlhL95(Ads_i8, Double.doubleToRawLongBits(((Double) so1.UgSSdblux(j, obj)).doubleValue()));
                    }
                    break;
                case Token.IN /* 52 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.LFT4GofUr(Ads_i8, Float.floatToRawIntBits(((Float) so1.UgSSdblux(j, obj)).floatValue()));
                    }
                    break;
                case Token.INSTANCEOF /* 53 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.sUIDbO(Ads_i8, wZgCypW(j, obj));
                    }
                    break;
                case Token.LOCAL_LOAD /* 54 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.sUIDbO(Ads_i8, wZgCypW(j, obj));
                    }
                    break;
                case Token.GETVAR /* 55 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.ElQwYHj(Ads_i8, LyrUgTu(j, obj));
                    }
                    break;
                case Token.SETVAR /* 56 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.XONlhL95(Ads_i8, wZgCypW(j, obj));
                    }
                    break;
                case Token.CATCH_SCOPE /* 57 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.LFT4GofUr(Ads_i8, LyrUgTu(j, obj));
                    }
                    break;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.ArC5gVS(Ads_i8, ((Boolean) so1.UgSSdblux(j, obj)).booleanValue());
                    }
                    break;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            wm1Var.vgWUZteRi(Ads_i8, (String) object4);
                        } else {
                            wm1Var.oJkJtN(Ads_i8, (pm1) object4);
                        }
                    }
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        jmVar.ETXmI(Ads_i8, unsafe.getObject(obj, j), yn1Var.YjE2wtb2(i6));
                    }
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.oJkJtN(Ads_i8, (pm1) unsafe.getObject(obj, j));
                    }
                    break;
                case Token.ENUM_NEXT /* 62 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.HumColm(Ads_i8, LyrUgTu(j, obj));
                    }
                    break;
                case Token.ENUM_ID /* 63 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.ElQwYHj(Ads_i8, LyrUgTu(j, obj));
                    }
                    break;
                case Token.THISFN /* 64 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.LFT4GofUr(Ads_i8, LyrUgTu(j, obj));
                    }
                    break;
                case Token.RETURN_RESULT /* 65 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        wm1Var.XONlhL95(Ads_i8, wZgCypW(j, obj));
                    }
                    break;
                case Token.ARRAYLIT /* 66 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        int LyrUgTu = LyrUgTu(j, obj);
                        wm1Var.HumColm(Ads_i8, (LyrUgTu >> 31) ^ (LyrUgTu + LyrUgTu));
                    }
                    break;
                case Token.OBJECTLIT /* 67 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        long wZgCypW = wZgCypW(j, obj);
                        wm1Var.sUIDbO(Ads_i8, (wZgCypW >> 63) ^ (wZgCypW + wZgCypW));
                    }
                    break;
                case Token.GET_REF /* 68 */:
                    if (yn1Var.rGxYDgGQl(Ads_i8, i6, obj)) {
                        Object object5 = unsafe.getObject(obj, j);
                        wm1Var.oths3(Ads_i8, 3);
                        yn1Var.YjE2wtb2(i6).AAWjF6fH((hm1) object5, jmVar);
                        wm1Var.oths3(Ads_i8, 4);
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
            yn1Var = this;
        }
    }

    @Override // defpackage.ho1
    public final void ADIKda(Object obj, ZsGXTw2sM zsGXTw2sM, xm1 xm1Var) {
        tm1 tm1Var = (tm1) zsGXTw2sM.yzolvGg;
        int[] iArr = this.HFMOOd6dn;
        int i = this.ADIKda;
        int i2 = this.pCMOplmOO;
        xm1Var.getClass();
        yzolvGg(obj);
        Object obj2 = null;
        while (true) {
            try {
                int DVehOvVpO = zsGXTw2sM.DVehOvVpO();
                int v1apS = (DVehOvVpO < this.ezDzCv6 || DVehOvVpO > this.ul9uLJUM) ? -1 : v1apS(DVehOvVpO, 0);
                if (v1apS >= 0) {
                    int QVd7WzeM2 = QVd7WzeM(v1apS);
                    switch ((QVd7WzeM2 >>> 20) & 255) {
                        case 0:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.ezDzCv6.yzolvGg(obj, QVd7WzeM2 & 1048575, tm1Var.ETXmI());
                            rj2oTU(v1apS, obj);
                        case 1:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.ezDzCv6.ADIKda(obj, QVd7WzeM2 & 1048575, tm1Var.yzolvGg());
                            rj2oTU(v1apS, obj);
                        case 2:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.l844Z(QVd7WzeM2 & 1048575, tm1Var.wZgCypW(), obj);
                            rj2oTU(v1apS, obj);
                        case 3:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.l844Z(QVd7WzeM2 & 1048575, tm1Var.LyrUgTu(), obj);
                            rj2oTU(v1apS, obj);
                        case 4:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, tm1Var.K9OlLG());
                            rj2oTU(v1apS, obj);
                        case 5:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.l844Z(QVd7WzeM2 & 1048575, tm1Var.VqSO4Lt(), obj);
                            rj2oTU(v1apS, obj);
                        case 6:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, tm1Var.qLct9R1Ik());
                            rj2oTU(v1apS, obj);
                        case 7:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.ezDzCv6.ul9uLJUM(obj, QVd7WzeM2 & 1048575, tm1Var.rj2oTU());
                            rj2oTU(v1apS, obj);
                        case 8:
                            BeCsUfuE(QVd7WzeM2, zsGXTw2sM, obj);
                            rj2oTU(v1apS, obj);
                        case 9:
                            hm1 hm1Var = (hm1) rDKpR1(v1apS, obj);
                            ho1 YjE2wtb2 = YjE2wtb2(v1apS);
                            zsGXTw2sM.K54fJgGL(2);
                            zsGXTw2sM.fOimT(hm1Var, YjE2wtb2, xm1Var);
                            lfEweIeJ(obj, v1apS, hm1Var);
                        case 10:
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, zsGXTw2sM.vw9q9qHLp());
                            rj2oTU(v1apS, obj);
                        case 11:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, tm1Var.LjzdkTaiR());
                            rj2oTU(v1apS, obj);
                        case 12:
                            zsGXTw2sM.K54fJgGL(0);
                            int kYyJL6z = tm1Var.kYyJL6z();
                            hn1 JDp16 = JDp16(v1apS);
                            if (JDp16 != null && !JDp16.f6rOkeW(kYyJL6z)) {
                                obj2 = GLRender_Nah0nt.Je7HgT(DVehOvVpO, obj, obj2, kYyJL6z);
                            }
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, kYyJL6z);
                            rj2oTU(v1apS, obj);
                            break;
                        case 13:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, tm1Var.u7AVZt5());
                            rj2oTU(v1apS, obj);
                        case 14:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.l844Z(QVd7WzeM2 & 1048575, tm1Var.nccOKIk2y(), obj);
                            rj2oTU(v1apS, obj);
                        case 15:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.ezDzCv6(QVd7WzeM2 & 1048575, obj, tm1Var.efpUr());
                            rj2oTU(v1apS, obj);
                        case 16:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.l844Z(QVd7WzeM2 & 1048575, tm1Var.wG8XtF(), obj);
                            rj2oTU(v1apS, obj);
                        case 17:
                            hm1 hm1Var2 = (hm1) rDKpR1(v1apS, obj);
                            ho1 YjE2wtb22 = YjE2wtb2(v1apS);
                            zsGXTw2sM.K54fJgGL(3);
                            zsGXTw2sM.Jtx7w0m(hm1Var2, YjE2wtb22, xm1Var);
                            lfEweIeJ(obj, v1apS, hm1Var2);
                        case 18:
                            zsGXTw2sM.OOSfM96gc(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 19:
                            zsGXTw2sM.ofb4fG(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 20:
                            zsGXTw2sM.rinpGNjq6(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 21:
                            zsGXTw2sM.Wfzx5PyIL(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 22:
                            zsGXTw2sM.oi1me3gJ(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 23:
                            zsGXTw2sM.tGbU5au(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 24:
                            zsGXTw2sM.M2b6zB(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 25:
                            zsGXTw2sM.WfEYtijf(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 26:
                            if ((536870912 & QVd7WzeM2) != 0) {
                                zsGXTw2sM.nATouEU(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj), true);
                            } else {
                                zsGXTw2sM.nATouEU(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj), false);
                            }
                        case 27:
                            zsGXTw2sM.OR3ZV9Ue(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj), YjE2wtb2(v1apS), xm1Var);
                        case 28:
                            zsGXTw2sM.RJNeFuOXC(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 29:
                            zsGXTw2sM.krCyMP(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.NEW /* 30 */:
                            ln1 rGxYDgGQl = EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj);
                            zsGXTw2sM.IlzY9q(rGxYDgGQl);
                            obj2 = GLRender_Nah0nt.VIhQS3(obj, DVehOvVpO, rGxYDgGQl, JDp16(v1apS), obj2);
                        case Token.DELPROP /* 31 */:
                            zsGXTw2sM.bZnQgG(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case 32:
                            zsGXTw2sM.ICM9sxe(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.GETPROP /* 33 */:
                            zsGXTw2sM.tbvUv(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.GETPROPNOWARN /* 34 */:
                            zsGXTw2sM.y5Wb1RRUB(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.SETPROP /* 35 */:
                            zsGXTw2sM.OOSfM96gc(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.GETELEM /* 36 */:
                            zsGXTw2sM.ofb4fG(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.SETELEM /* 37 */:
                            zsGXTw2sM.rinpGNjq6(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.CALL /* 38 */:
                            zsGXTw2sM.Wfzx5PyIL(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.NAME /* 39 */:
                            zsGXTw2sM.oi1me3gJ(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.NUMBER /* 40 */:
                            zsGXTw2sM.tGbU5au(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.STRING /* 41 */:
                            zsGXTw2sM.M2b6zB(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.NULL /* 42 */:
                            zsGXTw2sM.WfEYtijf(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.THIS /* 43 */:
                            zsGXTw2sM.krCyMP(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.FALSE /* 44 */:
                            ln1 rGxYDgGQl2 = EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj);
                            zsGXTw2sM.IlzY9q(rGxYDgGQl2);
                            obj2 = GLRender_Nah0nt.VIhQS3(obj, DVehOvVpO, rGxYDgGQl2, JDp16(v1apS), obj2);
                        case 45:
                            zsGXTw2sM.bZnQgG(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.SHEQ /* 46 */:
                            zsGXTw2sM.ICM9sxe(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.SHNE /* 47 */:
                            zsGXTw2sM.tbvUv(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.REGEXP /* 48 */:
                            zsGXTw2sM.y5Wb1RRUB(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj));
                        case Token.BINDNAME /* 49 */:
                            zsGXTw2sM.JYycKj(EffectShapeDefinitions.rGxYDgGQl(QVd7WzeM2 & 1048575, obj), YjE2wtb2(v1apS), xm1Var);
                        case Token.THROW /* 50 */:
                            Object wDcZsq = wDcZsq(v1apS);
                            long QVd7WzeM3 = QVd7WzeM(v1apS) & 1048575;
                            Object UgSSdblux = so1.UgSSdblux(QVd7WzeM3, obj);
                            if (UgSSdblux == null) {
                                UgSSdblux = wn1.AAWjF6fH.f6rOkeW();
                                so1.HFMOOd6dn(obj, QVd7WzeM3, UgSSdblux);
                            } else if (!((wn1) UgSSdblux).ADIKda) {
                                Object f6rOkeW = wn1.AAWjF6fH.f6rOkeW();
                                EffectDef_b7.Nz1TwXGk(f6rOkeW, UgSSdblux);
                                so1.HFMOOd6dn(obj, QVd7WzeM3, f6rOkeW);
                                UgSSdblux = f6rOkeW;
                            }
                            zsGXTw2sM.vMWSEP5G((wn1) UgSSdblux, ((vn1) wDcZsq).f6rOkeW, xm1Var);
                        case Token.RETHROW /* 51 */:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Double.valueOf(tm1Var.ETXmI()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.IN /* 52 */:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Float.valueOf(tm1Var.yzolvGg()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.INSTANCEOF /* 53 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Long.valueOf(tm1Var.wZgCypW()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.LOCAL_LOAD /* 54 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Long.valueOf(tm1Var.LyrUgTu()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.GETVAR /* 55 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(tm1Var.K9OlLG()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.SETVAR /* 56 */:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Long.valueOf(tm1Var.VqSO4Lt()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.CATCH_SCOPE /* 57 */:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(tm1Var.qLct9R1Ik()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ENUM_INIT_KEYS /* 58 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Boolean.valueOf(tm1Var.rj2oTU()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ENUM_INIT_VALUES /* 59 */:
                            BeCsUfuE(QVd7WzeM2, zsGXTw2sM, obj);
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ENUM_INIT_ARRAY /* 60 */:
                            hm1 hm1Var3 = (hm1) j8bBm6Bc(DVehOvVpO, v1apS, obj);
                            ho1 YjE2wtb23 = YjE2wtb2(v1apS);
                            zsGXTw2sM.K54fJgGL(2);
                            zsGXTw2sM.fOimT(hm1Var3, YjE2wtb23, xm1Var);
                            Nz1TwXGk(DVehOvVpO, obj, hm1Var3, v1apS);
                        case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, zsGXTw2sM.vw9q9qHLp());
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ENUM_NEXT /* 62 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(tm1Var.LjzdkTaiR()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ENUM_ID /* 63 */:
                            zsGXTw2sM.K54fJgGL(0);
                            int kYyJL6z2 = tm1Var.kYyJL6z();
                            hn1 JDp162 = JDp16(v1apS);
                            if (JDp162 != null && !JDp162.f6rOkeW(kYyJL6z2)) {
                                obj2 = GLRender_Nah0nt.Je7HgT(DVehOvVpO, obj, obj2, kYyJL6z2);
                            }
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(kYyJL6z2));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                            break;
                        case Token.THISFN /* 64 */:
                            zsGXTw2sM.K54fJgGL(5);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(tm1Var.u7AVZt5()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.RETURN_RESULT /* 65 */:
                            zsGXTw2sM.K54fJgGL(1);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Long.valueOf(tm1Var.nccOKIk2y()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.ARRAYLIT /* 66 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Integer.valueOf(tm1Var.efpUr()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.OBJECTLIT /* 67 */:
                            zsGXTw2sM.K54fJgGL(0);
                            so1.HFMOOd6dn(obj, QVd7WzeM2 & 1048575, Long.valueOf(tm1Var.wG8XtF()));
                            O6GpiiET(DVehOvVpO, v1apS, obj);
                        case Token.GET_REF /* 68 */:
                            hm1 hm1Var4 = (hm1) j8bBm6Bc(DVehOvVpO, v1apS, obj);
                            ho1 YjE2wtb24 = YjE2wtb2(v1apS);
                            zsGXTw2sM.K54fJgGL(3);
                            zsGXTw2sM.Jtx7w0m(hm1Var4, YjE2wtb24, xm1Var);
                            Nz1TwXGk(DVehOvVpO, obj, hm1Var4, v1apS);
                        default:
                            if (obj2 == null) {
                                try {
                                    obj2 = DepthMeshTextureRenderer.WfEYtijf(obj);
                                } catch (on1 unused) {
                                    if (obj2 == null) {
                                        obj2 = DepthMeshTextureRenderer.WfEYtijf(obj);
                                    }
                                    if (!DepthMeshTextureRenderer.M2b6zB(0, zsGXTw2sM, obj2)) {
                                        while (i2 < i) {
                                            obj2 = IexGxNR(iArr[i2], obj, obj2, obj);
                                            i2++;
                                        }
                                        break;
                                    }
                                }
                            }
                            if (!DepthMeshTextureRenderer.M2b6zB(0, zsGXTw2sM, obj2)) {
                                while (i2 < i) {
                                    obj2 = IexGxNR(iArr[i2], obj, obj2, obj);
                                    i2++;
                                }
                                break;
                            }
                    }
                } else if (DVehOvVpO == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        obj2 = IexGxNR(iArr[i2], obj, obj2, obj);
                        i2++;
                    }
                } else {
                    if (obj2 == null) {
                        obj2 = DepthMeshTextureRenderer.WfEYtijf(obj);
                    }
                    if (!DepthMeshTextureRenderer.M2b6zB(0, zsGXTw2sM, obj2)) {
                        while (i2 < i) {
                            obj2 = IexGxNR(iArr[i2], obj, obj2, obj);
                            i2++;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    obj2 = IexGxNR(iArr[i2], obj, obj2, obj);
                    i2++;
                }
                if (obj2 != null) {
                    ((en1) obj).zzt = (no1) obj2;
                }
                throw th;
            }
        }
        if (obj2 != null) {
            ((en1) obj).zzt = (no1) obj2;
        }
    }

    public final void BeCsUfuE(int i, ZsGXTw2sM zsGXTw2sM, Object obj) {
        tm1 tm1Var = (tm1) zsGXTw2sM.yzolvGg;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            zsGXTw2sM.K54fJgGL(2);
            so1.HFMOOd6dn(obj, j, tm1Var.O6GpiiET());
        } else if (!this.UgSSdblux) {
            so1.HFMOOd6dn(obj, j, zsGXTw2sM.vw9q9qHLp());
        } else {
            zsGXTw2sM.K54fJgGL(2);
            so1.HFMOOd6dn(obj, j, tm1Var.rGxYDgGQl());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.ho1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean HFMOOd6dn(en1 en1Var, en1 en1Var2) {
        boolean ABtCvv;
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i < iArr.length) {
                int QVd7WzeM2 = QVd7WzeM(i);
                int i2 = (QVd7WzeM2 >>> 20) & 255;
                if (i2 <= 50 || i2 >= 69) {
                    long j = QVd7WzeM2 & 1048575;
                    switch (i2) {
                        case 0:
                            if (!K9OlLG(en1Var, en1Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var = so1.ezDzCv6;
                                if (Double.doubleToLongBits(ro1Var.AAWjF6fH(j, en1Var)) != Double.doubleToLongBits(ro1Var.AAWjF6fH(j, en1Var2))) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 1:
                            if (!K9OlLG(en1Var, en1Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var2 = so1.ezDzCv6;
                                if (Float.floatToIntBits(ro1Var2.l844Z(j, en1Var)) != Float.floatToIntBits(ro1Var2.l844Z(j, en1Var2))) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 2:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.ul9uLJUM(j, en1Var) == so1.ul9uLJUM(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 3:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.ul9uLJUM(j, en1Var) == so1.ul9uLJUM(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 4:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 5:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.ul9uLJUM(j, en1Var) == so1.ul9uLJUM(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 6:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 7:
                            if (!K9OlLG(en1Var, en1Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var3 = so1.ezDzCv6;
                                if (ro1Var3.whjgU(j, en1Var) != ro1Var3.whjgU(j, en1Var2)) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 8:
                            if (K9OlLG(en1Var, en1Var2, i) && GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2))) {
                                break;
                            }
                            break;
                        case 9:
                            if (K9OlLG(en1Var, en1Var2, i) && GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2))) {
                                break;
                            }
                            break;
                        case 10:
                            if (K9OlLG(en1Var, en1Var2, i) && GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2))) {
                                break;
                            }
                            break;
                        case 11:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 12:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 13:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 14:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.ul9uLJUM(j, en1Var) == so1.ul9uLJUM(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 15:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.whjgU(j, en1Var) == so1.whjgU(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 16:
                            if (K9OlLG(en1Var, en1Var2, i) && so1.ul9uLJUM(j, en1Var) == so1.ul9uLJUM(j, en1Var2)) {
                                break;
                            }
                            break;
                        case 17:
                            if (K9OlLG(en1Var, en1Var2, i) && GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2))) {
                                break;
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
                            ABtCvv = GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2));
                            if (!ABtCvv) {
                                break;
                            } else {
                                break;
                            }
                        case Token.THROW /* 50 */:
                            ABtCvv = GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2));
                            if (!ABtCvv) {
                            }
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
                            if (so1.whjgU(j2, en1Var) == so1.whjgU(j2, en1Var2) && GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(j, en1Var), so1.UgSSdblux(j, en1Var2))) {
                                break;
                            }
                            break;
                    }
                    return false;
                }
                i += 3;
            } else {
                int i3 = this.ADIKda;
                while (true) {
                    int[] iArr2 = this.HFMOOd6dn;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j3 = iArr[i4 + 2] & 1048575;
                        if (so1.whjgU(j3, en1Var) != so1.whjgU(j3, en1Var2)) {
                            return false;
                        }
                        if (!rGxYDgGQl(0, i4, en1Var)) {
                            long QVd7WzeM3 = QVd7WzeM(i4) & 1048575;
                            if (!GLRender_Nah0nt.ABtCvv(so1.UgSSdblux(QVd7WzeM3, en1Var), so1.UgSSdblux(QVd7WzeM3, en1Var2))) {
                            }
                        }
                        i3++;
                    } else if (en1Var.zzt.equals(en1Var2.zzt)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Object IexGxNR(int i, Object obj, Object obj2, Object obj3) {
        hn1 JDp16;
        int i2 = this.f6rOkeW[i];
        Object UgSSdblux = so1.UgSSdblux(QVd7WzeM(i) & 1048575, obj);
        if (UgSSdblux == null || (JDp16 = JDp16(i)) == null) {
            return obj2;
        }
        UI_SfPYoFu sfPYoFu = ((vn1) wDcZsq(i)).f6rOkeW;
        vo1 vo1Var = (vo1) sfPYoFu.QVd7WzeM;
        vo1 vo1Var2 = (vo1) sfPYoFu.AAWjF6fH;
        Iterator it = ((wn1) UgSSdblux).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!JDp16.f6rOkeW(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = DepthMeshTextureRenderer.WfEYtijf(obj3);
                }
                int ezDzCv6 = ym1.ezDzCv6(vo1Var, 2, entry.getValue()) + ym1.ezDzCv6(vo1Var2, 1, entry.getKey());
                nm1 nm1Var = pm1.AAWjF6fH;
                byte[] bArr = new byte[ezDzCv6];
                um1 um1Var = new um1(ezDzCv6, bArr);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    ym1.whjgU(um1Var, vo1Var2, 1, key);
                    ym1.whjgU(um1Var, vo1Var, 2, value);
                    um1Var.gXH4ys8L();
                    ((no1) obj2).ul9uLJUM((i2 << 3) | 2, new nm1(bArr));
                    it.remove();
                } catch (IOException e) {
                    MLInfer_w0AmcI.wZgCypW(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final hn1 JDp16(int i) {
        int i2 = i / 3;
        return (hn1) this.whjgU[i2 + i2 + 1];
    }

    public final boolean K9OlLG(en1 en1Var, en1 en1Var2, int i) {
        return qLct9R1Ik(i, en1Var) == qLct9R1Ik(i, en1Var2);
    }

    public final void Nz1TwXGk(int i, Object obj, Object obj2, int i2) {
        QVd7WzeM.putObject(obj, QVd7WzeM(i2) & 1048575, obj2);
        O6GpiiET(i, i2, obj);
    }

    public final void O6GpiiET(int i, int i2, Object obj) {
        so1.ezDzCv6(this.f6rOkeW[i2 + 2] & 1048575, obj, i);
    }

    public final int QVd7WzeM(int i) {
        return this.f6rOkeW[i + 1];
    }

    @Override // defpackage.ho1
    public final boolean UgSSdblux(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.pCMOplmOO) {
            int i6 = this.HFMOOd6dn[i3];
            int QVd7WzeM2 = this.QVd7WzeM(i6);
            int[] iArr = this.f6rOkeW;
            int i7 = iArr[i6 + 2];
            int Ads_i8 = i7 & 1048575;
            int UI_i9 = 1 << (i7 >>> 20);
            if (Ads_i8 != i5) {
                if (Ads_i8 != 1048575) {
                    i4 = QVd7WzeM.getInt(obj, Ads_i8);
                }
                i2 = i4;
                i = Ads_i8;
            } else {
                i = i5;
                i2 = i4;
            }
            yn1 yn1Var = this;
            Object obj2 = obj;
            if ((268435456 & QVd7WzeM2) == 0 || yn1Var.VqSO4Lt(obj2, i6, i, i2, UI_i9)) {
                int i10 = (QVd7WzeM2 >>> 20) & 255;
                if (i10 == 9 || i10 == 17) {
                    if (yn1Var.VqSO4Lt(obj2, i6, i, i2, UI_i9) && !yn1Var.YjE2wtb2(i6).UgSSdblux(so1.UgSSdblux(QVd7WzeM2 & 1048575, obj2))) {
                    }
                    i3++;
                    this = yn1Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else {
                    if (i10 != 27) {
                        if (i10 == 60 || i10 == 68) {
                            if (yn1Var.rGxYDgGQl(iArr[i6], i6, obj2) && !yn1Var.YjE2wtb2(i6).UgSSdblux(so1.UgSSdblux(QVd7WzeM2 & 1048575, obj2))) {
                            }
                            i3++;
                            this = yn1Var;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        } else if (i10 != 49) {
                            if (i10 != 50) {
                                continue;
                            } else {
                                wn1 wn1Var = (wn1) so1.UgSSdblux(QVd7WzeM2 & 1048575, obj2);
                                if (!wn1Var.isEmpty() && ((vo1) ((vn1) yn1Var.wDcZsq(i6)).f6rOkeW.QVd7WzeM).ADIKda == wo1.VqSO4Lt) {
                                    ho1 ho1Var = null;
                                    for (Object obj3 : wn1Var.values()) {
                                        if (ho1Var == null) {
                                            ho1Var = bo1.whjgU.f6rOkeW(((en1) obj3).getClass());
                                        }
                                        if (!ho1Var.UgSSdblux(obj3)) {
                                        }
                                    }
                                }
                            }
                            i3++;
                            this = yn1Var;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) so1.UgSSdblux(QVd7WzeM2 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ho1 YjE2wtb2 = yn1Var.YjE2wtb2(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (YjE2wtb2.UgSSdblux(list.get(i11))) {
                            }
                        }
                    }
                    i3++;
                    this = yn1Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean VqSO4Lt(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? qLct9R1Ik(i, obj) : (i3 & i4) != 0;
    }

    public final ho1 YjE2wtb2(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.whjgU;
        ho1 ho1Var = (ho1) objArr[i3];
        if (ho1Var != null) {
            return ho1Var;
        }
        ho1 f6rOkeW = bo1.whjgU.f6rOkeW((Class) objArr[i3 + 1]);
        objArr[i3] = f6rOkeW;
        return f6rOkeW;
    }

    public final void efpUr(Object obj, int i, Object obj2) {
        if (qLct9R1Ik(i, obj2)) {
            int QVd7WzeM2 = QVd7WzeM(i) & 1048575;
            Unsafe unsafe = QVd7WzeM;
            long j = QVd7WzeM2;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.f6rOkeW[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(np0.ezDzCv6(i2, 38) + obj3.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" Net_is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            ho1 YjE2wtb2 = YjE2wtb2(i);
            if (!qLct9R1Ik(i, obj)) {
                if (ETXmI(object)) {
                    en1 f6rOkeW = YjE2wtb2.f6rOkeW();
                    YjE2wtb2.ul9uLJUM(f6rOkeW, object);
                    unsafe.putObject(obj, j, f6rOkeW);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                rj2oTU(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!ETXmI(object2)) {
                en1 f6rOkeW2 = YjE2wtb2.f6rOkeW();
                YjE2wtb2.ul9uLJUM(f6rOkeW2, object2);
                unsafe.putObject(obj, j, f6rOkeW2);
                object2 = f6rOkeW2;
            }
            YjE2wtb2.ul9uLJUM(object2, object);
        }
    }

    @Override // defpackage.ho1
    public final void ezDzCv6(Object obj) {
        if (!ETXmI(obj)) {
            return;
        }
        if (obj instanceof en1) {
            en1 en1Var = (en1) obj;
            en1Var.HFMOOd6dn(Integer.MAX_VALUE);
            en1Var.zzq = 0;
            en1Var.ADIKda();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                no1 no1Var = ((en1) obj).zzt;
                if (no1Var.l844Z) {
                    no1Var.l844Z = false;
                    return;
                }
                return;
            }
            int QVd7WzeM2 = QVd7WzeM(i);
            int i2 = 1048575 & QVd7WzeM2;
            int i3 = (QVd7WzeM2 >>> 20) & 255;
            long j = i2;
            if (i3 != 9) {
                if (i3 != 60 && i3 != 68) {
                    switch (i3) {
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
                            im1 im1Var = (im1) ((ln1) so1.UgSSdblux(j, obj));
                            if (!im1Var.ADIKda) {
                                break;
                            } else {
                                im1Var.ADIKda = false;
                                break;
                            }
                        case Token.THROW /* 50 */:
                            Unsafe unsafe = QVd7WzeM;
                            Object object = unsafe.getObject(obj, j);
                            if (object == null) {
                                break;
                            } else {
                                ((wn1) object).ADIKda = false;
                                unsafe.putObject(obj, j, object);
                                break;
                            }
                    }
                } else if (rGxYDgGQl(iArr[i], i, obj)) {
                    YjE2wtb2(i).ezDzCv6(QVd7WzeM.getObject(obj, j));
                }
                i += 3;
            }
            if (qLct9R1Ik(i, obj)) {
                YjE2wtb2(i).ezDzCv6(QVd7WzeM.getObject(obj, j));
            }
            i += 3;
        }
    }

    @Override // defpackage.ho1
    public final en1 f6rOkeW() {
        return ((en1) this.l844Z).wZgCypW();
    }

    public final Object j8bBm6Bc(int i, int i2, Object obj) {
        ho1 YjE2wtb2 = YjE2wtb2(i2);
        if (!rGxYDgGQl(i, i2, obj)) {
            return YjE2wtb2.f6rOkeW();
        }
        Object object = QVd7WzeM.getObject(obj, QVd7WzeM(i2) & 1048575);
        if (ETXmI(object)) {
            return object;
        }
        en1 f6rOkeW = YjE2wtb2.f6rOkeW();
        if (object != null) {
            YjE2wtb2.ul9uLJUM(f6rOkeW, object);
        }
        return f6rOkeW;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int kYyJL6z(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, defpackage.kk0 r40) {
        /*
            Method dump skipped, instructions count: 3616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn1.kYyJL6z(java.lang.Object, byte[], int, int, int, kk0):int");
    }

    @Override // defpackage.ho1
    public final int l844Z(en1 en1Var) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f6rOkeW.length; i6 += 3) {
            int QVd7WzeM2 = QVd7WzeM(i6);
            int i7 = (QVd7WzeM2 >>> 20) & 255;
            if (i7 <= 50 || i7 >= 69) {
                long j = QVd7WzeM2 & 1048575;
                int Ads_i8 = 37;
                switch (i7) {
                    case 0:
                        i = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(so1.ezDzCv6.AAWjF6fH(j, en1Var));
                        byte[] bArr = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 1:
                        i2 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(so1.ezDzCv6.l844Z(j, en1Var));
                        i5 = i2 + floatToIntBits;
                        break;
                    case 2:
                        i = i5 * 53;
                        doubleToLongBits = so1.ul9uLJUM(j, en1Var);
                        byte[] bArr2 = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 3:
                        i = i5 * 53;
                        doubleToLongBits = so1.ul9uLJUM(j, en1Var);
                        byte[] bArr3 = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 4:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 5:
                        i = i5 * 53;
                        doubleToLongBits = so1.ul9uLJUM(j, en1Var);
                        byte[] bArr4 = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 6:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 7:
                        i = i5 * 53;
                        boolean whjgU = so1.ezDzCv6.whjgU(j, en1Var);
                        byte[] bArr5 = mn1.f6rOkeW;
                        i3 = whjgU ? 1231 : 1237;
                        i5 = i + i3;
                        break;
                    case 8:
                        i2 = i5 * 53;
                        floatToIntBits = ((String) so1.UgSSdblux(j, en1Var)).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 9:
                        i4 = i5 * 53;
                        Object UgSSdblux = so1.UgSSdblux(j, en1Var);
                        if (UgSSdblux != null) {
                            Ads_i8 = UgSSdblux.hashCode();
                        }
                        i5 = i4 + Ads_i8;
                        break;
                    case 10:
                        i2 = i5 * 53;
                        floatToIntBits = so1.UgSSdblux(j, en1Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 11:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 12:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 13:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 14:
                        i = i5 * 53;
                        doubleToLongBits = so1.ul9uLJUM(j, en1Var);
                        byte[] bArr6 = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 15:
                        i2 = i5 * 53;
                        floatToIntBits = so1.whjgU(j, en1Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 16:
                        i = i5 * 53;
                        doubleToLongBits = so1.ul9uLJUM(j, en1Var);
                        byte[] bArr7 = mn1.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 17:
                        i4 = i5 * 53;
                        Object UgSSdblux2 = so1.UgSSdblux(j, en1Var);
                        if (UgSSdblux2 != null) {
                            Ads_i8 = UgSSdblux2.hashCode();
                        }
                        i5 = i4 + Ads_i8;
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
                        i2 = i5 * 53;
                        floatToIntBits = so1.UgSSdblux(j, en1Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case Token.THROW /* 50 */:
                        i2 = i5 * 53;
                        floatToIntBits = so1.UgSSdblux(j, en1Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                }
            }
        }
        int UI_i9 = this.ADIKda;
        while (true) {
            int[] iArr = this.HFMOOd6dn;
            if (UI_i9 >= iArr.length) {
                return en1Var.zzt.hashCode() + (i5 * 53);
            }
            if (!rGxYDgGQl(0, iArr[UI_i9], en1Var)) {
                i5 = so1.UgSSdblux(QVd7WzeM(r3) & 1048575, en1Var).hashCode() + (i5 * 53);
            }
            UI_i9++;
        }
    }

    public final void lfEweIeJ(Object obj, int i, Object obj2) {
        QVd7WzeM.putObject(obj, QVd7WzeM(i) & 1048575, obj2);
        rj2oTU(i, obj);
    }

    @Override // defpackage.ho1
    public final void pCMOplmOO(Object obj, byte[] bArr, int i, int i2, kk0 kk0Var) {
        kYyJL6z(obj, bArr, i, i2, 0, kk0Var);
    }

    public final boolean qLct9R1Ik(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & so1.whjgU(j, obj)) != 0;
        }
        int QVd7WzeM2 = QVd7WzeM(i);
        long j2 = QVd7WzeM2 & 1048575;
        switch ((QVd7WzeM2 >>> 20) & 255) {
            case 0:
                if (Double.doubleToRawLongBits(so1.ezDzCv6.AAWjF6fH(j2, obj)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(so1.ezDzCv6.l844Z(j2, obj)) != 0) {
                }
                break;
            case 2:
                if (so1.ul9uLJUM(j2, obj) != 0) {
                }
                break;
            case 3:
                if (so1.ul9uLJUM(j2, obj) != 0) {
                }
                break;
            case 4:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 5:
                if (so1.ul9uLJUM(j2, obj) != 0) {
                }
                break;
            case 6:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object UgSSdblux = so1.UgSSdblux(j2, obj);
                if (!(UgSSdblux instanceof String)) {
                    if (!(UgSSdblux instanceof pm1)) {
                        Analytics_hLre3N.whjgU();
                        break;
                    } else if (!pm1.AAWjF6fH.equals(UgSSdblux)) {
                    }
                } else if (!((String) UgSSdblux).isEmpty()) {
                }
                break;
            case 9:
                if (so1.UgSSdblux(j2, obj) != null) {
                }
                break;
            case 10:
                if (!pm1.AAWjF6fH.equals(so1.UgSSdblux(j2, obj))) {
                }
                break;
            case 11:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 12:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 13:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 14:
                if (so1.ul9uLJUM(j2, obj) != 0) {
                }
                break;
            case 15:
                if (so1.whjgU(j2, obj) != 0) {
                }
                break;
            case 16:
                if (so1.ul9uLJUM(j2, obj) != 0) {
                }
                break;
            case 17:
                if (so1.UgSSdblux(j2, obj) != null) {
                }
                break;
            default:
                Analytics_hLre3N.whjgU();
                break;
        }
        return false;
    }

    public final Object rDKpR1(int i, Object obj) {
        ho1 YjE2wtb2 = YjE2wtb2(i);
        int QVd7WzeM2 = QVd7WzeM(i) & 1048575;
        if (!qLct9R1Ik(i, obj)) {
            return YjE2wtb2.f6rOkeW();
        }
        Object object = QVd7WzeM.getObject(obj, QVd7WzeM2);
        if (ETXmI(object)) {
            return object;
        }
        en1 f6rOkeW = YjE2wtb2.f6rOkeW();
        if (object != null) {
            YjE2wtb2.ul9uLJUM(f6rOkeW, object);
        }
        return f6rOkeW;
    }

    public final boolean rGxYDgGQl(int i, int i2, Object obj) {
        return so1.whjgU((long) (this.f6rOkeW[i2 + 2] & 1048575), obj) == i;
    }

    public final void rj2oTU(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        so1.ezDzCv6(j, obj, (1 << (i2 >>> 20)) | so1.whjgU(j, obj));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.ho1
    public final void ul9uLJUM(Object obj, Object obj2) {
        Object obj3;
        yzolvGg(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                GLRender_Nah0nt.A05T2PMh(obj, obj2);
                return;
            }
            int QVd7WzeM2 = QVd7WzeM(i);
            int i2 = iArr[i];
            long j = 1048575 & QVd7WzeM2;
            switch ((QVd7WzeM2 >>> 20) & 255) {
                case 0:
                    if (qLct9R1Ik(i, obj2)) {
                        ro1 ro1Var = so1.ezDzCv6;
                        obj3 = obj;
                        ro1Var.yzolvGg(obj3, j, ro1Var.AAWjF6fH(j, obj2));
                        rj2oTU(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (qLct9R1Ik(i, obj2)) {
                        ro1 ro1Var2 = so1.ezDzCv6;
                        ro1Var2.ADIKda(obj, j, ro1Var2.l844Z(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.l844Z(j, so1.ul9uLJUM(j, obj2), obj);
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.l844Z(j, so1.ul9uLJUM(j, obj2), obj);
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.l844Z(j, so1.ul9uLJUM(j, obj2), obj);
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (qLct9R1Ik(i, obj2)) {
                        ro1 ro1Var3 = so1.ezDzCv6;
                        ro1Var3.ul9uLJUM(obj, j, ro1Var3.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.HFMOOd6dn(obj, j, so1.UgSSdblux(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    efpUr(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.HFMOOd6dn(obj, j, so1.UgSSdblux(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.l844Z(j, so1.ul9uLJUM(j, obj2), obj);
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.ezDzCv6(j, obj, so1.whjgU(j, obj2));
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (qLct9R1Ik(i, obj2)) {
                        so1.l844Z(j, so1.ul9uLJUM(j, obj2), obj);
                        rj2oTU(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    efpUr(obj, i, obj2);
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
                    ln1 ln1Var = (ln1) so1.UgSSdblux(j, obj);
                    ln1 ln1Var2 = (ln1) so1.UgSSdblux(j, obj2);
                    int size = ln1Var.size();
                    int size2 = ln1Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((im1) ln1Var).ADIKda) {
                            ln1Var = ln1Var.YjE2wtb2(size2 + size);
                        }
                        ln1Var.addAll(ln1Var2);
                    }
                    if (size > 0) {
                        ln1Var2 = ln1Var;
                    }
                    so1.HFMOOd6dn(obj, j, ln1Var2);
                    obj3 = obj;
                    break;
                case Token.THROW /* 50 */:
                    so1.HFMOOd6dn(obj, j, EffectDef_b7.Nz1TwXGk(so1.UgSSdblux(j, obj), so1.UgSSdblux(j, obj2)));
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
                    if (rGxYDgGQl(i2, i, obj2)) {
                        so1.HFMOOd6dn(obj, j, so1.UgSSdblux(j, obj2));
                        O6GpiiET(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    wG8XtF(obj, i, obj2);
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                case Token.ENUM_NEXT /* 62 */:
                case Token.ENUM_ID /* 63 */:
                case Token.THISFN /* 64 */:
                case Token.RETURN_RESULT /* 65 */:
                case Token.ARRAYLIT /* 66 */:
                case Token.OBJECTLIT /* 67 */:
                    if (rGxYDgGQl(i2, i, obj2)) {
                        so1.HFMOOd6dn(obj, j, so1.UgSSdblux(j, obj2));
                        O6GpiiET(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case Token.GET_REF /* 68 */:
                    wG8XtF(obj, i, obj2);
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

    public final int v1apS(int i, int i2) {
        int[] iArr = this.f6rOkeW;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final Object wDcZsq(int i) {
        int i2 = i / 3;
        return this.whjgU[i2 + i2];
    }

    public final void wG8XtF(Object obj, int i, Object obj2) {
        int[] iArr = this.f6rOkeW;
        int i2 = iArr[i];
        if (rGxYDgGQl(i2, i, obj2)) {
            int QVd7WzeM2 = QVd7WzeM(i) & 1048575;
            Unsafe unsafe = QVd7WzeM;
            long j = QVd7WzeM2;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(np0.ezDzCv6(i3, 38) + obj3.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" Net_is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            ho1 YjE2wtb2 = YjE2wtb2(i);
            if (!rGxYDgGQl(i2, i, obj)) {
                if (ETXmI(object)) {
                    en1 f6rOkeW = YjE2wtb2.f6rOkeW();
                    YjE2wtb2.ul9uLJUM(f6rOkeW, object);
                    unsafe.putObject(obj, j, f6rOkeW);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                O6GpiiET(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!ETXmI(object2)) {
                en1 f6rOkeW2 = YjE2wtb2.f6rOkeW();
                YjE2wtb2.ul9uLJUM(f6rOkeW2, object2);
                unsafe.putObject(obj, j, f6rOkeW2);
                object2 = f6rOkeW2;
            }
            YjE2wtb2.ul9uLJUM(object2, object);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:0x0795, code lost:
    
        if (r0.VqSO4Lt(r1, r2, r3, r4, r5) != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0797, code lost:
    
        r0 = r12 << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0876, code lost:
    
        if (r0.VqSO4Lt(r1, r2, r3, r4, r5) != false) goto L229;
     */
    @Override // defpackage.ho1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(en1 en1Var) {
        int i;
        int ul9uLJUM;
        int i2;
        int i3;
        int numberOfLeadingZeros;
        int numberOfLeadingZeros2;
        int i4;
        int i5;
        int i6;
        int ul9uLJUM2;
        int i7;
        int Ads_i8;
        int numberOfLeadingZeros3;
        int whjgU;
        int ul9uLJUM3;
        int numberOfLeadingZeros4;
        int numberOfLeadingZeros5;
        int UI_i9;
        int i10;
        int i11;
        int UhKhm3qDn;
        int size;
        int i12;
        int bZnQgG;
        int ul9uLJUM4;
        int ul9uLJUM5;
        int ul9uLJUM6;
        int i13;
        int i14;
        int numberOfLeadingZeros6;
        int numberOfLeadingZeros7;
        int numberOfLeadingZeros8;
        int whjgU2;
        int numberOfLeadingZeros9;
        int numberOfLeadingZeros10;
        int i15;
        int i16;
        yn1 yn1Var = this;
        en1 en1Var2 = en1Var;
        Unsafe unsafe = QVd7WzeM;
        int i17 = 1048575;
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int DataModel_i21 = 0;
        while (true) {
            int[] iArr = yn1Var.f6rOkeW;
            if (i19 >= iArr.length) {
                return en1Var2.zzt.ezDzCv6() + DataModel_i21;
            }
            int QVd7WzeM2 = yn1Var.QVd7WzeM(i19);
            int i22 = iArr[i19];
            int i23 = iArr[i19 + 2];
            int i24 = i23 & i17;
            int i25 = (QVd7WzeM2 >>> 20) & 255;
            if (i25 <= 17) {
                if (i24 != i18) {
                    i20 = i24 == i17 ? 0 : unsafe.getInt(en1Var2, i24);
                    i18 = i24;
                }
                i = 1 << (i23 >>> 20);
            } else {
                i = 0;
            }
            int i26 = QVd7WzeM2 & i17;
            if (i25 >= zm1.AAWjF6fH.ADIKda) {
                zm1.QVd7WzeM.getClass();
            }
            long j = i26;
            switch (i25) {
                case 0:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        ul9uLJUM = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 8;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        int i27 = i22 << 3;
                        i2 = 352;
                        i3 = 9;
                        ul9uLJUM2 = (H6OWkXZ5h.ul9uLJUM(i27, i3, i2) >>> 6) + 4;
                        DataModel_i21 += ul9uLJUM2;
                    }
                    en1Var2 = en1Var;
                    break;
                case 2:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        long j2 = unsafe.getLong(en1Var2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(j2);
                        UI_i9 = (352 - numberOfLeadingZeros) >>> 6;
                        i10 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        long j3 = unsafe.getLong(en1Var2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(j3);
                        UI_i9 = (352 - numberOfLeadingZeros) >>> 6;
                        i10 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        int i28 = unsafe.getInt(en1Var2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(i28);
                        UI_i9 = (352 - numberOfLeadingZeros) >>> 6;
                        i10 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i4 = 9;
                    i5 = 352;
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        i6 = i22 << 3;
                        ul9uLJUM2 = (H6OWkXZ5h.ul9uLJUM(i6, i4, i5) >>> 6) + 8;
                        DataModel_i21 += ul9uLJUM2;
                    }
                    en1Var2 = en1Var;
                    break;
                case 6:
                    i3 = 9;
                    i2 = 352;
                    break;
                case 7:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        ul9uLJUM2 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 1;
                        DataModel_i21 += ul9uLJUM2;
                    }
                    en1Var2 = en1Var;
                    break;
                case 8:
                    if (!yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        break;
                    } else {
                        int i29 = i22 << 3;
                        Object object = unsafe.getObject(en1Var2, j);
                        if (object instanceof pm1) {
                            Ads_i8 = 9;
                            numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i29) * 9;
                            whjgU = ((pm1) object).yzolvGg();
                            i7 = 352;
                            ul9uLJUM = ((352 - numberOfLeadingZeros3) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU, Ads_i8, i7) >>> 6) + whjgU;
                            DataModel_i21 += ul9uLJUM;
                            break;
                        } else {
                            i7 = 352;
                            Ads_i8 = 9;
                            numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i29) * 9;
                            whjgU = uo1.whjgU((String) object);
                            ul9uLJUM = ((352 - numberOfLeadingZeros3) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU, Ads_i8, i7) >>> 6) + whjgU;
                            DataModel_i21 += ul9uLJUM;
                        }
                    }
                case 9:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        Object object2 = unsafe.getObject(en1Var2, j);
                        ho1 YjE2wtb2 = yn1Var.YjE2wtb2(i19);
                        int numberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        int ul9uLJUM7 = ((hm1) object2).ul9uLJUM(YjE2wtb2);
                        ul9uLJUM3 = ((352 - numberOfLeadingZeros11) >>> 6) + (H6OWkXZ5h.ul9uLJUM(ul9uLJUM7, 9, 352) >>> 6) + ul9uLJUM7;
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        pm1 pm1Var = (pm1) unsafe.getObject(en1Var2, j);
                        Ads_i8 = 9;
                        numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        whjgU = pm1Var.yzolvGg();
                        i7 = 352;
                        ul9uLJUM = ((352 - numberOfLeadingZeros3) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU, Ads_i8, i7) >>> 6) + whjgU;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        int i30 = unsafe.getInt(en1Var2, j);
                        numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i30);
                        UI_i9 = (352 - numberOfLeadingZeros4) >>> 6;
                        i10 = (352 - (numberOfLeadingZeros5 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        int i31 = unsafe.getInt(en1Var2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros(i31);
                        UI_i9 = (352 - numberOfLeadingZeros) >>> 6;
                        i10 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    i3 = 9;
                    i2 = 352;
                    break;
                case 14:
                    i5 = 352;
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        i6 = i22 << 3;
                        i4 = 9;
                        ul9uLJUM2 = (H6OWkXZ5h.ul9uLJUM(i6, i4, i5) >>> 6) + 8;
                        DataModel_i21 += ul9uLJUM2;
                    }
                    en1Var2 = en1Var;
                    break;
                case 15:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        int i32 = unsafe.getInt(en1Var2, j);
                        numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros5 = Integer.numberOfLeadingZeros((i32 >> 31) ^ (i32 + i32));
                        UI_i9 = (352 - numberOfLeadingZeros4) >>> 6;
                        i10 = (352 - (numberOfLeadingZeros5 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        long j4 = unsafe.getLong(en1Var2, j);
                        numberOfLeadingZeros = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros2 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        UI_i9 = (352 - numberOfLeadingZeros) >>> 6;
                        i10 = (640 - (numberOfLeadingZeros2 * 9)) >>> 6;
                        ul9uLJUM = UI_i9 + i10;
                        DataModel_i21 += ul9uLJUM;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (yn1Var.VqSO4Lt(en1Var2, i19, i18, i20, i)) {
                        ul9uLJUM3 = GLRender_Nah0nt.EdgpIq(i22, (hm1) unsafe.getObject(en1Var2, j), yn1Var.YjE2wtb2(i19));
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.UhKhm3qDn((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case 19:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.fOimT((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case 20:
                    i11 = i18;
                    List list = (List) unsafe.getObject(en1Var2, j);
                    DataModel_i21 += list.size() == 0 ? 0 : (list.size() * (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6)) + GLRender_Nah0nt.IlzY9q(list);
                    i18 = i11;
                    break;
                case 21:
                    i11 = i18;
                    List list2 = (List) unsafe.getObject(en1Var2, j);
                    size = list2.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.bZnQgG(list2);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case 22:
                    i11 = i18;
                    List list3 = (List) unsafe.getObject(en1Var2, j);
                    size = list3.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.y5Wb1RRUB(list3);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case 23:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.UhKhm3qDn((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case 24:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.fOimT((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case 25:
                    i11 = i18;
                    int size2 = ((List) unsafe.getObject(en1Var2, j)).size();
                    if (size2 != 0) {
                        ul9uLJUM4 = ((H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 1) * size2;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case 26:
                    i11 = i18;
                    List list4 = (List) unsafe.getObject(en1Var2, j);
                    int size3 = list4.size();
                    if (size3 == 0) {
                        ul9uLJUM5 = 0;
                    } else {
                        int i33 = 352;
                        int i34 = 9;
                        ul9uLJUM5 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) * size3;
                        int i35 = 0;
                        while (i35 < size3) {
                            Object obj = list4.get(i35);
                            if (obj instanceof pm1) {
                                int yzolvGg = ((pm1) obj).yzolvGg();
                                ul9uLJUM5 = (H6OWkXZ5h.ul9uLJUM(yzolvGg, i34, i33) >>> 6) + yzolvGg + ul9uLJUM5;
                            } else {
                                int whjgU3 = uo1.whjgU((String) obj);
                                ul9uLJUM5 = (H6OWkXZ5h.ul9uLJUM(whjgU3, i34, i33) >>> 6) + whjgU3 + ul9uLJUM5;
                            }
                            i35++;
                            i33 = 352;
                            i34 = 9;
                        }
                    }
                    DataModel_i21 += ul9uLJUM5;
                    i18 = i11;
                    break;
                case 27:
                    i11 = i18;
                    List list5 = (List) unsafe.getObject(en1Var2, j);
                    ho1 YjE2wtb22 = yn1Var.YjE2wtb2(i19);
                    int size4 = list5.size();
                    if (size4 == 0) {
                        ul9uLJUM6 = 0;
                    } else {
                        int i36 = 352;
                        int i37 = 9;
                        ul9uLJUM6 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) * size4;
                        int i38 = 0;
                        while (i38 < size4) {
                            int ul9uLJUM8 = ((hm1) list5.get(i38)).ul9uLJUM(YjE2wtb22);
                            ul9uLJUM6 += (H6OWkXZ5h.ul9uLJUM(ul9uLJUM8, i37, i36) >>> 6) + ul9uLJUM8;
                            i38++;
                            i36 = 352;
                            i37 = 9;
                        }
                    }
                    DataModel_i21 += ul9uLJUM6;
                    i18 = i11;
                    break;
                case 28:
                    i11 = i18;
                    List list6 = (List) unsafe.getObject(en1Var2, j);
                    int size5 = list6.size();
                    if (size5 != 0) {
                        int i39 = 352;
                        int i40 = 9;
                        ul9uLJUM4 = size5 * (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6);
                        int i41 = 0;
                        while (i41 < list6.size()) {
                            int yzolvGg2 = ((pm1) list6.get(i41)).yzolvGg();
                            ul9uLJUM4 += (H6OWkXZ5h.ul9uLJUM(yzolvGg2, i40, i39) >>> 6) + yzolvGg2;
                            i41++;
                            i39 = 352;
                            i40 = 9;
                        }
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case 29:
                    i11 = i18;
                    List list7 = (List) unsafe.getObject(en1Var2, j);
                    size = list7.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.vMWSEP5G(list7);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case Token.NEW /* 30 */:
                    i11 = i18;
                    List list8 = (List) unsafe.getObject(en1Var2, j);
                    size = list8.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.tbvUv(list8);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case Token.DELPROP /* 31 */:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.fOimT((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case 32:
                    i11 = i18;
                    UhKhm3qDn = GLRender_Nah0nt.UhKhm3qDn((List) unsafe.getObject(en1Var2, j), i22);
                    DataModel_i21 += UhKhm3qDn;
                    i18 = i11;
                    break;
                case Token.GETPROP /* 33 */:
                    i11 = i18;
                    List list9 = (List) unsafe.getObject(en1Var2, j);
                    size = list9.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.K54fJgGL(list9);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case Token.GETPROPNOWARN /* 34 */:
                    i11 = i18;
                    List list10 = (List) unsafe.getObject(en1Var2, j);
                    size = list10.size();
                    if (size != 0) {
                        i12 = i22 << 3;
                        bZnQgG = GLRender_Nah0nt.ICM9sxe(list10);
                        ul9uLJUM4 = (size * (H6OWkXZ5h.ul9uLJUM(i12, 9, 352) >>> 6)) + bZnQgG;
                        DataModel_i21 += ul9uLJUM4;
                        i18 = i11;
                        break;
                    }
                    ul9uLJUM4 = 0;
                    DataModel_i21 += ul9uLJUM4;
                    i18 = i11;
                case Token.SETPROP /* 35 */:
                    i11 = i18;
                    int size6 = ((List) unsafe.getObject(en1Var2, j)).size() * 8;
                    if (size6 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size6) * 9)) >>> 6, size6, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.GETELEM /* 36 */:
                    i11 = i18;
                    int size7 = ((List) unsafe.getObject(en1Var2, j)).size() * 4;
                    if (size7 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size7) * 9)) >>> 6, size7, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.SETELEM /* 37 */:
                    i11 = i18;
                    int IlzY9q = GLRender_Nah0nt.IlzY9q((List) unsafe.getObject(en1Var2, j));
                    if (IlzY9q > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(IlzY9q) * 9)) >>> 6, IlzY9q, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.CALL /* 38 */:
                    i11 = i18;
                    int bZnQgG2 = GLRender_Nah0nt.bZnQgG((List) unsafe.getObject(en1Var2, j));
                    if (bZnQgG2 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(bZnQgG2) * 9)) >>> 6, bZnQgG2, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.NAME /* 39 */:
                    i11 = i18;
                    int y5Wb1RRUB = GLRender_Nah0nt.y5Wb1RRUB((List) unsafe.getObject(en1Var2, j));
                    if (y5Wb1RRUB > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(y5Wb1RRUB) * 9)) >>> 6, y5Wb1RRUB, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.NUMBER /* 40 */:
                    i11 = i18;
                    int size8 = ((List) unsafe.getObject(en1Var2, j)).size() * 8;
                    if (size8 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size8) * 9)) >>> 6, size8, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.STRING /* 41 */:
                    i11 = i18;
                    int size9 = ((List) unsafe.getObject(en1Var2, j)).size() * 4;
                    if (size9 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size9) * 9)) >>> 6, size9, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.NULL /* 42 */:
                    i11 = i18;
                    int size10 = ((List) unsafe.getObject(en1Var2, j)).size();
                    if (size10 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size10) * 9)) >>> 6, size10, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.THIS /* 43 */:
                    i11 = i18;
                    int vMWSEP5G = GLRender_Nah0nt.vMWSEP5G((List) unsafe.getObject(en1Var2, j));
                    if (vMWSEP5G > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(vMWSEP5G) * 9)) >>> 6, vMWSEP5G, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.FALSE /* 44 */:
                    i11 = i18;
                    int tbvUv = GLRender_Nah0nt.tbvUv((List) unsafe.getObject(en1Var2, j));
                    if (tbvUv > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(tbvUv) * 9)) >>> 6, tbvUv, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case 45:
                    i11 = i18;
                    int size11 = ((List) unsafe.getObject(en1Var2, j)).size() * 4;
                    if (size11 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size11) * 9)) >>> 6, size11, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.SHEQ /* 46 */:
                    i11 = i18;
                    int size12 = ((List) unsafe.getObject(en1Var2, j)).size() * 8;
                    if (size12 > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size12) * 9)) >>> 6, size12, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.SHNE /* 47 */:
                    i11 = i18;
                    int K54fJgGL = GLRender_Nah0nt.K54fJgGL((List) unsafe.getObject(en1Var2, j));
                    if (K54fJgGL > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(K54fJgGL) * 9)) >>> 6, K54fJgGL, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.REGEXP /* 48 */:
                    i11 = i18;
                    int ICM9sxe = GLRender_Nah0nt.ICM9sxe((List) unsafe.getObject(en1Var2, j));
                    if (ICM9sxe > 0) {
                        DataModel_i21 = v9PYFr2V.ul9uLJUM((352 - (Integer.numberOfLeadingZeros(i22 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(ICM9sxe) * 9)) >>> 6, ICM9sxe, DataModel_i21);
                    }
                    i18 = i11;
                    break;
                case Token.BINDNAME /* 49 */:
                    i11 = i18;
                    List list11 = (List) unsafe.getObject(en1Var2, j);
                    ho1 YjE2wtb23 = yn1Var.YjE2wtb2(i19);
                    int size13 = list11.size();
                    if (size13 == 0) {
                        i13 = 0;
                    } else {
                        i13 = 0;
                        for (int i42 = 0; i42 < size13; i42++) {
                            i13 += GLRender_Nah0nt.EdgpIq(i22, (hm1) list11.get(i42), YjE2wtb23);
                        }
                    }
                    DataModel_i21 += i13;
                    i18 = i11;
                    break;
                case Token.THROW /* 50 */:
                    wn1 wn1Var = (wn1) unsafe.getObject(en1Var2, j);
                    vn1 vn1Var = (vn1) yn1Var.wDcZsq(i19);
                    if (wn1Var.isEmpty()) {
                        i14 = 0;
                    } else {
                        i14 = 0;
                        for (Map.Entry entry : wn1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            vn1Var.getClass();
                            int numberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                            UI_SfPYoFu sfPYoFu = vn1Var.f6rOkeW;
                            int i43 = i18;
                            int ezDzCv6 = ym1.ezDzCv6((vo1) sfPYoFu.QVd7WzeM, 2, value) + ym1.ezDzCv6((vo1) sfPYoFu.AAWjF6fH, 1, key);
                            i14 += ((352 - numberOfLeadingZeros12) >>> 6) + (H6OWkXZ5h.ul9uLJUM(ezDzCv6, 9, 352) >>> 6) + ezDzCv6;
                            i18 = i43;
                        }
                    }
                    i11 = i18;
                    DataModel_i21 += i14;
                    i18 = i11;
                    break;
                case Token.RETHROW /* 51 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 8;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.IN /* 52 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 4;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.INSTANCEOF /* 53 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        long wZgCypW = wZgCypW(j, en1Var2);
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros7 = Long.numberOfLeadingZeros(wZgCypW);
                        i15 = (352 - numberOfLeadingZeros6) >>> 6;
                        i16 = 640 - (numberOfLeadingZeros7 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.LOCAL_LOAD /* 54 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        long wZgCypW2 = wZgCypW(j, en1Var2);
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros7 = Long.numberOfLeadingZeros(wZgCypW2);
                        i15 = (352 - numberOfLeadingZeros6) >>> 6;
                        i16 = 640 - (numberOfLeadingZeros7 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.GETVAR /* 55 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        int LyrUgTu = LyrUgTu(j, en1Var2);
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros7 = Long.numberOfLeadingZeros(LyrUgTu);
                        i15 = (352 - numberOfLeadingZeros6) >>> 6;
                        i16 = 640 - (numberOfLeadingZeros7 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.SETVAR /* 56 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 8;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.CATCH_SCOPE /* 57 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 4;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 1;
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        int i44 = i22 << 3;
                        Object object3 = unsafe.getObject(en1Var2, j);
                        if (object3 instanceof pm1) {
                            numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i44) * 9;
                            whjgU2 = ((pm1) object3).yzolvGg();
                        } else {
                            numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i44) * 9;
                            whjgU2 = uo1.whjgU((String) object3);
                        }
                        ul9uLJUM3 = ((352 - numberOfLeadingZeros8) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU2, 9, 352) >>> 6) + whjgU2;
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        Object object4 = unsafe.getObject(en1Var2, j);
                        ho1 YjE2wtb24 = yn1Var.YjE2wtb2(i19);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        whjgU2 = ((hm1) object4).ul9uLJUM(YjE2wtb24);
                        ul9uLJUM3 = ((352 - numberOfLeadingZeros8) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU2, 9, 352) >>> 6) + whjgU2;
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        pm1 pm1Var2 = (pm1) unsafe.getObject(en1Var2, j);
                        numberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        whjgU2 = pm1Var2.yzolvGg();
                        ul9uLJUM3 = ((352 - numberOfLeadingZeros8) >>> 6) + (H6OWkXZ5h.ul9uLJUM(whjgU2, 9, 352) >>> 6) + whjgU2;
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_NEXT /* 62 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        int LyrUgTu2 = LyrUgTu(j, en1Var2);
                        numberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros10 = Integer.numberOfLeadingZeros(LyrUgTu2);
                        i15 = (352 - numberOfLeadingZeros9) >>> 6;
                        i16 = 352 - (numberOfLeadingZeros10 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_ID /* 63 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        int LyrUgTu3 = LyrUgTu(j, en1Var2);
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros7 = Long.numberOfLeadingZeros(LyrUgTu3);
                        i15 = (352 - numberOfLeadingZeros6) >>> 6;
                        i16 = 640 - (numberOfLeadingZeros7 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.THISFN /* 64 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 4;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.RETURN_RESULT /* 65 */:
                    if (!yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        break;
                    }
                    ul9uLJUM3 = (H6OWkXZ5h.ul9uLJUM(i22 << 3, 9, 352) >>> 6) + 8;
                    DataModel_i21 += ul9uLJUM3;
                    break;
                case Token.ARRAYLIT /* 66 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        int LyrUgTu4 = LyrUgTu(j, en1Var2);
                        numberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros10 = Integer.numberOfLeadingZeros((LyrUgTu4 >> 31) ^ (LyrUgTu4 + LyrUgTu4));
                        i15 = (352 - numberOfLeadingZeros9) >>> 6;
                        i16 = 352 - (numberOfLeadingZeros10 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.OBJECTLIT /* 67 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        long wZgCypW3 = wZgCypW(j, en1Var2);
                        numberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i22 << 3) * 9;
                        numberOfLeadingZeros7 = Long.numberOfLeadingZeros((wZgCypW3 >> 63) ^ (wZgCypW3 + wZgCypW3));
                        i15 = (352 - numberOfLeadingZeros6) >>> 6;
                        i16 = 640 - (numberOfLeadingZeros7 * 9);
                        ul9uLJUM3 = i15 + (i16 >>> 6);
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
                case Token.GET_REF /* 68 */:
                    if (yn1Var.rGxYDgGQl(i22, i19, en1Var2)) {
                        ul9uLJUM3 = GLRender_Nah0nt.EdgpIq(i22, (hm1) unsafe.getObject(en1Var2, j), yn1Var.YjE2wtb2(i19));
                        DataModel_i21 += ul9uLJUM3;
                        break;
                    } else {
                        break;
                    }
            }
            i19 += 3;
            i17 = 1048575;
            yn1Var = this;
        }
    }
}
