package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.Agf6HYCC;
import defpackage.CWnn3LT3;
import defpackage.FNuV1kd;
import defpackage.FUSQDn;
import defpackage.Fh4UT9u;
import defpackage.J64n9;
import defpackage.JkQtyAtxq;
import defpackage.LBGuNyY;
import defpackage.LGOwEirfL;
import defpackage.ODfsaj;
import defpackage.P7QN3tBz;
import defpackage.SSp79;
import defpackage.UCRH6ME;
import defpackage.UGWua6aB9;
import defpackage.URTwCe9Pt;
import defpackage.UtE8I3HR0;
import defpackage.VXsn68o;
import defpackage.VduczD;
import defpackage.VfGLH9F;
import defpackage.WmKiLjjMF;
import defpackage.dbnZY8qDM;
import defpackage.hLre3N;
import defpackage.hp;
import defpackage.khwFzL;
import defpackage.ld9AgrP2i;
import defpackage.oHnnPd6;
import defpackage.oOwmwT;
import defpackage.oPISZ;
import defpackage.oq9Xze3p;
import defpackage.rZXh6A5;
import defpackage.t4;
import defpackage.tywTk;
import defpackage.un0;
import defpackage.uv0;
import defpackage.xAHeaZ;
import defpackage.xm;
import defpackage.y40;
import defpackage.yk;
import java.util.List;

