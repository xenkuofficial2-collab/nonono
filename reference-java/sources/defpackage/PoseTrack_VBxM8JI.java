package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_VBxM8JI implements GDlMcAC {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ PoseTrack_VBxM8JI(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x04ba, code lost:
    
        if (r5 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x04fb, code lost:
    
        r13 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x04f9, code lost:
    
        if (r2 == 2) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [PoseTrack_I5TUgJER] */
    /* JADX WARN: Type inference failed for: r0v65, types: [PoseTrack_I5TUgJER] */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v38, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.Object, sS1g7B] */
    /* JADX WARN: Type inference failed for: r6v22 */
    @Override // defpackage.GDlMcAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        PoseTrack_A9wpCYS a9wpCYS;
        Typeface typeface;
        int i = this.ADIKda;
        int i2 = 3;
        ss1 ss1Var = FIgRr.f6rOkeW;
        float f = TimelineKeyframeEngine.ezDzCv6;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.QVd7WzeM;
        Object obj5 = this.AAWjF6fH;
        ?? r2 = 0;
        switch (i) {
            case 0:
                XOLfdO xOLfdO = (XOLfdO) obj5;
                y7TgmE y7tgme = (y7TgmE) obj4;
                NwW454 nwW454 = (NwW454) obj;
                NwW454 nwW4542 = (NwW454) obj2;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj3;
                xOLfdO.rDKpR1 = 0L;
                if (((Boolean) xOLfdO.nccOKIk2y.invoke(nwW454)).booleanValue()) {
                    if (!xOLfdO.JDp16) {
                        if (xOLfdO.YjE2wtb2 == null) {
                            xOLfdO.YjE2wtb2 = EffectDef_kpF3wsvz.whjgU(Integer.MAX_VALUE, 6, null);
                        }
                        xOLfdO.JDp16 = true;
                        EffectDef_kpF3wsvz.udFZ2CUi(xOLfdO.Wfzx5PyIL(), null, null, new cHE35Yq3(xOLfdO, null), 3);
                    }
                    PoseTrack_ATPsxy9L.AAWjF6fH(y7tgme, nwW454, 0L);
                    long HFMOOd6dn = GXIrryl0.HFMOOd6dn(nwW4542.ezDzCv6, gXIrryl0.f6rOkeW);
                    aUIWPV auiwpv = xOLfdO.YjE2wtb2;
                    if (auiwpv != null) {
                        auiwpv.qLct9R1Ik(new NGvk07L(HFMOOd6dn));
                        break;
                    }
                }
                break;
            case 1:
                FPKWETiy fPKWETiy = (FPKWETiy) obj5;
                jpJVk jpjvk = (jpJVk) obj4;
                ZVGjb zVGjb = (ZVGjb) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                zVGjb.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS2.HFMOOd6dn(zVGjb) ? 4 : 2;
                }
                if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    a9wpCYS2.rinpGNjq6(1992186143);
                    d24Zke ul9uLJUM = s8sQG1.ul9uLJUM(jpjvk);
                    boolean ADIKda = a9wpCYS2.ADIKda(jpjvk) | a9wpCYS2.ADIKda(fPKWETiy);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf == ss1Var) {
                        NypfFTf = new MediaCodec_HyCS97(jpjvk, 9, fPKWETiy);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    EffectDef_gcCRFU.QVd7WzeM(ul9uLJUM, (dLG4I) NypfFTf, MediaCodec_X5PRUel.LyrUgTu(zVGjb.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.QVd7WzeM), 6.0f), a9wpCYS2, 0);
                    a9wpCYS2.VqSO4Lt(false);
                    break;
                } else {
                    a9wpCYS2.VIhQS3();
                    break;
                }
            case 2:
                clnTCv2M clntcv2m = (clnTCv2M) obj5;
                ljNPIuUHy ljnpiuuhy = (ljNPIuUHy) obj4;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ecfmv.getClass();
                ecfmv2.getClass();
                List list = ecfmv.ul9uLJUM.nccOKIk2y;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Z0ijdx5D) it.next()).f6rOkeW);
                }
                List list2 = ecfmv2.ul9uLJUM.nccOKIk2y;
                ?? arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Z0ijdx5D) it2.next()).f6rOkeW);
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (r2 < size) {
                    Object obj6 = arrayList2.get(r2);
                    r2++;
                    if (!arrayList.contains((String) obj6)) {
                        arrayList3.add(obj6);
                    }
                }
                String str = (String) BVWVeKmIb.Jtx7w0m(arrayList3);
                if (str != null) {
                    ljnpiuuhy.l844Z.setValue(str);
                }
                if (intValue2 > 0) {
                    break;
                } else {
                    break;
                }
            case 3:
                GDlMcAC gDlMcAC = (GDlMcAC) obj4;
                GXIrryl0 gXIrryl02 = (GXIrryl0) obj;
                Float f2 = (Float) obj2;
                f2.getClass();
                Float f3 = (Float) obj3;
                f3.getClass();
                ruecMNFVo ruecmnfvo = (ruecMNFVo) ((lEQ2Qob) obj5).f6rOkeW.whjgU(gXIrryl02, f2, f3);
                if (!(ruecmnfvo instanceof vPJLtSq) && (r1 = (String) gDlMcAC.whjgU(gXIrryl02, f2, f3)) != null) {
                    break;
                }
                break;
            case 4:
                QUxeB8i qUxeB8i = (QUxeB8i) obj5;
                dLG4I dlg4i = (dLG4I) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((ZVGjb) obj).getClass();
                if (a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 17) != 16)) {
                    Object NypfFTf2 = a9wpCYS3.NypfFTf();
                    if (NypfFTf2 == ss1Var) {
                        NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS3.IlzY9q(NypfFTf2);
                    }
                    bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
                    FillElement fillElement = K1RHrz.ezDzCv6;
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, fillElement);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
                    Object NypfFTf3 = a9wpCYS3.NypfFTf();
                    if (NypfFTf3 == ss1Var) {
                        NypfFTf3 = new EIp4PDjR(bcoboemnl, 0);
                        a9wpCYS3.IlzY9q(NypfFTf3);
                    }
                    EffectDef_ahYTF0COw.v1apS(qUxeB8i, (OeH2scV0n) NypfFTf3, a9wpCYS3, 48);
                    boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
                    Object NypfFTf4 = a9wpCYS3.NypfFTf();
                    if (NypfFTf4 == ss1Var) {
                        NypfFTf4 = new VOBpJf(bcoboemnl, 23);
                        a9wpCYS3.IlzY9q(NypfFTf4);
                    }
                    bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf4, androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(1479352470, new EffectDef_yTfyK(4, qUxeB8i, dlg4i, bcoboemnl), a9wpCYS3), a9wpCYS3, 432, 2040);
                    a9wpCYS3.VqSO4Lt(true);
                    break;
                } else {
                    a9wpCYS3.VIhQS3();
                    break;
                }
                break;
            case 5:
                ?? r0 = (PoseTrack_I5TUgJER) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS4.EdgpIq(intValue4 & 1, (intValue4 & 17) != 16)) {
                    Object NypfFTf5 = a9wpCYS4.NypfFTf();
                    if (NypfFTf5 == ss1Var) {
                        NypfFTf5 = new EIp4PDjR(bcoboemnl2, 1);
                        a9wpCYS4.IlzY9q(NypfFTf5);
                    }
                    r0.whjgU((OeH2scV0n) NypfFTf5, a9wpCYS4, 54);
                    break;
                } else {
                    a9wpCYS4.VIhQS3();
                    break;
                }
            case 6:
                LeA3oG leA3oG = (LeA3oG) obj5;
                HyAptSK hyAptSK = (HyAptSK) obj;
                String str2 = (String) obj2;
                hyAptSK.getClass();
                str2.getClass();
                String str3 = hyAptSK.f6rOkeW;
                leA3oG.getClass();
                str3.getClass();
                leA3oG.ETXmI((String) obj4, str3, new QWMqfsBp(str2, (String) obj3, 0));
                break;
            case 7:
                String str4 = (String) obj5;
                Integer num = (Integer) obj4;
                PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((j1UP3eec) obj).getClass();
                if (a9wpCYS5.EdgpIq(intValue5 & 1, (intValue5 & 17) != 16)) {
                    xxxBs8 AAWjF6fH = K1RHrz.AAWjF6fH(MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 14.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 5), 28.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS5, 48);
                    int hashCode2 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS5.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, AAWjF6fH);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.w1oFEcp8) {
                        a9wpCYS5.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH2);
                    PoseTrack_SOH0xex.whjgU(str4, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 1597824, 0, 262058);
                    if (num != null) {
                        a9wpCYS5.rinpGNjq6(-440130728);
                        PoseTrack_SOH0xex.whjgU("  ·  " + num, null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262122);
                    } else {
                        a9wpCYS5.rinpGNjq6(-464324616);
                    }
                    a9wpCYS5.VqSO4Lt(false);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, new LayoutWeightElement(1.0f, true));
                    a9wpCYS5.rinpGNjq6(-464324616);
                    a9wpCYS5.VqSO4Lt(false);
                    a9wpCYS5.VqSO4Lt(true);
                    break;
                } else {
                    a9wpCYS5.VIhQS3();
                    break;
                }
                break;
            case 8:
                clnTCv2M clntcv2m2 = (clnTCv2M) obj5;
                String str5 = (String) obj4;
                PoseTrack_A9wpCYS a9wpCYS6 = (PoseTrack_A9wpCYS) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((j1UP3eec) obj).getClass();
                if (a9wpCYS6.EdgpIq(intValue6 & 1, (intValue6 & 17) != 16)) {
                    PoseTrack_SOH0xex.whjgU(clntcv2m2.mdb6d(str5), MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 48.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS6, 25008, 0, 261096);
                    break;
                } else {
                    a9wpCYS6.VIhQS3();
                    break;
                }
            case 9:
                clnTCv2M clntcv2m3 = (clnTCv2M) obj5;
                GrZwg grZwg = (GrZwg) obj4;
                PoseTrack_A9wpCYS a9wpCYS7 = (PoseTrack_A9wpCYS) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (a9wpCYS7.EdgpIq(intValue7 & 1, (intValue7 & 17) != 16)) {
                    PoseTrack_SOH0xex.whjgU(clntcv2m3.SELLX(grZwg.ADIKda), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS7, 1597440, 0, 262062);
                    break;
                } else {
                    a9wpCYS7.VIhQS3();
                    break;
                }
            case 10:
                clnTCv2M clntcv2m4 = (clnTCv2M) obj5;
                Xpxkep xpxkep = (Xpxkep) obj4;
                PoseTrack_A9wpCYS a9wpCYS8 = (PoseTrack_A9wpCYS) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (a9wpCYS8.EdgpIq(intValue8 & 1, (intValue8 & 17) != 16)) {
                    PoseTrack_SOH0xex.whjgU(clntcv2m4.WBG7H(), null, xpxkep != null ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS8, 0, 0, 262138);
                    break;
                } else {
                    a9wpCYS8.VIhQS3();
                    break;
                }
            case 11:
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj4;
                ?? r4 = (PoseTrack_A9wpCYS) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (r4.EdgpIq(intValue9 & 1, (intValue9 & 17) != 16)) {
                    for (NEY1uf nEY1uf : (List) bcoboemnl3.getValue()) {
                        boolean Ads_z = nEY1uf.whjgU;
                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-906283628, new aGuXdXFQ5(nEY1uf, r2), r4);
                        boolean HFMOOd6dn2 = r4.HFMOOd6dn(nEY1uf);
                        OeH2scV0n NypfFTf6 = r4.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf6 == ss1Var) {
                            NypfFTf6 = new sS1g7B(nEY1uf, bcoboemnl4, 0);
                            r4.IlzY9q(NypfFTf6);
                        }
                        bXf5na.whjgU(ABtCvv, NypfFTf6, null, null, null, Ads_z, null, null, r4, 6, 476);
                    }
                    break;
                } else {
                    r4.VIhQS3();
                    break;
                }
            case 12:
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) obj5;
                bf7HG bf7hg = (bf7HG) obj4;
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                float floatValue3 = ((Float) obj3).floatValue();
                boolean jFnKp = EffectDef_dw.jFnKp(lZbDahwo4, floatValue);
                if (lZbDahwo4.yzolvGg().l844Z != m2OfPOg7.ADIKda && bf7hg != bf7HG.ADIKda) {
                    jFnKp = !jFnKp;
                }
                int i3 = lZbDahwo4.yzolvGg().whjgU;
                float nccOKIk2y = i3 == 0 ? 0.0f : EffectDef_dw.nccOKIk2y(lZbDahwo4) / i3;
                float f4 = nccOKIk2y - ((int) nccOKIk2y);
                ?? r22 = Math.abs(floatValue) >= lZbDahwo4.VqSO4Lt.JYycKj(400.0f) ? floatValue > TimelineKeyframeEngine.ezDzCv6 ? 1 : 2 : 0;
                if (r22 != 0) {
                    if (r22 != 1) {
                    }
                    f = floatValue3;
                } else if (Math.abs(f4) <= 0.5f) {
                    float abs = Math.abs(nccOKIk2y);
                    RIs4oPKOG rIs4oPKOG = lZbDahwo4.VqSO4Lt;
                    DFY8Tr9 dFY8Tr9 = iP7rfu.f6rOkeW;
                    if (abs < Math.abs(Math.min(rIs4oPKOG.JYycKj(56.0f), lZbDahwo4.wZgCypW() / 2.0f) / lZbDahwo4.wZgCypW())) {
                        f = floatValue3;
                        break;
                    } else {
                        f = floatValue3;
                    }
                }
                break;
            case 13:
                Zz9gPye zz9gPye = (Zz9gPye) obj5;
                clnTCv2M clntcv2m5 = (clnTCv2M) obj4;
                PoseTrack_A9wpCYS a9wpCYS9 = (PoseTrack_A9wpCYS) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (a9wpCYS9.EdgpIq(intValue10 & 1, (intValue10 & 17) != 16)) {
                    Integer num2 = zz9gPye.HFMOOd6dn;
                    PoseTrack_SOH0xex.whjgU(num2 != null ? clntcv2m5.Ud7FOmK(num2.intValue()) : clntcv2m5.LukGpD(), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS9, 1597440, 0, 262062);
                    break;
                } else {
                    a9wpCYS9.VIhQS3();
                    break;
                }
            case 14:
                clnTCv2M clntcv2m6 = (clnTCv2M) obj5;
                de0C1i de0c1i = (de0C1i) obj4;
                PoseTrack_A9wpCYS a9wpCYS10 = (PoseTrack_A9wpCYS) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (a9wpCYS10.EdgpIq(intValue11 & 1, (intValue11 & 17) != 16)) {
                    PoseTrack_SOH0xex.whjgU(EffectDef_mkhcLAB.u7AVZt5(de0c1i) ? clntcv2m6.oGuQ1vz() : clntcv2m6.x54gS(), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS10, 1597440, 0, 262062);
                    break;
                } else {
                    a9wpCYS10.VIhQS3();
                    break;
                }
            case 15:
                List list3 = (List) obj5;
                de0C1i de0c1i2 = (de0C1i) obj4;
                PoseTrack_A9wpCYS a9wpCYS11 = (PoseTrack_A9wpCYS) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((PoseTrack_vP85tRaL) obj).getClass();
                if (a9wpCYS11.EdgpIq(intValue12 & 1, (intValue12 & 17) != 16)) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        PoseTrack_SOH0xex.whjgU((String) it3.next(), MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.K9OlLG, kw71SC.whjgU(6.0f)), 8.0f, 4.0f), EffectDef_mkhcLAB.u7AVZt5(de0c1i2) ? XcKdE5p6S.BeCsUfuE : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS11, 24576, 0, 262120);
                    }
                    break;
                } else {
                    a9wpCYS11.VIhQS3();
                    break;
                }
            case 16:
                ?? r02 = (PoseTrack_I5TUgJER) obj5;
                HyAptSK hyAptSK2 = (HyAptSK) obj4;
                PoseTrack_A9wpCYS a9wpCYS12 = (PoseTrack_A9wpCYS) obj2;
                ((Integer) obj3).getClass();
                ((TLID7F) obj).getClass();
                xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                int hashCode3 = Long.hashCode(a9wpCYS12.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS12.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS12, qLct9R1Ik);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                a9wpCYS12.WfEYtijf();
                if (a9wpCYS12.w1oFEcp8) {
                    a9wpCYS12.ETXmI(kJ6awnFR53);
                } else {
                    a9wpCYS12.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS12, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS12, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS12.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS12.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS12, hashCode3, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS12, aeKBw8qF.ul9uLJUM, hnbcH3);
                r02.whjgU(hyAptSK2, a9wpCYS12, 0);
                a9wpCYS12.VqSO4Lt(true);
                break;
            case 17:
                String str6 = (String) obj5;
                PoseTrack_I5TUgJER i5TUgJER = (PoseTrack_I5TUgJER) obj4;
                PoseTrack_A9wpCYS a9wpCYS13 = (PoseTrack_A9wpCYS) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS13.EdgpIq(intValue13 & 1, (intValue13 & 17) != 16)) {
                    xxxBs8 VqSO4Lt = MediaCodec_X5PRUel.VqSO4Lt(PoseTrack_fr1.yzolvGg(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS13), true), 16.0f, 6.0f, 16.0f, 20.0f);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i2, r2)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS13, 6);
                    int hashCode4 = Long.hashCode(a9wpCYS13.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS13.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS13, VqSO4Lt);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                    a9wpCYS13.WfEYtijf();
                    if (a9wpCYS13.w1oFEcp8) {
                        a9wpCYS13.ETXmI(kJ6awnFR54);
                    } else {
                        a9wpCYS13.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS13, aeKBw8qF.UgSSdblux, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS13, aeKBw8qF.l844Z, yzolvGg4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS13.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS13.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS13, hashCode4, b4nhmkOZi4);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS13, aeKBw8qF.ul9uLJUM, hnbcH4);
                    AudioDecodeAAC_Merged.pCMOplmOO(str6, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS13, 28032, 994);
                    lwH0w.O6GpiiET(0, i5TUgJER, a9wpCYS13, true);
                    break;
                } else {
                    a9wpCYS13.VIhQS3();
                    break;
                }
            case 18:
                String str7 = (String) obj5;
                String str8 = (String) obj4;
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS14 = (PoseTrack_A9wpCYS) obj2;
                int intValue14 = ((Integer) obj3).intValue();
                hZG6iE9.getClass();
                if ((intValue14 & 6) == 0) {
                    intValue14 |= a9wpCYS14.ADIKda(hZG6iE9) ? 4 : 2;
                }
                if (a9wpCYS14.EdgpIq(intValue14 & 1, (intValue14 & 19) != 18)) {
                    xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 40.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.LyrUgTu, false);
                    int hashCode5 = Long.hashCode(a9wpCYS14.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS14.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS14, K9OlLG);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR55 = aeKBw8qF.whjgU;
                    a9wpCYS14.WfEYtijf();
                    if (a9wpCYS14.w1oFEcp8) {
                        a9wpCYS14.ETXmI(kJ6awnFR55);
                    } else {
                        a9wpCYS14.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS14, aeKBw8qF.UgSSdblux, ul9uLJUM4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS14, aeKBw8qF.l844Z, yzolvGg5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS14.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS14.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS14, hashCode5, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS14, aeKBw8qF.ul9uLJUM, hnbcH5);
                    if (str7.length() == 0) {
                        a9wpCYS14.rinpGNjq6(-512514686);
                        PoseTrack_SOH0xex.whjgU(str8, null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS14, 24960, 0, 262122);
                        a9wpCYS = a9wpCYS14;
                    } else {
                        a9wpCYS = a9wpCYS14;
                        a9wpCYS.rinpGNjq6(1281749051);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    v9PYFr2V.O6GpiiET(intValue14 & 14, hZG6iE9, a9wpCYS, true);
                    break;
                } else {
                    a9wpCYS14.VIhQS3();
                    break;
                }
                break;
            case 19:
                Spannable spannable = (Spannable) obj5;
                Fgl18Jj fgl18Jj = (Fgl18Jj) obj4;
                lgwbZ1J lgwbz1j = (lgwbZ1J) obj;
                int intValue15 = ((Integer) obj2).intValue();
                int intValue16 = ((Integer) obj3).intValue();
                lCFmWy0v lcfmwy0v = lgwbz1j.UgSSdblux;
                ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                if (zSYDwg6 == null) {
                    zSYDwg6 = ZSYDwg6.yzolvGg;
                }
                guTeYB guteyb = lgwbz1j.ul9uLJUM;
                int i4 = guteyb != null ? guteyb.f6rOkeW : 0;
                WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
                int i5 = wBBd5wyS != null ? wBBd5wyS.f6rOkeW : 65535;
                tfQrfllm9 tfqrfllm9 = (tfQrfllm9) fgl18Jj.AAWjF6fH;
                QgHYEH whjgU = ((YrPbMf) tfqrfllm9.yzolvGg).whjgU(lcfmwy0v, zSYDwg6, i4, i5);
                if (whjgU instanceof dJL20v) {
                    Object obj7 = ((dJL20v) whjgU).ADIKda;
                    obj7.getClass();
                    typeface = (Typeface) obj7;
                } else {
                    GLRender_lv1 lv1Var = new GLRender_lv1(whjgU, tfqrfllm9.qLct9R1Ik);
                    tfqrfllm9.qLct9R1Ik = lv1Var;
                    Object obj8 = lv1Var.ETXmI;
                    obj8.getClass();
                    typeface = (Typeface) obj8;
                }
                spannable.setSpan(new G6XPct(1, typeface), intValue15, intValue16, 33);
                break;
            default:
                AdiWBdA adiWBdA = (AdiWBdA) obj5;
                final int intValue17 = ((Integer) obj).intValue();
                final float floatValue4 = ((Float) obj2).floatValue();
                final float floatValue5 = ((Float) obj3).floatValue();
                String str9 = ((wrznDVW) obj4).f6rOkeW;
                str9.getClass();
                if (floatValue4 != TimelineKeyframeEngine.ezDzCv6 || floatValue5 != TimelineKeyframeEngine.ezDzCv6) {
                    adiWBdA.ezDzCv6(str9, false, new dLG4I() { // from class: VFqAaszLB
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj9) {
                            sV0X9q sv0x9q = (sV0X9q) obj9;
                            sv0x9q.getClass();
                            int i6 = intValue17;
                            if (i6 >= 0) {
                                int i7 = sv0x9q.whjgU;
                                int Ads_i8 = sv0x9q.ezDzCv6;
                                if (i6 < (Ads_i8 + 1) * (i7 + 1)) {
                                    List list4 = sv0x9q.ADIKda;
                                    list4.getClass();
                                    int UI_i9 = (Ads_i8 + 1) * (i7 + 1) * 2;
                                    if (list4.size() != UI_i9) {
                                        if (list4.size() > UI_i9) {
                                            list4 = BVWVeKmIb.tDwmhV29(list4, UI_i9);
                                        } else {
                                            int size2 = UI_i9 - list4.size();
                                            ArrayList arrayList4 = new ArrayList(size2);
                                            for (int i10 = 0; i10 < size2; i10++) {
                                                arrayList4.add(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                                            }
                                            list4 = BVWVeKmIb.UwABhz(arrayList4, list4);
                                        }
                                    }
                                    ArrayList arrayList5 = new ArrayList(list4);
                                    int i11 = i6 * 2;
                                    arrayList5.set(i11, Float.valueOf(((Number) arrayList5.get(i11)).floatValue() + floatValue4));
                                    int i12 = i11 + 1;
                                    arrayList5.set(i12, Float.valueOf(((Number) arrayList5.get(i12)).floatValue() + floatValue5));
                                    return sV0X9q.f6rOkeW(sv0x9q, false, 0, 0, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList5, 255);
                                }
                            }
                            return sv0x9q;
                        }
                    });
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
