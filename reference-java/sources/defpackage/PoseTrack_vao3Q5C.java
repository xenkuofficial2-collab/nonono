package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_vao3Q5C implements BrWb7v {
    public final float UgSSdblux;
    public final Yri8mjhjx ezDzCv6;
    public final dLG4I f6rOkeW;
    public final zFzmRRpJ l844Z;
    public final yNGkBR ul9uLJUM;
    public final boolean whjgU;

    public PoseTrack_vao3Q5C(dLG4I dlg4i, boolean Ads_z, Yri8mjhjx yri8mjhjx, yNGkBR yngkbr, zFzmRRpJ zfzmrrpj, float f) {
        this.f6rOkeW = dlg4i;
        this.whjgU = Ads_z;
        this.ezDzCv6 = yri8mjhjx;
        this.ul9uLJUM = yngkbr;
        this.l844Z = zfzmrrpj;
        this.UgSSdblux = f;
    }

    public static final int AAWjF6fH(int i, PoseTrack_vao3Q5C vao3q5c, int i2, int i3, uOT3x3828 uot3x3828, uOT3x3828 uot3x38282) {
        if (vao3q5c.whjgU) {
            i3 = Math.round(((i2 - uot3x38282.AAWjF6fH) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (uot3x3828 != null ? uot3x3828.AAWjF6fH : 0) / 2);
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        return UgSSdblux(g31en, list, i, new kqX6QuKU(21));
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        return UgSSdblux(g31en, list, i, new kqX6QuKU(23));
    }

    public final int UgSSdblux(g31EN g31en, List list, int i, HZG6iE9 hZG6iE9) {
        Object obj;
        int i2;
        int i3;
        Object obj2;
        int i4;
        Object obj3;
        Object obj4;
        int i5;
        Object obj5;
        int i6;
        Object obj6;
        Object obj7;
        PoseTrack_vao3Q5C vao3q5c = this;
        float f6rOkeW = vao3q5c.ul9uLJUM.f6rOkeW();
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i7);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj), "Leading")) {
                break;
            }
            i7++;
        }
        udNi3OR udni3or = (udNi3OR) obj;
        if (udni3or != null) {
            i2 = EffectDef_ZbzY8.Nz1TwXGk(i, udni3or.qLct9R1Ik(Integer.MAX_VALUE));
            i3 = ((Number) hZG6iE9.invoke(udni3or, Integer.valueOf(i))).intValue();
        } else {
            i2 = i;
            i3 = 0;
        }
        int size2 = list.size();
        int Ads_i8 = 0;
        while (true) {
            if (Ads_i8 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(Ads_i8);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj2), "Trailing")) {
                break;
            }
            Ads_i8++;
        }
        udNi3OR udni3or2 = (udNi3OR) obj2;
        if (udni3or2 != null) {
            i2 = EffectDef_ZbzY8.Nz1TwXGk(i2, udni3or2.qLct9R1Ik(Integer.MAX_VALUE));
            i4 = ((Number) hZG6iE9.invoke(udni3or2, Integer.valueOf(i))).intValue();
        } else {
            i4 = 0;
        }
        int size3 = list.size();
        int UI_i9 = 0;
        while (true) {
            if (UI_i9 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(UI_i9);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj3), "Label")) {
                break;
            }
            UI_i9++;
        }
        Object obj8 = (udNi3OR) obj3;
        int intValue = obj8 != null ? ((Number) hZG6iE9.invoke(obj8, Integer.valueOf(AudioDecodeAAC_Merged.IexGxNR(f6rOkeW, i2, i)))).intValue() : 0;
        int size4 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i10);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj4), "Prefix")) {
                break;
            }
            i10++;
        }
        udNi3OR udni3or3 = (udNi3OR) obj4;
        if (udni3or3 != null) {
            i5 = ((Number) hZG6iE9.invoke(udni3or3, Integer.valueOf(i2))).intValue();
            i2 = EffectDef_ZbzY8.Nz1TwXGk(i2, udni3or3.qLct9R1Ik(Integer.MAX_VALUE));
        } else {
            i5 = 0;
        }
        int size5 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i11);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj5), "Suffix")) {
                break;
            }
            i11++;
        }
        udNi3OR udni3or4 = (udNi3OR) obj5;
        if (udni3or4 != null) {
            i6 = ((Number) hZG6iE9.invoke(udni3or4, Integer.valueOf(i2))).intValue();
            i2 = EffectDef_ZbzY8.Nz1TwXGk(i2, udni3or4.qLct9R1Ik(Integer.MAX_VALUE));
        } else {
            i6 = 0;
        }
        int size6 = list.size();
        int i12 = 0;
        while (i12 < size6) {
            Object obj9 = list.get(i12);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj9), "TextField")) {
                int intValue2 = ((Number) hZG6iE9.invoke(obj9, Integer.valueOf(i2))).intValue();
                int size7 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i13);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj6), "Hint")) {
                        break;
                    }
                    i13++;
                }
                Object obj10 = (udNi3OR) obj6;
                int intValue3 = obj10 != null ? ((Number) hZG6iE9.invoke(obj10, Integer.valueOf(i2))).intValue() : 0;
                int size8 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i14);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj7), "Supporting")) {
                        break;
                    }
                    i14++;
                }
                Object obj11 = (udNi3OR) obj7;
                return vao3q5c.whjgU(g31en, i3, i4, i5, i6, intValue2, intValue, intValue3, obj11 != null ? ((Number) hZG6iE9.invoke(obj11, Integer.valueOf(i))).intValue() : 0, WbezOwy.whjgU(0, 0, 0, 15), f6rOkeW);
            }
            i12++;
            i6 = i6;
            vao3q5c = this;
            i5 = i5;
        }
        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
        Analytics_xd5R7wH.AAWjF6fH();
        return 0;
    }

    public final int ezDzCv6(g31EN g31en, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int Ads_i8 = i3 + i4;
        int max = Math.max(i5 + Ads_i8, Math.max(i7 + Ads_i8, AudioDecodeAAC_Merged.IexGxNR(f, i6, 0))) + i + i2;
        zFzmRRpJ zfzmrrpj = this.l844Z;
        bf7HG bf7hg = bf7HG.ADIKda;
        return WbezOwy.HFMOOd6dn(Math.max(max, ModelVideoImportPipeline.JYycKj((i6 + g31en.JYycKj(zfzmrrpj.ezDzCv6(bf7hg) + zfzmrrpj.whjgU(bf7hg))) * f)), j);
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        return pCMOplmOO(g31en, list, i, new kqX6QuKU(22));
    }

    @Override // defpackage.BrWb7v
    public final int l844Z(g31EN g31en, List list, int i) {
        return pCMOplmOO(g31en, list, i, new kqX6QuKU(24));
    }

    public final int pCMOplmOO(g31EN g31en, List list, int i, HZG6iE9 hZG6iE9) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj7), "TextField")) {
                int intValue = ((Number) hZG6iE9.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                udNi3OR udni3or = (udNi3OR) obj2;
                int intValue2 = udni3or != null ? ((Number) hZG6iE9.invoke(udni3or, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                udNi3OR udni3or2 = (udNi3OR) obj3;
                int intValue3 = udni3or2 != null ? ((Number) hZG6iE9.invoke(udni3or2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                udNi3OR udni3or3 = (udNi3OR) obj4;
                int intValue4 = udni3or3 != null ? ((Number) hZG6iE9.invoke(udni3or3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                udNi3OR udni3or4 = (udNi3OR) obj5;
                int intValue5 = udni3or4 != null ? ((Number) hZG6iE9.invoke(udni3or4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                udNi3OR udni3or5 = (udNi3OR) obj6;
                int intValue6 = udni3or5 != null ? ((Number) hZG6iE9.invoke(udni3or5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int Ads_i8 = 0;
                while (true) {
                    if (Ads_i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(Ads_i8);
                    if (EffectDef_kpF3wsvz.efpUr(EffectDef_ZbzY8.rGxYDgGQl((udNi3OR) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    Ads_i8++;
                }
                udNi3OR udni3or6 = (udNi3OR) obj;
                return ezDzCv6(g31en, intValue4, intValue3, intValue5, intValue6, intValue, intValue2, udni3or6 != null ? ((Number) hZG6iE9.invoke(udni3or6, Integer.valueOf(i))).intValue() : 0, WbezOwy.whjgU(0, 0, 0, 15), this.ul9uLJUM.f6rOkeW());
            }
        }
        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
        Analytics_xd5R7wH.AAWjF6fH();
        return 0;
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(final FcxfHPJn fcxfHPJn, List list, long j) {
        Object obj;
        Object obj2;
        uOT3x3828 uot3x3828;
        int i;
        uOT3x3828 uot3x38282;
        Object obj3;
        uOT3x3828 uot3x38283;
        int i2;
        uOT3x3828 uot3x38284;
        Object obj4;
        uOT3x3828 uot3x38285;
        int i3;
        uOT3x3828 uot3x38286;
        Object obj5;
        long j2;
        Object obj6;
        Object obj7;
        uOT3x3828 uot3x38287;
        int i4;
        DataModel_EyVXRY eyVXRY;
        int i5;
        DataModel_EyVXRY eyVXRY2;
        uOT3x3828 uot3x38288;
        int i6;
        long j3;
        int i7;
        uOT3x3828 uot3x38289;
        uOT3x3828 uot3x382810;
        int Ads_i8;
        uOT3x3828 uot3x382811;
        udNi3OR udni3or;
        PoseTrack_vao3Q5C vao3q5c;
        FcxfHPJn fcxfHPJn2;
        uOT3x3828 uot3x382812;
        int UI_i9;
        uOT3x3828 uot3x382813;
        uOT3x3828 uot3x382814;
        int i10;
        int i11;
        int i12;
        DataModel_EyVXRY eyVXRY3;
        int i13;
        PoseTrack_vao3Q5C vao3q5c2;
        uOT3x3828 uot3x382815;
        uOT3x3828 uot3x382816;
        int i14;
        uOT3x3828 uot3x382817;
        int i15;
        FcxfHPJn fcxfHPJn3;
        float f;
        List list2 = list;
        float f6rOkeW = this.ul9uLJUM.f6rOkeW();
        zFzmRRpJ zfzmrrpj = this.l844Z;
        int tbvUv = fcxfHPJn.tbvUv(zfzmrrpj.f6rOkeW());
        long f6rOkeW2 = uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i16);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj), "Leading")) {
                break;
            }
            i16++;
        }
        udNi3OR udni3or2 = (udNi3OR) obj;
        uOT3x3828 efpUr = udni3or2 != null ? udni3or2.efpUr(f6rOkeW2) : null;
        int i17 = efpUr != null ? efpUr.ADIKda : 0;
        int max = Math.max(0, efpUr != null ? efpUr.AAWjF6fH : 0);
        int size2 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i18);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj2), "Trailing")) {
                break;
            }
            i18++;
        }
        udNi3OR udni3or3 = (udNi3OR) obj2;
        if (udni3or3 != null) {
            uot3x3828 = efpUr;
            i = i17;
            uot3x38282 = udni3or3.efpUr(WbezOwy.AAWjF6fH(-i17, 0, 2, f6rOkeW2));
        } else {
            uot3x3828 = efpUr;
            i = i17;
            uot3x38282 = null;
        }
        int i19 = i + (uot3x38282 != null ? uot3x38282.ADIKda : 0);
        int max2 = Math.max(max, uot3x38282 != null ? uot3x38282.AAWjF6fH : 0);
        int size3 = list2.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i20);
            int DataModel_i21 = size3;
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj3), "Prefix")) {
                break;
            }
            i20++;
            size3 = DataModel_i21;
        }
        udNi3OR udni3or4 = (udNi3OR) obj3;
        if (udni3or4 != null) {
            uot3x38283 = uot3x38282;
            i2 = i19;
            uot3x38284 = udni3or4.efpUr(WbezOwy.AAWjF6fH(-i19, 0, 2, f6rOkeW2));
        } else {
            uot3x38283 = uot3x38282;
            i2 = i19;
            uot3x38284 = null;
        }
        int i22 = i2 + (uot3x38284 != null ? uot3x38284.ADIKda : 0);
        int max3 = Math.max(max2, uot3x38284 != null ? uot3x38284.AAWjF6fH : 0);
        int size4 = list2.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i23);
            int i24 = size4;
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj4), "Suffix")) {
                break;
            }
            i23++;
            size4 = i24;
        }
        udNi3OR udni3or5 = (udNi3OR) obj4;
        if (udni3or5 != null) {
            uot3x38285 = uot3x38284;
            i3 = i22;
            uot3x38286 = udni3or5.efpUr(WbezOwy.AAWjF6fH(-i22, 0, 2, f6rOkeW2));
        } else {
            uot3x38285 = uot3x38284;
            i3 = i22;
            uot3x38286 = null;
        }
        int i25 = i3 + (uot3x38286 != null ? uot3x38286.ADIKda : 0);
        int max4 = Math.max(max3, uot3x38286 != null ? uot3x38286.AAWjF6fH : 0);
        int size5 = list2.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i26);
            int i27 = size5;
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj5), "Label")) {
                break;
            }
            i26++;
            size5 = i27;
        }
        udNi3OR udni3or6 = (udNi3OR) obj5;
        DataModel_EyVXRY eyVXRY4 = new DataModel_EyVXRY();
        int tbvUv2 = fcxfHPJn.tbvUv(zfzmrrpj.ezDzCv6(fcxfHPJn.getLayoutDirection())) + fcxfHPJn.tbvUv(zfzmrrpj.whjgU(fcxfHPJn.getLayoutDirection()));
        int i28 = -AudioDecodeAAC_Merged.IexGxNR(f6rOkeW, i25 + tbvUv2, tbvUv2);
        int i29 = -tbvUv;
        uOT3x3828 efpUr2 = udni3or6 != null ? udni3or6.efpUr(WbezOwy.ADIKda(f6rOkeW2, i28, i29)) : null;
        eyVXRY4.ADIKda = efpUr2;
        if (efpUr2 != null) {
            float f2 = efpUr2.ADIKda;
            j2 = (Float.floatToRawIntBits(efpUr2.AAWjF6fH) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        } else {
            j2 = 0;
        }
        this.f6rOkeW.invoke(new gGXc3OEx(j2));
        int size6 = list2.size();
        int i30 = 0;
        while (true) {
            if (i30 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i30);
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj6), "Supporting")) {
                break;
            }
            i30++;
        }
        udNi3OR udni3or7 = (udNi3OR) obj6;
        int ABtCvv = udni3or7 != null ? udni3or7.ABtCvv(uj7tU9.AAWjF6fH(j)) : 0;
        uOT3x3828 uot3x382818 = (uOT3x3828) eyVXRY4.ADIKda;
        int max5 = Math.max((uot3x382818 != null ? uot3x382818.AAWjF6fH : 0) / 2, fcxfHPJn.tbvUv(zfzmrrpj.ul9uLJUM()));
        long j4 = j;
        long ADIKda = WbezOwy.ADIKda(j4, -i25, (i29 - max5) - ABtCvv);
        udNi3OR udni3or8 = udni3or7;
        long f6rOkeW3 = uj7tU9.f6rOkeW(ADIKda, 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i31 = 0;
        while (i31 < size7) {
            udNi3OR udni3or9 = udni3or8;
            udNi3OR udni3or10 = (udNi3OR) list2.get(i31);
            int i32 = max5;
            int i33 = size7;
            if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or10), "TextField")) {
                uOT3x3828 efpUr3 = udni3or10.efpUr(f6rOkeW3);
                long f6rOkeW4 = uj7tU9.f6rOkeW(f6rOkeW3, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj8 = list2.get(i34);
                    int i35 = size8;
                    if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj8), "Hint")) {
                        obj7 = obj8;
                        break;
                    }
                    i34++;
                    size8 = i35;
                }
                udNi3OR udni3or11 = (udNi3OR) obj7;
                uOT3x3828 efpUr4 = udni3or11 != null ? udni3or11.efpUr(f6rOkeW4) : null;
                int max6 = Math.max(max4, Math.max(efpUr3.AAWjF6fH, efpUr4 != null ? efpUr4.AAWjF6fH : 0) + i32 + tbvUv);
                int i36 = uot3x3828 != null ? uot3x3828.ADIKda : 0;
                uOT3x3828 uot3x382819 = uot3x38283;
                int i37 = uot3x38283 != null ? uot3x382819.ADIKda : 0;
                uOT3x3828 uot3x382820 = uot3x38285;
                int i38 = uot3x38285 != null ? uot3x382820.ADIKda : 0;
                if (uot3x38286 != null) {
                    i4 = uot3x38286.ADIKda;
                    uot3x38287 = uot3x382819;
                } else {
                    uot3x38287 = uot3x382819;
                    i4 = 0;
                }
                int i39 = efpUr3.ADIKda;
                uOT3x3828 uot3x382821 = uot3x38287;
                uOT3x3828 uot3x382822 = (uOT3x3828) eyVXRY4.ADIKda;
                if (uot3x382822 != null) {
                    i5 = uot3x382822.ADIKda;
                    eyVXRY = eyVXRY4;
                } else {
                    eyVXRY = eyVXRY4;
                    i5 = 0;
                }
                if (efpUr4 != null) {
                    uot3x38288 = efpUr3;
                    i6 = i36;
                    eyVXRY2 = eyVXRY;
                    j3 = j4;
                    i7 = efpUr4.ADIKda;
                    uot3x38289 = efpUr4;
                    uot3x382810 = uot3x38286;
                    Ads_i8 = i38;
                    uot3x382811 = uot3x382820;
                    udni3or = udni3or9;
                    vao3q5c = this;
                    uot3x382812 = uot3x3828;
                    UI_i9 = max6;
                    uot3x382813 = uot3x382821;
                    fcxfHPJn2 = fcxfHPJn;
                } else {
                    eyVXRY2 = eyVXRY;
                    uot3x38288 = efpUr3;
                    i6 = i36;
                    j3 = j4;
                    i7 = 0;
                    uot3x38289 = efpUr4;
                    uot3x382810 = uot3x38286;
                    Ads_i8 = i38;
                    uot3x382811 = uot3x382820;
                    udni3or = udni3or9;
                    vao3q5c = this;
                    fcxfHPJn2 = fcxfHPJn;
                    uot3x382812 = uot3x3828;
                    UI_i9 = max6;
                    uot3x382813 = uot3x382821;
                }
                final int ezDzCv6 = vao3q5c.ezDzCv6(fcxfHPJn2, i6, i37, Ads_i8, i4, i39, i5, i7, j3, f6rOkeW);
                uOT3x3828 efpUr5 = udni3or != null ? udni3or.efpUr(uj7tU9.f6rOkeW(WbezOwy.AAWjF6fH(0, -UI_i9, 1, f6rOkeW2), 0, ezDzCv6, 0, 0, 9)) : null;
                int i40 = efpUr5 != null ? efpUr5.AAWjF6fH : 0;
                uOT3x3828 uot3x382823 = uot3x382812;
                int i41 = uot3x382812 != null ? uot3x382823.AAWjF6fH : 0;
                final uOT3x3828 uot3x382824 = uot3x382813;
                int i42 = uot3x382813 != null ? uot3x382824.AAWjF6fH : 0;
                uOT3x3828 uot3x382825 = uot3x382811;
                int i43 = uot3x382825 != null ? uot3x382825.AAWjF6fH : 0;
                uOT3x3828 uot3x382826 = uot3x382810;
                int i44 = uot3x382826 != null ? uot3x382826.AAWjF6fH : 0;
                uOT3x3828 uot3x382827 = uot3x38288;
                int i45 = uot3x382827.AAWjF6fH;
                DataModel_EyVXRY eyVXRY5 = eyVXRY2;
                uOT3x3828 uot3x382828 = (uOT3x3828) eyVXRY5.ADIKda;
                int i46 = uot3x382828 != null ? uot3x382828.AAWjF6fH : 0;
                int i47 = i40;
                final uOT3x3828 uot3x382829 = uot3x38289;
                if (uot3x382829 != null) {
                    uot3x382814 = uot3x382826;
                    i10 = i44;
                    i11 = i45;
                    i12 = uot3x382829.AAWjF6fH;
                } else {
                    uot3x382814 = uot3x382826;
                    i10 = i44;
                    i11 = i45;
                    i12 = 0;
                }
                if (efpUr5 != null) {
                    eyVXRY3 = eyVXRY5;
                    i13 = efpUr5.AAWjF6fH;
                    uot3x382815 = uot3x382825;
                    uot3x382816 = uot3x382827;
                    i14 = i46;
                    uot3x382817 = uot3x382823;
                    i15 = 0;
                    fcxfHPJn3 = fcxfHPJn;
                    f = f6rOkeW;
                    vao3q5c2 = this;
                } else {
                    eyVXRY3 = eyVXRY5;
                    i13 = 0;
                    vao3q5c2 = this;
                    uot3x382815 = uot3x382825;
                    uot3x382816 = uot3x382827;
                    i14 = i46;
                    uot3x382817 = uot3x382823;
                    i15 = 0;
                    fcxfHPJn3 = fcxfHPJn;
                    f = f6rOkeW;
                }
                final int whjgU = vao3q5c2.whjgU(fcxfHPJn3, i41, i42, i43, i10, i11, i14, i12, i13, j, f);
                final float f3 = f;
                int i48 = whjgU - i47;
                int size9 = list.size();
                int i49 = i15;
                while (i49 < size9) {
                    udNi3OR udni3or12 = (udNi3OR) list.get(i49);
                    if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or12), "Container")) {
                        final uOT3x3828 efpUr6 = udni3or12.efpUr(WbezOwy.f6rOkeW(ezDzCv6 != Integer.MAX_VALUE ? ezDzCv6 : i15, ezDzCv6, i48 != Integer.MAX_VALUE ? i48 : i15, i48));
                        final uOT3x3828 uot3x382830 = uot3x382817;
                        final uOT3x3828 uot3x382831 = uot3x382815;
                        final uOT3x3828 uot3x382832 = uot3x382814;
                        final DataModel_EyVXRY eyVXRY6 = eyVXRY3;
                        final uOT3x3828 uot3x382833 = uot3x382816;
                        final uOT3x3828 uot3x382834 = efpUr5;
                        return fcxfHPJn.Kw4VCW3(ezDzCv6, whjgU, LQieKsISC.ADIKda, new dLG4I() { // from class: nuunmli14
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj9) {
                                int i50;
                                PoseTrack_vao3Q5C vao3q5c3;
                                int DataModel_i51;
                                int UI_i52;
                                PoseTrack_vao3Q5C vao3q5c4;
                                int i53;
                                float f4;
                                float f5;
                                float f6;
                                z8QOJ z8qoj = (z8QOJ) obj9;
                                uOT3x3828 uot3x382835 = (uOT3x3828) eyVXRY6.ADIKda;
                                FcxfHPJn fcxfHPJn4 = fcxfHPJn;
                                float f6rOkeW5 = fcxfHPJn4.f6rOkeW();
                                bf7HG layoutDirection = fcxfHPJn4.getLayoutDirection();
                                PoseTrack_vao3Q5C vao3q5c5 = PoseTrack_vao3Q5C.this;
                                float JYycKj = fcxfHPJn4.JYycKj(vao3q5c5.UgSSdblux);
                                Yri8mjhjx yri8mjhjx = vao3q5c5.ezDzCv6;
                                zFzmRRpJ zfzmrrpj2 = vao3q5c5.l844Z;
                                z8QOJ.pCMOplmOO(z8qoj, efpUr6, 0, 0);
                                uOT3x3828 uot3x382836 = uot3x382834;
                                int i54 = whjgU - (uot3x382836 != null ? uot3x382836.AAWjF6fH : 0);
                                int JYycKj2 = ModelVideoImportPipeline.JYycKj(zfzmrrpj2.ul9uLJUM() * f6rOkeW5);
                                uOT3x3828 uot3x382837 = uot3x382830;
                                if (uot3x382837 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x382837, 0, Math.round(((i54 - uot3x382837.AAWjF6fH) / 2.0f) * 1.0f));
                                }
                                int i55 = ezDzCv6;
                                uOT3x3828 uot3x382838 = uot3x382824;
                                if (uot3x382835 != null) {
                                    int round = vao3q5c5.whjgU ? Math.round(((i54 - uot3x382835.AAWjF6fH) / 2.0f) * 1.0f) : JYycKj2;
                                    int i56 = -(uot3x382835.AAWjF6fH / 2);
                                    i50 = i55;
                                    float UI_f7 = f3;
                                    int IexGxNR = AudioDecodeAAC_Merged.IexGxNR(UI_f7, round, i56);
                                    float HFMOOd6dn = androidx.compose.foundation.layout.MediaCodec_X5PRUel.HFMOOd6dn(zfzmrrpj2, layoutDirection) * f6rOkeW5;
                                    float UgSSdblux = androidx.compose.foundation.layout.MediaCodec_X5PRUel.UgSSdblux(zfzmrrpj2, layoutDirection) * f6rOkeW5;
                                    if (uot3x382837 == null) {
                                        f5 = HFMOOd6dn;
                                        f4 = TimelineKeyframeEngine.ezDzCv6;
                                    } else {
                                        f4 = TimelineKeyframeEngine.ezDzCv6;
                                        float f8 = uot3x382837.ADIKda;
                                        float Ads_f9 = HFMOOd6dn - JYycKj;
                                        if (Ads_f9 < TimelineKeyframeEngine.ezDzCv6) {
                                            Ads_f9 = 0.0f;
                                        }
                                        f5 = f8 + Ads_f9;
                                    }
                                    if (uot3x382838 == null) {
                                        vao3q5c3 = vao3q5c5;
                                        f6 = UgSSdblux;
                                    } else {
                                        vao3q5c3 = vao3q5c5;
                                        float f10 = uot3x382838.ADIKda;
                                        float f11 = UgSSdblux - JYycKj;
                                        if (f11 < f4) {
                                            f11 = f4;
                                        }
                                        f6 = f10 + f11;
                                    }
                                    bf7HG bf7hg = bf7HG.ADIKda;
                                    z8QOJ.pCMOplmOO(z8qoj, uot3x382835, ModelVideoImportPipeline.JYycKj(AudioDecodeAAC_Merged.Nz1TwXGk(yri8mjhjx.whjgU.f6rOkeW(uot3x382835.ADIKda, i50 - ModelVideoImportPipeline.JYycKj(f5 + f6), layoutDirection) + (layoutDirection == bf7hg ? f5 : f6), ((NcUaWNd) UI_s6jImW7A.yzolvGg(yri8mjhjx)).f6rOkeW(uot3x382835.ADIKda, i50 - ModelVideoImportPipeline.JYycKj(HFMOOd6dn + UgSSdblux), layoutDirection) + (layoutDirection == bf7hg ? HFMOOd6dn : UgSSdblux), UI_f7)), IexGxNR);
                                } else {
                                    i50 = i55;
                                    vao3q5c3 = vao3q5c5;
                                }
                                uOT3x3828 uot3x382839 = uot3x382831;
                                if (uot3x382839 != null) {
                                    DataModel_i51 = JYycKj2;
                                    UI_i52 = i54;
                                    vao3q5c4 = vao3q5c3;
                                    i53 = 0;
                                    z8QOJ.ETXmI(z8qoj, uot3x382839, uot3x382837 != null ? uot3x382837.ADIKda : 0, PoseTrack_vao3Q5C.AAWjF6fH(0, vao3q5c4, UI_i52, DataModel_i51, uot3x382835, uot3x382839));
                                } else {
                                    DataModel_i51 = JYycKj2;
                                    UI_i52 = i54;
                                    vao3q5c4 = vao3q5c3;
                                    i53 = 0;
                                }
                                int i57 = (uot3x382837 != null ? uot3x382837.ADIKda : 0) + (uot3x382839 != null ? uot3x382839.ADIKda : 0);
                                uOT3x3828 uot3x382840 = uot3x382833;
                                z8QOJ.ETXmI(z8qoj, uot3x382840, i57, PoseTrack_vao3Q5C.AAWjF6fH(i53, vao3q5c4, UI_i52, DataModel_i51, uot3x382835, uot3x382840));
                                uOT3x3828 uot3x382841 = uot3x382829;
                                if (uot3x382841 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x382841, i57, PoseTrack_vao3Q5C.AAWjF6fH(i53, vao3q5c4, UI_i52, DataModel_i51, uot3x382835, uot3x382841));
                                }
                                uOT3x3828 uot3x382842 = uot3x382832;
                                if (uot3x382842 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x382842, (i50 - (uot3x382838 != null ? uot3x382838.ADIKda : 0)) - uot3x382842.ADIKda, PoseTrack_vao3Q5C.AAWjF6fH(i53, vao3q5c4, UI_i52, DataModel_i51, uot3x382835, uot3x382842));
                                }
                                if (uot3x382838 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x382838, i50 - uot3x382838.ADIKda, Math.round(((UI_i52 - uot3x382838.AAWjF6fH) / 2.0f) * 1.0f));
                                }
                                if (uot3x382836 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x382836, 0, UI_i52);
                                }
                                return RHta768t.f6rOkeW;
                            }
                        });
                    }
                    i49++;
                    whjgU = whjgU;
                }
                YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
            }
            i31++;
            j4 = j;
            udni3or8 = udni3or9;
            size7 = i33;
            uot3x38285 = uot3x38285;
            list2 = list2;
            max5 = i32;
        }
        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
        Analytics_xd5R7wH.AAWjF6fH();
        return null;
    }

    public final int whjgU(g31EN g31en, int i, int i2, int i3, int i4, int i5, int i6, int i7, int Ads_i8, long j, float f) {
        int[] iArr = {i7, i3, i4, AudioDecodeAAC_Merged.IexGxNR(f, i6, 0)};
        for (int UI_i9 = 0; UI_i9 < 4; UI_i9++) {
            i5 = Math.max(i5, iArr[UI_i9]);
        }
        zFzmRRpJ zfzmrrpj = this.l844Z;
        float JYycKj = g31en.JYycKj(zfzmrrpj.ul9uLJUM());
        return WbezOwy.UgSSdblux(Math.max(i, Math.max(i2, ModelVideoImportPipeline.JYycKj(AudioDecodeAAC_Merged.Nz1TwXGk(JYycKj, Math.max(JYycKj, i6 / 2.0f), f) + i5 + g31en.JYycKj(zfzmrrpj.f6rOkeW())))) + Ads_i8, j);
    }
}
