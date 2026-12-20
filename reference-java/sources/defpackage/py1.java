package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class py1 {
    public static final py1 whjgU = new py1(new Billing_jm());
    public final n41 f6rOkeW;

    public py1(Billing_jm jmVar) {
        this.f6rOkeW = (n41) jmVar.AAWjF6fH;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof py1) && this.f6rOkeW.equals(((py1) obj).f6rOkeW);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f6rOkeW, null, null, bool, bool, bool, bool, bool);
    }
}
