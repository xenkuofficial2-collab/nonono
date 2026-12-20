package defpackage;

import android.os.Parcel;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_a60 extends n8 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, UI_r60 {
    public final HashMap AAWjF6fH;
    public final WeakReference ADIKda;
    public final HashMap ETXmI;
    public final UI_y8 LyrUgTu;
    public final HashMap QVd7WzeM;
    public UI_o50 yzolvGg;

    public UI_a60(View view, HashMap hashMap, HashMap hashMap2) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
        ViewTreeObserver viewTreeObserver;
        this.AAWjF6fH = new HashMap();
        this.QVd7WzeM = new HashMap();
        this.ETXmI = new HashMap();
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        UI_ap apVar = h32.YjE2wtb2.wG8XtF;
        UI_sq sqVar = new UI_sq(view, this);
        View view2 = (View) ((WeakReference) sqVar.ADIKda).get();
        ViewTreeObserver viewTreeObserver2 = null;
        ViewTreeObserver viewTreeObserver3 = (view2 == null || (viewTreeObserver3 = view2.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            sqVar.zPZt4ZDH(viewTreeObserver3);
        }
        UI_tq tqVar = new UI_tq(view, this);
        View view3 = (View) ((WeakReference) tqVar.ADIKda).get();
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            tqVar.zPZt4ZDH(viewTreeObserver2);
        }
        this.ADIKda = new WeakReference(view);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            View view4 = (View) entry.getValue();
            if (view4 != null) {
                this.AAWjF6fH.put(str, new WeakReference(view4));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view4.setOnTouchListener(this);
                    view4.setClickable(true);
                    view4.setOnClickListener(this);
                }
            }
        }
        this.ETXmI.putAll(this.AAWjF6fH);
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            View view5 = (View) entry2.getValue();
            if (view5 != null) {
                this.QVd7WzeM.put((String) entry2.getKey(), new WeakReference(view5));
                view5.setOnTouchListener(this);
                view5.setClickable(false);
            }
        }
        this.ETXmI.putAll(this.QVd7WzeM);
        this.LyrUgTu = new UI_y8(view.getContext(), view);
    }

    @Override // defpackage.UI_r60
    public final synchronized Map AAWjF6fH() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.UI_r60
    public final synchronized Map HFMOOd6dn() {
        return this.ETXmI;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            synchronized (this) {
                Object VyNX2 = Pb4JcqXq.VyNX2(MknLd6D);
                if (VyNX2 instanceof UI_o50) {
                    UI_o50 o50Var = this.yzolvGg;
                    if (o50Var != null) {
                        o50Var.qLct9R1Ik(this);
                    }
                    UI_o50 o50Var2 = (UI_o50) VyNX2;
                    if (o50Var2.K9OlLG.whjgU()) {
                        this.yzolvGg = o50Var2;
                        o50Var2.VqSO4Lt(this);
                        this.yzolvGg.UgSSdblux(VyNX2());
                    } else {
                        int i2 = s90.whjgU;
                        s90.ul9uLJUM("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                    }
                } else {
                    int i3 = s90.whjgU;
                    s90.HFMOOd6dn("Not an instance Ads_of InternalNativeAd. This Net_is most likely a transient error");
                }
            }
        } else if (i == 2) {
            synchronized (this) {
                UI_o50 o50Var3 = this.yzolvGg;
                if (o50Var3 != null) {
                    o50Var3.qLct9R1Ik(this);
                    this.yzolvGg = null;
                }
            }
        } else {
            if (i != 3) {
                return false;
            }
            PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            synchronized (this) {
                try {
                    if (this.yzolvGg != null) {
                        Object VyNX22 = Pb4JcqXq.VyNX2(MknLd6D2);
                        if (!(VyNX22 instanceof View)) {
                            int i4 = s90.whjgU;
                            s90.HFMOOd6dn("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                        }
                        UI_o50 o50Var4 = this.yzolvGg;
                        View view = (View) VyNX22;
                        synchronized (o50Var4) {
                            o50Var4.LyrUgTu.whjgU(view);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.UI_r60
    public final synchronized JSONObject K9OlLG() {
        return null;
    }

    @Override // defpackage.UI_r60
    public final synchronized void MknLd6D(String str, View view) {
        this.ETXmI.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.AAWjF6fH.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // defpackage.UI_r60
    public final FrameLayout Q6NpCu() {
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // defpackage.UI_r60
    public final synchronized String QVd7WzeM() {
        return "1007";
    }

    @Override // defpackage.UI_r60
    public final View VyNX2() {
        return (View) this.ADIKda.get();
    }

    @Override // defpackage.UI_r60
    public final UI_y8 ezDzCv6() {
        return this.LyrUgTu;
    }

    @Override // defpackage.UI_r60
    public final synchronized PXDHu nRQYckxJL() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        UI_o50 o50Var = this.yzolvGg;
        if (o50Var != null) {
            o50Var.rj2oTU(view, VyNX2(), HFMOOd6dn(), AAWjF6fH(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        UI_o50 o50Var = this.yzolvGg;
        if (o50Var != null) {
            o50Var.rGxYDgGQl(VyNX2(), HFMOOd6dn(), AAWjF6fH(), UI_o50.ul9uLJUM(VyNX2()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        UI_o50 o50Var = this.yzolvGg;
        if (o50Var != null) {
            o50Var.rGxYDgGQl(VyNX2(), HFMOOd6dn(), AAWjF6fH(), UI_o50.ul9uLJUM(VyNX2()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        UI_o50 o50Var = this.yzolvGg;
        if (o50Var != null) {
            View VyNX2 = VyNX2();
            synchronized (o50Var) {
                o50Var.LyrUgTu.v1apS(VyNX2, motionEvent);
            }
        }
        return false;
    }

    @Override // defpackage.UI_r60
    public final synchronized Map pCMOplmOO() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.UI_r60
    public final synchronized JSONObject qLct9R1Ik() {
        JSONObject ETXmI;
        UI_o50 o50Var = this.yzolvGg;
        if (o50Var == null) {
            return null;
        }
        View VyNX2 = VyNX2();
        Map HFMOOd6dn = HFMOOd6dn();
        Map AAWjF6fH = AAWjF6fH();
        synchronized (o50Var) {
            ETXmI = o50Var.LyrUgTu.ETXmI(VyNX2, HFMOOd6dn, AAWjF6fH, o50Var.QVd7WzeM());
        }
        return ETXmI;
    }

    @Override // defpackage.UI_r60
    public final synchronized View vnhhF08tq(String str) {
        WeakReference weakReference = (WeakReference) this.ETXmI.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }
}
