package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.zip.ZipException;

/* loaded from: classes.dex */
public abstract class EffectDef_FnJjO {
    public static PKZt48 ADIKda;

    public static final DataModel_rDGEZzxE AAWjF6fH(int i) {
        return new DataModel_rDGEZzxE(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x01f2, code lost:
    
        if (r2 > yzolvGg(UI_r6)) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kzQZc ADIKda(List list, String str, String str2, boolean Ads_z, int i) {
        List list2;
        fGWhN ezDzCv6;
        List list3;
        float f;
        wrznDVW wrzndvw;
        Iterator it;
        int i2;
        float f2;
        float f3;
        Map map;
        fGWhN fgwhn;
        Iterator it2;
        int i3;
        boolean z2;
        fGWhN fgwhn2;
        int i4;
        int i5;
        FSKUaP fSKUaP;
        uY7F1 uy7f1;
        kQodHQ kqodhq;
        int i6;
        Iterator it3;
        List list4;
        uY7F1 uy7f12;
        uY7F1 uy7f13;
        int i7;
        Djsh1Uwy djsh1Uwy;
        wrznDVW wrzndvw2;
        String str3 = str2;
        list.getClass();
        str.getClass();
        str3.getClass();
        if (!list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                FibivntCh fibivntCh = ((wrznDVW) it4.next()).qLct9R1Ik;
                if (fibivntCh != null && (list2 = fibivntCh.f6rOkeW) != null && !list2.isEmpty()) {
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        if (O6GpiiET((kQodHQ) it5.next(), str3)) {
                            QoGMi qoGMi = new QoGMi(list);
                            wrznDVW wrzndvw3 = (wrznDVW) qoGMi.whjgU.get(str);
                            if (wrzndvw3 == null) {
                                return kzQZc.l844Z;
                            }
                            eCD0vO1o ecd0vo1o = wrzndvw3.VqSO4Lt;
                            if (ecd0vo1o == null || (ezDzCv6 = ecd0vo1o.ezDzCv6(str3)) == null) {
                                return kzQZc.l844Z;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it6 = list.iterator();
                            int Ads_i8 = 0;
                            int UI_i9 = 0;
                            while (it6.hasNext()) {
                                wrznDVW wrzndvw4 = (wrznDVW) it6.next();
                                FibivntCh fibivntCh2 = wrzndvw4.qLct9R1Ik;
                                sV0X9q sv0x9q = wrzndvw4.rj2oTU;
                                if (fibivntCh2 != null && ((list3 = fibivntCh2.f6rOkeW) == null || !list3.isEmpty())) {
                                    Iterator it7 = list3.iterator();
                                    while (true) {
                                        if (!it7.hasNext()) {
                                            break;
                                        }
                                        if (O6GpiiET((kQodHQ) it7.next(), str3)) {
                                            DataModel_yluye kYyJL6z = EffectDef_sTjtLM2WD.kYyJL6z(qoGMi, wrzndvw4, str3);
                                            if (EffectDef_kpF3wsvz.efpUr((kYyJL6z == null || (wrzndvw2 = (wrznDVW) kYyJL6z.ADIKda) == null) ? null : wrzndvw2.f6rOkeW, wrzndvw3.f6rOkeW)) {
                                                ib3rYY ib3ryy = wrzndvw4.K9OlLG;
                                                List list5 = ib3ryy != null ? ib3ryy.pCMOplmOO : null;
                                                if (list5 == null) {
                                                    list5 = iSrlW8ZYG.ADIKda;
                                                }
                                                ArrayList arrayList = new ArrayList();
                                                for (Object obj : list5) {
                                                    u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
                                                    QoGMi qoGMi2 = qoGMi;
                                                    if (u6rhncywh.pCMOplmOO && ((djsh1Uwy = u6rhncywh.ezDzCv6) == Djsh1Uwy.MOVE || djsh1Uwy == Djsh1Uwy.STIFF)) {
                                                        arrayList.add(obj);
                                                    }
                                                    qoGMi = qoGMi2;
                                                }
                                                QoGMi qoGMi3 = qoGMi;
                                                int i10 = 0;
                                                if (arrayList.isEmpty()) {
                                                    wrzndvw = wrzndvw3;
                                                    it = it6;
                                                    f = 2.0f;
                                                    map = LQieKsISC.ADIKda;
                                                } else {
                                                    f = 2.0f;
                                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                                                    int size = arrayList.size();
                                                    int i11 = 0;
                                                    while (i11 < size) {
                                                        Object obj2 = arrayList.get(i11);
                                                        i11++;
                                                        arrayList2.add(((u6rhnCywH) obj2).f6rOkeW);
                                                    }
                                                    int size2 = arrayList.size();
                                                    float[] fArr = new float[size2];
                                                    int i12 = 0;
                                                    while (i12 < size2) {
                                                        fArr[i12] = ((u6rhnCywH) arrayList.get(i12)).ul9uLJUM;
                                                        i12++;
                                                        wrzndvw3 = wrzndvw3;
                                                    }
                                                    wrzndvw = wrzndvw3;
                                                    int size3 = arrayList.size();
                                                    float[] fArr2 = new float[size3];
                                                    it = it6;
                                                    int i13 = 0;
                                                    while (i13 < size3) {
                                                        fArr2[i13] = ((u6rhnCywH) arrayList.get(i13)).l844Z;
                                                        i13++;
                                                        size3 = size3;
                                                    }
                                                    float whjgU = wrzndvw4.ul9uLJUM instanceof WqvhZ9 ? i : wrzndvw4.f6rOkeW().whjgU();
                                                    if (size2 == 0) {
                                                        Analytics_hLre3N.yzolvGg();
                                                        return null;
                                                    }
                                                    float f4 = fArr[0];
                                                    float f5 = whjgU;
                                                    int i14 = size2 - 1;
                                                    if (1 <= i14) {
                                                        i2 = size2;
                                                        f2 = f4;
                                                        int i15 = 1;
                                                        while (true) {
                                                            f2 = Math.min(f2, fArr[i15]);
                                                            if (i15 == i14) {
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                    } else {
                                                        i2 = size2;
                                                        f2 = f4;
                                                    }
                                                    if (i2 == 0) {
                                                        Analytics_hLre3N.yzolvGg();
                                                        return null;
                                                    }
                                                    float f6 = fArr[0];
                                                    if (1 <= i14) {
                                                        f3 = f2;
                                                        float UI_f7 = f6;
                                                        int i16 = 1;
                                                        while (true) {
                                                            UI_f7 = Math.max(UI_f7, fArr[i16]);
                                                            if (i16 == i14) {
                                                                break;
                                                            }
                                                            i16++;
                                                        }
                                                        f6 = UI_f7;
                                                    } else {
                                                        f3 = f2;
                                                    }
                                                    float f8 = (f3 + f6) / 2.0f;
                                                    float Ads_f9 = f5 > 1.0f ? f5 / 2.0f : f8;
                                                    LinkedHashMap ETXmI = ETXmI(arrayList2, fArr, fArr2, Ads_f9);
                                                    if (Ads_f9 != f8) {
                                                        LinkedHashMap ETXmI2 = ETXmI(arrayList2, fArr, fArr2, f8);
                                                        int yzolvGg = yzolvGg(ETXmI2);
                                                        map = ETXmI2;
                                                    }
                                                    map = ETXmI;
                                                }
                                                XtY40Oh6S xtY40Oh6S = new XtY40Oh6S(1, map, sv0x9q != null ? Integer.valueOf(sv0x9q.whjgU) : null, sv0x9q != null ? Integer.valueOf(sv0x9q.ezDzCv6) : null);
                                                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                                Iterator it8 = list3.iterator();
                                                boolean z3 = false;
                                                while (it8.hasNext()) {
                                                    kQodHQ kqodhq2 = (kQodHQ) it8.next();
                                                    if (O6GpiiET(kqodhq2, str3)) {
                                                        List list6 = kqodhq2.l844Z;
                                                        String str4 = kqodhq2.ul9uLJUM;
                                                        float f10 = ezDzCv6.ul9uLJUM;
                                                        float f11 = ezDzCv6.ezDzCv6;
                                                        String str5 = kqodhq2.whjgU;
                                                        it2 = it8;
                                                        String str6 = ezDzCv6.f6rOkeW;
                                                        boolean efpUr = EffectDef_kpF3wsvz.efpUr(str5, str6);
                                                        uY7F1 uy7f14 = uY7F1.ADIKda;
                                                        if (efpUr) {
                                                            uy7f1 = uy7f14;
                                                        } else if (!EffectDef_kpF3wsvz.efpUr(str4, str6) || list6.isEmpty()) {
                                                            i3 = i10;
                                                            z2 = z3;
                                                            fgwhn2 = ezDzCv6;
                                                            i4 = Ads_i8;
                                                            i5 = UI_i9;
                                                            fSKUaP = new FSKUaP(kqodhq2, i3, i3);
                                                            kqodhq = (kQodHQ) fSKUaP.QVd7WzeM;
                                                            Ads_i8 = i4 + fSKUaP.ADIKda;
                                                            UI_i9 = i5 + fSKUaP.AAWjF6fH;
                                                            if (!kqodhq.equals(kqodhq2)) {
                                                                z2 = true;
                                                            }
                                                            kqodhq2 = kqodhq;
                                                            z3 = z2;
                                                        } else {
                                                            uy7f1 = uY7F1.AAWjF6fH;
                                                        }
                                                        kQodHQ f6rOkeW = (str4 == null || !list6.isEmpty()) ? kqodhq2 : kQodHQ.f6rOkeW(kqodhq2, null, null, null, 55);
                                                        int size4 = f6rOkeW.ezDzCv6.size() * K9OlLG(f6rOkeW);
                                                        z2 = z3;
                                                        List list7 = f6rOkeW.UgSSdblux;
                                                        i4 = Ads_i8;
                                                        i5 = UI_i9;
                                                        if (list7.size() != size4) {
                                                            ArrayList arrayList4 = new ArrayList(size4);
                                                            int i17 = i10;
                                                            while (i17 < size4) {
                                                                int i18 = size4;
                                                                arrayList4.add((fHqyRIS) ((i17 < 0 || i17 >= list7.size()) ? fHqyRIS.AAWjF6fH : list7.get(i17)));
                                                                i17++;
                                                                size4 = i18;
                                                            }
                                                            f6rOkeW = kQodHQ.f6rOkeW(f6rOkeW, null, null, arrayList4, 31);
                                                        }
                                                        List list8 = f6rOkeW.l844Z;
                                                        List list9 = f6rOkeW.ezDzCv6;
                                                        float min = Math.min(f11, f10);
                                                        float max = Math.max(f11, f10);
                                                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ezDzCv6.l844Z, min, max) + TimelineKeyframeEngine.ezDzCv6;
                                                        List list10 = uy7f1 == uy7f14 ? list9 : list8;
                                                        ArrayList arrayList5 = new ArrayList();
                                                        for (Object obj3 : list10) {
                                                            List list11 = list8;
                                                            float floatValue = ((Number) obj3).floatValue();
                                                            if (Ads_z) {
                                                                if (floatValue <= j8bBm6Bc + 1.0E-4f) {
                                                                    list8 = list11;
                                                                }
                                                                arrayList5.add(obj3);
                                                                list8 = list11;
                                                            } else {
                                                                if (floatValue >= j8bBm6Bc - 1.0E-4f) {
                                                                    list8 = list11;
                                                                }
                                                                arrayList5.add(obj3);
                                                                list8 = list11;
                                                            }
                                                        }
                                                        List list12 = list8;
                                                        if (arrayList5.isEmpty()) {
                                                            i3 = i10;
                                                            fSKUaP = new FSKUaP(kqodhq2, i3, i3);
                                                            fgwhn2 = ezDzCv6;
                                                        } else {
                                                            fgwhn2 = ezDzCv6;
                                                            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
                                                            int size5 = arrayList5.size();
                                                            int i19 = 0;
                                                            while (i19 < size5) {
                                                                Object obj4 = arrayList5.get(i19);
                                                                int i20 = i19 + 1;
                                                                float floatValue2 = ((j8bBm6Bc * f) - ((Number) obj4).floatValue()) + TimelineKeyframeEngine.ezDzCv6;
                                                                arrayList6.add((floatValue2 < min - 1.0E-4f || floatValue2 > max + 1.0E-4f) ? null : Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(floatValue2, min, max) + TimelineKeyframeEngine.ezDzCv6));
                                                                i19 = i20;
                                                            }
                                                            if (arrayList6.isEmpty()) {
                                                                i6 = 0;
                                                            } else {
                                                                int size6 = arrayList6.size();
                                                                i6 = 0;
                                                                int DataModel_i21 = 0;
                                                                while (DataModel_i21 < size6) {
                                                                    Object obj5 = arrayList6.get(DataModel_i21);
                                                                    DataModel_i21++;
                                                                    if (((Float) obj5) == null && (i6 = i6 + 1) < 0) {
                                                                        oq9Xze3p.VIhQS3();
                                                                        throw null;
                                                                    }
                                                                }
                                                            }
                                                            if (!arrayList6.isEmpty()) {
                                                                int size7 = arrayList6.size();
                                                                int i22 = 0;
                                                                while (i22 < size7) {
                                                                    Object obj6 = arrayList6.get(i22);
                                                                    i22++;
                                                                    if (((Float) obj6) != null) {
                                                                        if (pCMOplmOO(j8bBm6Bc, uy7f1 == uy7f14 ? list9 : list12) >= 0 || (f6rOkeW = v1apS(f6rOkeW, uy7f1, j8bBm6Bc)) != null) {
                                                                            Iterator it9 = arrayList5.iterator();
                                                                            kQodHQ kqodhq3 = f6rOkeW;
                                                                            int i23 = 0;
                                                                            int i24 = i6;
                                                                            int i25 = 0;
                                                                            while (it9.hasNext()) {
                                                                                int i26 = i23 + 1;
                                                                                float floatValue3 = ((Number) it9.next()).floatValue();
                                                                                Float f12 = (Float) arrayList6.get(i23);
                                                                                if (f12 != null) {
                                                                                    float floatValue4 = f12.floatValue();
                                                                                    ArrayList arrayList7 = arrayList6;
                                                                                    kQodHQ v1apS = v1apS(kqodhq3, uy7f1, floatValue4);
                                                                                    if (v1apS == null) {
                                                                                        i24++;
                                                                                        i23 = i26;
                                                                                        arrayList6 = arrayList7;
                                                                                    } else {
                                                                                        List list13 = v1apS.ezDzCv6;
                                                                                        if (uy7f1 == uy7f14) {
                                                                                            it3 = it9;
                                                                                            list4 = list13;
                                                                                        } else {
                                                                                            it3 = it9;
                                                                                            list4 = v1apS.l844Z;
                                                                                        }
                                                                                        int pCMOplmOO = pCMOplmOO(floatValue3, list4);
                                                                                        int pCMOplmOO2 = pCMOplmOO(floatValue4, list4);
                                                                                        if (pCMOplmOO < 0 || pCMOplmOO2 < 0 || pCMOplmOO == pCMOplmOO2) {
                                                                                            uy7f12 = uy7f14;
                                                                                            uy7f13 = uy7f1;
                                                                                            i7 = i26;
                                                                                            i24++;
                                                                                            kqodhq3 = v1apS;
                                                                                        } else {
                                                                                            int size8 = list13.size();
                                                                                            int K9OlLG = K9OlLG(v1apS);
                                                                                            i7 = i26;
                                                                                            ArrayList arrayList8 = new ArrayList(v1apS.UgSSdblux);
                                                                                            if (uy7f1 == uy7f14) {
                                                                                                int i27 = 0;
                                                                                                while (i27 < K9OlLG) {
                                                                                                    int i28 = i27 * size8;
                                                                                                    arrayList8.set(i28 + pCMOplmOO2, xtY40Oh6S.invoke(arrayList8.get(i28 + pCMOplmOO)));
                                                                                                    i27++;
                                                                                                    uy7f14 = uy7f14;
                                                                                                    uy7f1 = uy7f1;
                                                                                                }
                                                                                                uy7f12 = uy7f14;
                                                                                                uy7f13 = uy7f1;
                                                                                            } else {
                                                                                                uy7f12 = uy7f14;
                                                                                                uy7f13 = uy7f1;
                                                                                                for (int i29 = 0; i29 < size8; i29++) {
                                                                                                    arrayList8.set((pCMOplmOO2 * size8) + i29, xtY40Oh6S.invoke(arrayList8.get((pCMOplmOO * size8) + i29)));
                                                                                                }
                                                                                            }
                                                                                            i25++;
                                                                                            kqodhq3 = kQodHQ.f6rOkeW(v1apS, null, null, arrayList8, 31);
                                                                                        }
                                                                                        arrayList6 = arrayList7;
                                                                                        it9 = it3;
                                                                                        i23 = i7;
                                                                                        uy7f14 = uy7f12;
                                                                                        uy7f1 = uy7f13;
                                                                                    }
                                                                                } else {
                                                                                    i23 = i26;
                                                                                }
                                                                            }
                                                                            if (i25 == 0) {
                                                                                kqodhq3 = kqodhq2;
                                                                            }
                                                                            fSKUaP = new FSKUaP(kqodhq3, i25, i24);
                                                                            i3 = 0;
                                                                        } else {
                                                                            fSKUaP = new FSKUaP(kqodhq2, 0, arrayList5.size());
                                                                            i3 = 0;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i3 = 0;
                                                            fSKUaP = new FSKUaP(kqodhq2, i3, i6);
                                                        }
                                                        kqodhq = (kQodHQ) fSKUaP.QVd7WzeM;
                                                        Ads_i8 = i4 + fSKUaP.ADIKda;
                                                        UI_i9 = i5 + fSKUaP.AAWjF6fH;
                                                        if (!kqodhq.equals(kqodhq2)) {
                                                        }
                                                        kqodhq2 = kqodhq;
                                                        z3 = z2;
                                                    } else {
                                                        it2 = it8;
                                                        fgwhn2 = ezDzCv6;
                                                        i3 = i10;
                                                    }
                                                    arrayList3.add(kqodhq2);
                                                    str3 = str2;
                                                    i10 = i3;
                                                    it8 = it2;
                                                    ezDzCv6 = fgwhn2;
                                                }
                                                fgwhn = ezDzCv6;
                                                int i30 = Ads_i8;
                                                int i31 = UI_i9;
                                                if (z3) {
                                                    FibivntCh f6rOkeW2 = FibivntCh.f6rOkeW(fibivntCh2, arrayList3, null, 2);
                                                    if (!f6rOkeW2.equals(fibivntCh2)) {
                                                        linkedHashMap.put(wrzndvw4.f6rOkeW, f6rOkeW2);
                                                    }
                                                }
                                                str3 = str2;
                                                qoGMi = qoGMi3;
                                                it6 = it;
                                                wrzndvw3 = wrzndvw;
                                                Ads_i8 = i30;
                                                UI_i9 = i31;
                                            }
                                        } else {
                                            str3 = str2;
                                        }
                                    }
                                }
                                fgwhn = ezDzCv6;
                                str3 = str2;
                                qoGMi = qoGMi;
                                it6 = it6;
                                wrzndvw3 = wrzndvw3;
                                ezDzCv6 = fgwhn;
                            }
                            return new kzQZc(linkedHashMap, Ads_i8, linkedHashMap.size(), UI_i9);
                        }
                        str3 = str2;
                    }
                }
                str3 = str2;
            }
        }
        return kzQZc.l844Z;
    }

    public static LinkedHashMap ETXmI(ArrayList arrayList, float[] fArr, float[] fArr2, float f) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            float f2 = (2.0f * f) - fArr[i];
            float f3 = fArr2[i];
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                float f4 = fArr[i2] - f2;
                float f5 = fArr2[i2] - f3;
                float f6 = (f5 * f5) + (f4 * f4);
                if (f6 <= 64.0f) {
                    arrayList2.add(new nORNKIJhZ(f6, i, i2));
                }
            }
        }
        if (arrayList2.size() > 1) {
            ZX2rm3VDs.CaRhJh1(arrayList2, new sYPHYbc(11));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList2.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            nORNKIJhZ nornkijhz = (nORNKIJhZ) next;
            int i3 = nornkijhz.f6rOkeW;
            int i4 = nornkijhz.whjgU;
            if (!linkedHashMap.containsKey(arrayList.get(i3)) && !hashSet.contains(Integer.valueOf(i4))) {
                linkedHashMap.put(arrayList.get(i3), arrayList.get(i4));
                hashSet.add(Integer.valueOf(i4));
            }
        }
        return linkedHashMap;
    }

    public static final boolean HFMOOd6dn(X2nRp x2nRp) {
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((NwW454) list.get(i)).ADIKda != 2) {
                return false;
            }
        }
        return true;
    }

