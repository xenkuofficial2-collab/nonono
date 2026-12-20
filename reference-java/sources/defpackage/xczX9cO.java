package defpackage;

/* loaded from: classes.dex */
public final class xczX9cO {
    public final Object f6rOkeW;
    public final Object whjgU;

    public xczX9cO(Object obj, Object obj2) {
        this.f6rOkeW = obj;
        this.whjgU = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xczX9cO)) {
            return false;
        }
        xczX9cO xczx9co = (xczX9cO) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, xczx9co.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, xczx9co.whjgU);
    }

    public final int hashCode() {
        Object obj = this.f6rOkeW;
        int i = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.whjgU;
        if (obj2 instanceof Enum) {
            i = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f6rOkeW + ", right=" + this.whjgU + ')';
    }
}
