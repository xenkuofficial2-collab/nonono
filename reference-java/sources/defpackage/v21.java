package defpackage;

/* loaded from: classes2.dex */
public final class v21 implements t21 {
    public volatile t21 AAWjF6fH;
    public final DataModel_DbhuhH ADIKda = new DataModel_DbhuhH();
    public Object QVd7WzeM;

    public v21(t21 t21Var) {
        this.AAWjF6fH = t21Var;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public final Object mo308f6rOkeW() {
        if (this.AAWjF6fH != null) {
            synchronized (this.ADIKda) {
                try {
                    if (this.AAWjF6fH != null) {
                        Object mo308f6rOkeW = this.AAWjF6fH.mo308f6rOkeW();
                        this.QVd7WzeM = mo308f6rOkeW;
                        this.AAWjF6fH = null;
                        return mo308f6rOkeW;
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
            String valueOf = String.valueOf(this.QVd7WzeM);
            obj = lwH0w.LyrUgTu("<supplier that returned ", valueOf, ">", new StringBuilder(valueOf.length() + 25));
        }
        String obj2 = obj.toString();
        return lwH0w.LyrUgTu("Suppliers.memoize(", obj2, ")", new StringBuilder(obj2.length() + 19));
    }
}
