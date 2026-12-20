package defpackage;

import androidx.compose.ui.graphics.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_M9GuxcYI4 implements GDlMcAC {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ PoseTrack_M9GuxcYI4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i = this.ADIKda;
        Skjdi skjdi = null;
        Object obj5 = FIgRr.f6rOkeW;
        Object obj6 = this.AAWjF6fH;
        Object obj7 = this.QVd7WzeM;
        Object obj8 = this.yzolvGg;
        Object obj9 = this.ETXmI;
        switch (i) {
            case 0:
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Number) obj3).intValue();
                Object obj10 = (String) obj8;
                Object obj11 = (uMG50UU2B) obj9;
                Object obj12 = (xwLV3Abo9) obj6;
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.ADIKda(hZG6iE9) ? 4 : 2;
                }
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(obj12, (xwLV3Abo9) obj7);
                    xrwK4I BeCsUfuE = EffectDef_t4.BeCsUfuE(L3RpaCgi.ETXmI, a9wpCYS);
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj12) | a9wpCYS.ADIKda(obj11);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn || NypfFTf == obj5) {
                        NypfFTf = new NjTMcn(obj12, 16, obj11);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf;
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == obj5) {
                        NypfFTf2 = EffectDef_P7QN3tBz.whjgU(!efpUr ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    trRDpaY trrdpay = (trRDpaY) NypfFTf2;
                    Boolean valueOf = Boolean.valueOf(efpUr);
                    boolean ADIKda = a9wpCYS.ADIKda(trrdpay) | a9wpCYS.pCMOplmOO(efpUr) | a9wpCYS.ADIKda(BeCsUfuE) | a9wpCYS.HFMOOd6dn(oeH2scV0n);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf3 == obj5) {
                        Object yvclq = new yVcLQ(trrdpay, efpUr, BeCsUfuE, oeH2scV0n, (Skjdi) null);
                        a9wpCYS.IlzY9q(yvclq);
                        NypfFTf3 = yvclq;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf3, valueOf);
                    G4tDHF71Z g4tDHF71Z = trrdpay.ezDzCv6;
                    xrwK4I BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.AAWjF6fH, a9wpCYS);
                    Object NypfFTf4 = a9wpCYS.NypfFTf();
                    if (NypfFTf4 == obj5) {
                        NypfFTf4 = EffectDef_P7QN3tBz.whjgU(!efpUr ? 1.0f : 0.8f);
                        a9wpCYS.IlzY9q(NypfFTf4);
                    }
                    trRDpaY trrdpay2 = (trRDpaY) NypfFTf4;
                    Boolean valueOf2 = Boolean.valueOf(efpUr);
                    boolean ADIKda2 = a9wpCYS.ADIKda(trrdpay2) | a9wpCYS.pCMOplmOO(efpUr) | a9wpCYS.ADIKda(BeCsUfuE2);
                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                    if (ADIKda2 || NypfFTf5 == obj5) {
                        NypfFTf5 = new cwid2Z(trrdpay2, efpUr, BeCsUfuE2, (Skjdi) null);
                        a9wpCYS.IlzY9q(NypfFTf5);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf5, valueOf2);
                    G4tDHF71Z g4tDHF71Z2 = trrdpay2.ezDzCv6;
                    xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, ((Number) g4tDHF71Z2.AAWjF6fH.getValue()).floatValue(), ((Number) g4tDHF71Z2.AAWjF6fH.getValue()).floatValue(), ((Number) g4tDHF71Z.AAWjF6fH.getValue()).floatValue(), TimelineKeyframeEngine.ezDzCv6, null, 131064);
                    boolean pCMOplmOO = a9wpCYS.pCMOplmOO(efpUr) | a9wpCYS.HFMOOd6dn(obj12) | a9wpCYS.HFMOOd6dn(obj10);
                    Object NypfFTf6 = a9wpCYS.NypfFTf();
                    if (pCMOplmOO || NypfFTf6 == obj5) {
                        NypfFTf6 = new UI_FQuNk(efpUr, obj10, obj12, 4);
                        a9wpCYS.IlzY9q(NypfFTf6);
                    }
                    xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(whjgU, false, (dLG4I) NypfFTf6);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                        v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    v9PYFr2V.O6GpiiET(intValue & 14, hZG6iE9, a9wpCYS, true);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return RHta768t.f6rOkeW;
            default:
                xxxBs8 xxxbs8 = (xxxBs8) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                JA4Hu jA4Hu = (JA4Hu) obj7;
                T6lqm57d t6lqm57d = (T6lqm57d) obj6;
                TYxuuP tYxuuP = (TYxuuP) obj9;
                a9wpCYS2.rinpGNjq6(-84507373);
                boolean booleanValue = ((Boolean) a9wpCYS2.QVd7WzeM(RyRPy.LjzdkTaiR)).booleanValue();
                boolean pCMOplmOO2 = a9wpCYS2.pCMOplmOO(booleanValue);
                Object NypfFTf7 = a9wpCYS2.NypfFTf();
                if (pCMOplmOO2 || NypfFTf7 == obj5) {
                    NypfFTf7 = new kbytK(booleanValue);
                    a9wpCYS2.IlzY9q(NypfFTf7);
                }
                kbytK kbytk = (kbytK) NypfFTf7;
                boolean Ads_z = t6lqm57d.f6rOkeW != 16;
                if (((Boolean) ((OSk2R) ((NBaEN) a9wpCYS2.QVd7WzeM(RyRPy.rGxYDgGQl))).ezDzCv6.getValue()).booleanValue() && jA4Hu.whjgU() && daAp3zg.ezDzCv6(tYxuuP.whjgU) && Ads_z) {
                    a9wpCYS2.rinpGNjq6(-707487962);
                    Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
                    daAp3zg daap3zg = new daAp3zg(tYxuuP.whjgU);
                    boolean ADIKda3 = a9wpCYS2.ADIKda(kbytk);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (ADIKda3 || NypfFTf8 == obj5) {
                        NypfFTf8 = new WorkMgr_EZX81a(kbytk, skjdi, 21);
                        a9wpCYS2.IlzY9q(NypfFTf8);
                    }
                    EffectDef_wMIEmhTEE.DeqBrqJkz(zmx3Uz2p, daap3zg, (HZG6iE9) NypfFTf8, a9wpCYS2);
                    boolean ADIKda4 = a9wpCYS2.ADIKda(kbytk) | a9wpCYS2.ADIKda((fcjID4v) obj8) | a9wpCYS2.HFMOOd6dn(tYxuuP) | a9wpCYS2.ADIKda(jA4Hu) | a9wpCYS2.HFMOOd6dn(t6lqm57d);
                    fcjID4v fcjid4v = (fcjID4v) obj8;
                    TYxuuP tYxuuP2 = (TYxuuP) obj9;
                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                    if (ADIKda4 || NypfFTf9 == obj5) {
                        Object qdmiphM = new QdmiphM(kbytk, fcjid4v, tYxuuP2, jA4Hu, t6lqm57d);
                        a9wpCYS2.IlzY9q(qdmiphM);
                        NypfFTf9 = qdmiphM;
                    }
                    obj4 = androidx.compose.ui.draw.MediaCodec_X5PRUel.ezDzCv6(xxxbs8, (dLG4I) NypfFTf9);
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    a9wpCYS2.rinpGNjq6(-705473241);
                    a9wpCYS2.VqSO4Lt(false);
                    obj4 = Ag92vGOx1.f6rOkeW;
                }
                a9wpCYS2.VqSO4Lt(false);
                return obj4;
        }
    }
}
