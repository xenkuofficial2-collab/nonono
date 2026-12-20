package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class r52 extends o52 {
    public static final Object l844Z = new Object();
    public final Object ezDzCv6;
    public final Object ul9uLJUM;

    public r52(g8 g8Var, Object obj, Object obj2) {
        super(g8Var);
        this.ezDzCv6 = obj;
        this.ul9uLJUM = obj2;
    }

    @Override // defpackage.o52, defpackage.g8
    public final Object UgSSdblux(int i) {
        Object UgSSdblux = this.whjgU.UgSSdblux(i);
        return Objects.equals(UgSSdblux, this.ul9uLJUM) ? l844Z : UgSSdblux;
    }

    @Override // defpackage.o52, defpackage.g8
    public final int l844Z(Object obj) {
        Object obj2;
        if (l844Z == obj && (obj2 = this.ul9uLJUM) != null) {
            obj = obj2;
        }
        return this.whjgU.l844Z(obj);
    }

    @Override // defpackage.o52, defpackage.g8
    public final a7 ul9uLJUM(int i, a7 a7Var, boolean Ads_z) {
        this.whjgU.ul9uLJUM(i, a7Var, Ads_z);
        if (Objects.equals(a7Var.whjgU, this.ul9uLJUM) && Ads_z) {
            a7Var.whjgU = l844Z;
        }
        return a7Var;
    }

    @Override // defpackage.o52, defpackage.g8
    public final o7 whjgU(int i, o7 o7Var, long j) {
        this.whjgU.whjgU(i, o7Var, j);
        if (Objects.equals(o7Var.f6rOkeW, this.ezDzCv6)) {
            o7Var.f6rOkeW = o7.yzolvGg;
        }
        return o7Var;
    }
}
