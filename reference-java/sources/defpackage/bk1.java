package defpackage;

/* loaded from: classes2.dex */
public final class bk1 implements ht0 {
    public volatile ht0 AAWjF6fH;
    public final DataModel_DbhuhH ADIKda = new DataModel_DbhuhH();
    public Object QVd7WzeM;

    public bk1(ht0 ht0Var) {
        this.AAWjF6fH = ht0Var;
    }

    @Override // defpackage.ht0
    public final Object f6rOkeW() {
        if (this.AAWjF6fH != null) {
            synchronized (this.ADIKda) {
                try {
                    if (this.AAWjF6fH != null) {
                        Object f6rOkeW = this.AAWjF6fH.f6rOkeW();
                        this.QVd7WzeM = f6rOkeW;
                        this.AAWjF6fH = null;
                        return f6rOkeW;
                    }
                } finally {
                }
            }
        }
        return this.QVd7WzeM;
    }

    public final String toString() {
        Object obj = this.AAWjF6fH;
        if (obj == null) {
            obj = H6OWkXZ5h.VqSO4Lt("<supplier that returned ", String.valueOf(this.QVd7WzeM), ">");
        }
        return H6OWkXZ5h.VqSO4Lt("Suppliers.memoize(", obj.toString(), ")");
    }
}
