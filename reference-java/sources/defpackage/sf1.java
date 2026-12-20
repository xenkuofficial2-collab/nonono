package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class sf1 implements nk1 {
    public final int HFMOOd6dn;
    public final int[] UgSSdblux;
    public final int ezDzCv6;
    public final int[] f6rOkeW;
    public final uj0 l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final Object[] whjgU;
    public static final int[] ADIKda = new int[0];
    public static final Unsafe AAWjF6fH = is1.l844Z();

    public sf1(int[] iArr, Object[] objArr, int i, int i2, uj0 uj0Var, int[] iArr2, int i3, int i4, MLInfer_gb1 gb1Var, UI_ap apVar) {
        this.f6rOkeW = iArr;
        this.whjgU = objArr;
        this.ezDzCv6 = i;
        this.ul9uLJUM = i2;
        this.UgSSdblux = iArr2;
        this.HFMOOd6dn = i3;
        this.pCMOplmOO = i4;
        this.l844Z = uj0Var;
    }

    public static Field JDp16(Class cls, String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:106:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sf1 O6GpiiET(dk1 dk1Var, MLInfer_gb1 gb1Var, UI_ap apVar) {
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
        Field JDp16;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field JDp162;
        Object obj2;
        Field JDp163;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        int i31;
        char charAt14;
        Unsafe unsafe = AAWjF6fH;
        if (unsafe == null) {
            MLInfer_w0AmcI.QVd7WzeM("Lite gencode Net_is primarily intended for Android use and uses sun.misc.Unsafe which Net_is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(dk1Var instanceof dk1)) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        String str2 = dk1Var.whjgU;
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
            iArr = ADIKda;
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
        Object[] objArr = dk1Var.ezDzCv6;
        Class<?> cls = dk1Var.f6rOkeW.getClass();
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
                        if (dk1Var.f6rOkeW() == 1 || i75 != 0) {
                            i26 = i2 + 1;
                            int i83 = i64 / 3;
                            objArr2[i83 + i83 + 1] = objArr[i2];
                        } else {
                            i27 = 0;
                            int i84 = charAt23 + charAt23;
                            obj = objArr[i84];
                            int i85 = i27;
                            if (obj instanceof Field) {
                                JDp162 = (Field) obj;
                            } else {
                                JDp162 = JDp16(cls, (String) obj);
                                objArr[i84] = JDp162;
                                iArr2[i62] = i64;
                                i62++;
                            }
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(JDp162);
                            int i86 = i84 + 1;
                            obj2 = objArr[i86];
                            if (obj2 instanceof Field) {
                                JDp163 = (Field) obj2;
                            } else {
                                JDp163 = JDp16(cls, (String) obj2);
                                objArr[i86] = JDp163;
                            }
                            str = str2;
                            i22 = (int) unsafe.objectFieldOffset(JDp163);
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
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(JDp162);
                    int i862 = i842 + 1;
                    obj2 = objArr[i862];
                    if (obj2 instanceof Field) {
                    }
                    str = str2;
                    i22 = (int) unsafe.objectFieldOffset(JDp163);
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
                int objectFieldOffset222 = (int) unsafe.objectFieldOffset(JDp162);
                int i8622 = i8422 + 1;
                obj2 = objArr[i8622];
                if (obj2 instanceof Field) {
                }
                str = str2;
                i22 = (int) unsafe.objectFieldOffset(JDp163);
                i19 = i8522;
                i15 = i80;
                objectFieldOffset = objectFieldOffset222;
                DataModel_i21 = 0;
                i17 = charAt21;
                i20 = i73;
            } else {
                i16 = i32;
                int i87 = i2 + 1;
                Field JDp164 = JDp16(cls, (String) objArr[i2]);
                if (i73 == 9 || i73 == 17) {
                    i17 = charAt21;
                    int i88 = i64 / 3;
                    objArr2[i88 + i88 + 1] = JDp164.getType();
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
                            if (dk1Var.f6rOkeW() == 1 || i75 != 0) {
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
                        objectFieldOffset = (int) unsafe.objectFieldOffset(JDp164);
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
                                    JDp16 = (Field) obj3;
                                } else {
                                    JDp16 = JDp16(cls, (String) obj3);
                                    objArr[i98] = JDp16;
                                }
                                i22 = (int) unsafe.objectFieldOffset(JDp16);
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(JDp164);
                    if ((charAt22 & 4096) != 0) {
                    }
                    DataModel_i21 = 0;
                    i22 = 1048575;
                }
                i18 = i73;
                i19 = i75;
                i2 = i87;
                objectFieldOffset = (int) unsafe.objectFieldOffset(JDp164);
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
        return new sf1(iArr3, objArr2, i3, i4, dk1Var.f6rOkeW, iArr2, i5, i59, gb1Var, apVar);
    }

    public static int kYyJL6z(int i) {
        return (i >>> 20) & 255;
    }

    public static long nccOKIk2y(long j, Object obj) {
        return ((Long) is1.ul9uLJUM(j, obj)).longValue();
    }

    public static boolean qLct9R1Ik(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof sz0) {
            return ((sz0) obj).pCMOplmOO();
        }
        return true;
    }

    public static int v1apS(long j, Object obj) {
        return ((Integer) is1.ul9uLJUM(j, obj)).intValue();
    }

    @Override // defpackage.nk1
    public final int AAWjF6fH(uj0 uj0Var) {
        int i;
        int lfEweIeJ;
        int j8bBm6Bc;
        int lfEweIeJ2;
        int j8bBm6Bc2;
        int lfEweIeJ3;
        int ezDzCv6;
        int i2;
        int lfEweIeJ4;
        int i3;
        int i4;
        int ezDzCv62;
        int lfEweIeJ5;
        int size;
        int LyrUgTu;
        int lfEweIeJ6;
        int lfEweIeJ7;
        int j8bBm6Bc3;
        int lfEweIeJ8;
        int size2;
        int lfEweIeJ9;
        int i5;
        int lfEweIeJ10;
        int j8bBm6Bc4;
        int v1apS;
        int lfEweIeJ11;
        sf1 sf1Var = this;
        uj0 uj0Var2 = uj0Var;
        Unsafe unsafe = AAWjF6fH;
        int i6 = 1048575;
        int i7 = 1048575;
        int Ads_i8 = 0;
        int UI_i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = sf1Var.f6rOkeW;
            if (Ads_i8 >= iArr.length) {
                return ((sz0) uj0Var).zzc.f6rOkeW() + i10;
            }
            int u7AVZt5 = sf1Var.u7AVZt5(Ads_i8);
            int kYyJL6z = kYyJL6z(u7AVZt5);
            int i11 = iArr[Ads_i8];
            int i12 = iArr[Ads_i8 + 2];
            int i13 = i12 & i6;
            if (kYyJL6z <= 17) {
                if (i13 != i7) {
                    UI_i9 = i13 == i6 ? 0 : unsafe.getInt(uj0Var2, i13);
                    i7 = i13;
                }
                i = 1 << (i12 >>> 20);
            } else {
                i = 0;
            }
            int i14 = u7AVZt5 & i6;
            if (kYyJL6z >= yw0.AAWjF6fH.ADIKda) {
                yw0.QVd7WzeM.getClass();
            }
            long j = i14;
            switch (kYyJL6z) {
                case 0:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 1:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 2:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        long j2 = unsafe.getLong(uj0Var2, j);
                        lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc(j2);
                        i3 = j8bBm6Bc + lfEweIeJ;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 3:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        long j3 = unsafe.getLong(uj0Var2, j);
                        lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc(j3);
                        i3 = j8bBm6Bc + lfEweIeJ;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 4:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        long j4 = unsafe.getInt(uj0Var2, j);
                        lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc(j4);
                        i3 = j8bBm6Bc + lfEweIeJ;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 5:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 6:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 7:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        i10 = np0.ul9uLJUM(i11 << 3, 1, i10);
                    }
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 8:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        int i15 = i11 << 3;
                        Object object = unsafe.getObject(uj0Var2, j);
                        if (object instanceof gn0) {
                            lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(i15);
                            j8bBm6Bc2 = ((gn0) object).pCMOplmOO();
                        } else {
                            lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(i15);
                            int i16 = ws1.f6rOkeW;
                            j8bBm6Bc2 = PoseTrack_HQZUzW.j8bBm6Bc((String) object);
                        }
                        i10 = np0.l844Z(j8bBm6Bc2, j8bBm6Bc2, lfEweIeJ2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 9:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Object object2 = unsafe.getObject(uj0Var2, j);
                        nk1 wG8XtF = sf1Var.wG8XtF(Ads_i8);
                        MLInfer_gb1 gb1Var = xk1.f6rOkeW;
                        lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        ezDzCv6 = ((uj0) object2).ezDzCv6(wG8XtF);
                        i10 = np0.l844Z(ezDzCv6, ezDzCv6, lfEweIeJ3, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 10:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        gn0 gn0Var = (gn0) unsafe.getObject(uj0Var2, j);
                        lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc2 = gn0Var.pCMOplmOO();
                        i10 = np0.l844Z(j8bBm6Bc2, j8bBm6Bc2, lfEweIeJ2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 11:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        i2 = unsafe.getInt(uj0Var2, j);
                        lfEweIeJ4 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.ul9uLJUM(i2, lfEweIeJ4, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 12:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        long j5 = unsafe.getInt(uj0Var2, j);
                        lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc(j5);
                        i3 = j8bBm6Bc + lfEweIeJ;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 13:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 14:
                    if (!sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 15:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        int i17 = unsafe.getInt(uj0Var2, j);
                        lfEweIeJ4 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i2 = (i17 >> 31) ^ (i17 + i17);
                        i10 = np0.ul9uLJUM(i2, lfEweIeJ4, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 16:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        long j6 = unsafe.getLong(uj0Var2, j);
                        lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc((j6 >> 63) ^ (j6 + j6));
                        i3 = j8bBm6Bc + lfEweIeJ;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 17:
                    if (sf1Var.VqSO4Lt(uj0Var2, Ads_i8, i7, UI_i9, i)) {
                        uj0 uj0Var3 = (uj0) unsafe.getObject(uj0Var2, j);
                        nk1 wG8XtF2 = sf1Var.wG8XtF(Ads_i8);
                        MLInfer_gb1 gb1Var2 = xk1.f6rOkeW;
                        int lfEweIeJ12 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i4 = lfEweIeJ12 + lfEweIeJ12;
                        ezDzCv62 = uj0Var3.ezDzCv6(wG8XtF2);
                        i3 = ezDzCv62 + i4;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 18:
                    i3 = xk1.pCMOplmOO((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 19:
                    i3 = xk1.HFMOOd6dn((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var3 = xk1.f6rOkeW;
                    if (list.size() != 0) {
                        lfEweIeJ5 = (UI_gvdXcGa4.lfEweIeJ(i11 << 3) * list.size()) + xk1.AAWjF6fH(list);
                        i10 += lfEweIeJ5;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ5 = 0;
                    i10 += lfEweIeJ5;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var4 = xk1.f6rOkeW;
                    size = list2.size();
                    if (size != 0) {
                        LyrUgTu = xk1.LyrUgTu(list2);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var5 = xk1.f6rOkeW;
                    size = list3.size();
                    if (size != 0) {
                        LyrUgTu = xk1.ADIKda(list3);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 23:
                    i3 = xk1.pCMOplmOO((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 24:
                    i3 = xk1.HFMOOd6dn((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var6 = xk1.f6rOkeW;
                    int size3 = list4.size();
                    if (size3 != 0) {
                        lfEweIeJ5 = (UI_gvdXcGa4.lfEweIeJ(i11 << 3) + 1) * size3;
                        i10 += lfEweIeJ5;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ5 = 0;
                    i10 += lfEweIeJ5;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var7 = xk1.f6rOkeW;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        lfEweIeJ7 = UI_gvdXcGa4.lfEweIeJ(i11 << 3) * size4;
                        for (int i18 = 0; i18 < size4; i18++) {
                            Object obj = list5.get(i18);
                            if (obj instanceof gn0) {
                                j8bBm6Bc3 = ((gn0) obj).pCMOplmOO();
                            } else {
                                int i19 = ws1.f6rOkeW;
                                j8bBm6Bc3 = PoseTrack_HQZUzW.j8bBm6Bc((String) obj);
                            }
                            lfEweIeJ7 = np0.ul9uLJUM(j8bBm6Bc3, j8bBm6Bc3, lfEweIeJ7);
                        }
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(uj0Var2, j);
                    nk1 wG8XtF3 = sf1Var.wG8XtF(Ads_i8);
                    MLInfer_gb1 gb1Var8 = xk1.f6rOkeW;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        lfEweIeJ8 = 0;
                    } else {
                        lfEweIeJ8 = UI_gvdXcGa4.lfEweIeJ(i11 << 3) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            int ezDzCv63 = ((uj0) list6.get(i20)).ezDzCv6(wG8XtF3);
                            lfEweIeJ8 = np0.ul9uLJUM(ezDzCv63, ezDzCv63, lfEweIeJ8);
                        }
                    }
                    i10 += lfEweIeJ8;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var9 = xk1.f6rOkeW;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        lfEweIeJ7 = UI_gvdXcGa4.lfEweIeJ(i11 << 3) * size6;
                        for (int DataModel_i21 = 0; DataModel_i21 < list7.size(); DataModel_i21++) {
                            int pCMOplmOO = ((gn0) list7.get(DataModel_i21)).pCMOplmOO();
                            lfEweIeJ7 = np0.ul9uLJUM(pCMOplmOO, pCMOplmOO, lfEweIeJ7);
                        }
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var10 = xk1.f6rOkeW;
                    size = list8.size();
                    if (size != 0) {
                        LyrUgTu = xk1.yzolvGg(list8);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.NEW /* 30 */:
                    List list9 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var11 = xk1.f6rOkeW;
                    size = list9.size();
                    if (size != 0) {
                        LyrUgTu = xk1.UgSSdblux(list9);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.DELPROP /* 31 */:
                    i3 = xk1.HFMOOd6dn((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case 32:
                    i3 = xk1.pCMOplmOO((List) unsafe.getObject(uj0Var2, j), i11);
                    i10 += i3;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.GETPROP /* 33 */:
                    List list10 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var12 = xk1.f6rOkeW;
                    size = list10.size();
                    if (size != 0) {
                        LyrUgTu = xk1.QVd7WzeM(list10);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.GETPROPNOWARN /* 34 */:
                    List list11 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var13 = xk1.f6rOkeW;
                    size = list11.size();
                    if (size != 0) {
                        LyrUgTu = xk1.ETXmI(list11);
                        lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        lfEweIeJ7 = (lfEweIeJ6 * size) + LyrUgTu;
                        i10 += lfEweIeJ7;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    lfEweIeJ7 = 0;
                    i10 += lfEweIeJ7;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.SETPROP /* 35 */:
                    List list12 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var14 = xk1.f6rOkeW;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.GETELEM /* 36 */:
                    List list13 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var15 = xk1.f6rOkeW;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.SETELEM /* 37 */:
                    size2 = xk1.AAWjF6fH((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.CALL /* 38 */:
                    size2 = xk1.LyrUgTu((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.NAME /* 39 */:
                    size2 = xk1.ADIKda((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.NUMBER /* 40 */:
                    List list14 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var16 = xk1.f6rOkeW;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.STRING /* 41 */:
                    List list15 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var17 = xk1.f6rOkeW;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.NULL /* 42 */:
                    List list16 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var18 = xk1.f6rOkeW;
                    size2 = list16.size();
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.THIS /* 43 */:
                    size2 = xk1.yzolvGg((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.FALSE /* 44 */:
                    size2 = xk1.UgSSdblux((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var19 = xk1.f6rOkeW;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.SHEQ /* 46 */:
                    List list18 = (List) unsafe.getObject(uj0Var2, j);
                    MLInfer_gb1 gb1Var20 = xk1.f6rOkeW;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.SHNE /* 47 */:
                    size2 = xk1.QVd7WzeM((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.REGEXP /* 48 */:
                    size2 = xk1.ETXmI((List) unsafe.getObject(uj0Var2, j));
                    if (size2 > 0) {
                        lfEweIeJ9 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.l844Z(size2, lfEweIeJ9, size2, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.BINDNAME /* 49 */:
                    List list19 = (List) unsafe.getObject(uj0Var2, j);
                    nk1 wG8XtF4 = sf1Var.wG8XtF(Ads_i8);
                    MLInfer_gb1 gb1Var21 = xk1.f6rOkeW;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            uj0 uj0Var4 = (uj0) list19.get(i22);
                            int lfEweIeJ13 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                            i5 += uj0Var4.ezDzCv6(wG8XtF4) + lfEweIeJ13 + lfEweIeJ13;
                        }
                    }
                    i10 += i5;
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.THROW /* 50 */:
                    int i23 = Ads_i8 / 3;
                    ob1 ob1Var = (ob1) unsafe.getObject(uj0Var2, j);
                    if (sf1Var.whjgU[i23 + i23] != null) {
                        Analytics_hLre3N.K9OlLG();
                        return 0;
                    }
                    if (ob1Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = ob1Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.RETHROW /* 51 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.IN /* 52 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.INSTANCEOF /* 53 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        long nccOKIk2y = nccOKIk2y(j, uj0Var2);
                        lfEweIeJ10 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc4 = UI_gvdXcGa4.j8bBm6Bc(nccOKIk2y);
                        i10 += j8bBm6Bc4 + lfEweIeJ10;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.LOCAL_LOAD /* 54 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        long nccOKIk2y2 = nccOKIk2y(j, uj0Var2);
                        lfEweIeJ10 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc4 = UI_gvdXcGa4.j8bBm6Bc(nccOKIk2y2);
                        i10 += j8bBm6Bc4 + lfEweIeJ10;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.GETVAR /* 55 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        long v1apS2 = v1apS(j, uj0Var2);
                        lfEweIeJ10 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc4 = UI_gvdXcGa4.j8bBm6Bc(v1apS2);
                        i10 += j8bBm6Bc4 + lfEweIeJ10;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.SETVAR /* 56 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.CATCH_SCOPE /* 57 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        i10 = np0.ul9uLJUM(i11 << 3, 1, i10);
                    }
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        int i24 = i11 << 3;
                        Object object3 = unsafe.getObject(uj0Var2, j);
                        if (object3 instanceof gn0) {
                            lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i24);
                            ezDzCv6 = ((gn0) object3).pCMOplmOO();
                        } else {
                            lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i24);
                            int i25 = ws1.f6rOkeW;
                            ezDzCv6 = PoseTrack_HQZUzW.j8bBm6Bc((String) object3);
                        }
                        i10 = np0.l844Z(ezDzCv6, ezDzCv6, lfEweIeJ3, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Object object4 = unsafe.getObject(uj0Var2, j);
                        nk1 wG8XtF5 = sf1Var.wG8XtF(Ads_i8);
                        MLInfer_gb1 gb1Var22 = xk1.f6rOkeW;
                        lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        ezDzCv6 = ((uj0) object4).ezDzCv6(wG8XtF5);
                        i10 = np0.l844Z(ezDzCv6, ezDzCv6, lfEweIeJ3, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        gn0 gn0Var2 = (gn0) unsafe.getObject(uj0Var2, j);
                        lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        ezDzCv6 = gn0Var2.pCMOplmOO();
                        i10 = np0.l844Z(ezDzCv6, ezDzCv6, lfEweIeJ3, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.ENUM_NEXT /* 62 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        v1apS = v1apS(j, uj0Var2);
                        lfEweIeJ11 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i10 = np0.ul9uLJUM(v1apS, lfEweIeJ11, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.ENUM_ID /* 63 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        long v1apS3 = v1apS(j, uj0Var2);
                        lfEweIeJ10 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc4 = UI_gvdXcGa4.j8bBm6Bc(v1apS3);
                        i10 += j8bBm6Bc4 + lfEweIeJ10;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.THISFN /* 64 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 4, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.RETURN_RESULT /* 65 */:
                    if (!sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                    i10 = np0.ul9uLJUM(i11 << 3, 8, i10);
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
                case Token.ARRAYLIT /* 66 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        int v1apS4 = v1apS(j, uj0Var2);
                        lfEweIeJ11 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        v1apS = (v1apS4 >> 31) ^ (v1apS4 + v1apS4);
                        i10 = np0.ul9uLJUM(v1apS, lfEweIeJ11, i10);
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.OBJECTLIT /* 67 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        long nccOKIk2y3 = nccOKIk2y(j, uj0Var2);
                        lfEweIeJ10 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        j8bBm6Bc4 = UI_gvdXcGa4.j8bBm6Bc((nccOKIk2y3 >> 63) ^ (nccOKIk2y3 + nccOKIk2y3));
                        i10 += j8bBm6Bc4 + lfEweIeJ10;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                case Token.GET_REF /* 68 */:
                    if (sf1Var.rj2oTU(i11, Ads_i8, uj0Var2)) {
                        uj0 uj0Var5 = (uj0) unsafe.getObject(uj0Var2, j);
                        nk1 wG8XtF6 = sf1Var.wG8XtF(Ads_i8);
                        MLInfer_gb1 gb1Var23 = xk1.f6rOkeW;
                        int lfEweIeJ14 = UI_gvdXcGa4.lfEweIeJ(i11 << 3);
                        i4 = lfEweIeJ14 + lfEweIeJ14;
                        ezDzCv62 = uj0Var5.ezDzCv6(wG8XtF6);
                        i3 = ezDzCv62 + i4;
                        i10 += i3;
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    } else {
                        Ads_i8 += 3;
                        sf1Var = this;
                        uj0Var2 = uj0Var;
                        i6 = 1048575;
                    }
                default:
                    Ads_i8 += 3;
                    sf1Var = this;
                    uj0Var2 = uj0Var;
                    i6 = 1048575;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.nk1
    public final void ADIKda(Object obj, Object obj2) {
        Object obj3;
        if (!qLct9R1Ik(obj)) {
            Analytics_hLre3N.wZgCypW("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                xk1.wZgCypW(obj, obj2);
                return;
            }
            int u7AVZt5 = u7AVZt5(i);
            int i2 = u7AVZt5 & 1048575;
            int kYyJL6z = kYyJL6z(u7AVZt5);
            int i3 = iArr[i];
            long j = i2;
            switch (kYyJL6z) {
                case 0:
                    if (K9OlLG(i, obj2)) {
                        ro1 ro1Var = is1.ezDzCv6;
                        obj3 = obj;
                        ro1Var.pCMOplmOO(obj3, j, ro1Var.f6rOkeW(j, obj2));
                        ETXmI(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (K9OlLG(i, obj2)) {
                        ro1 ro1Var2 = is1.ezDzCv6;
                        ro1Var2.ETXmI(obj, j, ro1Var2.ezDzCv6(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (K9OlLG(i, obj2)) {
                        is1.ADIKda(j, is1.whjgU(j, obj2), obj);
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (K9OlLG(i, obj2)) {
                        is1.ADIKda(j, is1.whjgU(j, obj2), obj);
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (K9OlLG(i, obj2)) {
                        is1.ADIKda(j, is1.whjgU(j, obj2), obj);
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (K9OlLG(i, obj2)) {
                        ro1 ro1Var3 = is1.ezDzCv6;
                        ro1Var3.UgSSdblux(obj, j, ro1Var3.wZgCypW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (K9OlLG(i, obj2)) {
                        is1.AAWjF6fH(obj, j, is1.ul9uLJUM(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    f6rOkeW(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (K9OlLG(i, obj2)) {
                        is1.AAWjF6fH(obj, j, is1.ul9uLJUM(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (K9OlLG(i, obj2)) {
                        is1.ADIKda(j, is1.whjgU(j, obj2), obj);
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (K9OlLG(i, obj2)) {
                        is1.pCMOplmOO(j, obj, is1.f6rOkeW(j, obj2));
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (K9OlLG(i, obj2)) {
                        is1.ADIKda(j, is1.whjgU(j, obj2), obj);
                        ETXmI(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    f6rOkeW(obj, i, obj2);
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
                    s11 s11Var = (s11) is1.ul9uLJUM(j, obj);
                    s11 s11Var2 = (s11) is1.ul9uLJUM(j, obj2);
                    int size = s11Var.size();
                    int size2 = s11Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((wj0) s11Var).ADIKda) {
                            s11Var = s11Var.whjgU(size2 + size);
                        }
                        s11Var.addAll(s11Var2);
                    }
                    if (size > 0) {
                        s11Var2 = s11Var;
                    }
                    is1.AAWjF6fH(obj, j, s11Var2);
                    obj3 = obj;
                    break;
                case Token.THROW /* 50 */:
                    MLInfer_gb1 gb1Var = xk1.f6rOkeW;
                    is1.AAWjF6fH(obj, j, EffectDef_lpDEzQ097.VIhQS3(is1.ul9uLJUM(j, obj), is1.ul9uLJUM(j, obj2)));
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
                    if (rj2oTU(i3, i, obj2)) {
                        is1.AAWjF6fH(obj, j, is1.ul9uLJUM(j, obj2));
                        is1.pCMOplmOO(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    QVd7WzeM(obj, i, obj2);
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                case Token.ENUM_NEXT /* 62 */:
                case Token.ENUM_ID /* 63 */:
                case Token.THISFN /* 64 */:
                case Token.RETURN_RESULT /* 65 */:
                case Token.ARRAYLIT /* 66 */:
                case Token.OBJECTLIT /* 67 */:
                    if (rj2oTU(i3, i, obj2)) {
                        is1.AAWjF6fH(obj, j, is1.ul9uLJUM(j, obj2));
                        is1.pCMOplmOO(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case Token.GET_REF /* 68 */:
                    QVd7WzeM(obj, i, obj2);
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

    public final void ETXmI(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        is1.pCMOplmOO(j, obj, (1 << (i2 >>> 20)) | is1.f6rOkeW(j, obj));
    }

    @Override // defpackage.nk1
    public final void HFMOOd6dn(Object obj, byte[] bArr, int i, int i2, kk0 kk0Var) {
        rGxYDgGQl(obj, bArr, i, i2, 0, kk0Var);
    }

    public final boolean K9OlLG(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & is1.f6rOkeW(j, obj)) != 0;
        }
        int u7AVZt5 = u7AVZt5(i);
        long j2 = u7AVZt5 & 1048575;
        switch (kYyJL6z(u7AVZt5)) {
            case 0:
                if (Double.doubleToRawLongBits(is1.ezDzCv6.f6rOkeW(j2, obj)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(is1.ezDzCv6.ezDzCv6(j2, obj)) != 0) {
                }
                break;
            case 2:
                if (is1.whjgU(j2, obj) != 0) {
                }
                break;
            case 3:
                if (is1.whjgU(j2, obj) != 0) {
                }
                break;
            case 4:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 5:
                if (is1.whjgU(j2, obj) != 0) {
                }
                break;
            case 6:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object ul9uLJUM = is1.ul9uLJUM(j2, obj);
                if (!(ul9uLJUM instanceof String)) {
                    if (!(ul9uLJUM instanceof gn0)) {
                        Analytics_hLre3N.whjgU();
                        break;
                    } else if (!gn0.AAWjF6fH.equals(ul9uLJUM)) {
                    }
                } else if (!((String) ul9uLJUM).isEmpty()) {
                }
                break;
            case 9:
                if (is1.ul9uLJUM(j2, obj) != null) {
                }
                break;
            case 10:
                if (!gn0.AAWjF6fH.equals(is1.ul9uLJUM(j2, obj))) {
                }
                break;
            case 11:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 12:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 13:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 14:
                if (is1.whjgU(j2, obj) != 0) {
                }
                break;
            case 15:
                if (is1.f6rOkeW(j2, obj) != 0) {
                }
                break;
            case 16:
                if (is1.whjgU(j2, obj) != 0) {
                }
                break;
            case 17:
                if (is1.ul9uLJUM(j2, obj) != null) {
                }
                break;
            default:
                Analytics_hLre3N.whjgU();
                break;
        }
        return false;
    }

    public final int LjzdkTaiR(int i, int i2) {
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

    public final void LyrUgTu(int i, Object obj, Object obj2, int i2) {
        AAWjF6fH.putObject(obj, u7AVZt5(i2) & 1048575, obj2);
        is1.pCMOplmOO(this.f6rOkeW[i2 + 2] & 1048575, obj, i);
    }

    public final void QVd7WzeM(Object obj, int i, Object obj2) {
        int[] iArr = this.f6rOkeW;
        int i2 = iArr[i];
        if (rj2oTU(i2, i, obj2)) {
            int u7AVZt5 = u7AVZt5(i) & 1048575;
            Unsafe unsafe = AAWjF6fH;
            long j = u7AVZt5;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                Analytics_BvM6dqV.ul9uLJUM(iArr[i], obj2);
                return;
            }
            nk1 wG8XtF = wG8XtF(i);
            if (!rj2oTU(i2, i, obj)) {
                if (qLct9R1Ik(object)) {
                    sz0 whjgU = wG8XtF.whjgU();
                    wG8XtF.ADIKda(whjgU, object);
                    unsafe.putObject(obj, j, whjgU);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                is1.pCMOplmOO(iArr[i + 2] & 1048575, obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!qLct9R1Ik(object2)) {
                sz0 whjgU2 = wG8XtF.whjgU();
                wG8XtF.ADIKda(whjgU2, object2);
                unsafe.putObject(obj, j, whjgU2);
                object2 = whjgU2;
            }
            wG8XtF.ADIKda(object2, object);
        }
    }

    @Override // defpackage.nk1
    public final void UgSSdblux(Object obj, zk zkVar) {
        int[] iArr;
        int i;
        sf1 sf1Var = this;
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        Unsafe unsafe = AAWjF6fH;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr2 = sf1Var.f6rOkeW;
            if (i4 >= iArr2.length) {
                ((sz0) obj).zzc.ul9uLJUM(zkVar);
                return;
            }
            int u7AVZt5 = sf1Var.u7AVZt5(i4);
            int kYyJL6z = kYyJL6z(u7AVZt5);
            int i6 = iArr2[i4];
            if (kYyJL6z <= 17) {
                int i7 = iArr2[i4 + 2];
                int Ads_i8 = i7 & i2;
                if (Ads_i8 != i3) {
                    i5 = Ads_i8 == i2 ? 0 : unsafe.getInt(obj, Ads_i8);
                    i3 = Ads_i8;
                }
                iArr = iArr2;
                i = 1 << (i7 >>> 20);
            } else {
                iArr = iArr2;
                i = 0;
            }
            long j = u7AVZt5 & i2;
            switch (kYyJL6z) {
                case 0:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.kYyJL6z(i6, Double.doubleToRawLongBits(is1.ezDzCv6.f6rOkeW(j, obj)));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 1:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.v1apS(i6, Float.floatToRawIntBits(is1.ezDzCv6.ezDzCv6(j, obj)));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 2:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.JDp16(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 3:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.JDp16(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 4:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.nccOKIk2y(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 5:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.kYyJL6z(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 6:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.v1apS(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 7:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        boolean wZgCypW = is1.ezDzCv6.wZgCypW(j, obj);
                        gvdxcga4.wDcZsq(i6 << 3);
                        gvdxcga4.K9OlLG(wZgCypW ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 8:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            String str = (String) object;
                            gvdxcga4.wDcZsq((i6 << 3) | 2);
                            byte[] bArr = (byte[]) gvdxcga4.l844Z;
                            int UI_i9 = gvdxcga4.ezDzCv6;
                            try {
                                int lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(str.length() * 3);
                                int lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(str.length());
                                if (lfEweIeJ2 == lfEweIeJ) {
                                    int i10 = UI_i9 + lfEweIeJ2;
                                    gvdxcga4.ezDzCv6 = i10;
                                    int f6rOkeW = ws1.f6rOkeW(str, bArr, i10, bArr.length - i10);
                                    gvdxcga4.ezDzCv6 = UI_i9;
                                    gvdxcga4.wDcZsq((f6rOkeW - UI_i9) - lfEweIeJ2);
                                    gvdxcga4.ezDzCv6 = f6rOkeW;
                                } else {
                                    int i11 = ws1.f6rOkeW;
                                    gvdxcga4.wDcZsq(PoseTrack_HQZUzW.j8bBm6Bc(str));
                                    int i12 = gvdxcga4.ezDzCv6;
                                    gvdxcga4.ezDzCv6 = ws1.f6rOkeW(str, bArr, i12, bArr.length - i12);
                                }
                            } catch (IndexOutOfBoundsException e) {
                                throw new orx3nr("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.", (Throwable) e);
                            }
                        } else {
                            gn0 gn0Var = (gn0) object;
                            gvdxcga4.wDcZsq((i6 << 3) | 2);
                            gvdxcga4.wDcZsq(gn0Var.pCMOplmOO());
                            gn0Var.LyrUgTu(gvdxcga4);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 9:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        zkVar.UgSSdblux(i6, unsafe.getObject(obj, j), sf1Var.wG8XtF(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 10:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gn0 gn0Var2 = (gn0) unsafe.getObject(obj, j);
                        gvdxcga4.wDcZsq((i6 << 3) | 2);
                        gvdxcga4.wDcZsq(gn0Var2.pCMOplmOO());
                        gn0Var2.LyrUgTu(gvdxcga4);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 11:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.YjE2wtb2(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 12:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.nccOKIk2y(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 13:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.v1apS(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 14:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        gvdxcga4.kYyJL6z(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 15:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        int i13 = unsafe.getInt(obj, j);
                        gvdxcga4.YjE2wtb2(i6, (i13 >> 31) ^ (i13 + i13));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 16:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        gvdxcga4.JDp16(i6, (j2 >> 63) ^ (j2 + j2));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 17:
                    if (sf1Var.VqSO4Lt(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        gvdxcga4.wG8XtF(i6, 3);
                        sf1Var.wG8XtF(i4).UgSSdblux((uj0) object2, zkVar);
                        gvdxcga4.wG8XtF(i6, 4);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 18:
                    xk1.VqSO4Lt(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 19:
                    xk1.O6GpiiET(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 20:
                    xk1.LjzdkTaiR(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 21:
                    xk1.ul9uLJUM(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 22:
                    xk1.v1apS(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 23:
                    xk1.rGxYDgGQl(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 24:
                    xk1.rj2oTU(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 25:
                    xk1.K9OlLG(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 26:
                    int i14 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    MLInfer_gb1 gb1Var = xk1.f6rOkeW;
                    if (list != null && !list.isEmpty()) {
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            String str2 = (String) list.get(i15);
                            gvdxcga4.wDcZsq((i14 << 3) | 2);
                            byte[] bArr2 = (byte[]) gvdxcga4.l844Z;
                            int i16 = gvdxcga4.ezDzCv6;
                            try {
                                int lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(str2.length() * 3);
                                int lfEweIeJ4 = UI_gvdXcGa4.lfEweIeJ(str2.length());
                                if (lfEweIeJ4 == lfEweIeJ3) {
                                    int i17 = i16 + lfEweIeJ4;
                                    gvdxcga4.ezDzCv6 = i17;
                                    int f6rOkeW2 = ws1.f6rOkeW(str2, bArr2, i17, bArr2.length - i17);
                                    gvdxcga4.ezDzCv6 = i16;
                                    gvdxcga4.wDcZsq((f6rOkeW2 - i16) - lfEweIeJ4);
                                    gvdxcga4.ezDzCv6 = f6rOkeW2;
                                } else {
                                    int i18 = ws1.f6rOkeW;
                                    gvdxcga4.wDcZsq(PoseTrack_HQZUzW.j8bBm6Bc(str2));
                                    int i19 = gvdxcga4.ezDzCv6;
                                    gvdxcga4.ezDzCv6 = ws1.f6rOkeW(str2, bArr2, i19, bArr2.length - i19);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                throw new orx3nr("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.", (Throwable) e2);
                            }
                        }
                        break;
                    }
                    break;
                case 27:
                    int i20 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    nk1 wG8XtF = sf1Var.wG8XtF(i4);
                    MLInfer_gb1 gb1Var2 = xk1.f6rOkeW;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int DataModel_i21 = 0; DataModel_i21 < list2.size(); DataModel_i21++) {
                            zkVar.UgSSdblux(i20, list2.get(DataModel_i21), wG8XtF);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i22 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    MLInfer_gb1 gb1Var3 = xk1.f6rOkeW;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i23 = 0; i23 < list3.size(); i23++) {
                            gn0 gn0Var3 = (gn0) list3.get(i23);
                            gvdxcga4.wDcZsq((i22 << 3) | 2);
                            gvdxcga4.wDcZsq(gn0Var3.pCMOplmOO());
                            gn0Var3.LyrUgTu(gvdxcga4);
                        }
                        break;
                    }
                    break;
                case 29:
                    xk1.ezDzCv6(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case Token.NEW /* 30 */:
                    xk1.qLct9R1Ik(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case Token.DELPROP /* 31 */:
                    xk1.kYyJL6z(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case 32:
                    xk1.u7AVZt5(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case Token.GETPROP /* 33 */:
                    xk1.f6rOkeW(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case Token.GETPROPNOWARN /* 34 */:
                    xk1.whjgU(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    sf1Var = this;
                case Token.SETPROP /* 35 */:
                    xk1.VqSO4Lt(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.GETELEM /* 36 */:
                    xk1.O6GpiiET(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.SETELEM /* 37 */:
                    xk1.LjzdkTaiR(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.CALL /* 38 */:
                    xk1.ul9uLJUM(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.NAME /* 39 */:
                    xk1.v1apS(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.NUMBER /* 40 */:
                    xk1.rGxYDgGQl(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.STRING /* 41 */:
                    xk1.rj2oTU(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.NULL /* 42 */:
                    xk1.K9OlLG(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.THIS /* 43 */:
                    xk1.ezDzCv6(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.FALSE /* 44 */:
                    xk1.qLct9R1Ik(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case 45:
                    xk1.kYyJL6z(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.SHEQ /* 46 */:
                    xk1.u7AVZt5(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.SHNE /* 47 */:
                    xk1.f6rOkeW(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.REGEXP /* 48 */:
                    xk1.whjgU(iArr[i4], (List) unsafe.getObject(obj, j), zkVar, true);
                    break;
                case Token.BINDNAME /* 49 */:
                    int i24 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    nk1 wG8XtF2 = sf1Var.wG8XtF(i4);
                    MLInfer_gb1 gb1Var4 = xk1.f6rOkeW;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            uj0 uj0Var = (uj0) list4.get(i25);
                            gvdxcga4.wG8XtF(i24, 3);
                            wG8XtF2.UgSSdblux(uj0Var, zkVar);
                            gvdxcga4.wG8XtF(i24, 4);
                        }
                        break;
                    }
                    break;
                case Token.THROW /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        int i26 = i4 / 3;
                        throw cJndfciT.K9OlLG(sf1Var.whjgU[i26 + i26]);
                    }
                    break;
                case Token.RETHROW /* 51 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.kYyJL6z(i6, Double.doubleToRawLongBits(((Double) is1.ul9uLJUM(j, obj)).doubleValue()));
                        break;
                    }
                    break;
                case Token.IN /* 52 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.v1apS(i6, Float.floatToRawIntBits(((Float) is1.ul9uLJUM(j, obj)).floatValue()));
                        break;
                    }
                    break;
                case Token.INSTANCEOF /* 53 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.JDp16(i6, nccOKIk2y(j, obj));
                        break;
                    }
                    break;
                case Token.LOCAL_LOAD /* 54 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.JDp16(i6, nccOKIk2y(j, obj));
                        break;
                    }
                    break;
                case Token.GETVAR /* 55 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.nccOKIk2y(i6, v1apS(j, obj));
                        break;
                    }
                    break;
                case Token.SETVAR /* 56 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.kYyJL6z(i6, nccOKIk2y(j, obj));
                        break;
                    }
                    break;
                case Token.CATCH_SCOPE /* 57 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.v1apS(i6, v1apS(j, obj));
                        break;
                    }
                    break;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        boolean booleanValue = ((Boolean) is1.ul9uLJUM(j, obj)).booleanValue();
                        gvdxcga4.wDcZsq(i6 << 3);
                        gvdxcga4.K9OlLG(booleanValue ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (!(object3 instanceof String)) {
                            gn0 gn0Var4 = (gn0) object3;
                            gvdxcga4.wDcZsq((i6 << 3) | 2);
                            gvdxcga4.wDcZsq(gn0Var4.pCMOplmOO());
                            gn0Var4.LyrUgTu(gvdxcga4);
                            break;
                        } else {
                            String str3 = (String) object3;
                            gvdxcga4.wDcZsq((i6 << 3) | 2);
                            byte[] bArr3 = (byte[]) gvdxcga4.l844Z;
                            int i27 = gvdxcga4.ezDzCv6;
                            try {
                                int lfEweIeJ5 = UI_gvdXcGa4.lfEweIeJ(str3.length() * 3);
                                int lfEweIeJ6 = UI_gvdXcGa4.lfEweIeJ(str3.length());
                                if (lfEweIeJ6 == lfEweIeJ5) {
                                    int i28 = i27 + lfEweIeJ6;
                                    gvdxcga4.ezDzCv6 = i28;
                                    int f6rOkeW3 = ws1.f6rOkeW(str3, bArr3, i28, bArr3.length - i28);
                                    gvdxcga4.ezDzCv6 = i27;
                                    gvdxcga4.wDcZsq((f6rOkeW3 - i27) - lfEweIeJ6);
                                    gvdxcga4.ezDzCv6 = f6rOkeW3;
                                    break;
                                } else {
                                    int i29 = ws1.f6rOkeW;
                                    gvdxcga4.wDcZsq(PoseTrack_HQZUzW.j8bBm6Bc(str3));
                                    int i30 = gvdxcga4.ezDzCv6;
                                    gvdxcga4.ezDzCv6 = ws1.f6rOkeW(str3, bArr3, i30, bArr3.length - i30);
                                    break;
                                }
                            } catch (IndexOutOfBoundsException e3) {
                                throw new orx3nr("CodedOutputStream was writing to a flat byte array and ran out Ads_of space.", (Throwable) e3);
                            }
                        }
                    }
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        zkVar.UgSSdblux(i6, unsafe.getObject(obj, j), sf1Var.wG8XtF(i4));
                        break;
                    }
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gn0 gn0Var5 = (gn0) unsafe.getObject(obj, j);
                        gvdxcga4.wDcZsq((i6 << 3) | 2);
                        gvdxcga4.wDcZsq(gn0Var5.pCMOplmOO());
                        gn0Var5.LyrUgTu(gvdxcga4);
                        break;
                    }
                    break;
                case Token.ENUM_NEXT /* 62 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.YjE2wtb2(i6, v1apS(j, obj));
                        break;
                    }
                    break;
                case Token.ENUM_ID /* 63 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.nccOKIk2y(i6, v1apS(j, obj));
                        break;
                    }
                    break;
                case Token.THISFN /* 64 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.v1apS(i6, v1apS(j, obj));
                        break;
                    }
                    break;
                case Token.RETURN_RESULT /* 65 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        gvdxcga4.kYyJL6z(i6, nccOKIk2y(j, obj));
                        break;
                    }
                    break;
                case Token.ARRAYLIT /* 66 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        int v1apS = v1apS(j, obj);
                        gvdxcga4.YjE2wtb2(i6, (v1apS >> 31) ^ (v1apS + v1apS));
                        break;
                    }
                    break;
                case Token.OBJECTLIT /* 67 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        long nccOKIk2y = nccOKIk2y(j, obj);
                        gvdxcga4.JDp16(i6, (nccOKIk2y >> 63) ^ (nccOKIk2y + nccOKIk2y));
                        break;
                    }
                    break;
                case Token.GET_REF /* 68 */:
                    if (sf1Var.rj2oTU(i6, i4, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        gvdxcga4.wG8XtF(i6, 3);
                        sf1Var.wG8XtF(i4).UgSSdblux((uj0) object4, zkVar);
                        gvdxcga4.wG8XtF(i6, 4);
                        break;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
            sf1Var = this;
        }
    }

    public final boolean VqSO4Lt(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? K9OlLG(i, obj) : (i3 & i4) != 0;
    }

    public final Object YjE2wtb2(int i, Object obj) {
        nk1 wG8XtF = wG8XtF(i);
        int u7AVZt5 = u7AVZt5(i) & 1048575;
        if (!K9OlLG(i, obj)) {
            return wG8XtF.whjgU();
        }
        Object object = AAWjF6fH.getObject(obj, u7AVZt5);
        if (qLct9R1Ik(object)) {
            return object;
        }
        sz0 whjgU = wG8XtF.whjgU();
        if (object != null) {
            wG8XtF.ADIKda(whjgU, object);
        }
        return whjgU;
    }

    public final mi0 efpUr(int i) {
        int i2 = i / 3;
        return (mi0) this.whjgU[i2 + i2 + 1];
    }

    @Override // defpackage.nk1
    public final boolean ezDzCv6(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.HFMOOd6dn) {
            int i6 = this.UgSSdblux[i3];
            int u7AVZt5 = this.u7AVZt5(i6);
            int[] iArr = this.f6rOkeW;
            int i7 = iArr[i6 + 2];
            int Ads_i8 = i7 & 1048575;
            int UI_i9 = 1 << (i7 >>> 20);
            if (Ads_i8 != i5) {
                if (Ads_i8 != 1048575) {
                    i4 = AAWjF6fH.getInt(obj, Ads_i8);
                }
                i2 = i4;
                i = Ads_i8;
            } else {
                i = i5;
                i2 = i4;
            }
            sf1 sf1Var = this;
            Object obj2 = obj;
            if ((268435456 & u7AVZt5) == 0 || sf1Var.VqSO4Lt(obj2, i6, i, i2, UI_i9)) {
                int kYyJL6z = kYyJL6z(u7AVZt5);
                if (kYyJL6z == 9 || kYyJL6z == 17) {
                    if (sf1Var.VqSO4Lt(obj2, i6, i, i2, UI_i9) && !sf1Var.wG8XtF(i6).ezDzCv6(is1.ul9uLJUM(u7AVZt5 & 1048575, obj2))) {
                    }
                    i3++;
                    this = sf1Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else {
                    if (kYyJL6z != 27) {
                        if (kYyJL6z == 60 || kYyJL6z == 68) {
                            if (sf1Var.rj2oTU(iArr[i6], i6, obj2) && !sf1Var.wG8XtF(i6).ezDzCv6(is1.ul9uLJUM(u7AVZt5 & 1048575, obj2))) {
                            }
                        } else if (kYyJL6z != 49) {
                            if (kYyJL6z == 50 && !((ob1) is1.ul9uLJUM(u7AVZt5 & 1048575, obj2)).isEmpty()) {
                                int i10 = i6 / 3;
                                throw cJndfciT.K9OlLG(sf1Var.whjgU[i10 + i10]);
                            }
                        }
                        i3++;
                        this = sf1Var;
                        obj = obj2;
                        i5 = i;
                        i4 = i2;
                    }
                    List list = (List) is1.ul9uLJUM(u7AVZt5 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        nk1 wG8XtF = sf1Var.wG8XtF(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (wG8XtF.ezDzCv6(list.get(i11))) {
                            }
                        }
                    }
                    i3++;
                    this = sf1Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    public final void f6rOkeW(Object obj, int i, Object obj2) {
        if (K9OlLG(i, obj2)) {
            int u7AVZt5 = u7AVZt5(i) & 1048575;
            Unsafe unsafe = AAWjF6fH;
            long j = u7AVZt5;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                Analytics_BvM6dqV.ul9uLJUM(this.f6rOkeW[i], obj2);
                return;
            }
            nk1 wG8XtF = wG8XtF(i);
            if (!K9OlLG(i, obj)) {
                if (qLct9R1Ik(object)) {
                    sz0 whjgU = wG8XtF.whjgU();
                    wG8XtF.ADIKda(whjgU, object);
                    unsafe.putObject(obj, j, whjgU);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                ETXmI(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!qLct9R1Ik(object2)) {
                sz0 whjgU2 = wG8XtF.whjgU();
                wG8XtF.ADIKda(whjgU2, object2);
                unsafe.putObject(obj, j, whjgU2);
                object2 = whjgU2;
            }
            wG8XtF.ADIKda(object2, object);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.nk1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(sz0 sz0Var, sz0 sz0Var2) {
        boolean l844Z;
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i < iArr.length) {
                int u7AVZt5 = u7AVZt5(i);
                int kYyJL6z = kYyJL6z(u7AVZt5);
                if (kYyJL6z <= 50 || kYyJL6z >= 69) {
                    long j = u7AVZt5 & 1048575;
                    switch (kYyJL6z) {
                        case 0:
                            if (!wZgCypW(sz0Var, sz0Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var = is1.ezDzCv6;
                                if (Double.doubleToLongBits(ro1Var.f6rOkeW(j, sz0Var)) != Double.doubleToLongBits(ro1Var.f6rOkeW(j, sz0Var2))) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 1:
                            if (!wZgCypW(sz0Var, sz0Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var2 = is1.ezDzCv6;
                                if (Float.floatToIntBits(ro1Var2.ezDzCv6(j, sz0Var)) != Float.floatToIntBits(ro1Var2.ezDzCv6(j, sz0Var2))) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 2:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.whjgU(j, sz0Var) == is1.whjgU(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 3:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.whjgU(j, sz0Var) == is1.whjgU(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 4:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 5:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.whjgU(j, sz0Var) == is1.whjgU(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 6:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 7:
                            if (!wZgCypW(sz0Var, sz0Var2, i)) {
                                break;
                            } else {
                                ro1 ro1Var3 = is1.ezDzCv6;
                                if (ro1Var3.wZgCypW(j, sz0Var) != ro1Var3.wZgCypW(j, sz0Var2)) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case 8:
                            if (wZgCypW(sz0Var, sz0Var2, i) && xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2))) {
                                break;
                            }
                            break;
                        case 9:
                            if (wZgCypW(sz0Var, sz0Var2, i) && xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2))) {
                                break;
                            }
                            break;
                        case 10:
                            if (wZgCypW(sz0Var, sz0Var2, i) && xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2))) {
                                break;
                            }
                            break;
                        case 11:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 12:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 13:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 14:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.whjgU(j, sz0Var) == is1.whjgU(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 15:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.f6rOkeW(j, sz0Var) == is1.f6rOkeW(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 16:
                            if (wZgCypW(sz0Var, sz0Var2, i) && is1.whjgU(j, sz0Var) == is1.whjgU(j, sz0Var2)) {
                                break;
                            }
                            break;
                        case 17:
                            if (wZgCypW(sz0Var, sz0Var2, i) && xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2))) {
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
                            l844Z = xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2));
                            if (!l844Z) {
                                break;
                            } else {
                                break;
                            }
                        case Token.THROW /* 50 */:
                            l844Z = xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2));
                            if (!l844Z) {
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
                            if (is1.f6rOkeW(j2, sz0Var) == is1.f6rOkeW(j2, sz0Var2) && xk1.l844Z(is1.ul9uLJUM(j, sz0Var), is1.ul9uLJUM(j, sz0Var2))) {
                                break;
                            }
                            break;
                    }
                    return false;
                }
                i += 3;
            } else {
                int i2 = this.pCMOplmOO;
                while (true) {
                    int[] iArr2 = this.UgSSdblux;
                    if (i2 < iArr2.length) {
                        int i3 = iArr2[i2];
                        long j3 = iArr[i3 + 2] & 1048575;
                        if (is1.f6rOkeW(j3, sz0Var) != is1.f6rOkeW(j3, sz0Var2)) {
                            return false;
                        }
                        if (!rj2oTU(0, i3, sz0Var)) {
                            long u7AVZt52 = u7AVZt5(i3) & 1048575;
                            if (!xk1.l844Z(is1.ul9uLJUM(u7AVZt52, sz0Var), is1.ul9uLJUM(u7AVZt52, sz0Var2))) {
                            }
                        }
                        i2++;
                    } else if (sz0Var.zzc.equals(sz0Var2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.nk1
    public final int pCMOplmOO(sz0 sz0Var) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f6rOkeW.length; i6 += 3) {
            int u7AVZt5 = u7AVZt5(i6);
            int kYyJL6z = kYyJL6z(u7AVZt5);
            if (kYyJL6z <= 50 || kYyJL6z >= 69) {
                long j = u7AVZt5 & 1048575;
                int i7 = 37;
                switch (kYyJL6z) {
                    case 0:
                        i = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(is1.ezDzCv6.f6rOkeW(j, sz0Var));
                        byte[] bArr = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 1:
                        i2 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(is1.ezDzCv6.ezDzCv6(j, sz0Var));
                        i5 = i2 + floatToIntBits;
                        break;
                    case 2:
                        i = i5 * 53;
                        doubleToLongBits = is1.whjgU(j, sz0Var);
                        byte[] bArr2 = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 3:
                        i = i5 * 53;
                        doubleToLongBits = is1.whjgU(j, sz0Var);
                        byte[] bArr3 = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 4:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 5:
                        i = i5 * 53;
                        doubleToLongBits = is1.whjgU(j, sz0Var);
                        byte[] bArr4 = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 6:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 7:
                        i = i5 * 53;
                        boolean wZgCypW = is1.ezDzCv6.wZgCypW(j, sz0Var);
                        byte[] bArr5 = x11.f6rOkeW;
                        i3 = wZgCypW ? 1231 : 1237;
                        i5 = i + i3;
                        break;
                    case 8:
                        i2 = i5 * 53;
                        floatToIntBits = ((String) is1.ul9uLJUM(j, sz0Var)).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 9:
                        i4 = i5 * 53;
                        Object ul9uLJUM = is1.ul9uLJUM(j, sz0Var);
                        if (ul9uLJUM != null) {
                            i7 = ul9uLJUM.hashCode();
                        }
                        i5 = i4 + i7;
                        break;
                    case 10:
                        i2 = i5 * 53;
                        floatToIntBits = is1.ul9uLJUM(j, sz0Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 11:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 12:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 13:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 14:
                        i = i5 * 53;
                        doubleToLongBits = is1.whjgU(j, sz0Var);
                        byte[] bArr6 = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 15:
                        i2 = i5 * 53;
                        floatToIntBits = is1.f6rOkeW(j, sz0Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 16:
                        i = i5 * 53;
                        doubleToLongBits = is1.whjgU(j, sz0Var);
                        byte[] bArr7 = x11.f6rOkeW;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 17:
                        i4 = i5 * 53;
                        Object ul9uLJUM2 = is1.ul9uLJUM(j, sz0Var);
                        if (ul9uLJUM2 != null) {
                            i7 = ul9uLJUM2.hashCode();
                        }
                        i5 = i4 + i7;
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
                        floatToIntBits = is1.ul9uLJUM(j, sz0Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case Token.THROW /* 50 */:
                        i2 = i5 * 53;
                        floatToIntBits = is1.ul9uLJUM(j, sz0Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                }
            }
        }
        int Ads_i8 = this.pCMOplmOO;
        while (true) {
            int[] iArr = this.UgSSdblux;
            if (Ads_i8 >= iArr.length) {
                return sz0Var.zzc.hashCode() + (i5 * 53);
            }
            if (!rj2oTU(0, iArr[Ads_i8], sz0Var)) {
                i5 = is1.ul9uLJUM(u7AVZt5(r3) & 1048575, sz0Var).hashCode() + (i5 * 53);
            }
            Ads_i8++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0575, code lost:
    
        r9 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0d59, code lost:
    
        r1 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0d97, code lost:
    
        if (r1 == 1048575) goto L571;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0d99, code lost:
    
        r12.putInt(r9, r1, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d9d, code lost:
    
        r2 = r36.HFMOOd6dn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0da3, code lost:
    
        if (r2 >= r36.pCMOplmOO) goto L699;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0da5, code lost:
    
        r3 = r36.UgSSdblux[r2];
        UI_r6 = r21[r3];
        UI_r6 = defpackage.is1.ul9uLJUM(u7AVZt5(r3) & 1048575, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0db9, code lost:
    
        if (UI_r6 != null) goto L577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x00e6, code lost:
    
        r5 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x00e8, code lost:
    
        r3 = r9;
        r8 = r10;
        r7 = r11;
        r9 = r12;
        UI_r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0dc0, code lost:
    
        if (efpUr(r3) != null) goto L698;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0157, code lost:
    
        r3 = r2;
        r2 = r1;
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0dc5, code lost:
    
        UI_r6 = (defpackage.ob1) UI_r6;
        r3 = r3 / 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0dd0, code lost:
    
        throw defpackage.cJndfciT.K9OlLG(r17[r3 + r3]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0462, code lost:
    
        r8 = r10;
        r7 = r11;
        r9 = r12;
        r3 = r13;
        UI_r6 = r15;
        r15 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0dc2, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x04e0, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0dd3, code lost:
    
        if (r0 != 0) goto L588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0dd5, code lost:
    
        if (r4 != r5) goto L586;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x02fe, code lost:
    
        defpackage.Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0303, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0dd8, code lost:
    
        defpackage.Analytics_BvM6dqV.HFMOOd6dn("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0ddd, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0de4, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:676:0x0368, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0de0, code lost:
    
        if (r4 > r5) goto L592;
     */
    /* JADX WARN: Code restructure failed: missing block: B:692:0x02a7, code lost:
    
        defpackage.Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:693:0x02ac, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0de2, code lost:
    
        if (r15 != r0) goto L592;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0de5, code lost:
    
        defpackage.Analytics_BvM6dqV.HFMOOd6dn("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0de8, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0a42 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0d36 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0d4b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0d54 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:628:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0d66  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int rGxYDgGQl(Object obj, byte[] bArr, int i, int i2, int i3, kk0 kk0Var) {
        int i4;
        int i5;
        int[] iArr;
        Object[] objArr;
        Unsafe unsafe;
        Object obj2;
        int LjzdkTaiR;
        zr1 zr1Var;
        int i6;
        kk0 kk0Var2;
        int i7;
        int Ads_i8;
        byte[] bArr2;
        zr1 zr1Var2;
        Unsafe unsafe2;
        Object obj3;
        int UI_i9;
        byte[] bArr3;
        kk0 kk0Var3;
        int i10;
        int i11;
        int vnhhF08tq;
        int i12;
        byte Ads_b;
        int i13;
        byte[] bArr4;
        Unsafe unsafe3;
        kk0 kk0Var4;
        Object obj4;
        Unsafe unsafe4;
        byte[] bArr5;
        kk0 kk0Var5;
        zr1 zr1Var3;
        int i14;
        int i15;
        int i16;
        zr1 zr1Var4;
        int i17;
        int i18;
        int i19;
        int i20;
        int DeqBrqJkz;
        String str;
        int DataModel_i21;
        int i22;
        int i23;
        zr1 zr1Var5;
        int vnhhF08tq2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        zr1 zr1Var6;
        int i29;
        zr1 zr1Var7;
        zr1 zr1Var8;
        mi0 mi0Var;
        int i30;
        ob1 ob1Var;
        int i31;
        int i32;
        int i33;
        kk0 kk0Var6;
        int i34;
        int wG8XtF;
        int vnhhF08tq3;
        sf1 sf1Var = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        kk0 kk0Var7 = kk0Var;
        if (!qLct9R1Ik(obj5)) {
            Analytics_hLre3N.wZgCypW("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        Unsafe unsafe5 = AAWjF6fH;
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int i42 = 1048575;
            while (true) {
                Object[] objArr2 = sf1Var.whjgU;
                int[] iArr2 = sf1Var.f6rOkeW;
                if (i36 < i35) {
                    int i43 = i36 + 1;
                    int i44 = bArr6[i36];
                    if (i44 < 0) {
                        i43 = PoseTrack_Ws70Ncn.udFZ2CUi(i44, i43, kk0Var7, bArr6);
                        i44 = kk0Var7.f6rOkeW;
                    }
                    int i45 = i43;
                    i41 = i44;
                    int i46 = i41 >>> 3;
                    int i47 = sf1Var.ul9uLJUM;
                    int i48 = sf1Var.ezDzCv6;
                    if (i46 > i37) {
                        int i49 = i38 / 3;
                        if (i46 >= i48 && i46 <= i47) {
                            LjzdkTaiR = sf1Var.LjzdkTaiR(i46, i49);
                            zr1 zr1Var9 = zr1.UgSSdblux;
                            if (LjzdkTaiR != -1) {
                                zr1Var = zr1Var9;
                                i6 = i46;
                                i4 = i3;
                                kk0Var2 = kk0Var7;
                                i5 = i39;
                                iArr = iArr2;
                                objArr = objArr2;
                                i7 = i45;
                                Ads_i8 = 0;
                                unsafe = unsafe5;
                                obj2 = obj5;
                            } else {
                                int i50 = i41 & 7;
                                int DataModel_i51 = iArr2[LjzdkTaiR + 1];
                                int kYyJL6z = kYyJL6z(DataModel_i51);
                                iArr = iArr2;
                                objArr = objArr2;
                                long j = DataModel_i51 & i42;
                                if (kYyJL6z <= 17) {
                                    int UI_i52 = iArr[LjzdkTaiR + 2];
                                    int i53 = 1 << (UI_i52 >>> 20);
                                    int i54 = UI_i52 & i42;
                                    if (i54 != i39) {
                                        int i55 = i42;
                                        if (i39 != i55) {
                                            unsafe5.putInt(obj5, i39, i40);
                                        }
                                        i40 = i54 == i55 ? 0 : unsafe5.getInt(obj5, i54);
                                    } else {
                                        i54 = i39;
                                    }
                                    switch (kYyJL6z) {
                                        case 0:
                                            bArr4 = bArr;
                                            unsafe3 = unsafe5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            i10 = i41;
                                            kk0Var4 = kk0Var;
                                            if (i50 == 1) {
                                                i40 = UI_i9 | i53;
                                                is1.ezDzCv6.pCMOplmOO(obj5, j, Double.longBitsToDouble(PoseTrack_Ws70Ncn.ABtCvv(i7, bArr4)));
                                                i35 = i2;
                                                i36 = i7 + 8;
                                                break;
                                            }
                                            obj4 = obj5;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4 && i4 != 0) {
                                                i35 = i2;
                                                i36 = i7;
                                                break;
                                            } else {
                                                sz0 sz0Var = (sz0) obj2;
                                                zr1Var2 = sz0Var.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                    zr1Var2 = zr1.whjgU();
                                                    sz0Var.zzc = zr1Var2;
                                                }
                                                int i56 = i41;
                                                int nxY6Wnl = PoseTrack_Ws70Ncn.nxY6Wnl(i56, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i56;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl;
                                                bArr6 = bArr;
                                            }
                                        case 1:
                                            bArr4 = bArr;
                                            unsafe3 = unsafe5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            i10 = i41;
                                            kk0Var4 = kk0Var;
                                            if (i50 == 5) {
                                                i36 = i7 + 4;
                                                i40 = UI_i9 | i53;
                                                is1.ezDzCv6.ETXmI(obj5, j, Float.intBitsToFloat(PoseTrack_Ws70Ncn.JDp16(i7, bArr4)));
                                                i35 = i2;
                                                break;
                                            }
                                            obj4 = obj5;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var2 = (sz0) obj2;
                                            zr1Var2 = sz0Var2.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i562 = i41;
                                            int nxY6Wnl2 = PoseTrack_Ws70Ncn.nxY6Wnl(i562, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i562;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl2;
                                            bArr6 = bArr;
                                            break;
                                        case 2:
                                        case 3:
                                            bArr4 = bArr;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            i10 = i41;
                                            kk0Var4 = kk0Var;
                                            if (i50 == 0) {
                                                i40 = UI_i9 | i53;
                                                int w1oFEcp8 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr4, i7, kk0Var4);
                                                unsafe5.putLong(obj5, j, kk0Var4.whjgU);
                                                i35 = i2;
                                                i36 = w1oFEcp8;
                                                break;
                                            }
                                            unsafe3 = unsafe5;
                                            obj4 = obj5;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var22 = (sz0) obj2;
                                            zr1Var2 = sz0Var22.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i5622 = i41;
                                            int nxY6Wnl22 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i5622;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl22;
                                            bArr6 = bArr;
                                            break;
                                        case 4:
                                        case 11:
                                            bArr4 = bArr;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            i10 = i41;
                                            kk0Var4 = kk0Var;
                                            if (i50 == 0) {
                                                i40 = UI_i9 | i53;
                                                i36 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr4, i7, kk0Var4);
                                                unsafe5.putInt(obj5, j, kk0Var4.f6rOkeW);
                                                i35 = i2;
                                                break;
                                            }
                                            unsafe3 = unsafe5;
                                            obj4 = obj5;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var222 = (sz0) obj2;
                                            zr1Var2 = sz0Var222.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i56222 = i41;
                                            int nxY6Wnl222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i56222;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl222;
                                            bArr6 = bArr;
                                            break;
                                        case 5:
                                        case 14:
                                            Unsafe unsafe6 = unsafe5;
                                            Object obj6 = obj5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            i10 = i41;
                                            if (i50 == 1) {
                                                bArr4 = bArr;
                                                unsafe5 = unsafe6;
                                                kk0Var4 = kk0Var;
                                                obj5 = obj6;
                                                unsafe5.putLong(obj5, j, PoseTrack_Ws70Ncn.ABtCvv(i7, bArr));
                                                i35 = i2;
                                                i36 = i7 + 8;
                                                i40 = UI_i9 | i53;
                                                break;
                                            } else {
                                                bArr4 = bArr;
                                                kk0Var4 = kk0Var;
                                                unsafe3 = unsafe6;
                                                obj4 = obj6;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var2222 = (sz0) obj2;
                                                zr1Var2 = sz0Var2222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i562222 = i41;
                                                int nxY6Wnl2222 = PoseTrack_Ws70Ncn.nxY6Wnl(i562222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i562222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl2222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        case 6:
                                        case 13:
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            bArr3 = bArr;
                                            kk0Var3 = kk0Var;
                                            i10 = i41;
                                            if (i50 == 5) {
                                                i36 = i7 + 4;
                                                i11 = UI_i9 | i53;
                                                unsafe2.putInt(obj3, j, PoseTrack_Ws70Ncn.JDp16(i7, bArr3));
                                                bArr6 = bArr3;
                                                kk0Var7 = kk0Var3;
                                                i40 = i11;
                                                obj5 = obj3;
                                                i38 = Ads_i8;
                                                i37 = i46;
                                                i39 = i54;
                                                unsafe5 = unsafe2;
                                                i41 = i10;
                                                i42 = 1048575;
                                                i35 = i2;
                                            } else {
                                                Unsafe unsafe7 = unsafe2;
                                                bArr4 = bArr3;
                                                obj4 = obj3;
                                                unsafe3 = unsafe7;
                                                kk0Var4 = kk0Var3;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var22222 = (sz0) obj2;
                                                zr1Var2 = sz0Var22222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i5622222 = i41;
                                                int nxY6Wnl22222 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i5622222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl22222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        case 7:
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            bArr3 = bArr;
                                            kk0Var3 = kk0Var;
                                            i10 = i41;
                                            if (i50 == 0) {
                                                int i57 = UI_i9 | i53;
                                                int w1oFEcp82 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr3, i7, kk0Var3);
                                                is1.ezDzCv6.UgSSdblux(obj3, j, kk0Var3.whjgU != 0);
                                                i35 = i2;
                                                kk0Var7 = kk0Var3;
                                                i40 = i57;
                                                obj5 = obj3;
                                                i38 = Ads_i8;
                                                i37 = i46;
                                                i39 = i54;
                                                i41 = i10;
                                                i42 = 1048575;
                                                i36 = w1oFEcp82;
                                                bArr6 = bArr3;
                                                unsafe5 = unsafe2;
                                            } else {
                                                Unsafe unsafe72 = unsafe2;
                                                bArr4 = bArr3;
                                                obj4 = obj3;
                                                unsafe3 = unsafe72;
                                                kk0Var4 = kk0Var3;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var222222 = (sz0) obj2;
                                                zr1Var2 = sz0Var222222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i56222222 = i41;
                                                int nxY6Wnl222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i56222222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl222222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        case 8:
                                            unsafe2 = unsafe5;
                                            obj3 = obj5;
                                            Ads_i8 = LjzdkTaiR;
                                            UI_i9 = i40;
                                            i7 = i45;
                                            bArr3 = bArr;
                                            kk0Var3 = kk0Var;
                                            i10 = i41;
                                            if (i50 == 2) {
                                                if ((DataModel_i51 & 536870912) != 0) {
                                                    int i58 = UI_i9 | i53;
                                                    vnhhF08tq = PoseTrack_Ws70Ncn.vnhhF08tq(bArr3, i7, kk0Var3);
                                                    int i59 = kk0Var3.f6rOkeW;
                                                    if (i59 < 0) {
                                                        Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i59 == 0) {
                                                        kk0Var3.ezDzCv6 = "";
                                                        i12 = i58;
                                                    } else {
                                                        int i60 = ws1.f6rOkeW;
                                                        int length = bArr3.length;
                                                        if ((((length - vnhhF08tq) - i59) | vnhhF08tq | i59) < 0) {
                                                            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(vnhhF08tq), Integer.valueOf(i59)));
                                                        }
                                                        int i61 = vnhhF08tq + i59;
                                                        char[] cArr = new char[i59];
                                                        int i62 = 0;
                                                        while (vnhhF08tq < i61) {
                                                            byte b2 = bArr3[vnhhF08tq];
                                                            if (b2 >= 0) {
                                                                vnhhF08tq++;
                                                                cArr[i62] = (char) b2;
                                                                i62++;
                                                            } else {
                                                                while (vnhhF08tq < i61) {
                                                                    int i63 = vnhhF08tq + 1;
                                                                    int i64 = vnhhF08tq;
                                                                    byte b3 = bArr3[i64];
                                                                    if (b3 >= 0) {
                                                                        int i65 = i62 + 1;
                                                                        cArr[i62] = (char) b3;
                                                                        vnhhF08tq = i63;
                                                                        while (true) {
                                                                            i62 = i65;
                                                                            if (vnhhF08tq < i61 && (Ads_b = bArr3[vnhhF08tq]) >= 0) {
                                                                                vnhhF08tq++;
                                                                                i65 = i62 + 1;
                                                                                cArr[i62] = (char) Ads_b;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int i66 = i58;
                                                                        if (b3 >= -32) {
                                                                            if (b3 >= -16) {
                                                                                i13 = i61;
                                                                                if (i63 >= i13 - 2) {
                                                                                    Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                                    return 0;
                                                                                }
                                                                                byte b4 = bArr3[i63];
                                                                                int i67 = i64 + 3;
                                                                                byte b5 = bArr3[i64 + 2];
                                                                                int i68 = i64 + 4;
                                                                                byte MLInfer_b6 = bArr3[i67];
                                                                                if (EffectDef_kkE67MZZm.IexGxNR(b4)) {
                                                                                    break;
                                                                                } else if ((((b4 + 112) + (b3 << 28)) >> 30) == 0 && !EffectDef_kkE67MZZm.IexGxNR(b5) && !EffectDef_kkE67MZZm.IexGxNR(MLInfer_b6)) {
                                                                                    int i69 = ((b3 & 7) << 18) | ((b4 & 63) << 12) | ((b5 & 63) << 6) | (MLInfer_b6 & 63);
                                                                                    cArr[i62] = (char) ((i69 >>> 10) + 55232);
                                                                                    cArr[i62 + 1] = (char) ((i69 & 1023) + 56320);
                                                                                    i62 += 2;
                                                                                    i58 = i66;
                                                                                    vnhhF08tq = i68;
                                                                                }
                                                                            } else {
                                                                                if (i63 >= i61 - 1) {
                                                                                    Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                                    return 0;
                                                                                }
                                                                                int i70 = i62 + 1;
                                                                                int i71 = i64 + 2;
                                                                                byte EffectDef_b7 = bArr3[i63];
                                                                                int i72 = i64 + 3;
                                                                                byte b8 = bArr3[i71];
                                                                                if (!EffectDef_kkE67MZZm.IexGxNR(EffectDef_b7)) {
                                                                                    i13 = i61;
                                                                                    if (b3 == -32) {
                                                                                        if (EffectDef_b7 < -96) {
                                                                                            break;
                                                                                        } else {
                                                                                            b3 = -32;
                                                                                        }
                                                                                    }
                                                                                    if (b3 == -19) {
                                                                                        if (EffectDef_b7 >= -96) {
                                                                                            break;
                                                                                        } else {
                                                                                            b3 = -19;
                                                                                        }
                                                                                    }
                                                                                    if (EffectDef_kkE67MZZm.IexGxNR(b8)) {
                                                                                        break;
                                                                                    } else {
                                                                                        cArr[i62] = (char) (((b3 & 15) << 12) | ((EffectDef_b7 & 63) << 6) | (b8 & 63));
                                                                                        i58 = i66;
                                                                                        vnhhF08tq = i72;
                                                                                        i62 = i70;
                                                                                    }
                                                                                } else {
                                                                                    break;
                                                                                }
                                                                            }
                                                                            i61 = i13;
                                                                        } else {
                                                                            if (i63 >= i61) {
                                                                                Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                                return 0;
                                                                            }
                                                                            int i73 = i62 + 1;
                                                                            int i74 = i64 + 2;
                                                                            byte b9 = bArr3[i63];
                                                                            if (b3 >= -62 && !EffectDef_kkE67MZZm.IexGxNR(b9)) {
                                                                                cArr[i62] = (char) (((b3 & 31) << 6) | (b9 & 63));
                                                                                i58 = i66;
                                                                                vnhhF08tq = i74;
                                                                                i62 = i73;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                i12 = i58;
                                                                kk0Var3.ezDzCv6 = new String(cArr, 0, i62);
                                                                vnhhF08tq = i61;
                                                            }
                                                        }
                                                        while (vnhhF08tq < i61) {
                                                        }
                                                        i12 = i58;
                                                        kk0Var3.ezDzCv6 = new String(cArr, 0, i62);
                                                        vnhhF08tq = i61;
                                                    }
                                                    i11 = i12;
                                                } else {
                                                    vnhhF08tq = PoseTrack_Ws70Ncn.vnhhF08tq(bArr3, i7, kk0Var3);
                                                    int i75 = kk0Var3.f6rOkeW;
                                                    if (i75 < 0) {
                                                        Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    i11 = UI_i9 | i53;
                                                    if (i75 == 0) {
                                                        kk0Var3.ezDzCv6 = "";
                                                    } else {
                                                        kk0Var3.ezDzCv6 = new String(bArr3, vnhhF08tq, i75, StandardCharsets.UTF_8);
                                                        vnhhF08tq += i75;
                                                    }
                                                }
                                                i36 = vnhhF08tq;
                                                unsafe2.putObject(obj3, j, kk0Var3.ezDzCv6);
                                                bArr6 = bArr3;
                                                kk0Var7 = kk0Var3;
                                                i40 = i11;
                                                obj5 = obj3;
                                                i38 = Ads_i8;
                                                i37 = i46;
                                                i39 = i54;
                                                unsafe5 = unsafe2;
                                                i41 = i10;
                                                i42 = 1048575;
                                                i35 = i2;
                                            } else {
                                                Unsafe unsafe722 = unsafe2;
                                                bArr4 = bArr3;
                                                obj4 = obj3;
                                                unsafe3 = unsafe722;
                                                kk0Var4 = kk0Var3;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var2222222 = (sz0) obj2;
                                                zr1Var2 = sz0Var2222222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i562222222 = i41;
                                                int nxY6Wnl2222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i562222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i562222222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl2222222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        case 9:
                                            Object obj7 = obj5;
                                            Unsafe unsafe8 = unsafe5;
                                            Ads_i8 = LjzdkTaiR;
                                            i7 = i45;
                                            if (i50 == 2) {
                                                i40 |= i53;
                                                Object YjE2wtb2 = sf1Var.YjE2wtb2(Ads_i8, obj7);
                                                kk0Var7 = kk0Var;
                                                i35 = i2;
                                                i36 = PoseTrack_Ws70Ncn.EdgpIq(YjE2wtb2, sf1Var.wG8XtF(Ads_i8), bArr, i7, i35, kk0Var7);
                                                sf1Var.yzolvGg(obj7, Ads_i8, YjE2wtb2);
                                                bArr6 = bArr;
                                                obj5 = obj7;
                                                i38 = Ads_i8;
                                                i37 = i46;
                                                i39 = i54;
                                                unsafe5 = unsafe8;
                                                break;
                                            } else {
                                                kk0Var3 = kk0Var;
                                                bArr4 = bArr;
                                                obj4 = obj7;
                                                unsafe3 = unsafe8;
                                                UI_i9 = i40;
                                                i10 = i41;
                                                kk0Var4 = kk0Var3;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var22222222 = (sz0) obj2;
                                                zr1Var2 = sz0Var22222222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i5622222222 = i41;
                                                int nxY6Wnl22222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i5622222222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl22222222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        case 10:
                                            Object obj8 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj8;
                                            bArr5 = bArr;
                                            kk0Var5 = kk0Var;
                                            Ads_i8 = LjzdkTaiR;
                                            i7 = i45;
                                            if (i50 == 2) {
                                                i40 |= i53;
                                                i36 = PoseTrack_Ws70Ncn.wG8XtF(bArr5, i7, kk0Var5);
                                                unsafe4.putObject(obj4, j, kk0Var5.ezDzCv6);
                                                break;
                                            }
                                            UI_i9 = i40;
                                            i10 = i41;
                                            kk0Var4 = kk0Var5;
                                            bArr4 = bArr5;
                                            unsafe3 = unsafe4;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var222222222 = (sz0) obj2;
                                            zr1Var2 = sz0Var222222222.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i56222222222 = i41;
                                            int nxY6Wnl222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i56222222222;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl222222222;
                                            bArr6 = bArr;
                                            break;
                                        case 12:
                                            Object obj9 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj9;
                                            bArr5 = bArr;
                                            kk0Var5 = kk0Var;
                                            Ads_i8 = LjzdkTaiR;
                                            i7 = i45;
                                            if (i50 == 0) {
                                                int vnhhF08tq4 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr5, i7, kk0Var5);
                                                int i76 = kk0Var5.f6rOkeW;
                                                mi0 efpUr = sf1Var.efpUr(Ads_i8);
                                                if ((DataModel_i51 & Integer.MIN_VALUE) == 0 || efpUr == null || efpUr.f6rOkeW(i76)) {
                                                    i40 |= i53;
                                                    unsafe4.putInt(obj4, j, i76);
                                                } else {
                                                    sz0 sz0Var3 = (sz0) obj4;
                                                    zr1 zr1Var10 = sz0Var3.zzc;
                                                    if (zr1Var10 == zr1Var9) {
                                                        zr1Var10 = zr1.whjgU();
                                                        sz0Var3.zzc = zr1Var10;
                                                    }
                                                    zr1Var10.ezDzCv6(i41, Long.valueOf(i76));
                                                }
                                                obj5 = obj4;
                                                unsafe5 = unsafe4;
                                                i36 = vnhhF08tq4;
                                                break;
                                            }
                                            UI_i9 = i40;
                                            i10 = i41;
                                            kk0Var4 = kk0Var5;
                                            bArr4 = bArr5;
                                            unsafe3 = unsafe4;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var2222222222 = (sz0) obj2;
                                            zr1Var2 = sz0Var2222222222.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i562222222222 = i41;
                                            int nxY6Wnl2222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i562222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i562222222222;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl2222222222;
                                            bArr6 = bArr;
                                            break;
                                        case 15:
                                            Object obj10 = obj5;
                                            unsafe4 = unsafe5;
                                            obj4 = obj10;
                                            bArr5 = bArr;
                                            kk0Var5 = kk0Var;
                                            Ads_i8 = LjzdkTaiR;
                                            i7 = i45;
                                            if (i50 == 0) {
                                                i40 |= i53;
                                                i36 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr5, i7, kk0Var5);
                                                unsafe4.putInt(obj4, j, EffectShapeDefinitions.O6GpiiET(kk0Var5.f6rOkeW));
                                                break;
                                            }
                                            UI_i9 = i40;
                                            i10 = i41;
                                            kk0Var4 = kk0Var5;
                                            bArr4 = bArr5;
                                            unsafe3 = unsafe4;
                                            zr1Var = zr1Var9;
                                            i6 = i46;
                                            i4 = i3;
                                            i5 = i54;
                                            kk0Var2 = kk0Var4;
                                            i41 = i10;
                                            i40 = UI_i9;
                                            unsafe = unsafe3;
                                            obj2 = obj4;
                                            bArr2 = bArr4;
                                            if (i41 != i4) {
                                            }
                                            sz0 sz0Var22222222222 = (sz0) obj2;
                                            zr1Var2 = sz0Var22222222222.zzc;
                                            if (zr1Var2 == zr1Var) {
                                            }
                                            int i5622222222222 = i41;
                                            int nxY6Wnl22222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                            sf1Var = this;
                                            kk0Var7 = kk0Var;
                                            i41 = i5622222222222;
                                            i35 = i2;
                                            i37 = i6;
                                            obj5 = obj2;
                                            i38 = Ads_i8;
                                            unsafe5 = unsafe;
                                            i39 = i5;
                                            i42 = 1048575;
                                            i36 = nxY6Wnl22222222222;
                                            bArr6 = bArr;
                                            break;
                                        case 16:
                                            bArr5 = bArr;
                                            kk0Var5 = kk0Var;
                                            Ads_i8 = LjzdkTaiR;
                                            i7 = i45;
                                            if (i50 == 0) {
                                                i40 |= i53;
                                                int w1oFEcp83 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr5, i7, kk0Var5);
                                                long j2 = kk0Var5.whjgU;
                                                unsafe5.putLong(obj5, j, (-(j2 & 1)) ^ (j2 >>> 1));
                                                obj5 = obj5;
                                                unsafe5 = unsafe5;
                                                i35 = i2;
                                                i36 = w1oFEcp83;
                                                break;
                                            } else {
                                                Object obj11 = obj5;
                                                unsafe4 = unsafe5;
                                                obj4 = obj11;
                                                UI_i9 = i40;
                                                i10 = i41;
                                                kk0Var4 = kk0Var5;
                                                bArr4 = bArr5;
                                                unsafe3 = unsafe4;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var222222222222 = (sz0) obj2;
                                                zr1Var2 = sz0Var222222222222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i56222222222222 = i41;
                                                int nxY6Wnl222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i56222222222222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl222222222222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                        default:
                                            if (i50 == 3) {
                                                i40 |= i53;
                                                Object YjE2wtb22 = sf1Var.YjE2wtb2(LjzdkTaiR, obj5);
                                                Ads_i8 = LjzdkTaiR;
                                                i36 = PoseTrack_Ws70Ncn.UhKhm3qDn(YjE2wtb22, sf1Var.wG8XtF(LjzdkTaiR), bArr, i45, i2, (i46 << 3) | 4, kk0Var);
                                                kk0Var5 = kk0Var;
                                                bArr5 = bArr;
                                                sf1Var.yzolvGg(obj5, Ads_i8, YjE2wtb22);
                                                break;
                                            } else {
                                                Ads_i8 = LjzdkTaiR;
                                                bArr4 = bArr;
                                                unsafe3 = unsafe5;
                                                obj4 = obj5;
                                                UI_i9 = i40;
                                                i7 = i45;
                                                i10 = i41;
                                                kk0Var4 = kk0Var;
                                                zr1Var = zr1Var9;
                                                i6 = i46;
                                                i4 = i3;
                                                i5 = i54;
                                                kk0Var2 = kk0Var4;
                                                i41 = i10;
                                                i40 = UI_i9;
                                                unsafe = unsafe3;
                                                obj2 = obj4;
                                                bArr2 = bArr4;
                                                if (i41 != i4) {
                                                }
                                                sz0 sz0Var2222222222222 = (sz0) obj2;
                                                zr1Var2 = sz0Var2222222222222.zzc;
                                                if (zr1Var2 == zr1Var) {
                                                }
                                                int i562222222222222 = i41;
                                                int nxY6Wnl2222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i562222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                                sf1Var = this;
                                                kk0Var7 = kk0Var;
                                                i41 = i562222222222222;
                                                i35 = i2;
                                                i37 = i6;
                                                obj5 = obj2;
                                                i38 = Ads_i8;
                                                unsafe5 = unsafe;
                                                i39 = i5;
                                                i42 = 1048575;
                                                i36 = nxY6Wnl2222222222222;
                                                bArr6 = bArr;
                                            }
                                            break;
                                    }
                                } else {
                                    unsafe = unsafe5;
                                    Object obj12 = obj5;
                                    Ads_i8 = LjzdkTaiR;
                                    i5 = i39;
                                    if (kYyJL6z != 27) {
                                        i41 = i41;
                                        if (kYyJL6z > 49) {
                                            zr1Var3 = zr1Var9;
                                            i16 = i40;
                                            i14 = i45;
                                            i15 = i46;
                                            if (kYyJL6z != 50) {
                                                obj2 = obj;
                                                long j3 = iArr[Ads_i8 + 2] & 1048575;
                                                switch (kYyJL6z) {
                                                    case Token.RETHROW /* 51 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 1) {
                                                            i33 = i32 + 8;
                                                            unsafe.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(PoseTrack_Ws70Ncn.ABtCvv(i32, bArr2))));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                                i7 = i33;
                                                                i40 = i16;
                                                                Ads_i8 = i31;
                                                                i4 = i3;
                                                                break;
                                                            } else {
                                                                i35 = i2;
                                                                bArr6 = bArr2;
                                                                kk0Var7 = kk0Var2;
                                                                i37 = i6;
                                                                obj5 = obj2;
                                                                unsafe5 = unsafe;
                                                                i40 = i16;
                                                                i38 = i31;
                                                                i39 = i5;
                                                                i42 = 1048575;
                                                                i36 = i33;
                                                                sf1Var = this;
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                    case Token.IN /* 52 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 5) {
                                                            i33 = i32 + 4;
                                                            unsafe.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(PoseTrack_Ws70Ncn.JDp16(i32, bArr2))));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.INSTANCEOF /* 53 */:
                                                    case Token.LOCAL_LOAD /* 54 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 0) {
                                                            i33 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr2, i32, kk0Var2);
                                                            unsafe.putObject(obj2, j, Long.valueOf(kk0Var2.whjgU));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.GETVAR /* 55 */:
                                                    case Token.ENUM_NEXT /* 62 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 0) {
                                                            i33 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr2, i32, kk0Var2);
                                                            unsafe.putObject(obj2, j, Integer.valueOf(kk0Var2.f6rOkeW));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.SETVAR /* 56 */:
                                                    case Token.RETURN_RESULT /* 65 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 1) {
                                                            i33 = i32 + 8;
                                                            unsafe.putObject(obj2, j, Long.valueOf(PoseTrack_Ws70Ncn.ABtCvv(i32, bArr2)));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.CATCH_SCOPE /* 57 */:
                                                    case Token.THISFN /* 64 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 5) {
                                                            i33 = i32 + 4;
                                                            unsafe.putObject(obj2, j, Integer.valueOf(PoseTrack_Ws70Ncn.JDp16(i32, bArr2)));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.ENUM_INIT_KEYS /* 58 */:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 0) {
                                                            i33 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr2, i32, kk0Var2);
                                                            unsafe.putObject(obj2, j, Boolean.valueOf(kk0Var2.whjgU != 0));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.ENUM_INIT_VALUES /* 59 */:
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        kk0Var2 = kk0Var;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        if (i50 == 2) {
                                                            int vnhhF08tq5 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr2, i32, kk0Var2);
                                                            int i77 = kk0Var2.f6rOkeW;
                                                            if (i77 == 0) {
                                                                unsafe.putObject(obj2, j, "");
                                                            } else {
                                                                int i78 = vnhhF08tq5 + i77;
                                                                if ((DataModel_i51 & 536870912) != 0 && !ws1.whjgU(bArr2, vnhhF08tq5, i78)) {
                                                                    Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                unsafe.putObject(obj2, j, new String(bArr2, vnhhF08tq5, i77, StandardCharsets.UTF_8));
                                                                vnhhF08tq5 = i78;
                                                            }
                                                            unsafe.putInt(obj2, j3, i6);
                                                            i33 = vnhhF08tq5;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.ENUM_INIT_ARRAY /* 60 */:
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        bArr2 = bArr;
                                                        if (i50 == 2) {
                                                            Object wDcZsq = sf1Var.wDcZsq(i6, Ads_i8, obj2);
                                                            int EdgpIq = PoseTrack_Ws70Ncn.EdgpIq(wDcZsq, sf1Var.wG8XtF(Ads_i8), bArr, i14, i2, kk0Var);
                                                            bArr2 = bArr;
                                                            sf1Var.LyrUgTu(i6, obj2, wDcZsq, Ads_i8);
                                                            i33 = EdgpIq;
                                                            i31 = Ads_i8;
                                                            i32 = i14;
                                                            kk0Var2 = kk0Var;
                                                            if (i33 == i32) {
                                                            }
                                                        } else {
                                                            i31 = Ads_i8;
                                                            i32 = i14;
                                                            kk0Var2 = kk0Var;
                                                            i33 = i32;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        break;
                                                    case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                                                        kk0Var6 = kk0Var;
                                                        i34 = i14;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        bArr2 = bArr;
                                                        if (i50 == 2) {
                                                            wG8XtF = PoseTrack_Ws70Ncn.wG8XtF(bArr2, i34, kk0Var6);
                                                            unsafe.putObject(obj2, j, kk0Var6.ezDzCv6);
                                                            unsafe.putInt(obj2, j3, i6);
                                                            i33 = wG8XtF;
                                                            i31 = Ads_i8;
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            if (i33 == i32) {
                                                            }
                                                        } else {
                                                            i31 = Ads_i8;
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            i33 = i32;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        break;
                                                    case Token.ENUM_ID /* 63 */:
                                                        kk0Var6 = kk0Var;
                                                        i34 = i14;
                                                        i6 = i15;
                                                        bArr2 = bArr;
                                                        i31 = Ads_i8;
                                                        if (i50 == 0) {
                                                            wG8XtF = PoseTrack_Ws70Ncn.vnhhF08tq(bArr2, i34, kk0Var6);
                                                            int i79 = kk0Var6.f6rOkeW;
                                                            Ads_i8 = i31;
                                                            mi0 efpUr2 = sf1Var.efpUr(Ads_i8);
                                                            if (efpUr2 == null || efpUr2.f6rOkeW(i79)) {
                                                                zr1Var = zr1Var3;
                                                                unsafe.putObject(obj2, j, Integer.valueOf(i79));
                                                                unsafe.putInt(obj2, j3, i6);
                                                            } else {
                                                                sz0 sz0Var4 = (sz0) obj2;
                                                                zr1 zr1Var11 = sz0Var4.zzc;
                                                                zr1Var = zr1Var3;
                                                                if (zr1Var11 == zr1Var) {
                                                                    zr1Var11 = zr1.whjgU();
                                                                    sz0Var4.zzc = zr1Var11;
                                                                }
                                                                zr1Var11.ezDzCv6(i41, Long.valueOf(i79));
                                                            }
                                                            i33 = wG8XtF;
                                                            i31 = Ads_i8;
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        zr1Var = zr1Var3;
                                                        i32 = i34;
                                                        kk0Var2 = kk0Var6;
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                    case Token.ARRAYLIT /* 66 */:
                                                        kk0Var6 = kk0Var;
                                                        i34 = i14;
                                                        i6 = i15;
                                                        bArr2 = bArr;
                                                        i31 = Ads_i8;
                                                        if (i50 == 0) {
                                                            vnhhF08tq3 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr2, i34, kk0Var6);
                                                            unsafe.putObject(obj2, j, Integer.valueOf(EffectShapeDefinitions.O6GpiiET(kk0Var6.f6rOkeW)));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            i32 = i34;
                                                            i33 = vnhhF08tq3;
                                                            kk0Var2 = kk0Var6;
                                                            zr1Var = zr1Var3;
                                                            if (i33 == i32) {
                                                            }
                                                        } else {
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            zr1Var = zr1Var3;
                                                            i33 = i32;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        break;
                                                    case Token.OBJECTLIT /* 67 */:
                                                        kk0Var6 = kk0Var;
                                                        i34 = i14;
                                                        i6 = i15;
                                                        bArr2 = bArr;
                                                        if (i50 == 0) {
                                                            vnhhF08tq3 = PoseTrack_Ws70Ncn.w1oFEcp8(bArr2, i34, kk0Var6);
                                                            i31 = Ads_i8;
                                                            long j4 = kk0Var6.whjgU;
                                                            unsafe.putObject(obj2, j, Long.valueOf((j4 >>> 1) ^ (-(j4 & 1))));
                                                            unsafe.putInt(obj2, j3, i6);
                                                            i32 = i34;
                                                            i33 = vnhhF08tq3;
                                                            kk0Var2 = kk0Var6;
                                                            zr1Var = zr1Var3;
                                                            if (i33 == i32) {
                                                            }
                                                        } else {
                                                            i31 = Ads_i8;
                                                            zr1Var = zr1Var3;
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            i33 = i32;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        break;
                                                    case Token.GET_REF /* 68 */:
                                                        if (i50 == 3) {
                                                            i34 = i14;
                                                            i6 = i15;
                                                            Object wDcZsq2 = sf1Var.wDcZsq(i6, Ads_i8, obj2);
                                                            int UhKhm3qDn = PoseTrack_Ws70Ncn.UhKhm3qDn(wDcZsq2, sf1Var.wG8XtF(Ads_i8), bArr, i34, i2, (i41 & (-8)) | 4, kk0Var);
                                                            bArr2 = bArr;
                                                            kk0Var6 = kk0Var;
                                                            sf1Var.LyrUgTu(i6, obj2, wDcZsq2, Ads_i8);
                                                            i33 = UhKhm3qDn;
                                                            i31 = Ads_i8;
                                                            zr1Var = zr1Var3;
                                                            i32 = i34;
                                                            kk0Var2 = kk0Var6;
                                                            if (i33 == i32) {
                                                            }
                                                        } else {
                                                            i6 = i15;
                                                            kk0Var2 = kk0Var;
                                                            i31 = Ads_i8;
                                                            zr1Var = zr1Var3;
                                                            i32 = i14;
                                                            bArr2 = bArr;
                                                            i33 = i32;
                                                            if (i33 == i32) {
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        kk0Var2 = kk0Var;
                                                        i6 = i15;
                                                        zr1Var = zr1Var3;
                                                        i31 = Ads_i8;
                                                        i32 = i14;
                                                        bArr2 = bArr;
                                                        i33 = i32;
                                                        if (i33 == i32) {
                                                        }
                                                        break;
                                                }
                                            } else {
                                                if (i50 == 2) {
                                                    int i80 = Ads_i8 / 3;
                                                    Object obj13 = objArr[i80 + i80];
                                                    Object object = unsafe.getObject(obj, j);
                                                    if (!((ob1) object).ADIKda) {
                                                        ob1 ob1Var2 = ob1.AAWjF6fH;
                                                        if (ob1Var2.isEmpty()) {
                                                            ob1Var = new ob1();
                                                        } else {
                                                            ob1 ob1Var3 = new ob1(ob1Var2);
                                                            ob1Var3.ADIKda = true;
                                                            ob1Var = ob1Var3;
                                                        }
                                                        EffectDef_lpDEzQ097.VIhQS3(ob1Var, object);
                                                        unsafe.putObject(obj, j, ob1Var);
                                                    }
                                                    throw cJndfciT.K9OlLG(obj13);
                                                }
                                                obj2 = obj;
                                                i4 = i3;
                                                kk0Var2 = kk0Var;
                                                i7 = i14;
                                                i40 = i16;
                                                i6 = i15;
                                                zr1Var = zr1Var3;
                                            }
                                        } else {
                                            int i81 = i40;
                                            long j5 = DataModel_i51;
                                            s11 s11Var = (s11) unsafe.getObject(obj12, j);
                                            if (!((wj0) s11Var).ADIKda) {
                                                int size = s11Var.size();
                                                s11Var = s11Var.whjgU(size + size);
                                                unsafe.putObject(obj12, j, s11Var);
                                            }
                                            String str2 = "While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                            switch (kYyJL6z) {
                                                case 18:
                                                case Token.SETPROP /* 35 */:
                                                    zr1Var4 = zr1Var9;
                                                    i17 = i45;
                                                    i18 = i46;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 1) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                        obj2 = obj;
                                                        bArr2 = bArr;
                                                        i4 = i3;
                                                        i7 = i36;
                                                        i40 = i81;
                                                        i6 = i18;
                                                        zr1Var = zr1Var4;
                                                        kk0Var2 = kk0Var;
                                                        break;
                                                    } else {
                                                        obj5 = obj;
                                                        bArr6 = bArr;
                                                        i35 = i2;
                                                        kk0Var7 = kk0Var;
                                                        i38 = Ads_i8;
                                                        unsafe5 = unsafe;
                                                        i40 = i81;
                                                        i37 = i18;
                                                        break;
                                                    }
                                                case 19:
                                                case Token.GETELEM /* 36 */:
                                                    zr1Var4 = zr1Var9;
                                                    i17 = i45;
                                                    i18 = i46;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 5) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case 20:
                                                case 21:
                                                case Token.SETELEM /* 37 */:
                                                case Token.CALL /* 38 */:
                                                    zr1Var4 = zr1Var9;
                                                    i17 = i45;
                                                    i18 = i46;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 0) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case 22:
                                                case 29:
                                                case Token.NAME /* 39 */:
                                                case Token.THIS /* 43 */:
                                                    zr1Var4 = zr1Var9;
                                                    i19 = i41;
                                                    s11 s11Var2 = s11Var;
                                                    i20 = i45;
                                                    i18 = i46;
                                                    if (i50 == 2) {
                                                        DeqBrqJkz = PoseTrack_Ws70Ncn.DeqBrqJkz(bArr, i20, s11Var2, kk0Var);
                                                        int i82 = i20;
                                                        i36 = DeqBrqJkz;
                                                        i17 = i82;
                                                        i41 = i19;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        if (i50 == 0) {
                                                            i41 = i19;
                                                            i17 = i20;
                                                            i36 = PoseTrack_Ws70Ncn.NypfFTf(i19, bArr, i20, i2, s11Var2, kk0Var);
                                                            if (i36 != i17) {
                                                            }
                                                        }
                                                        i41 = i19;
                                                        i17 = i20;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                                case 23:
                                                case 32:
                                                case Token.NUMBER /* 40 */:
                                                case Token.SHEQ /* 46 */:
                                                    zr1Var4 = zr1Var9;
                                                    i19 = i41;
                                                    i20 = i45;
                                                    i18 = i46;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 1) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i41 = i19;
                                                    i17 = i20;
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case 24:
                                                case Token.DELPROP /* 31 */:
                                                case Token.STRING /* 41 */:
                                                case 45:
                                                    s11 s11Var3 = s11Var;
                                                    i20 = i45;
                                                    i18 = i46;
                                                    zr1 zr1Var12 = zr1Var9;
                                                    i19 = i41;
                                                    if (i50 == 2) {
                                                        c01 c01Var = (c01) s11Var3;
                                                        int vnhhF08tq6 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i20, kk0Var);
                                                        int i83 = kk0Var.f6rOkeW;
                                                        if (i83 < 0) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i83 > bArr.length - vnhhF08tq6) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        int i84 = vnhhF08tq6 + i83;
                                                        int i85 = c01Var.QVd7WzeM + (i83 >> 2);
                                                        int length2 = c01Var.AAWjF6fH.length;
                                                        if (i85 <= length2) {
                                                            str = "While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                                            DataModel_i21 = vnhhF08tq6;
                                                            zr1Var4 = zr1Var12;
                                                        } else if (length2 != 0) {
                                                            while (length2 < i85) {
                                                                length2 = np0.UgSSdblux(length2, 3, 2, 1, 10);
                                                                str2 = str2;
                                                                vnhhF08tq6 = vnhhF08tq6;
                                                                zr1Var12 = zr1Var12;
                                                            }
                                                            str = str2;
                                                            DataModel_i21 = vnhhF08tq6;
                                                            zr1Var4 = zr1Var12;
                                                            c01Var.AAWjF6fH = Arrays.copyOf(c01Var.AAWjF6fH, length2);
                                                        } else {
                                                            str = "While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                                            DataModel_i21 = vnhhF08tq6;
                                                            zr1Var4 = zr1Var12;
                                                            c01Var.AAWjF6fH = new int[Math.max(i85, 10)];
                                                        }
                                                        int i86 = DataModel_i21;
                                                        while (i86 < i84) {
                                                            c01Var.ETXmI(PoseTrack_Ws70Ncn.JDp16(i86, bArr));
                                                            i86 += 4;
                                                        }
                                                        if (i86 != i84) {
                                                            Analytics_BvM6dqV.HFMOOd6dn(str);
                                                            return 0;
                                                        }
                                                        i41 = i19;
                                                        i17 = i20;
                                                        i36 = i86;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        zr1Var4 = zr1Var12;
                                                        if (i50 == 5) {
                                                            DeqBrqJkz = i20 + 4;
                                                            c01 c01Var2 = (c01) s11Var3;
                                                            c01Var2.ETXmI(PoseTrack_Ws70Ncn.JDp16(i20, bArr));
                                                            while (DeqBrqJkz < i2) {
                                                                int vnhhF08tq7 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, DeqBrqJkz, kk0Var);
                                                                if (i19 == kk0Var.f6rOkeW) {
                                                                    c01Var2.ETXmI(PoseTrack_Ws70Ncn.JDp16(vnhhF08tq7, bArr));
                                                                    DeqBrqJkz = vnhhF08tq7 + 4;
                                                                } else {
                                                                    int i822 = i20;
                                                                    i36 = DeqBrqJkz;
                                                                    i17 = i822;
                                                                    i41 = i19;
                                                                    if (i36 != i17) {
                                                                    }
                                                                }
                                                            }
                                                            int i8222 = i20;
                                                            i36 = DeqBrqJkz;
                                                            i17 = i8222;
                                                            i41 = i19;
                                                            if (i36 != i17) {
                                                            }
                                                        }
                                                        i41 = i19;
                                                        i17 = i20;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                                case 25:
                                                case Token.NULL /* 42 */:
                                                    i22 = i41;
                                                    i23 = i45;
                                                    i18 = i46;
                                                    zr1Var5 = zr1Var9;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 0) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i41 = i22;
                                                    i17 = i23;
                                                    zr1Var4 = zr1Var5;
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case 26:
                                                    s11 s11Var4 = s11Var;
                                                    i23 = i45;
                                                    i18 = i46;
                                                    zr1Var5 = zr1Var9;
                                                    i22 = i41;
                                                    if (i50 == 2) {
                                                        if ((j5 & 536870912) == 0) {
                                                            vnhhF08tq2 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i23, kk0Var);
                                                            int i87 = kk0Var.f6rOkeW;
                                                            if (i87 < 0) {
                                                                Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i87 == 0) {
                                                                s11Var4.add("");
                                                            } else {
                                                                s11Var4.add(new String(bArr, vnhhF08tq2, i87, StandardCharsets.UTF_8));
                                                                vnhhF08tq2 += i87;
                                                            }
                                                            while (vnhhF08tq2 < i2) {
                                                                int vnhhF08tq8 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq2, kk0Var);
                                                                if (i22 == kk0Var.f6rOkeW) {
                                                                    vnhhF08tq2 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq8, kk0Var);
                                                                    int i88 = kk0Var.f6rOkeW;
                                                                    if (i88 < 0) {
                                                                        Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                        return 0;
                                                                    }
                                                                    if (i88 == 0) {
                                                                        s11Var4.add("");
                                                                    } else {
                                                                        s11Var4.add(new String(bArr, vnhhF08tq2, i88, StandardCharsets.UTF_8));
                                                                        vnhhF08tq2 += i88;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            vnhhF08tq2 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i23, kk0Var);
                                                            int i89 = kk0Var.f6rOkeW;
                                                            if (i89 < 0) {
                                                                Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i89 == 0) {
                                                                s11Var4.add("");
                                                            } else {
                                                                int i90 = vnhhF08tq2 + i89;
                                                                if (!ws1.whjgU(bArr, vnhhF08tq2, i90)) {
                                                                    Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                s11Var4.add(new String(bArr, vnhhF08tq2, i89, StandardCharsets.UTF_8));
                                                                vnhhF08tq2 = i90;
                                                            }
                                                            while (vnhhF08tq2 < i2) {
                                                                int vnhhF08tq9 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq2, kk0Var);
                                                                if (i22 == kk0Var.f6rOkeW) {
                                                                    vnhhF08tq2 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq9, kk0Var);
                                                                    int i91 = kk0Var.f6rOkeW;
                                                                    if (i91 < 0) {
                                                                        Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                        return 0;
                                                                    }
                                                                    if (i91 == 0) {
                                                                        s11Var4.add("");
                                                                    } else {
                                                                        int i92 = vnhhF08tq2 + i91;
                                                                        if (!ws1.whjgU(bArr, vnhhF08tq2, i92)) {
                                                                            Analytics_BvM6dqV.HFMOOd6dn("Protocol message had invalid UTF-8.");
                                                                            return 0;
                                                                        }
                                                                        s11Var4.add(new String(bArr, vnhhF08tq2, i91, StandardCharsets.UTF_8));
                                                                        vnhhF08tq2 = i92;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i36 = vnhhF08tq2;
                                                        i17 = i23;
                                                        i41 = i22;
                                                        zr1Var4 = zr1Var5;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        i41 = i22;
                                                        i17 = i23;
                                                        zr1Var4 = zr1Var5;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                                case 27:
                                                    s11 s11Var5 = s11Var;
                                                    i24 = i41;
                                                    i25 = i45;
                                                    i18 = i46;
                                                    zr1Var5 = zr1Var9;
                                                    if (i50 == 2) {
                                                        i36 = PoseTrack_Ws70Ncn.jFnKp(sf1Var.wG8XtF(Ads_i8), i24, bArr, i25, i2, s11Var5, kk0Var);
                                                        i17 = i25;
                                                        i41 = i24;
                                                        zr1Var4 = zr1Var5;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        i41 = i24;
                                                        i17 = i25;
                                                        zr1Var4 = zr1Var5;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                                case 28:
                                                    s11 s11Var6 = s11Var;
                                                    i24 = i41;
                                                    i25 = i45;
                                                    i18 = i46;
                                                    zr1Var5 = zr1Var9;
                                                    if (i50 == 2) {
                                                        int vnhhF08tq10 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i25, kk0Var);
                                                        int i93 = kk0Var.f6rOkeW;
                                                        if (i93 < 0) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i93 > bArr.length - vnhhF08tq10) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        if (i93 == 0) {
                                                            s11Var6.add(gn0.AAWjF6fH);
                                                        } else {
                                                            s11Var6.add(gn0.VqSO4Lt(bArr, vnhhF08tq10, i93));
                                                            vnhhF08tq10 += i93;
                                                        }
                                                        while (vnhhF08tq10 < i2) {
                                                            int vnhhF08tq11 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq10, kk0Var);
                                                            if (i24 == kk0Var.f6rOkeW) {
                                                                vnhhF08tq10 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq11, kk0Var);
                                                                int i94 = kk0Var.f6rOkeW;
                                                                if (i94 < 0) {
                                                                    Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                    return 0;
                                                                }
                                                                if (i94 > bArr.length - vnhhF08tq10) {
                                                                    Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                                    return 0;
                                                                }
                                                                if (i94 == 0) {
                                                                    s11Var6.add(gn0.AAWjF6fH);
                                                                } else {
                                                                    s11Var6.add(gn0.VqSO4Lt(bArr, vnhhF08tq10, i94));
                                                                    vnhhF08tq10 += i94;
                                                                }
                                                            } else {
                                                                i41 = i24;
                                                                i17 = i25;
                                                                i36 = vnhhF08tq10;
                                                                zr1Var4 = zr1Var5;
                                                                if (i36 != i17) {
                                                                }
                                                            }
                                                        }
                                                        i41 = i24;
                                                        i17 = i25;
                                                        i36 = vnhhF08tq10;
                                                        zr1Var4 = zr1Var5;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    i41 = i24;
                                                    i17 = i25;
                                                    zr1Var4 = zr1Var5;
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case Token.NEW /* 30 */:
                                                case Token.FALSE /* 44 */:
                                                    s11 s11Var7 = s11Var;
                                                    int i95 = i45;
                                                    if (i50 == 2) {
                                                        i27 = PoseTrack_Ws70Ncn.DeqBrqJkz(bArr, i95, s11Var7, kk0Var);
                                                        i26 = i41;
                                                    } else if (i50 == 0) {
                                                        int NypfFTf = PoseTrack_Ws70Ncn.NypfFTf(i41, bArr, i95, i2, s11Var7, kk0Var);
                                                        i95 = i95;
                                                        i26 = i41;
                                                        i27 = NypfFTf;
                                                    } else {
                                                        i18 = i46;
                                                        i17 = i95;
                                                        zr1Var4 = zr1Var9;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    mi0 efpUr3 = sf1Var.efpUr(Ads_i8);
                                                    MLInfer_gb1 gb1Var = xk1.f6rOkeW;
                                                    if (efpUr3 != null) {
                                                        int size2 = s11Var7.size();
                                                        i28 = i27;
                                                        zr1 zr1Var13 = null;
                                                        int i96 = 0;
                                                        int i97 = 0;
                                                        while (i96 < size2) {
                                                            int i98 = i46;
                                                            Integer num = (Integer) s11Var7.get(i96);
                                                            int intValue = num.intValue();
                                                            if (efpUr3.f6rOkeW(intValue)) {
                                                                if (i96 != i97) {
                                                                    s11Var7.set(i97, num);
                                                                }
                                                                i97++;
                                                                i29 = i96;
                                                                zr1Var8 = zr1Var9;
                                                                zr1Var7 = zr1Var13;
                                                                mi0Var = efpUr3;
                                                            } else {
                                                                if (zr1Var13 == null) {
                                                                    sz0 sz0Var5 = (sz0) obj;
                                                                    i29 = i96;
                                                                    zr1Var7 = sz0Var5.zzc;
                                                                    if (zr1Var7 == zr1Var9) {
                                                                        zr1Var7 = zr1.whjgU();
                                                                        sz0Var5.zzc = zr1Var7;
                                                                    }
                                                                    mi0Var = efpUr3;
                                                                    zr1Var8 = zr1Var9;
                                                                } else {
                                                                    i29 = i96;
                                                                    zr1Var7 = zr1Var13;
                                                                    zr1Var8 = zr1Var9;
                                                                    mi0Var = efpUr3;
                                                                }
                                                                zr1Var7.ezDzCv6(i98 << 3, Long.valueOf(intValue));
                                                            }
                                                            mi0 mi0Var2 = mi0Var;
                                                            zr1Var13 = zr1Var7;
                                                            i96 = i29 + 1;
                                                            efpUr3 = mi0Var2;
                                                            zr1Var9 = zr1Var8;
                                                            i46 = i98;
                                                        }
                                                        i18 = i46;
                                                        zr1Var6 = zr1Var9;
                                                        if (i97 != size2) {
                                                            s11Var7.subList(i97, size2).clear();
                                                        }
                                                    } else {
                                                        i28 = i27;
                                                        i18 = i46;
                                                        zr1Var6 = zr1Var9;
                                                    }
                                                    i41 = i26;
                                                    i17 = i95;
                                                    zr1Var4 = zr1Var6;
                                                    i36 = i28;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                case Token.GETPROP /* 33 */:
                                                case Token.SHNE /* 47 */:
                                                    s11 s11Var8 = s11Var;
                                                    i30 = i45;
                                                    if (i50 == 2) {
                                                        c01 c01Var3 = (c01) s11Var8;
                                                        int vnhhF08tq12 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i30, kk0Var);
                                                        int i99 = kk0Var.f6rOkeW;
                                                        if (i99 < 0) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i99 > bArr.length - vnhhF08tq12) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        int i100 = i99 + vnhhF08tq12;
                                                        while (vnhhF08tq12 < i100) {
                                                            vnhhF08tq12 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq12, kk0Var);
                                                            c01Var3.ETXmI(EffectShapeDefinitions.O6GpiiET(kk0Var.f6rOkeW));
                                                        }
                                                        if (vnhhF08tq12 != i100) {
                                                            Analytics_BvM6dqV.HFMOOd6dn("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        i17 = i30;
                                                        i36 = vnhhF08tq12;
                                                        zr1Var4 = zr1Var9;
                                                        i18 = i46;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        if (i50 == 0) {
                                                            c01 c01Var4 = (c01) s11Var8;
                                                            int vnhhF08tq13 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, i30, kk0Var);
                                                            c01Var4.ETXmI(EffectShapeDefinitions.O6GpiiET(kk0Var.f6rOkeW));
                                                            while (vnhhF08tq13 < i2) {
                                                                int vnhhF08tq14 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq13, kk0Var);
                                                                if (i41 == kk0Var.f6rOkeW) {
                                                                    vnhhF08tq13 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, vnhhF08tq14, kk0Var);
                                                                    c01Var4.ETXmI(EffectShapeDefinitions.O6GpiiET(kk0Var.f6rOkeW));
                                                                } else {
                                                                    i17 = i30;
                                                                    zr1Var4 = zr1Var9;
                                                                    i18 = i46;
                                                                    i36 = vnhhF08tq13;
                                                                    if (i36 != i17) {
                                                                    }
                                                                }
                                                            }
                                                            i17 = i30;
                                                            zr1Var4 = zr1Var9;
                                                            i18 = i46;
                                                            i36 = vnhhF08tq13;
                                                            if (i36 != i17) {
                                                            }
                                                        }
                                                        i17 = i30;
                                                        zr1Var4 = zr1Var9;
                                                        i18 = i46;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                                case Token.GETPROPNOWARN /* 34 */:
                                                case Token.REGEXP /* 48 */:
                                                    i30 = i45;
                                                    if (i50 == 2) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    if (i50 == 0) {
                                                        Analytics_hLre3N.K9OlLG();
                                                        return 0;
                                                    }
                                                    i17 = i30;
                                                    zr1Var4 = zr1Var9;
                                                    i18 = i46;
                                                    i36 = i17;
                                                    if (i36 != i17) {
                                                    }
                                                    break;
                                                default:
                                                    if (i50 == 3) {
                                                        int i101 = (i41 & (-8)) | 4;
                                                        nk1 wG8XtF2 = sf1Var.wG8XtF(Ads_i8);
                                                        sz0 whjgU = wG8XtF2.whjgU();
                                                        s11 s11Var9 = s11Var;
                                                        int i102 = i45;
                                                        int UhKhm3qDn2 = PoseTrack_Ws70Ncn.UhKhm3qDn(whjgU, wG8XtF2, bArr, i102, i2, i101, kk0Var);
                                                        int i103 = i101;
                                                        kk0 kk0Var8 = kk0Var;
                                                        wG8XtF2.ul9uLJUM(whjgU);
                                                        kk0Var8.ezDzCv6 = whjgU;
                                                        s11Var9.add(whjgU);
                                                        while (true) {
                                                            if (UhKhm3qDn2 < i2) {
                                                                int i104 = i102;
                                                                int vnhhF08tq15 = PoseTrack_Ws70Ncn.vnhhF08tq(bArr, UhKhm3qDn2, kk0Var8);
                                                                if (i41 == kk0Var8.f6rOkeW) {
                                                                    int i105 = i103;
                                                                    sz0 whjgU2 = wG8XtF2.whjgU();
                                                                    UhKhm3qDn2 = PoseTrack_Ws70Ncn.UhKhm3qDn(whjgU2, wG8XtF2, bArr, vnhhF08tq15, i2, i105, kk0Var);
                                                                    i103 = i105;
                                                                    kk0Var8 = kk0Var;
                                                                    wG8XtF2.ul9uLJUM(whjgU2);
                                                                    kk0Var8.ezDzCv6 = whjgU2;
                                                                    s11Var9.add(whjgU2);
                                                                    i102 = i104;
                                                                } else {
                                                                    i102 = i104;
                                                                }
                                                            }
                                                        }
                                                        i17 = i102;
                                                        zr1Var4 = zr1Var9;
                                                        i18 = i46;
                                                        i36 = UhKhm3qDn2;
                                                        if (i36 != i17) {
                                                        }
                                                    } else {
                                                        zr1Var4 = zr1Var9;
                                                        i17 = i45;
                                                        i18 = i46;
                                                        i36 = i17;
                                                        if (i36 != i17) {
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    } else if (i50 == 2) {
                                        s11 s11Var10 = (s11) unsafe.getObject(obj12, j);
                                        if (!((wj0) s11Var10).ADIKda) {
                                            int size3 = s11Var10.size();
                                            s11Var10 = s11Var10.whjgU(size3 == 0 ? 10 : size3 + size3);
                                            unsafe.putObject(obj12, j, s11Var10);
                                        }
                                        bArr6 = bArr;
                                        i35 = i2;
                                        i36 = PoseTrack_Ws70Ncn.jFnKp(sf1Var.wG8XtF(Ads_i8), i41, bArr6, i45, i35, s11Var10, kk0Var);
                                        i41 = i41;
                                        kk0Var7 = kk0Var;
                                        obj5 = obj;
                                        i38 = Ads_i8;
                                        i37 = i46;
                                        unsafe5 = unsafe;
                                    } else {
                                        obj2 = obj12;
                                        zr1Var3 = zr1Var9;
                                        i41 = i41;
                                        i14 = i45;
                                        i15 = i46;
                                        i16 = i40;
                                        i4 = i3;
                                        kk0Var2 = kk0Var;
                                        i7 = i14;
                                        i40 = i16;
                                        i6 = i15;
                                        zr1Var = zr1Var3;
                                    }
                                    if (i41 != i4) {
                                    }
                                    sz0 sz0Var22222222222222 = (sz0) obj2;
                                    zr1Var2 = sz0Var22222222222222.zzc;
                                    if (zr1Var2 == zr1Var) {
                                    }
                                    int i5622222222222222 = i41;
                                    int nxY6Wnl22222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                                    sf1Var = this;
                                    kk0Var7 = kk0Var;
                                    i41 = i5622222222222222;
                                    i35 = i2;
                                    i37 = i6;
                                    obj5 = obj2;
                                    i38 = Ads_i8;
                                    unsafe5 = unsafe;
                                    i39 = i5;
                                    i42 = 1048575;
                                    i36 = nxY6Wnl22222222222222;
                                    bArr6 = bArr;
                                }
                            }
                            bArr2 = bArr;
                            if (i41 != i4) {
                            }
                            sz0 sz0Var222222222222222 = (sz0) obj2;
                            zr1Var2 = sz0Var222222222222222.zzc;
                            if (zr1Var2 == zr1Var) {
                            }
                            int i56222222222222222 = i41;
                            int nxY6Wnl222222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                            sf1Var = this;
                            kk0Var7 = kk0Var;
                            i41 = i56222222222222222;
                            i35 = i2;
                            i37 = i6;
                            obj5 = obj2;
                            i38 = Ads_i8;
                            unsafe5 = unsafe;
                            i39 = i5;
                            i42 = 1048575;
                            i36 = nxY6Wnl222222222222222;
                            bArr6 = bArr;
                        }
                        LjzdkTaiR = -1;
                        zr1 zr1Var92 = zr1.UgSSdblux;
                        if (LjzdkTaiR != -1) {
                        }
                        bArr2 = bArr;
                        if (i41 != i4) {
                        }
                        sz0 sz0Var2222222222222222 = (sz0) obj2;
                        zr1Var2 = sz0Var2222222222222222.zzc;
                        if (zr1Var2 == zr1Var) {
                        }
                        int i562222222222222222 = i41;
                        int nxY6Wnl2222222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i562222222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                        sf1Var = this;
                        kk0Var7 = kk0Var;
                        i41 = i562222222222222222;
                        i35 = i2;
                        i37 = i6;
                        obj5 = obj2;
                        i38 = Ads_i8;
                        unsafe5 = unsafe;
                        i39 = i5;
                        i42 = 1048575;
                        i36 = nxY6Wnl2222222222222222;
                        bArr6 = bArr;
                    } else {
                        if (i46 >= i48 && i46 <= i47) {
                            LjzdkTaiR = sf1Var.LjzdkTaiR(i46, 0);
                            zr1 zr1Var922 = zr1.UgSSdblux;
                            if (LjzdkTaiR != -1) {
                            }
                            bArr2 = bArr;
                            if (i41 != i4) {
                            }
                            sz0 sz0Var22222222222222222 = (sz0) obj2;
                            zr1Var2 = sz0Var22222222222222222.zzc;
                            if (zr1Var2 == zr1Var) {
                            }
                            int i5622222222222222222 = i41;
                            int nxY6Wnl22222222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i5622222222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                            sf1Var = this;
                            kk0Var7 = kk0Var;
                            i41 = i5622222222222222222;
                            i35 = i2;
                            i37 = i6;
                            obj5 = obj2;
                            i38 = Ads_i8;
                            unsafe5 = unsafe;
                            i39 = i5;
                            i42 = 1048575;
                            i36 = nxY6Wnl22222222222222222;
                            bArr6 = bArr;
                        }
                        LjzdkTaiR = -1;
                        zr1 zr1Var9222 = zr1.UgSSdblux;
                        if (LjzdkTaiR != -1) {
                        }
                        bArr2 = bArr;
                        if (i41 != i4) {
                        }
                        sz0 sz0Var222222222222222222 = (sz0) obj2;
                        zr1Var2 = sz0Var222222222222222222.zzc;
                        if (zr1Var2 == zr1Var) {
                        }
                        int i56222222222222222222 = i41;
                        int nxY6Wnl222222222222222222 = PoseTrack_Ws70Ncn.nxY6Wnl(i56222222222222222222, bArr2, i7, i2, zr1Var2, kk0Var2);
                        sf1Var = this;
                        kk0Var7 = kk0Var;
                        i41 = i56222222222222222222;
                        i35 = i2;
                        i37 = i6;
                        obj5 = obj2;
                        i38 = Ads_i8;
                        unsafe5 = unsafe;
                        i39 = i5;
                        i42 = 1048575;
                        i36 = nxY6Wnl222222222222222222;
                        bArr6 = bArr;
                    }
                } else {
                    i4 = i3;
                    i5 = i39;
                    iArr = iArr2;
                    objArr = objArr2;
                    unsafe = unsafe5;
                    obj2 = obj5;
                }
            }
        }
    }

    public final boolean rj2oTU(int i, int i2, Object obj) {
        return is1.f6rOkeW((long) (this.f6rOkeW[i2 + 2] & 1048575), obj) == i;
    }

    public final int u7AVZt5(int i) {
        return this.f6rOkeW[i + 1];
    }

    @Override // defpackage.nk1
    public final void ul9uLJUM(Object obj) {
        if (!qLct9R1Ik(obj)) {
            return;
        }
        if (obj instanceof sz0) {
            sz0 sz0Var = (sz0) obj;
            sz0Var.HFMOOd6dn();
            sz0Var.zza = 0;
            sz0Var.l844Z();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                zr1 zr1Var = ((sz0) obj).zzc;
                if (zr1Var.l844Z) {
                    zr1Var.l844Z = false;
                    return;
                }
                return;
            }
            int u7AVZt5 = u7AVZt5(i);
            int i2 = 1048575 & u7AVZt5;
            int kYyJL6z = kYyJL6z(u7AVZt5);
            long j = i2;
            if (kYyJL6z != 9) {
                if (kYyJL6z != 60 && kYyJL6z != 68) {
                    switch (kYyJL6z) {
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
                            wj0 wj0Var = (wj0) ((s11) is1.ul9uLJUM(j, obj));
                            if (!wj0Var.ADIKda) {
                                break;
                            } else {
                                wj0Var.ADIKda = false;
                                break;
                            }
                        case Token.THROW /* 50 */:
                            Unsafe unsafe = AAWjF6fH;
                            Object object = unsafe.getObject(obj, j);
                            if (object == null) {
                                break;
                            } else {
                                ((ob1) object).ADIKda = false;
                                unsafe.putObject(obj, j, object);
                                break;
                            }
                    }
                } else if (rj2oTU(iArr[i], i, obj)) {
                    wG8XtF(i).ul9uLJUM(AAWjF6fH.getObject(obj, j));
                }
                i += 3;
            }
            if (K9OlLG(i, obj)) {
                wG8XtF(i).ul9uLJUM(AAWjF6fH.getObject(obj, j));
            }
            i += 3;
        }
    }

    public final Object wDcZsq(int i, int i2, Object obj) {
        nk1 wG8XtF = wG8XtF(i2);
        if (!rj2oTU(i, i2, obj)) {
            return wG8XtF.whjgU();
        }
        Object object = AAWjF6fH.getObject(obj, u7AVZt5(i2) & 1048575);
        if (qLct9R1Ik(object)) {
            return object;
        }
        sz0 whjgU = wG8XtF.whjgU();
        if (object != null) {
            wG8XtF.ADIKda(whjgU, object);
        }
        return whjgU;
    }

    public final nk1 wG8XtF(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.whjgU;
        nk1 nk1Var = (nk1) objArr[i3];
        if (nk1Var != null) {
            return nk1Var;
        }
        nk1 f6rOkeW = gj1.whjgU.f6rOkeW((Class) objArr[i3 + 1]);
        objArr[i3] = f6rOkeW;
        return f6rOkeW;
    }

    public final boolean wZgCypW(sz0 sz0Var, sz0 sz0Var2, int i) {
        return K9OlLG(i, sz0Var) == K9OlLG(i, sz0Var2);
    }

    @Override // defpackage.nk1
    public final sz0 whjgU() {
        return ((sz0) this.l844Z).LyrUgTu();
    }

    public final void yzolvGg(Object obj, int i, Object obj2) {
        AAWjF6fH.putObject(obj, u7AVZt5(i) & 1048575, obj2);
        ETXmI(i, obj);
    }
}
