package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public final class of5B0ly3q {
    public final of5B0ly3q AAWjF6fH;
    public final String ADIKda;
    public final HashMap ETXmI;
    public final String[] HFMOOd6dn;
    public final HashMap QVd7WzeM;
    public final VOwvWeb UgSSdblux;
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public final long l844Z;
    public final String pCMOplmOO;
    public final long ul9uLJUM;
    public final String whjgU;
    public ArrayList yzolvGg;

    public of5B0ly3q(String str, String str2, long j, long j2, VOwvWeb vOwvWeb, String[] strArr, String str3, String str4, of5B0ly3q of5b0ly3q) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ADIKda = str4;
        this.UgSSdblux = vOwvWeb;
        this.HFMOOd6dn = strArr;
        this.ezDzCv6 = str2 != null;
        this.ul9uLJUM = j;
        this.l844Z = j2;
        str3.getClass();
        this.pCMOplmOO = str3;
        this.AAWjF6fH = of5b0ly3q;
        this.QVd7WzeM = new HashMap();
        this.ETXmI = new HashMap();
    }

    public static SpannableStringBuilder ADIKda(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            Graphics_fy fyVar = new Graphics_fy();
            fyVar.f6rOkeW = new SpannableStringBuilder();
            fyVar.whjgU = null;
            treeMap.put(str, fyVar);
        }
        CharSequence charSequence = ((Graphics_fy) treeMap.get(str)).f6rOkeW;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public static of5B0ly3q f6rOkeW(String str) {
        return new of5B0ly3q(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static of5B0ly3q whjgU(String str, long j, long j2, VOwvWeb vOwvWeb, String[] strArr, String str2, String str3, of5B0ly3q of5b0ly3q) {
        return new of5B0ly3q(str, null, j, j2, vOwvWeb, strArr, str2, str3, of5b0ly3q);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AAWjF6fH(long j, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        int i;
        int i2;
        of5B0ly3q of5b0ly3q;
        int i3;
        int i4;
        int i5;
        VOwvWeb efpUr;
        int i6;
        Iterator it;
        float f;
        int i7;
        float f2;
        int Ads_i8;
        int UI_i9;
        Map map2 = map;
        if (ezDzCv6(j)) {
            String str2 = this.pCMOplmOO;
            int i10 = 1;
            String str3 = true != "".equals(str2) ? str2 : str;
            Iterator it2 = this.ETXmI.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.QVd7WzeM;
                int intValue = hashMap2.containsKey(str4) ? ((Integer) hashMap2.get(str4)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    Graphics_fy fyVar = (Graphics_fy) treeMap.get(str4);
                    fyVar.getClass();
                    DIQrVA dIQrVA = (DIQrVA) hashMap.get(str3);
                    dIQrVA.getClass();
                    int i11 = dIQrVA.AAWjF6fH;
                    VOwvWeb efpUr2 = PoseTrack_fr1.efpUr(this.UgSSdblux, this.HFMOOd6dn, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) fyVar.f6rOkeW;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        fyVar.f6rOkeW = spannableStringBuilder;
                        fyVar.whjgU = null;
                    }
                    if (efpUr2 == null) {
                        continue;
                    } else {
                        int i12 = efpUr2.pCMOplmOO;
                        if (((i12 == -1 && efpUr2.ADIKda == -1) ? -1 : (i12 == i10 ? i10 : 0) | (efpUr2.ADIKda == i10 ? 2 : 0)) != -1) {
                            int i13 = efpUr2.pCMOplmOO;
                            if (i13 == -1) {
                                if (efpUr2.ADIKda == -1) {
                                    UI_i9 = -1;
                                    i10 = 1;
                                    StyleSpan styleSpan = new StyleSpan(UI_i9);
                                    i = 33;
                                    spannableStringBuilder.setSpan(styleSpan, intValue, intValue2, 33);
                                } else {
                                    i10 = 1;
                                }
                            }
                            UI_i9 = (i13 == i10 ? i10 : 0) | (efpUr2.ADIKda == i10 ? 2 : 0);
                            StyleSpan styleSpan2 = new StyleSpan(UI_i9);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan2, intValue, intValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (efpUr2.UgSSdblux == i10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), intValue, intValue2, i);
                        }
                        if (efpUr2.HFMOOd6dn == i10) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), intValue, intValue2, i);
                        }
                        if (efpUr2.ezDzCv6) {
                            if (!efpUr2.ezDzCv6) {
                                Analytics_xd5R7wH.UgSSdblux("Font color has not been defined.");
                                return;
                            }
                            PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new ForegroundColorSpan(efpUr2.whjgU), intValue, intValue2);
                        }
                        if (efpUr2.l844Z) {
                            if (!efpUr2.l844Z) {
                                Analytics_xd5R7wH.UgSSdblux("Background color has not been defined.");
                                return;
                            }
                            PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new BackgroundColorSpan(efpUr2.ul9uLJUM), intValue, intValue2);
                        }
                        if (efpUr2.f6rOkeW != null) {
                            PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new TypefaceSpan(efpUr2.f6rOkeW), intValue, intValue2);
                        }
                        OD7J7uG5 oD7J7uG5 = efpUr2.qLct9R1Ik;
                        if (oD7J7uG5 != null) {
                            int i14 = oD7J7uG5.f6rOkeW;
                            if (i14 == -1) {
                                i2 = -1;
                                i14 = (i11 == 2 || i11 == 1) ? 3 : 1;
                                Ads_i8 = 1;
                            } else {
                                i2 = -1;
                                Ads_i8 = oD7J7uG5.whjgU;
                            }
                            int i15 = oD7J7uG5.ezDzCv6;
                            if (i15 == -2) {
                                i15 = 1;
                            }
                            PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new s10(i14, Ads_i8, i15), intValue, intValue2);
                        } else {
                            i2 = -1;
                        }
                        int i16 = efpUr2.yzolvGg;
                        if (i16 == 2) {
                            of5B0ly3q of5b0ly3q2 = this.AAWjF6fH;
                            while (true) {
                                if (of5b0ly3q2 == null) {
                                    of5b0ly3q2 = null;
                                    break;
                                }
                                VOwvWeb efpUr3 = PoseTrack_fr1.efpUr(of5b0ly3q2.UgSSdblux, of5b0ly3q2.HFMOOd6dn, map2);
                                if (efpUr3 != null && efpUr3.yzolvGg == 1) {
                                    break;
                                } else {
                                    of5b0ly3q2 = of5b0ly3q2.AAWjF6fH;
                                }
                            }
                            if (of5b0ly3q2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(of5b0ly3q2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        of5b0ly3q = null;
                                        break;
                                    }
                                    of5B0ly3q of5b0ly3q3 = (of5B0ly3q) arrayDeque.pop();
                                    VOwvWeb efpUr4 = PoseTrack_fr1.efpUr(of5b0ly3q3.UgSSdblux, of5b0ly3q3.HFMOOd6dn, map2);
                                    if (efpUr4 != null && efpUr4.yzolvGg == 3) {
                                        of5b0ly3q = of5b0ly3q3;
                                        break;
                                    }
                                    for (int l844Z = of5b0ly3q3.l844Z() - 1; l844Z >= 0; l844Z--) {
                                        arrayDeque.push(of5b0ly3q3.ul9uLJUM(l844Z));
                                    }
                                }
                                if (of5b0ly3q != null) {
                                    if (of5b0ly3q.l844Z() == 1) {
                                        i3 = 0;
                                        if (of5b0ly3q.ul9uLJUM(0).whjgU != null) {
                                            String str5 = of5b0ly3q.ul9uLJUM(0).whjgU;
                                            String str6 = to0.f6rOkeW;
                                            VOwvWeb efpUr5 = PoseTrack_fr1.efpUr(of5b0ly3q.UgSSdblux, of5b0ly3q.HFMOOd6dn, map2);
                                            if (efpUr5 != null) {
                                                i4 = efpUr5.LyrUgTu;
                                                i5 = i2;
                                            } else {
                                                i4 = i2;
                                                i5 = i4;
                                            }
                                            if (i4 == i5 && (efpUr = PoseTrack_fr1.efpUr(of5b0ly3q2.UgSSdblux, of5b0ly3q2.HFMOOd6dn, map2)) != null) {
                                                i4 = efpUr.LyrUgTu;
                                            }
                                            spannableStringBuilder.setSpan(new s00(str5, i4), intValue, intValue2, 33);
                                            if (efpUr2.VqSO4Lt == 1) {
                                                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new i00(), intValue, intValue2);
                                            }
                                            i6 = efpUr2.AAWjF6fH;
                                            float f3 = 100.0f;
                                            if (i6 != 1) {
                                                if (i6 == 2) {
                                                    it = it2;
                                                    f = 100.0f;
                                                    PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new RelativeSizeSpan(efpUr2.QVd7WzeM), intValue, intValue2);
                                                } else if (i6 != 3) {
                                                    it = it2;
                                                    f = 100.0f;
                                                } else {
                                                    float f4 = efpUr2.QVd7WzeM / 100.0f;
                                                    RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(intValue, intValue2, RelativeSizeSpan.class);
                                                    int length = relativeSizeSpanArr.length;
                                                    while (i3 < length) {
                                                        float f5 = f3;
                                                        RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i3];
                                                        Iterator it3 = it2;
                                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= intValue2) {
                                                            f4 = relativeSizeSpan.getSizeChange() * f4;
                                                        }
                                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == intValue2) {
                                                            f2 = f4;
                                                            if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                                spannableStringBuilder.removeSpan(relativeSizeSpan);
                                                            }
                                                        } else {
                                                            f2 = f4;
                                                        }
                                                        i3++;
                                                        f3 = f5;
                                                        it2 = it3;
                                                        f4 = f2;
                                                    }
                                                    it = it2;
                                                    f = f3;
                                                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f4), intValue, intValue2, 33);
                                                }
                                                i7 = 1;
                                            } else {
                                                it = it2;
                                                f = 100.0f;
                                                i7 = 1;
                                                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new AbsoluteSizeSpan((int) efpUr2.QVd7WzeM, true), intValue, intValue2);
                                            }
                                            if ("p".equals(this.f6rOkeW)) {
                                                float f6 = efpUr2.rj2oTU;
                                                if (f6 != Float.MAX_VALUE) {
                                                    fyVar.wZgCypW = (f6 * (-90.0f)) / f;
                                                }
                                                Layout.Alignment alignment = efpUr2.wZgCypW;
                                                if (alignment != null) {
                                                    fyVar.ezDzCv6 = alignment;
                                                }
                                                Layout.Alignment alignment2 = efpUr2.K9OlLG;
                                                if (alignment2 != null) {
                                                    fyVar.ul9uLJUM = alignment2;
                                                }
                                            }
                                            i10 = i7;
                                            it2 = it;
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    EffectDef_ZbzY8.UhKhm3qDn("Skipping rubyText node without exactly one text child.");
                                    if (efpUr2.VqSO4Lt == 1) {
                                    }
                                    i6 = efpUr2.AAWjF6fH;
                                    float f32 = 100.0f;
                                    if (i6 != 1) {
                                    }
                                    if ("p".equals(this.f6rOkeW)) {
                                    }
                                    i10 = i7;
                                    it2 = it;
                                }
                            }
                        } else if (i16 == 3 || i16 == 4) {
                            spannableStringBuilder.setSpan(new ArtucuF7w(), intValue, intValue2, 33);
                        }
                        i3 = 0;
                        if (efpUr2.VqSO4Lt == 1) {
                        }
                        i6 = efpUr2.AAWjF6fH;
                        float f322 = 100.0f;
                        if (i6 != 1) {
                        }
                        if ("p".equals(this.f6rOkeW)) {
                        }
                        i10 = i7;
                        it2 = it;
                    }
                }
            }
            int i17 = 0;
            while (i17 < l844Z()) {
                ul9uLJUM(i17).AAWjF6fH(j, map2, hashMap, str3, treeMap);
                i17++;
                map2 = map;
            }
        }
    }

    public final void HFMOOd6dn(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.pCMOplmOO;
        boolean equals = "".equals(str3);
        boolean ezDzCv6 = ezDzCv6(j);
        if (true != equals) {
            str = str3;
        }
        if (ezDzCv6 && "div".equals(this.f6rOkeW) && (str2 = this.ADIKda) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < l844Z(); i++) {
            ul9uLJUM(i).HFMOOd6dn(j, str, arrayList);
        }
    }

    public final void UgSSdblux(TreeSet treeSet, boolean Ads_z) {
        String str = this.f6rOkeW;
        boolean equals = "p".equals(str);
        if (Ads_z || equals || ("div".equals(str) && this.ADIKda != null)) {
            long j = this.ul9uLJUM;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.l844Z;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.yzolvGg != null) {
            for (int i = 0; i < this.yzolvGg.size(); i++) {
                of5B0ly3q of5b0ly3q = (of5B0ly3q) this.yzolvGg.get(i);
                boolean z2 = true;
                if (!Ads_z && !equals) {
                    z2 = false;
                }
                of5b0ly3q.UgSSdblux(treeSet, z2);
            }
        }
    }

    public final boolean ezDzCv6(long j) {
        long j2 = this.ul9uLJUM;
        long j3 = this.l844Z;
        if (j2 == -9223372036854775807L) {
            if (j3 == -9223372036854775807L) {
                return true;
            }
            j2 = -9223372036854775807L;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final int l844Z() {
        ArrayList arrayList = this.yzolvGg;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void pCMOplmOO(long j, boolean Ads_z, String str, TreeMap treeMap) {
        long j2;
        boolean z2;
        HashMap hashMap = this.QVd7WzeM;
        hashMap.clear();
        HashMap hashMap2 = this.ETXmI;
        hashMap2.clear();
        String str2 = this.f6rOkeW;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.pCMOplmOO;
        String str4 = true != "".equals(str3) ? str3 : str;
        if (this.ezDzCv6 && Ads_z) {
            SpannableStringBuilder ADIKda = ADIKda(str4, treeMap);
            String str5 = this.whjgU;
            str5.getClass();
            ADIKda.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && Ads_z) {
            ADIKda(str4, treeMap).append('\n');
            return;
        }
        if (ezDzCv6(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((Graphics_fy) entry.getValue()).f6rOkeW;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str2);
            for (int i = 0; i < l844Z(); i++) {
                of5B0ly3q ul9uLJUM = ul9uLJUM(i);
                if (Ads_z || equals) {
                    j2 = j;
                    z2 = true;
                } else {
                    j2 = j;
                    z2 = false;
                }
                ul9uLJUM.pCMOplmOO(j2, z2, str4, treeMap);
            }
            if (equals) {
                SpannableStringBuilder ADIKda2 = ADIKda(str4, treeMap);
                int length = ADIKda2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (ADIKda2.charAt(length) == ' ');
                if (length >= 0 && ADIKda2.charAt(length) != '\n') {
                    ADIKda2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((Graphics_fy) entry2.getValue()).f6rOkeW;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }

    public final of5B0ly3q ul9uLJUM(int i) {
        ArrayList arrayList = this.yzolvGg;
        if (arrayList != null) {
            return (of5B0ly3q) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }
}
