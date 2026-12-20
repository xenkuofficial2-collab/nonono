package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class Graphics_Ss7vX8B {
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object HFMOOd6dn;
    public Object QVd7WzeM;
    public Object UgSSdblux;
    public int ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public Object pCMOplmOO;
    public final Object ul9uLJUM;
    public boolean whjgU;
    public Object yzolvGg;

    public Graphics_Ss7vX8B() {
        this.ul9uLJUM = new HashSet();
        this.l844Z = new Bundle();
        this.UgSSdblux = new HashMap();
        this.HFMOOd6dn = new HashSet();
        this.pCMOplmOO = new Bundle();
        this.ADIKda = new HashSet();
        this.QVd7WzeM = new ArrayList();
        this.f6rOkeW = -1;
        this.ezDzCv6 = 60000;
    }

    public static cs0 ezDzCv6(Context context, Graphics_R9YrybDi r9YrybDi, int i) {
        ColorStateList HFMOOd6dn;
        synchronized (r9YrybDi) {
            HFMOOd6dn = r9YrybDi.f6rOkeW.HFMOOd6dn(context, i);
        }
        if (HFMOOd6dn == null) {
            return null;
        }
        cs0 cs0Var = new cs0();
        cs0Var.whjgU = true;
        cs0Var.ezDzCv6 = HFMOOd6dn;
        return cs0Var;
    }

    public void UgSSdblux(Context context, GLRender_lv1 lv1Var) {
        String string;
        int i = this.f6rOkeW;
        TypedArray typedArray = (TypedArray) lv1Var.QVd7WzeM;
        this.f6rOkeW = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.ezDzCv6 = i3;
            if (i3 != -1) {
                this.f6rOkeW &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.whjgU = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.yzolvGg = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.yzolvGg = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.yzolvGg = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.yzolvGg = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.ezDzCv6;
        int i7 = this.f6rOkeW;
        if (!context.isRestricted()) {
            try {
                Typeface rGxYDgGQl = lv1Var.rGxYDgGQl(i5, this.f6rOkeW, new UI_gvdXcGa4(this, i6, i7, new WeakReference((TextView) this.ul9uLJUM)));
                if (rGxYDgGQl != null) {
                    if (i2 < 28 || this.ezDzCv6 == -1) {
                        this.yzolvGg = rGxYDgGQl;
                    } else {
                        this.yzolvGg = zNnvaSI.f6rOkeW(Typeface.create(rGxYDgGQl, 0), this.ezDzCv6, (this.f6rOkeW & 2) != 0);
                    }
                }
                this.whjgU = ((Typeface) this.yzolvGg) == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (((Typeface) this.yzolvGg) != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.ezDzCv6 == -1) {
            this.yzolvGg = Typeface.create(string, this.f6rOkeW);
        } else {
            this.yzolvGg = zNnvaSI.f6rOkeW(Typeface.create(string, 0), this.ezDzCv6, (this.f6rOkeW & 2) != 0);
        }
    }

    public void f6rOkeW(Drawable drawable, cs0 cs0Var) {
        if (drawable == null || cs0Var == null) {
            return;
        }
        Graphics_R9YrybDi.ezDzCv6(drawable, cs0Var, ((TextView) this.ul9uLJUM).getDrawableState());
    }

    public void l844Z(Context context, int i) {
        String string;
        TextView textView = (TextView) this.ul9uLJUM;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, ZsWar2N44.pCMOplmOO);
        GLRender_lv1 lv1Var = new GLRender_lv1(context, obtainStyledAttributes);
        if (obtainStyledAttributes.hasValue(14)) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, TimelineKeyframeEngine.ezDzCv6);
        }
        UgSSdblux(context, lv1Var);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            UI_rtOAT0rx.ul9uLJUM(textView, string);
        }
        lv1Var.wDcZsq();
        Typeface typeface = (Typeface) this.yzolvGg;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6rOkeW);
        }
    }

    public void ul9uLJUM(AttributeSet attributeSet, int i) {
        Graphics_R9YrybDi r9YrybDi;
        boolean Ads_z;
        boolean z2;
        String str;
        String str2;
        float f;
        boolean z3;
        ColorStateList colorStateList;
        int resourceId;
        int i2;
        int resourceId2;
        int[] iArr = ZsWar2N44.whjgU;
        int[] iArr2 = ZsWar2N44.pCMOplmOO;
        UI_AoSov1ZwN aoSov1ZwN = (UI_AoSov1ZwN) this.ETXmI;
        TextView textView = (TextView) this.ul9uLJUM;
        Context context = textView.getContext();
        PorterDuff.Mode mode = Graphics_R9YrybDi.whjgU;
        synchronized (Graphics_R9YrybDi.class) {
            try {
                if (Graphics_R9YrybDi.ezDzCv6 == null) {
                    Graphics_R9YrybDi.whjgU();
                }
                r9YrybDi = Graphics_R9YrybDi.ezDzCv6;
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr3 = ZsWar2N44.f6rOkeW;
        boolean Ads_z4 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = (TextView) this.ul9uLJUM;
        UI_YLklNBk9A.f6rOkeW(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes, i);
        int resourceId3 = obtainStyledAttributes.getResourceId(0, -1);
        if (obtainStyledAttributes.hasValue(3)) {
            this.l844Z = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(3, 0));
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.UgSSdblux = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(1, 0));
        }
        if (obtainStyledAttributes.hasValue(4)) {
            this.HFMOOd6dn = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(4, 0));
        }
        if (obtainStyledAttributes.hasValue(2)) {
            this.pCMOplmOO = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(2, 0));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            this.ADIKda = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(5, 0));
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.AAWjF6fH = ezDzCv6(context, r9YrybDi, obtainStyledAttributes.getResourceId(6, 0));
        }
        obtainStyledAttributes.recycle();
        boolean z5 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId3, iArr2);
            GLRender_lv1 lv1Var = new GLRender_lv1(context, obtainStyledAttributes2);
            if (z5 || !obtainStyledAttributes2.hasValue(14)) {
                Ads_z = false;
                z2 = false;
            } else {
                z2 = obtainStyledAttributes2.getBoolean(14, false);
                Ads_z = true;
            }
            UgSSdblux(context, lv1Var);
            str2 = obtainStyledAttributes2.hasValue(15) ? obtainStyledAttributes2.getString(15) : null;
            str = obtainStyledAttributes2.hasValue(13) ? obtainStyledAttributes2.getString(13) : null;
            lv1Var.wDcZsq();
        } else {
            Ads_z = false;
            z2 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        GLRender_lv1 lv1Var2 = new GLRender_lv1(context, obtainStyledAttributes3);
        if (!z5 && obtainStyledAttributes3.hasValue(14)) {
            z2 = obtainStyledAttributes3.getBoolean(14, false);
            Ads_z = true;
        }
        boolean z6 = z2;
        if (obtainStyledAttributes3.hasValue(15)) {
            str2 = obtainStyledAttributes3.getString(15);
        }
        if (obtainStyledAttributes3.hasValue(13)) {
            str = obtainStyledAttributes3.getString(13);
        }
        if (Build.VERSION.SDK_INT >= 28 && obtainStyledAttributes3.hasValue(0) && obtainStyledAttributes3.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, TimelineKeyframeEngine.ezDzCv6);
        }
        UgSSdblux(context, lv1Var2);
        lv1Var2.wDcZsq();
        if (!z5 && Ads_z) {
            ((TextView) this.ul9uLJUM).setAllCaps(z6);
        }
        Typeface typeface = (Typeface) this.yzolvGg;
        if (typeface != null) {
            if (this.ezDzCv6 == -1) {
                textView.setTypeface(typeface, this.f6rOkeW);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            UI_rtOAT0rx.ul9uLJUM(textView, str);
        }
        if (str2 != null) {
            UI_JLOwBldxe.whjgU(textView, UI_JLOwBldxe.f6rOkeW(str2));
        }
        Context context2 = aoSov1ZwN.pCMOplmOO;
        TypedArray obtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, i, 0);
        TextView textView3 = aoSov1ZwN.HFMOOd6dn;
        UI_YLklNBk9A.f6rOkeW(textView3, textView3.getContext(), iArr, attributeSet, obtainStyledAttributes4, i);
        if (obtainStyledAttributes4.hasValue(5)) {
            aoSov1ZwN.f6rOkeW = obtainStyledAttributes4.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes4.hasValue(4) ? obtainStyledAttributes4.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes4.hasValue(2) ? obtainStyledAttributes4.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes4.hasValue(1) ? obtainStyledAttributes4.getDimension(1, -1.0f) : -1.0f;
        if (!obtainStyledAttributes4.hasValue(3) || (resourceId2 = obtainStyledAttributes4.getResourceId(3, 0)) <= 0) {
            f = 0.0f;
            z3 = false;
        } else {
            TypedArray obtainTypedArray = obtainStyledAttributes4.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                f = 0.0f;
                int i3 = 0;
                while (i3 < length) {
                    iArr4[i3] = obtainTypedArray.getDimensionPixelSize(i3, -1);
                    i3++;
                    Ads_z4 = Ads_z4;
                }
                z3 = Ads_z4;
                int[] f6rOkeW = UI_AoSov1ZwN.f6rOkeW(iArr4);
                aoSov1ZwN.l844Z = f6rOkeW;
                boolean z7 = f6rOkeW.length > 0 ? true : z3 ? 1 : 0;
                aoSov1ZwN.UgSSdblux = z7;
                if (z7) {
                    aoSov1ZwN.f6rOkeW = 1;
                    aoSov1ZwN.ezDzCv6 = f6rOkeW[z3 ? 1 : 0];
                    aoSov1ZwN.ul9uLJUM = f6rOkeW[r13 - 1];
                    aoSov1ZwN.whjgU = -1.0f;
                }
            } else {
                f = 0.0f;
                z3 = false;
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes4.recycle();
        if (aoSov1ZwN.f6rOkeW == 1) {
            if (!aoSov1ZwN.UgSSdblux) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i2 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i2 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) Net_is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) Net_is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) Net_is less or equal to (0px)");
                }
                aoSov1ZwN.f6rOkeW = 1;
                aoSov1ZwN.ezDzCv6 = dimension2;
                aoSov1ZwN.ul9uLJUM = dimension3;
                aoSov1ZwN.whjgU = dimension;
                aoSov1ZwN.UgSSdblux = z3;
            }
            if (aoSov1ZwN.f6rOkeW == 1 && (!aoSov1ZwN.UgSSdblux || aoSov1ZwN.l844Z.length == 0)) {
                int floor = ((int) Math.floor((aoSov1ZwN.ul9uLJUM - aoSov1ZwN.ezDzCv6) / aoSov1ZwN.whjgU)) + 1;
                int[] iArr5 = new int[floor];
                for (int i4 = 0; i4 < floor; i4++) {
                    iArr5[i4] = Math.round((i4 * aoSov1ZwN.whjgU) + aoSov1ZwN.ezDzCv6);
                }
                aoSov1ZwN.l844Z = UI_AoSov1ZwN.f6rOkeW(iArr5);
            }
        }
        int i5 = UI_DKlzJEA6.f6rOkeW;
        if (aoSov1ZwN.f6rOkeW != 0) {
            int[] iArr6 = aoSov1ZwN.l844Z;
            if (iArr6.length > 0) {
                if (UI_rtOAT0rx.f6rOkeW(textView) != -1.0f) {
                    UI_rtOAT0rx.whjgU(textView, Math.round(aoSov1ZwN.ezDzCv6), Math.round(aoSov1ZwN.ul9uLJUM), Math.round(aoSov1ZwN.whjgU), 0);
                } else {
                    UI_rtOAT0rx.ezDzCv6(textView, iArr6, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes5 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = obtainStyledAttributes5.getResourceId(8, -1);
        Drawable f6rOkeW2 = resourceId4 != -1 ? r9YrybDi.f6rOkeW(context, resourceId4) : null;
        int resourceId5 = obtainStyledAttributes5.getResourceId(13, -1);
        Drawable f6rOkeW3 = resourceId5 != -1 ? r9YrybDi.f6rOkeW(context, resourceId5) : null;
        int resourceId6 = obtainStyledAttributes5.getResourceId(9, -1);
        Drawable f6rOkeW4 = resourceId6 != -1 ? r9YrybDi.f6rOkeW(context, resourceId6) : null;
        int resourceId7 = obtainStyledAttributes5.getResourceId(6, -1);
        Drawable f6rOkeW5 = resourceId7 != -1 ? r9YrybDi.f6rOkeW(context, resourceId7) : null;
        int resourceId8 = obtainStyledAttributes5.getResourceId(10, -1);
        Drawable f6rOkeW6 = resourceId8 != -1 ? r9YrybDi.f6rOkeW(context, resourceId8) : null;
        int resourceId9 = obtainStyledAttributes5.getResourceId(7, -1);
        Drawable f6rOkeW7 = resourceId9 != -1 ? r9YrybDi.f6rOkeW(context, resourceId9) : null;
        if (f6rOkeW6 != null || f6rOkeW7 != null) {
            Drawable[] f6rOkeW8 = UI_WmnRE0QTC.f6rOkeW(textView);
            if (f6rOkeW6 == null) {
                f6rOkeW6 = f6rOkeW8[0];
            }
            if (f6rOkeW3 == null) {
                f6rOkeW3 = f6rOkeW8[1];
            }
            if (f6rOkeW7 == null) {
                f6rOkeW7 = f6rOkeW8[2];
            }
            if (f6rOkeW5 == null) {
                f6rOkeW5 = f6rOkeW8[3];
            }
            UI_WmnRE0QTC.whjgU(textView, f6rOkeW6, f6rOkeW3, f6rOkeW7, f6rOkeW5);
        } else if (f6rOkeW2 != null || f6rOkeW3 != null || f6rOkeW4 != null || f6rOkeW5 != null) {
            Drawable[] f6rOkeW9 = UI_WmnRE0QTC.f6rOkeW(textView);
            Drawable drawable = f6rOkeW9[0];
            if (drawable == null && f6rOkeW9[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (f6rOkeW2 == null) {
                    f6rOkeW2 = compoundDrawables[0];
                }
                if (f6rOkeW3 == null) {
                    f6rOkeW3 = compoundDrawables[1];
                }
                if (f6rOkeW4 == null) {
                    f6rOkeW4 = compoundDrawables[2];
                }
                if (f6rOkeW5 == null) {
                    f6rOkeW5 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(f6rOkeW2, f6rOkeW3, f6rOkeW4, f6rOkeW5);
            } else {
                if (f6rOkeW3 == null) {
                    f6rOkeW3 = f6rOkeW9[1];
                }
                Drawable drawable2 = f6rOkeW9[2];
                if (f6rOkeW5 == null) {
                    f6rOkeW5 = f6rOkeW9[3];
                }
                UI_WmnRE0QTC.whjgU(textView, drawable, f6rOkeW3, drawable2, f6rOkeW5);
            }
        }
        if (obtainStyledAttributes5.hasValue(11)) {
            if (!obtainStyledAttributes5.hasValue(11) || (resourceId = obtainStyledAttributes5.getResourceId(11, 0)) == 0 || (colorStateList = Timeline_an1.rDKpR1(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes5.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes5.hasValue(12)) {
            textView.setCompoundDrawableTintMode(Graphics_PHrPX.f6rOkeW(obtainStyledAttributes5.getInt(12, -1)));
        }
        int dimensionPixelSize = obtainStyledAttributes5.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = obtainStyledAttributes5.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = obtainStyledAttributes5.getDimensionPixelSize(19, -1);
        obtainStyledAttributes5.recycle();
        if (dimensionPixelSize != -1) {
            EffectDef_t4HKSl2w.QVd7WzeM(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            EffectDef_t4HKSl2w.ETXmI(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 < 0) {
                Analytics_hLre3N.whjgU();
                return;
            }
            if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(dimensionPixelSize3 - r0, 1.0f);
            }
        }
    }

    public void whjgU() {
        TextView textView = (TextView) this.ul9uLJUM;
        if (((cs0) this.l844Z) != null || ((cs0) this.UgSSdblux) != null || ((cs0) this.HFMOOd6dn) != null || ((cs0) this.pCMOplmOO) != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            f6rOkeW(compoundDrawables[0], (cs0) this.l844Z);
            f6rOkeW(compoundDrawables[1], (cs0) this.UgSSdblux);
            f6rOkeW(compoundDrawables[2], (cs0) this.HFMOOd6dn);
            f6rOkeW(compoundDrawables[3], (cs0) this.pCMOplmOO);
        }
        if (((cs0) this.ADIKda) == null && ((cs0) this.AAWjF6fH) == null) {
            return;
        }
        Drawable[] f6rOkeW = UI_WmnRE0QTC.f6rOkeW(textView);
        f6rOkeW(f6rOkeW[0], (cs0) this.ADIKda);
        f6rOkeW(f6rOkeW[2], (cs0) this.AAWjF6fH);
    }

    public Graphics_Ss7vX8B(TextView textView) {
        this.f6rOkeW = 0;
        this.ezDzCv6 = -1;
        this.ul9uLJUM = textView;
        this.ETXmI = new UI_AoSov1ZwN(textView);
    }
}
