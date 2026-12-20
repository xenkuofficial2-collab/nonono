package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.MediaCodec_iPX7E8r;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class EffectDef_yTfyK implements GDlMcAC {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ EffectDef_yTfyK(OeH2scV0n oeH2scV0n, rEyZdt6 reyzdt6, OeH2scV0n oeH2scV0n2) {
        this.ADIKda = 0;
        this.AAWjF6fH = oeH2scV0n;
        this.ETXmI = reyzdt6;
        this.QVd7WzeM = oeH2scV0n2;
    }

    private final Object ETXmI(Object obj, Object obj2, Object obj3) {
        bfH7b6 bfh7b6 = (bfH7b6) this.AAWjF6fH;
        clnTCv2M clntcv2m = (clnTCv2M) this.QVd7WzeM;
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((PoseTrack_jmuqr) obj).getClass();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1142778515, new PoseTrack_Kdu3iXl5e(9, clntcv2m), a9wpCYS);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bfh7b6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new NjTMcn(bfh7b6, 2, bcoboemnl);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bXf5na.whjgU(ABtCvv, (OeH2scV0n) NypfFTf, null, null, null, false, null, null, a9wpCYS, 6, 508);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    private final Object LyrUgTu(Object obj, Object obj2, Object obj3) {
        List ChGta;
        Context context = (Context) this.AAWjF6fH;
        clnTCv2M clntcv2m = (clnTCv2M) this.QVd7WzeM;
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        str.getClass();
        str2.getClass();
        str3.getClass();
        context.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("Post Title: " + FrFCZD.KGq6Kc274(str).toString());
        sb.append('\n');
        sb.append("Bug Description: " + FrFCZD.KGq6Kc274(str2).toString());
        sb.append('\n');
        if (!FrFCZD.M2b6zB(str3)) {
            sb.append('\n');
            sb.append("Steps: " + FrFCZD.KGq6Kc274(str3).toString());
            sb.append('\n');
        }
        sb.append("\n--- build info ---\n");
        sb.append(Graphics_k91.u7AVZt5(context, true));
        JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
        synchronized (jAvXTOIr7) {
            ChGta = BVWVeKmIb.ChGta(jAvXTOIr7);
        }
        if (!ChGta.isEmpty()) {
            sb.append("\n--- audio ---\n");
            Iterator it = ChGta.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        String sb2 = sb.toString();
        String qlVoZui = clntcv2m.qlVoZui();
        qlVoZui.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", qlVoZui);
        intent.putExtra("android.intent.extra.TEXT", sb2);
        Intent createChooser = Intent.createChooser(intent, qlVoZui);
        createChooser.getClass();
        context.startActivity(createChooser);
        bcoboemnl.setValue(Boolean.FALSE);
        return RHta768t.f6rOkeW;
    }

    private final Object QVd7WzeM(Object obj, Object obj2, Object obj3) {
        clnTCv2M clntcv2m = (clnTCv2M) this.AAWjF6fH;
        List list = (List) this.QVd7WzeM;
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((elyh0W) obj).getClass();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            EffectDef_q6Jrxn.ADIKda(null, a9wpCYS, 0);
            PoseTrack_SOH0xex.whjgU(clntcv2m.w1oFEcp8(list.size(), (String) bcoboemnl.getValue()), MediaCodec_X5PRUel.K9OlLG(Ag92vGOx1.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 18.0f, 1), XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, lCFmWy0v.ETXmI, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261992);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    private final Object pCMOplmOO(Object obj, Object obj2, Object obj3) {
        clnTCv2M clntcv2m = (clnTCv2M) this.AAWjF6fH;
        List list = (List) this.QVd7WzeM;
        de0C1i de0c1i = (de0C1i) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((PoseTrack_jmuqr) obj).getClass();
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            EffectDef_mkhcLAB.efpUr(clntcv2m.bAEcY(), EffectDef_mkhcLAB.u7AVZt5(de0c1i), a9wpCYS, 0);
            EffectDef_mkhcLAB.efpUr(clntcv2m.zgUf2R6D3(), ((Boolean) de0c1i.getValue()).booleanValue(), a9wpCYS, 0);
            EffectDef_mkhcLAB.efpUr(clntcv2m.rtcZU(), ((Boolean) de0c1i.getValue()).booleanValue(), a9wpCYS, 0);
            EffectDef_mkhcLAB.efpUr(clntcv2m.iVUmm(), ((Boolean) de0c1i.getValue()).booleanValue(), a9wpCYS, 0);
            EffectDef_mkhcLAB.efpUr(clntcv2m.LZj9Mk(list.size()), ((Boolean) de0c1i.getValue()).booleanValue(), a9wpCYS, 0);
            EffectDef_mkhcLAB.efpUr(clntcv2m.lTJhBV9(), ((Boolean) de0c1i.getValue()).booleanValue(), a9wpCYS, 0);
            int i = 3;
            GLRender_Nah0nt.ezDzCv6(MediaCodec_X5PRUel.VqSO4Lt(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 14.0f, 2.0f, 14.0f, 12.0f), new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i, Ads_b)), new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i, Ads_b)), null, 0, 0, EffectDef_ahYTF0COw.ABtCvv(-1610572810, new PoseTrack_VBxM8JI(list, 15, de0c1i), a9wpCYS), a9wpCYS, 1573296);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    private final Object ul9uLJUM(Object obj, Object obj2, Object obj3) {
        clnTCv2M clntcv2m = (clnTCv2M) this.AAWjF6fH;
        puAd90CU puad90cu = (puAd90CU) this.QVd7WzeM;
        de0C1i de0c1i = (de0C1i) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((j1UP3eec) obj).getClass();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 5);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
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
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            PoseTrack_SOH0xex.whjgU(clntcv2m.o46sS24v(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_SOH0xex.whjgU(lwH0w.pCMOplmOO(((List) de0c1i.getValue()).size(), "  ·  "), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, new LayoutWeightElement(1.0f, true));
            a9wpCYS.rinpGNjq6(-235505491);
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 32.0f), kw71SC.whjgU(16.0f));
            byte Ads_b = 0;
            wiscaxPx wiscaxpx = new wiscaxPx(0);
            boolean ADIKda = a9wpCYS.ADIKda(puad90cu);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new hm9c1y2(puad90cu, 2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z, false, null, wiscaxpx, (OeH2scV0n) NypfFTf, 11), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), rn7KVJ, a9wpCYS, 54);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            PKZt48 pKZt48 = (PKZt48) BVaRCUJi.whjgU.getValue();
            long j = XcKdE5p6S.nxY6Wnl;
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j, a9wpCYS, 3504, 0);
            PoseTrack_SOH0xex.whjgU(clntcv2m.AvxT7(), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(false);
            KeyflawPresetEffectsHelper.renderPresetTabHeaderEffectsChip(a9wpCYS);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    private final Object wZgCypW(Object obj, Object obj2, Object obj3) {
        float f;
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
        gmZTl04 gmztl04 = (gmZTl04) this.QVd7WzeM;
        clnTCv2M clntcv2m = (clnTCv2M) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((PoseTrack_jmuqr) obj).getClass();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new WLwdfdEN(bcoboemnl, 17);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux, false, null, null, (OeH2scV0n) NypfFTf, 15), 14.0f, 12.0f);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            PKZt48 pKZt48 = EffectDef_P7QN3tBz.nccOKIk2y;
            if (pKZt48 != null) {
                f = 2.0f;
            } else {
                d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = eYdkT.f6rOkeW;
                T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(11.99f, 2.0f);
                HFMOOd6dn.ul9uLJUM(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                HFMOOd6dn.ETXmI(4.47f, 10.0f, 9.99f, 10.0f);
                HFMOOd6dn.ul9uLJUM(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                HFMOOd6dn.QVd7WzeM(17.52f, 2.0f, 11.99f, 2.0f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(18.92f, 8.0f);
                HFMOOd6dn.HFMOOd6dn(-2.95f);
                HFMOOd6dn.l844Z(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
                HFMOOd6dn.l844Z(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(12.0f, 4.04f);
                HFMOOd6dn.l844Z(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
                HFMOOd6dn.HFMOOd6dn(-3.82f);
                HFMOOd6dn.l844Z(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(4.26f, 14.0f);
                HFMOOd6dn.ul9uLJUM(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
                HFMOOd6dn.ETXmI(0.1f, -1.36f, 0.26f, -2.0f);
                HFMOOd6dn.HFMOOd6dn(3.38f);
                HFMOOd6dn.l844Z(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
                HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.68f, 0.06f, 1.34f, 0.14f, 2.0f);
                HFMOOd6dn.pCMOplmOO(4.26f, 14.0f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(5.08f, 16.0f);
                HFMOOd6dn.HFMOOd6dn(2.95f);
                HFMOOd6dn.l844Z(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
                HFMOOd6dn.l844Z(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(8.03f, 8.0f);
                HFMOOd6dn.pCMOplmOO(5.08f, 8.0f);
                HFMOOd6dn.l844Z(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
                HFMOOd6dn.ul9uLJUM(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(12.0f, 19.96f);
                HFMOOd6dn.l844Z(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
                HFMOOd6dn.HFMOOd6dn(3.82f);
                HFMOOd6dn.l844Z(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(14.34f, 14.0f);
                HFMOOd6dn.pCMOplmOO(9.66f, 14.0f);
                HFMOOd6dn.l844Z(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
                HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.68f, 0.07f, -1.35f, 0.16f, -2.0f);
                HFMOOd6dn.HFMOOd6dn(4.68f);
                HFMOOd6dn.l844Z(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
                HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.68f, -0.07f, 1.34f, -0.16f, 2.0f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(14.59f, 19.56f);
                HFMOOd6dn.l844Z(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
                HFMOOd6dn.HFMOOd6dn(2.95f);
                HFMOOd6dn.l844Z(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
                HFMOOd6dn.ezDzCv6();
                HFMOOd6dn.AAWjF6fH(16.36f, 14.0f);
                HFMOOd6dn.l844Z(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
                HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.68f, -0.06f, -1.34f, -0.14f, -2.0f);
                HFMOOd6dn.HFMOOd6dn(3.38f);
                HFMOOd6dn.l844Z(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
                f = 2.0f;
                HFMOOd6dn.ETXmI(-0.1f, 1.36f, -0.26f, 2.0f);
                HFMOOd6dn.HFMOOd6dn(-3.38f);
                HFMOOd6dn.ezDzCv6();
                d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                pKZt48 = d5fsfvv1s.whjgU();
                EffectDef_P7QN3tBz.nccOKIk2y = pKZt48;
            }
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, layoutWeightElement);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) gmztl04.ezDzCv6.getValue();
            if (bHyKwVlF6 == null) {
                bHyKwVlF6 = (BHyKwVlF6) gmztl04.f6rOkeW.f6rOkeW();
            }
            PoseTrack_SOH0xex.whjgU(bHyKwVlF6.AAWjF6fH, null, XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
            if (((BHyKwVlF6) gmztl04.ezDzCv6.getValue()) == null) {
                a9wpCYS2.rinpGNjq6(1817451728);
                PoseTrack_SOH0xex.whjgU(clntcv2m.dmwLG9iQp(), null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS2;
            } else {
                a9wpCYS2.rinpGNjq6(1805530740);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_r20.rDKpR1(), null, null, XcKdE5p6S.vnhhF08tq, a9wpCYS2, 3120, 4);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    private final Object yzolvGg(Object obj, Object obj2, Object obj3) {
        clnTCv2M clntcv2m = (clnTCv2M) this.AAWjF6fH;
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
        bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((elyh0W) obj).getClass();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
            String rosCz1zv = clntcv2m.rosCz1zv();
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Timeline_puc7ir8(bcoboemnl, bcoboemnl2, 26);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_ts0.ul9uLJUM(384, 0, a9wpCYS, (OeH2scV0n) NypfFTf, udFZ2CUi, rosCz1zv, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        boolean Ads_z;
        boolean z2;
        mVr0MH mvr0mh;
        PoseTrack_aFXv5A YjE2wtb2;
        float f;
        boolean z3;
        boolean Ads_z4;
        int i = this.ADIKda;
        ss1 ss1Var = FIgRr.f6rOkeW;
        xxxBs8 xxxbs8 = Ag92vGOx1.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                final OeH2scV0n oeH2scV0n = (OeH2scV0n) obj6;
                final rEyZdt6 reyzdt6 = (rEyZdt6) obj4;
                final OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj5;
                final MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                ipx7e8r.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                }
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                    boolean ul9uLJUM = a9wpCYS.ul9uLJUM(ipx7e8r.ezDzCv6());
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ul9uLJUM || NypfFTf == ss1Var) {
                        NypfFTf = Boolean.valueOf(Float.compare(ipx7e8r.ezDzCv6(), PoseTrack_nUSbh9Ev.v1apS) >= 0 && Float.compare(ipx7e8r.whjgU(), PoseTrack_nUSbh9Ev.LjzdkTaiR) < 0);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    final boolean booleanValue = ((Boolean) NypfFTf).booleanValue();
                    boolean ul9uLJUM2 = a9wpCYS.ul9uLJUM(ipx7e8r.ezDzCv6());
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (ul9uLJUM2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = Boolean.valueOf(Float.compare(ipx7e8r.whjgU(), PoseTrack_nUSbh9Ev.u7AVZt5) < 0);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    final boolean booleanValue2 = ((Boolean) NypfFTf2).booleanValue();
                    xxxBs8 whjgU = BJ6if9D7.f6rOkeW.whjgU();
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (NypfFTf3 == ss1Var) {
                        NypfFTf3 = H6OWkXZ5h.ETXmI(a9wpCYS);
                    }
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(whjgU, (fz3a4) NypfFTf3, null, false, null, oeH2scV0n, 28));
                    PoseTrack_FkG7Z0.f6rOkeW(K1RHrz.UgSSdblux(K1RHrz.O6GpiiET(MediaCodec_X5PRUel.LyrUgTu(xxxbs8, PoseTrack_nUSbh9Ev.l844Z), TimelineKeyframeEngine.ezDzCv6, booleanValue ? PoseTrack_nUSbh9Ev.O6GpiiET : PoseTrack_nUSbh9Ev.rGxYDgGQl, 1), 1.0f), kw71SC.whjgU(PoseTrack_nUSbh9Ev.ul9uLJUM), XcKdE5p6S.QVd7WzeM, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.rGxYDgGQl, 1.0f), EffectDef_ahYTF0COw.ABtCvv(-1923724155, new HZG6iE9() { // from class: MFttP91
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj7, Object obj8) {
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj7;
                            int intValue2 = ((Integer) obj8).intValue();
                            if (a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                                boolean z5 = booleanValue;
                                rEyZdt6 reyzdt62 = reyzdt6;
                                OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                                OeH2scV0n oeH2scV0n4 = oeH2scV0n2;
                                if (z5) {
                                    a9wpCYS2.rinpGNjq6(-1917637502);
                                    zoc2E zoc2e = new zoc2E(ipx7e8r.whjgU() - (PoseTrack_nUSbh9Ev.l844Z * 2.0f));
                                    zoc2E zoc2e2 = new zoc2E(PoseTrack_nUSbh9Ev.kYyJL6z);
                                    if (zoc2e.compareTo(zoc2e2) > 0) {
                                        zoc2e = zoc2e2;
                                    }
                                    PoseTrack_nUSbh9Ev.qLct9R1Ik(reyzdt62, zoc2e.ADIKda, oeH2scV0n3, oeH2scV0n4, a9wpCYS2, 6);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-1917449053);
                                    PoseTrack_nUSbh9Ev.wZgCypW(reyzdt62, booleanValue2, oeH2scV0n3, oeH2scV0n4, a9wpCYS2, 6);
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                            } else {
                                a9wpCYS2.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS), a9wpCYS, 14156160, 56);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return rHta768t;
            case 1:
                ZrjUVK zrjUVK = (ZrjUVK) obj6;
                PoseTrack_I5TUgJER i5TUgJER = (PoseTrack_I5TUgJER) obj5;
                PoseTrack_I5TUgJER i5TUgJER2 = (PoseTrack_I5TUgJER) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 17) != 16)) {
                    xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
                    xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(xxxbs8, 1.0f);
                    uTZMx f6rOkeW = f5wae.f6rOkeW(xckivj, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                    int ordinal = zrjUVK.ordinal();
                    PoseTrack_jmuqr jmuqrVar = PoseTrack_jmuqr.f6rOkeW;
                    if (ordinal == 0) {
                        a9wpCYS2.rinpGNjq6(1403159631);
                        i5TUgJER.whjgU(jmuqrVar, a9wpCYS2, 6);
                        a9wpCYS2.VqSO4Lt(false);
                    } else {
                        if (ordinal != 1) {
                            throw lwH0w.UgSSdblux(1403157990, a9wpCYS2, false);
                        }
                        a9wpCYS2.rinpGNjq6(1403161355);
                        i5TUgJER2.whjgU(jmuqrVar, a9wpCYS2, 6);
                        a9wpCYS2.VqSO4Lt(false);
                    }
                    a9wpCYS2.VqSO4Lt(true);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return rHta768t;
            case 2:
                DataModel_yluye yluyeVar = (DataModel_yluye) obj6;
                clnTCv2M clntcv2m = (clnTCv2M) obj5;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                hZG6iE9.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= a9wpCYS3.ADIKda(hZG6iE9) ? 4 : 2;
                }
                if (a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 19) != 18)) {
                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, xxxbs8);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
                    if (((String) bcoboemnl.getValue()).length() == 0) {
                        a9wpCYS3.rinpGNjq6(1961446665);
                        PoseTrack_SOH0xex.whjgU(yluyeVar == null ? clntcv2m.Nz1TwXGk() : clntcv2m.J5xITvb(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                        Ads_z = false;
                    } else {
                        Ads_z = false;
                        a9wpCYS3.rinpGNjq6(653263969);
                    }
                    a9wpCYS3.VqSO4Lt(Ads_z);
                    v9PYFr2V.O6GpiiET(intValue3 & 14, hZG6iE9, a9wpCYS3, true);
                } else {
                    a9wpCYS3.VIhQS3();
                }
                return rHta768t;
            case 3:
                String str = (String) obj;
                float floatValue = ((Float) obj2).floatValue();
                float floatValue2 = ((Float) obj3).floatValue();
                str.getClass();
                ((bcOBOeMNL) obj6).setValue(null);
                ((dLG4I) ((bcOBOeMNL) obj5).getValue()).invoke(new px9QktK((OutvTNiR) obj4, str, floatValue, floatValue2, 0));
                return rHta768t;
            case 4:
                QUxeB8i qUxeB8i = (QUxeB8i) obj6;
                dLG4I dlg4i = (dLG4I) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS4.EdgpIq(intValue4 & 1, (intValue4 & 17) != 16)) {
                    for (QUxeB8i qUxeB8i2 : QUxeB8i.whjgU()) {
                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(1775369628, new EffectDef_usEymCAlp(qUxeB8i2, qUxeB8i2 == qUxeB8i, 4), a9wpCYS4);
                        boolean HFMOOd6dn = a9wpCYS4.HFMOOd6dn(dlg4i) | a9wpCYS4.l844Z(qUxeB8i2.ordinal());
                        Object NypfFTf4 = a9wpCYS4.NypfFTf();
                        if (HFMOOd6dn || NypfFTf4 == ss1Var) {
                            NypfFTf4 = new GLRender_Liogb(25, dlg4i, qUxeB8i2, bcoboemnl2);
                            a9wpCYS4.IlzY9q(NypfFTf4);
                        }
                        bXf5na.whjgU(ABtCvv, (OeH2scV0n) NypfFTf4, null, null, null, false, null, null, a9wpCYS4, 6, 508);
                    }
                } else {
                    a9wpCYS4.VIhQS3();
                }
                return rHta768t;
            case 5:
                String str2 = (String) obj6;
                k9aSAXlAz k9asaxlaz = (k9aSAXlAz) obj5;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                HZG6iE9 hZG6iE92 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                hZG6iE92.getClass();
                if ((intValue5 & 6) == 0) {
                    intValue5 |= a9wpCYS5.ADIKda(hZG6iE92) ? 4 : 2;
                }
                if (a9wpCYS5.EdgpIq(intValue5 & 1, (intValue5 & 19) != 18)) {
                    if (((TYxuuP) bcoboemnl3.getValue()).f6rOkeW.AAWjF6fH.length() != 0 || str2.length() <= 0) {
                        z2 = false;
                        a9wpCYS5.rinpGNjq6(-861278577);
                    } else {
                        a9wpCYS5.rinpGNjq6(-813735861);
                        PoseTrack_SOH0xex.whjgU(str2, null, 0L, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, null, k9aSAXlAz.f6rOkeW(k9asaxlaz, FLGa5.ezDzCv6(FLGa5.l844Z, 0.45f), 0L, null, null, 0L, null, 0L, null, null, 16777214), a9wpCYS5, 0, 24960, 110590);
                        z2 = false;
                    }
                    a9wpCYS5.VqSO4Lt(z2);
                    hZG6iE92.invoke(a9wpCYS5, Integer.valueOf(intValue5 & 14));
                } else {
                    a9wpCYS5.VIhQS3();
                }
                return rHta768t;
            case 6:
                List<Iobgjo> list = (List) obj6;
                dLG4I dlg4i2 = (dLG4I) obj5;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS6 = (PoseTrack_A9wpCYS) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS6.EdgpIq(intValue6 & 1, (intValue6 & 17) != 16)) {
                    for (Iobgjo iobgjo : list) {
                        PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-1969823352, new Graphics_CemLrv(5, iobgjo), a9wpCYS6);
                        boolean HFMOOd6dn2 = a9wpCYS6.HFMOOd6dn(dlg4i2) | a9wpCYS6.HFMOOd6dn(iobgjo);
                        Object NypfFTf5 = a9wpCYS6.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf5 == ss1Var) {
                            NypfFTf5 = new GLRender_Liogb(26, dlg4i2, iobgjo, bcoboemnl4);
                            a9wpCYS6.IlzY9q(NypfFTf5);
                        }
                        bXf5na.whjgU(ABtCvv2, (OeH2scV0n) NypfFTf5, null, EffectDef_Vc02bE4.whjgU, null, false, null, null, a9wpCYS6, 3078, 500);
                    }
                } else {
                    a9wpCYS6.VIhQS3();
                }
                return rHta768t;
            case 7:
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj6;
                String str3 = (String) obj5;
                jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) obj4;
                long longValue = ((Long) obj).longValue();
                float floatValue3 = ((Float) obj2).floatValue();
                float floatValue4 = ((Float) obj3).floatValue();
                List<AXn6vn2N> list2 = (List) jal4kp1rj.get(str3);
                List<AXn6vn2N> list3 = iSrlW8ZYG.ADIKda;
                if (list2 == null) {
                    list2 = list3;
                }
                List list4 = (List) jal4kp1rj2.get(str3);
                if (list4 != null) {
                    list3 = list4;
                }
                if (Math.abs(floatValue3) > Float.MAX_VALUE || Math.abs(floatValue4) > Float.MAX_VALUE) {
                    mvr0mh = new mVr0MH(list2, list3);
                } else {
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (AXn6vn2N aXn6vn2N : list2) {
                        if (aXn6vn2N.AAWjF6fH == longValue) {
                            aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, floatValue3, null, null, null, 0, null, null, null, null, 2043);
                        }
                        arrayList.add(aXn6vn2N);
                    }
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    for (AXn6vn2N aXn6vn2N2 : list3) {
                        if (aXn6vn2N2.AAWjF6fH == longValue) {
                            f = floatValue4;
                            aXn6vn2N2 = AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, f, null, null, null, 0, null, null, null, null, 2043);
                        } else {
                            f = floatValue4;
                        }
                        arrayList2.add(aXn6vn2N2);
                        floatValue4 = f;
                    }
                    mvr0mh = new mVr0MH(arrayList, arrayList2);
                }
                pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                    Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                    return null;
                }
                try {
                    pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                    try {
                        jal4kp1rj.put(str3, mvr0mh.f6rOkeW);
                        jal4kp1rj2.put(str3, mvr0mh.whjgU);
                        YjE2wtb2.LjzdkTaiR().wZgCypW();
                        return rHta768t;
                    } finally {
                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        YjE2wtb2.ezDzCv6();
                    }
                }
            case 8:
                String str4 = (String) obj5;
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) obj6;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj4;
                HZG6iE9 hZG6iE93 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS7 = (PoseTrack_A9wpCYS) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                hZG6iE93.getClass();
                if ((intValue7 & 6) == 0) {
                    intValue7 |= a9wpCYS7.ADIKda(hZG6iE93) ? 4 : 2;
                }
                if (a9wpCYS7.EdgpIq(intValue7 & 1, (intValue7 & 19) != 18)) {
                    xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6, XcKdE5p6S.K9OlLG, kw71SC.whjgU(20.0f)), 14.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 10);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS7, 48);
                    int hashCode3 = Long.hashCode(a9wpCYS7.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS7.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS7, qLct9R1Ik);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n4 = aeKBw8qF.whjgU;
                    a9wpCYS7.WfEYtijf();
                    if (a9wpCYS7.w1oFEcp8) {
                        a9wpCYS7.ETXmI(oeH2scV0n4);
                    } else {
                        a9wpCYS7.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi3, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi4, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS7.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS7, hashCode3, b4nhmkOZi5);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi6, hnbcH3);
                    PKZt48 rDKpR1 = EffectDef_L2rF0s4.rDKpR1();
                    long j = XcKdE5p6S.udFZ2CUi;
                    PoseTrack_kDhNd.f6rOkeW(rDKpR1, null, K1RHrz.wZgCypW(xxxbs8, 18.0f), j, a9wpCYS7, 3504, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS7, K1RHrz.rj2oTU(xxxbs8, 8.0f));
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int hashCode4 = Long.hashCode(a9wpCYS7.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS7.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS7, layoutWeightElement);
                    a9wpCYS7.WfEYtijf();
                    if (a9wpCYS7.w1oFEcp8) {
                        a9wpCYS7.ETXmI(oeH2scV0n4);
                    } else {
                        a9wpCYS7.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi3, ul9uLJUM4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi4, yzolvGg4);
                    if (a9wpCYS7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS7.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS7, hashCode4, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi6, hnbcH4);
                    if (str4.length() == 0) {
                        a9wpCYS7.rinpGNjq6(1023492193);
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.A8piLJ(), null, j, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS7, 24960, 0, 262122);
                        z3 = false;
                    } else {
                        z3 = false;
                        a9wpCYS7.rinpGNjq6(1002737507);
                    }
                    a9wpCYS7.VqSO4Lt(z3);
                    hZG6iE93.invoke(a9wpCYS7, Integer.valueOf(intValue7 & 14));
                    a9wpCYS7.VqSO4Lt(true);
                    if (str4.length() > 0) {
                        a9wpCYS7.rinpGNjq6(1973921800);
                        EffectDef_ts0.ADIKda(oeH2scV0n3, K1RHrz.wZgCypW(xxxbs8, 32.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1112860148, new EffectDef_ZiYWu(4, clntcv2m2), a9wpCYS7), a9wpCYS7, 1572912, 60);
                        Ads_z4 = false;
                    } else {
                        Ads_z4 = false;
                        a9wpCYS7.rinpGNjq6(1952933405);
                    }
                    a9wpCYS7.VqSO4Lt(Ads_z4);
                    a9wpCYS7.VqSO4Lt(true);
                } else {
                    a9wpCYS7.VIhQS3();
                }
                return rHta768t;
            case 9:
                i54hsDt i54hsdt = (i54hsDt) obj6;
                PoseTrack_I5TUgJER i5TUgJER3 = (PoseTrack_I5TUgJER) obj5;
                HyAptSK hyAptSK = (HyAptSK) obj4;
                PoseTrack_A9wpCYS a9wpCYS8 = (PoseTrack_A9wpCYS) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((ZVGjb) obj).getClass();
                if (a9wpCYS8.EdgpIq(intValue8 & 1, (intValue8 & 17) != 16)) {
                    PoseTrack_O0iJc.whjgU(i54hsdt, EffectDef_ahYTF0COw.ABtCvv(-2035034467, new PoseTrack_IBowIUW(i5TUgJER3, hyAptSK, 20), a9wpCYS8), a9wpCYS8, 48);
                } else {
                    a9wpCYS8.VIhQS3();
                }
                return rHta768t;
            case 10:
                Long l = (Long) obj6;
                clnTCv2M clntcv2m3 = (clnTCv2M) obj5;
                String str5 = (String) obj4;
                PoseTrack_A9wpCYS a9wpCYS9 = (PoseTrack_A9wpCYS) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS9.EdgpIq(intValue9 & 1, (intValue9 & 17) != 16)) {
                    xxxBs8 LyrUgTu = MediaCodec_X5PRUel.LyrUgTu(K1RHrz.UgSSdblux(xxxbs8, 1.0f), 16.0f);
                    uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS9, 0);
                    int hashCode5 = Long.hashCode(a9wpCYS9.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS9.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS9, LyrUgTu);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                    a9wpCYS9.WfEYtijf();
                    if (a9wpCYS9.w1oFEcp8) {
                        a9wpCYS9.ETXmI(kJ6awnFR53);
                    } else {
                        a9wpCYS9.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi7, f6rOkeW3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi8, yzolvGg5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS9.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS9.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS9, hashCode5, b4nhmkOZi9);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi10, hnbcH5);
                    wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS9, 48);
                    int hashCode6 = Long.hashCode(a9wpCYS9.UhKhm3qDn);
                    SLvc5Mh yzolvGg6 = a9wpCYS9.yzolvGg();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS9, xxxbs8);
                    a9wpCYS9.WfEYtijf();
                    if (a9wpCYS9.w1oFEcp8) {
                        a9wpCYS9.ETXmI(kJ6awnFR53);
                    } else {
                        a9wpCYS9.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi7, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi8, yzolvGg6);
                    if (a9wpCYS9.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS9.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS9, hashCode6, b4nhmkOZi9);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi10, hnbcH6);
                    PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                    if (l == null) {
                        a9wpCYS9.rinpGNjq6(-463549046);
                        EffectDef_ahYTF0COw.UgSSdblux(clntcv2m3.BzgPQ(), str5, 22, jBDvxFC.ezDzCv6(xxxbs8, 1.0f, true), a9wpCYS9, 384);
                        xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(xxxbs8, 44.0f), XcKdE5p6S.rj2oTU, kw71SC.whjgU(12.0f));
                        BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                        int hashCode7 = Long.hashCode(a9wpCYS9.UhKhm3qDn);
                        SLvc5Mh yzolvGg7 = a9wpCYS9.yzolvGg();
                        xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS9, whjgU2);
                        a9wpCYS9.WfEYtijf();
                        if (a9wpCYS9.w1oFEcp8) {
                            a9wpCYS9.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS9.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi7, ul9uLJUM5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi8, yzolvGg7);
                        if (a9wpCYS9.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS9.NypfFTf(), Integer.valueOf(hashCode7))) {
                            v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS9, hashCode7, b4nhmkOZi9);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, b4nhmkOZi10, hnbcH7);
                        PKZt48 pKZt48 = EffectDef_vg0.AAWjF6fH;
                        if (pKZt48 == null) {
                            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FileDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i2 = eYdkT.f6rOkeW;
                            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                            oL8HshFc ol8hshfc = new oL8HshFc();
                            ol8hshfc.AAWjF6fH(19.0f, 9.0f);
                            ol8hshfc.HFMOOd6dn(-4.0f);
                            ol8hshfc.yzolvGg(3.0f);
                            ol8hshfc.UgSSdblux(9.0f);
                            ol8hshfc.LyrUgTu(6.0f);
                            ol8hshfc.UgSSdblux(5.0f);
                            ol8hshfc.ADIKda(7.0f, 7.0f);
                            ol8hshfc.ADIKda(7.0f, -7.0f);
                            ol8hshfc.ezDzCv6();
                            ol8hshfc.AAWjF6fH(5.0f, 18.0f);
                            ol8hshfc.LyrUgTu(2.0f);
                            ol8hshfc.HFMOOd6dn(14.0f);
                            ol8hshfc.LyrUgTu(-2.0f);
                            ol8hshfc.UgSSdblux(5.0f);
                            ol8hshfc.ezDzCv6();
                            d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                            pKZt48 = d5fsfvv1s.whjgU();
                            EffectDef_vg0.AAWjF6fH = pKZt48;
                        }
                        PoseTrack_kDhNd.f6rOkeW(pKZt48, null, null, XcKdE5p6S.LjzdkTaiR, a9wpCYS9, 3120, 4);
                        a9wpCYS9 = a9wpCYS9;
                        a9wpCYS9.VqSO4Lt(true);
                        a9wpCYS9.VqSO4Lt(false);
                    } else {
                        a9wpCYS9.rinpGNjq6(-462998827);
                        EffectDef_ahYTF0COw.UgSSdblux(clntcv2m3.BzgPQ(), str5, 20, jBDvxFC.ezDzCv6(xxxbs8, 1.0f, true), a9wpCYS9, 384);
                        wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(xxxbs8, 1.0f), 36.0f), XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), a9wpCYS9, 6);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS9, K1RHrz.rj2oTU(xxxbs8, 16.0f));
                        EffectDef_ahYTF0COw.UgSSdblux(clntcv2m3.E042B2bOx(), clntcv2m3.vTfV1sc9(Timeline_lEaEuxc.kYyJL6z(l.longValue(), clntcv2m3)), 20, jBDvxFC.ezDzCv6(xxxbs8, 1.0f, true), a9wpCYS9, 384);
                        a9wpCYS9.VqSO4Lt(false);
                    }
                    a9wpCYS9.VqSO4Lt(true);
                    if (l != null) {
                        a9wpCYS9.rinpGNjq6(9471876);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS9, K1RHrz.pCMOplmOO(xxxbs8, 10.0f));
                        PoseTrack_SOH0xex.whjgU(clntcv2m3.HCDT5u(), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS9, 24960, 0, 262122);
                    } else {
                        a9wpCYS9.rinpGNjq6(3330187);
                    }
                    a9wpCYS9.VqSO4Lt(false);
                    a9wpCYS9.VqSO4Lt(true);
                } else {
                    a9wpCYS9.VIhQS3();
                }
                return rHta768t;
            case 11:
                KLmcl kLmcl = (KLmcl) obj6;
                clnTCv2M clntcv2m4 = (clnTCv2M) obj5;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS10 = (PoseTrack_A9wpCYS) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((PoseTrack_jmuqr) obj).getClass();
                if (a9wpCYS10.EdgpIq(intValue10 & 1, (intValue10 & 17) != 16)) {
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(kLmcl, js2j1y.f6rOkeW);
                    gEATVw geatvw = gEATVw.f6rOkeW;
                    if (efpUr || EffectDef_kpF3wsvz.efpUr(kLmcl, geatvw)) {
                        a9wpCYS10.rinpGNjq6(515943295);
                        boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(kLmcl, geatvw);
                        PKZt48 pKZt482 = (PKZt48) MJlnE7.ul9uLJUM.getValue();
                        String Dcf7y = efpUr2 ? clntcv2m4.Dcf7y() : clntcv2m4.pFgXR();
                        boolean HFMOOd6dn3 = a9wpCYS10.HFMOOd6dn(bcoboemnl5) | a9wpCYS10.pCMOplmOO(efpUr2);
                        Object NypfFTf6 = a9wpCYS10.NypfFTf();
                        if (HFMOOd6dn3 || NypfFTf6 == ss1Var) {
                            NypfFTf6 = new C7hyY7nH4(2, bcoboemnl5, efpUr2);
                            a9wpCYS10.IlzY9q(NypfFTf6);
                        }
                        Timeline_UIHeku9.ezDzCv6(0, 16, efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, a9wpCYS10, (OeH2scV0n) NypfFTf6, pKZt482, Dcf7y, false);
                        a9wpCYS10.VqSO4Lt(false);
                    } else {
                        a9wpCYS10.rinpGNjq6(505678854);
                        a9wpCYS10.VqSO4Lt(false);
                    }
                } else {
                    a9wpCYS10.VIhQS3();
                }
                return rHta768t;
            case 12:
                QfjWaFuW1 qfjWaFuW1 = (igZqu) obj6;
                Uj7c5p uj7c5p = (Uj7c5p) obj5;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS11 = (PoseTrack_A9wpCYS) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (a9wpCYS11.EdgpIq(intValue11 & 1, (intValue11 & 17) != 16)) {
                    AudioDecodeAAC_Merged.pCMOplmOO((String) ((dLG4I) qfjWaFuW1).invoke(uj7c5p.ADIKda), null, ((Uj7c5p) bcoboemnl6.getValue()) == uj7c5p ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS11, 3072, 1010);
                } else {
                    a9wpCYS11.VIhQS3();
                }
                return rHta768t;
            case 13:
                clnTCv2M clntcv2m5 = (clnTCv2M) obj5;
                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) obj6;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj4;
                PoseTrack_A9wpCYS a9wpCYS12 = (PoseTrack_A9wpCYS) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((elyh0W) obj).getClass();
                if (a9wpCYS12.EdgpIq(intValue12 & 1, (intValue12 & 17) != 16)) {
                    EffectDef_dw.QVd7WzeM(oeH2scV0n5, MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(xxxbs8, 1.0f), TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), ((Boolean) bcoboemnl7.getValue()).booleanValue() ? clntcv2m5.jdDUde7s() : clntcv2m5.mnhdeYF(), EffectDef_a21.udFZ2CUi(), 0L, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, false, !((Boolean) bcoboemnl7.getValue()).booleanValue(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS12, 48, 0, 12272);
                } else {
                    a9wpCYS12.VIhQS3();
                }
                return rHta768t;
            case 14:
                return ul9uLJUM(obj, obj2, obj3);
            case 15:
                return pCMOplmOO(obj, obj2, obj3);
            case 16:
                return QVd7WzeM(obj, obj2, obj3);
            case 17:
                return ETXmI(obj, obj2, obj3);
            case 18:
                return yzolvGg(obj, obj2, obj3);
            case 19:
                return LyrUgTu(obj, obj2, obj3);
            case 20:
                return wZgCypW(obj, obj2, obj3);
            default:
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) obj6;
                String str6 = (String) obj5;
                YvXqB7ZX yvXqB7ZX = (YvXqB7ZX) obj4;
                String str7 = (String) obj;
                PoseTrack_A9wpCYS a9wpCYS13 = (PoseTrack_A9wpCYS) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                str7.getClass();
                if ((intValue13 & 6) == 0) {
                    intValue13 |= a9wpCYS13.HFMOOd6dn(str7) ? 4 : 2;
                }
                if (a9wpCYS13.EdgpIq(intValue13 & 1, (intValue13 & 19) != 18)) {
                    if (tXEfk3.ADIKda) {
                        a9wpCYS13.rinpGNjq6(-287715174);
                    } else {
                        a9wpCYS13.rinpGNjq6(-1394306917);
                        Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rj2oTU, a9wpCYS13, 384, 3);
                    }
                    a9wpCYS13.VqSO4Lt(false);
                    boolean equals = str7.equals(str6);
                    if (equals) {
                        xxxbs8 = androidx.compose.foundation.relocation.MediaCodec_X5PRUel.f6rOkeW(xxxbs8, yvXqB7ZX);
                    }
                    PoseTrack_wQ9Vct4zY.pCMOplmOO(str7, equals, xxxbs8, a9wpCYS13, intValue13 & 14);
                    tXEfk3.ADIKda = false;
                } else {
                    a9wpCYS13.VIhQS3();
                }
                return rHta768t;
        }
    }

    public /* synthetic */ EffectDef_yTfyK(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public /* synthetic */ EffectDef_yTfyK(Object obj, OeH2scV0n oeH2scV0n, Object obj2, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = oeH2scV0n;
        this.ETXmI = obj2;
    }
}
