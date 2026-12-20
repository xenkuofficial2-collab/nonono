package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Ubrh8 implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ List QVd7WzeM;

    public /* synthetic */ Ubrh8(List list, dLG4I dlg4i) {
        this.ADIKda = 3;
        this.QVd7WzeM = list;
        this.AAWjF6fH = dlg4i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        List<Timeline_xsf5Ve8AE> list = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                dlg4i.invoke(intValue != 0 ? ((kwxop) list.get(intValue - 1)).f6rOkeW : null);
                break;
            case 1:
                LPY1tlpd lPY1tlpd = (LPY1tlpd) dlg4i.invoke(list.get(((Integer) obj).intValue()));
                if (lPY1tlpd != null) {
                    break;
                }
                break;
            case 2:
                dlg4i.invoke(Float.valueOf(((Number) list.get(((Integer) obj).intValue())).intValue()));
                break;
            case 3:
                DataModel_yluye yluyeVar = (DataModel_yluye) BVWVeKmIb.rhcemTaC(list, ((Integer) obj).intValue());
                if (yluyeVar != null) {
                    dlg4i.invoke(yluyeVar.ADIKda);
                    break;
                }
                break;
            case 4:
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae.getClass();
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae2 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae2.f6rOkeW, xsf5ve8ae.f6rOkeW)) {
                        xsf5ve8ae2 = xsf5ve8ae;
                    }
                    arrayList.add(xsf5ve8ae2);
                }
                dlg4i.invoke(arrayList);
                break;
            case 5:
                Timeline_xsf5Ve8AE xsf5ve8ae3 = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae3.getClass();
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae4 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae4.f6rOkeW, xsf5ve8ae3.f6rOkeW)) {
                        xsf5ve8ae4 = xsf5ve8ae3;
                    }
                    arrayList2.add(xsf5ve8ae4);
                }
                dlg4i.invoke(arrayList2);
                break;
            case 6:
                Timeline_xsf5Ve8AE xsf5ve8ae5 = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae5.getClass();
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae6 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae6.f6rOkeW, xsf5ve8ae5.f6rOkeW)) {
                        xsf5ve8ae6 = xsf5ve8ae5;
                    }
                    arrayList3.add(xsf5ve8ae6);
                }
                dlg4i.invoke(arrayList3);
                break;
            case 7:
                Timeline_xsf5Ve8AE xsf5ve8ae7 = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae7.getClass();
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae8 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae8.f6rOkeW, xsf5ve8ae7.f6rOkeW)) {
                        xsf5ve8ae8 = xsf5ve8ae7;
                    }
                    arrayList4.add(xsf5ve8ae8);
                }
                dlg4i.invoke(arrayList4);
                break;
            case 8:
                Timeline_xsf5Ve8AE xsf5ve8ae9 = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae9.getClass();
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae10 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae10.f6rOkeW, xsf5ve8ae9.f6rOkeW)) {
                        xsf5ve8ae10 = xsf5ve8ae9;
                    }
                    arrayList5.add(xsf5ve8ae10);
                }
                dlg4i.invoke(arrayList5);
                break;
            case 9:
                Timeline_xsf5Ve8AE xsf5ve8ae11 = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae11.getClass();
                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Timeline_xsf5Ve8AE xsf5ve8ae12 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae12.f6rOkeW, xsf5ve8ae11.f6rOkeW)) {
                        xsf5ve8ae12 = xsf5ve8ae11;
                    }
                    arrayList6.add(xsf5ve8ae12);
                }
                dlg4i.invoke(arrayList6);
                break;
            case 10:
                dlg4i.invoke(list.get(((Integer) obj).intValue()));
                break;
            default:
                dlg4i.invoke(list.get(((Integer) obj).intValue()));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ Ubrh8(int i, dLG4I dlg4i, List list) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = list;
    }
}
