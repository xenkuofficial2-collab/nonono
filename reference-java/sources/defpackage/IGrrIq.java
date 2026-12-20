package defpackage;

import java.Ads_io.File;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class IGrrIq {
    public final SKWcI1I ezDzCv6;
    public final l9r0jK f6rOkeW;
    public final VEpzW l844Z;
    public final VEpzW ul9uLJUM;
    public final nhEnV whjgU;

    public IGrrIq(l9r0jK l9r0jk, VEpzW vEpzW, nhEnV nhenv, VEpzW vEpzW2, SKWcI1I sKWcI1I) {
        this.f6rOkeW = l9r0jk;
        this.ul9uLJUM = vEpzW;
        this.whjgU = nhenv;
        this.l844Z = vEpzW2;
        this.ezDzCv6 = sKWcI1I;
    }

    public final void f6rOkeW(XwL4mat xwL4mat) {
        String str = (String) xwL4mat.AAWjF6fH;
        int i = xwL4mat.ETXmI;
        int i2 = xwL4mat.ADIKda;
        int i3 = xwL4mat.QVd7WzeM;
        long j = xwL4mat.yzolvGg;
        l9r0jK l9r0jk = this.f6rOkeW;
        File QVd7WzeM = l9r0jk.QVd7WzeM(i3, j, str);
        if (!QVd7WzeM.exists()) {
            throw new iBvBx(H6OWkXZ5h.rj2oTU("Cannot find pack files to promote for pack ", str, " at ", QVd7WzeM.getAbsolutePath()), i2);
        }
        File QVd7WzeM2 = l9r0jk.QVd7WzeM(i, j, str);
        QVd7WzeM2.mkdirs();
        if (!QVd7WzeM.renameTo(QVd7WzeM2)) {
            String absolutePath = QVd7WzeM.getAbsolutePath();
            String absolutePath2 = QVd7WzeM2.getAbsolutePath();
            StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("Cannot promote pack ", str, " from ", absolutePath, " to ");
            kYyJL6z.append(absolutePath2);
            throw new iBvBx(kYyJL6z.toString(), i2);
        }
        ((Executor) this.l844Z.ezDzCv6()).execute(new Graphics_d10(this, 10, xwL4mat));
        nhEnV nhenv = this.whjgU;
        nhenv.getClass();
        nhenv.whjgU(new HRz2F9a(nhenv, str, i, j));
        this.ezDzCv6.whjgU(str);
        ((MeRGqQgH) this.ul9uLJUM.ezDzCv6()).ul9uLJUM(i2, str);
    }
}
