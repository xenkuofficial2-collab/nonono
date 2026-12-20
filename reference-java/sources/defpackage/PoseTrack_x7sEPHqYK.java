package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_x7sEPHqYK implements HZG6iE9 {
    public final /* synthetic */ OeH2scV0n AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ PoseTrack_I5TUgJER QVd7WzeM;

    public /* synthetic */ PoseTrack_x7sEPHqYK(OeH2scV0n oeH2scV0n, PoseTrack_I5TUgJER i5TUgJER) {
        this.ADIKda = 1;
        this.AAWjF6fH = oeH2scV0n;
        this.QVd7WzeM = i5TUgJER;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        OeH2scV0n oeH2scV0n = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_I5TUgJER i5TUgJER = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                PoseTrack_smRyB1C.f6rOkeW(oeH2scV0n, i5TUgJER, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(55));
                break;
            case 1:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    ViewParent parent = ((View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux)).getParent();
                    uIjubis uijubis = parent instanceof uIjubis ? (uIjubis) parent : null;
                    Window window = uijubis != null ? uijubis.getWindow() : null;
                    boolean ADIKda = a9wpCYS.ADIKda(window);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (ADIKda || NypfFTf == ss1Var) {
                        NypfFTf = new GLRender_N2FX9(0, window);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf, a9wpCYS);
                    FillElement fillElement = K1RHrz.ezDzCv6;
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == ss1Var) {
                        NypfFTf2 = H6OWkXZ5h.ETXmI(a9wpCYS);
                    }
                    xxxBs8 UgSSdblux = MediaCodec_X5PRUel.UgSSdblux(fillElement, (fz3a4) NypfFTf2, null, false, null, this.AAWjF6fH, 28);
                    WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
                    xxxBs8 bZnQgG = EffectDef_vg0.bZnQgG(UgSSdblux, new ZCMrCxvb(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).ezDzCv6, PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).l844Z));
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.qLct9R1Ik, false);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, bZnQgG);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    lwH0w.O6GpiiET(0, i5TUgJER, a9wpCYS, true);
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                EffectDef_ts0.QVd7WzeM(oeH2scV0n, i5TUgJER, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(49));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_x7sEPHqYK(OeH2scV0n oeH2scV0n, PoseTrack_I5TUgJER i5TUgJER, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = oeH2scV0n;
        this.QVd7WzeM = i5TUgJER;
    }
}
