package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_k51 extends YnyRBSdrX implements Serializable {
    public static final DataModel_k51 AAWjF6fH = new DataModel_k51(0);
    public static final DataModel_k51 QVd7WzeM = new DataModel_k51(1);
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ DataModel_k51(int i) {
        this.ADIKda = i;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.ADIKda) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
