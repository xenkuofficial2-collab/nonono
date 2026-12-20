package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class PoseTrack_vg implements yg {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public PoseTrack_vg(UI_d50 d50Var, View view) {
        this.f6rOkeW = 3;
        this.whjgU = new WeakReference(d50Var);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.r9phQ)).booleanValue()) {
            this.ezDzCv6 = new WeakReference(view);
        } else {
            this.ezDzCv6 = new WeakReference(null);
        }
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        kh khVar;
        String str;
        switch (this.f6rOkeW) {
            case 0:
                UI_zs zsVar = (UI_zs) obj;
                xg.whjgU(map, (c40) this.whjgU);
                String str2 = (String) map.get("u");
                if (str2 == null) {
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("URL missing from click GMSG.");
                    return;
                }
                sw swVar = (sw) this.ezDzCv6;
                v71 rj2oTU = v71.rj2oTU(xg.f6rOkeW(zsVar, str2));
                int i2 = 0;
                wg wgVar = new wg(swVar, str2, i2);
                jq jqVar = kq.f6rOkeW;
                g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(rj2oTU, wgVar, jqVar);
                nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, i2, new UI_ld9AgrP2i(24, zsVar)), jqVar);
                return;
            case 1:
                Map map2 = (Map) this.ezDzCv6;
                h32 h32Var = h32.YjE2wtb2;
                Analytics_lp lpVar = h32Var.u7AVZt5;
                Analytics_lp lpVar2 = h32Var.u7AVZt5;
                Context context = (Context) this.whjgU;
                if (lpVar.f6rOkeW(context)) {
                    String str3 = (String) map.get("eventName");
                    String str4 = (String) map.get("eventId");
                    int hashCode = str3.hashCode();
                    if (hashCode != 94399) {
                        if (hashCode != 94401) {
                            if (hashCode == 94407 && str3.equals("_ai")) {
                                Map map3 = (Map) map2.get("_ai");
                                lpVar2.getClass();
                                lpVar2.pCMOplmOO(context, "_ai", str4, Analytics_lp.UgSSdblux(map3));
                                return;
                            }
                        } else if (str3.equals("_ac")) {
                            Map map4 = (Map) map2.get("_ac");
                            lpVar2.getClass();
                            lpVar2.pCMOplmOO(context, "_ac", str4, Analytics_lp.UgSSdblux(map4));
                            return;
                        }
                    } else if (str3.equals("_aa")) {
                        lpVar2.pCMOplmOO(context, "_aa", str4, null);
                        return;
                    }
                    int i3 = s90.whjgU;
                    s90.ul9uLJUM("logScionEvent gmsg contained unsupported eventName");
                    return;
                }
                return;
            case 2:
                String str5 = (String) map.get("id");
                String str6 = (String) map.get("fail");
                String str7 = (String) map.get("fail_reason");
                String str8 = (String) map.get("fail_stack");
                String str9 = (String) map.get("result");
                if (true == TextUtils.isEmpty(str8)) {
                    str7 = "Unknown Fail Reason.";
                }
                String concat = TextUtils.isEmpty(str8) ? "" : "\n".concat(String.valueOf(str8));
                synchronized (this.whjgU) {
                    try {
                        khVar = (kh) ((HashMap) this.ezDzCv6).remove(str5);
                    } catch (JSONException e) {
                        khVar.efpUr(e.getMessage());
                    } finally {
                    }
                    if (khVar == null) {
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 50);
                        sb.append("Received result for unexpected method invocation: ");
                        sb.append(str5);
                        String sb2 = sb.toString();
                        int i4 = s90.whjgU;
                        s90.HFMOOd6dn(sb2);
                        return;
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + concat.length());
                        sb3.append(str7);
                        sb3.append(concat);
                        khVar.efpUr(sb3.toString());
                        return;
                    }
                    if (str9 == null) {
                        khVar.whjgU(null);
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str9);
                    if (s90.whjgU()) {
                        String jSONObject2 = jSONObject.toString(2);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(jSONObject2).length() + 13);
                        sb4.append("Result GMSG: ");
                        sb4.append(jSONObject2);
                        s90.f6rOkeW(sb4.toString());
                    }
                    khVar.whjgU(jSONObject);
                    return;
                }
            case 3:
                UI_d50 d50Var = (UI_d50) ((WeakReference) this.whjgU).get();
                if (d50Var == null) {
                    return;
                }
                d50Var.wZgCypW.wZgCypW();
                qc qcVar = PoseTrack_tc.r9phQ;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    View view = (View) ((WeakReference) this.ezDzCv6).get();
                    zm0 zm0Var = d50Var.qLct9R1Ik;
                    f60 f60Var = d50Var.HyZdy;
                    f60Var.getClass();
                    if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() || view == null) {
                        return;
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (parent == null) {
                            str = "0";
                        } else if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                            str = "1";
                        } else {
                            parent = parent.getParent();
                        }
                    }
                    Analytics_xm f6rOkeW = f60Var.f6rOkeW.f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "hcp");
                    f6rOkeW.kYyJL6z("hcp", str);
                    f6rOkeW.rj2oTU(zm0Var);
                    f6rOkeW.nccOKIk2y();
                    return;
                }
                return;
            case 4:
                UI_h60 h60Var = (UI_h60) this.whjgU;
                try {
                    h60Var.LyrUgTu = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    int i5 = s90.whjgU;
                    s90.ul9uLJUM("Failed to call parse unconfirmedClickTimestamp.");
                }
                fg fgVar = (fg) this.ezDzCv6;
                h60Var.yzolvGg = (String) map.get("id");
                String str10 = (String) map.get("asset_id");
                if (fgVar == null) {
                    int i6 = s90.whjgU;
                    s90.ezDzCv6("Received unconfirmed click but UnconfirmedClickListener Net_is null.");
                    return;
                }
                try {
                    Parcel ZcicS = fgVar.ZcicS();
                    ZcicS.writeString(str10);
                    fgVar.WAs82OgJ(ZcicS, 1);
                    return;
                } catch (RemoteException e2) {
                    s90.ADIKda(e2, "#007 Could not call remote method.");
                    return;
                }
            case 5:
                UI_q80 q80Var = (UI_q80) this.whjgU;
                UI_zs zsVar2 = (UI_zs) this.ezDzCv6;
                ox oxVar = q80Var.ADIKda;
                synchronized (oxVar) {
                    oxVar.QVd7WzeM.add(zsVar2);
                    kx kxVar = oxVar.ADIKda;
                    zsVar2.f14kZkD("/updateActiveView", kxVar.l844Z);
                    zsVar2.f14kZkD("/untrackActiveViewUnit", kxVar.UgSSdblux);
                }
                return;
            default:
                UI_zs zsVar3 = (UI_zs) obj;
                String str11 = (String) map.get("u");
                if (str11 == null) {
                    int i7 = s90.whjgU;
                    s90.HFMOOd6dn("URL missing from httpTrack GMSG.");
                    return;
                }
                zm0 IexGxNR = zsVar3.IexGxNR();
                if (IexGxNR != null && !IexGxNR.nATouEU) {
                    ((rq0) this.whjgU).whjgU(str11, IexGxNR.qKXwb9, null, null);
                    return;
                }
                bn0 QsFrG = zsVar3.QsFrG();
                if (QsFrG == null) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                    return;
                }
                be0 be0Var = (be0) this.ezDzCv6;
                h32.YjE2wtb2.QVd7WzeM.getClass();
                HRz2F9a hRz2F9a = new HRz2F9a(2, System.currentTimeMillis(), QsFrG.whjgU, str11);
                be0Var.getClass();
                be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
                return;
        }
    }

    public void whjgU(String str, kh khVar) {
        synchronized (this.whjgU) {
            ((HashMap) this.ezDzCv6).put(str, khVar);
        }
    }

    public PoseTrack_vg() {
        this.f6rOkeW = 2;
        this.whjgU = new Object();
        this.ezDzCv6 = new HashMap();
    }

    public /* synthetic */ PoseTrack_vg(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }
}
