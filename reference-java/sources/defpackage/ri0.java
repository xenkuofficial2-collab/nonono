package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ri0 implements rk0 {
    public final f00 AAWjF6fH;
    public final ba0 ADIKda;
    public final mn0 HFMOOd6dn;
    public final Ads_xn0 UgSSdblux;
    public final String ezDzCv6;
    public final Context f6rOkeW;
    public final a00 l844Z;
    public final ms1 pCMOplmOO = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
    public final long ul9uLJUM;
    public final String whjgU;

    public ri0(Context context, String str, String str2, a00 a00Var, Ads_xn0 xn0Var, mn0 mn0Var, ba0 ba0Var, f00 f00Var, long j) {
        this.f6rOkeW = context;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        this.l844Z = a00Var;
        this.UgSSdblux = xn0Var;
        this.HFMOOd6dn = mn0Var;
        this.ADIKda = ba0Var;
        this.AAWjF6fH = f00Var;
        this.ul9uLJUM = j;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        Bundle bundle = new Bundle();
        ba0 ba0Var = this.ADIKda;
        ConcurrentHashMap concurrentHashMap = ba0Var.f6rOkeW;
        String str = this.whjgU;
        concurrentHashMap.put("seq_num", str);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue()) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            ba0Var.whjgU("tsacc", String.valueOf(System.currentTimeMillis() - this.ul9uLJUM));
            ba0Var.whjgU("foreground", true != UI_d22.HFMOOd6dn(this.f6rOkeW) ? "1" : "0");
        }
        a00 a00Var = this.l844Z;
        mn0 mn0Var = this.HFMOOd6dn;
        sw1 sw1Var = mn0Var.ul9uLJUM;
        bq bqVar = a00Var.AAWjF6fH;
        synchronized (bqVar.ul9uLJUM) {
            bqVar.f6rOkeW.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            bqVar.AAWjF6fH = elapsedRealtime;
            gq gqVar = bqVar.whjgU;
            synchronized (gqVar.ADIKda) {
                gqVar.ETXmI.f6rOkeW(sw1Var, elapsedRealtime);
            }
        }
        bundle.putAll(this.UgSSdblux.whjgU());
        return PoseTrack_fr1.YjE2wtb2(new PoseTrack_si0(this.f6rOkeW, bundle, str, this.ezDzCv6, this.pCMOplmOO, mn0Var.HFMOOd6dn, this.AAWjF6fH));
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 12;
    }
}
