package defpackage;

/* loaded from: classes.dex */
public final class h3CRYp extends ml5g8EE implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ trRDpaY ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public h3CRYp(trRDpaY trrdpay, Object obj, Skjdi skjdi) {
        super(1, skjdi);
        this.ADIKda = trrdpay;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        return new h3CRYp(this.ADIKda, this.AAWjF6fH, skjdi);
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        h3CRYp h3cryp = (h3CRYp) create((Skjdi) obj);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        h3cryp.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        trRDpaY trrdpay = this.ADIKda;
        trRDpaY.whjgU(trrdpay);
        Object f6rOkeW = trRDpaY.f6rOkeW(trrdpay, this.AAWjF6fH);
        trrdpay.ezDzCv6.AAWjF6fH.setValue(f6rOkeW);
        trrdpay.l844Z.setValue(f6rOkeW);
        return RHta768t.f6rOkeW;
    }
}
