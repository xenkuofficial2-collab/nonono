package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class z21 implements Iterator {
    public final Iterator ADIKda;
    public final /* synthetic */ DataModel_i51 ETXmI;
    public Collection AAWjF6fH = null;
    public Iterator QVd7WzeM = s41.ADIKda;

    public z21(DataModel_i51 i51Var) {
        this.ETXmI = i51Var;
        this.ADIKda = i51Var.ETXmI.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ADIKda.hasNext() || this.QVd7WzeM.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.QVd7WzeM.hasNext()) {
            Map.Entry entry = (Map.Entry) this.ADIKda.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.AAWjF6fH = collection;
            this.QVd7WzeM = collection.iterator();
        }
        return this.QVd7WzeM.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.QVd7WzeM.remove();
        Collection collection = this.AAWjF6fH;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.ADIKda.remove();
        }
        DataModel_i51 i51Var = this.ETXmI;
        i51Var.yzolvGg--;
    }
}
