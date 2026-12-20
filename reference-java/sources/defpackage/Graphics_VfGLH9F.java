package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.security.GeneralSecurityException;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Graphics_VfGLH9F implements aeJj2uU, kSKZv7, xN5HsWy5r, W2tgegDL, dQNTq86T, UI_jt0, y71, Xaz5EbFQ, ZqhwpIqb {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object ETXmI;
    public Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object yzolvGg;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.List] */
    public Graphics_VfGLH9F(Zmx3Uz2p zmx3Uz2p, k9aSAXlAz k9asaxlaz, List list, RIs4oPKOG rIs4oPKOG, Cx6aSDZpW cx6aSDZpW) {
        int i;
        String str;
        int i2;
        List list2;
        Zmx3Uz2p zmx3Uz2p2 = zmx3Uz2p;
        k9aSAXlAz k9asaxlaz2 = k9asaxlaz;
        this.ADIKda = 3;
        this.AAWjF6fH = zmx3Uz2p2;
        this.QVd7WzeM = list;
        final int i3 = 0;
        OeH2scV0n oeH2scV0n = new OeH2scV0n(this) { // from class: NLKc2G
            public final /* synthetic */ Graphics_VfGLH9F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i4 = i3;
                float f = TimelineKeyframeEngine.ezDzCv6;
                ycwTdogg ycwtdogg = null;
                int i5 = 1;
                Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        ArrayList arrayList = (ArrayList) vfGLH9F.LyrUgTu;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float l844Z = ((ycwTdogg) r0).f6rOkeW.l844Z();
                            int size = arrayList.size() - 1;
                            boolean Ads_z = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i5);
                                    float l844Z2 = ((ycwTdogg) obj).f6rOkeW.l844Z();
                                    r0 = Ads_z;
                                    if (Float.compare(l844Z, l844Z2) < 0) {
                                        r0 = obj;
                                        l844Z = l844Z2;
                                    }
                                    if (i5 != size) {
                                        i5++;
                                        Ads_z = r0;
                                    }
                                }
                            }
                            ycwtdogg = r0;
                        }
                        ycwTdogg ycwtdogg2 = ycwtdogg;
                        if (ycwtdogg2 != null) {
                            f = ycwtdogg2.f6rOkeW.l844Z();
                        }
                        return Float.valueOf(f);
                    default:
                        ArrayList arrayList2 = (ArrayList) vfGLH9F.LyrUgTu;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float ezDzCv6 = ((ycwTdogg) r02).f6rOkeW.VqSO4Lt.ezDzCv6();
                            int size2 = arrayList2.size() - 1;
                            boolean z2 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i5);
                                    float ezDzCv62 = ((ycwTdogg) obj2).f6rOkeW.VqSO4Lt.ezDzCv6();
                                    r02 = z2;
                                    if (Float.compare(ezDzCv6, ezDzCv62) < 0) {
                                        r02 = obj2;
                                        ezDzCv6 = ezDzCv62;
                                    }
                                    if (i5 != size2) {
                                        i5++;
                                        z2 = r02;
                                    }
                                }
                            }
                            ycwtdogg = r02;
                        }
                        ycwTdogg ycwtdogg3 = ycwtdogg;
                        if (ycwtdogg3 != null) {
                            f = ycwtdogg3.f6rOkeW.VqSO4Lt.ezDzCv6();
                        }
                        return Float.valueOf(f);
                }
            }
        };
        JLpte67F jLpte67F = JLpte67F.QVd7WzeM;
        this.ETXmI = EffectDef_t4.qLct9R1Ik(jLpte67F, oeH2scV0n);
        final int i4 = 1;
        this.yzolvGg = EffectDef_t4.qLct9R1Ik(jLpte67F, new OeH2scV0n(this) { // from class: NLKc2G
            public final /* synthetic */ Graphics_VfGLH9F AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v18 */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i42 = i4;
                float f = TimelineKeyframeEngine.ezDzCv6;
                ycwTdogg ycwtdogg = null;
                int i5 = 1;
                Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
                switch (i42) {
                    case 0:
                        ArrayList arrayList = (ArrayList) vfGLH9F.LyrUgTu;
                        if (!arrayList.isEmpty()) {
                            ?? r0 = arrayList.get(0);
                            float l844Z = ((ycwTdogg) r0).f6rOkeW.l844Z();
                            int size = arrayList.size() - 1;
                            boolean Ads_z = r0;
                            if (1 <= size) {
                                while (true) {
                                    Object obj = arrayList.get(i5);
                                    float l844Z2 = ((ycwTdogg) obj).f6rOkeW.l844Z();
                                    r0 = Ads_z;
                                    if (Float.compare(l844Z, l844Z2) < 0) {
                                        r0 = obj;
                                        l844Z = l844Z2;
                                    }
                                    if (i5 != size) {
                                        i5++;
                                        Ads_z = r0;
                                    }
                                }
                            }
                            ycwtdogg = r0;
                        }
                        ycwTdogg ycwtdogg2 = ycwtdogg;
                        if (ycwtdogg2 != null) {
                            f = ycwtdogg2.f6rOkeW.l844Z();
                        }
                        return Float.valueOf(f);
                    default:
                        ArrayList arrayList2 = (ArrayList) vfGLH9F.LyrUgTu;
                        if (!arrayList2.isEmpty()) {
                            ?? r02 = arrayList2.get(0);
                            float ezDzCv6 = ((ycwTdogg) r02).f6rOkeW.VqSO4Lt.ezDzCv6();
                            int size2 = arrayList2.size() - 1;
                            boolean z2 = r02;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj2 = arrayList2.get(i5);
                                    float ezDzCv62 = ((ycwTdogg) obj2).f6rOkeW.VqSO4Lt.ezDzCv6();
                                    r02 = z2;
                                    if (Float.compare(ezDzCv6, ezDzCv62) < 0) {
                                        r02 = obj2;
                                        ezDzCv6 = ezDzCv62;
                                    }
                                    if (i5 != size2) {
                                        i5++;
                                        z2 = r02;
                                    }
                                }
                            }
                            ycwtdogg = r02;
                        }
                        ycwTdogg ycwtdogg3 = ycwtdogg;
                        if (ycwtdogg3 != null) {
                            f = ycwtdogg3.f6rOkeW.VqSO4Lt.ezDzCv6();
                        }
                        return Float.valueOf(f);
                }
            }
        });
        DkCIqBJM dkCIqBJM = k9asaxlaz2.whjgU;
        Zmx3Uz2p zmx3Uz2p3 = xzP9E.f6rOkeW;
        ArrayList arrayList = zmx3Uz2p2.ETXmI;
        String str2 = zmx3Uz2p2.AAWjF6fH;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        List pKfbhz1 = arrayList != null ? BVWVeKmIb.pKfbhz1(arrayList, new Z7Ehm3(7)) : isrlw8zyg;
        ArrayList arrayList2 = new ArrayList();
        JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7();
        int size = pKfbhz1.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            EMVySC3 eMVySC3 = (EMVySC3) pKfbhz1.get(i5);
            EMVySC3 f6rOkeW = EMVySC3.f6rOkeW(eMVySC3, dkCIqBJM.f6rOkeW((DkCIqBJM) eMVySC3.f6rOkeW), i3, 14);
            Object obj = f6rOkeW.f6rOkeW;
            int i7 = f6rOkeW.ezDzCv6;
            int Ads_i8 = f6rOkeW.whjgU;
            while (i6 < Ads_i8 && !jAvXTOIr7.isEmpty()) {
                EMVySC3 eMVySC32 = (EMVySC3) jAvXTOIr7.last();
                List list3 = pKfbhz1;
                int UI_i9 = eMVySC32.ezDzCv6;
                iSrlW8ZYG isrlw8zyg2 = isrlw8zyg;
                Object obj2 = eMVySC32.f6rOkeW;
                if (Ads_i8 < UI_i9) {
                    arrayList2.add(new EMVySC3(obj2, i6, Ads_i8));
                    i6 = Ads_i8;
                    pKfbhz1 = list3;
                    isrlw8zyg = isrlw8zyg2;
                } else {
                    int i10 = size;
                    arrayList2.add(new EMVySC3(obj2, i6, UI_i9));
                    i6 = eMVySC32.ezDzCv6;
                    while (!jAvXTOIr7.isEmpty() && i6 == ((EMVySC3) jAvXTOIr7.last()).ezDzCv6) {
                        jAvXTOIr7.removeLast();
                    }
                    pKfbhz1 = list3;
                    isrlw8zyg = isrlw8zyg2;
                    size = i10;
                }
            }
            List list4 = pKfbhz1;
            iSrlW8ZYG isrlw8zyg3 = isrlw8zyg;
            int i11 = size;
            if (i6 < Ads_i8) {
                arrayList2.add(new EMVySC3(dkCIqBJM, i6, Ads_i8));
                i6 = Ads_i8;
            }
            EMVySC3 eMVySC33 = (EMVySC3) jAvXTOIr7.LyrUgTu();
            if (eMVySC33 != null) {
                int i12 = eMVySC33.ezDzCv6;
                Object obj3 = eMVySC33.f6rOkeW;
                int i13 = eMVySC33.whjgU;
                if (i13 == Ads_i8 && i12 == i7) {
                    jAvXTOIr7.removeLast();
                    jAvXTOIr7.addLast(new EMVySC3(((DkCIqBJM) obj3).f6rOkeW((DkCIqBJM) obj), Ads_i8, i7));
                } else if (i13 == i12) {
                    arrayList2.add(new EMVySC3(obj3, i13, i12));
                    jAvXTOIr7.removeLast();
                    jAvXTOIr7.addLast(new EMVySC3(obj, Ads_i8, i7));
                } else {
                    if (i12 < i7) {
                        Analytics_hLre3N.whjgU();
                        throw null;
                    }
                    jAvXTOIr7.addLast(new EMVySC3(((DkCIqBJM) obj3).f6rOkeW((DkCIqBJM) obj), Ads_i8, i7));
                }
            } else {
                jAvXTOIr7.addLast(new EMVySC3(obj, Ads_i8, i7));
            }
            i5++;
            pKfbhz1 = list4;
            isrlw8zyg = isrlw8zyg3;
            size = i11;
            i3 = 0;
        }
        iSrlW8ZYG isrlw8zyg4 = isrlw8zyg;
        while (i6 <= str2.length() && !jAvXTOIr7.isEmpty()) {
            EMVySC3 eMVySC34 = (EMVySC3) jAvXTOIr7.last();
            Object obj4 = eMVySC34.f6rOkeW;
            int i14 = eMVySC34.ezDzCv6;
            arrayList2.add(new EMVySC3(obj4, i6, i14));
            while (!jAvXTOIr7.isEmpty() && i14 == ((EMVySC3) jAvXTOIr7.last()).ezDzCv6) {
                jAvXTOIr7.removeLast();
            }
            i6 = i14;
        }
        if (i6 < str2.length()) {
            arrayList2.add(new EMVySC3(dkCIqBJM, i6, str2.length()));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new EMVySC3(dkCIqBJM, 0, 0));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i15 = i;
        while (i15 < size2) {
            EMVySC3 eMVySC35 = (EMVySC3) arrayList2.get(i15);
            int i16 = eMVySC35.whjgU;
            int i17 = eMVySC35.ezDzCv6;
            String substring = i16 != i17 ? str2.substring(i16, i17) : "";
            List f6rOkeW2 = xzP9E.f6rOkeW(zmx3Uz2p2, i16, i17, new aCfaIW(23));
            Zmx3Uz2p zmx3Uz2p4 = new Zmx3Uz2p(substring, f6rOkeW2 == null ? isrlw8zyg4 : f6rOkeW2);
            DkCIqBJM dkCIqBJM2 = (DkCIqBJM) eMVySC35.f6rOkeW;
            if (dkCIqBJM2.whjgU == Integer.MIN_VALUE) {
                str = str2;
                i2 = size2;
                dkCIqBJM2 = new DkCIqBJM(dkCIqBJM2.f6rOkeW, dkCIqBJM.whjgU, dkCIqBJM2.ezDzCv6, dkCIqBJM2.ul9uLJUM, dkCIqBJM2.l844Z, dkCIqBJM2.UgSSdblux, dkCIqBJM2.HFMOOd6dn, dkCIqBJM2.pCMOplmOO, dkCIqBJM2.ADIKda);
            } else {
                str = str2;
                i2 = size2;
            }
            k9aSAXlAz k9asaxlaz3 = new k9aSAXlAz(k9asaxlaz2.f6rOkeW, dkCIqBJM.f6rOkeW(dkCIqBJM2));
            ?? r5 = zmx3Uz2p4.ADIKda;
            iSrlW8ZYG isrlw8zyg5 = r5 == 0 ? isrlw8zyg4 : r5;
            List list5 = (List) this.QVd7WzeM;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i18 = 0;
            while (i18 < size3) {
                EMVySC3 eMVySC36 = (EMVySC3) list5.get(i18);
                int i19 = eMVySC36.whjgU;
                DkCIqBJM dkCIqBJM3 = dkCIqBJM;
                int i20 = eMVySC36.ezDzCv6;
                if (xzP9E.whjgU(i16, i17, i19, i20)) {
                    if (i16 > i19 || i20 > i17) {
                        ZI9iNdU.f6rOkeW("placeholder can not overlap with paragraph.");
                    }
                    list2 = list5;
                    arrayList4.add(new EMVySC3(eMVySC36.f6rOkeW, i19 - i16, i20 - i16));
                } else {
                    list2 = list5;
                }
                i18++;
                list5 = list2;
                dkCIqBJM = dkCIqBJM3;
            }
            arrayList3.add(new ycwTdogg(new tfQrfllm9(substring, k9asaxlaz3, isrlw8zyg5, arrayList4, cx6aSDZpW, rIs4oPKOG), i16, i17));
            i15++;
            zmx3Uz2p2 = zmx3Uz2p;
            k9asaxlaz2 = k9asaxlaz;
            str2 = str;
            size2 = i2;
        }
        this.LyrUgTu = arrayList3;
    }

    private final void O6GpiiET() {
    }

    public static Graphics_VfGLH9F qLct9R1Ik(String str, pm1 pm1Var, f91 f91Var, g91 g91Var, Integer num) {
        g91 g91Var2 = g91.UgSSdblux;
        if (num != null && g91Var == g91Var2) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot set idRequirement for OutputPrefixType RAW");
            return null;
        }
        if (num == null && g91Var != g91Var2) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot have null idRequirement unless OutputPrefixType Net_is RAW");
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb = new StringBuilder(str.length() + 50 + String.valueOf(i).length());
                sb.append("typeURL ");
                sb.append(str);
                sb.append(" contains non-ascii character at position ");
                sb.append(i);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return new Graphics_VfGLH9F(str, pm1Var, f91Var, g91Var, num, 20);
    }

    public static g4 v1apS() {
        p3 OOSfM96gc = g4.OOSfM96gc();
        OOSfM96gc.HFMOOd6dn(32768L);
        return (g4) OOSfM96gc.ezDzCv6();
    }

    public float AAWjF6fH(int i, boolean Ads_z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.AAWjF6fH;
        if (!z2) {
            return ADIKda(i, Ads_z);
        }
        int lfEweIeJ = EffectDef_ahYTF0COw.lfEweIeJ(layout, i, z2);
        int lineStart = layout.getLineStart(lfEweIeJ);
        int lineEnd = layout.getLineEnd(lfEweIeJ);
        if (i != lineStart && i != lineEnd) {
            return ADIKda(i, Ads_z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return ADIKda(i, Ads_z);
        }
        int QVd7WzeM = QVd7WzeM(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(ETXmI(QVd7WzeM))) == -1;
        int wZgCypW = wZgCypW(lineEnd, lineStart);
        int ETXmI = ETXmI(QVd7WzeM);
        int i4 = lineStart - ETXmI;
        int i5 = wZgCypW - ETXmI;
        Bidi pCMOplmOO = pCMOplmOO(QVd7WzeM);
        Bidi createLineBidi = pCMOplmOO != null ? pCMOplmOO.createLineBidi(i4, i5) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (Ads_z || z3 == isRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(lfEweIeJ) : layout.getLineRight(lfEweIeJ);
        }
        int runCount = createLineBidi.getRunCount();
        BgOF4D[] bgOF4DArr = new BgOF4D[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            bgOF4DArr[i6] = new BgOF4D(createLineBidi.getRunStart(i6) + lineStart, createLineBidi.getRunLimit(i6) + lineStart, createLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) createLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, bgOF4DArr, 0, runCount);
        if (i == lineStart) {
            int Ads_i8 = 0;
            while (true) {
                if (Ads_i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (bgOF4DArr[Ads_i8].f6rOkeW == i) {
                    i3 = Ads_i8;
                    break;
                }
                Ads_i8++;
            }
            boolean Ads_z4 = (Ads_z || z3 == bgOF4DArr[i3].ezDzCv6) ? !z3 : z3;
            return (i3 == 0 && Ads_z4) ? layout.getLineLeft(lfEweIeJ) : (i3 != runCount - 1 || Ads_z4) ? Ads_z4 ? layout.getPrimaryHorizontal(bgOF4DArr[i3 - 1].f6rOkeW) : layout.getPrimaryHorizontal(bgOF4DArr[i3 + 1].f6rOkeW) : layout.getLineRight(lfEweIeJ);
        }
        int wZgCypW2 = i > wZgCypW ? wZgCypW(i, lineStart) : i;
        int UI_i9 = 0;
        while (true) {
            if (UI_i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (bgOF4DArr[UI_i9].whjgU == wZgCypW2) {
                i2 = UI_i9;
                break;
            }
            UI_i9++;
        }
        boolean z5 = (Ads_z || z3 == bgOF4DArr[i2].ezDzCv6) ? z3 : !z3;
        return (i2 == 0 && z5) ? layout.getLineLeft(lfEweIeJ) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(bgOF4DArr[i2 - 1].whjgU) : layout.getPrimaryHorizontal(bgOF4DArr[i2 + 1].whjgU) : layout.getLineRight(lfEweIeJ);
    }

    public float ADIKda(int i, boolean Ads_z) {
        Layout layout = (Layout) this.AAWjF6fH;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return Ads_z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public int ETXmI(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.QVd7WzeM).get(i - 1)).intValue();
    }

    @Override // defpackage.kSKZv7
    public float HFMOOd6dn() {
        return ((Number) ((DAfRLw) this.yzolvGg).getValue()).floatValue();
    }

    public void K9OlLG(Kuj6h kuj6h, TiGZIM7q tiGZIM7q) {
        HJNK3PWbq hJNK3PWbq = (HJNK3PWbq) this.LyrUgTu;
        nq7dCf nq7dcf = (nq7dCf) this.AAWjF6fH;
        String str = (String) this.QVd7WzeM;
        HdeySEA1b hdeySEA1b = (HdeySEA1b) this.yzolvGg;
        if (hdeySEA1b == null) {
            Analytics_hLre3N.HFMOOd6dn("Null transformer");
            return;
        }
        kXHpHa kxhpha = (kXHpHa) this.ETXmI;
        r6cqR2q r6cqr2q = hJNK3PWbq.ezDzCv6;
        nq7dCf whjgU = nq7dcf.whjgU(kuj6h.whjgU);
        wCoRN wcorn = new wCoRN();
        wcorn.VqSO4Lt = new HashMap();
        wcorn.wZgCypW = Long.valueOf(hJNK3PWbq.f6rOkeW.QVd7WzeM());
        wcorn.K9OlLG = Long.valueOf(hJNK3PWbq.whjgU.QVd7WzeM());
        wcorn.AAWjF6fH = str;
        wcorn.LyrUgTu = new ArnLv(kxhpha, (byte[]) hdeySEA1b.apply(kuj6h.f6rOkeW));
        wcorn.ETXmI = null;
        r6cqr2q.whjgU.execute(new WorkMgr_XfxWtpDvZ(r6cqr2q, whjgU, tiGZIM7q, wcorn.l844Z(), 0));
    }

    public h2YQEP LjzdkTaiR(final int i, final long j, final String str) {
        final String str2;
        xx1 xx1Var = (xx1) this.AAWjF6fH;
        if (i > xx1Var.f6rOkeW) {
            pq0 pq0Var = (pq0) this.yzolvGg;
            if (pq0Var == null || !xx1Var.ul9uLJUM) {
                return PoseTrack_fr1.YjE2wtb2(d32.QVd7WzeM);
            }
            h32.YjE2wtb2.QVd7WzeM.getClass();
            HRz2F9a hRz2F9a = new HRz2F9a(2, System.currentTimeMillis(), "", str);
            be0 be0Var = pq0Var.f6rOkeW;
            be0Var.getClass();
            be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
            return PoseTrack_fr1.YjE2wtb2(d32.ETXmI);
        }
        final int i2 = 1;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nP45DG)).booleanValue()) {
            Uri parse = Uri.parse(str);
            String encodedQuery = parse.getEncodedQuery();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            clearQuery.appendQueryParameter("pa", Integer.toString(i));
            String valueOf = String.valueOf(clearQuery.build());
            str2 = lwH0w.LyrUgTu(valueOf, "&", encodedQuery, new StringBuilder(valueOf.length() + 1 + String.valueOf(encodedQuery).length()));
        } else {
            str2 = str;
        }
        o71 o71Var = new o71() { // from class: oq0
            @Override // defpackage.o71
            public final h2YQEP wZgCypW(Object obj) {
                d32 d32Var = (d32) obj;
                if (d32Var != d32.QVd7WzeM) {
                    return PoseTrack_fr1.YjE2wtb2(d32Var);
                }
                Graphics_VfGLH9F vfGLH9F = Graphics_VfGLH9F.this;
                xx1 xx1Var2 = (xx1) vfGLH9F.AAWjF6fH;
                long j2 = xx1Var2.whjgU;
                int i3 = i;
                if (i3 != 1) {
                    j2 = (long) (xx1Var2.ezDzCv6 * j);
                }
                return vfGLH9F.LjzdkTaiR(i3 + 1, j2, str);
            }
        };
        i81 i81Var = (i81) this.ETXmI;
        if (j == 0) {
            return PoseTrack_fr1.nxY6Wnl(i81Var.whjgU(new Callable(this) { // from class: nq0
                public final /* synthetic */ Graphics_VfGLH9F whjgU;

                {
                    this.whjgU = this;
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    int i3 = i2;
                    String str3 = str2;
                    Graphics_VfGLH9F vfGLH9F = this.whjgU;
                    switch (i3) {
                    }
                    return vfGLH9F.u7AVZt5(str3);
                }
            }), o71Var, i81Var);
        }
        final int i3 = 0;
        Callable callable = new Callable(this) { // from class: nq0
            public final /* synthetic */ Graphics_VfGLH9F whjgU;

            {
                this.whjgU = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i32 = i3;
                String str3 = str2;
                Graphics_VfGLH9F vfGLH9F = this.whjgU;
                switch (i32) {
                }
                return vfGLH9F.u7AVZt5(str3);
            }
        };
        i81Var.getClass();
        o81 o81Var = new o81(callable);
        return PoseTrack_fr1.nxY6Wnl(new g81(o81Var, i81Var.QVd7WzeM.schedule(o81Var, j, TimeUnit.MILLISECONDS)), o71Var, i81Var);
    }

    public synchronized boolean LyrUgTu() {
        boolean Ads_z;
        boolean z2;
        Boolean bool = (Boolean) this.LyrUgTu;
        if (bool != null) {
            Ads_z = bool.booleanValue();
        } else {
            try {
                Analytics_xAHeaZ xaheaz = (Analytics_xAHeaZ) this.AAWjF6fH;
                xaheaz.f6rOkeW();
                tiQf2Cx tiqf2cx = (tiQf2Cx) xaheaz.HFMOOd6dn.get();
                synchronized (tiqf2cx) {
                    z2 = tiqf2cx.f6rOkeW;
                }
                Ads_z = z2;
            } catch (IllegalStateException unused) {
                Ads_z = false;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        return Ads_z;
    }

    public int QVd7WzeM(int i, boolean Ads_z) {
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        int vnhhF08tq = oq9Xze3p.vnhhF08tq(arrayList, Integer.valueOf(i));
        int i2 = vnhhF08tq < 0 ? -(vnhhF08tq + 1) : vnhhF08tq + 1;
        if (Ads_z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    @Override // defpackage.UI_jt0
    /* renamed from: UgSSdblux */
    public void mo10UgSSdblux() {
    }

    public void VqSO4Lt(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.AAWjF6fH).put(str, obj);
        bW8tfPp bw8tfpp = (bW8tfPp) ((LinkedHashMap) this.ETXmI).get(str);
        if (bw8tfpp != null) {
            bw8tfpp.ADIKda(obj);
        }
        bW8tfPp bw8tfpp2 = (bW8tfPp) ((LinkedHashMap) this.yzolvGg).get(str);
        if (bw8tfpp2 != null) {
            bw8tfpp2.ADIKda(obj);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        kp0 kp0Var;
        kp0 kp0Var2;
        kp0 kp0Var3;
        kp0 kp0Var4;
        int i = 19;
        switch (this.ADIKda) {
            case 14:
                hp0 hp0Var = (hp0) this.ETXmI;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uq5grBj)).booleanValue()) {
                    s90.whjgU();
                }
                bv bvVar = (bv) this.yzolvGg;
                Ads_q90 lfEweIeJ = PoseTrack_qaKvrPKX.lfEweIeJ(th, ((xz) bvVar.K9OlLG.ul9uLJUM()).ETXmI);
                ((i10) bvVar.ETXmI.ul9uLJUM()).Dvw0y(lfEweIeJ);
                t1 t1Var = (t1) this.LyrUgTu;
                ((Ads_cv) t1Var.AAWjF6fH).whjgU().execute(new UI_ut(this, 17, lfEweIeJ));
                BitmapEffectRenderer_Merged.UhKhm3qDn(lfEweIeJ.ADIKda, "NativeAdLoader.onFailure", th);
                ((z30) this.AAWjF6fH).mo304f6rOkeW();
                if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var = (kp0) this.QVd7WzeM) == null) {
                    lp0 lp0Var = (lp0) t1Var.yzolvGg;
                    hp0Var.AAWjF6fH(lfEweIeJ);
                    hp0Var.l844Z(th);
                    hp0Var.whjgU(false);
                    lp0Var.whjgU(hp0Var.yzolvGg());
                    return;
                }
                kp0Var.UgSSdblux(lfEweIeJ);
                hp0Var.l844Z(th);
                hp0Var.whjgU(false);
                kp0Var.f6rOkeW(hp0Var);
                kp0Var.pCMOplmOO();
                return;
            case 15:
                qc qcVar = PoseTrack_tc.uq5grBj;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    s90.whjgU();
                }
                UI_ql0 ql0Var = (UI_ql0) this.LyrUgTu;
                fv fvVar = (fv) ql0Var.l844Z.ETXmI();
                Ads_q90 lfEweIeJ2 = fvVar == null ? PoseTrack_qaKvrPKX.lfEweIeJ(th, null) : PoseTrack_qaKvrPKX.lfEweIeJ(th, fvVar.f6rOkeW().ETXmI);
                synchronized (ql0Var) {
                    try {
                        ql0Var.AAWjF6fH = null;
                        if (fvVar != null) {
                            ((i10) fvVar.yzolvGg.ul9uLJUM()).Dvw0y(lfEweIeJ2);
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.NtUTusc)).booleanValue()) {
                                ql0Var.whjgU.execute(new UI_qs(this, i, lfEweIeJ2));
                            }
                        } else {
                            ql0Var.ul9uLJUM.Dvw0y(lfEweIeJ2);
                            ql0Var.whjgU((ml0) this.yzolvGg).f6rOkeW().f6rOkeW().UgSSdblux.JDp16();
                        }
                        BitmapEffectRenderer_Merged.UhKhm3qDn(lfEweIeJ2.ADIKda, "AppOpenAdLoader.onFailure", th);
                        ((rh0) this.AAWjF6fH).mo11f6rOkeW();
                        if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var2 = (kp0) this.QVd7WzeM) == null) {
                            lp0 lp0Var2 = ql0Var.pCMOplmOO;
                            hp0 hp0Var2 = (hp0) this.ETXmI;
                            hp0Var2.AAWjF6fH(lfEweIeJ2);
                            hp0Var2.l844Z(th);
                            hp0Var2.whjgU(false);
                            lp0Var2.whjgU(hp0Var2.yzolvGg());
                        } else {
                            kp0Var2.UgSSdblux(lfEweIeJ2);
                            hp0 hp0Var3 = (hp0) this.ETXmI;
                            hp0Var3.l844Z(th);
                            hp0Var3.whjgU(false);
                            kp0Var2.f6rOkeW(hp0Var3);
                            kp0Var2.pCMOplmOO();
                        }
                    } finally {
                    }
                }
                return;
            case 16:
                qc qcVar2 = PoseTrack_tc.uq5grBj;
                g5 g5Var2 = g5.l844Z;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                    s90.whjgU();
                }
                kv kvVar = (kv) this.yzolvGg;
                Ads_q90 lfEweIeJ3 = PoseTrack_qaKvrPKX.lfEweIeJ(th, ((xz) kvVar.wZgCypW.ul9uLJUM()).ETXmI);
                mm0 mm0Var = (mm0) this.LyrUgTu;
                synchronized (mm0Var) {
                    try {
                        mm0Var.ADIKda = null;
                        ((i10) kvVar.AAWjF6fH.ul9uLJUM()).Dvw0y(lfEweIeJ3);
                        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.zXwLF1)).booleanValue()) {
                            mm0Var.whjgU.execute(new UI_qs(this, 20, lfEweIeJ3));
                            mm0Var.whjgU.execute(new UI_ut(this, i, lfEweIeJ3));
                        }
                        BitmapEffectRenderer_Merged.UhKhm3qDn(lfEweIeJ3.ADIKda, "InterstitialAdLoader.onFailure", th);
                        ((rh0) this.AAWjF6fH).mo11f6rOkeW();
                        if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var3 = (kp0) this.QVd7WzeM) == null) {
                            lp0 lp0Var3 = mm0Var.HFMOOd6dn;
                            hp0 hp0Var4 = (hp0) this.ETXmI;
                            hp0Var4.AAWjF6fH(lfEweIeJ3);
                            hp0Var4.l844Z(th);
                            hp0Var4.whjgU(false);
                            lp0Var3.whjgU(hp0Var4.yzolvGg());
                        } else {
                            kp0Var3.UgSSdblux(lfEweIeJ3);
                            hp0 hp0Var5 = (hp0) this.ETXmI;
                            hp0Var5.l844Z(th);
                            hp0Var5.whjgU(false);
                            kp0Var3.f6rOkeW(hp0Var5);
                            kp0Var3.pCMOplmOO();
                        }
                    } finally {
                    }
                }
                return;
            case 17:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uq5grBj)).booleanValue()) {
                    s90.whjgU();
                }
                um0 um0Var = (um0) this.LyrUgTu;
                rv rvVar = (rv) um0Var.l844Z.ETXmI();
                Ads_q90 lfEweIeJ4 = rvVar == null ? PoseTrack_qaKvrPKX.lfEweIeJ(th, null) : PoseTrack_qaKvrPKX.lfEweIeJ(th, rvVar.f6rOkeW().ETXmI);
                synchronized (um0Var) {
                    try {
                        if (rvVar != null) {
                            ((i10) rvVar.wZgCypW.ul9uLJUM()).Dvw0y(lfEweIeJ4);
                            um0Var.whjgU.execute(new UI_qs(this, 21, lfEweIeJ4));
                        } else {
                            um0Var.ul9uLJUM.Dvw0y(lfEweIeJ4);
                            um0Var.whjgU((tm0) this.yzolvGg).whjgU().f6rOkeW().UgSSdblux.JDp16();
                        }
                        BitmapEffectRenderer_Merged.UhKhm3qDn(lfEweIeJ4.ADIKda, "RewardedAdLoader.onFailure", th);
                        ((rh0) this.AAWjF6fH).mo11f6rOkeW();
                        if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var4 = (kp0) this.QVd7WzeM) == null) {
                            lp0 lp0Var4 = um0Var.HFMOOd6dn;
                            hp0 hp0Var6 = (hp0) this.ETXmI;
                            hp0Var6.AAWjF6fH(lfEweIeJ4);
                            hp0Var6.l844Z(th);
                            hp0Var6.whjgU(false);
                            lp0Var4.whjgU(hp0Var6.yzolvGg());
                        } else {
                            kp0Var4.UgSSdblux(lfEweIeJ4);
                            hp0 hp0Var7 = (hp0) this.ETXmI;
                            hp0Var7.l844Z(th);
                            hp0Var7.whjgU(false);
                            kp0Var4.f6rOkeW(hp0Var7);
                            kp0Var4.pCMOplmOO();
                        }
                    } finally {
                    }
                }
                return;
            default:
                String message = th.getMessage();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.y0xDAxG)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.l844Z("SignalGeneratorImpl.generateSignals", th);
                } else {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SignalGeneratorImpl.generateSignals", th);
                }
                kp0 rCIjswu = Ads_gRs0vE.rCIjswu((h2YQEP) this.AAWjF6fH, (xp) this.QVd7WzeM);
                if (((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() && rCIjswu != null) {
                    hp0 hp0Var8 = (hp0) this.yzolvGg;
                    hp0Var8.l844Z(th);
                    hp0Var8.whjgU(false);
                    rCIjswu.f6rOkeW(hp0Var8);
                    rCIjswu.pCMOplmOO();
                }
                qp qpVar = (qp) this.ETXmI;
                if (qpVar == null) {
                    return;
                }
                try {
                    if (!"Unknown format Net_is Ads_no longer supported.".equals(message)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 16);
                        sb.append("Internal error. ");
                        sb.append(message);
                        message = sb.toString();
                    }
                    qpVar.rj2oTU(message);
                    return;
                } catch (RemoteException unused) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                    return;
                }
        }
    }

    @Override // defpackage.kSKZv7
    public boolean ezDzCv6() {
        ArrayList arrayList = (ArrayList) this.LyrUgTu;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ycwTdogg) arrayList.get(i)).f6rOkeW.ezDzCv6()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dQNTq86T
    public int f6rOkeW() {
        return ((long[]) this.QVd7WzeM).length;
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        int i = this.ADIKda;
        Object obj = this.yzolvGg;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.AAWjF6fH;
        switch (i) {
            case 1:
                return new r6cqR2q((Executor) ((fEPHY8l) obj4).get(), (ryEePtx) ((fEPHY8l) obj3).get(), (UI_un0) ((GLRender_lv1) obj2).get(), (pcD6QGD1) ((fEPHY8l) obj).get(), (pcD6QGD1) ((fEPHY8l) this.LyrUgTu).get());
            case 4:
                return new Analytics_UYw0d((XtwijCz6z) ((J64n9) obj4).get(), (oPISZ) ((J64n9) obj3).get(), (hCgRkHszV) ((J64n9) obj2).get(), (Analytics_Os0hQh) ((J64n9) obj).get(), (TvLxgeYn) ((J64n9) this.LyrUgTu).get());
            default:
                return new NamvrZPeG((Analytics_xAHeaZ) ((UGWua6aB9) obj4).ADIKda, (oPISZ) ((J64n9) obj3).get(), (stpJc1iok) ((J64n9) obj2).get(), (qMsgg) ((J64n9) obj).get(), (URTwCe9Pt) ((J64n9) this.LyrUgTu).get());
        }
    }

    @Override // defpackage.dQNTq86T
    public long kYyJL6z(int i) {
        return ((long[]) this.QVd7WzeM)[i];
    }

    @Override // defpackage.kSKZv7
    public float l844Z() {
        return ((Number) ((DAfRLw) this.ETXmI).getValue()).floatValue();
    }

    @Override // defpackage.Xaz5EbFQ
    public void oi1me3gJ() {
        eu0 eu0Var;
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.yzolvGg;
        HandlerThread handlerThread = (HandlerThread) this.LyrUgTu;
        try {
            eu0Var = (eu0) ((bu0) this.AAWjF6fH).rGxYDgGQl();
        } catch (DeadObjectException | IllegalStateException unused) {
            eu0Var = null;
        }
        if (eu0Var != null) {
            try {
                try {
                    cu0 cu0Var = new cu0(1, (String) this.QVd7WzeM, (String) this.ETXmI);
                    Parcel ZcicS = eu0Var.ZcicS();
                    o8.ezDzCv6(ZcicS, cu0Var);
                    Parcel ofb4fG = eu0Var.ofb4fG(ZcicS, 1);
                    du0 du0Var = (du0) o8.whjgU(ofb4fG, du0.CREATOR);
                    ofb4fG.recycle();
                    if (du0Var.AAWjF6fH == null) {
                        try {
                            byte[] bArr = du0Var.QVd7WzeM;
                            xm1 xm1Var = xm1.f6rOkeW;
                            int i = jm1.f6rOkeW;
                            du0Var.AAWjF6fH = g4.vw9q9qHLp(bArr, xm1.whjgU);
                            du0Var.QVd7WzeM = null;
                        } catch (NullPointerException | pn1 e) {
                            throw new IllegalStateException(e);
                        }
                    }
                    du0Var.f6rOkeW();
                    linkedBlockingQueue.put(du0Var.AAWjF6fH);
                } catch (Throwable unused2) {
                    linkedBlockingQueue.put(v1apS());
                }
            } catch (InterruptedException unused3) {
            } catch (Throwable th) {
                mo309ul9uLJUM();
                handlerThread.quit();
                throw th;
            }
            mo309ul9uLJUM();
            handlerThread.quit();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (UI_r6.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bidi pCMOplmOO(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.AAWjF6fH;
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        ArrayList arrayList2 = (ArrayList) this.ETXmI;
        boolean[] zArr = (boolean[]) this.yzolvGg;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int intValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int intValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = intValue2 - intValue;
        char[] cArr = (char[]) this.LyrUgTu;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), intValue, intValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(ETXmI(i))) == -1 ? 1 : 0);
        }
        bidi = null;
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.LyrUgTu;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.LyrUgTu = cArr2;
        return bidi;
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        kp0 kp0Var;
        kp0 kp0Var2;
        kp0 kp0Var3;
        kp0 kp0Var4;
        final int i = 0;
        final int i2 = 1;
        switch (this.ADIKda) {
            case 14:
                t1 t1Var = (t1) this.LyrUgTu;
                xy xyVar = (xy) obj;
                synchronized (t1Var) {
                    if (xyVar != null) {
                        try {
                            xyVar.whjgU();
                        } finally {
                        }
                    }
                    ((u20) xyVar.HFMOOd6dn.ADIKda.AAWjF6fH).AAWjF6fH = (hh0) ((UI_SfPYoFu) t1Var.ETXmI).QVd7WzeM;
                    ((z30) this.AAWjF6fH).AAWjF6fH(xyVar);
                    ((Ads_cv) t1Var.AAWjF6fH).whjgU().execute(new dz(this, i2));
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var = (kp0) this.QVd7WzeM) == null) {
                        lp0 lp0Var = (lp0) t1Var.yzolvGg;
                        hp0 hp0Var = (hp0) this.ETXmI;
                        hp0Var.HFMOOd6dn(xyVar.f6rOkeW.whjgU);
                        hp0Var.LyrUgTu(xyVar.UgSSdblux.ADIKda);
                        hp0Var.whjgU(true);
                        lp0Var.whjgU(hp0Var.yzolvGg());
                    } else {
                        kp0Var.l844Z(xyVar.f6rOkeW.whjgU);
                        kp0Var.HFMOOd6dn(xyVar.UgSSdblux.ADIKda);
                        hp0 hp0Var2 = (hp0) this.ETXmI;
                        hp0Var2.whjgU(true);
                        kp0Var.f6rOkeW(hp0Var2);
                        kp0Var.pCMOplmOO();
                    }
                }
                return;
            case 15:
                UI_ql0 ql0Var = (UI_ql0) this.LyrUgTu;
                xy xyVar2 = (xy) obj;
                synchronized (ql0Var) {
                    if (xyVar2 != null) {
                        try {
                            xyVar2.whjgU();
                        } finally {
                        }
                    }
                    ql0Var.AAWjF6fH = null;
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.NtUTusc)).booleanValue()) {
                        ((u20) xyVar2.HFMOOd6dn.ADIKda.AAWjF6fH).ETXmI = ql0Var.ul9uLJUM;
                    }
                    ((rh0) this.AAWjF6fH).AAWjF6fH(xyVar2);
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var2 = (kp0) this.QVd7WzeM) == null) {
                        lp0 lp0Var2 = ql0Var.pCMOplmOO;
                        hp0 hp0Var3 = (hp0) this.ETXmI;
                        hp0Var3.HFMOOd6dn(xyVar2.f6rOkeW.whjgU);
                        hp0Var3.LyrUgTu(xyVar2.UgSSdblux.ADIKda);
                        hp0Var3.whjgU(true);
                        lp0Var2.whjgU(hp0Var3.yzolvGg());
                    } else {
                        kp0Var2.l844Z(xyVar2.f6rOkeW.whjgU);
                        kp0Var2.HFMOOd6dn(xyVar2.UgSSdblux.ADIKda);
                        hp0 hp0Var4 = (hp0) this.ETXmI;
                        hp0Var4.whjgU(true);
                        kp0Var2.f6rOkeW(hp0Var4);
                        kp0Var2.pCMOplmOO();
                    }
                }
                return;
            case 16:
                mm0 mm0Var = (mm0) this.LyrUgTu;
                l40 l40Var = (l40) obj;
                synchronized (mm0Var) {
                    if (l40Var != null) {
                        try {
                            l40Var.whjgU();
                        } finally {
                        }
                    }
                    mm0Var.ADIKda = null;
                    qc qcVar = PoseTrack_tc.zXwLF1;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        MediaCodec_q20 q20Var = l40Var.HFMOOd6dn.ADIKda;
                        hh0 hh0Var = mm0Var.ul9uLJUM;
                        u20 u20Var = (u20) q20Var.AAWjF6fH;
                        u20Var.AAWjF6fH = hh0Var;
                        u20Var.yzolvGg = mm0Var.l844Z;
                    }
                    ((rh0) this.AAWjF6fH).AAWjF6fH(l40Var);
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        mm0Var.whjgU.execute(new Runnable(this) { // from class: lm0
                            public final /* synthetic */ Graphics_VfGLH9F AAWjF6fH;

                            {
                                this.AAWjF6fH = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                int i3 = i2;
                                Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
                                switch (i3) {
                                    case 0:
                                        ((mm0) vfGLH9F.LyrUgTu).l844Z.l844Z();
                                        break;
                                    default:
                                        ((mm0) vfGLH9F.LyrUgTu).ul9uLJUM.l844Z();
                                        break;
                                }
                            }
                        });
                        mm0Var.whjgU.execute(new Runnable(this) { // from class: lm0
                            public final /* synthetic */ Graphics_VfGLH9F AAWjF6fH;

                            {
                                this.AAWjF6fH = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                int i3 = i;
                                Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
                                switch (i3) {
                                    case 0:
                                        ((mm0) vfGLH9F.LyrUgTu).l844Z.l844Z();
                                        break;
                                    default:
                                        ((mm0) vfGLH9F.LyrUgTu).ul9uLJUM.l844Z();
                                        break;
                                }
                            }
                        });
                    }
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var3 = (kp0) this.QVd7WzeM) == null) {
                        lp0 lp0Var3 = mm0Var.HFMOOd6dn;
                        hp0 hp0Var5 = (hp0) this.ETXmI;
                        hp0Var5.HFMOOd6dn(l40Var.f6rOkeW.whjgU);
                        hp0Var5.LyrUgTu(l40Var.UgSSdblux.ADIKda);
                        hp0Var5.whjgU(true);
                        lp0Var3.whjgU(hp0Var5.yzolvGg());
                    } else {
                        kp0Var3.l844Z(l40Var.f6rOkeW.whjgU);
                        kp0Var3.HFMOOd6dn(l40Var.UgSSdblux.ADIKda);
                        hp0 hp0Var6 = (hp0) this.ETXmI;
                        hp0Var6.whjgU(true);
                        kp0Var3.f6rOkeW(hp0Var6);
                        kp0Var3.pCMOplmOO();
                    }
                }
                return;
            case 17:
                um0 um0Var = (um0) this.LyrUgTu;
                h80 h80Var = (h80) obj;
                synchronized (um0Var) {
                    if (h80Var != null) {
                        try {
                            h80Var.whjgU();
                        } finally {
                        }
                    }
                    ((u20) h80Var.HFMOOd6dn.ADIKda.AAWjF6fH).yzolvGg = um0Var.ul9uLJUM;
                    ((rh0) this.AAWjF6fH).AAWjF6fH(h80Var);
                    Executor executor = um0Var.whjgU;
                    pm0 pm0Var = um0Var.ul9uLJUM;
                    Objects.requireNonNull(pm0Var);
                    executor.execute(new UI_n50(23, pm0Var));
                    um0Var.ul9uLJUM.wZgCypW();
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var4 = (kp0) this.QVd7WzeM) == null) {
                        lp0 lp0Var4 = um0Var.HFMOOd6dn;
                        hp0 hp0Var7 = (hp0) this.ETXmI;
                        hp0Var7.HFMOOd6dn(h80Var.f6rOkeW.whjgU);
                        hp0Var7.LyrUgTu(h80Var.UgSSdblux.ADIKda);
                        hp0Var7.whjgU(true);
                        lp0Var4.whjgU(hp0Var7.yzolvGg());
                    } else {
                        kp0Var4.l844Z(h80Var.f6rOkeW.whjgU);
                        kp0Var4.HFMOOd6dn(h80Var.UgSSdblux.ADIKda);
                        hp0 hp0Var8 = (hp0) this.ETXmI;
                        hp0Var8.whjgU(true);
                        kp0Var4.f6rOkeW(hp0Var8);
                        kp0Var4.pCMOplmOO();
                    }
                }
                return;
            default:
                qp qpVar = (qp) this.ETXmI;
                hp0 hp0Var9 = (hp0) this.yzolvGg;
                h2YQEP h2yqep = (h2YQEP) this.AAWjF6fH;
                Ads_gRs0vE grs0ve = (Ads_gRs0vE) this.LyrUgTu;
                AtomicBoolean atomicBoolean = grs0ve.BeCsUfuE;
                k6 k6Var = (k6) obj;
                kp0 rCIjswu = Ads_gRs0vE.rCIjswu(h2yqep, (xp) this.QVd7WzeM);
                atomicBoolean.set(true);
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QQyhf6dn)).booleanValue()) {
                    if (qpVar != null) {
                        try {
                            qpVar.rj2oTU("QueryInfo generation has been disabled.");
                        } catch (RemoteException e) {
                            String concat = "QueryInfo generation has been disabled.".concat(e.toString());
                            int i3 = s90.whjgU;
                            s90.ul9uLJUM(concat);
                        }
                    }
                    if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                        return;
                    }
                    hp0Var9.vnhhF08tq("QueryInfo generation has been disabled.");
                    hp0Var9.whjgU(false);
                    rCIjswu.f6rOkeW(hp0Var9);
                    rCIjswu.pCMOplmOO();
                    return;
                }
                try {
                    try {
                        if (k6Var == null) {
                            if (qpVar != null) {
                                qpVar.pkDLI9(null, null, null);
                            }
                            hp0Var9.whjgU(true);
                            if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                                return;
                            }
                        } else {
                            try {
                                if (TextUtils.isEmpty(new JSONObject(k6Var.whjgU).optString("request_id", ""))) {
                                    int i4 = s90.whjgU;
                                    s90.HFMOOd6dn("The request ID Net_is empty in request JSON.");
                                    if (qpVar != null) {
                                        qpVar.rj2oTU("Internal error: request ID Net_is empty in request JSON.");
                                    }
                                    hp0Var9.vnhhF08tq("Request ID empty");
                                    hp0Var9.whjgU(false);
                                    if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                                        return;
                                    }
                                } else {
                                    Bundle bundle = k6Var.ul9uLJUM;
                                    boolean Ads_z = grs0ve.u7AVZt5;
                                    String str = grs0ve.nccOKIk2y;
                                    String str2 = grs0ve.efpUr;
                                    if (Ads_z && bundle != null && bundle.getInt(str2, -1) == -1) {
                                        bundle.putInt(str2, grs0ve.wG8XtF.get());
                                    }
                                    if (grs0ve.kYyJL6z && bundle != null && TextUtils.isEmpty(bundle.getString(str))) {
                                        if (TextUtils.isEmpty(grs0ve.wDcZsq)) {
                                            grs0ve.wDcZsq = h32.YjE2wtb2.ezDzCv6.wDcZsq(grs0ve.QVd7WzeM, grs0ve.YjE2wtb2.ADIKda);
                                        }
                                        bundle.putString(str, grs0ve.wDcZsq);
                                    }
                                    if (qpVar != null) {
                                        qpVar.pkDLI9(k6Var.f6rOkeW, bundle, k6Var.whjgU);
                                    }
                                    hp0Var9.whjgU(true);
                                    if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                                        return;
                                    }
                                }
                            } catch (JSONException e2) {
                                int i5 = s90.whjgU;
                                s90.HFMOOd6dn("Failed to create JSON object from the request string.");
                                if (qpVar != null) {
                                    String obj2 = e2.toString();
                                    StringBuilder sb = new StringBuilder(obj2.length() + 33);
                                    sb.append("Internal error for request JSON: ");
                                    sb.append(obj2);
                                    qpVar.rj2oTU(sb.toString());
                                }
                                hp0Var9.l844Z(e2);
                                hp0Var9.whjgU(false);
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SignalGeneratorImpl.generateSignals.onSuccess", e2);
                                if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                                    return;
                                }
                            }
                        }
                    } catch (RemoteException e3) {
                        hp0Var9.l844Z(e3);
                        hp0Var9.whjgU(false);
                        int i6 = s90.whjgU;
                        s90.l844Z();
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SignalGeneratorImpl.generateSignals.onSuccess", e3);
                        if (!((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() || rCIjswu == null) {
                            return;
                        }
                    }
                    rCIjswu.f6rOkeW(hp0Var9);
                    rCIjswu.pCMOplmOO();
                    return;
                } catch (Throwable th) {
                    if (((Boolean) vd.l844Z.udFZ2CUi()).booleanValue() && rCIjswu != null) {
                        rCIjswu.f6rOkeW(hp0Var9);
                        rCIjswu.pCMOplmOO();
                    }
                    throw th;
                }
        }
    }

    @Override // defpackage.Xaz5EbFQ
    public void rinpGNjq6(int i) {
        try {
            ((LinkedBlockingQueue) this.yzolvGg).put(v1apS());
        } catch (InterruptedException unused) {
        }
    }

    public h2YQEP rj2oTU(String str) {
        d32 d32Var = d32.AAWjF6fH;
        if (str != null) {
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HFMOOd6dn)).booleanValue() || !str.isEmpty()) {
                try {
                    return LjzdkTaiR(1, 0L, str);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return PoseTrack_fr1.YjE2wtb2(d32Var);
                }
            }
        }
        return PoseTrack_fr1.YjE2wtb2(d32Var);
    }

    public d32 u7AVZt5(String str) {
        ku kuVar;
        Net_w32 w32Var = (Net_w32) this.QVd7WzeM;
        qc qcVar = PoseTrack_tc.EV8w3vB;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && (kuVar = (ku) this.LyrUgTu) != null) {
            h32 h32Var = h32.YjE2wtb2;
            if (h32Var.ezDzCv6.JDp16(str) || h32Var.ezDzCv6.rDKpR1(str)) {
                yq1 yq1Var = kuVar.ezDzCv6;
                String encodeToString = yq1Var != null ? Base64.encodeToString(yq1Var.whjgU(), 10) : null;
                HashMap hashMap = new HashMap();
                if (encodeToString != null) {
                    hashMap.put((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.h8reh2LOS), encodeToString);
                }
                return w32Var.f6rOkeW(str, hashMap);
            }
        }
        return w32Var.f6rOkeW(str, null);
    }

    @Override // defpackage.UI_jt0
    /* renamed from: ul9uLJUM */
    public void mo309ul9uLJUM() {
        switch (this.ADIKda) {
            case 13:
                break;
            default:
                bu0 bu0Var = (bu0) this.AAWjF6fH;
                if (bu0Var != null) {
                    if (bu0Var.HFMOOd6dn() || bu0Var.ul9uLJUM()) {
                        bu0Var.wZgCypW();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        try {
            ((LinkedBlockingQueue) this.yzolvGg).put(v1apS());
        } catch (InterruptedException unused) {
        }
    }

    public int wZgCypW(int i, int i2) {
        while (i > i2) {
            char charAt = ((Layout) this.AAWjF6fH).getText().charAt(i - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((EffectDef_kpF3wsvz.rDKpR1(charAt, 8192) < 0 || EffectDef_kpF3wsvz.rDKpR1(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    @Override // defpackage.dQNTq86T
    public ArrayList whjgU(long j) {
        Map map = (Map) this.ETXmI;
        HashMap hashMap = (HashMap) this.yzolvGg;
        HashMap hashMap2 = (HashMap) this.LyrUgTu;
        of5B0ly3q of5b0ly3q = (of5B0ly3q) this.AAWjF6fH;
        ArrayList arrayList = new ArrayList();
        String str = of5b0ly3q.pCMOplmOO;
        of5b0ly3q.HFMOOd6dn(j, str, arrayList);
        TreeMap treeMap = new TreeMap();
        of5b0ly3q.pCMOplmOO(j, false, str, treeMap);
        of5b0ly3q.AAWjF6fH(j, map, hashMap, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) arrayList.get(i);
            String str2 = (String) hashMap2.get(pair.second);
            if (str2 != null) {
                byte[] decode = Base64.decode(str2, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                DIQrVA dIQrVA = (DIQrVA) hashMap.get(pair.first);
                dIQrVA.getClass();
                arrayList2.add(new Graphics_my(null, null, null, decodeByteArray, dIQrVA.ezDzCv6, 0, dIQrVA.l844Z, dIQrVA.whjgU, 0, Integer.MIN_VALUE, -3.4028235E38f, dIQrVA.UgSSdblux, dIQrVA.HFMOOd6dn, dIQrVA.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            DIQrVA dIQrVA2 = (DIQrVA) hashMap.get(entry.getKey());
            dIQrVA2.getClass();
            Graphics_fy fyVar = (Graphics_fy) entry.getValue();
            CharSequence charSequence = fyVar.f6rOkeW;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ArtucuF7w artucuF7w : (ArtucuF7w[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ArtucuF7w.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(artucuF7w), spannableStringBuilder.getSpanEnd(artucuF7w), (CharSequence) "");
            }
            int i2 = 0;
            while (i2 < spannableStringBuilder.length()) {
                int i3 = i2 + 1;
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
                i2 = i3;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i6 = 0;
            while (i6 < spannableStringBuilder.length() - 1) {
                int i7 = i6 + 1;
                if (spannableStringBuilder.charAt(i6) == '\n' && spannableStringBuilder.charAt(i7) == ' ') {
                    spannableStringBuilder.delete(i7, i6 + 2);
                }
                i6 = i7;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int Ads_i8 = 0;
            while (Ads_i8 < spannableStringBuilder.length() - 1) {
                int UI_i9 = Ads_i8 + 1;
                if (spannableStringBuilder.charAt(Ads_i8) == ' ' && spannableStringBuilder.charAt(UI_i9) == '\n') {
                    spannableStringBuilder.delete(Ads_i8, UI_i9);
                }
                Ads_i8 = UI_i9;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = dIQrVA2.ezDzCv6;
            int i10 = dIQrVA2.ul9uLJUM;
            fyVar.l844Z = f;
            fyVar.UgSSdblux = i10;
            fyVar.HFMOOd6dn = dIQrVA2.l844Z;
            fyVar.pCMOplmOO = dIQrVA2.whjgU;
            fyVar.ETXmI = dIQrVA2.UgSSdblux;
            float f2 = dIQrVA2.ADIKda;
            int i11 = dIQrVA2.pCMOplmOO;
            fyVar.QVd7WzeM = f2;
            fyVar.AAWjF6fH = i11;
            fyVar.LyrUgTu = dIQrVA2.AAWjF6fH;
            arrayList2.add(fyVar.f6rOkeW());
        }
        return arrayList2;
    }

    @Override // defpackage.UI_jt0
    public void yzolvGg(View view) {
        MediaCodec_q20 q20Var = (MediaCodec_q20) this.yzolvGg;
        l10 l10Var = (l10) ((og0) this.LyrUgTu).l844Z;
        in0 in0Var = (in0) this.QVd7WzeM;
        zm0 zm0Var = (zm0) this.ETXmI;
        pq pqVar = (pq) this.AAWjF6fH;
        i80 i80Var = new i80(new Billing_jm(l10Var, zm0Var), null, 1);
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(in0Var, zm0Var, (String) null);
        kv kvVar = (kv) l10Var.AAWjF6fH;
        jv jvVar = new jv(kvVar.whjgU, kvVar.ezDzCv6, m1A8Hm7, i80Var);
        UI_c30 c30Var = new UI_c30(l10Var, jvVar);
        synchronized (q20Var) {
            q20Var.AAWjF6fH = c30Var;
        }
        pqVar.f6rOkeW(jvVar.BeCsUfuE());
    }

    public /* synthetic */ Graphics_VfGLH9F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
        this.LyrUgTu = obj;
    }

    public Graphics_VfGLH9F(Context context, String str, String str2) {
        this.ADIKda = 19;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.LyrUgTu = handlerThread;
        handlerThread.start();
        bu0 bu0Var = new bu0(context, handlerThread.getLooper(), this, this, 9200000);
        this.AAWjF6fH = bu0Var;
        this.yzolvGg = new LinkedBlockingQueue();
        bu0Var.yzolvGg();
    }

    public Graphics_VfGLH9F(Context context, UI_lt ltVar, UI_lt ltVar2, da0 da0Var) {
        this.ADIKda = 11;
        this.AAWjF6fH = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.ETXmI = ltVar;
        this.QVd7WzeM = ltVar2;
        this.LyrUgTu = null;
        this.yzolvGg = da0Var;
    }

    public Graphics_VfGLH9F(of5B0ly3q of5b0ly3q, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.ADIKda = 10;
        this.AAWjF6fH = of5b0ly3q;
        this.yzolvGg = hashMap2;
        this.LyrUgTu = hashMap3;
        this.ETXmI = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        of5b0ly3q.UgSSdblux(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.QVd7WzeM = jArr;
    }

    public Graphics_VfGLH9F(Map map) {
        this.ADIKda = 7;
        map.getClass();
        this.AAWjF6fH = new LinkedHashMap(map);
        this.QVd7WzeM = new LinkedHashMap();
        this.ETXmI = new LinkedHashMap();
        this.yzolvGg = new LinkedHashMap();
        this.LyrUgTu = new yodcED4m3(2, this);
    }

    public Graphics_VfGLH9F(Layout layout) {
        this.ADIKda = 2;
        this.AAWjF6fH = layout;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int rinpGNjq6 = FrFCZD.rinpGNjq6(((Layout) this.AAWjF6fH).getText(), '\n', i, false, 4);
            i = rinpGNjq6 < 0 ? ((Layout) this.AAWjF6fH).getText().length() : rinpGNjq6 + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < ((Layout) this.AAWjF6fH).getText().length());
        this.QVd7WzeM = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.ETXmI = arrayList2;
        this.yzolvGg = new boolean[((ArrayList) this.QVd7WzeM).size()];
        ((ArrayList) this.QVd7WzeM).size();
    }

    public /* synthetic */ Graphics_VfGLH9F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_VfGLH9F(Analytics_xAHeaZ xaheaz) {
        Boolean bool;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        this.ADIKda = 0;
        this.QVd7WzeM = new Object();
        this.ETXmI = new pvwaZB();
        this.yzolvGg = new pvwaZB();
        xaheaz.f6rOkeW();
        Context context = xaheaz.f6rOkeW;
        this.AAWjF6fH = xaheaz;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        Boolean valueOf = sharedPreferences.contains("firebase_crashlytics_collection_enabled") ? Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true)) : null;
        if (valueOf == null) {
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), Token.CATCH)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                bool = Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
                valueOf = bool != null ? null : Boolean.valueOf(Boolean.TRUE.equals(bool));
            }
            bool = null;
            if (bool != null) {
            }
        }
        this.LyrUgTu = valueOf;
        synchronized (this.QVd7WzeM) {
            try {
                if (LyrUgTu()) {
                    ((pvwaZB) this.ETXmI).ezDzCv6(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Graphics_VfGLH9F(Context context, umLoksz umloksz, MnYsno mnYsno, PoseTrack_YaAnWTbN yaAnWTbN, JSv6Iwf jSv6Iwf) {
        this.ADIKda = 5;
        umloksz.getClass();
        this.AAWjF6fH = context;
        this.QVd7WzeM = umloksz;
        this.ETXmI = mnYsno;
        this.yzolvGg = yaAnWTbN;
        this.LyrUgTu = jSv6Iwf;
    }

    public Graphics_VfGLH9F(dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, dLG4I dlg4i4, dLG4I dlg4i5) {
        this.ADIKda = 6;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        dlg4i4.getClass();
        dlg4i5.getClass();
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = dlg4i2;
        this.ETXmI = dlg4i3;
        this.yzolvGg = dlg4i4;
        this.LyrUgTu = dlg4i5;
    }
}
