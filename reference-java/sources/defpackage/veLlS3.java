package defpackage;

/* loaded from: classes2.dex */
public final class veLlS3 implements B0awcJt {
    public final PoseTrack_PGGFC5a1 f6rOkeW;

    public veLlS3(PoseTrack_PGGFC5a1 pGGFC5a1) {
        this.f6rOkeW = pGGFC5a1;
    }

    @Override // defpackage.B0awcJt
    public final int ezDzCv6() {
        int i;
        PoseTrack_PGGFC5a1 pGGFC5a1 = this.f6rOkeW;
        if (pGGFC5a1.AAWjF6fH().QVd7WzeM.isEmpty()) {
            return 0;
        }
        IuXBIv8 AAWjF6fH = pGGFC5a1.AAWjF6fH();
        int l844Z = (int) (AAWjF6fH.wZgCypW == m2OfPOg7.ADIKda ? AAWjF6fH.l844Z() & 4294967295L : AAWjF6fH.l844Z() >> 32);
        int CaRhJh1 = Timeline_an1.CaRhJh1(pGGFC5a1.AAWjF6fH());
        if (CaRhJh1 != 0 && (i = l844Z / CaRhJh1) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.B0awcJt
    public final int f6rOkeW() {
        return this.f6rOkeW.AAWjF6fH().LyrUgTu;
    }

    @Override // defpackage.B0awcJt
    public final int l844Z() {
        return Math.max(0, this.f6rOkeW.pCMOplmOO());
    }

    @Override // defpackage.B0awcJt
    public final boolean ul9uLJUM() {
        return !this.f6rOkeW.AAWjF6fH().QVd7WzeM.isEmpty();
    }

    @Override // defpackage.B0awcJt
    public final int whjgU() {
        return Math.min(f6rOkeW() - 1, ((PoseTrack_YlTQSAJ) BVWVeKmIb.Kw4VCW3(this.f6rOkeW.AAWjF6fH().QVd7WzeM)).f6rOkeW);
    }
}
