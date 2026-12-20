package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Model3D_skFP3 {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new l9QR6("baseColorTexture", "uTexture", "uBaseMap"), new l9QR6("emissiveTexture", "uEmissiveTexture", "uEmissiveMap"), new l9QR6("metallicRoughnessTexture", "uMetallicRoughnessTexture", "uMetallicRoughnessMap"), new l9QR6("normalTexture", "uNormalTexture", "uNormalMap"), new l9QR6("occlusionTexture", "uOcclusionTexture", "uOcclusionMap"));

    public static final int ezDzCv6(edw6U7 edw6u7, String str) {
        return ((Number) P70L5.EdgpIq(str, edw6u7.whjgU)).intValue();
    }

    public static void f6rOkeW(rE0U8N re0u8n, ArrayList arrayList, eCWVYlLI ecwvylli, float[] fArr, JPznM1 jPznM1, List list, boolean Ads_z, dLG4I dlg4i, dLG4I dlg4i2, yvIgG yvigg, Nt31MBi nt31MBi, iBO9FsVB ibo9fsvb, float f, Boolean bool, Billing_d7QC5z58 d7qc5z58, float[] fArr2, OeH2scV0n oeH2scV0n, Map map, AyzSnuX ayzSnuX, float[] fArr3, float[] fArr4, DataModel_yluye yluyeVar, boolean z2, float f2, dLG4I dlg4i3, OeH2scV0n oeH2scV0n2, int i) {
        Nt31MBi nt31MBi2 = (i & 1024) != 0 ? null : nt31MBi;
        iBO9FsVB ibo9fsvb2 = (i & 2048) != 0 ? null : ibo9fsvb;
        float f3 = (i & 4096) != 0 ? 0.0f : f;
        Boolean bool2 = (i & 8192) != 0 ? null : bool;
        OeH2scV0n pvFTkx0 = (i & 16384) != 0 ? new GLRender_PvFTkx0(27) : d7qc5z58;
        float[] fArr5 = (32768 & i) != 0 ? null : fArr2;
        boolean z3 = (65536 & i) != 0;
        boolean Ads_z4 = (131072 & i) == 0;
        OeH2scV0n pvFTkx02 = (262144 & i) != 0 ? new GLRender_PvFTkx0(28) : oeH2scV0n;
        Map map2 = (524288 & i) != 0 ? null : map;
        AyzSnuX ayzSnuX2 = (1048576 & i) != 0 ? null : ayzSnuX;
        float[] fArr6 = (2097152 & i) != 0 ? null : fArr3;
        float[] fArr7 = (4194304 & i) != 0 ? null : fArr4;
        DataModel_yluye yluyeVar2 = (8388608 & i) != 0 ? null : yluyeVar;
        boolean z5 = (16777216 & i) != 0 ? true : z2;
        float f4 = (33554432 & i) != 0 ? 1.0f : f2;
        dLG4I dlg4i4 = (i & 67108864) != 0 ? null : dlg4i3;
        re0u8n.getClass();
        fArr.getClass();
        if (yvigg != null) {
            yvigg.AAWjF6fH = 0;
        }
        EffectDef_dw.WfEYtijf(re0u8n, bool2, new vTo8i34Xm(re0u8n, ayzSnuX2, arrayList, nt31MBi2, map2, oeH2scV0n2, ecwvylli, z5, fArr5, pvFTkx02, Ads_z, z3, jPznM1, f4 < 0.999f && yluyeVar2 == null && !Ads_z4, list, pvFTkx0, ibo9fsvb2, dlg4i, yvigg, yluyeVar2, fArr, dlg4i4, bool2, dlg4i2, Ads_z4, f3, fArr6, fArr7, f4));
    }

    public static final void l844Z(Net_bTOPMZH btopmzh, edw6U7 edw6u7, String str, H2ruV h2ruV) {
        btopmzh.K9OlLG(h2ruV.f6rOkeW, h2ruV.whjgU, h2ruV.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ezDzCv6(edw6u7, str));
    }

    public static final float ul9uLJUM(kwxop kwxopVar, String str, float f) {
        Float f2 = (Float) kwxopVar.ul9uLJUM.get(str);
        return f2 != null ? f2.floatValue() : f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if (r1.f6rOkeW == r5.f6rOkeW) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x048f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(Nt31MBi nt31MBi, iBO9FsVB ibo9fsvb, DataModel_EyVXRY eyVXRY, dLG4I dlg4i, DataModel_EyVXRY eyVXRY2, Net_bTOPMZH btopmzh, yvIgG yvigg, HashSet hashSet, DataModel_yluye yluyeVar, rE0U8N re0u8n, float[] fArr, JPznM1 jPznM1, dLG4I dlg4i2, Boolean bool, boolean Ads_z, dLG4I dlg4i3, AyzSnuX ayzSnuX, boolean z2, Map map, float f, float[] fArr2, float[] fArr3, float f2, tCjCjJDw9 tcjcjjdw9, boolean z3) {
        cGMDuv8 cgmduv8;
        FdpW8 fdpW8;
        float[] fArr4;
        float f3;
        Object obj;
        boolean Ads_z4;
        Net_bTOPMZH btopmzh2;
        edw6U7 edw6u7;
        kwxop kwxopVar;
        Map map2;
        float[] fArr5;
        String str;
        cGMDuv8 cgmduv82;
        int i;
        float[] fArr6;
        float[] fArr7;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        kwxop kwxopVar2;
        int i3;
        Object obj2;
        String str9;
        int i4;
        FdpW8 fdpW82;
        String str10;
        Net_bTOPMZH btopmzh3;
        Net_bTOPMZH btopmzh4;
        int i5;
        float f4;
        int i6;
        Boolean bool2;
        float f5;
        String str11;
        int i7;
        char c;
        float f6;
        char c2;
        char c3;
        float UI_f7;
        H2ruV h2ruV;
        String str12;
        String str13;
        int Ads_i8;
        cGMDuv8 cgmduv83;
        String str14;
        String str15;
        String str16;
        int UI_i9;
        KluSSK kluSSK;
        H2ruV h2ruV2;
        cGMDuv8 cgmduv84 = jPznM1.ezDzCv6;
        float[] fArr8 = jPznM1.whjgU;
        float[] fArr9 = jPznM1.f6rOkeW;
        List list = null;
        if (nt31MBi != null || ibo9fsvb == null) {
            cgmduv8 = cgmduv84;
            fdpW8 = null;
        } else {
            cgmduv8 = cgmduv84;
            fdpW8 = (FdpW8) BVWVeKmIb.rhcemTaC(ibo9fsvb.f6rOkeW, tcjcjjdw9.ADIKda);
        }
        if (fdpW8 != null) {
            String str17 = tcjcjjdw9.ul9uLJUM.f6rOkeW;
            str17.getClass();
            fArr4 = fArr8;
            float f8 = fdpW8.whjgU;
            HNN5Y f6rOkeW2 = fdpW8.f6rOkeW(str17);
            f3 = f8 * (f6rOkeW2 != null ? f6rOkeW2.pCMOplmOO : 1.0f);
        } else {
            fArr4 = fArr8;
            f3 = 1.0f;
        }
        if (f3 <= 0.001f) {
            return;
        }
        kwxop kwxopVar3 = tcjcjjdw9.ul9uLJUM;
        Map map3 = tcjcjjdw9.HFMOOd6dn;
        FdpW8 fdpW83 = fdpW8;
        int i10 = tcjcjjdw9.UgSSdblux;
        int i11 = tcjcjjdw9.l844Z;
        String str18 = kwxopVar3.UgSSdblux;
        tCjCjJDw9 tcjcjjdw92 = (tCjCjJDw9) eyVXRY.ADIKda;
        boolean z5 = (tcjcjjdw92 != null && tcjcjjdw92.ul9uLJUM.equals(kwxopVar3) && tcjcjjdw92.l844Z == i11 && tcjcjjdw92.UgSSdblux == i10 && EffectDef_kpF3wsvz.efpUr(tcjcjjdw92.HFMOOd6dn, map3)) ? false : true;
        if (z5) {
            obj = dlg4i.invoke(kwxopVar3);
        } else {
            obj = eyVXRY2.ADIKda;
            if (obj == null) {
                Analytics_hLre3N.wZgCypW("Required value was null.");
                return;
            }
        }
        edw6U7 edw6u72 = (edw6U7) obj;
        edw6U7 edw6u73 = (edw6U7) eyVXRY2.ADIKda;
        if (edw6u73 != null) {
            Ads_z4 = z5;
        } else {
            Ads_z4 = z5;
        }
        btopmzh.AAWjF6fH(edw6u72.f6rOkeW, "useProgram");
        eyVXRY2.ADIKda = edw6u72;
        LinkedHashMap linkedHashMap = edw6u72.whjgU;
        Integer num = (Integer) linkedHashMap.get("uPhotoRelief");
        if (num != null) {
            int intValue = num.intValue();
            Float Ads_f9 = (Float) kwxopVar3.ul9uLJUM.get("_photoReliefStrength");
            float f10 = Ads_f9 == null ? TimelineKeyframeEngine.ezDzCv6 : 1.0f;
            kwxopVar = kwxopVar3;
            edw6u7 = edw6u72;
            map2 = map3;
            btopmzh2 = btopmzh;
            float floatValue = Ads_f9 != null ? Ads_f9.floatValue() : TimelineKeyframeEngine.ezDzCv6;
            fArr5 = fArr4;
            str = str18;
            cgmduv82 = cgmduv8;
            i = i11;
            fArr6 = fArr9;
            btopmzh2.K9OlLG(f10, floatValue, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intValue);
        } else {
            btopmzh2 = btopmzh;
            edw6u7 = edw6u72;
            kwxopVar = kwxopVar3;
            map2 = map3;
            fArr5 = fArr4;
            str = str18;
            cgmduv82 = cgmduv8;
            i = i11;
            fArr6 = fArr9;
        }
        List list2 = f6rOkeW;
        String str19 = "uNormalMatrix";
        String str20 = "uModelView";
        String str21 = "sampler";
        int i12 = 3;
        if (Ads_z4 && hashSet.add(Integer.valueOf(edw6u7.f6rOkeW))) {
            if (yluyeVar != null) {
                ArrayList arrayList = CpocdM.f6rOkeW;
                CpocdM.f6rOkeW(re0u8n, linkedHashMap, (List) yluyeVar.ADIKda, (float[]) yluyeVar.AAWjF6fH);
            }
            Integer num2 = (Integer) linkedHashMap.get("uTextDepthShift");
            if (num2 != null) {
                btopmzh2.wZgCypW(f, num2.intValue());
            }
            btopmzh2.ETXmI(ezDzCv6(edw6u7, "uMvp"), fArr);
            btopmzh2.ETXmI(ezDzCv6(edw6u7, "uModelView"), fArr6);
            btopmzh2.ETXmI(ezDzCv6(edw6u7, "uNormalMatrix"), fArr5);
            btopmzh2.wZgCypW(jPznM1.ul9uLJUM, ezDzCv6(edw6u7, "uTangentSign"));
            l844Z(btopmzh2, edw6u7, "uAmbient", cgmduv82.f6rOkeW);
            int i13 = 0;
            while (i13 < i12) {
                KluSSK kluSSK2 = (KluSSK) BVWVeKmIb.rhcemTaC(cgmduv82.whjgU, i13);
                String pCMOplmOO = lwH0w.pCMOplmOO(i13, "uDirection");
                float[] fArr10 = fArr5;
                if (kluSSK2 == null || (h2ruV = kluSSK2.whjgU) == null) {
                    str12 = str19;
                    str13 = str20;
                    h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                } else {
                    str12 = str19;
                    str13 = str20;
                }
                l844Z(btopmzh2, edw6u7, pCMOplmOO, h2ruV);
                l844Z(btopmzh2, edw6u7, "uLight" + i13, kluSSK2 != null ? kluSSK2.ul9uLJUM.l844Z(kluSSK2.ezDzCv6) : new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6));
                Integer num3 = (Integer) linkedHashMap.get("uLightPosition" + i13);
                if (num3 != null) {
                    int intValue2 = num3.intValue();
                    if (kluSSK2 == null || (h2ruV2 = kluSSK2.UgSSdblux) == null) {
                        h2ruV2 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    }
                    gfavR902F gfavr902f = kluSSK2 != null ? kluSSK2.l844Z : null;
                    int i14 = gfavr902f == null ? -1 : OdXTktYn.f6rOkeW[gfavr902f.ordinal()];
                    float f11 = i14 != 1 ? i14 != 2 ? TimelineKeyframeEngine.ezDzCv6 : 2.0f : 1.0f;
                    float f12 = h2ruV2.f6rOkeW;
                    int i15 = i13;
                    float f13 = h2ruV2.whjgU;
                    float f14 = h2ruV2.ezDzCv6;
                    cgmduv83 = cgmduv82;
                    str14 = str21;
                    str15 = str12;
                    str16 = str13;
                    UI_i9 = 3;
                    kluSSK = kluSSK2;
                    Ads_i8 = i15;
                    btopmzh2.K9OlLG(f12, f13, f14, f11, intValue2);
                } else {
                    Ads_i8 = i13;
                    cgmduv83 = cgmduv82;
                    str14 = str21;
                    str15 = str12;
                    str16 = str13;
                    UI_i9 = 3;
                    kluSSK = kluSSK2;
                }
                Integer num4 = (Integer) linkedHashMap.get("uLightShape" + Ads_i8);
                if (num4 != null) {
                    int intValue3 = num4.intValue();
                    btopmzh2 = btopmzh;
                    btopmzh2.K9OlLG(kluSSK != null ? kluSSK.HFMOOd6dn : TimelineKeyframeEngine.ezDzCv6, kluSSK != null ? kluSSK.pCMOplmOO : -1.0f, kluSSK != null ? kluSSK.ADIKda : -1.0f, TimelineKeyframeEngine.ezDzCv6, intValue3);
                } else {
                    btopmzh2 = btopmzh;
                }
                i13 = Ads_i8 + 1;
                str21 = str14;
                i12 = UI_i9;
                cgmduv82 = cgmduv83;
                fArr5 = fArr10;
                str19 = str15;
                str20 = str16;
            }
            fArr7 = fArr5;
            i2 = i12;
            str2 = str19;
            str3 = str20;
            str4 = str21;
            int i16 = 0;
            for (Object obj3 : list2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                btopmzh2.QVd7WzeM(ezDzCv6(edw6u7, ((l9QR6) obj3).whjgU), i16, str4);
                i16 = i17;
            }
            btopmzh2.QVd7WzeM(ezDzCv6(edw6u7, "uMatcap"), 5, str4);
            yCftPInf ycftpinf = jPznM1.l844Z;
            Integer num5 = (Integer) linkedHashMap.get("uEnvironment");
            if (num5 != null) {
                btopmzh2.QVd7WzeM(num5.intValue(), 7, str4);
                Integer num6 = (Integer) linkedHashMap.get("uEnvironmentMap");
                if (num6 != null) {
                    int intValue4 = num6.intValue();
                    if (ycftpinf == null) {
                        btopmzh2.K9OlLG(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intValue4);
                    } else {
                        btopmzh.K9OlLG(1.0f, ycftpinf.whjgU, ycftpinf.ezDzCv6, ycftpinf.ul9uLJUM ? 1.0f : TimelineKeyframeEngine.ezDzCv6, intValue4);
                    }
                }
                Integer num7 = (Integer) linkedHashMap.get("uEnvironmentTone");
                if (num7 != null) {
                    int intValue5 = num7.intValue();
                    if (ycftpinf == null) {
                        btopmzh2 = btopmzh;
                        btopmzh2.K9OlLG(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intValue5);
                    } else {
                        btopmzh2 = btopmzh;
                        btopmzh2.K9OlLG(ycftpinf.l844Z, ycftpinf.UgSSdblux, ycftpinf.HFMOOd6dn, ycftpinf.pCMOplmOO, intValue5);
                    }
                } else {
                    btopmzh2 = btopmzh;
                }
            }
            if (nt31MBi != null) {
                btopmzh2.QVd7WzeM(ezDzCv6(edw6u7, "uJoints"), 6, str4);
                btopmzh2.K9OlLG(1.0f / (r4 * 4), 1.0f / (((nt31MBi.whjgU + r4) - 1) / r4), nt31MBi.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ezDzCv6(edw6u7, "uJointLayout"));
            }
            if (dlg4i2 != null) {
                dlg4i2.invoke(edw6u7);
            }
        } else {
            fArr7 = fArr5;
            i2 = 3;
            str2 = "uNormalMatrix";
            str3 = "uModelView";
            str4 = str21;
        }
        String str22 = "depthMask";
        int i18 = i2;
        if (Ads_z4) {
            if (yvigg != null) {
                yvigg.AAWjF6fH++;
            }
            kwxopVar2 = kwxopVar;
            String str23 = kwxopVar2.ezDzCv6;
            str7 = "disable";
            str9 = "enable";
            String str24 = str;
            if (EffectDef_kpF3wsvz.efpUr(str24, "MASK")) {
                str5 = "uMvp";
                bool2 = bool;
                f5 = (!EffectDef_kpF3wsvz.efpUr(bool2, Boolean.TRUE) || Ads_z) ? 1.0f : 3.0f;
            } else {
                str5 = "uMvp";
                bool2 = bool;
                f5 = EffectDef_kpF3wsvz.efpUr(str24, "BLEND") ? 2.0f : TimelineKeyframeEngine.ezDzCv6;
            }
            if (bool2 != null) {
                obj2 = "BLEND";
                btopmzh2.AAWjF6fH(32926, f5 == 3.0f ? str9 : str7);
            } else {
                obj2 = "BLEND";
            }
            btopmzh2.AAWjF6fH(3042, (f5 == 2.0f && yluyeVar == null) ? str9 : str7);
            btopmzh2.AAWjF6fH((f5 == 2.0f && yluyeVar == null) ? 0 : 1, "depthMask");
            Iterator it = list2.iterator();
            int i19 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i20 = i19 + 1;
                if (i19 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                Iterator it2 = it;
                l9QR6 l9qr6 = (l9QR6) next;
                String str25 = str22;
                if (i19 == 0) {
                    str11 = str24;
                    i7 = i;
                } else if (i19 != 1) {
                    str11 = str24;
                    Map map4 = map2;
                    Integer num8 = (Integer) map4.get(l9qr6.f6rOkeW);
                    if (num8 != null) {
                        i7 = num8.intValue();
                        map2 = map4;
                    } else {
                        map2 = map4;
                        i7 = 0;
                    }
                } else {
                    str11 = str24;
                    i7 = i10;
                }
                btopmzh2.AAWjF6fH(i19 + 33984, "activeTexture");
                btopmzh2.QVd7WzeM(3553, i7, "bindTexture");
                int DataModel_i21 = i7;
                tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) kwxopVar2.l844Z.get(l9qr6.f6rOkeW);
                String str26 = l9qr6.ezDzCv6;
                float f15 = DataModel_i21 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                float f16 = tvamoqaij != null ? tvamoqaij.whjgU : TimelineKeyframeEngine.ezDzCv6;
                if (i19 < 2) {
                    char c4 = 2;
                    c = c4;
                    if (EffectDef_kpF3wsvz.efpUr(tvamoqaij != null ? tvamoqaij.ezDzCv6 : null, "srgb")) {
                        f6 = 1.0f;
                        c2 = c4;
                        if (i19 != 1) {
                            c3 = 1;
                            UI_f7 = ul9uLJUM(kwxopVar2, "glowAsColor", TimelineKeyframeEngine.ezDzCv6);
                        } else {
                            c3 = 1;
                            UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                        }
                        float[] fArr11 = new float[4];
                        fArr11[0] = f15;
                        fArr11[c3] = f16;
                        fArr11[c2] = f6;
                        fArr11[i18] = UI_f7;
                        btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, str26), fArr11);
                        it = it2;
                        str22 = str25;
                        i19 = i20;
                        str24 = str11;
                    }
                } else {
                    c = 2;
                }
                f6 = TimelineKeyframeEngine.ezDzCv6;
                c2 = c;
                if (i19 != 1) {
                }
                float[] fArr112 = new float[4];
                fArr112[0] = f15;
                fArr112[c3] = f16;
                fArr112[c2] = f6;
                fArr112[i18] = UI_f7;
                btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, str26), fArr112);
                it = it2;
                str22 = str25;
                i19 = i20;
                str24 = str11;
            }
            str6 = str22;
            str8 = str24;
            i3 = 2;
            btopmzh2.AAWjF6fH(33989, "activeTexture");
            btopmzh2.QVd7WzeM(3553, EffectDef_kpF3wsvz.efpUr(str23, "matcap") ? ((Number) dlg4i3.invoke(Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk((int) ul9uLJUM(kwxopVar2, "matcap", TimelineKeyframeEngine.ezDzCv6), 0, i18)))).intValue() : 0, "bindTexture");
            A9fVfH659 a9fVfH659 = jPznM1.UgSSdblux;
            if (a9fVfH659 != null) {
                if (!EffectDef_kpF3wsvz.efpUr(str23, "standard") && !EffectDef_kpF3wsvz.efpUr(str23, "toon")) {
                    a9fVfH659 = null;
                }
                if (a9fVfH659 != null) {
                    Gz2WjOltY.f6rOkeW(re0u8n, linkedHashMap, a9fVfH659);
                }
            }
            if (ayzSnuX != null && oq9Xze3p.w1oFEcp8("standard", "toon").contains(str23)) {
                btopmzh2.AAWjF6fH(ayzSnuX.whjgU + 33984, "activeTexture");
                btopmzh2.QVd7WzeM(3553, ayzSnuX.f6rOkeW, "bindTexture");
                Integer num9 = (Integer) linkedHashMap.get("uAoTexture");
                if (num9 != null) {
                    btopmzh2.QVd7WzeM(num9.intValue(), ayzSnuX.whjgU, str4);
                }
                Integer num10 = (Integer) linkedHashMap.get("uAoSize");
                if (num10 != null) {
                    int intValue6 = num10.intValue();
                    if (fArr2 == null) {
                        Analytics_hLre3N.wZgCypW("Required value was null.");
                        return;
                    }
                    btopmzh2.VqSO4Lt(intValue6, fArr2);
                }
                Integer num11 = (Integer) linkedHashMap.get("uAoDepthProjection");
                if (num11 != null) {
                    int intValue7 = num11.intValue();
                    if (fArr3 == null) {
                        Analytics_hLre3N.wZgCypW("Required value was null.");
                        return;
                    }
                    btopmzh2.VqSO4Lt(intValue7, fArr3);
                }
                Integer num12 = (Integer) linkedHashMap.get("uAoStrength");
                if (num12 != null) {
                    btopmzh2.wZgCypW(ayzSnuX.ezDzCv6, num12.intValue());
                }
            }
            btopmzh2.wZgCypW(f5, ezDzCv6(edw6u7, "uAlphaMode"));
            btopmzh2.wZgCypW(ul9uLJUM(kwxopVar2, "alphaCutoff", 0.5f), ezDzCv6(edw6u7, "uCutoff"));
            float[] fArr12 = new float[4];
            int i22 = 0;
            for (int i23 = 4; i22 < i23; i23 = 4) {
                fArr12[i22] = ul9uLJUM(kwxopVar2, "baseColorFactor." + "rgba".charAt(i22), 1.0f);
                i22++;
            }
            btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, "uBase"), fArr12);
            float[] fArr13 = new float[4];
            int i24 = 0;
            for (int i25 = 4; i24 < i25; i25 = 4) {
                fArr13[i24] = i24 == 3 ? TimelineKeyframeEngine.ezDzCv6 : ul9uLJUM(kwxopVar2, "emissiveFactor." + "rgb".charAt(i24), TimelineKeyframeEngine.ezDzCv6) * ul9uLJUM(kwxopVar2, "emissiveStrength", 1.0f);
                i24++;
            }
            btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, "uEmissive"), fArr13);
            btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, "uSurface"), new float[]{ul9uLJUM(kwxopVar2, "metallicFactor", 1.0f), ul9uLJUM(kwxopVar2, "roughnessFactor", 1.0f), ul9uLJUM(kwxopVar2, "scale", 1.0f), ul9uLJUM(kwxopVar2, "strength", 1.0f)});
            btopmzh2.VqSO4Lt(ezDzCv6(edw6u7, "uToon"), new float[]{ul9uLJUM(kwxopVar2, "toonBands", 4.0f), ul9uLJUM(kwxopVar2, "toonSpecular", 0.35f), ul9uLJUM(kwxopVar2, "toonShininess", 32.0f), TimelineKeyframeEngine.ezDzCv6});
        } else {
            str5 = "uMvp";
            str6 = "depthMask";
            str7 = "disable";
            str8 = str;
            kwxopVar2 = kwxopVar;
            i3 = 2;
            obj2 = "BLEND";
            str9 = "enable";
        }
        if (ibo9fsvb == null || nt31MBi != null) {
            i4 = z3 ? 1 : 0;
            fdpW82 = fdpW83;
            str10 = str6;
        } else {
            fdpW82 = fdpW83;
            float[] BeCsUfuE = fdpW83 != null ? DepthMeshTextureRenderer.BeCsUfuE(fArr6, fdpW82.f6rOkeW) : fArr6;
            btopmzh2.ETXmI(ezDzCv6(edw6u7, str5), fdpW82 != null ? DepthMeshTextureRenderer.BeCsUfuE(fArr, fdpW82.f6rOkeW) : fArr);
            btopmzh2.ETXmI(ezDzCv6(edw6u7, str3), BeCsUfuE);
            btopmzh2.ETXmI(ezDzCv6(edw6u7, str2), fdpW82 == null ? fArr7 : EffectDef_wMIEmhTEE.RB9Whqf(BeCsUfuE));
            boolean z6 = yluyeVar == null && !z2 && (EffectDef_kpF3wsvz.efpUr(str8, obj2) || f3 < 0.999f);
            btopmzh2.AAWjF6fH(3042, z6 ? str9 : str7);
            if (z6) {
                i4 = z3 ? 1 : 0;
                if (i4 == 0) {
                    i6 = 0;
                    str10 = str6;
                    btopmzh2.AAWjF6fH(i6, str10);
                }
            } else {
                i4 = z3 ? 1 : 0;
            }
            i6 = 1;
            str10 = str6;
            btopmzh2.AAWjF6fH(i6, str10);
        }
        if (Ads_z) {
            btopmzh2.AAWjF6fH(3042, str9);
            btopmzh2.AAWjF6fH(i4, str10);
        }
        HNN5Y f6rOkeW3 = fdpW82 != null ? fdpW82.f6rOkeW(kwxopVar2.f6rOkeW) : null;
        Integer num13 = (Integer) linkedHashMap.get("uPieceColor");
        if (num13 != null) {
            btopmzh2.K9OlLG(f6rOkeW3 != null ? f6rOkeW3.f6rOkeW : TimelineKeyframeEngine.ezDzCv6, f6rOkeW3 != null ? f6rOkeW3.whjgU : TimelineKeyframeEngine.ezDzCv6, f6rOkeW3 != null ? f6rOkeW3.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6, f6rOkeW3 != null ? f6rOkeW3.ul9uLJUM : TimelineKeyframeEngine.ezDzCv6, num13.intValue());
        }
        Integer num14 = (Integer) linkedHashMap.get("uPieceHsb");
        if (num14 != null) {
            btopmzh.K9OlLG((f6rOkeW3 != null ? f6rOkeW3.l844Z : TimelineKeyframeEngine.ezDzCv6) / 360.0f, f6rOkeW3 != null ? f6rOkeW3.UgSSdblux : TimelineKeyframeEngine.ezDzCv6, f6rOkeW3 != null ? f6rOkeW3.HFMOOd6dn : TimelineKeyframeEngine.ezDzCv6, 1.0f - (f6rOkeW3 != null ? f6rOkeW3.pCMOplmOO : 1.0f), num14.intValue());
            btopmzh3 = btopmzh;
        } else {
            btopmzh3 = btopmzh;
        }
        Integer num15 = (Integer) linkedHashMap.get("uPieceFade");
        if (num15 != null) {
            btopmzh3.wZgCypW(1.0f - ((fdpW82 != null ? fdpW82.whjgU : 1.0f) * f2), num15.intValue());
        }
        eyVXRY.ADIKda = tcjcjjdw9;
        btopmzh3.QVd7WzeM(34962, tcjcjjdw9.f6rOkeW, "bindBuffer");
        btopmzh3.QVd7WzeM(34963, tcjcjjdw9.whjgU, "bindBuffer");
        btopmzh3.yzolvGg(0, 3, 72, 0);
        btopmzh3.yzolvGg(1, 4, 72, 12);
        btopmzh3.yzolvGg(i3, 4, 72, 28);
        btopmzh3.yzolvGg(3, 3, 72, 44);
        btopmzh3.yzolvGg(4, 4, 72, 56);
        if (nt31MBi != null) {
            int i26 = tcjcjjdw9.pCMOplmOO;
            if (i26 == 0) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            } else {
                btopmzh3.QVd7WzeM(34962, i26, "bindBuffer");
                btopmzh3.yzolvGg(5, 4, 32, 0);
                btopmzh3.yzolvGg(6, 4, 32, 16);
            }
        }
        Map map5 = map;
        if (map5 != null) {
            ArrayList arrayList2 = r99vT6sc.f6rOkeW;
            nYA1WYP nya1wyp = tcjcjjdw9.AAWjF6fH;
            re0u8n.getClass();
            Net_bTOPMZH btopmzh5 = new Net_bTOPMZH(re0u8n);
            btopmzh5.QVd7WzeM(((Number) P70L5.EdgpIq("uMorph", linkedHashMap)).intValue(), 8, str4);
            btopmzh5.K9OlLG(nya1wyp != null ? nya1wyp.ul9uLJUM : 1, nya1wyp != null ? nya1wyp.l844Z : 1, nya1wyp != null ? nya1wyp.ezDzCv6 : 1, TimelineKeyframeEngine.ezDzCv6, ((Number) P70L5.EdgpIq("uMorphLayout", linkedHashMap)).intValue());
            Net_bTOPMZH btopmzh6 = btopmzh5;
            if (nya1wyp != null) {
                List list3 = nya1wyp.UgSSdblux;
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list3);
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                Iterator it3 = udFZ2CUi.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it3;
                    btopmzh4 = btopmzh6;
                    if (!vga4y9fVar.QVd7WzeM) {
                        break;
                    }
                    int nextInt = vga4y9fVar.nextInt();
                    Integer valueOf = Integer.valueOf(nextInt);
                    Float f17 = (Float) map5.get(list3.get(nextInt));
                    arrayList3.add(new DataModel_yluye(valueOf, Float.valueOf(f17 != null ? f17.floatValue() : TimelineKeyframeEngine.ezDzCv6)));
                    btopmzh6 = btopmzh4;
                    map5 = map;
                }
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i27 = 0;
                while (i27 < size) {
                    Object obj4 = arrayList3.get(i27);
                    i27++;
                    if (((Number) ((DataModel_yluye) obj4).AAWjF6fH).floatValue() != TimelineKeyframeEngine.ezDzCv6) {
                        arrayList4.add(obj4);
                    }
                }
                f4 = TimelineKeyframeEngine.ezDzCv6;
                i5 = 8;
                list = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList4, new pLeqNID(11, new hmdnWs(26))), 8);
            } else {
                btopmzh4 = btopmzh6;
                i5 = 8;
                f4 = TimelineKeyframeEngine.ezDzCv6;
            }
            if (list == null) {
                list = iSrlW8ZYG.ADIKda;
            }
            List list4 = list;
            for (int i28 = 0; i28 < i5; i28++) {
                int intValue8 = ((Number) P70L5.EdgpIq("uMorph" + i28, linkedHashMap)).intValue();
                DataModel_yluye yluyeVar2 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(list4, i28);
                float intValue9 = yluyeVar2 != null ? ((Number) yluyeVar2.ADIKda).intValue() : 0;
                DataModel_yluye yluyeVar3 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(list4, i28);
                btopmzh4.K9OlLG(intValue9, yluyeVar3 != null ? ((Number) yluyeVar3.AAWjF6fH).floatValue() : f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intValue8);
            }
            Net_bTOPMZH btopmzh7 = btopmzh4;
            btopmzh7.AAWjF6fH(33992, "activeTexture");
            btopmzh7.QVd7WzeM(3553, nya1wyp != null ? nya1wyp.f6rOkeW : 0, "bindTexture");
            if (nya1wyp != null) {
                btopmzh7.AAWjF6fH(7, "enableAttribute");
                btopmzh7.QVd7WzeM(34962, nya1wyp.whjgU, "bindBuffer");
                btopmzh7.yzolvGg(7, 1, 4, 0);
            } else {
                btopmzh7.AAWjF6fH(7, "disableAttribute");
            }
        }
        if (kwxopVar2.HFMOOd6dn) {
            btopmzh3.AAWjF6fH(1028, "cullFace");
            btopmzh3.wZgCypW(-1.0f, edw6u7.ezDzCv6);
            btopmzh3.AAWjF6fH(tcjcjjdw9.ezDzCv6, "drawElements");
        }
        btopmzh3.AAWjF6fH(1029, "cullFace");
        btopmzh3.wZgCypW(1.0f, edw6u7.ezDzCv6);
        btopmzh3.AAWjF6fH(tcjcjjdw9.ezDzCv6, "drawElements");
    }
}
