package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class a7 {
    public tl UgSSdblux = tl.whjgU;
    public int ezDzCv6;
    public Object f6rOkeW;
    public boolean l844Z;
    public long ul9uLJUM;
    public Object whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !a7.class.equals(obj.getClass())) {
            return false;
        }
        a7 a7Var = (a7) obj;
        return Objects.equals(this.f6rOkeW, a7Var.f6rOkeW) && Objects.equals(this.whjgU, a7Var.whjgU) && this.ezDzCv6 == a7Var.ezDzCv6 && this.ul9uLJUM == a7Var.ul9uLJUM && this.l844Z == a7Var.l844Z && Objects.equals(this.UgSSdblux, a7Var.UgSSdblux);
    }

    public final void ezDzCv6(int i) {
        this.UgSSdblux.f6rOkeW(i).getClass();
    }

    public final void f6rOkeW(Object obj, Object obj2, int i, long j, boolean Ads_z) {
        tl tlVar = tl.whjgU;
        this.f6rOkeW = obj;
        this.whjgU = obj2;
        this.ezDzCv6 = i;
        this.ul9uLJUM = j;
        this.UgSSdblux = tlVar;
        this.l844Z = Ads_z;
    }

    public final int hashCode() {
        Object obj = this.f6rOkeW;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.whjgU;
        int hashCode2 = ((((hashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.ezDzCv6;
        long j = this.ul9uLJUM;
        return this.UgSSdblux.hashCode() + (((((hashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.l844Z ? 1 : 0)) * 31);
    }

    public final long whjgU(int i, int i2) {
        KHmGwwjzt f6rOkeW = this.UgSSdblux.f6rOkeW(i);
        if (f6rOkeW.f6rOkeW != -1) {
            return f6rOkeW.l844Z[i2];
        }
        return -9223372036854775807L;
    }
}
