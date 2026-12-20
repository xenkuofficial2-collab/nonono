package defpackage;

/* loaded from: classes.dex */
public final class Hcfzvh40 implements nciSFQb {
    public final /* synthetic */ BjKJWH ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ boolean whjgU;

    public /* synthetic */ Hcfzvh40(BjKJWH bjKJWH, boolean Ads_z, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = bjKJWH;
        this.whjgU = Ads_z;
    }

    @Override // defpackage.nciSFQb
    public final Object UgSSdblux(int i, JKtBH jKtBH) {
        int i2 = this.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        ThEksu thEksu = ThEksu.ADIKda;
        BjKJWH bjKJWH = this.ezDzCv6;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i2) {
            case 0:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) bjKJWH;
                Object ul9uLJUM = lZbDahwo4.ul9uLJUM(thEksu, new JKtBH(lZbDahwo4, i, null, 1), jKtBH);
                if (ul9uLJUM != chvqd) {
                    ul9uLJUM = rHta768t;
                }
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                WorkMgr_kKz4q kkz4q = PoseTrack_PGGFC5a1.kYyJL6z;
                pGGFC5a1.getClass();
                Object ul9uLJUM2 = pGGFC5a1.ul9uLJUM(thEksu, new WorkMgr_EZX81a(pGGFC5a1, i, (Skjdi) null), jKtBH);
                if (ul9uLJUM2 != chvqd) {
                    ul9uLJUM2 = rHta768t;
                }
                return ul9uLJUM2 == chvqd ? ul9uLJUM2 : rHta768t;
        }
    }

    @Override // defpackage.nciSFQb
    public final int ezDzCv6() {
        int i;
        int i2;
        int i3 = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i3) {
            case 0:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) bjKJWH;
                i = -lZbDahwo4.yzolvGg().UgSSdblux;
                i2 = lZbDahwo4.yzolvGg().ul9uLJUM;
                break;
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                i = -pGGFC5a1.AAWjF6fH().ETXmI;
                i2 = pGGFC5a1.AAWjF6fH().K9OlLG;
                break;
        }
        return i + i2;
    }

    @Override // defpackage.nciSFQb
    public final int f6rOkeW() {
        int i = this.f6rOkeW;
        m2OfPOg7 m2ofpog7 = m2OfPOg7.ADIKda;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i) {
            case 0:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) bjKJWH;
                return (int) (lZbDahwo4.yzolvGg().l844Z == m2ofpog7 ? lZbDahwo4.yzolvGg().l844Z() & 4294967295L : lZbDahwo4.yzolvGg().l844Z() >> 32);
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                return (int) (pGGFC5a1.AAWjF6fH().wZgCypW == m2ofpog7 ? pGGFC5a1.AAWjF6fH().l844Z() & 4294967295L : pGGFC5a1.AAWjF6fH().l844Z() >> 32);
        }
    }

    @Override // defpackage.nciSFQb
    public final K2q3qMlVs l844Z() {
        int i = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        boolean Ads_z = this.whjgU;
        switch (i) {
            case 0:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) bjKJWH;
                return Ads_z ? new K2q3qMlVs(lZbDahwo4.LyrUgTu(), 1) : new K2q3qMlVs(1, lZbDahwo4.LyrUgTu());
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                return Ads_z ? new K2q3qMlVs(pGGFC5a1.AAWjF6fH().LyrUgTu, 1) : new K2q3qMlVs(1, pGGFC5a1.AAWjF6fH().LyrUgTu);
        }
    }

    @Override // defpackage.nciSFQb
    public final float ul9uLJUM() {
        int i = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i) {
            case 0:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) bjKJWH;
                return iP7rfu.f6rOkeW(lZbDahwo4.yzolvGg(), lZbDahwo4.LyrUgTu());
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                int pCMOplmOO = pGGFC5a1.pCMOplmOO();
                int ADIKda = pGGFC5a1.ADIKda();
                return pGGFC5a1.ezDzCv6() ? (pCMOplmOO * 500) + ADIKda + 100.0f : (pCMOplmOO * 500) + ADIKda;
        }
    }

    @Override // defpackage.nciSFQb
    public final float whjgU() {
        int i = this.f6rOkeW;
        BjKJWH bjKJWH = this.ezDzCv6;
        switch (i) {
            case 0:
                return EffectDef_lr.K9OlLG((LZbDahwo4) bjKJWH);
            default:
                PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) bjKJWH;
                return (pGGFC5a1.pCMOplmOO() * 500) + pGGFC5a1.ADIKda();
        }
    }
}
