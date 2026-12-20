package defpackage;

/* loaded from: classes.dex */
public final class mTbjY2eC extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ w6CpRf QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ mTbjY2eC(w6CpRf w6cprf, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = w6cprf;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        w6CpRf w6cprf = this.QVd7WzeM;
        switch (i) {
            case 0:
                return Double.valueOf(w6cprf.LyrUgTu.l844Z(EffectDef_p54LN8d.lfEweIeJ(((Number) obj).doubleValue(), w6cprf.l844Z, w6cprf.UgSSdblux)));
            default:
                return Double.valueOf(EffectDef_p54LN8d.lfEweIeJ(w6cprf.QVd7WzeM.l844Z(((Number) obj).doubleValue()), w6cprf.l844Z, w6cprf.UgSSdblux));
        }
    }
}
