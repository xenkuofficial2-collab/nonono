package defpackage;

/* loaded from: classes.dex */
public final class szmz13q3h implements HwvrvC6 {
    public final /* synthetic */ SLGfkW AAWjF6fH;
    public final long ADIKda;

    public szmz13q3h(SLGfkW sLGfkW, long j) {
        this.AAWjF6fH = sLGfkW;
        this.ADIKda = j;
    }

    @Override // defpackage.HwvrvC6
    public final x1eZIHhAu EdgpIq() {
        return PoseTrack_qaKvrPKX.UgSSdblux(this.AAWjF6fH);
    }

    @Override // defpackage.HwvrvC6
    public final long pCMOplmOO(HCC68jVF hCC68jVF) {
        HCC68jVF hCC68jVF2 = (HCC68jVF) this.AAWjF6fH.nccOKIk2y.getValue();
        if (hCC68jVF2 != null) {
            return hCC68jVF.HyZdy(hCC68jVF2, this.ADIKda);
        }
        DpV6Uo.ul9uLJUM("Tried to open context menu before the anchor was placed.");
        Analytics_xd5R7wH.AAWjF6fH();
        return 0L;
    }

    @Override // defpackage.HwvrvC6
    public final G47j96X wZgCypW(HCC68jVF hCC68jVF) {
        return PoseTrack_RG1xsfDXV.ezDzCv6(pCMOplmOO(hCC68jVF), 0L);
    }
}
