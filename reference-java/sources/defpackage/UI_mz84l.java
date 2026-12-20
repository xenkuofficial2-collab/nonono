package defpackage;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* loaded from: classes.dex */
public final class UI_mz84l implements TransformationMethod {
    public final TransformationMethod ADIKda;

    public UI_mz84l(TransformationMethod transformationMethod) {
        this.ADIKda = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.ADIKda;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || nJkLoz.f6rOkeW().ezDzCv6() != 1) {
            return charSequence;
        }
        nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
        f6rOkeW.getClass();
        return f6rOkeW.HFMOOd6dn(charSequence, 0, charSequence.length(), 0);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean Ads_z, int i, Rect rect) {
        TransformationMethod transformationMethod = this.ADIKda;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, Ads_z, i, rect);
        }
    }
}
