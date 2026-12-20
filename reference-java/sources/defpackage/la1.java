package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class la1 extends p91 {
    public final int f6rOkeW;
    public final ka1 whjgU;

    public la1(int i, ka1 ka1Var) {
        this.f6rOkeW = i;
        this.whjgU = ka1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof la1)) {
            return false;
        }
        la1 la1Var = (la1) obj;
        return la1Var.f6rOkeW == this.f6rOkeW && la1Var.whjgU == this.whjgU;
    }

    @Override // defpackage.e91
    public final boolean f6rOkeW() {
        return this.whjgU != ka1.yzolvGg;
    }

    public final int hashCode() {
        return Objects.hash(la1.class, Integer.valueOf(this.f6rOkeW), this.whjgU);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.whjgU);
        int length = valueOf.length();
        int i = this.f6rOkeW;
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(i).length() + 10);
        sb.append("AesGcmSiv Parameters (variant: ");
        sb.append(valueOf);
        sb.append(", ");
        sb.append(i);
        sb.append("-byte key)");
        return sb.toString();
    }
}
