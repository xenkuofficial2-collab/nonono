package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_M5fnhTK {
    public static final jtMa5 f6rOkeW = new jtMa5(PoseTrack_h3ukQ.qLct9R1Ik);

    /* JADX WARN: Removed duplicated region for block: B:102:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(luC5pdV luc5pdv, OeH2scV0n oeH2scV0n, Eq1ja eq1ja, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        OeH2scV0n oeH2scV0n2;
        Eq1ja eq1ja2;
        int i4;
        OeH2scV0n oeH2scV0n3;
        d1j8kzvbl v1apS;
        String str;
        int i5;
        PoseTrack_T9qRd t9qRd;
        bf7HG bf7hg;
        int i6;
        luC5pdV luc5pdv2 = luc5pdv;
        a9wpCYS.tGbU5au(-1772091631);
        int i7 = 2;
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(luc5pdv2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int Ads_i8 = i2 & 2;
        if (Ads_i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            oeH2scV0n2 = oeH2scV0n;
            i3 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 32 : 16;
            if ((i & 384) != 0) {
                eq1ja2 = eq1ja;
                i3 |= a9wpCYS.HFMOOd6dn(eq1ja2) ? 256 : Token.CATCH;
            } else {
                eq1ja2 = eq1ja;
            }
            if ((i & 3072) == 0) {
                i3 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
            }
            i4 = i3;
            boolean Ads_z = true;
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 1171) == 1170)) {
                a9wpCYS.VIhQS3();
                oeH2scV0n3 = oeH2scV0n2;
            } else {
                OeH2scV0n oeH2scV0n4 = Ads_i8 != 0 ? null : oeH2scV0n2;
                View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                String str2 = (String) a9wpCYS.QVd7WzeM(f6rOkeW);
                bf7HG bf7hg2 = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
                obTvKK6 nxY6Wnl = Timeline_lEaEuxc.nxY6Wnl(a9wpCYS);
                bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(i5TUgJER, a9wpCYS);
                Object[] objArr = new Object[0];
                Object NypfFTf = a9wpCYS.NypfFTf();
                Object obj = FIgRr.f6rOkeW;
                if (NypfFTf == obj) {
                    NypfFTf = PoseTrack_h3ukQ.rj2oTU;
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                UUID uuid = (UUID) MediaCodec_L8WylxF6.K9OlLG(objArr, (OeH2scV0n) NypfFTf, a9wpCYS);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == obj) {
                    str = str2;
                    PoseTrack_T9qRd t9qRd2 = new PoseTrack_T9qRd(oeH2scV0n4, eq1ja2, str, view, rIs4oPKOG, luc5pdv2, uuid);
                    luc5pdv2 = luc5pdv2;
                    Ads_z = true;
                    t9qRd2.QVd7WzeM(nxY6Wnl, new PoseTrack_I5TUgJER(new PoseTrack_yDcdHD8C(t9qRd2, i7, nxY6Wnl2), true, -297523940));
                    a9wpCYS.IlzY9q(t9qRd2);
                    NypfFTf2 = t9qRd2;
                } else {
                    str = str2;
                }
                PoseTrack_T9qRd t9qRd3 = (PoseTrack_T9qRd) NypfFTf2;
                boolean ADIKda = a9wpCYS.ADIKda(t9qRd3);
                int UI_i9 = i4 & Token.DOT;
                int i10 = i4 & 896;
                boolean HFMOOd6dn = ADIKda | (UI_i9 == 32 ? Ads_z : false) | (i10 == 256 ? Ads_z : false) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.l844Z(bf7hg2.ordinal());
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf3 == obj) {
                    i5 = i4;
                    t9qRd = t9qRd3;
                    Object ql9S8cx = new Ql9S8cx(t9qRd, oeH2scV0n4, eq1ja, str, bf7hg2);
                    a9wpCYS.IlzY9q(ql9S8cx);
                    NypfFTf3 = ql9S8cx;
                } else {
                    i5 = i4;
                    t9qRd = t9qRd3;
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(t9qRd, (dLG4I) NypfFTf3, a9wpCYS);
                boolean ADIKda2 = a9wpCYS.ADIKda(t9qRd) | (UI_i9 == 32 ? Ads_z : false) | (i10 == 256 ? Ads_z : false) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.l844Z(bf7hg2.ordinal());
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (ADIKda2 || NypfFTf4 == obj) {
                    Object vtyvg7 = new vTYvG7(t9qRd, oeH2scV0n4, eq1ja, str, bf7hg2);
                    bf7hg = bf7hg2;
                    a9wpCYS.IlzY9q(vtyvg7);
                    NypfFTf4 = vtyvg7;
                } else {
                    bf7hg = bf7hg2;
                }
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf4, a9wpCYS);
                int i11 = 4;
                boolean ADIKda3 = a9wpCYS.ADIKda(t9qRd) | ((i5 & 14) == 4 ? Ads_z : false);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf5 == obj) {
                    NypfFTf5 = new PoseTrack_SFHymAY(t9qRd, i11, luc5pdv2);
                    a9wpCYS.IlzY9q(NypfFTf5);
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(luc5pdv2, (dLG4I) NypfFTf5, a9wpCYS);
                boolean ADIKda4 = a9wpCYS.ADIKda(t9qRd);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (ADIKda4 || NypfFTf6 == obj) {
                    NypfFTf6 = new YxwFqnhGZ(t9qRd, null, 5);
                    a9wpCYS.IlzY9q(NypfFTf6);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf6, t9qRd);
                boolean ADIKda5 = a9wpCYS.ADIKda(t9qRd);
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                if (ADIKda5 || NypfFTf7 == obj) {
                    i6 = 0;
                    NypfFTf7 = new sqsQ7(t9qRd, 0);
                    a9wpCYS.IlzY9q(NypfFTf7);
                } else {
                    i6 = 0;
                }
                xxxBs8 ul9uLJUM = MediaCodec_X5PRUel.ul9uLJUM(Ag92vGOx1.f6rOkeW, (dLG4I) NypfFTf7);
                boolean ADIKda6 = a9wpCYS.ADIKda(t9qRd) | a9wpCYS.l844Z(bf7hg.ordinal());
                Object NypfFTf8 = a9wpCYS.NypfFTf();
                if (ADIKda6 || NypfFTf8 == obj) {
                    NypfFTf8 = new khcldSlN(t9qRd, i6, bf7hg);
                    a9wpCYS.IlzY9q(NypfFTf8);
                }
                BrWb7v brWb7v = (BrWb7v) NypfFTf8;
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ul9uLJUM);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n5);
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
                a9wpCYS.VqSO4Lt(Ads_z);
                oeH2scV0n3 = oeH2scV0n4;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new n3Ge8eMp(luc5pdv2, oeH2scV0n3, eq1ja, i5TUgJER, i, i2);
                return;
            }
            return;
        }
        oeH2scV0n2 = oeH2scV0n;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        boolean z2 = true;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final boolean whjgU(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
