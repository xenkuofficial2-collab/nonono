package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* loaded from: classes.dex */
public final class PoseTrack_yDcdHD8C extends VpuE4n implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_yDcdHD8C(Graphics_x1Yof7A x1yof7a, HZG6iE9 hZG6iE9, int i) {
        super(2);
        this.AAWjF6fH = 0;
        this.QVd7WzeM = x1yof7a;
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.ETXmI;
        Object obj4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                AndroidCompositionLocals_androidKt.f6rOkeW((Graphics_x1Yof7A) obj4, (HZG6iE9) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 1:
                int intValue = ((Number) obj).intValue();
                fREUByvd freubyvd = (fREUByvd) obj2;
                UI_GDNnJe gDNnJe = (UI_GDNnJe) obj3;
                if (!((HofVLF) obj4).whjgU.whjgU(freubyvd.HFMOOd6dn)) {
                    gDNnJe.ETXmI(intValue, freubyvd);
                    gDNnJe.K9OlLG.qLct9R1Ik(rHta768t);
                    break;
                }
                break;
            case 2:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                PoseTrack_T9qRd t9qRd = (PoseTrack_T9qRd) obj4;
                if (!a9wpCYS.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (NypfFTf == ss1Var) {
                        NypfFTf = PoseTrack_b2K87u.qLct9R1Ik;
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(Ag92vGOx1.f6rOkeW, false, (dLG4I) NypfFTf);
                    boolean ADIKda = a9wpCYS.ADIKda(t9qRd);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new sqsQ7(t9qRd, 1);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    xxxBs8 LyrUgTu = AudioDecodeAAC_Merged.LyrUgTu(MediaCodec_X5PRUel.l844Z(f6rOkeW, (dLG4I) NypfFTf2), t9qRd.getCanCalculatePosition() ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                    HZG6iE9 hZG6iE9 = (HZG6iE9) ((bcOBOeMNL) obj3).getValue();
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (NypfFTf3 == ss1Var) {
                        NypfFTf3 = PoseTrack_Onhx0.ezDzCv6;
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    BrWb7v brWb7v = (BrWb7v) NypfFTf3;
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    v9PYFr2V.O6GpiiET(0, hZG6iE9, a9wpCYS, true);
                    break;
                }
                break;
            case 3:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Number) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    Boolean bool = (Boolean) ((EAfKIpAf) obj4).HFMOOd6dn.getValue();
                    boolean booleanValue = bool.booleanValue();
                    HZG6iE9 hZG6iE92 = (HZG6iE9) obj3;
                    a9wpCYS2.M2b6zB(bool);
                    boolean pCMOplmOO = a9wpCYS2.pCMOplmOO(booleanValue);
                    if (booleanValue) {
                        hZG6iE92.invoke(a9wpCYS2, 0);
                    } else {
                        if (a9wpCYS2.ETXmI != 0) {
                            PoseTrack_ozfQRXd.ezDzCv6("No nodes can be emitted before calling dactivateToEndGroup");
                        }
                        if (!a9wpCYS2.w1oFEcp8) {
                            if (pCMOplmOO) {
                                qilMAlM7 qilmalm7 = a9wpCYS2.lfEweIeJ;
                                int i2 = qilmalm7.HFMOOd6dn;
                                int i3 = qilmalm7.pCMOplmOO;
                                GjotN gjotN = a9wpCYS2.HyZdy;
                                gjotN.getClass();
                                gjotN.ul9uLJUM(false);
                                gjotN.whjgU.rGxYDgGQl.hRCPsn(w2I0XC.ezDzCv6);
                                PoseTrack_ozfQRXd.f6rOkeW(i2, a9wpCYS2.rj2oTU, i3);
                                a9wpCYS2.lfEweIeJ.rGxYDgGQl();
                            } else {
                                a9wpCYS2.A05T2PMh();
                            }
                        }
                    }
                    if (a9wpCYS2.u7AVZt5 && a9wpCYS2.lfEweIeJ.ADIKda == a9wpCYS2.nccOKIk2y) {
                        a9wpCYS2.nccOKIk2y = -1;
                        a9wpCYS2.u7AVZt5 = false;
                    }
                    a9wpCYS2.VqSO4Lt(false);
                    break;
                }
                break;
            default:
                aj7olK aj7olk = (aj7olK) obj;
                OScF1WZ oScF1WZ = (OScF1WZ) obj2;
                S5IhT s5IhT = (S5IhT) obj4;
                MKA2OqNGg mKA2OqNGg = s5IhT.LjzdkTaiR;
                if (!mKA2OqNGg.IexGxNR()) {
                    s5IhT.vnhhF08tq = true;
                    break;
                } else {
                    s5IhT.HyZdy = aj7olk;
                    s5IhT.jFnKp = oScF1WZ;
                    CqxjJ snapshotObserver = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getSnapshotObserver();
                    qSOxjOR2 qsoxjor2 = S5IhT.NypfFTf;
                    snapshotObserver.f6rOkeW(s5IhT, UI_dYqxin.K9OlLG, (TvvwoYsnQ) obj3);
                    s5IhT.vnhhF08tq = false;
                    break;
                }
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_yDcdHD8C(Object obj, int i, Object obj2) {
        super(2);
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
    }
}
