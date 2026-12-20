package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class lj1 implements sd1 {
    public static final lj1 f6rOkeW = new lj1();
    public static final md1 whjgU = new md1(vc1.class, i91.class, xa1.LjzdkTaiR);

    @Override // defpackage.sd1
    public final Class f6rOkeW() {
        return i91.class;
    }

    @Override // defpackage.sd1
    public final Class ul9uLJUM() {
        return i91.class;
    }

    @Override // defpackage.sd1
    public final Object whjgU(WorkMgr_kKz4q kkz4q, v01 v01Var) {
        if (!vd1.whjgU(kkz4q)) {
            Analytics_BvM6dqV.QVd7WzeM("keyset doesn't contain a valid primary key");
            return null;
        }
        if (((Map) kkz4q.QVd7WzeM).get(Timeline_xc1.class) != null) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        kkz4q.K9OlLG();
        return new mk1();
    }
}
