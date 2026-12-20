package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class xq0 {
    public final ms1 AAWjF6fH;
    public final vq0 ADIKda;
    public final W5H5um5N HFMOOd6dn;
    public final AtomicBoolean UgSSdblux = new AtomicBoolean(false);
    public final UI_c30 ezDzCv6;
    public final HashMap f6rOkeW;
    public volatile ConnectivityManager l844Z;
    public AtomicInteger pCMOplmOO;
    public final Context ul9uLJUM;
    public final Ads_kr0 whjgU;

    public xq0(Ads_kr0 kr0Var, UI_c30 c30Var, Context context, W5H5um5N w5H5um5N, vq0 vq0Var, ms1 ms1Var) {
        HashMap hashMap = new HashMap();
        this.f6rOkeW = hashMap;
        hashMap.put(PIWWIs.APP_OPEN_AD, new HashMap());
        hashMap.put(PIWWIs.INTERSTITIAL, new HashMap());
        hashMap.put(PIWWIs.REWARDED, new HashMap());
        this.whjgU = kr0Var;
        this.ezDzCv6 = c30Var;
        this.ul9uLJUM = context;
        this.HFMOOd6dn = w5H5um5N;
        this.ADIKda = vq0Var;
        this.AAWjF6fH = ms1Var;
    }

    public final boolean ezDzCv6(PIWWIs pIWWIs) {
        HashMap hashMap = this.f6rOkeW;
        int size = hashMap.containsKey(pIWWIs) ? ((Map) hashMap.get(pIWWIs)).size() : 0;
        int ordinal = pIWWIs.ordinal();
        return size < (ordinal != 1 ? ordinal != 2 ? ordinal != 5 ? 0 : Math.max(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bMaz69)).intValue(), 1) : Math.max(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.FOGymu)).intValue(), 1) : Math.max(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QfEaUg)).intValue(), 1));
    }

    public final void f6rOkeW(boolean Ads_z) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f6rOkeW;
        synchronized (hashMap) {
            try {
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((Map) it.next()).values());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Ads_yq0 yq0Var = (Ads_yq0) arrayList.get(i);
            if (Ads_z) {
                yq0Var.LyrUgTu();
            } else {
                yq0Var.HFMOOd6dn.set(false);
            }
        }
    }

    public final Object whjgU(PIWWIs pIWWIs, Class cls, String str) {
        UI_c30 c30Var = this.ezDzCv6;
        this.HFMOOd6dn.getClass();
        c30Var.qLct9R1Ik("poll_ad", "ppacwe_ts", System.currentTimeMillis(), -1, -1, null, null, "2");
        HashMap hashMap = this.f6rOkeW;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(pIWWIs)) {
                    return null;
                }
                Ads_yq0 yq0Var = (Ads_yq0) ((Map) hashMap.get(pIWWIs)).get(str);
                if (yq0Var != null && pIWWIs.equals(yq0Var.VqSO4Lt())) {
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(yq0Var.qLct9R1Ik(), 18, yq0Var.VqSO4Lt());
                    m1A8Hm7.ETXmI = str;
                    fr0 fr0Var = new fr0(m1A8Hm7);
                    c30Var.qLct9R1Ik("poll_ad", "ppac_ts", System.currentTimeMillis(), yq0Var.rj2oTU(), yq0Var.rGxYDgGQl(), null, fr0Var, "2");
                    try {
                        String wZgCypW = yq0Var.wZgCypW();
                        Object yzolvGg = yq0Var.yzolvGg();
                        Object cast = yzolvGg == null ? null : cls.cast(yzolvGg);
                        if (cast == null) {
                            return cast;
                        }
                        c30Var.LyrUgTu(System.currentTimeMillis(), yq0Var.rj2oTU(), yq0Var.rGxYDgGQl(), wZgCypW, fr0Var, "2");
                        return cast;
                    } catch (ClassCastException e) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PreloadAdManager.pollAd", e);
                        "Unable to cast ad to the requested type:".concat(cls.getName());
                        s90.whjgU();
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
