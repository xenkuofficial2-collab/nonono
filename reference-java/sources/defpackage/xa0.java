package defpackage;

/* loaded from: classes2.dex */
public final class xa0 extends Ads_po {
    public final /* synthetic */ za0 ADIKda;

    public xa0(za0 za0Var) {
        this.ADIKda = za0Var;
    }

    @Override // defpackage.qo
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        za0 za0Var = this.ADIKda;
        UI_kt ktVar = za0Var.whjgU;
        long j = za0Var.f6rOkeW;
        int i = q90Var.ADIKda;
        t1 t1Var = new t1("rewarded");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onRewardedAdFailedToLoad";
        t1Var.ETXmI = Integer.valueOf(i);
        ktVar.UgSSdblux(t1Var);
    }

    @Override // defpackage.qo
    public final void v1apS(int i) {
        za0 za0Var = this.ADIKda;
        UI_kt ktVar = za0Var.whjgU;
        long j = za0Var.f6rOkeW;
        t1 t1Var = new t1("rewarded");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onRewardedAdFailedToLoad";
        t1Var.ETXmI = Integer.valueOf(i);
        ktVar.UgSSdblux(t1Var);
    }

    @Override // defpackage.qo
    public final void whjgU() {
        za0 za0Var = this.ADIKda;
        UI_kt ktVar = za0Var.whjgU;
        long j = za0Var.f6rOkeW;
        t1 t1Var = new t1("rewarded");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onRewardedAdLoaded";
        ktVar.UgSSdblux(t1Var);
    }
}
