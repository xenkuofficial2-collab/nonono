package defpackage;

/* loaded from: classes.dex */
public final class QdZT73 {
    public final int[] f6rOkeW;
    public final float[] whjgU;

    public QdZT73(int[] iArr, float[] fArr) {
        this.f6rOkeW = iArr;
        this.whjgU = fArr;
    }

    public final x2H0KUDb1 f6rOkeW(float[] fArr) {
        QdZT73 qdZT73 = this;
        fArr.getClass();
        int[] iArr = qdZT73.f6rOkeW;
        int length = iArr.length;
        float f = Float.POSITIVE_INFINITY;
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        float f4 = Float.NEGATIVE_INFINITY;
        float f5 = Float.NEGATIVE_INFINITY;
        int i = 0;
        float f6 = Float.POSITIVE_INFINITY;
        while (i < length) {
            int i2 = iArr[i] * 16;
            int i3 = i * 6;
            int i4 = 0;
            while (i4 < 8) {
                int i5 = (i4 & 1) == 0 ? 0 : 3;
                float[] fArr2 = qdZT73.whjgU;
                float UI_f7 = fArr2[i5 + i3];
                float f8 = fArr2[i3 + ((i4 & 2) == 0 ? 1 : 4)];
                float Ads_f9 = fArr2[i3 + ((i4 & 4) == 0 ? 2 : 5)];
                float f10 = (fArr[i2 + 8] * Ads_f9) + (fArr[i2 + 4] * f8) + (fArr[i2] * UI_f7) + fArr[i2 + 12];
                float f11 = (fArr[i2 + 9] * Ads_f9) + (fArr[i2 + 5] * f8) + (fArr[i2 + 1] * UI_f7) + fArr[i2 + 13];
                float f12 = (fArr[i2 + 10] * Ads_f9) + (fArr[i2 + 6] * f8) + (fArr[i2 + 2] * UI_f7) + fArr[i2 + 14];
                f = Math.min(f, f10);
                f6 = Math.min(f6, f11);
                f2 = Math.min(f2, f12);
                f3 = Math.max(f3, f10);
                f4 = Math.max(f4, f11);
                f5 = Math.max(f5, f12);
                i4++;
                qdZT73 = this;
            }
            i++;
            qdZT73 = this;
        }
        return new x2H0KUDb1(new H2ruV(f, f6, f2), new H2ruV(f3, f4, f5));
    }
}
