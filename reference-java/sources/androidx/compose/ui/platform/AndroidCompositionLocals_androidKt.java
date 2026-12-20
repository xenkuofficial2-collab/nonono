package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import com.eureka.keytools.R;
import defpackage.A9wpCYS;
import defpackage.D6dJM;
import defpackage.DCywwuP2j;
import defpackage.DPe15PS;
import defpackage.FIgRr;
import defpackage.GYt7G;
import defpackage.HZG6iE9;
import defpackage.IFt6pd9;
import defpackage.JduPnt;
import defpackage.K77fg;
import defpackage.LpbzFiZgh;
import defpackage.Lx7yhqxL2;
import defpackage.NxckT;
import defpackage.RHta768t;
import defpackage.RyRPy;
import defpackage.SFHymAY;
import defpackage.ahYTF0COw;
import defpackage.b2K87u;
import defpackage.bcOBOeMNL;
import defpackage.bjqj4mf;
import defpackage.cSqHlS8T;
import defpackage.cqk7wOl6;
import defpackage.d1j8kzvbl;
import defpackage.dLG4I;
import defpackage.fAn67;
import defpackage.gFtJR2g0;
import defpackage.h3ukQ;
import defpackage.jKCVpB2J;
import defpackage.jtMa5;
import defpackage.l8wZe;
import defpackage.lpDEzQ097;
import defpackage.mJxlXbh;
import defpackage.mbvbSS;
import defpackage.tGLTPiILI;
import defpackage.urkcZTMh;
import defpackage.v4TGs;
import defpackage.wMIEmhTEE;
import defpackage.x1Yof7A;
import defpackage.xd5R7wH;
import defpackage.y3WcCjnEh;
import defpackage.y40;
import defpackage.yDcdHD8C;
import defpackage.yodcED4m3;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final jtMa5 f6rOkeW = new jtMa5(h3ukQ.ETXmI);
    public static final jKCVpB2J whjgU = new jKCVpB2J(h3ukQ.yzolvGg);
    public static final jtMa5 ezDzCv6 = new jtMa5(b2K87u.LyrUgTu);
    public static final jKCVpB2J ul9uLJUM = new jKCVpB2J(h3ukQ.LyrUgTu);
    public static final jKCVpB2J l844Z = new jKCVpB2J(h3ukQ.wZgCypW);
    public static final jKCVpB2J UgSSdblux = new jKCVpB2J(h3ukQ.K9OlLG);

    public static final void f6rOkeW(x1Yof7A x1yof7a, HZG6iE9 hZG6iE9, A9wpCYS a9wpCYS, int i) {
        boolean areAllPrimitivesSupported;
        LinkedHashMap linkedHashMap;
        boolean z;
        a9wpCYS.tGbU5au(-520299287);
        int i2 = (a9wpCYS.ADIKda(x1yof7a) ? 4 : 2) | i | (a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Context context = x1yof7a.getContext();
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = lpDEzQ097.Nz1TwXGk(new Configuration(context.getResources().getConfiguration()));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = new mJxlXbh(3, bcoboemnl);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            x1yof7a.setConfigurationChangeObserver((dLG4I) NypfFTf2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = new cSqHlS8T(context);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            cSqHlS8T csqhls8t = (cSqHlS8T) NypfFTf3;
            JduPnt viewTreeOwners = x1yof7a.getViewTreeOwners();
            if (viewTreeOwners == null) {
                xd5R7wH.UgSSdblux("Called when the ViewTreeOwnersAvailability is not yet in Available state");
                return;
            }
            bjqj4mf bjqj4mfVar = viewTreeOwners.whjgU;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj) {
                Object parent = x1yof7a.getParent();
                parent.getClass();
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = DPe15PS.class.getSimpleName() + ':' + str;
                y40 UgSSdblux2 = bjqj4mfVar.UgSSdblux();
                Bundle pCMOplmOO = UgSSdblux2.pCMOplmOO(str2);
                if (pCMOplmOO != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : pCMOplmOO.keySet()) {
                        ArrayList parcelableArrayList = pCMOplmOO.getParcelableArrayList(str3);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str3, parcelableArrayList);
                    }
                } else {
                    linkedHashMap = null;
                }
                b2K87u b2k87u = b2K87u.lfEweIeJ;
                jKCVpB2J jkcvpb2j = fAn67.f6rOkeW;
                y3WcCjnEh y3wccjneh = new y3WcCjnEh(linkedHashMap, b2k87u);
                try {
                    UgSSdblux2.VqSO4Lt(str2, new yodcED4m3(1, y3wccjneh));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Object lx7yhqxL2 = new Lx7yhqxL2(y3wccjneh, new D6dJM(z, UgSSdblux2, str2));
                a9wpCYS.IlzY9q(lx7yhqxL2);
                NypfFTf4 = lx7yhqxL2;
            }
            Object obj2 = (Lx7yhqxL2) NypfFTf4;
            boolean ADIKda = a9wpCYS.ADIKda(obj2);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf5 == obj) {
                NypfFTf5 = new mJxlXbh(4, obj2);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf5, a9wpCYS);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == obj) {
                if (Build.VERSION.SDK_INT >= 31) {
                    areAllPrimitivesSupported = ((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2);
                    if (areAllPrimitivesSupported) {
                        NypfFTf6 = new tGLTPiILI(x1yof7a.getView(), 0);
                        a9wpCYS.IlzY9q(NypfFTf6);
                    }
                }
                NypfFTf6 = new urkcZTMh();
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            K77fg k77fg = (K77fg) NypfFTf6;
            Configuration configuration = (Configuration) bcoboemnl.getValue();
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (NypfFTf7 == obj) {
                NypfFTf7 = new LpbzFiZgh();
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            LpbzFiZgh lpbzFiZgh = (LpbzFiZgh) NypfFTf7;
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            Object obj3 = NypfFTf8;
            if (NypfFTf8 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                a9wpCYS.IlzY9q(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            if (NypfFTf9 == obj) {
                NypfFTf9 = new IFt6pd9(configuration3, lpbzFiZgh);
                a9wpCYS.IlzY9q(NypfFTf9);
            }
            IFt6pd9 iFt6pd9 = (IFt6pd9) NypfFTf9;
            boolean ADIKda2 = a9wpCYS.ADIKda(context);
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf10 == obj) {
                NypfFTf10 = new SFHymAY(context, 0, iFt6pd9);
                a9wpCYS.IlzY9q(NypfFTf10);
            }
            wMIEmhTEE.pCMOplmOO(lpbzFiZgh, (dLG4I) NypfFTf10, a9wpCYS);
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            if (NypfFTf11 == obj) {
                NypfFTf11 = new NxckT();
                a9wpCYS.IlzY9q(NypfFTf11);
            }
            NxckT nxckT = (NxckT) NypfFTf11;
            Object NypfFTf12 = a9wpCYS.NypfFTf();
            if (NypfFTf12 == obj) {
                NypfFTf12 = new cqk7wOl6(nxckT);
                a9wpCYS.IlzY9q(NypfFTf12);
            }
            cqk7wOl6 cqk7wol6 = (cqk7wOl6) NypfFTf12;
            boolean ADIKda3 = a9wpCYS.ADIKda(context);
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf13 == obj) {
                NypfFTf13 = new SFHymAY(context, 1, cqk7wol6);
                a9wpCYS.IlzY9q(NypfFTf13);
            }
            wMIEmhTEE.pCMOplmOO(nxckT, (dLG4I) NypfFTf13, a9wpCYS);
            GYt7G gYt7G = RyRPy.v1apS;
            gFtJR2g0.ul9uLJUM(new l8wZe[]{f6rOkeW.f6rOkeW((Configuration) bcoboemnl.getValue()), whjgU.f6rOkeW(context), v4TGs.f6rOkeW.f6rOkeW(viewTreeOwners.f6rOkeW), mbvbSS.f6rOkeW.f6rOkeW(bjqj4mfVar), fAn67.f6rOkeW.f6rOkeW(obj2), UgSSdblux.f6rOkeW(x1yof7a.getView()), ul9uLJUM.f6rOkeW(lpbzFiZgh), l844Z.f6rOkeW(nxckT), gYt7G.f6rOkeW(Boolean.valueOf(((Boolean) a9wpCYS.QVd7WzeM(gYt7G)).booleanValue() | x1yof7a.getScrollCaptureInProgress$ui_release())), RyRPy.ETXmI.f6rOkeW(k77fg)}, ahYTF0COw.ABtCvv(1059770793, new DCywwuP2j(x1yof7a, csqhls8t, hZG6iE9), a9wpCYS), a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new yDcdHD8C(x1yof7a, hZG6iE9, i);
        }
    }

    public static final GYt7G getLocalLifecycleOwner() {
        return v4TGs.f6rOkeW;
    }

    public static final void whjgU(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
