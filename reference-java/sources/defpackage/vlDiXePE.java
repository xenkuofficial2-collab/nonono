package defpackage;

/* loaded from: classes.dex */
public final class vlDiXePE implements qSmQx {
    public final DataModel_V5wTnZ f6rOkeW;

    public vlDiXePE(DataModel_V5wTnZ v5wTnZ) {
        this.f6rOkeW = v5wTnZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vlDiXePE) && this.f6rOkeW == ((vlDiXePE) obj).f6rOkeW;
    }

    @Override // defpackage.qSmQx
    public final Object f6rOkeW(SLvc5Mh sLvc5Mh) {
        return this.f6rOkeW.getValue();
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f6rOkeW + ')';
    }
}
