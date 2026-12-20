package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public abstract class UI_KnTaQbWEN extends ViewGroup {
    public final UI_B85RScQ1 ADIKda;

    public UI_KnTaQbWEN(Context context) {
        super(context);
        this.ADIKda = new UI_B85RScQ1(this);
    }

    public final void f6rOkeW(EOjDpU eOjDpU) {
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        PoseTrack_tc.f6rOkeW(getContext());
        if (((Boolean) yd.UgSSdblux.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new UI_ut(this, 4, eOjDpU));
                return;
            }
        }
        this.ADIKda.QVd7WzeM(eOjDpU.f6rOkeW);
    }

    public XG8Hc3yZ9 getAdListener() {
        return (XG8Hc3yZ9) this.ADIKda.HFMOOd6dn;
    }

    public bbMhSW getAdSize() {
        c12 yzolvGg;
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.getClass();
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null && (yzolvGg = miVar.yzolvGg()) != null) {
                return new bbMhSW(yzolvGg.yzolvGg, yzolvGg.AAWjF6fH, yzolvGg.ADIKda);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        bbMhSW[] bbmhswArr = (bbMhSW[]) b85RScQ1.pCMOplmOO;
        if (bbmhswArr != null) {
            return bbmhswArr[0];
        }
        return null;
    }

    public String getAdUnitId() {
        mi miVar;
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        if (((String) b85RScQ1.ETXmI) == null && (miVar = (mi) b85RScQ1.AAWjF6fH) != null) {
            try {
                b85RScQ1.ETXmI = miVar.HyZdy();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
        return (String) b85RScQ1.ETXmI;
    }

    public c8rItEG4n getOnPaidEventListener() {
        this.ADIKda.getClass();
        return null;
    }

    public long getPlacementId() {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        AtomicLong atomicLong = (AtomicLong) b85RScQ1.LyrUgTu;
        if (atomicLong.get() != 0) {
            return atomicLong.get();
        }
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar == null) {
                return 0L;
            }
            atomicLong.set(miVar.M2b6zB());
            return atomicLong.get();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rZopcBX getResponseInfo() {
        l80 l80Var;
        mi miVar;
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.getClass();
        try {
            miVar = (mi) b85RScQ1.AAWjF6fH;
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        if (miVar != null) {
            l80Var = miVar.nccOKIk2y();
            if (l80Var == null) {
                return new rZopcBX(l80Var);
            }
            return null;
        }
        l80Var = null;
        if (l80Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bbMhSW bbmhsw;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                bbmhsw = getAdSize();
            } catch (NullPointerException unused) {
                s90.l844Z();
                bbmhsw = null;
            }
            if (bbmhsw != null) {
                Context context = getContext();
                int i7 = bbmhsw.f6rOkeW;
                if (i7 == -3) {
                    i4 = -1;
                } else if (i7 != -1) {
                    pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                    i4 = pj0.whjgU(context, i7);
                } else {
                    i4 = context.getResources().getDisplayMetrics().widthPixels;
                }
                int Ads_i8 = bbmhsw.whjgU;
                if (Ads_i8 == -4 || Ads_i8 == -3) {
                    i5 = -1;
                } else if (Ads_i8 != -2) {
                    pj0 pj0Var2 = Ads_k3.HFMOOd6dn.f6rOkeW;
                    i5 = pj0.whjgU(context, Ads_i8);
                } else {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    float f = displayMetrics.heightPixels;
                    float f2 = displayMetrics.density;
                    int UI_i9 = (int) (f / f2);
                    i5 = (int) ((UI_i9 <= 400 ? 32 : UI_i9 <= 720 ? 50 : 90) * f2);
                }
                i3 = i5;
                i6 = i4;
            } else {
                i3 = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            i6 = childAt.getMeasuredWidth();
            i3 = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(i6, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i3, getSuggestedMinimumHeight()), i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(XG8Hc3yZ9 xG8Hc3yZ9) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.HFMOOd6dn = xG8Hc3yZ9;
        vb0 vb0Var = (vb0) b85RScQ1.l844Z;
        synchronized (vb0Var.AAWjF6fH) {
            vb0Var.QVd7WzeM = xG8Hc3yZ9;
        }
        if (xG8Hc3yZ9 == 0) {
            b85RScQ1.ETXmI(null);
            return;
        }
        if (xG8Hc3yZ9 instanceof HgJy4y4c) {
            b85RScQ1.ETXmI((HgJy4y4c) xG8Hc3yZ9);
        }
        if (xG8Hc3yZ9 instanceof epYvk) {
            b85RScQ1.LyrUgTu((epYvk) xG8Hc3yZ9);
        }
    }

    public void setAdSize(bbMhSW bbmhsw) {
        bbMhSW[] bbmhswArr = {bbmhsw};
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        if (((bbMhSW[]) b85RScQ1.pCMOplmOO) == null) {
            b85RScQ1.yzolvGg(bbmhswArr);
        } else {
            Analytics_xd5R7wH.UgSSdblux("The ad size can only be set once on AdView.");
        }
    }

    public void setAdUnitId(String str) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        if (((String) b85RScQ1.ETXmI) == null) {
            b85RScQ1.ETXmI = str;
        } else {
            Analytics_xd5R7wH.UgSSdblux("The ad unit ID can only be set once on AdView.");
        }
    }

    public void setOnPaidEventListener(c8rItEG4n c8riteg4n) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        b85RScQ1.getClass();
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null) {
                miVar.Q4CvWU(new Ads_bo0());
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public void setPlacementId(long j) {
        UI_B85RScQ1 b85RScQ1 = this.ADIKda;
        ((AtomicLong) b85RScQ1.LyrUgTu).set(j);
        try {
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null) {
                miVar.rhcemTaC(j);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
