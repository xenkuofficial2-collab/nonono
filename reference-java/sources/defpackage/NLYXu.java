package defpackage;

/* loaded from: classes.dex */
public final class NLYXu {
    public boolean AAWjF6fH;
    public int ADIKda;
    public int ETXmI;
    public boolean HFMOOd6dn;
    public boolean LyrUgTu;
    public boolean QVd7WzeM;
    public boolean UgSSdblux;
    public oXayg VqSO4Lt;
    public boolean ezDzCv6;
    public final MKA2OqNGg f6rOkeW;
    public boolean l844Z;
    public int pCMOplmOO;
    public int wZgCypW;
    public boolean whjgU;
    public boolean yzolvGg;
    public GBHkDJm ul9uLJUM = GBHkDJm.yzolvGg;
    public final lw26t K9OlLG = new lw26t(this);

    public NLYXu(MKA2OqNGg mKA2OqNGg) {
        this.f6rOkeW = mKA2OqNGg;
    }

    public final void AAWjF6fH() {
        lw26t lw26tVar = this.K9OlLG;
        NLYXu nLYXu = lw26tVar.LyrUgTu;
        Object obj = lw26tVar.nccOKIk2y;
        MKA2OqNGg mKA2OqNGg = this.f6rOkeW;
        if ((obj != null || nLYXu.f6rOkeW().wDcZsq() != null) && lw26tVar.u7AVZt5) {
            lw26tVar.u7AVZt5 = false;
            lw26tVar.nccOKIk2y = nLYXu.f6rOkeW().wDcZsq();
            MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
            if (O6GpiiET != null) {
                MKA2OqNGg.Je7HgT(O6GpiiET, false, 7);
            }
        }
        oXayg oxayg = this.VqSO4Lt;
        if (oxayg != null) {
            NLYXu nLYXu2 = oxayg.LyrUgTu;
            if (oxayg.JDp16 == null) {
                ECyBJ4 yAWRFT8N = nLYXu2.f6rOkeW().yAWRFT8N();
                yAWRFT8N.getClass();
                if (yAWRFT8N.LjzdkTaiR.wDcZsq() == null) {
                    return;
                }
            }
            if (oxayg.wDcZsq) {
                oxayg.wDcZsq = false;
                ECyBJ4 yAWRFT8N2 = nLYXu2.f6rOkeW().yAWRFT8N();
                yAWRFT8N2.getClass();
                oxayg.JDp16 = yAWRFT8N2.LjzdkTaiR.wDcZsq();
                if (EffectDef_wMIEmhTEE.rhcemTaC(mKA2OqNGg)) {
                    MKA2OqNGg O6GpiiET2 = mKA2OqNGg.O6GpiiET();
                    if (O6GpiiET2 != null) {
                        MKA2OqNGg.Je7HgT(O6GpiiET2, false, 7);
                        return;
                    }
                    return;
                }
                MKA2OqNGg O6GpiiET3 = mKA2OqNGg.O6GpiiET();
                if (O6GpiiET3 != null) {
                    MKA2OqNGg.A05T2PMh(O6GpiiET3, false, 7);
                }
            }
        }
    }

    public final void ADIKda(boolean Ads_z) {
        if (this.yzolvGg != Ads_z) {
            this.yzolvGg = Ads_z;
            if (Ads_z && !this.LyrUgTu) {
                l844Z(this.wZgCypW + 1);
            } else {
                if (Ads_z || this.LyrUgTu) {
                    return;
                }
                l844Z(this.wZgCypW - 1);
            }
        }
    }

    public final void HFMOOd6dn(boolean Ads_z) {
        if (this.AAWjF6fH != Ads_z) {
            this.AAWjF6fH = Ads_z;
            if (Ads_z && !this.QVd7WzeM) {
                ul9uLJUM(this.ETXmI + 1);
            } else {
                if (Ads_z || this.QVd7WzeM) {
                    return;
                }
                ul9uLJUM(this.ETXmI - 1);
            }
        }
    }

    public final void UgSSdblux(boolean Ads_z) {
        if (this.QVd7WzeM != Ads_z) {
            this.QVd7WzeM = Ads_z;
            if (Ads_z && !this.AAWjF6fH) {
                ul9uLJUM(this.ETXmI + 1);
            } else {
                if (Ads_z || this.AAWjF6fH) {
                    return;
                }
                ul9uLJUM(this.ETXmI - 1);
            }
        }
    }

