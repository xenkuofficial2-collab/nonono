package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class va0 extends Ads_c9 {
    public final /* synthetic */ wa0 AAWjF6fH;
    public final /* synthetic */ UI_kt ADIKda;

    public va0(wa0 wa0Var, UI_kt ktVar) {
        this.ADIKda = ktVar;
        this.AAWjF6fH = wa0Var;
    }

    @Override // defpackage.m9
    public final void AAWjF6fH() {
    }

    @Override // defpackage.m9
    public final void ETXmI() {
    }

    @Override // defpackage.m9
    public final void HFMOOd6dn() {
    }

    @Override // defpackage.m9
    public final void ezDzCv6() {
        long j = this.AAWjF6fH.f6rOkeW;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdOpened";
        this.ADIKda.UgSSdblux(t1Var);
    }

    @Override // defpackage.m9
    public final void kYyJL6z(int i) {
        long j = this.AAWjF6fH.f6rOkeW;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdFailedToLoad";
        t1Var.ETXmI = Integer.valueOf(i);
        this.ADIKda.UgSSdblux(t1Var);
    }

    @Override // defpackage.m9
    public final void l844Z() {
        long j = this.AAWjF6fH.f6rOkeW;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdClicked";
        String wZgCypW = t1Var.wZgCypW();
        mh mhVar = (mh) this.ADIKda.AAWjF6fH;
        Parcel ZcicS = mhVar.ZcicS();
        ZcicS.writeString(wZgCypW);
        mhVar.WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.m9
    public final void wDcZsq(Ads_q90 q90Var) {
        long j = this.AAWjF6fH.f6rOkeW;
        int i = q90Var.ADIKda;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdFailedToLoad";
        t1Var.ETXmI = Integer.valueOf(i);
        this.ADIKda.UgSSdblux(t1Var);
    }

    @Override // defpackage.m9
    public final void wZgCypW() {
        long j = this.AAWjF6fH.f6rOkeW;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdClosed";
        this.ADIKda.UgSSdblux(t1Var);
    }

    @Override // defpackage.m9
    public final void whjgU() {
        long j = this.AAWjF6fH.f6rOkeW;
        t1 t1Var = new t1("interstitial");
        t1Var.ADIKda = Long.valueOf(j);
        t1Var.QVd7WzeM = "onAdLoaded";
        this.ADIKda.UgSSdblux(t1Var);
    }
}
