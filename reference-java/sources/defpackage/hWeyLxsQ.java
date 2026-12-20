package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class hWeyLxsQ implements Comparator {
    public final /* synthetic */ H2ruV AAWjF6fH;
    public final /* synthetic */ float[] ADIKda;
    public final /* synthetic */ H2ruV QVd7WzeM;

    public hWeyLxsQ(float[] fArr, H2ruV h2ruV, H2ruV h2ruV2) {
        this.ADIKda = fArr;
        this.AAWjF6fH = h2ruV;
        this.QVd7WzeM = h2ruV2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        H2ruV h2ruV = this.QVd7WzeM;
        float f = h2ruV.ezDzCv6;
        float f2 = h2ruV.whjgU;
        float f3 = h2ruV.f6rOkeW;
        H2ruV h2ruV2 = this.AAWjF6fH;
        float f4 = h2ruV2.ezDzCv6;
        float f5 = h2ruV2.whjgU;
        float f6 = h2ruV2.f6rOkeW;
        float[] fArr = (float[]) obj;
        float UI_f7 = fArr[0];
        float[] fArr2 = this.ADIKda;
        float f8 = UI_f7 - fArr2[0];
        float Ads_f9 = fArr[1] - fArr2[1];
        float f10 = fArr[2] - fArr2[2];
        if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return 0;
        }
        float f11 = f10 * f;
        Float valueOf = Float.valueOf((float) Math.atan2((f10 * f4) + (Ads_f9 * f5) + (f8 * f6), f11 + (Ads_f9 * f2) + (f8 * f3)));
        float[] fArr3 = (float[]) obj2;
        float f12 = fArr3[0] - fArr2[0];
        float f13 = fArr3[1] - fArr2[1];
        float f14 = fArr3[2] - fArr2[2];
        if (Math.abs(f12) > Float.MAX_VALUE || Math.abs(f13) > Float.MAX_VALUE || Math.abs(f14) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return 0;
        }
        return Timeline_vOY1MgJ.yzolvGg(valueOf, Float.valueOf((float) Math.atan2((f4 * f14) + (f5 * f13) + (f6 * f12), (f14 * f) + (f13 * f2) + (f12 * f3))));
    }
}
