package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_GWQUwc extends YnyRBSdrX implements Serializable {
    public static final DataModel_GWQUwc AAWjF6fH = new DataModel_GWQUwc(0);
    public static final DataModel_GWQUwc QVd7WzeM = new DataModel_GWQUwc(1);
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ DataModel_GWQUwc(int i) {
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
                DataModel_rEtn1 retn1 = (DataModel_rEtn1) obj;
                DataModel_rEtn1 retn12 = (DataModel_rEtn1) obj2;
                return e52FB.f6rOkeW.whjgU(retn1.ADIKda, retn12.ADIKda).whjgU(retn1.AAWjF6fH, retn12.AAWjF6fH).f6rOkeW();
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                return "Ordering.natural()";
            default:
                return super.toString();
        }
    }
}
