package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class mdluh implements dLG4I {
    public final /* synthetic */ wrznDVW AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;

    public /* synthetic */ mdluh(wrznDVW wrzndvw, DataModel_ku1nCC8J ku1ncc8j, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = wrzndvw;
        this.QVd7WzeM = ku1ncc8j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
        wrznDVW wrzndvw = this.AAWjF6fH;
        switch (i) {
            case 0:
                nyPG7 nypg7 = (nyPG7) obj;
                nypg7.getClass();
                Timeline_G5BExk.hI1BdXh(ku1ncc8j, wrzndvw.f6rOkeW, nypg7);
                break;
            default:
                List list = (List) obj;
                list.getClass();
                Timeline_G5BExk.xiLTFQbO(ku1ncc8j, wrzndvw.f6rOkeW, list);
                break;
        }
        return rHta768t;
    }
}
