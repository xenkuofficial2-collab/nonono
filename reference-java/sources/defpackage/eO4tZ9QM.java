package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class eO4tZ9QM extends iI1ULsLBU {
    public final HashMap yzolvGg = new HashMap();

    @Override // defpackage.iI1ULsLBU
    public final Object UgSSdblux(Object obj) {
        Object UgSSdblux = super.UgSSdblux(obj);
        this.yzolvGg.remove(obj);
        return UgSSdblux;
    }

    @Override // defpackage.iI1ULsLBU
    public final xuyhRKMr l844Z(Object obj) {
        return (xuyhRKMr) this.yzolvGg.get(obj);
    }
}
