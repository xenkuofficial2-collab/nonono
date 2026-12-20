package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import com.eureka.keytools.R;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.Ads_io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_ahYTF0COw {
    public static final byte[] AAWjF6fH;
    public static final BFTdO ADIKda;
    public static final MLInfer_p40 ETXmI;
    public static final h7SNN HFMOOd6dn;
    public static PKZt48 K9OlLG;
    public static PKZt48 LyrUgTu;
    public static final byte[] QVd7WzeM;
    public static final h7SNN UgSSdblux;
    public static PKZt48 VqSO4Lt;
    public static final ba1 ezDzCv6;
    public static final Analytics_js1 f6rOkeW = new Analytics_js1(12);
    public static final float l844Z;
    public static final jkIz9qD pCMOplmOO;
    public static final h7SNN ul9uLJUM;
    public static FffiRVf wZgCypW;
    public static final ba1 whjgU;
    public static final un yzolvGg;

    static {
        int i = 3;
        whjgU = new ba1("UNDEFINED", i);
        ezDzCv6 = new ba1("REUSABLE_CLAIMED", i);
        h7SNN h7snn = h7SNN.VqSO4Lt;
        ul9uLJUM = h7snn;
        l844Z = 0.38f;
        UgSSdblux = h7snn;
        HFMOOd6dn = h7SNN.rj2oTU;
        pCMOplmOO = new jkIz9qD();
        ADIKda = new BFTdO();
        AAWjF6fH = new byte[]{0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
        QVd7WzeM = new byte[]{0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};
        ETXmI = new MLInfer_p40(18);
        yzolvGg = new un(26);
    }

    public static final void A05T2PMh(Skjdi skjdi, Object obj) {
        if (!(skjdi instanceof LpWftIoY)) {
            skjdi.resumeWith(obj);
            return;
        }
        LpWftIoY lpWftIoY = (LpWftIoY) skjdi;
        FNuV1kd fNuV1kd = lpWftIoY.ETXmI;
        ZoQjxgQI zoQjxgQI = lpWftIoY.yzolvGg;
        Throwable f6rOkeW2 = DataModel_YFwOZ.f6rOkeW(obj);
        Object xVygzJb0X = f6rOkeW2 == null ? obj : new XVygzJb0X(f6rOkeW2, false);
        if (fNuV1kd.nccOKIk2y(zoQjxgQI.getContext())) {
            lpWftIoY.LyrUgTu = xVygzJb0X;
            lpWftIoY.QVd7WzeM = 1;
            fNuV1kd.kYyJL6z(zoQjxgQI.getContext(), lpWftIoY);
            return;
        }
        w72Vm f6rOkeW3 = ffyVhVy.f6rOkeW();
        if (f6rOkeW3.QVd7WzeM >= 4294967296L) {
            lpWftIoY.LyrUgTu = xVygzJb0X;
            lpWftIoY.QVd7WzeM = 1;
            f6rOkeW3.YjE2wtb2(lpWftIoY);
            return;
        }
        f6rOkeW3.wDcZsq(true);
        try {
            lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) zoQjxgQI.getContext().O6GpiiET(Graphics_k91.VqSO4Lt);
            if (lbpc7rgt0 == null || lbpc7rgt0.whjgU()) {
                Object obj2 = lpWftIoY.wZgCypW;
                URTwCe9Pt context = zoQjxgQI.getContext();
                Object tGbU5au = EffectDef_dw.tGbU5au(context, obj2);
                BF4hSPBF nxY6Wnl = tGbU5au != EffectDef_dw.yzolvGg ? EffectDef_kg2B870dM.nxY6Wnl(zoQjxgQI, context, tGbU5au) : null;
                try {
                    zoQjxgQI.resumeWith(obj);
                } finally {
                    if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                        EffectDef_dw.nRQYckxJL(context, tGbU5au);
                    }
                }
            } else {
                lpWftIoY.resumeWith(UI_s6jImW7A.QVd7WzeM(lbpc7rgt0.ADIKda()));
            }
            while (f6rOkeW3.rDKpR1()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void AAWjF6fH(PKZt48 pKZt48, String str, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        a9wpCYS2.tGbU5au(-1262107413);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 48);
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
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), 14.0f), j, a9wpCYS2, (i2 & 14) | 3504, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
            PoseTrack_SOH0xex.whjgU(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS, ((i2 >> 3) & 14) | 24960, 48, 260074);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_h61ROC(pKZt48, str, j, i);
        }
    }

    public static final PoseTrack_I5TUgJER ABtCvv(int i, EevsR eevsR, PoseTrack_A9wpCYS a9wpCYS) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new PoseTrack_I5TUgJER(eevsR, true, i);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        PoseTrack_I5TUgJER i5TUgJER = (PoseTrack_I5TUgJER) NypfFTf;
        if (!EffectDef_kpF3wsvz.efpUr(i5TUgJER.QVd7WzeM, eevsR)) {
            boolean Ads_z = i5TUgJER.QVd7WzeM == null;
            i5TUgJER.QVd7WzeM = eevsR;
            if (!Ads_z && i5TUgJER.AAWjF6fH) {
                d1j8kzvbl d1j8kzvblVar = i5TUgJER.ETXmI;
                if (d1j8kzvblVar != null) {
                    PoseTrack_tjtcvTYgF tjtcvtygf = d1j8kzvblVar.f6rOkeW;
                    if (tjtcvtygf != null) {
                        tjtcvtygf.rj2oTU(d1j8kzvblVar, null);
                    }
                    i5TUgJER.ETXmI = null;
                }
                ArrayList arrayList = i5TUgJER.yzolvGg;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        d1j8kzvbl d1j8kzvblVar2 = (d1j8kzvbl) arrayList.get(i2);
                        PoseTrack_tjtcvTYgF tjtcvtygf2 = d1j8kzvblVar2.f6rOkeW;
                        if (tjtcvtygf2 != null) {
                            tjtcvtygf2.rj2oTU(d1j8kzvblVar2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return i5TUgJER;
    }

    public static final void ADIKda(P3kFyK0g4 p3kFyK0g4, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-2042226021);
        int i2 = (a9wpCYS.HFMOOd6dn(p3kFyK0g4) ? 4 : 2) | i;
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            if (p3kFyK0g4 == null || !p3kFyK0g4.HFMOOd6dn) {
                a9wpCYS.rinpGNjq6(-1747222905);
            } else {
                a9wpCYS.rinpGNjq6(-1743534711);
                PKZt48 pKZt48 = EffectDef_QiFiuoIc.whjgU;
                if (pKZt48 == null) {
                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Outlined.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(11.99f, 2.0f);
                    HFMOOd6dn2.ul9uLJUM(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    HFMOOd6dn2.ETXmI(4.47f, 10.0f, 9.99f, 10.0f);
                    HFMOOd6dn2.ul9uLJUM(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                    HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 11.99f, 2.0f);
                    HFMOOd6dn2.ezDzCv6();
                    HFMOOd6dn2.AAWjF6fH(12.0f, 20.0f);
                    HFMOOd6dn2.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.58f, -8.0f, -8.0f);
                    HFMOOd6dn2.ETXmI(3.58f, -8.0f, 8.0f, -8.0f);
                    HFMOOd6dn2.ETXmI(8.0f, 3.58f, 8.0f, 8.0f);
                    HFMOOd6dn2.ETXmI(-3.58f, 8.0f, -8.0f, 8.0f);
                    HFMOOd6dn2.ezDzCv6();
                    HFMOOd6dn2.AAWjF6fH(12.5f, 7.0f);
                    HFMOOd6dn2.pCMOplmOO(11.0f, 7.0f);
                    HFMOOd6dn2.LyrUgTu(6.0f);
                    HFMOOd6dn2.ADIKda(5.25f, 3.15f);
                    v9PYFr2V.LjzdkTaiR(HFMOOd6dn2, 0.75f, -1.23f, -4.5f, -2.67f);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    pKZt48 = d5fsfvv1s.whjgU();
                    EffectDef_QiFiuoIc.whjgU = pKZt48;
                }
                AAWjF6fH(pKZt48, ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).qb1PpZK(p3kFyK0g4.l844Z), XcKdE5p6S.nxY6Wnl, a9wpCYS, 384);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NhZ8Gz(p3kFyK0g4, i, i3);
        }
    }

    public static final Zct16i BeCsUfuE(View view) {
        Zct16i zct16i = (Zct16i) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (zct16i != null) {
            return zct16i;
        }
        Zct16i zct16i2 = new Zct16i();
        view.setTag(R.id.pooling_container_listener_holder_tag, zct16i2);
        return zct16i2;
    }

    public static yykFTH CaRhJh1(int i, wxsYeFdA7 wxsyefda7, xi0 xi0Var) {
        yykFTH f6rOkeW2 = yykFTH.f6rOkeW(wxsyefda7, xi0Var);
        while (true) {
            int i2 = f6rOkeW2.f6rOkeW;
            if (i2 == i) {
                return f6rOkeW2;
            }
            cJndfciT.u7AVZt5("Ignoring unknown WAV chunk: ", i2, new StringBuilder(String.valueOf(i2).length() + 28));
            long j = f6rOkeW2.whjgU;
            long j2 = 8 + j;
            if ((1 & j) != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 40);
                sb.append("Chunk Net_is too large (~2GB+) to skip; id: ");
                sb.append(i2);
                throw y.whjgU(sb.toString());
            }
            wxsyefda7.v1apS((int) j2);
            f6rOkeW2 = yykFTH.f6rOkeW(wxsyefda7, xi0Var);
        }
    }

    public static jqaILr9x4 DeqBrqJkz(String str, GLRender_wD1oe4 wd1oe4) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object ul9uLJUM2 = new K6fzuJ(2, str, false).ul9uLJUM();
        if (!(ul9uLJUM2 instanceof Gs0LuPN)) {
            throw new GWv0u("Value " + ul9uLJUM2 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM2.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
        }
        linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM2).f6rOkeW);
        wMi0ucE wmi0uce = new wMi0ucE(new Graphics_EP5YqZ(wd1oe4, 27, linkedHashSet), 3);
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        for (String str2 : linkedHashMap.keySet()) {
            str2.getClass();
            Object obj = linkedHashMap.get(str2);
            if (obj == null) {
                throw new GWv0u("No value for ".concat(str2), 6);
            }
            gs0LuPN.v1apS(vnhhF08tq(str2, obj, wmi0uce), str2);
        }
        return new jqaILr9x4(gs0LuPN.toString(), BVWVeKmIb.ChGta(linkedHashSet));
    }

    public static final void ETXmI(P3kFyK0g4 p3kFyK0g4, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1498117077);
        int i2 = (a9wpCYS.HFMOOd6dn(p3kFyK0g4) ? 4 : 2) | i;
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            if (p3kFyK0g4 == null || !p3kFyK0g4.UgSSdblux) {
                a9wpCYS.rinpGNjq6(-1403739401);
            } else {
                a9wpCYS.rinpGNjq6(-1400519462);
                AAWjF6fH(EffectDef_mkhcLAB.udFZ2CUi(), clntcv2m.Qt5omzVZV(p3kFyK0g4.ezDzCv6, p3kFyK0g4.ul9uLJUM), XcKdE5p6S.JDp16, a9wpCYS, 384);
            }
            a9wpCYS.VqSO4Lt(false);
            if (p3kFyK0g4 == null || !p3kFyK0g4.pCMOplmOO) {
                a9wpCYS.rinpGNjq6(-1403739401);
            } else {
                a9wpCYS.rinpGNjq6(-1400361641);
                PKZt48 pKZt48 = EffectDef_ZbzY8.yzolvGg;
                if (pKZt48 == null) {
                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Outlined.Memory", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc ol8hshfc = new oL8HshFc();
                    ol8hshfc.AAWjF6fH(15.0f, 9.0f);
                    ol8hshfc.pCMOplmOO(9.0f, 9.0f);
                    ol8hshfc.LyrUgTu(6.0f);
                    ol8hshfc.HFMOOd6dn(6.0f);
                    ol8hshfc.pCMOplmOO(15.0f, 9.0f);
                    ol8hshfc.ezDzCv6();
                    lwH0w.LjzdkTaiR(ol8hshfc, 13.0f, 13.0f, -2.0f, -2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.ezDzCv6();
                    ol8hshfc.AAWjF6fH(21.0f, 11.0f);
                    ol8hshfc.pCMOplmOO(21.0f, 9.0f);
                    ol8hshfc.HFMOOd6dn(-2.0f);
                    ol8hshfc.pCMOplmOO(19.0f, 7.0f);
                    ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    H6OWkXZ5h.efpUr(ol8hshfc, -2.0f, 15.0f, 3.0f, -2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.HFMOOd6dn(-2.0f);
                    ol8hshfc.pCMOplmOO(11.0f, 3.0f);
                    ol8hshfc.pCMOplmOO(9.0f, 3.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.pCMOplmOO(7.0f, 5.0f);
                    ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.pCMOplmOO(3.0f, 9.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.pCMOplmOO(3.0f, 13.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(-2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(-2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                    ol8hshfc.LyrUgTu(-2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.LyrUgTu(-2.0f);
                    ol8hshfc.HFMOOd6dn(-2.0f);
                    ol8hshfc.LyrUgTu(-2.0f);
                    ol8hshfc.HFMOOd6dn(2.0f);
                    ol8hshfc.ezDzCv6();
                    ol8hshfc.AAWjF6fH(17.0f, 17.0f);
                    ol8hshfc.pCMOplmOO(7.0f, 17.0f);
                    ol8hshfc.pCMOplmOO(7.0f, 7.0f);
                    ol8hshfc.HFMOOd6dn(10.0f);
                    ol8hshfc.LyrUgTu(10.0f);
                    ol8hshfc.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    pKZt48 = d5fsfvv1s.whjgU();
                    EffectDef_ZbzY8.yzolvGg = pKZt48;
                }
                AAWjF6fH(pKZt48, clntcv2m.bkmzgIGm9(), XcKdE5p6S.JDp16, a9wpCYS, 384);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NhZ8Gz(p3kFyK0g4, i, i3);
        }
    }

    public static String EdgpIq(String str, HashMap hashMap) {
        str.getClass();
        if (hashMap.isEmpty()) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object ul9uLJUM2 = new K6fzuJ(2, str, false).ul9uLJUM();
        if (!(ul9uLJUM2 instanceof Gs0LuPN)) {
            throw new GWv0u("Value " + ul9uLJUM2 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM2.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
        }
        linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM2).f6rOkeW);
        Graphics_CemLrv cemLrv = new Graphics_CemLrv(24, hashMap);
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        for (String str2 : linkedHashMap.keySet()) {
            str2.getClass();
            Object obj = linkedHashMap.get(str2);
            if (obj == null) {
                throw new GWv0u("No value for ".concat(str2), 6);
            }
            gs0LuPN.v1apS(vnhhF08tq(str2, obj, cemLrv), str2);
        }
        return gs0LuPN.toString();
    }

    public static final void HFMOOd6dn(String str, Long l, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-2018296577);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(l) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 HFMOOd6dn2 = androidx.compose.animation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f));
            long j = XcKdE5p6S.QVd7WzeM;
            long whjgU2 = frhJOs.whjgU(j, a9wpCYS);
            long j2 = FLGa5.yzolvGg;
            long ezDzCv62 = FLGa5.ezDzCv6(whjgU2, 0.38f);
            Cz1Uw4yUt efpUr = AudioDecodeAAC_Merged.efpUr((AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW));
            if (j == 16) {
                j = efpUr.f6rOkeW;
            }
            long j3 = j;
            if (whjgU2 == 16) {
                whjgU2 = efpUr.whjgU;
            }
            long j4 = whjgU2;
            if (j2 == 16) {
                j2 = efpUr.ezDzCv6;
            }
            EffectDef_P7QN3tBz.ezDzCv6(HFMOOd6dn2, kw71SC.whjgU(16.0f), new Cz1Uw4yUt(j3, j4, j2, ezDzCv62 != 16 ? ezDzCv62 : efpUr.ul9uLJUM), null, EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.rGxYDgGQl, 1.0f), ABtCvv(-769435827, new EffectDef_yTfyK(10, l, clntcv2m, str), a9wpCYS), a9wpCYS, 221184);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(str, l, i, 21);
        }
    }

    public static Skjdi HyZdy(Skjdi skjdi) {
        Skjdi intercepted;
        skjdi.getClass();
        ZoQjxgQI zoQjxgQI = skjdi instanceof ZoQjxgQI ? (ZoQjxgQI) skjdi : null;
        return (zoQjxgQI == null || (intercepted = zoQjxgQI.intercepted()) == null) ? skjdi : intercepted;
    }

    public static final PKZt48 IexGxNR() {
        PKZt48 pKZt48 = VqSO4Lt;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(6.0f, 19.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(10.0f, 5.0f);
        v9PYFr2V.v1apS(ol8hshfc, 6.0f, 5.0f, 14.0f);
        ol8hshfc.AAWjF6fH(14.0f, 5.0f);
        ol8hshfc.LyrUgTu(14.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(18.0f, 5.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        VqSO4Lt = whjgU2;
        return whjgU2;
    }

    public static uDavj664 JDp16(char c) {
        int type = Character.getType(c);
        uDavj664.ADIKda.getClass();
        OymPr oymPr = uDavj664.LyrUgTu;
        if (type >= 0 && type < 17) {
            return (uDavj664) oymPr.get(type);
        }
        if (18 <= type && type < 31) {
            return (uDavj664) oymPr.get(type - 1);
        }
        Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(type, "Category #", " Net_is not defined."));
        return null;
    }

    public static void Je7HgT(HZG6iE9 hZG6iE9, Object obj) {
        if (obj instanceof Gs0LuPN) {
            Gs0LuPN gs0LuPN = (Gs0LuPN) obj;
            Iterator AAWjF6fH2 = gs0LuPN.AAWjF6fH();
            while (AAWjF6fH2.hasNext()) {
                String str = (String) AAWjF6fH2.next();
                Object f6rOkeW2 = gs0LuPN.f6rOkeW(str);
                hZG6iE9.invoke(str, f6rOkeW2);
                Je7HgT(hZG6iE9, f6rOkeW2);
            }
            return;
        }
        if (!(obj instanceof owCtUf)) {
            return;
        }
        owCtUf owctuf = (owCtUf) obj;
        Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, owctuf.f6rOkeW.size()).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return;
            }
            Object f6rOkeW3 = owctuf.f6rOkeW(vga4y9fVar.nextInt());
            hZG6iE9.invoke(null, f6rOkeW3);
            Je7HgT(hZG6iE9, f6rOkeW3);
        }
    }

    public static final void K9OlLG(final String str, final rMiNPd rminpd, final BR5hKZl9 bR5hKZl9, final long j, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Object s0zrp61M;
        bcOBOeMNL bcoboemnl;
        str.getClass();
        rminpd.getClass();
        bR5hKZl9.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(655353042);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.l844Z(rminpd.ordinal()) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(bR5hKZl9) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object obj = bR5hKZl9 instanceof FLGIkr ? ((FLGIkr) bR5hKZl9).whjgU : bR5hKZl9 instanceof bDB2c ? ((bDB2c) bR5hKZl9).whjgU : bR5hKZl9 instanceof hXQHzPE1 ? ((hXQHzPE1) bR5hKZl9).whjgU : null;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | ((i2 & 896) == 256) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf3 == obj2) {
                bcoboemnl = bcoboemnl3;
                s0zrp61M = new S0zrp61M(obj, bcoboemnl, bR5hKZl9, bcoboemnl2, null, 13);
                a9wpCYS.IlzY9q(s0zrp61M);
            } else {
                s0zrp61M = NypfFTf3;
                bcoboemnl = bcoboemnl3;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) s0zrp61M, obj);
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n, null, ABtCvv(253053417, new PoseTrack_GXOKosS04(clntcv2m, str, oeH2scV0n, rminpd, bR5hKZl9, j, bcoboemnl2, bcoboemnl), a9wpCYS), a9wpCYS, 390, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(str, rminpd, bR5hKZl9, j, oeH2scV0n, i) { // from class: mPO2Rf
                public final /* synthetic */ rMiNPd AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ BR5hKZl9 QVd7WzeM;
                public final /* synthetic */ OeH2scV0n yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                    EffectDef_ahYTF0COw.K9OlLG(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void LjzdkTaiR(PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1094448071);
        if (a9wpCYS.EdgpIq(i & 1, (i & 19) != 18)) {
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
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
            i5TUgJER.whjgU(BJ6if9D7.f6rOkeW, a9wpCYS, 54);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_YdwKNi(i, 2, i5TUgJER);
        }
    }

    public static final void LyrUgTu(String str, String str2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str3;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1635164228);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, 6.0f, 1);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 54);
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
            PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6, 11), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 25008, 0, 262120);
            str3 = str2;
            PoseTrack_SOH0xex.whjgU(str3, new LayoutWeightElement(1.0f, false), FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, new SZcY8lIx(2), 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i3 >> 3) & 14) | 1597824, 0, 261032);
            a9wpCYS2 = a9wpCYS;
            i2 = 1;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str3 = str2;
            i2 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new b9Dvl(str, i, str3, i2);
        }
    }

    public static final String NypfFTf(ODAl9zR2E oDAl9zR2E, clnTCv2M clntcv2m) {
        oDAl9zR2E.getClass();
        clntcv2m.getClass();
        switch (oDAl9zR2E.ordinal()) {
            case 0:
                return clntcv2m.b1XlkpM();
            case 1:
                return clntcv2m.jPKe5h();
            case 2:
                return clntcv2m.yOE6tqvL();
            case 3:
                return clntcv2m.fOimT();
            case 4:
                return clntcv2m.YjE2wtb2();
            case 5:
                return clntcv2m.bYC1S3WX();
            case 6:
                return clntcv2m.mYDcoeFTo();
            case 7:
                return clntcv2m.q1Kn5();
            case 8:
                return clntcv2m.nKsccYtj();
            case 9:
                return clntcv2m.WikIoIJI();
            case 10:
                return clntcv2m.FUVvZxWGi();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static final mcuUQ Nz1TwXGk(mcuUQ mcuuq) {
        mcuuq.getClass();
        return mcuuq.ul9uLJUM().ezDzCv6() ? mcuuq : new cNbomBmrU(mcuuq);
    }

    public static final void O6GpiiET(OeH2scV0n oeH2scV0n, dLG4I dlg4i, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        OeH2scV0n oeH2scV0n4;
        a9wpCYS.tGbU5au(-497408614);
        int i2 = 2;
        int i3 = i | (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            Object obj = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n2, a9wpCYS);
            oeH2scV0n4 = oeH2scV0n3;
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n4, a9wpCYS);
            xxxBs8 l844Z2 = xxxbs8.l844Z(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = new PoseTrack_tY44sAOx(nxY6Wnl, nxY6Wnl2, i2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            RHta768t rHta768t = RHta768t.f6rOkeW;
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(l844Z2, rHta768t, (PointerInputEventHandler) NypfFTf);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj2) {
                NypfFTf2 = new PoseTrack_tY44sAOx(nxY6Wnl3, nxY6Wnl4, 3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW3 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW2, rHta768t, (PointerInputEventHandler) NypfFTf2);
            boolean ADIKda2 = a9wpCYS.ADIKda(obj) | a9wpCYS.HFMOOd6dn(nxY6Wnl4);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == obj2) {
                NypfFTf3 = new MediaCodec_HyCS97(obj, 24, nxY6Wnl4);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 f6rOkeW4 = PoseTrack_JJERC.f6rOkeW(f6rOkeW3, false, (dLG4I) NypfFTf3);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW4);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n5);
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
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.K9OlLG(MediaCodec_X5PRUel.ETXmI(BJ6if9D7.f6rOkeW.f6rOkeW(Ag92vGOx1.f6rOkeW, DepthMeshTextureRenderer.ETXmI), TimelineKeyframeEngine.ezDzCv6, -1.5f, 1), 28.0f, 4.0f), XcKdE5p6S.nxY6Wnl, kw71SC.whjgU(2.0f)), a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            oeH2scV0n4 = oeH2scV0n3;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_o4Evb(oeH2scV0n, dlg4i, oeH2scV0n2, oeH2scV0n4, xxxbs8, i);
        }
    }

    public static final void QVd7WzeM(final float f, final long j, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Object gz0sx1h;
        bcOBOeMNL bcoboemnl;
        a9wpCYS.tGbU5au(220461961);
        int i2 = i | (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS);
            int i3 = i2 & Token.DOT;
            boolean Ads_z = i3 == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            String str = null;
            if (Ads_z || NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            Long valueOf = Long.valueOf(j);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | (i3 == 32) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                bcoboemnl = bcoboemnl2;
                gz0sx1h = new gz0Sx1H(j, nxY6Wnl, bcoboemnl, null);
                a9wpCYS.IlzY9q(gz0sx1h);
            } else {
                gz0sx1h = NypfFTf2;
                bcoboemnl = bcoboemnl2;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) gz0sx1h, valueOf);
            Long l = (Long) bcoboemnl.getValue();
            if (l != null) {
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (l != null) {
                    str = clntcv2m.g190Ew0u(Timeline_lEaEuxc.kYyJL6z(l.longValue(), clntcv2m));
                }
            }
            if (str == null) {
                str = "";
            }
            PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(f, j, i) { // from class: AFlRGabNj
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ float ADIKda;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_ahYTF0COw.QVd7WzeM(this.ADIKda, this.AAWjF6fH, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static boolean QsFrG(wxsYeFdA7 wxsyefda7) {
        xi0 xi0Var = new xi0(8);
        int i = yykFTH.f6rOkeW(wxsyefda7, xi0Var).f6rOkeW;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 4);
        xi0Var.JDp16(0);
        int whjgU2 = xi0Var.whjgU();
        if (whjgU2 == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(whjgU2).length() + 23);
        sb.append("Unsupported form type: ");
        sb.append(whjgU2);
        EffectDef_ZbzY8.A05T2PMh(sb.toString());
        return false;
    }

    public static final void UgSSdblux(String str, String str2, int i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(-1337349048);
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 3456, 1010);
            AudioDecodeAAC_Merged.pCMOplmOO(str2, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(i), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i3 >> 3) & 14) | 24960, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(str, str2, i, xxxbs8, i2, 12);
        }
    }

    public static final void UhKhm3qDn(yCstJF ycstjf, DyJKHc dyJKHc, int i) {
        while (true) {
            int i2 = ycstjf.v1apS;
            if (i > i2 && i < ycstjf.O6GpiiET) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            ycstjf.jFnKp();
            if (ycstjf.kYyJL6z(ycstjf.v1apS)) {
                dyJKHc.yzolvGg();
            }
            ycstjf.AAWjF6fH();
        }
    }

    public static u5zsN8 VIhQS3(File file, NcFkgVSma ncFkgVSma) {
        CharSequence charSequence;
        ContentResolver contentResolver = (ContentResolver) ncFkgVSma.ul9uLJUM;
        long length = file.length();
        if (!file.isFile() || length == 0) {
            Analytics_hLre3N.ETXmI("Rendered file Net_is missing or empty");
            return null;
        }
        ContentValues contentValues = new ContentValues();
        String str = (String) ncFkgVSma.f6rOkeW;
        VA9YPkl vA9YPkl = (VA9YPkl) ncFkgVSma.UgSSdblux;
        boolean Ads_z = ncFkgVSma.whjgU;
        contentValues.put("_display_name", str);
        String str2 = vA9YPkl.ADIKda;
        String str3 = vA9YPkl.AAWjF6fH;
        contentValues.put("mime_type", str2);
        int i = 1;
        if (Ads_z) {
            contentValues.put("relative_path", str3.concat("/Keyflow"));
            contentValues.put("is_pending", (Integer) 1);
        } else {
            File file2 = new File(Environment.getExternalStoragePublicDirectory(str3), "Keyflow");
            if (!file2.isDirectory() && !file2.mkdirs()) {
                Analytics_hLre3N.ETXmI("Gallery directory unavailable");
                return null;
            }
            String DVehOvVpO = FrFCZD.DVehOvVpO(80, GQ54eJClC.qKXwb9(new File(str)));
            if (3 <= DVehOvVpO.length()) {
                charSequence = DVehOvVpO.subSequence(0, DVehOvVpO.length());
            } else {
                StringBuilder sb = new StringBuilder(3);
                sb.append((CharSequence) DVehOvVpO);
                int length2 = 3 - DVehOvVpO.length();
                if (1 <= length2) {
                    while (true) {
                        sb.append('_');
                        if (i == length2) {
                            break;
                        }
                        i++;
                    }
                }
                charSequence = sb;
            }
            File createTempFile = File.createTempFile(v9PYFr2V.AAWjF6fH(charSequence.toString(), "_"), ".".concat(GQ54eJClC.rhcemTaC(new File(str))), file2);
            ncFkgVSma.ezDzCv6 = createTempFile;
            contentValues.put("_data", createTempFile.getAbsolutePath());
        }
        try {
            Uri insert = contentResolver.insert((Uri) ncFkgVSma.l844Z, contentValues);
            if (insert == null) {
            }
            if (insert == null) {
                Analytics_hLre3N.ETXmI("MediaStore could not create an entry");
                return null;
            }
            try {
                OutputStream openOutputStream = contentResolver.openOutputStream(insert, "w");
                if (openOutputStream == null) {
                    throw new IOException("MediaStore could not open the file");
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        long IlzY9q = EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, openOutputStream);
                        fileInputStream.close();
                        openOutputStream.close();
                        if (IlzY9q != length) {
                            throw new IOException("Rendered file changed during save");
                        }
                        if (!ncFkgVSma.LyrUgTu(insert)) {
                            throw new IOException("MediaStore did not publish the entry");
                        }
                        file.delete();
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        return new u5zsN8(insert, absolutePath);
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                try {
                    try {
                        contentResolver.delete(insert, null, null);
                        File file3 = (File) ncFkgVSma.ezDzCv6;
                        if (file3 != null) {
                            file3.delete();
                        }
                    } finally {
                        File file4 = (File) ncFkgVSma.ezDzCv6;
                        if (file4 != null) {
                            file4.delete();
                        }
                    }
                } catch (Exception e2) {
                    AudioDecodeAAC_Merged.yzolvGg(e, e2);
                }
                throw e;
            }
        } catch (Exception e3) {
            File file5 = (File) ncFkgVSma.ezDzCv6;
            if (file5 != null) {
                file5.delete();
            }
            throw e3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (defpackage.FrFCZD.M2b6zB(r8) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        if (r12 >= 0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VqSO4Lt(clnTCv2M clntcv2m, BR5hKZl9 bR5hKZl9, long j, bI7TBFTZ bi7tbftz, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str;
        Long l;
        Integer valueOf;
        Integer valueOf2;
        Long valueOf3;
        a9wpCYS.tGbU5au(889931729);
        int i2 = i | (a9wpCYS.HFMOOd6dn(clntcv2m) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(bR5hKZl9) ? 32 : 16) | (a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(bi7tbftz) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            if (bi7tbftz != null) {
                str = bi7tbftz.f6rOkeW;
            }
            str = null;
            if (str == null) {
                a9wpCYS.rinpGNjq6(-876788949);
            } else {
                a9wpCYS.rinpGNjq6(-876788948);
                LyrUgTu(clntcv2m.getFileName(), str, a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            String str2 = bi7tbftz != null ? bi7tbftz.ezDzCv6 : null;
            if (str2 == null) {
                a9wpCYS.rinpGNjq6(-876730483);
            } else {
                a9wpCYS.rinpGNjq6(-876730482);
                LyrUgTu(clntcv2m.getFormat(), str2, a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            if (bi7tbftz != null) {
                long j2 = bi7tbftz.whjgU;
                l = Long.valueOf(j2);
            }
            l = null;
            if (l == null) {
                a9wpCYS.rinpGNjq6(-876648581);
            } else {
                a9wpCYS.rinpGNjq6(-876648580);
                LyrUgTu(clntcv2m.CmvTkTSp(), EffectDef_VVuLd.v1apS(l.longValue()), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            if (bi7tbftz == null || (valueOf = bi7tbftz.ul9uLJUM) == null) {
                valueOf = bR5hKZl9 instanceof FLGIkr ? Integer.valueOf(((FLGIkr) bR5hKZl9).ezDzCv6) : bR5hKZl9 instanceof bDB2c ? Integer.valueOf(((bDB2c) bR5hKZl9).ezDzCv6) : null;
            }
            if (bi7tbftz == null || (valueOf2 = bi7tbftz.l844Z) == null) {
                valueOf2 = bR5hKZl9 instanceof FLGIkr ? Integer.valueOf(((FLGIkr) bR5hKZl9).ul9uLJUM) : bR5hKZl9 instanceof bDB2c ? Integer.valueOf(((bDB2c) bR5hKZl9).ul9uLJUM) : null;
            }
            if (valueOf == null || valueOf2 == null || valueOf.intValue() <= 0 || valueOf2.intValue() <= 0) {
                a9wpCYS.rinpGNjq6(-883293647);
            } else {
                a9wpCYS.rinpGNjq6(-876008430);
                LyrUgTu(clntcv2m.knEam5CU(), valueOf + " × " + valueOf2, a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            Float f = bi7tbftz != null ? bi7tbftz.HFMOOd6dn : null;
            if (f == null) {
                a9wpCYS.rinpGNjq6(-875924359);
            } else {
                a9wpCYS.rinpGNjq6(-875924358);
                float floatValue = f.floatValue();
                String M4CMoUT = clntcv2m.M4CMoUT();
                int round = Math.round(floatValue);
                LyrUgTu(M4CMoUT, Math.abs(floatValue - ((float) round)) < 0.01f ? v9PYFr2V.HFMOOd6dn(round, " fps") : AudioDecodeAAC_Merged.LjzdkTaiR("%.2f fps", Float.valueOf(floatValue)), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            String str3 = bi7tbftz != null ? bi7tbftz.ADIKda : null;
            if (str3 == null) {
                a9wpCYS.rinpGNjq6(-875847479);
            } else {
                a9wpCYS.rinpGNjq6(-875847478);
                LyrUgTu(clntcv2m.tGbU5au(), str3, a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            if (bi7tbftz == null || (valueOf3 = bi7tbftz.UgSSdblux) == null) {
                valueOf3 = bR5hKZl9 instanceof FLGIkr ? Long.valueOf(((FLGIkr) bR5hKZl9).l844Z) : bR5hKZl9 instanceof hXQHzPE1 ? Long.valueOf(((hXQHzPE1) bR5hKZl9).ezDzCv6) : null;
            }
            if (valueOf3 == null || valueOf3.longValue() <= 0) {
                valueOf3 = null;
            }
            if (valueOf3 == null) {
                a9wpCYS.rinpGNjq6(-875570928);
            } else {
                a9wpCYS.rinpGNjq6(-875570927);
                LyrUgTu(clntcv2m.VqSO4Lt(), EffectDef_VVuLd.kYyJL6z(valueOf3.longValue()), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            if (j > 0) {
                a9wpCYS.rinpGNjq6(525948113);
                LyrUgTu(clntcv2m.c8iwpOHW(), EffectDef_VVuLd.kYyJL6z(j), a9wpCYS, 0);
            } else {
                a9wpCYS.rinpGNjq6(-883293647);
            }
            a9wpCYS.VqSO4Lt(false);
            Long l2 = bi7tbftz != null ? bi7tbftz.pCMOplmOO : null;
            if (l2 == null) {
                a9wpCYS.rinpGNjq6(-875390787);
            } else {
                a9wpCYS.rinpGNjq6(-875390786);
                long longValue = l2.longValue();
                LyrUgTu(clntcv2m.S9P2nrG1(), longValue >= 1000000 ? AudioDecodeAAC_Merged.LjzdkTaiR("%.1f Mbps", Double.valueOf(longValue / 1000000.0d)) : v9PYFr2V.pCMOplmOO(longValue / 1000, " kbps"), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            String str4 = bi7tbftz != null ? bi7tbftz.AAWjF6fH : null;
            if (str4 == null) {
                a9wpCYS.rinpGNjq6(-875317751);
            } else {
                a9wpCYS.rinpGNjq6(-875317750);
                LyrUgTu(clntcv2m.OR3ZV9Ue(), str4, a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            if ((bi7tbftz != null ? bi7tbftz.QVd7WzeM : null) == null) {
                a9wpCYS.rinpGNjq6(-875253705);
            } else {
                a9wpCYS.rinpGNjq6(-875253704);
                double intValue = UI_r6.intValue() / 1000.0d;
                LyrUgTu(clntcv2m.K0MjLsSnP(), Math.abs(intValue - ((double) Math.round(intValue))) < 0.01d ? v9PYFr2V.pCMOplmOO(Math.round(intValue), " kHz") : AudioDecodeAAC_Merged.LjzdkTaiR("%.1f kHz", Double.valueOf(intValue)), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            Integer num = bi7tbftz != null ? bi7tbftz.ETXmI : null;
            if (num == null) {
                a9wpCYS.rinpGNjq6(-875166843);
            } else {
                a9wpCYS.rinpGNjq6(-875166842);
                int intValue2 = num.intValue();
                LyrUgTu(clntcv2m.tTXWGp4(), intValue2 != 1 ? intValue2 != 2 ? String.valueOf(intValue2) : clntcv2m.Lf26X() : clntcv2m.bcFS3sd(), a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new GFKaCYw(clntcv2m, bR5hKZl9, j, bi7tbftz, i);
        }
    }

    public static final boolean YjE2wtb2(char c, char c2, boolean Ads_z) {
        if (c == c2) {
            return true;
        }
        if (!Ads_z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Skjdi efpUr(Skjdi skjdi, Skjdi skjdi2, HZG6iE9 hZG6iE9) {
        hZG6iE9.getClass();
        if (hZG6iE9 instanceof NiMjmtpSR) {
            return ((NiMjmtpSR) hZG6iE9).create(skjdi, skjdi2);
        }
        URTwCe9Pt context = skjdi2.getContext();
        return context == eNIMli.ADIKda ? new MEC8HuYhp(skjdi2, skjdi, hZG6iE9) : new u5Fg2WxZ(skjdi2, context, hZG6iE9, skjdi);
    }

    public static final long ezDzCv6(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(1582973811);
        int i2 = i | (a9wpCYS.HFMOOd6dn(pKZt48) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH) | (a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024) | (a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            long j = Ads_z ? FLGa5.l844Z : XcKdE5p6S.NypfFTf;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 62.0f), kw71SC.whjgU(6.0f)), false, null, null, oeH2scV0n, 15);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tSurZN(25);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, true, (dLG4I) NypfFTf);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS, 54);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), j, a9wpCYS, ((i2 >> 3) & 14) | 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, 6.0f));
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, Ads_z ? XcKdE5p6S.jFnKp : XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i2 >> 6) & 14) | 3072, 1010);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vLDbb7rza(pKZt48, str, Ads_z, oeH2scV0n, i, 2);
        }
    }

    public static final PKZt48 j8bBm6Bc() {
        PKZt48 pKZt48 = K9OlLG;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.LinearScale", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(19.5f, 9.5f);
        HFMOOd6dn2.l844Z(-1.03f, TimelineKeyframeEngine.ezDzCv6, -1.9f, 0.62f, -2.29f, 1.5f);
        HFMOOd6dn2.HFMOOd6dn(-2.92f);
        HFMOOd6dn2.ul9uLJUM(13.9f, 10.12f, 13.03f, 9.5f, 12.0f, 9.5f);
        HFMOOd6dn2.ETXmI(-1.9f, 0.62f, -2.29f, 1.5f);
        HFMOOd6dn2.UgSSdblux(6.79f);
        HFMOOd6dn2.ul9uLJUM(6.4f, 10.12f, 5.53f, 9.5f, 4.5f, 9.5f);
        HFMOOd6dn2.ul9uLJUM(3.12f, 9.5f, 2.0f, 10.62f, 2.0f, 12.0f);
        HFMOOd6dn2.ETXmI(1.12f, 2.5f, 2.5f, 2.5f);
        HFMOOd6dn2.l844Z(1.03f, TimelineKeyframeEngine.ezDzCv6, 1.9f, -0.62f, 2.29f, -1.5f);
        HFMOOd6dn2.HFMOOd6dn(2.92f);
        HFMOOd6dn2.l844Z(0.39f, 0.88f, 1.26f, 1.5f, 2.29f, 1.5f);
        HFMOOd6dn2.ETXmI(1.9f, -0.62f, 2.29f, -1.5f);
        HFMOOd6dn2.HFMOOd6dn(2.92f);
        HFMOOd6dn2.l844Z(0.39f, 0.88f, 1.26f, 1.5f, 2.29f, 1.5f);
        HFMOOd6dn2.l844Z(1.38f, TimelineKeyframeEngine.ezDzCv6, 2.5f, -1.12f, 2.5f, -2.5f);
        HFMOOd6dn2.QVd7WzeM(20.88f, 9.5f, 19.5f, 9.5f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        K9OlLG = whjgU2;
        return whjgU2;
    }

    public static final int jFnKp(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int kYyJL6z(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final void l844Z(bcOBOeMNL bcoboemnl, boolean Ads_z) {
        bcoboemnl.setValue(Boolean.valueOf(Ads_z));
    }

    public static final int lfEweIeJ(Layout layout, int i, boolean Ads_z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i || lineEnd == i) {
            if (lineStart == i) {
                if (Ads_z) {
                    return lineForOffset - 1;
                }
            } else if (!Ads_z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static Object nRQYckxJL(HZG6iE9 hZG6iE9, Object obj, Skjdi skjdi) {
        hZG6iE9.getClass();
        URTwCe9Pt context = skjdi.getContext();
        Object dlhurgv = context == eNIMli.ADIKda ? new dlhURGv(skjdi) : new QWy5WO7qo(skjdi, context);
        GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
        return hZG6iE9.invoke(obj, dlhurgv);
    }

    public static List nccOKIk2y(String str, dLG4I dlg4i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Je7HgT(new Graphics_CemLrv(25, new Graphics_EP5YqZ(dlg4i, 28, linkedHashSet)), new Gs0LuPN(str));
        return BVWVeKmIb.ChGta(linkedHashSet);
    }

    public static boolean nxY6Wnl(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final void pCMOplmOO(GrZwg grZwg, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(252490626);
        int i2 = i | (a9wpCYS2.l844Z(grZwg == null ? -1 : grZwg.ordinal()) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
            PoseTrack_ZG7Yauy f6rOkeW2 = PoseTrack_gYxXJROzL.f6rOkeW(XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.ADIKda, a9wpCYS2);
            tjvwl whjgU2 = kw71SC.whjgU(16.0f);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 56.0f);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            if (grZwg != null) {
                a9wpCYS2.rinpGNjq6(1697031591);
                boolean Ads_z = ((i2 & 14) == 4) | ((i2 & Token.DOT) == 32);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new Q4tmNhX(dlg4i, 19, grZwg);
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf, pCMOplmOO2, false, whjgU2, f6rOkeW2, null, null, null, ABtCvv(1353580291, new PoseTrack_VBxM8JI(clntcv2m, 9, grZwg), a9wpCYS2), a9wpCYS2, 805306416, 484);
                EffectDef_q6Jrxn.pCMOplmOO(oeH2scV0n, pCMOplmOO2, false, whjgU2, PoseTrack_gYxXJROzL.ezDzCv6(XcKdE5p6S.nxY6Wnl, a9wpCYS2), EffectDef_mkhcLAB.f6rOkeW(XcKdE5p6S.rGxYDgGQl, 1.0f), null, ABtCvv(997643397, new VCIQp(9, clntcv2m), a9wpCYS2), a9wpCYS, 806879286, 420);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(1697692697);
                EffectDef_q6Jrxn.ezDzCv6(oeH2scV0n, pCMOplmOO2, false, whjgU2, f6rOkeW2, null, null, null, ABtCvv(329898252, new VCIQp(10, clntcv2m), a9wpCYS2), a9wpCYS2, 805306422, 484);
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4((Object) grZwg, (Object) dlg4i, oeH2scV0n, i, 19);
        }
    }

    public static final void qLct9R1Ik(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, PKZt48 pKZt48, String str, boolean Ads_z) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1338752355);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(pKZt48) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            long j = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.vnhhF08tq;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(ag92vGOx1, 1.0f);
            boolean z2 = (i3 & 896) == 256;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new tWZdrgNAJ(10, Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(PoseTrack_JJERC.f6rOkeW(ezDzCv62, false, (dLG4I) NypfFTf), false, null, null, oeH2scV0n, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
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
            long j2 = j;
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j2, a9wpCYS2, ((i3 >> 3) & 14) | 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
            PoseTrack_SOH0xex.whjgU(str, null, j2, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597440, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new keItQ(str, pKZt48, Ads_z, oeH2scV0n, i, 3);
        }
    }

    public static final long rDKpR1(KeyEvent keyEvent) {
        return EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
    }

    public static final void rGxYDgGQl(String str, y4vMVZG y4vmvzg, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1961808478);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.l844Z(y4vmvzg.ordinal()) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int tbvUv = ((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).tbvUv(4.0f);
            boolean l844Z2 = a9wpCYS.l844Z(tbvUv);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new p99rk(tbvUv);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_M5fnhTK.f6rOkeW((p99rk) NypfFTf, oeH2scV0n, new Eq1ja(14, true), ABtCvv(532405504, new PoseTrack_HJB2i4(13, str, y4vmvzg, dlg4i), a9wpCYS), a9wpCYS, 3504, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(str, (Object) y4vmvzg, (Object) dlg4i, (Object) oeH2scV0n, i, 4);
        }
    }

    public static final void rj2oTU(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(-2014905302);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(Ag92vGOx1.f6rOkeW, 1.0f), 16.0f), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EffectDef_XjXER(i, 26);
        }
    }

    public static void u7AVZt5(int i) {
        if (2 > i || i >= 37) {
            StringBuilder VqSO4Lt2 = lwH0w.VqSO4Lt(i, "radix ", " was not in valid range ");
            VqSO4Lt2.append(new yLL1s(2, 36, 1));
            throw new IllegalArgumentException(VqSO4Lt2.toString());
        }
    }

    public static oc864eBag udFZ2CUi(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n) {
        guo9vfan.getClass();
        oeH2scV0n.getClass();
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        if (bNCXrIt == null) {
            Analytics_hLre3N.wZgCypW("Not a text model");
            return null;
        }
        Tk7Rnue tk7Rnue = Tk7Rnue.f6rOkeW;
        GJCoMO1Io f6rOkeW2 = Tk7Rnue.f6rOkeW(bNCXrIt);
        ODAl9zR2E oDAl9zR2E = ODAl9zR2E.ADIKda;
        if (f6rOkeW2 == null) {
            throw new ryLm9ErVE(oDAl9zR2E, null, new VF0DVqz("text_without_ink", null, null), 2);
        }
        List list = Model3D_kWqxv.f6rOkeW;
        oc864eBag UgSSdblux2 = Model3D_kWqxv.UgSSdblux(bNCXrIt, f6rOkeW2, oeH2scV0n);
        if (UgSSdblux2 != null) {
            return UgSSdblux2;
        }
        throw new ryLm9ErVE(oDAl9zR2E, null, new VF0DVqz("text_without_ink", null, null), 2);
    }

    public static final void ul9uLJUM(final NCJVZmqK nCJVZmqK, final dLG4I dlg4i, final V7NJtcpjE v7NJtcpjE, final long j, final dLG4I dlg4i2, final boolean Ads_z, final dLG4I dlg4i3, final boolean z2, final float f, final OeH2scV0n oeH2scV0n, final boolean z3, final boolean Ads_z4, final dLG4I dlg4i4, final OeH2scV0n oeH2scV0n2, final long j2, final boolean z5, final dLG4I dlg4i5, final QUxeB8i qUxeB8i, final dLG4I dlg4i6, final boolean z6, final OeH2scV0n oeH2scV0n3, final boolean z7, final boolean z8, final OeH2scV0n oeH2scV0n4, final OeH2scV0n oeH2scV0n5, final OeH2scV0n oeH2scV0n6, final boolean z9, final OeH2scV0n oeH2scV0n7, final String str, final boolean z10, final OeH2scV0n oeH2scV0n8, final OeH2scV0n oeH2scV0n9, final boolean z11, final String str2, final OeH2scV0n oeH2scV0n10, final String str3, final OeH2scV0n oeH2scV0n11, final OeH2scV0n oeH2scV0n12, final OeH2scV0n oeH2scV0n13, final List list, final OeH2scV0n oeH2scV0n14, final OeH2scV0n oeH2scV0n15, final List list2, final dLG4I dlg4i7, final dLG4I dlg4i8, final dLG4I dlg4i9, final OeH2scV0n oeH2scV0n16, final OeH2scV0n oeH2scV0n17, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        xxxBs8 xxxbs83;
        nCJVZmqK.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        dlg4i5.getClass();
        a9wpCYS.tGbU5au(-50711263);
        int i2 = i | (a9wpCYS.HFMOOd6dn(nCJVZmqK) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192) | (a9wpCYS.pCMOplmOO(Ads_z) ? 131072 : 65536) | (a9wpCYS.ADIKda(dlg4i3) ? 1048576 : 524288) | (a9wpCYS.pCMOplmOO(z2) ? 8388608 : 4194304) | (a9wpCYS.ul9uLJUM(f) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(oeH2scV0n) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i2 & 1, ((i2 & 306783379) == 306783378 && (((((a9wpCYS.l844Z(qUxeB8i == null ? -1 : qUxeB8i.ordinal()) ? 8388608 : 4194304) | (((((((a9wpCYS.pCMOplmOO(z3) ? (char) 4 : (char) 2) | (a9wpCYS.pCMOplmOO(Ads_z4) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(dlg4i4) ? 256 : 128)) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 2048 : 1024)) | (a9wpCYS.UgSSdblux(j2) ? 16384 : 8192)) | (a9wpCYS.pCMOplmOO(z5) ? 131072 : 65536)) | (a9wpCYS.ADIKda(dlg4i5) ? 1048576 : 524288))) | (a9wpCYS.ADIKda(dlg4i6) ? 67108864 : 33554432)) | (a9wpCYS.pCMOplmOO(z6) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((((a9wpCYS.ADIKda(oeH2scV0n3) ? (char) 4 : (char) 2) | (a9wpCYS.pCMOplmOO(z7) ? ' ' : (char) 16)) | (a9wpCYS.pCMOplmOO(z8) ? 256 : 128)) | (a9wpCYS.ADIKda(oeH2scV0n4) ? 2048 : 1024)) | (a9wpCYS.ADIKda(oeH2scV0n5) ? 16384 : 8192)) | (a9wpCYS.ADIKda(oeH2scV0n6) ? 131072 : 65536)) | (a9wpCYS.pCMOplmOO(z9) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(oeH2scV0n7) ? 8388608 : 4194304)) | (a9wpCYS.HFMOOd6dn(str) ? 67108864 : 33554432)) | (a9wpCYS.pCMOplmOO(z10) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((24576 | (a9wpCYS.ADIKda(oeH2scV0n8) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(oeH2scV0n9) ? 32 : 16)) | (a9wpCYS.pCMOplmOO(z11) ? 256 : 128)) | (a9wpCYS.HFMOOd6dn(str2) ? 2048 : 1024)) | (a9wpCYS.HFMOOd6dn(str3) ? 131072 : 65536)) | (a9wpCYS.ADIKda(oeH2scV0n12) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(oeH2scV0n13) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(list) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && ((((((((0 | (a9wpCYS.ADIKda(oeH2scV0n14) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(oeH2scV0n15) ? 32 : 16)) | (a9wpCYS.ADIKda(list2) ? (char) 256 : (char) 128)) | (a9wpCYS.ADIKda(dlg4i7) ? 2048 : 1024)) | (a9wpCYS.ADIKda(dlg4i8) ? 16384 : 8192)) | (a9wpCYS.ADIKda(dlg4i9) ? (char) 0 : (char) 0)) | 100663296) & 38347923) == 38347922) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                xxxbs83 = Ag92vGOx1.f6rOkeW;
            } else {
                a9wpCYS.VIhQS3();
                xxxbs83 = xxxbs8;
            }
            a9wpCYS.qLct9R1Ik();
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            final xxxBs8 xxxbs84 = xxxbs83;
            EffectDef_gFtJR2g0.ezDzCv6(Jw7CVvN.f6rOkeW.f6rOkeW(null), ABtCvv(385898593, new HZG6iE9() { // from class: uaIRCx
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                    int intValue = ((Integer) obj2).intValue();
                    int i3 = 2;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(xxxBs8.this, 1.0f), 48.0f), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z);
                        long j3 = XcKdE5p6S.rGxYDgGQl;
                        whjgU2.getClass();
                        xxxBs8 f6rOkeW2 = androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(whjgU2, new APYNkonMU(j3, i3));
                        f6rOkeW2.getClass();
                        xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(f6rOkeW2, new APYNkonMU(j3, 3)), 4.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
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
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                        dLG4I dlg4i10 = dlg4i9;
                        OeH2scV0n oeH2scV0n18 = oeH2scV0n16;
                        OeH2scV0n oeH2scV0n19 = oeH2scV0n17;
                        NCJVZmqK nCJVZmqK2 = nCJVZmqK;
                        dLG4I dlg4i11 = dlg4i;
                        V7NJtcpjE v7NJtcpjE2 = v7NJtcpjE;
                        final clnTCv2M clntcv2m2 = clntcv2m;
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(-1076375176, new PoseTrack_UUMcju(dlg4i10, oeH2scV0n18, oeH2scV0n19, nCJVZmqK2, dlg4i11, v7NJtcpjE2, clntcv2m2), a9wpCYS2), a9wpCYS2, 54);
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(-1933019679, new PoseTrack_VBxM8JI(qUxeB8i, 4, dlg4i6), a9wpCYS2), a9wpCYS2, 54);
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(1020369984, new PoseTrack_UwWpSw(oeH2scV0n3, clntcv2m2, z6), a9wpCYS2), a9wpCYS2, 54);
                        List list3 = list2;
                        OeH2scV0n oeH2scV0n20 = oeH2scV0n14;
                        dLG4I dlg4i12 = dlg4i7;
                        dLG4I dlg4i13 = dlg4i8;
                        EffectDef_ts0.LyrUgTu(true, list3, oeH2scV0n20, dlg4i12, dlg4i13, a9wpCYS2, 54);
                        final boolean z12 = z3;
                        final boolean z13 = Ads_z4;
                        final boolean z14 = Ads_z;
                        final boolean z15 = z2;
                        final float f2 = f;
                        final dLG4I dlg4i14 = dlg4i3;
                        final OeH2scV0n oeH2scV0n21 = oeH2scV0n;
                        final OeH2scV0n oeH2scV0n22 = oeH2scV0n2;
                        final dLG4I dlg4i15 = dlg4i4;
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(-321207649, new GDlMcAC() { // from class: PjEOc6qo
                            @Override // defpackage.GDlMcAC
                            public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                                float f3;
                                y4vMVZG y4vmvzg;
                                float f4;
                                bcOBOeMNL bcoboemnl;
                                y4vMVZG y4vmvzg2;
                                boolean z16;
                                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                ((ZVGjb) obj3).getClass();
                                if (a9wpCYS3.EdgpIq(intValue2 & 1, (intValue2 & 17) != 16)) {
                                    FillElement fillElement = K1RHrz.ezDzCv6;
                                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                    SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, fillElement);
                                    msyZfDThs.whjgU.getClass();
                                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                                    a9wpCYS3.WfEYtijf();
                                    if (a9wpCYS3.w1oFEcp8) {
                                        a9wpCYS3.ETXmI(kJ6awnFR52);
                                    } else {
                                        a9wpCYS3.tbvUv();
                                    }
                                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, ul9uLJUM2);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg3);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi4);
                                    }
                                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH2);
                                    Object NypfFTf = a9wpCYS3.NypfFTf();
                                    Object obj6 = FIgRr.f6rOkeW;
                                    if (NypfFTf == obj6) {
                                        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        a9wpCYS3.IlzY9q(NypfFTf);
                                    }
                                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
                                    boolean z17 = z12;
                                    boolean z18 = z14;
                                    boolean z19 = z17 ? z13 : z18;
                                    boolean z20 = z15;
                                    float f5 = f2;
                                    boolean z21 = z20 && f5 >= TimelineKeyframeEngine.ezDzCv6;
                                    y4vMVZG y4vmvzg3 = y4vMVZG.ADIKda;
                                    y4vMVZG y4vmvzg4 = y4vMVZG.AAWjF6fH;
                                    y4vMVZG y4vmvzg5 = y4vMVZG.QVd7WzeM;
                                    if (z17) {
                                        f3 = f5;
                                        y4vmvzg = y4vmvzg5;
                                    } else if (z20) {
                                        f3 = f5;
                                        y4vmvzg = y4vmvzg4;
                                    } else {
                                        f3 = f5;
                                        y4vmvzg = y4vmvzg3;
                                    }
                                    bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i14, a9wpCYS3);
                                    bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n21, a9wpCYS3);
                                    y4vMVZG y4vmvzg6 = y4vmvzg;
                                    bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n22, a9wpCYS3);
                                    xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(fillElement, ((Boolean) bcoboemnl2.getValue()).booleanValue() ? XcKdE5p6S.K9OlLG : FLGa5.ETXmI, kw71SC.f6rOkeW);
                                    Boolean valueOf = Boolean.valueOf(z18);
                                    boolean l844Z2 = a9wpCYS3.l844Z(y4vmvzg6.ordinal()) | a9wpCYS3.HFMOOd6dn(nxY6Wnl3) | a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.HFMOOd6dn(nxY6Wnl) | a9wpCYS3.pCMOplmOO(z18);
                                    Object NypfFTf2 = a9wpCYS3.NypfFTf();
                                    if (l844Z2 || NypfFTf2 == obj6) {
                                        f4 = f3;
                                        bcoboemnl = bcoboemnl2;
                                        y4vmvzg2 = y4vmvzg6;
                                        PoseTrack_VwvXl vwvXl = new PoseTrack_VwvXl(bcoboemnl, y4vmvzg2, z18, nxY6Wnl3, nxY6Wnl2, nxY6Wnl);
                                        a9wpCYS3.IlzY9q(vwvXl);
                                        NypfFTf2 = vwvXl;
                                    } else {
                                        f4 = f3;
                                        bcoboemnl = bcoboemnl2;
                                        y4vmvzg2 = y4vmvzg6;
                                    }
                                    xxxBs8 whjgU4 = PoseTrack_xSvDYbMr.whjgU(whjgU3, valueOf, y4vmvzg2, (PointerInputEventHandler) NypfFTf2);
                                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                                    int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                    SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
                                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, whjgU4);
                                    a9wpCYS3.WfEYtijf();
                                    if (a9wpCYS3.w1oFEcp8) {
                                        a9wpCYS3.ETXmI(kJ6awnFR52);
                                    } else {
                                        a9wpCYS3.tbvUv();
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, ul9uLJUM3);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg4);
                                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi4);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH3);
                                    clnTCv2M clntcv2m3 = clntcv2m2;
                                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                                    if (z21) {
                                        a9wpCYS3.rinpGNjq6(1816834410);
                                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f4, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                        xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx1, 28.0f);
                                        boolean ul9uLJUM4 = a9wpCYS3.ul9uLJUM(j8bBm6Bc);
                                        Object NypfFTf3 = a9wpCYS3.NypfFTf();
                                        if (ul9uLJUM4 || NypfFTf3 == obj6) {
                                            NypfFTf3 = new HlQXtZ6tK(j8bBm6Bc, 5);
                                            a9wpCYS3.IlzY9q(NypfFTf3);
                                        }
                                        EffectDef_wUzRf.f6rOkeW(wZgCypW2, (dLG4I) NypfFTf3, a9wpCYS3, 6);
                                        a9wpCYS3.VqSO4Lt(false);
                                    } else {
                                        a9wpCYS3.rinpGNjq6(1818256721);
                                        PoseTrack_kDhNd.f6rOkeW(z19 ? (PKZt48) dqGlHv.ETXmI.getValue() : y4vmvzg2 == y4vmvzg5 ? (PKZt48) dqGlHv.yzolvGg.getValue() : y4vmvzg2 == y4vmvzg4 ? (PKZt48) dqGlHv.LyrUgTu.getValue() : (PKZt48) dqGlHv.QVd7WzeM.getValue(), z19 ? clntcv2m3.AyRzAj() : clntcv2m3.z5X76(), K1RHrz.wZgCypW(ag92vGOx1, 28.0f), y4vmvzg2 != y4vmvzg3 ? XcKdE5p6S.LjzdkTaiR : FLGa5.l844Z, a9wpCYS3, 384, 0);
                                        a9wpCYS3 = a9wpCYS3;
                                        a9wpCYS3.VqSO4Lt(false);
                                    }
                                    a9wpCYS3.VqSO4Lt(true);
                                    if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                                        a9wpCYS3.rinpGNjq6(1111396988);
                                        String z5X76 = clntcv2m3.z5X76();
                                        boolean l844Z3 = a9wpCYS3.l844Z(y4vmvzg2.ordinal());
                                        dLG4I dlg4i16 = dlg4i15;
                                        boolean HFMOOd6dn2 = l844Z3 | a9wpCYS3.HFMOOd6dn(dlg4i16);
                                        Object NypfFTf4 = a9wpCYS3.NypfFTf();
                                        int i4 = 24;
                                        if (HFMOOd6dn2 || NypfFTf4 == obj6) {
                                            NypfFTf4 = new f1nT5(i4, y4vmvzg2, dlg4i16, bcoboemnl);
                                            a9wpCYS3.IlzY9q(NypfFTf4);
                                        }
                                        dLG4I dlg4i17 = (dLG4I) NypfFTf4;
                                        Object NypfFTf5 = a9wpCYS3.NypfFTf();
                                        if (NypfFTf5 == obj6) {
                                            NypfFTf5 = new VOBpJf(bcoboemnl, i4);
                                            a9wpCYS3.IlzY9q(NypfFTf5);
                                        }
                                        EffectDef_ahYTF0COw.rGxYDgGQl(z5X76, y4vmvzg2, dlg4i17, (OeH2scV0n) NypfFTf5, a9wpCYS3, 3072);
                                        z16 = false;
                                    } else {
                                        z16 = false;
                                        a9wpCYS3.rinpGNjq6(1092154761);
                                    }
                                    a9wpCYS3.VqSO4Lt(z16);
                                    a9wpCYS3.VqSO4Lt(true);
                                } else {
                                    a9wpCYS3.VIhQS3();
                                }
                                return RHta768t.f6rOkeW;
                            }
                        }, a9wpCYS2), a9wpCYS2, 54);
                        EffectDef_ts0.LyrUgTu(false, list3, oeH2scV0n15, dlg4i12, dlg4i13, a9wpCYS2, 54);
                        final String str4 = str;
                        final OeH2scV0n oeH2scV0n23 = oeH2scV0n6;
                        final boolean z16 = z9;
                        final OeH2scV0n oeH2scV0n24 = oeH2scV0n7;
                        final OeH2scV0n oeH2scV0n25 = oeH2scV0n13;
                        final boolean z17 = z5;
                        final dLG4I dlg4i16 = dlg4i5;
                        final boolean z18 = z10;
                        final OeH2scV0n oeH2scV0n26 = oeH2scV0n8;
                        final boolean z19 = z11;
                        final OeH2scV0n oeH2scV0n27 = oeH2scV0n9;
                        final String str5 = str2;
                        final OeH2scV0n oeH2scV0n28 = oeH2scV0n10;
                        final OeH2scV0n oeH2scV0n29 = oeH2scV0n12;
                        final String str6 = str3;
                        final OeH2scV0n oeH2scV0n30 = oeH2scV0n11;
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(-1662785282, new GDlMcAC() { // from class: fJ3zi8bQ
                            @Override // defpackage.GDlMcAC
                            public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                ((ZVGjb) obj3).getClass();
                                if (a9wpCYS3.EdgpIq(intValue2 & 1, (intValue2 & 17) != 16)) {
                                    Object NypfFTf = a9wpCYS3.NypfFTf();
                                    ss1 ss1Var = FIgRr.f6rOkeW;
                                    if (NypfFTf == ss1Var) {
                                        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        a9wpCYS3.IlzY9q(NypfFTf);
                                    }
                                    final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
                                    FillElement fillElement = K1RHrz.ezDzCv6;
                                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                                    int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                                    SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, fillElement);
                                    msyZfDThs.whjgU.getClass();
                                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                                    a9wpCYS3.WfEYtijf();
                                    if (a9wpCYS3.w1oFEcp8) {
                                        a9wpCYS3.ETXmI(kJ6awnFR52);
                                    } else {
                                        a9wpCYS3.tbvUv();
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg3);
                                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi2);
                                    }
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH2);
                                    Object NypfFTf2 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf2 == ss1Var) {
                                        NypfFTf2 = new VOBpJf(bcoboemnl, 22);
                                        a9wpCYS3.IlzY9q(NypfFTf2);
                                    }
                                    final clnTCv2M clntcv2m3 = clnTCv2M.this;
                                    EffectDef_ts0.ADIKda((OeH2scV0n) NypfFTf2, fillElement, false, null, null, EffectDef_ahYTF0COw.ABtCvv(836650458, new PoseTrack_Gn777sNFu(15, clntcv2m3), a9wpCYS3), a9wpCYS3, 1572918, 60);
                                    boolean pCMOplmOO2 = a9wpCYS3.pCMOplmOO(((Boolean) bcoboemnl.getValue()).booleanValue());
                                    Object NypfFTf3 = a9wpCYS3.NypfFTf();
                                    if (pCMOplmOO2 || NypfFTf3 == ss1Var) {
                                        NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                                        a9wpCYS3.IlzY9q(NypfFTf3);
                                    }
                                    final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
                                    boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
                                    Object NypfFTf4 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf4 == ss1Var) {
                                        NypfFTf4 = new VOBpJf(bcoboemnl, 25);
                                        a9wpCYS3.IlzY9q(NypfFTf4);
                                    }
                                    xxxBs8 rj2oTU = K1RHrz.rj2oTU(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(androidx.compose.ui.layout.MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, new Graphics_Gae5Nh5(18)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 296.0f);
                                    final String str7 = str4;
                                    final OeH2scV0n oeH2scV0n31 = oeH2scV0n23;
                                    final boolean z20 = z16;
                                    final OeH2scV0n oeH2scV0n32 = oeH2scV0n24;
                                    final OeH2scV0n oeH2scV0n33 = oeH2scV0n25;
                                    final boolean z21 = z17;
                                    final dLG4I dlg4i17 = dlg4i16;
                                    final boolean z22 = z18;
                                    final OeH2scV0n oeH2scV0n34 = oeH2scV0n26;
                                    final boolean z23 = z19;
                                    final OeH2scV0n oeH2scV0n35 = oeH2scV0n27;
                                    final String str8 = str5;
                                    final OeH2scV0n oeH2scV0n36 = oeH2scV0n28;
                                    final OeH2scV0n oeH2scV0n37 = oeH2scV0n29;
                                    final String str9 = str6;
                                    final OeH2scV0n oeH2scV0n38 = oeH2scV0n30;
                                    bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf4, rj2oTU, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(1749586867, new GDlMcAC() { // from class: CAw0TW
                                        /* JADX WARN: Removed duplicated region for block: B:51:0x04ab  */
                                        /* JADX WARN: Removed duplicated region for block: B:54:0x04b8  */
                                        /* JADX WARN: Removed duplicated region for block: B:66:0x05f4  */
                                        /* JADX WARN: Removed duplicated region for block: B:76:0x05fa  */
                                        /* JADX WARN: Removed duplicated region for block: B:78:0x04e8  */
                                        /* JADX WARN: Removed duplicated region for block: B:80:0x04bb  */
                                        /* JADX WARN: Removed duplicated region for block: B:81:0x04b1  */
                                        /* JADX WARN: Removed duplicated region for block: B:82:0x03ef  */
                                        @Override // defpackage.GDlMcAC
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object whjgU(Object obj6, Object obj7, Object obj8) {
                                            final bcOBOeMNL bcoboemnl3;
                                            final boolean z24;
                                            clnTCv2M clntcv2m4;
                                            final boolean z25;
                                            final boolean z26;
                                            clnTCv2M clntcv2m5;
                                            final bcOBOeMNL bcoboemnl4;
                                            float f3;
                                            Ag92vGOx1 ag92vGOx1;
                                            ss1 ss1Var2;
                                            tkGRjv tkgrjv;
                                            bcOBOeMNL bcoboemnl5;
                                            float f4;
                                            float f5;
                                            ss1 ss1Var3;
                                            bcOBOeMNL bcoboemnl6;
                                            PKZt48 pKZt48;
                                            boolean HFMOOd6dn2;
                                            Object NypfFTf5;
                                            PKZt48 pKZt482;
                                            boolean HFMOOd6dn3;
                                            Object NypfFTf6;
                                            boolean HFMOOd6dn4;
                                            Object NypfFTf7;
                                            tkGRjv tkgrjv2 = EffectDef_vg0.l844Z;
                                            PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj7;
                                            int intValue3 = ((Integer) obj8).intValue();
                                            ((PoseTrack_jmuqr) obj6).getClass();
                                            if (a9wpCYS4.EdgpIq(intValue3 & 1, (intValue3 & 17) != 16)) {
                                                long j4 = XcKdE5p6S.vnhhF08tq;
                                                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                                                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                                                AudioDecodeAAC_Merged.pCMOplmOO(str7, MediaCodec_X5PRUel.VqSO4Lt(ag92vGOx12, 12.0f, 10.0f, 12.0f, 2.0f), j4, kYyJL6z, null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS4, 3456, 1008);
                                                PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                                                xxxBs8 K9OlLG3 = MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 4.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                                                pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
                                                Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
                                                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS5, 0);
                                                int hashCode3 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                                                SLvc5Mh yzolvGg4 = a9wpCYS5.yzolvGg();
                                                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, K9OlLG3);
                                                msyZfDThs.whjgU.getClass();
                                                KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                                                a9wpCYS5.WfEYtijf();
                                                if (a9wpCYS5.w1oFEcp8) {
                                                    a9wpCYS5.ETXmI(kJ6awnFR53);
                                                } else {
                                                    a9wpCYS5.tbvUv();
                                                }
                                                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
                                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, f6rOkeW4);
                                                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
                                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, yzolvGg4);
                                                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                                                if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode3))) {
                                                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, b4nhmkOZi5);
                                                }
                                                PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
                                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi6, hnbcH3);
                                                PKZt48 pKZt483 = (PKZt48) BAkae7gX.f6rOkeW.getValue();
                                                final clnTCv2M clntcv2m6 = clntcv2m3;
                                                String lzpv3 = clntcv2m6.lzpv3();
                                                boolean z27 = z22;
                                                boolean pCMOplmOO3 = a9wpCYS5.pCMOplmOO(z27);
                                                final OeH2scV0n oeH2scV0n39 = oeH2scV0n34;
                                                boolean HFMOOd6dn5 = pCMOplmOO3 | a9wpCYS5.HFMOOd6dn(oeH2scV0n39);
                                                final bcOBOeMNL bcoboemnl7 = bcoboemnl2;
                                                boolean HFMOOd6dn6 = HFMOOd6dn5 | a9wpCYS5.HFMOOd6dn(bcoboemnl7) | a9wpCYS5.ADIKda(clntcv2m6);
                                                Object NypfFTf8 = a9wpCYS5.NypfFTf();
                                                bcOBOeMNL bcoboemnl8 = bcoboemnl;
                                                ss1 ss1Var4 = FIgRr.f6rOkeW;
                                                if (HFMOOd6dn6 || NypfFTf8 == ss1Var4) {
                                                    final int i4 = 0;
                                                    bcoboemnl3 = bcoboemnl8;
                                                    z24 = z27;
                                                    NypfFTf8 = new OeH2scV0n() { // from class: kjMDN
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i5 = i4;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                                                            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
                                                            clnTCv2M clntcv2m7 = clntcv2m6;
                                                            OeH2scV0n oeH2scV0n40 = oeH2scV0n39;
                                                            boolean z28 = z24;
                                                            switch (i5) {
                                                                case 0:
                                                                    if (!z28) {
                                                                        bcoboemnl9.setValue(clntcv2m7.XbBVEvlz());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n40.f6rOkeW();
                                                                        break;
                                                                    }
                                                                case 1:
                                                                    if (!z28) {
                                                                        bcoboemnl9.setValue(clntcv2m7.oi1me3gJ());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n40.f6rOkeW();
                                                                        break;
                                                                    }
                                                                default:
                                                                    if (!z28) {
                                                                        bcoboemnl9.setValue(clntcv2m7.xzdBJO2());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n40.f6rOkeW();
                                                                        break;
                                                                    }
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    clntcv2m4 = clntcv2m6;
                                                    a9wpCYS5.IlzY9q(NypfFTf8);
                                                } else {
                                                    bcoboemnl3 = bcoboemnl8;
                                                    z24 = z27;
                                                    clntcv2m4 = clntcv2m6;
                                                }
                                                boolean z28 = z24;
                                                EffectDef_ahYTF0COw.f6rOkeW(6, a9wpCYS5, (OeH2scV0n) NypfFTf8, pKZt483, lzpv3, z28);
                                                PKZt48 pKZt484 = (PKZt48) BAkae7gX.whjgU.getValue();
                                                String FCVyy1xiG = clntcv2m4.FCVyy1xiG();
                                                boolean z29 = z23;
                                                boolean pCMOplmOO4 = a9wpCYS5.pCMOplmOO(z29);
                                                final OeH2scV0n oeH2scV0n40 = oeH2scV0n35;
                                                boolean HFMOOd6dn7 = pCMOplmOO4 | a9wpCYS5.HFMOOd6dn(oeH2scV0n40) | a9wpCYS5.HFMOOd6dn(bcoboemnl7) | a9wpCYS5.ADIKda(clntcv2m4);
                                                Object NypfFTf9 = a9wpCYS5.NypfFTf();
                                                if (HFMOOd6dn7 || NypfFTf9 == ss1Var4) {
                                                    final int i5 = 1;
                                                    z25 = z29;
                                                    final clnTCv2M clntcv2m7 = clntcv2m4;
                                                    NypfFTf9 = new OeH2scV0n() { // from class: kjMDN
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int UI_i52 = i5;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                                                            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
                                                            clnTCv2M clntcv2m72 = clntcv2m7;
                                                            OeH2scV0n oeH2scV0n402 = oeH2scV0n40;
                                                            boolean z282 = z25;
                                                            switch (UI_i52) {
                                                                case 0:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.XbBVEvlz());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                                case 1:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.oi1me3gJ());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                                default:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.xzdBJO2());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS5.IlzY9q(NypfFTf9);
                                                } else {
                                                    z25 = z29;
                                                }
                                                EffectDef_ahYTF0COw.f6rOkeW(6, a9wpCYS5, (OeH2scV0n) NypfFTf9, pKZt484, FCVyy1xiG, z25);
                                                PKZt48 pKZt485 = (PKZt48) BAkae7gX.ezDzCv6.getValue();
                                                String ICM9sxe = clntcv2m4.ICM9sxe();
                                                final String str10 = str8;
                                                boolean z30 = str10 == null;
                                                boolean HFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(str10);
                                                final OeH2scV0n oeH2scV0n41 = oeH2scV0n36;
                                                boolean HFMOOd6dn9 = HFMOOd6dn8 | a9wpCYS5.HFMOOd6dn(oeH2scV0n41) | a9wpCYS5.HFMOOd6dn(bcoboemnl7);
                                                Object NypfFTf10 = a9wpCYS5.NypfFTf();
                                                if (HFMOOd6dn9 || NypfFTf10 == ss1Var4) {
                                                    final int i6 = 0;
                                                    NypfFTf10 = new OeH2scV0n() { // from class: Qnkpj1ZIF
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i7 = i6;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                                                            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
                                                            OeH2scV0n oeH2scV0n42 = oeH2scV0n41;
                                                            String str11 = str10;
                                                            switch (i7) {
                                                                case 0:
                                                                    if (str11 != null) {
                                                                        bcoboemnl9.setValue(str11);
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n42.f6rOkeW();
                                                                        break;
                                                                    }
                                                                default:
                                                                    if (str11 != null) {
                                                                        bcoboemnl9.setValue(str11);
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n42.f6rOkeW();
                                                                        break;
                                                                    }
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS5.IlzY9q(NypfFTf10);
                                                }
                                                EffectDef_ahYTF0COw.f6rOkeW(6, a9wpCYS5, (OeH2scV0n) NypfFTf10, pKZt485, ICM9sxe, z30);
                                                PKZt48 pKZt486 = (PKZt48) BAkae7gX.ul9uLJUM.getValue();
                                                String XIhlB = clntcv2m4.XIhlB();
                                                boolean pCMOplmOO5 = a9wpCYS5.pCMOplmOO(z28);
                                                final OeH2scV0n oeH2scV0n42 = oeH2scV0n37;
                                                boolean HFMOOd6dn10 = pCMOplmOO5 | a9wpCYS5.HFMOOd6dn(oeH2scV0n42) | a9wpCYS5.HFMOOd6dn(bcoboemnl7) | a9wpCYS5.ADIKda(clntcv2m4);
                                                Object NypfFTf11 = a9wpCYS5.NypfFTf();
                                                if (HFMOOd6dn10 || NypfFTf11 == ss1Var4) {
                                                    final int i7 = 2;
                                                    z26 = z28;
                                                    final clnTCv2M clntcv2m8 = clntcv2m4;
                                                    NypfFTf11 = new OeH2scV0n() { // from class: kjMDN
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int UI_i52 = i7;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                                                            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
                                                            clnTCv2M clntcv2m72 = clntcv2m8;
                                                            OeH2scV0n oeH2scV0n402 = oeH2scV0n42;
                                                            boolean z282 = z26;
                                                            switch (UI_i52) {
                                                                case 0:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.XbBVEvlz());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                                case 1:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.oi1me3gJ());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                                default:
                                                                    if (!z282) {
                                                                        bcoboemnl9.setValue(clntcv2m72.xzdBJO2());
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n402.f6rOkeW();
                                                                        break;
                                                                    }
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    clntcv2m5 = clntcv2m8;
                                                    a9wpCYS5.IlzY9q(NypfFTf11);
                                                } else {
                                                    z26 = z28;
                                                    clntcv2m5 = clntcv2m4;
                                                }
                                                EffectDef_ahYTF0COw.f6rOkeW(6, a9wpCYS5, (OeH2scV0n) NypfFTf11, pKZt486, XIhlB, z26);
                                                PKZt48 pKZt487 = (PKZt48) BVaRCUJi.f6rOkeW.getValue();
                                                String DLvq4 = clntcv2m5.DLvq4();
                                                final String str11 = str9;
                                                boolean z31 = str11 == null;
                                                boolean HFMOOd6dn11 = a9wpCYS5.HFMOOd6dn(str11);
                                                final OeH2scV0n oeH2scV0n43 = oeH2scV0n38;
                                                boolean HFMOOd6dn12 = HFMOOd6dn11 | a9wpCYS5.HFMOOd6dn(oeH2scV0n43) | a9wpCYS5.HFMOOd6dn(bcoboemnl7);
                                                clnTCv2M clntcv2m9 = clntcv2m5;
                                                Object NypfFTf12 = a9wpCYS5.NypfFTf();
                                                if (HFMOOd6dn12 || NypfFTf12 == ss1Var4) {
                                                    final int Ads_i8 = 1;
                                                    bcoboemnl4 = bcoboemnl7;
                                                    NypfFTf12 = new OeH2scV0n() { // from class: Qnkpj1ZIF
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i72 = Ads_i8;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            bcOBOeMNL bcoboemnl9 = bcoboemnl4;
                                                            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
                                                            OeH2scV0n oeH2scV0n422 = oeH2scV0n43;
                                                            String str112 = str11;
                                                            switch (i72) {
                                                                case 0:
                                                                    if (str112 != null) {
                                                                        bcoboemnl9.setValue(str112);
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n422.f6rOkeW();
                                                                        break;
                                                                    }
                                                                default:
                                                                    if (str112 != null) {
                                                                        bcoboemnl9.setValue(str112);
                                                                        break;
                                                                    } else {
                                                                        bcoboemnl10.setValue(Boolean.FALSE);
                                                                        oeH2scV0n422.f6rOkeW();
                                                                        break;
                                                                    }
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS5.IlzY9q(NypfFTf12);
                                                } else {
                                                    bcoboemnl4 = bcoboemnl7;
                                                }
                                                EffectDef_ahYTF0COw.f6rOkeW(6, a9wpCYS5, (OeH2scV0n) NypfFTf12, pKZt487, DLvq4, z31);
                                                a9wpCYS5.VqSO4Lt(true);
                                                String str12 = (String) bcoboemnl4.getValue();
                                                if (str12 == null) {
                                                    a9wpCYS5.rinpGNjq6(-1778385987);
                                                    a9wpCYS5.VqSO4Lt(false);
                                                    ag92vGOx1 = ag92vGOx12;
                                                    ss1Var2 = ss1Var4;
                                                    bcoboemnl5 = bcoboemnl3;
                                                    tkgrjv = tkgrjv2;
                                                    f4 = 1.0f;
                                                    f5 = 4.0f;
                                                    f3 = 2.0f;
                                                } else {
                                                    a9wpCYS5.rinpGNjq6(-1778385986);
                                                    xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(MediaCodec_X5PRUel.VqSO4Lt(ag92vGOx12, 8.0f, 2.0f, 8.0f, 6.0f), 1.0f), kw71SC.whjgU(6.0f)), XcKdE5p6S.VqSO4Lt, tkgrjv2), 10.0f, 8.0f);
                                                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS5, 6);
                                                    int hashCode4 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                                                    SLvc5Mh yzolvGg5 = a9wpCYS5.yzolvGg();
                                                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, wZgCypW2);
                                                    a9wpCYS5.WfEYtijf();
                                                    if (a9wpCYS5.w1oFEcp8) {
                                                        a9wpCYS5.ETXmI(kJ6awnFR53);
                                                    } else {
                                                        a9wpCYS5.tbvUv();
                                                    }
                                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, f6rOkeW5);
                                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, yzolvGg5);
                                                    if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode4))) {
                                                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, b4nhmkOZi5);
                                                    }
                                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi6, hnbcH4);
                                                    PKZt48 wDcZsq = AudioDecodeAAC_Merged.wDcZsq();
                                                    long j5 = XcKdE5p6S.jFnKp;
                                                    f3 = 2.0f;
                                                    PoseTrack_kDhNd.f6rOkeW(wDcZsq, null, K1RHrz.wZgCypW(ag92vGOx12, 14.0f), j5, a9wpCYS5, 3504, 0);
                                                    ag92vGOx1 = ag92vGOx12;
                                                    ss1Var2 = ss1Var4;
                                                    tkgrjv = tkgrjv2;
                                                    bcoboemnl5 = bcoboemnl3;
                                                    f4 = 1.0f;
                                                    f5 = 4.0f;
                                                    PoseTrack_SOH0xex.whjgU(str12, null, j5, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS5, 24960, 48, 260074);
                                                    a9wpCYS5 = a9wpCYS5;
                                                    a9wpCYS5.VqSO4Lt(true);
                                                    a9wpCYS5.VqSO4Lt(false);
                                                }
                                                wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, f3, TimelineKeyframeEngine.ezDzCv6, f5, 5), f4), f4), XcKdE5p6S.qLct9R1Ik, tkgrjv), a9wpCYS5, 6);
                                                PKZt48 AAWjF6fH2 = EffectDef_z3JbSK.AAWjF6fH();
                                                String ytQIq = clntcv2m9.ytQIq();
                                                OeH2scV0n oeH2scV0n44 = oeH2scV0n31;
                                                boolean HFMOOd6dn13 = a9wpCYS5.HFMOOd6dn(oeH2scV0n44);
                                                Object NypfFTf13 = a9wpCYS5.NypfFTf();
                                                if (HFMOOd6dn13) {
                                                    ss1Var3 = ss1Var2;
                                                } else {
                                                    ss1Var3 = ss1Var2;
                                                    if (NypfFTf13 != ss1Var3) {
                                                        bcoboemnl6 = bcoboemnl5;
                                                        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                                                        EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS6, (OeH2scV0n) NypfFTf13, AAWjF6fH2, ytQIq, false);
                                                        pKZt48 = EffectDef_IbZHUkiv.pCMOplmOO;
                                                        if (pKZt48 == null) {
                                                            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Checklist", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                                            int UI_i9 = eYdkT.f6rOkeW;
                                                            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                                                            oL8HshFc ol8hshfc = new oL8HshFc();
                                                            ol8hshfc.AAWjF6fH(22.0f, 7.0f);
                                                            ol8hshfc.HFMOOd6dn(-9.0f);
                                                            ol8hshfc.LyrUgTu(2.0f);
                                                            ol8hshfc.HFMOOd6dn(9.0f);
                                                            ol8hshfc.yzolvGg(7.0f);
                                                            ol8hshfc.ezDzCv6();
                                                            ol8hshfc.AAWjF6fH(22.0f, 15.0f);
                                                            ol8hshfc.HFMOOd6dn(-9.0f);
                                                            ol8hshfc.LyrUgTu(2.0f);
                                                            ol8hshfc.HFMOOd6dn(9.0f);
                                                            ol8hshfc.yzolvGg(15.0f);
                                                            ol8hshfc.ezDzCv6();
                                                            ol8hshfc.AAWjF6fH(5.54f, 11.0f);
                                                            ol8hshfc.pCMOplmOO(2.0f, 7.46f);
                                                            ol8hshfc.ADIKda(1.41f, -1.41f);
                                                            ol8hshfc.ADIKda(2.12f, 2.12f);
                                                            ol8hshfc.ADIKda(4.24f, -4.24f);
                                                            ol8hshfc.ADIKda(1.41f, 1.41f);
                                                            ol8hshfc.pCMOplmOO(5.54f, 11.0f);
                                                            ol8hshfc.ezDzCv6();
                                                            ol8hshfc.AAWjF6fH(5.54f, 19.0f);
                                                            ol8hshfc.pCMOplmOO(2.0f, 15.46f);
                                                            ol8hshfc.ADIKda(1.41f, -1.41f);
                                                            ol8hshfc.ADIKda(2.12f, 2.12f);
                                                            ol8hshfc.ADIKda(4.24f, -4.24f);
                                                            ol8hshfc.ADIKda(1.41f, 1.41f);
                                                            ol8hshfc.pCMOplmOO(5.54f, 19.0f);
                                                            ol8hshfc.ezDzCv6();
                                                            d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                                            pKZt48 = d5fsfvv1s.whjgU();
                                                            EffectDef_IbZHUkiv.pCMOplmOO = pKZt48;
                                                        }
                                                        PKZt48 pKZt488 = pKZt48;
                                                        boolean MediaCodec_z32 = z20;
                                                        String fD9iuXW = !MediaCodec_z32 ? clntcv2m9.fD9iuXW() : clntcv2m9.XjrT0j();
                                                        long j6 = !MediaCodec_z32 ? XcKdE5p6S.LjzdkTaiR : FLGa5.l844Z;
                                                        OeH2scV0n oeH2scV0n45 = oeH2scV0n32;
                                                        HFMOOd6dn2 = a9wpCYS6.HFMOOd6dn(oeH2scV0n45);
                                                        NypfFTf5 = a9wpCYS6.NypfFTf();
                                                        if (!HFMOOd6dn2 || NypfFTf5 == ss1Var3) {
                                                            NypfFTf5 = new CUr4r(15, oeH2scV0n45, bcoboemnl6);
                                                            a9wpCYS6.IlzY9q(NypfFTf5);
                                                        }
                                                        EffectDef_ahYTF0COw.wZgCypW(0, 8, j6, a9wpCYS6, (OeH2scV0n) NypfFTf5, pKZt488, fD9iuXW, false);
                                                        pKZt482 = ModelVideoImportPipeline.VqSO4Lt;
                                                        if (pKZt482 == null) {
                                                            d5fsFvv1S d5fsfvv1s2 = new d5fsFvv1S("Filled.CreateNewFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                                            int i10 = eYdkT.f6rOkeW;
                                                            T6lqm57d t6lqm57d2 = new T6lqm57d(FLGa5.whjgU);
                                                            oL8HshFc ol8hshfc2 = new oL8HshFc();
                                                            ol8hshfc2.AAWjF6fH(20.0f, 6.0f);
                                                            ol8hshfc2.HFMOOd6dn(-8.0f);
                                                            ol8hshfc2.ADIKda(-2.0f, -2.0f);
                                                            ol8hshfc2.pCMOplmOO(4.0f, 4.0f);
                                                            ol8hshfc2.l844Z(-1.11f, TimelineKeyframeEngine.ezDzCv6, -1.99f, 0.89f, -1.99f, 2.0f);
                                                            ol8hshfc2.pCMOplmOO(2.0f, 18.0f);
                                                            ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
                                                            ol8hshfc2.HFMOOd6dn(16.0f);
                                                            ol8hshfc2.l844Z(1.11f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.89f, 2.0f, -2.0f);
                                                            ol8hshfc2.pCMOplmOO(22.0f, 8.0f);
                                                            ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
                                                            ol8hshfc2.ezDzCv6();
                                                            ol8hshfc2.AAWjF6fH(19.0f, 14.0f);
                                                            ol8hshfc2.HFMOOd6dn(-3.0f);
                                                            ol8hshfc2.LyrUgTu(3.0f);
                                                            ol8hshfc2.HFMOOd6dn(-2.0f);
                                                            ol8hshfc2.LyrUgTu(-3.0f);
                                                            ol8hshfc2.HFMOOd6dn(-3.0f);
                                                            ol8hshfc2.LyrUgTu(-2.0f);
                                                            H6OWkXZ5h.efpUr(ol8hshfc2, 3.0f, 14.0f, 9.0f, 2.0f);
                                                            ol8hshfc2.LyrUgTu(3.0f);
                                                            ol8hshfc2.HFMOOd6dn(3.0f);
                                                            ol8hshfc2.LyrUgTu(2.0f);
                                                            ol8hshfc2.ezDzCv6();
                                                            d5fsFvv1S.f6rOkeW(d5fsfvv1s2, ol8hshfc2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                                            pKZt482 = d5fsfvv1s2.whjgU();
                                                            ModelVideoImportPipeline.VqSO4Lt = pKZt482;
                                                        }
                                                        PKZt48 pKZt489 = pKZt482;
                                                        String B9GrEyG = clntcv2m9.B9GrEyG();
                                                        OeH2scV0n oeH2scV0n46 = oeH2scV0n33;
                                                        HFMOOd6dn3 = a9wpCYS6.HFMOOd6dn(oeH2scV0n46);
                                                        NypfFTf6 = a9wpCYS6.NypfFTf();
                                                        if (!HFMOOd6dn3 || NypfFTf6 == ss1Var3) {
                                                            NypfFTf6 = new CUr4r(16, oeH2scV0n46, bcoboemnl6);
                                                            a9wpCYS6.IlzY9q(NypfFTf6);
                                                        }
                                                        EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS6, (OeH2scV0n) NypfFTf6, pKZt489, B9GrEyG, false);
                                                        PKZt48 LyrUgTu2 = EffectDef_sZJ9jWcP.LyrUgTu();
                                                        boolean z33 = z21;
                                                        String Bd21E = !z33 ? clntcv2m9.Bd21E() : clntcv2m9.mepfe();
                                                        dLG4I dlg4i18 = dlg4i17;
                                                        HFMOOd6dn4 = a9wpCYS6.HFMOOd6dn(dlg4i18) | a9wpCYS6.pCMOplmOO(z33);
                                                        NypfFTf7 = a9wpCYS6.NypfFTf();
                                                        if (!HFMOOd6dn4 || NypfFTf7 == ss1Var3) {
                                                            NypfFTf7 = new yPr1m(dlg4i18, z33, bcoboemnl6, 0);
                                                            a9wpCYS6.IlzY9q(NypfFTf7);
                                                        }
                                                        EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS6, (OeH2scV0n) NypfFTf7, LyrUgTu2, Bd21E, false);
                                                    }
                                                }
                                                bcoboemnl6 = bcoboemnl5;
                                                NypfFTf13 = new CUr4r(14, oeH2scV0n44, bcoboemnl6);
                                                a9wpCYS5.IlzY9q(NypfFTf13);
                                                PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS5;
                                                EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS62, (OeH2scV0n) NypfFTf13, AAWjF6fH2, ytQIq, false);
                                                pKZt48 = EffectDef_IbZHUkiv.pCMOplmOO;
                                                if (pKZt48 == null) {
                                                }
                                                PKZt48 pKZt4882 = pKZt48;
                                                boolean z322 = z20;
                                                String fD9iuXW2 = !z322 ? clntcv2m9.fD9iuXW() : clntcv2m9.XjrT0j();
                                                if (!z322) {
                                                }
                                                OeH2scV0n oeH2scV0n452 = oeH2scV0n32;
                                                HFMOOd6dn2 = a9wpCYS62.HFMOOd6dn(oeH2scV0n452);
                                                NypfFTf5 = a9wpCYS62.NypfFTf();
                                                if (!HFMOOd6dn2) {
                                                }
                                                NypfFTf5 = new CUr4r(15, oeH2scV0n452, bcoboemnl6);
                                                a9wpCYS62.IlzY9q(NypfFTf5);
                                                EffectDef_ahYTF0COw.wZgCypW(0, 8, j6, a9wpCYS62, (OeH2scV0n) NypfFTf5, pKZt4882, fD9iuXW2, false);
                                                pKZt482 = ModelVideoImportPipeline.VqSO4Lt;
                                                if (pKZt482 == null) {
                                                }
                                                PKZt48 pKZt4892 = pKZt482;
                                                String B9GrEyG2 = clntcv2m9.B9GrEyG();
                                                OeH2scV0n oeH2scV0n462 = oeH2scV0n33;
                                                HFMOOd6dn3 = a9wpCYS62.HFMOOd6dn(oeH2scV0n462);
                                                NypfFTf6 = a9wpCYS62.NypfFTf();
                                                if (!HFMOOd6dn3) {
                                                }
                                                NypfFTf6 = new CUr4r(16, oeH2scV0n462, bcoboemnl6);
                                                a9wpCYS62.IlzY9q(NypfFTf6);
                                                EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS62, (OeH2scV0n) NypfFTf6, pKZt4892, B9GrEyG2, false);
                                                PKZt48 LyrUgTu22 = EffectDef_sZJ9jWcP.LyrUgTu();
                                                boolean z332 = z21;
                                                String Bd21E2 = !z332 ? clntcv2m9.Bd21E() : clntcv2m9.mepfe();
                                                dLG4I dlg4i182 = dlg4i17;
                                                HFMOOd6dn4 = a9wpCYS62.HFMOOd6dn(dlg4i182) | a9wpCYS62.pCMOplmOO(z332);
                                                NypfFTf7 = a9wpCYS62.NypfFTf();
                                                if (!HFMOOd6dn4) {
                                                }
                                                NypfFTf7 = new yPr1m(dlg4i182, z332, bcoboemnl6, 0);
                                                a9wpCYS62.IlzY9q(NypfFTf7);
                                                EffectDef_ahYTF0COw.wZgCypW(0, 12, 0L, a9wpCYS62, (OeH2scV0n) NypfFTf7, LyrUgTu22, Bd21E2, false);
                                            } else {
                                                a9wpCYS4.VIhQS3();
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    }, a9wpCYS3), a9wpCYS3, 48, 2040);
                                    a9wpCYS3.VqSO4Lt(true);
                                } else {
                                    a9wpCYS3.VIhQS3();
                                }
                                return RHta768t.f6rOkeW;
                            }
                        }, a9wpCYS2), a9wpCYS2, 54);
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(1290604381, new PoseTrack_UwWpSw(oeH2scV0n4, z7, clntcv2m2, 1), a9wpCYS2), a9wpCYS2, 54);
                        EffectDef_ahYTF0COw.LjzdkTaiR(EffectDef_ahYTF0COw.ABtCvv(-50973252, new PoseTrack_UwWpSw(oeH2scV0n5, z8, clntcv2m2, 2), a9wpCYS2), a9wpCYS2, 54);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 56);
            xxxbs82 = xxxbs84;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(dlg4i, v7NJtcpjE, j, dlg4i2, Ads_z, dlg4i3, z2, f, oeH2scV0n, z3, Ads_z4, dlg4i4, oeH2scV0n2, j2, z5, dlg4i5, qUxeB8i, dlg4i6, z6, oeH2scV0n3, z7, z8, oeH2scV0n4, oeH2scV0n5, oeH2scV0n6, z9, oeH2scV0n7, str, z10, oeH2scV0n8, oeH2scV0n9, z11, str2, oeH2scV0n10, str3, oeH2scV0n11, oeH2scV0n12, oeH2scV0n13, list, oeH2scV0n14, oeH2scV0n15, list2, dlg4i7, dlg4i8, dlg4i9, oeH2scV0n16, oeH2scV0n17, xxxbs82, i) { // from class: qNk6Z
                public final /* synthetic */ OeH2scV0n A05T2PMh;
                public final /* synthetic */ dLG4I AAWjF6fH;
                public final /* synthetic */ List ABtCvv;
                public final /* synthetic */ String BeCsUfuE;
                public final /* synthetic */ OeH2scV0n CaRhJh1;
                public final /* synthetic */ OeH2scV0n DeqBrqJkz;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ OeH2scV0n EdgpIq;
                public final /* synthetic */ OeH2scV0n HyZdy;
                public final /* synthetic */ OeH2scV0n IexGxNR;
                public final /* synthetic */ boolean JDp16;
                public final /* synthetic */ List Je7HgT;
                public final /* synthetic */ boolean K9OlLG;
                public final /* synthetic */ long LjzdkTaiR;
                public final /* synthetic */ boolean LyrUgTu;
                public final /* synthetic */ String NypfFTf;
                public final /* synthetic */ boolean Nz1TwXGk;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ V7NJtcpjE QVd7WzeM;
                public final /* synthetic */ dLG4I QsFrG;
                public final /* synthetic */ OeH2scV0n UhKhm3qDn;
                public final /* synthetic */ OeH2scV0n VIhQS3;
                public final /* synthetic */ float VqSO4Lt;
                public final /* synthetic */ OeH2scV0n YjE2wtb2;
                public final /* synthetic */ dLG4I efpUr;
                public final /* synthetic */ OeH2scV0n j8bBm6Bc;
                public final /* synthetic */ boolean jFnKp;
                public final /* synthetic */ boolean kYyJL6z;
                public final /* synthetic */ OeH2scV0n lfEweIeJ;
                public final /* synthetic */ dLG4I nRQYckxJL;
                public final /* synthetic */ QUxeB8i nccOKIk2y;
                public final /* synthetic */ boolean nxY6Wnl;
                public final /* synthetic */ xxxBs8 oi1me3gJ;
                public final /* synthetic */ OeH2scV0n qLct9R1Ik;
                public final /* synthetic */ OeH2scV0n rDKpR1;
                public final /* synthetic */ boolean rGxYDgGQl;
                public final /* synthetic */ OeH2scV0n rinpGNjq6;
                public final /* synthetic */ boolean rj2oTU;
                public final /* synthetic */ dLG4I u7AVZt5;
                public final /* synthetic */ OeH2scV0n udFZ2CUi;
                public final /* synthetic */ OeH2scV0n v1apS;
                public final /* synthetic */ dLG4I vm8bbaTX;
                public final /* synthetic */ String vnhhF08tq;
                public final /* synthetic */ OeH2scV0n w1oFEcp8;
                public final /* synthetic */ boolean wDcZsq;
                public final /* synthetic */ boolean wG8XtF;
                public final /* synthetic */ dLG4I wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(385);
                    EffectDef_ahYTF0COw.ul9uLJUM(NCJVZmqK.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void v1apS(QUxeB8i qUxeB8i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        char c;
        char c2;
        String str;
        QUxeB8i qUxeB8i2 = qUxeB8i;
        a9wpCYS.tGbU5au(408068644);
        int i2 = i | (a9wpCYS.l844Z(qUxeB8i2.ordinal()) ? 4 : 2);
        int i3 = 18;
        boolean Ads_z = false;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            FillElement fillElement = K1RHrz.ezDzCv6;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            xxxBs8 UgSSdblux2 = androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(fillElement, (fz3a4) NypfFTf, null, false, new wiscaxPx(0), oeH2scV0n, 12);
            boolean z2 = (i2 & 14) == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new Graphics_EvuP78JL3(i3, qUxeB8i2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(UgSSdblux2, false, (dLG4I) NypfFTf2);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW2);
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
            long j = XcKdE5p6S.O6GpiiET;
            tjvwl whjgU2 = kw71SC.whjgU(5.0f);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            float f = 1.0f;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(EffectDef_rFNUJbAal.K9OlLG(ag92vGOx1, 1.0f, j, whjgU2), 5.0f, 2.0f);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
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
            a9wpCYS.rinpGNjq6(-250380984);
            for (QUxeB8i qUxeB8i3 : QUxeB8i.whjgU()) {
                int i4 = SVFPN.f6rOkeW[qUxeB8i3.ordinal()];
                if (i4 != 1) {
                    c = 2;
                    if (i4 == 2) {
                        c2 = 4;
                        str = "½";
                    } else if (i4 != 3) {
                        c2 = 4;
                        if (i4 == 4) {
                            str = "¼";
                        } else {
                            if (i4 != 5) {
                                Analytics_hLre3N.ADIKda();
                                return;
                            }
                            str = "Auto";
                        }
                    } else {
                        c2 = 4;
                        str = "⅓";
                    }
                } else {
                    c = 2;
                    c2 = 4;
                    str = "Full";
                }
                long j2 = XcKdE5p6S.HyZdy;
                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(10);
                float f2 = f;
                ZSYDwg6 zSYDwg6 = ZSYDwg6.LyrUgTu;
                xxxBs8 LyrUgTu2 = AudioDecodeAAC_Merged.LyrUgTu(ag92vGOx1, qUxeB8i3 == qUxeB8i2 ? f2 : TimelineKeyframeEngine.ezDzCv6);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == ss1Var) {
                    NypfFTf3 = new tSurZN(26);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                AudioDecodeAAC_Merged.pCMOplmOO(str, LyrUgTu2.l844Z(new ClearAndSetSemanticsElement((dLG4I) NypfFTf3)), j2, kYyJL6z, zSYDwg6, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
                Ads_z = Ads_z;
                ss1Var = ss1Var;
                f = f2;
                ag92vGOx1 = ag92vGOx1;
                qUxeB8i2 = qUxeB8i;
            }
            x81uH1X.qLct9R1Ik(a9wpCYS, Ads_z, true, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(qUxeB8i, oeH2scV0n, i, 12);
        }
    }

    public static void vm8bbaTX(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr.getClass();
        fArr3.getClass();
        Arrays.fill(fArr3, 0, fArr3.length, TimelineKeyframeEngine.ezDzCv6);
        float f = fArr[2] - fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[1];
        float f4 = fArr2[2];
        fArr3[0] = (f * 2.0f) / f4;
        float f5 = fArr2[3];
        fArr3[5] = ((f2 - f3) * (-2.0f)) / f5;
        fArr3[10] = 1.0f;
        fArr3[12] = (((fArr[0] - fArr2[0]) * 2.0f) / f4) - 1.0f;
        fArr3[13] = 1.0f - (((f3 - fArr2[1]) * 2.0f) / f5);
        fArr3[15] = 1.0f;
    }

    public static Object vnhhF08tq(String str, Object obj, HZG6iE9 hZG6iE9) {
        if (obj instanceof Gs0LuPN) {
            Gs0LuPN gs0LuPN = (Gs0LuPN) obj;
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            Iterator AAWjF6fH2 = gs0LuPN.AAWjF6fH();
            while (AAWjF6fH2.hasNext()) {
                String str2 = (String) AAWjF6fH2.next();
                gs0LuPN2.v1apS(vnhhF08tq(str2, gs0LuPN.f6rOkeW(str2), hZG6iE9), str2);
            }
            return gs0LuPN2;
        }
        if (!(obj instanceof owCtUf)) {
            return hZG6iE9.invoke(str, obj);
        }
        owCtUf owctuf = (owCtUf) obj;
        owCtUf owctuf2 = new owCtUf();
        Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, owctuf.f6rOkeW.size()).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return owctuf2;
            }
            owctuf2.LyrUgTu(vnhhF08tq(null, owctuf.f6rOkeW(vga4y9fVar.nextInt()), hZG6iE9));
        }
    }

    public static final void w1oFEcp8() {
        try {
            if (wZgCypW == null) {
                Analytics_xAHeaZ whjgU2 = Analytics_xAHeaZ.whjgU();
                whjgU2.f6rOkeW();
                FffiRVf fffiRVf = (FffiRVf) ((dbnZY8qDM) ((oHnnPd6) whjgU2.ul9uLJUM.f6rOkeW(oHnnPd6.class))).wZgCypW.get();
                fffiRVf.getClass();
                wZgCypW = fffiRVf;
            }
            FffiRVf fffiRVf2 = wZgCypW;
            if (fffiRVf2 == null) {
                EffectDef_kpF3wsvz.IlzY9q("sharedSessionRepository");
                throw null;
            }
            if (fffiRVf2.ADIKda) {
                if (fffiRVf2 != null) {
                    fffiRVf2.whjgU();
                } else {
                    EffectDef_kpF3wsvz.IlzY9q("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = LyrUgTu;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.AutoStories", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 1.0f);
        ol8hshfc.ADIKda(-5.0f, 5.0f);
        ol8hshfc.LyrUgTu(11.0f);
        ol8hshfc.ADIKda(5.0f, -4.5f);
        ol8hshfc.pCMOplmOO(19.0f, 1.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(1.0f, 6.0f);
        ol8hshfc.LyrUgTu(14.65f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.25f, 0.25f, 0.5f, 0.5f, 0.5f);
        ol8hshfc.l844Z(0.1f, TimelineKeyframeEngine.ezDzCv6, 0.15f, -0.05f, 0.25f, -0.05f);
        ol8hshfc.ul9uLJUM(3.1f, 20.45f, 5.05f, 20.0f, 6.5f, 20.0f);
        ol8hshfc.l844Z(1.95f, TimelineKeyframeEngine.ezDzCv6, 4.05f, 0.4f, 5.5f, 1.5f);
        ol8hshfc.pCMOplmOO(12.0f, 6.0f);
        ol8hshfc.l844Z(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
        ol8hshfc.QVd7WzeM(2.45f, 4.9f, 1.0f, 6.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(23.0f, 19.5f);
        ol8hshfc.pCMOplmOO(23.0f, 6.0f);
        ol8hshfc.l844Z(-0.6f, -0.45f, -1.25f, -0.75f, -2.0f, -1.0f);
        ol8hshfc.LyrUgTu(13.5f);
        ol8hshfc.l844Z(-1.1f, -0.35f, -2.3f, -0.5f, -3.5f, -0.5f);
        ol8hshfc.l844Z(-1.7f, TimelineKeyframeEngine.ezDzCv6, -4.15f, 0.65f, -5.5f, 1.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.l844Z(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
        ol8hshfc.l844Z(1.65f, TimelineKeyframeEngine.ezDzCv6, 3.35f, 0.3f, 4.75f, 1.05f);
        ol8hshfc.l844Z(0.1f, 0.05f, 0.15f, 0.05f, 0.25f, 0.05f);
        ol8hshfc.l844Z(0.25f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.25f, 0.5f, -0.5f);
        ol8hshfc.LyrUgTu(-1.1f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LyrUgTu = whjgU2;
        return whjgU2;
    }

    public static String wG8XtF(String str, lAMYYDs lamyyds) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        Object ul9uLJUM2 = new K6fzuJ(2, str, false).ul9uLJUM();
        if (!(ul9uLJUM2 instanceof Gs0LuPN)) {
            throw new GWv0u("Value " + ul9uLJUM2 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM2.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
        }
        linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM2).f6rOkeW);
        wMi0ucE wmi0uce = new wMi0ucE(new PoseTrack_XWtVkYo(i, lamyyds), 3);
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        for (String str2 : linkedHashMap.keySet()) {
            str2.getClass();
            Object obj = linkedHashMap.get(str2);
            if (obj == null) {
                throw new GWv0u("No value for ".concat(str2), 6);
            }
            gs0LuPN.v1apS(vnhhF08tq(str2, obj, wmi0uce), str2);
        }
        return gs0LuPN.toString();
    }

    public static final void wZgCypW(final int i, final int i2, long j, PoseTrack_A9wpCYS a9wpCYS, final OeH2scV0n oeH2scV0n, final PKZt48 pKZt48, final String str, boolean Ads_z) {
        long j2;
        int i3;
        final boolean z2;
        final long j3;
        a9wpCYS.tGbU5au(589883910);
        int i4 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            j2 = j;
        } else {
            j2 = j;
            i3 = i4 | (a9wpCYS.UgSSdblux(j2) ? 256 : Token.CATCH);
        }
        int i6 = i3 | 3072 | (a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 9363) != 9362)) {
            long j4 = i5 != 0 ? FLGa5.l844Z : j2;
            bXf5na.whjgU(ABtCvv(-884966954, new PoseTrack_h61ROC(pKZt48, j4, str), a9wpCYS), oeH2scV0n, K1RHrz.pCMOplmOO(Ag92vGOx1.f6rOkeW, 40.0f), null, null, true, null, new Avma1e(14.0f, TimelineKeyframeEngine.ezDzCv6, 14.0f, TimelineKeyframeEngine.ezDzCv6), a9wpCYS, ((i6 >> 9) & Token.DOT) | 12779910, 344);
            z2 = true;
            j3 = j4;
        } else {
            a9wpCYS.VIhQS3();
            z2 = Ads_z;
            j3 = j2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(i, i2, j3, oeH2scV0n, pKZt48, str, z2) { // from class: mpB7L2EUv
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ PKZt48 ADIKda;
                public final /* synthetic */ boolean ETXmI;
                public final /* synthetic */ int LyrUgTu;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ OeH2scV0n yzolvGg;

                {
                    this.ADIKda = pKZt48;
                    this.AAWjF6fH = str;
                    this.QVd7WzeM = j3;
                    this.ETXmI = z2;
                    this.yzolvGg = oeH2scV0n;
                    this.LyrUgTu = i2;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    EffectDef_ahYTF0COw.wZgCypW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), this.LyrUgTu, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, this.yzolvGg, this.ADIKda, this.AAWjF6fH, this.ETXmI);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final O7KazgOMe whjgU(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        A5RnyfCtZ f6rOkeW2 = OBwOJ.f6rOkeW(f);
        if (f6rOkeW2 == null) {
            f6rOkeW2 = new FXaiKhrl(f);
        }
        return new O7KazgOMe(f2, f, f6rOkeW2);
    }

    public static final void yzolvGg(List list, int i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(869295033);
        int i3 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i2 | (a9wpCYS.l844Z(i) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(list);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Graphics_d1CbL((Bitmap) it.next()));
                }
                a9wpCYS.IlzY9q(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            pgHyA2 yzolvGg2 = EffectDef_rFNUJbAal.yzolvGg(EffectDef_rFNUJbAal.BeCsUfuE("fx-flipbook", a9wpCYS, 0), TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i * 2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
            boolean l844Z2 = a9wpCYS.l844Z(list2.size());
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.rj2oTU(new Q4tmNhX(yzolvGg2, 27, list2));
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Timeline_an1.AAWjF6fH((Graphics_d1CbL) list2.get(((Number) ((de0C1i) NypfFTf2).getValue()).intValue()), null, xxxbs8, pK9WRK.f6rOkeW, a9wpCYS, 25008, 232);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(list, i, xxxbs8, i2);
        }
    }
}
