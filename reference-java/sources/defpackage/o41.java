package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class o41 extends n41 {
    public final /* synthetic */ int ETXmI = 1;
    public final transient Object yzolvGg;

    public o41(Object obj) {
        obj.getClass();
        this.yzolvGg = obj;
    }

    @Override // defpackage.DataModel_b41
    public final boolean LyrUgTu() {
        switch (this.ETXmI) {
        }
        return false;
    }

    @Override // defpackage.DataModel_b41, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.ETXmI;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Collection collection = (Collection) ((r51) ((DataModel_p41) obj2).ul9uLJUM()).get(key);
                    if (collection != null && collection.contains(value)) {
                        return true;
                    }
                }
                return false;
            default:
                return obj2.equals(obj);
        }
    }

    @Override // defpackage.n41, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.ETXmI) {
            case 1:
                return this.yzolvGg.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        switch (this.ETXmI) {
            case 0:
                return new j41((DataModel_p41) this.yzolvGg);
            default:
                return new t41(this.yzolvGg);
        }
    }

    @Override // defpackage.DataModel_b41
    public final YVf3er l844Z() {
        switch (this.ETXmI) {
            case 0:
                return new j41((DataModel_p41) this.yzolvGg);
            default:
                return new t41(this.yzolvGg);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.ETXmI) {
            case 0:
                return ((DataModel_p41) this.yzolvGg).yzolvGg;
            default:
                return 1;
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.ETXmI) {
            case 1:
                String obj = this.yzolvGg.toString();
                return lwH0w.LyrUgTu("[", obj, "]", new StringBuilder(String.valueOf(obj).length() + 2));
            default:
                return super.toString();
        }
    }

    @Override // defpackage.DataModel_b41
    public int wZgCypW(Object[] objArr, int i) {
        switch (this.ETXmI) {
            case 1:
                objArr[i] = this.yzolvGg;
                return i + 1;
            default:
                return super.wZgCypW(objArr, i);
        }
    }

    @Override // defpackage.n41, defpackage.DataModel_b41
    public h41 yzolvGg() {
        switch (this.ETXmI) {
            case 1:
                return h41.VqSO4Lt(this.yzolvGg);
            default:
                return super.yzolvGg();
        }
    }

    public o41(DataModel_p41 p41Var) {
        this.yzolvGg = p41Var;
    }
}
