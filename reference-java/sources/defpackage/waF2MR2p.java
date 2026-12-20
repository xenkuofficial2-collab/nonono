package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class waF2MR2p implements HZG6iE9 {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I QVd7WzeM;

    public /* synthetic */ waF2MR2p(int i, dLG4I dlg4i, List list) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = dlg4i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dLG4I dlg4i = this.QVd7WzeM;
        List list = this.AAWjF6fH;
        int intValue = ((Integer) obj).intValue();
        int intValue2 = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                ArrayList arrayList = new ArrayList(list);
                if (intValue >= 0 && intValue < arrayList.size() && intValue2 >= 0 && intValue2 < arrayList.size()) {
                    arrayList.add(intValue2, arrayList.remove(intValue));
                    dlg4i.invoke(arrayList);
                    break;
                }
                break;
            default:
                ArrayList Dvw0y = BVWVeKmIb.Dvw0y(list);
                if (intValue >= 0 && intValue < Dvw0y.size() && intValue2 >= 0 && intValue2 < Dvw0y.size()) {
                    Dvw0y.add(intValue2, Dvw0y.remove(intValue));
                    dlg4i.invoke(Dvw0y);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
