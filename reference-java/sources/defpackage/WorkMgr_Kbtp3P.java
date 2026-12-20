package defpackage;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.play.core.assetpacks.bs;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final class WorkMgr_Kbtp3P implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public WorkMgr_Kbtp3P(UI_i9 i9Var, e9 e9Var, WebView webView, boolean Ads_z) {
        this.ADIKda = 9;
        this.QVd7WzeM = webView;
        this.ETXmI = i9Var;
        this.AAWjF6fH = new h9(this, e9Var, webView, Ads_z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var;
        JSONObject jSONObject;
        int i = 3;
        Object obj = null;
        int i2 = 0;
        UI_r6 = false;
        boolean Ads_z = false;
        switch (this.ADIKda) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.ETXmI;
                Context context = (Context) this.QVd7WzeM;
                Intent intent = (Intent) this.AAWjF6fH;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    int i3 = ConstraintProxyUpdateReceiver.f6rOkeW;
                    wDcZsq.getClass();
                    SqeX2.f6rOkeW(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    SqeX2.f6rOkeW(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    SqeX2.f6rOkeW(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    SqeX2.f6rOkeW(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                LyYQMOGGk lyYQMOGGk = (LyYQMOGGk) this.ETXmI;
                lyYQMOGGk.whjgU((ZoK0I6) this.AAWjF6fH, (pvwaZB) this.QVd7WzeM);
                ((AtomicInteger) lyYQMOGGk.ADIKda.QVd7WzeM).set(0);
                double min = Math.min(3600000.0d, Math.pow(lyYQMOGGk.whjgU, lyYQMOGGk.f6rOkeW()) * (60000.0d / lyYQMOGGk.f6rOkeW));
                String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d));
                Log.isLoggable("FirebaseCrashlytics", 3);
                try {
                    Thread.sleep((long) min);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 2:
                try {
                    obj = ((cAGY6v4) this.AAWjF6fH).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.ETXmI).post(new Ads_z71((ndJKljr9) this.QVd7WzeM, i, obj));
                return;
            case 3:
                ((WorkMgr_QuMH90fp) this.AAWjF6fH).pCMOplmOO((tWQNJN) this.QVd7WzeM, (UI_un0) this.ETXmI);
                return;
            case 4:
                gqQv0 gqqv0 = (gqQv0) this.AAWjF6fH;
                Bundle bundle = (Bundle) this.QVd7WzeM;
                bs bsVar = (bs) this.ETXmI;
                nhEnV nhenv = gqqv0.UgSSdblux;
                nhenv.getClass();
                if (((Boolean) nhenv.whjgU(new WorkMgr_UtE8I3HR0(nhenv, 14, bundle))).booleanValue()) {
                    gqqv0.QVd7WzeM.post(new Ads_z71(gqqv0, 7, bsVar));
                    ((MeRGqQgH) gqqv0.ETXmI.ezDzCv6()).f();
                    return;
                }
                return;
            case 5:
                ROaJSeDg rOaJSeDg = (ROaJSeDg) this.AAWjF6fH;
                ArrayList arrayList = (ArrayList) this.QVd7WzeM;
                pvwaZB pvwazb = (pvwaZB) this.ETXmI;
                w42 w42Var = pvwazb.f6rOkeW;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i4 = 0;
                long j = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    String str = (String) obj2;
                    try {
                        File[] AAWjF6fH = rOaJSeDg.AAWjF6fH(str);
                        int length = AAWjF6fH.length;
                        long j2 = 0;
                        while (i2 < length) {
                            j2 = AAWjF6fH[i2].length() + j2;
                            i2++;
                        }
                        j += j2;
                        hashMap.put(str, new bs(str, 1, 0, 0L, j2, (int) Math.rint(rOaJSeDg.ezDzCv6.f6rOkeW(str) * 100.0d), 1, String.valueOf(rOaJSeDg.ul9uLJUM.f6rOkeW()), rOaJSeDg.l844Z.f6rOkeW(str)));
                        i2 = 0;
                    } catch (mgRwaxGA e) {
                        w42Var.LyrUgTu(e);
                        return;
                    }
                }
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    String str2 = (String) obj3;
                    try {
                        int andIncrement = ROaJSeDg.ADIKda.getAndIncrement();
                        rOaJSeDg.ADIKda(andIncrement, 1, str2);
                        rOaJSeDg.ADIKda(andIncrement, 2, str2);
                        rOaJSeDg.ADIKda(andIncrement, 3, str2);
                    } catch (mgRwaxGA e2) {
                        w42Var.LyrUgTu(e2);
                        return;
                    }
                }
                pvwazb.f6rOkeW(new DAUK5(j, hashMap));
                return;
            case 6:
                new Analytics_xm((Context) this.QVd7WzeM, i2, ((EOjDpU) this.AAWjF6fH).f6rOkeW).qLct9R1Ik((Cvjyfc8Hy) this.ETXmI);
                return;
            case 7:
                MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) this.AAWjF6fH;
                i42 i42Var = (i42) this.QVd7WzeM;
                dt1 dt1Var = (dt1) this.ETXmI;
                khwfzl.getClass();
                String str3 = to0.f6rOkeW;
                MLInfer_a02 a02Var = ((su1) khwfzl.QVd7WzeM).ADIKda.u7AVZt5;
                ty1 kYyJL6z = a02Var.kYyJL6z();
                a02Var.rj2oTU(kYyJL6z, 1017, new UI_c30(kYyJL6z, i42Var, dt1Var));
                return;
            case 8:
                q0 q0Var = (q0) this.AAWjF6fH;
                synchronized (q0Var.yzolvGg) {
                }
                dFMsijD dfmsijd = (dFMsijD) this.QVd7WzeM;
                s0 s0Var = (s0) dfmsijd.ETXmI;
                if (s0Var == null) {
                    q0Var.ADIKda(dfmsijd.AAWjF6fH);
                } else {
                    synchronized (q0Var.yzolvGg) {
                        r0Var = q0Var.LyrUgTu;
                    }
                    r0Var.ul9uLJUM(s0Var);
                }
                if (dfmsijd.ADIKda) {
                    q0Var.f6rOkeW("intermediate-response");
                } else {
                    q0Var.whjgU(ES6Iterator.DONE_PROPERTY);
                }
                Runnable runnable = (Runnable) this.ETXmI;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                h9 h9Var = (h9) this.AAWjF6fH;
                WebView webView = (WebView) this.QVd7WzeM;
                if (webView.getSettings().getJavaScriptEnabled()) {
                    try {
                        webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", h9Var);
                        return;
                    } catch (Throwable unused3) {
                        h9Var.onReceiveValue("");
                        return;
                    }
                }
                return;
            case 10:
                EAVuhBs eAVuhBs = (EAVuhBs) this.AAWjF6fH;
                Bundle bundle2 = (Bundle) this.QVd7WzeM;
                f8 f8Var = (f8) this.ETXmI;
                jz1 jz1Var = h32.YjE2wtb2.UgSSdblux;
                Context context2 = eAVuhBs.f6rOkeW;
                jz1Var.getClass();
                CookieManager f6rOkeW = jz1.f6rOkeW();
                bundle2.putBoolean("accept_3p_cookie", f6rOkeW != null ? f6rOkeW.acceptThirdPartyCookies(eAVuhBs.whjgU) : false);
                WorkMgr_ODfsaj.QVd7WzeM(context2, new EOjDpU((kvO9QgP) new kvO9QgP(1).x54gS(bundle2)), f8Var);
                return;
            case 11:
                String str4 = (String) this.AAWjF6fH;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                String str5 = (String) this.QVd7WzeM;
                String lowerCase = str4.toLowerCase();
                if (TextUtils.isEmpty(str5)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(str5);
                    } catch (JSONException unused4) {
                        return;
                    }
                }
                nz[] nzVarArr = (nz[]) this.ETXmI;
                jSONObject.toString();
                for (nz nzVar : nzVarArr) {
                    FutureTask futureTask = new FutureTask(new UI_Vf3bI(5, nzVar, lowerCase, jSONObject));
                    nzVar.mo9f6rOkeW().execute(futureTask);
                    try {
                    } catch (InterruptedException unused5) {
                    } catch (ExecutionException e3) {
                        e3.getCause();
                    }
                    if (((Boolean) futureTask.get()).booleanValue()) {
                        return;
                    }
                }
                return;
            case 12:
                Graphics_cr crVar = ((UI_wq) this.ETXmI).u7AVZt5;
                if (crVar != null) {
                    crVar.ezDzCv6("error", "what", (String) this.AAWjF6fH, "extra", (String) this.QVd7WzeM);
                    return;
                }
                return;
            case 13:
                ((Graphics_st) this.AAWjF6fH).HyZdy((String) this.QVd7WzeM, (ValueCallback) this.ETXmI);
                return;
            case 14:
                super/*Billing_rcvRrKq*/.ezDzCv6((Ads_rg0) this.QVd7WzeM, (UI_ld9AgrP2i) this.ETXmI);
                return;
            case 15:
                iu iuVar = (iu) this.AAWjF6fH;
                Context context3 = (Context) this.QVd7WzeM;
                vQk05GH vqk05gh = (vQk05GH) this.ETXmI;
                h32 h32Var = h32.YjE2wtb2;
                h32Var.QVd7WzeM.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                h32Var.ezDzCv6.wDcZsq(context3, vqk05gh.ADIKda);
                qc qcVar = PoseTrack_tc.Eubmlj9pJ;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    h32Var.QVd7WzeM.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    Analytics_xm f6rOkeW2 = iuVar.whjgU.f6rOkeW();
                    f6rOkeW2.kYyJL6z("action", "webview_startup_l");
                    StringBuilder sb = new StringBuilder(String.valueOf(elapsedRealtime2).length());
                    sb.append(elapsedRealtime2);
                    f6rOkeW2.kYyJL6z("webview_startup_l", sb.toString());
                    f6rOkeW2.nccOKIk2y();
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.zvF04kB3)).booleanValue()) {
                    kq.UgSSdblux.execute(new Net_uc(17, iuVar));
                    return;
                }
                return;
            case 16:
                super/*Billing_rcvRrKq*/.f6rOkeW((z81) this.QVd7WzeM, (UI_UCRH6ME) this.ETXmI);
                return;
            case 17:
                ((rq0) this.AAWjF6fH).whjgU((String) this.QVd7WzeM, (zk) this.ETXmI, null, null);
                return;
            case 18:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.AAWjF6fH;
                String str6 = (String) this.QVd7WzeM;
                Net_w32 w32Var = (Net_w32) this.ETXmI;
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_state", (Integer) 1);
                sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str6});
                be0.ezDzCv6(sQLiteDatabase, w32Var);
                return;
            case 19:
                gg0.ezDzCv6((in0) this.AAWjF6fH, (zm0) this.QVd7WzeM, (re0) this.ETXmI);
                return;
            case 20:
                ar0 ar0Var = (ar0) this.AAWjF6fH;
                vq0 vq0Var = (vq0) this.QVd7WzeM;
                Ads_yq0 yq0Var = (Ads_yq0) this.ETXmI;
                if (ar0Var.whjgU.compareAndSet(false, true)) {
                    vq0Var.ezDzCv6(yq0Var, true);
                    return;
                }
                return;
            case 21:
                UI_pz0 pz0Var = (UI_pz0) this.AAWjF6fH;
                UI_iu0 iu0Var = (UI_iu0) this.QVd7WzeM;
                MotionEvent motionEvent = (MotionEvent) this.ETXmI;
                try {
                    try {
                        iu0Var.QVd7WzeM(motionEvent);
                    } catch (ju0 e4) {
                        pz0Var.ul9uLJUM.ul9uLJUM(15005, e4);
                    }
                    return;
                } finally {
                    motionEvent.recycle();
                }
            case 22:
                UI_vz0 vz0Var = (UI_vz0) this.AAWjF6fH;
                HashMap hashMap2 = (HashMap) this.ETXmI;
                Context context4 = (Context) this.QVd7WzeM;
                hashMap2.putAll(vz0Var.UgSSdblux.f6rOkeW());
                vz0Var.pCMOplmOO(hashMap2);
                hashMap2.put("f", "q");
                hashMap2.put("ctx", context4);
                return;
            case 23:
                v11 v11Var = (v11) this.AAWjF6fH;
                m11 m11Var = (m11) this.QVd7WzeM;
                Billing_jm jmVar = (Billing_jm) this.ETXmI;
                String str7 = v11Var.whjgU;
                try {
                    Ads_zlwsdO zlwsdo = v11Var.f6rOkeW;
                    if (zlwsdo == null) {
                        throw null;
                    }
                    l11 l11Var = (l11) zlwsdo.qLct9R1Ik;
                    if (l11Var == null) {
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("callerPackage", str7);
                    String str8 = m11Var.f6rOkeW;
                    if (!v11.whjgU(str8)) {
                        str8.getClass();
                        bundle3.putString("sessionToken", str8.trim());
                    }
                    String str9 = m11Var.whjgU;
                    if (!v11.whjgU(str9)) {
                        str9.getClass();
                        bundle3.putString("appId", str9.trim());
                    }
                    u11 u11Var = new u11(v11Var, jmVar);
                    h11 h11Var = (h11) l11Var;
                    Parcel ZcicS = h11Var.ZcicS();
                    o8.ezDzCv6(ZcicS, bundle3);
                    o8.l844Z(ZcicS, u11Var);
                    h11Var.MknLd6D(ZcicS, 2);
                    return;
                } catch (RemoteException e5) {
                    v11.ezDzCv6.ul9uLJUM(e5, "dismiss overlay display from: %s", str7);
                    return;
                }
            case 24:
                v11 v11Var2 = (v11) this.AAWjF6fH;
                o11 o11Var = (o11) this.QVd7WzeM;
                Billing_jm jmVar2 = (Billing_jm) this.ETXmI;
                String str10 = v11Var2.whjgU;
                try {
                    Ads_zlwsdO zlwsdo2 = v11Var2.f6rOkeW;
                    if (zlwsdo2 == null) {
                        throw null;
                    }
                    l11 l11Var2 = (l11) zlwsdo2.qLct9R1Ik;
                    if (l11Var2 == null) {
                        return;
                    }
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("callerPackage", str10);
                    bundle4.putBinder("windowToken", o11Var.f6rOkeW);
                    String str11 = o11Var.UgSSdblux;
                    if (!v11.whjgU(str11)) {
                        str11.getClass();
                        bundle4.putString("adFieldEnifd", str11.trim());
                    }
                    bundle4.putInt("layoutGravity", o11Var.ezDzCv6);
                    bundle4.putFloat("layoutVerticalMargin", o11Var.ul9uLJUM);
                    bundle4.putInt("displayMode", 0);
                    bundle4.putInt("triggerMode", 0);
                    bundle4.putInt("theme", 0);
                    bundle4.putInt("windowWidthPx", o11Var.l844Z);
                    if (!v11.whjgU(null)) {
                        throw null;
                    }
                    if (!v11.whjgU(null)) {
                        throw null;
                    }
                    String str12 = o11Var.whjgU;
                    if (!v11.whjgU(str12)) {
                        str12.getClass();
                        bundle4.putString("appId", str12.trim());
                    }
                    if (!v11.whjgU(null)) {
                        throw null;
                    }
                    bundle4.putBoolean("stableSessionToken", true);
                    u11 u11Var2 = new u11(v11Var2, jmVar2);
                    h11 h11Var2 = (h11) l11Var2;
                    Parcel ZcicS2 = h11Var2.ZcicS();
                    ZcicS2.writeString(str10);
                    o8.ezDzCv6(ZcicS2, bundle4);
                    o8.l844Z(ZcicS2, u11Var2);
                    h11Var2.MknLd6D(ZcicS2, 1);
                    return;
                } catch (RemoteException PoseTrack_e6) {
                    v11.ezDzCv6.ul9uLJUM(PoseTrack_e6, "show overlay display from: %s", str10);
                    return;
                }
            case 25:
                Bundle bundle5 = (Bundle) this.QVd7WzeM;
                nz1 nz1Var = (nz1) this.AAWjF6fH;
                xt1 xt1Var = (xt1) this.ETXmI;
                try {
                    bn bnVar = nz1Var.f6rOkeW;
                    if (bnVar == null) {
                        throw null;
                    }
                    am amVar = (am) ((IInterface) bnVar.rj2oTU);
                    if (amVar == null) {
                        return;
                    }
                    nAvv74nk navv74nk = (nAvv74nk) amVar;
                    Parcel rinpGNjq6 = navv74nk.rinpGNjq6();
                    int i6 = yl.f6rOkeW;
                    rinpGNjq6.writeInt(1);
                    bundle5.writeToParcel(rinpGNjq6, 0);
                    rinpGNjq6.writeStrongBinder(xt1Var);
                    navv74nk.oi1me3gJ(rinpGNjq6, 1);
                    return;
                } catch (RemoteException unused6) {
                    return;
                }
            case 26:
                ns1 ns1Var = (ns1) this.AAWjF6fH;
                Object obj4 = this.QVd7WzeM;
                Pair pair = (Pair) this.ETXmI;
                if (obj4 instanceof WebView) {
                    Context context5 = ns1Var.ezDzCv6;
                    h32.YjE2wtb2.UgSSdblux.getClass();
                    CookieManager f6rOkeW3 = jz1.f6rOkeW();
                    if (f6rOkeW3 != null) {
                        Ads_z = f6rOkeW3.acceptThirdPartyCookies((WebView) obj4);
                    }
                }
                HashMap hashMap3 = ns1Var.f6rOkeW;
                Boolean valueOf = Boolean.valueOf(Ads_z);
                kv1 kv1Var = (kv1) hashMap3.get(valueOf);
                if (kv1Var != null) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    if (kv1Var.ezDzCv6 > System.currentTimeMillis()) {
                        ns1Var.l844Z(kv1Var, pair, true);
                        return;
                    }
                }
                HashMap hashMap4 = ns1Var.whjgU;
                List list = (List) hashMap4.get(valueOf);
                if (list == null) {
                    list = new ArrayList();
                    hashMap4.put(valueOf, list);
                }
                list.add(pair);
                return;
            case 27:
                kx1 kx1Var = (kx1) this.AAWjF6fH;
                c41 c41Var = (c41) this.QVd7WzeM;
                w52 w52Var = (w52) this.ETXmI;
                MLInfer_a02 a02Var2 = kx1Var.ezDzCv6;
                l51 UgSSdblux = c41Var.UgSSdblux();
                ry1 ry1Var = a02Var2.HFMOOd6dn;
                ry1Var.getClass();
                t1 t1Var = a02Var2.ul9uLJUM;
                t1Var.getClass();
                t1Var.AAWjF6fH = h41.O6GpiiET(UgSSdblux);
                if (!UgSSdblux.isEmpty()) {
                    t1Var.yzolvGg = (w52) UgSSdblux.get(0);
                    w52Var.getClass();
                    t1Var.LyrUgTu = w52Var;
                }
                if (((w52) t1Var.ETXmI) == null) {
                    t1Var.ETXmI = t1.LjzdkTaiR(ry1Var, (h41) t1Var.AAWjF6fH, (w52) t1Var.yzolvGg, (a7) t1Var.ADIKda);
                }
                t1Var.O6GpiiET(ry1Var.VDagiOUD());
                return;
            case 28:
                Pair pair2 = (Pair) this.QVd7WzeM;
                ((MLInfer_a02) ((qx1) this.AAWjF6fH).whjgU.qLct9R1Ik).qLct9R1Ik(((Integer) pair2.first).intValue(), (w52) pair2.second, (mhYgwG) this.ETXmI);
                return;
            default:
                c62 c62Var = (c62) this.AAWjF6fH;
                i42 i42Var2 = (i42) this.QVd7WzeM;
                dt1 dt1Var2 = (dt1) this.ETXmI;
                c62Var.getClass();
                String str13 = to0.f6rOkeW;
                MLInfer_a02 a02Var3 = ((su1) c62Var.whjgU).ADIKda.u7AVZt5;
                ty1 kYyJL6z2 = a02Var3.kYyJL6z();
                a02Var3.rj2oTU(kYyJL6z2, 1009, new MediaCodec_q20(kYyJL6z2, i42Var2, dt1Var2));
                return;
        }
    }

    public /* synthetic */ WorkMgr_Kbtp3P(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public /* synthetic */ WorkMgr_Kbtp3P(int i, Object obj, Object obj2, Object obj3, boolean Ads_z) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    public /* synthetic */ WorkMgr_Kbtp3P(Context context, EOjDpU eOjDpU, Cvjyfc8Hy cvjyfc8Hy) {
        this.ADIKda = 6;
        this.QVd7WzeM = context;
        this.AAWjF6fH = eOjDpU;
        this.ETXmI = cvjyfc8Hy;
    }

    public /* synthetic */ WorkMgr_Kbtp3P(UI_vz0 vz0Var, HashMap hashMap, Context context) {
        this.ADIKda = 22;
        this.AAWjF6fH = vz0Var;
        this.ETXmI = hashMap;
        this.QVd7WzeM = context;
    }

    public /* synthetic */ WorkMgr_Kbtp3P() {
        this.ADIKda = 2;
    }

    public WorkMgr_Kbtp3P(WorkMgr_QuMH90fp quMH90fp, tWQNJN twqnjn, UI_un0 un0Var) {
        this.ADIKda = 3;
        quMH90fp.getClass();
        this.AAWjF6fH = quMH90fp;
        this.QVd7WzeM = twqnjn;
        this.ETXmI = un0Var;
    }
}
