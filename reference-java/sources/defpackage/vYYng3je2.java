package defpackage;

import android.graphics.Color;

/* loaded from: classes3.dex */
public final /* synthetic */ class vYYng3je2 implements Dvt01usk {
    public final /* synthetic */ Graphics_HYThTF0 CGCJaHsiIM;
    public final /* synthetic */ Graphics_zkKLp8FD5O GNJJJSAf;
    public final /* synthetic */ float[] VjuiSz15;
    public final /* synthetic */ UI_fgJIMVI gF9zmS4;

    public /* synthetic */ vYYng3je2(float[] fArr, Graphics_zkKLp8FD5O zkklp8fd5o, Graphics_HYThTF0 hYThTF0, UI_fgJIMVI fgjimvi) {
        this.VjuiSz15 = fArr;
        this.GNJJJSAf = zkklp8fd5o;
        this.CGCJaHsiIM = hYThTF0;
        this.gF9zmS4 = fgjimvi;
    }

    @Override // defpackage.Dvt01usk
    public final void VjuiSz15(Integer num) {
        Color.colorToHSV(num.intValue() | (-16777216), this.VjuiSz15);
        this.GNJJJSAf.invalidate();
        this.CGCJaHsiIM.invalidate();
        this.gF9zmS4.run();
    }
}
