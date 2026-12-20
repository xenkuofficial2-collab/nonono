package defpackage;

/* loaded from: classes.dex */
public final class zEHIRWG extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ DataModel_EyVXRY QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ zEHIRWG(int i, DataModel_EyVXRY eyVXRY) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = eyVXRY;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean Ads_z;
        int i = this.AAWjF6fH;
        DataModel_EyVXRY eyVXRY = this.QVd7WzeM;
        switch (i) {
            case 0:
                eyVXRY.ADIKda = (WQHbpS) obj;
                return Boolean.TRUE;
            case 1:
                Xm33h xm33h = (Xm33h) obj;
                Object obj2 = eyVXRY.ADIKda;
                if (obj2 == null && xm33h.u7AVZt5) {
                    eyVXRY.ADIKda = xm33h;
                } else if (obj2 != null) {
                    xm33h.getClass();
                }
                return Boolean.TRUE;
            default:
                Object obj3 = (dKlOwe) obj;
                if (((WPeoRG) obj3).ADIKda.v1apS) {
                    eyVXRY.ADIKda = obj3;
                    Ads_z = false;
                } else {
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
        }
    }
}
