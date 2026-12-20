package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Graphics_b60 extends Ads_mf implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, UI_r60 {
    public static final l51 kYyJL6z;
    public final String AAWjF6fH;
    public FrameLayout ETXmI;
    public GestureDetector LjzdkTaiR;
    public final jq LyrUgTu;
    public boolean O6GpiiET;
    public UI_o50 VqSO4Lt;
    public UI_y8 qLct9R1Ik;
    public gf rGxYDgGQl;
    public View wZgCypW;
    public FrameLayout yzolvGg;
    public HashMap QVd7WzeM = new HashMap();
    public PXDHu rj2oTU = null;
    public boolean v1apS = false;
    public final int K9OlLG = ModuleDescriptor.MODULE_VERSION;

    static {
        d41 d41Var = h41.AAWjF6fH;
        Object[] objArr = {"2011", "1009", "3010"};
        PoseTrack_Ws70Ncn.YjE2wtb2(3, objArr);
        kYyJL6z = h41.LjzdkTaiR(3, objArr);
    }

    public Graphics_b60(FrameLayout frameLayout, FrameLayout frameLayout2) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2 = null;
        this.ETXmI = frameLayout;
        this.yzolvGg = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.AAWjF6fH = str;
        UI_ap apVar = h32.YjE2wtb2.wG8XtF;
        UI_sq sqVar = new UI_sq(frameLayout, this);
        View view = (View) ((WeakReference) sqVar.ADIKda).get();
        ViewTreeObserver viewTreeObserver3 = (view == null || (viewTreeObserver3 = view.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            sqVar.zPZt4ZDH(viewTreeObserver3);
        }
        UI_tq tqVar = new UI_tq(frameLayout, this);
        View view2 = (View) ((WeakReference) tqVar.ADIKda).get();
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            tqVar.zPZt4ZDH(viewTreeObserver2);
        }
        this.LyrUgTu = kq.UgSSdblux;
        this.qLct9R1Ik = new UI_y8(this.ETXmI.getContext(), this.ETXmI);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    @Override // defpackage.UI_r60
    public final synchronized Map AAWjF6fH() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.nf
    public final synchronized void ETXmI() {
        try {
            if (this.v1apS) {
                return;
            }
            UI_o50 o50Var = this.VqSO4Lt;
            if (o50Var != null) {
                o50Var.qLct9R1Ik(this);
                this.VqSO4Lt = null;
            }
            this.QVd7WzeM.clear();
            this.ETXmI.removeAllViews();
            this.yzolvGg.removeAllViews();
            this.QVd7WzeM = null;
            this.ETXmI = null;
            this.yzolvGg = null;
            this.wZgCypW = null;
            this.qLct9R1Ik = null;
            this.v1apS = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.UI_r60
    public final synchronized Map HFMOOd6dn() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.UI_r60
    public final synchronized JSONObject K9OlLG() {
        JSONObject ezDzCv6;
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.ETXmI;
        Map HFMOOd6dn = HFMOOd6dn();
        Map AAWjF6fH = AAWjF6fH();
        synchronized (o50Var) {
            ezDzCv6 = o50Var.LyrUgTu.ezDzCv6(frameLayout, HFMOOd6dn, AAWjF6fH, o50Var.QVd7WzeM());
        }
        return ezDzCv6;
    }

    @Override // defpackage.UI_r60
    public final synchronized void MknLd6D(String str, View view) {
        if (!this.v1apS) {
            HashMap hashMap = this.QVd7WzeM;
            if (view == null) {
                hashMap.remove(str);
                return;
            }
            hashMap.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (EffectDef_sZJ9jWcP.nccOKIk2y(this.K9OlLG)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // defpackage.UI_r60
    public final FrameLayout Q6NpCu() {
        return this.yzolvGg;
    }

    @Override // defpackage.UI_r60
    public final synchronized String QVd7WzeM() {
        return this.AAWjF6fH;
    }

    public final synchronized void RWmEqU2p(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.yzolvGg.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.yzolvGg.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] decode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(decode, 0, decode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException unused) {
                        s90.AAWjF6fH(5);
                    }
                }
            }
            this.yzolvGg.addView(frameLayout);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.UI_r60
    public final /* synthetic */ View VyNX2() {
        return this.ETXmI;
    }

    @Override // defpackage.nf
    public final synchronized void X9AvorPge(PXDHu pXDHu, String str) {
        MknLd6D(str, (View) Pb4JcqXq.VyNX2(pXDHu));
    }

    @Override // defpackage.nf
    public final void a38pU(PXDHu pXDHu) {
        onTouch(this.ETXmI, (MotionEvent) Pb4JcqXq.VyNX2(pXDHu));
    }

    @Override // defpackage.nf
    public final synchronized PXDHu efpUr(String str) {
        return new Pb4JcqXq(vnhhF08tq(str));
    }

    @Override // defpackage.UI_r60
    public final UI_y8 ezDzCv6() {
        return this.qLct9R1Ik;
    }

    @Override // defpackage.nf
    public final synchronized void hRCPsn(PXDHu pXDHu) {
        UI_o50 o50Var = this.VqSO4Lt;
        View view = (View) Pb4JcqXq.VyNX2(pXDHu);
        synchronized (o50Var) {
            o50Var.LyrUgTu.whjgU(view);
        }
    }

    @Override // defpackage.nf
    public final synchronized void jLEBeR(PXDHu pXDHu) {
        if (this.v1apS) {
            return;
        }
        this.rj2oTU = pXDHu;
    }

    public final synchronized void kwUGX() {
        int u7AVZt5;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
            UI_o50 o50Var = this.VqSO4Lt;
            synchronized (o50Var) {
                u7AVZt5 = o50Var.LyrUgTu.u7AVZt5();
            }
            if (u7AVZt5 != 0) {
                this.LjzdkTaiR = new GestureDetector(this.ETXmI.getContext(), new g60(this.VqSO4Lt, this));
            }
        }
    }

    @Override // defpackage.UI_r60
    public final PXDHu nRQYckxJL() {
        return this.rj2oTU;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        boolean Nz1TwXGk;
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var != null) {
            synchronized (o50Var) {
                Nz1TwXGk = o50Var.LyrUgTu.Nz1TwXGk();
            }
            if (Nz1TwXGk) {
                UI_o50 o50Var2 = this.VqSO4Lt;
                synchronized (o50Var2) {
                    o50Var2.LyrUgTu.LyrUgTu();
                }
                this.VqSO4Lt.rj2oTU(view, this.ETXmI, HFMOOd6dn(), AAWjF6fH(), false);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var != null) {
            FrameLayout frameLayout = this.ETXmI;
            o50Var.rGxYDgGQl(frameLayout, HFMOOd6dn(), AAWjF6fH(), UI_o50.ul9uLJUM(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var != null) {
            FrameLayout frameLayout = this.ETXmI;
            o50Var.rGxYDgGQl(frameLayout, HFMOOd6dn(), AAWjF6fH(), UI_o50.ul9uLJUM(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        int u7AVZt5;
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var != null) {
            FrameLayout frameLayout = this.ETXmI;
            synchronized (o50Var) {
                o50Var.LyrUgTu.v1apS(frameLayout, motionEvent);
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue() && this.LjzdkTaiR != null) {
                UI_o50 o50Var2 = this.VqSO4Lt;
                synchronized (o50Var2) {
                    u7AVZt5 = o50Var2.LyrUgTu.u7AVZt5();
                }
                if (u7AVZt5 != 0) {
                    this.LjzdkTaiR.onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // defpackage.UI_r60
    public final synchronized Map pCMOplmOO() {
        return null;
    }

    @Override // defpackage.nf
    public final synchronized void pEOZpdvmo(PXDHu pXDHu) {
        if (this.v1apS) {
            return;
        }
        Object VyNX2 = Pb4JcqXq.VyNX2(pXDHu);
        if (!(VyNX2 instanceof UI_o50)) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Not an instance Ads_of native engine. This Net_is most likely a transient error");
            return;
        }
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var != null) {
            o50Var.qLct9R1Ik(this);
        }
        synchronized (this) {
            this.LyrUgTu.execute(new UI_n50(1, this));
            UI_o50 o50Var2 = (UI_o50) VyNX2;
            this.VqSO4Lt = o50Var2;
            o50Var2.VqSO4Lt(this);
            this.VqSO4Lt.UgSSdblux(this.ETXmI);
            UI_o50 o50Var3 = this.VqSO4Lt;
            FrameLayout frameLayout = this.yzolvGg;
            le0 QVd7WzeM = o50Var3.yzolvGg.QVd7WzeM();
            if (o50Var3.K9OlLG.ezDzCv6() && QVd7WzeM != null && frameLayout != null) {
                UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
                MLInfer_pr0 pr0Var = QVd7WzeM.f6rOkeW;
                apVar.getClass();
                UI_ap.VqSO4Lt(new UI_qs(pr0Var, 15, frameLayout));
            }
            if (this.O6GpiiET) {
                s50 s50Var = this.VqSO4Lt.rDKpR1;
                gf gfVar = this.rGxYDgGQl;
                synchronized (s50Var) {
                    s50Var.f6rOkeW = gfVar;
                }
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Y9dQek)).booleanValue() && !TextUtils.isEmpty(this.VqSO4Lt.K9OlLG.l844Z())) {
                RWmEqU2p(this.VqSO4Lt.K9OlLG.l844Z());
            }
            kwUGX();
        }
    }

    @Override // defpackage.UI_r60
    public final synchronized JSONObject qLct9R1Ik() {
        JSONObject ETXmI;
        UI_o50 o50Var = this.VqSO4Lt;
        if (o50Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.ETXmI;
        Map HFMOOd6dn = HFMOOd6dn();
        Map AAWjF6fH = AAWjF6fH();
        synchronized (o50Var) {
            ETXmI = o50Var.LyrUgTu.ETXmI(frameLayout, HFMOOd6dn, AAWjF6fH, o50Var.QVd7WzeM());
        }
        return ETXmI;
    }

    @Override // defpackage.nf
    public final synchronized void rHZZw(Pb4JcqXq pb4JcqXq, int i) {
    }

    @Override // defpackage.UI_r60
    public final synchronized View vnhhF08tq(String str) {
        WeakReference weakReference;
        if (!this.v1apS && (weakReference = (WeakReference) this.QVd7WzeM.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.nf
    public final synchronized void y5Wb1RRUB(gf gfVar) {
        if (!this.v1apS) {
            this.O6GpiiET = true;
            this.rGxYDgGQl = gfVar;
            UI_o50 o50Var = this.VqSO4Lt;
            if (o50Var != null) {
                s50 s50Var = o50Var.rDKpR1;
                synchronized (s50Var) {
                    s50Var.f6rOkeW = gfVar;
                }
            }
        }
    }
}
