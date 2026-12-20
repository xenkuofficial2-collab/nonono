package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class UI_CyvPuuBJnV implements View.OnTouchListener {
    public boolean CGCJaHsiIM;
    public final /* synthetic */ LinearLayout GKq38MfC;
    public float GNJJJSAf;
    public final /* synthetic */ int UHRdfFZU;
    public float VjuiSz15;
    public final /* synthetic */ jpn83nX c3kDDFvK3;
    public final /* synthetic */ UI_swEDpL89Om gF9zmS4;

    public UI_CyvPuuBJnV(UI_swEDpL89Om swedpl89om, int i, LinearLayout linearLayout, jpn83nX jpn83nx) {
        this.gF9zmS4 = swedpl89om;
        this.UHRdfFZU = i;
        this.GKq38MfC = linearLayout;
        this.c3kDDFvK3 = jpn83nx;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.VjuiSz15 = motionEvent.getRawX();
            this.GNJJJSAf = motionEvent.getRawY();
            this.CGCJaHsiIM = false;
            return true;
        }
        LinearLayout linearLayout = this.GKq38MfC;
        UI_swEDpL89Om swedpl89om = this.gF9zmS4;
        if (actionMasked == 1) {
            if (!this.CGCJaHsiIM) {
                this.c3kDDFvK3.GNJJJSAf();
                return true;
            }
            this.CGCJaHsiIM = false;
            Graphics_YRGtOdXc.GKq38MfC(linearLayout, false);
            ((Graphics_EwMUiDf) swedpl89om.c3kDDFvK3).gF9zmS4(true);
            return true;
        }
        if (actionMasked == 2) {
            boolean Ads_z = this.CGCJaHsiIM;
            if (!Ads_z && !((Graphics_EwMUiDf) swedpl89om.c3kDDFvK3).sJLpDVHI) {
                float abs = Math.abs(motionEvent.getRawX() - this.VjuiSz15);
                float abs2 = Math.abs(motionEvent.getRawY() - this.GNJJJSAf);
                if (abs > this.UHRdfFZU * 0.25f && abs >= abs2 * 0.65f) {
                    this.CGCJaHsiIM = true;
                    Graphics_YRGtOdXc.GKq38MfC(linearLayout, true);
                    float f = this.VjuiSz15;
                    Graphics_EwMUiDf ewMUiDf = (Graphics_EwMUiDf) swedpl89om.c3kDDFvK3;
                    ewMUiDf.VjuiSz15(f);
                    ewMUiDf.UHRdfFZU(motionEvent.getRawX());
                    return true;
                }
            } else if (Ads_z) {
                Graphics_YRGtOdXc.GKq38MfC(linearLayout, true);
                ((Graphics_EwMUiDf) swedpl89om.c3kDDFvK3).UHRdfFZU(motionEvent.getRawX());
            }
        } else {
            if (actionMasked != 3) {
                return false;
            }
            if (this.CGCJaHsiIM) {
                this.CGCJaHsiIM = false;
                Graphics_YRGtOdXc.GKq38MfC(linearLayout, false);
                ((Graphics_EwMUiDf) swedpl89om.c3kDDFvK3).gF9zmS4(false);
                return true;
            }
        }
        return true;
    }
}
