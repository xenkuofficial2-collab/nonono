package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.provider.Settings;
import android.widget.VideoView;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_dw {
    public static PKZt48 LjzdkTaiR;
    public static PKZt48 O6GpiiET;
    public static final PoseTrack_I5TUgJER ezDzCv6;
    public static String f6rOkeW;
    public static PKZt48 rGxYDgGQl;
    public static PKZt48 rj2oTU;
    public static final PoseTrack_I5TUgJER ul9uLJUM;
    public static PKZt48 v1apS;
    public static final PoseTrack_I5TUgJER whjgU;
    public static final String[] l844Z = {"font/ttf", "font/otf", "application/x-font-ttf", "application/octet-stream", "*/*"};
    public static final byte[] UgSSdblux = {48, 49, 53, 0};
    public static final byte[] HFMOOd6dn = {48, 49, 48, 0};
    public static final byte[] pCMOplmOO = {48, 48, 57, 0};
    public static final byte[] ADIKda = {48, 48, 53, 0};
    public static final byte[] AAWjF6fH = {48, 48, 49, 0};
    public static final byte[] QVd7WzeM = {48, 48, 49, 0};
    public static final byte[] ETXmI = {48, 48, 50, 0};
    public static final ba1 yzolvGg = new ba1("NO_THREAD_ELEMENTS", 3);
    public static final Lzb0T LyrUgTu = new Lzb0T(13);
    public static final Lzb0T wZgCypW = new Lzb0T(14);
    public static final Lzb0T K9OlLG = new Lzb0T(15);
    public static final a9 VqSO4Lt = new a9(16);
    public static final ak0 qLct9R1Ik = new ak0(7);

    static {
        byte Ads_b = 0;
        whjgU = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(27, Ads_b), false, 2114206605);
        ezDzCv6 = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(28, Ads_b), false, -1225329715);
        ul9uLJUM = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(29, Ads_b), false, -2112082186);
    }

    public static final double A05T2PMh(long j, int i, Map map, long j2) {
        if (BeCsUfuE(j, j2, i + 64) < EffectDef_p54LN8d.j8bBm6Bc(DeqBrqJkz(map, "centerBias", TimelineKeyframeEngine.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, 1.0f)) {
            return 0.0d;
        }
        return (BeCsUfuE(j, j2, i) * 2.0d) - 1.0d;
    }

    public static final long AAWjF6fH(int i, bcOBOeMNL bcoboemnl, int i2, float f, long j) {
        float floatValue = ((((-((rWPTY) Jt291r.f6rOkeW.get(i2)).ezDzCv6) - ((Number) ((List) ((List) bcoboemnl.getValue()).get(i2)).get(0)).floatValue()) - 90.0f) * 3.1415927f) / 180.0f;
        float floatValue2 = (((((Number) ((List) ((List) bcoboemnl.getValue()).get(i2)).get(i)).floatValue() / 100.0f) * 0.35f) + 0.65f) * f;
        double d = floatValue;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        return GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda((Float.floatToRawIntBits(cos) << 32) | (Float.floatToRawIntBits(sin) & 4294967295L), floatValue2));
    }

    public static final float ABtCvv(double d, Map map, float f, int i, long j, float f2, float f3, String str, int i2, float f4) {
        double M2b6zB;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        double DeqBrqJkz = (DeqBrqJkz(map, str.concat("Phase"), TimelineKeyframeEngine.ezDzCv6) * 1.0d) + (DeqBrqJkz(map, "phase", TimelineKeyframeEngine.ezDzCv6) * 1.0d) + d;
        double d2 = f * DeqBrqJkz;
        float DeqBrqJkz2 = DeqBrqJkz(map, str.concat("RandFreq"), 1.0f);
        if (DeqBrqJkz2 < TimelineKeyframeEngine.ezDzCv6) {
            DeqBrqJkz2 = 0.0f;
        }
        double d3 = d2 * DeqBrqJkz2;
        if (i == 2) {
            long floor = (long) Math.floor(d3);
            double A05T2PMh = A05T2PMh(j, i2, map, floor);
            M2b6zB = x81uH1X.LjzdkTaiR(A05T2PMh(j, i2, map, floor + 1), A05T2PMh, (d3 - Math.floor(d3)) * EffectDef_p54LN8d.j8bBm6Bc(DeqBrqJkz(map, "drift", 0.3f), TimelineKeyframeEngine.ezDzCv6, 1.0f), A05T2PMh);
        } else {
            M2b6zB = ((M2b6zB(j, i2 + 32, (4.0d * d3) + 0.73d) * 0.25d) + ((M2b6zB(j, i2 + 16, (2.0d * d3) + 0.37d) * 0.5d) + M2b6zB(j, i2, d3))) / 1.75d;
        }
        float DeqBrqJkz3 = DeqBrqJkz(map, str.concat("WaveFreq"), 0.5f);
        if (DeqBrqJkz3 < TimelineKeyframeEngine.ezDzCv6) {
            DeqBrqJkz3 = 0.0f;
        }
        double d4 = DeqBrqJkz * DeqBrqJkz3;
        double sin = Math.sin((d4 - Math.floor(d4)) * 6.283185307179586d);
        double d5 = f2 * f3;
        float DeqBrqJkz4 = DeqBrqJkz(map, str.concat("RandAmp"), f4);
        if (DeqBrqJkz4 < TimelineKeyframeEngine.ezDzCv6) {
            DeqBrqJkz4 = 0.0f;
        }
        double d6 = DeqBrqJkz4 * M2b6zB;
        float DeqBrqJkz5 = DeqBrqJkz(map, str.concat("WaveAmp"), TimelineKeyframeEngine.ezDzCv6);
        if (DeqBrqJkz5 >= TimelineKeyframeEngine.ezDzCv6) {
            f5 = DeqBrqJkz5;
        }
        return (float) (((f5 * sin) + d6) * d5);
    }

    public static final void ADIKda(ArrayList arrayList, int i, int i2, dLG4I dlg4i, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        int i4;
        a9wpCYS.tGbU5au(1399835370);
        int i5 = i3 | (a9wpCYS.ADIKda(arrayList) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.l844Z(i2) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.ADIKda(gDlMcAC) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(arrayList, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(Integer.valueOf(i), a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(gDlMcAC, a9wpCYS);
            xxxBs8 qLct9R1Ik2 = K1RHrz.qLct9R1Ik(MediaCodec_X5PRUel.l844Z(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7);
            Integer valueOf = Integer.valueOf(i2);
            int i6 = i5 & 896;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | (i6 == 256) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                i4 = i2;
                Object iFapYO1q = new PoseTrack_IFapYO1q(i4, nxY6Wnl, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4);
                a9wpCYS.IlzY9q(iFapYO1q);
                NypfFTf = iFapYO1q;
            } else {
                i4 = i2;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(qLct9R1Ik2, valueOf, (PointerInputEventHandler) NypfFTf);
            boolean HFMOOd6dn3 = (i6 == 256) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | ((i5 & Token.DOT) == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj) {
                NypfFTf2 = new S69OETvCT(i4, i, nxY6Wnl);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf2, a9wpCYS, 0);
        } else {
            i4 = i2;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new vIJXVK(arrayList, i, i4, dlg4i, gDlMcAC, i3);
        }
    }

    public static double BeCsUfuE(long j, long j2, int i) {
        long HFMOOd6dn2 = H6OWkXZ5h.HFMOOd6dn(i, -4658895280553007687L, (j * (-7046029254386353131L)) + j2, -7046029254386353131L);
        long j3 = (HFMOOd6dn2 ^ (HFMOOd6dn2 >>> 30)) * (-4658895280553007687L);
        long j4 = (j3 ^ (j3 >>> 27)) * (-7723592293110705685L);
        return ((j4 ^ (j4 >>> 31)) >>> 40) / 1.6777216E7d;
    }

    public static double CaRhJh1(double d) {
        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(d, 0.0d, 1.0d);
        return ((((6.0d * lfEweIeJ) - 15.0d) * lfEweIeJ) + 10.0d) * lfEweIeJ * lfEweIeJ * lfEweIeJ;
    }

    public static float DeqBrqJkz(Map map, String str, float f) {
        Float f2 = (Float) map.get(str);
        if (f2 != null) {
            if (Math.abs(f2.floatValue()) > Float.MAX_VALUE) {
                f2 = null;
            }
            if (f2 != null) {
                return f2.floatValue();
            }
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0161, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r3.NypfFTf(), java.lang.Integer.valueOf(r5)) == false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(List list, Set set, dLG4I dlg4i, boolean Ads_z, OeH2scV0n oeH2scV0n, float f, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        float f2;
        xxxBs8 xxxbs82;
        int i2;
        int i3;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        bcOBOeMNL bcoboemnl;
        long j;
        long j2;
        bcOBOeMNL bcoboemnl2;
        DataModel_rDGEZzxE rdgezzxe;
        DataModel_rDGEZzxE rdgezzxe2;
        DataModel_rDGEZzxE rdgezzxe3;
        bcOBOeMNL bcoboemnl3;
        Ag92vGOx1 ag92vGOx1;
        dJrprtRJ djrprtrj;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        bcOBOeMNL bcoboemnl4;
        boolean z2;
        byte Ads_b;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS2;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        Rn7KVJ rn7KVJ;
        Object obj;
        boolean z3;
        final DataModel_rDGEZzxE rdgezzxe4;
        final DataModel_rDGEZzxE rdgezzxe5;
        bcOBOeMNL bcoboemnl5;
        String YdD2RX;
        String str;
        String AAWjF6fH2;
        Object NypfFTf;
        String yzolvGg2;
        String yzolvGg3;
        String str2;
        String str3;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        list.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS3.tGbU5au(888158279);
        int i5 = i | (a9wpCYS3.ADIKda(list) ? 4 : 2) | (a9wpCYS3.ADIKda(set) ? 32 : 16) | (a9wpCYS3.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 2048 : 1024) | 1769472;
        if (a9wpCYS3.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float f6rOkeW2 = ((RIs4oPKOG) a9wpCYS3.QVd7WzeM(RyRPy.pCMOplmOO)).f6rOkeW();
            K77fg k77fg = (K77fg) a9wpCYS3.QVd7WzeM(RyRPy.ETXmI);
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf2;
            int i6 = i5 & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(list, a9wpCYS3);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(set, a9wpCYS3);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(Ads_z), a9wpCYS3);
            Boolean bool = (Boolean) bcoboemnl6.getValue();
            bool.getClass();
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(bool, a9wpCYS3);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(k77fg, a9wpCYS3);
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            if (NypfFTf3 == obj2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (NypfFTf4 == obj2) {
                NypfFTf4 = H6OWkXZ5h.yzolvGg(-1, a9wpCYS3);
            }
            DataModel_rDGEZzxE rdgezzxe6 = (DataModel_rDGEZzxE) NypfFTf4;
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (NypfFTf5 == obj2) {
                i2 = 0;
                NypfFTf5 = H6OWkXZ5h.yzolvGg(0, a9wpCYS3);
            } else {
                i2 = 0;
            }
            DataModel_rDGEZzxE rdgezzxe7 = (DataModel_rDGEZzxE) NypfFTf5;
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == obj2) {
                NypfFTf6 = H6OWkXZ5h.yzolvGg(i2, a9wpCYS3);
            }
            DataModel_rDGEZzxE rdgezzxe8 = (DataModel_rDGEZzxE) NypfFTf6;
            Object NypfFTf7 = a9wpCYS3.NypfFTf();
            if (NypfFTf7 == obj2) {
                NypfFTf7 = new DataModel_ku1nCC8J();
                a9wpCYS3.IlzY9q(NypfFTf7);
            }
            DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) NypfFTf7;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 0);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, yzolvGg4);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8) {
                i3 = i5;
            } else {
                i3 = i5;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi6);
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi7, hnbcH);
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            long j3 = XcKdE5p6S.rGxYDgGQl;
            long j4 = XcKdE5p6S.LjzdkTaiR;
            xxxBs8 kYyJL6z = kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 240.0f), kw71SC.whjgU(10.0f));
            if (((Boolean) bcoboemnl7.getValue()).booleanValue()) {
                b4nhmkOZi = b4nhmkOZi7;
                bcoboemnl = nxY6Wnl3;
                j = Timeline_an1.HyZdy(0.06f, XcKdE5p6S.wZgCypW, j4);
            } else {
                b4nhmkOZi = b4nhmkOZi7;
                bcoboemnl = nxY6Wnl3;
                j = XcKdE5p6S.wZgCypW;
            }
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, EffectDef_vg0.l844Z);
            Object NypfFTf8 = a9wpCYS3.NypfFTf();
            if (NypfFTf8 == obj2) {
                NypfFTf8 = new Graphics_Js4ARJAK(j3, ku1ncc8j, j4, rdgezzxe6);
                j2 = j4;
                a9wpCYS3.IlzY9q(NypfFTf8);
            } else {
                j2 = j4;
            }
            xxxBs8 f6rOkeW4 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(whjgU2, (dLG4I) NypfFTf8);
            bcOBOeMNL bcoboemnl8 = bcoboemnl;
            boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.HFMOOd6dn(nxY6Wnl4) | a9wpCYS3.ul9uLJUM(f6rOkeW2) | a9wpCYS3.HFMOOd6dn(bcoboemnl8) | a9wpCYS3.HFMOOd6dn(nxY6Wnl5);
            Object NypfFTf9 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf9 == obj2) {
                NypfFTf9 = new PoseTrack_eVlSB(ku1ncc8j, nxY6Wnl4, nxY6Wnl2, rdgezzxe7, rdgezzxe8, rdgezzxe6, bcoboemnl7, f6rOkeW2, bcoboemnl8, nxY6Wnl5, nxY6Wnl);
                bcoboemnl2 = nxY6Wnl2;
                rdgezzxe = rdgezzxe7;
                rdgezzxe2 = rdgezzxe8;
                rdgezzxe3 = rdgezzxe6;
                bcoboemnl3 = nxY6Wnl;
                a9wpCYS3.IlzY9q(NypfFTf9);
            } else {
                rdgezzxe2 = rdgezzxe8;
                bcoboemnl3 = nxY6Wnl;
                bcoboemnl2 = nxY6Wnl2;
                rdgezzxe3 = rdgezzxe6;
                rdgezzxe = rdgezzxe7;
            }
            xxxBs8 f6rOkeW5 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW4, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf9);
            dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW5);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, yzolvGg5);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi6);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi8 = b4nhmkOZi;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi8, hnbcH2);
            boolean Ads_z4 = set.size() == 1;
            long j5 = XcKdE5p6S.K9OlLG;
            dJrprtRJ djrprtrj3 = DepthMeshTextureRenderer.ETXmI;
            BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
            final bcOBOeMNL bcoboemnl9 = bcoboemnl3;
            long j6 = j2;
            ModelVideoImportPipeline.ezDzCv6(list, set, dlg4i, MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(ag92vGOx12, djrprtrj3), TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), false, TimelineKeyframeEngine.ezDzCv6, j5, a9wpCYS3, i6 | 1597440 | (i3 & Token.DOT) | (i3 & 896), 32);
            if (((Boolean) bcoboemnl7.getValue()).booleanValue()) {
                a9wpCYS3.rinpGNjq6(1451437161);
                if (Ads_z4) {
                    ViP2EXHg viP2EXHg = (ViP2EXHg) BVWVeKmIb.rhcemTaC(list, ((Number) BVWVeKmIb.vMWSEP5G(set)).intValue());
                    yzolvGg2 = viP2EXHg != null ? viP2EXHg.f6rOkeW : "";
                    yzolvGg3 = yzolvGg(rdgezzxe.HFMOOd6dn());
                    str2 = "Δ";
                    str3 = " ";
                } else {
                    yzolvGg2 = yzolvGg(rdgezzxe.HFMOOd6dn());
                    yzolvGg3 = yzolvGg(rdgezzxe2.HFMOOd6dn());
                    str2 = "ΔX ";
                    str3 = " · ΔY ";
                }
                String rj2oTU2 = H6OWkXZ5h.rj2oTU(str2, yzolvGg2, str3, yzolvGg3);
                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(11);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.LyrUgTu;
                xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(ag92vGOx12, djrprtrj3), TimelineKeyframeEngine.ezDzCv6, 66.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.UhKhm3qDn, kw71SC.whjgU(6.0f)), 8.0f, 3.0f);
                djrprtrj = djrprtrj2;
                b4nhmkOZi2 = b4nhmkOZi4;
                i4 = i3;
                bcoboemnl4 = bcoboemnl2;
                z2 = true;
                ag92vGOx1 = ag92vGOx12;
                Ads_b = 0;
                PoseTrack_SOH0xex.whjgU(rj2oTU2, wZgCypW2, j6, kYyJL6z2, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597824, 0, 262056);
                a9wpCYS2 = a9wpCYS3;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                ag92vGOx1 = ag92vGOx12;
                djrprtrj = djrprtrj2;
                b4nhmkOZi2 = b4nhmkOZi4;
                bcoboemnl4 = bcoboemnl2;
                z2 = true;
                Ads_b = 0;
                i4 = i3;
                a9wpCYS3.rinpGNjq6(1452243161);
                PoseTrack_SOH0xex.whjgU(clntcv2m.Oy4LmH(), MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.wZgCypW), TimelineKeyframeEngine.ezDzCv6, 20.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262056);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.VqSO4Lt), 8.0f);
            xCKivj xckivj = new xCKivj(6.0f, z2, new EffectDef_bnwYWoiN(3, Ads_b));
            Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
            wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(xckivj, rn7KVJ2, a9wpCYS2, 6);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                kJ6awnFR5 = kJ6awnFR52;
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                kJ6awnFR5 = kJ6awnFR52;
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW6);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg6);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                b4nhmkOZi3 = b4nhmkOZi6;
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
            } else {
                b4nhmkOZi3 = b4nhmkOZi6;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH3);
            VqSO4Lt((i4 >> 6) & 1008, a9wpCYS2, oeH2scV0n, clntcv2m.kcpmEQ(), Ads_z);
            if (Ads_z4) {
                rn7KVJ = rn7KVJ2;
                obj = obj2;
                z3 = false;
                a9wpCYS2.rinpGNjq6(-1799619909);
            } else {
                a9wpCYS2.rinpGNjq6(-1997255642);
                int HFMOOd6dn3 = rdgezzxe3.HFMOOd6dn();
                if (HFMOOd6dn3 == 1) {
                    YdD2RX = clntcv2m.YdD2RX();
                    str = " X";
                } else if (HFMOOd6dn3 != 2) {
                    AAWjF6fH2 = clntcv2m.YdD2RX();
                    boolean booleanValue = ((Boolean) bcoboemnl6.getValue()).booleanValue();
                    NypfFTf = a9wpCYS2.NypfFTf();
                    obj = obj2;
                    if (NypfFTf != obj) {
                        rn7KVJ = rn7KVJ2;
                        NypfFTf = new UeIFbT8(bcoboemnl6, 20);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    } else {
                        rn7KVJ = rn7KVJ2;
                    }
                    VqSO4Lt(384, a9wpCYS2, (OeH2scV0n) NypfFTf, AAWjF6fH2, booleanValue);
                    z3 = false;
                } else {
                    YdD2RX = clntcv2m.YdD2RX();
                    str = " Y";
                }
                AAWjF6fH2 = v9PYFr2V.AAWjF6fH(YdD2RX, str);
                boolean booleanValue2 = ((Boolean) bcoboemnl6.getValue()).booleanValue();
                NypfFTf = a9wpCYS2.NypfFTf();
                obj = obj2;
                if (NypfFTf != obj) {
                }
                VqSO4Lt(384, a9wpCYS2, (OeH2scV0n) NypfFTf, AAWjF6fH2, booleanValue2);
                z3 = false;
            }
            a9wpCYS2.VqSO4Lt(z3);
            a9wpCYS2.VqSO4Lt(true);
            xxxBs8 LyrUgTu3 = MediaCodec_X5PRUel.LyrUgTu(bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.rj2oTU), 8.0f);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg7);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH4);
            uTZMx f6rOkeW7 = f5wae.f6rOkeW(new xCKivj(3.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
            int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg8 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW7);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg8);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH5);
            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(bcoboemnl4) | a9wpCYS2.HFMOOd6dn(bcoboemnl9);
            Object NypfFTf10 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf10 == obj) {
                final int i7 = 0;
                final bcOBOeMNL bcoboemnl10 = bcoboemnl4;
                rdgezzxe4 = rdgezzxe;
                rdgezzxe5 = rdgezzxe2;
                NypfFTf10 = new OeH2scV0n() { // from class: jJBuMo
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int Ads_i8 = i7;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (Ads_i8) {
                            case 0:
                                EffectDef_dw.LyrUgTu(bcoboemnl10, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, -1);
                                break;
                            case 1:
                                EffectDef_dw.LyrUgTu(bcoboemnl10, rdgezzxe4, bcoboemnl9, rdgezzxe5, -1, 0);
                                break;
                            case 2:
                                EffectDef_dw.LyrUgTu(bcoboemnl10, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, 1);
                                break;
                            default:
                                EffectDef_dw.LyrUgTu(bcoboemnl10, rdgezzxe4, bcoboemnl9, rdgezzxe5, 1, 0);
                                break;
                        }
                        return rHta768t;
                    }
                };
                bcoboemnl5 = bcoboemnl10;
                a9wpCYS2.IlzY9q(NypfFTf10);
            } else {
                bcoboemnl5 = bcoboemnl4;
                rdgezzxe4 = rdgezzxe;
                rdgezzxe5 = rdgezzxe2;
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi9 = b4nhmkOZi3;
            Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
            a9wpCYS3 = a9wpCYS2;
            K9OlLG("▲", false, (OeH2scV0n) NypfFTf10, a9wpCYS3, 54, 4);
            wf0ukyY f6rOkeW8 = CLSlJ9DB.f6rOkeW(new xCKivj(3.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS3, 6);
            int hashCode6 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg9 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx13);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW8);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, yzolvGg9);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode6))) {
                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS3, hashCode6, b4nhmkOZi9);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi8, hnbcH6);
            boolean z5 = !Ads_z4;
            boolean HFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(bcoboemnl5) | a9wpCYS3.HFMOOd6dn(bcoboemnl9);
            Object NypfFTf11 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf11 == obj) {
                final int Ads_i8 = 1;
                final bcOBOeMNL bcoboemnl11 = bcoboemnl5;
                NypfFTf11 = new OeH2scV0n() { // from class: jJBuMo
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i82 = Ads_i8;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (i82) {
                            case 0:
                                EffectDef_dw.LyrUgTu(bcoboemnl11, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, -1);
                                break;
                            case 1:
                                EffectDef_dw.LyrUgTu(bcoboemnl11, rdgezzxe4, bcoboemnl9, rdgezzxe5, -1, 0);
                                break;
                            case 2:
                                EffectDef_dw.LyrUgTu(bcoboemnl11, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, 1);
                                break;
                            default:
                                EffectDef_dw.LyrUgTu(bcoboemnl11, rdgezzxe4, bcoboemnl9, rdgezzxe5, 1, 0);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS3.IlzY9q(NypfFTf11);
            }
            K9OlLG("◀", z5, (OeH2scV0n) NypfFTf11, a9wpCYS3, 54, 0);
            boolean HFMOOd6dn6 = a9wpCYS3.HFMOOd6dn(bcoboemnl5) | a9wpCYS3.HFMOOd6dn(bcoboemnl9);
            Object NypfFTf12 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf12 == obj) {
                final int UI_i9 = 2;
                final bcOBOeMNL bcoboemnl12 = bcoboemnl5;
                NypfFTf12 = new OeH2scV0n() { // from class: jJBuMo
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i82 = UI_i9;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (i82) {
                            case 0:
                                EffectDef_dw.LyrUgTu(bcoboemnl12, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, -1);
                                break;
                            case 1:
                                EffectDef_dw.LyrUgTu(bcoboemnl12, rdgezzxe4, bcoboemnl9, rdgezzxe5, -1, 0);
                                break;
                            case 2:
                                EffectDef_dw.LyrUgTu(bcoboemnl12, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, 1);
                                break;
                            default:
                                EffectDef_dw.LyrUgTu(bcoboemnl12, rdgezzxe4, bcoboemnl9, rdgezzxe5, 1, 0);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS3.IlzY9q(NypfFTf12);
            }
            K9OlLG("▼", false, (OeH2scV0n) NypfFTf12, a9wpCYS3, 54, 4);
            boolean HFMOOd6dn7 = a9wpCYS3.HFMOOd6dn(bcoboemnl5) | a9wpCYS3.HFMOOd6dn(bcoboemnl9);
            Object NypfFTf13 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf13 == obj) {
                final int i10 = 3;
                final bcOBOeMNL bcoboemnl13 = bcoboemnl5;
                NypfFTf13 = new OeH2scV0n() { // from class: jJBuMo
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i82 = i10;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (i82) {
                            case 0:
                                EffectDef_dw.LyrUgTu(bcoboemnl13, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, -1);
                                break;
                            case 1:
                                EffectDef_dw.LyrUgTu(bcoboemnl13, rdgezzxe4, bcoboemnl9, rdgezzxe5, -1, 0);
                                break;
                            case 2:
                                EffectDef_dw.LyrUgTu(bcoboemnl13, rdgezzxe4, bcoboemnl9, rdgezzxe5, 0, 1);
                                break;
                            default:
                                EffectDef_dw.LyrUgTu(bcoboemnl13, rdgezzxe4, bcoboemnl9, rdgezzxe5, 1, 0);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS3.IlzY9q(NypfFTf13);
            }
            K9OlLG("▶", z5, (OeH2scV0n) NypfFTf13, a9wpCYS3, 54, 0);
            a9wpCYS3.VqSO4Lt(true);
            a9wpCYS3.VqSO4Lt(true);
            a9wpCYS3.VqSO4Lt(true);
            a9wpCYS3.VqSO4Lt(true);
            a9wpCYS3.VqSO4Lt(true);
            xxxbs82 = ag92vGOx13;
            f2 = 240.0f;
        } else {
            a9wpCYS3.VIhQS3();
            f2 = f;
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new xTq7RF(list, set, dlg4i, Ads_z, oeH2scV0n, f2, xxxbs82, i);
        }
    }

    public static PoseTrack_QMgeL5 EdgpIq(float f, Map map) {
        double d;
        double d2;
        float f2;
        float f3;
        double d3;
        double d4;
        map.getClass();
        if (Math.abs(f) <= Float.MAX_VALUE) {
            d = f < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f;
        } else {
            d = 0.0d;
        }
        long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE((long) DeqBrqJkz(map, "seed", TimelineKeyframeEngine.ezDzCv6), 0L, 65535L);
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (DeqBrqJkz(map, "style", TimelineKeyframeEngine.ezDzCv6) + 0.5f), 0, 2);
        float DeqBrqJkz = DeqBrqJkz(map, "amplitude", 1.0f);
        if (DeqBrqJkz < TimelineKeyframeEngine.ezDzCv6) {
            DeqBrqJkz = 0.0f;
        }
        float DeqBrqJkz2 = DeqBrqJkz(map, "frequency", 8.0f);
        if (DeqBrqJkz2 < TimelineKeyframeEngine.ezDzCv6) {
            DeqBrqJkz2 = 0.0f;
        }
        if (Nz1TwXGk == 1) {
            double j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(DeqBrqJkz(map, "stillness", 0.7f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            float DeqBrqJkz3 = DeqBrqJkz(map, "twitchFrequency", 2.0f);
            if (DeqBrqJkz3 < TimelineKeyframeEngine.ezDzCv6) {
                DeqBrqJkz3 = 0.0f;
            }
            if (j8bBm6Bc >= 1.0d || DeqBrqJkz3 == TimelineKeyframeEngine.ezDzCv6) {
                d2 = d;
                f2 = 1.0f;
                f3 = 0.0f;
            } else if (j8bBm6Bc <= 0.0d) {
                d2 = d;
                f3 = 1.0f;
                f2 = 1.0f;
            } else {
                if (Math.abs(f) <= Float.MAX_VALUE) {
                    d3 = 1.0d;
                    d4 = f < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f;
                } else {
                    d3 = 1.0d;
                    d4 = 0.0d;
                }
                f2 = 1.0f;
                d2 = d;
                double DeqBrqJkz4 = ((DeqBrqJkz(map, "phase", TimelineKeyframeEngine.ezDzCv6) * d3) + d4) * DeqBrqJkz3;
                double floor = Math.floor(DeqBrqJkz4);
                double BeCsUfuE2 = ((DeqBrqJkz4 - floor) - (BeCsUfuE(EffectDef_p54LN8d.BeCsUfuE((long) DeqBrqJkz(map, "seed", TimelineKeyframeEngine.ezDzCv6), 0L, 65535L), (long) floor, 96) * j8bBm6Bc)) / (d3 - j8bBm6Bc);
                f3 = (float) ((d3 - CaRhJh1((BeCsUfuE2 - 0.9d) / 0.1d)) * CaRhJh1(BeCsUfuE2 / 0.1d));
            }
        } else {
            d2 = d;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        float f4 = DeqBrqJkz;
        float f5 = f3;
        float f6 = DeqBrqJkz2;
        double d5 = d2;
        float ABtCvv = ABtCvv(d5, map, f6, Nz1TwXGk, BeCsUfuE, f4, f5, "x", 0, 0.2f) * f2;
        float ABtCvv2 = ABtCvv(d5, map, f6, Nz1TwXGk, BeCsUfuE, f4, f5, "y", 1, 0.1f) * f2;
        float DeqBrqJkz5 = DeqBrqJkz(map, "zDist", f2) + ABtCvv(d5, map, f6, Nz1TwXGk, BeCsUfuE, f4, f5, "Ads_z", 2, TimelineKeyframeEngine.ezDzCv6);
        if (DeqBrqJkz5 < 0.001f) {
            DeqBrqJkz5 = 0.001f;
        }
        return new PoseTrack_QMgeL5(ABtCvv, ABtCvv2, DeqBrqJkz5, ABtCvv(d5, map, f6, Nz1TwXGk, BeCsUfuE, f4, f5, "tilt", 3, TimelineKeyframeEngine.ezDzCv6));
    }

    public static final int HFMOOd6dn(bcOBOeMNL bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).intValue();
    }

    public static LwZVNYDJ8 HyZdy(oc864eBag oc864ebag) {
        oc864ebag.getClass();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        float[] fArr = new float[arrayList.size() * 3];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            int i4 = i * 3;
            H2ruV h2ruV = ((bLo1z0) obj).f6rOkeW;
            fArr[i4] = h2ruV.f6rOkeW;
            fArr[i4 + 1] = h2ruV.whjgU;
            fArr[i4 + 2] = h2ruV.ezDzCv6;
            i = i3;
        }
        int[] iArr = oc864ebag.whjgU;
        return new LwZVNYDJ8(fArr, Arrays.copyOf(iArr, iArr.length), oc864ebag.ezDzCv6);
    }

    public static List IexGxNR(String str) {
        String vnhhF08tq;
        str.getClass();
        if (str.startsWith("pin:") && T2AXuk0.BeCsUfuE(str, ":pos", false) && (vnhhF08tq = vnhhF08tq(str)) != null) {
            return oq9Xze3p.w1oFEcp8(w1oFEcp8(vnhhF08tq), UhKhm3qDn(vnhhF08tq));
        }
        return null;
    }

    public static String JDp16(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":front");
    }

    public static final OeH2scV0n Je7HgT(dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dlg4i.getClass();
        Object obj = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj2 = FIgRr.f6rOkeW;
        if (NypfFTf == obj2) {
            NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        Object obj3 = (umLoksz) NypfFTf;
        Object nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
        Object nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW), a9wpCYS);
        boolean ADIKda2 = a9wpCYS.ADIKda(obj3) | a9wpCYS.ADIKda(obj) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == obj2) {
            Object vcrhxp = new UI_vCrHxP(obj3, obj, nxY6Wnl, nxY6Wnl2, 26);
            a9wpCYS.IlzY9q(vcrhxp);
            NypfFTf2 = vcrhxp;
        }
        dLG4I dlg4i2 = (dLG4I) NypfFTf2;
        dlg4i2.getClass();
        JnfqfOBx jnfqfOBx = new JnfqfOBx(2);
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(dlg4i2);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf3 == obj2) {
            NypfFTf3 = new iQi7puyI(dlg4i2, 17);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        sqkxMv2h QsFrG = EffectDef_ts0.QsFrG(jnfqfOBx, (dLG4I) NypfFTf3, a9wpCYS, 0);
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(QsFrG);
        Object NypfFTf4 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf4 == obj2) {
            NypfFTf4 = new puAd90CU(QsFrG, 0);
            a9wpCYS.IlzY9q(NypfFTf4);
        }
        puAd90CU puad90cu = (puAd90CU) NypfFTf4;
        boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(puad90cu);
        Object NypfFTf5 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn4 || NypfFTf5 == obj2) {
            NypfFTf5 = new hm9c1y2(puad90cu, 0);
            a9wpCYS.IlzY9q(NypfFTf5);
        }
        return (OeH2scV0n) NypfFTf5;
    }

    public static final void K9OlLG(String str, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1427117015);
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 = i | 384;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i3 = (a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH) | i;
        }
        int i5 = i3 | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 1171) != 1170)) {
            boolean Ads_z4 = i4 != 0 ? true : z2;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            xxxBs8 xxxbs8 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(xxxbs8, 28.0f), ((Boolean) bcoboemnl.getValue()).booleanValue() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.K9OlLG, kw71SC.whjgU(7.0f));
            if (Ads_z4) {
                a9wpCYS2.rinpGNjq6(-1364863744);
                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl);
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new PoseTrack_tY44sAOx(bcoboemnl, nxY6Wnl, 4);
                    a9wpCYS2.IlzY9q(NypfFTf2);
                }
                xxxbs8 = PoseTrack_xSvDYbMr.f6rOkeW(xxxbs8, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf2);
            } else {
                a9wpCYS2.rinpGNjq6(-1364865839);
            }
            a9wpCYS2.VqSO4Lt(false);
            xxxBs8 l844Z2 = whjgU2.l844Z(xxxbs8);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, !Ads_z4 ? XcKdE5p6S.NypfFTf : ((Boolean) bcoboemnl.getValue()).booleanValue() ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24582, 0, 262122);
            a9wpCYS2 = a9wpCYS2;
            a9wpCYS2.VqSO4Lt(true);
            z3 = Ads_z4;
        } else {
            a9wpCYS2.VIhQS3();
            z3 = z2;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new IaxyP(str, z3, oeH2scV0n, i, i2);
        }
    }

    public static List LjzdkTaiR(String str) {
        str.getClass();
        return oq9Xze3p.w1oFEcp8(w1oFEcp8(str), UhKhm3qDn(str), NypfFTf(str), JDp16(str), vm8bbaTX(str), QsFrG(str));
    }

    public static final void LyrUgTu(bcOBOeMNL bcoboemnl, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl2, DataModel_rDGEZzxE rdgezzxe2, int i, int i2) {
        Set set = (Set) bcoboemnl.getValue();
        if (set.size() != 1) {
            rdgezzxe.ADIKda(wZgCypW(0, i, bcoboemnl2) + rdgezzxe.HFMOOd6dn());
            rdgezzxe2.ADIKda(wZgCypW(1, i2, bcoboemnl2) + rdgezzxe2.HFMOOd6dn());
            return;
        }
        int intValue = ((Number) BVWVeKmIb.vMWSEP5G(set)).intValue();
        int HFMOOd6dn2 = rdgezzxe.HFMOOd6dn();
        if (intValue == 2) {
            i = i2;
        }
        rdgezzxe.ADIKda(wZgCypW(intValue, i, bcoboemnl2) + HFMOOd6dn2);
    }

    public static double M2b6zB(long j, int i, double d) {
        long floor = (long) Math.floor(d);
        double BeCsUfuE = (BeCsUfuE(j, floor, i) * 2.0d) - 1.0d;
        return (CaRhJh1(d - Math.floor(d)) * (((BeCsUfuE(j, floor + 1, i) * 2.0d) - 1.0d) - BeCsUfuE)) + BeCsUfuE;
    }

    public static String NypfFTf(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":pos");
    }

    public static byte[] Nz1TwXGk(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo ezDzCv62 = F2hTx.f6rOkeW(context).ezDzCv6(64, str);
        Signature[] signatureArr = ezDzCv62.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            int i = 0;
            while (true) {
                if (i >= 2) {
                    messageDigest = null;
                    break;
                }
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                } catch (NoSuchAlgorithmException unused) {
                }
                if (messageDigest != null) {
                    break;
                }
                i++;
            }
            if (messageDigest != null) {
                return messageDigest.digest(ezDzCv62.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static final void O6GpiiET(final String str, final boolean Ads_z, final boolean z2, final boolean z3, final OeH2scV0n oeH2scV0n, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        int i3;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1349539140);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 1048576 : 524288;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            FillElement fillElement = K1RHrz.ezDzCv6;
            long j = FLGa5.whjgU;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(fillElement, j, tkgrjv);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS2);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf;
            boolean z5 = (57344 & i2) == 16384;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (z5 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new GLRender_yfKa3Cq9(18, oeH2scV0n);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            xxxBs8 UgSSdblux2 = androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(whjgU2, fz3a4Var, null, false, null, (OeH2scV0n) NypfFTf2, 28);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int i4 = i2 & 14;
            int i5 = i2;
            int i6 = i5 & 458752;
            boolean z6 = ((i2 & 7168) == 2048) | (i4 == 4) | (i6 == 131072);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (z6 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new UI_FQuNk(str, dlg4i, z3, 3);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf3;
            boolean z7 = (i4 == 4) | (i6 == 131072);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (z7 || NypfFTf4 == ss1Var) {
                i3 = 1;
                NypfFTf4 = new UI_zqwWz(dlg4i, str, i3);
                a9wpCYS2.IlzY9q(NypfFTf4);
            } else {
                i3 = 1;
            }
            androidx.compose.ui.viewinterop.MediaCodec_X5PRUel.f6rOkeW(dlg4i2, fillElement, (dLG4I) NypfFTf4, a9wpCYS, 48, 0);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.ETXmI;
            BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(K1RHrz.UgSSdblux(bJ6if9D7.f6rOkeW(ag92vGOx1, djrprtrj), 1.0f), 10.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            xxxBs8 kYyJL6z = kYyJL6z(ag92vGOx1, kw71SC.whjgU(16.0f));
            long j2 = XcKdE5p6S.UhKhm3qDn;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j2, tkgrjv), 10.0f, 5.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
            PoseTrack_kDhNd.f6rOkeW(z2 ? EffectDef_ahYTF0COw.IexGxNR() : EffectDef_lr.YjE2wtb2(), null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), XcKdE5p6S.LjzdkTaiR, a9wpCYS, 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 5.0f));
            long j3 = XcKdE5p6S.IexGxNR;
            PoseTrack_SOH0xex.whjgU("Pre-export", null, j3, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(333496670);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
                PoseTrack_SOH0xex.whjgU("(Ads_no audio)", null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                Ads_z4 = false;
            } else {
                Ads_z4 = false;
                a9wpCYS2.rinpGNjq6(319712024);
            }
            a9wpCYS2.VqSO4Lt(Ads_z4);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z(ag92vGOx1, kw71SC.whjgU(16.0f)), j2, tkgrjv);
            boolean z8 = (i5 & 3670016) == 1048576;
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (z8 || NypfFTf5 == ss1Var) {
                NypfFTf5 = new GLRender_yfKa3Cq9(21, oeH2scV0n2);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            xxxBs8 LyrUgTu3 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, null, (OeH2scV0n) NypfFTf5, 15), 7.0f);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg5);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH4);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_vg0.wDcZsq(), "Close pre-export", K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j3, a9wpCYS2, 3504, 0);
            x81uH1X.qLct9R1Ik(a9wpCYS2, true, true, true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: EDCWiMt
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    EffectDef_dw.O6GpiiET(str, Ads_z, z2, z3, oeH2scV0n, dlg4i, oeH2scV0n2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x02e8, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r58.NypfFTf(), java.lang.Integer.valueOf(r4)) == false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, final String str, PKZt48 pKZt48, long j, long j2, long j3, float f, float f2, float f3, long j4, boolean Ads_z, boolean z2, float f4, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z3;
        int i18;
        int i19;
        int i20;
        PoseTrack_A9wpCYS a9wpCYS2;
        PKZt48 pKZt482;
        final long j5;
        final long j6;
        final float f5;
        final float f6;
        final float UI_f7;
        final long j7;
        final boolean Ads_z4;
        final float f8;
        final boolean z5;
        final long j8;
        d1j8kzvbl v1apS2;
        PKZt48 pKZt483;
        int DataModel_i21;
        long j9;
        int i22;
        long j10;
        int i23;
        int i24;
        boolean z6;
        float Ads_f9;
        long j11;
        long j12;
        long j13;
        float f10;
        boolean z7;
        String str2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-452045118);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH;
        }
        int i25 = i3 & 8;
        if (i25 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(pKZt48) ? 2048 : 1024;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= a9wpCYS.UgSSdblux(j) ? 16384 : 8192;
            }
            i6 = i3 & 32;
            if (i6 == 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                i4 |= a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
            }
            i7 = i3 & 64;
            if (i7 == 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i4 |= a9wpCYS.UgSSdblux(j3) ? 1048576 : 524288;
            }
            Ads_i8 = i3 & Token.CATCH;
            if (Ads_i8 == 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i4 |= a9wpCYS.ul9uLJUM(f) ? 8388608 : 4194304;
            }
            UI_i9 = i3 & 256;
            if (UI_i9 == 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                i10 = UI_i9;
                i4 |= a9wpCYS.ul9uLJUM(f2) ? 67108864 : 33554432;
                i11 = i3 & 512;
                if (i11 != 0) {
                    i4 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    i12 = i11;
                    i4 |= a9wpCYS.ul9uLJUM(f3) ? 536870912 : 268435456;
                    i13 = i3 & 1024;
                    if (i13 == 0) {
                        i14 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        i14 = i2 | (a9wpCYS.UgSSdblux(j4) ? 4 : 2);
                    } else {
                        i14 = i2;
                    }
                    i15 = i3 & 2048;
                    if (i15 == 0) {
                        i14 |= 48;
                        i16 = i15;
                    } else if ((i2 & 48) == 0) {
                        i16 = i15;
                        i14 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
                    } else {
                        i16 = i15;
                    }
                    int i26 = i14;
                    i17 = i3 & 4096;
                    if (i17 == 0) {
                        i18 = i26 | 384;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        i18 = i26 | (a9wpCYS.pCMOplmOO(z3) ? 256 : Token.CATCH);
                    }
                    i19 = i3 & 8192;
                    if (i19 == 0) {
                        i20 = i18 | 3072;
                    } else {
                        int i27 = i18;
                        if ((i2 & 3072) == 0) {
                            i20 = i27 | (a9wpCYS.ul9uLJUM(f4) ? 2048 : 1024);
                        } else {
                            i20 = i27;
                        }
                    }
                    if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 306783379) == 306783378 || (i20 & 1171) != 1170)) {
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.VIhQS3();
                        pKZt482 = pKZt48;
                        j5 = j;
                        j6 = j3;
                        f5 = f;
                        f6 = f2;
                        UI_f7 = f3;
                        j7 = j4;
                        Ads_z4 = Ads_z;
                        f8 = f4;
                        z5 = z3;
                        j8 = j2;
                    } else {
                        PKZt48 pKZt484 = i25 != 0 ? null : pKZt48;
                        if (i5 != 0) {
                            pKZt483 = pKZt484;
                            DataModel_i21 = i19;
                            j9 = XcKdE5p6S.j8bBm6Bc;
                        } else {
                            pKZt483 = pKZt484;
                            DataModel_i21 = i19;
                            j9 = j;
                        }
                        if (i6 != 0) {
                            i22 = i7;
                            j10 = XcKdE5p6S.Nz1TwXGk;
                        } else {
                            i22 = i7;
                            j10 = j2;
                        }
                        long resolveContrastComposeColor = i22 != 0 ? ThemeColorManager.resolveContrastComposeColor(j9) : ThemeColorManager.ensureButtonContrastComposeColor(j9, j3);
                        float f11 = Ads_i8 != 0 ? 50.0f : f;
                        float f12 = i10 != 0 ? 6.0f : f2;
                        float f13 = i12 != 0 ? 16.0f : f3;
                        long kYyJL6z = i13 != 0 ? EffectDef_swMCD5Wa.kYyJL6z(15) : j4;
                        boolean z8 = i16 != 0 ? true : Ads_z;
                        if (i17 != 0) {
                            z3 = true;
                        }
                        float f14 = DataModel_i21 != 0 ? 16.0f : f4;
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        ss1 ss1Var = FIgRr.f6rOkeW;
                        if (NypfFTf == ss1Var) {
                            NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
                        }
                        fz3a4 fz3a4Var = (fz3a4) NypfFTf;
                        Object NypfFTf2 = a9wpCYS.NypfFTf();
                        if (NypfFTf2 == ss1Var) {
                            NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
                        Object NypfFTf3 = a9wpCYS.NypfFTf();
                        if (NypfFTf3 == ss1Var) {
                            i23 = i20;
                            NypfFTf3 = new ncPadv(fz3a4Var, bcoboemnl, null, 1);
                            a9wpCYS.IlzY9q(NypfFTf3);
                        } else {
                            i23 = i20;
                        }
                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf3, fz3a4Var);
                        float f15 = ((Boolean) bcoboemnl.getValue()).booleanValue() ? f12 : TimelineKeyframeEngine.ezDzCv6;
                        xxxBs8 kYyJL6z2 = kYyJL6z(K1RHrz.pCMOplmOO(xxxbs8, f11 + f12), kw71SC.whjgU(f13));
                        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
                        boolean z9 = z3;
                        xxxBs8 UgSSdblux2 = androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z2, j10, tkgrjv), fz3a4Var, null, z9, null, oeH2scV0n, 24);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.ETXmI, false);
                        long j14 = j9;
                        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS.w1oFEcp8) {
                            i24 = i4;
                        } else {
                            i24 = i4;
                        }
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        float f16 = f11;
                        long j15 = j10;
                        xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z(MediaCodec_X5PRUel.ETXmI(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), f11), TimelineKeyframeEngine.ezDzCv6, f15, 1), kw71SC.whjgU(f13)), j14, tkgrjv), f14, TimelineKeyframeEngine.ezDzCv6, 2);
                        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                        int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
                        wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
                        int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
                        if (pKZt483 != null) {
                            a9wpCYS.rinpGNjq6(-1517554871);
                            int i28 = i24 >> 9;
                            PKZt48 pKZt485 = pKZt483;
                            PoseTrack_kDhNd.f6rOkeW(pKZt485, null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), resolveContrastComposeColor, a9wpCYS, (i28 & 7168) | (i28 & 14) | 432, 0);
                            pKZt482 = pKZt485;
                            z6 = false;
                        } else {
                            pKZt482 = pKZt483;
                            z6 = false;
                            a9wpCYS.rinpGNjq6(-1520298960);
                        }
                        a9wpCYS.VqSO4Lt(z6);
                        if (str != null) {
                            a9wpCYS.rinpGNjq6(-1517251877);
                            if (pKZt482 != null) {
                                a9wpCYS.rinpGNjq6(-48942791);
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                            } else {
                                a9wpCYS.rinpGNjq6(-1520298960);
                            }
                            a9wpCYS.VqSO4Lt(z6);
                            if (z8) {
                                String upperCase = str.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                str2 = upperCase;
                            } else {
                                str2 = str;
                            }
                            j11 = j14;
                            j12 = resolveContrastComposeColor;
                            j13 = kYyJL6z;
                            f10 = f16;
                            Ads_f9 = f14;
                            PoseTrack_SOH0xex.whjgU(str2, null, j12, j13, null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, ((i24 >> 12) & 896) | 1572864 | (57344 & (i23 << 12)), 28032, 233386);
                            a9wpCYS2 = a9wpCYS;
                            a9wpCYS2.VqSO4Lt(z6);
                            z7 = true;
                        } else {
                            a9wpCYS2 = a9wpCYS;
                            Ads_f9 = f14;
                            j11 = j14;
                            j12 = resolveContrastComposeColor;
                            j13 = kYyJL6z;
                            f10 = f16;
                            z7 = true;
                            a9wpCYS2.rinpGNjq6(-1520298960);
                            a9wpCYS2.VqSO4Lt(z6);
                        }
                        x81uH1X.qLct9R1Ik(a9wpCYS2, z7, z7, z7);
                        f5 = f10;
                        j7 = j13;
                        UI_f7 = f13;
                        Ads_z4 = z8;
                        z5 = z9;
                        f6 = f12;
                        f8 = Ads_f9;
                        j6 = j12;
                        j5 = j11;
                        j8 = j15;
                    }
                    v1apS2 = a9wpCYS2.v1apS();
                    if (v1apS2 == null) {
                        final PKZt48 pKZt486 = pKZt482;
                        v1apS2.ul9uLJUM = new HZG6iE9() { // from class: dR3FXtZx
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                                EffectDef_dw.QVd7WzeM(OeH2scV0n.this, xxxbs8, str, pKZt486, j5, j8, j6, f5, f6, UI_f7, j7, Ads_z4, z5, f8, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i3);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                i12 = i11;
                i13 = i3 & 1024;
                if (i13 == 0) {
                }
                i15 = i3 & 2048;
                if (i15 == 0) {
                }
                int i262 = i14;
                i17 = i3 & 4096;
                if (i17 == 0) {
                }
                i19 = i3 & 8192;
                if (i19 == 0) {
                }
                if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 306783379) == 306783378 || (i20 & 1171) != 1170)) {
                }
                v1apS2 = a9wpCYS2.v1apS();
                if (v1apS2 == null) {
                }
            }
            i10 = UI_i9;
            i11 = i3 & 512;
            if (i11 != 0) {
            }
            i12 = i11;
            i13 = i3 & 1024;
            if (i13 == 0) {
            }
            i15 = i3 & 2048;
            if (i15 == 0) {
            }
            int i2622 = i14;
            i17 = i3 & 4096;
            if (i17 == 0) {
            }
            i19 = i3 & 8192;
            if (i19 == 0) {
            }
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 306783379) == 306783378 || (i20 & 1171) != 1170)) {
            }
            v1apS2 = a9wpCYS2.v1apS();
            if (v1apS2 == null) {
            }
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        Ads_i8 = i3 & Token.CATCH;
        if (Ads_i8 == 0) {
        }
        UI_i9 = i3 & 256;
        if (UI_i9 == 0) {
        }
        i10 = UI_i9;
        i11 = i3 & 512;
        if (i11 != 0) {
        }
        i12 = i11;
        i13 = i3 & 1024;
        if (i13 == 0) {
        }
        i15 = i3 & 2048;
        if (i15 == 0) {
        }
        int i26222 = i14;
        i17 = i3 & 4096;
        if (i17 == 0) {
        }
        i19 = i3 & 8192;
        if (i19 == 0) {
        }
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 306783379) == 306783378 || (i20 & 1171) != 1170)) {
        }
        v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static String QsFrG(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":scale");
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x02a2, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r13.NypfFTf(), java.lang.Integer.valueOf(r7)) == false) goto L113;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(String str, List list, final Object obj, final dLG4I dlg4i, final long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        Object obj2;
        byte Ads_b;
        int i2;
        ArrayList arrayList;
        bcOBOeMNL bcoboemnl;
        Throwable th;
        ArrayList arrayList2;
        Object katj5s;
        int i3;
        long j3;
        Object obj3;
        final ArrayList arrayList3;
        int i4;
        int i5;
        dLG4I dlg4i2;
        Ag92vGOx1 ag92vGOx1;
        bcOBOeMNL bcoboemnl2;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        str.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(2039532851);
        int i6 = (i & 6) == 0 ? (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= a9wpCYS2.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= a9wpCYS2.ADIKda(obj) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i6 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= a9wpCYS2.UgSSdblux(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i6 |= a9wpCYS2.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
        }
        char c = 2;
        if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 74899) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i7 = i6 & 14;
            boolean z3 = i7 == 4;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (z3 || NypfFTf == obj4) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(0);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf;
            List list2 = Jt291r.f6rOkeW;
            int Ads_i8 = i6;
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it = list2.iterator();
            while (true) {
                Iterator it2 = it;
                if (!it.hasNext()) {
                    break;
                }
                rWPTY rwpty = (rWPTY) it2.next();
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8("hue", "saturation", "lightness");
                clnTCv2M clntcv2m2 = clntcv2m;
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                Iterator it3 = w1oFEcp8.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(pCMOplmOO(str, rwpty.f6rOkeW((String) it3.next()), list));
                }
                arrayList4.add(arrayList5);
                it = it2;
                clntcv2m = clntcv2m2;
            }
            clnTCv2M clntcv2m3 = clntcv2m;
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
            int size = arrayList4.size();
            int UI_i9 = 0;
            while (UI_i9 < size) {
                Object obj5 = arrayList4.get(UI_i9);
                int i10 = UI_i9 + 1;
                int i11 = size;
                List list3 = (List) obj5;
                bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(Float.valueOf(((DzgBfVgY) it4.next()).ETXmI(j)));
                }
                arrayList6.add(arrayList7);
                UI_i9 = i10;
                size = i11;
                bcoboemnl3 = bcoboemnl4;
            }
            bcOBOeMNL bcoboemnl5 = bcoboemnl3;
            List w1oFEcp82 = oq9Xze3p.w1oFEcp8("hue", "saturation", "lightness");
            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(w1oFEcp82, 10));
            Iterator it5 = w1oFEcp82.iterator();
            while (it5.hasNext()) {
                arrayList8.add(pCMOplmOO(str, (String) it5.next(), list));
            }
            boolean Ads_z4 = i7 == 4;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (Ads_z4 || NypfFTf2 == obj4) {
                if (!arrayList8.isEmpty()) {
                    int size2 = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj6 = arrayList8.get(i12);
                        i12++;
                        if (((DzgBfVgY) obj6).ETXmI(j) != 0) {
                            Ads_z = true;
                            break;
                        }
                    }
                }
                Ads_z = false;
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf2;
            Object obj7 = obj;
            boolean ADIKda2 = a9wpCYS2.ADIKda(arrayList4) | a9wpCYS2.ADIKda(obj7) | a9wpCYS2.HFMOOd6dn(bcoboemnl5);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            Skjdi skjdi = null;
            if (ADIKda2 || NypfFTf3 == obj4) {
                obj2 = obj4;
                Ads_b = 0;
                i2 = Ads_i8;
                Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(arrayList4, obj7, bcoboemnl5, skjdi, 18, false);
                arrayList = arrayList4;
                obj7 = obj7;
                bcoboemnl = bcoboemnl5;
                th = null;
                a9wpCYS2.IlzY9q(ryQn1YFc);
                NypfFTf3 = ryQn1YFc;
            } else {
                arrayList = arrayList4;
                bcoboemnl = bcoboemnl5;
                obj2 = obj4;
                th = null;
                Ads_b = 0;
                i2 = Ads_i8;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf3, obj7);
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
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
            ArrayList arrayList9 = arrayList8;
            if (a9wpCYS2.w1oFEcp8) {
                arrayList2 = arrayList6;
            } else {
                arrayList2 = arrayList6;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 6);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            a9wpCYS2.rinpGNjq6(-1037056124);
            Iterator it6 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(1, "Hue / Saturation"), new DataModel_yluye(2, "Hue / Lightness")).iterator();
            while (it6.hasNext()) {
                DataModel_yluye yluyeVar = (DataModel_yluye) it6.next();
                final int intValue = ((Number) yluyeVar.ADIKda).intValue();
                String str2 = (String) yluyeVar.AAWjF6fH;
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                uTZMx f6rOkeW4 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 48);
                int i13 = i2;
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, layoutWeightElement);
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
                clnTCv2M clntcv2m4 = clntcv2m3;
                String hI510bb = clntcv2m4.hI510bb(str2);
                DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                ArrayList arrayList10 = arrayList9;
                ArrayList arrayList11 = arrayList2;
                PoseTrack_SOH0xex.whjgU(hI510bb, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                int HFMOOd6dn2 = HFMOOd6dn(bcoboemnl);
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf4 == obj2) {
                    NypfFTf4 = new vQg7V(bcoboemnl, 29);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                dLG4I dlg4i3 = (dLG4I) NypfFTf4;
                Iterator it7 = it6;
                boolean ADIKda3 = ((i13 & 57344) == 16384) | a9wpCYS.ADIKda(arrayList) | a9wpCYS.l844Z(intValue) | a9wpCYS.ADIKda(obj) | ((i13 & 7168) == 2048);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf5 == obj2) {
                    arrayList3 = arrayList;
                    i4 = i13;
                    i5 = HFMOOd6dn2;
                    dlg4i2 = dlg4i3;
                    ag92vGOx1 = ag92vGOx13;
                    bcoboemnl2 = bcoboemnl;
                    z2 = true;
                    obj3 = new GDlMcAC() { // from class: l2qnetb
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj8, Object obj9, Object obj10) {
                            int intValue2 = ((Integer) obj8).intValue();
                            int intValue3 = ((Integer) obj9).intValue();
                            int intValue4 = ((Integer) obj10).intValue();
                            List list4 = (List) arrayList3.get(intValue2);
                            DzgBfVgY dzgBfVgY = (DzgBfVgY) list4.get(0);
                            long j4 = j;
                            if (dzgBfVgY.ETXmI(j4) != intValue3) {
                                ((DzgBfVgY) list4.get(0)).f6rOkeW(intValue3, j4);
                            }
                            int i14 = intValue;
                            if (((DzgBfVgY) list4.get(i14)).ETXmI(j4) != intValue4) {
                                ((DzgBfVgY) list4.get(i14)).f6rOkeW(intValue4, j4);
                            }
                            if (!EffectDef_kpF3wsvz.efpUr(obj, ((DzgBfVgY) list4.get(i14)).getKey())) {
                                dlg4i.invoke(((DzgBfVgY) list4.get(i14)).getKey());
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS.IlzY9q(obj3);
                } else {
                    obj3 = NypfFTf5;
                    bcoboemnl2 = bcoboemnl;
                    arrayList3 = arrayList;
                    i4 = i13;
                    i5 = HFMOOd6dn2;
                    dlg4i2 = dlg4i3;
                    ag92vGOx1 = ag92vGOx13;
                    z2 = true;
                }
                ADIKda(arrayList11, i5, intValue, dlg4i2, (GDlMcAC) obj3, a9wpCYS, 0);
                a9wpCYS.VqSO4Lt(z2);
                ag92vGOx13 = ag92vGOx1;
                clntcv2m3 = clntcv2m4;
                arrayList = arrayList3;
                bcoboemnl = bcoboemnl2;
                it6 = it7;
                i2 = i4;
                arrayList9 = arrayList10;
                arrayList2 = arrayList11;
                c = 2;
                a9wpCYS2 = a9wpCYS;
            }
            bcOBOeMNL bcoboemnl7 = bcoboemnl;
            int i14 = i2;
            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
            ArrayList arrayList12 = arrayList9;
            clnTCv2M clntcv2m5 = clntcv2m3;
            Ag92vGOx1 ag92vGOx14 = ag92vGOx13;
            boolean z5 = false;
            boolean z6 = true;
            ArrayList arrayList13 = arrayList;
            a9wpCYS3.VqSO4Lt(false);
            a9wpCYS3.VqSO4Lt(true);
            xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
            wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.l844Z, rn7KVJ, a9wpCYS3, 6);
            int hashCode4 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux4);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR53);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg5);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS3, hashCode4, b4nhmkOZi6);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH4);
            a9wpCYS3.rinpGNjq6(727206015);
            int i15 = 0;
            for (Object obj8 : Jt291r.f6rOkeW) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw th;
                }
                rWPTY rwpty2 = (rWPTY) obj8;
                String hI510bb2 = clntcv2m5.hI510bb(rwpty2.whjgU);
                xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx14, 30.0f);
                boolean HFMOOd6dn4 = a9wpCYS3.HFMOOd6dn(hI510bb2);
                Object NypfFTf6 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf6 == obj2) {
                    NypfFTf6 = new kBLQA7O(hI510bb2, 11);
                    a9wpCYS3.IlzY9q(NypfFTf6);
                }
                xxxBs8 f6rOkeW6 = PoseTrack_JJERC.f6rOkeW(wZgCypW2, z5, (dLG4I) NypfFTf6);
                float f = i15 == HFMOOd6dn(bcoboemnl7) ? 2.0f : TimelineKeyframeEngine.ezDzCv6;
                if (i15 == ((Number) bcoboemnl7.getValue()).intValue()) {
                    DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                    j3 = XcKdE5p6S.LjzdkTaiR;
                } else {
                    int i17 = FLGa5.LyrUgTu;
                    j3 = FLGa5.ETXmI;
                }
                tjvwl tjvwlVar = kw71SC.f6rOkeW;
                xxxBs8 K9OlLG2 = EffectDef_rFNUJbAal.K9OlLG(f6rOkeW6, f, j3, tjvwlVar);
                boolean HFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(bcoboemnl7) | a9wpCYS3.l844Z(i15);
                Object NypfFTf7 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf7 == obj2) {
                    NypfFTf7 = new EA1WO7(i15, 2, bcoboemnl7);
                    a9wpCYS3.IlzY9q(NypfFTf7);
                }
                xxxBs8 HFMOOd6dn6 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG2, false, null, null, (OeH2scV0n) NypfFTf7, 15);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z5);
                ArrayList arrayList14 = arrayList13;
                int hashCode5 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                SLvc5Mh yzolvGg6 = a9wpCYS3.yzolvGg();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, HFMOOd6dn6);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                a9wpCYS3.WfEYtijf();
                if (a9wpCYS3.w1oFEcp8) {
                    a9wpCYS3.ETXmI(kJ6awnFR54);
                } else {
                    a9wpCYS3.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg6);
                PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode5))) {
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS3, hashCode5, b4nhmkOZi7);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH5);
                xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx14, 18.0f);
                int i18 = FLGa5.LyrUgTu;
                wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(wZgCypW3, Model3D_ts1.u7AVZt5(rwpty2.ezDzCv6, 1.0f), tjvwlVar), a9wpCYS3, 0);
                z6 = true;
                a9wpCYS3.VqSO4Lt(true);
                z5 = false;
                arrayList13 = arrayList14;
                i15 = i16;
            }
            ArrayList arrayList15 = arrayList13;
            a9wpCYS3.VqSO4Lt(z5);
            a9wpCYS3.VqSO4Lt(z6);
            xxxBs8 UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
            wf0ukyY f6rOkeW7 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS3, 48);
            int hashCode6 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg7 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux5);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR55 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR55);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW7);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg7);
            PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode6))) {
                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS3, hashCode6, b4nhmkOZi8);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH6);
            String hI510bb3 = clntcv2m5.hI510bb(((rWPTY) Jt291r.f6rOkeW.get(HFMOOd6dn(bcoboemnl7))).whjgU);
            DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
            Object obj9 = obj2;
            Ag92vGOx1 ag92vGOx15 = ag92vGOx14;
            int i19 = i14;
            PoseTrack_SOH0xex.whjgU(hI510bb3, new LayoutWeightElement(1.0f, true), XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
            boolean ADIKda4 = a9wpCYS4.ADIKda(arrayList15) | a9wpCYS4.HFMOOd6dn(bcoboemnl7);
            int i20 = i19 & 57344;
            boolean z7 = ADIKda4 | (i20 == 16384);
            Object NypfFTf8 = a9wpCYS4.NypfFTf();
            Object obj10 = obj9;
            if (z7 || NypfFTf8 == obj10) {
                FtJvpu ftJvpu = new FtJvpu(arrayList15, bcoboemnl7, j, 5);
                a9wpCYS4.IlzY9q(ftJvpu);
                NypfFTf8 = ftJvpu;
            }
            clnTCv2M clntcv2m6 = clntcv2m5;
            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf8, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1238112060, new VCIQp(24, clntcv2m5), a9wpCYS4), a9wpCYS4, 805306368, 510);
            int DataModel_i21 = 1;
            a9wpCYS4.VqSO4Lt(true);
            a9wpCYS4.rinpGNjq6(-882934537);
            Iterator it8 = ((Iterable) arrayList15.get(((Number) bcoboemnl7.getValue()).intValue())).iterator();
            while (it8.hasNext()) {
                DzgBfVgY dzgBfVgY = (DzgBfVgY) it8.next();
                int i22 = DataModel_i21;
                Object obj11 = obj10;
                Iterator it9 = it8;
                int i23 = i20;
                clnTCv2M clntcv2m7 = clntcv2m6;
                EffectDef_rFNUJbAal.ul9uLJUM(Timeline_xc1.LjzdkTaiR(dzgBfVgY), obj, dlg4i, j, j2, null, 0, null, a9wpCYS4, (i19 >> 3) & 65520, 224);
                float ETXmI2 = dzgBfVgY.ETXmI(j);
                PZx69Wt pZx69Wt = new PZx69Wt(dzgBfVgY.rGxYDgGQl().ADIKda, dzgBfVgY.rGxYDgGQl().AAWjF6fH);
                Ag92vGOx1 ag92vGOx16 = ag92vGOx15;
                xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx16, 1.0f), 30.0f);
                boolean ADIKda5 = a9wpCYS4.ADIKda(dzgBfVgY);
                Object NypfFTf9 = a9wpCYS4.NypfFTf();
                if (ADIKda5 || NypfFTf9 == obj11) {
                    NypfFTf9 = new dAeVR5T(dzgBfVgY, i22);
                    a9wpCYS4.IlzY9q(NypfFTf9);
                }
                xxxBs8 f6rOkeW8 = PoseTrack_JJERC.f6rOkeW(pCMOplmOO2, false, (dLG4I) NypfFTf9);
                int i24 = i19;
                boolean ADIKda6 = a9wpCYS4.ADIKda(obj) | a9wpCYS4.ADIKda(dzgBfVgY) | ((i24 & 7168) == 2048) | (i23 == 16384);
                Object NypfFTf10 = a9wpCYS4.NypfFTf();
                if (ADIKda6 || NypfFTf10 == obj11) {
                    i3 = i23;
                    i19 = i24;
                    katj5s = new kaTj5s(obj, dzgBfVgY, dlg4i, j, 1);
                    a9wpCYS4.IlzY9q(katj5s);
                } else {
                    katj5s = NypfFTf10;
                    i19 = i24;
                    i3 = i23;
                }
                PoseTrack_jBGSIfX.f6rOkeW(ETXmI2, (dLG4I) katj5s, f6rOkeW8, false, pZx69Wt, 0, null, null, null, a9wpCYS, 0, 488);
                i20 = i3;
                a9wpCYS4 = a9wpCYS;
                ag92vGOx15 = ag92vGOx16;
                it8 = it9;
                clntcv2m6 = clntcv2m7;
                DataModel_i21 = 1;
                obj10 = obj11;
            }
            Object obj12 = obj10;
            Ag92vGOx1 ag92vGOx17 = ag92vGOx15;
            a9wpCYS4.VqSO4Lt(false);
            String concat = clntcv2m6.hI510bb("Master").concat(((Boolean) bcoboemnl6.getValue()).booleanValue() ? " ▴" : " ▾");
            DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
            long j4 = XcKdE5p6S.nxY6Wnl;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
            xxxBs8 UgSSdblux6 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
            boolean HFMOOd6dn7 = a9wpCYS4.HFMOOd6dn(bcoboemnl6);
            Object NypfFTf11 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf11 == obj12) {
                NypfFTf11 = new c6RPsOJ(bcoboemnl6, 26);
                a9wpCYS4.IlzY9q(NypfFTf11);
            }
            PoseTrack_SOH0xex.whjgU(concat, MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux6, false, null, null, (OeH2scV0n) NypfFTf11, 15), TimelineKeyframeEngine.ezDzCv6, 8.0f, 1), j4, kYyJL6z, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            if (((Boolean) bcoboemnl6.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-882909848);
                EffectDef_rFNUJbAal.ul9uLJUM(arrayList12, obj, dlg4i, j, j2, null, 0, null, a9wpCYS2, (i19 >> 3) & 65520, 224);
            } else {
                a9wpCYS2.rinpGNjq6(-1605937211);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new uCAxH(str, list, obj, dlg4i, j, j2, i, 0);
        }
    }

    public static String UhKhm3qDn(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":pos.y");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
    
        if (r28.HFMOOd6dn(r5) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b2, code lost:
    
        if (r28.ul9uLJUM(r7) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00cf, code lost:
    
        if (r28.HFMOOd6dn(r12) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f7, code lost:
    
        if (r28.HFMOOd6dn(r14) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0113, code lost:
    
        if (r28.HFMOOd6dn(r9) == false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SYuLGLV8 VIhQS3(final Model3D_eCfmV ecfmv, lxAbHO9 lxabho9, final AQxJ86p36 aQxJ86p36, Rm7UYhg rm7UYhg, float f, Float f2, final Map map, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Rm7UYhg rm7UYhg2;
        boolean Ads_z;
        float f3;
        boolean z2;
        Float f4;
        boolean z3;
        dLG4I dlg4i3;
        boolean Ads_z4;
        dLG4I dlg4i4;
        boolean z5;
        boolean z6;
        Object obj;
        final SYuLGLV8 sYuLGLV8;
        lxabho9.getClass();
        rm7UYhg.getClass();
        dlg4i2.getClass();
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        umLoksz umloksz = (umLoksz) NypfFTf;
        final float f6rOkeW2 = ((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).f6rOkeW();
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(ecfmv.VqSO4Lt) | ((((i & Token.DOT) ^ 48) > 32 && a9wpCYS.HFMOOd6dn(lxabho9)) || (i & 48) == 32);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
            NypfFTf2 = new SYuLGLV8(umloksz, lxabho9);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        SYuLGLV8 sYuLGLV82 = (SYuLGLV8) NypfFTf2;
        boolean ADIKda2 = a9wpCYS.ADIKda(sYuLGLV82);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf3 == ss1Var) {
            NypfFTf3 = new Graphics_EvuP78JL3(13, sYuLGLV82);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(sYuLGLV82, (dLG4I) NypfFTf3, a9wpCYS);
        boolean ADIKda3 = a9wpCYS.ADIKda(sYuLGLV82) | a9wpCYS.ADIKda(ecfmv) | a9wpCYS.ADIKda(aQxJ86p36);
        if (((i & 7168) ^ 3072) > 2048) {
            rm7UYhg2 = rm7UYhg;
        } else {
            rm7UYhg2 = rm7UYhg;
        }
        if ((i & 3072) != 2048) {
            Ads_z = false;
            boolean z7 = ADIKda3 | Ads_z;
            if (((57344 & i) ^ 24576) <= 16384) {
                f3 = f;
            } else {
                f3 = f;
            }
            if ((i & 24576) != 16384) {
                z2 = false;
                boolean z8 = z7 | z2;
                if (((458752 & i) ^ 196608) > 131072) {
                    f4 = f2;
                } else {
                    f4 = f2;
                }
                if ((196608 & i) != 131072) {
                    z3 = false;
                    boolean ADIKda4 = z8 | z3 | a9wpCYS.ADIKda(map) | a9wpCYS.ul9uLJUM(f6rOkeW2);
                    if (((29360128 & i) ^ 12582912) <= 8388608) {
                        dlg4i3 = dlg4i;
                    } else {
                        dlg4i3 = dlg4i;
                    }
                    if ((12582912 & i) != 8388608) {
                        Ads_z4 = false;
                        boolean z9 = ADIKda4 | Ads_z4;
                        if (((234881024 & i) ^ 100663296) > 67108864) {
                            dlg4i4 = dlg4i2;
                        } else {
                            dlg4i4 = dlg4i2;
                        }
                        if ((i & 100663296) != 67108864) {
                            z5 = false;
                            z6 = z9 | z5;
                            Object NypfFTf4 = a9wpCYS.NypfFTf();
                            if (!z6 || NypfFTf4 == ss1Var) {
                                final Rm7UYhg rm7UYhg3 = rm7UYhg2;
                                sYuLGLV8 = sYuLGLV82;
                                final float f5 = f3;
                                final dLG4I dlg4i5 = dlg4i4;
                                final Float f6 = f4;
                                final dLG4I dlg4i6 = dlg4i3;
                                obj = new OeH2scV0n() { // from class: r3Kqc8kx5
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                                        sYuLGLV83.ezDzCv6 = ecfmv;
                                        sYuLGLV83.ul9uLJUM = aQxJ86p36;
                                        Rm7UYhg rm7UYhg4 = rm7UYhg3;
                                        rm7UYhg4.getClass();
                                        sYuLGLV83.l844Z = rm7UYhg4;
                                        sYuLGLV83.UgSSdblux = f5;
                                        sYuLGLV83.HFMOOd6dn = f6;
                                        sYuLGLV83.pCMOplmOO = map;
                                        sYuLGLV83.ADIKda = f6rOkeW2;
                                        sYuLGLV83.AAWjF6fH = dlg4i6;
                                        dLG4I dlg4i7 = dlg4i5;
                                        dlg4i7.getClass();
                                        sYuLGLV83.QVd7WzeM = dlg4i7;
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                a9wpCYS.IlzY9q(obj);
                            } else {
                                obj = NypfFTf4;
                                sYuLGLV8 = sYuLGLV82;
                            }
                            EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
                            return sYuLGLV8;
                        }
                        z5 = true;
                        z6 = z9 | z5;
                        Object NypfFTf42 = a9wpCYS.NypfFTf();
                        if (z6) {
                        }
                        final Rm7UYhg rm7UYhg32 = rm7UYhg2;
                        sYuLGLV8 = sYuLGLV82;
                        final float f52 = f3;
                        final dLG4I dlg4i52 = dlg4i4;
                        final Float f62 = f4;
                        final dLG4I dlg4i62 = dlg4i3;
                        obj = new OeH2scV0n() { // from class: r3Kqc8kx5
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                                sYuLGLV83.ezDzCv6 = ecfmv;
                                sYuLGLV83.ul9uLJUM = aQxJ86p36;
                                Rm7UYhg rm7UYhg4 = rm7UYhg32;
                                rm7UYhg4.getClass();
                                sYuLGLV83.l844Z = rm7UYhg4;
                                sYuLGLV83.UgSSdblux = f52;
                                sYuLGLV83.HFMOOd6dn = f62;
                                sYuLGLV83.pCMOplmOO = map;
                                sYuLGLV83.ADIKda = f6rOkeW2;
                                sYuLGLV83.AAWjF6fH = dlg4i62;
                                dLG4I dlg4i7 = dlg4i52;
                                dlg4i7.getClass();
                                sYuLGLV83.QVd7WzeM = dlg4i7;
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS.IlzY9q(obj);
                        EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
                        return sYuLGLV8;
                    }
                    Ads_z4 = true;
                    boolean z92 = ADIKda4 | Ads_z4;
                    if (((234881024 & i) ^ 100663296) > 67108864) {
                    }
                    if ((i & 100663296) != 67108864) {
                    }
                    z5 = true;
                    z6 = z92 | z5;
                    Object NypfFTf422 = a9wpCYS.NypfFTf();
                    if (z6) {
                    }
                    final Rm7UYhg rm7UYhg322 = rm7UYhg2;
                    sYuLGLV8 = sYuLGLV82;
                    final float f522 = f3;
                    final dLG4I dlg4i522 = dlg4i4;
                    final Float f622 = f4;
                    final dLG4I dlg4i622 = dlg4i3;
                    obj = new OeH2scV0n() { // from class: r3Kqc8kx5
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                            sYuLGLV83.ezDzCv6 = ecfmv;
                            sYuLGLV83.ul9uLJUM = aQxJ86p36;
                            Rm7UYhg rm7UYhg4 = rm7UYhg322;
                            rm7UYhg4.getClass();
                            sYuLGLV83.l844Z = rm7UYhg4;
                            sYuLGLV83.UgSSdblux = f522;
                            sYuLGLV83.HFMOOd6dn = f622;
                            sYuLGLV83.pCMOplmOO = map;
                            sYuLGLV83.ADIKda = f6rOkeW2;
                            sYuLGLV83.AAWjF6fH = dlg4i622;
                            dLG4I dlg4i7 = dlg4i522;
                            dlg4i7.getClass();
                            sYuLGLV83.QVd7WzeM = dlg4i7;
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS.IlzY9q(obj);
                    EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
                    return sYuLGLV8;
                }
                z3 = true;
                boolean ADIKda42 = z8 | z3 | a9wpCYS.ADIKda(map) | a9wpCYS.ul9uLJUM(f6rOkeW2);
                if (((29360128 & i) ^ 12582912) <= 8388608) {
                }
                if ((12582912 & i) != 8388608) {
                }
                Ads_z4 = true;
                boolean z922 = ADIKda42 | Ads_z4;
                if (((234881024 & i) ^ 100663296) > 67108864) {
                }
                if ((i & 100663296) != 67108864) {
                }
                z5 = true;
                z6 = z922 | z5;
                Object NypfFTf4222 = a9wpCYS.NypfFTf();
                if (z6) {
                }
                final Rm7UYhg rm7UYhg3222 = rm7UYhg2;
                sYuLGLV8 = sYuLGLV82;
                final float f5222 = f3;
                final dLG4I dlg4i5222 = dlg4i4;
                final Float f6222 = f4;
                final dLG4I dlg4i6222 = dlg4i3;
                obj = new OeH2scV0n() { // from class: r3Kqc8kx5
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                        sYuLGLV83.ezDzCv6 = ecfmv;
                        sYuLGLV83.ul9uLJUM = aQxJ86p36;
                        Rm7UYhg rm7UYhg4 = rm7UYhg3222;
                        rm7UYhg4.getClass();
                        sYuLGLV83.l844Z = rm7UYhg4;
                        sYuLGLV83.UgSSdblux = f5222;
                        sYuLGLV83.HFMOOd6dn = f6222;
                        sYuLGLV83.pCMOplmOO = map;
                        sYuLGLV83.ADIKda = f6rOkeW2;
                        sYuLGLV83.AAWjF6fH = dlg4i6222;
                        dLG4I dlg4i7 = dlg4i5222;
                        dlg4i7.getClass();
                        sYuLGLV83.QVd7WzeM = dlg4i7;
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(obj);
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
                return sYuLGLV8;
            }
            z2 = true;
            boolean z82 = z7 | z2;
            if (((458752 & i) ^ 196608) > 131072) {
            }
            if ((196608 & i) != 131072) {
            }
            z3 = true;
            boolean ADIKda422 = z82 | z3 | a9wpCYS.ADIKda(map) | a9wpCYS.ul9uLJUM(f6rOkeW2);
            if (((29360128 & i) ^ 12582912) <= 8388608) {
            }
            if ((12582912 & i) != 8388608) {
            }
            Ads_z4 = true;
            boolean z9222 = ADIKda422 | Ads_z4;
            if (((234881024 & i) ^ 100663296) > 67108864) {
            }
            if ((i & 100663296) != 67108864) {
            }
            z5 = true;
            z6 = z9222 | z5;
            Object NypfFTf42222 = a9wpCYS.NypfFTf();
            if (z6) {
            }
            final Rm7UYhg rm7UYhg32222 = rm7UYhg2;
            sYuLGLV8 = sYuLGLV82;
            final float f52222 = f3;
            final dLG4I dlg4i52222 = dlg4i4;
            final Float f62222 = f4;
            final dLG4I dlg4i62222 = dlg4i3;
            obj = new OeH2scV0n() { // from class: r3Kqc8kx5
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                    sYuLGLV83.ezDzCv6 = ecfmv;
                    sYuLGLV83.ul9uLJUM = aQxJ86p36;
                    Rm7UYhg rm7UYhg4 = rm7UYhg32222;
                    rm7UYhg4.getClass();
                    sYuLGLV83.l844Z = rm7UYhg4;
                    sYuLGLV83.UgSSdblux = f52222;
                    sYuLGLV83.HFMOOd6dn = f62222;
                    sYuLGLV83.pCMOplmOO = map;
                    sYuLGLV83.ADIKda = f6rOkeW2;
                    sYuLGLV83.AAWjF6fH = dlg4i62222;
                    dLG4I dlg4i7 = dlg4i52222;
                    dlg4i7.getClass();
                    sYuLGLV83.QVd7WzeM = dlg4i7;
                    return RHta768t.f6rOkeW;
                }
            };
            a9wpCYS.IlzY9q(obj);
            EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
            return sYuLGLV8;
        }
        Ads_z = true;
        boolean z72 = ADIKda3 | Ads_z;
        if (((57344 & i) ^ 24576) <= 16384) {
        }
        if ((i & 24576) != 16384) {
        }
        z2 = true;
        boolean z822 = z72 | z2;
        if (((458752 & i) ^ 196608) > 131072) {
        }
        if ((196608 & i) != 131072) {
        }
        z3 = true;
        boolean ADIKda4222 = z822 | z3 | a9wpCYS.ADIKda(map) | a9wpCYS.ul9uLJUM(f6rOkeW2);
        if (((29360128 & i) ^ 12582912) <= 8388608) {
        }
        if ((12582912 & i) != 8388608) {
        }
        Ads_z4 = true;
        boolean z92222 = ADIKda4222 | Ads_z4;
        if (((234881024 & i) ^ 100663296) > 67108864) {
        }
        if ((i & 100663296) != 67108864) {
        }
        z5 = true;
        z6 = z92222 | z5;
        Object NypfFTf422222 = a9wpCYS.NypfFTf();
        if (z6) {
        }
        final Rm7UYhg rm7UYhg322222 = rm7UYhg2;
        sYuLGLV8 = sYuLGLV82;
        final float f522222 = f3;
        final dLG4I dlg4i522222 = dlg4i4;
        final Float f622222 = f4;
        final dLG4I dlg4i622222 = dlg4i3;
        obj = new OeH2scV0n() { // from class: r3Kqc8kx5
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                SYuLGLV8 sYuLGLV83 = SYuLGLV8.this;
                sYuLGLV83.ezDzCv6 = ecfmv;
                sYuLGLV83.ul9uLJUM = aQxJ86p36;
                Rm7UYhg rm7UYhg4 = rm7UYhg322222;
                rm7UYhg4.getClass();
                sYuLGLV83.l844Z = rm7UYhg4;
                sYuLGLV83.UgSSdblux = f522222;
                sYuLGLV83.HFMOOd6dn = f622222;
                sYuLGLV83.pCMOplmOO = map;
                sYuLGLV83.ADIKda = f6rOkeW2;
                sYuLGLV83.AAWjF6fH = dlg4i622222;
                dLG4I dlg4i7 = dlg4i522222;
                dlg4i7.getClass();
                sYuLGLV83.QVd7WzeM = dlg4i7;
                return RHta768t.f6rOkeW;
            }
        };
        a9wpCYS.IlzY9q(obj);
        EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj, a9wpCYS);
        return sYuLGLV8;
    }

    public static final void VqSO4Lt(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        String str2;
        int i2;
        a9wpCYS.tGbU5au(1287611295);
        int i3 = 4;
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (a9wpCYS.HFMOOd6dn(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.AAWjF6fH(Ag92vGOx1.f6rOkeW, 32.0f, TimelineKeyframeEngine.ezDzCv6, 2), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.K9OlLG, kw71SC.f6rOkeW);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_qV9PEI7(nxY6Wnl, i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(PoseTrack_xSvDYbMr.f6rOkeW(whjgU2, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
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
            PoseTrack_SOH0xex.whjgU(str2, null, Ads_z ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597440, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new IaxyP(str, Ads_z, oeH2scV0n, i, 3, (byte) 0);
        }
    }

    public static Object WfEYtijf(rE0U8N re0u8n, Boolean bool, OeH2scV0n oeH2scV0n) {
        String str;
        str = "disable";
        re0u8n.getClass();
        if (bool == null) {
            return oeH2scV0n.f6rOkeW();
        }
        boolean HFMOOd6dn2 = re0u8n.HFMOOd6dn(32926);
        boolean HFMOOd6dn3 = re0u8n.HFMOOd6dn(32928);
        try {
            rE0U8N.UgSSdblux(re0u8n, "disable", new int[]{32926}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, "disable", new int[]{32928}, null, 4);
            return oeH2scV0n.f6rOkeW();
        } finally {
            rE0U8N.UgSSdblux(re0u8n, HFMOOd6dn2 ? "enable" : "disable", new int[]{32926}, null, 4);
            rE0U8N.UgSSdblux(re0u8n, HFMOOd6dn3 ? "enable" : "disable", new int[]{32928}, null, 4);
        }
    }

    public static final boolean YjE2wtb2(ObpsH obpsH, HyAptSK hyAptSK, uPO8W upo8w, int i) {
        uPO8W l844Z2;
        if (!wG8XtF(obpsH, hyAptSK, upo8w.LyrUgTu, upo8w.wZgCypW, i)) {
            return false;
        }
        String str = upo8w.ETXmI;
        if (str == null || (l844Z2 = obpsH.l844Z(str)) == null || l844Z2.HFMOOd6dn != wecL2D87.BOOL) {
            return true;
        }
        Float f = (Float) hyAptSK.ul9uLJUM.get(l844Z2.f6rOkeW);
        return (f != null ? f.floatValue() : l844Z2.ezDzCv6) < 0.5f;
    }

    public static final H2ruV efpUr(VyuNBw vyuNBw, PoseTrack_gUo9vfan guo9vfan, Float f, String str, List list, Rm7UYhg rm7UYhg, float f2, float f3, float f4, H2ruV h2ruV) {
        H2ruV h2ruV2;
        H2ruV QVd7WzeM2;
        Object qTFpCLH;
        guo9vfan.getClass();
        rm7UYhg.getClass();
        vP0dT92 NypfFTf = EffectDef_s4.NypfFTf(guo9vfan, rm7UYhg, f2, f3, f4, h2ruV);
        if (NypfFTf == null || (QVd7WzeM2 = vyuNBw.QVd7WzeM(guo9vfan, f, str, (h2ruV2 = EffectDef_s4.KGq6Kc274(NypfFTf).ezDzCv6))) == null) {
            return null;
        }
        try {
            qTFpCLH = Float.valueOf(EffectDef_s4.ZcicS(vyuNBw, guo9vfan, f, str, list, Timeline_xc1.LjzdkTaiR(new DataModel_yluye(h2ruV2, QVd7WzeM2))));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object valueOf = Float.valueOf(1.0f);
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = valueOf;
        }
        float floatValue = ((Number) qTFpCLH).floatValue();
        H2ruV h2ruV3 = (H2ruV) guo9vfan.rGxYDgGQl.get(str);
        if (h2ruV3 == null) {
            h2ruV3 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        }
        double[] NypfFTf2 = Graphics_k91.NypfFTf(h2ruV3);
        H2ruV l844Z2 = QVd7WzeM2.l844Z(floatValue);
        double[] BeCsUfuE = Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(NypfFTf2, new double[]{l844Z2.f6rOkeW, l844Z2.whjgU, l844Z2.ezDzCv6, 0.0d}), Graphics_k91.wDcZsq(NypfFTf2));
        return new H2ruV((float) BeCsUfuE[0], (float) BeCsUfuE[1], (float) BeCsUfuE[2]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x0603, code lost:
    
        if (r2 == r58) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b2, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r65.NypfFTf(), java.lang.Integer.valueOf(r11)) == false) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(String str, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        bcOBOeMNL bcoboemnl;
        boolean Ads_z;
        clnTCv2M clntcv2m;
        Object obj2;
        int i2;
        Ag92vGOx1 ag92vGOx1;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        boolean z2;
        clnTCv2M clntcv2m2;
        int i3;
        PoseTrack_A9wpCYS a9wpCYS3;
        Ag92vGOx1 ag92vGOx12;
        boolean z3;
        Object obj3;
        clnTCv2M clntcv2m3;
        PoseTrack_A9wpCYS a9wpCYS4;
        boolean Ads_z4;
        boolean z5;
        PoseTrack_A9wpCYS a9wpCYS5;
        Object obj4;
        PoseTrack_A9wpCYS a9wpCYS6;
        Object obj5;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        str.getClass();
        a9wpCYS.tGbU5au(1700709370);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            clnTCv2M clntcv2m4 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj6 = FIgRr.f6rOkeW;
            Object obj7 = NypfFTf;
            if (NypfFTf == obj6) {
                Object bZnQgG = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(bZnQgG);
                obj7 = bZnQgG;
            }
            umLoksz umloksz = (umLoksz) obj7;
            int i5 = i4 & 14;
            boolean z6 = i5 == 4;
            int i6 = i4 & Token.DOT;
            boolean z7 = z6 | (i6 == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj8 = NypfFTf2;
            if (z7 || NypfFTf2 == obj6) {
                Object Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk);
                obj8 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj8;
            boolean z8 = (i5 == 4) | (i6 == 32);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj9 = NypfFTf3;
            if (z8 || NypfFTf3 == obj6) {
                Object Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk2);
                obj9 = Nz1TwXGk2;
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj9;
            boolean z9 = (i5 == 4) | (i6 == 32);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            Object obj10 = NypfFTf4;
            if (z9 || NypfFTf4 == obj6) {
                Object Nz1TwXGk3 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                a9wpCYS.IlzY9q(Nz1TwXGk3);
                obj10 = Nz1TwXGk3;
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj10;
            boolean z10 = (i6 == 32) | (i5 == 4);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            Object obj11 = NypfFTf5;
            if (z10 || NypfFTf5 == obj6) {
                Object Nz1TwXGk4 = EffectDef_lpDEzQ097.Nz1TwXGk(1);
                a9wpCYS.IlzY9q(Nz1TwXGk4);
                obj11 = Nz1TwXGk4;
            }
            bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj11;
            boolean z11 = (i6 == 32) | (i5 == 4);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            Object obj12 = NypfFTf6;
            if (z11 || NypfFTf6 == obj6) {
                Object Nz1TwXGk5 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk5);
                obj12 = Nz1TwXGk5;
            }
            bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) obj12;
            boolean z12 = (i6 == 32) | (i5 == 4);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            Object obj13 = NypfFTf7;
            if (z12 || NypfFTf7 == obj6) {
                Object Nz1TwXGk6 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk6);
                obj13 = Nz1TwXGk6;
            }
            bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) obj13;
            Long valueOf = Long.valueOf(j);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl6);
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            int i7 = 8;
            Object obj14 = NypfFTf8;
            if (HFMOOd6dn2 || NypfFTf8 == obj6) {
                Object qIjc9iU = new QIjc9iU(bcoboemnl6, i7);
                a9wpCYS.IlzY9q(qIjc9iU);
                obj14 = qIjc9iU;
            }
            EffectDef_wMIEmhTEE.ADIKda(str, valueOf, (dLG4I) obj14, a9wpCYS);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx13);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8) {
                obj = obj6;
            } else {
                obj = obj6;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            Object obj15 = obj;
            byte Ads_b = 0;
            PoseTrack_SOH0xex.whjgU(clntcv2m4.C5clS(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
            byte b2 = 1;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), rn7KVJ, a9wpCYS7, 6);
            int hashCode2 = Long.hashCode(a9wpCYS7.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS7.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS7, ag92vGOx13);
            a9wpCYS7.WfEYtijf();
            if (a9wpCYS7.w1oFEcp8) {
                a9wpCYS7.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS7.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS7.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS7, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi4, hnbcH2);
            a9wpCYS7.rinpGNjq6(1681694794);
            int Ads_i8 = 0;
            for (Object obj16 : oq9Xze3p.w1oFEcp8(clntcv2m4.Yr17B4(), clntcv2m4.i7IS6EX(), clntcv2m4.DM851jHaj())) {
                int UI_i9 = Ads_i8 + 1;
                if (Ads_i8 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str2 = (String) obj16;
                byte b3 = ((Number) bcoboemnl9.getValue()).intValue() == Ads_i8 ? b2 : Ads_b;
                boolean z13 = (((Boolean) bcoboemnl7.getValue()).booleanValue() ? 1 : 0) ^ b2;
                boolean HFMOOd6dn3 = a9wpCYS7.HFMOOd6dn(bcoboemnl9) | a9wpCYS7.l844Z(Ads_i8) | a9wpCYS7.HFMOOd6dn(bcoboemnl10) | a9wpCYS7.HFMOOd6dn(bcoboemnl11);
                Object NypfFTf9 = a9wpCYS7.NypfFTf();
                if (HFMOOd6dn3) {
                    obj5 = obj15;
                } else {
                    obj5 = obj15;
                    if (NypfFTf9 != obj5) {
                        PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS7;
                        PoseTrack_H1c8nLXvv.whjgU(b3, (OeH2scV0n) NypfFTf9, EffectDef_ahYTF0COw.ABtCvv(861464039, new PoseTrack_skLZXB(str2, b2), a9wpCYS7), null, z13, null, null, null, null, a9wpCYS8, 384);
                        obj15 = obj5;
                        b2 = b2;
                        Ads_i8 = UI_i9;
                        a9wpCYS7 = a9wpCYS8;
                        Ads_b = 0;
                    }
                }
                NypfFTf9 = new wZ5b4S(Ads_i8, bcoboemnl9, bcoboemnl10, bcoboemnl11);
                a9wpCYS7.IlzY9q(NypfFTf9);
                PoseTrack_A9wpCYS a9wpCYS82 = a9wpCYS7;
                PoseTrack_H1c8nLXvv.whjgU(b3, (OeH2scV0n) NypfFTf9, EffectDef_ahYTF0COw.ABtCvv(861464039, new PoseTrack_skLZXB(str2, b2), a9wpCYS7), null, z13, null, null, null, null, a9wpCYS82, 384);
                obj15 = obj5;
                b2 = b2;
                Ads_i8 = UI_i9;
                a9wpCYS7 = a9wpCYS82;
                Ads_b = 0;
            }
            boolean z14 = Ads_b;
            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS7;
            boolean z15 = b2;
            Object obj17 = obj15;
            a9wpCYS9.VqSO4Lt(z14);
            a9wpCYS9.VqSO4Lt(z15);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, z15, new EffectDef_bnwYWoiN(3, z14 ? (byte) 1 : (byte) 0)), rn7KVJ, a9wpCYS9, 6);
            int hashCode3 = Long.hashCode(a9wpCYS9.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS9.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS9, ag92vGOx13);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
            a9wpCYS9.WfEYtijf();
            if (a9wpCYS9.w1oFEcp8) {
                a9wpCYS9.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS9.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.UgSSdblux, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.l844Z, yzolvGg4);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS9.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS9.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS9, hashCode3, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.ul9uLJUM, hnbcH3);
            boolean z16 = (((Boolean) bcoboemnl7.getValue()).booleanValue() || j <= 0) ? z14 ? 1 : 0 : z15 ? 1 : 0;
            boolean HFMOOd6dn4 = a9wpCYS9.HFMOOd6dn(bcoboemnl7) | a9wpCYS9.HFMOOd6dn(bcoboemnl8) | a9wpCYS9.HFMOOd6dn(bcoboemnl10) | a9wpCYS9.HFMOOd6dn(bcoboemnl11) | a9wpCYS9.HFMOOd6dn(bcoboemnl9) | a9wpCYS9.HFMOOd6dn(bcoboemnl6) | a9wpCYS9.ADIKda(umloksz) | (i5 == 4 ? true : z14 ? 1 : 0) | (i6 == 32 ? true : z14 ? 1 : 0);
            Object NypfFTf10 = a9wpCYS9.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf10 == obj17) {
                bcoboemnl = bcoboemnl6;
                Ads_z = z16;
                clntcv2m = clntcv2m4;
                obj2 = obj17;
                i2 = 2;
                ag92vGOx1 = ag92vGOx13;
                Object o7XEVLTy = new O7XEVLTy(umloksz, bcoboemnl7, bcoboemnl8, bcoboemnl10, bcoboemnl11, bcoboemnl9, str, j, bcoboemnl);
                bcoboemnl2 = bcoboemnl7;
                bcoboemnl3 = bcoboemnl8;
                bcoboemnl4 = bcoboemnl10;
                bcoboemnl5 = bcoboemnl11;
                a9wpCYS9.IlzY9q(o7XEVLTy);
                NypfFTf10 = o7XEVLTy;
            } else {
                obj2 = obj17;
                bcoboemnl2 = bcoboemnl7;
                bcoboemnl4 = bcoboemnl10;
                bcoboemnl5 = bcoboemnl11;
                bcoboemnl3 = bcoboemnl8;
                Ads_z = z16;
                clntcv2m = clntcv2m4;
                i2 = 2;
                bcoboemnl = bcoboemnl6;
                ag92vGOx1 = ag92vGOx13;
            }
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(1139173996, new VCIQp(i2, clntcv2m), a9wpCYS9);
            PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS9;
            bcOBOeMNL bcoboemnl12 = bcoboemnl3;
            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf10, null, Ads_z, null, null, null, ABtCvv, a9wpCYS10, 805306368, 506);
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS10.rinpGNjq6(-1159178807);
                boolean HFMOOd6dn5 = a9wpCYS10.HFMOOd6dn(bcoboemnl);
                Object NypfFTf11 = a9wpCYS10.NypfFTf();
                Object obj18 = NypfFTf11;
                if (HFMOOd6dn5 || NypfFTf11 == obj2) {
                    Object br8pds = new br8pDS(bcoboemnl, 8);
                    a9wpCYS10.IlzY9q(br8pds);
                    obj18 = br8pds;
                }
                EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) obj18, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-2063670223, new VCIQp(3, clntcv2m), a9wpCYS10), a9wpCYS10, 805306368, 510);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS10.rinpGNjq6(-1578466119);
            }
            a9wpCYS10.VqSO4Lt(z2);
            a9wpCYS10.VqSO4Lt(true);
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS10.rinpGNjq6(-983629448);
                boolean HFMOOd6dn6 = a9wpCYS10.HFMOOd6dn(bcoboemnl12);
                Object NypfFTf12 = a9wpCYS10.NypfFTf();
                Object obj19 = NypfFTf12;
                if (HFMOOd6dn6 || NypfFTf12 == obj2) {
                    Object br8pds2 = new br8pDS(bcoboemnl12, 9);
                    a9wpCYS10.IlzY9q(br8pds2);
                    obj19 = br8pds2;
                }
                clntcv2m2 = clntcv2m;
                i3 = -431500130;
                PoseTrack_pRyIHDHp.ezDzCv6((OeH2scV0n) obj19, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 0L, 0L, 0, TimelineKeyframeEngine.ezDzCv6, null, a9wpCYS, 48, Token.BREAK);
                a9wpCYS3 = a9wpCYS;
            } else {
                clntcv2m2 = clntcv2m;
                i3 = -431500130;
                a9wpCYS10.rinpGNjq6(-431500130);
                a9wpCYS3 = a9wpCYS10;
            }
            a9wpCYS3.VqSO4Lt(z2);
            if (((Boolean) bcoboemnl5.getValue()).booleanValue()) {
                a9wpCYS3.rinpGNjq6(-983626090);
                ag92vGOx12 = ag92vGOx1;
                clntcv2m3 = clntcv2m2;
                obj3 = obj2;
                PoseTrack_SOH0xex.whjgU(clntcv2m2.IS9v1DpN(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS4 = a9wpCYS;
                z3 = false;
            } else {
                ag92vGOx12 = ag92vGOx1;
                z3 = z2;
                obj3 = obj2;
                clntcv2m3 = clntcv2m2;
                a9wpCYS3.rinpGNjq6(i3);
                a9wpCYS4 = a9wpCYS3;
            }
            a9wpCYS4.VqSO4Lt(z3);
            List list = (List) bcoboemnl4.getValue();
            if (list == null) {
                a9wpCYS4.rinpGNjq6(-427522893);
                a9wpCYS4.VqSO4Lt(z3);
                z5 = true;
                a9wpCYS6 = a9wpCYS4;
            } else {
                a9wpCYS4.rinpGNjq6(-427522892);
                int size = list.size();
                Iterator it = list.iterator();
                int i10 = z3;
                while (it.hasNext()) {
                    i10 += ((DEqnt) it.next()).ezDzCv6;
                }
                clnTCv2M clntcv2m5 = clntcv2m3;
                PoseTrack_SOH0xex.whjgU(clntcv2m5.DI7PshGiJ(size, i10), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS;
                if (list.isEmpty()) {
                    Ads_z4 = false;
                    z5 = true;
                    a9wpCYS11.rinpGNjq6(-1786725043);
                    a9wpCYS5 = a9wpCYS11;
                } else {
                    a9wpCYS11.rinpGNjq6(773782561);
                    z5 = true;
                    xxxBs8 AAWjF6fH2 = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, 120.0f, 1);
                    boolean ADIKda2 = a9wpCYS11.ADIKda(list) | a9wpCYS11.ADIKda(clntcv2m5);
                    Object NypfFTf13 = a9wpCYS11.NypfFTf();
                    if (!ADIKda2) {
                        obj4 = NypfFTf13;
                    }
                    Object hyCS97 = new MediaCodec_HyCS97(list, 7, clntcv2m5);
                    a9wpCYS11.IlzY9q(hyCS97);
                    obj4 = hyCS97;
                    EffectDef_gFtJR2g0.QVd7WzeM(AAWjF6fH2, null, null, null, null, null, false, null, (dLG4I) obj4, a9wpCYS, 6, 510);
                    a9wpCYS5 = a9wpCYS;
                    Ads_z4 = false;
                }
                a9wpCYS5.VqSO4Lt(Ads_z4);
                a9wpCYS5.VqSO4Lt(Ads_z4);
                a9wpCYS6 = a9wpCYS5;
            }
            a9wpCYS6.VqSO4Lt(z5);
            a9wpCYS2 = a9wpCYS6;
        } else {
            PoseTrack_A9wpCYS a9wpCYS12 = a9wpCYS;
            a9wpCYS12.VIhQS3();
            a9wpCYS2 = a9wpCYS12;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new KWy4L(i, j, str);
        }
    }

    public static final void f6rOkeW(final String str, final List list, final Object obj, final dLG4I dlg4i, final long j, final long j2, final String str2, final dLG4I dlg4i2, final String str3, final dLG4I dlg4i3, final boolean Ads_z, final Boolean bool, final dLG4I dlg4i4, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        bcOBOeMNL bcoboemnl;
        Object obj2;
        dlg4i.getClass();
        dlg4i2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(934039549);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i2) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(str3) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i3) ? 536870912 : 268435456);
        int i3 = 3072 | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(bool) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i4) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, ((i2 & 306783377) == 306783376 && (i3 & 9363) == 9362) ? false : true)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk("Normal");
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bcoboemnl = bcoboemnl2;
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    bcoboemnl = bcoboemnl2;
                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj2).getKey(), obj)) {
                        break;
                    } else {
                        bcoboemnl2 = bcoboemnl;
                    }
                }
            }
            final List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("Normal", Timeline_xc1.LjzdkTaiR("Normal")), new DataModel_yluye("Gelapkan", oq9Xze3p.w1oFEcp8("Gelapkan", "Multiply", "Color Burn", "Linear Burn")), new DataModel_yluye("Terangkan", oq9Xze3p.w1oFEcp8("Terangkan", "Screen", "Color Dodge", "Linear Dodge")), new DataModel_yluye("Kontras", oq9Xze3p.w1oFEcp8("Overlay", "Soft Light", "Hard Light", "Vivid Light")), new DataModel_yluye("Perbedaan", oq9Xze3p.w1oFEcp8("Difference", "Exclusion", "Subtract", "Divide")), new DataModel_yluye("Warna", oq9Xze3p.w1oFEcp8("Hue", "Saturation", "Color", "Luminosity")));
            final bcOBOeMNL bcoboemnl3 = bcoboemnl;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(-706345883, new DhQ3Ik(0, j, j2, (DzgBfVgY) obj2), a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-913210646, new GDlMcAC() { // from class: JLRPmH68s
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:100:0x047d  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x0479  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x04a6  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x04f9  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x0504  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x050b  */
                /* JADX WARN: Removed duplicated region for block: B:95:0x050f  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x0507  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x04fe  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x04a9  */
                /* JADX WARN: Type inference failed for: r15v13 */
                /* JADX WARN: Type inference failed for: r15v2 */
                /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    Analytics_js1 js1Var;
                    gLNyYS glnyys;
                    bcOBOeMNL bcoboemnl4;
                    ss1 ss1Var;
                    float f;
                    NcUaWNd ncUaWNd;
                    float f2;
                    boolean z2;
                    JLRPmH68s jLRPmH68s;
                    ?? r15;
                    Ag92vGOx1 ag92vGOx1;
                    clnTCv2M clntcv2m2;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    ss1 ss1Var2;
                    NcUaWNd ncUaWNd2;
                    bcOBOeMNL bcoboemnl5;
                    Object obj6;
                    int hashCode;
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    Analytics_js1 js1Var2 = EffectDef_kpF3wsvz.UgSSdblux;
                    Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                    gLNyYS glnyys2 = EffectDef_kpF3wsvz.ezDzCv6;
                    NcUaWNd ncUaWNd3 = DepthMeshTextureRenderer.LjzdkTaiR;
                    ((PoseTrack_jmuqr) obj3).getClass();
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        Rn7KVJ rn7KVJ2 = rn7KVJ;
                        EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j, j2, null, 0, null, a9wpCYS3, 0, 224);
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                        wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 1.0f), XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), a9wpCYS4, 6);
                        Boolean bool2 = bool;
                        if (bool2 != null) {
                            a9wpCYS4.rinpGNjq6(-1422088357);
                            EffectDef_dw.whjgU(bool2.booleanValue(), dlg4i4, a9wpCYS4, 0);
                        } else {
                            a9wpCYS4.rinpGNjq6(-1140205192);
                        }
                        a9wpCYS4.VqSO4Lt(false);
                        boolean z3 = Ads_z;
                        bcOBOeMNL bcoboemnl6 = bcoboemnl3;
                        clnTCv2M clntcv2m3 = clntcv2m;
                        ss1 ss1Var3 = FIgRr.f6rOkeW;
                        if (z3) {
                            a9wpCYS4.rinpGNjq6(-1134402054);
                            boolean efpUr = EffectDef_kpF3wsvz.efpUr((String) bcoboemnl6.getValue(), "__masking__");
                            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(8.0f));
                            uTZMx f6rOkeW2 = f5wae.f6rOkeW(glnyys2, ncUaWNd3, a9wpCYS4, 0);
                            int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, whjgU2);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                a9wpCYS4.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS4.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi4);
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH);
                            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                            boolean pCMOplmOO2 = a9wpCYS4.pCMOplmOO(efpUr);
                            Object NypfFTf2 = a9wpCYS4.NypfFTf();
                            Object obj7 = NypfFTf2;
                            if (pCMOplmOO2 || NypfFTf2 == ss1Var3) {
                                C7hyY7nH4 c7hyY7nH4 = new C7hyY7nH4(0, bcoboemnl6, efpUr);
                                a9wpCYS4.IlzY9q(c7hyY7nH4);
                                obj7 = c7hyY7nH4;
                            }
                            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux2, false, null, null, (OeH2scV0n) obj7, 15), 12.0f, 8.0f);
                            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(js1Var2, rn7KVJ2, a9wpCYS4, 54);
                            int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, wZgCypW2);
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                a9wpCYS4.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS4.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW3);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg3);
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                                b4nhmkOZi = b4nhmkOZi4;
                                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi);
                            } else {
                                b4nhmkOZi = b4nhmkOZi4;
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi6 = b4nhmkOZi;
                            String qAatFpH = clntcv2m3.qAatFpH();
                            String str4 = str3;
                            bcoboemnl4 = bcoboemnl6;
                            ag92vGOx1 = ag92vGOx12;
                            js1Var = js1Var2;
                            glnyys = glnyys2;
                            ss1Var = ss1Var3;
                            ncUaWNd = ncUaWNd3;
                            f = 8.0f;
                            PoseTrack_SOH0xex.whjgU(qAatFpH, null, (efpUr || !str4.equals("None")) ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597440, 0, 262058);
                            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ2, a9wpCYS4, 48);
                            int hashCode4 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg4 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx1);
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                a9wpCYS4.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS4.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW4);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg4);
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, b4nhmkOZi6);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH3);
                            String Zy8sLeM = clntcv2m3.Zy8sLeM(str4);
                            long j3 = XcKdE5p6S.nxY6Wnl;
                            rn7KVJ2 = rn7KVJ2;
                            clntcv2m2 = clntcv2m3;
                            PoseTrack_SOH0xex.whjgU(Zy8sLeM, null, j3, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597824, 0, 262058);
                            f2 = 6.0f;
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
                            PKZt48 rDKpR1 = efpUr ? EffectDef_vg0.rDKpR1() : EffectDef_dw.j8bBm6Bc();
                            String str5 = efpUr ? "Collapse" : "Expand";
                            if (efpUr) {
                                j3 = XcKdE5p6S.LjzdkTaiR;
                            }
                            PoseTrack_kDhNd.f6rOkeW(rDKpR1, str5, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j3, a9wpCYS4, 384, 0);
                            z2 = true;
                            a9wpCYS4.VqSO4Lt(true);
                            a9wpCYS4.VqSO4Lt(true);
                            jLRPmH68s = this;
                            r15 = 0;
                            androidx.compose.animation.MediaCodec_X5PRUel.l844Z(efpUr, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1133866250, new Graphics_fy48f(str4, dlg4i3, clntcv2m2, false ? 1 : 0), a9wpCYS4), a9wpCYS4, 1572870, 30);
                            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                            a9wpCYS5.VqSO4Lt(true);
                            a9wpCYS2 = a9wpCYS5;
                        } else {
                            js1Var = js1Var2;
                            glnyys = glnyys2;
                            bcoboemnl4 = bcoboemnl6;
                            ss1Var = ss1Var3;
                            f = 8.0f;
                            ncUaWNd = ncUaWNd3;
                            f2 = 6.0f;
                            z2 = true;
                            jLRPmH68s = this;
                            r15 = 0;
                            ag92vGOx1 = ag92vGOx12;
                            clntcv2m2 = clntcv2m3;
                            a9wpCYS4.rinpGNjq6(-1140205192);
                            a9wpCYS2 = a9wpCYS4;
                        }
                        a9wpCYS2.VqSO4Lt(r15);
                        NcUaWNd ncUaWNd4 = ncUaWNd;
                        uTZMx f6rOkeW5 = f5wae.f6rOkeW(new xCKivj(f2, z2, new EffectDef_bnwYWoiN(3, r15)), ncUaWNd4, a9wpCYS2, 6);
                        int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg5);
                        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi7);
                        }
                        Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH4, aeKBw8qF.ul9uLJUM, -1076044273, w1oFEcp8);
                        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS2;
                        while (qLct9R1Ik2.hasNext()) {
                            DataModel_yluye yluyeVar = (DataModel_yluye) qLct9R1Ik2.next();
                            String str6 = (String) yluyeVar.ADIKda;
                            List list2 = (List) yluyeVar.AAWjF6fH;
                            boolean efpUr2 = EffectDef_kpF3wsvz.efpUr((String) bcoboemnl4.getValue(), str6);
                            xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(f));
                            gLNyYS glnyys3 = glnyys;
                            uTZMx f6rOkeW6 = f5wae.f6rOkeW(glnyys3, ncUaWNd4, a9wpCYS6, 0);
                            int hashCode6 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                            SLvc5Mh yzolvGg6 = a9wpCYS6.yzolvGg();
                            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, whjgU3);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                            a9wpCYS6.WfEYtijf();
                            if (a9wpCYS6.w1oFEcp8) {
                                a9wpCYS6.ETXmI(kJ6awnFR53);
                            } else {
                                a9wpCYS6.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.UgSSdblux;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi8, f6rOkeW6);
                            PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.l844Z;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi9, yzolvGg6);
                            PoseTrack_B4nhmkOZi b4nhmkOZi10 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode6))) {
                                v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS6, hashCode6, b4nhmkOZi10);
                            }
                            PoseTrack_B4nhmkOZi b4nhmkOZi11 = aeKBw8qF.ul9uLJUM;
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi11, hnbcH5);
                            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                            boolean pCMOplmOO3 = a9wpCYS6.pCMOplmOO(efpUr2) | a9wpCYS6.HFMOOd6dn(str6);
                            Object NypfFTf3 = a9wpCYS6.NypfFTf();
                            if (pCMOplmOO3) {
                                ss1Var2 = ss1Var;
                            } else {
                                ss1Var2 = ss1Var;
                                if (NypfFTf3 != ss1Var2) {
                                    ncUaWNd2 = ncUaWNd4;
                                    bcoboemnl5 = bcoboemnl4;
                                    obj6 = NypfFTf3;
                                    xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux3, false, null, null, (OeH2scV0n) obj6, 15);
                                    bcOBOeMNL bcoboemnl7 = bcoboemnl5;
                                    xxxBs8 wZgCypW3 = MediaCodec_X5PRUel.wZgCypW(HFMOOd6dn2, 12.0f, f);
                                    ss1 ss1Var4 = ss1Var2;
                                    Analytics_js1 js1Var3 = js1Var;
                                    Rn7KVJ rn7KVJ3 = rn7KVJ2;
                                    wf0ukyY f6rOkeW7 = CLSlJ9DB.f6rOkeW(js1Var3, rn7KVJ3, a9wpCYS6, 54);
                                    hashCode = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                                    SLvc5Mh yzolvGg7 = a9wpCYS6.yzolvGg();
                                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, wZgCypW3);
                                    a9wpCYS6.WfEYtijf();
                                    if (a9wpCYS6.w1oFEcp8) {
                                        a9wpCYS6.tbvUv();
                                    } else {
                                        a9wpCYS6.ETXmI(kJ6awnFR53);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi8, f6rOkeW7);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi9, yzolvGg7);
                                    if (!a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS6, hashCode, b4nhmkOZi10);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi11, hnbcH6);
                                    PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                                    bcoboemnl4 = bcoboemnl7;
                                    clnTCv2M clntcv2m4 = clntcv2m2;
                                    PoseTrack_SOH0xex.whjgU(clntcv2m2.gXJUsmP(str6), null, !efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS7, 1597440, 0, 262058);
                                    PoseTrack_kDhNd.f6rOkeW(!efpUr2 ? EffectDef_vg0.rDKpR1() : EffectDef_dw.j8bBm6Bc(), !efpUr2 ? "Collapse" : "Expand", K1RHrz.wZgCypW(ag92vGOx1, 16.0f), !efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, a9wpCYS7, 384, 0);
                                    a9wpCYS7.VqSO4Lt(true);
                                    androidx.compose.animation.MediaCodec_X5PRUel.l844Z(efpUr2, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-972090965, new Graphics_aQLJ5IA(list2, str2, str6, dlg4i2, clntcv2m4), a9wpCYS7), a9wpCYS7, 1572870, 30);
                                    PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS7;
                                    a9wpCYS8.VqSO4Lt(true);
                                    clntcv2m2 = clntcv2m4;
                                    z2 = true;
                                    js1Var = js1Var3;
                                    glnyys = glnyys3;
                                    rn7KVJ2 = rn7KVJ3;
                                    f = 8.0f;
                                    ss1Var = ss1Var4;
                                    ncUaWNd4 = ncUaWNd2;
                                    a9wpCYS6 = a9wpCYS8;
                                }
                            }
                            ncUaWNd2 = ncUaWNd4;
                            bcoboemnl5 = bcoboemnl4;
                            fX3Ili2pK fx3ili2pk = new fX3Ili2pK(efpUr2, str6, bcoboemnl5, 0);
                            a9wpCYS6.IlzY9q(fx3ili2pk);
                            obj6 = fx3ili2pk;
                            xxxBs8 HFMOOd6dn22 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux3, false, null, null, (OeH2scV0n) obj6, 15);
                            bcOBOeMNL bcoboemnl72 = bcoboemnl5;
                            xxxBs8 wZgCypW32 = MediaCodec_X5PRUel.wZgCypW(HFMOOd6dn22, 12.0f, f);
                            ss1 ss1Var42 = ss1Var2;
                            Analytics_js1 js1Var32 = js1Var;
                            Rn7KVJ rn7KVJ32 = rn7KVJ2;
                            wf0ukyY f6rOkeW72 = CLSlJ9DB.f6rOkeW(js1Var32, rn7KVJ32, a9wpCYS6, 54);
                            hashCode = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                            SLvc5Mh yzolvGg72 = a9wpCYS6.yzolvGg();
                            xxxBs8 hnbcH62 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, wZgCypW32);
                            a9wpCYS6.WfEYtijf();
                            if (a9wpCYS6.w1oFEcp8) {
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi8, f6rOkeW72);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi9, yzolvGg72);
                            if (!a9wpCYS6.w1oFEcp8) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS6, hashCode, b4nhmkOZi10);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi11, hnbcH62);
                            PoseTrack_A9wpCYS a9wpCYS72 = a9wpCYS6;
                            bcoboemnl4 = bcoboemnl72;
                            clnTCv2M clntcv2m42 = clntcv2m2;
                            PoseTrack_SOH0xex.whjgU(clntcv2m2.gXJUsmP(str6), null, !efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS72, 1597440, 0, 262058);
                            PoseTrack_kDhNd.f6rOkeW(!efpUr2 ? EffectDef_vg0.rDKpR1() : EffectDef_dw.j8bBm6Bc(), !efpUr2 ? "Collapse" : "Expand", K1RHrz.wZgCypW(ag92vGOx1, 16.0f), !efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, a9wpCYS72, 384, 0);
                            a9wpCYS72.VqSO4Lt(true);
                            androidx.compose.animation.MediaCodec_X5PRUel.l844Z(efpUr2, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-972090965, new Graphics_aQLJ5IA(list2, str2, str6, dlg4i2, clntcv2m42), a9wpCYS72), a9wpCYS72, 1572870, 30);
                            PoseTrack_A9wpCYS a9wpCYS82 = a9wpCYS72;
                            a9wpCYS82.VqSO4Lt(true);
                            clntcv2m2 = clntcv2m42;
                            z2 = true;
                            js1Var = js1Var32;
                            glnyys = glnyys3;
                            rn7KVJ2 = rn7KVJ32;
                            f = 8.0f;
                            ss1Var = ss1Var42;
                            ncUaWNd4 = ncUaWNd2;
                            a9wpCYS6 = a9wpCYS82;
                        }
                        a9wpCYS6.VqSO4Lt(false);
                        a9wpCYS6.VqSO4Lt(z2);
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i3 >> 9) & Token.DOT), 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(str, list, obj, dlg4i, j, j2, str2, dlg4i2, str3, dlg4i3, Ads_z, bool, dlg4i4, oeH2scV0n, xxxbs8, i) { // from class: q0XUskl6
                public final /* synthetic */ List AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ xxxBs8 LjzdkTaiR;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ Object QVd7WzeM;
                public final /* synthetic */ String VqSO4Lt;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ Boolean rGxYDgGQl;
                public final /* synthetic */ boolean rj2oTU;
                public final /* synthetic */ OeH2scV0n v1apS;
                public final /* synthetic */ String wZgCypW;
                public final /* synthetic */ long yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(3073);
                    EffectDef_dw.f6rOkeW(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final PKZt48 j8bBm6Bc() {
        PKZt48 pKZt48 = v1apS;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(7.41f, 8.59f));
        arrayList.add(new U8a9StTwD(12.0f, 13.17f));
        arrayList.add(new uonzo3H5s(4.59f, -4.58f));
        arrayList.add(new U8a9StTwD(18.0f, 10.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(-6.0f, -6.0f));
        arrayList.add(new uonzo3H5s(1.41f, -1.41f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        v1apS = whjgU2;
        return whjgU2;
    }

    public static final boolean jFnKp(LZbDahwo4 lZbDahwo4, float f) {
        lZbDahwo4.yzolvGg().getClass();
        return !(((lZbDahwo4.qLct9R1Ik() ? -f : nccOKIk2y(lZbDahwo4)) > TimelineKeyframeEngine.ezDzCv6 ? 1 : ((lZbDahwo4.qLct9R1Ik() ? -f : nccOKIk2y(lZbDahwo4)) == TimelineKeyframeEngine.ezDzCv6 ? 0 : -1)) > 0);
    }

    public static final xxxBs8 kYyJL6z(xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz) {
        return androidx.compose.ui.graphics.MediaCodec_X5PRUel.ezDzCv6(xxxbs8, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, qSmcwHoKz, 518143);
    }

    public static final long l844Z(Graphics_d1CbL d1cbl, QgeyWli qgeyWli, bcOBOeMNL bcoboemnl, long j) {
        float width = ((dHReQ) bcoboemnl.getValue()).f6rOkeW > 0 ? d1cbl.f6rOkeW.getWidth() / ((dHReQ) bcoboemnl.getValue()).f6rOkeW : 1.0f;
        float height = ((dHReQ) bcoboemnl.getValue()).whjgU > 0 ? d1cbl.f6rOkeW.getHeight() / ((dHReQ) bcoboemnl.getValue()).whjgU : 1.0f;
        int JYycKj = ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32)) * width);
        Bitmap bitmap = d1cbl.f6rOkeW;
        return Timeline_an1.whjgU(qgeyWli.f6rOkeW[(EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L)) * height), 0, bitmap.getHeight() - 1) * qgeyWli.whjgU) + EffectDef_p54LN8d.Nz1TwXGk(JYycKj, 0, bitmap.getWidth() - 1)]);
    }

    public static final PKZt48 lfEweIeJ() {
        PKZt48 pKZt48 = O6GpiiET;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FolderOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(-8.0f);
        ol8hshfc.ADIKda(-2.0f, -2.0f);
        ol8hshfc.pCMOplmOO(4.0f, 4.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -1.99f, 0.9f, -1.99f, 2.0f);
        ol8hshfc.pCMOplmOO(2.0f, 18.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.pCMOplmOO(22.0f, 8.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.0f, 18.0f);
        ol8hshfc.pCMOplmOO(4.0f, 18.0f);
        ol8hshfc.pCMOplmOO(4.0f, 8.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.LyrUgTu(10.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        O6GpiiET = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String nATouEU(Context context) {
        String str;
        int i;
        String str2;
        synchronized (EffectDef_dw.class) {
            try {
                if (f6rOkeW == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
                    if (string != null) {
                        if (EffectDef_lpDEzQ097.Je7HgT()) {
                        }
                        for (i = 0; i < 3; i++) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                messageDigest.update(string.getBytes());
                                str2 = String.format("%032X", new BigInteger(1, messageDigest.digest()));
                                break;
                            } catch (ArithmeticException unused) {
                            } catch (NoSuchAlgorithmException unused2) {
                            }
                        }
                        str2 = "";
                        f6rOkeW = str2;
                    }
                    string = "emulator";
                    while (i < 3) {
                    }
                    str2 = "";
                    f6rOkeW = str2;
                }
                str = f6rOkeW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static final void nRQYckxJL(URTwCe9Pt uRTwCe9Pt, Object obj) {
        if (obj == yzolvGg) {
            return;
        }
        if (!(obj instanceof yBbXizK9)) {
            uRTwCe9Pt.AAWjF6fH(wZgCypW, null).getClass();
            Analytics_hLre3N.K9OlLG();
            return;
        }
        PBNzoRQDl[] pBNzoRQDlArr = ((yBbXizK9) obj).whjgU;
        int length = pBNzoRQDlArr.length - 1;
        if (length < 0) {
            return;
        }
        PBNzoRQDl pBNzoRQDl = pBNzoRQDlArr[length];
        throw null;
    }

    public static final float nccOKIk2y(LZbDahwo4 lZbDahwo4) {
        return lZbDahwo4.yzolvGg().l844Z == m2OfPOg7.AAWjF6fH ? Float.intBitsToFloat((int) (lZbDahwo4.VqSO4Lt() >> 32)) : Float.intBitsToFloat((int) (lZbDahwo4.VqSO4Lt() & 4294967295L));
    }

    public static aqA7R nxY6Wnl(float[] fArr, float[] fArr2, boolean[] zArr, float f, float f2) {
        int length = zArr.length;
        float[] fArr3 = new float[length * 2];
        if (length == 0) {
            return new aqA7R(1.0f, 1.0f, fArr3);
        }
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < length; i++) {
            if (zArr[i]) {
                float f5 = fArr[i] + f;
                f3 += (fArr2[i] + f) * f5;
                f4 = Math.max(f4, f5);
            }
        }
        if (f3 <= TimelineKeyframeEngine.ezDzCv6) {
            return new aqA7R(1.0f, 1.0f, fArr3);
        }
        float max = f2 > TimelineKeyframeEngine.ezDzCv6 ? Math.max(f2, f4) : Math.max(f4, (float) Math.ceil((float) Math.sqrt(f3)));
        float f6 = 0.0f;
        float UI_f7 = 0.0f;
        float f8 = 0.0f;
        float Ads_f9 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            if (zArr[i2]) {
                float f10 = fArr[i2] + f;
                float f11 = fArr2[i2] + f;
                if (Ads_f9 > TimelineKeyframeEngine.ezDzCv6 && Ads_f9 + f10 > max) {
                    UI_f7 += f8;
                    f8 = 0.0f;
                    Ads_f9 = 0.0f;
                }
                int i3 = i2 * 2;
                fArr3[i3] = Ads_f9;
                fArr3[i3 + 1] = UI_f7;
                Ads_f9 += f10;
                f8 = Math.max(f8, f11);
                f6 = Math.max(f6, Ads_f9);
            }
        }
        return new aqA7R(Math.max(f6, 1.0f), Math.max(UI_f7 + f8, 1.0f), fArr3);
    }

    public static final long oi1me3gJ(long j) {
        return (ModelVideoImportPipeline.JYycKj(FLGa5.UgSSdblux(j) * 255.0f) & 255) | ((ModelVideoImportPipeline.JYycKj(FLGa5.l844Z(j) * 255.0f) & 255) << 24) | ((ModelVideoImportPipeline.JYycKj(FLGa5.ADIKda(j) * 255.0f) & 255) << 16) | ((ModelVideoImportPipeline.JYycKj(FLGa5.pCMOplmOO(j) * 255.0f) & 255) << 8);
    }

    public static final DzgBfVgY pCMOplmOO(String str, String str2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DzgBfVgY dzgBfVgY = (DzgBfVgY) it.next();
            Object key = dzgBfVgY.getKey();
            str.getClass();
            str2.getClass();
            if (EffectDef_kpF3wsvz.efpUr(key, "fx:" + str + ":" + str2)) {
                return dzgBfVgY;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void qLct9R1Ik(final String str, final String str2, final xIoW1C xiow1c, final A9Yhkhh4I a9Yhkhh4I, final boolean Ads_z, final long j, final boolean z2, final OeH2scV0n oeH2scV0n, final dLG4I dlg4i, final dLG4I dlg4i2, final OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        final OeH2scV0n oeH2scV0n4;
        Integer num;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        int i3;
        int i4;
        int i5;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        A9Yhkhh4I a9Yhkhh4I2;
        bcOBOeMNL bcoboemnl5;
        DataModel_j7erPF j7erpf;
        clnTCv2M clntcv2m;
        Object obj2;
        Object obj3;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        clnTCv2M clntcv2m2;
        int i6;
        int i7;
        int Ads_i8;
        bcOBOeMNL bcoboemnl8;
        boolean z3;
        Object NypfFTf;
        int hashCode;
        int ordinal;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        str.getClass();
        str2.getClass();
        oeH2scV0n.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        a9wpCYS3.tGbU5au(-1087466829);
        int UI_i9 = i | (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS3.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS3.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH) | (a9wpCYS3.HFMOOd6dn(a9Yhkhh4I) ? 2048 : 1024) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 16384 : 8192) | (a9wpCYS3.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS3.pCMOplmOO(z2) ? 1048576 : 524288) | (a9wpCYS3.ADIKda(oeH2scV0n) ? 8388608 : 4194304) | (a9wpCYS3.ADIKda(dlg4i2) ? 536870912 : 268435456);
        int i10 = 390 | (a9wpCYS3.ADIKda(oeH2scV0n3) ? ' ' : (char) 16);
        if (a9wpCYS3.EdgpIq(UI_i9 & 1, ((UI_i9 & 306783379) == 306783378 && (i10 & Token.DOTDOT) == 146) ? false : true)) {
            Context context = (Context) a9wpCYS3.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS3);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS3);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS3);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z2), a9wpCYS3);
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (NypfFTf2 == obj4) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(PuJtk.ADIKda);
                a9wpCYS3.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            if (NypfFTf3 == obj4) {
                NypfFTf3 = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
                a9wpCYS3.IlzY9q(NypfFTf3);
            }
            DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) NypfFTf3;
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (NypfFTf4 == obj4) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS3.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (NypfFTf5 == obj4) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf5;
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == obj4) {
                NypfFTf6 = EffectDef_lpDEzQ097.Nz1TwXGk("");
                a9wpCYS3.IlzY9q(NypfFTf6);
            }
            bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf6;
            Object NypfFTf7 = a9wpCYS3.NypfFTf();
            if (NypfFTf7 == obj4) {
                NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf7);
            }
            bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) NypfFTf7;
            Object NypfFTf8 = a9wpCYS3.NypfFTf();
            if (NypfFTf8 == obj4) {
                NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS3.IlzY9q(NypfFTf8);
            }
            bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) NypfFTf8;
            int i11 = UI_i9 & 7168;
            boolean Ads_z4 = i11 == 2048;
            Object NypfFTf9 = a9wpCYS3.NypfFTf();
            DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) ((Ads_z4 || NypfFTf9 == obj4) ? H6OWkXZ5h.yzolvGg(0, a9wpCYS3) : NypfFTf9);
            Object NypfFTf10 = a9wpCYS3.NypfFTf();
            if (NypfFTf10 == obj4) {
                NypfFTf10 = new UI_b87gYzZ(bcoboemnl10, 18);
                a9wpCYS3.IlzY9q(NypfFTf10);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf10, a9wpCYS3);
            boolean z5 = a9Yhkhh4I != null;
            Boolean valueOf = Boolean.valueOf(z5);
            boolean pCMOplmOO2 = a9wpCYS3.pCMOplmOO(z5);
            Object NypfFTf11 = a9wpCYS3.NypfFTf();
            if (pCMOplmOO2 || NypfFTf11 == obj4) {
                NypfFTf11 = new tWZdrgNAJ(15, z5);
                a9wpCYS3.IlzY9q(NypfFTf11);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(valueOf, (dLG4I) NypfFTf11, a9wpCYS3);
            Integer valueOf2 = Integer.valueOf(rdgezzxe.HFMOOd6dn());
            int i12 = UI_i9 & 896;
            boolean HFMOOd6dn2 = (i11 == 2048) | a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(context) | ((UI_i9 & 14) == 4) | ((UI_i9 & Token.DOT) == 32) | (i12 == 256) | a9wpCYS3.ADIKda(clntcv2m3);
            Object NypfFTf12 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf12 == obj4) {
                num = valueOf2;
                i2 = i11;
                a9wpCYS2 = a9wpCYS3;
                obj = obj4;
                i3 = UI_i9;
                i4 = i12;
                i5 = i10;
                bcoboemnl = nxY6Wnl2;
                bcoboemnl2 = nxY6Wnl3;
                bcoboemnl3 = bcoboemnl11;
                bcoboemnl4 = bcoboemnl12;
                a9Yhkhh4I2 = a9Yhkhh4I;
                wfI3ZeS wfi3zes = new wfI3ZeS(a9Yhkhh4I2, context, str, str2, xiow1c, clntcv2m3, bcoboemnl10, bcoboemnl9, j7erpf2, bcoboemnl13, nxY6Wnl, bcoboemnl3, bcoboemnl4, null);
                bcoboemnl5 = bcoboemnl9;
                j7erpf = j7erpf2;
                clntcv2m = clntcv2m3;
                a9wpCYS2.IlzY9q(wfi3zes);
                NypfFTf12 = wfi3zes;
            } else {
                i2 = i11;
                num = valueOf2;
                a9wpCYS2 = a9wpCYS3;
                i3 = UI_i9;
                clntcv2m = clntcv2m3;
                i4 = i12;
                i5 = i10;
                bcoboemnl5 = bcoboemnl9;
                obj = obj4;
                bcoboemnl = nxY6Wnl2;
                bcoboemnl2 = nxY6Wnl3;
                j7erpf = j7erpf2;
                bcoboemnl3 = bcoboemnl11;
                bcoboemnl4 = bcoboemnl12;
                a9Yhkhh4I2 = a9Yhkhh4I;
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(a9Yhkhh4I2, num, (HZG6iE9) NypfFTf12, a9wpCYS2);
            PuJtk puJtk = (PuJtk) bcoboemnl5.getValue();
            Boolean valueOf3 = Boolean.valueOf(Ads_z);
            VideoView videoView = (VideoView) bcoboemnl14.getValue();
            int i13 = i2;
            int i14 = i3 & 57344;
            bcOBOeMNL bcoboemnl15 = bcoboemnl2;
            bcOBOeMNL bcoboemnl16 = bcoboemnl;
            boolean HFMOOd6dn3 = (i13 == 2048) | (i14 == 16384) | a9wpCYS2.HFMOOd6dn(bcoboemnl15) | a9wpCYS2.HFMOOd6dn(bcoboemnl16);
            Object NypfFTf13 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (NypfFTf13 != obj2) {
                    obj3 = obj2;
                    clntcv2m2 = clntcv2m;
                    bcoboemnl7 = bcoboemnl3;
                    bcoboemnl6 = bcoboemnl4;
                    bcoboemnl8 = bcoboemnl14;
                    i6 = 16384;
                    Ads_i8 = i13;
                    i7 = i14;
                    EffectDef_wMIEmhTEE.nxY6Wnl(puJtk, valueOf3, videoView, (HZG6iE9) NypfFTf13, a9wpCYS2);
                    Long valueOf4 = Long.valueOf(j);
                    z3 = (Ads_i8 != 2048) | (i7 != i6) | ((i3 & 458752) != 131072) | (i4 != 256);
                    NypfFTf = a9wpCYS2.NypfFTf();
                    Object obj5 = obj3;
                    if (!z3 || NypfFTf == obj5) {
                        bcOBOeMNL bcoboemnl17 = bcoboemnl5;
                        bcOBOeMNL bcoboemnl18 = bcoboemnl8;
                        UI_dhx1xDwB dhx1xdwb = new UI_dhx1xDwB(Ads_z, a9Yhkhh4I, j, xiow1c, bcoboemnl17, bcoboemnl18, null);
                        bcoboemnl5 = bcoboemnl17;
                        bcoboemnl8 = bcoboemnl18;
                        a9wpCYS2.IlzY9q(dhx1xdwb);
                        NypfFTf = dhx1xdwb;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf, valueOf4);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                    hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxbs82 = xxxbs8;
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs82);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                    ordinal = ((PuJtk) bcoboemnl5.getValue()).ordinal();
                    if (ordinal != 0) {
                        oeH2scV0n4 = oeH2scV0n3;
                        a9wpCYS3 = a9wpCYS2;
                        a9wpCYS3.rinpGNjq6(-589985615);
                        a9wpCYS3.VqSO4Lt(false);
                    } else if (ordinal == 1) {
                        oeH2scV0n4 = oeH2scV0n3;
                        a9wpCYS3 = a9wpCYS2;
                        a9wpCYS3.rinpGNjq6(-589981276);
                        v1apS(EffectDef_ahYTF0COw.ABtCvv(1381987031, new PoseTrack_aKkBB3WU(oeH2scV0n4, j7erpf), a9wpCYS3), a9wpCYS3, 6);
                        a9wpCYS3.VqSO4Lt(false);
                    } else if (ordinal == 2) {
                        oeH2scV0n4 = oeH2scV0n3;
                        a9wpCYS2.rinpGNjq6(-1108627779);
                        String str3 = (String) bcoboemnl10.getValue();
                        if (str3 == null) {
                            a9wpCYS2.rinpGNjq6(-1108627780);
                            a9wpCYS2.VqSO4Lt(false);
                            a9wpCYS3 = a9wpCYS2;
                        } else {
                            a9wpCYS2.rinpGNjq6(-1108627779);
                            boolean booleanValue = ((Boolean) bcoboemnl7.getValue()).booleanValue();
                            boolean booleanValue2 = ((Boolean) nxY6Wnl4.getValue()).booleanValue();
                            Object NypfFTf14 = a9wpCYS2.NypfFTf();
                            if (NypfFTf14 == obj5) {
                                NypfFTf14 = new UI_b87gYzZ(bcoboemnl8, 19);
                                a9wpCYS2.IlzY9q(NypfFTf14);
                            }
                            dLG4I dlg4i3 = (dLG4I) NypfFTf14;
                            boolean z6 = (i5 & Token.DOT) == 32;
                            Object NypfFTf15 = a9wpCYS2.NypfFTf();
                            if (z6 || NypfFTf15 == obj5) {
                                NypfFTf15 = new GLRender_yfKa3Cq9(20, oeH2scV0n4);
                                a9wpCYS2.IlzY9q(NypfFTf15);
                            }
                            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
                            O6GpiiET(str3, booleanValue, Ads_z, booleanValue2, oeH2scV0n2, dlg4i3, (OeH2scV0n) NypfFTf15, a9wpCYS4, ((i3 >> 6) & 896) | 221184);
                            a9wpCYS3 = a9wpCYS4;
                            a9wpCYS3.VqSO4Lt(false);
                        }
                        a9wpCYS3.VqSO4Lt(false);
                    } else {
                        if (ordinal != 3 && ordinal != 4) {
                            throw lwH0w.UgSSdblux(-589984578, a9wpCYS2, false);
                        }
                        a9wpCYS2.rinpGNjq6(-589935546);
                        oeH2scV0n4 = oeH2scV0n3;
                        v1apS(EffectDef_ahYTF0COw.ABtCvv(1792736217, new PoseTrack_ByU3R(clntcv2m2, rdgezzxe, oeH2scV0n3, bcoboemnl5, bcoboemnl6, bcoboemnl13, 4), a9wpCYS2), a9wpCYS2, 6);
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS3 = a9wpCYS2;
                    }
                    a9wpCYS3.VqSO4Lt(true);
                }
            }
            obj3 = obj2;
            clntcv2m2 = clntcv2m;
            bcoboemnl7 = bcoboemnl3;
            bcoboemnl6 = bcoboemnl4;
            bcoboemnl8 = bcoboemnl14;
            Ads_i8 = i13;
            i6 = 16384;
            i7 = i14;
            UI_YF5eN yF5eN = new UI_YF5eN(a9Yhkhh4I2, Ads_z, bcoboemnl5, bcoboemnl8, bcoboemnl15, bcoboemnl16, null);
            a9wpCYS2.IlzY9q(yF5eN);
            NypfFTf13 = yF5eN;
            EffectDef_wMIEmhTEE.nxY6Wnl(puJtk, valueOf3, videoView, (HZG6iE9) NypfFTf13, a9wpCYS2);
            Long valueOf42 = Long.valueOf(j);
            if (i7 != i6) {
            }
            z3 = (Ads_i8 != 2048) | (i7 != i6) | ((i3 & 458752) != 131072) | (i4 != 256);
            NypfFTf = a9wpCYS2.NypfFTf();
            Object obj52 = obj3;
            if (!z3) {
            }
            bcOBOeMNL bcoboemnl172 = bcoboemnl5;
            bcOBOeMNL bcoboemnl182 = bcoboemnl8;
            UI_dhx1xDwB dhx1xdwb2 = new UI_dhx1xDwB(Ads_z, a9Yhkhh4I, j, xiow1c, bcoboemnl172, bcoboemnl182, null);
            bcoboemnl5 = bcoboemnl172;
            bcoboemnl8 = bcoboemnl182;
            a9wpCYS2.IlzY9q(dhx1xdwb2);
            NypfFTf = dhx1xdwb2;
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf, valueOf42);
            BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg22 = a9wpCYS2.yzolvGg();
            xxxbs82 = xxxbs8;
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs82);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg22);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
            ordinal = ((PuJtk) bcoboemnl5.getValue()).ordinal();
            if (ordinal != 0) {
            }
            a9wpCYS3.VqSO4Lt(true);
        } else {
            xxxbs82 = xxxbs8;
            oeH2scV0n4 = oeH2scV0n3;
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(str, str2, xiow1c, a9Yhkhh4I, Ads_z, j, z2, oeH2scV0n, dlg4i, dlg4i2, oeH2scV0n2, oeH2scV0n4, xxxbs82, i) { // from class: Se8NaVW
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ A9Yhkhh4I ETXmI;
                public final /* synthetic */ OeH2scV0n K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ xxxBs8 O6GpiiET;
                public final /* synthetic */ xIoW1C QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ OeH2scV0n rGxYDgGQl;
                public final /* synthetic */ OeH2scV0n rj2oTU;
                public final /* synthetic */ boolean wZgCypW;
                public final /* synthetic */ boolean yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                    EffectDef_dw.qLct9R1Ik(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, (PoseTrack_A9wpCYS) obj6, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final PKZt48 rDKpR1() {
        PKZt48 pKZt48 = rGxYDgGQl;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ContentPaste", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(-4.18f);
        ol8hshfc.ul9uLJUM(14.4f, 0.84f, 13.3f, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.l844Z(-1.3f, TimelineKeyframeEngine.ezDzCv6, -2.4f, 0.84f, -2.82f, 2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 2.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.LyrUgTu(16.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(14.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.pCMOplmOO(21.0f, 4.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 2.0f);
        ol8hshfc.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 0.45f, 1.0f, 1.0f);
        ol8hshfc.ETXmI(-0.45f, 1.0f, -1.0f, 1.0f);
        ol8hshfc.ETXmI(-1.0f, -0.45f, -1.0f, -1.0f);
        ol8hshfc.ETXmI(0.45f, -1.0f, 1.0f, -1.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 20.0f);
        ol8hshfc.pCMOplmOO(5.0f, 20.0f);
        ol8hshfc.pCMOplmOO(5.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(3.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 10.0f, 17.0f, 4.0f, 2.0f);
        ol8hshfc.LyrUgTu(16.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rGxYDgGQl = whjgU2;
        return whjgU2;
    }

    public static final void rGxYDgGQl(String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-403182413);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | (a9wpCYS2.ADIKda(oeH2scV0n) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(10.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
            boolean Ads_z = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new GLRender_yfKa3Cq9(23, oeH2scV0n);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 18.0f, 9.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Og92nK5(str, oeH2scV0n, i, 0);
        }
    }

    public static final Object rinpGNjq6(URTwCe9Pt uRTwCe9Pt) {
        Object AAWjF6fH2 = uRTwCe9Pt.AAWjF6fH(LyrUgTu, 0);
        AAWjF6fH2.getClass();
        return AAWjF6fH2;
    }

    public static final void rj2oTU(prLbgvk prlbgvk, Object obj, int i, Object obj2, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(1439843069);
        int i3 = (a9wpCYS.HFMOOd6dn(prlbgvk) ? 4 : 2) | i2 | (a9wpCYS.HFMOOd6dn(obj) ? 32 : 16) | (a9wpCYS.l844Z(i) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(obj2) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            ((oj5H9Ng) obj).whjgU(obj2, EffectDef_ahYTF0COw.ABtCvv(980966366, new B9OZjIZ(i, prlbgvk, obj2), a9wpCYS), a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_p5pMSR(prlbgvk, obj, i, obj2, i2, 14);
        }
    }

    public static final Object tGbU5au(URTwCe9Pt uRTwCe9Pt, Object obj) {
        if (obj == null) {
            obj = rinpGNjq6(uRTwCe9Pt);
        }
        if (obj == 0) {
            return yzolvGg;
        }
        if (obj instanceof Integer) {
            return uRTwCe9Pt.AAWjF6fH(K9OlLG, new yBbXizK9(((Number) obj).intValue(), uRTwCe9Pt));
        }
        Analytics_hLre3N.K9OlLG();
        return null;
    }

    public static final xxxBs8 u7AVZt5(xxxBs8 xxxbs8) {
        return androidx.compose.ui.graphics.MediaCodec_X5PRUel.ezDzCv6(xxxbs8, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 520191);
    }

    public static SM6IXxI udFZ2CUi(int i, int i2, long j, int i3, boolean Ads_z, List list) {
        DataModel_yluye VIhQS3 = EffectDef_AzTh91e.VIhQS3(j, i, i2);
        int intValue = ((Number) VIhQS3.ADIKda).intValue();
        int intValue2 = ((Number) VIhQS3.AAWjF6fH).intValue();
        long j2 = j / 4;
        if (Ads_z) {
            Iterator it = oq9Xze3p.w1oFEcp8(4, 2).iterator();
            while (it.hasNext()) {
                int intValue3 = ((Number) it.next()).intValue();
                SM6IXxI sM6IXxI = new SM6IXxI(intValue, intValue2, intValue3, 8);
                if (i3 >= intValue3 && list.contains(Integer.valueOf(intValue3)) && sM6IXxI.f6rOkeW() <= j2) {
                    return sM6IXxI;
                }
            }
            SM6IXxI sM6IXxI2 = new SM6IXxI(intValue, intValue2, 0, 4);
            if (sM6IXxI2.f6rOkeW() <= j2) {
                return sM6IXxI2;
            }
        }
        return new SM6IXxI(intValue, intValue2, 0, 12);
    }

    public static final void ul9uLJUM(Graphics_d1CbL d1cbl, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        bcOBOeMNL bcoboemnl;
        Graphics_d1CbL d1cbl2 = d1cbl;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(-1878963443);
        int i2 = i | (a9wpCYS2.ADIKda(d1cbl2) ? 4 : 2);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(d1cbl2);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == ss1Var) {
                Bitmap bitmap = d1cbl2.f6rOkeW;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int[] iArr = new int[width * height];
                d1cbl2.whjgU(width, height, width, iArr);
                QgeyWli qgeyWli = new QgeyWli(width, iArr);
                a9wpCYS2.IlzY9q(qgeyWli);
                NypfFTf = qgeyWli;
            }
            QgeyWli qgeyWli2 = (QgeyWli) NypfFTf;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(new dHReQ(0, 0));
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf3;
            GXIrryl0 gXIrryl0 = (GXIrryl0) bcoboemnl2.getValue();
            FLGa5 fLGa5 = gXIrryl0 != null ? new FLGa5(l844Z(d1cbl2, qgeyWli2, bcoboemnl3, gXIrryl0.f6rOkeW)) : null;
            FillElement fillElement = K1RHrz.ezDzCv6;
            boolean ADIKda2 = a9wpCYS2.ADIKda(d1cbl2) | a9wpCYS2.ADIKda(qgeyWli2);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf4 == ss1Var) {
                bcoboemnl = bcoboemnl2;
                PoseTrack_ZxLEdimD zxLEdimD = new PoseTrack_ZxLEdimD(bcoboemnl3, bcoboemnl, dlg4i, d1cbl2, qgeyWli2, 0);
                bcoboemnl3 = bcoboemnl3;
                d1cbl2 = d1cbl2;
                a9wpCYS2.IlzY9q(zxLEdimD);
                NypfFTf4 = zxLEdimD;
            } else {
                bcoboemnl = bcoboemnl2;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(fillElement, d1cbl2, (PointerInputEventHandler) NypfFTf4);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            boolean ADIKda3 = a9wpCYS2.ADIKda(d1cbl2);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf5 == ss1Var) {
                NypfFTf5 = new M6ZM7EjC(14, d1cbl2, bcoboemnl3, bcoboemnl);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf5, a9wpCYS2, 6);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.AAWjF6fH, EffectDef_vg0.l844Z), 12.0f, 10.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, rn7KVJ, a9wpCYS2, 54);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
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
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(ag92vGOx1, 22.0f), fLGa5 != null ? fLGa5.f6rOkeW : FLGa5.ezDzCv6, kw71SC.whjgU(5.0f)), a9wpCYS2, 0);
            PoseTrack_SOH0xex.whjgU(fLGa5 != null ? AudioDecodeAAC_Merged.v1apS("#%06X", Integer.valueOf(((int) oi1me3gJ(fLGa5.f6rOkeW)) & 16777215)) : clntcv2m.ZQSUo5(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            EffectDef_q6Jrxn.yzolvGg(oeH2scV0n, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1983015244, new VCIQp(21, clntcv2m), a9wpCYS2), a9wpCYS2, 805306374, 510);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_HJB2i4((Object) d1cbl, (Object) dlg4i, oeH2scV0n, i, 21);
        }
    }

    public static final void v1apS(PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1794127940);
        int i2 = 6;
        if (a9wpCYS.EdgpIq(i & 1, (i & 3) != 2)) {
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6, XcKdE5p6S.UhKhm3qDn, EffectDef_vg0.l844Z);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new p92iyYP(5);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 UgSSdblux2 = androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(whjgU2, fz3a4Var, null, false, null, (OeH2scV0n) NypfFTf2, 28);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS, 48);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            i5TUgJER.invoke(a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_YdwKNi(i, i2, i5TUgJER);
        }
    }

    public static String vm8bbaTX(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":rot");
    }

    public static String vnhhF08tq(String str) {
        String substring;
        int rinpGNjq6;
        str.getClass();
        if (str.startsWith("pin:") && (rinpGNjq6 = FrFCZD.rinpGNjq6((substring = str.substring(4)), ':', 0, false, 6)) > 0) {
            return substring.substring(0, rinpGNjq6);
        }
        return null;
    }

    public static String w1oFEcp8(String str) {
        return x81uH1X.ETXmI(str, "pin:", str, ":pos.x");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x044b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JOblZ5v8 wDcZsq(String str, HyAptSK hyAptSK, r6tv99dhV r6tv99dhv, BiWD0 biWD0, LeA3oG leA3oG, N1fObMQ n1fObMQ, long j, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, dLG4I dlg4i, dLG4I dlg4i2, UI_un0 un0Var) {
        List<ka4UsLT1M> list;
        ArrayList arrayList;
        int i;
        LinkedHashMap linkedHashMap;
        DataModel_yluye yluyeVar;
        uPO8W l844Z2;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap3;
        String str2;
        ArrayList arrayList3;
        int i2;
        ObpsH obpsH;
        wu9T8MQ wu9t8mq;
        wu9T8MQ wu9t8mq2;
        FNAX0rFvI fNAX0rFvI;
        ObpsH obpsH2;
        Set set;
        HyAptSK hyAptSK2 = hyAptSK;
        leA3oG.getClass();
        n1fObMQ.getClass();
        hZG6iE9.getClass();
        hZG6iE92.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        List list2 = EffectDef_X5eGk7w.f6rOkeW;
        ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
        if (whjgU2 == null) {
            return JOblZ5v8.HFMOOd6dn;
        }
        Set set2 = whjgU2.YjE2wtb2;
        Set set3 = whjgU2.wG8XtF;
        List list3 = whjgU2.ul9uLJUM;
        List list4 = whjgU2.ETXmI;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : list4) {
            ka4UsLT1M ka4uslt1m = (ka4UsLT1M) obj;
            ka4uslt1m.getClass();
            if (wG8XtF(whjgU2, hyAptSK2, ka4uslt1m.ADIKda, ka4uslt1m.AAWjF6fH, 0)) {
                arrayList4.add(obj);
            }
        }
        Collection oi1me3gJ = kD6XDyk.oi1me3gJ(BVWVeKmIb.veVFw0SX(arrayList4));
        if (oi1me3gJ.isEmpty()) {
            list = BVWVeKmIb.ChGta(list4);
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : list4) {
                if (!oi1me3gJ.contains(obj2)) {
                    arrayList5.add(obj2);
                }
            }
            list = arrayList5;
        }
        ArrayList arrayList6 = new ArrayList();
        for (ka4UsLT1M ka4uslt1m2 : list) {
            kD6XDyk.rinpGNjq6(vgE25n5N.krCyMP(new uPO8W[]{whjgU2.l844Z(ka4uslt1m2.whjgU), whjgU2.l844Z(ka4uslt1m2.ezDzCv6), whjgU2.l844Z(ka4uslt1m2.ul9uLJUM)}), arrayList6);
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : list3) {
            uPO8W upo8w = (uPO8W) obj3;
            if (!set3.contains(upo8w.f6rOkeW) && !set2.contains(upo8w.f6rOkeW) && YjE2wtb2(whjgU2, hyAptSK2, upo8w, 0)) {
                arrayList7.add(obj3);
            }
        }
        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
        int i3 = 0;
        for (int size = arrayList7.size(); i3 < size; size = size) {
            ObpsH obpsH3 = whjgU2;
            ArrayList arrayList9 = arrayList8;
            arrayList9.add(new wu9T8MQ(hyAptSK2, (uPO8W) arrayList7.get(i3), dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92));
            arrayList8 = arrayList9;
            i3++;
            whjgU2 = obpsH3;
            set2 = set2;
            list3 = list3;
            arrayList4 = arrayList4;
            arrayList6 = arrayList6;
            arrayList7 = arrayList7;
            set3 = set3;
        }
        Set set4 = set2;
        Set set5 = set3;
        ArrayList arrayList10 = arrayList4;
        ArrayList arrayList11 = arrayList6;
        ObpsH obpsH4 = whjgU2;
        ArrayList arrayList12 = arrayList8;
        ArrayList arrayList13 = new ArrayList();
        for (Object obj4 : list3) {
            uPO8W upo8w2 = (uPO8W) obj4;
            Set set6 = set5;
            if (set6.contains(upo8w2.f6rOkeW)) {
                obpsH2 = obpsH4;
                set = set4;
            } else {
                set = set4;
                if (set.contains(upo8w2.f6rOkeW)) {
                    obpsH2 = obpsH4;
                } else {
                    obpsH2 = obpsH4;
                    if (!YjE2wtb2(obpsH2, hyAptSK2, upo8w2, 0)) {
                        arrayList13.add(obj4);
                    }
                    obpsH4 = obpsH2;
                    set5 = set6;
                    set4 = set;
                }
            }
            obpsH4 = obpsH2;
            set5 = set6;
            set4 = set;
        }
        ObpsH obpsH5 = obpsH4;
        int i4 = 0;
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList11, arrayList13);
        int i5 = 10;
        ArrayList arrayList14 = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
        int size2 = UwABhz.size();
        int i6 = 0;
        while (i6 < size2) {
            ArrayList arrayList15 = arrayList12;
            ArrayList arrayList16 = arrayList14;
            arrayList16.add(new wu9T8MQ(hyAptSK2, (uPO8W) UwABhz.get(i6), dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92));
            hyAptSK2 = hyAptSK;
            arrayList14 = arrayList16;
            i6++;
            arrayList12 = arrayList15;
            UwABhz = UwABhz;
            obpsH5 = obpsH5;
            size2 = size2;
            i4 = i4;
            i5 = 10;
        }
        int i7 = i5;
        ObpsH obpsH6 = obpsH5;
        int Ads_i8 = i4;
        ArrayList arrayList17 = arrayList12;
        ArrayList arrayList18 = arrayList10;
        ArrayList arrayList19 = arrayList14;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList18, i7));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv);
        int size3 = arrayList18.size();
        int UI_i9 = Ads_i8;
        while (UI_i9 < size3) {
            int i10 = UI_i9 + 1;
            ka4UsLT1M ka4uslt1m3 = (ka4UsLT1M) arrayList18.get(UI_i9);
            String str3 = ka4uslt1m3.f6rOkeW;
            ObpsH obpsH7 = obpsH6;
            ArrayList krCyMP = vgE25n5N.krCyMP(new uPO8W[]{obpsH7.l844Z(ka4uslt1m3.whjgU), obpsH7.l844Z(ka4uslt1m3.ezDzCv6), obpsH7.l844Z(ka4uslt1m3.ul9uLJUM)});
            ArrayList arrayList20 = new ArrayList(vughN.nRQYckxJL(krCyMP, i7));
            int size4 = krCyMP.size();
            int i11 = Ads_i8;
            while (i11 < size4) {
                ArrayList arrayList21 = arrayList19;
                ArrayList arrayList22 = arrayList20;
                arrayList22.add(new wu9T8MQ(hyAptSK, (uPO8W) krCyMP.get(i11), dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92));
                arrayList20 = arrayList22;
                i11++;
                arrayList19 = arrayList21;
                arrayList18 = arrayList18;
                obpsH7 = obpsH7;
                size3 = size3;
                krCyMP = krCyMP;
                linkedHashMap4 = linkedHashMap4;
                size4 = size4;
                str3 = str3;
            }
            ObpsH obpsH8 = obpsH7;
            linkedHashMap4.put(str3, arrayList20);
            UI_i9 = i10;
            arrayList19 = arrayList19;
            arrayList18 = arrayList18;
            obpsH6 = obpsH8;
            i7 = 10;
        }
        ObpsH obpsH9 = obpsH6;
        ArrayList arrayList23 = arrayList19;
        ObpsH obpsH10 = obpsH9;
        ArrayList arrayList24 = arrayList18;
        LinkedHashMap linkedHashMap5 = linkedHashMap4;
        List<sXAlE8> list5 = obpsH10.yzolvGg;
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(list5, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(ABtCvv2);
        for (sXAlE8 sxale8 : list5) {
            String str4 = sxale8.f6rOkeW;
            ArrayList arrayList25 = sxale8.whjgU;
            ArrayList arrayList26 = new ArrayList();
            int size5 = arrayList25.size();
            int i12 = Ads_i8;
            while (i12 < size5) {
                int i13 = i12 + 1;
                QcOOs86gz qcOOs86gz = (QcOOs86gz) arrayList25.get(i12);
                uPO8W l844Z3 = obpsH10.l844Z(qcOOs86gz.f6rOkeW);
                if (l844Z3 == null || (l844Z2 = obpsH10.l844Z(qcOOs86gz.whjgU)) == null) {
                    linkedHashMap2 = linkedHashMap5;
                    arrayList2 = arrayList25;
                    linkedHashMap3 = linkedHashMap6;
                    str2 = str4;
                    arrayList3 = arrayList26;
                    i2 = size5;
                    obpsH = obpsH10;
                    fNAX0rFvI = null;
                } else {
                    linkedHashMap2 = linkedHashMap5;
                    arrayList2 = arrayList25;
                    linkedHashMap3 = linkedHashMap6;
                    str2 = str4;
                    arrayList3 = arrayList26;
                    i2 = size5;
                    ObpsH obpsH11 = obpsH10;
                    wu9T8MQ wu9t8mq3 = new wu9T8MQ(hyAptSK, l844Z3, dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92);
                    wu9T8MQ wu9t8mq4 = new wu9T8MQ(hyAptSK, l844Z2, dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92);
                    String str5 = qcOOs86gz.ezDzCv6;
                    if (str5 != null) {
                        uPO8W l844Z4 = obpsH11.l844Z(str5);
                        if (l844Z4 != null) {
                            obpsH = obpsH11;
                            wu9t8mq = wu9t8mq4;
                            wu9t8mq2 = new wu9T8MQ(hyAptSK, l844Z4, dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92);
                            fNAX0rFvI = new FNAX0rFvI(wu9t8mq3, wu9t8mq, wu9t8mq2);
                        } else {
                            obpsH = obpsH11;
                        }
                    } else {
                        obpsH = obpsH11;
                    }
                    wu9t8mq = wu9t8mq4;
                    wu9t8mq2 = null;
                    fNAX0rFvI = new FNAX0rFvI(wu9t8mq3, wu9t8mq, wu9t8mq2);
                }
                ArrayList arrayList27 = arrayList3;
                if (fNAX0rFvI != null) {
                    arrayList27.add(fNAX0rFvI);
                }
                arrayList26 = arrayList27;
                i12 = i13;
                obpsH10 = obpsH;
                arrayList25 = arrayList2;
                size5 = i2;
                linkedHashMap5 = linkedHashMap2;
                linkedHashMap6 = linkedHashMap3;
                str4 = str2;
            }
            LinkedHashMap linkedHashMap7 = linkedHashMap6;
            linkedHashMap7.put(str4, new NXTPZLloP(arrayList26));
            linkedHashMap6 = linkedHashMap7;
            obpsH10 = obpsH10;
            linkedHashMap5 = linkedHashMap5;
        }
        LinkedHashMap linkedHashMap8 = linkedHashMap5;
        ObpsH obpsH12 = obpsH10;
        LinkedHashMap linkedHashMap9 = linkedHashMap6;
        ArrayList arrayList28 = new ArrayList();
        int size6 = arrayList24.size();
        int i14 = Ads_i8;
        while (i14 < size6) {
            ArrayList arrayList29 = arrayList24;
            int i15 = i14 + 1;
            ka4UsLT1M ka4uslt1m4 = (ka4UsLT1M) arrayList29.get(i14);
            String str6 = ka4uslt1m4.l844Z;
            if (str6 != null) {
                ObpsH obpsH13 = obpsH12;
                uPO8W l844Z5 = obpsH13.l844Z(str6);
                if (l844Z5 == null) {
                    obpsH12 = obpsH13;
                } else {
                    i = size6;
                    arrayList24 = arrayList29;
                    obpsH12 = obpsH13;
                    arrayList = arrayList28;
                    linkedHashMap = linkedHashMap9;
                    yluyeVar = new DataModel_yluye(ka4uslt1m4.f6rOkeW, new wu9T8MQ(hyAptSK, l844Z5, dlg4i, un0Var, biWD0, str, n1fObMQ, dlg4i2, r6tv99dhv, leA3oG, j, hZG6iE9, hZG6iE92));
                    ArrayList arrayList30 = arrayList;
                    if (yluyeVar == null) {
                        arrayList30.add(yluyeVar);
                    }
                    arrayList28 = arrayList30;
                    i14 = i15;
                    size6 = i;
                    linkedHashMap9 = linkedHashMap;
                }
            }
            arrayList = arrayList28;
            i = size6;
            arrayList24 = arrayList29;
            linkedHashMap = linkedHashMap9;
            yluyeVar = null;
            ArrayList arrayList302 = arrayList;
            if (yluyeVar == null) {
            }
            arrayList28 = arrayList302;
            i14 = i15;
            size6 = i;
            linkedHashMap9 = linkedHashMap;
        }
        return new JOblZ5v8(arrayList17, linkedHashMap8, linkedHashMap9, P70L5.M2b6zB(arrayList28), arrayList23);
    }

    public static final boolean wG8XtF(ObpsH obpsH, HyAptSK hyAptSK, String str, Set set, int i) {
        uPO8W l844Z2;
        if (str != null && (l844Z2 = obpsH.l844Z(str)) != null && l844Z2.HFMOOd6dn == wecL2D87.CHOICE) {
            Float f = (Float) hyAptSK.ul9uLJUM.get(l844Z2.f6rOkeW);
            if (!set.contains(Integer.valueOf(ModelVideoImportPipeline.JYycKj(f != null ? f.floatValue() : l844Z2.ezDzCv6)))) {
                return false;
            }
            if (i < 8 && !YjE2wtb2(obpsH, hyAptSK, l844Z2, i + 1)) {
                return false;
            }
        }
        return true;
    }

    public static final int wZgCypW(int i, int i2, bcOBOeMNL bcoboemnl) {
        ViP2EXHg viP2EXHg;
        if (i2 == 0 || (viP2EXHg = (ViP2EXHg) BVWVeKmIb.rhcemTaC((List) bcoboemnl.getValue(), i)) == null) {
            return 0;
        }
        int i3 = viP2EXHg.whjgU;
        long j = i2;
        yLL1s yll1s = viP2EXHg.ezDzCv6;
        int BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE(i3 + j, yll1s.ADIKda, yll1s.AAWjF6fH);
        viP2EXHg.ul9uLJUM.invoke(Integer.valueOf(BeCsUfuE));
        return BeCsUfuE - i3;
    }

    public static final void whjgU(boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(121938837);
        int i2 = i | (a9wpCYS2.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z = kYyJL6z(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(8.0f)), kw71SC.whjgU(8.0f));
            boolean z3 = (i2 & Token.DOT) == 32;
            int i3 = i2 & 14;
            boolean Ads_z4 = (i3 == 4) | z3;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (Ads_z4 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new QVZ6rHbb6(0, dlg4i, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z, false, null, null, (OeH2scV0n) NypfFTf, 15), 12.0f, 8.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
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
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, layoutWeightElement);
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
            PoseTrack_SOH0xex.whjgU(clntcv2m.l7NM2r(), null, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
            PoseTrack_SOH0xex.whjgU(clntcv2m.NypfFTf(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            z2 = Ads_z;
            EffectDef_p54LN8d.ul9uLJUM(i3, a9wpCYS2, z2);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            z2 = Ads_z;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new hIGUDEr(z2, dlg4i, i, 0);
        }
    }

    public static final String yzolvGg(int i) {
        String str;
        if (i >= 0) {
            str = "+";
        } else {
            i = -i;
            str = "−";
        }
        return lwH0w.pCMOplmOO(i, str);
    }
}
