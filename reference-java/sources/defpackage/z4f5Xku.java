package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class z4f5Xku implements YsV9M {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I ETXmI;
    public final /* synthetic */ dLG4I LyrUgTu;
    public final /* synthetic */ dLG4I QVd7WzeM;
    public final /* synthetic */ dLG4I wZgCypW;
    public final /* synthetic */ dLG4I yzolvGg;

    public /* synthetic */ z4f5Xku(List list, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, dLG4I dlg4i4, dLG4I dlg4i5, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = dlg4i2;
        this.yzolvGg = dlg4i3;
        this.LyrUgTu = dlg4i4;
        this.wZgCypW = dlg4i5;
    }

    @Override // defpackage.YsV9M
    public final Object UgSSdblux(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ss1 ss1Var = FIgRr.f6rOkeW;
        dLG4I dlg4i = this.wZgCypW;
        dLG4I dlg4i2 = this.LyrUgTu;
        dLG4I dlg4i3 = this.yzolvGg;
        dLG4I dlg4i4 = this.ETXmI;
        dLG4I dlg4i5 = this.QVd7WzeM;
        List list = this.AAWjF6fH;
        switch (i) {
            case 0:
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                xxxBs8 xxxbs8 = (xxxBs8) obj3;
                boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj5;
                int intValue = ((Integer) obj6).intValue();
                xsf5ve8ae.getClass();
                xxxbs8.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : list) {
                    if (!EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj7).f6rOkeW, xsf5ve8ae.f6rOkeW)) {
                        arrayList.add(obj7);
                    }
                }
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj8 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(((Timeline_xsf5Ve8AE) obj8).whjgU);
                }
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(dlg4i5) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf == ss1Var) {
                    NypfFTf = new x2dnb(dlg4i5, xsf5ve8ae, 2);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf;
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(dlg4i4) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new x2dnb(dlg4i4, xsf5ve8ae, 3);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf2;
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(dlg4i3) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                    NypfFTf3 = new x2dnb(dlg4i3, xsf5ve8ae, 4);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf3;
                boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(dlg4i2) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf4 == ss1Var) {
                    NypfFTf4 = new x2dnb(dlg4i2, xsf5ve8ae, 5);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf4;
                boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf5 == ss1Var) {
                    NypfFTf5 = new x2dnb(dlg4i, xsf5ve8ae, 6);
                    a9wpCYS.IlzY9q(NypfFTf5);
                }
                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf5;
                boolean HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(dlg4i5) | a9wpCYS.ADIKda(xsf5ve8ae);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn6 || NypfFTf6 == ss1Var) {
                    NypfFTf6 = new dtB2R(dlg4i5, xsf5ve8ae, 2);
                    a9wpCYS.IlzY9q(NypfFTf6);
                }
                PoseTrack_Ws70Ncn.UgSSdblux(xsf5ve8ae, booleanValue, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, null, oeH2scV0n5, booleanValue2, xxxbs8, (dLG4I) NypfFTf6, arrayList2, a9wpCYS, (intValue & Token.VAR) | ((intValue << 15) & 234881024) | ((intValue << 21) & 1879048192), 64);
                break;
            default:
                Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj;
                boolean booleanValue3 = ((Boolean) obj2).booleanValue();
                xxxBs8 xxxbs82 = (xxxBs8) obj3;
                boolean booleanValue4 = ((Boolean) obj4).booleanValue();
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj5;
                int intValue2 = ((Integer) obj6).intValue();
                xsf5ve8ae2.getClass();
                xxxbs82.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj9 : list) {
                    if (!EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj9).f6rOkeW, xsf5ve8ae2.f6rOkeW)) {
                        arrayList3.add(obj9);
                    }
                }
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj10 = arrayList3.get(i3);
                    i3++;
                    arrayList4.add(((Timeline_xsf5Ve8AE) obj10).whjgU);
                }
                boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(dlg4i5) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf7 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn7 || NypfFTf7 == ss1Var) {
                    NypfFTf7 = new x2dnb(dlg4i5, xsf5ve8ae2, 10);
                    a9wpCYS2.IlzY9q(NypfFTf7);
                }
                OeH2scV0n oeH2scV0n6 = (OeH2scV0n) NypfFTf7;
                boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(dlg4i4) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf8 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn8 || NypfFTf8 == ss1Var) {
                    NypfFTf8 = new x2dnb(dlg4i4, xsf5ve8ae2, 11);
                    a9wpCYS2.IlzY9q(NypfFTf8);
                }
                OeH2scV0n oeH2scV0n7 = (OeH2scV0n) NypfFTf8;
                boolean HFMOOd6dn9 = a9wpCYS2.HFMOOd6dn(dlg4i3) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf9 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn9 || NypfFTf9 == ss1Var) {
                    NypfFTf9 = new x2dnb(dlg4i3, xsf5ve8ae2, 12);
                    a9wpCYS2.IlzY9q(NypfFTf9);
                }
                OeH2scV0n oeH2scV0n8 = (OeH2scV0n) NypfFTf9;
                boolean HFMOOd6dn10 = a9wpCYS2.HFMOOd6dn(dlg4i2) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf10 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn10 || NypfFTf10 == ss1Var) {
                    NypfFTf10 = new x2dnb(dlg4i2, xsf5ve8ae2, 7);
                    a9wpCYS2.IlzY9q(NypfFTf10);
                }
                OeH2scV0n oeH2scV0n9 = (OeH2scV0n) NypfFTf10;
                boolean HFMOOd6dn11 = a9wpCYS2.HFMOOd6dn(dlg4i) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf11 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn11 || NypfFTf11 == ss1Var) {
                    NypfFTf11 = new x2dnb(dlg4i, xsf5ve8ae2, 8);
                    a9wpCYS2.IlzY9q(NypfFTf11);
                }
                OeH2scV0n oeH2scV0n10 = (OeH2scV0n) NypfFTf11;
                boolean HFMOOd6dn12 = a9wpCYS2.HFMOOd6dn(dlg4i5) | a9wpCYS2.ADIKda(xsf5ve8ae2);
                Object NypfFTf12 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn12 || NypfFTf12 == ss1Var) {
                    NypfFTf12 = new dtB2R(dlg4i5, xsf5ve8ae2, 5);
                    a9wpCYS2.IlzY9q(NypfFTf12);
                }
                PoseTrack_Ws70Ncn.UgSSdblux(xsf5ve8ae2, booleanValue3, oeH2scV0n6, oeH2scV0n7, oeH2scV0n8, oeH2scV0n9, null, oeH2scV0n10, booleanValue4, xxxbs82, (dLG4I) NypfFTf12, arrayList4, a9wpCYS2, (intValue2 & Token.VAR) | ((intValue2 << 15) & 234881024) | ((intValue2 << 21) & 1879048192), 64);
                break;
        }
        return rHta768t;
    }
}
