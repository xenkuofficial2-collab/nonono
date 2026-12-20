package com.alluka.keyflawx.effects.loader;

import android.app.Dialog;
import android.os.Handler;
import android.os.Looper;
import defpackage.OeH2scV0n;
import defpackage.RHta768t;
import defpackage.dLG4I;
import defpackage.jTFKwsnk9;
import defpackage.rfDOEE8y6;

/* loaded from: classes3.dex */
public final class SuiteOnClick implements OeH2scV0n, dLG4I {
    public static final SuiteOnClick INSTANCE = new SuiteOnClick();

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Dialog dialog = jTFKwsnk9.VjuiSz15;
        new Handler(Looper.getMainLooper()).post(new rfDOEE8y6(14));
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        return f6rOkeW();
    }
}
