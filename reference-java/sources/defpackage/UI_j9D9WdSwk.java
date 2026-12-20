package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class UI_j9D9WdSwk extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ UI_M1qTal QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_j9D9WdSwk(UI_M1qTal m1qTal, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = m1qTal;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        UI_M1qTal m1qTal = this.QVd7WzeM;
        switch (i) {
            case 0:
                nrNHv nrnhv = (nrNHv) obj;
                View rj2oTU = EffectDef_IbZHUkiv.rj2oTU(m1qTal);
                if (!rj2oTU.isFocused() && !rj2oTU.hasFocus()) {
                    if (!EffectDef_Vc02bE4.ABtCvv(rj2oTU, EffectDef_Vc02bE4.oi1me3gJ(nrnhv.f6rOkeW), EffectDef_IbZHUkiv.qLct9R1Ik(((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(m1qTal)).getFocusOwner(), Timeline_lw0.RJNeFuOXC(m1qTal), rj2oTU))) {
                        nrnhv.whjgU = true;
                        break;
                    }
                }
                break;
            default:
                nrNHv nrnhv2 = (nrNHv) obj;
                View rj2oTU2 = EffectDef_IbZHUkiv.rj2oTU(m1qTal);
                if (rj2oTU2.hasFocus()) {
                    fFCP1 focusOwner = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(m1qTal)).getFocusOwner();
                    View RJNeFuOXC = Timeline_lw0.RJNeFuOXC(m1qTal);
                    if (rj2oTU2 instanceof ViewGroup) {
                        Rect qLct9R1Ik = EffectDef_IbZHUkiv.qLct9R1Ik(focusOwner, RJNeFuOXC, rj2oTU2);
                        Integer oi1me3gJ = EffectDef_Vc02bE4.oi1me3gJ(nrnhv2.f6rOkeW);
                        int intValue = oi1me3gJ != null ? oi1me3gJ.intValue() : 130;
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View view = m1qTal.LjzdkTaiR;
                        View findNextFocus = view != null ? focusFinder.findNextFocus((ViewGroup) RJNeFuOXC, view, intValue) : focusFinder.findNextFocusFromRect((ViewGroup) RJNeFuOXC, qLct9R1Ik, intValue);
                        if (findNextFocus != null && EffectDef_IbZHUkiv.VqSO4Lt(rj2oTU2, findNextFocus)) {
                            findNextFocus.requestFocus(intValue, qLct9R1Ik);
                            nrnhv2.whjgU = true;
                            break;
                        } else if (!RJNeFuOXC.requestFocus()) {
                            Analytics_xd5R7wH.UgSSdblux("host view did not take focus");
                        }
                    } else if (!RJNeFuOXC.requestFocus()) {
                        Analytics_xd5R7wH.UgSSdblux("host view did not take focus");
                    }
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
