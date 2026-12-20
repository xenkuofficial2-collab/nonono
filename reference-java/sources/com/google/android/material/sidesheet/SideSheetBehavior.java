package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.eureka.keytools.R;
import defpackage.AW12RYq0k;
import defpackage.Mz0A957;
import defpackage.XrnpDMR1C;
import defpackage.an1;
import defpackage.b22;
import defpackage.g6;
import defpackage.zMKNSE0bB;
import java.util.LinkedHashSet;

/* loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends b22 {
    public final zMKNSE0bB efpUr;
    public final ColorStateList nccOKIk2y;
    public final AW12RYq0k u7AVZt5;
    public int wG8XtF;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        int resourceId;
        ColorStateList rDKpR1;
        new g6(this);
        this.wG8XtF = 5;
        new LinkedHashSet();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XrnpDMR1C.HFMOOd6dn);
        if (obtainStyledAttributes.hasValue(3)) {
            this.nccOKIk2y = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (rDKpR1 = an1.rDKpR1(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : rDKpR1;
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.efpUr = zMKNSE0bB.whjgU(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).f6rOkeW();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            obtainStyledAttributes.getResourceId(5, -1);
        }
        zMKNSE0bB zmknse0bb = this.efpUr;
        if (zmknse0bb != null) {
            AW12RYq0k aW12RYq0k = new AW12RYq0k(zmknse0bb);
            this.u7AVZt5 = aW12RYq0k;
            aW12RYq0k.UgSSdblux(context);
            ColorStateList colorStateList = this.nccOKIk2y;
            if (colorStateList != null) {
                AW12RYq0k aW12RYq0k2 = this.u7AVZt5;
                Mz0A957 mz0A957 = aW12RYq0k2.f6rOkeW;
                if (mz0A957.ezDzCv6 != colorStateList) {
                    mz0A957.ezDzCv6 = colorStateList;
                    aW12RYq0k2.onStateChange(aW12RYq0k2.getState());
                }
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.u7AVZt5.setTint(typedValue.data);
            }
        }
        obtainStyledAttributes.getDimension(2, -1.0f);
        obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public SideSheetBehavior() {
        new g6(this);
        this.wG8XtF = 5;
        new LinkedHashSet();
    }
}
