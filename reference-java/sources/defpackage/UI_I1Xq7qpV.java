package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAd;

/* loaded from: classes2.dex */
public final class UI_I1Xq7qpV extends FrameLayout {
    public final nf AAWjF6fH;
    public final FrameLayout ADIKda;

    public UI_I1Xq7qpV(Context context) {
        super(context);
        nf nfVar;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.ADIKda = frameLayout;
        if (isInEditMode()) {
            nfVar = null;
        } else {
            t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
            Context context2 = frameLayout.getContext();
            t1Var.getClass();
            nfVar = (nf) new UI_c1(t1Var, this, frameLayout, context2).ul9uLJUM(context2, false);
        }
        this.AAWjF6fH = nfVar;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.ADIKda);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.ADIKda;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nf nfVar = this.AAWjF6fH;
        if (nfVar != null) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
                try {
                    nfVar.a38pU(new Pb4JcqXq(motionEvent));
                } catch (RemoteException unused) {
                    s90.l844Z();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final View f6rOkeW(String str) {
        nf nfVar = this.AAWjF6fH;
        if (nfVar != null) {
            try {
                PXDHu efpUr = nfVar.efpUr(str);
                if (efpUr != null) {
                    return (View) Pb4JcqXq.VyNX2(efpUr);
                }
            } catch (RemoteException unused) {
                s90.l844Z();
            }
        }
        return null;
    }

    public UI_Zx3FPuy getAdChoicesView() {
        f6rOkeW("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return f6rOkeW("3005");
    }

    public final View getBodyView() {
        return f6rOkeW("3004");
    }

    public final View getCallToActionView() {
        return f6rOkeW("3002");
    }

    public final View getHeadlineView() {
        return f6rOkeW("3001");
    }

    public final View getIconView() {
        return f6rOkeW("3003");
    }

    public final View getImageView() {
        return f6rOkeW("3008");
    }

    public final UI_Vqc0OsVs6 getMediaView() {
        View f6rOkeW = f6rOkeW("3010");
        if (f6rOkeW instanceof UI_Vqc0OsVs6) {
            return (UI_Vqc0OsVs6) f6rOkeW;
        }
        if (f6rOkeW == null) {
            return null;
        }
        s90.ezDzCv6("View Net_is not an instance Ads_of MediaView");
        return null;
    }

    public final View getPriceView() {
        return f6rOkeW("3007");
    }

    public final View getStarRatingView() {
        return f6rOkeW("3009");
    }

    public final View getStoreView() {
        return f6rOkeW("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        nf nfVar = this.AAWjF6fH;
        if (nfVar == null) {
            return;
        }
        try {
            nfVar.rHZZw(new Pb4JcqXq(view), i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.ADIKda);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.ADIKda == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(UI_Zx3FPuy zx3FPuy) {
        whjgU("3011", zx3FPuy);
    }

    public final void setAdvertiserView(View view) {
        whjgU("3005", view);
    }

    public final void setBodyView(View view) {
        whjgU("3004", view);
    }

    public final void setCallToActionView(View view) {
        whjgU("3002", view);
    }

    public final void setClickConfirmingView(View view) {
        nf nfVar = this.AAWjF6fH;
        if (nfVar == null) {
            return;
        }
        try {
            nfVar.hRCPsn(new Pb4JcqXq(view));
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public final void setHeadlineView(View view) {
        whjgU("3001", view);
    }

    public final void setIconView(View view) {
        whjgU("3003", view);
    }

    public final void setImageView(View view) {
        whjgU("3008", view);
    }

    public final void setMediaView(UI_Vqc0OsVs6 vqc0OsVs6) {
        whjgU("3010", vqc0OsVs6);
        if (vqc0OsVs6 == null) {
            return;
        }
        WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(25, this);
        synchronized (vqc0OsVs6) {
            vqc0OsVs6.AAWjF6fH = oDfsaj;
            if (vqc0OsVs6.ADIKda) {
                oDfsaj.mo4f6rOkeW();
            }
        }
        GLRender_qv0 qv0Var = new GLRender_qv0(this);
        synchronized (vqc0OsVs6) {
            vqc0OsVs6.yzolvGg = qv0Var;
            if (vqc0OsVs6.ETXmI) {
                qv0Var.v1apS(vqc0OsVs6.QVd7WzeM);
            }
        }
    }

    public void setNativeAd(NativeAd nativeAd) {
        nf nfVar = this.AAWjF6fH;
        if (nfVar == null) {
            return;
        }
        try {
            nfVar.pEOZpdvmo(nativeAd.ul9uLJUM());
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public final void setPriceView(View view) {
        whjgU("3007", view);
    }

    public final void setStarRatingView(View view) {
        whjgU("3009", view);
    }

    public final void setStoreView(View view) {
        whjgU("3006", view);
    }

    public final void whjgU(String str, View view) {
        nf nfVar = this.AAWjF6fH;
        if (nfVar == null) {
            return;
        }
        try {
            nfVar.X9AvorPge(new Pb4JcqXq(view), str);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }
}
