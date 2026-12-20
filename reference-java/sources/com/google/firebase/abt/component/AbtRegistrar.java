package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.CWnn3LT3;
import defpackage.FUSQDn;
import defpackage.LGOwEirfL;
import defpackage.P7QN3tBz;
import defpackage.T03oww;
import defpackage.VduczD;
import defpackage.kc5ja;
import defpackage.xd5R7wH;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ T03oww lambda$getComponents$0(VduczD vduczD) {
        return new T03oww((Context) vduczD.f6rOkeW(Context.class), vduczD.l844Z(kc5ja.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL whjgU = FUSQDn.whjgU(T03oww.class);
        whjgU.QVd7WzeM = LIBRARY_NAME;
        whjgU.whjgU(CWnn3LT3.whjgU(Context.class));
        whjgU.whjgU(new CWnn3LT3(0, 1, kc5ja.class));
        whjgU.wZgCypW = new xd5R7wH(0);
        return Arrays.asList(whjgU.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "21.1.1"));
    }
}
