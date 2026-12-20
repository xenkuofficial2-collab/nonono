package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class UI_rg implements yg {
    public final /* synthetic */ int f6rOkeW;
    public static final /* synthetic */ UI_rg whjgU = new UI_rg(20);
    public static final /* synthetic */ UI_rg ezDzCv6 = new UI_rg(21);
    public static final /* synthetic */ UI_rg ul9uLJUM = new UI_rg(22);
    public static final /* synthetic */ UI_rg l844Z = new UI_rg(23);
    public static final /* synthetic */ UI_rg UgSSdblux = new UI_rg(24);
    public static final /* synthetic */ UI_rg HFMOOd6dn = new UI_rg(27);

    public /* synthetic */ UI_rg(int i) {
        this.f6rOkeW = i;
    }

    public static final Integer ezDzCv6(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = (String) map.get(str);
            String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(str.length() + 39 + String.valueOf(str2).length()), "Precache invalid numeric parameter '", str, "': ", str2);
            int i = s90.whjgU;
            s90.HFMOOd6dn(wZgCypW);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b3, code lost:
    
        if (r2.setExecutable(true, false) == false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void whjgU(Object obj, Map map) {
        cs csVar;
        ur urVar;
        cs csVar2;
        UI_zs zsVar = (UI_zs) obj;
        if (s90.AAWjF6fH(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            s90.ezDzCv6("Precache GMSG: ".concat(jSONObject.toString()));
        }
        vr vrVar = h32.YjE2wtb2.efpUr;
        if (map.containsKey("abort")) {
            if (vrVar.l844Z(zsVar)) {
                return;
            }
            s90.HFMOOd6dn("Precache abort but Ads_no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer ezDzCv62 = ezDzCv6("periodicReportIntervalMs", map);
        ezDzCv6("exoPlayerRenderingIntervalMs", map);
        ezDzCv6("exoPlayerIdleIntervalMs", map);
        hr hrVar = new hr((String) map.get("flags"));
        ur urVar2 = null;
        int i = 0;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        strArr2[i2] = jSONArray.getString(i2);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    s90.HFMOOd6dn("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (hrVar.QVd7WzeM) {
                ArrayList arrayList = vrVar.ADIKda;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    urVar = (ur) obj2;
                    if (urVar.AAWjF6fH == zsVar && str.equals(urVar.ETXmI)) {
                        break;
                    }
                }
                urVar = null;
                if (urVar == null) {
                    s90.HFMOOd6dn("Precache task Net_is already running.");
                    return;
                }
                if (zsVar.ADIKda() == null) {
                    s90.HFMOOd6dn("Precache requires a dependency provider.");
                    return;
                }
                Integer ezDzCv63 = ezDzCv6("player", map);
                if (ezDzCv63 == null) {
                    ezDzCv63 = 0;
                }
                if (ezDzCv62 != null) {
                    zsVar.y5Wb1RRUB(ezDzCv62.intValue());
                }
                int intValue = ezDzCv63.intValue();
                Object obj3 = zsVar.ADIKda().QVd7WzeM;
                if (intValue > 0) {
                    int i4 = rs.wDcZsq.get();
                    if (i4 < hrVar.HFMOOd6dn) {
                        gs gsVar = new gs(zsVar);
                        rs rsVar = new rs(zsVar.getContext(), hrVar, (UI_zs) gsVar.QVd7WzeM.get(), null);
                        int i5 = s90.whjgU;
                        s90.UgSSdblux("ExoPlayerAdapter initialized.");
                        gsVar.ETXmI = rsVar;
                        rsVar.qLct9R1Ik = gsVar;
                        csVar2 = gsVar;
                    } else {
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rj2oTU)).booleanValue()) {
                            i4 = fs.LjzdkTaiR.get();
                        }
                        csVar2 = i4 < hrVar.whjgU ? new fs(zsVar, hrVar) : new es(zsVar);
                    }
                } else {
                    Net_ds dsVar = new Net_ds(zsVar);
                    File cacheDir = dsVar.ADIKda.getCacheDir();
                    if (cacheDir == null) {
                        int i6 = s90.whjgU;
                        s90.HFMOOd6dn("Context.getCacheDir() returned null");
                        csVar2 = dsVar;
                    } else {
                        File file = new File(new File(cacheDir, "admobVideoStreams").getPath());
                        dsVar.ETXmI = file;
                        if (file.isDirectory() || file.mkdirs()) {
                            if (file.setReadable(true, false)) {
                                csVar2 = dsVar;
                            }
                            String valueOf = String.valueOf(file.getAbsolutePath());
                            int i7 = s90.whjgU;
                            s90.HFMOOd6dn("Could not set cache file permissions at ".concat(valueOf));
                            dsVar.ETXmI = null;
                            csVar2 = dsVar;
                        } else {
                            String valueOf2 = String.valueOf(file.getAbsolutePath());
                            int Ads_i8 = s90.whjgU;
                            s90.HFMOOd6dn("Could not create preload cache directory at ".concat(valueOf2));
                            dsVar.ETXmI = null;
                            csVar2 = dsVar;
                        }
                    }
                }
                new ur(zsVar, csVar2, str, strArr).UJwlhs();
                csVar = csVar2;
            } else {
                ArrayList arrayList2 = vrVar.ADIKda;
                int size2 = arrayList2.size();
                int UI_i9 = 0;
                while (UI_i9 < size2) {
                    Object obj4 = arrayList2.get(UI_i9);
                    UI_i9++;
                    urVar = (ur) obj4;
                    if (urVar.AAWjF6fH == zsVar) {
                        break;
                    }
                }
                urVar = null;
                if (urVar == null) {
                }
            }
        } else {
            ArrayList arrayList3 = vrVar.ADIKda;
            int size3 = arrayList3.size();
            while (true) {
                if (i >= size3) {
                    break;
                }
                Object obj5 = arrayList3.get(i);
                i++;
                ur urVar3 = (ur) obj5;
                if (urVar3.AAWjF6fH == zsVar) {
                    urVar2 = urVar3;
                    break;
                }
            }
            if (urVar2 == null) {
                s90.HFMOOd6dn("Precache must specify a source.");
                return;
            }
            csVar = urVar2.QVd7WzeM;
        }
        Integer ezDzCv64 = ezDzCv6("minBufferMs", map);
        if (ezDzCv64 != null) {
            csVar.LyrUgTu(ezDzCv64.intValue());
        }
        Integer ezDzCv65 = ezDzCv6("maxBufferMs", map);
        if (ezDzCv65 != null) {
            csVar.yzolvGg(ezDzCv65.intValue());
        }
        Integer ezDzCv66 = ezDzCv6("bufferForPlaybackMs", map);
        if (ezDzCv66 != null) {
            csVar.wZgCypW(ezDzCv66.intValue());
        }
        Integer ezDzCv67 = ezDzCv6("bufferForPlaybackAfterRebufferMs", map);
        if (ezDzCv67 != null) {
            csVar.K9OlLG(ezDzCv67.intValue());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(3:85|86|87)|(11:124|125|(10:91|(1:93)|94|(1:96)|97|(1:99)|100|(1:102)|103|(2:105|(1:107)))|108|109|110|(1:112)(1:120)|113|114|116|117)|89|(0)|108|109|110|(0)(0)|113|114|116|117|83) */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0339, code lost:
    
        r0 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0322, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0323, code lost:
    
        defpackage.h32.YjE2wtb2.pCMOplmOO.ul9uLJUM(r3.toString(), r0);
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02d2  */
    @Override // defpackage.yg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(Object obj, Map map) {
        JSONObject UgSSdblux2;
        JSONObject ETXmI;
        yc0 yc0Var;
        yc0 yc0Var2;
        yc0 yc0Var3;
        String str;
        String str2;
        Ads_zlwsdO zlwsdo;
        char c;
        boolean Ads_z;
        String optString;
        String optString2;
        String optString3;
        String optString4;
        String optString5;
        String optString6;
        String optString7;
        Intent parseUri;
        char c2 = 0;
        r7 = 0;
        int i = 0;
        boolean z2 = true;
        switch (this.f6rOkeW) {
            case 0:
                UI_zs zsVar = (UI_zs) obj;
                WindowManager windowManager = (WindowManager) zsVar.getContext().getSystemService("window");
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i2 = displayMetrics.widthPixels;
                int i3 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                HashMap hashMap = new HashMap();
                ((View) zsVar).getLocationInWindow(iArr);
                hashMap.put("xInPixels", Integer.valueOf(iArr[0]));
                cJndfciT.v1apS(iArr[1], hashMap, "yInPixels", i2, "windowWidthInPixels");
                hashMap.put("windowHeightInPixels", Integer.valueOf(i3));
                zsVar.ezDzCv6("locationReady", hashMap);
                int i4 = s90.whjgU;
                s90.HFMOOd6dn("GET LOCATION COMPILED");
                return;
            case 1:
                UI_zs zsVar2 = (UI_zs) obj;
                xe tDwmhV29 = zsVar2.tDwmhV29();
                if (tDwmhV29 == null || (UgSSdblux2 = tDwmhV29.UgSSdblux()) == null) {
                    zsVar2.ul9uLJUM("nativeAdViewSignalsReady", new JSONObject());
                    return;
                } else {
                    zsVar2.ul9uLJUM("nativeAdViewSignalsReady", UgSSdblux2);
                    return;
                }
            case 2:
                UI_zs zsVar3 = (UI_zs) obj;
                xe tDwmhV292 = zsVar3.tDwmhV29();
                if (tDwmhV292 == null || (ETXmI = tDwmhV292.ETXmI()) == null) {
                    zsVar3.ul9uLJUM("nativeClickMetaReady", new JSONObject());
                    return;
                } else {
                    zsVar3.ul9uLJUM("nativeClickMetaReady", ETXmI);
                    return;
                }
            case 3:
                UI_zs zsVar4 = (UI_zs) obj;
                CoGiQC coGiQC = h32.YjE2wtb2.rj2oTU;
                Context context = zsVar4.getContext();
                synchronized (coGiQC) {
                    coGiQC.ETXmI = zsVar4;
                    if (!coGiQC.ezDzCv6(context)) {
                        coGiQC.l844Z("Unable to bind", "on_play_store_bind");
                        return;
                    }
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("action", "fetch_completed");
                    coGiQC.UgSSdblux("on_play_store_bind", hashMap2);
                    return;
                }
            case 4:
                UI_zs zsVar5 = (UI_zs) obj;
                if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
                    s90.f6rOkeW("Missing App Id, cannot show LMD Overlay without it");
                    return;
                }
                n11 n11Var = new n11();
                n11Var.ezDzCv6 = 8388691;
                byte Ads_b = (byte) (n11Var.HFMOOd6dn | 1);
                n11Var.ul9uLJUM = -1.0f;
                n11Var.HFMOOd6dn = (byte) (((byte) (((byte) (((byte) (Ads_b | 2)) | 4)) | 8)) | 16);
                n11Var.whjgU = (String) map.get("appId");
                n11Var.l844Z = zsVar5.getWidth();
                n11Var.HFMOOd6dn = (byte) (n11Var.HFMOOd6dn | 32);
                IBinder windowToken = zsVar5.EdgpIq().getWindowToken();
                if (windowToken == null) {
                    Analytics_hLre3N.HFMOOd6dn("Null windowToken");
                    return;
                }
                n11Var.f6rOkeW = windowToken;
                if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
                    n11Var.ezDzCv6 = Integer.parseInt((String) map.get("gravityY")) | Integer.parseInt((String) map.get("gravityX"));
                    n11Var.HFMOOd6dn = (byte) (n11Var.HFMOOd6dn | 1);
                } else {
                    n11Var.ezDzCv6 = 81;
                    n11Var.HFMOOd6dn = (byte) (n11Var.HFMOOd6dn | 1);
                }
                if (map.containsKey("verticalMargin")) {
                    n11Var.ul9uLJUM = Float.parseFloat((String) map.get("verticalMargin"));
                    n11Var.HFMOOd6dn = (byte) (n11Var.HFMOOd6dn | 2);
                } else {
                    n11Var.ul9uLJUM = 0.02f;
                    n11Var.HFMOOd6dn = (byte) (n11Var.HFMOOd6dn | 2);
                }
                if (map.containsKey("enifd")) {
                    n11Var.UgSSdblux = (String) map.get("enifd");
                }
                try {
                    h32.YjE2wtb2.rj2oTU.ul9uLJUM(zsVar5, n11Var.f6rOkeW());
                    return;
                } catch (NullPointerException e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DefaultGmsgHandlers.ShowLMDOverlay", e);
                    s90.f6rOkeW("Missing parameters for LMD Overlay show request");
                    return;
                }
            case 5:
                CoGiQC coGiQC2 = h32.YjE2wtb2.rj2oTU;
                if (!coGiQC2.ADIKda || (yc0Var = (yc0) coGiQC2.yzolvGg) == null) {
                    s90.f6rOkeW("LastMileDelivery not connected");
                    return;
                } else {
                    ((v11) yc0Var.AAWjF6fH).f6rOkeW(coGiQC2.HFMOOd6dn(), (Billing_jm) coGiQC2.LyrUgTu, 1);
                    coGiQC2.UgSSdblux("onLMDOverlayExpand", new HashMap());
                    return;
                }
            case 6:
                CoGiQC coGiQC3 = h32.YjE2wtb2.rj2oTU;
                if (!coGiQC3.ADIKda || (yc0Var2 = (yc0) coGiQC3.yzolvGg) == null) {
                    s90.f6rOkeW("LastMileDelivery not connected");
                    return;
                } else {
                    ((v11) yc0Var2.AAWjF6fH).f6rOkeW(coGiQC3.HFMOOd6dn(), (Billing_jm) coGiQC3.LyrUgTu, 2);
                    coGiQC3.UgSSdblux("onLMDOverlayCollapse", new HashMap());
                    return;
                }
            case 7:
                CoGiQC coGiQC4 = h32.YjE2wtb2.rj2oTU;
                if (!coGiQC4.ADIKda || (yc0Var3 = (yc0) coGiQC4.yzolvGg) == null) {
                    s90.f6rOkeW("LastMileDelivery not connected");
                    return;
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BoG8w)).booleanValue() || TextUtils.isEmpty((String) coGiQC4.QVd7WzeM)) {
                    String str3 = (String) coGiQC4.AAWjF6fH;
                    if (str3 != null) {
                        str2 = str3;
                        str = null;
                        m11 m11Var = new m11(str2, str);
                        Billing_jm jmVar = (Billing_jm) coGiQC4.LyrUgTu;
                        v11 v11Var = (v11) yc0Var3.AAWjF6fH;
                        zlwsdo = v11Var.f6rOkeW;
                        if (zlwsdo != null) {
                            v11.ezDzCv6.ezDzCv6("error: %s", "Play Store not found.");
                            return;
                        } else {
                            if (v11.ezDzCv6(jmVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(str2, str))) {
                                zlwsdo.QVd7WzeM(new UI_qs(zlwsdo, 29, new WorkMgr_Kbtp3P(23, v11Var, m11Var, jmVar)));
                                return;
                            }
                            return;
                        }
                    }
                    coGiQC4.l844Z("Missing session token and/or appId", "onLMDupdate");
                    str = null;
                } else {
                    str = (String) coGiQC4.QVd7WzeM;
                }
                str2 = null;
                m11 m11Var2 = new m11(str2, str);
                Billing_jm jmVar2 = (Billing_jm) coGiQC4.LyrUgTu;
                v11 v11Var2 = (v11) yc0Var3.AAWjF6fH;
                zlwsdo = v11Var2.f6rOkeW;
                if (zlwsdo != null) {
                }
                break;
            case 8:
                UI_zs zsVar6 = (UI_zs) obj;
                try {
                    sv0 UgSSdblux3 = sv0.UgSSdblux(zsVar6.getContext());
                    UgSSdblux3.getClass();
                    synchronized (sv0.class) {
                        UgSSdblux3.ezDzCv6(false);
                    }
                    tv0.UgSSdblux(zsVar6.getContext()).HFMOOd6dn();
                    UI_uv0.ADIKda(zsVar6.getContext()).yzolvGg();
                    return;
                } catch (IOException e2) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DefaultGmsgHandlers.ResetPaid", e2);
                    return;
                }
            case 9:
                UI_zs zsVar7 = (UI_zs) obj;
                try {
                    String str4 = (String) map.get("enabled");
                    UI_rg rgVar = xg.f6rOkeW;
                    if (EffectDef_p54LN8d.y5Wb1RRUB(str4, "true") || EffectDef_p54LN8d.y5Wb1RRUB(str4, "false")) {
                        GLRender_qv0 O6GpiiET = GLRender_qv0.O6GpiiET(zsVar7.getContext());
                        boolean parseBoolean = Boolean.parseBoolean(str4);
                        O6GpiiET.getClass();
                        synchronized (GLRender_qv0.class) {
                            ((WorkMgr_UtE8I3HR0) O6GpiiET.ADIKda).v1apS(Boolean.valueOf(parseBoolean), "paidv2_user_option");
                        }
                        return;
                    }
                    return;
                } catch (IOException e3) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled", e3);
                    return;
                }
            case 10:
                UI_zs zsVar8 = (UI_zs) obj;
                try {
                    JSONObject jSONObject = new JSONObject((String) map.get("args"));
                    Iterator<String> keys = jSONObject.keys();
                    SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(zsVar8.getContext()).edit();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Object obj2 = jSONObject.get(next);
                        if (obj2 instanceof Integer) {
                            edit.putInt(next, ((Integer) obj2).intValue());
                        } else if (obj2 instanceof Long) {
                            edit.putLong(next, ((Long) obj2).longValue());
                        } else if (obj2 instanceof Double) {
                            edit.putFloat(next, ((Double) obj2).floatValue());
                        } else if (obj2 instanceof Float) {
                            edit.putFloat(next, ((Float) obj2).floatValue());
                        } else if (obj2 instanceof Boolean) {
                            edit.putBoolean(next, ((Boolean) obj2).booleanValue());
                        } else if (obj2 instanceof String) {
                            edit.putString(next, (String) obj2);
                        }
                    }
                    edit.apply();
                    return;
                } catch (JSONException e4) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("GMSG write local storage KV pairs handler", e4);
                    return;
                }
            case 11:
                UI_zs zsVar9 = (UI_zs) obj;
                try {
                    JSONArray jSONArray = new JSONArray((String) map.get("args"));
                    SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(zsVar9.getContext()).edit();
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        edit2.remove(jSONArray.getString(i5));
                    }
                    edit2.apply();
                    return;
                } catch (JSONException e5) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("GMSG clear local storage keys handler", e5);
                    return;
                }
            case 12:
                UI_zs zsVar10 = (UI_zs) obj;
                if (zsVar10.NypfFTf() != null) {
                    zsVar10.NypfFTf().kwUGX(3);
                }
                UI_qPOQV9uC nRQYckxJL = zsVar10.nRQYckxJL();
                if (nRQYckxJL != null) {
                    nRQYckxJL.wZgCypW();
                    return;
                }
                UI_qPOQV9uC JYycKj = zsVar10.JYycKj();
                if (JYycKj != null) {
                    JYycKj.wZgCypW();
                    return;
                } else {
                    int i6 = s90.whjgU;
                    s90.HFMOOd6dn("A GMSG tried to close something that wasn't an overlay.");
                    return;
                }
            case 13:
                ((UI_zs) obj).VIhQS3("1".equals(map.get("custom_close")));
                return;
            case 14:
                String valueOf = String.valueOf((String) map.get("string"));
                int i7 = s90.whjgU;
                s90.UgSSdblux("Received log message: ".concat(valueOf));
                return;
            case 15:
                xe tDwmhV293 = ((UI_zs) obj).tDwmhV29();
                if (tDwmhV293 != null) {
                    tDwmhV293.mo11f6rOkeW();
                    return;
                }
                return;
            case 16:
                ((UI_zs) obj).eV98xC0(!Boolean.parseBoolean((String) map.get("disabled")));
                return;
            case 17:
                UI_zs zsVar11 = (UI_zs) obj;
                String str5 = (String) map.get("action");
                if ("pause".equals(str5)) {
                    zsVar11.JDp16();
                    return;
                } else {
                    if ("resume".equals(str5)) {
                        zsVar11.lfEweIeJ();
                        return;
                    }
                    return;
                }
            case 18:
                UI_zs zsVar12 = (UI_zs) obj;
                if (map.containsKey("start")) {
                    Graphics_xt WfEYtijf = zsVar12.WfEYtijf();
                    synchronized (WfEYtijf.ETXmI) {
                    }
                    WfEYtijf.jFnKp++;
                    WfEYtijf.A05T2PMh();
                    return;
                }
                if (map.containsKey("stop")) {
                    r0.jFnKp--;
                    zsVar12.WfEYtijf().A05T2PMh();
                    return;
                }
                if (map.containsKey("cancel")) {
                    Graphics_xt WfEYtijf2 = zsVar12.WfEYtijf();
                    ja jaVar = WfEYtijf2.AAWjF6fH;
                    if (jaVar != null) {
                        jaVar.whjgU(10005);
                    }
                    WfEYtijf2.BeCsUfuE = true;
                    WfEYtijf2.v1apS = 10004;
                    WfEYtijf2.LjzdkTaiR = "Page loaded delay cancel.";
                    WfEYtijf2.A05T2PMh();
                    WfEYtijf2.ADIKda.destroy();
                    return;
                }
                return;
            case 19:
                UI_zs zsVar13 = (UI_zs) obj;
                if (map.containsKey("start")) {
                    zsVar13.K54fJgGL(true);
                }
                if (map.containsKey("stop")) {
                    zsVar13.K54fJgGL(false);
                    return;
                }
                return;
            case 20:
                UI_zs zsVar14 = (UI_zs) obj;
                UI_rg rgVar2 = xg.f6rOkeW;
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.It3EpOWBz)).booleanValue()) {
                    int Ads_i8 = s90.whjgU;
                    s90.HFMOOd6dn("canOpenAppGmsgHandler disabled.");
                    return;
                }
                String str6 = (String) map.get("package_name");
                if (TextUtils.isEmpty(str6)) {
                    int UI_i9 = s90.whjgU;
                    s90.HFMOOd6dn("Package name missing in canOpenApp GMSG.");
                    return;
                }
                HashMap hashMap3 = new HashMap();
                Boolean valueOf2 = Boolean.valueOf(zsVar14.getContext().getPackageManager().getLaunchIntentForPackage(str6) != null);
                hashMap3.put(str6, valueOf2);
                StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 13 + valueOf2.toString().length());
                sb.append("/canOpenApp;");
                sb.append(str6);
                sb.append(";");
                sb.append(valueOf2);
                s90.f6rOkeW(sb.toString());
                zsVar14.ezDzCv6("openableApp", hashMap3);
                return;
            case 21:
                UI_zs zsVar15 = (UI_zs) obj;
                UI_rg rgVar3 = xg.f6rOkeW;
                PackageManager packageManager = zsVar15.getContext().getPackageManager();
                try {
                    try {
                        JSONArray jSONArray2 = new JSONObject((String) map.get("data")).getJSONArray("intents");
                        JSONObject jSONObject2 = new JSONObject();
                        int i10 = 0;
                        while (i10 < jSONArray2.length()) {
                            try {
                                JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                                optString = jSONObject3.optString("id");
                                optString2 = jSONObject3.optString("u");
                                optString3 = jSONObject3.optString("i");
                                optString4 = jSONObject3.optString("m");
                                optString5 = jSONObject3.optString("p");
                                Ads_z = z2;
                                optString6 = jSONObject3.optString("c");
                                optString7 = jSONObject3.optString("intent_url");
                            } catch (JSONException unused) {
                                c = c2;
                                Ads_z = z2;
                                int i11 = s90.whjgU;
                                s90.l844Z();
                            }
                            if (!TextUtils.isEmpty(optString7)) {
                                try {
                                    parseUri = Intent.parseUri(optString7, 0);
                                } catch (URISyntaxException unused2) {
                                    String valueOf3 = String.valueOf(optString7);
                                    int i12 = s90.whjgU;
                                    "Error parsing the url: ".concat(valueOf3);
                                    s90.l844Z();
                                }
                                if (parseUri == null) {
                                    parseUri = new Intent();
                                    if (!TextUtils.isEmpty(optString2)) {
                                        parseUri.setData(Uri.parse(optString2));
                                    }
                                    if (!TextUtils.isEmpty(optString3)) {
                                        parseUri.setAction(optString3);
                                    }
                                    if (!TextUtils.isEmpty(optString4)) {
                                        parseUri.setType(optString4);
                                    }
                                    if (!TextUtils.isEmpty(optString5)) {
                                        parseUri.setPackage(optString5);
                                    }
                                    if (!TextUtils.isEmpty(optString6)) {
                                        String[] split = optString6.split("/", 2);
                                        if (split.length == 2) {
                                            parseUri.setComponent(new ComponentName(split[0], split[Ads_z ? 1 : 0]));
                                        }
                                    }
                                }
                                Intent intent = parseUri;
                                c = 0;
                                ResolveInfo resolveInfo = packageManager.resolveActivity(intent, Parser.ARGC_LIMIT);
                                jSONObject2.put(optString, resolveInfo == null ? Ads_z ? 1 : 0 : false);
                                i10++;
                                c2 = c;
                                z2 = Ads_z;
                            }
                            parseUri = null;
                            if (parseUri == null) {
                            }
                            Intent intent2 = parseUri;
                            c = 0;
                            ResolveInfo resolveInfo2 = packageManager.resolveActivity(intent2, Parser.ARGC_LIMIT);
                            jSONObject2.put(optString, resolveInfo2 == null ? Ads_z ? 1 : 0 : false);
                            i10++;
                            c2 = c;
                            z2 = Ads_z;
                        }
                        zsVar15.ul9uLJUM("openableIntents", jSONObject2);
                        return;
                    } catch (JSONException unused3) {
                        zsVar15.ul9uLJUM("openableIntents", new JSONObject());
                        return;
                    }
                } catch (JSONException unused4) {
                    zsVar15.ul9uLJUM("openableIntents", new JSONObject());
                    return;
                }
            case 22:
                UI_zs zsVar16 = (UI_zs) obj;
                UI_rg rgVar4 = xg.f6rOkeW;
                String str7 = (String) map.get("u");
                if (str7 == null) {
                    int i13 = s90.whjgU;
                    s90.HFMOOd6dn("URL missing from httpTrack GMSG.");
                    return;
                } else if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HFMOOd6dn)).booleanValue() || !str7.isEmpty()) {
                    new zh(zsVar16.getContext(), zsVar16.nccOKIk2y().ADIKda, str7, zsVar16.IexGxNR() != null ? zsVar16.IexGxNR().qKXwb9 : null).UJwlhs();
                    return;
                } else {
                    int i14 = s90.whjgU;
                    s90.HFMOOd6dn("URL Net_is empty from httpTrack GMSG.");
                    return;
                }
            case 23:
                UI_zs zsVar17 = (UI_zs) obj;
                UI_rg rgVar5 = xg.f6rOkeW;
                String str8 = (String) map.get("Ads_tx");
                String str9 = (String) map.get("ty");
                String str10 = (String) map.get("td");
                try {
                    int parseInt = Integer.parseInt(str8);
                    int parseInt2 = Integer.parseInt(str9);
                    int parseInt3 = Integer.parseInt(str10);
                    UI_c6 hRCPsn = zsVar17.hRCPsn();
                    if (hRCPsn != null) {
                        hRCPsn.whjgU.f6rOkeW(parseInt, parseInt2, parseInt3);
                        return;
                    }
                    return;
                } catch (NumberFormatException unused5) {
                    int i15 = s90.whjgU;
                    s90.HFMOOd6dn("Could not parse touch parameters from gmsg.");
                    return;
                }
            case 24:
                UI_zs zsVar18 = (UI_zs) obj;
                UI_rg rgVar6 = xg.f6rOkeW;
                String str11 = (String) map.get("urls");
                if (TextUtils.isEmpty(str11)) {
                    int i16 = s90.whjgU;
                    s90.HFMOOd6dn("URLs missing in canOpenURLs GMSG.");
                    return;
                }
                String[] split2 = str11.split(",");
                HashMap hashMap4 = new HashMap();
                PackageManager packageManager2 = zsVar18.getContext().getPackageManager();
                for (String str12 : split2) {
                    String[] split3 = str12.split(";", 2);
                    Boolean valueOf4 = Boolean.valueOf(packageManager2.resolveActivity(new Intent(split3.length > 1 ? split3[1].trim() : "android.intent.action.VIEW", Uri.parse(split3[0].trim())), Parser.ARGC_LIMIT) != null);
                    hashMap4.put(str12, valueOf4);
                    StringBuilder sb2 = new StringBuilder(str12.length() + 14 + valueOf4.toString().length());
                    sb2.append("/canOpenURLs;");
                    sb2.append(str12);
                    sb2.append(";");
                    sb2.append(valueOf4);
                    s90.f6rOkeW(sb2.toString());
                }
                zsVar18.ezDzCv6("openableURLs", hashMap4);
                return;
            case 25:
                UI_zs zsVar19 = (UI_zs) obj;
                vt HFMOOd6dn2 = zsVar19.HFMOOd6dn();
                if (HFMOOd6dn2 == null) {
                    try {
                        vt vtVar = new vt(zsVar19, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                        zsVar19.w1oFEcp8(vtVar);
                        HFMOOd6dn2 = vtVar;
                    } catch (NullPointerException | NumberFormatException PoseTrack_e6) {
                        int i17 = s90.whjgU;
                        s90.l844Z();
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("VideoMetaGmsgHandler.onGmsg", PoseTrack_e6);
                        return;
                    }
                }
                float parseFloat = Float.parseFloat((String) map.get("duration"));
                boolean equals = "1".equals(map.get("muted"));
                float parseFloat2 = Float.parseFloat((String) map.get("currentTime"));
                int parseInt4 = Integer.parseInt((String) map.get("playbackState"));
                if (parseInt4 >= 0 && parseInt4 <= 3) {
                    i = parseInt4;
                }
                String str13 = (String) map.get("aspectRatio");
                float parseFloat3 = TextUtils.isEmpty(str13) ? TimelineKeyframeEngine.ezDzCv6 : Float.parseFloat(str13);
                if (s90.AAWjF6fH(3)) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(parseFloat2).length() + 45 + String.valueOf(parseFloat).length() + 13 + String.valueOf(equals).length() + 19 + String.valueOf(i).length() + 17 + String.valueOf(str13).length());
                    sb3.append("Video Meta GMSG: currentTime : ");
                    sb3.append(parseFloat2);
                    sb3.append(" , duration : ");
                    sb3.append(parseFloat);
                    sb3.append(" , isMuted : ");
                    sb3.append(equals);
                    sb3.append(" , playbackState : ");
                    sb3.append(i);
                    sb3.append(" , aspectRatio : ");
                    sb3.append(str13);
                    s90.ezDzCv6(sb3.toString());
                }
                HFMOOd6dn2.hO8gI(parseFloat2, parseFloat, parseFloat3, i, equals);
                return;
            case 26:
                whjgU(obj, map);
                return;
            default:
                int i18 = s90.whjgU;
                s90.ezDzCv6("Show native ad policy validator overlay.");
                ((UI_zs) obj).EdgpIq().setVisibility(0);
                return;
        }
    }
}
