package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class hDB7w implements LFbKM {
    public final /* synthetic */ BjKJWH ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ LFbKM whjgU;

    public /* synthetic */ hDB7w(LFbKM lFbKM, BjKJWH bjKJWH, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = bjKJWH;
        this.whjgU = lFbKM;
    }

    public final void UgSSdblux(int i) {
        int i2 = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i2) {
            case 0:
                ((PoseTrack_PGGFC5a1) bjKJWH).ETXmI(i);
                break;
            default:
                ((FIA8Zj) bjKJWH).O6GpiiET(TimelineKeyframeEngine.ezDzCv6 / r2.K9OlLG(), i, true);
                break;
        }
    }

    public final int ezDzCv6() {
        switch (this.f6rOkeW) {
            case 0:
                return ((PoseTrack_PGGFC5a1) this.ezDzCv6).pCMOplmOO();
            default:
                return ((FIA8Zj) this.ezDzCv6).l844Z;
        }
    }

    @Override // defpackage.LFbKM
    public final float f6rOkeW(float f) {
        switch (this.f6rOkeW) {
        }
        return this.whjgU.f6rOkeW(f);
    }

    public final int l844Z() {
        int i = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i) {
            case 0:
                PoseTrack_YlTQSAJ ylTQSAJ = (PoseTrack_YlTQSAJ) BVWVeKmIb.NrZbcH(((PoseTrack_PGGFC5a1) bjKJWH).AAWjF6fH().QVd7WzeM);
                if (ylTQSAJ != null) {
                    return ylTQSAJ.f6rOkeW;
                }
                return 0;
            default:
                return ((trJvN1QP) BVWVeKmIb.Kw4VCW3(((FIA8Zj) bjKJWH).yzolvGg().f6rOkeW)).f6rOkeW;
        }
    }

    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return ((PoseTrack_PGGFC5a1) this.ezDzCv6).ADIKda();
            default:
                return ((FIA8Zj) this.ezDzCv6).UgSSdblux;
        }
    }

    public final int whjgU(int i) {
        Object obj;
        int i2 = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i2) {
            case 0:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                IuXBIv8 AAWjF6fH = pGGFC5a1.AAWjF6fH();
                if (AAWjF6fH.QVd7WzeM.isEmpty()) {
                    return 0;
                }
                int pCMOplmOO = pGGFC5a1.pCMOplmOO();
                if (i > l844Z() || pCMOplmOO > i) {
                    return ((i - pGGFC5a1.pCMOplmOO()) * Timeline_an1.CaRhJh1(AAWjF6fH)) - pGGFC5a1.ADIKda();
                }
                List list = AAWjF6fH.QVd7WzeM;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        obj = list.get(i3);
                        if (((PoseTrack_YlTQSAJ) obj).f6rOkeW != i) {
                            i3++;
                        }
                    } else {
                        obj = null;
                    }
                }
                PoseTrack_YlTQSAJ ylTQSAJ = (PoseTrack_YlTQSAJ) obj;
                if (ylTQSAJ != null) {
                    return ylTQSAJ.ETXmI;
                }
                return 0;
            default:
                FIA8Zj fIA8Zj = (FIA8Zj) bjKJWH;
                return (int) (EffectDef_p54LN8d.BeCsUfuE(EffectDef_lr.K9OlLG(fIA8Zj) + ModelVideoImportPipeline.JYycKj(((fIA8Zj.K9OlLG() * (i - fIA8Zj.QVd7WzeM())) - (fIA8Zj.ETXmI() * fIA8Zj.K9OlLG())) + TimelineKeyframeEngine.ezDzCv6), fIA8Zj.pCMOplmOO, fIA8Zj.HFMOOd6dn) - EffectDef_lr.K9OlLG(fIA8Zj));
        }
    }
}
