package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class UI_WmlQyx {
    public static final ThreadLocal f6rOkeW = new ThreadLocal();
    public static final int[] whjgU = {-16842910};
    public static final int[] ezDzCv6 = {R.attr.state_focused};
    public static final int[] ul9uLJUM = {R.attr.state_pressed};
    public static final int[] l844Z = {R.attr.state_checked};
    public static final int[] UgSSdblux = new int[0];
    public static final int[] HFMOOd6dn = new int[1];

    public static int ezDzCv6(Context context, int i) {
        int[] iArr = HFMOOd6dn;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static void f6rOkeW(TextView textView, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(ZsWar2N44.ezDzCv6);
        try {
            if (!obtainStyledAttributes.hasValue(Token.ELSE)) {
                textView.getClass().toString();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList ul9uLJUM(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = HFMOOd6dn;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = Timeline_an1.rDKpR1(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int whjgU(Context context, int i) {
        ColorStateList ul9uLJUM2 = ul9uLJUM(context, i);
        if (ul9uLJUM2 != null && ul9uLJUM2.isStateful()) {
            return ul9uLJUM2.getColorForState(whjgU, ul9uLJUM2.getDefaultColor());
        }
        ThreadLocal threadLocal = f6rOkeW;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        return BV1igo.ul9uLJUM(ezDzCv6(context, i), Math.round(Color.alpha(r4) * f));
    }
}