    public final void ezDzCv6(long j) {
        oXayg oxayg = this.VqSO4Lt;
        if (oxayg != null) {
            NLYXu nLYXu = oxayg.LyrUgTu;
            nLYXu.ul9uLJUM = GBHkDJm.AAWjF6fH;
            MKA2OqNGg mKA2OqNGg = nLYXu.f6rOkeW;
            nLYXu.l844Z = false;
            CqxjJ snapshotObserver = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getSnapshotObserver();
            DrJSQai7e drJSQai7e = new DrJSQai7e(oxayg, j);
            snapshotObserver.getClass();
            if (mKA2OqNGg.wZgCypW != null) {
                snapshotObserver.f6rOkeW(mKA2OqNGg, snapshotObserver.whjgU, drJSQai7e);
            } else {
                snapshotObserver.f6rOkeW(mKA2OqNGg, snapshotObserver.ezDzCv6, drJSQai7e);
            }
            nLYXu.UgSSdblux = true;
            nLYXu.HFMOOd6dn = true;
            boolean rhcemTaC = EffectDef_wMIEmhTEE.rhcemTaC(mKA2OqNGg);
            lw26t lw26tVar = nLYXu.K9OlLG;
            if (rhcemTaC) {
                lw26tVar.wDcZsq = true;
                lw26tVar.JDp16 = true;
            } else {
                lw26tVar.YjE2wtb2 = true;
            }
            nLYXu.ul9uLJUM = GBHkDJm.yzolvGg;
        }
    }

    public final S5IhT f6rOkeW() {
        return (S5IhT) this.f6rOkeW.HyZdy.yzolvGg;
    }

    public final void l844Z(int i) {
        int i2 = this.wZgCypW;
        this.wZgCypW = i;
        if ((i2 == 0) != (i == 0)) {
            MKA2OqNGg O6GpiiET = this.f6rOkeW.O6GpiiET();
            NLYXu nLYXu = O6GpiiET != null ? O6GpiiET.DeqBrqJkz : null;
            if (nLYXu != null) {
                int i3 = nLYXu.wZgCypW;
                if (i == 0) {
                    nLYXu.l844Z(i3 - 1);
                } else {
                    nLYXu.l844Z(i3 + 1);
                }
            }
        }
    }

    public final void pCMOplmOO(boolean Ads_z) {
        if (this.LyrUgTu != Ads_z) {
            this.LyrUgTu = Ads_z;
            if (Ads_z && !this.yzolvGg) {
                l844Z(this.wZgCypW + 1);
            } else {
                if (Ads_z || this.yzolvGg) {
                    return;
                }
                l844Z(this.wZgCypW - 1);
            }
        }
    }

    public final void ul9uLJUM(int i) {
        int i2 = this.ETXmI;
        this.ETXmI = i;
        if ((i2 == 0) != (i == 0)) {
            MKA2OqNGg O6GpiiET = this.f6rOkeW.O6GpiiET();
            NLYXu nLYXu = O6GpiiET != null ? O6GpiiET.DeqBrqJkz : null;
            if (nLYXu != null) {
                int i3 = nLYXu.ETXmI;
                if (i == 0) {
                    nLYXu.ul9uLJUM(i3 - 1);
                } else {
                    nLYXu.ul9uLJUM(i3 + 1);
                }
            }
        }
    }

    public final void whjgU() {
        GBHkDJm gBHkDJm = this.f6rOkeW.DeqBrqJkz.ul9uLJUM;
        GBHkDJm gBHkDJm2 = GBHkDJm.QVd7WzeM;
        GBHkDJm gBHkDJm3 = GBHkDJm.ETXmI;
        if (gBHkDJm == gBHkDJm2 || gBHkDJm == gBHkDJm3) {
            if (this.K9OlLG.Nz1TwXGk) {
                HFMOOd6dn(true);
            } else {
                UgSSdblux(true);
            }
        }
        if (gBHkDJm == gBHkDJm3) {
            oXayg oxayg = this.VqSO4Lt;
            if (oxayg == null || !oxayg.YjE2wtb2) {
                pCMOplmOO(true);
            } else {
                ADIKda(true);
            }
        }
    }
}
