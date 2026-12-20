package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class UI_p70 extends n8 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, IInterface {
    public x90 AAWjF6fH;
    public View ADIKda;
    public boolean ETXmI;
    public UI_o50 QVd7WzeM;
    public boolean yzolvGg;

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        s50 s50Var;
        x90 x90Var = null;
        r5 = null;
        r5 = null;
        gf gfVar = null;
        fi fiVar = null;
        if (i == 3) {
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            if (this.ETXmI) {
                int i2 = s90.whjgU;
                s90.ul9uLJUM("getVideoController: Instream ad should not be used after destroyed");
            } else {
                x90Var = this.AAWjF6fH;
            }
            parcel2.writeNoException();
            o8.l844Z(parcel2, x90Var);
        } else if (i == 4) {
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            RWmEqU2p();
            UI_o50 o50Var = this.QVd7WzeM;
            if (o50Var != null) {
                o50Var.wZgCypW();
            }
            this.QVd7WzeM = null;
            this.ADIKda = null;
            this.AAWjF6fH = null;
            this.ETXmI = true;
            parcel2.writeNoException();
        } else if (i == 5) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                fiVar = queryLocalInterface instanceof fi ? (fi) queryLocalInterface : new ei(readStrongBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback", 4);
            }
            o8.UgSSdblux(parcel);
            kwUGX(MknLd6D, fiVar);
            parcel2.writeNoException();
        } else if (i == 6) {
            PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            kwUGX(MknLd6D2, new o70("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback"));
            parcel2.writeNoException();
        } else {
            if (i != 7) {
                return false;
            }
            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
            if (this.ETXmI) {
                int i3 = s90.whjgU;
                s90.ul9uLJUM("getVideoController: Instream ad should not be used after destroyed");
            } else {
                UI_o50 o50Var2 = this.QVd7WzeM;
                if (o50Var2 != null && (s50Var = o50Var2.rDKpR1) != null) {
                    synchronized (s50Var) {
                        gfVar = s50Var.f6rOkeW;
                    }
                }
            }
            parcel2.writeNoException();
            o8.l844Z(parcel2, gfVar);
        }
        return true;
    }

    public final void RWmEqU2p() {
        View view = this.ADIKda;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.ADIKda);
        }
    }

    public final void hO8gI() {
        View view;
        UI_o50 o50Var = this.QVd7WzeM;
        if (o50Var == null || (view = this.ADIKda) == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        o50Var.rGxYDgGQl(view, map, map, UI_o50.ul9uLJUM(view));
    }

    public final void kwUGX(PXDHu pXDHu, fi fiVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        if (this.ETXmI) {
            int i = s90.whjgU;
            s90.ul9uLJUM("Instream ad can not be shown after destroy().");
            try {
                fiVar.v1apS(2);
                return;
            } catch (RemoteException e) {
                int i2 = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
                return;
            }
        }
        View view = this.ADIKda;
        if (view == null || this.AAWjF6fH == null) {
            String str = view == null ? "can not get video view." : "can not get video controller.";
            int i3 = s90.whjgU;
            s90.ul9uLJUM("Instream internal error: ".concat(str));
            try {
                fiVar.v1apS(0);
                return;
            } catch (RemoteException e2) {
                int i4 = s90.whjgU;
                s90.ADIKda(e2, "#007 Could not call remote method.");
                return;
            }
        }
        if (this.yzolvGg) {
            int i5 = s90.whjgU;
            s90.ul9uLJUM("Instream ad should not be used again.");
            try {
                fiVar.v1apS(1);
                return;
            } catch (RemoteException e3) {
                int i6 = s90.whjgU;
                s90.ADIKda(e3, "#007 Could not call remote method.");
                return;
            }
        }
        this.yzolvGg = true;
        RWmEqU2p();
        ((ViewGroup) Pb4JcqXq.VyNX2(pXDHu)).addView(this.ADIKda, new ViewGroup.LayoutParams(-1, -1));
        UI_ap apVar = h32.YjE2wtb2.wG8XtF;
        UI_sq sqVar = new UI_sq(this.ADIKda, this);
        View view2 = (View) ((WeakReference) sqVar.ADIKda).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            sqVar.zPZt4ZDH(viewTreeObserver);
        }
        UI_tq tqVar = new UI_tq(this.ADIKda, this);
        View view3 = (View) ((WeakReference) tqVar.ADIKda).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            tqVar.zPZt4ZDH(viewTreeObserver3);
        }
        hO8gI();
        try {
            fiVar.whjgU();
        } catch (RemoteException e4) {
            int i7 = s90.whjgU;
            s90.ADIKda(e4, "#007 Could not call remote method.");
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        hO8gI();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        hO8gI();
    }
}
