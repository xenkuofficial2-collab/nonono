package defpackage;

import android.content.Context;
import android.util.TypedValue;
import com.eureka.keytools.R;

/* loaded from: classes2.dex */
public final class efFvxzvb {
    public final int ezDzCv6;
    public final boolean f6rOkeW;
    public final int whjgU;

    static {
        Math.round(5.1000000000000005d);
    }

    public efFvxzvb(Context context) {
        int i;
        int i2;
        TypedValue typedValue = new TypedValue();
        typedValue = context.getTheme().resolveAttribute(R.attr.elevationOverlayEnabled, typedValue, true) ? typedValue : null;
        int i3 = 0;
        boolean Ads_z = (typedValue == null || typedValue.type != 18 || typedValue.data == 0) ? false : true;
        TypedValue typedValue2 = new TypedValue();
        typedValue2 = context.getTheme().resolveAttribute(R.attr.elevationOverlayColor, typedValue2, true) ? typedValue2 : null;
        if (typedValue2 != null) {
            int i4 = typedValue2.resourceId;
            i = i4 != 0 ? context.getColor(i4) : typedValue2.data;
        } else {
            i = 0;
        }
        TypedValue typedValue3 = new TypedValue();
        typedValue3 = context.getTheme().resolveAttribute(R.attr.elevationOverlayAccentColor, typedValue3, true) ? typedValue3 : null;
        if (typedValue3 != null && (i2 = typedValue3.resourceId) != 0) {
            context.getColor(i2);
        }
        TypedValue typedValue4 = new TypedValue();
        TypedValue typedValue5 = context.getTheme().resolveAttribute(R.attr.colorSurface, typedValue4, true) ? typedValue4 : null;
        if (typedValue5 != null) {
            int i5 = typedValue5.resourceId;
            i3 = i5 != 0 ? context.getColor(i5) : typedValue5.data;
        }
        float f = context.getResources().getDisplayMetrics().density;
        this.f6rOkeW = Ads_z;
        this.whjgU = i;
        this.ezDzCv6 = i3;
    }
}
