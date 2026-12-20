package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Xml;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.lazy.layout.MediaCodec_iPX7E8r;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.playback.FrameStepManager;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class EffectDef_r20 implements IlLo4DoSu {
    public static volatile LP68i51 K9OlLG;
    public static PKZt48 LyrUgTu;
    public static PKZt48 VqSO4Lt;
    public static ExecutorService f6rOkeW;
    public static PKZt48 qLct9R1Ik;
    public static volatile Context wZgCypW;
    public static PKZt48 yzolvGg;
    public static final PoseTrack_I5TUgJER whjgU = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(10), false, 194861881);
    public static final uWihpkBN ezDzCv6 = new uWihpkBN(0.31006f, 0.31616f);
    public static final uWihpkBN ul9uLJUM = new uWihpkBN(0.34567f, 0.3585f);
    public static final uWihpkBN l844Z = new uWihpkBN(0.32168f, 0.33767f);
    public static final uWihpkBN UgSSdblux = new uWihpkBN(0.31271f, 0.32902f);
    public static final float[] HFMOOd6dn = {0.964212f, 1.0f, 0.825188f};
    public static final aHaHSh0H pCMOplmOO = new aHaHSh0H(2);
    public static final int[] ADIKda = {540, 720, 1080};
    public static final float[] AAWjF6fH = {1.0f, 1.25f, 1.5f, 2.0f};
    public static final a9 QVd7WzeM = new a9(18);
    public static final ak0 ETXmI = new ak0(9);

    public static void A05T2PMh(XmlPullParser xmlPullParser) {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final float AAWjF6fH(long j, long j2, GH189hEdB gH189hEdB, long j3) {
        return Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * ((j3 - j) / j2);
    }

    public static Map ABtCvv(hykPaUvU hykpauvu, Map map, long j, Timeline_DK9QFO dk9qfo, Graphics_vIPEtc6 vipetc6, QoGMi qoGMi) {
        map.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList UhKhm3qDn = UhKhm3qDn(hykpauvu, str, (List) entry.getValue(), j, dk9qfo, vipetc6, qoGMi);
            DataModel_yluye yluyeVar = UhKhm3qDn.isEmpty() ? null : new DataModel_yluye(str, UhKhm3qDn);
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public static final void ADIKda(float f, float f2, float f3, long j, GH189hEdB gH189hEdB) {
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        f6rOkeW2.AAWjF6fH(f3, f - f2);
        f6rOkeW2.ADIKda(f3 + f2, f);
        f6rOkeW2.ADIKda(f3, f + f2);
        f6rOkeW2.ADIKda(f3 - f2, f);
        f6rOkeW2.UgSSdblux();
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, null, 60);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x073a, code lost:
    
        if (r9.isEmpty() == false) goto L243;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BeCsUfuE(ArrayList arrayList, GLRender_lv1 lv1Var, ArrayList arrayList2, ArrayList arrayList3, float[] fArr, float[] fArr2, ArrayList arrayList4) {
        int i;
        LinkedHashMap linkedHashMap;
        iSrlW8ZYG isrlw8zyg;
        ArrayList arrayList5;
        eJHVUFP ejhvufp;
        ArrayList arrayList6;
        LinkedHashMap linkedHashMap2;
        HZG6iE9 hZG6iE9;
        iSrlW8ZYG isrlw8zyg2;
        ArrayList arrayList7;
        iSrlW8ZYG<wTvYD> isrlw8zyg3;
        ArrayList arrayList8;
        ArrayList UwABhz;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i2;
        YzEEgW9 yzEEgW9;
        List list;
        String str;
        List list2;
        String str2;
        if (arrayList.isEmpty()) {
            return;
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            linkedHashMap3.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        int size2 = arrayList2.size();
        iSrlW8ZYG isrlw8zyg4 = iSrlW8ZYG.ADIKda;
        if (size2 < 2) {
            arrayList7 = arrayList3;
            linkedHashMap = linkedHashMap3;
            iSrlW8ZYG isrlw8zyg5 = isrlw8zyg4;
            isrlw8zyg = isrlw8zyg5;
            i = 0;
            isrlw8zyg3 = isrlw8zyg5;
        } else {
            dLG4I dlg4i = (dLG4I) lv1Var.QVd7WzeM;
            i = 0;
            HZG6iE9 hZG6iE92 = (HZG6iE9) lv1Var.ETXmI;
            ArrayList arrayList11 = new ArrayList();
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                k2fALI6 k2fali6 = (k2fALI6) obj2;
                if (k2fali6.ul9uLJUM != null && ((Boolean) ((f1nT5) lv1Var.AAWjF6fH).invoke(P70L5.EdgpIq(k2fali6.f6rOkeW, linkedHashMap3))).booleanValue()) {
                    arrayList11.add(obj2);
                }
            }
            List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList11, new hmdnWs(24));
            if (pKfbhz1.size() < 2) {
                linkedHashMap = linkedHashMap3;
                arrayList5 = isrlw8zyg4;
                isrlw8zyg = arrayList5;
            } else {
                int size4 = pKfbhz1.size();
                int[] iArr = new int[size4];
                for (int i5 = 0; i5 < size4; i5++) {
                    iArr[i5] = i5;
                }
                ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                Iterator it = pKfbhz1.iterator();
                while (true) {
                    String str3 = "Required value was null.";
                    if (it.hasNext()) {
                        HbE13TyMD hbE13TyMD = ((k2fALI6) it.next()).ul9uLJUM;
                        if (hbE13TyMD == null) {
                            Analytics_hLre3N.wZgCypW("Required value was null.");
                            return;
                        }
                        arrayList12.add(new M9ngBI20g((ArrayList) hbE13TyMD.whjgU));
                    } else {
                        int size5 = pKfbhz1.size();
                        for (int i6 = 0; i6 < size5; i6++) {
                            int i7 = 0;
                            while (i7 < i6) {
                                int Ads_i8 = size5;
                                String str4 = str3;
                                if (EffectDef_wUzRf.nccOKIk2y(i6, iArr) != EffectDef_wUzRf.nccOKIk2y(i7, iArr)) {
                                    M9ngBI20g m9ngBI20g = (M9ngBI20g) arrayList12.get(i6);
                                    M9ngBI20g m9ngBI20g2 = (M9ngBI20g) arrayList12.get(i7);
                                    arrayList6 = arrayList12;
                                    ArrayList arrayList13 = m9ngBI20g.ul9uLJUM;
                                    isrlw8zyg2 = isrlw8zyg4;
                                    m9ngBI20g2.getClass();
                                    ArrayList arrayList14 = m9ngBI20g2.ul9uLJUM;
                                    linkedHashMap2 = linkedHashMap3;
                                    hZG6iE9 = hZG6iE92;
                                    double max = (Math.max(m9ngBI20g.l844Z, m9ngBI20g2.l844Z) * 9.999999747378752E-6d) + 0.05000000074505806d;
                                    int UI_i9 = 0;
                                    while (true) {
                                        if (UI_i9 >= 3) {
                                            ArrayList arrayList15 = new ArrayList(15);
                                            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(1, 2), new DataModel_yluye(2, 0), new DataModel_yluye(0, 1))) {
                                                int intValue = ((Number) yluyeVar.ADIKda).intValue();
                                                int intValue2 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                                arrayList15.add(M9ngBI20g.f6rOkeW((double[]) arrayList13.get(intValue), (double[]) arrayList13.get(intValue2)));
                                                arrayList15.add(M9ngBI20g.f6rOkeW((double[]) arrayList14.get(intValue), (double[]) arrayList14.get(intValue2)));
                                            }
                                            int size6 = arrayList13.size();
                                            int i10 = 0;
                                            while (i10 < size6) {
                                                Object obj3 = arrayList13.get(i10);
                                                i10++;
                                                double[] dArr = (double[]) obj3;
                                                int size7 = arrayList14.size();
                                                int i11 = 0;
                                                while (i11 < size7) {
                                                    Object obj4 = arrayList14.get(i11);
                                                    i11++;
                                                    arrayList15.add(M9ngBI20g.f6rOkeW(dArr, (double[]) obj4));
                                                    arrayList13 = arrayList13;
                                                }
                                            }
                                            Iterator it2 = arrayList15.iterator();
                                            it2.getClass();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    iArr[EffectDef_wUzRf.nccOKIk2y(i6, iArr)] = EffectDef_wUzRf.nccOKIk2y(i7, iArr);
                                                    break;
                                                }
                                                Object next = it2.next();
                                                next.getClass();
                                                double[] dArr2 = (double[]) next;
                                                double d = dArr2[0];
                                                double d2 = dArr2[1];
                                                double d3 = (d2 * d2) + (d * d);
                                                double d4 = dArr2[2];
                                                double sqrt = Math.sqrt((d4 * d4) + d3);
                                                if (sqrt >= 1.0E-9d) {
                                                    double[] dArr3 = new double[3];
                                                    int i12 = 0;
                                                    for (int i13 = 3; i12 < i13; i13 = 3) {
                                                        dArr3[i12] = dArr2[i12] / sqrt;
                                                        i12++;
                                                    }
                                                    DataModel_yluye whjgU2 = m9ngBI20g.whjgU(dArr3);
                                                    double doubleValue = ((Number) whjgU2.ADIKda).doubleValue();
                                                    double doubleValue2 = ((Number) whjgU2.AAWjF6fH).doubleValue();
                                                    DataModel_yluye whjgU3 = m9ngBI20g2.whjgU(dArr3);
                                                    double doubleValue3 = ((Number) whjgU3.ADIKda).doubleValue();
                                                    double doubleValue4 = ((Number) whjgU3.AAWjF6fH).doubleValue();
                                                    if (doubleValue2 >= doubleValue3 - max && doubleValue4 >= doubleValue - max) {
                                                    }
                                                }
                                            }
                                        } else if (m9ngBI20g.ezDzCv6[UI_i9] >= m9ngBI20g2.whjgU[UI_i9] - max && m9ngBI20g2.ezDzCv6[UI_i9] >= m9ngBI20g.whjgU[UI_i9] - max) {
                                            UI_i9++;
                                        }
                                    }
                                } else {
                                    arrayList6 = arrayList12;
                                    linkedHashMap2 = linkedHashMap3;
                                    hZG6iE9 = hZG6iE92;
                                    isrlw8zyg2 = isrlw8zyg4;
                                }
                                i7++;
                                size5 = Ads_i8;
                                str3 = str4;
                                arrayList12 = arrayList6;
                                isrlw8zyg4 = isrlw8zyg2;
                                linkedHashMap3 = linkedHashMap2;
                                hZG6iE92 = hZG6iE9;
                            }
                        }
                        String str5 = str3;
                        linkedHashMap = linkedHashMap3;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        isrlw8zyg = isrlw8zyg4;
                        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(pKfbhz1);
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        Iterator it3 = udFZ2CUi.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar = (vga4y9f) it3;
                            if (!vga4y9fVar.QVd7WzeM) {
                                break;
                            }
                            Object next2 = vga4y9fVar.next();
                            Integer valueOf = Integer.valueOf(EffectDef_wUzRf.nccOKIk2y(((Number) next2).intValue(), iArr));
                            Object obj5 = linkedHashMap4.get(valueOf);
                            if (obj5 == null) {
                                obj5 = new ArrayList();
                                linkedHashMap4.put(valueOf, obj5);
                            }
                            ((List) obj5).add(next2);
                        }
                        Collection<List> values = linkedHashMap4.values();
                        int i14 = 10;
                        ArrayList arrayList16 = new ArrayList(vughN.nRQYckxJL(values, 10));
                        for (List list3 : values) {
                            ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(list3, i14));
                            Iterator it4 = list3.iterator();
                            while (it4.hasNext()) {
                                arrayList17.add((k2fALI6) pKfbhz1.get(((Number) it4.next()).intValue()));
                            }
                            arrayList16.add(arrayList17);
                            i14 = 10;
                        }
                        ArrayList arrayList18 = new ArrayList();
                        int size8 = arrayList16.size();
                        int i15 = 0;
                        while (i15 < size8) {
                            Object obj6 = arrayList16.get(i15);
                            i15++;
                            if (((List) obj6).size() >= 2) {
                                arrayList18.add(obj6);
                            }
                        }
                        List<List> pKfbhz12 = BVWVeKmIb.pKfbhz1(arrayList18, new hmdnWs(25));
                        arrayList5 = new ArrayList();
                        for (List list4 : pKfbhz12) {
                            ArrayList arrayList19 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                            Iterator it5 = list4.iterator();
                            while (it5.hasNext()) {
                                arrayList19.add(((k2fALI6) it5.next()).f6rOkeW);
                            }
                            if (list4.size() > Math.min(4, 4)) {
                                ejhvufp = eJHVUFP.ADIKda;
                            } else {
                                if (!list4.isEmpty()) {
                                    Iterator it6 = list4.iterator();
                                    while (it6.hasNext()) {
                                        HbE13TyMD hbE13TyMD2 = ((k2fALI6) it6.next()).ul9uLJUM;
                                        if (hbE13TyMD2 != null) {
                                            if (!hbE13TyMD2.f6rOkeW(arrayList3).isEmpty()) {
                                                ejhvufp = eJHVUFP.AAWjF6fH;
                                                break;
                                            }
                                        } else {
                                            Analytics_hLre3N.wZgCypW(str5);
                                            return;
                                        }
                                    }
                                }
                                ejhvufp = !((Boolean) dlg4i.invoke(Integer.valueOf(list4.size()))).booleanValue() ? eJHVUFP.QVd7WzeM : null;
                            }
                            if (ejhvufp == null) {
                                arrayList5.add(new wTvYD(list4));
                            } else {
                                hZG6iE93.invoke(arrayList19, ejhvufp);
                            }
                        }
                    }
                }
            }
            arrayList7 = arrayList3;
            isrlw8zyg3 = arrayList5;
        }
        HashMap hashMap = new HashMap();
        for (wTvYD wtvyd : isrlw8zyg3) {
            String str6 = ((k2fALI6) BVWVeKmIb.Kw4VCW3(wtvyd.f6rOkeW)).f6rOkeW;
            List list5 = wtvyd.f6rOkeW;
            ArrayList arrayList20 = new ArrayList(vughN.nRQYckxJL(list5, 10));
            Iterator it7 = list5.iterator();
            while (it7.hasNext()) {
                arrayList20.add((wrznDVW) P70L5.EdgpIq(((k2fALI6) it7.next()).f6rOkeW, linkedHashMap));
            }
            hashMap.put(str6, arrayList20);
        }
        LinkedHashMap linkedHashMap5 = linkedHashMap;
        HashSet hashSet = new HashSet();
        Iterator<E> it8 = isrlw8zyg3.iterator();
        while (it8.hasNext()) {
            List list6 = ((wTvYD) it8.next()).f6rOkeW;
            ArrayList arrayList21 = new ArrayList(vughN.nRQYckxJL(list6, 10));
            Iterator it9 = list6.iterator();
            while (it9.hasNext()) {
                arrayList21.add(((k2fALI6) it9.next()).f6rOkeW);
            }
            kD6XDyk.rinpGNjq6(arrayList21, hashSet);
        }
        if (isrlw8zyg3.isEmpty()) {
            UwABhz = arrayList2;
            arrayList8 = UwABhz;
        } else {
            ArrayList arrayList22 = new ArrayList();
            int size9 = arrayList2.size();
            int i16 = i;
            while (i16 < size9) {
                Object obj7 = arrayList2.get(i16);
                i16++;
                if (!hashSet.contains(((k2fALI6) obj7).f6rOkeW)) {
                    arrayList22.add(obj7);
                }
            }
            arrayList8 = arrayList2;
            ArrayList arrayList23 = new ArrayList(vughN.nRQYckxJL(isrlw8zyg3, 10));
            for (wTvYD wtvyd2 : isrlw8zyg3) {
                wtvyd2.getClass();
                List list7 = wtvyd2.f6rOkeW;
                int size10 = list7.size();
                float[] fArr3 = new float[3];
                int i17 = i;
                for (int i18 = 3; i17 < i18; i18 = 3) {
                    double d5 = 0.0d;
                    while (list7.iterator().hasNext()) {
                        d5 += ((k2fALI6) r7.next()).ezDzCv6[i17];
                        i17 = i17;
                    }
                    int i19 = i17;
                    fArr3[i19] = ((float) d5) / size10;
                    i17 = i19 + 1;
                }
                arrayList23.add(new k2fALI6(((k2fALI6) BVWVeKmIb.Kw4VCW3(list7)).f6rOkeW, ((k2fALI6) BVWVeKmIb.Kw4VCW3(list7)).whjgU, fArr3, null));
            }
            UwABhz = BVWVeKmIb.UwABhz(arrayList23, arrayList22);
        }
        Xf9BNCqkM xf9BNCqkM = new Xf9BNCqkM(4, arrayList8);
        if (fArr.length == 3 && fArr2.length == 3) {
            float[] DVehOvVpO = vgE25n5N.DVehOvVpO(fArr, fArr2);
            int length = DVehOvVpO.length;
            for (int i20 = i; i20 < length; i20++) {
                if (Math.abs(DVehOvVpO[i20]) <= Float.MAX_VALUE) {
                }
            }
            int length2 = fArr2.length;
            for (int DataModel_i21 = i; DataModel_i21 < length2; DataModel_i21++) {
                if (fArr2[DataModel_i21] != TimelineKeyframeEngine.ezDzCv6) {
                    if (UwABhz.isEmpty()) {
                        List A05T2PMh = EffectDef_IbZHUkiv.A05T2PMh(arrayList3, fArr);
                        arrayList9 = new ArrayList(vughN.nRQYckxJL(A05T2PMh, 10));
                        Iterator it10 = A05T2PMh.iterator();
                        while (it10.hasNext()) {
                            arrayList9.add(new EWq0W((j7r8eGMa2) it10.next(), null, null, 6));
                        }
                    } else {
                        ArrayList arrayList24 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                        int size11 = arrayList7.size();
                        int i22 = i;
                        while (i22 < size11) {
                            Object obj8 = arrayList7.get(i22);
                            i22++;
                            Uyu850x6 uyu850x6 = (Uyu850x6) obj8;
                            arrayList24.add(new j7r8eGMa2(uyu850x6, isrlw8zyg, uyu850x6.UgSSdblux));
                        }
                        int[] iArr2 = {Math.max(96, arrayList7.size())};
                        Graphics_hp nccOKIk2y = EffectDef_IbZHUkiv.nccOKIk2y(arrayList24, iArr2);
                        ArrayList arrayList25 = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
                        int size12 = UwABhz.size();
                        int i23 = i;
                        while (i23 < size12) {
                            Object obj9 = UwABhz.get(i23);
                            i23++;
                            k2fALI6 k2fali62 = (k2fALI6) obj9;
                            HbE13TyMD hbE13TyMD3 = k2fali62.ul9uLJUM;
                            int i24 = 14;
                            if (hbE13TyMD3 == null) {
                                arrayList10 = UwABhz;
                                yzEEgW9 = new YzEEgW9(k2fali62, (cXT2gRp) null, (ArrayList) (false ? 1 : 0), i24);
                                i2 = size12;
                            } else {
                                arrayList10 = UwABhz;
                                int i25 = hbE13TyMD3.f6rOkeW;
                                List f6rOkeW2 = hbE13TyMD3.f6rOkeW(arrayList7);
                                i2 = size12;
                                if (f6rOkeW2.size() > i25) {
                                    xf9BNCqkM.invoke(k2fali62.f6rOkeW);
                                }
                                Set veVFw0SX = BVWVeKmIb.veVFw0SX(BVWVeKmIb.tDwmhV29(f6rOkeW2, i25));
                                yzEEgW9 = veVFw0SX.isEmpty() ? new YzEEgW9(k2fali62, (cXT2gRp) null, (ArrayList) (false ? 1 : 0), 14) : new YzEEgW9(k2fali62, new cXT2gRp(hbE13TyMD3, veVFw0SX, fArr), (ArrayList) hbE13TyMD3.ezDzCv6, 8);
                            }
                            arrayList25.add(yzEEgW9);
                            UwABhz = arrayList10;
                            size12 = i2;
                        }
                        ArrayList arrayList26 = new ArrayList();
                        EffectDef_IbZHUkiv.Je7HgT(fArr, fArr2, arrayList26, iArr2, xf9BNCqkM, nccOKIk2y, arrayList25);
                        ArrayList arrayList27 = new ArrayList();
                        int size13 = arrayList26.size();
                        int i26 = i;
                        while (i26 < size13) {
                            Object obj10 = arrayList26.get(i26);
                            i26++;
                            jled6n jled6nVar = ((EWq0W) obj10).ezDzCv6;
                            if (jled6nVar != null) {
                                arrayList27.add(jled6nVar);
                            }
                        }
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                        int size14 = arrayList27.size();
                        int i27 = i;
                        while (i27 < size14) {
                            Object obj11 = arrayList27.get(i27);
                            i27++;
                            cXT2gRp cxt2grp = ((jled6n) obj11).f6rOkeW;
                            Object obj12 = linkedHashMap6.get(cxt2grp);
                            if (obj12 == null) {
                                obj12 = new ArrayList();
                                linkedHashMap6.put(cxt2grp, obj12);
                            }
                            ((List) obj12).add(obj11);
                        }
                        for (Map.Entry entry : linkedHashMap6.entrySet()) {
                            cXT2gRp cxt2grp2 = (cXT2gRp) entry.getKey();
                            List list8 = (List) entry.getValue();
                            cxt2grp2.getClass();
                            list8.getClass();
                            cxt2grp2.ul9uLJUM = list8;
                        }
                        arrayList9 = arrayList26;
                    }
                    int size15 = arrayList9.size();
                    int i28 = i;
                    while (i28 < size15) {
                        Object obj13 = arrayList9.get(i28);
                        i28++;
                        EWq0W eWq0W = (EWq0W) obj13;
                        k2fALI6 k2fali63 = eWq0W.whjgU;
                        j7r8eGMa2 j7r8egma2 = eWq0W.f6rOkeW;
                        if (k2fali63 != null) {
                            if (j7r8egma2 == null || (str2 = j7r8egma2.f6rOkeW.f6rOkeW) == null) {
                                k2fali63.getClass();
                                str2 = k2fali63.f6rOkeW;
                            }
                            list = (List) hashMap.get(str2);
                        } else {
                            list = null;
                        }
                        if (list != null) {
                            Iterator it11 = list.iterator();
                            while (it11.hasNext()) {
                                arrayList4.add(new NNs2qiH1((wrznDVW) it11.next(), (List) null, (jled6n) null, list));
                            }
                        } else {
                            if (j7r8egma2 == null || (str = j7r8egma2.f6rOkeW.f6rOkeW) == null) {
                                k2fALI6 k2fali64 = eWq0W.whjgU;
                                k2fali64.getClass();
                                str = k2fali64.f6rOkeW;
                            }
                            wrznDVW wrzndvw = (wrznDVW) P70L5.EdgpIq(str, linkedHashMap5);
                            if (j7r8egma2 != null) {
                                list2 = j7r8egma2.whjgU;
                            }
                            list2 = null;
                            arrayList4.add(new NNs2qiH1(wrzndvw, list2, eWq0W.ezDzCv6, 8));
                        }
                    }
                    arrayList.clear();
                    arrayList7.clear();
                    arrayList8.clear();
                    return;
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
    }

    public static double[] CaRhJh1(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        for (int i = 0; i < 3; i++) {
            double d = dArr[i];
            while (d - dArr2[i] > 180.0d) {
                d -= 360.0d;
            }
            while (d - dArr2[i] < -180.0d) {
                d += 360.0d;
            }
            dArr3[i] = d;
        }
        return dArr3;
    }

    public static List DeqBrqJkz(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static void ETXmI(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static zrNQXmd EdgpIq(hykPaUvU hykpauvu, ArrayList arrayList, Map map, Map map2, long j) {
        map.getClass();
        map2.getClass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        kD6XDyk.rinpGNjq6(arrayList, linkedHashSet);
        linkedHashSet.addAll(map.keySet());
        linkedHashSet.addAll(map2.keySet());
        for (String str : linkedHashSet) {
            Float f = (Float) map.get(str);
            str.getClass();
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(hykpauvu.UgSSdblux(str, "blend:opacity"), j, f != null ? f.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            if (j8bBm6Bc < 1.0f) {
                hashMap.put(str, Float.valueOf(j8bBm6Bc));
            }
            Float f2 = (Float) map2.get(str);
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(hykpauvu.UgSSdblux(str, "blend:strength"), j, f2 != null ? f2.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            if (j8bBm6Bc2 < 1.0f) {
                hashMap2.put(str, Float.valueOf(j8bBm6Bc2));
            }
        }
        return new zrNQXmd(hashMap, hashMap2);
    }

    public static final void HFMOOd6dn(boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1066684987);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            PKZt48 IexGxNR = Ads_z ? EffectDef_ahYTF0COw.IexGxNR() : EffectDef_lr.YjE2wtb2();
            String irKhjQ = Ads_z ? clntcv2m.irKhjQ() : clntcv2m.HEa3aGKs();
            boolean z2 = ((i2 & Token.DOT) == 32) | ((i2 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new QVZ6rHbb6(i3, dlg4i, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            UgSSdblux(384, a9wpCYS, (OeH2scV0n) NypfFTf, IexGxNR, irKhjQ, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IAygZ(i, dlg4i, Ads_z);
        }
    }

    public static CG2OL92Z7 HyZdy(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        if (gs0LuPN != null) {
            Iterator AAWjF6fH2 = gs0LuPN.AAWjF6fH();
            while (AAWjF6fH2.hasNext()) {
                String str = (String) AAWjF6fH2.next();
                if (cg2ol92z7.VqSO4Lt >= 1024) {
                    break;
                }
                str.getClass();
                if (str.length() > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= str.length()) {
                            try {
                                qTFpCLH = w1oFEcp8(gs0LuPN.l844Z(str));
                            } catch (Throwable th) {
                                qTFpCLH = new DataModel_QTFpCLH(th);
                            }
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = null;
                            }
                            H2ruV h2ruV = (H2ruV) qTFpCLH;
                            if (h2ruV != null && Math.abs(h2ruV.f6rOkeW) <= Float.MAX_VALUE && Math.abs(h2ruV.whjgU) <= Float.MAX_VALUE && Math.abs(h2ruV.ezDzCv6) <= Float.MAX_VALUE) {
                                cg2ol92z7.put(str, h2ruV);
                            }
                        } else {
                            if (!Character.isDigit(str.charAt(i))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
        return cg2ol92z7.whjgU();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void IexGxNR(ArrayList arrayList, ArrayList arrayList2, float[] fArr) {
        if (arrayList.isEmpty()) {
            return;
        }
        int i = 12;
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i2 = 0;
        if (arrayList.size() == 1) {
            arrayList2.add(new NNs2qiH1((wrznDVW) ((DataModel_yluye) arrayList.get(0)).ADIKda, list, (jled6n) (objArr2 == true ? 1 : 0), i));
        } else {
            HashMap hashMap = new HashMap(arrayList.size() * 2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                wrznDVW wrzndvw = (wrznDVW) ((DataModel_yluye) obj).ADIKda;
                hashMap.put(wrzndvw.f6rOkeW, wrzndvw);
            }
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add((Uyu850x6) ((DataModel_yluye) obj2).AAWjF6fH);
            }
            for (j7r8eGMa2 j7r8egma2 : EffectDef_IbZHUkiv.A05T2PMh(arrayList3, fArr)) {
                wrznDVW wrzndvw2 = (wrznDVW) P70L5.EdgpIq(j7r8egma2.f6rOkeW.f6rOkeW, hashMap);
                List list2 = j7r8egma2.whjgU;
                if (list2.isEmpty()) {
                    list2 = null;
                }
                arrayList2.add(new NNs2qiH1(wrzndvw2, list2, (jled6n) (objArr == true ? 1 : 0), i));
            }
        }
        arrayList.clear();
    }

    public static ResolveInfo JDp16(Context context) {
        return context.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
    }

    public static final int Je7HgT(qBgseOMd qbgseomd) {
        int ezDzCv62;
        int i = qbgseomd.whjgU;
        int ezDzCv63 = qbgseomd.ezDzCv6(0);
        while (qbgseomd.whjgU != 0 && qbgseomd.ezDzCv6(0) == ezDzCv63) {
            qbgseomd.UgSSdblux(0, qbgseomd.ul9uLJUM());
            qbgseomd.l844Z(qbgseomd.whjgU - 1);
            int i2 = qbgseomd.whjgU;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int ezDzCv64 = qbgseomd.ezDzCv6(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int ezDzCv65 = qbgseomd.ezDzCv6(i6);
                if (i5 >= i2 || (ezDzCv62 = qbgseomd.ezDzCv6(i5)) <= ezDzCv65) {
                    if (ezDzCv65 > ezDzCv64) {
                        qbgseomd.UgSSdblux(i4, ezDzCv65);
                        qbgseomd.UgSSdblux(i6, ezDzCv64);
                        i4 = i6;
                    }
                } else if (ezDzCv62 > ezDzCv64) {
                    qbgseomd.UgSSdblux(i4, ezDzCv62);
                    qbgseomd.UgSSdblux(i5, ezDzCv64);
                    i4 = i5;
                }
            }
        }
        return ezDzCv63;
    }

    public static boolean K9OlLG(wrznDVW wrzndvw) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        return ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof xnXlp) || (bR5hKZl9 instanceof CHcog)) ? false : true;
    }

    public static final double LjzdkTaiR(RjEJB rjEJB, int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? rjEJB.HFMOOd6dn : rjEJB.UgSSdblux : rjEJB.l844Z : rjEJB.ul9uLJUM : rjEJB.ezDzCv6 : rjEJB.whjgU;
    }

    public static final void LyrUgTu(qBgseOMd qbgseomd, int i) {
        if (qbgseomd.whjgU == 0 || !(qbgseomd.ezDzCv6(0) == i || qbgseomd.ezDzCv6(qbgseomd.whjgU - 1) == i)) {
            int i2 = qbgseomd.whjgU;
            qbgseomd.f6rOkeW(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int ezDzCv62 = qbgseomd.ezDzCv6(i3);
                if (i <= ezDzCv62) {
                    break;
                }
                qbgseomd.UgSSdblux(i2, ezDzCv62);
                i2 = i3;
            }
            qbgseomd.UgSSdblux(i2, i);
        }
    }

    public static final float NypfFTf(Gs0LuPN gs0LuPN, String str, float f, float f2) {
        float ETXmI2 = (float) gs0LuPN.ETXmI(str, f);
        return Math.abs(ETXmI2) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(ETXmI2, TimelineKeyframeEngine.ezDzCv6, f2) : f;
    }

    public static String Nz1TwXGk(ZplQt zplQt) {
        if (zplQt instanceof uLOvAxv) {
            return "image/*";
        }
        if (zplQt instanceof uRaX9pM) {
            return "video/*";
        }
        if (zplQt instanceof JYBLzDpb) {
            return null;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TQP7T1A O6GpiiET(Context context) {
        ProviderInfo providerInfo;
        XuDD69K2 xuDD69K2;
        ApplicationInfo applicationInfo;
        int i = 18;
        Model3D_ts1 zgdh6 = Build.VERSION.SDK_INT >= 28 ? new zGdh6(i) : new Model3D_ts1(i);
        PackageManager packageManager = context.getPackageManager();
        EffectDef_merbN6e.v1apS(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] K9OlLG2 = zgdh6.K9OlLG(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : K9OlLG2) {
                    arrayList.add(signature.toByteArray());
                }
                xuDD69K2 = new XuDD69K2(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (xuDD69K2 != null) {
                return null;
            }
            return new TQP7T1A(new xMZZR(context, xuDD69K2));
        }
        xuDD69K2 = null;
        if (xuDD69K2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(ARK7g aRK7g, xxxBs8 xxxbs8, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z2;
        xxxBs8 xxxbs82;
        boolean z3;
        d1j8kzvbl v1apS;
        String GLMjA;
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        boolean HFMOOd6dn2;
        Object NypfFTf;
        int hashCode;
        int ordinal;
        long j;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(2018002144);
        int i3 = (a9wpCYS2.l844Z(aRK7g.ordinal()) ? 4 : 2) | i;
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 384) == 0) {
            z2 = Ads_z;
            i4 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH;
            int i6 = 1;
            if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) == 146)) {
                a9wpCYS2.VIhQS3();
                xxxbs82 = xxxbs8;
                z3 = z2;
            } else {
                boolean Ads_z4 = i5 != 0 ? false : z2;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                pBzAaf7u nxY6Wnl = AudioDecodeAAC_Merged.nxY6Wnl(aRK7g);
                clntcv2m.getClass();
                int ordinal2 = nxY6Wnl.ordinal();
                if (ordinal2 == 0) {
                    GLMjA = clntcv2m.GLMjA();
                } else if (ordinal2 == 1) {
                    GLMjA = clntcv2m.Xd8uE();
                } else if (ordinal2 == 2) {
                    GLMjA = clntcv2m.GqsTokQyP();
                } else {
                    if (ordinal2 != 3) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                    GLMjA = clntcv2m.jaf6vzc1U();
                }
                String str = GLMjA;
                String DeqBrqJkz = AudioDecodeAAC_Merged.DeqBrqJkz(nxY6Wnl, clntcv2m);
                int ordinal3 = nxY6Wnl.ordinal();
                if (ordinal3 == 0) {
                    DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                    long j2 = XcKdE5p6S.LjzdkTaiR;
                    yluyeVar = new DataModel_yluye(new FLGa5(Timeline_an1.HyZdy(0.18f, XcKdE5p6S.QVd7WzeM, j2)), new FLGa5(j2));
                } else if (ordinal3 != 1) {
                    if (ordinal3 == 2) {
                        yluyeVar2 = new DataModel_yluye(new FLGa5(XcKdE5p6S.qLct9R1Ik), new FLGa5(XcKdE5p6S.nxY6Wnl));
                    } else {
                        if (ordinal3 != 3) {
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                        yluyeVar2 = new DataModel_yluye(new FLGa5(XcKdE5p6S.wG8XtF), new FLGa5(XcKdE5p6S.YjE2wtb2));
                    }
                    long j3 = ((FLGa5) yluyeVar2.ADIKda).f6rOkeW;
                    long j4 = ((FLGa5) yluyeVar2.AAWjF6fH).f6rOkeW;
                    float f = !Ads_z4 ? 10.0f : 12.0f;
                    tjvwl f6rOkeW2 = kw71SC.f6rOkeW(50);
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(ag92vGOx1, j3, f6rOkeW2);
                    HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str) | a9wpCYS2.HFMOOd6dn(DeqBrqJkz);
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new QWMqfsBp(str, DeqBrqJkz, i6);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_JJERC.f6rOkeW(whjgU2, true, (dLG4I) NypfFTf), !Ads_z4 ? 6.0f : 8.0f, !Ads_z4 ? 2.0f : 3.0f);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                    hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                    ordinal = nxY6Wnl.ordinal();
                    if (ordinal != 0) {
                        j = j4;
                        a9wpCYS2.rinpGNjq6(742781037);
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, K1RHrz.wZgCypW(ag92vGOx1, f), j, a9wpCYS2, 48, 0);
                        a9wpCYS2.VqSO4Lt(false);
                    } else if (ordinal == 1) {
                        j = j4;
                        a9wpCYS2.rinpGNjq6(-1638603746);
                        EffectDef_vg0.QVd7WzeM(null, f, a9wpCYS2, 0, 1);
                        a9wpCYS2.VqSO4Lt(false);
                    } else if (ordinal == 2) {
                        j = j4;
                        a9wpCYS2.rinpGNjq6(742957613);
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_mkhcLAB.udFZ2CUi(), null, K1RHrz.wZgCypW(ag92vGOx1, f), j, a9wpCYS2, 48, 0);
                        a9wpCYS2.VqSO4Lt(false);
                    } else {
                        if (ordinal != 3) {
                            throw lwH0w.UgSSdblux(-1638608583, a9wpCYS2, false);
                        }
                        a9wpCYS2.rinpGNjq6(743073677);
                        PKZt48 pKZt48 = EffectDef_ts0.qLct9R1Ik;
                        if (pKZt48 == null) {
                            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Block", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i7 = eYdkT.f6rOkeW;
                            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                            oL8HshFc HFMOOd6dn3 = x81uH1X.HFMOOd6dn(12.0f, 2.0f);
                            HFMOOd6dn3.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            HFMOOd6dn3.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
                            HFMOOd6dn3.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
                            HFMOOd6dn3.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
                            HFMOOd6dn3.ezDzCv6();
                            HFMOOd6dn3.AAWjF6fH(4.0f, 12.0f);
                            HFMOOd6dn3.l844Z(TimelineKeyframeEngine.ezDzCv6, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
                            HFMOOd6dn3.l844Z(1.85f, TimelineKeyframeEngine.ezDzCv6, 3.55f, 0.63f, 4.9f, 1.69f);
                            HFMOOd6dn3.pCMOplmOO(5.69f, 16.9f);
                            HFMOOd6dn3.ul9uLJUM(4.63f, 15.55f, 4.0f, 13.85f, 4.0f, 12.0f);
                            HFMOOd6dn3.ezDzCv6();
                            HFMOOd6dn3.AAWjF6fH(12.0f, 20.0f);
                            HFMOOd6dn3.l844Z(-1.85f, TimelineKeyframeEngine.ezDzCv6, -3.55f, -0.63f, -4.9f, -1.69f);
                            HFMOOd6dn3.pCMOplmOO(18.31f, 7.1f);
                            HFMOOd6dn3.ul9uLJUM(19.37f, 8.45f, 20.0f, 10.15f, 20.0f, 12.0f);
                            HFMOOd6dn3.l844Z(TimelineKeyframeEngine.ezDzCv6, 4.42f, -3.58f, 8.0f, -8.0f, 8.0f);
                            HFMOOd6dn3.ezDzCv6();
                            d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn3.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                            pKZt48 = d5fsfvv1s.whjgU();
                            EffectDef_ts0.qLct9R1Ik = pKZt48;
                        }
                        j = j4;
                        PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, f), j, a9wpCYS2, 48, 0);
                        a9wpCYS2.VqSO4Lt(false);
                    }
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 4.0f));
                    PoseTrack_SOH0xex.whjgU(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(!Ads_z4 ? 10 : 11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1572864, 24576, 245674);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(true);
                    z3 = Ads_z4;
                    xxxbs82 = ag92vGOx1;
                } else {
                    DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                    long j5 = XcKdE5p6S.JDp16;
                    yluyeVar = new DataModel_yluye(new FLGa5(Timeline_an1.HyZdy(0.18f, XcKdE5p6S.QVd7WzeM, j5)), new FLGa5(j5));
                }
                yluyeVar2 = yluyeVar;
                long j32 = ((FLGa5) yluyeVar2.ADIKda).f6rOkeW;
                long j42 = ((FLGa5) yluyeVar2.AAWjF6fH).f6rOkeW;
                if (!Ads_z4) {
                }
                tjvwl f6rOkeW22 = kw71SC.f6rOkeW(50);
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                xxxBs8 whjgU22 = MediaCodec_X5PRUel.whjgU(ag92vGOx12, j32, f6rOkeW22);
                HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str) | a9wpCYS2.HFMOOd6dn(DeqBrqJkz);
                NypfFTf = a9wpCYS2.NypfFTf();
                if (!HFMOOd6dn2) {
                }
                NypfFTf = new QWMqfsBp(str, DeqBrqJkz, i6);
                a9wpCYS2.IlzY9q(NypfFTf);
                xxxBs8 wZgCypW22 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_JJERC.f6rOkeW(whjgU22, true, (dLG4I) NypfFTf), !Ads_z4 ? 6.0f : 8.0f, !Ads_z4 ? 2.0f : 3.0f);
                wf0ukyY f6rOkeW32 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg22 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW22);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW32);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg22);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (!a9wpCYS2.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
                ordinal = nxY6Wnl.ordinal();
                if (ordinal != 0) {
                }
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx12, 4.0f));
                PoseTrack_SOH0xex.whjgU(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(!Ads_z4 ? 10 : 11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1572864, 24576, 245674);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                z3 = Ads_z4;
                xxxbs82 = ag92vGOx12;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new LW0A6sh(aRK7g, xxxbs82, z3, i, i2, 0);
                return;
            }
            return;
        }
        z2 = Ads_z;
        int i62 = 1;
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) == 146)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static List QsFrG(List list) {
        Set rj2oTU = rj2oTU(list);
        if (rj2oTU.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (rj2oTU.contains(wrzndvw.f6rOkeW)) {
                wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, true, null, 1572863);
            }
            arrayList.add(wrzndvw);
        }
        return arrayList;
    }

    public static final void UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        FrameStepManager.observeFrameStepMode();
        a9wpCYS.tGbU5au(-100820107);
        int i2 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        int i3 = i2 | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 attachSimpleClickModifier = FrameStepManager.attachSimpleClickModifier(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 36.0f), kw71SC.f6rOkeW), Ads_z, null, null, oeH2scV0n, 14);
            boolean z2 = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new kBLQA7O(str, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(attachSimpleClickModifier, false, (dLG4I) NypfFTf);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf, a9wpCYS, (i3 & 14) | 432, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new keItQ(pKZt48, str, Ads_z, oeH2scV0n, i, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x034d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02e1  */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList UhKhm3qDn(hykPaUvU hykpauvu, String str, List list, long j, Timeline_DK9QFO dk9qfo, Graphics_vIPEtc6 vipetc6, QoGMi qoGMi) {
        ArrayList arrayList;
        ArrayList arrayList2;
        WorkMgr_kKz4q kkz4q;
        Iterator it;
        int i;
        Xke4AdRM xke4AdRM;
        Xke4AdRM xke4AdRM2;
        HashMap hashMap;
        Float f;
        String str2;
        List list2;
        Iterator it2;
        ?? linkedHashMap;
        Object obj;
        hykpauvu.getClass();
        str.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                HyAptSK hyAptSK = (HyAptSK) it3.next();
                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                if (JmgJQgjg.ADIKda(hyAptSK.whjgU)) {
                    arrayList = EffectShapeDefinitions.wZgCypW(list);
                    break;
                }
            }
        }
        arrayList = null;
        WorkMgr_kKz4q K9OlLG2 = list.isEmpty() ? null : EffectDef_z3JbSK.K9OlLG(qoGMi, hykpauvu, str, j, dk9qfo);
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list.iterator();
        int i2 = 0;
        while (it4.hasNext()) {
            Object next = it4.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            HyAptSK hyAptSK2 = (HyAptSK) next;
            if ((arrayList != null ? (IVy471p) arrayList.get(i2) : null) != IVy471p.QVd7WzeM) {
                boolean Ads_z = hyAptSK2.ezDzCv6;
                Map map = hyAptSK2.l844Z;
                if (Ads_z) {
                    List list3 = EffectDef_X5eGk7w.f6rOkeW;
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                    if (whjgU2 != null) {
                        if (!whjgU2.ul9uLJUM() || whjgU2.qLct9R1Ik == rNQUL1DZ.CONTROL) {
                            whjgU2 = null;
                        }
                        if (whjgU2 != null) {
                            List list4 = whjgU2.K9OlLG;
                            List<uPO8W> list5 = whjgU2.ul9uLJUM;
                            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list5, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                            for (uPO8W upo8w : list5) {
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                linkedHashMap3.put(upo8w.f6rOkeW, Float.valueOf(Timeline_t78RT.rGxYDgGQl(hykpauvu, str, hyAptSK2.f6rOkeW, upo8w, j, dk9qfo)));
                                it4 = it4;
                                map = map;
                                whjgU2 = whjgU2;
                                linkedHashMap2 = linkedHashMap3;
                                arrayList = arrayList;
                                list4 = list4;
                                list5 = list5;
                            }
                            Map map2 = map;
                            List list6 = list4;
                            List list7 = list5;
                            LinkedHashMap linkedHashMap4 = linkedHashMap2;
                            arrayList2 = arrayList;
                            it = it4;
                            xke4AdRM = null;
                            ObpsH obpsH = whjgU2;
                            if (K9OlLG2 == null) {
                                kkz4q = K9OlLG2;
                                hashMap = linkedHashMap4;
                            } else {
                                String str3 = hyAptSK2.f6rOkeW;
                                Map map3 = (Map) K9OlLG2.AAWjF6fH;
                                str3.getClass();
                                if (((Set) K9OlLG2.QVd7WzeM).contains(str3)) {
                                    Float f2 = (Float) map3.get(str3.concat("/$on#"));
                                    if ((f2 != null ? f2.floatValue() : TimelineKeyframeEngine.ezDzCv6) < 0.5f) {
                                        kkz4q = K9OlLG2;
                                        hashMap = null;
                                        if (hashMap == null) {
                                            i = i3;
                                            xke4AdRM2 = xke4AdRM;
                                            if (xke4AdRM2 == null) {
                                                arrayList3.add(xke4AdRM2);
                                            }
                                            it4 = it;
                                            i2 = i;
                                            arrayList = arrayList2;
                                            K9OlLG2 = kkz4q;
                                        }
                                    }
                                }
                                if (map3.isEmpty()) {
                                    kkz4q = K9OlLG2;
                                } else {
                                    Iterator it5 = list7.iterator();
                                    HashMap hashMap2 = null;
                                    while (it5.hasNext()) {
                                        uPO8W upo8w2 = (uPO8W) it5.next();
                                        String str4 = upo8w2.f6rOkeW;
                                        float f3 = upo8w2.l844Z;
                                        float f4 = upo8w2.ul9uLJUM;
                                        Iterator it6 = it5;
                                        WorkMgr_kKz4q kkz4q2 = K9OlLG2;
                                        Float f5 = (Float) map3.get(Timeline_t78RT.lfEweIeJ(str3, str4, false));
                                        float floatValue = f5 != null ? f5.floatValue() : 0.0f;
                                        Float f6 = (Float) map3.get(Timeline_t78RT.lfEweIeJ(str3, str4, true));
                                        float floatValue2 = floatValue + (f6 != null ? f6.floatValue() : 0.0f);
                                        if (floatValue2 == TimelineKeyframeEngine.ezDzCv6 || (f = (Float) linkedHashMap4.get(str4)) == null) {
                                            str2 = str3;
                                        } else {
                                            float floatValue3 = f.floatValue();
                                            float UI_f7 = floatValue3 + floatValue2;
                                            str2 = str3;
                                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UI_f7, Math.min(f4, f3), Math.max(f4, f3));
                                            if (j8bBm6Bc != floatValue3) {
                                                if (hashMap2 == null) {
                                                    hashMap2 = new HashMap(linkedHashMap4);
                                                }
                                                hashMap2.put(str4, Float.valueOf(j8bBm6Bc));
                                            }
                                        }
                                        it5 = it6;
                                        K9OlLG2 = kkz4q2;
                                        str3 = str2;
                                    }
                                    kkz4q = K9OlLG2;
                                    if (hashMap2 != null) {
                                        hashMap = hashMap2;
                                        if (hashMap == null) {
                                        }
                                    }
                                }
                                hashMap = linkedHashMap4;
                                if (hashMap == null) {
                                }
                            }
                            MediaCodec_y40 y40Var = obpsH.VqSO4Lt;
                            if (y40Var == null || vipetc6 == null) {
                                i = i3;
                            } else {
                                String str5 = (String) map2.get("audioLayer");
                                fMqRtYF0 fmqrtyf0 = (fMqRtYF0) ((dLG4I) y40Var.AAWjF6fH).invoke(hashMap);
                                pv pvVar = (pv) vipetc6.yzolvGg;
                                gUgBW1mY gugbw1my = (gUgBW1mY) vipetc6.LyrUgTu;
                                fmqrtyf0.getClass();
                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(fmqrtyf0.ezDzCv6, 1, 256);
                                wrznDVW LjzdkTaiR = vipetc6.LjzdkTaiR(str, str5);
                                if (LjzdkTaiR == null) {
                                    list2 = Graphics_vIPEtc6.v1apS(Nz1TwXGk);
                                } else {
                                    BR5hKZl9 bR5hKZl9 = LjzdkTaiR.ul9uLJUM;
                                    String str6 = bR5hKZl9 instanceof hXQHzPE1 ? ((hXQHzPE1) bR5hKZl9).whjgU : bR5hKZl9 instanceof FLGIkr ? ((FLGIkr) bR5hKZl9).whjgU : null;
                                    if (str6 == null) {
                                        list2 = Graphics_vIPEtc6.v1apS(Nz1TwXGk);
                                    } else {
                                        i = i3;
                                        if (j >= LjzdkTaiR.pCMOplmOO) {
                                            long j2 = LjzdkTaiR.ADIKda;
                                            if (j2 <= 0 || j < j2) {
                                                long vm8bbaTX = Timeline_t78RT.vm8bbaTX((hykPaUvU) vipetc6.AAWjF6fH, LjzdkTaiR, j);
                                                oAimUx oaimux = new oAimUx(str6, vm8bbaTX, fmqrtyf0);
                                                gugbw1my.DeqBrqJkz();
                                                try {
                                                    List list8 = (List) pvVar.ul9uLJUM(oaimux);
                                                    if (list8 != null) {
                                                        list2 = list8;
                                                    } else {
                                                        WM98S7JRC f6rOkeW2 = ((Iq5AhYq) vipetc6.QVd7WzeM).f6rOkeW(str6);
                                                        if (f6rOkeW2 != null) {
                                                            gugbw1my = (gUgBW1mY) vipetc6.wZgCypW;
                                                            gugbw1my.DeqBrqJkz();
                                                            try {
                                                                float[] fArr = ErZKi.f6rOkeW;
                                                                float[] f6rOkeW3 = ErZKi.f6rOkeW(f6rOkeW2, vm8bbaTX, fmqrtyf0, (MediaCodec_khwFzL) vipetc6.ETXmI);
                                                                gugbw1my.A05T2PMh();
                                                                list2 = vgE25n5N.Wfzx5PyIL(f6rOkeW3);
                                                                gugbw1my.DeqBrqJkz();
                                                                try {
                                                                    pvVar.UgSSdblux(oaimux, list2);
                                                                } finally {
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (list6 != null || !list6.isEmpty()) {
                                                        it2 = list6.iterator();
                                                        while (it2.hasNext()) {
                                                            if (((kGSD9xLP) it2.next()).l844Z != null) {
                                                                linkedHashMap = new LinkedHashMap();
                                                                for (Map.Entry entry : map2.entrySet()) {
                                                                    String str7 = (String) entry.getKey();
                                                                    str7.getClass();
                                                                    Iterator it7 = list6.iterator();
                                                                    while (true) {
                                                                        if (!it7.hasNext()) {
                                                                            obj = null;
                                                                            break;
                                                                        }
                                                                        obj = it7.next();
                                                                        if (EffectDef_kpF3wsvz.efpUr(((kGSD9xLP) obj).f6rOkeW, str7)) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    kGSD9xLP kgsd9xlp = (kGSD9xLP) obj;
                                                                    if (kgsd9xlp == null || kgsd9xlp.f6rOkeW(hashMap, obpsH)) {
                                                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                                                    }
                                                                }
                                                                xke4AdRM2 = new Xke4AdRM(obpsH.f6rOkeW, list2, hashMap, linkedHashMap);
                                                                if (xke4AdRM2 == null) {
                                                                }
                                                                it4 = it;
                                                                i2 = i;
                                                                arrayList = arrayList2;
                                                                K9OlLG2 = kkz4q;
                                                            }
                                                        }
                                                    }
                                                    linkedHashMap = map2;
                                                    xke4AdRM2 = new Xke4AdRM(obpsH.f6rOkeW, list2, hashMap, linkedHashMap);
                                                    if (xke4AdRM2 == null) {
                                                    }
                                                    it4 = it;
                                                    i2 = i;
                                                    arrayList = arrayList2;
                                                    K9OlLG2 = kkz4q;
                                                } finally {
                                                }
                                            }
                                        }
                                        list2 = Graphics_vIPEtc6.v1apS(Nz1TwXGk);
                                        if (list6 != null) {
                                        }
                                        it2 = list6.iterator();
                                        while (it2.hasNext()) {
                                        }
                                        linkedHashMap = map2;
                                        xke4AdRM2 = new Xke4AdRM(obpsH.f6rOkeW, list2, hashMap, linkedHashMap);
                                        if (xke4AdRM2 == null) {
                                        }
                                        it4 = it;
                                        i2 = i;
                                        arrayList = arrayList2;
                                        K9OlLG2 = kkz4q;
                                    }
                                }
                                i = i3;
                                if (list6 != null) {
                                }
                                it2 = list6.iterator();
                                while (it2.hasNext()) {
                                }
                                linkedHashMap = map2;
                                xke4AdRM2 = new Xke4AdRM(obpsH.f6rOkeW, list2, hashMap, linkedHashMap);
                                if (xke4AdRM2 == null) {
                                }
                                it4 = it;
                                i2 = i;
                                arrayList = arrayList2;
                                K9OlLG2 = kkz4q;
                            }
                            list2 = null;
                            if (list6 != null) {
                            }
                            it2 = list6.iterator();
                            while (it2.hasNext()) {
                            }
                            linkedHashMap = map2;
                            xke4AdRM2 = new Xke4AdRM(obpsH.f6rOkeW, list2, hashMap, linkedHashMap);
                            if (xke4AdRM2 == null) {
                            }
                            it4 = it;
                            i2 = i;
                            arrayList = arrayList2;
                            K9OlLG2 = kkz4q;
                        }
                    }
                    arrayList2 = arrayList;
                    kkz4q = K9OlLG2;
                    it = it4;
                    i = i3;
                    xke4AdRM = null;
                    xke4AdRM2 = xke4AdRM;
                    if (xke4AdRM2 == null) {
                    }
                    it4 = it;
                    i2 = i;
                    arrayList = arrayList2;
                    K9OlLG2 = kkz4q;
                }
            }
            arrayList2 = arrayList;
            kkz4q = K9OlLG2;
            it = it4;
            i = i3;
            xke4AdRM2 = null;
            if (xke4AdRM2 == null) {
            }
            it4 = it;
            i2 = i;
            arrayList = arrayList2;
            K9OlLG2 = kkz4q;
        }
        return arrayList3;
    }

    public static String VIhQS3() {
        LP68i51 lP68i51 = K9OlLG;
        if (lP68i51 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lP68i51.f6rOkeW);
        if (!FrFCZD.M2b6zB(lP68i51.ezDzCv6)) {
            sb.append(" — ");
            sb.append(lP68i51.ezDzCv6);
        }
        if (!FrFCZD.M2b6zB(lP68i51.whjgU) && !FrFCZD.UhKhm3qDn(lP68i51.f6rOkeW, lP68i51.whjgU, true)) {
            sb.append(" (");
            sb.append(lP68i51.whjgU);
            sb.append(')');
        }
        return sb.toString();
    }

    public static boolean VqSO4Lt(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        return ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1)) ? false : true;
    }

    public static final String[] YjE2wtb2(tLUJ8LA tluj8la) {
        tluj8la.getClass();
        return (String[]) ((CFBa68) tluj8la).whjgU.toArray(new String[0]);
    }

    public static double[] efpUr(double[] dArr, double[] dArr2) {
        double atan2 = Math.atan2(-dArr[6], Math.hypot(dArr[0], dArr[3]));
        double atan22 = Math.atan2(dArr[3], dArr[0]) * 57.29577951308232d;
        double d = atan2 * 57.29577951308232d;
        double atan23 = Math.atan2(dArr[7], dArr[8]) * 57.29577951308232d;
        double[] dArr3 = {atan22, d, atan23};
        double[] dArr4 = {atan22 + 180.0d, 180.0d - d, atan23 + 180.0d};
        if (dArr2 == null) {
            return CaRhJh1(dArr3, new double[]{0.0d, 0.0d, 0.0d});
        }
        double[] CaRhJh1 = CaRhJh1(dArr3, dArr2);
        double[] CaRhJh12 = CaRhJh1(dArr4, dArr2);
        return nccOKIk2y(dArr2, CaRhJh1) <= nccOKIk2y(dArr2, CaRhJh12) ? CaRhJh1 : CaRhJh12;
    }

    public static final void ezDzCv6(final Model3D_eCfmV ecfmv, final long j, final long j2, final int i, final boolean Ads_z, final dLG4I dlg4i, final dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        Ag92vGOx1 ag92vGOx1;
        float f;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-854164187);
        int i3 = i2 | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.UgSSdblux(j) ? 32 : 16) | (a9wpCYS2.UgSSdblux(j2) ? 256 : Token.CATCH) | (a9wpCYS2.l844Z(i) ? 2048 : 1024) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 16384 : 8192) | (a9wpCYS2.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.ADIKda(dlg4i2) ? 1048576 : 524288);
        if (a9wpCYS2.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            double d = 1000.0d / (i < 1 ? 1 : i);
            long j3 = j2 - j;
            if (j3 < 1) {
                j3 = 1;
            }
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.94f), EffectDef_vg0.l844Z)), 6.0f, 2.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            HFMOOd6dn(Ads_z, dlg4i, a9wpCYS2, (i3 >> 12) & Token.VAR);
            boolean ezDzCv62 = ((i3 & Token.DOT) == 32) | a9wpCYS2.ezDzCv6(d) | ((i3 & 896) == 256);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (ezDzCv62 || NypfFTf == FIgRr.f6rOkeW) {
                ag92vGOx1 = ag92vGOx12;
                f = 1.0f;
                NypfFTf = new QABrk(j, d, j2, 1);
                a9wpCYS2.IlzY9q(NypfFTf);
            } else {
                ag92vGOx1 = ag92vGOx12;
                f = 1.0f;
            }
            int i4 = i3 << 3;
            pCMOplmOO(ecfmv, iSrlW8ZYG.ADIKda, j, j3, null, null, (dLG4I) ((igZqu) NypfFTf), dlg4i2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(new LayoutWeightElement(f, true), 6.0f, TimelineKeyframeEngine.ezDzCv6, 2), null, a9wpCYS2, (i3 & 14) | 221232 | (i4 & 896) | (i4 & 29360128), 512);
            PoseTrack_SOH0xex.whjgU(TimelineKeyframeEngine.rDKpR1(i, ecfmv.ezDzCv6).toString(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, 6.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(j, j2, i, Ads_z, dlg4i, dlg4i2, i2) { // from class: xi27V
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ dLG4I wZgCypW;
                public final /* synthetic */ boolean yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_r20.ezDzCv6(Model3D_eCfmV.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final CFBa68 f6rOkeW(String str) {
        return new CFBa68(MediaCodec_L8WylxF6.O6GpiiET(str));
    }

    public static ResolveInfo j8bBm6Bc(Context context) {
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static PO8ff jFnKp(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            A05T2PMh(xmlResourceParser);
            return null;
        }
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), BzknUw7s.whjgU);
        String string = obtainAttributes.getString(0);
        String string2 = obtainAttributes.getString(5);
        String string3 = obtainAttributes.getString(6);
        String string4 = obtainAttributes.getString(2);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        int integer = obtainAttributes.getInteger(3, 1);
        int integer2 = obtainAttributes.getInteger(4, 500);
        String string5 = obtainAttributes.getString(7);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                A05T2PMh(xmlResourceParser);
            }
            List DeqBrqJkz = DeqBrqJkz(resources, resourceId);
            return new MpeoilIt0(new XuDD69K2(string, string2, string3, DeqBrqJkz), string4 != null ? new XuDD69K2(string, string2, string4, DeqBrqJkz) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), BzknUw7s.ezDzCv6);
                    int i = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, 400);
                    boolean Ads_z = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i2 = obtainAttributes2.hasValue(9) ? 9 : 3;
                    String string6 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                    int i3 = obtainAttributes2.getInt(i2, 0);
                    int i4 = obtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = obtainAttributes2.getResourceId(i4, 0);
                    String string7 = obtainAttributes2.getString(i4);
                    obtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        A05T2PMh(xmlResourceParser);
                    }
                    arrayList.add(new fXh7NLQT(i, i3, resourceId2, string7, string6, Ads_z));
                } else {
                    A05T2PMh(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new OBIHl((fXh7NLQT[]) arrayList.toArray(new fXh7NLQT[0]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0127, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012a, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0838 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x04c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x03a7 A[Catch: all -> 0x03ab, TryCatch #6 {all -> 0x03ab, blocks: (B:455:0x039e, B:459:0x03a3, B:461:0x03a7, B:470:0x0399, B:479:0x03be, B:481:0x03ce, B:483:0x03e5, B:488:0x03ec, B:492:0x03f4, B:494:0x0405, B:496:0x041e, B:501:0x0426, B:405:0x043d), top: B:458:0x03a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.util.ArrayList] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_gUo9vfan kYyJL6z(Gs0LuPN gs0LuPN) {
        owCtUf owctuf;
        Gs0LuPN gs0LuPN2;
        Gs0LuPN gs0LuPN3;
        String str;
        String str2;
        String str3;
        vIMA6 vima6;
        String str4;
        PoseTrack_p9iBoa4Xc p9iboa4xc;
        String str5;
        PoseTrack_p9iBoa4Xc p9iboa4xc2;
        String str6;
        float f;
        boolean Ads_z;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i;
        String str13;
        String str14;
        owCtUf owctuf2;
        String str15;
        String str16;
        Object qTFpCLH;
        PoseTrack_YF7Lw yF7Lw;
        Gs0LuPN ul9uLJUM2;
        owCtUf owctuf3;
        Object qTFpCLH2;
        PoseTrack_Xt3f2 xt3f2;
        iSrlW8ZYG isrlw8zyg;
        iSrlW8ZYG isrlw8zyg2;
        float ezDzCv62;
        float ezDzCv63;
        String pCMOplmOO2;
        String DVehOvVpO;
        iSrlW8ZYG isrlw8zyg3;
        String str17;
        iSrlW8ZYG isrlw8zyg4;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        owCtUf owctuf4;
        int i2;
        String str23;
        Object qTFpCLH3;
        ziZyFV zizyfv;
        Gs0LuPN ul9uLJUM3;
        WewPgth valueOf;
        ?? r13;
        iSrlW8ZYG isrlw8zyg5;
        String pCMOplmOO3;
        String DVehOvVpO2;
        Object qTFpCLH4;
        Ixl3hV35m ixl3hV35m;
        int yzolvGg2;
        float nxY6Wnl;
        H2ruV vnhhF08tq;
        H2ruV vnhhF08tq2;
        H2ruV vnhhF08tq3;
        float nxY6Wnl2;
        float nxY6Wnl3;
        float nxY6Wnl4;
        boolean QVd7WzeM2;
        String str24;
        String str25;
        owCtUf LyrUgTu2;
        Object qTFpCLH5;
        H2ruV h2ruV;
        iSrlW8ZYG isrlw8zyg6;
        iSrlW8ZYG isrlw8zyg7;
        String str26;
        String str27;
        owCtUf owctuf5;
        String str28;
        int i3;
        String str29;
        Object qTFpCLH6;
        Z0ijdx5D z0ijdx5D;
        Gs0LuPN ul9uLJUM4;
        owCtUf l844Z2;
        yLL1s rinpGNjq6;
        List tDwmhV29;
        ArrayList arrayList;
        iSrlW8ZYG isrlw8zyg8;
        HsZSY hsZSY;
        iSrlW8ZYG isrlw8zyg9;
        BNCXrIt bNCXrIt;
        float f2;
        float f3;
        LP8aN lP8aN;
        float f4;
        int i4;
        moqyAYg moqyayg;
        Object qTFpCLH7;
        ArrayList arrayList2;
        float f5;
        qkDvyY qkdvyy;
        owCtUf l844Z3 = gs0LuPN.l844Z("materials");
        ArrayList arrayList3 = l844Z3.f6rOkeW;
        int size = arrayList3.size();
        if (1 > size || size >= 65) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Gs0LuPN UgSSdblux2 = gs0LuPN.UgSSdblux("dependencies");
        if (UgSSdblux2.f6rOkeW.size() > 256) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Gs0LuPN UgSSdblux3 = gs0LuPN.UgSSdblux("lighting");
        owCtUf l844Z4 = UgSSdblux3.l844Z("lights");
        ArrayList arrayList4 = l844Z4.f6rOkeW;
        if (arrayList4.size() > 3) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int ul9uLJUM5 = gs0LuPN.ul9uLJUM("schemaVersion");
        String pCMOplmOO4 = gs0LuPN.pCMOplmOO("assetId");
        String pCMOplmOO5 = gs0LuPN.pCMOplmOO("assetPath");
        String pCMOplmOO6 = gs0LuPN.pCMOplmOO("format");
        Gs0LuPN wZgCypW2 = gs0LuPN.wZgCypW("shape");
        String str30 = "bevelStyle";
        String str31 = "depth";
        String str32 = "width";
        String str33 = AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION;
        String str34 = "";
        if (wZgCypW2 != null) {
            gs0LuPN3 = UgSSdblux3;
            if (wZgCypW2.ul9uLJUM(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION) != 1) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            owCtUf l844Z5 = wZgCypW2.l844Z("contours");
            owctuf = l844Z3;
            ArrayList arrayList5 = l844Z5.f6rOkeW;
            int size2 = arrayList5.size();
            if (1 > size2 || size2 >= 16667) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList5.size());
            gs0LuPN2 = UgSSdblux2;
            str = "shape";
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
            Iterator it = rinpGNjq62.iterator();
            long j = 0;
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    int nextInt = vga4y9fVar.nextInt();
                    Object f6rOkeW2 = l844Z5.f6rOkeW(nextInt);
                    owCtUf owctuf6 = f6rOkeW2 instanceof owCtUf ? (owCtUf) f6rOkeW2 : null;
                    if (owctuf6 == null) {
                        throw EffectDef_wMIEmhTEE.Iae6nVod2(Integer.valueOf(nextInt), f6rOkeW2, "JSONArray");
                    }
                    ArrayList arrayList7 = owctuf6.f6rOkeW;
                    if (arrayList7.size() < 6 || arrayList7.size() % 2 != 0) {
                        break;
                    }
                    j += arrayList7.size() / 2;
                    if (j > 50000) {
                        Analytics_hLre3N.wZgCypW("shape_point_limit");
                        return null;
                    }
                    int size3 = arrayList7.size();
                    float[] fArr = new float[size3];
                    Iterator it2 = it;
                    int i5 = 0;
                    while (i5 < size3) {
                        fArr[i5] = (float) owctuf6.whjgU(i5);
                        i5++;
                        str33 = str33;
                        str34 = str34;
                    }
                    arrayList6.add(fArr);
                    it = it2;
                } else {
                    str2 = str33;
                    float ezDzCv64 = (float) wZgCypW2.ezDzCv6("width");
                    float ezDzCv65 = (float) wZgCypW2.ezDzCv6("height");
                    JVpAf valueOf2 = JVpAf.valueOf(wZgCypW2.pCMOplmOO("fillRule"));
                    float ezDzCv66 = (float) wZgCypW2.ezDzCv6("depth");
                    float ezDzCv67 = (float) wZgCypW2.ezDzCv6("bevel");
                    String pCMOplmOO7 = wZgCypW2.pCMOplmOO("bevelStyle");
                    str3 = str34;
                    String rj2oTU = wZgCypW2.rj2oTU("sourceName", str3);
                    String rj2oTU2 = wZgCypW2.rj2oTU("sourceLayerId", str3);
                    long VqSO4Lt2 = wZgCypW2.VqSO4Lt(0L, "sourceTimeMs");
                    boolean QVd7WzeM3 = wZgCypW2.QVd7WzeM("followSource", false);
                    Gs0LuPN wZgCypW3 = wZgCypW2.wZgCypW("photo");
                    if (wZgCypW3 != null) {
                        arrayList2 = arrayList6;
                        f5 = ezDzCv67;
                        qkdvyy = new qkDvyY(wZgCypW3.pCMOplmOO("source"), wZgCypW3.rj2oTU("mode", "outline"), (float) wZgCypW3.ETXmI("threshold", 0.5d), (float) wZgCypW3.ETXmI("relief", 20.0d), (float) wZgCypW3.ETXmI("smoothness", 2.0d), wZgCypW3.QVd7WzeM("invert", false));
                    } else {
                        arrayList2 = arrayList6;
                        f5 = ezDzCv67;
                        qkdvyy = null;
                    }
                    vima6 = new vIMA6(arrayList2, ezDzCv64, ezDzCv65, valueOf2, ezDzCv66, f5, pCMOplmOO7, rj2oTU, rj2oTU2, VqSO4Lt2, QVd7WzeM3, false, qkdvyy, 30720);
                }
            }
        } else {
            owctuf = l844Z3;
            gs0LuPN2 = UgSSdblux2;
            gs0LuPN3 = UgSSdblux3;
            str = "shape";
            str2 = AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION;
            str3 = "";
            vima6 = null;
        }
        String pCMOplmOO8 = gs0LuPN.pCMOplmOO("sourceName");
        Gs0LuPN wZgCypW4 = gs0LuPN.wZgCypW("pose");
        if (wZgCypW4 != null) {
            str4 = str2;
            if (EffectDef_Vc02bE4.efpUr(wZgCypW4, str4, null) != 1) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            int efpUr = EffectDef_Vc02bE4.efpUr(wZgCypW4, "animationIndex", null);
            if (efpUr < -1) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            Integer valueOf3 = Integer.valueOf(efpUr);
            if (efpUr == -1) {
                valueOf3 = null;
            }
            p9iboa4xc = new PoseTrack_p9iBoa4Xc(valueOf3, (float) wZgCypW4.ezDzCv6("timeSeconds"));
        } else {
            str4 = str2;
            p9iboa4xc = new PoseTrack_p9iBoa4Xc();
        }
        boolean QVd7WzeM4 = gs0LuPN.QVd7WzeM("needsPoseBake", false);
        Gs0LuPN wZgCypW5 = gs0LuPN.wZgCypW("morphWeights");
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        if (wZgCypW5 != null) {
            Iterator AAWjF6fH2 = wZgCypW5.AAWjF6fH();
            while (true) {
                if (!AAWjF6fH2.hasNext()) {
                    str5 = pCMOplmOO8;
                    f = TimelineKeyframeEngine.ezDzCv6;
                    break;
                }
                Object next = AAWjF6fH2.next();
                f = TimelineKeyframeEngine.ezDzCv6;
                String str35 = (String) next;
                str5 = pCMOplmOO8;
                if (cg2ol92z7.VqSO4Lt >= 4096) {
                    break;
                }
                if (EffectDef_gFtJR2g0.M2b6zB(str35)) {
                    PoseTrack_p9iBoa4Xc p9iboa4xc3 = p9iboa4xc;
                    String str36 = str32;
                    try {
                        qTFpCLH7 = Float.valueOf((float) wZgCypW5.ezDzCv6(str35));
                    } catch (Throwable th) {
                        qTFpCLH7 = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH7 instanceof DataModel_QTFpCLH) {
                        qTFpCLH7 = null;
                    }
                    Float f6 = (Float) qTFpCLH7;
                    if (f6 != null) {
                        float floatValue = f6.floatValue();
                        if (Math.abs(floatValue) <= Float.MAX_VALUE) {
                            cg2ol92z7.put(str35, Float.valueOf(Math.abs(floatValue) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(floatValue, -2.0f, 2.0f) : 0.0f));
                        }
                    }
                    str32 = str36;
                    pCMOplmOO8 = str5;
                    p9iboa4xc = p9iboa4xc3;
                } else {
                    pCMOplmOO8 = str5;
                }
            }
            p9iboa4xc2 = p9iboa4xc;
            str6 = str32;
        } else {
            str5 = pCMOplmOO8;
            p9iboa4xc2 = p9iboa4xc;
            str6 = "width";
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        CG2OL92Z7 whjgU2 = cg2ol92z7.whjgU();
        String rj2oTU3 = gs0LuPN.rj2oTU("customRig", str3);
        String str37 = FrFCZD.M2b6zB(rj2oTU3) ? null : rj2oTU3;
        CG2OL92Z7 HyZdy = HyZdy(gs0LuPN.wZgCypW("bonePose"));
        owCtUf LyrUgTu3 = gs0LuPN.LyrUgTu("poseControls");
        String str38 = "max";
        String str39 = "min";
        String str40 = str6;
        String str41 = "bones";
        iSrlW8ZYG isrlw8zyg10 = iSrlW8ZYG.ADIKda;
        String str42 = "name";
        if (LyrUgTu3 == null) {
            str8 = "height";
            str9 = "bevelStyle";
            str10 = str4;
            str7 = "source";
            Ads_z = QVd7WzeM4;
            str11 = "min";
            str12 = "max";
            isrlw8zyg3 = isrlw8zyg10;
        } else {
            Ads_z = QVd7WzeM4;
            ?? arrayList8 = new ArrayList();
            str7 = "source";
            int size4 = LyrUgTu3.f6rOkeW.size();
            str8 = "height";
            int i6 = 0;
            while (i6 < size4) {
                int i7 = size4;
                if (arrayList8.size() >= 64) {
                    break;
                }
                try {
                    ul9uLJUM2 = LyrUgTu3.ul9uLJUM(i6);
                    i = i6;
                    try {
                        owCtUf LyrUgTu4 = ul9uLJUM2.LyrUgTu("points");
                        if (LyrUgTu4 != null) {
                            try {
                                owctuf2 = LyrUgTu3;
                                try {
                                    yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu4.f6rOkeW.size());
                                    ArrayList arrayList9 = new ArrayList();
                                    Iterator it3 = rinpGNjq63.iterator();
                                    while (((vga4y9f) it3).QVd7WzeM) {
                                        try {
                                            Gs0LuPN ul9uLJUM6 = LyrUgTu4.ul9uLJUM(((vga4y9f) it3).nextInt());
                                            owctuf3 = LyrUgTu4;
                                            try {
                                                str13 = str30;
                                                str14 = str4;
                                                try {
                                                    qTFpCLH2 = new PoseTrack_Xt3f2((float) ul9uLJUM6.ezDzCv6(ES6Iterator.VALUE_PROPERTY), HyZdy(ul9uLJUM6.wZgCypW("bones")));
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    qTFpCLH2 = new DataModel_QTFpCLH(th);
                                                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                                    }
                                                    xt3f2 = (PoseTrack_Xt3f2) qTFpCLH2;
                                                    if (xt3f2 != null) {
                                                    }
                                                    LyrUgTu4 = owctuf3;
                                                    str30 = str13;
                                                    str4 = str14;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str13 = str30;
                                                str14 = str4;
                                                qTFpCLH2 = new DataModel_QTFpCLH(th);
                                                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                                }
                                                xt3f2 = (PoseTrack_Xt3f2) qTFpCLH2;
                                                if (xt3f2 != null) {
                                                }
                                                LyrUgTu4 = owctuf3;
                                                str30 = str13;
                                                str4 = str14;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            owctuf3 = LyrUgTu4;
                                        }
                                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                            qTFpCLH2 = null;
                                        }
                                        try {
                                            xt3f2 = (PoseTrack_Xt3f2) qTFpCLH2;
                                            if (xt3f2 != null) {
                                                arrayList9.add(xt3f2);
                                            }
                                            LyrUgTu4 = owctuf3;
                                            str30 = str13;
                                            str4 = str14;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            str15 = str39;
                                            str16 = str38;
                                            qTFpCLH = new DataModel_QTFpCLH(th);
                                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                            }
                                            yF7Lw = (PoseTrack_YF7Lw) qTFpCLH;
                                            if (yF7Lw != null) {
                                            }
                                            i6 = i + 1;
                                            str39 = str15;
                                            size4 = i7;
                                            LyrUgTu3 = owctuf2;
                                            str38 = str16;
                                            str30 = str13;
                                            str4 = str14;
                                        }
                                    }
                                    str13 = str30;
                                    str14 = str4;
                                    ArrayList arrayList10 = new ArrayList();
                                    int size5 = arrayList9.size();
                                    int Ads_i8 = 0;
                                    while (Ads_i8 < size5) {
                                        Object obj = arrayList9.get(Ads_i8);
                                        int UI_i9 = Ads_i8 + 1;
                                        int i10 = size5;
                                        PoseTrack_Xt3f2 xt3f22 = (PoseTrack_Xt3f2) obj;
                                        if (Math.abs(xt3f22.f6rOkeW) <= Float.MAX_VALUE && xt3f22.f6rOkeW != f) {
                                            arrayList10.add(obj);
                                        }
                                        size5 = i10;
                                        Ads_i8 = UI_i9;
                                    }
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList11 = new ArrayList();
                                    int size6 = arrayList10.size();
                                    int i11 = 0;
                                    while (i11 < size6) {
                                        int i12 = size6;
                                        Object obj2 = arrayList10.get(i11);
                                        i11++;
                                        ArrayList arrayList12 = arrayList10;
                                        if (hashSet.add(Float.valueOf(((PoseTrack_Xt3f2) obj2).f6rOkeW))) {
                                            arrayList11.add(obj2);
                                        }
                                        size6 = i12;
                                        arrayList10 = arrayList12;
                                    }
                                    isrlw8zyg = BVWVeKmIb.tDwmhV29(arrayList11, 16);
                                } catch (Throwable th6) {
                                    th = th6;
                                    str13 = str30;
                                    str14 = str4;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str13 = str30;
                                str14 = str4;
                                owctuf2 = LyrUgTu3;
                                str15 = str39;
                                str16 = str38;
                                qTFpCLH = new DataModel_QTFpCLH(th);
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                }
                                yF7Lw = (PoseTrack_YF7Lw) qTFpCLH;
                                if (yF7Lw != null) {
                                }
                                i6 = i + 1;
                                str39 = str15;
                                size4 = i7;
                                LyrUgTu3 = owctuf2;
                                str38 = str16;
                                str30 = str13;
                                str4 = str14;
                            }
                        } else {
                            str13 = str30;
                            str14 = str4;
                            owctuf2 = LyrUgTu3;
                            isrlw8zyg = null;
                        }
                        isrlw8zyg2 = isrlw8zyg == null ? isrlw8zyg10 : isrlw8zyg;
                        ezDzCv62 = (float) ul9uLJUM2.ezDzCv6(str39);
                        ezDzCv63 = (float) ul9uLJUM2.ezDzCv6(str38);
                        pCMOplmOO2 = ul9uLJUM2.pCMOplmOO("id");
                        DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(ul9uLJUM2.pCMOplmOO("name")).toString());
                        str15 = str39;
                        str16 = str38;
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    i = i6;
                }
                try {
                    float ETXmI2 = (float) ul9uLJUM2.ETXmI("base", 0.0d);
                    qTFpCLH = new PoseTrack_YF7Lw(pCMOplmOO2, DVehOvVpO, ezDzCv62, ezDzCv63, Math.abs(ETXmI2) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(ETXmI2, ezDzCv62, ezDzCv63) : f, isrlw8zyg2);
                } catch (Throwable th10) {
                    th = th10;
                    qTFpCLH = new DataModel_QTFpCLH(th);
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    }
                    yF7Lw = (PoseTrack_YF7Lw) qTFpCLH;
                    if (yF7Lw != null) {
                    }
                    i6 = i + 1;
                    str39 = str15;
                    size4 = i7;
                    LyrUgTu3 = owctuf2;
                    str38 = str16;
                    str30 = str13;
                    str4 = str14;
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                yF7Lw = (PoseTrack_YF7Lw) qTFpCLH;
                if (yF7Lw != null) {
                    if (!arrayList8.isEmpty()) {
                        int size7 = arrayList8.size();
                        int i13 = 0;
                        while (i13 < size7) {
                            Object obj3 = arrayList8.get(i13);
                            i13++;
                            if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj3).f6rOkeW, yF7Lw.f6rOkeW)) {
                                break;
                            }
                        }
                    }
                    arrayList8.add(yF7Lw);
                }
                i6 = i + 1;
                str39 = str15;
                size4 = i7;
                LyrUgTu3 = owctuf2;
                str38 = str16;
                str30 = str13;
                str4 = str14;
            }
            str9 = str30;
            str10 = str4;
            str11 = str39;
            str12 = str38;
            isrlw8zyg3 = arrayList8;
        }
        owCtUf LyrUgTu5 = gs0LuPN.LyrUgTu("handles");
        String str43 = "rotation";
        String str44 = "color";
        if (LyrUgTu5 == null) {
            str19 = "bones";
            str20 = "depth";
            str17 = str11;
            isrlw8zyg4 = isrlw8zyg3;
            str18 = "bevel";
            isrlw8zyg6 = isrlw8zyg10;
        } else {
            str17 = str11;
            ?? arrayList13 = new ArrayList();
            isrlw8zyg4 = isrlw8zyg3;
            int size8 = LyrUgTu5.f6rOkeW.size();
            str18 = "bevel";
            int i14 = 0;
            while (i14 < size8) {
                int i15 = size8;
                if (arrayList13.size() >= 32) {
                    break;
                }
                try {
                    ul9uLJUM3 = LyrUgTu5.ul9uLJUM(i14);
                    valueOf = WewPgth.valueOf(ul9uLJUM3.pCMOplmOO("kind"));
                    owCtUf LyrUgTu6 = ul9uLJUM3.LyrUgTu(str41);
                    if (LyrUgTu6 != null) {
                        owctuf4 = LyrUgTu5;
                        try {
                            i2 = i14;
                            try {
                                yLL1s rinpGNjq64 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu6.f6rOkeW.size());
                                str21 = str41;
                                str22 = str31;
                                try {
                                    r13 = new ArrayList(vughN.nRQYckxJL(rinpGNjq64, 10));
                                    Iterator it4 = rinpGNjq64.iterator();
                                    while (((vga4y9f) it4).QVd7WzeM) {
                                        r13.add(LyrUgTu6.l844Z(((vga4y9f) it4).nextInt()));
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    str23 = str;
                                    qTFpCLH3 = new DataModel_QTFpCLH(th);
                                    if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                                    }
                                    zizyfv = (ziZyFV) qTFpCLH3;
                                    if (zizyfv != null) {
                                    }
                                    i14 = i2 + 1;
                                    str = str23;
                                    size8 = i15;
                                    LyrUgTu5 = owctuf4;
                                    str31 = str22;
                                    str41 = str21;
                                    f = TimelineKeyframeEngine.ezDzCv6;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                str21 = str41;
                                str22 = str31;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            str21 = str41;
                            str22 = str31;
                            i2 = i14;
                            str23 = str;
                            qTFpCLH3 = new DataModel_QTFpCLH(th);
                            if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                            }
                            zizyfv = (ziZyFV) qTFpCLH3;
                            if (zizyfv != null) {
                            }
                            i14 = i2 + 1;
                            str = str23;
                            size8 = i15;
                            LyrUgTu5 = owctuf4;
                            str31 = str22;
                            str41 = str21;
                            f = TimelineKeyframeEngine.ezDzCv6;
                        }
                    } else {
                        str21 = str41;
                        str22 = str31;
                        owctuf4 = LyrUgTu5;
                        i2 = i14;
                        r13 = 0;
                    }
                    isrlw8zyg5 = r13 == 0 ? isrlw8zyg10 : r13;
                    pCMOplmOO3 = ul9uLJUM3.pCMOplmOO("id");
                    DVehOvVpO2 = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(ul9uLJUM3.pCMOplmOO("name")).toString());
                    str23 = str;
                    try {
                        qTFpCLH4 = Ixl3hV35m.valueOf(ul9uLJUM3.pCMOplmOO(str23));
                    } catch (Throwable th14) {
                        qTFpCLH4 = new DataModel_QTFpCLH(th14);
                    }
                    if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                        qTFpCLH4 = null;
                    }
                    try {
                        Ixl3hV35m ixl3hV35m2 = (Ixl3hV35m) qTFpCLH4;
                        if (ixl3hV35m2 == null) {
                            ixl3hV35m2 = QZ1oqTZB.ezDzCv6(valueOf);
                        }
                        ixl3hV35m = ixl3hV35m2;
                        yzolvGg2 = ul9uLJUM3.yzolvGg(0, "color");
                        nxY6Wnl = nxY6Wnl(ul9uLJUM3, "size", 1.0f, new PZx69Wt(0.25f, 4.0f));
                        vnhhF08tq = vnhhF08tq(ul9uLJUM3, "position", "pos");
                        vnhhF08tq2 = vnhhF08tq(ul9uLJUM3, "pole", "pole");
                        vnhhF08tq3 = vnhhF08tq(ul9uLJUM3, "rotation", "rot");
                        float UI_f7 = f;
                        nxY6Wnl2 = nxY6Wnl(ul9uLJUM3, "stickX", UI_f7, QZ1oqTZB.ADIKda("stick.x"));
                        nxY6Wnl3 = nxY6Wnl(ul9uLJUM3, "stickY", UI_f7, QZ1oqTZB.ADIKda("stick.y"));
                        nxY6Wnl4 = nxY6Wnl(ul9uLJUM3, "weight", 100.0f, QZ1oqTZB.ADIKda("weight"));
                        QVd7WzeM2 = ul9uLJUM3.QVd7WzeM("spread", true);
                        String rj2oTU4 = ul9uLJUM3.rj2oTU("controlX", str3);
                        str24 = EffectDef_vg0.IlzY9q(rj2oTU4) ? rj2oTU4 : null;
                        String rj2oTU5 = ul9uLJUM3.rj2oTU("controlY", str3);
                        str25 = EffectDef_vg0.IlzY9q(rj2oTU5) ? rj2oTU5 : null;
                        LyrUgTu2 = ul9uLJUM3.LyrUgTu("aim");
                    } catch (Throwable th15) {
                        th = th15;
                        qTFpCLH3 = new DataModel_QTFpCLH(th);
                        if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                        }
                        zizyfv = (ziZyFV) qTFpCLH3;
                        if (zizyfv != null) {
                        }
                        i14 = i2 + 1;
                        str = str23;
                        size8 = i15;
                        LyrUgTu5 = owctuf4;
                        str31 = str22;
                        str41 = str21;
                        f = TimelineKeyframeEngine.ezDzCv6;
                    }
                } catch (Throwable th16) {
                    th = th16;
                    str21 = str41;
                    str22 = str31;
                    owctuf4 = LyrUgTu5;
                }
                if (LyrUgTu2 != null) {
                    try {
                        qTFpCLH5 = w1oFEcp8(LyrUgTu2).UgSSdblux();
                    } catch (Throwable th17) {
                        qTFpCLH5 = new DataModel_QTFpCLH(th17);
                    }
                    if (qTFpCLH5 instanceof DataModel_QTFpCLH) {
                        qTFpCLH5 = null;
                    }
                    h2ruV = (H2ruV) qTFpCLH5;
                    if (h2ruV == null) {
                    }
                    qTFpCLH3 = new ziZyFV(pCMOplmOO3, DVehOvVpO2, valueOf, isrlw8zyg5, ixl3hV35m, yzolvGg2, nxY6Wnl, vnhhF08tq, vnhhF08tq2, vnhhF08tq3, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, QVd7WzeM2, str24, str25, h2ruV, ul9uLJUM3.QVd7WzeM("invertY", false));
                    if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                        qTFpCLH3 = null;
                    }
                    zizyfv = (ziZyFV) qTFpCLH3;
                    if (zizyfv != null) {
                        if (!arrayList13.isEmpty()) {
                            int size9 = arrayList13.size();
                            int i16 = 0;
                            while (i16 < size9) {
                                Object obj4 = arrayList13.get(i16);
                                i16++;
                                if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj4).f6rOkeW, zizyfv.f6rOkeW)) {
                                    break;
                                }
                            }
                        }
                        arrayList13.add(zizyfv);
                    }
                    i14 = i2 + 1;
                    str = str23;
                    size8 = i15;
                    LyrUgTu5 = owctuf4;
                    str31 = str22;
                    str41 = str21;
                    f = TimelineKeyframeEngine.ezDzCv6;
                }
                h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                qTFpCLH3 = new ziZyFV(pCMOplmOO3, DVehOvVpO2, valueOf, isrlw8zyg5, ixl3hV35m, yzolvGg2, nxY6Wnl, vnhhF08tq, vnhhF08tq2, vnhhF08tq3, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, QVd7WzeM2, str24, str25, h2ruV, ul9uLJUM3.QVd7WzeM("invertY", false));
                if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                }
                zizyfv = (ziZyFV) qTFpCLH3;
                if (zizyfv != null) {
                }
                i14 = i2 + 1;
                str = str23;
                size8 = i15;
                LyrUgTu5 = owctuf4;
                str31 = str22;
                str41 = str21;
                f = TimelineKeyframeEngine.ezDzCv6;
            }
            str19 = str41;
            str20 = str31;
            isrlw8zyg6 = arrayList13;
        }
        owCtUf LyrUgTu7 = gs0LuPN.LyrUgTu("springs");
        if (LyrUgTu7 == null) {
            str26 = "rotation";
            isrlw8zyg7 = isrlw8zyg6;
            str27 = "color";
            isrlw8zyg8 = isrlw8zyg10;
        } else {
            ?? arrayList14 = new ArrayList();
            int size10 = LyrUgTu7.f6rOkeW.size();
            isrlw8zyg7 = isrlw8zyg6;
            int i17 = 0;
            int i18 = 0;
            while (i18 < size10) {
                int i19 = size10;
                if (arrayList14.size() >= 32) {
                    break;
                }
                try {
                    ul9uLJUM4 = LyrUgTu7.ul9uLJUM(i18);
                    owctuf5 = LyrUgTu7;
                    String str45 = str19;
                    try {
                        l844Z2 = ul9uLJUM4.l844Z(str45);
                        str19 = str45;
                        try {
                            i3 = i18;
                            try {
                                rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z2.f6rOkeW.size());
                                str28 = str43;
                                str29 = str44;
                            } catch (Throwable th18) {
                                th = th18;
                                str28 = str43;
                                str29 = str44;
                                qTFpCLH6 = new DataModel_QTFpCLH(th);
                                if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                                }
                                z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                                if (z0ijdx5D != null) {
                                }
                                i18 = i3 + 1;
                                size10 = i19;
                                LyrUgTu7 = owctuf5;
                                str44 = str29;
                                str43 = str28;
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            str28 = str43;
                            i3 = i18;
                            str29 = str44;
                            qTFpCLH6 = new DataModel_QTFpCLH(th);
                            if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                            }
                            z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                            if (z0ijdx5D != null) {
                            }
                            i18 = i3 + 1;
                            size10 = i19;
                            LyrUgTu7 = owctuf5;
                            str44 = str29;
                            str43 = str28;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        str28 = str43;
                        str19 = str45;
                        i3 = i18;
                        str29 = str44;
                        qTFpCLH6 = new DataModel_QTFpCLH(th);
                        if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                        }
                        z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                        if (z0ijdx5D != null) {
                        }
                        i18 = i3 + 1;
                        size10 = i19;
                        LyrUgTu7 = owctuf5;
                        str44 = str29;
                        str43 = str28;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    owctuf5 = LyrUgTu7;
                }
                try {
                    ArrayList arrayList15 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                    Iterator it5 = rinpGNjq6.iterator();
                    while (((vga4y9f) it5).QVd7WzeM) {
                        arrayList15.add(l844Z2.l844Z(((vga4y9f) it5).nextInt()));
                    }
                    tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList15, Math.min(256, 512 - i17));
                    owCtUf LyrUgTu8 = ul9uLJUM4.LyrUgTu("parents");
                    yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(tDwmhV29);
                    arrayList = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                    Iterator it6 = udFZ2CUi.iterator();
                    while (((vga4y9f) it6).QVd7WzeM) {
                        int nextInt2 = ((vga4y9f) it6).nextInt();
                        int ADIKda2 = LyrUgTu8 != null ? LyrUgTu8.ADIKda(nextInt2, -1) : -1;
                        if (ADIKda2 < 0 || ADIKda2 >= nextInt2) {
                            ADIKda2 = -1;
                        }
                        arrayList.add(Integer.valueOf(ADIKda2));
                    }
                    try {
                    } catch (Throwable th22) {
                        th = th22;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    qTFpCLH6 = new DataModel_QTFpCLH(th);
                    if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                    }
                    z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                    if (z0ijdx5D != null) {
                    }
                    i18 = i3 + 1;
                    size10 = i19;
                    LyrUgTu7 = owctuf5;
                    str44 = str29;
                    str43 = str28;
                }
                try {
                    qTFpCLH6 = new Z0ijdx5D(ul9uLJUM4.pCMOplmOO("id"), FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(ul9uLJUM4.pCMOplmOO("name")).toString()), tDwmhV29, arrayList, NypfFTf(ul9uLJUM4, "stiffness", 50.0f, 100.0f), NypfFTf(ul9uLJUM4, "drag", 40.0f, 100.0f), NypfFTf(ul9uLJUM4, "gravity", TimelineKeyframeEngine.ezDzCv6, 100.0f), NypfFTf(ul9uLJUM4, "radius", 4.0f, 20000.0f), ul9uLJUM4.QVd7WzeM("collide", true), ul9uLJUM4.QVd7WzeM("enabled", true), NypfFTf(ul9uLJUM4, "weight", 100.0f, 100.0f));
                } catch (Throwable th24) {
                    th = th24;
                    qTFpCLH6 = new DataModel_QTFpCLH(th);
                    if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                    }
                    z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                    if (z0ijdx5D != null) {
                    }
                    i18 = i3 + 1;
                    size10 = i19;
                    LyrUgTu7 = owctuf5;
                    str44 = str29;
                    str43 = str28;
                }
                if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                    qTFpCLH6 = null;
                }
                z0ijdx5D = (Z0ijdx5D) qTFpCLH6;
                if (z0ijdx5D != null) {
                    if (!arrayList14.isEmpty()) {
                        int size11 = arrayList14.size();
                        int i20 = 0;
                        while (i20 < size11) {
                            Object obj5 = arrayList14.get(i20);
                            i20++;
                            if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj5).f6rOkeW, z0ijdx5D.f6rOkeW)) {
                                break;
                            }
                        }
                    }
                    arrayList14.add(z0ijdx5D);
                    i17 = z0ijdx5D.ezDzCv6.size() + i17;
                }
                i18 = i3 + 1;
                size10 = i19;
                LyrUgTu7 = owctuf5;
                str44 = str29;
                str43 = str28;
            }
            str26 = str43;
            str27 = str44;
            isrlw8zyg8 = arrayList14;
        }
        List udFZ2CUi2 = udFZ2CUi(gs0LuPN.LyrUgTu("springColliders"));
        owCtUf LyrUgTu9 = gs0LuPN.LyrUgTu("clips");
        iSrlW8ZYG isrlw8zyg11 = isrlw8zyg8;
        if (LyrUgTu9 != null) {
            yLL1s rinpGNjq65 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu9.f6rOkeW.size());
            ?? arrayList16 = new ArrayList(vughN.nRQYckxJL(rinpGNjq65, 10));
            Iterator it7 = rinpGNjq65.iterator();
            iSrlW8ZYG isrlw8zyg12 = isrlw8zyg8;
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it7;
                if (!vga4y9fVar2.QVd7WzeM) {
                    break;
                }
                Gs0LuPN ul9uLJUM7 = LyrUgTu9.ul9uLJUM(vga4y9fVar2.nextInt());
                arrayList16.add(new R7ZJN((float) ul9uLJUM7.ezDzCv6("duration"), ul9uLJUM7.ul9uLJUM("index"), ul9uLJUM7.rj2oTU("name", str3)));
                udFZ2CUi2 = udFZ2CUi2;
                isrlw8zyg12 = isrlw8zyg12;
                it7 = it7;
            }
            isrlw8zyg10 = arrayList16;
            isrlw8zyg11 = isrlw8zyg12;
        }
        List list = udFZ2CUi2;
        iSrlW8ZYG isrlw8zyg13 = isrlw8zyg11;
        Gs0LuPN wZgCypW6 = gs0LuPN.wZgCypW("animation");
        if (wZgCypW6 == null) {
            hsZSY = new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31);
        } else {
            if (EffectDef_Vc02bE4.efpUr(wZgCypW6, str10, null) != 1) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            int efpUr2 = EffectDef_Vc02bE4.efpUr(wZgCypW6, "clip", null);
            if (efpUr2 < -1) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            hsZSY = new HsZSY(efpUr2 == -1 ? null : Integer.valueOf(efpUr2), (float) wZgCypW6.ezDzCv6("speed"), wZgCypW6.whjgU("loop"), (float) wZgCypW6.ezDzCv6("offset"), 16);
        }
        Gs0LuPN wZgCypW7 = gs0LuPN.wZgCypW("sourceInfo");
        ieDEI iedei = wZgCypW7 != null ? new ieDEI(wZgCypW7.pCMOplmOO("tier"), wZgCypW7.ul9uLJUM("triangleCount"), wZgCypW7.ul9uLJUM("vertexCount"), wZgCypW7.ul9uLJUM("textureCount")) : null;
        Gs0LuPN wZgCypW8 = gs0LuPN.wZgCypW("text");
        if (wZgCypW8 != null) {
            String pCMOplmOO9 = wZgCypW8.pCMOplmOO("text");
            String rj2oTU6 = wZgCypW8.rj2oTU("fontFamily", str3);
            String str46 = str18;
            isrlw8zyg9 = isrlw8zyg13;
            bNCXrIt = new BNCXrIt(pCMOplmOO9, rj2oTU6.length() == 0 ? null : rj2oTU6, wZgCypW8.QVd7WzeM("bold", false), wZgCypW8.QVd7WzeM("italic", false), wZgCypW8.rj2oTU("align", "center"), (float) wZgCypW8.ezDzCv6("size"), (float) wZgCypW8.ezDzCv6(str20), wZgCypW8.f6rOkeW.containsKey(str46) ? (float) wZgCypW8.ezDzCv6(str46) : TimelineKeyframeEngine.ezDzCv6, wZgCypW8.rj2oTU(str9, "round"), 512);
        } else {
            isrlw8zyg9 = isrlw8zyg13;
            bNCXrIt = null;
        }
        x2H0KUDb1 x2h0kudb1 = new x2H0KUDb1(w1oFEcp8(gs0LuPN.l844Z(str17)), w1oFEcp8(gs0LuPN.l844Z(str12)));
        H2ruV w1oFEcp8 = w1oFEcp8(gs0LuPN.l844Z("sourceCenter"));
        float ezDzCv68 = (float) gs0LuPN.ezDzCv6("importScale");
        float ezDzCv69 = (float) gs0LuPN.ezDzCv6(str40);
        float ezDzCv610 = (float) gs0LuPN.ezDzCv6(str8);
        CG2OL92Z7 cg2ol92z72 = new CG2OL92Z7();
        Iterator AAWjF6fH3 = gs0LuPN2.AAWjF6fH();
        while (AAWjF6fH3.hasNext()) {
            String str47 = (String) AAWjF6fH3.next();
            cg2ol92z72.put(str47, gs0LuPN2.pCMOplmOO(str47));
        }
        CG2OL92Z7 whjgU3 = cg2ol92z72.whjgU();
        yLL1s rinpGNjq66 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList3.size());
        ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(rinpGNjq66, 10));
        Iterator it8 = rinpGNjq66.iterator();
        while (true) {
            vga4y9f vga4y9fVar3 = (vga4y9f) it8;
            if (vga4y9fVar3.QVd7WzeM) {
                owCtUf owctuf7 = owctuf;
                Gs0LuPN ul9uLJUM8 = owctuf7.ul9uLJUM(vga4y9fVar3.nextInt());
                Gs0LuPN UgSSdblux4 = ul9uLJUM8.UgSSdblux("values");
                x2H0KUDb1 x2h0kudb12 = x2h0kudb1;
                Gs0LuPN UgSSdblux5 = ul9uLJUM8.UgSSdblux("textures");
                float f8 = ezDzCv610;
                ieDEI iedei2 = iedei;
                if (UgSSdblux4.f6rOkeW.size() > 64 || UgSSdblux5.f6rOkeW.size() > 8) {
                    break;
                }
                String pCMOplmOO10 = ul9uLJUM8.pCMOplmOO("id");
                String pCMOplmOO11 = ul9uLJUM8.pCMOplmOO(str42);
                String pCMOplmOO12 = ul9uLJUM8.pCMOplmOO("shader");
                String pCMOplmOO13 = ul9uLJUM8.pCMOplmOO("alphaMode");
                boolean whjgU4 = ul9uLJUM8.whjgU("doubleSided");
                CG2OL92Z7 cg2ol92z73 = new CG2OL92Z7();
                Iterator AAWjF6fH4 = UgSSdblux4.AAWjF6fH();
                while (AAWjF6fH4.hasNext()) {
                    String str48 = (String) AAWjF6fH4.next();
                    cg2ol92z73.put(str48, Float.valueOf((float) UgSSdblux4.ezDzCv6(str48)));
                    str42 = str42;
                    w1oFEcp8 = w1oFEcp8;
                }
                String str49 = str42;
                H2ruV h2ruV2 = w1oFEcp8;
                CG2OL92Z7 whjgU5 = cg2ol92z73.whjgU();
                CG2OL92Z7 cg2ol92z74 = new CG2OL92Z7();
                Iterator AAWjF6fH5 = UgSSdblux5.AAWjF6fH();
                while (AAWjF6fH5.hasNext()) {
                    String str50 = (String) AAWjF6fH5.next();
                    Gs0LuPN UgSSdblux6 = UgSSdblux5.UgSSdblux(str50);
                    cg2ol92z74.put(str50, new tvAmOQAiJ(UgSSdblux6.pCMOplmOO(str7), UgSSdblux6.ul9uLJUM("texCoord"), UgSSdblux6.pCMOplmOO("colorSpace"), UgSSdblux6.ul9uLJUM("wrapS"), UgSSdblux6.ul9uLJUM("wrapT"), UgSSdblux6.ul9uLJUM("minFilter"), UgSSdblux6.ul9uLJUM("magFilter")));
                }
                arrayList17.add(new kwxop(pCMOplmOO10, pCMOplmOO11, pCMOplmOO12, whjgU5, cg2ol92z74.whjgU(), pCMOplmOO13, whjgU4));
                x2h0kudb1 = x2h0kudb12;
                ezDzCv610 = f8;
                iedei = iedei2;
                str42 = str49;
                w1oFEcp8 = h2ruV2;
                owctuf = owctuf7;
            } else {
                x2H0KUDb1 x2h0kudb13 = x2h0kudb1;
                float Ads_f9 = ezDzCv610;
                ieDEI iedei3 = iedei;
                H2ruV h2ruV3 = w1oFEcp8;
                Gs0LuPN gs0LuPN4 = gs0LuPN3;
                Gs0LuPN wZgCypW9 = gs0LuPN4.wZgCypW("ao");
                if (wZgCypW9 != null) {
                    f2 = ezDzCv68;
                    f3 = ezDzCv69;
                    lP8aN = new LP8aN((float) wZgCypW9.ETXmI("strength", 0.6d), (float) wZgCypW9.ETXmI("radius", 32.0d), wZgCypW9.QVd7WzeM("enabled", false));
                } else {
                    f2 = ezDzCv68;
                    f3 = ezDzCv69;
                    lP8aN = new LP8aN();
                }
                LP8aN lP8aN2 = lP8aN;
                boolean QVd7WzeM5 = gs0LuPN4.QVd7WzeM("useSceneLights", true);
                Gs0LuPN wZgCypW10 = gs0LuPN4.wZgCypW("shadows");
                w3fDSVV w3fdsvv = wZgCypW10 != null ? new w3fDSVV(wZgCypW10.QVd7WzeM("enabled", false), (float) wZgCypW10.ETXmI("strength", 0.6d), (float) wZgCypW10.ETXmI("softness", 1.0d), wZgCypW10.QVd7WzeM("catcher", false), (float) wZgCypW10.ETXmI("catcherOffset", 0.0d)) : new w3fDSVV(31);
                String pCMOplmOO14 = gs0LuPN4.pCMOplmOO("space");
                float ezDzCv611 = (float) gs0LuPN4.ezDzCv6("ambient");
                H2ruV w1oFEcp82 = w1oFEcp8(gs0LuPN4.l844Z("ambientColor"));
                int ul9uLJUM9 = gs0LuPN4.ul9uLJUM("presetVersion");
                Gs0LuPN wZgCypW11 = gs0LuPN4.wZgCypW("environment");
                if (wZgCypW11 != null) {
                    i4 = 0;
                    f4 = ezDzCv611;
                    moqyayg = new moqyAYg(wZgCypW11.pCMOplmOO("image"), wZgCypW11.QVd7WzeM("panorama", false), (float) wZgCypW11.ezDzCv6("intensity"), (float) wZgCypW11.ezDzCv6(str26));
                } else {
                    f4 = ezDzCv611;
                    i4 = 0;
                    moqyayg = null;
                }
                yLL1s rinpGNjq67 = EffectDef_p54LN8d.rinpGNjq6(i4, arrayList4.size());
                ArrayList arrayList18 = new ArrayList(vughN.nRQYckxJL(rinpGNjq67, 10));
                Iterator it9 = rinpGNjq67.iterator();
                while (true) {
                    vga4y9f vga4y9fVar4 = (vga4y9f) it9;
                    if (!vga4y9fVar4.QVd7WzeM) {
                        return new PoseTrack_gUo9vfan(pCMOplmOO4, pCMOplmOO5, pCMOplmOO6, x2h0kudb13, h2ruV3, f2, f3, Ads_f9, arrayList17, whjgU3, str5, new AT7YH2do(pCMOplmOO14, f4, ul9uLJUM9, w1oFEcp82, moqyayg, arrayList18, w3fdsvv, QVd7WzeM5, lP8aN2, 256), ul9uLJUM5, p9iboa4xc2, Ads_z, iedei3, isrlw8zyg10, hsZSY, bNCXrIt, HyZdy, str37, vima6, whjgU2, isrlw8zyg4, isrlw8zyg7, isrlw8zyg9, list);
                    }
                    Gs0LuPN ul9uLJUM10 = l844Z4.ul9uLJUM(vga4y9fVar4.nextInt());
                    arrayList18.add(new KluSSK(ul9uLJUM10.pCMOplmOO("id"), w1oFEcp8(ul9uLJUM10.l844Z("direction")), (float) ul9uLJUM10.ezDzCv6("intensity"), w1oFEcp8(ul9uLJUM10.l844Z(str27)), 496));
                }
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final void l844Z(xG1gGP xg1ggp, OeH2scV0n oeH2scV0n, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-1200423298);
        int i2 = i | (a9wpCYS.HFMOOd6dn(xg1ggp) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean Ads_z = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                String str = xg1ggp.whjgU;
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(0, str.length()), str));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new DhbmbeV();
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            DhbmbeV dhbmbeV = (DhbmbeV) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new WorkMgr_EZX81a(dhbmbeV, (Skjdi) null, 10);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf3, xg1ggp);
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n, null, EffectDef_ahYTF0COw.ABtCvv(995838805, new PoseTrack_XHCUFT8D(clntcv2m, xg1ggp, dhbmbeV, bcoboemnl, oeH2scV0n, dlg4i, 0), a9wpCYS), a9wpCYS, ((i2 >> 3) & 14) | 384, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4((Object) xg1ggp, oeH2scV0n, (Object) dlg4i, i, 27);
        }
    }

    public static final PKZt48 lfEweIeJ() {
        PKZt48 pKZt48 = qLct9R1Ik;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(12.0f, 3.0f);
        ol8hshfc.LyrUgTu(10.55f);
        ol8hshfc.l844Z(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f);
        ol8hshfc.l844Z(-2.21f, TimelineKeyframeEngine.ezDzCv6, -4.0f, 1.79f, -4.0f, 4.0f);
        ol8hshfc.ETXmI(1.79f, 4.0f, 4.0f, 4.0f);
        ol8hshfc.ETXmI(4.0f, -1.79f, 4.0f, -4.0f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.yzolvGg(3.0f);
        ol8hshfc.HFMOOd6dn(-6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        qLct9R1Ik = whjgU2;
        return whjgU2;
    }

    public static owCtUf nRQYckxJL(H2ruV h2ruV) {
        owCtUf owctuf = new owCtUf();
        Float valueOf = Float.valueOf(h2ruV.f6rOkeW);
        ArrayList arrayList = owctuf.f6rOkeW;
        arrayList.add(valueOf);
        arrayList.add(Float.valueOf(h2ruV.whjgU));
        arrayList.add(Float.valueOf(h2ruV.ezDzCv6));
        return owctuf;
    }

    public static final double nccOKIk2y(double[] dArr, double[] dArr2) {
        return Math.abs(dArr2[2] - dArr[2]) + Math.abs(dArr2[1] - dArr[1]) + Math.abs(dArr2[0] - dArr[0]);
    }

    public static final float nxY6Wnl(Gs0LuPN gs0LuPN, String str, float f, PZx69Wt pZx69Wt) {
        float ETXmI2 = (float) gs0LuPN.ETXmI(str, f);
        return Math.abs(ETXmI2) <= Float.MAX_VALUE ? ((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(ETXmI2), pZx69Wt)).floatValue() : f;
    }

    public static final void pCMOplmOO(final Model3D_eCfmV ecfmv, final List list, final long j, final long j2, final String str, final String str2, final dLG4I dlg4i, final dLG4I dlg4i2, final xxxBs8 xxxbs8, String str3, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        String str4;
        final String str5;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        String str6;
        int i4;
        a9wpCYS.tGbU5au(1937145476);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i3 |= a9wpCYS.ADIKda(dlg4i) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.ADIKda(dlg4i2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432;
        }
        int i5 = i2 & 512;
        if (i5 != 0) {
            i3 |= 805306368;
            str4 = str3;
        } else {
            str4 = str3;
            if ((i & 805306368) == 0) {
                i3 |= a9wpCYS.HFMOOd6dn(str4) ? 536870912 : 268435456;
            }
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 306783379) != 306783378)) {
            if (i5 != 0) {
                str4 = null;
            }
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(list, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(str, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(str2, a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(str4, a9wpCYS);
            String str7 = str4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf2;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(xxxbs8, 36.0f);
            Long valueOf = Long.valueOf(j);
            Long valueOf2 = Long.valueOf(j2);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            int i6 = i3 & 3670016;
            int i7 = i3 & 896;
            int Ads_i8 = i3 & 7168;
            boolean Ads_z = HFMOOd6dn2 | (i6 == 1048576) | (i7 == 256) | (Ads_i8 == 2048);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf3 == obj) {
                NypfFTf3 = new PoseTrack_kVteshA(nxY6Wnl5, nxY6Wnl, dlg4i, j, j2);
                bcoboemnl = nxY6Wnl5;
                bcoboemnl2 = nxY6Wnl;
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                bcoboemnl2 = nxY6Wnl;
                bcoboemnl = nxY6Wnl5;
            }
            xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(pCMOplmOO2, valueOf, valueOf2, (PointerInputEventHandler) NypfFTf3);
            Long valueOf3 = Long.valueOf(j);
            Long valueOf4 = Long.valueOf(j2);
            boolean HFMOOd6dn3 = (i6 == 1048576) | (i7 == 256) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | (Ads_i8 == 2048) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl6) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl3);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf4 == obj) {
                bcoboemnl3 = bcoboemnl6;
                NypfFTf4 = new PoseTrack_B6eOs88tY(nxY6Wnl2, j, j2, bcoboemnl5, bcoboemnl3, bcoboemnl, bcoboemnl2, dlg4i, nxY6Wnl6, nxY6Wnl4, nxY6Wnl3);
                bcoboemnl4 = bcoboemnl5;
                a9wpCYS.IlzY9q(NypfFTf4);
            } else {
                bcoboemnl4 = bcoboemnl5;
                bcoboemnl3 = bcoboemnl6;
            }
            xxxBs8 whjgU3 = PoseTrack_xSvDYbMr.whjgU(whjgU2, valueOf3, valueOf4, (PointerInputEventHandler) NypfFTf4);
            boolean ADIKda2 = (i7 == 256) | (Ads_i8 == 2048) | a9wpCYS.ADIKda(list) | a9wpCYS.ADIKda(ecfmv);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf5 == obj) {
                str6 = str7;
                i4 = 0;
                Object vJizRZz = new VJizRZz(list, ecfmv, bcoboemnl4, j, j2, bcoboemnl3, 1);
                a9wpCYS.IlzY9q(vJizRZz);
                NypfFTf5 = vJizRZz;
            } else {
                str6 = str7;
                i4 = 0;
            }
            EffectDef_wUzRf.f6rOkeW(whjgU3, (dLG4I) NypfFTf5, a9wpCYS, i4);
            str5 = str6;
        } else {
            a9wpCYS.VIhQS3();
            str5 = str4;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: Un4XRHs
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    EffectDef_r20.pCMOplmOO(Model3D_eCfmV.this, list, j, j2, str, str2, dlg4i, dlg4i2, xxxbs8, str5, (PoseTrack_A9wpCYS) obj2, YjE2wtb2, i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static Map qLct9R1Ik(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((wrznDVW) it.next()).rGxYDgGQl) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HashMap hashMap = new HashMap();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        wrznDVW wrzndvw = (wrznDVW) it2.next();
                        String str = wrzndvw.AAWjF6fH;
                        String str2 = wrzndvw.f6rOkeW;
                        Object obj = hashMap.get(str);
                        if (obj == null) {
                            obj = new ArrayList();
                            hashMap.put(str, obj);
                        }
                        List list2 = (List) obj;
                        if (wrzndvw.rGxYDgGQl && VqSO4Lt(wrzndvw)) {
                            list2.add(str2);
                        } else {
                            if (!list2.isEmpty() && K9OlLG(wrzndvw)) {
                                linkedHashMap.put(str2, BVWVeKmIb.ChGta(list2));
                            }
                            list2.clear();
                        }
                    }
                    return linkedHashMap;
                }
            }
        }
        return LQieKsISC.ADIKda;
    }

    public static final PKZt48 rDKpR1() {
        PKZt48 pKZt48 = VqSO4Lt;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(8.59f, 16.59f));
        arrayList.add(new U8a9StTwD(13.17f, 12.0f));
        arrayList.add(new U8a9StTwD(8.59f, 7.41f));
        arrayList.add(new U8a9StTwD(10.0f, 6.0f));
        arrayList.add(new uonzo3H5s(6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(-1.41f, -1.41f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        VqSO4Lt = whjgU2;
        return whjgU2;
    }

    public static List rGxYDgGQl(AQxJ86p36 aQxJ86p36, Map map, dLG4I dlg4i, Collection collection) {
        PMNuJ88 UgSSdblux2;
        Object qTFpCLH;
        aQxJ86p36.getClass();
        dlg4i.getClass();
        collection.getClass();
        X6fMYNBX whjgU2 = aQxJ86p36.whjgU();
        if (whjgU2 != null) {
            NcFkgVSma ncFkgVSma = new NcFkgVSma(aQxJ86p36, map, whjgU2);
            if (ncFkgVSma.whjgU) {
                ArrayList arrayList = new ArrayList();
                OymPr oymPr = XCwsb.ETXmI;
                oymPr.getClass();
                BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                while (bkdhlj.hasNext()) {
                    XCwsb xCwsb = (XCwsb) bkdhlj.next();
                    if (collection.contains(xCwsb)) {
                        H2ruV h2ruV = (H2ruV) ncFkgVSma.UgSSdblux;
                        ArrayList arrayList2 = ((X6fMYNBX) ncFkgVSma.f6rOkeW).whjgU;
                        xCwsb.getClass();
                        int i = 0;
                        switch (xCwsb.ordinal()) {
                            case 0:
                                UgSSdblux2 = ncFkgVSma.UgSSdblux(true);
                                break;
                            case 1:
                                UgSSdblux2 = ncFkgVSma.UgSSdblux(false);
                                break;
                            case 2:
                                UgSSdblux2 = ncFkgVSma.wZgCypW(true);
                                break;
                            case 3:
                                UgSSdblux2 = ncFkgVSma.wZgCypW(false);
                                break;
                            case 4:
                                UgSSdblux2 = ncFkgVSma.whjgU(true);
                                break;
                            case 5:
                                UgSSdblux2 = ncFkgVSma.whjgU(false);
                                break;
                            case 6:
                                UgSSdblux2 = ncFkgVSma.pCMOplmOO((H2ruV) ncFkgVSma.l844Z, 42.0f, 28.0f, 42.0f, 28.0f);
                                break;
                            case 7:
                                UgSSdblux2 = ncFkgVSma.pCMOplmOO((H2ruV) ncFkgVSma.UgSSdblux, 25.0f, 15.0f, 18.75f, 11.25f);
                                break;
                            case 8:
                                UgSSdblux2 = new PMNuJ88(-100.0f, oq9Xze3p.w1oFEcp8(new DataModel_yluye(Float.valueOf(100.0f), ncFkgVSma.qLct9R1Ik(arrayList2, h2ruV, 60.0f)), new DataModel_yluye(Float.valueOf(-100.0f), ncFkgVSma.qLct9R1Ik(arrayList2, h2ruV, -30.0f))));
                                break;
                            case 9:
                                UgSSdblux2 = ncFkgVSma.AAWjF6fH(true);
                                break;
                            case 10:
                                UgSSdblux2 = ncFkgVSma.AAWjF6fH(false);
                                break;
                            case 11:
                                UgSSdblux2 = ncFkgVSma.ezDzCv6(true);
                                break;
                            case 12:
                                UgSSdblux2 = ncFkgVSma.ezDzCv6(false);
                                break;
                            default:
                                Analytics_hLre3N.ADIKda();
                                return null;
                        }
                        if (UgSSdblux2 != null) {
                            List list = UgSSdblux2.whjgU;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : list) {
                                if (!((Map) ((DataModel_yluye) obj).AAWjF6fH).isEmpty()) {
                                    arrayList3.add(obj);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274((String) dlg4i.invoke(xCwsb)).toString());
                                if (FrFCZD.M2b6zB(DVehOvVpO)) {
                                    DVehOvVpO = xCwsb.name();
                                }
                                String str = DVehOvVpO;
                                try {
                                    String str2 = "a" + (arrayList.size() + 1);
                                    float f = UgSSdblux2.f6rOkeW;
                                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                    int size = arrayList3.size();
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        DataModel_yluye yluyeVar = (DataModel_yluye) obj2;
                                        arrayList4.add(new PoseTrack_Xt3f2(((Number) yluyeVar.ADIKda).floatValue(), (Map) yluyeVar.AAWjF6fH));
                                    }
                                    qTFpCLH = new PoseTrack_YF7Lw(str2, str, f, 100.0f, TimelineKeyframeEngine.ezDzCv6, arrayList4);
                                } catch (Throwable th) {
                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                }
                                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                                if (yF7Lw != null) {
                                    arrayList.add(yF7Lw);
                                }
                            }
                        }
                    }
                }
                return arrayList;
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    public static synchronized Executor rinpGNjq6() {
        ExecutorService executorService;
        synchronized (EffectDef_r20.class) {
            try {
                if (f6rOkeW == null) {
                    String str = to0.f6rOkeW;
                    f6rOkeW = Executors.newSingleThreadExecutor(new y9q3WS4ut(2, "ExoPlayer:BackgroundExecutor"));
                }
                executorService = f6rOkeW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    public static Set rj2oTU(List list) {
        boolean Ads_z;
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((wrznDVW) it.next()).rGxYDgGQl) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : list) {
                        String str = ((wrznDVW) obj).AAWjF6fH;
                        Object obj2 = linkedHashMap.get(str);
                        if (obj2 == null) {
                            obj2 = lwH0w.rj2oTU(str, linkedHashMap);
                        }
                        ((List) obj2).add(obj);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        wrznDVW wrzndvw = (wrznDVW) obj3;
                        if (wrzndvw.rGxYDgGQl && VqSO4Lt(wrzndvw)) {
                            arrayList.add(obj3);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        hashSet.add(((wrznDVW) obj4).f6rOkeW);
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (boolean z2 = true; z2; z2 = Ads_z) {
                        Iterator it2 = list.iterator();
                        Ads_z = false;
                        while (it2.hasNext()) {
                            wrznDVW wrzndvw2 = (wrznDVW) it2.next();
                            BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                            String str2 = wrzndvw2.f6rOkeW;
                            if ((bR5hKZl9 instanceof WqvhZ9) && !EffectDef_s4NUsDJA4.ETXmI(wrzndvw2) && !hashSet.contains(str2)) {
                                Iterable iterable = (List) linkedHashMap.get(str2);
                                if (iterable == null) {
                                    iterable = iSrlW8ZYG.ADIKda;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj5 : iterable) {
                                    BR5hKZl9 bR5hKZl92 = ((wrznDVW) obj5).ul9uLJUM;
                                    if (!(bR5hKZl92 instanceof hXQHzPE1) && !(bR5hKZl92 instanceof Qcmk62) && !(bR5hKZl92 instanceof p1HJVeMJ1) && !(bR5hKZl92 instanceof xnXlp)) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    if (!arrayList2.isEmpty()) {
                                        int size2 = arrayList2.size();
                                        int i2 = 0;
                                        while (i2 < size2) {
                                            Object obj6 = arrayList2.get(i2);
                                            i2++;
                                            if (!hashSet.contains(((wrznDVW) obj6).f6rOkeW)) {
                                                break;
                                            }
                                        }
                                    }
                                    hashSet.add(str2);
                                    linkedHashSet.add(str2);
                                    Ads_z = true;
                                }
                            }
                        }
                    }
                    return linkedHashSet;
                }
            }
        }
        return u3kuG.ADIKda;
    }

    public static Gs0LuPN u7AVZt5(PoseTrack_gUo9vfan guo9vfan) {
        Object obj;
        Map map;
        AT7YH2do aT7YH2do;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Integer num;
        vIMA6 vima6;
        guo9vfan.getClass();
        List list = guo9vfan.VqSO4Lt;
        List<WTz79Z> list2 = guo9vfan.efpUr;
        List list3 = guo9vfan.nccOKIk2y;
        List list4 = guo9vfan.u7AVZt5;
        List<PoseTrack_YF7Lw> list5 = guo9vfan.kYyJL6z;
        Map map2 = guo9vfan.rGxYDgGQl;
        Map map3 = guo9vfan.LjzdkTaiR;
        AT7YH2do aT7YH2do2 = guo9vfan.ETXmI;
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        String str11 = "kind";
        gs0LuPN.v1apS("MODEL3D", "kind");
        Integer valueOf = Integer.valueOf(guo9vfan.yzolvGg);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("schemaVersion", valueOf);
        gs0LuPN.v1apS(guo9vfan.f6rOkeW, "assetId");
        gs0LuPN.v1apS(guo9vfan.whjgU, "assetPath");
        gs0LuPN.v1apS(guo9vfan.ezDzCv6, "format");
        gs0LuPN.v1apS(guo9vfan.QVd7WzeM, "sourceName");
        Gs0LuPN gs0LuPN2 = new Gs0LuPN();
        Integer num2 = 1;
        LinkedHashMap linkedHashMap2 = gs0LuPN2.f6rOkeW;
        linkedHashMap2.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, num2);
        PoseTrack_p9iBoa4Xc p9iboa4xc = guo9vfan.LyrUgTu;
        Integer num3 = p9iboa4xc.f6rOkeW;
        linkedHashMap2.put("animationIndex", Integer.valueOf(num3 != null ? num3.intValue() : -1));
        gs0LuPN2.v1apS(Float.valueOf(p9iboa4xc.whjgU), "timeSeconds");
        gs0LuPN.v1apS(gs0LuPN2, "pose");
        linkedHashMap.put("needsPoseBake", Boolean.valueOf(guo9vfan.wZgCypW));
        if (!map3.isEmpty()) {
            Gs0LuPN gs0LuPN3 = new Gs0LuPN();
            for (Map.Entry entry : map3.entrySet()) {
                gs0LuPN3.v1apS(Float.valueOf(((Number) entry.getValue()).floatValue()), (String) entry.getKey());
            }
            gs0LuPN.v1apS(gs0LuPN3, "morphWeights");
        }
        vIMA6 vima62 = guo9vfan.v1apS;
        String str12 = "source";
        String str13 = "bevelStyle";
        String str14 = "bevel";
        String str15 = "width";
        String str16 = "shape";
        if (vima62 != null) {
            map = map2;
            Gs0LuPN gs0LuPN4 = new Gs0LuPN();
            aT7YH2do = aT7YH2do2;
            LinkedHashMap linkedHashMap3 = gs0LuPN4.f6rOkeW;
            linkedHashMap3.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, num2);
            obj = AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION;
            gs0LuPN4.v1apS(Float.valueOf(vima62.f6rOkeW), "width");
            gs0LuPN4.v1apS(Float.valueOf(vima62.whjgU), "height");
            str = "height";
            gs0LuPN4.v1apS(vima62.ezDzCv6.name(), "fillRule");
            gs0LuPN4.v1apS(Float.valueOf(vima62.ul9uLJUM), "depth");
            gs0LuPN4.v1apS(Float.valueOf(vima62.l844Z), "bevel");
            gs0LuPN4.v1apS(vima62.UgSSdblux, "bevelStyle");
            gs0LuPN4.v1apS(vima62.HFMOOd6dn, "sourceName");
            gs0LuPN4.v1apS(vima62.pCMOplmOO, "sourceLayerId");
            linkedHashMap3.put("sourceTimeMs", Long.valueOf(vima62.ADIKda));
            linkedHashMap3.put("followSource", Boolean.valueOf(vima62.AAWjF6fH));
            qkDvyY qkdvyy = vima62.wZgCypW;
            if (qkdvyy != null) {
                Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                gs0LuPN5.v1apS(qkdvyy.f6rOkeW, "source");
                gs0LuPN5.v1apS(qkdvyy.whjgU, "mode");
                vima6 = vima62;
                gs0LuPN5.LjzdkTaiR("threshold", qkdvyy.ezDzCv6);
                float f = qkdvyy.ul9uLJUM;
                if (f != 20.0f) {
                    gs0LuPN5.v1apS(Float.valueOf(f), "relief");
                }
                float f2 = qkdvyy.l844Z;
                if (f2 != 2.0f) {
                    gs0LuPN5.v1apS(Float.valueOf(f2), "smoothness");
                }
                if (qkdvyy.UgSSdblux) {
                    gs0LuPN5.f6rOkeW.put("invert", Boolean.TRUE);
                }
                gs0LuPN4.v1apS(gs0LuPN5, "photo");
            } else {
                vima6 = vima62;
            }
            owCtUf owctuf = new owCtUf();
            ArrayList whjgU2 = vima6.whjgU();
            int size = whjgU2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = whjgU2.get(i);
                i++;
                float[] fArr = (float[]) obj2;
                ArrayList arrayList = whjgU2;
                owCtUf owctuf2 = new owCtUf();
                int i2 = size;
                int i3 = 0;
                for (int length = fArr.length; i3 < length; length = length) {
                    owctuf2.LyrUgTu(Float.valueOf(fArr[i3]));
                    i3++;
                }
                owctuf.LyrUgTu(owctuf2);
                whjgU2 = arrayList;
                size = i2;
            }
            gs0LuPN4.v1apS(owctuf, "contours");
            gs0LuPN.v1apS(gs0LuPN4, "shape");
        } else {
            obj = AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION;
            map = map2;
            aT7YH2do = aT7YH2do2;
            str = "height";
        }
        String str17 = guo9vfan.O6GpiiET;
        if (str17 != null) {
            gs0LuPN.v1apS(str17, "customRig");
            gs0LuPN.v1apS(EffectDef_b22.ABtCvv(str17), "customRigWeights");
        }
        if (!map.isEmpty()) {
            Gs0LuPN gs0LuPN6 = new Gs0LuPN();
            for (Map.Entry entry2 : map.entrySet()) {
                gs0LuPN6.v1apS(nRQYckxJL((H2ruV) entry2.getValue()), (String) entry2.getKey());
            }
            gs0LuPN.v1apS(gs0LuPN6, "bonePose");
        }
        String str18 = "max";
        String str19 = "min";
        String str20 = "bones";
        if (list5.isEmpty()) {
            str2 = "max";
            str3 = "source";
            str4 = "bevelStyle";
            str5 = "shape";
            str6 = "min";
            str7 = "bevel";
            str8 = "width";
        } else {
            owCtUf owctuf3 = new owCtUf();
            for (PoseTrack_YF7Lw yF7Lw : list5) {
                String str21 = str12;
                String str22 = str15;
                Gs0LuPN gs0LuPN7 = new Gs0LuPN();
                String str23 = str13;
                gs0LuPN7.v1apS(yF7Lw.f6rOkeW, "id");
                gs0LuPN7.v1apS(yF7Lw.whjgU, "name");
                String str24 = str16;
                gs0LuPN7.LjzdkTaiR(str19, yF7Lw.ezDzCv6);
                gs0LuPN7.LjzdkTaiR(str18, yF7Lw.ul9uLJUM);
                String str25 = str18;
                gs0LuPN7.LjzdkTaiR("base", yF7Lw.l844Z);
                owCtUf owctuf4 = new owCtUf();
                Iterator it = yF7Lw.UgSSdblux.iterator();
                while (it.hasNext()) {
                    PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) it.next();
                    Gs0LuPN gs0LuPN8 = new Gs0LuPN();
                    Iterator it2 = it;
                    String str26 = str19;
                    String str27 = str14;
                    gs0LuPN8.LjzdkTaiR(ES6Iterator.VALUE_PROPERTY, xt3f2.f6rOkeW);
                    Gs0LuPN gs0LuPN9 = new Gs0LuPN();
                    for (Map.Entry entry3 : xt3f2.whjgU.entrySet()) {
                        gs0LuPN9.v1apS(nRQYckxJL((H2ruV) entry3.getValue()), (String) entry3.getKey());
                    }
                    gs0LuPN8.v1apS(gs0LuPN9, "bones");
                    owctuf4.LyrUgTu(gs0LuPN8);
                    it = it2;
                    str14 = str27;
                    str19 = str26;
                }
                gs0LuPN7.v1apS(owctuf4, "points");
                owctuf3.LyrUgTu(gs0LuPN7);
                str15 = str22;
                str12 = str21;
                str13 = str23;
                str16 = str24;
                str18 = str25;
            }
            str2 = str18;
            str3 = str12;
            str4 = str13;
            str5 = str16;
            str6 = str19;
            str7 = str14;
            str8 = str15;
            gs0LuPN.v1apS(owctuf3, "poseControls");
        }
        String str28 = "rotation";
        String str29 = "color";
        if (list4.isEmpty()) {
            str9 = "rotation";
            str10 = "color";
        } else {
            owCtUf owctuf5 = new owCtUf();
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                ziZyFV zizyfv = (ziZyFV) it3.next();
                Gs0LuPN gs0LuPN10 = new Gs0LuPN();
                Iterator it4 = it3;
                gs0LuPN10.v1apS(zizyfv.f6rOkeW, "id");
                gs0LuPN10.v1apS(zizyfv.whjgU, "name");
                gs0LuPN10.v1apS(zizyfv.ezDzCv6.name(), str11);
                owCtUf owctuf6 = new owCtUf();
                String str30 = str11;
                for (Iterator it5 = zizyfv.ul9uLJUM.iterator(); it5.hasNext(); it5 = it5) {
                    owctuf6.LyrUgTu((String) it5.next());
                }
                gs0LuPN10.v1apS(owctuf6, "bones");
                gs0LuPN10.v1apS(zizyfv.l844Z.name(), str5);
                Integer valueOf2 = Integer.valueOf(zizyfv.UgSSdblux);
                LinkedHashMap linkedHashMap4 = gs0LuPN10.f6rOkeW;
                linkedHashMap4.put(str29, valueOf2);
                String str31 = str29;
                gs0LuPN10.LjzdkTaiR("size", zizyfv.HFMOOd6dn);
                gs0LuPN10.v1apS(nRQYckxJL(zizyfv.pCMOplmOO), "position");
                gs0LuPN10.v1apS(nRQYckxJL(zizyfv.ADIKda), "pole");
                gs0LuPN10.v1apS(nRQYckxJL(zizyfv.AAWjF6fH), str28);
                String str32 = str28;
                gs0LuPN10.LjzdkTaiR("stickX", zizyfv.QVd7WzeM);
                gs0LuPN10.LjzdkTaiR("stickY", zizyfv.ETXmI);
                gs0LuPN10.LjzdkTaiR("weight", zizyfv.yzolvGg);
                linkedHashMap4.put("spread", Boolean.valueOf(zizyfv.LyrUgTu));
                gs0LuPN10.v1apS(nRQYckxJL(zizyfv.VqSO4Lt), "aim");
                String str33 = zizyfv.wZgCypW;
                if (str33 != null) {
                    gs0LuPN10.v1apS(str33, "controlX");
                }
                String str34 = zizyfv.K9OlLG;
                if (str34 != null) {
                    gs0LuPN10.v1apS(str34, "controlY");
                }
                if (zizyfv.qLct9R1Ik) {
                    linkedHashMap4.put("invertY", Boolean.TRUE);
                }
                owctuf5.LyrUgTu(gs0LuPN10);
                it3 = it4;
                str11 = str30;
                str29 = str31;
                str28 = str32;
            }
            str9 = str28;
            str10 = str29;
            gs0LuPN.v1apS(owctuf5, "handles");
        }
        if (list3.isEmpty()) {
            num = num2;
        } else {
            owCtUf owctuf7 = new owCtUf();
            Iterator it6 = list3.iterator();
            while (it6.hasNext()) {
                Z0ijdx5D z0ijdx5D = (Z0ijdx5D) it6.next();
                Gs0LuPN gs0LuPN11 = new Gs0LuPN();
                gs0LuPN11.v1apS(z0ijdx5D.f6rOkeW, "id");
                gs0LuPN11.v1apS(z0ijdx5D.whjgU, "name");
                owCtUf owctuf8 = new owCtUf();
                Iterator it7 = it6;
                for (Iterator it8 = z0ijdx5D.ezDzCv6.iterator(); it8.hasNext(); it8 = it8) {
                    owctuf8.LyrUgTu((String) it8.next());
                }
                gs0LuPN11.v1apS(owctuf8, str20);
                owCtUf owctuf9 = new owCtUf();
                for (Iterator it9 = z0ijdx5D.ul9uLJUM.iterator(); it9.hasNext(); it9 = it9) {
                    owctuf9.f6rOkeW.add(Integer.valueOf(((Number) it9.next()).intValue()));
                    str20 = str20;
                }
                String str35 = str20;
                gs0LuPN11.v1apS(owctuf9, "parents");
                Integer num4 = num2;
                gs0LuPN11.LjzdkTaiR("stiffness", z0ijdx5D.l844Z);
                gs0LuPN11.LjzdkTaiR("drag", z0ijdx5D.UgSSdblux);
                gs0LuPN11.LjzdkTaiR("gravity", z0ijdx5D.HFMOOd6dn);
                gs0LuPN11.LjzdkTaiR("radius", z0ijdx5D.pCMOplmOO);
                Boolean valueOf3 = Boolean.valueOf(z0ijdx5D.ADIKda);
                LinkedHashMap linkedHashMap5 = gs0LuPN11.f6rOkeW;
                linkedHashMap5.put("collide", valueOf3);
                linkedHashMap5.put("enabled", Boolean.valueOf(z0ijdx5D.AAWjF6fH));
                gs0LuPN11.LjzdkTaiR("weight", z0ijdx5D.QVd7WzeM);
                owctuf7.LyrUgTu(gs0LuPN11);
                num2 = num4;
                it6 = it7;
                str20 = str35;
            }
            num = num2;
            gs0LuPN.v1apS(owctuf7, "springs");
        }
        if (!list2.isEmpty()) {
            owCtUf owctuf10 = new owCtUf();
            for (WTz79Z wTz79Z : list2) {
                Gs0LuPN gs0LuPN12 = new Gs0LuPN();
                gs0LuPN12.v1apS(wTz79Z.f6rOkeW, "id");
                gs0LuPN12.v1apS(wTz79Z.whjgU, "bone");
                gs0LuPN12.v1apS(nRQYckxJL(wTz79Z.ezDzCv6), "offset");
                gs0LuPN12.LjzdkTaiR("radius", wTz79Z.ul9uLJUM);
                H2ruV h2ruV = wTz79Z.l844Z;
                if (h2ruV != null) {
                    gs0LuPN12.v1apS(nRQYckxJL(h2ruV), "tail");
                }
                owctuf10.LyrUgTu(gs0LuPN12);
            }
            gs0LuPN.v1apS(owctuf10, "springColliders");
        }
        if (!list.isEmpty()) {
            owCtUf owctuf11 = new owCtUf();
            for (Iterator it10 = list.iterator(); it10.hasNext(); it10 = it10) {
                R7ZJN r7zjn = (R7ZJN) it10.next();
                Gs0LuPN gs0LuPN13 = new Gs0LuPN();
                gs0LuPN13.f6rOkeW.put("index", Integer.valueOf(r7zjn.f6rOkeW));
                gs0LuPN13.v1apS(r7zjn.whjgU, "name");
                gs0LuPN13.LjzdkTaiR("duration", r7zjn.ezDzCv6);
                owctuf11.LyrUgTu(gs0LuPN13);
            }
            gs0LuPN.v1apS(owctuf11, "clips");
        }
        HsZSY hsZSY = guo9vfan.qLct9R1Ik;
        if (!EffectDef_kpF3wsvz.efpUr(hsZSY, new HsZSY((Integer) null, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, 31))) {
            Gs0LuPN gs0LuPN14 = new Gs0LuPN();
            LinkedHashMap linkedHashMap6 = gs0LuPN14.f6rOkeW;
            linkedHashMap6.put(obj, num);
            Integer num5 = hsZSY.f6rOkeW;
            linkedHashMap6.put("clip", Integer.valueOf(num5 != null ? num5.intValue() : -1));
            gs0LuPN14.LjzdkTaiR("speed", hsZSY.whjgU);
            linkedHashMap6.put("loop", Boolean.valueOf(hsZSY.ezDzCv6));
            gs0LuPN14.LjzdkTaiR("offset", hsZSY.ul9uLJUM);
            gs0LuPN.v1apS(gs0LuPN14, "animation");
        }
        ieDEI iedei = guo9vfan.K9OlLG;
        if (iedei != null) {
            Gs0LuPN gs0LuPN15 = new Gs0LuPN();
            Integer valueOf4 = Integer.valueOf(iedei.f6rOkeW);
            LinkedHashMap linkedHashMap7 = gs0LuPN15.f6rOkeW;
            linkedHashMap7.put("triangleCount", valueOf4);
            linkedHashMap7.put("vertexCount", Integer.valueOf(iedei.whjgU));
            linkedHashMap7.put("textureCount", Integer.valueOf(iedei.ezDzCv6));
            gs0LuPN15.v1apS(iedei.ul9uLJUM, "tier");
            gs0LuPN.v1apS(gs0LuPN15, "sourceInfo");
        }
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        if (bNCXrIt != null) {
            Gs0LuPN gs0LuPN16 = new Gs0LuPN();
            gs0LuPN16.v1apS(bNCXrIt.f6rOkeW, "text");
            String str36 = bNCXrIt.whjgU;
            if (str36 != null) {
                gs0LuPN16.v1apS(str36, "fontFamily");
            }
            Boolean valueOf5 = Boolean.valueOf(bNCXrIt.ezDzCv6);
            LinkedHashMap linkedHashMap8 = gs0LuPN16.f6rOkeW;
            linkedHashMap8.put("bold", valueOf5);
            linkedHashMap8.put("italic", Boolean.valueOf(bNCXrIt.ul9uLJUM));
            gs0LuPN16.v1apS(bNCXrIt.l844Z, "align");
            gs0LuPN16.v1apS(Float.valueOf(bNCXrIt.UgSSdblux), "size");
            gs0LuPN16.v1apS(Float.valueOf(bNCXrIt.HFMOOd6dn), "depth");
            gs0LuPN16.v1apS(Float.valueOf(bNCXrIt.pCMOplmOO), str7);
            gs0LuPN16.v1apS(bNCXrIt.ADIKda, str4);
            gs0LuPN.v1apS(gs0LuPN16, "text");
        }
        gs0LuPN.v1apS(nRQYckxJL(guo9vfan.ul9uLJUM.f6rOkeW), str6);
        gs0LuPN.v1apS(nRQYckxJL(guo9vfan.ul9uLJUM.whjgU), str2);
        gs0LuPN.v1apS(nRQYckxJL(guo9vfan.l844Z), "sourceCenter");
        gs0LuPN.v1apS(Float.valueOf(guo9vfan.UgSSdblux), "importScale");
        gs0LuPN.v1apS(Float.valueOf(guo9vfan.HFMOOd6dn), str8);
        gs0LuPN.v1apS(Float.valueOf(guo9vfan.pCMOplmOO), str);
        Gs0LuPN gs0LuPN17 = new Gs0LuPN();
        for (Map.Entry entry4 : guo9vfan.AAWjF6fH.entrySet()) {
            gs0LuPN17.v1apS((String) entry4.getValue(), (String) entry4.getKey());
        }
        gs0LuPN.v1apS(gs0LuPN17, "dependencies");
        owCtUf owctuf12 = new owCtUf();
        Iterator it11 = guo9vfan.ADIKda.iterator();
        while (it11.hasNext()) {
            kwxop kwxopVar = (kwxop) it11.next();
            Gs0LuPN gs0LuPN18 = new Gs0LuPN();
            gs0LuPN18.v1apS(kwxopVar.f6rOkeW, "id");
            gs0LuPN18.v1apS(kwxopVar.whjgU, "name");
            gs0LuPN18.v1apS(kwxopVar.ezDzCv6, "shader");
            gs0LuPN18.v1apS(kwxopVar.UgSSdblux, "alphaMode");
            gs0LuPN18.f6rOkeW.put("doubleSided", Boolean.valueOf(kwxopVar.HFMOOd6dn));
            Gs0LuPN gs0LuPN19 = new Gs0LuPN();
            for (Map.Entry entry5 : kwxopVar.ul9uLJUM.entrySet()) {
                gs0LuPN19.v1apS(Float.valueOf(((Number) entry5.getValue()).floatValue()), (String) entry5.getKey());
            }
            gs0LuPN18.v1apS(gs0LuPN19, "values");
            Gs0LuPN gs0LuPN20 = new Gs0LuPN();
            for (Map.Entry entry6 : kwxopVar.l844Z.entrySet()) {
                String str37 = (String) entry6.getKey();
                tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) entry6.getValue();
                Gs0LuPN gs0LuPN21 = new Gs0LuPN();
                gs0LuPN21.v1apS(tvamoqaij.f6rOkeW, str3);
                Integer valueOf6 = Integer.valueOf(tvamoqaij.whjgU);
                LinkedHashMap linkedHashMap9 = gs0LuPN21.f6rOkeW;
                linkedHashMap9.put("texCoord", valueOf6);
                gs0LuPN21.v1apS(tvamoqaij.ezDzCv6, "colorSpace");
                linkedHashMap9.put("wrapS", Integer.valueOf(tvamoqaij.ul9uLJUM));
                linkedHashMap9.put("wrapT", Integer.valueOf(tvamoqaij.l844Z));
                linkedHashMap9.put("minFilter", Integer.valueOf(tvamoqaij.UgSSdblux));
                linkedHashMap9.put("magFilter", Integer.valueOf(tvamoqaij.HFMOOd6dn));
                gs0LuPN20.v1apS(gs0LuPN21, str37);
                it11 = it11;
            }
            gs0LuPN18.v1apS(gs0LuPN20, "textures");
            owctuf12.LyrUgTu(gs0LuPN18);
            it11 = it11;
        }
        gs0LuPN.v1apS(owctuf12, "materials");
        Gs0LuPN gs0LuPN22 = new Gs0LuPN();
        Gs0LuPN gs0LuPN23 = new Gs0LuPN();
        AT7YH2do aT7YH2do3 = aT7YH2do;
        LP8aN lP8aN = aT7YH2do3.AAWjF6fH;
        w3fDSVV w3fdsvv = aT7YH2do3.HFMOOd6dn;
        gs0LuPN23.f6rOkeW.put("enabled", Boolean.valueOf(lP8aN.f6rOkeW));
        gs0LuPN23.v1apS(Float.valueOf(aT7YH2do3.AAWjF6fH.whjgU), "strength");
        gs0LuPN23.v1apS(Float.valueOf(aT7YH2do3.AAWjF6fH.ezDzCv6), "radius");
        gs0LuPN22.v1apS(gs0LuPN23, "ao");
        Boolean valueOf7 = Boolean.valueOf(aT7YH2do3.pCMOplmOO);
        LinkedHashMap linkedHashMap10 = gs0LuPN22.f6rOkeW;
        linkedHashMap10.put("useSceneLights", valueOf7);
        Gs0LuPN gs0LuPN24 = new Gs0LuPN();
        Boolean valueOf8 = Boolean.valueOf(w3fdsvv.f6rOkeW);
        LinkedHashMap linkedHashMap11 = gs0LuPN24.f6rOkeW;
        linkedHashMap11.put("enabled", valueOf8);
        gs0LuPN24.v1apS(Float.valueOf(w3fdsvv.whjgU), "strength");
        gs0LuPN24.v1apS(Float.valueOf(w3fdsvv.ezDzCv6), "softness");
        linkedHashMap11.put("catcher", Boolean.valueOf(w3fdsvv.ul9uLJUM));
        gs0LuPN24.v1apS(Float.valueOf(w3fdsvv.l844Z), "catcherOffset");
        gs0LuPN22.v1apS(gs0LuPN24, "shadows");
        gs0LuPN22.v1apS(aT7YH2do3.f6rOkeW, "space");
        gs0LuPN22.v1apS(Float.valueOf(aT7YH2do3.whjgU), "ambient");
        gs0LuPN22.v1apS(nRQYckxJL(aT7YH2do3.ul9uLJUM), "ambientColor");
        linkedHashMap10.put("presetVersion", Integer.valueOf(aT7YH2do3.ezDzCv6));
        moqyAYg moqyayg = aT7YH2do3.l844Z;
        if (moqyayg != null) {
            Gs0LuPN gs0LuPN25 = new Gs0LuPN();
            gs0LuPN25.v1apS(moqyayg.f6rOkeW, "image");
            gs0LuPN25.f6rOkeW.put("panorama", Boolean.valueOf(moqyayg.whjgU));
            gs0LuPN25.v1apS(Float.valueOf(moqyayg.ezDzCv6), "intensity");
            gs0LuPN25.v1apS(Float.valueOf(moqyayg.ul9uLJUM), str9);
            gs0LuPN22.v1apS(gs0LuPN25, "environment");
        }
        owCtUf owctuf13 = new owCtUf();
        for (KluSSK kluSSK : aT7YH2do3.UgSSdblux) {
            Gs0LuPN gs0LuPN26 = new Gs0LuPN();
            gs0LuPN26.v1apS(kluSSK.f6rOkeW, "id");
            gs0LuPN26.v1apS(nRQYckxJL(kluSSK.whjgU), "direction");
            gs0LuPN26.v1apS(nRQYckxJL(kluSSK.ul9uLJUM), str10);
            gs0LuPN26.v1apS(Float.valueOf(kluSSK.ezDzCv6), "intensity");
            owctuf13.LyrUgTu(gs0LuPN26);
        }
        gs0LuPN22.v1apS(owctuf13, "lights");
        gs0LuPN.v1apS(gs0LuPN22, "lighting");
        return gs0LuPN;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List udFZ2CUi(owCtUf owctuf) {
        Object qTFpCLH;
        WTz79Z wTz79Z;
        Gs0LuPN ul9uLJUM2;
        owCtUf LyrUgTu2;
        Object qTFpCLH2;
        H2ruV h2ruV;
        owCtUf LyrUgTu3;
        Object qTFpCLH3;
        H2ruV h2ruV2;
        if (owctuf == null) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList();
        int size = owctuf.f6rOkeW.size();
        for (int i = 0; i < size && arrayList.size() < 32; i++) {
            try {
                ul9uLJUM2 = owctuf.ul9uLJUM(i);
                LyrUgTu2 = ul9uLJUM2.LyrUgTu("offset");
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (LyrUgTu2 != null) {
                try {
                    qTFpCLH2 = w1oFEcp8(LyrUgTu2);
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    qTFpCLH2 = null;
                }
                h2ruV = (H2ruV) qTFpCLH2;
                if (h2ruV == null) {
                }
                H2ruV h2ruV3 = h2ruV;
                LyrUgTu3 = ul9uLJUM2.LyrUgTu("tail");
                if (LyrUgTu3 != null) {
                    try {
                        qTFpCLH3 = w1oFEcp8(LyrUgTu3);
                    } catch (Throwable th3) {
                        qTFpCLH3 = new DataModel_QTFpCLH(th3);
                    }
                    if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                        qTFpCLH3 = null;
                    }
                    H2ruV h2ruV4 = (H2ruV) qTFpCLH3;
                    if (h2ruV4 != null) {
                        h2ruV2 = new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV4.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV4.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV4.ezDzCv6, -20000.0f, 20000.0f));
                        String pCMOplmOO2 = ul9uLJUM2.pCMOplmOO("id");
                        String pCMOplmOO3 = ul9uLJUM2.pCMOplmOO("bone");
                        H2ruV h2ruV5 = new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.ezDzCv6, -20000.0f, 20000.0f));
                        float ezDzCv62 = (float) ul9uLJUM2.ezDzCv6("radius");
                        qTFpCLH = new WTz79Z(pCMOplmOO2, pCMOplmOO3, h2ruV5, ezDzCv62 > 20000.0f ? 20000.0f : ezDzCv62, h2ruV2);
                        wTz79Z = (WTz79Z) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                        if (wTz79Z != null) {
                            if (!arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    if (EffectDef_kpF3wsvz.efpUr(((WTz79Z) obj).f6rOkeW, wTz79Z.f6rOkeW)) {
                                        break;
                                    }
                                }
                            }
                            arrayList.add(wTz79Z);
                        }
                    }
                }
                h2ruV2 = null;
                String pCMOplmOO22 = ul9uLJUM2.pCMOplmOO("id");
                String pCMOplmOO32 = ul9uLJUM2.pCMOplmOO("bone");
                H2ruV h2ruV52 = new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV3.ezDzCv6, -20000.0f, 20000.0f));
                float ezDzCv622 = (float) ul9uLJUM2.ezDzCv6("radius");
                qTFpCLH = new WTz79Z(pCMOplmOO22, pCMOplmOO32, h2ruV52, ezDzCv622 > 20000.0f ? 20000.0f : ezDzCv622, h2ruV2);
                wTz79Z = (WTz79Z) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (wTz79Z != null) {
                }
            }
            h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            H2ruV h2ruV32 = h2ruV;
            LyrUgTu3 = ul9uLJUM2.LyrUgTu("tail");
            if (LyrUgTu3 != null) {
            }
            h2ruV2 = null;
            String pCMOplmOO222 = ul9uLJUM2.pCMOplmOO("id");
            String pCMOplmOO322 = ul9uLJUM2.pCMOplmOO("bone");
            H2ruV h2ruV522 = new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV32.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV32.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV32.ezDzCv6, -20000.0f, 20000.0f));
            float ezDzCv6222 = (float) ul9uLJUM2.ezDzCv6("radius");
            qTFpCLH = new WTz79Z(pCMOplmOO222, pCMOplmOO322, h2ruV522, ezDzCv6222 > 20000.0f ? 20000.0f : ezDzCv6222, h2ruV2);
            wTz79Z = (WTz79Z) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            if (wTz79Z != null) {
            }
        }
        return arrayList;
    }

    public static final void ul9uLJUM(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_mLnolHr mlnolhr, qqwvC3 qqwvc3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1055276397);
        int i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(mlnolhr) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(qqwvc3) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            EffectDef_b22.yzolvGg(EffectDef_ahYTF0COw.ABtCvv(-933153643, new MediaCodec_iPX7E8r(mlnolhr, xxxbs8, qqwvc3, EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS)), a9wpCYS), a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(oeH2scV0n, xxxbs8, mlnolhr, qqwvc3, i, 13);
        }
    }

    public static List v1apS(double d, double d2, ArrayList arrayList) {
        if (arrayList.size() <= 2) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList.get(0));
        int i = 0;
        for (int i2 = 2; i2 < arrayList.size(); i2++) {
            RjEJB rjEJB = (RjEJB) arrayList.get(i);
            RjEJB rjEJB2 = (RjEJB) arrayList.get(i2);
            int i3 = i + 1;
            while (true) {
                if (i3 < i2) {
                    long j = ((RjEJB) arrayList.get(i3)).f6rOkeW;
                    long j2 = rjEJB.f6rOkeW;
                    double max = (j - j2) / Math.max(1L, rjEJB2.f6rOkeW - j2);
                    int i4 = 0;
                    while (i4 < 6) {
                        if (Math.abs((((LjzdkTaiR(rjEJB2, i4) - LjzdkTaiR(rjEJB, i4)) * max) + LjzdkTaiR(rjEJB, i4)) - LjzdkTaiR((RjEJB) arrayList.get(i3), i4)) > (i4 < 3 ? d : d2)) {
                            i = i2 - 1;
                            arrayList2.add(arrayList.get(i));
                            break;
                        }
                        i4++;
                    }
                    i3++;
                }
            }
        }
        arrayList2.add(BVWVeKmIb.Kw4VCW3(arrayList));
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List vm8bbaTX(List list) {
        boolean Ads_z;
        List<wrznDVW> QsFrG = QsFrG(list);
        Map qLct9R1Ik2 = qLct9R1Ik(QsFrG);
        if (qLct9R1Ik2.isEmpty()) {
            return list;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int i = 10;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(QsFrG, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : QsFrG) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        for (Map.Entry entry : qLct9R1Ik2.entrySet()) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            wrznDVW wrzndvw = (wrznDVW) linkedHashMap.get(str);
            if (wrzndvw != null) {
                String ETXmI2 = lwH0w.ETXmI("⧉clip:", str);
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get((String) it.next());
                    if (wrzndvw2 != null) {
                        arrayList.add(wrzndvw2);
                    }
                }
                ArrayList Iae6nVod2 = BVWVeKmIb.Iae6nVod2(arrayList, wrzndvw);
                int size = Iae6nVod2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = Iae6nVod2.get(i2);
                    i2++;
                    hashMap.put(((wrznDVW) obj2).f6rOkeW, ETXmI2);
                }
                Object K54fJgGL = BVWVeKmIb.K54fJgGL(list2);
                String str2 = wrzndvw.whjgU;
                rMiNPd rminpd = rMiNPd.GROUP;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(Iae6nVod2, i));
                int size2 = Iae6nVod2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = Iae6nVod2.get(i3);
                    i3++;
                    arrayList2.add(((wrznDVW) obj3).f6rOkeW);
                }
                if (!Iae6nVod2.isEmpty()) {
                    int size3 = Iae6nVod2.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = Iae6nVod2.get(i4);
                        i4++;
                        wrznDVW wrzndvw3 = (wrznDVW) obj4;
                        if (wrzndvw3.ETXmI || pE6DD.l844Z(wrzndvw3)) {
                            break;
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                String str3 = wrzndvw.AAWjF6fH;
                while (str3 != null && hashSet.add(str3)) {
                    wrznDVW wrzndvw4 = (wrznDVW) linkedHashMap.get(str3);
                    if (wrzndvw4 == null || !pE6DD.l844Z(wrzndvw4)) {
                        break;
                    }
                    if (wrzndvw4.ETXmI) {
                        Ads_z = true;
                    } else {
                        str3 = wrzndvw4.AAWjF6fH;
                    }
                }
                Ads_z = false;
                hashMap2.put(K54fJgGL, new wrznDVW(ETXmI2, str2, rminpd, new WqvhZ9(arrayList2, null, null, Ads_z, null, 22), null, false, 0 == true ? 1 : 0, 0L, 0L, wrzndvw.AAWjF6fH, null, false, false, false, null, null, null, null, null, false, null, 2094576));
                i = 10;
            }
        }
        ArrayList arrayList3 = new ArrayList(hashMap2.size() + QsFrG.size());
        for (wrznDVW wrzndvw5 : QsFrG) {
            wrznDVW wrzndvw6 = (wrznDVW) hashMap2.get(wrzndvw5.f6rOkeW);
            if (wrzndvw6 != null) {
                arrayList3.add(wrzndvw6);
            }
            String str4 = (String) hashMap.get(wrzndvw5.f6rOkeW);
            if (str4 != null) {
                wrzndvw5 = wrznDVW.whjgU(wrzndvw5, null, null, null, null, null, null, 0L, 0L, str4, null, false, false, false, null, null, null, null, null, false, null, 2096639);
            }
            arrayList3.add(wrzndvw5);
        }
        return arrayList3;
    }

    public static final H2ruV vnhhF08tq(Gs0LuPN gs0LuPN, String str, String str2) {
        Object qTFpCLH;
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu(str);
        if (LyrUgTu2 != null) {
            try {
                qTFpCLH = w1oFEcp8(LyrUgTu2);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            H2ruV h2ruV = (H2ruV) qTFpCLH;
            if (h2ruV != null) {
                H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
                PZx69Wt ADIKda2 = QZ1oqTZB.ADIKda(str2.concat(".x"));
                return new H2ruV(((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(h2ruV.f6rOkeW), ADIKda2)).floatValue(), ((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(h2ruV.whjgU), ADIKda2)).floatValue(), ((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(h2ruV.ezDzCv6), ADIKda2)).floatValue());
            }
        }
        return new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    }

    public static H2ruV w1oFEcp8(owCtUf owctuf) {
        if (owctuf.f6rOkeW.size() == 3) {
            return new H2ruV((float) owctuf.whjgU(0), (float) owctuf.whjgU(1), (float) owctuf.whjgU(2));
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = LyrUgTu;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FiberManualRecord", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 12.0f));
        arrayList.add(new EvZ61(-8.0f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(8.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, true, true, 16.0f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(8.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, true, true, -16.0f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LyrUgTu = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 wG8XtF() {
        PKZt48 pKZt48 = yzolvGg;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Animation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(15.0f, 2.0f);
        HFMOOd6dn2.l844Z(-2.71f, TimelineKeyframeEngine.ezDzCv6, -5.05f, 1.54f, -6.22f, 3.78f);
        HFMOOd6dn2.l844Z(-1.28f, 0.67f, -2.34f, 1.72f, -3.0f, 3.0f);
        HFMOOd6dn2.ul9uLJUM(3.54f, 9.95f, 2.0f, 12.29f, 2.0f, 15.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.87f, 3.13f, 7.0f, 7.0f, 7.0f);
        HFMOOd6dn2.l844Z(2.71f, TimelineKeyframeEngine.ezDzCv6, 5.05f, -1.54f, 6.22f, -3.78f);
        HFMOOd6dn2.l844Z(1.28f, -0.67f, 2.34f, -1.72f, 3.0f, -3.0f);
        HFMOOd6dn2.ul9uLJUM(20.46f, 14.05f, 22.0f, 11.71f, 22.0f, 9.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(9.0f, 20.0f);
        HFMOOd6dn2.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, -2.24f, -5.0f, -5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.12f, 0.37f, -2.16f, 1.0f, -3.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.87f, 3.13f, 7.0f, 7.0f, 7.0f);
        HFMOOd6dn2.l844Z(-0.84f, 0.63f, -1.88f, 1.0f, -3.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 17.0f);
        HFMOOd6dn2.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, -2.24f, -5.0f, -5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.12f, 0.37f, -2.16f, 1.0f, -3.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.86f, 3.13f, 6.99f, 7.0f, 7.0f);
        HFMOOd6dn2.l844Z(-0.84f, 0.63f, -1.88f, 1.0f, -3.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(16.7f, 13.7f);
        HFMOOd6dn2.l844Z(-0.53f, 0.19f, -1.1f, 0.3f, -1.7f, 0.3f);
        HFMOOd6dn2.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, -2.24f, -5.0f, -5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.6f, 0.11f, -1.17f, 0.3f, -1.7f);
        HFMOOd6dn2.l844Z(0.53f, -0.19f, 1.1f, -0.3f, 1.7f, -0.3f);
        HFMOOd6dn2.l844Z(2.76f, TimelineKeyframeEngine.ezDzCv6, 5.0f, 2.24f, 5.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.6f, -0.11f, 1.17f, -0.3f, 1.7f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 12.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -3.86f, -3.13f, -6.99f, -7.0f, -7.0f);
        HFMOOd6dn2.l844Z(0.84f, -0.63f, 1.87f, -1.0f, 3.0f, -1.0f);
        HFMOOd6dn2.l844Z(2.76f, TimelineKeyframeEngine.ezDzCv6, 5.0f, 2.24f, 5.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.12f, -0.37f, 2.16f, -1.0f, 3.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        yzolvGg = whjgU2;
        return whjgU2;
    }

    public static long[] wZgCypW(utsFAYc utsfayc) {
        double d;
        int[] iArr;
        float[] fArr;
        int[] iArr2;
        float[] fArr2;
        int[] iArr3;
        utsfayc.getClass();
        int whjgU2 = utsfayc.whjgU();
        int f6rOkeW2 = utsfayc.f6rOkeW();
        int[] iArr4 = utsfayc.whjgU;
        float[] fArr3 = utsfayc.f6rOkeW;
        int i = utsfayc.ul9uLJUM;
        if (i < 1) {
            i = 1;
        }
        int[] iArr5 = new int[whjgU2];
        int i2 = 0;
        for (int i3 = 0; i3 < whjgU2; i3++) {
            iArr5[i3] = -1;
        }
        int i4 = 0;
        while (i4 < f6rOkeW2) {
            int[] iArr6 = utsfayc.ezDzCv6;
            int Nz1TwXGk = i4 < iArr6.length ? EffectDef_p54LN8d.Nz1TwXGk(iArr6[i4], 0, i - 1) : 0;
            for (int i5 = 0; i5 < 3; i5++) {
                iArr5[iArr4[(i4 * 3) + i5]] = Nz1TwXGk;
            }
            i4++;
        }
        int[] iArr7 = new int[whjgU2];
        for (int i6 = 0; i6 < f6rOkeW2; i6++) {
            for (int i7 = 0; i7 < 3; i7++) {
                int Ads_i8 = iArr4[(i6 * 3) + i7];
                iArr7[Ads_i8] = iArr7[Ads_i8] + 2;
            }
        }
        int[] iArr8 = new int[whjgU2 + 1];
        int UI_i9 = 0;
        while (UI_i9 < whjgU2) {
            int i10 = UI_i9 + 1;
            iArr8[i10] = iArr8[UI_i9] + iArr7[UI_i9];
            UI_i9 = i10;
        }
        int[] iArr9 = new int[whjgU2];
        int[] iArr10 = new int[iArr8[whjgU2]];
        for (int i11 = 0; i11 < f6rOkeW2; i11++) {
            int i12 = i11 * 3;
            int i13 = iArr4[i12];
            int i14 = iArr4[i12 + 1];
            int i15 = iArr4[i12 + 2];
            int i16 = iArr8[i13];
            int i17 = iArr9[i13];
            iArr9[i13] = i17 + 1;
            iArr10[i16 + i17] = i14;
            int i18 = iArr8[i13];
            int i19 = iArr9[i13];
            iArr9[i13] = i19 + 1;
            iArr10[i18 + i19] = i15;
            int i20 = iArr8[i14];
            int DataModel_i21 = iArr9[i14];
            iArr9[i14] = DataModel_i21 + 1;
            iArr10[i20 + DataModel_i21] = i13;
            int i22 = iArr8[i14];
            int i23 = iArr9[i14];
            iArr9[i14] = i23 + 1;
            iArr10[i22 + i23] = i15;
            int i24 = iArr8[i15];
            int i25 = iArr9[i15];
            iArr9[i15] = i25 + 1;
            iArr10[i24 + i25] = i13;
            int i26 = iArr8[i15];
            int i27 = iArr9[i15];
            iArr9[i15] = i27 + 1;
            iArr10[i26 + i27] = i14;
        }
        double[] dArr = new double[whjgU2];
        int i28 = 0;
        while (true) {
            d = Double.MAX_VALUE;
            if (i28 >= whjgU2) {
                break;
            }
            dArr[i28] = Double.MAX_VALUE;
            i28++;
        }
        boolean[] zArr = new boolean[whjgU2];
        int i29 = 0;
        while (i29 < i) {
            int i30 = i2;
            double d2 = 0.0d;
            double d3 = 0.0d;
            while (i2 < whjgU2) {
                double d4 = d;
                if (iArr5[i2] == i29) {
                    int i31 = i2 * 2;
                    iArr3 = iArr10;
                    d2 += fArr3[i31];
                    d3 += fArr3[i31 + 1];
                    i30++;
                } else {
                    iArr3 = iArr10;
                }
                i2++;
                iArr10 = iArr3;
                d = d4;
            }
            int[] iArr11 = iArr10;
            double d5 = d;
            if (i30 != 0) {
                double d6 = i30;
                double d7 = d2 / d6;
                double d8 = d3 / d6;
                double Ads_d9 = d5;
                int i32 = 0;
                int i33 = -1;
                while (i32 < whjgU2) {
                    if (iArr5[i32] == i29) {
                        int i34 = i32 * 2;
                        iArr2 = iArr4;
                        fArr2 = fArr3;
                        double Graphics_d10 = fArr3[i34] - d7;
                        double UI_d11 = fArr2[i34 + 1] - d8;
                        double d12 = (UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10);
                        if (d12 < Ads_d9) {
                            i33 = i32;
                            Ads_d9 = d12;
                        }
                    } else {
                        iArr2 = iArr4;
                        fArr2 = fArr3;
                    }
                    i32++;
                    iArr4 = iArr2;
                    fArr3 = fArr2;
                }
                iArr = iArr4;
                fArr = fArr3;
                dArr[i33] = 0.0d;
                while (true) {
                    double d13 = d5;
                    int i35 = -1;
                    for (int i36 = 0; i36 < whjgU2; i36++) {
                        if (!zArr[i36] && iArr5[i36] == i29) {
                            double d14 = dArr[i36];
                            if (d14 < d13) {
                                i35 = i36;
                                d13 = d14;
                            }
                        }
                    }
                    if (i35 < 0) {
                        break;
                    }
                    zArr[i35] = true;
                    int i37 = iArr8[i35];
                    int i38 = iArr8[i35 + 1];
                    while (i37 < i38) {
                        int i39 = iArr11[i37];
                        int i40 = i39 * 2;
                        double[] dArr2 = dArr;
                        int i41 = whjgU2;
                        int i42 = i35 * 2;
                        double d15 = fArr[i40] - fArr[i42];
                        double d16 = fArr[i40 + 1] - fArr[i42 + 1];
                        double sqrt = Math.sqrt((d16 * d16) + (d15 * d15)) + d13;
                        if (sqrt < dArr2[i39]) {
                            dArr2[i39] = sqrt;
                        }
                        i37++;
                        whjgU2 = i41;
                        dArr = dArr2;
                    }
                }
            } else {
                iArr = iArr4;
                fArr = fArr3;
            }
            i29++;
            iArr10 = iArr11;
            whjgU2 = whjgU2;
            dArr = dArr;
            d = d5;
            iArr4 = iArr;
            fArr3 = fArr;
            i2 = 0;
        }
        double[] dArr3 = dArr;
        int[] iArr12 = iArr4;
        double d17 = d;
        long[] jArr = new long[f6rOkeW2];
        for (int i43 = 0; i43 < f6rOkeW2; i43++) {
            double d18 = 0.0d;
            for (int i44 = 0; i44 < 3; i44++) {
                double d19 = dArr3[iArr12[(i43 * 3) + i44]];
                if (d19 == d17) {
                    d19 = 0.0d;
                }
                d18 += d19;
            }
            long j = (long) ((d18 / 3.0d) * 1024.0d);
            if (j < 0) {
                j = 0;
            }
            if (j > 4398046511104L) {
                j = 4398046511104L;
            }
            jArr[i43] = j;
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0302  */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v75, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r72v0, types: [PoseTrack_A9wpCYS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final Model3D_eCfmV ecfmv, final long j, final long j2, int i, final String str, final dLG4I dlg4i, final String str2, final String str3, final boolean Ads_z, final dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        final int i3;
        String str4;
        String str5;
        clnTCv2M clntcv2m;
        int i4;
        ?? kpJ6UDC;
        String str6;
        boolean z2;
        final long j3;
        boolean z3;
        String str7;
        int hashCode;
        boolean Ads_z4;
        PKZt48 AAWjF6fH2;
        boolean z5;
        boolean ADIKda2;
        Object obj;
        boolean z6;
        clnTCv2M clntcv2m2;
        PoseTrack_A9wpCYS a9wpCYS3;
        PKZt48 pKZt48;
        int i5;
        String str8;
        int i6;
        final List list;
        Model3D_eCfmV ecfmv2;
        final List list2;
        final long j4;
        int i7;
        boolean HFMOOd6dn2;
        Object NypfFTf;
        int Ads_i8;
        PoseTrack_A9wpCYS a9wpCYS4;
        int UI_i9;
        String str9;
        final Model3D_eCfmV ecfmv3;
        String str10;
        boolean z7;
        boolean ADIKda3;
        Object NypfFTf2;
        int hashCode2;
        PKZt48 pKZt482;
        boolean z8;
        boolean ADIKda4;
        Object NypfFTf3;
        int i10;
        boolean z9;
        Object NypfFTf4;
        int i11;
        boolean ADIKda5;
        Object NypfFTf5;
        int i12;
        String str11;
        List list3;
        List list4;
        FrameStepManager.observeFrameStepMode();
        Model3D_eCfmV ecfmv4 = ecfmv;
        PoseTrack_gUo9vfan guo9vfan = ecfmv4.ul9uLJUM;
        a9wpCYS.tGbU5au(-969888454);
        int i13 = i2 | (a9wpCYS.ADIKda(ecfmv4) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16) | (a9wpCYS.UgSSdblux(j2) ? 256 : Token.CATCH) | (a9wpCYS.l844Z(i) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str2) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(str3) ? 8388608 : 4194304) | (a9wpCYS.pCMOplmOO(Ads_z) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i2) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i13 & 1, (i13 & 306783379) != 306783378)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            if (str2 != null && ((list4 = guo9vfan.u7AVZt5) == null || !list4.isEmpty())) {
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) it.next()).f6rOkeW, str2)) {
                        str4 = str2;
                        break;
                    }
                }
            }
            str4 = null;
            if (str3 != null) {
                if (str4 == null && ((list3 = guo9vfan.nccOKIk2y) == null || !list3.isEmpty())) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) it2.next()).f6rOkeW, str3)) {
                            str11 = str3;
                            break;
                        }
                    }
                }
                str11 = null;
                if (str11 != null) {
                    str5 = EffectDef_AzTh91e.K9OlLG(str11);
                    if (str5 == null) {
                        List DVehOvVpO = ecfmv4.DVehOvVpO(str5);
                        clntcv2m = clntcv2m3;
                        kpJ6UDC = new ArrayList(vughN.nRQYckxJL(DVehOvVpO, 10));
                        for (Iterator it3 = DVehOvVpO.iterator(); it3.hasNext(); it3 = it3) {
                            kpJ6UDC.add(Long.valueOf(((AXn6vn2N) it3.next()).AAWjF6fH));
                            i13 = i13;
                        }
                        i4 = i13;
                    } else {
                        clntcv2m = clntcv2m3;
                        i4 = i13;
                        if (str4 != null) {
                            ziZyFV NypfFTf6 = ecfmv4.NypfFTf(str4);
                            if (NypfFTf6 != null) {
                                ArrayList w1oFEcp8 = Model3D_eCfmV.w1oFEcp8(NypfFTf6);
                                ArrayList arrayList = new ArrayList();
                                int size = w1oFEcp8.size();
                                int i14 = 0;
                                while (i14 < size) {
                                    Object obj2 = w1oFEcp8.get(i14);
                                    int i15 = i14 + 1;
                                    ArrayList arrayList2 = w1oFEcp8;
                                    List DVehOvVpO2 = ecfmv4.DVehOvVpO((String) obj2);
                                    int i16 = size;
                                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(DVehOvVpO2, 10));
                                    Iterator it4 = DVehOvVpO2.iterator();
                                    while (it4.hasNext()) {
                                        arrayList3.add(Long.valueOf(((AXn6vn2N) it4.next()).AAWjF6fH));
                                    }
                                    kD6XDyk.rinpGNjq6(arrayList3, arrayList);
                                    i14 = i15;
                                    w1oFEcp8 = arrayList2;
                                    size = i16;
                                }
                                kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)));
                            } else {
                                kpJ6UDC = 0;
                            }
                            if (kpJ6UDC == 0) {
                                kpJ6UDC = iSrlW8ZYG.ADIKda;
                            }
                        } else {
                            ArrayList LjzdkTaiR = ecfmv4.LjzdkTaiR(str);
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = LjzdkTaiR.size();
                            int i17 = 0;
                            while (i17 < size2) {
                                Object obj3 = LjzdkTaiR.get(i17);
                                i17++;
                                List DVehOvVpO3 = ecfmv4.DVehOvVpO((String) obj3);
                                ArrayList arrayList5 = LjzdkTaiR;
                                int i18 = size2;
                                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(DVehOvVpO3, 10));
                                Iterator it5 = DVehOvVpO3.iterator();
                                while (it5.hasNext()) {
                                    arrayList6.add(Long.valueOf(((AXn6vn2N) it5.next()).AAWjF6fH));
                                }
                                kD6XDyk.rinpGNjq6(arrayList6, arrayList4);
                                ecfmv4 = ecfmv;
                                size2 = i18;
                                LjzdkTaiR = arrayList5;
                            }
                            kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)));
                        }
                    }
                    if (str5 == null) {
                        str6 = str5;
                        z2 = ecfmv.DeqBrqJkz(str5);
                    } else if (str4 == null && str == null) {
                        str6 = str5;
                        z2 = false;
                    } else {
                        str6 = str5;
                        z2 = true;
                    }
                    j3 = ecfmv.ezDzCv6;
                    double d = 1000.0d / (i >= 1 ? 1 : i);
                    long j5 = j2 - j;
                    long j6 = j5 >= 1 ? 1L : j5;
                    if (!kpJ6UDC.isEmpty()) {
                        Iterator it6 = kpJ6UDC.iterator();
                        while (it6.hasNext()) {
                            if (((Number) it6.next()).longValue() == j3) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = false;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    str7 = str6;
                    xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.94f), EffectDef_vg0.l844Z)), 6.0f, 2.0f);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
                    hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    if (dlg4i2 != null) {
                        a9wpCYS.rinpGNjq6(-903480098);
                        Ads_z4 = false;
                    } else {
                        Ads_z4 = false;
                        a9wpCYS.rinpGNjq6(-903480097);
                        HFMOOd6dn(Ads_z, dlg4i2, a9wpCYS, (i4 >> 24) & 14);
                    }
                    a9wpCYS.VqSO4Lt(Ads_z4);
                    AAWjF6fH2 = EffectDef_bapWYK.AAWjF6fH();
                    String nt2EN36 = clntcv2m.nt2EN36();
                    if (!kpJ6UDC.isEmpty()) {
                        Iterator it7 = kpJ6UDC.iterator();
                        while (it7.hasNext()) {
                            if (((Number) it7.next()).longValue() < j3) {
                                z5 = true;
                                break;
                            }
                        }
                    }
                    z5 = false;
                    int i19 = i4 & 458752;
                    ADIKda2 = (i19 != 131072) | a9wpCYS.ADIKda(ecfmv) | a9wpCYS.ADIKda(kpJ6UDC) | a9wpCYS.UgSSdblux(j3);
                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (!ADIKda2 || NypfFTf7 == ss1Var) {
                        final int i20 = 0;
                        clnTCv2M clntcv2m4 = clntcv2m;
                        z6 = z5;
                        clntcv2m2 = clntcv2m4;
                        a9wpCYS3 = a9wpCYS;
                        pKZt48 = AAWjF6fH2;
                        i5 = i4;
                        str8 = str7;
                        i6 = 131072;
                        list = kpJ6UDC;
                        obj = new OeH2scV0n() { // from class: eUrZMM2Gt
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int DataModel_i21 = i20;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                long j7 = j3;
                                List<Number> list5 = list;
                                Model3D_eCfmV ecfmv5 = ecfmv;
                                dLG4I dlg4i4 = dlg4i;
                                switch (DataModel_i21) {
                                    case 0:
                                        ListIterator listIterator = list5.listIterator(list5.size());
                                        while (listIterator.hasPrevious()) {
                                            Number number = (Number) listIterator.previous();
                                            if (number.longValue() < j7) {
                                                dlg4i4.invoke(ecfmv5.Jtx7w0m(number.longValue()));
                                                break;
                                            }
                                        }
                                        MLInfer_w0AmcI.rGxYDgGQl("List contains Ads_no element matching the predicate.");
                                        break;
                                    default:
                                        for (Number number2 : list5) {
                                            if (number2.longValue() > j7) {
                                                dlg4i4.invoke(ecfmv5.Jtx7w0m(number2.longValue()));
                                                break;
                                            }
                                        }
                                        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                                        break;
                                }
                                return null;
                            }
                        };
                        ecfmv2 = ecfmv;
                        a9wpCYS3.IlzY9q(obj);
                    } else {
                        clnTCv2M clntcv2m5 = clntcv2m;
                        z6 = z5;
                        clntcv2m2 = clntcv2m5;
                        a9wpCYS3 = a9wpCYS;
                        obj = NypfFTf7;
                        pKZt48 = AAWjF6fH2;
                        i5 = i4;
                        str8 = str7;
                        i6 = 131072;
                        list = kpJ6UDC;
                        ecfmv2 = ecfmv;
                    }
                    PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS3;
                    list2 = list;
                    UgSSdblux(0, a9wpCYS5, (OeH2scV0n) obj, pKZt48, nt2EN36, z6);
                    xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx1, 36.0f);
                    j4 = j3;
                    i7 = i5 & 57344;
                    HFMOOd6dn2 = a9wpCYS5.HFMOOd6dn(str8) | (i19 != i6) | a9wpCYS5.ADIKda(ecfmv2) | a9wpCYS5.HFMOOd6dn(str4) | a9wpCYS5.pCMOplmOO(z3) | a9wpCYS5.UgSSdblux(j4) | (i7 != 16384);
                    NypfFTf = a9wpCYS5.NypfFTf();
                    if (!HFMOOd6dn2 || NypfFTf == ss1Var) {
                        Ads_i8 = i7;
                        final Model3D_eCfmV ecfmv5 = ecfmv2;
                        final String str12 = str8;
                        final boolean z10 = z3;
                        final String str13 = str4;
                        a9wpCYS4 = a9wpCYS;
                        UI_i9 = i6;
                        OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: Ee8UZBm
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                String str14 = str12;
                                dLG4I dlg4i4 = dlg4i;
                                Model3D_eCfmV ecfmv6 = ecfmv5;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                if (str14 != null) {
                                    dlg4i4.invoke(ecfmv6.NrZbcH(str14));
                                    return rHta768t;
                                }
                                String str15 = str13;
                                boolean z11 = z10;
                                long j7 = j4;
                                if (str15 == null) {
                                    String str16 = str;
                                    if (str16 == null) {
                                        return rHta768t;
                                    }
                                    dlg4i4.invoke(z11 ? ecfmv6.WfEYtijf(j7, str16) : ecfmv6.f6rOkeW(str16));
                                    return rHta768t;
                                }
                                Object obj4 = null;
                                if (z11) {
                                    Iterator it8 = ecfmv6.ul9uLJUM.u7AVZt5.iterator();
                                    while (true) {
                                        if (!it8.hasNext()) {
                                            break;
                                        }
                                        Object next = it8.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) next).f6rOkeW, str15)) {
                                            obj4 = next;
                                            break;
                                        }
                                    }
                                    ziZyFV zizyfv = (ziZyFV) obj4;
                                    if (zizyfv != null) {
                                        H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                                        ArrayList HFMOOd6dn3 = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
                                        int size3 = HFMOOd6dn3.size();
                                        int DataModel_i21 = 0;
                                        while (DataModel_i21 < size3) {
                                            Object obj5 = HFMOOd6dn3.get(DataModel_i21);
                                            DataModel_i21++;
                                            String whjgU2 = QZ1oqTZB.whjgU(str15, (String) obj5);
                                            List DVehOvVpO4 = ecfmv6.DVehOvVpO(whjgU2);
                                            if (!DVehOvVpO4.isEmpty()) {
                                                Iterator it9 = DVehOvVpO4.iterator();
                                                while (true) {
                                                    if (!it9.hasNext()) {
                                                        break;
                                                    }
                                                    if (((AXn6vn2N) it9.next()).AAWjF6fH == j7) {
                                                        ecfmv6 = ecfmv6.OR3ZV9Ue(j7, whjgU2);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ecfmv6 = ecfmv6.Kw4VCW3(str15, null);
                                }
                                dlg4i4.invoke(ecfmv6);
                                return rHta768t;
                            }
                        };
                        str9 = str12;
                        ecfmv3 = ecfmv5;
                        str10 = str13;
                        z7 = z10;
                        j4 = j4;
                        a9wpCYS4.IlzY9q(oeH2scV0n);
                        NypfFTf = oeH2scV0n;
                    } else {
                        String str14 = str4;
                        UI_i9 = i6;
                        str10 = str14;
                        Ads_i8 = i7;
                        ecfmv3 = ecfmv2;
                        str9 = str8;
                        z7 = z3;
                        a9wpCYS4 = a9wpCYS5;
                    }
                    xxxBs8 attachSimpleClickModifier = FrameStepManager.attachSimpleClickModifier(wZgCypW3, z2, null, null, (OeH2scV0n) NypfFTf, 14);
                    ADIKda3 = a9wpCYS4.ADIKda(clntcv2m2);
                    NypfFTf2 = a9wpCYS4.NypfFTf();
                    if (!ADIKda3 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new ROs9uS2J(7, clntcv2m2);
                        a9wpCYS4.IlzY9q(NypfFTf2);
                    }
                    xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(attachSimpleClickModifier, false, (dLG4I) NypfFTf2);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    String str15 = str10;
                    hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, f6rOkeW3);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS4.WfEYtijf();
                    if (a9wpCYS4.w1oFEcp8) {
                        a9wpCYS4.tbvUv();
                    } else {
                        a9wpCYS4.ETXmI(kJ6awnFR52);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.ul9uLJUM, hnbcH2);
                    Timeline_an1.QVd7WzeM(14.0f, z7, 0L, !z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), a9wpCYS4, 196614, 20);
                    a9wpCYS4.VqSO4Lt(true);
                    pKZt482 = PoseTrack_fr1.ezDzCv6;
                    if (pKZt482 == null) {
                        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int DataModel_i21 = eYdkT.f6rOkeW;
                        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                        oL8HshFc ol8hshfc = new oL8HshFc();
                        ol8hshfc.AAWjF6fH(6.0f, 18.0f);
                        ol8hshfc.ADIKda(8.5f, -6.0f);
                        v9PYFr2V.v1apS(ol8hshfc, 6.0f, 6.0f, 12.0f);
                        ol8hshfc.AAWjF6fH(16.0f, 6.0f);
                        ol8hshfc.LyrUgTu(12.0f);
                        ol8hshfc.HFMOOd6dn(2.0f);
                        ol8hshfc.yzolvGg(6.0f);
                        ol8hshfc.HFMOOd6dn(-2.0f);
                        ol8hshfc.ezDzCv6();
                        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                        pKZt482 = d5fsfvv1s.whjgU();
                        PoseTrack_fr1.ezDzCv6 = pKZt482;
                    }
                    PKZt48 pKZt483 = pKZt482;
                    String sZDAp0p = clntcv2m2.sZDAp0p();
                    if (!list2.isEmpty()) {
                        Iterator it8 = list2.iterator();
                        while (it8.hasNext()) {
                            if (((Number) it8.next()).longValue() > j4) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    ADIKda4 = (i19 != UI_i9) | a9wpCYS4.ADIKda(ecfmv3) | a9wpCYS4.ADIKda(list2) | a9wpCYS4.UgSSdblux(j4);
                    NypfFTf3 = a9wpCYS4.NypfFTf();
                    if (!ADIKda4 || NypfFTf3 == ss1Var) {
                        final int i22 = 1;
                        OeH2scV0n oeH2scV0n2 = new OeH2scV0n() { // from class: eUrZMM2Gt
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i212 = i22;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                long j7 = j4;
                                List<Number> list5 = list2;
                                Model3D_eCfmV ecfmv52 = ecfmv3;
                                dLG4I dlg4i4 = dlg4i;
                                switch (i212) {
                                    case 0:
                                        ListIterator listIterator = list5.listIterator(list5.size());
                                        while (listIterator.hasPrevious()) {
                                            Number number = (Number) listIterator.previous();
                                            if (number.longValue() < j7) {
                                                dlg4i4.invoke(ecfmv52.Jtx7w0m(number.longValue()));
                                                break;
                                            }
                                        }
                                        MLInfer_w0AmcI.rGxYDgGQl("List contains Ads_no element matching the predicate.");
                                        break;
                                    default:
                                        for (Number number2 : list5) {
                                            if (number2.longValue() > j7) {
                                                dlg4i4.invoke(ecfmv52.Jtx7w0m(number2.longValue()));
                                                break;
                                            }
                                        }
                                        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                                        break;
                                }
                                return null;
                            }
                        };
                        a9wpCYS4.IlzY9q(oeH2scV0n2);
                        NypfFTf3 = oeH2scV0n2;
                    }
                    OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf3;
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS4;
                    long j7 = j4;
                    UgSSdblux(0, a9wpCYS6, oeH2scV0n3, pKZt483, sZDAp0p, z8);
                    boolean ezDzCv62 = ((i5 & Token.DOT) != 32) | a9wpCYS6.ezDzCv6(d);
                    i10 = i5;
                    z9 = ezDzCv62 | ((i10 & 896) != 256);
                    NypfFTf4 = a9wpCYS6.NypfFTf();
                    if (!z9 || NypfFTf4 == ss1Var) {
                        i11 = i10;
                        QABrk qABrk = new QABrk(j, d, j2, 0);
                        a9wpCYS6.IlzY9q(qABrk);
                        NypfFTf4 = qABrk;
                    } else {
                        i11 = i10;
                    }
                    pCMOplmOO(ecfmv, list2, j, j6, str, str15, (dLG4I) ((igZqu) NypfFTf4), dlg4i, new LayoutWeightElement(1.0f, true), str9 != null ? str3 : null, a9wpCYS6, (i11 & 14) | ((i11 << 3) & 896) | Ads_i8 | (29360128 & (i11 << 6)), 0);
                    i3 = i;
                    ecfmv4 = ecfmv;
                    dlg4i3 = dlg4i;
                    PoseTrack_SOH0xex.whjgU(TimelineKeyframeEngine.rDKpR1(i3, j7).toString(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, 6.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
                    a9wpCYS2 = a9wpCYS;
                    boolean z11 = ecfmv4.LyrUgTu;
                    ADIKda5 = (i19 != 131072) | a9wpCYS2.ADIKda(ecfmv4);
                    NypfFTf5 = a9wpCYS2.NypfFTf();
                    if (!ADIKda5 || NypfFTf5 == ss1Var) {
                        i12 = 0;
                        NypfFTf5 = new BcSwqHyw(dlg4i3, ecfmv4, i12);
                        a9wpCYS2.IlzY9q(NypfFTf5);
                    } else {
                        i12 = 0;
                    }
                    ModelVideoImportPipeline.wZgCypW(z11, (dLG4I) NypfFTf5, a9wpCYS2, i12);
                    a9wpCYS2.VqSO4Lt(true);
                }
            }
            str5 = null;
            if (str5 == null) {
            }
            if (str5 == null) {
            }
            j3 = ecfmv.ezDzCv6;
            double d2 = 1000.0d / (i >= 1 ? 1 : i);
            long j52 = j2 - j;
            if (j52 >= 1) {
            }
            if (!kpJ6UDC.isEmpty()) {
            }
            z3 = false;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            str7 = str6;
            xxxBs8 wZgCypW22 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.94f), EffectDef_vg0.l844Z)), 6.0f, 2.0f);
            wf0ukyY f6rOkeW22 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg22 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW22);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg22);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH3);
            if (dlg4i2 != null) {
            }
            a9wpCYS.VqSO4Lt(Ads_z4);
            AAWjF6fH2 = EffectDef_bapWYK.AAWjF6fH();
            String nt2EN362 = clntcv2m.nt2EN36();
            if (!kpJ6UDC.isEmpty()) {
            }
            z5 = false;
            int i192 = i4 & 458752;
            ADIKda2 = (i192 != 131072) | a9wpCYS.ADIKda(ecfmv) | a9wpCYS.ADIKda(kpJ6UDC) | a9wpCYS.UgSSdblux(j3);
            Object NypfFTf72 = a9wpCYS.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (ADIKda2) {
            }
            final int i202 = 0;
            clnTCv2M clntcv2m42 = clntcv2m;
            z6 = z5;
            clntcv2m2 = clntcv2m42;
            a9wpCYS3 = a9wpCYS;
            pKZt48 = AAWjF6fH2;
            i5 = i4;
            str8 = str7;
            i6 = 131072;
            list = kpJ6UDC;
            obj = new OeH2scV0n() { // from class: eUrZMM2Gt
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    int i212 = i202;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    long j72 = j3;
                    List<Number> list5 = list;
                    Model3D_eCfmV ecfmv52 = ecfmv;
                    dLG4I dlg4i4 = dlg4i;
                    switch (i212) {
                        case 0:
                            ListIterator listIterator = list5.listIterator(list5.size());
                            while (listIterator.hasPrevious()) {
                                Number number = (Number) listIterator.previous();
                                if (number.longValue() < j72) {
                                    dlg4i4.invoke(ecfmv52.Jtx7w0m(number.longValue()));
                                    break;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("List contains Ads_no element matching the predicate.");
                            break;
                        default:
                            for (Number number2 : list5) {
                                if (number2.longValue() > j72) {
                                    dlg4i4.invoke(ecfmv52.Jtx7w0m(number2.longValue()));
                                    break;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                            break;
                    }
                    return null;
                }
            };
            ecfmv2 = ecfmv;
            a9wpCYS3.IlzY9q(obj);
            PoseTrack_A9wpCYS a9wpCYS52 = a9wpCYS3;
            list2 = list;
            UgSSdblux(0, a9wpCYS52, (OeH2scV0n) obj, pKZt48, nt2EN362, z6);
            xxxBs8 wZgCypW32 = K1RHrz.wZgCypW(ag92vGOx12, 36.0f);
            j4 = j3;
            i7 = i5 & 57344;
            HFMOOd6dn2 = a9wpCYS52.HFMOOd6dn(str8) | (i192 != i6) | a9wpCYS52.ADIKda(ecfmv2) | a9wpCYS52.HFMOOd6dn(str4) | a9wpCYS52.pCMOplmOO(z3) | a9wpCYS52.UgSSdblux(j4) | (i7 != 16384);
            NypfFTf = a9wpCYS52.NypfFTf();
            if (HFMOOd6dn2) {
            }
            Ads_i8 = i7;
            final Model3D_eCfmV ecfmv52 = ecfmv2;
            final String str122 = str8;
            final boolean z102 = z3;
            final String str132 = str4;
            a9wpCYS4 = a9wpCYS;
            UI_i9 = i6;
            OeH2scV0n oeH2scV0n4 = new OeH2scV0n() { // from class: Ee8UZBm
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    String str142 = str122;
                    dLG4I dlg4i4 = dlg4i;
                    Model3D_eCfmV ecfmv6 = ecfmv52;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (str142 != null) {
                        dlg4i4.invoke(ecfmv6.NrZbcH(str142));
                        return rHta768t;
                    }
                    String str152 = str132;
                    boolean z112 = z102;
                    long j72 = j4;
                    if (str152 == null) {
                        String str16 = str;
                        if (str16 == null) {
                            return rHta768t;
                        }
                        dlg4i4.invoke(z112 ? ecfmv6.WfEYtijf(j72, str16) : ecfmv6.f6rOkeW(str16));
                        return rHta768t;
                    }
                    Object obj4 = null;
                    if (z112) {
                        Iterator it82 = ecfmv6.ul9uLJUM.u7AVZt5.iterator();
                        while (true) {
                            if (!it82.hasNext()) {
                                break;
                            }
                            Object next = it82.next();
                            if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) next).f6rOkeW, str152)) {
                                obj4 = next;
                                break;
                            }
                        }
                        ziZyFV zizyfv = (ziZyFV) obj4;
                        if (zizyfv != null) {
                            H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                            ArrayList HFMOOd6dn3 = QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6);
                            int size3 = HFMOOd6dn3.size();
                            int i212 = 0;
                            while (i212 < size3) {
                                Object obj5 = HFMOOd6dn3.get(i212);
                                i212++;
                                String whjgU2 = QZ1oqTZB.whjgU(str152, (String) obj5);
                                List DVehOvVpO4 = ecfmv6.DVehOvVpO(whjgU2);
                                if (!DVehOvVpO4.isEmpty()) {
                                    Iterator it9 = DVehOvVpO4.iterator();
                                    while (true) {
                                        if (!it9.hasNext()) {
                                            break;
                                        }
                                        if (((AXn6vn2N) it9.next()).AAWjF6fH == j72) {
                                            ecfmv6 = ecfmv6.OR3ZV9Ue(j72, whjgU2);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ecfmv6 = ecfmv6.Kw4VCW3(str152, null);
                    }
                    dlg4i4.invoke(ecfmv6);
                    return rHta768t;
                }
            };
            str9 = str122;
            ecfmv3 = ecfmv52;
            str10 = str132;
            z7 = z102;
            j4 = j4;
            a9wpCYS4.IlzY9q(oeH2scV0n4);
            NypfFTf = oeH2scV0n4;
            xxxBs8 attachSimpleClickModifier2 = FrameStepManager.attachSimpleClickModifier(wZgCypW32, z2, null, null, (OeH2scV0n) NypfFTf, 14);
            ADIKda3 = a9wpCYS4.ADIKda(clntcv2m2);
            NypfFTf2 = a9wpCYS4.NypfFTf();
            if (!ADIKda3) {
            }
            NypfFTf2 = new ROs9uS2J(7, clntcv2m2);
            a9wpCYS4.IlzY9q(NypfFTf2);
            xxxBs8 f6rOkeW32 = PoseTrack_JJERC.f6rOkeW(attachSimpleClickModifier2, false, (dLG4I) NypfFTf2);
            BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            String str152 = str10;
            hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg32 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, f6rOkeW32);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR522 = aeKBw8qF.whjgU;
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, ul9uLJUM22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg32);
            PoseTrack_B4nhmkOZi b4nhmkOZi22 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS4.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.ul9uLJUM, hnbcH22);
            Timeline_an1.QVd7WzeM(14.0f, z7, 0L, !z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx12, 20.0f), a9wpCYS4, 196614, 20);
            a9wpCYS4.VqSO4Lt(true);
            pKZt482 = PoseTrack_fr1.ezDzCv6;
            if (pKZt482 == null) {
            }
            PKZt48 pKZt4832 = pKZt482;
            String sZDAp0p2 = clntcv2m2.sZDAp0p();
            if (!list2.isEmpty()) {
            }
            z8 = false;
            ADIKda4 = (i192 != UI_i9) | a9wpCYS4.ADIKda(ecfmv3) | a9wpCYS4.ADIKda(list2) | a9wpCYS4.UgSSdblux(j4);
            NypfFTf3 = a9wpCYS4.NypfFTf();
            if (!ADIKda4) {
            }
            final int i222 = 1;
            OeH2scV0n oeH2scV0n22 = new OeH2scV0n() { // from class: eUrZMM2Gt
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    int i212 = i222;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    long j72 = j4;
                    List<Number> list5 = list2;
                    Model3D_eCfmV ecfmv522 = ecfmv3;
                    dLG4I dlg4i4 = dlg4i;
                    switch (i212) {
                        case 0:
                            ListIterator listIterator = list5.listIterator(list5.size());
                            while (listIterator.hasPrevious()) {
                                Number number = (Number) listIterator.previous();
                                if (number.longValue() < j72) {
                                    dlg4i4.invoke(ecfmv522.Jtx7w0m(number.longValue()));
                                    break;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("List contains Ads_no element matching the predicate.");
                            break;
                        default:
                            for (Number number2 : list5) {
                                if (number2.longValue() > j72) {
                                    dlg4i4.invoke(ecfmv522.Jtx7w0m(number2.longValue()));
                                    break;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                            break;
                    }
                    return null;
                }
            };
            a9wpCYS4.IlzY9q(oeH2scV0n22);
            NypfFTf3 = oeH2scV0n22;
            OeH2scV0n oeH2scV0n32 = (OeH2scV0n) NypfFTf3;
            PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS4;
            long j72 = j4;
            UgSSdblux(0, a9wpCYS62, oeH2scV0n32, pKZt4832, sZDAp0p2, z8);
            boolean ezDzCv622 = ((i5 & Token.DOT) != 32) | a9wpCYS62.ezDzCv6(d2);
            i10 = i5;
            z9 = ezDzCv622 | ((i10 & 896) != 256);
            NypfFTf4 = a9wpCYS62.NypfFTf();
            if (z9) {
            }
            i11 = i10;
            QABrk qABrk2 = new QABrk(j, d2, j2, 0);
            a9wpCYS62.IlzY9q(qABrk2);
            NypfFTf4 = qABrk2;
            pCMOplmOO(ecfmv, list2, j, j6, str, str152, (dLG4I) ((igZqu) NypfFTf4), dlg4i, new LayoutWeightElement(1.0f, true), str9 != null ? str3 : null, a9wpCYS62, (i11 & 14) | ((i11 << 3) & 896) | Ads_i8 | (29360128 & (i11 << 6)), 0);
            i3 = i;
            ecfmv4 = ecfmv;
            dlg4i3 = dlg4i;
            PoseTrack_SOH0xex.whjgU(TimelineKeyframeEngine.rDKpR1(i3, j72).toString(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx12, 6.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            boolean z112 = ecfmv4.LyrUgTu;
            ADIKda5 = (i192 != 131072) | a9wpCYS2.ADIKda(ecfmv4);
            NypfFTf5 = a9wpCYS2.NypfFTf();
            if (ADIKda5) {
            }
            i12 = 0;
            NypfFTf5 = new BcSwqHyw(dlg4i3, ecfmv4, i12);
            a9wpCYS2.IlzY9q(NypfFTf5);
            ModelVideoImportPipeline.wZgCypW(z112, (dLG4I) NypfFTf5, a9wpCYS2, i12);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            dlg4i3 = dlg4i;
            a9wpCYS2 = a9wpCYS;
            i3 = i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final dLG4I dlg4i4 = dlg4i3;
            final Model3D_eCfmV ecfmv6 = ecfmv4;
            v1apS.ul9uLJUM = new HZG6iE9(j, j2, i3, str, dlg4i4, str2, str3, Ads_z, dlg4i2, i2) { // from class: fAUZ2b
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ String K9OlLG;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ boolean VqSO4Lt;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ String wZgCypW;
                public final /* synthetic */ String yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_r20.whjgU(Model3D_eCfmV.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, (PoseTrack_A9wpCYS) obj4, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final long yzolvGg(dLG4I dlg4i, long j, long j2, float f, float f2) {
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        return ((Number) dlg4i.invoke(Long.valueOf(j + ((long) ((f / f2) * j2))))).longValue();
    }
}
