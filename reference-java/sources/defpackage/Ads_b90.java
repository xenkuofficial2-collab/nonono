package defpackage;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzbyy;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_b90 {
    public final UI_un0 f6rOkeW;
    public final a90 whjgU;

    public Ads_b90(UI_un0 un0Var, a90 a90Var) {
        this.f6rOkeW = un0Var;
        this.whjgU = a90Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(UI_r6) != false) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16, types: [rj] */
    /* JADX WARN: Type inference failed for: r5v17, types: [Ads_ek] */
    /* JADX WARN: Type inference failed for: r5v18, types: [rj] */
    /* JADX WARN: Type inference failed for: r5v19, types: [Ads_ek] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v6, types: [pj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vn0 f6rOkeW(String str, JSONObject jSONObject) {
        ?? r5;
        pj pjVar;
        a90 a90Var = this.whjgU;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                r5 = new Ads_ek(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                r5 = new Ads_ek(new zzbyy());
            } else {
                r5 = (pj) ((AtomicReference) this.f6rOkeW.ETXmI).get();
                if (r5 == 0) {
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("Unexpected call to adapter creator.");
                    throw new RemoteException();
                }
                if (!"com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    pjVar = r5;
                }
                try {
                    String string = jSONObject.getString("class_name");
                    r5 = r5.efpUr(string) ? r5.rj2oTU("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") : r5.RB9Whqf(string) ? r5.rj2oTU(string) : r5.rj2oTU("com.google.ads.mediation.customevent.CustomEventAdapter");
                } catch (JSONException unused) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                    pjVar = r5;
                    r5 = pjVar.rj2oTU(str);
                    vn0 vn0Var = new vn0(r5);
                    a90Var.f6rOkeW(str, vn0Var);
                    return vn0Var;
                }
            }
            vn0 vn0Var2 = new vn0(r5);
            a90Var.f6rOkeW(str, vn0Var2);
            return vn0Var2;
        } catch (Throwable th) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.p6neFw)).booleanValue()) {
                a90Var.f6rOkeW(str, null);
            }
            throw new on0(th);
        }
    }

    public final vk whjgU(String str) {
        pj pjVar = (pj) ((AtomicReference) this.f6rOkeW.ETXmI).get();
        if (pjVar == null) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Unexpected call to adapter creator.");
            Analytics_BvM6dqV.whjgU();
            return null;
        }
        vk lfEweIeJ = pjVar.lfEweIeJ(str);
        a90 a90Var = this.whjgU;
        synchronized (a90Var) {
            if (a90Var.f6rOkeW.containsKey(str)) {
                return lfEweIeJ;
            }
            try {
                a90Var.f6rOkeW.put(str, new z80(str, lfEweIeJ.ezDzCv6(), lfEweIeJ.l844Z(), true));
                return lfEweIeJ;
            } catch (Throwable unused) {
                return lfEweIeJ;
            }
        }
    }
}
