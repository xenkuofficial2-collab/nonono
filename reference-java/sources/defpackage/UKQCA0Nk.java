package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class UKQCA0Nk implements HZG6iE9 {
    public final /* synthetic */ float[] AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ float QVd7WzeM;

    public /* synthetic */ UKQCA0Nk(float f, float f2, int i, float[] fArr) {
        this.ADIKda = i;
        this.AAWjF6fH = fArr;
        this.QVd7WzeM = f;
        this.ETXmI = f2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        long j;
        switch (this.ADIKda) {
            case 0:
                m9fuUr m9fuur = (m9fuUr) obj;
                m9fuur.getClass();
                ((ixiNe) obj2).getClass();
                float[] fArr = this.AAWjF6fH;
                fArr.getClass();
                float f = this.QVd7WzeM;
                float f2 = this.ETXmI;
                return Graphics_yhKfRoIU.IlzY9q(fArr, m9fuur, (-f) / 2.0f, (-f2) / 2.0f, f, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            default:
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                if (Math.abs(floatValue) > Float.MAX_VALUE || Math.abs(floatValue2) > Float.MAX_VALUE || Math.abs(TimelineKeyframeEngine.ezDzCv6) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                float[] fArr2 = new float[4];
                for (int i = 0; i < 4; i++) {
                    float[] fArr3 = this.AAWjF6fH;
                    fArr2[i] = (fArr3[i + 8] * TimelineKeyframeEngine.ezDzCv6) + (fArr3[i + 4] * floatValue2) + (fArr3[i] * floatValue) + fArr3[i + 12];
                }
                float f3 = fArr2[3];
                if (f3 <= TimelineKeyframeEngine.ezDzCv6 || fArr2[2] + f3 < TimelineKeyframeEngine.ezDzCv6) {
                    j = 9205357640488583168L;
                } else {
                    float f4 = ((fArr2[0] / f3) * this.QVd7WzeM) / 2.0f;
                    float f5 = (((-fArr2[1]) / f3) * this.ETXmI) / 2.0f;
                    j = (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
                }
                return new GXIrryl0(j);
        }
    }
}
