package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import defpackage.Ag92vGOx1;
import defpackage.OeH2scV0n;
import defpackage.exj4V;
import defpackage.xxxBs8;
import defpackage.zS8FvDHmq;

/* loaded from: classes.dex */
public abstract class X5PRUel {
    public static final zS8FvDHmq f6rOkeW = new zS8FvDHmq();

    public static final xxxBs8 f6rOkeW(boolean z, boolean z2, OeH2scV0n oeH2scV0n) {
        xxxBs8 xxxbs8 = Ag92vGOx1.f6rOkeW;
        if (!z || !exj4V.f6rOkeW) {
            return xxxbs8;
        }
        if (z2) {
            xxxbs8 = new StylusHoverIconModifierElement(f6rOkeW);
        }
        return xxxbs8.l844Z(new StylusHandwritingElement(oeH2scV0n));
    }
}
