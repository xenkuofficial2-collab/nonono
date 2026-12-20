package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class vrjPa5r implements dLG4I {
    public final /* synthetic */ DataModel_EyVXRY AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ vrjPa5r(int i, DataModel_EyVXRY eyVXRY) {
        this.ADIKda = i;
        this.AAWjF6fH = eyVXRY;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_EyVXRY eyVXRY = this.AAWjF6fH;
        switch (i) {
            case 0:
                faUi95Od faui95od = (faUi95Od) obj;
                faui95od.getClass();
                eyVXRY.ADIKda = faui95od;
                return rHta768t;
            case 1:
                faUi95Od faui95od2 = (faUi95Od) obj;
                faui95od2.getClass();
                eyVXRY.ADIKda = faui95od2;
                return rHta768t;
            case 2:
                F6ohoFf f6ohoFf = (F6ohoFf) obj;
                f6ohoFf.getClass();
                eyVXRY.ADIKda = f6ohoFf;
                return rHta768t;
            case 3:
                dKlOwe dklowe = (dKlOwe) obj;
                dklowe.getClass();
                PoseTrack_mLnolHr mlnolhr = ((PoseTrack_LUdKpL) dklowe).LjzdkTaiR;
                List list = (List) eyVXRY.ADIKda;
                if (list != null) {
                    list.add(mlnolhr);
                } else {
                    list = oq9Xze3p.EdgpIq(mlnolhr);
                }
                eyVXRY.ADIKda = list;
                return wvdViqo9.AAWjF6fH;
            default:
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae.getClass();
                eyVXRY.ADIKda = xsf5ve8ae;
                return rHta768t;
        }
    }
}
