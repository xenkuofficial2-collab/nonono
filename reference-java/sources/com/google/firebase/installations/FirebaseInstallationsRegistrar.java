package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.Agf6HYCC;
import defpackage.CWnn3LT3;
import defpackage.FUSQDn;
import defpackage.H9416mMY;
import defpackage.LGOwEirfL;
import defpackage.N1NvM;
import defpackage.P7QN3tBz;
import defpackage.VduczD;
import defpackage.WmKiLjjMF;
import defpackage.gp59EoWi;
import defpackage.hLre3N;
import defpackage.oOwmwT;
import defpackage.oPISZ;
import defpackage.t78RT;
import defpackage.xAHeaZ;
import defpackage.yFuKzuWZ;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static oPISZ lambda$getComponents$0(VduczD vduczD) {
        return new H9416mMY((xAHeaZ) vduczD.f6rOkeW(xAHeaZ.class), vduczD.l844Z(N1NvM.class), (ExecutorService) vduczD.ADIKda(new oOwmwT(WmKiLjjMF.class, ExecutorService.class)), new gp59EoWi((Executor) vduczD.ADIKda(new oOwmwT(Agf6HYCC.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL whjgU = FUSQDn.whjgU(oPISZ.class);
        whjgU.QVd7WzeM = LIBRARY_NAME;
        whjgU.whjgU(CWnn3LT3.whjgU(xAHeaZ.class));
        int i = 0;
        whjgU.whjgU(new CWnn3LT3(0, 1, N1NvM.class));
        whjgU.whjgU(new CWnn3LT3(new oOwmwT(WmKiLjjMF.class, ExecutorService.class), 1, 0));
        whjgU.whjgU(new CWnn3LT3(new oOwmwT(Agf6HYCC.class, Executor.class), 1, 0));
        whjgU.wZgCypW = new hLre3N(9);
        FUSQDn ezDzCv6 = whjgU.ezDzCv6();
        t78RT t78rt = new t78RT(i);
        LGOwEirfL whjgU2 = FUSQDn.whjgU(t78RT.class);
        whjgU2.AAWjF6fH = 1;
        whjgU2.wZgCypW = new yFuKzuWZ(i, t78rt);
        return Arrays.asList(ezDzCv6, whjgU2.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "19.1.2"));
    }
}
