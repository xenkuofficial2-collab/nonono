package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.eureka.keytools.R;
import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_VyPP7qkcd extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ VJuqY7Vsp QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_VyPP7qkcd(VJuqY7Vsp vJuqY7Vsp, HZG6iE9 hZG6iE9, int i) {
        super(2);
        this.AAWjF6fH = i;
        this.QVd7WzeM = vJuqY7Vsp;
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        HZG6iE9 hZG6iE9 = this.ETXmI;
        VJuqY7Vsp vJuqY7Vsp = this.QVd7WzeM;
        int i2 = 1;
        int i3 = 0;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    AndroidCompositionLocals_androidKt.f6rOkeW(vJuqY7Vsp.ADIKda, hZG6iE9, a9wpCYS, 0);
                    break;
                }
            default:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    Graphics_x1Yof7A x1yof7a = vJuqY7Vsp.ADIKda;
                    Object tag = x1yof7a.getTag(R.id.inspection_slot_table_set);
                    Skjdi skjdi = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof ySPXLQfd) && !(tag instanceof ruJt8t))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = x1yof7a.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof ySPXLQfd) && !(tag2 instanceof ruJt8t))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        ffmSgA9Py ffmsga9py = a9wpCYS2.EdgpIq;
                        if (ffmsga9py == null) {
                            ffmsga9py = new ffmSgA9Py(a9wpCYS2.pCMOplmOO);
                            a9wpCYS2.EdgpIq = ffmsga9py;
                        }
                        set.add(ffmsga9py);
                        a9wpCYS2.VqSO4Lt = true;
                        a9wpCYS2.YjE2wtb2 = true;
                        a9wpCYS2.ezDzCv6.UgSSdblux();
                        a9wpCYS2.j8bBm6Bc.UgSSdblux();
                        yCstJF ycstjf = a9wpCYS2.Nz1TwXGk;
                        C5oBVE c5oBVE = ycstjf.f6rOkeW;
                        ycstjf.l844Z = c5oBVE.qLct9R1Ik;
                        ycstjf.UgSSdblux = c5oBVE.rj2oTU;
                    }
                    boolean ADIKda = a9wpCYS2.ADIKda(vJuqY7Vsp);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (ADIKda || NypfFTf == ss1Var) {
                        NypfFTf = new D8e8vfH(vJuqY7Vsp, skjdi, i3);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf, x1yof7a);
                    boolean ADIKda2 = a9wpCYS2.ADIKda(vJuqY7Vsp);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (ADIKda2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new D8e8vfH(vJuqY7Vsp, skjdi, i2);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf2, x1yof7a);
                    EffectDef_gFtJR2g0.ezDzCv6(ASzoc.f6rOkeW.f6rOkeW(set), EffectDef_ahYTF0COw.ABtCvv(-280240369, new PoseTrack_VyPP7qkcd(vJuqY7Vsp, hZG6iE9, i3), a9wpCYS2), a9wpCYS2, 56);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
