package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.BvM6dqV;
import defpackage.CWnn3LT3;
import defpackage.FUSQDn;
import defpackage.HJNK3PWbq;
import defpackage.LGGkvL66m;
import defpackage.LGOwEirfL;
import defpackage.P7QN3tBz;
import defpackage.SSp79;
import defpackage.VduczD;
import defpackage.XPtua;
import defpackage.oOwmwT;
import defpackage.yucobv2q;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ SSp79 lambda$getComponents$0(VduczD vduczD) {
        HJNK3PWbq.whjgU((Context) vduczD.f6rOkeW(Context.class));
        return HJNK3PWbq.f6rOkeW().ezDzCv6(XPtua.UgSSdblux);
    }

    public static /* synthetic */ SSp79 lambda$getComponents$1(VduczD vduczD) {
        HJNK3PWbq.whjgU((Context) vduczD.f6rOkeW(Context.class));
        return HJNK3PWbq.f6rOkeW().ezDzCv6(XPtua.UgSSdblux);
    }

    public static /* synthetic */ SSp79 lambda$getComponents$2(VduczD vduczD) {
        HJNK3PWbq.whjgU((Context) vduczD.f6rOkeW(Context.class));
        return HJNK3PWbq.f6rOkeW().ezDzCv6(XPtua.l844Z);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL whjgU = FUSQDn.whjgU(SSp79.class);
        whjgU.QVd7WzeM = LIBRARY_NAME;
        whjgU.whjgU(CWnn3LT3.whjgU(Context.class));
        whjgU.wZgCypW = new BvM6dqV(0);
        FUSQDn ezDzCv6 = whjgU.ezDzCv6();
        LGOwEirfL f6rOkeW = FUSQDn.f6rOkeW(new oOwmwT(LGGkvL66m.class, SSp79.class));
        f6rOkeW.whjgU(CWnn3LT3.whjgU(Context.class));
        f6rOkeW.wZgCypW = new BvM6dqV(1);
        FUSQDn ezDzCv62 = f6rOkeW.ezDzCv6();
        LGOwEirfL f6rOkeW2 = FUSQDn.f6rOkeW(new oOwmwT(yucobv2q.class, SSp79.class));
        f6rOkeW2.whjgU(CWnn3LT3.whjgU(Context.class));
        f6rOkeW2.wZgCypW = new BvM6dqV(2);
        return Arrays.asList(ezDzCv6, ezDzCv62, f6rOkeW2.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "19.0.0"));
    }
}
