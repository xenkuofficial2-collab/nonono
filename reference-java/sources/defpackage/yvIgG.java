package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class yvIgG implements a3nCR, h30, CBP0K, ga0 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ yvIgG(yvIgG yvigg) {
        this.ADIKda = 7;
        this.AAWjF6fH = yvigg.AAWjF6fH;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP O6GpiiET(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return j < ((long) this.AAWjF6fH) * 1000000 ? dr4CJZP : dr4CJZP2;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP QVd7WzeM(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return dr4CJZP3;
    }

    @Override // defpackage.a3nCR
    public int VqSO4Lt() {
        return this.AAWjF6fH;
    }

    public int f6rOkeW() {
        int i = this.AAWjF6fH;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    @Override // defpackage.CBP0K
    public int pCMOplmOO(Context context, boolean Ads_z) {
        return 0;
    }

    @Override // defpackage.a3nCR
    public int rj2oTU() {
        return 0;
    }

    @Override // defpackage.CBP0K
    public int ul9uLJUM(Context context) {
        return this.AAWjF6fH;
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 5:
                ((d12) obj).nEZWLFa(this.AAWjF6fH);
                break;
            case 10:
                ((wy1) obj).whjgU(this.AAWjF6fH);
                break;
            case 11:
                ((wy1) obj).ezDzCv6(this.AAWjF6fH);
                break;
            default:
                ((wy1) obj).UgSSdblux(this.AAWjF6fH);
                break;
        }
    }

    public /* synthetic */ yvIgG(int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i;
    }

    public /* synthetic */ yvIgG(ty1 ty1Var, int i) {
        this.ADIKda = 11;
        this.AAWjF6fH = i;
    }

    public /* synthetic */ yvIgG(ty1 ty1Var, int i, long j) {
        this.ADIKda = 10;
        this.AAWjF6fH = i;
    }

    public /* synthetic */ yvIgG(ty1 ty1Var, int i, d5 d5Var, d5 d5Var2) {
        this.ADIKda = 12;
        this.AAWjF6fH = i;
    }
}
