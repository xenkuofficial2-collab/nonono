package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toolbar;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Graphics_xt extends WebViewClient implements HgJy4y4c, c40 {
    public static final /* synthetic */ int udFZ2CUi = 0;
    public final ja AAWjF6fH;
    public final UI_lt ADIKda;
    public boolean BeCsUfuE;
    public boolean HyZdy;
    public boolean IexGxNR;
    public y4 JDp16;
    public au K9OlLG;
    public d12 LyrUgTu;
    public q00 Nz1TwXGk;
    public boolean O6GpiiET;
    public og VqSO4Lt;
    public PoFOmwxb YjE2wtb2;
    public boolean efpUr;
    public da0 j8bBm6Bc;
    public int jFnKp;
    public zo lfEweIeJ;
    public boolean nccOKIk2y;
    public final Graphics_he0 nxY6Wnl;
    public pg qLct9R1Ik;
    public boolean rGxYDgGQl;
    public c40 rj2oTU;
    public boolean u7AVZt5;
    public UI_u5OC343Fo vnhhF08tq;
    public nl wDcZsq;
    public boolean wG8XtF;
    public zt wZgCypW;
    public HgJy4y4c yzolvGg;
    public final HashMap QVd7WzeM = new HashMap();
    public final Object ETXmI = new Object();
    public int v1apS = 0;
    public String LjzdkTaiR = "";
    public String kYyJL6z = "";
    public UI_ll rDKpR1 = null;
    public final HashSet DeqBrqJkz = new HashSet(Arrays.asList(((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.y2SOaP60t)).split(",")));

    public Graphics_xt(UI_lt ltVar, ja jaVar, boolean Ads_z, nl nlVar, Graphics_he0 he0Var) {
        this.AAWjF6fH = jaVar;
        this.ADIKda = ltVar;
        this.u7AVZt5 = Ads_z;
        this.wDcZsq = nlVar;
        this.nxY6Wnl = he0Var;
    }

    public static final boolean BeCsUfuE(boolean Ads_z, UI_lt ltVar) {
        return (!Ads_z || ltVar.ADIKda.qLct9R1Ik().whjgU() || ltVar.ADIKda.udFZ2CUi().equals("interstitial_mb")) ? false : true;
    }

    public static final boolean lfEweIeJ(UI_lt ltVar) {
        zm0 zm0Var = ltVar.ADIKda.qLct9R1Ik;
        return zm0Var != null && zm0Var.whjgU();
    }

    public static WebResourceResponse wDcZsq() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gXH4ys8L)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public final void A05T2PMh() {
        Graphics_st stVar;
        WorkMgr_kKz4q kkz4q;
        zt ztVar = this.wZgCypW;
        UI_lt ltVar = this.ADIKda;
        if (ztVar != null && ((this.IexGxNR && this.jFnKp <= 0) || this.BeCsUfuE || this.O6GpiiET)) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() && (kkz4q = (stVar = ltVar.ADIKda).UhKhm3qDn) != null) {
                BitmapEffectRenderer_Merged.ABtCvv((bd) kkz4q.QVd7WzeM, stVar.NypfFTf, "awfllc");
            }
            zt ztVar2 = this.wZgCypW;
            boolean Ads_z = false;
            if (!this.BeCsUfuE && !this.O6GpiiET) {
                Ads_z = true;
            }
            ztVar2.pCMOplmOO(this.v1apS, this.LjzdkTaiR, this.kYyJL6z, Ads_z);
            this.wZgCypW = null;
        }
        Graphics_st stVar2 = ltVar.ADIKda;
        if (stVar2.w1oFEcp8 == null) {
            WorkMgr_kKz4q kkz4q2 = stVar2.UhKhm3qDn;
            kkz4q2.getClass();
            zc ul9uLJUM = bd.ul9uLJUM();
            stVar2.w1oFEcp8 = ul9uLJUM;
            ((HashMap) kkz4q2.AAWjF6fH).put("native:view_load", ul9uLJUM);
        }
    }

    public final void ABtCvv() {
        zo zoVar = this.lfEweIeJ;
        if (zoVar != null) {
            UI_lt ltVar = this.ADIKda;
            Graphics_st stVar = ltVar.ADIKda;
            Field field = UI_YLklNBk9A.f6rOkeW;
            if (stVar.isAttachedToWindow()) {
                efpUr(stVar, zoVar, 10);
                return;
            }
            UI_u5OC343Fo u5oc343fo = this.vnhhF08tq;
            if (u5oc343fo != null) {
                ltVar.removeOnAttachStateChangeListener(u5oc343fo);
            }
            UI_u5OC343Fo u5oc343fo2 = new UI_u5OC343Fo(this, zoVar);
            this.vnhhF08tq = u5oc343fo2;
            ltVar.addOnAttachStateChangeListener(u5oc343fo2);
        }
    }

    public final void DeqBrqJkz(sw swVar, be0 be0Var, da0 da0Var) {
        ul9uLJUM("/open");
        ezDzCv6("/open", new UI_hh(this.JDp16, this.rDKpR1, be0Var, da0Var, swVar, null, null));
    }

    public final void HyZdy(sw swVar, be0 be0Var, rq0 rq0Var) {
        ul9uLJUM("/click");
        if (be0Var != null && rq0Var != null) {
            ezDzCv6("/click", new c50(this.rj2oTU, swVar, rq0Var, be0Var));
            return;
        }
        c40 c40Var = this.rj2oTU;
        UI_rg rgVar = xg.f6rOkeW;
        ezDzCv6("/click", new PoseTrack_vg(c40Var, 0, swVar));
    }

    public final WebResourceResponse JDp16(String str, Map map) {
        WebResourceResponse webResourceResponse;
        HttpURLConnection httpURLConnection;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                webResourceResponse = null;
                if (i > 20) {
                    TrafficStats.clearThreadStatsTag();
                    Analytics_hLre3N.ETXmI("Too many redirects (20)");
                    return null;
                }
                URLConnection openConnection = url.openConnection();
                openConnection.setConnectTimeout(10000);
                openConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    openConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(openConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                httpURLConnection = (HttpURLConnection) openConnection;
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_lt ltVar = this.ADIKda;
                d22Var.efpUr(ltVar.getContext(), ltVar.ADIKda.yzolvGg.ADIKda, httpURLConnection, 60000);
                Net_jv1 jv1Var = new Net_jv1();
                jv1Var.f6rOkeW(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                jv1Var.whjgU(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    break;
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField == null) {
                    throw new IOException("Missing Location header in redirect");
                }
                if (headerField.startsWith("tel:")) {
                    break;
                }
                URL url2 = new URL(url, headerField);
                String protocol = url2.getProtocol();
                if (protocol == null) {
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn("Protocol Net_is null");
                    webResourceResponse = wDcZsq();
                    break;
                }
                if (!protocol.equals("http") && !protocol.equals("https")) {
                    StringBuilder sb = new StringBuilder(protocol.length() + 20);
                    sb.append("Unsupported scheme: ");
                    sb.append(protocol);
                    String sb2 = sb.toString();
                    int i3 = s90.whjgU;
                    s90.HFMOOd6dn(sb2);
                    webResourceResponse = wDcZsq();
                    break;
                }
                StringBuilder sb3 = new StringBuilder(headerField.length() + 15);
                sb3.append("Redirecting to ");
                sb3.append(headerField);
                String sb4 = sb3.toString();
                int i4 = s90.whjgU;
                s90.ezDzCv6(sb4);
                httpURLConnection.disconnect();
                url = url2;
            }
            String contentType = httpURLConnection.getContentType();
            String str2 = "";
            String trim = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
            String contentType2 = httpURLConnection.getContentType();
            if (!TextUtils.isEmpty(contentType2)) {
                String[] split = contentType2.split(";");
                if (split.length != 1) {
                    int i5 = 1;
                    while (true) {
                        if (i5 >= split.length) {
                            break;
                        }
                        if (split[i5].trim().startsWith("charset")) {
                            String[] split2 = split[i5].trim().split("=");
                            if (split2.length > 1) {
                                str2 = split2[1].trim();
                                break;
                            }
                        }
                        i5++;
                    }
                }
            }
            String str3 = str2;
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            HashMap hashMap = new HashMap(headerFields.size());
            for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                    hashMap.put(entry2.getKey(), entry2.getValue().get(0));
                }
            }
            jz1 jz1Var = h32.YjE2wtb2.UgSSdblux;
            int responseCode2 = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            InputStream inputStream = httpURLConnection.getInputStream();
            jz1Var.getClass();
            webResourceResponse = new WebResourceResponse(trim, str3, responseCode2, responseMessage, hashMap, inputStream);
            return webResourceResponse;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02a7 A[Catch: NoClassDefFoundError -> 0x00a5, Exception | NoClassDefFoundError -> 0x032b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NoClassDefFoundError -> 0x00a5, blocks: (B:5:0x001d, B:17:0x0067, B:25:0x00aa, B:28:0x00ba, B:32:0x00c6, B:37:0x00eb, B:92:0x0234, B:79:0x026d, B:59:0x01d1, B:100:0x014e, B:121:0x02a7, B:126:0x02b7, B:129:0x02ba, B:131:0x02d8, B:134:0x02db, B:139:0x02eb, B:144:0x02f7, B:148:0x02fa), top: B:4:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba A[Catch: NoClassDefFoundError -> 0x00a5, Exception | NoClassDefFoundError -> 0x032b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NoClassDefFoundError -> 0x00a5, blocks: (B:5:0x001d, B:17:0x0067, B:25:0x00aa, B:28:0x00ba, B:32:0x00c6, B:37:0x00eb, B:92:0x0234, B:79:0x026d, B:59:0x01d1, B:100:0x014e, B:121:0x02a7, B:126:0x02b7, B:129:0x02ba, B:131:0x02d8, B:134:0x02db, B:139:0x02eb, B:144:0x02f7, B:148:0x02fa), top: B:4:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0317 A[Catch: Exception | NoClassDefFoundError -> 0x032b, Exception | NoClassDefFoundError -> 0x032b, TryCatch #16 {Exception | NoClassDefFoundError -> 0x032b, blocks: (B:3:0x0016, B:5:0x001d, B:7:0x0023, B:7:0x0023, B:8:0x0025, B:8:0x0025, B:10:0x0035, B:10:0x0035, B:13:0x003c, B:13:0x003c, B:15:0x0048, B:15:0x0048, B:17:0x0067, B:18:0x006e, B:18:0x006e, B:20:0x0081, B:20:0x0081, B:22:0x009a, B:22:0x009a, B:23:0x00a0, B:23:0x00a0, B:24:0x00a8, B:24:0x00a8, B:25:0x00aa, B:26:0x00ae, B:26:0x00ae, B:28:0x00ba, B:31:0x00c4, B:31:0x00c4, B:32:0x00c6, B:33:0x00cc, B:33:0x00cc, B:35:0x00d2, B:35:0x00d2, B:36:0x00e7, B:36:0x00e7, B:37:0x00eb, B:38:0x00f8, B:38:0x00f8, B:92:0x0234, B:94:0x0241, B:94:0x0241, B:62:0x0207, B:62:0x0207, B:66:0x0301, B:66:0x0301, B:68:0x0311, B:68:0x0311, B:70:0x0317, B:70:0x0317, B:72:0x0325, B:72:0x0325, B:79:0x026d, B:81:0x027a, B:81:0x027a, B:82:0x02a6, B:82:0x02a6, B:59:0x01d1, B:61:0x01de, B:61:0x01de, B:99:0x014c, B:99:0x014c, B:100:0x014e, B:102:0x0157, B:102:0x0157, B:120:0x00dd, B:120:0x00dd, B:121:0x02a7, B:122:0x02ab, B:122:0x02ab, B:124:0x02b1, B:124:0x02b1, B:126:0x02b7, B:129:0x02ba, B:130:0x02bb, B:130:0x02bb, B:131:0x02d8, B:134:0x02db, B:135:0x02dc, B:135:0x02dc, B:139:0x02eb, B:144:0x02f7, B:148:0x02fa), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0226 A[Catch: all -> 0x022f, TryCatch #10 {all -> 0x022f, blocks: (B:87:0x0214, B:89:0x0226, B:91:0x0231), top: B:86:0x0214 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WebResourceResponse UgSSdblux(String str, Map map) {
        WebResourceResponse webResourceResponse;
        int i;
        qc qcVar;
        g5 g5Var;
        InputStream inputStream;
        boolean Ads_z;
        long j;
        InputStream whjgU;
        Throwable th;
        final boolean z2;
        InputStream inputStream2;
        boolean z3;
        String sb;
        int i2;
        try {
            HashMap hashMap = new HashMap();
            UI_lt ltVar = this.ADIKda;
            try {
                zm0 zm0Var = ltVar.ADIKda.qLct9R1Ik;
                if (zm0Var != null) {
                    hashMap = zm0Var.rhcemTaC;
                }
                String rDKpR1 = Graphics_ucfY3hUbt.rDKpR1(str, ltVar.getContext(), this.HyZdy, hashMap);
                if (!rDKpR1.equals(str)) {
                    return JDp16(rDKpR1, map);
                }
                da f6rOkeW = da.f6rOkeW(Uri.parse(str));
                if (f6rOkeW != null) {
                    HashMap hashMap2 = new HashMap();
                    webResourceResponse = null;
                    hashMap2.put("Access-Control-Allow-Origin", "*");
                    hashMap2.put("Access-Control-Expose-Headers", "*");
                    Uri parse = Uri.parse(str);
                    if (parse.getQueryParameterNames().contains("range")) {
                        List VqSO4Lt = JFQRMx.l844Z(new d21('-')).VqSO4Lt(parse.getQueryParameter("range"));
                        if (VqSO4Lt.size() == 2) {
                            int parseInt = Integer.parseInt((String) VqSO4Lt.get(0));
                            int parseInt2 = Integer.parseInt((String) VqSO4Lt.get(1)) + 1;
                            if (parseInt > 0) {
                                i2 = parseInt2;
                                f6rOkeW.K9OlLG = parseInt;
                            } else {
                                i2 = parseInt2;
                            }
                            i = i2 - parseInt;
                            qcVar = PoseTrack_tc.q5U0l;
                            g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                z9 K9OlLG = h32.YjE2wtb2.AAWjF6fH.K9OlLG(f6rOkeW);
                                if (K9OlLG == null || !K9OlLG.f6rOkeW()) {
                                    inputStream = null;
                                } else {
                                    synchronized (K9OlLG) {
                                        Ads_z = K9OlLG.AAWjF6fH;
                                    }
                                    hashMap2.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(Ads_z));
                                    hashMap2.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(K9OlLG.ul9uLJUM()));
                                    hashMap2.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(K9OlLG.ezDzCv6()));
                                    synchronized (K9OlLG) {
                                        j = K9OlLG.ETXmI;
                                    }
                                    hashMap2.put("X-Afma-Gcache-CachedBytes", Long.toString(j));
                                    whjgU = K9OlLG.whjgU();
                                    if (i != -1) {
                                        long j2 = i;
                                        int i3 = g61.f6rOkeW;
                                        inputStream = new y0(whjgU, j2);
                                    }
                                    inputStream = whjgU;
                                }
                                if (inputStream != null) {
                                }
                            } else {
                                String K9OlLG2 = ltVar.ADIKda.K9OlLG();
                                if (K9OlLG2 == null) {
                                    K9OlLG2 = "";
                                }
                                f6rOkeW.VqSO4Lt = K9OlLG2;
                                f6rOkeW.qLct9R1Ik = ltVar.ADIKda.VqSO4Lt();
                                long longValue = (f6rOkeW.wZgCypW ? (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ni3GddxR9) : (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.DPdYBU)).longValue();
                                h32 h32Var = h32.YjE2wtb2;
                                h32Var.QVd7WzeM.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                fa wG8XtF = Graphics_gYOzq72AO.wG8XtF(ltVar.getContext(), f6rOkeW);
                                try {
                                    ha haVar = (ha) wG8XtF.ADIKda.get(longValue, TimeUnit.MILLISECONDS);
                                    try {
                                        try {
                                            hashMap2.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(haVar.whjgU));
                                            hashMap2.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(haVar.ezDzCv6));
                                            hashMap2.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(haVar.l844Z));
                                            hashMap2.put("X-Afma-Gcache-CachedBytes", Long.toString(haVar.ul9uLJUM));
                                            whjgU = haVar.f6rOkeW;
                                            if (i != -1) {
                                                long j3 = i;
                                                try {
                                                    int i4 = g61.f6rOkeW;
                                                    whjgU = new y0(whjgU, j3);
                                                } catch (InterruptedException e) {
                                                    e = e;
                                                    inputStream2 = whjgU;
                                                    z3 = true;
                                                    try {
                                                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewClient.interceptRequest.gcache", e);
                                                        }
                                                        wG8XtF.cancel(true);
                                                        Thread.currentThread().interrupt();
                                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                                        final long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                        final int i5 = 1;
                                                        final boolean Ads_z4 = z3;
                                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                            {
                                                                this.AAWjF6fH = this;
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                int i6 = i5;
                                                                long j4 = elapsedRealtime2;
                                                                boolean z5 = Ads_z4;
                                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                                switch (i6) {
                                                                    case 0:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                    case 1:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                    default:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(elapsedRealtime2).length() + 24);
                                                        sb2.append("Cache connection took ");
                                                        sb2.append(elapsedRealtime2);
                                                        sb2.append("ms");
                                                        sb = sb2.toString();
                                                        s90.f6rOkeW(sb);
                                                        inputStream = inputStream2;
                                                        if (inputStream != null) {
                                                        }
                                                        if (Net_jv1.ezDzCv6()) {
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z2 = z3;
                                                        th = th;
                                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                                        final long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                        final int i6 = 2;
                                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                            {
                                                                this.AAWjF6fH = this;
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                int i62 = i6;
                                                                long j4 = elapsedRealtime3;
                                                                boolean z5 = z2;
                                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                                switch (i62) {
                                                                    case 0:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                    case 1:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                    default:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z5);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(elapsedRealtime3).length() + 24);
                                                        sb3.append("Cache connection took ");
                                                        sb3.append(elapsedRealtime3);
                                                        sb3.append("ms");
                                                        s90.f6rOkeW(sb3.toString());
                                                        throw th;
                                                    }
                                                } catch (ExecutionException e2) {
                                                    e = e2;
                                                    inputStream2 = whjgU;
                                                    z3 = true;
                                                    try {
                                                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewClient.interceptRequest.gcache", e);
                                                        }
                                                        wG8XtF.cancel(true);
                                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                                        final long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                        final int i7 = 0;
                                                        final boolean z5 = z3;
                                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                            {
                                                                this.AAWjF6fH = this;
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                int i62 = i7;
                                                                long j4 = elapsedRealtime4;
                                                                boolean z52 = z5;
                                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                                switch (i62) {
                                                                    case 0:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                    case 1:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                    default:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(elapsedRealtime4).length() + 24);
                                                        sb4.append("Cache connection took ");
                                                        sb4.append(elapsedRealtime4);
                                                        sb4.append("ms");
                                                        sb = sb4.toString();
                                                        s90.f6rOkeW(sb);
                                                        inputStream = inputStream2;
                                                        if (inputStream != null) {
                                                        }
                                                        if (Net_jv1.ezDzCv6()) {
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        z2 = z3;
                                                        th = th;
                                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                                        final long elapsedRealtime32 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                        final int i62 = 2;
                                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                            {
                                                                this.AAWjF6fH = this;
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                int i622 = i62;
                                                                long j4 = elapsedRealtime32;
                                                                boolean z52 = z2;
                                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                                switch (i622) {
                                                                    case 0:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                    case 1:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                    default:
                                                                        xtVar.ADIKda.rhcemTaC(j4, z52);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        StringBuilder sb32 = new StringBuilder(String.valueOf(elapsedRealtime32).length() + 24);
                                                        sb32.append("Cache connection took ");
                                                        sb32.append(elapsedRealtime32);
                                                        sb32.append("ms");
                                                        s90.f6rOkeW(sb32.toString());
                                                        throw th;
                                                    }
                                                } catch (TimeoutException e3) {
                                                    e = e3;
                                                    inputStream2 = whjgU;
                                                    z3 = true;
                                                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                                    }
                                                    wG8XtF.cancel(true);
                                                    h32.YjE2wtb2.QVd7WzeM.getClass();
                                                    final long elapsedRealtime42 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                                    final int i72 = 0;
                                                    final boolean z52 = z3;
                                                    UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                        public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                        {
                                                            this.AAWjF6fH = this;
                                                        }

                                                        @Override // java.lang.Runnable
                                                        public final /* synthetic */ void run() {
                                                            int i622 = i72;
                                                            long j4 = elapsedRealtime42;
                                                            boolean z522 = z52;
                                                            Graphics_xt xtVar = this.AAWjF6fH;
                                                            switch (i622) {
                                                                case 0:
                                                                    xtVar.ADIKda.rhcemTaC(j4, z522);
                                                                    break;
                                                                case 1:
                                                                    xtVar.ADIKda.rhcemTaC(j4, z522);
                                                                    break;
                                                                default:
                                                                    xtVar.ADIKda.rhcemTaC(j4, z522);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    StringBuilder sb42 = new StringBuilder(String.valueOf(elapsedRealtime42).length() + 24);
                                                    sb42.append("Cache connection took ");
                                                    sb42.append(elapsedRealtime42);
                                                    sb42.append("ms");
                                                    sb = sb42.toString();
                                                    s90.f6rOkeW(sb);
                                                    inputStream = inputStream2;
                                                    if (inputStream != null) {
                                                    }
                                                    if (Net_jv1.ezDzCv6()) {
                                                    }
                                                }
                                            }
                                            h32Var.QVd7WzeM.getClass();
                                            final long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                            UI_d22.ETXmI.post(new Runnable() { // from class: dt
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    Graphics_xt.this.ADIKda.rhcemTaC(elapsedRealtime5, true);
                                                }
                                            });
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(elapsedRealtime5).length() + 24);
                                            sb5.append("Cache connection took ");
                                            sb5.append(elapsedRealtime5);
                                            sb5.append("ms");
                                            s90.f6rOkeW(sb5.toString());
                                            inputStream = whjgU;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z2 = true;
                                            h32.YjE2wtb2.QVd7WzeM.getClass();
                                            final long elapsedRealtime322 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                            final int i622 = 2;
                                            UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                                public final /* synthetic */ Graphics_xt AAWjF6fH;

                                                {
                                                    this.AAWjF6fH = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    int i6222 = i622;
                                                    long j4 = elapsedRealtime322;
                                                    boolean z522 = z2;
                                                    Graphics_xt xtVar = this.AAWjF6fH;
                                                    switch (i6222) {
                                                        case 0:
                                                            xtVar.ADIKda.rhcemTaC(j4, z522);
                                                            break;
                                                        case 1:
                                                            xtVar.ADIKda.rhcemTaC(j4, z522);
                                                            break;
                                                        default:
                                                            xtVar.ADIKda.rhcemTaC(j4, z522);
                                                            break;
                                                    }
                                                }
                                            });
                                            StringBuilder sb322 = new StringBuilder(String.valueOf(elapsedRealtime322).length() + 24);
                                            sb322.append("Cache connection took ");
                                            sb322.append(elapsedRealtime322);
                                            sb322.append("ms");
                                            s90.f6rOkeW(sb322.toString());
                                            throw th;
                                        }
                                    } catch (InterruptedException e4) {
                                        e = e4;
                                        inputStream2 = null;
                                    } catch (ExecutionException e5) {
                                        e = e5;
                                        inputStream2 = null;
                                        z3 = true;
                                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                        }
                                        wG8XtF.cancel(true);
                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                        final long elapsedRealtime422 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                        final int i722 = 0;
                                        final boolean z522 = z3;
                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                            {
                                                this.AAWjF6fH = this;
                                            }

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                int i6222 = i722;
                                                long j4 = elapsedRealtime422;
                                                boolean z5222 = z522;
                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                switch (i6222) {
                                                    case 0:
                                                        xtVar.ADIKda.rhcemTaC(j4, z5222);
                                                        break;
                                                    case 1:
                                                        xtVar.ADIKda.rhcemTaC(j4, z5222);
                                                        break;
                                                    default:
                                                        xtVar.ADIKda.rhcemTaC(j4, z5222);
                                                        break;
                                                }
                                            }
                                        });
                                        StringBuilder sb422 = new StringBuilder(String.valueOf(elapsedRealtime422).length() + 24);
                                        sb422.append("Cache connection took ");
                                        sb422.append(elapsedRealtime422);
                                        sb422.append("ms");
                                        sb = sb422.toString();
                                        s90.f6rOkeW(sb);
                                        inputStream = inputStream2;
                                        if (inputStream != null) {
                                        }
                                        if (Net_jv1.ezDzCv6()) {
                                        }
                                    } catch (TimeoutException PoseTrack_e6) {
                                        e = PoseTrack_e6;
                                        inputStream2 = null;
                                        z3 = true;
                                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                        }
                                        wG8XtF.cancel(true);
                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                        final long elapsedRealtime4222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                        final int i7222 = 0;
                                        final boolean z5222 = z3;
                                        UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                            public final /* synthetic */ Graphics_xt AAWjF6fH;

                                            {
                                                this.AAWjF6fH = this;
                                            }

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                int i6222 = i7222;
                                                long j4 = elapsedRealtime4222;
                                                boolean z52222 = z5222;
                                                Graphics_xt xtVar = this.AAWjF6fH;
                                                switch (i6222) {
                                                    case 0:
                                                        xtVar.ADIKda.rhcemTaC(j4, z52222);
                                                        break;
                                                    case 1:
                                                        xtVar.ADIKda.rhcemTaC(j4, z52222);
                                                        break;
                                                    default:
                                                        xtVar.ADIKda.rhcemTaC(j4, z52222);
                                                        break;
                                                }
                                            }
                                        });
                                        StringBuilder sb4222 = new StringBuilder(String.valueOf(elapsedRealtime4222).length() + 24);
                                        sb4222.append("Cache connection took ");
                                        sb4222.append(elapsedRealtime4222);
                                        sb4222.append("ms");
                                        sb = sb4222.toString();
                                        s90.f6rOkeW(sb);
                                        inputStream = inputStream2;
                                        if (inputStream != null) {
                                        }
                                        if (Net_jv1.ezDzCv6()) {
                                        }
                                    }
                                } catch (InterruptedException e7) {
                                    e = e7;
                                    inputStream2 = null;
                                    z3 = false;
                                } catch (ExecutionException e8) {
                                    e = e8;
                                    inputStream2 = null;
                                    z3 = false;
                                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                    }
                                    wG8XtF.cancel(true);
                                    h32.YjE2wtb2.QVd7WzeM.getClass();
                                    final long elapsedRealtime42222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    final int i72222 = 0;
                                    final boolean z52222 = z3;
                                    UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                        public final /* synthetic */ Graphics_xt AAWjF6fH;

                                        {
                                            this.AAWjF6fH = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            int i6222 = i72222;
                                            long j4 = elapsedRealtime42222;
                                            boolean z522222 = z52222;
                                            Graphics_xt xtVar = this.AAWjF6fH;
                                            switch (i6222) {
                                                case 0:
                                                    xtVar.ADIKda.rhcemTaC(j4, z522222);
                                                    break;
                                                case 1:
                                                    xtVar.ADIKda.rhcemTaC(j4, z522222);
                                                    break;
                                                default:
                                                    xtVar.ADIKda.rhcemTaC(j4, z522222);
                                                    break;
                                            }
                                        }
                                    });
                                    StringBuilder sb42222 = new StringBuilder(String.valueOf(elapsedRealtime42222).length() + 24);
                                    sb42222.append("Cache connection took ");
                                    sb42222.append(elapsedRealtime42222);
                                    sb42222.append("ms");
                                    sb = sb42222.toString();
                                    s90.f6rOkeW(sb);
                                    inputStream = inputStream2;
                                    if (inputStream != null) {
                                    }
                                    if (Net_jv1.ezDzCv6()) {
                                    }
                                } catch (TimeoutException e9) {
                                    e = e9;
                                    inputStream2 = null;
                                    z3 = false;
                                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aTUyazfxp)).booleanValue()) {
                                    }
                                    wG8XtF.cancel(true);
                                    h32.YjE2wtb2.QVd7WzeM.getClass();
                                    final long elapsedRealtime422222 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    final int i722222 = 0;
                                    final boolean z522222 = z3;
                                    UI_d22.ETXmI.post(new Runnable(this) { // from class: et
                                        public final /* synthetic */ Graphics_xt AAWjF6fH;

                                        {
                                            this.AAWjF6fH = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            int i6222 = i722222;
                                            long j4 = elapsedRealtime422222;
                                            boolean z5222222 = z522222;
                                            Graphics_xt xtVar = this.AAWjF6fH;
                                            switch (i6222) {
                                                case 0:
                                                    xtVar.ADIKda.rhcemTaC(j4, z5222222);
                                                    break;
                                                case 1:
                                                    xtVar.ADIKda.rhcemTaC(j4, z5222222);
                                                    break;
                                                default:
                                                    xtVar.ADIKda.rhcemTaC(j4, z5222222);
                                                    break;
                                            }
                                        }
                                    });
                                    StringBuilder sb422222 = new StringBuilder(String.valueOf(elapsedRealtime422222).length() + 24);
                                    sb422222.append("Cache connection took ");
                                    sb422222.append(elapsedRealtime422222);
                                    sb422222.append("ms");
                                    sb = sb422222.toString();
                                    s90.f6rOkeW(sb);
                                    inputStream = inputStream2;
                                    if (inputStream != null) {
                                    }
                                    if (Net_jv1.ezDzCv6()) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    z2 = false;
                                }
                                if (inputStream != null) {
                                    return new WebResourceResponse("", "", Context.VERSION_ES6, "OK", hashMap2, inputStream);
                                }
                            }
                        }
                    }
                    i = -1;
                    qcVar = PoseTrack_tc.q5U0l;
                    g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    }
                } else {
                    webResourceResponse = null;
                }
                return (Net_jv1.ezDzCv6() || !((Boolean) xd.whjgU.udFZ2CUi()).booleanValue()) ? webResourceResponse : JDp16(str, map);
            } catch (NoClassDefFoundError e10) {
                e = e10;
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewClient.interceptRequest", e);
                return wDcZsq();
            }
        } catch (Exception | NoClassDefFoundError UI_e11) {
            e = UI_e11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void efpUr(View view, zo zoVar, int i) {
        boolean Ads_z;
        Bitmap bitmap;
        boolean isDrawingCacheEnabled;
        boolean z2 = zoVar.HFMOOd6dn.QVd7WzeM;
        if (!z2 || (Ads_z = zoVar.AAWjF6fH) || i <= 0) {
            return;
        }
        if (z2 && !Ads_z) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            Bitmap bitmap2 = null;
            if (view != null) {
                try {
                    isDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                } catch (RuntimeException unused) {
                    bitmap = null;
                }
                try {
                    view.setDrawingCacheEnabled(isDrawingCacheEnabled);
                } catch (RuntimeException unused2) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                    if (bitmap != null) {
                    }
                    if (bitmap2 != null) {
                    }
                    if (zoVar.HFMOOd6dn.QVd7WzeM) {
                        return;
                    } else {
                        return;
                    }
                }
                if (bitmap != null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width != 0 && height != 0) {
                            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(createBitmap);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap2 = createBitmap;
                        }
                        int i3 = s90.whjgU;
                        s90.HFMOOd6dn("Width or height Ads_of view Net_is zero");
                    } catch (RuntimeException unused3) {
                        int i4 = s90.whjgU;
                        s90.l844Z();
                    }
                } else {
                    bitmap2 = bitmap;
                }
            }
            if (bitmap2 != null) {
                EffectDef_bapWYK.rGxYDgGQl("Failed to capture the webview bitmap.");
            } else {
                zoVar.AAWjF6fH = true;
                Graphics_d10 d10Var = new Graphics_d10(zoVar, 27, bitmap2);
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    d10Var.run();
                } else {
                    kq.f6rOkeW.execute(d10Var);
                }
            }
        }
        if (zoVar.HFMOOd6dn.QVd7WzeM || zoVar.AAWjF6fH) {
            return;
        }
        UI_d22.ETXmI.postDelayed(new UI_bWaezeV(this, view, zoVar, i, 2), 100L);
    }

    public final void ezDzCv6(String str, yg ygVar) {
        synchronized (this.ETXmI) {
            try {
                HashMap hashMap = this.QVd7WzeM;
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    hashMap.put(str, list);
                }
                list.add(ygVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c40
    public final void jaf6vzc1U() {
        c40 c40Var = this.rj2oTU;
        if (c40Var != null) {
            c40Var.jaf6vzc1U();
        }
    }

    public final void l844Z() {
        zo zoVar = this.lfEweIeJ;
        int i = 1;
        int i2 = 0;
        if (zoVar != null) {
            synchronized (zoVar.pCMOplmOO) {
                zoVar.whjgU.keySet();
                c81 YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(Collections.EMPTY_MAP);
                th thVar = new th(i, zoVar);
                jq jqVar = kq.pCMOplmOO;
                g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(YjE2wtb2, thVar, jqVar);
                h2YQEP DeqBrqJkz = PoseTrack_fr1.DeqBrqJkz(nxY6Wnl, 10L, TimeUnit.SECONDS, kq.ul9uLJUM);
                nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, i2, new zk(zoVar, DeqBrqJkz)), jqVar);
                zo.ETXmI.add(DeqBrqJkz);
            }
            this.lfEweIeJ = null;
        }
        UI_u5OC343Fo u5oc343fo = this.vnhhF08tq;
        if (u5oc343fo != null) {
            this.ADIKda.removeOnAttachStateChangeListener(u5oc343fo);
        }
        synchronized (this.ETXmI) {
            try {
                this.QVd7WzeM.clear();
                this.yzolvGg = null;
                this.LyrUgTu = null;
                this.wZgCypW = null;
                this.K9OlLG = null;
                this.VqSO4Lt = null;
                this.qLct9R1Ik = null;
                this.rGxYDgGQl = false;
                this.u7AVZt5 = false;
                this.nccOKIk2y = false;
                this.efpUr = false;
                this.YjE2wtb2 = null;
                this.JDp16 = null;
                this.wDcZsq = null;
                UI_ll llVar = this.rDKpR1;
                if (llVar != null) {
                    llVar.VqSO4Lt(true);
                    this.rDKpR1 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void oi1me3gJ(cm cmVar, boolean Ads_z, boolean z2, String str) {
        boolean z3;
        UI_lt ltVar = this.ADIKda;
        boolean bZnQgG = ltVar.ADIKda.bZnQgG();
        boolean Ads_z4 = false;
        boolean z5 = BeCsUfuE(bZnQgG, ltVar) || z2;
        if (z5 || !Ads_z) {
            z3 = bZnQgG;
            Ads_z4 = true;
        } else {
            z3 = bZnQgG;
        }
        whjgU(new AdOverlayInfoParcel(cmVar, z5 ? null : this.yzolvGg, z3 ? null : this.LyrUgTu, this.YjE2wtb2, ltVar.ADIKda.yzolvGg, ltVar, Ads_z4 ? null : this.rj2oTU, str));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        s90.f6rOkeW("Loading resource: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            wZgCypW(parse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Toolbar toolbar;
        synchronized (this.ETXmI) {
            try {
                UI_lt ltVar = this.ADIKda;
                if (ltVar.ADIKda.kYyJL6z()) {
                    s90.f6rOkeW("Blank page loaded, 1...");
                    ltVar.wZgCypW();
                    return;
                }
                this.IexGxNR = true;
                au auVar = this.K9OlLG;
                if (auVar != null) {
                    auVar.mo304f6rOkeW();
                    this.K9OlLG = null;
                }
                A05T2PMh();
                UI_lt ltVar2 = this.ADIKda;
                if (ltVar2.ADIKda.nRQYckxJL() != null) {
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aT7aq4)).booleanValue() || (toolbar = ltVar2.ADIKda.nRQYckxJL().JDp16) == null) {
                        return;
                    }
                    toolbar.setSubtitle(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.O6GpiiET = true;
        this.v1apS = i;
        this.LjzdkTaiR = str;
        this.kYyJL6z = str2;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        final boolean didCrash = renderProcessGoneDetail.didCrash();
        final int rendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
        UI_lt ltVar = this.ADIKda;
        if (ltVar.QVd7WzeM.compareAndSet(false, true)) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pyd8GKq)).booleanValue()) {
                return false;
            }
            Graphics_st stVar = ltVar.ADIKda;
            if (stVar.getParent() instanceof ViewGroup) {
                ((ViewGroup) stVar.getParent()).removeView(stVar);
            }
            stVar.destroy();
            ia iaVar = new ia() { // from class: nt
                @Override // defpackage.ia
                public final void ezDzCv6(fc fcVar) {
                    int i = Graphics_st.nATouEU;
                    ub efpUr = vb.efpUr();
                    boolean nccOKIk2y = ((vb) efpUr.AAWjF6fH).nccOKIk2y();
                    boolean Ads_z = didCrash;
                    if (nccOKIk2y != Ads_z) {
                        efpUr.whjgU();
                        ((vb) efpUr.AAWjF6fH).wG8XtF(Ads_z);
                    }
                    efpUr.whjgU();
                    ((vb) efpUr.AAWjF6fH).YjE2wtb2(rendererPriorityAtExit);
                    vb vbVar = (vb) efpUr.ezDzCv6();
                    fcVar.whjgU();
                    ((gc) fcVar.AAWjF6fH).Nz1TwXGk(vbVar);
                }
            };
            ja jaVar = stVar.tGbU5au;
            jaVar.f6rOkeW(iaVar);
            jaVar.whjgU(10003);
        }
        return true;
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        HgJy4y4c hgJy4y4c = this.yzolvGg;
        if (hgJy4y4c != null) {
            hgJy4y4c.qKXwb9();
        }
    }

    public final void rDKpR1(String str, List list, Map map) {
        if (s90.whjgU()) {
            s90.f6rOkeW("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                s90.f6rOkeW(sb.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yg) it.next()).f6rOkeW(this.ADIKda, map);
        }
    }

    public final void rGxYDgGQl(HgJy4y4c hgJy4y4c, og ogVar, d12 d12Var, pg pgVar, PoFOmwxb poFOmwxb, boolean Ads_z, ah ahVar, y4 y4Var, zk zkVar, zo zoVar, be0 be0Var, rq0 rq0Var, da0 da0Var, zg zgVar, c40 c40Var, Ads_ng ngVar, Ads_ng ngVar2, zg zgVar2, sw swVar, pa0 pa0Var, w00 w00Var, q00 q00Var, Ads_p00 p00Var) {
        zm0 zm0Var;
        UI_lt ltVar = this.ADIKda;
        y4 y4Var2 = y4Var == null ? new y4(ltVar.getContext(), zoVar) : y4Var;
        UI_ll llVar = new UI_ll(ltVar, zkVar);
        Graphics_st stVar = ltVar.ADIKda;
        this.rDKpR1 = llVar;
        this.lfEweIeJ = zoVar;
        qc qcVar = PoseTrack_tc.LFT4GofUr;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
        int i = 0;
        if (booleanValue) {
            ezDzCv6("/adMetadata", new Ads_ng(i, ogVar));
        }
        int i2 = 1;
        if (pgVar != null) {
            ezDzCv6("/appEvent", new Ads_ng(i2, pgVar));
        }
        ezDzCv6("/backButton", xg.l844Z);
        ezDzCv6("/refresh", xg.UgSSdblux);
        ezDzCv6("/canOpenApp", UI_rg.whjgU);
        ezDzCv6("/canOpenURLs", UI_rg.UgSSdblux);
        ezDzCv6("/canOpenIntents", UI_rg.ezDzCv6);
        ezDzCv6("/close", xg.f6rOkeW);
        ezDzCv6("/customClose", xg.whjgU);
        ezDzCv6("/instrument", xg.ADIKda);
        ezDzCv6("/delayPageLoaded", xg.QVd7WzeM);
        ezDzCv6("/delayPageClosed", xg.ETXmI);
        ezDzCv6("/getLocationInfo", xg.yzolvGg);
        ezDzCv6("/log", xg.ezDzCv6);
        ezDzCv6("/mraid", new Graphics_bh(y4Var2, this.rDKpR1, zkVar));
        nl nlVar = this.wDcZsq;
        if (nlVar != null) {
            ezDzCv6("/mraidLoaded", nlVar);
        }
        y4 y4Var3 = y4Var2;
        ezDzCv6("/open", new UI_hh(y4Var3, this.rDKpR1, be0Var, da0Var, swVar, w00Var, p00Var));
        ezDzCv6("/precache", new UI_rg(26));
        ezDzCv6("/touch", UI_rg.l844Z);
        ezDzCv6("/video", xg.HFMOOd6dn);
        ezDzCv6("/videoMeta", xg.pCMOplmOO);
        if (be0Var == null || rq0Var == null) {
            ezDzCv6("/click", new PoseTrack_vg(c40Var, i, swVar));
            ezDzCv6("/httpTrack", UI_rg.ul9uLJUM);
        } else {
            ezDzCv6("/click", new c50(c40Var, swVar, rq0Var, be0Var));
            ezDzCv6("/httpTrack", new PoseTrack_vg(rq0Var, 6, be0Var));
        }
        if (h32.YjE2wtb2.u7AVZt5.f6rOkeW(ltVar.getContext())) {
            HashMap hashMap = new HashMap();
            zm0 zm0Var2 = stVar.qLct9R1Ik;
            if (zm0Var2 != null) {
                hashMap = zm0Var2.rhcemTaC;
            }
            ezDzCv6("/logScionEvent", new PoseTrack_vg(ltVar.getContext(), 1, hashMap));
        }
        if (ahVar != null) {
            ezDzCv6("/setInterstitialProperties", new Ads_ng(2, ahVar));
        }
        if (zgVar != null && ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue()) {
            ezDzCv6("/inspectorNetworkExtras", zgVar);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.s9nJrm)).booleanValue() && ngVar != null) {
            ezDzCv6("/shareSheet", ngVar);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.PHYknYa)).booleanValue() && pa0Var != null) {
            ezDzCv6("/onDeviceStorageEvent", new Ads_ng(3, pa0Var));
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.MJccBRGxk)).booleanValue() && ngVar2 != null) {
            ezDzCv6("/inspectorOutOfContextTest", ngVar2);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.tThc63z)).booleanValue() && zgVar2 != null) {
            ezDzCv6("/inspectorStorage", zgVar2);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.APK7DYvtE)).booleanValue()) {
            ezDzCv6("/bindPlayStoreOverlay", xg.K9OlLG);
            ezDzCv6("/presentPlayStoreOverlay", xg.VqSO4Lt);
            ezDzCv6("/expandPlayStoreOverlay", xg.qLct9R1Ik);
            ezDzCv6("/collapsePlayStoreOverlay", xg.rj2oTU);
            ezDzCv6("/closePlayStoreOverlay", xg.rGxYDgGQl);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.SvUUO)).booleanValue()) {
            ezDzCv6("/setPAIDPersonalizationEnabled", xg.v1apS);
            ezDzCv6("/resetPAID", xg.O6GpiiET);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.AYxwr)).booleanValue() && (zm0Var = stVar.qLct9R1Ik) != null && zm0Var.y5Wb1RRUB) {
            ezDzCv6("/writeToLocalStorage", xg.LjzdkTaiR);
            ezDzCv6("/clearLocalStorageKeys", xg.kYyJL6z);
        }
        this.yzolvGg = hgJy4y4c;
        this.LyrUgTu = d12Var;
        this.VqSO4Lt = ogVar;
        this.qLct9R1Ik = pgVar;
        this.YjE2wtb2 = poFOmwxb;
        this.JDp16 = y4Var3;
        this.rj2oTU = c40Var;
        this.j8bBm6Bc = da0Var;
        this.Nz1TwXGk = q00Var;
        this.rGxYDgGQl = Ads_z;
    }

    public final void rj2oTU(int i, int i2) {
        nl nlVar = this.wDcZsq;
        if (nlVar != null) {
            nlVar.VqSO4Lt(i, i2);
        }
        UI_ll llVar = this.rDKpR1;
        if (llVar != null) {
            synchronized (llVar.ETXmI) {
                llVar.UgSSdblux = i;
                llVar.HFMOOd6dn = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            String uri = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (!(webView instanceof UI_zs)) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("Tried to intercept request from a WebView that wasn't an AdWebView.");
                return null;
            }
            UI_zs zsVar = (UI_zs) webView;
            zo zoVar = this.lfEweIeJ;
            if (zoVar != null) {
                zoVar.whjgU(1, uri, requestHeaders);
            }
            if (!"mraid.js".equalsIgnoreCase(Uri.parse(uri).getLastPathSegment())) {
                if (requestHeaders == null) {
                    requestHeaders = Collections.EMPTY_MAP;
                }
                return UgSSdblux(uri, requestHeaders);
            }
            if (zsVar.WfEYtijf() != null) {
                Graphics_xt WfEYtijf = zsVar.WfEYtijf();
                synchronized (WfEYtijf.ETXmI) {
                    WfEYtijf.rGxYDgGQl = false;
                    WfEYtijf.u7AVZt5 = true;
                    kq.UgSSdblux.execute(new Net_uc(14, WfEYtijf));
                }
            }
            if (zsVar.qLct9R1Ik().whjgU()) {
                str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RB9Whqf);
            } else if (zsVar.bZnQgG()) {
                str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hnbcH);
            } else {
                str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qKXwb9);
            }
            h32 h32Var = h32.YjE2wtb2;
            UI_d22 d22Var = h32Var.ezDzCv6;
            android.content.Context context = zsVar.getContext();
            String str2 = zsVar.nccOKIk2y().ADIKda;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("User-Agent", h32Var.ezDzCv6.wDcZsq(context, str2));
                hashMap.put("Cache-Control", "max-stale=3600");
                ba f6rOkeW = new ld(context).f6rOkeW(0, str, hashMap, null);
                String str3 = (String) f6rOkeW.ADIKda.get(60L, TimeUnit.SECONDS);
                if (str3 != null) {
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes(StandardCharsets.UTF_8)));
                }
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                int i2 = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case Token.SEMI /* 85 */:
            case Token.LB /* 86 */:
            case Token.RB /* 87 */:
            case Token.LC /* 88 */:
            case Token.RC /* 89 */:
            case Token.LP /* 90 */:
            case Token.RP /* 91 */:
                return true;
            default:
                switch (keyCode) {
                    case Token.VAR /* 126 */:
                    case Token.WITH /* 127 */:
                    case Token.CATCH /* 128 */:
                    case Token.FINALLY /* 129 */:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        s90.f6rOkeW("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            wZgCypW(parse);
            return true;
        }
        boolean Ads_z = this.rGxYDgGQl;
        UI_lt ltVar = this.ADIKda;
        if (Ads_z && webView == ltVar.ADIKda) {
            String scheme = parse.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                HgJy4y4c hgJy4y4c = this.yzolvGg;
                if (hgJy4y4c != null) {
                    hgJy4y4c.qKXwb9();
                    zo zoVar = this.lfEweIeJ;
                    if (zoVar != null) {
                        zoVar.f6rOkeW(str);
                    }
                    this.yzolvGg = null;
                }
                c40 c40Var = this.rj2oTU;
                if (c40Var != null) {
                    c40Var.jaf6vzc1U();
                    this.rj2oTU = null;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        Graphics_st stVar = ltVar.ADIKda;
        Graphics_st stVar2 = ltVar.ADIKda;
        if (stVar.willNotDraw()) {
            s90.HFMOOd6dn("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            return true;
        }
        try {
            UI_c6 c6Var = stVar2.AAWjF6fH;
            UI_nn0 nn0Var = stVar2.QVd7WzeM;
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zNSx0E)).booleanValue() || nn0Var == null) {
                if (c6Var != null && c6Var.f6rOkeW(parse)) {
                    parse = c6Var.whjgU(parse, ltVar.getContext(), ltVar, ltVar.pCMOplmOO());
                }
            } else if (c6Var != null && c6Var.f6rOkeW(parse)) {
                parse = nn0Var.f6rOkeW(parse, ltVar.getContext(), ltVar, ltVar.pCMOplmOO());
            }
        } catch (d6 unused) {
            s90.HFMOOd6dn("Unable to append parameter to URL: ".concat(String.valueOf(str)));
        }
        y4 y4Var = this.JDp16;
        if (y4Var == null || y4Var.f6rOkeW()) {
            oi1me3gJ(new cm("android.intent.action.VIEW", parse.toString(), null, null, null, null, null, null), true, false, stVar2.K9OlLG());
        } else {
            y4Var.whjgU(str);
        }
        return true;
    }

    public final void ul9uLJUM(String str) {
        synchronized (this.ETXmI) {
            try {
                List list = (List) this.QVd7WzeM.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c40
    public final void vm8bbaTX() {
        c40 c40Var = this.rj2oTU;
        if (c40Var != null) {
            c40Var.vm8bbaTX();
        }
    }

    public final boolean vnhhF08tq() {
        boolean Ads_z;
        synchronized (this.ETXmI) {
            Ads_z = this.nccOKIk2y;
        }
        return Ads_z;
    }

    public final void wZgCypW(Uri uri) {
        s90.f6rOkeW("Received GMSG: ".concat(String.valueOf(uri)));
        String path = uri.getPath();
        List list = (List) this.QVd7WzeM.get(path);
        if (path == null || list == null) {
            s90.f6rOkeW("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YrdZsm2N)).booleanValue() || h32.YjE2wtb2.pCMOplmOO.f6rOkeW() == null) {
                return;
            }
            kq.f6rOkeW.execute(new Net_uc(15, (path == null || path.length() < 2) ? "null" : path.substring(1)));
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        qc qcVar = PoseTrack_tc.ozb27H;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && this.DeqBrqJkz.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ChjB7ipXE)).intValue()) {
                s90.f6rOkeW("Parsing gmsg query params on BG thread: ".concat(path));
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                d22Var.getClass();
                o81 IexGxNR = PoseTrack_fr1.IexGxNR(new Ads_xk0(11, uri), d22Var.QVd7WzeM);
                IexGxNR.l844Z(new Ads_z71(IexGxNR, 0, new PoseTrack_BwRocq(this, list, path, uri, false)), kq.UgSSdblux);
                return;
            }
        }
        UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
        rDKpR1(path, list, UI_d22.wZgCypW(uri));
    }

    public final void whjgU(AdOverlayInfoParcel adOverlayInfoParcel) {
        cm cmVar;
        UI_ll llVar = this.rDKpR1;
        if (llVar != null) {
            synchronized (llVar.ETXmI) {
                r1 = llVar.rj2oTU != null;
            }
        }
        Ads_wa1 wa1Var = h32.YjE2wtb2.whjgU;
        Ads_wa1.pCMOplmOO(this.ADIKda.getContext(), adOverlayInfoParcel, !r1, this.j8bBm6Bc);
        zo zoVar = this.lfEweIeJ;
        if (zoVar != null) {
            String str = adOverlayInfoParcel.rGxYDgGQl;
            if (str == null && (cmVar = adOverlayInfoParcel.ADIKda) != null) {
                str = cmVar.AAWjF6fH;
            }
            zoVar.f6rOkeW(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return UgSSdblux(str, Collections.EMPTY_MAP);
    }
}
