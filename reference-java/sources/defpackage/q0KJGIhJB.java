package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final /* synthetic */ class q0KJGIhJB implements Runnable {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public q0KJGIhJB(Ads_yq0 yq0Var, long j, l80 l80Var) {
        this.AAWjF6fH = j;
        this.QVd7WzeM = l80Var;
        Objects.requireNonNull(yq0Var);
        this.ETXmI = yq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        long j = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                String str = to0.f6rOkeW;
                MLInfer_gw1 gw1Var = ((su1) ((MediaCodec_khwFzL) obj).QVd7WzeM).ADIKda;
                MLInfer_a02 a02Var = gw1Var.u7AVZt5;
                ty1 kYyJL6z = a02Var.kYyJL6z();
                a02Var.rj2oTU(kYyJL6z, 26, new UGWua6aB9(kYyJL6z, obj2, j));
                if (gw1Var.w1oFEcp8 == obj2) {
                    kc0 kc0Var = gw1Var.O6GpiiET;
                    kc0Var.ezDzCv6(26, bb1.JDp16);
                    kc0Var.ul9uLJUM();
                    break;
                }
                break;
            case 1:
                q0 q0Var = (q0) obj2;
                q0Var.ADIKda.f6rOkeW(j, (String) obj);
                q0Var.ADIKda.whjgU(q0Var.toString());
                break;
            default:
                Ads_yq0 yq0Var = (Ads_yq0) obj2;
                if (yq0Var.VqSO4Lt != null) {
                    l80 l80Var = (l80) obj;
                    String str2 = !(l80Var instanceof Ads_c10) ? null : ((Ads_c10) l80Var).ETXmI;
                    yq0Var.VqSO4Lt.qLct9R1Ik("paa", "pano_ts", this.AAWjF6fH, yq0Var.rj2oTU(), yq0Var.rGxYDgGQl(), str2, yq0Var.rj2oTU, yq0Var.HFMOOd6dn());
                    break;
                }
                break;
        }
    }

    public q0KJGIhJB(q0 q0Var, String str, long j) {
        this.QVd7WzeM = str;
        this.AAWjF6fH = j;
        this.ETXmI = q0Var;
    }

    public /* synthetic */ q0KJGIhJB(MediaCodec_khwFzL khwfzl, Object obj, long j) {
        this.QVd7WzeM = khwfzl;
        this.ETXmI = obj;
        this.AAWjF6fH = j;
    }
}
