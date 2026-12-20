package defpackage;

/* loaded from: classes.dex */
public final class PhzDg1d4w {
    public final int ezDzCv6;
    public final float[] f6rOkeW;
    public final int whjgU;

    public PhzDg1d4w(int i, int i2, float[] fArr) {
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.f6rOkeW = fArr;
        if (1 > i || i >= 513 || 1 > i2 || i2 >= 513 || fArr.length != i * i2) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        for (float f : fArr) {
            if (Math.abs(f) > Float.MAX_VALUE || TimelineKeyframeEngine.ezDzCv6 > f || f > 1.0f) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
        }
    }

    public float f6rOkeW() {
        float[] fArr = this.f6rOkeW;
        return fArr[3] - fArr[1];
    }

    public float[] whjgU() {
        float[] fArr = this.f6rOkeW;
        return new float[]{fArr[2] - fArr[0], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW(), TimelineKeyframeEngine.ezDzCv6, fArr[0], fArr[1], 1.0f};
    }

    public PhzDg1d4w(float[] fArr, int i, int i2) {
        this.f6rOkeW = fArr;
        this.whjgU = i;
        this.ezDzCv6 = i2;
    }
}
