package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ka0 {
    public final ja0 UgSSdblux;
    public final String l844Z;
    public final ArrayList whjgU = new ArrayList();
    public boolean ezDzCv6 = false;
    public boolean ul9uLJUM = false;
    public final ms1 f6rOkeW = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();

    public ka0(String str, ja0 ja0Var) {
        this.l844Z = str;
        this.UgSSdblux = ja0Var;
    }

    public final synchronized void ezDzCv6(String str, String str2) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue()) {
            HashMap l844Z = l844Z();
            l844Z.put("action", "adapter_init_finished");
            l844Z.put("ancn", str);
            l844Z.put("rqe", str2);
            this.whjgU.add(l844Z);
        }
    }

    public final synchronized void f6rOkeW(String str) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue()) {
            HashMap l844Z = l844Z();
            l844Z.put("action", "adapter_init_started");
            l844Z.put("ancn", str);
            this.whjgU.add(l844Z);
        }
    }

    public final HashMap l844Z() {
        ja0 ja0Var = this.UgSSdblux;
        ja0Var.getClass();
        HashMap hashMap = new HashMap(ja0Var.f6rOkeW);
        h32.YjE2wtb2.QVd7WzeM.getClass();
        hashMap.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        hashMap.put("tid", this.f6rOkeW.rGxYDgGQl() ? "" : this.l844Z);
        return hashMap;
    }

    public final synchronized void ul9uLJUM() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue() && !this.ezDzCv6) {
            HashMap l844Z = l844Z();
            l844Z.put("action", "init_started");
            this.whjgU.add(l844Z);
            this.ezDzCv6 = true;
        }
    }

    public final synchronized void whjgU(String str) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KjEUYn)).booleanValue()) {
            HashMap l844Z = l844Z();
            l844Z.put("action", "adapter_init_finished");
            l844Z.put("ancn", str);
            this.whjgU.add(l844Z);
        }
    }
}
