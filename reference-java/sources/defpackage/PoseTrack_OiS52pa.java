package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class PoseTrack_OiS52pa {
    public static final jKCVpB2J f6rOkeW = new jKCVpB2J(new GLRender_PvFTkx0(10));
    public static final jKCVpB2J whjgU = new jKCVpB2J(new GLRender_PvFTkx0(11));
    public static final jKCVpB2J ezDzCv6 = new jKCVpB2J(new GLRender_PvFTkx0(12));

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        Object obj;
        PoseTrack_I5TUgJER i5TUgJER = EffectDef_dw.whjgU;
        a9wpCYS.tGbU5au(529876951);
        if (a9wpCYS.EdgpIq(i & 1, (i & 3) != 2)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                context.getClass();
                Object obj2 = null;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("language", null);
                Iterator it = BHyKwVlF6.wZgCypW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((BHyKwVlF6) next).ADIKda.equals(string)) {
                        obj2 = next;
                        break;
                    }
                }
                NypfFTf = new gmZTl04((BHyKwVlF6) obj2, new UI_PxYfQ(0, BHyKwVlF6.QVd7WzeM, HSF4q.class, "forDevice", "forDevice()Lcom/angkin/keyflow/i18n/AppLanguage;", 0, 0, 14), new YE3WO(context, 4));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            gmZTl04 gmztl04 = (gmZTl04) NypfFTf;
            UI_l8wZe f6rOkeW2 = ezDzCv6.f6rOkeW(gmztl04);
            DataModel_V5wTnZ v5wTnZ = gmztl04.ezDzCv6;
            UI_PxYfQ pxYfQ = gmztl04.f6rOkeW;
            BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) v5wTnZ.getValue();
            if (bHyKwVlF6 == null) {
                bHyKwVlF6 = (BHyKwVlF6) pxYfQ.f6rOkeW();
            }
            UI_l8wZe f6rOkeW3 = whjgU.f6rOkeW(bHyKwVlF6);
            BHyKwVlF6 bHyKwVlF62 = (BHyKwVlF6) gmztl04.ezDzCv6.getValue();
            if (bHyKwVlF62 == null) {
                bHyKwVlF62 = (BHyKwVlF6) pxYfQ.f6rOkeW();
            }
            switch (bHyKwVlF62.ordinal()) {
                case 0:
                    obj = Timeline_XuN3CnSN.f6rOkeW;
                    break;
                case 1:
                    obj = Timeline_s6ywdNNGm.whjgU;
                    break;
                case 2:
                    obj = Timeline_LBc4srNz.whjgU;
                    break;
                case 3:
                    obj = Model3D_reWT2Wwam.whjgU;
                    break;
                case 4:
                    obj = Timeline_PEq6RW8.whjgU;
                    break;
                case 5:
                    obj = Model3D_NuJAJB.whjgU;
                    break;
                case 6:
                    obj = Model3D_FOLpGrtA.whjgU;
                    break;
                case 7:
                    obj = Model3D_iKjF9NS.whjgU;
                    break;
                default:
                    Analytics_hLre3N.ADIKda();
                    return;
            }
            EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{f6rOkeW2, f6rOkeW3, f6rOkeW.f6rOkeW(obj)}, i5TUgJER, a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new kqX6QuKU(i, 12);
        }
    }

    public static final jKCVpB2J whjgU() {
        return f6rOkeW;
    }
}
