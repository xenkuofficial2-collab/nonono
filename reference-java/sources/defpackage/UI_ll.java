package defpackage;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class UI_ll extends DRR6J {
    public int AAWjF6fH;
    public int ADIKda;
    public final Object ETXmI;
    public int HFMOOd6dn;
    public ImageView K9OlLG;
    public final Activity LyrUgTu;
    public ViewGroup O6GpiiET;
    public int QVd7WzeM;
    public int UgSSdblux;
    public LinearLayout VqSO4Lt;
    public boolean l844Z;
    public int pCMOplmOO;
    public final zk qLct9R1Ik;
    public RelativeLayout rGxYDgGQl;
    public PopupWindow rj2oTU;
    public String ul9uLJUM;
    public C9ZOf8Kr8 wZgCypW;
    public final UI_zs yzolvGg;

    static {
        iCy4id icy4id = new iCy4id(7);
        Collections.addAll(icy4id, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        Collections.unmodifiableSet(icy4id);
    }

    public UI_ll(UI_lt ltVar, zk zkVar) {
        super(ltVar, 4, "resize");
        this.ul9uLJUM = "top-right";
        this.l844Z = true;
        this.UgSSdblux = 0;
        this.HFMOOd6dn = 0;
        this.pCMOplmOO = -1;
        this.ADIKda = 0;
        this.AAWjF6fH = 0;
        this.QVd7WzeM = -1;
        this.ETXmI = new Object();
        this.yzolvGg = ltVar;
        this.LyrUgTu = ltVar.pCMOplmOO();
        this.qLct9R1Ik = zkVar;
    }

    public final void VqSO4Lt(boolean Ads_z) {
        synchronized (this.ETXmI) {
            try {
                if (this.rj2oTU != null) {
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pL8Qp2)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        qLct9R1Ik(Ads_z);
                    } else {
                        kq.UgSSdblux.f6rOkeW(new kl(this, Ads_z, 0));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void qLct9R1Ik(boolean Ads_z) {
        qc qcVar = PoseTrack_tc.HtqhYjc;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
        UI_zs zsVar = this.yzolvGg;
        if (booleanValue) {
            this.rGxYDgGQl.removeView((View) zsVar);
            this.rj2oTU.dismiss();
        } else {
            this.rj2oTU.dismiss();
            this.rGxYDgGQl.removeView((View) zsVar);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.RwOQt7)).booleanValue()) {
            View view = (View) zsVar;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.O6GpiiET;
        if (viewGroup != null) {
            viewGroup.removeView(this.K9OlLG);
            boolean booleanValue2 = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.ZBeCWe1ka)).booleanValue();
            ViewGroup viewGroup2 = this.O6GpiiET;
            if (booleanValue2) {
                try {
                    viewGroup2.addView((View) zsVar);
                    zsVar.OOSfM96gc(this.wZgCypW);
                } catch (IllegalStateException e) {
                    int i = s90.whjgU;
                    s90.l844Z();
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("MraidCallResizeHandler.collapseInternal", e);
                }
            } else {
                viewGroup2.addView((View) zsVar);
                zsVar.OOSfM96gc(this.wZgCypW);
            }
        }
        if (Ads_z) {
            K9OlLG("default");
            zk zkVar = this.qLct9R1Ik;
            if (zkVar != null) {
                ((UI_q80) zkVar.AAWjF6fH).ezDzCv6.jjkMY231E(un.ETXmI);
            }
        }
        this.rj2oTU = null;
        this.rGxYDgGQl = null;
        this.O6GpiiET = null;
        this.VqSO4Lt = null;
    }
}
