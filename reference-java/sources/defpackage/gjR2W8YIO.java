package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes.dex */
public final class gjR2W8YIO implements LineHeightSpan {
    public final int AAWjF6fH;
    public final float ADIKda;
    public final boolean ETXmI;
    public final boolean LyrUgTu;
    public final boolean QVd7WzeM;
    public int rGxYDgGQl;
    public int rj2oTU;
    public final float yzolvGg;
    public int wZgCypW = Integer.MIN_VALUE;
    public int K9OlLG = Integer.MIN_VALUE;
    public int VqSO4Lt = Integer.MIN_VALUE;
    public int qLct9R1Ik = Integer.MIN_VALUE;

    public gjR2W8YIO(float f, int i, boolean Ads_z, boolean z2, float f2, boolean z3) {
        this.ADIKda = f;
        this.AAWjF6fH = i;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = z2;
        this.yzolvGg = f2;
        this.LyrUgTu = z3;
        if ((TimelineKeyframeEngine.ezDzCv6 > f2 || f2 > 1.0f) && f2 != -1.0f) {
            ZI9iNdU.whjgU("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean Ads_z = i == 0;
        boolean z2 = i2 == this.AAWjF6fH;
        boolean z3 = this.ETXmI;
        boolean Ads_z4 = this.QVd7WzeM;
        if (Ads_z && z2 && Ads_z4 && z3) {
            return;
        }
        if (this.wZgCypW == Integer.MIN_VALUE) {
            int i7 = i5 - i6;
            int ceil = (int) Math.ceil(this.ADIKda);
            int Ads_i8 = ceil - i7;
            if (!this.LyrUgTu || Ads_i8 > 0) {
                float f = this.yzolvGg;
                if (f == -1.0f) {
                    f = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                int ceil2 = (int) (Ads_i8 <= 0 ? Math.ceil(Ads_i8 * f) : Math.ceil((1.0f - f) * Ads_i8));
                int UI_i9 = fontMetricsInt.descent;
                int i10 = ceil2 + UI_i9;
                this.VqSO4Lt = i10;
                int i11 = i10 - ceil;
                this.K9OlLG = i11;
                if (Ads_z4) {
                    i11 = fontMetricsInt.ascent;
                }
                this.wZgCypW = i11;
                if (z3) {
                    i10 = UI_i9;
                }
                this.qLct9R1Ik = i10;
                this.rj2oTU = fontMetricsInt.ascent - i11;
                this.rGxYDgGQl = i10 - UI_i9;
            } else {
                int i12 = fontMetricsInt.ascent;
                this.K9OlLG = i12;
                int i13 = fontMetricsInt.descent;
                this.VqSO4Lt = i13;
                this.wZgCypW = i12;
                this.qLct9R1Ik = i13;
                this.rj2oTU = 0;
                this.rGxYDgGQl = 0;
            }
        }
        fontMetricsInt.ascent = Ads_z ? this.wZgCypW : this.K9OlLG;
        fontMetricsInt.descent = z2 ? this.qLct9R1Ik : this.VqSO4Lt;
    }
}
