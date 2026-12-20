package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class Ads_eb0 {
    public final Executor AAWjF6fH;
    public final Executor ADIKda;
    public final ka0 ETXmI;
    public final WeakReference HFMOOd6dn;
    public final lp0 K9OlLG;
    public final ScheduledExecutorService QVd7WzeM;
    public final Context UgSSdblux;
    public final Ads_b90 pCMOplmOO;
    public final long ul9uLJUM;
    public final q30 wZgCypW;
    public final vQk05GH yzolvGg;
    public boolean f6rOkeW = false;
    public boolean whjgU = false;
    public boolean ezDzCv6 = false;
    public final pq l844Z = new pq();
    public final ConcurrentHashMap LyrUgTu = new ConcurrentHashMap();
    public boolean VqSO4Lt = true;

    public Ads_eb0(Executor executor, Context context, WeakReference weakReference, jq jqVar, Ads_b90 b90Var, ScheduledExecutorService scheduledExecutorService, ka0 ka0Var, vQk05GH vqk05gh, q30 q30Var, lp0 lp0Var) {
        this.pCMOplmOO = b90Var;
        this.UgSSdblux = context;
        this.HFMOOd6dn = weakReference;
        this.ADIKda = jqVar;
        this.QVd7WzeM = scheduledExecutorService;
        this.AAWjF6fH = executor;
        this.ETXmI = ka0Var;
        this.yzolvGg = vqk05gh;
        this.wZgCypW = q30Var;
        this.K9OlLG = lp0Var;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        this.ul9uLJUM = SystemClock.elapsedRealtime();
        ul9uLJUM(0, "com.google.android.gms.ads.MobileAds", "", false);
    }

    public final synchronized h2YQEP ezDzCv6() {
        h32 h32Var = h32.YjE2wtb2;
        String str = h32Var.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z;
        if (!TextUtils.isEmpty(str)) {
            return PoseTrack_fr1.YjE2wtb2(str);
        }
        pq pqVar = new pq();
        ms1 HFMOOd6dn = h32Var.pCMOplmOO.HFMOOd6dn();
        HFMOOd6dn.ezDzCv6.add(new UI_qs(this, 13, pqVar));
        return pqVar;
    }

    public final void f6rOkeW() {
        final int i = 0;
        final int i2 = 1;
        if (!((Boolean) ge.f6rOkeW.udFZ2CUi()).booleanValue()) {
            int i3 = this.yzolvGg.QVd7WzeM;
            qc qcVar = PoseTrack_tc.g3Qmkc9;
            g5 g5Var = g5.l844Z;
            if (i3 >= ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue() && this.VqSO4Lt) {
                if (this.f6rOkeW) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f6rOkeW) {
                            return;
                        }
                        this.ETXmI.ul9uLJUM();
                        this.wZgCypW.whjgU();
                        pq pqVar = this.l844Z;
                        Runnable runnable = new Runnable(this) { // from class: bb0
                            public final /* synthetic */ Ads_eb0 AAWjF6fH;

                            {
                                this.AAWjF6fH = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = 0;
                                switch (i) {
                                    case 0:
                                        Ads_eb0 eb0Var = this.AAWjF6fH;
                                        ka0 ka0Var = eb0Var.ETXmI;
                                        synchronized (ka0Var) {
                                            try {
                                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue() && !ka0Var.ul9uLJUM) {
                                                    HashMap l844Z = ka0Var.l844Z();
                                                    l844Z.put("action", "init_finished");
                                                    ArrayList arrayList = ka0Var.whjgU;
                                                    arrayList.add(l844Z);
                                                    int size = arrayList.size();
                                                    while (i4 < size) {
                                                        Object obj = arrayList.get(i4);
                                                        i4++;
                                                        ka0Var.UgSSdblux.whjgU((Map) obj);
                                                    }
                                                    ka0Var.ul9uLJUM = true;
                                                }
                                            } finally {
                                            }
                                        }
                                        eb0Var.wZgCypW.ezDzCv6();
                                        eb0Var.whjgU = true;
                                        return;
                                    default:
                                        Ads_eb0 eb0Var2 = this.AAWjF6fH;
                                        synchronized (eb0Var2) {
                                            try {
                                                if (eb0Var2.ezDzCv6) {
                                                    return;
                                                }
                                                h32.YjE2wtb2.QVd7WzeM.getClass();
                                                eb0Var2.ul9uLJUM((int) (SystemClock.elapsedRealtime() - eb0Var2.ul9uLJUM), "com.google.android.gms.ads.MobileAds", "Timeout.", false);
                                                eb0Var2.ETXmI.ezDzCv6("com.google.android.gms.ads.MobileAds", "timeout");
                                                eb0Var2.wZgCypW.rGxYDgGQl("com.google.android.gms.ads.MobileAds", "timeout");
                                                eb0Var2.l844Z.whjgU(new Exception());
                                                return;
                                            } finally {
                                            }
                                        }
                                }
                            }
                        };
                        Executor executor = this.ADIKda;
                        pqVar.ADIKda.l844Z(runnable, executor);
                        this.f6rOkeW = true;
                        h2YQEP ezDzCv6 = ezDzCv6();
                        this.QVd7WzeM.schedule(new Runnable(this) { // from class: bb0
                            public final /* synthetic */ Ads_eb0 AAWjF6fH;

                            {
                                this.AAWjF6fH = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = 0;
                                switch (i2) {
                                    case 0:
                                        Ads_eb0 eb0Var = this.AAWjF6fH;
                                        ka0 ka0Var = eb0Var.ETXmI;
                                        synchronized (ka0Var) {
                                            try {
                                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue() && !ka0Var.ul9uLJUM) {
                                                    HashMap l844Z = ka0Var.l844Z();
                                                    l844Z.put("action", "init_finished");
                                                    ArrayList arrayList = ka0Var.whjgU;
                                                    arrayList.add(l844Z);
                                                    int size = arrayList.size();
                                                    while (i4 < size) {
                                                        Object obj = arrayList.get(i4);
                                                        i4++;
                                                        ka0Var.UgSSdblux.whjgU((Map) obj);
                                                    }
                                                    ka0Var.ul9uLJUM = true;
                                                }
                                            } finally {
                                            }
                                        }
                                        eb0Var.wZgCypW.ezDzCv6();
                                        eb0Var.whjgU = true;
                                        return;
                                    default:
                                        Ads_eb0 eb0Var2 = this.AAWjF6fH;
                                        synchronized (eb0Var2) {
                                            try {
                                                if (eb0Var2.ezDzCv6) {
                                                    return;
                                                }
                                                h32.YjE2wtb2.QVd7WzeM.getClass();
                                                eb0Var2.ul9uLJUM((int) (SystemClock.elapsedRealtime() - eb0Var2.ul9uLJUM), "com.google.android.gms.ads.MobileAds", "Timeout.", false);
                                                eb0Var2.ETXmI.ezDzCv6("com.google.android.gms.ads.MobileAds", "timeout");
                                                eb0Var2.wZgCypW.rGxYDgGQl("com.google.android.gms.ads.MobileAds", "timeout");
                                                eb0Var2.l844Z.whjgU(new Exception());
                                                return;
                                            } finally {
                                            }
                                        }
                                }
                            }
                        }, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.OpqCGLpaz)).longValue(), TimeUnit.SECONDS);
                        ezDzCv6.l844Z(new Ads_z71(ezDzCv6, i, new MediaCodec_q20(this)), executor);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.f6rOkeW) {
            return;
        }
        ul9uLJUM(0, "com.google.android.gms.ads.MobileAds", "", true);
        this.l844Z.f6rOkeW(Boolean.FALSE);
        this.f6rOkeW = true;
        this.whjgU = true;
    }

    public final void ul9uLJUM(int i, String str, String str2, boolean Ads_z) {
        this.LyrUgTu.put(str, new uh(i, str, str2, Ads_z));
    }

    public final ArrayList whjgU() {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        for (String str : concurrentHashMap.keySet()) {
            uh uhVar = (uh) concurrentHashMap.get(str);
            arrayList.add(new uh(uhVar.QVd7WzeM, str, uhVar.ETXmI, uhVar.AAWjF6fH));
        }
        return arrayList;
    }
}