    public static int K9OlLG(kQodHQ kqodhq) {
        String str = kqodhq.ul9uLJUM;
        List list = kqodhq.l844Z;
        if (str == null || list.isEmpty()) {
            return 1;
        }
        return list.size();
    }

    public static xb1 LjzdkTaiR(WorkMgr_kKz4q kkz4q, rd1 rd1Var) {
        ol1 DeqBrqJkz;
        List arrayList;
        if (!vd1.whjgU(kkz4q)) {
            Analytics_BvM6dqV.QVd7WzeM("keyset doesn't contain a valid primary key");
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < ((List) kkz4q.AAWjF6fH).size(); i++) {
            b91 VqSO4Lt = kkz4q.VqSO4Lt(i);
            if (VqSO4Lt.whjgU == z81.ezDzCv6) {
                EffectDef_L2rF0s4 l2rF0s4 = VqSO4Lt.f6rOkeW;
                if (l2rF0s4 instanceof o91) {
                    DeqBrqJkz = ((o91) l2rF0s4).DeqBrqJkz();
                } else {
                    if (!(l2rF0s4 instanceof vc1)) {
                        String name = l2rF0s4.getClass().getName();
                        String valueOf = String.valueOf(l2rF0s4.BeCsUfuE());
                        throw new GeneralSecurityException(x81uH1X.wZgCypW(new StringBuilder(name.length() + 59 + valueOf.length()), "Cannot get output prefix for key Ads_of class ", name, " with parameters ", valueOf));
                    }
                    DeqBrqJkz = ((vc1) l2rF0s4).DeqBrqJkz();
                }
                wb1 wb1Var = new wb1((v81) rd1Var.ETXmI(VqSO4Lt), VqSO4Lt.ezDzCv6);
                byte[] bArr = DeqBrqJkz.f6rOkeW;
                if (bArr.length != 0 && bArr.length != 5) {
                    Analytics_BvM6dqV.QVd7WzeM("PrefixMap only supports 0 and 5 byte prefixes");
                    return null;
                }
                if (hashMap.containsKey(DeqBrqJkz)) {
                    arrayList = (List) hashMap.get(DeqBrqJkz);
                } else {
                    arrayList = new ArrayList();
                    hashMap.put(DeqBrqJkz, arrayList);
                }
                arrayList.add(wb1Var);
            }
        }
        if (((Map) kkz4q.QVd7WzeM).get(Timeline_xc1.class) != null) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        kkz4q.K9OlLG();
        return new xb1(new ld1(hashMap));
    }

