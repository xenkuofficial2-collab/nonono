package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Paint;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.StrictMode;
import android.text.Layout;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.alluka.keyflawx.auth.AuthConfig;
import java.Ads_io.BufferedReader;
import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileReader;
import java.Ads_io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_wUzRf implements JNul2WDn {
    public static PKZt48 LjzdkTaiR;
    public static final MLInfer_p40 O6GpiiET;
    public static Boolean YjE2wtb2;
    public static String efpUr;
    public static PKZt48 kYyJL6z;
    public static PKZt48 nccOKIk2y;
    public static final MLInfer_WIy18LJq[] rGxYDgGQl;
    public static final MLInfer_WIy18LJq rj2oTU;
    public static PKZt48 u7AVZt5;
    public static final ak0 v1apS;
    public static int wG8XtF;
    public static final char[] ADIKda = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'Ads_b', 'c', 'd', 'e', 'f'};
    public static final DKCE14bk AAWjF6fH = new DKCE14bk(-1.0f);
    public static final DKCE14bk QVd7WzeM = new DKCE14bk(1.0f);
    public static final Xlrwu2ErR ETXmI = new Xlrwu2ErR(-1.0f);
    public static final Xlrwu2ErR yzolvGg = new Xlrwu2ErR(1.0f);
    public static final PoseTrack_I5TUgJER LyrUgTu = new PoseTrack_I5TUgJER(new EffectDef_XjXER(10), false, -876067793);
    public static final PoseTrack_I5TUgJER wZgCypW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(11), false, 1029133780);
    public static final PoseTrack_I5TUgJER K9OlLG = new PoseTrack_I5TUgJER(new EffectDef_XjXER(12), false, -1292106330);
    public static final Object VqSO4Lt = new Object();
    public static final float[] qLct9R1Ik = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};

    static {
        MLInfer_WIy18LJq wIy18LJq = new MLInfer_WIy18LJq("CLIENT_TELEMETRY");
        rj2oTU = wIy18LJq;
        rGxYDgGQl = new MLInfer_WIy18LJq[]{wIy18LJq};
        O6GpiiET = new MLInfer_p40(8);
        v1apS = new ak0(15);
    }

    public static final DataModel_yluye A05T2PMh(boolean Ads_z, float f, float f2, float f3, float f4, float f5) {
        if (!Ads_z || f <= 1.0E-4f) {
            return new DataModel_yluye(Float.valueOf(f4), Float.valueOf(f5));
        }
        float sqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
        if (sqrt <= 1.0E-4f) {
            sqrt = f;
        }
        return new DataModel_yluye(Float.valueOf(((-f2) / f) * sqrt), Float.valueOf(((-f3) / f) * sqrt));
    }

    public static final void AAWjF6fH(FfwSpBk ffwSpBk, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Op8KtroR ul9uLJUM;
        a9wpCYS.tGbU5au(626339208);
        int i2 = (a9wpCYS.ADIKda(ffwSpBk) ? 4 : 2) | i | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16);
        int i3 = 1;
        if (!a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            a9wpCYS.VIhQS3();
        } else if (Ads_z) {
            a9wpCYS.rinpGNjq6(1529773841);
            JA4Hu jA4Hu = ffwSpBk.ul9uLJUM;
            QM13DLl5f qM13DLl5f = null;
            if (jA4Hu != null && (ul9uLJUM = jA4Hu.ul9uLJUM()) != null) {
                QM13DLl5f qM13DLl5f2 = ul9uLJUM.f6rOkeW;
                JA4Hu jA4Hu2 = ffwSpBk.ul9uLJUM;
                if (!(jA4Hu2 != null ? jA4Hu2.K9OlLG : true)) {
                    qM13DLl5f = qM13DLl5f2;
                }
            }
            if (qM13DLl5f == null) {
                a9wpCYS.rinpGNjq6(1530097387);
            } else {
                a9wpCYS.rinpGNjq6(1530097388);
                if (daAp3zg.ezDzCv6(ffwSpBk.yzolvGg().whjgU)) {
                    a9wpCYS.rinpGNjq6(2110860558);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(2109807302);
                    int rGxYDgGQl2 = ffwSpBk.whjgU.rGxYDgGQl((int) (ffwSpBk.yzolvGg().whjgU >> 32));
                    int rGxYDgGQl3 = ffwSpBk.whjgU.rGxYDgGQl((int) (ffwSpBk.yzolvGg().whjgU & 4294967295L));
                    fu4co f6rOkeW = qM13DLl5f.f6rOkeW(rGxYDgGQl2);
                    fu4co f6rOkeW2 = qM13DLl5f.f6rOkeW(Math.max(rGxYDgGQl3 - 1, 0));
                    JA4Hu jA4Hu3 = ffwSpBk.ul9uLJUM;
                    if (jA4Hu3 == null || !((Boolean) jA4Hu3.yzolvGg.getValue()).booleanValue()) {
                        a9wpCYS.rinpGNjq6(2110490542);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(2110225306);
                        EffectDef_naDfNLY.f6rOkeW(true, f6rOkeW, ffwSpBk, a9wpCYS, ((i2 << 6) & 896) | 6);
                        a9wpCYS.VqSO4Lt(false);
                    }
                    JA4Hu jA4Hu4 = ffwSpBk.ul9uLJUM;
                    if (jA4Hu4 == null || !((Boolean) jA4Hu4.LyrUgTu.getValue()).booleanValue()) {
                        a9wpCYS.rinpGNjq6(2110838734);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(2110574459);
                        EffectDef_naDfNLY.f6rOkeW(false, f6rOkeW2, ffwSpBk, a9wpCYS, ((i2 << 6) & 896) | 6);
                        a9wpCYS.VqSO4Lt(false);
                    }
                    a9wpCYS.VqSO4Lt(false);
                }
                JA4Hu jA4Hu5 = ffwSpBk.ul9uLJUM;
                if (jA4Hu5 != null) {
                    DataModel_V5wTnZ v5wTnZ = jA4Hu5.ETXmI;
                    if (!EffectDef_kpF3wsvz.efpUr(ffwSpBk.rGxYDgGQl.f6rOkeW.AAWjF6fH, ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH)) {
                        v5wTnZ.setValue(Boolean.FALSE);
                    }
                    if (jA4Hu5.whjgU()) {
                        if (((Boolean) v5wTnZ.getValue()).booleanValue()) {
                            ffwSpBk.VqSO4Lt();
                        } else {
                            ffwSpBk.LyrUgTu();
                        }
                    }
                }
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.rinpGNjq6(1989076778);
            a9wpCYS.VqSO4Lt(false);
            ffwSpBk.LyrUgTu();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new EffectDef_usEymCAlp(ffwSpBk, Ads_z, i, i3);
        }
    }

    public static ArrayList ABtCvv(List list, xDn4fNikm xdn4fnikm, boolean Ads_z, float f, float f2, boolean z2) {
        VlqFMIt f6rOkeW;
        list.getClass();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            if (i == xdn4fnikm.f6rOkeW) {
                List list2 = tIe1hOChq.f6rOkeW;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                int i3 = 0;
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    VlqFMIt vlqFMIt = (VlqFMIt) obj2;
                    if (i3 == xdn4fnikm.whjgU) {
                        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
                        if (Ads_z) {
                            DataModel_yluye A05T2PMh = A05T2PMh(z2, sqrt, f, f2, vlqFMIt.ezDzCv6, vlqFMIt.ul9uLJUM);
                            f6rOkeW = VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((Number) A05T2PMh.ADIKda).floatValue(), ((Number) A05T2PMh.AAWjF6fH).floatValue(), f, f2, null, 67);
                        } else {
                            DataModel_yluye A05T2PMh2 = A05T2PMh(z2, sqrt, f, f2, vlqFMIt.l844Z, vlqFMIt.UgSSdblux);
                            f6rOkeW = VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2, ((Number) A05T2PMh2.ADIKda).floatValue(), ((Number) A05T2PMh2.AAWjF6fH).floatValue(), null, 67);
                        }
                        vlqFMIt = f6rOkeW;
                    }
                    arrayList2.add(vlqFMIt);
                    i3 = i4;
                }
                tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2);
            }
            arrayList.add(tIe1hOChq);
            i = i2;
        }
        return arrayList;
    }

    public static final void ADIKda(final MMkv7 mMkv7, final byte[] bArr, final String str, OeH2scV0n oeH2scV0n, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        OeH2scV0n oeH2scV0n2;
        mMkv7.getClass();
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(333073597);
        int i2 = i | (a9wpCYS.ADIKda(mMkv7) ? 4 : 2) | (a9wpCYS.ADIKda(bArr) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            final Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final umLoksz umloksz = (umLoksz) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            final FwjSc fwjSc = mMkv7.f6rOkeW;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                oeH2scV0n2 = oeH2scV0n;
                NypfFTf3 = new CUr4r(24, oeH2scV0n2, bcoboemnl);
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                oeH2scV0n2 = oeH2scV0n;
            }
            final OeH2scV0n oeH2scV0n3 = oeH2scV0n2;
            PoseTrack_rfFmAGly.f6rOkeW((OeH2scV0n) NypfFTf3, null, PoseTrack_rfFmAGly.UgSSdblux(6, 2, a9wpCYS), TimelineKeyframeEngine.ezDzCv6, false, null, XcKdE5p6S.QVd7WzeM, 0L, 0L, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-2052690145, new GDlMcAC() { // from class: G8CglL9
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    FwjSc fwjSc2;
                    Ag92vGOx1 ag92vGOx1;
                    KJ6awnFR5 kJ6awnFR5;
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    PoseTrack_B4nhmkOZi b4nhmkOZi2;
                    PoseTrack_B4nhmkOZi b4nhmkOZi3;
                    PoseTrack_B4nhmkOZi b4nhmkOZi4;
                    clnTCv2M clntcv2m2;
                    boolean Ads_z;
                    int i3;
                    ArrayList arrayList;
                    clnTCv2M clntcv2m3;
                    G8CglL9 g8CglL9;
                    MMkv7 mMkv72;
                    boolean z2;
                    bcOBOeMNL bcoboemnl2;
                    ss1 ss1Var2;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    bcOBOeMNL bcoboemnl3;
                    boolean z3;
                    KJ6awnFR5 kJ6awnFR52;
                    PoseTrack_B4nhmkOZi b4nhmkOZi5;
                    FwjSc fwjSc3;
                    int i4;
                    boolean Ads_z4;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((PoseTrack_jmuqr) obj).getClass();
                    byte Ads_b = 0;
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(MediaCodec_X5PRUel.K9OlLG(PoseTrack_fr1.yzolvGg(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS3), true), 16.0f, TimelineKeyframeEngine.ezDzCv6, 2), TimelineKeyframeEngine.ezDzCv6, 18.0f, TimelineKeyframeEngine.ezDzCv6, 28.0f, 5);
                        int i5 = 3;
                        xCKivj xckivj = new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(i5, Ads_b));
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS3, 6);
                        int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, qLct9R1Ik2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi6, f6rOkeW);
                        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi7, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi8);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi9, hnbcH);
                        clnTCv2M clntcv2m4 = clnTCv2M.this;
                        PoseTrack_SOH0xex.whjgU(clntcv2m4.b1UBBNLYI(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597824, 0, 262058);
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        FwjSc fwjSc4 = fwjSc;
                        if (fwjSc4 != null) {
                            String str2 = fwjSc4.UgSSdblux;
                            ARK7g aRK7g = fwjSc4.pCMOplmOO;
                            a9wpCYS4.rinpGNjq6(-553888747);
                            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(i5, (byte) 0)), ncUaWNd, a9wpCYS4, 6);
                            int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx12);
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                kJ6awnFR52 = kJ6awnFR53;
                                a9wpCYS4.ETXmI(kJ6awnFR52);
                            } else {
                                kJ6awnFR52 = kJ6awnFR53;
                                a9wpCYS4.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi6, f6rOkeW2);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi7, yzolvGg3);
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                                b4nhmkOZi5 = b4nhmkOZi8;
                                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi5);
                            } else {
                                b4nhmkOZi5 = b4nhmkOZi8;
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi9, hnbcH2);
                            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS4, 48);
                            int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg4 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx12);
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                a9wpCYS4.ETXmI(kJ6awnFR52);
                            } else {
                                a9wpCYS4.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi6, f6rOkeW3);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi7, yzolvGg4);
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi5);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi9, hnbcH3);
                            kJ6awnFR5 = kJ6awnFR52;
                            b4nhmkOZi = b4nhmkOZi6;
                            b4nhmkOZi2 = b4nhmkOZi7;
                            b4nhmkOZi3 = b4nhmkOZi5;
                            b4nhmkOZi4 = b4nhmkOZi9;
                            PoseTrack_SOH0xex.whjgU(fwjSc4.whjgU, new LayoutWeightElement(1.0f, false), XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(17), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597824, 0, 262056);
                            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.rj2oTU(ag92vGOx12, 10.0f));
                            EffectDef_r20.QVd7WzeM(aRK7g, null, false, a9wpCYS4, 0, 6);
                            a9wpCYS4.VqSO4Lt(true);
                            clntcv2m2 = clntcv2m4;
                            PoseTrack_SOH0xex.whjgU(BVWVeKmIb.RB9Whqf(oq9Xze3p.w1oFEcp8(clntcv2m4.ATeIoEz(fwjSc4.l844Z), clntcv2m4.DrZmwry(fwjSc4.ezDzCv6)), "  ·  ", null, null, null, 62), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
                            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                            String str3 = str;
                            if (str3 != null) {
                                a9wpCYS5.rinpGNjq6(1318103578);
                                fwjSc3 = fwjSc4;
                                i4 = 1312659420;
                                PoseTrack_SOH0xex.whjgU(clntcv2m2.wglSLK(str3), null, XcKdE5p6S.rDKpR1, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262122);
                                a9wpCYS5 = a9wpCYS5;
                                Ads_z4 = false;
                            } else {
                                fwjSc3 = fwjSc4;
                                i4 = 1312659420;
                                Ads_z4 = false;
                                a9wpCYS5.rinpGNjq6(1312659420);
                            }
                            a9wpCYS5.VqSO4Lt(Ads_z4);
                            if (FrFCZD.M2b6zB(str2)) {
                                a9wpCYS5.rinpGNjq6(i4);
                                a9wpCYS5.VqSO4Lt(Ads_z4);
                            } else {
                                a9wpCYS5.rinpGNjq6(1318418104);
                                long j = XcKdE5p6S.vnhhF08tq;
                                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(12);
                                long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(16);
                                xxxBs8 qLct9R1Ik3 = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx12, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                                PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                                boolean z5 = Ads_z4;
                                PoseTrack_SOH0xex.whjgU(str2, qLct9R1Ik3, j, kYyJL6z2, null, null, null, 0L, null, kYyJL6z3, 0, false, 0, 0, null, null, a9wpCYS6, 25008, 48, 260072);
                                a9wpCYS5 = a9wpCYS6;
                                a9wpCYS5.VqSO4Lt(z5);
                                Ads_z4 = z5;
                            }
                            String DeqBrqJkz = AudioDecodeAAC_Merged.DeqBrqJkz(AudioDecodeAAC_Merged.nxY6Wnl(aRK7g), clntcv2m2);
                            long j2 = XcKdE5p6S.vnhhF08tq;
                            long kYyJL6z4 = EffectDef_swMCD5Wa.kYyJL6z(12);
                            long kYyJL6z5 = EffectDef_swMCD5Wa.kYyJL6z(16);
                            xxxBs8 qLct9R1Ik4 = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx12, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS5;
                            Ads_z = Ads_z4;
                            ag92vGOx1 = ag92vGOx12;
                            PoseTrack_SOH0xex.whjgU(DeqBrqJkz, qLct9R1Ik4, j2, kYyJL6z4, null, null, null, 0L, null, kYyJL6z5, 0, false, 0, 0, null, null, a9wpCYS7, 25008, 48, 260072);
                            a9wpCYS4 = a9wpCYS7;
                            a9wpCYS4.VqSO4Lt(true);
                            fwjSc2 = fwjSc3;
                            EffectDef_wUzRf.QVd7WzeM(clntcv2m2.UhKhm3qDn(fwjSc2.ADIKda.size()), EffectDef_ahYTF0COw.ABtCvv(1974220356, new PoseTrack_DNgoHIy5U(fwjSc2, clntcv2m2), a9wpCYS4), a9wpCYS4, 48);
                            a9wpCYS4.VqSO4Lt(Ads_z);
                            i3 = -558366387;
                        } else {
                            fwjSc2 = fwjSc4;
                            ag92vGOx1 = ag92vGOx12;
                            kJ6awnFR5 = kJ6awnFR53;
                            b4nhmkOZi = b4nhmkOZi6;
                            b4nhmkOZi2 = b4nhmkOZi7;
                            b4nhmkOZi3 = b4nhmkOZi8;
                            b4nhmkOZi4 = b4nhmkOZi9;
                            clntcv2m2 = clntcv2m4;
                            Ads_z = false;
                            i3 = -558366387;
                            a9wpCYS4.rinpGNjq6(-558366387);
                            a9wpCYS4.VqSO4Lt(false);
                        }
                        MMkv7 mMkv73 = mMkv7;
                        ArrayList arrayList2 = mMkv73.whjgU;
                        ArrayList arrayList3 = mMkv73.ezDzCv6;
                        ArrayList arrayList4 = mMkv73.whjgU;
                        if (arrayList2.isEmpty()) {
                            arrayList = arrayList4;
                            a9wpCYS4.rinpGNjq6(i3);
                        } else {
                            a9wpCYS4.rinpGNjq6(-550616046);
                            EffectDef_wUzRf.pCMOplmOO(clntcv2m2.rwRjel(), arrayList4, EffectDef_mkhcLAB.DeqBrqJkz(), XcKdE5p6S.wG8XtF, XcKdE5p6S.YjE2wtb2, a9wpCYS4, 27648);
                            arrayList = arrayList4;
                        }
                        a9wpCYS4.VqSO4Lt(Ads_z);
                        if (arrayList3.isEmpty()) {
                            a9wpCYS4.rinpGNjq6(i3);
                        } else {
                            a9wpCYS4.rinpGNjq6(-550378617);
                            String u5EaIp = clntcv2m2.u5EaIp();
                            PKZt48 pKZt48 = PoseTrack_fr1.UgSSdblux;
                            if (pKZt48 == null) {
                                d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.WarningAmber", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i6 = eYdkT.f6rOkeW;
                                long j3 = FLGa5.whjgU;
                                T6lqm57d t6lqm57d = new T6lqm57d(j3);
                                oL8HshFc ol8hshfc = new oL8HshFc();
                                ol8hshfc.AAWjF6fH(12.0f, 5.99f);
                                ol8hshfc.pCMOplmOO(19.53f, 19.0f);
                                ol8hshfc.UgSSdblux(4.47f);
                                ol8hshfc.pCMOplmOO(12.0f, 5.99f);
                                ol8hshfc.AAWjF6fH(12.0f, 2.0f);
                                ol8hshfc.pCMOplmOO(1.0f, 21.0f);
                                ol8hshfc.HFMOOd6dn(22.0f);
                                cJndfciT.kYyJL6z(ol8hshfc, 12.0f, 2.0f, 12.0f, 2.0f);
                                d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                T6lqm57d t6lqm57d2 = new T6lqm57d(j3);
                                ArrayList arrayList5 = new ArrayList(32);
                                arrayList5.add(new bLzE5q(13.0f, 16.0f));
                                arrayList5.add(new uonzo3H5s(-2.0f, TimelineKeyframeEngine.ezDzCv6));
                                arrayList5.add(new uonzo3H5s(TimelineKeyframeEngine.ezDzCv6, 2.0f));
                                arrayList5.add(new uonzo3H5s(2.0f, TimelineKeyframeEngine.ezDzCv6));
                                t9lJdj t9ljdj = t9lJdj.ezDzCv6;
                                arrayList5.add(t9ljdj);
                                d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList5, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                T6lqm57d t6lqm57d3 = new T6lqm57d(j3);
                                ArrayList arrayList6 = new ArrayList(32);
                                arrayList6.add(new bLzE5q(13.0f, 10.0f));
                                arrayList6.add(new uonzo3H5s(-2.0f, TimelineKeyframeEngine.ezDzCv6));
                                arrayList6.add(new uonzo3H5s(TimelineKeyframeEngine.ezDzCv6, 5.0f));
                                arrayList6.add(new uonzo3H5s(2.0f, TimelineKeyframeEngine.ezDzCv6));
                                arrayList6.add(t9ljdj);
                                d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList6, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                pKZt48 = d5fsfvv1s.whjgU();
                                PoseTrack_fr1.UgSSdblux = pKZt48;
                            }
                            PKZt48 pKZt482 = pKZt48;
                            long j4 = XcKdE5p6S.JDp16;
                            EffectDef_wUzRf.pCMOplmOO(u5EaIp, arrayList3, pKZt482, Timeline_an1.HyZdy(0.14f, XcKdE5p6S.QVd7WzeM, j4), j4, a9wpCYS4, 24576);
                            Ads_z = false;
                        }
                        a9wpCYS4.VqSO4Lt(Ads_z);
                        if (fwjSc2 == null && arrayList.isEmpty()) {
                            a9wpCYS4.rinpGNjq6(-550087279);
                            PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS4;
                            clntcv2m3 = clntcv2m2;
                            mMkv72 = mMkv73;
                            g8CglL9 = this;
                            PoseTrack_SOH0xex.whjgU(clntcv2m2.uAph957O(), null, XcKdE5p6S.YjE2wtb2, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS8, 24960, 0, 262122);
                            a9wpCYS4 = a9wpCYS8;
                            z2 = false;
                        } else {
                            clntcv2m3 = clntcv2m2;
                            g8CglL9 = this;
                            mMkv72 = mMkv73;
                            z2 = false;
                            a9wpCYS4.rinpGNjq6(-558366387);
                        }
                        a9wpCYS4.VqSO4Lt(z2);
                        Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx13, 4.0f));
                        FwjSc fwjSc5 = mMkv72.f6rOkeW;
                        bcOBOeMNL bcoboemnl4 = bcoboemnl;
                        ss1 ss1Var3 = FIgRr.f6rOkeW;
                        if (fwjSc5 == null || !arrayList.isEmpty()) {
                            bcoboemnl2 = bcoboemnl4;
                            ss1Var2 = ss1Var3;
                            a9wpCYS4.rinpGNjq6(-547950821);
                            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS4;
                            PoseTrack_SOH0xex.whjgU(clntcv2m3.xLGVs(), null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS9, 24960, 48, 260074);
                            a9wpCYS2 = a9wpCYS9;
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS4.rinpGNjq6(-549591248);
                            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                            int hashCode4 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                            SLvc5Mh yzolvGg5 = a9wpCYS4.yzolvGg();
                            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux);
                            a9wpCYS4.WfEYtijf();
                            if (a9wpCYS4.w1oFEcp8) {
                                a9wpCYS4.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS4.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi, ul9uLJUM);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, yzolvGg5);
                            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, b4nhmkOZi3);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, hnbcH4);
                            String Dvw0y = ((Boolean) bcoboemnl4.getValue()).booleanValue() ? clntcv2m3.Dvw0y() : clntcv2m3.gz82Bwwv();
                            long j5 = XcKdE5p6S.LjzdkTaiR;
                            long j6 = XcKdE5p6S.kYyJL6z;
                            boolean z6 = !((Boolean) bcoboemnl4.getValue()).booleanValue();
                            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                            umLoksz umloksz2 = umloksz;
                            boolean ADIKda2 = a9wpCYS4.ADIKda(umloksz2);
                            Context context2 = context;
                            boolean ADIKda3 = ADIKda2 | a9wpCYS4.ADIKda(context2);
                            byte[] bArr2 = bArr;
                            String str4 = Dvw0y;
                            clnTCv2M clntcv2m5 = clntcv2m3;
                            boolean ADIKda4 = ADIKda3 | a9wpCYS4.ADIKda(bArr2) | a9wpCYS4.ADIKda(clntcv2m5);
                            dLG4I dlg4i2 = dlg4i;
                            boolean HFMOOd6dn = ADIKda4 | a9wpCYS4.HFMOOd6dn(dlg4i2);
                            Object NypfFTf4 = a9wpCYS4.NypfFTf();
                            if (HFMOOd6dn || NypfFTf4 == ss1Var3) {
                                bcoboemnl3 = bcoboemnl4;
                                NypfFTf4 = new LMY0lHDq(umloksz2, bcoboemnl3, dlg4i2, context2, bArr2, clntcv2m5, 10);
                                a9wpCYS4.IlzY9q(NypfFTf4);
                            } else {
                                bcoboemnl3 = bcoboemnl4;
                            }
                            bcOBOeMNL bcoboemnl5 = bcoboemnl3;
                            PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS4;
                            ss1Var2 = ss1Var3;
                            clntcv2m3 = clntcv2m5;
                            bcoboemnl2 = bcoboemnl5;
                            EffectDef_dw.QVd7WzeM((OeH2scV0n) NypfFTf4, UgSSdblux2, str4, null, j5, j6, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, false, z6, TimelineKeyframeEngine.ezDzCv6, a9wpCYS10, 221232, 0, 12232);
                            a9wpCYS2 = a9wpCYS10;
                            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                                a9wpCYS2.rinpGNjq6(-1064361319);
                                PoseTrack_pRyIHDHp.f6rOkeW(MediaCodec_X5PRUel.qLct9R1Ik(BJ6if9D7.f6rOkeW.f6rOkeW(K1RHrz.wZgCypW(ag92vGOx13, 20.0f), DepthMeshTextureRenderer.K9OlLG), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.nccOKIk2y, 2.0f, 0L, 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 432, 56);
                                a9wpCYS2 = a9wpCYS2;
                                z3 = false;
                            } else {
                                z3 = false;
                                a9wpCYS2.rinpGNjq6(-1074430894);
                            }
                            a9wpCYS2.VqSO4Lt(z3);
                            a9wpCYS2.VqSO4Lt(true);
                            a9wpCYS2.VqSO4Lt(z3);
                        }
                        boolean z7 = !((Boolean) bcoboemnl2.getValue()).booleanValue();
                        HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(DepthMeshTextureRenderer.kYyJL6z);
                        OeH2scV0n oeH2scV0n4 = oeH2scV0n3;
                        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(oeH2scV0n4);
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf5 == ss1Var2) {
                            NypfFTf5 = new CUr4r(23, oeH2scV0n4, bcoboemnl2);
                            a9wpCYS2.IlzY9q(NypfFTf5);
                        }
                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf5, horizontalAlignElement, z7, null, null, null, EffectDef_ahYTF0COw.ABtCvv(308841554, new PoseTrack_X6DnFSA29(8, clntcv2m3), a9wpCYS2), a9wpCYS2, 805306368, 504);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 1572864, 7098);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_o4Evb(mMkv7, bArr, str, oeH2scV0n, dlg4i, i);
        }
    }

    public static boolean BeCsUfuE() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static final void CaRhJh1(cpHdmv cphdmv, JA4Hu jA4Hu, TYxuuP tYxuuP, VgWOo3NpF vgWOo3NpF, fcjID4v fcjid4v) {
        MediaCodec_y40 y40Var = jA4Hu.ul9uLJUM;
        Net9bky9 net9bky9 = jA4Hu.v1apS;
        Net9bky9 net9bky92 = jA4Hu.LjzdkTaiR;
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        XtY40Oh6S xtY40Oh6S = new XtY40Oh6S(7, y40Var, net9bky9, eyVXRY);
        vA1EI7 va1ei7 = cphdmv.f6rOkeW;
        va1ei7.l844Z(tYxuuP, vgWOo3NpF, xtY40Oh6S, net9bky92);
        IgWn7pu igWn7pu = new IgWn7pu(cphdmv, va1ei7);
        cphdmv.whjgU.set(igWn7pu);
        eyVXRY.ADIKda = igWn7pu;
        jA4Hu.l844Z = igWn7pu;
        w1oFEcp8(jA4Hu, tYxuuP, fcjid4v);
    }

    public static float[] DeqBrqJkz(x2H0KUDb1 x2h0kudb1, H2ruV h2ruV) {
        h2ruV.getClass();
        return Timeline_xc1.u7AVZt5(x2h0kudb1, qLct9R1Ik, h2ruV, new w3fDSVV(30));
    }

    public static final void ETXmI(FfwSpBk ffwSpBk, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Zmx3Uz2p ETXmI2;
        a9wpCYS.tGbU5au(-1436003720);
        int i2 = (a9wpCYS.ADIKda(ffwSpBk) ? 4 : 2) | i;
        int i3 = 1;
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            JA4Hu jA4Hu = ffwSpBk.ul9uLJUM;
            if (jA4Hu == null || !((Boolean) jA4Hu.wZgCypW.getValue()).booleanValue() || (ETXmI2 = ffwSpBk.ETXmI()) == null || ETXmI2.AAWjF6fH.length() <= 0) {
                a9wpCYS.rinpGNjq6(-2111021718);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-2112330600);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(ffwSpBk);
                Object NypfFTf = a9wpCYS.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (HFMOOd6dn || NypfFTf == ss1Var) {
                    NypfFTf = new pJNSXI(ffwSpBk);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                FHdArsFQ3 fHdArsFQ3 = (FHdArsFQ3) NypfFTf;
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                fcjID4v fcjid4v = ffwSpBk.whjgU;
                long j = ffwSpBk.yzolvGg().whjgU;
                int i5 = daAp3zg.ezDzCv6;
                int rGxYDgGQl2 = fcjid4v.rGxYDgGQl((int) (j >> 32));
                JA4Hu jA4Hu2 = ffwSpBk.ul9uLJUM;
                Op8KtroR ul9uLJUM = jA4Hu2 != null ? jA4Hu2.ul9uLJUM() : null;
                ul9uLJUM.getClass();
                QM13DLl5f qM13DLl5f = ul9uLJUM.f6rOkeW;
                G47j96X ezDzCv6 = qM13DLl5f.ezDzCv6(EffectDef_p54LN8d.Nz1TwXGk(rGxYDgGQl2, 0, qM13DLl5f.f6rOkeW.f6rOkeW.AAWjF6fH.length()));
                long floatToRawIntBits = (Float.floatToRawIntBits((rIs4oPKOG.JYycKj(2.0f) / 2.0f) + ezDzCv6.f6rOkeW) << 32) | (Float.floatToRawIntBits(ezDzCv6.ul9uLJUM) & 4294967295L);
                boolean UgSSdblux = a9wpCYS.UgSSdblux(floatToRawIntBits);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (UgSSdblux || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new hyOGt0HN(floatToRawIntBits);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                XDTT9UA2s xDTT9UA2s = (XDTT9UA2s) NypfFTf2;
                boolean ADIKda2 = a9wpCYS.ADIKda(fHdArsFQ3) | a9wpCYS.ADIKda(ffwSpBk);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (ADIKda2 || NypfFTf3 == ss1Var) {
                    NypfFTf3 = new PoseTrack_GHWJe(fHdArsFQ3, i4, ffwSpBk);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                xxxBs8 f6rOkeW = PoseTrack_xSvDYbMr.f6rOkeW(Ag92vGOx1.f6rOkeW, fHdArsFQ3, (PointerInputEventHandler) NypfFTf3);
                boolean UgSSdblux2 = a9wpCYS.UgSSdblux(floatToRawIntBits);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (UgSSdblux2 || NypfFTf4 == ss1Var) {
                    NypfFTf4 = new APYNkonMU(floatToRawIntBits, i3);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                PoseTrack_gPRJM.f6rOkeW(xDTT9UA2s, PoseTrack_JJERC.f6rOkeW(f6rOkeW, false, (dLG4I) NypfFTf4), 0L, a9wpCYS, 0);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_CemLrv(ffwSpBk, i, 3);
        }
    }

    public static final void HFMOOd6dn(xxxBs8 xxxbs8, FfwSpBk ffwSpBk, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(2036174316);
        int i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i | (a9wpCYS.ADIKda(ffwSpBk) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, true);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            EffectDef_a21.l844Z(ffwSpBk, i5TUgJER, a9wpCYS, (i2 >> 3) & Token.VAR);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_HJB2i4(xxxbs8, ffwSpBk, i5TUgJER, i, 3);
        }
    }

    public static boolean HyZdy(VlqFMIt vlqFMIt) {
        if (!vlqFMIt.whjgU() && !vlqFMIt.ezDzCv6()) {
            return false;
        }
        if (!vlqFMIt.whjgU() || !vlqFMIt.ezDzCv6()) {
            return true;
        }
        float f = vlqFMIt.ezDzCv6;
        float f2 = vlqFMIt.UgSSdblux;
        float f3 = vlqFMIt.ul9uLJUM;
        float f4 = vlqFMIt.l844Z;
        return (f3 * f2) + (f * f4) < TimelineKeyframeEngine.ezDzCv6 && Math.abs((f * f2) - (f3 * f4)) <= ((float) Math.sqrt((double) v9PYFr2V.efpUr(f2, f2, f4 * f4, (f3 * f3) + (f * f)))) * 0.02f;
    }

    public static DataModel_yluye IexGxNR(List list, izwHodxG izwhodxg) {
        list.getClass();
        int i = izwhodxg.f6rOkeW;
        TIe1hOChq tIe1hOChq = (TIe1hOChq) list.get(i);
        List list2 = tIe1hOChq.f6rOkeW;
        int i2 = izwhodxg.whjgU;
        int i3 = i2 + 1;
        int size = i3 % list2.size();
        List list3 = tIe1hOChq.f6rOkeW;
        VlqFMIt vlqFMIt = (VlqFMIt) list3.get(i2);
        VlqFMIt vlqFMIt2 = (VlqFMIt) list3.get(i3 % list3.size());
        float f = vlqFMIt.f6rOkeW;
        float f2 = vlqFMIt.whjgU;
        float f3 = vlqFMIt.l844Z + f;
        float f4 = f2 + vlqFMIt.UgSSdblux;
        float f5 = vlqFMIt2.f6rOkeW;
        float f6 = vlqFMIt2.ezDzCv6 + f5;
        float UI_f7 = vlqFMIt2.whjgU;
        SEssj sEssj = new SEssj(f, f2, f3, f4, f6, vlqFMIt2.ul9uLJUM + UI_f7, f5, UI_f7);
        ArrayList arrayList = new ArrayList(list2);
        if (sEssj.ezDzCv6()) {
            arrayList.add(i3, new VlqFMIt(izwhodxg.l844Z, izwhodxg.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK));
        } else {
            DataModel_yluye l844Z = sEssj.l844Z(EffectDef_p54LN8d.j8bBm6Bc(izwhodxg.ezDzCv6, 0.001f, 0.999f));
            SEssj sEssj2 = (SEssj) l844Z.ADIKda;
            SEssj sEssj3 = (SEssj) l844Z.AAWjF6fH;
            arrayList.set(i2, VlqFMIt.f6rOkeW((VlqFMIt) list2.get(i2), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, sEssj2.ezDzCv6 - sEssj2.f6rOkeW, sEssj2.ul9uLJUM - sEssj2.whjgU, null, 79));
            arrayList.set(size, VlqFMIt.f6rOkeW((VlqFMIt) list2.get(size), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, sEssj3.l844Z - sEssj3.HFMOOd6dn, sEssj3.UgSSdblux - sEssj3.pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.IMPORT));
            float f8 = sEssj2.HFMOOd6dn;
            float Ads_f9 = sEssj2.pCMOplmOO;
            arrayList.add(i3, new VlqFMIt(f8, Ads_f9, sEssj2.l844Z - f8, sEssj2.UgSSdblux - Ads_f9, sEssj3.ezDzCv6 - sEssj3.f6rOkeW, sEssj3.ul9uLJUM - sEssj3.whjgU, 64));
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq2 = (TIe1hOChq) obj;
            if (i4 == i) {
                tIe1hOChq2 = TIe1hOChq.f6rOkeW(tIe1hOChq2, arrayList, false, 2);
            }
            arrayList2.add(tIe1hOChq2);
            i4 = i5;
        }
        return new DataModel_yluye(arrayList2, new xDn4fNikm(i, i3));
    }

    public static String JDp16() {
        BufferedReader bufferedReader;
        String processName;
        if (efpUr == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                efpUr = processName;
            } else {
                int i = wG8XtF;
                if (i == 0) {
                    i = Process.myPid();
                    wG8XtF = i;
                }
                String str = null;
                str = null;
                str = null;
                BufferedReader bufferedReader2 = null;
                if (i > 0) {
                    try {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 14);
                        sb.append("/proc/");
                        sb.append(i);
                        sb.append("/cmdline");
                        String sb2 = sb.toString();
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(sb2));
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String readLine = bufferedReader.readLine();
                        GLRender_Nah0nt.rj2oTU(readLine);
                        str = readLine.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        EffectDef_vg0.v1apS(bufferedReader2);
                        throw th;
                    }
                    EffectDef_vg0.v1apS(bufferedReader);
                }
                efpUr = str;
            }
        }
        return efpUr;
    }

    public static ArrayList JYycKj(x2H0KUDb1 x2h0kudb1, float[] fArr) {
        x2h0kudb1.getClass();
        fArr.getClass();
        ArrayList f6rOkeW = x2h0kudb1.f6rOkeW();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(f6rOkeW, 10));
        int size = f6rOkeW.size();
        int i = 0;
        while (i < size) {
            Object obj = f6rOkeW.get(i);
            i++;
            H2ruV h2ruV = (H2ruV) obj;
            h2ruV.getClass();
            float[] fArr2 = new float[4];
            for (int i2 = 0; i2 < 4; i2++) {
                fArr2[i2] = (fArr[i2 + 8] * h2ruV.ezDzCv6) + (fArr[i2 + 4] * h2ruV.whjgU) + (fArr[i2] * h2ruV.f6rOkeW) + fArr[i2 + 12];
            }
            arrayList.add(new H2ruV(fArr2[0], fArr2[1], fArr2[2]));
        }
        return arrayList;
    }

    public static String Je7HgT(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return j8bBm6Bc(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static final void K9OlLG(WorkDatabase workDatabase, NUGcc17J nUGcc17J, Wb0Ld2SK wb0Ld2SK) {
        int i;
        workDatabase.getClass();
        nUGcc17J.getClass();
        wb0Ld2SK.getClass();
        ArrayList EdgpIq = oq9Xze3p.EdgpIq(wb0Ld2SK);
        int i2 = 0;
        while (!EdgpIq.isEmpty()) {
            List list = ((Wb0Ld2SK) kD6XDyk.WfEYtijf(EdgpIq)).whjgU;
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((RHzaV3u) it.next()).whjgU.AAWjF6fH.pCMOplmOO.isEmpty() && (i = i + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        WorkMgr_xPpWBp rGxYDgGQl2 = workDatabase.rGxYDgGQl();
        rGxYDgGQl2.getClass();
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rGxYDgGQl2.f6rOkeW;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg2 = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            int i3 = yzolvGg2.moveToFirst() ? yzolvGg2.getInt(0) : 0;
            yzolvGg2.close();
            ezDzCv6.ul9uLJUM();
            int i4 = nUGcc17J.pCMOplmOO;
            if (i3 + i2 <= i4) {
                return;
            }
            Analytics_hLre3N.wZgCypW(lwH0w.QVd7WzeM(".\nTo address this issue you can: \n1. enqueue less workers or batch some Ads_of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so Ads_no updates to content uris are missed.", i2, lwH0w.qLct9R1Ik("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", i4, ";\ncurrent enqueue operation count: ", i3)));
        } catch (Throwable th) {
            yzolvGg2.close();
            ezDzCv6.ul9uLJUM();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataModel_yluye LjzdkTaiR(ArrayList arrayList, DataModel_yluye yluyeVar) {
        float f;
        Float KGq6Kc274;
        float floatValue;
        float f2;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(Float.valueOf(-((H2ruV) obj).ezDzCv6));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (Math.abs(((Number) obj2).floatValue()) <= Float.MAX_VALUE) {
                arrayList3.add(obj2);
            }
        }
        Float ofb4fG = BVWVeKmIb.ofb4fG(arrayList3);
        if (ofb4fG == null) {
            ofb4fG = yluyeVar != null ? (Float) yluyeVar.ADIKda : null;
            if (ofb4fG == null) {
                f = 1.0f;
                KGq6Kc274 = BVWVeKmIb.KGq6Kc274(arrayList3);
                if (KGq6Kc274 == null) {
                    floatValue = KGq6Kc274.floatValue();
                } else {
                    Float f3 = yluyeVar != null ? (Float) yluyeVar.AAWjF6fH : null;
                    floatValue = f3 != null ? f3.floatValue() : 2.0f;
                }
                if (yluyeVar != null) {
                    Object obj3 = yluyeVar.AAWjF6fH;
                    Number number = (Number) yluyeVar.ADIKda;
                    Number number2 = (Number) obj3;
                    f = EffectDef_p54LN8d.j8bBm6Bc(f, number.floatValue(), number2.floatValue());
                    floatValue = EffectDef_p54LN8d.j8bBm6Bc(floatValue, number.floatValue(), number2.floatValue());
                }
                f2 = 1.0f + f;
                if (floatValue < f2) {
                    floatValue = f2;
                }
                return new DataModel_yluye(Float.valueOf(f), Float.valueOf(floatValue));
            }
        }
        f = ofb4fG.floatValue();
        KGq6Kc274 = BVWVeKmIb.KGq6Kc274(arrayList3);
        if (KGq6Kc274 == null) {
        }
        if (yluyeVar != null) {
        }
        f2 = 1.0f + f;
        if (floatValue < f2) {
        }
        return new DataModel_yluye(Float.valueOf(f), Float.valueOf(floatValue));
    }

    public static synchronized long LyrUgTu(Context context) {
        long j;
        synchronized (EffectDef_wUzRf.class) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j = memoryInfo.totalMem;
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0448, code lost:
    
        r22 = UI_r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList M2b6zB(ArrayList arrayList, OeH2scV0n oeH2scV0n) {
        int i;
        Object obj;
        int i2;
        double d;
        int i3;
        String str;
        int i4;
        oeH2scV0n.getClass();
        int size = arrayList.size();
        String str2 = "Failed requirement.";
        if (3 > size || size >= 4097 || BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)).size() != arrayList.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int i5 = 0;
        H2ruV h2ruV = (H2ruV) arrayList.get(0);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int i6 = 0;
        for (int size2 = arrayList.size(); i6 < size2; size2 = size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            H2ruV h2ruV2 = (H2ruV) obj2;
            int i7 = i5;
            double[] dArr = new double[3];
            dArr[i7] = h2ruV2.f6rOkeW - h2ruV.f6rOkeW;
            dArr[1] = h2ruV2.whjgU - h2ruV.whjgU;
            dArr[2] = h2ruV2.ezDzCv6 - h2ruV.ezDzCv6;
            arrayList2.add(dArr);
            i5 = i7;
        }
        int Ads_i8 = i5;
        int UI_i9 = 1;
        int size3 = arrayList2.size();
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i10 = Ads_i8;
        while (i10 < size3) {
            double[] dArr2 = (double[]) arrayList2.get(i10);
            i10++;
            double[] dArr3 = (double[]) arrayList2.get(i10 % arrayList2.size());
            double d5 = dArr2[1];
            double d6 = dArr3[2];
            double d7 = dArr2[2];
            double d8 = dArr3[1];
            d2 = x81uH1X.nccOKIk2y(d7, d8, d5 * d6, d2);
            double Ads_d9 = dArr3[Ads_i8];
            double Graphics_d10 = dArr2[Ads_i8];
            d3 = x81uH1X.nccOKIk2y(Graphics_d10, d6, d7 * Ads_d9, d3);
            d4 = x81uH1X.nccOKIk2y(d5, Ads_d9, Graphics_d10 * d8, d4);
        }
        double sqrt = Math.sqrt((d4 * d4) + (d3 * d3) + (d2 * d2));
        if (Math.abs(sqrt) > Double.MAX_VALUE || sqrt <= 0.0d) {
            Analytics_hLre3N.wZgCypW("Degenerate OBJ polygon");
            return null;
        }
        float f = (float) (d2 / sqrt);
        float f2 = (float) (d3 / sqrt);
        float f3 = (float) (d4 / sqrt);
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        double ezDzCv6 = EffectDef_IbZHUkiv.EdgpIq(arrayList).ezDzCv6();
        double max = Math.max(ezDzCv6 * ezDzCv6 * 1.0E-10d, 1.0E-16d);
        if (arrayList.size() > 3) {
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            H2ruV h2ruV3 = (H2ruV) it.next();
            float max2 = Math.max(Math.abs(h2ruV3.f6rOkeW), Math.max(Math.abs(h2ruV3.whjgU), Math.abs(h2ruV3.ezDzCv6)));
            while (it.hasNext()) {
                H2ruV h2ruV4 = (H2ruV) it.next();
                max2 = Math.max(max2, Math.max(Math.abs(h2ruV4.f6rOkeW), Math.max(Math.abs(h2ruV4.whjgU), Math.abs(h2ruV4.ezDzCv6))));
                sqrt = sqrt;
            }
            double UI_d11 = sqrt;
            double max3 = Math.max(ezDzCv6 * 1.0E-5d, Math.max(max2 * 1.0E-6d, 1.0E-7d));
            int size4 = arrayList2.size();
            int i11 = Ads_i8;
            while (i11 < size4) {
                Object obj3 = arrayList2.get(i11);
                i11++;
                double[] dArr4 = (double[]) obj3;
                if (Math.abs((dArr4[2] * d4) + ((dArr4[1] * d3) + (dArr4[Ads_i8] * d2))) / UI_d11 > max3) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
            }
        }
        int i12 = (Math.abs(f) < Math.abs(f2) || Math.abs(f) < Math.abs(f3)) ? Math.abs(f2) >= Math.abs(f3) ? 1 : 2 : Ads_i8;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size5 = arrayList.size();
        int i13 = Ads_i8;
        while (i13 < size5) {
            Object obj4 = arrayList.get(i13);
            i13++;
            H2ruV h2ruV5 = (H2ruV) obj4;
            arrayList3.add(i12 != 0 ? i12 != UI_i9 ? new BNXgTNQDH(h2ruV5.f6rOkeW, h2ruV5.whjgU) : new BNXgTNQDH(h2ruV5.f6rOkeW, h2ruV5.ezDzCv6) : new BNXgTNQDH(h2ruV5.whjgU, h2ruV5.ezDzCv6));
            UI_i9 = 1;
        }
        int size6 = arrayList3.size();
        int i14 = Ads_i8;
        while (i14 < size6) {
            int i15 = i14 + 1;
            int size7 = arrayList3.size();
            int i16 = i15;
            while (i16 < size7) {
                if (i16 % 256 == 0) {
                    oeH2scV0n.f6rOkeW();
                }
                int size8 = i15 % arrayList3.size();
                int i17 = i16 + 1;
                int size9 = i17 % arrayList3.size();
                if (i14 == size9 || size8 == i16) {
                    i3 = size6;
                    str = str2;
                    i4 = i15;
                } else {
                    double WfEYtijf = WfEYtijf((BNXgTNQDH) arrayList3.get(i14), (BNXgTNQDH) arrayList3.get(size8), (BNXgTNQDH) arrayList3.get(i16));
                    i3 = size6;
                    double WfEYtijf2 = WfEYtijf((BNXgTNQDH) arrayList3.get(i14), (BNXgTNQDH) arrayList3.get(size8), (BNXgTNQDH) arrayList3.get(size9));
                    str = str2;
                    i4 = i15;
                    double WfEYtijf3 = WfEYtijf((BNXgTNQDH) arrayList3.get(i16), (BNXgTNQDH) arrayList3.get(size9), (BNXgTNQDH) arrayList3.get(i14));
                    double WfEYtijf4 = WfEYtijf((BNXgTNQDH) arrayList3.get(i16), (BNXgTNQDH) arrayList3.get(size9), (BNXgTNQDH) arrayList3.get(size8));
                    if ((WfEYtijf * WfEYtijf2 < 0.0d && WfEYtijf4 * WfEYtijf3 < 0.0d) || nATouEU(max, (BNXgTNQDH) arrayList3.get(i14), (BNXgTNQDH) arrayList3.get(size8), (BNXgTNQDH) arrayList3.get(i16)) || nATouEU(max, (BNXgTNQDH) arrayList3.get(i14), (BNXgTNQDH) arrayList3.get(size8), (BNXgTNQDH) arrayList3.get(size9)) || nATouEU(max, (BNXgTNQDH) arrayList3.get(i16), (BNXgTNQDH) arrayList3.get(size9), (BNXgTNQDH) arrayList3.get(i14)) || nATouEU(max, (BNXgTNQDH) arrayList3.get(i16), (BNXgTNQDH) arrayList3.get(size9), (BNXgTNQDH) arrayList3.get(size8))) {
                        Analytics_hLre3N.wZgCypW("Self-intersecting OBJ polygon");
                        return null;
                    }
                }
                size6 = i3;
                i16 = i17;
                str2 = str;
                i15 = i4;
            }
            i14 = i15;
        }
        String str3 = str2;
        Iterator it2 = oq9Xze3p.udFZ2CUi(arrayList3).iterator();
        double d12 = 0.0d;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it2;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            int i18 = nextInt + 1;
            d12 = x81uH1X.nccOKIk2y(((BNXgTNQDH) arrayList3.get(i18 % arrayList3.size())).f6rOkeW, ((BNXgTNQDH) arrayList3.get(nextInt)).whjgU, ((BNXgTNQDH) arrayList3.get(nextInt)).f6rOkeW * ((BNXgTNQDH) arrayList3.get(i18 % arrayList3.size())).whjgU, d12);
        }
        if (Math.abs(d12) <= max) {
            Analytics_hLre3N.wZgCypW(str3);
            return null;
        }
        int i19 = d12 > 0.0d ? 1 : -1;
        List mEMVIKn1G = BVWVeKmIb.mEMVIKn1G(oq9Xze3p.udFZ2CUi(arrayList3));
        ArrayList arrayList4 = new ArrayList();
        while (true) {
            ArrayList arrayList5 = (ArrayList) mEMVIKn1G;
            if (arrayList5.size() <= 3) {
                kD6XDyk.rinpGNjq6(mEMVIKn1G, arrayList4);
                return arrayList4;
            }
            oeH2scV0n.f6rOkeW();
            Iterator it3 = oq9Xze3p.udFZ2CUi(mEMVIKn1G).iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                if (!vga4y9fVar2.QVd7WzeM) {
                    i = i19;
                    obj = null;
                    break;
                }
                obj = vga4y9fVar2.next();
                int intValue = ((Number) obj).intValue();
                int intValue2 = ((Number) arrayList5.get(((arrayList5.size() + intValue) - 1) % arrayList5.size())).intValue();
                int intValue3 = ((Number) arrayList5.get(intValue)).intValue();
                int intValue4 = ((Number) arrayList5.get((intValue + 1) % arrayList5.size())).intValue();
                Iterator it4 = it3;
                double d13 = i19;
                if (WfEYtijf((BNXgTNQDH) arrayList3.get(intValue2), (BNXgTNQDH) arrayList3.get(intValue3), (BNXgTNQDH) arrayList3.get(intValue4)) * d13 > max) {
                    if (!arrayList5.isEmpty()) {
                        int size10 = arrayList5.size();
                        int i20 = Ads_i8;
                        while (i20 < size10) {
                            Object obj5 = arrayList5.get(i20);
                            i20++;
                            int intValue5 = ((Number) obj5).intValue();
                            if (intValue5 != intValue2 && intValue5 != intValue3 && intValue5 != intValue4) {
                                d = d13;
                                i2 = i19;
                                double d14 = -max;
                                if (WfEYtijf((BNXgTNQDH) arrayList3.get(intValue2), (BNXgTNQDH) arrayList3.get(intValue3), (BNXgTNQDH) arrayList3.get(intValue5)) * d >= d14 && WfEYtijf((BNXgTNQDH) arrayList3.get(intValue3), (BNXgTNQDH) arrayList3.get(intValue4), (BNXgTNQDH) arrayList3.get(intValue5)) * d >= d14 && WfEYtijf((BNXgTNQDH) arrayList3.get(intValue4), (BNXgTNQDH) arrayList3.get(intValue2), (BNXgTNQDH) arrayList3.get(intValue5)) * d >= d14) {
                                    break;
                                }
                            } else {
                                d = d13;
                                i2 = i19;
                            }
                            d13 = d;
                            i19 = i2;
                        }
                        break;
                    }
                    break;
                }
                i2 = i19;
                it3 = it4;
                i19 = i2;
            }
            Integer num = (Integer) obj;
            if (num == null) {
                Analytics_xd5R7wH.UgSSdblux("Invalid OBJ polygon");
                return null;
            }
            int intValue6 = num.intValue();
            arrayList4.add(arrayList5.get(((arrayList5.size() + intValue6) - 1) % arrayList5.size()));
            arrayList4.add(arrayList5.get(intValue6));
            arrayList4.add(arrayList5.get((intValue6 + 1) % arrayList5.size()));
            arrayList5.remove(intValue6);
            i19 = i;
        }
    }

    public static final int Nz1TwXGk(iCy4id icy4id, Object obj, int i) {
        int i2 = icy4id.QVd7WzeM;
        if (i2 == 0) {
            return -1;
        }
        try {
            int QVd7WzeM2 = EffectDef_AzTh91e.QVd7WzeM(icy4id.ADIKda, i2, i);
            if (QVd7WzeM2 < 0 || EffectDef_kpF3wsvz.efpUr(obj, icy4id.AAWjF6fH[QVd7WzeM2])) {
                return QVd7WzeM2;
            }
            int i3 = QVd7WzeM2 + 1;
            while (i3 < i2 && icy4id.ADIKda[i3] == i) {
                if (EffectDef_kpF3wsvz.efpUr(obj, icy4id.AAWjF6fH[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = QVd7WzeM2 - 1; i4 >= 0 && icy4id.ADIKda[i4] == i; i4--) {
                if (EffectDef_kpF3wsvz.efpUr(obj, icy4id.AAWjF6fH[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            Analytics_xd5R7wH.HFMOOd6dn();
            return 0;
        }
    }

    public static ArrayList O6GpiiET(xKk1A xkk1a) {
        float f = xkk1a.ezDzCv6;
        float f2 = xkk1a.whjgU;
        float f3 = -f;
        float[] fArr = {f3, f2, f3, f, f2, f3, f3, f2, f, f, f2, f};
        yLL1s yll1s = new yLL1s(0, 3, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            int nextInt = vga4y9fVar.nextInt() * 3;
            arrayList.add(new H2ruV(fArr[nextInt], fArr[nextInt + 1], fArr[nextInt + 2]));
        }
    }

    public static float OR3ZV9Ue(hykPaUvU hykpauvu, String str, l7wYZH l7wyzh, VYOb3qYYf vYOb3qYYf, long j) {
        str.getClass();
        vYOb3qYYf.getClass();
        String str2 = l7wyzh.f6rOkeW;
        str2.getClass();
        List UgSSdblux = hykpauvu.UgSSdblux(str, H6OWkXZ5h.rj2oTU("mask:", str2, ":", vYOb3qYYf.getId()));
        Float f = (Float) l7wyzh.HFMOOd6dn.get(vYOb3qYYf.getId());
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, j, EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : vYOb3qYYf.f6rOkeW(), vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6())), vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6());
    }

    public static final void QVd7WzeM(String str, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_I5TUgJER i5TUgJER2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1892211546);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.HyZdy, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.yzolvGg, kw71SC.whjgU(12.0f)), TimelineKeyframeEngine.ezDzCv6, 4.0f, 1);
            Ads_b = 0;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            i5TUgJER2 = i5TUgJER;
            i5TUgJER2.invoke(a9wpCYS2, 6);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i5TUgJER2 = i5TUgJER;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new ROqyy5t(str, i5TUgJER2, i, Ads_b);
        }
    }

    public static ArrayList QsFrG(long j, long j2, int i, boolean Ads_z) {
        if (i < 1) {
            i = 1;
        }
        long min = Math.min(j, j2);
        if (min < 0) {
            min = 0;
        }
        long j3 = i;
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((min * j3) / 1000.0d);
        long RJNeFuOXC2 = ModelVideoImportPipeline.RJNeFuOXC(((Math.max(j, j2) >= 0 ? r9 : 0L) * j3) / 1000.0d);
        if (Ads_z) {
            RJNeFuOXC2--;
        }
        if (RJNeFuOXC2 < RJNeFuOXC) {
            RJNeFuOXC2 = RJNeFuOXC;
        }
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Long.valueOf(RJNeFuOXC), Long.valueOf((((RJNeFuOXC2 - RJNeFuOXC) + 1) / 2) + RJNeFuOXC), Long.valueOf(RJNeFuOXC2));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
        Iterator it = w1oFEcp8.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf((long) Math.floor(((((Number) it.next()).longValue() * 1000.0d) / (i < 1 ? 1 : i)) + 0.5d)));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:0x049b, code lost:
    
        if (r12 > ((r0 != null ? r0.longValue() : 0) + 5000)) goto L241;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0452 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0697 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0719 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0778 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x07b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0857 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x088e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x08f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x091f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0408  */
    /* JADX WARN: Type inference failed for: r0v79, types: [xxxBs8] */
    /* JADX WARN: Type inference failed for: r2v75, types: [xxxBs8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(final TYxuuP tYxuuP, final dLG4I dlg4i, final xxxBs8 xxxbs8, final k9aSAXlAz k9asaxlaz, final sQ1y4Win sq1y4win, final dLG4I dlg4i2, final fz3a4 fz3a4Var, final T6lqm57d t6lqm57d, final boolean Ads_z, final int i, final int i2, final VgWOo3NpF vgWOo3NpF, final XpHwyHLfo xpHwyHLfo, final boolean z2, final GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, final int i3, final int i4) {
        int i5;
        int i6;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i7;
        xPzoRE xpzore;
        sLCBS slcbs;
        Object jA4Hu;
        boolean z3;
        k9aSAXlAz k9asaxlaz2;
        ss1 ss1Var;
        fcjID4v fcjid4v;
        Zmx3Uz2p zmx3Uz2p;
        RIs4oPKOG rIs4oPKOG;
        Cx6aSDZpW cx6aSDZpW;
        RIs4oPKOG rIs4oPKOG2;
        RIs4oPKOG rIs4oPKOG3;
        long j;
        IgWn7pu igWn7pu;
        daAp3zg daap3zg;
        String str;
        Zmx3Uz2p zmx3Uz2p2;
        boolean Ads_z4;
        boolean z5;
        TYxuuP f6rOkeW;
        Object NypfFTf;
        ss1 ss1Var2;
        QBBDZ qbbdz;
        Object NypfFTf2;
        Object NypfFTf3;
        Object NypfFTf4;
        fFCP1 ffcp1;
        Object obj;
        J6Ksu1 j6Ksu1;
        boolean z6;
        int Ads_i8;
        int UI_i9;
        int i10;
        boolean z7;
        boolean ADIKda2;
        Object obj2;
        PoseTrack_A9wpCYS a9wpCYS3;
        int i11;
        fFCP1 ffcp12;
        final JA4Hu jA4Hu2;
        UI_aDP1pn6EH adp1pn6eh;
        DhbmbeV dhbmbeV;
        int i12;
        int i13;
        ss1 ss1Var3;
        final fcjID4v fcjid4v2;
        final VgWOo3NpF vgWOo3NpF2;
        final cpHdmv cphdmv;
        fz3a4 fz3a4Var2;
        YvXqB7ZX yvXqB7ZX;
        boolean z8;
        umLoksz umloksz;
        TYxuuP tYxuuP2;
        JA4Hu jA4Hu3;
        boolean z9;
        boolean z10;
        Object qenqfz4;
        DhbmbeV dhbmbeV2;
        umLoksz umloksz2;
        xxxBs8 xxxbs82;
        fcjID4v fcjid4v3;
        Ag92vGOx1 ag92vGOx1;
        JA4Hu jA4Hu4;
        bcOBOeMNL bcoboemnl;
        cpHdmv cphdmv2;
        boolean ADIKda3;
        Object NypfFTf5;
        xxxBs8 f6rOkeW2;
        boolean ADIKda4;
        Object NypfFTf6;
        fcjID4v fcjid4v4;
        xxxBs8 xxxbs83;
        DhbmbeV dhbmbeV3;
        int i14;
        boolean ADIKda5;
        Object NypfFTf7;
        boolean ADIKda6;
        Object NypfFTf8;
        int i15;
        int i16;
        NBaEN nBaEN;
        FfwSpBk ffwSpBk;
        JA4Hu jA4Hu5;
        fcjID4v fcjid4v5;
        Ag92vGOx1 ag92vGOx12;
        boolean ADIKda7;
        Object NypfFTf9;
        boolean ADIKda8;
        Object NypfFTf10;
        VgWOo3NpF vgWOo3NpF3;
        boolean z11;
        boolean pCMOplmOO;
        Object NypfFTf11;
        boolean ADIKda9;
        Object NypfFTf12;
        boolean z12;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        a9wpCYS4.tGbU5au(31062401);
        if ((i3 & 6) == 0) {
            i5 = i3 | (a9wpCYS4.HFMOOd6dn(tYxuuP) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= a9wpCYS4.ADIKda(dlg4i) ? 32 : 16;
        }
        int i17 = i3 & 384;
        int i18 = Token.CATCH;
        if (i17 == 0) {
            i5 |= a9wpCYS4.HFMOOd6dn(xxxbs8) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= a9wpCYS4.HFMOOd6dn(k9asaxlaz) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= a9wpCYS4.HFMOOd6dn(sq1y4win) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= a9wpCYS4.ADIKda(dlg4i2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= a9wpCYS4.HFMOOd6dn(fz3a4Var) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= a9wpCYS4.HFMOOd6dn(t6lqm57d) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= a9wpCYS4.pCMOplmOO(Ads_z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= a9wpCYS4.l844Z(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (a9wpCYS4.l844Z(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= a9wpCYS4.HFMOOd6dn(vgWOo3NpF) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            if (a9wpCYS4.HFMOOd6dn(xpHwyHLfo)) {
                i18 = 256;
            }
            i6 |= i18;
        }
        if ((i4 & 3072) == 0) {
            i6 |= a9wpCYS4.pCMOplmOO(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= a9wpCYS4.pCMOplmOO(false) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= a9wpCYS4.ADIKda(gDlMcAC) ? 131072 : 65536;
        }
        int i19 = i6 | 1572864;
        if (a9wpCYS4.EdgpIq(i5 & 1, ((i5 & 306783379) == 306783378 && (599187 & i19) == 599186) ? false : true)) {
            a9wpCYS4.nRQYckxJL();
            if ((i3 & 1) != 0 && !a9wpCYS4.YjE2wtb2()) {
                a9wpCYS4.VIhQS3();
            }
            a9wpCYS4.qLct9R1Ik();
            Object NypfFTf13 = a9wpCYS4.NypfFTf();
            ss1 ss1Var4 = FIgRr.f6rOkeW;
            Object obj3 = NypfFTf13;
            if (NypfFTf13 == ss1Var4) {
                DhbmbeV dhbmbeV4 = new DhbmbeV();
                a9wpCYS4.IlzY9q(dhbmbeV4);
                obj3 = dhbmbeV4;
            }
            DhbmbeV dhbmbeV5 = (DhbmbeV) obj3;
            Object NypfFTf14 = a9wpCYS4.NypfFTf();
            Object obj4 = NypfFTf14;
            if (NypfFTf14 == ss1Var4) {
                UI_fxoN3xx fxon3xx = mJcshr3u.f6rOkeW;
                UI_aDP1pn6EH adp1pn6eh2 = new UI_aDP1pn6EH();
                a9wpCYS4.IlzY9q(adp1pn6eh2);
                obj4 = adp1pn6eh2;
            }
            UI_aDP1pn6EH adp1pn6eh3 = (UI_aDP1pn6EH) obj4;
            Object NypfFTf15 = a9wpCYS4.NypfFTf();
            Object obj5 = NypfFTf15;
            if (NypfFTf15 == ss1Var4) {
                cpHdmv cphdmv3 = new cpHdmv(adp1pn6eh3);
                a9wpCYS4.IlzY9q(cphdmv3);
                obj5 = cphdmv3;
            }
            cpHdmv cphdmv4 = (cpHdmv) obj5;
            RIs4oPKOG rIs4oPKOG4 = (RIs4oPKOG) a9wpCYS4.QVd7WzeM(RyRPy.pCMOplmOO);
            Cx6aSDZpW cx6aSDZpW2 = (Cx6aSDZpW) a9wpCYS4.QVd7WzeM(RyRPy.QVd7WzeM);
            long j2 = ((R9hGpsRM) a9wpCYS4.QVd7WzeM(pThg53.f6rOkeW)).whjgU;
            fFCP1 ffcp13 = (fFCP1) a9wpCYS4.QVd7WzeM(RyRPy.ADIKda);
            NBaEN nBaEN2 = (NBaEN) a9wpCYS4.QVd7WzeM(RyRPy.rGxYDgGQl);
            U9XepNgT u9XepNgT = (U9XepNgT) a9wpCYS4.QVd7WzeM(RyRPy.K9OlLG);
            m2OfPOg7 m2ofpog7 = m2OfPOg7.ADIKda;
            m2OfPOg7 m2ofpog72 = (i == 1 && !Ads_z && vgWOo3NpF.f6rOkeW) ? m2OfPOg7.AAWjF6fH : m2ofpog7;
            a9wpCYS4.rinpGNjq6(-213743954);
            Object[] objArr = {m2ofpog72};
            WorkMgr_kKz4q kkz4q = xPzoRE.HFMOOd6dn;
            boolean l844Z = a9wpCYS4.l844Z(m2ofpog72.ordinal());
            Object NypfFTf16 = a9wpCYS4.NypfFTf();
            int i20 = 8;
            Object obj6 = NypfFTf16;
            if (l844Z || NypfFTf16 == ss1Var4) {
                GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(i20, m2ofpog72);
                a9wpCYS4.IlzY9q(bf9bOH);
                obj6 = bf9bOH;
            }
            xPzoRE xpzore2 = (xPzoRE) MediaCodec_L8WylxF6.VqSO4Lt(objArr, kkz4q, (OeH2scV0n) obj6, a9wpCYS4, 0);
            a9wpCYS4.VqSO4Lt(false);
            if (((m2OfPOg7) xpzore2.UgSSdblux.getValue()) != m2ofpog72) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(m2ofpog72 == m2ofpog7 ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int DataModel_i21 = i5 & 14;
            boolean z13 = (DataModel_i21 == 4) | ((i5 & 57344) == 16384);
            Object NypfFTf17 = a9wpCYS4.NypfFTf();
            if (z13 || NypfFTf17 == ss1Var4) {
                sLCBS f6rOkeW3 = Fb8JdNf5.f6rOkeW(sq1y4win, tYxuuP.f6rOkeW);
                daAp3zg daap3zg2 = tYxuuP.ezDzCv6;
                if (daap3zg2 != null) {
                    long j3 = daap3zg2.f6rOkeW;
                    fcjID4v fcjid4v6 = f6rOkeW3.whjgU;
                    int i22 = daAp3zg.ezDzCv6;
                    int rGxYDgGQl2 = fcjid4v6.rGxYDgGQl((int) (j3 >> 32));
                    i7 = DataModel_i21;
                    int rGxYDgGQl3 = fcjid4v6.rGxYDgGQl((int) (j3 & 4294967295L));
                    int min = Math.min(rGxYDgGQl2, rGxYDgGQl3);
                    int max = Math.max(rGxYDgGQl2, rGxYDgGQl3);
                    bRz34 brz34 = new bRz34(f6rOkeW3.f6rOkeW);
                    xpzore = xpzore2;
                    brz34.QVd7WzeM.add(new ooH7E2(new lgwbZ1J(0L, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, YTBtfvRE4.ezDzCv6, (PjpjxCns) null, 61439), min, max, 8));
                    NypfFTf17 = new sLCBS(brz34.l844Z(), fcjid4v6);
                } else {
                    i7 = DataModel_i21;
                    xpzore = xpzore2;
                    NypfFTf17 = f6rOkeW3;
                }
                a9wpCYS4.IlzY9q(NypfFTf17);
            } else {
                i7 = DataModel_i21;
                xpzore = xpzore2;
            }
            sLCBS slcbs2 = (sLCBS) NypfFTf17;
            Zmx3Uz2p zmx3Uz2p3 = slcbs2.f6rOkeW;
            fcjID4v fcjid4v7 = slcbs2.whjgU;
            d1j8kzvbl wG8XtF2 = a9wpCYS4.wG8XtF();
            if (wG8XtF2 == null) {
                Analytics_xd5R7wH.UgSSdblux("Ads_no recompose scope found");
                return;
            }
            wG8XtF2.whjgU |= 1;
            boolean HFMOOd6dn = a9wpCYS4.HFMOOd6dn(u9XepNgT);
            Object NypfFTf18 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn || NypfFTf18 == ss1Var4) {
                slcbs = slcbs2;
                z3 = Ads_z;
                k9asaxlaz2 = k9asaxlaz;
                ss1Var = ss1Var4;
                fcjid4v = fcjid4v7;
                zmx3Uz2p = zmx3Uz2p3;
                rIs4oPKOG = rIs4oPKOG4;
                cx6aSDZpW = cx6aSDZpW2;
                jA4Hu = new JA4Hu(new U8kTzE(zmx3Uz2p3, k9asaxlaz2, z3, rIs4oPKOG4, cx6aSDZpW2, 0), wG8XtF2, u9XepNgT);
                a9wpCYS4.IlzY9q(jA4Hu);
            } else {
                k9asaxlaz2 = k9asaxlaz;
                slcbs = slcbs2;
                fcjid4v = fcjid4v7;
                ss1Var = ss1Var4;
                jA4Hu = NypfFTf18;
                rIs4oPKOG = rIs4oPKOG4;
                cx6aSDZpW = cx6aSDZpW2;
                z3 = Ads_z;
                zmx3Uz2p = zmx3Uz2p3;
            }
            JA4Hu jA4Hu6 = (JA4Hu) jA4Hu;
            Zmx3Uz2p zmx3Uz2p4 = tYxuuP.f6rOkeW;
            RIs4oPKOG rIs4oPKOG5 = rIs4oPKOG;
            long j4 = tYxuuP.whjgU;
            jA4Hu6.O6GpiiET = dlg4i;
            jA4Hu6.nccOKIk2y = j2;
            UiyefJGjq uiyefJGjq = jA4Hu6.qLct9R1Ik;
            uiyefJGjq.whjgU = xpHwyHLfo;
            uiyefJGjq.ezDzCv6 = ffcp13;
            jA4Hu6.AAWjF6fH = zmx3Uz2p4;
            U8kTzE u8kTzE = jA4Hu6.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(u8kTzE.f6rOkeW, zmx3Uz2p) && EffectDef_kpF3wsvz.efpUr(u8kTzE.whjgU, k9asaxlaz2) && u8kTzE.l844Z == z3 && u8kTzE.UgSSdblux == 1 && u8kTzE.ezDzCv6 == Integer.MAX_VALUE && u8kTzE.ul9uLJUM == 1) {
                rIs4oPKOG2 = rIs4oPKOG5;
                if (EffectDef_kpF3wsvz.efpUr(u8kTzE.HFMOOd6dn, rIs4oPKOG2) && EffectDef_kpF3wsvz.efpUr(u8kTzE.ADIKda, iSrlW8ZYG.ADIKda) && u8kTzE.pCMOplmOO == cx6aSDZpW) {
                    rIs4oPKOG3 = rIs4oPKOG2;
                    j = j4;
                    if (jA4Hu6.f6rOkeW != u8kTzE) {
                        jA4Hu6.K9OlLG = true;
                    }
                    jA4Hu6.f6rOkeW = u8kTzE;
                    MediaCodec_y40 y40Var = jA4Hu6.ul9uLJUM;
                    igWn7pu = jA4Hu6.l844Z;
                    y40Var.getClass();
                    daap3zg = tYxuuP.ezDzCv6;
                    boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(daap3zg, ((MediaCodec_CMVPZf8S) y40Var.QVd7WzeM).QVd7WzeM());
                    str = ((TYxuuP) y40Var.AAWjF6fH).f6rOkeW.AAWjF6fH;
                    zmx3Uz2p2 = tYxuuP.f6rOkeW;
                    if (EffectDef_kpF3wsvz.efpUr(str, zmx3Uz2p2.AAWjF6fH)) {
                        y40Var.QVd7WzeM = new MediaCodec_CMVPZf8S(zmx3Uz2p2, j);
                        Ads_z4 = true;
                    } else if (daAp3zg.whjgU(((TYxuuP) y40Var.AAWjF6fH).whjgU, j)) {
                        Ads_z4 = false;
                    } else {
                        ((MediaCodec_CMVPZf8S) y40Var.QVd7WzeM).LyrUgTu(daAp3zg.UgSSdblux(j), daAp3zg.l844Z(j));
                        Ads_z4 = false;
                        z5 = true;
                        if (daap3zg == null) {
                            MediaCodec_CMVPZf8S cMVPZf8S = (MediaCodec_CMVPZf8S) y40Var.QVd7WzeM;
                            cMVPZf8S.ETXmI = -1;
                            cMVPZf8S.yzolvGg = -1;
                        } else {
                            long j5 = daap3zg.f6rOkeW;
                            if (!daAp3zg.ezDzCv6(j5)) {
                                ((MediaCodec_CMVPZf8S) y40Var.QVd7WzeM).yzolvGg(daAp3zg.UgSSdblux(j5), daAp3zg.l844Z(j5));
                            }
                        }
                        if (Ads_z4 && (z5 || efpUr2)) {
                            f6rOkeW = tYxuuP;
                        } else {
                            MediaCodec_CMVPZf8S cMVPZf8S2 = (MediaCodec_CMVPZf8S) y40Var.QVd7WzeM;
                            cMVPZf8S2.ETXmI = -1;
                            cMVPZf8S2.yzolvGg = -1;
                            f6rOkeW = TYxuuP.f6rOkeW(tYxuuP, null, 0L, 3);
                        }
                        TYxuuP tYxuuP3 = (TYxuuP) y40Var.AAWjF6fH;
                        y40Var.AAWjF6fH = f6rOkeW;
                        if (igWn7pu != null) {
                            igWn7pu.f6rOkeW(tYxuuP3, f6rOkeW);
                        }
                        NypfFTf = a9wpCYS4.NypfFTf();
                        ss1Var2 = ss1Var;
                        Object obj7 = NypfFTf;
                        if (NypfFTf == ss1Var2) {
                            QBBDZ qbbdz2 = new QBBDZ();
                            a9wpCYS4.IlzY9q(qbbdz2);
                            obj7 = qbbdz2;
                        }
                        qbbdz = (QBBDZ) obj7;
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!qbbdz.l844Z) {
                            Long l = qbbdz.ul9uLJUM;
                        }
                        qbbdz.ul9uLJUM = Long.valueOf(currentTimeMillis);
                        qbbdz.f6rOkeW(tYxuuP);
                        NypfFTf2 = a9wpCYS4.NypfFTf();
                        Object obj8 = NypfFTf2;
                        if (NypfFTf2 == ss1Var2) {
                            umLoksz bZnQgG = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS4);
                            a9wpCYS4.IlzY9q(bZnQgG);
                            obj8 = bZnQgG;
                        }
                        final umLoksz umloksz3 = (umLoksz) obj8;
                        NypfFTf3 = a9wpCYS4.NypfFTf();
                        Object obj9 = NypfFTf3;
                        if (NypfFTf3 == ss1Var2) {
                            YvXqB7ZX yvXqB7ZX2 = new YvXqB7ZX();
                            a9wpCYS4.IlzY9q(yvXqB7ZX2);
                            obj9 = yvXqB7ZX2;
                        }
                        final YvXqB7ZX yvXqB7ZX3 = (YvXqB7ZX) obj9;
                        NypfFTf4 = a9wpCYS4.NypfFTf();
                        Object obj10 = NypfFTf4;
                        if (NypfFTf4 == ss1Var2) {
                            FfwSpBk ffwSpBk2 = new FfwSpBk(qbbdz);
                            a9wpCYS4.IlzY9q(ffwSpBk2);
                            obj10 = ffwSpBk2;
                        }
                        final FfwSpBk ffwSpBk3 = (FfwSpBk) obj10;
                        fcjID4v fcjid4v8 = fcjid4v;
                        ffwSpBk3.whjgU = fcjid4v8;
                        ffwSpBk3.ezDzCv6 = jA4Hu6.v1apS;
                        ffwSpBk3.ul9uLJUM = jA4Hu6;
                        ffwSpBk3.l844Z.setValue(tYxuuP);
                        ffwSpBk3.v1apS = new daAp3zg(j);
                        ffwSpBk3.HFMOOd6dn = (MIeAzqgv) a9wpCYS4.QVd7WzeM(RyRPy.UgSSdblux);
                        ffwSpBk3.pCMOplmOO = umloksz3;
                        ffwSpBk3.AAWjF6fH = (K77fg) a9wpCYS4.QVd7WzeM(RyRPy.ETXmI);
                        ffwSpBk3.QVd7WzeM = dhbmbeV5;
                        ffwSpBk3.ETXmI.setValue(true);
                        ffwSpBk3.yzolvGg.setValue(Boolean.valueOf(z2));
                        a9wpCYS4.rinpGNjq6(1966776937);
                        A92Mc a92Mc = k9asaxlaz2.f6rOkeW.QVd7WzeM;
                        jKCVpB2J jkcvpb2j = D9KCYL56L.f6rOkeW;
                        a9wpCYS4.rinpGNjq6(430530635);
                        if (Build.VERSION.SDK_INT < 28) {
                            z6 = false;
                            a9wpCYS4.VqSO4Lt(false);
                            ffcp1 = ffcp13;
                            j6Ksu1 = null;
                        } else {
                            Context context = (Context) a9wpCYS4.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                            URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) a9wpCYS4.QVd7WzeM(D9KCYL56L.f6rOkeW);
                            boolean HFMOOd6dn2 = a9wpCYS4.HFMOOd6dn(uRTwCe9Pt) | a9wpCYS4.HFMOOd6dn(context) | a9wpCYS4.HFMOOd6dn(a92Mc);
                            Object NypfFTf19 = a9wpCYS4.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf19 == ss1Var2) {
                                D9KCYL56L.whjgU.getClass();
                                ffcp1 = ffcp13;
                                J6Ksu1 j6Ksu12 = new J6Ksu1(uRTwCe9Pt, context, y1zGc5f.ADIKda, a92Mc);
                                a9wpCYS4.IlzY9q(j6Ksu12);
                                obj = j6Ksu12;
                            } else {
                                ffcp1 = ffcp13;
                                obj = NypfFTf19;
                            }
                            j6Ksu1 = (J6Ksu1) obj;
                            z6 = false;
                            a9wpCYS4.VqSO4Lt(false);
                        }
                        ffwSpBk3.ADIKda = j6Ksu1;
                        a9wpCYS4.VqSO4Lt(z6);
                        int i23 = i19 & 7168;
                        int i24 = i19 & 57344;
                        boolean ADIKda10 = a9wpCYS4.ADIKda(jA4Hu6) | (i23 == 2048) | (i24 == 16384) | a9wpCYS4.ADIKda(cphdmv4);
                        Ads_i8 = i7;
                        boolean z14 = ADIKda10 | (Ads_i8 == 4);
                        UI_i9 = (i19 & Token.DOT) ^ 48;
                        if (UI_i9 > 32 || !a9wpCYS4.HFMOOd6dn(vgWOo3NpF)) {
                            i10 = Ads_i8;
                            if ((i19 & 48) != 32) {
                                z7 = false;
                                ADIKda2 = z14 | z7 | a9wpCYS4.ADIKda(fcjid4v8) | a9wpCYS4.ADIKda(umloksz3) | a9wpCYS4.ADIKda(yvXqB7ZX3) | a9wpCYS4.ADIKda(ffwSpBk3);
                                Object NypfFTf20 = a9wpCYS4.NypfFTf();
                                if (!ADIKda2 || NypfFTf20 == ss1Var2) {
                                    a9wpCYS3 = a9wpCYS4;
                                    i11 = i19;
                                    ffcp12 = ffcp1;
                                    jA4Hu2 = jA4Hu6;
                                    adp1pn6eh = adp1pn6eh3;
                                    dhbmbeV = dhbmbeV5;
                                    i12 = i24;
                                    i13 = i23;
                                    ss1Var3 = ss1Var2;
                                    fcjid4v2 = fcjid4v8;
                                    vgWOo3NpF2 = vgWOo3NpF;
                                    cphdmv = cphdmv4;
                                    fz3a4Var2 = fz3a4Var;
                                    obj2 = new dLG4I() { // from class: qW5XRTh
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj11) {
                                            Op8KtroR ul9uLJUM;
                                            EuNWYEeI euNWYEeI = (EuNWYEeI) obj11;
                                            JA4Hu jA4Hu7 = JA4Hu.this;
                                            boolean whjgU = jA4Hu7.whjgU();
                                            boolean whjgU2 = euNWYEeI.whjgU();
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            if (whjgU != whjgU2) {
                                                jA4Hu7.UgSSdblux.setValue(Boolean.valueOf(euNWYEeI.whjgU()));
                                                boolean whjgU3 = jA4Hu7.whjgU();
                                                TYxuuP tYxuuP4 = tYxuuP;
                                                fcjID4v fcjid4v9 = fcjid4v2;
                                                if (whjgU3 && z2) {
                                                    EffectDef_wUzRf.CaRhJh1(cphdmv, jA4Hu7, tYxuuP4, vgWOo3NpF2, fcjid4v9);
                                                } else {
                                                    EffectDef_wUzRf.kYyJL6z(jA4Hu7);
                                                }
                                                if (euNWYEeI.whjgU() && (ul9uLJUM = jA4Hu7.ul9uLJUM()) != null) {
                                                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz3, null, null, new PoseTrack_qenqFZ4(yvXqB7ZX3, tYxuuP4, jA4Hu7, ul9uLJUM, fcjid4v9, (Skjdi) null, 3), 3);
                                                }
                                                if (!euNWYEeI.whjgU()) {
                                                    ffwSpBk3.HFMOOd6dn(null);
                                                }
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    yvXqB7ZX = yvXqB7ZX3;
                                    z8 = z2;
                                    umloksz = umloksz3;
                                    tYxuuP2 = tYxuuP;
                                    ffwSpBk3 = ffwSpBk3;
                                    a9wpCYS3.IlzY9q(obj2);
                                } else {
                                    dhbmbeV = dhbmbeV5;
                                    i11 = i19;
                                    ffcp12 = ffcp1;
                                    jA4Hu2 = jA4Hu6;
                                    adp1pn6eh = adp1pn6eh3;
                                    tYxuuP2 = tYxuuP;
                                    i12 = i24;
                                    yvXqB7ZX = yvXqB7ZX3;
                                    i13 = i23;
                                    fz3a4Var2 = fz3a4Var;
                                    ss1Var3 = ss1Var2;
                                    fcjid4v2 = fcjid4v8;
                                    umloksz = umloksz3;
                                    vgWOo3NpF2 = vgWOo3NpF;
                                    cphdmv = cphdmv4;
                                    obj2 = NypfFTf20;
                                    z8 = z2;
                                    a9wpCYS3 = a9wpCYS4;
                                }
                                Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
                                umLoksz umloksz4 = umloksz;
                                xxxBs8 AAWjF6fH2 = androidx.compose.foundation.MediaCodec_X5PRUel.AAWjF6fH(androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx13, dhbmbeV), (dLG4I) obj2), z8, fz3a4Var2);
                                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z8), a9wpCYS3);
                                boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.ADIKda(jA4Hu2) | a9wpCYS3.ADIKda(cphdmv) | a9wpCYS3.ADIKda(ffwSpBk3);
                                if (UI_i9 > 32 || !a9wpCYS3.HFMOOd6dn(vgWOo3NpF2)) {
                                    jA4Hu3 = jA4Hu2;
                                    if ((i11 & 48) != 32) {
                                        z9 = false;
                                        z10 = HFMOOd6dn3 | z9;
                                        Object NypfFTf21 = a9wpCYS3.NypfFTf();
                                        if (!z10 || NypfFTf21 == ss1Var3) {
                                            dhbmbeV2 = dhbmbeV;
                                            umloksz2 = umloksz4;
                                            xxxbs82 = AAWjF6fH2;
                                            fcjid4v3 = fcjid4v2;
                                            ag92vGOx1 = ag92vGOx13;
                                            jA4Hu4 = jA4Hu3;
                                            qenqfz4 = new PoseTrack_qenqFZ4(jA4Hu4, nxY6Wnl, cphdmv, ffwSpBk3, vgWOo3NpF2, (Skjdi) null, 2);
                                            bcoboemnl = nxY6Wnl;
                                            cphdmv2 = cphdmv;
                                            a9wpCYS3.IlzY9q(qenqfz4);
                                        } else {
                                            qenqfz4 = NypfFTf21;
                                            fcjid4v3 = fcjid4v2;
                                            dhbmbeV2 = dhbmbeV;
                                            umloksz2 = umloksz4;
                                            xxxbs82 = AAWjF6fH2;
                                            jA4Hu4 = jA4Hu3;
                                            bcoboemnl = nxY6Wnl;
                                            ag92vGOx1 = ag92vGOx13;
                                            cphdmv2 = cphdmv;
                                        }
                                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) qenqfz4, RHta768t.f6rOkeW);
                                        ADIKda3 = a9wpCYS3.ADIKda(jA4Hu4);
                                        NypfFTf5 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda3 || NypfFTf5 == ss1Var3) {
                                            NypfFTf5 = new Net9bky9(jA4Hu4, 0);
                                            a9wpCYS3.IlzY9q(NypfFTf5);
                                        }
                                        f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, 8675309, new PoseTrack_ZCUPcB58w(7, (dLG4I) NypfFTf5));
                                        boolean ADIKda11 = a9wpCYS3.ADIKda(jA4Hu4) | (i12 == 16384);
                                        int i25 = i13;
                                        ADIKda4 = ADIKda11 | (i25 == 2048) | a9wpCYS3.ADIKda(fcjid4v3) | a9wpCYS3.ADIKda(ffwSpBk3);
                                        NypfFTf6 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda4 || NypfFTf6 == ss1Var3) {
                                            fcjid4v4 = fcjid4v3;
                                            xxxbs83 = f6rOkeW2;
                                            DhbmbeV dhbmbeV6 = dhbmbeV2;
                                            RFi0NoM rFi0NoM = new RFi0NoM(jA4Hu4, dhbmbeV6, z2, ffwSpBk3, fcjid4v4);
                                            dhbmbeV3 = dhbmbeV6;
                                            a9wpCYS3.IlzY9q(rFi0NoM);
                                            NypfFTf6 = rFi0NoM;
                                        } else {
                                            fcjid4v4 = fcjid4v3;
                                            dhbmbeV3 = dhbmbeV2;
                                            xxxbs83 = f6rOkeW2;
                                        }
                                        xxxBs8 JYycKj = z2 ? EffectDef_wMIEmhTEE.JYycKj(xxxbs83, new PoseTrack_IbB4BAgw(2, (dLG4I) NypfFTf6, fz3a4Var2)) : xxxbs83;
                                        JFQRMx jFQRMx = ffwSpBk3.nccOKIk2y;
                                        lxPYjShr lxpyjshr = ffwSpBk3.u7AVZt5;
                                        xxxBs8 whjgU = PoseTrack_xSvDYbMr.whjgU(JYycKj, jFQRMx, lxpyjshr, new PoseTrack_GHWJe(jFQRMx, lxpyjshr));
                                        PZeqD.f6rOkeW.getClass();
                                        xxxBs8 DeqBrqJkz = Timeline_vOY1MgJ.DeqBrqJkz(whjgU, EffectDef_s4.wG8XtF);
                                        i14 = i10;
                                        ADIKda5 = a9wpCYS3.ADIKda(jA4Hu4) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                                        NypfFTf7 = a9wpCYS3.NypfFTf();
                                        int i26 = 6;
                                        if (!ADIKda5 || NypfFTf7 == ss1Var3) {
                                            NypfFTf7 = new f1nT5(i26, jA4Hu4, tYxuuP2, fcjid4v4);
                                            a9wpCYS3.IlzY9q(NypfFTf7);
                                        }
                                        xxxBs8 f6rOkeW4 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf7);
                                        ADIKda6 = a9wpCYS3.ADIKda(jA4Hu4) | (i25 == 2048) | a9wpCYS3.HFMOOd6dn(nBaEN2) | a9wpCYS3.ADIKda(ffwSpBk3) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                                        NypfFTf8 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda6 || NypfFTf8 == ss1Var3) {
                                            i15 = 4;
                                            i16 = i14;
                                            fcjID4v fcjid4v9 = fcjid4v4;
                                            sfPxGdN sfpxgdn = new sfPxGdN(jA4Hu4, z2, nBaEN2, ffwSpBk3, tYxuuP2, fcjid4v9);
                                            nBaEN = nBaEN2;
                                            fcjid4v4 = fcjid4v9;
                                            a9wpCYS3.IlzY9q(sfpxgdn);
                                            NypfFTf8 = sfpxgdn;
                                        } else {
                                            i15 = 4;
                                            nBaEN = nBaEN2;
                                            i16 = i14;
                                        }
                                        xxxBs8 ul9uLJUM = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf8);
                                        JA4Hu jA4Hu7 = jA4Hu4;
                                        ffwSpBk = ffwSpBk3;
                                        int i27 = i15;
                                        cpHdmv cphdmv5 = cphdmv2;
                                        CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = new CoreTextFieldSemanticsModifier(slcbs, tYxuuP, jA4Hu7, z2, fcjid4v4, ffwSpBk, vgWOo3NpF, dhbmbeV3);
                                        jA4Hu5 = jA4Hu7;
                                        if (!z2 && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue() && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.efpUr.getValue()).f6rOkeW) && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.wG8XtF.getValue()).f6rOkeW)) {
                                            fcjID4v fcjid4v10 = fcjid4v4;
                                            PoseTrack_M9GuxcYI4 m9GuxcYI4 = new PoseTrack_M9GuxcYI4(t6lqm57d, jA4Hu5, tYxuuP, fcjid4v10, 1);
                                            jA4Hu5 = jA4Hu5;
                                            fcjid4v5 = fcjid4v10;
                                            ag92vGOx12 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, m9GuxcYI4);
                                        } else {
                                            fcjid4v5 = fcjid4v4;
                                            ag92vGOx12 = ag92vGOx1;
                                        }
                                        ADIKda7 = a9wpCYS3.ADIKda(ffwSpBk);
                                        NypfFTf9 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda7 || NypfFTf9 == ss1Var3) {
                                            NypfFTf9 = new RIdNLSu(ffwSpBk, 0);
                                            a9wpCYS3.IlzY9q(NypfFTf9);
                                        }
                                        EffectDef_wMIEmhTEE.pCMOplmOO(ffwSpBk, (dLG4I) NypfFTf9, a9wpCYS3);
                                        ADIKda8 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.ADIKda(cphdmv5) | (i16 == i27) | ((UI_i9 <= 32 && a9wpCYS3.HFMOOd6dn(vgWOo3NpF)) || (i11 & 48) == 32);
                                        NypfFTf10 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda8 || NypfFTf10 == ss1Var3) {
                                            UI_vCrHxP vcrhxp = new UI_vCrHxP(jA4Hu5, cphdmv5, tYxuuP, vgWOo3NpF, 4);
                                            vgWOo3NpF3 = vgWOo3NpF;
                                            a9wpCYS3.IlzY9q(vcrhxp);
                                            NypfFTf10 = vcrhxp;
                                        } else {
                                            vgWOo3NpF3 = vgWOo3NpF;
                                        }
                                        EffectDef_wMIEmhTEE.pCMOplmOO(vgWOo3NpF3, (dLG4I) NypfFTf10, a9wpCYS3);
                                        fcjID4v fcjid4v11 = fcjid4v5;
                                        xxxBs8 JYycKj2 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_L3lku(jA4Hu5, ffwSpBk, tYxuuP, true, i == 1, fcjid4v11, qbbdz, jA4Hu5.v1apS, vgWOo3NpF3.l844Z));
                                        int i28 = vgWOo3NpF3.ul9uLJUM;
                                        z11 = (i28 == 7 || i28 == 8) ? false : true;
                                        boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
                                        UI_aDP1pn6EH adp1pn6eh4 = adp1pn6eh;
                                        pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh4);
                                        NypfFTf11 = a9wpCYS3.NypfFTf();
                                        if (!pCMOplmOO || NypfFTf11 == ss1Var3) {
                                            NypfFTf11 = new B3boyOt(z11, adp1pn6eh4, 0);
                                            a9wpCYS3.IlzY9q(NypfFTf11);
                                        }
                                        xxxBs8 f6rOkeW5 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue, z11, (OeH2scV0n) NypfFTf11);
                                        long j6 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
                                        ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j6);
                                        NypfFTf12 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda9 || NypfFTf12 == ss1Var3) {
                                            NypfFTf12 = new wBMUm(jA4Hu5, j6, i27);
                                            a9wpCYS3.IlzY9q(NypfFTf12);
                                        }
                                        xxxBs8 l844Z2 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh4, jA4Hu5, ffwSpBk).l844Z(f6rOkeW5).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj2);
                                        xPzoRE xpzore3 = xpzore;
                                        xxxBs8 f6rOkeW6 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z2, new PoseTrack_BrTaiNxp(xpzore3, z2, fz3a4Var)).l844Z(DeqBrqJkz).l844Z(coreTextFieldSemanticsModifier), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
                                        z12 = !z2 && jA4Hu5.whjgU() && ((Boolean) jA4Hu5.VqSO4Lt.getValue()).booleanValue() && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue();
                                        if (z12 && mIliQjoMj.f6rOkeW()) {
                                            ag92vGOx1 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_ADRHX(6, ffwSpBk));
                                        }
                                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
                                        HFMOOd6dn(f6rOkeW6, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore3, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW4, ul9uLJUM, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v11, rIs4oPKOG3), a9wpCYS5), a9wpCYS5, 384);
                                        a9wpCYS2 = a9wpCYS5;
                                    }
                                } else {
                                    jA4Hu3 = jA4Hu2;
                                }
                                z9 = true;
                                z10 = HFMOOd6dn3 | z9;
                                Object NypfFTf212 = a9wpCYS3.NypfFTf();
                                if (z10) {
                                }
                                dhbmbeV2 = dhbmbeV;
                                umloksz2 = umloksz4;
                                xxxbs82 = AAWjF6fH2;
                                fcjid4v3 = fcjid4v2;
                                ag92vGOx1 = ag92vGOx13;
                                jA4Hu4 = jA4Hu3;
                                qenqfz4 = new PoseTrack_qenqFZ4(jA4Hu4, nxY6Wnl, cphdmv, ffwSpBk3, vgWOo3NpF2, (Skjdi) null, 2);
                                bcoboemnl = nxY6Wnl;
                                cphdmv2 = cphdmv;
                                a9wpCYS3.IlzY9q(qenqfz4);
                                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) qenqfz4, RHta768t.f6rOkeW);
                                ADIKda3 = a9wpCYS3.ADIKda(jA4Hu4);
                                NypfFTf5 = a9wpCYS3.NypfFTf();
                                if (!ADIKda3) {
                                }
                                NypfFTf5 = new Net9bky9(jA4Hu4, 0);
                                a9wpCYS3.IlzY9q(NypfFTf5);
                                f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, 8675309, new PoseTrack_ZCUPcB58w(7, (dLG4I) NypfFTf5));
                                boolean ADIKda112 = a9wpCYS3.ADIKda(jA4Hu4) | (i12 == 16384);
                                int i252 = i13;
                                ADIKda4 = ADIKda112 | (i252 == 2048) | a9wpCYS3.ADIKda(fcjid4v3) | a9wpCYS3.ADIKda(ffwSpBk3);
                                NypfFTf6 = a9wpCYS3.NypfFTf();
                                if (ADIKda4) {
                                }
                                fcjid4v4 = fcjid4v3;
                                xxxbs83 = f6rOkeW2;
                                DhbmbeV dhbmbeV62 = dhbmbeV2;
                                RFi0NoM rFi0NoM2 = new RFi0NoM(jA4Hu4, dhbmbeV62, z2, ffwSpBk3, fcjid4v4);
                                dhbmbeV3 = dhbmbeV62;
                                a9wpCYS3.IlzY9q(rFi0NoM2);
                                NypfFTf6 = rFi0NoM2;
                                if (z2) {
                                }
                                JFQRMx jFQRMx2 = ffwSpBk3.nccOKIk2y;
                                lxPYjShr lxpyjshr2 = ffwSpBk3.u7AVZt5;
                                xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(JYycKj, jFQRMx2, lxpyjshr2, new PoseTrack_GHWJe(jFQRMx2, lxpyjshr2));
                                PZeqD.f6rOkeW.getClass();
                                xxxBs8 DeqBrqJkz2 = Timeline_vOY1MgJ.DeqBrqJkz(whjgU2, EffectDef_s4.wG8XtF);
                                i14 = i10;
                                ADIKda5 = a9wpCYS3.ADIKda(jA4Hu4) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                                NypfFTf7 = a9wpCYS3.NypfFTf();
                                int i262 = 6;
                                if (!ADIKda5) {
                                }
                                NypfFTf7 = new f1nT5(i262, jA4Hu4, tYxuuP2, fcjid4v4);
                                a9wpCYS3.IlzY9q(NypfFTf7);
                                xxxBs8 f6rOkeW42 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf7);
                                ADIKda6 = a9wpCYS3.ADIKda(jA4Hu4) | (i252 == 2048) | a9wpCYS3.HFMOOd6dn(nBaEN2) | a9wpCYS3.ADIKda(ffwSpBk3) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                                NypfFTf8 = a9wpCYS3.NypfFTf();
                                if (ADIKda6) {
                                }
                                i15 = 4;
                                i16 = i14;
                                fcjID4v fcjid4v92 = fcjid4v4;
                                sfPxGdN sfpxgdn2 = new sfPxGdN(jA4Hu4, z2, nBaEN2, ffwSpBk3, tYxuuP2, fcjid4v92);
                                nBaEN = nBaEN2;
                                fcjid4v4 = fcjid4v92;
                                a9wpCYS3.IlzY9q(sfpxgdn2);
                                NypfFTf8 = sfpxgdn2;
                                xxxBs8 ul9uLJUM2 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf8);
                                JA4Hu jA4Hu72 = jA4Hu4;
                                ffwSpBk = ffwSpBk3;
                                int i272 = i15;
                                cpHdmv cphdmv52 = cphdmv2;
                                CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier2 = new CoreTextFieldSemanticsModifier(slcbs, tYxuuP, jA4Hu72, z2, fcjid4v4, ffwSpBk, vgWOo3NpF, dhbmbeV3);
                                jA4Hu5 = jA4Hu72;
                                if (!z2 && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue() && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.efpUr.getValue()).f6rOkeW) && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.wG8XtF.getValue()).f6rOkeW)) {
                                }
                                ADIKda7 = a9wpCYS3.ADIKda(ffwSpBk);
                                NypfFTf9 = a9wpCYS3.NypfFTf();
                                if (!ADIKda7) {
                                }
                                NypfFTf9 = new RIdNLSu(ffwSpBk, 0);
                                a9wpCYS3.IlzY9q(NypfFTf9);
                                EffectDef_wMIEmhTEE.pCMOplmOO(ffwSpBk, (dLG4I) NypfFTf9, a9wpCYS3);
                                ADIKda8 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.ADIKda(cphdmv52) | (i16 == i272) | ((UI_i9 <= 32 && a9wpCYS3.HFMOOd6dn(vgWOo3NpF)) || (i11 & 48) == 32);
                                NypfFTf10 = a9wpCYS3.NypfFTf();
                                if (ADIKda8) {
                                }
                                UI_vCrHxP vcrhxp2 = new UI_vCrHxP(jA4Hu5, cphdmv52, tYxuuP, vgWOo3NpF, 4);
                                vgWOo3NpF3 = vgWOo3NpF;
                                a9wpCYS3.IlzY9q(vcrhxp2);
                                NypfFTf10 = vcrhxp2;
                                EffectDef_wMIEmhTEE.pCMOplmOO(vgWOo3NpF3, (dLG4I) NypfFTf10, a9wpCYS3);
                                fcjID4v fcjid4v112 = fcjid4v5;
                                xxxBs8 JYycKj22 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_L3lku(jA4Hu5, ffwSpBk, tYxuuP, true, i == 1, fcjid4v112, qbbdz, jA4Hu5.v1apS, vgWOo3NpF3.l844Z));
                                int i282 = vgWOo3NpF3.ul9uLJUM;
                                if (i282 == 7) {
                                    boolean booleanValue2 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                                    UI_aDP1pn6EH adp1pn6eh42 = adp1pn6eh;
                                    pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh42);
                                    NypfFTf11 = a9wpCYS3.NypfFTf();
                                    if (!pCMOplmOO) {
                                    }
                                    NypfFTf11 = new B3boyOt(z11, adp1pn6eh42, 0);
                                    a9wpCYS3.IlzY9q(NypfFTf11);
                                    xxxBs8 f6rOkeW52 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue2, z11, (OeH2scV0n) NypfFTf11);
                                    long j62 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
                                    ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j62);
                                    NypfFTf12 = a9wpCYS3.NypfFTf();
                                    if (!ADIKda9) {
                                    }
                                    NypfFTf12 = new wBMUm(jA4Hu5, j62, i272);
                                    a9wpCYS3.IlzY9q(NypfFTf12);
                                    xxxBs8 l844Z22 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh42, jA4Hu5, ffwSpBk).l844Z(f6rOkeW52).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj22);
                                    xPzoRE xpzore32 = xpzore;
                                    xxxBs8 f6rOkeW62 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z22, new PoseTrack_BrTaiNxp(xpzore32, z2, fz3a4Var)).l844Z(DeqBrqJkz2).l844Z(coreTextFieldSemanticsModifier2), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
                                    if (z2) {
                                    }
                                    if (z12) {
                                        ag92vGOx1 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_ADRHX(6, ffwSpBk));
                                    }
                                    PoseTrack_A9wpCYS a9wpCYS52 = a9wpCYS;
                                    HFMOOd6dn(f6rOkeW62, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore32, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW42, ul9uLJUM2, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v112, rIs4oPKOG3), a9wpCYS52), a9wpCYS52, 384);
                                    a9wpCYS2 = a9wpCYS52;
                                }
                                boolean booleanValue22 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                                UI_aDP1pn6EH adp1pn6eh422 = adp1pn6eh;
                                pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh422);
                                NypfFTf11 = a9wpCYS3.NypfFTf();
                                if (!pCMOplmOO) {
                                }
                                NypfFTf11 = new B3boyOt(z11, adp1pn6eh422, 0);
                                a9wpCYS3.IlzY9q(NypfFTf11);
                                xxxBs8 f6rOkeW522 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue22, z11, (OeH2scV0n) NypfFTf11);
                                long j622 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
                                ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j622);
                                NypfFTf12 = a9wpCYS3.NypfFTf();
                                if (!ADIKda9) {
                                }
                                NypfFTf12 = new wBMUm(jA4Hu5, j622, i272);
                                a9wpCYS3.IlzY9q(NypfFTf12);
                                xxxBs8 l844Z222 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh422, jA4Hu5, ffwSpBk).l844Z(f6rOkeW522).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj22);
                                xPzoRE xpzore322 = xpzore;
                                xxxBs8 f6rOkeW622 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z222, new PoseTrack_BrTaiNxp(xpzore322, z2, fz3a4Var)).l844Z(DeqBrqJkz2).l844Z(coreTextFieldSemanticsModifier2), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
                                if (z2) {
                                }
                                if (z12) {
                                }
                                PoseTrack_A9wpCYS a9wpCYS522 = a9wpCYS;
                                HFMOOd6dn(f6rOkeW622, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore322, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW42, ul9uLJUM2, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v112, rIs4oPKOG3), a9wpCYS522), a9wpCYS522, 384);
                                a9wpCYS2 = a9wpCYS522;
                            }
                        } else {
                            i10 = Ads_i8;
                        }
                        z7 = true;
                        ADIKda2 = z14 | z7 | a9wpCYS4.ADIKda(fcjid4v8) | a9wpCYS4.ADIKda(umloksz3) | a9wpCYS4.ADIKda(yvXqB7ZX3) | a9wpCYS4.ADIKda(ffwSpBk3);
                        Object NypfFTf202 = a9wpCYS4.NypfFTf();
                        if (ADIKda2) {
                        }
                        a9wpCYS3 = a9wpCYS4;
                        i11 = i19;
                        ffcp12 = ffcp1;
                        jA4Hu2 = jA4Hu6;
                        adp1pn6eh = adp1pn6eh3;
                        dhbmbeV = dhbmbeV5;
                        i12 = i24;
                        i13 = i23;
                        ss1Var3 = ss1Var2;
                        fcjid4v2 = fcjid4v8;
                        vgWOo3NpF2 = vgWOo3NpF;
                        cphdmv = cphdmv4;
                        fz3a4Var2 = fz3a4Var;
                        obj2 = new dLG4I() { // from class: qW5XRTh
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj11) {
                                Op8KtroR ul9uLJUM3;
                                EuNWYEeI euNWYEeI = (EuNWYEeI) obj11;
                                JA4Hu jA4Hu73 = JA4Hu.this;
                                boolean whjgU3 = jA4Hu73.whjgU();
                                boolean whjgU22 = euNWYEeI.whjgU();
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                if (whjgU3 != whjgU22) {
                                    jA4Hu73.UgSSdblux.setValue(Boolean.valueOf(euNWYEeI.whjgU()));
                                    boolean whjgU32 = jA4Hu73.whjgU();
                                    TYxuuP tYxuuP4 = tYxuuP;
                                    fcjID4v fcjid4v93 = fcjid4v2;
                                    if (whjgU32 && z2) {
                                        EffectDef_wUzRf.CaRhJh1(cphdmv, jA4Hu73, tYxuuP4, vgWOo3NpF2, fcjid4v93);
                                    } else {
                                        EffectDef_wUzRf.kYyJL6z(jA4Hu73);
                                    }
                                    if (euNWYEeI.whjgU() && (ul9uLJUM3 = jA4Hu73.ul9uLJUM()) != null) {
                                        EffectDef_kpF3wsvz.udFZ2CUi(umloksz3, null, null, new PoseTrack_qenqFZ4(yvXqB7ZX3, tYxuuP4, jA4Hu73, ul9uLJUM3, fcjid4v93, (Skjdi) null, 3), 3);
                                    }
                                    if (!euNWYEeI.whjgU()) {
                                        ffwSpBk3.HFMOOd6dn(null);
                                    }
                                }
                                return rHta768t;
                            }
                        };
                        yvXqB7ZX = yvXqB7ZX3;
                        z8 = z2;
                        umloksz = umloksz3;
                        tYxuuP2 = tYxuuP;
                        ffwSpBk3 = ffwSpBk3;
                        a9wpCYS3.IlzY9q(obj2);
                        Ag92vGOx1 ag92vGOx132 = Ag92vGOx1.f6rOkeW;
                        umLoksz umloksz42 = umloksz;
                        xxxBs8 AAWjF6fH22 = androidx.compose.foundation.MediaCodec_X5PRUel.AAWjF6fH(androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx132, dhbmbeV), (dLG4I) obj2), z8, fz3a4Var2);
                        bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z8), a9wpCYS3);
                        boolean HFMOOd6dn32 = a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.ADIKda(jA4Hu2) | a9wpCYS3.ADIKda(cphdmv) | a9wpCYS3.ADIKda(ffwSpBk3);
                        if (UI_i9 > 32) {
                        }
                        jA4Hu3 = jA4Hu2;
                        if ((i11 & 48) != 32) {
                        }
                        z9 = true;
                        z10 = HFMOOd6dn32 | z9;
                        Object NypfFTf2122 = a9wpCYS3.NypfFTf();
                        if (z10) {
                        }
                        dhbmbeV2 = dhbmbeV;
                        umloksz2 = umloksz42;
                        xxxbs82 = AAWjF6fH22;
                        fcjid4v3 = fcjid4v2;
                        ag92vGOx1 = ag92vGOx132;
                        jA4Hu4 = jA4Hu3;
                        qenqfz4 = new PoseTrack_qenqFZ4(jA4Hu4, nxY6Wnl2, cphdmv, ffwSpBk3, vgWOo3NpF2, (Skjdi) null, 2);
                        bcoboemnl = nxY6Wnl2;
                        cphdmv2 = cphdmv;
                        a9wpCYS3.IlzY9q(qenqfz4);
                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) qenqfz4, RHta768t.f6rOkeW);
                        ADIKda3 = a9wpCYS3.ADIKda(jA4Hu4);
                        NypfFTf5 = a9wpCYS3.NypfFTf();
                        if (!ADIKda3) {
                        }
                        NypfFTf5 = new Net9bky9(jA4Hu4, 0);
                        a9wpCYS3.IlzY9q(NypfFTf5);
                        f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, 8675309, new PoseTrack_ZCUPcB58w(7, (dLG4I) NypfFTf5));
                        boolean ADIKda1122 = a9wpCYS3.ADIKda(jA4Hu4) | (i12 == 16384);
                        int i2522 = i13;
                        ADIKda4 = ADIKda1122 | (i2522 == 2048) | a9wpCYS3.ADIKda(fcjid4v3) | a9wpCYS3.ADIKda(ffwSpBk3);
                        NypfFTf6 = a9wpCYS3.NypfFTf();
                        if (ADIKda4) {
                        }
                        fcjid4v4 = fcjid4v3;
                        xxxbs83 = f6rOkeW2;
                        DhbmbeV dhbmbeV622 = dhbmbeV2;
                        RFi0NoM rFi0NoM22 = new RFi0NoM(jA4Hu4, dhbmbeV622, z2, ffwSpBk3, fcjid4v4);
                        dhbmbeV3 = dhbmbeV622;
                        a9wpCYS3.IlzY9q(rFi0NoM22);
                        NypfFTf6 = rFi0NoM22;
                        if (z2) {
                        }
                        JFQRMx jFQRMx22 = ffwSpBk3.nccOKIk2y;
                        lxPYjShr lxpyjshr22 = ffwSpBk3.u7AVZt5;
                        xxxBs8 whjgU22 = PoseTrack_xSvDYbMr.whjgU(JYycKj, jFQRMx22, lxpyjshr22, new PoseTrack_GHWJe(jFQRMx22, lxpyjshr22));
                        PZeqD.f6rOkeW.getClass();
                        xxxBs8 DeqBrqJkz22 = Timeline_vOY1MgJ.DeqBrqJkz(whjgU22, EffectDef_s4.wG8XtF);
                        i14 = i10;
                        ADIKda5 = a9wpCYS3.ADIKda(jA4Hu4) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                        NypfFTf7 = a9wpCYS3.NypfFTf();
                        int i2622 = 6;
                        if (!ADIKda5) {
                        }
                        NypfFTf7 = new f1nT5(i2622, jA4Hu4, tYxuuP2, fcjid4v4);
                        a9wpCYS3.IlzY9q(NypfFTf7);
                        xxxBs8 f6rOkeW422 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf7);
                        ADIKda6 = a9wpCYS3.ADIKda(jA4Hu4) | (i2522 == 2048) | a9wpCYS3.HFMOOd6dn(nBaEN2) | a9wpCYS3.ADIKda(ffwSpBk3) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                        NypfFTf8 = a9wpCYS3.NypfFTf();
                        if (ADIKda6) {
                        }
                        i15 = 4;
                        i16 = i14;
                        fcjID4v fcjid4v922 = fcjid4v4;
                        sfPxGdN sfpxgdn22 = new sfPxGdN(jA4Hu4, z2, nBaEN2, ffwSpBk3, tYxuuP2, fcjid4v922);
                        nBaEN = nBaEN2;
                        fcjid4v4 = fcjid4v922;
                        a9wpCYS3.IlzY9q(sfpxgdn22);
                        NypfFTf8 = sfpxgdn22;
                        xxxBs8 ul9uLJUM22 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf8);
                        JA4Hu jA4Hu722 = jA4Hu4;
                        ffwSpBk = ffwSpBk3;
                        int i2722 = i15;
                        cpHdmv cphdmv522 = cphdmv2;
                        CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier22 = new CoreTextFieldSemanticsModifier(slcbs, tYxuuP, jA4Hu722, z2, fcjid4v4, ffwSpBk, vgWOo3NpF, dhbmbeV3);
                        jA4Hu5 = jA4Hu722;
                        if (!z2 && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue() && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.efpUr.getValue()).f6rOkeW) && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.wG8XtF.getValue()).f6rOkeW)) {
                        }
                        ADIKda7 = a9wpCYS3.ADIKda(ffwSpBk);
                        NypfFTf9 = a9wpCYS3.NypfFTf();
                        if (!ADIKda7) {
                        }
                        NypfFTf9 = new RIdNLSu(ffwSpBk, 0);
                        a9wpCYS3.IlzY9q(NypfFTf9);
                        EffectDef_wMIEmhTEE.pCMOplmOO(ffwSpBk, (dLG4I) NypfFTf9, a9wpCYS3);
                        ADIKda8 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.ADIKda(cphdmv522) | (i16 == i2722) | ((UI_i9 <= 32 && a9wpCYS3.HFMOOd6dn(vgWOo3NpF)) || (i11 & 48) == 32);
                        NypfFTf10 = a9wpCYS3.NypfFTf();
                        if (ADIKda8) {
                        }
                        UI_vCrHxP vcrhxp22 = new UI_vCrHxP(jA4Hu5, cphdmv522, tYxuuP, vgWOo3NpF, 4);
                        vgWOo3NpF3 = vgWOo3NpF;
                        a9wpCYS3.IlzY9q(vcrhxp22);
                        NypfFTf10 = vcrhxp22;
                        EffectDef_wMIEmhTEE.pCMOplmOO(vgWOo3NpF3, (dLG4I) NypfFTf10, a9wpCYS3);
                        fcjID4v fcjid4v1122 = fcjid4v5;
                        xxxBs8 JYycKj222 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_L3lku(jA4Hu5, ffwSpBk, tYxuuP, true, i == 1, fcjid4v1122, qbbdz, jA4Hu5.v1apS, vgWOo3NpF3.l844Z));
                        int i2822 = vgWOo3NpF3.ul9uLJUM;
                        if (i2822 == 7) {
                        }
                        boolean booleanValue222 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                        UI_aDP1pn6EH adp1pn6eh4222 = adp1pn6eh;
                        pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh4222);
                        NypfFTf11 = a9wpCYS3.NypfFTf();
                        if (!pCMOplmOO) {
                        }
                        NypfFTf11 = new B3boyOt(z11, adp1pn6eh4222, 0);
                        a9wpCYS3.IlzY9q(NypfFTf11);
                        xxxBs8 f6rOkeW5222 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue222, z11, (OeH2scV0n) NypfFTf11);
                        long j6222 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
                        ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j6222);
                        NypfFTf12 = a9wpCYS3.NypfFTf();
                        if (!ADIKda9) {
                        }
                        NypfFTf12 = new wBMUm(jA4Hu5, j6222, i2722);
                        a9wpCYS3.IlzY9q(NypfFTf12);
                        xxxBs8 l844Z2222 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh4222, jA4Hu5, ffwSpBk).l844Z(f6rOkeW5222).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj222);
                        xPzoRE xpzore3222 = xpzore;
                        xxxBs8 f6rOkeW6222 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z2222, new PoseTrack_BrTaiNxp(xpzore3222, z2, fz3a4Var)).l844Z(DeqBrqJkz22).l844Z(coreTextFieldSemanticsModifier22), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
                        if (z2) {
                        }
                        if (z12) {
                        }
                        PoseTrack_A9wpCYS a9wpCYS5222 = a9wpCYS;
                        HFMOOd6dn(f6rOkeW6222, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore3222, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW422, ul9uLJUM22, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v1122, rIs4oPKOG3), a9wpCYS5222), a9wpCYS5222, 384);
                        a9wpCYS2 = a9wpCYS5222;
                    }
                    z5 = false;
                    if (daap3zg == null) {
                    }
                    if (Ads_z4) {
                    }
                    MediaCodec_CMVPZf8S cMVPZf8S22 = (MediaCodec_CMVPZf8S) y40Var.QVd7WzeM;
                    cMVPZf8S22.ETXmI = -1;
                    cMVPZf8S22.yzolvGg = -1;
                    f6rOkeW = TYxuuP.f6rOkeW(tYxuuP, null, 0L, 3);
                    TYxuuP tYxuuP32 = (TYxuuP) y40Var.AAWjF6fH;
                    y40Var.AAWjF6fH = f6rOkeW;
                    if (igWn7pu != null) {
                    }
                    NypfFTf = a9wpCYS4.NypfFTf();
                    ss1Var2 = ss1Var;
                    Object obj72 = NypfFTf;
                    if (NypfFTf == ss1Var2) {
                    }
                    qbbdz = (QBBDZ) obj72;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (!qbbdz.l844Z) {
                    }
                    qbbdz.ul9uLJUM = Long.valueOf(currentTimeMillis2);
                    qbbdz.f6rOkeW(tYxuuP);
                    NypfFTf2 = a9wpCYS4.NypfFTf();
                    Object obj82 = NypfFTf2;
                    if (NypfFTf2 == ss1Var2) {
                    }
                    final umLoksz umloksz32 = (umLoksz) obj82;
                    NypfFTf3 = a9wpCYS4.NypfFTf();
                    Object obj92 = NypfFTf3;
                    if (NypfFTf3 == ss1Var2) {
                    }
                    final YvXqB7ZX yvXqB7ZX32 = (YvXqB7ZX) obj92;
                    NypfFTf4 = a9wpCYS4.NypfFTf();
                    Object obj102 = NypfFTf4;
                    if (NypfFTf4 == ss1Var2) {
                    }
                    final FfwSpBk ffwSpBk32 = (FfwSpBk) obj102;
                    fcjID4v fcjid4v82 = fcjid4v;
                    ffwSpBk32.whjgU = fcjid4v82;
                    ffwSpBk32.ezDzCv6 = jA4Hu6.v1apS;
                    ffwSpBk32.ul9uLJUM = jA4Hu6;
                    ffwSpBk32.l844Z.setValue(tYxuuP);
                    ffwSpBk32.v1apS = new daAp3zg(j);
                    ffwSpBk32.HFMOOd6dn = (MIeAzqgv) a9wpCYS4.QVd7WzeM(RyRPy.UgSSdblux);
                    ffwSpBk32.pCMOplmOO = umloksz32;
                    ffwSpBk32.AAWjF6fH = (K77fg) a9wpCYS4.QVd7WzeM(RyRPy.ETXmI);
                    ffwSpBk32.QVd7WzeM = dhbmbeV5;
                    ffwSpBk32.ETXmI.setValue(true);
                    ffwSpBk32.yzolvGg.setValue(Boolean.valueOf(z2));
                    a9wpCYS4.rinpGNjq6(1966776937);
                    A92Mc a92Mc2 = k9asaxlaz2.f6rOkeW.QVd7WzeM;
                    jKCVpB2J jkcvpb2j2 = D9KCYL56L.f6rOkeW;
                    a9wpCYS4.rinpGNjq6(430530635);
                    if (Build.VERSION.SDK_INT < 28) {
                    }
                    ffwSpBk32.ADIKda = j6Ksu1;
                    a9wpCYS4.VqSO4Lt(z6);
                    int i232 = i19 & 7168;
                    int i242 = i19 & 57344;
                    boolean ADIKda102 = a9wpCYS4.ADIKda(jA4Hu6) | (i232 == 2048) | (i242 == 16384) | a9wpCYS4.ADIKda(cphdmv4);
                    Ads_i8 = i7;
                    boolean z142 = ADIKda102 | (Ads_i8 == 4);
                    UI_i9 = (i19 & Token.DOT) ^ 48;
                    if (UI_i9 > 32) {
                    }
                    i10 = Ads_i8;
                    if ((i19 & 48) != 32) {
                    }
                    z7 = true;
                    ADIKda2 = z142 | z7 | a9wpCYS4.ADIKda(fcjid4v82) | a9wpCYS4.ADIKda(umloksz32) | a9wpCYS4.ADIKda(yvXqB7ZX32) | a9wpCYS4.ADIKda(ffwSpBk32);
                    Object NypfFTf2022 = a9wpCYS4.NypfFTf();
                    if (ADIKda2) {
                    }
                    a9wpCYS3 = a9wpCYS4;
                    i11 = i19;
                    ffcp12 = ffcp1;
                    jA4Hu2 = jA4Hu6;
                    adp1pn6eh = adp1pn6eh3;
                    dhbmbeV = dhbmbeV5;
                    i12 = i242;
                    i13 = i232;
                    ss1Var3 = ss1Var2;
                    fcjid4v2 = fcjid4v82;
                    vgWOo3NpF2 = vgWOo3NpF;
                    cphdmv = cphdmv4;
                    fz3a4Var2 = fz3a4Var;
                    obj2 = new dLG4I() { // from class: qW5XRTh
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj11) {
                            Op8KtroR ul9uLJUM3;
                            EuNWYEeI euNWYEeI = (EuNWYEeI) obj11;
                            JA4Hu jA4Hu73 = JA4Hu.this;
                            boolean whjgU3 = jA4Hu73.whjgU();
                            boolean whjgU222 = euNWYEeI.whjgU();
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            if (whjgU3 != whjgU222) {
                                jA4Hu73.UgSSdblux.setValue(Boolean.valueOf(euNWYEeI.whjgU()));
                                boolean whjgU32 = jA4Hu73.whjgU();
                                TYxuuP tYxuuP4 = tYxuuP;
                                fcjID4v fcjid4v93 = fcjid4v2;
                                if (whjgU32 && z2) {
                                    EffectDef_wUzRf.CaRhJh1(cphdmv, jA4Hu73, tYxuuP4, vgWOo3NpF2, fcjid4v93);
                                } else {
                                    EffectDef_wUzRf.kYyJL6z(jA4Hu73);
                                }
                                if (euNWYEeI.whjgU() && (ul9uLJUM3 = jA4Hu73.ul9uLJUM()) != null) {
                                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz32, null, null, new PoseTrack_qenqFZ4(yvXqB7ZX32, tYxuuP4, jA4Hu73, ul9uLJUM3, fcjid4v93, (Skjdi) null, 3), 3);
                                }
                                if (!euNWYEeI.whjgU()) {
                                    ffwSpBk32.HFMOOd6dn(null);
                                }
                            }
                            return rHta768t;
                        }
                    };
                    yvXqB7ZX = yvXqB7ZX32;
                    z8 = z2;
                    umloksz = umloksz32;
                    tYxuuP2 = tYxuuP;
                    ffwSpBk32 = ffwSpBk32;
                    a9wpCYS3.IlzY9q(obj2);
                    Ag92vGOx1 ag92vGOx1322 = Ag92vGOx1.f6rOkeW;
                    umLoksz umloksz422 = umloksz;
                    xxxBs8 AAWjF6fH222 = androidx.compose.foundation.MediaCodec_X5PRUel.AAWjF6fH(androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1322, dhbmbeV), (dLG4I) obj2), z8, fz3a4Var2);
                    bcOBOeMNL nxY6Wnl22 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z8), a9wpCYS3);
                    boolean HFMOOd6dn322 = a9wpCYS3.HFMOOd6dn(nxY6Wnl22) | a9wpCYS3.ADIKda(jA4Hu2) | a9wpCYS3.ADIKda(cphdmv) | a9wpCYS3.ADIKda(ffwSpBk32);
                    if (UI_i9 > 32) {
                    }
                    jA4Hu3 = jA4Hu2;
                    if ((i11 & 48) != 32) {
                    }
                    z9 = true;
                    z10 = HFMOOd6dn322 | z9;
                    Object NypfFTf21222 = a9wpCYS3.NypfFTf();
                    if (z10) {
                    }
                    dhbmbeV2 = dhbmbeV;
                    umloksz2 = umloksz422;
                    xxxbs82 = AAWjF6fH222;
                    fcjid4v3 = fcjid4v2;
                    ag92vGOx1 = ag92vGOx1322;
                    jA4Hu4 = jA4Hu3;
                    qenqfz4 = new PoseTrack_qenqFZ4(jA4Hu4, nxY6Wnl22, cphdmv, ffwSpBk32, vgWOo3NpF2, (Skjdi) null, 2);
                    bcoboemnl = nxY6Wnl22;
                    cphdmv2 = cphdmv;
                    a9wpCYS3.IlzY9q(qenqfz4);
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) qenqfz4, RHta768t.f6rOkeW);
                    ADIKda3 = a9wpCYS3.ADIKda(jA4Hu4);
                    NypfFTf5 = a9wpCYS3.NypfFTf();
                    if (!ADIKda3) {
                    }
                    NypfFTf5 = new Net9bky9(jA4Hu4, 0);
                    a9wpCYS3.IlzY9q(NypfFTf5);
                    f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, 8675309, new PoseTrack_ZCUPcB58w(7, (dLG4I) NypfFTf5));
                    boolean ADIKda11222 = a9wpCYS3.ADIKda(jA4Hu4) | (i12 == 16384);
                    int i25222 = i13;
                    ADIKda4 = ADIKda11222 | (i25222 == 2048) | a9wpCYS3.ADIKda(fcjid4v3) | a9wpCYS3.ADIKda(ffwSpBk32);
                    NypfFTf6 = a9wpCYS3.NypfFTf();
                    if (ADIKda4) {
                    }
                    fcjid4v4 = fcjid4v3;
                    xxxbs83 = f6rOkeW2;
                    DhbmbeV dhbmbeV6222 = dhbmbeV2;
                    RFi0NoM rFi0NoM222 = new RFi0NoM(jA4Hu4, dhbmbeV6222, z2, ffwSpBk32, fcjid4v4);
                    dhbmbeV3 = dhbmbeV6222;
                    a9wpCYS3.IlzY9q(rFi0NoM222);
                    NypfFTf6 = rFi0NoM222;
                    if (z2) {
                    }
                    JFQRMx jFQRMx222 = ffwSpBk32.nccOKIk2y;
                    lxPYjShr lxpyjshr222 = ffwSpBk32.u7AVZt5;
                    xxxBs8 whjgU222 = PoseTrack_xSvDYbMr.whjgU(JYycKj, jFQRMx222, lxpyjshr222, new PoseTrack_GHWJe(jFQRMx222, lxpyjshr222));
                    PZeqD.f6rOkeW.getClass();
                    xxxBs8 DeqBrqJkz222 = Timeline_vOY1MgJ.DeqBrqJkz(whjgU222, EffectDef_s4.wG8XtF);
                    i14 = i10;
                    ADIKda5 = a9wpCYS3.ADIKda(jA4Hu4) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                    NypfFTf7 = a9wpCYS3.NypfFTf();
                    int i26222 = 6;
                    if (!ADIKda5) {
                    }
                    NypfFTf7 = new f1nT5(i26222, jA4Hu4, tYxuuP2, fcjid4v4);
                    a9wpCYS3.IlzY9q(NypfFTf7);
                    xxxBs8 f6rOkeW4222 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf7);
                    ADIKda6 = a9wpCYS3.ADIKda(jA4Hu4) | (i25222 == 2048) | a9wpCYS3.HFMOOd6dn(nBaEN2) | a9wpCYS3.ADIKda(ffwSpBk32) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
                    NypfFTf8 = a9wpCYS3.NypfFTf();
                    if (ADIKda6) {
                    }
                    i15 = 4;
                    i16 = i14;
                    fcjID4v fcjid4v9222 = fcjid4v4;
                    sfPxGdN sfpxgdn222 = new sfPxGdN(jA4Hu4, z2, nBaEN2, ffwSpBk32, tYxuuP2, fcjid4v9222);
                    nBaEN = nBaEN2;
                    fcjid4v4 = fcjid4v9222;
                    a9wpCYS3.IlzY9q(sfpxgdn222);
                    NypfFTf8 = sfpxgdn222;
                    xxxBs8 ul9uLJUM222 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf8);
                    JA4Hu jA4Hu7222 = jA4Hu4;
                    ffwSpBk = ffwSpBk32;
                    int i27222 = i15;
                    cpHdmv cphdmv5222 = cphdmv2;
                    CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier222 = new CoreTextFieldSemanticsModifier(slcbs, tYxuuP, jA4Hu7222, z2, fcjid4v4, ffwSpBk, vgWOo3NpF, dhbmbeV3);
                    jA4Hu5 = jA4Hu7222;
                    if (!z2 && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue() && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.efpUr.getValue()).f6rOkeW) && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.wG8XtF.getValue()).f6rOkeW)) {
                    }
                    ADIKda7 = a9wpCYS3.ADIKda(ffwSpBk);
                    NypfFTf9 = a9wpCYS3.NypfFTf();
                    if (!ADIKda7) {
                    }
                    NypfFTf9 = new RIdNLSu(ffwSpBk, 0);
                    a9wpCYS3.IlzY9q(NypfFTf9);
                    EffectDef_wMIEmhTEE.pCMOplmOO(ffwSpBk, (dLG4I) NypfFTf9, a9wpCYS3);
                    ADIKda8 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.ADIKda(cphdmv5222) | (i16 == i27222) | ((UI_i9 <= 32 && a9wpCYS3.HFMOOd6dn(vgWOo3NpF)) || (i11 & 48) == 32);
                    NypfFTf10 = a9wpCYS3.NypfFTf();
                    if (ADIKda8) {
                    }
                    UI_vCrHxP vcrhxp222 = new UI_vCrHxP(jA4Hu5, cphdmv5222, tYxuuP, vgWOo3NpF, 4);
                    vgWOo3NpF3 = vgWOo3NpF;
                    a9wpCYS3.IlzY9q(vcrhxp222);
                    NypfFTf10 = vcrhxp222;
                    EffectDef_wMIEmhTEE.pCMOplmOO(vgWOo3NpF3, (dLG4I) NypfFTf10, a9wpCYS3);
                    fcjID4v fcjid4v11222 = fcjid4v5;
                    xxxBs8 JYycKj2222 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_L3lku(jA4Hu5, ffwSpBk, tYxuuP, true, i == 1, fcjid4v11222, qbbdz, jA4Hu5.v1apS, vgWOo3NpF3.l844Z));
                    int i28222 = vgWOo3NpF3.ul9uLJUM;
                    if (i28222 == 7) {
                    }
                    boolean booleanValue2222 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                    UI_aDP1pn6EH adp1pn6eh42222 = adp1pn6eh;
                    pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh42222);
                    NypfFTf11 = a9wpCYS3.NypfFTf();
                    if (!pCMOplmOO) {
                    }
                    NypfFTf11 = new B3boyOt(z11, adp1pn6eh42222, 0);
                    a9wpCYS3.IlzY9q(NypfFTf11);
                    xxxBs8 f6rOkeW52222 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue2222, z11, (OeH2scV0n) NypfFTf11);
                    long j62222 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
                    ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j62222);
                    NypfFTf12 = a9wpCYS3.NypfFTf();
                    if (!ADIKda9) {
                    }
                    NypfFTf12 = new wBMUm(jA4Hu5, j62222, i27222);
                    a9wpCYS3.IlzY9q(NypfFTf12);
                    xxxBs8 l844Z22222 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh42222, jA4Hu5, ffwSpBk).l844Z(f6rOkeW52222).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj2222);
                    xPzoRE xpzore32222 = xpzore;
                    xxxBs8 f6rOkeW62222 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z22222, new PoseTrack_BrTaiNxp(xpzore32222, z2, fz3a4Var)).l844Z(DeqBrqJkz222).l844Z(coreTextFieldSemanticsModifier222), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
                    if (z2) {
                    }
                    if (z12) {
                    }
                    PoseTrack_A9wpCYS a9wpCYS52222 = a9wpCYS;
                    HFMOOd6dn(f6rOkeW62222, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore32222, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW4222, ul9uLJUM222, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v11222, rIs4oPKOG3), a9wpCYS52222), a9wpCYS52222, 384);
                    a9wpCYS2 = a9wpCYS52222;
                }
            } else {
                rIs4oPKOG2 = rIs4oPKOG5;
            }
            rIs4oPKOG3 = rIs4oPKOG2;
            j = j4;
            u8kTzE = new U8kTzE(zmx3Uz2p, k9asaxlaz2, z3, rIs4oPKOG3, cx6aSDZpW, 0);
            if (jA4Hu6.f6rOkeW != u8kTzE) {
            }
            jA4Hu6.f6rOkeW = u8kTzE;
            MediaCodec_y40 y40Var2 = jA4Hu6.ul9uLJUM;
            igWn7pu = jA4Hu6.l844Z;
            y40Var2.getClass();
            daap3zg = tYxuuP.ezDzCv6;
            boolean efpUr22 = EffectDef_kpF3wsvz.efpUr(daap3zg, ((MediaCodec_CMVPZf8S) y40Var2.QVd7WzeM).QVd7WzeM());
            str = ((TYxuuP) y40Var2.AAWjF6fH).f6rOkeW.AAWjF6fH;
            zmx3Uz2p2 = tYxuuP.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(str, zmx3Uz2p2.AAWjF6fH)) {
            }
            z5 = false;
            if (daap3zg == null) {
            }
            if (Ads_z4) {
            }
            MediaCodec_CMVPZf8S cMVPZf8S222 = (MediaCodec_CMVPZf8S) y40Var2.QVd7WzeM;
            cMVPZf8S222.ETXmI = -1;
            cMVPZf8S222.yzolvGg = -1;
            f6rOkeW = TYxuuP.f6rOkeW(tYxuuP, null, 0L, 3);
            TYxuuP tYxuuP322 = (TYxuuP) y40Var2.AAWjF6fH;
            y40Var2.AAWjF6fH = f6rOkeW;
            if (igWn7pu != null) {
            }
            NypfFTf = a9wpCYS4.NypfFTf();
            ss1Var2 = ss1Var;
            Object obj722 = NypfFTf;
            if (NypfFTf == ss1Var2) {
            }
            qbbdz = (QBBDZ) obj722;
            long currentTimeMillis22 = System.currentTimeMillis();
            if (!qbbdz.l844Z) {
            }
            qbbdz.ul9uLJUM = Long.valueOf(currentTimeMillis22);
            qbbdz.f6rOkeW(tYxuuP);
            NypfFTf2 = a9wpCYS4.NypfFTf();
            Object obj822 = NypfFTf2;
            if (NypfFTf2 == ss1Var2) {
            }
            final umLoksz umloksz322 = (umLoksz) obj822;
            NypfFTf3 = a9wpCYS4.NypfFTf();
            Object obj922 = NypfFTf3;
            if (NypfFTf3 == ss1Var2) {
            }
            final YvXqB7ZX yvXqB7ZX322 = (YvXqB7ZX) obj922;
            NypfFTf4 = a9wpCYS4.NypfFTf();
            Object obj1022 = NypfFTf4;
            if (NypfFTf4 == ss1Var2) {
            }
            final FfwSpBk ffwSpBk322 = (FfwSpBk) obj1022;
            fcjID4v fcjid4v822 = fcjid4v;
            ffwSpBk322.whjgU = fcjid4v822;
            ffwSpBk322.ezDzCv6 = jA4Hu6.v1apS;
            ffwSpBk322.ul9uLJUM = jA4Hu6;
            ffwSpBk322.l844Z.setValue(tYxuuP);
            ffwSpBk322.v1apS = new daAp3zg(j);
            ffwSpBk322.HFMOOd6dn = (MIeAzqgv) a9wpCYS4.QVd7WzeM(RyRPy.UgSSdblux);
            ffwSpBk322.pCMOplmOO = umloksz322;
            ffwSpBk322.AAWjF6fH = (K77fg) a9wpCYS4.QVd7WzeM(RyRPy.ETXmI);
            ffwSpBk322.QVd7WzeM = dhbmbeV5;
            ffwSpBk322.ETXmI.setValue(true);
            ffwSpBk322.yzolvGg.setValue(Boolean.valueOf(z2));
            a9wpCYS4.rinpGNjq6(1966776937);
            A92Mc a92Mc22 = k9asaxlaz2.f6rOkeW.QVd7WzeM;
            jKCVpB2J jkcvpb2j22 = D9KCYL56L.f6rOkeW;
            a9wpCYS4.rinpGNjq6(430530635);
            if (Build.VERSION.SDK_INT < 28) {
            }
            ffwSpBk322.ADIKda = j6Ksu1;
            a9wpCYS4.VqSO4Lt(z6);
            int i2322 = i19 & 7168;
            int i2422 = i19 & 57344;
            boolean ADIKda1022 = a9wpCYS4.ADIKda(jA4Hu6) | (i2322 == 2048) | (i2422 == 16384) | a9wpCYS4.ADIKda(cphdmv4);
            Ads_i8 = i7;
            boolean z1422 = ADIKda1022 | (Ads_i8 == 4);
            UI_i9 = (i19 & Token.DOT) ^ 48;
            if (UI_i9 > 32) {
            }
            i10 = Ads_i8;
            if ((i19 & 48) != 32) {
            }
            z7 = true;
            ADIKda2 = z1422 | z7 | a9wpCYS4.ADIKda(fcjid4v822) | a9wpCYS4.ADIKda(umloksz322) | a9wpCYS4.ADIKda(yvXqB7ZX322) | a9wpCYS4.ADIKda(ffwSpBk322);
            Object NypfFTf20222 = a9wpCYS4.NypfFTf();
            if (ADIKda2) {
            }
            a9wpCYS3 = a9wpCYS4;
            i11 = i19;
            ffcp12 = ffcp1;
            jA4Hu2 = jA4Hu6;
            adp1pn6eh = adp1pn6eh3;
            dhbmbeV = dhbmbeV5;
            i12 = i2422;
            i13 = i2322;
            ss1Var3 = ss1Var2;
            fcjid4v2 = fcjid4v822;
            vgWOo3NpF2 = vgWOo3NpF;
            cphdmv = cphdmv4;
            fz3a4Var2 = fz3a4Var;
            obj2 = new dLG4I() { // from class: qW5XRTh
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj11) {
                    Op8KtroR ul9uLJUM3;
                    EuNWYEeI euNWYEeI = (EuNWYEeI) obj11;
                    JA4Hu jA4Hu73 = JA4Hu.this;
                    boolean whjgU3 = jA4Hu73.whjgU();
                    boolean whjgU2222 = euNWYEeI.whjgU();
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (whjgU3 != whjgU2222) {
                        jA4Hu73.UgSSdblux.setValue(Boolean.valueOf(euNWYEeI.whjgU()));
                        boolean whjgU32 = jA4Hu73.whjgU();
                        TYxuuP tYxuuP4 = tYxuuP;
                        fcjID4v fcjid4v93 = fcjid4v2;
                        if (whjgU32 && z2) {
                            EffectDef_wUzRf.CaRhJh1(cphdmv, jA4Hu73, tYxuuP4, vgWOo3NpF2, fcjid4v93);
                        } else {
                            EffectDef_wUzRf.kYyJL6z(jA4Hu73);
                        }
                        if (euNWYEeI.whjgU() && (ul9uLJUM3 = jA4Hu73.ul9uLJUM()) != null) {
                            EffectDef_kpF3wsvz.udFZ2CUi(umloksz322, null, null, new PoseTrack_qenqFZ4(yvXqB7ZX322, tYxuuP4, jA4Hu73, ul9uLJUM3, fcjid4v93, (Skjdi) null, 3), 3);
                        }
                        if (!euNWYEeI.whjgU()) {
                            ffwSpBk322.HFMOOd6dn(null);
                        }
                    }
                    return rHta768t;
                }
            };
            yvXqB7ZX = yvXqB7ZX322;
            z8 = z2;
            umloksz = umloksz322;
            tYxuuP2 = tYxuuP;
            ffwSpBk322 = ffwSpBk322;
            a9wpCYS3.IlzY9q(obj2);
            Ag92vGOx1 ag92vGOx13222 = Ag92vGOx1.f6rOkeW;
            umLoksz umloksz4222 = umloksz;
            xxxBs8 AAWjF6fH2222 = androidx.compose.foundation.MediaCodec_X5PRUel.AAWjF6fH(androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx13222, dhbmbeV), (dLG4I) obj2), z8, fz3a4Var2);
            bcOBOeMNL nxY6Wnl222 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z8), a9wpCYS3);
            boolean HFMOOd6dn3222 = a9wpCYS3.HFMOOd6dn(nxY6Wnl222) | a9wpCYS3.ADIKda(jA4Hu2) | a9wpCYS3.ADIKda(cphdmv) | a9wpCYS3.ADIKda(ffwSpBk322);
            if (UI_i9 > 32) {
            }
            jA4Hu3 = jA4Hu2;
            if ((i11 & 48) != 32) {
            }
            z9 = true;
            z10 = HFMOOd6dn3222 | z9;
            Object NypfFTf212222 = a9wpCYS3.NypfFTf();
            if (z10) {
            }
            dhbmbeV2 = dhbmbeV;
            umloksz2 = umloksz4222;
            xxxbs82 = AAWjF6fH2222;
            fcjid4v3 = fcjid4v2;
            ag92vGOx1 = ag92vGOx13222;
            jA4Hu4 = jA4Hu3;
            qenqfz4 = new PoseTrack_qenqFZ4(jA4Hu4, nxY6Wnl222, cphdmv, ffwSpBk322, vgWOo3NpF2, (Skjdi) null, 2);
            bcoboemnl = nxY6Wnl222;
            cphdmv2 = cphdmv;
            a9wpCYS3.IlzY9q(qenqfz4);
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) qenqfz4, RHta768t.f6rOkeW);
            ADIKda3 = a9wpCYS3.ADIKda(jA4Hu4);
            NypfFTf5 = a9wpCYS3.NypfFTf();
            if (!ADIKda3) {
            }
            NypfFTf5 = new Net9bky9(jA4Hu4, 0);
            a9wpCYS3.IlzY9q(NypfFTf5);
            f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(ag92vGOx1, 8675309, new PoseTrack_ZCUPcB58w(7, (dLG4I) NypfFTf5));
            boolean ADIKda112222 = a9wpCYS3.ADIKda(jA4Hu4) | (i12 == 16384);
            int i252222 = i13;
            ADIKda4 = ADIKda112222 | (i252222 == 2048) | a9wpCYS3.ADIKda(fcjid4v3) | a9wpCYS3.ADIKda(ffwSpBk322);
            NypfFTf6 = a9wpCYS3.NypfFTf();
            if (ADIKda4) {
            }
            fcjid4v4 = fcjid4v3;
            xxxbs83 = f6rOkeW2;
            DhbmbeV dhbmbeV62222 = dhbmbeV2;
            RFi0NoM rFi0NoM2222 = new RFi0NoM(jA4Hu4, dhbmbeV62222, z2, ffwSpBk322, fcjid4v4);
            dhbmbeV3 = dhbmbeV62222;
            a9wpCYS3.IlzY9q(rFi0NoM2222);
            NypfFTf6 = rFi0NoM2222;
            if (z2) {
            }
            JFQRMx jFQRMx2222 = ffwSpBk322.nccOKIk2y;
            lxPYjShr lxpyjshr2222 = ffwSpBk322.u7AVZt5;
            xxxBs8 whjgU2222 = PoseTrack_xSvDYbMr.whjgU(JYycKj, jFQRMx2222, lxpyjshr2222, new PoseTrack_GHWJe(jFQRMx2222, lxpyjshr2222));
            PZeqD.f6rOkeW.getClass();
            xxxBs8 DeqBrqJkz2222 = Timeline_vOY1MgJ.DeqBrqJkz(whjgU2222, EffectDef_s4.wG8XtF);
            i14 = i10;
            ADIKda5 = a9wpCYS3.ADIKda(jA4Hu4) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
            NypfFTf7 = a9wpCYS3.NypfFTf();
            int i262222 = 6;
            if (!ADIKda5) {
            }
            NypfFTf7 = new f1nT5(i262222, jA4Hu4, tYxuuP2, fcjid4v4);
            a9wpCYS3.IlzY9q(NypfFTf7);
            xxxBs8 f6rOkeW42222 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf7);
            ADIKda6 = a9wpCYS3.ADIKda(jA4Hu4) | (i252222 == 2048) | a9wpCYS3.HFMOOd6dn(nBaEN2) | a9wpCYS3.ADIKda(ffwSpBk322) | (i14 == 4) | a9wpCYS3.ADIKda(fcjid4v4);
            NypfFTf8 = a9wpCYS3.NypfFTf();
            if (ADIKda6) {
            }
            i15 = 4;
            i16 = i14;
            fcjID4v fcjid4v92222 = fcjid4v4;
            sfPxGdN sfpxgdn2222 = new sfPxGdN(jA4Hu4, z2, nBaEN2, ffwSpBk322, tYxuuP2, fcjid4v92222);
            nBaEN = nBaEN2;
            fcjid4v4 = fcjid4v92222;
            a9wpCYS3.IlzY9q(sfpxgdn2222);
            NypfFTf8 = sfpxgdn2222;
            xxxBs8 ul9uLJUM2222 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx1, (dLG4I) NypfFTf8);
            JA4Hu jA4Hu72222 = jA4Hu4;
            ffwSpBk = ffwSpBk322;
            int i272222 = i15;
            cpHdmv cphdmv52222 = cphdmv2;
            CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier2222 = new CoreTextFieldSemanticsModifier(slcbs, tYxuuP, jA4Hu72222, z2, fcjid4v4, ffwSpBk, vgWOo3NpF, dhbmbeV3);
            jA4Hu5 = jA4Hu72222;
            if (!z2 && ((Boolean) ((OSk2R) nBaEN).ezDzCv6.getValue()).booleanValue() && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.efpUr.getValue()).f6rOkeW) && daAp3zg.ezDzCv6(((daAp3zg) jA4Hu5.wG8XtF.getValue()).f6rOkeW)) {
            }
            ADIKda7 = a9wpCYS3.ADIKda(ffwSpBk);
            NypfFTf9 = a9wpCYS3.NypfFTf();
            if (!ADIKda7) {
            }
            NypfFTf9 = new RIdNLSu(ffwSpBk, 0);
            a9wpCYS3.IlzY9q(NypfFTf9);
            EffectDef_wMIEmhTEE.pCMOplmOO(ffwSpBk, (dLG4I) NypfFTf9, a9wpCYS3);
            ADIKda8 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.ADIKda(cphdmv52222) | (i16 == i272222) | ((UI_i9 <= 32 && a9wpCYS3.HFMOOd6dn(vgWOo3NpF)) || (i11 & 48) == 32);
            NypfFTf10 = a9wpCYS3.NypfFTf();
            if (ADIKda8) {
            }
            UI_vCrHxP vcrhxp2222 = new UI_vCrHxP(jA4Hu5, cphdmv52222, tYxuuP, vgWOo3NpF, 4);
            vgWOo3NpF3 = vgWOo3NpF;
            a9wpCYS3.IlzY9q(vcrhxp2222);
            NypfFTf10 = vcrhxp2222;
            EffectDef_wMIEmhTEE.pCMOplmOO(vgWOo3NpF3, (dLG4I) NypfFTf10, a9wpCYS3);
            fcjID4v fcjid4v112222 = fcjid4v5;
            xxxBs8 JYycKj22222 = EffectDef_wMIEmhTEE.JYycKj(ag92vGOx1, new PoseTrack_L3lku(jA4Hu5, ffwSpBk, tYxuuP, true, i == 1, fcjid4v112222, qbbdz, jA4Hu5.v1apS, vgWOo3NpF3.l844Z));
            int i282222 = vgWOo3NpF3.ul9uLJUM;
            if (i282222 == 7) {
            }
            boolean booleanValue22222 = ((Boolean) bcoboemnl.getValue()).booleanValue();
            UI_aDP1pn6EH adp1pn6eh422222 = adp1pn6eh;
            pCMOplmOO = a9wpCYS3.pCMOplmOO(z11) | a9wpCYS3.ADIKda(adp1pn6eh422222);
            NypfFTf11 = a9wpCYS3.NypfFTf();
            if (!pCMOplmOO) {
            }
            NypfFTf11 = new B3boyOt(z11, adp1pn6eh422222, 0);
            a9wpCYS3.IlzY9q(NypfFTf11);
            xxxBs8 f6rOkeW522222 = androidx.compose.foundation.text.handwriting.MediaCodec_X5PRUel.f6rOkeW(booleanValue22222, z11, (OeH2scV0n) NypfFTf11);
            long j622222 = ((FLGa5) a9wpCYS3.QVd7WzeM(tgbPNfRi.f6rOkeW)).f6rOkeW;
            ADIKda9 = a9wpCYS3.ADIKda(jA4Hu5) | a9wpCYS3.UgSSdblux(j622222);
            NypfFTf12 = a9wpCYS3.NypfFTf();
            if (!ADIKda9) {
            }
            NypfFTf12 = new wBMUm(jA4Hu5, j622222, i272222);
            a9wpCYS3.IlzY9q(NypfFTf12);
            xxxBs8 l844Z222222 = androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.input.key.MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.text.input.internal.MediaCodec_X5PRUel.f6rOkeW(xxxbs8.l844Z(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf12)), adp1pn6eh422222, jA4Hu5, ffwSpBk).l844Z(f6rOkeW522222).l844Z(xxxbs82), new XEMW9VXbz(ffcp12, 18, jA4Hu5)), new XEMW9VXbz(jA4Hu5, true ? 1 : 0, ffwSpBk)).l844Z(JYycKj22222);
            xPzoRE xpzore322222 = xpzore;
            xxxBs8 f6rOkeW622222 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(EffectDef_wMIEmhTEE.JYycKj(l844Z222222, new PoseTrack_BrTaiNxp(xpzore322222, z2, fz3a4Var)).l844Z(DeqBrqJkz2222).l844Z(coreTextFieldSemanticsModifier2222), new lhl4S1Q4(0, jA4Hu5)), new PoseTrack_aKkBB3WU(ffwSpBk, 22, umloksz2));
            if (z2) {
            }
            if (z12) {
            }
            PoseTrack_A9wpCYS a9wpCYS522222 = a9wpCYS;
            HFMOOd6dn(f6rOkeW622222, ffwSpBk, EffectDef_ahYTF0COw.ABtCvv(-814563849, new DPio5u(gDlMcAC, jA4Hu5, k9asaxlaz, i2, i, xpzore322222, tYxuuP, sq1y4win, ag92vGOx12, f6rOkeW42222, ul9uLJUM2222, ag92vGOx1, yvXqB7ZX, ffwSpBk, z12, dlg4i2, fcjid4v112222, rIs4oPKOG3), a9wpCYS522222), a9wpCYS522222, 384);
            a9wpCYS2 = a9wpCYS522222;
        } else {
            a9wpCYS4.VIhQS3();
            a9wpCYS2 = a9wpCYS4;
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: YWobQ86
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1);
                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4);
                    EffectDef_wUzRf.UgSSdblux(TYxuuP.this, dlg4i, xxxbs8, k9asaxlaz, sq1y4win, dlg4i2, fz3a4Var, t6lqm57d, Ads_z, i, i2, vgWOo3NpF, xpHwyHLfo, z2, gDlMcAC, (PoseTrack_A9wpCYS) obj11, YjE2wtb22, YjE2wtb23);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static g2n78u6N2 UhKhm3qDn(PoseTrack_gUo9vfan guo9vfan) {
        Object obj;
        guo9vfan.getClass();
        List list = g2n78u6N2.ul9uLJUM;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((g2n78u6N2) obj).f6rOkeW == guo9vfan) {
                break;
            }
        }
        g2n78u6N2 g2n78u6n2 = (g2n78u6N2) obj;
        if (g2n78u6n2 != null) {
            return g2n78u6n2;
        }
        g2n78u6N2 g2n78u6n22 = new g2n78u6N2(guo9vfan);
        g2n78u6N2.ul9uLJUM = BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(list, Timeline_xc1.LjzdkTaiR(g2n78u6n22)), 4);
        return g2n78u6n22;
    }

    public static List VIhQS3(List list, xDn4fNikm xdn4fnikm, xYSOy xysoy) {
        VlqFMIt vlqFMIt;
        Throwable th;
        Throwable th2;
        list.getClass();
        xdn4fnikm.getClass();
        int i = xdn4fnikm.whjgU;
        xysoy.getClass();
        int i2 = xdn4fnikm.f6rOkeW;
        TIe1hOChq tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(list, i2);
        if (tIe1hOChq != null && (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(tIe1hOChq.f6rOkeW, i)) != null) {
            boolean Ads_z = (vlqFMIt.whjgU() || vlqFMIt.ezDzCv6()) ? false : true;
            int ordinal = xysoy.ordinal();
            Throwable th3 = null;
            int i3 = 2;
            int i4 = 10;
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    if (Ads_z) {
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                        int i5 = 0;
                        for (Object obj : list) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            TIe1hOChq tIe1hOChq2 = (TIe1hOChq) obj;
                            if (i5 == i2) {
                                List list2 = tIe1hOChq2.f6rOkeW;
                                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                int i7 = 0;
                                for (Object obj2 : list2) {
                                    int Ads_i8 = i7 + 1;
                                    if (i7 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    VlqFMIt vlqFMIt2 = (VlqFMIt) obj2;
                                    if (i7 == i) {
                                        vlqFMIt2 = vm8bbaTX(tIe1hOChq, i);
                                    }
                                    arrayList2.add(vlqFMIt2);
                                    i7 = Ads_i8;
                                }
                                tIe1hOChq2 = TIe1hOChq.f6rOkeW(tIe1hOChq2, arrayList2, false, 2);
                            }
                            arrayList.add(tIe1hOChq2);
                            i5 = i6;
                        }
                        return arrayList;
                    }
                } else {
                    if (Ads_z) {
                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                        int UI_i9 = 0;
                        for (Object obj3 : list) {
                            int i10 = UI_i9 + 1;
                            if (UI_i9 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            TIe1hOChq tIe1hOChq3 = (TIe1hOChq) obj3;
                            if (UI_i9 == i2) {
                                List list3 = tIe1hOChq3.f6rOkeW;
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                int i11 = 0;
                                for (Object obj4 : list3) {
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    VlqFMIt vlqFMIt3 = (VlqFMIt) obj4;
                                    if (i11 == i) {
                                        vlqFMIt3 = vm8bbaTX(tIe1hOChq, i);
                                    }
                                    arrayList4.add(vlqFMIt3);
                                    i11 = i12;
                                }
                                tIe1hOChq3 = TIe1hOChq.f6rOkeW(tIe1hOChq3, arrayList4, false, 2);
                            }
                            arrayList3.add(tIe1hOChq3);
                            UI_i9 = i10;
                        }
                        return arrayList3;
                    }
                    if (vlqFMIt.whjgU() && vlqFMIt.ezDzCv6() && !HyZdy(vlqFMIt)) {
                        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list, 10));
                        int i13 = 0;
                        for (Object obj5 : list) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                Throwable th4 = th3;
                                oq9Xze3p.Je7HgT();
                                throw th4;
                            }
                            TIe1hOChq tIe1hOChq4 = (TIe1hOChq) obj5;
                            if (i13 != i2) {
                                th = th3;
                            } else {
                                List list4 = tIe1hOChq4.f6rOkeW;
                                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list4, i4));
                                int i15 = 0;
                                for (Object obj6 : list4) {
                                    int i16 = i15 + 1;
                                    if (i15 < 0) {
                                        Throwable th5 = th3;
                                        oq9Xze3p.Je7HgT();
                                        throw th5;
                                    }
                                    VlqFMIt vlqFMIt4 = (VlqFMIt) obj6;
                                    if (i15 == i) {
                                        float f = vlqFMIt4.l844Z;
                                        float f2 = vlqFMIt4.UgSSdblux;
                                        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
                                        float f3 = vlqFMIt4.ezDzCv6;
                                        th2 = th3;
                                        float f4 = vlqFMIt4.ul9uLJUM;
                                        float sqrt2 = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                                        vlqFMIt4 = VlqFMIt.f6rOkeW(vlqFMIt4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((-vlqFMIt4.l844Z) / sqrt) * sqrt2, ((-f2) / sqrt) * sqrt2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.IMPORT);
                                    } else {
                                        th2 = th3;
                                    }
                                    arrayList6.add(vlqFMIt4);
                                    th3 = th2;
                                    i15 = i16;
                                    i3 = 2;
                                }
                                th = th3;
                                tIe1hOChq4 = TIe1hOChq.f6rOkeW(tIe1hOChq4, arrayList6, false, i3);
                            }
                            arrayList5.add(tIe1hOChq4);
                            th3 = th;
                            i13 = i14;
                            i3 = 2;
                            i4 = 10;
                        }
                        return arrayList5;
                    }
                }
            } else if (!Ads_z) {
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list, 10));
                int i17 = 0;
                for (Object obj7 : list) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    TIe1hOChq tIe1hOChq5 = (TIe1hOChq) obj7;
                    if (i17 == i2) {
                        List list5 = tIe1hOChq5.f6rOkeW;
                        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                        int i19 = 0;
                        for (Object obj8 : list5) {
                            int i20 = i19 + 1;
                            if (i19 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            VlqFMIt vlqFMIt5 = (VlqFMIt) obj8;
                            if (i19 == i) {
                                vlqFMIt5 = VlqFMIt.f6rOkeW(vlqFMIt5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 67);
                            }
                            arrayList8.add(vlqFMIt5);
                            i19 = i20;
                        }
                        tIe1hOChq5 = TIe1hOChq.f6rOkeW(tIe1hOChq5, arrayList8, false, 2);
                    }
                    arrayList7.add(tIe1hOChq5);
                    i17 = i18;
                }
                return arrayList7;
            }
        }
        return list;
    }

    public static DataModel_yluye VqSO4Lt(float[] fArr) {
        if (Math.abs(fArr[11] + 1.0f) > 0.001f || Math.abs(fArr[15]) > 0.001f) {
            return null;
        }
        float f = fArr[14];
        float f2 = fArr[10];
        float f3 = f / (f2 - 1.0f);
        float f4 = f / (f2 + 1.0f);
        if (Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE || f3 <= TimelineKeyframeEngine.ezDzCv6 || f4 <= f3) {
            return null;
        }
        return new DataModel_yluye(Float.valueOf(f3), Float.valueOf(f4));
    }

    public static final double WfEYtijf(BNXgTNQDH bNXgTNQDH, BNXgTNQDH bNXgTNQDH2, BNXgTNQDH bNXgTNQDH3) {
        double d = bNXgTNQDH2.f6rOkeW;
        double d2 = bNXgTNQDH.f6rOkeW;
        double d3 = bNXgTNQDH3.whjgU;
        double d4 = bNXgTNQDH.whjgU;
        return ((d3 - d4) * (d - d2)) - ((bNXgTNQDH3.f6rOkeW - d2) * (bNXgTNQDH2.whjgU - d4));
    }

    public static final float YjE2wtb2(Layout layout, int i, Paint paint) {
        float lineLeft = layout.getLineLeft(i);
        Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : VENXXb.f6rOkeW[paragraphAlignment.ordinal()]) == 1) {
            return v9PYFr2V.nccOKIk2y(layout.getWidth(), measureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - measureText) + Math.abs(lineLeft);
    }

    public static boolean efpUr(Context context, String str, boolean Ads_z) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int rDKpR1 = rDKpR1(context, str, "bool");
            if (rDKpR1 > 0) {
                return resources.getBoolean(rDKpR1);
            }
            int rDKpR12 = rDKpR1(context, str, "string");
            if (rDKpR12 > 0) {
                return Boolean.parseBoolean(context.getString(rDKpR12));
            }
        }
        return Ads_z;
    }

    public static final void f6rOkeW(xxxBs8 xxxbs8, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-932836462);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(xxxbs8, dlg4i));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new ZfMb4(xxxbs8, dlg4i, i);
        }
    }

    public static String j8bBm6Bc(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte Ads_b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = ADIKda;
            cArr[i2] = cArr2[(Ads_b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[Ads_b & 15];
        }
        return new String(cArr);
    }

    public static boolean jFnKp() {
        boolean BeCsUfuE = BeCsUfuE();
        String str = Build.TAGS;
        if ((BeCsUfuE || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !BeCsUfuE && new File("/system/xbin/Ads_su").exists();
        }
        return true;
    }

    public static final void kYyJL6z(JA4Hu jA4Hu) {
        IgWn7pu igWn7pu = jA4Hu.l844Z;
        if (igWn7pu != null) {
            jA4Hu.v1apS.invoke(TYxuuP.f6rOkeW((TYxuuP) jA4Hu.ul9uLJUM.AAWjF6fH, null, 0L, 3));
            cpHdmv cphdmv = igWn7pu.f6rOkeW;
            if (lwH0w.u7AVZt5(cphdmv.whjgU, igWn7pu, null)) {
                cphdmv.f6rOkeW.ul9uLJUM();
            }
        }
        jA4Hu.l844Z = null;
    }

    public static float lfEweIeJ(ArrayList arrayList, float[] fArr) {
        Float valueOf;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            H2ruV h2ruV = (H2ruV) it.next();
            h2ruV.getClass();
            float f = (fArr[2] * h2ruV.ezDzCv6) + (fArr[1] * h2ruV.whjgU) + (fArr[0] * h2ruV.f6rOkeW) + fArr[3];
            while (it.hasNext()) {
                H2ruV h2ruV2 = (H2ruV) it.next();
                h2ruV2.getClass();
                f = Math.max(f, (fArr[2] * h2ruV2.ezDzCv6) + (fArr[1] * h2ruV2.whjgU) + (fArr[0] * h2ruV2.f6rOkeW) + fArr[3]);
            }
            valueOf = Float.valueOf(f);
        } else {
            valueOf = null;
        }
        return Math.max(1.0f, valueOf != null ? valueOf.floatValue() : 1.0f);
    }

    public static final boolean nATouEU(double d, BNXgTNQDH bNXgTNQDH, BNXgTNQDH bNXgTNQDH2, BNXgTNQDH bNXgTNQDH3) {
        double WfEYtijf = WfEYtijf(bNXgTNQDH, bNXgTNQDH2, bNXgTNQDH3);
        double d2 = bNXgTNQDH.whjgU;
        double d3 = bNXgTNQDH.f6rOkeW;
        double d4 = bNXgTNQDH2.whjgU;
        double d5 = bNXgTNQDH2.f6rOkeW;
        if (Math.abs(WfEYtijf) > d) {
            return false;
        }
        double min = Math.min(d3, d5);
        double max = Math.max(d3, d5);
        double d6 = bNXgTNQDH3.f6rOkeW;
        if (min > d6 || d6 > max) {
            return false;
        }
        double min2 = Math.min(d2, d4);
        double max2 = Math.max(d2, d4);
        double d7 = bNXgTNQDH3.whjgU;
        return min2 <= d7 && d7 <= max2;
    }

    public static x2H0KUDb1 nRQYckxJL(ArrayList arrayList, H2ruV h2ruV, float[] fArr) {
        h2ruV.getClass();
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (fArr != null) {
            float max = Math.max(EffectDef_IbZHUkiv.EdgpIq(arrayList).ezDzCv6(), 1.0f) * 4.0f;
            float f = (fArr[2] * h2ruV.ezDzCv6) + (fArr[1] * h2ruV.whjgU) + (fArr[0] * h2ruV.f6rOkeW);
            if (f > 1.0E-4f) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    H2ruV h2ruV2 = (H2ruV) obj;
                    h2ruV2.getClass();
                    float f2 = (fArr[2] * h2ruV2.ezDzCv6) + (fArr[1] * h2ruV2.whjgU) + (fArr[0] * h2ruV2.f6rOkeW) + fArr[3];
                    if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                        arrayList2.add(h2ruV2.ezDzCv6(h2ruV.l844Z(Math.min(f2 / f, max))));
                    }
                }
            }
        }
        return EffectDef_IbZHUkiv.EdgpIq(arrayList2);
    }

    public static final int nccOKIk2y(int i, int[] iArr) {
        int i2 = i;
        while (true) {
            int i3 = iArr[i2];
            if (i3 == i2) {
                break;
            }
            i2 = i3;
        }
        while (true) {
            int i4 = iArr[i];
            if (i4 == i2) {
                return i2;
            }
            iArr[i] = i2;
            i = i4;
        }
    }

    public static ArrayList nxY6Wnl(AbstractCollection abstractCollection, long j) {
        if (j < 0) {
            j = 0;
        }
        ArrayList arrayList = new ArrayList(abstractCollection.size());
        Iterator it = BVWVeKmIb.kpJ6UDC(abstractCollection).iterator();
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            if (arrayList.isEmpty() || longValue - ((Number) BVWVeKmIb.Kw4VCW3(arrayList)).longValue() > j) {
                arrayList.add(Long.valueOf(longValue));
            }
        }
        return arrayList;
    }

    public static String oi1me3gJ(long j) {
        return u7AVZt5(j, 12884901888L) ? "Rgb" : u7AVZt5(j, 12884901889L) ? "Xyz" : u7AVZt5(j, 12884901890L) ? "Lab" : u7AVZt5(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final void pCMOplmOO(String str, ArrayList arrayList, PKZt48 pKZt48, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
        a9wpCYS2.tGbU5au(-308477904);
        int i2 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS2.ADIKda(arrayList) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(pKZt48) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 2048 : 1024;
        }
        int i3 = i2;
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), j, kw71SC.whjgU(12.0f)), 12.0f, 10.0f);
            uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), ncUaWNd, a9wpCYS2, 6);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j2, a9wpCYS2, ((i3 >> 6) & 14) | 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
            int i4 = 2;
            PoseTrack_SOH0xex.whjgU(str, null, j2, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.rinpGNjq6(-296328113);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                int i6 = i5 + 1;
                rZajfrK rzajfrk = (rZajfrK) arrayList.get(i5);
                xxxBs8 AAWjF6fH2 = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 18.0f, TimelineKeyframeEngine.ezDzCv6, i4);
                uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS2, 0);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, AAWjF6fH2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                int i7 = size;
                PoseTrack_SOH0xex.whjgU(rzajfrk.whjgU, null, XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                a9wpCYS2 = a9wpCYS;
                String str2 = rzajfrk.ezDzCv6;
                if (str2 == null) {
                    str2 = null;
                } else {
                    Integer num = rzajfrk.ul9uLJUM;
                    if (num != null) {
                        str2 = str2 + ":" + num;
                    }
                }
                if (str2 != null) {
                    a9wpCYS2.rinpGNjq6(-1897023635);
                    PoseTrack_SOH0xex.whjgU(str2, null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS2 = a9wpCYS;
                    Ads_z = false;
                } else {
                    Ads_z = false;
                    a9wpCYS2.rinpGNjq6(-1909716585);
                }
                a9wpCYS2.VqSO4Lt(Ads_z);
                a9wpCYS2.VqSO4Lt(true);
                i5 = i6;
                size = i7;
                i4 = 2;
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new qUgb17jm(str, arrayList, pKZt48, j, j2, i, 1);
        }
    }

    public static void qLct9R1Ik(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int rDKpR1(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i);
                if (AuthConfig.PLATFORM.equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    public static final boolean rGxYDgGQl(G47j96X g47j96X, float f, float f2) {
        float f3 = g47j96X.f6rOkeW;
        if (f > g47j96X.ezDzCv6 || f3 > f) {
            return false;
        }
        return f2 <= g47j96X.ul9uLJUM && g47j96X.whjgU <= f2;
    }

    public static String rinpGNjq6(FileInputStream fileInputStream) {
        Scanner useDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        try {
            String next = useDelimiter.hasNext() ? useDelimiter.next() : "";
            useDelimiter.close();
            return next;
        } catch (Throwable th) {
            if (useDelimiter != null) {
                try {
                    useDelimiter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static float[] rj2oTU(xKk1A xkk1a) {
        int i = xkk1a.ul9uLJUM;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(xkk1a.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f) * (((i >>> 24) & 255) / 255.0f);
        return new float[]{(((i >> 16) & 255) / 255.0f) * j8bBm6Bc, (((i >> 8) & 255) / 255.0f) * j8bBm6Bc, ((i & 255) / 255.0f) * j8bBm6Bc, j8bBm6Bc};
    }

    public static List tGbU5au(List list, float f, float f2) {
        list.getClass();
        if (f == TimelineKeyframeEngine.ezDzCv6 && f2 == TimelineKeyframeEngine.ezDzCv6) {
            return list;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it.next();
            List<VlqFMIt> list2 = tIe1hOChq.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            for (VlqFMIt vlqFMIt : list2) {
                arrayList2.add(VlqFMIt.f6rOkeW(vlqFMIt, vlqFMIt.f6rOkeW + f, vlqFMIt.whjgU + f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.BREAK));
            }
            arrayList.add(TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2));
        }
        return arrayList;
    }

    public static final boolean u7AVZt5(long j, long j2) {
        return j == j2;
    }

    public static ArrayList udFZ2CUi(List list, xDn4fNikm xdn4fnikm, float f, float f2) {
        list.getClass();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            if (i == xdn4fnikm.f6rOkeW) {
                List list2 = tIe1hOChq.f6rOkeW;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                int i3 = 0;
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    VlqFMIt vlqFMIt = (VlqFMIt) obj2;
                    if (i3 == xdn4fnikm.whjgU) {
                        vlqFMIt = VlqFMIt.f6rOkeW(vlqFMIt, vlqFMIt.f6rOkeW + f, vlqFMIt.whjgU + f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.BREAK);
                    }
                    arrayList2.add(vlqFMIt);
                    i3 = i4;
                }
                tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, arrayList2, false, 2);
            }
            arrayList.add(tIe1hOChq);
            i = i2;
        }
        return arrayList;
    }

    public static ArrayList v1apS(List list, xDn4fNikm xdn4fnikm) {
        list.getClass();
        xdn4fnikm.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            TIe1hOChq tIe1hOChq = null;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq2 = (TIe1hOChq) obj;
            if (i != xdn4fnikm.f6rOkeW) {
                tIe1hOChq = tIe1hOChq2;
            } else {
                List list2 = tIe1hOChq2.f6rOkeW;
                ArrayList arrayList2 = new ArrayList();
                int i3 = 0;
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    if (i3 != xdn4fnikm.whjgU) {
                        arrayList2.add(obj2);
                    }
                    i3 = i4;
                }
                if (!arrayList2.isEmpty()) {
                    tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq2, arrayList2, false, 2);
                }
            }
            if (tIe1hOChq != null) {
                arrayList.add(tIe1hOChq);
            }
            i = i2;
        }
        return arrayList;
    }

    public static VlqFMIt vm8bbaTX(TIe1hOChq tIe1hOChq, int i) {
        float f;
        boolean Ads_z = tIe1hOChq.whjgU;
        List list = tIe1hOChq.f6rOkeW;
        VlqFMIt vlqFMIt = (VlqFMIt) list.get(i);
        int size = list.size();
        VlqFMIt vlqFMIt2 = null;
        VlqFMIt vlqFMIt3 = i > 0 ? (VlqFMIt) list.get(i - 1) : (!Ads_z || size <= 1) ? null : (VlqFMIt) list.get(size - 1);
        if (i < size - 1) {
            vlqFMIt2 = (VlqFMIt) list.get(i + 1);
        } else if (Ads_z && size > 1) {
            vlqFMIt2 = (VlqFMIt) list.get(0);
        }
        if (vlqFMIt3 != null || vlqFMIt2 != null) {
            float f2 = (vlqFMIt2 != null ? vlqFMIt2.f6rOkeW : vlqFMIt.f6rOkeW) - (vlqFMIt3 != null ? vlqFMIt3.f6rOkeW : vlqFMIt.f6rOkeW);
            float f3 = (vlqFMIt2 != null ? vlqFMIt2.whjgU : vlqFMIt.whjgU) - (vlqFMIt3 != null ? vlqFMIt3.whjgU : vlqFMIt.whjgU);
            float sqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
            if (sqrt > 1.0E-4f) {
                float f4 = f2 / sqrt;
                float f5 = f3 / sqrt;
                float f6 = TimelineKeyframeEngine.ezDzCv6;
                if (vlqFMIt2 != null) {
                    float UI_f7 = vlqFMIt.f6rOkeW;
                    float f8 = vlqFMIt.whjgU;
                    float Ads_f9 = vlqFMIt2.f6rOkeW - UI_f7;
                    float f10 = vlqFMIt2.whjgU - f8;
                    f = ((float) Math.sqrt((f10 * f10) + (Ads_f9 * Ads_f9))) / 3.0f;
                } else {
                    f = 0.0f;
                }
                if (vlqFMIt3 != null) {
                    float f11 = vlqFMIt.f6rOkeW;
                    float f12 = vlqFMIt.whjgU;
                    float f13 = vlqFMIt3.f6rOkeW - f11;
                    float f14 = vlqFMIt3.whjgU - f12;
                    f6 = ((float) Math.sqrt((f14 * f14) + (f13 * f13))) / 3.0f;
                }
                return VlqFMIt.f6rOkeW(vlqFMIt, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (-f4) * f6, (-f5) * f6, f4 * f, f5 * f, null, 67);
            }
        }
        return vlqFMIt;
    }

    public static oc864eBag vnhhF08tq(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n) {
        guo9vfan.getClass();
        oeH2scV0n.getClass();
        vIMA6 vima6 = guo9vfan.v1apS;
        if (vima6 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        gUgBW1mY gugbw1my = LIjGp.f6rOkeW;
        Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(vima6, 20, oeH2scV0n);
        vIMA6 ezDzCv6 = vima6.ezDzCv6();
        float f = vima6.ul9uLJUM;
        float f2 = vima6.l844Z;
        oc864eBag f6rOkeW = LIjGp.f6rOkeW(new qFHqO44H(ezDzCv6, Math.max(f, 2.0f * f2), f2), vima6.VqSO4Lt * 24, d7qc5z58);
        if (f6rOkeW != null) {
            return f6rOkeW;
        }
        throw new ryLm9ErVE(ODAl9zR2E.ADIKda, null, new VF0DVqz("shape_without_ink", null, null), 2);
    }

    public static final void w1oFEcp8(JA4Hu jA4Hu, TYxuuP tYxuuP, fcjID4v fcjid4v) {
        pXEiAqk kYyJL6z2 = Graphics_eUIIUBuip.kYyJL6z();
        dLG4I l844Z = kYyJL6z2 != null ? kYyJL6z2.l844Z() : null;
        pXEiAqk u7AVZt52 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z2);
        try {
            Op8KtroR ul9uLJUM = jA4Hu.ul9uLJUM();
            if (ul9uLJUM == null) {
                return;
            }
            IgWn7pu igWn7pu = jA4Hu.l844Z;
            if (igWn7pu == null) {
                return;
            }
            HCC68jVF ezDzCv6 = jA4Hu.ezDzCv6();
            if (ezDzCv6 == null) {
                return;
            }
            EffectDef_QiFiuoIc.pCMOplmOO(tYxuuP, jA4Hu.f6rOkeW, ul9uLJUM.f6rOkeW, ezDzCv6, igWn7pu, jA4Hu.whjgU(), fcjid4v);
        } finally {
            Graphics_eUIIUBuip.efpUr(kYyJL6z2, u7AVZt52, l844Z);
        }
    }

    public static final float wDcZsq(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
        if (layout.getEllipsisCount(i) <= 0) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? VENXXb.f6rOkeW[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int wG8XtF() {
        boolean BeCsUfuE = BeCsUfuE();
        ?? r0 = BeCsUfuE;
        if (jFnKp()) {
            r0 = (BeCsUfuE ? 1 : 0) | 2;
        }
        return (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? r0 | 4 : r0;
    }

    public static float wZgCypW(ArrayList arrayList) {
        return arrayList.isEmpty() ? TimelineKeyframeEngine.ezDzCv6 : -EffectDef_IbZHUkiv.EdgpIq(arrayList).whjgU().ezDzCv6;
    }

    public static final float yzolvGg(float f, float[] fArr) {
        return fArr[(int) ((fArr.length - 1) * f)];
    }

    public abstract int EdgpIq(int i);

    public abstract int NypfFTf(int i);

    @Override // defpackage.JNul2WDn
    public int ezDzCv6(int i) {
        int EdgpIq = EdgpIq(i);
        if (EdgpIq == -1 || EdgpIq(EdgpIq) == -1) {
            return -1;
        }
        return EdgpIq;
    }

    @Override // defpackage.JNul2WDn
    public int l844Z(int i) {
        return NypfFTf(i);
    }

    @Override // defpackage.JNul2WDn
    public int ul9uLJUM(int i) {
        return EdgpIq(i);
    }

    @Override // defpackage.JNul2WDn
    public int whjgU(int i) {
        int NypfFTf = NypfFTf(i);
        if (NypfFTf == -1 || NypfFTf(NypfFTf) == -1) {
            return -1;
        }
        return NypfFTf;
    }
}
