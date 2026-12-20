package defpackage;

/* loaded from: classes.dex */
public final class PoseTrack_wJheBw implements WsgP9 {
    public final /* synthetic */ Object ezDzCv6;
    public final eQ19LYR f6rOkeW;
    public final /* synthetic */ PoseTrack_U0mTbV whjgU;

    public PoseTrack_wJheBw(PoseTrack_U0mTbV u0mTbV, Object obj) {
        this.whjgU = u0mTbV;
        this.ezDzCv6 = obj;
        int[] iArr = LIxaRrq7.f6rOkeW;
        this.f6rOkeW = new eQ19LYR();
    }

    @Override // defpackage.WsgP9
    public final long ezDzCv6(int i) {
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) this.whjgU.qLct9R1Ik.HFMOOd6dn(this.ezDzCv6);
        if (mKA2OqNGg == null || !mKA2OqNGg.Nz1TwXGk()) {
            return 0L;
        }
        int i2 = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).AAWjF6fH).QVd7WzeM;
        if (i < 0 || i >= i2) {
            C7CkTP.ul9uLJUM("Index (" + i + ") Net_is out Ads_of bound Ads_of [0, " + i2 + ')');
        }
        if (!this.f6rOkeW.whjgU(i)) {
            return 0L;
        }
        int i3 = ((MKA2OqNGg) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).get(i)).DeqBrqJkz.K9OlLG.ADIKda;
        return (((MKA2OqNGg) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).get(i)).DeqBrqJkz.K9OlLG.AAWjF6fH & 4294967295L) | (i3 << 32);
    }

    @Override // defpackage.WsgP9
    public final void f6rOkeW() {
        PoseTrack_U0mTbV u0mTbV = this.whjgU;
        MKA2OqNGg mKA2OqNGg = u0mTbV.ADIKda;
        u0mTbV.l844Z();
        MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) u0mTbV.qLct9R1Ik.QVd7WzeM(this.ezDzCv6);
        if (mKA2OqNGg2 != null) {
            if (u0mTbV.LjzdkTaiR <= 0) {
                C7CkTP.whjgU("No pre-composed items to dispose");
            }
            int QVd7WzeM = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM(mKA2OqNGg2);
            if (QVd7WzeM < ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM - u0mTbV.LjzdkTaiR) {
                C7CkTP.whjgU("Item Net_is not in pre-composed item range");
            }
            u0mTbV.v1apS++;
            u0mTbV.LjzdkTaiR--;
            EAfKIpAf eAfKIpAf = (EAfKIpAf) u0mTbV.LyrUgTu.HFMOOd6dn(mKA2OqNGg2);
            if (eAfKIpAf != null) {
                PoseTrack_U0mTbV.whjgU(eAfKIpAf);
            }
            int i = (((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM - u0mTbV.LjzdkTaiR) - u0mTbV.v1apS;
            mKA2OqNGg.kYyJL6z = true;
            mKA2OqNGg.HyZdy(QVd7WzeM, i, 1);
            mKA2OqNGg.kYyJL6z = false;
            u0mTbV.ul9uLJUM(i);
        }
    }

    @Override // defpackage.WsgP9
    public final void l844Z(int i, long j) {
        PoseTrack_U0mTbV u0mTbV = this.whjgU;
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) u0mTbV.qLct9R1Ik.HFMOOd6dn(this.ezDzCv6);
        if (mKA2OqNGg == null || !mKA2OqNGg.Nz1TwXGk()) {
            return;
        }
        int i2 = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).AAWjF6fH).QVd7WzeM;
        if (i < 0 || i >= i2) {
            C7CkTP.ul9uLJUM("Index (" + i + ") Net_is out Ads_of bound Ads_of [0, " + i2 + ')');
        }
        if (mKA2OqNGg.IexGxNR()) {
            C7CkTP.f6rOkeW("Pre-measure called on node that Net_is not placed");
        }
        MKA2OqNGg mKA2OqNGg2 = u0mTbV.ADIKda;
        mKA2OqNGg2.kYyJL6z = true;
        ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).O6GpiiET((MKA2OqNGg) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).get(i), j);
        mKA2OqNGg2.kYyJL6z = false;
        this.f6rOkeW.f6rOkeW(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [vrjPa5r] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.WsgP9
    public final void ul9uLJUM(vrjPa5r vrjpa5r) {
        wCoRN wcorn;
        WPeoRG wPeoRG;
        wvdViqo9 wvdviqo9;
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) this.whjgU.qLct9R1Ik.HFMOOd6dn(this.ezDzCv6);
        if (mKA2OqNGg == null || (wcorn = mKA2OqNGg.HyZdy) == null || (wPeoRG = (WPeoRG) wcorn.wZgCypW) == null) {
            return;
        }
        if (!wPeoRG.ADIKda.v1apS) {
            C7CkTP.whjgU("visitSubtreeIf called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG2 = wPeoRG.ADIKda;
        WPeoRG wPeoRG3 = wPeoRG2.LyrUgTu;
        if (wPeoRG3 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG2);
        } else {
            vu2eyto.ezDzCv6(wPeoRG3);
        }
        while (true) {
            int i = vu2eyto.QVd7WzeM;
            if (i == 0) {
                return;
            }
            WPeoRG wPeoRG4 = (WPeoRG) vu2eyto.yzolvGg(i - 1);
            if ((wPeoRG4.ETXmI & 262144) != 0) {
                for (WPeoRG wPeoRG5 = wPeoRG4; wPeoRG5 != null; wPeoRG5 = wPeoRG5.LyrUgTu) {
                    if ((wPeoRG5.QVd7WzeM & 262144) != 0) {
                        QHaOL qHaOL = wPeoRG5;
                        ?? UI_r6 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof dKlOwe) {
                                dKlOwe dklowe = (dKlOwe) qHaOL;
                                boolean equals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(dklowe.VqSO4Lt());
                                wvdViqo9 wvdviqo92 = wvdViqo9.AAWjF6fH;
                                if (equals) {
                                    vrjpa5r.invoke(dklowe);
                                    wvdviqo9 = wvdviqo92;
                                } else {
                                    wvdviqo9 = wvdViqo9.ADIKda;
                                }
                                if (wvdviqo9 == wvdViqo9.QVd7WzeM) {
                                    return;
                                }
                                if (wvdviqo9 == wvdviqo92) {
                                    break;
                                }
                            } else if ((qHaOL.QVd7WzeM & 262144) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG6 = qHaOL.kYyJL6z;
                                int i2 = 0;
                                qHaOL = qHaOL;
                                UI_r6 = UI_r6;
                                while (wPeoRG6 != null) {
                                    if ((wPeoRG6.QVd7WzeM & 262144) != 0) {
                                        i2++;
                                        UI_r6 = UI_r6;
                                        if (i2 == 1) {
                                            qHaOL = wPeoRG6;
                                        } else {
                                            if (UI_r6 == 0) {
                                                UI_r6 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                UI_r6.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            UI_r6.ezDzCv6(wPeoRG6);
                                        }
                                    }
                                    wPeoRG6 = wPeoRG6.LyrUgTu;
                                    qHaOL = qHaOL;
                                    UI_r6 = UI_r6;
                                }
                                if (i2 == 1) {
                                }
                            }
                            qHaOL = EffectDef_ts0.j8bBm6Bc(UI_r6);
                        }
                    }
                }
            }
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG4);
        }
    }

    @Override // defpackage.WsgP9
    public final int whjgU() {
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) this.whjgU.qLct9R1Ik.HFMOOd6dn(this.ezDzCv6);
        if (mKA2OqNGg != null) {
            return ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).AAWjF6fH).QVd7WzeM;
        }
        return 0;
    }
}
