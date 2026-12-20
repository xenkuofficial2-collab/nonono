package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.eureka.keytools.R;
import java.lang.reflect.Field;
import java.util.Objects;

/* loaded from: classes.dex */
public final class UI_LVskW implements View.OnApplyWindowInsetsListener {
    public final IkXwYNXjC f6rOkeW;
    public UI_E9psu whjgU;

    public UI_LVskW(View view, IkXwYNXjC ikXwYNXjC) {
        UI_E9psu e9psu;
        this.f6rOkeW = ikXwYNXjC;
        Field field = UI_YLklNBk9A.f6rOkeW;
        UI_E9psu f6rOkeW = UI_jj90yEyE.f6rOkeW(view);
        if (f6rOkeW != null) {
            int i = Build.VERSION.SDK_INT;
            e9psu = (i >= 30 ? new s6YRazx(f6rOkeW) : i >= 29 ? new URTN6(f6rOkeW) : new KDRt1S(f6rOkeW)).whjgU();
        } else {
            e9psu = null;
        }
        this.whjgU = e9psu;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.whjgU = UI_E9psu.ezDzCv6(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(windowInsets, view);
        UI_egEfn egefn = ezDzCv6.f6rOkeW;
        if (this.whjgU == null) {
            Field field = UI_YLklNBk9A.f6rOkeW;
            this.whjgU = UI_jj90yEyE.f6rOkeW(view);
        }
        if (this.whjgU == null) {
            this.whjgU = ezDzCv6;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            IkXwYNXjC ADIKda = UI_qJgh24dk.ADIKda(view);
            if (ADIKda == null || !Objects.equals((WindowInsets) ADIKda.AAWjF6fH, windowInsets)) {
                UI_E9psu e9psu = this.whjgU;
                int i = 0;
                for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                    if (!egefn.HFMOOd6dn(i2).equals(e9psu.f6rOkeW.HFMOOd6dn(i2))) {
                        i |= i2;
                    }
                }
                if (i != 0) {
                    UI_E9psu e9psu2 = this.whjgU;
                    oYz3mvg60 oyz3mvg60 = new oYz3mvg60(i, (i & 8) != 0 ? egefn.HFMOOd6dn(8).ul9uLJUM > e9psu2.f6rOkeW.HFMOOd6dn(8).ul9uLJUM ? UI_qJgh24dk.l844Z : UI_qJgh24dk.UgSSdblux : UI_qJgh24dk.HFMOOd6dn, 160L);
                    oyz3mvg60.f6rOkeW.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6);
                    ValueAnimator duration = ValueAnimator.ofFloat(TimelineKeyframeEngine.ezDzCv6, 1.0f).setDuration(oyz3mvg60.f6rOkeW.f6rOkeW());
                    SZfC1kKe HFMOOd6dn = egefn.HFMOOd6dn(i);
                    SZfC1kKe HFMOOd6dn2 = e9psu2.f6rOkeW.HFMOOd6dn(i);
                    int min = Math.min(HFMOOd6dn.f6rOkeW, HFMOOd6dn2.f6rOkeW);
                    int i3 = HFMOOd6dn.whjgU;
                    int i4 = HFMOOd6dn2.whjgU;
                    int min2 = Math.min(i3, i4);
                    int i5 = HFMOOd6dn.ezDzCv6;
                    int i6 = HFMOOd6dn2.ezDzCv6;
                    int min3 = Math.min(i5, i6);
                    int i7 = HFMOOd6dn.ul9uLJUM;
                    int Ads_i8 = i;
                    int UI_i9 = HFMOOd6dn2.ul9uLJUM;
                    WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(SZfC1kKe.whjgU(min, min2, min3, Math.min(i7, UI_i9)), 13, SZfC1kKe.whjgU(Math.max(HFMOOd6dn.f6rOkeW, HFMOOd6dn2.f6rOkeW), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, UI_i9)));
                    UI_qJgh24dk.UgSSdblux(view, oyz3mvg60, windowInsets, false);
                    duration.addUpdateListener(new UI_TYCcP(oyz3mvg60, ezDzCv6, e9psu2, Ads_i8, view));
                    duration.addListener(new UI_nsrTqFP(oyz3mvg60, view));
                    UI_Ym8an ym8an = new UI_Ym8an(view, oyz3mvg60, utE8I3HR0, duration, 0);
                    if (view != null) {
                        UI_fL5EQ0C fl5eq0c = new UI_fL5EQ0C(view, ym8an);
                        view.getViewTreeObserver().addOnPreDrawListener(fl5eq0c);
                        view.addOnAttachStateChangeListener(fl5eq0c);
                    } else {
                        Analytics_hLre3N.HFMOOd6dn("view == null");
                    }
                    this.whjgU = ezDzCv6;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
