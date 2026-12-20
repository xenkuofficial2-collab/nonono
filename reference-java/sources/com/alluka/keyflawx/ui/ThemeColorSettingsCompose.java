package com.alluka.keyflawx.ui;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.A9wpCYS;
import defpackage.BglaSBzKQ;
import defpackage.FIgRr;
import defpackage.I5TUgJER;
import defpackage.J881hOZdp;
import defpackage.SpeIa36AK;
import defpackage.d1j8kzvbl;
import defpackage.megf4RcPAy;

/* loaded from: classes3.dex */
public final class ThemeColorSettingsCompose {
    public static final void renderSection(int i, A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(1265586713);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Object QVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            SpeIa36AK.gF9zmS4(QVd7WzeM, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) QVd7WzeM;
            ThemeColorManager themeColorManager = ThemeColorManager.VjuiSz15;
            String str = KeyflawUiKit.GKq38MfC(context) ? "Tampilan" : "Appearance";
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new I5TUgJER(new J881hOZdp(context), true, 971157831);
                a9wpCYS.IlzY9q(NypfFTf);
            } else if (NypfFTf instanceof I5TUgJER) {
                ((I5TUgJER) NypfFTf).QVd7WzeM = new J881hOZdp(context);
            }
            SpeIa36AK.gF9zmS4(NypfFTf, "null cannot be cast to non-null type defpackage.I5TUgJER");
            BglaSBzKQ.QVd7WzeM(str, (I5TUgJER) NypfFTf, a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new megf4RcPAy(i);
        }
    }
}
