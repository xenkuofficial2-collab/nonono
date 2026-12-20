package defpackage;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class tfQrfllm9 implements kSKZv7 {
    public final k9aSAXlAz AAWjF6fH;
    public final String ADIKda;
    public final List ETXmI;
    public final CharSequence K9OlLG;
    public final RIs4oPKOG LyrUgTu;
    public final List QVd7WzeM;
    public final T61qn4Pe VqSO4Lt;
    public GLRender_lv1 qLct9R1Ik;
    public final int rGxYDgGQl;
    public final boolean rj2oTU;
    public final fyXc9 wZgCypW;
    public final Cx6aSDZpW yzolvGg;

    /* JADX WARN: Code restructure failed: missing block: B:107:0x038c, code lost:
    
        if ((UI_r6.whjgU.ezDzCv6 & 1095216660480L) != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0099, code lost:
    
        if (r8 == 1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0837 A[LOOP:6: B:275:0x0835->B:276:0x0837, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0348  */
    /* JADX WARN: Type inference failed for: r9v24, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tfQrfllm9(String str, k9aSAXlAz k9asaxlaz, List list, List list2, Cx6aSDZpW cx6aSDZpW, RIs4oPKOG rIs4oPKOG) {
        Locale locale;
        int i;
        int i2;
        int size;
        int i3;
        Object obj;
        ZSYDwg6 zSYDwg6;
        guTeYB guteyb;
        String str2;
        A92Mc a92Mc;
        ecOudK ecoudk;
        long j;
        long whjgU;
        lCFmWy0v lcfmwy0v;
        QgHYEH whjgU2;
        Typeface typeface;
        lgwbZ1J lgwbz1j;
        String str3;
        float textSize;
        RIs4oPKOG rIs4oPKOG2;
        boolean Ads_z;
        CharSequence charSequence;
        lgwbZ1J lgwbz1j2;
        DkCIqBJM dkCIqBJM;
        long j2;
        ibdCmCv ibdcmcv;
        float wZgCypW;
        int i4;
        pouJZwH poujzwh;
        DkCIqBJM dkCIqBJM2;
        ArrayList arrayList;
        int size2;
        int i5;
        ArrayList arrayList2;
        lgwbZ1J lgwbz1j3;
        int i6;
        int size3;
        int i7;
        boolean z2;
        List list3;
        pouJZwH poujzwh2;
        int size4;
        int Ads_i8;
        List list4;
        int UI_i9;
        int i10;
        RIs4oPKOG rIs4oPKOG3;
        DkCIqBJM dkCIqBJM3;
        boolean z3;
        int i11;
        int i12;
        BWQl4C bWQl4C;
        this.ADIKda = str;
        this.AAWjF6fH = k9asaxlaz;
        this.QVd7WzeM = list;
        this.ETXmI = list2;
        this.yzolvGg = cx6aSDZpW;
        this.LyrUgTu = rIs4oPKOG;
        float f6rOkeW = rIs4oPKOG.f6rOkeW();
        fyXc9 fyxc9 = new fyXc9(1);
        ((TextPaint) fyxc9).density = f6rOkeW;
        fyxc9.whjgU = YTBtfvRE4.whjgU;
        fyxc9.ezDzCv6 = 3;
        fyxc9.ul9uLJUM = PjpjxCns.ul9uLJUM;
        this.wZgCypW = fyxc9;
        ibdCmCv ibdcmcv2 = k9asaxlaz.ezDzCv6;
        lgwbZ1J lgwbz1j4 = k9asaxlaz.f6rOkeW;
        DkCIqBJM dkCIqBJM4 = k9asaxlaz.whjgU;
        Ads_rg0 rg0Var = gwaE8Jhc2.f6rOkeW;
        Ads_rg0 rg0Var2 = gwaE8Jhc2.f6rOkeW;
        de0C1i de0c1i = (de0C1i) rg0Var2.AAWjF6fH;
        if (de0c1i == null) {
            if (nJkLoz.ul9uLJUM()) {
                de0c1i = rg0Var2.K9OlLG();
                rg0Var2.AAWjF6fH = de0c1i;
            } else {
                de0c1i = EffectDef_ZbzY8.whjgU;
            }
        }
        this.rj2oTU = ((Boolean) de0c1i.getValue()).booleanValue();
        int i13 = dkCIqBJM4.whjgU;
        A92Mc a92Mc2 = lgwbz1j4.QVd7WzeM;
        int i14 = 0;
        if (i13 != 4) {
            if (i13 != 5) {
                if (i13 == 1) {
                    i = 0;
                } else if (i13 == 2) {
                    i = 1;
                } else {
                    if (i13 != 3 && i13 != Integer.MIN_VALUE) {
                        Analytics_xd5R7wH.UgSSdblux("Invalid TextDirection.");
                        throw null;
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((a92Mc2 == null || (locale = ((eW4MH2i) a92Mc2.ADIKda.get(0)).f6rOkeW) == null) ? Locale.getDefault() : locale);
                    if (layoutDirectionFromLocale != 0) {
                    }
                }
                this.rGxYDgGQl = i;
                Fgl18Jj fgl18Jj = new Fgl18Jj(i14, this);
                IKoo6KNxJ iKoo6KNxJ = dkCIqBJM4.ADIKda;
                iKoo6KNxJ = iKoo6KNxJ == null ? IKoo6KNxJ.ezDzCv6 : iKoo6KNxJ;
                fyxc9.setFlags(iKoo6KNxJ.whjgU ? fyxc9.getFlags() | Token.CATCH : fyxc9.getFlags() & (-129));
                i2 = iKoo6KNxJ.f6rOkeW;
                if (i2 == 1) {
                    fyxc9.setFlags(fyxc9.getFlags() | 64);
                    fyxc9.setHinting(0);
                } else if (i2 == 2) {
                    fyxc9.getFlags();
                    fyxc9.setHinting(1);
                } else if (i2 == 3) {
                    fyxc9.getFlags();
                    fyxc9.setHinting(0);
                } else {
                    fyxc9.getFlags();
                }
                size = list.size();
                i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    if (((EMVySC3) obj).f6rOkeW instanceof lgwbZ1J) {
                        break;
                    } else {
                        i3++;
                    }
                }
                boolean Ads_z4 = obj != null;
                long j3 = lgwbz1j4.whjgU;
                zSYDwg6 = lgwbz1j4.ezDzCv6;
                guteyb = lgwbz1j4.ul9uLJUM;
                str2 = lgwbz1j4.HFMOOd6dn;
                a92Mc = lgwbz1j4.QVd7WzeM;
                IqrNW8 iqrNW8 = lgwbz1j4.f6rOkeW;
                ecoudk = lgwbz1j4.AAWjF6fH;
                j = lgwbz1j4.pCMOplmOO;
                whjgU = zqRE0.whjgU(j3);
                boolean z5 = Ads_z4;
                if (w7oyHK.f6rOkeW(whjgU, 4294967296L)) {
                    fyxc9.setTextSize(rIs4oPKOG.RB9Whqf(j3));
                } else if (w7oyHK.f6rOkeW(whjgU, 8589934592L)) {
                    fyxc9.setTextSize(zqRE0.ezDzCv6(j3) * fyxc9.getTextSize());
                }
                lcfmwy0v = lgwbz1j4.UgSSdblux;
                if (lcfmwy0v == null || guteyb != null || zSYDwg6 != null) {
                    ZSYDwg6 zSYDwg62 = zSYDwg6 == null ? ZSYDwg6.yzolvGg : zSYDwg6;
                    int i15 = guteyb != null ? guteyb.f6rOkeW : 0;
                    WBBd5wyS wBBd5wyS = lgwbz1j4.l844Z;
                    int i16 = wBBd5wyS != null ? wBBd5wyS.f6rOkeW : 65535;
                    tfQrfllm9 tfqrfllm9 = (tfQrfllm9) fgl18Jj.AAWjF6fH;
                    whjgU2 = ((YrPbMf) tfqrfllm9.yzolvGg).whjgU(lcfmwy0v, zSYDwg62, i15, i16);
                    if (whjgU2 instanceof dJL20v) {
                        Object obj2 = ((dJL20v) whjgU2).ADIKda;
                        obj2.getClass();
                        typeface = (Typeface) obj2;
                    } else {
                        GLRender_lv1 lv1Var = new GLRender_lv1(whjgU2, tfqrfllm9.qLct9R1Ik);
                        tfqrfllm9.qLct9R1Ik = lv1Var;
                        Object obj3 = lv1Var.ETXmI;
                        obj3.getClass();
                        typeface = (Typeface) obj3;
                    }
                    fyxc9.setTypeface(typeface);
                }
                if (a92Mc != null) {
                    A92Mc a92Mc3 = A92Mc.QVd7WzeM;
                    if (!a92Mc.equals(TQCDR.f6rOkeW.qLct9R1Ik())) {
                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(a92Mc, 10));
                        Iterator it = a92Mc.ADIKda.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((eW4MH2i) it.next()).f6rOkeW);
                        }
                        Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
                        fyxc9.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
                    }
                }
                if (str2 != null && !str2.equals("")) {
                    fyxc9.setFontFeatureSettings(str2);
                }
                if (ecoudk != null && !ecoudk.equals(ecOudK.ezDzCv6)) {
                    fyxc9.setTextScaleX(fyxc9.getTextScaleX() * ecoudk.f6rOkeW);
                    fyxc9.setTextSkewX(fyxc9.getTextSkewX() + ecoudk.whjgU);
                }
                fyxc9.ul9uLJUM(iqrNW8.f6rOkeW());
                fyxc9.ezDzCv6(iqrNW8.whjgU(), 9205357640488583168L, iqrNW8.UgSSdblux());
                fyxc9.UgSSdblux(lgwbz1j4.LyrUgTu);
                fyxc9.HFMOOd6dn(lgwbz1j4.yzolvGg);
                fyxc9.l844Z(lgwbz1j4.K9OlLG);
                if (!w7oyHK.f6rOkeW(zqRE0.whjgU(j), 4294967296L) && zqRE0.ezDzCv6(j) != TimelineKeyframeEngine.ezDzCv6) {
                    float textScaleX = fyxc9.getTextScaleX() * fyxc9.getTextSize();
                    float RB9Whqf = rIs4oPKOG.RB9Whqf(j);
                    if (textScaleX != TimelineKeyframeEngine.ezDzCv6) {
                        fyxc9.setLetterSpacing(RB9Whqf / textScaleX);
                    }
                } else if (w7oyHK.f6rOkeW(zqRE0.whjgU(j), 8589934592L)) {
                    fyxc9.setLetterSpacing(zqRE0.ezDzCv6(j));
                }
                long j4 = lgwbz1j4.ETXmI;
                eCyatNGFH ecyatngfh = lgwbz1j4.ADIKda;
                boolean z6 = (z5 || !w7oyHK.f6rOkeW(zqRE0.whjgU(j), 4294967296L) || zqRE0.ezDzCv6(j) == TimelineKeyframeEngine.ezDzCv6) ? false : true;
                long j5 = FLGa5.yzolvGg;
                boolean z7 = FLGa5.ul9uLJUM(j4, j5) && !FLGa5.ul9uLJUM(j4, FLGa5.ETXmI);
                boolean z8 = ecyatngfh == null && Float.compare(ecyatngfh.f6rOkeW, TimelineKeyframeEngine.ezDzCv6) != 0;
                lgwbz1j = (!z6 || z7 || z8) ? new lgwbZ1J(0L, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, z6 ? j : zqRE0.ezDzCv6, z8 ? ecyatngfh : null, (ecOudK) null, (A92Mc) null, z7 ? j4 : j5, (YTBtfvRE4) null, (PjpjxCns) null, 63103) : null;
                List list5 = this.QVd7WzeM;
                if (lgwbz1j != null) {
                    int size5 = list5.size() + 1;
                    ArrayList arrayList4 = new ArrayList(size5);
                    int i17 = 0;
                    while (i17 < size5) {
                        arrayList4.add(i17 == 0 ? new EMVySC3(lgwbz1j, 0, this.ADIKda.length()) : (EMVySC3) this.QVd7WzeM.get(i17 - 1));
                        i17++;
                    }
                    list5 = arrayList4;
                }
                str3 = this.ADIKda;
                textSize = this.wZgCypW.getTextSize();
                k9aSAXlAz k9asaxlaz2 = this.AAWjF6fH;
                List list6 = this.ETXmI;
                rIs4oPKOG2 = this.LyrUgTu;
                Ads_z = this.rj2oTU;
                sNKrJYn5 snkrjyn5 = dI44fOT.f6rOkeW;
                if (Ads_z || !nJkLoz.ul9uLJUM()) {
                    charSequence = str3;
                } else {
                    ibdCmCv ibdcmcv3 = k9asaxlaz2.ezDzCv6;
                    if (ibdcmcv3 != null) {
                        BWQl4C bWQl4C2 = ibdcmcv3.whjgU;
                    }
                    CharSequence HFMOOd6dn = nJkLoz.f6rOkeW().HFMOOd6dn(str3, 0, str3.length(), 0);
                    HFMOOd6dn.getClass();
                    charSequence = HFMOOd6dn;
                }
                CharSequence charSequence2 = (list5.isEmpty() && list6.isEmpty() && EffectDef_kpF3wsvz.efpUr(k9asaxlaz2.whjgU.ul9uLJUM, pouJZwH.ezDzCv6)) ? charSequence : charSequence2;
                SpannableString spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                lgwbz1j2 = k9asaxlaz2.f6rOkeW;
                dkCIqBJM = k9asaxlaz2.whjgU;
                if (EffectDef_kpF3wsvz.efpUr(lgwbz1j2.yzolvGg, YTBtfvRE4.ezDzCv6)) {
                    j2 = 0;
                    spannableString.setSpan(dI44fOT.f6rOkeW, 0, str3.length(), 33);
                } else {
                    j2 = 0;
                }
                ibdcmcv = k9asaxlaz2.ezDzCv6;
                if (((ibdcmcv != null || (bWQl4C = ibdcmcv.whjgU) == null) ? false : bWQl4C.f6rOkeW) || dkCIqBJM.UgSSdblux != null) {
                    ldNGI9Q ldngi9q = dkCIqBJM.UgSSdblux;
                    ldngi9q = ldngi9q == null ? ldNGI9Q.ezDzCv6 : ldngi9q;
                    wZgCypW = PoseTrack_WFQv2VwP.wZgCypW(dkCIqBJM.ezDzCv6, textSize, rIs4oPKOG2);
                    if (!Float.isNaN(wZgCypW)) {
                        int length = (spannableString.length() == 0 || FrFCZD.WfEYtijf(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                        int i18 = ldngi9q.whjgU;
                        i4 = 0;
                        spannableString.setSpan(new gjR2W8YIO(wZgCypW, length, (i18 & 1) > 0, (i18 & 16) > 0, ldngi9q.f6rOkeW, false), 0, spannableString.length(), 33);
                        poujzwh = dkCIqBJM.ul9uLJUM;
                        if (poujzwh == null) {
                            int i19 = i4;
                            long j6 = poujzwh.f6rOkeW;
                            long j7 = poujzwh.whjgU;
                            if ((zqRE0.f6rOkeW(j6, EffectDef_swMCD5Wa.kYyJL6z(i19)) && zqRE0.f6rOkeW(j7, EffectDef_swMCD5Wa.kYyJL6z(i19))) || (j6 & 1095216660480L) == j2 || (j7 & 1095216660480L) == j2) {
                                dkCIqBJM2 = dkCIqBJM;
                            } else {
                                long whjgU3 = zqRE0.whjgU(j6);
                                dkCIqBJM2 = dkCIqBJM;
                                float RB9Whqf2 = w7oyHK.f6rOkeW(whjgU3, 4294967296L) ? rIs4oPKOG2.RB9Whqf(j6) : w7oyHK.f6rOkeW(whjgU3, 8589934592L) ? zqRE0.ezDzCv6(j6) * textSize : 0.0f;
                                long whjgU4 = zqRE0.whjgU(j7);
                                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(RB9Whqf2), (int) Math.ceil(w7oyHK.f6rOkeW(whjgU4, 4294967296L) ? rIs4oPKOG2.RB9Whqf(j7) : w7oyHK.f6rOkeW(whjgU4, 8589934592L) ? zqRE0.ezDzCv6(j7) * textSize : 0.0f)), 0, spannableString.length(), 33);
                            }
                        } else {
                            dkCIqBJM2 = dkCIqBJM;
                        }
                        arrayList = new ArrayList(list5.size());
                        size2 = list5.size();
                        for (i5 = 0; i5 < size2; i5++) {
                            EMVySC3 eMVySC3 = (EMVySC3) list5.get(i5);
                            Object obj4 = eMVySC3.f6rOkeW;
                            if (obj4 instanceof lgwbZ1J) {
                                lgwbZ1J lgwbz1j5 = (lgwbZ1J) obj4;
                                if (lgwbz1j5.UgSSdblux != null || lgwbz1j5.ul9uLJUM != null || lgwbz1j5.ezDzCv6 != null || ((lgwbZ1J) obj4).l844Z != null) {
                                    arrayList.add(eMVySC3);
                                }
                            }
                        }
                        lgwbZ1J lgwbz1j6 = k9asaxlaz2.f6rOkeW;
                        lCFmWy0v lcfmwy0v2 = lgwbz1j6.UgSSdblux;
                        lgwbZ1J lgwbz1j7 = (lcfmwy0v2 != null && lgwbz1j6.ul9uLJUM == null && lgwbz1j6.ezDzCv6 == null && lgwbz1j6.l844Z == null) ? null : new lgwbZ1J(0L, 0L, lgwbz1j6.ezDzCv6, lgwbz1j6.ul9uLJUM, lgwbz1j6.l844Z, lcfmwy0v2, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65475);
                        PoseTrack_VBxM8JI vBxM8JI = new PoseTrack_VBxM8JI(spannableString, 19, fgl18Jj);
                        if (arrayList.size() <= 1) {
                            int size6 = arrayList.size();
                            int i20 = size6 * 2;
                            int[] iArr = new int[i20];
                            int size7 = arrayList.size();
                            for (int DataModel_i21 = 0; DataModel_i21 < size7; DataModel_i21++) {
                                EMVySC3 eMVySC32 = (EMVySC3) arrayList.get(DataModel_i21);
                                iArr[DataModel_i21] = eMVySC32.whjgU;
                                iArr[DataModel_i21 + size6] = eMVySC32.ezDzCv6;
                            }
                            if (i20 > 1) {
                                Arrays.sort(iArr);
                            }
                            if (i20 == 0) {
                                MLInfer_w0AmcI.rGxYDgGQl("Array Net_is empty.");
                                throw null;
                            }
                            int i22 = iArr[0];
                            int i23 = 0;
                            while (i23 < i20) {
                                int i24 = iArr[i23];
                                if (i24 == i22) {
                                    arrayList2 = arrayList;
                                    lgwbz1j3 = lgwbz1j7;
                                    i6 = i23;
                                } else {
                                    int size8 = arrayList.size();
                                    lgwbZ1J lgwbz1j8 = lgwbz1j7;
                                    int i25 = 0;
                                    while (i25 < size8) {
                                        ArrayList arrayList5 = arrayList;
                                        EMVySC3 eMVySC33 = (EMVySC3) arrayList.get(i25);
                                        lgwbZ1J lgwbz1j9 = lgwbz1j7;
                                        int i26 = eMVySC33.whjgU;
                                        int i27 = i23;
                                        int i28 = eMVySC33.ezDzCv6;
                                        if (i26 != i28 && xzP9E.whjgU(i22, i24, i26, i28)) {
                                            lgwbZ1J lgwbz1j10 = (lgwbZ1J) eMVySC33.f6rOkeW;
                                            lgwbz1j8 = lgwbz1j8 != null ? lgwbz1j8.ezDzCv6(lgwbz1j10) : lgwbz1j10;
                                        }
                                        i25++;
                                        arrayList = arrayList5;
                                        lgwbz1j7 = lgwbz1j9;
                                        i23 = i27;
                                    }
                                    arrayList2 = arrayList;
                                    lgwbz1j3 = lgwbz1j7;
                                    i6 = i23;
                                    if (lgwbz1j8 != null) {
                                        vBxM8JI.whjgU(lgwbz1j8, Integer.valueOf(i22), Integer.valueOf(i24));
                                    }
                                    i22 = i24;
                                }
                                i23 = i6 + 1;
                                arrayList = arrayList2;
                                lgwbz1j7 = lgwbz1j3;
                            }
                        } else if (!arrayList.isEmpty()) {
                            lgwbZ1J lgwbz1j11 = (lgwbZ1J) ((EMVySC3) arrayList.get(0)).f6rOkeW;
                            vBxM8JI.whjgU(lgwbz1j7 != null ? lgwbz1j7.ezDzCv6(lgwbz1j11) : lgwbz1j11, Integer.valueOf(((EMVySC3) arrayList.get(0)).whjgU), Integer.valueOf(((EMVySC3) arrayList.get(0)).ezDzCv6));
                        }
                        size3 = list5.size();
                        i7 = 0;
                        z2 = false;
                        while (i7 < size3) {
                            EMVySC3 eMVySC34 = (EMVySC3) list5.get(i7);
                            Object obj5 = eMVySC34.f6rOkeW;
                            if (obj5 instanceof lgwbZ1J) {
                                int i29 = eMVySC34.whjgU;
                                int i30 = eMVySC34.ezDzCv6;
                                if (i29 >= 0 && i29 < spannableString.length() && i30 > i29 && i30 <= spannableString.length()) {
                                    lgwbZ1J lgwbz1j12 = (lgwbZ1J) obj5;
                                    long j8 = lgwbz1j12.pCMOplmOO;
                                    eCyatNGFH ecyatngfh2 = lgwbz1j12.ADIKda;
                                    IqrNW8 iqrNW82 = lgwbz1j12.f6rOkeW;
                                    if (ecyatngfh2 != null) {
                                        UI_i9 = size3;
                                        spannableString.setSpan(new tVdvgLlq(ecyatngfh2.f6rOkeW, 0), i29, i30, 33);
                                    } else {
                                        UI_i9 = size3;
                                    }
                                    int i31 = i7;
                                    PoseTrack_WFQv2VwP.rj2oTU(spannableString, iqrNW82.f6rOkeW(), i29, i30);
                                    GzURhGOF whjgU5 = iqrNW82.whjgU();
                                    float UgSSdblux = iqrNW82.UgSSdblux();
                                    if (whjgU5 != null) {
                                        if (whjgU5 instanceof T6lqm57d) {
                                            PoseTrack_WFQv2VwP.rj2oTU(spannableString, ((T6lqm57d) whjgU5).f6rOkeW, i29, i30);
                                        } else {
                                            spannableString.setSpan(new LvvU5ceul((CXmlrGfgV) whjgU5, UgSSdblux), i29, i30, 33);
                                        }
                                    }
                                    YTBtfvRE4 yTBtfvRE4 = lgwbz1j12.yzolvGg;
                                    if (yTBtfvRE4 != null) {
                                        int i32 = yTBtfvRE4.f6rOkeW;
                                        M7UyO m7UyO = new M7UyO((i32 | 1) == i32, (i32 | 2) == i32);
                                        i11 = 33;
                                        spannableString.setSpan(m7UyO, i29, i30, 33);
                                    } else {
                                        i11 = 33;
                                    }
                                    int i33 = i11;
                                    dkCIqBJM3 = dkCIqBJM2;
                                    PoseTrack_WFQv2VwP.rGxYDgGQl(spannableString, lgwbz1j12.whjgU, rIs4oPKOG2, i29, i30);
                                    String str4 = lgwbz1j12.HFMOOd6dn;
                                    if (str4 != null) {
                                        spannableString.setSpan(new G6XPct(0, str4), i29, i30, i33);
                                    }
                                    ecOudK ecoudk2 = lgwbz1j12.AAWjF6fH;
                                    if (ecoudk2 != null) {
                                        spannableString.setSpan(new ScaleXSpan(ecoudk2.f6rOkeW), i29, i30, i33);
                                        spannableString.setSpan(new tVdvgLlq(ecoudk2.whjgU, 1), i29, i30, i33);
                                    }
                                    PoseTrack_WFQv2VwP.O6GpiiET(spannableString, lgwbz1j12.QVd7WzeM, i29, i30);
                                    rIs4oPKOG3 = rIs4oPKOG2;
                                    long j9 = lgwbz1j12.ETXmI;
                                    if (j9 != 16) {
                                        spannableString.setSpan(new BackgroundColorSpan(Timeline_an1.nRQYckxJL(j9)), i29, i30, i33);
                                    }
                                    PjpjxCns pjpjxCns = lgwbz1j12.LyrUgTu;
                                    if (pjpjxCns != null) {
                                        long j10 = pjpjxCns.whjgU;
                                        z3 = z2;
                                        i10 = i31;
                                        int nRQYckxJL = Timeline_an1.nRQYckxJL(pjpjxCns.f6rOkeW);
                                        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                                        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                                        float f = pjpjxCns.ezDzCv6;
                                        bgDaS2PkG bgdas2pkg = new bgDaS2PkG(intBitsToFloat, intBitsToFloat2, f == TimelineKeyframeEngine.ezDzCv6 ? Float.MIN_VALUE : f, nRQYckxJL);
                                        i12 = 33;
                                        spannableString.setSpan(bgdas2pkg, i29, i30, 33);
                                    } else {
                                        z3 = z2;
                                        i10 = i31;
                                        i12 = i33;
                                    }
                                    AE05qdu aE05qdu = lgwbz1j12.K9OlLG;
                                    if (aE05qdu != null) {
                                        spannableString.setSpan(new c90CMv(aE05qdu), i29, i30, i12);
                                    }
                                    if (w7oyHK.f6rOkeW(zqRE0.whjgU(j8), 4294967296L) || w7oyHK.f6rOkeW(zqRE0.whjgU(j8), 8589934592L)) {
                                        z2 = true;
                                        i7 = i10 + 1;
                                        dkCIqBJM2 = dkCIqBJM3;
                                        rIs4oPKOG2 = rIs4oPKOG3;
                                        size3 = UI_i9;
                                    }
                                    z2 = z3;
                                    i7 = i10 + 1;
                                    dkCIqBJM2 = dkCIqBJM3;
                                    rIs4oPKOG2 = rIs4oPKOG3;
                                    size3 = UI_i9;
                                }
                            }
                            UI_i9 = size3;
                            i10 = i7;
                            rIs4oPKOG3 = rIs4oPKOG2;
                            dkCIqBJM3 = dkCIqBJM2;
                            z3 = z2;
                            z2 = z3;
                            i7 = i10 + 1;
                            dkCIqBJM2 = dkCIqBJM3;
                            rIs4oPKOG2 = rIs4oPKOG3;
                            size3 = UI_i9;
                        }
                        DkCIqBJM dkCIqBJM5 = dkCIqBJM2;
                        RIs4oPKOG rIs4oPKOG4 = rIs4oPKOG2;
                        if (z2) {
                            int size9 = list5.size();
                            int i34 = 0;
                            while (i34 < size9) {
                                EMVySC3 eMVySC35 = (EMVySC3) list5.get(i34);
                                RYQ8BWqUO rYQ8BWqUO = (RYQ8BWqUO) eMVySC35.f6rOkeW;
                                if (rYQ8BWqUO instanceof lgwbZ1J) {
                                    int i35 = eMVySC35.whjgU;
                                    int i36 = eMVySC35.ezDzCv6;
                                    if (i35 >= 0 && i35 < spannableString.length() && i36 > i35 && i36 <= spannableString.length()) {
                                        long j11 = ((lgwbZ1J) rYQ8BWqUO).pCMOplmOO;
                                        long whjgU6 = zqRE0.whjgU(j11);
                                        list4 = list6;
                                        Object xsdhcecvk = w7oyHK.f6rOkeW(whjgU6, 4294967296L) ? new xSDHCEcvk(rIs4oPKOG4.RB9Whqf(j11)) : w7oyHK.f6rOkeW(whjgU6, 8589934592L) ? new XdRughnB0(zqRE0.ezDzCv6(j11)) : null;
                                        if (xsdhcecvk != null) {
                                            spannableString.setSpan(xsdhcecvk, i35, i36, 33);
                                        }
                                        i34++;
                                        list6 = list4;
                                    }
                                }
                                list4 = list6;
                                i34++;
                                list6 = list4;
                            }
                        }
                        list3 = list6;
                        poujzwh2 = dkCIqBJM5.ul9uLJUM;
                        if (poujzwh2 != null) {
                            long j12 = poujzwh2.f6rOkeW;
                            long whjgU7 = zqRE0.whjgU(j12);
                            if (w7oyHK.f6rOkeW(whjgU7, 4294967296L)) {
                                rIs4oPKOG4.RB9Whqf(j12);
                            } else if (w7oyHK.f6rOkeW(whjgU7, 8589934592L)) {
                                zqRE0.ezDzCv6(j12);
                            }
                        }
                        size4 = list5.size();
                        for (Ads_i8 = 0; Ads_i8 < size4; Ads_i8++) {
                            Object obj6 = ((EMVySC3) list5.get(Ads_i8)).f6rOkeW;
                        }
                        charSequence2 = spannableString;
                        if (list3.size() > 0) {
                            EMVySC3 eMVySC36 = (EMVySC3) list3.get(0);
                            if (eMVySC36.f6rOkeW != null) {
                                Analytics_hLre3N.K9OlLG();
                                throw null;
                            }
                            for (Object obj7 : spannableString.getSpans(eMVySC36.whjgU, eMVySC36.ezDzCv6, Graphics_eneUEb2z9.class)) {
                                spannableString.removeSpan((Graphics_eneUEb2z9) obj7);
                            }
                            throw null;
                        }
                        this.K9OlLG = charSequence2;
                        this.VqSO4Lt = new T61qn4Pe(charSequence2, this.wZgCypW, this.rGxYDgGQl);
                    }
                } else {
                    float wZgCypW2 = PoseTrack_WFQv2VwP.wZgCypW(dkCIqBJM.ezDzCv6, textSize, rIs4oPKOG2);
                    if (!Float.isNaN(wZgCypW2)) {
                        spannableString.setSpan(new Lfr0T3V(wZgCypW2), 0, spannableString.length(), 33);
                    }
                }
                i4 = 0;
                poujzwh = dkCIqBJM.ul9uLJUM;
                if (poujzwh == null) {
                }
                arrayList = new ArrayList(list5.size());
                size2 = list5.size();
                while (i5 < size2) {
                }
                lgwbZ1J lgwbz1j62 = k9asaxlaz2.f6rOkeW;
                lCFmWy0v lcfmwy0v22 = lgwbz1j62.UgSSdblux;
                if (lcfmwy0v22 != null) {
                }
                PoseTrack_VBxM8JI vBxM8JI2 = new PoseTrack_VBxM8JI(spannableString, 19, fgl18Jj);
                if (arrayList.size() <= 1) {
                }
                size3 = list5.size();
                i7 = 0;
                z2 = false;
                while (i7 < size3) {
                }
                DkCIqBJM dkCIqBJM52 = dkCIqBJM2;
                RIs4oPKOG rIs4oPKOG42 = rIs4oPKOG2;
                if (z2) {
                }
                list3 = list6;
                poujzwh2 = dkCIqBJM52.ul9uLJUM;
                if (poujzwh2 != null) {
                }
                size4 = list5.size();
                while (Ads_i8 < size4) {
                }
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                }
                this.K9OlLG = charSequence2;
                this.VqSO4Lt = new T61qn4Pe(charSequence2, this.wZgCypW, this.rGxYDgGQl);
            }
            i = 3;
            this.rGxYDgGQl = i;
            Fgl18Jj fgl18Jj2 = new Fgl18Jj(i14, this);
            IKoo6KNxJ iKoo6KNxJ2 = dkCIqBJM4.ADIKda;
            if (iKoo6KNxJ2 == null) {
            }
            fyxc9.setFlags(iKoo6KNxJ2.whjgU ? fyxc9.getFlags() | Token.CATCH : fyxc9.getFlags() & (-129));
            i2 = iKoo6KNxJ2.f6rOkeW;
            if (i2 == 1) {
            }
            size = list.size();
            i3 = 0;
            while (true) {
                if (i3 >= size) {
                }
                i3++;
            }
            if (obj != null) {
            }
            long j32 = lgwbz1j4.whjgU;
            zSYDwg6 = lgwbz1j4.ezDzCv6;
            guteyb = lgwbz1j4.ul9uLJUM;
            str2 = lgwbz1j4.HFMOOd6dn;
            a92Mc = lgwbz1j4.QVd7WzeM;
            IqrNW8 iqrNW83 = lgwbz1j4.f6rOkeW;
            ecoudk = lgwbz1j4.AAWjF6fH;
            j = lgwbz1j4.pCMOplmOO;
            whjgU = zqRE0.whjgU(j32);
            boolean z52 = Ads_z4;
            if (w7oyHK.f6rOkeW(whjgU, 4294967296L)) {
            }
            lcfmwy0v = lgwbz1j4.UgSSdblux;
            if (lcfmwy0v == null) {
            }
            if (zSYDwg6 == null) {
            }
            if (guteyb != null) {
            }
            WBBd5wyS wBBd5wyS2 = lgwbz1j4.l844Z;
            if (wBBd5wyS2 != null) {
            }
            tfQrfllm9 tfqrfllm92 = (tfQrfllm9) fgl18Jj2.AAWjF6fH;
            whjgU2 = ((YrPbMf) tfqrfllm92.yzolvGg).whjgU(lcfmwy0v, zSYDwg62, i15, i16);
            if (whjgU2 instanceof dJL20v) {
            }
            fyxc9.setTypeface(typeface);
            if (a92Mc != null) {
            }
            if (str2 != null) {
                fyxc9.setFontFeatureSettings(str2);
            }
            if (ecoudk != null) {
                fyxc9.setTextScaleX(fyxc9.getTextScaleX() * ecoudk.f6rOkeW);
                fyxc9.setTextSkewX(fyxc9.getTextSkewX() + ecoudk.whjgU);
            }
            fyxc9.ul9uLJUM(iqrNW83.f6rOkeW());
            fyxc9.ezDzCv6(iqrNW83.whjgU(), 9205357640488583168L, iqrNW83.UgSSdblux());
            fyxc9.UgSSdblux(lgwbz1j4.LyrUgTu);
            fyxc9.HFMOOd6dn(lgwbz1j4.yzolvGg);
            fyxc9.l844Z(lgwbz1j4.K9OlLG);
            if (!w7oyHK.f6rOkeW(zqRE0.whjgU(j), 4294967296L)) {
            }
            if (w7oyHK.f6rOkeW(zqRE0.whjgU(j), 8589934592L)) {
            }
            long j42 = lgwbz1j4.ETXmI;
            eCyatNGFH ecyatngfh3 = lgwbz1j4.ADIKda;
            if (z52) {
            }
            long j52 = FLGa5.yzolvGg;
            if (FLGa5.ul9uLJUM(j42, j52)) {
            }
            if (ecyatngfh3 == null) {
            }
            if (z6) {
            }
            List list52 = this.QVd7WzeM;
            if (lgwbz1j != null) {
            }
            str3 = this.ADIKda;
            textSize = this.wZgCypW.getTextSize();
            k9aSAXlAz k9asaxlaz22 = this.AAWjF6fH;
            List list62 = this.ETXmI;
            rIs4oPKOG2 = this.LyrUgTu;
            Ads_z = this.rj2oTU;
            sNKrJYn5 snkrjyn52 = dI44fOT.f6rOkeW;
            if (Ads_z) {
            }
            charSequence = str3;
            if (list52.isEmpty()) {
            }
            if (charSequence instanceof Spannable) {
            }
            lgwbz1j2 = k9asaxlaz22.f6rOkeW;
            dkCIqBJM = k9asaxlaz22.whjgU;
            if (EffectDef_kpF3wsvz.efpUr(lgwbz1j2.yzolvGg, YTBtfvRE4.ezDzCv6)) {
            }
            ibdcmcv = k9asaxlaz22.ezDzCv6;
            if ((ibdcmcv != null || (bWQl4C = ibdcmcv.whjgU) == null) ? false : bWQl4C.f6rOkeW) {
            }
            ldNGI9Q ldngi9q2 = dkCIqBJM.UgSSdblux;
            if (ldngi9q2 == null) {
            }
            wZgCypW = PoseTrack_WFQv2VwP.wZgCypW(dkCIqBJM.ezDzCv6, textSize, rIs4oPKOG2);
            if (!Float.isNaN(wZgCypW)) {
            }
            i4 = 0;
            poujzwh = dkCIqBJM.ul9uLJUM;
            if (poujzwh == null) {
            }
            arrayList = new ArrayList(list52.size());
            size2 = list52.size();
            while (i5 < size2) {
            }
            lgwbZ1J lgwbz1j622 = k9asaxlaz22.f6rOkeW;
            lCFmWy0v lcfmwy0v222 = lgwbz1j622.UgSSdblux;
            if (lcfmwy0v222 != null) {
            }
            PoseTrack_VBxM8JI vBxM8JI22 = new PoseTrack_VBxM8JI(spannableString, 19, fgl18Jj2);
            if (arrayList.size() <= 1) {
            }
            size3 = list52.size();
            i7 = 0;
            z2 = false;
            while (i7 < size3) {
            }
            DkCIqBJM dkCIqBJM522 = dkCIqBJM2;
            RIs4oPKOG rIs4oPKOG422 = rIs4oPKOG2;
            if (z2) {
            }
            list3 = list62;
            poujzwh2 = dkCIqBJM522.ul9uLJUM;
            if (poujzwh2 != null) {
            }
            size4 = list52.size();
            while (Ads_i8 < size4) {
            }
            charSequence2 = spannableString;
            if (list3.size() > 0) {
            }
            this.K9OlLG = charSequence2;
            this.VqSO4Lt = new T61qn4Pe(charSequence2, this.wZgCypW, this.rGxYDgGQl);
        }
        i = 2;
        this.rGxYDgGQl = i;
        Fgl18Jj fgl18Jj22 = new Fgl18Jj(i14, this);
        IKoo6KNxJ iKoo6KNxJ22 = dkCIqBJM4.ADIKda;
        if (iKoo6KNxJ22 == null) {
        }
        fyxc9.setFlags(iKoo6KNxJ22.whjgU ? fyxc9.getFlags() | Token.CATCH : fyxc9.getFlags() & (-129));
        i2 = iKoo6KNxJ22.f6rOkeW;
        if (i2 == 1) {
        }
        size = list.size();
        i3 = 0;
        while (true) {
            if (i3 >= size) {
            }
            i3++;
        }
        if (obj != null) {
        }
        long j322 = lgwbz1j4.whjgU;
        zSYDwg6 = lgwbz1j4.ezDzCv6;
        guteyb = lgwbz1j4.ul9uLJUM;
        str2 = lgwbz1j4.HFMOOd6dn;
        a92Mc = lgwbz1j4.QVd7WzeM;
        IqrNW8 iqrNW832 = lgwbz1j4.f6rOkeW;
        ecoudk = lgwbz1j4.AAWjF6fH;
        j = lgwbz1j4.pCMOplmOO;
        whjgU = zqRE0.whjgU(j322);
        boolean z522 = Ads_z4;
        if (w7oyHK.f6rOkeW(whjgU, 4294967296L)) {
        }
        lcfmwy0v = lgwbz1j4.UgSSdblux;
        if (lcfmwy0v == null) {
        }
        if (zSYDwg6 == null) {
        }
        if (guteyb != null) {
        }
        WBBd5wyS wBBd5wyS22 = lgwbz1j4.l844Z;
        if (wBBd5wyS22 != null) {
        }
        tfQrfllm9 tfqrfllm922 = (tfQrfllm9) fgl18Jj22.AAWjF6fH;
        whjgU2 = ((YrPbMf) tfqrfllm922.yzolvGg).whjgU(lcfmwy0v, zSYDwg62, i15, i16);
        if (whjgU2 instanceof dJL20v) {
        }
        fyxc9.setTypeface(typeface);
        if (a92Mc != null) {
        }
        if (str2 != null) {
        }
        if (ecoudk != null) {
        }
        fyxc9.ul9uLJUM(iqrNW832.f6rOkeW());
        fyxc9.ezDzCv6(iqrNW832.whjgU(), 9205357640488583168L, iqrNW832.UgSSdblux());
        fyxc9.UgSSdblux(lgwbz1j4.LyrUgTu);
        fyxc9.HFMOOd6dn(lgwbz1j4.yzolvGg);
        fyxc9.l844Z(lgwbz1j4.K9OlLG);
        if (!w7oyHK.f6rOkeW(zqRE0.whjgU(j), 4294967296L)) {
        }
        if (w7oyHK.f6rOkeW(zqRE0.whjgU(j), 8589934592L)) {
        }
        long j422 = lgwbz1j4.ETXmI;
        eCyatNGFH ecyatngfh32 = lgwbz1j4.ADIKda;
        if (z522) {
        }
        long j522 = FLGa5.yzolvGg;
        if (FLGa5.ul9uLJUM(j422, j522)) {
        }
        if (ecyatngfh32 == null) {
        }
        if (z6) {
        }
        List list522 = this.QVd7WzeM;
        if (lgwbz1j != null) {
        }
        str3 = this.ADIKda;
        textSize = this.wZgCypW.getTextSize();
        k9aSAXlAz k9asaxlaz222 = this.AAWjF6fH;
        List list622 = this.ETXmI;
        rIs4oPKOG2 = this.LyrUgTu;
        Ads_z = this.rj2oTU;
        sNKrJYn5 snkrjyn522 = dI44fOT.f6rOkeW;
        if (Ads_z) {
        }
        charSequence = str3;
        if (list522.isEmpty()) {
        }
        if (charSequence instanceof Spannable) {
        }
        lgwbz1j2 = k9asaxlaz222.f6rOkeW;
        dkCIqBJM = k9asaxlaz222.whjgU;
        if (EffectDef_kpF3wsvz.efpUr(lgwbz1j2.yzolvGg, YTBtfvRE4.ezDzCv6)) {
        }
        ibdcmcv = k9asaxlaz222.ezDzCv6;
        if ((ibdcmcv != null || (bWQl4C = ibdcmcv.whjgU) == null) ? false : bWQl4C.f6rOkeW) {
        }
        ldNGI9Q ldngi9q22 = dkCIqBJM.UgSSdblux;
        if (ldngi9q22 == null) {
        }
        wZgCypW = PoseTrack_WFQv2VwP.wZgCypW(dkCIqBJM.ezDzCv6, textSize, rIs4oPKOG2);
        if (!Float.isNaN(wZgCypW)) {
        }
        i4 = 0;
        poujzwh = dkCIqBJM.ul9uLJUM;
        if (poujzwh == null) {
        }
        arrayList = new ArrayList(list522.size());
        size2 = list522.size();
        while (i5 < size2) {
        }
        lgwbZ1J lgwbz1j6222 = k9asaxlaz222.f6rOkeW;
        lCFmWy0v lcfmwy0v2222 = lgwbz1j6222.UgSSdblux;
        if (lcfmwy0v2222 != null) {
        }
        PoseTrack_VBxM8JI vBxM8JI222 = new PoseTrack_VBxM8JI(spannableString, 19, fgl18Jj22);
        if (arrayList.size() <= 1) {
        }
        size3 = list522.size();
        i7 = 0;
        z2 = false;
        while (i7 < size3) {
        }
        DkCIqBJM dkCIqBJM5222 = dkCIqBJM2;
        RIs4oPKOG rIs4oPKOG4222 = rIs4oPKOG2;
        if (z2) {
        }
        list3 = list622;
        poujzwh2 = dkCIqBJM5222.ul9uLJUM;
        if (poujzwh2 != null) {
        }
        size4 = list522.size();
        while (Ads_i8 < size4) {
        }
        charSequence2 = spannableString;
        if (list3.size() > 0) {
        }
        this.K9OlLG = charSequence2;
        this.VqSO4Lt = new T61qn4Pe(charSequence2, this.wZgCypW, this.rGxYDgGQl);
    }

    @Override // defpackage.kSKZv7
    public final float HFMOOd6dn() {
        return this.VqSO4Lt.ezDzCv6();
    }

    @Override // defpackage.kSKZv7
    public final boolean ezDzCv6() {
        GLRender_lv1 lv1Var = this.qLct9R1Ik;
        if (lv1Var != null ? lv1Var.kYyJL6z() : false) {
            return true;
        }
        if (!this.rj2oTU) {
            ibdCmCv ibdcmcv = this.AAWjF6fH.ezDzCv6;
            Ads_rg0 rg0Var = gwaE8Jhc2.f6rOkeW;
            Ads_rg0 rg0Var2 = gwaE8Jhc2.f6rOkeW;
            de0C1i de0c1i = (de0C1i) rg0Var2.AAWjF6fH;
            if (de0c1i == null) {
                if (nJkLoz.ul9uLJUM()) {
                    de0c1i = rg0Var2.K9OlLG();
                    rg0Var2.AAWjF6fH = de0c1i;
                } else {
                    de0c1i = EffectDef_ZbzY8.whjgU;
                }
            }
            if (((Boolean) de0c1i.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kSKZv7
    public final float l844Z() {
        T61qn4Pe t61qn4Pe = this.VqSO4Lt;
        float f = t61qn4Pe.l844Z;
        TextPaint textPaint = t61qn4Pe.whjgU;
        if (!Float.isNaN(f)) {
            return t61qn4Pe.l844Z;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = t61qn4Pe.f6rOkeW;
        lineInstance.setText(new tQXtczqNl(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new TKHsI1(6));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                DataModel_yluye yluyeVar = (DataModel_yluye) priorityQueue.peek();
                if (yluyeVar != null && ((Number) yluyeVar.AAWjF6fH).intValue() - ((Number) yluyeVar.ADIKda).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        boolean isEmpty = priorityQueue.isEmpty();
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (!isEmpty) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return TimelineKeyframeEngine.ezDzCv6;
            }
            DataModel_yluye yluyeVar2 = (DataModel_yluye) it.next();
            f2 = Layout.getDesiredWidth(t61qn4Pe.whjgU(), ((Number) yluyeVar2.ADIKda).intValue(), ((Number) yluyeVar2.AAWjF6fH).intValue(), textPaint);
            while (it.hasNext()) {
                DataModel_yluye yluyeVar3 = (DataModel_yluye) it.next();
                f2 = Math.max(f2, Layout.getDesiredWidth(t61qn4Pe.whjgU(), ((Number) yluyeVar3.ADIKda).intValue(), ((Number) yluyeVar3.AAWjF6fH).intValue(), textPaint));
            }
        }
        t61qn4Pe.l844Z = f2;
        return f2;
    }
}
