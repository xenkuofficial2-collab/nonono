package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* loaded from: classes.dex */
public final class UI_BD7673j {
    public static final UI_BD7673j f6rOkeW = new UI_BD7673j();

    public final void f6rOkeW(View view, PZeqD pZeqD) {
        Context context = view.getContext();
        PointerIcon systemIcon = pZeqD instanceof JLJstn ? PointerIcon.getSystemIcon(context, ((JLJstn) pZeqD).whjgU) : PointerIcon.getSystemIcon(context, 1000);
        if (EffectDef_kpF3wsvz.efpUr(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
