package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.playback.FrameStepManager;
import java.Ads_io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_ts0 {
    public static final ba1 HFMOOd6dn;
    public static final ba1 UgSSdblux;
    public static Context f6rOkeW;
    public static final ba1 l844Z;
    public static final ba1 pCMOplmOO;
    public static PKZt48 qLct9R1Ik;
    public static PKZt48 rj2oTU;
    public static final ba1 ul9uLJUM;
    public static volatile int whjgU;
    public static final PoseTrack_I5TUgJER ezDzCv6 = new PoseTrack_I5TUgJER(new EffectDef_XjXER(4), false, -462955438);
    public static final uho1HVB ADIKda = new uho1HVB(false);
    public static final uho1HVB AAWjF6fH = new uho1HVB(true);
    public static final String[] QVd7WzeM = {"text/*", "application/csv", "application/vnd.ms-excel", "application/octet-stream"};
    public static final NAQmzX ETXmI = new NAQmzX(1.164f, 16.0f, 1.596f, -0.392f, -0.813f, 2.017f);
    public static final NAQmzX yzolvGg = new NAQmzX(1.164f, 16.0f, 1.793f, -0.213f, -0.533f, 2.112f);
    public static final NAQmzX LyrUgTu = new NAQmzX(1.0f, TimelineKeyframeEngine.ezDzCv6, 1.402f, -0.344f, -0.714f, 1.772f);
    public static final NAQmzX wZgCypW = new NAQmzX(1.0f, TimelineKeyframeEngine.ezDzCv6, 1.5748f, -0.1873f, -0.4681f, 1.8556f);
    public static final a9 K9OlLG = new a9(28);
    public static final ak0 VqSO4Lt = new ak0(11);

    static {
        int i = 3;
        ul9uLJUM = new ba1("COMPLETING_ALREADY", i);
        l844Z = new ba1("COMPLETING_WAITING_CHILDREN", i);
        UgSSdblux = new ba1("COMPLETING_RETRY", i);
        HFMOOd6dn = new ba1("TOO_LATE_TO_CANCEL", i);
        pCMOplmOO = new ba1("SEALED", i);
    }

    public static final PoseTrack_fPHcPXCO A05T2PMh(Skjdi skjdi) {
        if (!(skjdi instanceof LpWftIoY)) {
            return new PoseTrack_fPHcPXCO(1, skjdi);
        }
        PoseTrack_fPHcPXCO AAWjF6fH2 = ((LpWftIoY) skjdi).AAWjF6fH();
        if (AAWjF6fH2 != null) {
            if (!AAWjF6fH2.wG8XtF()) {
                AAWjF6fH2 = null;
            }
            if (AAWjF6fH2 != null) {
                return AAWjF6fH2;
            }
        }
        return new PoseTrack_fPHcPXCO(2, skjdi);
    }

    public static final void AAWjF6fH(xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n, boolean Ads_z, QSmcwHoKz qSmcwHoKz, dMxuUsHB dmxuushb, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        FrameStepManager.observeFrameStepMode();
        a9wpCYS.tGbU5au(-1134296466);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(dmxuushb) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(null) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            a9wpCYS.rinpGNjq6(977045485);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf;
            a9wpCYS.VqSO4Lt(false);
            tJZwnV tjzwnv = Foxmjk.f6rOkeW;
            xxxBs8 l844Z2 = xxxbs8.l844Z(MinimumInteractiveModifier.f6rOkeW);
            float f = EffectDef_kpF3wsvz.rj2oTU;
            long ezDzCv62 = EffectDef_ahYTF0COw.ezDzCv6(EffectDef_kpF3wsvz.rGxYDgGQl + f + f, 40.0f);
            FillElement fillElement = K1RHrz.f6rOkeW;
            xxxBs8 l844Z3 = EffectDef_t4.l844Z(FrameStepManager.attachClickModifier(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.K9OlLG(l844Z2, Z6fZ8Q.whjgU(ezDzCv62), Z6fZ8Q.f6rOkeW(ezDzCv62)), qSmcwHoKz), Ads_z ? dmxuushb.f6rOkeW : dmxuushb.ezDzCv6, qSmcwHoKz), fz3a4Var, Jw7CVvN.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, 7, false), Ads_z, new wiscaxPx(0), oeH2scV0n, 8));
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, l844Z3);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            EffectDef_gFtJR2g0.ezDzCv6(v9PYFr2V.UgSSdblux(Ads_z ? dmxuushb.whjgU : dmxuushb.ul9uLJUM, Ucrd6dHCp.f6rOkeW), i5TUgJER, a9wpCYS, ((i3 >> 15) & Token.DOT) | 8);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new mfQtOocA6(xxxbs8, oeH2scV0n, Ads_z, qSmcwHoKz, dmxuushb, i5TUgJER, i);
        }
    }

    public static ZSYDwg6 ABtCvv() {
        return ZSYDwg6.LyrUgTu;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, boolean Ads_z, dMxuUsHB dmxuushb, QSmcwHoKz qSmcwHoKz, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        xxxBs8 xxxbs82;
        int i4;
        boolean z2;
        int i5;
        dMxuUsHB dmxuushb2;
        xxxBs8 xxxbs83;
        boolean z3;
        QSmcwHoKz qSmcwHoKz2;
        d1j8kzvbl v1apS;
        float f;
        long j;
        int i6;
        boolean Ads_z4;
        int i7;
        QSmcwHoKz f6rOkeW2;
        xxxBs8 xxxbs84;
        boolean z5;
        a9wpCYS.tGbU5au(1413012038);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int Ads_i8 = i2 & 2;
        if (Ads_i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = Ads_z;
                i3 |= a9wpCYS.pCMOplmOO(z2) ? 256 : Token.CATCH;
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i5 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i5 = 90112 | i3;
                }
                if ((1572864 & i) == 0) {
                    i5 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
                }
                if (a9wpCYS.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
                    a9wpCYS.nRQYckxJL();
                    if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                        xxxBs8 xxxbs85 = Ads_i8 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                        boolean z6 = i4 == 0 ? z2 : true;
                        long j2 = ((FLGa5) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                        AuZolZg1 auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                        dMxuUsHB dmxuushb3 = auZolZg1.rinpGNjq6;
                        if (dmxuushb3 == null) {
                            long j3 = FLGa5.ETXmI;
                            long ezDzCv62 = FLGa5.ezDzCv6(j2, 0.38f);
                            f = 0.38f;
                            dmxuushb3 = new dMxuUsHB(j3, j2, j3, ezDzCv62);
                            j = j2;
                            auZolZg1.rinpGNjq6 = dmxuushb3;
                        } else {
                            f = 0.38f;
                            j = j2;
                        }
                        long j4 = dmxuushb3.whjgU;
                        if (FLGa5.ul9uLJUM(j4, j)) {
                            i6 = -465921;
                            Ads_z4 = z6;
                        } else {
                            long ezDzCv63 = FLGa5.ezDzCv6(j, f);
                            i6 = -465921;
                            Ads_z4 = z6;
                            long j5 = dmxuushb3.f6rOkeW;
                            long j6 = dmxuushb3.ezDzCv6;
                            long j7 = j != 16 ? j : j4;
                            if (ezDzCv63 == 16) {
                                ezDzCv63 = dmxuushb3.ul9uLJUM;
                            }
                            dmxuushb3 = new dMxuUsHB(j5, j7, j6, ezDzCv63);
                        }
                        i7 = i5 & i6;
                        f6rOkeW2 = dFlWMLlNw.f6rOkeW(EffectDef_kpF3wsvz.qLct9R1Ik, a9wpCYS);
                        xxxbs84 = xxxbs85;
                        dmxuushb2 = dmxuushb3;
                        z5 = Ads_z4;
                    } else {
                        a9wpCYS.VIhQS3();
                        dmxuushb2 = dmxuushb;
                        i7 = i5 & (-465921);
                        xxxbs84 = xxxbs82;
                        z5 = z2;
                        f6rOkeW2 = qSmcwHoKz;
                    }
                    a9wpCYS.qLct9R1Ik();
                    int UI_i9 = i7 << 3;
                    AAWjF6fH(xxxbs84, oeH2scV0n, z5, f6rOkeW2, dmxuushb2, i5TUgJER, a9wpCYS, ((i7 >> 3) & 14) | (UI_i9 & Token.DOT) | (i7 & 896) | (UI_i9 & 458752) | (i7 & 3670016));
                    qSmcwHoKz2 = f6rOkeW2;
                    z3 = z5;
                    xxxbs83 = xxxbs84;
                } else {
                    a9wpCYS.VIhQS3();
                    dmxuushb2 = dmxuushb;
                    xxxbs83 = xxxbs82;
                    z3 = z2;
                    qSmcwHoKz2 = qSmcwHoKz;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new khF5iL(oeH2scV0n, xxxbs83, z3, dmxuushb2, qSmcwHoKz2, i5TUgJER, i, i2);
                    return;
                }
                return;
            }
            z2 = Ads_z;
            if ((i & 3072) == 0) {
            }
            i5 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (a9wpCYS.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        xxxbs82 = xxxbs8;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = Ads_z;
        if ((i & 3072) == 0) {
        }
        i5 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (a9wpCYS.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final iYGErAw52 BeCsUfuE(WPeoRG wPeoRG) {
        if ((wPeoRG.QVd7WzeM & 2) != 0) {
            if (wPeoRG instanceof iYGErAw52) {
                return (iYGErAw52) wPeoRG;
            }
            if (wPeoRG instanceof QHaOL) {
                WPeoRG wPeoRG2 = ((QHaOL) wPeoRG).kYyJL6z;
                while (wPeoRG2 != 0) {
                    if (wPeoRG2 instanceof iYGErAw52) {
                        return (iYGErAw52) wPeoRG2;
                    }
                    wPeoRG2 = (!(wPeoRG2 instanceof QHaOL) || (wPeoRG2.QVd7WzeM & 2) == 0) ? wPeoRG2.LyrUgTu : ((QHaOL) wPeoRG2).kYyJL6z;
                }
            }
        }
        return null;
    }

    public static final void CaRhJh1(sBrs9isV1 sbrs9isv1) {
        c9yJgA c9yjga;
        MKA2OqNGg tGbU5au = tGbU5au(sbrs9isv1);
        if (tGbU5au.efpUr || (c9yjga = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(tGbU5au)).DeqBrqJkz) == null) {
            return;
        }
        c9yjga.ul9uLJUM.f6rOkeW.JDp16(tGbU5au.AAWjF6fH, new pT1JkEEf(c9yjga, tGbU5au));
    }

    public static final void DeqBrqJkz(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AudioDecodeAAC_Merged.yzolvGg(th, th2);
            }
        }
    }

    public static final void ETXmI(Object obj, int i, YUeN5ejVD yUeN5ejVD, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        a9wpCYS.tGbU5au(872548579);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.l844Z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(yUeN5ejVD) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(yUeN5ejVD);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = new PoseTrack_Zfyyh2riz(obj, yUeN5ejVD);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_Zfyyh2riz zfyyh2riz = (PoseTrack_Zfyyh2riz) NypfFTf;
            zfyyh2riz.ezDzCv6 = i;
            DataModel_V5wTnZ v5wTnZ = zfyyh2riz.HFMOOd6dn;
            GYt7G gYt7G = P67xYTz0y.f6rOkeW;
            PoseTrack_Zfyyh2riz zfyyh2riz2 = (PoseTrack_Zfyyh2riz) a9wpCYS.QVd7WzeM(gYt7G);
            pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z2 = kYyJL6z != null ? kYyJL6z.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
            try {
                if (zfyyh2riz2 != ((PoseTrack_Zfyyh2riz) v5wTnZ.getValue())) {
                    v5wTnZ.setValue(zfyyh2riz2);
                    if (zfyyh2riz.ul9uLJUM > 0) {
                        PoseTrack_Zfyyh2riz zfyyh2riz3 = zfyyh2riz.l844Z;
                        if (zfyyh2riz3 != null) {
                            zfyyh2riz3.whjgU();
                        }
                        if (zfyyh2riz2 != null) {
                            zfyyh2riz2.f6rOkeW();
                        } else {
                            zfyyh2riz2 = null;
                        }
                        zfyyh2riz.l844Z = zfyyh2riz2;
                    }
                }
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z2);
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(zfyyh2riz);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf2 == obj2) {
                    NypfFTf2 = new knpFlr2(13, zfyyh2riz);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(zfyyh2riz, (dLG4I) NypfFTf2, a9wpCYS);
                EffectDef_gFtJR2g0.ezDzCv6(gYt7G.f6rOkeW(zfyyh2riz), i5TUgJER, a9wpCYS, ((i3 >> 6) & Token.DOT) | 8);
            } catch (Throwable th) {
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z2);
                throw th;
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vIJXVK(obj, i, yUeN5ejVD, i5TUgJER, i2);
        }
    }

    public static final PKZt48 EdgpIq() {
        PKZt48 pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FileUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(9.0f, 16.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(-6.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.ADIKda(-7.0f, -7.0f);
        ol8hshfc.ADIKda(-7.0f, 7.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 5.0f, 18.0f, 14.0f, 2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 20.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rj2oTU = whjgU2;
        return whjgU2;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void HFMOOd6dn(defpackage.Model3D_eCfmV r55, defpackage.AQxJ86p36 r56, java.lang.String r57, java.util.Map r58, defpackage.ljNPIuUHy r59, long UI_r60, long r62, int r64, defpackage.dLG4I r65, defpackage.PoseTrack_A9wpCYS r66, int r67) {
        /*
            Method dump skipped, instructions count: 2426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_ts0.HFMOOd6dn(Model3D_eCfmV, AQxJ86p36, java.lang.String, java.util.Map, ljNPIuUHy, long, long, int, dLG4I, PoseTrack_A9wpCYS, int):void");
    }

    public static int HyZdy(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new UBMYtm9M(context).f6rOkeW.areNotificationsEnabled() ? 0 : -1;
        }
        Analytics_hLre3N.HFMOOd6dn("permission must be non-null");
        return 0;
    }

    public static void IexGxNR(float[] fArr, float[] fArr2, jKjpnh jkjpnh, boolean Ads_z, float f) {
        jkjpnh.getClass();
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float f2 = fArr[i];
            float f3 = fArr2[i];
            if (Ads_z) {
                f3 = 1.0f - f3;
            }
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * EffectDef_p54LN8d.j8bBm6Bc(f3, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            switch (XlJxtH.f6rOkeW[jkjpnh.ordinal()]) {
                case 1:
                    f2 -= j8bBm6Bc;
                    if (f2 < TimelineKeyframeEngine.ezDzCv6) {
                        f2 = 0.0f;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    f2 *= j8bBm6Bc;
                    break;
                case 3:
                    f2 = Math.min(f2, j8bBm6Bc);
                    break;
                case 4:
                    break;
                case 5:
                    f2 += j8bBm6Bc;
                    if (f2 > 1.0f) {
                        f2 = 1.0f;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    f2 = Math.max(f2, j8bBm6Bc);
                    break;
                case 7:
                    f2 = Math.abs(f2 - j8bBm6Bc);
                    break;
                default:
                    Analytics_hLre3N.ADIKda();
                    return;
            }
            fArr[i] = f2;
        }
    }

    public static final void JDp16(vu2EyTO vu2eyto, WPeoRG wPeoRG) {
        vu2EyTO nccOKIk2y = tGbU5au(wPeoRG).nccOKIk2y();
        int i = nccOKIk2y.QVd7WzeM - 1;
        Object[] objArr = nccOKIk2y.ADIKda;
        if (i < objArr.length) {
            while (i >= 0) {
                vu2eyto.ezDzCv6((WPeoRG) ((MKA2OqNGg) objArr[i]).HyZdy.wZgCypW);
                i--;
            }
        }
    }

    public static final Object JYycKj(Object obj) {
        Xty5I xty5I;
        DR0mxsHQd dR0mxsHQd = obj instanceof DR0mxsHQd ? (DR0mxsHQd) obj : null;
        return (dR0mxsHQd == null || (xty5I = dR0mxsHQd.f6rOkeW) == null) ? obj : xty5I;
    }

    public static final void Je7HgT(d5fsFvv1S d5fsfvv1s, int i, int i2, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i3 = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, 2.0f, i, i2, 4.0f);
    }

    public static final void K9OlLG(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        String str2;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(805012013);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (a9wpCYS2.HFMOOd6dn(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            long j = Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(ag92vGOx1, 36.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), Ads_z, null, null, oeH2scV0n, 14), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j, a9wpCYS2, ((i2 >> 3) & 14) | 432, 0);
            AudioDecodeAAC_Merged.pCMOplmOO(str2, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i2 & 14) | 3072, 1010);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new keItQ(str, pKZt48, Ads_z, oeH2scV0n, i, 2);
        }
    }

    public static final String LjzdkTaiR(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i) {
        String str;
        if (kYyJL6z(bcoboemnl) && (str = (String) BVWVeKmIb.rhcemTaC((List) bcoboemnl2.getValue(), i)) != null) {
            if (FrFCZD.M2b6zB(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return String.valueOf(i + 1);
    }

    public static final void LyrUgTu(boolean Ads_z, List list, OeH2scV0n oeH2scV0n, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        a9wpCYS.tGbU5au(1816388626);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(list, a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(a9wpCYS.QVd7WzeM(RyRPy.ETXmI), a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(new GXIrryl0(0L));
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj) {
                NypfFTf4 = new kOZGlkKc();
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            kOZGlkKc kozglkkc = (kOZGlkKc) NypfFTf4;
            VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            Object obj2 = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((tvjmYNh9j) it.next()).f6rOkeW);
            }
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(arrayList) | a9wpCYS.HFMOOd6dn(kYyJL6z) | a9wpCYS.HFMOOd6dn(obj2);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            Object obj3 = NypfFTf5;
            if (HFMOOd6dn2 || NypfFTf5 == obj) {
                k9aSAXlAz k9asaxlaz = new k9aSAXlAz(0L, EffectDef_swMCD5Wa.kYyJL6z(12), ZSYDwg6.LyrUgTu, null, null, null, 0L, 0, 0L, null, 16777209);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    String str = (String) obj4;
                    VflyhM vflyhM = kYyJL6z;
                    arrayList2.add(VflyhM.f6rOkeW(vflyhM, str, k9asaxlaz, 0L, 1004));
                    kYyJL6z = vflyhM;
                }
                a9wpCYS.IlzY9q(arrayList2);
                obj3 = arrayList2;
            }
            List list2 = (List) obj3;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 VqSO4Lt2 = EffectShapeDefinitions.VqSO4Lt(K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), ((Boolean) bcoboemnl.getValue()).booleanValue() ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
            boolean ADIKda2 = a9wpCYS.ADIKda(kozglkkc);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf6 == obj) {
                NypfFTf6 = new knpFlr2(25, kozglkkc);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            xxxBs8 ul9uLJUM2 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(VqSO4Lt2, (dLG4I) NypfFTf6);
            boolean ADIKda3 = a9wpCYS.ADIKda(list2);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf7 == obj) {
                NypfFTf7 = new GLRender_wD1oe4(list2, (Object) bcoboemnl, (Object) bcoboemnl2, (Object) rdgezzxe, 7);
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            xxxBs8 ezDzCv62 = androidx.compose.ui.draw.MediaCodec_X5PRUel.ezDzCv6(ul9uLJUM2, (dLG4I) NypfFTf7);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.ADIKda(kozglkkc) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl3);
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf8 == obj) {
                NypfFTf8 = new PoseTrack_MlLi8yw(kozglkkc, nxY6Wnl4, nxY6Wnl, bcoboemnl2, rdgezzxe, bcoboemnl, nxY6Wnl5, nxY6Wnl2, nxY6Wnl3);
                bcoboemnl = bcoboemnl;
                a9wpCYS.IlzY9q(NypfFTf8);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ezDzCv62, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf8);
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf9 == obj) {
                NypfFTf9 = new UI_b87gYzZ(nxY6Wnl, 8);
                a9wpCYS.IlzY9q(NypfFTf9);
            }
            xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(f6rOkeW2, false, (dLG4I) NypfFTf9);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW3);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6, ((Boolean) bcoboemnl.getValue()).booleanValue() ? XcKdE5p6S.K9OlLG : FLGa5.ETXmI, kw71SC.f6rOkeW);
            BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            PoseTrack_kDhNd.f6rOkeW((PKZt48) dqGlHv.HFMOOd6dn.getValue(), null, PoseTrack_HQZUzW.YjE2wtb2(K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 24.0f), Ads_z ? -1.0f : 1.0f, 1.0f), FLGa5.l844Z, a9wpCYS, 3120, 0);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_e1hDne(Ads_z, list, oeH2scV0n, dlg4i, dlg4i2, i);
        }
    }

    public static final G03L4g M2b6zB(sBrs9isV1 sbrs9isv1) {
        G03L4g g03L4g = tGbU5au(sbrs9isv1).O6GpiiET;
        if (g03L4g != null) {
            return g03L4g;
        }
        throw v9PYFr2V.l844Z("This node does not have an owner.");
    }

    public static float[] NypfFTf(utsFAYc utsfayc, float[] fArr, float f, float f2) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = utsfayc.whjgU;
        int ezDzCv62 = HnToppe.ezDzCv6(utsfayc, f, f2);
        if (ezDzCv62 < 0) {
            return null;
        }
        float[] fArr2 = new float[3];
        HnToppe.f6rOkeW(utsfayc.f6rOkeW, iArr, ezDzCv62, f, f2, fArr2);
        int i5 = ezDzCv62 * 3;
        int i6 = iArr[i5];
        int i7 = iArr[i5 + 1];
        int Ads_i8 = iArr[i5 + 2] * 2;
        int UI_i9 = Ads_i8 + 1;
        if (UI_i9 >= fArr.length || (i2 = (i = i6 * 2) + 1) >= fArr.length || (i4 = (i3 = i7 * 2) + 1) >= fArr.length) {
            return null;
        }
        float f3 = fArr2[0];
        float f4 = fArr[i] * f3;
        float f5 = fArr2[1];
        float f6 = (fArr[i3] * f5) + f4;
        float UI_f7 = fArr2[2];
        return new float[]{(fArr[Ads_i8] * UI_f7) + f6, (UI_f7 * fArr[UI_i9]) + (f5 * fArr[i4]) + (f3 * fArr[i2])};
    }

    public static final void Nz1TwXGk(oL8HshFc ol8hshfc, float f, float f2) {
        ol8hshfc.AAWjF6fH(f, f2);
        ol8hshfc.UgSSdblux(f + 4.0f);
        ol8hshfc.yzolvGg(f2 + 4.0f);
        ol8hshfc.UgSSdblux(f);
        ol8hshfc.ezDzCv6();
    }

    public static final void O6GpiiET(Context context, clnTCv2M clntcv2m, dLG4I dlg4i, boolean Ads_z, String str, String str2) {
        if (str == null || FrFCZD.M2b6zB(str)) {
            str = null;
        }
        if (str == null) {
            UI_exqX7Ra.whjgU(context, str2, false);
            return;
        }
        if (str.length() > 262144) {
            UI_exqX7Ra.whjgU(context, clntcv2m.tn9In(), false);
            return;
        }
        ArrayList whjgU2 = vjHMP.whjgU(str);
        if (!whjgU2.isEmpty()) {
            int size = whjgU2.size();
            int i = 0;
            while (i < size) {
                Object obj = whjgU2.get(i);
                i++;
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() > 0) {
                            dlg4i.invoke(vnhhF08tq(nRQYckxJL(whjgU2), Ads_z));
                            return;
                        }
                    }
                }
            }
        }
        UI_exqX7Ra.whjgU(context, str2, false);
    }

    public static final void OR3ZV9Ue(int i, int i2, f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(f84bunfVar.HFMOOd6dn(i4));
            }
            i3 >>>= 1;
        }
        throw new QwQMzMC6(f84bunfVar.f6rOkeW(), arrayList);
    }

    public static final void QVd7WzeM(OeH2scV0n oeH2scV0n, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        OeH2scV0n oeH2scV0n2;
        PoseTrack_A9wpCYS a9wpCYS2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(266493756);
        int i2 = 2;
        int i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n2, new eoLs3DHP(39, false, false), EffectDef_ahYTF0COw.ABtCvv(526744787, new PoseTrack_x7sEPHqYK(oeH2scV0n, i5TUgJER), a9wpCYS), a9wpCYS2, (i3 & 14) | 432, 0);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_x7sEPHqYK(oeH2scV0n2, i5TUgJER, i, i2);
        }
    }

    public static final sqkxMv2h QsFrG(EffectDef_uz uzVar, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.oi1me3gJ(-1408504823);
        EffectDef_lpDEzQ097.nxY6Wnl(uzVar, a9wpCYS);
        bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
        String str = (String) MediaCodec_L8WylxF6.qLct9R1Ik(new Object[0], null, PoseTrack_h3ukQ.QVd7WzeM, a9wpCYS, 3080, 6);
        jtMa5 jtma5 = eRjjE.f6rOkeW;
        a9wpCYS.oi1me3gJ(1418020823);
        UI_tFO73nW tfo73nw = (UI_tFO73nW) a9wpCYS.QVd7WzeM(eRjjE.f6rOkeW);
        if (tfo73nw == null) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    context = null;
                    break;
                }
                if (context instanceof UI_tFO73nW) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            tfo73nw = (UI_tFO73nW) context;
        }
        a9wpCYS.VqSO4Lt(false);
        if (tfo73nw == null) {
            Analytics_xd5R7wH.UgSSdblux("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        rDW3mB rdw3mb = tfo73nw.rGxYDgGQl;
        a9wpCYS.oi1me3gJ(-3687241);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (NypfFTf == obj) {
            NypfFTf = new jh0Bz();
            a9wpCYS.IlzY9q(NypfFTf);
        }
        a9wpCYS.VqSO4Lt(false);
        jh0Bz jh0bz = (jh0Bz) NypfFTf;
        a9wpCYS.oi1me3gJ(-3687241);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (NypfFTf2 == obj) {
            NypfFTf2 = new sqkxMv2h(jh0bz);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        a9wpCYS.VqSO4Lt(false);
        sqkxMv2h sqkxmv2h = (sqkxMv2h) NypfFTf2;
        Ql9S8cx ql9S8cx = new Ql9S8cx(jh0bz, rdw3mb, str, uzVar, nxY6Wnl);
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(rdw3mb) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.HFMOOd6dn(uzVar);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf3 == obj) {
            NypfFTf3 = new PRbpKfl(ql9S8cx);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        a9wpCYS.VqSO4Lt(false);
        return sqkxmv2h;
    }

    public static boolean RJNeFuOXC(String str) {
        str.getClass();
        if (str.length() > 0) {
            for (int i = 0; i < str.length(); i++) {
                if (Character.isDigit(str.charAt(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void UgSSdblux(ArrayList arrayList, ArrayList arrayList2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
        a9wpCYS2.tGbU5au(-1604432193);
        int i2 = i | (a9wpCYS2.ADIKda(arrayList) ? 4 : 2) | (a9wpCYS2.ADIKda(arrayList2) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 5);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH2, b4nhmkOZi4, -817117329, tDwmhV29);
            while (qLct9R1Ik2.hasNext()) {
                PoseTrack_SOH0xex.whjgU((String) qLct9R1Ik2.next(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(new LayoutWeightElement(1.0f, true), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 24960, 241576);
                ag92vGOx1 = ag92vGOx1;
                a9wpCYS2 = a9wpCYS;
                tDwmhV29 = tDwmhV29;
                rn7KVJ = rn7KVJ;
                pn7nluk0v = pn7nluk0v;
            }
            Rn7KVJ rn7KVJ2 = rn7KVJ;
            pn7NluK0v pn7nluk0v2 = pn7nluk0v;
            List list = tDwmhV29;
            Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
            a9wpCYS2.VqSO4Lt(false);
            boolean z2 = true;
            a9wpCYS2.VqSO4Lt(true);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.ADIKda(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 1.0f, 1.0f), XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), a9wpCYS2, 6);
            a9wpCYS2.rinpGNjq6(1729320512);
            char c = 4;
            for (List list2 : BVWVeKmIb.tDwmhV29(arrayList2, 4)) {
                xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                Rn7KVJ rn7KVJ3 = rn7KVJ2;
                pn7NluK0v pn7nluk0v3 = pn7nluk0v2;
                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v3, rn7KVJ3, a9wpCYS2, 0);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux4);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW4);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                a9wpCYS2.rinpGNjq6(1761544903);
                Iterator it = oq9Xze3p.udFZ2CUi(list).iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        String str = (String) BVWVeKmIb.rhcemTaC(list2, vga4y9fVar.nextInt());
                        if (str == null) {
                            str = "";
                        }
                        PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(new LayoutWeightElement(1.0f, z2), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 24960, 24960, 241640);
                        a9wpCYS2 = a9wpCYS;
                        list2 = list2;
                        rn7KVJ3 = rn7KVJ3;
                        pn7nluk0v3 = pn7nluk0v3;
                        z2 = true;
                        c = 4;
                    }
                }
                rn7KVJ2 = rn7KVJ3;
                a9wpCYS2.VqSO4Lt(false);
                z2 = true;
                a9wpCYS2.VqSO4Lt(true);
                pn7nluk0v2 = pn7nluk0v3;
                c = 4;
            }
            a9wpCYS2.VqSO4Lt(false);
            if (arrayList2.size() > 4) {
                a9wpCYS2.rinpGNjq6(2069872341);
                Ads_z = z2;
                PoseTrack_SOH0xex.whjgU("…", null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                a9wpCYS2 = a9wpCYS;
            } else {
                Ads_z = z2;
                a9wpCYS2.rinpGNjq6(2060457517);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_aKkBB3WU(arrayList, arrayList2, i, 12);
        }
    }

    public static ZSYDwg6 UhKhm3qDn() {
        return ZSYDwg6.K9OlLG;
    }

    public static final LfEb3 VIhQS3(p6aM5 p6am5, float f, float f2, dLG4I dlg4i) {
        p6am5.getClass();
        return new LfEb3(Timeline_xc1.lfEweIeJ(p6am5, f, f2, dlg4i), 1);
    }

    public static final void VqSO4Lt(String str, int i, yLL1s yll1s, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(-92983044);
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(yll1s) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = Timeline_L4D3H2.whjgU;
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux2, 40.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 96.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 3504, 1008);
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            boolean ADIKda2 = a9wpCYS.ADIKda(yll1s) | ((57344 & i3) == 16384);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new MediaCodec_HyCS97(dlg4i2, 11, yll1s);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_sZJ9jWcP.f6rOkeW(i, (dLG4I) NypfFTf, yll1s, null, dlg4i, 0, false, 0L, K1RHrz.ezDzCv6, a9wpCYS, (i3 & 896) | ((i3 >> 3) & 14) | 100663296 | 24576, 232);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(str, i, yll1s, dlg4i, dlg4i2, i2);
        }
    }

    public static String WfEYtijf(String str, char c) {
        str.getClass();
        if (!RJNeFuOXC(str) || !FrFCZD.EdgpIq("xyz", c)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        return "bone:" + str + ":rotation." + c;
    }

    public static final void YjE2wtb2(Model3D_eCfmV ecfmv, Z0ijdx5D z0ijdx5D, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        float floatValue;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        String str = z0ijdx5D.f6rOkeW;
        a9wpCYS2.tGbU5au(-575185792);
        int i3 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String K9OlLG2 = EffectDef_AzTh91e.K9OlLG(str);
            boolean DeqBrqJkz = ecfmv.DeqBrqJkz(K9OlLG2);
            str.getClass();
            Z0ijdx5D qKXwb9 = ecfmv.qKXwb9(str);
            if (qKXwb9 == null) {
                floatValue = TimelineKeyframeEngine.ezDzCv6;
            } else {
                Float f = (Float) ecfmv.l844Z.get(EffectDef_AzTh91e.K9OlLG(str));
                floatValue = f != null ? f.floatValue() : qKXwb9.QVd7WzeM;
            }
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(floatValue), 0, 100);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = Timeline_L4D3H2.whjgU;
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux2, 40.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int i5 = i3;
            AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.ttsFboFV4("weight"), K1RHrz.rj2oTU(ag92vGOx1, 96.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3504, 1008);
            a9wpCYS2 = a9wpCYS;
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ezDzCv62);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            if (DeqBrqJkz) {
                a9wpCYS2.rinpGNjq6(-815683746);
                i2 = i5;
                boolean ADIKda2 = a9wpCYS2.ADIKda(ecfmv) | ((i2 & 896) == 256) | a9wpCYS2.ADIKda(z0ijdx5D);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (ADIKda2 || NypfFTf == ss1Var) {
                    NypfFTf = new f1nT5(13, dlg4i, ecfmv, z0ijdx5D);
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                dLG4I dlg4i3 = (dLG4I) NypfFTf;
                yLL1s yll1s = new yLL1s(0, 100, 1);
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = new tSurZN(8);
                    a9wpCYS2.IlzY9q(NypfFTf2);
                }
                EffectDef_sZJ9jWcP.f6rOkeW(Nz1TwXGk, dlg4i3, yll1s, null, (dLG4I) NypfFTf2, 0, false, 0L, K1RHrz.ezDzCv6, a9wpCYS2, 100687872, 232);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                i2 = i5;
                a9wpCYS2.rinpGNjq6(-815677894);
                PoseTrack_SOH0xex.whjgU(Nz1TwXGk + "%", null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
            dlg4i2 = dlg4i;
            wDcZsq(ecfmv, K9OlLG2, dlg4i2, a9wpCYS2, i2 & 910);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(ecfmv, z0ijdx5D, dlg4i2, i, 9);
        }
    }

    public static final void efpUr(Z0ijdx5D z0ijdx5D, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1194299234);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.ADIKda(z0ijdx5D) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object obj = z0ijdx5D.f6rOkeW;
            String str = z0ijdx5D.whjgU;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(z0ijdx5D);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj2) {
                NypfFTf2 = new Graphics_Xh2PCzxk((Object) z0ijdx5D, bcoboemnl, (Skjdi) null, 7);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, str);
            String str2 = (String) bcoboemnl.getValue();
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, 10.0f);
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == obj2) {
                NypfFTf3 = new ROs9uS2J(10, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(wZgCypW2, false, (dLG4I) NypfFTf3);
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(z0ijdx5D) | ((i2 & Token.DOT) == 32);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf4 == obj2) {
                NypfFTf4 = new u6GMxb(dlg4i, bcoboemnl, z0ijdx5D, i3);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            ZQ9rhrD.whjgU(str2, (dLG4I) NypfFTf4, f6rOkeW2, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(-1218570299, new PoseTrack_lAzwWBu5(clntcv2m, bcoboemnl, 2), a9wpCYS), a9wpCYS, 100859904, 221184, 16088);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(z0ijdx5D, dlg4i, i, 5);
        }
    }

    public static final void ezDzCv6(String str, String str2, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-997600637);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            long j = XcKdE5p6S.LjzdkTaiR;
            long j2 = XcKdE5p6S.rGxYDgGQl;
            long j3 = XcKdE5p6S.nxY6Wnl;
            int i3 = i2;
            long j4 = XcKdE5p6S.IexGxNR;
            int i4 = i3 >> 3;
            EffectDef_IbZHUkiv.ETXmI(str, dlg4i, xxxbs8, false, null, EffectDef_ahYTF0COw.ABtCvv(1142450845, new PoseTrack_skLZXB(str2, 19), a9wpCYS), null, null, false, null, null, null, true, 0, 0, null, DepthMeshTextureRenderer.rj2oTU(j4, j4, j, j, j2, j, j3, a9wpCYS, 2122311420), a9wpCYS, (i3 & 14) | 1572864 | (i4 & Token.DOT) | (i4 & 896), 12582912, 4063160);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(str, str2, dlg4i, xxxbs8, i);
        }
    }

    public static G4tDHF71Z f6rOkeW(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = TimelineKeyframeEngine.ezDzCv6;
        }
        return new G4tDHF71Z(EffectDef_uz.HFMOOd6dn, Float.valueOf(f), new YWZ9qI(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final WPeoRG j8bBm6Bc(vu2EyTO vu2eyto) {
        int i;
        if (vu2eyto == null || (i = vu2eyto.QVd7WzeM) == 0) {
            return null;
        }
        return (WPeoRG) vu2eyto.yzolvGg(i - 1);
    }

    public static void jFnKp(float[] fArr, int i, int i2, float f, float[] fArr2) {
        int[] VlVBNV4cW;
        if (f <= TimelineKeyframeEngine.ezDzCv6 || i <= 0 || i2 <= 0) {
            return;
        }
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            VlVBNV4cW = new int[3];
            for (int i3 = 0; i3 < 3; i3++) {
                VlVBNV4cW[i3] = 1;
            }
        } else {
            double d = f;
            double d2 = d * 12.0d * d;
            int floor = (int) Math.floor(Math.sqrt((d2 / 3.0d) + 1.0d));
            if (floor % 2 == 0) {
                floor--;
            }
            int i4 = floor + 2;
            double d3 = floor;
            int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue((((d2 - ((3 * floor) * floor)) - (12.0d * d3)) - 9.0d) / ((d3 * (-4.0d)) - 4.0d));
            int[] iArr = new int[3];
            int i5 = 0;
            while (i5 < 3) {
                iArr[i5] = i5 < OR3ZV9Ue ? floor : i4;
                i5++;
            }
            ArrayList arrayList = new ArrayList(3);
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = iArr[i6];
                if (i7 < 1) {
                    i7 = 1;
                }
                arrayList.add(Integer.valueOf(i7));
            }
            VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
        }
        for (int Ads_i8 : VlVBNV4cW) {
            int UI_i9 = (Ads_i8 - 1) / 2;
            if (UI_i9 > 0) {
                float f2 = 1.0f / ((UI_i9 * 2) + 1);
                int i10 = i - 1;
                for (int i11 = 0; i11 < i2; i11++) {
                    int i12 = i11 * i;
                    int i13 = -UI_i9;
                    float f3 = 0.0f;
                    if (i13 <= UI_i9) {
                        while (true) {
                            f3 += fArr[EffectDef_p54LN8d.Nz1TwXGk(i13, 0, i10) + i12];
                            if (i13 == UI_i9) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                    for (int i14 = 0; i14 < i; i14++) {
                        fArr2[i12 + i14] = f3 * f2;
                        int i15 = i14 + UI_i9 + 1;
                        if (i15 > i10) {
                            i15 = i10;
                        }
                        float f4 = fArr[i15 + i12];
                        int i16 = i14 - UI_i9;
                        if (i16 < 0) {
                            i16 = 0;
                        }
                        f3 += f4 - fArr[i12 + i16];
                    }
                }
                int i17 = i2 - 1;
                for (int i18 = 0; i18 < i; i18++) {
                    int i19 = -UI_i9;
                    float f5 = 0.0f;
                    if (i19 <= UI_i9) {
                        while (true) {
                            f5 += fArr2[(EffectDef_p54LN8d.Nz1TwXGk(i19, 0, i17) * i) + i18];
                            if (i19 == UI_i9) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                    }
                    for (int i20 = 0; i20 < i2; i20++) {
                        fArr[(i20 * i) + i18] = f5 * f2;
                        int DataModel_i21 = i20 + UI_i9 + 1;
                        if (DataModel_i21 > i17) {
                            DataModel_i21 = i17;
                        }
                        float f6 = fArr2[(DataModel_i21 * i) + i18];
                        int i22 = i20 - UI_i9;
                        if (i22 < 0) {
                            i22 = 0;
                        }
                        f5 += f6 - fArr2[(i22 * i) + i18];
                    }
                }
            }
        }
    }

    public static final boolean kYyJL6z(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static int krCyMP() {
        if (whjgU == 0 && f6rOkeW != null) {
            synchronized (EffectDef_ts0.class) {
                if (f6rOkeW != null && whjgU == 0) {
                    try {
                        int i = f6rOkeW.getResources().getConfiguration().uiMode & 15;
                        int i2 = 1;
                        if (i == 1) {
                            i2 = 2;
                        } else if (i != 4) {
                            i2 = 3;
                        }
                        whjgU = i2;
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        if (whjgU == 0) {
            return 3;
        }
        return whjgU;
    }

    public static final void l844Z(String str, OeH2scV0n oeH2scV0n, String str2, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str3;
        int i3;
        HZG6iE9 hZG6iE9;
        String str4;
        String str5;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-911588951);
        int i4 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (a9wpCYS2.HFMOOd6dn(str3) ? 256 : Token.CATCH);
        }
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            String str6 = i5 != 0 ? null : str3;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(10.0f)), XcKdE5p6S.yzolvGg, EffectDef_vg0.l844Z), 10.0f, 6.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 AAWjF6fH2 = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 40.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, AAWjF6fH2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            String str7 = str6;
            int i6 = i3;
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i6 & 14) | 1597824, 0, 262056);
            a9wpCYS2 = a9wpCYS;
            if (oeH2scV0n != null) {
                a9wpCYS2.rinpGNjq6(-482535358);
                str5 = str7;
                ADIKda(oeH2scV0n, K1RHrz.wZgCypW(ag92vGOx1, 40.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-948192964, new PoseTrack_skLZXB(str5, 18), a9wpCYS2), a9wpCYS2, ((i6 >> 3) & 14) | 1572912, 60);
                Ads_z = false;
            } else {
                str5 = str7;
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(-503429761);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            a9wpCYS2.VqSO4Lt(true);
            hZG6iE9 = i5TUgJER;
            hZG6iE9.invoke(a9wpCYS2, 6);
            a9wpCYS2.VqSO4Lt(true);
            str4 = str5;
        } else {
            hZG6iE9 = i5TUgJER;
            a9wpCYS2.VIhQS3();
            str4 = str3;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dRC05Fb(str, oeH2scV0n, str4, hZG6iE9, i, i2, 2);
        }
    }

    public static final PKZt48 lfEweIeJ(String str, dLG4I dlg4i) {
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        dlg4i.invoke(d5fsfvv1s);
        return d5fsfvv1s.whjgU();
    }

    public static void nATouEU(float[] fArr, int i, int i2, boolean Ads_z, float[] fArr2, int[] iArr) {
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            while (i5 <= Math.min(i - 1, i7 + i2)) {
                float f = fArr[i5];
                while (i6 > i4) {
                    int Ads_i8 = i6 - 1;
                    if (Ads_z) {
                        if (fArr[iArr[Ads_i8]] <= f) {
                            i6--;
                        }
                    } else if (fArr[iArr[Ads_i8]] >= f) {
                        i6--;
                    }
                }
                iArr[i6] = i5;
                i5++;
                i6++;
            }
            while (true) {
                i3 = iArr[i4];
                if (i3 < i7 - i2) {
                    i4++;
                }
            }
            fArr2[i7] = fArr[i3];
        }
    }

    public static final ArrayList nRQYckxJL(ArrayList arrayList) {
        Integer num;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = num != null ? num.intValue() : 0;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List list = (List) obj;
            ArrayList arrayList3 = new ArrayList(intValue);
            for (int i2 = 0; i2 < intValue; i2++) {
                String str = (String) BVWVeKmIb.rhcemTaC(list, i2);
                if (str == null) {
                    str = "";
                }
                arrayList3.add(str);
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public static final void nccOKIk2y(dLG4I dlg4i, de0C1i de0c1i, Z0ijdx5D z0ijdx5D, dLG4I dlg4i2) {
        Object obj;
        Object qTFpCLH;
        Iterator it = ((Model3D_eCfmV) de0c1i.getValue()).ul9uLJUM.nccOKIk2y.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj).f6rOkeW, z0ijdx5D.f6rOkeW)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Z0ijdx5D z0ijdx5D2 = (Z0ijdx5D) obj;
        if (z0ijdx5D2 == null) {
            return;
        }
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) de0c1i.getValue();
        Z0ijdx5D z0ijdx5D3 = (Z0ijdx5D) dlg4i2.invoke(z0ijdx5D2);
        ecfmv.getClass();
        z0ijdx5D3.getClass();
        float f = z0ijdx5D3.pCMOplmOO;
        Z0ijdx5D qKXwb9 = ecfmv.qKXwb9(z0ijdx5D3.f6rOkeW);
        if (qKXwb9 != null) {
            try {
                String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(z0ijdx5D3.whjgU).toString());
                if (FrFCZD.M2b6zB(DVehOvVpO)) {
                    DVehOvVpO = qKXwb9.whjgU;
                }
                qTFpCLH = Z0ijdx5D.f6rOkeW(qKXwb9, DVehOvVpO, Model3D_eCfmV.ofb4fG(z0ijdx5D3.l844Z, qKXwb9.l844Z), Model3D_eCfmV.ofb4fG(z0ijdx5D3.UgSSdblux, qKXwb9.UgSSdblux), Model3D_eCfmV.ofb4fG(z0ijdx5D3.HFMOOd6dn, qKXwb9.HFMOOd6dn), Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 20000.0f) : qKXwb9.pCMOplmOO, z0ijdx5D3.ADIKda, z0ijdx5D3.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, 1037);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            Z0ijdx5D z0ijdx5D4 = (Z0ijdx5D) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            if (z0ijdx5D4 != null && !z0ijdx5D4.equals(qKXwb9)) {
                PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
                List<Z0ijdx5D> list = guo9vfan.nccOKIk2y;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Z0ijdx5D z0ijdx5D5 : list) {
                    if (EffectDef_kpF3wsvz.efpUr(z0ijdx5D5.f6rOkeW, qKXwb9.f6rOkeW)) {
                        z0ijdx5D5 = z0ijdx5D4;
                    }
                    arrayList.add(z0ijdx5D5);
                }
                ecfmv = Model3D_eCfmV.YjE2wtb2(ecfmv, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, 100663295), null, null, null, null, null, null, null, false, 131063);
            }
        }
        dlg4i.invoke(ecfmv);
    }

    public static G4tDHF71Z nxY6Wnl(G4tDHF71Z g4tDHF71Z, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) g4tDHF71Z.AAWjF6fH.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((YWZ9qI) g4tDHF71Z.QVd7WzeM).f6rOkeW;
        }
        return new G4tDHF71Z(g4tDHF71Z.ADIKda, Float.valueOf(f), new YWZ9qI(f2), g4tDHF71Z.ETXmI, g4tDHF71Z.yzolvGg, g4tDHF71Z.LyrUgTu);
    }

    public static final S5IhT oi1me3gJ(sBrs9isV1 sbrs9isv1) {
        if (!((WPeoRG) sbrs9isv1).ADIKda.v1apS) {
            C7CkTP.whjgU("Cannot get LayoutCoordinates, Modifier.Node Net_is not attached.");
        }
        S5IhT rinpGNjq6 = rinpGNjq6(sbrs9isv1, 2);
        if (!rinpGNjq6.VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinates Net_is not attached.");
        }
        return rinpGNjq6;
    }

    public static final void pCMOplmOO(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(-637415685);
        int i2 = 0;
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            boolean ADIKda2 = a9wpCYS.ADIKda(context);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj) {
                NypfFTf = new xjVcQuiZZ(context, null, i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            RHta768t rHta768t = RHta768t.f6rOkeW;
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, rHta768t);
            boolean ADIKda3 = a9wpCYS.ADIKda(context);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf2 == obj) {
                NypfFTf2 = new YE3WO(context, 3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(rHta768t, (dLG4I) NypfFTf2, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new kqX6QuKU(i, i2);
        }
    }

    public static final void qLct9R1Ik(String str, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1673503300);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(Ads_z, dlg4i, null, false, PoseTrack_HQZUzW.K9OlLG(XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.O6GpiiET, XcKdE5p6S.nxY6Wnl, XcKdE5p6S.K9OlLG, 0L, a9wpCYS, 65484), a9wpCYS2, (i2 >> 3) & Token.VAR, 92);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EXhmJ6I(i, 1, dlg4i, str, Ads_z);
        }
    }

    public static final void rDKpR1(oL8HshFc ol8hshfc, float f, float f2, float f3) {
        ol8hshfc.AAWjF6fH(f - f3, f2);
        ol8hshfc.whjgU(f3, f3, true, true, f3 * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.whjgU(f3, f3, true, true, (-f3) * 2.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ezDzCv6();
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01fa, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r7.NypfFTf(), java.lang.Integer.valueOf(r8)) == false) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0341 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0378 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void rGxYDgGQl(HyAptSK hyAptSK, List list, long j, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        List list2;
        Object obj;
        Object obj2;
        boolean Ads_z;
        String l844Z2;
        Object NypfFTf;
        int i3;
        boolean pCMOplmOO2;
        boolean z2;
        Object rFi0NoM;
        int i4;
        String str;
        Context context;
        int i5;
        clnTCv2M clntcv2m;
        OeH2scV0n oeH2scV0n;
        boolean z3;
        int hashCode;
        Object NypfFTf2;
        bcOBOeMNL bcoboemnl;
        boolean ADIKda2;
        Object NypfFTf3;
        boolean Ads_z4;
        boolean ADIKda3;
        Object NypfFTf4;
        boolean z5;
        String str2;
        boolean z6;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        hyAptSK.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-125475110);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(hyAptSK) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            list2 = list;
            i2 |= a9wpCYS2.ADIKda(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            obj = dlg4i;
            i2 |= a9wpCYS2.ADIKda(obj) ? 2048 : 1024;
        } else {
            obj = dlg4i;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context2 = (Context) a9wpCYS2.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            eJq77r6rn ejq77r6rn = (eJq77r6rn) a9wpCYS2.QVd7WzeM(RyRPy.l844Z);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (NypfFTf5 == obj3) {
                NypfFTf5 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS2);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            Object obj4 = (umLoksz) NypfFTf5;
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                Object key = ((DzgBfVgY) obj2).getKey();
                String str3 = hyAptSK.f6rOkeW;
                str3.getClass();
                if (EffectDef_kpF3wsvz.efpUr(key, "fx:" + str3 + ":header")) {
                    break;
                }
            }
            DzgBfVgY dzgBfVgY = (DzgBfVgY) obj2;
            if (dzgBfVgY != null) {
                if (dzgBfVgY.ETXmI(j) >= 1) {
                    Ads_z = true;
                    pv pvVar = vjHMP.f6rOkeW;
                    l844Z2 = vjHMP.l844Z(hyAptSK.l844Z);
                    EuSnp ul9uLJUM2 = vjHMP.ul9uLJUM(l844Z2, Ads_z);
                    ArrayList arrayList = ul9uLJUM2.whjgU;
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (NypfFTf == obj3) {
                        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
                    boolean ADIKda4 = a9wpCYS2.ADIKda(obj4) | a9wpCYS2.ADIKda(context2) | a9wpCYS2.ADIKda(clntcv2m2);
                    i3 = i2 & 7168;
                    pCMOplmOO2 = ADIKda4 | (i3 != 2048) | a9wpCYS2.pCMOplmOO(Ads_z);
                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                    if (!pCMOplmOO2 || NypfFTf6 == obj3) {
                        z2 = Ads_z;
                        i4 = 0;
                        Object obj5 = obj;
                        str = l844Z2;
                        context = context2;
                        i5 = i3;
                        rFi0NoM = new RFi0NoM(obj4, clntcv2m2, context, obj5, z2, 5);
                        clntcv2m = clntcv2m2;
                        a9wpCYS2.IlzY9q(rFi0NoM);
                    } else {
                        i5 = i3;
                        z2 = Ads_z;
                        str = l844Z2;
                        context = context2;
                        clntcv2m = clntcv2m2;
                        rFi0NoM = NypfFTf6;
                        i4 = 0;
                    }
                    puAd90CU YjE2wtb2 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) rFi0NoM, a9wpCYS2, i4);
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 LyrUgTu2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.yzolvGg, EffectDef_vg0.l844Z), 10.0f);
                    String str4 = str;
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(oeH2scV0n2);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8) {
                        oeH2scV0n = oeH2scV0n2;
                    } else {
                        oeH2scV0n = oeH2scV0n2;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                    UgSSdblux(ul9uLJUM2.f6rOkeW, arrayList, a9wpCYS2, 0);
                    clnTCv2M clntcv2m3 = clntcv2m;
                    Context context3 = context;
                    z3 = z2;
                    int i6 = i5;
                    int i7 = i2;
                    OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.I98Im(arrayList.size()), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                    hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(oeH2scV0n3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
                    PKZt48 kYyJL6z = Timeline_vOY1MgJ.kYyJL6z();
                    String udFZ2CUi = clntcv2m3.udFZ2CUi();
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 != obj3) {
                        bcoboemnl = bcoboemnl2;
                        NypfFTf2 = new WLwdfdEN(bcoboemnl, 2);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    } else {
                        bcoboemnl = bcoboemnl2;
                    }
                    ul9uLJUM(3456, 0, a9wpCYS, (OeH2scV0n) NypfFTf2, kYyJL6z, udFZ2CUi, true);
                    PKZt48 rDKpR1 = EffectDef_dw.rDKpR1();
                    String FCVyy1xiG = clntcv2m3.FCVyy1xiG();
                    ADIKda2 = a9wpCYS.ADIKda(context3) | a9wpCYS.ADIKda(clntcv2m3) | (i6 != 2048) | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (!ADIKda2 || NypfFTf3 == obj3) {
                        Object vXhchD0J7 = new VXhchD0J7(ejq77r6rn, clntcv2m3, context3, dlg4i, z3);
                        Ads_z4 = z3;
                        a9wpCYS.IlzY9q(vXhchD0J7);
                        NypfFTf3 = vXhchD0J7;
                    } else {
                        Ads_z4 = z3;
                    }
                    ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf3, rDKpR1, FCVyy1xiG, false);
                    a9wpCYS.rinpGNjq6(554527977);
                    PKZt48 lfEweIeJ = EffectDef_dw.lfEweIeJ();
                    String CYkWFktKI = clntcv2m3.CYkWFktKI();
                    ADIKda3 = a9wpCYS.ADIKda(YjE2wtb2);
                    NypfFTf4 = a9wpCYS.NypfFTf();
                    if (!ADIKda3 || NypfFTf4 == obj3) {
                        NypfFTf4 = new hm9c1y2(YjE2wtb2, 4);
                        a9wpCYS.IlzY9q(NypfFTf4);
                    }
                    ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf4, lfEweIeJ, CYkWFktKI, false);
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.VqSO4Lt(true);
                    a9wpCYS.VqSO4Lt(true);
                    if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                        z5 = false;
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.rinpGNjq6(-1411398680);
                    } else {
                        a9wpCYS.rinpGNjq6(-1404270416);
                        Object NypfFTf7 = a9wpCYS.NypfFTf();
                        if (NypfFTf7 == obj3) {
                            NypfFTf7 = new WLwdfdEN(bcoboemnl, 3);
                            a9wpCYS.IlzY9q(NypfFTf7);
                        }
                        OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf7;
                        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(str4) | a9wpCYS.pCMOplmOO(Ads_z4) | (i6 == 2048) | a9wpCYS.ADIKda(dzgBfVgY) | ((i7 & 896) == 256);
                        Object NypfFTf8 = a9wpCYS.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf8 == obj3) {
                            boolean z7 = Ads_z4;
                            z5 = false;
                            Object zxDFzM = new ZxDFzM(str4, z7, dlg4i, dzgBfVgY, j, bcoboemnl);
                            str2 = str4;
                            z6 = z7;
                            a9wpCYS.IlzY9q(zxDFzM);
                            NypfFTf8 = zxDFzM;
                        } else {
                            z6 = Ads_z4;
                            z5 = false;
                            str2 = str4;
                        }
                        v1apS(str2, z6, oeH2scV0n4, (HZG6iE9) NypfFTf8, a9wpCYS, 384);
                        a9wpCYS2 = a9wpCYS;
                    }
                    a9wpCYS2.VqSO4Lt(z5);
                }
                Ads_z = false;
                pv pvVar2 = vjHMP.f6rOkeW;
                l844Z2 = vjHMP.l844Z(hyAptSK.l844Z);
                EuSnp ul9uLJUM22 = vjHMP.ul9uLJUM(l844Z2, Ads_z);
                ArrayList arrayList2 = ul9uLJUM22.whjgU;
                NypfFTf = a9wpCYS2.NypfFTf();
                if (NypfFTf == obj3) {
                }
                bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) NypfFTf;
                boolean ADIKda42 = a9wpCYS2.ADIKda(obj4) | a9wpCYS2.ADIKda(context2) | a9wpCYS2.ADIKda(clntcv2m2);
                i3 = i2 & 7168;
                pCMOplmOO2 = ADIKda42 | (i3 != 2048) | a9wpCYS2.pCMOplmOO(Ads_z);
                Object NypfFTf62 = a9wpCYS2.NypfFTf();
                if (pCMOplmOO2) {
                }
                z2 = Ads_z;
                i4 = 0;
                Object obj52 = obj;
                str = l844Z2;
                context = context2;
                i5 = i3;
                rFi0NoM = new RFi0NoM(obj4, clntcv2m2, context, obj52, z2, 5);
                clntcv2m = clntcv2m2;
                a9wpCYS2.IlzY9q(rFi0NoM);
                puAd90CU YjE2wtb22 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) rFi0NoM, a9wpCYS2, i4);
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                xxxBs8 LyrUgTu22 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.yzolvGg, EffectDef_vg0.l844Z), 10.0f);
                String str42 = str;
                uTZMx f6rOkeW22 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                int hashCode22 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg22 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu22);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n22 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW22);
                PoseTrack_B4nhmkOZi b4nhmkOZi22 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi22, yzolvGg22);
                PoseTrack_B4nhmkOZi b4nhmkOZi32 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode22, a9wpCYS2, hashCode22, b4nhmkOZi32);
                PoseTrack_B4nhmkOZi b4nhmkOZi42 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi42, hnbcH3);
                UgSSdblux(ul9uLJUM22.f6rOkeW, arrayList2, a9wpCYS2, 0);
                clnTCv2M clntcv2m32 = clntcv2m;
                Context context32 = context;
                z3 = z2;
                int i62 = i5;
                int i72 = i2;
                OeH2scV0n oeH2scV0n32 = oeH2scV0n;
                PoseTrack_SOH0xex.whjgU(clntcv2m.I98Im(arrayList2.size()), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                xxxBs8 vnhhF08tq2 = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
                wf0ukyY f6rOkeW32 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg32 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq2);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, f6rOkeW32);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi22, yzolvGg32);
                if (!a9wpCYS.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi32);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi42, hnbcH22);
                PKZt48 kYyJL6z2 = Timeline_vOY1MgJ.kYyJL6z();
                String udFZ2CUi2 = clntcv2m32.udFZ2CUi();
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 != obj3) {
                }
                ul9uLJUM(3456, 0, a9wpCYS, (OeH2scV0n) NypfFTf2, kYyJL6z2, udFZ2CUi2, true);
                PKZt48 rDKpR12 = EffectDef_dw.rDKpR1();
                String FCVyy1xiG2 = clntcv2m32.FCVyy1xiG();
                ADIKda2 = a9wpCYS.ADIKda(context32) | a9wpCYS.ADIKda(clntcv2m32) | (i62 != 2048) | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (ADIKda2) {
                }
                Object vXhchD0J72 = new VXhchD0J7(ejq77r6rn, clntcv2m32, context32, dlg4i, z3);
                Ads_z4 = z3;
                a9wpCYS.IlzY9q(vXhchD0J72);
                NypfFTf3 = vXhchD0J72;
                ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf3, rDKpR12, FCVyy1xiG2, false);
                a9wpCYS.rinpGNjq6(554527977);
                PKZt48 lfEweIeJ2 = EffectDef_dw.lfEweIeJ();
                String CYkWFktKI2 = clntcv2m32.CYkWFktKI();
                ADIKda3 = a9wpCYS.ADIKda(YjE2wtb22);
                NypfFTf4 = a9wpCYS.NypfFTf();
                if (!ADIKda3) {
                }
                NypfFTf4 = new hm9c1y2(YjE2wtb22, 4);
                a9wpCYS.IlzY9q(NypfFTf4);
                ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf4, lfEweIeJ2, CYkWFktKI2, false);
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(true);
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                }
                a9wpCYS2.VqSO4Lt(z5);
            } else {
                Float f = (Float) hyAptSK.ul9uLJUM.get("header");
                if ((f != null ? f.floatValue() : 1.0f) >= 0.5f) {
                    Ads_z = true;
                    pv pvVar22 = vjHMP.f6rOkeW;
                    l844Z2 = vjHMP.l844Z(hyAptSK.l844Z);
                    EuSnp ul9uLJUM222 = vjHMP.ul9uLJUM(l844Z2, Ads_z);
                    ArrayList arrayList22 = ul9uLJUM222.whjgU;
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (NypfFTf == obj3) {
                    }
                    bcOBOeMNL bcoboemnl222 = (bcOBOeMNL) NypfFTf;
                    boolean ADIKda422 = a9wpCYS2.ADIKda(obj4) | a9wpCYS2.ADIKda(context2) | a9wpCYS2.ADIKda(clntcv2m2);
                    i3 = i2 & 7168;
                    pCMOplmOO2 = ADIKda422 | (i3 != 2048) | a9wpCYS2.pCMOplmOO(Ads_z);
                    Object NypfFTf622 = a9wpCYS2.NypfFTf();
                    if (pCMOplmOO2) {
                    }
                    z2 = Ads_z;
                    i4 = 0;
                    Object obj522 = obj;
                    str = l844Z2;
                    context = context2;
                    i5 = i3;
                    rFi0NoM = new RFi0NoM(obj4, clntcv2m2, context, obj522, z2, 5);
                    clntcv2m = clntcv2m2;
                    a9wpCYS2.IlzY9q(rFi0NoM);
                    puAd90CU YjE2wtb222 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) rFi0NoM, a9wpCYS2, i4);
                    Ag92vGOx1 ag92vGOx122 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 LyrUgTu222 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx122, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.yzolvGg, EffectDef_vg0.l844Z), 10.0f);
                    String str422 = str;
                    uTZMx f6rOkeW222 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode222 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg222 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu222);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n222 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi52 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi52, f6rOkeW222);
                    PoseTrack_B4nhmkOZi b4nhmkOZi222 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi222, yzolvGg222);
                    PoseTrack_B4nhmkOZi b4nhmkOZi322 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode222, a9wpCYS2, hashCode222, b4nhmkOZi322);
                    PoseTrack_B4nhmkOZi b4nhmkOZi422 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi422, hnbcH32);
                    UgSSdblux(ul9uLJUM222.f6rOkeW, arrayList22, a9wpCYS2, 0);
                    clnTCv2M clntcv2m322 = clntcv2m;
                    Context context322 = context;
                    z3 = z2;
                    int i622 = i5;
                    int i722 = i2;
                    OeH2scV0n oeH2scV0n322 = oeH2scV0n;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.I98Im(arrayList22.size()), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    xxxBs8 vnhhF08tq22 = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx122, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
                    wf0ukyY f6rOkeW322 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                    hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg322 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq22);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi52, f6rOkeW322);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi222, yzolvGg322);
                    if (!a9wpCYS.w1oFEcp8) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi322);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi422, hnbcH222);
                    PKZt48 kYyJL6z22 = Timeline_vOY1MgJ.kYyJL6z();
                    String udFZ2CUi22 = clntcv2m322.udFZ2CUi();
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 != obj3) {
                    }
                    ul9uLJUM(3456, 0, a9wpCYS, (OeH2scV0n) NypfFTf2, kYyJL6z22, udFZ2CUi22, true);
                    PKZt48 rDKpR122 = EffectDef_dw.rDKpR1();
                    String FCVyy1xiG22 = clntcv2m322.FCVyy1xiG();
                    ADIKda2 = a9wpCYS.ADIKda(context322) | a9wpCYS.ADIKda(clntcv2m322) | (i622 != 2048) | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (ADIKda2) {
                    }
                    Object vXhchD0J722 = new VXhchD0J7(ejq77r6rn, clntcv2m322, context322, dlg4i, z3);
                    Ads_z4 = z3;
                    a9wpCYS.IlzY9q(vXhchD0J722);
                    NypfFTf3 = vXhchD0J722;
                    ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf3, rDKpR122, FCVyy1xiG22, false);
                    a9wpCYS.rinpGNjq6(554527977);
                    PKZt48 lfEweIeJ22 = EffectDef_dw.lfEweIeJ();
                    String CYkWFktKI22 = clntcv2m322.CYkWFktKI();
                    ADIKda3 = a9wpCYS.ADIKda(YjE2wtb222);
                    NypfFTf4 = a9wpCYS.NypfFTf();
                    if (!ADIKda3) {
                    }
                    NypfFTf4 = new hm9c1y2(YjE2wtb222, 4);
                    a9wpCYS.IlzY9q(NypfFTf4);
                    ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf4, lfEweIeJ22, CYkWFktKI22, false);
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.VqSO4Lt(true);
                    a9wpCYS.VqSO4Lt(true);
                    if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                    }
                    a9wpCYS2.VqSO4Lt(z5);
                }
                Ads_z = false;
                pv pvVar222 = vjHMP.f6rOkeW;
                l844Z2 = vjHMP.l844Z(hyAptSK.l844Z);
                EuSnp ul9uLJUM2222 = vjHMP.ul9uLJUM(l844Z2, Ads_z);
                ArrayList arrayList222 = ul9uLJUM2222.whjgU;
                NypfFTf = a9wpCYS2.NypfFTf();
                if (NypfFTf == obj3) {
                }
                bcOBOeMNL bcoboemnl2222 = (bcOBOeMNL) NypfFTf;
                boolean ADIKda4222 = a9wpCYS2.ADIKda(obj4) | a9wpCYS2.ADIKda(context2) | a9wpCYS2.ADIKda(clntcv2m2);
                i3 = i2 & 7168;
                pCMOplmOO2 = ADIKda4222 | (i3 != 2048) | a9wpCYS2.pCMOplmOO(Ads_z);
                Object NypfFTf6222 = a9wpCYS2.NypfFTf();
                if (pCMOplmOO2) {
                }
                z2 = Ads_z;
                i4 = 0;
                Object obj5222 = obj;
                str = l844Z2;
                context = context2;
                i5 = i3;
                rFi0NoM = new RFi0NoM(obj4, clntcv2m2, context, obj5222, z2, 5);
                clntcv2m = clntcv2m2;
                a9wpCYS2.IlzY9q(rFi0NoM);
                puAd90CU YjE2wtb2222 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) rFi0NoM, a9wpCYS2, i4);
                Ag92vGOx1 ag92vGOx1222 = Ag92vGOx1.f6rOkeW;
                xxxBs8 LyrUgTu2222 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1222, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.yzolvGg, EffectDef_vg0.l844Z), 10.0f);
                String str4222 = str;
                uTZMx f6rOkeW2222 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                int hashCode2222 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2222 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH322 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2222);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n2222 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi522 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi522, f6rOkeW2222);
                PoseTrack_B4nhmkOZi b4nhmkOZi2222 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2222, yzolvGg2222);
                PoseTrack_B4nhmkOZi b4nhmkOZi3222 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode2222, a9wpCYS2, hashCode2222, b4nhmkOZi3222);
                PoseTrack_B4nhmkOZi b4nhmkOZi4222 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4222, hnbcH322);
                UgSSdblux(ul9uLJUM2222.f6rOkeW, arrayList222, a9wpCYS2, 0);
                clnTCv2M clntcv2m3222 = clntcv2m;
                Context context3222 = context;
                z3 = z2;
                int i6222 = i5;
                int i7222 = i2;
                OeH2scV0n oeH2scV0n3222 = oeH2scV0n;
                PoseTrack_SOH0xex.whjgU(clntcv2m.I98Im(arrayList222.size()), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                xxxBs8 vnhhF08tq222 = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1222, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
                wf0ukyY f6rOkeW3222 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg3222 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq222);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi522, f6rOkeW3222);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2222, yzolvGg3222);
                if (!a9wpCYS.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3222);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4222, hnbcH2222);
                PKZt48 kYyJL6z222 = Timeline_vOY1MgJ.kYyJL6z();
                String udFZ2CUi222 = clntcv2m3222.udFZ2CUi();
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 != obj3) {
                }
                ul9uLJUM(3456, 0, a9wpCYS, (OeH2scV0n) NypfFTf2, kYyJL6z222, udFZ2CUi222, true);
                PKZt48 rDKpR1222 = EffectDef_dw.rDKpR1();
                String FCVyy1xiG222 = clntcv2m3222.FCVyy1xiG();
                ADIKda2 = a9wpCYS.ADIKda(context3222) | a9wpCYS.ADIKda(clntcv2m3222) | (i6222 != 2048) | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (ADIKda2) {
                }
                Object vXhchD0J7222 = new VXhchD0J7(ejq77r6rn, clntcv2m3222, context3222, dlg4i, z3);
                Ads_z4 = z3;
                a9wpCYS.IlzY9q(vXhchD0J7222);
                NypfFTf3 = vXhchD0J7222;
                ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf3, rDKpR1222, FCVyy1xiG222, false);
                a9wpCYS.rinpGNjq6(554527977);
                PKZt48 lfEweIeJ222 = EffectDef_dw.lfEweIeJ();
                String CYkWFktKI222 = clntcv2m3222.CYkWFktKI();
                ADIKda3 = a9wpCYS.ADIKda(YjE2wtb2222);
                NypfFTf4 = a9wpCYS.NypfFTf();
                if (!ADIKda3) {
                }
                NypfFTf4 = new hm9c1y2(YjE2wtb2222, 4);
                a9wpCYS.IlzY9q(NypfFTf4);
                ul9uLJUM(0, 4, a9wpCYS, (OeH2scV0n) NypfFTf4, lfEweIeJ222, CYkWFktKI222, false);
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(true);
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                }
                a9wpCYS2.VqSO4Lt(z5);
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new UdtMNj(hyAptSK, list, j, dlg4i, i, 3);
        }
    }

    public static final S5IhT rinpGNjq6(sBrs9isV1 sbrs9isv1, int i) {
        S5IhT s5IhT = ((WPeoRG) sbrs9isv1).ADIKda.K9OlLG;
        s5IhT.getClass();
        if (s5IhT.VlVBNV4cW() != sbrs9isv1 || !t4i8nQeR.HFMOOd6dn(i)) {
            return s5IhT;
        }
        S5IhT s5IhT2 = s5IhT.kYyJL6z;
        s5IhT2.getClass();
        return s5IhT2;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 42 */
    public static final void rj2oTU(int i, PoseTrack_A9wpCYS a9wpCYS) {
        d1j8kzvbl v1apS;
        kqX6QuKU kqx6quku;
        a9wpCYS.tGbU5au(-495362056);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(eg98Qv.whjgU, a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            String str = (String) wZgCypW2.getValue();
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(wZgCypW2) | a9wpCYS.ADIKda(context);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                NypfFTf2 = new o1cGhLgA(wZgCypW2, context, bcoboemnl, (Skjdi) null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, str);
            ((Boolean) bcoboemnl.getValue()).booleanValue();
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                return;
            } else {
                kqx6quku = new kqX6QuKU(i, 27);
            }
        } else {
            a9wpCYS.VIhQS3();
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                return;
            } else {
                kqx6quku = new kqX6QuKU(i, 26);
            }
        }
        v1apS.ul9uLJUM = kqx6quku;
    }

    public static final MKA2OqNGg tGbU5au(sBrs9isV1 sbrs9isv1) {
        S5IhT s5IhT = ((WPeoRG) sbrs9isv1).ADIKda.K9OlLG;
        if (s5IhT != null) {
            return s5IhT.LjzdkTaiR;
        }
        throw v9PYFr2V.l844Z("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final void u7AVZt5(Model3D_eCfmV ecfmv, Z0ijdx5D z0ijdx5D, boolean Ads_z, dLG4I dlg4i, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj;
        int i2;
        int i3;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-23759924);
        int i4 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS2);
            String str = z0ijdx5D.whjgU;
            boolean z3 = z0ijdx5D.ADIKda;
            float f = z0ijdx5D.HFMOOd6dn;
            float f2 = z0ijdx5D.UgSSdblux;
            float f3 = z0ijdx5D.l844Z;
            boolean Ads_z4 = z0ijdx5D.AAWjF6fH;
            Timeline_L4D3H2.lfEweIeJ(str, null, a9wpCYS2, 0, 2);
            int i5 = i4 & 7168;
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D) | (i5 == 2048);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == ss1Var) {
                NypfFTf = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, 1);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            int i6 = i4 >> 3;
            efpUr(z0ijdx5D, (dLG4I) NypfFTf, a9wpCYS2, i6 & 14);
            String ofBXz = clntcv2m.ofBXz();
            boolean HFMOOd6dn3 = (i5 == 2048) | a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, 2);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            qLct9R1Ik(ofBXz, Ads_z4, (dLG4I) NypfFTf2, a9wpCYS2, 0);
            List JZEutWJ5 = clntcv2m.JZEutWJ5();
            St4UAfYYV.ETXmI.getClass();
            OymPr oymPr = St4UAfYYV.LyrUgTu;
            Iterator it = oymPr.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                St4UAfYYV st4UAfYYV = (St4UAfYYV) next;
                if (st4UAfYYV.ADIKda == f3 && st4UAfYYV.AAWjF6fH == f2 && st4UAfYYV.QVd7WzeM == f) {
                    obj = next;
                    break;
                }
            }
            oymPr.getClass();
            int indexOf = oymPr.indexOf((St4UAfYYV) obj);
            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D) | (i5 == 2048) | a9wpCYS2.ADIKda(oymPr);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new UI_vCrHxP(oymPr, dlg4i, nxY6Wnl, z0ijdx5D);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            Timeline_L4D3H2.ul9uLJUM(JZEutWJ5, indexOf, (dLG4I) NypfFTf3, false, a9wpCYS2, 0, 8);
            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
            String ykdJZaf9L = clntcv2m.ykdJZaf9L();
            boolean HFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i5 == 2048);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            int i7 = 3;
            if (HFMOOd6dn5 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, i7);
                a9wpCYS3.IlzY9q(NypfFTf4);
            }
            wZgCypW(f3, 0, a9wpCYS3, (dLG4I) NypfFTf4, ykdJZaf9L);
            String Fig1wpg = clntcv2m.Fig1wpg();
            boolean HFMOOd6dn6 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i5 == 2048);
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf5 == ss1Var) {
                NypfFTf5 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, 4);
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            wZgCypW(f2, 0, a9wpCYS3, (dLG4I) NypfFTf5, Fig1wpg);
            String Cg5pP93o = clntcv2m.Cg5pP93o();
            boolean HFMOOd6dn7 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i5 == 2048);
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf6 == ss1Var) {
                NypfFTf6 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, 5);
                a9wpCYS3.IlzY9q(NypfFTf6);
            }
            wZgCypW(f, 0, a9wpCYS3, (dLG4I) NypfFTf6, Cg5pP93o);
            String roKxPZAdt = clntcv2m.roKxPZAdt();
            boolean HFMOOd6dn8 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i5 == 2048);
            Object NypfFTf7 = a9wpCYS3.NypfFTf();
            int Ads_i8 = 6;
            if (HFMOOd6dn8 || NypfFTf7 == ss1Var) {
                NypfFTf7 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, Ads_i8);
                a9wpCYS3.IlzY9q(NypfFTf7);
            }
            qLct9R1Ik(roKxPZAdt, z3, (dLG4I) NypfFTf7, a9wpCYS3, 0);
            if (z3) {
                a9wpCYS3.rinpGNjq6(839196237);
                int JYycKj = ModelVideoImportPipeline.JYycKj(z0ijdx5D.pCMOplmOO);
                if (JYycKj < 0) {
                    JYycKj = 0;
                }
                String e4BUi9G = clntcv2m.e4BUi9G();
                i2 = 6;
                yLL1s yll1s = new yLL1s(0, Math.max(org.mozilla.javascript.Context.VERSION_ES6, JYycKj), 1);
                Object NypfFTf8 = a9wpCYS3.NypfFTf();
                if (NypfFTf8 == ss1Var) {
                    NypfFTf8 = new tSurZN(9);
                    a9wpCYS3.IlzY9q(NypfFTf8);
                }
                dLG4I dlg4i2 = (dLG4I) NypfFTf8;
                boolean HFMOOd6dn9 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i5 == 2048);
                Object NypfFTf9 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn9 || NypfFTf9 == ss1Var) {
                    NypfFTf9 = new u6GMxb(dlg4i, nxY6Wnl, z0ijdx5D, 7);
                    a9wpCYS3.IlzY9q(NypfFTf9);
                }
                i3 = 3;
                VqSO4Lt(e4BUi9G, JYycKj, yll1s, dlg4i2, (dLG4I) NypfFTf9, a9wpCYS3, 3072);
                a9wpCYS3 = a9wpCYS3;
                z2 = false;
            } else {
                i2 = 6;
                i3 = 3;
                z2 = false;
                a9wpCYS3.rinpGNjq6(820336054);
            }
            a9wpCYS3.VqSO4Lt(z2);
            YjE2wtb2(ecfmv, z0ijdx5D, dlg4i, a9wpCYS3, (i4 & Token.VAR) | (i6 & 896));
            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS3));
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, i2);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, vnhhF08tq);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
            K9OlLG(i6 & 7168, a9wpCYS3, oeH2scV0n, EffectDef_wMIEmhTEE.tbvUv(), clntcv2m.NwevhMXu(), Ads_z && Ads_z4);
            K9OlLG(((i4 >> i2) & 7168) | (i4 & 896), a9wpCYS, oeH2scV0n2, EffectDef_a21.w1oFEcp8(), clntcv2m.HlWaGV(), Ads_z);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            if (ecfmv.DeqBrqJkz(EffectDef_AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW))) {
                a9wpCYS2.rinpGNjq6(820336054);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(-1358379168);
                PoseTrack_SOH0xex.whjgU(clntcv2m.wcOHhm(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_rKEKClb(ecfmv, z0ijdx5D, Ads_z, dlg4i, oeH2scV0n, oeH2scV0n2, i);
        }
    }

    public static void udFZ2CUi(float[] fArr, float[] fArr2) {
        gUgBW1mY gugbw1my = HnToppe.f6rOkeW;
        int length = fArr.length / 2;
        float f = -3.4028235E38f;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = -3.4028235E38f;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            float f5 = fArr[i2];
            float f6 = fArr[i2 + 1];
            if (Math.abs(f5) <= Float.MAX_VALUE && Math.abs(f6) <= Float.MAX_VALUE) {
                if (f5 < f2) {
                    f2 = f5;
                }
                if (f5 > f) {
                    f = f5;
                }
                if (f6 < f3) {
                    f3 = f6;
                }
                if (f6 > f4) {
                    f4 = f6;
                }
            }
        }
        if (f2 > f) {
            fArr2[0] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            return;
        }
        fArr2[0] = f2 - 1.0f;
        fArr2[1] = f3 - 1.0f;
        fArr2[2] = f + 1.0f;
        fArr2[3] = f4 + 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(int i, int i2, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        boolean z2;
        boolean z3;
        d1j8kzvbl v1apS;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-459523926);
        int i3 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = Ads_z;
            i3 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH;
            if ((i & 3072) == 0) {
                i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
            }
            byte Ads_b = 0;
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
                a9wpCYS2.VIhQS3();
                z3 = z2;
            } else {
                boolean Ads_z4 = i4 != 0 ? false : z2;
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 VqSO4Lt2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.VqSO4Lt(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(ag92vGOx1, 40.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(7.0f)), Ads_z4 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 8.0f, 7.0f, 12.0f, 7.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, VqSO4Lt2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), Ads_z4 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.LjzdkTaiR, a9wpCYS2, (i3 & 14) | 432, 0);
                PoseTrack_SOH0xex.whjgU(str, null, Ads_z4 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i3 >> 3) & 14) | 1597440, 24576, 245674);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                z3 = Ads_z4;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new IXpCXPDXa(pKZt48, str, z3, oeH2scV0n, i, i2, 2);
                return;
            }
            return;
        }
        z2 = Ads_z;
        if ((i & 3072) == 0) {
        }
        byte b2 = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static final void v1apS(String str, boolean Ads_z, OeH2scV0n oeH2scV0n, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Integer num;
        boolean z2;
        a9wpCYS.tGbU5au(-1681109983);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            int i4 = i2 & Token.DOT;
            boolean Ads_z4 = z3 | (i4 == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z4 || NypfFTf == ss1Var) {
                ArrayList nRQYckxJL = nRQYckxJL(vjHMP.whjgU(str));
                Iterator it = nRQYckxJL.iterator();
                if (it.hasNext()) {
                    Integer valueOf = Integer.valueOf(((List) it.next()).size());
                    while (it.hasNext()) {
                        Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                    num = valueOf;
                } else {
                    num = null;
                }
                int intValue = num != null ? num.intValue() : 0;
                if (intValue < 1) {
                    intValue = 1;
                }
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(nRQYckxJL, 10));
                int size = nRQYckxJL.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = nRQYckxJL.get(i5);
                    i5++;
                    List list = (List) obj;
                    ArrayList arrayList2 = new ArrayList(intValue);
                    int i6 = 0;
                    while (i6 < intValue) {
                        String str2 = (String) BVWVeKmIb.rhcemTaC(list, i6);
                        int i7 = i6;
                        arrayList2.add(str2 == null ? "" : str2);
                        i6 = i7 + 1;
                    }
                    arrayList.add(arrayList2);
                }
                if (Ads_z) {
                    Object obj2 = (List) BVWVeKmIb.Jtx7w0m(arrayList);
                    if (obj2 == 0) {
                        obj2 = new ArrayList(intValue);
                        for (int Ads_i8 = 0; Ads_i8 < intValue; Ads_i8++) {
                            obj2.add("");
                        }
                    }
                    z2 = true;
                    NypfFTf = new DataModel_yluye(obj2, BVWVeKmIb.ICM9sxe(arrayList, 1));
                } else {
                    z2 = true;
                    ArrayList arrayList3 = new ArrayList(intValue);
                    for (int UI_i9 = 0; UI_i9 < intValue; UI_i9++) {
                        arrayList3.add("");
                    }
                    NypfFTf = new DataModel_yluye(arrayList3, arrayList);
                }
                a9wpCYS.IlzY9q(NypfFTf);
            } else {
                z2 = true;
            }
            DataModel_yluye yluyeVar = (DataModel_yluye) NypfFTf;
            boolean z5 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z5 || NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(yluyeVar.ADIKda);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            boolean z6 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(yluyeVar.AAWjF6fH);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
            boolean z7 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (z7 || NypfFTf4 == ss1Var) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n, new eoLs3DHP(3), EffectDef_ahYTF0COw.ABtCvv(-2088381256, new PoseTrack_hAAUys(clntcv2m, (bcOBOeMNL) NypfFTf4, bcoboemnl, bcoboemnl2, oeH2scV0n, hZG6iE9, 0), a9wpCYS), a9wpCYS, 438, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vLDbb7rza(str, Ads_z, oeH2scV0n, hZG6iE9, i, 6);
        }
    }

    public static DataModel_yluye vm8bbaTX(String str) {
        str.getClass();
        if (!str.startsWith("bone:")) {
            return null;
        }
        String IlzY9q = FrFCZD.IlzY9q(str, "bone:");
        String RB9Whqf = FrFCZD.RB9Whqf(IlzY9q, ':', "");
        String Jtx7w0m = FrFCZD.Jtx7w0m(IlzY9q, ':', "");
        if (!RJNeFuOXC(RB9Whqf) || Jtx7w0m.length() != 10 || !Jtx7w0m.startsWith("rotation.")) {
            return null;
        }
        char WfEYtijf = FrFCZD.WfEYtijf(Jtx7w0m);
        if (FrFCZD.EdgpIq("xyz", WfEYtijf)) {
            return new DataModel_yluye(RB9Whqf, Character.valueOf(WfEYtijf));
        }
        return null;
    }

    public static final String vnhhF08tq(List list, boolean Ads_z) {
        if (!Ads_z || list.isEmpty()) {
            pv pvVar = vjHMP.f6rOkeW;
            return vjHMP.f6rOkeW(iSrlW8ZYG.ADIKda, list, false);
        }
        pv pvVar2 = vjHMP.f6rOkeW;
        return vjHMP.f6rOkeW((List) BVWVeKmIb.K54fJgGL(list), BVWVeKmIb.ICM9sxe(list, 1), true);
    }

    public static DataModel_yluye w1oFEcp8(int i, int i2, int i3) {
        return ((((i3 / 90) % 4) + 4) % 4) % 2 == 1 ? new DataModel_yluye(Integer.valueOf(i2), Integer.valueOf(i)) : new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final void wDcZsq(Model3D_eCfmV ecfmv, String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-814958509);
        int i2 = (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean DeqBrqJkz = ecfmv.DeqBrqJkz(str);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx1, 40.0f);
            boolean ADIKda2 = ((i2 & Token.DOT) == 32) | ((i2 & 896) == 256) | a9wpCYS.ADIKda(ecfmv);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj) {
                NypfFTf = new qIPloBmp(dlg4i, ecfmv, str, i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 HFMOOd6dn2 = MediaCodec_X5PRUel.HFMOOd6dn(wZgCypW2, DeqBrqJkz, null, null, (OeH2scV0n) NypfFTf, 14);
            boolean ADIKda3 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf2 == obj) {
                NypfFTf2 = new ROs9uS2J(11, clntcv2m);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Timeline_an1.QVd7WzeM(16.0f, ecfmv.A05T2PMh(str), 0L, !ecfmv.DVehOvVpO(str).isEmpty() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), a9wpCYS, 196614, 20);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new t37QmxP(ecfmv, str, dlg4i, i, 0);
        }
    }

    public static final void wG8XtF(Model3D_eCfmV ecfmv, Z0ijdx5D z0ijdx5D, boolean Ads_z, OeH2scV0n oeH2scV0n, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1756765120);
        int i2 = 4;
        int i3 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String K9OlLG2 = EffectDef_AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = Timeline_L4D3H2.whjgU;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux2, 40.0f), kw71SC.whjgU(8.0f));
            long j = Ads_z ? Timeline_L4D3H2.f6rOkeW : XcKdE5p6S.K9OlLG;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(kYyJL6z, j, tkgrjv);
            boolean z2 = (i3 & 896) == 256;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tWZdrgNAJ(i2, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.HFMOOd6dn(PoseTrack_JJERC.f6rOkeW(whjgU2, false, (dLG4I) NypfFTf), false, null, null, oeH2scV0n, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 8.0f), kw71SC.f6rOkeW), z0ijdx5D.AAWjF6fH ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS, tkgrjv), a9wpCYS2, 0);
            AudioDecodeAAC_Merged.pCMOplmOO(z0ijdx5D.whjgU, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 3456, 1008);
            AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.aTnTW(z0ijdx5D.ezDzCv6.size()), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1010);
            a9wpCYS2 = a9wpCYS;
            wDcZsq(ecfmv, K9OlLG2, dlg4i, a9wpCYS2, (i3 & 14) | ((i3 >> 6) & 896));
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_e1hDne(ecfmv, z0ijdx5D, Ads_z, oeH2scV0n, dlg4i, i);
        }
    }

    public static final void wZgCypW(float f, int i, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, String str) {
        a9wpCYS.tGbU5au(-1851954978);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f), 0, 100);
            yLL1s yll1s = new yLL1s(0, 100, 1);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = new tSurZN(7);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf;
            boolean Ads_z = (i2 & 896) == 256;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf2 == ss1Var) {
                NypfFTf2 = new iQi7puyI(dlg4i, 3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            VqSO4Lt(str, Nz1TwXGk, yll1s, dlg4i2, (dLG4I) NypfFTf2, a9wpCYS, (i2 & 14) | 3072);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new nhUTGq1hN(str, f, dlg4i, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(WTz79Z wTz79Z, AQxJ86p36 aQxJ86p36, boolean Ads_z, OeH2scV0n oeH2scV0n, dLG4I dlg4i, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String kKNQMheG;
        Object obj;
        boolean ADIKda2;
        Object NypfFTf;
        int hashCode;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1079189097);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(wTz79Z) ? 4 : 2) | (a9wpCYS2.ADIKda(aQxJ86p36) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float f = wTz79Z.ul9uLJUM;
            String str = wTz79Z.whjgU;
            int JYycKj = ModelVideoImportPipeline.JYycKj(f);
            if (JYycKj < 1) {
                JYycKj = 1;
            }
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(wTz79Z.f6rOkeW);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf2 == obj2) {
                NypfFTf2 = Integer.valueOf(Math.max(org.mozilla.javascript.Context.VERSION_ES6, JYycKj * 2));
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            int intValue = ((Number) NypfFTf2).intValue();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i3 = Timeline_L4D3H2.whjgU;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(UgSSdblux2, 40.0f), kw71SC.whjgU(8.0f)), Ads_z ? Timeline_L4D3H2.f6rOkeW : XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean z2 = (i2 & 896) == 256;
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf3 == obj2) {
                NypfFTf3 = new tWZdrgNAJ(3, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.HFMOOd6dn(PoseTrack_JJERC.f6rOkeW(whjgU2, false, (dLG4I) NypfFTf3), false, null, null, oeH2scV0n, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n3);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            Ary37 ary37 = (Ary37) aQxJ86p36.whjgU.get(str);
            if (ary37 == null || (kKNQMheG = PoseTrack_vkKG5k.UgSSdblux(ary37)) == null) {
                kKNQMheG = clntcv2m.kKNQMheG(str);
            }
            int i4 = JYycKj;
            AudioDecodeAAC_Merged.pCMOplmOO(kKNQMheG, K1RHrz.rj2oTU(ag92vGOx1, 96.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3504, 1008);
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n3);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            boolean l844Z2 = a9wpCYS.l844Z(intValue) | ((i2 & 57344) == 16384) | a9wpCYS.l844Z(i4);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (l844Z2) {
                obj = obj2;
            } else {
                obj = obj2;
                if (NypfFTf4 != obj) {
                    Object obj3 = obj;
                    EffectDef_sZJ9jWcP.f6rOkeW(i4, (dLG4I) NypfFTf4, new yLL1s(1, Math.max(intValue, i4), 1), null, null, 0, false, 0L, K1RHrz.ezDzCv6, a9wpCYS, 100663296, 248);
                    a9wpCYS.VqSO4Lt(true);
                    xxxBs8 HFMOOd6dn3 = MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.wZgCypW(ag92vGOx1, 40.0f), false, null, null, oeH2scV0n2, 15);
                    ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!ADIKda2 || NypfFTf == obj3) {
                        NypfFTf = new ROs9uS2J(12, clntcv2m);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn3, false, (dLG4I) NypfFTf);
                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW3);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(oeH2scV0n3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
                    a9wpCYS2 = a9wpCYS;
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_vg0.wDcZsq(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
                    a9wpCYS2.VqSO4Lt(true);
                    a9wpCYS2.VqSO4Lt(true);
                }
            }
            NypfFTf4 = new S69OETvCT(dlg4i, intValue, i4, 0);
            a9wpCYS.IlzY9q(NypfFTf4);
            Object obj32 = obj;
            EffectDef_sZJ9jWcP.f6rOkeW(i4, (dLG4I) NypfFTf4, new yLL1s(1, Math.max(intValue, i4), 1), null, null, 0, false, 0L, K1RHrz.ezDzCv6, a9wpCYS, 100663296, 248);
            a9wpCYS.VqSO4Lt(true);
            xxxBs8 HFMOOd6dn32 = MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.wZgCypW(ag92vGOx1, 40.0f), false, null, null, oeH2scV0n2, 15);
            ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            NypfFTf = a9wpCYS.NypfFTf();
            if (!ADIKda2) {
            }
            NypfFTf = new ROs9uS2J(12, clntcv2m);
            a9wpCYS.IlzY9q(NypfFTf);
            xxxBs8 f6rOkeW32 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn32, false, (dLG4I) NypfFTf);
            BrWb7v ul9uLJUM32 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg42 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW32);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM32);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg42);
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH32);
            a9wpCYS2 = a9wpCYS;
            PoseTrack_kDhNd.f6rOkeW(EffectDef_vg0.wDcZsq(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_rKEKClb(wTz79Z, aQxJ86p36, Ads_z, oeH2scV0n, dlg4i, oeH2scV0n2, i);
        }
    }

    public static final void yzolvGg(String str, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        str.getClass();
        a9wpCYS.tGbU5au(916275144);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16);
        int i3 = 1;
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            int i5 = i2 & 14;
            boolean Ads_z = i5 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn2 = (i5 == 4) | a9wpCYS.HFMOOd6dn(bcoboemnl);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                NypfFTf2 = new UI_xQfjhxRp(str, bcoboemnl, i3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(str, (dLG4I) NypfFTf2, a9wpCYS);
            Bitmap bitmap = (Bitmap) bcoboemnl.getValue();
            if (bitmap != null) {
                a9wpCYS.rinpGNjq6(72130294);
                Timeline_an1.AAWjF6fH(new Graphics_d1CbL(bitmap), null, xxxbs8, null, a9wpCYS, ((i2 << 3) & 896) | 48, 248);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(72132116);
                PoseTrack_kDhNd.f6rOkeW(jW6AA4Gg.f6rOkeW(), null, xxxbs8, XcKdE5p6S.nxY6Wnl, a9wpCYS, ((i2 << 3) & 896) | 3120, 0);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LdJvpVTDV(str, xxxbs8, i, i4);
        }
    }
}
