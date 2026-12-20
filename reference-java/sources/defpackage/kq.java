package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class kq {
    public static final ExecutorService HFMOOd6dn;
    public static final jq UgSSdblux;
    public static final jq ezDzCv6;
    public static final jq f6rOkeW;
    public static final i81 l844Z;
    public static final jq pCMOplmOO;
    public static final iq ul9uLJUM;
    public static final jq whjgU;

    static {
        ThreadPoolExecutor threadPoolExecutor;
        qc qcVar = PoseTrack_tc.uSL9nwcI;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (scVar.whjgU(qcVar) != null && ((Boolean) scVar2.whjgU(qcVar)).booleanValue()) {
            qc qcVar2 = PoseTrack_tc.LdM7Xpp7w;
            if (scVar2.whjgU(qcVar2) != null) {
                qc qcVar3 = PoseTrack_tc.ZLvIgRiFz;
                if (scVar2.whjgU(qcVar3) != null) {
                    threadPoolExecutor = new ThreadPoolExecutor(((Integer) scVar2.whjgU(qcVar2)).intValue(), ((Integer) scVar2.whjgU(qcVar2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new StOHtKW5K("Default", 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(((Boolean) scVar2.whjgU(qcVar3)).booleanValue());
                    f6rOkeW = new jq((Executor) threadPoolExecutor);
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    StOHtKW5K stOHtKW5K = new StOHtKW5K("Loader", 1);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10L, timeUnit, linkedBlockingQueue, stOHtKW5K);
                    threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    whjgU = new jq((Executor) threadPoolExecutor2);
                    ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new StOHtKW5K("Activeview", 1));
                    threadPoolExecutor3.allowCoreThreadTimeOut(true);
                    ezDzCv6 = new jq((Executor) threadPoolExecutor3);
                    iq iqVar = new iq(3, new StOHtKW5K("Schedule", 1));
                    ul9uLJUM = iqVar;
                    l844Z = new i81(iqVar);
                    UgSSdblux = new jq(new LyJpA2v7m(1));
                    HFMOOd6dn = Executors.newSingleThreadExecutor(new StOHtKW5K("AdQualityMetrics", 1));
                    pCMOplmOO = new jq(t71.ADIKda);
                }
            }
        }
        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new StOHtKW5K("Default", 1));
        f6rOkeW = new jq((Executor) threadPoolExecutor);
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        StOHtKW5K stOHtKW5K2 = new StOHtKW5K("Loader", 1);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor22 = new ThreadPoolExecutor(5, 5, 10L, timeUnit2, linkedBlockingQueue2, stOHtKW5K2);
        threadPoolExecutor22.allowCoreThreadTimeOut(true);
        whjgU = new jq((Executor) threadPoolExecutor22);
        ThreadPoolExecutor threadPoolExecutor32 = new ThreadPoolExecutor(1, 1, 10L, timeUnit2, new LinkedBlockingQueue(), new StOHtKW5K("Activeview", 1));
        threadPoolExecutor32.allowCoreThreadTimeOut(true);
        ezDzCv6 = new jq((Executor) threadPoolExecutor32);
        iq iqVar2 = new iq(3, new StOHtKW5K("Schedule", 1));
        ul9uLJUM = iqVar2;
        l844Z = new i81(iqVar2);
        UgSSdblux = new jq(new LyJpA2v7m(1));
        HFMOOd6dn = Executors.newSingleThreadExecutor(new StOHtKW5K("AdQualityMetrics", 1));
        pCMOplmOO = new jq(t71.ADIKda);
    }
}
