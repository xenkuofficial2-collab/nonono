package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class UI_M1qTal extends WPeoRG implements TOVfE716, ViewTreeObserver.OnGlobalFocusChangeListener {
    public View LjzdkTaiR;
    public ViewTreeObserver kYyJL6z;
    public final UI_j9D9WdSwk u7AVZt5 = new UI_j9D9WdSwk(this, 0);
    public final UI_j9D9WdSwk nccOKIk2y = new UI_j9D9WdSwk(this, 1);

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        ViewTreeObserver viewTreeObserver = this.kYyJL6z;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.kYyJL6z = null;
        Timeline_lw0.RJNeFuOXC(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.LjzdkTaiR = null;
    }

    public final WQHbpS SVzd8() {
        if (!this.ADIKda.v1apS) {
            C7CkTP.whjgU("visitLocalDescendants called on an unattached node");
        }
        WPeoRG wPeoRG = this.ADIKda;
        if ((wPeoRG.ETXmI & 1024) != 0) {
            boolean Ads_z = false;
            for (WPeoRG wPeoRG2 = wPeoRG.LyrUgTu; wPeoRG2 != null; wPeoRG2 = wPeoRG2.LyrUgTu) {
                if ((wPeoRG2.QVd7WzeM & 1024) != 0) {
                    WPeoRG wPeoRG3 = wPeoRG2;
                    vu2EyTO vu2eyto = null;
                    while (wPeoRG3 != null) {
                        if (wPeoRG3 instanceof WQHbpS) {
                            WQHbpS wQHbpS = (WQHbpS) wPeoRG3;
                            if (Ads_z) {
                                return wQHbpS;
                            }
                            Ads_z = true;
                        } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                            int i = 0;
                            for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        wPeoRG3 = wPeoRG4;
                                    } else {
                                        if (vu2eyto == null) {
                                            vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                        }
                                        if (wPeoRG3 != null) {
                                            vu2eyto.ezDzCv6(wPeoRG3);
                                            wPeoRG3 = null;
                                        }
                                        vu2eyto.ezDzCv6(wPeoRG4);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                    }
                }
            }
        }
        Analytics_xd5R7wH.UgSSdblux("Could not find focus target Ads_of embedded view wrapper");
        return null;
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        ViewTreeObserver viewTreeObserver = Timeline_lw0.RJNeFuOXC(this).getViewTreeObserver();
        this.kYyJL6z = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.TOVfE716
    public final void lfEweIeJ(yDNLzDdl0 ydnlzddl0) {
        ydnlzddl0.ul9uLJUM(false);
        ydnlzddl0.ezDzCv6(this.u7AVZt5);
        ydnlzddl0.f6rOkeW(this.nccOKIk2y);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (EffectDef_ts0.tGbU5au(this).O6GpiiET == null) {
            return;
        }
        View rj2oTU = EffectDef_IbZHUkiv.rj2oTU(this);
        fFCP1 focusOwner = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner();
        G03L4g M2b6zB = EffectDef_ts0.M2b6zB(this);
        boolean Ads_z = (view == null || view.equals(M2b6zB) || !EffectDef_IbZHUkiv.VqSO4Lt(rj2oTU, view)) ? false : true;
        boolean z2 = (view2 == null || view2.equals(M2b6zB) || !EffectDef_IbZHUkiv.VqSO4Lt(rj2oTU, view2)) ? false : true;
        if (Ads_z && z2) {
            this.LjzdkTaiR = view2;
            return;
        }
        if (z2) {
            this.LjzdkTaiR = view2;
            WQHbpS SVzd8 = SVzd8();
            if (SVzd8.MknLd6D().f6rOkeW()) {
                return;
            }
            EffectDef_s4.ICM9sxe(SVzd8);
            return;
        }
        if (!Ads_z) {
            this.LjzdkTaiR = null;
            return;
        }
        this.LjzdkTaiR = null;
        if (SVzd8().MknLd6D().whjgU()) {
            ((PoseTrack_tDRM0D) focusOwner).ezDzCv6(8, false, false);
        }
    }
}
