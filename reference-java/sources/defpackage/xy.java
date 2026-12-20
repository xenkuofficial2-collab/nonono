package defpackage;

/* loaded from: classes2.dex */
public abstract class xy implements bg0 {
    public final q00 AAWjF6fH;
    public final w30 ADIKda;
    public final u20 HFMOOd6dn;
    public final pa0 QVd7WzeM;
    public final Ads_c10 UgSSdblux;
    public final u10 ezDzCv6;
    public final in0 f6rOkeW;
    public final em0 l844Z;
    public final z10 pCMOplmOO;
    public final x10 ul9uLJUM;
    public final zm0 whjgU;

    public xy(PoseTrack_d2cKHXQx d2ckhxqx) {
        this.f6rOkeW = (in0) d2ckhxqx.whjgU;
        this.whjgU = (zm0) d2ckhxqx.ezDzCv6;
        this.ezDzCv6 = (u10) d2ckhxqx.ul9uLJUM;
        this.ul9uLJUM = (x10) d2ckhxqx.l844Z;
        this.l844Z = (em0) d2ckhxqx.UgSSdblux;
        this.UgSSdblux = (Ads_c10) d2ckhxqx.HFMOOd6dn;
        this.HFMOOd6dn = (u20) d2ckhxqx.pCMOplmOO;
        this.pCMOplmOO = (z10) d2ckhxqx.ADIKda;
        this.ADIKda = (w30) d2ckhxqx.AAWjF6fH;
        this.AAWjF6fH = (q00) d2ckhxqx.QVd7WzeM;
        this.QVd7WzeM = (pa0) d2ckhxqx.f6rOkeW;
    }

    public void f6rOkeW() {
        this.ul9uLJUM.l844Z();
        this.pCMOplmOO.Jtx7w0m(this);
    }

    public final void whjgU() {
        pa0 pa0Var;
        l51 l51Var = this.whjgU.DVehOvVpO;
        if (l51Var == null || l51Var.isEmpty() || (pa0Var = this.QVd7WzeM) == null) {
            return;
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.r7hRH7)).booleanValue() || l51Var.isEmpty()) {
            return;
        }
        d41 listIterator = l51Var.listIterator(0);
        while (listIterator.hasNext()) {
            ra0 ra0Var = (ra0) listIterator.next();
            int[] iArr = ra0Var.whjgU;
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == 1) {
                    long j = ra0Var.f6rOkeW;
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    pa0Var.f6rOkeW(j, System.currentTimeMillis(), 1);
                    break;
                }
                i++;
            }
        }
    }

    @Override // defpackage.bg0
    public final void yzolvGg() {
        this.ADIKda.AAWjF6fH();
    }
}
