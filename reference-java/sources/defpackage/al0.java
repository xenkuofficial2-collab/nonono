package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class al0 implements rk0 {
    public final vQk05GH HFMOOd6dn;
    public final mn0 UgSSdblux;
    public final jq ezDzCv6;
    public final ms1 f6rOkeW;
    public final t10 l844Z;
    public final ScheduledExecutorService ul9uLJUM;
    public final Context whjgU;

    public al0(ms1 ms1Var, Context context, jq jqVar, ScheduledExecutorService scheduledExecutorService, t10 t10Var, mn0 mn0Var, vQk05GH vqk05gh) {
        this.f6rOkeW = ms1Var;
        this.whjgU = context;
        this.ezDzCv6 = jqVar;
        this.ul9uLJUM = scheduledExecutorService;
        this.l844Z = t10Var;
        this.UgSSdblux = mn0Var;
        this.HFMOOd6dn = vqk05gh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c1, code lost:
    
        if (java.util.Arrays.asList(r0.split(",")).contains(r10.whjgU.getPackageName()) == false) goto L48;
     */
    @Override // defpackage.rk0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h2YQEP f6rOkeW() {
        boolean Ads_z;
        h2YQEP j8bBm6Bc;
        qc qcVar = PoseTrack_tc.fA64O3;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            ms1 ms1Var = this.f6rOkeW;
            ms1Var.ADIKda();
            synchronized (ms1Var.f6rOkeW) {
                try {
                    SharedPreferences sharedPreferences = ms1Var.UgSSdblux;
                    if (sharedPreferences != null) {
                        if (sharedPreferences.getLong("topics_consent_expiry_time_ms", 0L) >= System.currentTimeMillis()) {
                            Ads_z = ms1Var.UgSSdblux.getBoolean("is_topics_ad_personalization_allowed", false) && !ms1Var.QVd7WzeM;
                        }
                    }
                    Ads_z = false;
                } finally {
                }
            }
            if (Ads_z) {
                if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EScMMx8)).booleanValue() || this.UgSSdblux.ul9uLJUM.lfEweIeJ != 2) {
                    if (this.HFMOOd6dn.QVd7WzeM >= ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.TB40kuC)).intValue()) {
                        if (Build.VERSION.SDK_INT >= ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.d5ICYTRg)).intValue()) {
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.e2Vg6c)).booleanValue()) {
                                String str = (String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VpEmFpT);
                                if (!TextUtils.isEmpty(str)) {
                                }
                            }
                            try {
                                j8bBm6Bc = PoseTrack_fr1.DeqBrqJkz(this.l844Z.f6rOkeW(false), ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.I5TTIx)).intValue(), TimeUnit.MILLISECONDS, this.ul9uLJUM);
                            } catch (Exception e) {
                                j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(e);
                            }
                            jq jqVar = this.ezDzCv6;
                            return PoseTrack_fr1.DeqBrqJkz(PoseTrack_fr1.HyZdy(PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(j8bBm6Bc), M5e2D.ETXmI, jqVar), Throwable.class, new th(9, this), jqVar), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.I5TTIx)).intValue(), TimeUnit.MILLISECONDS, this.ul9uLJUM);
                        }
                    }
                }
            }
        }
        return PoseTrack_fr1.YjE2wtb2(new qi0("", -1, 1));
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 56;
    }
}
