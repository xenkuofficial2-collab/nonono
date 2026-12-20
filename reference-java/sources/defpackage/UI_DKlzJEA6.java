package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class UI_DKlzJEA6 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            if (declaredMethod.isAccessible()) {
                return;
            }
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
    }
}
