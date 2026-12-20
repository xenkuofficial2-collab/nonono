package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.MoveStyleSettingsCompose;
import com.alluka.keyflawx.ui.ThemeColorSettingsCompose;
import java.Ads_io.File;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_BglaSBzKQ {
    public static PKZt48 ezDzCv6;
    public static PKZt48 f6rOkeW;
    public static PKZt48 whjgU;

    public static final void AAWjF6fH(OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        Object qTFpCLH;
        boolean Ads_z;
        bcOBOeMNL bcoboemnl;
        Object qTFpCLH2;
        Object qTFpCLH3;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-467363763);
        int i2 = i | 3072;
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            final Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = new RbHtkTk();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final RbHtkTk rbHtkTk = (RbHtkTk) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final umLoksz umloksz = (umLoksz) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj) {
                context.getClass();
                File file = new File(context.getFilesDir(), "crash.log");
                if (!file.exists() || file.length() <= 0) {
                    file = null;
                }
                if (file != null) {
                    try {
                        qTFpCLH2 = GQ54eJClC.RB9Whqf(file);
                    } catch (Throwable th) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                        qTFpCLH2 = null;
                    }
                    NypfFTf4 = (String) qTFpCLH2;
                } else {
                    NypfFTf4 = null;
                }
                if (NypfFTf4 == null) {
                    File file2 = new File(context.getFilesDir(), "crash-dismissed.log");
                    if (!file2.exists() || file2.length() <= 0) {
                        file2 = null;
                    }
                    if (file2 != null) {
                        try {
                            qTFpCLH3 = GQ54eJClC.RB9Whqf(file2);
                        } catch (Throwable th2) {
                            qTFpCLH3 = new DataModel_QTFpCLH(th2);
                        }
                        r12 = (String) (qTFpCLH3 instanceof DataModel_QTFpCLH ? null : qTFpCLH3);
                    }
                    NypfFTf4 = r12;
                }
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            final String str = (String) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj) {
                NypfFTf5 = Graphics_k91.u7AVZt5(context, false);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            String str2 = (String) NypfFTf5;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == obj) {
                NypfFTf6 = EffectDef_r20.VIhQS3();
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            final String str3 = (String) NypfFTf6;
            final bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (NypfFTf7 == obj) {
                try {
                    context.getClass();
                    qTFpCLH = Boolean.valueOf(((rs1) ((l32) MLInfer_uJAF4F.wZgCypW(context).VqSO4Lt).ul9uLJUM()).whjgU() == 3);
                } catch (Throwable th3) {
                    qTFpCLH = new DataModel_QTFpCLH(th3);
                }
                Object obj2 = Boolean.FALSE;
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = obj2;
                }
                NypfFTf7 = (Boolean) qTFpCLH;
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            final boolean booleanValue = ((Boolean) NypfFTf7).booleanValue();
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (NypfFTf8 == obj) {
                NypfFTf8 = new GLRender_yfKa3Cq9(29, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf8);
            }
            EffectDef_q6Jrxn.whjgU(false, (OeH2scV0n) NypfFTf8, a9wpCYS, 0, 1);
            long j = XcKdE5p6S.ADIKda;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(1471847177, new CxhWm2f8(clntcv2m, oeH2scV0n, 21, Ads_b), a9wpCYS);
            PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(1810134727, new OSNtiTMrU(rbHtkTk, 4), a9wpCYS);
            PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(-465357090, new GDlMcAC() { // from class: pIaXkquPw
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    zFzmRRpJ zfzmrrpj = (zFzmRRpJ) obj3;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    zfzmrrpj.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(zfzmrrpj) ? 4 : 2;
                    }
                    byte b2 = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(MediaCodec_X5PRUel.yzolvGg(K1RHrz.ezDzCv6, zfzmrrpj), PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 16.0f, 12.0f);
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(20.0f, true, new EffectDef_bnwYWoiN(3, b2)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                        clnTCv2M clntcv2m2 = clnTCv2M.this;
                        EffectDef_BglaSBzKQ.QVd7WzeM(clntcv2m2.MuLSpKL(), EffectDef_ahYTF0COw.ABtCvv(-1643816966, new PoseTrack_WLp6fUXV(clntcv2m2, oeH2scV0n2, wZgCypW), a9wpCYS2), a9wpCYS2, 48);
                        EffectDef_BglaSBzKQ.UgSSdblux(0, a9wpCYS2);
                        EffectDef_BglaSBzKQ.l844Z(0, a9wpCYS2);
                        EffectDef_BglaSBzKQ.ADIKda(oeH2scV0n3, a9wpCYS2, 0);
                        String l75x03Txs = clntcv2m2.l75x03Txs();
                        boolean z2 = booleanValue;
                        Context context2 = context;
                        EffectDef_BglaSBzKQ.QVd7WzeM(l75x03Txs, EffectDef_ahYTF0COw.ABtCvv(-1077581967, new PoseTrack_wciieALH(clntcv2m2, z2, context2), a9wpCYS2), a9wpCYS2, 48);
                        EffectDef_BglaSBzKQ.QVd7WzeM(clntcv2m2.kyXxlUc8(), EffectDef_ahYTF0COw.ABtCvv(-429354510, new Graphics_aQLJ5IA(clntcv2m2, str3, context2, umloksz, rbHtkTk), a9wpCYS2), a9wpCYS2, 48);
                        EffectDef_BglaSBzKQ.QVd7WzeM(clntcv2m2.Ionr5(), EffectDef_ahYTF0COw.ABtCvv(218872947, new PoseTrack_DVVBRCex(clntcv2m2, str, context2, bcoboemnl2, 7), a9wpCYS2), a9wpCYS2, 48);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(Ag92vGOx1.f6rOkeW, 8.0f));
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            EffectDef_kkE67MZZm.ezDzCv6(ag92vGOx1, ABtCvv, null, ABtCvv2, null, 0, j, 0L, null, ABtCvv3, a9wpCYS, 806882358, 436);
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(1057570282);
                Object NypfFTf9 = a9wpCYS.NypfFTf();
                int i3 = 19;
                if (NypfFTf9 == obj) {
                    bcoboemnl = bcoboemnl2;
                    NypfFTf9 = new WLwdfdEN(bcoboemnl, i3);
                    a9wpCYS.IlzY9q(NypfFTf9);
                } else {
                    bcoboemnl = bcoboemnl2;
                }
                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf9;
                boolean ADIKda = a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(clntcv2m);
                Object NypfFTf10 = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf10 == obj) {
                    NypfFTf10 = new EffectDef_yTfyK(i3, context, clntcv2m, bcoboemnl);
                    a9wpCYS.IlzY9q(NypfFTf10);
                }
                EffectDef_b7.UgSSdblux(str2, oeH2scV0n4, (GDlMcAC) NypfFTf10, a9wpCYS, 54);
                Ads_z = false;
            } else {
                Ads_z = false;
                a9wpCYS.rinpGNjq6(1047347381);
            }
            a9wpCYS.VqSO4Lt(Ads_z);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(oeH2scV0n, oeH2scV0n2, oeH2scV0n3, xxxbs82, i, 27);
        }
    }

    public static final void ADIKda(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1505585720);
        int i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            t1WXl4G.whjgU.f6rOkeW.getClass();
            QVd7WzeM(clntcv2m.uAs0Syy(), EffectDef_ahYTF0COw.ABtCvv(450049518, new PoseTrack_WLp6fUXV(oeH2scV0n, clntcv2m, EffectDef_lpDEzQ097.wZgCypW(Timeline_EckHGY.ul9uLJUM, a9wpCYS)), a9wpCYS), a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new N21sYh(oeH2scV0n, i, 5);
        }
    }

    public static final DataModel_yluye BeCsUfuE(String str, List list) {
        list.getClass();
        str.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) it.next()).f6rOkeW, str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) list.get(i);
        Timeline_xsf5Ve8AE ezDzCv62 = Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, EffectDef_yk.UhKhm3qDn(), v1apS(xsf5ve8ae.whjgU, list), null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4, 65535);
        int i2 = i + 1;
        return new DataModel_yluye(BVWVeKmIb.UwABhz(BVWVeKmIb.ICM9sxe(list, i2), BVWVeKmIb.Iae6nVod2(BVWVeKmIb.tDwmhV29(list, i2), ezDzCv62)), ezDzCv62);
    }

    public static boolean DeqBrqJkz(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0488, code lost:
    
        if (r3 == r2) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x054c, code lost:
    
        if (r3 == r2) goto L211;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(final PoseTrack_jmuqr jmuqrVar, final WGVkoH wGVkoH, final nyPG7 nypg7, final float f, final boolean Ads_z, final boolean z2, final boolean z3, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final OeH2scV0n oeH2scV0n5, final OeH2scV0n oeH2scV0n6, final OeH2scV0n oeH2scV0n7, final dLG4I dlg4i2, final boolean Ads_z4, final dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        boolean z5;
        HZG6iE9 hZG6iE9;
        d1j8kzvbl d1j8kzvblVar;
        boolean z6;
        ss1 ss1Var;
        ss1 ss1Var2;
        Object obj;
        ?? r15;
        boolean z7;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        jmuqrVar.getClass();
        wGVkoH.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        dlg4i.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        oeH2scV0n5.getClass();
        oeH2scV0n6.getClass();
        oeH2scV0n7.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        a9wpCYS2.tGbU5au(1382278926);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(wGVkoH) ? 32 : 16;
        }
        int i3 = i & 384;
        int i4 = Token.CATCH;
        if (i3 == 0) {
            i2 |= a9wpCYS2.ADIKda(nypg7) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ul9uLJUM(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z5 = Ads_z;
            i2 |= a9wpCYS2.pCMOplmOO(z5) ? 16384 : 8192;
        } else {
            z5 = Ads_z;
        }
        int i5 = i & 196608;
        int i6 = Parser.ARGC_LIMIT;
        if (i5 == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 536870912 : 268435456;
        }
        int i7 = i2;
        int Ads_i8 = (a9wpCYS2.ADIKda(oeH2scV0n3) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n4) ? 32 : 16);
        if (a9wpCYS2.ADIKda(oeH2scV0n5)) {
            i4 = 256;
        }
        int UI_i9 = Ads_i8 | i4 | (a9wpCYS2.ADIKda(oeH2scV0n6) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n7) ? 16384 : 8192);
        if (a9wpCYS2.ADIKda(dlg4i2)) {
            i6 = 131072;
        }
        int i10 = UI_i9 | i6 | (a9wpCYS2.pCMOplmOO(Ads_z4) ? 1048576 : 524288) | (a9wpCYS2.ADIKda(dlg4i3) ? 8388608 : 4194304);
        if (a9wpCYS2.EdgpIq(i7 & 1, ((i7 & 306783379) == 306783378 && (4793491 & i10) == 4793490) ? false : true)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(nypg7 != null ? nypg7.pCMOplmOO : null) | a9wpCYS2.pCMOplmOO(nypg7 == null);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var3 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var3) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf((nypg7 != null ? nypg7.pCMOplmOO : null) != null));
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (z2 && !(wGVkoH instanceof Qr78hTiLm)) {
                a9wpCYS2.rinpGNjq6(-673596833);
                PoseTrack_SOH0xex.whjgU(clntcv2m.a1ONs04vw(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                if (z3) {
                    r15 = 0;
                    a9wpCYS.rinpGNjq6(-677672620);
                } else {
                    a9wpCYS.rinpGNjq6(1225200429);
                    r15 = 0;
                    HFMOOd6dn(clntcv2m.JN3AEsbZ(), a9wpCYS, 0);
                }
                a9wpCYS.VqSO4Lt(r15);
                xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, r15));
                xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(xckivj, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                String fj6lJKQ = clntcv2m.fj6lJKQ();
                if (1.0f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                EffectDef_vg0.ETXmI(fj6lJKQ, false, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), oeH2scV0n7, a9wpCYS, ((i10 >> 3) & 7168) | 48, 0);
                PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
                if (z3) {
                    a9wpCYS3.rinpGNjq6(-2005858746);
                    String o0BzguZfK = clntcv2m.o0BzguZfK();
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    EffectDef_vg0.ETXmI(o0BzguZfK, true, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), oeH2scV0n6, a9wpCYS, (i10 & 7168) | 48, 0);
                    a9wpCYS3 = a9wpCYS;
                    z7 = false;
                } else {
                    z7 = false;
                    a9wpCYS3.rinpGNjq6(-2056519947);
                }
                a9wpCYS3.VqSO4Lt(z7);
                a9wpCYS3.VqSO4Lt(true);
                a9wpCYS3.VqSO4Lt(z7);
                d1j8kzvbl v1apS = a9wpCYS3.v1apS();
                if (v1apS != null) {
                    final int i11 = 1;
                    final boolean z8 = z5;
                    hZG6iE9 = new HZG6iE9() { // from class: K74X5xp
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i12 = i11;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i13 = i;
                            switch (i12) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i13 | 1);
                                    EffectDef_BglaSBzKQ.ETXmI(jmuqrVar, wGVkoH, nypg7, f, z8, z2, z3, oeH2scV0n, oeH2scV0n2, dlg4i, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, oeH2scV0n7, dlg4i2, Ads_z4, dlg4i3, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i13 | 1);
                                    EffectDef_BglaSBzKQ.ETXmI(jmuqrVar, wGVkoH, nypg7, f, z8, z2, z3, oeH2scV0n, oeH2scV0n2, dlg4i, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, oeH2scV0n7, dlg4i2, Ads_z4, dlg4i3, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    d1j8kzvblVar = v1apS;
                    d1j8kzvblVar.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            a9wpCYS2.rinpGNjq6(-677672620);
            a9wpCYS2.VqSO4Lt(false);
            if (wGVkoH instanceof Qr78hTiLm) {
                a9wpCYS2.rinpGNjq6(-673042212);
                PoseTrack_SOH0xex.whjgU(clntcv2m.UkA3C7b(EffectDef_p54LN8d.Nz1TwXGk((int) (((Qr78hTiLm) wGVkoH).whjgU * 100.0f), 0, 100)), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                long j = XcKdE5p6S.LjzdkTaiR;
                long j2 = XcKdE5p6S.O6GpiiET;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                boolean z9 = (i7 & Token.DOT) == 32;
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (z9 || NypfFTf2 == ss1Var3) {
                    i8rzDs6jP i8rzds6jp = new i8rzDs6jP(wGVkoH, 1);
                    a9wpCYS.IlzY9q(i8rzds6jp);
                    obj = i8rzds6jp;
                } else {
                    obj = NypfFTf2;
                }
                PoseTrack_pRyIHDHp.ezDzCv6((OeH2scV0n) obj, UgSSdblux2, j, j2, 0, TimelineKeyframeEngine.ezDzCv6, null, a9wpCYS, 3504, Token.DOT);
                EffectDef_vg0.ETXmI(clntcv2m.fj6lJKQ(), false, null, oeH2scV0n2, a9wpCYS, ((i7 >> 15) & 7168) | 48, 4);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                boolean z10 = true;
                if (wGVkoH instanceof oBVjY) {
                    a9wpCYS2.rinpGNjq6(-672482724);
                    PoseTrack_SOH0xex.whjgU(((oBVjY) wGVkoH).f6rOkeW, null, XcKdE5p6S.efpUr, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS2 = a9wpCYS;
                    boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn2) {
                        ss1Var2 = ss1Var3;
                    } else {
                        ss1Var2 = ss1Var3;
                    }
                    NypfFTf3 = new WLwdfdEN(bcoboemnl, 27);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                    OeH2scV0n oeH2scV0n8 = (OeH2scV0n) NypfFTf3;
                    boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                    Object NypfFTf4 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn3 || NypfFTf4 == ss1Var2) {
                        NypfFTf4 = new WLwdfdEN(bcoboemnl, 28);
                        a9wpCYS2.IlzY9q(NypfFTf4);
                    }
                    wZgCypW(0, a9wpCYS2, oeH2scV0n8, (OeH2scV0n) NypfFTf4, booleanValue);
                    LyrUgTu(((i7 >> 18) & Token.DOT) | (i10 & 896), a9wpCYS2, oeH2scV0n, oeH2scV0n5, ((Boolean) bcoboemnl.getValue()).booleanValue());
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    boolean z11 = false;
                    if (!wGVkoH.equals(QN0A0bX.f6rOkeW)) {
                        throw lwH0w.UgSSdblux(1225214423, a9wpCYS2, false);
                    }
                    a9wpCYS2.rinpGNjq6(1225243402);
                    if (nypg7 == null) {
                        a9wpCYS2.rinpGNjq6(-672150187);
                        PoseTrack_SOH0xex.whjgU(clntcv2m.TxycDRdE(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        a9wpCYS2 = a9wpCYS;
                        boolean booleanValue2 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn4) {
                            ss1Var = ss1Var3;
                        } else {
                            ss1Var = ss1Var3;
                        }
                        NypfFTf5 = new WLwdfdEN(bcoboemnl, 29);
                        a9wpCYS2.IlzY9q(NypfFTf5);
                        OeH2scV0n oeH2scV0n9 = (OeH2scV0n) NypfFTf5;
                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn5 || NypfFTf6 == ss1Var) {
                            z11 = false;
                            NypfFTf6 = new Qblxt(bcoboemnl, false ? 1 : 0);
                            a9wpCYS2.IlzY9q(NypfFTf6);
                        } else {
                            z11 = false;
                        }
                        wZgCypW(z11 ? 1 : 0, a9wpCYS2, oeH2scV0n9, (OeH2scV0n) NypfFTf6, booleanValue2);
                        LyrUgTu(((i7 >> 18) & Token.DOT) | (i10 & 896), a9wpCYS2, oeH2scV0n, oeH2scV0n5, ((Boolean) bcoboemnl.getValue()).booleanValue());
                        a9wpCYS2.VqSO4Lt(z11);
                    } else if (nypg7.ADIKda) {
                        a9wpCYS2.rinpGNjq6(-671844496);
                        if ((i10 & 458752) != 131072) {
                            z10 = false;
                        }
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        if (z10 || NypfFTf7 == ss1Var3) {
                            NypfFTf7 = new D8TBvZC(dlg4i2, 0);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        whjgU(jmuqrVar, (OeH2scV0n) NypfFTf7, a9wpCYS2, i7 & 14);
                        a9wpCYS2.VqSO4Lt(false);
                    } else {
                        a9wpCYS2.rinpGNjq6(-671763307);
                        boolean booleanValue3 = ((Boolean) bcoboemnl.getValue()).booleanValue();
                        boolean HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn6 || NypfFTf8 == ss1Var3) {
                            NypfFTf8 = new LuV0X(bcoboemnl, 25);
                            a9wpCYS2.IlzY9q(NypfFTf8);
                        }
                        dLG4I dlg4i4 = (dLG4I) NypfFTf8;
                        boolean z12 = (i10 & 458752) == 131072;
                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                        if (z12 || NypfFTf9 == ss1Var3) {
                            NypfFTf9 = new D8TBvZC(dlg4i2, 1);
                            a9wpCYS2.IlzY9q(NypfFTf9);
                        }
                        int i12 = i7 >> 3;
                        int i13 = (i7 & 14) | (i12 & Token.DOT) | (i12 & 896) | (i12 & 7168) | ((i10 << 15) & 3670016) | ((i7 >> 6) & 29360128) | ((i10 << 24) & 234881024) | ((i10 << 21) & 1879048192);
                        int i14 = i10 >> 12;
                        yzolvGg(jmuqrVar, nypg7, f, Ads_z, booleanValue3, dlg4i4, oeH2scV0n4, dlg4i, oeH2scV0n3, oeH2scV0n5, oeH2scV0n, (OeH2scV0n) NypfFTf9, Ads_z4, dlg4i3, a9wpCYS2, i13, ((i7 >> 21) & 14) | (i14 & 896) | (i14 & 7168));
                        z6 = false;
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(z6);
                    }
                    z6 = z11;
                    a9wpCYS2.VqSO4Lt(z6);
                }
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            final int i15 = 0;
            hZG6iE9 = new HZG6iE9() { // from class: K74X5xp
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    int i122 = i15;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i132 = i;
                    switch (i122) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i132 | 1);
                            EffectDef_BglaSBzKQ.ETXmI(jmuqrVar, wGVkoH, nypg7, f, Ads_z, z2, z3, oeH2scV0n, oeH2scV0n2, dlg4i, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, oeH2scV0n7, dlg4i2, Ads_z4, dlg4i3, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i132 | 1);
                            EffectDef_BglaSBzKQ.ETXmI(jmuqrVar, wGVkoH, nypg7, f, Ads_z, z2, z3, oeH2scV0n, oeH2scV0n2, dlg4i, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, oeH2scV0n7, dlg4i2, Ads_z4, dlg4i3, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            d1j8kzvblVar = v1apS2;
            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
        }
    }

    public static final void HFMOOd6dn(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1810904544);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_skLZXB(str, i, 22);
        }
    }

    public static void HyZdy(String str, boolean Ads_z) {
        if (!Ads_z) {
            throw y.f6rOkeW(null, str);
        }
    }

    public static final otdHhCrB IexGxNR(zSwqAfXe zswqafxe, XrrhSesa xrrhSesa, UI_uv0 uv0Var, mlZNjql mlznjql, PoseTrack_A9wpCYS a9wpCYS) {
        aL9tOwuD ul9uLJUM = xrrhSesa.ul9uLJUM();
        ul9uLJUM.getClass();
        mlznjql.getClass();
        PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(ul9uLJUM, uv0Var, mlznjql);
        String YjE2wtb2 = Timeline_lw0.YjE2wtb2(zswqafxe);
        if (YjE2wtb2 != null) {
            return bwRocq.UgSSdblux(zswqafxe, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(YjE2wtb2));
        }
        Analytics_hLre3N.wZgCypW("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static cGMDuv8 JDp16(wrznDVW wrzndvw, AT7YH2do aT7YH2do, RBMrQ rBMrQ) {
        gfavR902F gfavr902f;
        H2ruV h2ruV;
        w3fDSVV w3fdsvv;
        aT7YH2do.getClass();
        rBMrQ.getClass();
        if (!aT7YH2do.pCMOplmOO || !(wrzndvw.ul9uLJUM instanceof uPkbNEF)) {
            return null;
        }
        List f6rOkeW2 = rBMrQ.f6rOkeW(wrzndvw);
        if (f6rOkeW2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f6rOkeW2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            gfavr902f = gfavR902F.ETXmI;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            BR5hKZl9 bR5hKZl9 = ((wrznDVW) next).ul9uLJUM;
            bR5hKZl9.getClass();
            if (((p1HJVeMJ1) bR5hKZl9).f6rOkeW == gfavr902f) {
                arrayList.add(next);
            }
        }
        int i = 0;
        if (arrayList.isEmpty()) {
            h2ruV = aT7YH2do.ul9uLJUM.l844Z(aT7YH2do.whjgU);
        } else {
            H2ruV h2ruV2 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                BR5hKZl9 bR5hKZl92 = ((wrznDVW) obj).ul9uLJUM;
                bR5hKZl92.getClass();
                p1HJVeMJ1 p1hjvemj1 = (p1HJVeMJ1) bR5hKZl92;
                h2ruV2 = h2ruV2.ul9uLJUM(p1hjvemj1.ezDzCv6.l844Z(p1hjvemj1.whjgU));
            }
            h2ruV = h2ruV2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : f6rOkeW2) {
            BR5hKZl9 bR5hKZl93 = ((wrznDVW) obj2).ul9uLJUM;
            bR5hKZl93.getClass();
            if (((p1HJVeMJ1) bR5hKZl93).f6rOkeW != gfavr902f) {
                arrayList2.add(obj2);
            }
        }
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList2, 3);
        Iterator it2 = tDwmhV29.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            BR5hKZl9 bR5hKZl94 = ((wrznDVW) it2.next()).ul9uLJUM;
            bR5hKZl94.getClass();
            p1HJVeMJ1 p1hjvemj12 = (p1HJVeMJ1) bR5hKZl94;
            if (p1hjvemj12.f6rOkeW == gfavR902F.ADIKda && p1hjvemj12.pCMOplmOO) {
                break;
            }
            i3++;
        }
        wrznDVW wrzndvw2 = (wrznDVW) BVWVeKmIb.rhcemTaC(tDwmhV29, i3);
        BR5hKZl9 bR5hKZl95 = wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null;
        p1HJVeMJ1 p1hjvemj13 = bR5hKZl95 instanceof p1HJVeMJ1 ? (p1HJVeMJ1) bR5hKZl95 : null;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
        for (Object obj3 : tDwmhV29) {
            int i4 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            wrznDVW wrzndvw3 = (wrznDVW) obj3;
            BR5hKZl9 bR5hKZl96 = wrzndvw3.ul9uLJUM;
            bR5hKZl96.getClass();
            p1HJVeMJ1 p1hjvemj14 = (p1HJVeMJ1) bR5hKZl96;
            m9fuUr m9fuur = (m9fuUr) rBMrQ.whjgU.get(wrzndvw3.f6rOkeW);
            if (m9fuur == null) {
                m9fuur = wrzndvw3.l844Z;
            }
            float f = (p1hjvemj14.ul9uLJUM * 3.1415927f) / 360.0f;
            String pCMOplmOO = i == i3 ? "key" : lwH0w.pCMOplmOO(i, "scene");
            H2ruV kYyJL6z = MediaCodec_L8WylxF6.kYyJL6z(m9fuur);
            float f2 = p1hjvemj14.whjgU;
            H2ruV h2ruV3 = p1hjvemj14.ezDzCv6;
            gfavR902F gfavr902f2 = p1hjvemj14.f6rOkeW;
            H2ruV ETXmI = MediaCodec_L8WylxF6.ETXmI(m9fuur);
            int i5 = i3;
            arrayList3.add(new KluSSK(pCMOplmOO, kYyJL6z, f2, h2ruV3, gfavr902f2, ETXmI, p1hjvemj14.UgSSdblux ? p1hjvemj14.HFMOOd6dn : TimelineKeyframeEngine.ezDzCv6, (float) Math.cos(f), (float) Math.cos((1.0f - p1hjvemj14.l844Z) * f)));
            i = i4;
            i3 = i5;
        }
        if (p1hjvemj13 != null) {
            w3fDSVV w3fdsvv2 = aT7YH2do.HFMOOd6dn;
            w3fdsvv = w3fDSVV.f6rOkeW(w3fdsvv2, false, w3fdsvv2.whjgU * p1hjvemj13.ADIKda, EffectDef_p54LN8d.j8bBm6Bc(w3fdsvv2.ezDzCv6 * p1hjvemj13.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, 4.0f), false, TimelineKeyframeEngine.ezDzCv6, 25);
        } else {
            w3fdsvv = null;
        }
        return new cGMDuv8(h2ruV, arrayList3, true, w3fdsvv);
    }

    public static final boolean K9OlLG(G47j96X g47j96X, G47j96X g47j96X2, G47j96X g47j96X3, int i) {
        float f;
        float f2;
        boolean VqSO4Lt = VqSO4Lt(i, g47j96X3, g47j96X);
        float f3 = g47j96X3.whjgU;
        float f4 = g47j96X3.ul9uLJUM;
        float f5 = g47j96X3.f6rOkeW;
        float f6 = g47j96X3.ezDzCv6;
        float UI_f7 = g47j96X.ul9uLJUM;
        float f8 = g47j96X.whjgU;
        float Ads_f9 = g47j96X.ezDzCv6;
        float f10 = g47j96X.f6rOkeW;
        if (!VqSO4Lt && VqSO4Lt(i, g47j96X2, g47j96X)) {
            if (i == 3) {
                if (f10 < f6) {
                    return true;
                }
            } else if (i == 4) {
                if (Ads_f9 > f5) {
                    return true;
                }
            } else if (i == 5) {
                if (f8 < f4) {
                    return true;
                }
            } else if (i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
            } else if (UI_f7 > f3) {
                return true;
            }
            if (i == 3 || i == 4) {
                return true;
            }
            if (i == 3) {
                f = f10 - g47j96X2.ezDzCv6;
            } else if (i == 4) {
                f = g47j96X2.f6rOkeW - Ads_f9;
            } else if (i == 5) {
                f = f8 - g47j96X2.ul9uLJUM;
            } else {
                if (i != 6) {
                    Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                    return false;
                }
                f = g47j96X2.whjgU - UI_f7;
            }
            if (f < TimelineKeyframeEngine.ezDzCv6) {
                f = 0.0f;
            }
            if (i == 3) {
                f2 = f10 - f5;
            } else if (i == 4) {
                f2 = f6 - Ads_f9;
            } else if (i == 5) {
                f2 = f8 - f3;
            } else {
                if (i != 6) {
                    Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                    return false;
                }
                f2 = f4 - UI_f7;
            }
            if (f2 < 1.0f) {
                f2 = 1.0f;
            }
            if (f < f2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LjzdkTaiR(int i, Graphics_a7iScCOR0 a7isccor0, WQHbpS wQHbpS, G47j96X g47j96X) {
        if (rDKpR1(i, a7isccor0, wQHbpS, g47j96X)) {
            return true;
        }
        Boolean bool = (Boolean) EffectDef_s4.fOimT(wQHbpS, i, new BZyFQYq(((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(wQHbpS)).getFocusOwner()).pCMOplmOO, wQHbpS, g47j96X, i, a7isccor0, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void LyrUgTu(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, boolean Ads_z) {
        int i2;
        a9wpCYS.tGbU5au(-788408987);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (Ads_z) {
                a9wpCYS.rinpGNjq6(-1746786883);
                EffectDef_vg0.ETXmI(clntcv2m.BFKse7ayi(), true, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), oeH2scV0n2, a9wpCYS, ((i2 << 3) & 7168) | 432, 0);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-1746783748);
                EffectDef_vg0.ETXmI(clntcv2m.Rp680HzWB(), true, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), oeH2scV0n, a9wpCYS, ((i2 << 6) & 7168) | 432, 0);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NuSDagvv(Ads_z, oeH2scV0n, oeH2scV0n2, i, 1);
        }
    }

    public static int NypfFTf(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static final Boolean Nz1TwXGk(int i, Graphics_a7iScCOR0 a7isccor0, WQHbpS wQHbpS, G47j96X g47j96X) {
        int ordinal = wQHbpS.MknLd6D().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                WQHbpS QVd7WzeM = EffectDef_t4.QVd7WzeM(wQHbpS);
                if (QVd7WzeM == null) {
                    Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                    return null;
                }
                int ordinal2 = QVd7WzeM.MknLd6D().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean Nz1TwXGk = Nz1TwXGk(i, a7isccor0, QVd7WzeM, g47j96X);
                        if (!EffectDef_kpF3wsvz.efpUr(Nz1TwXGk, Boolean.FALSE)) {
                            return Nz1TwXGk;
                        }
                        if (g47j96X == null) {
                            if (QVd7WzeM.MknLd6D() != EuNWYEeI.AAWjF6fH) {
                                Analytics_xd5R7wH.UgSSdblux("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(QVd7WzeM);
                            if (HFMOOd6dn == null) {
                                Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                                return null;
                            }
                            g47j96X = EffectDef_t4.AAWjF6fH(HFMOOd6dn);
                        }
                        return Boolean.valueOf(LjzdkTaiR(i, a7isccor0, wQHbpS, g47j96X));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        Analytics_xd5R7wH.UgSSdblux("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (g47j96X == null) {
                    g47j96X = EffectDef_t4.AAWjF6fH(QVd7WzeM);
                }
                return Boolean.valueOf(LjzdkTaiR(i, a7isccor0, wQHbpS, g47j96X));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return wQHbpS.tDwmhV29().f6rOkeW ? (Boolean) a7isccor0.invoke(wQHbpS) : g47j96X == null ? Boolean.valueOf(O6GpiiET(wQHbpS, i, a7isccor0)) : Boolean.valueOf(rDKpR1(i, a7isccor0, wQHbpS, g47j96X));
                }
                Analytics_hLre3N.ADIKda();
                return null;
            }
        }
        return Boolean.valueOf(O6GpiiET(wQHbpS, i, a7isccor0));
    }

    public static final boolean O6GpiiET(WQHbpS wQHbpS, int i, dLG4I dlg4i) {
        G47j96X g47j96X;
        vu2EyTO vu2eyto = new vu2EyTO(new WQHbpS[16]);
        qLct9R1Ik(wQHbpS, vu2eyto);
        int i2 = vu2eyto.QVd7WzeM;
        if (i2 <= 1) {
            WQHbpS wQHbpS2 = (WQHbpS) (i2 == 0 ? null : vu2eyto.ADIKda[0]);
            if (wQHbpS2 != null) {
                return ((Boolean) dlg4i.invoke(wQHbpS2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                G47j96X AAWjF6fH = EffectDef_t4.AAWjF6fH(wQHbpS);
                float f = AAWjF6fH.f6rOkeW;
                float f2 = AAWjF6fH.whjgU;
                g47j96X = new G47j96X(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                    return false;
                }
                G47j96X AAWjF6fH2 = EffectDef_t4.AAWjF6fH(wQHbpS);
                float f3 = AAWjF6fH2.ezDzCv6;
                float f4 = AAWjF6fH2.ul9uLJUM;
                g47j96X = new G47j96X(f3, f4, f3, f4);
            }
            WQHbpS rGxYDgGQl = rGxYDgGQl(vu2eyto, g47j96X, i);
            if (rGxYDgGQl != null) {
                return ((Boolean) dlg4i.invoke(rGxYDgGQl)).booleanValue();
            }
        }
        return false;
    }

    public static final void QVd7WzeM(String str, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_I5TUgJER i5TUgJER2;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1162938790);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.HyZdy, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            i2 = 1;
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(14.0f)), TimelineKeyframeEngine.ezDzCv6, 4.0f, 1);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            i5TUgJER2 = i5TUgJER;
            i5TUgJER2.whjgU(PoseTrack_jmuqr.f6rOkeW, a9wpCYS2, 54);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i5TUgJER2 = i5TUgJER;
            i2 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ROqyy5t(str, i5TUgJER2, i, i2);
        }
    }

    public static final void UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(719556770);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            gmZTl04 gmztl04 = (gmZTl04) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.ezDzCv6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            QVd7WzeM(AudioDecodeAAC_Merged.lfEweIeJ(clntcv2m), EffectDef_ahYTF0COw.ABtCvv(1121040072, new EffectDef_yTfyK(20, bcoboemnl, gmztl04, clntcv2m), a9wpCYS), a9wpCYS, 48);
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(4370484);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = new WLwdfdEN(bcoboemnl, 16);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                AudioDecodeAAC_Merged.ADIKda((OeH2scV0n) NypfFTf2, a9wpCYS, 6);
            } else {
                a9wpCYS.rinpGNjq6(123187616);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new UvFCBjnK9(i, 19);
        }
    }

    public static final boolean VqSO4Lt(int i, G47j96X g47j96X, G47j96X g47j96X2) {
        if (i == 3 || i == 4) {
            if (g47j96X.ul9uLJUM > g47j96X2.whjgU && g47j96X.whjgU < g47j96X2.ul9uLJUM) {
                return true;
            }
        } else {
            if (i != 5 && i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                return false;
            }
            if (g47j96X.ezDzCv6 > g47j96X2.f6rOkeW && g47j96X.f6rOkeW < g47j96X2.ezDzCv6) {
                return true;
            }
        }
        return false;
    }

    public static boolean YjE2wtb2(String str, String str2, String str3) {
        MediaMuxer mediaMuxer = new MediaMuxer(str3, 0);
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(str);
                mediaExtractor2.setDataSource(str2);
                DataModel_yluye lfEweIeJ = lfEweIeJ(mediaExtractor, "video/");
                if (lfEweIeJ == null) {
                    mediaExtractor.release();
                } else {
                    Object obj = lfEweIeJ.AAWjF6fH;
                    DataModel_yluye lfEweIeJ2 = lfEweIeJ(mediaExtractor2, "audio/");
                    if (lfEweIeJ2 != null) {
                        mediaExtractor.selectTrack(((Number) lfEweIeJ.ADIKda).intValue());
                        mediaExtractor2.selectTrack(((Number) lfEweIeJ2.ADIKda).intValue());
                        MediaFormat mediaFormat = (MediaFormat) (((MediaFormat) obj).containsKey("rotation-degrees") ? obj : null);
                        int integer = mediaFormat != null ? mediaFormat.getInteger("rotation-degrees") : 0;
                        if (integer != 0) {
                            mediaMuxer.setOrientationHint(integer);
                        }
                        int addTrack = mediaMuxer.addTrack((MediaFormat) obj);
                        int addTrack2 = mediaMuxer.addTrack((MediaFormat) lfEweIeJ2.AAWjF6fH);
                        mediaMuxer.start();
                        rj2oTU(mediaExtractor, mediaMuxer, addTrack);
                        rj2oTU(mediaExtractor2, mediaMuxer, addTrack2);
                        mediaMuxer.stop();
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused) {
                        }
                        try {
                            mediaExtractor2.release();
                        } catch (Throwable unused2) {
                        }
                        try {
                            mediaMuxer.release();
                            return true;
                        } catch (Throwable unused3) {
                            return true;
                        }
                    }
                    mediaExtractor.release();
                }
            } catch (Throwable unused4) {
            }
        } catch (Exception unused5) {
            mediaExtractor.release();
        } catch (Throwable th) {
            try {
                mediaExtractor.release();
            } catch (Throwable unused6) {
            }
            try {
                mediaExtractor2.release();
            } catch (Throwable unused7) {
            }
            try {
                mediaMuxer.release();
                throw th;
            } catch (Throwable unused8) {
                throw th;
            }
        }
        try {
            mediaExtractor2.release();
        } catch (Throwable unused9) {
        }
        try {
            mediaMuxer.release();
        } catch (Throwable unused10) {
        }
        return false;
    }

    public static final boolean efpUr(int i, G47j96X g47j96X, G47j96X g47j96X2) {
        float f = g47j96X.whjgU;
        float f2 = g47j96X.ul9uLJUM;
        float f3 = g47j96X.f6rOkeW;
        float f4 = g47j96X.ezDzCv6;
        if (i == 3) {
            float f5 = g47j96X2.ezDzCv6;
            float f6 = g47j96X2.f6rOkeW;
            if ((f5 > f4 || f6 >= f4) && f6 > f3) {
                return true;
            }
        } else if (i == 4) {
            float UI_f7 = g47j96X2.f6rOkeW;
            float f8 = g47j96X2.ezDzCv6;
            if ((UI_f7 < f3 || f8 <= f3) && f8 < f4) {
                return true;
            }
        } else if (i == 5) {
            float Ads_f9 = g47j96X2.ul9uLJUM;
            float f10 = g47j96X2.whjgU;
            if ((Ads_f9 > f2 || f10 >= f2) && f10 > f) {
                return true;
            }
        } else {
            if (i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                return false;
            }
            float f11 = g47j96X2.whjgU;
            float f12 = g47j96X2.ul9uLJUM;
            if ((f11 < f || f12 <= f) && f12 < f2) {
                return true;
            }
        }
        return false;
    }

    public static final void ezDzCv6(String str, List list, int i, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(870153043);
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.l844Z(i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            int i4 = i3;
            boolean Ads_z = true;
            float f = 1.0f;
            PoseTrack_SOH0xex.whjgU(str, K1RHrz.rj2oTU(ag92vGOx1, 76.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 25008, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 LyrUgTu = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.AAWjF6fH(MediaCodec_X5PRUel.pCMOplmOO(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), 28.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.K9OlLG, kw71SC.whjgU(6.0f)), 2.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH2, b4nhmkOZi4, 107851092, list);
            int i5 = 0;
            while (qLct9R1Ik.hasNext()) {
                Object next = qLct9R1Ik.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str2 = (String) next;
                boolean z2 = i5 == i ? Ads_z : false;
                if (f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(new LayoutWeightElement(f > Float.MAX_VALUE ? Float.MAX_VALUE : f, Ads_z), f), z2 ? XcKdE5p6S.rj2oTU : XcKdE5p6S.K9OlLG, kw71SC.whjgU(5.0f));
                int i7 = i4;
                boolean pCMOplmOO = a9wpCYS2.pCMOplmOO(z2) | ((i7 & 7168) == 2048 ? Ads_z : false) | a9wpCYS2.l844Z(i5);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                if (pCMOplmOO || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new FXFHf(i5, dlg4i, z2);
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                xxxBs8 HFMOOd6dn = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                i4 = i7;
                PoseTrack_SOH0xex.whjgU(str2, MediaCodec_X5PRUel.wZgCypW(ag92vGOx1, 4.0f, 3.0f), z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, z2 ? ZSYDwg6.K9OlLG : ZSYDwg6.yzolvGg, null, 0L, new SZcY8lIx(3), EffectDef_swMCD5Wa.kYyJL6z(13), 2, false, 2, 0, null, null, a9wpCYS, 24624, 25008, 238504);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                Ads_z = true;
                i5 = i6;
                f = 1.0f;
            }
            boolean z3 = Ads_z;
            x81uH1X.qLct9R1Ik(a9wpCYS2, false, z3, z3);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new q7YVfqnro(str, list, i, dlg4i, i2);
        }
    }

    public static final void f6rOkeW(String str, String str2, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str3;
        int i3;
        boolean z2;
        int i4;
        String str4;
        boolean z3;
        String str5;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-340371479);
        int i5 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i5 | (a9wpCYS2.HFMOOd6dn(str3) ? 32 : 16);
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i4 = i3 | 384;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i4 = i3 | (a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH);
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & 1171) != 1170)) {
            String str6 = i6 != 0 ? null : str3;
            boolean z5 = i7 != 0 ? false : z2;
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), false, null, null, oeH2scV0n, 15), 14.0f, 12.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            int Ads_i8 = i4;
            PoseTrack_SOH0xex.whjgU(str, null, z5 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, (Ads_i8 & 14) | 1597440, 0, 262058);
            a9wpCYS2 = a9wpCYS2;
            if (str6 != null) {
                a9wpCYS2.rinpGNjq6(2032662636);
                String str7 = str6;
                PoseTrack_SOH0xex.whjgU(str7, null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS2, ((Ads_i8 >> 3) & 14) | 24960, 48, 260074);
                str5 = str7;
                a9wpCYS2 = a9wpCYS2;
                Ads_z4 = false;
            } else {
                str5 = str6;
                Ads_z4 = false;
                a9wpCYS2.rinpGNjq6(2014492079);
            }
            a9wpCYS2.VqSO4Lt(Ads_z4);
            a9wpCYS2.VqSO4Lt(true);
            str4 = str5;
            z3 = z5;
        } else {
            a9wpCYS2.VIhQS3();
            str4 = str3;
            z3 = z2;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new QhjG8(str, str4, z3, oeH2scV0n, i, i2);
        }
    }

    public static EwNZG9xA j8bBm6Bc(wrznDVW wrzndvw, AT7YH2do aT7YH2do, RBMrQ rBMrQ) {
        int i;
        wrzndvw.getClass();
        aT7YH2do.getClass();
        rBMrQ.getClass();
        List f6rOkeW2 = wrzndvw.ul9uLJUM instanceof uPkbNEF ? rBMrQ.f6rOkeW(wrzndvw) : iSrlW8ZYG.ADIKda;
        if (f6rOkeW2.isEmpty()) {
            i = 0;
        } else {
            Iterator it = f6rOkeW2.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                BR5hKZl9 bR5hKZl9 = ((wrznDVW) it.next()).ul9uLJUM;
                bR5hKZl9.getClass();
                if (((p1HJVeMJ1) bR5hKZl9).f6rOkeW == gfavR902F.ETXmI && (i2 = i2 + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
            i = i2;
        }
        int size = f6rOkeW2.size() - i;
        return new EwNZG9xA(aT7YH2do.pCMOplmOO && !f6rOkeW2.isEmpty(), f6rOkeW2.size(), Math.min(size, 3), i, Math.max(0, size - 3));
    }

    public static int jFnKp(String str) {
        int i;
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = length & (-4);
            if (i2 >= i) {
                break;
            }
            int i4 = ((bytes[i2] & 255) | ((bytes[i2 + 1] & 255) << 8) | ((bytes[i2 + 2] & 255) << 16) | (bytes[i2 + 3] << 24)) * (-862048943);
            int i5 = i3 ^ (((i4 >>> 17) | (i4 << 15)) * 461845907);
            i3 = (((i5 >>> 19) | (i5 << 13)) * 5) - 430675100;
            i2 += 4;
        }
        int i6 = length & 3;
        if (i6 != 1) {
            if (i6 != 2) {
                r1 = i6 == 3 ? (bytes[i + 2] & 255) << 16 : 0;
                int i7 = i3 ^ length;
                int Ads_i8 = (i7 ^ (i7 >>> 16)) * (-2048144789);
                int UI_i9 = (Ads_i8 ^ (Ads_i8 >>> 13)) * (-1028477387);
                return UI_i9 ^ (UI_i9 >>> 16);
            }
            r1 |= (bytes[i + 1] & 255) << 8;
        }
        int i10 = ((bytes[i] & 255) | r1) * (-862048943);
        i3 ^= ((i10 >>> 17) | (i10 << 15)) * 461845907;
        int i72 = i3 ^ length;
        int i82 = (i72 ^ (i72 >>> 16)) * (-2048144789);
        int i92 = (i82 ^ (i82 >>> 13)) * (-1028477387);
        return i92 ^ (i92 >>> 16);
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = f6rOkeW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.RotateRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(15.55f, 5.55f);
        ol8hshfc.pCMOplmOO(11.0f, 1.0f);
        ol8hshfc.LyrUgTu(3.07f);
        ol8hshfc.ul9uLJUM(7.06f, 4.56f, 4.0f, 7.92f, 4.0f, 12.0f);
        ol8hshfc.ETXmI(3.05f, 7.44f, 7.0f, 7.93f);
        ol8hshfc.LyrUgTu(-2.02f);
        ol8hshfc.l844Z(-2.84f, -0.48f, -5.0f, -2.94f, -5.0f, -5.91f);
        ol8hshfc.ETXmI(2.16f, -5.43f, 5.0f, -5.91f);
        ol8hshfc.pCMOplmOO(11.0f, 10.0f);
        ol8hshfc.ADIKda(4.55f, -4.45f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.93f, 11.0f);
        ol8hshfc.l844Z(-0.17f, -1.39f, -0.72f, -2.73f, -1.62f, -3.89f);
        ol8hshfc.ADIKda(-1.42f, 1.42f);
        ol8hshfc.l844Z(0.54f, 0.75f, 0.88f, 1.6f, 1.02f, 2.47f);
        ol8hshfc.HFMOOd6dn(2.02f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 17.9f);
        ol8hshfc.LyrUgTu(2.02f);
        ol8hshfc.l844Z(1.39f, -0.17f, 2.74f, -0.71f, 3.9f, -1.61f);
        ol8hshfc.ADIKda(-1.44f, -1.44f);
        ol8hshfc.l844Z(-0.75f, 0.54f, -1.59f, 0.89f, -2.46f, 1.03f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(16.89f, 15.48f);
        ol8hshfc.ADIKda(1.42f, 1.41f);
        ol8hshfc.l844Z(0.9f, -1.16f, 1.45f, -2.5f, 1.62f, -3.89f);
        ol8hshfc.HFMOOd6dn(-2.02f);
        ol8hshfc.l844Z(-0.14f, 0.87f, -0.48f, 1.72f, -1.02f, 2.48f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        f6rOkeW = whjgU2;
        return whjgU2;
    }

    public static final void l844Z(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(1505600252);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                context.getClass();
                QU1NFV qu1nfv = yVa0xUh.QVd7WzeM;
                Object obj = null;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("ui_scale", null);
                qu1nfv.getClass();
                Iterator it = yVa0xUh.LyrUgTu.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((yVa0xUh) next).ADIKda.equals(string)) {
                        obj = next;
                        break;
                    }
                }
                yVa0xUh yva0xuh = (yVa0xUh) obj;
                NypfFTf = yva0xuh == null ? yVa0xUh.ETXmI : yva0xuh;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            yVa0xUh yva0xuh2 = (yVa0xUh) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectShapeDefinitions.AAWjF6fH;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            QVd7WzeM(clntcv2m.iKXk9O(), EffectDef_ahYTF0COw.ABtCvv(529491094, new PoseTrack_DVVBRCex((czmLhNTR) NypfFTf2, yva0xuh2, clntcv2m, context), a9wpCYS), a9wpCYS, 48);
            ThemeColorSettingsCompose.renderSection(0, a9wpCYS);
            MoveStyleSettingsCompose.renderSection(0, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new UvFCBjnK9(i, 20);
        }
    }

    public static DataModel_yluye lfEweIeJ(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            trackFormat.getClass();
            String string = trackFormat.getString("mime");
            if (string != null && string.startsWith(str)) {
                return new DataModel_yluye(Integer.valueOf(i), trackFormat);
            }
        }
        return null;
    }

    public static final boolean nccOKIk2y(G47j96X g47j96X, G47j96X g47j96X2, G47j96X g47j96X3, int i) {
        if (!efpUr(i, g47j96X, g47j96X3)) {
            return false;
        }
        if (efpUr(i, g47j96X2, g47j96X3) && !K9OlLG(g47j96X3, g47j96X, g47j96X2, i)) {
            return !K9OlLG(g47j96X3, g47j96X2, g47j96X, i) && wG8XtF(i, g47j96X3, g47j96X) < wG8XtF(i, g47j96X3, g47j96X2);
        }
        return true;
    }

    public static byte[] nxY6Wnl(String str) {
        if ((str.length() & 1) != 0) {
            Analytics_hLre3N.wZgCypW("Expected a string Ads_of even length");
            return null;
        }
        int length = str.length() >> 1;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i + i;
            int digit = Character.digit(str.charAt(i2), 16);
            int digit2 = Character.digit(str.charAt(i2 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                Analytics_hLre3N.wZgCypW("input Net_is not hexadecimal");
                return null;
            }
            bArr[i] = (byte) ((digit * 16) + digit2);
        }
        return bArr;
    }

    public static final void pCMOplmOO(final String str, final float f, final PZx69Wt pZx69Wt, boolean Ads_z, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        boolean z2;
        int i3;
        final boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1018670836);
        int i4 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(pZx69Wt) ? 256 : Token.CATCH);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i3 = i4 | (a9wpCYS2.pCMOplmOO(z2) ? 2048 : 1024);
        }
        int i6 = i3 | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i6 & 1, (i6 & 9363) != 9362)) {
            boolean Ads_z4 = i5 != 0 ? true : z2;
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS2, 48);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, K1RHrz.rj2oTU(ag92vGOx1, 76.0f), Ads_z4 ? XcKdE5p6S.nxY6Wnl : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i6 & 14) | 24624, 0, 262120);
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, Float.valueOf(pZx69Wt.ADIKda).floatValue(), Float.valueOf(pZx69Wt.AAWjF6fH).floatValue());
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j = XcKdE5p6S.LjzdkTaiR;
            long j2 = XcKdE5p6S.O6GpiiET;
            long j3 = XcKdE5p6S.NypfFTf;
            PoseTrack_GAL5vw l844Z = PoseTrack_Ecl51LNZV.l844Z(j, j, 0L, j2, 0L, j3, j3, j2, a9wpCYS, 660);
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f, true), 32.0f);
            boolean z5 = (i6 & 57344) == 16384;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z5 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new iQi7puyI(dlg4i, 27);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            boolean z6 = Ads_z4;
            PoseTrack_jBGSIfX.f6rOkeW(j8bBm6Bc, (dLG4I) NypfFTf, pCMOplmOO, z6, pZx69Wt, 0, null, l844Z, null, a9wpCYS, (i6 & 7168) | (57344 & (i6 << 6)), 352);
            PoseTrack_SOH0xex.whjgU(v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(100.0f * f), "%"), K1RHrz.rj2oTU(ag92vGOx1, 40.0f), z6 ? XcKdE5p6S.IexGxNR : j3, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, new SZcY8lIx(6), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24624, 0, 261096);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            z3 = z6;
        } else {
            a9wpCYS2.VIhQS3();
            z3 = z2;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(str, f, pZx69Wt, z3, dlg4i, i, i2) { // from class: SkgPehG
                public final /* synthetic */ float AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ boolean ETXmI;
                public final /* synthetic */ int LyrUgTu;
                public final /* synthetic */ PZx69Wt QVd7WzeM;
                public final /* synthetic */ dLG4I yzolvGg;

                {
                    this.LyrUgTu = i2;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_BglaSBzKQ.pCMOplmOO(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj, YjE2wtb2, this.LyrUgTu);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void qLct9R1Ik(WQHbpS wQHbpS, vu2EyTO vu2eyto) {
        if (!wQHbpS.ADIKda.v1apS) {
            C7CkTP.whjgU("visitChildren called on an unattached node");
        }
        vu2EyTO vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG = wQHbpS.ADIKda;
        WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
        if (wPeoRG2 == null) {
            EffectDef_ts0.JDp16(vu2eyto2, wPeoRG);
        } else {
            vu2eyto2.ezDzCv6(wPeoRG2);
        }
        while (true) {
            int i = vu2eyto2.QVd7WzeM;
            if (i == 0) {
                return;
            }
            WPeoRG wPeoRG3 = (WPeoRG) vu2eyto2.yzolvGg(i - 1);
            if ((wPeoRG3.ETXmI & 1024) == 0) {
                EffectDef_ts0.JDp16(vu2eyto2, wPeoRG3);
            } else {
                while (true) {
                    if (wPeoRG3 == null) {
                        break;
                    }
                    if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                        vu2EyTO vu2eyto3 = null;
                        while (wPeoRG3 != null) {
                            if (wPeoRG3 instanceof WQHbpS) {
                                WQHbpS wQHbpS2 = (WQHbpS) wPeoRG3;
                                if (wQHbpS2.v1apS && !EffectDef_ts0.tGbU5au(wQHbpS2).VIhQS3) {
                                    if (wQHbpS2.tDwmhV29().f6rOkeW) {
                                        vu2eyto.ezDzCv6(wQHbpS2);
                                    } else {
                                        qLct9R1Ik(wQHbpS2, vu2eyto);
                                    }
                                }
                            } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                int i2 = 0;
                                for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                    if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            wPeoRG3 = wPeoRG4;
                                        } else {
                                            if (vu2eyto3 == null) {
                                                vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG3 != null) {
                                                vu2eyto3.ezDzCv6(wPeoRG3);
                                                wPeoRG3 = null;
                                            }
                                            vu2eyto3.ezDzCv6(wPeoRG4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                        }
                    } else {
                        wPeoRG3 = wPeoRG3.LyrUgTu;
                    }
                }
            }
        }
    }

    public static final boolean rDKpR1(int i, Graphics_a7iScCOR0 a7isccor0, WQHbpS wQHbpS, G47j96X g47j96X) {
        WQHbpS rGxYDgGQl;
        vu2EyTO vu2eyto = new vu2EyTO(new WQHbpS[16]);
        if (!wQHbpS.ADIKda.v1apS) {
            C7CkTP.whjgU("visitChildren called on an unattached node");
        }
        vu2EyTO vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG = wQHbpS.ADIKda;
        WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
        if (wPeoRG2 == null) {
            EffectDef_ts0.JDp16(vu2eyto2, wPeoRG);
        } else {
            vu2eyto2.ezDzCv6(wPeoRG2);
        }
        while (true) {
            int i2 = vu2eyto2.QVd7WzeM;
            if (i2 == 0) {
                break;
            }
            WPeoRG wPeoRG3 = (WPeoRG) vu2eyto2.yzolvGg(i2 - 1);
            if ((wPeoRG3.ETXmI & 1024) == 0) {
                EffectDef_ts0.JDp16(vu2eyto2, wPeoRG3);
            } else {
                while (true) {
                    if (wPeoRG3 == null) {
                        break;
                    }
                    if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                        vu2EyTO vu2eyto3 = null;
                        while (wPeoRG3 != null) {
                            if (wPeoRG3 instanceof WQHbpS) {
                                WQHbpS wQHbpS2 = (WQHbpS) wPeoRG3;
                                if (wQHbpS2.v1apS) {
                                    vu2eyto.ezDzCv6(wQHbpS2);
                                }
                            } else if ((wPeoRG3.QVd7WzeM & 1024) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                int i3 = 0;
                                for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                    if ((wPeoRG4.QVd7WzeM & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            wPeoRG3 = wPeoRG4;
                                        } else {
                                            if (vu2eyto3 == null) {
                                                vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG3 != null) {
                                                vu2eyto3.ezDzCv6(wPeoRG3);
                                                wPeoRG3 = null;
                                            }
                                            vu2eyto3.ezDzCv6(wPeoRG4);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                        }
                    } else {
                        wPeoRG3 = wPeoRG3.LyrUgTu;
                    }
                }
            }
        }
        while (vu2eyto.QVd7WzeM != 0 && (rGxYDgGQl = rGxYDgGQl(vu2eyto, g47j96X, i)) != null) {
            if (rGxYDgGQl.tDwmhV29().f6rOkeW) {
                return ((Boolean) a7isccor0.invoke(rGxYDgGQl)).booleanValue();
            }
            if (LjzdkTaiR(i, a7isccor0, rGxYDgGQl, g47j96X)) {
                return true;
            }
            vu2eyto.ETXmI(rGxYDgGQl);
        }
        return false;
    }

    public static final WQHbpS rGxYDgGQl(vu2EyTO vu2eyto, G47j96X g47j96X, int i) {
        G47j96X pCMOplmOO;
        WQHbpS wQHbpS = null;
        if (i == 3) {
            pCMOplmOO = g47j96X.pCMOplmOO((g47j96X.ezDzCv6 - g47j96X.f6rOkeW) + 1.0f, TimelineKeyframeEngine.ezDzCv6);
        } else if (i == 4) {
            pCMOplmOO = g47j96X.pCMOplmOO(-((g47j96X.ezDzCv6 - g47j96X.f6rOkeW) + 1.0f), TimelineKeyframeEngine.ezDzCv6);
        } else if (i == 5) {
            pCMOplmOO = g47j96X.pCMOplmOO(TimelineKeyframeEngine.ezDzCv6, (g47j96X.ul9uLJUM - g47j96X.whjgU) + 1.0f);
        } else {
            if (i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                return null;
            }
            pCMOplmOO = g47j96X.pCMOplmOO(TimelineKeyframeEngine.ezDzCv6, -((g47j96X.ul9uLJUM - g47j96X.whjgU) + 1.0f));
        }
        Object[] objArr = vu2eyto.ADIKda;
        int i2 = vu2eyto.QVd7WzeM;
        for (int i3 = 0; i3 < i2; i3++) {
            WQHbpS wQHbpS2 = (WQHbpS) objArr[i3];
            if (EffectDef_t4.VqSO4Lt(wQHbpS2)) {
                G47j96X AAWjF6fH = EffectDef_t4.AAWjF6fH(wQHbpS2);
                if (nccOKIk2y(AAWjF6fH, pCMOplmOO, g47j96X, i)) {
                    wQHbpS = wQHbpS2;
                    pCMOplmOO = AAWjF6fH;
                }
            }
        }
        return wQHbpS;
    }

    public static void rj2oTU(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i) {
        ByteBuffer allocate = ByteBuffer.allocate(4194304);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int i2 = 0;
            int readSampleData = mediaExtractor.readSampleData(allocate, 0);
            if (readSampleData < 0) {
                return;
            }
            bufferInfo.offset = 0;
            bufferInfo.size = readSampleData;
            bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
            if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                i2 = 1;
            }
            bufferInfo.flags = i2;
            mediaMuxer.writeSampleData(i, allocate, bufferInfo);
            mediaExtractor.advance();
        }
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = ezDzCv6;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Window", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(11.0f, 11.0f));
        arrayList.add(new lk90kxk(3.0f));
        arrayList.add(new FLNiR1(5.0f));
        arrayList.add(new MTla2sKeD(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f));
        arrayList.add(new pcf73e(6.0f));
        arrayList.add(new FLNiR1(11.0f));
        t9lJdj t9ljdj = t9lJdj.ezDzCv6;
        arrayList.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new bLzE5q(13.0f, 11.0f));
        arrayList2.add(new HjjZ8(8.0f));
        arrayList2.add(new lk90kxk(5.0f));
        arrayList2.add(new P2ygzH392(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList2.add(new HjjZ8(-6.0f));
        arrayList2.add(new lk90kxk(11.0f));
        arrayList2.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d3 = new T6lqm57d(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new bLzE5q(11.0f, 13.0f));
        arrayList3.add(new FLNiR1(3.0f));
        arrayList3.add(new pcf73e(6.0f));
        arrayList3.add(new P2ygzH392(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f));
        arrayList3.add(new HjjZ8(6.0f));
        arrayList3.add(new lk90kxk(13.0f));
        arrayList3.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d4 = new T6lqm57d(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new bLzE5q(13.0f, 13.0f));
        arrayList4.add(new pcf73e(8.0f));
        arrayList4.add(new HjjZ8(6.0f));
        arrayList4.add(new P2ygzH392(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f));
        arrayList4.add(new pcf73e(-6.0f));
        arrayList4.add(new FLNiR1(13.0f));
        arrayList4.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList4, 0, t6lqm57d4, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ezDzCv6 = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ee, code lost:
    
        if (true != r4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f1, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
    
        if (true != r4) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] udFZ2CUi(String str, boolean Ads_z) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < str.length()) {
            int codePointAt = Character.codePointAt(charArray, i);
            int charCount = Character.charCount(codePointAt);
            if (Character.isLetter(codePointAt)) {
                Character.UnicodeBlock Ads_of = Character.UnicodeBlock.Ads_of(codePointAt);
                if (Ads_of.equals(Character.UnicodeBlock.BOPOMOFO) || Ads_of.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) || Ads_of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) || Ads_of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || Ads_of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) || Ads_of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || Ads_of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || Ads_of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || Ads_of.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) || Ads_of.equals(Character.UnicodeBlock.HANGUL_JAMO) || Ads_of.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) || Ads_of.equals(Character.UnicodeBlock.HIRAGANA) || Ads_of.equals(Character.UnicodeBlock.KATAKANA) || Ads_of.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) || ((codePointAt >= 65382 && codePointAt <= 65437) || (codePointAt >= 65441 && codePointAt <= 65500))) {
                    if (z2) {
                        arrayList.add(new String(charArray, i2, i - i2));
                    }
                    arrayList.add(new String(charArray, i, charCount));
                    z2 = false;
                    i += charCount;
                }
            }
            if (!Character.isLetterOrDigit(codePointAt) && Character.getType(codePointAt) != 6 && Character.getType(codePointAt) != 8) {
                if (!Ads_z || Character.charCount(codePointAt) != 1 || Character.toChars(codePointAt)[0] != '\'') {
                    if (z2) {
                        arrayList.add(new String(charArray, i2, i - i2));
                    }
                    z2 = false;
                }
            }
            i += charCount;
        }
        if (z2) {
            arrayList.add(new String(charArray, i2, i - i2));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(String str, String str2, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z2;
        boolean z3;
        d1j8kzvbl v1apS;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1952975981);
        int i3 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = Ads_z;
            i3 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH;
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
                a9wpCYS2.VIhQS3();
                z3 = z2;
            } else {
                boolean Ads_z4 = i4 != 0 ? false : z2;
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, 10.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                int i5 = i3;
                PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, (i5 & 14) | 24960, 0, 262122);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
                PoseTrack_SOH0xex.whjgU(str2, new LayoutWeightElement(1.0f, false), Ads_z4 ? XcKdE5p6S.udFZ2CUi : XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, new SZcY8lIx(2), 0L, 0, false, 0, 0, null, null, a9wpCYS2, ((i5 >> 3) & 14) | 1597440, 0, 261032);
                a9wpCYS2 = a9wpCYS2;
                a9wpCYS2.VqSO4Lt(true);
                z3 = Ads_z4;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new LW0A6sh(str, str2, z3, i, i2, 1);
                return;
            }
            return;
        }
        z2 = Ads_z;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final String v1apS(String str, List list) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String lowerCase = ((Timeline_xsf5Ve8AE) it.next()).whjgU.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        String obj = FrFCZD.KGq6Kc274(str).toString();
        Pattern compile = Pattern.compile(" \\d+$");
        compile.getClass();
        obj.getClass();
        String replaceAll = compile.matcher(obj).replaceAll("");
        replaceAll.getClass();
        if (replaceAll.length() == 0) {
            replaceAll = "Animation";
        }
        int i = 2;
        while (true) {
            String lowerCase2 = H6OWkXZ5h.K9OlLG(replaceAll, " ", i).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (!veVFw0SX.contains(lowerCase2)) {
                return H6OWkXZ5h.K9OlLG(replaceAll, " ", i);
            }
            i++;
        }
    }

    public static String vnhhF08tq(Map map) {
        int size = map.size();
        PoseTrack_WFQv2VwP.rDKpR1(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean Ads_z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!Ads_z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            Ads_z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static final List wDcZsq(List list, List list2) {
        list.getClass();
        Iterator it = list2.iterator();
        List list3 = list;
        while (it.hasNext()) {
            Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) it.next();
            if (!list3.isEmpty()) {
                Iterator it2 = list3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (T2AXuk0.HyZdy(((Timeline_xsf5Ve8AE) it2.next()).whjgU, FrFCZD.KGq6Kc274(xsf5ve8ae.whjgU).toString(), true)) {
                        xsf5ve8ae = Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, v1apS(xsf5ve8ae.whjgU, list3), null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -3, 65535);
                        break;
                    }
                }
            }
            list3 = BVWVeKmIb.Iae6nVod2(list3, xsf5ve8ae);
        }
        return list3;
    }

    public static final long wG8XtF(int i, G47j96X g47j96X, G47j96X g47j96X2) {
        float f;
        float nccOKIk2y;
        float f2 = g47j96X2.whjgU;
        float f3 = g47j96X2.ul9uLJUM;
        float f4 = g47j96X2.f6rOkeW;
        float f5 = g47j96X2.ezDzCv6;
        if (i == 3) {
            f = g47j96X.f6rOkeW - f5;
        } else if (i == 4) {
            f = f4 - g47j96X.ezDzCv6;
        } else if (i == 5) {
            f = g47j96X.whjgU - f3;
        } else {
            if (i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = f2 - g47j96X.ul9uLJUM;
        }
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        long j = (long) f;
        if (i == 3 || i == 4) {
            float f6 = g47j96X.whjgU;
            nccOKIk2y = v9PYFr2V.nccOKIk2y(g47j96X.ul9uLJUM, f6, 2.0f, f6) - (((f3 - f2) / 2.0f) + f2);
        } else {
            if (i != 5 && i != 6) {
                Analytics_xd5R7wH.UgSSdblux("This function should only be used for 2-D focus search");
                return 0L;
            }
            float UI_f7 = g47j96X.f6rOkeW;
            nccOKIk2y = v9PYFr2V.nccOKIk2y(g47j96X.ezDzCv6, UI_f7, 2.0f, UI_f7) - (((f5 - f4) / 2.0f) + f4);
        }
        long j2 = (long) nccOKIk2y;
        return (j2 * j2) + (13 * j * j);
    }

    public static final void wZgCypW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, boolean Ads_z) {
        int i2;
        a9wpCYS.tGbU5au(-1403231238);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String FhWcMVWO = clntcv2m.FhWcMVWO();
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(clntcv2m.Xp7Kvkm(), clntcv2m.WzLtR());
            boolean z2 = ((i2 & 896) == 256) | ((i2 & Token.DOT) == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new mpl9R(oeH2scV0n2, oeH2scV0n, 0);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            ezDzCv6(FhWcMVWO, w1oFEcp8, Ads_z ? 1 : 0, (dLG4I) NypfFTf, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NuSDagvv(Ads_z, oeH2scV0n, oeH2scV0n2, i, 0);
        }
    }

    public static final void whjgU(PoseTrack_jmuqr jmuqrVar, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        int i3;
        a9wpCYS.tGbU5au(1413077447);
        if ((i & 48) == 0) {
            i2 = i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        } else {
            i2 = i;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 17) != 16)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            PoseTrack_SOH0xex.whjgU(clntcv2m.PPBph5(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_SOH0xex.whjgU(clntcv2m.ETXmI(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            i3 = i;
            EffectDef_vg0.ETXmI(clntcv2m.OYcW4(), false, K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), oeH2scV0n, a9wpCYS, ((i2 << 6) & 7168) | 432, 0);
        } else {
            i3 = i;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(jmuqrVar, oeH2scV0n, i3, 20);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r13.NypfFTf(), java.lang.Integer.valueOf(r4)) == false) goto L127;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v41, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v62 */
    /* JADX WARN: Type inference failed for: r15v73 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void yzolvGg(final PoseTrack_jmuqr jmuqrVar, final nyPG7 nypg7, final float f, final boolean Ads_z, final boolean z2, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n, final dLG4I dlg4i2, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final OeH2scV0n oeH2scV0n5, final boolean z3, final dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        int i4;
        boolean Ads_z4;
        String Rxqdg4xNH;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        xxxBs8 xxxbs8;
        ?? r15;
        boolean z5;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean z6;
        PoseTrack_A9wpCYS a9wpCYS3;
        ?? r152;
        PoseTrack_A9wpCYS a9wpCYS4;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        boolean z7;
        boolean z8;
        boolean z9;
        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS;
        a9wpCYS5.tGbU5au(-888075928);
        if ((i & 48) == 0) {
            i3 = (a9wpCYS5.ADIKda(nypg7) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i5 = i & 384;
        int i6 = Token.CATCH;
        if (i5 == 0) {
            i3 |= a9wpCYS5.ul9uLJUM(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS5.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS5.pCMOplmOO(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= a9wpCYS5.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS5.ADIKda(oeH2scV0n) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS5.ADIKda(dlg4i2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= a9wpCYS5.ADIKda(oeH2scV0n2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS5.ADIKda(oeH2scV0n3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS5.ADIKda(oeH2scV0n4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS5.ADIKda(oeH2scV0n5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (a9wpCYS5.pCMOplmOO(z3)) {
                i6 = 256;
            }
            i4 |= i6;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS5.ADIKda(dlg4i3) ? 2048 : 1024;
        }
        int i7 = i4;
        if (a9wpCYS5.EdgpIq(i3 & 1, ((i3 & 306783377) == 306783376 && (i7 & 1171) == 1170) ? false : true)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS5.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            qcxform qcxformVar = nypg7.UgSSdblux;
            qcxform qcxformVar2 = nypg7.UgSSdblux;
            iJZPcrYwG ijzpcrywg = nypg7.ezDzCv6;
            int Ads_i8 = i3;
            LQRhjGo lQRhjGo = nypg7.pCMOplmOO;
            boolean z10 = nypg7.whjgU;
            boolean z11 = qcxformVar == qcxform.CROP;
            if (z10) {
                Ads_z4 = z11;
                Rxqdg4xNH = qcxformVar == qcxform.MOVE_LAYER ? clntcv2m.Rxqdg4xNH() : !Ads_z4 ? clntcv2m.njk9p() : clntcv2m.PoYmn8(ModelVideoImportPipeline.JYycKj(nypg7.ul9uLJUM().l844Z * 100.0f));
            } else {
                Rxqdg4xNH = clntcv2m.LdM7Xpp7w();
                Ads_z4 = z11;
            }
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            String str = Rxqdg4xNH;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS5, 48);
            int hashCode = Long.hashCode(a9wpCYS5.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS5.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS5.WfEYtijf();
            if (a9wpCYS5.w1oFEcp8) {
                a9wpCYS5.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS5.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS5.w1oFEcp8) {
                b4nhmkOZi = b4nhmkOZi3;
            } else {
                b4nhmkOZi = b4nhmkOZi3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, b4nhmkOZi5);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi6, hnbcH);
            long j = z10 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(12);
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
            PoseTrack_SOH0xex.whjgU(str, jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), j, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262056);
            boolean z12 = nypg7.whjgU;
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            long j2 = XcKdE5p6S.ADIKda;
            long j3 = XcKdE5p6S.LjzdkTaiR;
            long j4 = XcKdE5p6S.nxY6Wnl;
            long j5 = XcKdE5p6S.qLct9R1Ik;
            U9CwLCnci K9OlLG = PoseTrack_HQZUzW.K9OlLG(j2, j3, j4, j5, 0L, a9wpCYS, 65484);
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f);
            int UI_i9 = Ads_i8 & 29360128;
            boolean ADIKda = (UI_i9 == 8388608) | a9wpCYS.ADIKda(nypg7);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda || NypfFTf == ss1Var) {
                xxxbs8 = pCMOplmOO;
                NypfFTf = new Zlhfu0W(dlg4i2, nypg7, 0);
                a9wpCYS.IlzY9q(NypfFTf);
            } else {
                xxxbs8 = pCMOplmOO;
            }
            androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(z12, (dLG4I) NypfFTf, xxxbs8, false, K9OlLG, a9wpCYS, 384, 88);
            PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS;
            a9wpCYS6.VqSO4Lt(true);
            if (z10 && Ads_z4 && nypg7.ul9uLJUM().UgSSdblux) {
                a9wpCYS6.rinpGNjq6(330335191);
                float f2 = nypg7.ul9uLJUM().HFMOOd6dn;
                Float valueOf = Float.valueOf(f2);
                if (Math.abs(f2) > Float.MAX_VALUE || f2 >= 10.0f) {
                    valueOf = null;
                }
                Integer valueOf2 = valueOf != null ? Integer.valueOf(ModelVideoImportPipeline.JYycKj(valueOf.floatValue() * 100.0f)) : null;
                r15 = 0;
                HFMOOd6dn(clntcv2m.b13inq7n(ModelVideoImportPipeline.JYycKj(nypg7.HFMOOd6dn * 100.0f), valueOf2), a9wpCYS6, 0);
            } else {
                r15 = 0;
                a9wpCYS6.rinpGNjq6(322346522);
            }
            a9wpCYS6.VqSO4Lt(r15);
            if (f < 0.98f) {
                a9wpCYS6.rinpGNjq6(1257589155);
                HFMOOd6dn(clntcv2m.gkW2pCA((int) (f * 100.0f)), a9wpCYS6, r15);
            } else {
                a9wpCYS6.rinpGNjq6(322346522);
            }
            a9wpCYS6.VqSO4Lt(r15);
            if (z10 && Ads_z) {
                a9wpCYS6.rinpGNjq6(1257592233);
                HFMOOd6dn(clntcv2m.ckTbiE(), a9wpCYS6, r15);
            } else {
                a9wpCYS6.rinpGNjq6(322346522);
            }
            a9wpCYS6.VqSO4Lt(r15);
            int i10 = Ads_i8 & 458752;
            boolean z13 = i10 == 131072;
            Object NypfFTf2 = a9wpCYS6.NypfFTf();
            if (z13 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new D8TBvZC(dlg4i, 2);
                a9wpCYS6.IlzY9q(NypfFTf2);
            }
            OeH2scV0n oeH2scV0n6 = (OeH2scV0n) NypfFTf2;
            boolean z14 = i10 == 131072;
            Object NypfFTf3 = a9wpCYS6.NypfFTf();
            if (z14 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new D8TBvZC(dlg4i, 3);
                a9wpCYS6.IlzY9q(NypfFTf3);
            }
            int i11 = (Ads_i8 >> 12) & 14;
            wZgCypW(i11, a9wpCYS6, oeH2scV0n6, (OeH2scV0n) NypfFTf3, z2);
            if (z2 != (lQRhjGo != null)) {
                a9wpCYS6.rinpGNjq6(331014556);
                PoseTrack_SOH0xex.whjgU(z2 ? clntcv2m.pCkjqw3() : clntcv2m.AP6Mffu(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
                LyrUgTu(i11 | ((i7 << 3) & Token.DOT) | ((Ads_i8 >> 21) & 896), a9wpCYS7, oeH2scV0n4, oeH2scV0n3, z2);
                z5 = false;
                a9wpCYS2 = a9wpCYS7;
            } else {
                z5 = false;
                a9wpCYS6.rinpGNjq6(322346522);
                a9wpCYS2 = a9wpCYS6;
            }
            a9wpCYS2.VqSO4Lt(z5);
            String fSrzx9T = clntcv2m.fSrzx9T();
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(clntcv2m.cNMBn27(), clntcv2m.bWgUnjt());
            int ordinal = ijzpcrywg.ordinal();
            boolean ADIKda2 = (UI_i9 == 8388608) | a9wpCYS2.ADIKda(nypg7);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new Zlhfu0W(dlg4i2, nypg7, 1);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS2;
            ezDzCv6(fSrzx9T, w1oFEcp8, ordinal, (dLG4I) NypfFTf4, a9wpCYS8, 0);
            String KXDKy6VS = clntcv2m.KXDKy6VS();
            float f3 = nypg7.ul9uLJUM;
            PZx69Wt pZx69Wt = new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 1.0f);
            boolean z15 = ijzpcrywg == iJZPcrYwG.SMOOTH;
            boolean ADIKda3 = a9wpCYS8.ADIKda(nypg7) | (UI_i9 == 8388608);
            Object NypfFTf5 = a9wpCYS8.NypfFTf();
            if (ADIKda3 || NypfFTf5 == ss1Var) {
                NypfFTf5 = new Zlhfu0W(nypg7, dlg4i2, 2);
                a9wpCYS8.IlzY9q(NypfFTf5);
            }
            pCMOplmOO(KXDKy6VS, f3, pZx69Wt, z15, (dLG4I) NypfFTf5, a9wpCYS8, 0, 0);
            String aB2c1 = clntcv2m.aB2c1();
            List w1oFEcp82 = oq9Xze3p.w1oFEcp8(clntcv2m.jum9Kn(), clntcv2m.KFVXOEM());
            int ordinal2 = nypg7.l844Z.ordinal();
            boolean ADIKda4 = (UI_i9 == 8388608) | a9wpCYS8.ADIKda(nypg7);
            Object NypfFTf6 = a9wpCYS8.NypfFTf();
            if (ADIKda4 || NypfFTf6 == ss1Var) {
                NypfFTf6 = new Zlhfu0W(dlg4i2, nypg7, 3);
                a9wpCYS8.IlzY9q(NypfFTf6);
            }
            ezDzCv6(aB2c1, w1oFEcp82, ordinal2, (dLG4I) NypfFTf6, a9wpCYS8, 0);
            String yzolvGg2 = clntcv2m.yzolvGg();
            List w1oFEcp83 = oq9Xze3p.w1oFEcp8(clntcv2m.J0aYs(), clntcv2m.qpa2lv(), clntcv2m.sK86o());
            int ordinal3 = qcxformVar2.ordinal();
            boolean ADIKda5 = (UI_i9 == 8388608) | a9wpCYS8.ADIKda(nypg7);
            Object NypfFTf7 = a9wpCYS8.NypfFTf();
            if (ADIKda5 || NypfFTf7 == ss1Var) {
                NypfFTf7 = new Zlhfu0W(dlg4i2, nypg7, 4);
                a9wpCYS8.IlzY9q(NypfFTf7);
            }
            ezDzCv6(yzolvGg2, w1oFEcp83, ordinal3, (dLG4I) NypfFTf7, a9wpCYS8, 0);
            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS8;
            if (qcxformVar2 == qcxform.MOVE_LAYER) {
                a9wpCYS9.rinpGNjq6(332338256);
                PoseTrack_SOH0xex.whjgU(clntcv2m.WOvcIp(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS3 = a9wpCYS;
                z6 = false;
            } else {
                z6 = false;
                a9wpCYS9.rinpGNjq6(322346522);
                a9wpCYS3 = a9wpCYS9;
            }
            a9wpCYS3.VqSO4Lt(z6);
            if (Ads_z4) {
                a9wpCYS3.rinpGNjq6(332462938);
                String zyjstItd = clntcv2m.zyjstItd();
                float f4 = nypg7.HFMOOd6dn;
                PZx69Wt pZx69Wt2 = new PZx69Wt(1.0f, 2.0f);
                boolean ADIKda6 = (UI_i9 == 8388608) | a9wpCYS3.ADIKda(nypg7);
                Object NypfFTf8 = a9wpCYS3.NypfFTf();
                if (ADIKda6 || NypfFTf8 == ss1Var) {
                    NypfFTf8 = new Zlhfu0W(nypg7, dlg4i2, 5);
                    a9wpCYS3.IlzY9q(NypfFTf8);
                }
                PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS3;
                pCMOplmOO(zyjstItd, f4, pZx69Wt2, false, (dLG4I) NypfFTf8, a9wpCYS10, 0, 8);
                a9wpCYS4 = a9wpCYS10;
                r152 = 0;
            } else {
                r152 = 0;
                a9wpCYS3.rinpGNjq6(322346522);
                a9wpCYS4 = a9wpCYS3;
            }
            a9wpCYS4.VqSO4Lt(r152);
            xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, r152));
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(xckivj, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS4, 6);
            int hashCode2 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.w1oFEcp8) {
                a9wpCYS4.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS4.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi7, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi4, yzolvGg3);
            if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                b4nhmkOZi2 = b4nhmkOZi5;
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, b4nhmkOZi2);
            } else {
                b4nhmkOZi2 = b4nhmkOZi5;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi6, hnbcH2);
            EffectDef_vg0.ETXmI(clntcv2m.BquJ9gI(), false, jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), oeH2scV0n, a9wpCYS, ((Ads_i8 >> 9) & 7168) | 48, 0);
            EffectDef_vg0.ETXmI(clntcv2m.eBzj9N(), false, jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), oeH2scV0n2, a9wpCYS, ((Ads_i8 >> 15) & 7168) | 48, 0);
            a9wpCYS.VqSO4Lt(true);
            xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux3);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
            PoseTrack_SOH0xex.whjgU(clntcv2m.DKPo68eHk(), jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), j4, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
            int i12 = i7 >> 6;
            androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(z3, dlg4i3, K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f), false, PoseTrack_HQZUzW.K9OlLG(j2, j3, j4, j5, 0L, a9wpCYS, 65484), a9wpCYS, (i12 & 14) | 384 | (i12 & Token.DOT), 88);
            a9wpCYS5 = a9wpCYS;
            a9wpCYS5.VqSO4Lt(true);
            if (z3) {
                a9wpCYS5.rinpGNjq6(1257691999);
                PoseTrack_SOH0xex.whjgU(clntcv2m.JkxGXwEG(), null, XcKdE5p6S.DeqBrqJkz, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS5 = a9wpCYS;
                z7 = false;
            } else {
                z7 = false;
                a9wpCYS5.rinpGNjq6(322346522);
            }
            a9wpCYS5.VqSO4Lt(z7);
            if (lQRhjGo != null) {
                a9wpCYS5.rinpGNjq6(1257695655);
                EffectDef_vg0.ETXmI(clntcv2m.vnhhF08tq(), false, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), oeH2scV0n3, a9wpCYS5, ((Ads_i8 >> 18) & 7168) | 432, 0);
                z8 = false;
            } else {
                z8 = false;
                a9wpCYS5.rinpGNjq6(322346522);
            }
            a9wpCYS5.VqSO4Lt(z8);
            if (z10) {
                a9wpCYS5.rinpGNjq6(1257699321);
                EffectDef_vg0.ETXmI(clntcv2m.ms5NDgNc(), false, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), oeH2scV0n5, a9wpCYS5, ((i7 << 6) & 7168) | 432, 0);
                z9 = false;
            } else {
                z9 = false;
                a9wpCYS5.rinpGNjq6(322346522);
            }
            a9wpCYS5.VqSO4Lt(z9);
        } else {
            a9wpCYS5.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS5.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: oEA8eYq2a
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    EffectDef_BglaSBzKQ.yzolvGg(PoseTrack_jmuqr.this, nypg7, f, Ads_z, z2, dlg4i, oeH2scV0n, dlg4i2, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, z3, dlg4i3, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }
}
