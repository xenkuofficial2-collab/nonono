package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import com.eureka.keytools.R;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Collections;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_qPOQV9uC extends Ads_om {
    public static final int j8bBm6Bc = Color.argb(0, 0, 0, 0);
    public final Activity AAWjF6fH;
    public UI_zs ETXmI;
    public Toolbar JDp16;
    public FrameLayout K9OlLG;
    public UI_v32 LyrUgTu;
    public AdOverlayInfoParcel QVd7WzeM;
    public WebChromeClient.CustomViewCallback VqSO4Lt;
    public boolean efpUr;
    public final /* synthetic */ int lfEweIeJ;
    public boolean nccOKIk2y;
    public UI_zj1 rGxYDgGQl;
    public UI_n50 u7AVZt5;
    public kYvkGUN yzolvGg;
    public boolean wZgCypW = false;
    public boolean qLct9R1Ik = false;
    public boolean rj2oTU = false;
    public boolean O6GpiiET = false;
    public int rDKpR1 = 1;
    public int v1apS = 0;
    public final Object LjzdkTaiR = new Object();
    public final UI_s1 kYyJL6z = new UI_s1(2, this);
    public boolean wG8XtF = false;
    public boolean YjE2wtb2 = false;
    public boolean wDcZsq = true;

    public UI_qPOQV9uC(Activity activity, int i) {
        this.lfEweIeJ = i;
        this.AAWjF6fH = activity;
    }

    public static final void hO8gI(View view, le0 le0Var) {
        if (le0Var == null || view == null) {
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xcKpPL)).booleanValue() && ((or0) le0Var.whjgU.wZgCypW) == or0.HTML) {
            return;
        }
        UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
        MLInfer_pr0 pr0Var = le0Var.f6rOkeW;
        apVar.getClass();
        UI_ap.AAWjF6fH(pr0Var, view);
    }

    @Override // defpackage.pm
    public final void AAWjF6fH() {
        d12 d12Var;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wphlm)).booleanValue()) {
            UI_zs zsVar = this.ETXmI;
            if (zsVar == null || zsVar.kYyJL6z()) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("The webview does not exist. Ignoring action.");
            } else {
                this.ETXmI.onResume();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel == null || (d12Var = adOverlayInfoParcel.QVd7WzeM) == null) {
            return;
        }
        d12Var.oi1me3gJ();
    }

    @Override // defpackage.pm
    public final void ADIKda() {
        d12 d12Var;
        wG8XtF();
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
            d12Var.owLafKR();
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wphlm)).booleanValue() && this.ETXmI != null && (!this.AAWjF6fH.isFinishing() || this.yzolvGg == null)) {
            this.ETXmI.onPause();
        }
        O6GpiiET();
    }

    @Override // defpackage.pm
    public final void CaRhJh1() {
        d12 d12Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
            d12Var.njk9p();
        }
        UI_zs zsVar = this.ETXmI;
        if (zsVar != null) {
            try {
                this.rGxYDgGQl.removeView(zsVar.EdgpIq());
            } catch (NullPointerException unused) {
            }
        }
        O6GpiiET();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0096 A[Catch: b51 -> 0x003c, TryCatch #1 {b51 -> 0x003c, blocks: (B:13:0x0020, B:15:0x002e, B:17:0x0032, B:19:0x0038, B:20:0x003f, B:21:0x0048, B:23:0x0053, B:24:0x0055, B:26:0x005b, B:27:0x0067, B:29:0x006e, B:32:0x0080, B:34:0x0084, B:36:0x0089, B:38:0x0096, B:40:0x009a, B:42:0x00a0, B:48:0x00a8, B:51:0x00ac, B:53:0x00ad, B:55:0x00b3, B:56:0x00b6, B:58:0x00bc, B:60:0x00c0, B:61:0x00c3, B:63:0x00c9, B:64:0x00cc, B:66:0x00d0, B:68:0x00d4, B:69:0x00d7, B:76:0x0102, B:78:0x0106, B:79:0x010d, B:80:0x010e, B:82:0x0112, B:84:0x011f, B:86:0x007a, B:88:0x007e, B:89:0x0092, B:90:0x0123, B:91:0x012a, B:44:0x00a1, B:46:0x00a5), top: B:12:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0 A[Catch: b51 -> 0x003c, TryCatch #1 {b51 -> 0x003c, blocks: (B:13:0x0020, B:15:0x002e, B:17:0x0032, B:19:0x0038, B:20:0x003f, B:21:0x0048, B:23:0x0053, B:24:0x0055, B:26:0x005b, B:27:0x0067, B:29:0x006e, B:32:0x0080, B:34:0x0084, B:36:0x0089, B:38:0x0096, B:40:0x009a, B:42:0x00a0, B:48:0x00a8, B:51:0x00ac, B:53:0x00ad, B:55:0x00b3, B:56:0x00b6, B:58:0x00bc, B:60:0x00c0, B:61:0x00c3, B:63:0x00c9, B:64:0x00cc, B:66:0x00d0, B:68:0x00d4, B:69:0x00d7, B:76:0x0102, B:78:0x0106, B:79:0x010d, B:80:0x010e, B:82:0x0112, B:84:0x011f, B:86:0x007a, B:88:0x007e, B:89:0x0092, B:90:0x0123, B:91:0x012a, B:44:0x00a1, B:46:0x00a5), top: B:12:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011f A[Catch: b51 -> 0x003c, TryCatch #1 {b51 -> 0x003c, blocks: (B:13:0x0020, B:15:0x002e, B:17:0x0032, B:19:0x0038, B:20:0x003f, B:21:0x0048, B:23:0x0053, B:24:0x0055, B:26:0x005b, B:27:0x0067, B:29:0x006e, B:32:0x0080, B:34:0x0084, B:36:0x0089, B:38:0x0096, B:40:0x009a, B:42:0x00a0, B:48:0x00a8, B:51:0x00ac, B:53:0x00ad, B:55:0x00b3, B:56:0x00b6, B:58:0x00bc, B:60:0x00c0, B:61:0x00c3, B:63:0x00c9, B:64:0x00cc, B:66:0x00d0, B:68:0x00d4, B:69:0x00d7, B:76:0x0102, B:78:0x0106, B:79:0x010d, B:80:0x010e, B:82:0x0112, B:84:0x011f, B:86:0x007a, B:88:0x007e, B:89:0x0092, B:90:0x0123, B:91:0x012a, B:44:0x00a1, B:46:0x00a5), top: B:12:0x0020, inners: #0 }] */
    @Override // defpackage.pm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DVehOvVpO(Bundle bundle) {
        Activity activity;
        AdOverlayInfoParcel f6rOkeW;
        AdOverlayInfoParcel adOverlayInfoParcel;
        int i;
        d12 d12Var;
        switch (this.lfEweIeJ) {
            case 4:
                s90.f6rOkeW("AdOverlayParcel Net_is null or does not contain valid overlay type.");
                this.rDKpR1 = 4;
                this.AAWjF6fH.finish();
                return;
            default:
                if (!this.efpUr) {
                    this.AAWjF6fH.requestWindowFeature(1);
                }
                this.qLct9R1Ik = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
                try {
                    activity = this.AAWjF6fH;
                    f6rOkeW = AdOverlayInfoParcel.f6rOkeW(activity.getIntent());
                    this.QVd7WzeM = f6rOkeW;
                } catch (b51 e) {
                    String message = e.getMessage();
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn(message);
                    this.rDKpR1 = 4;
                    this.AAWjF6fH.finish();
                    return;
                }
                if (f6rOkeW == null) {
                    throw new b51("Could not get info for ad overlay.");
                }
                if (f6rOkeW.JDp16) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        activity.setShowWhenLocked(true);
                    } else {
                        activity.getWindow().addFlags(524288);
                    }
                }
                if (this.QVd7WzeM.O6GpiiET.QVd7WzeM > 7500000) {
                    this.rDKpR1 = 4;
                }
                if (activity.getIntent() != null) {
                    this.wDcZsq = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
                }
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.QVd7WzeM;
                ov1 ov1Var = adOverlayInfoParcel2.LjzdkTaiR;
                if (ov1Var != null) {
                    boolean Ads_z = ov1Var.ADIKda;
                    this.rj2oTU = Ads_z;
                    this.v1apS = (int) ov1Var.yzolvGg;
                    if (Ads_z) {
                        if (adOverlayInfoParcel2.rj2oTU != 5 && ov1Var.LyrUgTu != -1) {
                            new Graphics_dm(this).UJwlhs();
                        }
                    }
                    if (bundle == null) {
                        if (this.wDcZsq) {
                            n10 n10Var = this.QVd7WzeM.wG8XtF;
                            if (n10Var != null) {
                                synchronized (n10Var) {
                                    ScheduledFuture scheduledFuture = n10Var.QVd7WzeM;
                                    if (scheduledFuture != null) {
                                        scheduledFuture.cancel(true);
                                    }
                                }
                            }
                            d12 d12Var2 = this.QVd7WzeM.QVd7WzeM;
                            if (d12Var2 != null) {
                                d12Var2.HFMOOd6dn();
                            }
                        }
                        AdOverlayInfoParcel adOverlayInfoParcel3 = this.QVd7WzeM;
                        if (adOverlayInfoParcel3.rj2oTU != 1) {
                            HgJy4y4c hgJy4y4c = adOverlayInfoParcel3.AAWjF6fH;
                            if (hgJy4y4c != null) {
                                hgJy4y4c.qKXwb9();
                            }
                            c40 c40Var = this.QVd7WzeM.YjE2wtb2;
                            if (c40Var != null) {
                                c40Var.jaf6vzc1U();
                            }
                        }
                    }
                    adOverlayInfoParcel = this.QVd7WzeM;
                    if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
                        d12Var.LJVHr();
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel4 = this.QVd7WzeM;
                    UI_zj1 zj1Var = new UI_zj1(activity, adOverlayInfoParcel4.v1apS, adOverlayInfoParcel4.O6GpiiET.ADIKda, adOverlayInfoParcel4.efpUr);
                    this.rGxYDgGQl = zj1Var;
                    zj1Var.setId(1000);
                    h32.YjE2wtb2.UgSSdblux.whjgU(activity);
                    AdOverlayInfoParcel adOverlayInfoParcel5 = this.QVd7WzeM;
                    i = adOverlayInfoParcel5.rj2oTU;
                    if (i == 1) {
                        OK3eyrL(false);
                        return;
                    }
                    if (i == 2) {
                        this.yzolvGg = new kYvkGUN(adOverlayInfoParcel5.ETXmI);
                        OK3eyrL(false);
                        return;
                    } else if (i == 3) {
                        OK3eyrL(true);
                        return;
                    } else {
                        if (i != 5) {
                            throw new b51("Could not determine ad overlay type.");
                        }
                        OK3eyrL(false);
                        return;
                    }
                }
                if (adOverlayInfoParcel2.rj2oTU == 5) {
                    this.rj2oTU = true;
                    if (adOverlayInfoParcel2.rj2oTU != 5) {
                        new Graphics_dm(this).UJwlhs();
                    }
                    if (bundle == null) {
                    }
                    adOverlayInfoParcel = this.QVd7WzeM;
                    if (adOverlayInfoParcel != null) {
                        d12Var.LJVHr();
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel42 = this.QVd7WzeM;
                    UI_zj1 zj1Var2 = new UI_zj1(activity, adOverlayInfoParcel42.v1apS, adOverlayInfoParcel42.O6GpiiET.ADIKda, adOverlayInfoParcel42.efpUr);
                    this.rGxYDgGQl = zj1Var2;
                    zj1Var2.setId(1000);
                    h32.YjE2wtb2.UgSSdblux.whjgU(activity);
                    AdOverlayInfoParcel adOverlayInfoParcel52 = this.QVd7WzeM;
                    i = adOverlayInfoParcel52.rj2oTU;
                    if (i == 1) {
                    }
                } else {
                    this.rj2oTU = false;
                    if (bundle == null) {
                    }
                    adOverlayInfoParcel = this.QVd7WzeM;
                    if (adOverlayInfoParcel != null) {
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel422 = this.QVd7WzeM;
                    UI_zj1 zj1Var22 = new UI_zj1(activity, adOverlayInfoParcel422.v1apS, adOverlayInfoParcel422.O6GpiiET.ADIKda, adOverlayInfoParcel422.efpUr);
                    this.rGxYDgGQl = zj1Var22;
                    zj1Var22.setId(1000);
                    h32.YjE2wtb2.UgSSdblux.whjgU(activity);
                    AdOverlayInfoParcel adOverlayInfoParcel522 = this.QVd7WzeM;
                    i = adOverlayInfoParcel522.rj2oTU;
                    if (i == 1) {
                    }
                }
                String message2 = e.getMessage();
                int i22 = s90.whjgU;
                s90.HFMOOd6dn(message2);
                this.rDKpR1 = 4;
                this.AAWjF6fH.finish();
                return;
        }
    }

    @Override // defpackage.pm
    public final void ETXmI() {
        this.rDKpR1 = 1;
    }

    @Override // defpackage.pm
    public final void EqMcJppq(int i, int i2, Intent intent) {
        da0 da0Var;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i == 236) {
            qc qcVar = PoseTrack_tc.eK9rF7;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 66);
                sb.append("Callback from intent launch with requestCode: 236 and resultCode: ");
                sb.append(i2);
                s90.f6rOkeW(sb.toString());
                UI_zs zsVar = this.ETXmI;
                if (zsVar == null || zsVar.WfEYtijf() == null || (da0Var = zsVar.WfEYtijf().j8bBm6Bc) == null || (adOverlayInfoParcel = this.QVd7WzeM) == null || !((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    return;
                }
                Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                f6rOkeW.kYyJL6z("action", "hilca");
                String str = adOverlayInfoParcel.u7AVZt5;
                if (str == null) {
                    str = "";
                }
                f6rOkeW.kYyJL6z("gqi", str);
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length());
                sb2.append(i2);
                f6rOkeW.kYyJL6z("hilr", sb2.toString());
                if (i2 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        f6rOkeW.kYyJL6z("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        f6rOkeW.kYyJL6z("hills", stringExtra2);
                    }
                }
                f6rOkeW.rDKpR1();
            }
        }
    }

    public final void HEa3aGKs(boolean Ads_z) {
        if (this.QVd7WzeM.JDp16) {
            return;
        }
        qc qcVar = PoseTrack_tc.jEfKC;
        g5 g5Var = g5.l844Z;
        int intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
        boolean z2 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.LJVHr)).booleanValue() || Ads_z;
        K78uV k78uV = new K78uV();
        k78uV.f6rOkeW = 0;
        k78uV.whjgU = 0;
        k78uV.ezDzCv6 = 0;
        k78uV.ul9uLJUM = 50;
        k78uV.f6rOkeW = true != z2 ? 0 : intValue;
        k78uV.whjgU = true != z2 ? intValue : 0;
        k78uV.ezDzCv6 = intValue;
        this.LyrUgTu = new UI_v32(this.AAWjF6fH, k78uV, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z2 ? 9 : 11);
        kcz1d(Ads_z, this.QVd7WzeM.wZgCypW);
        this.rGxYDgGQl.addView(this.LyrUgTu, layoutParams);
        RWmEqU2p(this.LyrUgTu);
    }

    @Override // defpackage.pm
    public final void HFMOOd6dn() {
        d12 d12Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel == null || (d12Var = adOverlayInfoParcel.QVd7WzeM) == null) {
            return;
        }
        d12Var.WAs82OgJ();
    }

    @Override // defpackage.pm
    public final void JDp16() {
        d12 d12Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
            d12Var.i7GiwZz();
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wphlm)).booleanValue() && this.ETXmI != null && (!this.AAWjF6fH.isFinishing() || this.yzolvGg == null)) {
            this.ETXmI.onPause();
        }
        O6GpiiET();
    }

    public final void O6GpiiET() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        d12 d12Var;
        if (!this.AAWjF6fH.isFinishing() || this.wG8XtF) {
            return;
        }
        this.wG8XtF = true;
        UI_zs zsVar = this.ETXmI;
        if (zsVar != null) {
            zsVar.s58UT5AXy(this.rDKpR1 - 1);
            synchronized (this.LjzdkTaiR) {
                try {
                    if (!this.nccOKIk2y && this.ETXmI.SVzd8()) {
                        qc qcVar = PoseTrack_tc.jGzKz;
                        g5 g5Var = g5.l844Z;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && !this.YjE2wtb2 && (adOverlayInfoParcel = this.QVd7WzeM) != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
                            d12Var.ZcicS();
                        }
                        UI_n50 n50Var = new UI_n50(13, this);
                        this.u7AVZt5 = n50Var;
                        UI_d22.ETXmI.postDelayed(n50Var, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cjTGaAf)).longValue());
                        return;
                    }
                } finally {
                }
            }
        }
        kwUGX();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void OK3eyrL(boolean Ads_z) {
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        Window window;
        int i;
        int i2;
        UI_zs zsVar;
        AdOverlayInfoParcel adOverlayInfoParcel;
        boolean z6;
        Activity activity = this.AAWjF6fH;
        if (!this.efpUr) {
            activity.requestWindowFeature(1);
        }
        Window window2 = activity.getWindow();
        if (window2 == null) {
            throw new b51("Invalid activity, Ads_no window available.");
        }
        UI_zs zsVar2 = this.QVd7WzeM.ETXmI;
        Graphics_xt WfEYtijf = zsVar2 != null ? zsVar2.WfEYtijf() : null;
        if (WfEYtijf != null) {
            synchronized (WfEYtijf.ETXmI) {
                z6 = WfEYtijf.u7AVZt5;
            }
            if (z6) {
                z2 = true;
                this.O6GpiiET = false;
                if (z2) {
                    int i3 = this.QVd7WzeM.qLct9R1Ik;
                    if (i3 == 6) {
                        z3 = activity.getResources().getConfiguration().orientation == 1;
                        this.O6GpiiET = z3;
                    } else if (i3 == 7) {
                        z3 = activity.getResources().getConfiguration().orientation == 2;
                        this.O6GpiiET = z3;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(z3).length() + 41);
                    sb.append("Delay onShow to next orientation change: ");
                    sb.append(z3);
                    String sb2 = sb.toString();
                    int i4 = s90.whjgU;
                    s90.ezDzCv6(sb2);
                    nxY6Wnl(this.QVd7WzeM.qLct9R1Ik);
                    window2.setFlags(16777216, 16777216);
                    s90.ezDzCv6("Hardware acceleration on the AdActivity window enabled.");
                    activity.setContentView(this.rGxYDgGQl);
                    this.efpUr = true;
                    Ads_z4 = this.rj2oTU;
                    UI_zj1 zj1Var = this.rGxYDgGQl;
                    if (Ads_z4) {
                        zj1Var.setBackgroundColor(j8bBm6Bc);
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uvZhFkX)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                            window2.setBackgroundBlurRadius(this.v1apS);
                        }
                    } else {
                        zj1Var.setBackgroundColor(-16777216);
                    }
                    if (Ads_z) {
                        try {
                            un unVar = h32.YjE2wtb2.ul9uLJUM;
                            UI_zs zsVar3 = this.QVd7WzeM.ETXmI;
                            C9ZOf8Kr8 qLct9R1Ik = zsVar3 != null ? zsVar3.qLct9R1Ik() : null;
                            UI_zs zsVar4 = this.QVd7WzeM.ETXmI;
                            String udFZ2CUi = zsVar4 != null ? zsVar4.udFZ2CUi() : null;
                            AdOverlayInfoParcel adOverlayInfoParcel2 = this.QVd7WzeM;
                            vQk05GH vqk05gh = adOverlayInfoParcel2.O6GpiiET;
                            UI_zs zsVar5 = adOverlayInfoParcel2.ETXmI;
                            z5 = z2;
                            window = window2;
                            i = 12;
                            UI_zs pCMOplmOO = un.pCMOplmOO(activity, qLct9R1Ik, udFZ2CUi, true, z5, null, null, vqk05gh, null, zsVar5 != null ? zsVar5.ADIKda() : null, new ja(), null, null, null, null, null);
                            this.ETXmI = pCMOplmOO;
                            Graphics_xt WfEYtijf2 = pCMOplmOO.WfEYtijf();
                            AdOverlayInfoParcel adOverlayInfoParcel3 = this.QVd7WzeM;
                            og ogVar = adOverlayInfoParcel3.kYyJL6z;
                            pg pgVar = adOverlayInfoParcel3.yzolvGg;
                            PoFOmwxb poFOmwxb = adOverlayInfoParcel3.VqSO4Lt;
                            UI_zs zsVar6 = adOverlayInfoParcel3.ETXmI;
                            WfEYtijf2.rGxYDgGQl(null, ogVar, null, pgVar, poFOmwxb, true, null, zsVar6 != null ? zsVar6.WfEYtijf().JDp16 : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                            this.ETXmI.WfEYtijf().wZgCypW = new Billing_jm(i, this);
                            AdOverlayInfoParcel adOverlayInfoParcel4 = this.QVd7WzeM;
                            String str = adOverlayInfoParcel4.rGxYDgGQl;
                            if (str != null) {
                                this.ETXmI.loadUrl(str);
                            } else {
                                String str2 = adOverlayInfoParcel4.K9OlLG;
                                if (str2 == null) {
                                    throw new b51("No URL or HTML to display in ad overlay.");
                                }
                                this.ETXmI.loadDataWithBaseURL(adOverlayInfoParcel4.LyrUgTu, str2, "text/html", "UTF-8", null);
                            }
                            UI_zs zsVar7 = this.QVd7WzeM.ETXmI;
                            if (zsVar7 != null) {
                                zsVar7.Iae6nVod2(this);
                            }
                        } catch (Exception e) {
                            s90.l844Z();
                            throw new b51("Could not obtain webview for the overlay.", e);
                        }
                    } else {
                        window = window2;
                        z5 = z2;
                        i = 12;
                        UI_zs zsVar8 = this.QVd7WzeM.ETXmI;
                        this.ETXmI = zsVar8;
                        zsVar8.OR3ZV9Ue(activity);
                    }
                    if (this.QVd7WzeM.JDp16) {
                        i2 = 0;
                        CookieManager.getInstance().setAcceptThirdPartyCookies(this.ETXmI.f6rOkeW(), false);
                        qc qcVar = PoseTrack_tc.ElQwYHj;
                        g5 g5Var = g5.l844Z;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                            this.ETXmI.f6rOkeW().setTextClassifier(TextClassifier.NO_OP);
                        }
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.YOD5Gbn6z)).booleanValue()) {
                            this.ETXmI.f6rOkeW().setDownloadListener(r90.ADIKda);
                        }
                    } else {
                        i2 = 0;
                    }
                    this.ETXmI.MknLd6D(this);
                    zsVar = this.QVd7WzeM.ETXmI;
                    if (zsVar != null) {
                        hO8gI(this.rGxYDgGQl, zsVar.nATouEU());
                    }
                    if (this.QVd7WzeM.rj2oTU != 5) {
                        ViewParent parent = this.ETXmI.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(this.ETXmI.EdgpIq());
                        }
                        if (this.rj2oTU) {
                            this.ETXmI.NrZbcH();
                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uvZhFkX)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                                window.setBackgroundBlurRadius(this.v1apS);
                            }
                        }
                        if (this.QVd7WzeM.JDp16) {
                            Toolbar toolbar = new Toolbar(activity);
                            this.JDp16 = toolbar;
                            toolbar.setId(View.generateViewId());
                            this.ETXmI.EdgpIq().setId(View.generateViewId());
                            this.JDp16.setBackgroundColor(-12303292);
                            this.JDp16.setVisibility(i2);
                            try {
                                this.JDp16.setNavigationIcon(h32.YjE2wtb2.pCMOplmOO.ezDzCv6().getDrawable(R.drawable.admob_close_button_white_cross, null));
                            } catch (Resources.NotFoundException | NullPointerException unused) {
                                s90.whjgU();
                            }
                            this.JDp16.setNavigationOnClickListener(this.kYyJL6z);
                            this.JDp16.setTitleMarginStart(i2);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                            layoutParams.addRule(10);
                            this.rGxYDgGQl.addView(this.JDp16, layoutParams);
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                            layoutParams2.addRule(3, this.JDp16.getId());
                            layoutParams2.addRule(i);
                            this.rGxYDgGQl.addView(this.ETXmI.EdgpIq(), layoutParams2);
                            RWmEqU2p(this.JDp16);
                        } else {
                            this.rGxYDgGQl.addView(this.ETXmI.EdgpIq(), -1, -1);
                        }
                    }
                    if (!Ads_z && !this.O6GpiiET) {
                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nwJRr)).booleanValue()) {
                            this.ETXmI.jFnKp();
                        }
                    }
                    adOverlayInfoParcel = this.QVd7WzeM;
                    if (adOverlayInfoParcel.rj2oTU != 5) {
                        HEa3aGKs(z5);
                        if (this.ETXmI.mEMVIKn1G()) {
                            kcz1d(z5, true);
                            return;
                        }
                        return;
                    }
                    ae0 ae0Var = new ae0(activity, this, adOverlayInfoParcel.u7AVZt5, adOverlayInfoParcel.nccOKIk2y);
                    if (adOverlayInfoParcel != null) {
                        try {
                            ql qlVar = adOverlayInfoParcel.wDcZsq;
                            if (qlVar != null) {
                                qlVar.QsFrG(new Pb4JcqXq(ae0Var));
                                return;
                            }
                        } catch (RemoteException | b51 e2) {
                            throw new b51(e2.getMessage(), e2);
                        }
                    }
                    throw new b51("noioou");
                }
                z3 = false;
                StringBuilder sb3 = new StringBuilder(String.valueOf(z3).length() + 41);
                sb3.append("Delay onShow to next orientation change: ");
                sb3.append(z3);
                String sb22 = sb3.toString();
                int i42 = s90.whjgU;
                s90.ezDzCv6(sb22);
                nxY6Wnl(this.QVd7WzeM.qLct9R1Ik);
                window2.setFlags(16777216, 16777216);
                s90.ezDzCv6("Hardware acceleration on the AdActivity window enabled.");
                activity.setContentView(this.rGxYDgGQl);
                this.efpUr = true;
                Ads_z4 = this.rj2oTU;
                UI_zj1 zj1Var2 = this.rGxYDgGQl;
                if (Ads_z4) {
                }
                if (Ads_z) {
                }
                if (this.QVd7WzeM.JDp16) {
                }
                this.ETXmI.MknLd6D(this);
                zsVar = this.QVd7WzeM.ETXmI;
                if (zsVar != null) {
                }
                if (this.QVd7WzeM.rj2oTU != 5) {
                }
                if (!Ads_z) {
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nwJRr)).booleanValue()) {
                    }
                }
                adOverlayInfoParcel = this.QVd7WzeM;
                if (adOverlayInfoParcel.rj2oTU != 5) {
                }
            }
        }
        z2 = false;
        this.O6GpiiET = false;
        if (z2) {
        }
        z3 = false;
        StringBuilder sb32 = new StringBuilder(String.valueOf(z3).length() + 41);
        sb32.append("Delay onShow to next orientation change: ");
        sb32.append(z3);
        String sb222 = sb32.toString();
        int i422 = s90.whjgU;
        s90.ezDzCv6(sb222);
        nxY6Wnl(this.QVd7WzeM.qLct9R1Ik);
        window2.setFlags(16777216, 16777216);
        s90.ezDzCv6("Hardware acceleration on the AdActivity window enabled.");
        activity.setContentView(this.rGxYDgGQl);
        this.efpUr = true;
        Ads_z4 = this.rj2oTU;
        UI_zj1 zj1Var22 = this.rGxYDgGQl;
        if (Ads_z4) {
        }
        if (Ads_z) {
        }
        if (this.QVd7WzeM.JDp16) {
        }
        this.ETXmI.MknLd6D(this);
        zsVar = this.QVd7WzeM.ETXmI;
        if (zsVar != null) {
        }
        if (this.QVd7WzeM.rj2oTU != 5) {
        }
        if (!Ads_z) {
        }
        adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel.rj2oTU != 5) {
        }
    }

    @Override // defpackage.pm
    public final void OOSfM96gc() {
        this.efpUr = true;
    }

    public final void RWmEqU2p(View view) {
        le0 nATouEU;
        UI_ke0 IlzY9q;
        UI_zs zsVar = this.ETXmI;
        if (zsVar == null) {
            return;
        }
        qc qcVar = PoseTrack_tc.VcK4pvpo;
        g5 g5Var = g5.l844Z;
        int i = 15;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && (IlzY9q = zsVar.IlzY9q()) != null) {
            synchronized (IlzY9q) {
                UI_ur0 ur0Var = IlzY9q.UgSSdblux;
                if (ur0Var != null) {
                    h32.YjE2wtb2.kYyJL6z.getClass();
                    UI_ap.VqSO4Lt(new UI_ut(ur0Var, i, view));
                    return;
                }
                return;
            }
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xcKpPL)).booleanValue() && (nATouEU = zsVar.nATouEU()) != null && ((or0) nATouEU.whjgU.wZgCypW) == or0.HTML) {
            UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
            MLInfer_pr0 pr0Var = nATouEU.f6rOkeW;
            apVar.getClass();
            UI_ap.VqSO4Lt(new UI_qs(pr0Var, i, view));
        }
    }

    @Override // defpackage.pm
    public final void XONlhL95(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.qLct9R1Ik);
    }

    @Override // defpackage.pm
    public final void bZnQgG(PXDHu pXDHu) {
    }

    @Override // defpackage.pm
    public final boolean ezDzCv6() {
        this.rDKpR1 = 1;
        if (this.ETXmI == null) {
            return true;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue() && this.ETXmI.canGoBack()) {
            this.ETXmI.goBack();
            return false;
        }
        boolean VlVBNV4cW = this.ETXmI.VlVBNV4cW();
        if (!VlVBNV4cW) {
            this.ETXmI.ezDzCv6("onbackblocked", Collections.EMPTY_MAP);
        }
        return VlVBNV4cW;
    }

    @Override // defpackage.pm
    public final void iOwM6EM(int i, String[] strArr, int[] iArr) {
        if (i == 12345) {
            Activity activity = this.AAWjF6fH;
            if (activity == null) {
                Analytics_hLre3N.HFMOOd6dn("Null activity");
                return;
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
            if (adOverlayInfoParcel.rj2oTU != 5) {
                this = null;
            }
            try {
                adOverlayInfoParcel.wDcZsq.xTazqb(strArr, iArr, new Pb4JcqXq(new ae0(activity, this, null, null)));
            } catch (RemoteException unused) {
            }
        }
    }

    public final void kcz1d(boolean Ads_z, boolean z2) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        ov1 ov1Var;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        ov1 ov1Var2;
        qc qcVar = PoseTrack_tc.vgWUZteRi;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
        boolean z3 = true;
        boolean Ads_z4 = booleanValue && (adOverlayInfoParcel2 = this.QVd7WzeM) != null && (ov1Var2 = adOverlayInfoParcel2.LjzdkTaiR) != null && ov1Var2.K9OlLG;
        boolean z5 = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.oJkJtN)).booleanValue() && (adOverlayInfoParcel = this.QVd7WzeM) != null && (ov1Var = adOverlayInfoParcel.LjzdkTaiR) != null && ov1Var.VqSO4Lt;
        if (Ads_z && z2 && Ads_z4 && !z5) {
            UI_zs zsVar = this.ETXmI;
            try {
                JSONObject put = new JSONObject().put("message", "Custom close has been disabled for interstitial ads in this ad slot.").put("action", "useCustomClose");
                if (zsVar != null) {
                    zsVar.ul9uLJUM("onError", put);
                }
            } catch (JSONException unused) {
                int i = s90.whjgU;
                s90.l844Z();
            }
        }
        UI_v32 v32Var = this.LyrUgTu;
        if (v32Var != null) {
            if (!z5 && (!z2 || Ads_z4)) {
                z3 = false;
            }
            ImageButton imageButton = v32Var.ADIKda;
            if (!z3) {
                imageButton.setVisibility(0);
                return;
            }
            imageButton.setVisibility(8);
            if (((Long) scVar2.f6rOkeW(PoseTrack_tc.czBZ9f)).longValue() > 0) {
                imageButton.animate().cancel();
                imageButton.clearAnimation();
            }
        }
    }

    public final void kwUGX() {
        UI_zs zsVar;
        d12 d12Var;
        if (this.YjE2wtb2) {
            return;
        }
        this.YjE2wtb2 = true;
        UI_zs zsVar2 = this.ETXmI;
        if (zsVar2 != null) {
            this.rGxYDgGQl.removeView(zsVar2.EdgpIq());
            kYvkGUN kyvkgun = this.yzolvGg;
            if (kyvkgun != null) {
                this.ETXmI.OR3ZV9Ue((Context) kyvkgun.yzolvGg);
                this.ETXmI.eqTAAq9U7(false);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gz82Bwwv)).booleanValue() && this.ETXmI.getParent() != null) {
                    ((ViewGroup) this.ETXmI.getParent()).removeView(this.ETXmI.EdgpIq());
                }
                ViewGroup viewGroup = (ViewGroup) this.yzolvGg.ETXmI;
                View EdgpIq = this.ETXmI.EdgpIq();
                kYvkGUN kyvkgun2 = this.yzolvGg;
                viewGroup.addView(EdgpIq, kyvkgun2.AAWjF6fH, (ViewGroup.LayoutParams) kyvkgun2.QVd7WzeM);
                this.yzolvGg = null;
            } else {
                Activity activity = this.AAWjF6fH;
                if (activity.getApplicationContext() != null) {
                    this.ETXmI.OR3ZV9Ue(activity.getApplicationContext());
                }
            }
            this.ETXmI = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
            d12Var.nEZWLFa(this.rDKpR1);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.QVd7WzeM;
        if (adOverlayInfoParcel2 == null || (zsVar = adOverlayInfoParcel2.ETXmI) == null) {
            return;
        }
        hO8gI(this.QVd7WzeM.ETXmI.EdgpIq(), zsVar.nATouEU());
    }

    public final void nxY6Wnl(int i) {
        int i2;
        Activity activity = this.AAWjF6fH;
        int i3 = activity.getApplicationInfo().targetSdkVersion;
        qc qcVar = PoseTrack_tc.nCVPlxav;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (i3 < ((Integer) scVar.f6rOkeW(qcVar)).intValue() || activity.getApplicationInfo().targetSdkVersion > ((Integer) scVar2.f6rOkeW(PoseTrack_tc.E7l16)).intValue() || (i2 = Build.VERSION.SDK_INT) < ((Integer) scVar2.f6rOkeW(PoseTrack_tc.QvjT5ll)).intValue() || i2 > ((Integer) scVar2.f6rOkeW(PoseTrack_tc.ILBREiD)).intValue()) {
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable th) {
                h32.YjE2wtb2.pCMOplmOO.l844Z("AdOverlay.setRequestedOrientation", th);
            }
        }
    }

    @Override // defpackage.pm
    public final void pCMOplmOO() {
        int i;
        ov1 ov1Var;
        d12 d12Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && (d12Var = adOverlayInfoParcel.QVd7WzeM) != null) {
            d12Var.ofb4fG();
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.QVd7WzeM;
        boolean Ads_z = (adOverlayInfoParcel2 == null || (ov1Var = adOverlayInfoParcel2.LjzdkTaiR) == null || !ov1Var.wZgCypW) ? false : true;
        Window window = this.AAWjF6fH.getWindow();
        qc qcVar = PoseTrack_tc.jiev3;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            window.getDecorView().setSystemUiVisibility(true != Ads_z ? 5380 : 5894);
        } else {
            window.addFlags(1024);
            window.clearFlags(2048);
            if (Ads_z) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.aAKFOgtZF)).booleanValue() && (i = Build.VERSION.SDK_INT) <= 34 && i >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
            PoseTrack_RG1xsfDXV.VqSO4Lt(window, false);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.wphlm)).booleanValue()) {
            return;
        }
        UI_zs zsVar = this.ETXmI;
        if (zsVar != null && !zsVar.kYyJL6z()) {
            this.ETXmI.onResume();
        } else {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("The webview does not exist. Ignoring action.");
        }
    }

    public final void wG8XtF() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel != null && this.wZgCypW) {
            nxY6Wnl(adOverlayInfoParcel.qLct9R1Ik);
        }
        if (this.K9OlLG != null) {
            this.AAWjF6fH.setContentView(this.rGxYDgGQl);
            this.efpUr = true;
            this.K9OlLG.removeAllViews();
            this.K9OlLG = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.VqSO4Lt;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.VqSO4Lt = null;
        }
        this.wZgCypW = false;
    }

    public final void wZgCypW() {
        this.rDKpR1 = 3;
        Activity activity = this.AAWjF6fH;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.rj2oTU != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        UI_zs zsVar = this.ETXmI;
        if (zsVar != null) {
            zsVar.MknLd6D(null);
        }
    }

    @Override // defpackage.pm
    public final void whjgU() {
        d12 d12Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.QVd7WzeM;
        if (adOverlayInfoParcel == null || (d12Var = adOverlayInfoParcel.QVd7WzeM) == null) {
            return;
        }
        d12Var.ubMtR();
    }
}
