package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class r7 {
    public final String ezDzCv6;
    public final v6 f6rOkeW;
    public final Class[] l844Z;
    public final String whjgU;
    public volatile Method ul9uLJUM = null;
    public final CountDownLatch UgSSdblux = new CountDownLatch(1);

    public r7(v6 v6Var, String str, String str2, Class... clsArr) {
        this.f6rOkeW = v6Var;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        this.l844Z = clsArr;
        v6Var.whjgU.submit(new UI_Q0IZm(25, this));
    }
}
