package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.eureka.keytools.R;
import defpackage.A9wpCYS;
import defpackage.FIgRr;
import defpackage.GDlMcAC;
import defpackage.Gq6OQX;
import defpackage.HZG6iE9;
import defpackage.Krchmp;
import defpackage.MwZD1f;
import defpackage.OOGkKes;
import defpackage.RHta768t;
import defpackage.UeIFbT8;
import defpackage.aKkBB3WU;
import defpackage.bcOBOeMNL;
import defpackage.dLG4I;
import defpackage.dlRYbzBTh;
import defpackage.gFtJR2g0;
import defpackage.khwFzL;
import defpackage.mLnolHr;
import defpackage.oj5H9Ng;
import defpackage.qUliFDI;
import defpackage.qqwvC3;
import defpackage.wD1oe4;
import defpackage.wMIEmhTEE;
import defpackage.xxxBs8;

/* loaded from: classes.dex */
public final class iPX7E8r implements GDlMcAC {
    public final /* synthetic */ xxxBs8 AAWjF6fH;
    public final /* synthetic */ mLnolHr ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ qqwvC3 QVd7WzeM;

    public iPX7E8r(mLnolHr mlnolhr, xxxBs8 xxxbs8, qqwvC3 qqwvc3, bcOBOeMNL bcoboemnl) {
        this.ADIKda = mlnolhr;
        this.AAWjF6fH = xxxbs8;
        this.QVd7WzeM = qqwvc3;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        xxxBs8 l844Z;
        oj5H9Ng oj5h9ng = (oj5H9Ng) obj;
        A9wpCYS a9wpCYS = (A9wpCYS) obj2;
        ((Number) obj3).intValue();
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj4 = FIgRr.f6rOkeW;
        if (NypfFTf == obj4) {
            NypfFTf = new Gq6OQX(oj5h9ng, new UeIFbT8(this.ETXmI, 15));
            a9wpCYS.IlzY9q(NypfFTf);
        }
        Gq6OQX gq6OQX = (Gq6OQX) NypfFTf;
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (NypfFTf2 == obj4) {
            NypfFTf2 = new dlRYbzBTh(new khwFzL(gq6OQX));
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        dlRYbzBTh dlrybzbth = (dlRYbzBTh) NypfFTf2;
        mLnolHr mlnolhr = this.ADIKda;
        if (mlnolhr != null) {
            a9wpCYS.rinpGNjq6(1743490539);
            a9wpCYS.rinpGNjq6(887527095);
            Object obj5 = Krchmp.f6rOkeW;
            if (obj5 != null) {
                a9wpCYS.rinpGNjq6(1345648624);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(1345697697);
                View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(view);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf3 == obj4) {
                    Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                    NypfFTf3 = tag instanceof qUliFDI ? (qUliFDI) tag : null;
                    if (NypfFTf3 == null) {
                        NypfFTf3 = new MwZD1f(view);
                        view.setTag(R.id.compose_prefetch_scheduler, NypfFTf3);
                    }
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                obj5 = (qUliFDI) NypfFTf3;
                a9wpCYS.VqSO4Lt(false);
            }
            Object obj6 = obj5;
            a9wpCYS.VqSO4Lt(false);
            Object[] objArr = {mlnolhr, gq6OQX, dlrybzbth, obj6};
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(mlnolhr) | a9wpCYS.ADIKda(gq6OQX) | a9wpCYS.ADIKda(dlrybzbth) | a9wpCYS.ADIKda(obj6);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf4 == obj4) {
                Object wd1oe4 = new wD1oe4(mlnolhr, gq6OQX, dlrybzbth, obj6, 2);
                a9wpCYS.IlzY9q(wd1oe4);
                NypfFTf4 = wd1oe4;
            }
            wMIEmhTEE.AAWjF6fH(objArr, (dLG4I) NypfFTf4, a9wpCYS);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.rinpGNjq6(1744076749);
            a9wpCYS.VqSO4Lt(false);
        }
        int i = OOGkKes.f6rOkeW;
        xxxBs8 xxxbs8 = this.AAWjF6fH;
        if (mlnolhr != null && (l844Z = xxxbs8.l844Z(new TraversablePrefetchStateModifierElement(mlnolhr))) != null) {
            xxxbs8 = l844Z;
        }
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(gq6OQX);
        Object obj7 = this.QVd7WzeM;
        boolean HFMOOd6dn4 = HFMOOd6dn3 | a9wpCYS.HFMOOd6dn(obj7);
        Object NypfFTf5 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn4 || NypfFTf5 == obj4) {
            NypfFTf5 = new aKkBB3WU(gq6OQX, 2, obj7);
            a9wpCYS.IlzY9q(NypfFTf5);
        }
        gFtJR2g0.VqSO4Lt(dlrybzbth, xxxbs8, (HZG6iE9) NypfFTf5, a9wpCYS, 8);
        return RHta768t.f6rOkeW;
    }
}
