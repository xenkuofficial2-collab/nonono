package defpackage;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_ke0 {
    public UI_ur0 UgSSdblux;
    public final zm0 ezDzCv6;
    public final Context f6rOkeW;
    public final da0 l844Z;
    public final UI_zs ul9uLJUM;
    public final vQk05GH whjgU;

    public UI_ke0(Context context, vQk05GH vqk05gh, zm0 zm0Var, UI_zs zsVar, da0 da0Var) {
        this.f6rOkeW = context;
        this.whjgU = vqk05gh;
        this.ezDzCv6 = zm0Var;
        this.ul9uLJUM = zsVar;
        this.l844Z = da0Var;
    }

    public final synchronized void ezDzCv6() {
        UI_zs zsVar;
        if (this.UgSSdblux == null || (zsVar = this.ul9uLJUM) == null) {
            return;
        }
        zsVar.ezDzCv6("onSdkImpression", r51.ETXmI);
    }

    public final synchronized boolean f6rOkeW() {
        UI_zs zsVar;
        zm0 zm0Var = this.ezDzCv6;
        if (zm0Var.UhKhm3qDn) {
            qc qcVar = PoseTrack_tc.Dbcgj4OE;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() && (zsVar = this.ul9uLJUM) != null) {
                    if (this.UgSSdblux != null) {
                        int i = s90.whjgU;
                        s90.HFMOOd6dn("Omid javascript session service already started for ad.");
                        return false;
                    }
                    Context context = this.f6rOkeW;
                    h32 h32Var = h32.YjE2wtb2;
                    h32Var.kYyJL6z.getClass();
                    if (!UI_ap.ul9uLJUM(context)) {
                        int i2 = s90.whjgU;
                        s90.HFMOOd6dn("Unable to initialize omid.");
                        return false;
                    }
                    l10 l10Var = zm0Var.ABtCvv;
                    l10Var.getClass();
                    if (((JSONObject) l10Var.AAWjF6fH).optBoolean((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Ttgigzj), true)) {
                        vQk05GH vqk05gh = this.whjgU;
                        UI_ap apVar = h32Var.kYyJL6z;
                        WebView f6rOkeW = zsVar.f6rOkeW();
                        apVar.getClass();
                        UI_ur0 ur0Var = (UI_ur0) UI_ap.K9OlLG(new Analytics_xm(vqk05gh, 24, f6rOkeW));
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.U9bDTX)).booleanValue()) {
                            da0 da0Var = this.l844Z;
                            String str = ur0Var != null ? "1" : "0";
                            Analytics_xm f6rOkeW2 = da0Var.f6rOkeW();
                            f6rOkeW2.kYyJL6z("omid_js_session_success", str);
                            f6rOkeW2.nccOKIk2y();
                        }
                        if (ur0Var == null) {
                            int i3 = s90.whjgU;
                            s90.HFMOOd6dn("Unable to create javascript session service.");
                            return false;
                        }
                        int i4 = s90.whjgU;
                        s90.UgSSdblux("Created omid javascript session service.");
                        this.UgSSdblux = ur0Var;
                        zsVar.tbvUv(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void whjgU() {
        UI_zs zsVar;
        try {
            UI_ur0 ur0Var = this.UgSSdblux;
            if (ur0Var == null || (zsVar = this.ul9uLJUM) == null) {
                return;
            }
            ArrayList u7AVZt5 = zsVar.u7AVZt5();
            int size = u7AVZt5.size();
            int i = 0;
            while (i < size) {
                Object obj = u7AVZt5.get(i);
                i++;
                h32.YjE2wtb2.kYyJL6z.getClass();
                UI_ap.VqSO4Lt(new UI_ut(ur0Var, 15, (View) obj));
            }
            zsVar.ezDzCv6("onSdkLoaded", r51.ETXmI);
        } catch (Throwable th) {
            throw th;
        }
    }
}
