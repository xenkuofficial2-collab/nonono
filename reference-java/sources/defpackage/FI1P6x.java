package defpackage;

/* loaded from: classes2.dex */
public final class FI1P6x implements Neb3bh, hObgKq {
    public final /* synthetic */ IIKfq5vsI AAWjF6fH;
    public final PoseTrack_fPHcPXCO ADIKda;

    public FI1P6x(IIKfq5vsI iIKfq5vsI, PoseTrack_fPHcPXCO fphcpxco) {
        this.AAWjF6fH = iIKfq5vsI;
        this.ADIKda = fphcpxco;
    }

    @Override // defpackage.Neb3bh
    public final boolean K9OlLG(Throwable th) {
        return this.ADIKda.K9OlLG(th);
    }

    @Override // defpackage.Neb3bh
    public final void efpUr(Object obj) {
        this.ADIKda.efpUr(obj);
    }

    @Override // defpackage.hObgKq
    public final void f6rOkeW(LVYjUYW lVYjUYW, int i) {
        this.ADIKda.f6rOkeW(lVYjUYW, i);
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return this.ADIKda.yzolvGg;
    }

    @Override // defpackage.Neb3bh
    public final ba1 pCMOplmOO(Object obj, GDlMcAC gDlMcAC) {
        IIKfq5vsI iIKfq5vsI = this.AAWjF6fH;
        PoseTrack_YaAnWTbN yaAnWTbN = new PoseTrack_YaAnWTbN(iIKfq5vsI, this);
        ba1 lfEweIeJ = this.ADIKda.lfEweIeJ((RHta768t) obj, yaAnWTbN);
        if (lfEweIeJ != null) {
            IIKfq5vsI.ADIKda.set(iIKfq5vsI, null);
        }
        return lfEweIeJ;
    }

    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        this.ADIKda.resumeWith(obj);
    }
}
