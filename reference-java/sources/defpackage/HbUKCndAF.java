package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class HbUKCndAF implements vcdmTr {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ List ADIKda;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ dLG4I QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ ArrayList yzolvGg;

    public HbUKCndAF(List list, String str, dLG4I dlg4i, HZG6iE9 hZG6iE9, ArrayList arrayList, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.ADIKda = list;
        this.AAWjF6fH = str;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = hZG6iE9;
        this.yzolvGg = arrayList;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
        this.K9OlLG = bcoboemnl3;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        Object obj5 = (elyh0W) obj;
        int intValue = ((Number) obj2).intValue();
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (a9wpCYS.HFMOOd6dn(obj5) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= a9wpCYS.l844Z(intValue) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i & 1, (i & Token.DOTDOT) != 146)) {
            Object obj6 = this.ADIKda.get(intValue);
            int i2 = i & Token.VAR;
            x1tKun x1tkun = (x1tKun) obj6;
            a9wpCYS.rinpGNjq6(1858945325);
            EffectDef_q6Jrxn.ADIKda(null, a9wpCYS, 0);
            String str = x1tkun.l844Z;
            Object obj7 = this.AAWjF6fH;
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(str, obj7);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj7);
            Object obj8 = this.QVd7WzeM;
            boolean HFMOOd6dn2 = HFMOOd6dn | a9wpCYS.HFMOOd6dn(obj8) | a9wpCYS.HFMOOd6dn(x1tkun);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj9 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj9) {
                NypfFTf = new CYdfdl(1, obj7, obj8, x1tkun);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(x1tkun);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj9) {
                NypfFTf2 = new iRBtidTS4(x1tkun, this.LyrUgTu, 0);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf2;
            Object obj10 = this.ETXmI;
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(obj10) | a9wpCYS.HFMOOd6dn(x1tkun);
            Object obj11 = this.yzolvGg;
            boolean ADIKda = HFMOOd6dn4 | a9wpCYS.ADIKda(obj11);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf3 == obj9) {
                NypfFTf3 = new CYdfdl(2, obj10, x1tkun, obj11);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf3;
            boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(x1tkun);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf4 == obj9) {
                NypfFTf4 = new iRBtidTS4(x1tkun, this.wZgCypW, 1);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf4;
            boolean HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(x1tkun);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf5 == obj9) {
                NypfFTf5 = new iRBtidTS4(x1tkun, this.K9OlLG, 2);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            EffectDef_q6Jrxn.AAWjF6fH(intValue, x1tkun, efpUr, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, (OeH2scV0n) NypfFTf5, null, a9wpCYS, (i2 >> 3) & 14);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
