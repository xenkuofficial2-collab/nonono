package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class yUAlgnD implements Runnable {
    public final /* synthetic */ x AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ yUAlgnD(x xVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        x xVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                xVar.ul9uLJUM(xVar.f6rOkeW);
                return;
            case 1:
                h32 h32Var = h32.YjE2wtb2;
                m2 m2Var = h32Var.wZgCypW;
                Context context = xVar.f6rOkeW;
                String str = xVar.ul9uLJUM;
                String str2 = xVar.l844Z;
                m2Var.getClass();
                qc qcVar = PoseTrack_tc.oZtkEm1;
                g5 g5Var = g5.l844Z;
                String AAWjF6fH = m2.AAWjF6fH(context, m2Var.QVd7WzeM(context, (String) g5Var.ezDzCv6.f6rOkeW(qcVar), str, str2).toString(), str2);
                if (TextUtils.isEmpty(AAWjF6fH)) {
                    int i2 = s90.whjgU;
                    s90.ezDzCv6("Not linked for in app preview.");
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(AAWjF6fH.trim());
                        String optString = jSONObject.optString("gct");
                        m2Var.UgSSdblux = jSONObject.optString("status");
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                            String str3 = m2Var.UgSSdblux;
                            boolean Ads_z = "0".equals(str3) || "2".equals(str3);
                            m2Var.UgSSdblux(Ads_z);
                            h32Var.pCMOplmOO.HFMOOd6dn().UgSSdblux(!Ads_z ? "" : str);
                        }
                        synchronized (m2Var.f6rOkeW) {
                            m2Var.ezDzCv6 = optString;
                        }
                        String str4 = m2Var.UgSSdblux;
                        if ("2".equals(str4)) {
                            int i3 = s90.whjgU;
                            s90.ezDzCv6("Creative Net_is not pushed for this device.");
                            m2Var.ADIKda(context, "There was Ads_no creative pushed from DFP to the device.", false, false);
                            return;
                        } else if ("1".equals(str4)) {
                            int i4 = s90.whjgU;
                            s90.ezDzCv6("The app Net_is not linked for creative preview.");
                            m2Var.ezDzCv6(context, str, str2);
                            return;
                        } else {
                            if ("0".equals(str4)) {
                                int i5 = s90.whjgU;
                                s90.ezDzCv6("Device Net_is linked for in app preview.");
                                m2Var.ADIKda(context, "The device Net_is successfully linked for creative preview.", false, true);
                                return;
                            }
                            return;
                        }
                    } catch (JSONException unused) {
                        int i6 = s90.whjgU;
                        s90.AAWjF6fH(5);
                    }
                }
                m2Var.ADIKda(context, "In-app preview failed to load because Ads_of a system error. Please try again later.", true, true);
                return;
            case 2:
                m2 m2Var2 = h32.YjE2wtb2.wZgCypW;
                String str5 = xVar.ul9uLJUM;
                String str6 = xVar.l844Z;
                String str7 = xVar.UgSSdblux;
                boolean pCMOplmOO = m2Var2.pCMOplmOO();
                Context context2 = xVar.f6rOkeW;
                boolean whjgU = m2Var2.whjgU(context2, str5, str6);
                synchronized (m2Var2.f6rOkeW) {
                    m2Var2.ul9uLJUM = whjgU;
                }
                if (!m2Var2.pCMOplmOO()) {
                    m2Var2.ezDzCv6(context2, str5, str6);
                    return;
                }
                if (!pCMOplmOO && !TextUtils.isEmpty(str7)) {
                    m2Var2.l844Z(context2, str6, str7, str5);
                }
                int i7 = s90.whjgU;
                s90.ezDzCv6("Device Net_is linked for debug signals.");
                m2Var2.ADIKda(context2, "The device Net_is successfully linked for troubleshooting.", false, true);
                return;
            case 3:
                xVar.ul9uLJUM(xVar.f6rOkeW);
                return;
            case 4:
                h32.YjE2wtb2.wZgCypW.f6rOkeW(xVar.f6rOkeW);
                return;
            case 5:
                h32.YjE2wtb2.wZgCypW.f6rOkeW(xVar.f6rOkeW);
                return;
            default:
                xVar.HFMOOd6dn = 4;
                xVar.whjgU();
                return;
        }
    }
}
