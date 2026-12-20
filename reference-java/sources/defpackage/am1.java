package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class am1 implements Map.Entry {
    public am1 AAWjF6fH;
    public am1 ADIKda;
    public am1 ETXmI;
    public int K9OlLG;
    public final Object LyrUgTu;
    public am1 QVd7WzeM;
    public Object wZgCypW;
    public am1 yzolvGg;

    public am1(am1 am1Var, Object obj, am1 am1Var2, am1 am1Var3) {
        this.ADIKda = am1Var;
        this.LyrUgTu = obj;
        this.K9OlLG = 1;
        this.ETXmI = am1Var2;
        this.yzolvGg = am1Var3;
        am1Var3.ETXmI = this;
        am1Var2.yzolvGg = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.LyrUgTu;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.wZgCypW;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.LyrUgTu;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.wZgCypW;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.LyrUgTu;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.wZgCypW;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null) {
            Analytics_hLre3N.HFMOOd6dn("value == null");
            return null;
        }
        Object obj2 = this.wZgCypW;
        this.wZgCypW = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.LyrUgTu);
        String valueOf2 = String.valueOf(this.wZgCypW);
        return lwH0w.LyrUgTu(valueOf, "=", valueOf2, new StringBuilder(valueOf.length() + 1 + valueOf2.length()));
    }

    public am1() {
        this.LyrUgTu = null;
        this.yzolvGg = this;
        this.ETXmI = this;
    }
}
