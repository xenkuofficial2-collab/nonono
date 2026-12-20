package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class bo1 {
    public static final bo1 whjgU = new bo1();
    public final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();

    public final ho1 f6rOkeW(Class cls) {
        ho1 u7AVZt5;
        ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (ho1) obj;
        }
        bb1 bb1Var = EffectDef_ZbzY8.HFMOOd6dn;
        int i = jm1.f6rOkeW;
        if (!en1.class.isAssignableFrom(cls)) {
            Analytics_hLre3N.wZgCypW("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            do1 do1Var = (do1) en1.rj2oTU(cls.asSubclass(en1.class)).v1apS(3, null);
            if ((do1Var.ul9uLJUM & 2) == 2) {
                u7AVZt5 = new zn1(do1Var.f6rOkeW);
            } else {
                if (do1Var.f6rOkeW() - 1 == 1) {
                    bb1Var = null;
                }
                u7AVZt5 = yn1.u7AVZt5(do1Var, bb1Var);
            }
            ho1 ho1Var = (ho1) concurrentHashMap.putIfAbsent(cls, u7AVZt5);
            return ho1Var != null ? ho1Var : u7AVZt5;
        } catch (Exception e) {
            MLInfer_w0AmcI.yzolvGg("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
