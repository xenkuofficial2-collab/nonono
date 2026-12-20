package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.eureka.keytools.R;
import java.util.List;

/* loaded from: classes.dex */
public final class UI_qJgh24dk extends i5UjmW {
    public static final PathInterpolator l844Z = new PathInterpolator(TimelineKeyframeEngine.ezDzCv6, 1.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
    public static final o5a3Oq5 UgSSdblux = new o5a3Oq5();
    public static final DecelerateInterpolator HFMOOd6dn = new DecelerateInterpolator();

    public static IkXwYNXjC ADIKda(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof UI_LVskW) {
            return ((UI_LVskW) tag).f6rOkeW;
        }
        return null;
    }

    public static void HFMOOd6dn(View view, UI_E9psu e9psu, List list) {
        IkXwYNXjC ADIKda = ADIKda(view);
        if (ADIKda != null) {
            e9psu = ADIKda.HFMOOd6dn(e9psu, list);
            if (ADIKda.ADIKda == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                HFMOOd6dn(viewGroup.getChildAt(i), e9psu, list);
            }
        }
    }

    public static void UgSSdblux(View view, oYz3mvg60 oyz3mvg60, WindowInsets windowInsets, boolean Ads_z) {
        IkXwYNXjC ADIKda = ADIKda(view);
        if (ADIKda != null) {
            ADIKda.AAWjF6fH = windowInsets;
            if (!Ads_z) {
                ADIKda.UgSSdblux();
                Ads_z = ADIKda.ADIKda == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                UgSSdblux(viewGroup.getChildAt(i), oyz3mvg60, windowInsets, Ads_z);
            }
        }
    }

    public static void l844Z(oYz3mvg60 oyz3mvg60, View view) {
        IkXwYNXjC ADIKda = ADIKda(view);
        if (ADIKda != null) {
            ADIKda.l844Z(oyz3mvg60);
            if (ADIKda.ADIKda == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                l844Z(oyz3mvg60, viewGroup.getChildAt(i));
            }
        }
    }

    public static void pCMOplmOO(View view, oYz3mvg60 oyz3mvg60, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        IkXwYNXjC ADIKda = ADIKda(view);
        if (ADIKda != null) {
            ADIKda.ADIKda(oyz3mvg60, utE8I3HR0);
            if (ADIKda.ADIKda == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                pCMOplmOO(viewGroup.getChildAt(i), oyz3mvg60, utE8I3HR0);
            }
        }
    }
}
