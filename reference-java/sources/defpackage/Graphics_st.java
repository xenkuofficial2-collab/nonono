package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Graphics_st extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, UI_zs {
    public static final /* synthetic */ int nATouEU = 0;
    public boolean A05T2PMh;
    public final UI_c6 AAWjF6fH;
    public UI_qPOQV9uC ABtCvv;
    public final gu ADIKda;
    public boolean BeCsUfuE;
    public int CaRhJh1;
    public tl0 DeqBrqJkz;
    public final jd ETXmI;
    public int EdgpIq;
    public UI_p70 HyZdy;
    public boolean IexGxNR;
    public boolean JDp16;
    public int Je7HgT;
    public final DisplayMetrics K9OlLG;
    public UI_qPOQV9uC LjzdkTaiR;
    public cy1 LyrUgTu;
    public boolean M2b6zB;
    public final zc NypfFTf;
    public vt Nz1TwXGk;
    public boolean O6GpiiET;
    public final UI_nn0 QVd7WzeM;
    public int QsFrG;
    public final WorkMgr_kKz4q UhKhm3qDn;
    public final UI_l8wZe VIhQS3;
    public final float VqSO4Lt;
    public final AtomicBoolean WfEYtijf;
    public boolean YjE2wtb2;
    public final String efpUr;
    public final String j8bBm6Bc;
    public xe jFnKp;
    public le0 kYyJL6z;
    public boolean lfEweIeJ;
    public int nRQYckxJL;
    public C9ZOf8Kr8 nccOKIk2y;
    public int nxY6Wnl;
    public final WindowManager oi1me3gJ;
    public zm0 qLct9R1Ik;
    public Boolean rDKpR1;
    public boolean rGxYDgGQl;
    public HashMap rinpGNjq6;
    public bn0 rj2oTU;
    public final ja tGbU5au;
    public UI_ke0 u7AVZt5;
    public zc udFZ2CUi;
    public Graphics_xt v1apS;
    public int vm8bbaTX;
    public int vnhhF08tq;
    public zc w1oFEcp8;
    public boolean wDcZsq;
    public boolean wG8XtF;
    public final MediaCodec_y40 wZgCypW;
    public final vQk05GH yzolvGg;

    public Graphics_st(gu guVar, C9ZOf8Kr8 c9ZOf8Kr8, String str, boolean Ads_z, UI_c6 c6Var, jd jdVar, vQk05GH vqk05gh, cy1 cy1Var, MediaCodec_y40 y40Var, ja jaVar, zm0 zm0Var, bn0 bn0Var, UI_nn0 nn0Var) {
        super(guVar);
        bn0 bn0Var2;
        String str2;
        this.rGxYDgGQl = false;
        this.O6GpiiET = false;
        this.lfEweIeJ = true;
        this.j8bBm6Bc = "";
        this.Je7HgT = -1;
        this.nRQYckxJL = -1;
        this.vm8bbaTX = -1;
        this.QsFrG = -1;
        this.CaRhJh1 = -1;
        this.WfEYtijf = new AtomicBoolean(false);
        this.ADIKda = guVar;
        this.nccOKIk2y = c9ZOf8Kr8;
        this.efpUr = str;
        this.wDcZsq = Ads_z;
        this.AAWjF6fH = c6Var;
        this.QVd7WzeM = nn0Var;
        this.ETXmI = jdVar;
        this.yzolvGg = vqk05gh;
        this.LyrUgTu = cy1Var;
        this.wZgCypW = y40Var;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.oi1me3gJ = windowManager;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.K9OlLG = displayMetrics;
        this.VqSO4Lt = displayMetrics.density;
        this.tGbU5au = jaVar;
        this.qLct9R1Ik = zm0Var;
        this.rj2oTU = bn0Var;
        this.VIhQS3 = new UI_l8wZe(guVar.f6rOkeW, this, this);
        this.M2b6zB = false;
        setBackgroundColor(0);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.S6TGft)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        qc qcVar = PoseTrack_tc.Dmbos;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mdb6d)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        h32 h32Var = h32.YjE2wtb2;
        settings.setUserAgentString(h32Var.ezDzCv6.wDcZsq(guVar, vqk05gh.ADIKda));
        Context context = getContext();
        PoseTrack_fr1.nccOKIk2y(context, new Billing_n5(settings, 18, context));
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        A05T2PMh();
        addJavascriptInterface(new wt(this, new GLRender_qv0(this)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        WorkMgr_kKz4q kkz4q = this.UhKhm3qDn;
        if (kkz4q != null) {
            bd bdVar = (bd) kkz4q.QVd7WzeM;
            MLInfer_uJAF4F f6rOkeW = h32Var.pCMOplmOO.f6rOkeW();
            if (f6rOkeW != null) {
                ((ArrayBlockingQueue) f6rOkeW.AAWjF6fH).offer(bdVar);
            }
        }
        bd bdVar2 = new bd(this.efpUr);
        WorkMgr_kKz4q kkz4q2 = new WorkMgr_kKz4q(bdVar2);
        this.UhKhm3qDn = kkz4q2;
        synchronized (bdVar2.ezDzCv6) {
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() && (bn0Var2 = this.rj2oTU) != null && (str2 = bn0Var2.whjgU) != null) {
            bdVar2.ezDzCv6("gqi", str2);
        }
        zc ul9uLJUM = bd.ul9uLJUM();
        this.NypfFTf = ul9uLJUM;
        ((HashMap) kkz4q2.AAWjF6fH).put("native:view_create", ul9uLJUM);
        Context context2 = null;
        this.w1oFEcp8 = null;
        this.udFZ2CUi = null;
        if (w91.v1apS == null) {
            w91.v1apS = new w91(6);
        }
        w91 w91Var = w91.v1apS;
        w91Var.getClass();
        s90.f6rOkeW("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(guVar);
        if (!defaultUserAgent.equals(w91Var.AAWjF6fH)) {
            int i2 = mIuZtFwRG.ezDzCv6;
            try {
                context2 = guVar.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            if (context2 == null) {
                guVar.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(guVar)).apply();
            }
            w91Var.AAWjF6fH = defaultUserAgent;
        }
        s90.f6rOkeW("User agent Net_is updated.");
        h32Var.pCMOplmOO.QVd7WzeM.incrementAndGet();
    }

    public final synchronized void A05T2PMh() {
        try {
            zm0 zm0Var = this.qLct9R1Ik;
            if (zm0Var != null && zm0Var.krCyMP) {
                int i = s90.whjgU;
                s90.ezDzCv6("Disabling hardware acceleration on an overlay.");
                synchronized (this) {
                    try {
                        if (!this.JDp16) {
                            setLayerType(1, null);
                        }
                        this.JDp16 = true;
                    } finally {
                    }
                }
                return;
            }
            if (!this.wDcZsq && !this.nccOKIk2y.whjgU()) {
                int i2 = s90.whjgU;
                s90.ezDzCv6("Enabling hardware acceleration on an AdView.");
                synchronized (this) {
                    try {
                        if (this.JDp16) {
                            setLayerType(0, null);
                        }
                        this.JDp16 = false;
                    } finally {
                    }
                }
                return;
            }
            int i3 = s90.whjgU;
            s90.ezDzCv6("Enabling hardware acceleration on an overlay.");
            synchronized (this) {
                try {
                    if (this.JDp16) {
                        setLayerType(0, null);
                    }
                    this.JDp16 = false;
                } finally {
                }
            }
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    @Override // defpackage.UI_zs
    public final zc AAWjF6fH() {
        return this.NypfFTf;
    }

    public final synchronized void ABtCvv() {
        try {
            UI_d22.ETXmI.post(new mt(this, 1));
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewImpl.loadUrlUnsafe", th);
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_zs
    public final MediaCodec_y40 ADIKda() {
        return this.wZgCypW;
    }

    @Override // defpackage.UI_zs
    public final void CaRhJh1() {
        s90.f6rOkeW("Cannot add text view to inner AdWebView");
    }

    @Override // defpackage.UI_zs
    public final void ChGta(String str, GLRender_qv0 qv0Var) {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            synchronized (xtVar.ETXmI) {
                try {
                    List<yg> list = (List) xtVar.QVd7WzeM.get(str);
                    if (list == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (yg ygVar : list) {
                        if (ygVar instanceof ki) {
                            if (((ki) ygVar).f6rOkeW.equals((yg) qv0Var.ADIKda)) {
                                arrayList.add(ygVar);
                            }
                        }
                    }
                    list.removeAll(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final /* synthetic */ void DeqBrqJkz(String str) {
        super.loadUrl(str);
    }

    @Override // defpackage.UI_zs
    public final void ETXmI(boolean Ads_z, int i, String str, String str2, boolean z2) {
        Graphics_xt xtVar = this.v1apS;
        UI_lt ltVar = xtVar.ADIKda;
        boolean bZnQgG = ltVar.ADIKda.bZnQgG();
        boolean BeCsUfuE = Graphics_xt.BeCsUfuE(bZnQgG, ltVar);
        boolean z3 = true;
        if (!BeCsUfuE && z2) {
            z3 = false;
        }
        HgJy4y4c hgJy4y4c = BeCsUfuE ? null : xtVar.yzolvGg;
        ft ftVar = bZnQgG ? null : new ft(ltVar, xtVar.LyrUgTu);
        og ogVar = xtVar.VqSO4Lt;
        Graphics_he0 he0Var = null;
        pg pgVar = xtVar.qLct9R1Ik;
        boolean Ads_z4 = z3;
        ft ftVar2 = ftVar;
        PoFOmwxb poFOmwxb = xtVar.YjE2wtb2;
        vQk05GH vqk05gh = ltVar.ADIKda.yzolvGg;
        c40 c40Var = Ads_z4 ? null : xtVar.rj2oTU;
        if (Graphics_xt.lfEweIeJ(ltVar)) {
            he0Var = xtVar.nxY6Wnl;
        }
        xtVar.whjgU(new AdOverlayInfoParcel(hgJy4y4c, ftVar2, ogVar, pgVar, poFOmwxb, ltVar, Ads_z, i, str, str2, vqk05gh, c40Var, he0Var));
    }

    @Override // defpackage.UI_zs
    public final View EdgpIq() {
        return this;
    }

    @Override // defpackage.UI_zs
    public final void GzHHoVv() {
        this.M2b6zB = true;
    }

    @Override // defpackage.UI_zs
    public final synchronized vt HFMOOd6dn() {
        return this.Nz1TwXGk;
    }

    public final /* synthetic */ void HyZdy(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.UI_zs
    public final void ICM9sxe(int i, boolean Ads_z, boolean z2) {
        HgJy4y4c hgJy4y4c;
        c40 c40Var;
        Graphics_he0 he0Var;
        int i2;
        HgJy4y4c hgJy4y4c2;
        boolean z3;
        Graphics_xt xtVar = this.v1apS;
        UI_lt ltVar = xtVar.ADIKda;
        boolean BeCsUfuE = Graphics_xt.BeCsUfuE(ltVar.ADIKda.bZnQgG(), ltVar);
        boolean Ads_z4 = true;
        if (!BeCsUfuE && z2) {
            Ads_z4 = false;
        }
        if (BeCsUfuE) {
            hgJy4y4c = null;
            c40Var = null;
        } else {
            hgJy4y4c = xtVar.yzolvGg;
            c40Var = null;
        }
        d12 d12Var = xtVar.LyrUgTu;
        c40 c40Var2 = c40Var;
        PoFOmwxb poFOmwxb = xtVar.YjE2wtb2;
        vQk05GH vqk05gh = ltVar.ADIKda.yzolvGg;
        c40 c40Var3 = Ads_z4 ? c40Var2 : xtVar.rj2oTU;
        if (Graphics_xt.lfEweIeJ(ltVar)) {
            he0Var = xtVar.nxY6Wnl;
            i2 = i;
            z3 = Ads_z;
            hgJy4y4c2 = hgJy4y4c;
        } else {
            he0Var = c40Var2;
            i2 = i;
            hgJy4y4c2 = hgJy4y4c;
            z3 = Ads_z;
        }
        xtVar.whjgU(new AdOverlayInfoParcel(hgJy4y4c2, d12Var, poFOmwxb, ltVar, z3, i2, vqk05gh, c40Var3, he0Var));
    }

    @Override // defpackage.UI_zs
    public final synchronized void Iae6nVod2(UI_qPOQV9uC qpoqv9uc) {
        this.ABtCvv = qpoqv9uc;
    }

    @Override // defpackage.UI_zs
    public final zm0 IexGxNR() {
        return this.qLct9R1Ik;
    }

    @Override // defpackage.UI_zs
    public final synchronized UI_ke0 IlzY9q() {
        return this.u7AVZt5;
    }

    @Override // defpackage.cy1
    public final synchronized void JDp16() {
        cy1 cy1Var = this.LyrUgTu;
        if (cy1Var != null) {
            cy1Var.JDp16();
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized UI_qPOQV9uC JYycKj() {
        return this.ABtCvv;
    }

    @Override // defpackage.UI_zs
    public final synchronized void Je7HgT(int i, boolean Ads_z) {
        if (Ads_z) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        UI_qPOQV9uC qpoqv9uc = this.LjzdkTaiR;
        if (qpoqv9uc != null) {
            UI_zj1 zj1Var = qpoqv9uc.rGxYDgGQl;
            if (Ads_z) {
                zj1Var.setBackgroundColor(0);
                qpoqv9uc.v1apS = i;
                Window window = qpoqv9uc.AAWjF6fH.getWindow();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uvZhFkX)).booleanValue() && Build.VERSION.SDK_INT >= 31 && window != null) {
                    window.setBackgroundBlurRadius(i);
                }
            } else {
                zj1Var.setBackgroundColor(-16777216);
            }
        }
    }

    public final void Jtx7w0m() {
        qc qcVar = PoseTrack_tc.nwJRr;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && this.WfEYtijf.compareAndSet(false, true)) {
            long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.k9rivCfb)).longValue();
            if (longValue > 0) {
                UI_d22.ETXmI.postDelayed(new rt(this), longValue);
            } else {
                jFnKp();
            }
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void K54fJgGL(boolean Ads_z) {
        UI_qPOQV9uC qpoqv9uc;
        int i = this.nxY6Wnl + (true != Ads_z ? -1 : 1);
        this.nxY6Wnl = i;
        if (i > 0 || (qpoqv9uc = this.LjzdkTaiR) == null) {
            return;
        }
        synchronized (qpoqv9uc.LjzdkTaiR) {
            try {
                qpoqv9uc.nccOKIk2y = true;
                UI_n50 n50Var = qpoqv9uc.u7AVZt5;
                if (n50Var != null) {
                    oj0 oj0Var = UI_d22.ETXmI;
                    oj0Var.removeCallbacks(n50Var);
                    oj0Var.post(qpoqv9uc.u7AVZt5);
                }
            } finally {
            }
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized String K9OlLG() {
        bn0 bn0Var = this.rj2oTU;
        if (bn0Var == null) {
            return null;
        }
        return bn0Var.whjgU;
    }

    @Override // defpackage.UI_zs
    public final synchronized void KGq6Kc274(le0 le0Var) {
        this.kYyJL6z = le0Var;
    }

    @Override // defpackage.UI_zs
    public final void Kw4VCW3(boolean Ads_z, int i, String str, boolean z2, boolean z3) {
        Graphics_xt xtVar = this.v1apS;
        UI_lt ltVar = xtVar.ADIKda;
        boolean bZnQgG = ltVar.ADIKda.bZnQgG();
        boolean BeCsUfuE = Graphics_xt.BeCsUfuE(bZnQgG, ltVar);
        boolean Ads_z4 = true;
        if (!BeCsUfuE && z2) {
            Ads_z4 = false;
        }
        HgJy4y4c hgJy4y4c = BeCsUfuE ? null : xtVar.yzolvGg;
        ft ftVar = bZnQgG ? null : new ft(ltVar, xtVar.LyrUgTu);
        og ogVar = xtVar.VqSO4Lt;
        Graphics_he0 he0Var = null;
        pg pgVar = xtVar.qLct9R1Ik;
        boolean z5 = Ads_z4;
        ft ftVar2 = ftVar;
        PoFOmwxb poFOmwxb = xtVar.YjE2wtb2;
        vQk05GH vqk05gh = ltVar.ADIKda.yzolvGg;
        c40 c40Var = z5 ? null : xtVar.rj2oTU;
        if (Graphics_xt.lfEweIeJ(ltVar)) {
            he0Var = xtVar.nxY6Wnl;
        }
        xtVar.whjgU(new AdOverlayInfoParcel(hgJy4y4c, ftVar2, ogVar, pgVar, poFOmwxb, ltVar, Ads_z, i, str, vqk05gh, c40Var, he0Var, z3));
    }

    @Override // defpackage.UI_zs
    public final void LjzdkTaiR(String str, String str2) {
        Graphics_xt xtVar = this.v1apS;
        Graphics_he0 he0Var = xtVar.nxY6Wnl;
        UI_lt ltVar = xtVar.ADIKda;
        xtVar.whjgU(new AdOverlayInfoParcel(ltVar, ltVar.ADIKda.yzolvGg, str, str2, he0Var));
    }

    @Override // defpackage.UI_zs
    public final WorkMgr_kKz4q LyrUgTu() {
        return this.UhKhm3qDn;
    }

    @Override // defpackage.UI_zs
    public final UI_nn0 M2b6zB() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.UI_zs
    public final synchronized void MknLd6D(UI_qPOQV9uC qpoqv9uc) {
        this.LjzdkTaiR = qpoqv9uc;
    }

    @Override // defpackage.UI_zs
    public final void NrZbcH() {
        setBackgroundColor(0);
    }

    @Override // defpackage.UI_zs
    public final synchronized tl0 NypfFTf() {
        return this.DeqBrqJkz;
    }

    @Override // defpackage.UI_zs
    public final void Nz1TwXGk(String str, yg ygVar) {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            synchronized (xtVar.ETXmI) {
                try {
                    List list = (List) xtVar.QVd7WzeM.get(str);
                    if (list == null) {
                        return;
                    }
                    list.remove(ygVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void O6GpiiET() {
        UI_p70 p70Var = this.HyZdy;
        if (p70Var != null) {
            UI_d22.ETXmI.post(new UI_n50(2, p70Var));
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void OOSfM96gc(C9ZOf8Kr8 c9ZOf8Kr8) {
        this.nccOKIk2y = c9ZOf8Kr8;
        requestLayout();
    }

    @Override // defpackage.UI_zs
    public final void OR3ZV9Ue(Context context) {
        gu guVar = this.ADIKda;
        guVar.setBaseContext(context);
        this.VIhQS3.l844Z = guVar.f6rOkeW;
    }

    @Override // defpackage.UI_zs
    public final void QVd7WzeM() {
        UI_qPOQV9uC nRQYckxJL = nRQYckxJL();
        if (nRQYckxJL != null) {
            nRQYckxJL.rGxYDgGQl.AAWjF6fH = true;
        }
    }

    @Override // defpackage.UI_zs
    public final bn0 QsFrG() {
        return this.rj2oTU;
    }

    @Override // defpackage.UI_zs
    public final void RB9Whqf() {
        BitmapEffectRenderer_Merged.ABtCvv((bd) this.UhKhm3qDn.QVd7WzeM, this.NypfFTf, "aeh2");
        HashMap hashMap = new HashMap(1);
        hashMap.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, this.yzolvGg.ADIKda);
        ezDzCv6("onhide", hashMap);
    }

    @Override // defpackage.UI_zs
    public final synchronized void RJNeFuOXC(xe xeVar) {
        this.jFnKp = xeVar;
    }

    @Override // defpackage.UI_zs
    public final synchronized boolean SVzd8() {
        return this.nxY6Wnl > 0;
    }

    @Override // defpackage.UI_zs
    public final h2YQEP UhKhm3qDn() {
        jd jdVar = this.ETXmI;
        return jdVar == null ? c81.AAWjF6fH : (v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(c81.AAWjF6fH), ((Long) zd.ezDzCv6.udFZ2CUi()).longValue(), TimeUnit.MILLISECONDS, jdVar.ezDzCv6);
    }

    @Override // defpackage.UI_zs
    public final synchronized cs UwABhz(String str) {
        HashMap hashMap = this.rinpGNjq6;
        if (hashMap == null) {
            return null;
        }
        return (cs) hashMap.get(str);
    }

    @Override // defpackage.UI_zs
    public final synchronized void VIhQS3(boolean Ads_z) {
        boolean z2;
        UI_qPOQV9uC qpoqv9uc = this.LjzdkTaiR;
        if (qpoqv9uc == null) {
            this.wG8XtF = Ads_z;
            return;
        }
        Graphics_xt xtVar = this.v1apS;
        synchronized (xtVar.ETXmI) {
            z2 = xtVar.u7AVZt5;
        }
        qpoqv9uc.kcz1d(z2, Ads_z);
    }

    @Override // defpackage.UI_zs
    public final synchronized boolean VlVBNV4cW() {
        return this.lfEweIeJ;
    }

    @Override // defpackage.UI_zs
    public final synchronized int VqSO4Lt() {
        return this.EdgpIq;
    }

    @Override // defpackage.UI_zs
    public final void VyNX2() {
        boolean Ads_z;
        HashMap hashMap = new HashMap(3);
        h32 h32Var = h32.YjE2wtb2;
        ojGSIEdkY ojgsiedky = h32Var.ADIKda;
        synchronized (ojgsiedky) {
            Ads_z = ojgsiedky.f6rOkeW;
        }
        hashMap.put("app_muted", String.valueOf(Ads_z));
        hashMap.put("app_volume", String.valueOf(h32Var.ADIKda.f6rOkeW()));
        hashMap.put("device_volume", String.valueOf(ojGSIEdkY.whjgU(getContext())));
        ezDzCv6("volume", hashMap);
    }

    @Override // defpackage.UI_zs
    public final /* synthetic */ Graphics_xt WfEYtijf() {
        return this.v1apS;
    }

    @Override // defpackage.UI_zs
    public final void Wfzx5PyIL(zm0 zm0Var, bn0 bn0Var) {
        this.qLct9R1Ik = zm0Var;
        this.rj2oTU = bn0Var;
    }

    @Override // defpackage.UI_zs
    public final void YjE2wtb2(cm cmVar, boolean Ads_z, boolean z2, String str) {
        this.v1apS.oi1me3gJ(cmVar, Ads_z, z2, str);
    }

    @Override // defpackage.UI_zs
    public final synchronized boolean bZnQgG() {
        return this.wDcZsq;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0045 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x0001, B:6:0x001b, B:9:0x004a, B:11:0x004e, B:12:0x005b, B:17:0x0074, B:19:0x0093, B:21:0x0099, B:23:0x009f, B:26:0x00a9, B:29:0x00b8, B:32:0x0028, B:34:0x002c, B:39:0x0045, B:40:0x0048, B:41:0x0037, B:43:0x003d, B:44:0x0006, B:46:0x0014), top: B:2:0x0001 }] */
    @Override // android.webkit.WebView, defpackage.UI_zs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void destroy() {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        try {
            WorkMgr_kKz4q kkz4q = this.UhKhm3qDn;
            if (kkz4q != null) {
                bd bdVar = (bd) kkz4q.QVd7WzeM;
                MLInfer_uJAF4F f6rOkeW = h32.YjE2wtb2.pCMOplmOO.f6rOkeW();
                if (f6rOkeW != null) {
                    ((ArrayBlockingQueue) f6rOkeW.AAWjF6fH).offer(bdVar);
                }
            }
            UI_l8wZe l8wze = this.VIhQS3;
            l8wze.ezDzCv6 = false;
            Activity activity = (Activity) l8wze.l844Z;
            if (activity != null && l8wze.f6rOkeW) {
                Graphics_st stVar = (Graphics_st) l8wze.UgSSdblux;
                Window window = activity.getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    viewTreeObserver = decorView.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(stVar);
                    }
                    l8wze.f6rOkeW = false;
                }
                viewTreeObserver = null;
                if (viewTreeObserver != null) {
                }
                l8wze.f6rOkeW = false;
            }
            UI_qPOQV9uC qpoqv9uc = this.LjzdkTaiR;
            if (qpoqv9uc != null) {
                qpoqv9uc.wZgCypW();
                this.LjzdkTaiR.CaRhJh1();
                this.LjzdkTaiR = null;
            }
            this.kYyJL6z = null;
            this.u7AVZt5 = null;
            this.v1apS.l844Z();
            this.DeqBrqJkz = null;
            this.LyrUgTu = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.YjE2wtb2) {
                return;
            }
            h32.YjE2wtb2.efpUr.l844Z(this);
            krCyMP();
            this.YjE2wtb2 = true;
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v6y7L)).booleanValue()) {
                s90.f6rOkeW("Destroying the WebView immediately...");
                wZgCypW();
                return;
            }
            Activity activity2 = this.ADIKda.f6rOkeW;
            if (activity2 != null && activity2.isDestroyed()) {
                s90.f6rOkeW("Destroying the WebView immediately...");
                wZgCypW();
            } else {
                s90.f6rOkeW("Initiating WebView self destruct sequence in 3...");
                s90.f6rOkeW("Loading blank page in WebView, 2...");
                ABtCvv();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void eV98xC0(boolean Ads_z) {
        this.lfEweIeJ = Ads_z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:12|(1:44)(1:16)|17|(2:25|(1:27))|29|(6:33|(1:35)|37|38|39|40)|43|37|38|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        if (r10.CaRhJh1 != r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
    
        if (r10.CaRhJh1 != r7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
    
        r10 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean efpUr() {
        boolean Ads_z;
        int i;
        int i2;
        Graphics_xt xtVar = this.v1apS;
        synchronized (xtVar.ETXmI) {
            Ads_z = xtVar.u7AVZt5;
        }
        boolean z2 = false;
        if (Ads_z || this.v1apS.vnhhF08tq()) {
            pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
            DisplayMetrics displayMetrics = this.K9OlLG;
            int round = Math.round(displayMetrics.widthPixels / displayMetrics.density);
            int round2 = Math.round(displayMetrics.heightPixels / displayMetrics.density);
            Activity activity = this.ADIKda.f6rOkeW;
            if (activity == null || activity.getWindow() == null) {
                i = round;
                i2 = round2;
            } else {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                int[] K9OlLG = UI_d22.K9OlLG(activity);
                i = Math.round(K9OlLG[0] / displayMetrics.density);
                i2 = Math.round(K9OlLG[1] / displayMetrics.density);
            }
            UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
            int rotation = this.oi1me3gJ.getDefaultDisplay().getRotation();
            if (this.nRQYckxJL == round && this.Je7HgT == round2 && this.vm8bbaTX == i && this.QsFrG == i2) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KGq6Kc274)).booleanValue()) {
                }
            }
            if (this.nRQYckxJL == round && this.Je7HgT == round2) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KGq6Kc274)).booleanValue()) {
                }
                this.nRQYckxJL = round;
                this.Je7HgT = round2;
                this.vm8bbaTX = i;
                this.QsFrG = i2;
                this.CaRhJh1 = rotation;
                ul9uLJUM("onScreenInfoChanged", new JSONObject().put("width", round).put("height", round2).put("maxSizeWidth", i).put("maxSizeHeight", i2).put("density", displayMetrics.density).put("rotation", rotation));
                return z2;
            }
            z2 = true;
            this.nRQYckxJL = round;
            this.Je7HgT = round2;
            this.vm8bbaTX = i;
            this.QsFrG = i2;
            this.CaRhJh1 = rotation;
            ul9uLJUM("onScreenInfoChanged", new JSONObject().put("width", round).put("height", round2).put("maxSizeWidth", i).put("maxSizeHeight", i2).put("density", displayMetrics.density).put("rotation", rotation));
            return z2;
        }
        return false;
    }

    @Override // defpackage.UI_zs
    public final synchronized void eqTAAq9U7(boolean Ads_z) {
        try {
            boolean z2 = this.wDcZsq;
            this.wDcZsq = Ads_z;
            A05T2PMh();
            if (Ads_z != z2) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.NrZbcH)).booleanValue()) {
                    if (!this.nccOKIk2y.whjgU()) {
                    }
                }
                try {
                    ul9uLJUM("onStateChanged", new JSONObject().put("state", true != Ads_z ? "default" : "expanded"));
                } catch (JSONException unused) {
                    int i = s90.whjgU;
                    s90.l844Z();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (kYyJL6z()) {
            int i = s90.whjgU;
            s90.ADIKda(null, "#004 The webview Net_is destroyed. Ignoring action.");
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Z4ztLr)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            kq.UgSSdblux.f6rOkeW(new WorkMgr_Kbtp3P(13, this, str, valueCallback));
        }
    }

    @Override // defpackage.ii
    public final void ezDzCv6(String str, Map map) {
        try {
            ul9uLJUM(str, Ads_k3.HFMOOd6dn.f6rOkeW.QVd7WzeM(map));
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Could not convert parameters to JSON.");
        }
    }

    @Override // defpackage.UI_zs
    public final void f14kZkD(String str, yg ygVar) {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            xtVar.ezDzCv6(str, ygVar);
        }
    }

    @Override // defpackage.UI_zs
    public final WebView f6rOkeW() {
        return this;
    }

    @Override // defpackage.UI_zs
    public final boolean f8UnRI8() {
        return false;
    }

    public final void fOimT(boolean Ads_z) {
        HashMap hashMap = new HashMap();
        hashMap.put("isVisible", true != Ads_z ? "0" : "1");
        ezDzCv6("onAdVisibilityChanged", hashMap);
    }

    public final void finalize() {
        try {
            synchronized (this) {
                try {
                    if (!this.YjE2wtb2) {
                        this.v1apS.l844Z();
                        h32.YjE2wtb2.efpUr.l844Z(this);
                        krCyMP();
                        oi1me3gJ();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.UI_zs
    public final UI_c6 hRCPsn() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.UI_zs
    public final synchronized void hnbcH(tl0 tl0Var) {
        this.DeqBrqJkz = tl0Var;
    }

    @Override // defpackage.UI_zs
    public final int j8bBm6Bc() {
        return getMeasuredHeight();
    }

    @Override // defpackage.UI_zs
    public final void jFnKp() {
        if (this.udFZ2CUi == null) {
            WorkMgr_kKz4q kkz4q = this.UhKhm3qDn;
            BitmapEffectRenderer_Merged.ABtCvv((bd) kkz4q.QVd7WzeM, this.NypfFTf, "aes2");
            zc ul9uLJUM = bd.ul9uLJUM();
            this.udFZ2CUi = ul9uLJUM;
            ((HashMap) kkz4q.AAWjF6fH).put("native:view_show", ul9uLJUM);
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, this.yzolvGg.ADIKda);
        ezDzCv6("onshow", hashMap);
    }

    @Override // defpackage.c40
    public final void jaf6vzc1U() {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            xtVar.jaf6vzc1U();
        }
    }

    @Override // defpackage.UI_zs
    public final void jdqpC(boolean Ads_z) {
        this.v1apS.HyZdy = Ads_z;
    }

    @Override // defpackage.UI_zs
    public final synchronized boolean kYyJL6z() {
        return this.YjE2wtb2;
    }

    @Override // defpackage.UI_zs
    public final synchronized void kpJ6UDC(String str, cs csVar) {
        try {
            if (this.rinpGNjq6 == null) {
                this.rinpGNjq6 = new HashMap();
            }
            this.rinpGNjq6.put(str, csVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void krCyMP() {
        try {
            HashMap hashMap = this.rinpGNjq6;
            if (hashMap != null) {
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    ((cs) it.next()).HFMOOd6dn();
                }
            }
            this.rinpGNjq6 = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.cy1
    public final synchronized void lfEweIeJ() {
        cy1 cy1Var = this.LyrUgTu;
        if (cy1Var != null) {
            cy1Var.lfEweIeJ();
        }
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!kYyJL6z()) {
            super.loadData(str, str2, str3);
        } else {
            int i = s90.whjgU;
            s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!kYyJL6z()) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            int i = s90.whjgU;
            s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final synchronized void loadUrl(String str) {
        if (kYyJL6z()) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
            return;
        }
        try {
            UI_d22.ETXmI.post(new UI_qs(this, 1, str));
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewImpl.loadUrl", th);
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized boolean mEMVIKn1G() {
        return this.wG8XtF;
    }

    @Override // defpackage.UI_zs
    public final synchronized le0 nATouEU() {
        return this.kYyJL6z;
    }

    @Override // defpackage.UI_zs
    public final synchronized UI_qPOQV9uC nRQYckxJL() {
        return this.LjzdkTaiR;
    }

    @Override // defpackage.UI_zs
    public final vQk05GH nccOKIk2y() {
        return this.yzolvGg;
    }

    @Override // defpackage.UI_zs
    public final void nxY6Wnl(int i) {
    }

    public final synchronized void oi1me3gJ() {
        if (this.A05T2PMh) {
            return;
        }
        this.A05T2PMh = true;
        h32.YjE2wtb2.pCMOplmOO.QVd7WzeM.decrementAndGet();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            boolean Ads_z = true;
            if (!kYyJL6z()) {
                UI_l8wZe l8wze = this.VIhQS3;
                l8wze.whjgU = true;
                if (l8wze.ezDzCv6) {
                    l8wze.whjgU();
                }
            }
            if (this.M2b6zB) {
                onResume();
                this.M2b6zB = false;
            }
            boolean z2 = this.IexGxNR;
            Graphics_xt xtVar = this.v1apS;
            if (xtVar == null || !xtVar.vnhhF08tq()) {
                Ads_z = z2;
            } else {
                if (!this.BeCsUfuE) {
                    synchronized (this.v1apS.ETXmI) {
                    }
                    synchronized (this.v1apS.ETXmI) {
                    }
                    this.BeCsUfuE = true;
                }
                efpUr();
            }
            fOimT(Ads_z);
            if (Ads_z) {
                Jtx7w0m();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0013, B:10:0x0017, B:15:0x0030, B:16:0x0033, B:17:0x0022, B:19:0x0028, B:20:0x0038, B:22:0x003f, B:24:0x0043, B:26:0x0049, B:28:0x004f, B:30:0x0059, B:31:0x005d, B:34:0x005f, B:35:0x0063, B:38:0x0065, B:42:0x006a, B:47:0x006d, B:48:0x006e, B:37:0x0064, B:33:0x005e), top: B:2:0x0001, inners: #1, #2 }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        Graphics_xt xtVar;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        synchronized (this) {
            try {
                if (!kYyJL6z()) {
                    UI_l8wZe l8wze = this.VIhQS3;
                    l8wze.whjgU = false;
                    Activity activity = (Activity) l8wze.l844Z;
                    if (activity != null && l8wze.f6rOkeW) {
                        Graphics_st stVar = (Graphics_st) l8wze.UgSSdblux;
                        Window window = activity.getWindow();
                        if (window != null && (decorView = window.getDecorView()) != null) {
                            viewTreeObserver = decorView.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                viewTreeObserver.removeOnGlobalLayoutListener(stVar);
                            }
                            l8wze.f6rOkeW = false;
                        }
                        viewTreeObserver = null;
                        if (viewTreeObserver != null) {
                        }
                        l8wze.f6rOkeW = false;
                    }
                }
                super.onDetachedFromWindow();
                if (this.BeCsUfuE && (xtVar = this.v1apS) != null && xtVar.vnhhF08tq() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    synchronized (this.v1apS.ETXmI) {
                    }
                    synchronized (this.v1apS.ETXmI) {
                    }
                    this.BeCsUfuE = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        fOimT(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.OAI0V4)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            UI_d22.rj2oTU(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length()), "Couldn't find an Activity to view url/mimetype: ", str, " / ", str4);
            int i = s90.whjgU;
            s90.ezDzCv6(wZgCypW);
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)), e);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (kYyJL6z()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > TimelineKeyframeEngine.ezDzCv6 && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < TimelineKeyframeEngine.ezDzCv6 && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > TimelineKeyframeEngine.ezDzCv6 && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < TimelineKeyframeEngine.ezDzCv6 && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean efpUr = efpUr();
        UI_qPOQV9uC nRQYckxJL = nRQYckxJL();
        if (nRQYckxJL != null && efpUr && nRQYckxJL.O6GpiiET) {
            nRQYckxJL.O6GpiiET = false;
            nRQYckxJL.ETXmI.jFnKp();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d3 A[Catch: all -> 0x000d, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:18:0x0025, B:23:0x002d, B:25:0x003f, B:28:0x0044, B:30:0x004b, B:33:0x0055, B:36:0x005a, B:39:0x006b, B:40:0x0083, B:44:0x0072, B:47:0x0077, B:53:0x0095, B:55:0x00a7, B:58:0x00ac, B:60:0x00c8, B:61:0x00d0, B:64:0x00cc, B:65:0x00d5, B:67:0x00db, B:70:0x00e6, B:77:0x010a, B:79:0x0111, B:82:0x0118, B:84:0x012a, B:86:0x0138, B:89:0x0145, B:92:0x0148, B:94:0x01bc, B:95:0x01bf, B:97:0x01c6, B:102:0x01d3, B:104:0x01d9, B:105:0x01dc, B:107:0x01e0, B:108:0x01e9, B:114:0x01f4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:18:0x0025, B:23:0x002d, B:25:0x003f, B:28:0x0044, B:30:0x004b, B:33:0x0055, B:36:0x005a, B:39:0x006b, B:40:0x0083, B:44:0x0072, B:47:0x0077, B:53:0x0095, B:55:0x00a7, B:58:0x00ac, B:60:0x00c8, B:61:0x00d0, B:64:0x00cc, B:65:0x00d5, B:67:0x00db, B:70:0x00e6, B:77:0x010a, B:79:0x0111, B:82:0x0118, B:84:0x012a, B:86:0x0138, B:89:0x0145, B:92:0x0148, B:94:0x01bc, B:95:0x01bf, B:97:0x01c6, B:102:0x01d3, B:104:0x01d9, B:105:0x01dc, B:107:0x01e0, B:108:0x01e9, B:114:0x01f4), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0148 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0010, B:11:0x0016, B:13:0x001a, B:18:0x0025, B:23:0x002d, B:25:0x003f, B:28:0x0044, B:30:0x004b, B:33:0x0055, B:36:0x005a, B:39:0x006b, B:40:0x0083, B:44:0x0072, B:47:0x0077, B:53:0x0095, B:55:0x00a7, B:58:0x00ac, B:60:0x00c8, B:61:0x00d0, B:64:0x00cc, B:65:0x00d5, B:67:0x00db, B:70:0x00e6, B:77:0x010a, B:79:0x0111, B:82:0x0118, B:84:0x012a, B:86:0x0138, B:89:0x0145, B:92:0x0148, B:94:0x01bc, B:95:0x01bf, B:97:0x01c6, B:102:0x01d3, B:104:0x01d9, B:105:0x01dc, B:107:0x01e0, B:108:0x01e9, B:114:0x01f4), top: B:2:0x0001 }] */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void onMeasure(int i, int i2) {
        C9ZOf8Kr8 c9ZOf8Kr8;
        int i3;
        int i4;
        boolean Ads_z;
        int i5;
        int i6;
        int i7 = 0;
        if (kYyJL6z()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.wDcZsq && (i3 = (c9ZOf8Kr8 = this.nccOKIk2y).f6rOkeW) != 0) {
            if (i3 == 5) {
                super.onMeasure(i, i2);
                return;
            }
            if (i3 == 4) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CYkWFktKI)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                vt HFMOOd6dn = HFMOOd6dn();
                float yzolvGg = HFMOOd6dn != null ? HFMOOd6dn.yzolvGg() : 0.0f;
                if (yzolvGg == TimelineKeyframeEngine.ezDzCv6) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float f = size2 * yzolvGg;
                int Ads_i8 = (int) (size / yzolvGg);
                if (size2 == 0) {
                    if (Ads_i8 != 0) {
                        i6 = (int) (Ads_i8 * yzolvGg);
                        i7 = size;
                        i5 = Ads_i8;
                        setMeasuredDimension(Math.min(i6, i7), Math.min(Ads_i8, i5));
                        return;
                    }
                    size2 = 0;
                }
                int UI_i9 = (int) f;
                if (size != 0) {
                    i7 = size;
                } else if (UI_i9 != 0) {
                    Ads_i8 = (int) (UI_i9 / yzolvGg);
                    i5 = size2;
                    i6 = UI_i9;
                    i7 = i6;
                    setMeasuredDimension(Math.min(i6, i7), Math.min(Ads_i8, i5));
                    return;
                }
                i5 = size2;
                i6 = UI_i9;
                setMeasuredDimension(Math.min(i6, i7), Math.min(Ads_i8, i5));
                return;
            }
            int i10 = 8;
            if (i3 == 2) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.irKhjQ)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                f14kZkD("/contentHeight", new Ads_ng(i10, this));
                wDcZsq("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f2 = this.K9OlLG.density;
                int size3 = View.MeasureSpec.getSize(i);
                int i11 = this.vnhhF08tq;
                setMeasuredDimension(size3, i11 != -1 ? (int) (i11 * f2) : View.MeasureSpec.getSize(i2));
                return;
            }
            if (c9ZOf8Kr8.whjgU()) {
                DisplayMetrics displayMetrics = this.K9OlLG;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i);
            int size4 = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size5 = View.MeasureSpec.getSize(i2);
            if (mode != Integer.MIN_VALUE && mode != 1073741824) {
                i4 = Integer.MAX_VALUE;
                int i12 = (mode2 != Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
                C9ZOf8Kr8 c9ZOf8Kr82 = this.nccOKIk2y;
                Ads_z = c9ZOf8Kr82.ezDzCv6 <= i4 || c9ZOf8Kr82.whjgU > i12;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JBn5p)).booleanValue()) {
                    C9ZOf8Kr8 c9ZOf8Kr83 = this.nccOKIk2y;
                    float f3 = c9ZOf8Kr83.ezDzCv6;
                    float f4 = this.VqSO4Lt;
                    Ads_z &= f3 / f4 <= ((float) i4) / f4 && ((float) c9ZOf8Kr83.whjgU) / f4 <= ((float) i12) / f4;
                }
                if (Ads_z) {
                    if (getVisibility() != 8) {
                        setVisibility(0);
                    }
                    if (!this.O6GpiiET) {
                        this.tGbU5au.whjgU(10002);
                        this.O6GpiiET = true;
                    }
                    C9ZOf8Kr8 c9ZOf8Kr84 = this.nccOKIk2y;
                    setMeasuredDimension(c9ZOf8Kr84.ezDzCv6, c9ZOf8Kr84.whjgU);
                    return;
                }
                float f5 = this.nccOKIk2y.ezDzCv6;
                float f6 = this.VqSO4Lt;
                int i13 = (int) (f5 / f6);
                int i14 = (int) (r0.whjgU / f6);
                int i15 = (int) (size4 / f6);
                int i16 = (int) (size5 / f6);
                StringBuilder sb = new StringBuilder(String.valueOf(i13).length() + 36 + String.valueOf(i14).length() + 18 + String.valueOf(i15).length() + 1 + String.valueOf(i16).length() + 4);
                sb.append("Not enough space to show ad. Needs ");
                sb.append(i13);
                sb.append("x");
                sb.append(i14);
                sb.append(" dp, but only has ");
                sb.append(i15);
                sb.append("x");
                sb.append(i16);
                sb.append(" dp.");
                String sb2 = sb.toString();
                int i17 = s90.whjgU;
                s90.HFMOOd6dn(sb2);
                if (getVisibility() != 8) {
                    setVisibility(4);
                }
                setMeasuredDimension(0, 0);
                if (this.rGxYDgGQl) {
                    return;
                }
                this.tGbU5au.whjgU(10001);
                this.rGxYDgGQl = true;
                return;
            }
            i4 = size4;
            if (mode2 != Integer.MIN_VALUE) {
            }
            C9ZOf8Kr8 c9ZOf8Kr822 = this.nccOKIk2y;
            if (c9ZOf8Kr822.ezDzCv6 <= i4) {
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JBn5p)).booleanValue()) {
            }
            if (Ads_z) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final void onPause() {
        if (kYyJL6z()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.op5Ry)).booleanValue() && PoseTrack_m6rBuRHqC.rj2oTU("MUTE_AUDIO")) {
                int i = s90.whjgU;
                s90.ezDzCv6("Muting webview");
                int i2 = cC10bBuk2.f6rOkeW;
                if (!so0X0XY.HFMOOd6dn.whjgU()) {
                    throw so0X0XY.f6rOkeW();
                }
                ((WebViewProviderBoundaryInterface) cC10bBuk2.f6rOkeW(this).AAWjF6fH).setAudioMuted(true);
            }
        } catch (Exception e) {
            int i3 = s90.whjgU;
            s90.l844Z();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TvTeYHft)).booleanValue()) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewImpl.onPause", e);
            }
        }
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final void onResume() {
        if (kYyJL6z()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.op5Ry)).booleanValue() && PoseTrack_m6rBuRHqC.rj2oTU("MUTE_AUDIO")) {
                int i = s90.whjgU;
                s90.ezDzCv6("Unmuting webview");
                int i2 = cC10bBuk2.f6rOkeW;
                if (!so0X0XY.HFMOOd6dn.whjgU()) {
                    throw so0X0XY.f6rOkeW();
                }
                ((WebViewProviderBoundaryInterface) cC10bBuk2.f6rOkeW(this).AAWjF6fH).setAudioMuted(false);
            }
        } catch (Exception e) {
            int i3 = s90.whjgU;
            s90.l844Z();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TvTeYHft)).booleanValue()) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdWebViewImpl.onResume", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004c  */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean Ads_z;
        boolean z2;
        boolean z3;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.E5qKyGe2)).booleanValue()) {
            Graphics_xt xtVar = this.v1apS;
            synchronized (xtVar.ETXmI) {
                z3 = xtVar.efpUr;
            }
            if (z3) {
                Ads_z = true;
                if (this.v1apS.vnhhF08tq()) {
                    Graphics_xt xtVar2 = this.v1apS;
                    synchronized (xtVar2.ETXmI) {
                        z2 = xtVar2.wG8XtF;
                    }
                    if (z2) {
                    }
                    synchronized (this) {
                        try {
                            xe xeVar = this.jFnKp;
                            if (xeVar != null) {
                                xeVar.whjgU(motionEvent);
                            }
                        } finally {
                        }
                    }
                    if (kYyJL6z()) {
                        return super.onTouchEvent(motionEvent);
                    }
                    return false;
                }
                if (!Ads_z) {
                    UI_c6 c6Var = this.AAWjF6fH;
                    if (c6Var != null) {
                        c6Var.whjgU.whjgU(motionEvent);
                    }
                    jd jdVar = this.ETXmI;
                    if (jdVar != null) {
                        if (motionEvent.getAction() == 1 && motionEvent.getEventTime() > jdVar.f6rOkeW.getEventTime()) {
                            jdVar.f6rOkeW = MotionEvent.obtain(motionEvent);
                        } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > jdVar.whjgU.getEventTime()) {
                            jdVar.whjgU = MotionEvent.obtain(motionEvent);
                        }
                    }
                    if (kYyJL6z()) {
                    }
                }
                synchronized (this) {
                }
            }
        }
        Ads_z = false;
        if (this.v1apS.vnhhF08tq()) {
        }
        if (!Ads_z) {
        }
        synchronized (this) {
        }
    }

    @Override // defpackage.UI_zs
    public final Activity pCMOplmOO() {
        return this.ADIKda.f6rOkeW;
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            xtVar.qKXwb9();
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized C9ZOf8Kr8 qLct9R1Ik() {
        return this.nccOKIk2y;
    }

    public final void rDKpR1(Boolean bool) {
        synchronized (this) {
            this.rDKpR1 = bool;
        }
        eq eqVar = h32.YjE2wtb2.pCMOplmOO;
        synchronized (eqVar.f6rOkeW) {
            eqVar.AAWjF6fH = bool;
        }
    }

    @Override // defpackage.pi
    public final void rGxYDgGQl(String str, String str2) {
        wDcZsq(x81uH1X.wZgCypW(new StringBuilder(cJndfciT.efpUr(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // defpackage.UI_zs
    public final void rhcemTaC(long j, boolean Ads_z) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("success", true != Ads_z ? "0" : "1");
        hashMap.put("duration", Long.toString(j));
        ezDzCv6("onCacheAccessComplete", hashMap);
    }

    @Override // defpackage.UI_zs
    public final synchronized void rinpGNjq6(String str, String str2) {
        Graphics_st stVar;
        Throwable th;
        String str3;
        try {
            try {
                if (kYyJL6z()) {
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
                    return;
                }
                try {
                    String str4 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Kw4VCW3);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        try {
                            jSONObject.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, str4);
                            jSONObject.put("sdk", "Google Mobile Ads");
                            jSONObject.put("sdkVersion", "12.4.51-000");
                            str3 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                        } catch (Throwable th2) {
                            th = th2;
                            stVar = this;
                            throw th;
                        }
                    } catch (JSONException unused) {
                        int i2 = s90.whjgU;
                        s90.AAWjF6fH(5);
                        str3 = null;
                    }
                    super.loadDataWithBaseURL(str, yt.f6rOkeW(str2, str3), "text/html", "UTF-8", null);
                } catch (Throwable th3) {
                    stVar = this;
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            stVar = this;
            th = th;
            throw th;
        }
    }

    @Override // defpackage.pi
    public final void rj2oTU(String str) {
        wDcZsq(str);
    }

    @Override // defpackage.UI_zs
    public final void s58UT5AXy(int i) {
        zc zcVar = this.NypfFTf;
        WorkMgr_kKz4q kkz4q = this.UhKhm3qDn;
        if (i == 0) {
            BitmapEffectRenderer_Merged.ABtCvv((bd) kkz4q.QVd7WzeM, zcVar, "aebb2");
        }
        BitmapEffectRenderer_Merged.ABtCvv((bd) kkz4q.QVd7WzeM, zcVar, "aeh2");
        kkz4q.getClass();
        ((bd) kkz4q.QVd7WzeM).ezDzCv6("close_type", String.valueOf(i));
        HashMap hashMap = new HashMap(2);
        hashMap.put("closetype", String.valueOf(i));
        hashMap.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, this.yzolvGg.ADIKda);
        ezDzCv6("onhide", hashMap);
    }

    @Override // android.webkit.WebView, defpackage.UI_zs
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof Graphics_xt) {
            this.v1apS = (Graphics_xt) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (kYyJL6z()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized xe tDwmhV29() {
        return this.jFnKp;
    }

    @Override // defpackage.UI_zs
    public final Context tGbU5au() {
        return this.ADIKda.ezDzCv6;
    }

    @Override // defpackage.UI_zs
    public final synchronized void tbvUv(UI_ke0 ke0Var) {
        this.u7AVZt5 = ke0Var;
    }

    @Override // defpackage.UI_zs
    public final ArrayList u7AVZt5() {
        return new ArrayList();
    }

    @Override // defpackage.UI_zs
    public final synchronized String udFZ2CUi() {
        return this.efpUr;
    }

    @Override // defpackage.ii
    public final void ul9uLJUM(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String sb = kYyJL6z.toString();
        int i = s90.whjgU;
        s90.ezDzCv6("Dispatching AFMA event: ".concat(sb));
        wDcZsq(kYyJL6z.toString());
    }

    @Override // defpackage.UI_zs
    public final synchronized void v1apS(int i) {
        UI_qPOQV9uC qpoqv9uc = this.LjzdkTaiR;
        if (qpoqv9uc != null) {
            qpoqv9uc.nxY6Wnl(i);
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void vMWSEP5G(UI_p70 p70Var) {
        this.HyZdy = p70Var;
    }

    @Override // defpackage.c40
    public final void vm8bbaTX() {
        Graphics_xt xtVar = this.v1apS;
        if (xtVar != null) {
            xtVar.vm8bbaTX();
        }
    }

    public final /* synthetic */ void vnhhF08tq() {
        super.loadUrl("about:blank");
    }

    @Override // defpackage.UI_zs
    public final Graphics_VfGLH9F vw9q9qHLp() {
        return null;
    }

    @Override // defpackage.UI_zs
    public final synchronized void w1oFEcp8(vt vtVar) {
        if (this.Nz1TwXGk == null) {
            this.Nz1TwXGk = vtVar;
        } else {
            int i = s90.whjgU;
            s90.ul9uLJUM("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wDcZsq(String str) {
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        synchronized (this) {
            bool = this.rDKpR1;
        }
        if (bool == null) {
            synchronized (this) {
                eq eqVar = h32.YjE2wtb2.pCMOplmOO;
                synchronized (eqVar.f6rOkeW) {
                    bool3 = eqVar.AAWjF6fH;
                }
                this.rDKpR1 = bool3;
                if (bool3 == null) {
                    try {
                        evaluateJavascript("(function(){})()", null);
                        rDKpR1(Boolean.TRUE);
                    } catch (IllegalStateException unused) {
                        rDKpR1(Boolean.FALSE);
                    }
                }
            }
            if (!bool2.booleanValue()) {
                synchronized (this) {
                    if (kYyJL6z()) {
                        int i = s90.whjgU;
                        s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
                    } else {
                        evaluateJavascript(str, null);
                    }
                }
                return;
            }
            String concat = "javascript:".concat(str);
            synchronized (this) {
                if (kYyJL6z()) {
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn("#004 The webview Net_is destroyed. Ignoring action.");
                } else {
                    loadUrl(concat);
                }
            }
            return;
        }
        synchronized (this) {
            bool2 = this.rDKpR1;
            if (!bool2.booleanValue()) {
            }
        }
    }

    @Override // defpackage.UI_zs
    public final int wG8XtF() {
        return getMeasuredWidth();
    }

    public final synchronized void wZgCypW() {
        s90.f6rOkeW("Destroying WebView!");
        oi1me3gJ();
        UI_d22.ETXmI.post(new mt(this, 0));
    }

    @Override // defpackage.pi
    public final void whjgU(String str, JSONObject jSONObject) {
        rGxYDgGQl(str, jSONObject.toString());
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        boolean Ads_z;
        synchronized (this) {
            Ads_z = w8Var.AAWjF6fH;
            this.IexGxNR = Ads_z;
        }
        fOimT(Ads_z);
        if (Ads_z) {
            Jtx7w0m();
        }
    }

    @Override // defpackage.UI_zs
    public final synchronized void y5Wb1RRUB(int i) {
        this.EdgpIq = i;
    }

    @Override // defpackage.UI_zs
    public final synchronized String yzolvGg() {
        return this.j8bBm6Bc;
    }
}
