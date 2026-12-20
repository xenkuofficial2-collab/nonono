package defpackage;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Graphics_my {
    public static final String JDp16;
    public static final String LjzdkTaiR;
    public static final String Nz1TwXGk;
    public static final String O6GpiiET;
    public static final String VqSO4Lt;
    public static final String YjE2wtb2;
    public static final String efpUr;
    public static final String j8bBm6Bc;
    public static final String kYyJL6z;
    public static final String lfEweIeJ;
    public static final String nccOKIk2y;
    public static final String qLct9R1Ik;
    public static final String rDKpR1;
    public static final String rGxYDgGQl;
    public static final String rj2oTU;
    public static final String u7AVZt5;
    public static final String v1apS;
    public static final String wDcZsq;
    public static final String wG8XtF;
    public final float AAWjF6fH;
    public final int ADIKda;
    public final int ETXmI;
    public final int HFMOOd6dn;
    public final int K9OlLG;
    public final int LyrUgTu;
    public final float QVd7WzeM;
    public final int UgSSdblux;
    public final Layout.Alignment ezDzCv6;
    public final CharSequence f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final Bitmap ul9uLJUM;
    public final float wZgCypW;
    public final Layout.Alignment whjgU;
    public final float yzolvGg;

    static {
        Layout.Alignment alignment = null;
        float f = -3.4028235E38f;
        int i = Integer.MIN_VALUE;
        new Graphics_my("", alignment, alignment, null, f, i, i, f, i, i, f, f, f, i, TimelineKeyframeEngine.ezDzCv6, 0);
        String str = to0.f6rOkeW;
        VqSO4Lt = Integer.toString(0, 36);
        qLct9R1Ik = Integer.toString(17, 36);
        rj2oTU = Integer.toString(1, 36);
        rGxYDgGQl = Integer.toString(2, 36);
        Integer.toString(3, 36);
        O6GpiiET = Integer.toString(18, 36);
        v1apS = Integer.toString(4, 36);
        LjzdkTaiR = Integer.toString(5, 36);
        kYyJL6z = Integer.toString(6, 36);
        u7AVZt5 = Integer.toString(7, 36);
        nccOKIk2y = Integer.toString(8, 36);
        efpUr = Integer.toString(9, 36);
        wG8XtF = Integer.toString(10, 36);
        YjE2wtb2 = Integer.toString(11, 36);
        wDcZsq = Integer.toString(12, 36);
        JDp16 = Integer.toString(13, 36);
        rDKpR1 = Integer.toString(14, 36);
        lfEweIeJ = Integer.toString(15, 36);
        j8bBm6Bc = Integer.toString(16, 36);
        Nz1TwXGk = Integer.toString(19, 36);
    }

    public /* synthetic */ Graphics_my(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, int i5, float f6, int i6) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            PoseTrack_ATPsxy9L.IexGxNR(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f6rOkeW = SpannedString.valueOf(charSequence);
        } else {
            this.f6rOkeW = charSequence != null ? charSequence.toString() : null;
        }
        this.whjgU = alignment;
        this.ezDzCv6 = alignment2;
        this.ul9uLJUM = bitmap;
        this.l844Z = f;
        this.UgSSdblux = i;
        this.HFMOOd6dn = i2;
        this.pCMOplmOO = f2;
        this.ADIKda = i3;
        this.AAWjF6fH = f4;
        this.QVd7WzeM = f5;
        this.ETXmI = i4;
        this.yzolvGg = f3;
        this.LyrUgTu = i5;
        this.wZgCypW = f6;
        this.K9OlLG = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Graphics_my.class != obj.getClass()) {
            return false;
        }
        Graphics_my myVar = (Graphics_my) obj;
        if (!TextUtils.equals(this.f6rOkeW, myVar.f6rOkeW) || this.whjgU != myVar.whjgU || this.ezDzCv6 != myVar.ezDzCv6) {
            return false;
        }
        Bitmap bitmap = myVar.ul9uLJUM;
        Bitmap bitmap2 = this.ul9uLJUM;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.l844Z == myVar.l844Z && this.UgSSdblux == myVar.UgSSdblux && this.HFMOOd6dn == myVar.HFMOOd6dn && this.pCMOplmOO == myVar.pCMOplmOO && this.ADIKda == myVar.ADIKda && this.AAWjF6fH == myVar.AAWjF6fH && this.QVd7WzeM == myVar.QVd7WzeM && this.ETXmI == myVar.ETXmI && this.yzolvGg == myVar.yzolvGg && this.LyrUgTu == myVar.LyrUgTu && this.wZgCypW == myVar.wZgCypW && this.K9OlLG == myVar.K9OlLG;
    }

    public final int hashCode() {
        return Objects.hash(this.f6rOkeW, this.whjgU, this.ezDzCv6, this.ul9uLJUM, Float.valueOf(this.l844Z), Integer.valueOf(this.UgSSdblux), Integer.valueOf(this.HFMOOd6dn), Float.valueOf(this.pCMOplmOO), Integer.valueOf(this.ADIKda), Float.valueOf(this.AAWjF6fH), Float.valueOf(this.QVd7WzeM), Boolean.FALSE, -16777216, Integer.valueOf(this.ETXmI), Float.valueOf(this.yzolvGg), Integer.valueOf(this.LyrUgTu), Float.valueOf(this.wZgCypW), Integer.valueOf(this.K9OlLG));
    }
}
