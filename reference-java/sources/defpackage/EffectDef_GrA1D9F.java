package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.UserManager;
import androidx.compose.animation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class EffectDef_GrA1D9F implements SyYIMECNS {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static final /* synthetic */ int QVd7WzeM = 0;

    public static boolean AAWjF6fH(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static final void ETXmI(Graphics_YAHK1u yAHK1u, int[] iArr, double d, int[] iArr2, double[] dArr) {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                yAHK1u.f6rOkeW(dArr[i] * d * dArr[i2], iArr[iArr2[i]], iArr[iArr2[i2]]);
            }
        }
    }

    public static final PKZt48 HFMOOd6dn() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(9.0f, 1.0f));
        arrayList.add(new HjjZ8(6.0f));
        arrayList.add(new pcf73e(2.0f));
        arrayList.add(new HjjZ8(-6.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.03f, 7.39f);
        ol8hshfc.ADIKda(1.42f, -1.42f);
        ol8hshfc.l844Z(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
        ol8hshfc.ADIKda(-1.42f, 1.42f);
        ol8hshfc.ul9uLJUM(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        ol8hshfc.l844Z(-4.97f, TimelineKeyframeEngine.ezDzCv6, -9.0f, 4.03f, -9.0f, 9.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 4.97f, 4.02f, 9.0f, 9.0f, 9.0f);
        ol8hshfc.ETXmI(9.0f, -4.03f, 9.0f, -9.0f);
        ol8hshfc.ul9uLJUM(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 14.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.yzolvGg(8.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.yzolvGg(14.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static final List K9OlLG(long j, dLG4I dlg4i, HZG6iE9 hZG6iE9, BiWD0 biWD0, r6tv99dhV r6tv99dhv, Float f, String str, String str2) {
        dlg4i.getClass();
        str2.getClass();
        hZG6iE9.getClass();
        return Timeline_xc1.LjzdkTaiR(new HwgMhIkM(j, dlg4i, hZG6iE9, biWD0, r6tv99dhv, f, str2, str));
    }

    public static String LjzdkTaiR(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static final la8LY9XG LyrUgTu(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2028959455:
                if (str.equals("linear_wipe")) {
                    return la8LY9XG.QVd7WzeM;
                }
                return null;
            case -1512999658:
                if (!str.equals("chroma_key")) {
                    return null;
                }
                break;
            case -1078201347:
                if (!str.equals("luma_key")) {
                    return null;
                }
                break;
            case 750549607:
                if (str.equals("radial_wipe")) {
                    return la8LY9XG.ETXmI;
                }
                return null;
            default:
                return null;
        }
        return la8LY9XG.yzolvGg;
    }

    public static int QVd7WzeM(utsFAYc utsfayc, int i) {
        int[] iArr = utsfayc.ezDzCv6;
        if (i >= iArr.length) {
            return 0;
        }
        int i2 = iArr[i];
        int i3 = utsfayc.ul9uLJUM;
        if (i3 < 1) {
            i3 = 1;
        }
        return EffectDef_p54LN8d.Nz1TwXGk(i2, 0, i3 - 1);
    }

    public static final String UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.f6rOkeW);
        return ((Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU)).getResources().getString(i);
    }

    public static int VqSO4Lt(int i, int i2) {
        if (i2 < 0) {
            Analytics_hLre3N.wZgCypW("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int highestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = highestOneBit + highestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    public static final void ezDzCv6(String str, final List list, final Object obj, final dLG4I dlg4i, final long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-2128178235);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(obj) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            boolean Ads_z = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i3 = i2;
            uTZMx f6rOkeW = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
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
            EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j, j2, null, 0, null, a9wpCYS2, (i3 >> 3) & 65534, 224);
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == obj2) {
                NypfFTf2 = new WLwdfdEN(bcoboemnl, 13);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf2, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(863006130, new PoseTrack_lAzwWBu5(clntcv2m, bcoboemnl, 9), a9wpCYS2), a9wpCYS, 805306416, 508);
            a9wpCYS2 = a9wpCYS;
            MediaCodec_X5PRUel.l844Z(((Boolean) bcoboemnl.getValue()).booleanValue(), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(498489271, new GDlMcAC() { // from class: IG4DX8
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                    ((Integer) obj5).getClass();
                    ((TLID7F) obj3).getClass();
                    Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                    char c = 0;
                    xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                    boolean z2 = false;
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 0);
                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
                    a9wpCYS3.rinpGNjq6(1691680879);
                    for (DzgBfVgY dzgBfVgY : list) {
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
                        PoseTrack_SOH0xex.whjgU(dzgBfVgY.getLabel(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
                        a9wpCYS3 = a9wpCYS4;
                        long j3 = j;
                        float ETXmI = dzgBfVgY.ETXmI(j3);
                        PZx69Wt pZx69Wt = new PZx69Wt(dzgBfVgY.rGxYDgGQl().ADIKda, dzgBfVgY.rGxYDgGQl().AAWjF6fH);
                        xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), 40.0f);
                        boolean ADIKda2 = a9wpCYS3.ADIKda(dzgBfVgY);
                        Object NypfFTf3 = a9wpCYS3.NypfFTf();
                        ss1 ss1Var = FIgRr.f6rOkeW;
                        if (ADIKda2 || NypfFTf3 == ss1Var) {
                            NypfFTf3 = new dAeVR5T(dzgBfVgY, 2);
                            a9wpCYS3.IlzY9q(NypfFTf3);
                        }
                        xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(pCMOplmOO, false, (dLG4I) NypfFTf3);
                        Object obj6 = obj;
                        boolean ADIKda3 = a9wpCYS3.ADIKda(obj6) | a9wpCYS3.ADIKda(dzgBfVgY);
                        dLG4I dlg4i2 = dlg4i;
                        boolean HFMOOd6dn2 = ADIKda3 | a9wpCYS3.HFMOOd6dn(dlg4i2) | a9wpCYS3.UgSSdblux(j3);
                        Object NypfFTf4 = a9wpCYS3.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf4 == ss1Var) {
                            kaTj5s katj5s = new kaTj5s(obj6, dzgBfVgY, dlg4i2, j3, 3);
                            a9wpCYS3.IlzY9q(katj5s);
                            NypfFTf4 = katj5s;
                        }
                        ag92vGOx12 = ag92vGOx13;
                        PoseTrack_jBGSIfX.f6rOkeW(ETXmI, (dLG4I) NypfFTf4, f6rOkeW3, false, pZx69Wt, 0, null, null, null, a9wpCYS3, 0, 488);
                        z2 = false;
                        c = 0;
                    }
                    a9wpCYS3.VqSO4Lt(z2);
                    a9wpCYS3.VqSO4Lt(true);
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS2, 1572870, 30);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new uCAxH(str, list, obj, dlg4i, j, j2, i, 1);
        }
    }

    public static void l844Z(Graphics_YAHK1u yAHK1u, int[] iArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (i3 < 3) {
                int i4 = i2 * 3;
                int i5 = iArr[i4 + i3];
                i3++;
                int i6 = iArr[(i3 % 3) + i4];
                yAHK1u.f6rOkeW(1.0d, i5, i5);
                yAHK1u.f6rOkeW(1.0d, i6, i6);
                yAHK1u.f6rOkeW(-1.0d, i5, i6);
                yAHK1u.f6rOkeW(-1.0d, i6, i5);
            }
        }
    }

    public static final PKZt48 pCMOplmOO() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled._3dRotation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(7.52f, 21.48f);
        HFMOOd6dn.ul9uLJUM(4.25f, 19.94f, 1.91f, 16.76f, 1.55f, 13.0f);
        HFMOOd6dn.pCMOplmOO(0.05f, 13.0f);
        HFMOOd6dn.ul9uLJUM(0.56f, 19.16f, 5.71f, 24.0f, 12.0f, 24.0f);
        HFMOOd6dn.ADIKda(0.66f, -0.03f);
        v9PYFr2V.LjzdkTaiR(HFMOOd6dn, -3.81f, -3.81f, -1.33f, 1.32f);
        HFMOOd6dn.AAWjF6fH(8.41f, 14.96f);
        HFMOOd6dn.l844Z(-0.19f, TimelineKeyframeEngine.ezDzCv6, -0.37f, -0.03f, -0.52f, -0.08f);
        HFMOOd6dn.l844Z(-0.16f, -0.06f, -0.29f, -0.13f, -0.4f, -0.24f);
        HFMOOd6dn.l844Z(-0.11f, -0.1f, -0.2f, -0.22f, -0.26f, -0.37f);
        HFMOOd6dn.l844Z(-0.06f, -0.14f, -0.09f, -0.3f, -0.09f, -0.47f);
        HFMOOd6dn.HFMOOd6dn(-1.3f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.36f, 0.07f, 0.68f, 0.21f, 0.95f);
        HFMOOd6dn.l844Z(0.14f, 0.27f, 0.33f, 0.5f, 0.56f, 0.69f);
        HFMOOd6dn.l844Z(0.24f, 0.18f, 0.51f, 0.32f, 0.82f, 0.41f);
        HFMOOd6dn.l844Z(0.3f, 0.1f, 0.62f, 0.15f, 0.96f, 0.15f);
        HFMOOd6dn.l844Z(0.37f, TimelineKeyframeEngine.ezDzCv6, 0.72f, -0.05f, 1.03f, -0.15f);
        HFMOOd6dn.l844Z(0.32f, -0.1f, 0.6f, -0.25f, 0.83f, -0.44f);
        HFMOOd6dn.ETXmI(0.42f, -0.43f, 0.55f, -0.72f);
        HFMOOd6dn.l844Z(0.13f, -0.29f, 0.2f, -0.61f, 0.2f, -0.97f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.19f, -0.02f, -0.38f, -0.07f, -0.56f);
        HFMOOd6dn.l844Z(-0.05f, -0.18f, -0.12f, -0.35f, -0.23f, -0.51f);
        HFMOOd6dn.l844Z(-0.1f, -0.16f, -0.24f, -0.3f, -0.4f, -0.43f);
        HFMOOd6dn.l844Z(-0.17f, -0.13f, -0.37f, -0.23f, -0.61f, -0.31f);
        HFMOOd6dn.l844Z(0.2f, -0.09f, 0.37f, -0.2f, 0.52f, -0.33f);
        HFMOOd6dn.l844Z(0.15f, -0.13f, 0.27f, -0.27f, 0.37f, -0.42f);
        HFMOOd6dn.l844Z(0.1f, -0.15f, 0.17f, -0.3f, 0.22f, -0.46f);
        HFMOOd6dn.l844Z(0.05f, -0.16f, 0.07f, -0.32f, 0.07f, -0.48f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.36f, -0.06f, -0.68f, -0.18f, -0.96f);
        HFMOOd6dn.l844Z(-0.12f, -0.28f, -0.29f, -0.51f, -0.51f, -0.69f);
        HFMOOd6dn.l844Z(-0.2f, -0.19f, -0.47f, -0.33f, -0.77f, -0.43f);
        HFMOOd6dn.ul9uLJUM(9.1f, 8.05f, 8.76f, 8.0f, 8.39f, 8.0f);
        HFMOOd6dn.l844Z(-0.36f, TimelineKeyframeEngine.ezDzCv6, -0.69f, 0.05f, -1.0f, 0.16f);
        HFMOOd6dn.l844Z(-0.3f, 0.11f, -0.57f, 0.26f, -0.79f, 0.45f);
        HFMOOd6dn.l844Z(-0.21f, 0.19f, -0.38f, 0.41f, -0.51f, 0.67f);
        HFMOOd6dn.l844Z(-0.12f, 0.26f, -0.18f, 0.54f, -0.18f, 0.85f);
        HFMOOd6dn.HFMOOd6dn(1.3f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.17f, 0.03f, -0.32f, 0.09f, -0.45f);
        HFMOOd6dn.ETXmI(0.14f, -0.25f, 0.25f, -0.34f);
        HFMOOd6dn.l844Z(0.11f, -0.09f, 0.23f, -0.17f, 0.38f, -0.22f);
        HFMOOd6dn.l844Z(0.15f, -0.05f, 0.3f, -0.08f, 0.48f, -0.08f);
        HFMOOd6dn.l844Z(0.4f, TimelineKeyframeEngine.ezDzCv6, 0.7f, 0.1f, 0.89f, 0.31f);
        HFMOOd6dn.l844Z(0.19f, 0.2f, 0.29f, 0.49f, 0.29f, 0.86f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.18f, -0.03f, 0.34f, -0.08f, 0.49f);
        HFMOOd6dn.l844Z(-0.05f, 0.15f, -0.14f, 0.27f, -0.25f, 0.37f);
        HFMOOd6dn.l844Z(-0.11f, 0.1f, -0.25f, 0.18f, -0.41f, 0.24f);
        HFMOOd6dn.l844Z(-0.16f, 0.06f, -0.36f, 0.09f, -0.58f, 0.09f);
        HFMOOd6dn.pCMOplmOO(7.5f, 11.4f);
        HFMOOd6dn.LyrUgTu(1.03f);
        HFMOOd6dn.HFMOOd6dn(0.77f);
        HFMOOd6dn.l844Z(0.22f, TimelineKeyframeEngine.ezDzCv6, 0.42f, 0.02f, 0.6f, 0.07f);
        HFMOOd6dn.ETXmI(0.33f, 0.13f, 0.45f, 0.23f);
        HFMOOd6dn.l844Z(0.12f, 0.11f, 0.22f, 0.24f, 0.29f, 0.4f);
        HFMOOd6dn.l844Z(0.07f, 0.16f, 0.1f, 0.35f, 0.1f, 0.57f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.41f, -0.12f, 0.72f, -0.35f, 0.93f);
        HFMOOd6dn.l844Z(-0.23f, 0.23f, -0.55f, 0.33f, -0.95f, 0.33f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(16.96f, 9.04f);
        HFMOOd6dn.l844Z(-0.32f, -0.33f, -0.7f, -0.59f, -1.14f, -0.77f);
        HFMOOd6dn.l844Z(-0.43f, -0.18f, -0.92f, -0.27f, -1.46f, -0.27f);
        HFMOOd6dn.pCMOplmOO(12.0f, 8.0f);
        HFMOOd6dn.LyrUgTu(8.0f);
        HFMOOd6dn.HFMOOd6dn(2.3f);
        HFMOOd6dn.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.06f, -0.09f, 1.51f, -0.27f);
        HFMOOd6dn.l844Z(0.45f, -0.18f, 0.84f, -0.43f, 1.16f, -0.76f);
        HFMOOd6dn.l844Z(0.32f, -0.33f, 0.57f, -0.73f, 0.74f, -1.19f);
        HFMOOd6dn.l844Z(0.17f, -0.47f, 0.26f, -0.99f, 0.26f, -1.57f);
        HFMOOd6dn.LyrUgTu(-0.4f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.58f, -0.09f, -1.1f, -0.26f, -1.57f);
        HFMOOd6dn.l844Z(-0.18f, -0.47f, -0.43f, -0.87f, -0.75f, -1.2f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(16.57f, 12.2f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.42f, -0.05f, 0.79f, -0.14f, 1.13f);
        HFMOOd6dn.l844Z(-0.1f, 0.33f, -0.24f, 0.62f, -0.43f, 0.85f);
        HFMOOd6dn.l844Z(-0.19f, 0.23f, -0.43f, 0.41f, -0.71f, 0.53f);
        HFMOOd6dn.l844Z(-0.29f, 0.12f, -0.62f, 0.18f, -0.99f, 0.18f);
        H6OWkXZ5h.efpUr(HFMOOd6dn, -0.91f, 13.39f, 9.12f, 0.97f);
        HFMOOd6dn.l844Z(0.72f, TimelineKeyframeEngine.ezDzCv6, 1.27f, 0.23f, 1.64f, 0.69f);
        HFMOOd6dn.l844Z(0.38f, 0.46f, 0.57f, 1.12f, 0.57f, 1.99f);
        HFMOOd6dn.LyrUgTu(0.4f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(12.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn.ADIKda(-0.66f, 0.03f);
        HFMOOd6dn.ADIKda(3.81f, 3.81f);
        HFMOOd6dn.ADIKda(1.33f, -1.33f);
        HFMOOd6dn.l844Z(3.27f, 1.55f, 5.61f, 4.72f, 5.96f, 8.48f);
        HFMOOd6dn.HFMOOd6dn(1.5f);
        HFMOOd6dn.ul9uLJUM(23.44f, 4.84f, 18.29f, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU;
        return whjgU;
    }

    public static String qLct9R1Ik(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte Ads_b : bArr) {
            if (Ads_b == 34) {
                sb.append("\\\"");
            } else if (Ads_b == 39) {
                sb.append("\\'");
            } else if (Ads_b != 92) {
                switch (Ads_b) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\Ads_b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (Ads_b < 32 || Ads_b > 126) {
                            sb.append('\\');
                            sb.append((char) (((Ads_b >>> 6) & 3) + 48));
                            sb.append((char) (((Ads_b >>> 3) & 7) + 48));
                            sb.append((char) ((Ads_b & 7) + 48));
                            break;
                        } else {
                            sb.append((char) Ads_b);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean rGxYDgGQl(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static final G47j96X ul9uLJUM(z8QOJ z8qoj, int i, sLCBS slcbs, QM13DLl5f qM13DLl5f, boolean Ads_z, int i2) {
        G47j96X ezDzCv6 = qM13DLl5f != null ? qM13DLl5f.ezDzCv6(slcbs.whjgU.rGxYDgGQl(i)) : G47j96X.l844Z;
        float f = ezDzCv6.f6rOkeW;
        int tbvUv = z8qoj.tbvUv(2.0f);
        return new G47j96X(Ads_z ? (i2 - f) - tbvUv : f, ezDzCv6.whjgU, Ads_z ? i2 - f : tbvUv + f, ezDzCv6.ul9uLJUM);
    }

    public static boolean v1apS(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static final void wZgCypW(fREUByvd freubyvd, int i, d1Cy9SYVM d1cy9syvm) {
        fREUByvd freubyvd2;
        vu2EyTO vu2eyto = new vu2EyTO(new fREUByvd[16]);
        List ADIKda2 = freubyvd.ADIKda(false, false);
        while (true) {
            vu2eyto.l844Z(ADIKda2, vu2eyto.QVd7WzeM);
            while (true) {
                int i2 = vu2eyto.QVd7WzeM;
                if (i2 == 0) {
                    return;
                }
                freubyvd2 = (fREUByvd) vu2eyto.yzolvGg(i2 - 1);
                boolean JDp16 = AudioDecodeAAC_Merged.JDp16(freubyvd2);
                ve0l8Zy8R ve0l8zy8r = freubyvd2.ul9uLJUM;
                J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
                if (!JDp16 && !j0ipPBO.ezDzCv6(bY4lO.ADIKda)) {
                    S5IhT ul9uLJUM = freubyvd2.ul9uLJUM();
                    if (ul9uLJUM == null) {
                        throw v9PYFr2V.l844Z("Expected semantics node to have a coordinator.");
                    }
                    ulLZ5hwB udFZ2CUi = Timeline_vOY1MgJ.udFZ2CUi(Timeline_lEaEuxc.qLct9R1Ik(ul9uLJUM));
                    if (udFZ2CUi.f6rOkeW < udFZ2CUi.ezDzCv6 && udFZ2CUi.whjgU < udFZ2CUi.ul9uLJUM) {
                        Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(cSlMYE7u.l844Z);
                        if (HFMOOd6dn == null) {
                            HFMOOd6dn = null;
                        }
                        HZG6iE9 hZG6iE9 = (HZG6iE9) HFMOOd6dn;
                        Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(bY4lO.O6GpiiET);
                        io5tuv io5tuvVar = (io5tuv) (HFMOOd6dn2 != null ? HFMOOd6dn2 : null);
                        if (hZG6iE9 != null && io5tuvVar != null && ((Number) io5tuvVar.whjgU.f6rOkeW()).floatValue() > TimelineKeyframeEngine.ezDzCv6) {
                            int i3 = i + 1;
                            d1cy9syvm.invoke(new YUVYPLe(freubyvd2, i3, udFZ2CUi, ul9uLJUM));
                            wZgCypW(freubyvd2, i3, d1cy9syvm);
                        }
                    }
                }
            }
            ADIKda2 = freubyvd2.ADIKda(false, false);
        }
    }

    public static final void whjgU(Bitmap bitmap, Bitmap bitmap2, Z4gFk z4gFk, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(1918144023);
        int i2 = i | (a9wpCYS.ADIKda(bitmap) ? 4 : 2) | (a9wpCYS.ADIKda(bitmap2) ? 32 : 16) | (a9wpCYS.l844Z(z4gFk.ordinal()) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bitmap);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new Graphics_d1CbL(bitmap);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Graphics_d1CbL d1cbl = (Graphics_d1CbL) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bitmap2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = bitmap2 != null ? new Graphics_d1CbL(bitmap2) : null;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Graphics_d1CbL d1cbl2 = (Graphics_d1CbL) NypfFTf2;
            pgHyA2 yzolvGg = EffectDef_rFNUJbAal.yzolvGg(EffectDef_rFNUJbAal.BeCsUfuE("fx-reveal", a9wpCYS, 0), TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(4200, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(yzolvGg) | a9wpCYS.ADIKda(d1cbl2) | a9wpCYS.ADIKda(d1cbl) | ((i2 & 896) == 256);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                GLRender_wD1oe4 wd1oe4 = new GLRender_wD1oe4(d1cbl2, d1cbl, z4gFk, yzolvGg, 13);
                a9wpCYS.IlzY9q(wd1oe4);
                NypfFTf3 = wd1oe4;
            }
            xxxbs82 = xxxbs8;
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf3, a9wpCYS, 6);
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(bitmap, bitmap2, z4gFk, xxxbs82, i, 22);
        }
    }

    public static final float yzolvGg(float f) {
        if (f < 0.36f) {
            float f2 = f / 0.36f;
            return x81uH1X.whjgU(f2, 2.0f, 3.0f, f2 * f2);
        }
        if (f < 0.54f) {
            return 1.0f;
        }
        if (f >= 0.9f) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float f3 = (f - 0.54f) / 0.36f;
        return 1.0f - ((3.0f - (f3 * 2.0f)) * (f3 * f3));
    }

    public abstract void O6GpiiET(e71 e71Var, e71 e71Var2);

    public abstract w61 efpUr(z61 z61Var);

    public abstract boolean kYyJL6z(f71 f71Var, e71 e71Var, e71 e71Var2);

    public abstract e71 nccOKIk2y(z61 z61Var);

    public abstract void rj2oTU(e71 e71Var, Thread thread);

    public abstract boolean u7AVZt5(z61 z61Var, w61 w61Var, w61 w61Var2);

    public abstract boolean wG8XtF(f71 f71Var, Object obj, Object obj2);
}
