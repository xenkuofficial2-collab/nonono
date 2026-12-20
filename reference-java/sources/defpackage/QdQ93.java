package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class QdQ93 {
    public I3SCFW ETXmI;
    public final DiUbf f6rOkeW;
    public EffectDef_Vc02bE4 yzolvGg;
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public final DataModel_V5wTnZ ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(new m9fuUr(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2047));
    public final DataModel_V5wTnZ ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public final DataModel_V5wTnZ l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(xIoW1C.ul9uLJUM);
    public final DataModel_j7erPF UgSSdblux = new DataModel_j7erPF(1.0f);
    public final DataModel_V5wTnZ HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(new GXIrryl0(0));
    public final DataModel_V5wTnZ pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(new YycEtMW9G(0));
    public float ADIKda = 1.0f;
    public dLG4I AAWjF6fH = new PoseTrack_rr7SV(9);
    public dLG4I QVd7WzeM = new PoseTrack_rr7SV(10);

    public QdQ93(DiUbf diUbf) {
        this.f6rOkeW = diUbf;
    }

    public final void ADIKda() {
        I3SCFW l844Z;
        DiUbf diUbf = this.f6rOkeW;
        if (diUbf.f6rOkeW() || (l844Z = l844Z()) == null) {
            return;
        }
        List list = l844Z.f6rOkeW;
        qHB1ilMGT pCMOplmOO = pCMOplmOO(l844Z);
        if (pCMOplmOO == null) {
            return;
        }
        MLInfer_zvu5c f6rOkeW = f6rOkeW(l844Z, pCMOplmOO);
        long j = f6rOkeW.ADIKda;
        diUbf.l844Z(j);
        EffectDef_s4 s4Var = (EffectDef_s4) f6rOkeW.AAWjF6fH;
        boolean Ads_z = s4Var instanceof L1iBhssN;
        QWR0q2V qWR0q2V = QWR0q2V.ADIKda;
        if (Ads_z) {
            if (diUbf.ezDzCv6() == qWR0q2V) {
                xDn4fNikm xdn4fnikm = ((L1iBhssN) s4Var).BeCsUfuE;
                if (xdn4fnikm.equals(EffectDef_rFNUJbAal.qLct9R1Ik(list))) {
                    dLG4I dlg4i = this.QVd7WzeM;
                    int i = xdn4fnikm.f6rOkeW;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    int i2 = 0;
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
                        if (i2 == i) {
                            tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, null, true, 1);
                        }
                        arrayList.add(tIe1hOChq);
                        i2 = i3;
                    }
                    dlg4i.invoke(I3SCFW.f6rOkeW(l844Z, arrayList, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022));
                    return;
                }
            }
            diUbf.UgSSdblux(((L1iBhssN) s4Var).BeCsUfuE);
            return;
        }
        if (s4Var instanceof cqIpW5OJ) {
            cqIpW5OJ cqipw5oj = (cqIpW5OJ) s4Var;
            diUbf.UgSSdblux(cqipw5oj.BeCsUfuE);
            diUbf.l844Z.setValue(Boolean.valueOf(cqipw5oj.jFnKp));
            return;
        }
        if (s4Var instanceof y1WH2) {
            DataModel_yluye IexGxNR = EffectDef_wUzRf.IexGxNR(list, ((y1WH2) s4Var).BeCsUfuE);
            List list2 = (List) IexGxNR.ADIKda;
            diUbf.UgSSdblux((xDn4fNikm) IexGxNR.AAWjF6fH);
            this.QVd7WzeM.invoke(I3SCFW.f6rOkeW(l844Z, list2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022));
            return;
        }
        if (s4Var != null) {
            Analytics_hLre3N.ADIKda();
            return;
        }
        if (diUbf.ezDzCv6() != qWR0q2V) {
            diUbf.UgSSdblux(null);
            return;
        }
        GXIrryl0 f6rOkeW2 = pCMOplmOO.f6rOkeW(j);
        if (f6rOkeW2 != null) {
            long j2 = f6rOkeW2.f6rOkeW;
            DataModel_yluye ADIKda = EffectDef_rFNUJbAal.ADIKda(list, diUbf, new VlqFMIt(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK));
            List list3 = (List) ADIKda.ADIKda;
            diUbf.UgSSdblux((xDn4fNikm) ADIKda.AAWjF6fH);
            this.QVd7WzeM.invoke(I3SCFW.f6rOkeW(l844Z, list3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022));
        }
    }

    public final dEUeyy HFMOOd6dn() {
        I3SCFW l844Z;
        qHB1ilMGT pCMOplmOO;
        DiUbf diUbf = this.f6rOkeW;
        if (!diUbf.f6rOkeW() && (l844Z = l844Z()) != null && this.yzolvGg == null && (pCMOplmOO = pCMOplmOO(l844Z)) != null) {
            EffectDef_s4 s4Var = (EffectDef_s4) f6rOkeW(l844Z, pCMOplmOO).AAWjF6fH;
            boolean Ads_z = s4Var instanceof L1iBhssN;
            duwccwY duwccwy = duwccwY.QVd7WzeM;
            QWR0q2V qWR0q2V = QWR0q2V.ADIKda;
            if (Ads_z) {
                if (diUbf.ezDzCv6() == qWR0q2V && ((L1iBhssN) s4Var).BeCsUfuE.equals(EffectDef_rFNUJbAal.qLct9R1Ik(l844Z.f6rOkeW))) {
                    duwccwy = duwccwY.yzolvGg;
                }
                return new dEUeyy(duwccwy, duwccwY.LyrUgTu, s4Var);
            }
            if (s4Var instanceof cqIpW5OJ) {
                return new dEUeyy(duwccwy, duwccwY.wZgCypW, s4Var);
            }
            if (s4Var instanceof y1WH2) {
                y1WH2 y1wh2 = (y1WH2) s4Var;
                izwHodxG izwhodxg = y1wh2.BeCsUfuE;
                boolean z2 = y1wh2.jFnKp;
                return new dEUeyy(z2 ? duwccwY.VqSO4Lt : duwccwY.K9OlLG, duwccwY.qLct9R1Ik, new DataModel_ghIqyIBc(Integer.valueOf(izwhodxg.f6rOkeW), Integer.valueOf(izwhodxg.whjgU), Boolean.valueOf(z2)));
            }
            if (s4Var != null) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
            if (diUbf.ezDzCv6() == qWR0q2V) {
                return new dEUeyy(duwccwY.ADIKda, duwccwY.AAWjF6fH, null);
            }
            return new dEUeyy(diUbf.whjgU() != null ? duwccwY.ETXmI : null, null, null);
        }
        return new dEUeyy(null, null, null);
    }

    public final void UgSSdblux(float f, float f2) {
        I3SCFW i3scfw;
        GXIrryl0 f6rOkeW;
        List list;
        VlqFMIt vlqFMIt;
        List VIhQS3;
        DiUbf diUbf = this.f6rOkeW;
        DataModel_V5wTnZ v5wTnZ = diUbf.pCMOplmOO;
        if (diUbf.f6rOkeW()) {
            return;
        }
        DataModel_V5wTnZ v5wTnZ2 = this.l844Z;
        float f3 = ((xIoW1C) v5wTnZ2.getValue()).f6rOkeW;
        float f4 = ((xIoW1C) v5wTnZ2.getValue()).whjgU;
        diUbf.l844Z((Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (((GXIrryl0) v5wTnZ.getValue()).f6rOkeW >> 32)) + f, -f3, f3)) << 32) | (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (((GXIrryl0) v5wTnZ.getValue()).f6rOkeW & 4294967295L)) + f2, -f4, f4)) & 4294967295L));
        EffectDef_Vc02bE4 vc02bE4 = this.yzolvGg;
        if (vc02bE4 == null || (i3scfw = this.ETXmI) == null) {
            return;
        }
        List list2 = i3scfw.f6rOkeW;
        qHB1ilMGT pCMOplmOO = pCMOplmOO(i3scfw);
        if (pCMOplmOO == null || (f6rOkeW = pCMOplmOO.f6rOkeW(EffectDef_rFNUJbAal.ETXmI(i3scfw, diUbf, pCMOplmOO, this.ADIKda, false).ADIKda)) == null) {
            return;
        }
        long j = f6rOkeW.f6rOkeW;
        xDn4fNikm u7AVZt5 = vc02bE4.u7AVZt5();
        TIe1hOChq tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(list2, u7AVZt5.f6rOkeW);
        if (tIe1hOChq == null || (list = tIe1hOChq.f6rOkeW) == null || (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(list, u7AVZt5.whjgU)) == null) {
            return;
        }
        float f5 = vlqFMIt.whjgU;
        float f6 = vlqFMIt.f6rOkeW;
        if (vc02bE4 instanceof KKTyw) {
            VIhQS3 = EffectDef_wUzRf.udFZ2CUi(list2, u7AVZt5, Float.intBitsToFloat((int) (j >> 32)) - f6, Float.intBitsToFloat((int) (j & 4294967295L)) - f5);
        } else if (vc02bE4 instanceof hhnXX4lz) {
            VIhQS3 = EffectDef_wUzRf.ABtCvv(i3scfw.f6rOkeW, u7AVZt5, ((hhnXX4lz) vc02bE4).wG8XtF, Float.intBitsToFloat((int) (j >> 32)) - f6, Float.intBitsToFloat((int) (j & 4294967295L)) - f5, diUbf.ul9uLJUM(u7AVZt5, vlqFMIt));
        } else {
            if (!(vc02bE4 instanceof uU60Fo7)) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            float l844Z = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(pCMOplmOO.ul9uLJUM(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), pCMOplmOO.ul9uLJUM(f6, f5)));
            float UI_f7 = this.ADIKda * 3.0f;
            List list3 = i3scfw.f6rOkeW;
            VIhQS3 = l844Z < UI_f7 ? EffectDef_wUzRf.VIhQS3(list3, u7AVZt5, xYSOy.ADIKda) : EffectDef_wUzRf.ABtCvv(list3, u7AVZt5, true, Float.intBitsToFloat(i) - f6, Float.intBitsToFloat(i2) - f5, true);
        }
        I3SCFW f6rOkeW2 = I3SCFW.f6rOkeW(i3scfw, VIhQS3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022);
        this.AAWjF6fH.invoke(f6rOkeW2);
        this.ETXmI = f6rOkeW2;
    }

    public final boolean ezDzCv6() {
        I3SCFW l844Z;
        xDn4fNikm whjgU;
        TIe1hOChq tIe1hOChq;
        List list;
        VlqFMIt vlqFMIt;
        qHB1ilMGT pCMOplmOO;
        DiUbf diUbf = this.f6rOkeW;
        if (diUbf.f6rOkeW() || diUbf.ezDzCv6() != QWR0q2V.AAWjF6fH || (l844Z = l844Z()) == null || (whjgU = diUbf.whjgU()) == null || (tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(l844Z.f6rOkeW, whjgU.f6rOkeW)) == null || (list = tIe1hOChq.f6rOkeW) == null || (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(list, whjgU.whjgU)) == null || (pCMOplmOO = pCMOplmOO(l844Z)) == null) {
            return false;
        }
        Boolean bool = (Boolean) diUbf.l844Z.getValue();
        if (bool != null) {
            if (!(bool.booleanValue() ? vlqFMIt.ezDzCv6() : vlqFMIt.whjgU())) {
                return false;
            }
        }
        float f = vlqFMIt.f6rOkeW;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        float f3 = f + (bool == null ? 0.0f : bool.booleanValue() ? vlqFMIt.l844Z : vlqFMIt.ezDzCv6);
        float f4 = vlqFMIt.whjgU;
        if (bool != null) {
            f2 = bool.booleanValue() ? vlqFMIt.UgSSdblux : vlqFMIt.ul9uLJUM;
        }
        diUbf.l844Z(pCMOplmOO.ezDzCv6(f3, f4 + f2));
        this.ETXmI = l844Z;
        this.yzolvGg = bool == null ? new KKTyw(whjgU) : new hhnXX4lz(whjgU, bool.booleanValue());
        return true;
    }

    public final MLInfer_zvu5c f6rOkeW(I3SCFW i3scfw, qHB1ilMGT qhb1ilmgt) {
        return EffectDef_rFNUJbAal.ETXmI(i3scfw, this.f6rOkeW, qhb1ilmgt, this.ADIKda, this.yzolvGg == null);
    }

    public final I3SCFW l844Z() {
        return (I3SCFW) this.whjgU.getValue();
    }

    public final qHB1ilMGT pCMOplmOO(I3SCFW i3scfw) {
        int i;
        long j = ((YycEtMW9G) this.pCMOplmOO.getValue()).f6rOkeW;
        int i2 = (int) (j >> 32);
        if (i2 == 0 || (i = (int) (j & 4294967295L)) == 0) {
            return null;
        }
        return new qHB1ilMGT((m9fuUr) this.ezDzCv6.getValue(), i3scfw.whjgU, i3scfw.ezDzCv6, (Float.floatToRawIntBits(i2 / 2.0f) << 32) | (Float.floatToRawIntBits(i / 2.0f) & 4294967295L), ((GXIrryl0) this.HFMOOd6dn.getValue()).f6rOkeW, EffectDef_a21.vnhhF08tq(i2, i, (xIoW1C) this.l844Z.getValue()) * this.UgSSdblux.HFMOOd6dn(), (BpwpezWGZ) this.ul9uLJUM.getValue());
    }

    public final void ul9uLJUM() {
        I3SCFW i3scfw = this.ETXmI;
        this.ETXmI = null;
        this.yzolvGg = null;
        if (i3scfw != null) {
            this.QVd7WzeM.invoke(i3scfw);
        }
    }

    public final boolean whjgU() {
        I3SCFW l844Z;
        GXIrryl0 f6rOkeW;
        DiUbf diUbf = this.f6rOkeW;
        if (!diUbf.f6rOkeW() && (l844Z = l844Z()) != null) {
            List list = l844Z.f6rOkeW;
            qHB1ilMGT pCMOplmOO = pCMOplmOO(l844Z);
            if (pCMOplmOO != null) {
                MLInfer_zvu5c f6rOkeW2 = f6rOkeW(l844Z, pCMOplmOO);
                long j = f6rOkeW2.ADIKda;
                diUbf.l844Z(j);
                EffectDef_s4 s4Var = (EffectDef_s4) f6rOkeW2.AAWjF6fH;
                if (s4Var instanceof L1iBhssN) {
                    xDn4fNikm xdn4fnikm = ((L1iBhssN) s4Var).BeCsUfuE;
                    diUbf.UgSSdblux(xdn4fnikm);
                    this.ETXmI = l844Z;
                    this.yzolvGg = new KKTyw(xdn4fnikm);
                    return true;
                }
                if (s4Var instanceof cqIpW5OJ) {
                    cqIpW5OJ cqipw5oj = (cqIpW5OJ) s4Var;
                    boolean Ads_z = cqipw5oj.jFnKp;
                    xDn4fNikm xdn4fnikm2 = cqipw5oj.BeCsUfuE;
                    diUbf.UgSSdblux(xdn4fnikm2);
                    diUbf.l844Z.setValue(Boolean.valueOf(Ads_z));
                    this.ETXmI = l844Z;
                    this.yzolvGg = new hhnXX4lz(xdn4fnikm2, Ads_z);
                    return true;
                }
                if (s4Var instanceof y1WH2) {
                    DataModel_yluye IexGxNR = EffectDef_wUzRf.IexGxNR(list, ((y1WH2) s4Var).BeCsUfuE);
                    List list2 = (List) IexGxNR.ADIKda;
                    xDn4fNikm xdn4fnikm3 = (xDn4fNikm) IexGxNR.AAWjF6fH;
                    diUbf.UgSSdblux(xdn4fnikm3);
                    I3SCFW f6rOkeW3 = I3SCFW.f6rOkeW(l844Z, list2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022);
                    this.AAWjF6fH.invoke(f6rOkeW3);
                    this.ETXmI = f6rOkeW3;
                    this.yzolvGg = new KKTyw(xdn4fnikm3);
                    return true;
                }
                if (s4Var != null) {
                    Analytics_hLre3N.ADIKda();
                    return false;
                }
                if (diUbf.ezDzCv6() == QWR0q2V.ADIKda && (f6rOkeW = pCMOplmOO.f6rOkeW(j)) != null) {
                    long j2 = f6rOkeW.f6rOkeW;
                    DataModel_yluye ADIKda = EffectDef_rFNUJbAal.ADIKda(list, diUbf, new VlqFMIt(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK));
                    List list3 = (List) ADIKda.ADIKda;
                    xDn4fNikm xdn4fnikm4 = (xDn4fNikm) ADIKda.AAWjF6fH;
                    diUbf.UgSSdblux(xdn4fnikm4);
                    I3SCFW f6rOkeW4 = I3SCFW.f6rOkeW(l844Z, list3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022);
                    this.AAWjF6fH.invoke(f6rOkeW4);
                    this.ETXmI = f6rOkeW4;
                    this.yzolvGg = new uU60Fo7(xdn4fnikm4);
                    return true;
                }
            }
        }
        return false;
    }
}
