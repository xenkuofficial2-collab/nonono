package defpackage;

import android.view.View;
import java.util.Set;

/* loaded from: classes2.dex */
public final class UI_ns5W4r implements Runnable {
    public final boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final Object ETXmI;
    public final int QVd7WzeM;
    public final Object yzolvGg;

    public UI_ns5W4r(WorkMgr_QuMH90fp quMH90fp, tWQNJN twqnjn, boolean Ads_z, int i) {
        quMH90fp.getClass();
        twqnjn.getClass();
        this.ETXmI = quMH90fp;
        this.yzolvGg = twqnjn;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WorkMgr_vCFGrxQ whjgU;
        switch (this.ADIKda) {
            case 0:
                boolean Ads_z = this.AAWjF6fH;
                WorkMgr_QuMH90fp quMH90fp = (WorkMgr_QuMH90fp) this.ETXmI;
                tWQNJN twqnjn = (tWQNJN) this.yzolvGg;
                if (Ads_z) {
                    int i = this.QVd7WzeM;
                    quMH90fp.getClass();
                    String str = twqnjn.f6rOkeW.f6rOkeW;
                    synchronized (quMH90fp.QVd7WzeM) {
                        whjgU = quMH90fp.whjgU(str);
                    }
                    WorkMgr_QuMH90fp.ul9uLJUM(whjgU, i);
                } else {
                    int i2 = this.QVd7WzeM;
                    quMH90fp.getClass();
                    String str2 = twqnjn.f6rOkeW.f6rOkeW;
                    synchronized (quMH90fp.QVd7WzeM) {
                        try {
                            if (quMH90fp.UgSSdblux.get(str2) != null) {
                                DepthMeshTextureRenderer.wDcZsq().getClass();
                            } else {
                                Set set = (Set) quMH90fp.pCMOplmOO.get(str2);
                                if (set != null && set.contains(twqnjn)) {
                                    WorkMgr_QuMH90fp.ul9uLJUM(quMH90fp.whjgU(str2), i2);
                                }
                            }
                        } finally {
                        }
                    }
                }
                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                DepthMeshTextureRenderer.A05T2PMh("StopWorkRunnable");
                eXpGV3HnN expgv3hnn = ((tWQNJN) this.yzolvGg).f6rOkeW;
                wDcZsq.getClass();
                return;
            default:
                UI_o50 o50Var = (UI_o50) this.ETXmI;
                View view = (View) this.yzolvGg;
                boolean z2 = this.AAWjF6fH;
                int i3 = this.QVd7WzeM;
                UI_r60 r60Var = o50Var.LjzdkTaiR;
                if (r60Var != null) {
                    o50Var.LyrUgTu.yzolvGg(view, r60Var.VyNX2(), o50Var.LjzdkTaiR.HFMOOd6dn(), o50Var.LjzdkTaiR.AAWjF6fH(), z2, o50Var.QVd7WzeM(), i3);
                    return;
                } else {
                    int i4 = s90.whjgU;
                    s90.ezDzCv6("Ad should be associated with an ad view before calling performClickForCustomGesture()");
                    return;
                }
        }
    }

    public /* synthetic */ UI_ns5W4r(UI_o50 o50Var, View view, boolean Ads_z, int i) {
        this.ETXmI = o50Var;
        this.yzolvGg = view;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
    }
}
