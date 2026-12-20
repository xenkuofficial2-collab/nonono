package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.PickWhipManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_o4Evb implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ PoseTrack_o4Evb(Timeline_vJWZdu vjwzdu, String str, dLG4I dlg4i, GDlMcAC gDlMcAC, OeH2scV0n oeH2scV0n, int i) {
        this.ADIKda = 15;
        this.QVd7WzeM = vjwzdu;
        this.ETXmI = str;
        this.AAWjF6fH = dlg4i;
        this.LyrUgTu = gDlMcAC;
        this.yzolvGg = oeH2scV0n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0201, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r1.NypfFTf(), java.lang.Integer.valueOf(r11)) == false) goto L59;
     */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        mRYsLmT mryslmt;
        int JYycKj;
        int Nz1TwXGk;
        dLG4I dlg4i;
        clnTCv2M clntcv2m;
        dLG4I dlg4i2;
        xxxBs8 ul9uLJUM;
        RHta768t rHta768t;
        TYxuuP tYxuuP;
        OeH2scV0n oeH2scV0n;
        int i = this.ADIKda;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        Object obj3 = FIgRr.f6rOkeW;
        int i2 = 2;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.AAWjF6fH;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_gFtJR2g0.HFMOOd6dn((jpJVk) obj8, (dLG4I) obj6, (Float) obj7, (xxxBs8) obj5, (GDlMcAC) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(24577));
                break;
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_gcCRFU.ul9uLJUM((List) obj8, (F8Zhz) obj7, (dLG4I) obj6, (String) obj5, (clnTCv2M) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(385));
                break;
            case 2:
                boolean Ads_z = false;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj8;
                umLoksz umloksz = (umLoksz) obj6;
                Context context = (Context) obj7;
                ChBnp chBnp = (ChBnp) obj5;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    Ads_z = true;
                }
                if (!a9wpCYS.EdgpIq(intValue & 1, Ads_z)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    String HlWaGV = clntcv2m2.HlWaGV();
                    boolean ADIKda = a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(chBnp);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf == obj3) {
                        Object l9nrq9 = new UI_l9NrQ9(umloksz, bcoboemnl, context, chBnp, 8);
                        a9wpCYS.IlzY9q(l9nrq9);
                        NypfFTf = l9nrq9;
                    }
                    Timeline_L4D3H2.f6rOkeW(HlWaGV, (OeH2scV0n) NypfFTf, false, null, false, a9wpCYS, 0, 28);
                    break;
                }
            case 3:
                boolean z2 = false;
                clnTCv2M clntcv2m3 = (clnTCv2M) obj8;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj7;
                dLG4I dlg4i3 = (dLG4I) obj6;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj5;
                tVNqZI tvnqzi = (tVNqZI) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z2 = true;
                }
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, z2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    String gYzyDbw = clntcv2m3.gYzyDbw();
                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl2) | a9wpCYS2.HFMOOd6dn(dlg4i3) | a9wpCYS2.ADIKda(ecfmv) | a9wpCYS2.HFMOOd6dn(tvnqzi);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn || NypfFTf2 == obj3) {
                        Object l9nrq92 = new UI_l9NrQ9(dlg4i3, ecfmv, tvnqzi, bcoboemnl2, 9);
                        a9wpCYS2.IlzY9q(l9nrq92);
                        NypfFTf2 = l9nrq92;
                    }
                    Timeline_L4D3H2.f6rOkeW(gYzyDbw, (OeH2scV0n) NypfFTf2, false, null, false, a9wpCYS2, 0, 28);
                    break;
                }
            case 4:
                ((Integer) obj2).getClass();
                EffectDef_ahYTF0COw.O6GpiiET((OeH2scV0n) obj8, (dLG4I) obj6, (OeH2scV0n) obj7, (OeH2scV0n) obj4, (xxxBs8) obj5, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(3073));
                break;
            case 5:
                List list = (List) obj8;
                List list2 = (List) obj7;
                dLG4I dlg4i4 = (dLG4I) obj6;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj5;
                clnTCv2M clntcv2m4 = (clnTCv2M) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx1);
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
                    if (NypfFTf3 == obj3) {
                        NypfFTf3 = new EIp4PDjR(bcoboemnl3, 6);
                        a9wpCYS3.IlzY9q(NypfFTf3);
                    }
                    EffectDef_ts0.ADIKda((OeH2scV0n) NypfFTf3, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(1638332538, new PoseTrack_IBowIUW(clntcv2m4, 14, list2), a9wpCYS3), a9wpCYS3, 1572870, 62);
                    boolean booleanValue = ((Boolean) bcoboemnl3.getValue()).booleanValue();
                    Object NypfFTf4 = a9wpCYS3.NypfFTf();
                    if (NypfFTf4 == obj3) {
                        NypfFTf4 = new EIp4PDjR(bcoboemnl3, 7);
                        a9wpCYS3.IlzY9q(NypfFTf4);
                    }
                    EffectDef_b22.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf4, list, list2, dlg4i4, a9wpCYS3, 48);
                    a9wpCYS3.VqSO4Lt(true);
                    break;
                }
                break;
            case 6:
                List list3 = (List) obj8;
                String str = (String) obj7;
                dLG4I dlg4i5 = (dLG4I) obj6;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj5;
                clnTCv2M clntcv2m5 = (clnTCv2M) obj4;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (!a9wpCYS4.EdgpIq(intValue4 & 1, (intValue4 & 3) != 2)) {
                    a9wpCYS4.VIhQS3();
                    break;
                } else {
                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx1);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS4.WfEYtijf();
                    if (a9wpCYS4.w1oFEcp8) {
                        a9wpCYS4.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS4.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.ul9uLJUM, hnbcH2);
                    if (a9wpCYS4.NypfFTf() == obj3) {
                        a9wpCYS4.IlzY9q(new EIp4PDjR(bcoboemnl4, 2));
                    }
                    EffectDef_ts0.ADIKda(PickWhipManager.getToggleClickAction(), PickWhipManager.decorateTopBarParentToggleModifier(null), false, null, null, EffectDef_ahYTF0COw.ABtCvv(1693849467, new wKxem9x9L(clntcv2m5, str, 1), a9wpCYS4), a9wpCYS4, 1572870, 60);
                    boolean booleanValue2 = ((Boolean) bcoboemnl4.getValue()).booleanValue();
                    Object NypfFTf5 = a9wpCYS4.NypfFTf();
                    if (NypfFTf5 == obj3) {
                        NypfFTf5 = new EIp4PDjR(bcoboemnl4, 3);
                        a9wpCYS4.IlzY9q(NypfFTf5);
                    }
                    Timeline_xc1.ul9uLJUM(booleanValue2, (OeH2scV0n) NypfFTf5, list3, str, dlg4i5, null, a9wpCYS4, 48, 32);
                    a9wpCYS4.VqSO4Lt(true);
                    break;
                }
            case 7:
                String str2 = (String) obj;
                long longValue = ((Long) obj2).longValue();
                str2.getClass();
                break;
            case 8:
                r6tv99dhV r6tv99dhv = (r6tv99dhV) obj8;
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) obj6;
                kAN64NTt kan64ntt = (kAN64NTt) obj7;
                de0C1i de0c1i = (de0C1i) obj4;
                String str3 = (String) obj;
                long longValue2 = ((Long) obj2).longValue();
                str3.getClass();
                List list4 = (List) ((Map) ((de0C1i) obj5).getValue()).get(str3);
                if (list4 == null) {
                    list4 = iSrlW8ZYG.ADIKda;
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                EffectDef_wUzRf.ADIKda((MMkv7) obj8, (byte[]) obj7, (String) obj5, (OeH2scV0n) obj4, (dLG4I) obj6, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(3073));
                break;
            case 10:
                clnTCv2M clntcv2m6 = (clnTCv2M) obj8;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj6;
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) obj7;
                de0C1i de0c1i2 = (de0C1i) obj5;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (!a9wpCYS5.EdgpIq(intValue5 & 1, (intValue5 & 3) != 2)) {
                    a9wpCYS5.VIhQS3();
                    break;
                } else {
                    PoseTrack_Ir5T3y1.f6rOkeW(EffectDef_ahYTF0COw.ABtCvv(857108361, new EffectDef_ZiYWu(23, clntcv2m6), a9wpCYS5), null, EffectDef_ahYTF0COw.ABtCvv(980390027, new CxhWm2f8(oeH2scV0n2, clntcv2m6, 12, (byte) 0), a9wpCYS5), EffectDef_ahYTF0COw.ABtCvv(-2000113484, new PoseTrack_DVVBRCex(oeH2scV0n3, de0c1i2, bcoboemnl5, clntcv2m6), a9wpCYS5), TimelineKeyframeEngine.ezDzCv6, null, EffectDef_naDfNLY.HFMOOd6dn(XcKdE5p6S.QVd7WzeM, XcKdE5p6S.IexGxNR, XcKdE5p6S.LjzdkTaiR, a9wpCYS5, 18), a9wpCYS5, 3462, 178);
                    break;
                }
            case 11:
                int[] iArr = (int[]) obj8;
                epRcyLS eprcyls = (epRcyLS) obj6;
                float[] fArr = (float[]) obj7;
                OEaAD oEaAD = (OEaAD) obj5;
                OEaAD oEaAD2 = (OEaAD) obj4;
                int intValue6 = ((Integer) obj).intValue();
                double doubleValue = ((Double) obj2).doubleValue();
                int i3 = intValue6 * 3;
                int i4 = iArr[i3];
                int i5 = iArr[i3 + 1];
                int i6 = iArr[i3 + 2];
                int i7 = i4 * 2;
                GXIrryl0 whjgU = eprcyls.whjgU(fArr[i7], fArr[i7 + 1]);
                if (whjgU != null) {
                    long j = whjgU.f6rOkeW;
                    int Ads_i8 = i5 * 2;
                    GXIrryl0 whjgU2 = eprcyls.whjgU(fArr[Ads_i8], fArr[Ads_i8 + 1]);
                    if (whjgU2 != null) {
                        long j2 = whjgU2.f6rOkeW;
                        int UI_i9 = i6 * 2;
                        GXIrryl0 whjgU3 = eprcyls.whjgU(fArr[UI_i9], fArr[UI_i9 + 1]);
                        if (whjgU3 != null) {
                            long j3 = whjgU3.f6rOkeW;
                            if (doubleValue < 0.5d) {
                                oEaAD = oEaAD2;
                            }
                            oEaAD.AAWjF6fH(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                            oEaAD.ADIKda(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
                            oEaAD.ADIKda(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
                            oEaAD.UgSSdblux();
                            break;
                        }
                    }
                }
                break;
            case 12:
                hykPaUvU hykpauvu = (hykPaUvU) obj8;
                Timeline_DK9QFO dk9qfo2 = (Timeline_DK9QFO) obj6;
                o06gP4v o06gp4v = (o06gP4v) obj7;
                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) obj5;
                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) obj4;
                wrznDVW wrzndvw = (wrznDVW) obj;
                long longValue3 = ((Long) obj2).longValue();
                wrzndvw.getClass();
                ib3rYY ib3ryy = wrzndvw.K9OlLG;
                if (ib3ryy != null) {
                    String str4 = wrzndvw.f6rOkeW;
                    List list5 = ib3ryy.pCMOplmOO;
                    if (list5 == null || !list5.isEmpty()) {
                        Iterator it = list5.iterator();
                        while (it.hasNext()) {
                            if (((u6rhnCywH) it.next()).AAWjF6fH != null) {
                                mryslmt = (mRYsLmT) oeH2scV0n4.f6rOkeW();
                                FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
                                break;
                            }
                        }
                    }
                    mryslmt = null;
                    FibivntCh fibivntCh2 = wrzndvw.qLct9R1Ik;
                }
                break;
            case 13:
                List list6 = (List) obj8;
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj6;
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) obj7;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj4;
                NwW454 nwW454 = (NwW454) obj;
                nwW454.getClass();
                nwW454.f6rOkeW();
                j7erpf.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) obj2).f6rOkeW & 4294967295L)) + j7erpf.HFMOOd6dn());
                float HFMOOd6dn2 = ((DataModel_j7erPF) obj5).HFMOOd6dn();
                int HFMOOd6dn3 = rdgezzxe.HFMOOd6dn();
                if (HFMOOd6dn2 > TimelineKeyframeEngine.ezDzCv6 && HFMOOd6dn3 >= 0 && (JYycKj = ModelVideoImportPipeline.JYycKj(j7erpf.HFMOOd6dn() / HFMOOd6dn2)) != 0 && (Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(JYycKj + HFMOOd6dn3, 0, oq9Xze3p.NypfFTf(list6))) != HFMOOd6dn3) {
                    hZG6iE9.invoke(Integer.valueOf(HFMOOd6dn3), Integer.valueOf(Nz1TwXGk));
                    j7erpf.ADIKda(j7erpf.HFMOOd6dn() - ((Nz1TwXGk - HFMOOd6dn3) * HFMOOd6dn2));
                    rdgezzxe.ADIKda(Nz1TwXGk);
                    break;
                }
                break;
            case 14:
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj8;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj6;
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) obj7;
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) obj5;
                AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) obj4;
                float floatValue = ((Float) obj).floatValue();
                Boolean bool = (Boolean) obj2;
                boolean booleanValue3 = bool.booleanValue();
                int i10 = (int) (100.0f * floatValue);
                if (i10 != xfipftt.ADIKda || !bool.equals(eyVXRY.ADIKda)) {
                    xfipftt.ADIKda = i10;
                    eyVXRY.ADIKda = bool;
                    EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) vfGLH9F.QVd7WzeM, null, null, new EzvnYxg(yu0bm, rzxh6a5, floatValue, booleanValue3, null), 3);
                    break;
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                EffectDef_bapWYK.whjgU((Timeline_vJWZdu) obj8, (String) obj7, (dLG4I) obj6, (GDlMcAC) obj4, (OeH2scV0n) obj5, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(24577));
                break;
            case 16:
                ((Integer) obj2).getClass();
                EffectDef_SzY3wFc.ADIKda((String) obj8, (String) obj6, (xxxBs8) obj5, (OeH2scV0n) obj7, (PoseTrack_I5TUgJER) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(24577));
                break;
            case 17:
                String str5 = (String) obj8;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj7;
                dLG4I dlg4i6 = (dLG4I) obj6;
                clnTCv2M clntcv2m7 = (clnTCv2M) obj5;
                dLG4I dlg4i7 = (dLG4I) obj4;
                PoseTrack_A9wpCYS a9wpCYS6 = (PoseTrack_A9wpCYS) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (!a9wpCYS6.EdgpIq(intValue7 & 1, (intValue7 & 3) != 2)) {
                    a9wpCYS6.VIhQS3();
                    break;
                } else {
                    Object NypfFTf6 = a9wpCYS6.NypfFTf();
                    if (NypfFTf6 == obj3) {
                        NypfFTf6 = new DhbmbeV();
                        a9wpCYS6.IlzY9q(NypfFTf6);
                    }
                    DhbmbeV dhbmbeV = (DhbmbeV) NypfFTf6;
                    Object obj9 = (U9XepNgT) a9wpCYS6.QVd7WzeM(RyRPy.K9OlLG);
                    Object NypfFTf7 = a9wpCYS6.NypfFTf();
                    if (NypfFTf7 == obj3) {
                        dlg4i = dlg4i7;
                        clntcv2m = clntcv2m7;
                        NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(0, str5.length()), str5));
                        a9wpCYS6.IlzY9q(NypfFTf7);
                    } else {
                        dlg4i = dlg4i7;
                        clntcv2m = clntcv2m7;
                    }
                    bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf7;
                    if (EffectDef_kpF3wsvz.efpUr(((TYxuuP) bcoboemnl7.getValue()).f6rOkeW.AAWjF6fH, str5)) {
                        dlg4i2 = dlg4i6;
                    } else {
                        TYxuuP tYxuuP2 = (TYxuuP) bcoboemnl7.getValue();
                        int length = str5.length();
                        dlg4i2 = dlg4i6;
                        bcoboemnl7.setValue(TYxuuP.whjgU(tYxuuP2, str5, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length), 4));
                    }
                    boolean HFMOOd6dn4 = a9wpCYS6.HFMOOd6dn(obj9);
                    Object NypfFTf8 = a9wpCYS6.NypfFTf();
                    Skjdi skjdi = null;
                    if (HFMOOd6dn4 || NypfFTf8 == obj3) {
                        NypfFTf8 = new IrrSe(dhbmbeV, obj9, skjdi, i2);
                        a9wpCYS6.IlzY9q(NypfFTf8);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS6, (HZG6iE9) NypfFTf8, rHta768t2);
                    WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
                    Object obj10 = PoseTrack_SidGeT8.LyrUgTu(a9wpCYS6).ezDzCv6;
                    Object obj11 = (RIs4oPKOG) a9wpCYS6.QVd7WzeM(RyRPy.pCMOplmOO);
                    boolean HFMOOd6dn5 = a9wpCYS6.HFMOOd6dn(obj10) | a9wpCYS6.HFMOOd6dn(obj11);
                    Object NypfFTf9 = a9wpCYS6.NypfFTf();
                    if (HFMOOd6dn5 || NypfFTf9 == obj3) {
                        NypfFTf9 = EffectDef_lpDEzQ097.rj2oTU(new NjTMcn(obj10, 26, obj11));
                        a9wpCYS6.IlzY9q(NypfFTf9);
                    }
                    de0C1i de0c1i3 = (de0C1i) NypfFTf9;
                    Object NypfFTf10 = a9wpCYS6.NypfFTf();
                    if (NypfFTf10 == obj3) {
                        NypfFTf10 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS6.IlzY9q(NypfFTf10);
                    }
                    bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf10;
                    Boolean bool2 = (Boolean) de0c1i3.getValue();
                    bool2.booleanValue();
                    boolean HFMOOd6dn6 = a9wpCYS6.HFMOOd6dn(de0c1i3) | a9wpCYS6.HFMOOd6dn(bcoboemnl6);
                    Object NypfFTf11 = a9wpCYS6.NypfFTf();
                    if (HFMOOd6dn6 || NypfFTf11 == obj3) {
                        NypfFTf11 = new VHWC9g(de0c1i3, bcoboemnl8, bcoboemnl6, skjdi, 5);
                        a9wpCYS6.IlzY9q(NypfFTf11);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS6, (HZG6iE9) NypfFTf11, bool2);
                    xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    if (dlg4i2 == null) {
                        a9wpCYS6.rinpGNjq6(-286603810);
                        a9wpCYS6.VqSO4Lt(false);
                        ul9uLJUM = ag92vGOx1;
                    } else {
                        a9wpCYS6.rinpGNjq6(-286603027);
                        boolean HFMOOd6dn7 = a9wpCYS6.HFMOOd6dn(dlg4i2);
                        Object NypfFTf12 = a9wpCYS6.NypfFTf();
                        if (HFMOOd6dn7 || NypfFTf12 == obj3) {
                            NypfFTf12 = new kk20T(dlg4i2, 6);
                            a9wpCYS6.IlzY9q(NypfFTf12);
                        }
                        ul9uLJUM = MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf12);
                        a9wpCYS6.VqSO4Lt(false);
                    }
                    xxxBs8 l844Z = UgSSdblux.l844Z(ul9uLJUM);
                    long j4 = XcKdE5p6S.QVd7WzeM;
                    tkGRjv tkgrjv = EffectDef_vg0.l844Z;
                    xxxBs8 whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(l844Z, j4, tkgrjv);
                    Object NypfFTf13 = a9wpCYS6.NypfFTf();
                    if (NypfFTf13 == obj3) {
                        NypfFTf13 = PoseTrack_yxnojMprx.UgSSdblux;
                        a9wpCYS6.IlzY9q(NypfFTf13);
                    }
                    xxxBs8 f6rOkeW = PoseTrack_xSvDYbMr.f6rOkeW(whjgU4, rHta768t2, (PointerInputEventHandler) NypfFTf13);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS6, 0);
                    int hashCode3 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, f6rOkeW);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n6 = aeKBw8qF.whjgU;
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(oeH2scV0n6);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi3, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS6.w1oFEcp8) {
                        rHta768t = rHta768t2;
                        break;
                    } else {
                        rHta768t = rHta768t2;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS6, hashCode3, b4nhmkOZi5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi6, hnbcH3);
                    wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), XcKdE5p6S.rGxYDgGQl, tkgrjv), a9wpCYS6, 6);
                    xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 8.0f, 6.0f);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS6, 54);
                    int hashCode4 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, wZgCypW);
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(oeH2scV0n6);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi3, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, yzolvGg4);
                    if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS6, hashCode4, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi6, hnbcH4);
                    tjvwl whjgU5 = kw71SC.whjgU(10.0f);
                    TYxuuP tYxuuP3 = (TYxuuP) bcoboemnl7.getValue();
                    xxxBs8 whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(new LayoutWeightElement(1.0f, true), 44.0f, TimelineKeyframeEngine.ezDzCv6, 2), whjgU5), XcKdE5p6S.K9OlLG, tkgrjv);
                    long j5 = XcKdE5p6S.LjzdkTaiR;
                    xxxBs8 f6rOkeW4 = androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_rFNUJbAal.K9OlLG(whjgU6, 1.0f, j5, whjgU5), 10.0f, 11.0f), dhbmbeV);
                    clnTCv2M clntcv2m8 = clntcv2m;
                    boolean ADIKda2 = a9wpCYS6.ADIKda(clntcv2m8);
                    Object NypfFTf14 = a9wpCYS6.NypfFTf();
                    if (ADIKda2 || NypfFTf14 == obj3) {
                        NypfFTf14 = new cjz9J6(18, clntcv2m8);
                        a9wpCYS6.IlzY9q(NypfFTf14);
                    }
                    xxxBs8 f6rOkeW5 = PoseTrack_JJERC.f6rOkeW(f6rOkeW4, false, (dLG4I) NypfFTf14);
                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, null, 0L, 0, EffectDef_swMCD5Wa.kYyJL6z(20), null, 16646140);
                    T6lqm57d t6lqm57d = new T6lqm57d(j5);
                    boolean HFMOOd6dn8 = a9wpCYS6.HFMOOd6dn(str5);
                    dLG4I dlg4i8 = dlg4i;
                    boolean HFMOOd6dn9 = HFMOOd6dn8 | a9wpCYS6.HFMOOd6dn(dlg4i8);
                    Object NypfFTf15 = a9wpCYS6.NypfFTf();
                    if (HFMOOd6dn9 || NypfFTf15 == obj3) {
                        tYxuuP = tYxuuP3;
                        oeH2scV0n = oeH2scV0n6;
                        NypfFTf15 = new w8obxClLy(2, dlg4i8, bcoboemnl7, str5);
                        a9wpCYS6.IlzY9q(NypfFTf15);
                    } else {
                        tYxuuP = tYxuuP3;
                        oeH2scV0n = oeH2scV0n6;
                    }
                    ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) NypfFTf15, f6rOkeW5, false, k9asaxlaz, null, null, false, 4, 0, null, null, null, t6lqm57d, null, a9wpCYS6, 805502976, 24576, 48600);
                    xxxBs8 whjgU7 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 44.0f), kw71SC.whjgU(10.0f)), j5, tkgrjv);
                    wiscaxPx wiscaxpx = new wiscaxPx(0);
                    boolean HFMOOd6dn10 = a9wpCYS6.HFMOOd6dn(bcoboemnl6);
                    Object NypfFTf16 = a9wpCYS6.NypfFTf();
                    if (HFMOOd6dn10 || NypfFTf16 == obj3) {
                        NypfFTf16 = new SLcHJ8(bcoboemnl6, 0);
                        a9wpCYS6.IlzY9q(NypfFTf16);
                    }
                    xxxBs8 HFMOOd6dn11 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU7, false, null, wiscaxpx, (OeH2scV0n) NypfFTf16, 11);
                    boolean ADIKda3 = a9wpCYS6.ADIKda(clntcv2m8);
                    Object NypfFTf17 = a9wpCYS6.NypfFTf();
                    if (ADIKda3 || NypfFTf17 == obj3) {
                        NypfFTf17 = new cjz9J6(20, clntcv2m8);
                        a9wpCYS6.IlzY9q(NypfFTf17);
                    }
                    xxxBs8 f6rOkeW6 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn11, false, (dLG4I) NypfFTf17);
                    BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode5 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, f6rOkeW6);
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(oeH2scV0n);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi3, ul9uLJUM4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, yzolvGg5);
                    if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS6, hashCode5, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi6, hnbcH5);
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), XcKdE5p6S.nccOKIk2y, a9wpCYS6, 3504, 0);
                    x81uH1X.qLct9R1Ik(a9wpCYS6, true, true, true);
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                PoseTrack_iXdhs7R.pCMOplmOO((String) obj8, (List) obj7, (dLG4I) obj6, (OeH2scV0n) obj5, (dLG4I) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t2;
    }

    public /* synthetic */ PoseTrack_o4Evb(OeH2scV0n oeH2scV0n, dLG4I dlg4i, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, xxxBs8 xxxbs8, int i) {
        this.ADIKda = 4;
        this.QVd7WzeM = oeH2scV0n;
        this.AAWjF6fH = dlg4i;
        this.ETXmI = oeH2scV0n2;
        this.LyrUgTu = oeH2scV0n3;
        this.yzolvGg = xxxbs8;
    }

    public /* synthetic */ PoseTrack_o4Evb(MMkv7 mMkv7, byte[] bArr, String str, OeH2scV0n oeH2scV0n, dLG4I dlg4i, int i) {
        this.ADIKda = 9;
        this.QVd7WzeM = mMkv7;
        this.ETXmI = bArr;
        this.yzolvGg = str;
        this.LyrUgTu = oeH2scV0n;
        this.AAWjF6fH = dlg4i;
    }

    public /* synthetic */ PoseTrack_o4Evb(jpJVk jpjvk, dLG4I dlg4i, Float f, xxxBs8 xxxbs8, GDlMcAC gDlMcAC, int i) {
        this.ADIKda = 0;
        this.QVd7WzeM = jpjvk;
        this.AAWjF6fH = dlg4i;
        this.ETXmI = f;
        this.yzolvGg = xxxbs8;
        this.LyrUgTu = gDlMcAC;
    }

    public /* synthetic */ PoseTrack_o4Evb(Object obj, Object obj2, dLG4I dlg4i, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = dlg4i;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
    }

    public /* synthetic */ PoseTrack_o4Evb(Object obj, Object obj2, dLG4I dlg4i, Object obj3, Object obj4, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = dlg4i;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
    }

    public /* synthetic */ PoseTrack_o4Evb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }

    public /* synthetic */ PoseTrack_o4Evb(String str, String str2, xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n, PoseTrack_I5TUgJER i5TUgJER, int i) {
        this.ADIKda = 16;
        this.QVd7WzeM = str;
        this.AAWjF6fH = str2;
        this.yzolvGg = xxxbs8;
        this.ETXmI = oeH2scV0n;
        this.LyrUgTu = i5TUgJER;
    }
}
