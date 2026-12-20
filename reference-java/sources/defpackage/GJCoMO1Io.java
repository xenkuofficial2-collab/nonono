package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class GJCoMO1Io {
    public final float ezDzCv6;
    public final ArrayList f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final float whjgU;

    public GJCoMO1Io(ArrayList arrayList) {
        this.f6rOkeW = arrayList;
        int size = arrayList.size();
        float f = Float.POSITIVE_INFINITY;
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        int i = 0;
        float f4 = Float.POSITIVE_INFINITY;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gJkQW gjkqw = (gJkQW) obj;
            ct5DDcp ct5ddcp = gjkqw.f6rOkeW;
            float f5 = gjkqw.ezDzCv6;
            float f6 = gjkqw.whjgU;
            float[] fArr = ct5ddcp.ul9uLJUM;
            float UI_f7 = fArr[2];
            float f8 = fArr[0];
            if (UI_f7 >= f8) {
                f = Math.min(f, f8 + f6);
                f2 = Math.max(f2, f6 + fArr[2]);
                f4 = Math.min(f4, fArr[1] + f5);
                f3 = Math.max(f3, f5 + fArr[3]);
            }
        }
        if (f2 <= f || f3 <= f4) {
            Analytics_hLre3N.wZgCypW("Text without ink");
            throw null;
        }
        this.whjgU = f;
        this.ezDzCv6 = f4;
        this.ul9uLJUM = f2;
        this.l844Z = f3;
    }
}
