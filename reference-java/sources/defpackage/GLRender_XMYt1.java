package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_XMYt1 implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ GLRender_XMYt1(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x07ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0870 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0922 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x08d5 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ul9uLJUM() {
        DataModel_yluye yluyeVar;
        String QEqajtNvz;
        DataModel_yluye yluyeVar2;
        sV0X9q sv0x9q;
        clnTCv2M clntcv2m;
        boolean Ads_z;
        long j;
        QoGMi qoGMi;
        DataModel_yluye yluyeVar3;
        Object obj;
        iSrlW8ZYG isrlw8zyg;
        ?? arrayList;
        fHqyRIS fhqyris;
        LQieKsISC lQieKsISC;
        Set set;
        String str;
        ObpsH UgSSdblux;
        HSgPIZmO hSgPIZmO;
        HyAptSK hyAptSK;
        Object obj2;
        LinkedHashMap linkedHashMap;
        DataModel_yluye yluyeVar4;
        Map rj2oTU;
        LinkedHashMap linkedHashMap2;
        float floatValue;
        fHqyRIS fhqyris2;
        boolean z2;
        fHqyRIS fhqyris3;
        fHqyRIS fhqyris4;
        fHqyRIS fhqyris5;
        fHqyRIS fhqyris6;
        boolean z3;
        boolean Ads_z4;
        fHqyRIS fhqyris7;
        boolean z5;
        wrznDVW wrzndvw;
        eCD0vO1o ecd0vo1o;
        eCD0vO1o ecd0vo1o2;
        WcEWMG wcEWMG = (WcEWMG) this.AAWjF6fH;
        GkvO8DQb gkvO8DQb = (GkvO8DQb) this.QVd7WzeM;
        clnTCv2M clntcv2m2 = (clnTCv2M) this.ETXmI;
        wcEWMG.getClass();
        gkvO8DQb.getClass();
        vGids f6rOkeW = gkvO8DQb.f6rOkeW();
        if (f6rOkeW != null) {
            long j2 = f6rOkeW.l844Z;
            Object obj3 = f6rOkeW.UgSSdblux;
            QoGMi UgSSdblux2 = wcEWMG.UgSSdblux();
            LinkedHashMap linkedHashMap3 = UgSSdblux2.whjgU;
            wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap3.get(f6rOkeW.whjgU);
            fGWhN ezDzCv6 = (wrzndvw2 == null || (ecd0vo1o2 = wrzndvw2.VqSO4Lt) == null) ? null : ecd0vo1o2.ezDzCv6(f6rOkeW.ezDzCv6);
            if (wrzndvw2 == null || ezDzCv6 == null) {
                vGids f6rOkeW2 = gkvO8DQb.f6rOkeW();
                if (f6rOkeW2 != null) {
                    gkvO8DQb.ul9uLJUM(null);
                    wcEWMG.l844Z(f6rOkeW2.UgSSdblux);
                    wcEWMG.HFMOOd6dn(f6rOkeW2.HFMOOd6dn);
                }
            } else {
                DataModel_yluye yluyeVar5 = (DataModel_yluye) f6rOkeW.ETXmI.getValue();
                if (yluyeVar5 != null) {
                    String str2 = (String) yluyeVar5.ADIKda;
                    String str3 = (String) yluyeVar5.AAWjF6fH;
                    wrznDVW wrzndvw3 = (wrznDVW) linkedHashMap3.get(str2);
                    fGWhN ezDzCv62 = (wrzndvw3 == null || (ecd0vo1o = wrzndvw3.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(str3);
                    yluyeVar = (wrzndvw3 == null || ezDzCv62 == null) ? null : new DataModel_yluye(wrzndvw3, ezDzCv62);
                } else {
                    yluyeVar = null;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                Iterator it = f6rOkeW.pCMOplmOO.entrySet().iterator();
                boolean z6 = false;
                while (true) {
                    boolean hasNext = it.hasNext();
                    iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
                    if (hasNext) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str4 = (String) entry.getKey();
                        fGWhN fgwhn = ezDzCv6;
                        PoseTrack_I8Qnh9ik i8Qnh9ik = (PoseTrack_I8Qnh9ik) entry.getValue();
                        Iterator it2 = it;
                        wrznDVW wrzndvw4 = (wrznDVW) linkedHashMap3.get(str4);
                        if (wrzndvw4 == null) {
                            clntcv2m = clntcv2m2;
                            j = j2;
                            qoGMi = UgSSdblux2;
                            yluyeVar3 = yluyeVar;
                            obj = obj3;
                            Ads_z = z6;
                        } else {
                            clntcv2m = clntcv2m2;
                            if (yluyeVar != null) {
                                wrznDVW wrzndvw5 = (wrznDVW) yluyeVar.ADIKda;
                                Ads_z = z6;
                                String str5 = ((fGWhN) yluyeVar.AAWjF6fH).f6rOkeW;
                                wrzndvw5.getClass();
                                str5.getClass();
                                DataModel_yluye kYyJL6z = EffectDef_sTjtLM2WD.kYyJL6z(UgSSdblux2, wrzndvw4, str5);
                                if (!EffectDef_kpF3wsvz.efpUr((kYyJL6z == null || (wrzndvw = (wrznDVW) kYyJL6z.ADIKda) == null) ? null : wrzndvw.f6rOkeW, wrzndvw5.f6rOkeW)) {
                                    j = j2;
                                    qoGMi = UgSSdblux2;
                                    yluyeVar3 = yluyeVar;
                                    obj = obj3;
                                }
                            } else {
                                Ads_z = z6;
                            }
                            PoseTrack_I8Qnh9ik ADIKda = PoseTrack_uoUWWh.ADIKda(wcEWMG.ul9uLJUM(), wrzndvw4, j2, wcEWMG.ezDzCv6());
                            float f6rOkeW3 = wcEWMG.f6rOkeW(j2, str4);
                            Float f = (Float) f6rOkeW.ADIKda.get(str4);
                            j = j2;
                            float floatValue2 = (f6rOkeW3 - (f != null ? f.floatValue() : 1.0f)) * 100.0f;
                            Float valueOf = Float.valueOf(floatValue2);
                            if (Math.abs(floatValue2) < 0.05f) {
                                valueOf = null;
                            }
                            float floatValue3 = valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                            i8Qnh9ik.getClass();
                            List list = ADIKda.pCMOplmOO;
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            Iterator it3 = ADIKda.HFMOOd6dn.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it3.next();
                                Iterator it4 = it3;
                                String str6 = (String) entry2.getKey();
                                float f2 = floatValue3;
                                DataModel_yluye yluyeVar6 = (DataModel_yluye) entry2.getValue();
                                QoGMi qoGMi2 = UgSSdblux2;
                                DataModel_yluye yluyeVar7 = (DataModel_yluye) i8Qnh9ik.HFMOOd6dn.get(str6);
                                if (yluyeVar7 == null) {
                                    floatValue3 = f2;
                                    it3 = it4;
                                    UgSSdblux2 = qoGMi2;
                                } else {
                                    DataModel_yluye yluyeVar8 = yluyeVar;
                                    Object obj4 = obj3;
                                    float vnhhF08tq = EffectDef_p54LN8d.vnhhF08tq(((Number) yluyeVar7.ADIKda).floatValue(), ((Number) yluyeVar6.ADIKda).floatValue());
                                    float vnhhF08tq2 = EffectDef_p54LN8d.vnhhF08tq(((Number) yluyeVar7.AAWjF6fH).floatValue(), ((Number) yluyeVar6.AAWjF6fH).floatValue());
                                    if (vnhhF08tq != TimelineKeyframeEngine.ezDzCv6 || vnhhF08tq2 != TimelineKeyframeEngine.ezDzCv6) {
                                        linkedHashMap6.put(str6, new yVubfW(vnhhF08tq, vnhhF08tq2));
                                    }
                                    floatValue3 = f2;
                                    it3 = it4;
                                    UgSSdblux2 = qoGMi2;
                                    yluyeVar = yluyeVar8;
                                    obj3 = obj4;
                                }
                            }
                            float f3 = floatValue3;
                            qoGMi = UgSSdblux2;
                            yluyeVar3 = yluyeVar;
                            obj = obj3;
                            if (!list.isEmpty()) {
                                int size = list.size();
                                ?? arrayList2 = new ArrayList(size);
                                int i = 0;
                                while (i < size) {
                                    List list2 = i8Qnh9ik.pCMOplmOO;
                                    arrayList2.add(Float.valueOf(EffectDef_p54LN8d.vnhhF08tq(((Number) ((i < 0 || i >= list2.size()) ? Float.valueOf(TimelineKeyframeEngine.ezDzCv6) : list2.get(i))).floatValue(), ((Number) list.get(i)).floatValue())));
                                    i++;
                                }
                                if (!arrayList2.isEmpty()) {
                                    int size2 = arrayList2.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj5 = arrayList2.get(i2);
                                        i2++;
                                        if (((Number) obj5).floatValue() != TimelineKeyframeEngine.ezDzCv6) {
                                            isrlw8zyg = arrayList2;
                                            break;
                                        }
                                    }
                                }
                            }
                            isrlw8zyg = isrlw8zyg2;
                            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                            for (Map.Entry entry3 : ADIKda.ADIKda.entrySet()) {
                                String str7 = (String) entry3.getKey();
                                float floatValue4 = ((Number) entry3.getValue()).floatValue();
                                Float f4 = (Float) i8Qnh9ik.ADIKda.get(str7);
                                if (f4 != null) {
                                    float vnhhF08tq3 = EffectDef_p54LN8d.vnhhF08tq(f4.floatValue(), floatValue4);
                                    if (vnhhF08tq3 != TimelineKeyframeEngine.ezDzCv6) {
                                        linkedHashMap7.put(str7, Float.valueOf(vnhhF08tq3));
                                    }
                                }
                            }
                            fHqyRIS fhqyris8 = new fHqyRIS(EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.f6rOkeW, ADIKda.f6rOkeW), EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.whjgU, ADIKda.whjgU), EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.ezDzCv6, ADIKda.ezDzCv6), EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.ul9uLJUM, ADIKda.ul9uLJUM), EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.l844Z, ADIKda.l844Z), EffectDef_p54LN8d.vnhhF08tq(i8Qnh9ik.UgSSdblux, ADIKda.UgSSdblux), linkedHashMap6, isrlw8zyg, linkedHashMap7);
                            fHqyRIS fhqyris9 = !fhqyris8.whjgU() ? fhqyris8 : null;
                            float f5 = 0.001f;
                            LQieKsISC lQieKsISC2 = LQieKsISC.ADIKda;
                            if (fhqyris9 != null) {
                                Map map = (Map) f6rOkeW.QVd7WzeM.get(str4);
                                if (map == null) {
                                    map = lQieKsISC2;
                                }
                                Map map2 = fhqyris9.ADIKda;
                                if (!map.isEmpty()) {
                                    Set keySet = map2.keySet();
                                    if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                                        Iterator it5 = keySet.iterator();
                                        while (it5.hasNext()) {
                                            if (map.containsKey((String) it5.next())) {
                                                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                                for (Map.Entry entry4 : map2.entrySet()) {
                                                    String str8 = (String) entry4.getKey();
                                                    float floatValue5 = ((Number) entry4.getValue()).floatValue();
                                                    Float f6 = (Float) map.get(str8);
                                                    float floatValue6 = floatValue5 - (f6 != null ? f6.floatValue() : 0.0f);
                                                    if (Math.abs(floatValue6) >= 0.001f) {
                                                        linkedHashMap8.put(str8, Float.valueOf(floatValue6));
                                                    }
                                                }
                                                fhqyris9 = fHqyRIS.f6rOkeW(fhqyris9, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, linkedHashMap8, 255);
                                            }
                                        }
                                    }
                                }
                            } else {
                                fhqyris9 = null;
                            }
                            if (f3 != TimelineKeyframeEngine.ezDzCv6) {
                                if (fhqyris9 == null) {
                                    fhqyris9 = new fHqyRIS(511);
                                }
                                fhqyris9 = fHqyRIS.f6rOkeW(fhqyris9, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fhqyris9.UgSSdblux + f3, null, null, null, 479);
                            }
                            Set set2 = (Set) f6rOkeW.AAWjF6fH.get(str4);
                            int i3 = 16;
                            int i4 = 10;
                            if (set2 == null) {
                                arrayList = isrlw8zyg2;
                            } else {
                                List QVd7WzeM = wcEWMG.ul9uLJUM().QVd7WzeM(str4);
                                arrayList = new ArrayList();
                                int i5 = 0;
                                for (Object obj6 : QVd7WzeM) {
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    float UI_f7 = f5;
                                    HyAptSK hyAptSK2 = (HyAptSK) obj6;
                                    if (set2.contains(hyAptSK2.f6rOkeW) || (UgSSdblux = hyAptSK2.UgSSdblux()) == null) {
                                        fhqyris = fhqyris9;
                                        lQieKsISC = lQieKsISC2;
                                        set = set2;
                                        str = str4;
                                    } else {
                                        List<uPO8W> list3 = UgSSdblux.ul9uLJUM;
                                        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list3, i4));
                                        if (ABtCvv < i3) {
                                            ABtCvv = i3;
                                        }
                                        LinkedHashMap linkedHashMap9 = new LinkedHashMap(ABtCvv);
                                        for (uPO8W upo8w : list3) {
                                            String str9 = str4;
                                            linkedHashMap9.put(upo8w.f6rOkeW, Float.valueOf(Timeline_t78RT.rGxYDgGQl(wcEWMG.ul9uLJUM(), str9, hyAptSK2.f6rOkeW, upo8w, f6rOkeW.l844Z, wcEWMG.ezDzCv6())));
                                            str4 = str9;
                                            fhqyris9 = fhqyris9;
                                            lQieKsISC2 = lQieKsISC2;
                                            set2 = set2;
                                        }
                                        fhqyris = fhqyris9;
                                        lQieKsISC = lQieKsISC2;
                                        set = set2;
                                        str = str4;
                                        String str10 = hyAptSK2.f6rOkeW;
                                        List list4 = EffectDef_X5eGk7w.f6rOkeW;
                                        ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                                        if (whjgU == null || !whjgU.ul9uLJUM() || whjgU.qLct9R1Ik == rNQUL1DZ.CONTROL) {
                                            hSgPIZmO = null;
                                        } else {
                                            LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                                            List list5 = whjgU.ul9uLJUM;
                                            Iterator it6 = list5.iterator();
                                            while (it6.hasNext()) {
                                                List list6 = list5;
                                                uPO8W upo8w2 = (uPO8W) it6.next();
                                                Iterator it7 = it6;
                                                String str11 = upo8w2.f6rOkeW;
                                                Float f8 = (Float) linkedHashMap9.get(str11);
                                                if (f8 != null) {
                                                    floatValue = f8.floatValue();
                                                    linkedHashMap2 = linkedHashMap9;
                                                } else {
                                                    linkedHashMap2 = linkedHashMap9;
                                                    Float f6rOkeW4 = hyAptSK2.f6rOkeW(upo8w2.f6rOkeW);
                                                    floatValue = f6rOkeW4 != null ? f6rOkeW4.floatValue() : upo8w2.ezDzCv6;
                                                }
                                                linkedHashMap10.put(str11, Float.valueOf(floatValue));
                                                it6 = it7;
                                                list5 = list6;
                                                linkedHashMap9 = linkedHashMap2;
                                            }
                                            List list7 = list5;
                                            DataModel_yluye yluyeVar9 = (DataModel_yluye) DQkBm45Q.f6rOkeW.get(whjgU.f6rOkeW);
                                            if (yluyeVar9 == null) {
                                                hyAptSK = hyAptSK2;
                                            } else {
                                                String str12 = (String) yluyeVar9.ADIKda;
                                                float floatValue7 = ((Number) yluyeVar9.AAWjF6fH).floatValue();
                                                Iterator it8 = list7.iterator();
                                                while (true) {
                                                    if (!it8.hasNext()) {
                                                        hyAptSK = hyAptSK2;
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = it8.next();
                                                    hyAptSK = hyAptSK2;
                                                    if (EffectDef_kpF3wsvz.efpUr(((uPO8W) obj2).f6rOkeW, str12)) {
                                                        break;
                                                    }
                                                    hyAptSK2 = hyAptSK;
                                                }
                                                uPO8W upo8w3 = (uPO8W) obj2;
                                                if (upo8w3 != null) {
                                                    float Ads_f9 = upo8w3.l844Z;
                                                    float f10 = upo8w3.ul9uLJUM;
                                                    linkedHashMap = linkedHashMap10;
                                                    if (upo8w3.HFMOOd6dn == wecL2D87.SCALAR && !upo8w3.QVd7WzeM && floatValue7 >= Math.min(f10, Ads_f9) && floatValue7 <= Math.max(f10, Ads_f9)) {
                                                        yluyeVar4 = new DataModel_yluye(str12, Float.valueOf(floatValue7));
                                                        if (yluyeVar4 == null) {
                                                            HyAptSK whjgU2 = HyAptSK.whjgU(hyAptSK, null, false, linkedHashMap, null, null, 55);
                                                            str10.getClass();
                                                            hSgPIZmO = new HSgPIZmO(whjgU2, v9PYFr2V.rj2oTU(str10.concat("/$on#"), 1.0f));
                                                        } else {
                                                            LinkedHashMap linkedHashMap11 = linkedHashMap;
                                                            String str13 = (String) yluyeVar4.ADIKda;
                                                            float floatValue8 = ((Number) yluyeVar4.AAWjF6fH).floatValue();
                                                            Float f11 = (Float) linkedHashMap11.get(str13);
                                                            float floatValue9 = f11 != null ? f11.floatValue() : floatValue8;
                                                            linkedHashMap11.put(str13, Float.valueOf(floatValue8));
                                                            float f12 = floatValue9 - floatValue8;
                                                            if (Math.abs(f12) < UI_f7) {
                                                                rj2oTU = lQieKsISC;
                                                            } else {
                                                                str10.getClass();
                                                                str13.getClass();
                                                                rj2oTU = v9PYFr2V.rj2oTU(str10 + "/" + str13, f12);
                                                            }
                                                            hSgPIZmO = new HSgPIZmO(HyAptSK.whjgU(hyAptSK, null, false, linkedHashMap11, null, null, 55), rj2oTU);
                                                        }
                                                    }
                                                    yluyeVar4 = null;
                                                    if (yluyeVar4 == null) {
                                                    }
                                                }
                                            }
                                            linkedHashMap = linkedHashMap10;
                                            yluyeVar4 = null;
                                            if (yluyeVar4 == null) {
                                            }
                                        }
                                        if (hSgPIZmO != null) {
                                            arrayList.add(new DataModel_yluye(Integer.valueOf(i5), hSgPIZmO));
                                        }
                                    }
                                    str4 = str;
                                    i5 = i6;
                                    f5 = UI_f7;
                                    fhqyris9 = fhqyris;
                                    lQieKsISC2 = lQieKsISC;
                                    set2 = set;
                                    i3 = 16;
                                    i4 = 10;
                                }
                            }
                            fHqyRIS fhqyris10 = fhqyris9;
                            String str14 = str4;
                            if (!arrayList.isEmpty()) {
                                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                                for (DataModel_yluye yluyeVar10 : arrayList) {
                                    arrayList3.add(new DataModel_yluye(Integer.valueOf(((Number) yluyeVar10.ADIKda).intValue()), ((HSgPIZmO) yluyeVar10.AAWjF6fH).f6rOkeW));
                                }
                                linkedHashMap5.put(str14, arrayList3);
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it9 = arrayList.iterator();
                                while (it9.hasNext()) {
                                    kD6XDyk.rinpGNjq6(((HSgPIZmO) ((DataModel_yluye) it9.next()).AAWjF6fH).whjgU.entrySet(), arrayList4);
                                }
                                int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList4, 10));
                                LinkedHashMap linkedHashMap12 = new LinkedHashMap(ABtCvv2 < 16 ? 16 : ABtCvv2);
                                int size3 = arrayList4.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj7 = arrayList4.get(i7);
                                    i7++;
                                    Map.Entry entry5 = (Map.Entry) obj7;
                                    linkedHashMap12.put(entry5.getKey(), entry5.getValue());
                                }
                                if (!linkedHashMap12.isEmpty()) {
                                    fHqyRIS fhqyris11 = fhqyris10 == null ? new fHqyRIS(511) : fhqyris10;
                                    fhqyris2 = fHqyRIS.f6rOkeW(fhqyris11, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, P70L5.QsFrG(fhqyris11.ADIKda, linkedHashMap12), 255);
                                    if (fhqyris2 != null) {
                                        boolean LjzdkTaiR = PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "position");
                                        if ((LjzdkTaiR || PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "xPosition")) && fhqyris2.f6rOkeW != TimelineKeyframeEngine.ezDzCv6) {
                                            fhqyris2 = fHqyRIS.f6rOkeW(fhqyris2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 510);
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if ((LjzdkTaiR || PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "yPosition")) && fhqyris2.whjgU != TimelineKeyframeEngine.ezDzCv6) {
                                            fhqyris2 = fHqyRIS.f6rOkeW(fhqyris2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 509);
                                            z2 = true;
                                        }
                                        if (!PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "scale") || (fhqyris2.ul9uLJUM == TimelineKeyframeEngine.ezDzCv6 && fhqyris2.l844Z == TimelineKeyframeEngine.ezDzCv6)) {
                                            fhqyris3 = fhqyris2;
                                        } else {
                                            fhqyris3 = fHqyRIS.f6rOkeW(fhqyris2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 487);
                                            z2 = true;
                                        }
                                        if (!PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "rotation") || fhqyris3.ezDzCv6 == TimelineKeyframeEngine.ezDzCv6) {
                                            fhqyris4 = fhqyris3;
                                        } else {
                                            fhqyris4 = fHqyRIS.f6rOkeW(fhqyris3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 507);
                                            z2 = true;
                                        }
                                        if (!PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "opacity") || fhqyris4.UgSSdblux == TimelineKeyframeEngine.ezDzCv6) {
                                            fhqyris5 = fhqyris4;
                                        } else {
                                            fhqyris5 = fHqyRIS.f6rOkeW(fhqyris4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 479);
                                            z2 = true;
                                        }
                                        Map map3 = fhqyris5.HFMOOd6dn;
                                        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                                        for (Map.Entry entry6 : map3.entrySet()) {
                                            String str15 = (String) entry6.getKey();
                                            if (PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, x81uH1X.ETXmI(str15, "pin:", str15, ":pos"))) {
                                                fhqyris7 = fhqyris5;
                                            } else {
                                                StringBuilder sb = new StringBuilder("pin:");
                                                sb.append(str15);
                                                fhqyris7 = fhqyris5;
                                                sb.append(":pos.x");
                                                if (!PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, sb.toString())) {
                                                    if (!PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, "pin:" + str15 + ":pos.y")) {
                                                        z5 = false;
                                                        if (z5) {
                                                            z2 = true;
                                                        }
                                                        if (z5) {
                                                            linkedHashMap13.put(entry6.getKey(), entry6.getValue());
                                                        }
                                                        fhqyris5 = fhqyris7;
                                                    }
                                                }
                                            }
                                            z5 = true;
                                            if (z5) {
                                            }
                                            if (z5) {
                                            }
                                            fhqyris5 = fhqyris7;
                                        }
                                        fHqyRIS fhqyris12 = fhqyris5;
                                        fHqyRIS f6rOkeW5 = linkedHashMap13.size() != map3.size() ? fHqyRIS.f6rOkeW(fhqyris12, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, linkedHashMap13, null, null, 447) : fhqyris12;
                                        Map map4 = f6rOkeW5.ADIKda;
                                        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                                        for (Map.Entry entry7 : map4.entrySet()) {
                                            BeJiz NypfFTf = Timeline_t78RT.NypfFTf((String) entry7.getKey());
                                            if (NypfFTf == null) {
                                                fhqyris6 = f6rOkeW5;
                                            } else {
                                                String str16 = NypfFTf.whjgU;
                                                if (str16.equals("$on")) {
                                                    fhqyris6 = f6rOkeW5;
                                                } else {
                                                    fhqyris6 = f6rOkeW5;
                                                    if (PoseTrack_RG1xsfDXV.LjzdkTaiR(wcEWMG, str14, H6OWkXZ5h.rj2oTU("fx:", NypfFTf.f6rOkeW, ":", str16))) {
                                                        z3 = true;
                                                        if (z3) {
                                                            z2 = true;
                                                        }
                                                        if (z3) {
                                                            Ads_z4 = false;
                                                            if (!Ads_z4) {
                                                                linkedHashMap14.put(entry7.getKey(), entry7.getValue());
                                                            }
                                                            f6rOkeW5 = fhqyris6;
                                                        }
                                                    }
                                                }
                                                z3 = false;
                                                if (z3) {
                                                }
                                                if (z3) {
                                                }
                                            }
                                            Ads_z4 = true;
                                            if (!Ads_z4) {
                                            }
                                            f6rOkeW5 = fhqyris6;
                                        }
                                        fHqyRIS fhqyris13 = f6rOkeW5;
                                        fHqyRIS f6rOkeW6 = linkedHashMap14.size() != map4.size() ? fHqyRIS.f6rOkeW(fhqyris13, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, linkedHashMap14, 255) : fhqyris13;
                                        if (f6rOkeW6.whjgU()) {
                                            f6rOkeW6 = null;
                                        }
                                        z6 = z2 ? true : Ads_z;
                                        if (f6rOkeW6 != null) {
                                            linkedHashMap4.put(str14, f6rOkeW6);
                                        }
                                        clntcv2m2 = clntcv2m;
                                        it = it2;
                                        ezDzCv6 = fgwhn;
                                        j2 = j;
                                        UgSSdblux2 = qoGMi;
                                        yluyeVar = yluyeVar3;
                                        obj3 = obj;
                                    }
                                }
                            }
                            fhqyris2 = fhqyris10;
                            if (fhqyris2 != null) {
                            }
                        }
                        z6 = Ads_z;
                        clntcv2m2 = clntcv2m;
                        it = it2;
                        ezDzCv6 = fgwhn;
                        j2 = j;
                        UgSSdblux2 = qoGMi;
                        yluyeVar = yluyeVar3;
                        obj3 = obj;
                    } else {
                        clnTCv2M clntcv2m3 = clntcv2m2;
                        DataModel_yluye yluyeVar11 = yluyeVar;
                        fGWhN fgwhn2 = ezDzCv6;
                        Object obj8 = obj3;
                        boolean z7 = z6;
                        Set<String> keySet2 = linkedHashMap4.keySet();
                        keySet2.getClass();
                        ArrayList arrayList5 = new ArrayList();
                        for (String str17 : keySet2) {
                            wrznDVW wrzndvw6 = (wrznDVW) linkedHashMap3.get(str17);
                            if (wrzndvw6 != null && (sv0x9q = wrzndvw6.rj2oTU) != null) {
                                sV0X9q sv0x9q2 = !((fHqyRIS) P70L5.EdgpIq(str17, linkedHashMap4)).pCMOplmOO.isEmpty() ? sv0x9q : null;
                                if (sv0x9q2 != null) {
                                    yluyeVar2 = new DataModel_yluye(str17, sV0X9q.f6rOkeW(sv0x9q2, false, 0, 0, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, isrlw8zyg2, 255));
                                    if (yluyeVar2 == null) {
                                        arrayList5.add(yluyeVar2);
                                    }
                                }
                            }
                            yluyeVar2 = null;
                            if (yluyeVar2 == null) {
                            }
                        }
                        Map M2b6zB = P70L5.M2b6zB(arrayList5);
                        gkvO8DQb.ul9uLJUM(null);
                        wcEWMG.l844Z(obj8);
                        wcEWMG.HFMOOd6dn(f6rOkeW.HFMOOd6dn);
                        if (linkedHashMap4.isEmpty() && linkedHashMap5.isEmpty()) {
                            wcEWMG.pCMOplmOO(z7 ? clntcv2m3.fTW8PVxf() : clntcv2m3.l8D8scy7d(), z7);
                        } else {
                            for (Map.Entry entry8 : linkedHashMap5.entrySet()) {
                                String str18 = (String) entry8.getKey();
                                for (DataModel_yluye yluyeVar12 : BVWVeKmIb.pKfbhz1((List) entry8.getValue(), new sYPHYbc(12))) {
                                    int intValue = ((Number) yluyeVar12.ADIKda).intValue();
                                    HyAptSK hyAptSK3 = (HyAptSK) yluyeVar12.AAWjF6fH;
                                    str18.getClass();
                                    hyAptSK3.getClass();
                                    wcEWMG.rGxYDgGQl.whjgU(str18, hyAptSK3, intValue);
                                }
                            }
                            for (Map.Entry entry9 : linkedHashMap4.entrySet()) {
                                String str19 = (String) entry9.getKey();
                                wcEWMG.AAWjF6fH(str19, new Graphics_In05yeQw(M2b6zB, str19, fgwhn2, f6rOkeW, yluyeVar11, (fHqyRIS) entry9.getValue(), 13));
                            }
                            wcEWMG.whjgU(obj8);
                            if (z7) {
                                QEqajtNvz = clntcv2m3.fTW8PVxf();
                            } else {
                                Set keySet3 = linkedHashMap4.keySet();
                                keySet3.getClass();
                                Set keySet4 = linkedHashMap5.keySet();
                                keySet4.getClass();
                                QEqajtNvz = clntcv2m3.QEqajtNvz(MediaCodec_L8WylxF6.AAWjF6fH(keySet3, keySet4).size());
                            }
                            wcEWMG.pCMOplmOO(QEqajtNvz, z7);
                        }
                    }
                }
            }
        }
        return RHta768t.f6rOkeW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        vga4y9f vga4y9fVar;
        Timeline_xsf5Ve8AE LyrUgTu;
        Object obj;
        int i3 = this.ADIKda;
        float f = 1.0f;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        int i4 = 3;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.AAWjF6fH;
        switch (i3) {
            case 0:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((EZ7ef) obj4).ul9uLJUM.invoke((String) obj3);
                break;
            case 1:
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj4, null, null, new FIMN2b8H((clnTCv2M) obj3, (RbHtkTk) obj2, r10, 1), 3);
                break;
            case 2:
                ObpsH obpsH = (ObpsH) obj4;
                Context context = (Context) obj3;
                wJmQWKH wjmqwkh = (wJmQWKH) obj2;
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                boolean contains = b1iij9XcL.f6rOkeW.contains(obpsH.f6rOkeW);
                if (contains) {
                    i2 = GLRender_lIOc7qPJY.u7AVZt5(context, GLRender_lIOc7qPJY.JDp16(obpsH));
                } else if (!wjmqwkh.ezDzCv6) {
                    String JDp16 = GLRender_lIOc7qPJY.JDp16(obpsH);
                    HashMap hashMap = GLRender_lIOc7qPJY.wDcZsq;
                    Integer num = (Integer) hashMap.get(JDp16);
                    if (num == null) {
                        ?? ADIKda = GLRender_lIOc7qPJY.ADIKda(context, JDp16);
                        if (ADIKda == null) {
                            r10 = JDp16.equals("thumbnails/sample.jpg") ? null : GLRender_lIOc7qPJY.ADIKda(context, "thumbnails/sample.jpg");
                            ADIKda = r10 == null ? GLRender_lIOc7qPJY.nccOKIk2y() : r10;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
                        createBitmap.getClass();
                        Canvas canvas = new Canvas(createBitmap);
                        RectF rectF = new RectF(25.6f, 94.72f, 230.4f, 161.28f);
                        float width = rectF.width() / ADIKda.getWidth();
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(ADIKda, tileMode, tileMode);
                        Matrix matrix = new Matrix();
                        matrix.postScale(width, width);
                        matrix.postTranslate(rectF.left, rectF.centerY() - ((ADIKda.getHeight() * width) / 2.0f));
                        bitmapShader.setLocalMatrix(matrix);
                        Paint paint = new Paint(3);
                        paint.setShader(bitmapShader);
                        canvas.drawRoundRect(rectF, 12.8f, 12.8f, paint);
                        ADIKda.recycle();
                        Paint paint2 = new Paint(1);
                        paint2.setColor(-1);
                        paint2.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                        paint2.setTextAlign(Paint.Align.CENTER);
                        paint2.setTextSize(rectF.height() * 0.58f);
                        paint2.setShadowLayer(rectF.height() * 0.14f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Color.argb(170, 0, 0, 0));
                        float width2 = rectF.width() * 0.78f;
                        float measureText = paint2.measureText("Keyflow");
                        if (measureText > width2) {
                            paint2.setTextSize((width2 / measureText) * paint2.getTextSize());
                        }
                        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                        canvas.drawText("Keyflow", rectF.centerX(), rectF.centerY() - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
                        Matrix matrix2 = new Matrix();
                        matrix2.postScale(1.0f, -1.0f, 128.0f, 128.0f);
                        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, 256, 256, matrix2, false);
                        createBitmap2.getClass();
                        int rj2oTU = GLRender_lIOc7qPJY.rj2oTU();
                        GLRender_lIOc7qPJY.rDKpR1.getClass();
                        GLES20.glBindTexture(3553, rj2oTU);
                        GLRender_lIOc7qPJY.JDp16.getClass();
                        i = 0;
                        GLUtils.texImage2D(3553, 0, createBitmap2, 0);
                        createBitmap2.recycle();
                        createBitmap.recycle();
                        hashMap.put(JDp16, Integer.valueOf(rj2oTU));
                        i2 = rj2oTU;
                        LinkedHashMap HFMOOd6dn = obpsH.HFMOOd6dn();
                        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(i, wjmqwkh.f6rOkeW);
                        arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                        it = rinpGNjq6.iterator();
                        while (true) {
                            vga4y9fVar = (vga4y9f) it;
                            if (vga4y9fVar.QVd7WzeM) {
                                break;
                            } else {
                                int nextInt = vga4y9fVar.nextInt();
                                GLRender_iAknp iaknp = GLRender_lIOc7qPJY.rDKpR1;
                                GLRender_iAknp.ul9uLJUM(iaknp, GLRender_lIOc7qPJY.pCMOplmOO);
                                GLRender_iAknp.wZgCypW(iaknp, GLRender_lIOc7qPJY.ADIKda);
                                iaknp.getClass();
                                GLES20.glViewport(0, 0, 256, 256);
                                float f3 = nextInt / (wjmqwkh.f6rOkeW - 1);
                                LinkedHashMap QsFrG = P70L5.QsFrG(HFMOOd6dn, (Map) ((dLG4I) wjmqwkh.l844Z).invoke(Float.valueOf(f3)));
                                Integer valueOf = Integer.valueOf(i2);
                                TOx3m tOx3m = contains ? GLRender_lIOc7qPJY.ul9uLJUM : wjmqwkh.ezDzCv6 ? GLRender_lIOc7qPJY.ezDzCv6 : GLRender_lIOc7qPJY.UgSSdblux;
                                Float f4 = (Float) wjmqwkh.ul9uLJUM;
                                Context context2 = context;
                                ObpsH obpsH2 = obpsH;
                                GLRender_lIOc7qPJY.QVd7WzeM(context2, obpsH2, QsFrG, valueOf, tOx3m, f4 != null ? f4.floatValue() * f3 : 0.25f);
                                arrayList.add(GLRender_lIOc7qPJY.efpUr());
                                context = context2;
                                obpsH = obpsH2;
                            }
                        }
                    } else {
                        i2 = num.intValue();
                    }
                } else {
                    i2 = GLRender_lIOc7qPJY.VqSO4Lt(context, GLRender_lIOc7qPJY.JDp16(obpsH));
                }
                i = 0;
                LinkedHashMap HFMOOd6dn2 = obpsH.HFMOOd6dn();
                yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(i, wjmqwkh.f6rOkeW);
                arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                it = rinpGNjq62.iterator();
                while (true) {
                    vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                    }
                    GLRender_lIOc7qPJY.QVd7WzeM(context2, obpsH2, QsFrG, valueOf, tOx3m, f4 != null ? f4.floatValue() * f3 : 0.25f);
                    arrayList.add(GLRender_lIOc7qPJY.efpUr());
                    context = context2;
                    obpsH = obpsH2;
                }
            case 3:
                Context context3 = (Context) obj4;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj3;
                if (EffectDef_mkhcLAB.u7AVZt5((de0C1i) obj2)) {
                    Timeline_lEaEuxc.IexGxNR(context3);
                    break;
                } else {
                    oeH2scV0n.f6rOkeW();
                    break;
                }
            case 4:
                ((dLG4I) obj4).invoke((x1tKun) obj3);
                ((bcOBOeMNL) obj2).setValue(null);
                break;
            case 5:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((bfH7b6) obj4).rGxYDgGQl(((u6rhnCywH) obj3).f6rOkeW, null);
                break;
            case 6:
                ((bfH7b6) obj4).IexGxNR(((q6SFg92) obj3).f6rOkeW, true, new PoseTrack_XWtVkYo(4, (itPK1) obj2));
                break;
            case 7:
                ((bfH7b6) obj4).IexGxNR(((q6SFg92) obj3).f6rOkeW, true, new PoseTrack_XWtVkYo(i4, (ExaRCm) obj2));
                break;
            case 8:
                ((bfH7b6) obj4).IexGxNR(((q6SFg92) obj3).f6rOkeW, true, new kBLQA7O(((u6rhnCywH) obj2).f6rOkeW, 25));
                break;
            case 9:
                bfH7b6 bfh7b6 = (bfH7b6) obj4;
                clnTCv2M clntcv2m = (clnTCv2M) obj3;
                List list = (List) obj2;
                int size = list.size() + 1;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((q6SFg92) it2.next()).whjgU);
                }
                while (BVWVeKmIb.veVFw0SX(arrayList2).contains(clntcv2m.EV0CO(size))) {
                    size++;
                }
                String EV0CO = clntcv2m.EV0CO(size);
                RVPYx rVPYx = bfh7b6.whjgU;
                ib3rYY LjzdkTaiR = bfh7b6.LjzdkTaiR();
                if (LjzdkTaiR != null) {
                    List list2 = LjzdkTaiR.ADIKda;
                    List list3 = LjzdkTaiR.pCMOplmOO;
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((u6rhnCywH) it3.next()).f6rOkeW);
                    }
                    Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList3);
                    DataModel_ku1nCC8J ku1ncc8j = bfh7b6.ADIKda;
                    ?? arrayList4 = new ArrayList();
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (!l3yuamda6.hasNext()) {
                            iSrlW8ZYG isrlw8zyg2 = arrayList4.size() >= 2 ? arrayList4 : null;
                            iSrlW8ZYG isrlw8zyg3 = isrlw8zyg2 == null ? isrlw8zyg : isrlw8zyg2;
                            String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
                            q6SFg92 q6sfg92 = new q6SFg92(UhKhm3qDn, EV0CO, true, isrlw8zyg3, 0.8f, 20.0f, 0.5f, 1.5f, TimelineKeyframeEngine.ezDzCv6, list2.size() * 7, true, vuVu21O4x.WAVE, 45.0f, 40.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
                            rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, null, BVWVeKmIb.Iae6nVod2(list2, q6sfg92), 255));
                            bfh7b6.O6GpiiET.setValue(UhKhm3qDn);
                            rVPYx.whjgU(UgSSdblux);
                            break;
                        } else {
                            Object next = l3yuamda6.next();
                            if (veVFw0SX.contains((String) next)) {
                                arrayList4.add(next);
                            }
                        }
                    }
                }
                break;
            case 10:
                ((bfH7b6) obj4).IexGxNR(((q6SFg92) obj3).f6rOkeW, true, new PoseTrack_XWtVkYo(5, (vuVu21O4x) obj2));
                break;
            case 11:
                String str = (String) obj2;
                Object property = ScriptableObject.getProperty((PtqBrJ) obj4, (String) obj3);
                Scriptable scriptable = property instanceof Scriptable ? (Scriptable) property : null;
                if (scriptable != null) {
                    break;
                }
                break;
            case 12:
                GkvO8DQb gkvO8DQb = (GkvO8DQb) obj3;
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((WcEWMG) obj4).getClass();
                gkvO8DQb.getClass();
                vGids f6rOkeW = gkvO8DQb.f6rOkeW();
                if (f6rOkeW != null) {
                    f6rOkeW.ETXmI.setValue(null);
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                UkuYJhI ukuYJhI = (UkuYJhI) obj4;
                dLG4I dlg4i = (dLG4I) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                boolean f6rOkeW2 = ukuYJhI.f6rOkeW();
                oppTp4jub opptp4jub = ukuYJhI.f6rOkeW;
                if (f6rOkeW2) {
                    bcoboemnl.setValue(((Set) bcoboemnl.getValue()).contains(opptp4jub) ? MediaCodec_L8WylxF6.UgSSdblux((Set) bcoboemnl.getValue(), opptp4jub) : MediaCodec_L8WylxF6.QVd7WzeM((Set) bcoboemnl.getValue(), opptp4jub));
                    break;
                } else {
                    String str2 = ukuYJhI.whjgU;
                    if (str2 == null) {
                        str2 = "";
                    }
                    dlg4i.invoke(str2);
                    break;
                }
            case 15:
                rE0U8N re0u8n = (rE0U8N) obj4;
                PoseTrack_RG1xsfDXV.AAWjF6fH(re0u8n, (eCWVYlLI) obj3);
                PoseTrack_RG1xsfDXV.ETXmI(re0u8n, (float[]) obj2);
                rE0U8N.UgSSdblux(re0u8n, "checkError", null, null, 6);
                break;
            case 16:
                yVa0xUh yva0xuh = (yVa0xUh) obj4;
                Context context4 = (Context) obj2;
                if (yva0xuh != ((yVa0xUh) obj3)) {
                    context4.getClass();
                    EffectDef_merbN6e.udFZ2CUi(context4, "keyflow_settings").wZgCypW("ui_scale", yva0xuh.ADIKda);
                    EffectDef_s4NUsDJA4.whjgU = true;
                    Activity pCMOplmOO = EffectDef_bapWYK.pCMOplmOO(context4);
                    if (pCMOplmOO != null) {
                        pCMOplmOO.recreate();
                        break;
                    }
                }
                break;
            case 17:
                String str3 = (String) obj3;
                String EEWyZ1C = ((clnTCv2M) obj2).EEWyZ1C();
                str3.getClass();
                EEWyZ1C.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.SUBJECT", EEWyZ1C);
                intent.putExtra("android.intent.extra.TEXT", str3);
                Intent createChooser = Intent.createChooser(intent, EEWyZ1C);
                createChooser.getClass();
                ((Context) obj4).startActivity(createChooser);
                break;
            case 18:
                pbcfT pbcft = (pbcfT) obj4;
                dLG4I dlg4i2 = (dLG4I) obj2;
                if (pbcft != ((pbcfT) obj3)) {
                    dlg4i2.invoke(pbcft);
                    break;
                }
                break;
            case 19:
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj4;
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj3;
                WelpCxzvB welpCxzvB = (WelpCxzvB) obj2;
                List list4 = PoseTrack_wQ9Vct4zY.f6rOkeW;
                xsf5ve8ae.getClass();
                OfhZnUJa ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
                boolean Ads_z = (!ofhZnUJa.f6rOkeW.isEmpty() || ofhZnUJa.l844Z || ofhZnUJa.ETXmI) ? false : true;
                Timeline_xsf5Ve8AE pCMOplmOO2 = xsf5ve8ae.pCMOplmOO(welpCxzvB, true);
                if (Ads_z && !pCMOplmOO2.HFMOOd6dn.l844Z && (LyrUgTu = EffectDef_t4HKSl2w.LyrUgTu(pCMOplmOO2, w2wd8d.RANGE)) != null) {
                    pCMOplmOO2 = LyrUgTu;
                }
                hZG6iE9.invoke(pCMOplmOO2, PoseTrack_wQ9Vct4zY.ETXmI(welpCxzvB));
                break;
            case 20:
                dLG4I dlg4i3 = (dLG4I) obj4;
                Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj3;
                boolean z2 = ((OfhZnUJa) obj2).whjgU;
                boolean z3 = !z2;
                List list5 = PoseTrack_wQ9Vct4zY.f6rOkeW;
                xsf5ve8ae2.getClass();
                if (z2) {
                    List<ixQaRVkBD> w1oFEcp8 = oq9Xze3p.w1oFEcp8(ixQaRVkBD.FROM_ROT_X, ixQaRVkBD.FROM_ROT_Y, ixQaRVkBD.POS_Z);
                    String str4 = xsf5ve8ae2.f6rOkeW;
                    dsyn3n dsyn3nVar = dsyn3n.PER_CHARACTER;
                    zGxO7C zgxo7c = zGxO7C.EVO;
                    IjaeLF ijaeLF = IjaeLF.BEFORE_AND_AFTER;
                    U3IbN2i u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                    shc8cS shc8cs = shc8cS.PERCENTAGE;
                    YUcJTl yUcJTl = YUcJTl.CHARACTERS;
                    uWIsa4O uwisa4o = uWIsa4O.ADD;
                    QnTFb4O qnTFb4O = QnTFb4O.SQUARE;
                    uWIsa4O uwisa4o2 = uWIsa4O.INTERSECT;
                    ijaeLF.getClass();
                    u3IbN2i.getClass();
                    shc8cs.getClass();
                    yUcJTl.getClass();
                    uwisa4o.getClass();
                    qnTFb4O.getClass();
                    uwisa4o2.getClass();
                    iSrlW8ZYG isrlw8zyg4 = isrlw8zyg;
                    oq9Xze3p.w1oFEcp8(new All7tMVsF(0L, f2), new All7tMVsF(1000L, f));
                    str4.getClass();
                    dsyn3nVar.getClass();
                    zgxo7c.getClass();
                    for (ixQaRVkBD ixqarvkbd : w1oFEcp8) {
                        iSrlW8ZYG isrlw8zyg5 = isrlw8zyg4;
                        Timeline_xsf5Ve8AE AAWjF6fH = xsf5ve8ae2.AAWjF6fH(ixqarvkbd, isrlw8zyg5);
                        float f5 = 100.0f;
                        switch (Av2RVuWm.f6rOkeW[ixqarvkbd.ordinal()]) {
                            case 1:
                            case 3:
                            case 7:
                            case 8:
                                break;
                            case 2:
                                f5 = 80.0f;
                                continue;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 18:
                                break;
                            case 17:
                                f5 = 2.0f;
                                continue;
                            default:
                                Float whjgU = ixqarvkbd.whjgU();
                                if (whjgU != null) {
                                    f5 = whjgU.floatValue();
                                    break;
                                }
                                break;
                        }
                        f5 = 0.0f;
                        xsf5ve8ae2 = AAWjF6fH.ADIKda(ixqarvkbd, f5);
                        isrlw8zyg4 = isrlw8zyg5;
                    }
                }
                dlg4i3.invoke(Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae2, null, null, null, false, false, OfhZnUJa.f6rOkeW(xsf5ve8ae2.HFMOOd6dn, null, z3, null, null, false, null, null, null, null, false, null, false, null, null, false, null, null, 131069), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535));
                break;
            case 21:
                HZG6iE9 hZG6iE92 = (HZG6iE9) obj2;
                Timeline_xsf5Ve8AE LyrUgTu2 = EffectDef_t4HKSl2w.LyrUgTu((Timeline_xsf5Ve8AE) obj4, (w2wd8d) obj3);
                if (LyrUgTu2 != null) {
                    hZG6iE92.invoke(LyrUgTu2, EffectDef_t4HKSl2w.l844Z((String) BVWVeKmIb.Kw4VCW3(LyrUgTu2.HFMOOd6dn.ezDzCv6())));
                    break;
                }
                break;
            case 22:
                dLG4I dlg4i4 = (dLG4I) obj4;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj3;
                if (dlg4i4 != null) {
                    dlg4i4.invoke(FrFCZD.KGq6Kc274((String) bcoboemnl2.getValue()).toString());
                }
                bcoboemnl3.setValue(Boolean.FALSE);
                break;
            case 23:
                ((bcOBOeMNL) obj2).setValue(((Timeline_xsf5Ve8AE) obj4).whjgU);
                ((bcOBOeMNL) obj3).setValue(Boolean.TRUE);
                break;
            case 24:
                ((bcOBOeMNL) obj2).setValue(null);
                ((dLG4I) obj4).invoke((s1O9w6Ua) obj3);
                break;
            case 25:
                ((bcOBOeMNL) obj2).setValue(null);
                ((dLG4I) obj4).invoke((w0ntNMG) obj3);
                break;
            default:
                AdiWBdA adiWBdA = (AdiWBdA) obj4;
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                String str5 = ((wrznDVW) obj3).f6rOkeW;
                adiWBdA.getClass();
                str5.getClass();
                WcEWMG wcEWMG = adiWBdA.f6rOkeW;
                ListIterator listIterator2 = wcEWMG.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        obj = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str5)) {
                        }
                    } else {
                        obj = null;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj;
                if (wrzndvw != null && wrzndvw.rj2oTU != null) {
                    Object ADIKda2 = wcEWMG.ADIKda();
                    wcEWMG.AAWjF6fH(str5, new kyv9TVr(20));
                    wcEWMG.whjgU(ADIKda2);
                    adiWBdA.whjgU.HFMOOd6dn.setValue(null);
                    break;
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ GLRender_XMYt1(Object obj, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.ETXmI = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
    }
}
