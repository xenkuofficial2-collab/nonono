package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_n50 implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ UI_n50(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    private final /* synthetic */ void ezDzCv6() {
        ro0 ro0Var;
        ro0 ro0Var2 = (ro0) this.AAWjF6fH;
        so0 so0Var = ro0Var2.ul9uLJUM;
        synchronized (so0Var) {
            try {
                ScheduledFuture scheduledFuture = ro0Var2.ezDzCv6;
                ro0Var = scheduledFuture != null ? (ro0) so0Var.QVd7WzeM.remove(scheduledFuture) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ro0Var != null) {
            ro0Var2.ul9uLJUM.AAWjF6fH.execute(ro0Var2.f6rOkeW);
        }
    }

    private final void f6rOkeW() {
        ag0 ag0Var = (ag0) this.AAWjF6fH;
        synchronized (ag0Var) {
            ag0Var.f6rOkeW.getClass();
            ag0Var.pCMOplmOO = SystemClock.elapsedRealtime() - ag0Var.ADIKda;
        }
    }

    private final void ul9uLJUM() {
        so0 so0Var = (so0) this.AAWjF6fH;
        synchronized (so0Var) {
            HashMap hashMap = so0Var.QVd7WzeM;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) arrayList.get(i);
                ro0 ro0Var = (ro0) hashMap.get(scheduledFuture);
                if (ro0Var != null && scheduledFuture != null && !scheduledFuture.isDone()) {
                    scheduledFuture.cancel(false);
                    hashMap.remove(scheduledFuture);
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    so0Var.f6rOkeW(ro0Var.f6rOkeW, Math.max(0L, ro0Var.whjgU - System.currentTimeMillis()));
                }
            }
        }
    }

    private final void whjgU() {
        Ads_ah0 ah0Var = (Ads_ah0) this.AAWjF6fH;
        synchronized (ah0Var) {
            ah0Var.kwUGX(3, "Signal collection timeout.");
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i;
        long j;
        String JYycKj;
        TelephonyManager telephonyManager;
        int i2 = 3;
        switch (this.ADIKda) {
            case 0:
                ((UI_x50) this.AAWjF6fH).ADIKda();
                return;
            case 1:
                Graphics_b60 b60Var = (Graphics_b60) this.AAWjF6fH;
                if (b60Var.wZgCypW == null) {
                    View view = new View(b60Var.ETXmI.getContext());
                    b60Var.wZgCypW = view;
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                }
                if (b60Var.ETXmI != b60Var.wZgCypW.getParent()) {
                    b60Var.ETXmI.addView(b60Var.wZgCypW);
                    return;
                }
                return;
            case 2:
                UI_p70 p70Var = (UI_p70) this.AAWjF6fH;
                try {
                    p70Var.getClass();
                    GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
                    p70Var.RWmEqU2p();
                    UI_o50 o50Var = p70Var.QVd7WzeM;
                    if (o50Var != null) {
                        o50Var.wZgCypW();
                    }
                    p70Var.QVd7WzeM = null;
                    p70Var.ADIKda = null;
                    p70Var.AAWjF6fH = null;
                    p70Var.ETXmI = true;
                    return;
                } catch (RemoteException e) {
                    int i3 = s90.whjgU;
                    s90.ADIKda(e, "#007 Could not call remote method.");
                    return;
                }
            case 3:
                String str = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z;
                boolean isEmpty = TextUtils.isEmpty(str);
                pq pqVar = (pq) this.AAWjF6fH;
                if (isEmpty) {
                    pqVar.whjgU(new Exception());
                    return;
                } else {
                    pqVar.f6rOkeW(str);
                    return;
                }
            case 4:
                Ads_tb0 tb0Var = (Ads_tb0) this.AAWjF6fH;
                UI_zs zsVar = tb0Var.ETXmI;
                sb0 sb0Var = tb0Var.QVd7WzeM;
                synchronized (sb0Var) {
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.put("platform", "ANDROID");
                        String str2 = sb0Var.QVd7WzeM;
                        if (!TextUtils.isEmpty(str2)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 12);
                            sb.append("afma-sdk-a-v");
                            sb.append(str2);
                            jSONObject.put("sdkVersion", sb.toString());
                        }
                        jSONObject.put("internalSdkVersion", sb0Var.ADIKda);
                        jSONObject.put("osVersion", Build.VERSION.RELEASE);
                        jSONObject.put("adapters", sb0Var.ul9uLJUM.f6rOkeW());
                        qc qcVar = PoseTrack_tc.hGdTRFb;
                        g5 g5Var = g5.l844Z;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                            String str3 = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn;
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("plugin", str3);
                            }
                        }
                        long j2 = sb0Var.VqSO4Lt;
                        h32 h32Var = h32.YjE2wtb2;
                        h32Var.QVd7WzeM.getClass();
                        if (j2 < System.currentTimeMillis() / 1000) {
                            sb0Var.wZgCypW = "{}";
                        }
                        jSONObject.put("networkExtras", sb0Var.wZgCypW);
                        jSONObject.put("adSlots", sb0Var.ADIKda());
                        jSONObject.put("appInfo", sb0Var.l844Z.ezDzCv6());
                        String str4 = h32Var.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z;
                        if (!TextUtils.isEmpty(str4)) {
                            jSONObject.put("cld", new JSONObject(str4));
                        }
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.l4kDbf2Yf)).booleanValue() && (jSONObject2 = sb0Var.K9OlLG) != null) {
                            String obj = jSONObject2.toString();
                            StringBuilder sb2 = new StringBuilder(obj.length() + 13);
                            sb2.append("Server data: ");
                            sb2.append(obj);
                            String sb3 = sb2.toString();
                            int i4 = s90.whjgU;
                            s90.ezDzCv6(sb3);
                            jSONObject.put("serverData", sb0Var.K9OlLG);
                        }
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                            jSONObject.put("openAction", sb0Var.v1apS);
                            jSONObject.put("gesture", sb0Var.qLct9R1Ik);
                        }
                        jSONObject.put("isGamRegisteredTestDevice", h32Var.wZgCypW.HFMOOd6dn());
                        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                        jSONObject.put("isSimulator", pj0.VqSO4Lt());
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.tThc63z)).booleanValue()) {
                            jSONObject.put("uiStorage", new JSONObject(sb0Var.kYyJL6z));
                        }
                        if (!TextUtils.isEmpty((CharSequence) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.gtauzr))) {
                            jSONObject.put("gmaDisk", (JSONObject) sb0Var.pCMOplmOO.whjgU);
                        }
                        if (!TextUtils.isEmpty((CharSequence) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Oy4LmH))) {
                            jSONObject.put("userDisk", (JSONObject) sb0Var.HFMOOd6dn.whjgU);
                        }
                    } catch (JSONException e2) {
                        h32.YjE2wtb2.pCMOplmOO.l844Z("Inspector.toJson", e2);
                        int i5 = s90.whjgU;
                        s90.AAWjF6fH(5);
                    } finally {
                    }
                }
                zsVar.rGxYDgGQl("window.inspectorInfo", jSONObject.toString());
                return;
            case 5:
                fc0 fc0Var = (fc0) this.AAWjF6fH;
                AtomicReference atomicReference = fc0Var.ul9uLJUM;
                synchronized (atomicReference) {
                    try {
                        if (((String) atomicReference.get()).isEmpty()) {
                            atomicReference.set(fc0Var.whjgU());
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 6:
                ((qc0) this.AAWjF6fH).f6rOkeW();
                return;
            case 7:
                ((qc0) this.AAWjF6fH).f6rOkeW();
                return;
            case 8:
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.AAWjF6fH;
                Ads_cv cvVar = ((Ads_cv) m1A8Hm7.AAWjF6fH).whjgU;
                Graphics_ucfY3hUbt.BeCsUfuE((Context) m1A8Hm7.QVd7WzeM, Context.class);
                UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(cvVar);
                or1 or1Var = cvVar.yzolvGg;
                mu muVar = cvVar.f6rOkeW;
                tw twVar = (tw) ld9agrp2i.AAWjF6fH;
                Context context = muVar.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(context);
                jq jqVar = kq.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                jr1 whjgU = or1.whjgU(twVar);
                vQk05GH vqk05gh = muVar.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(vqk05gh);
                UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(context, jqVar, jqVar2, whjgU, vqk05gh, ld9agrp2i, (da0) or1Var.ul9uLJUM());
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                if (UI_d22.l844Z(context.getPackageName())) {
                    jqVar2.execute(new UI_n50(9, sfPYoFu));
                    return;
                }
                UI_c30 c30Var = new UI_c30(i2, sfPYoFu);
                Graphics_ucfY3hUbt.lfEweIeJ(context);
                Graphics_ucfY3hUbt.lfEweIeJ(vqk05gh);
                jqVar.execute(new UI_n50(10, new rc0(context, vqk05gh, c30Var)));
                return;
            case 9:
                ((UI_SfPYoFu) this.AAWjF6fH).u7AVZt5();
                return;
            case 10:
                rc0 rc0Var = (rc0) this.AAWjF6fH;
                synchronized (rc0Var.AAWjF6fH) {
                    try {
                        if (rc0Var.QVd7WzeM) {
                            return;
                        }
                        rc0Var.QVd7WzeM = true;
                        Ads_ca caVar = new Ads_ca(rc0Var.wZgCypW, h32.YjE2wtb2.rGxYDgGQl.l844Z(), rc0Var, rc0Var, 2);
                        rc0Var.LyrUgTu = caVar;
                        caVar.yzolvGg();
                        return;
                    } finally {
                    }
                }
            case 11:
                cf0 cf0Var = (cf0) this.AAWjF6fH;
                r1yAAYot r1yaayot = (r1yAAYot) cf0Var.f6rOkeW.get();
                if (r1yaayot != null) {
                    int LyrUgTu = cf0Var.ezDzCv6.LyrUgTu();
                    O2Vci o2Vci = r1yaayot.f6rOkeW;
                    synchronized (o2Vci) {
                        try {
                            if (o2Vci.rGxYDgGQl != LyrUgTu || o2Vci.O6GpiiET == null) {
                                o2Vci.rGxYDgGQl = LyrUgTu;
                                if (LyrUgTu != 1 && LyrUgTu != 0 && LyrUgTu != 8) {
                                    if (o2Vci.O6GpiiET == null) {
                                        Context context2 = o2Vci.ADIKda;
                                        String str5 = to0.f6rOkeW;
                                        if (context2 != null && (telephonyManager = (TelephonyManager) context2.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                JYycKj = EffectDef_p54LN8d.JYycKj(networkCountryIso);
                                                o2Vci.O6GpiiET = JYycKj;
                                            }
                                        }
                                        JYycKj = EffectDef_p54LN8d.JYycKj(Locale.getDefault().getCountry());
                                        o2Vci.O6GpiiET = JYycKj;
                                    }
                                    o2Vci.qLct9R1Ik = o2Vci.f6rOkeW(LyrUgTu);
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    int i6 = o2Vci.yzolvGg > 0 ? (int) (elapsedRealtime - o2Vci.LyrUgTu) : 0;
                                    long j3 = o2Vci.wZgCypW;
                                    long j4 = o2Vci.qLct9R1Ik;
                                    if (i6 != 0) {
                                        i = i6;
                                    } else if (j3 != 0) {
                                        i = 0;
                                    } else {
                                        if (j4 == o2Vci.rj2oTU) {
                                            j = 0;
                                            o2Vci.LyrUgTu = elapsedRealtime;
                                            o2Vci.wZgCypW = j;
                                            o2Vci.VqSO4Lt = j;
                                            o2Vci.K9OlLG = j;
                                            aTQs3 atqs3 = o2Vci.ETXmI;
                                            ((ArrayList) atqs3.UgSSdblux).clear();
                                            atqs3.whjgU = -1;
                                            atqs3.ezDzCv6 = 0;
                                            atqs3.ul9uLJUM = 0;
                                            return;
                                        }
                                        i = 0;
                                        j3 = 0;
                                    }
                                    o2Vci.rj2oTU = j4;
                                    long j5 = j3;
                                    j = 0;
                                    o2Vci.QVd7WzeM.rj2oTU(j5, j4, i);
                                    o2Vci.LyrUgTu = elapsedRealtime;
                                    o2Vci.wZgCypW = j;
                                    o2Vci.VqSO4Lt = j;
                                    o2Vci.K9OlLG = j;
                                    aTQs3 atqs32 = o2Vci.ETXmI;
                                    ((ArrayList) atqs32.UgSSdblux).clear();
                                    atqs32.whjgU = -1;
                                    atqs32.ezDzCv6 = 0;
                                    atqs32.ul9uLJUM = 0;
                                    return;
                                }
                            }
                            return;
                        } finally {
                        }
                    }
                }
                return;
            case 12:
                f6rOkeW();
                return;
            case 13:
                ((UI_qPOQV9uC) this.AAWjF6fH).kwUGX();
                return;
            case 14:
                m9 m9Var = ((uk0) this.AAWjF6fH).ADIKda.ADIKda;
                if (m9Var != null) {
                    try {
                        m9Var.kYyJL6z(1);
                        return;
                    } catch (RemoteException unused) {
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                return;
            case 15:
                whjgU();
                return;
            case 16:
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Txec8rBhB)).booleanValue();
                Throwable th = (Throwable) this.AAWjF6fH;
                if (booleanValue) {
                    h32.YjE2wtb2.pCMOplmOO.UgSSdblux("TopicsSignalUnsampled.fetchTopicsSignal", th);
                    return;
                } else {
                    h32.YjE2wtb2.pCMOplmOO.l844Z("TopicsSignal.fetchTopicsSignal", th);
                    return;
                }
            case 17:
                m9 m9Var2 = ((ol0) this.AAWjF6fH).ADIKda;
                if (m9Var2 != null) {
                    try {
                        m9Var2.kYyJL6z(1);
                        return;
                    } catch (RemoteException unused2) {
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                return;
            case 18:
                ((UI_ql0) this.AAWjF6fH).ul9uLJUM.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                return;
            case 19:
                ai aiVar = ((cm0) this.AAWjF6fH).ADIKda;
                if (aiVar != null) {
                    try {
                        aiVar.jtb1B(Collections.EMPTY_LIST);
                        return;
                    } catch (RemoteException unused3) {
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                return;
            case 20:
                ((UI_vl0) this.AAWjF6fH).ul9uLJUM.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                return;
            case 21:
                ((hh0) this.AAWjF6fH).l844Z();
                return;
            case 22:
                ((mm0) this.AAWjF6fH).ul9uLJUM.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                return;
            case 23:
                ((pm0) this.AAWjF6fH).l844Z();
                return;
            case 24:
                qo qoVar = (qo) this.AAWjF6fH;
                if (qoVar != null) {
                    try {
                        qoVar.v1apS(1);
                        return;
                    } catch (RemoteException e3) {
                        s90.ADIKda(e3, "#007 Could not call remote method.");
                        return;
                    }
                }
                return;
            case 25:
                ((um0) this.AAWjF6fH).ul9uLJUM.Dvw0y(PoseTrack_qaKvrPKX.BeCsUfuE(6, null, null));
                return;
            case 26:
                ezDzCv6();
                return;
            case 27:
                ul9uLJUM();
                return;
            case 28:
                try {
                    WebSettings.getDefaultUserAgent((Context) this.AAWjF6fH);
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            default:
                bs0 bs0Var = (bs0) this.AAWjF6fH;
                AtomicBoolean atomicBoolean = bs0Var.l844Z;
                AudioManager audioManager = bs0Var.ezDzCv6;
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                float f = TimelineKeyframeEngine.ezDzCv6;
                if (streamMaxVolume > 0 && streamVolume > 0) {
                    f = streamVolume / streamMaxVolume;
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                }
                atomicBoolean.set(false);
                if (((Float) bs0Var.ul9uLJUM.getAndSet(Float.valueOf(f))).floatValue() != f) {
                    bs0Var.f6rOkeW.post(new as0(this, f));
                    return;
                }
                return;
        }
    }
}
