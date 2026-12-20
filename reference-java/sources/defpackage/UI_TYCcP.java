package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* loaded from: classes.dex */
public final class UI_TYCcP implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ UI_E9psu ezDzCv6;
    public final /* synthetic */ oYz3mvg60 f6rOkeW;
    public final /* synthetic */ View l844Z;
    public final /* synthetic */ int ul9uLJUM;
    public final /* synthetic */ UI_E9psu whjgU;

    public UI_TYCcP(oYz3mvg60 oyz3mvg60, UI_E9psu e9psu, UI_E9psu e9psu2, int i, View view) {
        this.f6rOkeW = oyz3mvg60;
        this.whjgU = e9psu;
        this.ezDzCv6 = e9psu2;
        this.ul9uLJUM = i;
        this.l844Z = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        oYz3mvg60 oyz3mvg60 = this.f6rOkeW;
        i5UjmW i5ujmw = oyz3mvg60.f6rOkeW;
        i5ujmw.ul9uLJUM(animatedFraction);
        float whjgU = i5ujmw.whjgU();
        PathInterpolator pathInterpolator = UI_qJgh24dk.l844Z;
        int i = Build.VERSION.SDK_INT;
        UI_E9psu e9psu = this.whjgU;
        KmDc1 s6yrazx = i >= 30 ? new s6YRazx(e9psu) : i >= 29 ? new URTN6(e9psu) : new KDRt1S(e9psu);
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            int i3 = this.ul9uLJUM & i2;
            UI_egEfn egefn = e9psu.f6rOkeW;
            if (i3 == 0) {
                s6yrazx.ezDzCv6(i2, egefn.HFMOOd6dn(i2));
            } else {
                SZfC1kKe HFMOOd6dn = egefn.HFMOOd6dn(i2);
                SZfC1kKe HFMOOd6dn2 = this.ezDzCv6.f6rOkeW.HFMOOd6dn(i2);
                float f = 1.0f - whjgU;
                s6yrazx.ezDzCv6(i2, UI_E9psu.f6rOkeW(HFMOOd6dn, (int) (((HFMOOd6dn.f6rOkeW - HFMOOd6dn2.f6rOkeW) * f) + 0.5d), (int) (((HFMOOd6dn.whjgU - HFMOOd6dn2.whjgU) * f) + 0.5d), (int) (((HFMOOd6dn.ezDzCv6 - HFMOOd6dn2.ezDzCv6) * f) + 0.5d), (int) (((HFMOOd6dn.ul9uLJUM - HFMOOd6dn2.ul9uLJUM) * f) + 0.5d)));
            }
        }
        UI_qJgh24dk.HFMOOd6dn(this.l844Z, s6yrazx.whjgU(), Collections.singletonList(oyz3mvg60));
    }
}
