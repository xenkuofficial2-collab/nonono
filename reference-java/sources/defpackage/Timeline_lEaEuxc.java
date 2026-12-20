package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.nio.ByteBuffer;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Timeline_lEaEuxc {
    public static PKZt48 A05T2PMh;
    public static final h7SNN AAWjF6fH;
    public static PKZt48 ABtCvv;
    public static final h7SNN ADIKda;
    public static final float BeCsUfuE;
    public static final h7SNN DeqBrqJkz;
    public static final h7SNN ETXmI;
    public static PKZt48 EdgpIq;
    public static final h7SNN HFMOOd6dn;
    public static final h7SNN HyZdy;
    public static final h7SNN IexGxNR;
    public static final h7SNN JDp16;
    public static final h7SNN K9OlLG;
    public static final h7SNN LjzdkTaiR;
    public static final h7SNN LyrUgTu;
    public static final char[] NypfFTf;
    public static final EgQKZ Nz1TwXGk;
    public static final h7SNN O6GpiiET;
    public static final h7SNN QVd7WzeM;
    public static final h7SNN UgSSdblux;
    public static final String[] UhKhm3qDn;
    public static final h7SNN VqSO4Lt;
    public static final h7SNN YjE2wtb2;
    public static final h7SNN efpUr;
    public static final h7SNN j8bBm6Bc;
    public static final DH5Fzgk jFnKp;
    public static final h7SNN kYyJL6z;
    public static final DH5Fzgk l844Z;
    public static final h7SNN lfEweIeJ;
    public static final h7SNN nccOKIk2y;
    public static final EgQKZ nxY6Wnl;
    public static final h7SNN pCMOplmOO;
    public static final h7SNN qLct9R1Ik;
    public static final h7SNN rDKpR1;
    public static final h7SNN rGxYDgGQl;
    public static final h7SNN rj2oTU;
    public static final h7SNN u7AVZt5;
    public static final float udFZ2CUi;
    public static final h7SNN ul9uLJUM;
    public static final h7SNN v1apS;
    public static final float vnhhF08tq;
    public static final MLInfer_p40 w1oFEcp8;
    public static final h7SNN wDcZsq;
    public static final h7SNN wG8XtF;
    public static final h7SNN wZgCypW;
    public static final h7SNN yzolvGg;
    public static final DH5Fzgk f6rOkeW = DH5Fzgk.ETXmI;
    public static final float whjgU = 1.0f;
    public static final Class[] ezDzCv6 = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    static {
        h7SNN h7snn = h7SNN.rGxYDgGQl;
        ul9uLJUM = h7snn;
        DH5Fzgk dH5Fzgk = DH5Fzgk.QVd7WzeM;
        l844Z = dH5Fzgk;
        h7SNN h7snn2 = h7SNN.K9OlLG;
        UgSSdblux = h7snn2;
        HFMOOd6dn = h7snn2;
        pCMOplmOO = h7snn2;
        ADIKda = h7snn2;
        AAWjF6fH = h7snn2;
        QVd7WzeM = h7snn2;
        h7SNN h7snn3 = h7SNN.ADIKda;
        ETXmI = h7snn3;
        yzolvGg = h7snn2;
        LyrUgTu = h7snn3;
        h7SNN h7snn4 = h7SNN.VqSO4Lt;
        wZgCypW = h7snn4;
        K9OlLG = h7snn3;
        VqSO4Lt = h7snn3;
        qLct9R1Ik = h7snn3;
        rj2oTU = h7snn2;
        rGxYDgGQl = h7snn;
        O6GpiiET = h7snn4;
        v1apS = h7snn;
        LjzdkTaiR = h7snn4;
        kYyJL6z = h7snn4;
        u7AVZt5 = h7snn2;
        nccOKIk2y = h7snn4;
        efpUr = h7snn4;
        wG8XtF = h7snn4;
        YjE2wtb2 = h7snn4;
        wDcZsq = h7snn4;
        JDp16 = h7SNN.qLct9R1Ik;
        rDKpR1 = h7snn4;
        lfEweIeJ = h7snn4;
        j8bBm6Bc = h7SNN.QVd7WzeM;
        Nz1TwXGk = EgQKZ.ETXmI;
        IexGxNR = h7SNN.ETXmI;
        BeCsUfuE = 6.0f;
        jFnKp = dH5Fzgk;
        h7SNN h7snn5 = h7SNN.AAWjF6fH;
        HyZdy = h7snn5;
        DeqBrqJkz = h7snn5;
        nxY6Wnl = EgQKZ.ADIKda;
        vnhhF08tq = 48.0f;
        udFZ2CUi = 68.0f;
        NypfFTf = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'Ads_b', 'c', 'd', 'e', 'f'};
        w1oFEcp8 = new MLInfer_p40(19);
        UhKhm3qDn = new String[]{"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};
    }

    public static Provider A05T2PMh() {
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(UhKhm3qDn[i]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static final void AAWjF6fH(Zz9gPye zz9gPye, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Zz9gPye zz9gPye2;
        boolean z2;
        String M4LT3R;
        boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean Ads_z4;
        Ag92vGOx1 ag92vGOx1;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(1804994515);
        int i2 = i | (a9wpCYS3.HFMOOd6dn(zz9gPye) ? 4 : 2) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS3.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS3.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            tjvwl whjgU2 = kw71SC.whjgU(14.0f);
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
            long j = XcKdE5p6S.QVd7WzeM;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(UgSSdblux2, j, whjgU2), Ads_z ? 2.0f : 1.0f, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rGxYDgGQl, whjgU2), false, null, null, oeH2scV0n, 15), 16.0f, 14.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(3.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, layoutWeightElement);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH2);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx12);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH3);
            aRiy19 ariy19 = zz9gPye.whjgU;
            int ordinal = ariy19.ordinal();
            if (ordinal != 0) {
                z2 = true;
                if (ordinal == 1) {
                    M4LT3R = clntcv2m.ovxST();
                } else if (ordinal == 2) {
                    M4LT3R = clntcv2m.hlInMcT9v();
                } else {
                    if (ordinal != 3) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                    M4LT3R = zz9gPye.f6rOkeW;
                }
            } else {
                z2 = true;
                M4LT3R = clntcv2m.M4LT3R();
            }
            long j2 = XcKdE5p6S.nxY6Wnl;
            long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(12);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            PoseTrack_SOH0xex.whjgU(M4LT3R, null, j2, kYyJL6z2, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            if (ariy19 == aRiy19.YEAR) {
                a9wpCYS.rinpGNjq6(-477381058);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx12, 8.0f));
                z3 = false;
                ul9uLJUM(clntcv2m.CfEtv(), a9wpCYS, 0);
            } else {
                z3 = false;
                a9wpCYS.rinpGNjq6(-487617103);
            }
            a9wpCYS.VqSO4Lt(z3);
            a9wpCYS.VqSO4Lt(true);
            String str = zz9gPye.ezDzCv6;
            String EdgpIq2 = EdgpIq(clntcv2m, ariy19);
            if (EdgpIq2 != null) {
                str = clntcv2m.U9bDTX(str, EdgpIq2);
            }
            zz9gPye2 = zz9gPye;
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(17), null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            Integer num = zz9gPye2.HFMOOd6dn;
            if (num == null) {
                a9wpCYS.rinpGNjq6(-613161091);
                Ads_z4 = false;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS2 = a9wpCYS;
            } else {
                a9wpCYS.rinpGNjq6(-613161090);
                PoseTrack_SOH0xex.whjgU(clntcv2m.VpEmFpT(num.intValue()), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                Ads_z4 = false;
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
            Integer num2 = zz9gPye2.pCMOplmOO;
            if (num2 == null) {
                a9wpCYS2.rinpGNjq6(540710746);
                a9wpCYS2.VqSO4Lt(Ads_z4);
                a9wpCYS3 = a9wpCYS2;
                ag92vGOx1 = ag92vGOx12;
            } else {
                a9wpCYS2.rinpGNjq6(540710747);
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
                ag92vGOx1 = ag92vGOx12;
                PoseTrack_SOH0xex.whjgU(clntcv2m.k82znm5Q(num2.intValue()), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx12, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597872, 0, 262056);
                a9wpCYS3 = a9wpCYS4;
                a9wpCYS3.VqSO4Lt(false);
            }
            xxxBs8 wZgCypW3 = K1RHrz.wZgCypW(ag92vGOx1, 20.0f);
            long j3 = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.v1apS;
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(MediaCodec_X5PRUel.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(wZgCypW3, 2.0f, j3, tjvwlVar), 4.0f), Ads_z ? XcKdE5p6S.LjzdkTaiR : j, tjvwlVar), a9wpCYS3, 0);
            a9wpCYS3.VqSO4Lt(true);
        } else {
            zz9gPye2 = zz9gPye;
            a9wpCYS3.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS3.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_aDsHfHm5X(zz9gPye2, Ads_z, oeH2scV0n, i);
        }
    }

    public static HashSet ABtCvv(ArrayList arrayList, Set set) {
        set.getClass();
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv2 < 16) {
            ABtCvv2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((I4m96r) obj).f6rOkeW, obj);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            I4m96r i4m96r = (I4m96r) obj2;
            String[] strArr = {i4m96r.f6rOkeW};
            HashSet hashSet = new HashSet(P70L5.ABtCvv(1));
            vgE25n5N.ofb4fG(strArr, hashSet);
            String str = i4m96r.whjgU;
            while (str != null && linkedHashMap.containsKey(str) && hashSet.add(str)) {
                if (set.contains(str)) {
                    break;
                }
                I4m96r i4m96r2 = (I4m96r) linkedHashMap.get(str);
                str = i4m96r2 != null ? i4m96r2.whjgU : null;
            }
            arrayList2.add(obj2);
        }
        HashSet hashSet2 = new HashSet();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            hashSet2.add(((I4m96r) obj3).f6rOkeW);
        }
        return hashSet2;
    }

    public static final void ADIKda(final OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        Object obj;
        bcOBOeMNL bcoboemnl;
        Context context;
        Object obj2;
        Object obj3;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1612166803);
        int i2 = i | 48;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Context context2 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (NypfFTf2 == obj4) {
                NypfFTf2 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final umLoksz umloksz = (umLoksz) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj4) {
                NypfFTf3 = new RbHtkTk();
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final RbHtkTk rbHtkTk = (RbHtkTk) NypfFTf3;
            final bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            bcOBOeMNL wZgCypW3 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.ul9uLJUM, a9wpCYS);
            final bcOBOeMNL wZgCypW4 = EffectDef_lpDEzQ097.wZgCypW(BillingSubscriptionManager.l844Z, a9wpCYS);
            final bcOBOeMNL wZgCypW5 = EffectDef_lpDEzQ097.wZgCypW(BillingSubscriptionManager.pCMOplmOO, a9wpCYS);
            final bcOBOeMNL wZgCypW6 = EffectDef_lpDEzQ097.wZgCypW(BillingSubscriptionManager.AAWjF6fH, a9wpCYS);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj4) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf4;
            Iterator it = ((List) wZgCypW5.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((Zz9gPye) obj).f6rOkeW, (String) bcoboemnl2.getValue())) {
                        break;
                    }
                }
            }
            Zz9gPye zz9gPye = (Zz9gPye) obj;
            if (zz9gPye == null) {
                DataModel_eQlr9C eqlr9c = MZ0JgHC.f6rOkeW;
                List list = (List) wZgCypW5.getValue();
                list.getClass();
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        bcoboemnl = wZgCypW3;
                        context = context2;
                        obj2 = null;
                        break;
                    } else {
                        obj2 = it2.next();
                        bcoboemnl = wZgCypW3;
                        context = context2;
                        if (((Zz9gPye) obj2).whjgU == aRiy19.YEAR) {
                            break;
                        }
                        wZgCypW3 = bcoboemnl;
                        context2 = context;
                    }
                }
                Zz9gPye zz9gPye2 = (Zz9gPye) obj2;
                if (zz9gPye2 == null) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it3.next();
                        Iterator it4 = it3;
                        if (((Zz9gPye) obj3).whjgU == aRiy19.MONTH) {
                            break;
                        } else {
                            it3 = it4;
                        }
                    }
                    Zz9gPye zz9gPye3 = (Zz9gPye) obj3;
                    zz9gPye = zz9gPye3 == null ? (Zz9gPye) BVWVeKmIb.Jtx7w0m(list) : zz9gPye3;
                } else {
                    zz9gPye = zz9gPye2;
                }
            } else {
                bcoboemnl = wZgCypW3;
                context = context2;
            }
            final Zz9gPye zz9gPye4 = zz9gPye;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj4) {
                NypfFTf5 = new GLRender_yfKa3Cq9(13, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            int i3 = 0;
            EffectDef_q6Jrxn.whjgU(false, (OeH2scV0n) NypfFTf5, a9wpCYS, 0, 1);
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf6 == obj4) {
                NypfFTf6 = new FIMN2b8H(clntcv2m, rbHtkTk, (Skjdi) null, i3);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf6, RHta768t.f6rOkeW);
            long j = XcKdE5p6S.ADIKda;
            FillElement fillElement = K1RHrz.ezDzCv6;
            PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-422904013, new OSNtiTMrU(rbHtkTk, i3), a9wpCYS);
            final bcOBOeMNL bcoboemnl3 = bcoboemnl;
            final Context context3 = context;
            EffectDef_kkE67MZZm.ezDzCv6(fillElement, null, null, ABtCvv2, null, 0, j, 0L, null, EffectDef_ahYTF0COw.ABtCvv(-414770820, new GDlMcAC() { // from class: YL7Rqur
                /* JADX WARN: Removed duplicated region for block: B:61:0x0587  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x05fe  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0615  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0640 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0675 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:85:0x0602  */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj5, Object obj6, Object obj7) {
                    PoseTrack_B4nhmkOZi b4nhmkOZi;
                    Context context4;
                    de0C1i de0c1i;
                    ss1 ss1Var;
                    Zz9gPye zz9gPye5;
                    int i4;
                    ss1 ss1Var2;
                    Context context5;
                    Ag92vGOx1 ag92vGOx1;
                    boolean Ads_z;
                    int hashCode;
                    boolean ADIKda3;
                    Object NypfFTf7;
                    boolean ADIKda4;
                    Object NypfFTf8;
                    zFzmRRpJ zfzmrrpj = (zFzmRRpJ) obj5;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj6;
                    int intValue = ((Integer) obj7).intValue();
                    zfzmrrpj.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(zfzmrrpj) ? 4 : 2;
                    }
                    byte Ads_b = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        xxxBs8 wZgCypW7 = MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(MediaCodec_X5PRUel.yzolvGg(K1RHrz.ezDzCv6, zfzmrrpj), PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 20.0f, 12.0f);
                        xCKivj xckivj = new xCKivj(16.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS2, 6);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW7);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi4);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
                        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi4);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
                        xxxBs8 f6rOkeW3 = BJ6if9D7.f6rOkeW.f6rOkeW(ag92vGOx12, DepthMeshTextureRenderer.LyrUgTu);
                        clnTCv2M clntcv2m2 = clntcv2m;
                        PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(866833186, new EffectDef_ZiYWu(17, clntcv2m2), a9wpCYS2);
                        OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                        EffectDef_ts0.ADIKda(oeH2scV0n2, f6rOkeW3, false, null, null, ABtCvv3, a9wpCYS2, 1572864, 60);
                        a9wpCYS2.VqSO4Lt(true);
                        uTZMx f6rOkeW4 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS2, 6);
                        int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx12);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg4);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                            b4nhmkOZi = b4nhmkOZi4;
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi);
                        } else {
                            b4nhmkOZi = b4nhmkOZi4;
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = b4nhmkOZi;
                        clnTCv2M clntcv2m3 = clntcv2m2;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.MuLSpKL(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(30), null, ZSYDwg6.VqSO4Lt, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        PoseTrack_SOH0xex.whjgU(clntcv2m3.YsOwaCNZt(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                        a9wpCYS3.VqSO4Lt(true);
                        uTZMx f6rOkeW5 = f5wae.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS3, 6);
                        int hashCode5 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx12);
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW5);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg5);
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS3, hashCode5, b4nhmkOZi6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH4);
                        a9wpCYS3.rinpGNjq6(1084483475);
                        Iterator it5 = oq9Xze3p.w1oFEcp8(clntcv2m3.NJ7aQgMI(), clntcv2m3.bAEcY(), clntcv2m3.zgUf2R6D3(), clntcv2m3.rtcZU(), clntcv2m3.iVUmm(), clntcv2m3.BFsDGWV()).iterator();
                        while (it5.hasNext()) {
                            Timeline_lEaEuxc.whjgU((String) it5.next(), a9wpCYS3, 0);
                        }
                        a9wpCYS3.VqSO4Lt(false);
                        a9wpCYS3.VqSO4Lt(true);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.pCMOplmOO(ag92vGOx12, 4.0f));
                        boolean booleanValue = ((Boolean) bcoboemnl3.getValue()).booleanValue();
                        int i5 = 5;
                        Context context6 = context3;
                        de0C1i de0c1i2 = wZgCypW2;
                        ss1 ss1Var3 = FIgRr.f6rOkeW;
                        if (!booleanValue) {
                            a9wpCYS3.rinpGNjq6(1782315068);
                            boolean ADIKda5 = a9wpCYS3.ADIKda(context6);
                            Object NypfFTf9 = a9wpCYS3.NypfFTf();
                            if (ADIKda5 || NypfFTf9 == ss1Var3) {
                                NypfFTf9 = new Analytics_XYyjqFp(context6, 4);
                                a9wpCYS3.IlzY9q(NypfFTf9);
                            }
                            Timeline_lEaEuxc.pCMOplmOO((OeH2scV0n) NypfFTf9, a9wpCYS3, 0);
                            a9wpCYS3.VqSO4Lt(false);
                        } else if (((Boolean) de0c1i2.getValue()).booleanValue()) {
                            a9wpCYS3.rinpGNjq6(1782317650);
                            boolean ADIKda6 = a9wpCYS3.ADIKda(context6);
                            Object NypfFTf10 = a9wpCYS3.NypfFTf();
                            if (ADIKda6 || NypfFTf10 == ss1Var3) {
                                NypfFTf10 = new Analytics_XYyjqFp(context6, i5);
                                a9wpCYS3.IlzY9q(NypfFTf10);
                            }
                            Timeline_lEaEuxc.f6rOkeW(oeH2scV0n2, (OeH2scV0n) NypfFTf10, a9wpCYS3, 0);
                            a9wpCYS3.VqSO4Lt(false);
                        } else {
                            de0C1i de0c1i3 = wZgCypW4;
                            if (((IR1o9YFUW) de0c1i3.getValue()) == IR1o9YFUW.ADIKda) {
                                a9wpCYS3.rinpGNjq6(1782321845);
                                xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, 24.0f, 1);
                                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                                int hashCode6 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                SLvc5Mh yzolvGg6 = a9wpCYS3.yzolvGg();
                                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, K9OlLG2);
                                msyZfDThs.whjgU.getClass();
                                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                                a9wpCYS3.WfEYtijf();
                                if (a9wpCYS3.w1oFEcp8) {
                                    a9wpCYS3.ETXmI(kJ6awnFR52);
                                } else {
                                    a9wpCYS3.tbvUv();
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg6);
                                PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                                if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode6))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS3, hashCode6, b4nhmkOZi7);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH5);
                                de0c1i = de0c1i2;
                                ss1Var = ss1Var3;
                                context4 = context6;
                                PoseTrack_pRyIHDHp.f6rOkeW(null, XcKdE5p6S.LjzdkTaiR, TimelineKeyframeEngine.ezDzCv6, 0L, 0, TimelineKeyframeEngine.ezDzCv6, a9wpCYS3, 48, 61);
                                a9wpCYS3 = a9wpCYS3;
                                a9wpCYS3.VqSO4Lt(true);
                                a9wpCYS3.VqSO4Lt(false);
                            } else {
                                context4 = context6;
                                de0c1i = de0c1i2;
                                ss1Var = ss1Var3;
                                if (((IR1o9YFUW) de0c1i3.getValue()) == IR1o9YFUW.QVd7WzeM) {
                                    a9wpCYS3.rinpGNjq6(1782330632);
                                    String ni3GddxR9 = clntcv2m3.ni3GddxR9();
                                    Object NypfFTf11 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf11 == ss1Var) {
                                        NypfFTf11 = new ajrZqa8t5(10);
                                        a9wpCYS3.IlzY9q(NypfFTf11);
                                    }
                                    Timeline_lEaEuxc.QVd7WzeM(ni3GddxR9, (OeH2scV0n) NypfFTf11, a9wpCYS3, 48);
                                    a9wpCYS3.VqSO4Lt(false);
                                } else {
                                    bcOBOeMNL bcoboemnl4 = wZgCypW5;
                                    if (((List) bcoboemnl4.getValue()).isEmpty()) {
                                        a9wpCYS3.rinpGNjq6(1782334536);
                                        String j1o6b = clntcv2m3.j1o6b();
                                        Object NypfFTf12 = a9wpCYS3.NypfFTf();
                                        if (NypfFTf12 == ss1Var) {
                                            NypfFTf12 = new ajrZqa8t5(11);
                                            a9wpCYS3.IlzY9q(NypfFTf12);
                                        }
                                        Timeline_lEaEuxc.QVd7WzeM(j1o6b, (OeH2scV0n) NypfFTf12, a9wpCYS3, 48);
                                        a9wpCYS3.VqSO4Lt(false);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(-582060824);
                                        a9wpCYS3.rinpGNjq6(1782338569);
                                        Iterator it6 = ((List) bcoboemnl4.getValue()).iterator();
                                        while (true) {
                                            boolean hasNext = it6.hasNext();
                                            zz9gPye5 = zz9gPye4;
                                            if (!hasNext) {
                                                break;
                                            }
                                            Zz9gPye zz9gPye6 = (Zz9gPye) it6.next();
                                            boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(zz9gPye6.f6rOkeW, zz9gPye5 != null ? zz9gPye5.f6rOkeW : null);
                                            boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(zz9gPye6);
                                            Object NypfFTf13 = a9wpCYS3.NypfFTf();
                                            if (HFMOOd6dn2 || NypfFTf13 == ss1Var) {
                                                NypfFTf13 = new Billing_d7QC5z58(zz9gPye6, 24, bcoboemnl2);
                                                a9wpCYS3.IlzY9q(NypfFTf13);
                                            }
                                            Timeline_lEaEuxc.AAWjF6fH(zz9gPye6, efpUr2, (OeH2scV0n) NypfFTf13, a9wpCYS3, 0);
                                        }
                                        a9wpCYS3.VqSO4Lt(false);
                                        if (zz9gPye5 == null) {
                                            a9wpCYS3.rinpGNjq6(-581725033);
                                            a9wpCYS3.VqSO4Lt(false);
                                            ss1Var2 = ss1Var;
                                            Ads_z = false;
                                            ag92vGOx1 = ag92vGOx12;
                                            context5 = context4;
                                            i4 = 13;
                                        } else {
                                            a9wpCYS3.rinpGNjq6(-581725032);
                                            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 56.0f);
                                            Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
                                            PoseTrack_ZG7Yauy f6rOkeW6 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.ADIKda, a9wpCYS3);
                                            tjvwl whjgU2 = kw71SC.whjgU(16.0f);
                                            boolean ADIKda7 = a9wpCYS3.ADIKda(context4) | a9wpCYS3.HFMOOd6dn(zz9gPye5);
                                            Object NypfFTf14 = a9wpCYS3.NypfFTf();
                                            if (ADIKda7 || NypfFTf14 == ss1Var) {
                                                NypfFTf14 = new Billing_d7QC5z58(context4, 25, zz9gPye5);
                                                a9wpCYS3.IlzY9q(NypfFTf14);
                                            }
                                            i4 = 13;
                                            ss1Var2 = ss1Var;
                                            context5 = context4;
                                            EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf14, pCMOplmOO2, false, whjgU2, f6rOkeW6, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-774956412, new PoseTrack_VBxM8JI(zz9gPye5, 13, clntcv2m3), a9wpCYS3), a9wpCYS3, 805306416, 484);
                                            aRiy19 ariy19 = zz9gPye5.whjgU;
                                            String str = zz9gPye5.ezDzCv6;
                                            String EdgpIq2 = Timeline_lEaEuxc.EdgpIq(clntcv2m3, ariy19);
                                            if (EdgpIq2 == null) {
                                                EdgpIq2 = zz9gPye5.f6rOkeW;
                                            }
                                            Integer num = zz9gPye5.HFMOOd6dn;
                                            String zIrTe = num != null ? clntcv2m3.zIrTe(num.intValue(), str, EdgpIq2) : clntcv2m3.WcJQ8TJs(str, EdgpIq2);
                                            ag92vGOx1 = ag92vGOx12;
                                            clntcv2m3 = clntcv2m3;
                                            Ads_z = false;
                                            PoseTrack_SOH0xex.whjgU(zIrTe, K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, new SZcY8lIx(3), EffectDef_swMCD5Wa.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS3, 25008, 48, 259048);
                                            a9wpCYS3 = a9wpCYS3;
                                            a9wpCYS3.VqSO4Lt(false);
                                        }
                                        a9wpCYS3.VqSO4Lt(Ads_z);
                                        if (((Boolean) wZgCypW6.getValue()).booleanValue() || ((Boolean) de0c1i.getValue()).booleanValue()) {
                                            a9wpCYS3.rinpGNjq6(-588014436);
                                        } else {
                                            a9wpCYS3.rinpGNjq6(-580296242);
                                            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                                            PoseTrack_SOH0xex.whjgU(clntcv2m3.wJeV5k(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(i4), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
                                            a9wpCYS3 = a9wpCYS4;
                                        }
                                        a9wpCYS3.VqSO4Lt(Ads_z);
                                        xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                                        wf0ukyY f6rOkeW7 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.l844Z, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
                                        hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                        SLvc5Mh yzolvGg7 = a9wpCYS3.yzolvGg();
                                        xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux3);
                                        msyZfDThs.whjgU.getClass();
                                        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                                        a9wpCYS3.WfEYtijf();
                                        if (a9wpCYS3.w1oFEcp8) {
                                            a9wpCYS3.ETXmI(kJ6awnFR53);
                                        } else {
                                            a9wpCYS3.tbvUv();
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW7);
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg7);
                                        PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                                        if (!a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi8);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH6);
                                        umLoksz umloksz2 = umloksz;
                                        clnTCv2M clntcv2m4 = clntcv2m3;
                                        ADIKda3 = a9wpCYS3.ADIKda(umloksz2) | a9wpCYS3.ADIKda(clntcv2m4);
                                        NypfFTf7 = a9wpCYS3.NypfFTf();
                                        ss1 ss1Var4 = ss1Var2;
                                        if (!ADIKda3 || NypfFTf7 == ss1Var4) {
                                            NypfFTf7 = new GLRender_XMYt1(1, umloksz2, clntcv2m4, rbHtkTk);
                                            a9wpCYS3.IlzY9q(NypfFTf7);
                                        }
                                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf7, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1046935867, new PoseTrack_X6DnFSA29(5, clntcv2m4), a9wpCYS3), a9wpCYS3, 805306368, 510);
                                        Context context7 = context5;
                                        ADIKda4 = a9wpCYS3.ADIKda(context7);
                                        NypfFTf8 = a9wpCYS3.NypfFTf();
                                        if (!ADIKda4 || NypfFTf8 == ss1Var4) {
                                            NypfFTf8 = new Analytics_XYyjqFp(context7, 3);
                                            a9wpCYS3.IlzY9q(NypfFTf8);
                                        }
                                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf8, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1554804818, new PoseTrack_X6DnFSA29(4, clntcv2m4), a9wpCYS3), a9wpCYS3, 805306368, 510);
                                        a9wpCYS3.VqSO4Lt(true);
                                        a9wpCYS3.VqSO4Lt(true);
                                    }
                                }
                            }
                            ss1Var2 = ss1Var;
                            Ads_z = false;
                            ag92vGOx1 = ag92vGOx12;
                            context5 = context4;
                            i4 = 13;
                            if (((Boolean) wZgCypW6.getValue()).booleanValue()) {
                            }
                            a9wpCYS3.rinpGNjq6(-588014436);
                            a9wpCYS3.VqSO4Lt(Ads_z);
                            xxxBs8 UgSSdblux32 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                            wf0ukyY f6rOkeW72 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.l844Z, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
                            hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                            SLvc5Mh yzolvGg72 = a9wpCYS3.yzolvGg();
                            xxxBs8 hnbcH62 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux32);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR532 = aeKBw8qF.whjgU;
                            a9wpCYS3.WfEYtijf();
                            if (a9wpCYS3.w1oFEcp8) {
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW72);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg72);
                            PoseTrack_B4nhmkOZi b4nhmkOZi82 = aeKBw8qF.HFMOOd6dn;
                            if (!a9wpCYS3.w1oFEcp8) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi82);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH62);
                            umLoksz umloksz22 = umloksz;
                            clnTCv2M clntcv2m42 = clntcv2m3;
                            ADIKda3 = a9wpCYS3.ADIKda(umloksz22) | a9wpCYS3.ADIKda(clntcv2m42);
                            NypfFTf7 = a9wpCYS3.NypfFTf();
                            ss1 ss1Var42 = ss1Var2;
                            if (!ADIKda3) {
                            }
                            NypfFTf7 = new GLRender_XMYt1(1, umloksz22, clntcv2m42, rbHtkTk);
                            a9wpCYS3.IlzY9q(NypfFTf7);
                            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf7, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1046935867, new PoseTrack_X6DnFSA29(5, clntcv2m42), a9wpCYS3), a9wpCYS3, 805306368, 510);
                            Context context72 = context5;
                            ADIKda4 = a9wpCYS3.ADIKda(context72);
                            NypfFTf8 = a9wpCYS3.NypfFTf();
                            if (!ADIKda4) {
                            }
                            NypfFTf8 = new Analytics_XYyjqFp(context72, 3);
                            a9wpCYS3.IlzY9q(NypfFTf8);
                            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf8, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1554804818, new PoseTrack_X6DnFSA29(4, clntcv2m42), a9wpCYS3), a9wpCYS3, 805306368, 510);
                            a9wpCYS3.VqSO4Lt(true);
                            a9wpCYS3.VqSO4Lt(true);
                        }
                        context5 = context6;
                        de0c1i = de0c1i2;
                        ss1Var2 = ss1Var3;
                        Ads_z = false;
                        ag92vGOx1 = ag92vGOx12;
                        i4 = 13;
                        if (((Boolean) wZgCypW6.getValue()).booleanValue()) {
                        }
                        a9wpCYS3.rinpGNjq6(-588014436);
                        a9wpCYS3.VqSO4Lt(Ads_z);
                        xxxBs8 UgSSdblux322 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        wf0ukyY f6rOkeW722 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.l844Z, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
                        hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg722 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH622 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux322);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5322 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW722);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg722);
                        PoseTrack_B4nhmkOZi b4nhmkOZi822 = aeKBw8qF.HFMOOd6dn;
                        if (!a9wpCYS3.w1oFEcp8) {
                        }
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi822);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH622);
                        umLoksz umloksz222 = umloksz;
                        clnTCv2M clntcv2m422 = clntcv2m3;
                        ADIKda3 = a9wpCYS3.ADIKda(umloksz222) | a9wpCYS3.ADIKda(clntcv2m422);
                        NypfFTf7 = a9wpCYS3.NypfFTf();
                        ss1 ss1Var422 = ss1Var2;
                        if (!ADIKda3) {
                        }
                        NypfFTf7 = new GLRender_XMYt1(1, umloksz222, clntcv2m422, rbHtkTk);
                        a9wpCYS3.IlzY9q(NypfFTf7);
                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf7, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1046935867, new PoseTrack_X6DnFSA29(5, clntcv2m422), a9wpCYS3), a9wpCYS3, 805306368, 510);
                        Context context722 = context5;
                        ADIKda4 = a9wpCYS3.ADIKda(context722);
                        NypfFTf8 = a9wpCYS3.NypfFTf();
                        if (!ADIKda4) {
                        }
                        NypfFTf8 = new Analytics_XYyjqFp(context722, 3);
                        a9wpCYS3.IlzY9q(NypfFTf8);
                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf8, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1554804818, new PoseTrack_X6DnFSA29(4, clntcv2m422), a9wpCYS3), a9wpCYS3, 805306368, 510);
                        a9wpCYS3.VqSO4Lt(true);
                        a9wpCYS3.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 806882304, 438);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new jyMVRI(oeH2scV0n, xxxbs82, i, 1);
        }
    }

    public static final void BeCsUfuE(Context context) {
        Object qTFpCLH;
        context.getClass();
        String packageName = context.getPackageName();
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
            qTFpCLH = RHta768t.f6rOkeW;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            } catch (Throwable unused) {
            }
        }
    }

    public static final double DeqBrqJkz(ArrayList arrayList, double d, double[] dArr, double[] dArr2, double d2, LEH3aiY lEH3aiY) {
        double sqrt;
        int size = arrayList.size();
        double d3 = 0.0d;
        for (int i = 0; i < size; i++) {
            double[] ezDzCv62 = lEH3aiY.ezDzCv6(((double[]) arrayList.get(i))[0], ((double[]) arrayList.get(i))[1], ((double[]) arrayList.get(i))[2]);
            double d4 = ezDzCv62[2];
            if (d4 <= 1.0E-9d) {
                sqrt = 1000000.0d;
            } else {
                double d5 = ((ezDzCv62[0] * d) / d4) - dArr[i];
                double d6 = ((ezDzCv62[1] * d) / d4) - dArr2[i];
                sqrt = Math.sqrt((d6 * d6) + (d5 * d5));
            }
            double d7 = sqrt;
            d3 += d7 <= d2 ? 0.5d * d7 * d7 : lwH0w.f6rOkeW(d2, 0.5d, d7, d2);
        }
        return d3;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0261 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(final DataModel_ku1nCC8J ku1ncc8j, final String str, final String str2, final ixQaRVkBD ixqarvkbd, final long j, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        d1j8kzvbl d1j8kzvblVar;
        HZG6iE9 hZG6iE9;
        BR5hKZl9 bR5hKZl9;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        int i2;
        int i3;
        List UgSSdblux2;
        List rGxYDgGQl2;
        Object obj;
        Object obj2;
        long j2 = j;
        ku1ncc8j.getClass();
        ixqarvkbd.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(1075587143);
        int i4 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304) | i | (a9wpCYS.HFMOOd6dn(ku1ncc8j) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str2) ? 256 : Token.CATCH) | (a9wpCYS.l844Z(ixqarvkbd.ordinal()) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j2) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i4 & 1, (4793491 & i4) != 4793490)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            if (str != null) {
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str)) {
                            break;
                        }
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj2;
                if (wrzndvw != null) {
                    bR5hKZl9 = wrzndvw.ul9uLJUM;
                    if (bR5hKZl9 != null || (rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9)) == null) {
                        xsf5ve8ae = null;
                    } else {
                        Iterator it = rGxYDgGQl2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            } else {
                                obj = it.next();
                                if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj).f6rOkeW, str2)) {
                                    break;
                                }
                            }
                        }
                        xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                    }
                    List pKfbhz1 = (xsf5ve8ae != null || (UgSSdblux2 = xsf5ve8ae.UgSSdblux(ixqarvkbd)) == null) ? null : BVWVeKmIb.pKfbhz1(UgSSdblux2, new Z7Ehm3(25));
                    if (xsf5ve8ae != null || pKfbhz1 == null || pKfbhz1.size() < 2) {
                        oeH2scV0n.f6rOkeW();
                        d1j8kzvblVar = a9wpCYS.v1apS();
                        if (d1j8kzvblVar == null) {
                            final int i5 = 0;
                            hZG6iE9 = new HZG6iE9(ku1ncc8j, str, str2, ixqarvkbd, j, dlg4i, oeH2scV0n, xxxbs8, i, i5) { // from class: R4KEHFFk
                                public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
                                public final /* synthetic */ int ADIKda;
                                public final /* synthetic */ String ETXmI;
                                public final /* synthetic */ OeH2scV0n K9OlLG;
                                public final /* synthetic */ long LyrUgTu;
                                public final /* synthetic */ String QVd7WzeM;
                                public final /* synthetic */ xxxBs8 VqSO4Lt;
                                public final /* synthetic */ dLG4I wZgCypW;
                                public final /* synthetic */ ixQaRVkBD yzolvGg;

                                {
                                    this.ADIKda = i5;
                                }

                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj3, Object obj4) {
                                    int i6 = this.ADIKda;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    switch (i6) {
                                        case 0:
                                            ((Integer) obj4).getClass();
                                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1572865);
                                            Timeline_lEaEuxc.ETXmI(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                                            break;
                                        default:
                                            ((Integer) obj4).getClass();
                                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(1572865);
                                            Timeline_lEaEuxc.ETXmI(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj3, YjE2wtb23);
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
                        }
                        return;
                    }
                    int w1oFEcp82 = DepthMeshTextureRenderer.w1oFEcp8(j2, pKfbhz1);
                    jpJVk.f6rOkeW.getClass();
                    jpJVk whjgU2 = UWR1GYI6.whjgU(pKfbhz1, w1oFEcp82);
                    int i6 = i4 & 14;
                    boolean Ads_z = i6 == 4;
                    int i7 = i4 & Token.DOT;
                    boolean z2 = (i7 == 32) | Ads_z;
                    int Ads_i8 = i4 & 896;
                    int UI_i9 = i4 & 7168;
                    boolean z3 = z2 | (Ads_i8 == 256) | (UI_i9 == 2048) | ((i4 & 57344) == 16384);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (z3 || NypfFTf2 == ss1Var) {
                        i2 = Ads_i8;
                        i3 = i6;
                        qMoPpP qmoppp = new qMoPpP(j2, ku1ncc8j, str, str2, ixqarvkbd);
                        j2 = j2;
                        a9wpCYS.IlzY9q(qmoppp);
                        NypfFTf2 = qmoppp;
                    } else {
                        i2 = Ads_i8;
                        i3 = i6;
                    }
                    dLG4I dlg4i2 = (dLG4I) NypfFTf2;
                    Float UhKhm3qDn2 = DepthMeshTextureRenderer.UhKhm3qDn(pKfbhz1, w1oFEcp82, j2);
                    String Hn9f5 = clntcv2m.Hn9f5(w1oFEcp82 + 1, w1oFEcp82 + 2);
                    Timeline_UoL0jgaR uoL0jgaR = new Timeline_UoL0jgaR(pKfbhz1, w1oFEcp82, j, "", 1.0f, false, iSrlW8ZYG.ADIKda, dlg4i);
                    boolean Ads_z4 = (i3 == 4) | (i7 == 32) | (i2 == 256) | (UI_i9 == 2048);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (Ads_z4 || NypfFTf3 == ss1Var) {
                        UI_vCrHxP vcrhxp = new UI_vCrHxP(ku1ncc8j, str, str2, ixqarvkbd, 11);
                        a9wpCYS.IlzY9q(vcrhxp);
                        NypfFTf3 = vcrhxp;
                    }
                    EffectDef_b22.UgSSdblux(new FPKWETiy(whjgU2, dlg4i2, UhKhm3qDn2, Hn9f5, uoL0jgaR, (dLG4I) NypfFTf3), oeH2scV0n, xxxbs8, a9wpCYS, (i4 >> 15) & 1008);
                }
            }
            bR5hKZl9 = null;
            if (bR5hKZl9 != null) {
            }
            xsf5ve8ae = null;
            if (xsf5ve8ae != null) {
            }
            if (xsf5ve8ae != null) {
            }
            oeH2scV0n.f6rOkeW();
            d1j8kzvblVar = a9wpCYS.v1apS();
            if (d1j8kzvblVar == null) {
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvblVar = a9wpCYS.v1apS();
        if (d1j8kzvblVar != null) {
            final int i10 = 1;
            hZG6iE9 = new HZG6iE9(ku1ncc8j, str, str2, ixqarvkbd, j, dlg4i, oeH2scV0n, xxxbs8, i, i10) { // from class: R4KEHFFk
                public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ String ETXmI;
                public final /* synthetic */ OeH2scV0n K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ String QVd7WzeM;
                public final /* synthetic */ xxxBs8 VqSO4Lt;
                public final /* synthetic */ dLG4I wZgCypW;
                public final /* synthetic */ ixQaRVkBD yzolvGg;

                {
                    this.ADIKda = i10;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    int i62 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i62) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(1572865);
                            Timeline_lEaEuxc.ETXmI(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(1572865);
                            Timeline_lEaEuxc.ETXmI(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj3, YjE2wtb23);
                            break;
                    }
                    return rHta768t;
                }
            };
            d1j8kzvblVar.ul9uLJUM = hZG6iE9;
        }
    }

    public static final String EdgpIq(clnTCv2M clntcv2m, aRiy19 ariy19) {
        int ordinal = ariy19.ordinal();
        if (ordinal == 0) {
            return clntcv2m.lkzyql3();
        }
        if (ordinal == 1) {
            return clntcv2m.WKGzlHT();
        }
        if (ordinal == 2) {
            return clntcv2m.JobcrRZ();
        }
        if (ordinal == 3) {
            return null;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(OeH2scV0n oeH2scV0n, eoLs3DHP eols3dhp, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        eoLs3DHP eols3dhp2;
        int i4;
        eoLs3DHP eols3dhp3;
        d1j8kzvbl v1apS2;
        int i5;
        Object obj;
        a9wpCYS.tGbU5au(826668973);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            eols3dhp2 = eols3dhp;
            i3 |= a9wpCYS.HFMOOd6dn(eols3dhp2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= a9wpCYS.ADIKda(i5TUgJER) ? 256 : Token.CATCH;
            }
            i4 = i3;
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) == 146)) {
                a9wpCYS.VIhQS3();
                eols3dhp3 = eols3dhp2;
            } else {
                eols3dhp3 = i6 != 0 ? new eoLs3DHP(7) : eols3dhp2;
                View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                bf7HG bf7hg = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
                obTvKK6 nxY6Wnl2 = nxY6Wnl(a9wpCYS);
                bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(i5TUgJER, a9wpCYS);
                Object[] objArr = new Object[0];
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                Object obj2 = FIgRr.f6rOkeW;
                Object obj3 = NypfFTf2;
                if (NypfFTf2 == obj2) {
                    Object obj4 = PoseTrack_h3ukQ.VqSO4Lt;
                    a9wpCYS.IlzY9q(obj4);
                    obj3 = obj4;
                }
                UUID uuid = (UUID) MediaCodec_L8WylxF6.K9OlLG(objArr, (OeH2scV0n) obj3, a9wpCYS);
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(view) | a9wpCYS.HFMOOd6dn(rIs4oPKOG);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf3 == obj2) {
                    PoseTrack_mVE97 mve97 = new PoseTrack_mVE97(oeH2scV0n, eols3dhp3, view, bf7hg, rIs4oPKOG, uuid);
                    PoseTrack_I5TUgJER i5TUgJER2 = new PoseTrack_I5TUgJER(new ek919ugx(r14, nxY6Wnl3), true, 346960332);
                    UI_fIxHN fixhn = mve97.wZgCypW;
                    fixhn.setParentCompositionContext(nxY6Wnl2);
                    fixhn.qLct9R1Ik.setValue(i5TUgJER2);
                    fixhn.v1apS = true;
                    fixhn.ezDzCv6();
                    a9wpCYS.IlzY9q(mve97);
                    NypfFTf3 = mve97;
                }
                PoseTrack_mVE97 mve972 = (PoseTrack_mVE97) NypfFTf3;
                boolean ADIKda2 = a9wpCYS.ADIKda(mve972);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                Object obj5 = NypfFTf4;
                if (ADIKda2 || NypfFTf4 == obj2) {
                    Object yI9iFzkso = new YI9iFzkso(mve972, null, 0);
                    a9wpCYS.IlzY9q(yI9iFzkso);
                    obj5 = yI9iFzkso;
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) obj5, RHta768t.f6rOkeW);
                boolean ADIKda3 = a9wpCYS.ADIKda(mve972);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda3 || NypfFTf5 == obj2) {
                    i5 = 0;
                    Object jrkfcw7v = new jRkfcw7v(mve972, i5);
                    a9wpCYS.IlzY9q(jrkfcw7v);
                    obj = jrkfcw7v;
                } else {
                    i5 = 0;
                    obj = NypfFTf5;
                }
                EffectDef_wMIEmhTEE.pCMOplmOO(mve972, (dLG4I) obj, a9wpCYS);
                int i7 = (a9wpCYS.ADIKda(mve972) ? 1 : 0) | ((i4 & 14) == 4 ? 1 : i5) | ((i4 & Token.DOT) != 32 ? i5 : 1) | (a9wpCYS.l844Z(bf7hg.ordinal()) ? 1 : 0);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                Object obj6 = NypfFTf6;
                if (i7 != 0 || NypfFTf6 == obj2) {
                    Object zW4QIuN2 = new ZW4QIuN2(mve972, oeH2scV0n, eols3dhp3, bf7hg);
                    a9wpCYS.IlzY9q(zW4QIuN2);
                    obj6 = zW4QIuN2;
                }
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) obj6, a9wpCYS);
            }
            v1apS2 = a9wpCYS.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new PoseTrack_Q5N0lK(oeH2scV0n, eols3dhp3, i5TUgJER, i, i2, 0);
                return;
            }
            return;
        }
        eols3dhp2 = eols3dhp;
        if ((i & 384) == 0) {
        }
        i4 = i3;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) == 146)) {
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static double[] HyZdy(LEH3aiY lEH3aiY, ArrayList arrayList, double[] dArr, double[] dArr2, double d, double d2, boolean Ads_z, int i) {
        int i2;
        double[] dArr3;
        double[] dArr4;
        double d3;
        double d4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        double d5;
        double sqrt;
        double[] dArr5;
        double[] dArr6;
        double[] dArr7;
        double d6;
        double d7;
        int i3;
        double[] dArr8 = lEH3aiY.whjgU;
        if (Ads_z) {
            i2 = 3;
            arrayList2 = arrayList;
            dArr3 = dArr;
            dArr4 = dArr2;
            d3 = d;
            d4 = d2;
        } else {
            i2 = 6;
            dArr3 = dArr;
            dArr4 = dArr2;
            d3 = d;
            d4 = d2;
            arrayList2 = arrayList;
        }
        LEH3aiY lEH3aiY2 = lEH3aiY;
        double DeqBrqJkz2 = DeqBrqJkz(arrayList2, d3, dArr3, dArr4, d4, lEH3aiY);
        double d8 = 0.001d;
        int i4 = 0;
        while (true) {
            if (i4 >= i) {
                arrayList3 = arrayList2;
                d5 = 1.0E-9d;
                break;
            }
            int i5 = i2 * i2;
            double[] dArr9 = new double[i5];
            double[] dArr10 = new double[i2];
            double[] dArr11 = new double[i2 * 2];
            int size = arrayList2.size();
            int i6 = i4;
            int i7 = 0;
            while (i7 < size) {
                double[] dArr12 = (double[]) arrayList2.get(i7);
                double[] VIhQS3 = EffectDef_kpF3wsvz.VIhQS3(lEH3aiY2.f6rOkeW, dArr12[0], dArr12[1], dArr12[2]);
                double Ads_d9 = VIhQS3[0] + dArr8[0];
                double Graphics_d10 = VIhQS3[1] + dArr8[1];
                double UI_d11 = VIhQS3[2] + dArr8[2];
                if (UI_d11 > 1.0E-9d) {
                    double d12 = 1.0d / UI_d11;
                    double d13 = ((d3 * Ads_d9) * d12) - dArr[i7];
                    double d14 = ((d3 * Graphics_d10) * d12) - dArr2[i7];
                    double sqrt2 = Math.sqrt((d14 * d14) + (d13 * d13));
                    double d15 = sqrt2 > d2 ? d2 / sqrt2 : 1.0d;
                    double d16 = d3 * d12;
                    d6 = d8;
                    double d17 = -d3;
                    double d18 = Ads_d9 * d17 * d12 * d12;
                    double d19 = d17 * Graphics_d10 * d12 * d12;
                    double d20 = VIhQS3[0];
                    double d21 = VIhQS3[1];
                    d7 = DeqBrqJkz2;
                    i3 = size;
                    double UI_d22 = VIhQS3[2];
                    dArr11[0] = (d18 * d21) + (d16 * 0.0d);
                    dArr6 = dArr8;
                    double[] dArr13 = dArr11;
                    double d23 = -d20;
                    dArr13[1] = (d18 * d23) + (d16 * UI_d22);
                    dArr7 = dArr13;
                    dArr7[2] = (-d21) * d16;
                    dArr7[i2] = (d21 * d19) + ((-UI_d22) * d16);
                    dArr7[i2 + 1] = d19 * d23;
                    dArr7[i2 + 2] = d16 * d20;
                    if (!Ads_z) {
                        dArr7[3] = d16;
                        dArr7[4] = 0.0d;
                        dArr7[5] = d18;
                        dArr7[i2 + 3] = 0.0d;
                        dArr7[i2 + 4] = d16;
                        dArr7[i2 + 5] = d19;
                    }
                    for (int Ads_i8 = 0; Ads_i8 < i2; Ads_i8++) {
                        int UI_i9 = i2 + Ads_i8;
                        dArr10[Ads_i8] = dArr10[Ads_i8] - (((dArr7[UI_i9] * d14) + (dArr7[Ads_i8] * d13)) * d15);
                        for (int i10 = 0; i10 < i2; i10++) {
                            int i11 = (Ads_i8 * i2) + i10;
                            dArr9[i11] = (((dArr7[UI_i9] * dArr7[i2 + i10]) + (dArr7[Ads_i8] * dArr7[i10])) * d15) + dArr9[i11];
                        }
                    }
                } else {
                    dArr6 = dArr8;
                    dArr7 = dArr11;
                    d6 = d8;
                    d7 = DeqBrqJkz2;
                    i3 = size;
                }
                i7++;
                arrayList2 = arrayList;
                dArr11 = dArr7;
                size = i3;
                DeqBrqJkz2 = d7;
                d8 = d6;
                dArr8 = dArr6;
                d3 = d;
            }
            double[] dArr14 = dArr8;
            double d24 = d8;
            double d25 = DeqBrqJkz2;
            double[] copyOf = Arrays.copyOf(dArr9, i5);
            for (int i12 = 0; i12 < i2; i12++) {
                int i13 = (i12 * i2) + i12;
                copyOf[i13] = (dArr9[i13] * d24) + 1.0E-12d + copyOf[i13];
            }
            double[] copyOf2 = Arrays.copyOf(dArr10, i2);
            if (!EffectDef_kpF3wsvz.wDcZsq(copyOf, i2, copyOf2)) {
                d8 = d24 * 10.0d;
                arrayList3 = arrayList;
                if (d8 > 1.0E8d) {
                    d5 = 1.0E-9d;
                    break;
                }
                DeqBrqJkz2 = d25;
                dArr5 = dArr14;
                i4 = i6 + 1;
                d3 = d;
                dArr8 = dArr5;
                arrayList2 = arrayList3;
            } else {
                LEH3aiY whjgU2 = lEH3aiY2.whjgU();
                double[] dArr15 = whjgU2.whjgU;
                double[] dArr16 = whjgU2.f6rOkeW;
                vgE25n5N.CaRhJh1(EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.jFnKp(copyOf2[0], copyOf2[1], copyOf2[2]), dArr16), dArr16, 0, 14);
                if (!Ads_z) {
                    dArr15[0] = dArr15[0] + copyOf2[3];
                    dArr15[1] = dArr15[1] + copyOf2[4];
                    dArr15[2] = dArr15[2] + copyOf2[5];
                }
                d5 = 1.0E-9d;
                double DeqBrqJkz3 = DeqBrqJkz(arrayList, d, dArr, dArr2, d2, whjgU2);
                arrayList3 = arrayList;
                if (DeqBrqJkz3 >= d25) {
                    dArr5 = dArr14;
                    d8 = d24 * 4.0d;
                    if (d8 > 1.0E8d) {
                        break;
                    }
                    DeqBrqJkz2 = d25;
                    i4 = i6 + 1;
                    d3 = d;
                    dArr8 = dArr5;
                    arrayList2 = arrayList3;
                } else {
                    double d26 = d25 - DeqBrqJkz3;
                    if (d25 < 1.0E-300d) {
                        d25 = 1.0E-300d;
                    }
                    double d27 = d26 / d25;
                    vgE25n5N.CaRhJh1(dArr16, lEH3aiY2.f6rOkeW, 0, 14);
                    dArr5 = dArr14;
                    vgE25n5N.CaRhJh1(dArr15, dArr5, 0, 14);
                    double max = Math.max(d24 / 3.0d, 1.0E-9d);
                    if (d27 < 1.0E-7d) {
                        break;
                    }
                    d8 = max;
                    DeqBrqJkz2 = DeqBrqJkz3;
                    i4 = i6 + 1;
                    d3 = d;
                    dArr8 = dArr5;
                    arrayList2 = arrayList3;
                }
            }
        }
        int size2 = arrayList3.size();
        double[] dArr17 = new double[size2];
        int i14 = 0;
        while (i14 < size2) {
            double[] ezDzCv62 = lEH3aiY2.ezDzCv6(((double[]) arrayList3.get(i14))[0], ((double[]) arrayList3.get(i14))[1], ((double[]) arrayList3.get(i14))[2]);
            double d28 = ezDzCv62[2];
            if (d28 <= d5) {
                sqrt = Double.POSITIVE_INFINITY;
            } else {
                double d29 = ((ezDzCv62[0] * d) / d28) - dArr[i14];
                double d30 = ((ezDzCv62[1] * d) / d28) - dArr2[i14];
                sqrt = Math.sqrt((d30 * d30) + (d29 * d29));
            }
            dArr17[i14] = sqrt;
            i14++;
            lEH3aiY2 = lEH3aiY;
        }
        return dArr17;
    }

    public static final void IexGxNR(Context context) {
        context.getClass();
        try {
            BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
            String packageName = context.getPackageName();
            packageName.getClass();
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions?sku=keyflow_pro&package=".concat(packageName))));
        } catch (Throwable unused) {
        }
    }

    public static final PKZt48 JDp16() {
        PKZt48 pKZt48 = A05T2PMh;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(3.9f, 12.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.pCMOplmOO(11.0f, 7.0f);
        HFMOOd6dn2.pCMOplmOO(7.0f, 7.0f);
        HFMOOd6dn2.l844Z(-2.76f, TimelineKeyframeEngine.ezDzCv6, -5.0f, 2.24f, -5.0f, 5.0f);
        HFMOOd6dn2.ETXmI(2.24f, 5.0f, 5.0f, 5.0f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.LyrUgTu(-1.9f);
        HFMOOd6dn2.pCMOplmOO(7.0f, 15.1f);
        HFMOOd6dn2.l844Z(-1.71f, TimelineKeyframeEngine.ezDzCv6, -3.1f, -1.39f, -3.1f, -3.1f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(8.0f, 13.0f);
        HFMOOd6dn2.HFMOOd6dn(8.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        v9PYFr2V.v1apS(HFMOOd6dn2, 8.0f, 11.0f, 2.0f);
        lwH0w.LjzdkTaiR(HFMOOd6dn2, 17.0f, 7.0f, -4.0f, 1.9f);
        HFMOOd6dn2.HFMOOd6dn(4.0f);
        HFMOOd6dn2.l844Z(1.71f, TimelineKeyframeEngine.ezDzCv6, 3.1f, 1.39f, 3.1f, 3.1f);
        HFMOOd6dn2.ETXmI(-1.39f, 3.1f, -3.1f, 3.1f);
        H6OWkXZ5h.efpUr(HFMOOd6dn2, -4.0f, 13.0f, 17.0f, 4.0f);
        HFMOOd6dn2.l844Z(2.76f, TimelineKeyframeEngine.ezDzCv6, 5.0f, -2.24f, 5.0f, -5.0f);
        HFMOOd6dn2.ETXmI(-2.24f, -5.0f, -5.0f, -5.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        A05T2PMh = whjgU2;
        return whjgU2;
    }

    public static long Je7HgT(double d, DisplayMetrics displayMetrics) {
        return Math.round(d / displayMetrics.density);
    }

    public static float K9OlLG(float[] fArr, int i, int i2, float f, float f2) {
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, i - 1);
        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, i2 - 1);
        int floor = (int) Math.floor(j8bBm6Bc2);
        int i3 = i - 2;
        if (floor > i3) {
            floor = i3;
        }
        if (floor < 0) {
            floor = 0;
        }
        int floor2 = (int) Math.floor(j8bBm6Bc3);
        int i4 = i2 - 2;
        if (floor2 > i4) {
            floor2 = i4;
        }
        if (floor2 < 0) {
            floor2 = 0;
        }
        float f3 = j8bBm6Bc2 - floor;
        float f4 = j8bBm6Bc3 - floor2;
        int i5 = (floor2 * i) + floor;
        int i6 = i > 1 ? 1 : 0;
        if (i2 <= 1) {
            i = 0;
        }
        float f5 = fArr[i5];
        float f6 = fArr[i5 + i6];
        int i7 = i5 + i;
        float UI_f7 = fArr[i7];
        return ((((fArr[i7 + i6] - UI_f7) * f3) + UI_f7) * f4) + ((1.0f - f4) * v9PYFr2V.whjgU(f6, f5, f3, f5));
    }

    public static lSDO98 LjzdkTaiR(lSDO98 lsdo98, tvAmOQAiJ tvamoqaij) {
        lsdo98.getClass();
        int i = lsdo98.whjgU;
        int i2 = lsdo98.f6rOkeW;
        if (tvamoqaij.ul9uLJUM != 33071 || tvamoqaij.l844Z != 33071 || tvamoqaij.UgSSdblux >= 9984) {
            int i3 = 1;
            while (true) {
                int i4 = i3 * 2;
                if (i4 > i2) {
                    break;
                }
                i3 = i4;
            }
            int i5 = 1;
            while (true) {
                int i6 = i5 * 2;
                if (i6 > i) {
                    break;
                }
                i5 = i6;
            }
            if (i3 != i2 || i5 != i) {
                byte[] bArr = new byte[i3 * i5 * 4];
                for (int i7 = 0; i7 < i5; i7++) {
                    for (int Ads_i8 = 0; Ads_i8 < i3; Ads_i8++) {
                        int UI_i9 = (int) (((Ads_i8 + 0.5d) * i2) / i3);
                        int i10 = i2 - 1;
                        if (UI_i9 > i10) {
                            UI_i9 = i10;
                        }
                        int i11 = (int) (((i7 + 0.5d) * i) / i5);
                        int i12 = i - 1;
                        if (i11 > i12) {
                            i11 = i12;
                        }
                        int ul9uLJUM2 = lwH0w.ul9uLJUM(i11, i2, UI_i9, 4);
                        vgE25n5N.UhKhm3qDn(lwH0w.ul9uLJUM(i7, i3, Ads_i8, 4), ul9uLJUM2, ul9uLJUM2 + 4, lsdo98.ezDzCv6, bArr);
                    }
                }
                return new lSDO98(bArr, i3, i5);
            }
        }
        return lsdo98;
    }

    public static final void LyrUgTu(xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1090521195);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == FIgRr.f6rOkeW) {
                NypfFTf2 = PoseTrack_Onhx0.whjgU;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf2;
            int i3 = ((i2 << 3) & Token.DOT) | ((i2 >> 3) & 14) | 384;
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            int i4 = ((i3 << 6) & 896) | 6;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            v9PYFr2V.O6GpiiET((i4 >> 6) & 14, hZG6iE9, a9wpCYS, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new VjEiUkYy(xxxbs8, hZG6iE9, i);
        }
    }

    public static LinkedHashSet NypfFTf(String str, ArrayList arrayList) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = ((I4m96r) obj).whjgU;
            Object obj2 = linkedHashMap.get(str2);
            if (obj2 == null) {
                obj2 = lwH0w.rj2oTU(str2, linkedHashMap);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList EdgpIq2 = oq9Xze3p.EdgpIq(str);
        while (!EdgpIq2.isEmpty()) {
            String str3 = (String) EdgpIq2.remove(EdgpIq2.size() - 1);
            if (linkedHashSet.add(str3)) {
                Iterable iterable = (List) linkedHashMap.get(str3);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    EdgpIq2.add(((I4m96r) it.next()).f6rOkeW);
                }
            }
        }
        return linkedHashSet;
    }

    public static final GrZwg Nz1TwXGk(fHeMXd0 fhemxd0, GrZwg grZwg) {
        int ordinal;
        if ((fhemxd0 != fHeMXd0.LyrUgTu && fhemxd0 != fHeMXd0.K9OlLG) || (ordinal = grZwg.ordinal()) == 0) {
            return null;
        }
        if (ordinal == 1) {
            return GrZwg.ETXmI;
        }
        if (ordinal == 2) {
            return GrZwg.yzolvGg;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static MediaFormat O6GpiiET(int i, int i2, SPynTFN sPynTFN) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        createVideoFormat.getClass();
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", sPynTFN.ezDzCv6);
        createVideoFormat.setInteger("frame-rate", sPynTFN.whjgU);
        createVideoFormat.setFloat("i-frame-interval", 0.5f);
        createVideoFormat.setInteger("priority", 1);
        return createVideoFormat;
    }

    public static final void QVd7WzeM(String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(702196092);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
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
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 261098);
            str2 = str;
            a9wpCYS2 = a9wpCYS;
            EffectDef_q6Jrxn.pCMOplmOO(oeH2scV0n, null, false, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-46325404, new PoseTrack_X6DnFSA29(3, clntcv2m), a9wpCYS2), a9wpCYS2, 805306374, 510);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str2 = str;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_YAetuEyy(str2, oeH2scV0n, i, 4);
        }
    }

    public static final void UgSSdblux(Context context, bcOBOeMNL bcoboemnl) {
        context.getClass();
        try {
            File file = new File(context.getFilesDir(), "crash.log");
            if (file.exists()) {
                File file2 = new File(context.getFilesDir(), "crash-dismissed.log");
                file2.delete();
                if (!file.renameTo(file2)) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
        bcoboemnl.setValue(null);
    }

    public static final void UhKhm3qDn(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, DataModel_xFIPftT xfipftt, MediaMuxer mediaMuxer, DataModel_TXEfk3 tXEfk3, DataModel_xFIPftT xfipftt2, DataModel_fWKegs fwkegs, DataModel_TXEfk3 tXEfk32, long j) {
        while (true) {
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            if (dequeueOutputBuffer == -1) {
                return;
            }
            if (dequeueOutputBuffer == -2) {
                if (xfipftt.ADIKda < 0) {
                    xfipftt.ADIKda = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                    mediaMuxer.start();
                    tXEfk3.ADIKda = true;
                }
            } else if (dequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                if ((bufferInfo.flags & 2) == 0 && bufferInfo.size > 0 && outputBuffer != null && tXEfk3.ADIKda) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    mediaMuxer.writeSampleData(xfipftt.ADIKda, outputBuffer, bufferInfo);
                    xfipftt2.ADIKda++;
                    fwkegs.ADIKda = SystemClock.uptimeMillis();
                }
                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    tXEfk32.ADIKda = true;
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public static byte[] VIhQS3(String str) {
        int length = str.length();
        if ((length & 1) != 0) {
            Analytics_hLre3N.wZgCypW("String must be Ads_of even-length");
            return null;
        }
        byte[] bArr = new byte[length >> 1];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }

    public static final G47j96X VqSO4Lt(HCC68jVF hCC68jVF) {
        HCC68jVF lfEweIeJ2 = hCC68jVF.lfEweIeJ();
        return lfEweIeJ2 != null ? lfEweIeJ2.NypfFTf(hCC68jVF, true) : new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (int) (hCC68jVF.K9OlLG() >> 32), (int) (hCC68jVF.K9OlLG() & 4294967295L));
    }

    public static final int YjE2wtb2(PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.getClass();
        return Long.hashCode(a9wpCYS.UhKhm3qDn);
    }

    public static final PKZt48 efpUr() {
        PKZt48 pKZt48 = EdgpIq;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Autorenew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(12.0f, 6.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.ADIKda(4.0f, -4.0f);
        ol8hshfc.ADIKda(-4.0f, -4.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, 3.58f, -8.0f, 8.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.57f, 0.46f, 3.03f, 1.24f, 4.26f);
        ol8hshfc.pCMOplmOO(6.7f, 14.8f);
        ol8hshfc.l844Z(-0.45f, -0.83f, -0.7f, -1.79f, -0.7f, -2.8f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(18.76f, 7.74f);
        ol8hshfc.pCMOplmOO(17.3f, 9.2f);
        ol8hshfc.l844Z(0.44f, 0.84f, 0.7f, 1.79f, 0.7f, 2.8f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.ADIKda(-4.0f, 4.0f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.l844Z(4.42f, TimelineKeyframeEngine.ezDzCv6, 8.0f, -3.58f, 8.0f, -8.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.57f, -0.46f, -3.03f, -1.24f, -4.26f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        EdgpIq = whjgU2;
        return whjgU2;
    }

    public static final void ezDzCv6(final List list, final List list2, final String str, final String str2, final long j, final dLG4I dlg4i, final dLG4I dlg4i2, final dLG4I dlg4i3, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        OeH2scV0n oeH2scV0n2;
        xxxBs8 xxxbs82;
        String str3;
        int i2;
        DataModel_yluye yluyeVar;
        str.getClass();
        str2.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(389989206);
        int i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 536870912 : 268435456) | i | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.ADIKda(list2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(str2) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dlg4i2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i3) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i3 & 1, (306783379 & i3) != 306783378)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int w1oFEcp82 = DepthMeshTextureRenderer.w1oFEcp8(j, list);
            if (w1oFEcp82 < 0) {
                oeH2scV0n.f6rOkeW();
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    final int i4 = 0;
                    v1apS2.ul9uLJUM = new HZG6iE9(list, list2, str, str2, j, dlg4i, dlg4i2, dlg4i3, oeH2scV0n, xxxbs8, i, i4) { // from class: Px3HAnvjJ
                        public final /* synthetic */ List AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ String ETXmI;
                        public final /* synthetic */ dLG4I K9OlLG;
                        public final /* synthetic */ long LyrUgTu;
                        public final /* synthetic */ List QVd7WzeM;
                        public final /* synthetic */ dLG4I VqSO4Lt;
                        public final /* synthetic */ OeH2scV0n qLct9R1Ik;
                        public final /* synthetic */ xxxBs8 rj2oTU;
                        public final /* synthetic */ dLG4I wZgCypW;
                        public final /* synthetic */ String yzolvGg;

                        {
                            this.ADIKda = i4;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                                    Timeline_lEaEuxc.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                                    Timeline_lEaEuxc.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj, YjE2wtb23);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            xxxbs82 = xxxbs8;
            str3 = str;
            Float valueOf = Float.valueOf(1.0f);
            Model3D_ts1 ts1Var = hdYbi.QVd7WzeM;
            if (str3.equals("kfOpacity") || str3.equals("kfAnchorX") || str3.equals("kfAnchorY")) {
                i2 = i3;
                yluyeVar = new DataModel_yluye("%", Float.valueOf(100.0f));
            } else if (str3.equals("kfScale") || str3.equals("kfScaleY")) {
                i2 = i3;
                yluyeVar = new DataModel_yluye("%", valueOf);
            } else if (str3.equals("kfRotate") || str3.equals("kfRotateX") || str3.equals("kfRotateY") || str3.equals("kfRot*")) {
                i2 = i3;
                yluyeVar = new DataModel_yluye("°", valueOf);
            } else {
                if (str3.equals("time:remap")) {
                    yluyeVar = new DataModel_yluye("s", Float.valueOf(0.001f));
                } else {
                    DataModel_yluye pCMOplmOO2 = QZ1oqTZB.pCMOplmOO(str3);
                    String str4 = pCMOplmOO2 != null ? (String) pCMOplmOO2.AAWjF6fH : null;
                    if (EffectDef_ts0.vm8bbaTX(str3) != null) {
                        yluyeVar = new DataModel_yluye("°", valueOf);
                    } else {
                        i2 = i3;
                        yluyeVar = EffectDef_kpF3wsvz.efpUr(str4 != null ? FrFCZD.RB9Whqf(str4, '.', str4) : null, "rot") ? new DataModel_yluye("°", valueOf) : EffectDef_kpF3wsvz.efpUr(str4, "weight") ? new DataModel_yluye("%", valueOf) : new DataModel_yluye("", valueOf);
                    }
                }
                i2 = i3;
            }
            String str5 = (String) yluyeVar.ADIKda;
            float floatValue = ((Number) yluyeVar.AAWjF6fH).floatValue();
            jpJVk.f6rOkeW.getClass();
            jpJVk whjgU2 = UWR1GYI6.whjgU(list, w1oFEcp82);
            Float UhKhm3qDn2 = DepthMeshTextureRenderer.UhKhm3qDn(list, w1oFEcp82, j);
            List w1oFEcp83 = oq9Xze3p.w1oFEcp8(str2, clntcv2m.Hn9f5(w1oFEcp82 + 1, w1oFEcp82 + 2));
            ArrayList arrayList = new ArrayList();
            for (Object obj : w1oFEcp83) {
                if (!FrFCZD.M2b6zB((String) obj)) {
                    arrayList.add(obj);
                }
            }
            oeH2scV0n2 = oeH2scV0n;
            EffectDef_b22.UgSSdblux(new FPKWETiy(whjgU2, dlg4i, UhKhm3qDn2, BVWVeKmIb.RB9Whqf(arrayList, " · ", null, null, null, 62), new Timeline_UoL0jgaR(list, w1oFEcp82, j, str5, floatValue, str3.equals("time:remap"), list2, dlg4i3), dlg4i2), oeH2scV0n2, xxxbs82, a9wpCYS, (i2 >> 21) & 1008);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            xxxbs82 = xxxbs8;
            str3 = str;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS.v1apS();
        if (v1apS3 != null) {
            final int i5 = 1;
            final OeH2scV0n oeH2scV0n3 = oeH2scV0n2;
            final String str6 = str3;
            final xxxBs8 xxxbs83 = xxxbs82;
            v1apS3.ul9uLJUM = new HZG6iE9(list, list2, str6, str2, j, dlg4i, dlg4i2, dlg4i3, oeH2scV0n3, xxxbs83, i, i5) { // from class: Px3HAnvjJ
                public final /* synthetic */ List AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ String ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ List QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ OeH2scV0n qLct9R1Ik;
                public final /* synthetic */ xxxBs8 rj2oTU;
                public final /* synthetic */ dLG4I wZgCypW;
                public final /* synthetic */ String yzolvGg;

                {
                    this.ADIKda = i5;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj22) {
                    int UI_i52 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                            Timeline_lEaEuxc.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                            Timeline_lEaEuxc.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj2, YjE2wtb23);
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    public static final void f6rOkeW(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        OeH2scV0n oeH2scV0n3;
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(305336208);
        int i4 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(14.0f)), 16.0f);
            int i5 = 6;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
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
            String hAKD4YNtH = clntcv2m.hAKD4YNtH();
            long j = XcKdE5p6S.LjzdkTaiR;
            PoseTrack_SOH0xex.whjgU(hAKD4YNtH, null, j, EffectDef_swMCD5Wa.kYyJL6z(17), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
            PoseTrack_SOH0xex.whjgU(clntcv2m.Fll936DY(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 48.0f);
            Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
            PoseTrack_ZG7Yauy f6rOkeW3 = PoseTrack_gYxXJROzL.f6rOkeW(j, XcKdE5p6S.ADIKda, a9wpCYS);
            i3 = 1;
            i2 = i;
            EffectDef_q6Jrxn.ezDzCv6(oeH2scV0n, pCMOplmOO2, false, kw71SC.whjgU(14.0f), f6rOkeW3, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-209059466, new PoseTrack_X6DnFSA29(i5, clntcv2m), a9wpCYS), a9wpCYS, (i4 & 14) | 805306416, 484);
            oeH2scV0n3 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            EffectDef_q6Jrxn.yzolvGg(oeH2scV0n2, new HorizontalAlignElement(DepthMeshTextureRenderer.kYyJL6z), false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1768343427, new PoseTrack_X6DnFSA29(7, clntcv2m), a9wpCYS2), a9wpCYS2, ((i4 >> 3) & 14) | 805306368, 508);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = i;
            oeH2scV0n3 = oeH2scV0n;
            i3 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new AB9AZhjQY(oeH2scV0n3, oeH2scV0n2, i2, i3);
        }
    }

    public static final Integer j8bBm6Bc(MediaFormat mediaFormat, String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        return (Integer) qTFpCLH;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x035c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void jFnKp(ViewStructure viewStructure, MKA2OqNGg mKA2OqNGg, AutofillId autofillId, String str, UCXDF ucxdf) {
        int i;
        long j;
        long j2;
        char c;
        long j3;
        nu3SKHOkG nu3skhokg;
        wiscaxPx wiscaxpx;
        Zmx3Uz2p zmx3Uz2p;
        eSRj9Unh esrj9unh;
        boolean Ads_z;
        tLUJ8LA tluj8la;
        Boolean bool;
        boolean z2;
        Integer num;
        Integer num2;
        List list;
        Integer valueOf;
        boolean z3;
        String u7AVZt52;
        String[] YjE2wtb22;
        String[] YjE2wtb23;
        J0ipPBO j0ipPBO;
        int i2;
        int i3;
        int i4;
        J0ipPBO j0ipPBO2;
        nu3SKHOkG nu3skhokg2;
        wiscaxPx wiscaxpx2;
        Zmx3Uz2p zmx3Uz2p2;
        Integer num3 = 1;
        y2rNGlqb y2rnglqb = bY4lO.f6rOkeW;
        y2rNGlqb y2rnglqb2 = cSlMYE7u.f6rOkeW;
        ve0l8Zy8R kYyJL6z2 = mKA2OqNGg.kYyJL6z();
        int i5 = 8;
        if (kYyJL6z2 == null || (j0ipPBO2 = kYyJL6z2.ADIKda) == null) {
            i = 2;
            j = 128;
            j2 = 255;
            c = 7;
            j3 = -9187201950435737472L;
            nu3skhokg = null;
            wiscaxpx = null;
            zmx3Uz2p = null;
            esrj9unh = null;
            Ads_z = false;
            tluj8la = null;
            bool = null;
            z2 = false;
            num = null;
        } else {
            j = 128;
            Object[] objArr = j0ipPBO2.whjgU;
            Object[] objArr2 = j0ipPBO2.ezDzCv6;
            long[] jArr = j0ipPBO2.f6rOkeW;
            j2 = 255;
            int length = jArr.length - 2;
            i = 2;
            if (length >= 0) {
                int i6 = 0;
                esrj9unh = null;
                Ads_z = false;
                nu3skhokg2 = null;
                tluj8la = null;
                bool = null;
                wiscaxpx2 = null;
                z2 = false;
                num = null;
                zmx3Uz2p2 = null;
                c = 7;
                while (true) {
                    long j4 = jArr[i6];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
                            if ((j4 & 255) < 128) {
                                int UI_i9 = (i6 << 3) + Ads_i8;
                                Object obj = objArr[UI_i9];
                                Object obj2 = objArr2[UI_i9];
                                y2rNGlqb y2rnglqb3 = (y2rNGlqb) obj;
                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.qLct9R1Ik)) {
                                    obj2.getClass();
                                    esrj9unh = (eSRj9Unh) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.f6rOkeW)) {
                                    obj2.getClass();
                                    CharSequence charSequence = (String) BVWVeKmIb.Jtx7w0m((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.VqSO4Lt)) {
                                    obj2.getClass();
                                    tluj8la = (tLUJ8LA) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.JDp16)) {
                                    obj2.getClass();
                                    zmx3Uz2p2 = (Zmx3Uz2p) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.QVd7WzeM)) {
                                    obj2.getClass();
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.DeqBrqJkz)) {
                                    obj2.getClass();
                                    num = (Integer) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.IexGxNR)) {
                                    z2 = true;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.kYyJL6z)) {
                                    obj2.getClass();
                                    wiscaxpx2 = (wiscaxPx) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.j8bBm6Bc)) {
                                    obj2.getClass();
                                    bool = (Boolean) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, bY4lO.Nz1TwXGk)) {
                                    obj2.getClass();
                                    nu3skhokg2 = (nu3SKHOkG) obj2;
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, cSlMYE7u.whjgU)) {
                                    viewStructure.setClickable(true);
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, cSlMYE7u.ezDzCv6)) {
                                    viewStructure.setLongClickable(true);
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, cSlMYE7u.v1apS)) {
                                    viewStructure.setFocusable(true);
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, cSlMYE7u.AAWjF6fH)) {
                                    Ads_z = true;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        }
                    }
                    if (i6 == length) {
                        break;
                    } else {
                        i6++;
                    }
                }
            } else {
                c = 7;
                j3 = -9187201950435737472L;
                esrj9unh = null;
                Ads_z = false;
                nu3skhokg2 = null;
                tluj8la = null;
                bool = null;
                wiscaxpx2 = null;
                z2 = false;
                num = null;
                zmx3Uz2p2 = null;
            }
            nu3skhokg = nu3skhokg2;
            wiscaxpx = wiscaxpx2;
            zmx3Uz2p = zmx3Uz2p2;
        }
        ve0l8Zy8R kYyJL6z3 = mKA2OqNGg.kYyJL6z();
        if (kYyJL6z3 != null && kYyJL6z3.QVd7WzeM && !kYyJL6z3.ETXmI) {
            kYyJL6z3 = kYyJL6z3.l844Z();
            V4v3QFHZ v4v3QFHZ = new V4v3QFHZ(((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).AAWjF6fH).QVd7WzeM);
            v4v3QFHZ.whjgU(mKA2OqNGg.LyrUgTu());
            while (v4v3QFHZ.pCMOplmOO()) {
                MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) v4v3QFHZ.AAWjF6fH(v4v3QFHZ.whjgU - 1);
                ve0l8Zy8R kYyJL6z4 = mKA2OqNGg2.kYyJL6z();
                if (kYyJL6z4 != null && !kYyJL6z4.QVd7WzeM) {
                    kYyJL6z3.pCMOplmOO(kYyJL6z4);
                    if (!kYyJL6z4.ETXmI) {
                        v4v3QFHZ.whjgU(mKA2OqNGg2.LyrUgTu());
                    }
                }
            }
        }
        if (kYyJL6z3 != null && (j0ipPBO = kYyJL6z3.ADIKda) != null) {
            Object[] objArr3 = j0ipPBO.whjgU;
            Object[] objArr4 = j0ipPBO.ezDzCv6;
            long[] jArr2 = j0ipPBO.f6rOkeW;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                list = null;
                while (true) {
                    long j5 = jArr2[i10];
                    num2 = num3;
                    if ((((~j5) << c) & j5 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j5 & j2) < j) {
                                int i13 = (i10 << 3) + i12;
                                Object obj3 = objArr3[i13];
                                Object obj4 = objArr4[i13];
                                i4 = i5;
                                y2rNGlqb y2rnglqb4 = (y2rNGlqb) obj3;
                                i3 = i12;
                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb4, bY4lO.ADIKda)) {
                                    viewStructure.setEnabled(false);
                                } else if (EffectDef_kpF3wsvz.efpUr(y2rnglqb4, bY4lO.efpUr)) {
                                    obj4.getClass();
                                    list = (List) obj4;
                                }
                            } else {
                                i3 = i12;
                                i4 = i5;
                            }
                            j5 >>= i4;
                            i12 = i3 + 1;
                            i5 = i4;
                        }
                        i2 = i5;
                        if (i11 != i2) {
                            break;
                        }
                    } else {
                        i2 = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i2;
                    num3 = num2;
                }
                Integer valueOf2 = Integer.valueOf(mKA2OqNGg.AAWjF6fH);
                if (mKA2OqNGg.O6GpiiET() == null) {
                    valueOf2 = null;
                }
                int intValue = valueOf2 == null ? valueOf2.intValue() : -1;
                viewStructure.setAutofillId(autofillId, intValue);
                viewStructure.setId(intValue, str, null, null);
                valueOf = (esrj9unh == null && !Ads_z) ? nu3skhokg == null ? Integer.valueOf(i) : null : num2;
                if (valueOf != null) {
                    viewStructure.setAutofillType(valueOf.intValue());
                }
                if (tluj8la != null && (YjE2wtb23 = EffectDef_r20.YjE2wtb2(tluj8la)) != null) {
                    viewStructure.setAutofillHints(YjE2wtb23);
                }
                ucxdf.f6rOkeW.JDp16(mKA2OqNGg.AAWjF6fH, new IGcay(1, viewStructure));
                if (bool != null) {
                    viewStructure.setSelected(bool.booleanValue());
                }
                if (nu3skhokg != null) {
                    viewStructure.setCheckable(true);
                    viewStructure.setChecked(nu3skhokg == nu3SKHOkG.ADIKda);
                } else if (bool != null && (wiscaxpx == null || wiscaxpx.f6rOkeW != 4)) {
                    viewStructure.setCheckable(true);
                    viewStructure.setChecked(bool.booleanValue());
                }
                tLUJ8LA.f6rOkeW.getClass();
                z3 = !z2 || (tluj8la == null && (YjE2wtb22 = EffectDef_r20.YjE2wtb2(tluj8la)) != null && vgE25n5N.fOimT((String) vgE25n5N.IlzY9q(EffectDef_r20.YjE2wtb2(Kr467Od.whjgU)), YjE2wtb22) >= 0);
                if (z3) {
                    viewStructure.setDataIsSensitive(true);
                }
                viewStructure.setVisibility(((S5IhT) mKA2OqNGg.HyZdy.yzolvGg).x54gS() ? 4 : 0);
                if (list != null) {
                    int size = list.size();
                    String str2 = "";
                    for (int i14 = 0; i14 < size; i14++) {
                        Zmx3Uz2p zmx3Uz2p3 = (Zmx3Uz2p) list.get(i14);
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        str2 = lwH0w.K9OlLG(sb, zmx3Uz2p3.AAWjF6fH, '\n');
                    }
                    viewStructure.setText(str2);
                    viewStructure.setClassName("android.widget.TextView");
                }
                if (((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).isEmpty() && wiscaxpx != null && (u7AVZt52 = PoseTrack_WFQv2VwP.u7AVZt5(wiscaxpx.f6rOkeW)) != null) {
                    viewStructure.setClassName(u7AVZt52);
                }
                if (Ads_z) {
                    viewStructure.setClassName("android.widget.EditText");
                    if (Build.VERSION.SDK_INT >= 28 && num != null) {
                        viewStructure.setMaxTextLength(num.intValue());
                    }
                    if (zmx3Uz2p != null) {
                        viewStructure.setAutofillValue(AutofillValue.forText(zmx3Uz2p.AAWjF6fH));
                    }
                    if (z3) {
                        viewStructure.setInputType(Token.FINALLY);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        num2 = num3;
        list = null;
        Integer valueOf22 = Integer.valueOf(mKA2OqNGg.AAWjF6fH);
        if (mKA2OqNGg.O6GpiiET() == null) {
        }
        if (valueOf22 == null) {
        }
        viewStructure.setAutofillId(autofillId, intValue);
        viewStructure.setId(intValue, str, null, null);
        if (esrj9unh == null) {
            if (valueOf != null) {
            }
            if (tluj8la != null) {
                viewStructure.setAutofillHints(YjE2wtb23);
            }
            ucxdf.f6rOkeW.JDp16(mKA2OqNGg.AAWjF6fH, new IGcay(1, viewStructure));
            if (bool != null) {
            }
            if (nu3skhokg != null) {
            }
            tLUJ8LA.f6rOkeW.getClass();
            if (z2) {
            }
            if (z3) {
            }
            viewStructure.setVisibility(((S5IhT) mKA2OqNGg.HyZdy.yzolvGg).x54gS() ? 4 : 0);
            if (list != null) {
            }
            if (((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).isEmpty()) {
                viewStructure.setClassName(u7AVZt52);
            }
            if (Ads_z) {
            }
        }
        if (valueOf != null) {
        }
        if (tluj8la != null) {
        }
        ucxdf.f6rOkeW.JDp16(mKA2OqNGg.AAWjF6fH, new IGcay(1, viewStructure));
        if (bool != null) {
        }
        if (nu3skhokg != null) {
        }
        tLUJ8LA.f6rOkeW.getClass();
        if (z2) {
        }
        if (z3) {
        }
        viewStructure.setVisibility(((S5IhT) mKA2OqNGg.HyZdy.yzolvGg).x54gS() ? 4 : 0);
        if (list != null) {
        }
        if (((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).isEmpty()) {
        }
        if (Ads_z) {
        }
    }

    public static final String kYyJL6z(long j, clnTCv2M clntcv2m) {
        clntcv2m.getClass();
        if (j < 0) {
            j = 0;
        }
        long j2 = (j / 1000) + (j % 1000 > 0 ? 1 : 0);
        if (j2 < 60) {
            return clntcv2m.ozb27H(j2);
        }
        long j3 = (j2 / 60) + (j2 % 60 > 0 ? 1 : 0);
        return j3 < 60 ? clntcv2m.ntTgPntK(j3) : clntcv2m.iTWZIFq(j3 / 60, j3 % 60);
    }

    public static final void l844Z(int i, PoseTrack_A9wpCYS a9wpCYS) {
        d1j8kzvbl v1apS2;
        EffectDef_XjXER xjXER;
        a9wpCYS.tGbU5au(-1876165264);
        int i2 = 0;
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            boolean ADIKda2 = a9wpCYS.ADIKda(context);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == obj) {
                NypfFTf3 = new Graphics_Xh2PCzxk((Object) context, bcoboemnl, skjdi, 3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf3, RHta768t.f6rOkeW);
            String str = (String) bcoboemnl.getValue();
            if (str == null) {
                v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    xjXER = new EffectDef_XjXER(i, 20);
                    v1apS2.ul9uLJUM = xjXER;
                }
                return;
            }
            boolean ADIKda3 = a9wpCYS.ADIKda(context);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf4 == obj) {
                NypfFTf4 = new GI96cs(context, bcoboemnl, 1);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            EffectDef_P7QN3tBz.f6rOkeW((OeH2scV0n) NypfFTf4, EffectDef_ahYTF0COw.ABtCvv(-1867735112, new Graphics_bERKTYS2P(context, str, clntcv2m, bcoboemnl, 0), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(1388647610, new DDeevpfE(context, bcoboemnl, clntcv2m, i2), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(350063036, new zImCFC(i2, clntcv2m), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-169229251, new zImCFC(i3, clntcv2m), a9wpCYS), null, 0L, 0L, 0L, 0L, null, a9wpCYS, 1772592, 0, 16276);
        } else {
            a9wpCYS.VIhQS3();
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            xjXER = new EffectDef_XjXER(i, 19);
            v1apS2.ul9uLJUM = xjXER;
        }
    }

    public static List lfEweIeJ(ArrayList arrayList, Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            kD6XDyk.rinpGNjq6(MediaCodec_L8WylxF6.UgSSdblux(NypfFTf(str, arrayList), str), hashSet);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            I4m96r i4m96r = (I4m96r) obj;
            if (set.contains(i4m96r.f6rOkeW) && !hashSet.contains(i4m96r.f6rOkeW)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add(((I4m96r) obj2).whjgU);
        }
        if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)).size() != 1) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            arrayList4.add(((I4m96r) obj3).f6rOkeW);
        }
        return arrayList4;
    }

    public static ArrayList nccOKIk2y() {
        return BVWVeKmIb.UwABhz(nt7swQW2.f6rOkeW, oq9Xze3p.w1oFEcp8(H7GvC0.f6rOkeW, iX3H1Q1s.f6rOkeW, BYlRBxv.f6rOkeW, BgGuEr.f6rOkeW, nu5NP.f6rOkeW, kocH6LVS.f6rOkeW, r8ClU2.f6rOkeW, vAV9DM.f6rOkeW, dx5RSpU.f6rOkeW, NPsHw9YP.f6rOkeW, lQZpiDzvY.f6rOkeW, NQzMZQOu2.f6rOkeW, HJDvvL.f6rOkeW, uVcc3Iu.whjgU, OgBHFgCV0.f6rOkeW, dbkNzOq5l.f6rOkeW, lw9Nv.f6rOkeW, bpGkI.f6rOkeW, FV14xD.f6rOkeW, MbYVxX.f6rOkeW, wH4wuRQ.f6rOkeW, grla4d.f6rOkeW, cC5lh.f6rOkeW, PUcpUr.f6rOkeW, EMXZV.f6rOkeW, DwAMLB.f6rOkeW, Sq4uPI.f6rOkeW, cwnmlr.f6rOkeW, DbPfw6.f6rOkeW, fMbCB.f6rOkeW, d60zeOyNE.f6rOkeW, jtCXD.f6rOkeW, hBCNOBVTp.f6rOkeW, hQ1Woe.f6rOkeW, qMwjw.f6rOkeW));
    }

    public static final obTvKK6 nxY6Wnl(PoseTrack_A9wpCYS a9wpCYS) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.vm8bbaTX(206, PoseTrack_ozfQRXd.l844Z);
        if (a9wpCYS.w1oFEcp8) {
            yCstJF.u7AVZt5(a9wpCYS.Nz1TwXGk);
        }
        Object IexGxNR2 = a9wpCYS.IexGxNR();
        yuTZcCm yutzccm = IexGxNR2 instanceof yuTZcCm ? (yuTZcCm) IexGxNR2 : null;
        if (yutzccm == null) {
            a9wpCYS2 = a9wpCYS;
            yutzccm = new yuTZcCm(new obTvKK6(a9wpCYS2, a9wpCYS.UhKhm3qDn, a9wpCYS.VqSO4Lt, a9wpCYS.YjE2wtb2, a9wpCYS.pCMOplmOO.wG8XtF));
            a9wpCYS2.bZnQgG(yutzccm);
        } else {
            a9wpCYS2 = a9wpCYS;
        }
        obTvKK6 obtvkk6 = yutzccm.ADIKda;
        obtvkk6.UgSSdblux.setValue(a9wpCYS2.yzolvGg());
        a9wpCYS2.VqSO4Lt(false);
        return obtvkk6;
    }

    public static final void pCMOplmOO(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        OeH2scV0n oeH2scV0n2 = oeH2scV0n;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(968116554);
        int i3 = i | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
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
            PoseTrack_SOH0xex.whjgU(clntcv2m.P6ghhKX(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
            a9wpCYS2 = a9wpCYS;
            i2 = 2;
            oeH2scV0n2 = oeH2scV0n;
            EffectDef_q6Jrxn.pCMOplmOO(oeH2scV0n2, null, false, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1684081358, new PoseTrack_X6DnFSA29(i2, clntcv2m), a9wpCYS2), a9wpCYS2, (i3 & 14) | 805306368, 510);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new N21sYh(oeH2scV0n2, i, i2);
        }
    }

    public static final G47j96X qLct9R1Ik(HCC68jVF hCC68jVF) {
        HCC68jVF v1apS2 = v1apS(hCC68jVF);
        float K9OlLG2 = (int) (v1apS2.K9OlLG() >> 32);
        float K9OlLG3 = (int) (v1apS2.K9OlLG() & 4294967295L);
        G47j96X NypfFTf2 = v1apS2.NypfFTf(hCC68jVF, true);
        float f = NypfFTf2.f6rOkeW;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        if (f > K9OlLG2) {
            f = K9OlLG2;
        }
        float f3 = NypfFTf2.whjgU;
        if (f3 < TimelineKeyframeEngine.ezDzCv6) {
            f3 = 0.0f;
        }
        if (f3 > K9OlLG3) {
            f3 = K9OlLG3;
        }
        float f4 = NypfFTf2.ezDzCv6;
        if (f4 < TimelineKeyframeEngine.ezDzCv6) {
            f4 = 0.0f;
        }
        if (f4 <= K9OlLG2) {
            K9OlLG2 = f4;
        }
        float f5 = NypfFTf2.ul9uLJUM;
        if (f5 >= TimelineKeyframeEngine.ezDzCv6) {
            f2 = f5;
        }
        if (f2 <= K9OlLG3) {
            K9OlLG3 = f2;
        }
        if (f == K9OlLG2 || f3 == K9OlLG3) {
            return G47j96X.l844Z;
        }
        long ul9uLJUM2 = v1apS2.ul9uLJUM((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        long ul9uLJUM3 = v1apS2.ul9uLJUM((Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(K9OlLG2) << 32));
        long ul9uLJUM4 = v1apS2.ul9uLJUM((Float.floatToRawIntBits(K9OlLG2) << 32) | (Float.floatToRawIntBits(K9OlLG3) & 4294967295L));
        long ul9uLJUM5 = v1apS2.ul9uLJUM((Float.floatToRawIntBits(K9OlLG3) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (ul9uLJUM3 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (ul9uLJUM5 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (ul9uLJUM4 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (ul9uLJUM2 & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (ul9uLJUM3 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (ul9uLJUM5 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (ul9uLJUM4 & 4294967295L));
        return new G47j96X(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    public static String rDKpR1(String str, String str2) {
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder("`room_table_modification_trigger_");
        sb.append(str);
        sb.append('_');
        return lwH0w.K9OlLG(sb, str2, '`');
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SPynTFN rGxYDgGQl(MediaCodec_bUEUb2 bueub2, int i, int i2) {
        DataModel_QTFpCLH qTFpCLH;
        boolean Ads_z;
        Object qTFpCLH2;
        Object qTFpCLH3;
        float f = bueub2.ul9uLJUM;
        try {
            qTFpCLH = new MediaCodecList(0).getCodecInfos();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        boolean z2 = qTFpCLH instanceof DataModel_QTFpCLH;
        DataModel_QTFpCLH qTFpCLH4 = qTFpCLH;
        if (z2) {
            qTFpCLH4 = null;
        }
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) qTFpCLH4;
        if (mediaCodecInfoArr != null) {
            for (MediaCodecInfo mediaCodecInfo : mediaCodecInfoArr) {
                if (mediaCodecInfo.isEncoder()) {
                    String name = mediaCodecInfo.getName();
                    name.getClass();
                    if (T2AXuk0.BeCsUfuE(name, ".secure", false)) {
                        continue;
                    } else {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        supportedTypes.getClass();
                        int length = supportedTypes.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (T2AXuk0.HyZdy(supportedTypes[i3], "video/avc", true)) {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        Ads_z = mediaCodecInfo.isHardwareAccelerated();
                                    } else {
                                        String name2 = mediaCodecInfo.getName();
                                        name2.getClass();
                                        if (!name2.startsWith("c2.android.")) {
                                            String name3 = mediaCodecInfo.getName();
                                            name3.getClass();
                                            if (!name3.startsWith("OMX.google.")) {
                                                Ads_z = true;
                                            }
                                        }
                                        Ads_z = false;
                                    }
                                    if (Ads_z) {
                                        try {
                                            qTFpCLH2 = mediaCodecInfo.getCapabilitiesForType("video/avc").getVideoCapabilities();
                                        } catch (Throwable th2) {
                                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                                        }
                                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                            qTFpCLH2 = null;
                                        }
                                        MediaCodecInfo.VideoCapabilities videoCapabilities = (MediaCodecInfo.VideoCapabilities) qTFpCLH2;
                                        if (videoCapabilities != null && videoCapabilities.isSizeSupported(i, i2)) {
                                            try {
                                                qTFpCLH3 = (Double) videoCapabilities.getSupportedFrameRatesFor(i, i2).getUpper();
                                            } catch (Throwable th3) {
                                                qTFpCLH3 = new DataModel_QTFpCLH(th3);
                                            }
                                            if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                                                qTFpCLH3 = null;
                                            }
                                            Double d = (Double) qTFpCLH3;
                                            if (d != null) {
                                                int floor = (int) Math.floor(Math.min(f, d.doubleValue()));
                                                int i4 = floor >= 1 ? floor : 1;
                                                int BeCsUfuE2 = (int) EffectDef_p54LN8d.BeCsUfuE((long) (i * i2 * EffectDef_p54LN8d.j8bBm6Bc(f, 1.0f, 240.0f) * 0.15d), 8000000L, 40000000L);
                                                Integer lower = videoCapabilities.getBitrateRange().getLower();
                                                lower.getClass();
                                                int intValue = lower.intValue();
                                                Integer upper = videoCapabilities.getBitrateRange().getUpper();
                                                upper.getClass();
                                                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(BeCsUfuE2, intValue, upper.intValue());
                                                String name4 = mediaCodecInfo.getName();
                                                name4.getClass();
                                                SPynTFN sPynTFN = new SPynTFN();
                                                sPynTFN.f6rOkeW = name4;
                                                sPynTFN.whjgU = i4;
                                                sPynTFN.ezDzCv6 = Nz1TwXGk2;
                                                return sPynTFN;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final boolean rj2oTU(Object obj) {
        if (obj instanceof gyFMVY) {
            gyFMVY gyfmvy = (gyFMVY) obj;
            if (gyfmvy.whjgU() == DepthMeshTextureRenderer.lfEweIeJ || gyfmvy.whjgU() == Graphics_yhKfRoIU.nccOKIk2y || gyfmvy.whjgU() == Timeline_t78RT.rj2oTU) {
                Object value = gyfmvy.getValue();
                if (value == null) {
                    return true;
                }
                return rj2oTU(value);
            }
        } else if (!(obj instanceof EevsR) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (ezDzCv6[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long[] u7AVZt5(String str) {
        Object obj;
        str.getClass();
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(str);
                Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount()).iterator();
                while (true) {
                    if (!((vga4y9f) it).QVd7WzeM) {
                        obj = null;
                        break;
                    }
                    obj = ((vga4y9f) it).next();
                    String string = mediaExtractor.getTrackFormat(((Number) obj).intValue()).getString("mime");
                    if (string != null && string.startsWith("video/")) {
                        break;
                    }
                }
                Integer num = (Integer) obj;
                if (num == null) {
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused) {
                    }
                    return null;
                }
                mediaExtractor.selectTrack(num.intValue());
                ArrayList arrayList = new ArrayList();
                do {
                    long sampleTime = mediaExtractor.getSampleTime();
                    if (sampleTime < 0) {
                        break;
                    }
                    arrayList.add(Long.valueOf(sampleTime));
                } while (mediaExtractor.advance());
                long[] eV98xC0 = BVWVeKmIb.eV98xC0(arrayList);
                try {
                    mediaExtractor.release();
                } catch (Throwable unused2) {
                }
                return eV98xC0;
            } catch (Throwable unused3) {
                return null;
            }
        } catch (Exception unused4) {
            mediaExtractor.release();
            return null;
        } catch (Throwable th) {
            try {
                mediaExtractor.release();
            } catch (Throwable unused5) {
            }
            throw th;
        }
    }

    public static final void udFZ2CUi(GtD5mWqR gtD5mWqR, int i, Object obj, int i2, Object obj2) {
        int i3 = gtD5mWqR.u7AVZt5 - gtD5mWqR.rGxYDgGQl[gtD5mWqR.O6GpiiET - 1].whjgU;
        Object[] objArr = gtD5mWqR.kYyJL6z;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final void ul9uLJUM(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(245701969);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(4.0f)), 5.0f, 1.0f), XcKdE5p6S.ADIKda, EffectDef_swMCD5Wa.kYyJL6z(9), null, ZSYDwg6.VqSO4Lt, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 262056);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_skLZXB(str, i, 14);
        }
    }

    public static final HCC68jVF v1apS(HCC68jVF hCC68jVF) {
        HCC68jVF hCC68jVF2;
        HCC68jVF lfEweIeJ2 = hCC68jVF.lfEweIeJ();
        while (true) {
            HCC68jVF hCC68jVF3 = lfEweIeJ2;
            hCC68jVF2 = hCC68jVF;
            hCC68jVF = hCC68jVF3;
            if (hCC68jVF == null) {
                break;
            }
            lfEweIeJ2 = hCC68jVF.lfEweIeJ();
        }
        S5IhT s5IhT = hCC68jVF2 instanceof S5IhT ? (S5IhT) hCC68jVF2 : null;
        if (s5IhT == null) {
            return hCC68jVF2;
        }
        S5IhT s5IhT2 = s5IhT.u7AVZt5;
        while (true) {
            S5IhT s5IhT3 = s5IhT2;
            S5IhT s5IhT4 = s5IhT;
            s5IhT = s5IhT3;
            if (s5IhT == null) {
                return s5IhT4;
            }
            s5IhT2 = s5IhT.u7AVZt5;
        }
    }

    public static final void vnhhF08tq(GtD5mWqR gtD5mWqR, int i, Object obj) {
        gtD5mWqR.kYyJL6z[(gtD5mWqR.u7AVZt5 - gtD5mWqR.rGxYDgGQl[gtD5mWqR.O6GpiiET - 1].whjgU) + i] = obj;
    }

    public static final void w1oFEcp8(HashSet hashSet, HashMap hashMap, Graphics_In05yeQw in05yeQw, List list, long j, int i, long j2, LinkedHashSet linkedHashSet, long j3, int i2, int i3) {
        Graphics_In05yeQw in05yeQw2;
        long j4;
        long j5;
        List list2;
        long j6;
        HashMap hashMap2 = hashMap;
        if (i3 < 3) {
            HashSet hashSet2 = hashSet;
            if (hashSet2.add(new DataModel_ghIqyIBc(Long.valueOf(j3), Integer.valueOf(i2), Integer.valueOf(i3)))) {
                Long valueOf = Long.valueOf(j3);
                Object obj = hashMap2.get(valueOf);
                if (obj == null) {
                    in05yeQw2 = in05yeQw;
                    obj = (List) in05yeQw2.invoke(Long.valueOf(j3));
                    hashMap2.put(valueOf, obj);
                } else {
                    in05yeQw2 = in05yeQw;
                }
                int i4 = 0;
                for (Object obj2 : BVWVeKmIb.tDwmhV29((List) obj, i2)) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    Xke4AdRM xke4AdRM = (Xke4AdRM) obj2;
                    List list3 = EffectDef_X5eGk7w.f6rOkeW;
                    String str = xke4AdRM.f6rOkeW;
                    Map map = xke4AdRM.whjgU;
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str);
                    if ((whjgU2 != null ? whjgU2.qLct9R1Ik : null) == rNQUL1DZ.TEMPORAL) {
                        String str2 = xke4AdRM.f6rOkeW;
                        int hashCode = str2.hashCode();
                        if (hashCode == 3107365) {
                            j4 = j;
                            j5 = j3;
                            if (str2.equals("echo")) {
                                ArrayList f6rOkeW2 = OGAqC.f6rOkeW(j5, map);
                                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
                                int size = f6rOkeW2.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj3 = f6rOkeW2.get(i6);
                                    i6++;
                                    arrayList.add(Long.valueOf(((Number) ((DataModel_yluye) obj3).ADIKda).longValue()));
                                }
                                list2 = arrayList;
                            }
                            LX3NpR lX3NpR = xqn5bOAtK.f6rOkeW;
                            j6 = j5;
                            list2 = xqn5bOAtK.whjgU(xke4AdRM.f6rOkeW, j6, j4, i, xke4AdRM.whjgU);
                        } else if (hashCode == 311920421) {
                            j4 = j;
                            j5 = j3;
                            if (str2.equals("posterize_time")) {
                                List list4 = OGAqC.f6rOkeW;
                                Float f = (Float) map.get("frameRate");
                                list2 = Timeline_xc1.LjzdkTaiR(Long.valueOf(OGAqC.l844Z(f != null ? f.floatValue() : 24.0f, j5, j4)));
                            }
                            LX3NpR lX3NpR2 = xqn5bOAtK.f6rOkeW;
                            j6 = j5;
                            list2 = xqn5bOAtK.whjgU(xke4AdRM.f6rOkeW, j6, j4, i, xke4AdRM.whjgU);
                        } else if (hashCode == 778476105 && str2.equals("time_displacement")) {
                            CharSequence charSequence = (CharSequence) xke4AdRM.ul9uLJUM.get("mapLayer");
                            if (charSequence == null || charSequence.length() == 0) {
                                j5 = j3;
                                list2 = Timeline_xc1.LjzdkTaiR(Long.valueOf(j5));
                            } else {
                                LX3NpR lX3NpR3 = xqn5bOAtK.f6rOkeW;
                                j6 = j3;
                                list2 = xqn5bOAtK.whjgU(xke4AdRM.f6rOkeW, j6, j, i, xke4AdRM.whjgU);
                            }
                        } else {
                            j4 = j;
                            j5 = j3;
                            LX3NpR lX3NpR22 = xqn5bOAtK.f6rOkeW;
                            j6 = j5;
                            list2 = xqn5bOAtK.whjgU(xke4AdRM.f6rOkeW, j6, j4, i, xke4AdRM.whjgU);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : list2) {
                            long longValue = ((Number) obj4).longValue();
                            if (longValue >= j && longValue < j2) {
                                arrayList2.add(obj4);
                            }
                        }
                        int i7 = 0;
                        for (int size2 = arrayList2.size(); i7 < size2; size2 = size2) {
                            int Ads_i8 = i7 + 1;
                            long longValue2 = ((Number) arrayList2.get(i7)).longValue();
                            linkedHashSet.add(Long.valueOf(longValue2));
                            w1oFEcp8(hashSet2, hashMap2, in05yeQw2, list, j, i, j2, linkedHashSet, longValue2, i4, i3 + 1);
                            hashSet2 = hashSet;
                            hashMap2 = hashMap;
                            in05yeQw2 = in05yeQw;
                            i7 = Ads_i8;
                            arrayList2 = arrayList2;
                        }
                    }
                    hashSet2 = hashSet;
                    hashMap2 = hashMap;
                    in05yeQw2 = in05yeQw;
                    i4 = i5;
                }
            }
        }
    }

    public static final long wDcZsq(PoseTrack_A9wpCYS a9wpCYS) {
        return a9wpCYS.UhKhm3qDn;
    }

    public static final PKZt48 wG8XtF() {
        PKZt48 pKZt48 = ABtCvv;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.CheckBox", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(19.0f, 3.0f, 5.0f, 3.0f);
        HFMOOd6dn2.l844Z(-1.11f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(14.0f);
        HFMOOd6dn2.l844Z(1.11f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.89f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 17.0f);
        HFMOOd6dn2.ADIKda(-5.0f, -5.0f);
        HFMOOd6dn2.ADIKda(1.41f, -1.41f);
        HFMOOd6dn2.pCMOplmOO(10.0f, 14.17f);
        HFMOOd6dn2.ADIKda(7.59f, -7.59f);
        HFMOOd6dn2.pCMOplmOO(19.0f, 8.0f);
        HFMOOd6dn2.ADIKda(-9.0f, 9.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ABtCvv = whjgU2;
        return whjgU2;
    }

    public static final boolean wZgCypW(wL89hH0Zv wl89hh0zv, long j) {
        if (!wl89hh0zv.ADIKda.v1apS) {
            return false;
        }
        EK2o2 eK2o2 = (EK2o2) EffectDef_ts0.tGbU5au(wl89hh0zv).HyZdy.ETXmI;
        if (!eK2o2.A05T2PMh.v1apS) {
            return false;
        }
        long w1oFEcp82 = eK2o2.w1oFEcp8(0L);
        float intBitsToFloat = Float.intBitsToFloat((int) (w1oFEcp82 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (w1oFEcp82 & 4294967295L));
        long j2 = wl89hh0zv.u7AVZt5;
        float f = ((int) (j2 >> 32)) + intBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + intBitsToFloat2;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (intBitsToFloat > intBitsToFloat3 || intBitsToFloat3 > f) {
            return false;
        }
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return intBitsToFloat2 <= intBitsToFloat4 && intBitsToFloat4 <= f2;
    }

    public static final void whjgU(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(15278408);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_wMIEmhTEE.tbvUv(), null, K1RHrz.wZgCypW(ag92vGOx1, 20.0f), XcKdE5p6S.LjzdkTaiR, a9wpCYS2, 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 10.0f));
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (14 & i2) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_skLZXB(str, i, 15);
        }
    }

    public static final void yzolvGg(DataModel_ku1nCC8J ku1ncc8j, String str, String str2, ixQaRVkBD ixqarvkbd, dLG4I dlg4i) {
        BR5hKZl9 bR5hKZl9;
        ListIterator listIterator = ku1ncc8j.listIterator();
        int i = 0;
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                i = -1;
                break;
            } else if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str)) {
                break;
            } else {
                i++;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i);
        if (wrzndvw == null || (bR5hKZl9 = wrzndvw.ul9uLJUM) == null) {
            return;
        }
        Iterable<Timeline_xsf5Ve8AE> rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
        if (rGxYDgGQl2 == null) {
            rGxYDgGQl2 = iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rGxYDgGQl2, 10));
        for (Timeline_xsf5Ve8AE xsf5ve8ae : rGxYDgGQl2) {
            if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae.f6rOkeW, str2)) {
                xsf5ve8ae = xsf5ve8ae.AAWjF6fH(ixqarvkbd, (List) dlg4i.invoke(xsf5ve8ae.UgSSdblux(ixqarvkbd)));
            }
            arrayList.add(xsf5ve8ae);
        }
        ku1ncc8j.set(i, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i), null, null, null, EffectDef_kg2B870dM.udFZ2CUi(bR5hKZl9, arrayList), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
    }
}
