package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* loaded from: classes.dex */
public final class Graphics_R9YrybDi {
    public static Graphics_R9YrybDi ezDzCv6;
    public static final PorterDuff.Mode whjgU = PorterDuff.Mode.SRC_IN;
    public Graphics_nAxM6B f6rOkeW;

    public static void ezDzCv6(Drawable drawable, cs0 cs0Var, int[] iArr) {
        PorterDuff.Mode mode = Graphics_nAxM6B.UgSSdblux;
        int[] state = drawable.getState();
        int[] iArr2 = Graphics_PHrPX.f6rOkeW;
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean Ads_z = cs0Var.whjgU;
            if (!Ads_z && !cs0Var.f6rOkeW) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = Ads_z ? (ColorStateList) cs0Var.ezDzCv6 : null;
            PorterDuff.Mode mode2 = cs0Var.f6rOkeW ? (PorterDuff.Mode) cs0Var.ul9uLJUM : Graphics_nAxM6B.UgSSdblux;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = Graphics_nAxM6B.UgSSdblux(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
    }

    public static synchronized void whjgU() {
        synchronized (Graphics_R9YrybDi.class) {
            if (ezDzCv6 == null) {
                Graphics_R9YrybDi r9YrybDi = new Graphics_R9YrybDi();
                ezDzCv6 = r9YrybDi;
                r9YrybDi.f6rOkeW = Graphics_nAxM6B.ezDzCv6();
                Graphics_nAxM6B naxm6b = ezDzCv6.f6rOkeW;
                GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ(0);
                synchronized (naxm6b) {
                    naxm6b.l844Z = oJUnVTXYQ;
                }
            }
        }
    }

    public final synchronized Drawable f6rOkeW(Context context, int i) {
        return this.f6rOkeW.ul9uLJUM(context, i);
    }
}
