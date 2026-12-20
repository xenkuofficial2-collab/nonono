package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* loaded from: classes.dex */
public final class c90CMv extends CharacterStyle implements UpdateAppearance {
    public final AE05qdu ADIKda;

    public c90CMv(AE05qdu aE05qdu) {
        this.ADIKda = aE05qdu;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
            AE05qdu aE05qdu = this.ADIKda;
            if (EffectDef_kpF3wsvz.efpUr(aE05qdu, ytmfren3v)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(aE05qdu instanceof rt0wCs)) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            rt0wCs rt0wcs = (rt0wCs) aE05qdu;
            textPaint.setStrokeWidth(rt0wcs.f6rOkeW);
            textPaint.setStrokeMiter(rt0wcs.whjgU);
            int i = rt0wcs.ul9uLJUM;
            textPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 1 ? Paint.Join.ROUND : i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
            int i2 = rt0wcs.ezDzCv6;
            textPaint.setStrokeCap(i2 == 0 ? Paint.Cap.BUTT : i2 == 1 ? Paint.Cap.ROUND : i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
            Graphics_mwICN mwicn = rt0wcs.l844Z;
            textPaint.setPathEffect(mwicn != null ? mwicn.f6rOkeW : null);
        }
    }
}
