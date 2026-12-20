package defpackage;

/* loaded from: classes2.dex */
public final class Analytics_LANlYUB implements O1etbvy {
    public final int f6rOkeW;

    public Analytics_LANlYUB(int i) {
        this.f6rOkeW = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return O1etbvy.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O1etbvy)) {
            return false;
        }
        O1etbvy o1etbvy = (O1etbvy) obj;
        return this.f6rOkeW == o1etbvy.tag() && DKOdLT.ADIKda.equals(o1etbvy.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f6rOkeW ^ 14552422) + (DKOdLT.ADIKda.hashCode() ^ 2041407134);
    }

    @Override // defpackage.O1etbvy
    public final DKOdLT intEncoding() {
        return DKOdLT.ADIKda;
    }

    @Override // defpackage.O1etbvy
    public final int tag() {
        return this.f6rOkeW;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f6rOkeW + "intEncoding=" + DKOdLT.ADIKda + ')';
    }
}
