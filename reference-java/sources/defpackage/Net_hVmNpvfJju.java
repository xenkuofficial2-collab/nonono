package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.alluka.keyflawx.auth.AuthConfig;
import com.alluka.keyflawx.security.NativeGuardBridge;
import java.Ads_io.BufferedReader;
import java.Ads_io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class Net_hVmNpvfJju implements Runnable {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ Net_hVmNpvfJju(int i, Object obj, Object obj2) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
        this.CGCJaHsiIM = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0174, code lost:
    
        if (r2 == null) goto L63;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0141: MOVE (r13 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:119:0x0141 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        UI_dHa60aAs dha60aas;
        UI_dHa60aAs dha60aas2;
        UI_dHa60aAs dha60aas3;
        boolean Ads_z;
        List list;
        List list2;
        boolean z2;
        Integer bt1LRXd93;
        Integer bt1LRXd932;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        ArrayList arrayList;
        UI_dHa60aAs dha60aas4;
        int i = 2;
        int i2 = 0;
        int i3 = 0;
        boolean z3 = false;
        switch (this.VjuiSz15) {
            case 0:
                Net_N0o3gET n0o3gET = (Net_N0o3gET) this.GNJJJSAf;
                nbQfuPv nbqfupv = (nbQfuPv) this.CGCJaHsiIM;
                try {
                } catch (Exception e) {
                    Log.e("FirebaseAuthManager", "Authentication exception", e);
                    Context context = n0o3gET.VjuiSz15;
                    dha60aas = UI_dHa60aAs.CGCJaHsiIM;
                    if (dha60aas == null) {
                    }
                    dha60aas.GNJJJSAf("anonymous_login_failure");
                    n0o3gET.sJLpDVHI.post(new UI_LNEFTzcq1G(nbqfupv, e));
                    return;
                }
                if (n0o3gET.CGCJaHsiIM != null && n0o3gET.gF9zmS4 != null && System.currentTimeMillis() < n0o3gET.GKq38MfC - 300000) {
                    n0o3gET.VjuiSz15(nbqfupv, n0o3gET.CGCJaHsiIM, n0o3gET.gF9zmS4);
                    return;
                }
                String str = n0o3gET.UHRdfFZU;
                if (str != null && str.length() != 0 && n0o3gET.GNJJJSAf()) {
                    n0o3gET.VjuiSz15(nbqfupv, n0o3gET.CGCJaHsiIM, n0o3gET.gF9zmS4);
                    return;
                }
                if (n0o3gET.CGCJaHsiIM()) {
                    Context context2 = n0o3gET.VjuiSz15;
                    UI_dHa60aAs dha60aas5 = UI_dHa60aAs.CGCJaHsiIM;
                    if (dha60aas5 == null) {
                        synchronized (UI_dHa60aAs.class) {
                            dha60aas3 = UI_dHa60aAs.CGCJaHsiIM;
                            if (dha60aas3 == null) {
                                dha60aas3 = new UI_dHa60aAs(context2);
                                UI_dHa60aAs.CGCJaHsiIM = dha60aas3;
                            }
                        }
                        dha60aas5 = dha60aas3;
                    }
                    dha60aas5.GNJJJSAf("anonymous_login_success");
                    n0o3gET.VjuiSz15(nbqfupv, n0o3gET.CGCJaHsiIM, n0o3gET.gF9zmS4);
                    return;
                }
                if (n0o3gET.CGCJaHsiIM == null) {
                    String substring = DtCPkAhvHS.f7PKgqLlb0(UUID.randomUUID().toString()).substring(0, 16);
                    SpeIa36AK.UHRdfFZU(substring, "substring(...)");
                    String concat = "offline_".concat(substring);
                    n0o3gET.CGCJaHsiIM = concat;
                    n0o3gET.GNJJJSAf.edit().putString("firebase_uid", concat).apply();
                }
                Context context3 = n0o3gET.VjuiSz15;
                UI_dHa60aAs dha60aas6 = UI_dHa60aAs.CGCJaHsiIM;
                if (dha60aas6 == null) {
                    synchronized (UI_dHa60aAs.class) {
                        dha60aas2 = UI_dHa60aAs.CGCJaHsiIM;
                        if (dha60aas2 == null) {
                            dha60aas2 = new UI_dHa60aAs(context3);
                            UI_dHa60aAs.CGCJaHsiIM = dha60aas2;
                        }
                    }
                    dha60aas6 = dha60aas2;
                }
                dha60aas6.GNJJJSAf("anonymous_login_failure");
                String str2 = n0o3gET.CGCJaHsiIM;
                String str3 = n0o3gET.gF9zmS4;
                if (str3 == null) {
                    str3 = "";
                }
                n0o3gET.VjuiSz15(nbqfupv, str2, str3);
                return;
                Log.e("FirebaseAuthManager", "Authentication exception", e);
                Context context4 = n0o3gET.VjuiSz15;
                dha60aas = UI_dHa60aAs.CGCJaHsiIM;
                if (dha60aas == null) {
                    synchronized (UI_dHa60aAs.class) {
                        UI_dHa60aAs dha60aas7 = UI_dHa60aAs.CGCJaHsiIM;
                        if (dha60aas7 == null) {
                            dha60aas7 = new UI_dHa60aAs(context4);
                            UI_dHa60aAs.CGCJaHsiIM = dha60aas7;
                        }
                        dha60aas = dha60aas7;
                    }
                }
                dha60aas.GNJJJSAf("anonymous_login_failure");
                n0o3gET.sJLpDVHI.post(new UI_LNEFTzcq1G(nbqfupv, e));
                return;
            case 1:
                Activity activity = (Activity) this.GNJJJSAf;
                lavxrMEB lavxrmeb = (lavxrMEB) this.CGCJaHsiIM;
                if (activity.isFinishing()) {
                    return;
                }
                activity.getApplicationContext();
                if (lavxrmeb == null) {
                    return;
                }
                if (!lavxrmeb.VjuiSz15 || lavxrmeb.PQeTSVc) {
                    Graphics_YRGtOdXc.w0KhwPmH4(activity, lavxrmeb, 1);
                    return;
                }
                Pattern compile = Pattern.compile("[^0-9.]");
                SpeIa36AK.UHRdfFZU(compile, "compile(...)");
                String replaceAll = compile.matcher(AuthConfig.APP_VERSION).replaceAll(" ");
                SpeIa36AK.UHRdfFZU(replaceAll, "replaceAll(...)");
                String obj = DtCPkAhvHS.YlnM712G(replaceAll).toString();
                Pattern compile2 = Pattern.compile("\\s+");
                SpeIa36AK.UHRdfFZU(compile2, "compile(...)");
                SpeIa36AK.GKq38MfC(obj, "input");
                Matcher matcher = compile2.matcher(obj);
                if (matcher.find()) {
                    ArrayList arrayList2 = new ArrayList(10);
                    Ads_z = true;
                    do {
                        arrayList2.add(obj.subSequence(i2, matcher.start()).toString());
                        i2 = matcher.end();
                    } while (matcher.find());
                    arrayList2.add(obj.subSequence(i2, obj.length()).toString());
                    list = arrayList2;
                } else {
                    list = MLInfer_YEM40JkT.be1UVu8(obj.toString());
                    Ads_z = true;
                }
                String str4 = (String) B0lTMJw2.UycxZ1sk(list);
                if (str4 == null) {
                    str4 = "0";
                }
                String str5 = lavxrmeb.TmbWSdE;
                if (str5 == null) {
                    str5 = "0.0.0";
                }
                Pattern compile3 = Pattern.compile("[^0-9.]");
                SpeIa36AK.UHRdfFZU(compile3, "compile(...)");
                String replaceAll2 = compile3.matcher(str5).replaceAll(" ");
                SpeIa36AK.UHRdfFZU(replaceAll2, "replaceAll(...)");
                String obj2 = DtCPkAhvHS.YlnM712G(replaceAll2).toString();
                Pattern compile4 = Pattern.compile("\\s+");
                SpeIa36AK.UHRdfFZU(compile4, "compile(...)");
                SpeIa36AK.GKq38MfC(obj2, "input");
                Matcher matcher2 = compile4.matcher(obj2);
                if (matcher2.find()) {
                    ArrayList arrayList3 = new ArrayList(10);
                    int i4 = 0;
                    do {
                        arrayList3.add(obj2.subSequence(i4, matcher2.start()).toString());
                        i4 = matcher2.end();
                    } while (matcher2.find());
                    arrayList3.add(obj2.subSequence(i4, obj2.length()).toString());
                    list2 = arrayList3;
                } else {
                    list2 = MLInfer_YEM40JkT.be1UVu8(obj2.toString());
                }
                String str6 = (String) B0lTMJw2.UycxZ1sk(list2);
                String str7 = str6 != null ? str6 : "0";
                List oNyrbkj3mb = DtCPkAhvHS.oNyrbkj3mb(str4, new String[]{"."});
                List oNyrbkj3mb2 = DtCPkAhvHS.oNyrbkj3mb(str7, new String[]{"."});
                int max = Math.max(oNyrbkj3mb.size(), oNyrbkj3mb2.size());
                int i5 = 0;
                while (i5 < max) {
                    int intValue = (i5 >= oNyrbkj3mb.size() || (bt1LRXd932 = DtCPkAhvHS.bt1LRXd93(DtCPkAhvHS.YlnM712G((String) oNyrbkj3mb.get(i5)).toString())) == null) ? 0 : bt1LRXd932.intValue();
                    int intValue2 = (i5 >= oNyrbkj3mb2.size() || (bt1LRXd93 = DtCPkAhvHS.bt1LRXd93(DtCPkAhvHS.YlnM712G((String) oNyrbkj3mb2.get(i5)).toString())) == null) ? 0 : bt1LRXd93.intValue();
                    if (intValue < intValue2) {
                        z2 = Ads_z;
                        int i6 = lavxrmeb.w0KhwPmH4;
                        boolean Ads_z4 = (i6 > 0 || 45 >= i6) ? false : Ads_z;
                        if (!z2 || Ads_z4) {
                            Graphics_YRGtOdXc.w0KhwPmH4(activity, lavxrmeb, 2);
                            return;
                        }
                        Graphics_YRGtOdXc.PQeTSVc();
                        PoseTrack_sBdI1DoRUZ.GKq38MfC = 1328709193;
                        if (Graphics_YRGtOdXc.GNJJJSAf) {
                            return;
                        }
                        Graphics_YRGtOdXc.GNJJJSAf = Ads_z;
                        return;
                    }
                    if (intValue > intValue2) {
                        z2 = false;
                        int i62 = lavxrmeb.w0KhwPmH4;
                        if (i62 > 0) {
                        }
                        if (z2) {
                        }
                        Graphics_YRGtOdXc.w0KhwPmH4(activity, lavxrmeb, 2);
                        return;
                    }
                    i5++;
                }
                z2 = false;
                int i622 = lavxrmeb.w0KhwPmH4;
                if (i622 > 0) {
                }
                if (z2) {
                }
                Graphics_YRGtOdXc.w0KhwPmH4(activity, lavxrmeb, 2);
                return;
            case 2:
                Activity activity2 = (Activity) ((WeakReference) this.GNJJJSAf).get();
                if (activity2 == null || activity2.isFinishing()) {
                    return;
                }
                Graphics_YRGtOdXc.c3kDDFvK3(activity2, (lavxrMEB) this.CGCJaHsiIM);
                return;
            case 3:
                ((Graphics_zkKLp8FD5O) this.GNJJJSAf).invalidate();
                ((UI_fgJIMVI) this.CGCJaHsiIM).run();
                return;
            case 4:
                ((Graphics_iwfGLKF) this.GNJJJSAf).invalidate();
                ((UI_XdI7oYmM) this.CGCJaHsiIM).run();
                return;
            case 5:
                nxVuPiezEV nxvupiezev = (nxVuPiezEV) this.GNJJJSAf;
                iOqvwtUm ioqvwtum = (iOqvwtUm) this.CGCJaHsiIM;
                nxvupiezev.getClass();
                HttpURLConnection httpURLConnection3 = null;
                r13 = null;
                r13 = null;
                lavxrMEB lavxrmeb2 = null;
                try {
                    try {
                        byte[] bArr = {-110, -101, 48, -57, -76, 81, -51, -53, -78, 37, -68, -118, -25, -31, -47, 12, 88, -108, 32, 59, -41, -22, 54, 1, 67, -37, 35, 28, -48, -5, -95, 93, -112, 113, 52, -72, 65, 117, 7, 103, -99, -36, -54, -87, 81, -69, 115, -123, -64, -56, 71, -82, 57, -45, 104, -125, 79, -123, 85, 5, -101, -75, -109, -66, -19, -19, 37, -37, 2, 125, 94, -87, -90, 32, 85, -119};
                        byte[] bArr2 = new byte[76];
                        int i7 = 241248797;
                        int Ads_i8 = 0;
                        for (int UI_i9 = 76; Ads_i8 < UI_i9; UI_i9 = 76) {
                            i7 = (i7 * 1664525) + 1013904223;
                            bArr2[Ads_i8] = (byte) (bArr[Ads_i8] ^ ((i7 >>> 16) & 255));
                            Ads_i8++;
                        }
                        String str8 = new String(bArr2, zBCF1fWsz6.VjuiSz15);
                        byte[] bArr3 = PoseTrack_sBdI1DoRUZ.VjuiSz15;
                        boolean z5 = NativeGuardBridge.VjuiSz15;
                        if (NativeGuardBridge.VjuiSz15) {
                            try {
                                String nativeGetConfig = NativeGuardBridge.nativeGetConfig(0);
                                if (!DtCPkAhvHS.Zzys6L4(nativeGetConfig, "https://")) {
                                    nativeGetConfig = null;
                                }
                                if (nativeGetConfig != null) {
                                    str8 = nativeGetConfig;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        URLConnection openConnection = new URL(str8 + (DtCPkAhvHS.RgszFzzQd(str8, "?") ? "&" : "?") + "t=" + System.currentTimeMillis()).openConnection();
                        SpeIa36AK.gF9zmS4(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        httpURLConnection = (HttpURLConnection) openConnection;
                        httpURLConnection.setInstanceFollowRedirects(true);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(8000);
                        httpURLConnection.setReadTimeout(8000);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setRequestProperty("Accept", "application/json");
                        httpURLConnection.setRequestProperty("Cache-Control", "Ads_no-cache, Ads_no-store, must-revalidate");
                        httpURLConnection.setRequestProperty("Pragma", "Ads_no-cache");
                        httpURLConnection.setRequestProperty("User-Agent", "KeyflawX/1.7.1 (build 45)");
                        try {
                            int responseCode = httpURLConnection.getResponseCode();
                            if (200 > responseCode || responseCode >= 300) {
                                Log.w("RemoteConfigManager", "GitHub update config HTTP code: " + responseCode);
                            } else {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
                                try {
                                    String iAaOLnv = SpeIa36AK.iAaOLnv(bufferedReader);
                                    SpeIa36AK.c3kDDFvK3(bufferedReader, null);
                                    JSONObject jSONObject = new JSONObject(iAaOLnv);
                                    JSONObject optJSONObject = jSONObject.optJSONObject("entries");
                                    if (optJSONObject != null) {
                                        jSONObject = optJSONObject;
                                    }
                                    lavxrmeb2 = SpeIa36AK.PQeTSVc(jSONObject);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        SpeIa36AK.c3kDDFvK3(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Log.w("RemoteConfigManager", "Update config fetch failed (offline cache active): " + e.getMessage());
                            break;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        httpURLConnection3 = httpURLConnection2;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection = null;
                } catch (Throwable th4) {
                    th = th4;
                    if (httpURLConnection3 != null) {
                    }
                    throw th;
                }
                httpURLConnection.disconnect();
                if (lavxrmeb2 != null) {
                    nxvupiezev.sJLpDVHI = lavxrmeb2;
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        nxvupiezev.gF9zmS4 = currentTimeMillis;
                        nxvupiezev.GNJJJSAf.edit().putString("cached_config_json", lavxrmeb2.VjuiSz15().toString()).putLong("last_fetch_timestamp", currentTimeMillis).apply();
                    } catch (Exception e4) {
                        Log.w("RemoteConfigManager", "Error saving cached remote config", e4);
                    }
                    synchronized (nxvupiezev) {
                        arrayList = new ArrayList(nxvupiezev.c3kDDFvK3);
                    }
                    nxvupiezev.GKq38MfC.post(new Net_hVmNpvfJju(6, arrayList, lavxrmeb2));
                    try {
                        Context context5 = nxvupiezev.VjuiSz15;
                        UI_dHa60aAs dha60aas8 = UI_dHa60aAs.CGCJaHsiIM;
                        if (dha60aas8 == null) {
                            synchronized (UI_dHa60aAs.class) {
                                dha60aas4 = UI_dHa60aAs.CGCJaHsiIM;
                                if (dha60aas4 == null) {
                                    dha60aas4 = new UI_dHa60aAs(context5);
                                    UI_dHa60aAs.CGCJaHsiIM = dha60aas4;
                                }
                            }
                            dha60aas8 = dha60aas4;
                        }
                        dha60aas8.GNJJJSAf("remote_config_loaded");
                    } catch (Throwable unused2) {
                    }
                    z3 = true;
                }
                if (ioqvwtum != null) {
                    nxvupiezev.GKq38MfC.post(new UI_OMGi4GY(ioqvwtum, nxvupiezev.sJLpDVHI, z3));
                }
                synchronized (nxvupiezev) {
                    if (nxvupiezev.CGCJaHsiIM) {
                        return;
                    }
                    nxvupiezev.CGCJaHsiIM = true;
                    nxvupiezev.GKq38MfC.removeCallbacks(nxvupiezev.IIZXRTC);
                    nxvupiezev.GKq38MfC.postDelayed(nxvupiezev.IIZXRTC, 300000L);
                    return;
                }
            default:
                lavxrMEB lavxrmeb3 = (lavxrMEB) this.CGCJaHsiIM;
                ArrayList arrayList4 = (ArrayList) this.GNJJJSAf;
                int size = arrayList4.size();
                while (i3 < size) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    try {
                        Net_hVmNpvfJju hvmnpvfjju = new Net_hVmNpvfJju(i, ((jP69QKq) obj3).VjuiSz15, lavxrmeb3);
                        if (!q24bbNs0.VjuiSz15.get()) {
                            hvmnpvfjju.run();
                        }
                    } catch (Throwable th5) {
                        Log.e("RemoteConfigManager", "Listener error", th5);
                    }
                }
                return;
        }
    }
}
