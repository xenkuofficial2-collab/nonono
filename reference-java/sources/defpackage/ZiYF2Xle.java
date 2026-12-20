package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ZiYF2Xle extends LinkedHashMap {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ZiYF2Xle(float f, int i, int i2, boolean Ads_z) {
        super(i, f, Ads_z);
        this.ADIKda = i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.ADIKda) {
            case 0:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 1:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 2:
                if (obj instanceof Long) {
                    return super.containsKey((Long) obj);
                }
                return false;
            default:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.ADIKda) {
            case 0:
                if (obj instanceof Graphics_Q4i0V2) {
                    return super.containsValue((Graphics_Q4i0V2) obj);
                }
                return false;
            case 1:
                if (obj instanceof Graphics_Pn2XICq1N) {
                    return super.containsValue((Graphics_Pn2XICq1N) obj);
                }
                return false;
            case 2:
                if (obj instanceof Long) {
                    return super.containsValue((Long) obj);
                }
                return false;
            default:
                if (obj instanceof Graphics_TPxUs2i) {
                    return super.containsValue((Graphics_TPxUs2i) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        switch (this.ADIKda) {
            case 0:
                if (obj instanceof String) {
                    return (Graphics_Q4i0V2) super.get((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (Graphics_Pn2XICq1N) super.get((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof Long) {
                    return (Long) super.get((Long) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (Graphics_TPxUs2i) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                return !(obj instanceof String) ? obj2 : (Graphics_Q4i0V2) super.getOrDefault((String) obj, (Graphics_Q4i0V2) obj2);
            case 1:
                return !(obj instanceof String) ? obj2 : (Graphics_Pn2XICq1N) super.getOrDefault((String) obj, (Graphics_Pn2XICq1N) obj2);
            case 2:
                return !(obj instanceof Long) ? obj2 : (Long) super.getOrDefault((Long) obj, (Long) obj2);
            default:
                return !(obj instanceof String) ? obj2 : (Graphics_TPxUs2i) super.getOrDefault((String) obj, (Graphics_TPxUs2i) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                if ((obj instanceof String) && (obj2 instanceof Graphics_Q4i0V2)) {
                    return super.remove((String) obj, (Graphics_Q4i0V2) obj2);
                }
                return false;
            case 1:
                if ((obj instanceof String) && (obj2 instanceof Graphics_Pn2XICq1N)) {
                    return super.remove((String) obj, (Graphics_Pn2XICq1N) obj2);
                }
                return false;
            case 2:
                if ((obj instanceof Long) && (obj2 instanceof Long)) {
                    return super.remove((Long) obj, (Long) obj2);
                }
                return false;
            default:
                if ((obj instanceof String) && (obj2 instanceof Graphics_TPxUs2i)) {
                    return super.remove((String) obj, (Graphics_TPxUs2i) obj2);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        long j = 0;
        switch (this.ADIKda) {
            case 0:
                entry.getClass();
                for (Object obj : super.values()) {
                    obj.getClass();
                    j += ((Graphics_Q4i0V2) obj).ul9uLJUM;
                }
                return super.size() > 1 && j > 8388608;
            case 1:
            default:
                return super.removeEldestEntry(entry);
            case 2:
                return super.size() > 96;
            case 3:
                entry.getClass();
                for (Object obj2 : super.values()) {
                    obj2.getClass();
                    j += ((Graphics_TPxUs2i) obj2).ul9uLJUM;
                }
                return super.size() > 1 && j > Graphics_gYBOG.ezDzCv6;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        switch (this.ADIKda) {
            case 0:
                if (obj instanceof String) {
                    return (Graphics_Q4i0V2) super.remove((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (Graphics_Pn2XICq1N) super.remove((String) obj);
                }
                return null;
            case 2:
                if (obj instanceof Long) {
                    return (Long) super.remove((Long) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (Graphics_TPxUs2i) super.remove((String) obj);
                }
                return null;
        }
    }
}
