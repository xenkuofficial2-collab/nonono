package defpackage;

/* loaded from: classes2.dex */
public final class Zi4w5Rj2 implements rdD7DNZX7 {
    public final long AAWjF6fH;
    public final cTdogJy ADIKda;
    public final PoseTrack_fPHcPXCO ETXmI;
    public final Object QVd7WzeM;

    public Zi4w5Rj2(cTdogJy ctdogjy, long j, Object obj, PoseTrack_fPHcPXCO fphcpxco) {
        this.ADIKda = ctdogjy;
        this.AAWjF6fH = j;
        this.QVd7WzeM = obj;
        this.ETXmI = fphcpxco;
    }

    @Override // defpackage.rdD7DNZX7
    public final void f6rOkeW() {
        cTdogJy ctdogjy = this.ADIKda;
        synchronized (ctdogjy) {
            if (this.AAWjF6fH < ctdogjy.wZgCypW()) {
                return;
            }
            Object[] objArr = ctdogjy.K9OlLG;
            objArr.getClass();
            long j = this.AAWjF6fH;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            EffectDef_kg2B870dM.pCMOplmOO(objArr, j, EffectDef_kg2B870dM.ul9uLJUM);
            ctdogjy.AAWjF6fH();
        }
    }
}
