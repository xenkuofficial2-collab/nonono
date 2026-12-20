package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class eg0 implements o71 {
    public final Context AAWjF6fH;
    public final te0 ADIKda;
    public final PoseTrack_d2cKHXQx ETXmI;
    public final bz HFMOOd6dn;
    public final kp0 QVd7WzeM;
    public final ScheduledExecutorService UgSSdblux;
    public final qq0 ezDzCv6;
    public final yo0 f6rOkeW;
    public final Executor l844Z;
    public final ag0 pCMOplmOO;
    public final rq0 ul9uLJUM;
    public final i10 whjgU;
    public final ba0 yzolvGg;

    public eg0(Context context, yo0 yo0Var, ag0 ag0Var, i10 i10Var, qq0 qq0Var, rq0 rq0Var, bz bzVar, jq jqVar, ScheduledExecutorService scheduledExecutorService, te0 te0Var, kp0 kp0Var, PoseTrack_d2cKHXQx d2ckhxqx, ba0 ba0Var) {
        this.AAWjF6fH = context;
        this.f6rOkeW = yo0Var;
        this.pCMOplmOO = ag0Var;
        this.whjgU = i10Var;
        this.ezDzCv6 = qq0Var;
        this.ul9uLJUM = rq0Var;
        this.HFMOOd6dn = bzVar;
        this.l844Z = jqVar;
        this.UgSSdblux = scheduledExecutorService;
        this.ADIKda = te0Var;
        this.QVd7WzeM = kp0Var;
        this.ETXmI = d2ckhxqx;
        this.yzolvGg = ba0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (((java.lang.Boolean) r1.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.ZguRX)).booleanValue() == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f6rOkeW(in0 in0Var) {
        qc qcVar = PoseTrack_tc.doIlQFS7Q;
        g5 g5Var = g5.l844Z;
        String str = "No fill.";
        String str2 = true != ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() ? "No ad config." : "No fill.";
        bn0 bn0Var = (bn0) in0Var.whjgU.AAWjF6fH;
        int i = bn0Var.UgSSdblux;
        if (i != 0) {
            if (i < 200 || i >= 300) {
                str = (i < 300 || i >= 400) ? H6OWkXZ5h.wZgCypW("Received error HTTP response code: ", i, new StringBuilder(String.valueOf(i).length() + 35)) : "No location header to follow redirect or too many redirects.";
            }
            z81 z81Var = bn0Var.AAWjF6fH;
            return z81Var == null ? z81Var.whjgU : str;
        }
        str = str2;
        z81 z81Var2 = bn0Var.AAWjF6fH;
        if (z81Var2 == null) {
        }
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        h2YQEP rGxYDgGQl;
        int i;
        Bundle bundle;
        eg0 eg0Var = this;
        in0 in0Var = (in0) obj;
        qc qcVar = PoseTrack_tc.oBrRiE0vj;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && (bundle = (Bundle) in0Var.whjgU.ETXmI) != null) {
            ba0 ba0Var = eg0Var.yzolvGg;
            synchronized (ba0Var) {
                ba0Var.l844Z.putAll(bundle);
            }
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Oniv55y)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, eg0Var.yzolvGg, "rendering-start");
        }
        String f6rOkeW = f6rOkeW(in0Var);
        te0 te0Var = eg0Var.ADIKda;
        PoseTrack_BwRocq bwRocq = in0Var.whjgU;
        bn0 bn0Var = (bn0) bwRocq.AAWjF6fH;
        te0Var.ul9uLJUM = bn0Var;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.diPhZ)).booleanValue() && (i = bn0Var.UgSSdblux) != 0 && (i < 200 || i >= 300)) {
            return PoseTrack_fr1.j8bBm6Bc(new dg0(3, f6rOkeW));
        }
        String str = bn0Var.VqSO4Lt;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VE9pta3)).booleanValue() || TextUtils.isEmpty(str)) {
            for (zm0 zm0Var : (List) bwRocq.ADIKda) {
                te0Var.whjgU(zm0Var, te0Var.f6rOkeW.size());
                Iterator it = zm0Var.f6rOkeW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        te0Var.ezDzCv6(zm0Var, 0L, PoseTrack_qaKvrPKX.BeCsUfuE(1, null, null), false);
                        break;
                    }
                    oe0 f6rOkeW2 = eg0Var.HFMOOd6dn.f6rOkeW(zm0Var.whjgU, (String) it.next());
                    if (f6rOkeW2 == null || !f6rOkeW2.f6rOkeW(in0Var, zm0Var)) {
                    }
                }
            }
        } else {
            List list = (List) bwRocq.ADIKda;
            synchronized (te0Var) {
                Map map = te0Var.whjgU;
                if (map.containsKey(str)) {
                    k42 k42Var = (k42) map.get(str);
                    List list2 = te0Var.f6rOkeW;
                    int indexOf = list2.indexOf(k42Var);
                    try {
                        list2.remove(indexOf);
                    } catch (IndexOutOfBoundsException e) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry", e);
                    }
                    te0Var.whjgU.remove(str);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        te0Var.whjgU((zm0) it2.next(), indexOf);
                        indexOf++;
                    }
                }
            }
        }
        i10 i10Var = eg0Var.whjgU;
        ww wwVar = new ww(in0Var, eg0Var.ul9uLJUM, eg0Var.ezDzCv6);
        Executor executor = eg0Var.l844Z;
        i10Var.ojng3(wwVar, executor);
        if (bn0Var.qLct9R1Ik > 1) {
            PoseTrack_d2cKHXQx d2ckhxqx = eg0Var.ETXmI;
            synchronized (d2ckhxqx) {
                try {
                    if (!((AtomicBoolean) d2ckhxqx.AAWjF6fH).getAndSet(true)) {
                        List list3 = (List) in0Var.whjgU.ADIKda;
                        if (list3.isEmpty()) {
                            ((l81) d2ckhxqx.ADIKda).ul9uLJUM(new dg0(3, f6rOkeW(in0Var)));
                        } else {
                            d2ckhxqx.f6rOkeW = in0Var;
                            ag0 ag0Var = (ag0) d2ckhxqx.HFMOOd6dn;
                            d2ckhxqx.QVd7WzeM = new tf0(in0Var, ag0Var, (l81) d2ckhxqx.ADIKda);
                            ag0Var.f6rOkeW(list3);
                            for (zm0 f6rOkeW3 = ((tf0) d2ckhxqx.QVd7WzeM).f6rOkeW(); f6rOkeW3 != null; f6rOkeW3 = ((tf0) d2ckhxqx.QVd7WzeM).f6rOkeW()) {
                                d2ckhxqx.QVd7WzeM(f6rOkeW3);
                            }
                        }
                    }
                    rGxYDgGQl = (l81) d2ckhxqx.ADIKda;
                } finally {
                }
            }
        } else {
            String f6rOkeW4 = f6rOkeW(in0Var);
            yo0 yo0Var = eg0Var.f6rOkeW;
            wo0 wo0Var = wo0.RENDER_CONFIG_INIT;
            Objects.requireNonNull(yo0Var);
            rGxYDgGQl = new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) PoseTrack_fr1.j8bBm6Bc(new dg0(3, f6rOkeW4))).rGxYDgGQl();
            ag0 ag0Var2 = eg0Var.pCMOplmOO;
            synchronized (ag0Var2) {
                ag0Var2.f6rOkeW.getClass();
                ag0Var2.ADIKda = SystemClock.elapsedRealtime();
            }
            int i2 = 0;
            for (zm0 zm0Var2 : (List) bwRocq.ADIKda) {
                Iterator it3 = zm0Var2.f6rOkeW.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    String str2 = (String) it3.next();
                    oe0 f6rOkeW5 = eg0Var.HFMOOd6dn.f6rOkeW(zm0Var2.whjgU, str2);
                    if (f6rOkeW5 != null && f6rOkeW5.f6rOkeW(in0Var, zm0Var2)) {
                        t1 f6rOkeW6 = yo0Var.f6rOkeW(rGxYDgGQl, wo0.RENDER_CONFIG_WATERFALL);
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(str2).length());
                        sb.append("render-config-");
                        sb.append(i2);
                        sb.append("-");
                        sb.append(str2);
                        String sb2 = sb.toString();
                        h2YQEP h2yqep = (h2YQEP) f6rOkeW6.QVd7WzeM;
                        List list4 = (List) f6rOkeW6.ETXmI;
                        h2YQEP h2yqep2 = (h2YQEP) f6rOkeW6.yzolvGg;
                        yo0 yo0Var2 = (yo0) f6rOkeW6.LyrUgTu;
                        Object obj2 = f6rOkeW6.ADIKda;
                        Objects.requireNonNull(yo0Var2);
                        rGxYDgGQl = new t1(yo0Var2, obj2, sb2, h2yqep, list4, (h2YQEP) PoseTrack_fr1.HyZdy(h2yqep2, Throwable.class, new UI_gj(eg0Var, zm0Var2, in0Var, f6rOkeW5, 5), yo0Var2.f6rOkeW)).rGxYDgGQl();
                        break;
                    }
                    eg0Var = this;
                }
                i2++;
                eg0Var = this;
            }
            rGxYDgGQl.l844Z(new UI_n50(12, ag0Var2), executor);
        }
        return rGxYDgGQl;
    }
}
