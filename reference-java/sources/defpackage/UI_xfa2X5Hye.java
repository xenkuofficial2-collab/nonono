package defpackage;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_xfa2X5Hye implements o71 {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ UI_xfa2X5Hye(b80 b80Var, String str, JSONObject jSONObject) {
        this.f6rOkeW = 3;
        this.whjgU = b80Var;
        this.ul9uLJUM = str;
        this.ezDzCv6 = jSONObject;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        ba0 ba0Var;
        switch (this.f6rOkeW) {
            case 0:
                Ads_gRs0vE grs0ve = (Ads_gRs0vE) this.whjgU;
                b80[] b80VarArr = (b80[]) this.ezDzCv6;
                String str = (String) this.ul9uLJUM;
                b80 b80Var = (b80) obj;
                b80VarArr[0] = b80Var;
                Context context = grs0ve.QVd7WzeM;
                UI_ym ymVar = grs0ve.VqSO4Lt;
                Map map = ymVar.AAWjF6fH;
                JSONObject JDp16 = EffectDef_sZJ9jWcP.JDp16(context, map, map, ymVar.ADIKda, null);
                JSONObject wG8XtF = EffectDef_sZJ9jWcP.wG8XtF(grs0ve.QVd7WzeM, grs0ve.VqSO4Lt.ADIKda);
                JSONObject YjE2wtb2 = EffectDef_sZJ9jWcP.YjE2wtb2(grs0ve.VqSO4Lt.ADIKda);
                JSONObject wDcZsq = EffectDef_sZJ9jWcP.wDcZsq(grs0ve.QVd7WzeM, grs0ve.VqSO4Lt.ADIKda);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("asset_view_signal", JDp16);
                jSONObject.put("ad_view_signal", wG8XtF);
                jSONObject.put("scroll_view_signal", YjE2wtb2);
                jSONObject.put("lock_screen_signal", wDcZsq);
                if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
                    jSONObject.put("click_signal", EffectDef_sZJ9jWcP.lfEweIeJ(null, grs0ve.QVd7WzeM, grs0ve.rj2oTU, grs0ve.qLct9R1Ik));
                }
                return b80Var.f6rOkeW(str, jSONObject);
            case 1:
                ez ezVar = (ez) this.whjgU;
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) this.ezDzCv6;
                h2YQEP h2yqep = (h2YQEP) this.ul9uLJUM;
                xy xyVar = (xy) obj;
                ezVar.getClass();
                if (xyVar != null) {
                    vfGLH9F.mo311rGxYDgGQl(xyVar);
                }
                return PoseTrack_fr1.DeqBrqJkz(h2yqep, ((Long) qe.f6rOkeW.udFZ2CUi()).longValue(), TimeUnit.MILLISECONDS, ezVar.whjgU);
            case 2:
                Ads_n70 n70Var = (Ads_n70) this.whjgU;
                y4 y4Var = (y4) this.ezDzCv6;
                zo zoVar = (zo) this.ul9uLJUM;
                UI_zs f6rOkeW = n70Var.ezDzCv6.f6rOkeW(c12.f6rOkeW(), null, null);
                fa faVar = new fa(f6rOkeW);
                n70Var.f6rOkeW(f6rOkeW, y4Var, zoVar);
                f6rOkeW.WfEYtijf().K9OlLG = new Billing_jm(5, faVar);
                f6rOkeW.loadUrl((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.XgjyEkhlX));
                return faVar;
            case 3:
                b80 b80Var2 = (b80) this.whjgU;
                String str2 = (String) this.ul9uLJUM;
                JSONObject jSONObject2 = (JSONObject) this.ezDzCv6;
                UI_zs zsVar = (UI_zs) obj;
                PoseTrack_vg vgVar = b80Var2.pCMOplmOO;
                vgVar.getClass();
                pq pqVar = new pq();
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                String uuid = UUID.randomUUID().toString();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nW0wwj)).booleanValue()) {
                    vgVar.whjgU(uuid, new ih(vgVar, new WeakReference(pqVar), str2));
                } else {
                    vgVar.whjgU(uuid, new jh(vgVar, pqVar));
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", uuid);
                    jSONObject3.put("args", jSONObject2);
                    zsVar.whjgU(str2, jSONObject3);
                } catch (Exception e) {
                    boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.H46R4CHOz)).booleanValue();
                    if (booleanValue) {
                        synchronized (vgVar.whjgU) {
                            ((HashMap) vgVar.ezDzCv6).remove(uuid);
                        }
                    }
                    String str3 = true != booleanValue ? "rl_exception" : "rl_exception_cleanup";
                    da0 da0Var = h32.YjE2wtb2.pCMOplmOO.ADIKda;
                    if (da0Var != null) {
                        Analytics_xm f6rOkeW2 = da0Var.f6rOkeW();
                        f6rOkeW2.kYyJL6z("action", str3);
                        f6rOkeW2.kYyJL6z("fn", str2);
                        f6rOkeW2.rDKpR1();
                    }
                    pqVar.whjgU(e);
                }
                return pqVar;
            case 4:
                we0 we0Var = (we0) this.whjgU;
                zm0 zm0Var = (zm0) this.ezDzCv6;
                in0 in0Var = (in0) this.ul9uLJUM;
                ba0 ba0Var2 = we0Var.ADIKda;
                qc qcVar = PoseTrack_tc.IiCqZky;
                Ads_sc scVar = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var2, "rendering-webview-creation-start");
                }
                r80 r80Var = we0Var.whjgU;
                mn0 mn0Var = we0Var.ezDzCv6;
                final UI_zs f6rOkeW3 = r80Var.f6rOkeW(mn0Var.UgSSdblux, zm0Var, (bn0) in0Var.whjgU.AAWjF6fH);
                f6rOkeW3.jdqpC(zm0Var.A05T2PMh);
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var2, "rendering-webview-creation-end");
                }
                pq pqVar2 = new pq();
                fv fvVar = we0Var.f6rOkeW;
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(in0Var, zm0Var, (String) null);
                vQk05GH vqk05gh = we0Var.l844Z;
                boolean Ads_z = we0Var.HFMOOd6dn;
                ah ahVar = we0Var.UgSSdblux;
                dv dvVar = new dv(fvVar.ezDzCv6, fvVar.ul9uLJUM, m1A8Hm7, new WorkMgr_UtE8I3HR0(new Ads_ye0(vqk05gh, pqVar2, zm0Var, f6rOkeW3, mn0Var, Ads_z, ahVar, we0Var.pCMOplmOO, we0Var.AAWjF6fH), 22, f6rOkeW3), new yvIgG(zm0Var.vm8bbaTX, 4));
                or1 or1Var = dvVar.rDKpR1;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var2, "rendering-ad-component-creation-end");
                }
                UI_q80 q80Var = (UI_q80) or1Var.ul9uLJUM();
                if (true != Ads_z) {
                    ahVar = null;
                }
                final int i = 0;
                q80Var.f6rOkeW(f6rOkeW3, false, ahVar, ba0Var2);
                pqVar2.f6rOkeW(dvVar);
                ((p10) dvVar.rj2oTU.ul9uLJUM()).ojng3(new q10() { // from class: ve0
                    @Override // defpackage.q10
                    public final /* synthetic */ void mGCpGuKJ() {
                        int i2 = i;
                        UI_zs zsVar2 = f6rOkeW3;
                        switch (i2) {
                            case 0:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 1:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 2:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            default:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                        }
                    }
                }, kq.pCMOplmOO);
                dn0 dn0Var = zm0Var.rj2oTU;
                String str4 = dn0Var.f6rOkeW;
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() && ((UI_ke0) dvVar.qLct9R1Ik.ul9uLJUM()).f6rOkeW()) {
                    str4 = yt.f6rOkeW(str4, yt.whjgU(zm0Var));
                }
                return PoseTrack_fr1.vnhhF08tq(UI_q80.whjgU(f6rOkeW3, dn0Var.whjgU, str4, ba0Var2, (kp0) fvVar.UgSSdblux.ul9uLJUM()), new m00(1, f6rOkeW3, zm0Var, dvVar), we0Var.ul9uLJUM);
            case 5:
                df0 df0Var = (df0) this.whjgU;
                in0 in0Var2 = (in0) this.ezDzCv6;
                zm0 zm0Var2 = (zm0) this.ul9uLJUM;
                Executor executor = df0Var.l844Z;
                ba0 ba0Var3 = df0Var.HFMOOd6dn;
                qc qcVar2 = PoseTrack_tc.IiCqZky;
                Ads_sc scVar2 = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var3, "rendering-webview-creation-start");
                }
                Context context2 = df0Var.whjgU;
                c12 yzolvGg = EffectDef_b7ZaW2Sr.yzolvGg(context2, zm0Var2.O6GpiiET);
                final UI_zs f6rOkeW4 = df0Var.ezDzCv6.f6rOkeW(yzolvGg, zm0Var2, (bn0) in0Var2.whjgU.AAWjF6fH);
                f6rOkeW4.jdqpC(zm0Var2.A05T2PMh);
                View f6rOkeW5 = (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.eG3dD)).booleanValue() && zm0Var2.M2b6zB) ? UI_py.f6rOkeW(context2, f6rOkeW4.EdgpIq(), zm0Var2) : new UI_t80(context2, f6rOkeW4.EdgpIq(), (x) df0Var.UgSSdblux.apply(zm0Var2));
                if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var3, "rendering-webview-creation-end");
                }
                hv hvVar = df0Var.f6rOkeW;
                UI_gv gvVar = new UI_gv(hvVar.ul9uLJUM, hvVar.l844Z, new Net_M1A8Hm7(in0Var2, zm0Var2, (String) null), new UI_ktUO5n5xH(f6rOkeW5, f6rOkeW4, new UI_c30(4, f6rOkeW4), yzolvGg.VqSO4Lt ? new an0(-3, 0, true) : new an0(yzolvGg.yzolvGg, yzolvGg.AAWjF6fH, false)));
                or1 or1Var2 = gvVar.Nz1TwXGk;
                if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var3, "rendering-ad-component-creation-end");
                }
                ((UI_q80) or1Var2.ul9uLJUM()).f6rOkeW(f6rOkeW4, false, null, ba0Var3);
                p10 p10Var = (p10) gvVar.LjzdkTaiR.ul9uLJUM();
                final int i2 = 1;
                q10 q10Var = new q10() { // from class: ve0
                    @Override // defpackage.q10
                    public final /* synthetic */ void mGCpGuKJ() {
                        int i22 = i2;
                        UI_zs zsVar2 = f6rOkeW4;
                        switch (i22) {
                            case 0:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 1:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 2:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            default:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                        }
                    }
                };
                jq jqVar = kq.pCMOplmOO;
                p10Var.ojng3(q10Var, jqVar);
                dn0 dn0Var2 = zm0Var2.rj2oTU;
                String str5 = dn0Var2.f6rOkeW;
                if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() && ((UI_ke0) gvVar.O6GpiiET.ul9uLJUM()).f6rOkeW()) {
                    str5 = yt.f6rOkeW(str5, yt.whjgU(zm0Var2));
                }
                pq whjgU = UI_q80.whjgU(f6rOkeW4, dn0Var2.whjgU, str5, ba0Var3, (kp0) hvVar.ETXmI.ul9uLJUM());
                l81 l81Var = whjgU.ADIKda;
                if (zm0Var2.HyZdy) {
                    l81Var.l844Z(new jt(f6rOkeW4, 7), executor);
                }
                l81Var.l844Z(new UI_qs(df0Var, f6rOkeW4), executor);
                return PoseTrack_fr1.vnhhF08tq(whjgU, new N8jPnP9z(3, gvVar), jqVar);
            case 6:
                return PoseTrack_fr1.YjE2wtb2(UI_py.f6rOkeW(((UI_ze0) this.whjgU).whjgU, (View) this.ezDzCv6, (zm0) this.ul9uLJUM));
            case 7:
                return PoseTrack_fr1.YjE2wtb2(UI_py.f6rOkeW(((UI_gf0) this.whjgU).whjgU, (View) this.ezDzCv6, (zm0) this.ul9uLJUM));
            case 8:
                lf0 lf0Var = (lf0) this.whjgU;
                zm0 zm0Var3 = (zm0) this.ezDzCv6;
                in0 in0Var3 = (in0) this.ul9uLJUM;
                ba0 ba0Var4 = lf0Var.AAWjF6fH;
                qc qcVar3 = PoseTrack_tc.IiCqZky;
                Ads_sc scVar3 = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar3.f6rOkeW(qcVar3)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var4, "rendering-webview-creation-start");
                }
                r80 r80Var2 = lf0Var.ezDzCv6;
                mn0 mn0Var2 = lf0Var.ul9uLJUM;
                final UI_zs f6rOkeW6 = r80Var2.f6rOkeW(mn0Var2.UgSSdblux, zm0Var3, (bn0) in0Var3.whjgU.AAWjF6fH);
                f6rOkeW6.jdqpC(zm0Var3.A05T2PMh);
                if (((Boolean) scVar3.f6rOkeW(qcVar3)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var4, "rendering-webview-creation-end");
                }
                pq pqVar3 = new pq();
                kv kvVar = (kv) lf0Var.ETXmI;
                Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(in0Var3, zm0Var3, (String) null);
                Context context3 = lf0Var.whjgU;
                vQk05GH vqk05gh2 = lf0Var.UgSSdblux;
                boolean z2 = lf0Var.pCMOplmOO;
                ah ahVar2 = lf0Var.HFMOOd6dn;
                jv jvVar = new jv(kvVar.whjgU, kvVar.ezDzCv6, m1A8Hm72, new WorkMgr_UtE8I3HR0(new Ads_zlwsdO(context3, vqk05gh2, pqVar3, zm0Var3, f6rOkeW6, mn0Var2, z2, ahVar2, lf0Var.ADIKda, lf0Var.QVd7WzeM), 22, f6rOkeW6));
                or1 or1Var3 = jvVar.j8bBm6Bc;
                pqVar3.f6rOkeW(jvVar);
                if (((Boolean) scVar3.f6rOkeW(qcVar3)).booleanValue()) {
                    ba0Var = ba0Var4;
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var, "rendering-ad-component-creation-end");
                } else {
                    ba0Var = ba0Var4;
                }
                final int i3 = 2;
                ((p10) jvVar.qLct9R1Ik.ul9uLJUM()).ojng3(new q10() { // from class: ve0
                    @Override // defpackage.q10
                    public final /* synthetic */ void mGCpGuKJ() {
                        int i22 = i3;
                        UI_zs zsVar2 = f6rOkeW6;
                        switch (i22) {
                            case 0:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 1:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 2:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            default:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                        }
                    }
                }, kq.pCMOplmOO);
                dn0 dn0Var3 = zm0Var3.rj2oTU;
                String str6 = dn0Var3.f6rOkeW;
                if (((Boolean) scVar3.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() && ((UI_ke0) jvVar.VqSO4Lt.ul9uLJUM()).f6rOkeW()) {
                    str6 = yt.f6rOkeW(str6, yt.whjgU(zm0Var3));
                }
                UI_q80 q80Var2 = (UI_q80) or1Var3.ul9uLJUM();
                if (true != z2) {
                    ahVar2 = null;
                }
                q80Var2.f6rOkeW(f6rOkeW6, true, ahVar2, ba0Var);
                return PoseTrack_fr1.vnhhF08tq(UI_q80.whjgU(f6rOkeW6, dn0Var3.whjgU, str6, ba0Var, (kp0) kvVar.ADIKda.ul9uLJUM()), new m00(i3, f6rOkeW6, zm0Var3, jvVar), lf0Var.l844Z);
            case 9:
                UI_qf0 qf0Var = (UI_qf0) this.whjgU;
                in0 in0Var4 = (in0) this.ezDzCv6;
                zm0 zm0Var4 = (zm0) this.ul9uLJUM;
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() == 0) {
                    return PoseTrack_fr1.j8bBm6Bc(new gc0(3));
                }
                int i4 = ((mn0) in0Var4.f6rOkeW.AAWjF6fH).ETXmI;
                if (i4 <= 1) {
                    return PoseTrack_fr1.vnhhF08tq(qf0Var.ezDzCv6(in0Var4, zm0Var4, jSONArray.getJSONObject(0)), xUr1Qlpx.ETXmI, qf0Var.whjgU);
                }
                int length = jSONArray.length();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hRkZy9y4)).booleanValue()) {
                    qf0Var.UgSSdblux.whjgU("nsl", String.valueOf(length));
                }
                qf0Var.ul9uLJUM.f6rOkeW(Math.min(length, i4));
                ArrayList arrayList = new ArrayList(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    if (i5 < length) {
                        arrayList.add(qf0Var.ezDzCv6(in0Var4, zm0Var4, jSONArray.getJSONObject(i5)));
                    } else {
                        arrayList.add(PoseTrack_fr1.j8bBm6Bc(new gc0(3)));
                    }
                }
                return PoseTrack_fr1.YjE2wtb2(arrayList);
            default:
                lf0 lf0Var2 = (lf0) this.whjgU;
                zm0 zm0Var5 = (zm0) this.ezDzCv6;
                in0 in0Var5 = (in0) this.ul9uLJUM;
                ba0 ba0Var5 = lf0Var2.AAWjF6fH;
                qc qcVar4 = PoseTrack_tc.IiCqZky;
                Ads_sc scVar4 = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar4.f6rOkeW(qcVar4)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var5, "rendering-webview-creation-start");
                }
                r80 r80Var3 = lf0Var2.ezDzCv6;
                mn0 mn0Var3 = lf0Var2.ul9uLJUM;
                final UI_zs f6rOkeW7 = r80Var3.f6rOkeW(mn0Var3.UgSSdblux, zm0Var5, (bn0) in0Var5.whjgU.AAWjF6fH);
                f6rOkeW7.jdqpC(zm0Var5.A05T2PMh);
                if (((Boolean) scVar4.f6rOkeW(qcVar4)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var5, "rendering-webview-creation-end");
                }
                pq pqVar4 = new pq();
                rv rvVar = (rv) lf0Var2.ETXmI;
                Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(in0Var5, zm0Var5, (String) null);
                Context context4 = lf0Var2.whjgU;
                vQk05GH vqk05gh3 = lf0Var2.UgSSdblux;
                ah ahVar3 = lf0Var2.HFMOOd6dn;
                boolean z3 = lf0Var2.pCMOplmOO;
                Graphics_he0 he0Var = lf0Var2.ADIKda;
                ba0 ba0Var6 = lf0Var2.AAWjF6fH;
                qv qvVar = new qv(rvVar.ezDzCv6, rvVar.ul9uLJUM, m1A8Hm73, new i80(new Ads_WhJm0pmzs(context4, r80Var3, mn0Var3, vqk05gh3, zm0Var5, pqVar4, f6rOkeW7, ahVar3, z3, he0Var, ba0Var6, lf0Var2.QVd7WzeM), f6rOkeW7, 0));
                or1 or1Var4 = qvVar.j8bBm6Bc;
                pqVar4.f6rOkeW(qvVar);
                if (((Boolean) scVar4.f6rOkeW(qcVar4)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, ba0Var6, "rendering-ad-component-creation-end");
                }
                f6rOkeW7.f14kZkD("/reward", new Ads_ng(5, (f40) qvVar.lfEweIeJ.ul9uLJUM()));
                final int i6 = 3;
                ((p10) qvVar.qLct9R1Ik.ul9uLJUM()).ojng3(new q10() { // from class: ve0
                    @Override // defpackage.q10
                    public final /* synthetic */ void mGCpGuKJ() {
                        int i22 = i6;
                        UI_zs zsVar2 = f6rOkeW7;
                        switch (i22) {
                            case 0:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 1:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            case 2:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                            default:
                                if (zsVar2.WfEYtijf() != null) {
                                    zsVar2.WfEYtijf().ABtCvv();
                                    break;
                                }
                                break;
                        }
                    }
                }, kq.pCMOplmOO);
                ((UI_q80) or1Var4.ul9uLJUM()).f6rOkeW(f6rOkeW7, true, true != z3 ? null : ahVar3, ba0Var6);
                dn0 dn0Var4 = zm0Var5.rj2oTU;
                String str7 = dn0Var4.f6rOkeW;
                if (((Boolean) scVar4.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() && ((UI_ke0) qvVar.VqSO4Lt.ul9uLJUM()).f6rOkeW()) {
                    str7 = yt.f6rOkeW(str7, yt.whjgU(zm0Var5));
                }
                return PoseTrack_fr1.vnhhF08tq(UI_q80.whjgU(f6rOkeW7, dn0Var4.whjgU, str7, ba0Var6, (kp0) rvVar.HFMOOd6dn.ul9uLJUM()), new m00(3, f6rOkeW7, zm0Var5, qvVar), lf0Var2.l844Z);
        }
    }

    public /* synthetic */ UI_xfa2X5Hye(int i, Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
    }

    public /* synthetic */ UI_xfa2X5Hye(oe0 oe0Var, zm0 zm0Var, in0 in0Var, UI_ap apVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = oe0Var;
        this.ezDzCv6 = zm0Var;
        this.ul9uLJUM = in0Var;
    }
}
