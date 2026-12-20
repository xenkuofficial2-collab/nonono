package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class c5 implements o71 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ c5(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
    
        ((defpackage.u) r3.ETXmI).ul9uLJUM++;
     */
    @Override // defpackage.o71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h2YQEP wZgCypW(Object obj) {
        dg0 dg0Var;
        int i = 7;
        fo0 fo0Var = null;
        int i2 = 4;
        int i3 = 0;
        int i4 = 1;
        switch (this.f6rOkeW) {
            case 0:
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) this.ezDzCv6;
                pn pnVar = (pn) obj;
                String str = pnVar.ETXmI;
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                return PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.HyZdy((v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(UI_d22.l844Z(str) ? PoseTrack_fr1.j8bBm6Bc(new bd0(1)) : (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.MRrS92BS)).booleanValue() || ((Boolean) oe.f6rOkeW.udFZ2CUi()).booleanValue()) ? ((jq) vfGLH9F.ETXmI).whjgU(new Billing_n5(vfGLH9F, 9, pnVar)) : ((qc0) vfGLH9F.yzolvGg).ezDzCv6(pnVar)), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rpGjxz)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) vfGLH9F.AAWjF6fH), Throwable.class, new ic0(vfGLH9F, pnVar, Binder.getCallingUid(), 1), (jq) vfGLH9F.QVd7WzeM), new v3(pnVar, 0), (Executor) this.whjgU);
            case 1:
                xi xiVar = (xi) obj;
                xiVar.UgSSdblux((String) this.whjgU, (yg) this.ezDzCv6);
                return PoseTrack_fr1.YjE2wtb2(xiVar);
            case 2:
                ij ijVar = (ij) this.whjgU;
                Object obj2 = this.ezDzCv6;
                pq pqVar = new pq();
                UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                String uuid = UUID.randomUUID().toString();
                xg.AAWjF6fH.whjgU(uuid, new jh(ijVar, pqVar));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", uuid);
                jSONObject.put("args", (JSONObject) obj2);
                ji jiVar = (ji) ((xi) obj);
                jiVar.getClass();
                jiVar.rGxYDgGQl("google.afma.activeView.handleUpdate", jSONObject.toString());
                return pqVar;
            case 3:
                sw swVar = (sw) this.whjgU;
                Uri.Builder builder = (Uri.Builder) this.ezDzCv6;
                swVar.l844Z.f6rOkeW(new UI_ut(swVar, 2, (Throwable) obj));
                builder.appendQueryParameter((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UVOsn2il), "9");
                return PoseTrack_fr1.YjE2wtb2(builder.toString());
            case 4:
                xz xzVar = (xz) this.whjgU;
                pn pnVar2 = (pn) obj;
                pnVar2.VqSO4Lt = (eo0) this.ezDzCv6;
                UI_SfPYoFu sfPYoFu = xzVar.pCMOplmOO;
                return sfPYoFu.YjE2wtb2(pnVar2, new z30(2, (wc0) sfPYoFu.QVd7WzeM), new UI_kt(i, sfPYoFu), new v3(pnVar2, 3));
            case 5:
                Ads_n70 n70Var = (Ads_n70) this.whjgU;
                JSONObject jSONObject2 = (JSONObject) this.ezDzCv6;
                UI_zs zsVar = (UI_zs) obj;
                ci ciVar = n70Var.f6rOkeW.whjgU;
                fa faVar = new fa(zsVar);
                if (ciVar != null) {
                    zsVar.OOSfM96gc(new C9ZOf8Kr8(5, 0, 0));
                } else {
                    zsVar.OOSfM96gc(new C9ZOf8Kr8(4, 0, 0));
                }
                zsVar.WfEYtijf().wZgCypW = new Net_M1A8Hm7(11, n70Var, zsVar, faVar, false);
                zsVar.whjgU("google.afma.nativeAds.renderVideo", jSONObject2);
                return faVar;
            case 6:
                pc0 pc0Var = (pc0) this.whjgU;
                UI_gj gjVar = (UI_gj) this.ezDzCv6;
                JSONObject jSONObject3 = (JSONObject) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, pc0Var.ADIKda, "scar-preloader-processing-done");
                }
                return gjVar.f6rOkeW(jSONObject3);
            case 7:
                pc0 pc0Var2 = (pc0) this.whjgU;
                List list = (List) this.ezDzCv6;
                Exception exc = (Exception) obj;
                h32.YjE2wtb2.pCMOplmOO.l844Z("PreloadedLoader.getTypeTwoAdResponseString", exc);
                if (exc instanceof TimeoutException) {
                    dg0Var = new dg0(1, "Timed out waiting for ad response.");
                } else if (exc instanceof dg0) {
                    dg0Var = (dg0) exc;
                } else {
                    dg0Var = new dg0(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
                }
                String message = dg0Var.getMessage() == null ? "" : dg0Var.getMessage();
                if (list != null && !list.isEmpty()) {
                    String str2 = "0.6.0.0";
                    if (!TextUtils.isEmpty(message)) {
                        if (message.contains("Timed out waiting for ad response.")) {
                            message = "timeout";
                            str2 = "0.2.0.0";
                        } else if (message.contains("Received HTTP error code from ad server:")) {
                            List VqSO4Lt = JFQRMx.l844Z(new d21(':')).VqSO4Lt(message);
                            if (VqSO4Lt.size() == 2) {
                                message = (String) VqSO4Lt.get(1);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(qq0.whjgU(qq0.whjgU((String) it.next(), "@gw_adnetstatus@", str2), "@error_code@", message));
                    }
                    pc0Var2.AAWjF6fH.f6rOkeW(arrayList, null);
                }
                return PoseTrack_fr1.j8bBm6Bc(dg0Var);
            case 8:
                return ((ad0) ((tr1) this.whjgU).ul9uLJUM()).HFMOOd6dn((pn) this.ezDzCv6);
            case 9:
                Bundle bundle = (Bundle) obj;
                wCoRN wcorn = (wCoRN) this.whjgU;
                v5 v5Var = (v5) wcorn.ETXmI;
                Ads_cv cvVar = (Ads_cv) wcorn.QVd7WzeM;
                Context context = cvVar.f6rOkeW.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(context);
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                Graphics_ucfY3hUbt.lfEweIeJ(((pn) ((kl0) v5Var.whjgU).whjgU.QVd7WzeM).ETXmI);
                il0 il0Var = new il0();
                or1 or1Var = cvVar.ul9uLJUM;
                zh0 zh0Var = new zh0(il0Var, 0L, (ScheduledExecutorService) or1Var.ul9uLJUM());
                jy jyVar = (jy) wcorn.yzolvGg;
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) jyVar.whjgU.ul9uLJUM();
                ((pu) jyVar.ezDzCv6).f6rOkeW();
                zh0 zh0Var2 = new zh0(new uh0(7, scheduledExecutorService), ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.x1EPk)).longValue(), (ScheduledExecutorService) or1Var.ul9uLJUM());
                zh0 zh0Var3 = new zh0(((ei6MKI) wcorn.LyrUgTu).l844Z(), 0L, (ScheduledExecutorService) or1Var.ul9uLJUM());
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                zh0 zh0Var4 = new zh0(new dj0(jqVar, 5), 0L, (ScheduledExecutorService) or1Var.ul9uLJUM());
                kj0 kj0Var = (kj0) wcorn.wZgCypW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                ((pu) kj0Var.whjgU).f6rOkeW();
                dj0 dj0Var = new dj0(jqVar, 4);
                pv pvVar = (pv) wcorn.AAWjF6fH;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                List list2 = ((pn) pvVar.QVd7WzeM).yzolvGg;
                Graphics_ucfY3hUbt.lfEweIeJ(list2);
                ni0 ni0Var = new ni0(jqVar, 6, list2);
                pv pvVar2 = (pv) wcorn.AAWjF6fH;
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                pn pnVar3 = (pn) pvVar2.QVd7WzeM;
                String string = pnVar3.ADIKda.getString("ms");
                if (string == null) {
                    string = "";
                }
                PackageInfo packageInfo = pnVar3.LyrUgTu;
                return new PoseTrack_BwRocq(context, jqVar, (Set) n41.K9OlLG(zh0Var, zh0Var2, zh0Var3, zh0Var4, dj0Var, ni0Var, new ni0(jqVar2, 5, string), (rk0) cvVar.xBmcM.ul9uLJUM(), ((fp) wcorn.K9OlLG).l844Z(), ((ei6MKI) wcorn.VqSO4Lt).UgSSdblux()), (kp0) ((or1) wcorn.qLct9R1Ik).ul9uLJUM()).LyrUgTu(Ads_k3.HFMOOd6dn.f6rOkeW.yzolvGg(bundle), ((pn) this.ezDzCv6).O6GpiiET);
            case 10:
                return ((PoseTrack_BwRocq) this.whjgU).LyrUgTu(Ads_k3.HFMOOd6dn.f6rOkeW.yzolvGg((Bundle) obj), ((pn) this.ezDzCv6).O6GpiiET);
            case 11:
                UI_qf0 qf0Var = (UI_qf0) this.whjgU;
                b80 b80Var = (b80) this.ezDzCv6;
                JSONObject jSONObject4 = (JSONObject) obj;
                wn0 wn0Var = qf0Var.ul9uLJUM;
                c81 YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(b80Var);
                synchronized (wn0Var) {
                    wn0Var.f6rOkeW.addFirst(YjE2wtb2);
                }
                if (!jSONObject4.optBoolean("success")) {
                    throw new GWv0u("process json failed", 10);
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IeSHm)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var.UgSSdblux, "rendering-native-ads-preprocess-end");
                }
                return PoseTrack_fr1.YjE2wtb2(jSONObject4.getJSONObject("json").getJSONArray("ads"));
            case 12:
                UI_qf0 qf0Var2 = (UI_qf0) this.whjgU;
                zm0 zm0Var = (zm0) this.ezDzCv6;
                b80 b80Var2 = (b80) obj;
                qc qcVar = PoseTrack_tc.IeSHm;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, qf0Var2.UgSSdblux, "rendering-native-ads-preprocess-start");
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("isNonagon", true);
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.tDduBOG7)).booleanValue() && EffectDef_t4.K9OlLG()) {
                    jSONObject5.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("response", zm0Var.rj2oTU.ezDzCv6);
                jSONObject6.put("sdk_params", jSONObject5);
                return PoseTrack_fr1.nxY6Wnl(b80Var2.f6rOkeW("google.afma.nativeAds.preProcessJson", jSONObject6), new c5(qf0Var2, 11, b80Var2), qf0Var2.whjgU);
            case 13:
                in0 in0Var = (in0) obj;
                ((fo0) this.whjgU).whjgU = in0Var;
                Iterator it2 = ((List) in0Var.whjgU.ADIKda).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Iterator it3 = ((zm0) it2.next()).f6rOkeW.iterator();
                        while (it3.hasNext()) {
                            if (((String) it3.next()).contains("FirstPartyRenderer")) {
                                i3 = 1;
                            }
                        }
                    } else if (i3 != 0) {
                        return ((xz) this.ezDzCv6).ezDzCv6(PoseTrack_fr1.YjE2wtb2(in0Var));
                    }
                }
                return c81.AAWjF6fH;
            case 14:
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.whjgU;
                x00 x00Var = (x00) this.ezDzCv6;
                dm0 dm0Var = (dm0) obj;
                UI_SfPYoFu sfPYoFu2 = (UI_SfPYoFu) m1A8Hm7.AAWjF6fH;
                go0 go0Var = dm0Var.whjgU;
                pn pnVar4 = dm0Var.f6rOkeW;
                synchronized (sfPYoFu2) {
                    try {
                        zn0 zn0Var = (zn0) ((ConcurrentHashMap) sfPYoFu2.AAWjF6fH).get(go0Var);
                        if (zn0Var != null) {
                            no0 no0Var = zn0Var.ul9uLJUM;
                            no0Var.getClass();
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            no0Var.ezDzCv6 = System.currentTimeMillis();
                            no0Var.ul9uLJUM++;
                            zn0Var.f6rOkeW();
                            LinkedList linkedList = zn0Var.f6rOkeW;
                            if (!linkedList.isEmpty() && (fo0Var = (fo0) linkedList.remove()) != null) {
                                no0Var.l844Z++;
                                no0Var.whjgU.ADIKda = true;
                                break;
                            }
                            mo0 mo0Var = zn0Var.ul9uLJUM.whjgU;
                            mo0 clone = mo0Var.clone();
                            mo0Var.ADIKda = false;
                            mo0Var.AAWjF6fH = 0;
                            if (fo0Var != null) {
                                ib nccOKIk2y = nb.nccOKIk2y();
                                gb efpUr = hb.efpUr();
                                efpUr.whjgU();
                                ((hb) efpUr.AAWjF6fH).wG8XtF();
                                jb nccOKIk2y2 = kb.nccOKIk2y();
                                boolean Ads_z = clone.ADIKda;
                                nccOKIk2y2.whjgU();
                                ((kb) nccOKIk2y2.AAWjF6fH).wG8XtF(Ads_z);
                                int i5 = clone.AAWjF6fH;
                                nccOKIk2y2.whjgU();
                                ((kb) nccOKIk2y2.AAWjF6fH).YjE2wtb2(i5);
                                efpUr.whjgU();
                                ((hb) efpUr.AAWjF6fH).YjE2wtb2((kb) nccOKIk2y2.ezDzCv6());
                                nccOKIk2y.whjgU();
                                ((nb) nccOKIk2y.AAWjF6fH).efpUr((hb) efpUr.ezDzCv6());
                                fo0Var.f6rOkeW.f6rOkeW().UgSSdblux.ABtCvv((nb) nccOKIk2y.ezDzCv6());
                            }
                            sfPYoFu2.wG8XtF();
                        } else {
                            ((u) sfPYoFu2.ETXmI).ezDzCv6++;
                            sfPYoFu2.wG8XtF();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (fo0Var != null && pnVar4 != null) {
                    xz f6rOkeW = x00Var.f6rOkeW();
                    UI_SfPYoFu sfPYoFu3 = f6rOkeW.pCMOplmOO;
                    vo0 rGxYDgGQl = f6rOkeW.ezDzCv6.f6rOkeW(sfPYoFu3.YjE2wtb2(pnVar4, new MediaCodec_q20(i2, sfPYoFu3), new Billing_jm(8, sfPYoFu3), M5e2D.HFMOOd6dn), wo0.NOTIFY_CACHE_HIT).rGxYDgGQl();
                    rGxYDgGQl.l844Z(new Ads_z71(rGxYDgGQl, i3, new UI_kt(i4, f6rOkeW)), f6rOkeW.AAWjF6fH);
                    rGxYDgGQl.l844Z(new Ads_z71(rGxYDgGQl, i3, (un) m1A8Hm7.ETXmI), (Executor) m1A8Hm7.QVd7WzeM);
                }
                return PoseTrack_fr1.YjE2wtb2(new yl0(go0Var, pnVar4, fo0Var));
            default:
                return ((UI_ix0) ((xv0) this.whjgU).whjgU.UgSSdblux.get()).UgSSdblux((Context) this.ezDzCv6);
        }
    }
}
