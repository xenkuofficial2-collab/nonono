package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.VideoView;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_iPX7E8r;
import androidx.compose.foundation.selection.BJ6if9D7;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.export.ExportCacheManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.InputStream;
import java.Ads_io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_wMIEmhTEE {
    public static final WorkMgr_w0 AAWjF6fH;
    public static final WorkMgr_w0 ADIKda;
    public static final WorkMgr_w0 ETXmI;
    public static final WorkMgr_w0 HFMOOd6dn;
    public static PKZt48 JDp16;
    public static final WorkMgr_w0 K9OlLG;
    public static final WorkMgr_w0 LjzdkTaiR;
    public static final WorkMgr_w0 LyrUgTu;
    public static final WorkMgr_w0 O6GpiiET;
    public static final WorkMgr_w0 QVd7WzeM;
    public static final WorkMgr_w0 UgSSdblux;
    public static final WorkMgr_w0 VqSO4Lt;
    public static PKZt48 YjE2wtb2;
    public static final WorkMgr_w0 kYyJL6z;
    public static final WorkMgr_w0 l844Z;
    public static final WorkMgr_w0 pCMOplmOO;
    public static final WorkMgr_w0 qLct9R1Ik;
    public static PKZt48 rDKpR1;
    public static final WorkMgr_w0 rGxYDgGQl;
    public static final WorkMgr_w0 rj2oTU;
    public static final WorkMgr_w0 u7AVZt5;
    public static final WorkMgr_w0 v1apS;
    public static PKZt48 wDcZsq;
    public static PKZt48 wG8XtF;
    public static final WorkMgr_w0 wZgCypW;
    public static final WorkMgr_w0 yzolvGg;
    public static final float[] f6rOkeW = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public static final HSWWpyqj whjgU = new HSWWpyqj();
    public static final StackTraceElement[] ezDzCv6 = new StackTraceElement[0];
    public static final ii4P44R ul9uLJUM = new ii4P44R(0, new long[0], new Object[0]);
    public static final MLInfer_p40 nccOKIk2y = new MLInfer_p40(22);
    public static final int[] efpUr = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    static {
        String str = "";
        int i = 4;
        int i2 = 20;
        l844Z = new WorkMgr_w0("gads:afs:csa:experiment_id", str, i, i2);
        UgSSdblux = new WorkMgr_w0("gads:app_index:experiment_id", str, i, i2);
        HFMOOd6dn = new WorkMgr_w0("gads:block_autoclicks_experiment_id", str, i, i2);
        pCMOplmOO = new WorkMgr_w0("gads:sdk_core_experiment_id", str, i, i2);
        ADIKda = new WorkMgr_w0("gads:spam_app_context:experiment_id", str, i, i2);
        AAWjF6fH = new WorkMgr_w0("gads:temporary_experiment_id:1", str, i, i2);
        QVd7WzeM = new WorkMgr_w0("gads:temporary_experiment_id:10", str, i, i2);
        ETXmI = new WorkMgr_w0("gads:temporary_experiment_id:11", str, i, i2);
        yzolvGg = new WorkMgr_w0("gads:temporary_experiment_id:12", str, i, i2);
        LyrUgTu = new WorkMgr_w0("gads:temporary_experiment_id:13", str, i, i2);
        wZgCypW = new WorkMgr_w0("gads:temporary_experiment_id:14", str, i, i2);
        K9OlLG = new WorkMgr_w0("gads:temporary_experiment_id:15", str, i, i2);
        VqSO4Lt = new WorkMgr_w0("gads:temporary_experiment_id:2", str, i, i2);
        qLct9R1Ik = new WorkMgr_w0("gads:temporary_experiment_id:3", str, i, i2);
        rj2oTU = new WorkMgr_w0("gads:temporary_experiment_id:4", str, i, i2);
        rGxYDgGQl = new WorkMgr_w0("gads:temporary_experiment_id:5", str, i, i2);
        O6GpiiET = new WorkMgr_w0("gads:temporary_experiment_id:6", str, i, i2);
        v1apS = new WorkMgr_w0("gads:temporary_experiment_id:7", str, i, i2);
        LjzdkTaiR = new WorkMgr_w0("gads:temporary_experiment_id:8", str, i, i2);
        kYyJL6z = new WorkMgr_w0("gads:temporary_experiment_id:9", str, i, i2);
        u7AVZt5 = new WorkMgr_w0("gads:corewebview:experiment_id", str, i, i2);
    }

    public static final void A05T2PMh(String str, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        xxxBs8 xxxbs82;
        int i3;
        xxxBs8 xxxbs83;
        a9wpCYS.tGbU5au(1691730336);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            xxxbs82 = xxxbs8;
        } else {
            xxxbs82 = xxxbs8;
            i3 = i4 | (a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16);
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            xxxBs8 xxxbs84 = i5 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            PoseTrack_SOH0xex.whjgU(upperCase, xxxbs84, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, EffectDef_swMCD5Wa.kYyJL6z(1), null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & Token.DOT) | 102261120, 0, 261800);
            xxxbs83 = xxxbs84;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs83 = xxxbs82;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new d4EhmVL6r(str, xxxbs83, i, i2, 1);
        }
    }

    public static final void AAWjF6fH(Object[] objArr, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS) {
        boolean Ads_z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            Ads_z |= a9wpCYS.HFMOOd6dn(obj);
        }
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
            a9wpCYS.IlzY9q(new PRbpKfl(dlg4i));
        }
    }

    public static final void ABtCvv(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1054575128);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            A05T2PMh(str, null, a9wpCYS, i2 & 14, 2);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(Ag92vGOx1.f6rOkeW, 8.0f));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_skLZXB(str, i, 17);
        }
    }

    public static final void ADIKda(Object obj, Object obj2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS) {
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new PRbpKfl(dlg4i);
            a9wpCYS.IlzY9q(NypfFTf);
        }
    }

    public static final void BeCsUfuE(NCJVZmqK nCJVZmqK, dLG4I dlg4i, OeH2scV0n oeH2scV0n, V7NJtcpjE v7NJtcpjE, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        float f;
        nCJVZmqK.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(183783764);
        int i3 = i | (a9wpCYS.HFMOOd6dn(nCJVZmqK) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(v7NJtcpjE) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            i54hsDt QVd7WzeM2 = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            int tbvUv = rIs4oPKOG.tbvUv(4.0f);
            int tbvUv2 = rIs4oPKOG.tbvUv(8.0f);
            int tbvUv3 = rIs4oPKOG.tbvUv(16.0f);
            WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
            int max = Math.max(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).l844Z.l844Z().ul9uLJUM, PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).ul9uLJUM.l844Z().ul9uLJUM);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = H6OWkXZ5h.yzolvGg(Integer.MAX_VALUE, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) NypfFTf2;
            boolean l844Z2 = a9wpCYS.l844Z(tbvUv) | a9wpCYS.l844Z(tbvUv2) | a9wpCYS.l844Z(tbvUv3) | a9wpCYS.l844Z(max);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf3 == ss1Var) {
                i2 = Integer.MAX_VALUE;
                NypfFTf3 = new KBPp3(tbvUv, tbvUv2, tbvUv3, max, new Graphics_LOUczobE(rdgezzxe, 20, rdgezzxe2));
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                i2 = Integer.MAX_VALUE;
            }
            KBPp3 kBPp3 = (KBPp3) NypfFTf3;
            if (rdgezzxe2.HFMOOd6dn() == i2) {
                f = Float.POSITIVE_INFINITY;
            } else {
                zoc2E zoc2e = new zoc2E(rIs4oPKOG.UhKhm3qDn(rdgezzxe2.HFMOOd6dn()) - 6.0f);
                zoc2E zoc2e2 = new zoc2E(80.0f);
                if (zoc2e.compareTo(zoc2e2) < 0) {
                    zoc2e = zoc2e2;
                }
                f = zoc2e.ADIKda;
            }
            PoseTrack_M5fnhTK.f6rOkeW(kBPp3, oeH2scV0n, new Eq1ja(14, true), EffectDef_ahYTF0COw.ABtCvv(-1178035470, new PoseTrack_zNOKuDf(f, QVd7WzeM2, rdgezzxe, v7NJtcpjE, clntcv2m, nCJVZmqK, dlg4i), a9wpCYS), a9wpCYS, 3504, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_bERKTYS2P(nCJVZmqK, dlg4i, oeH2scV0n, v7NJtcpjE, i, 12);
        }
    }

    public static final String CaRhJh1(float f) {
        int JYycKj = ModelVideoImportPipeline.JYycKj(f * 10.0f);
        if (JYycKj < 0) {
            JYycKj = 0;
        }
        return (JYycKj / 10) + "." + (JYycKj % 10);
    }

    public static final long DVehOvVpO(MediaCodec_iPX7E8r ipx7e8r, float f, float f2, PoseTrack_A9wpCYS a9wpCYS) {
        zoc2E zoc2e = new zoc2E(((Configuration) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.f6rOkeW)).screenHeightDp * 0.5f);
        zoc2E zoc2e2 = new zoc2E(520.0f);
        if (zoc2e.compareTo(zoc2e2) > 0) {
            zoc2e = zoc2e2;
        }
        boolean ezDzCv62 = uj7tU9.ezDzCv6(ipx7e8r.whjgU);
        float f3 = zoc2e.ADIKda;
        Comparable BeCsUfuE = Timeline_vOY1MgJ.BeCsUfuE(new zoc2E(ezDzCv62 ? ipx7e8r.whjgU() - f2 : f3), new zoc2E(f3));
        zoc2E zoc2e3 = new zoc2E(TimelineKeyframeEngine.ezDzCv6);
        if (((zoc2E) BeCsUfuE).compareTo(zoc2e3) < 0) {
            BeCsUfuE = zoc2e3;
        }
        float f4 = ((zoc2E) BeCsUfuE).ADIKda;
        Float valueOf = Float.valueOf(f);
        if (f <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
        return Float.compare(ipx7e8r.ezDzCv6() / floatValue, f4) <= 0 ? EffectDef_ahYTF0COw.ezDzCv6(ipx7e8r.ezDzCv6(), ipx7e8r.ezDzCv6() / floatValue) : EffectDef_ahYTF0COw.ezDzCv6(floatValue * f4, f4);
    }

    public static final void DeqBrqJkz(Object obj, Object obj2, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(NypfFTf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:225:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0733  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(final String str, final String str2, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final xIoW1C xiow1c, final long j, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        bcOBOeMNL bcoboemnl;
        Skjdi skjdi;
        Object obj;
        int i2;
        Object obj2;
        Object obj3;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        Skjdi skjdi2;
        int i3;
        int i4;
        long j2;
        Context context;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        int i5;
        Object[] objArr;
        bcOBOeMNL bcoboemnl7;
        bcOBOeMNL bcoboemnl8;
        bcOBOeMNL bcoboemnl9;
        final bcOBOeMNL bcoboemnl10;
        final bcOBOeMNL bcoboemnl11;
        Context context2;
        List list;
        umLoksz umloksz;
        final sqkxMv2h sqkxmv2h;
        final bcOBOeMNL bcoboemnl12;
        final boolean Ads_z;
        Skjdi skjdi3;
        Object obj4;
        int i6;
        Object obj5;
        bcOBOeMNL bcoboemnl13;
        boolean z2;
        OeH2scV0n oeH2scV0n3;
        bcOBOeMNL bcoboemnl14;
        bcOBOeMNL bcoboemnl15;
        bcOBOeMNL bcoboemnl16;
        Object obj6;
        bcOBOeMNL bcoboemnl17;
        int round;
        float f;
        int intValue;
        String str3;
        int i7;
        oV6mVb ov6mvb;
        Object obj7;
        str.getClass();
        str2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(83924646);
        int Ads_i8 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | 1572864;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (599187 & Ads_i8) != 599186)) {
            int min = Math.min(xiow1c.f6rOkeW, xiow1c.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj8 = FIgRr.f6rOkeW;
            Object obj9 = NypfFTf;
            if (NypfFTf == obj8) {
                Object Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(min <= 720 ? "720p" : min <= 1080 ? "1080p" : "4K");
                a9wpCYS.IlzY9q(Nz1TwXGk);
                obj9 = Nz1TwXGk;
            }
            final bcOBOeMNL bcoboemnl18 = (bcOBOeMNL) obj9;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj10 = NypfFTf2;
            if (NypfFTf2 == obj8) {
                Object Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(xiow1c.ezDzCv6, 1, 120)));
                a9wpCYS.IlzY9q(Nz1TwXGk2);
                obj10 = Nz1TwXGk2;
            }
            final bcOBOeMNL bcoboemnl19 = (bcOBOeMNL) obj10;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj11 = NypfFTf3;
            if (NypfFTf3 == obj8) {
                Object Nz1TwXGk3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk3);
                obj11 = Nz1TwXGk3;
            }
            final bcOBOeMNL bcoboemnl20 = (bcOBOeMNL) obj11;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            Object obj12 = NypfFTf4;
            if (NypfFTf4 == obj8) {
                Object Nz1TwXGk4 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                a9wpCYS.IlzY9q(Nz1TwXGk4);
                obj12 = Nz1TwXGk4;
            }
            final bcOBOeMNL bcoboemnl21 = (bcOBOeMNL) obj12;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            Object obj13 = NypfFTf5;
            if (NypfFTf5 == obj8) {
                Object Nz1TwXGk5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk5);
                obj13 = Nz1TwXGk5;
            }
            final bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) obj13;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            Object obj14 = NypfFTf6;
            if (NypfFTf6 == obj8) {
                Object Nz1TwXGk6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk6);
                obj14 = Nz1TwXGk6;
            }
            bcOBOeMNL bcoboemnl23 = (bcOBOeMNL) obj14;
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            Object obj15 = NypfFTf7;
            if (NypfFTf7 == obj8) {
                Object Nz1TwXGk7 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk7);
                obj15 = Nz1TwXGk7;
            }
            final bcOBOeMNL bcoboemnl24 = (bcOBOeMNL) obj15;
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            Object obj16 = NypfFTf8;
            if (NypfFTf8 == obj8) {
                Object Nz1TwXGk8 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk8);
                obj16 = Nz1TwXGk8;
            }
            bcOBOeMNL bcoboemnl25 = (bcOBOeMNL) obj16;
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            Object obj17 = NypfFTf9;
            if (NypfFTf9 == obj8) {
                Object cc6426 = new DataModel_cC6426(0L);
                a9wpCYS.IlzY9q(cc6426);
                obj17 = cc6426;
            }
            final DataModel_cC6426 cc64262 = (DataModel_cC6426) obj17;
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            Object obj18 = NypfFTf10;
            if (NypfFTf10 == obj8) {
                Object Nz1TwXGk9 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk9);
                obj18 = Nz1TwXGk9;
            }
            final bcOBOeMNL bcoboemnl26 = (bcOBOeMNL) obj18;
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            Object obj19 = NypfFTf11;
            if (NypfFTf11 == obj8) {
                Object Nz1TwXGk10 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk10);
                obj19 = Nz1TwXGk10;
            }
            final bcOBOeMNL bcoboemnl27 = (bcOBOeMNL) obj19;
            Object NypfFTf12 = a9wpCYS.NypfFTf();
            Object obj20 = NypfFTf12;
            if (NypfFTf12 == obj8) {
                Object Nz1TwXGk11 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk11);
                obj20 = Nz1TwXGk11;
            }
            bcOBOeMNL bcoboemnl28 = (bcOBOeMNL) obj20;
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            Object obj21 = NypfFTf13;
            if (NypfFTf13 == obj8) {
                Object Nz1TwXGk12 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk12);
                obj21 = Nz1TwXGk12;
            }
            final bcOBOeMNL bcoboemnl29 = (bcOBOeMNL) obj21;
            Object NypfFTf14 = a9wpCYS.NypfFTf();
            Object obj22 = NypfFTf14;
            if (NypfFTf14 == obj8) {
                Object Nz1TwXGk13 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk13);
                obj22 = Nz1TwXGk13;
            }
            final bcOBOeMNL bcoboemnl30 = (bcOBOeMNL) obj22;
            Object NypfFTf15 = a9wpCYS.NypfFTf();
            Object obj23 = NypfFTf15;
            if (NypfFTf15 == obj8) {
                Object Nz1TwXGk14 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk14);
                obj23 = Nz1TwXGk14;
            }
            final bcOBOeMNL bcoboemnl31 = (bcOBOeMNL) obj23;
            Object NypfFTf16 = a9wpCYS.NypfFTf();
            Object obj24 = NypfFTf16;
            if (NypfFTf16 == obj8) {
                Object Nz1TwXGk15 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk15);
                obj24 = Nz1TwXGk15;
            }
            bcOBOeMNL bcoboemnl32 = (bcOBOeMNL) obj24;
            Object NypfFTf17 = a9wpCYS.NypfFTf();
            Object obj25 = NypfFTf17;
            if (NypfFTf17 == obj8) {
                Object Nz1TwXGk16 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(Nz1TwXGk16);
                obj25 = Nz1TwXGk16;
            }
            final bcOBOeMNL bcoboemnl33 = (bcOBOeMNL) obj25;
            Context context3 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf18 = a9wpCYS.NypfFTf();
            Object obj26 = NypfFTf18;
            if (NypfFTf18 == obj8) {
                Object bZnQgG = bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(bZnQgG);
                obj26 = bZnQgG;
            }
            umLoksz umloksz2 = (umLoksz) obj26;
            Object NypfFTf19 = a9wpCYS.NypfFTf();
            if (NypfFTf19 == obj8) {
                context3.getClass();
                oV6mVb ov6mvb2 = oV6mVb.ezDzCv6;
                bcoboemnl = bcoboemnl28;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context3, "keyflow_settings").AAWjF6fH).getString("export_bitrate", null);
                if (string == null || FrFCZD.M2b6zB(string)) {
                    skjdi = null;
                    ov6mvb = oV6mVb.ezDzCv6;
                } else {
                    skjdi = null;
                    String RB9Whqf = FrFCZD.RB9Whqf(string, ':', string);
                    ou8pz.QVd7WzeM.getClass();
                    Iterator it = ou8pz.wZgCypW.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj7 = null;
                            break;
                        } else {
                            obj7 = it.next();
                            if (((ou8pz) obj7).ADIKda.equals(RB9Whqf)) {
                                break;
                            }
                        }
                    }
                    ou8pz ou8pzVar = (ou8pz) obj7;
                    if (ou8pzVar == null) {
                        ov6mvb = oV6mVb.ezDzCv6;
                    } else {
                        ov6mvb = new oV6mVb(ou8pzVar, EffectDef_VVuLd.IexGxNR(HmzFimK.YjE2wtb2(FrFCZD.Jtx7w0m(string, ':', "")) != null ? r0.floatValue() : 12.0f) / 1000000.0f);
                    }
                }
                DataModel_V5wTnZ Nz1TwXGk17 = EffectDef_lpDEzQ097.Nz1TwXGk(ov6mvb);
                a9wpCYS.IlzY9q(Nz1TwXGk17);
                ExportCacheManager.stageRestoreArgs(context3, str, str2, xiow1c);
                ExportCacheManager.tryRestoreOnOpen(bcoboemnl18, bcoboemnl19, Nz1TwXGk17, bcoboemnl);
                obj = Nz1TwXGk17;
            } else {
                bcoboemnl = bcoboemnl28;
                skjdi = null;
                obj = NypfFTf19;
            }
            bcOBOeMNL bcoboemnl34 = (bcOBOeMNL) obj;
            Object NypfFTf20 = a9wpCYS.NypfFTf();
            Object obj27 = NypfFTf20;
            if (NypfFTf20 == obj8) {
                Object Nz1TwXGk18 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(Nz1TwXGk18);
                obj27 = Nz1TwXGk18;
            }
            final bcOBOeMNL bcoboemnl35 = (bcOBOeMNL) obj27;
            JnfqfOBx jnfqfOBx = new JnfqfOBx(5);
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf21 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf21 == obj8) {
                NypfFTf21 = new qVqctzF(clntcv2m, bcoboemnl35, bcoboemnl24, bcoboemnl23, 0);
                a9wpCYS.IlzY9q(NypfFTf21);
            }
            sqkxMv2h QsFrG = EffectDef_ts0.QsFrG(jnfqfOBx, (dLG4I) NypfFTf21, a9wpCYS, 0);
            bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            Object NypfFTf22 = a9wpCYS.NypfFTf();
            Object obj28 = NypfFTf22;
            if (NypfFTf22 == obj8) {
                Object Nz1TwXGk19 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(Nz1TwXGk19);
                obj28 = Nz1TwXGk19;
            }
            final bcOBOeMNL bcoboemnl36 = (bcOBOeMNL) obj28;
            int UI_i9 = Ads_i8 & 14;
            boolean z3 = UI_i9 == 4;
            Object NypfFTf23 = a9wpCYS.NypfFTf();
            Object obj29 = NypfFTf23;
            if (z3 || NypfFTf23 == obj8) {
                Object Nz1TwXGk20 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(Nz1TwXGk20);
                obj29 = Nz1TwXGk20;
            }
            bcOBOeMNL bcoboemnl37 = (bcOBOeMNL) obj29;
            boolean Ads_z4 = UI_i9 == 4;
            Object NypfFTf24 = a9wpCYS.NypfFTf();
            Object obj30 = NypfFTf24;
            if (Ads_z4 || NypfFTf24 == obj8) {
                Object Nz1TwXGk21 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk21);
                obj30 = Nz1TwXGk21;
            }
            bcOBOeMNL bcoboemnl38 = (bcOBOeMNL) obj30;
            boolean ADIKda3 = a9wpCYS.ADIKda(context3) | (UI_i9 == 4) | ((Ads_i8 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(bcoboemnl37) | a9wpCYS.HFMOOd6dn(bcoboemnl38);
            Object NypfFTf25 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf25 == obj8) {
                i2 = Ads_i8;
                obj2 = obj8;
                obj3 = "4K";
                bcoboemnl2 = bcoboemnl32;
                bcoboemnl3 = bcoboemnl34;
                bcoboemnl4 = bcoboemnl;
                skjdi2 = skjdi;
                i3 = UI_i9;
                i4 = 0;
                j2 = 0;
                context = context3;
                Object ruzapgb = new UI_ruZAPGb(9, (Skjdi) null, bcoboemnl36, bcoboemnl37, bcoboemnl38, context, str, str2);
                bcoboemnl5 = bcoboemnl37;
                bcoboemnl6 = bcoboemnl38;
                i5 = 5;
                a9wpCYS.IlzY9q(ruzapgb);
                NypfFTf25 = ruzapgb;
            } else {
                obj3 = "4K";
                bcoboemnl5 = bcoboemnl37;
                bcoboemnl2 = bcoboemnl32;
                bcoboemnl3 = bcoboemnl34;
                i2 = Ads_i8;
                bcoboemnl4 = bcoboemnl;
                skjdi2 = skjdi;
                i3 = UI_i9;
                i4 = 0;
                j2 = 0;
                i5 = 5;
                obj2 = obj8;
                bcoboemnl6 = bcoboemnl38;
                context = context3;
            }
            HyZdy(a9wpCYS, (HZG6iE9) NypfFTf25, str);
            int i10 = i2 & 57344;
            int i11 = (a9wpCYS.HFMOOd6dn((String) bcoboemnl18.getValue()) ? 1 : 0) | (i3 == 4 ? 1 : i4) | (i10 == 16384 ? 1 : i4) | (a9wpCYS.l844Z(u7AVZt5(bcoboemnl19)) ? 1 : 0) | (a9wpCYS.HFMOOd6dn((oV6mVb) bcoboemnl3.getValue()) ? 1 : 0) | (a9wpCYS.HFMOOd6dn((Long) bcoboemnl5.getValue()) ? 1 : 0);
            Object NypfFTf26 = a9wpCYS.NypfFTf();
            Object obj31 = NypfFTf26;
            if (i11 != 0 || NypfFTf26 == obj2) {
                Object Nz1TwXGk22 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi2);
                a9wpCYS.IlzY9q(Nz1TwXGk22);
                obj31 = Nz1TwXGk22;
            }
            bcOBOeMNL bcoboemnl39 = (bcOBOeMNL) obj31;
            Object[] objArr2 = {str, xiow1c, (String) bcoboemnl18.getValue(), Integer.valueOf(((Number) bcoboemnl19.getValue()).intValue()), (oV6mVb) bcoboemnl3.getValue(), (Long) bcoboemnl5.getValue()};
            int i12 = (a9wpCYS.HFMOOd6dn(bcoboemnl5) ? 1 : 0) | (a9wpCYS.HFMOOd6dn(bcoboemnl39) ? 1 : 0) | (a9wpCYS.ADIKda(context) ? 1 : 0) | (i3 == 4 ? 1 : i4) | (i10 == 16384 ? 1 : i4);
            Object NypfFTf27 = a9wpCYS.NypfFTf();
            if (i12 != 0 || NypfFTf27 == obj2) {
                bcOBOeMNL bcoboemnl40 = bcoboemnl3;
                bcOBOeMNL bcoboemnl41 = bcoboemnl5;
                objArr = objArr2;
                Context context4 = context;
                Object gstqlcx = new gsTqLCx(bcoboemnl41, context4, str, xiow1c, bcoboemnl18, bcoboemnl19, bcoboemnl40, bcoboemnl39, null);
                bcoboemnl7 = bcoboemnl41;
                bcoboemnl8 = bcoboemnl40;
                bcoboemnl9 = bcoboemnl23;
                bcoboemnl10 = bcoboemnl25;
                bcoboemnl11 = bcoboemnl39;
                context2 = context4;
                a9wpCYS.IlzY9q(gstqlcx);
                NypfFTf27 = gstqlcx;
            } else {
                bcoboemnl8 = bcoboemnl3;
                bcoboemnl7 = bcoboemnl5;
                bcoboemnl9 = bcoboemnl23;
                context2 = context;
                bcoboemnl10 = bcoboemnl25;
                bcoboemnl11 = bcoboemnl39;
                objArr = objArr2;
            }
            vnhhF08tq(objArr, (HZG6iE9) NypfFTf27, a9wpCYS);
            Object NypfFTf28 = a9wpCYS.NypfFTf();
            Object obj32 = NypfFTf28;
            if (NypfFTf28 == obj2) {
                Object Nz1TwXGk23 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi2);
                a9wpCYS.IlzY9q(Nz1TwXGk23);
                obj32 = Nz1TwXGk23;
            }
            bcOBOeMNL bcoboemnl42 = (bcOBOeMNL) obj32;
            int i13 = (((Boolean) wZgCypW2.getValue()).booleanValue() && ((w92sRi2E8) bcoboemnl42.getValue()) == w92sRi2E8.AAWjF6fH) ? 1 : i4;
            n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
            bcOBOeMNL wZgCypW3 = EffectDef_lpDEzQ097.wZgCypW(n5w0Vs4q.l844Z, a9wpCYS);
            int i14 = ((((Boolean) wZgCypW2.getValue()).booleanValue() && i13 == 0) || (list = (List) bcoboemnl36.getValue()) == null || list.isEmpty() || (((Boolean) wZgCypW3.getValue()).booleanValue() && !((Boolean) wZgCypW2.getValue()).booleanValue())) ? i4 : 1;
            bcOBOeMNL wZgCypW4 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.ul9uLJUM, a9wpCYS);
            if (i14 == 0 || ((Boolean) wZgCypW2.getValue()).booleanValue() || !((Boolean) wZgCypW4.getValue()).booleanValue()) {
                umloksz = umloksz2;
                sqkxmv2h = QsFrG;
                bcoboemnl12 = bcoboemnl8;
                Ads_z = i4;
            } else {
                umloksz = umloksz2;
                sqkxmv2h = QsFrG;
                bcoboemnl12 = bcoboemnl8;
                Ads_z = 1;
            }
            Object NypfFTf29 = a9wpCYS.NypfFTf();
            Object obj33 = NypfFTf29;
            if (NypfFTf29 == obj2) {
                Object Nz1TwXGk24 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk24);
                obj33 = Nz1TwXGk24;
            }
            final bcOBOeMNL bcoboemnl43 = (bcOBOeMNL) obj33;
            Object NypfFTf30 = a9wpCYS.NypfFTf();
            Object obj34 = NypfFTf30;
            if (NypfFTf30 == obj2) {
                Object Nz1TwXGk25 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi2);
                a9wpCYS.IlzY9q(Nz1TwXGk25);
                obj34 = Nz1TwXGk25;
            }
            final bcOBOeMNL bcoboemnl44 = (bcOBOeMNL) obj34;
            Object NypfFTf31 = a9wpCYS.NypfFTf();
            Object obj35 = NypfFTf31;
            if (NypfFTf31 == obj2) {
                Object Nz1TwXGk26 = EffectDef_lpDEzQ097.Nz1TwXGk(Integer.valueOf(i4));
                a9wpCYS.IlzY9q(Nz1TwXGk26);
                obj35 = Nz1TwXGk26;
            }
            bcOBOeMNL bcoboemnl45 = (bcOBOeMNL) obj35;
            Boolean bool = (Boolean) bcoboemnl43.getValue();
            bool.getClass();
            Object NypfFTf32 = a9wpCYS.NypfFTf();
            if (NypfFTf32 == obj2) {
                skjdi3 = skjdi2;
                Object czVczO4a0 = new CzVczO4a0(bcoboemnl45, skjdi3, 2);
                a9wpCYS.IlzY9q(czVczO4a0);
                obj4 = czVczO4a0;
            } else {
                skjdi3 = skjdi2;
                obj4 = NypfFTf32;
            }
            HyZdy(a9wpCYS, (HZG6iE9) obj4, bool);
            Object NypfFTf33 = a9wpCYS.NypfFTf();
            Object obj36 = NypfFTf33;
            if (NypfFTf33 == obj2) {
                Object Nz1TwXGk27 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi3);
                a9wpCYS.IlzY9q(Nz1TwXGk27);
                obj36 = Nz1TwXGk27;
            }
            final bcOBOeMNL bcoboemnl46 = (bcOBOeMNL) obj36;
            Boolean bool2 = (Boolean) wZgCypW3.getValue();
            bool2.getClass();
            boolean ADIKda4 = a9wpCYS.ADIKda(context2);
            Object NypfFTf34 = a9wpCYS.NypfFTf();
            if (ADIKda4 || NypfFTf34 == obj2) {
                i6 = i4;
                Object o1cghlga = new o1cGhLgA(context2, bcoboemnl46, skjdi3, i6);
                a9wpCYS.IlzY9q(o1cghlga);
                obj5 = o1cghlga;
            } else {
                i6 = i4;
                obj5 = NypfFTf34;
            }
            HyZdy(a9wpCYS, (HZG6iE9) obj5, bool2);
            Object NypfFTf35 = a9wpCYS.NypfFTf();
            Object obj37 = NypfFTf35;
            if (NypfFTf35 == obj2) {
                Object Nz1TwXGk28 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk28);
                obj37 = Nz1TwXGk28;
            }
            final bcOBOeMNL bcoboemnl47 = (bcOBOeMNL) obj37;
            if (efpUr(bcoboemnl20) || LjzdkTaiR(bcoboemnl30) || O6GpiiET(bcoboemnl29) || ((OeH2scV0n) bcoboemnl35.getValue()) != null) {
                bcoboemnl13 = bcoboemnl7;
                z2 = i6;
            } else {
                bcoboemnl13 = bcoboemnl7;
                z2 = 1;
            }
            Object NypfFTf36 = a9wpCYS.NypfFTf();
            if (NypfFTf36 == obj2) {
                oeH2scV0n3 = oeH2scV0n;
                bcoboemnl14 = bcoboemnl42;
                bcoboemnl15 = bcoboemnl4;
                bcoboemnl16 = bcoboemnl2;
                Object xp2aC = new Xp2aC(oeH2scV0n3, bcoboemnl15, bcoboemnl16, 2);
                a9wpCYS.IlzY9q(xp2aC);
                obj6 = xp2aC;
            } else {
                oeH2scV0n3 = oeH2scV0n;
                bcoboemnl14 = bcoboemnl42;
                bcoboemnl15 = bcoboemnl4;
                bcoboemnl16 = bcoboemnl2;
                obj6 = NypfFTf36;
            }
            EffectDef_q6Jrxn.whjgU(z2, (OeH2scV0n) obj6, a9wpCYS, 0, 0);
            String str4 = (String) bcoboemnl18.getValue();
            GrZwg.QVd7WzeM.getClass();
            GrZwg LyrUgTu2 = Model3D_ts1.LyrUgTu(str4);
            int intValue2 = ((Number) bcoboemnl19.getValue()).intValue();
            bcOBOeMNL bcoboemnl48 = bcoboemnl13;
            oV6mVb ov6mvb3 = (oV6mVb) bcoboemnl12.getValue();
            ov6mvb3.getClass();
            float f6rOkeW2 = xiow1c.f6rOkeW();
            float f2 = 1.0f;
            int i15 = LyrUgTu2.AAWjF6fH;
            if (f6rOkeW2 >= 1.0f) {
                bcoboemnl17 = bcoboemnl45;
                round = i15;
                i15 = Math.round(i15 * f6rOkeW2);
            } else {
                bcoboemnl17 = bcoboemnl45;
                round = Math.round(i15 / f6rOkeW2);
            }
            if (i15 % 2 != 0) {
                i15++;
            }
            if (round % 2 != 0) {
                round++;
            }
            boolean z5 = z2;
            int BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE((long) (Integer.valueOf(i15).intValue() * Integer.valueOf(round).intValue() * intValue2 * 0.16d), 2000000L, 60000000L);
            ou8pz ou8pzVar2 = ov6mvb3.f6rOkeW;
            int ordinal = ou8pzVar2.ordinal();
            if (ordinal != 0) {
                if (ordinal != i5) {
                    BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(BeCsUfuE * ou8pzVar2.AAWjF6fH), 1000000L, 100000000L);
                } else {
                    oV6mVb ov6mvb4 = oV6mVb.ezDzCv6;
                    BeCsUfuE = EffectDef_VVuLd.IexGxNR(ov6mvb3.whjgU);
                }
            }
            Long l = (Long) bcoboemnl48.getValue();
            if (l != null) {
                long longValue = l.longValue();
                P3kFyK0g4 p3kFyK0g4 = (P3kFyK0g4) bcoboemnl11.getValue();
                if (p3kFyK0g4 != null) {
                    int i16 = p3kFyK0g4.AAWjF6fH;
                    Integer valueOf = i16 > 0 ? Integer.valueOf(i16) : null;
                    if (valueOf != null) {
                        i7 = valueOf.intValue();
                        long j3 = i7;
                        if (((Boolean) bcoboemnl6.getValue()).booleanValue()) {
                            j2 = 192000;
                        }
                        str3 = "~".concat(EffectDef_VVuLd.v1apS(((j3 + j2) * longValue) / 8000));
                    }
                }
                i7 = BeCsUfuE;
                long j32 = i7;
                if (((Boolean) bcoboemnl6.getValue()).booleanValue()) {
                }
                str3 = "~".concat(EffectDef_VVuLd.v1apS(((j32 + j2) * longValue) / 8000));
            } else {
                String str5 = (String) bcoboemnl18.getValue();
                int hashCode = str5.hashCode();
                if (hashCode != 1687) {
                    if (hashCode != 1688155) {
                        if (hashCode == 46737913) {
                            str5.equals("1080p");
                        }
                    } else if (str5.equals("720p")) {
                        f = 0.5f;
                        intValue = ((Number) bcoboemnl19.getValue()).intValue();
                        if (intValue != 24) {
                            f2 = 0.8f;
                        } else if (intValue != 30 && intValue == 60) {
                            f2 = 1.8f;
                        }
                        str3 = "~" + (ModelVideoImportPipeline.JYycKj(((f * 12.5f) * f2) * 10.0f) / 10.0f) + " MB";
                    }
                    f = 1.0f;
                    intValue = ((Number) bcoboemnl19.getValue()).intValue();
                    if (intValue != 24) {
                    }
                    str3 = "~" + (ModelVideoImportPipeline.JYycKj(((f * 12.5f) * f2) * 10.0f) / 10.0f) + " MB";
                } else {
                    if (str5.equals(obj3)) {
                        f = 4.0f;
                        intValue = ((Number) bcoboemnl19.getValue()).intValue();
                        if (intValue != 24) {
                        }
                        str3 = "~" + (ModelVideoImportPipeline.JYycKj(((f * 12.5f) * f2) * 10.0f) / 10.0f) + " MB";
                    }
                    f = 1.0f;
                    intValue = ((Number) bcoboemnl19.getValue()).intValue();
                    if (intValue != 24) {
                    }
                    str3 = "~" + (ModelVideoImportPipeline.JYycKj(((f * 12.5f) * f2) * 10.0f) / 10.0f) + " MB";
                }
            }
            final String str6 = str3;
            final String mEMVIKn1G = yzolvGg(bcoboemnl21) < 0.3f ? clntcv2m.mEMVIKn1G() : ((Number) bcoboemnl21.getValue()).floatValue() < 0.7f ? clntcv2m.xNkxVAt((int) (((Number) bcoboemnl21.getValue()).floatValue() * 100.0f)) : ((Number) bcoboemnl21.getValue()).floatValue() < 0.95f ? clntcv2m.aVT8UTdKa() : clntcv2m.xNkxVAt(100);
            final bcOBOeMNL bcoboemnl49 = bcoboemnl15;
            final bcOBOeMNL bcoboemnl50 = bcoboemnl16;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-41597846, new PoseTrack_rKEKClb(clntcv2m, str2, z5, oeH2scV0n3, bcoboemnl49, bcoboemnl50), a9wpCYS);
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            final int i17 = BeCsUfuE;
            final Context context5 = context2;
            final boolean z6 = i13;
            final bcOBOeMNL bcoboemnl51 = bcoboemnl9;
            final boolean z7 = i14;
            final bcOBOeMNL bcoboemnl52 = bcoboemnl17;
            final bcOBOeMNL bcoboemnl53 = bcoboemnl14;
            final umLoksz umloksz3 = umloksz;
            EffectDef_kkE67MZZm.ezDzCv6(null, ABtCvv, null, null, null, 0, XcKdE5p6S.ADIKda, 0L, null, EffectDef_ahYTF0COw.ABtCvv(-810490891, new GDlMcAC() { // from class: Q208zQ
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj38, Object obj39, Object obj40) {
                    int intValue3 = ((Integer) obj40).intValue();
                    EffectDef_wMIEmhTEE.LyrUgTu(bcOBOeMNL.this, bcoboemnl30, bcoboemnl22, bcoboemnl51, bcoboemnl49, bcoboemnl50, z7, z6, Ads_z, context5, umloksz3, str, str2, xiow1c, clntcv2m, i17, str6, j, oeH2scV0n2, bcoboemnl18, bcoboemnl11, bcoboemnl19, bcoboemnl12, bcoboemnl47, bcoboemnl53, bcoboemnl24, bcoboemnl10, bcoboemnl36, bcoboemnl31, bcoboemnl46, bcoboemnl43, bcoboemnl52, bcoboemnl44, cc64262, bcoboemnl21, bcoboemnl27, oeH2scV0n, mEMVIKn1G, bcoboemnl26, bcoboemnl33, sqkxmv2h, bcoboemnl29, bcoboemnl35, (zFzmRRpJ) obj38, (PoseTrack_A9wpCYS) obj39, intValue3);
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 806879280, 445);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(str, str2, oeH2scV0n, oeH2scV0n2, xiow1c, j, xxxbs82, i) { // from class: jTCmpZh
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ OeH2scV0n ETXmI;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ OeH2scV0n QVd7WzeM;
                public final /* synthetic */ xxxBs8 wZgCypW;
                public final /* synthetic */ xIoW1C yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj38, Object obj39) {
                    ((Integer) obj39).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(3457);
                    EffectDef_wMIEmhTEE.ETXmI(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj38, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void EdgpIq(float f, float f2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(446954278);
        int i2 = 1;
        if (a9wpCYS.EdgpIq(i & 1, (i & 19) != 18)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, f));
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), a9wpCYS, 6);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, f2));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new sOTH71i(f, f2, i, i2);
        }
    }

    public static final void HFMOOd6dn(int i, int i2, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, List list) {
        a9wpCYS.tGbU5au(2010095614);
        int i3 = 256;
        int i4 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i2 | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) != 146)) {
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, -646849404, list);
            int i5 = 0;
            while (qLct9R1Ik2.hasNext()) {
                Object next = qLct9R1Ik2.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str = (String) next;
                boolean Ads_z = i5 == i;
                boolean l844Z2 = ((i4 & 896) == i3) | a9wpCYS.l844Z(i5);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new VZ5KUK(dlg4i, i5, 8);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                l844Z(6, a9wpCYS, (OeH2scV0n) NypfFTf, str, Ads_z);
                i5 = i6;
                i3 = 256;
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new g0KQnUWR(list, i, dlg4i, i2);
        }
    }

    public static final void HyZdy(PoseTrack_A9wpCYS a9wpCYS, HZG6iE9 hZG6iE9, Object obj) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(NypfFTf);
        }
    }

    public static final void ICM9sxe(Hgara hgara, int i, float[] fArr, float f) {
        hgara.getClass();
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = (4 * i) + i2;
            int i4 = hgara.f6rOkeW[i3] & 255;
            fArr[i4] = (hgara.whjgU[i3] * f) + fArr[i4];
        }
    }

    public static GWv0u Iae6nVod2(Object obj, Object obj2, String str) {
        String f6rOkeW2 = DHsPDwe.f6rOkeW(obj2.getClass()).f6rOkeW();
        StringBuilder sb = new StringBuilder("Value ");
        sb.append(obj2);
        sb.append(" at ");
        sb.append(obj);
        sb.append(" Ads_of type ");
        return new GWv0u(lwH0w.LyrUgTu(f6rOkeW2, " cannot be converted to ", str, sb), 6);
    }

    public static final void IexGxNR(PKZt48 pKZt48, String str, String str2, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        boolean z3 = Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-894965033);
        int i2 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(str2) ? 256 : Token.CATCH;
        }
        int i3 = i2 | (a9wpCYS2.pCMOplmOO(z3) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), str2 == null ? 40.0f : 46.0f);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS2);
            }
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(BJ6if9D7.ezDzCv6(pCMOplmOO2, z3, (fz3a4) NypfFTf, true, new wiscaxPx(2), dlg4i), 14.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, K9OlLG2);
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
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.vnhhF08tq, a9wpCYS2, (i3 & 14) | 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 10.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = hnbcH(a9wpCYS2, layoutWeightElement);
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
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i3 >> 3) & 14) | 3456, 1010);
            a9wpCYS2 = a9wpCYS;
            if (str2 != null) {
                a9wpCYS2.rinpGNjq6(-421027292);
                AudioDecodeAAC_Merged.pCMOplmOO(str2, null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, ((i3 >> 6) & 14) | 3456, 1010);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-438990459);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            z3 = Ads_z;
            EffectDef_p54LN8d.ul9uLJUM((i3 >> 9) & 14, a9wpCYS2, z3);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new dFDrTw0(pKZt48, str, str2, z3, dlg4i, i, 0);
        }
    }

    public static final long IlzY9q(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    public static final void JDp16(boolean Ads_z, OeH2scV0n oeH2scV0n, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        if (!Ads_z) {
            oeH2scV0n.f6rOkeW();
        } else {
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                return;
            }
            bcoboemnl.setValue(Boolean.TRUE);
            EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new EUrJB(bcoboemnl2, bcoboemnl, null, 1), 3);
        }
    }

    public static final xxxBs8 JYycKj(xxxBs8 xxxbs8, GDlMcAC gDlMcAC) {
        return xxxbs8.l844Z(new wH2HD7w(gDlMcAC));
    }

    public static final void Je7HgT(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        int i2;
        String str2;
        a9wpCYS.tGbU5au(-16783229);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= a9wpCYS.HFMOOd6dn(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.K9OlLG(ag92vGOx1, 32.0f, 28.0f), kw71SC.whjgU(6.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            xxxBs8 UgSSdblux2 = MediaCodec_X5PRUel.UgSSdblux(whjgU2, (fz3a4) NypfFTf, null, Ads_z, new wiscaxPx(0), oeH2scV0n, 8);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS, UgSSdblux2);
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
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, str2, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf, a9wpCYS, (i2 & 14) | 384 | (i2 & Token.DOT), 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new keItQ(pKZt48, str, Ads_z, oeH2scV0n, i, 4);
        }
    }

    public static cGMDuv8 Jtx7w0m(cGMDuv8 cgmduv8, float[] fArr) {
        List<KluSSK> list = cgmduv8.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (KluSSK kluSSK : list) {
            H2ruV h2ruV = kluSSK.UgSSdblux;
            h2ruV.getClass();
            float[] fArr2 = new float[4];
            for (int i = 0; i < 4; i++) {
                fArr2[i] = (fArr[i + 8] * h2ruV.ezDzCv6) + (fArr[i + 4] * h2ruV.whjgU) + (fArr[i] * h2ruV.f6rOkeW) + fArr[i + 12];
            }
            arrayList.add(KluSSK.f6rOkeW(kluSSK, vw9q9qHLp(fArr, kluSSK.whjgU).UgSSdblux(), TimelineKeyframeEngine.ezDzCv6, null, new H2ruV(fArr2[0], fArr2[1], fArr2[2]), TimelineKeyframeEngine.ezDzCv6, 477));
        }
        return cGMDuv8.f6rOkeW(cgmduv8, arrayList);
    }

    public static final PKZt48 K54fJgGL() {
        PKZt48 pKZt48 = JDp16;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Gesture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(4.59f, 6.89f);
        HFMOOd6dn2.l844Z(0.7f, -0.71f, 1.4f, -1.35f, 1.71f, -1.22f);
        HFMOOd6dn2.l844Z(0.5f, 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.03f, -0.3f, 1.52f);
        HFMOOd6dn2.l844Z(-0.25f, 0.42f, -2.86f, 3.89f, -2.86f, 6.31f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.28f, 0.48f, 2.34f, 1.34f, 2.98f);
        HFMOOd6dn2.l844Z(0.75f, 0.56f, 1.74f, 0.73f, 2.64f, 0.46f);
        HFMOOd6dn2.l844Z(1.07f, -0.31f, 1.95f, -1.4f, 3.06f, -2.77f);
        HFMOOd6dn2.l844Z(1.21f, -1.49f, 2.83f, -3.44f, 4.08f, -3.44f);
        HFMOOd6dn2.l844Z(1.63f, TimelineKeyframeEngine.ezDzCv6, 1.65f, 1.01f, 1.76f, 1.79f);
        HFMOOd6dn2.l844Z(-3.78f, 0.64f, -5.38f, 3.67f, -5.38f, 5.37f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.7f, 1.44f, 3.09f, 3.21f, 3.09f);
        HFMOOd6dn2.l844Z(1.63f, TimelineKeyframeEngine.ezDzCv6, 4.29f, -1.33f, 4.69f, -6.1f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 14.88f);
        HFMOOd6dn2.LyrUgTu(-2.5f);
        HFMOOd6dn2.HFMOOd6dn(-2.47f);
        HFMOOd6dn2.l844Z(-0.15f, -1.65f, -1.09f, -4.2f, -4.03f, -4.2f);
        HFMOOd6dn2.l844Z(-2.25f, TimelineKeyframeEngine.ezDzCv6, -4.18f, 1.91f, -4.94f, 2.84f);
        HFMOOd6dn2.l844Z(-0.58f, 0.73f, -2.06f, 2.48f, -2.29f, 2.72f);
        HFMOOd6dn2.l844Z(-0.25f, 0.3f, -0.68f, 0.84f, -1.11f, 0.84f);
        HFMOOd6dn2.l844Z(-0.45f, TimelineKeyframeEngine.ezDzCv6, -0.72f, -0.83f, -0.36f, -1.92f);
        HFMOOd6dn2.l844Z(0.35f, -1.09f, 1.4f, -2.86f, 1.85f, -3.52f);
        HFMOOd6dn2.l844Z(0.78f, -1.14f, 1.3f, -1.92f, 1.3f, -3.28f);
        HFMOOd6dn2.ul9uLJUM(8.95f, 3.69f, 7.31f, 3.0f, 6.44f, 3.0f);
        HFMOOd6dn2.ul9uLJUM(5.12f, 3.0f, 3.97f, 4.0f, 3.72f, 4.25f);
        HFMOOd6dn2.l844Z(-0.36f, 0.36f, -0.66f, 0.66f, -0.88f, 0.93f);
        HFMOOd6dn2.ADIKda(1.75f, 1.71f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.88f, 18.55f);
        HFMOOd6dn2.l844Z(-0.31f, TimelineKeyframeEngine.ezDzCv6, -0.74f, -0.26f, -0.74f, -0.72f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.6f, 0.73f, -2.2f, 2.87f, -2.76f);
        HFMOOd6dn2.l844Z(-0.3f, 2.69f, -1.43f, 3.48f, -2.13f, 3.48f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        JDp16 = whjgU2;
        return whjgU2;
    }

    public static final boolean K9OlLG(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static final void KGq6Kc274(Hgara hgara, int i, float[] fArr) {
        float f;
        int i2;
        hgara.getClass();
        int[] iArr = new int[4];
        iArr[0] = -1;
        iArr[1] = -1;
        iArr[2] = -1;
        iArr[3] = -1;
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            float f2 = fArr[i3];
            if (f2 > TimelineKeyframeEngine.ezDzCv6 && ((i2 = iArr[3]) < 0 || f2 > fArr[i2])) {
                int i4 = 3;
                while (i4 > 0) {
                    int i5 = iArr[i4 - 1];
                    if (i5 >= 0 && fArr[i3] <= fArr[i5]) {
                        break;
                    }
                    iArr[i4] = i5;
                    i4--;
                }
                iArr[i4] = i3;
            }
        }
        double d = 0.0d;
        for (int i6 = 0; i6 < 4; i6++) {
            d += iArr[i6] < 0 ? 0.0d : fArr[r9];
        }
        float f3 = (float) d;
        for (int i7 = 0; i7 < 4; i7++) {
            int Ads_i8 = (i * 4) + i7;
            hgara.f6rOkeW[Ads_i8] = (byte) Math.max(0, iArr[i7]);
            float[] fArr2 = hgara.whjgU;
            if (f3 == TimelineKeyframeEngine.ezDzCv6) {
                if (i7 == 0) {
                    f = 1.0f;
                }
                f = 0.0f;
            } else {
                int UI_i9 = iArr[i7];
                if (UI_i9 >= 0) {
                    f = fArr[UI_i9] / f3;
                }
                f = 0.0f;
            }
            fArr2[Ads_i8] = f;
        }
    }

    public static Double Kw4VCW3(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean Ads_z = false;
        while (i <= length) {
            boolean z2 = EffectDef_kpF3wsvz.rDKpR1(str.charAt(!Ads_z ? i : length), 32) <= 0;
            if (Ads_z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                Ads_z = true;
            }
        }
        return HmzFimK.wG8XtF(str.subSequence(i, length + 1).toString());
    }

    public static final boolean LjzdkTaiR(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x10b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x1107  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x10a8  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x1337  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LyrUgTu(final bcOBOeMNL bcoboemnl, final bcOBOeMNL bcoboemnl2, final bcOBOeMNL bcoboemnl3, final bcOBOeMNL bcoboemnl4, final bcOBOeMNL bcoboemnl5, final bcOBOeMNL bcoboemnl6, final boolean Ads_z, final boolean z2, boolean z3, final Context context, final umLoksz umloksz, final String str, final String str2, final xIoW1C xiow1c, final clnTCv2M clntcv2m, int i, String str3, final long j, final OeH2scV0n oeH2scV0n, final bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, final bcOBOeMNL bcoboemnl9, final bcOBOeMNL bcoboemnl10, final bcOBOeMNL bcoboemnl11, final bcOBOeMNL bcoboemnl12, final bcOBOeMNL bcoboemnl13, final bcOBOeMNL bcoboemnl14, final bcOBOeMNL bcoboemnl15, final bcOBOeMNL bcoboemnl16, bcOBOeMNL bcoboemnl17, final bcOBOeMNL bcoboemnl18, bcOBOeMNL bcoboemnl19, final bcOBOeMNL bcoboemnl20, final DataModel_cC6426 cc6426, final bcOBOeMNL bcoboemnl21, final bcOBOeMNL bcoboemnl22, OeH2scV0n oeH2scV0n2, String str4, final bcOBOeMNL bcoboemnl23, final bcOBOeMNL bcoboemnl24, final sqkxMv2h sqkxmv2h, final bcOBOeMNL bcoboemnl25, final bcOBOeMNL bcoboemnl26, zFzmRRpJ zfzmrrpj, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        xxxBs8 UgSSdblux2;
        Object obj;
        Ag92vGOx1 ag92vGOx1;
        xxxBs8 UgSSdblux3;
        xxxBs8 ezDzCv62;
        Object obj2;
        float f;
        bcOBOeMNL bcoboemnl27;
        xxxBs8 ezDzCv63;
        boolean ADIKda2;
        Object NypfFTf;
        final bcOBOeMNL bcoboemnl28;
        clnTCv2M clntcv2m2;
        xxxBs8 UgSSdblux4;
        xxxBs8 UgSSdblux5;
        xxxBs8 ezDzCv64;
        bcOBOeMNL bcoboemnl29;
        Object obj3;
        xxxBs8 ezDzCv65;
        bcOBOeMNL bcoboemnl30;
        clnTCv2M clntcv2m3;
        xxxBs8 UgSSdblux6;
        Object obj4;
        Object obj5;
        GrZwg grZwg;
        Object NypfFTf2;
        xxxBs8 UgSSdblux7;
        String str5;
        String QVd7WzeM2;
        String ksLEU;
        boolean Ads_z4;
        NIurx nIurx;
        NIurx nIurx2;
        Ag92vGOx1 ag92vGOx12;
        Ag92vGOx1 ag92vGOx13;
        int i4;
        int i5;
        xxxBs8 UgSSdblux8;
        boolean HFMOOd6dn2;
        Object NypfFTf3;
        xxxBs8 UgSSdblux9;
        xxxBs8 UgSSdblux10;
        xxxBs8 UgSSdblux11;
        xxxBs8 UgSSdblux12;
        xxxBs8 UgSSdblux13;
        Object obj6;
        int round;
        String str6;
        final boolean z5;
        Object obj7;
        Ag92vGOx1 ag92vGOx14;
        Rn7KVJ rn7KVJ;
        PoseTrack_JBDvxFC jBDvxFC;
        final xIoW1C xiow1c2;
        PoseTrack_A9wpCYS a9wpCYS3;
        final String str7;
        boolean z6;
        clnTCv2M clntcv2m4;
        Ag92vGOx1 ag92vGOx15;
        Context context2;
        clnTCv2M clntcv2m5;
        float f2;
        Object obj8;
        xxxBs8 UgSSdblux14;
        xxxBs8 ezDzCv66;
        xxxBs8 ezDzCv67;
        Object obj9;
        PoseTrack_A9wpCYS a9wpCYS4;
        clnTCv2M clntcv2m6;
        boolean z7;
        boolean z8;
        Object obj10;
        Ag92vGOx1 ag92vGOx16;
        boolean z9;
        Object obj11;
        Object obj12;
        final Context context3 = context;
        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
        PoseTrack_JBDvxFC jBDvxFC2 = PoseTrack_JBDvxFC.f6rOkeW;
        gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
        dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
        as1 as1Var = EffectDef_kpF3wsvz.ul9uLJUM;
        Ag92vGOx1 ag92vGOx17 = Ag92vGOx1.f6rOkeW;
        Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
        NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.kYyJL6z;
        Object obj13 = FIgRr.f6rOkeW;
        zfzmrrpj.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (a9wpCYS.HFMOOd6dn(zfzmrrpj) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            a9wpCYS.VIhQS3();
            return;
        }
        xxxBs8 LyrUgTu2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.layout.MediaCodec_X5PRUel.yzolvGg(K1RHrz.l844Z(ag92vGOx17), zfzmrrpj), 24.0f);
        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
        int hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
        SLvc5Mh efpUr2 = a9wpCYS.efpUr();
        xxxBs8 hnbcH = hnbcH(a9wpCYS, LyrUgTu2);
        OeH2scV0n QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
        if (a9wpCYS.JDp16()) {
            a9wpCYS.ETXmI(QVd7WzeM3);
        } else {
            a9wpCYS.tbvUv();
        }
        PoseTrack_B4nhmkOZi ADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM2, a9wpCYS, efpUr2);
        if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, ADIKda3);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH);
        GrZwg grZwg2 = null;
        if (efpUr(bcoboemnl) || LjzdkTaiR(bcoboemnl2) || ((Boolean) bcoboemnl3.getValue()).booleanValue() || ((String) bcoboemnl4.getValue()) != null || ((OtmiHZcyb) bcoboemnl5.getValue()) != null || ((NIurx) bcoboemnl6.getValue()) != null) {
            int i6 = 17;
            if (efpUr(bcoboemnl)) {
                a9wpCYS.rinpGNjq6(-74425725);
                de0C1i whjgU2 = eg233.whjgU(yzolvGg(bcoboemnl21), null, null, a9wpCYS, 0, 30);
                UgSSdblux10 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                uTZMx f6rOkeW2 = f5wae.f6rOkeW(as1Var, ncUaWNd2, a9wpCYS, 54);
                int hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                SLvc5Mh efpUr3 = a9wpCYS.efpUr();
                xxxBs8 hnbcH2 = hnbcH(a9wpCYS, UgSSdblux10);
                OeH2scV0n f6rOkeW3 = aeKBw8qF.f6rOkeW();
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.JDp16()) {
                    a9wpCYS.ETXmI(f6rOkeW3);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi pCMOplmOO2 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW2, a9wpCYS, efpUr3);
                if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, pCMOplmOO2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH2);
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(whjgU2);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                Object obj14 = NypfFTf4;
                if (HFMOOd6dn3 || NypfFTf4 == obj13) {
                    Object a5tzX = new A5tzX(whjgU2, i6);
                    a9wpCYS.IlzY9q(a5tzX);
                    obj14 = a5tzX;
                }
                xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx17, 100.0f);
                DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                PoseTrack_pRyIHDHp.whjgU((OeH2scV0n) obj14, wZgCypW2, FLGa5.l844Z, 8.0f, XcKdE5p6S.AAWjF6fH(), 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28080);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 32.0f));
                String HFMOOd6dn4 = v9PYFr2V.HFMOOd6dn((int) (((Number) whjgU2.getValue()).floatValue() * 100.0f), "%");
                int i7 = FLGa5.LyrUgTu;
                long qLct9R1Ik2 = Model3D_ts1.qLct9R1Ik();
                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(36);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
                PoseTrack_SOH0xex.whjgU(HFMOOd6dn4, null, qLct9R1Ik2, kYyJL6z2, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 16.0f));
                PoseTrack_SOH0xex.whjgU(str4, null, XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(16), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
                a9wpCYS2 = a9wpCYS;
                EffectDef_ahYTF0COw.QVd7WzeM(yzolvGg(bcoboemnl21), qLct9R1Ik(cc6426), a9wpCYS2, 0);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx17, 32.0f));
                xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(ag92vGOx17, 48.0f);
                Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
                PoseTrack_ZG7Yauy ezDzCv68 = PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.yzolvGg(), a9wpCYS2);
                tjvwl whjgU3 = kw71SC.whjgU(14.0f);
                PNx7Pcb6 f6rOkeW4 = EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.UgSSdblux(), 1.0f);
                Object NypfFTf5 = a9wpCYS2.NypfFTf();
                int Ads_i8 = 15;
                if (NypfFTf5 == obj13) {
                    NypfFTf5 = new c6RPsOJ(bcoboemnl22, Ads_i8);
                    a9wpCYS2.IlzY9q(NypfFTf5);
                }
                EffectDef_q6Jrxn.pCMOplmOO((OeH2scV0n) NypfFTf5, pCMOplmOO3, false, whjgU3, ezDzCv68, f6rOkeW4, null, EffectDef_ahYTF0COw.ABtCvv(-843526717, new VCIQp(Ads_i8, clntcv2m), a9wpCYS2), a9wpCYS2, 806879286, 420);
                a9wpCYS2.rGxYDgGQl();
                a9wpCYS2.O6GpiiET();
            } else {
                int UI_i9 = 16;
                if (LjzdkTaiR(bcoboemnl2)) {
                    a9wpCYS.rinpGNjq6(-72278541);
                    UgSSdblux9 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                    uTZMx f6rOkeW5 = f5wae.f6rOkeW(as1Var, ncUaWNd2, a9wpCYS, 54);
                    int hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr4 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH3 = hnbcH(a9wpCYS, UgSSdblux9);
                    OeH2scV0n f6rOkeW6 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW6);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO4 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW5, a9wpCYS, efpUr4);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, pCMOplmOO4);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH3);
                    xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx17, 64.0f);
                    DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                    PoseTrack_pRyIHDHp.f6rOkeW(wZgCypW3, FLGa5.l844Z, 6.0f, XcKdE5p6S.AAWjF6fH(), 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3510, 48);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 24.0f));
                    PoseTrack_SOH0xex.whjgU(clntcv2m.NhfFKqPFY(), null, XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(16), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
                    a9wpCYS2 = a9wpCYS;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx17, 32.0f));
                    xxxBs8 pCMOplmOO5 = K1RHrz.pCMOplmOO(ag92vGOx17, 48.0f);
                    Avma1e avma1e2 = PoseTrack_gYxXJROzL.f6rOkeW;
                    PoseTrack_ZG7Yauy ezDzCv69 = PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.yzolvGg(), a9wpCYS2);
                    tjvwl whjgU4 = kw71SC.whjgU(14.0f);
                    PNx7Pcb6 f6rOkeW7 = EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.UgSSdblux(), 1.0f);
                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                    if (NypfFTf6 == obj13) {
                        NypfFTf6 = new c6RPsOJ(bcoboemnl16, 14);
                        a9wpCYS2.IlzY9q(NypfFTf6);
                    }
                    EffectDef_q6Jrxn.pCMOplmOO((OeH2scV0n) NypfFTf6, pCMOplmOO5, false, whjgU4, ezDzCv69, f6rOkeW7, null, EffectDef_ahYTF0COw.ABtCvv(-957137212, new VCIQp(UI_i9, clntcv2m), a9wpCYS2), a9wpCYS2, 806879286, 420);
                    a9wpCYS2.rGxYDgGQl();
                    a9wpCYS2.O6GpiiET();
                } else if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                    a9wpCYS.rinpGNjq6(-70623482);
                    UgSSdblux7 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                    uTZMx f6rOkeW8 = f5wae.f6rOkeW(as1Var, ncUaWNd2, a9wpCYS, 54);
                    int hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr5 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH4 = hnbcH(a9wpCYS, UgSSdblux7);
                    OeH2scV0n f6rOkeW9 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW9);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO6 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW8, a9wpCYS, efpUr5);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, pCMOplmOO6);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH4);
                    PKZt48 rGxYDgGQl2 = EffectDef_q6Jrxn.rGxYDgGQl();
                    DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                    PoseTrack_kDhNd.f6rOkeW(rGxYDgGQl2, "Success", K1RHrz.wZgCypW(ag92vGOx17, 100.0f), XcKdE5p6S.f6rOkeW(), a9wpCYS, 3504, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 24.0f));
                    String PltOS = clntcv2m.PltOS();
                    int i10 = FLGa5.LyrUgTu;
                    long qLct9R1Ik3 = Model3D_ts1.qLct9R1Ik();
                    long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(24);
                    ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                    PoseTrack_SOH0xex.whjgU(PltOS, null, qLct9R1Ik3, kYyJL6z3, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 8.0f));
                    fGBdQ rGxYDgGQl3 = rGxYDgGQl(bcoboemnl23);
                    NIurx kYyJL6z4 = kYyJL6z(bcoboemnl24);
                    if (rGxYDgGQl3 != null) {
                        int UgSSdblux15 = rGxYDgGQl3.UgSSdblux();
                        int ul9uLJUM3 = rGxYDgGQl3.ul9uLJUM();
                        int ezDzCv610 = rGxYDgGQl3.ezDzCv6();
                        StringBuilder sb = new StringBuilder();
                        sb.append(UgSSdblux15);
                        str5 = "x";
                        sb.append(str5);
                        sb.append(ul9uLJUM3);
                        sb.append(" @ ");
                        sb.append(ezDzCv610);
                        sb.append(" FPS");
                        QVd7WzeM2 = sb.toString();
                    } else {
                        str5 = "x";
                        QVd7WzeM2 = x81uH1X.QVd7WzeM(rj2oTU(bcoboemnl7), " @ ", u7AVZt5(bcoboemnl9), " FPS");
                    }
                    if (kYyJL6z4 != null) {
                        ksLEU = clntcv2m.wcf87(kYyJL6z4.ezDzCv6 + str5 + kYyJL6z4.ul9uLJUM);
                    } else {
                        ksLEU = clntcv2m.ksLEU(QVd7WzeM2);
                    }
                    PoseTrack_SOH0xex.whjgU(ksLEU, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    a9wpCYS2 = a9wpCYS;
                    int i11 = -207870773;
                    if (rGxYDgGQl3 != null) {
                        Ads_z4 = true;
                        if (rGxYDgGQl3.whjgU()) {
                            nIurx = kYyJL6z4;
                            a9wpCYS2.rinpGNjq6(-170990259);
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx17, 8.0f));
                            nIurx2 = nIurx;
                            ag92vGOx12 = ag92vGOx17;
                            PoseTrack_SOH0xex.whjgU(clntcv2m.Loe3uKY8R(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                            a9wpCYS2 = a9wpCYS;
                            a9wpCYS2.O6GpiiET();
                            i11 = -207870773;
                            if (nIurx2 != null) {
                                ag92vGOx13 = ag92vGOx12;
                                i4 = i11;
                            } else if (rGxYDgGQl3 == null || !rGxYDgGQl3.f6rOkeW()) {
                                ag92vGOx13 = ag92vGOx12;
                                i4 = -207870773;
                            } else {
                                a9wpCYS2.rinpGNjq6(-170471505);
                                Ag92vGOx1 ag92vGOx18 = ag92vGOx12;
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx18, 8.0f));
                                ag92vGOx13 = ag92vGOx18;
                                PoseTrack_SOH0xex.whjgU(clntcv2m.Pn6a3(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx18, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.O6GpiiET();
                                i4 = -207870773;
                                if (nIurx2 == null || rGxYDgGQl3 == null) {
                                    i5 = 1;
                                } else {
                                    i5 = 1;
                                    if (rGxYDgGQl3.l844Z()) {
                                        a9wpCYS2.rinpGNjq6(-144029958);
                                        NypfFTf(8.0f, 24.0f, a9wpCYS2, 54);
                                        a9wpCYS2.O6GpiiET();
                                        Ag92vGOx1 ag92vGOx19 = ag92vGOx13;
                                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx19, 48.0f));
                                        UgSSdblux8 = K1RHrz.UgSSdblux(ag92vGOx19, 1.0f);
                                        xxxBs8 pCMOplmOO7 = K1RHrz.pCMOplmOO(UgSSdblux8, 56.0f);
                                        Avma1e avma1e3 = PoseTrack_gYxXJROzL.f6rOkeW;
                                        PoseTrack_ZG7Yauy f6rOkeW10 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                                        tjvwl whjgU5 = kw71SC.whjgU(16.0f);
                                        HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                                        NypfFTf3 = a9wpCYS2.NypfFTf();
                                        if (!HFMOOd6dn2 || NypfFTf3 == obj13) {
                                            NypfFTf3 = new Xp2aC(oeH2scV0n2, bcoboemnl3, bcoboemnl24, i5);
                                            a9wpCYS2.IlzY9q(NypfFTf3);
                                        }
                                        EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf3, pCMOplmOO7, false, whjgU5, f6rOkeW10, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1373687673, new VCIQp(17, clntcv2m), a9wpCYS2), a9wpCYS2, 805306416, 484);
                                        a9wpCYS2.rGxYDgGQl();
                                        a9wpCYS2.O6GpiiET();
                                    }
                                }
                                a9wpCYS2.rinpGNjq6(i4);
                                a9wpCYS2.O6GpiiET();
                                Ag92vGOx1 ag92vGOx192 = ag92vGOx13;
                                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx192, 48.0f));
                                UgSSdblux8 = K1RHrz.UgSSdblux(ag92vGOx192, 1.0f);
                                xxxBs8 pCMOplmOO72 = K1RHrz.pCMOplmOO(UgSSdblux8, 56.0f);
                                Avma1e avma1e32 = PoseTrack_gYxXJROzL.f6rOkeW;
                                PoseTrack_ZG7Yauy f6rOkeW102 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                                tjvwl whjgU52 = kw71SC.whjgU(16.0f);
                                HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                                NypfFTf3 = a9wpCYS2.NypfFTf();
                                if (!HFMOOd6dn2) {
                                }
                                NypfFTf3 = new Xp2aC(oeH2scV0n2, bcoboemnl3, bcoboemnl24, i5);
                                a9wpCYS2.IlzY9q(NypfFTf3);
                                EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf3, pCMOplmOO72, false, whjgU52, f6rOkeW102, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1373687673, new VCIQp(17, clntcv2m), a9wpCYS2), a9wpCYS2, 805306416, 484);
                                a9wpCYS2.rGxYDgGQl();
                                a9wpCYS2.O6GpiiET();
                            }
                            a9wpCYS2.rinpGNjq6(i4);
                            a9wpCYS2.O6GpiiET();
                            if (nIurx2 == null) {
                            }
                            i5 = 1;
                            a9wpCYS2.rinpGNjq6(i4);
                            a9wpCYS2.O6GpiiET();
                            Ag92vGOx1 ag92vGOx1922 = ag92vGOx13;
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1922, 48.0f));
                            UgSSdblux8 = K1RHrz.UgSSdblux(ag92vGOx1922, 1.0f);
                            xxxBs8 pCMOplmOO722 = K1RHrz.pCMOplmOO(UgSSdblux8, 56.0f);
                            Avma1e avma1e322 = PoseTrack_gYxXJROzL.f6rOkeW;
                            PoseTrack_ZG7Yauy f6rOkeW1022 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                            tjvwl whjgU522 = kw71SC.whjgU(16.0f);
                            HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                            NypfFTf3 = a9wpCYS2.NypfFTf();
                            if (!HFMOOd6dn2) {
                            }
                            NypfFTf3 = new Xp2aC(oeH2scV0n2, bcoboemnl3, bcoboemnl24, i5);
                            a9wpCYS2.IlzY9q(NypfFTf3);
                            EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf3, pCMOplmOO722, false, whjgU522, f6rOkeW1022, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1373687673, new VCIQp(17, clntcv2m), a9wpCYS2), a9wpCYS2, 805306416, 484);
                            a9wpCYS2.rGxYDgGQl();
                            a9wpCYS2.O6GpiiET();
                        }
                    } else {
                        Ads_z4 = true;
                    }
                    nIurx = kYyJL6z4;
                    if (nIurx == null || nIurx.UgSSdblux != Ads_z4) {
                        nIurx2 = nIurx;
                        ag92vGOx12 = ag92vGOx17;
                        a9wpCYS2.rinpGNjq6(-207870773);
                        a9wpCYS2.O6GpiiET();
                        if (nIurx2 != null) {
                        }
                        a9wpCYS2.rinpGNjq6(i4);
                        a9wpCYS2.O6GpiiET();
                        if (nIurx2 == null) {
                        }
                        i5 = 1;
                        a9wpCYS2.rinpGNjq6(i4);
                        a9wpCYS2.O6GpiiET();
                        Ag92vGOx1 ag92vGOx19222 = ag92vGOx13;
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx19222, 48.0f));
                        UgSSdblux8 = K1RHrz.UgSSdblux(ag92vGOx19222, 1.0f);
                        xxxBs8 pCMOplmOO7222 = K1RHrz.pCMOplmOO(UgSSdblux8, 56.0f);
                        Avma1e avma1e3222 = PoseTrack_gYxXJROzL.f6rOkeW;
                        PoseTrack_ZG7Yauy f6rOkeW10222 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                        tjvwl whjgU5222 = kw71SC.whjgU(16.0f);
                        HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                        NypfFTf3 = a9wpCYS2.NypfFTf();
                        if (!HFMOOd6dn2) {
                        }
                        NypfFTf3 = new Xp2aC(oeH2scV0n2, bcoboemnl3, bcoboemnl24, i5);
                        a9wpCYS2.IlzY9q(NypfFTf3);
                        EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf3, pCMOplmOO7222, false, whjgU5222, f6rOkeW10222, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1373687673, new VCIQp(17, clntcv2m), a9wpCYS2), a9wpCYS2, 805306416, 484);
                        a9wpCYS2.rGxYDgGQl();
                        a9wpCYS2.O6GpiiET();
                    }
                    a9wpCYS2.rinpGNjq6(-170990259);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx17, 8.0f));
                    nIurx2 = nIurx;
                    ag92vGOx12 = ag92vGOx17;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.Loe3uKY8R(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.O6GpiiET();
                    i11 = -207870773;
                    if (nIurx2 != null) {
                    }
                    a9wpCYS2.rinpGNjq6(i4);
                    a9wpCYS2.O6GpiiET();
                    if (nIurx2 == null) {
                    }
                    i5 = 1;
                    a9wpCYS2.rinpGNjq6(i4);
                    a9wpCYS2.O6GpiiET();
                    Ag92vGOx1 ag92vGOx192222 = ag92vGOx13;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx192222, 48.0f));
                    UgSSdblux8 = K1RHrz.UgSSdblux(ag92vGOx192222, 1.0f);
                    xxxBs8 pCMOplmOO72222 = K1RHrz.pCMOplmOO(UgSSdblux8, 56.0f);
                    Avma1e avma1e32222 = PoseTrack_gYxXJROzL.f6rOkeW;
                    PoseTrack_ZG7Yauy f6rOkeW102222 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                    tjvwl whjgU52222 = kw71SC.whjgU(16.0f);
                    HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2);
                    NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn2) {
                    }
                    NypfFTf3 = new Xp2aC(oeH2scV0n2, bcoboemnl3, bcoboemnl24, i5);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                    EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf3, pCMOplmOO72222, false, whjgU52222, f6rOkeW102222, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1373687673, new VCIQp(17, clntcv2m), a9wpCYS2), a9wpCYS2, 805306416, 484);
                    a9wpCYS2.rGxYDgGQl();
                    a9wpCYS2.O6GpiiET();
                } else if (((String) bcoboemnl4.getValue()) != null) {
                    a9wpCYS.rinpGNjq6(-66727309);
                    UgSSdblux6 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                    uTZMx f6rOkeW11 = f5wae.f6rOkeW(as1Var, ncUaWNd2, a9wpCYS, 54);
                    int hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr6 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH5 = hnbcH(a9wpCYS, UgSSdblux6);
                    OeH2scV0n f6rOkeW12 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW12);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO8 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW11, a9wpCYS, efpUr6);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode5))) {
                        v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS, hashCode5, pCMOplmOO8);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH5);
                    PKZt48 DeqBrqJkz = EffectDef_mkhcLAB.DeqBrqJkz();
                    DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                    PoseTrack_kDhNd.f6rOkeW(DeqBrqJkz, "Failed", K1RHrz.wZgCypW(ag92vGOx17, 100.0f), XcKdE5p6S.l844Z(), a9wpCYS, 3504, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 24.0f));
                    String YYlOdBqV = clntcv2m.YYlOdBqV();
                    int i12 = FLGa5.LyrUgTu;
                    long qLct9R1Ik4 = Model3D_ts1.qLct9R1Ik();
                    long kYyJL6z5 = EffectDef_swMCD5Wa.kYyJL6z(24);
                    ZSYDwg6 zSYDwg63 = ZSYDwg6.AAWjF6fH;
                    PoseTrack_SOH0xex.whjgU(YYlOdBqV, null, qLct9R1Ik4, kYyJL6z5, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 8.0f));
                    String str8 = (String) bcoboemnl4.getValue();
                    if (str8 == null) {
                        str8 = clntcv2m.de7EoyJjq();
                    }
                    PoseTrack_SOH0xex.whjgU(str8, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 48.0f));
                    if (K9OlLG(bcoboemnl14)) {
                        fHeMXd0 wZgCypW4 = wZgCypW(bcoboemnl13);
                        Model3D_ts1 ts1Var = GrZwg.QVd7WzeM;
                        String rj2oTU2 = rj2oTU(bcoboemnl7);
                        ts1Var.getClass();
                        grZwg2 = Timeline_lEaEuxc.Nz1TwXGk(wZgCypW4, Model3D_ts1.LyrUgTu(rj2oTU2));
                    }
                    boolean pCMOplmOO9 = a9wpCYS.pCMOplmOO(Ads_z) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.HFMOOd6dn(oeH2scV0n) | a9wpCYS.ADIKda(context) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.HFMOOd6dn(str2) | a9wpCYS.HFMOOd6dn(xiow1c) | a9wpCYS.ADIKda(clntcv2m);
                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                    if (pCMOplmOO9) {
                        obj4 = obj13;
                    } else {
                        obj4 = obj13;
                        if (NypfFTf7 != obj4) {
                            a9wpCYS2 = a9wpCYS;
                            obj5 = obj4;
                            grZwg = grZwg2;
                            dLG4I dlg4i = (dLG4I) NypfFTf7;
                            NypfFTf2 = a9wpCYS2.NypfFTf();
                            if (NypfFTf2 == obj5) {
                                NypfFTf2 = new UI_l9NrQ9(bcoboemnl4, bcoboemnl13, bcoboemnl14, bcoboemnl21, 23);
                                a9wpCYS2.IlzY9q(NypfFTf2);
                            }
                            EffectDef_ahYTF0COw.pCMOplmOO(grZwg, dlg4i, (OeH2scV0n) NypfFTf2, a9wpCYS2, 384);
                            a9wpCYS2.rGxYDgGQl();
                            a9wpCYS2.O6GpiiET();
                        }
                    }
                    obj5 = obj4;
                    grZwg = grZwg2;
                    Object obj15 = new dLG4I() { // from class: N2uPR
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj16) {
                            GrZwg grZwg3 = (GrZwg) obj16;
                            grZwg3.getClass();
                            bcoboemnl7.setValue(grZwg3.ADIKda);
                            bcOBOeMNL bcoboemnl31 = bcoboemnl4;
                            bcoboemnl31.setValue(null);
                            bcOBOeMNL bcoboemnl32 = bcoboemnl13;
                            bcoboemnl32.setValue(null);
                            bcOBOeMNL bcoboemnl33 = bcoboemnl14;
                            EffectDef_wMIEmhTEE.VqSO4Lt(bcoboemnl33, false);
                            bcOBOeMNL bcoboemnl34 = bcoboemnl;
                            if (!((Boolean) bcoboemnl34.getValue()).booleanValue()) {
                                bcOBOeMNL bcoboemnl35 = bcoboemnl2;
                                if (!EffectDef_wMIEmhTEE.LjzdkTaiR(bcoboemnl35)) {
                                    bcOBOeMNL bcoboemnl36 = bcoboemnl11;
                                    if (!((Boolean) bcoboemnl36.getValue()).booleanValue()) {
                                        boolean z10 = Ads_z;
                                        umLoksz umloksz2 = umloksz;
                                        bcOBOeMNL bcoboemnl37 = bcoboemnl12;
                                        if (z10) {
                                            EffectDef_wMIEmhTEE.JDp16(z2, oeH2scV0n, umloksz2, bcoboemnl36, bcoboemnl37);
                                        } else {
                                            EffectDef_wMIEmhTEE.wDcZsq(umloksz2, bcoboemnl34, bcoboemnl35, cc6426, bcoboemnl21, bcoboemnl31, bcoboemnl32, bcoboemnl33, context, str, str2, xiow1c, clntcv2m, bcoboemnl9, bcoboemnl10, bcoboemnl5, bcoboemnl15, bcoboemnl37, bcoboemnl22, grZwg3);
                                        }
                                    }
                                }
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.IlzY9q(obj15);
                    NypfFTf7 = obj15;
                    dLG4I dlg4i2 = (dLG4I) NypfFTf7;
                    NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (NypfFTf2 == obj5) {
                    }
                    EffectDef_ahYTF0COw.pCMOplmOO(grZwg, dlg4i2, (OeH2scV0n) NypfFTf2, a9wpCYS2, 384);
                    a9wpCYS2.rGxYDgGQl();
                    a9wpCYS2.O6GpiiET();
                } else if (((OtmiHZcyb) bcoboemnl5.getValue()) != null) {
                    a9wpCYS.rinpGNjq6(-64300443);
                    final OtmiHZcyb otmiHZcyb = (OtmiHZcyb) bcoboemnl5.getValue();
                    otmiHZcyb.getClass();
                    xxxBs8 l844Z2 = K1RHrz.l844Z(ag92vGOx17);
                    uTZMx f6rOkeW13 = f5wae.f6rOkeW(glnyys, ncUaWNd2, a9wpCYS, 48);
                    int hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr7 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH6 = hnbcH(a9wpCYS, l844Z2);
                    OeH2scV0n f6rOkeW14 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW14);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO10 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW13, a9wpCYS, efpUr7);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS, hashCode6, pCMOplmOO10);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH6);
                    String z8Yj7 = clntcv2m.z8Yj7();
                    int i13 = FLGa5.LyrUgTu;
                    long qLct9R1Ik5 = Model3D_ts1.qLct9R1Ik();
                    long kYyJL6z6 = EffectDef_swMCD5Wa.kYyJL6z(18);
                    ZSYDwg6 zSYDwg64 = ZSYDwg6.AAWjF6fH;
                    PoseTrack_SOH0xex.whjgU(z8Yj7, null, qLct9R1Ik5, kYyJL6z6, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 4.0f));
                    String ZL7Jf = clntcv2m.ZL7Jf();
                    DataModel_V5wTnZ v5wTnZ5 = XcKdE5p6S.f6rOkeW;
                    PoseTrack_SOH0xex.whjgU(ZL7Jf, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 8.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 16.0f));
                    String UgSSdblux16 = otmiHZcyb.UgSSdblux();
                    float f6rOkeW15 = xiow1c.f6rOkeW();
                    UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                    QVd7WzeM(UgSSdblux16, f6rOkeW15, UgSSdblux4.l844Z(new LayoutWeightElement(1.0f, true)), a9wpCYS, 0);
                    PoseTrack_SOH0xex.whjgU(otmiHZcyb.HFMOOd6dn() + "x" + otmiHZcyb.ul9uLJUM() + " @ " + otmiHZcyb.ezDzCv6() + " FPS", null, XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    if (otmiHZcyb.whjgU()) {
                        a9wpCYS.rinpGNjq6(-443468437);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 4.0f));
                        PoseTrack_SOH0xex.whjgU(clntcv2m.Loe3uKY8R(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 16.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    } else {
                        a9wpCYS.rinpGNjq6(-486269207);
                    }
                    a9wpCYS.O6GpiiET();
                    if (otmiHZcyb.f6rOkeW()) {
                        a9wpCYS.rinpGNjq6(-442979443);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 4.0f));
                        PoseTrack_SOH0xex.whjgU(clntcv2m.Pn6a3(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 16.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                    } else {
                        a9wpCYS.rinpGNjq6(-486269207);
                    }
                    a9wpCYS.O6GpiiET();
                    if (otmiHZcyb.l844Z()) {
                        a9wpCYS.rinpGNjq6(539915164);
                        NypfFTf(4.0f, 16.0f, a9wpCYS, 54);
                    } else {
                        a9wpCYS.rinpGNjq6(-486269207);
                    }
                    a9wpCYS.O6GpiiET();
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 16.0f));
                    UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                    wf0ukyY f6rOkeW16 = CLSlJ9DB.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS, 6);
                    int hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr8 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH7 = hnbcH(a9wpCYS, UgSSdblux5);
                    OeH2scV0n f6rOkeW17 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW17);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH2 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW16, a9wpCYS, efpUr8);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode7))) {
                        v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS, hashCode7, AAWjF6fH2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH7);
                    boolean z10 = !O6GpiiET(bcoboemnl25) && ((OeH2scV0n) bcoboemnl26.getValue()) == null;
                    ezDzCv64 = jBDvxFC2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                    xxxBs8 pCMOplmOO11 = K1RHrz.pCMOplmOO(ezDzCv64, 56.0f);
                    Avma1e avma1e4 = PoseTrack_gYxXJROzL.f6rOkeW;
                    PoseTrack_ZG7Yauy ezDzCv611 = PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.yzolvGg(), a9wpCYS);
                    tjvwl whjgU6 = kw71SC.whjgU(16.0f);
                    PNx7Pcb6 f6rOkeW18 = EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.UgSSdblux(), 1.0f);
                    boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(otmiHZcyb);
                    Object NypfFTf8 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn5 || NypfFTf8 == obj13) {
                        bcoboemnl29 = bcoboemnl5;
                        Object p0i3w26s = new GLRender_p0i3W26S(8, otmiHZcyb, bcoboemnl29, bcoboemnl21);
                        a9wpCYS.IlzY9q(p0i3w26s);
                        obj3 = p0i3w26s;
                    } else {
                        bcoboemnl29 = bcoboemnl5;
                        obj3 = NypfFTf8;
                    }
                    EffectDef_q6Jrxn.pCMOplmOO((OeH2scV0n) obj3, pCMOplmOO11, z10, whjgU6, ezDzCv611, f6rOkeW18, null, EffectDef_ahYTF0COw.ABtCvv(-2029800861, new VCIQp(18, clntcv2m), a9wpCYS), a9wpCYS, 806879232, 416);
                    boolean z11 = !O6GpiiET(bcoboemnl25) && ((OeH2scV0n) bcoboemnl26.getValue()) == null;
                    ezDzCv65 = jBDvxFC2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                    xxxBs8 pCMOplmOO12 = K1RHrz.pCMOplmOO(ezDzCv65, 56.0f);
                    PoseTrack_ZG7Yauy f6rOkeW19 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS);
                    tjvwl whjgU7 = kw71SC.whjgU(16.0f);
                    boolean ADIKda4 = a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(sqkxmv2h) | a9wpCYS.ADIKda(umloksz) | a9wpCYS.HFMOOd6dn(otmiHZcyb) | a9wpCYS.ADIKda(clntcv2m);
                    Object NypfFTf9 = a9wpCYS.NypfFTf();
                    if (ADIKda4 || NypfFTf9 == obj13) {
                        final int i14 = 0;
                        final bcOBOeMNL bcoboemnl31 = bcoboemnl29;
                        Object obj16 = new OeH2scV0n() { // from class: zftVH
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i15 = i14;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                bcOBOeMNL bcoboemnl32 = bcoboemnl26;
                                sqkxMv2h sqkxmv2h2 = sqkxmv2h;
                                Object obj17 = otmiHZcyb;
                                switch (i15) {
                                    case 0:
                                        OtmiHZcyb otmiHZcyb2 = (OtmiHZcyb) obj17;
                                        bcOBOeMNL bcoboemnl33 = bcoboemnl25;
                                        if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl33)) {
                                            umLoksz umloksz2 = umloksz;
                                            Context context4 = context;
                                            EffectDef_wMIEmhTEE.rDKpR1(context4, sqkxmv2h2, bcoboemnl33, bcoboemnl32, new ntWU16Won(umloksz2, bcoboemnl33, context4, otmiHZcyb2, clntcv2m, bcoboemnl23, bcoboemnl31, bcoboemnl3, bcoboemnl13, bcoboemnl4, 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        NIurx nIurx3 = (NIurx) obj17;
                                        bcOBOeMNL bcoboemnl34 = bcoboemnl25;
                                        if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl34)) {
                                            umLoksz umloksz3 = umloksz;
                                            Context context5 = context;
                                            EffectDef_wMIEmhTEE.rDKpR1(context5, sqkxmv2h2, bcoboemnl34, bcoboemnl32, new ntWU16Won(umloksz3, bcoboemnl34, context5, nIurx3, clntcv2m, bcoboemnl23, bcoboemnl31, bcoboemnl3, bcoboemnl13, bcoboemnl4, 2));
                                            break;
                                        }
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        bcoboemnl30 = bcoboemnl25;
                        clntcv2m3 = clntcv2m;
                        a9wpCYS.IlzY9q(obj16);
                        NypfFTf9 = obj16;
                    } else {
                        bcoboemnl30 = bcoboemnl25;
                        clntcv2m3 = clntcv2m;
                    }
                    EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf9, pCMOplmOO12, z11, whjgU7, f6rOkeW19, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-790220891, new PoseTrack_lAzwWBu5(clntcv2m3, bcoboemnl30, 5), a9wpCYS), a9wpCYS, 805306368, 480);
                    a9wpCYS.rGxYDgGQl();
                    a9wpCYS.rGxYDgGQl();
                    a9wpCYS.O6GpiiET();
                    a9wpCYS2 = a9wpCYS;
                } else {
                    if (((NIurx) bcoboemnl6.getValue()) != null) {
                        a9wpCYS.rinpGNjq6(-57389551);
                        NIurx nIurx3 = (NIurx) bcoboemnl6.getValue();
                        nIurx3.getClass();
                        xxxBs8 l844Z3 = K1RHrz.l844Z(ag92vGOx17);
                        uTZMx f6rOkeW20 = f5wae.f6rOkeW(glnyys, ncUaWNd2, a9wpCYS, 48);
                        int hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                        SLvc5Mh efpUr9 = a9wpCYS.efpUr();
                        xxxBs8 hnbcH8 = hnbcH(a9wpCYS, l844Z3);
                        OeH2scV0n f6rOkeW21 = aeKBw8qF.f6rOkeW();
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.JDp16()) {
                            a9wpCYS.ETXmI(f6rOkeW21);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi pCMOplmOO13 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW20, a9wpCYS, efpUr9);
                        if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode8))) {
                            v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS, hashCode8, pCMOplmOO13);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH8);
                        String vBlBvCZc = clntcv2m.vBlBvCZc();
                        int i15 = FLGa5.LyrUgTu;
                        long qLct9R1Ik6 = Model3D_ts1.qLct9R1Ik();
                        long kYyJL6z7 = EffectDef_swMCD5Wa.kYyJL6z(18);
                        ZSYDwg6 zSYDwg65 = ZSYDwg6.AAWjF6fH;
                        PoseTrack_SOH0xex.whjgU(vBlBvCZc, null, qLct9R1Ik6, kYyJL6z7, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 4.0f));
                        String ZL7Jf2 = clntcv2m.ZL7Jf();
                        DataModel_V5wTnZ v5wTnZ6 = XcKdE5p6S.f6rOkeW;
                        PoseTrack_SOH0xex.whjgU(ZL7Jf2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 8.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 16.0f));
                        UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                        nRQYckxJL(nIurx3.f6rOkeW(), nIurx3.ezDzCv6 / EffectDef_p54LN8d.wDcZsq(nIurx3.ul9uLJUM, 1), UgSSdblux2.l844Z(new LayoutWeightElement(1.0f, true)), a9wpCYS, 0);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 10.0f));
                        PoseTrack_SOH0xex.whjgU(nIurx3.ezDzCv6 + "x" + nIurx3.ul9uLJUM + " PNG · " + NrZbcH(nIurx3.whjgU()), null, XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
                        if (nIurx3.UgSSdblux) {
                            a9wpCYS5.rinpGNjq6(-579388598);
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.pCMOplmOO(ag92vGOx17, 4.0f));
                            obj = nIurx3;
                            ag92vGOx1 = ag92vGOx17;
                            PoseTrack_SOH0xex.whjgU(clntcv2m.Loe3uKY8R(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx17, 16.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.LyrUgTu(), EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, SZcY8lIx.f6rOkeW(), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                            a9wpCYS5 = a9wpCYS;
                        } else {
                            obj = nIurx3;
                            ag92vGOx1 = ag92vGOx17;
                            a9wpCYS5.rinpGNjq6(-629148248);
                        }
                        a9wpCYS5.O6GpiiET();
                        Ag92vGOx1 ag92vGOx110 = ag92vGOx1;
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.pCMOplmOO(ag92vGOx110, 16.0f));
                        UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx110, 1.0f);
                        wf0ukyY f6rOkeW22 = CLSlJ9DB.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS5, 6);
                        int hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                        SLvc5Mh efpUr10 = a9wpCYS5.efpUr();
                        xxxBs8 hnbcH9 = hnbcH(a9wpCYS5, UgSSdblux3);
                        OeH2scV0n f6rOkeW23 = aeKBw8qF.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(f6rOkeW23);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi AAWjF6fH3 = H6OWkXZ5h.AAWjF6fH(a9wpCYS5, f6rOkeW22, a9wpCYS5, efpUr10);
                        if (a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode9))) {
                            v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS5, hashCode9, AAWjF6fH3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH9);
                        boolean z12 = !O6GpiiET(bcoboemnl25) && ((OeH2scV0n) bcoboemnl26.getValue()) == null;
                        ezDzCv62 = jBDvxFC2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                        xxxBs8 pCMOplmOO14 = K1RHrz.pCMOplmOO(ezDzCv62, 56.0f);
                        Avma1e avma1e5 = PoseTrack_gYxXJROzL.f6rOkeW;
                        PoseTrack_ZG7Yauy ezDzCv612 = PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.yzolvGg(), a9wpCYS5);
                        tjvwl whjgU8 = kw71SC.whjgU(16.0f);
                        PNx7Pcb6 f6rOkeW24 = EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.UgSSdblux(), 1.0f);
                        final Object obj17 = obj;
                        boolean HFMOOd6dn6 = a9wpCYS5.HFMOOd6dn(obj17);
                        Object NypfFTf10 = a9wpCYS5.NypfFTf();
                        if (HFMOOd6dn6) {
                            obj2 = obj13;
                        } else {
                            obj2 = obj13;
                            if (NypfFTf10 != obj2) {
                                f = 16.0f;
                                bcoboemnl27 = bcoboemnl6;
                                PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                                EffectDef_q6Jrxn.pCMOplmOO((OeH2scV0n) NypfFTf10, pCMOplmOO14, z12, whjgU8, ezDzCv612, f6rOkeW24, null, EffectDef_ahYTF0COw.ABtCvv(-2143411356, new VCIQp(19, clntcv2m), a9wpCYS5), a9wpCYS6, 806879232, 416);
                                boolean z13 = O6GpiiET(bcoboemnl25) && ((OeH2scV0n) bcoboemnl26.getValue()) == null;
                                ezDzCv63 = jBDvxFC2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                                xxxBs8 pCMOplmOO15 = K1RHrz.pCMOplmOO(ezDzCv63, 56.0f);
                                PoseTrack_ZG7Yauy f6rOkeW25 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS6);
                                tjvwl whjgU9 = kw71SC.whjgU(f);
                                ADIKda2 = a9wpCYS6.ADIKda(context) | a9wpCYS6.ADIKda(sqkxmv2h) | a9wpCYS6.ADIKda(umloksz) | a9wpCYS6.HFMOOd6dn(obj17) | a9wpCYS6.ADIKda(clntcv2m);
                                NypfFTf = a9wpCYS6.NypfFTf();
                                if (!ADIKda2 || NypfFTf == obj2) {
                                    final int i16 = 1;
                                    final bcOBOeMNL bcoboemnl32 = bcoboemnl27;
                                    bcoboemnl28 = bcoboemnl25;
                                    Object obj18 = new OeH2scV0n() { // from class: zftVH
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i152 = i16;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            bcOBOeMNL bcoboemnl322 = bcoboemnl26;
                                            sqkxMv2h sqkxmv2h2 = sqkxmv2h;
                                            Object obj172 = obj17;
                                            switch (i152) {
                                                case 0:
                                                    OtmiHZcyb otmiHZcyb2 = (OtmiHZcyb) obj172;
                                                    bcOBOeMNL bcoboemnl33 = bcoboemnl28;
                                                    if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl33)) {
                                                        umLoksz umloksz2 = umloksz;
                                                        Context context4 = context;
                                                        EffectDef_wMIEmhTEE.rDKpR1(context4, sqkxmv2h2, bcoboemnl33, bcoboemnl322, new ntWU16Won(umloksz2, bcoboemnl33, context4, otmiHZcyb2, clntcv2m, bcoboemnl32, bcoboemnl24, bcoboemnl3, bcoboemnl13, bcoboemnl4, 3));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    NIurx nIurx32 = (NIurx) obj172;
                                                    bcOBOeMNL bcoboemnl34 = bcoboemnl28;
                                                    if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl34)) {
                                                        umLoksz umloksz3 = umloksz;
                                                        Context context5 = context;
                                                        EffectDef_wMIEmhTEE.rDKpR1(context5, sqkxmv2h2, bcoboemnl34, bcoboemnl322, new ntWU16Won(umloksz3, bcoboemnl34, context5, nIurx32, clntcv2m, bcoboemnl32, bcoboemnl24, bcoboemnl3, bcoboemnl13, bcoboemnl4, 2));
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    clntcv2m2 = clntcv2m;
                                    a9wpCYS6.IlzY9q(obj18);
                                    NypfFTf = obj18;
                                } else {
                                    bcoboemnl28 = bcoboemnl25;
                                    clntcv2m2 = clntcv2m;
                                }
                                EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf, pCMOplmOO15, z13, whjgU9, f6rOkeW25, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-903831386, new PoseTrack_lAzwWBu5(clntcv2m2, bcoboemnl28, 6), a9wpCYS6), a9wpCYS6, 805306368, 480);
                                a9wpCYS2 = a9wpCYS6;
                                a9wpCYS2.rGxYDgGQl();
                                a9wpCYS2.rGxYDgGQl();
                            }
                        }
                        f = 16.0f;
                        bcoboemnl27 = bcoboemnl6;
                        NypfFTf10 = new Q4tmNhX(obj17, 20, bcoboemnl27);
                        a9wpCYS5.IlzY9q(NypfFTf10);
                        PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS5;
                        EffectDef_q6Jrxn.pCMOplmOO((OeH2scV0n) NypfFTf10, pCMOplmOO14, z12, whjgU8, ezDzCv612, f6rOkeW24, null, EffectDef_ahYTF0COw.ABtCvv(-2143411356, new VCIQp(19, clntcv2m), a9wpCYS5), a9wpCYS62, 806879232, 416);
                        if (O6GpiiET(bcoboemnl25)) {
                        }
                        ezDzCv63 = jBDvxFC2.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                        xxxBs8 pCMOplmOO152 = K1RHrz.pCMOplmOO(ezDzCv63, 56.0f);
                        PoseTrack_ZG7Yauy f6rOkeW252 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.f6rOkeW(), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS62);
                        tjvwl whjgU92 = kw71SC.whjgU(f);
                        ADIKda2 = a9wpCYS62.ADIKda(context) | a9wpCYS62.ADIKda(sqkxmv2h) | a9wpCYS62.ADIKda(umloksz) | a9wpCYS62.HFMOOd6dn(obj17) | a9wpCYS62.ADIKda(clntcv2m);
                        NypfFTf = a9wpCYS62.NypfFTf();
                        if (ADIKda2) {
                        }
                        final int i162 = 1;
                        final bcOBOeMNL bcoboemnl322 = bcoboemnl27;
                        bcoboemnl28 = bcoboemnl25;
                        Object obj182 = new OeH2scV0n() { // from class: zftVH
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i152 = i162;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                bcOBOeMNL bcoboemnl3222 = bcoboemnl26;
                                sqkxMv2h sqkxmv2h2 = sqkxmv2h;
                                Object obj172 = obj17;
                                switch (i152) {
                                    case 0:
                                        OtmiHZcyb otmiHZcyb2 = (OtmiHZcyb) obj172;
                                        bcOBOeMNL bcoboemnl33 = bcoboemnl28;
                                        if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl33)) {
                                            umLoksz umloksz2 = umloksz;
                                            Context context4 = context;
                                            EffectDef_wMIEmhTEE.rDKpR1(context4, sqkxmv2h2, bcoboemnl33, bcoboemnl3222, new ntWU16Won(umloksz2, bcoboemnl33, context4, otmiHZcyb2, clntcv2m, bcoboemnl322, bcoboemnl24, bcoboemnl3, bcoboemnl13, bcoboemnl4, 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        NIurx nIurx32 = (NIurx) obj172;
                                        bcOBOeMNL bcoboemnl34 = bcoboemnl28;
                                        if (!EffectDef_wMIEmhTEE.O6GpiiET(bcoboemnl34)) {
                                            umLoksz umloksz3 = umloksz;
                                            Context context5 = context;
                                            EffectDef_wMIEmhTEE.rDKpR1(context5, sqkxmv2h2, bcoboemnl34, bcoboemnl3222, new ntWU16Won(umloksz3, bcoboemnl34, context5, nIurx32, clntcv2m, bcoboemnl322, bcoboemnl24, bcoboemnl3, bcoboemnl13, bcoboemnl4, 2));
                                            break;
                                        }
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        clntcv2m2 = clntcv2m;
                        a9wpCYS62.IlzY9q(obj182);
                        NypfFTf = obj182;
                        EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf, pCMOplmOO152, z13, whjgU92, f6rOkeW252, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-903831386, new PoseTrack_lAzwWBu5(clntcv2m2, bcoboemnl28, 6), a9wpCYS62), a9wpCYS62, 805306368, 480);
                        a9wpCYS2 = a9wpCYS62;
                        a9wpCYS2.rGxYDgGQl();
                        a9wpCYS2.rGxYDgGQl();
                    } else {
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.rinpGNjq6(-105634541);
                    }
                    a9wpCYS2.O6GpiiET();
                }
            }
        } else {
            a9wpCYS.rinpGNjq6(-84545458);
            xxxBs8 l844Z4 = K1RHrz.l844Z(ag92vGOx17);
            uTZMx f6rOkeW26 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS, 0);
            int hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr11 = a9wpCYS.efpUr();
            xxxBs8 hnbcH10 = hnbcH(a9wpCYS, l844Z4);
            OeH2scV0n f6rOkeW27 = aeKBw8qF.f6rOkeW();
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(f6rOkeW27);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO16 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW26, a9wpCYS, efpUr11);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode10))) {
                v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS, hashCode10, pCMOplmOO16);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH10);
            UgSSdblux11 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
            xxxBs8 K9OlLG2 = PoseTrack_fr1.K9OlLG(UgSSdblux11, PoseTrack_fr1.QVd7WzeM(a9wpCYS));
            uTZMx f6rOkeW28 = f5wae.f6rOkeW(new xCKivj(24.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS, 54);
            int hashCode11 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr12 = a9wpCYS.efpUr();
            xxxBs8 hnbcH11 = hnbcH(a9wpCYS, K9OlLG2);
            OeH2scV0n f6rOkeW29 = aeKBw8qF.f6rOkeW();
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(f6rOkeW29);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO17 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW28, a9wpCYS, efpUr12);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode11))) {
                v9PYFr2V.rGxYDgGQl(hashCode11, a9wpCYS, hashCode11, pCMOplmOO17);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH11);
            String wle3RIFd = clntcv2m.wle3RIFd();
            int i17 = FLGa5.LyrUgTu;
            long qLct9R1Ik7 = Model3D_ts1.qLct9R1Ik();
            long kYyJL6z8 = EffectDef_swMCD5Wa.kYyJL6z(18);
            ZSYDwg6 zSYDwg66 = ZSYDwg6.AAWjF6fH;
            PoseTrack_SOH0xex.whjgU(wle3RIFd, null, qLct9R1Ik7, kYyJL6z8, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            xxxBs8 HFMOOd6dn7 = androidx.compose.animation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx17);
            uTZMx f6rOkeW30 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS, 6);
            int hashCode12 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr13 = a9wpCYS.efpUr();
            xxxBs8 hnbcH12 = hnbcH(a9wpCYS, HFMOOd6dn7);
            OeH2scV0n f6rOkeW31 = aeKBw8qF.f6rOkeW();
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(f6rOkeW31);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO18 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW30, a9wpCYS, efpUr13);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode12))) {
                v9PYFr2V.rGxYDgGQl(hashCode12, a9wpCYS, hashCode12, pCMOplmOO18);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH12);
            String knEam5CU = clntcv2m.knEam5CU();
            DataModel_V5wTnZ v5wTnZ7 = XcKdE5p6S.f6rOkeW;
            PoseTrack_SOH0xex.whjgU(knEam5CU, null, XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(14), null, EffectDef_ts0.ABtCvv(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            UgSSdblux12 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
            wf0ukyY f6rOkeW32 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS, 6);
            int hashCode13 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr14 = a9wpCYS.efpUr();
            xxxBs8 hnbcH13 = hnbcH(a9wpCYS, UgSSdblux12);
            OeH2scV0n f6rOkeW33 = aeKBw8qF.f6rOkeW();
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(f6rOkeW33);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH4 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW32, a9wpCYS, efpUr14);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode13))) {
                v9PYFr2V.rGxYDgGQl(hashCode13, a9wpCYS, hashCode13, AAWjF6fH4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH13);
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8("720p", "1080p", "4K");
            a9wpCYS.rinpGNjq6(543571345);
            Iterator it = w1oFEcp8.iterator();
            while (it.hasNext()) {
                String str9 = (String) it.next();
                boolean efpUr15 = EffectDef_kpF3wsvz.efpUr(rj2oTU(bcoboemnl7), str9);
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                DataModel_V5wTnZ v5wTnZ8 = XcKdE5p6S.f6rOkeW;
                Iterator it2 = it;
                xxxBs8 whjgU10 = MediaCodec_X5PRUel.whjgU(layoutWeightElement, efpUr15 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.ADIKda(), kw71SC.whjgU(12.0f));
                DataModel_V5wTnZ v5wTnZ9 = XcKdE5p6S.f6rOkeW;
                xxxBs8 K9OlLG3 = EffectDef_rFNUJbAal.K9OlLG(whjgU10, 1.0f, efpUr15 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.UgSSdblux(), kw71SC.whjgU(12.0f));
                boolean HFMOOd6dn8 = a9wpCYS.HFMOOd6dn(str9);
                Object NypfFTf11 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn8 || NypfFTf11 == obj13) {
                    Object jmv7chvzh = new jMv7cHVzh(str9, bcoboemnl7);
                    a9wpCYS.IlzY9q(jmv7chvzh);
                    obj12 = jmv7chvzh;
                } else {
                    obj12 = NypfFTf11;
                }
                xxxBs8 K9OlLG4 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG3, false, null, null, (OeH2scV0n) obj12, 15), TimelineKeyframeEngine.ezDzCv6, 14.0f, 1);
                BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                int hashCode14 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                SLvc5Mh efpUr16 = a9wpCYS.efpUr();
                xxxBs8 hnbcH14 = hnbcH(a9wpCYS, K9OlLG4);
                OeH2scV0n QVd7WzeM4 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
                if (a9wpCYS.JDp16()) {
                    a9wpCYS.ETXmI(QVd7WzeM4);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi ADIKda5 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM4, a9wpCYS, efpUr16);
                if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode14))) {
                    v9PYFr2V.rGxYDgGQl(hashCode14, a9wpCYS, hashCode14, ADIKda5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH14);
                int i18 = FLGa5.LyrUgTu;
                long onAccentComposeColor = efpUr15 ? ThemeColorManager.getOnAccentComposeColor() : Model3D_ts1.qLct9R1Ik();
                ZSYDwg6 zSYDwg67 = ZSYDwg6.AAWjF6fH;
                PoseTrack_SOH0xex.whjgU(str9, null, onAccentComposeColor, EffectDef_swMCD5Wa.kYyJL6z(14), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                a9wpCYS.rGxYDgGQl();
                it = it2;
            }
            a9wpCYS.O6GpiiET();
            a9wpCYS.rGxYDgGQl();
            EffectDef_ahYTF0COw.ETXmI((P3kFyK0g4) bcoboemnl8.getValue(), a9wpCYS, 0);
            a9wpCYS.rGxYDgGQl();
            xxxBs8 HFMOOd6dn9 = androidx.compose.animation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx17);
            uTZMx f6rOkeW34 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS, 6);
            int hashCode15 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr17 = a9wpCYS.efpUr();
            xxxBs8 hnbcH15 = hnbcH(a9wpCYS, HFMOOd6dn9);
            OeH2scV0n QVd7WzeM5 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(QVd7WzeM5);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO19 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW34, a9wpCYS, efpUr17);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode15))) {
                v9PYFr2V.rGxYDgGQl(hashCode15, a9wpCYS, hashCode15, pCMOplmOO19);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH15);
            String cmdWVZxSM = clntcv2m.cmdWVZxSM();
            DataModel_V5wTnZ v5wTnZ10 = XcKdE5p6S.f6rOkeW;
            long yzolvGg2 = XcKdE5p6S.yzolvGg();
            long kYyJL6z9 = EffectDef_swMCD5Wa.kYyJL6z(14);
            ZSYDwg6 zSYDwg68 = ZSYDwg6.AAWjF6fH;
            PoseTrack_SOH0xex.whjgU(cmdWVZxSM, null, yzolvGg2, kYyJL6z9, null, EffectDef_ts0.ABtCvv(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            UgSSdblux13 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
            wf0ukyY f6rOkeW35 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS, 6);
            int hashCode16 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
            SLvc5Mh efpUr18 = a9wpCYS.efpUr();
            xxxBs8 hnbcH16 = hnbcH(a9wpCYS, UgSSdblux13);
            OeH2scV0n f6rOkeW36 = aeKBw8qF.f6rOkeW();
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.JDp16()) {
                a9wpCYS.ETXmI(f6rOkeW36);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH5 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW35, a9wpCYS, efpUr18);
            if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode16))) {
                v9PYFr2V.rGxYDgGQl(hashCode16, a9wpCYS, hashCode16, AAWjF6fH5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH16);
            List w1oFEcp82 = oq9Xze3p.w1oFEcp8(24, 30, 60);
            a9wpCYS.rinpGNjq6(-111180781);
            Iterator it3 = w1oFEcp82.iterator();
            while (it3.hasNext()) {
                int intValue = ((Number) it3.next()).intValue();
                boolean z14 = u7AVZt5(bcoboemnl9) == intValue;
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f, true);
                DataModel_V5wTnZ v5wTnZ11 = XcKdE5p6S.f6rOkeW;
                Object obj19 = obj13;
                xxxBs8 whjgU11 = MediaCodec_X5PRUel.whjgU(layoutWeightElement2, z14 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.ADIKda(), kw71SC.whjgU(12.0f));
                DataModel_V5wTnZ v5wTnZ12 = XcKdE5p6S.f6rOkeW;
                Iterator it4 = it3;
                xxxBs8 K9OlLG5 = EffectDef_rFNUJbAal.K9OlLG(whjgU11, 1.0f, z14 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.UgSSdblux(), kw71SC.whjgU(12.0f));
                boolean l844Z5 = a9wpCYS.l844Z(intValue);
                Object NypfFTf12 = a9wpCYS.NypfFTf();
                if (l844Z5 || NypfFTf12 == obj19) {
                    z9 = false;
                    Object ea1wo7 = new EA1WO7(intValue, false ? 1 : 0, bcoboemnl9);
                    a9wpCYS.IlzY9q(ea1wo7);
                    obj11 = ea1wo7;
                } else {
                    z9 = false;
                    obj11 = NypfFTf12;
                }
                xxxBs8 K9OlLG6 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG5, false, null, null, (OeH2scV0n) obj11, 15), TimelineKeyframeEngine.ezDzCv6, 14.0f, 1);
                BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj, z9);
                int hashCode17 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                SLvc5Mh efpUr19 = a9wpCYS.efpUr();
                xxxBs8 hnbcH17 = hnbcH(a9wpCYS, K9OlLG6);
                OeH2scV0n QVd7WzeM6 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
                if (a9wpCYS.JDp16()) {
                    a9wpCYS.ETXmI(QVd7WzeM6);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi ADIKda6 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM5, a9wpCYS, efpUr19);
                if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode17))) {
                    v9PYFr2V.rGxYDgGQl(hashCode17, a9wpCYS, hashCode17, ADIKda6);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH17);
                String str10 = intValue + " FPS";
                int i19 = FLGa5.LyrUgTu;
                long onAccentComposeColor2 = z14 ? ThemeColorManager.getOnAccentComposeColor() : Model3D_ts1.qLct9R1Ik();
                ZSYDwg6 zSYDwg69 = ZSYDwg6.AAWjF6fH;
                PoseTrack_SOH0xex.whjgU(str10, null, onAccentComposeColor2, EffectDef_swMCD5Wa.kYyJL6z(14), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                a9wpCYS.rGxYDgGQl();
                it3 = it4;
                obj13 = obj19;
            }
            Object obj20 = obj13;
            a9wpCYS.O6GpiiET();
            a9wpCYS.rGxYDgGQl();
            EffectDef_ahYTF0COw.ADIKda((P3kFyK0g4) bcoboemnl8.getValue(), a9wpCYS, 0);
            a9wpCYS.rGxYDgGQl();
            oV6mVb ov6mvb = (oV6mVb) bcoboemnl10.getValue();
            P3kFyK0g4 p3kFyK0g4 = (P3kFyK0g4) bcoboemnl8.getValue();
            boolean ADIKda7 = a9wpCYS.ADIKda(context3);
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            if (ADIKda7 || NypfFTf13 == obj20) {
                Object w8FEgu = new W8FEgu(context3, bcoboemnl10, 21);
                a9wpCYS.IlzY9q(w8FEgu);
                obj6 = w8FEgu;
            } else {
                obj6 = NypfFTf13;
            }
            EffectDef_kpF3wsvz.rGxYDgGQl(ov6mvb, i, p3kFyK0g4, (dLG4I) obj6, a9wpCYS, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx17, 8.0f));
            P3kFyK0g4 p3kFyK0g42 = (P3kFyK0g4) bcoboemnl8.getValue();
            EffectDef_ahYTF0COw.HFMOOd6dn(str3, p3kFyK0g42 != null ? p3kFyK0g42.f6rOkeW() : null, a9wpCYS, 0);
            Model3D_ts1 ts1Var2 = GrZwg.QVd7WzeM;
            String rj2oTU3 = rj2oTU(bcoboemnl7);
            ts1Var2.getClass();
            GrZwg LyrUgTu3 = Model3D_ts1.LyrUgTu(rj2oTU3);
            float f6rOkeW37 = xiow1c.f6rOkeW();
            int i20 = LyrUgTu3.AAWjF6fH;
            if (f6rOkeW37 >= 1.0f) {
                int round2 = Math.round(i20 * f6rOkeW37);
                round = i20;
                i20 = round2;
            } else {
                round = Math.round(i20 / f6rOkeW37);
            }
            if (i20 % 2 != 0) {
                i20++;
            }
            if (round % 2 != 0) {
                round++;
            }
            String eK9rF7 = clntcv2m.eK9rF7(NrZbcH(j), i20 + "×" + round);
            final umLoksz umloksz2 = umloksz;
            final String str11 = str2;
            boolean pCMOplmOO20 = a9wpCYS.pCMOplmOO(Ads_z) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.ADIKda(umloksz2) | a9wpCYS.HFMOOd6dn(oeH2scV0n) | a9wpCYS.ADIKda(context3) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.HFMOOd6dn(str11) | a9wpCYS.HFMOOd6dn(xiow1c) | a9wpCYS.UgSSdblux(j) | a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf14 = a9wpCYS.NypfFTf();
            if (pCMOplmOO20 || NypfFTf14 == obj20) {
                str6 = eK9rF7;
                z5 = Ads_z;
                obj7 = obj20;
                ag92vGOx14 = ag92vGOx17;
                rn7KVJ = rn7KVJ2;
                jBDvxFC = jBDvxFC2;
                xiow1c2 = xiow1c;
                NypfFTf14 = new OeH2scV0n() { // from class: ll3DzBw8L
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        bcOBOeMNL bcoboemnl33 = bcoboemnl2;
                        if (!EffectDef_wMIEmhTEE.LjzdkTaiR(bcoboemnl33) && !((Boolean) bcoboemnl.getValue()).booleanValue()) {
                            boolean z15 = z5;
                            umLoksz umloksz3 = umloksz2;
                            bcOBOeMNL bcoboemnl34 = bcoboemnl12;
                            if (z15) {
                                EffectDef_wMIEmhTEE.JDp16(z2, oeH2scV0n, umloksz3, bcoboemnl11, bcoboemnl34);
                            } else {
                                bcoboemnl33.setValue(Boolean.TRUE);
                                bcOBOeMNL bcoboemnl35 = bcoboemnl4;
                                bcoboemnl35.setValue(null);
                                bcOBOeMNL bcoboemnl36 = bcoboemnl13;
                                bcoboemnl36.setValue(null);
                                EffectDef_wMIEmhTEE.VqSO4Lt(bcoboemnl14, false);
                                bcoboemnl16.setValue(EffectDef_kpF3wsvz.udFZ2CUi(umloksz3, null, null, new ZNIYCSaD(context3, str, str11, xiow1c2, j, clntcv2m, bcoboemnl7, bcoboemnl9, bcoboemnl6, bcoboemnl36, bcoboemnl35, bcoboemnl15, bcoboemnl34, bcoboemnl33, null), 3));
                            }
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS3 = a9wpCYS;
                context3 = context3;
                str11 = str11;
                str7 = str;
                umloksz2 = umloksz2;
                z6 = z2;
                clntcv2m4 = clntcv2m;
                a9wpCYS3.IlzY9q(NypfFTf14);
            } else {
                str6 = eK9rF7;
                z5 = Ads_z;
                obj7 = obj20;
                clntcv2m4 = clntcv2m;
                ag92vGOx14 = ag92vGOx17;
                rn7KVJ = rn7KVJ2;
                z6 = z2;
                str7 = str;
                jBDvxFC = jBDvxFC2;
                xiow1c2 = xiow1c;
                a9wpCYS3 = a9wpCYS;
            }
            ul9uLJUM(0, a9wpCYS3, (OeH2scV0n) NypfFTf14, str6, z5);
            a9wpCYS3.rGxYDgGQl();
            Ag92vGOx1 ag92vGOx111 = ag92vGOx14;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(ag92vGOx111, 16.0f));
            if (z5) {
                a9wpCYS3.rinpGNjq6(1377094237);
                List list = (List) bcoboemnl15.getValue();
                if (list == null) {
                    list = iSrlW8ZYG.ADIKda;
                }
                w1oFEcp8(list, z6, a9wpCYS3, 0);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(ag92vGOx111, 16.0f));
                if (z3) {
                    a9wpCYS3.rinpGNjq6(1377285755);
                    Integer wG8XtF2 = wG8XtF(bcoboemnl17);
                    boolean booleanValue = ((Boolean) bcoboemnl18.getValue()).booleanValue();
                    int intValue2 = ((Number) bcoboemnl19.getValue()).intValue();
                    boolean z15 = !((Boolean) bcoboemnl18.getValue()).booleanValue() && DepthMeshTextureRenderer.DeqBrqJkz >= 2 && SystemClock.elapsedRealtime() - DepthMeshTextureRenderer.nxY6Wnl <= 1800000;
                    String nccOKIk2y2 = nccOKIk2y(bcoboemnl20);
                    boolean ADIKda8 = a9wpCYS3.ADIKda(context3) | a9wpCYS3.ADIKda(umloksz2) | a9wpCYS3.HFMOOd6dn(str7) | a9wpCYS3.HFMOOd6dn(str11) | a9wpCYS3.HFMOOd6dn(xiow1c2) | a9wpCYS3.ADIKda(clntcv2m4);
                    Object NypfFTf15 = a9wpCYS3.NypfFTf();
                    if (ADIKda8) {
                        obj10 = obj7;
                    } else {
                        obj10 = obj7;
                        if (NypfFTf15 != obj10) {
                            ag92vGOx16 = ag92vGOx111;
                            context2 = context3;
                            clntcv2m5 = clntcv2m4;
                            obj8 = obj10;
                            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS3;
                            f6rOkeW(wG8XtF2, booleanValue, intValue2, z15, nccOKIk2y2, (OeH2scV0n) NypfFTf15, a9wpCYS7, 0);
                            a9wpCYS3 = a9wpCYS7;
                            ag92vGOx15 = ag92vGOx16;
                            f2 = 16.0f;
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(ag92vGOx15, 16.0f));
                        }
                    }
                    final Context context4 = context3;
                    final clnTCv2M clntcv2m7 = clntcv2m4;
                    obj8 = obj10;
                    final umLoksz umloksz3 = umloksz2;
                    final xIoW1C xiow1c3 = xiow1c2;
                    ag92vGOx16 = ag92vGOx111;
                    final String str12 = str11;
                    Object obj21 = new OeH2scV0n() { // from class: XFpszh
                        /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
                        
                            if (r26 < 0) goto L12;
                         */
                        @Override // defpackage.OeH2scV0n
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object f6rOkeW() {
                            long elapsedRealtime;
                            Activity pCMOplmOO21;
                            Context context5 = context4;
                            umLoksz umloksz4 = umloksz3;
                            bcOBOeMNL bcoboemnl33 = bcoboemnl18;
                            bcOBOeMNL bcoboemnl34 = bcoboemnl;
                            bcOBOeMNL bcoboemnl35 = bcoboemnl2;
                            bcOBOeMNL bcoboemnl36 = bcoboemnl20;
                            clnTCv2M clntcv2m8 = clntcv2m7;
                            bcOBOeMNL bcoboemnl37 = bcoboemnl7;
                            DataModel_cC6426 cc64262 = cc6426;
                            bcOBOeMNL bcoboemnl38 = bcoboemnl21;
                            bcOBOeMNL bcoboemnl39 = bcoboemnl4;
                            bcOBOeMNL bcoboemnl40 = bcoboemnl13;
                            bcOBOeMNL bcoboemnl41 = bcoboemnl14;
                            String str13 = str7;
                            String str14 = str12;
                            xIoW1C xiow1c4 = xiow1c3;
                            bcOBOeMNL bcoboemnl42 = bcoboemnl9;
                            bcOBOeMNL bcoboemnl43 = bcoboemnl10;
                            bcOBOeMNL bcoboemnl44 = bcoboemnl5;
                            bcOBOeMNL bcoboemnl45 = bcoboemnl15;
                            bcOBOeMNL bcoboemnl46 = bcoboemnl12;
                            bcOBOeMNL bcoboemnl47 = bcoboemnl22;
                            if (!((Boolean) bcoboemnl33.getValue()).booleanValue() && !((Boolean) bcoboemnl34.getValue()).booleanValue() && !EffectDef_wMIEmhTEE.LjzdkTaiR(bcoboemnl35)) {
                                if (DepthMeshTextureRenderer.DeqBrqJkz < 2 || SystemClock.elapsedRealtime() - DepthMeshTextureRenderer.nxY6Wnl > 1800000) {
                                    elapsedRealtime = DepthMeshTextureRenderer.nxY6Wnl - SystemClock.elapsedRealtime();
                                }
                                elapsedRealtime = 0;
                                if (elapsedRealtime <= 0 && (pCMOplmOO21 = EffectDef_bapWYK.pCMOplmOO(context5)) != null) {
                                    bcoboemnl33.setValue(Boolean.TRUE);
                                    bcoboemnl36.setValue(null);
                                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz4, null, null, new ZWc4x5xRO(pCMOplmOO21, clntcv2m8, bcoboemnl33, umloksz4, bcoboemnl37, bcoboemnl34, bcoboemnl35, cc64262, bcoboemnl38, bcoboemnl39, bcoboemnl40, bcoboemnl41, context5, str13, str14, xiow1c4, bcoboemnl42, bcoboemnl43, bcoboemnl44, bcoboemnl45, bcoboemnl46, bcoboemnl47, bcoboemnl36, null), 3);
                                }
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS3 = a9wpCYS;
                    context2 = context4;
                    umloksz2 = umloksz3;
                    clntcv2m5 = clntcv2m7;
                    a9wpCYS3.IlzY9q(obj21);
                    NypfFTf15 = obj21;
                    PoseTrack_A9wpCYS a9wpCYS72 = a9wpCYS3;
                    f6rOkeW(wG8XtF2, booleanValue, intValue2, z15, nccOKIk2y2, (OeH2scV0n) NypfFTf15, a9wpCYS72, 0);
                    a9wpCYS3 = a9wpCYS72;
                    ag92vGOx15 = ag92vGOx16;
                    f2 = 16.0f;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(ag92vGOx15, 16.0f));
                } else {
                    ag92vGOx15 = ag92vGOx111;
                    context2 = context3;
                    clntcv2m5 = clntcv2m4;
                    f2 = 16.0f;
                    obj8 = obj7;
                    a9wpCYS3.rinpGNjq6(1348785316);
                }
                a9wpCYS3.O6GpiiET();
            } else {
                ag92vGOx15 = ag92vGOx111;
                context2 = context3;
                clntcv2m5 = clntcv2m4;
                f2 = 16.0f;
                obj8 = obj7;
                a9wpCYS3.rinpGNjq6(1348785316);
            }
            a9wpCYS3.O6GpiiET();
            UgSSdblux14 = K1RHrz.UgSSdblux(ag92vGOx15, 1.0f);
            wf0ukyY f6rOkeW38 = CLSlJ9DB.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS3, 6);
            int hashCode18 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
            SLvc5Mh efpUr20 = a9wpCYS3.efpUr();
            xxxBs8 hnbcH18 = hnbcH(a9wpCYS3, UgSSdblux14);
            OeH2scV0n QVd7WzeM7 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS3);
            if (a9wpCYS3.JDp16()) {
                a9wpCYS3.ETXmI(QVd7WzeM7);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH6 = H6OWkXZ5h.AAWjF6fH(a9wpCYS3, f6rOkeW38, a9wpCYS3, efpUr20);
            if (a9wpCYS3.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode18))) {
                v9PYFr2V.rGxYDgGQl(hashCode18, a9wpCYS3, hashCode18, AAWjF6fH6);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH18);
            PoseTrack_JBDvxFC jBDvxFC3 = jBDvxFC;
            ezDzCv66 = jBDvxFC3.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            xxxBs8 pCMOplmOO21 = K1RHrz.pCMOplmOO(ezDzCv66, 56.0f);
            Avma1e avma1e6 = PoseTrack_gYxXJROzL.f6rOkeW;
            DataModel_V5wTnZ v5wTnZ13 = XcKdE5p6S.f6rOkeW;
            EffectDef_q6Jrxn.pCMOplmOO(oeH2scV0n2, pCMOplmOO21, false, kw71SC.whjgU(f2), PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.yzolvGg(), a9wpCYS3), EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.UgSSdblux(), 1.0f), null, EffectDef_ahYTF0COw.ABtCvv(-568566360, new VCIQp(20, clntcv2m5), a9wpCYS3), a9wpCYS, 806879232, 420);
            boolean z16 = (efpUr(bcoboemnl) || ((Boolean) bcoboemnl11.getValue()).booleanValue()) ? false : true;
            ezDzCv67 = jBDvxFC3.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            xxxBs8 pCMOplmOO22 = K1RHrz.pCMOplmOO(ezDzCv67, 56.0f);
            long f6rOkeW39 = XcKdE5p6S.f6rOkeW();
            int DataModel_i21 = FLGa5.LyrUgTu;
            PoseTrack_ZG7Yauy f6rOkeW40 = PoseTrack_gYxXJROzL.f6rOkeW(f6rOkeW39, ThemeColorManager.getOnAccentComposeColor(), a9wpCYS);
            tjvwl whjgU12 = kw71SC.whjgU(16.0f);
            boolean pCMOplmOO23 = a9wpCYS.pCMOplmOO(Ads_z) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.ADIKda(umloksz2) | a9wpCYS.HFMOOd6dn(oeH2scV0n) | a9wpCYS.ADIKda(context2) | a9wpCYS.HFMOOd6dn(str7) | a9wpCYS.HFMOOd6dn(str2) | a9wpCYS.HFMOOd6dn(xiow1c) | a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf16 = a9wpCYS.NypfFTf();
            if (pCMOplmOO23 || NypfFTf16 == obj8) {
                final Context context5 = context2;
                final umLoksz umloksz4 = umloksz2;
                final String str13 = str7;
                obj9 = new OeH2scV0n() { // from class: tJ2kEfhsn
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        String str14 = (String) bcoboemnl7.getValue();
                        GrZwg.QVd7WzeM.getClass();
                        GrZwg LyrUgTu4 = Model3D_ts1.LyrUgTu(str14);
                        bcOBOeMNL bcoboemnl33 = bcoboemnl;
                        if (!((Boolean) bcoboemnl33.getValue()).booleanValue()) {
                            bcOBOeMNL bcoboemnl34 = bcoboemnl2;
                            if (!EffectDef_wMIEmhTEE.LjzdkTaiR(bcoboemnl34)) {
                                bcOBOeMNL bcoboemnl35 = bcoboemnl11;
                                if (!((Boolean) bcoboemnl35.getValue()).booleanValue()) {
                                    boolean z17 = Ads_z;
                                    umLoksz umloksz5 = umloksz4;
                                    bcOBOeMNL bcoboemnl36 = bcoboemnl12;
                                    if (z17) {
                                        EffectDef_wMIEmhTEE.JDp16(z2, oeH2scV0n, umloksz5, bcoboemnl35, bcoboemnl36);
                                    } else {
                                        EffectDef_wMIEmhTEE.wDcZsq(umloksz5, bcoboemnl33, bcoboemnl34, cc6426, bcoboemnl21, bcoboemnl4, bcoboemnl13, bcoboemnl14, context5, str13, str2, xiow1c, clntcv2m, bcoboemnl9, bcoboemnl10, bcoboemnl5, bcoboemnl15, bcoboemnl36, bcoboemnl22, LyrUgTu4);
                                    }
                                }
                            }
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS4 = a9wpCYS;
                clntcv2m6 = clntcv2m;
                z7 = Ads_z;
                z8 = z2;
                a9wpCYS4.IlzY9q(obj9);
            } else {
                a9wpCYS4 = a9wpCYS;
                obj9 = NypfFTf16;
                z8 = z2;
                clntcv2m6 = clntcv2m;
                z7 = Ads_z;
            }
            EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) obj9, pCMOplmOO22, z16, whjgU12, f6rOkeW40, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-173980822, new y9j8jZK(1, clntcv2m6, z8, z7), a9wpCYS4), a9wpCYS4, 805306368, 480);
            a9wpCYS.rGxYDgGQl();
            a9wpCYS.rGxYDgGQl();
            a9wpCYS.O6GpiiET();
            a9wpCYS2 = a9wpCYS;
        }
        a9wpCYS2.rGxYDgGQl();
    }

    public static final Bitmap M2b6zB(Graphics_d1CbL d1cbl) {
        if (d1cbl instanceof Graphics_d1CbL) {
            return d1cbl.f6rOkeW;
        }
        MLInfer_w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final String NrZbcH(long j) {
        if (j < 0) {
            j = 0;
        }
        return v9PYFr2V.ETXmI(OR3ZV9Ue((int) j), ".", FrFCZD.RJNeFuOXC(2, String.valueOf((j % 1000) / 10)));
    }

    public static final void NypfFTf(float f, float f2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1572372919);
        if (a9wpCYS.EdgpIq(i & 1, (i & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, f));
            PoseTrack_SOH0xex.whjgU(clntcv2m.yRmmncVe(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, f2, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261096);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new sOTH71i(f, f2, i, 0);
        }
    }

    public static final void Nz1TwXGk(float f, int i, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, String str) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1708163353);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PZx69Wt pZx69Wt = new PZx69Wt(0.1f, 1.0f);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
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
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i2 & 14) | 3456, 1010);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 0.1f, 1.0f);
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j = XcKdE5p6S.LjzdkTaiR;
            long j2 = XcKdE5p6S.O6GpiiET;
            long j3 = FLGa5.ETXmI;
            PoseTrack_GAL5vw l844Z2 = PoseTrack_Ecl51LNZV.l844Z(j, j, j3, j2, j3, 0L, 0L, 0L, a9wpCYS, 992);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            boolean HFMOOd6dn2 = ((i2 & 896) == 256) | a9wpCYS.HFMOOd6dn(pZx69Wt);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_LOUczobE(dlg4i, 21, pZx69Wt);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf, layoutWeightElement, false, pZx69Wt, 8, null, l844Z2, null, a9wpCYS, 196608, 328);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            AudioDecodeAAC_Merged.pCMOplmOO(v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(100.0f * f), "%"), K1RHrz.rj2oTU(ag92vGOx1, 36.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 2, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3504, 880);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new nhUTGq1hN(str, f, dlg4i, i, 1);
        }
    }

    public static final boolean O6GpiiET(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static void OOSfM96gc(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            UI_uVWYXEyMv.pCMOplmOO(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            UI_uVWYXEyMv.pCMOplmOO(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            ofb4fG(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            ofb4fG(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            ofb4fG(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int Ads_i8 = 2048 - i7;
        int min = Math.min(charSequence.length() - i2, Ads_i8 - Math.min(i4, (int) (Ads_i8 * 0.8d)));
        int min2 = Math.min(i4, Ads_i8 - min);
        int UI_i9 = i4 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(UI_i9))) {
            UI_i9++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        ofb4fG(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(UI_i9, UI_i9 + min2), charSequence.subSequence(i2, min + i2)) : charSequence.subSequence(UI_i9, i10 + min + UI_i9), min2, i10);
    }

    public static final String OR3ZV9Ue(int i) {
        int i2 = i / 1000;
        if (i2 < 0) {
            i2 = 0;
        }
        return H6OWkXZ5h.LyrUgTu(i2 / 60, ":", FrFCZD.RJNeFuOXC(2, String.valueOf(i2 % 60)));
    }

    public static final void QVd7WzeM(final String str, final float f, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        DataModel_rDGEZzxE rdgezzxe;
        DataModel_rDGEZzxE rdgezzxe2;
        final bcOBOeMNL bcoboemnl;
        a9wpCYS.tGbU5au(814023592);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            int i3 = i2 & 14;
            boolean Ads_z = i3 == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            boolean z2 = i3 == 4;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf3 == obj) {
                NypfFTf3 = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe3 = (DataModel_rDGEZzxE) NypfFTf3;
            boolean z3 = i3 == 4;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf4 == obj) {
                NypfFTf4 = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe4 = (DataModel_rDGEZzxE) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf5;
            VideoView videoView = (VideoView) bcoboemnl2.getValue();
            Boolean bool = (Boolean) bcoboemnl3.getValue();
            bool.getClass();
            Boolean valueOf = Boolean.valueOf(((Integer) bcoboemnl4.getValue()) == null);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(rdgezzxe4) | a9wpCYS.HFMOOd6dn(rdgezzxe3);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf6 == obj) {
                rdgezzxe = rdgezzxe4;
                rdgezzxe2 = rdgezzxe3;
                Object ruzapgb = new UI_ruZAPGb(bcoboemnl2, bcoboemnl3, bcoboemnl4, rdgezzxe, rdgezzxe2, (Skjdi) null);
                bcoboemnl = bcoboemnl4;
                a9wpCYS.IlzY9q(ruzapgb);
                NypfFTf6 = ruzapgb;
            } else {
                rdgezzxe = rdgezzxe4;
                rdgezzxe2 = rdgezzxe3;
                bcoboemnl = bcoboemnl4;
            }
            nxY6Wnl(videoView, bool, valueOf, (HZG6iE9) NypfFTf6, a9wpCYS);
            final DataModel_rDGEZzxE rdgezzxe5 = rdgezzxe;
            final DataModel_rDGEZzxE rdgezzxe6 = rdgezzxe2;
            AudioDecodeAAC_Merged.f6rOkeW(xxxbs8, DepthMeshTextureRenderer.wZgCypW, EffectDef_ahYTF0COw.ABtCvv(-2121804910, new GDlMcAC() { // from class: Kw4vBR
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj2, Object obj3, Object obj4) {
                    String str2;
                    DataModel_rDGEZzxE rdgezzxe7;
                    bcOBOeMNL bcoboemnl5;
                    bcOBOeMNL bcoboemnl6;
                    bcOBOeMNL bcoboemnl7;
                    MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj2;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    ipx7e8r.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        long DVehOvVpO = EffectDef_wMIEmhTEE.DVehOvVpO(ipx7e8r, f, 58.0f, a9wpCYS2);
                        zoc2E zoc2e = new zoc2E(Z6fZ8Q.whjgU(DVehOvVpO));
                        zoc2E zoc2e2 = new zoc2E(280.0f);
                        if (zoc2e.compareTo(zoc2e2) < 0) {
                            zoc2e = zoc2e2;
                        }
                        zoc2E zoc2e3 = new zoc2E(ipx7e8r.ezDzCv6());
                        if (zoc2e.compareTo(zoc2e3) > 0) {
                            zoc2e = zoc2e3;
                        }
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 48);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n);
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
                        FillElement fillElement = K1RHrz.f6rOkeW;
                        xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.whjgU(K1RHrz.K9OlLG(ag92vGOx1, Z6fZ8Q.whjgU(DVehOvVpO), Z6fZ8Q.f6rOkeW(DVehOvVpO)), FLGa5.whjgU, kw71SC.whjgU(16.0f)), kw71SC.whjgU(16.0f));
                        bcOBOeMNL bcoboemnl8 = bcoboemnl3;
                        boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(bcoboemnl8);
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        bcOBOeMNL bcoboemnl9 = bcoboemnl2;
                        Object obj5 = FIgRr.f6rOkeW;
                        if (HFMOOd6dn3 || NypfFTf7 == obj5) {
                            NypfFTf7 = new Timeline_puc7ir8(bcoboemnl9, bcoboemnl8, 18);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        xxxBs8 HFMOOd6dn4 = MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z2, false, null, null, (OeH2scV0n) NypfFTf7, 15);
                        String str3 = str;
                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(str3);
                        DataModel_rDGEZzxE rdgezzxe8 = rdgezzxe6;
                        boolean HFMOOd6dn6 = HFMOOd6dn5 | a9wpCYS2.HFMOOd6dn(rdgezzxe8) | a9wpCYS2.HFMOOd6dn(bcoboemnl8);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn6 || NypfFTf8 == obj5) {
                            NypfFTf8 = new UI_vCrHxP(str3, rdgezzxe8, bcoboemnl8, bcoboemnl9, 23);
                            str2 = str3;
                            rdgezzxe7 = rdgezzxe8;
                            bcoboemnl5 = bcoboemnl8;
                            bcoboemnl6 = bcoboemnl9;
                            a9wpCYS2.IlzY9q(NypfFTf8);
                        } else {
                            rdgezzxe7 = rdgezzxe8;
                            str2 = str3;
                            bcoboemnl6 = bcoboemnl9;
                            bcoboemnl5 = bcoboemnl8;
                        }
                        dLG4I dlg4i = (dLG4I) NypfFTf8;
                        boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(str2);
                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn7 || NypfFTf9 == obj5) {
                            NypfFTf9 = new UI_xQfjhxRp(str2, bcoboemnl6, 0);
                            a9wpCYS2.IlzY9q(NypfFTf9);
                        }
                        bcOBOeMNL bcoboemnl10 = bcoboemnl6;
                        androidx.compose.ui.viewinterop.MediaCodec_X5PRUel.f6rOkeW(dlg4i, HFMOOd6dn4, (dLG4I) NypfFTf9, a9wpCYS2, 0, 0);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
                        xxxBs8 rj2oTU2 = K1RHrz.rj2oTU(ag92vGOx1, zoc2e.ADIKda);
                        wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, rj2oTU2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                        boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf10 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn8 || NypfFTf10 == obj5) {
                            NypfFTf10 = new Timeline_puc7ir8(bcoboemnl10, bcoboemnl5, 19);
                            a9wpCYS2.IlzY9q(NypfFTf10);
                        }
                        EffectDef_ts0.ADIKda((OeH2scV0n) NypfFTf10, K1RHrz.wZgCypW(ag92vGOx1, 36.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1469718502, new PoseTrack_xiegq(bcoboemnl5, 4), a9wpCYS2), a9wpCYS2, 1572912, 60);
                        bcOBOeMNL bcoboemnl11 = bcoboemnl;
                        Integer num = (Integer) bcoboemnl11.getValue();
                        DataModel_rDGEZzxE rdgezzxe9 = rdgezzxe5;
                        int intValue2 = num != null ? num.intValue() : rdgezzxe9.HFMOOd6dn();
                        String OR3ZV9Ue = EffectDef_wMIEmhTEE.OR3ZV9Ue(intValue2);
                        long j = XcKdE5p6S.nxY6Wnl;
                        long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(12);
                        r5AKkNX r5akknx = lCFmWy0v.ETXmI;
                        PoseTrack_SOH0xex.whjgU(OR3ZV9Ue, null, j, kYyJL6z3, null, null, r5akknx, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 261994);
                        float f2 = intValue2;
                        int HFMOOd6dn9 = rdgezzxe7.HFMOOd6dn();
                        if (HFMOOd6dn9 < 1) {
                            HFMOOd6dn9 = 1;
                        }
                        PZx69Wt pZx69Wt = new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn9);
                        PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                        long j2 = XcKdE5p6S.LjzdkTaiR;
                        PoseTrack_GAL5vw l844Z2 = PoseTrack_Ecl51LNZV.l844Z(j2, j2, 0L, XcKdE5p6S.rGxYDgGQl, 0L, 0L, 0L, 0L, a9wpCYS2, 1012);
                        xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(new LayoutWeightElement(1.0f, true), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        Object NypfFTf11 = a9wpCYS2.NypfFTf();
                        if (NypfFTf11 == obj5) {
                            bcoboemnl7 = bcoboemnl11;
                            NypfFTf11 = new vQg7V(bcoboemnl7, 25);
                            a9wpCYS2.IlzY9q(NypfFTf11);
                        } else {
                            bcoboemnl7 = bcoboemnl11;
                        }
                        dLG4I dlg4i2 = (dLG4I) NypfFTf11;
                        boolean HFMOOd6dn10 = a9wpCYS2.HFMOOd6dn(rdgezzxe9);
                        Object NypfFTf12 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn10 || NypfFTf12 == obj5) {
                            NypfFTf12 = new GLRender_p0i3W26S(9, bcoboemnl7, bcoboemnl10, rdgezzxe9);
                            a9wpCYS2.IlzY9q(NypfFTf12);
                        }
                        PoseTrack_jBGSIfX.f6rOkeW(f2, dlg4i2, K9OlLG2, false, pZx69Wt, 0, (OeH2scV0n) NypfFTf12, l844Z2, null, a9wpCYS2, 48, 296);
                        PoseTrack_SOH0xex.whjgU(EffectDef_wMIEmhTEE.OR3ZV9Ue(rdgezzxe7.HFMOOd6dn()), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, r5akknx, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 261994);
                        a9wpCYS2.VqSO4Lt(true);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, ((i2 >> 6) & 14) | 3120, 4);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new lCqYPf5Qs(str, f, xxxbs8, i, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object QsFrG(OxXHWrK oxXHWrK, LEH56G leh56g, Throwable th, ZoQjxgQI zoQjxgQI) {
        EPV1P epv1p;
        int i;
        try {
            if (zoQjxgQI instanceof EPV1P) {
                epv1p = (EPV1P) zoQjxgQI;
                int i2 = epv1p.QVd7WzeM;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    epv1p.QVd7WzeM = i2 - Integer.MIN_VALUE;
                    Object obj = epv1p.AAWjF6fH;
                    i = epv1p.QVd7WzeM;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        epv1p.ADIKda = th;
                        epv1p.QVd7WzeM = 1;
                        Object whjgU2 = leh56g.whjgU(oxXHWrK, th, epv1p);
                        Object obj2 = cHVQD.ADIKda;
                        if (whjgU2 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = epv1p.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            return RHta768t.f6rOkeW;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AudioDecodeAAC_Merged.yzolvGg(th2, th);
            }
            throw th2;
        }
        epv1p = new EPV1P(zoQjxgQI);
        Object obj3 = epv1p.AAWjF6fH;
        i = epv1p.QVd7WzeM;
    }

    public static float[] RB9Whqf(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[6];
        if (Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float UI_f7 = fArr[8];
        float f8 = fArr[9];
        float Ads_f9 = fArr[10];
        if (Math.abs(UI_f7) > Float.MAX_VALUE || Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f10 = (f5 * Ads_f9) - (f6 * f8);
        float f11 = (f6 * UI_f7) - (f4 * Ads_f9);
        float f12 = (f4 * f8) - (f5 * UI_f7);
        if (Math.abs(f10) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float f14 = Math.abs(f13) > 1.0E-12f ? 1.0f / f13 : 0.0f;
        H2ruV h2ruV = new H2ruV(f10 * f14, f11 * f14, f12 * f14);
        float f15 = (f8 * f3) - (Ads_f9 * f2);
        float f16 = (Ads_f9 * f) - (UI_f7 * f3);
        float f17 = (UI_f7 * f2) - (f8 * f);
        if (Math.abs(f15) > Float.MAX_VALUE || Math.abs(f16) > Float.MAX_VALUE || Math.abs(f17) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        H2ruV h2ruV2 = new H2ruV(f15 * f14, f16 * f14, f17 * f14);
        float f18 = (f2 * f6) - (f3 * f5);
        float f19 = (f3 * f4) - (f6 * f);
        float f20 = (f * f5) - (f2 * f4);
        if (Math.abs(f18) > Float.MAX_VALUE || Math.abs(f19) > Float.MAX_VALUE || Math.abs(f20) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(h2ruV, h2ruV2, new H2ruV(f18 * f14, f19 * f14, f20 * f14));
        return new float[]{((H2ruV) w1oFEcp8.get(0)).f6rOkeW, ((H2ruV) w1oFEcp8.get(0)).whjgU, ((H2ruV) w1oFEcp8.get(0)).ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((H2ruV) w1oFEcp8.get(1)).f6rOkeW, ((H2ruV) w1oFEcp8.get(1)).whjgU, ((H2ruV) w1oFEcp8.get(1)).ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((H2ruV) w1oFEcp8.get(2)).f6rOkeW, ((H2ruV) w1oFEcp8.get(2)).whjgU, ((H2ruV) w1oFEcp8.get(2)).ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    }

    public static long RJNeFuOXC(long j, ivc5u0u ivc5u0uVar) {
        ivc5u0u ivc5u0uVar2 = ivc5u0u.ADIKda;
        return WbezOwy.f6rOkeW(ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.AAWjF6fH(j) : uj7tU9.ADIKda(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.pCMOplmOO(j) : uj7tU9.HFMOOd6dn(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.ADIKda(j) : uj7tU9.AAWjF6fH(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.HFMOOd6dn(j) : uj7tU9.pCMOplmOO(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v10 */
    public static final void UgSSdblux(List list, int i, int i2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        int i4;
        a9wpCYS.tGbU5au(-1105621093);
        int i5 = 4;
        int i6 = i3 | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | 384 | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        ?? r9 = 0;
        Object[] objArr = 0;
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 1171) != 1170)) {
            int i7 = 3;
            float f = 8.0f;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i7, objArr == true ? 1 : 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = hnbcH(a9wpCYS, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            a9wpCYS.rinpGNjq6(842395302);
            ArrayList krCyMP = BVWVeKmIb.krCyMP(oq9Xze3p.udFZ2CUi(list), 4);
            int size = krCyMP.size();
            int Ads_i8 = 0;
            while (Ads_i8 < size) {
                Object obj = krCyMP.get(Ads_i8);
                Ads_i8++;
                List list2 = (List) obj;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                int UI_i9 = i5;
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(f, true, new EffectDef_bnwYWoiN(i7, r9)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = hnbcH(a9wpCYS, UgSSdblux2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi2);
                }
                Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH2, aeKBw8qF.ul9uLJUM, 1624175416, list2);
                while (qLct9R1Ik2.hasNext()) {
                    int intValue = ((Number) qLct9R1Ik2.next()).intValue();
                    String str = (String) list.get(intValue);
                    boolean Ads_z = intValue == i;
                    boolean l844Z2 = ((i6 & 7168) == 2048) | a9wpCYS.l844Z(intValue);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new VZ5KUK(dlg4i, intValue, 9);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    l844Z(6, a9wpCYS, (OeH2scV0n) NypfFTf, str, Ads_z);
                }
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.rinpGNjq6(1624180365);
                int size2 = 4 - list2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
                }
                r9 = 0;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                i5 = UI_i9;
                i7 = 3;
                f = 8.0f;
            }
            a9wpCYS.VqSO4Lt(r9);
            a9wpCYS.VqSO4Lt(true);
            i4 = i5;
        } else {
            a9wpCYS.VIhQS3();
            i4 = i2;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new tQnTlqg(list, i, i4, dlg4i, i3, 2);
        }
    }

    public static final void UhKhm3qDn(final String str, final xIoW1C xiow1c, final dLG4I dlg4i, final dLG4I dlg4i2, final float f, final dLG4I dlg4i3, final long j, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        List list;
        str.getClass();
        int i2 = xiow1c.whjgU;
        int i3 = xiow1c.f6rOkeW;
        dlg4i.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(-393691572);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024) | (a9wpCYS.ul9uLJUM(f) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i4 & 1, (38347923 & i4) != 38347922)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xIoW1C xiow1c2 = xIoW1C.ul9uLJUM;
            final String nccOKIk2y2 = EffectDef_ZbzY8.nccOKIk2y(i3, i2);
            List<String> list2 = xIoW1C.l844Z;
            if (list2 == null || !list2.isEmpty()) {
                for (String str2 : list2) {
                    xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                    if (EffectDef_ZbzY8.JDp16(str2, nccOKIk2y2)) {
                        list = xIoW1C.l844Z;
                        break;
                    }
                }
            }
            list = BVWVeKmIb.Iae6nVod2(xIoW1C.l844Z, nccOKIk2y2);
            final List list3 = xIoW1C.UgSSdblux;
            final List w1oFEcp8 = oq9Xze3p.w1oFEcp8(24, 30, 60);
            final List w1oFEcp82 = oq9Xze3p.w1oFEcp8(90, Integer.valueOf(org.mozilla.javascript.Context.VERSION_1_8), 270, 360);
            int min = Math.min(i3, i2);
            final String str3 = min != 720 ? min != 2160 ? "1080p" : "4K" : "720p";
            final List list4 = list;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n2, null, EffectDef_ahYTF0COw.ABtCvv(1291142229, new HZG6iE9() { // from class: XTRbQx
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    Object wd1oe4;
                    int i5;
                    List list5;
                    Ag92vGOx1 ag92vGOx1;
                    int i6;
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    tkGRjv tkgrjv = EffectDef_vg0.l844Z;
                    xIoW1C xiow1c4 = xiow1c;
                    int i7 = xiow1c4.ezDzCv6;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                    int intValue = ((Integer) obj2).intValue();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 K9OlLG2 = EffectDef_rFNUJbAal.K9OlLG(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), kw71SC.whjgU(20.0f)), XcKdE5p6S.QVd7WzeM, tkgrjv), 1.0f, XcKdE5p6S.rGxYDgGQl, kw71SC.whjgU(20.0f));
                        gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi4);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
                        xxxBs8 K9OlLG3 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(PoseTrack_fr1.yzolvGg(new LayoutWeightElement(1.0f, false), PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 20.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        uTZMx f6rOkeW3 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG3);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi4);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx12, 20.0f));
                        clnTCv2M clntcv2m2 = clnTCv2M.this;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.fwD8htm(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(18), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx12, 3.0f));
                        PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        EffectDef_wMIEmhTEE.EdgpIq(18.0f, 4.0f, a9wpCYS2, 54);
                        EffectDef_wMIEmhTEE.jFnKp(clntcv2m2.chGev(), xiow1c4.f6rOkeW + " × " + xiow1c4.whjgU, a9wpCYS2, 0);
                        String VIhQS3 = clntcv2m2.VIhQS3();
                        String str4 = nccOKIk2y2;
                        EffectDef_wMIEmhTEE.jFnKp(VIhQS3, str4, a9wpCYS2, 0);
                        EffectDef_wMIEmhTEE.EdgpIq(4.0f, 18.0f, a9wpCYS2, 54);
                        EffectDef_wMIEmhTEE.ABtCvv(clntcv2m2.f14kZkD(), a9wpCYS2, 0);
                        List list6 = list4;
                        Iterator it = list6.iterator();
                        int Ads_i8 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                Ads_i8 = -1;
                                break;
                            }
                            String str5 = (String) it.next();
                            xIoW1C xiow1c5 = xIoW1C.ul9uLJUM;
                            if (EffectDef_ZbzY8.JDp16(str5, str4)) {
                                break;
                            }
                            Ads_i8++;
                        }
                        boolean ADIKda2 = a9wpCYS2.ADIKda(list6) | a9wpCYS2.HFMOOd6dn(str4);
                        Object obj3 = dlg4i2;
                        boolean HFMOOd6dn2 = ADIKda2 | a9wpCYS2.HFMOOd6dn(obj3);
                        Object NypfFTf = a9wpCYS2.NypfFTf();
                        Object obj4 = FIgRr.f6rOkeW;
                        if (HFMOOd6dn2 || NypfFTf == obj4) {
                            NypfFTf = new M6ZM7EjC(list6, str4, obj3, 26);
                            a9wpCYS2.IlzY9q(NypfFTf);
                        }
                        EffectDef_wMIEmhTEE.UgSSdblux(list6, Ads_i8, 0, (dLG4I) NypfFTf, a9wpCYS2, 0);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx12, 18.0f));
                        EffectDef_wMIEmhTEE.ABtCvv(clntcv2m2.knEam5CU(), a9wpCYS2, 0);
                        List list7 = list3;
                        int indexOf = list7.indexOf(str3);
                        Object obj5 = dlg4i;
                        boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(obj5) | a9wpCYS2.ADIKda(list7) | a9wpCYS2.HFMOOd6dn(str4) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object NypfFTf2 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn3 || NypfFTf2 == obj4) {
                            i5 = 0;
                            list5 = list7;
                            ag92vGOx1 = ag92vGOx12;
                            i6 = 54;
                            wd1oe4 = new GLRender_wD1oe4(obj5, list5, str4, xiow1c4, 12);
                            a9wpCYS2.IlzY9q(wd1oe4);
                        } else {
                            list5 = list7;
                            i6 = 54;
                            ag92vGOx1 = ag92vGOx12;
                            wd1oe4 = NypfFTf2;
                            i5 = 0;
                        }
                        EffectDef_wMIEmhTEE.HFMOOd6dn(indexOf, i5, a9wpCYS2, (dLG4I) wd1oe4, list5);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 18.0f));
                        EffectDef_wMIEmhTEE.ABtCvv(clntcv2m2.M4CMoUT(), a9wpCYS2, i5);
                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(obj5) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object NypfFTf3 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn4 || NypfFTf3 == obj4) {
                            NypfFTf3 = new Graphics_EP5YqZ(obj5, 29, xiow1c4);
                            a9wpCYS2.IlzY9q(NypfFTf3);
                        }
                        EffectDef_P7QN3tBz.l844Z(i7, (dLG4I) NypfFTf3, null, a9wpCYS2, i5);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 8.0f));
                        List list8 = w1oFEcp8;
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list8, 10));
                        Iterator it2 = list8.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((Number) it2.next()).intValue() + " fps");
                        }
                        int indexOf2 = list8.indexOf(Integer.valueOf(i7));
                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(obj5) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object NypfFTf4 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn5 || NypfFTf4 == obj4) {
                            NypfFTf4 = new M6ZM7EjC(27, obj5, xiow1c4, list8);
                            a9wpCYS2.IlzY9q(NypfFTf4);
                        }
                        EffectDef_wMIEmhTEE.HFMOOd6dn(indexOf2, i5, a9wpCYS2, (dLG4I) NypfFTf4, arrayList);
                        EffectDef_wMIEmhTEE.EdgpIq(18.0f, 2.0f, a9wpCYS2, i6);
                        xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(10.0f));
                        OeH2scV0n oeH2scV0n4 = oeH2scV0n;
                        boolean HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(oeH2scV0n4);
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn6 || NypfFTf5 == obj4) {
                            NypfFTf5 = new GLRender_yfKa3Cq9(28, oeH2scV0n4);
                            a9wpCYS2.IlzY9q(NypfFTf5);
                        }
                        xxxBs8 K9OlLG4 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(kYyJL6z2, false, null, null, (OeH2scV0n) NypfFTf5, 15), TimelineKeyframeEngine.ezDzCv6, 10.0f, 1);
                        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, rn7KVJ, a9wpCYS2, i6);
                        int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG4);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, f6rOkeW4);
                        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg4);
                        PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi8);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH3);
                        Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.hSbmOOYpS(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        wu3fxQOM.f6rOkeW(EffectDef_rFNUJbAal.K9OlLG(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 28.0f), kw71SC.whjgU(8.0f)), Timeline_an1.ezDzCv6(j), tkgrjv), 1.0f, XcKdE5p6S.O6GpiiET, kw71SC.whjgU(8.0f)), a9wpCYS2, 0);
                        a9wpCYS2.VqSO4Lt(true);
                        EffectDef_wMIEmhTEE.EdgpIq(2.0f, 18.0f, a9wpCYS2, 54);
                        xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                        wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS2, 48);
                        int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, f6rOkeW5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg5);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                            b4nhmkOZi = b4nhmkOZi8;
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi);
                        } else {
                            b4nhmkOZi = b4nhmkOZi8;
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH4);
                        EffectDef_wMIEmhTEE.A05T2PMh(clntcv2m2.k7QjIk(), new LayoutWeightElement(1.0f, true), a9wpCYS2, 0, 0);
                        float f2 = f;
                        PoseTrack_B4nhmkOZi b4nhmkOZi10 = b4nhmkOZi;
                        PoseTrack_SOH0xex.whjgU(v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(f2), "°"), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(18), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        a9wpCYS2.VqSO4Lt(true);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx13, 4.0f));
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.i0XyEa(), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS2, 24960, 48, 260074);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx13, 10.0f));
                        xxxBs8 kYyJL6z3 = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), XcKdE5p6S.UgSSdblux), kw71SC.whjgU(10.0f));
                        long j2 = XcKdE5p6S.wZgCypW;
                        xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(kYyJL6z3, j2, tkgrjv);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg6);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi10);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH5);
                        int JYycKj = ModelVideoImportPipeline.JYycKj(f2);
                        dLG4I dlg4i4 = dlg4i3;
                        boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(dlg4i4);
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn7 || NypfFTf6 == obj4) {
                            NypfFTf6 = new iQi7puyI(dlg4i4, 19);
                            a9wpCYS2.IlzY9q(NypfFTf6);
                        }
                        dLG4I dlg4i5 = (dLG4I) NypfFTf6;
                        yLL1s yll1s = new yLL1s(0, 720, 1);
                        ZD4P9q zD4P9q = new ZD4P9q(1.6f, 15, 90, false);
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (NypfFTf7 == obj4) {
                            NypfFTf7 = new lAMYYDs(7);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        EffectDef_sZJ9jWcP.f6rOkeW(JYycKj, dlg4i5, yll1s, zD4P9q, (dLG4I) NypfFTf7, 0, false, j2, K1RHrz.ezDzCv6, a9wpCYS2, 113270784, 96);
                        a9wpCYS2.VqSO4Lt(true);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx13, 8.0f));
                        List list9 = w1oFEcp82;
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list9, 10));
                        Iterator it3 = list9.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((Number) it3.next()).intValue() + "°");
                        }
                        int indexOf3 = list9.indexOf(Integer.valueOf(ModelVideoImportPipeline.JYycKj(f2)));
                        boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(dlg4i4);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn8 || NypfFTf8 == obj4) {
                            NypfFTf8 = new Ubrh8(2, dlg4i4, list9);
                            a9wpCYS2.IlzY9q(NypfFTf8);
                        }
                        EffectDef_wMIEmhTEE.HFMOOd6dn(indexOf3, 0, a9wpCYS2, (dLG4I) NypfFTf8, arrayList2);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx13, 20.0f));
                        a9wpCYS2.VqSO4Lt(true);
                        EffectDef_dw.QVd7WzeM(oeH2scV0n2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), 20.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, 20.0f, 2), clntcv2m2.NsycAc6(), null, XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.kYyJL6z, ThemeColorManager.getOnAccentComposeColor(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_swMCD5Wa.kYyJL6z(14), false, false, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 1794096, 54, 13192);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 390, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9(str, xiow1c, dlg4i, dlg4i2, f, dlg4i3, j, oeH2scV0n, oeH2scV0n2, i) { // from class: z230c
                public final /* synthetic */ xIoW1C AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ OeH2scV0n K9OlLG;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ dLG4I QVd7WzeM;
                public final /* synthetic */ OeH2scV0n VqSO4Lt;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ float yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(113246209);
                    EffectDef_wMIEmhTEE.UhKhm3qDn(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static Long UwABhz(Object obj) {
        Double Kw4VCW3;
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String) || (Kw4VCW3 = Kw4VCW3((String) obj)) == null) {
            return null;
        }
        return Long.valueOf((long) Kw4VCW3.doubleValue());
    }

    public static final void VIhQS3(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS) {
        GtD5mWqR gtD5mWqR = a9wpCYS.HyZdy.whjgU.rGxYDgGQl;
        gtD5mWqR.hRCPsn(OO6yIe6i.ezDzCv6);
        Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, oeH2scV0n);
    }

    public static final void VqSO4Lt(bcOBOeMNL bcoboemnl, boolean Ads_z) {
        bcoboemnl.setValue(Boolean.valueOf(Ads_z));
    }

    public static float[] WfEYtijf(float[] fArr, J9QzZ j9QzZ) {
        j9QzZ.getClass();
        int length = fArr.length / 2;
        if (length < 3) {
            return new float[0];
        }
        ArrayList arrayList = new ArrayList(fArr.length + 4);
        int i = 0;
        while (i < length) {
            int i2 = i * 2;
            float f = fArr[i2];
            float f2 = fArr[i2 + 1];
            i++;
            int i3 = (i % length) * 2;
            float f3 = fArr[i3];
            float f4 = fArr[i3 + 1];
            float f6rOkeW2 = j9QzZ.f6rOkeW(f, f2);
            float f6rOkeW3 = j9QzZ.f6rOkeW(f3, f4);
            if (f6rOkeW2 >= TimelineKeyframeEngine.ezDzCv6) {
                arrayList.add(Float.valueOf(f));
                arrayList.add(Float.valueOf(f2));
            }
            if ((f6rOkeW2 >= TimelineKeyframeEngine.ezDzCv6) != (f6rOkeW3 >= TimelineKeyframeEngine.ezDzCv6)) {
                float f5 = f6rOkeW2 / (f6rOkeW2 - f6rOkeW3);
                arrayList.add(Float.valueOf(((f3 - f) * f5) + f));
                arrayList.add(Float.valueOf(((f4 - f2) * f5) + f2));
            }
        }
        return arrayList.size() < 6 ? new float[0] : BVWVeKmIb.yAWRFT8N(arrayList);
    }

    public static final Bitmap.Config Wfzx5PyIL(int i) {
        return i == 0 ? Bitmap.Config.ARGB_8888 : i == 1 ? Bitmap.Config.ALPHA_8 : i == 2 ? Bitmap.Config.RGB_565 : i == 3 ? Bitmap.Config.RGBA_F16 : i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final void YjE2wtb2(OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        OtmiHZcyb otmiHZcyb = (OtmiHZcyb) bcoboemnl.getValue();
        if (otmiHZcyb != null) {
            try {
                ExportCacheManager.deleteIfNotCached(otmiHZcyb.f6rOkeW);
            } catch (Throwable unused) {
            }
        }
        bcoboemnl.setValue(null);
        NIurx nIurx = (NIurx) bcoboemnl2.getValue();
        if (nIurx != null) {
            try {
                new File(nIurx.f6rOkeW).delete();
            } catch (Throwable unused2) {
            }
        }
        bcoboemnl2.setValue(null);
        oeH2scV0n.f6rOkeW();
    }

    public static final void ZcicS(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static final umLoksz bZnQgG(PoseTrack_A9wpCYS a9wpCYS) {
        return new dOglFRh(a9wpCYS.NypfFTf);
    }

    public static final boolean efpUr(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ezDzCv6(final V7NJtcpjE v7NJtcpjE, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1627669133);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(v7NJtcpjE) ? 4 : 2);
        final int i4 = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float HFMOOd6dn2 = v7NJtcpjE.f6rOkeW.HFMOOd6dn();
            boolean z2 = v7NJtcpjE.f6rOkeW.HFMOOd6dn() == 1.0f && GXIrryl0.ul9uLJUM(v7NJtcpjE.f6rOkeW(), 0L);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 40.0f), 14.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, K9OlLG2);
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
            PoseTrack_kDhNd.f6rOkeW((PKZt48) dqGlHv.l844Z.getValue(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), z2 ? XcKdE5p6S.vnhhF08tq : XcKdE5p6S.LjzdkTaiR, a9wpCYS, 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 10.0f));
            PKZt48 rGxYDgGQl2 = EffectDef_SzY3wFc.rGxYDgGQl();
            String p4n5oRHB = clntcv2m.p4n5oRHB();
            boolean z3 = HFMOOd6dn2 > 0.25f;
            int i5 = i3 & 14;
            boolean Ads_z4 = i5 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z4 || NypfFTf == ss1Var) {
                NypfFTf = new OeH2scV0n() { // from class: KAutOEQN
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i6 = i4;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        V7NJtcpjE v7NJtcpjE2 = v7NJtcpjE;
                        switch (i6) {
                            case 0:
                                v7NJtcpjE2.HFMOOd6dn(0L, EffectDef_mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), false));
                                break;
                            default:
                                v7NJtcpjE2.HFMOOd6dn(0L, EffectDef_mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), true));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Je7HgT(0, a9wpCYS, (OeH2scV0n) NypfFTf, rGxYDgGQl2, p4n5oRHB, z3);
            String HFMOOd6dn3 = v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(100.0f * HFMOOd6dn2), "%");
            long j = XcKdE5p6S.IexGxNR;
            i2 = 12;
            AudioDecodeAAC_Merged.pCMOplmOO(HFMOOd6dn3, K1RHrz.rj2oTU(ag92vGOx1, 52.0f), j, EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.K9OlLG, null, 0L, 3, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28080, 864);
            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
            String E6RLb2C = clntcv2m.E6RLb2C();
            boolean z5 = HFMOOd6dn2 < 8.0f;
            boolean z6 = i5 == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z6 || NypfFTf2 == ss1Var) {
                Ads_z = true;
                final char c = 1 == true ? 1 : 0;
                NypfFTf2 = new OeH2scV0n() { // from class: KAutOEQN
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i6 = c;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        V7NJtcpjE v7NJtcpjE2 = v7NJtcpjE;
                        switch (i6) {
                            case 0:
                                v7NJtcpjE2.HFMOOd6dn(0L, EffectDef_mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), false));
                                break;
                            default:
                                v7NJtcpjE2.HFMOOd6dn(0L, EffectDef_mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), true));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                Ads_z = true;
            }
            Je7HgT(0, a9wpCYS, (OeH2scV0n) NypfFTf2, udFZ2CUi, E6RLb2C, z5);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, new LayoutWeightElement(1.0f, Ads_z));
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 28.0f), kw71SC.whjgU(6.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf3;
            wiscaxPx wiscaxpx = new wiscaxPx(0);
            boolean z7 = i5 == 4 ? Ads_z : false;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (z7 || NypfFTf4 == ss1Var) {
                UI_PxYfQ pxYfQ = new UI_PxYfQ(0, v7NJtcpjE, V7NJtcpjE.class, "fit", "fit()V", 0, 0, 13);
                a9wpCYS.IlzY9q(pxYfQ);
                NypfFTf4 = pxYfQ;
            }
            xxxBs8 K9OlLG3 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.UgSSdblux(whjgU2, fz3a4Var, null, false, wiscaxpx, (OeH2scV0n) ((igZqu) NypfFTf4), 12), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = hnbcH(a9wpCYS, K9OlLG3);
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
            AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.vVO1U0(), null, z2 ? XcKdE5p6S.LjzdkTaiR : j, EffectDef_swMCD5Wa.kYyJL6z(12), ZSYDwg6.LyrUgTu, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 12;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_CemLrv(v7NJtcpjE, i, i2);
        }
    }

    public static final void f6rOkeW(final Integer num, final boolean Ads_z, final int i, final boolean z2, String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(2014220121);
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(num) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS2.l844Z(i) ? 256 : Token.CATCH) | (a9wpCYS2.pCMOplmOO(z2) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(str) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 74899) != 74898)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            final boolean z3 = num != null && num.intValue() == 0;
            boolean Ads_z4 = i > 0;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, UgSSdblux2);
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
            boolean z5 = (Ads_z || num == null || z3 || Ads_z4) ? false : true;
            xxxBs8 AAWjF6fH2 = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 52.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            tjvwl whjgU2 = kw71SC.whjgU(16.0f);
            PNx7Pcb6 f6rOkeW3 = EffectDef_mkhcLAB.f6rOkeW((z3 || Ads_z4) ? XcKdE5p6S.rGxYDgGQl : XcKdE5p6S.JDp16, 1.0f);
            Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
            final boolean z6 = Ads_z4;
            boolean z7 = false;
            EffectDef_q6Jrxn.pCMOplmOO(oeH2scV0n, AAWjF6fH2, z5, whjgU2, PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.JDp16, a9wpCYS2), f6rOkeW3, null, EffectDef_ahYTF0COw.ABtCvv(1105245297, new GDlMcAC() { // from class: Ll83Nvs7
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    String PbssQT;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((deoSURiQh) obj).getClass();
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        boolean z8 = Ads_z;
                        clnTCv2M clntcv2m2 = clntcv2m;
                        if (z8) {
                            a9wpCYS3.rinpGNjq6(1143390109);
                            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                            PoseTrack_pRyIHDHp.f6rOkeW(K1RHrz.wZgCypW(ag92vGOx12, 18.0f), XcKdE5p6S.JDp16, 2.0f, 0L, 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS3, 438, 56);
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.rj2oTU(ag92vGOx12, 10.0f));
                            PoseTrack_SOH0xex.whjgU(clntcv2m2.V1hggBZum(), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597440, 0, 262062);
                            a9wpCYS3.VqSO4Lt(false);
                        } else {
                            a9wpCYS3.rinpGNjq6(1143775811);
                            if (z3) {
                                PbssQT = clntcv2m2.UPqvNMx();
                            } else if (z6) {
                                int i4 = i;
                                PbssQT = clntcv2m2.GbjrS((i4 / 60) + ":" + FrFCZD.RJNeFuOXC(2, String.valueOf(i4 % 60)));
                            } else {
                                boolean z9 = z2;
                                Integer num2 = num;
                                if (z9) {
                                    PbssQT = clntcv2m2.f9ngf(num2 != null ? num2.intValue() : 5);
                                } else {
                                    PbssQT = clntcv2m2.PbssQT(num2 != null ? num2.intValue() : 5);
                                }
                            }
                            PoseTrack_SOH0xex.whjgU(PbssQT, null, 0L, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.wZgCypW, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597440, 0, 261038);
                            a9wpCYS3.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS2), a9wpCYS2, ((i3 >> 15) & 14) | 805306416, 416);
            a9wpCYS2 = a9wpCYS2;
            if (str != null) {
                a9wpCYS2.rinpGNjq6(-986037314);
                PoseTrack_SOH0xex.whjgU(str, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i3 >> 12) & 14) | 25008, 0, 261096);
                a9wpCYS2 = a9wpCYS;
                z7 = false;
            } else {
                a9wpCYS2.rinpGNjq6(-1056527873);
            }
            a9wpCYS2.VqSO4Lt(z7);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new UP8VG(num, Ads_z, i, z2, str, oeH2scV0n, i2);
        }
    }

    public static Integer f8UnRI8(Object obj) {
        Double Kw4VCW3;
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String) || (Kw4VCW3 = Kw4VCW3((String) obj)) == null) {
            return null;
        }
        return Integer.valueOf((int) Kw4VCW3.doubleValue());
    }

    public static final PKZt48 fOimT() {
        PKZt48 pKZt48 = rDKpR1;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 12.0f));
        arrayList.add(new EvZ61(-3.2f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, TimelineKeyframeEngine.ezDzCv6, true, true, 6.4f, TimelineKeyframeEngine.ezDzCv6));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, TimelineKeyframeEngine.ezDzCv6, true, true, -6.4f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(9.0f, 2.0f, 7.17f, 4.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 4.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(12.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(16.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(22.0f, 6.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.HFMOOd6dn(-3.17f);
        cJndfciT.kYyJL6z(HFMOOd6dn2, 15.0f, 2.0f, 9.0f, 2.0f);
        HFMOOd6dn2.AAWjF6fH(12.0f, 17.0f);
        HFMOOd6dn2.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, -2.24f, -5.0f, -5.0f);
        HFMOOd6dn2.ETXmI(2.24f, -5.0f, 5.0f, -5.0f);
        HFMOOd6dn2.ETXmI(5.0f, 2.24f, 5.0f, 5.0f);
        HFMOOd6dn2.ETXmI(-2.24f, 5.0f, -5.0f, 5.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rDKpR1 = whjgU2;
        return whjgU2;
    }

    public static final byte[] hRCPsn(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        IlzY9q(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final xxxBs8 hnbcH(PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        a9wpCYS.rinpGNjq6(439770924);
        xxxBs8 qKXwb9 = qKXwb9(a9wpCYS, xxxbs8);
        a9wpCYS.VqSO4Lt(false);
        return qKXwb9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00fc, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r14.NypfFTf(), java.lang.Integer.valueOf(UI_r6)) == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j8bBm6Bc(NCJVZmqK nCJVZmqK, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        NCJVZmqK nCJVZmqK2;
        bcOBOeMNL bcoboemnl;
        Ag92vGOx1 ag92vGOx1;
        float f;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        boolean Ads_z;
        float f2;
        String str;
        Object obj2;
        boolean ADIKda2;
        Object NypfFTf;
        bcOBOeMNL bcoboemnl2;
        boolean ADIKda3;
        Object NypfFTf2;
        Object NypfFTf3;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(-1255966351);
        int i2 = i | (a9wpCYS3.HFMOOd6dn(nCJVZmqK) ? 4 : 2) | (a9wpCYS3.ADIKda(dlg4i) ? 32 : 16);
        if (a9wpCYS3.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (NypfFTf4 == obj3) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf4;
            Context context = (Context) a9wpCYS3.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (NypfFTf5 == obj3) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(EffectDef_rFNUJbAal.YjE2wtb2(context));
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf5;
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 40.0f);
            wiscaxPx wiscaxpx = new wiscaxPx(0);
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == obj3) {
                NypfFTf6 = new c6RPsOJ(bcoboemnl3, 25);
                a9wpCYS3.IlzY9q(NypfFTf6);
            }
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.HFMOOd6dn(pCMOplmOO2, false, null, wiscaxpx, (OeH2scV0n) NypfFTf6, 11), 42.0f, TimelineKeyframeEngine.ezDzCv6, 14.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS3, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8) {
                bcoboemnl = bcoboemnl3;
            } else {
                bcoboemnl = bcoboemnl3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
            String color = clntcv2m.getColor();
            long j = XcKdE5p6S.nxY6Wnl;
            long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(12);
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            bcOBOeMNL bcoboemnl5 = bcoboemnl;
            PoseTrack_SOH0xex.whjgU(color, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, kYyJL6z2, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx12, 24.0f), kw71SC.whjgU(4.0f)), Timeline_an1.ezDzCv6(nCJVZmqK.ezDzCv6), EffectDef_vg0.l844Z), a9wpCYS, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx12, 8.0f));
            PoseTrack_kDhNd.f6rOkeW(((Boolean) bcoboemnl5.getValue()).booleanValue() ? EffectDef_kg2B870dM.VqSO4Lt() : EffectDef_AzTh91e.YjE2wtb2(), null, K1RHrz.wZgCypW(ag92vGOx12, 18.0f), j, a9wpCYS, 3504, 0);
            a9wpCYS.VqSO4Lt(true);
            if (((Boolean) bcoboemnl5.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(1262594449);
                long j2 = nCJVZmqK.ezDzCv6;
                List list = (List) bcoboemnl4.getValue();
                xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(ag92vGOx12, 14.0f, 8.0f);
                boolean z2 = ((i2 & Token.DOT) == 32) | ((i2 & 14) == 4);
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                if (z2) {
                    obj2 = obj3;
                } else {
                    obj2 = obj3;
                    if (NypfFTf7 != obj2) {
                        dLG4I dlg4i2 = (dLG4I) NypfFTf7;
                        ADIKda2 = a9wpCYS.ADIKda(context);
                        NypfFTf = a9wpCYS.NypfFTf();
                        if (!ADIKda2 || NypfFTf == obj2) {
                            bcoboemnl2 = bcoboemnl4;
                            NypfFTf = new W8FEgu(context, bcoboemnl2, 22);
                            a9wpCYS.IlzY9q(NypfFTf);
                        } else {
                            bcoboemnl2 = bcoboemnl4;
                        }
                        dLG4I dlg4i3 = (dLG4I) NypfFTf;
                        ADIKda3 = a9wpCYS.ADIKda(context);
                        NypfFTf2 = a9wpCYS.NypfFTf();
                        if (!ADIKda3 || NypfFTf2 == obj2) {
                            NypfFTf2 = new W8FEgu(context, bcoboemnl2, 23);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        dLG4I dlg4i4 = (dLG4I) NypfFTf2;
                        NypfFTf3 = a9wpCYS.NypfFTf();
                        if (NypfFTf3 == obj2) {
                            NypfFTf3 = new Ovbvbxug(5);
                            a9wpCYS.IlzY9q(NypfFTf3);
                        }
                        ag92vGOx1 = ag92vGOx12;
                        f = 4.0f;
                        obj = obj2;
                        f2 = 14.0f;
                        EffectDef_mkhcLAB.ezDzCv6(j2, dlg4i2, list, dlg4i3, dlg4i4, (OeH2scV0n) NypfFTf3, false, wZgCypW2, false, false, false, a9wpCYS, 113442816, 6, 576);
                        a9wpCYS2 = a9wpCYS;
                        Ads_z = false;
                    }
                }
                NypfFTf7 = new iUDdWu6(dlg4i, nCJVZmqK, 6);
                a9wpCYS.IlzY9q(NypfFTf7);
                dLG4I dlg4i22 = (dLG4I) NypfFTf7;
                ADIKda2 = a9wpCYS.ADIKda(context);
                NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda2) {
                }
                bcoboemnl2 = bcoboemnl4;
                NypfFTf = new W8FEgu(context, bcoboemnl2, 22);
                a9wpCYS.IlzY9q(NypfFTf);
                dLG4I dlg4i32 = (dLG4I) NypfFTf;
                ADIKda3 = a9wpCYS.ADIKda(context);
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (!ADIKda3) {
                }
                NypfFTf2 = new W8FEgu(context, bcoboemnl2, 23);
                a9wpCYS.IlzY9q(NypfFTf2);
                dLG4I dlg4i42 = (dLG4I) NypfFTf2;
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == obj2) {
                }
                ag92vGOx1 = ag92vGOx12;
                f = 4.0f;
                obj = obj2;
                f2 = 14.0f;
                EffectDef_mkhcLAB.ezDzCv6(j2, dlg4i22, list, dlg4i32, dlg4i42, (OeH2scV0n) NypfFTf3, false, wZgCypW2, false, false, false, a9wpCYS, 113442816, 6, 576);
                a9wpCYS2 = a9wpCYS;
                Ads_z = false;
            } else {
                ag92vGOx1 = ag92vGOx12;
                f = 4.0f;
                a9wpCYS2 = a9wpCYS;
                obj = obj3;
                Ads_z = false;
                f2 = 14.0f;
                a9wpCYS2.rinpGNjq6(1249964305);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            float f3 = nCJVZmqK.ul9uLJUM;
            float j8bBm6Bc = Math.abs(f3) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f3, TimelineKeyframeEngine.ezDzCv6, f) : 0.0f;
            Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
            xxxBs8 qLct9R1Ik3 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), 42.0f, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = hnbcH(a9wpCYS2, qLct9R1Ik3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            boolean z3 = Ads_z;
            PoseTrack_SOH0xex.whjgU(clntcv2m.tuSvBfW(), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx13, 8.0f));
            PZx69Wt pZx69Wt = new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, f);
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j3 = XcKdE5p6S.LjzdkTaiR;
            long j4 = XcKdE5p6S.O6GpiiET;
            long j5 = FLGa5.ETXmI;
            PoseTrack_GAL5vw l844Z2 = PoseTrack_Ecl51LNZV.l844Z(j3, j3, j5, j4, j5, 0L, 0L, 0L, a9wpCYS, 992);
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean Ads_z4 = (i2 & Token.DOT) == 32 ? true : z3;
            if ((i2 & 14) == 4) {
                z3 = true;
            }
            boolean z5 = Ads_z4 | z3;
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (z5 || NypfFTf8 == obj) {
                NypfFTf8 = new iUDdWu6(dlg4i, nCJVZmqK, 7);
                a9wpCYS.IlzY9q(NypfFTf8);
            }
            float f4 = j8bBm6Bc;
            nCJVZmqK2 = nCJVZmqK;
            PoseTrack_jBGSIfX.f6rOkeW(f4, (dLG4I) NypfFTf8, layoutWeightElement, false, pZx69Wt, 7, null, l844Z2, null, a9wpCYS, 196608, 328);
            if (f4 == TimelineKeyframeEngine.ezDzCv6) {
                str = clntcv2m.V0lNCJI();
            } else {
                str = f4 + " dp";
            }
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx13, 52.0f), j, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 2, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3504, 880);
            a9wpCYS3 = a9wpCYS;
            a9wpCYS3.VqSO4Lt(true);
        } else {
            nCJVZmqK2 = nCJVZmqK;
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_IBowIUW(nCJVZmqK2, dlg4i, i, 27);
        }
    }

    public static final void jFnKp(String str, String str2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1749010414);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), TimelineKeyframeEngine.ezDzCv6, 7.0f, 1);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, K9OlLG2);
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
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
            str3 = str2;
            PoseTrack_SOH0xex.whjgU(str3, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i2 >> 3) & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str3 = str2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new b9Dvl(str, i, str3, 3);
        }
    }

    public static final long jaf6vzc1U(long j) {
        return WbezOwy.f6rOkeW(uj7tU9.AAWjF6fH(j), uj7tU9.pCMOplmOO(j), uj7tU9.ADIKda(j), uj7tU9.HFMOOd6dn(j));
    }

    public static float[] jdqpC(ixiNe ixine, float f) {
        ixine.getClass();
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc3 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float[] fArr = {ixine.f6rOkeW, ixine.whjgU, Graphics_yhKfRoIU.hRCPsn(f) - ixine.ezDzCv6};
        return new float[]{OOSfM96gc[0], OOSfM96gc2[0], OOSfM96gc3[0], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc[1], OOSfM96gc2[1], OOSfM96gc3[1], TimelineKeyframeEngine.ezDzCv6, OOSfM96gc[2], OOSfM96gc2[2], OOSfM96gc3[2], TimelineKeyframeEngine.ezDzCv6, -xBmcM(fArr, OOSfM96gc), -xBmcM(fArr, OOSfM96gc2), -xBmcM(fArr, OOSfM96gc3), 1.0f};
    }

    public static final NIurx kYyJL6z(bcOBOeMNL bcoboemnl) {
        return (NIurx) bcoboemnl.getValue();
    }

    public static long krCyMP(int i, long j) {
        return WbezOwy.f6rOkeW(0, uj7tU9.pCMOplmOO(j), (i & 4) != 0 ? uj7tU9.ADIKda(j) : 0, uj7tU9.HFMOOd6dn(j));
    }

    public static final void l844Z(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1995712827);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), kw71SC.whjgU(10.0f)), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rGxYDgGQl, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), TimelineKeyframeEngine.ezDzCv6, 10.0f, 1);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, K9OlLG2);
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
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS2, ((i2 >> 3) & 14) | 1597440, 24576, 245674);
            a9wpCYS2 = a9wpCYS2;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new afaSqG95r(str, Ads_z, oeH2scV0n, i, 4);
        }
    }

    public static final void lfEweIeJ(String str, int i, boolean Ads_z, String str2, String str3, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1865088814);
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.HFMOOd6dn(str2) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(str3) ? 16384 : 8192) | (a9wpCYS2.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 2, 24);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(AudioDecodeAAC_Merged.LyrUgTu(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 36.0f), Ads_z ? 1.0f : 0.4f), 42.0f, TimelineKeyframeEngine.ezDzCv6, 14.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, qLct9R1Ik2);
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
            AudioDecodeAAC_Merged.pCMOplmOO(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 3456, 1008);
            PKZt48 rGxYDgGQl2 = EffectDef_SzY3wFc.rGxYDgGQl();
            boolean z2 = Ads_z && Nz1TwXGk > 2;
            int i4 = i3 & 458752;
            boolean l844Z2 = (i4 == 131072) | a9wpCYS.l844Z(Nz1TwXGk);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (l844Z2 || NypfFTf == ss1Var) {
                NypfFTf = new VZ5KUK(dlg4i, Nz1TwXGk, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Je7HgT((i3 >> 6) & Token.DOT, a9wpCYS, (OeH2scV0n) NypfFTf, rGxYDgGQl2, str2, z2);
            AudioDecodeAAC_Merged.pCMOplmOO(String.valueOf(Nz1TwXGk), K1RHrz.rj2oTU(ag92vGOx1, 32.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.K9OlLG, null, 0L, 3, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28080, 864);
            a9wpCYS2 = a9wpCYS;
            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
            boolean z3 = Ads_z && Nz1TwXGk < 24;
            boolean l844Z3 = (i4 == 131072) | a9wpCYS2.l844Z(Nz1TwXGk);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (l844Z3 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new VZ5KUK(dlg4i, Nz1TwXGk, 4);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            Je7HgT((i3 >> 9) & Token.DOT, a9wpCYS2, (OeH2scV0n) NypfFTf2, udFZ2CUi, str3, z3);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new dFDrTw0(str, i, Ads_z, str2, str3, dlg4i, i2);
        }
    }

    public static float[] nATouEU(List list, float[] fArr) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fArr = WfEYtijf(fArr, (J9QzZ) it.next());
            if (fArr.length == 0) {
                break;
            }
        }
        return fArr;
    }

    public static final void nRQYckxJL(String str, final float f, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1670202655);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            boolean Ads_z = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new WorkMgr_AkL4EL2G4(str, skjdi, 27);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL jFnKp = EffectDef_lpDEzQ097.jFnKp(null, str, (HZG6iE9) NypfFTf, a9wpCYS, ((i2 << 3) & Token.DOT) | 6);
            AudioDecodeAAC_Merged.f6rOkeW(xxxbs8, DepthMeshTextureRenderer.wZgCypW, EffectDef_ahYTF0COw.ABtCvv(-1705009609, new GDlMcAC() { // from class: b0JpFivn
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ipx7e8r.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        long DVehOvVpO = EffectDef_wMIEmhTEE.DVehOvVpO(ipx7e8r, f, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2);
                        FillElement fillElement = K1RHrz.f6rOkeW;
                        float whjgU2 = Z6fZ8Q.whjgU(DVehOvVpO);
                        float f6rOkeW2 = Z6fZ8Q.f6rOkeW(DVehOvVpO);
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 whjgU3 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.K9OlLG(ag92vGOx1, whjgU2, f6rOkeW2), kw71SC.whjgU(16.0f)), FLGa5.whjgU, EffectDef_vg0.l844Z);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU3);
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
                        Graphics_d1CbL d1cbl = (Graphics_d1CbL) jFnKp.getValue();
                        if (d1cbl != null) {
                            a9wpCYS2.rinpGNjq6(-1867362706);
                            Timeline_an1.AAWjF6fH(d1cbl, null, K1RHrz.ezDzCv6, pK9WRK.whjgU, a9wpCYS2, 25008, 232);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1867112691);
                            PoseTrack_pRyIHDHp.f6rOkeW(K1RHrz.wZgCypW(ag92vGOx1, 28.0f), XcKdE5p6S.LjzdkTaiR, 3.0f, 0L, 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 438, 56);
                            a9wpCYS2 = a9wpCYS2;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, ((i2 >> 6) & 14) | 3120, 4);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new lCqYPf5Qs(str, f, xxxbs8, i, 0);
        }
    }

    public static final String nccOKIk2y(bcOBOeMNL bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static final void nxY6Wnl(Object obj, Object obj2, Object obj3, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2) | a9wpCYS.HFMOOd6dn(obj3);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(NypfFTf);
        }
    }

    public static void ofb4fG(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static final float oi1me3gJ(Hgara hgara, int i, int i2) {
        hgara.getClass();
        float f = TimelineKeyframeEngine.ezDzCv6;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = (4 * i) + i3;
            if ((hgara.f6rOkeW[i4] & 255) == i2) {
                f += hgara.whjgU[i4];
            }
        }
        return f;
    }

    public static final void pCMOplmOO(Object obj, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS) {
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new PRbpKfl(dlg4i);
            a9wpCYS.IlzY9q(NypfFTf);
        }
    }

    public static final xxxBs8 qKXwb9(PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        if (xxxbs8.whjgU(PoseTrack_b2K87u.wDcZsq)) {
            return xxxbs8;
        }
        a9wpCYS.oi1me3gJ(1219399079);
        xxxBs8 xxxbs82 = (xxxBs8) xxxbs8.f6rOkeW(new ek919ugx(3, a9wpCYS), Ag92vGOx1.f6rOkeW);
        a9wpCYS.VqSO4Lt(false);
        return xxxbs82;
    }

    public static final long qLct9R1Ik(DataModel_cC6426 cc6426) {
        return cc6426.HFMOOd6dn();
    }

    public static final void rDKpR1(Context context, sqkxMv2h sqkxmv2h, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, OeH2scV0n oeH2scV0n) {
        if (O6GpiiET(bcoboemnl) || ((OeH2scV0n) bcoboemnl2.getValue()) != null) {
            return;
        }
        if (Build.VERSION.SDK_INT > 28 || EffectDef_ts0.HyZdy(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            oeH2scV0n.f6rOkeW();
        } else {
            bcoboemnl2.setValue(oeH2scV0n);
            sqkxmv2h.tbvUv("android.permission.WRITE_EXTERNAL_STORAGE", null);
        }
    }

    public static final fGBdQ rGxYDgGQl(bcOBOeMNL bcoboemnl) {
        return (fGBdQ) bcoboemnl.getValue();
    }

    public static final boolean rhcemTaC(MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.wZgCypW == null) {
            return false;
        }
        MKA2OqNGg O6GpiiET2 = mKA2OqNGg.O6GpiiET();
        return (O6GpiiET2 != null ? O6GpiiET2.wZgCypW : null) == null || mKA2OqNGg.DeqBrqJkz.whjgU;
    }

    public static final String rinpGNjq6(Object[] objArr, int i, int i2, N5T89 n5t89) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == n5t89) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final String rj2oTU(bcOBOeMNL bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static Double s58UT5AXy(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            return Kw4VCW3((String) obj);
        }
        return null;
    }

    public static float tGbU5au(float[] fArr) {
        int length = fArr.length / 2;
        if (length < 3) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        int i = 0;
        double d = 0.0d;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i * 2;
            int i4 = (i2 % length) * 2;
            d = x81uH1X.nccOKIk2y(fArr[i4], fArr[i3 + 1], fArr[i3] * fArr[i4 + 1], d);
            i = i2;
        }
        return (float) (Math.abs(d) / 2.0d);
    }

    public static final PKZt48 tbvUv() {
        PKZt48 pKZt48 = wG8XtF;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(9.0f, 16.17f));
        arrayList.add(new U8a9StTwD(4.83f, 12.0f));
        arrayList.add(new uonzo3H5s(-1.42f, 1.41f));
        arrayList.add(new U8a9StTwD(9.0f, 19.0f));
        arrayList.add(new U8a9StTwD(21.0f, 7.0f));
        arrayList.add(new uonzo3H5s(-1.41f, -1.41f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wG8XtF = whjgU2;
        return whjgU2;
    }

    public static final int u7AVZt5(bcOBOeMNL bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).intValue();
    }

    public static final void udFZ2CUi(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(1071453340);
        int i2 = 6;
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(Ag92vGOx1.f6rOkeW, 14.0f, 4.0f), 1.0f), 1.0f), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new kqX6QuKU(i, i2);
        }
    }

    public static final void ul9uLJUM(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(886652175);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(16.0f)), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), 1.0f, XcKdE5p6S.rGxYDgGQl, kw71SC.whjgU(16.0f)), false, null, null, oeH2scV0n, 15), 16.0f, 12.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, wZgCypW2);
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
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(ag92vGOx1, 44.0f), XcKdE5p6S.rj2oTU, kw71SC.whjgU(12.0f));
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = hnbcH(a9wpCYS2, whjgU2);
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
            PoseTrack_kDhNd.f6rOkeW(fOimT(), null, null, XcKdE5p6S.LjzdkTaiR, a9wpCYS2, 3120, 4);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = hnbcH(a9wpCYS2, layoutWeightElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
            PoseTrack_SOH0xex.whjgU(clntcv2m.sWTgFpF(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(50919956);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                EffectDef_vg0.QVd7WzeM(null, 18.0f, a9wpCYS2, 48, 1);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-15510409);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new afaSqG95r(str, Ads_z, oeH2scV0n, i, 0);
        }
    }

    public static final void v1apS(bcOBOeMNL bcoboemnl, boolean Ads_z) {
        bcoboemnl.setValue(Boolean.valueOf(Ads_z));
    }

    public static final PKZt48 vMWSEP5G() {
        PKZt48 pKZt48 = wDcZsq;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Draw", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(18.85f, 10.39f);
        ol8hshfc.ADIKda(1.06f, -1.06f);
        ol8hshfc.l844Z(0.78f, -0.78f, 0.78f, -2.05f, TimelineKeyframeEngine.ezDzCv6, -2.83f);
        ol8hshfc.pCMOplmOO(18.5f, 5.09f);
        ol8hshfc.l844Z(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ADIKda(-1.06f, 1.06f);
        ol8hshfc.pCMOplmOO(18.85f, 10.39f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.19f, 7.56f);
        ol8hshfc.pCMOplmOO(4.0f, 16.76f);
        ol8hshfc.yzolvGg(21.0f);
        ol8hshfc.HFMOOd6dn(4.24f);
        ol8hshfc.ADIKda(9.19f, -9.19f);
        ol8hshfc.pCMOplmOO(13.19f, 7.56f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 17.5f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.19f, -2.54f, 3.5f, -5.0f, 3.5f);
        ol8hshfc.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, -0.45f, -1.0f, -1.0f);
        ol8hshfc.ETXmI(0.45f, -1.0f, 1.0f, -1.0f);
        ol8hshfc.l844Z(1.54f, TimelineKeyframeEngine.ezDzCv6, 3.0f, -0.73f, 3.0f, -1.5f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.47f, -0.48f, -0.87f, -1.23f, -1.2f);
        ol8hshfc.ADIKda(1.48f, -1.48f);
        ol8hshfc.ul9uLJUM(18.32f, 15.45f, 19.0f, 16.29f, 19.0f, 17.5f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.58f, 13.35f);
        ol8hshfc.ul9uLJUM(3.61f, 12.79f, 3.0f, 12.06f, 3.0f, 11.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.8f, 1.89f, -2.63f, 3.56f, -3.36f);
        ol8hshfc.ul9uLJUM(7.59f, 7.18f, 9.0f, 6.56f, 9.0f, 6.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.41f, -0.78f, -1.0f, -2.0f, -1.0f);
        ol8hshfc.ul9uLJUM(5.74f, 5.0f, 5.2f, 5.61f, 5.17f, 5.64f);
        ol8hshfc.ul9uLJUM(4.82f, 6.05f, 4.19f, 6.1f, 3.77f, 5.76f);
        ol8hshfc.ul9uLJUM(3.36f, 5.42f, 3.28f, 4.81f, 3.62f, 4.38f);
        ol8hshfc.ul9uLJUM(3.73f, 4.24f, 4.76f, 3.0f, 7.0f, 3.0f);
        ol8hshfc.l844Z(2.24f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 1.32f, 4.0f, 3.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.87f, -1.93f, 2.72f, -3.64f, 3.47f);
        ol8hshfc.ul9uLJUM(6.42f, 9.88f, 5.0f, 10.5f, 5.0f, 11.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.31f, 0.43f, 0.6f, 1.07f, 0.86f);
        ol8hshfc.pCMOplmOO(4.58f, 13.35f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wDcZsq = whjgU2;
        return whjgU2;
    }

    public static final String vm8bbaTX(clnTCv2M clntcv2m, fHeMXd0 fhemxd0, String str) {
        switch (fhemxd0.ordinal()) {
            case 0:
                return clntcv2m.nV4sM42();
            case 1:
                return clntcv2m.ZguRX();
            case 2:
                return clntcv2m.g3Qmkc9();
            case 3:
                return clntcv2m.HtqhYjc();
            case 4:
                return clntcv2m.gUDwEioZs();
            case 5:
                return clntcv2m.ox4HGt();
            case 6:
                return clntcv2m.KJhseckpq();
            case 7:
                return clntcv2m.h2fRkSbJ();
            case 8:
                return clntcv2m.eqTAAq9U7();
            case 9:
                return clntcv2m.aEetka();
            case 10:
                return str == null ? clntcv2m.de7EoyJjq() : str;
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static final void vnhhF08tq(Object[] objArr, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean Ads_z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            Ads_z |= a9wpCYS.HFMOOd6dn(obj);
        }
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
            a9wpCYS.IlzY9q(new iL5azNS(uRTwCe9Pt, hZG6iE9));
        }
    }

    public static H2ruV vw9q9qHLp(float[] fArr, H2ruV h2ruV) {
        fArr.getClass();
        h2ruV.getClass();
        float f = fArr[0];
        float f2 = h2ruV.f6rOkeW;
        float f3 = fArr[4];
        float f4 = h2ruV.whjgU;
        float f5 = (f3 * f4) + (f * f2);
        float f6 = fArr[8];
        float UI_f7 = h2ruV.ezDzCv6;
        return new H2ruV((f6 * UI_f7) + f5, (fArr[9] * UI_f7) + (fArr[5] * f4) + (fArr[1] * f2), (fArr[10] * UI_f7) + (fArr[6] * f4) + (fArr[2] * f2));
    }

    public static final void w1oFEcp8(List list, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1559837746);
        int i3 = i | (a9wpCYS2.ADIKda(list) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new ROs9uS2J(26, clntcv2m);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            String RB9Whqf = BVWVeKmIb.RB9Whqf(list, ", ", null, null, (dLG4I) NypfFTf, 30);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(14.0f));
            long j = XcKdE5p6S.JDp16;
            xxxBs8 LyrUgTu2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(whjgU2, 1.0f, j, kw71SC.whjgU(14.0f)), 14.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = hnbcH(a9wpCYS2, LyrUgTu2);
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
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = hnbcH(a9wpCYS2, ag92vGOx1);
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
            EffectDef_vg0.QVd7WzeM(null, 18.0f, a9wpCYS2, 48, 1);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            i2 = i;
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m.abfa99w() : clntcv2m.fhD5c(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_SOH0xex.whjgU(RB9Whqf, null, j, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m.YhnlD() : clntcv2m.aX95f(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new EffectDef_usEymCAlp(list, Ads_z, i2, 5);
        }
    }

    public static final void wDcZsq(umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, Context context, String str, String str2, xIoW1C xiow1c, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, bcOBOeMNL bcoboemnl12, GrZwg grZwg) {
        if (((Boolean) bcoboemnl.getValue()).booleanValue() || LjzdkTaiR(bcoboemnl2)) {
            return;
        }
        bcoboemnl.setValue(Boolean.TRUE);
        cc6426.ADIKda(SystemClock.elapsedRealtime());
        bcoboemnl3.setValue(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
        bcoboemnl4.setValue(null);
        bcoboemnl5.setValue(null);
        VqSO4Lt(bcoboemnl6, false);
        bcoboemnl12.setValue(EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new lF3nWRL(context, str, str2, xiow1c, grZwg, clntcv2m, bcoboemnl7, bcoboemnl8, bcoboemnl3, bcoboemnl9, bcoboemnl5, bcoboemnl6, bcoboemnl4, bcoboemnl10, bcoboemnl11, bcoboemnl, null), 3));
    }

    public static final Integer wG8XtF(bcOBOeMNL bcoboemnl) {
        return (Integer) bcoboemnl.getValue();
    }

    public static final fHeMXd0 wZgCypW(bcOBOeMNL bcoboemnl) {
        return (fHeMXd0) bcoboemnl.getValue();
    }

    public static final void whjgU(boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1592040080);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                Ads_z = true;
            }
            EffectDef_q6Jrxn.whjgU(Ads_z, oeH2scV0n, a9wpCYS, i3 & Token.VAR, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new X0RvCz(Ads_z, oeH2scV0n, i, i2);
        }
    }

    public static final float xBmcM(float[] fArr, float[] fArr2) {
        Iterator it = vgE25n5N.ICM9sxe(fArr2).iterator();
        double d = 0.0d;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return (float) d;
            }
            int nextInt = vga4y9fVar.nextInt();
            d += fArr2[nextInt] * fArr[nextInt];
        }
    }

    public static final PKZt48 y5Wb1RRUB() {
        PKZt48 pKZt48 = YjE2wtb2;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.CropSquare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(18.0f, 4.0f, 6.0f, 4.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(12.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(12.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(20.0f, 6.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 18.0f);
        HFMOOd6dn2.pCMOplmOO(6.0f, 18.0f);
        HFMOOd6dn2.pCMOplmOO(6.0f, 6.0f);
        HFMOOd6dn2.HFMOOd6dn(12.0f);
        HFMOOd6dn2.LyrUgTu(12.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        YjE2wtb2 = whjgU2;
        return whjgU2;
    }

    public static final float yzolvGg(bcOBOeMNL bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).floatValue();
    }
}
