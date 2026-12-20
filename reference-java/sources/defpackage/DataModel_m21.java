package defpackage;

import java.Ads_io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class DataModel_m21 implements Serializable, l21 {
    public final List ADIKda;

    public final boolean equals(Object obj) {
        if (obj instanceof DataModel_m21) {
            return this.ADIKda.equals(((DataModel_m21) obj).ADIKda);
        }
        return false;
    }

    public final int hashCode() {
        return this.ADIKda.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean Ads_z = true;
        for (Object obj : this.ADIKda) {
            if (!Ads_z) {
                sb.append(',');
            }
            sb.append(obj);
            Ads_z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // defpackage.l21
    public final boolean wZgCypW(Object obj) {
        int i = 0;
        while (true) {
            List list = this.ADIKda;
            if (i >= list.size()) {
                return true;
            }
            if (!((l21) list.get(i)).wZgCypW(obj)) {
                return false;
            }
            i++;
        }
    }
}
