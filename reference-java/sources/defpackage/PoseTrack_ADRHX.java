package defpackage;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.MediaCodec_iPX7E8r;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_ADRHX implements GDlMcAC {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_ADRHX(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        fz3a4 fz3a4Var;
        long f6rOkeW;
        long f6rOkeW2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ss1 ss1Var = FIgRr.f6rOkeW;
        Object obj4 = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS.rinpGNjq6(-756081143);
                stz05GaaK stz05gaak = (stz05GaaK) a9wpCYS.QVd7WzeM(MediaCodec_iPX7E8r.f6rOkeW);
                if (stz05gaak != null) {
                    a9wpCYS.rinpGNjq6(-1604682242);
                    a9wpCYS.VqSO4Lt(false);
                    fz3a4Var = null;
                } else {
                    a9wpCYS.rinpGNjq6(-1604549624);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == ss1Var) {
                        NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
                    }
                    fz3a4Var = (fz3a4) NypfFTf;
                    a9wpCYS.VqSO4Lt(false);
                }
                xxxBs8 l844Z = MediaCodec_X5PRUel.l844Z(Ag92vGOx1.f6rOkeW, fz3a4Var, stz05gaak, true, null, (OeH2scV0n) obj4);
                a9wpCYS.VqSO4Lt(false);
                return l844Z;
            case 1:
                boolean Ads_z = true;
                long j = ((FLGa5) obj).f6rOkeW;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= a9wpCYS2.UgSSdblux(j) ? 4 : 2;
                }
                if ((intValue & 19) == 18) {
                    Ads_z = false;
                }
                if (a9wpCYS2.EdgpIq(intValue & 1, Ads_z)) {
                    PoseTrack_nYRA3r.whjgU(((IBgmF) obj4).ezDzCv6, j, a9wpCYS2, (intValue << 3) & Token.DOT);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return rHta768t;
            case 2:
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if (a9wpCYS3.EdgpIq(1 & intValue2, (intValue2 & 17) != 16)) {
                    ((HZG6iE9) obj4).invoke(a9wpCYS3, 0);
                } else {
                    a9wpCYS3.VIhQS3();
                }
                return rHta768t;
            case 3:
                boolean z2 = true;
                utdB9 utdb9 = (utdB9) obj;
                PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Number) obj3).intValue();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= (intValue3 & 8) == 0 ? a9wpCYS4.HFMOOd6dn(utdb9) : a9wpCYS4.ADIKda(utdb9) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18) {
                    z2 = false;
                }
                if (a9wpCYS4.EdgpIq(intValue3 & 1, z2)) {
                    wbsb8.f6rOkeW(utdb9, null, TimelineKeyframeEngine.ezDzCv6, null, 0L, 0L, EffectDef_ahYTF0COw.ABtCvv(-999924215, new PoseTrack_hMEUaPL4p(7, (String) obj4), a9wpCYS4), a9wpCYS4, (intValue3 & 14) | 805306368);
                } else {
                    a9wpCYS4.VIhQS3();
                }
                return rHta768t;
            case 4:
                long j2 = ((FLGa5) obj).f6rOkeW;
                PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj2;
                int intValue4 = ((Number) obj3).intValue();
                if (a9wpCYS5.EdgpIq(intValue4 & 1, (intValue4 & 17) != 16)) {
                    DepthMeshTextureRenderer.w1oFEcp8.pCMOplmOO((Drawable) obj4, a9wpCYS5, 48);
                } else {
                    a9wpCYS5.VIhQS3();
                }
                return rHta768t;
            case 5:
                long j3 = ((FLGa5) obj).f6rOkeW;
                PoseTrack_A9wpCYS a9wpCYS6 = (PoseTrack_A9wpCYS) obj2;
                int intValue5 = ((Number) obj3).intValue();
                if (a9wpCYS6.EdgpIq(intValue5 & 1, (intValue5 & 17) != 16)) {
                    DepthMeshTextureRenderer.w1oFEcp8.ADIKda(((RemoteAction) obj4).getIcon(), a9wpCYS6, 48);
                } else {
                    a9wpCYS6.VIhQS3();
                }
                return rHta768t;
            case 6:
                xxxBs8 xxxbs8 = (xxxBs8) obj;
                PoseTrack_A9wpCYS a9wpCYS7 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                FfwSpBk ffwSpBk = (FfwSpBk) obj4;
                a9wpCYS7.rinpGNjq6(1980580247);
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS7.QVd7WzeM(RyRPy.pCMOplmOO);
                Object NypfFTf2 = a9wpCYS7.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(new YycEtMW9G(0L));
                    a9wpCYS7.IlzY9q(NypfFTf2);
                }
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
                boolean ADIKda = a9wpCYS7.ADIKda(ffwSpBk);
                Object NypfFTf3 = a9wpCYS7.NypfFTf();
                if (ADIKda || NypfFTf3 == ss1Var) {
                    NypfFTf3 = new NjTMcn(ffwSpBk, 20, bcoboemnl);
                    a9wpCYS7.IlzY9q(NypfFTf3);
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf3;
                boolean HFMOOd6dn = a9wpCYS7.HFMOOd6dn(rIs4oPKOG);
                Object NypfFTf4 = a9wpCYS7.NypfFTf();
                if (HFMOOd6dn || NypfFTf4 == ss1Var) {
                    NypfFTf4 = new PoseTrack_FNca4Px(rIs4oPKOG, bcoboemnl, 2);
                    a9wpCYS7.IlzY9q(NypfFTf4);
                }
                nHIu5uD nhiu5ud = D3ItXpw.f6rOkeW;
                xxxBs8 JYycKj = EffectDef_wMIEmhTEE.JYycKj(xxxbs8, new PoseTrack_IbB4BAgw(oeH2scV0n, (dLG4I) NypfFTf4));
                a9wpCYS7.VqSO4Lt(false);
                return JYycKj;
            case 7:
                PoseTrack_A9wpCYS a9wpCYS8 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS8.rinpGNjq6(1582736677);
                RIs4oPKOG rIs4oPKOG2 = (RIs4oPKOG) a9wpCYS8.QVd7WzeM(RyRPy.pCMOplmOO);
                Cx6aSDZpW cx6aSDZpW = (Cx6aSDZpW) a9wpCYS8.QVd7WzeM(RyRPy.QVd7WzeM);
                bf7HG bf7hg = (bf7HG) a9wpCYS8.QVd7WzeM(RyRPy.LyrUgTu);
                k9aSAXlAz k9asaxlaz = (k9aSAXlAz) obj4;
                boolean HFMOOd6dn2 = a9wpCYS8.HFMOOd6dn(k9asaxlaz) | a9wpCYS8.l844Z(bf7hg.ordinal());
                Object NypfFTf5 = a9wpCYS8.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf5 == ss1Var) {
                    NypfFTf5 = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz, bf7hg);
                    a9wpCYS8.IlzY9q(NypfFTf5);
                }
                k9aSAXlAz k9asaxlaz2 = (k9aSAXlAz) NypfFTf5;
                boolean HFMOOd6dn3 = a9wpCYS8.HFMOOd6dn(cx6aSDZpW) | a9wpCYS8.HFMOOd6dn(k9asaxlaz2);
                Object NypfFTf6 = a9wpCYS8.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf6 == ss1Var) {
                    lgwbZ1J lgwbz1j = k9asaxlaz2.f6rOkeW;
                    lCFmWy0v lcfmwy0v = lgwbz1j.UgSSdblux;
                    ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                    if (zSYDwg6 == null) {
                        zSYDwg6 = ZSYDwg6.yzolvGg;
                    }
                    guTeYB guteyb = lgwbz1j.ul9uLJUM;
                    int i2 = guteyb != null ? guteyb.f6rOkeW : 0;
                    WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
                    NypfFTf6 = ((YrPbMf) cx6aSDZpW).whjgU(lcfmwy0v, zSYDwg6, i2, wBBd5wyS != null ? wBBd5wyS.f6rOkeW : 65535);
                    a9wpCYS8.IlzY9q(NypfFTf6);
                }
                de0C1i de0c1i = (de0C1i) NypfFTf6;
                Object NypfFTf7 = a9wpCYS8.NypfFTf();
                Object obj5 = NypfFTf7;
                if (NypfFTf7 == ss1Var) {
                    Object value = de0c1i.getValue();
                    LIdt9T lIdt9T = new LIdt9T();
                    lIdt9T.f6rOkeW = bf7hg;
                    lIdt9T.whjgU = rIs4oPKOG2;
                    lIdt9T.ezDzCv6 = cx6aSDZpW;
                    lIdt9T.ul9uLJUM = k9asaxlaz;
                    lIdt9T.l844Z = value;
                    f6rOkeW2 = TZaOsS.f6rOkeW(k9asaxlaz, rIs4oPKOG2, cx6aSDZpW, TZaOsS.f6rOkeW, 1);
                    lIdt9T.UgSSdblux = f6rOkeW2;
                    a9wpCYS8.IlzY9q(lIdt9T);
                    obj5 = lIdt9T;
                }
                LIdt9T lIdt9T2 = (LIdt9T) obj5;
                Object value2 = de0c1i.getValue();
                if (bf7hg != lIdt9T2.f6rOkeW || !EffectDef_kpF3wsvz.efpUr(rIs4oPKOG2, lIdt9T2.whjgU) || !EffectDef_kpF3wsvz.efpUr(cx6aSDZpW, lIdt9T2.ezDzCv6) || !EffectDef_kpF3wsvz.efpUr(k9asaxlaz2, lIdt9T2.ul9uLJUM) || !EffectDef_kpF3wsvz.efpUr(value2, lIdt9T2.l844Z)) {
                    lIdt9T2.f6rOkeW = bf7hg;
                    lIdt9T2.whjgU = rIs4oPKOG2;
                    lIdt9T2.ezDzCv6 = cx6aSDZpW;
                    lIdt9T2.ul9uLJUM = k9asaxlaz2;
                    lIdt9T2.l844Z = value2;
                    f6rOkeW = TZaOsS.f6rOkeW(k9asaxlaz2, rIs4oPKOG2, cx6aSDZpW, TZaOsS.f6rOkeW, 1);
                    lIdt9T2.UgSSdblux = f6rOkeW;
                }
                boolean ADIKda2 = a9wpCYS8.ADIKda(lIdt9T2);
                Object NypfFTf8 = a9wpCYS8.NypfFTf();
                if (ADIKda2 || NypfFTf8 == ss1Var) {
                    NypfFTf8 = new PoseTrack_YaAnWTbN(13, lIdt9T2);
                    a9wpCYS8.IlzY9q(NypfFTf8);
                }
                xxxBs8 whjgU = androidx.compose.ui.layout.MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, (GDlMcAC) NypfFTf8);
                a9wpCYS8.VqSO4Lt(false);
                return whjgU;
            case 8:
                xxxBs8 xxxbs82 = (xxxBs8) obj;
                PoseTrack_A9wpCYS a9wpCYS9 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS9.rinpGNjq6(-1498516085);
                xrwK4I BeCsUfuE = EffectDef_t4.BeCsUfuE(L3RpaCgi.AAWjF6fH, a9wpCYS9);
                xrwK4I BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.ETXmI, a9wpCYS9);
                makpzB makpzb = (makpzB) obj4;
                UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
                Object ezDzCv6 = makpzb.ezDzCv6();
                DataModel_V5wTnZ v5wTnZ = makpzb.ul9uLJUM;
                boolean booleanValue = ((Boolean) ezDzCv6).booleanValue();
                a9wpCYS9.rinpGNjq6(-1553362193);
                float f = booleanValue ? 1.0f : 0.8f;
                a9wpCYS9.VqSO4Lt(false);
                Float valueOf = Float.valueOf(f);
                boolean booleanValue2 = ((Boolean) v5wTnZ.getValue()).booleanValue();
                a9wpCYS9.rinpGNjq6(-1553362193);
                float f2 = booleanValue2 ? 1.0f : 0.8f;
                a9wpCYS9.VqSO4Lt(false);
                Float valueOf2 = Float.valueOf(f2);
                makpzb.UgSSdblux();
                a9wpCYS9.rinpGNjq6(386845748);
                a9wpCYS9.VqSO4Lt(false);
                lmSQ2x ezDzCv62 = SQUvBp.ezDzCv6(makpzb, valueOf, valueOf2, BeCsUfuE, uXKMcjV, a9wpCYS9, 196608);
                boolean booleanValue3 = ((Boolean) makpzb.ezDzCv6()).booleanValue();
                a9wpCYS9.rinpGNjq6(2073045083);
                float f3 = booleanValue3 ? 1.0f : 0.0f;
                a9wpCYS9.VqSO4Lt(false);
                Float valueOf3 = Float.valueOf(f3);
                boolean booleanValue4 = ((Boolean) v5wTnZ.getValue()).booleanValue();
                a9wpCYS9.rinpGNjq6(2073045083);
                float f4 = booleanValue4 ? 1.0f : 0.0f;
                a9wpCYS9.VqSO4Lt(false);
                Float valueOf4 = Float.valueOf(f4);
                makpzb.UgSSdblux();
                a9wpCYS9.rinpGNjq6(-281714272);
                a9wpCYS9.VqSO4Lt(false);
                xxxBs8 whjgU2 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.whjgU(xxxbs82, ((Number) ezDzCv62.K9OlLG.getValue()).floatValue(), ((Number) ezDzCv62.K9OlLG.getValue()).floatValue(), ((Number) SQUvBp.ezDzCv6(makpzb, valueOf3, valueOf4, BeCsUfuE2, uXKMcjV, a9wpCYS9, 196608).K9OlLG.getValue()).floatValue(), TimelineKeyframeEngine.ezDzCv6, null, 131064);
                a9wpCYS9.VqSO4Lt(false);
                return whjgU2;
            case 9:
                PoseTrack_A9wpCYS a9wpCYS10 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS10.rinpGNjq6(788931215);
                zJauPX zjaupx = (zJauPX) obj4;
                boolean HFMOOd6dn4 = a9wpCYS10.HFMOOd6dn(zjaupx);
                Object NypfFTf9 = a9wpCYS10.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf9 == ss1Var) {
                    NypfFTf9 = new tAmSZuX04(zjaupx);
                    a9wpCYS10.IlzY9q(NypfFTf9);
                }
                tAmSZuX04 tamszux04 = (tAmSZuX04) NypfFTf9;
                a9wpCYS10.VqSO4Lt(false);
                return tamszux04;
            case 10:
                PoseTrack_A9wpCYS a9wpCYS11 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS11.rinpGNjq6(-1608161351);
                dLG4I dlg4i = (dLG4I) obj4;
                boolean HFMOOd6dn5 = a9wpCYS11.HFMOOd6dn(dlg4i);
                Object NypfFTf10 = a9wpCYS11.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf10 == ss1Var) {
                    NypfFTf10 = new e4ZQQxy(dlg4i);
                    a9wpCYS11.IlzY9q(NypfFTf10);
                }
                e4ZQQxy e4zqqxy = (e4ZQQxy) NypfFTf10;
                a9wpCYS11.VqSO4Lt(false);
                return e4zqqxy;
            default:
                PoseTrack_A9wpCYS a9wpCYS12 = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS12.rinpGNjq6(-1415685722);
                q5Ppg q5ppg = (q5Ppg) obj4;
                boolean HFMOOd6dn6 = a9wpCYS12.HFMOOd6dn(q5ppg);
                Object NypfFTf11 = a9wpCYS12.NypfFTf();
                if (HFMOOd6dn6 || NypfFTf11 == ss1Var) {
                    NypfFTf11 = new yXMm5Yuy(q5ppg);
                    a9wpCYS12.IlzY9q(NypfFTf11);
                }
                yXMm5Yuy yxmm5yuy = (yXMm5Yuy) NypfFTf11;
                a9wpCYS12.VqSO4Lt(false);
                return yxmm5yuy;
        }
    }
}
