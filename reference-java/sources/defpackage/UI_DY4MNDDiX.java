package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public final class UI_DY4MNDDiX extends ScrollView {
    public final int GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_DY4MNDDiX(Activity activity, int i, int i2) {
        super(activity);
        this.VjuiSz15 = i2;
        this.GNJJJSAf = i;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.VjuiSz15) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.GNJJJSAf, Integer.MIN_VALUE));
                break;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.GNJJJSAf, Integer.MIN_VALUE));
                break;
        }
    }
}
