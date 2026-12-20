package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class suym7 implements Map, ySPXLQfd {
    public volatile KKRmelS6 AAWjF6fH;
    public volatile uXtOYp ADIKda;

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }

    @Override // java.util.Map
    public abstract boolean containsKey(Object obj);

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set f6rOkeW = f6rOkeW();
        if ((f6rOkeW instanceof Collection) && f6rOkeW.isEmpty()) {
            return false;
        }
        Iterator it = f6rOkeW.iterator();
        while (it.hasNext()) {
            if (EffectDef_kpF3wsvz.efpUr(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return f6rOkeW();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (ezDzCv6() != map.size()) {
            return false;
        }
        Set<Map.Entry> entrySet = map.entrySet();
        if ((entrySet instanceof Collection) && entrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : entrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (EffectDef_kpF3wsvz.efpUr(value, obj2) && (obj2 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    public abstract int ezDzCv6();

    public abstract Set f6rOkeW();

    @Override // java.util.Map
    public final int hashCode() {
        return f6rOkeW().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return ezDzCv6() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return whjgU();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return ezDzCv6();
    }

    public final String toString() {
        return BVWVeKmIb.RB9Whqf(f6rOkeW(), ", ", "{", "}", new Graphics_EvuP78JL3(1, this), 24);
    }

    public Collection ul9uLJUM() {
        if (this.AAWjF6fH == null) {
            this.AAWjF6fH = new KKRmelS6(this, 0);
        }
        KKRmelS6 kKRmelS6 = this.AAWjF6fH;
        kKRmelS6.getClass();
        return kKRmelS6;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return ul9uLJUM();
    }

    public Set whjgU() {
        if (this.ADIKda == null) {
            this.ADIKda = new uXtOYp(this);
        }
        uXtOYp uxtoyp = this.ADIKda;
        uxtoyp.getClass();
        return uxtoyp;
    }
}
