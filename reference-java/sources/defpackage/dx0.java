package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class dx0 implements xw0 {
    public static final u7 O6GpiiET;
    public final String AAWjF6fH;
    public final double ADIKda;
    public final long HFMOOd6dn;
    public final long QVd7WzeM;
    public final String UgSSdblux;
    public final ExecutorService ezDzCv6;
    public final Context f6rOkeW;
    public final boolean l844Z;
    public final long pCMOplmOO;
    public final int rGxYDgGQl;
    public final nw0 ul9uLJUM;
    public final ow0 whjgU;
    public final AtomicBoolean ETXmI = new AtomicBoolean(false);
    public final Object yzolvGg = new Object();
    public final Object LyrUgTu = new Object();
    public final Object wZgCypW = new Object();
    public final z2 K9OlLG = a3.nccOKIk2y();
    public final ArrayList VqSO4Lt = new ArrayList();
    public boolean qLct9R1Ik = false;
    public final HashMap rj2oTU = new HashMap();

    static {
        t7 nccOKIk2y = u7.nccOKIk2y();
        nccOKIk2y.whjgU();
        ((u7) nccOKIk2y.AAWjF6fH).efpUr(17);
        O6GpiiET = (u7) nccOKIk2y.ezDzCv6();
    }

    public dx0(Context context, ow0 ow0Var, ExecutorService executorService, nw0 nw0Var, Random random, String str, long j, long j2, double d, String str2, int i, long j3) {
        this.f6rOkeW = context;
        this.whjgU = ow0Var;
        this.ezDzCv6 = executorService;
        this.ul9uLJUM = nw0Var;
        this.UgSSdblux = str;
        this.HFMOOd6dn = j;
        this.pCMOplmOO = j2;
        this.ADIKda = d;
        this.AAWjF6fH = str2;
        this.rGxYDgGQl = i;
        this.QVd7WzeM = j3;
        this.l844Z = random.nextDouble() < d;
    }

    public final void ezDzCv6(a3 a3Var) {
        try {
            a8 nccOKIk2y = b8.nccOKIk2y();
            u7 u7Var = O6GpiiET;
            nccOKIk2y.whjgU();
            ((b8) nccOKIk2y.AAWjF6fH).wG8XtF(u7Var);
            y7 nccOKIk2y2 = z7.nccOKIk2y();
            nccOKIk2y2.whjgU();
            ((z7) nccOKIk2y2.AAWjF6fH).efpUr(a3Var);
            z7 z7Var = (z7) nccOKIk2y2.ezDzCv6();
            nccOKIk2y.whjgU();
            ((b8) nccOKIk2y.AAWjF6fH).efpUr(z7Var);
            this.ul9uLJUM.f6rOkeW(this.UgSSdblux, true, ((b8) nccOKIk2y.ezDzCv6()).whjgU(), "application/x-protobuf");
        } catch (RuntimeException unused) {
        }
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        o81 o81Var = new o81(Executors.callable(new cx0(0, this), null));
        this.ezDzCv6.execute(o81Var);
        return o81Var;
    }

    public final void whjgU(int i, long j, Throwable th, String str) {
        long longValue;
        if (this.l844Z) {
            synchronized (this.LyrUgTu) {
                try {
                    ArrayList arrayList = this.VqSO4Lt;
                    synchronized (this.wZgCypW) {
                        try {
                            HashMap hashMap = this.rj2oTU;
                            Integer valueOf = Integer.valueOf(i);
                            Long l = (Long) hashMap.get(valueOf);
                            if (l == null) {
                                l = 0L;
                            }
                            longValue = 1 + l.longValue();
                            hashMap.put(valueOf, Long.valueOf(longValue));
                        } finally {
                        }
                    }
                    arrayList.add(new bx0(i, j, th, str, longValue));
                    if (!this.qLct9R1Ik) {
                        this.qLct9R1Ik = true;
                        this.whjgU.f6rOkeW(new cx0(1, this), this.pCMOplmOO);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
