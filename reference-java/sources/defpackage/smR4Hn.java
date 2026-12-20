package defpackage;

/* loaded from: classes2.dex */
public final class smR4Hn {
    public final float[] ezDzCv6;
    public final boolean f6rOkeW;
    public final float l844Z;
    public final float[] ul9uLJUM;
    public final float[] whjgU;

    public smR4Hn(GLRender_NOXDWhz nOXDWhz) {
        float[] fArr;
        boolean Ads_z = nOXDWhz.ADIKda;
        this.f6rOkeW = Ads_z;
        float[] fArr2 = (float[]) nOXDWhz.AAWjF6fH;
        int length = fArr2.length / 2;
        int i = 1;
        int i2 = ((!Ads_z || length <= 1) ? 0 : 1) + length;
        float[] fArr3 = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr3[i3] = fArr2[(i3 % length) * 2];
        }
        this.whjgU = fArr3;
        float[] fArr4 = new float[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            fArr4[i4] = fArr2[((i4 % length) * 2) + 1];
        }
        this.ezDzCv6 = fArr4;
        float[] fArr5 = this.whjgU;
        this.ul9uLJUM = new float[fArr5.length];
        int length2 = fArr5.length;
        while (true) {
            fArr = this.ul9uLJUM;
            if (i >= length2) {
                break;
            }
            int i5 = i - 1;
            float f = fArr[i5];
            float[] fArr6 = this.whjgU;
            double d = fArr6[i] - fArr6[i5];
            float[] fArr7 = this.ezDzCv6;
            fArr[i] = f + ((float) Math.hypot(d, fArr7[i] - fArr7[i5]));
            i++;
        }
        Float Kw4VCW3 = vgE25n5N.Kw4VCW3(fArr);
        this.l844Z = Kw4VCW3 != null ? Kw4VCW3.floatValue() : TimelineKeyframeEngine.ezDzCv6;
    }

    public final float[] f6rOkeW(float f) {
        float[] fArr = this.whjgU;
        int length = fArr.length;
        float[] fArr2 = this.ezDzCv6;
        if (length >= 2) {
            float f2 = this.l844Z;
            if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                if (f < TimelineKeyframeEngine.ezDzCv6) {
                    f = 0.0f;
                } else if (f > 1.0f) {
                    f = 1.0f;
                }
                float f3 = f * f2;
                float[] fArr3 = this.ul9uLJUM;
                int length2 = fArr3.length - 1;
                int i = 0;
                while (length2 - i > 1) {
                    int i2 = (i + length2) >>> 1;
                    if (fArr3[i2] <= f3) {
                        i = i2;
                    } else {
                        length2 = i2;
                    }
                }
                float f4 = fArr3[length2] - fArr3[i];
                Float valueOf = Float.valueOf(f4);
                if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
                    valueOf = null;
                }
                float floatValue = (f3 - fArr3[i]) / (valueOf != null ? valueOf.floatValue() : 1.0f);
                float f5 = fArr[i];
                float whjgU = v9PYFr2V.whjgU(fArr[length2], f5, floatValue, f5);
                float f6 = fArr2[i];
                return new float[]{whjgU, v9PYFr2V.whjgU(fArr2[length2], f6, floatValue, f6), (float) Math.atan2(r1 - f6, r0 - f5)};
            }
        }
        Float bZnQgG = vgE25n5N.bZnQgG(fArr);
        float floatValue2 = bZnQgG != null ? bZnQgG.floatValue() : 0.0f;
        Float bZnQgG2 = vgE25n5N.bZnQgG(fArr2);
        return new float[]{floatValue2, bZnQgG2 != null ? bZnQgG2.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6};
    }
}
