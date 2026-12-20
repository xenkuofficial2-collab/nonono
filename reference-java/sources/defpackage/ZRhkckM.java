package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public class ZRhkckM implements Map.Entry, ySPXLQfd {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public /* synthetic */ ZRhkckM(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.ADIKda) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && EffectDef_kpF3wsvz.efpUr(entry.getKey(), this.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.ADIKda) {
        }
        return this.AAWjF6fH;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.ADIKda) {
        }
        return this.QVd7WzeM;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.ADIKda) {
            case 0:
                Object obj = this.AAWjF6fH;
                int hashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return hashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.ADIKda) {
            case 0:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(this.AAWjF6fH);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
