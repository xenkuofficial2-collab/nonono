package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class DobVzCnNn implements Map.Entry, Comparable {
    public Object AAWjF6fH;
    public final Comparable ADIKda;
    public final /* synthetic */ iicFlsFGM QVd7WzeM;

    public DobVzCnNn(iicFlsFGM iicflsfgm, Comparable comparable, Object obj) {
        this.QVd7WzeM = iicflsfgm;
        this.ADIKda = comparable;
        this.AAWjF6fH = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.ADIKda.compareTo(((DobVzCnNn) obj).ADIKda);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.ADIKda;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.AAWjF6fH;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.ADIKda;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.AAWjF6fH;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.ADIKda;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.AAWjF6fH;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.QVd7WzeM.whjgU();
        Object obj2 = this.AAWjF6fH;
        this.AAWjF6fH = obj;
        return obj2;
    }

    public final String toString() {
        return this.ADIKda + "=" + this.AAWjF6fH;
    }
}
