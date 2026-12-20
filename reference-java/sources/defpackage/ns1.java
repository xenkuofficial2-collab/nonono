package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ns1 {
    public final Context ezDzCv6;
    public final ExecutorService l844Z;
    public final ja0 ul9uLJUM;
    public final HashMap f6rOkeW = new HashMap();
    public final HashMap whjgU = new HashMap();

    public ns1(Context context, ja0 ja0Var, jq jqVar) {
        this.ezDzCv6 = context;
        this.ul9uLJUM = ja0Var;
        this.l844Z = jqVar;
    }

    public final void ezDzCv6(boolean Ads_z) {
        Boolean valueOf = Boolean.valueOf(Ads_z);
        HashMap hashMap = this.whjgU;
        if (hashMap.containsKey(valueOf)) {
            return;
        }
        hashMap.put(valueOf, new ArrayList());
        this.l844Z.submit(new kl(this, Ads_z, 2));
    }

    public final synchronized void f6rOkeW(Object obj, Cvjyfc8Hy cvjyfc8Hy) {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        kq.UgSSdblux.execute(new WorkMgr_Kbtp3P(26, this, obj, new Pair(cvjyfc8Hy, Long.valueOf(System.currentTimeMillis()))));
    }

    public final void l844Z(kv1 kv1Var, Pair pair, boolean Ads_z) {
        kv1Var.l844Z.set(true);
        WorkMgr_ODfsaj oDfsaj = kv1Var.f6rOkeW;
        if (oDfsaj != null) {
            ((Cvjyfc8Hy) pair.first).whjgU(oDfsaj);
        } else {
            ((Cvjyfc8Hy) pair.first).f6rOkeW(kv1Var.whjgU);
        }
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        h32.YjE2wtb2.QVd7WzeM.getClass();
        EffectDef_swMCD5Wa.HyZdy(this.ul9uLJUM, "sgpcr", pair2, pair3, pair4, pair5, new Pair("lat_ms", Long.toString(System.currentTimeMillis() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(Ads_z)), new Pair("sgpc_rs", Boolean.toString(oDfsaj != null)));
    }

    public final synchronized void ul9uLJUM(boolean Ads_z, boolean z2) {
        ns1 ns1Var;
        Throwable th;
        Bundle bundle;
        int i;
        Boolean valueOf;
        try {
            bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            bundle.putBoolean("accept_3p_cookie", Ads_z);
            HashMap hashMap = this.f6rOkeW;
            Boolean valueOf2 = Boolean.valueOf(Ads_z);
            kv1 kv1Var = (kv1) hashMap.get(valueOf2);
            int i2 = 0;
            if (z2 && kv1Var != null) {
                try {
                    i2 = kv1Var.ul9uLJUM + 1;
                } catch (Throwable th2) {
                    th = th2;
                    ns1Var = this;
                    throw th;
                }
            }
            i = i2;
            kv1 kv1Var2 = (kv1) hashMap.get(valueOf2);
            if (kv1Var2 == null) {
                valueOf = null;
            } else {
                try {
                    valueOf = Boolean.valueOf(kv1Var2.l844Z.get());
                } catch (Throwable th3) {
                    th = th3;
                    ns1Var = this;
                    th = th;
                    throw th;
                }
            }
            ns1Var = this;
        } catch (Throwable th4) {
            th = th4;
            ns1Var = this;
        }
        try {
            zt1 zt1Var = new zt1(ns1Var, Ads_z, i, valueOf, this.ul9uLJUM);
            try {
                EOjDpU eOjDpU = new EOjDpU((kvO9QgP) new kvO9QgP(1).x54gS(bundle));
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QVEUB)).booleanValue()) {
                    ns1Var.l844Z.submit(new UI_Vf3bI(11, ns1Var, eOjDpU, zt1Var));
                } else {
                    WorkMgr_ODfsaj.QVd7WzeM(ns1Var.ezDzCv6, eOjDpU, zt1Var);
                }
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            th = th;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:5:0x0011, B:9:0x0027, B:11:0x002b, B:14:0x0035, B:16:0x0039, B:17:0x004a, B:20:0x0054, B:26:0x0073, B:27:0x0077, B:29:0x007d, B:33:0x0042, B:35:0x0032), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:5:0x0011, B:9:0x0027, B:11:0x002b, B:14:0x0035, B:16:0x0039, B:17:0x004a, B:20:0x0054, B:26:0x0073, B:27:0x0077, B:29:0x007d, B:33:0x0042, B:35:0x0032), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0042 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:5:0x0011, B:9:0x0027, B:11:0x002b, B:14:0x0035, B:16:0x0039, B:17:0x004a, B:20:0x0054, B:26:0x0073, B:27:0x0077, B:29:0x007d, B:33:0x0042, B:35:0x0032), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void whjgU(boolean Ads_z, kv1 kv1Var) {
        List list;
        try {
            HashMap hashMap = this.f6rOkeW;
            Boolean valueOf = Boolean.valueOf(Ads_z);
            kv1 kv1Var2 = (kv1) hashMap.get(valueOf);
            boolean z2 = true;
            if (kv1Var2 != null) {
                h32.YjE2wtb2.QVd7WzeM.getClass();
                if (!(kv1Var2.ezDzCv6 <= System.currentTimeMillis())) {
                    if (kv1Var2.f6rOkeW != null) {
                        if (kv1Var.f6rOkeW != null) {
                        }
                        long longValue = (kv1Var.f6rOkeW == null ? (Long) fe.UgSSdblux.udFZ2CUi() : (Long) fe.HFMOOd6dn.udFZ2CUi()).longValue();
                        if (kv1Var.f6rOkeW == null) {
                            z2 = false;
                        }
                        kq.ul9uLJUM.schedule(new qj0(0, this, Ads_z, z2), longValue, TimeUnit.SECONDS);
                        HashMap hashMap2 = this.whjgU;
                        list = (List) hashMap2.get(valueOf);
                        hashMap2.put(valueOf, new ArrayList());
                        if (list == null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                l844Z(kv1Var, (Pair) it.next(), false);
                            }
                        }
                    }
                }
            }
            hashMap.put(valueOf, kv1Var);
            long longValue2 = (kv1Var.f6rOkeW == null ? (Long) fe.UgSSdblux.udFZ2CUi() : (Long) fe.HFMOOd6dn.udFZ2CUi()).longValue();
            if (kv1Var.f6rOkeW == null) {
            }
            kq.ul9uLJUM.schedule(new qj0(0, this, Ads_z, z2), longValue2, TimeUnit.SECONDS);
            HashMap hashMap22 = this.whjgU;
            list = (List) hashMap22.get(valueOf);
            hashMap22.put(valueOf, new ArrayList());
            if (list == null) {
            }
        } finally {
        }
    }
}
