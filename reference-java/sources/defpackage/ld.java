package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ld {
    public static PoseTrack_d2cKHXQx f6rOkeW;
    public static final Object whjgU = new Object();

    public ld(Context context) {
        PoseTrack_d2cKHXQx d2ckhxqx;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (whjgU) {
            try {
                if (f6rOkeW == null) {
                    PoseTrack_tc.f6rOkeW(context);
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.kNDuw)).booleanValue()) {
                        d2ckhxqx = g3.wG8XtF(context);
                    } else {
                        d2ckhxqx = new PoseTrack_d2cKHXQx(new HRz2F9a(new AssetMgmt_rZXh6A5(context.getApplicationContext(), 17)), new WorkMgr_UtE8I3HR0(new PoseTrack_SidGeT8(23)));
                        d2ckhxqx.pCMOplmOO();
                    }
                    f6rOkeW = d2ckhxqx;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ba f6rOkeW(int i, String str, HashMap hashMap, byte[] bArr) {
        ba baVar = new ba();
        Analytics_xm xmVar = new Analytics_xm(this, str, baVar);
        Net_jv1 jv1Var = new Net_jv1();
        n9 n9Var = new n9(this, i, str, baVar, xmVar, bArr, hashMap, jv1Var);
        if (Net_jv1.ezDzCv6()) {
            try {
                Map l844Z = n9Var.l844Z();
                byte[] bArr2 = bArr == null ? null : bArr;
                if (Net_jv1.ezDzCv6()) {
                    jv1Var.l844Z("onNetworkRequest", new Graphics_hp(str, "GET", l844Z, bArr2, 23));
                }
            } catch (e0 e) {
                String message = e.getMessage();
                int i2 = s90.whjgU;
                s90.HFMOOd6dn(message);
            }
        }
        f6rOkeW.ADIKda(n9Var);
        return baVar;
    }
}
