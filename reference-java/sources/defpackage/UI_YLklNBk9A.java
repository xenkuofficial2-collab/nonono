package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.eureka.keytools.R;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class UI_YLklNBk9A {
    public static Field f6rOkeW;
    public static boolean whjgU;

    static {
        new WeakHashMap();
    }

    public static void ezDzCv6(View view, IkXwYNXjC ikXwYNXjC) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(ikXwYNXjC != null ? new fntoAlj(ikXwYNXjC) : null);
            return;
        }
        PathInterpolator pathInterpolator = UI_qJgh24dk.l844Z;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (ikXwYNXjC == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener lVskW = new UI_LVskW(view, ikXwYNXjC);
        view.setTag(R.id.tag_window_insets_animation_callback, lVskW);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(lVskW);
        }
    }

    public static void f6rOkeW(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            UI_JpgGiqBe.whjgU(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void whjgU(ViewGroup viewGroup, UI_d8JNVniWx d8jnvniwx) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (d8jnvniwx == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                accessibilityDelegate = UI_JpgGiqBe.f6rOkeW(viewGroup);
            } else {
                if (!whjgU) {
                    if (f6rOkeW == null) {
                        try {
                            Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                            f6rOkeW = declaredField;
                            declaredField.setAccessible(true);
                        } catch (Throwable unused) {
                            whjgU = true;
                        }
                    }
                    try {
                        Object obj = f6rOkeW.get(viewGroup);
                        if (obj instanceof View.AccessibilityDelegate) {
                            accessibilityDelegate = (View.AccessibilityDelegate) obj;
                        }
                    } catch (Throwable unused2) {
                        whjgU = true;
                    }
                }
                accessibilityDelegate = null;
            }
            if (accessibilityDelegate instanceof UI_of1YnG) {
                d8jnvniwx = new UI_d8JNVniWx();
            }
        }
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(d8jnvniwx != null ? d8jnvniwx.whjgU : null);
    }
}
