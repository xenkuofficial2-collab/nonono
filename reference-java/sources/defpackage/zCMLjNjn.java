package defpackage;

import java.text.BreakIterator;

/* loaded from: classes.dex */
public final class zCMLjNjn extends EffectDef_wUzRf {
    public final BreakIterator wDcZsq;

    public zCMLjNjn(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.wDcZsq = characterInstance;
    }

    @Override // defpackage.EffectDef_wUzRf
    public final int EdgpIq(int i) {
        return this.wDcZsq.preceding(i);
    }

    @Override // defpackage.EffectDef_wUzRf
    public final int NypfFTf(int i) {
        return this.wDcZsq.following(i);
    }
}
