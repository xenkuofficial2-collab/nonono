package defpackage;

import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class jg0 implements qe0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Ads_b90 whjgU;

    public jg0(Ads_b90 b90Var) {
        this.f6rOkeW = 0;
        this.ezDzCv6 = new HashMap();
        this.whjgU = b90Var;
    }

    @Override // defpackage.qe0
    public final re0 f6rOkeW(String str, JSONObject jSONObject) {
        re0 re0Var;
        vk whjgU;
        switch (this.f6rOkeW) {
            case 0:
                synchronized (this) {
                    try {
                        HashMap hashMap = (HashMap) this.ezDzCv6;
                        re0Var = (re0) hashMap.get(str);
                        if (re0Var == null) {
                            re0Var = new re0(this.whjgU.f6rOkeW(str, jSONObject), new kf0(), str);
                            hashMap.put(str, re0Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return re0Var;
            default:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.b8aw51l)).booleanValue()) {
                    try {
                        whjgU = this.whjgU.whjgU(str);
                    } catch (RemoteException unused) {
                        int i = s90.whjgU;
                        s90.l844Z();
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap = ((wg0) this.ezDzCv6).f6rOkeW;
                    if (concurrentHashMap.containsKey(str)) {
                        whjgU = (vk) concurrentHashMap.get(str);
                    }
                    whjgU = null;
                }
                if (whjgU == null) {
                    return null;
                }
                return new re0(whjgU, new jf0(), str);
        }
    }

    public jg0(wg0 wg0Var, Ads_b90 b90Var) {
        this.f6rOkeW = 1;
        this.ezDzCv6 = wg0Var;
        this.whjgU = b90Var;
    }
}
