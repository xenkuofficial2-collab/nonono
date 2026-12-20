package defpackage;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes.dex */
public final class snINMxO implements InputFilter {
    public final Graphics_x1Zv2n5 f6rOkeW;
    public UI_tS70NomW whjgU;

    public snINMxO(Graphics_x1Zv2n5 x1zv2n5) {
        this.f6rOkeW = x1zv2n5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Graphics_x1Zv2n5 x1zv2n5 = this.f6rOkeW;
        if (!x1zv2n5.isInEditMode()) {
            int ezDzCv6 = nJkLoz.f6rOkeW().ezDzCv6();
            if (ezDzCv6 != 0) {
                if (ezDzCv6 == 1) {
                    if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != x1zv2n5.getText()) && charSequence != null) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        return nJkLoz.f6rOkeW().HFMOOd6dn(charSequence, 0, charSequence.length(), 0);
                    }
                }
            }
            nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
            if (this.whjgU == null) {
                this.whjgU = new UI_tS70NomW(x1zv2n5, this);
            }
            f6rOkeW.pCMOplmOO(this.whjgU);
            return charSequence;
        }
        return charSequence;
    }
}
