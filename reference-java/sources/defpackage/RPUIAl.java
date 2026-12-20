package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class RPUIAl {
    public final float[] AAWjF6fH;
    public float ADIKda;
    public final float ETXmI;
    public final float HFMOOd6dn;
    public final boolean K9OlLG;
    public final float LyrUgTu;
    public final float QVd7WzeM;
    public final float UgSSdblux;
    public final float VqSO4Lt;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public float pCMOplmOO;
    public final float qLct9R1Ik;
    public final float ul9uLJUM;
    public final float wZgCypW;
    public final float whjgU;
    public final float yzolvGg;

    public RPUIAl(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        boolean Ads_z;
        int i2;
        float UI_f7;
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        float f8 = f5 - f3;
        float Ads_f9 = f6 - f4;
        float f10 = TimelineKeyframeEngine.ezDzCv6;
        int i3 = 1;
        boolean z2 = i == 1 || (i == 4 ? Ads_f9 > TimelineKeyframeEngine.ezDzCv6 : !(i != 5 || Ads_f9 >= TimelineKeyframeEngine.ezDzCv6));
        float f11 = z2 ? -1.0f : 1.0f;
        this.yzolvGg = f11;
        float f12 = 1.0f / (f2 - f);
        this.QVd7WzeM = f12;
        float[] fArr = new float[Token.ASSIGN_SUB];
        this.AAWjF6fH = fArr;
        boolean z3 = i == 3;
        if (z3 || Math.abs(f8) < 0.001f || Math.abs(Ads_f9) < 0.001f) {
            float hypot = (float) Math.hypot(Ads_f9, f8);
            this.HFMOOd6dn = hypot;
            this.ETXmI = hypot * f12;
            this.VqSO4Lt = f8 * f12;
            this.qLct9R1Ik = Ads_f9 * f12;
            this.LyrUgTu = Float.NaN;
            this.wZgCypW = Float.NaN;
            Ads_z = true;
        } else {
            this.LyrUgTu = f8 * f11;
            this.wZgCypW = Ads_f9 * (-f11);
            this.VqSO4Lt = z2 ? f5 : f3;
            this.qLct9R1Ik = z2 ? f4 : f6;
            float f13 = f5 - f3;
            float f14 = f4 - f6;
            float[] fArr2 = Timeline_vOY1MgJ.ezDzCv6;
            float f15 = f14;
            float f16 = 0.0f;
            float f17 = 0.0f;
            int i4 = 1;
            while (true) {
                double radians = (float) Math.toRadians((i4 * 90.0d) / 90.0d);
                i2 = i3;
                float sin = ((float) Math.sin(radians)) * f13;
                float cos = ((float) Math.cos(radians)) * f14;
                UI_f7 = f10;
                f16 += (float) Math.hypot(sin - f17, cos - f15);
                fArr2[i4] = f16;
                if (i4 == 90) {
                    break;
                }
                i4++;
                f17 = sin;
                f15 = cos;
                i3 = i2;
                f10 = UI_f7;
            }
            this.HFMOOd6dn = f16;
            int i5 = i2;
            while (true) {
                fArr2[i5] = fArr2[i5] / f16;
                if (i5 == 90) {
                    break;
                } else {
                    i5++;
                }
            }
            int length = fArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                float f18 = i6 / 100.0f;
                int binarySearch = Arrays.binarySearch(fArr2, 0, 91, f18);
                if (binarySearch >= 0) {
                    fArr[i6] = binarySearch / 90.0f;
                } else if (binarySearch == -1) {
                    fArr[i6] = UI_f7;
                } else {
                    int i7 = -binarySearch;
                    int Ads_i8 = i7 - 2;
                    float f19 = Ads_i8;
                    float f20 = fArr2[Ads_i8];
                    fArr[i6] = (((f18 - f20) / (fArr2[i7 - i2] - f20)) + f19) / 90.0f;
                }
            }
            this.ETXmI = this.HFMOOd6dn * this.QVd7WzeM;
            Ads_z = z3;
        }
        this.K9OlLG = Ads_z;
    }

    public final void ezDzCv6(float f) {
        float f2 = (this.yzolvGg == -1.0f ? this.whjgU - f : f - this.f6rOkeW) * this.QVd7WzeM;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        if (f2 > TimelineKeyframeEngine.ezDzCv6) {
            f3 = 1.0f;
            if (f2 < 1.0f) {
                float f4 = f2 * 100.0f;
                int i = (int) f4;
                float[] fArr = this.AAWjF6fH;
                float f5 = fArr[i];
                f3 = v9PYFr2V.whjgU(fArr[i + 1], f5, f4 - i, f5);
            }
        }
        double d = f3 * 1.5707964f;
        this.pCMOplmOO = (float) Math.sin(d);
        this.ADIKda = (float) Math.cos(d);
    }

    public final float f6rOkeW() {
        float f = this.LyrUgTu * this.ADIKda;
        return f * this.yzolvGg * (this.ETXmI / ((float) Math.hypot(f, (-this.wZgCypW) * this.pCMOplmOO)));
    }

    public final float whjgU() {
        float f = this.LyrUgTu * this.ADIKda;
        float f2 = (-this.wZgCypW) * this.pCMOplmOO;
        return f2 * this.yzolvGg * (this.ETXmI / ((float) Math.hypot(f, f2)));
    }
}
