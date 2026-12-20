package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class NVz6K5T {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("baseColorTexture", "metallicRoughnessTexture", "normalTexture", "occlusionTexture", "emissiveTexture");

    public static final float ezDzCv6(k4sb4Rv k4sb4rv, int i, int i2, int i3, int i4) {
        return (k4sb4rv.ezDzCv6[EffectDef_p54LN8d.Nz1TwXGk(i3, 0, i2 - 1) + (EffectDef_p54LN8d.Nz1TwXGk(i4, 0, i - 1) * i2)] & 255) / 255.0f;
    }

    public static String f6rOkeW(String str, byte[] bArr) {
        str.getClass();
        Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(3, bArr.length), 4);
        int i = QsFrG.ADIKda;
        int i2 = QsFrG.AAWjF6fH;
        int i3 = QsFrG.QVd7WzeM;
        boolean Ads_z = false;
        boolean z2 = true;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            boolean z3 = false;
            boolean Ads_z4 = true;
            while (true) {
                int i4 = bArr[i] & 255;
                if (i4 != 255) {
                    z3 = true;
                }
                if (i4 != 0 && i4 != 255) {
                    Ads_z4 = false;
                }
                if (i == i2) {
                    break;
                }
                i += i3;
            }
            Ads_z = z3;
            z2 = Ads_z4;
        }
        return !Ads_z ? str : (str.equals("BLEND") || !z2) ? "BLEND" : "MASK";
    }

    public static k4sb4Rv l844Z(lSDO98 lsdo98) {
        int i = lsdo98.f6rOkeW;
        int i2 = lsdo98.whjgU;
        int i3 = i * i2;
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 4;
            byte[] bArr2 = lsdo98.ezDzCv6;
            int i6 = bArr2[i5] & 255;
            bArr[i4] = (byte) (H6OWkXZ5h.l844Z(bArr2[i5 + 2] & 255, 19, ((bArr2[i5 + 1] & 255) * 183) + (i6 * 54), Token.CATCH) >> 8);
        }
        return new k4sb4Rv(bArr, i, i2);
    }

    public static final byte ul9uLJUM(float f) {
        return (byte) EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(((f * 0.5f) + 0.5f) * 255.0f), 0, 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0229 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mWXOb whjgU(List list, fSs51 fss51, HZG6iE9 hZG6iE9, dLG4I dlg4i, int i, Yuw8yeiD yuw8yeiD) {
        ArrayList arrayList;
        Iterator it;
        String str;
        kwxop kwxopVar;
        tvAmOQAiJ tvamoqaij;
        k4sb4Rv l844Z;
        k4sb4Rv l844Z2;
        k4sb4Rv k4sb4rv;
        k4sb4Rv k4sb4rv2;
        int i2;
        k4sb4Rv k4sb4rv3;
        int i3;
        tvAmOQAiJ tvamoqaij2;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String str2;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList2;
        lSDO98 ul9uLJUM;
        float f;
        String str3;
        long j;
        long j2;
        long j3;
        lSDO98 ul9uLJUM2;
        lSDO98 ul9uLJUM3;
        byte[] bArr;
        lSDO98 lsdo98;
        int i4;
        int i5;
        byte[] bArr2;
        lSDO98 lsdo982;
        byte Ads_b;
        int i6;
        list.getClass();
        hZG6iE9.getClass();
        dlg4i.getClass();
        boolean Ads_z = true;
        if (1 > i || i >= 2049) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        yjvenPci yjvenpci = new yjvenPci(fss51, hZG6iE9, dlg4i, i, yuw8yeiD);
        LinkedHashMap linkedHashMap4 = (LinkedHashMap) yjvenpci.UgSSdblux;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            kwxop kwxopVar2 = (kwxop) it2.next();
            Float valueOf = Float.valueOf(1.0f);
            kwxopVar2.getClass();
            String str4 = kwxopVar2.f6rOkeW;
            ((Yuw8yeiD) yjvenpci.l844Z).f6rOkeW();
            Map map = kwxopVar2.l844Z;
            Set keySet = map.keySet();
            String str5 = ".tga";
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                Iterator it3 = keySet.iterator();
                while (it3.hasNext()) {
                    if (Model3D_UkhMl.f6rOkeW.contains((String) it3.next())) {
                        break;
                    }
                }
            }
            Collection values = map.values();
            if ((values instanceof Collection) && values.isEmpty()) {
                linkedHashMap3 = linkedHashMap4;
                arrayList2 = arrayList3;
                it = it2;
            } else {
                Iterator it4 = values.iterator();
                while (it4.hasNext()) {
                    if (T2AXuk0.BeCsUfuE(((tvAmOQAiJ) it4.next()).f6rOkeW, ".tga", Ads_z)) {
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap(map);
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap(kwxopVar2.ul9uLJUM);
                        String str6 = kwxopVar2.UgSSdblux;
                        tvAmOQAiJ tvamoqaij3 = (tvAmOQAiJ) linkedHashMap5.remove("opacityTexture");
                        if (tvamoqaij3 != null) {
                            String str7 = tvamoqaij3.f6rOkeW;
                            tvAmOQAiJ tvamoqaij4 = (tvAmOQAiJ) linkedHashMap5.get("baseColorTexture");
                            it = it2;
                            if (tvamoqaij4 != null) {
                                String str8 = tvamoqaij4.f6rOkeW;
                                if (T2AXuk0.HyZdy(str8, str7, Ads_z)) {
                                    str6 = f6rOkeW(str6, yjvenpci.f6rOkeW(str8, yjvenpci.l844Z(str8)).ezDzCv6);
                                    arrayList = arrayList3;
                                }
                            }
                            lSDO98 ul9uLJUM4 = yjvenpci.ul9uLJUM(str7);
                            if (ul9uLJUM4 != null) {
                                int i7 = ul9uLJUM4.whjgU;
                                int Ads_i8 = ul9uLJUM4.f6rOkeW;
                                kwxopVar = kwxopVar2;
                                byte[] bArr3 = ul9uLJUM4.ezDzCv6;
                                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(3, bArr3.length), 4);
                                int UI_i9 = QsFrG.ADIKda;
                                arrayList = arrayList3;
                                int i10 = QsFrG.AAWjF6fH;
                                int i11 = QsFrG.QVd7WzeM;
                                if ((i11 <= 0 || UI_i9 > i10) && (i11 >= 0 || i10 > UI_i9)) {
                                    str = ".tga";
                                } else {
                                    while (true) {
                                        str = str5;
                                        if (bArr3[UI_i9] == -1) {
                                            if (UI_i9 == i10) {
                                                break;
                                            }
                                            UI_i9 += i11;
                                            str5 = str;
                                        } else {
                                            int i12 = Ads_i8 * i7;
                                            bArr = new byte[i12];
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                bArr[i13] = bArr3[(i13 * 4) + 3];
                                            }
                                        }
                                    }
                                    k4sb4Rv k4sb4rv4 = new k4sb4Rv(bArr, Ads_i8, i7);
                                    if (tvamoqaij4 == null) {
                                        String str9 = tvamoqaij4.f6rOkeW;
                                        lsdo98 = yjvenpci.f6rOkeW(str9, yjvenpci.l844Z(str9));
                                    } else {
                                        lsdo98 = null;
                                    }
                                    if (lsdo98 != null) {
                                        Ads_i8 = lsdo98.f6rOkeW;
                                    }
                                    if (lsdo98 != null) {
                                        i7 = lsdo98.whjgU;
                                    }
                                    byte[] f6rOkeW2 = k4sb4rv4.f6rOkeW(Ads_i8, i7);
                                    i4 = Ads_i8 * i7;
                                    byte[] bArr4 = new byte[i4 * 4];
                                    i5 = 0;
                                    while (i5 < i4) {
                                        int i14 = i5 * 4;
                                        if (lsdo98 == null) {
                                            bArr4[i14] = -1;
                                            bArr4[i14 + 1] = -1;
                                            bArr4[i14 + 2] = -1;
                                            bArr2 = f6rOkeW2;
                                        } else {
                                            bArr2 = f6rOkeW2;
                                            byte[] bArr5 = lsdo98.ezDzCv6;
                                            bArr4[i14] = bArr5[i14];
                                            int i15 = i14 + 1;
                                            bArr4[i15] = bArr5[i15];
                                            int i16 = i14 + 2;
                                            bArr4[i16] = bArr5[i16];
                                        }
                                        if (lsdo98 != null) {
                                            byte b2 = lsdo98.ezDzCv6[i14 + 3];
                                            lsdo982 = lsdo98;
                                            Ads_b = 255;
                                            i6 = b2 & 255;
                                        } else {
                                            lsdo982 = lsdo98;
                                            Ads_b = 255;
                                            i6 = 255;
                                        }
                                        bArr4[i14 + 3] = (byte) ((((bArr2[i5] & Ads_b) * i6) + Token.WITH) / Ads_b);
                                        i5++;
                                        f6rOkeW2 = bArr2;
                                        lsdo98 = lsdo982;
                                    }
                                    linkedHashMap5.put("baseColorTexture", tvAmOQAiJ.f6rOkeW(tvamoqaij4 != null ? tvamoqaij3 : tvamoqaij4, yjvenpci.UgSSdblux(str4, "baseColor", new lSDO98(bArr4, Ads_i8, i7)), "srgb", Token.DO));
                                    str6 = f6rOkeW(str6, bArr4);
                                    String str10 = str6;
                                    tvamoqaij = (tvAmOQAiJ) linkedHashMap5.remove("roughnessTexture");
                                    tvAmOQAiJ tvamoqaij5 = (tvAmOQAiJ) linkedHashMap5.remove("metallicTexture");
                                    l844Z = (tvamoqaij != null || (ul9uLJUM3 = yjvenpci.ul9uLJUM(tvamoqaij.f6rOkeW)) == null) ? null : l844Z(ul9uLJUM3);
                                    l844Z2 = (tvamoqaij5 != null || (ul9uLJUM2 = yjvenpci.ul9uLJUM(tvamoqaij5.f6rOkeW)) == null) ? null : l844Z(ul9uLJUM2);
                                    if (l844Z == null || l844Z2 != null) {
                                        if (l844Z != null) {
                                            tvamoqaij.getClass();
                                        } else {
                                            tvamoqaij5.getClass();
                                            tvamoqaij = tvamoqaij5;
                                        }
                                        if (l844Z != null || (l844Z2 != null && l844Z2.f6rOkeW * l844Z2.whjgU > l844Z.f6rOkeW * l844Z.whjgU)) {
                                            l844Z2.getClass();
                                            k4sb4rv = l844Z2;
                                        } else {
                                            k4sb4rv = l844Z;
                                        }
                                        int i17 = k4sb4rv.f6rOkeW;
                                        int i18 = k4sb4rv.whjgU;
                                        byte[] f6rOkeW3 = l844Z != null ? l844Z.f6rOkeW(i17, i18) : null;
                                        byte[] f6rOkeW4 = l844Z2 != null ? l844Z2.f6rOkeW(i17, i18) : null;
                                        byte[] bArr6 = new byte[i17 * i18 * 4];
                                        k4sb4rv2 = l844Z;
                                        i2 = i17 * i18;
                                        k4sb4rv3 = l844Z2;
                                        for (i3 = 0; i3 < i2; i3++) {
                                            int i19 = i3 * 4;
                                            bArr6[i19] = -1;
                                            bArr6[i19 + 1] = f6rOkeW3 != null ? f6rOkeW3[i3] : (byte) -1;
                                            bArr6[i19 + 2] = f6rOkeW4 != null ? f6rOkeW4[i3] : (byte) -1;
                                            bArr6[i19 + 3] = -1;
                                        }
                                        linkedHashMap5.put("metallicRoughnessTexture", tvAmOQAiJ.f6rOkeW(tvamoqaij, yjvenpci.UgSSdblux(str4, "metallicRoughness", new lSDO98(bArr6, i17, i18)), "linear", Token.DO));
                                        if (k4sb4rv2 != null) {
                                            linkedHashMap6.put("roughnessFactor", valueOf);
                                        }
                                        if (k4sb4rv3 != null) {
                                            linkedHashMap6.put("metallicFactor", valueOf);
                                        }
                                    }
                                    tvamoqaij2 = (tvAmOQAiJ) linkedHashMap5.remove("bumpTexture");
                                    Float f2 = (Float) linkedHashMap6.remove("bumpScale");
                                    float floatValue = f2 != null ? f2.floatValue() : 1.0f;
                                    if (tvamoqaij2 != null) {
                                        String str11 = "normalTexture";
                                        if (!linkedHashMap5.containsKey("normalTexture") && (ul9uLJUM = yjvenpci.ul9uLJUM(tvamoqaij2.f6rOkeW)) != null) {
                                            byte[] bArr7 = ul9uLJUM.ezDzCv6;
                                            int efpUr = EffectDef_P7QN3tBz.efpUr(0, bArr7.length - 1, 4);
                                            long j4 = 0;
                                            if (efpUr >= 0) {
                                                int i20 = 0;
                                                j = 0;
                                                j2 = 0;
                                                j3 = 0;
                                                while (true) {
                                                    f = floatValue;
                                                    int DataModel_i21 = bArr7[i20] & 255;
                                                    byte[] bArr8 = bArr7;
                                                    int i22 = bArr8[i20 + 1] & 255;
                                                    str2 = str10;
                                                    int i23 = bArr8[i20 + 2] & 255;
                                                    str3 = str11;
                                                    j4 += DataModel_i21;
                                                    j += i22;
                                                    j2 += i23;
                                                    if (i23 > DataModel_i21 && i23 > i22) {
                                                        j3++;
                                                    }
                                                    if (i20 == efpUr) {
                                                        break;
                                                    }
                                                    i20 += 4;
                                                    bArr7 = bArr8;
                                                    floatValue = f;
                                                    str11 = str3;
                                                    str10 = str2;
                                                }
                                            } else {
                                                f = floatValue;
                                                str3 = "normalTexture";
                                                str2 = str10;
                                                j = 0;
                                                j2 = 0;
                                                j3 = 0;
                                            }
                                            long j5 = ul9uLJUM.f6rOkeW * ul9uLJUM.whjgU;
                                            String str12 = "scale";
                                            if (Math.abs((j4 / j5) - 128) > 24 || Math.abs((j / j5) - 128) > 24 || j2 / j5 < 200 || j3 * 10 <= j5 * 9) {
                                                String str13 = str3;
                                                k4sb4Rv l844Z3 = l844Z(ul9uLJUM);
                                                int i24 = l844Z3.f6rOkeW;
                                                int i25 = l844Z3.whjgU;
                                                byte[] bArr9 = new byte[i24 * i25 * 4];
                                                int i26 = 0;
                                                while (i26 < i25) {
                                                    int i27 = 0;
                                                    while (i27 < i24) {
                                                        LinkedHashMap linkedHashMap7 = linkedHashMap4;
                                                        int i28 = i27 + 1;
                                                        Float f3 = valueOf;
                                                        int i29 = i26 - 1;
                                                        LinkedHashMap linkedHashMap8 = linkedHashMap6;
                                                        int i30 = i26 + 1;
                                                        String str14 = str12;
                                                        int i31 = i27 - 1;
                                                        String str15 = str13;
                                                        float f4 = (-((ezDzCv6(l844Z3, i25, i24, i28, i30) + ((ezDzCv6(l844Z3, i25, i24, i28, i26) * 2.0f) + ezDzCv6(l844Z3, i25, i24, i28, i29))) - (ezDzCv6(l844Z3, i25, i24, i31, i30) + ((ezDzCv6(l844Z3, i25, i24, i31, i26) * 2.0f) + ezDzCv6(l844Z3, i25, i24, i31, i29))))) * f;
                                                        float ezDzCv6 = ((ezDzCv6(l844Z3, i25, i24, i28, i30) + ((ezDzCv6(l844Z3, i25, i24, i27, i30) * 2.0f) + ezDzCv6(l844Z3, i25, i24, i31, i30))) - (ezDzCv6(l844Z3, i25, i24, i28, i29) + ((ezDzCv6(l844Z3, i25, i24, i27, i29) * 2.0f) + ezDzCv6(l844Z3, i25, i24, i31, i29)))) * f;
                                                        float sqrt = (float) Math.sqrt(x81uH1X.kYyJL6z(ezDzCv6, ezDzCv6, f4 * f4, 1.0f));
                                                        int ul9uLJUM5 = lwH0w.ul9uLJUM(i26, i24, i27, 4);
                                                        bArr9[ul9uLJUM5] = ul9uLJUM(f4 / sqrt);
                                                        bArr9[ul9uLJUM5 + 1] = ul9uLJUM(ezDzCv6 / sqrt);
                                                        bArr9[ul9uLJUM5 + 2] = ul9uLJUM(1.0f / sqrt);
                                                        bArr9[ul9uLJUM5 + 3] = -1;
                                                        i27 = i28;
                                                        l844Z3 = l844Z3;
                                                        valueOf = f3;
                                                        linkedHashMap6 = linkedHashMap8;
                                                        str12 = str14;
                                                        str13 = str15;
                                                        linkedHashMap4 = linkedHashMap7;
                                                    }
                                                    i26++;
                                                    l844Z3 = l844Z3;
                                                    str12 = str12;
                                                    str13 = str13;
                                                }
                                                linkedHashMap = linkedHashMap4;
                                                linkedHashMap5.put(str13, tvAmOQAiJ.f6rOkeW(tvamoqaij2, yjvenpci.UgSSdblux(str4, "normal", new lSDO98(bArr9, i24, i25)), "linear", Token.DO));
                                                linkedHashMap2 = linkedHashMap6;
                                                linkedHashMap2.put(str12, valueOf);
                                            } else {
                                                linkedHashMap5.put(str3, tvAmOQAiJ.f6rOkeW(tvamoqaij2, null, "linear", Token.FOR));
                                                linkedHashMap6.put("scale", Float.valueOf(f));
                                                linkedHashMap = linkedHashMap4;
                                                linkedHashMap2 = linkedHashMap6;
                                            }
                                            for (String str16 : f6rOkeW) {
                                                tvAmOQAiJ tvamoqaij6 = (tvAmOQAiJ) linkedHashMap5.get(str16);
                                                if (tvamoqaij6 != null) {
                                                    String str17 = tvamoqaij6.f6rOkeW;
                                                    LinkedHashMap linkedHashMap9 = linkedHashMap;
                                                    if (linkedHashMap9.containsKey(str17)) {
                                                        linkedHashMap = linkedHashMap9;
                                                    } else {
                                                        String str18 = str;
                                                        if (T2AXuk0.BeCsUfuE(str17, str18, true)) {
                                                            byte[] l844Z4 = yjvenpci.l844Z(str17);
                                                            if (EffectDef_SzY3wFc.u7AVZt5(str17, l844Z4)) {
                                                                HashMap hashMap = (HashMap) yjvenpci.pCMOplmOO;
                                                                String lowerCase = str17.toLowerCase(Locale.ROOT);
                                                                lowerCase.getClass();
                                                                Object obj = hashMap.get(lowerCase);
                                                                if (obj == null) {
                                                                    obj = yjvenpci.UgSSdblux(str4, FrFCZD.ICM9sxe(str16, "Texture"), EffectDef_SzY3wFc.LyrUgTu(yjvenpci.f6rOkeW, l844Z4));
                                                                    hashMap.put(lowerCase, obj);
                                                                }
                                                                linkedHashMap5.put(str16, tvAmOQAiJ.f6rOkeW(tvamoqaij6, (String) obj, null, Token.VAR));
                                                            }
                                                        }
                                                        linkedHashMap = linkedHashMap9;
                                                        str = str18;
                                                    }
                                                }
                                            }
                                            linkedHashMap3 = linkedHashMap;
                                            Ads_z = true;
                                            kwxopVar2 = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.WfEYtijf(linkedHashMap2), P70L5.WfEYtijf(linkedHashMap5), str2, false, 71);
                                            arrayList2 = arrayList;
                                        }
                                    }
                                    linkedHashMap = linkedHashMap4;
                                    linkedHashMap2 = linkedHashMap6;
                                    str2 = str10;
                                    while (r1.hasNext()) {
                                    }
                                    linkedHashMap3 = linkedHashMap;
                                    Ads_z = true;
                                    kwxopVar2 = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.WfEYtijf(linkedHashMap2), P70L5.WfEYtijf(linkedHashMap5), str2, false, 71);
                                    arrayList2 = arrayList;
                                }
                                bArr = l844Z(ul9uLJUM4).ezDzCv6;
                                k4sb4Rv k4sb4rv42 = new k4sb4Rv(bArr, Ads_i8, i7);
                                if (tvamoqaij4 == null) {
                                }
                                if (lsdo98 != null) {
                                }
                                if (lsdo98 != null) {
                                }
                                byte[] f6rOkeW22 = k4sb4rv42.f6rOkeW(Ads_i8, i7);
                                i4 = Ads_i8 * i7;
                                byte[] bArr42 = new byte[i4 * 4];
                                i5 = 0;
                                while (i5 < i4) {
                                }
                                linkedHashMap5.put("baseColorTexture", tvAmOQAiJ.f6rOkeW(tvamoqaij4 != null ? tvamoqaij3 : tvamoqaij4, yjvenpci.UgSSdblux(str4, "baseColor", new lSDO98(bArr42, Ads_i8, i7)), "srgb", Token.DO));
                                str6 = f6rOkeW(str6, bArr42);
                                String str102 = str6;
                                tvamoqaij = (tvAmOQAiJ) linkedHashMap5.remove("roughnessTexture");
                                tvAmOQAiJ tvamoqaij52 = (tvAmOQAiJ) linkedHashMap5.remove("metallicTexture");
                                if (tvamoqaij != null) {
                                }
                                if (tvamoqaij52 != null) {
                                }
                                if (l844Z == null) {
                                }
                                if (l844Z != null) {
                                }
                                if (l844Z != null) {
                                }
                                l844Z2.getClass();
                                k4sb4rv = l844Z2;
                                int i172 = k4sb4rv.f6rOkeW;
                                int i182 = k4sb4rv.whjgU;
                                if (l844Z != null) {
                                }
                                if (l844Z2 != null) {
                                }
                                byte[] bArr62 = new byte[i172 * i182 * 4];
                                k4sb4rv2 = l844Z;
                                i2 = i172 * i182;
                                k4sb4rv3 = l844Z2;
                                while (i3 < i2) {
                                }
                                linkedHashMap5.put("metallicRoughnessTexture", tvAmOQAiJ.f6rOkeW(tvamoqaij, yjvenpci.UgSSdblux(str4, "metallicRoughness", new lSDO98(bArr62, i172, i182)), "linear", Token.DO));
                                if (k4sb4rv2 != null) {
                                }
                                if (k4sb4rv3 != null) {
                                }
                                tvamoqaij2 = (tvAmOQAiJ) linkedHashMap5.remove("bumpTexture");
                                Float f22 = (Float) linkedHashMap6.remove("bumpScale");
                                if (f22 != null) {
                                }
                                if (tvamoqaij2 != null) {
                                }
                                linkedHashMap = linkedHashMap4;
                                linkedHashMap2 = linkedHashMap6;
                                str2 = str102;
                                while (r1.hasNext()) {
                                }
                                linkedHashMap3 = linkedHashMap;
                                Ads_z = true;
                                kwxopVar2 = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.WfEYtijf(linkedHashMap2), P70L5.WfEYtijf(linkedHashMap5), str2, false, 71);
                                arrayList2 = arrayList;
                            }
                            arrayList = arrayList3;
                        } else {
                            arrayList = arrayList3;
                            it = it2;
                        }
                        kwxopVar = kwxopVar2;
                        str = ".tga";
                        String str1022 = str6;
                        tvamoqaij = (tvAmOQAiJ) linkedHashMap5.remove("roughnessTexture");
                        tvAmOQAiJ tvamoqaij522 = (tvAmOQAiJ) linkedHashMap5.remove("metallicTexture");
                        if (tvamoqaij != null) {
                        }
                        if (tvamoqaij522 != null) {
                        }
                        if (l844Z == null) {
                        }
                        if (l844Z != null) {
                        }
                        if (l844Z != null) {
                        }
                        l844Z2.getClass();
                        k4sb4rv = l844Z2;
                        int i1722 = k4sb4rv.f6rOkeW;
                        int i1822 = k4sb4rv.whjgU;
                        if (l844Z != null) {
                        }
                        if (l844Z2 != null) {
                        }
                        byte[] bArr622 = new byte[i1722 * i1822 * 4];
                        k4sb4rv2 = l844Z;
                        i2 = i1722 * i1822;
                        k4sb4rv3 = l844Z2;
                        while (i3 < i2) {
                        }
                        linkedHashMap5.put("metallicRoughnessTexture", tvAmOQAiJ.f6rOkeW(tvamoqaij, yjvenpci.UgSSdblux(str4, "metallicRoughness", new lSDO98(bArr622, i1722, i1822)), "linear", Token.DO));
                        if (k4sb4rv2 != null) {
                        }
                        if (k4sb4rv3 != null) {
                        }
                        tvamoqaij2 = (tvAmOQAiJ) linkedHashMap5.remove("bumpTexture");
                        Float f222 = (Float) linkedHashMap6.remove("bumpScale");
                        if (f222 != null) {
                        }
                        if (tvamoqaij2 != null) {
                        }
                        linkedHashMap = linkedHashMap4;
                        linkedHashMap2 = linkedHashMap6;
                        str2 = str1022;
                        while (r1.hasNext()) {
                        }
                        linkedHashMap3 = linkedHashMap;
                        Ads_z = true;
                        kwxopVar2 = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.WfEYtijf(linkedHashMap2), P70L5.WfEYtijf(linkedHashMap5), str2, false, 71);
                        arrayList2 = arrayList;
                    }
                }
                linkedHashMap3 = linkedHashMap4;
                it = it2;
                arrayList2 = arrayList3;
            }
            arrayList2.add(kwxopVar2);
            arrayList3 = arrayList2;
            linkedHashMap4 = linkedHashMap3;
            it2 = it;
        }
        return new mWXOb(arrayList3, P70L5.WfEYtijf(linkedHashMap4), BVWVeKmIb.veVFw0SX((LinkedHashSet) yjvenpci.HFMOOd6dn));
    }
}
