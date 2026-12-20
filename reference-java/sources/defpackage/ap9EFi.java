package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* loaded from: classes2.dex */
public final class ap9EFi implements WfVAZebBs {
    public final boolean AAWjF6fH;
    public final xi0 ADIKda = new xi0();
    public final int ETXmI;
    public final float LyrUgTu;
    public final int QVd7WzeM;
    public final int wZgCypW;
    public final String yzolvGg;

    public ap9EFi(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.QVd7WzeM = 0;
            this.ETXmI = -1;
            this.yzolvGg = "sans-serif";
            this.AAWjF6fH = false;
            this.LyrUgTu = 0.85f;
            this.wZgCypW = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.QVd7WzeM = bArr[24];
        this.ETXmI = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.yzolvGg = true == "Serif".equals(new String(bArr, 43, bArr.length + (-43), StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.wZgCypW = i;
        boolean Ads_z = (bArr[0] & 32) != 0;
        this.AAWjF6fH = Ads_z;
        if (Ads_z) {
            this.LyrUgTu = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.95f));
        } else {
            this.LyrUgTu = 0.85f;
        }
    }

    public static void f6rOkeW(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = i & 1;
            int Ads_i8 = i & 2;
            boolean Ads_z = true;
            if (i7 == 0) {
                if (Ads_i8 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
                }
                Ads_z = false;
            } else if (Ads_i8 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                Ads_z = false;
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (i7 != 0 || Ads_z) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    public static void whjgU(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.WfVAZebBs
    public final void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        String QVd7WzeM;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        xi0 xi0Var = this.ADIKda;
        xi0Var.nccOKIk2y(i + i2, bArr);
        xi0Var.JDp16(i);
        int i11 = 0;
        int i12 = 1;
        int i13 = 2;
        PoseTrack_ATPsxy9L.IexGxNR(xi0Var.wG8XtF() >= 2);
        int jFnKp = xi0Var.jFnKp();
        if (jFnKp == 0) {
            QVd7WzeM = "";
        } else {
            int i14 = xi0Var.whjgU;
            Charset VqSO4Lt = xi0Var.VqSO4Lt();
            int i15 = xi0Var.whjgU - i14;
            if (VqSO4Lt == null) {
                VqSO4Lt = StandardCharsets.UTF_8;
            }
            QVd7WzeM = xi0Var.QVd7WzeM(jFnKp - i15, VqSO4Lt);
        }
        if (QVd7WzeM.isEmpty()) {
            d41 d41Var = h41.AAWjF6fH;
            dvnaz1rfe.mo5wZgCypW(new jc66USgmO(-9223372036854775807L, -9223372036854775807L, l51.yzolvGg));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(QVd7WzeM);
        int length = spannableStringBuilder.length();
        int i16 = this.QVd7WzeM;
        f6rOkeW(spannableStringBuilder, i16, 0, 0, length, 16711680);
        int i17 = i16;
        int length2 = spannableStringBuilder.length();
        int i18 = this.ETXmI;
        whjgU(spannableStringBuilder, i18, -1, 0, length2, 16711680);
        int i19 = i18;
        int length3 = spannableStringBuilder.length();
        String str = this.yzolvGg;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length3, 16711713);
        }
        float f = this.LyrUgTu;
        while (xi0Var.wG8XtF() >= 8) {
            int i20 = xi0Var.whjgU;
            int whjgU = xi0Var.whjgU();
            int whjgU2 = xi0Var.whjgU();
            if (whjgU2 == 1937013100) {
                PoseTrack_ATPsxy9L.IexGxNR(xi0Var.wG8XtF() >= i13 ? i12 : i11);
                int jFnKp2 = xi0Var.jFnKp();
                int DataModel_i21 = i11;
                while (DataModel_i21 < jFnKp2) {
                    PoseTrack_ATPsxy9L.IexGxNR(xi0Var.wG8XtF() >= 12 ? i12 : i11);
                    int jFnKp3 = xi0Var.jFnKp();
                    int jFnKp4 = xi0Var.jFnKp();
                    xi0Var.lfEweIeJ(i13);
                    int i22 = jFnKp2;
                    int BeCsUfuE = xi0Var.BeCsUfuE();
                    xi0Var.lfEweIeJ(i12);
                    int whjgU3 = xi0Var.whjgU();
                    if (jFnKp4 > spannableStringBuilder.length()) {
                        int length4 = spannableStringBuilder.length();
                        i6 = i17;
                        i7 = i19;
                        StringBuilder sb = new StringBuilder(cJndfciT.efpUr(String.valueOf(jFnKp4).length() + 44, 2, String.valueOf(length4)));
                        sb.append("Truncating styl end (");
                        sb.append(jFnKp4);
                        sb.append(") to cueText.length() (");
                        sb.append(length4);
                        sb.append(").");
                        EffectDef_ZbzY8.EdgpIq(sb.toString());
                        jFnKp4 = spannableStringBuilder.length();
                    } else {
                        i6 = i17;
                        i7 = i19;
                    }
                    if (jFnKp3 >= jFnKp4) {
                        StringBuilder sb2 = new StringBuilder(cJndfciT.efpUr(String.valueOf(jFnKp3).length() + 36, 2, String.valueOf(jFnKp4)));
                        sb2.append("Ignoring styl with start (");
                        sb2.append(jFnKp3);
                        sb2.append(") >= end (");
                        sb2.append(jFnKp4);
                        sb2.append(").");
                        EffectDef_ZbzY8.EdgpIq(sb2.toString());
                        UI_i9 = DataModel_i21;
                        Ads_i8 = i22;
                        i10 = i7;
                    } else {
                        Ads_i8 = i22;
                        UI_i9 = DataModel_i21;
                        f6rOkeW(spannableStringBuilder, BeCsUfuE, i6, jFnKp3, jFnKp4, 0);
                        i10 = i7;
                        whjgU(spannableStringBuilder, whjgU3, i10, jFnKp3, jFnKp4, 0);
                    }
                    jFnKp2 = Ads_i8;
                    i19 = i10;
                    i17 = i6;
                    i12 = 1;
                    i13 = 2;
                    DataModel_i21 = UI_i9 + 1;
                    i11 = 0;
                }
                i3 = i17;
                i4 = i19;
                i5 = i13;
            } else {
                i3 = i17;
                i4 = i19;
                if (whjgU2 == 1952608120 && this.AAWjF6fH) {
                    i5 = 2;
                    PoseTrack_ATPsxy9L.IexGxNR(xi0Var.wG8XtF() >= 2);
                    float jFnKp5 = xi0Var.jFnKp();
                    String str2 = to0.f6rOkeW;
                    f = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(jFnKp5 / this.wZgCypW, 0.95f));
                } else {
                    i5 = 2;
                }
            }
            xi0Var.JDp16(i20 + whjgU);
            i13 = i5;
            i19 = i4;
            i17 = i3;
            i11 = 0;
            i12 = 1;
        }
        dvnaz1rfe.mo5wZgCypW(new jc66USgmO(-9223372036854775807L, -9223372036854775807L, h41.VqSO4Lt(new Graphics_my(spannableStringBuilder, null, null, null, f, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0))));
    }
}
