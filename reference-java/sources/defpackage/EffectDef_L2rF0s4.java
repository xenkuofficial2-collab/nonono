package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.eureka.keytools.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_L2rF0s4 implements SyYIMECNS {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static String ETXmI;
    public static final /* synthetic */ int QVd7WzeM = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AAWjF6fH(wrznDVW wrzndvw, AdiWBdA adiWBdA, wrznDVW wrzndvw2, WcEWMG wcEWMG, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, clnTCv2M clntcv2m, fGWhN fgwhn, GkvO8DQb gkvO8DQb) {
        String str;
        String str2;
        if (wrzndvw == null) {
            return;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof hXQHzPE1) {
            str2 = ((hXQHzPE1) bR5hKZl9).whjgU;
        } else {
            if (!(bR5hKZl9 instanceof FLGIkr)) {
                str = null;
                if (str != null) {
                    return;
                }
                d5WrvaYu d5wrvayu = (d5WrvaYu) bcoboemnl.getValue();
                wGMl1V ETXmI2 = adiWBdA.ETXmI(wrzndvw2);
                int i = ((xIoW1C) wcEWMG.pCMOplmOO.getValue()).ezDzCv6;
                if (i < 1) {
                    i = 1;
                }
                long j = 1000 / i;
                long j2 = j < 1 ? 1L : j;
                r6tv99dhV ul9uLJUM = wcEWMG.ul9uLJUM();
                bcoboemnl2.setValue(Boolean.TRUE);
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new D8kYH(str, wcEWMG, clntcv2m, adiWBdA, wrzndvw2, fgwhn, gkvO8DQb, bcoboemnl2, wrzndvw, ul9uLJUM, ETXmI2, j2, d5wrvayu, (Skjdi) null), 3);
                return;
            }
            str2 = ((FLGIkr) bR5hKZl9).whjgU;
        }
        str = str2;
        if (str != null) {
        }
    }

    public static final void ETXmI(String str, fGWhN fgwhn, float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-401423820);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(fgwhn) ? 32 : 16) | (a9wpCYS.ul9uLJUM(f) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int wG8XtF = PoseTrack_HQZUzW.wG8XtF(fgwhn);
            int LjzdkTaiR = PoseTrack_HQZUzW.LjzdkTaiR(wG8XtF);
            float f2 = LjzdkTaiR;
            int JYycKj = ModelVideoImportPipeline.JYycKj(fgwhn.ezDzCv6 * f2);
            int JYycKj2 = ModelVideoImportPipeline.JYycKj(fgwhn.ul9uLJUM * f2);
            int i4 = JYycKj + 1;
            if (JYycKj2 < i4) {
                JYycKj2 = i4;
            }
            int JYycKj3 = ModelVideoImportPipeline.JYycKj(f2 * f);
            yLL1s yll1s = new yLL1s(JYycKj, JYycKj2, 1);
            boolean l844Z = a9wpCYS.l844Z(wG8XtF);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (l844Z || NypfFTf == ss1Var) {
                NypfFTf = new GLRender_SUeOQ7x(wG8XtF, 17);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf;
            boolean l844Z2 = a9wpCYS.l844Z(LjzdkTaiR) | ((i2 & 7168) == 2048);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new dziLkcFId(dlg4i, LjzdkTaiR, i3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            whjgU(str, JYycKj3, yll1s, wG8XtF, dlg4i2, (dLG4I) NypfFTf2, a9wpCYS, i2 & 14);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new tLJ6N(str, fgwhn, f, dlg4i, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(String str, int i, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        String str2;
        int i3;
        dLG4I dlg4i2;
        long j;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        Object NypfFTf;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(553500044);
        int i4 = i2 | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & 1171) != 1170)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 30.0f);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO);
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
            long j2 = XcKdE5p6S.IexGxNR;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            boolean z5 = false;
            PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.rj2oTU(ag92vGOx1, 88.0f), 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), j2, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i4 & 14) | 1597872, 0, 262056);
            PKZt48 rGxYDgGQl = EffectDef_SzY3wFc.rGxYDgGQl();
            String AAWjF6fH2 = v9PYFr2V.AAWjF6fH(str, " −");
            if (!Ads_z || i <= 1) {
                j = j2;
                z2 = false;
            } else {
                j = j2;
                z2 = true;
            }
            int i5 = i4 & 7168;
            boolean z6 = i5 == 2048;
            int i6 = i4 & Token.DOT;
            boolean z7 = z6 | (i6 == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            int i7 = 13;
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z7 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new VZ5KUK(dlg4i, i, i7);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_p54LN8d.ezDzCv6(rGxYDgGQl, AAWjF6fH2, z2, j, 32.0f, (OeH2scV0n) NypfFTf2, a9wpCYS, 27648, 0);
            long j3 = j;
            AudioDecodeAAC_Merged.pCMOplmOO(String.valueOf(i), K1RHrz.rj2oTU(ag92vGOx1, 36.0f), j3, EffectDef_swMCD5Wa.kYyJL6z(13), zSYDwg6, null, 0L, 3, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28080, 864);
            a9wpCYS2 = a9wpCYS;
            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
            str2 = str;
            String AAWjF6fH3 = v9PYFr2V.AAWjF6fH(str2, " +");
            if (Ads_z) {
                i3 = i;
                if (i3 < 8) {
                    z3 = true;
                    boolean z8 = i5 != 2048;
                    if (i6 == 32) {
                        z5 = true;
                    }
                    Ads_z4 = z8 | z5;
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (!Ads_z4 || NypfFTf == ss1Var) {
                        dlg4i2 = dlg4i;
                        NypfFTf = new VZ5KUK(dlg4i2, i3, 14);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    } else {
                        dlg4i2 = dlg4i;
                    }
                    EffectDef_p54LN8d.ezDzCv6(udFZ2CUi, AAWjF6fH3, z3, j3, 32.0f, (OeH2scV0n) NypfFTf, a9wpCYS2, 27648, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, new LayoutWeightElement(1.0f, true));
                    a9wpCYS2.VqSO4Lt(true);
                }
            } else {
                i3 = i;
            }
            z3 = false;
            if (i5 != 2048) {
            }
            if (i6 == 32) {
            }
            Ads_z4 = z8 | z5;
            NypfFTf = a9wpCYS2.NypfFTf();
            if (Ads_z4) {
            }
            dlg4i2 = dlg4i;
            NypfFTf = new VZ5KUK(dlg4i2, i3, 14);
            a9wpCYS2.IlzY9q(NypfFTf);
            EffectDef_p54LN8d.ezDzCv6(udFZ2CUi, AAWjF6fH3, z3, j3, 32.0f, (OeH2scV0n) NypfFTf, a9wpCYS2, 27648, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, new LayoutWeightElement(1.0f, true));
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str2 = str;
            i3 = i;
            dlg4i2 = dlg4i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new m6YU1MpE(i3, i2, dlg4i2, str2, Ads_z);
        }
    }

    public static wv0 IexGxNR(w42 w42Var) {
        wv0 wv0Var = new wv0();
        wv0Var.K9OlLG = w42Var;
        zk zkVar = new zk(12, wv0Var);
        w42Var.getClass();
        w42Var.whjgU.HFMOOd6dn(new y41(t71.ADIKda, zkVar));
        w42Var.VqSO4Lt();
        return wv0Var;
    }

    public static final Bundle JDp16(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.VqSO4Lt("No valid saved state was found for the key '", str, "'. It may be missing, null, or not Ads_of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    public static final void K9OlLG(String[] strArr, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1927086528);
        a9wpCYS.QsFrG(799249940, Integer.valueOf(strArr.length));
        int i2 = i | (a9wpCYS.l844Z(strArr.length) ? 4 : 0);
        for (String str : strArr) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 4 : 0;
        }
        a9wpCYS.VqSO4Lt(false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            int i3 = 0;
            for (int length = strArr.length; i3 < length; length = length) {
                PoseTrack_SOH0xex.whjgU(strArr[i3], MediaCodec_X5PRUel.qLct9R1Ik(Ag92vGOx1.f6rOkeW, 4.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 4.0f, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 262120);
                i3++;
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_QEu4ziTZ(strArr, i, 11);
        }
    }

    public static final Object LjzdkTaiR(G4tDHF71Z g4tDHF71Z, httcPZQ httcpzq, boolean Ads_z, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        Object O6GpiiET = O6GpiiET(g4tDHF71Z, new VOasB6Cc(httcpzq, g4tDHF71Z.ADIKda, g4tDHF71Z.AAWjF6fH.getValue(), g4tDHF71Z.QVd7WzeM), Ads_z ? g4tDHF71Z.ETXmI : Long.MIN_VALUE, dlg4i, zoQjxgQI);
        return O6GpiiET == cHVQD.ADIKda ? O6GpiiET : RHta768t.f6rOkeW;
    }

    public static final void LyrUgTu(RbHtkTk rbHtkTk, xxxBs8 xxxbs8, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(-1077081618);
        int i2 = i | 432;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            gDlMcAC = T42nOQF.f6rOkeW;
            xwLV3Abo9 xwlv3abo9 = (xwLV3Abo9) rbHtkTk.whjgU.getValue();
            Roocg8w2 roocg8w2 = (Roocg8w2) a9wpCYS.QVd7WzeM(RyRPy.f6rOkeW);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(xwlv3abo9) | a9wpCYS.ADIKda(roocg8w2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_cGuGna(xwlv3abo9, roocg8w2, (Skjdi) null, 17);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, xwlv3abo9);
            xwLV3Abo9 xwlv3abo92 = (xwLV3Abo9) rbHtkTk.whjgU.getValue();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            UgSSdblux(xwlv3abo92, ag92vGOx1, a9wpCYS, 432);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        GDlMcAC gDlMcAC2 = gDlMcAC;
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new envckJ(rbHtkTk, xxxbs82, gDlMcAC2, i, 7);
        }
    }

    public static String Nz1TwXGk(Context context) {
        String str = ETXmI;
        if (str != null) {
            return str;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        String str2 = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            ETXmI = null;
        } else if (arrayList.size() == 1) {
            ETXmI = (String) arrayList.get(0);
        } else {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    List<ResolveInfo> queryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                    if (queryIntentActivities2 != null && queryIntentActivities2.size() != 0) {
                        for (ResolveInfo resolveInfo2 : queryIntentActivities2) {
                            IntentFilter intentFilter = resolveInfo2.filter;
                            if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo2.activityInfo != null) {
                                break;
                            }
                        }
                    }
                } catch (RuntimeException unused) {
                }
                if (arrayList.contains(str2)) {
                    ETXmI = str2;
                }
            }
            if (arrayList.contains("com.android.chrome")) {
                ETXmI = "com.android.chrome";
            } else if (arrayList.contains("com.chrome.beta")) {
                ETXmI = "com.chrome.beta";
            } else if (arrayList.contains("com.chrome.dev")) {
                ETXmI = "com.chrome.dev";
            }
        }
        return ETXmI;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0118 A[Catch: CancellationException -> 0x003e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x003e, blocks: (B:16:0x0039, B:18:0x0103, B:20:0x0118, B:25:0x013b, B:27:0x014b, B:29:0x0155, B:36:0x0162, B:37:0x0167, B:39:0x0168), top: B:15:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object O6GpiiET(G4tDHF71Z g4tDHF71Z, Jz18H jz18H, long j, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        foIsfKuC foisfkuc;
        int i;
        cHVQD chvqd;
        DataModel_EyVXRY eyVXRY;
        G4tDHF71Z g4tDHF71Z2;
        G4tDHF71Z g4tDHF71Z3;
        DataModel_EyVXRY eyVXRY2;
        Object QVd7WzeM2;
        dLG4I dlg4i2;
        C7xUxTg c7xUxTg;
        C7xUxTg c7xUxTg2;
        Object obj;
        Object QVd7WzeM3;
        Jz18H jz18H2 = jz18H;
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.wDcZsq;
        if (zoQjxgQI instanceof foIsfKuC) {
            foisfkuc = (foIsfKuC) zoQjxgQI;
            int i2 = foisfkuc.LyrUgTu;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foisfkuc.LyrUgTu = i2 - Integer.MIN_VALUE;
                foIsfKuC foisfkuc2 = foisfkuc;
                Object obj2 = foisfkuc2.yzolvGg;
                i = foisfkuc2.LyrUgTu;
                int i3 = 28;
                int i4 = 0;
                chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    Object HFMOOd6dn = jz18H2.HFMOOd6dn(0L);
                    Dr4CJZP l844Z = jz18H2.l844Z(0L);
                    eyVXRY = new DataModel_EyVXRY();
                    if (j == Long.MIN_VALUE) {
                        try {
                            g4tDHF71Z2 = g4tDHF71Z;
                        } catch (CancellationException e) {
                            e = e;
                            g4tDHF71Z2 = g4tDHF71Z;
                        }
                        try {
                            Graphics_szUOpf szuopf = new Graphics_szUOpf(eyVXRY, HFMOOd6dn, jz18H2, l844Z, g4tDHF71Z2, wDcZsq(foisfkuc2.getContext()), dlg4i);
                            eyVXRY2 = eyVXRY;
                            try {
                                foisfkuc2.ADIKda = g4tDHF71Z2;
                                foisfkuc2.AAWjF6fH = jz18H2;
                                foisfkuc2.QVd7WzeM = dlg4i;
                                foisfkuc2.ETXmI = eyVXRY2;
                                foisfkuc2.LyrUgTu = 1;
                                if (!jz18H2.whjgU()) {
                                    QVd7WzeM2 = EffectDef_gFtJR2g0.A05T2PMh(foisfkuc2.getContext()).QVd7WzeM(new iQi7puyI(szuopf, i3), foisfkuc2);
                                } else {
                                    if (foisfkuc2.getContext().O6GpiiET(mxOrvpb7) != null) {
                                        throw new ClassCastException();
                                    }
                                    QVd7WzeM2 = EffectDef_gFtJR2g0.A05T2PMh(foisfkuc2.getContext()).QVd7WzeM(szuopf, foisfkuc2);
                                }
                                if (QVd7WzeM2 != chvqd) {
                                    g4tDHF71Z3 = g4tDHF71Z2;
                                    dlg4i2 = dlg4i;
                                }
                                return chvqd;
                            } catch (CancellationException e2) {
                                e = e2;
                                g4tDHF71Z3 = g4tDHF71Z2;
                                eyVXRY = eyVXRY2;
                                c7xUxTg = (C7xUxTg) eyVXRY.ADIKda;
                                if (c7xUxTg != null) {
                                    c7xUxTg.ADIKda.setValue(Boolean.FALSE);
                                }
                                c7xUxTg2 = (C7xUxTg) eyVXRY.ADIKda;
                                if (c7xUxTg2 != null && c7xUxTg2.HFMOOd6dn == g4tDHF71Z3.ETXmI) {
                                    g4tDHF71Z3.LyrUgTu = false;
                                }
                                throw e;
                            }
                        } catch (CancellationException e3) {
                            e = e3;
                            g4tDHF71Z3 = g4tDHF71Z2;
                            c7xUxTg = (C7xUxTg) eyVXRY.ADIKda;
                            if (c7xUxTg != null) {
                            }
                            c7xUxTg2 = (C7xUxTg) eyVXRY.ADIKda;
                            if (c7xUxTg2 != null) {
                            }
                            throw e;
                        }
                    }
                    eyVXRY2 = eyVXRY;
                    try {
                        C7xUxTg c7xUxTg3 = new C7xUxTg(HFMOOd6dn, jz18H2.ul9uLJUM(), l844Z, j, jz18H2.pCMOplmOO(), j, new ZqD48BiG1(i4, g4tDHF71Z));
                        nccOKIk2y(c7xUxTg3, j, wDcZsq(foisfkuc2.getContext()), jz18H2, g4tDHF71Z, dlg4i);
                        eyVXRY2.ADIKda = c7xUxTg3;
                        g4tDHF71Z3 = g4tDHF71Z;
                        jz18H2 = jz18H;
                        dlg4i2 = dlg4i;
                    } catch (CancellationException e4) {
                        e = e4;
                        g4tDHF71Z3 = g4tDHF71Z;
                        eyVXRY = eyVXRY2;
                        c7xUxTg = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg != null) {
                        }
                        c7xUxTg2 = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg2 != null) {
                        }
                        throw e;
                    }
                    eyVXRY = eyVXRY2;
                } else {
                    if (i != 1 && i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = foisfkuc2.ETXmI;
                    dlg4i2 = foisfkuc2.QVd7WzeM;
                    jz18H2 = foisfkuc2.AAWjF6fH;
                    g4tDHF71Z3 = foisfkuc2.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                    } catch (CancellationException e5) {
                        e = e5;
                        c7xUxTg = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg != null) {
                        }
                        c7xUxTg2 = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg2 != null) {
                        }
                        throw e;
                    }
                }
                do {
                    obj = eyVXRY.ADIKda;
                    obj.getClass();
                    if (((Boolean) ((C7xUxTg) obj).ADIKda.getValue()).booleanValue()) {
                        return RHta768t.f6rOkeW;
                    }
                    DataModel_EyVXRY eyVXRY3 = eyVXRY;
                    dLG4I dlg4i3 = dlg4i2;
                    Jz18H jz18H3 = jz18H2;
                    G4tDHF71Z g4tDHF71Z4 = g4tDHF71Z3;
                    try {
                        l7N7AH l7n7ah = new l7N7AH(eyVXRY3, wDcZsq(foisfkuc2.getContext()), jz18H3, g4tDHF71Z4, dlg4i3);
                        eyVXRY = eyVXRY3;
                        jz18H2 = jz18H3;
                        g4tDHF71Z3 = g4tDHF71Z4;
                        dlg4i2 = dlg4i3;
                        foisfkuc2.ADIKda = g4tDHF71Z3;
                        foisfkuc2.AAWjF6fH = jz18H2;
                        foisfkuc2.QVd7WzeM = dlg4i2;
                        foisfkuc2.ETXmI = eyVXRY;
                        foisfkuc2.LyrUgTu = 2;
                        if (!jz18H2.whjgU()) {
                            QVd7WzeM3 = EffectDef_gFtJR2g0.A05T2PMh(foisfkuc2.getContext()).QVd7WzeM(new iQi7puyI(l7n7ah, i3), foisfkuc2);
                        } else {
                            if (foisfkuc2.getContext().O6GpiiET(mxOrvpb7) != null) {
                                throw new ClassCastException();
                            }
                            QVd7WzeM3 = EffectDef_gFtJR2g0.A05T2PMh(foisfkuc2.getContext()).QVd7WzeM(l7n7ah, foisfkuc2);
                        }
                    } catch (CancellationException PoseTrack_e6) {
                        e = PoseTrack_e6;
                        eyVXRY = eyVXRY3;
                        g4tDHF71Z3 = g4tDHF71Z4;
                        c7xUxTg = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg != null) {
                        }
                        c7xUxTg2 = (C7xUxTg) eyVXRY.ADIKda;
                        if (c7xUxTg2 != null) {
                            g4tDHF71Z3.LyrUgTu = false;
                        }
                        throw e;
                    }
                } while (QVd7WzeM3 != chvqd);
                return chvqd;
            }
        }
        foisfkuc = new foIsfKuC(zoQjxgQI);
        foIsfKuC foisfkuc22 = foisfkuc;
        Object obj22 = foisfkuc22.yzolvGg;
        i = foisfkuc22.LyrUgTu;
        int i32 = 28;
        int i42 = 0;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
        do {
            obj = eyVXRY.ADIKda;
            obj.getClass();
            if (((Boolean) ((C7xUxTg) obj).ADIKda.getValue()).booleanValue()) {
            }
        } while (QVd7WzeM3 != chvqd);
        return chvqd;
    }

    public static final void QVd7WzeM(clnTCv2M clntcv2m, int i, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(1396747229);
        int i3 = 2;
        int i4 = 16;
        int i5 = i2 | (a9wpCYS.HFMOOd6dn(clntcv2m) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 1171) != 1170)) {
            EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-1379175787, new CxhWm2f8(oeH2scV0n2, clntcv2m, 15, Ads_b), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-1919605293, new CxhWm2f8(oeH2scV0n, clntcv2m, i4, Ads_b), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-582765904, new zXHEwl(clntcv2m, i, i3), a9wpCYS), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102239286, 0, 16052);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(clntcv2m, i, oeH2scV0n, oeH2scV0n2, i2, 17);
        }
    }

    public static final void UgSSdblux(xwLV3Abo9 xwlv3abo9, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj = T42nOQF.f6rOkeW;
        a9wpCYS.tGbU5au(-977568115);
        int i2 = (i & 6) == 0 ? (a9wpCYS.HFMOOd6dn(xwlv3abo9) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            String UgSSdblux = EffectDef_GrA1D9F.UgSSdblux(R.string.m3c_snackbar_pane_title, a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = NypfFTf;
            if (NypfFTf == FIgRr.f6rOkeW) {
                uMG50UU2B umg50uu2b = new uMG50UU2B();
                umg50uu2b.f6rOkeW = new Object();
                umg50uu2b.whjgU = new ArrayList();
                a9wpCYS.IlzY9q(umg50uu2b);
                obj2 = umg50uu2b;
            }
            uMG50UU2B umg50uu2b2 = (uMG50UU2B) obj2;
            Object obj3 = umg50uu2b2.f6rOkeW;
            ArrayList arrayList = umg50uu2b2.whjgU;
            if (EffectDef_kpF3wsvz.efpUr(xwlv3abo9, obj3)) {
                a9wpCYS.rinpGNjq6(1443908949);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(1154891761);
                umg50uu2b2.f6rOkeW = xwlv3abo9;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add((xwLV3Abo9) ((bn8UgRMj) arrayList.get(i3)).f6rOkeW);
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(xwlv3abo9)) {
                    arrayList3.add(xwlv3abo9);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj4 = arrayList3.get(i4);
                    if (obj4 != null) {
                        arrayList4.add(obj4);
                    }
                }
                int size3 = arrayList4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    xwLV3Abo9 xwlv3abo92 = (xwLV3Abo9) arrayList4.get(i5);
                    arrayList.add(new bn8UgRMj(xwlv3abo92, EffectDef_ahYTF0COw.ABtCvv(-1952400805, new PoseTrack_M9GuxcYI4(xwlv3abo92, xwlv3abo9, umg50uu2b2, UgSSdblux, 0), a9wpCYS)));
                }
                a9wpCYS.VqSO4Lt(false);
            }
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            d1j8kzvbl wG8XtF = a9wpCYS.wG8XtF();
            if (wG8XtF == null) {
                Analytics_xd5R7wH.UgSSdblux("Ads_no recompose scope found");
                return;
            }
            wG8XtF.whjgU |= 1;
            umg50uu2b2.ezDzCv6 = wG8XtF;
            a9wpCYS.rinpGNjq6(-1888182177);
            int size4 = arrayList.size();
            for (int i6 = 0; i6 < size4; i6++) {
                bn8UgRMj bn8ugrmj = (bn8UgRMj) arrayList.get(i6);
                xwLV3Abo9 xwlv3abo93 = (xwLV3Abo9) bn8ugrmj.f6rOkeW;
                PoseTrack_I5TUgJER i5TUgJER = bn8ugrmj.whjgU;
                a9wpCYS.QsFrG(1325010085, xwlv3abo93);
                i5TUgJER.whjgU(EffectDef_ahYTF0COw.ABtCvv(-1893791890, new Voi3M(xwlv3abo93, 0), a9wpCYS), a9wpCYS, 6);
                a9wpCYS.VqSO4Lt(false);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(xwlv3abo9, xxxbs8, i);
        }
    }

    public static final void VqSO4Lt(WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, final wrznDVW wrzndvw, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        gkvO8DQb.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1765722533);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn = ((i2 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            final sV0X9q sv0x9q = wrzndvw.rj2oTU;
            boolean Ads_z = gkvO8DQb.f6rOkeW() != null;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            final bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            final boolean z2 = Ads_z;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, null, null, null, null, clntcv2m.gYzyDbw(), EffectDef_ahYTF0COw.ABtCvv(691768520, new GDlMcAC() { // from class: E7EsmBGw
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v10 */
                /* JADX WARN: Type inference failed for: r15v8 */
                /* JADX WARN: Type inference failed for: r15v9, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r1v36 */
                /* JADX WARN: Type inference failed for: r1v8 */
                /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    Ag92vGOx1 ag92vGOx1;
                    boolean z3;
                    PoseTrack_JBDvxFC jBDvxFC;
                    boolean Ads_z4;
                    Ag92vGOx1 ag92vGOx12;
                    sV0X9q sv0x9q2;
                    final AdiWBdA adiWBdA2;
                    clnTCv2M clntcv2m2;
                    wrznDVW wrzndvw2;
                    OeH2scV0n oeH2scV0n2;
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    PoseTrack_B4nhmkOZi b4nhmkOZi2;
                    PoseTrack_B4nhmkOZi b4nhmkOZi3;
                    PoseTrack_B4nhmkOZi b4nhmkOZi4;
                    Object obj4;
                    boolean z5;
                    ?? r1;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    final AdiWBdA adiWBdA3;
                    final wrznDVW wrzndvw3;
                    sV0X9q sv0x9q3;
                    final clnTCv2M clntcv2m3;
                    OeH2scV0n oeH2scV0n3;
                    PoseTrack_B4nhmkOZi b4nhmkOZi5;
                    boolean z6;
                    final ?? r15;
                    OeH2scV0n oeH2scV0n4;
                    PoseTrack_B4nhmkOZi b4nhmkOZi6;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((PoseTrack_jmuqr) obj).getClass();
                    final int i3 = 0;
                    boolean EdgpIq = a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16);
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (!EdgpIq) {
                        a9wpCYS3.VIhQS3();
                        return rHta768t;
                    }
                    Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), 30.0f);
                    Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                    pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
                    wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
                    int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, pCMOplmOO);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n5 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(oeH2scV0n5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi7, f6rOkeW);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi8, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi9);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi10, hnbcH);
                    xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(ag92vGOx13, kw71SC.whjgU(8.0f));
                    sV0X9q sv0x9q4 = sV0X9q.this;
                    boolean z7 = sv0x9q4 != null;
                    final AdiWBdA adiWBdA4 = adiWBdA;
                    boolean ADIKda2 = a9wpCYS3.ADIKda(adiWBdA4);
                    final wrznDVW wrzndvw4 = wrzndvw;
                    boolean ADIKda3 = ADIKda2 | a9wpCYS3.ADIKda(wrzndvw4);
                    Object NypfFTf3 = a9wpCYS3.NypfFTf();
                    Object obj5 = FIgRr.f6rOkeW;
                    if (ADIKda3 || NypfFTf3 == obj5) {
                        NypfFTf3 = new OeH2scV0n() { // from class: LSvhjJMn
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i4 = i3;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                wrznDVW wrzndvw5 = wrzndvw4;
                                AdiWBdA adiWBdA5 = adiWBdA4;
                                switch (i4) {
                                    case 0:
                                        adiWBdA5.ezDzCv6(wrzndvw5.f6rOkeW, true, new JXCpp(13));
                                        break;
                                    case 1:
                                        String str = wrzndvw5.f6rOkeW;
                                        adiWBdA5.getClass();
                                        str.getClass();
                                        adiWBdA5.ezDzCv6(str, true, new kyv9TVr(21));
                                        break;
                                    default:
                                        adiWBdA5.ul9uLJUM(wrzndvw5.f6rOkeW);
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS3.IlzY9q(NypfFTf3);
                    }
                    xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z, z7, null, null, (OeH2scV0n) NypfFTf3, 14);
                    clnTCv2M clntcv2m4 = clntcv2m;
                    boolean ADIKda4 = a9wpCYS3.ADIKda(clntcv2m4);
                    Object NypfFTf4 = a9wpCYS3.NypfFTf();
                    if (ADIKda4 || NypfFTf4 == obj5) {
                        NypfFTf4 = new cjz9J6(21, clntcv2m4);
                        a9wpCYS3.IlzY9q(NypfFTf4);
                    }
                    xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf4), 4.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS3, 54);
                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, K9OlLG);
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(oeH2scV0n5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi7, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi8, yzolvGg2);
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi9);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi10, hnbcH2);
                    EffectDef_p54LN8d.ul9uLJUM(0, a9wpCYS3, sv0x9q4 != null ? sv0x9q4.f6rOkeW : false);
                    String TI6MlN7X = clntcv2m4.TI6MlN7X();
                    long j = XcKdE5p6S.IexGxNR;
                    PoseTrack_SOH0xex.whjgU(TI6MlN7X, null, j, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597824, 0, 262058);
                    PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                    a9wpCYS4.VqSO4Lt(true);
                    if (((Boolean) wZgCypW.getValue()).booleanValue()) {
                        ag92vGOx1 = ag92vGOx13;
                        z3 = false;
                        a9wpCYS4.rinpGNjq6(-1250913354);
                    } else {
                        a9wpCYS4.rinpGNjq6(-1246772653);
                        ag92vGOx1 = ag92vGOx13;
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
                        EffectDef_vg0.QVd7WzeM(null, 14.0f, a9wpCYS4, 48, 1);
                        z3 = false;
                    }
                    a9wpCYS4.VqSO4Lt(z3);
                    PoseTrack_JBDvxFC jBDvxFC2 = PoseTrack_JBDvxFC.f6rOkeW;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, jBDvxFC2.ezDzCv6(ag92vGOx1, 1.0f, true));
                    boolean z8 = z2;
                    if (sv0x9q4 != null) {
                        a9wpCYS4.rinpGNjq6(-1246587366);
                        BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, z3);
                        int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx1);
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.w1oFEcp8) {
                            oeH2scV0n4 = oeH2scV0n5;
                            a9wpCYS4.ETXmI(oeH2scV0n4);
                        } else {
                            oeH2scV0n4 = oeH2scV0n5;
                            a9wpCYS4.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi7, ul9uLJUM);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi8, yzolvGg3);
                        if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                            b4nhmkOZi6 = b4nhmkOZi9;
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi6);
                        } else {
                            b4nhmkOZi6 = b4nhmkOZi9;
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi10, hnbcH3);
                        PKZt48 lfEweIeJ = EffectDef_merbN6e.lfEweIeJ();
                        String ymXGgPhAp = clntcv2m4.ymXGgPhAp();
                        Object NypfFTf5 = a9wpCYS4.NypfFTf();
                        bcOBOeMNL bcoboemnl2 = bcoboemnl;
                        PoseTrack_B4nhmkOZi b4nhmkOZi11 = b4nhmkOZi6;
                        if (NypfFTf5 == obj5) {
                            NypfFTf5 = new SLcHJ8(bcoboemnl2, 6);
                            a9wpCYS4.IlzY9q(NypfFTf5);
                        }
                        Ads_z4 = z8;
                        OeH2scV0n oeH2scV0n6 = oeH2scV0n4;
                        sv0x9q2 = sv0x9q4;
                        EffectDef_p54LN8d.ezDzCv6(lfEweIeJ, ymXGgPhAp, true, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf5, a9wpCYS4, 200064, 16);
                        boolean booleanValue = ((Boolean) bcoboemnl2.getValue()).booleanValue();
                        Object NypfFTf6 = a9wpCYS4.NypfFTf();
                        if (NypfFTf6 == obj5) {
                            NypfFTf6 = new SLcHJ8(bcoboemnl2, 7);
                            a9wpCYS4.IlzY9q(NypfFTf6);
                        }
                        b4nhmkOZi = b4nhmkOZi7;
                        ag92vGOx12 = ag92vGOx1;
                        jBDvxFC = jBDvxFC2;
                        obj4 = obj5;
                        clntcv2m2 = clntcv2m4;
                        b4nhmkOZi2 = b4nhmkOZi8;
                        b4nhmkOZi4 = b4nhmkOZi10;
                        adiWBdA2 = adiWBdA4;
                        b4nhmkOZi3 = b4nhmkOZi11;
                        wrzndvw2 = wrzndvw4;
                        oeH2scV0n2 = oeH2scV0n6;
                        r1 = 0;
                        bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf6, null, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(2133811817, new kzrOW5qB(Ads_z4, adiWBdA4, wrzndvw4, clntcv2m4, bcoboemnl2), a9wpCYS4), a9wpCYS4, 48, 2044);
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                        z5 = true;
                        a9wpCYS5.VqSO4Lt(true);
                        a9wpCYS2 = a9wpCYS5;
                    } else {
                        jBDvxFC = jBDvxFC2;
                        Ads_z4 = z8;
                        ag92vGOx12 = ag92vGOx1;
                        sv0x9q2 = sv0x9q4;
                        adiWBdA2 = adiWBdA4;
                        clntcv2m2 = clntcv2m4;
                        wrzndvw2 = wrzndvw4;
                        oeH2scV0n2 = oeH2scV0n5;
                        b4nhmkOZi = b4nhmkOZi7;
                        b4nhmkOZi2 = b4nhmkOZi8;
                        b4nhmkOZi3 = b4nhmkOZi9;
                        b4nhmkOZi4 = b4nhmkOZi10;
                        obj4 = obj5;
                        z5 = true;
                        r1 = z3;
                        a9wpCYS4.rinpGNjq6(-1250913354);
                        a9wpCYS2 = a9wpCYS4;
                    }
                    a9wpCYS2.VqSO4Lt(r1);
                    a9wpCYS2.VqSO4Lt(z5);
                    Ag92vGOx1 ag92vGOx14 = ag92vGOx12;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx14, 6.0f));
                    if (sv0x9q2 == null) {
                        a9wpCYS2.rinpGNjq6(1224664547);
                        String ymXGgPhAp2 = clntcv2m2.ymXGgPhAp();
                        PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
                        boolean z9 = !Ads_z4;
                        xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
                        final wrznDVW wrzndvw5 = wrzndvw2;
                        boolean ADIKda5 = a9wpCYS2.ADIKda(adiWBdA2) | a9wpCYS2.ADIKda(wrzndvw5);
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (ADIKda5 || NypfFTf7 == obj4) {
                            final int i4 = 2;
                            NypfFTf7 = new OeH2scV0n() { // from class: LSvhjJMn
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i42 = i4;
                                    RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                    wrznDVW wrzndvw52 = wrzndvw5;
                                    AdiWBdA adiWBdA5 = adiWBdA2;
                                    switch (i42) {
                                        case 0:
                                            adiWBdA5.ezDzCv6(wrzndvw52.f6rOkeW, true, new JXCpp(13));
                                            break;
                                        case 1:
                                            String str = wrzndvw52.f6rOkeW;
                                            adiWBdA5.getClass();
                                            str.getClass();
                                            adiWBdA5.ezDzCv6(str, true, new kyv9TVr(21));
                                            break;
                                        default:
                                            adiWBdA5.ul9uLJUM(wrzndvw52.f6rOkeW);
                                            break;
                                    }
                                    return rHta768t2;
                                }
                            };
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        EffectDef_a21.LjzdkTaiR(ymXGgPhAp2, udFZ2CUi, z9, 0L, UgSSdblux, (OeH2scV0n) NypfFTf7, a9wpCYS2, 24576, 8);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx14, 6.0f));
                        EffectDef_L2rF0s4.K9OlLG(new String[]{clntcv2m2.ndwugv5d()}, a9wpCYS2, r1);
                        a9wpCYS2.VqSO4Lt(r1);
                        return rHta768t;
                    }
                    final wrznDVW wrzndvw6 = wrzndvw2;
                    Object obj6 = obj4;
                    a9wpCYS2.rinpGNjq6(1219639354);
                    a9wpCYS2.VqSO4Lt(r1);
                    String SdXBdlhcv = clntcv2m2.SdXBdlhcv();
                    final sV0X9q sv0x9q5 = sv0x9q2;
                    int i5 = sv0x9q5.whjgU;
                    boolean z10 = !Ads_z4;
                    final clnTCv2M clntcv2m5 = clntcv2m2;
                    boolean ADIKda6 = a9wpCYS2.ADIKda(adiWBdA2) | a9wpCYS2.ADIKda(wrzndvw6) | a9wpCYS2.ADIKda(sv0x9q5) | a9wpCYS2.ADIKda(clntcv2m5);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (ADIKda6 || NypfFTf8 == obj6) {
                        final int i6 = 0;
                        final AdiWBdA adiWBdA5 = adiWBdA2;
                        NypfFTf8 = new dLG4I() { // from class: zPzJ7e
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj7) {
                                int i7 = i6;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                clnTCv2M clntcv2m6 = clntcv2m5;
                                sV0X9q sv0x9q6 = sv0x9q5;
                                wrznDVW wrzndvw7 = wrzndvw6;
                                AdiWBdA adiWBdA6 = adiWBdA5;
                                int intValue2 = ((Integer) obj7).intValue();
                                switch (i7) {
                                    case 0:
                                        adiWBdA6.QVd7WzeM(wrzndvw7.f6rOkeW, intValue2, sv0x9q6.ezDzCv6, clntcv2m6);
                                        break;
                                    default:
                                        adiWBdA6.QVd7WzeM(wrzndvw7.f6rOkeW, sv0x9q6.whjgU, intValue2, clntcv2m6);
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        adiWBdA3 = adiWBdA5;
                        wrzndvw3 = wrzndvw6;
                        sv0x9q3 = sv0x9q5;
                        a9wpCYS2.IlzY9q(NypfFTf8);
                    } else {
                        adiWBdA3 = adiWBdA2;
                        sv0x9q3 = sv0x9q5;
                        wrzndvw3 = wrzndvw6;
                    }
                    EffectDef_L2rF0s4.HFMOOd6dn(SdXBdlhcv, i5, z10, (dLG4I) NypfFTf8, a9wpCYS2, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx14, 6.0f));
                    String zvF04kB3 = clntcv2m5.zvF04kB3();
                    int i7 = sv0x9q3.ezDzCv6;
                    boolean ADIKda7 = a9wpCYS2.ADIKda(adiWBdA3) | a9wpCYS2.ADIKda(wrzndvw3) | a9wpCYS2.ADIKda(sv0x9q3) | a9wpCYS2.ADIKda(clntcv2m5);
                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                    if (ADIKda7 || NypfFTf9 == obj6) {
                        final int Ads_i8 = 1;
                        final sV0X9q sv0x9q6 = sv0x9q3;
                        clntcv2m3 = clntcv2m5;
                        final AdiWBdA adiWBdA6 = adiWBdA3;
                        final wrznDVW wrzndvw7 = wrzndvw3;
                        NypfFTf9 = new dLG4I() { // from class: zPzJ7e
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj7) {
                                int i72 = Ads_i8;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                clnTCv2M clntcv2m6 = clntcv2m3;
                                sV0X9q sv0x9q62 = sv0x9q6;
                                wrznDVW wrzndvw72 = wrzndvw7;
                                AdiWBdA adiWBdA62 = adiWBdA6;
                                int intValue2 = ((Integer) obj7).intValue();
                                switch (i72) {
                                    case 0:
                                        adiWBdA62.QVd7WzeM(wrzndvw72.f6rOkeW, intValue2, sv0x9q62.ezDzCv6, clntcv2m6);
                                        break;
                                    default:
                                        adiWBdA62.QVd7WzeM(wrzndvw72.f6rOkeW, sv0x9q62.whjgU, intValue2, clntcv2m6);
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf9);
                    } else {
                        clntcv2m3 = clntcv2m5;
                    }
                    EffectDef_L2rF0s4.HFMOOd6dn(zvF04kB3, i7, z10, (dLG4I) NypfFTf9, a9wpCYS2, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx14, 6.0f));
                    xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx14, 1.0f), 30.0f);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
                    int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO2);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        oeH2scV0n3 = oeH2scV0n2;
                        a9wpCYS2.ETXmI(oeH2scV0n3);
                    } else {
                        oeH2scV0n3 = oeH2scV0n2;
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi12 = b4nhmkOZi;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi12, f6rOkeW3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi13 = b4nhmkOZi2;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi13, yzolvGg4);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                        b4nhmkOZi5 = b4nhmkOZi3;
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi5);
                    } else {
                        b4nhmkOZi5 = b4nhmkOZi3;
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi14 = b4nhmkOZi4;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi14, hnbcH4);
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new YetTl(Boolean.TRUE, clntcv2m3.VRAtBMqJ(), null), new YetTl(Boolean.FALSE, clntcv2m3.qZ1aY7w4A(), null));
                    Boolean valueOf = Boolean.valueOf(sv0x9q3.ul9uLJUM);
                    boolean ADIKda8 = a9wpCYS2.ADIKda(adiWBdA3) | a9wpCYS2.ADIKda(wrzndvw3);
                    Object NypfFTf10 = a9wpCYS2.NypfFTf();
                    if (ADIKda8 || NypfFTf10 == obj6) {
                        z6 = true;
                        NypfFTf10 = new UI_IPoyhj8j(adiWBdA3, 1, wrzndvw3);
                        a9wpCYS2.IlzY9q(NypfFTf10);
                    } else {
                        z6 = true;
                    }
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS2;
                    PoseTrack_B4nhmkOZi b4nhmkOZi15 = b4nhmkOZi5;
                    OeH2scV0n oeH2scV0n7 = oeH2scV0n3;
                    EffectDef_p54LN8d.LyrUgTu(w1oFEcp8, valueOf, (dLG4I) NypfFTf10, K1RHrz.UgSSdblux(ag92vGOx14, 1.0f), false, true, a9wpCYS6, 199680, 16);
                    a9wpCYS6.VqSO4Lt(z6);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS6, K1RHrz.pCMOplmOO(ag92vGOx14, 6.0f));
                    xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx14, 1.0f), 30.0f);
                    wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, z6, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS6, 54);
                    int hashCode5 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, pCMOplmOO3);
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(oeH2scV0n7);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi12, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi13, yzolvGg5);
                    if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS6, hashCode5, b4nhmkOZi15);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi14, hnbcH5);
                    List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new YetTl(Eeh2u62.ADIKda, clntcv2m3.gtauzr(), null), new YetTl(Eeh2u62.AAWjF6fH, clntcv2m3.ofb4fG(), null));
                    GkvO8DQb gkvO8DQb2 = gkvO8DQb;
                    Eeh2u62 eeh2u62 = (Eeh2u62) gkvO8DQb2.UgSSdblux.getValue();
                    boolean ADIKda9 = a9wpCYS6.ADIKda(gkvO8DQb2);
                    Object NypfFTf11 = a9wpCYS6.NypfFTf();
                    if (ADIKda9 || NypfFTf11 == obj6) {
                        r15 = 1;
                        NypfFTf11 = new jXNfZh(gkvO8DQb2, 1);
                        a9wpCYS6.IlzY9q(NypfFTf11);
                    } else {
                        r15 = 1;
                    }
                    dLG4I dlg4i = (dLG4I) NypfFTf11;
                    PoseTrack_JBDvxFC jBDvxFC3 = jBDvxFC;
                    EffectDef_p54LN8d.LyrUgTu(w1oFEcp82, eeh2u62, dlg4i, jBDvxFC3.ezDzCv6(ag92vGOx14, 1.0f, r15), false, true, a9wpCYS6, 196608, 16);
                    String SVJhl = clntcv2m3.SVJhl();
                    PKZt48 whjgU = EffectDef_QiFiuoIc.whjgU();
                    boolean whjgU2 = sv0x9q3.whjgU();
                    xxxBs8 ezDzCv6 = jBDvxFC3.ezDzCv6(ag92vGOx14, 1.0f, r15);
                    boolean ADIKda10 = a9wpCYS6.ADIKda(adiWBdA3) | a9wpCYS6.ADIKda(wrzndvw3);
                    Object NypfFTf12 = a9wpCYS6.NypfFTf();
                    if (ADIKda10 || NypfFTf12 == obj6) {
                        NypfFTf12 = new OeH2scV0n() { // from class: LSvhjJMn
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i42 = r15;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                wrznDVW wrzndvw52 = wrzndvw3;
                                AdiWBdA adiWBdA52 = adiWBdA3;
                                switch (i42) {
                                    case 0:
                                        adiWBdA52.ezDzCv6(wrzndvw52.f6rOkeW, true, new JXCpp(13));
                                        break;
                                    case 1:
                                        String str = wrzndvw52.f6rOkeW;
                                        adiWBdA52.getClass();
                                        str.getClass();
                                        adiWBdA52.ezDzCv6(str, true, new kyv9TVr(21));
                                        break;
                                    default:
                                        adiWBdA52.ul9uLJUM(wrzndvw52.f6rOkeW);
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS6.IlzY9q(NypfFTf12);
                    }
                    EffectDef_a21.LjzdkTaiR(SVJhl, whjgU, whjgU2, 0L, ezDzCv6, (OeH2scV0n) NypfFTf12, a9wpCYS6, 0, 8);
                    a9wpCYS6.VqSO4Lt(r15);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS6, K1RHrz.pCMOplmOO(ag92vGOx14, 8.0f));
                    EffectDef_L2rF0s4.K9OlLG(new String[]{clntcv2m3.oipjGSO(), clntcv2m3.ndwugv5d()}, a9wpCYS6, 0);
                    return rHta768t;
                }
            }, a9wpCYS), a9wpCYS, ((i2 >> 9) & Token.DOT) | 100663302, Token.BREAK);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wgEaXRp(wcEWMG, gkvO8DQb, wrzndvw, oeH2scV0n, xxxbs8, i, 1);
        }
    }

    public static String YjE2wtb2(T7GWHzI t7GWHzI) {
        StringBuilder sb = new StringBuilder(t7GWHzI.size());
        for (int i = 0; i < t7GWHzI.size(); i++) {
            byte l844Z = t7GWHzI.l844Z(i);
            if (l844Z == 34) {
                sb.append("\\\"");
            } else if (l844Z == 39) {
                sb.append("\\'");
            } else if (l844Z != 92) {
                switch (l844Z) {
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
                        if (l844Z < 32 || l844Z > 126) {
                            sb.append('\\');
                            sb.append((char) (((l844Z >>> 6) & 3) + 48));
                            sb.append((char) (((l844Z >>> 3) & 7) + 48));
                            sb.append((char) ((l844Z & 7) + 48));
                            break;
                        } else {
                            sb.append((char) l844Z);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final void efpUr(GH189hEdB gH189hEdB, JHD6Z5iL jHD6Z5iL, float f, ixiNe ixine, float f2, float f3) {
        double[] dArr;
        double[] AAWjF6fH2 = EffectDef_kkE67MZZm.AAWjF6fH(ixine);
        double[] yzolvGg = EffectDef_kkE67MZZm.yzolvGg(ixine, f2);
        double LyrUgTu = EffectDef_kkE67MZZm.LyrUgTu(ixine, f2);
        double[] dArr2 = jHD6Z5iL.whjgU;
        double[] LjzdkTaiR = EffectDef_kpF3wsvz.LjzdkTaiR(dArr2);
        double[] j8bBm6Bc = EffectDef_kpF3wsvz.j8bBm6Bc(dArr2, LjzdkTaiR);
        double[] dArr3 = new double[3];
        double d = jHD6Z5iL.ezDzCv6 * f;
        Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(Double.valueOf(d), new FLGa5(XcKdE5p6S.efpUr)), new DataModel_yluye(Double.valueOf(0.5d * d), new FLGa5(XcKdE5p6S.wDcZsq))).iterator();
        while (it.hasNext()) {
            DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
            double doubleValue = ((Number) yluyeVar.ADIKda).doubleValue();
            long j = ((FLGa5) yluyeVar.AAWjF6fH).f6rOkeW;
            GXIrryl0 gXIrryl0 = null;
            int i = 0;
            while (i < 49) {
                double[] dArr4 = j8bBm6Bc;
                double d2 = (i * 6.283185307179586d) / 48.0d;
                long j2 = j;
                int i2 = i;
                Iterator it2 = it;
                double[] dArr5 = LjzdkTaiR;
                GXIrryl0 gXIrryl02 = gXIrryl0;
                GXIrryl0 wG8XtF = wG8XtF(jHD6Z5iL, dArr5, dArr4, ixine, AAWjF6fH2, yzolvGg, LyrUgTu, dArr3, Math.cos(d2) * doubleValue, Math.sin(d2) * doubleValue);
                if (wG8XtF == null || gXIrryl02 == null) {
                    dArr = dArr5;
                } else {
                    dArr = dArr5;
                    GH189hEdB.rGxYDgGQl(gH189hEdB, j2, gXIrryl02.f6rOkeW, wG8XtF.f6rOkeW, f3 * 2.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                }
                i = i2 + 1;
                it = it2;
                j8bBm6Bc = dArr4;
                gXIrryl0 = wG8XtF;
                j = j2;
                LjzdkTaiR = dArr;
            }
        }
        double[] dArr6 = LjzdkTaiR;
        double[] dArr7 = j8bBm6Bc;
        double d3 = -d;
        GXIrryl0 wG8XtF2 = wG8XtF(jHD6Z5iL, dArr6, dArr7, ixine, AAWjF6fH2, yzolvGg, LyrUgTu, dArr3, d3, 0.0d);
        GXIrryl0 wG8XtF3 = wG8XtF(jHD6Z5iL, dArr6, dArr7, ixine, AAWjF6fH2, yzolvGg, LyrUgTu, dArr3, d, 0.0d);
        if (wG8XtF2 != null && wG8XtF3 != null) {
            GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, wG8XtF2.f6rOkeW, wG8XtF3.f6rOkeW, f3 * 1.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        }
        GXIrryl0 wG8XtF4 = wG8XtF(jHD6Z5iL, dArr6, dArr7, ixine, AAWjF6fH2, yzolvGg, LyrUgTu, dArr3, 0.0d, d3);
        GXIrryl0 wG8XtF5 = wG8XtF(jHD6Z5iL, dArr6, dArr7, ixine, AAWjF6fH2, yzolvGg, LyrUgTu, dArr3, 0.0d, d);
        if (wG8XtF4 == null || wG8XtF5 == null) {
            return;
        }
        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, wG8XtF4.f6rOkeW, wG8XtF5.f6rOkeW, f3 * 1.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
    }

    public static final void ezDzCv6(int i, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str) {
        a9wpCYS.tGbU5au(1557225906);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PoseTrack_rfFmAGly.f6rOkeW(oeH2scV0n, null, PoseTrack_rfFmAGly.UgSSdblux(6, 2, a9wpCYS), TimelineKeyframeEngine.ezDzCv6, false, kw71SC.ezDzCv6(16.0f, 16.0f, 12), XcKdE5p6S.LyrUgTu, 0L, 0L, EffectDef_a21.f6rOkeW, null, null, EffectDef_ahYTF0COw.ABtCvv(-1629502064, new PoseTrack_VBxM8JI(str, 17, i5TUgJER), a9wpCYS), a9wpCYS, ((i2 >> 3) & 14) | 1572864, 7066);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new RQY0Hm3UT(str, oeH2scV0n, i5TUgJER, i);
        }
    }

    public static final void j8bBm6Bc(C7xUxTg c7xUxTg, G4tDHF71Z g4tDHF71Z) {
        g4tDHF71Z.AAWjF6fH.setValue(c7xUxTg.l844Z.getValue());
        Dr4CJZP dr4CJZP = g4tDHF71Z.QVd7WzeM;
        Dr4CJZP dr4CJZP2 = c7xUxTg.UgSSdblux;
        int whjgU = dr4CJZP.whjgU();
        for (int i = 0; i < whjgU; i++) {
            dr4CJZP.l844Z(dr4CJZP2.f6rOkeW(i), i);
        }
        g4tDHF71Z.yzolvGg = c7xUxTg.pCMOplmOO;
        g4tDHF71Z.ETXmI = c7xUxTg.HFMOOd6dn;
        g4tDHF71Z.LyrUgTu = ((Boolean) c7xUxTg.ADIKda.getValue()).booleanValue();
    }

    public static void jFnKp(h2YQEP h2yqep, String str, Executor executor) {
        h2yqep.l844Z(new Ads_z71(h2yqep, 0, new ba1(str, 5)), executor);
    }

    public static final Object kYyJL6z(G4tDHF71Z g4tDHF71Z, Float f, OKFRHO okfrho, boolean Ads_z, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        Object O6GpiiET = O6GpiiET(g4tDHF71Z, new CCYij486c(okfrho, g4tDHF71Z.ADIKda, g4tDHF71Z.AAWjF6fH.getValue(), f, g4tDHF71Z.QVd7WzeM), Ads_z ? g4tDHF71Z.ETXmI : Long.MIN_VALUE, dlg4i, zoQjxgQI);
        return O6GpiiET == cHVQD.ADIKda ? O6GpiiET : RHta768t.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(AdiWBdA adiWBdA, wrznDVW wrzndvw, fGWhN fgwhn, GkvO8DQb gkvO8DQb, WcEWMG wcEWMG, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl) {
        float f;
        float j8bBm6Bc;
        long max;
        float f2;
        float j8bBm6Bc2;
        float f3;
        Float valueOf;
        long j;
        float f4;
        long j2;
        long max2;
        List list;
        long j3;
        long j4;
        double v1apS;
        wGMl1V ETXmI2 = adiWBdA.ETXmI(wrzndvw);
        bKEGyCLGE bkegyclge = (bKEGyCLGE) bcoboemnl.getValue();
        long j5 = ETXmI2.ADIKda;
        long j6 = ETXmI2.AAWjF6fH;
        bkegyclge.getClass();
        float f5 = fgwhn.ul9uLJUM;
        float f6 = fgwhn.ezDzCv6;
        if (j6 <= j5) {
            list = iSrlW8ZYG.ADIKda;
        } else {
            float min = Math.min(f6, f5);
            float max3 = Math.max(f6, f5);
            Float UI_f7 = bkegyclge.pCMOplmOO;
            if (UI_f7 != null) {
                if (Math.abs(UI_f7.floatValue()) > Float.MAX_VALUE) {
                    UI_f7 = null;
                }
                if (UI_f7 != null) {
                    f6 = UI_f7.floatValue();
                }
            }
            float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(f6, min, max3);
            Float f8 = bkegyclge.ADIKda;
            if (f8 != null) {
                if (Math.abs(f8.floatValue()) > Float.MAX_VALUE) {
                    f8 = null;
                }
                if (f8 != null) {
                    f = f8.floatValue();
                    j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, min, max3);
                    long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(bkegyclge.ezDzCv6, 10L, 5000L);
                    long BeCsUfuE2 = EffectDef_p54LN8d.BeCsUfuE(bkegyclge.ul9uLJUM, 0L, 5000L);
                    long BeCsUfuE3 = BeCsUfuE + BeCsUfuE2 + EffectDef_p54LN8d.BeCsUfuE(bkegyclge.l844Z, 10L, 5000L);
                    max = Math.max(Math.max(bkegyclge.f6rOkeW, 300L), BeCsUfuE3 + 150);
                    f2 = bkegyclge.whjgU;
                    Float valueOf2 = Float.valueOf(f2);
                    if (Math.abs(f2) > Float.MAX_VALUE) {
                        valueOf2 = null;
                    }
                    j8bBm6Bc2 = valueOf2 == null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf2.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) : 0.0f;
                    f3 = bkegyclge.UgSSdblux;
                    valueOf = Float.valueOf(f3);
                    if (Math.abs(f3) > Float.MAX_VALUE) {
                        valueOf = null;
                    }
                    if (valueOf == null) {
                        float floatValue = valueOf.floatValue();
                        j = j5;
                        f4 = EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    } else {
                        j = j5;
                        f4 = 0.0f;
                    }
                    long j7 = bkegyclge.HFMOOd6dn;
                    ArrayList arrayList = new ArrayList();
                    j2 = 0;
                    max2 = j + 600 + ((long) (Math.max(0L, max - 600) * EffectDef_t4.v1apS(j7, 0L, 185663489L)));
                    loop0: while (true) {
                        boolean Ads_z = false;
                        while (j2 < 20000) {
                            boolean z2 = Ads_z;
                            j3 = max2 + BeCsUfuE3;
                            if (j3 > j6) {
                                break loop0;
                            }
                            EffectDef_vg0.jFnKp(arrayList, max2, j8bBm6Bc);
                            j4 = max2;
                            long j8 = j4 + BeCsUfuE;
                            EffectDef_vg0.jFnKp(arrayList, j8, j8bBm6Bc3);
                            EffectDef_vg0.jFnKp(arrayList, j8 + BeCsUfuE2, j8bBm6Bc3);
                            EffectDef_vg0.jFnKp(arrayList, j3, j8bBm6Bc);
                            boolean z3 = !z2 && EffectDef_t4.v1apS(j7, j2, 185663491L) < ((double) f4);
                            v1apS = EffectDef_t4.v1apS(j7, j2, 185663490L);
                            j2++;
                            if (z3) {
                                max2 = 90 + j3;
                                Ads_z = true;
                            }
                        }
                        max2 = Math.max(j3 + 150, j4 + ((long) (((((v1apS * 2.0d) - 1.0d) * j8bBm6Bc2) + 1.0d) * max)));
                        j8bBm6Bc = j8bBm6Bc;
                    }
                    list = arrayList;
                }
            }
            f = fgwhn.l844Z;
            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, min, max3);
            long BeCsUfuE4 = EffectDef_p54LN8d.BeCsUfuE(bkegyclge.ezDzCv6, 10L, 5000L);
            long BeCsUfuE22 = EffectDef_p54LN8d.BeCsUfuE(bkegyclge.ul9uLJUM, 0L, 5000L);
            long BeCsUfuE32 = BeCsUfuE4 + BeCsUfuE22 + EffectDef_p54LN8d.BeCsUfuE(bkegyclge.l844Z, 10L, 5000L);
            max = Math.max(Math.max(bkegyclge.f6rOkeW, 300L), BeCsUfuE32 + 150);
            f2 = bkegyclge.whjgU;
            Float valueOf22 = Float.valueOf(f2);
            if (Math.abs(f2) > Float.MAX_VALUE) {
            }
            if (valueOf22 == null) {
            }
            f3 = bkegyclge.UgSSdblux;
            valueOf = Float.valueOf(f3);
            if (Math.abs(f3) > Float.MAX_VALUE) {
            }
            if (valueOf == null) {
            }
            long j72 = bkegyclge.HFMOOd6dn;
            ArrayList arrayList2 = new ArrayList();
            j2 = 0;
            max2 = j + 600 + ((long) (Math.max(0L, max - 600) * EffectDef_t4.v1apS(j72, 0L, 185663489L)));
            loop0: while (true) {
                boolean Ads_z4 = false;
                while (j2 < 20000) {
                }
                max2 = Math.max(j3 + 150, j4 + ((long) (((((v1apS * 2.0d) - 1.0d) * j8bBm6Bc2) + 1.0d) * max)));
                j8bBm6Bc = j8bBm6Bc;
            }
            list = arrayList2;
        }
        adiWBdA.l844Z(wrzndvw.f6rOkeW, fgwhn.f6rOkeW, list, new PoseTrack_XWtVkYo(9, (bKEGyCLGE) bcoboemnl.getValue()));
        gkvO8DQb.whjgU(null);
        UI_exqX7Ra.whjgU(wcEWMG.wZgCypW, clntcv2m.dY7ONH(list.size()), false);
    }

    public static final int lfEweIeJ(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final void nccOKIk2y(C7xUxTg c7xUxTg, long j, float f, Jz18H jz18H, G4tDHF71Z g4tDHF71Z, dLG4I dlg4i) {
        long ezDzCv6 = f == TimelineKeyframeEngine.ezDzCv6 ? jz18H.ezDzCv6() : (long) ((j - c7xUxTg.ezDzCv6) / f);
        c7xUxTg.HFMOOd6dn = j;
        c7xUxTg.l844Z.setValue(jz18H.HFMOOd6dn(ezDzCv6));
        c7xUxTg.UgSSdblux = jz18H.l844Z(ezDzCv6);
        if (jz18H.UgSSdblux(ezDzCv6)) {
            c7xUxTg.pCMOplmOO = c7xUxTg.HFMOOd6dn;
            c7xUxTg.ADIKda.setValue(Boolean.FALSE);
        }
        j8bBm6Bc(c7xUxTg, g4tDHF71Z);
        dlg4i.invoke(c7xUxTg);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(final WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, final wrznDVW wrzndvw, final fGWhN fgwhn, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str;
        Object obj;
        String str2;
        String str3;
        int i2;
        clnTCv2M clntcv2m;
        Object obj2;
        a9wpCYS.tGbU5au(1818733693);
        int i3 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(fgwhn) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i4 = i3 & 14;
            boolean HFMOOd6dn = (i4 == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj3) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj3) {
                NypfFTf2 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final umLoksz umloksz = (umLoksz) NypfFTf2;
            DataModel_ku1nCC8J ku1ncc8j = wcEWMG.f6rOkeW;
            clnTCv2M clntcv2m3 = clntcv2m2;
            final ArrayList arrayList = new ArrayList();
            ListIterator listIterator = ku1ncc8j.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                if (!l3yuamda6.hasNext()) {
                    break;
                }
                Object next = l3yuamda6.next();
                BR5hKZl9 bR5hKZl9 = ((wrznDVW) next).ul9uLJUM;
                if ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof FLGIkr)) {
                    arrayList.add(next);
                }
            }
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(wrzndvw.f6rOkeW) | a9wpCYS.HFMOOd6dn(fgwhn.f6rOkeW);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == obj3) {
                int size = arrayList.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        str = null;
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i5);
                        i5++;
                        str = null;
                        if (((wrznDVW) obj).ul9uLJUM instanceof hXQHzPE1) {
                            break;
                        }
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                if (wrzndvw2 == null) {
                    wrzndvw2 = (wrznDVW) BVWVeKmIb.Jtx7w0m(arrayList);
                }
                String str4 = wrzndvw2 != null ? wrzndvw2.f6rOkeW : str;
                if (str4 == null) {
                    str4 = "";
                }
                d5WrvaYu d5wrvayu = fgwhn.HFMOOd6dn;
                if (d5wrvayu != null && (str3 = d5wrvayu.f6rOkeW) != null) {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj4).f6rOkeW, str3)) {
                                break;
                            }
                        }
                    }
                    str3 = str;
                    if (str3 != null) {
                        str2 = str3;
                        NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(d5WrvaYu.f6rOkeW(d5wrvayu != null ? new d5WrvaYu(str2, 1.5f, 0.08f, 30L, 90L, 0.5f, null, null) : d5wrvayu, str2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, 254));
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                }
                str2 = str4;
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(d5WrvaYu.f6rOkeW(d5wrvayu != null ? new d5WrvaYu(str2, 1.5f, 0.08f, 30L, 90L, 0.5f, null, null) : d5wrvayu, str2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, 254));
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                str = null;
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj3) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj3) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            final bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf5;
            int size3 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size3) {
                    i2 = i4;
                    clntcv2m = clntcv2m3;
                    obj2 = str;
                    break;
                }
                obj2 = arrayList.get(i7);
                i7++;
                i2 = i4;
                clntcv2m = clntcv2m3;
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, ((d5WrvaYu) bcoboemnl.getValue()).f6rOkeW)) {
                    break;
                }
                i4 = i2;
                clntcv2m3 = clntcv2m;
            }
            final wrznDVW wrzndvw3 = (wrznDVW) obj2;
            String ETXmI2 = v9PYFr2V.ETXmI(clntcv2m.tThc63z(), " · ", fgwhn.whjgU);
            boolean ADIKda2 = a9wpCYS.ADIKda(gkvO8DQb);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf6 == obj3) {
                NypfFTf6 = new NjTMcn(gkvO8DQb, 8, bcoboemnl3);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf6;
            final clnTCv2M clntcv2m4 = clntcv2m;
            ezDzCv6(384, EffectDef_ahYTF0COw.ABtCvv(1567481639, new HZG6iE9() { // from class: ysrbLr
                /* JADX WARN: Code restructure failed: missing block: B:64:0x04a5, code lost:
                
                    if (r0 == r40) goto L95;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.HZG6iE9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    bcOBOeMNL bcoboemnl4;
                    byte Ads_b;
                    Ag92vGOx1 ag92vGOx1;
                    int Ads_i8;
                    bcOBOeMNL bcoboemnl5;
                    Object obj7;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    fGWhN fgwhn2;
                    int UI_i9;
                    bcOBOeMNL bcoboemnl6;
                    Object obj8;
                    Ag92vGOx1 ag92vGOx12;
                    PoseTrack_A9wpCYS a9wpCYS3;
                    Object obj9;
                    PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    if (a9wpCYS4.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        clnTCv2M clntcv2m5 = clnTCv2M.this;
                        PoseTrack_SOH0xex.whjgU(clntcv2m5.tY7m5zs(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597824, 0, 262058);
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                        ArrayList arrayList2 = arrayList;
                        boolean isEmpty = arrayList2.isEmpty();
                        Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
                        bcOBOeMNL bcoboemnl7 = bcoboemnl;
                        bcOBOeMNL bcoboemnl8 = bcoboemnl3;
                        Object obj10 = FIgRr.f6rOkeW;
                        if (isEmpty) {
                            a9wpCYS5.rinpGNjq6(1961218200);
                            bcoboemnl4 = bcoboemnl8;
                            PoseTrack_SOH0xex.whjgU(clntcv2m5.c1RDac(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262122);
                            PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                            Ads_b = 0;
                            a9wpCYS6.VqSO4Lt(false);
                            bcoboemnl5 = bcoboemnl7;
                            ag92vGOx1 = ag92vGOx13;
                            obj7 = obj10;
                            Ads_i8 = 1;
                            a9wpCYS2 = a9wpCYS6;
                        } else {
                            bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                            bcoboemnl4 = bcoboemnl8;
                            Object obj11 = obj10;
                            Ads_b = 0;
                            a9wpCYS5.rinpGNjq6(1961330389);
                            ag92vGOx1 = ag92vGOx13;
                            xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS5));
                            Ads_i8 = 1;
                            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS5, 6);
                            int hashCode = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                            SLvc5Mh yzolvGg = a9wpCYS5.yzolvGg();
                            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, vnhhF08tq);
                            msyZfDThs.whjgU.getClass();
                            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.w1oFEcp8) {
                                a9wpCYS5.ETXmI(oeH2scV0n2);
                            } else {
                                a9wpCYS5.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, f6rOkeW);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg);
                            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode))) {
                                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, b4nhmkOZi);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH);
                            a9wpCYS5.rinpGNjq6(2071089479);
                            int size4 = arrayList2.size();
                            int i10 = 0;
                            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS5;
                            while (i10 < size4) {
                                int i11 = i10 + 1;
                                wrznDVW wrzndvw4 = (wrznDVW) arrayList2.get(i10);
                                String ul9uLJUM = pE6DD.ul9uLJUM(wrzndvw4);
                                boolean efpUr = EffectDef_kpF3wsvz.efpUr(wrzndvw4.f6rOkeW, ((d5WrvaYu) bcoboemnl9.getValue()).f6rOkeW);
                                boolean Ads_z = !((Boolean) bcoboemnl4.getValue()).booleanValue();
                                bcOBOeMNL bcoboemnl10 = bcoboemnl9;
                                boolean HFMOOd6dn3 = a9wpCYS7.HFMOOd6dn(bcoboemnl10) | a9wpCYS7.ADIKda(wrzndvw4);
                                Object NypfFTf7 = a9wpCYS7.NypfFTf();
                                Object obj12 = obj11;
                                if (HFMOOd6dn3 || NypfFTf7 == obj12) {
                                    NypfFTf7 = new NjTMcn(wrzndvw4, 9, bcoboemnl10);
                                    a9wpCYS7.IlzY9q(NypfFTf7);
                                }
                                PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS7;
                                EffectDef_a21.nccOKIk2y(0, 0, a9wpCYS8, (OeH2scV0n) NypfFTf7, ul9uLJUM, efpUr, Ads_z);
                                a9wpCYS7 = a9wpCYS8;
                                i10 = i11;
                                bcoboemnl9 = bcoboemnl10;
                                obj11 = obj12;
                            }
                            bcoboemnl5 = bcoboemnl9;
                            obj7 = obj11;
                            x81uH1X.qLct9R1Ik(a9wpCYS7, false, true, false);
                            a9wpCYS2 = a9wpCYS7;
                        }
                        String yAjrIw5N0 = clntcv2m5.yAjrIw5N0();
                        int JYycKj = ModelVideoImportPipeline.JYycKj(((d5WrvaYu) bcoboemnl5.getValue()).whjgU * 100.0f);
                        yLL1s yll1s = new yLL1s(10, 500, Ads_i8);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        Object obj13 = NypfFTf8;
                        if (NypfFTf8 == obj7) {
                            Object kyv9tvr = new kyv9TVr(15);
                            a9wpCYS2.IlzY9q(kyv9tvr);
                            obj13 = kyv9tvr;
                        }
                        dLG4I dlg4i = (dLG4I) obj13;
                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                        Object obj14 = NypfFTf9;
                        if (HFMOOd6dn4 || NypfFTf9 == obj7) {
                            Object luV0X = new LuV0X(bcoboemnl5, 7);
                            a9wpCYS2.IlzY9q(luV0X);
                            obj14 = luV0X;
                        }
                        EffectDef_L2rF0s4.whjgU(yAjrIw5N0, JYycKj, yll1s, 2, dlg4i, (dLG4I) obj14, a9wpCYS2, 27648);
                        String gLyF1RBgU = clntcv2m5.gLyF1RBgU();
                        int JYycKj2 = ModelVideoImportPipeline.JYycKj(((d5WrvaYu) bcoboemnl5.getValue()).ezDzCv6 * 100.0f);
                        yLL1s yll1s2 = new yLL1s(Ads_b, 100, Ads_i8);
                        Object NypfFTf10 = a9wpCYS2.NypfFTf();
                        Object obj15 = NypfFTf10;
                        if (NypfFTf10 == obj7) {
                            Object kyv9tvr2 = new kyv9TVr(16);
                            a9wpCYS2.IlzY9q(kyv9tvr2);
                            obj15 = kyv9tvr2;
                        }
                        dLG4I dlg4i2 = (dLG4I) obj15;
                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf11 = a9wpCYS2.NypfFTf();
                        Object obj16 = NypfFTf11;
                        if (HFMOOd6dn5 || NypfFTf11 == obj7) {
                            Object luV0X2 = new LuV0X(bcoboemnl5, 8);
                            a9wpCYS2.IlzY9q(luV0X2);
                            obj16 = luV0X2;
                        }
                        EffectDef_L2rF0s4.whjgU(gLyF1RBgU, JYycKj2, yll1s2, 0, dlg4i2, (dLG4I) obj16, a9wpCYS2, 27648);
                        String VjKLvv = clntcv2m5.VjKLvv();
                        int i12 = (int) ((d5WrvaYu) bcoboemnl5.getValue()).ul9uLJUM;
                        yLL1s yll1s3 = new yLL1s(Ads_b, 500, Ads_i8);
                        Object NypfFTf12 = a9wpCYS2.NypfFTf();
                        Object obj17 = NypfFTf12;
                        if (NypfFTf12 == obj7) {
                            Object kyv9tvr3 = new kyv9TVr(17);
                            a9wpCYS2.IlzY9q(kyv9tvr3);
                            obj17 = kyv9tvr3;
                        }
                        dLG4I dlg4i3 = (dLG4I) obj17;
                        boolean HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf13 = a9wpCYS2.NypfFTf();
                        Object obj18 = NypfFTf13;
                        if (HFMOOd6dn6 || NypfFTf13 == obj7) {
                            Object luV0X3 = new LuV0X(bcoboemnl5, 9);
                            a9wpCYS2.IlzY9q(luV0X3);
                            obj18 = luV0X3;
                        }
                        EffectDef_L2rF0s4.whjgU(VjKLvv, i12, yll1s3, 0, dlg4i3, (dLG4I) obj18, a9wpCYS2, 27648);
                        String xJvHhvtyl = clntcv2m5.xJvHhvtyl();
                        int i13 = (int) ((d5WrvaYu) bcoboemnl5.getValue()).l844Z;
                        yLL1s yll1s4 = new yLL1s(Ads_b, 1000, Ads_i8);
                        Object NypfFTf14 = a9wpCYS2.NypfFTf();
                        Object obj19 = NypfFTf14;
                        if (NypfFTf14 == obj7) {
                            Object kyv9tvr4 = new kyv9TVr(18);
                            a9wpCYS2.IlzY9q(kyv9tvr4);
                            obj19 = kyv9tvr4;
                        }
                        dLG4I dlg4i4 = (dLG4I) obj19;
                        boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf15 = a9wpCYS2.NypfFTf();
                        Object obj20 = NypfFTf15;
                        if (HFMOOd6dn7 || NypfFTf15 == obj7) {
                            Object luV0X4 = new LuV0X(bcoboemnl5, 10);
                            a9wpCYS2.IlzY9q(luV0X4);
                            obj20 = luV0X4;
                        }
                        EffectDef_L2rF0s4.whjgU(xJvHhvtyl, i13, yll1s4, 0, dlg4i4, (dLG4I) obj20, a9wpCYS2, 27648);
                        String cYDAC = clntcv2m5.cYDAC();
                        int JYycKj3 = ModelVideoImportPipeline.JYycKj(((d5WrvaYu) bcoboemnl5.getValue()).UgSSdblux * 100.0f);
                        yLL1s yll1s5 = new yLL1s(Ads_b, 100, Ads_i8);
                        Object NypfFTf16 = a9wpCYS2.NypfFTf();
                        Object obj21 = NypfFTf16;
                        if (NypfFTf16 == obj7) {
                            Object kyv9tvr5 = new kyv9TVr(19);
                            a9wpCYS2.IlzY9q(kyv9tvr5);
                            obj21 = kyv9tvr5;
                        }
                        dLG4I dlg4i5 = (dLG4I) obj21;
                        boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf17 = a9wpCYS2.NypfFTf();
                        Object obj22 = NypfFTf17;
                        if (HFMOOd6dn8 || NypfFTf17 == obj7) {
                            Object luV0X5 = new LuV0X(bcoboemnl5, 4);
                            a9wpCYS2.IlzY9q(luV0X5);
                            obj22 = luV0X5;
                        }
                        EffectDef_L2rF0s4.whjgU(cYDAC, JYycKj3, yll1s5, 0, dlg4i5, (dLG4I) obj22, a9wpCYS2, 27648);
                        String xiLTFQbO = clntcv2m5.xiLTFQbO();
                        Float f = ((d5WrvaYu) bcoboemnl5.getValue()).HFMOOd6dn;
                        fGWhN fgwhn3 = fgwhn;
                        float floatValue = f != null ? f.floatValue() : fgwhn3.l844Z;
                        boolean HFMOOd6dn9 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf18 = a9wpCYS2.NypfFTf();
                        Object obj23 = NypfFTf18;
                        if (HFMOOd6dn9 || NypfFTf18 == obj7) {
                            Object luV0X6 = new LuV0X(bcoboemnl5, 5);
                            a9wpCYS2.IlzY9q(luV0X6);
                            obj23 = luV0X6;
                        }
                        EffectDef_L2rF0s4.ETXmI(xiLTFQbO, fgwhn3, floatValue, (dLG4I) obj23, a9wpCYS2, 0);
                        String s2NQie5m = clntcv2m5.s2NQie5m();
                        Float f2 = ((d5WrvaYu) bcoboemnl5.getValue()).pCMOplmOO;
                        float floatValue2 = f2 != null ? f2.floatValue() : fgwhn3.ul9uLJUM;
                        boolean HFMOOd6dn10 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf19 = a9wpCYS2.NypfFTf();
                        Object obj24 = NypfFTf19;
                        if (HFMOOd6dn10 || NypfFTf19 == obj7) {
                            Object luV0X7 = new LuV0X(bcoboemnl5, 6);
                            a9wpCYS2.IlzY9q(luV0X7);
                            obj24 = luV0X7;
                        }
                        EffectDef_L2rF0s4.ETXmI(s2NQie5m, fgwhn3, floatValue2, (dLG4I) obj24, a9wpCYS2, 0);
                        if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                            a9wpCYS2.rinpGNjq6(1962583688);
                            Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                            UI_i9 = Ads_i8;
                            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS2;
                            boolean z2 = Ads_b;
                            fgwhn2 = fgwhn3;
                            bcoboemnl6 = bcoboemnl5;
                            obj8 = obj7;
                            ag92vGOx12 = ag92vGOx14;
                            PoseTrack_SOH0xex.whjgU(clntcv2m5.bgTuWPUhH(), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx14, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS9, 25008, 0, 262120);
                            PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS9;
                            a9wpCYS10.VqSO4Lt(z2);
                            Ads_b = z2 ? 1 : 0;
                            a9wpCYS3 = a9wpCYS10;
                        } else {
                            fgwhn2 = fgwhn3;
                            UI_i9 = Ads_i8;
                            bcoboemnl6 = bcoboemnl5;
                            obj8 = obj7;
                            ag92vGOx12 = ag92vGOx1;
                            a9wpCYS2.rinpGNjq6(1950920155);
                            a9wpCYS2.VqSO4Lt(Ads_b);
                            a9wpCYS3 = a9wpCYS2;
                        }
                        String RgbJj = clntcv2m5.RgbJj();
                        wrznDVW wrzndvw5 = wrzndvw3;
                        boolean z3 = (wrzndvw5 == null || ((Boolean) bcoboemnl4.getValue()).booleanValue()) ? Ads_b : UI_i9;
                        long j = XcKdE5p6S.LjzdkTaiR;
                        xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                        AdiWBdA adiWBdA2 = adiWBdA;
                        boolean ADIKda3 = a9wpCYS3.ADIKda(adiWBdA2);
                        wrznDVW wrzndvw6 = wrzndvw;
                        fGWhN fgwhn4 = fgwhn2;
                        bcOBOeMNL bcoboemnl11 = bcoboemnl6;
                        boolean ADIKda4 = ADIKda3 | a9wpCYS3.ADIKda(wrzndvw6) | a9wpCYS3.ADIKda(fgwhn4) | a9wpCYS3.ADIKda(wrzndvw5) | a9wpCYS3.HFMOOd6dn(bcoboemnl11);
                        WcEWMG wcEWMG2 = wcEWMG;
                        boolean ADIKda5 = ADIKda4 | a9wpCYS3.ADIKda(wcEWMG2);
                        umLoksz umloksz2 = umloksz;
                        boolean ADIKda6 = ADIKda5 | a9wpCYS3.ADIKda(umloksz2) | a9wpCYS3.ADIKda(clntcv2m5);
                        GkvO8DQb gkvO8DQb2 = gkvO8DQb;
                        boolean ADIKda7 = ADIKda6 | a9wpCYS3.ADIKda(gkvO8DQb2);
                        Object NypfFTf20 = a9wpCYS3.NypfFTf();
                        if (!ADIKda7) {
                            obj9 = NypfFTf20;
                        }
                        Object c2UBok = new C2UBok(adiWBdA2, wrzndvw6, fgwhn4, bcoboemnl2, wrzndvw5, wcEWMG2, umloksz2, bcoboemnl11, bcoboemnl4, clntcv2m5, gkvO8DQb2);
                        a9wpCYS3.IlzY9q(c2UBok);
                        obj9 = c2UBok;
                        EffectDef_a21.LjzdkTaiR(RgbJj, null, z3, j, qLct9R1Ik, (OeH2scV0n) obj9, a9wpCYS3, 27696, 0);
                    } else {
                        a9wpCYS4.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, oeH2scV0n, ETXmI2);
            Integer num = (Integer) bcoboemnl2.getValue();
            if (num == null) {
                a9wpCYS.rinpGNjq6(887507937);
            } else {
                a9wpCYS.rinpGNjq6(887507938);
                int intValue = num.intValue();
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                if (NypfFTf7 == obj3) {
                    NypfFTf7 = new WLwdfdEN(bcoboemnl2, 4);
                    a9wpCYS.IlzY9q(NypfFTf7);
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf7;
                boolean ADIKda3 = a9wpCYS.ADIKda(wrzndvw3) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(adiWBdA) | a9wpCYS.ADIKda(wrzndvw) | (i2 == 4) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(clntcv2m4) | a9wpCYS.ADIKda(fgwhn) | a9wpCYS.ADIKda(gkvO8DQb);
                Object NypfFTf8 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf8 == obj3) {
                    Object c2UBok = new C2UBok(bcoboemnl2, wrzndvw3, adiWBdA, wrzndvw, wcEWMG, umloksz, bcoboemnl, bcoboemnl3, clntcv2m4, fgwhn, gkvO8DQb);
                    clntcv2m4 = clntcv2m4;
                    a9wpCYS.IlzY9q(c2UBok);
                    NypfFTf8 = c2UBok;
                }
                QVd7WzeM(clntcv2m4, intValue, oeH2scV0n2, (OeH2scV0n) NypfFTf8, a9wpCYS, 384);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new R9qz2(wcEWMG, gkvO8DQb, wrzndvw, fgwhn, i, 0);
        }
    }

    public static void qLct9R1Ik(Object obj) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final PKZt48 rDKpR1() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(15.5f, 14.0f);
        ol8hshfc.HFMOOd6dn(-0.79f);
        ol8hshfc.ADIKda(-0.28f, -0.27f);
        ol8hshfc.ul9uLJUM(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        ol8hshfc.ul9uLJUM(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        ol8hshfc.QVd7WzeM(3.0f, 5.91f, 3.0f, 9.5f);
        ol8hshfc.QVd7WzeM(5.91f, 16.0f, 9.5f, 16.0f);
        ol8hshfc.l844Z(1.61f, TimelineKeyframeEngine.ezDzCv6, 3.09f, -0.59f, 4.23f, -1.57f);
        ol8hshfc.ADIKda(0.27f, 0.28f);
        ol8hshfc.LyrUgTu(0.79f);
        ol8hshfc.ADIKda(5.0f, 4.99f);
        ol8hshfc.pCMOplmOO(20.49f, 19.0f);
        ol8hshfc.ADIKda(-4.99f, -5.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.5f, 14.0f);
        ol8hshfc.ul9uLJUM(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        ol8hshfc.QVd7WzeM(7.01f, 5.0f, 9.5f, 5.0f);
        ol8hshfc.QVd7WzeM(14.0f, 7.01f, 14.0f, 9.5f);
        ol8hshfc.QVd7WzeM(11.99f, 14.0f, 9.5f, 14.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU;
        return whjgU;
    }

    public static final Object rGxYDgGQl(float f, float f2, float f3, OKFRHO okfrho, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        dLG4I dlg4i = uXKMcjV.f6rOkeW;
        Dr4CJZP dr4CJZP = (Dr4CJZP) dlg4i.invoke(f6);
        if (dr4CJZP == null) {
            dr4CJZP = ((Dr4CJZP) dlg4i.invoke(f4)).ezDzCv6();
        }
        Dr4CJZP dr4CJZP2 = dr4CJZP;
        Object O6GpiiET = O6GpiiET(new G4tDHF71Z(uXKMcjV, f4, dr4CJZP2, 56), new CCYij486c(okfrho, uXKMcjV, f4, f5, dr4CJZP2), Long.MIN_VALUE, new yw3oPFkX(4, hZG6iE9), zoQjxgQI);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        if (O6GpiiET != chvqd) {
            O6GpiiET = rHta768t;
        }
        return O6GpiiET == chvqd ? O6GpiiET : rHta768t;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object rj2oTU(String str, ZoQjxgQI zoQjxgQI) {
        HCVyny2t hCVyny2t;
        int i;
        if (zoQjxgQI instanceof HCVyny2t) {
            hCVyny2t = (HCVyny2t) zoQjxgQI;
            int i2 = hCVyny2t.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hCVyny2t.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = hCVyny2t.AAWjF6fH;
                i = hCVyny2t.QVd7WzeM;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    yMqw7iJI ymqw7iji = yMqw7iJI.ADIKda;
                    WM98S7JRC f6rOkeW = ymqw7iji.f6rOkeW(str);
                    if (f6rOkeW != null) {
                        return f6rOkeW;
                    }
                    HCQru4 f6rOkeW2 = EffectDef_VVuLd.f6rOkeW();
                    yMqw7iJI.ul9uLJUM(new GLRender_N2FX9(21, f6rOkeW2), str);
                    WM98S7JRC f6rOkeW3 = ymqw7iji.f6rOkeW(str);
                    if (f6rOkeW3 != null) {
                        return f6rOkeW3;
                    }
                    WorkMgr_EZX81a eZX81a = new WorkMgr_EZX81a(f6rOkeW2, skjdi, 18);
                    hCVyny2t.ADIKda = str;
                    hCVyny2t.QVd7WzeM = 1;
                    Object O6GpiiET = UI_s6jImW7A.O6GpiiET(90000L, eZX81a, hCVyny2t);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (O6GpiiET == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = hCVyny2t.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return yMqw7iJI.ADIKda.f6rOkeW(str);
            }
        }
        hCVyny2t = new HCVyny2t(zoQjxgQI);
        Object obj2 = hCVyny2t.AAWjF6fH;
        i = hCVyny2t.QVd7WzeM;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        return yMqw7iJI.ADIKda.f6rOkeW(str);
    }

    public static /* synthetic */ Object u7AVZt5(G4tDHF71Z g4tDHF71Z, Float f, xrwK4I xrwk4i, boolean Ads_z, dLG4I dlg4i, ZoQjxgQI zoQjxgQI, int i) {
        if ((i & 2) != 0) {
            xrwk4i = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null);
        }
        xrwK4I xrwk4i2 = xrwk4i;
        int i2 = 8;
        if ((i & 8) != 0) {
            dlg4i = new nPYtsYGf(i2);
        }
        return kYyJL6z(g4tDHF71Z, f, xrwk4i2, Ads_z, dlg4i, zoQjxgQI);
    }

    public static final void ul9uLJUM(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, fGWhN fgwhn, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(1007499951);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(fgwhn) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i3 = i2 & 14;
            boolean HFMOOd6dn = (i3 == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (HFMOOd6dn || NypfFTf == obj) {
                Object adiWBdA = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(adiWBdA);
                obj2 = adiWBdA;
            }
            AdiWBdA adiWBdA2 = (AdiWBdA) obj2;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(wrzndvw.f6rOkeW) | a9wpCYS.HFMOOd6dn(fgwhn.f6rOkeW);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj3 = NypfFTf2;
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                bKEGyCLGE bkegyclge = fgwhn.UgSSdblux;
                if (bkegyclge == null) {
                    bkegyclge = new bKEGyCLGE(3500L, 0.5f, 70L, 50L, 130L, 0.15f, 1, null, null);
                }
                Object Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(bkegyclge);
                a9wpCYS.IlzY9q(Nz1TwXGk);
                obj3 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj4 = NypfFTf3;
            if (NypfFTf3 == obj) {
                Object Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk2);
                obj4 = Nz1TwXGk2;
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
            String ETXmI2 = v9PYFr2V.ETXmI(clntcv2m.V48VRQ(), " · ", fgwhn.whjgU);
            boolean ADIKda2 = a9wpCYS.ADIKda(gkvO8DQb);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            Object obj5 = NypfFTf4;
            if (ADIKda2 || NypfFTf4 == obj) {
                Object fwjmbrfke = new fwjMbrFke(gkvO8DQb, r12);
                a9wpCYS.IlzY9q(fwjmbrfke);
                obj5 = fwjmbrfke;
            }
            ezDzCv6(384, EffectDef_ahYTF0COw.ABtCvv(1802768345, new PoseTrack_znJznJ(bcoboemnl, adiWBdA2, wrzndvw, fgwhn, gkvO8DQb, wcEWMG, clntcv2m, bcoboemnl2), a9wpCYS), a9wpCYS, (OeH2scV0n) obj5, ETXmI2);
            Integer num = (Integer) bcoboemnl2.getValue();
            if (num == null) {
                a9wpCYS.rinpGNjq6(1201768207);
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS2 = a9wpCYS;
            } else {
                a9wpCYS.rinpGNjq6(1201768208);
                int intValue = num.intValue();
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                Object obj6 = NypfFTf5;
                if (NypfFTf5 == obj) {
                    Object wLwdfdEN = new WLwdfdEN(bcoboemnl2, 5);
                    a9wpCYS.IlzY9q(wLwdfdEN);
                    obj6 = wLwdfdEN;
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj6;
                int i4 = (a9wpCYS.ADIKda(adiWBdA2) ? 1 : 0) | (a9wpCYS.ADIKda(wrzndvw) ? 1 : 0) | (a9wpCYS.HFMOOd6dn(bcoboemnl) ? 1 : 0) | (a9wpCYS.ADIKda(fgwhn) ? 1 : 0) | (a9wpCYS.ADIKda(gkvO8DQb) ? 1 : 0) | (i3 != 4 ? 0 : 1) | (a9wpCYS.ADIKda(clntcv2m) ? 1 : 0);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (i4 != 0 || NypfFTf6 == obj) {
                    Object felya = new FELYA(bcoboemnl2, adiWBdA2, wrzndvw, fgwhn, gkvO8DQb, wcEWMG, clntcv2m, bcoboemnl);
                    a9wpCYS.IlzY9q(felya);
                    NypfFTf6 = felya;
                }
                a9wpCYS2 = a9wpCYS;
                QVd7WzeM(clntcv2m, intValue, oeH2scV0n, (OeH2scV0n) NypfFTf6, a9wpCYS2, 384);
                a9wpCYS2.VqSO4Lt(false);
            }
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new R9qz2(wcEWMG, gkvO8DQb, wrzndvw, fgwhn, i, 1);
        }
    }

    public static /* synthetic */ Object v1apS(float f, float f2, OKFRHO okfrho, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI, int i) {
        if ((i & 8) != 0) {
            okfrho = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null);
        }
        return rGxYDgGQl(f, f2, TimelineKeyframeEngine.ezDzCv6, okfrho, hZG6iE9, zoQjxgQI);
    }

    public static final float wDcZsq(URTwCe9Pt uRTwCe9Pt) {
        nSMxCXf nsmxcxf = (nSMxCXf) uRTwCe9Pt.O6GpiiET(Graphics_k91.rGxYDgGQl);
        float LyrUgTu = nsmxcxf != null ? nsmxcxf.LyrUgTu() : 1.0f;
        if (LyrUgTu >= TimelineKeyframeEngine.ezDzCv6) {
            return LyrUgTu;
        }
        YuuPs32.whjgU("negative scale factor");
        return LyrUgTu;
    }

    public static final GXIrryl0 wG8XtF(JHD6Z5iL jHD6Z5iL, double[] dArr, double[] dArr2, ixiNe ixine, double[] dArr3, double[] dArr4, double d, double[] dArr5, double d2, double d3) {
        double[] dArr6 = jHD6Z5iL.f6rOkeW;
        if (!EffectDef_kkE67MZZm.u7AVZt5(ixine, dArr3, dArr4, d, (dArr2[0] * d3) + (dArr[0] * d2) + dArr6[0], (dArr2[1] * d3) + (dArr[1] * d2) + dArr6[1], (dArr2[2] * d3) + (dArr[2] * d2) + dArr6[2], dArr5)) {
            return null;
        }
        float f = (float) dArr5[0];
        float f2 = (float) dArr5[1];
        return new GXIrryl0((Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    public static final void wZgCypW(final U1246QOy6 u1246QOy6, final ixiNe ixine, final Long l, final xIoW1C xiow1c, final float f, final long j, final JHD6Z5iL jHD6Z5iL, final float f2, final dLG4I dlg4i, final HZG6iE9 hZG6iE9, final dLG4I dlg4i2, final boolean Ads_z, final Set set, final dLG4I dlg4i3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        final xxxBs8 xxxbs82;
        ss1 ss1Var;
        float f3;
        int i2;
        int i3;
        MDcxrTNI mDcxrTNI;
        ArrayList arrayList;
        int i4;
        int i5;
        double[] dArr;
        float f4;
        final float f5;
        ixiNe ixine2 = ixine;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        dlg4i.getClass();
        hZG6iE9.getClass();
        dlg4i2.getClass();
        a9wpCYS3.tGbU5au(-1749203611);
        int i6 = i | (a9wpCYS3.ADIKda(u1246QOy6) ? 4 : 2) | (a9wpCYS3.HFMOOd6dn(ixine2) ? 32 : 16) | (a9wpCYS3.HFMOOd6dn(l) ? 256 : 128) | (a9wpCYS3.HFMOOd6dn(xiow1c) ? 2048 : 1024) | (a9wpCYS3.ul9uLJUM(f) ? 16384 : 8192) | (a9wpCYS3.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS3.ADIKda(jHD6Z5iL) ? 1048576 : 524288) | (a9wpCYS3.ul9uLJUM(f2) ? 8388608 : 4194304) | (a9wpCYS3.ADIKda(dlg4i) ? 67108864 : 33554432) | (a9wpCYS3.ADIKda(hZG6iE9) ? 536870912 : 268435456);
        int i7 = (a9wpCYS3.ADIKda(dlg4i2) ? (char) 4 : (char) 2) | (a9wpCYS3.pCMOplmOO(Ads_z) ? ' ' : (char) 16) | (a9wpCYS3.ADIKda(set) ? (char) 256 : (char) 128) | (a9wpCYS3.ADIKda(dlg4i3) ? (char) 2048 : (char) 1024) | 24576;
        if (a9wpCYS3.EdgpIq(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS3.QVd7WzeM(RyRPy.pCMOplmOO);
            float f6 = xiow1c.f6rOkeW;
            float UI_f7 = xiow1c.whjgU;
            boolean HFMOOd6dn = a9wpCYS3.HFMOOd6dn(u1246QOy6);
            int Ads_i8 = i6 & Token.DOT;
            boolean ul9uLJUM = HFMOOd6dn | (Ads_i8 == 32) | ((i6 & 896) == 256) | a9wpCYS3.ul9uLJUM(UI_f7);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (ul9uLJUM || NypfFTf == ss1Var2) {
                if (l == null) {
                    mDcxrTNI = new MDcxrTNI(new int[0], new float[0], new float[0], new float[0]);
                    i2 = i7;
                    i3 = i6;
                    f3 = UI_f7;
                    ss1Var = ss1Var2;
                } else {
                    double[] AAWjF6fH2 = EffectDef_kkE67MZZm.AAWjF6fH(ixine2);
                    double[] yzolvGg = EffectDef_kkE67MZZm.yzolvGg(ixine2, UI_f7);
                    double LyrUgTu = EffectDef_kkE67MZZm.LyrUgTu(ixine2, UI_f7);
                    double[] dArr2 = new double[3];
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ss1Var = ss1Var2;
                    ArrayList arrayList4 = new ArrayList();
                    f3 = UI_f7;
                    ArrayList arrayList5 = new ArrayList();
                    int UI_i9 = 0;
                    for (IT7vTij4 iT7vTij4 : u1246QOy6.ezDzCv6) {
                        int i10 = UI_i9 + 1;
                        double[] dArr3 = AAWjF6fH2;
                        double[] dArr4 = yzolvGg;
                        if (l.longValue() < iT7vTij4.ul9uLJUM || l.longValue() > iT7vTij4.l844Z) {
                            arrayList = arrayList2;
                            i4 = i7;
                            i5 = i6;
                            dArr = dArr2;
                        } else {
                            arrayList = arrayList2;
                            i4 = i7;
                            i5 = i6;
                            dArr = dArr2;
                            if (EffectDef_kkE67MZZm.u7AVZt5(ixine, dArr3, dArr4, LyrUgTu, iT7vTij4.f6rOkeW, iT7vTij4.whjgU, iT7vTij4.ezDzCv6, dArr)) {
                                arrayList.add(Integer.valueOf(UI_i9));
                                arrayList3.add(Float.valueOf((float) dArr[0]));
                                arrayList4.add(Float.valueOf((float) dArr[1]));
                                arrayList5.add(Float.valueOf((float) dArr[2]));
                            }
                        }
                        arrayList2 = arrayList;
                        dArr2 = dArr;
                        i6 = i5;
                        i7 = i4;
                        UI_i9 = i10;
                        AAWjF6fH2 = dArr3;
                        yzolvGg = dArr4;
                    }
                    ixine2 = ixine;
                    i2 = i7;
                    i3 = i6;
                    mDcxrTNI = new MDcxrTNI(BVWVeKmIb.VlVBNV4cW(arrayList2), BVWVeKmIb.yAWRFT8N(arrayList3), BVWVeKmIb.yAWRFT8N(arrayList4), BVWVeKmIb.yAWRFT8N(arrayList5));
                    a9wpCYS3 = a9wpCYS;
                }
                NypfFTf = mDcxrTNI;
                a9wpCYS3.IlzY9q(NypfFTf);
            } else {
                i2 = i7;
                i3 = i6;
                f3 = UI_f7;
                ss1Var = ss1Var2;
            }
            final MDcxrTNI mDcxrTNI2 = (MDcxrTNI) NypfFTf;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(mDcxrTNI2, a9wpCYS3);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS3);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j), a9wpCYS3);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS3);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS3);
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS3);
            bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(ixine2, a9wpCYS3);
            bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(u1246QOy6, a9wpCYS3);
            bcOBOeMNL nxY6Wnl9 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(Ads_z), a9wpCYS3);
            bcOBOeMNL nxY6Wnl10 = EffectDef_lpDEzQ097.nxY6Wnl(set, a9wpCYS3);
            bcOBOeMNL nxY6Wnl11 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i3, a9wpCYS3);
            float f6rOkeW = rIs4oPKOG.f6rOkeW() * 90.0f;
            float f6rOkeW2 = rIs4oPKOG.f6rOkeW() * 26.0f;
            xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(K1RHrz.ezDzCv6);
            Float valueOf = Float.valueOf(f6);
            Float valueOf2 = Float.valueOf(f3);
            float f8 = f3;
            boolean ul9uLJUM2 = a9wpCYS3.ul9uLJUM(f6) | a9wpCYS3.ul9uLJUM(f8) | a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.HFMOOd6dn(nxY6Wnl3) | a9wpCYS3.HFMOOd6dn(nxY6Wnl8) | a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.HFMOOd6dn(nxY6Wnl7) | a9wpCYS3.ul9uLJUM(f6rOkeW) | a9wpCYS3.HFMOOd6dn(nxY6Wnl4) | a9wpCYS3.HFMOOd6dn(nxY6Wnl9) | a9wpCYS3.HFMOOd6dn(nxY6Wnl10) | a9wpCYS3.HFMOOd6dn(nxY6Wnl5) | a9wpCYS3.HFMOOd6dn(nxY6Wnl6) | a9wpCYS3.ul9uLJUM(f6rOkeW2) | a9wpCYS3.HFMOOd6dn(nxY6Wnl11);
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            ss1 ss1Var3 = ss1Var;
            if (ul9uLJUM2 || NypfFTf2 == ss1Var3) {
                NypfFTf2 = new PoseTrack_bXuUByGzA(f6, f8, f6rOkeW2, f6rOkeW, nxY6Wnl9, nxY6Wnl10, nxY6Wnl8, nxY6Wnl, nxY6Wnl7, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, nxY6Wnl5, nxY6Wnl6, nxY6Wnl11);
                f4 = f6;
                f5 = f8;
                a9wpCYS3.IlzY9q(NypfFTf2);
            } else {
                f5 = f8;
                f4 = f6;
            }
            xxxBs8 whjgU = PoseTrack_xSvDYbMr.whjgU(u7AVZt5, valueOf, valueOf2, (PointerInputEventHandler) NypfFTf2);
            boolean ul9uLJUM3 = a9wpCYS3.ul9uLJUM(f4) | a9wpCYS3.ul9uLJUM(f5) | ((i3 & 57344) == 16384) | ((i3 & 458752) == 131072) | a9wpCYS3.HFMOOd6dn(rIs4oPKOG) | a9wpCYS3.ADIKda(jHD6Z5iL) | a9wpCYS3.ADIKda(mDcxrTNI2) | a9wpCYS3.ADIKda(u1246QOy6) | a9wpCYS3.ADIKda(set) | ((i2 & Token.DOT) == 32) | ((i3 & 29360128) == 8388608) | (Ads_i8 == 32);
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            if (ul9uLJUM3 || NypfFTf3 == ss1Var3) {
                final float Ads_f9 = f4;
                a9wpCYS2 = a9wpCYS3;
                dLG4I dlg4i4 = new dLG4I() { // from class: DpwDA4
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        UI_un0 un0Var;
                        Set set2;
                        MDcxrTNI mDcxrTNI3;
                        U1246QOy6 u1246QOy62;
                        Set set3;
                        float f10;
                        GH189hEdB gH189hEdB;
                        long j2 = j;
                        RIs4oPKOG rIs4oPKOG2 = rIs4oPKOG;
                        MDcxrTNI mDcxrTNI4 = mDcxrTNI2;
                        U1246QOy6 u1246QOy63 = u1246QOy6;
                        Set set4 = set;
                        float f11 = f2;
                        ixiNe ixine3 = ixine;
                        GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                        gH189hEdB2.getClass();
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) / Ads_f9;
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L));
                        float f12 = f5;
                        float min = Math.min(intBitsToFloat, intBitsToFloat2 / f12) * f;
                        float f13 = 1.0f / min;
                        UI_un0 krCyMP = gH189hEdB2.krCyMP();
                        long kYyJL6z = krCyMP.kYyJL6z();
                        krCyMP.rGxYDgGQl().HFMOOd6dn();
                        try {
                            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
                            UI_un0 un0Var2 = (UI_un0) ucrh6me.AAWjF6fH;
                            GH189hEdB gH189hEdB3 = gH189hEdB2;
                            ucrh6me.wG8XtF((Float.intBitsToFloat((int) (un0Var2.kYyJL6z() >> 32)) / 2.0f) + Float.intBitsToFloat((int) (j2 >> 32)), (Float.intBitsToFloat((int) (un0Var2.kYyJL6z() & 4294967295L)) / 2.0f) + Float.intBitsToFloat((int) (j2 & 4294967295L)));
                            ucrh6me.u7AVZt5(min, min, 0L);
                            float f6rOkeW3 = rIs4oPKOG2.f6rOkeW() * f13;
                            JHD6Z5iL jHD6Z5iL2 = jHD6Z5iL;
                            if (jHD6Z5iL2 != null) {
                                int[] iArr = jHD6Z5iL2.ul9uLJUM;
                                set2 = new HashSet(P70L5.ABtCvv(iArr.length));
                                for (int i11 : iArr) {
                                    set2.add(Integer.valueOf(i11));
                                }
                            } else {
                                set2 = u3kuG.ADIKda;
                            }
                            float tan = (f12 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
                            int length = mDcxrTNI4.f6rOkeW.length;
                            int i12 = 0;
                            while (i12 < length) {
                                int i13 = mDcxrTNI4.f6rOkeW[i12];
                                float f14 = mDcxrTNI4.whjgU[i12];
                                float f15 = mDcxrTNI4.ezDzCv6[i12];
                                float f16 = f6rOkeW3;
                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((5.0f * tan) / mDcxrTNI4.ul9uLJUM[i12], 2.5f, 9.0f) * f16;
                                IT7vTij4 iT7vTij42 = (IT7vTij4) u1246QOy63.ezDzCv6.get(i13);
                                if (set4.contains(Integer.valueOf(iT7vTij42.HFMOOd6dn))) {
                                    float f17 = j8bBm6Bc * 1.2f;
                                    mDcxrTNI3 = mDcxrTNI4;
                                    GH189hEdB gH189hEdB4 = gH189hEdB3;
                                    f10 = f12;
                                    un0Var = krCyMP;
                                    try {
                                        GH189hEdB.nRQYckxJL(gH189hEdB4, XcKdE5p6S.efpUr, f17, (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        u1246QOy62 = u1246QOy63;
                                        set3 = set4;
                                        GH189hEdB.nRQYckxJL(gH189hEdB4, FLGa5.l844Z, f17, (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f16 * 1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                                        gH189hEdB = gH189hEdB4;
                                    } catch (Throwable th) {
                                        th = th;
                                        v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
                                        throw th;
                                    }
                                } else {
                                    mDcxrTNI3 = mDcxrTNI4;
                                    u1246QOy62 = u1246QOy63;
                                    set3 = set4;
                                    f10 = f12;
                                    un0Var = krCyMP;
                                    float f18 = iT7vTij42.UgSSdblux;
                                    long j3 = set2.contains(Integer.valueOf(i13)) ? FLGa5.l844Z : f18 < 1.0f ? XcKdE5p6S.LjzdkTaiR : f18 < 2.0f ? XcKdE5p6S.JDp16 : XcKdE5p6S.efpUr;
                                    float f19 = (set2.contains(Integer.valueOf(i13)) ? 2.0f : 1.3f) * f16;
                                    float f20 = f14 - j8bBm6Bc;
                                    float f21 = f15 - j8bBm6Bc;
                                    float f22 = f14 + j8bBm6Bc;
                                    float f23 = f15 + j8bBm6Bc;
                                    gH189hEdB = gH189hEdB3;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, j3, (Float.floatToRawIntBits(f20) << 32) | (Float.floatToRawIntBits(f21) & 4294967295L), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f23) & 4294967295L), f19, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, j3, (Float.floatToRawIntBits(f23) & 4294967295L) | (Float.floatToRawIntBits(f20) << 32), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f21) & 4294967295L), f19, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                }
                                i12++;
                                krCyMP = un0Var;
                                gH189hEdB3 = gH189hEdB;
                                f6rOkeW3 = f16;
                                mDcxrTNI4 = mDcxrTNI3;
                                f12 = f10;
                                u1246QOy63 = u1246QOy62;
                                set4 = set3;
                            }
                            float f24 = f6rOkeW3;
                            float f25 = f12;
                            un0Var = krCyMP;
                            GH189hEdB gH189hEdB5 = gH189hEdB3;
                            if (jHD6Z5iL2 != null && !Ads_z) {
                                EffectDef_L2rF0s4.efpUr(gH189hEdB5, jHD6Z5iL2, f11, ixine3, f25, f24);
                            }
                            v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
                            return RHta768t.f6rOkeW;
                        } catch (Throwable th2) {
                            th = th2;
                            un0Var = krCyMP;
                        }
                    }
                };
                a9wpCYS2.IlzY9q(dlg4i4);
                NypfFTf3 = dlg4i4;
            } else {
                a9wpCYS2 = a9wpCYS3;
            }
            EffectDef_wUzRf.f6rOkeW(whjgU, (dLG4I) NypfFTf3, a9wpCYS2, 0);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS2 = a9wpCYS3;
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(ixine, l, xiow1c, f, j, jHD6Z5iL, f2, dlg4i, hZG6iE9, dlg4i2, Ads_z, set, dlg4i3, xxxbs82, i) { // from class: bWy7FGJ
                public final /* synthetic */ ixiNe AAWjF6fH;
                public final /* synthetic */ xIoW1C ETXmI;
                public final /* synthetic */ float K9OlLG;
                public final /* synthetic */ xxxBs8 LjzdkTaiR;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ Set O6GpiiET;
                public final /* synthetic */ Long QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                public final /* synthetic */ boolean rGxYDgGQl;
                public final /* synthetic */ dLG4I rj2oTU;
                public final /* synthetic */ dLG4I v1apS;
                public final /* synthetic */ JHD6Z5iL wZgCypW;
                public final /* synthetic */ float yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_L2rF0s4.wZgCypW(U1246QOy6.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void whjgU(final String str, final int i, final yLL1s yll1s, final int i2, final dLG4I dlg4i, final dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, final int i3) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-157504851);
        int i4 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i3 | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.ADIKda(yll1s) ? 256 : Token.CATCH);
        if ((i3 & 3072) == 0) {
            i4 |= a9wpCYS2.l844Z(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192;
        }
        int i5 = i4 | (a9wpCYS2.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i5 & 1, (74899 & i5) != 74898)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 AAWjF6fH2 = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 36.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, AAWjF6fH2);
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
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 104.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i5 & 14) | 28080, 992);
            a9wpCYS2 = a9wpCYS;
            EffectDef_sZJ9jWcP.f6rOkeW(EffectDef_p54LN8d.IexGxNR(i, yll1s), dlg4i2, yll1s, null, dlg4i, i2, false, XcKdE5p6S.LyrUgTu, new LayoutWeightElement(1.0f, true), a9wpCYS2, ((i5 >> 12) & Token.DOT) | 12582912 | (i5 & 896) | (57344 & i5) | (458752 & (i5 << 6)), 72);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: eYNC5QHa
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    EffectDef_L2rF0s4.whjgU(str, i, yll1s, i2, dlg4i, dlg4i2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void yzolvGg(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Skjdi skjdi;
        Object obj;
        eCD0vO1o ecd0vo1o;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(688511677);
        int i2 = 2;
        int i3 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            NgkhN5LDo ngkhN5LDo = (NgkhN5LDo) gkvO8DQb.l844Z.getValue();
            if (ngkhN5LDo == null) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i4);
                    return;
                }
                return;
            }
            ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                skjdi = null;
                if (!l3yuamda6.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = l3yuamda6.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, ngkhN5LDo.f6rOkeW)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw = (wrznDVW) obj;
            fGWhN ezDzCv6 = (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(ngkhN5LDo.whjgU);
            if (wrzndvw == null || ezDzCv6 == null) {
                a9wpCYS.rinpGNjq6(-1312176314);
                boolean ADIKda2 = a9wpCYS.ADIKda(gkvO8DQb) | a9wpCYS.HFMOOd6dn(ngkhN5LDo);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new Graphics_Xh2PCzxk(gkvO8DQb, ngkhN5LDo, skjdi, 26);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, ngkhN5LDo);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i2);
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(-1315912155);
            a9wpCYS.VqSO4Lt(false);
            if (ngkhN5LDo.ezDzCv6) {
                a9wpCYS.rinpGNjq6(234773153);
                pCMOplmOO(wcEWMG, gkvO8DQb, wrzndvw, ezDzCv6, a9wpCYS, i3 & Token.VAR);
            } else {
                a9wpCYS.rinpGNjq6(234774495);
                ul9uLJUM(wcEWMG, gkvO8DQb, wrzndvw, ezDzCv6, a9wpCYS, i3 & Token.VAR);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS.v1apS();
        if (v1apS3 != null) {
            v1apS3.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 3);
        }
    }

    public abstract e91 BeCsUfuE();

    public abstract Integer HyZdy();
}
