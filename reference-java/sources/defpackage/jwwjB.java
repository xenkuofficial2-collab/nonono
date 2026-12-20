package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class jwwjB {
    public final Map f6rOkeW;

    public jwwjB(Map map) {
        this.f6rOkeW = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwwjB)) {
            return false;
        }
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((jwwjB) obj).f6rOkeW);
    }

    public final float ezDzCv6() {
        Float ofb4fG = BVWVeKmIb.ofb4fG(this.f6rOkeW.values());
        if (ofb4fG != null) {
            return ofb4fG.floatValue();
        }
        return Float.NaN;
    }

    public final Object f6rOkeW(float f) {
        Object next;
        Iterator it = this.f6rOkeW.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float abs = Math.abs(f - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    Object next2 = it.next();
                    float abs2 = Math.abs(f - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(abs, abs2) > 0) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f6rOkeW + ')';
    }

    public final float ul9uLJUM(Object obj) {
        Float f = (Float) this.f6rOkeW.get(obj);
        if (f != null) {
            return f.floatValue();
        }
        return Float.NaN;
    }

    public final Object whjgU(float f, boolean Ads_z) {
        Object next;
        Iterator it = this.f6rOkeW.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float floatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f2 = Ads_z ? floatValue - f : f - floatValue;
                if (f2 < TimelineKeyframeEngine.ezDzCv6) {
                    f2 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = it.next();
                    float floatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f3 = Ads_z ? floatValue2 - f : f - floatValue2;
                    if (f3 < TimelineKeyframeEngine.ezDzCv6) {
                        f3 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f2, f3) > 0) {
                        next = next2;
                        f2 = f3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }
}
