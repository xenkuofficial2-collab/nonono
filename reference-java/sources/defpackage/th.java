package defpackage;

import android.net.Uri;
import android.os.Parcel;
import java.Ads_io.InputStreamReader;
import java.Ads_io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class th implements o71 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public th(kx0 kx0Var) {
        this.f6rOkeW = 14;
        Objects.requireNonNull(kx0Var);
        this.whjgU = kx0Var;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        int length;
        bq1 bq1Var;
        h71 vnhhF08tq;
        fo0 fo0Var;
        wl0 wl0Var;
        int i = 7;
        int i2 = 3;
        int i3 = 2;
        int i4 = 5;
        int i5 = 0;
        int i6 = 1;
        switch (this.f6rOkeW) {
            case 0:
                rh rhVar = (rh) obj;
                pq pqVar = new pq();
                Ads_sh shVar = new Ads_sh(this, pqVar);
                ph phVar = (ph) this.whjgU;
                Parcel ZcicS = rhVar.ZcicS();
                o8.ezDzCv6(ZcicS, phVar);
                o8.l844Z(ZcicS, shVar);
                rhVar.MknLd6D(ZcicS, 2);
                return pqVar;
            case 1:
                zo zoVar = (zo) this.whjgU;
                Map map = (Map) obj;
                zoVar.getClass();
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            JSONArray optJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                            if (optJSONArray != null) {
                                Object obj2 = zoVar.pCMOplmOO;
                                synchronized (obj2) {
                                    try {
                                        length = optJSONArray.length();
                                        synchronized (obj2) {
                                            bq1Var = (bq1) zoVar.whjgU.get(str);
                                        }
                                    } finally {
                                    }
                                }
                                if (bq1Var == null) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
                                    sb.append("Cannot find the corresponding resource object for ");
                                    sb.append(str);
                                    EffectDef_bapWYK.rGxYDgGQl(sb.toString());
                                } else {
                                    for (int i7 = 0; i7 < length; i7++) {
                                        String string = optJSONArray.getJSONObject(i7).getString("threat_type");
                                        bq1Var.whjgU();
                                        ((cq1) bq1Var.AAWjF6fH).rDKpR1(string);
                                    }
                                    zoVar.UgSSdblux |= length > 0;
                                }
                            }
                        }
                    } catch (JSONException unused) {
                        if (((Boolean) me.f6rOkeW.udFZ2CUi()).booleanValue()) {
                            int Ads_i8 = s90.whjgU;
                            s90.AAWjF6fH(3);
                        }
                        return PoseTrack_fr1.j8bBm6Bc(new Exception("Safebrowsing report transmission failed."));
                    }
                }
                if (zoVar.UgSSdblux) {
                    synchronized (zoVar.pCMOplmOO) {
                        ip1 ip1Var = zoVar.f6rOkeW;
                        ip1Var.whjgU();
                        ((jq1) ip1Var.AAWjF6fH).DeqBrqJkz(10);
                    }
                }
                boolean Ads_z = zoVar.UgSSdblux;
                if (!(Ads_z && zoVar.HFMOOd6dn.wZgCypW) && (!(zoVar.QVd7WzeM && zoVar.HFMOOd6dn.LyrUgTu) && (Ads_z || !zoVar.HFMOOd6dn.ETXmI))) {
                    return c81.AAWjF6fH;
                }
                synchronized (zoVar.pCMOplmOO) {
                    try {
                        for (bq1 bq1Var2 : zoVar.whjgU.values()) {
                            ip1 ip1Var2 = zoVar.f6rOkeW;
                            cq1 cq1Var = (cq1) bq1Var2.ezDzCv6();
                            ip1Var2.whjgU();
                            ((jq1) ip1Var2.AAWjF6fH).lfEweIeJ(cq1Var);
                        }
                        ip1 ip1Var3 = zoVar.f6rOkeW;
                        ArrayList arrayList = zoVar.ezDzCv6;
                        ip1Var3.whjgU();
                        ((jq1) ip1Var3.AAWjF6fH).jFnKp(arrayList);
                        ArrayList arrayList2 = zoVar.ul9uLJUM;
                        ip1Var3.whjgU();
                        ((jq1) ip1Var3.AAWjF6fH).HyZdy(arrayList2);
                        if (((Boolean) me.f6rOkeW.udFZ2CUi()).booleanValue()) {
                            String nccOKIk2y = ((jq1) ip1Var3.AAWjF6fH).nccOKIk2y();
                            String wG8XtF = ((jq1) ip1Var3.AAWjF6fH).wG8XtF();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(nccOKIk2y).length() + 38 + String.valueOf(wG8XtF).length() + 15);
                            sb2.append("Sending SB report\n  url: ");
                            sb2.append(nccOKIk2y);
                            sb2.append("\n  clickUrl: ");
                            sb2.append(wG8XtF);
                            sb2.append("\n  resources: \n");
                            StringBuilder sb3 = new StringBuilder(sb2.toString());
                            for (cq1 cq1Var2 : Collections.unmodifiableList(((jq1) ip1Var3.AAWjF6fH).efpUr())) {
                                sb3.append("    [");
                                sb3.append(cq1Var2.efpUr());
                                sb3.append("] ");
                                sb3.append(cq1Var2.nccOKIk2y());
                            }
                            EffectDef_bapWYK.rGxYDgGQl(sb3.toString());
                        }
                        ba f6rOkeW = new ld(zoVar.l844Z).f6rOkeW(1, zoVar.HFMOOd6dn.AAWjF6fH, null, ((jq1) ip1Var3.ezDzCv6()).whjgU());
                        if (((Boolean) me.f6rOkeW.udFZ2CUi()).booleanValue()) {
                            f6rOkeW.ADIKda.l844Z(UI_Xmx261.AAWjF6fH, kq.f6rOkeW);
                        }
                        vnhhF08tq = PoseTrack_fr1.vnhhF08tq(f6rOkeW, xUr1Qlpx.l844Z, kq.pCMOplmOO);
                    } finally {
                    }
                }
                return vnhhF08tq;
            case 2:
                String str2 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UVOsn2il);
                Uri.Builder builder = (Uri.Builder) this.whjgU;
                builder.appendQueryParameter(str2, "12");
                return PoseTrack_fr1.YjE2wtb2(builder.toString());
            case 3:
                ((Graphics_VfGLH9F) this.whjgU).efpUr((Throwable) obj);
                return c81.AAWjF6fH;
            case 4:
                return ((zc0) this.whjgU).HFMOOd6dn((pn) obj);
            case 5:
                cd0 cd0Var = (cd0) obj;
                return PoseTrack_fr1.YjE2wtb2(new in0(new UI_c30(i, ((mc0) this.whjgU).ezDzCv6), PoseTrack_BwRocq.ETXmI(new InputStreamReader(cd0Var.f6rOkeW), cd0Var.whjgU.O6GpiiET)));
            case 6:
                pc0 pc0Var = (pc0) this.whjgU;
                return PoseTrack_fr1.YjE2wtb2(new in0(new UI_c30(i, pc0Var.ul9uLJUM), PoseTrack_BwRocq.ETXmI(new StringReader(((JSONObject) obj).toString()), pc0Var.wZgCypW)));
            case 7:
                String str3 = (String) obj;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str4 = (String) this.whjgU;
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put("response", jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return PoseTrack_fr1.YjE2wtb2(jSONObject);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            case 8:
                zh0 zh0Var = (zh0) this.whjgU;
                Throwable th = (Throwable) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tPiw8)).booleanValue()) {
                    rk0 rk0Var = (rk0) zh0Var.ezDzCv6;
                    eq eqVar = h32.YjE2wtb2.pCMOplmOO;
                    int ul9uLJUM = rk0Var.ul9uLJUM();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(ul9uLJUM).length() + 22);
                    sb4.append("OptionalSignalTimeout:");
                    sb4.append(ul9uLJUM);
                    eqVar.ul9uLJUM(sb4.toString(), th);
                }
                return c81.AAWjF6fH;
            case 9:
                Throwable th2 = (Throwable) obj;
                String str5 = "";
                ((al0) this.whjgU).ezDzCv6.f6rOkeW(new UI_n50(16, th2));
                return PoseTrack_fr1.YjE2wtb2(th2 instanceof SecurityException ? new qi0(str5, i3, i6) : th2 instanceof IllegalStateException ? new qi0(str5, i2, i6) : th2 instanceof IllegalArgumentException ? new qi0(str5, 4, i6) : th2 instanceof TimeoutException ? new qi0(str5, i4, i6) : new qi0(str5, i5, i6));
            case 10:
                return PoseTrack_fr1.YjE2wtb2(new ci0((String) ((ni0) this.whjgU).ezDzCv6, i4));
            case 11:
                GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.whjgU;
                lo0 lo0Var = (lo0) obj;
                if (lo0Var == null || (fo0Var = lo0Var.f6rOkeW) == null || (wl0Var = lo0Var.whjgU) == null) {
                    throw new gc0(1, "Empty prefetch");
                }
                ib nccOKIk2y2 = nb.nccOKIk2y();
                gb efpUr = hb.efpUr();
                efpUr.whjgU();
                ((hb) efpUr.AAWjF6fH).wG8XtF();
                kb efpUr2 = kb.efpUr();
                efpUr.whjgU();
                ((hb) efpUr.AAWjF6fH).YjE2wtb2(efpUr2);
                nccOKIk2y2.whjgU();
                ((nb) nccOKIk2y2.AAWjF6fH).efpUr((hb) efpUr.ezDzCv6());
                fo0Var.f6rOkeW.f6rOkeW().UgSSdblux.ul9uLJUM((nb) nccOKIk2y2.ezDzCv6());
                return oJUnVTXYQ.rGxYDgGQl(fo0Var, wl0Var.whjgU);
            case 12:
                cs0 cs0Var = (cs0) this.whjgU;
                Exception exc = (Exception) obj;
                synchronized (cs0Var) {
                    cs0Var.whjgU = true;
                    throw exc;
                }
            case 13:
                return PoseTrack_fr1.YjE2wtb2(((qo0) this.whjgU).wZgCypW(obj));
            case 14:
                UI_ix0 ix0Var = (UI_ix0) obj;
                if (ix0Var != null) {
                    return PoseTrack_fr1.YjE2wtb2(ix0Var);
                }
                kx0 kx0Var = (kx0) this.whjgU;
                kx0Var.UgSSdblux.whjgU(51);
                return PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(PoseTrack_fr1.IexGxNR(new jx0(kx0Var, kx0Var.HFMOOd6dn), kx0Var.l844Z)), M5e2D.wZgCypW, t71.ADIKda);
            case 15:
                i01 i01Var = ((UI_pz0) this.whjgU).whjgU;
                i01Var.getClass();
                o81 IexGxNR = PoseTrack_fr1.IexGxNR(new h01(i01Var, i5), i01Var.whjgU);
                i01Var.ezDzCv6.l844Z(15314, IexGxNR);
                return IexGxNR;
            default:
                return ((zz0) this.whjgU).ezDzCv6.ul9uLJUM();
        }
    }

    public /* synthetic */ th(cs0 cs0Var, yc0 yc0Var) {
        this.f6rOkeW = 12;
        this.whjgU = cs0Var;
    }

    public th(JCr8p jCr8p, ph phVar) {
        this.f6rOkeW = 0;
        this.whjgU = phVar;
    }

    public /* synthetic */ th(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
