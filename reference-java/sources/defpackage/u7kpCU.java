package defpackage;

/* loaded from: classes.dex */
public final class u7kpCU extends aUIWPV {
    public final cLucnww kYyJL6z;

    public u7kpCU(int i, cLucnww clucnww) {
        super(i);
        this.kYyJL6z = clucnww;
        if (clucnww == cLucnww.ADIKda) {
            Analytics_BvM6dqV.UgSSdblux(DHsPDwe.f6rOkeW(aUIWPV.class).f6rOkeW(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    public final Object NypfFTf(Object obj, boolean Ads_z) {
        if (this.kYyJL6z != cLucnww.QVd7WzeM) {
            return DeqBrqJkz(obj);
        }
        Object qLct9R1Ik = super.qLct9R1Ik(obj);
        return (!(qLct9R1Ik instanceof pwbvDoc) || (qLct9R1Ik instanceof yRTrTC)) ? qLct9R1Ik : RHta768t.f6rOkeW;
    }

    @Override // defpackage.aUIWPV
    public final boolean YjE2wtb2() {
        return this.kYyJL6z == cLucnww.AAWjF6fH;
    }

    @Override // defpackage.aUIWPV, defpackage.CvKsq
    public final Object qLct9R1Ik(Object obj) {
        return NypfFTf(obj, false);
    }

    @Override // defpackage.aUIWPV, defpackage.CvKsq
    public final Object ul9uLJUM(Skjdi skjdi, Object obj) {
        if (NypfFTf(obj, true) instanceof yRTrTC) {
            throw rGxYDgGQl();
        }
        return RHta768t.f6rOkeW;
    }
}
