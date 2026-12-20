package defpackage;

import java.Ads_io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class DataModel_o31 extends YnyRBSdrX implements Serializable {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        DataModel_o31 o31Var = tz.f6rOkeW;
        Integer valueOf = Integer.valueOf(((Graphics_my) obj).K9OlLG);
        DataModel_o31 o31Var2 = tz.f6rOkeW;
        return valueOf.compareTo(Integer.valueOf(((Graphics_my) obj2).K9OlLG));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof DataModel_o31);
    }

    public final int hashCode() {
        return Objects.hash(xUr1Qlpx.HFMOOd6dn, DataModel_k51.AAWjF6fH);
    }

    public final String toString() {
        String obj = xUr1Qlpx.HFMOOd6dn.toString();
        return lwH0w.LyrUgTu("Ordering.natural().onResultOf(", obj, ")", new StringBuilder(obj.length() + 31));
    }
}
