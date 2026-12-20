package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class bs implements Runnable {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ bs(PoseTrack_BwRocq bwRocq, long j, rk0 rk0Var, Bundle bundle) {
        this.QVd7WzeM = bwRocq;
        this.AAWjF6fH = j;
        this.ETXmI = rk0Var;
        this.yzolvGg = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ADIKda) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheComplete");
                hashMap.put("src", (String) this.QVd7WzeM);
                hashMap.put("cachedSrc", (String) this.ETXmI);
                hashMap.put("totalDuration", Long.toString(this.AAWjF6fH));
                ((cs) this.yzolvGg).rj2oTU(hashMap);
                return;
            default:
                h32.YjE2wtb2.QVd7WzeM.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.AAWjF6fH;
                boolean booleanValue = ((Boolean) ce.f6rOkeW.udFZ2CUi()).booleanValue();
                Bundle bundle = (Bundle) this.yzolvGg;
                rk0 rk0Var = (rk0) this.ETXmI;
                if (booleanValue) {
                    String canonicalName = rk0Var.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        canonicalName = "";
                    }
                    StringBuilder sb = new StringBuilder(canonicalName.length() + 25 + String.valueOf(elapsedRealtime).length());
                    sb.append("Signal runtime (ms) : ");
                    sb.append(canonicalName);
                    sb.append(" = ");
                    sb.append(elapsedRealtime);
                    s90.f6rOkeW(sb.toString());
                }
                qc qcVar = PoseTrack_tc.oBrRiE0vj;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.IuQVpu28a)).booleanValue()) {
                        synchronized (((PoseTrack_BwRocq) this.QVd7WzeM)) {
                            int ul9uLJUM = rk0Var.ul9uLJUM();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(ul9uLJUM).length() + 3);
                            sb2.append("sig");
                            sb2.append(ul9uLJUM);
                            bundle.putLong(sb2.toString(), elapsedRealtime);
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public bs(cs csVar, String str, String str2, long j) {
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.AAWjF6fH = j;
        this.yzolvGg = csVar;
    }
}
