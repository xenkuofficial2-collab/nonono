package defpackage;

/* loaded from: classes2.dex */
public final class SpmWKlq {
    public final kxLVIrq f6rOkeW;
    public final kxLVIrq whjgU;

    public SpmWKlq(kxLVIrq kxlvirq, kxLVIrq kxlvirq2) {
        this.f6rOkeW = kxlvirq;
        this.whjgU = kxlvirq2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SpmWKlq.class != obj.getClass()) {
            return false;
        }
        SpmWKlq spmWKlq = (SpmWKlq) obj;
        return this.f6rOkeW.equals(spmWKlq.f6rOkeW) && this.whjgU.equals(spmWKlq.whjgU);
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        kxLVIrq kxlvirq = this.f6rOkeW;
        String kxlvirq2 = kxlvirq.toString();
        kxLVIrq kxlvirq3 = this.whjgU;
        String concat = kxlvirq.equals(kxlvirq3) ? "" : ", ".concat(kxlvirq3.toString());
        return x81uH1X.wZgCypW(new StringBuilder(cJndfciT.efpUr(kxlvirq2.length() + 1, 1, concat)), "[", kxlvirq2, concat, "]");
    }
}
