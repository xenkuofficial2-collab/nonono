package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.eureka.keytools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_z60 implements Callable {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object l844Z;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ UI_z60(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
        this.l844Z = obj4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f6rOkeW) {
            case 0:
                Graphics_hp hpVar = (Graphics_hp) this.whjgU;
                in0 in0Var = (in0) this.ezDzCv6;
                zm0 zm0Var = (zm0) this.ul9uLJUM;
                JSONObject jSONObject = (JSONObject) this.l844Z;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, (ba0) hpVar.yzolvGg, "native-assets-loading-basic-start");
                }
                UI_u50 u50Var = new UI_u50();
                int optInt = jSONObject.optInt("template_id", -1);
                synchronized (u50Var) {
                    u50Var.f6rOkeW = optInt;
                }
                String optString = jSONObject.optString("custom_template_id");
                synchronized (u50Var) {
                    u50Var.O6GpiiET = optString;
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
                String optString2 = optJSONObject != null ? optJSONObject.optString("omid_partner_name") : null;
                synchronized (u50Var) {
                    u50Var.u7AVZt5 = optString2;
                }
                mn0 mn0Var = (mn0) in0Var.f6rOkeW.AAWjF6fH;
                if (!mn0Var.pCMOplmOO.contains(Integer.toString(u50Var.VqSO4Lt()))) {
                    int VqSO4Lt = u50Var.VqSO4Lt();
                    throw new dg0(1, H6OWkXZ5h.wZgCypW("Invalid template ID: ", VqSO4Lt, new StringBuilder(String.valueOf(VqSO4Lt).length() + 21)));
                }
                if (u50Var.VqSO4Lt() == 3) {
                    if (u50Var.HFMOOd6dn() == null) {
                        throw new dg0(1, "No custom template id for custom template ad response.");
                    }
                    if (!mn0Var.ADIKda.contains(u50Var.HFMOOd6dn())) {
                        throw new dg0(1, "Unexpected custom template id in the response.");
                    }
                }
                double optDouble = jSONObject.optDouble("rating", -1.0d);
                synchronized (u50Var) {
                    u50Var.qLct9R1Ik = optDouble;
                }
                String optString3 = jSONObject.optString("headline", null);
                if (zm0Var.HyZdy) {
                    h32 h32Var = h32.YjE2wtb2;
                    UI_d22 d22Var = h32Var.ezDzCv6;
                    Resources ezDzCv6 = h32Var.pCMOplmOO.ezDzCv6();
                    String string = ezDzCv6 != null ? ezDzCv6.getString(R.string.s7) : "Test Ad";
                    optString3 = lwH0w.LyrUgTu(string, " : ", optString3, new StringBuilder(String.valueOf(string).length() + 3 + String.valueOf(optString3).length()));
                }
                u50Var.wZgCypW("headline", optString3);
                u50Var.wZgCypW("body", jSONObject.optString("body", null));
                u50Var.wZgCypW("call_to_action", jSONObject.optString("call_to_action", null));
                u50Var.wZgCypW("store", jSONObject.optString("store", null));
                u50Var.wZgCypW("price", jSONObject.optString("price", null));
                u50Var.wZgCypW("advertiser", jSONObject.optString("advertiser", null));
                return u50Var;
            case 1:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && (bundle = ((pn) this.whjgU).O6GpiiET) != null) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    bundle.putLong("http-response-ready", System.currentTimeMillis());
                }
                return new jd0((nd0) ((vo0) this.ezDzCv6).QVd7WzeM.get(), (JSONObject) ((vo0) this.ul9uLJUM).QVd7WzeM.get(), (qn) ((vo0) this.l844Z).QVd7WzeM.get());
            case 2:
                Iterator it = ((ArrayList) this.whjgU).iterator();
                while (true) {
                    Object obj = this.ezDzCv6;
                    if (!it.hasNext()) {
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && (bundle2 = (Bundle) this.ul9uLJUM) != null) {
                            Bundle bundle3 = (Bundle) this.l844Z;
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            long currentTimeMillis = System.currentTimeMillis();
                            if (obj instanceof Bundle) {
                                bundle2.putLong("client-signals-end", currentTimeMillis);
                                bundle2.putBundle("client_sig_latency_key", bundle3);
                            } else {
                                bundle2.putLong("gms-signals-end", currentTimeMillis);
                                bundle2.putBundle("gms_sig_latency_key", bundle3);
                            }
                        }
                        return obj;
                    }
                    qk0 qk0Var = (qk0) ((h2YQEP) it.next()).get();
                    if (qk0Var != null) {
                        qk0Var.wZgCypW(obj);
                    }
                }
                break;
            case 3:
                View view = (View) this.ul9uLJUM;
                Activity activity = (Activity) this.l844Z;
                UI_pz0 pz0Var = (UI_pz0) this.whjgU;
                Context context = (Context) this.ezDzCv6;
                f11 f11Var = pz0Var.ul9uLJUM;
                UI_iu0 whjgU = pz0Var.f6rOkeW.whjgU();
                if (whjgU == null) {
                    f11Var.whjgU(15004);
                    return "";
                }
                String pCMOplmOO = whjgU.pCMOplmOO(context, view, activity);
                if (pCMOplmOO != null) {
                    return pCMOplmOO;
                }
                f11Var.whjgU(15007);
                return "";
            case 4:
                UI_pz0 pz0Var2 = (UI_pz0) this.whjgU;
                Context context2 = (Context) this.ezDzCv6;
                String str = (String) this.ul9uLJUM;
                View view2 = (View) this.l844Z;
                f11 f11Var2 = pz0Var2.ul9uLJUM;
                UI_iu0 whjgU2 = pz0Var2.f6rOkeW.whjgU();
                if (whjgU2 == null) {
                    f11Var2.whjgU(15004);
                    return "";
                }
                String AAWjF6fH = whjgU2.AAWjF6fH(context2, str, view2, null);
                if (AAWjF6fH != null) {
                    return AAWjF6fH;
                }
                f11Var2.whjgU(15008);
                return "";
            case 5:
                View view3 = (View) this.ul9uLJUM;
                Activity activity2 = (Activity) this.l844Z;
                UI_vz0 vz0Var = (UI_vz0) this.whjgU;
                Context context3 = (Context) this.ezDzCv6;
                HashMap hashMap = new HashMap();
                vz0Var.HFMOOd6dn.UgSSdblux(20106, new UI_b3zS3vS(vz0Var, hashMap, context3, view3, (Object) activity2, 6));
                String QVd7WzeM = vz0Var.QVd7WzeM(hashMap);
                hashMap.clear();
                return QVd7WzeM;
            case 6:
                UI_vz0 vz0Var2 = (UI_vz0) this.whjgU;
                Context context4 = (Context) this.ezDzCv6;
                String str2 = (String) this.ul9uLJUM;
                View view4 = (View) this.l844Z;
                HashMap hashMap2 = new HashMap();
                vz0Var2.HFMOOd6dn.UgSSdblux(20106, new UI_b3zS3vS(vz0Var2, hashMap2, context4, view4, (Object) str2, 5));
                String QVd7WzeM2 = vz0Var2.QVd7WzeM(hashMap2);
                hashMap2.clear();
                return QVd7WzeM2;
            default:
                ((i01) this.whjgU).f6rOkeW.f6rOkeW((hx0) this.ezDzCv6, (byte[]) this.ul9uLJUM, (byte[]) this.l844Z);
                return null;
        }
    }
}
