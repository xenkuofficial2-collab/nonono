package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ps extends ip {
    public final transient fu ETXmI;
    public final transient int LyrUgTu;
    public final transient Object[] yzolvGg;

    public ps(fu fuVar, Object[] objArr, int i) {
        this.ETXmI = fuVar;
        this.yzolvGg = objArr;
        this.LyrUgTu = i;
    }

    @Override // defpackage.ip
    public final km K9OlLG() {
        return new yr(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.ETXmI.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return ETXmI().listIterator(0);
    }

    @Override // defpackage.DataModel_dk
    public final int l844Z(Object[] objArr) {
        return ETXmI().l844Z(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.LyrUgTu;
    }
}
