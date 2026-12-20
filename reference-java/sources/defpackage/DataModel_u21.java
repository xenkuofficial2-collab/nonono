package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_u21 implements Serializable, t21 {
    public final t21 AAWjF6fH;
    public final transient DataModel_DbhuhH ADIKda = new DataModel_DbhuhH();
    public transient Object ETXmI;
    public volatile transient boolean QVd7WzeM;

    public DataModel_u21(t21 t21Var) {
        this.AAWjF6fH = t21Var;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public final Object mo308f6rOkeW() {
        if (!this.QVd7WzeM) {
            synchronized (this.ADIKda) {
                try {
                    if (!this.QVd7WzeM) {
                        Object mo308f6rOkeW = this.AAWjF6fH.mo308f6rOkeW();
                        this.ETXmI = mo308f6rOkeW;
                        this.QVd7WzeM = true;
                        return mo308f6rOkeW;
                    }
                } finally {
                }
            }
        }
        return this.ETXmI;
    }

    public final String toString() {
        Object obj;
        if (this.QVd7WzeM) {
            String valueOf = String.valueOf(this.ETXmI);
            obj = lwH0w.LyrUgTu("<supplier that returned ", valueOf, ">", new StringBuilder(valueOf.length() + 25));
        } else {
            obj = this.AAWjF6fH;
        }
        String obj2 = obj.toString();
        return lwH0w.LyrUgTu("Suppliers.memoize(", obj2, ")", new StringBuilder(obj2.length() + 19));
    }
}
