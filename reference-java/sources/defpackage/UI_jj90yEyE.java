package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class UI_jj90yEyE {
    public static UI_E9psu f6rOkeW(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(rootWindowInsets, null);
        UI_egEfn egefn = ezDzCv6.f6rOkeW;
        egefn.rGxYDgGQl(ezDzCv6);
        egefn.ul9uLJUM(view.getRootView());
        return ezDzCv6;
    }
}
