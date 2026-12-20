package defpackage;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class JlxCVgW implements Comparator {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ double[] ADIKda;

    public JlxCVgW(double[] dArr, int i) {
        this.ADIKda = dArr;
        this.AAWjF6fH = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        int i = this.AAWjF6fH;
        double[] dArr = this.ADIKda;
        Double valueOf = Double.valueOf(dArr[(intValue * i) + intValue]);
        int intValue2 = ((Number) obj2).intValue();
        return Timeline_vOY1MgJ.yzolvGg(valueOf, Double.valueOf(dArr[(i * intValue2) + intValue2]));
    }
}
