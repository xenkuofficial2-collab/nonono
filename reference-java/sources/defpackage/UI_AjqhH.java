package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class UI_AjqhH implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ UI_IvJGt ezDzCv6;
    public UI_E9psu f6rOkeW = null;
    public final /* synthetic */ View whjgU;

    public UI_AjqhH(View view, UI_IvJGt ivJGt) {
        this.whjgU = view;
        this.ezDzCv6 = ivJGt;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        UI_IvJGt ivJGt = this.ezDzCv6;
        if (i < 30) {
            Graphics_fW5TN4.f6rOkeW(windowInsets, this.whjgU);
            if (ezDzCv6.equals(this.f6rOkeW)) {
                return ivJGt.pCMOplmOO(view, ezDzCv6).whjgU();
            }
        }
        this.f6rOkeW = ezDzCv6;
        UI_E9psu pCMOplmOO = ivJGt.pCMOplmOO(view, ezDzCv6);
        if (i >= 30) {
            return pCMOplmOO.whjgU();
        }
        Field field = UI_YLklNBk9A.f6rOkeW;
        UI_ygXxFg.f6rOkeW(view);
        return pCMOplmOO.whjgU();
    }
}
