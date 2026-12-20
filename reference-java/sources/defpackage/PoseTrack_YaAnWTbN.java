package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_YaAnWTbN implements GDlMcAC {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_YaAnWTbN(IIKfq5vsI iIKfq5vsI, FI1P6x fI1P6x) {
        this.ADIKda = 7;
        this.AAWjF6fH = iIKfq5vsI;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((knpFlr2) obj4).invoke((Throwable) obj);
                return rHta768t;
            case 1:
                P4hquGJ p4hquGJ = (P4hquGJ) obj4;
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                if (!booleanValue) {
                    intValue = p4hquGJ.YjE2wtb2.ETXmI(intValue);
                }
                if (!booleanValue) {
                    intValue2 = p4hquGJ.YjE2wtb2.ETXmI(intValue2);
                }
                if (p4hquGJ.wG8XtF) {
                    long j = p4hquGJ.nccOKIk2y.whjgU;
                    int i2 = daAp3zg.ezDzCv6;
                    if (intValue != ((int) (j >> 32)) || intValue2 != ((int) (j & 4294967295L))) {
                        int min = Math.min(intValue, intValue2);
                        g6ImBxL5 g6imbxl5 = g6ImBxL5.ADIKda;
                        if (min >= 0 && Math.max(intValue, intValue2) <= p4hquGJ.nccOKIk2y.f6rOkeW.AAWjF6fH.length()) {
                            if (booleanValue || intValue == intValue2) {
                                FfwSpBk ffwSpBk = p4hquGJ.wDcZsq;
                                ffwSpBk.rj2oTU(false);
                                ffwSpBk.K9OlLG(g6imbxl5);
                            } else {
                                p4hquGJ.wDcZsq.pCMOplmOO(true);
                            }
                            p4hquGJ.efpUr.v1apS.invoke(new TYxuuP(p4hquGJ.nccOKIk2y.f6rOkeW, PoseTrack_ATPsxy9L.HFMOOd6dn(intValue, intValue2), (daAp3zg) null));
                            return Boolean.valueOf(r9);
                        }
                        FfwSpBk ffwSpBk2 = p4hquGJ.wDcZsq;
                        ffwSpBk2.rj2oTU(false);
                        ffwSpBk2.K9OlLG(g6imbxl5);
                    }
                }
                r9 = false;
                return Boolean.valueOf(r9);
            case 2:
                ((dLG4I) obj4).invoke(new GXIrryl0(((NwW454) obj2).ezDzCv6));
                return rHta768t;
            case 3:
                String str = (String) obj4;
                ZWIqQ zWIqQ = (ZWIqQ) obj;
                zWIqQ.getClass();
                ((OeH2scV0n) obj2).getClass();
                ((dLG4I) obj3).getClass();
                str.getClass();
                zWIqQ.f6rOkeW();
                if (!zWIqQ.AAWjF6fH()) {
                    List list = zWIqQ.whjgU.f6rOkeW;
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) it.next()).f6rOkeW, str)) {
                                if (!str.equals(zWIqQ.qLct9R1Ik)) {
                                    zWIqQ.qLct9R1Ik = str;
                                    zWIqQ.wZgCypW = true;
                                    zWIqQ.K9OlLG++;
                                }
                                return rHta768t;
                            }
                        }
                    }
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            case 4:
                ((Integer) obj).getClass();
                ((Integer) obj2).getClass();
                kyNQXH7st kynqxh7st = (kyNQXH7st) obj3;
                kynqxh7st.getClass();
                return Boolean.valueOf(((Set) obj4).contains(kynqxh7st.f6rOkeW));
            case 5:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                dLG4I dlg4i = (dLG4I) obj3;
                str2.getClass();
                str3.getClass();
                dlg4i.getClass();
                Timeline_G5BExk.NypfFTf((DataModel_ku1nCC8J) obj4, str2, str3, dlg4i);
                return rHta768t;
            case 6:
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) obj4;
                return Integer.valueOf(jSgGb7.l844Z.pCMOplmOO(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue() ? (int[]) jSgGb7.UgSSdblux.LjzdkTaiR.getValue() : null, "dof"));
            case 7:
                IIKfq5vsI iIKfq5vsI = (IIKfq5vsI) obj4;
                IIKfq5vsI.ADIKda.set(iIKfq5vsI, null);
                iIKfq5vsI.pCMOplmOO(null);
                return rHta768t;
            case 8:
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                ((Integer) obj3).getClass();
                ((TLID7F) obj).getClass();
                xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), TimelineKeyframeEngine.ezDzCv6, PoseTrack_O0iJc.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, qLct9R1Ik);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                hZG6iE9.invoke(a9wpCYS, 0);
                a9wpCYS.VqSO4Lt(true);
                return rHta768t;
            case 9:
                R33OqMyX r33OqMyX = (R33OqMyX) obj4;
                deoSURiQh deosuriqh = (deoSURiQh) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                deosuriqh.getClass();
                int i3 = 4;
                if ((intValue3 & 6) == 0) {
                    intValue3 |= a9wpCYS2.HFMOOd6dn(deosuriqh) ? 4 : 2;
                }
                if (a9wpCYS2.EdgpIq(intValue3 & 1, (intValue3 & 19) != 18)) {
                    int ezDzCv6 = r33OqMyX.ezDzCv6();
                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(r33OqMyX);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new oNGiYA(r33OqMyX, i3);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    ModelVideoImportPipeline.O6GpiiET(deosuriqh, ezDzCv6, (dLG4I) NypfFTf, a9wpCYS2, intValue3 & 14);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return rHta768t;
            case 10:
                ((ezU3TdT) obj4).whjgU();
                return rHta768t;
            case 11:
                jQluvKfRB jqluvkfrb = (jQluvKfRB) obj4;
                FcxfHPJn fcxfHPJn = (FcxfHPJn) obj;
                uOT3x3828 efpUr = ((udNi3OR) obj2).efpUr(((uj7tU9) obj3).f6rOkeW);
                int tbvUv = zoc2E.whjgU(Float.NaN, Float.NaN) ? jqluvkfrb.yzolvGg == m2OfPOg7.ADIKda ? efpUr.ADIKda / 2 : efpUr.AAWjF6fH / 2 : fcxfHPJn.tbvUv(Float.NaN);
                int i4 = efpUr.ADIKda;
                int i5 = efpUr.AAWjF6fH;
                Map singletonMap = Collections.singletonMap(PoseTrack_jBGSIfX.UgSSdblux, Integer.valueOf(tbvUv));
                singletonMap.getClass();
                return fcxfHPJn.Kw4VCW3(i4, i5, singletonMap, new KkLmx(efpUr, 6));
            case 12:
                FcxfHPJn fcxfHPJn2 = (FcxfHPJn) obj;
                udNi3OR udni3or = (udNi3OR) obj2;
                uj7tU9 uj7tu9 = (uj7tU9) obj3;
                float f = ((zoc2E) ((OeH2scV0n) obj4).f6rOkeW()).ADIKda;
                uOT3x3828 efpUr2 = udni3or.efpUr(uj7tU9.f6rOkeW(uj7tu9.f6rOkeW, 0, 0, WbezOwy.UgSSdblux(zoc2E.whjgU(f, Float.NaN) ? 0 : fcxfHPJn2.tbvUv(f), uj7tu9.f6rOkeW), 0, 11));
                return fcxfHPJn2.Kw4VCW3(efpUr2.ADIKda, efpUr2.AAWjF6fH, lQieKsISC, new KkLmx(efpUr2, 8));
            default:
                uj7tU9 uj7tu92 = (uj7tU9) obj3;
                long j2 = ((LIdt9T) obj4).UgSSdblux;
                long j3 = uj7tu92.f6rOkeW;
                int AAWjF6fH = uj7tU9.AAWjF6fH(j3);
                long j4 = uj7tu92.f6rOkeW;
                uOT3x3828 efpUr3 = ((udNi3OR) obj2).efpUr(uj7tU9.f6rOkeW(j3, EffectDef_p54LN8d.Nz1TwXGk((int) (j2 >> 32), AAWjF6fH, uj7tU9.pCMOplmOO(j4)), 0, EffectDef_p54LN8d.Nz1TwXGk((int) (4294967295L & j2), uj7tU9.ADIKda(j4), uj7tU9.HFMOOd6dn(j4)), 0, 10));
                return ((FcxfHPJn) obj).Kw4VCW3(efpUr3.ADIKda, efpUr3.AAWjF6fH, lQieKsISC, new KkLmx(efpUr3, 9));
        }
    }

    public /* synthetic */ PoseTrack_YaAnWTbN(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }
}
