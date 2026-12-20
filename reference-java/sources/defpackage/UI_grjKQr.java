package defpackage;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class UI_grjKQr extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Graphics_x1Yof7A QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_grjKQr(Graphics_x1Yof7A x1yof7a, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = x1yof7a;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        dckJoht dckjoht;
        int i = this.AAWjF6fH;
        Graphics_x1Yof7A x1yof7a = this.QVd7WzeM;
        switch (i) {
            case 0:
                KeyEvent keyEvent = ((rT3Jgt) obj).f6rOkeW;
                long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
                if (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.whjgU)) {
                    dckjoht = new dckJoht(2);
                } else if (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.ezDzCv6)) {
                    dckjoht = new dckJoht(1);
                } else if (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.ADIKda)) {
                    dckjoht = new dckJoht(keyEvent.isShiftPressed() ? 2 : 1);
                } else {
                    dckjoht = Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.HFMOOd6dn) ? new dckJoht(4) : Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.UgSSdblux) ? new dckJoht(3) : (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.ul9uLJUM) || Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.wZgCypW)) ? new dckJoht(5) : (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.l844Z) || Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.K9OlLG)) ? new dckJoht(6) : (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.pCMOplmOO) || Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.QVd7WzeM) || Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.VqSO4Lt)) ? new dckJoht(7) : (Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.f6rOkeW) || Mq05oTB05.f6rOkeW(rDKpR1, Mq05oTB05.ETXmI)) ? new dckJoht(8) : null;
                }
                if (dckjoht != null) {
                    int i2 = dckjoht.f6rOkeW;
                    if (EffectDef_ahYTF0COw.jFnKp(keyEvent) == 2) {
                        Integer oi1me3gJ = EffectDef_Vc02bE4.oi1me3gJ(i2);
                        G47j96X embeddedViewFocusRect = x1yof7a.getEmbeddedViewFocusRect();
                        Boolean UgSSdblux = ((PoseTrack_tDRM0D) x1yof7a.getFocusOwner()).UgSSdblux(i2, embeddedViewFocusRect, new vuCIPz(dckjoht, 1));
                        if (UgSSdblux != null ? UgSSdblux.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (i2 != 1 && i2 != 2) {
                            return Boolean.FALSE;
                        }
                        if (oi1me3gJ != null) {
                            int intValue = oi1me3gJ.intValue();
                            Object obj2 = UI_puijAQLyF.UgSSdblux.get();
                            obj2.getClass();
                            UI_puijAQLyF puijaqlyf = (UI_puijAQLyF) obj2;
                            View view = x1yof7a;
                            while (true) {
                                if (view != null) {
                                    View rootView = x1yof7a.getRootView();
                                    rootView.getClass();
                                    view = puijaqlyf.whjgU(intValue, view, (ViewGroup) rootView);
                                    if (view != null) {
                                        if (!view.equals(x1yof7a)) {
                                            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                                if (parent == x1yof7a) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    view = null;
                                }
                            }
                            if (EffectDef_kpF3wsvz.efpUr(view, x1yof7a)) {
                                view = null;
                            }
                            if (view != null) {
                                Rect LyrUgTu = embeddedViewFocusRect != null ? PoseTrack_uoUWWh.LyrUgTu(embeddedViewFocusRect) : null;
                                if (LyrUgTu == null) {
                                    Analytics_xd5R7wH.UgSSdblux("Invalid rect");
                                    return null;
                                }
                                View rootView2 = x1yof7a.getRootView();
                                rootView2.getClass();
                                ViewGroup viewGroup = (ViewGroup) rootView2;
                                viewGroup.offsetDescendantRectToMyCoords(x1yof7a, LyrUgTu);
                                viewGroup.offsetRectIntoDescendantCoords(view, LyrUgTu);
                                if (EffectDef_Vc02bE4.ABtCvv(view, oi1me3gJ, LyrUgTu)) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                        if (!((PoseTrack_tDRM0D) x1yof7a.getFocusOwner()).ezDzCv6(i2, false, false)) {
                            return Boolean.TRUE;
                        }
                        Boolean UgSSdblux2 = ((PoseTrack_tDRM0D) x1yof7a.getFocusOwner()).UgSSdblux(i2, null, new vuCIPz(dckjoht, 0));
                        return Boolean.valueOf(UgSSdblux2 != null ? UgSSdblux2.booleanValue() : true);
                    }
                }
                return Boolean.FALSE;
            case 1:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
                Handler handler = x1yof7a.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    oeH2scV0n.f6rOkeW();
                } else {
                    Handler handler2 = x1yof7a.getHandler();
                    if (handler2 != null) {
                        handler2.post(new yXJDR7(1, oeH2scV0n));
                    }
                }
                return RHta768t.f6rOkeW;
            default:
                return new UI_XvJm1Q0P(x1yof7a, x1yof7a.getTextInputService(), (umLoksz) obj);
        }
    }
}
