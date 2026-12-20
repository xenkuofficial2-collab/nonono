package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_x41 implements Serializable, ht0 {
    public final ht0 AAWjF6fH;
    public final transient DataModel_DbhuhH ADIKda = new DataModel_DbhuhH();
    public transient Object ETXmI;
    public volatile transient boolean QVd7WzeM;

    public DataModel_x41(ht0 ht0Var) {
        this.AAWjF6fH = ht0Var;
    }

    @Override // defpackage.ht0
    public final Object f6rOkeW() {
        if (!this.QVd7WzeM) {
            synchronized (this.ADIKda) {
                try {
                    if (!this.QVd7WzeM) {
                        Object f6rOkeW = this.AAWjF6fH.f6rOkeW();
                        this.ETXmI = f6rOkeW;
                        this.QVd7WzeM = true;
                        return f6rOkeW;
                    }
                } finally {
                }
            }
        }
        return this.ETXmI;
    }

    public final String toString() {
        return H6OWkXZ5h.VqSO4Lt("Suppliers.memoize(", (this.QVd7WzeM ? H6OWkXZ5h.VqSO4Lt("<supplier that returned ", String.valueOf(this.ETXmI), ">") : this.AAWjF6fH).toString(), ")");
    }
}
