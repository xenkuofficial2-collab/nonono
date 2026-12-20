package defpackage;

import android.os.ConditionVariable;
import android.os.RemoteException;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.util.Random;

/* loaded from: classes2.dex */
public final class z5 {
    public final v6 f6rOkeW;
    public volatile Boolean whjgU;
    public static final ConditionVariable ezDzCv6 = new ConditionVariable();
    public static volatile mu0 ul9uLJUM = null;
    public static volatile Random l844Z = null;

    public z5(v6 v6Var) {
        this.f6rOkeW = v6Var;
        v6Var.whjgU.execute(new UI_Q0IZm(23, this));
    }

    public final void f6rOkeW(int i, int i2, long j, String str, Exception exc) {
        try {
            ezDzCv6.block();
            if (!this.whjgU.booleanValue() || ul9uLJUM == null) {
                return;
            }
            c3 nccOKIk2y = f3.nccOKIk2y();
            String packageName = this.f6rOkeW.f6rOkeW.getPackageName();
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).efpUr(packageName);
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).wG8XtF(j);
            if (str != null) {
                nccOKIk2y.whjgU();
                ((f3) nccOKIk2y.AAWjF6fH).JDp16(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                String stringWriter2 = stringWriter.toString();
                nccOKIk2y.whjgU();
                ((f3) nccOKIk2y.AAWjF6fH).YjE2wtb2(stringWriter2);
                String name = exc.getClass().getName();
                nccOKIk2y.whjgU();
                ((f3) nccOKIk2y.AAWjF6fH).wDcZsq(name);
            }
            mu0 mu0Var = ul9uLJUM;
            byte[] whjgU = ((f3) nccOKIk2y.ezDzCv6()).whjgU();
            mu0Var.getClass();
            if (i2 == -1) {
                i2 = 0;
            }
            if (mu0Var.whjgU) {
                ou0 ou0Var = mu0Var.f6rOkeW;
                ou0Var.ISKYepzJ(whjgU);
                ou0Var.YjE2wtb2(i2);
                ou0Var.Je7HgT(i);
                ou0Var.vMWSEP5G();
                ou0Var.whjgU();
            }
        } catch (RemoteException | Exception unused) {
        }
    }
}
