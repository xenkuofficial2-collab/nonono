package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class UI_o50 extends xy {
    public static final l51 IexGxNR;
    public final Executor ETXmI;
    public final Context JDp16;
    public final w50 K9OlLG;
    public UI_r60 LjzdkTaiR;
    public final UI_x50 LyrUgTu;
    public final ArrayList Nz1TwXGk;
    public final jr1 O6GpiiET;
    public final y50 VqSO4Lt;
    public final UI_c6 YjE2wtb2;
    public boolean efpUr;
    public final HashMap j8bBm6Bc;
    public boolean kYyJL6z;
    public final ih0 lfEweIeJ;
    public boolean nccOKIk2y;
    public final jr1 qLct9R1Ik;
    public final s50 rDKpR1;
    public final jr1 rGxYDgGQl;
    public final jr1 rj2oTU;
    public boolean u7AVZt5;
    public final jr1 v1apS;
    public final vQk05GH wDcZsq;
    public final kp wG8XtF;
    public final UI_d60 wZgCypW;
    public final UI_u50 yzolvGg;

    static {
        d41 d41Var = h41.AAWjF6fH;
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        PoseTrack_Ws70Ncn.YjE2wtb2(6, objArr);
        IexGxNR = h41.LjzdkTaiR(6, objArr);
    }

    public UI_o50(PoseTrack_d2cKHXQx d2ckhxqx, Executor executor, UI_u50 u50Var, UI_x50 x50Var, UI_d60 d60Var, w50 w50Var, y50 y50Var, jr1 jr1Var, jr1 jr1Var2, jr1 jr1Var3, jr1 jr1Var4, jr1 jr1Var5, kp kpVar, UI_c6 c6Var, vQk05GH vqk05gh, Context context, s50 s50Var, ih0 ih0Var) {
        super(d2ckhxqx);
        this.ETXmI = executor;
        this.yzolvGg = u50Var;
        this.LyrUgTu = x50Var;
        this.wZgCypW = d60Var;
        this.K9OlLG = w50Var;
        this.VqSO4Lt = y50Var;
        this.qLct9R1Ik = jr1Var;
        this.rj2oTU = jr1Var2;
        this.rGxYDgGQl = jr1Var3;
        this.O6GpiiET = jr1Var4;
        this.v1apS = jr1Var5;
        this.wG8XtF = kpVar;
        this.YjE2wtb2 = c6Var;
        this.wDcZsq = vqk05gh;
        this.JDp16 = context;
        this.rDKpR1 = s50Var;
        this.lfEweIeJ = ih0Var;
        this.j8bBm6Bc = new HashMap();
        this.Nz1TwXGk = new ArrayList();
    }

    public static boolean ul9uLJUM(View view) {
        qc qcVar = PoseTrack_tc.G8oeKjbx;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        long vnhhF08tq = UI_d22.vnhhF08tq(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            return vnhhF08tq >= ((long) ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.mYDcoeFTo)).intValue());
        }
        return false;
    }

    public final synchronized void AAWjF6fH(View view, Map map, Map map2) {
        View view2;
        if (!this.nccOKIk2y) {
            synchronized (this) {
                if (map != null) {
                    try {
                        l51 l51Var = IexGxNR;
                        int i = l51Var.ETXmI;
                        int i2 = 0;
                        while (i2 < i) {
                            WeakReference weakReference = (WeakReference) map.get((String) l51Var.get(i2));
                            i2++;
                            if (weakReference != null) {
                                view2 = (View) weakReference.get();
                            }
                        }
                    } finally {
                    }
                }
                view2 = null;
                if (view2 != null) {
                    qc qcVar = PoseTrack_tc.abfa99w;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        Rect rect = new Rect();
                        if (view2.getGlobalVisibleRect(rect, new Point()) && view2.getHeight() == rect.height() && view2.getWidth() == rect.width()) {
                            this.LyrUgTu.rj2oTU(view, map, map2, QVd7WzeM());
                            this.nccOKIk2y = true;
                        }
                    } else {
                        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xqv9LS)).booleanValue()) {
                            qc qcVar2 = PoseTrack_tc.nntB6;
                            if (((Float) g5Var.ezDzCv6.f6rOkeW(qcVar2)).floatValue() > 0.0d) {
                                double floatValue = ((Float) g5Var.ezDzCv6.f6rOkeW(qcVar2)).floatValue();
                                if (view2.getGlobalVisibleRect(new Rect(), new Point())) {
                                    if (r4.height() * r4.width() >= view2.getHeight() * view2.getWidth() * (floatValue / 100.0d)) {
                                        this.LyrUgTu.rj2oTU(view, map, map2, QVd7WzeM());
                                        this.nccOKIk2y = true;
                                    }
                                }
                            }
                        } else if (ul9uLJUM(view2)) {
                            this.LyrUgTu.rj2oTU(view, map, map2, QVd7WzeM());
                            this.nccOKIk2y = true;
                        }
                    }
                }
            }
        }
    }

    public final synchronized void ADIKda(View view, Map map, Map map2) {
        this.wZgCypW.f6rOkeW(this.LjzdkTaiR);
        this.LyrUgTu.rGxYDgGQl(view, map, map2, QVd7WzeM());
        this.u7AVZt5 = true;
    }

    public final void ETXmI() {
        h2YQEP h2yqep;
        int i = 1;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue()) {
            l844Z("Google", true);
            return;
        }
        UI_u50 u50Var = this.yzolvGg;
        synchronized (u50Var) {
            h2yqep = u50Var.yzolvGg;
        }
        if (h2yqep == null) {
            return;
        }
        UI_c30 c30Var = new UI_c30(i, this);
        h2yqep.l844Z(new Ads_z71(h2yqep, 0, c30Var), this.ETXmI);
    }

    public final synchronized void HFMOOd6dn(UI_r60 r60Var) {
        Iterator<String> keys;
        View view;
        UI_a6 a6Var;
        try {
            if (!this.kYyJL6z) {
                this.LjzdkTaiR = r60Var;
                UI_d60 d60Var = this.wZgCypW;
                d60Var.HFMOOd6dn.execute(new UI_qs(d60Var, 10, r60Var));
                this.LyrUgTu.f6rOkeW(r60Var.VyNX2(), r60Var.AAWjF6fH(), r60Var.pCMOplmOO(), r60Var, r60Var);
                qc qcVar = PoseTrack_tc.TPBS1O;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && (a6Var = this.YjE2wtb2.whjgU) != null) {
                    a6Var.HFMOOd6dn(r60Var.VyNX2());
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nEZWLFa)).booleanValue()) {
                    zm0 zm0Var = this.whjgU;
                    if (zm0Var.JYycKj && (keys = zm0Var.OR3ZV9Ue.keys()) != null) {
                        while (keys.hasNext()) {
                            String next = keys.next();
                            UI_r60 r60Var2 = this.LjzdkTaiR;
                            WeakReference weakReference = r60Var2 == null ? null : (WeakReference) r60Var2.HFMOOd6dn().get(next);
                            this.j8bBm6Bc.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                UI_y8 y8Var = new UI_y8(this.JDp16, view);
                                this.Nz1TwXGk.add(y8Var);
                                y8Var.rGxYDgGQl.add(new l50(this, next));
                                y8Var.ul9uLJUM(3);
                            }
                        }
                    }
                }
                if (r60Var.ezDzCv6() != null) {
                    UI_y8 ezDzCv6 = r60Var.ezDzCv6();
                    ezDzCv6.rGxYDgGQl.add(this.wG8XtF);
                    ezDzCv6.ul9uLJUM(3);
                }
            }
        } finally {
        }
    }

    public final synchronized boolean K9OlLG(Bundle bundle) {
        if (this.u7AVZt5) {
            return true;
        }
        boolean O6GpiiET = this.LyrUgTu.O6GpiiET(bundle);
        this.u7AVZt5 = O6GpiiET;
        return O6GpiiET;
    }

    public final void LyrUgTu(View view, le0 le0Var) {
        UI_zs AAWjF6fH = this.yzolvGg.AAWjF6fH();
        if (!this.K9OlLG.ezDzCv6() || le0Var == null || AAWjF6fH == null || view == null) {
            return;
        }
        UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
        MLInfer_pr0 pr0Var = le0Var.f6rOkeW;
        apVar.getClass();
        UI_ap.AAWjF6fH(pr0Var, view);
    }

    public final synchronized ImageView.ScaleType QVd7WzeM() {
        UI_r60 r60Var = this.LjzdkTaiR;
        if (r60Var == null) {
            int i = s90.whjgU;
            s90.ezDzCv6("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        PXDHu nRQYckxJL = r60Var.nRQYckxJL();
        if (nRQYckxJL != null) {
            return (ImageView.ScaleType) Pb4JcqXq.VyNX2(nRQYckxJL);
        }
        return UI_d60.QVd7WzeM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void UgSSdblux(View view) {
        pq pqVar;
        UI_u50 u50Var = this.yzolvGg;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue() || u50Var.VqSO4Lt() == 3) {
            LyrUgTu(view, u50Var.QVd7WzeM());
            return;
        }
        synchronized (u50Var) {
            pqVar = u50Var.LyrUgTu;
        }
        if (pqVar == null) {
            return;
        }
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5((Object) this, (Object) view, false);
        pqVar.l844Z(new Ads_z71((Object) pqVar, (int) (0 == true ? 1 : 0), (Object) rzxh6a5), this.ETXmI);
    }

    public final synchronized void VqSO4Lt(UI_r60 r60Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QEqajtNvz)).booleanValue()) {
            UI_d22.ETXmI.post(new UI_qs(this, 8, r60Var));
        } else {
            HFMOOd6dn(r60Var);
        }
    }

    public final synchronized void ezDzCv6(View view, int i) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
            UI_r60 r60Var = this.LjzdkTaiR;
            if (r60Var != null) {
                this.ETXmI.execute(new UI_ns5W4r(this, view, r60Var instanceof UI_a60, i));
            } else {
                int i2 = s90.whjgU;
                s90.ezDzCv6("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            }
        }
    }

    @Override // defpackage.xy
    public final void f6rOkeW() {
        m50 m50Var = new m50(this, 1);
        Executor executor = this.ETXmI;
        executor.execute(m50Var);
        if (this.yzolvGg.VqSO4Lt() != 7) {
            UI_x50 x50Var = this.LyrUgTu;
            Objects.requireNonNull(x50Var);
            executor.execute(new UI_n50(0, x50Var));
        }
        super.f6rOkeW();
    }

    public final le0 l844Z(String str, boolean Ads_z) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        int i2;
        h32 h32Var;
        le0 le0Var;
        w50 w50Var = this.K9OlLG;
        if (w50Var.ezDzCv6() && !TextUtils.isEmpty(str)) {
            UI_u50 u50Var = this.yzolvGg;
            UI_zs AAWjF6fH = u50Var.AAWjF6fH();
            UI_zs pCMOplmOO = u50Var.pCMOplmOO();
            if (AAWjF6fH == null && pCMOplmOO == null) {
                int i3 = s90.whjgU;
                s90.HFMOOd6dn("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            w50Var.UgSSdblux();
            int Nz1TwXGk = w50Var.UgSSdblux().Nz1TwXGk();
            int i4 = Nz1TwXGk - 1;
            if (i4 != 0) {
                if (i4 != 1) {
                    String str3 = Nz1TwXGk != 1 ? Nz1TwXGk != 2 ? "UNKNOWN" : "DISPLAY" : "VIDEO";
                    String LyrUgTu = lwH0w.LyrUgTu("Unknown omid media type: ", str3, ". Not initializing Omid.", new StringBuilder(str3.length() + 49));
                    int i5 = s90.whjgU;
                    s90.HFMOOd6dn(LyrUgTu);
                    return null;
                }
                if (AAWjF6fH == null) {
                    int i6 = s90.whjgU;
                    s90.HFMOOd6dn("Omid media type was display but there was Ads_no display webview.");
                    return null;
                }
                z3 = false;
                z2 = true;
            } else if (pCMOplmOO != null) {
                z2 = false;
                z3 = true;
            } else {
                int i7 = s90.whjgU;
                s90.HFMOOd6dn("Omid media type was video but there was Ads_no video webview.");
            }
            if (z2) {
                str2 = null;
            } else if (z3) {
                str2 = "javascript";
                AAWjF6fH = pCMOplmOO;
            } else {
                AAWjF6fH = null;
                str2 = null;
            }
            if (AAWjF6fH == null) {
                int Ads_i8 = s90.whjgU;
                s90.HFMOOd6dn("Webview Net_is null in InternalNativeAd");
                return null;
            }
            Context context = this.JDp16;
            h32 h32Var2 = h32.YjE2wtb2;
            h32Var2.kYyJL6z.getClass();
            if (!UI_ap.ul9uLJUM(context)) {
                int UI_i9 = s90.whjgU;
                s90.HFMOOd6dn("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            vQk05GH vqk05gh = this.wDcZsq;
            int i10 = vqk05gh.AAWjF6fH;
            int i11 = vqk05gh.QVd7WzeM;
            StringBuilder sb = new StringBuilder(np0.ezDzCv6(i10, 1) + String.valueOf(i11).length());
            sb.append(i10);
            sb.append(".");
            sb.append(i11);
            String sb2 = sb.toString();
            if (z3) {
                i2 = 3;
                i = 2;
            } else {
                i = u50Var.VqSO4Lt() == 3 ? 4 : 3;
                i2 = 2;
            }
            UI_ap apVar = h32Var2.kYyJL6z;
            WebView f6rOkeW = AAWjF6fH.f6rOkeW();
            String str4 = this.whjgU.RJNeFuOXC;
            apVar.getClass();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue() && Timeline_xc1.pCMOplmOO.AAWjF6fH) {
                h32Var = h32Var2;
                le0Var = (le0) UI_ap.K9OlLG(new GLRender_LGOwEirfL(str, sb2, str2, i2, f6rOkeW, str4, i));
            } else {
                h32Var = h32Var2;
                le0Var = null;
            }
            if (le0Var == null) {
                int i12 = s90.whjgU;
                s90.HFMOOd6dn("Failed to create omid session in InternalNativeAd");
                return null;
            }
            synchronized (u50Var) {
                u50Var.ETXmI = le0Var;
            }
            AAWjF6fH.KGq6Kc274(le0Var);
            if (z3) {
                MLInfer_pr0 pr0Var = le0Var.f6rOkeW;
                if (pCMOplmOO != null) {
                    View EdgpIq = pCMOplmOO.EdgpIq();
                    h32Var.kYyJL6z.getClass();
                    UI_ap.AAWjF6fH(pr0Var, EdgpIq);
                }
                this.efpUr = true;
            }
            if (Ads_z) {
                UI_ap apVar2 = h32Var.kYyJL6z;
                MLInfer_pr0 pr0Var2 = le0Var.f6rOkeW;
                apVar2.getClass();
                UI_ap.pCMOplmOO(pr0Var2);
                AAWjF6fH.ezDzCv6("onSdkLoaded", new KSuEbfVb(0));
            }
            return le0Var;
        }
        return null;
    }

    public final void pCMOplmOO(UI_r60 r60Var) {
        View VyNX2 = r60Var.VyNX2();
        r60Var.HFMOOd6dn();
        this.LyrUgTu.AAWjF6fH(VyNX2);
        if (r60Var.Q6NpCu() != null) {
            r60Var.Q6NpCu().setClickable(false);
            r60Var.Q6NpCu().removeAllViews();
        }
        if (r60Var.ezDzCv6() != null) {
            UI_y8 ezDzCv6 = r60Var.ezDzCv6();
            ezDzCv6.rGxYDgGQl.remove(this.wG8XtF);
        }
        this.LjzdkTaiR = null;
    }

    public final synchronized void qLct9R1Ik(UI_r60 r60Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QEqajtNvz)).booleanValue()) {
            UI_d22.ETXmI.post(new UI_ut(this, 7, r60Var));
        } else {
            pCMOplmOO(r60Var);
        }
    }

    public final synchronized void rGxYDgGQl(View view, Map map, Map map2, boolean Ads_z) {
        if (this.u7AVZt5) {
            AAWjF6fH(view, map, map2);
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nEZWLFa)).booleanValue() && this.whjgU.JYycKj) {
            HashMap hashMap = this.j8bBm6Bc;
            Iterator it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                if (!((Boolean) hashMap.get((String) it.next())).booleanValue()) {
                    break;
                }
            }
        }
        if (Ads_z) {
            ADIKda(view, map, map2);
            AAWjF6fH(view, map, map2);
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.a1ONs04vw)).booleanValue() && map != null) {
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view2 != null && ul9uLJUM(view2)) {
                    ADIKda(view, map, map2);
                    return;
                }
            }
        }
    }

    public final synchronized void rj2oTU(View view, View view2, Map map, Map map2, boolean Ads_z) {
        UI_zs pCMOplmOO;
        UI_k60 k60Var;
        UI_d60 d60Var = this.wZgCypW;
        UI_r60 r60Var = this.LjzdkTaiR;
        if (r60Var != null && (k60Var = d60Var.l844Z) != null && r60Var.Q6NpCu() != null && d60Var.ezDzCv6.f6rOkeW()) {
            try {
                r60Var.Q6NpCu().addView(k60Var.f6rOkeW());
            } catch (ht unused) {
                s90.whjgU();
            }
        }
        this.LyrUgTu.pCMOplmOO(view, view2, map, map2, Ads_z, QVd7WzeM());
        if (this.efpUr) {
            UI_u50 u50Var = this.yzolvGg;
            if (u50Var.pCMOplmOO() != null && (pCMOplmOO = u50Var.pCMOplmOO()) != null) {
                pCMOplmOO.ezDzCv6("onSdkAdUserInteractionClick", new KSuEbfVb(0));
            }
        }
    }

    public final synchronized void wZgCypW() {
        this.kYyJL6z = true;
        this.ETXmI.execute(new m50(this, 0));
        u10 u10Var = this.ezDzCv6;
        u10Var.getClass();
        u10Var.jjkMY231E(new xPgZWIjS(null, 4));
    }
}
