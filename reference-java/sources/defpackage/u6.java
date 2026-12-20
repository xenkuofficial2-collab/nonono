package defpackage;

import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final class u6 implements Runnable {
    public final /* synthetic */ v6 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ u6(v6 v6Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = v6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ADIKda) {
            case 0:
                v6 v6Var = this.AAWjF6fH;
                v6Var.getClass();
                try {
                    if (v6Var.UgSSdblux == null && v6Var.HFMOOd6dn) {
                        Ads_Pa5mfgl5 pa5mfgl5 = new Ads_Pa5mfgl5(v6Var.f6rOkeW, 30000L, false);
                        pa5mfgl5.ul9uLJUM(true);
                        v6Var.UgSSdblux = pa5mfgl5;
                        break;
                    }
                } catch (IklB8t | IOException unused) {
                    v6Var.UgSSdblux = null;
                    return;
                }
                break;
            default:
                PoseTrack_tc.f6rOkeW(this.AAWjF6fH.f6rOkeW);
                break;
        }
    }
}
