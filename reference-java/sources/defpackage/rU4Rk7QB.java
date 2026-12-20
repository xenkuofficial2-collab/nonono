package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class rU4Rk7QB {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("Blur", "Color", "Light", "Scale", "Slide", "Time");

    public static boolean AAWjF6fH(Map map) {
        map.getClass();
        if (!f6rOkeW(map) || !HFMOOd6dn("time", map)) {
            return false;
        }
        Float f = (Float) map.get("timeAmount");
        if ((f != null ? f.floatValue() : 50.0f) <= TimelineKeyframeEngine.ezDzCv6) {
            return false;
        }
        Float f2 = (Float) map.get("amount");
        return (f2 != null ? f2.floatValue() : 1.0f) > TimelineKeyframeEngine.ezDzCv6;
    }

    public static SEbpc4 ADIKda(double d, double d2, int i) {
        long j = (long) (d / d2);
        double ETXmI = (ETXmI(i, j) + j) * d2;
        if (d < ETXmI) {
            long j2 = j - 1;
            return new SEbpc4((ETXmI(i, j2) + j2) * d2, ETXmI);
        }
        long j3 = j + 1;
        return new SEbpc4(ETXmI, (ETXmI(i, j3) + j3) * d2);
    }

    public static double ETXmI(int i, long j) {
        long abs = Math.abs(j >= -4 ? j : -4L);
        if (abs > 9223372036854775801L) {
            abs = 9223372036854775801L;
        }
        long j2 = 214013;
        long j3 = 2531011;
        long j4 = 0;
        long j5 = 1;
        for (long j6 = abs + 6; j6 > 0; j6 >>>= 1) {
            if ((j6 & 1) != 0) {
                j5 = (j5 * j2) & 4294967295L;
                j4 = ((j4 * j2) + j3) & 4294967295L;
            }
            j3 = ((j2 + 1) * j3) & 4294967295L;
            j2 = (j2 * j2) & 4294967295L;
        }
        return (((((j5 * i) + j4) & 4294967295L) >>> 16) & 32767) / 32767.0d;
    }

    public static boolean HFMOOd6dn(String str, Map map) {
        map.getClass();
        Float f = (Float) map.get(str.concat("Enabled"));
        return (f != null ? f.floatValue() : str.equals("slide") ? 1.0f : TimelineKeyframeEngine.ezDzCv6) >= 0.5f;
    }

    public static int K9OlLG(String str) {
        switch (str.hashCode()) {
            case 3027047:
                return !str.equals("blur") ? 13000 : 9000;
            case 3560141:
                return !str.equals("time") ? 13000 : 10000;
            case 94842723:
                return !str.equals("color") ? 13000 : 12000;
            case 102970646:
                return !str.equals("light") ? 13000 : 11000;
            case 109526449:
                return !str.equals("slide") ? 13000 : 8000;
            default:
                return 13000;
        }
    }

    public static DataModel_yluye LyrUgTu(Map map, float f, int i, int i2, boolean Ads_z) {
        map.getClass();
        lWC9Aq pCMOplmOO = pCMOplmOO(map, "slide", f, i, Ads_z);
        long wZgCypW = wZgCypW(map, "slide", f, i, Ads_z);
        int yzolvGg = yzolvGg("slide", map);
        Float f2 = (Float) map.get("randomizeMin");
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        int i3 = i2 * 1000;
        double ETXmI = (ETXmI(yzolvGg + 23000 + i3, wZgCypW) * (1.0f - r4)) + EffectDef_p54LN8d.j8bBm6Bc(f2 != null ? f2.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Float f4 = (Float) map.get("amount");
        float floatValue = f4 != null ? f4.floatValue() : 1.0f;
        double f6rOkeW2 = lwH0w.f6rOkeW(2.0d, ETXmI, (((Float) map.get("slideTendency")) != null ? r4.floatValue() : 0.0f) + 1.0f, floatValue * (((Float) map.get("slideAmount")) != null ? r8.floatValue() : 50.0f) * 0.01d * pCMOplmOO.l844Z);
        Float f5 = (Float) map.get("slideDirection");
        if (f5 != null) {
            f3 = f5.floatValue();
        }
        double ETXmI2 = ((f3 * 3.141592653589793d) / 180.0d) - ((((ETXmI((yzolvGg + 20000) + i3, wZgCypW) - 0.5d) * 2.0d) * 3.141592653589793d) * (((Float) map.get("slideSpread")) != null ? r0.floatValue() : 1.0f));
        return new DataModel_yluye(Float.valueOf((float) (Math.sin(ETXmI2) * f6rOkeW2)), Float.valueOf((float) (Math.cos(ETXmI2) * f6rOkeW2)));
    }

    public static PoseTrack_j7lVMokh QVd7WzeM(Map map, float f, int i, boolean Ads_z) {
        map.getClass();
        lWC9Aq pCMOplmOO = pCMOplmOO(map, "slide", f, i, Ads_z);
        lWC9Aq pCMOplmOO2 = pCMOplmOO(map, "scale", f, i, Ads_z);
        Float f2 = (Float) map.get("amount");
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f2 != null ? f2.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f);
        Float f3 = (Float) map.get("slideAmount");
        float floatValue = f3 != null ? f3.floatValue() : 50.0f;
        if (floatValue < TimelineKeyframeEngine.ezDzCv6) {
            floatValue = 0.0f;
        }
        float f4 = floatValue * j8bBm6Bc * 0.01f * pCMOplmOO.whjgU;
        Float f5 = (Float) map.get("slideSpread");
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f5 != null ? f5.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        double floatValue2 = (((((Float) map.get("slideDirection")) != null ? r13.floatValue() : 0.0f) * 3.141592653589793d) / 180.0d) - ((((pCMOplmOO.ezDzCv6 - 0.5d) * 2.0d) * 3.141592653589793d) * j8bBm6Bc2);
        Float f6 = (Float) map.get("scaleOriginRandomize");
        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(f6 != null ? f6.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        double d = f4;
        float sin = (float) (Math.sin(floatValue2) * d);
        float cos = (float) (Math.cos(floatValue2) * d);
        Float UI_f7 = (Float) map.get("scaleAmount");
        float max = Math.max(0.01f, (j8bBm6Bc * (UI_f7 != null ? UI_f7.floatValue() : 50.0f) * 0.01f * pCMOplmOO2.f6rOkeW) + 1.0f);
        Float f8 = (Float) map.get("scaleOriginX");
        float whjgU = v9PYFr2V.whjgU(pCMOplmOO2.ezDzCv6, 0.5f, j8bBm6Bc3, f8 != null ? f8.floatValue() : 0.5f);
        Float Ads_f9 = (Float) map.get("scaleOriginY");
        return new PoseTrack_j7lVMokh(sin, cos, max, whjgU, (1.0f - (Ads_f9 != null ? Ads_f9.floatValue() : 0.5f)) - ((((float) ETXmI(yzolvGg("scale", map) + 27000, wZgCypW(map, "scale", f, i, false))) - 0.5f) * j8bBm6Bc3));
    }

    public static /* synthetic */ void UgSSdblux(keVpa kevpa, String str, String str2, float f, float f2, float f3, String str3, int i) {
        l844Z(kevpa, str, str2, f, f2, f3, str3, (i & Token.CATCH) != 0 ? 100.0f : 10000.0f, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d5, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v47, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map VqSO4Lt(Map map, float f, int i, boolean Ads_z, boolean z2) {
        float f2;
        float f3;
        ?? r7;
        ArrayList arrayList;
        boolean z3;
        float f4;
        float f5;
        float f6;
        boolean Ads_z4;
        int nextInt;
        int i2;
        Float UI_f7;
        map.getClass();
        boolean f6rOkeW2 = f6rOkeW(map);
        PoseTrack_j7lVMokh QVd7WzeM = f6rOkeW2 ? QVd7WzeM(map, f, i, false) : new PoseTrack_j7lVMokh(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 0.5f, 0.5f);
        if (HFMOOd6dn("slide", map)) {
            Float f8 = (Float) map.get("slideMotionBlur");
            f2 = f8 != null ? f8.floatValue() : 100.0f;
        } else {
            f2 = 0.0f;
        }
        float floatValue = (!HFMOOd6dn("scale", map) || (UI_f7 = (Float) map.get("scaleMotionBlur")) == null) ? 0.0f : UI_f7.floatValue();
        int i3 = (!f6rOkeW2 || !z2 || Ads_z || Math.max(f2, floatValue) <= TimelineKeyframeEngine.ezDzCv6) ? 1 : 32;
        float[] fArr = new float[Token.CATCH];
        float[] fArr2 = new float[Token.CATCH];
        Float Ads_f9 = (Float) map.get("slideRgbSplit");
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Ads_f9 != null ? Ads_f9.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f;
        PoseTrack_j7lVMokh QVd7WzeM2 = (!f6rOkeW2 || i3 <= 1) ? QVd7WzeM : QVd7WzeM(map, f, i, true);
        if (f6rOkeW2 && j8bBm6Bc > TimelineKeyframeEngine.ezDzCv6 && z2) {
            f3 = 0.0f;
            yLL1s yll1s = new yLL1s(0, 2, 1);
            r7 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
            Iterator it = yll1s.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                r7.add(LyrUgTu(map, f, i, vga4y9fVar.nextInt(), false));
            }
        } else {
            f3 = 0.0f;
            r7 = iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList2 = r7;
        if (!f6rOkeW2 || j8bBm6Bc <= f3 || i3 <= 1 || !z2) {
            arrayList = arrayList2;
        } else {
            yLL1s yll1s2 = new yLL1s(0, 2, 1);
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
            Iterator it2 = yll1s2.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                if (!vga4y9fVar2.QVd7WzeM) {
                    break;
                }
                arrayList3.add(LyrUgTu(map, f, i, vga4y9fVar2.nextInt(), true));
            }
            arrayList = arrayList3;
        }
        int i4 = 0;
        while (i4 < i3) {
            float f10 = i3 == 1 ? f3 : 1.0f - ((i4 + 0.5f) / i3);
            float f11 = (f10 * f2) / 100.0f;
            boolean z5 = f6rOkeW2;
            float rj2oTU = rj2oTU(QVd7WzeM.f6rOkeW, QVd7WzeM2.f6rOkeW, f11);
            float rj2oTU2 = rj2oTU(QVd7WzeM.whjgU, QVd7WzeM2.whjgU, f11);
            int i5 = i4 * 4;
            fArr[i5] = rj2oTU;
            int i6 = i5 + 1;
            fArr[i6] = rj2oTU2;
            int i7 = i5 + 2;
            int Ads_i8 = i4;
            fArr[i7] = 1.0f / rj2oTU(1.0f / QVd7WzeM.ezDzCv6, 1.0f / QVd7WzeM2.ezDzCv6, (f10 * floatValue) / 100.0f);
            int UI_i9 = i5 + 3;
            fArr[UI_i9] = 1.0f;
            if (!arrayList2.isEmpty()) {
                DataModel_yluye qLct9R1Ik = qLct9R1Ik(arrayList2, arrayList, rj2oTU, f11, j8bBm6Bc, rj2oTU2, 0);
                DataModel_yluye qLct9R1Ik2 = qLct9R1Ik(arrayList2, arrayList, rj2oTU, f11, j8bBm6Bc, rj2oTU2, 1);
                DataModel_yluye qLct9R1Ik3 = qLct9R1Ik(arrayList2, arrayList, rj2oTU, f11, j8bBm6Bc, rj2oTU2, 2);
                fArr2[i5] = ((Number) qLct9R1Ik.ADIKda).floatValue();
                fArr2[i6] = ((Number) qLct9R1Ik.AAWjF6fH).floatValue();
                fArr2[i7] = ((Number) qLct9R1Ik3.ADIKda).floatValue();
                fArr2[UI_i9] = ((Number) qLct9R1Ik3.AAWjF6fH).floatValue();
                fArr[i5] = ((Number) qLct9R1Ik2.ADIKda).floatValue();
                fArr[i6] = ((Number) qLct9R1Ik2.AAWjF6fH).floatValue();
            }
            i4 = Ads_i8 + 1;
            f6rOkeW2 = z5;
        }
        boolean z6 = f6rOkeW2;
        if (i3 > 1) {
            Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(1, i3);
            if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                Iterator it3 = rinpGNjq6.iterator();
                loop3: while (true) {
                    vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                    if (!vga4y9fVar3.QVd7WzeM) {
                        break;
                    }
                    int nextInt2 = vga4y9fVar3.nextInt();
                    Iterable yll1s3 = new yLL1s(0, 3, 1);
                    if (!(yll1s3 instanceof Collection) || !((Collection) yll1s3).isEmpty()) {
                        Iterator it4 = yll1s3.iterator();
                        do {
                            vga4y9f vga4y9fVar4 = (vga4y9f) it4;
                            if (vga4y9fVar4.QVd7WzeM) {
                                nextInt = vga4y9fVar4.nextInt();
                                i2 = (nextInt2 * 4) + nextInt;
                                if (fArr[i2] != fArr[nextInt]) {
                                    break loop3;
                                }
                            }
                        } while (fArr2[i2] == fArr2[nextInt]);
                    }
                }
            }
            i3 = 1;
        }
        Float f12 = (Float) map.get("amount");
        float floatValue2 = f12 != null ? f12.floatValue() : 1.0f;
        if (floatValue2 < f3) {
            floatValue2 = f3;
        }
        if (z6) {
            z3 = false;
            f4 = pCMOplmOO(map, "blur", f, i, false).f6rOkeW * floatValue2;
        } else {
            z3 = false;
            f4 = f3;
        }
        lWC9Aq pCMOplmOO = z6 ? pCMOplmOO(map, "color", f, i, z3) : new lWC9Aq();
        lWC9Aq pCMOplmOO2 = z6 ? pCMOplmOO(map, "light", f, i, z3) : new lWC9Aq();
        float f13 = pCMOplmOO2.f6rOkeW;
        Float f14 = (Float) map.get("lightBehaviour");
        int JYycKj = ModelVideoImportPipeline.JYycKj(f14 != null ? f14.floatValue() : f3);
        if (JYycKj == 1) {
            f13 = -f13;
        } else if (JYycKj == 2) {
            f13 = pCMOplmOO2.whjgU;
        }
        if (!z6 || floatValue2 <= f3) {
            f5 = floatValue2;
            f6 = f4;
            Ads_z4 = false;
        } else {
            Ads_z4 = false;
            for (String str : f6rOkeW) {
                Locale locale = Locale.ROOT;
                float f15 = floatValue2;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                float f16 = f4;
                Float f17 = (Float) map.get(lowerCase.concat("Amount"));
                if ((f17 != null ? f17.floatValue() : 50.0f) > f3) {
                    String lowerCase2 = str.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (pCMOplmOO(map, lowerCase2, f, i, false).ul9uLJUM) {
                        floatValue2 = f15;
                        f4 = f16;
                        Ads_z4 = true;
                    }
                }
                floatValue2 = f15;
                f4 = f16;
            }
            f5 = floatValue2;
            f6 = f4;
        }
        if (z6 && f5 > f3 && i3 > 1) {
            for (int i10 = 0; i10 < i3; i10++) {
                int i11 = i10 * 4;
                if (fArr[i11] != f3 || fArr[i11 + 1] != f3 || fArr[i11 + 2] != 1.0f) {
                    Ads_z4 = true;
                }
            }
        }
        if (!z6) {
            j8bBm6Bc = f3;
        }
        DataModel_yluye yluyeVar = new DataModel_yluye("uOpPath", new qHamZwj0(fArr));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("uOpColorPath", new qHamZwj0(fArr2));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("uOpState", new qHamZwj0(new float[]{i3, Ads_z4 ? 1.0f : f3, QVd7WzeM.ul9uLJUM, QVd7WzeM.l844Z}));
        Float f18 = (Float) map.get("blurAmount");
        float floatValue3 = (f18 != null ? f18.floatValue() : 50.0f) * f6;
        float f19 = pCMOplmOO.f6rOkeW * f5;
        Float f20 = (Float) map.get("colorAmount");
        float floatValue4 = (f19 * (f20 != null ? f20.floatValue() : 50.0f)) / 100.0f;
        float f21 = f13 * f5;
        Float f22 = (Float) map.get("lightAmount");
        return P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, new DataModel_yluye("uOpValues", new qHamZwj0(new float[]{floatValue3, floatValue4, f21 * (f22 != null ? f22.floatValue() : 50.0f) * 0.03f, j8bBm6Bc})), new DataModel_yluye("uOpRandom", new qHamZwj0(new float[]{pCMOplmOO.ezDzCv6, (float) ETXmI(yzolvGg("color", map) + 17000, wZgCypW(map, "color", f, i, false)), (float) ETXmI(yzolvGg("color", map) + 18000, wZgCypW(map, "color", f, i, false)), f3})));
    }

    public static final void ezDzCv6(keVpa kevpa, String str, String str2, float f, String str3) {
        kevpa.add(new uPO8W(str, str2, f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, str3, null, 0, false, null, false, "motionMode", MediaCodec_L8WylxF6.O6GpiiET(3), 7968));
    }

    public static boolean f6rOkeW(Map map) {
        map.getClass();
        Float f = (Float) map.get("motionMode");
        return ModelVideoImportPipeline.JYycKj(f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) == 3;
    }

    public static final void l844Z(keVpa kevpa, String str, String str2, float f, float f2, float f3, String str3, float f4, int i) {
        kevpa.add(new uPO8W(str, str2, f, f2, f3, f4, null, str3, null, i, false, null, false, "motionMode", MediaCodec_L8WylxF6.O6GpiiET(3), 7488));
    }

    public static lWC9Aq pCMOplmOO(Map map, String str, float f, int i, boolean Ads_z) {
        double d;
        double d2;
        int i2 = i;
        map.getClass();
        if (!HFMOOd6dn(str, map) || Math.abs(f) > Float.MAX_VALUE) {
            return new lWC9Aq();
        }
        Float f2 = (Float) map.get("speed");
        float floatValue = f2 != null ? f2.floatValue() : 5.0f;
        if (floatValue < TimelineKeyframeEngine.ezDzCv6) {
            floatValue = 0.0f;
        }
        Float f3 = (Float) map.get(str.concat("Twitches"));
        float floatValue2 = f3 != null ? f3.floatValue() : 1.0f;
        if (floatValue2 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue2 = 0.0f;
        }
        float f4 = floatValue * floatValue2;
        if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
            return new lWC9Aq();
        }
        double d3 = 1.0d / (i2 < 1 ? 1 : i2);
        double max = (d3 * 0.5d) + Math.max(f, 0.0d);
        double max2 = Math.max(1.0d, Math.floor((i2 < 1 ? 1 : i2) / f4));
        if (i2 < 1) {
            i2 = 1;
        }
        double d4 = max2 / i2;
        int yzolvGg = yzolvGg(str, map);
        SEbpc4 ADIKda = ADIKda(max, d4, yzolvGg);
        double j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(((Float) map.get("easeInFrames")) != null ? r8.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f) + 1.0f) * d3;
        double j8bBm6Bc2 = (EffectDef_p54LN8d.j8bBm6Bc(((Float) map.get("easeOutFrames")) != null ? r8.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f) + 1.0f) * d3;
        double d5 = 1.0d - ((max - ADIKda.f6rOkeW) / j8bBm6Bc2);
        double d6 = 1.0d - ((ADIKda.whjgU - max) / j8bBm6Bc);
        double max3 = Math.max(0.0d, Math.max(d5, d6));
        double d7 = max - d3;
        SEbpc4 ADIKda2 = ADIKda(d7, d4, yzolvGg);
        double d8 = 1.0d - ((d7 - ADIKda2.f6rOkeW) / j8bBm6Bc2);
        double Ads_d9 = 1.0d - ((ADIKda2.whjgU - d7) / j8bBm6Bc);
        double max4 = Math.max(0.0d, Math.max(d8, Ads_d9));
        if (str.equals("slide") || str.equals("scale")) {
            if (ADIKda2.equals(ADIKda)) {
                if ((d8 > Ads_d9 && d5 < d6) || (d8 < Ads_d9 && d5 > d6)) {
                    if (max4 > max3) {
                        max3 = 0.0d;
                    } else {
                        max4 = 0.0d;
                    }
                }
            } else if (max3 >= max4) {
                max3 = 1.0d;
            } else {
                max4 = 1.0d;
            }
        }
        double Graphics_d10 = Ads_z ? max4 : max3;
        double UI_d11 = (Ads_z ? d7 : max) / d4;
        long j = UI_d11 < 0.0d ? ((long) UI_d11) - 1 : (long) UI_d11;
        Float f5 = (Float) map.get("randomizeMin");
        float floatValue3 = f5 != null ? f5.floatValue() : TimelineKeyframeEngine.ezDzCv6;
        float f6 = TimelineKeyframeEngine.ezDzCv6;
        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(floatValue3, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        double ETXmI = ETXmI(K9OlLG(str) + yzolvGg, j);
        double d12 = (ETXmI * 2.0d) - 1.0d;
        double abs = str.equals("slide") ? (((Math.abs(d12) * (1.0f - j8bBm6Bc3)) + j8bBm6Bc3) * Math.signum(d12) * 0.5d) + 0.5d : j8bBm6Bc3 + ((1.0f - j8bBm6Bc3) * ETXmI);
        double d13 = Graphics_d10 * abs;
        if (str.equals("slide")) {
            Float UI_f7 = (Float) map.get("slideTendency");
            if (UI_f7 != null) {
                f6 = UI_f7.floatValue();
            }
            d2 = lwH0w.f6rOkeW(2.0d, abs, EffectDef_p54LN8d.j8bBm6Bc(f6, -1.0f, 1.0f) + 1.0f, Graphics_d10);
            d = Graphics_d10;
        } else {
            d = Graphics_d10;
            int i3 = -1;
            if (!str.equals("light") ? ETXmI(K9OlLG(str) + yzolvGg + 1, j) >= 0.5d : ((int) (100000.0d * abs)) % 2 == 0) {
                i3 = 1;
            }
            d2 = i3 * d13;
        }
        return new lWC9Aq((float) d13, (float) d2, (float) ETXmI(yzolvGg + (str.equals("slide") ? 19000 : str.equals("color") ? 16000 : 26000), j), (float) d, d > 0.0d);
    }

    public static final DataModel_yluye qLct9R1Ik(List list, List list2, float f, float f2, float f3, float f4, int i) {
        DataModel_yluye yluyeVar = (DataModel_yluye) list.get(i);
        DataModel_yluye yluyeVar2 = (DataModel_yluye) list2.get(i);
        return new DataModel_yluye(Float.valueOf(rj2oTU(f, rj2oTU(((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar2.ADIKda).floatValue(), f2), f3)), Float.valueOf(rj2oTU(f4, rj2oTU(((Number) yluyeVar.AAWjF6fH).floatValue(), ((Number) yluyeVar2.AAWjF6fH).floatValue(), f2), f3)));
    }

    public static final float rj2oTU(float f, float f2, float f3) {
        return v9PYFr2V.whjgU(f2, f, f3, f);
    }

    public static final void ul9uLJUM(keVpa kevpa, String str, String str2, List list, String str3, int i) {
        kevpa.add(uPO8W.f6rOkeW(Graphics_eUIIUBuip.qLct9R1Ik(i, str, str2, str3, list), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, "motionMode", MediaCodec_L8WylxF6.O6GpiiET(3), 8191));
    }

    public static long wZgCypW(Map map, String str, float f, int i, boolean Ads_z) {
        Float f2 = (Float) map.get("speed");
        float floatValue = f2 != null ? f2.floatValue() : 5.0f;
        Float f3 = (Float) map.get(str.concat("Twitches"));
        float floatValue2 = floatValue * (f3 != null ? f3.floatValue() : 1.0f);
        if (floatValue2 < 1.0E-6f) {
            floatValue2 = 1.0E-6f;
        }
        double d = i;
        double max = ((Math.max(f, TimelineKeyframeEngine.ezDzCv6) * d) + (Ads_z ? -0.5d : 0.5d)) / Math.max(1.0d, Math.floor(d / floatValue2));
        return max < 0.0d ? ((long) max) - 1 : (long) max;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x03d5, code lost:
    
        if (r9.equals("slideMotionBlur") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x037e, code lost:
    
        if (r9.equals("randomizeMin") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0388, code lost:
    
        r30 = 10000.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0385, code lost:
    
        if (r9.equals("amount") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x038f, code lost:
    
        if (r9.equals("slideAmount") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0396, code lost:
    
        if (r9.equals("slideRgbSplit") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x039d, code lost:
    
        if (r9.equals("slideMotionBlur") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0377, code lost:
    
        if (r9.equals("speed") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x03a4, code lost:
    
        r30 = 100.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x03b2, code lost:
    
        if (r9.equals("speed") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x03d7, code lost:
    
        r33 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x03ec, code lost:
    
        if (r9.equals("easeOutFrames") != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0412, code lost:
    
        r29 = 100.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x040d, code lost:
    
        if (r9.equals("easeInFrames") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x03b9, code lost:
    
        if (r9.equals("randomizeMin") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x03c0, code lost:
    
        if (r9.equals("amount") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x03c7, code lost:
    
        if (r9.equals("slideAmount") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03ce, code lost:
    
        if (r9.equals("slideRgbSplit") == false) goto L95;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ObpsH whjgU(ObpsH obpsH) {
        String str;
        String str2;
        String str3;
        String str4;
        uPO8W f6rOkeW2;
        float f;
        int i;
        float f2;
        float f3;
        Float valueOf = Float.valueOf(10.0f);
        Float valueOf2 = Float.valueOf(5.0f);
        Float valueOf3 = Float.valueOf(3.0f);
        Float valueOf4 = Float.valueOf(1.0f);
        Float valueOf5 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        List list = f6rOkeW;
        Iterator it = list.iterator();
        while (true) {
            str = "Enabled";
            if (!it.hasNext()) {
                break;
            }
            String str5 = (String) it.next();
            String lowerCase = str5.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            ezDzCv6(yzolvGg, lowerCase.concat("Enabled"), str5, str5.equals("Slide") ? 1.0f : 0.0f, "Enable");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!EffectDef_kpF3wsvz.efpUr((String) obj, "Slide")) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            str2 = "Twitches";
            if (i2 >= size) {
                break;
            }
            int i3 = i2 + 1;
            String str6 = (String) arrayList.get(i2);
            String lowerCase2 = str6.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            UgSSdblux(yzolvGg, lowerCase2.concat("Amount"), str6.concat(" Amount"), 50.0f, TimelineKeyframeEngine.ezDzCv6, 10000.0f, str6, 384);
            UgSSdblux(yzolvGg, lowerCase2.concat("Twitches"), str6.concat(" Jolts [sec]"), 1.0f, TimelineKeyframeEngine.ezDzCv6, 1000.0f, str6, 384);
            l844Z(yzolvGg, lowerCase2.concat("Seed"), H6OWkXZ5h.VqSO4Lt("Unique ", str6, " Seed"), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 999.0f, str6, 1.0f, 0);
            i2 = i3;
            arrayList = arrayList;
            size = size;
            valueOf = valueOf;
        }
        Float f4 = valueOf;
        String str7 = "Seed";
        String str8 = "blurTint";
        Iterator it2 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("blurTint", "Blur Tint"), new DataModel_yluye("colorize", "Colorize")).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DataModel_yluye yluyeVar = (DataModel_yluye) it2.next();
            String str9 = (String) yluyeVar.ADIKda;
            String str10 = (String) yluyeVar.AAWjF6fH;
            String str11 = EffectDef_kpF3wsvz.efpUr(str9, str8) ? "Blur" : "Color";
            Iterator it3 = it2;
            keVpa kevpa = yzolvGg;
            Float f5 = valueOf5;
            String str12 = str8;
            for (DataModel_yluye yluyeVar2 : oq9Xze3p.w1oFEcp8(new DataModel_yluye("R", valueOf4), new DataModel_yluye("G", Float.valueOf(EffectDef_kpF3wsvz.efpUr(str9, str8) ? 1.0f : 0.63529414f)), new DataModel_yluye("B", Float.valueOf(EffectDef_kpF3wsvz.efpUr(str9, str8) ? 1.0f : TimelineKeyframeEngine.ezDzCv6)))) {
                String str13 = (String) yluyeVar2.ADIKda;
                float floatValue = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                String AAWjF6fH = v9PYFr2V.AAWjF6fH(str9, str13);
                String ETXmI = v9PYFr2V.ETXmI(str10, " ", str13);
                keVpa kevpa2 = kevpa;
                l844Z(kevpa2, AAWjF6fH, ETXmI, floatValue, TimelineKeyframeEngine.ezDzCv6, 1.0f, str11, 255.0f, 0);
                str10 = str10;
                kevpa = kevpa2;
                str9 = str9;
                str12 = str12;
            }
            yzolvGg = kevpa;
            str8 = str12;
            it2 = it3;
            valueOf5 = f5;
        }
        Float f6 = valueOf5;
        UgSSdblux(yzolvGg, "blurHoldout", "Blur Holdout", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10000.0f, "Blur", 384);
        UgSSdblux(yzolvGg, "blurHoldoutSharpness", "Blur Holdout Sharpness", 1.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f, "Blur", 384);
        UgSSdblux(yzolvGg, "blurBoost", "Blur Boost", 1.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f, "Blur", 256);
        UgSSdblux(yzolvGg, "blurOpacity", "Blur Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, "Blur", 256);
        ul9uLJUM(yzolvGg, "blurTransferMode", "Blur Transfer Mode", oq9Xze3p.w1oFEcp8("None", "Normal", "Screen", "Multiply", "Add", "Overlay"), "Blur", 1);
        UgSSdblux(yzolvGg, "blurAspect", "Blur Aspect", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, "Blur", 384);
        ezDzCv6(yzolvGg, "useLensBlur", "Use Lens Blur", TimelineKeyframeEngine.ezDzCv6, "Blur");
        UgSSdblux(yzolvGg, "colorRandomize", "Color Randomize", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, "Color", 256);
        ul9uLJUM(yzolvGg, "lightBehaviour", "Light Behaviour", oq9Xze3p.w1oFEcp8("Brighter", "Darker", "Both"), "Light", 0);
        l844Z(yzolvGg, "scaleOriginX", "Scale Origin X (%)", 0.5f, -10.0f, 10.0f, "Scale", 1000.0f, 1);
        l844Z(yzolvGg, "scaleOriginY", "Scale Origin Y (%)", 0.5f, -10.0f, 10.0f, "Scale", 1000.0f, 1);
        UgSSdblux(yzolvGg, "scaleOriginRandomize", "Scale Origin Randomize", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, "Scale", 256);
        l844Z(yzolvGg, "scaleMotionBlur", "Scale Motion Blur", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 100.0f, "Scale", 1.0f, 0);
        ul9uLJUM(yzolvGg, "timeDirection", "Time Direction", oq9Xze3p.w1oFEcp8("Both", "Forward Only", "Backward Only"), "Time", 0);
        keVpa AAWjF6fH2 = Timeline_xc1.AAWjF6fH(yzolvGg);
        List list2 = obpsH.ul9uLJUM;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it4 = list2.iterator();
        while (true) {
            Iterator it5 = it4;
            if (!it4.hasNext()) {
                String str14 = str7;
                String str15 = str;
                String str16 = str2;
                ArrayList UwABhz = BVWVeKmIb.UwABhz(AAWjF6fH2, arrayList2);
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(UwABhz, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                int size2 = UwABhz.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = UwABhz.get(i4);
                    i4++;
                    uPO8W upo8w = (uPO8W) obj2;
                    linkedHashMap.put(upo8w.f6rOkeW, Float.valueOf(upo8w.ezDzCv6));
                }
                LinkedHashMap QsFrG = P70L5.QsFrG(linkedHashMap, P70L5.VIhQS3(new DataModel_yluye("motionMode", valueOf3), new DataModel_yluye("speed", valueOf2)));
                Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye("motionMode", valueOf3), new DataModel_yluye("speed", valueOf2), new DataModel_yluye("slideEnabled", valueOf4));
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
                int size3 = UwABhz.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = UwABhz.get(i5);
                    i5++;
                    arrayList3.add(((uPO8W) obj3).f6rOkeW);
                    UwABhz = UwABhz;
                }
                ArrayList arrayList4 = UwABhz;
                ArrayList arrayList5 = new ArrayList();
                int size4 = arrayList3.size();
                int i6 = 0;
                while (i6 < size4) {
                    Map map = VIhQS3;
                    Object obj4 = arrayList3.get(i6);
                    int i7 = i6 + 1;
                    ArrayList arrayList6 = arrayList3;
                    String str17 = (String) obj4;
                    int Ads_i8 = size4;
                    String str18 = str15;
                    if (T2AXuk0.BeCsUfuE(str17, str18, false)) {
                        str3 = str18;
                    } else {
                        str3 = str18;
                        String str19 = str16;
                        if (T2AXuk0.BeCsUfuE(str17, str19, false)) {
                            str16 = str19;
                        } else {
                            str16 = str19;
                            str4 = str14;
                            if (!T2AXuk0.BeCsUfuE(str17, str4, false) && !MediaCodec_L8WylxF6.v1apS("amount", "speed", "easeInFrames", "easeOutFrames", "randomizeMin", "slideAmount", "slideDirection", "slideSpread", "slideTendency", "slideMotionBlur", "scaleAmount", "scaleOriginX", "scaleOriginY", "scaleOriginRandomize", "scaleMotionBlur", "blurAmount", "colorAmount", "lightAmount", "lightBehaviour", "timeAmount", "timeDirection").contains(str17)) {
                                str14 = str4;
                                VIhQS3 = map;
                                i6 = i7;
                                arrayList3 = arrayList6;
                                size4 = Ads_i8;
                                str15 = str3;
                            }
                            arrayList5.add(obj4);
                            str14 = str4;
                            VIhQS3 = map;
                            i6 = i7;
                            arrayList3 = arrayList6;
                            size4 = Ads_i8;
                            str15 = str3;
                        }
                    }
                    str4 = str14;
                    arrayList5.add(obj4);
                    str14 = str4;
                    VIhQS3 = map;
                    i6 = i7;
                    arrayList3 = arrayList6;
                    size4 = Ads_i8;
                    str15 = str3;
                }
                return ObpsH.f6rOkeW(obpsH, arrayList4, oq9Xze3p.w1oFEcp8(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, "motionMode", 2.5f, false, null, false, 486), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 0, "motionMode", 2.5f, false, null, false, 482)), VIhQS3, null, null, oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Blur Tint", "blurTintR", "blurTintG", "blurTintB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Colorize", "colorizeR", "colorizeG", "colorizeB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008)), null, BVWVeKmIb.UwABhz(obpsH.rj2oTU, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("operators_shake", "Shake", P70L5.QsFrG(QsFrG, P70L5.VIhQS3(new DataModel_yluye("motionMode", valueOf3), new DataModel_yluye("speed", valueOf2), new DataModel_yluye("slideEnabled", valueOf4), new DataModel_yluye("scaleEnabled", f6), new DataModel_yluye("lightEnabled", f6), new DataModel_yluye("colorEnabled", f6), new DataModel_yluye("blurEnabled", f6), new DataModel_yluye("timeEnabled", f6), new DataModel_yluye("amount", Float.valueOf(0.15f)), new DataModel_yluye("slideAmount", f4), new DataModel_yluye("slideMotionBlur", Float.valueOf(65.0f))))), new uhcXuDzt0("operators_rgb", "RGB Shake", P70L5.QsFrG(QsFrG, P70L5.VIhQS3(new DataModel_yluye("motionMode", valueOf3), new DataModel_yluye("speed", Float.valueOf(12.0f)), new DataModel_yluye("slideEnabled", valueOf4), new DataModel_yluye("amount", Float.valueOf(0.2f)), new DataModel_yluye("slideAmount", f4), new DataModel_yluye("slideRgbSplit", Float.valueOf(50.0f))))))), null, BVWVeKmIb.veVFw0SX(arrayList5), new Lzb0T(18), 33290183);
            }
            String str20 = str7;
            uPO8W upo8w2 = (uPO8W) it5.next();
            String str21 = str2;
            String str22 = upo8w2.f6rOkeW;
            String str23 = str;
            List list3 = upo8w2.ADIKda;
            if (EffectDef_kpF3wsvz.efpUr(str22, "motionMode")) {
                f6rOkeW2 = uPO8W.f6rOkeW(upo8w2, 3.0f, TimelineKeyframeEngine.ezDzCv6, null, BVWVeKmIb.Iae6nVod2(list3, "Operators"), 0, false, null, null, 32495);
            } else if (EffectDef_kpF3wsvz.efpUr(str22, "border")) {
                f6rOkeW2 = uPO8W.f6rOkeW(upo8w2, 3.0f, TimelineKeyframeEngine.ezDzCv6, null, BVWVeKmIb.Iae6nVod2(list3, "Expand"), 0, false, null, MediaCodec_L8WylxF6.v1apS(2, 3), 16111);
            } else if (EffectDef_kpF3wsvz.efpUr(upo8w2.wZgCypW, MediaCodec_L8WylxF6.O6GpiiET(2))) {
                Set v1apS = MediaCodec_L8WylxF6.v1apS(2, 3);
                switch (str22.hashCode()) {
                    case -2041574962:
                        break;
                    case -1676784866:
                        break;
                    case -1447841431:
                        break;
                    case -1413853096:
                        break;
                    case 80358113:
                        break;
                    case 109641799:
                        break;
                    default:
                        f = upo8w2.UgSSdblux;
                        break;
                }
                switch (str22.hashCode()) {
                    case -2041574962:
                        break;
                    case -1676784866:
                        break;
                    case -1447841431:
                        break;
                    case -1413853096:
                        break;
                    case 80358113:
                        break;
                    case 109641799:
                        break;
                    default:
                        i = upo8w2.AAWjF6fH;
                        break;
                }
                switch (str22.hashCode()) {
                    case -2017048519:
                        break;
                    case -1447841431:
                        if (str22.equals("slideAmount")) {
                            f3 = 10000.0f;
                            break;
                        }
                        f2 = upo8w2.l844Z;
                        f3 = f2;
                        break;
                    case -940485486:
                        if (str22.equals("slideTwitches")) {
                            f2 = 1000.0f;
                            f3 = f2;
                            break;
                        }
                        f2 = upo8w2.l844Z;
                        f3 = f2;
                    case -117885626:
                        break;
                    default:
                        f2 = upo8w2.l844Z;
                        f3 = f2;
                        break;
                }
                f6rOkeW2 = uPO8W.f6rOkeW(upo8w2, f3, f, null, null, i, false, null, v1apS, 15823);
            } else {
                f6rOkeW2 = EffectDef_kpF3wsvz.efpUr(str22, "seed") ? uPO8W.f6rOkeW(upo8w2, 999.0f, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 32751) : upo8w2;
            }
            arrayList2.add(f6rOkeW2);
            it4 = it5;
            str2 = str21;
            str7 = str20;
            str = str23;
        }
    }

    public static int yzolvGg(String str, Map map) {
        Float f = (Float) map.get("seed");
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        int JYycKj = ModelVideoImportPipeline.JYycKj(f != null ? f.floatValue() : 0.0f);
        Float f3 = (Float) map.get(str.concat("Seed"));
        if (f3 != null) {
            f2 = f3.floatValue();
        }
        return ModelVideoImportPipeline.JYycKj(f2) + JYycKj;
    }
}
