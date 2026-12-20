package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class U9ohHnU implements HZG6iE9 {
    public final /* synthetic */ Ca20GQFeq AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ U9ohHnU(Ca20GQFeq ca20GQFeq, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ca20GQFeq;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        Ca20GQFeq ca20GQFeq = this.AAWjF6fH;
        float floatValue = ((Float) obj).floatValue();
        float floatValue2 = ((Float) obj2).floatValue();
        switch (i) {
            case 0:
                return Ca20GQFeq.ul9uLJUM(ca20GQFeq, floatValue, floatValue2, false);
            case 1:
                return Ca20GQFeq.ul9uLJUM(ca20GQFeq, floatValue, floatValue2, true);
            case 2:
                float[] fArr = ca20GQFeq.f6rOkeW;
                float f = fArr[0];
                float f2 = floatValue - f;
                float f3 = fArr[2] - f;
                if (f3 < 1.0E-6f) {
                    f3 = 1.0E-6f;
                }
                Float valueOf = Float.valueOf(f2 / f3);
                float f4 = fArr[1];
                float f5 = floatValue2 - f4;
                float f6 = fArr[3] - f4;
                return new DataModel_yluye(valueOf, Float.valueOf(f5 / (f6 >= 1.0E-6f ? f6 : 1.0E-6f)));
            default:
                float[] fArr2 = ca20GQFeq.f6rOkeW;
                float UI_f7 = fArr2[0];
                float f8 = floatValue - UI_f7;
                float Ads_f9 = fArr2[2] - UI_f7;
                if (Ads_f9 < 1.0E-6f) {
                    Ads_f9 = 1.0E-6f;
                }
                Float valueOf2 = Float.valueOf(1.0f - (f8 / Ads_f9));
                float f10 = fArr2[1];
                float f11 = floatValue2 - f10;
                float f12 = fArr2[3] - f10;
                return new DataModel_yluye(valueOf2, Float.valueOf(f11 / (f12 >= 1.0E-6f ? f12 : 1.0E-6f)));
        }
    }
}