/* loaded from: classes2.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final Fh4UT9u Companion = new Fh4UT9u();
    private static final oOwmwT appContext = oOwmwT.f6rOkeW(Context.class);
    private static final oOwmwT firebaseApp = oOwmwT.f6rOkeW(xAHeaZ.class);
    private static final oOwmwT firebaseInstallationsApi = oOwmwT.f6rOkeW(oPISZ.class);
    private static final oOwmwT backgroundDispatcher = new oOwmwT(WmKiLjjMF.class, FNuV1kd.class);
    private static final oOwmwT blockingDispatcher = new oOwmwT(Agf6HYCC.class, FNuV1kd.class);
    private static final oOwmwT transportFactory = oOwmwT.f6rOkeW(SSp79.class);
    private static final oOwmwT firebaseSessionsComponent = oOwmwT.f6rOkeW(oHnnPd6.class);

    public static final JkQtyAtxq getComponents$lambda$0(VduczD vduczD) {
        return (JkQtyAtxq) ((dbnZY8qDM) ((oHnnPd6) vduczD.ADIKda(firebaseSessionsComponent))).K9OlLG.get();
    }

    public static final oHnnPd6 getComponents$lambda$1(VduczD vduczD) {
        Object ADIKda = vduczD.ADIKda(appContext);
        ADIKda.getClass();
        Object ADIKda2 = vduczD.ADIKda(backgroundDispatcher);
        ADIKda2.getClass();
        Object ADIKda3 = vduczD.ADIKda(blockingDispatcher);
        ADIKda3.getClass();
        Object ADIKda4 = vduczD.ADIKda(firebaseApp);
        ADIKda4.getClass();
        Object ADIKda5 = vduczD.ADIKda(firebaseInstallationsApi);
        ADIKda5.getClass();
        LBGuNyY pCMOplmOO = vduczD.pCMOplmOO(transportFactory);
        pCMOplmOO.getClass();
        dbnZY8qDM dbnzy8qdm = new dbnZY8qDM();
        dbnzy8qdm.f6rOkeW = UGWua6aB9.f6rOkeW((xAHeaZ) ADIKda4);
        UGWua6aB9 f6rOkeW = UGWua6aB9.f6rOkeW((Context) ADIKda);
        dbnzy8qdm.whjgU = f6rOkeW;
        int i = 11;
        dbnzy8qdm.ezDzCv6 = tywTk.f6rOkeW(new ODfsaj(i, f6rOkeW));
        dbnzy8qdm.ul9uLJUM = tywTk.f6rOkeW(t4.ezDzCv6);
        dbnzy8qdm.l844Z = UGWua6aB9.f6rOkeW((oPISZ) ADIKda5);
        int i2 = 9;
        dbnzy8qdm.UgSSdblux = tywTk.f6rOkeW(new ld9AgrP2i(i2, dbnzy8qdm.f6rOkeW));
        UGWua6aB9 f6rOkeW2 = UGWua6aB9.f6rOkeW((URTwCe9Pt) ADIKda3);
        dbnzy8qdm.HFMOOd6dn = f6rOkeW2;
        dbnzy8qdm.pCMOplmOO = tywTk.f6rOkeW(new y40(dbnzy8qdm.UgSSdblux, i2, f6rOkeW2));
        dbnzy8qdm.ADIKda = UGWua6aB9.f6rOkeW((URTwCe9Pt) ADIKda2);
        int i3 = 22;
        dbnzy8qdm.AAWjF6fH = tywTk.f6rOkeW(new rZXh6A5(dbnzy8qdm.ezDzCv6, tywTk.f6rOkeW(new VfGLH9F(dbnzy8qdm.ul9uLJUM, dbnzy8qdm.l844Z, dbnzy8qdm.UgSSdblux, dbnzy8qdm.pCMOplmOO, tywTk.f6rOkeW(new un0(i3, dbnzy8qdm.ADIKda, dbnzy8qdm.ul9uLJUM, tywTk.f6rOkeW(new xm(dbnzy8qdm.whjgU, 4, dbnzy8qdm.HFMOOd6dn)))), 4))));
        J64n9 f6rOkeW3 = tywTk.f6rOkeW(yk.whjgU);
        dbnzy8qdm.QVd7WzeM = f6rOkeW3;
        dbnzy8qdm.ETXmI = tywTk.f6rOkeW(new UtE8I3HR0(dbnzy8qdm.ul9uLJUM, i, f6rOkeW3));
        dbnzy8qdm.yzolvGg = tywTk.f6rOkeW(new VfGLH9F(dbnzy8qdm.f6rOkeW, dbnzy8qdm.l844Z, dbnzy8qdm.AAWjF6fH, tywTk.f6rOkeW(new uv0(7, UGWua6aB9.f6rOkeW(pCMOplmOO))), dbnzy8qdm.ADIKda, 8));
        int i4 = 13;
        dbnzy8qdm.LyrUgTu = tywTk.f6rOkeW(new un0(i, dbnzy8qdm.whjgU, dbnzy8qdm.HFMOOd6dn, tywTk.f6rOkeW(new UCRH6ME(i4, dbnzy8qdm.ETXmI))));
        J64n9 f6rOkeW4 = tywTk.f6rOkeW(new VXsn68o(dbnzy8qdm.AAWjF6fH, dbnzy8qdm.ETXmI, dbnzy8qdm.yzolvGg, dbnzy8qdm.ul9uLJUM, dbnzy8qdm.LyrUgTu, tywTk.f6rOkeW(new khwFzL(dbnzy8qdm.whjgU, i2, dbnzy8qdm.QVd7WzeM)), dbnzy8qdm.ADIKda));
        dbnzy8qdm.wZgCypW = f6rOkeW4;
        dbnzy8qdm.K9OlLG = tywTk.f6rOkeW(new hp(dbnzy8qdm.f6rOkeW, dbnzy8qdm.AAWjF6fH, dbnzy8qdm.ADIKda, tywTk.f6rOkeW(new ld9AgrP2i(i4, f6rOkeW4)), 3));
        return dbnzy8qdm;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL whjgU = FUSQDn.whjgU(JkQtyAtxq.class);
        whjgU.QVd7WzeM = LIBRARY_NAME;
        whjgU.whjgU(CWnn3LT3.f6rOkeW(firebaseSessionsComponent));
        whjgU.wZgCypW = new hLre3N(13);
        whjgU.ul9uLJUM();
        FUSQDn ezDzCv6 = whjgU.ezDzCv6();
        LGOwEirfL whjgU2 = FUSQDn.whjgU(oHnnPd6.class);
        whjgU2.QVd7WzeM = "fire-sessions-component";
        whjgU2.whjgU(CWnn3LT3.f6rOkeW(appContext));
        whjgU2.whjgU(CWnn3LT3.f6rOkeW(backgroundDispatcher));
        whjgU2.whjgU(CWnn3LT3.f6rOkeW(blockingDispatcher));
        whjgU2.whjgU(CWnn3LT3.f6rOkeW(firebaseApp));
        whjgU2.whjgU(CWnn3LT3.f6rOkeW(firebaseInstallationsApi));
        whjgU2.whjgU(new CWnn3LT3(transportFactory, 1, 1));
        whjgU2.wZgCypW = new hLre3N(14);
        return oq9Xze3p.w1oFEcp8(ezDzCv6, whjgU2.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "3.0.7"));
    }
}
