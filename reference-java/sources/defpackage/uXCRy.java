package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class uXCRy {
    public VOg2az ADIKda;
    public k9aSAXlAz ETXmI;
    public List HFMOOd6dn;
    public bf7HG LyrUgTu;
    public RIs4oPKOG QVd7WzeM;
    public int UgSSdblux;
    public int ezDzCv6;
    public Zmx3Uz2p f6rOkeW;
    public int l844Z;
    public kfyfeIs pCMOplmOO;
    public d4I589 qLct9R1Ik;
    public long rj2oTU;
    public boolean ul9uLJUM;
    public QM13DLl5f wZgCypW;
    public Cx6aSDZpW whjgU;
    public Graphics_VfGLH9F yzolvGg;
    public long AAWjF6fH = SuNK6a7.f6rOkeW;
    public int K9OlLG = -1;
    public int VqSO4Lt = -1;

    public uXCRy(Zmx3Uz2p zmx3Uz2p, k9aSAXlAz k9asaxlaz, Cx6aSDZpW cx6aSDZpW, int i, boolean Ads_z, int i2, int i3, List list, kfyfeIs kfyfeis) {
        this.f6rOkeW = zmx3Uz2p;
        this.whjgU = cx6aSDZpW;
        this.ezDzCv6 = i;
        this.ul9uLJUM = Ads_z;
        this.l844Z = i2;
        this.UgSSdblux = i3;
        this.HFMOOd6dn = list;
        this.pCMOplmOO = kfyfeis;
        this.ETXmI = k9asaxlaz;
    }

    public final QM13DLl5f HFMOOd6dn(bf7HG bf7hg, long j, k7lr2I k7lr2i) {
        float min = Math.min(k7lr2i.f6rOkeW.HFMOOd6dn(), k7lr2i.ul9uLJUM);
        Zmx3Uz2p zmx3Uz2p = this.f6rOkeW;
        k9aSAXlAz k9asaxlaz = this.ETXmI;
        List list = this.HFMOOd6dn;
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        int i = this.l844Z;
        boolean Ads_z = this.ul9uLJUM;
        int i2 = this.ezDzCv6;
        RIs4oPKOG rIs4oPKOG = this.QVd7WzeM;
        rIs4oPKOG.getClass();
        return new QM13DLl5f(new z3U0iR(zmx3Uz2p, k9asaxlaz, list, i, Ads_z, i2, rIs4oPKOG, bf7hg, this.whjgU, j), k7lr2i, WbezOwy.ul9uLJUM(j, (EffectDef_s4NUsDJA4.pCMOplmOO(min) << 32) | (EffectDef_s4NUsDJA4.pCMOplmOO(k7lr2i.l844Z) & 4294967295L)));
    }

    public final void UgSSdblux(k9aSAXlAz k9asaxlaz) {
        boolean ul9uLJUM = k9asaxlaz.ul9uLJUM(this.ETXmI);
        this.ETXmI = k9asaxlaz;
        if (ul9uLJUM) {
            return;
        }
        this.rj2oTU <<= 2;
        this.yzolvGg = null;
        this.wZgCypW = null;
        this.VqSO4Lt = -1;
        this.K9OlLG = -1;
    }

    public final boolean ezDzCv6(long j, bf7HG bf7hg) {
        this.rj2oTU = (this.rj2oTU << 2) | 3;
        long pCMOplmOO = this.UgSSdblux > 1 ? pCMOplmOO(j, bf7hg) : j;
        QM13DLl5f qM13DLl5f = this.wZgCypW;
        if (qM13DLl5f != null) {
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
            if (!k7lr2i.f6rOkeW.ezDzCv6()) {
                bf7HG bf7hg2 = z3u0ir.pCMOplmOO;
                long j2 = z3u0ir.AAWjF6fH;
                if (bf7hg == bf7hg2 && (uj7tU9.whjgU(pCMOplmOO, j2) || (uj7tU9.pCMOplmOO(pCMOplmOO) == uj7tU9.pCMOplmOO(j2) && uj7tU9.AAWjF6fH(pCMOplmOO) == uj7tU9.AAWjF6fH(j2) && uj7tU9.HFMOOd6dn(pCMOplmOO) >= k7lr2i.l844Z && !k7lr2i.ezDzCv6))) {
                    QM13DLl5f qM13DLl5f2 = this.wZgCypW;
                    qM13DLl5f2.getClass();
                    if (uj7tU9.whjgU(pCMOplmOO, qM13DLl5f2.f6rOkeW.AAWjF6fH)) {
                        return false;
                    }
                    QM13DLl5f qM13DLl5f3 = this.wZgCypW;
                    qM13DLl5f3.getClass();
                    this.wZgCypW = HFMOOd6dn(bf7hg, pCMOplmOO, qM13DLl5f3.whjgU);
                    return true;
                }
            }
        }
        kfyfeIs kfyfeis = this.pCMOplmOO;
        if (kfyfeis != null) {
            this.LyrUgTu = bf7hg;
            long j3 = this.ETXmI.f6rOkeW.whjgU;
            if (this.qLct9R1Ik == null) {
                this.qLct9R1Ik = new d4I589(this);
            }
            d4I589 d4i589 = this.qLct9R1Ik;
            d4i589.getClass();
            float RB9Whqf = d4i589.RB9Whqf(kfyfeis.ezDzCv6);
            float RB9Whqf2 = d4i589.RB9Whqf(kfyfeis.f6rOkeW);
            float RB9Whqf3 = d4i589.RB9Whqf(kfyfeis.whjgU);
            float f = 2.0f;
            float f2 = (RB9Whqf2 + RB9Whqf3) / 2.0f;
            float f3 = RB9Whqf3;
            float f4 = RB9Whqf2;
            while (f3 - f4 >= RB9Whqf) {
                float f5 = f;
                float f6 = f3;
                if (kfyfeIs.f6rOkeW(d4i589.whjgU(j, d4i589.vnhhF08tq(f2)))) {
                    f3 = f2;
                } else {
                    f4 = f2;
                    f3 = f6;
                }
                f2 = (f4 + f3) / f5;
                f = f5;
            }
            float floor = (((float) Math.floor((f4 - RB9Whqf2) / RB9Whqf)) * RB9Whqf) + RB9Whqf2;
            float UI_f7 = RB9Whqf + floor;
            if (UI_f7 <= RB9Whqf3 && !kfyfeIs.f6rOkeW(d4i589.whjgU(j, d4i589.vnhhF08tq(UI_f7)))) {
                floor = UI_f7;
            }
            long vnhhF08tq = d4i589.vnhhF08tq(floor);
            if (zqRE0.ul9uLJUM(vnhhF08tq)) {
                vnhhF08tq = px9Ts.f6rOkeW(j3, vnhhF08tq);
            }
            long j4 = vnhhF08tq;
            if (this.qLct9R1Ik == null) {
                this.qLct9R1Ik = new d4I589(this);
            }
            d4I589 d4i5892 = this.qLct9R1Ik;
            d4i5892.getClass();
            QM13DLl5f qM13DLl5f4 = d4i5892.ADIKda;
            if (qM13DLl5f4 != null) {
                z3U0iR z3u0ir2 = qM13DLl5f4.f6rOkeW;
                if (zqRE0.f6rOkeW(j4, z3u0ir2.whjgU.f6rOkeW.whjgU) && z3u0ir2.UgSSdblux == this.ezDzCv6) {
                    this.wZgCypW = qM13DLl5f4;
                    return true;
                }
            }
            UgSSdblux(k9aSAXlAz.f6rOkeW(this.ETXmI, 0L, j4, null, null, 0L, null, 0L, null, null, 16777213));
        }
        this.wZgCypW = HFMOOd6dn(bf7hg, pCMOplmOO, whjgU(pCMOplmOO, bf7hg));
        return true;
    }

    public final int f6rOkeW(int i, bf7HG bf7hg) {
        int i2 = this.K9OlLG;
        int i3 = this.VqSO4Lt;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long f6rOkeW = WbezOwy.f6rOkeW(0, i, 0, Integer.MAX_VALUE);
        if (this.UgSSdblux > 1) {
            f6rOkeW = pCMOplmOO(f6rOkeW, bf7hg);
        }
        int pCMOplmOO = EffectDef_s4NUsDJA4.pCMOplmOO(whjgU(f6rOkeW, bf7hg).l844Z);
        int ADIKda = uj7tU9.ADIKda(f6rOkeW);
        if (pCMOplmOO < ADIKda) {
            pCMOplmOO = ADIKda;
        }
        this.K9OlLG = i;
        this.VqSO4Lt = pCMOplmOO;
        return pCMOplmOO;
    }

    public final Graphics_VfGLH9F l844Z(bf7HG bf7hg) {
        Graphics_VfGLH9F vfGLH9F = this.yzolvGg;
        if (vfGLH9F == null || bf7hg != this.LyrUgTu || vfGLH9F.ezDzCv6()) {
            this.LyrUgTu = bf7hg;
            Zmx3Uz2p zmx3Uz2p = this.f6rOkeW;
            k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(this.ETXmI, bf7hg);
            RIs4oPKOG rIs4oPKOG = this.QVd7WzeM;
            rIs4oPKOG.getClass();
            Cx6aSDZpW cx6aSDZpW = this.whjgU;
            List list = this.HFMOOd6dn;
            if (list == null) {
                list = iSrlW8ZYG.ADIKda;
            }
            vfGLH9F = new Graphics_VfGLH9F(zmx3Uz2p, K9OlLG, list, rIs4oPKOG, cx6aSDZpW);
        }
        this.yzolvGg = vfGLH9F;
        return vfGLH9F;
    }

    public final long pCMOplmOO(long j, bf7HG bf7hg) {
        VOg2az vOg2az = this.ADIKda;
        k9aSAXlAz k9asaxlaz = this.ETXmI;
        RIs4oPKOG rIs4oPKOG = this.QVd7WzeM;
        rIs4oPKOG.getClass();
        VOg2az A05T2PMh = EffectDef_s4.A05T2PMh(vOg2az, bf7hg, k9asaxlaz, rIs4oPKOG, this.whjgU);
        this.ADIKda = A05T2PMh;
        return A05T2PMh.f6rOkeW(this.UgSSdblux, j);
    }

    public final String toString() {
        z3U0iR z3u0ir;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object obj = "null";
        sb.append(this.wZgCypW != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) SuNK6a7.whjgU(this.AAWjF6fH));
        sb.append(", history=");
        sb.append(this.rj2oTU);
        sb.append(", constraints=");
        QM13DLl5f qM13DLl5f = this.wZgCypW;
        if (qM13DLl5f != null && (z3u0ir = qM13DLl5f.f6rOkeW) != null) {
            obj = new uj7tU9(z3u0ir.AAWjF6fH);
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }

    public final void ul9uLJUM(RIs4oPKOG rIs4oPKOG) {
        long j;
        RIs4oPKOG rIs4oPKOG2 = this.QVd7WzeM;
        if (rIs4oPKOG != null) {
            int i = SuNK6a7.whjgU;
            j = SuNK6a7.f6rOkeW(rIs4oPKOG.f6rOkeW(), rIs4oPKOG.QsFrG());
        } else {
            j = SuNK6a7.f6rOkeW;
        }
        if (rIs4oPKOG2 == null) {
            this.QVd7WzeM = rIs4oPKOG;
            this.AAWjF6fH = j;
            return;
        }
        if (rIs4oPKOG == null || this.AAWjF6fH != j) {
            this.QVd7WzeM = rIs4oPKOG;
            this.AAWjF6fH = j;
            this.rj2oTU = (this.rj2oTU << 2) | 1;
            this.yzolvGg = null;
            this.wZgCypW = null;
            this.VqSO4Lt = -1;
            this.K9OlLG = -1;
            this.qLct9R1Ik = null;
        }
    }

    public final k7lr2I whjgU(long j, bf7HG bf7hg) {
        Graphics_VfGLH9F l844Z = l844Z(bf7hg);
        long YjE2wtb2 = GLRender_Nah0nt.YjE2wtb2(j, this.ul9uLJUM, this.ezDzCv6, l844Z.HFMOOd6dn());
        boolean Ads_z = this.ul9uLJUM;
        int i = this.ezDzCv6;
        int i2 = this.l844Z;
        return new k7lr2I(l844Z, YjE2wtb2, ((Ads_z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }
}
