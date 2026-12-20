package defpackage;

/* loaded from: classes.dex */
public final class I4m96r {
    public final String f6rOkeW;
    public final String whjgU;

    public I4m96r(String str, String str2) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I4m96r)) {
            return false;
        }
        I4m96r i4m96r = (I4m96r) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, i4m96r.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, i4m96r.whjgU);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        String str = this.whjgU;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return cJndfciT.qLct9R1Ik("Entry(id=", this.f6rOkeW, ", groupId=", this.whjgU, ")");
    }
}
