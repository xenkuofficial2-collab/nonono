package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes2.dex */
public final class b50 implements yg {
    public final /* synthetic */ int f6rOkeW;
    public final WeakReference whjgU;

    public /* synthetic */ b50(UI_d50 d50Var, int i) {
        this.f6rOkeW = i;
        switch (i) {
            case 1:
                this.whjgU = new WeakReference(d50Var);
                break;
            default:
                this.whjgU = new WeakReference(d50Var);
                break;
        }
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        int i = this.f6rOkeW;
        WeakReference weakReference = this.whjgU;
        switch (i) {
            case 0:
                UI_d50 d50Var = (UI_d50) weakReference.get();
                if (d50Var != null) {
                    b40 b40Var = d50Var.VqSO4Lt;
                    if ("_ac".equals((String) map.get("eventName"))) {
                        d50Var.K9OlLG.qKXwb9();
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue()) {
                            b40Var.jaf6vzc1U();
                            if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                                b40Var.vm8bbaTX();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                UI_d50 d50Var2 = (UI_d50) weakReference.get();
                if (d50Var2 != null) {
                    b40 b40Var2 = d50Var2.VqSO4Lt;
                    d50Var2.K9OlLG.qKXwb9();
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue()) {
                        b40Var2.jaf6vzc1U();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            b40Var2.vm8bbaTX();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
