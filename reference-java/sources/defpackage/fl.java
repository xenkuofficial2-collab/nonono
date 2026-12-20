package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class fl {
    public final Context ezDzCv6;
    public final HashMap f6rOkeW = new HashMap();
    public final ArrayList whjgU = new ArrayList();

    public fl(Context context) {
        this.ezDzCv6 = context;
    }

    public final void f6rOkeW() {
        qc qcVar = PoseTrack_tc.fA64O3;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            HashMap nxY6Wnl = UI_d22.nxY6Wnl((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.O8bTd5m));
            for (String str : nxY6Wnl.keySet()) {
                synchronized (this) {
                    try {
                        HashMap hashMap = this.f6rOkeW;
                        if (!hashMap.containsKey(str)) {
                            boolean equals = Objects.equals(str, "__default__");
                            Context context = this.ezDzCv6;
                            SharedPreferences defaultSharedPreferences = equals ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
                            kj kjVar = new kj(this, str);
                            hashMap.put(str, kjVar);
                            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(kjVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            qk qkVar = new qk(nxY6Wnl);
            synchronized (this) {
                this.whjgU.add(qkVar);
            }
        }
    }
}
