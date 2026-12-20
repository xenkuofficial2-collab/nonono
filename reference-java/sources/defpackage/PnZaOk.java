package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class PnZaOk implements XLjnt {
    public static final int[] LyrUgTu = new int[0];
    public static final Unsafe wZgCypW = HXfQI.ADIKda();
    public final Z4hjCkg AAWjF6fH;
    public final int ADIKda;
    public final cwpxELat ETXmI;
    public final int[] HFMOOd6dn;
    public final lb71R0A QVd7WzeM;
    public final boolean UgSSdblux;
    public final int ezDzCv6;
    public final int[] f6rOkeW;
    public final AXBD2JJD l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final Object[] whjgU;
    public final S4NHigO yzolvGg;

    public PnZaOk(int[] iArr, Object[] objArr, int i, int i2, AXBD2JJD axbd2jjd, int[] iArr2, int i3, int i4, Z4hjCkg z4hjCkg, lb71R0A lb71r0a, cwpxELat cwpxelat, fuxca fuxcaVar, S4NHigO s4NHigO) {
        this.f6rOkeW = iArr;
        this.whjgU = objArr;
        this.ezDzCv6 = i;
        this.ul9uLJUM = i2;
        this.UgSSdblux = axbd2jjd instanceof b8G2emmL;
        this.HFMOOd6dn = iArr2;
        this.pCMOplmOO = i3;
        this.ADIKda = i4;
        this.AAWjF6fH = z4hjCkg;
        this.QVd7WzeM = lb71r0a;
        this.ETXmI = cwpxelat;
        this.l844Z = axbd2jjd;
        this.yzolvGg = s4NHigO;
    }

    public static int BeCsUfuE(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean K9OlLG(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof b8G2emmL) {
            return ((b8G2emmL) obj).HFMOOd6dn();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PnZaOk LjzdkTaiR(bjlCyw9 bjlcyw9, Z4hjCkg z4hjCkg, lb71R0A lb71r0a, cwpxELat cwpxelat, fuxca fuxcaVar, S4NHigO s4NHigO) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        char charAt2;
        int UI_i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        char charAt9;
        int i16;
        int i17;
        int i18;
        Class<?> cls;
        int i19;
        int objectFieldOffset;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        int i24;
        Field rDKpR1;
        char charAt10;
        int i25;
        int i26;
        Object obj;
        Field rDKpR12;
        Object obj2;
        Field rDKpR13;
        int i27;
        char charAt11;
        int i28;
        char charAt12;
        int i29;
        char charAt13;
        int i30;
        char charAt14;
        String str = bjlcyw9.whjgU;
        int length = str.length();
        int i31 = 55296;
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int charAt15 = str.charAt(i);
        if (charAt15 >= 55296) {
            int i34 = charAt15 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                charAt14 = str.charAt(i33);
                if (charAt14 < 55296) {
                    break;
                }
                i34 |= (charAt14 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            charAt15 = i34 | (charAt14 << i35);
            i33 = i30;
        }
        if (charAt15 == 0) {
            i3 = 0;
            i6 = 0;
            charAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = LyrUgTu;
            i4 = 0;
        } else {
            int i36 = i33 + 1;
            int charAt16 = str.charAt(i33);
            if (charAt16 >= 55296) {
                int i37 = charAt16 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    charAt9 = str.charAt(i36);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i37 |= (charAt9 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                charAt16 = i37 | (charAt9 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int charAt17 = str.charAt(i36);
            if (charAt17 >= 55296) {
                int i40 = charAt17 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    charAt8 = str.charAt(i39);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i40 |= (charAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                charAt17 = i40 | (charAt8 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int charAt18 = str.charAt(i39);
            if (charAt18 >= 55296) {
                int i43 = charAt18 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    charAt7 = str.charAt(i42);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i43 |= (charAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                charAt18 = i43 | (charAt7 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int charAt19 = str.charAt(i42);
            if (charAt19 >= 55296) {
                int i46 = charAt19 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    charAt6 = str.charAt(i45);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i46 |= (charAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                charAt19 = i46 | (charAt6 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            charAt = str.charAt(i45);
            if (charAt >= 55296) {
                int i49 = charAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    charAt5 = str.charAt(i48);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i49 |= (charAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                charAt = i49 | (charAt5 << i50);
                i48 = i11;
            }
            int DataModel_i51 = i48 + 1;
            int charAt20 = str.charAt(i48);
            if (charAt20 >= 55296) {
                int UI_i52 = charAt20 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = DataModel_i51 + 1;
                    charAt4 = str.charAt(DataModel_i51);
                    if (charAt4 < 55296) {
                        break;
                    }
                    UI_i52 |= (charAt4 & 8191) << i53;
                    i53 += 13;
                    DataModel_i51 = i10;
                }
                charAt20 = UI_i52 | (charAt4 << i53);
                DataModel_i51 = i10;
            }
            int i54 = DataModel_i51 + 1;
            int charAt21 = str.charAt(DataModel_i51);
            if (charAt21 >= 55296) {
                int i55 = charAt21 & 8191;
                int i56 = 13;
                while (true) {
                    UI_i9 = i54 + 1;
                    charAt3 = str.charAt(i54);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i55 |= (charAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = UI_i9;
                }
                charAt21 = i55 | (charAt3 << i56);
                i54 = UI_i9;
            }
            int i57 = i54 + 1;
            int charAt22 = str.charAt(i54);
            if (charAt22 >= 55296) {
                int i58 = charAt22 & 8191;
                int i59 = 13;
                while (true) {
                    Ads_i8 = i57 + 1;
                    charAt2 = str.charAt(i57);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i58 |= (charAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = Ads_i8;
                }
                charAt22 = i58 | (charAt2 << i59);
                i57 = Ads_i8;
            }
            int[] iArr2 = new int[charAt22 + charAt20 + charAt21];
            int i60 = (charAt16 * 2) + charAt17;
            int i61 = charAt20;
            i2 = charAt18;
            i3 = i61;
            i4 = charAt16;
            i33 = i57;
            iArr = iArr2;
            i5 = charAt19;
            i6 = i60;
            i7 = charAt22;
        }
        Unsafe unsafe = wZgCypW;
        Object[] objArr = bjlcyw9.ezDzCv6;
        Class<?> cls2 = bjlcyw9.f6rOkeW.getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt * 2];
        int i62 = i7 + i3;
        int i63 = i62;
        int i64 = i7;
        int i65 = 0;
        int i66 = 0;
        while (i33 < length) {
            int i67 = i33 + 1;
            int charAt23 = str.charAt(i33);
            if (charAt23 >= i31) {
                int i68 = charAt23 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i29 = i69 + 1;
                    charAt13 = str.charAt(i69);
                    i16 = length;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i68 |= (charAt13 & 8191) << i70;
                    i70 += 13;
                    i69 = i29;
                    length = i16;
                }
                charAt23 = i68 | (charAt13 << i70);
                i17 = i29;
            } else {
                i16 = length;
                i17 = i67;
            }
            int i71 = i17 + 1;
            int charAt24 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (charAt24 >= 55296) {
                int i72 = charAt24 & 8191;
                int i73 = 13;
                while (true) {
                    i28 = i71 + 1;
                    charAt12 = str.charAt(i71);
                    if (charAt12 < c) {
                        break;
                    }
                    i72 |= (charAt12 & 8191) << i73;
                    i73 += 13;
                    i71 = i28;
                    c = 55296;
                }
                charAt24 = i72 | (charAt12 << i73);
                i71 = i28;
            }
            int i74 = charAt24 & 255;
            int i75 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr4 = iArr3;
            if (i74 >= 51) {
                int i76 = i71 + 1;
                int charAt25 = str.charAt(i71);
                char c2 = 55296;
                if (charAt25 >= 55296) {
                    int i77 = charAt25 & 8191;
                    int i78 = 13;
                    while (true) {
                        i27 = i76 + 1;
                        charAt11 = str.charAt(i76);
                        if (charAt11 < c2) {
                            break;
                        }
                        i77 |= (charAt11 & 8191) << i78;
                        i78 += 13;
                        i76 = i27;
                        c2 = 55296;
                    }
                    charAt25 = i77 | (charAt11 << i78);
                    i76 = i27;
                }
                int i79 = i74 - 51;
                int i80 = i76;
                if (i79 == 9 || i79 == 17) {
                    i26 = i6 + 1;
                    objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i79 == 12 && (v9PYFr2V.f6rOkeW(bjlcyw9.f6rOkeW(), 1) || (charAt24 & 2048) != 0)) {
                        i26 = i6 + 1;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                    }
                    int i81 = charAt25 * 2;
                    obj = objArr3[i81];
                    if (obj instanceof Field) {
                        rDKpR12 = rDKpR1(cls2, (String) obj);
                        objArr3[i81] = rDKpR12;
                    } else {
                        rDKpR12 = (Field) obj;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(rDKpR12);
                    int i82 = i81 + 1;
                    obj2 = objArr3[i82];
                    if (obj2 instanceof Field) {
                        rDKpR13 = rDKpR1(cls2, (String) obj2);
                        objArr3[i82] = rDKpR13;
                    } else {
                        rDKpR13 = (Field) obj2;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(rDKpR13);
                    int i83 = i4;
                    i20 = objectFieldOffset3;
                    i24 = objectFieldOffset2;
                    i18 = i83;
                    i23 = i6;
                    DataModel_i21 = i80;
                    i22 = 0;
                    cls = cls2;
                }
                i6 = i26;
                int i812 = charAt25 * 2;
                obj = objArr3[i812];
                if (obj instanceof Field) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(rDKpR12);
                int i822 = i812 + 1;
                obj2 = objArr3[i822];
                if (obj2 instanceof Field) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(rDKpR13);
                int i832 = i4;
                i20 = objectFieldOffset32;
                i24 = objectFieldOffset22;
                i18 = i832;
                i23 = i6;
                DataModel_i21 = i80;
                i22 = 0;
                cls = cls2;
            } else {
                int i84 = i6 + 1;
                Field rDKpR14 = rDKpR1(cls2, (String) objArr3[i6]);
                if (i74 == 9 || i74 == 17) {
                    i18 = i4;
                    objArr2[((i66 / 3) * 2) + 1] = rDKpR14.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i18 = i4;
                        i25 = i6 + 2;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i84];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        i18 = i4;
                        if (bjlcyw9.f6rOkeW() == 1 || (charAt24 & 2048) != 0) {
                            i25 = i6 + 2;
                            objArr2[((i66 / 3) * 2) + 1] = objArr3[i84];
                        }
                    } else if (i74 == 50) {
                        int i85 = i64 + 1;
                        iArr[i64] = i66;
                        int i86 = (i66 / 3) * 2;
                        int i87 = i6 + 2;
                        objArr2[i86] = objArr3[i84];
                        if ((charAt24 & 2048) != 0) {
                            i19 = i6 + 3;
                            objArr2[i86 + 1] = objArr3[i87];
                            i18 = i4;
                            cls = cls2;
                            i64 = i85;
                        } else {
                            cls = cls2;
                            i19 = i87;
                            i64 = i85;
                            i18 = i4;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(rDKpR14);
                        if ((charAt24 & 4096) != 0 || i74 > 17) {
                            i20 = 1048575;
                            DataModel_i21 = i71;
                            i22 = 0;
                        } else {
                            int i88 = i71 + 1;
                            int charAt26 = str.charAt(i71);
                            if (charAt26 >= 55296) {
                                int i89 = charAt26 & 8191;
                                int i90 = 13;
                                while (true) {
                                    DataModel_i21 = i88 + 1;
                                    charAt10 = str.charAt(i88);
                                    if (charAt10 < 55296) {
                                        break;
                                    }
                                    i89 |= (charAt10 & 8191) << i90;
                                    i90 += 13;
                                    i88 = DataModel_i21;
                                }
                                charAt26 = i89 | (charAt10 << i90);
                            } else {
                                DataModel_i21 = i88;
                            }
                            int i91 = (charAt26 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i91];
                            if (obj3 instanceof Field) {
                                rDKpR1 = (Field) obj3;
                            } else {
                                rDKpR1 = rDKpR1(cls, (String) obj3);
                                objArr3[i91] = rDKpR1;
                            }
                            i20 = (int) unsafe.objectFieldOffset(rDKpR1);
                            i22 = charAt26 % 32;
                        }
                        if (i74 >= 18 || i74 > 49) {
                            i23 = i19;
                            i24 = objectFieldOffset;
                        } else {
                            iArr[i63] = objectFieldOffset;
                            i23 = i19;
                            i24 = objectFieldOffset;
                            i63++;
                        }
                    } else {
                        i18 = i4;
                    }
                    i19 = i25;
                    cls = cls2;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(rDKpR14);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i20 = 1048575;
                    DataModel_i21 = i71;
                    i22 = 0;
                    if (i74 >= 18) {
                    }
                    i23 = i19;
                    i24 = objectFieldOffset;
                }
                cls = cls2;
                i19 = i84;
                objectFieldOffset = (int) unsafe.objectFieldOffset(rDKpR14);
                if ((charAt24 & 4096) != 0) {
                }
                i20 = 1048575;
                DataModel_i21 = i71;
                i22 = 0;
                if (i74 >= 18) {
                }
                i23 = i19;
                i24 = objectFieldOffset;
            }
            int i92 = i66 + 1;
            iArr4[i66] = i75;
            int i93 = i66 + 2;
            String str2 = str;
            iArr4[i92] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i24;
            i66 += 3;
            iArr4[i93] = (i22 << 20) | i20;
            cls2 = cls;
            objArr = objArr3;
            str = str2;
            length = i16;
            i4 = i18;
            i33 = DataModel_i21;
            i31 = 55296;
            i6 = i23;
            iArr3 = iArr4;
        }
        return new PnZaOk(iArr3, objArr2, i2, i5, bjlcyw9.f6rOkeW, iArr, i7, i62, z4hjCkg, lb71r0a, cwpxelat, fuxcaVar, s4NHigO);
    }

    public static long kYyJL6z(int i) {
        return i & 1048575;
    }

    public static long nccOKIk2y(long j, Object obj) {
        return ((Long) HXfQI.ezDzCv6.pCMOplmOO(j, obj)).longValue();
    }

    public static Field rDKpR1(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int u7AVZt5(long j, Object obj) {
        return ((Integer) HXfQI.ezDzCv6.pCMOplmOO(j, obj)).intValue();
    }

    public final boolean AAWjF6fH(b8G2emmL b8g2emml, b8G2emmL b8g2emml2, int i) {
        return LyrUgTu(i, b8g2emml) == LyrUgTu(i, b8g2emml2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0329 A[SYNTHETIC] */
    @Override // defpackage.XLjnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int ADIKda(b8G2emmL b8g2emml) {
        int i;
        int pCMOplmOO;
        int pCMOplmOO2;
        int pCMOplmOO3;
        int AAWjF6fH;
        int pCMOplmOO4;
        int AAWjF6fH2;
        int pCMOplmOO5;
        int pCMOplmOO6;
        int UgSSdblux;
        int i2;
        int ezDzCv6;
        int i3;
        int i4;
        int pCMOplmOO7;
        int size;
        int ADIKda;
        int pCMOplmOO8;
        int pCMOplmOO9;
        int size2;
        int pCMOplmOO10;
        int ADIKda2;
        int i5;
        int i6;
        int i7;
        int AAWjF6fH3;
        int size3;
        int ADIKda3;
        z7RU7NG z7ru7ng;
        int AAWjF6fH4;
        int size4;
        int ADIKda4;
        int pCMOplmOO11;
        int pCMOplmOO12;
        int pCMOplmOO13;
        int AAWjF6fH5;
        int pCMOplmOO14;
        int AAWjF6fH6;
        int pCMOplmOO15;
        int ADIKda5;
        PnZaOk pnZaOk = this;
        b8G2emmL b8g2emml2 = b8g2emml;
        Unsafe unsafe = wZgCypW;
        int Ads_i8 = 1048575;
        int UI_i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = pnZaOk.f6rOkeW;
            if (i10 >= iArr.length) {
                pnZaOk.ETXmI.getClass();
                return b8g2emml2.unknownFields.whjgU() + i12;
            }
            int jFnKp = pnZaOk.jFnKp(i10);
            int BeCsUfuE = BeCsUfuE(jFnKp);
            int i13 = iArr[i10];
            int i14 = iArr[i10 + 2];
            int i15 = i14 & Ads_i8;
            int i16 = 1;
            if (BeCsUfuE <= 17) {
                if (i15 != UI_i9) {
                    i11 = i15 == Ads_i8 ? 0 : unsafe.getInt(b8g2emml2, i15);
                    UI_i9 = i15;
                }
                i = 1 << (i14 >>> 20);
            } else {
                i = 0;
            }
            long j = jFnKp & Ads_i8;
            if (BeCsUfuE >= YWflgJ.AAWjF6fH.ADIKda) {
                int i17 = YWflgJ.QVd7WzeM.ADIKda;
            }
            char c = '?';
            switch (BeCsUfuE) {
                case 0:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO = AWlPVa7dD.pCMOplmOO(i13) + 8;
                        i12 += pCMOplmOO;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    } else {
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                case 1:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO6 = pCMOplmOO2 + 4;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 2:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        long j2 = unsafe.getLong(b8g2emml2, j);
                        pCMOplmOO3 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH = AWlPVa7dD.AAWjF6fH(j2);
                        i12 += AAWjF6fH + pCMOplmOO3;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 3:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        long j3 = unsafe.getLong(b8g2emml2, j);
                        pCMOplmOO3 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH = AWlPVa7dD.AAWjF6fH(j3);
                        i12 += AAWjF6fH + pCMOplmOO3;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 4:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        int i18 = unsafe.getInt(b8g2emml2, j);
                        pCMOplmOO4 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(i18);
                        UgSSdblux = AAWjF6fH2 + pCMOplmOO4;
                        i12 += UgSSdblux;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 5:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO5 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO6 = pCMOplmOO5 + 8;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 6:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO6 = pCMOplmOO2 + 4;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 7:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO6 = AWlPVa7dD.pCMOplmOO(i13) + 1;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 8:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        Object object = unsafe.getObject(b8g2emml2, j);
                        i12 = (object instanceof T7GWHzI ? AWlPVa7dD.UgSSdblux(i13, (T7GWHzI) object) : AWlPVa7dD.HFMOOd6dn((String) object) + AWlPVa7dD.pCMOplmOO(i13)) + i12;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 9:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        Object object2 = unsafe.getObject(b8g2emml2, j);
                        XLjnt yzolvGg = pnZaOk.yzolvGg(i10);
                        Class cls = KdXDG4.f6rOkeW;
                        int pCMOplmOO16 = AWlPVa7dD.pCMOplmOO(i13);
                        int f6rOkeW = ((AXBD2JJD) object2).f6rOkeW(yzolvGg);
                        i12 += AWlPVa7dD.ADIKda(f6rOkeW) + f6rOkeW + pCMOplmOO16;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 10:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        UgSSdblux = AWlPVa7dD.UgSSdblux(i13, (T7GWHzI) unsafe.getObject(b8g2emml2, j));
                        i12 += UgSSdblux;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 11:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        int i19 = unsafe.getInt(b8g2emml2, j);
                        pCMOplmOO4 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH2 = AWlPVa7dD.ADIKda(i19);
                        UgSSdblux = AAWjF6fH2 + pCMOplmOO4;
                        i12 += UgSSdblux;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 12:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        int i20 = unsafe.getInt(b8g2emml2, j);
                        pCMOplmOO4 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(i20);
                        UgSSdblux = AAWjF6fH2 + pCMOplmOO4;
                        i12 += UgSSdblux;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 13:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO6 = pCMOplmOO2 + 4;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 14:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO5 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO6 = pCMOplmOO5 + 8;
                        i12 += pCMOplmOO6;
                    }
                    pnZaOk = this;
                    b8g2emml2 = b8g2emml;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 15:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        int DataModel_i21 = unsafe.getInt(b8g2emml2, j);
                        pCMOplmOO4 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH2 = AWlPVa7dD.ADIKda((DataModel_i21 >> 31) ^ (DataModel_i21 << 1));
                        UgSSdblux = AAWjF6fH2 + pCMOplmOO4;
                        i12 += UgSSdblux;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 16:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        long j4 = unsafe.getLong(b8g2emml2, j);
                        pCMOplmOO3 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH = AWlPVa7dD.AAWjF6fH((j4 >> 63) ^ (j4 << 1));
                        i12 += AAWjF6fH + pCMOplmOO3;
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 17:
                    if (pnZaOk.wZgCypW(b8g2emml2, i10, UI_i9, i11, i)) {
                        pCMOplmOO = ((AXBD2JJD) unsafe.getObject(b8g2emml2, j)).f6rOkeW(pnZaOk.yzolvGg(i10)) + (AWlPVa7dD.pCMOplmOO(i13) * 2);
                        i12 += pCMOplmOO;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    } else {
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                case 18:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.ezDzCv6((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 19:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.whjgU((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 20:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls2 = KdXDG4.f6rOkeW;
                    if (list.size() != 0) {
                        pCMOplmOO7 = (AWlPVa7dD.pCMOplmOO(i13) * list.size()) + KdXDG4.l844Z(list);
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 21:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list2 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls3 = KdXDG4.f6rOkeW;
                    size = list2.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.ADIKda(list2);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 22:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list3 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls4 = KdXDG4.f6rOkeW;
                    size = list3.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.ul9uLJUM(list3);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 23:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.ezDzCv6((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 24:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.whjgU((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 25:
                    i2 = UI_i9;
                    i3 = i11;
                    List list4 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls5 = KdXDG4.f6rOkeW;
                    int size5 = list4.size();
                    i12 += size5 == 0 ? 0 : (AWlPVa7dD.pCMOplmOO(i13) + 1) * size5;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 26:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list5 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls6 = KdXDG4.f6rOkeW;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        pCMOplmOO7 = AWlPVa7dD.pCMOplmOO(i13) * size6;
                        for (int i22 = 0; i22 < size6; i22++) {
                            Object obj = list5.get(i22);
                            if (obj instanceof T7GWHzI) {
                                int size7 = ((T7GWHzI) obj).size();
                                pCMOplmOO7 = AWlPVa7dD.ADIKda(size7) + size7 + pCMOplmOO7;
                            } else {
                                pCMOplmOO7 = AWlPVa7dD.HFMOOd6dn((String) obj) + pCMOplmOO7;
                            }
                        }
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 27:
                    i2 = UI_i9;
                    i3 = i11;
                    List list6 = (List) unsafe.getObject(b8g2emml2, j);
                    XLjnt yzolvGg2 = pnZaOk.yzolvGg(i10);
                    Class cls7 = KdXDG4.f6rOkeW;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        pCMOplmOO9 = 0;
                    } else {
                        pCMOplmOO9 = AWlPVa7dD.pCMOplmOO(i13) * size8;
                        for (int i23 = 0; i23 < size8; i23++) {
                            int f6rOkeW2 = ((AXBD2JJD) list6.get(i23)).f6rOkeW(yzolvGg2);
                            pCMOplmOO9 += AWlPVa7dD.ADIKda(f6rOkeW2) + f6rOkeW2;
                        }
                    }
                    i12 += pCMOplmOO9;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 28:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list7 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls8 = KdXDG4.f6rOkeW;
                    int size9 = list7.size();
                    if (size9 != 0) {
                        pCMOplmOO7 = AWlPVa7dD.pCMOplmOO(i13) * size9;
                        for (int i24 = 0; i24 < list7.size(); i24++) {
                            int size10 = ((T7GWHzI) list7.get(i24)).size();
                            pCMOplmOO7 += AWlPVa7dD.ADIKda(size10) + size10;
                        }
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 29:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list8 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls9 = KdXDG4.f6rOkeW;
                    size = list8.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.pCMOplmOO(list8);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NEW /* 30 */:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list9 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls10 = KdXDG4.f6rOkeW;
                    size = list9.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.f6rOkeW(list9);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.DELPROP /* 31 */:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.whjgU((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 32:
                    i2 = UI_i9;
                    ezDzCv6 = KdXDG4.ezDzCv6((List) unsafe.getObject(b8g2emml2, j), i13);
                    i12 += ezDzCv6;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETPROP /* 33 */:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list10 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls11 = KdXDG4.f6rOkeW;
                    size = list10.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.UgSSdblux(list10);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETPROPNOWARN /* 34 */:
                    i2 = UI_i9;
                    i3 = i11;
                    i4 = 0;
                    List list11 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls12 = KdXDG4.f6rOkeW;
                    size = list11.size();
                    if (size != 0) {
                        ADIKda = KdXDG4.HFMOOd6dn(list11);
                        pCMOplmOO8 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO7 = (pCMOplmOO8 * size) + ADIKda;
                        i12 += pCMOplmOO7;
                        i11 = i3;
                        UI_i9 = i2;
                        i10 += 3;
                        Ads_i8 = 1048575;
                    }
                    pCMOplmOO7 = i4;
                    i12 += pCMOplmOO7;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETPROP /* 35 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list12 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls13 = KdXDG4.f6rOkeW;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETELEM /* 36 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list13 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls14 = KdXDG4.f6rOkeW;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETELEM /* 37 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.l844Z((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.CALL /* 38 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.ADIKda((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NAME /* 39 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.ul9uLJUM((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NUMBER /* 40 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list14 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls15 = KdXDG4.f6rOkeW;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.STRING /* 41 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list15 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls16 = KdXDG4.f6rOkeW;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NULL /* 42 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list16 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls17 = KdXDG4.f6rOkeW;
                    size2 = list16.size();
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.THIS /* 43 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.pCMOplmOO((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.FALSE /* 44 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.f6rOkeW((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 45:
                    i2 = UI_i9;
                    i3 = i11;
                    List list17 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls18 = KdXDG4.f6rOkeW;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SHEQ /* 46 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list18 = (List) unsafe.getObject(b8g2emml2, j);
                    Class cls19 = KdXDG4.f6rOkeW;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SHNE /* 47 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.UgSSdblux((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.REGEXP /* 48 */:
                    i2 = UI_i9;
                    i3 = i11;
                    size2 = KdXDG4.HFMOOd6dn((List) unsafe.getObject(b8g2emml2, j));
                    if (size2 > 0) {
                        pCMOplmOO10 = AWlPVa7dD.pCMOplmOO(i13);
                        ADIKda2 = AWlPVa7dD.ADIKda(size2);
                        i12 += ADIKda2 + pCMOplmOO10 + size2;
                    }
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.BINDNAME /* 49 */:
                    i2 = UI_i9;
                    i3 = i11;
                    List list19 = (List) unsafe.getObject(b8g2emml2, j);
                    XLjnt yzolvGg3 = pnZaOk.yzolvGg(i10);
                    Class cls20 = KdXDG4.f6rOkeW;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i25 = 0; i25 < size11; i25++) {
                            i5 += ((AXBD2JJD) list19.get(i25)).f6rOkeW(yzolvGg3) + (AWlPVa7dD.pCMOplmOO(i13) * 2);
                        }
                    }
                    i12 += i5;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.THROW /* 50 */:
                    Object object3 = unsafe.getObject(b8g2emml2, j);
                    Object obj2 = pnZaOk.whjgU[(i10 / 3) * 2];
                    pnZaOk.yzolvGg.getClass();
                    rnbX1nxIf rnbx1nxif = (rnbX1nxIf) object3;
                    sWoMleR swomler = (sWoMleR) obj2;
                    if (!rnbx1nxif.isEmpty()) {
                        i6 = 0;
                        for (Map.Entry entry : rnbx1nxif.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            swomler.getClass();
                            int pCMOplmOO17 = AWlPVa7dD.pCMOplmOO(i13);
                            UI_un0 un0Var = swomler.f6rOkeW;
                            char c2 = c;
                            z7RU7NG z7ru7ng2 = (z7RU7NG) un0Var.AAWjF6fH;
                            int i26 = LzC9CCYs.ezDzCv6;
                            int pCMOplmOO18 = AWlPVa7dD.pCMOplmOO(i16);
                            int i27 = i16;
                            ahnVdDY ahnvddy = z7RU7NG.ETXmI;
                            if (z7ru7ng2 == ahnvddy) {
                                pCMOplmOO18 *= 2;
                            }
                            int i28 = UI_i9;
                            switch (z7ru7ng2.ordinal()) {
                                case 0:
                                    i7 = i11;
                                    ((Double) key).getClass();
                                    AAWjF6fH3 = 8;
                                    int i29 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                        pCMOplmOO19 *= 2;
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            AAWjF6fH4 = 8;
                                            int i30 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30) + i30 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 1:
                                            ((Float) value).getClass();
                                            AAWjF6fH4 = 4;
                                            int i302 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302) + i302 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 2:
                                            AAWjF6fH4 = AWlPVa7dD.AAWjF6fH(((Long) value).longValue());
                                            int i3022 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i3022) + i3022 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 3:
                                            AAWjF6fH4 = AWlPVa7dD.AAWjF6fH(((Long) value).longValue());
                                            int i30222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30222) + i30222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 4:
                                            AAWjF6fH4 = AWlPVa7dD.AAWjF6fH(((Integer) value).intValue());
                                            int i302222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302222) + i302222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 5:
                                            ((Long) value).getClass();
                                            AAWjF6fH4 = 8;
                                            int i3022222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i3022222) + i3022222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 6:
                                            ((Integer) value).getClass();
                                            AAWjF6fH4 = 4;
                                            int i30222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30222222) + i30222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            AAWjF6fH4 = i27;
                                            int i302222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302222222) + i302222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 8:
                                            if (value instanceof T7GWHzI) {
                                                size4 = ((T7GWHzI) value).size();
                                                ADIKda4 = AWlPVa7dD.ADIKda(size4);
                                                AAWjF6fH4 = size4 + ADIKda4;
                                                int i3022222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                                i6 += AWlPVa7dD.ADIKda(i3022222222) + i3022222222 + pCMOplmOO17;
                                                i11 = i7;
                                                c = c2;
                                                i16 = i27;
                                                UI_i9 = i28;
                                            } else {
                                                AAWjF6fH4 = AWlPVa7dD.HFMOOd6dn((String) value);
                                                int i30222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                                i6 += AWlPVa7dD.ADIKda(i30222222222) + i30222222222 + pCMOplmOO17;
                                                i11 = i7;
                                                c = c2;
                                                i16 = i27;
                                                UI_i9 = i28;
                                            }
                                        case 9:
                                            AAWjF6fH4 = ((b8G2emmL) ((AXBD2JJD) value)).f6rOkeW(null);
                                            int i302222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302222222222) + i302222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 10:
                                            size4 = ((b8G2emmL) ((AXBD2JJD) value)).f6rOkeW(null);
                                            ADIKda4 = AWlPVa7dD.ADIKda(size4);
                                            AAWjF6fH4 = size4 + ADIKda4;
                                            int i3022222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i3022222222222) + i3022222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 11:
                                            if (value instanceof T7GWHzI) {
                                                size4 = ((T7GWHzI) value).size();
                                                ADIKda4 = AWlPVa7dD.ADIKda(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                ADIKda4 = AWlPVa7dD.ADIKda(size4);
                                            }
                                            AAWjF6fH4 = size4 + ADIKda4;
                                            int i30222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30222222222222) + i30222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 12:
                                            AAWjF6fH4 = AWlPVa7dD.ADIKda(((Integer) value).intValue());
                                            int i302222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302222222222222) + i302222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 13:
                                            AAWjF6fH4 = AWlPVa7dD.AAWjF6fH(((Integer) value).intValue());
                                            int i3022222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i3022222222222222) + i3022222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 14:
                                            ((Integer) value).getClass();
                                            AAWjF6fH4 = 4;
                                            int i30222222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30222222222222222) + i30222222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 15:
                                            ((Long) value).getClass();
                                            AAWjF6fH4 = 8;
                                            int i302222222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i302222222222222222) + i302222222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            AAWjF6fH4 = AWlPVa7dD.ADIKda((intValue >> 31) ^ (intValue << 1));
                                            int i3022222222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i3022222222222222222) + i3022222222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            AAWjF6fH4 = AWlPVa7dD.AAWjF6fH((longValue << i27) ^ (longValue >> c2));
                                            int i30222222222222222222 = AAWjF6fH4 + pCMOplmOO19 + i29;
                                            i6 += AWlPVa7dD.ADIKda(i30222222222222222222) + i30222222222222222222 + pCMOplmOO17;
                                            i11 = i7;
                                            c = c2;
                                            i16 = i27;
                                            UI_i9 = i28;
                                        default:
                                            MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                case 1:
                                    i7 = i11;
                                    ((Float) key).getClass();
                                    AAWjF6fH3 = 4;
                                    int i292 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 2:
                                    i7 = i11;
                                    AAWjF6fH3 = AWlPVa7dD.AAWjF6fH(((Long) key).longValue());
                                    int i2922 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO1922 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 3:
                                    i7 = i11;
                                    AAWjF6fH3 = AWlPVa7dD.AAWjF6fH(((Long) key).longValue());
                                    int i29222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 4:
                                    i7 = i11;
                                    AAWjF6fH3 = AWlPVa7dD.AAWjF6fH(((Integer) key).intValue());
                                    int i292222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 5:
                                    i7 = i11;
                                    ((Long) key).getClass();
                                    AAWjF6fH3 = 8;
                                    int i2922222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO1922222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 6:
                                    i7 = i11;
                                    ((Integer) key).getClass();
                                    AAWjF6fH3 = 4;
                                    int i29222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 7:
                                    i7 = i11;
                                    ((Boolean) key).getClass();
                                    AAWjF6fH3 = i27;
                                    int i292222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 8:
                                    i7 = i11;
                                    if (key instanceof T7GWHzI) {
                                        size3 = ((T7GWHzI) key).size();
                                        ADIKda3 = AWlPVa7dD.ADIKda(size3);
                                        AAWjF6fH3 = ADIKda3 + size3;
                                        int i2922222222 = AAWjF6fH3 + pCMOplmOO18;
                                        z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                        int pCMOplmOO1922222222 = AWlPVa7dD.pCMOplmOO(2);
                                        if (z7ru7ng == ahnvddy) {
                                        }
                                        switch (z7ru7ng.ordinal()) {
                                        }
                                    } else {
                                        AAWjF6fH3 = AWlPVa7dD.HFMOOd6dn((String) key);
                                        int i29222222222 = AAWjF6fH3 + pCMOplmOO18;
                                        z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                        int pCMOplmOO19222222222 = AWlPVa7dD.pCMOplmOO(2);
                                        if (z7ru7ng == ahnvddy) {
                                        }
                                        switch (z7ru7ng.ordinal()) {
                                        }
                                    }
                                case 9:
                                    i7 = i11;
                                    AAWjF6fH3 = ((b8G2emmL) ((AXBD2JJD) key)).f6rOkeW(null);
                                    int i292222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 10:
                                    i7 = i11;
                                    int f6rOkeW3 = ((b8G2emmL) ((AXBD2JJD) key)).f6rOkeW(null);
                                    AAWjF6fH3 = AWlPVa7dD.ADIKda(f6rOkeW3) + f6rOkeW3;
                                    int i2922222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO1922222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 11:
                                    i7 = i11;
                                    if (key instanceof T7GWHzI) {
                                        size3 = ((T7GWHzI) key).size();
                                        ADIKda3 = AWlPVa7dD.ADIKda(size3);
                                    } else {
                                        size3 = ((byte[]) key).length;
                                        ADIKda3 = AWlPVa7dD.ADIKda(size3);
                                    }
                                    AAWjF6fH3 = ADIKda3 + size3;
                                    int i29222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 12:
                                    i7 = i11;
                                    AAWjF6fH3 = AWlPVa7dD.ADIKda(((Integer) key).intValue());
                                    int i292222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 13:
                                    i7 = i11;
                                    AAWjF6fH3 = AWlPVa7dD.AAWjF6fH(((Integer) key).intValue());
                                    int i2922222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO1922222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    i7 = i11;
                                    AAWjF6fH3 = 4;
                                    int i29222222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19222222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    i7 = i11;
                                    AAWjF6fH3 = 8;
                                    int i292222222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO192222222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    AAWjF6fH3 = AWlPVa7dD.ADIKda((intValue2 >> 31) ^ (intValue2 << 1));
                                    i7 = i11;
                                    int i2922222222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO1922222222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    AAWjF6fH3 = AWlPVa7dD.AAWjF6fH((longValue2 << i27) ^ (longValue2 >> c2));
                                    i7 = i11;
                                    int i29222222222222222222 = AAWjF6fH3 + pCMOplmOO18;
                                    z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                                    int pCMOplmOO19222222222222222222 = AWlPVa7dD.pCMOplmOO(2);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                default:
                                    MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    } else {
                        i6 = 0;
                    }
                    i2 = UI_i9;
                    i3 = i11;
                    i12 += i6;
                    i11 = i3;
                    UI_i9 = i2;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.RETHROW /* 51 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO11 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO11 + 8;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.IN /* 52 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO12 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO12 + 4;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.INSTANCEOF /* 53 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        long nccOKIk2y = nccOKIk2y(j, b8g2emml2);
                        pCMOplmOO13 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH5 = AWlPVa7dD.AAWjF6fH(nccOKIk2y);
                        ADIKda5 = AAWjF6fH5 + pCMOplmOO13;
                        i12 += ADIKda5;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.LOCAL_LOAD /* 54 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        long nccOKIk2y2 = nccOKIk2y(j, b8g2emml2);
                        pCMOplmOO13 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH5 = AWlPVa7dD.AAWjF6fH(nccOKIk2y2);
                        ADIKda5 = AAWjF6fH5 + pCMOplmOO13;
                        i12 += ADIKda5;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETVAR /* 55 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        int u7AVZt5 = u7AVZt5(j, b8g2emml2);
                        pCMOplmOO14 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH6 = AWlPVa7dD.AAWjF6fH(u7AVZt5);
                        pCMOplmOO15 = AAWjF6fH6 + pCMOplmOO14;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETVAR /* 56 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO11 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO11 + 8;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.CATCH_SCOPE /* 57 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO12 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO12 + 4;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO15 = AWlPVa7dD.pCMOplmOO(i13) + 1;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        Object object4 = unsafe.getObject(b8g2emml2, j);
                        i12 = (object4 instanceof T7GWHzI ? AWlPVa7dD.UgSSdblux(i13, (T7GWHzI) object4) : AWlPVa7dD.HFMOOd6dn((String) object4) + AWlPVa7dD.pCMOplmOO(i13)) + i12;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        Object object5 = unsafe.getObject(b8g2emml2, j);
                        XLjnt yzolvGg4 = pnZaOk.yzolvGg(i10);
                        Class cls21 = KdXDG4.f6rOkeW;
                        int pCMOplmOO20 = AWlPVa7dD.pCMOplmOO(i13);
                        int f6rOkeW4 = ((AXBD2JJD) object5).f6rOkeW(yzolvGg4);
                        ADIKda5 = AWlPVa7dD.ADIKda(f6rOkeW4) + f6rOkeW4 + pCMOplmOO20;
                        i12 += ADIKda5;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO15 = AWlPVa7dD.UgSSdblux(i13, (T7GWHzI) unsafe.getObject(b8g2emml2, j));
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_NEXT /* 62 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        int u7AVZt52 = u7AVZt5(j, b8g2emml2);
                        pCMOplmOO14 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH6 = AWlPVa7dD.ADIKda(u7AVZt52);
                        pCMOplmOO15 = AAWjF6fH6 + pCMOplmOO14;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_ID /* 63 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        int u7AVZt53 = u7AVZt5(j, b8g2emml2);
                        pCMOplmOO14 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH6 = AWlPVa7dD.AAWjF6fH(u7AVZt53);
                        pCMOplmOO15 = AAWjF6fH6 + pCMOplmOO14;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.THISFN /* 64 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO12 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO12 + 4;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.RETURN_RESULT /* 65 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO11 = AWlPVa7dD.pCMOplmOO(i13);
                        pCMOplmOO15 = pCMOplmOO11 + 8;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ARRAYLIT /* 66 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        int u7AVZt54 = u7AVZt5(j, b8g2emml2);
                        pCMOplmOO14 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH6 = AWlPVa7dD.ADIKda((u7AVZt54 >> 31) ^ (u7AVZt54 << 1));
                        pCMOplmOO15 = AAWjF6fH6 + pCMOplmOO14;
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.OBJECTLIT /* 67 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        long nccOKIk2y3 = nccOKIk2y(j, b8g2emml2);
                        pCMOplmOO13 = AWlPVa7dD.pCMOplmOO(i13);
                        AAWjF6fH5 = AWlPVa7dD.AAWjF6fH((nccOKIk2y3 << 1) ^ (nccOKIk2y3 >> 63));
                        ADIKda5 = AAWjF6fH5 + pCMOplmOO13;
                        i12 += ADIKda5;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GET_REF /* 68 */:
                    if (pnZaOk.VqSO4Lt(i13, i10, b8g2emml2)) {
                        pCMOplmOO15 = ((AXBD2JJD) unsafe.getObject(b8g2emml2, j)).f6rOkeW(pnZaOk.yzolvGg(i10)) + (AWlPVa7dD.pCMOplmOO(i13) * 2);
                        i12 += pCMOplmOO15;
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                default:
                    i10 += 3;
                    Ads_i8 = 1048575;
            }
            return 0;
        }
    }

    public final void ETXmI(int i) {
        if (this.whjgU[((i / 3) * 2) + 1] == null) {
            return;
        }
        Analytics_hLre3N.K9OlLG();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (defpackage.KdXDG4.ETXmI(r5.pCMOplmOO(r7, r12), r5.pCMOplmOO(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.HFMOOd6dn(r7, r12) == r5.HFMOOd6dn(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.HFMOOd6dn(r7, r12) == r5.HFMOOd6dn(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (defpackage.KdXDG4.ETXmI(r5.pCMOplmOO(r7, r12), r5.pCMOplmOO(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (defpackage.KdXDG4.ETXmI(r5.pCMOplmOO(r7, r12), r5.pCMOplmOO(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (defpackage.KdXDG4.ETXmI(r5.pCMOplmOO(r7, r12), r5.pCMOplmOO(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.ezDzCv6(r7, r12) == r5.ezDzCv6(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.HFMOOd6dn(r7, r12) == r5.HFMOOd6dn(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.UgSSdblux(r7, r12) == r5.UgSSdblux(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.HFMOOd6dn(r7, r12) == r5.HFMOOd6dn(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.HFMOOd6dn(r7, r12) == r5.HFMOOd6dn(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.l844Z(r7, r12)) == java.lang.Float.floatToIntBits(r5.l844Z(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.ul9uLJUM(r7, r12)) == java.lang.Double.doubleToLongBits(r5.ul9uLJUM(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (defpackage.KdXDG4.ETXmI(r9.pCMOplmOO(r7, r12), r9.pCMOplmOO(r7, r13)) != false) goto L105;
     */
    @Override // defpackage.XLjnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean HFMOOd6dn(b8G2emmL b8g2emml, b8G2emmL b8g2emml2) {
        int[] iArr = this.f6rOkeW;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean Ads_z = true;
            if (i < length) {
                int jFnKp = jFnKp(i);
                long j = jFnKp & 1048575;
                switch (BeCsUfuE(jFnKp)) {
                    case 0:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b4 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 1:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b42 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 2:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b43 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 3:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b44 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 4:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b45 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 5:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b46 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 6:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b47 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 7:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b48 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 8:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b49 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 9:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b410 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 10:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b411 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 11:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b412 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 12:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b413 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 13:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b414 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 14:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b415 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 15:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b416 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 16:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b417 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
                        break;
                    case 17:
                        if (AAWjF6fH(b8g2emml, b8g2emml2, i)) {
                            hO6b4 ho6b418 = HXfQI.ezDzCv6;
                            break;
                        }
                        Ads_z = false;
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
                        hO6b4 ho6b419 = HXfQI.ezDzCv6;
                        Ads_z = KdXDG4.ETXmI(ho6b419.pCMOplmOO(j, b8g2emml), ho6b419.pCMOplmOO(j, b8g2emml2));
                        break;
                    case Token.THROW /* 50 */:
                        hO6b4 ho6b420 = HXfQI.ezDzCv6;
                        Ads_z = KdXDG4.ETXmI(ho6b420.pCMOplmOO(j, b8g2emml), ho6b420.pCMOplmOO(j, b8g2emml2));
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
                        hO6b4 ho6b421 = HXfQI.ezDzCv6;
                        if (ho6b421.UgSSdblux(j2, b8g2emml) == ho6b421.UgSSdblux(j2, b8g2emml2)) {
                            break;
                        }
                        Ads_z = false;
                        break;
                }
                if (Ads_z) {
                    i += 3;
                }
            } else {
                this.ETXmI.getClass();
                if (b8g2emml.unknownFields.equals(b8g2emml2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0394  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void HyZdy(Object obj, gUgBW1mY gugbw1my) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean Ads_z;
        Iterator it;
        int AAWjF6fH;
        int size;
        int ADIKda;
        int f6rOkeW;
        int ADIKda2;
        int i7;
        int AAWjF6fH2;
        int size2;
        int ADIKda3;
        PnZaOk pnZaOk = this;
        int[] iArr = pnZaOk.f6rOkeW;
        int length = iArr.length;
        Unsafe unsafe = wZgCypW;
        int Ads_i8 = 1048575;
        int UI_i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int jFnKp = pnZaOk.jFnKp(i10);
            int i12 = iArr[i10];
            int BeCsUfuE = BeCsUfuE(jFnKp);
            int i13 = 1;
            if (BeCsUfuE <= 17) {
                int i14 = iArr[i10 + 2];
                int i15 = i14 & Ads_i8;
                if (i15 != UI_i9) {
                    i11 = i15 == Ads_i8 ? 0 : unsafe.getInt(obj, i15);
                    UI_i9 = i15;
                }
                i = jFnKp;
                i2 = 1 << (i14 >>> 20);
            } else {
                i = jFnKp;
                i2 = 0;
            }
            long j = i & Ads_i8;
            switch (BeCsUfuE) {
                case 0:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        double ul9uLJUM = HXfQI.ezDzCv6.ul9uLJUM(j, obj);
                        AWlPVa7dD aWlPVa7dD = (AWlPVa7dD) gugbw1my.AAWjF6fH;
                        aWlPVa7dD.getClass();
                        aWlPVa7dD.rGxYDgGQl(i12, Double.doubleToRawLongBits(ul9uLJUM));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 1:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        float l844Z = HXfQI.ezDzCv6.l844Z(j, obj);
                        AWlPVa7dD aWlPVa7dD2 = (AWlPVa7dD) gugbw1my.AAWjF6fH;
                        aWlPVa7dD2.getClass();
                        aWlPVa7dD2.qLct9R1Ik(i12, Float.floatToRawIntBits(l844Z));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 2:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, unsafe.getLong(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 3:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, unsafe.getLong(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 4:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).v1apS(i12, unsafe.getInt(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 5:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).rGxYDgGQl(i12, unsafe.getLong(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 6:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).qLct9R1Ik(i12, unsafe.getInt(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 7:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).wZgCypW(i12, HXfQI.ezDzCv6.ezDzCv6(j, obj));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 8:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).nccOKIk2y(i12, (String) object);
                        } else {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).K9OlLG(i12, (T7GWHzI) object);
                        }
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 9:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).u7AVZt5(i12, (AXBD2JJD) unsafe.getObject(obj, j), pnZaOk.yzolvGg(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 10:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).K9OlLG(i12, (T7GWHzI) unsafe.getObject(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 11:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).YjE2wtb2(i12, unsafe.getInt(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 12:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).v1apS(i12, unsafe.getInt(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 13:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).qLct9R1Ik(i12, unsafe.getInt(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 14:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).rGxYDgGQl(i12, unsafe.getLong(obj, j));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 15:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        int i16 = unsafe.getInt(obj, j);
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).YjE2wtb2(i12, (i16 >> 31) ^ (i16 << 1));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 16:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, (j2 >> 63) ^ (j2 << 1));
                    }
                    pnZaOk = this;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 17:
                    if (pnZaOk.wZgCypW(obj, i10, UI_i9, i11, i2)) {
                        gugbw1my.vm8bbaTX(i12, unsafe.getObject(obj, j), pnZaOk.yzolvGg(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 18:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.LyrUgTu(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 19:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.qLct9R1Ik(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 20:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.rGxYDgGQl(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 21:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.nccOKIk2y(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 22:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.rj2oTU(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 23:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.VqSO4Lt(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 24:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.K9OlLG(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 25:
                    i3 = UI_i9;
                    i4 = i11;
                    KdXDG4.yzolvGg(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 26:
                    i5 = UI_i9;
                    i6 = i11;
                    int i17 = iArr[i10];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = KdXDG4.f6rOkeW;
                    if (list != null && !list.isEmpty()) {
                        gugbw1my.getClass();
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).nccOKIk2y(i17, (String) list.get(i18));
                        }
                    }
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    break;
                case 27:
                    i5 = UI_i9;
                    i6 = i11;
                    int i19 = iArr[i10];
                    List list2 = (List) unsafe.getObject(obj, j);
                    XLjnt yzolvGg = pnZaOk.yzolvGg(i10);
                    Class cls2 = KdXDG4.f6rOkeW;
                    if (list2 != null && !list2.isEmpty()) {
                        gugbw1my.getClass();
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).u7AVZt5(i19, (AXBD2JJD) list2.get(i20), yzolvGg);
                        }
                    }
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    break;
                case 28:
                    i5 = UI_i9;
                    i6 = i11;
                    int DataModel_i21 = iArr[i10];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = KdXDG4.f6rOkeW;
                    if (list3 != null && !list3.isEmpty()) {
                        gugbw1my.getClass();
                        for (int i22 = 0; i22 < list3.size(); i22++) {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).K9OlLG(DataModel_i21, (T7GWHzI) list3.get(i22));
                        }
                    }
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    break;
                case 29:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.u7AVZt5(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NEW /* 30 */:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.wZgCypW(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.DELPROP /* 31 */:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.O6GpiiET(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 32:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.v1apS(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETPROP /* 33 */:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.LjzdkTaiR(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETPROPNOWARN /* 34 */:
                    i3 = UI_i9;
                    i4 = i11;
                    Ads_z = false;
                    KdXDG4.kYyJL6z(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, false);
                    UI_i9 = i3;
                    i11 = i4;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETPROP /* 35 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.LyrUgTu(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETELEM /* 36 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.qLct9R1Ik(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETELEM /* 37 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.rGxYDgGQl(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.CALL /* 38 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.nccOKIk2y(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NAME /* 39 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.rj2oTU(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NUMBER /* 40 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.VqSO4Lt(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.STRING /* 41 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.K9OlLG(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.NULL /* 42 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.yzolvGg(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.THIS /* 43 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.u7AVZt5(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.FALSE /* 44 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.wZgCypW(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case 45:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.O6GpiiET(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SHEQ /* 46 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.v1apS(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SHNE /* 47 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.LjzdkTaiR(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.REGEXP /* 48 */:
                    i5 = UI_i9;
                    i6 = i11;
                    KdXDG4.kYyJL6z(iArr[i10], (List) unsafe.getObject(obj, j), gugbw1my, true);
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.BINDNAME /* 49 */:
                    i5 = UI_i9;
                    i6 = i11;
                    int i23 = iArr[i10];
                    List list4 = (List) unsafe.getObject(obj, j);
                    XLjnt yzolvGg2 = pnZaOk.yzolvGg(i10);
                    Class cls4 = KdXDG4.f6rOkeW;
                    if (list4 != null && !list4.isEmpty()) {
                        gugbw1my.getClass();
                        for (int i24 = 0; i24 < list4.size(); i24++) {
                            gugbw1my.vm8bbaTX(i23, list4.get(i24), yzolvGg2);
                        }
                    }
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                    break;
                case Token.THROW /* 50 */:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i25 = 2;
                        Object obj2 = pnZaOk.whjgU[(i10 / 3) * 2];
                        pnZaOk.yzolvGg.getClass();
                        UI_un0 un0Var = ((sWoMleR) obj2).f6rOkeW;
                        z7RU7NG z7ru7ng = (z7RU7NG) un0Var.QVd7WzeM;
                        z7RU7NG z7ru7ng2 = (z7RU7NG) un0Var.AAWjF6fH;
                        AWlPVa7dD aWlPVa7dD3 = (AWlPVa7dD) gugbw1my.AAWjF6fH;
                        aWlPVa7dD3.getClass();
                        Iterator it2 = ((rnbX1nxIf) object2).entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            aWlPVa7dD3.wG8XtF(i12, i25);
                            int i26 = i25;
                            Object key = entry.getKey();
                            int i27 = i13;
                            Object value = entry.getValue();
                            int i28 = LzC9CCYs.ezDzCv6;
                            int pCMOplmOO = AWlPVa7dD.pCMOplmOO(i27);
                            int i29 = UI_i9;
                            ahnVdDY ahnvddy = z7RU7NG.ETXmI;
                            if (z7ru7ng2 == ahnvddy) {
                                pCMOplmOO *= 2;
                            }
                            int i30 = i11;
                            switch (z7ru7ng2.ordinal()) {
                                case 0:
                                    it = it2;
                                    ((Double) key).getClass();
                                    AAWjF6fH = 8;
                                    int i31 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                        pCMOplmOO2 *= 2;
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                        case 0:
                                            i7 = i31;
                                            ((Double) value).getClass();
                                            AAWjF6fH2 = 8;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 1:
                                            i7 = i31;
                                            ((Float) value).getClass();
                                            AAWjF6fH2 = 4;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22 = entry.getKey();
                                            Object value22 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 2:
                                            i7 = i31;
                                            AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(((Long) value).longValue());
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key222 = entry.getKey();
                                            Object value222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 3:
                                            i7 = i31;
                                            AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(((Long) value).longValue());
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2222 = entry.getKey();
                                            Object value2222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 4:
                                            i7 = i31;
                                            AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(((Integer) value).intValue());
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22222 = entry.getKey();
                                            Object value22222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 5:
                                            i7 = i31;
                                            ((Long) value).getClass();
                                            AAWjF6fH2 = 8;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key222222 = entry.getKey();
                                            Object value222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 6:
                                            i7 = i31;
                                            ((Integer) value).getClass();
                                            AAWjF6fH2 = 4;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2222222 = entry.getKey();
                                            Object value2222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 7:
                                            i7 = i31;
                                            ((Boolean) value).getClass();
                                            AAWjF6fH2 = i27;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22222222 = entry.getKey();
                                            Object value22222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 8:
                                            i7 = i31;
                                            if (value instanceof T7GWHzI) {
                                                size2 = ((T7GWHzI) value).size();
                                                ADIKda3 = AWlPVa7dD.ADIKda(size2);
                                                AAWjF6fH2 = size2 + ADIKda3;
                                                aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                                Object key222222222 = entry.getKey();
                                                Object value222222222 = entry.getValue();
                                                LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222222222);
                                                LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222222222);
                                                i25 = i26;
                                                UI_i9 = i29;
                                                it2 = it;
                                                i11 = i30;
                                                i13 = 1;
                                            } else {
                                                AAWjF6fH2 = AWlPVa7dD.HFMOOd6dn((String) value);
                                                aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                                Object key2222222222 = entry.getKey();
                                                Object value2222222222 = entry.getValue();
                                                LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222222222);
                                                LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222222222);
                                                i25 = i26;
                                                UI_i9 = i29;
                                                it2 = it;
                                                i11 = i30;
                                                i13 = 1;
                                            }
                                        case 9:
                                            i7 = i31;
                                            AAWjF6fH2 = ((b8G2emmL) ((AXBD2JJD) value)).f6rOkeW(null);
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22222222222 = entry.getKey();
                                            Object value22222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 10:
                                            i7 = i31;
                                            size2 = ((b8G2emmL) ((AXBD2JJD) value)).f6rOkeW(null);
                                            ADIKda3 = AWlPVa7dD.ADIKda(size2);
                                            AAWjF6fH2 = size2 + ADIKda3;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key222222222222 = entry.getKey();
                                            Object value222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 11:
                                            i7 = i31;
                                            if (value instanceof T7GWHzI) {
                                                size2 = ((T7GWHzI) value).size();
                                                ADIKda3 = AWlPVa7dD.ADIKda(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                ADIKda3 = AWlPVa7dD.ADIKda(size2);
                                            }
                                            AAWjF6fH2 = size2 + ADIKda3;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2222222222222 = entry.getKey();
                                            Object value2222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 12:
                                            i7 = i31;
                                            AAWjF6fH2 = AWlPVa7dD.ADIKda(((Integer) value).intValue());
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22222222222222 = entry.getKey();
                                            Object value22222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 13:
                                            i7 = i31;
                                            AAWjF6fH2 = AWlPVa7dD.AAWjF6fH(((Integer) value).intValue());
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key222222222222222 = entry.getKey();
                                            Object value222222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i7 = i31;
                                            AAWjF6fH2 = 4;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2222222222222222 = entry.getKey();
                                            Object value2222222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 15:
                                            ((Long) value).getClass();
                                            i7 = i31;
                                            AAWjF6fH2 = 8;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key22222222222222222 = entry.getKey();
                                            Object value22222222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key22222222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value22222222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 16:
                                            int intValue = ((Integer) value).intValue();
                                            AAWjF6fH2 = AWlPVa7dD.ADIKda((intValue >> 31) ^ (intValue << 1));
                                            i7 = i31;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key222222222222222222 = entry.getKey();
                                            Object value222222222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key222222222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value222222222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        case 17:
                                            long longValue = ((Long) value).longValue();
                                            AAWjF6fH2 = AWlPVa7dD.AAWjF6fH((longValue << i27) ^ (longValue >> 63));
                                            i7 = i31;
                                            aWlPVa7dD3.wDcZsq(AAWjF6fH2 + pCMOplmOO2 + i7);
                                            Object key2222222222222222222 = entry.getKey();
                                            Object value2222222222222222222 = entry.getValue();
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng2, i27, key2222222222222222222);
                                            LzC9CCYs.whjgU(aWlPVa7dD3, z7ru7ng, i26, value2222222222222222222);
                                            i25 = i26;
                                            UI_i9 = i29;
                                            it2 = it;
                                            i11 = i30;
                                            i13 = 1;
                                        default:
                                            MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                case 1:
                                    it = it2;
                                    ((Float) key).getClass();
                                    AAWjF6fH = 4;
                                    int i312 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 2:
                                    it = it2;
                                    AAWjF6fH = AWlPVa7dD.AAWjF6fH(((Long) key).longValue());
                                    int i3122 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 3:
                                    it = it2;
                                    AAWjF6fH = AWlPVa7dD.AAWjF6fH(((Long) key).longValue());
                                    int i31222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 4:
                                    it = it2;
                                    AAWjF6fH = AWlPVa7dD.AAWjF6fH(((Integer) key).intValue());
                                    int i312222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 5:
                                    it = it2;
                                    ((Long) key).getClass();
                                    AAWjF6fH = 8;
                                    int i3122222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 6:
                                    it = it2;
                                    ((Integer) key).getClass();
                                    AAWjF6fH = 4;
                                    int i31222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 7:
                                    it = it2;
                                    ((Boolean) key).getClass();
                                    AAWjF6fH = i27;
                                    int i312222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 8:
                                    it = it2;
                                    if (key instanceof T7GWHzI) {
                                        size = ((T7GWHzI) key).size();
                                        ADIKda = AWlPVa7dD.ADIKda(size);
                                        AAWjF6fH = size + ADIKda;
                                        int i3122222222 = AAWjF6fH + pCMOplmOO;
                                        int pCMOplmOO222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                        if (z7ru7ng == ahnvddy) {
                                        }
                                        switch (z7ru7ng.ordinal()) {
                                        }
                                    } else {
                                        AAWjF6fH = AWlPVa7dD.HFMOOd6dn((String) key);
                                        int i31222222222 = AAWjF6fH + pCMOplmOO;
                                        int pCMOplmOO2222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                        if (z7ru7ng == ahnvddy) {
                                        }
                                        switch (z7ru7ng.ordinal()) {
                                        }
                                    }
                                case 9:
                                    it = it2;
                                    f6rOkeW = ((b8G2emmL) ((AXBD2JJD) key)).f6rOkeW(null);
                                    AAWjF6fH = f6rOkeW;
                                    int i312222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 10:
                                    it = it2;
                                    int f6rOkeW2 = ((b8G2emmL) ((AXBD2JJD) key)).f6rOkeW(null);
                                    f6rOkeW = f6rOkeW2 + AWlPVa7dD.ADIKda(f6rOkeW2);
                                    AAWjF6fH = f6rOkeW;
                                    int i3122222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 11:
                                    it = it2;
                                    if (key instanceof T7GWHzI) {
                                        size = ((T7GWHzI) key).size();
                                        ADIKda = AWlPVa7dD.ADIKda(size);
                                    } else {
                                        size = ((byte[]) key).length;
                                        ADIKda = AWlPVa7dD.ADIKda(size);
                                    }
                                    AAWjF6fH = size + ADIKda;
                                    int i31222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 12:
                                    it = it2;
                                    AAWjF6fH = AWlPVa7dD.ADIKda(((Integer) key).intValue());
                                    int i312222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 13:
                                    it = it2;
                                    AAWjF6fH = AWlPVa7dD.AAWjF6fH(((Integer) key).intValue());
                                    int i3122222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO222222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 14:
                                    ((Integer) key).getClass();
                                    it = it2;
                                    AAWjF6fH = 4;
                                    int i31222222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2222222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 15:
                                    ((Long) key).getClass();
                                    it = it2;
                                    AAWjF6fH = 8;
                                    int i312222222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO22222222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 16:
                                    int intValue2 = ((Integer) key).intValue();
                                    ADIKda2 = AWlPVa7dD.ADIKda((intValue2 << 1) ^ (intValue2 >> 31));
                                    it = it2;
                                    AAWjF6fH = ADIKda2;
                                    int i3122222222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO222222222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                case 17:
                                    long longValue2 = ((Long) key).longValue();
                                    ADIKda2 = AWlPVa7dD.AAWjF6fH((longValue2 << i27) ^ (longValue2 >> 63));
                                    it = it2;
                                    AAWjF6fH = ADIKda2;
                                    int i31222222222222222222 = AAWjF6fH + pCMOplmOO;
                                    int pCMOplmOO2222222222222222222 = AWlPVa7dD.pCMOplmOO(i26);
                                    if (z7ru7ng == ahnvddy) {
                                    }
                                    switch (z7ru7ng.ordinal()) {
                                    }
                                default:
                                    MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    }
                    i5 = UI_i9;
                    i6 = i11;
                    UI_i9 = i5;
                    i11 = i6;
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.RETHROW /* 51 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        double doubleValue = ((Double) HXfQI.ezDzCv6.pCMOplmOO(j, obj)).doubleValue();
                        AWlPVa7dD aWlPVa7dD4 = (AWlPVa7dD) gugbw1my.AAWjF6fH;
                        aWlPVa7dD4.getClass();
                        aWlPVa7dD4.rGxYDgGQl(i12, Double.doubleToRawLongBits(doubleValue));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.IN /* 52 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        float floatValue = ((Float) HXfQI.ezDzCv6.pCMOplmOO(j, obj)).floatValue();
                        AWlPVa7dD aWlPVa7dD5 = (AWlPVa7dD) gugbw1my.AAWjF6fH;
                        aWlPVa7dD5.getClass();
                        aWlPVa7dD5.qLct9R1Ik(i12, Float.floatToRawIntBits(floatValue));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.INSTANCEOF /* 53 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, nccOKIk2y(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.LOCAL_LOAD /* 54 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, nccOKIk2y(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GETVAR /* 55 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).v1apS(i12, u7AVZt5(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.SETVAR /* 56 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).rGxYDgGQl(i12, nccOKIk2y(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.CATCH_SCOPE /* 57 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).qLct9R1Ik(i12, u7AVZt5(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).wZgCypW(i12, ((Boolean) HXfQI.ezDzCv6.pCMOplmOO(j, obj)).booleanValue());
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).nccOKIk2y(i12, (String) object3);
                        } else {
                            ((AWlPVa7dD) gugbw1my.AAWjF6fH).K9OlLG(i12, (T7GWHzI) object3);
                        }
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).u7AVZt5(i12, (AXBD2JJD) unsafe.getObject(obj, j), pnZaOk.yzolvGg(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).K9OlLG(i12, (T7GWHzI) unsafe.getObject(obj, j));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_NEXT /* 62 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).YjE2wtb2(i12, u7AVZt5(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ENUM_ID /* 63 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).v1apS(i12, u7AVZt5(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.THISFN /* 64 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).qLct9R1Ik(i12, u7AVZt5(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.RETURN_RESULT /* 65 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).rGxYDgGQl(i12, nccOKIk2y(j, obj));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.ARRAYLIT /* 66 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        int u7AVZt5 = u7AVZt5(j, obj);
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).YjE2wtb2(i12, (u7AVZt5 >> 31) ^ (u7AVZt5 << 1));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.OBJECTLIT /* 67 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        long nccOKIk2y = nccOKIk2y(j, obj);
                        ((AWlPVa7dD) gugbw1my.AAWjF6fH).JDp16(i12, (nccOKIk2y << 1) ^ (nccOKIk2y >> 63));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                case Token.GET_REF /* 68 */:
                    if (pnZaOk.VqSO4Lt(i12, i10, obj)) {
                        gugbw1my.vm8bbaTX(i12, unsafe.getObject(obj, j), pnZaOk.yzolvGg(i10));
                    }
                    i10 += 3;
                    Ads_i8 = 1048575;
                default:
                    i10 += 3;
                    Ads_i8 = 1048575;
            }
            return;
        }
        pnZaOk.ETXmI.getClass();
        ((b8G2emmL) obj).unknownFields.ul9uLJUM(gugbw1my);
    }

    public final void IexGxNR(Object obj, int i, int i2, AXBD2JJD axbd2jjd) {
        wZgCypW.putObject(obj, jFnKp(i2) & 1048575, axbd2jjd);
        j8bBm6Bc(i, i2, obj);
    }

    public final void JDp16(int i, ZsGXTw2sM zsGXTw2sM, Object obj) {
        boolean Ads_z = (536870912 & i) != 0;
        lb71R0A lb71r0a = this.QVd7WzeM;
        if (Ads_z) {
            lb71r0a.getClass();
            zsGXTw2sM.w1oFEcp8(lb71R0A.f6rOkeW(i & 1048575, obj), true);
        } else {
            lb71r0a.getClass();
            zsGXTw2sM.w1oFEcp8(lb71R0A.f6rOkeW(i & 1048575, obj), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0110 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean LyrUgTu(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int jFnKp = jFnKp(i);
            long j2 = jFnKp & 1048575;
            switch (BeCsUfuE(jFnKp)) {
                case 0:
                    return Double.doubleToRawLongBits(HXfQI.ezDzCv6.ul9uLJUM(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(HXfQI.ezDzCv6.l844Z(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (HXfQI.ezDzCv6.HFMOOd6dn(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (HXfQI.ezDzCv6.HFMOOd6dn(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (HXfQI.ezDzCv6.HFMOOd6dn(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return HXfQI.ezDzCv6.ezDzCv6(j2, obj);
                case 8:
                    Object pCMOplmOO = HXfQI.ezDzCv6.pCMOplmOO(j2, obj);
                    if (pCMOplmOO instanceof String) {
                        return !((String) pCMOplmOO).isEmpty();
                    }
                    if (pCMOplmOO instanceof T7GWHzI) {
                        return !T7GWHzI.QVd7WzeM.equals(pCMOplmOO);
                    }
                    Analytics_hLre3N.whjgU();
                    return false;
                case 9:
                    if (HXfQI.ezDzCv6.pCMOplmOO(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !T7GWHzI.QVd7WzeM.equals(HXfQI.ezDzCv6.pCMOplmOO(j2, obj));
                case 11:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (HXfQI.ezDzCv6.HFMOOd6dn(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (HXfQI.ezDzCv6.UgSSdblux(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (HXfQI.ezDzCv6.HFMOOd6dn(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (HXfQI.ezDzCv6.pCMOplmOO(j2, obj) != null) {
                    }
                    break;
                default:
                    Analytics_hLre3N.whjgU();
                    return false;
            }
        } else if (((1 << (i2 >>> 20)) & HXfQI.ezDzCv6.UgSSdblux(j, obj)) != 0) {
        }
    }

    public final void Nz1TwXGk(Object obj, int i, AXBD2JJD axbd2jjd) {
        wZgCypW.putObject(obj, jFnKp(i) & 1048575, axbd2jjd);
        lfEweIeJ(i, obj);
    }

    public final Object O6GpiiET(int i, Object obj) {
        XLjnt yzolvGg = yzolvGg(i);
        long jFnKp = jFnKp(i) & 1048575;
        if (!LyrUgTu(i, obj)) {
            return yzolvGg.ul9uLJUM();
        }
        Object object = wZgCypW.getObject(obj, jFnKp);
        if (K9OlLG(object)) {
            return object;
        }
        b8G2emmL ul9uLJUM = yzolvGg.ul9uLJUM();
        if (object != null) {
            yzolvGg.f6rOkeW(ul9uLJUM, object);
        }
        return ul9uLJUM;
    }

    public final void QVd7WzeM(Object obj, int i, Object obj2) {
        int i2 = this.f6rOkeW[i];
        if (HXfQI.ezDzCv6.pCMOplmOO(jFnKp(i) & 1048575, obj) == null) {
            return;
        }
        ETXmI(i);
    }

    @Override // defpackage.XLjnt
    public final void UgSSdblux(Object obj, gUgBW1mY gugbw1my) {
        gugbw1my.getClass();
        HyZdy(obj, gugbw1my);
    }

    public final boolean VqSO4Lt(int i, int i2, Object obj) {
        return HXfQI.ezDzCv6.UgSSdblux((long) (this.f6rOkeW[i2 + 2] & 1048575), obj) == i;
    }

    public final void YjE2wtb2(Object obj, int i, ZsGXTw2sM zsGXTw2sM, XLjnt xLjnt, fYN1hXXHC fyn1hxxhc) {
        int efpUr;
        this.QVd7WzeM.getClass();
        yNnLs f6rOkeW = lb71R0A.f6rOkeW(i & 1048575, obj);
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) zsGXTw2sM.yzolvGg;
        int i2 = zsGXTw2sM.AAWjF6fH;
        if ((i2 & 7) != 2) {
            throw aQyFXlK.whjgU();
        }
        do {
            b8G2emmL ul9uLJUM = xLjnt.ul9uLJUM();
            zsGXTw2sM.AAWjF6fH(ul9uLJUM, xLjnt, fyn1hxxhc);
            xLjnt.whjgU(ul9uLJUM);
            ((sql4C0wYA) f6rOkeW).add(ul9uLJUM);
            if (ikXwYNXjC.ul9uLJUM() || zsGXTw2sM.ETXmI != 0) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == i2);
        zsGXTw2sM.ETXmI = efpUr;
    }

    public final int efpUr(int i) {
        if (i < this.ezDzCv6 || i > this.ul9uLJUM) {
            return -1;
        }
        int[] iArr = this.f6rOkeW;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    @Override // defpackage.XLjnt
    public final boolean ezDzCv6(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.pCMOplmOO) {
            int i7 = this.HFMOOd6dn[i6];
            int[] iArr = this.f6rOkeW;
            int Ads_i8 = iArr[i7];
            int jFnKp = jFnKp(i7);
            int UI_i9 = iArr[i7 + 2];
            int i10 = UI_i9 & 1048575;
            int i11 = 1 << (UI_i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = wZgCypW.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & jFnKp) == 0 || wZgCypW(obj, i2, i, i3, i11)) {
                int BeCsUfuE = BeCsUfuE(jFnKp);
                if (BeCsUfuE == 9 || BeCsUfuE == 17) {
                    if (wZgCypW(obj, i2, i, i3, i11)) {
                        if (!yzolvGg(i2).ezDzCv6(HXfQI.ezDzCv6.pCMOplmOO(jFnKp & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (BeCsUfuE != 27) {
                        if (BeCsUfuE == 60 || BeCsUfuE == 68) {
                            if (VqSO4Lt(Ads_i8, i2, obj)) {
                                if (!yzolvGg(i2).ezDzCv6(HXfQI.ezDzCv6.pCMOplmOO(jFnKp & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (BeCsUfuE != 49) {
                            if (BeCsUfuE != 50) {
                                continue;
                            } else {
                                Object pCMOplmOO = HXfQI.ezDzCv6.pCMOplmOO(jFnKp & 1048575, obj);
                                this.yzolvGg.getClass();
                                rnbX1nxIf rnbx1nxif = (rnbX1nxIf) pCMOplmOO;
                                if (rnbx1nxif.isEmpty()) {
                                    continue;
                                } else {
                                    if (((z7RU7NG) ((sWoMleR) this.whjgU[(i2 / 3) * 2]).f6rOkeW.QVd7WzeM).ADIKda != DURwAt4i0.MESSAGE) {
                                        continue;
                                    } else {
                                        XLjnt xLjnt = null;
                                        for (Object obj2 : rnbx1nxif.values()) {
                                            if (xLjnt == null) {
                                                xLjnt = wBmN8tg1.ezDzCv6.f6rOkeW(obj2.getClass());
                                            }
                                            if (!xLjnt.ezDzCv6(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) HXfQI.ezDzCv6.pCMOplmOO(jFnKp & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        XLjnt yzolvGg = yzolvGg(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (yzolvGg.ezDzCv6(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.XLjnt
    public final void f6rOkeW(Object obj, Object obj2) {
        Object obj3;
        if (!K9OlLG(obj)) {
            MLInfer_w0AmcI.VqSO4Lt(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f6rOkeW;
            if (i >= iArr.length) {
                KdXDG4.QVd7WzeM(this.ETXmI, obj, obj2);
                return;
            }
            int jFnKp = jFnKp(i);
            long j = 1048575 & jFnKp;
            int i2 = iArr[i];
            switch (BeCsUfuE(jFnKp)) {
                case 0:
                    if (LyrUgTu(i, obj2)) {
                        hO6b4 ho6b4 = HXfQI.ezDzCv6;
                        obj3 = obj;
                        ho6b4.ETXmI(obj3, j, ho6b4.ul9uLJUM(j, obj2));
                        lfEweIeJ(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (LyrUgTu(i, obj2)) {
                        hO6b4 ho6b42 = HXfQI.ezDzCv6;
                        ho6b42.yzolvGg(obj, j, ho6b42.l844Z(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.LyrUgTu(j, HXfQI.ezDzCv6.HFMOOd6dn(j, obj2), obj);
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.LyrUgTu(j, HXfQI.ezDzCv6.HFMOOd6dn(j, obj2), obj);
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.LyrUgTu(j, HXfQI.ezDzCv6.HFMOOd6dn(j, obj2), obj);
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (LyrUgTu(i, obj2)) {
                        hO6b4 ho6b43 = HXfQI.ezDzCv6;
                        ho6b43.AAWjF6fH(obj, j, ho6b43.ezDzCv6(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.wZgCypW(obj, j, HXfQI.ezDzCv6.pCMOplmOO(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    rj2oTU(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.wZgCypW(obj, j, HXfQI.ezDzCv6.pCMOplmOO(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.LyrUgTu(j, HXfQI.ezDzCv6.HFMOOd6dn(j, obj2), obj);
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.yzolvGg(j, obj, HXfQI.ezDzCv6.UgSSdblux(j, obj2));
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (LyrUgTu(i, obj2)) {
                        HXfQI.LyrUgTu(j, HXfQI.ezDzCv6.HFMOOd6dn(j, obj2), obj);
                        lfEweIeJ(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    rj2oTU(obj, i, obj2);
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
                    this.QVd7WzeM.getClass();
                    hO6b4 ho6b44 = HXfQI.ezDzCv6;
                    yNnLs ynnls = (yNnLs) ho6b44.pCMOplmOO(j, obj);
                    yNnLs ynnls2 = (yNnLs) ho6b44.pCMOplmOO(j, obj2);
                    int i3 = ((sql4C0wYA) ynnls).QVd7WzeM;
                    int i4 = ((sql4C0wYA) ynnls2).QVd7WzeM;
                    if (i3 > 0 && i4 > 0) {
                        if (!((sql4C0wYA) ynnls).ADIKda) {
                            ynnls = ((sql4C0wYA) ynnls).pCMOplmOO(i4 + i3);
                        }
                        ((sql4C0wYA) ynnls).addAll(ynnls2);
                    }
                    if (i3 > 0) {
                        ynnls2 = ynnls;
                    }
                    HXfQI.wZgCypW(obj, j, ynnls2);
                    obj3 = obj;
                    break;
                case Token.THROW /* 50 */:
                    Class cls = KdXDG4.f6rOkeW;
                    hO6b4 ho6b45 = HXfQI.ezDzCv6;
                    Object pCMOplmOO = ho6b45.pCMOplmOO(j, obj);
                    Object pCMOplmOO2 = ho6b45.pCMOplmOO(j, obj2);
                    this.yzolvGg.getClass();
                    HXfQI.wZgCypW(obj, j, S4NHigO.f6rOkeW(pCMOplmOO, pCMOplmOO2));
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
                    if (VqSO4Lt(i2, i, obj2)) {
                        HXfQI.wZgCypW(obj, j, HXfQI.ezDzCv6.pCMOplmOO(j, obj2));
                        j8bBm6Bc(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    rGxYDgGQl(obj, i, obj2);
                    obj3 = obj;
                    break;
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                case Token.ENUM_NEXT /* 62 */:
                case Token.ENUM_ID /* 63 */:
                case Token.THISFN /* 64 */:
                case Token.RETURN_RESULT /* 65 */:
                case Token.ARRAYLIT /* 66 */:
                case Token.OBJECTLIT /* 67 */:
                    if (VqSO4Lt(i2, i, obj2)) {
                        HXfQI.wZgCypW(obj, j, HXfQI.ezDzCv6.pCMOplmOO(j, obj2));
                        j8bBm6Bc(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case Token.GET_REF /* 68 */:
                    rGxYDgGQl(obj, i, obj2);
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

    public final void j8bBm6Bc(int i, int i2, Object obj) {
        HXfQI.yzolvGg(this.f6rOkeW[i2 + 2] & 1048575, obj, i);
    }

    public final int jFnKp(int i) {
        return this.f6rOkeW[i + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // defpackage.XLjnt
    public final void l844Z(java.lang.Object r19, defpackage.ZsGXTw2sM EffectDef_r20, defpackage.fYN1hXXHC r21) {
        /*
            Method dump skipped, instructions count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.PnZaOk.l844Z(java.lang.Object, ZsGXTw2sM, fYN1hXXHC):void");
    }

    public final void lfEweIeJ(int i, Object obj) {
        int i2 = this.f6rOkeW[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        HXfQI.yzolvGg(j, obj, (1 << (i2 >>> 20)) | HXfQI.ezDzCv6.UgSSdblux(j, obj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    @Override // defpackage.XLjnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int pCMOplmOO(b8G2emmL b8g2emml) {
        int i;
        int whjgU;
        int i2;
        int[] iArr = this.f6rOkeW;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int jFnKp = jFnKp(i4);
            int i5 = iArr[i4];
            long j = 1048575 & jFnKp;
            int i6 = 1237;
            int i7 = 37;
            switch (BeCsUfuE(jFnKp)) {
                case 0:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(Double.doubleToLongBits(HXfQI.ezDzCv6.ul9uLJUM(j, b8g2emml)));
                    i3 = whjgU + i;
                    break;
                case 1:
                    i = i3 * 53;
                    whjgU = Float.floatToIntBits(HXfQI.ezDzCv6.l844Z(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 2:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(HXfQI.ezDzCv6.HFMOOd6dn(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 3:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(HXfQI.ezDzCv6.HFMOOd6dn(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 4:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 5:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(HXfQI.ezDzCv6.HFMOOd6dn(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 6:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean ezDzCv6 = HXfQI.ezDzCv6.ezDzCv6(j, b8g2emml);
                    Charset charset = rrq6Us.f6rOkeW;
                    break;
                case 8:
                    i = i3 * 53;
                    whjgU = ((String) HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml)).hashCode();
                    i3 = whjgU + i;
                    break;
                case 9:
                    Object pCMOplmOO = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml);
                    if (pCMOplmOO != null) {
                        i7 = pCMOplmOO.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                    i3 = whjgU + i;
                    break;
                case 11:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 12:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 13:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 14:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(HXfQI.ezDzCv6.HFMOOd6dn(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 15:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.UgSSdblux(j, b8g2emml);
                    i3 = whjgU + i;
                    break;
                case 16:
                    i = i3 * 53;
                    whjgU = rrq6Us.whjgU(HXfQI.ezDzCv6.HFMOOd6dn(j, b8g2emml));
                    i3 = whjgU + i;
                    break;
                case 17:
                    Object pCMOplmOO2 = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml);
                    if (pCMOplmOO2 != null) {
                        i7 = pCMOplmOO2.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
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
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                    i3 = whjgU + i;
                    break;
                case Token.THROW /* 50 */:
                    i = i3 * 53;
                    whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                    i3 = whjgU + i;
                    break;
                case Token.RETHROW /* 51 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(Double.doubleToLongBits(((Double) HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml)).doubleValue()));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.IN /* 52 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = Float.floatToIntBits(((Float) HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml)).floatValue());
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.INSTANCEOF /* 53 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(nccOKIk2y(j, b8g2emml));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.LOCAL_LOAD /* 54 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(nccOKIk2y(j, b8g2emml));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.GETVAR /* 55 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.SETVAR /* 56 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(nccOKIk2y(j, b8g2emml));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.CATCH_SCOPE /* 57 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_KEYS /* 58 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml)).booleanValue();
                        Charset charset2 = rrq6Us.f6rOkeW;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_VALUES /* 59 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = ((String) HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml)).hashCode();
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_ARRAY /* 60 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_NEXT /* 62 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ENUM_ID /* 63 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.THISFN /* 64 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.RETURN_RESULT /* 65 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(nccOKIk2y(j, b8g2emml));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.ARRAYLIT /* 66 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = u7AVZt5(j, b8g2emml);
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.OBJECTLIT /* 67 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = rrq6Us.whjgU(nccOKIk2y(j, b8g2emml));
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
                case Token.GET_REF /* 68 */:
                    if (VqSO4Lt(i5, i4, b8g2emml)) {
                        i = i3 * 53;
                        whjgU = HXfQI.ezDzCv6.pCMOplmOO(j, b8g2emml).hashCode();
                        i3 = whjgU + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.ETXmI.getClass();
        return b8g2emml.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009f, code lost:
    
        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r10.AAWjF6fH(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void qLct9R1Ik(Object obj, int i, Object obj2, fYN1hXXHC fyn1hxxhc, ZsGXTw2sM zsGXTw2sM) {
        long jFnKp = jFnKp(i) & 1048575;
        Object pCMOplmOO = HXfQI.ezDzCv6.pCMOplmOO(jFnKp, obj);
        S4NHigO s4NHigO = this.yzolvGg;
        if (pCMOplmOO == null) {
            s4NHigO.getClass();
            pCMOplmOO = rnbX1nxIf.AAWjF6fH.whjgU();
            HXfQI.wZgCypW(obj, jFnKp, pCMOplmOO);
        } else {
            s4NHigO.getClass();
            if (!((rnbX1nxIf) pCMOplmOO).ADIKda) {
                rnbX1nxIf whjgU = rnbX1nxIf.AAWjF6fH.whjgU();
                S4NHigO.f6rOkeW(whjgU, pCMOplmOO);
                HXfQI.wZgCypW(obj, jFnKp, whjgU);
                pCMOplmOO = whjgU;
            }
        }
        s4NHigO.getClass();
        rnbX1nxIf rnbx1nxif = (rnbX1nxIf) pCMOplmOO;
        UI_un0 un0Var = ((sWoMleR) obj2).f6rOkeW;
        zsGXTw2sM.nRQYckxJL(2);
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) zsGXTw2sM.yzolvGg;
        int QVd7WzeM = ikXwYNXjC.QVd7WzeM(ikXwYNXjC.wG8XtF());
        Object obj3 = un0Var.ETXmI;
        Object obj4 = "";
        Object obj5 = obj3;
        while (true) {
            try {
                int ul9uLJUM = zsGXTw2sM.ul9uLJUM();
                if (ul9uLJUM == Integer.MAX_VALUE || ikXwYNXjC.ul9uLJUM()) {
                    break;
                }
                if (ul9uLJUM == 1) {
                    obj4 = zsGXTw2sM.u7AVZt5((z7RU7NG) un0Var.AAWjF6fH, null, null);
                } else if (ul9uLJUM != 2) {
                    try {
                        if (!zsGXTw2sM.vm8bbaTX()) {
                            throw new aQyFXlK("Unable to parse map entry.");
                        }
                    } catch (pSga7lYRC unused) {
                        if (!zsGXTw2sM.vm8bbaTX()) {
                            throw new aQyFXlK("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj5 = zsGXTw2sM.u7AVZt5((z7RU7NG) un0Var.QVd7WzeM, obj3.getClass(), fyn1hxxhc);
                }
            } catch (Throwable th) {
                ikXwYNXjC.AAWjF6fH(QVd7WzeM);
                throw th;
            }
        }
    }

    public final void rGxYDgGQl(Object obj, int i, Object obj2) {
        int[] iArr = this.f6rOkeW;
        int i2 = iArr[i];
        if (VqSO4Lt(i2, i, obj2)) {
            long jFnKp = jFnKp(i) & 1048575;
            Unsafe unsafe = wZgCypW;
            Object object = unsafe.getObject(obj2, jFnKp);
            if (object == null) {
                Analytics_hLre3N.l844Z(iArr[i], obj2);
                return;
            }
            XLjnt yzolvGg = yzolvGg(i);
            if (!VqSO4Lt(i2, i, obj)) {
                if (K9OlLG(object)) {
                    b8G2emmL ul9uLJUM = yzolvGg.ul9uLJUM();
                    yzolvGg.f6rOkeW(ul9uLJUM, object);
                    unsafe.putObject(obj, jFnKp, ul9uLJUM);
                } else {
                    unsafe.putObject(obj, jFnKp, object);
                }
                j8bBm6Bc(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jFnKp);
            if (!K9OlLG(object2)) {
                b8G2emmL ul9uLJUM2 = yzolvGg.ul9uLJUM();
                yzolvGg.f6rOkeW(ul9uLJUM2, object2);
                unsafe.putObject(obj, jFnKp, ul9uLJUM2);
                object2 = ul9uLJUM2;
            }
            yzolvGg.f6rOkeW(object2, object);
        }
    }

    public final void rj2oTU(Object obj, int i, Object obj2) {
        if (LyrUgTu(i, obj2)) {
            long jFnKp = jFnKp(i) & 1048575;
            Unsafe unsafe = wZgCypW;
            Object object = unsafe.getObject(obj2, jFnKp);
            if (object == null) {
                Analytics_hLre3N.l844Z(this.f6rOkeW[i], obj2);
                return;
            }
            XLjnt yzolvGg = yzolvGg(i);
            if (!LyrUgTu(i, obj)) {
                if (K9OlLG(object)) {
                    b8G2emmL ul9uLJUM = yzolvGg.ul9uLJUM();
                    yzolvGg.f6rOkeW(ul9uLJUM, object);
                    unsafe.putObject(obj, jFnKp, ul9uLJUM);
                } else {
                    unsafe.putObject(obj, jFnKp, object);
                }
                lfEweIeJ(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jFnKp);
            if (!K9OlLG(object2)) {
                b8G2emmL ul9uLJUM2 = yzolvGg.ul9uLJUM();
                yzolvGg.f6rOkeW(ul9uLJUM2, object2);
                unsafe.putObject(obj, jFnKp, ul9uLJUM2);
                object2 = ul9uLJUM2;
            }
            yzolvGg.f6rOkeW(object2, object);
        }
    }

    @Override // defpackage.XLjnt
    public final b8G2emmL ul9uLJUM() {
        this.AAWjF6fH.getClass();
        return ((b8G2emmL) this.l844Z).ADIKda();
    }

    public final Object v1apS(int i, int i2, Object obj) {
        XLjnt yzolvGg = yzolvGg(i2);
        if (!VqSO4Lt(i, i2, obj)) {
            return yzolvGg.ul9uLJUM();
        }
        Object object = wZgCypW.getObject(obj, jFnKp(i2) & 1048575);
        if (K9OlLG(object)) {
            return object;
        }
        b8G2emmL ul9uLJUM = yzolvGg.ul9uLJUM();
        if (object != null) {
            yzolvGg.f6rOkeW(ul9uLJUM, object);
        }
        return ul9uLJUM;
    }

    public final void wDcZsq(int i, ZsGXTw2sM zsGXTw2sM, Object obj) {
        if ((536870912 & i) != 0) {
            zsGXTw2sM.nRQYckxJL(2);
            HXfQI.wZgCypW(obj, i & 1048575, ((IkXwYNXjC) zsGXTw2sM.yzolvGg).nccOKIk2y());
        } else if (!this.UgSSdblux) {
            HXfQI.wZgCypW(obj, i & 1048575, zsGXTw2sM.K9OlLG());
        } else {
            zsGXTw2sM.nRQYckxJL(2);
            HXfQI.wZgCypW(obj, i & 1048575, ((IkXwYNXjC) zsGXTw2sM.yzolvGg).u7AVZt5());
        }
    }

    public final void wG8XtF(Object obj, long j, ZsGXTw2sM zsGXTw2sM, XLjnt xLjnt, fYN1hXXHC fyn1hxxhc) {
        int efpUr;
        this.QVd7WzeM.getClass();
        yNnLs f6rOkeW = lb71R0A.f6rOkeW(j, obj);
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) zsGXTw2sM.yzolvGg;
        int i = zsGXTw2sM.AAWjF6fH;
        if ((i & 7) != 3) {
            throw aQyFXlK.whjgU();
        }
        do {
            b8G2emmL ul9uLJUM = xLjnt.ul9uLJUM();
            zsGXTw2sM.pCMOplmOO(ul9uLJUM, xLjnt, fyn1hxxhc);
            xLjnt.whjgU(ul9uLJUM);
            ((sql4C0wYA) f6rOkeW).add(ul9uLJUM);
            if (ikXwYNXjC.ul9uLJUM() || zsGXTw2sM.ETXmI != 0) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == i);
        zsGXTw2sM.ETXmI = efpUr;
    }

    public final boolean wZgCypW(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? LyrUgTu(i, obj) : (i3 & i4) != 0;
    }

    @Override // defpackage.XLjnt
    public final void whjgU(Object obj) {
        if (K9OlLG(obj)) {
            if (obj instanceof b8G2emmL) {
                b8G2emmL b8g2emml = (b8G2emmL) obj;
                b8g2emml.QVd7WzeM(Integer.MAX_VALUE);
                b8g2emml.memoizedHashCode = 0;
                b8g2emml.pCMOplmOO();
            }
            int[] iArr = this.f6rOkeW;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int jFnKp = jFnKp(i);
                long j = 1048575 & jFnKp;
                int BeCsUfuE = BeCsUfuE(jFnKp);
                if (BeCsUfuE != 9) {
                    if (BeCsUfuE != 60 && BeCsUfuE != 68) {
                        switch (BeCsUfuE) {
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
                                this.QVd7WzeM.getClass();
                                sql4C0wYA sql4c0wya = (sql4C0wYA) ((yNnLs) HXfQI.ezDzCv6.pCMOplmOO(j, obj));
                                if (sql4c0wya.ADIKda) {
                                    sql4c0wya.ADIKda = false;
                                    break;
                                } else {
                                    break;
                                }
                            case Token.THROW /* 50 */:
                                Unsafe unsafe = wZgCypW;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.yzolvGg.getClass();
                                    ((rnbX1nxIf) object).ADIKda = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (VqSO4Lt(iArr[i], i, obj)) {
                        yzolvGg(i).whjgU(wZgCypW.getObject(obj, j));
                    }
                }
                if (LyrUgTu(i, obj)) {
                    yzolvGg(i).whjgU(wZgCypW.getObject(obj, j));
                }
            }
            this.ETXmI.getClass();
            rYogPn ryogpn = ((b8G2emmL) obj).unknownFields;
            if (ryogpn.l844Z) {
                ryogpn.l844Z = false;
            }
        }
    }

    public final XLjnt yzolvGg(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.whjgU;
        XLjnt xLjnt = (XLjnt) objArr[i2];
        if (xLjnt != null) {
            return xLjnt;
        }
        XLjnt f6rOkeW = wBmN8tg1.ezDzCv6.f6rOkeW((Class) objArr[i2 + 1]);
        objArr[i2] = f6rOkeW;
        return f6rOkeW;
    }
}
