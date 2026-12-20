package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.eureka.keytools.R;
import defpackage.AW12RYq0k;
import defpackage.MPkTA3x;
import defpackage.Mz0A957;
import defpackage.ODfsaj;
import defpackage.TFD5kq17D;
import defpackage.XrnpDMR1C;
import defpackage.an1;
import defpackage.b22;
import defpackage.hLre3N;
import defpackage.zMKNSE0bB;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends b22 {
    public int IexGxNR;
    public final zMKNSE0bB JDp16;
    public final boolean Nz1TwXGk;
    public final ColorStateList YjE2wtb2;
    public boolean efpUr;
    public final int j8bBm6Bc;
    public final ValueAnimator lfEweIeJ;
    public int nccOKIk2y;
    public boolean rDKpR1;
    public final boolean u7AVZt5;
    public final boolean wDcZsq;
    public final AW12RYq0k wG8XtF;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int resourceId;
        ColorStateList rDKpR1;
        this.u7AVZt5 = true;
        new ODfsaj(this);
        this.IexGxNR = 4;
        new ArrayList();
        new SparseIntArray();
        context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XrnpDMR1C.f6rOkeW);
        if (obtainStyledAttributes.hasValue(3)) {
            this.YjE2wtb2 = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (rDKpR1 = an1.rDKpR1(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : rDKpR1;
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.JDp16 = zMKNSE0bB.whjgU(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).f6rOkeW();
        }
        zMKNSE0bB zmknse0bb = this.JDp16;
        if (zmknse0bb != null) {
            AW12RYq0k aW12RYq0k = new AW12RYq0k(zmknse0bb);
            this.wG8XtF = aW12RYq0k;
            aW12RYq0k.UgSSdblux(context);
            ColorStateList colorStateList = this.YjE2wtb2;
            if (colorStateList != null) {
                AW12RYq0k aW12RYq0k2 = this.wG8XtF;
                Mz0A957 mz0A957 = aW12RYq0k2.f6rOkeW;
                if (mz0A957.ezDzCv6 != colorStateList) {
                    mz0A957.ezDzCv6 = colorStateList;
                    aW12RYq0k2.onStateChange(aW12RYq0k2.getState());
                }
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.wG8XtF.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(MPkTA3x.ezDzCv6, 1.0f);
        this.lfEweIeJ = ofFloat;
        ofFloat.setDuration(500L);
        this.lfEweIeJ.addUpdateListener(new TFD5kq17D(this));
        obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue == null || (i = peekValue.data) != -1) {
            nRQYckxJL(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            nRQYckxJL(i);
        }
        boolean z = obtainStyledAttributes.getBoolean(8, false);
        if (this.Nz1TwXGk != z) {
            this.Nz1TwXGk = z;
            if (!z && this.IexGxNR == 5 && this.IexGxNR != 4) {
                this.IexGxNR = 4;
            }
        }
        obtainStyledAttributes.getBoolean(13, false);
        boolean z2 = obtainStyledAttributes.getBoolean(6, true);
        if (this.u7AVZt5 != z2) {
            this.u7AVZt5 = z2;
            int i2 = (z2 && this.IexGxNR == 6) ? 3 : this.IexGxNR;
            if (this.IexGxNR != i2) {
                this.IexGxNR = i2;
            }
            vm8bbaTX(this.IexGxNR);
        }
        obtainStyledAttributes.getBoolean(12, false);
        obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.getInt(10, 0);
        float f = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f <= MPkTA3x.ezDzCv6 || f >= 1.0f) {
            hLre3N.wZgCypW("ratio must be a float value between 0 and 1");
            throw null;
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
        if (peekValue2 == null || peekValue2.type != 16) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                hLre3N.wZgCypW("offset must be greater than or equal to 0");
                throw null;
            }
            this.j8bBm6Bc = dimensionPixelOffset;
            vm8bbaTX(this.IexGxNR);
        } else {
            int i3 = peekValue2.data;
            if (i3 < 0) {
                hLre3N.wZgCypW("offset must be greater than or equal to 0");
                throw null;
            }
            this.j8bBm6Bc = i3;
            vm8bbaTX(this.IexGxNR);
        }
        obtainStyledAttributes.getInt(11, 500);
        obtainStyledAttributes.getBoolean(17, false);
        obtainStyledAttributes.getBoolean(18, false);
        obtainStyledAttributes.getBoolean(19, false);
        obtainStyledAttributes.getBoolean(20, true);
        obtainStyledAttributes.getBoolean(14, false);
        obtainStyledAttributes.getBoolean(15, false);
        obtainStyledAttributes.getBoolean(16, false);
        this.wDcZsq = obtainStyledAttributes.getBoolean(23, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void nRQYckxJL(int i) {
        boolean z = this.efpUr;
        if (i == -1) {
            if (z) {
                return;
            }
            this.efpUr = true;
        } else if (z || this.nccOKIk2y != i) {
            this.efpUr = false;
            this.nccOKIk2y = Math.max(0, i);
        }
    }

    public final void vm8bbaTX(int i) {
        AW12RYq0k aW12RYq0k;
        if (i == 2) {
            return;
        }
        boolean z = this.IexGxNR == 3 && this.wDcZsq;
        if (this.rDKpR1 == z || (aW12RYq0k = this.wG8XtF) == null) {
            return;
        }
        this.rDKpR1 = z;
        ValueAnimator valueAnimator = this.lfEweIeJ;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(aW12RYq0k.f6rOkeW.pCMOplmOO, z ? 0.0f : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float f = this.rDKpR1 ? 0.0f : 1.0f;
        Mz0A957 mz0A957 = aW12RYq0k.f6rOkeW;
        if (mz0A957.pCMOplmOO != f) {
            mz0A957.pCMOplmOO = f;
            aW12RYq0k.l844Z = true;
            aW12RYq0k.invalidateSelf();
        }
    }

    public BottomSheetBehavior() {
        this.u7AVZt5 = true;
        new ODfsaj(this);
        this.IexGxNR = 4;
        new ArrayList();
        new SparseIntArray();
    }
}
