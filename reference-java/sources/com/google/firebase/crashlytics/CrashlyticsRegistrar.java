package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.Agf6HYCC;
import defpackage.CWnn3LT3;
import defpackage.FUSQDn;
import defpackage.LGOwEirfL;
import defpackage.P7QN3tBz;
import defpackage.QbB3Yj;
import defpackage.UkNN4wF;
import defpackage.WmKiLjjMF;
import defpackage.XpT5l;
import defpackage.fUJkroJoT;
import defpackage.kc5ja;
import defpackage.nlSvfQ9z;
import defpackage.oOwmwT;
import defpackage.oPISZ;
import defpackage.p2R7XI;
import defpackage.pM7cIXOB;
import defpackage.tpdBX5TzA;
import defpackage.xAHeaZ;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int ul9uLJUM = 0;
    public final oOwmwT f6rOkeW = new oOwmwT(WmKiLjjMF.class, ExecutorService.class);
    public final oOwmwT whjgU = new oOwmwT(Agf6HYCC.class, ExecutorService.class);
    public final oOwmwT ezDzCv6 = new oOwmwT(tpdBX5TzA.class, ExecutorService.class);

    static {
        Map map = XpT5l.whjgU;
        pM7cIXOB pm7cixob = pM7cIXOB.ADIKda;
        if (map.containsKey(pm7cixob)) {
            pm7cixob.toString();
        } else {
            map.put(pm7cixob, new nlSvfQ9z(new CountDownLatch(1)));
            pm7cixob.toString();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        LGOwEirfL whjgU = FUSQDn.whjgU(p2R7XI.class);
        whjgU.QVd7WzeM = "fire-cls";
        whjgU.whjgU(CWnn3LT3.whjgU(xAHeaZ.class));
        whjgU.whjgU(CWnn3LT3.whjgU(oPISZ.class));
        whjgU.whjgU(new CWnn3LT3(this.f6rOkeW, 1, 0));
        whjgU.whjgU(new CWnn3LT3(this.whjgU, 1, 0));
        whjgU.whjgU(new CWnn3LT3(this.ezDzCv6, 1, 0));
        whjgU.whjgU(new CWnn3LT3(0, 2, QbB3Yj.class));
        whjgU.whjgU(new CWnn3LT3(0, 2, kc5ja.class));
        whjgU.whjgU(new CWnn3LT3(0, 2, fUJkroJoT.class));
        whjgU.wZgCypW = new UkNN4wF(4, this);
        whjgU.ul9uLJUM();
        return Arrays.asList(whjgU.ezDzCv6(), P7QN3tBz.K9OlLG("fire-cls", "20.1.0"));
    }
}