    public static final String LyrUgTu(lzfJt10 lzfjt10, clnTCv2M clntcv2m) {
        lzfjt10.getClass();
        clntcv2m.getClass();
        switch (UHi4m.f6rOkeW[lzfjt10.ordinal()]) {
            case 1:
                return clntcv2m.lRtpNGHU();
            case 2:
                return clntcv2m.PykKwCrNJ();
            case 3:
                return clntcv2m.zp1rN197();
            case 4:
                return clntcv2m.lpcPh4q();
            case 5:
                return clntcv2m.miCrDdKTD();
            case 6:
                return clntcv2m.aL7us();
            case 7:
                return clntcv2m.jtb1B();
            case 8:
                return clntcv2m.WfEYtijf();
            case 9:
                return clntcv2m.xTazqb();
            case 10:
                return clntcv2m.BBEOTEU();
            case 11:
                return clntcv2m.pZzuZy5();
            case 12:
                return clntcv2m.iDnL9k();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static boolean O6GpiiET(kQodHQ kqodhq, String str) {
        kqodhq.getClass();
        str.getClass();
        if (EffectDef_kpF3wsvz.efpUr(kqodhq.whjgU, str)) {
            return true;
        }
        return EffectDef_kpF3wsvz.efpUr(kqodhq.ul9uLJUM, str) && !kqodhq.l844Z.isEmpty();
    }

    public static ArrayList QVd7WzeM(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = udFZ2CUi.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            Object next = vga4y9fVar.next();
            if (!((Boolean) arrayList.get(((Number) next).intValue())).booleanValue()) {
                arrayList3.add(next);
            }
        }
        yLL1s udFZ2CUi2 = oq9Xze3p.udFZ2CUi(arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = udFZ2CUi2.iterator();
        while (true) {
            vga4y9f vga4y9fVar2 = (vga4y9f) it2;
            if (!vga4y9fVar2.QVd7WzeM) {
                return BVWVeKmIb.UwABhz(BVWVeKmIb.pKfbhz1(arrayList4, new PW2dwX(0, arrayList2)), arrayList3);
            }
            Object next2 = vga4y9fVar2.next();
            if (((Boolean) arrayList.get(((Number) next2).intValue())).booleanValue()) {
                arrayList4.add(next2);
            }
        }
    }

    public static final PKZt48 UgSSdblux() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.WbIncandescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.55f, 18.54f);
        ol8hshfc.ADIKda(1.41f, 1.41f);
        ol8hshfc.ADIKda(1.79f, -1.8f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.41f, -1.41f, -1.79f, 1.8f);
        ol8hshfc.AAWjF6fH(11.0f, 22.45f);
        H6OWkXZ5h.efpUr(ol8hshfc, 2.0f, 13.0f, 19.5f, -2.0f);
        ol8hshfc.LyrUgTu(2.95f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.0f, 10.5f);
        ol8hshfc.pCMOplmOO(1.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.0f, 6.31f);
        ol8hshfc.pCMOplmOO(15.0f, 1.5f);
        ol8hshfc.pCMOplmOO(9.0f, 1.5f);
        ol8hshfc.LyrUgTu(4.81f);
        ol8hshfc.ul9uLJUM(7.21f, 7.35f, 6.0f, 9.28f, 6.0f, 11.5f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        ol8hshfc.ETXmI(6.0f, -2.69f, 6.0f, -6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.22f, -1.21f, -4.15f, -3.0f, -5.19f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(17.24f, 18.16f);
        ol8hshfc.ADIKda(1.79f, 1.8f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, -1.8f, -1.79f, -1.4f, 1.4f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static final long VqSO4Lt(long j, String str, long j2, long j3) {
        String str2;
        int i = Xjz9ZC.f6rOkeW;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long rDKpR1 = IfHYK.rDKpR1(10, str2);
        if (rDKpR1 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = rDKpR1.longValue();
        if (j2 <= longValue && longValue <= j3) {
            return longValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j2);
        x81uH1X.rGxYDgGQl(sb, "..", j3, ", but Net_is '");
        sb.append(longValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ezDzCv6(IGCTEN igcten, JFQRMx jFQRMx, WorkMgr_w0 w0Var, X2nRp x2nRp, NiMjmtpSR niMjmtpSR) {
        iwRoi iwroi;
        int i;
        int i2;
        MLInfer_w0AmcI w0amci;
        FfwSpBk ffwSpBk;
        boolean Ads_z;
        DataModel_TXEfk3 tXEfk3;
        JA4Hu jA4Hu;
        int size;
        IGCTEN igcten2 = igcten;
        JFQRMx jFQRMx2 = jFQRMx;
        MLInfer_w0AmcI w0amci2 = Graphics_yhKfRoIU.v1apS;
        if (niMjmtpSR instanceof iwRoi) {
            iwroi = (iwRoi) niMjmtpSR;
            int i3 = iwroi.yzolvGg;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iwroi.yzolvGg = i3 - Integer.MIN_VALUE;
                iwRoi iwroi2 = iwroi;
                Object obj = iwroi2.ETXmI;
                i = iwroi2.yzolvGg;
                int i4 = 0;
                if (i == 0) {
                    if (i == 1) {
                        JFQRMx jFQRMx3 = iwroi2.AAWjF6fH;
                        IGCTEN igcten3 = iwroi2.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (((Boolean) obj).booleanValue()) {
                            List list = igcten3.LyrUgTu.wG8XtF.f6rOkeW;
                            int size2 = list.size();
                            while (i4 < size2) {
                                NwW454 nwW454 = (NwW454) list.get(i4);
                                if (EffectDef_AzTh91e.LyrUgTu(nwW454)) {
                                    nwW454.f6rOkeW();
                                }
                                i4++;
                            }
                        }
                        jFQRMx3.ezDzCv6();
                        return RHta768t.f6rOkeW;
                    }
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    DataModel_TXEfk3 tXEfk32 = iwroi2.QVd7WzeM;
                    jFQRMx2 = iwroi2.AAWjF6fH;
                    IGCTEN igcten4 = iwroi2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    tXEfk3 = tXEfk32;
                    igcten2 = igcten4;
                    if (((Boolean) obj).booleanValue() && tXEfk3.ADIKda) {
                        List list2 = igcten2.LyrUgTu.wG8XtF.f6rOkeW;
                        size = list2.size();
                        while (i4 < size) {
                            NwW454 nwW4542 = (NwW454) list2.get(i4);
                            if (EffectDef_AzTh91e.LyrUgTu(nwW4542)) {
                                nwW4542.f6rOkeW();
                            }
                            i4++;
                        }
                    }
                    jFQRMx2.ezDzCv6();
                    return RHta768t.f6rOkeW;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                KDFtU kDFtU = (KDFtU) w0Var.QVd7WzeM;
                NwW454 nwW4543 = (NwW454) w0Var.ETXmI;
                NwW454 nwW4544 = (NwW454) x2nRp.f6rOkeW.get(0);
                if (nwW4543 != null && nwW4544.whjgU - nwW4543.whjgU < kDFtU.f6rOkeW()) {
                    if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(nwW4543.ezDzCv6, nwW4544.ezDzCv6)) < StY3WZPBH.wZgCypW(kDFtU, nwW4543.ADIKda)) {
                        w0Var.AAWjF6fH++;
                        w0Var.ETXmI = nwW4544;
                        NwW454 nwW4545 = (NwW454) x2nRp.f6rOkeW.get(0);
                        i2 = w0Var.AAWjF6fH;
                        if (i2 == 1) {
                            w0amci = i2 != 2 ? Graphics_yhKfRoIU.kYyJL6z : Graphics_yhKfRoIU.LjzdkTaiR;
                        } else {
                            w0amci = w0amci2;
                        }
                        long j = nwW4545.ezDzCv6;
                        ffwSpBk = (FfwSpBk) jFQRMx2.ETXmI;
                        if (ffwSpBk.AAWjF6fH() || ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length() == 0 || (jA4Hu = ffwSpBk.ul9uLJUM) == null || jA4Hu.ul9uLJUM() == null) {
                            Ads_z = false;
                        } else {
                            DhbmbeV dhbmbeV = ffwSpBk.QVd7WzeM;
                            if (dhbmbeV != null) {
                                DhbmbeV.whjgU(dhbmbeV);
                            }
                            ffwSpBk.LyrUgTu = j;
                            ffwSpBk.rj2oTU = -1;
                            ffwSpBk.pCMOplmOO(true);
                            long ul9uLJUM = jFQRMx2.ul9uLJUM(ffwSpBk.yzolvGg(), ffwSpBk.LyrUgTu, true, w0amci);
                            if (i2 >= 2) {
                                jFQRMx2.AAWjF6fH = true;
                                jFQRMx2.QVd7WzeM = new daAp3zg(ul9uLJUM);
                            }
                            Ads_z = true;
                        }
                        if (Ads_z) {
                            tXEfk3 = new DataModel_TXEfk3();
                            tXEfk3.ADIKda = !w0amci.equals(w0amci2);
                            long j2 = nwW4545.f6rOkeW;
                            XtY40Oh6S xtY40Oh6S = new XtY40Oh6S(4, jFQRMx2, w0amci, tXEfk3);
                            iwroi2.ADIKda = igcten2;
                            iwroi2.AAWjF6fH = jFQRMx2;
                            iwroi2.QVd7WzeM = tXEfk3;
                            iwroi2.yzolvGg = 2;
                            obj = StY3WZPBH.ETXmI(igcten2, j2, xtY40Oh6S, iwroi2);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (obj == chvqd) {
                                return chvqd;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                List list22 = igcten2.LyrUgTu.wG8XtF.f6rOkeW;
                                size = list22.size();
                                while (i4 < size) {
                                }
                            }
                            jFQRMx2.ezDzCv6();
                        }
                        return RHta768t.f6rOkeW;
                    }
                }
                w0Var.AAWjF6fH = 1;
                w0Var.ETXmI = nwW4544;
                NwW454 nwW45452 = (NwW454) x2nRp.f6rOkeW.get(0);
                i2 = w0Var.AAWjF6fH;
                if (i2 == 1) {
                }
                long j3 = nwW45452.ezDzCv6;
                ffwSpBk = (FfwSpBk) jFQRMx2.ETXmI;
                if (ffwSpBk.AAWjF6fH()) {
                }
                Ads_z = false;
                if (Ads_z) {
                }
                return RHta768t.f6rOkeW;
            }
        }
        iwroi = new iwRoi(niMjmtpSR);
        iwRoi iwroi22 = iwroi;
        Object obj2 = iwroi22.ETXmI;
        i = iwroi22.yzolvGg;
        int i42 = 0;
        if (i == 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HW7f4 f6rOkeW(String str, String str2) {
        long j;
        yykFTH yykfth;
        HW7f4 hW7f4;
        Long l;
        if (!(str != null)) {
            Analytics_xd5R7wH.UgSSdblux("Attempted to get file location from a null apk path.");
            return null;
        }
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("Attempted to get file location in apk ", str, " with a null file path.");
        if (str2 == null) {
            Analytics_xd5R7wH.UgSSdblux(VqSO4Lt);
            return null;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        byte[] bArr = new byte[22];
        randomAccessFile.seek(randomAccessFile.length() - 22);
        randomAccessFile.readFully(bArr);
        if (EffectDef_p54LN8d.u7AVZt5(0, bArr) == 1347093766) {
            int qLct9R1Ik = EffectDef_p54LN8d.qLct9R1Ik(10, bArr);
            EffectDef_p54LN8d.efpUr(12, bArr);
            j = -22;
            yykfth = new yykFTH(EffectDef_p54LN8d.efpUr(16, bArr), qLct9R1Ik);
        } else {
            j = -22;
            yykfth = null;
        }
        if (yykfth == null) {
            long length = randomAccessFile.length();
            long j2 = j + length;
            int min = (int) Math.min(1024L, randomAccessFile.length());
            byte[] bArr2 = new byte[min];
            byte[] bArr3 = new byte[22];
            loop0: while (true) {
                long j3 = length - 65558;
                if (j3 < 0) {
                    j3 = 0;
                }
                long max = Math.max(3 + (j2 - min), j3);
                randomAccessFile.seek(max);
                randomAccessFile.readFully(bArr2);
                for (int i = min - 4; i >= 0; i -= 4) {
                    byte Ads_b = bArr2[i];
                    hW7f4 = null;
                    int i2 = Ads_b != 5 ? Ads_b != 6 ? Ads_b != 75 ? Ads_b != 80 ? -1 : 0 : 1 : 3 : 2;
                    if (i2 >= 0 && i >= i2 && EffectDef_p54LN8d.u7AVZt5(i - i2, bArr2) == 1347093766) {
                        randomAccessFile.seek((max + i) - i2);
                        randomAccessFile.readFully(bArr3);
                        int qLct9R1Ik2 = EffectDef_p54LN8d.qLct9R1Ik(10, bArr3);
                        EffectDef_p54LN8d.efpUr(12, bArr3);
                        yykfth = new yykFTH(EffectDef_p54LN8d.efpUr(16, bArr3), qLct9R1Ik2);
                        break loop0;
                    }
                }
                if (max == j3) {
                    throw new ZipException(lwH0w.ETXmI("End Of Central Directory signature not found in APK ", str));
                }
                j2 = max;
            }
        } else {
            hW7f4 = null;
        }
        int i3 = yykfth.f6rOkeW;
        byte[] bytes = str2.getBytes("UTF-8");
        byte[] bArr4 = new byte[46];
        byte[] bArr5 = new byte[str2.length()];
        long j4 = yykfth.whjgU;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                l = hW7f4;
                break;
            }
            randomAccessFile.seek(j4);
            randomAccessFile.readFully(bArr4);
            int u7AVZt5 = EffectDef_p54LN8d.u7AVZt5(0, bArr4);
            if (u7AVZt5 != 1347092738) {
                throw new ZipException(String.format("Missing central directory file header signature when looking for file %s in APK %s. Read %d entries out Ads_of %d. Found %d instead Ads_of the header signature %d.", str2, str, Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(u7AVZt5), 1347092738));
            }
            randomAccessFile.seek(28 + j4);
            if (EffectDef_p54LN8d.qLct9R1Ik(28, bArr4) == str2.length()) {
                randomAccessFile.seek(46 + j4);
                randomAccessFile.read(bArr5);
                if (Arrays.equals(bArr5, bytes)) {
                    l = Long.valueOf(EffectDef_p54LN8d.efpUr(42, bArr4));
                    break;
                }
            }
            j4 += v9PYFr2V.ul9uLJUM(r12, 46, EffectDef_p54LN8d.qLct9R1Ik(30, bArr4), EffectDef_p54LN8d.qLct9R1Ik(32, bArr4));
            i4++;
        }
        if (l == 0) {
            return hW7f4;
        }
        long longValue = l.longValue();
        byte[] bArr6 = new byte[8];
        randomAccessFile.seek(22 + longValue);
        randomAccessFile.readFully(bArr6);
        return new HW7f4(longValue + 30 + EffectDef_p54LN8d.qLct9R1Ik(4, bArr6) + EffectDef_p54LN8d.qLct9R1Ik(6, bArr6), EffectDef_p54LN8d.efpUr(0, bArr6), str);
    }

    public static void kYyJL6z(Context context) {
        boolean Ads_z;
        Object obj = Net_jv1.whjgU;
        if (((Boolean) xd.f6rOkeW.udFZ2CUi()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    synchronized (Net_jv1.whjgU) {
                        Ads_z = Net_jv1.ezDzCv6;
                    }
                    if (Ads_z) {
                        return;
                    }
                    h2YQEP UJwlhs = new Graphics_dm(context).UJwlhs();
                    int i = s90.whjgU;
                    s90.UgSSdblux("Updating ad debug logging enablement.");
                    EffectDef_L2rF0s4.jFnKp(UJwlhs, "AdDebugLogUpdater.updateEnablement", kq.pCMOplmOO);
                }
            } catch (Exception unused) {
                s90.AAWjF6fH(5);
            }
        }
    }

    public static float l844Z(float f, float f2, int i, int i2, boolean Ads_z) {
        double pow;
        float f3;
        if (Ads_z) {
            if (Math.abs(f2) <= Float.MAX_VALUE && f2 > 1.02f) {
                pow = Math.pow(2.0d, Math.ceil(ModelVideoImportPipeline.vm8bbaTX(f2) * 4.0d) / 4.0d);
                f3 = (float) pow;
            }
            f3 = 1.0f;
        } else {
            if (Math.abs(f2) <= Float.MAX_VALUE && f2 > 1.02f) {
                pow = Math.pow(2.0d, Math.ceil(ModelVideoImportPipeline.vm8bbaTX(f2) * 2.0d) / 2.0d);
                f3 = (float) pow;
            }
            f3 = 1.0f;
        }
        if (f3 <= 1.0f || i <= 0 || i2 <= 0) {
            return f;
        }
        float f4 = f3 * f;
        float f5 = i * f4;
        float f6 = i2 * f4;
        float min = f5 > 4096.0f ? Math.min(1.0f, 4096.0f / f5) : 1.0f;
        if (f6 > 4096.0f) {
            min = Math.min(min, 4096.0f / f6);
        }
        if (f6 * min * f5 * min > 4000000.0f) {
            min *= (float) Math.sqrt(4000000.0f / r10);
        }
        return Math.max(f4 * min, f);
    }

    public static int pCMOplmOO(float f, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Math.abs(((Number) it.next()).floatValue() - f) <= 1.0E-4f) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int qLct9R1Ik(int i, int i2, String str) {
        return (int) VqSO4Lt(i, str, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static boolean rGxYDgGQl(float f, ArrayList arrayList, iBO9FsVB ibo9fsvb) {
        if (f < 0.999f) {
            return true;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj).UgSSdblux, "BLEND")) {
                    return true;
                }
            }
        }
        if (ibo9fsvb != null) {
            ArrayList arrayList2 = ibo9fsvb.f6rOkeW;
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (((FdpW8) obj2).whjgU < 0.999f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String rj2oTU(int i) {
        return i == 1 ? "Clip" : i == 2 ? "Ellipsis" : i == 5 ? "MiddleEllipsis" : i == 3 ? "Visible" : i == 4 ? "StartEllipsis" : "Invalid";
    }

    public static long u7AVZt5(xi0 xi0Var, int i, int i2) {
        xi0Var.JDp16(i);
        if (xi0Var.wG8XtF() < 5) {
            return -9223372036854775807L;
        }
        int whjgU = xi0Var.whjgU();
        if ((8388608 & whjgU) != 0 || ((whjgU >> 8) & 8191) != i2 || (whjgU & 32) == 0 || xi0Var.BeCsUfuE() < 7 || xi0Var.wG8XtF() < 7 || (xi0Var.BeCsUfuE() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        xi0Var.j8bBm6Bc(bArr, 0, 6);
        long j = bArr[0];
        long j2 = bArr[1];
        long j3 = bArr[2];
        long j4 = bArr[3] & 255;
        return ((j & 255) << 25) | ((j2 & 255) << 17) | ((j3 & 255) << 9) | (j4 + j4) | ((bArr[4] & 255) >> 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        if (r15 == UI_r6) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067 A[Catch: CancellationException -> 0x0031, TryCatch #0 {CancellationException -> 0x0031, blocks: (B:12:0x002c, B:13:0x009f, B:15:0x00a7, B:17:0x00b3, B:19:0x00bf, B:21:0x00c2, B:24:0x00c5, B:28:0x00c9, B:32:0x0040, B:34:0x0063, B:36:0x0067, B:40:0x0086, B:45:0x004a), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ul9uLJUM(IGCTEN igcten, FHdArsFQ3 fHdArsFQ3, X2nRp x2nRp, NiMjmtpSR niMjmtpSR) {
        YzsTQ yzsTQ;
        int i;
        NwW454 nwW454;
        NwW454 nwW4542;
        try {
            if (niMjmtpSR instanceof YzsTQ) {
                yzsTQ = (YzsTQ) niMjmtpSR;
                int i2 = yzsTQ.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    yzsTQ.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = yzsTQ.ETXmI;
                    i = yzsTQ.yzolvGg;
                    int i3 = 1;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        nwW454 = (NwW454) BVWVeKmIb.K54fJgGL(x2nRp.f6rOkeW);
                        long j = nwW454.f6rOkeW;
                        yzsTQ.ADIKda = igcten;
                        yzsTQ.AAWjF6fH = fHdArsFQ3;
                        yzsTQ.QVd7WzeM = nwW454;
                        yzsTQ.yzolvGg = 1;
                        obj = StY3WZPBH.ul9uLJUM(igcten, j, yzsTQ);
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fHdArsFQ3 = yzsTQ.AAWjF6fH;
                            igcten = yzsTQ.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            if (((Boolean) obj).booleanValue()) {
                                List list = igcten.LyrUgTu.wG8XtF.f6rOkeW;
                                int size = list.size();
                                for (int i4 = 0; i4 < size; i4++) {
                                    NwW454 nwW4543 = (NwW454) list.get(i4);
                                    if (EffectDef_AzTh91e.LyrUgTu(nwW4543)) {
                                        nwW4543.f6rOkeW();
                                    }
                                }
                                fHdArsFQ3.whjgU();
                            } else {
                                fHdArsFQ3.onCancel();
                            }
                            return RHta768t.f6rOkeW;
                        }
                        NwW454 nwW4544 = yzsTQ.QVd7WzeM;
                        fHdArsFQ3 = yzsTQ.AAWjF6fH;
                        IGCTEN igcten2 = yzsTQ.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        nwW454 = nwW4544;
                        igcten = igcten2;
                    }
                    nwW4542 = (NwW454) obj;
                    if (nwW4542 != null) {
                        long j2 = nwW4542.ezDzCv6;
                        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, j2)) < StY3WZPBH.wZgCypW(igcten.ul9uLJUM(), nwW454.ADIKda)) {
                            fHdArsFQ3.f6rOkeW(j2);
                            long j3 = nwW4542.f6rOkeW;
                            LzxTLBKMV lzxTLBKMV = new LzxTLBKMV(fHdArsFQ3, i3);
                            yzsTQ.ADIKda = igcten;
                            yzsTQ.AAWjF6fH = fHdArsFQ3;
                            yzsTQ.QVd7WzeM = null;
                            yzsTQ.yzolvGg = 2;
                            obj = StY3WZPBH.ETXmI(igcten, j3, lzxTLBKMV, yzsTQ);
                        }
                    }
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            nwW4542 = (NwW454) obj;
            if (nwW4542 != null) {
            }
            return RHta768t.f6rOkeW;
        } catch (CancellationException e) {
            fHdArsFQ3.onCancel();
            throw e;
        }
        yzsTQ = new YzsTQ(niMjmtpSR);
        Object obj2 = yzsTQ.ETXmI;
        i = yzsTQ.yzolvGg;
        int i32 = 1;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }

    public static kQodHQ v1apS(kQodHQ kqodhq, uY7F1 uy7f1, float f) {
        int i;
        fHqyRIS fhqyris;
        int i2;
        int i3;
        List list = kqodhq.l844Z;
        List list2 = kqodhq.ezDzCv6;
        uY7F1 uy7f12 = uY7F1.ADIKda;
        List list3 = uy7f1 == uy7f12 ? list2 : list;
        List list4 = kqodhq.UgSSdblux;
        if (pCMOplmOO(f, list3) >= 0) {
            return kqodhq;
        }
        if (list3.size() >= 16) {
            return null;
        }
        int size = list2.size();
        int K9OlLG = K9OlLG(kqodhq);
        if (uy7f1 == uy7f12) {
            if (list3.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list3.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((Number) it.next()).floatValue() < f && (i2 = i2 + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            ArrayList arrayList = new ArrayList((size + 1) * K9OlLG);
            int i4 = 0;
            while (i4 < K9OlLG) {
                float floatValue = ((Number) ((i4 < 0 || i4 >= list.size()) ? Float.valueOf(TimelineKeyframeEngine.ezDzCv6) : list.get(i4))).floatValue();
                if (size >= 0) {
                    while (true) {
                        arrayList.add(i3 < i2 ? (fHqyRIS) list4.get((i4 * size) + i3) : i3 == i2 ? EB0R1dRr.whjgU(kqodhq, f, floatValue) : (fHqyRIS) list4.get(((i4 * size) + i3) - 1));
                        i3 = i3 != size ? i3 + 1 : 0;
                    }
                }
                i4++;
            }
            ArrayList arrayList2 = new ArrayList(list3);
            arrayList2.add(i2, Float.valueOf(f));
            return kQodHQ.f6rOkeW(kqodhq, arrayList2, null, arrayList, 27);
        }
        if (list3.isEmpty()) {
            i = 0;
        } else {
            Iterator it2 = list3.iterator();
            i = 0;
            while (it2.hasNext()) {
                if (((Number) it2.next()).floatValue() < f && (i = i + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
        }
        ArrayList arrayList3 = new ArrayList((K9OlLG + 1) * size);
        if (K9OlLG >= 0) {
            int i5 = 0;
            while (true) {
                for (int i6 = 0; i6 < size; i6++) {
                    if (i5 < i) {
                        fhqyris = (fHqyRIS) list4.get((i5 * size) + i6);
                    } else if (i5 == i) {
                        fHqyRIS fhqyris2 = EB0R1dRr.f6rOkeW;
                        fhqyris = EB0R1dRr.whjgU(kqodhq, ((Number) list2.get(i6)).floatValue(), f);
                    } else {
                        fhqyris = (fHqyRIS) list4.get(((i5 - 1) * size) + i6);
                    }
                    arrayList3.add(fhqyris);
                }
                if (i5 == K9OlLG) {
                    break;
                }
                i5++;
            }
        }
        ArrayList arrayList4 = new ArrayList(list3);
        arrayList4.add(i, Float.valueOf(f));
        return kQodHQ.f6rOkeW(kqodhq, null, arrayList4, arrayList3, 15);
    }

    public static byte[] wZgCypW(Context context, String str) {
        Object qTFpCLH;
        try {
            File file = new File(context.getCacheDir(), "tracker");
            file.mkdirs();
            File file2 = new File(file, str.concat(".bin"));
            if (file2.isFile()) {
                Object hnbcH = GQ54eJClC.hnbcH(file2);
                file2.setLastModified(System.currentTimeMillis());
                qTFpCLH = hnbcH;
            } else {
                qTFpCLH = null;
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (byte[]) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:10:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object whjgU(IGCTEN igcten, NiMjmtpSR niMjmtpSR) {
        IdAI3 idAI3;
        int i;
        cHVQD chvqd;
        int size;
        int i2;
        if (niMjmtpSR instanceof IdAI3) {
            idAI3 = (IdAI3) niMjmtpSR;
            int i3 = idAI3.QVd7WzeM;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                idAI3.QVd7WzeM = i3 - Integer.MIN_VALUE;
                Object obj = idAI3.AAWjF6fH;
                i = idAI3.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    idAI3.ADIKda = igcten;
                    idAI3.QVd7WzeM = 1;
                    obj = igcten.whjgU(gLc475y7.AAWjF6fH, idAI3);
                    chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                    }
                    X2nRp x2nRp = (X2nRp) obj;
                    List list = x2nRp.f6rOkeW;
                    size = list.size();
                    i2 = 0;
                    while (i2 < size) {
                    }
                    return x2nRp;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                igcten = idAI3.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                X2nRp x2nRp2 = (X2nRp) obj;
                List list2 = x2nRp2.f6rOkeW;
                size = list2.size();
                i2 = 0;
                while (i2 < size) {
                    if (EffectDef_AzTh91e.yzolvGg((NwW454) list2.get(i2))) {
                        i2++;
                    } else {
                        idAI3.ADIKda = igcten;
                        idAI3.QVd7WzeM = 1;
                        obj = igcten.whjgU(gLc475y7.AAWjF6fH, idAI3);
                        chvqd = cHVQD.ADIKda;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                        X2nRp x2nRp22 = (X2nRp) obj;
                        List list22 = x2nRp22.f6rOkeW;
                        size = list22.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                    }
                }
                return x2nRp22;
            }
        }
        idAI3 = new IdAI3(niMjmtpSR);
        Object obj2 = idAI3.AAWjF6fH;
        i = idAI3.QVd7WzeM;
        if (i != 0) {
        }
    }

    public static int yzolvGg(LinkedHashMap linkedHashMap) {
        int i = 0;
        if (linkedHashMap.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!EffectDef_kpF3wsvz.efpUr((String) entry.getKey(), (String) entry.getValue())) {
                i++;
            }
        }
        return i;
    }
}
