package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* loaded from: classes.dex */
public final class LvvU5ceul extends CharacterStyle implements UpdateAppearance {
    public final float AAWjF6fH;
    public final CXmlrGfgV ADIKda;
    public final DataModel_V5wTnZ QVd7WzeM = EffectDef_lpDEzQ097.Nz1TwXGk(new gGXc3OEx(9205357640488583168L));
    public final RYpepIW ETXmI = EffectDef_lpDEzQ097.rj2oTU(new GLRender_N2FX9(28, this));

    public LvvU5ceul(CXmlrGfgV cXmlrGfgV, float f) {
        this.ADIKda = cXmlrGfgV;
        this.AAWjF6fH = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        EffectDef_t4.YjE2wtb2(textPaint, this.AAWjF6fH);
        textPaint.setShader((Shader) this.ETXmI.getValue());
    }
}
