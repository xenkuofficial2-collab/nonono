package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public final class e31 extends h31 implements NavigableMap {
    public final /* synthetic */ DataModel_i51 wZgCypW;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public e31(DataModel_i51 i51Var, NavigableMap navigableMap) {
        super(i51Var, navigableMap);
        Objects.requireNonNull(i51Var);
        this.wZgCypW = i51Var;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry ceilingEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).ceilingEntry(obj);
        if (ceilingEntry == null) {
            return null;
        }
        return f6rOkeW(ceilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.QVd7WzeM)).ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new e31(this.wZgCypW, ((NavigableMap) ((SortedMap) this.QVd7WzeM)).descendingMap());
    }

    @Override // defpackage.h31
    /* renamed from: ezDzCv6 */
    public final /* synthetic */ SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry firstEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).firstEntry();
        if (firstEntry == null) {
            return null;
        }
        return f6rOkeW(firstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry floorEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).floorEntry(obj);
        if (floorEntry == null) {
            return null;
        }
        return f6rOkeW(floorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.QVd7WzeM)).floorKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean Ads_z) {
        return new e31(this.wZgCypW, ((NavigableMap) ((SortedMap) this.QVd7WzeM)).headMap(obj, Ads_z));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry higherEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).higherEntry(obj);
        if (higherEntry == null) {
            return null;
        }
        return f6rOkeW(higherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.QVd7WzeM)).higherKey(obj);
    }

    @Override // defpackage.h31, defpackage.c31, java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set keySet() {
        return (NavigableSet) super.keySet();
    }

    public final AbstractMap.SimpleImmutableEntry l844Z(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        List list = (List) this.wZgCypW.LyrUgTu.mo308f6rOkeW();
        list.addAll((Collection) entry.getValue());
        it.remove();
        return new AbstractMap.SimpleImmutableEntry(entry.getKey(), Collections.unmodifiableList(list));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry lastEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).lastEntry();
        if (lastEntry == null) {
            return null;
        }
        return f6rOkeW(lastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry lowerEntry = ((NavigableMap) ((SortedMap) this.QVd7WzeM)).lowerEntry(obj);
        if (lowerEntry == null) {
            return null;
        }
        return f6rOkeW(lowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.QVd7WzeM)).lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return l844Z(((a31) entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return l844Z(((a31) ((c31) descendingMap()).entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean Ads_z, Object obj2, boolean z2) {
        return new e31(this.wZgCypW, ((NavigableMap) ((SortedMap) this.QVd7WzeM)).subMap(obj, Ads_z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean Ads_z) {
        return new e31(this.wZgCypW, ((NavigableMap) ((SortedMap) this.QVd7WzeM)).tailMap(obj, Ads_z));
    }

    @Override // defpackage.h31
    public final /* synthetic */ SortedMap ul9uLJUM() {
        return (NavigableMap) ((SortedMap) this.QVd7WzeM);
    }

    @Override // defpackage.h31
    public final SortedSet whjgU() {
        return new f31(this.wZgCypW, (NavigableMap) ((SortedMap) this.QVd7WzeM));
    }

    @Override // defpackage.h31, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // defpackage.h31, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // defpackage.h31, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
