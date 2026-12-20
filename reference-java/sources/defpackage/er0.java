package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class er0 {
    public AtomicInteger ADIKda;
    public volatile ConnectivityManager UgSSdblux;
    public final Ads_kr0 ezDzCv6;
    public final Context l844Z;
    public final W5H5um5N pCMOplmOO;
    public final UI_c30 ul9uLJUM;
    public final AtomicBoolean HFMOOd6dn = new AtomicBoolean(false);
    public final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();
    public final ConcurrentHashMap whjgU = new ConcurrentHashMap();

    public er0(Ads_kr0 kr0Var, UI_c30 c30Var, Context context, W5H5um5N w5H5um5N) {
        this.ezDzCv6 = kr0Var;
        this.ul9uLJUM = c30Var;
        this.l844Z = context;
        this.pCMOplmOO = w5H5um5N;
    }

    public static String f6rOkeW(String str, PIWWIs pIWWIs) {
        String name = pIWWIs == null ? "NULL" : pIWWIs.name();
        return lwH0w.LyrUgTu(str, "#", name, new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(name).length()));
    }

    public final synchronized Ads_yq0 HFMOOd6dn(String str, PIWWIs pIWWIs) {
        return (Ads_yq0) this.f6rOkeW.get(f6rOkeW(str, pIWWIs));
    }

    public final synchronized Object UgSSdblux(PIWWIs pIWWIs, Class cls, String str) {
        fr0 fr0Var = new fr0(new Net_M1A8Hm7(str, 18, pIWWIs));
        UI_c30 c30Var = this.ul9uLJUM;
        this.pCMOplmOO.getClass();
        c30Var.qLct9R1Ik("poll_ad", "ppac_ts", System.currentTimeMillis(), -1, -1, null, fr0Var, "1");
        Ads_yq0 HFMOOd6dn = HFMOOd6dn(str, pIWWIs);
        if (HFMOOd6dn == null) {
            return null;
        }
        try {
            String wZgCypW = HFMOOd6dn.wZgCypW();
            Object yzolvGg = HFMOOd6dn.yzolvGg();
            Object cast = yzolvGg == null ? null : cls.cast(yzolvGg);
            if (cast != null) {
                c30Var.LyrUgTu(System.currentTimeMillis(), HFMOOd6dn.rj2oTU(), HFMOOd6dn.rGxYDgGQl(), wZgCypW, fr0Var, "1");
            }
            return cast;
        } catch (ClassCastException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PreloadAdManager.pollAd", e);
            "Unable to cast ad to the requested type:".concat(cls.getName());
            s90.whjgU();
            return null;
        }
    }

    public final synchronized void ezDzCv6(boolean Ads_z) {
        ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
        try {
            if (Ads_z) {
                Iterator it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    ((Ads_yq0) it.next()).LyrUgTu();
                }
            } else {
                Iterator it2 = concurrentHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((Ads_yq0) it2.next()).HFMOOd6dn.set(false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean l844Z(String str, PIWWIs pIWWIs) {
        boolean Ads_z;
        try {
            this.pCMOplmOO.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Ads_yq0 HFMOOd6dn = HFMOOd6dn(str, pIWWIs);
            Ads_z = HFMOOd6dn != null && HFMOOd6dn.ETXmI();
            Long valueOf = Ads_z ? Long.valueOf(System.currentTimeMillis()) : null;
            fr0 fr0Var = new fr0(new Net_M1A8Hm7(str, 18, pIWWIs));
            int i = 0;
            UI_c30 c30Var = this.ul9uLJUM;
            int rj2oTU = HFMOOd6dn == null ? 0 : HFMOOd6dn.rj2oTU();
            if (HFMOOd6dn != null) {
                i = HFMOOd6dn.rGxYDgGQl();
            }
            c30Var.QVd7WzeM(rj2oTU, i, currentTimeMillis, valueOf, HFMOOd6dn != null ? HFMOOd6dn.wZgCypW() : null, fr0Var, "1");
        } catch (Throwable th) {
            throw th;
        }
        return Ads_z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0108, code lost:
    
        if (((java.lang.Boolean) r3.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.rDKpR1)).booleanValue() != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ArrayList ul9uLJUM(List list) {
        ArrayList arrayList;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oo0 oo0Var = (oo0) it.next();
                String f6rOkeW = f6rOkeW(oo0Var.ADIKda, PIWWIs.f6rOkeW(oo0Var.AAWjF6fH));
                hashSet.add(f6rOkeW);
                ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
                Ads_yq0 yq0Var = (Ads_yq0) concurrentHashMap.get(f6rOkeW);
                if (yq0Var == null) {
                    ConcurrentHashMap concurrentHashMap2 = this.whjgU;
                    if (concurrentHashMap2.containsKey(f6rOkeW)) {
                        Ads_yq0 yq0Var2 = (Ads_yq0) concurrentHashMap2.get(f6rOkeW);
                        if (((oo0) yq0Var2.l844Z.get()).equals(oo0Var)) {
                            yq0Var2.f6rOkeW(oo0Var.ETXmI);
                            yq0Var2.LyrUgTu();
                            concurrentHashMap.put(f6rOkeW, yq0Var2);
                            concurrentHashMap2.remove(f6rOkeW);
                        } else {
                            arrayList.add(oo0Var);
                        }
                    } else {
                        arrayList.add(oo0Var);
                    }
                } else if (((oo0) yq0Var.l844Z.get()).equals(oo0Var)) {
                    yq0Var.f6rOkeW(oo0Var.ETXmI);
                } else {
                    this.whjgU.put(f6rOkeW, yq0Var);
                    concurrentHashMap.remove(f6rOkeW);
                    arrayList.add(oo0Var);
                }
            }
            Iterator it2 = this.f6rOkeW.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.whjgU.put((String) entry.getKey(), (Ads_yq0) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.whjgU.entrySet().iterator();
            while (it3.hasNext()) {
                Ads_yq0 yq0Var3 = (Ads_yq0) ((Map.Entry) it3.next()).getValue();
                yq0Var3.HFMOOd6dn.set(false);
                yq0Var3.K9OlLG.set(false);
                qc qcVar = PoseTrack_tc.JDp16;
                g5 g5Var = g5.l844Z;
                if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                }
                Queue queue = yq0Var3.AAWjF6fH;
                synchronized (queue) {
                    queue.clear();
                }
                if (!yq0Var3.ETXmI()) {
                    it3.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final void whjgU(boolean Ads_z) {
        synchronized (this) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YjE2wtb2)).booleanValue()) {
                ezDzCv6(Ads_z);
            }
        }
    }
}
