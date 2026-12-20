package defpackage;

import java.util.Date;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class Slu6Pq35 implements IlLo4DoSu {
    public static final uY65ySZ HFMOOd6dn;
    public static final uY65ySZ UgSSdblux;
    public static final aHaHSh0H l844Z = new aHaHSh0H(0);
    public static final hi8sHIk pCMOplmOO = new hi8sHIk();
    public final aHaHSh0H ezDzCv6;
    public final HashMap f6rOkeW;
    public boolean ul9uLJUM;
    public final HashMap whjgU;

    /* JADX WARN: Type inference failed for: r0v1, types: [uY65ySZ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [uY65ySZ] */
    static {
        final int i = 0;
        UgSSdblux = new rfGR9Ip() { // from class: uY65ySZ
            @Override // defpackage.yEYTkR
            public final void f6rOkeW(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((i3ZUy) obj2).whjgU((String) obj);
                        break;
                    default:
                        ((i3ZUy) obj2).ezDzCv6(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        HFMOOd6dn = new rfGR9Ip() { // from class: uY65ySZ
            @Override // defpackage.yEYTkR
            public final void f6rOkeW(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((i3ZUy) obj2).whjgU((String) obj);
                        break;
                    default:
                        ((i3ZUy) obj2).ezDzCv6(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public Slu6Pq35() {
        HashMap hashMap = new HashMap();
        this.f6rOkeW = hashMap;
        HashMap hashMap2 = new HashMap();
        this.whjgU = hashMap2;
        this.ezDzCv6 = l844Z;
        this.ul9uLJUM = false;
        hashMap2.put(String.class, UgSSdblux);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, HFMOOd6dn);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, pCMOplmOO);
        hashMap.remove(Date.class);
    }

    public final IlLo4DoSu f6rOkeW(Class cls, L8xKr52 l8xKr52) {
        this.f6rOkeW.put(cls, l8xKr52);
        this.whjgU.remove(cls);
        return this;
    }
}
