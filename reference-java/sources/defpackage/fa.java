package defpackage;

/* loaded from: classes2.dex */
public final class fa extends pq {
    public final /* synthetic */ int AAWjF6fH = 0;
    public final Object QVd7WzeM;

    public fa(JFQRMx jFQRMx) {
        this.QVd7WzeM = jFQRMx;
    }

    @Override // defpackage.pq, java.util.concurrent.Future
    public boolean cancel(boolean Ads_z) {
        switch (this.AAWjF6fH) {
            case 0:
                ((JFQRMx) this.QVd7WzeM).pCMOplmOO();
                return this.ADIKda.cancel(Ads_z);
            default:
                return super.cancel(Ads_z);
        }
    }

    public void ezDzCv6() {
        f6rOkeW(this.QVd7WzeM);
    }

    public fa(Object obj) {
        this.QVd7WzeM = obj;
    }
}
