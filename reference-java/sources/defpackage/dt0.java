package defpackage;

import android.content.Context;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class dt0 {
    public static volatile int l844Z = 1;
    public final w42 ezDzCv6;
    public final Context f6rOkeW;
    public final boolean ul9uLJUM;
    public final Executor whjgU;

    public dt0(Context context, Executor executor, w42 w42Var, boolean Ads_z) {
        this.f6rOkeW = context;
        this.whjgU = executor;
        this.ezDzCv6 = w42Var;
        this.ul9uLJUM = Ads_z;
    }

    public static dt0 f6rOkeW(Context context, Executor executor, boolean Ads_z) {
        pvwaZB pvwazb = new pvwaZB();
        if (Ads_z) {
            executor.execute(new UI_ut(context, 23, pvwazb));
        } else {
            executor.execute(new Net_rs0(2, pvwazb));
        }
        return new dt0(context, executor, pvwazb.f6rOkeW, Ads_z);
    }

    public void ezDzCv6(int i, long j, Exception exc) {
        l844Z(i, j, exc, null, null);
    }

    public final w42 l844Z(int i, long j, Exception exc, String str, String str2) {
        if (!this.ul9uLJUM) {
            return this.ezDzCv6.l844Z(this.whjgU, un.u7AVZt5);
        }
        Context context = this.f6rOkeW;
        c3 nccOKIk2y = f3.nccOKIk2y();
        String packageName = context.getPackageName();
        nccOKIk2y.whjgU();
        ((f3) nccOKIk2y.AAWjF6fH).efpUr(packageName);
        nccOKIk2y.whjgU();
        ((f3) nccOKIk2y.AAWjF6fH).wG8XtF(j);
        int i2 = l844Z;
        nccOKIk2y.whjgU();
        ((f3) nccOKIk2y.AAWjF6fH).lfEweIeJ(i2);
        if (exc != null) {
            Object obj = w21.f6rOkeW;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).YjE2wtb2(stringWriter2);
            String name = exc.getClass().getName();
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).wDcZsq(name);
        }
        if (str2 != null) {
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).JDp16(str2);
        }
        if (str != null) {
            nccOKIk2y.whjgU();
            ((f3) nccOKIk2y.AAWjF6fH).rDKpR1(str);
        }
        return this.ezDzCv6.l844Z(this.whjgU, new pv(nccOKIk2y, i, 12));
    }

    public void ul9uLJUM(int i, String str) {
        l844Z(i, 0L, null, null, str);
    }

    public void whjgU(int i, long j) {
        l844Z(i, j, null, null, null);
    }
}
