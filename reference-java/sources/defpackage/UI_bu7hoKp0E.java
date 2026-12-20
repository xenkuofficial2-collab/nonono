package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class UI_bu7hoKp0E extends YDBFha4f {
    public static final UI_E9psu VqSO4Lt;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        VqSO4Lt = UI_E9psu.ezDzCv6(windowInsets, null);
    }

    public UI_bu7hoKp0E(UI_E9psu e9psu, WindowInsets windowInsets) {
        super(e9psu, windowInsets);
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public SZfC1kKe HFMOOd6dn(int i) {
        Insets insets;
        insets = this.ezDzCv6.getInsets(odDHRku0.f6rOkeW(i));
        return SZfC1kKe.ezDzCv6(insets);
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public boolean VqSO4Lt(int i) {
        boolean isVisible;
        isVisible = this.ezDzCv6.isVisible(odDHRku0.f6rOkeW(i));
        return isVisible;
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public SZfC1kKe pCMOplmOO(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.ezDzCv6.getInsetsIgnoringVisibility(odDHRku0.f6rOkeW(i));
        return SZfC1kKe.ezDzCv6(insetsIgnoringVisibility);
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public final void ul9uLJUM(View view) {
    }

    public UI_bu7hoKp0E(UI_E9psu e9psu, UI_bu7hoKp0E bu7hokp0e) {
        super(e9psu, bu7hokp0e);
    }
}
