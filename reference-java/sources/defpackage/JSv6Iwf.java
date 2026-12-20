package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class JSv6Iwf implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ HZG6iE9 QVd7WzeM;

    public /* synthetic */ JSv6Iwf(long j, HZG6iE9 hZG6iE9) {
        this.AAWjF6fH = j;
        this.QVd7WzeM = hZG6iE9;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        HZG6iE9 hZG6iE9 = this.QVd7WzeM;
        long j = this.AAWjF6fH;
        switch (i) {
            case 0:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                hZG6iE9.invoke(gH189hEdB, new FLGa5(j));
                return RHta768t.f6rOkeW;
            default:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
                if (fLGIkr == null) {
                    return null;
                }
                DataModel_yluye rDKpR1 = Timeline_G5BExk.rDKpR1(j, hZG6iE9, wrzndvw);
                return new MpAp3zo(fLGIkr.whjgU, fLGIkr.ezDzCv6, fLGIkr.ul9uLJUM, ((Number) rDKpR1.ADIKda).longValue() * 1000, (((Number) rDKpR1.AAWjF6fH).longValue() * 1000) + 999);
        }
    }

    public /* synthetic */ JSv6Iwf(HZG6iE9 hZG6iE9, long j) {
        this.QVd7WzeM = hZG6iE9;
        this.AAWjF6fH = j;
    }
}
