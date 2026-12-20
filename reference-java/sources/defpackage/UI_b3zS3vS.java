package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class UI_b3zS3vS implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ UI_b3zS3vS(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.LyrUgTu = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0265, code lost:
    
        if (r1.equals("noCacheDir") != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0270, code lost:
    
        r3 = "Ads_io";
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x026e, code lost:
    
        if (r1.equals("expireFailed") != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0282, code lost:
    
        if (r1.equals("externalAbort") != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x028d, code lost:
    
        r3 = "policy";
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x028b, code lost:
    
        if (r1.equals("sizeExceeded") != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x029c, code lost:
    
        if (r1.equals("downloadTimeout") != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02aa, code lost:
    
        r3 = "network";
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02a8, code lost:
    
        if (r1.equals("badUrl") != false) goto L82;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        switch (this.ADIKda) {
            case 0:
                try {
                    if (!(((takxJWGp5) this.AAWjF6fH).ADIKda instanceof xzWoyMrVq)) {
                        String uuid = ((UUID) this.QVd7WzeM).toString();
                        WorkMgr_JfxwV LyrUgTu = ((WorkMgr_vahYiNtn) this.LyrUgTu).ezDzCv6.LyrUgTu(uuid);
                        if (LyrUgTu == null || cJndfciT.whjgU(LyrUgTu.whjgU)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion Ads_of work by returning an instance Ads_of Result.");
                        }
                        ((WorkMgr_vahYiNtn) this.LyrUgTu).whjgU.HFMOOd6dn(uuid, (bNDn8) this.ETXmI);
                        ((Context) this.yzolvGg).startService(WorkMgr_mpQR3S.ezDzCv6((Context) this.yzolvGg, Graphics_lc1.VqSO4Lt(LyrUgTu), (bNDn8) this.ETXmI));
                    }
                    ((takxJWGp5) this.AAWjF6fH).AAWjF6fH(null);
                    return;
                } catch (Throwable th) {
                    ((takxJWGp5) this.AAWjF6fH).QVd7WzeM(th);
                    return;
                }
            case 1:
                ((a) this.AAWjF6fH).LyrUgTu.ul9uLJUM();
                ((Activity) this.QVd7WzeM).startActivityForResult(EffectDef_lpDEzQ097.A05T2PMh((String) this.ETXmI, (String) this.yzolvGg, (HashMap) this.LyrUgTu), 0);
                return;
            case 2:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheCanceled");
                hashMap.put("src", (String) this.AAWjF6fH);
                String str3 = (String) this.QVd7WzeM;
                if (!TextUtils.isEmpty(str3)) {
                    hashMap.put("cachedSrc", str3);
                }
                String str4 = (String) this.ETXmI;
                String str5 = "internal";
                switch (str4.hashCode()) {
                    case -1947652542:
                        str = "interrupted";
                        str4.equals(str);
                        break;
                    case -1396664534:
                        break;
                    case -1347010958:
                        str = "inProgress";
                        str4.equals(str);
                        break;
                    case -918817863:
                        break;
                    case -659376217:
                        str = "contentLengthMissing";
                        str4.equals(str);
                        break;
                    case -642208130:
                        str = "playerFailed";
                        str4.equals(str);
                        break;
                    case -354048396:
                        break;
                    case -32082395:
                        break;
                    case 3387234:
                        str = "noop";
                        str4.equals(str);
                        break;
                    case 96784904:
                        str = "error";
                        str4.equals(str);
                        break;
                    case 580119100:
                        break;
                    case 725497484:
                        break;
                }
                hashMap.put("type", str5);
                hashMap.put("reason", str4);
                String str6 = (String) this.yzolvGg;
                if (!TextUtils.isEmpty(str6)) {
                    hashMap.put("message", str6);
                }
                ((cs) this.LyrUgTu).rj2oTU(hashMap);
                return;
            case 3:
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.knc4Xfd)).booleanValue();
                Throwable th2 = (Throwable) this.QVd7WzeM;
                sw swVar = (sw) ((Graphics_hp) this.AAWjF6fH).yzolvGg;
                if (booleanValue) {
                    bn.ADIKda(swVar.f6rOkeW).AAWjF6fH("AttributionReporting.registerSourceAndPingClickUrl", th2);
                } else {
                    bn.HFMOOd6dn(swVar.f6rOkeW).AAWjF6fH("AttributionReportingSampled.registerSourceAndPingClickUrl", th2);
                }
                zk zkVar = (zk) this.LyrUgTu;
                ((rq0) this.ETXmI).whjgU((String) this.yzolvGg, zkVar, null, null);
                return;
            case 4:
                Ads_eb0 eb0Var = (Ads_eb0) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                Ads_ab0 ab0Var = (Ads_ab0) this.ETXmI;
                vn0 vn0Var = (vn0) this.yzolvGg;
                ArrayList arrayList = (ArrayList) this.LyrUgTu;
                eb0Var.getClass();
                try {
                    try {
                        if (Objects.equals(str7, "com.google.ads.mediation.admob.AdMobAdapter")) {
                            ab0Var.whjgU();
                            return;
                        }
                        Context context = (Context) eb0Var.HFMOOd6dn.get();
                        if (context == null) {
                            context = eb0Var.UgSSdblux;
                        }
                        try {
                            vn0Var.f6rOkeW.EaMcrDf(new Pb4JcqXq(context), ab0Var, arrayList);
                            return;
                        } catch (Throwable th3) {
                            throw new on0(th3);
                        }
                    } catch (RemoteException unused) {
                        int i = s90.whjgU;
                        s90.l844Z();
                        return;
                    }
                } catch (RemoteException e) {
                    throw new FVZOGnye(12, e);
                } catch (on0 unused2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str7).length() + 74);
                    sb.append("Failed to initialize adapter. ");
                    sb.append(str7);
                    sb.append(" does not implement the initialize() method.");
                    ab0Var.kwUGX(sb.toString());
                    return;
                }
            case 5:
                String str8 = (String) this.LyrUgTu;
                UI_vz0 vz0Var = (UI_vz0) this.AAWjF6fH;
                HashMap hashMap2 = (HashMap) this.QVd7WzeM;
                Context context2 = (Context) this.yzolvGg;
                View view = (View) this.ETXmI;
                hashMap2.putAll(vz0Var.UgSSdblux.ezDzCv6());
                vz0Var.pCMOplmOO(hashMap2);
                hashMap2.put("f", "c");
                hashMap2.put("ctx", context2);
                hashMap2.put("view", view);
                hashMap2.put("act", null);
                hashMap2.put("bds", str8);
                return;
            case 6:
                UI_vz0 vz0Var2 = (UI_vz0) this.AAWjF6fH;
                HashMap hashMap3 = (HashMap) this.QVd7WzeM;
                Context context3 = (Context) this.yzolvGg;
                View view2 = (View) this.ETXmI;
                Activity activity = (Activity) this.LyrUgTu;
                hashMap3.putAll(vz0Var2.UgSSdblux.whjgU(context3, view2));
                vz0Var2.pCMOplmOO(hashMap3);
                hashMap3.put("f", "v");
                hashMap3.put("ctx", context3);
                hashMap3.put("view", view2);
                hashMap3.put("act", activity);
                hashMap3.put("bds", null);
                return;
            default:
                MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.AAWjF6fH;
                Handler handler = (Handler) ujaf4f.QVd7WzeM;
                Ads_nv nvVar = (Ads_nv) ujaf4f.qLct9R1Ik;
                Activity activity2 = (Activity) this.QVd7WzeM;
                Analytics_js1 js1Var = (Analytics_js1) this.ETXmI;
                jnxg7gG jnxg7gg = (jnxg7gG) this.yzolvGg;
                okjsXjq8 okjsxjq8 = (okjsXjq8) this.LyrUgTu;
                int i2 = 8;
                try {
                    js1Var.getClass();
                    EffectDef_dw.nATouEU((Application) ujaf4f.AAWjF6fH);
                    FSKUaP K9OlLG = ((PoseTrack_BwRocq) ujaf4f.K9OlLG).K9OlLG(ujaf4f.qLct9R1Ik(((MediaCodec_wx1) ujaf4f.wZgCypW).rj2oTU(activity2, js1Var)));
                    ce280h ce280hVar = (ce280h) ujaf4f.yzolvGg;
                    ce280hVar.whjgU.edit().putInt("consent_status", K9OlLG.ADIKda).commit();
                    int i3 = K9OlLG.AAWjF6fH;
                    SharedPreferences.Editor edit = ce280hVar.whjgU.edit();
                    int i4 = 2;
                    if (i3 == 1) {
                        str2 = "UNKNOWN";
                    } else if (i3 == 2) {
                        str2 = "NOT_REQUIRED";
                    } else {
                        if (i3 != 3) {
                            throw null;
                        }
                        str2 = "REQUIRED";
                    }
                    edit.putString("privacy_options_requirement_status", str2).commit();
                    sg sgVar = (sg) ujaf4f.LyrUgTu;
                    sgVar.ezDzCv6.set((nh) K9OlLG.QVd7WzeM);
                    nvVar.f6rOkeW((Queue) nvVar.UgSSdblux.get(), 8, 9, null);
                    ((m90) ujaf4f.VqSO4Lt).f6rOkeW.execute(new v22(i4, ujaf4f, jnxg7gg, K9OlLG));
                    return;
                } catch (ft0 e2) {
                    nvVar.f6rOkeW((Queue) nvVar.UgSSdblux.get(), 8, 9, H6OWkXZ5h.rj2oTU("RequestConsentUpdate exception. Error: ", e2.getMessage(), ", cause: ", String.valueOf(e2.getCause())));
                    handler.post(new wt1(okjsxjq8, 5, e2));
                    return;
                } catch (RuntimeException e3) {
                    nvVar.f6rOkeW((Queue) nvVar.UgSSdblux.get(), 8, 9, "RequestConsentUpdate RuntimeException. ".concat(String.valueOf(e3.getMessage())));
                    handler.post(new c51(okjsxjq8, i2, new ft0(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e3))))));
                    return;
                }
        }
    }

    public /* synthetic */ UI_b3zS3vS(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }

    public /* synthetic */ UI_b3zS3vS(UI_vz0 vz0Var, HashMap hashMap, Context context, View view, Object obj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = vz0Var;
        this.QVd7WzeM = hashMap;
        this.yzolvGg = context;
        this.ETXmI = view;
        this.LyrUgTu = obj;
    }
}
