package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_fy48f implements GDlMcAC {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ clnTCv2M ETXmI;
    public final /* synthetic */ dLG4I QVd7WzeM;

    public /* synthetic */ Graphics_fy48f(String str, dLG4I dlg4i, clnTCv2M clntcv2m, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = clntcv2m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x034c, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r14.NypfFTf(), java.lang.Integer.valueOf(r5)) == false) goto L88;
     */
    @Override // defpackage.GDlMcAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        String str;
        Iterator it;
        Object obj4;
        int i;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        xxxBs8 xxxbs8;
        String str2;
        int i2;
        int i3;
        boolean Ads_z;
        boolean z2;
        int i4 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj5 = FIgRr.f6rOkeW;
        int i5 = 48;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        clnTCv2M clntcv2m = this.ETXmI;
        dLG4I dlg4i = this.QVd7WzeM;
        String str3 = this.AAWjF6fH;
        switch (i4) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                ((Integer) obj3).getClass();
                ((TLID7F) obj).getClass();
                xxxBs8 VqSO4Lt = MediaCodec_X5PRUel.VqSO4Lt(EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS)), 12.0f, 4.0f, 12.0f, 12.0f);
                int i6 = 6;
                wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, VqSO4Lt);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                a9wpCYS.rinpGNjq6(-1290833596);
                Iterator it2 = T8sVV.f6rOkeW.iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    boolean equals = str3.equals(str4);
                    str4.getClass();
                    Handler handler = MevgZs4ba.f6rOkeW;
                    Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                    boolean ADIKda = a9wpCYS.ADIKda(context) | a9wpCYS.HFMOOd6dn(str4);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf == obj5) {
                        NypfFTf = new gqaBz(context, str4, null, 1);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    Bitmap bitmap = (Bitmap) EffectDef_lpDEzQ097.jFnKp(null, str4, (HZG6iE9) NypfFTf, a9wpCYS, i6).getValue();
                    boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bitmap);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn || NypfFTf2 == obj5) {
                        Object d1cbl = bitmap != null ? new Graphics_d1CbL(bitmap) : null;
                        a9wpCYS.IlzY9q(d1cbl);
                        NypfFTf2 = d1cbl;
                    }
                    Graphics_d1CbL d1cbl2 = (Graphics_d1CbL) NypfFTf2;
                    NcUaWNd ncUaWNd = DepthMeshTextureRenderer.kYyJL6z;
                    xxxBs8 rj2oTU = K1RHrz.rj2oTU(ag92vGOx1, 72.0f);
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.HFMOOd6dn(str4);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf3 == obj5) {
                        NypfFTf3 = new p7OO9Q(dlg4i, str4, 1);
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    xxxBs8 HFMOOd6dn3 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(rj2oTU, false, null, null, (OeH2scV0n) NypfFTf3, 15);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS, i5);
                    int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn3);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS.w1oFEcp8) {
                        str = str3;
                        break;
                    } else {
                        str = str3;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH2);
                    xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 64.0f), kw71SC.f6rOkeW(25));
                    if (d1cbl2 == null) {
                        i = 25;
                        b4nhmkOZi = b4nhmkOZi5;
                        it = it2;
                        obj4 = obj5;
                        xxxbs8 = androidx.compose.foundation.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, new JBZ1R(0L, 9187343241974906880L, null, oq9Xze3p.w1oFEcp8(new FLGa5(XcKdE5p6S.O6GpiiET), new FLGa5(XcKdE5p6S.K9OlLG))));
                    } else {
                        it = it2;
                        obj4 = obj5;
                        i = 25;
                        b4nhmkOZi = b4nhmkOZi5;
                        xxxbs8 = ag92vGOx1;
                    }
                    xxxBs8 l844Z = kYyJL6z.l844Z(xxxbs8).l844Z(equals ? EffectDef_rFNUJbAal.K9OlLG(ag92vGOx1, 2.0f, XcKdE5p6S.LjzdkTaiR, kw71SC.f6rOkeW(i)) : ag92vGOx1);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg3);
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
                    if (d1cbl2 != null) {
                        a9wpCYS.rinpGNjq6(-861678890);
                        str2 = str4;
                        i2 = 3;
                        i3 = 6;
                        Timeline_an1.AAWjF6fH(d1cbl2, str2, EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6, kw71SC.f6rOkeW(i)), pK9WRK.f6rOkeW, a9wpCYS, 24576, 232);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        str2 = str4;
                        i2 = 3;
                        i3 = 6;
                        a9wpCYS.rinpGNjq6(-861219408);
                        wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 36.0f), kw71SC.f6rOkeW(50)), FLGa5.ezDzCv6(FLGa5.l844Z, 0.35f), EffectDef_vg0.l844Z), a9wpCYS, 0);
                        a9wpCYS.VqSO4Lt(false);
                    }
                    a9wpCYS.VqSO4Lt(true);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 4.0f));
                    PoseTrack_SOH0xex.whjgU(clntcv2m.Zy8sLeM(str2), null, equals ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(9), null, equals ? ZSYDwg6.K9OlLG : ZSYDwg6.LyrUgTu, null, 0L, new SZcY8lIx(i2), 0L, 0, false, 2, 0, null, null, a9wpCYS, 24576, 24576, 244650);
                    a9wpCYS.VqSO4Lt(true);
                    i6 = i3;
                    str3 = str;
                    it2 = it;
                    obj5 = obj4;
                    i5 = 48;
                }
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                break;
            default:
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                hZG6iE9.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS2.ADIKda(hZG6iE9) ? 4 : 2;
                }
                int i7 = intValue;
                if (!a9wpCYS2.EdgpIq(i7 & 1, (i7 & 19) != 18)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6, PoseTrack_NsY7FF5b.whjgU, kw71SC.whjgU(12.0f)), 14.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 10);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                    int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, f6rOkeW3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, yzolvGg4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi9);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi10, hnbcH4);
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_L2rF0s4.rDKpR1(), null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), PoseTrack_NsY7FF5b.ul9uLJUM, a9wpCYS2, 3504, 0);
                    PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    int hashCode5 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, layoutWeightElement);
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi7, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi8, yzolvGg5);
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS3, hashCode5, b4nhmkOZi9);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi10, hnbcH5);
                    if (str3.length() == 0) {
                        a9wpCYS3.rinpGNjq6(-234131064);
                        PoseTrack_SOH0xex.whjgU(clntcv2m.ExF0wo(), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                        a9wpCYS3 = a9wpCYS3;
                        Ads_z = false;
                    } else {
                        Ads_z = false;
                        a9wpCYS3.rinpGNjq6(-249808415);
                    }
                    a9wpCYS3.VqSO4Lt(Ads_z);
                    hZG6iE9.invoke(a9wpCYS3, Integer.valueOf(i7 & 14));
                    a9wpCYS3.VqSO4Lt(true);
                    if (str3.length() > 0) {
                        a9wpCYS3.rinpGNjq6(635154811);
                        boolean HFMOOd6dn4 = a9wpCYS3.HFMOOd6dn(dlg4i);
                        Object NypfFTf4 = a9wpCYS3.NypfFTf();
                        if (HFMOOd6dn4 || NypfFTf4 == obj5) {
                            NypfFTf4 = new NDgmBkj(dlg4i, 18);
                            a9wpCYS3.IlzY9q(NypfFTf4);
                        }
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        EffectDef_ts0.ADIKda((OeH2scV0n) NypfFTf4, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(-2133888562, new EffectDef_ZiYWu(7, clntcv2m), a9wpCYS3), a9wpCYS4, 1572864, 62);
                        a9wpCYS3 = a9wpCYS4;
                        z2 = false;
                    } else {
                        z2 = false;
                        a9wpCYS3.rinpGNjq6(619259995);
                    }
                    a9wpCYS3.VqSO4Lt(z2);
                    a9wpCYS3.VqSO4Lt(true);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
