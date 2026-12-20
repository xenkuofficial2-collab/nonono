package defpackage;

/* loaded from: classes.dex */
public final class IJwTWa extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Graphics_pwKfuf QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ IJwTWa(Graphics_pwKfuf pwkfuf, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = pwkfuf;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Graphics_pwKfuf pwkfuf = this.QVd7WzeM;
        switch (i) {
            case 0:
                pwkfuf.ul9uLJUM = true;
                pwkfuf.UgSSdblux.f6rOkeW();
                return rHta768t;
            default:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                ejyIx ejyix = pwkfuf.whjgU;
                float f = pwkfuf.QVd7WzeM;
                float f2 = pwkfuf.ETXmI;
                UI_un0 krCyMP = gH189hEdB.krCyMP();
                long kYyJL6z = krCyMP.kYyJL6z();
                krCyMP.rGxYDgGQl().HFMOOd6dn();
                try {
                    ((UI_UCRH6ME) krCyMP.AAWjF6fH).u7AVZt5(f, f2, 0L);
                    ejyix.f6rOkeW(gH189hEdB);
                    return rHta768t;
                } finally {
                    v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
                }
        }
    }
}
