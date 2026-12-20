package defpackage;

/* loaded from: classes.dex */
public final class wPwDD95za extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH = 1;
    public final /* synthetic */ DataModel_TXEfk3 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public wPwDD95za(g6 g6Var, wL89hH0Zv wl89hh0zv, DataModel_TXEfk3 tXEfk3) {
        super(1);
        this.QVd7WzeM = tXEfk3;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        wvdViqo9 wvdviqo9 = wvdViqo9.ADIKda;
        DataModel_TXEfk3 tXEfk3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                wL89hH0Zv wl89hh0zv = (wL89hH0Zv) obj;
                if (!wl89hh0zv.v1apS) {
                    return wvdViqo9.AAWjF6fH;
                }
                if (wl89hh0zv.kYyJL6z != null) {
                    C7CkTP.whjgU("DragAndDropTarget self reference must be null at the start Ads_of a drag and drop session");
                }
                wl89hh0zv.kYyJL6z = null;
                tXEfk3.ADIKda = tXEfk3.ADIKda;
                return wvdviqo9;
            default:
                if (!((Xm33h) obj).u7AVZt5) {
                    return wvdviqo9;
                }
                tXEfk3.ADIKda = false;
                return wvdViqo9.QVd7WzeM;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public wPwDD95za(DataModel_TXEfk3 tXEfk3) {
        super(1);
        this.QVd7WzeM = tXEfk3;
    }
}
