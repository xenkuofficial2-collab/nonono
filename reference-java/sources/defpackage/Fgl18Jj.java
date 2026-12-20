package defpackage;

import android.graphics.Typeface;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Fgl18Jj implements vcdmTr {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Fgl18Jj(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.ADIKda;
        Object obj5 = this.AAWjF6fH;
        switch (i) {
            case 0:
                tfQrfllm9 tfqrfllm9 = (tfQrfllm9) obj5;
                QgHYEH whjgU = ((YrPbMf) tfqrfllm9.yzolvGg).whjgU((lCFmWy0v) obj, (ZSYDwg6) obj2, ((guTeYB) obj3).f6rOkeW, ((WBBd5wyS) obj4).f6rOkeW);
                if (whjgU instanceof dJL20v) {
                    Object obj6 = ((dJL20v) whjgU).ADIKda;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                GLRender_lv1 lv1Var = new GLRender_lv1(whjgU, tfqrfllm9.qLct9R1Ik);
                tfqrfllm9.qLct9R1Ik = lv1Var;
                Object obj7 = lv1Var.ETXmI;
                obj7.getClass();
                return (Typeface) obj7;
            default:
                dLG4I dlg4i = (dLG4I) obj5;
                int intValue = ((Integer) obj2).intValue();
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                ((j1UP3eec) obj).getClass();
                if ((intValue2 & 48) == 0) {
                    intValue2 |= a9wpCYS.l844Z(intValue) ? 32 : 16;
                }
                if (a9wpCYS.EdgpIq(intValue2 & 1, (intValue2 & Token.LOCAL_BLOCK) != 144)) {
                    LHPC59I lhpc59i = (LHPC59I) PoseTrack_rd08e8Krg.whjgU.get(intValue);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(oeH2scV0n);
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
                    String str = lhpc59i.whjgU;
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.HFMOOd6dn(lhpc59i);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    Object obj8 = FIgRr.f6rOkeW;
                    if (HFMOOd6dn || NypfFTf == obj8) {
                        NypfFTf = new Yes2mo(dlg4i, lhpc59i, 1);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf;
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(lhpc59i);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf2 == obj8) {
                        NypfFTf2 = new JbZ5MYnp(lhpc59i, 1);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    PoseTrack_rd08e8Krg.whjgU(str, oeH2scV0n2, false, (HZG6iE9) NypfFTf2, a9wpCYS, 0, 4);
                    a9wpCYS.VqSO4Lt(true);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return RHta768t.f6rOkeW;
        }
    }
}
