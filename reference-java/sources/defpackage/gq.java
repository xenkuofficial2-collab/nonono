package defpackage;

import android.content.SharedPreferences;
import java.math.BigInteger;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class gq implements g9 {
    public final ms1 AAWjF6fH;
    public final fq ETXmI;
    public final MediaCodec_khwFzL QVd7WzeM;
    public final Object ADIKda = new Object();
    public final HashSet yzolvGg = new HashSet();
    public final HashSet LyrUgTu = new HashSet();
    public boolean wZgCypW = false;

    public gq(String str, ms1 ms1Var) {
        this.ETXmI = new fq(str, ms1Var);
        this.AAWjF6fH = ms1Var;
        MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(19);
        khwfzl.AAWjF6fH = BigInteger.ONE;
        khwfzl.QVd7WzeM = "0";
        this.QVd7WzeM = khwfzl;
    }

    public final void f6rOkeW(bq bqVar) {
        synchronized (this.ADIKda) {
            this.yzolvGg.add(bqVar);
        }
    }

    @Override // defpackage.g9
    public final void rinpGNjq6(boolean Ads_z) {
        long j;
        int i;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        ms1 ms1Var = this.AAWjF6fH;
        if (Ads_z) {
            ms1Var.ADIKda();
            synchronized (ms1Var.f6rOkeW) {
                j = ms1Var.wZgCypW;
            }
            long j2 = currentTimeMillis - j;
            long longValue = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.XONlhL95)).longValue();
            fq fqVar = this.ETXmI;
            if (j2 > longValue) {
                fqVar.ul9uLJUM = -1;
            } else {
                ms1Var.ADIKda();
                synchronized (ms1Var.f6rOkeW) {
                    i = ms1Var.VqSO4Lt;
                }
                fqVar.ul9uLJUM = i;
            }
            this.wZgCypW = true;
            return;
        }
        ms1Var.ADIKda();
        synchronized (ms1Var.f6rOkeW) {
            try {
                if (ms1Var.wZgCypW != currentTimeMillis) {
                    ms1Var.wZgCypW = currentTimeMillis;
                    SharedPreferences.Editor editor = ms1Var.HFMOOd6dn;
                    if (editor != null) {
                        editor.putLong("app_last_background_time_ms", currentTimeMillis);
                        ms1Var.HFMOOd6dn.apply();
                    }
                    ms1Var.AAWjF6fH();
                }
            } finally {
            }
        }
        int i2 = this.ETXmI.ul9uLJUM;
        ms1Var.ADIKda();
        synchronized (ms1Var.f6rOkeW) {
            try {
                if (ms1Var.VqSO4Lt == i2) {
                    return;
                }
                ms1Var.VqSO4Lt = i2;
                SharedPreferences.Editor editor2 = ms1Var.HFMOOd6dn;
                if (editor2 != null) {
                    editor2.putInt("request_in_session_count", i2);
                    ms1Var.HFMOOd6dn.apply();
                }
                ms1Var.AAWjF6fH();
            } finally {
            }
        }
    }
}
