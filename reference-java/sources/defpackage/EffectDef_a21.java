package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.style.LayerStyleManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.function.DoubleUnaryOperator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_a21 {
    public static volatile DataModel_yluye AAWjF6fH;
    public static PKZt48 ADIKda;
    public static PKZt48 HFMOOd6dn;
    public static PKZt48 pCMOplmOO;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(6), false, 274729821);
    public static final ss1 whjgU = new ss1(26);
    public static final Eh7oV4y ezDzCv6 = new Eh7oV4y();
    public static final Graphics_eUIIUBuip ul9uLJUM = new Graphics_eUIIUBuip(17);
    public static final MLInfer_p40 l844Z = new MLInfer_p40(0);
    public static final ak0 UgSSdblux = new ak0(13);

    public static final long A05T2PMh(float f, long j, long j2, long j3) {
        float ezDzCv62 = v9PYFr2V.ezDzCv6(f, Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat((int) (j >> 32)), (int) (j3 >> 32));
        float ezDzCv63 = v9PYFr2V.ezDzCv6(f, Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat((int) (j & 4294967295L)), (int) (j3 & 4294967295L));
        return (Float.floatToRawIntBits(ezDzCv62) << 32) | (Float.floatToRawIntBits(ezDzCv63) & 4294967295L);
    }

    public static final void AAWjF6fH(p6aM5 p6am5, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-805628523);
        int i2 = (a9wpCYS.HFMOOd6dn(p6am5) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16);
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(EffectDef_dw.kYyJL6z(xxxbs8, kw71SC.whjgU(5.0f)), 1.0f, XcKdE5p6S.qLct9R1Ik, kw71SC.whjgU(5.0f));
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            FillElement fillElement = K1RHrz.ezDzCv6;
            boolean Ads_z = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new knpFlr2(i3, p6am5);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf, a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(p6am5, xxxbs8, i, 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0328  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String ABtCvv(List list, Map map, long j, float f, long j2, long j3, RIs4oPKOG rIs4oPKOG, xIoW1C xiow1c, ixiNe ixine, dLG4I dlg4i, String str, dLG4I dlg4i2, Set set, HZG6iE9 hZG6iE9, dLG4I dlg4i3) {
        Object obj;
        xIoW1C xiow1c2;
        I3SCFW i3scfw;
        float f2;
        Iterator it;
        ngElQn ngelqn;
        boolean Ads_z;
        k2Ltq k2ltq;
        long j4;
        GXIrryl0 gXIrryl0;
        Object obj2;
        Map map2 = map;
        list.getClass();
        map2.getClass();
        rIs4oPKOG.getClass();
        xiow1c.getClass();
        ixine.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        set.getClass();
        hZG6iE9.getClass();
        dlg4i3.getClass();
        long ezDzCv62 = GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(GXIrryl0.HFMOOd6dn(j, j3), j2), f);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            wrznDVW wrzndvw = (wrznDVW) obj;
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, str) && !wrzndvw.UgSSdblux && Je7HgT(dlg4i3, map2, wrzndvw)) {
                break;
            }
        }
        wrznDVW wrzndvw2 = (wrznDVW) obj;
        if (wrzndvw2 != null && nRQYckxJL(map2, dlg4i2, xiow1c, ixine, list, dlg4i, ezDzCv62, wrzndvw2)) {
            return wrzndvw2.f6rOkeW;
        }
        if (set.isEmpty()) {
            xiow1c2 = xiow1c;
        } else {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    xiow1c2 = xiow1c;
                    obj2 = null;
                    break;
                }
                obj2 = it3.next();
                wrznDVW wrzndvw3 = (wrznDVW) obj2;
                if (set.contains(wrzndvw3.f6rOkeW) && !wrzndvw3.UgSSdblux && Je7HgT(dlg4i3, map2, wrzndvw3)) {
                    xiow1c2 = xiow1c;
                    if (nRQYckxJL(map2, dlg4i2, xiow1c2, ixine, list, dlg4i, ezDzCv62, wrzndvw3)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw4 = (wrznDVW) obj2;
            if (wrzndvw4 != null) {
                return wrzndvw4.f6rOkeW;
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            wrznDVW wrzndvw5 = (wrznDVW) it4.next();
            boolean z2 = wrzndvw5.UgSSdblux;
            BR5hKZl9 bR5hKZl9 = wrzndvw5.ul9uLJUM;
            String str2 = wrzndvw5.f6rOkeW;
            if (z2) {
                map2 = map;
            } else {
                if (Je7HgT(dlg4i3, map2, wrzndvw5)) {
                    m9fuUr m9fuur = (m9fuUr) map2.get(str2);
                    if (m9fuur == null) {
                        m9fuur = wrzndvw5.l844Z;
                    }
                    m9fuUr m9fuur2 = m9fuur;
                    ngElQn ngelqn2 = (ngElQn) dlg4i.invoke(wrzndvw5);
                    k2Ltq f6rOkeW2 = wrzndvw5.f6rOkeW();
                    W6rmK8c w6rmK8c = (f6rOkeW2.whjgU() <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) ? null : (W6rmK8c) dlg4i2.invoke(wrzndvw5);
                    if (w6rmK8c != null) {
                        it = it4;
                        Ads_z = w6rmK8c.f6rOkeW(ezDzCv62);
                        f2 = 0.0f;
                        ngelqn = ngelqn2;
                        i3scfw = null;
                    } else {
                        float f3 = xiow1c2.f6rOkeW;
                        i3scfw = null;
                        float f4 = xiow1c2.whjgU;
                        f2 = 0.0f;
                        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                        m9fuur2.getClass();
                        if (bR5hKZl9 instanceof uPkbNEF) {
                            List u7AVZt5 = Graphics_yhKfRoIU.u7AVZt5(wrzndvw5, m9fuur2, f3, f4, ixine, list, ngelqn2);
                            ngelqn = ngelqn2;
                            Ads_z = Graphics_yhKfRoIU.K54fJgGL(ezDzCv62, u7AVZt5);
                            it = it4;
                        } else {
                            it = it4;
                            ngelqn = ngelqn2;
                            ixiNe ixine2 = pE6DD.ezDzCv6(wrzndvw5, list) ? ixine : ixiNe.ADIKda;
                            k2Ltq f6rOkeW3 = wrzndvw5.f6rOkeW();
                            Ads_z = false;
                            if (f6rOkeW3.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW3.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                                boolean z3 = (ngelqn == null || ngelqn.whjgU) ? false : true;
                                if (z3 || Graphics_yhKfRoIU.WAs82OgJ(wrzndvw5, m9fuur2, ixine2)) {
                                    HZG6iE9 WfEYtijf = Graphics_yhKfRoIU.WfEYtijf(wrzndvw5, m9fuur2, f3, f4, ixine2);
                                    if (z3) {
                                        ngelqn.getClass();
                                        if (!ngelqn.whjgU) {
                                            WfEYtijf = new PoseTrack_IBowIUW(ngelqn, 26, WfEYtijf);
                                        }
                                    }
                                    Ads_z = Graphics_yhKfRoIU.K54fJgGL(ezDzCv62, oq9Xze3p.w1oFEcp8(WfEYtijf.invoke(valueOf, valueOf), WfEYtijf.invoke(Float.valueOf(f6rOkeW3.whjgU()), valueOf), WfEYtijf.invoke(Float.valueOf(f6rOkeW3.whjgU()), Float.valueOf(f6rOkeW3.f6rOkeW())), WfEYtijf.invoke(valueOf, Float.valueOf(f6rOkeW3.f6rOkeW()))));
                                } else {
                                    OYFP5 f6rOkeW4 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur2, f6rOkeW3.whjgU(), f6rOkeW3.f6rOkeW())).f6rOkeW();
                                    GXIrryl0 gXIrryl02 = f6rOkeW4 != null ? new GXIrryl0(f6rOkeW4.whjgU(Float.intBitsToFloat((int) (ezDzCv62 >> 32)), Float.intBitsToFloat((int) (ezDzCv62 & 4294967295L)))) : null;
                                    if (gXIrryl02 != null) {
                                        long j5 = gXIrryl02.f6rOkeW;
                                        float whjgU2 = f6rOkeW3.whjgU();
                                        float intBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                                        if (TimelineKeyframeEngine.ezDzCv6 <= intBitsToFloat && intBitsToFloat <= whjgU2) {
                                            float f6rOkeW5 = f6rOkeW3.f6rOkeW();
                                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
                                            if (TimelineKeyframeEngine.ezDzCv6 <= intBitsToFloat2 && intBitsToFloat2 <= f6rOkeW5) {
                                                Ads_z = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!Ads_z && !((Boolean) hZG6iE9.invoke(wrzndvw5, new GXIrryl0(ezDzCv62))).booleanValue()) {
                        I3SCFW i3scfw2 = bR5hKZl9 instanceof I3SCFW ? (I3SCFW) bR5hKZl9 : i3scfw;
                        if (i3scfw2 != null) {
                            List list2 = i3scfw2.f6rOkeW;
                            if (!list2.isEmpty()) {
                                k2Ltq f6rOkeW6 = wrzndvw5.f6rOkeW();
                                if (ngelqn != null) {
                                    ArrayList arrayList = ngelqn.f6rOkeW;
                                    int size = arrayList.size() - 1;
                                    if (size >= 0) {
                                        int i = size;
                                        j4 = ezDzCv62;
                                        while (true) {
                                            int i2 = i - 1;
                                            In7KqTJb in7KqTJb = (In7KqTJb) arrayList.get(i);
                                            k2ltq = f6rOkeW6;
                                            float intBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32));
                                            float intBitsToFloat4 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                                            m9fuUr m9fuur3 = in7KqTJb.f6rOkeW;
                                            long ezDzCv63 = in7KqTJb.ezDzCv6((intBitsToFloat3 - m9fuur3.f6rOkeW) - in7KqTJb.whjgU, (intBitsToFloat4 - m9fuur3.whjgU) - in7KqTJb.ezDzCv6);
                                            j4 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ezDzCv63 >> 32)) + r13) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ezDzCv63 & 4294967295L)) + r12) & 4294967295L);
                                            if (i2 < 0) {
                                                break;
                                            }
                                            f6rOkeW6 = k2ltq;
                                            i = i2;
                                        }
                                        float whjgU3 = k2ltq.whjgU();
                                        float f6rOkeW7 = k2ltq.f6rOkeW();
                                        m9fuur2.getClass();
                                        OYFP5 f6rOkeW8 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur2, whjgU3, f6rOkeW7)).f6rOkeW();
                                        gXIrryl0 = f6rOkeW8 == null ? new GXIrryl0(f6rOkeW8.whjgU(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)))) : i3scfw;
                                        if (gXIrryl0 != 0) {
                                            long j6 = gXIrryl0.f6rOkeW;
                                            izwHodxG vm8bbaTX = EffectDef_mkhcLAB.vm8bbaTX(list2, Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)));
                                            float JYycKj = (rIs4oPKOG.JYycKj(12.0f) / f) / Math.max(Math.abs(m9fuur2.ezDzCv6), Math.max(Math.abs(m9fuur2.ul9uLJUM), 0.001f));
                                            lzfJt10 lzfjt10 = lzfJt10.STROKE_WIDTH;
                                            lzfjt10.getClass();
                                            Float f5 = (Float) i3scfw2.HFMOOd6dn.get(lzfjt10.getId());
                                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f5 != null ? f5.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
                                            float f6 = (((j8bBm6Bc <= f2 || (i3scfw2.l844Z >>> 24) == 0) ? f2 : j8bBm6Bc) / 2.0f) + JYycKj;
                                            if (vm8bbaTX != null && vm8bbaTX.ul9uLJUM <= f6) {
                                            }
                                            map2 = map;
                                            it4 = it;
                                        }
                                    }
                                }
                                k2ltq = f6rOkeW6;
                                j4 = ezDzCv62;
                                float whjgU32 = k2ltq.whjgU();
                                float f6rOkeW72 = k2ltq.f6rOkeW();
                                m9fuur2.getClass();
                                OYFP5 f6rOkeW82 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur2, whjgU32, f6rOkeW72)).f6rOkeW();
                                if (f6rOkeW82 == null) {
                                }
                                if (gXIrryl0 != 0) {
                                }
                            }
                        }
                        map2 = map;
                        it4 = it;
                    }
                    return str2;
                }
                continue;
            }
            xiow1c2 = xiow1c;
        }
        return null;
    }

    public static final void ADIKda(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1980513670);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 4.0f, 10.0f), XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262120);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_skLZXB(str, i, 10);
        }
    }

    public static final boolean BeCsUfuE(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = iSrlW8ZYG.ADIKda;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i = 0;
                while (i < size) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    fREUByvd freubyvd = (fREUByvd) obj2;
                    fREUByvd freubyvd2 = (fREUByvd) obj;
                    float abs = Math.abs(Float.intBitsToFloat((int) (freubyvd2.HFMOOd6dn().whjgU() >> 32)) - Float.intBitsToFloat((int) (freubyvd.HFMOOd6dn().whjgU() >> 32)));
                    float abs2 = Math.abs(Float.intBitsToFloat((int) (freubyvd2.HFMOOd6dn().whjgU() & 4294967295L)) - Float.intBitsToFloat((int) (freubyvd.HFMOOd6dn().whjgU() & 4294967295L)));
                    arrayList2.add(new GXIrryl0((Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((GXIrryl0) BVWVeKmIb.K54fJgGL(list)).f6rOkeW;
            } else {
                if (list.isEmpty()) {
                    YoWW48r.ezDzCv6("Empty collection can't be reduced.");
                }
                Object K54fJgGL = BVWVeKmIb.K54fJgGL(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i2 = 1;
                    while (true) {
                        K54fJgGL = new GXIrryl0(GXIrryl0.pCMOplmOO(((GXIrryl0) K54fJgGL).f6rOkeW, ((GXIrryl0) list.get(i2)).f6rOkeW));
                        if (i2 == size2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((GXIrryl0) K54fJgGL).f6rOkeW;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JPznM1 CaRhJh1(float[] fArr, ixiNe ixine, float f, AT7YH2do aT7YH2do, float[] fArr2) {
        int i;
        char c;
        char c2;
        boolean Ads_z;
        H2ruV vw9q9qHLp;
        cGMDuv8 f6rOkeW2;
        float f2;
        ixine.getClass();
        aT7YH2do.getClass();
        float[] jdqpC = EffectDef_wMIEmhTEE.jdqpC(ixine, f);
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(jdqpC, fArr);
        cGMDuv8 cgmduv8 = aT7YH2do.ADIKda;
        int i2 = 4;
        boolean z2 = false;
        if (cgmduv8 != null) {
            if (!aT7YH2do.pCMOplmOO) {
                cgmduv8 = null;
            }
            if (cgmduv8 != null) {
                if (fArr2 == null) {
                    i = 4;
                    c = 2;
                    c2 = 1;
                } else {
                    List<KluSSK> list = cgmduv8.whjgU;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (KluSSK kluSSK : list) {
                        H2ruV h2ruV = kluSSK.UgSSdblux;
                        h2ruV.getClass();
                        float[] fArr3 = new float[i2];
                        int i3 = 0;
                        while (i3 < i2) {
                            fArr3[i3] = (fArr2[i3 + 8] * h2ruV.ezDzCv6) + (fArr2[i3 + 4] * h2ruV.whjgU) + (fArr2[i3] * h2ruV.f6rOkeW) + fArr2[i3 + 12];
                            i3++;
                            i2 = i2;
                        }
                        arrayList.add(KluSSK.f6rOkeW(kluSSK, EffectDef_wMIEmhTEE.vw9q9qHLp(fArr2, kluSSK.whjgU).UgSSdblux(), TimelineKeyframeEngine.ezDzCv6, null, new H2ruV(fArr3[0], fArr3[1], fArr3[2]), TimelineKeyframeEngine.ezDzCv6, 477));
                        i2 = i2;
                    }
                    i = i2;
                    c = 2;
                    c2 = 1;
                    cgmduv8 = cGMDuv8.f6rOkeW(cgmduv8, arrayList);
                }
                if (cgmduv8.ezDzCv6) {
                    List<KluSSK> list2 = cgmduv8.whjgU;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    for (KluSSK kluSSK2 : list2) {
                        arrayList2.add(KluSSK.f6rOkeW(kluSSK2, EffectDef_wMIEmhTEE.vw9q9qHLp(jdqpC, kluSSK2.whjgU).UgSSdblux(), TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, 509));
                    }
                    f6rOkeW2 = cGMDuv8.f6rOkeW(cgmduv8, arrayList2);
                } else {
                    f6rOkeW2 = EffectDef_wMIEmhTEE.Jtx7w0m(cgmduv8, jdqpC);
                }
                cGMDuv8 cgmduv82 = f6rOkeW2;
                f2 = BeCsUfuE[0];
                float f3 = BeCsUfuE[c2];
                float f4 = BeCsUfuE[c];
                if (Math.abs(f2) <= Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                float f5 = BeCsUfuE[i];
                float f6 = BeCsUfuE[5];
                float UI_f7 = BeCsUfuE[6];
                if (Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                float f8 = BeCsUfuE[8];
                float Ads_f9 = BeCsUfuE[9];
                float f10 = BeCsUfuE[10];
                if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                float f11 = (f6 * f10) - (UI_f7 * Ads_f9);
                float f12 = (UI_f7 * f8) - (f10 * f5);
                float f13 = (f5 * Ads_f9) - (f6 * f8);
                if (Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE || Math.abs(f13) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                return new JPznM1(BeCsUfuE, EffectDef_wMIEmhTEE.RB9Whqf(BeCsUfuE), cgmduv82, (f4 * f13) + ((f3 * f12) + (f2 * f11)) < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f, null, null);
            }
        }
        i = 4;
        c = 2;
        c2 = 1;
        H2ruV l844Z2 = aT7YH2do.ul9uLJUM.l844Z(aT7YH2do.whjgU);
        List<KluSSK> tDwmhV29 = BVWVeKmIb.tDwmhV29(aT7YH2do.UgSSdblux, 3);
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
        for (KluSSK kluSSK3 : tDwmhV29) {
            if (EffectDef_kpF3wsvz.efpUr(aT7YH2do.f6rOkeW, "camera")) {
                H2ruV h2ruV2 = kluSSK3.whjgU;
                Ads_z = z2;
                float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, h2ruV2.f6rOkeW, h2ruV2.whjgU, h2ruV2.ezDzCv6);
                vw9q9qHLp = new H2ruV(OOSfM96gc[Ads_z ? 1 : 0], OOSfM96gc[1], OOSfM96gc[2]);
            } else {
                Ads_z = z2;
                vw9q9qHLp = fArr2 != null ? EffectDef_wMIEmhTEE.vw9q9qHLp(fArr2, kluSSK3.whjgU) : kluSSK3.whjgU;
            }
            arrayList3.add(KluSSK.f6rOkeW(kluSSK3, vw9q9qHLp.UgSSdblux(), TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, 509));
            z2 = Ads_z;
        }
        cgmduv8 = new cGMDuv8(l844Z2, arrayList3, z2, null);
        if (cgmduv8.ezDzCv6) {
        }
        cGMDuv8 cgmduv822 = f6rOkeW2;
        f2 = BeCsUfuE[0];
        float f32 = BeCsUfuE[c2];
        float f42 = BeCsUfuE[c];
        if (Math.abs(f2) <= Float.MAX_VALUE) {
        }
        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
        return null;
    }

    public static void DeqBrqJkz(double d, double[] dArr) {
        double floor = Math.floor((d / 1.5707963267948966d) + 0.5d);
        double d2 = d - (1.5707963267948966d * floor);
        double d3 = d2 * d2;
        double d4 = ((((((((((((((((d3 / 3.55687428096E14d) - 7.647163731819816E-13d) * d3) + 1.6059043836821613E-10d) * d3) - 2.505210838544172E-8d) * d3) + 2.7557319223985893E-6d) * d3) - 1.984126984126984E-4d) * d3) + 0.008333333333333333d) * d3) - 0.16666666666666666d) * d3) + 1.0d) * d2;
        double d5 = (((((((((((((((d3 / 2.0922789888E13d) - 1.1470745597729725E-11d) * d3) + 2.08767569878681E-9d) * d3) - 2.755731922398589E-7d) * d3) + 2.48015873015873E-5d) * d3) - 0.001388888888888889d) * d3) + 0.041666666666666664d) * d3) - 0.5d) * d3) + 1.0d;
        long j = ((((long) floor) % 4) + 4) % 4;
        if (j == 0) {
            dArr[0] = d5;
            dArr[1] = d4;
        } else if (j == 1) {
            dArr[0] = -d4;
            dArr[1] = d5;
        } else if (j == 2) {
            dArr[0] = -d5;
            dArr[1] = -d4;
        } else {
            dArr[0] = d4;
            dArr[1] = -d5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x012a, code lost:
    
        if (r1 != null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Graphics_d1CbL ETXmI(int i, int i2, int i3) {
        ColorSpace colorSpace;
        ColorSpace rgb;
        ColorSpace rgb2;
        ColorSpace.Named named;
        ColorSpace.Named named2;
        w6CpRf w6cprf = JUCKfGo.l844Z;
        EffectDef_wMIEmhTEE.Wfzx5PyIL(i3);
        Bitmap.Config Wfzx5PyIL = EffectDef_wMIEmhTEE.Wfzx5PyIL(i3);
        if (EffectDef_kpF3wsvz.efpUr(w6cprf, w6cprf)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.VqSO4Lt)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.qLct9R1Ik)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.wZgCypW)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.AAWjF6fH)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.ADIKda)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.rGxYDgGQl)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.rj2oTU)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.QVd7WzeM)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.ETXmI)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.HFMOOd6dn)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.pCMOplmOO)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.UgSSdblux)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.yzolvGg)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.K9OlLG)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.LyrUgTu)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        } else {
            if (Build.VERSION.SDK_INT >= 34) {
                if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.v1apS)) {
                    named2 = ColorSpace.Named.BT2020_HLG;
                    rgb2 = ColorSpace.get(named2);
                } else if (EffectDef_kpF3wsvz.efpUr(w6cprf, JUCKfGo.LjzdkTaiR)) {
                    named = ColorSpace.Named.BT2020_PQ;
                    rgb2 = ColorSpace.get(named);
                } else {
                    rgb2 = null;
                }
            }
            if (w6cprf != null) {
                String str = w6cprf.f6rOkeW;
                float[] f6rOkeW2 = w6cprf.ul9uLJUM.f6rOkeW();
                ZRG8Gs zRG8Gs = w6cprf.HFMOOd6dn;
                ColorSpace.Rgb.TransferParameters transferParameters = zRG8Gs != null ? new ColorSpace.Rgb.TransferParameters(zRG8Gs.whjgU, zRG8Gs.ezDzCv6, zRG8Gs.ul9uLJUM, zRG8Gs.l844Z, zRG8Gs.UgSSdblux, zRG8Gs.HFMOOd6dn, zRG8Gs.f6rOkeW) : null;
                if (transferParameters != null) {
                    rgb2 = new ColorSpace.Rgb(str, w6cprf.pCMOplmOO, f6rOkeW2, transferParameters);
                    rgb = rgb2;
                    return new Graphics_d1CbL(Bitmap.createBitmap((DisplayMetrics) null, i, i2, Wfzx5PyIL, true, rgb));
                }
                float[] fArr = w6cprf.pCMOplmOO;
                final mTbjY2eC mtbjy2ec = w6cprf.ETXmI;
                final int i4 = 0;
                DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: YbNK3ljMw
                    @Override // java.util.function.DoubleUnaryOperator
                    public final double applyAsDouble(double d) {
                        int i5 = i4;
                        dLG4I dlg4i = mtbjy2ec;
                        switch (i5) {
                        }
                        return ((Number) dlg4i.invoke(Double.valueOf(d))).doubleValue();
                    }
                };
                final mTbjY2eC mtbjy2ec2 = w6cprf.wZgCypW;
                final int i5 = 1;
                rgb = new ColorSpace.Rgb(str, fArr, f6rOkeW2, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: YbNK3ljMw
                    @Override // java.util.function.DoubleUnaryOperator
                    public final double applyAsDouble(double d) {
                        int UI_i52 = i5;
                        dLG4I dlg4i = mtbjy2ec2;
                        switch (UI_i52) {
                        }
                        return ((Number) dlg4i.invoke(Double.valueOf(d))).doubleValue();
                    }
                }, w6cprf.l844Z, w6cprf.UgSSdblux);
                return new Graphics_d1CbL(Bitmap.createBitmap((DisplayMetrics) null, i, i2, Wfzx5PyIL, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        rgb = colorSpace;
        return new Graphics_d1CbL(Bitmap.createBitmap((DisplayMetrics) null, i, i2, Wfzx5PyIL, true, rgb));
    }

    public static final int EdgpIq(f84bunf f84bunfVar, f84bunf[] f84bunfVarArr) {
        f84bunfVarArr.getClass();
        int hashCode = (f84bunfVar.f6rOkeW().hashCode() * 31) + Arrays.hashCode(f84bunfVarArr);
        int UgSSdblux2 = f84bunfVar.UgSSdblux();
        int i = 1;
        while (true) {
            int i2 = 0;
            if (!(UgSSdblux2 > 0)) {
                break;
            }
            int i3 = UgSSdblux2 - 1;
            int i4 = i * 31;
            String f6rOkeW2 = f84bunfVar.AAWjF6fH(f84bunfVar.UgSSdblux() - UgSSdblux2).f6rOkeW();
            if (f6rOkeW2 != null) {
                i2 = f6rOkeW2.hashCode();
            }
            i = i4 + i2;
            UgSSdblux2 = i3;
        }
        int UgSSdblux3 = f84bunfVar.UgSSdblux();
        int i5 = 1;
        while (true) {
            if (!(UgSSdblux3 > 0)) {
                return (((hashCode * 31) + i) * 31) + i5;
            }
            int i6 = UgSSdblux3 - 1;
            int i7 = i5 * 31;
            EffectDef_t4HKSl2w l844Z2 = f84bunfVar.AAWjF6fH(f84bunfVar.UgSSdblux() - UgSSdblux3).l844Z();
            i5 = i7 + (l844Z2 != null ? l844Z2.hashCode() : 0);
            UgSSdblux3 = i6;
        }
    }

    public static final void HFMOOd6dn(GkvO8DQb gkvO8DQb, yGGlq ygglq, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1501523495);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(gkvO8DQb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(ygglq) ? 32 : 16;
        }
        int i3 = 18;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            boolean ADIKda2 = a9wpCYS.ADIKda(gkvO8DQb) | ((i2 & Token.DOT) == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_Xh2PCzxk(gkvO8DQb, ygglq, (Skjdi) null, i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, ygglq);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(gkvO8DQb, ygglq, i, 14);
        }
    }

    public static final int HyZdy(float f) {
        return ((int) (f >= TimelineKeyframeEngine.ezDzCv6 ? Math.ceil(f) : Math.floor(f))) * (-1);
    }

    public static final PKZt48 JDp16(String str, dLG4I dlg4i) {
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        dlg4i.invoke(d5fsfvv1s);
        return d5fsfvv1s.whjgU();
    }

    public static final boolean Je7HgT(dLG4I dlg4i, Map map, wrznDVW wrzndvw) {
        List list;
        if (!((Boolean) dlg4i.invoke(wrzndvw)).booleanValue()) {
            return false;
        }
        FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
        if (fibivntCh != null && (list = fibivntCh.whjgU) != null && (!list.isEmpty())) {
            m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
            if ((m9fuur != null ? m9fuur.UgSSdblux : 1.0f) <= TimelineKeyframeEngine.ezDzCv6) {
                return false;
            }
        }
        return true;
    }

    public static final void K9OlLG(jKjpnh jkjpnh, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1200786171);
        int i2 = i | (a9wpCYS2.l844Z(jkjpnh.ordinal()) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 30.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new UeIFbT8(bcoboemnl, 18);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            String YpQWV0i = clntcv2m.YpQWV0i();
            long j = XcKdE5p6S.vnhhF08tq;
            AudioDecodeAAC_Merged.pCMOplmOO(YpQWV0i, null, j, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1010);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 5.0f));
            String LyM2S = clntcv2m.LyM2S(jkjpnh);
            if (jkjpnh != jKjpnh.NONE) {
                j = XcKdE5p6S.LjzdkTaiR;
            }
            AudioDecodeAAC_Merged.pCMOplmOO(LyM2S, null, j, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
            PoseTrack_kDhNd.f6rOkeW(AudioDecodeAAC_Merged.nccOKIk2y(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3504, 0);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new UeIFbT8(bcoboemnl, 19);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf3, androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, kw71SC.whjgU(10.0f)), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(-1869609094, new PoseTrack_DVVBRCex(dlg4i, clntcv2m, jkjpnh, bcoboemnl, 3), a9wpCYS2), a9wpCYS2, 48, 2040);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_aKkBB3WU(jkjpnh, dlg4i, i, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LjzdkTaiR(String str, PKZt48 pKZt48, boolean Ads_z, long j, xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        xxxBs8 xxxbs82;
        int i4;
        long j2;
        xxxBs8 xxxbs83;
        d1j8kzvbl v1apS;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(1992116542);
        int i5 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= a9wpCYS.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i5 |= 3072;
        } else if ((i & 3072) == 0) {
            i5 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
            i3 = i2 & 16;
            if (i3 == 0) {
                i5 |= 24576;
            } else if ((i & 24576) == 0) {
                xxxbs82 = xxxbs8;
                i5 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 16384 : 8192;
                i4 = i5 | (a9wpCYS.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
                byte Ads_b = 0;
                if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
                    long j3 = i6 != 0 ? XcKdE5p6S.IexGxNR : j;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    if (i3 != 0) {
                        xxxbs82 = ag92vGOx1;
                    }
                    long j4 = Ads_z ? j3 : XcKdE5p6S.NypfFTf;
                    long j5 = Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf;
                    xxxBs8 xxxbs84 = xxxbs82;
                    xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(xxxbs82, 32.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), Ads_z, null, null, oeH2scV0n, 14);
                    int i7 = i4 & 14;
                    boolean z2 = i7 == 4;
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new kBLQA7O(str, 17);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(1, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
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
                    if (pKZt48 == null) {
                        a9wpCYS.rinpGNjq6(-857466128);
                    } else {
                        a9wpCYS.rinpGNjq6(-857466127);
                        PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j4, a9wpCYS, 432, 0);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    AudioDecodeAAC_Merged.pCMOplmOO(str, new LayoutWeightElement(1.0f, false), j5, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i7 | 27648, 992);
                    a9wpCYS.VqSO4Lt(true);
                    j2 = j3;
                    xxxbs83 = xxxbs84;
                } else {
                    a9wpCYS.VIhQS3();
                    j2 = j;
                    xxxbs83 = xxxbs82;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new xwGOp(str, pKZt48, Ads_z, j2, xxxbs83, oeH2scV0n, i, i2, 0);
                    return;
                }
                return;
            }
            xxxbs82 = xxxbs8;
            i4 = i5 | (a9wpCYS.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
            byte b2 = 0;
            if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        xxxbs82 = xxxbs8;
        i4 = i5 | (a9wpCYS.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
        byte EffectDef_b22 = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (74899 & i4) != 74898)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static final void LyrUgTu(wrznDVW wrzndvw, xIoW1C xiow1c, final l7wYZH l7wyzh, final dLG4I dlg4i, dLG4I dlg4i2, HZG6iE9 hZG6iE9, final dLG4I dlg4i3, dLG4I dlg4i4, PoseTrack_A9wpCYS a9wpCYS, int i) {
        final dLG4I dlg4i5;
        Rn7KVJ rn7KVJ;
        int i2;
        Object obj;
        int i3;
        float f;
        boolean Ads_z;
        HZG6iE9 hZG6iE92 = hZG6iE9;
        List list = wrzndvw.wZgCypW;
        Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.O6GpiiET;
        a9wpCYS.tGbU5au(-540403646);
        int i4 = i | (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 32 : 16) | (a9wpCYS.ADIKda(l7wyzh) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192) | (a9wpCYS.ADIKda(hZG6iE92) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(dlg4i3) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i4) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i4 & 1, (4793491 & i4) != 4793490)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean isEmpty = list.isEmpty();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            Object obj2 = FIgRr.f6rOkeW;
            if (isEmpty) {
                a9wpCYS.rinpGNjq6(-1627069296);
                ADIKda(clntcv2m.dHE3mJna(), a9wpCYS, 0);
                a9wpCYS.VqSO4Lt(false);
                i2 = i4;
                obj = obj2;
                rn7KVJ = rn7KVJ2;
                i3 = 3;
                f = 1.0f;
            } else {
                a9wpCYS.rinpGNjq6(-1627003359);
                xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 34.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS));
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(5.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS, 54);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, vnhhF08tq);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                rn7KVJ = rn7KVJ2;
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, -962131580, list);
                while (qLct9R1Ik.hasNext()) {
                    final l7wYZH l7wyzh2 = (l7wYZH) qLct9R1Ik.next();
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(l7wyzh2.f6rOkeW, l7wyzh != null ? l7wyzh.f6rOkeW : null);
                    boolean ADIKda2 = ((i4 & 7168) == 2048) | a9wpCYS.ADIKda(l7wyzh2);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda2 || NypfFTf == obj2) {
                        final int i5 = 0;
                        NypfFTf = new OeH2scV0n() { // from class: mFWE8T
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i6 = i5;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                l7wYZH l7wyzh3 = l7wyzh2;
                                dLG4I dlg4i6 = dlg4i;
                                switch (i6) {
                                    case 0:
                                        dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                        break;
                                    case 1:
                                        dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                        break;
                                    default:
                                        dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    yzolvGg(wrzndvw, l7wyzh2, xiow1c, efpUr, (OeH2scV0n) NypfFTf, a9wpCYS, (i4 & 14) | ((i4 << 3) & 896));
                    i4 = i4;
                    obj2 = obj2;
                }
                i2 = i4;
                obj = obj2;
                i3 = 3;
                f = 1.0f;
                x81uH1X.qLct9R1Ik(a9wpCYS, false, true, false);
            }
            whjgU(dlg4i2, a9wpCYS, (i2 >> 12) & 14);
            if (l7wyzh != null) {
                a9wpCYS.rinpGNjq6(-1626309641);
                xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, f), 30.0f);
                Rn7KVJ rn7KVJ3 = rn7KVJ;
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(5.0f, true, new EffectDef_bnwYWoiN(i3, (byte) 0)), rn7KVJ3, a9wpCYS, 54);
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO2);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n2);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, f6rOkeW3);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi4);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH2);
                jKjpnh jkjpnh = l7wyzh.l844Z;
                int i6 = i2 & 458752;
                boolean ADIKda3 = (i6 == 131072) | a9wpCYS.ADIKda(l7wyzh);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                Object obj3 = obj;
                if (ADIKda3 || NypfFTf2 == obj3) {
                    NypfFTf2 = new Vptu9Ri(hZG6iE92, l7wyzh, 1);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                K9OlLG(jkjpnh, (dLG4I) NypfFTf2, a9wpCYS, 0);
                if (1.0f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z);
                boolean ADIKda4 = (i6 == 131072) | a9wpCYS.ADIKda(l7wyzh);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (ADIKda4 || NypfFTf3 == obj3) {
                    hZG6iE92 = hZG6iE9;
                    NypfFTf3 = new Billing_d7QC5z58(hZG6iE92, 13, l7wyzh);
                    a9wpCYS.IlzY9q(NypfFTf3);
                } else {
                    hZG6iE92 = hZG6iE9;
                }
                final int i7 = 2;
                xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf3, 15), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ3, a9wpCYS, 48);
                int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(oeH2scV0n2);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, f6rOkeW4);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg3);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi4);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH3);
                final int Ads_i8 = 1;
                Ads_z = false;
                AudioDecodeAAC_Merged.pCMOplmOO(clntcv2m.ef3aHuV(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1010);
                if (1.0f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                EffectDef_p54LN8d.ul9uLJUM(0, a9wpCYS, l7wyzh.UgSSdblux);
                a9wpCYS.VqSO4Lt(true);
                PKZt48 HyZdy = EffectDef_yk.HyZdy();
                String iNPZF = clntcv2m.iNPZF();
                long j = FLGa5.l844Z;
                boolean ADIKda5 = ((i2 & 3670016) == 1048576) | a9wpCYS.ADIKda(l7wyzh);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (ADIKda5 || NypfFTf4 == obj3) {
                    NypfFTf4 = new OeH2scV0n() { // from class: mFWE8T
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            int i62 = Ads_i8;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            l7wYZH l7wyzh3 = l7wyzh;
                            dLG4I dlg4i6 = dlg4i3;
                            switch (i62) {
                                case 0:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                                case 1:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                                default:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                EffectDef_p54LN8d.ezDzCv6(HyZdy, iNPZF, true, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf4, a9wpCYS, 3456, 16);
                PKZt48 w1oFEcp8 = w1oFEcp8();
                String xL6C7H9 = clntcv2m.xL6C7H9();
                long j2 = XcKdE5p6S.YjE2wtb2;
                boolean ADIKda6 = ((i2 & 29360128) == 8388608) | a9wpCYS.ADIKda(l7wyzh);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda6 || NypfFTf5 == obj3) {
                    dlg4i5 = dlg4i4;
                    NypfFTf5 = new OeH2scV0n() { // from class: mFWE8T
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            int i62 = i7;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            l7wYZH l7wyzh3 = l7wyzh;
                            dLG4I dlg4i6 = dlg4i5;
                            switch (i62) {
                                case 0:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                                case 1:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                                default:
                                    dlg4i6.invoke(l7wyzh3.f6rOkeW);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    a9wpCYS.IlzY9q(NypfFTf5);
                } else {
                    dlg4i5 = dlg4i4;
                }
                EffectDef_p54LN8d.ezDzCv6(w1oFEcp8, xL6C7H9, true, j2, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf5, a9wpCYS, 3456, 16);
                a9wpCYS.VqSO4Lt(true);
            } else {
                dlg4i5 = dlg4i4;
                Ads_z = false;
                a9wpCYS.rinpGNjq6(-1636812224);
            }
            a9wpCYS.VqSO4Lt(Ads_z);
        } else {
            dlg4i5 = dlg4i4;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_znJznJ(wrzndvw, xiow1c, l7wyzh, dlg4i, dlg4i2, hZG6iE92, dlg4i3, dlg4i5, i);
        }
    }

    public static BR5hKZl9 M2b6zB(hykPaUvU hykpauvu, String str, BR5hKZl9 bR5hKZl9, long j) {
        str.getClass();
        bR5hKZl9.getClass();
        p6aM5 whjgU2 = oyfZxCmGD.whjgU(bR5hKZl9);
        if (whjgU2 != null && whjgU2.f6rOkeW) {
            p6aM5 p6am5 = whjgU2;
            for (kgYC8Hg kgyc8hg : kgYC8Hg.f6rOkeW()) {
                if (!hykpauvu.UgSSdblux(str, m89cWBg3t.f6rOkeW(kgyc8hg)).isEmpty()) {
                    p6am5 = p6am5.ezDzCv6(kgyc8hg, EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(hykpauvu.UgSSdblux(str, m89cWBg3t.f6rOkeW(kgyc8hg)), j, whjgU2.whjgU(kgyc8hg)), kgyc8hg.ezDzCv6(), kgyc8hg.whjgU()));
                }
            }
            if (!p6am5.equals(whjgU2)) {
                return oyfZxCmGD.ezDzCv6(bR5hKZl9, p6am5);
            }
        }
        return bR5hKZl9;
    }

    public static final PKZt48 NypfFTf() {
        PKZt48 pKZt48 = pCMOplmOO;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.BlurLinear", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(5.0f, 17.5f);
        HFMOOd6dn2.l844Z(0.83f, TimelineKeyframeEngine.ezDzCv6, 1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(9.0f, 13.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(9.0f, 9.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(3.0f, 21.0f);
        HFMOOd6dn2.HFMOOd6dn(18.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        v9PYFr2V.v1apS(HFMOOd6dn2, 3.0f, 19.0f, 2.0f);
        HFMOOd6dn2.AAWjF6fH(5.0f, 9.5f);
        HFMOOd6dn2.l844Z(0.83f, TimelineKeyframeEngine.ezDzCv6, 1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.QVd7WzeM(5.83f, 6.5f, 5.0f, 6.5f);
        HFMOOd6dn2.QVd7WzeM(3.5f, 7.17f, 3.5f, 8.0f);
        HFMOOd6dn2.QVd7WzeM(4.17f, 9.5f, 5.0f, 9.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(5.0f, 13.5f);
        HFMOOd6dn2.l844Z(0.83f, TimelineKeyframeEngine.ezDzCv6, 1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, -1.5f, -1.5f, -1.5f);
        HFMOOd6dn2.ETXmI(-1.5f, 0.67f, -1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(0.67f, 1.5f, 1.5f, 1.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(9.0f, 17.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.0f, 16.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(3.0f, 3.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(18.0f);
        cJndfciT.kYyJL6z(HFMOOd6dn2, 21.0f, 3.0f, 3.0f, 3.0f);
        HFMOOd6dn2.AAWjF6fH(17.0f, 8.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.0f, 12.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 9.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 13.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(13.0f, 17.0f);
        HFMOOd6dn2.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        pCMOplmOO = whjgU2;
        return whjgU2;
    }

    public static final void O6GpiiET(xxxBs8 xxxbs8, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        X0RvCz x0RvCz;
        d1j8kzvbl d1j8kzvblVar;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(498297406);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 = i | 48;
            z2 = Ads_z;
        } else if ((i & 48) == 0) {
            z2 = Ads_z;
            i3 = i | (a9wpCYS2.pCMOplmOO(z2) ? 32 : 16);
        } else {
            z2 = Ads_z;
            i3 = i;
        }
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            boolean Ads_z4 = i4 != 0 ? false : z2;
            bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS2);
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.ezDzCv6, a9wpCYS2);
            if (((Boolean) wZgCypW.getValue()).booleanValue() || ((List) wZgCypW2.getValue()).isEmpty()) {
                d1j8kzvblVar = a9wpCYS2.v1apS();
                if (d1j8kzvblVar != null) {
                    x0RvCz = new X0RvCz(xxxbs8, Ads_z4, i, i2, 0);
                    d1j8kzvblVar.ul9uLJUM = x0RvCz;
                }
                return;
            }
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            tjvwl whjgU2 = kw71SC.whjgU(10.0f);
            String jSvze = clntcv2m.jSvze(((List) wZgCypW2.getValue()).size());
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(xxxbs8, whjgU2);
            long j = XcKdE5p6S.JDp16;
            xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(kYyJL6z, 1.0f, j, whjgU2);
            wiscaxPx wiscaxpx = new wiscaxPx(0);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = new p92iyYP(11);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG, false, null, wiscaxpx, (OeH2scV0n) NypfFTf, 11);
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(jSvze);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj) {
                NypfFTf2 = new kBLQA7O(jSvze, 22);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            xxxBs8 wZgCypW3 = MediaCodec_X5PRUel.wZgCypW(PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, true, (dLG4I) NypfFTf2), Ads_z4 ? 5.0f : 8.0f, Ads_z4 ? 3.0f : 5.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW3);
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
            EffectDef_vg0.QVd7WzeM(null, 13.0f, a9wpCYS2, 48, 1);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(Ag92vGOx1.f6rOkeW, 4.0f));
            PoseTrack_SOH0xex.whjgU(String.valueOf(((List) wZgCypW2.getValue()).size()), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            z3 = Ads_z4;
        } else {
            a9wpCYS2.VIhQS3();
            z3 = z2;
        }
        d1j8kzvblVar = a9wpCYS2.v1apS();
        if (d1j8kzvblVar != null) {
            x0RvCz = new X0RvCz(xxxbs8, z3, i, i2, 1);
            d1j8kzvblVar.ul9uLJUM = x0RvCz;
        }
    }

    public static final void OR3ZV9Ue(d5fsFvv1S d5fsfvv1s, float f, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, f, 1, 1, 4.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x010a, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r58.NypfFTf(), java.lang.Integer.valueOf(r9)) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0257, code lost:
    
        if (r14 == r7) goto L106;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(final p6aM5 p6am5, final long j, final List list, final Object obj, final dLG4I dlg4i, final long j2, final long j3, dLG4I dlg4i2, final dLG4I dlg4i3, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        dLG4I dlg4i4;
        boolean Ads_z;
        KJ6awnFR5 kJ6awnFR5;
        ss1 ss1Var;
        dLG4I dlg4i5 = dlg4i2;
        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
        dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
        dlg4i.getClass();
        dlg4i5.getClass();
        dlg4i3.getClass();
        a9wpCYS.tGbU5au(-1062871167);
        int i2 = i | (a9wpCYS.HFMOOd6dn(p6am5) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(obj) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j3) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i5) ? 8388608 : 4194304);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 38347923) != 38347922)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean z2 = p6am5 != null && p6am5.f6rOkeW;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8) {
                Ads_z = z2;
            } else {
                Ads_z = z2;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
            a9wpCYS.rinpGNjq6(145495628);
            String FVqNx = clntcv2m.FVqNx();
            int i3 = i2 & 29360128;
            boolean z3 = ((i2 & Token.DOT) == 32) | (i3 == 8388608);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (z3 || NypfFTf == ss1Var2) {
                NypfFTf = new wBMUm(dlg4i5, j, 8);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i6 = (dLG4I) NypfFTf;
            ss1 ss1Var3 = ss1Var2;
            int i4 = i3;
            int i5 = 3;
            boolean Ads_z4 = Ads_z;
            efpUr(FVqNx, Ads_z4, dlg4i6, null, a9wpCYS, 0, 8);
            if (!Ads_z4 || p6am5 == null) {
                dlg4i4 = dlg4i5;
                a9wpCYS.VqSO4Lt(false);
            } else {
                float f = 1.0f;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i5, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
                a9wpCYS.rinpGNjq6(1844131872);
                Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(wq66Q3m.LINEAR, clntcv2m.mbgbZey()), new DataModel_yluye(wq66Q3m.RADIAL, clntcv2m.MkA1Ef())).iterator();
                while (it.hasNext()) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
                    wq66Q3m wq66q3m = (wq66Q3m) yluyeVar.ADIKda;
                    String str = (String) yluyeVar.AAWjF6fH;
                    boolean z5 = p6am5.whjgU == wq66q3m;
                    Iterator it2 = it;
                    xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(new LayoutWeightElement(f, true), 30.0f), kw71SC.whjgU(6.0f)), z5 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, tkgrjv);
                    int i6 = i4;
                    boolean l844Z2 = (i6 == 8388608) | a9wpCYS.l844Z(wq66q3m.ordinal());
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (l844Z2) {
                        ss1Var = ss1Var3;
                    } else {
                        ss1Var = ss1Var3;
                    }
                    NypfFTf2 = new Q4tmNhX(dlg4i5, 26, wq66q3m);
                    a9wpCYS.IlzY9q(NypfFTf2);
                    xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR53);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH3);
                    PoseTrack_SOH0xex.whjgU(str, null, z5 ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, z5 ? ZSYDwg6.K9OlLG : ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262058);
                    a9wpCYS.VqSO4Lt(true);
                    dlg4i5 = dlg4i2;
                    i4 = i6;
                    djrprtrj = djrprtrj;
                    ag92vGOx1 = ag92vGOx1;
                    ss1Var3 = ss1Var;
                    it = it2;
                    f = 1.0f;
                }
                dJrprtRJ djrprtrj2 = djrprtrj;
                Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
                int i7 = i4;
                ss1 ss1Var4 = ss1Var3;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
                int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux3);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR54);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, f6rOkeW4);
                PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                    v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi8);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi9, hnbcH4);
                long j4 = p6am5.ezDzCv6;
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == ss1Var4) {
                    kJ6awnFR5 = kJ6awnFR54;
                    NypfFTf3 = new NDgmBkj(dlg4i3, 13);
                    a9wpCYS.IlzY9q(NypfFTf3);
                } else {
                    kJ6awnFR5 = kJ6awnFR54;
                }
                KJ6awnFR5 kJ6awnFR55 = kJ6awnFR5;
                ul9uLJUM(j4, (OeH2scV0n) NypfFTf3, false, 32.0f, a9wpCYS, 3072, 4);
                AAWjF6fH(p6am5, K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f, true), 18.0f), a9wpCYS, i2 & 14);
                long j5 = p6am5.ul9uLJUM;
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (NypfFTf4 == ss1Var4) {
                    NypfFTf4 = new NDgmBkj(dlg4i3, 14);
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                ul9uLJUM(j5, (OeH2scV0n) NypfFTf4, false, 32.0f, a9wpCYS, 3072, 4);
                xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx12, 32.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, tkgrjv);
                boolean z6 = i7 == 8388608;
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (z6 || NypfFTf5 == ss1Var4) {
                    dlg4i4 = dlg4i2;
                    NypfFTf5 = new NDgmBkj(dlg4i4, 15);
                    a9wpCYS.IlzY9q(NypfFTf5);
                } else {
                    dlg4i4 = dlg4i2;
                }
                xxxBs8 HFMOOd6dn3 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, null, (OeH2scV0n) NypfFTf5, 15);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                int hashCode5 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg5 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn3);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR55);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, yzolvGg5);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode5))) {
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS, hashCode5, b4nhmkOZi8);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi9, hnbcH5);
                PoseTrack_kDhNd.f6rOkeW(EffectDef_kkE67MZZm.K9OlLG(), clntcv2m.ZXQnn(), K1RHrz.wZgCypW(ag92vGOx12, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3456, 0);
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(true);
                EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j2, j3, null, 0, null, a9wpCYS, (i2 >> 6) & 65534, 224);
                a9wpCYS.VqSO4Lt(false);
            }
            a9wpCYS.VqSO4Lt(true);
        } else {
            dlg4i4 = dlg4i5;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final dLG4I dlg4i7 = dlg4i4;
            v1apS.ul9uLJUM = new HZG6iE9(j, list, obj, dlg4i, j2, j3, dlg4i7, dlg4i3, i) { // from class: xTWjj
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ Object ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ List QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(100663297);
                    EffectDef_a21.QVd7WzeM(p6aM5.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static String QsFrG(String str, String str2) {
        str.getClass();
        if (!FrFCZD.M2b6zB(str) && !FrFCZD.EdgpIq(str, ':') && !FrFCZD.M2b6zB(str2) && !FrFCZD.EdgpIq(str2, ':')) {
            return H6OWkXZ5h.rj2oTU("mat:", str, ":", str2);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final p6aM5 RJNeFuOXC(p6aM5 p6am5, String str, long j) {
        p6am5.getClass();
        return str.equals("gradStart") ? p6aM5.f6rOkeW(p6am5, false, null, j, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 507) : str.equals("gradEnd") ? p6aM5.f6rOkeW(p6am5, false, null, 0L, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 503) : p6am5;
    }

    public static final void UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS, dLG4I dlg4i, String str, String str2, boolean Ads_z) {
        boolean z2;
        Mh1YfN8t mh1YfN8t;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(265083810);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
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
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            int i3 = i2 & 14;
            PoseTrack_SOH0xex.whjgU(str, K1RHrz.rj2oTU(ag92vGOx1, 96.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, i3 | 25008, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            if (Ads_z) {
                z2 = false;
                mh1YfN8t = new Mh1YfN8t(9, 0, Token.FOR);
            } else {
                z2 = false;
                mh1YfN8t = Mh1YfN8t.l844Z;
            }
            Mh1YfN8t mh1YfN8t2 = mh1YfN8t;
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(new LayoutWeightElement(1.0f, true), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), 10.0f, 9.0f);
            boolean z3 = i3 == 4 ? true : z2;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z3 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new kBLQA7O(str, 19);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            ZQ9rhrD.whjgU(str2, dlg4i, PoseTrack_JJERC.f6rOkeW(wZgCypW, z2, (dLG4I) NypfFTf), false, k9asaxlaz, mh1YfN8t2, null, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS2, (14 & (i2 >> 3)) | 100859952, 24576, 48792);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new YMl85qf(str, str2, Ads_z, dlg4i, i, 1);
        }
    }

    public static final String UhKhm3qDn(kgYC8Hg kgyc8hg, clnTCv2M clntcv2m) {
        kgyc8hg.getClass();
        clntcv2m.getClass();
        int i = OXAJ3Ptv.f6rOkeW[kgyc8hg.ordinal()];
        if (i == 1) {
            return clntcv2m.v0e67C();
        }
        if (i == 2) {
            return clntcv2m.jH8C1Y2();
        }
        if (i == 3) {
            return clntcv2m.gmwDG8();
        }
        if (i == 4) {
            return clntcv2m.hO8gI();
        }
        if (i == 5) {
            return clntcv2m.E9Jdjt();
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static final long VIhQS3(List list, long j, long j2, float f, int i, int i2) {
        return A05T2PMh(f, j, j2, GXIrryl0.ezDzCv6(GXIrryl0.pCMOplmOO(((GXIrryl0) list.get(i)).f6rOkeW, ((GXIrryl0) list.get(i2)).f6rOkeW), 2.0f));
    }

    public static final void VqSO4Lt(String str, fGWhN fgwhn, boolean Ads_z, boolean z2, OeH2scV0n oeH2scV0n, vcdmTr vcdmtr, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-753320098);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(fgwhn) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024;
        }
        int i3 = i2 | (a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192) | (a9wpCYS.ADIKda(vcdmtr) ? 131072 : Parser.ARGC_LIMIT);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 74899) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(fgwhn.whjgU);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(PoseTrack_HQZUzW.efpUr(fgwhn.ezDzCv6));
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(PoseTrack_HQZUzW.efpUr(fgwhn.ul9uLJUM));
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == ss1Var) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(PoseTrack_HQZUzW.efpUr(fgwhn.l844Z));
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf4;
            EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(1900305318, new jxkiy26d(vcdmtr, fgwhn, bcoboemnl, bcoboemnl2, bcoboemnl3, bcoboemnl4, clntcv2m, 3), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-1896105176, new CxhWm2f8(oeH2scV0n, clntcv2m, 9, Ads_b), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-1397548374, new PoseTrack_skLZXB(str, 11), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-1148269973, new PoseTrack_GxEWLn7Ce(Ads_z, clntcv2m, z2, bcoboemnl, bcoboemnl2, bcoboemnl3, bcoboemnl4), a9wpCYS), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, ((i3 >> 12) & 14) | 102435888, 0, 16020);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HmSLSq6(str, fgwhn, Ads_z, z2, oeH2scV0n, vcdmtr, i);
        }
    }

    public static final void WfEYtijf(IpEYJvcJe ipEYJvcJe, fREUByvd freubyvd) {
        AccessibilityNodeInfo accessibilityNodeInfo = ipEYJvcJe.f6rOkeW;
        Object HFMOOd6dn2 = freubyvd.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.UgSSdblux);
        if (HFMOOd6dn2 == null) {
            HFMOOd6dn2 = null;
        }
        K2q3qMlVs k2q3qMlVs = (K2q3qMlVs) HFMOOd6dn2;
        if (k2q3qMlVs != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(k2q3qMlVs.f6rOkeW, k2q3qMlVs.whjgU, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object HFMOOd6dn3 = freubyvd.QVd7WzeM().ADIKda.HFMOOd6dn(bY4lO.l844Z);
        if ((HFMOOd6dn3 != null ? HFMOOd6dn3 : null) != null) {
            List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, freubyvd);
            int size = AAWjF6fH2.size();
            for (int i = 0; i < size; i++) {
                fREUByvd freubyvd2 = (fREUByvd) AAWjF6fH2.get(i);
                if (freubyvd2.QVd7WzeM().ADIKda.ezDzCv6(bY4lO.j8bBm6Bc)) {
                    arrayList.add(freubyvd2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean BeCsUfuE = BeCsUfuE(arrayList);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(BeCsUfuE ? 1 : arrayList.size(), BeCsUfuE ? arrayList.size() : 1, false, 0));
    }

    public static final void YjE2wtb2(d5fsFvv1S d5fsfvv1s, float f, float f2) {
        OR3ZV9Ue(d5fsfvv1s, 2.0f, new CjvSq788t(f, f2, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void efpUr(String str, boolean Ads_z, dLG4I dlg4i, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        HZG6iE9 hZG6iE92;
        HZG6iE9 hZG6iE93;
        d1j8kzvbl v1apS;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(656489293);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            hZG6iE92 = hZG6iE9;
            i3 |= a9wpCYS2.ADIKda(hZG6iE92) ? 2048 : 1024;
            byte Ads_b = 0;
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
                a9wpCYS2.VIhQS3();
                hZG6iE93 = hZG6iE92;
            } else {
                HZG6iE9 hZG6iE94 = i4 != 0 ? null : hZG6iE92;
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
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
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                int i5 = i3;
                long j = XcKdE5p6S.nxY6Wnl;
                HZG6iE9 hZG6iE95 = hZG6iE94;
                PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), j, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i5 & 14) | 1597824, 0, 262056);
                if (hZG6iE95 == null) {
                    a9wpCYS.rinpGNjq6(-1951606064);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(-755691695);
                    v9PYFr2V.O6GpiiET((i5 >> 9) & 14, hZG6iE95, a9wpCYS, false);
                }
                int i6 = i5 >> 3;
                androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(Ads_z, dlg4i, K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f), false, PoseTrack_HQZUzW.K9OlLG(ThemeColorManager.getOnAccentComposeColor(), XcKdE5p6S.LjzdkTaiR, j, XcKdE5p6S.qLct9R1Ik, 0L, a9wpCYS, 65484), a9wpCYS, (i6 & 14) | 384 | (i6 & Token.DOT), 88);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                hZG6iE93 = hZG6iE95;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new QhjG8(str, Ads_z, dlg4i, hZG6iE93, i, i2, 1);
                return;
            }
            return;
        }
        hZG6iE92 = hZG6iE9;
        byte b2 = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) == 1170)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void ezDzCv6(final String str, final long j, final dLG4I dlg4i, final List list, final dLG4I dlg4i2, final dLG4I dlg4i3, final dLG4I dlg4i4, boolean Ads_z, String str2, final String str3, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        boolean z2;
        int i3;
        String str4;
        int i4;
        final boolean z3;
        PoseTrack_A9wpCYS a9wpCYS2;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        str.getClass();
        dlg4i.getClass();
        list.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        dlg4i4.getClass();
        a9wpCYS3.tGbU5au(1993316052);
        int i5 = i | (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS3.UgSSdblux(j) ? 32 : 16) | (a9wpCYS3.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS3.ADIKda(list) ? 2048 : 1024) | (a9wpCYS3.ADIKda(dlg4i2) ? 16384 : 8192) | (a9wpCYS3.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS3.ADIKda(dlg4i4) ? 1048576 : 524288);
        int i6 = i2 & Token.CATCH;
        if (i6 != 0) {
            i3 = i5 | 12582912;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i3 = i5 | (a9wpCYS3.pCMOplmOO(z2) ? 8388608 : 4194304);
        }
        int i7 = i2 & 256;
        if (i7 != 0) {
            i4 = i3 | 100663296;
            str4 = str2;
        } else {
            str4 = str2;
            i4 = i3 | (a9wpCYS3.HFMOOd6dn(str4) ? 67108864 : 33554432);
        }
        if ((i & 805306368) == 0) {
            i4 |= a9wpCYS3.HFMOOd6dn(str3) ? 536870912 : 268435456;
        }
        byte Ads_b = 0;
        if (a9wpCYS3.EdgpIq(i4 & 1, (i4 & 306783379) != 306783378)) {
            a9wpCYS3.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS3.YjE2wtb2()) {
                if (i6 != 0) {
                    z2 = false;
                }
                if (i7 != 0) {
                    str4 = null;
                }
            } else {
                a9wpCYS3.VIhQS3();
            }
            boolean Ads_z4 = z2;
            String str5 = str4;
            a9wpCYS3.qLct9R1Ik();
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS3, 6);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
            int Ads_i8 = 0;
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i4 & 14) | 1597824, 0, 262058);
            if (str5 != null) {
                a9wpCYS.rinpGNjq6(554551959);
                PoseTrack_SOH0xex.whjgU(str5, null, XcKdE5p6S.rDKpR1, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i4 >> 24) & 14) | 24960, 0, 262122);
                str4 = str5;
                a9wpCYS2 = a9wpCYS;
            } else {
                a9wpCYS2 = a9wpCYS;
                str4 = str5;
                a9wpCYS2.rinpGNjq6(549840548);
            }
            a9wpCYS2.VqSO4Lt(false);
            List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new zFgK768Tb(str3, str, j, Ads_z4, false, 48));
            boolean z5 = (i4 & 896) == 256;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (z5 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new wMi0ucE(dlg4i, Ads_i8);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            a9wpCYS3 = a9wpCYS2;
            AudioDecodeAAC_Merged.QVd7WzeM(LjzdkTaiR, (HZG6iE9) NypfFTf, list, dlg4i2, dlg4i3, dlg4i4, null, a9wpCYS3, (i4 >> 3) & 524160);
            a9wpCYS3.VqSO4Lt(true);
            z3 = Ads_z4;
        } else {
            a9wpCYS3.VIhQS3();
            z3 = z2;
        }
        final String str6 = str4;
        d1j8kzvbl v1apS = a9wpCYS3.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: hH4Dxe
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    EffectDef_a21.ezDzCv6(str, j, dlg4i, list, dlg4i2, dlg4i3, dlg4i4, z3, str6, str3, (PoseTrack_A9wpCYS) obj, YjE2wtb2, i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void f6rOkeW(PKZt48 pKZt48, String str, xxxBs8 xxxbs8, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-24355310);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024);
        byte Ads_b = 0;
        int i3 = 1;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(xxxbs8, 1.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 6.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(i3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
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
            PoseTrack_SOH0xex.whjgU("+", null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597830, 0, 262058);
            PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 14.0f), FLGa5.l844Z, a9wpCYS, (i2 & 14) | 3504, 0);
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.LyrUgTu, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i2 >> 3) & 14) | 28032, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(pKZt48, str, xxxbs8, oeH2scV0n, i, 14);
        }
    }

    public static final Object j8bBm6Bc(XNqlM46 xNqlM46, HZG6iE9 hZG6iE9, Skjdi skjdi) {
        Object SVzd8 = ((PoseTrack_QktTpJUK) xNqlM46).SVzd8(new uzSc443m(skjdi.getContext(), hZG6iE9, null, 0), skjdi);
        return SVzd8 == cHVQD.ADIKda ? SVzd8 : RHta768t.f6rOkeW;
    }

    public static final String jFnKp(clnTCv2M clntcv2m, String str) {
        clntcv2m.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -1535669580) {
            if (hashCode != -891980232) {
                if (hashCode == 279952301 && str.equals("gradEnd")) {
                    return clntcv2m.OtUlsKHA();
                }
            } else if (str.equals("stroke")) {
                return clntcv2m.NE6sl2Ec();
            }
        } else if (str.equals("gradStart")) {
            return clntcv2m.nxVUxUxp();
        }
        return clntcv2m.iypDQvy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void kYyJL6z(final WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        final GkvO8DQb gkvO8DQb2;
        final int i3;
        DataModel_yluye yluyeVar;
        Object obj;
        final OeH2scV0n oeH2scV0n;
        Object obj2;
        final boolean Ads_z;
        eCD0vO1o ecd0vo1o;
        Object obj3;
        eCD0vO1o ecd0vo1o2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(647743540);
        final int i4 = 2;
        final int i5 = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS2.HFMOOd6dn(wcEWMG) : a9wpCYS2.ADIKda(wcEWMG) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(gkvO8DQb) ? 32 : 16;
        }
        final byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            yGGlq ygglq = (yGGlq) gkvO8DQb.ul9uLJUM.getValue();
            if (ygglq == null) {
                d1j8kzvbl v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj4, Object obj5) {
                            int i6 = Ads_b;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i7 = i;
                            GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                            WcEWMG wcEWMG2 = wcEWMG;
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj4;
                            ((Integer) obj5).intValue();
                            switch (i6) {
                                case 0:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                                case 1:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                                case 2:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                                case 3:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                                case 4:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                                default:
                                    EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn2 = ((i2 & 14) == 4 || ((i2 & 8) != 0 && a9wpCYS2.HFMOOd6dn(wcEWMG))) | a9wpCYS2.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj4 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj4) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            final AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            boolean ADIKda2 = a9wpCYS2.ADIKda(gkvO8DQb);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj4) {
                NypfFTf2 = new fwjMbrFke(gkvO8DQb, Ads_b);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf2;
            fGWhN fgwhn = null;
            if (ygglq instanceof ipaM6mWzb) {
                a9wpCYS2.rinpGNjq6(-359941827);
                ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        break;
                    }
                    Object next = l3yuamda6.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, ((ipaM6mWzb) ygglq).f6rOkeW)) {
                        fgwhn = next;
                        break;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) fgwhn;
                if (wrzndvw == null) {
                    a9wpCYS2.rinpGNjq6(-359880664);
                    HFMOOd6dn(gkvO8DQb, ygglq, a9wpCYS2, (i2 >> 3) & 14);
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.VqSO4Lt(false);
                    d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
                    if (v1apS2 != null) {
                        v1apS2.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj42, Object obj5) {
                                int i6 = i4;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i7 = i;
                                GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                                WcEWMG wcEWMG2 = wcEWMG;
                                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj42;
                                ((Integer) obj5).intValue();
                                switch (i6) {
                                    case 0:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                    case 1:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                    case 2:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                    case 3:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                    case 4:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                    default:
                                        EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        return;
                    }
                    return;
                }
                a9wpCYS2.rinpGNjq6(-288705423);
                a9wpCYS2.VqSO4Lt(false);
                a9wpCYS2.QsFrG(-288701609, ygglq);
                String OgsYTs = clntcv2m.OgsYTs();
                adiWBdA.getClass();
                fGWhN fgwhn2 = new fGWhN("new", AdiWBdA.pCMOplmOO(wrzndvw, clntcv2m), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 252);
                boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2) | a9wpCYS2.ADIKda(adiWBdA) | a9wpCYS2.ADIKda(wrzndvw) | a9wpCYS2.ADIKda(clntcv2m);
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf3 == obj4) {
                    h2j4Ma h2j4ma = new h2j4Ma(oeH2scV0n2, adiWBdA, wrzndvw, clntcv2m, 2);
                    a9wpCYS2.IlzY9q(h2j4ma);
                    NypfFTf3 = h2j4ma;
                }
                VqSO4Lt(OgsYTs, fgwhn2, true, true, oeH2scV0n2, (vcdmTr) NypfFTf3, a9wpCYS2, 3456);
                a9wpCYS2.VqSO4Lt(false);
                a9wpCYS2.VqSO4Lt(false);
                gkvO8DQb2 = gkvO8DQb;
                i3 = i;
            } else {
                final int i6 = 3;
                boolean z2 = ygglq instanceof IbWiuF7;
                if (z2 || (ygglq instanceof GLV8770M)) {
                    a9wpCYS2.rinpGNjq6(-359227525);
                    if (z2) {
                        IbWiuF7 ibWiuF7 = (IbWiuF7) ygglq;
                        yluyeVar = new DataModel_yluye(ibWiuF7.f6rOkeW, ibWiuF7.whjgU);
                    } else {
                        if (!(ygglq instanceof GLV8770M)) {
                            a9wpCYS2.VqSO4Lt(false);
                            d1j8kzvbl v1apS3 = a9wpCYS2.v1apS();
                            if (v1apS3 != null) {
                                v1apS3.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                                    @Override // defpackage.HZG6iE9
                                    public final Object invoke(Object obj42, Object obj5) {
                                        int i62 = i6;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        int i7 = i;
                                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                                        WcEWMG wcEWMG2 = wcEWMG;
                                        PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj42;
                                        ((Integer) obj5).intValue();
                                        switch (i62) {
                                            case 0:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                            case 1:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                            case 2:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                            case 3:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                            case 4:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                            default:
                                                EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        GLV8770M glv8770m = (GLV8770M) ygglq;
                        yluyeVar = new DataModel_yluye(glv8770m.f6rOkeW, glv8770m.whjgU);
                    }
                    final String str = (String) yluyeVar.ADIKda;
                    final String str2 = (String) yluyeVar.AAWjF6fH;
                    ListIterator listIterator2 = wcEWMG.f6rOkeW.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                        if (!l3yuamda62.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = l3yuamda62.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                                break;
                            }
                        }
                    }
                    wrznDVW wrzndvw2 = (wrznDVW) obj;
                    if (wrzndvw2 != null && (ecd0vo1o = wrzndvw2.VqSO4Lt) != null) {
                        fgwhn = ecd0vo1o.ezDzCv6(str2);
                    }
                    fGWhN fgwhn3 = fgwhn;
                    if (fgwhn3 == null) {
                        a9wpCYS2.rinpGNjq6(-358924376);
                        HFMOOd6dn(gkvO8DQb, ygglq, a9wpCYS2, (i2 >> 3) & 14);
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(false);
                        d1j8kzvbl v1apS4 = a9wpCYS2.v1apS();
                        if (v1apS4 != null) {
                            v1apS4.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj42, Object obj5) {
                                    int i62 = i5;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    int i7 = i;
                                    GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                                    WcEWMG wcEWMG2 = wcEWMG;
                                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj42;
                                    ((Integer) obj5).intValue();
                                    switch (i62) {
                                        case 0:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                        case 1:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                        case 2:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                        case 3:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                        case 4:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                        default:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i7 | 1));
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    gkvO8DQb2 = gkvO8DQb;
                    i3 = i;
                    a9wpCYS2.rinpGNjq6(-288675009);
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.QsFrG(-288669050, ygglq);
                    String Eubmlj9pJ = z2 ? clntcv2m.Eubmlj9pJ() : clntcv2m.QvjT5ll();
                    boolean z3 = !z2;
                    boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2) | a9wpCYS2.pCMOplmOO(z2) | a9wpCYS2.ADIKda(adiWBdA) | a9wpCYS2.HFMOOd6dn(str) | a9wpCYS2.HFMOOd6dn(str2);
                    Object NypfFTf4 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn4 || NypfFTf4 == obj4) {
                        oeH2scV0n = oeH2scV0n2;
                        Ads_z = z2;
                        obj2 = new vcdmTr() { // from class: kag9qBp0Z
                            @Override // defpackage.vcdmTr
                            public final Object l844Z(Object obj5, Object obj6, Object obj7, Object obj8) {
                                String str3 = (String) obj5;
                                final float floatValue = ((Float) obj6).floatValue();
                                final float floatValue2 = ((Float) obj7).floatValue();
                                final float floatValue3 = ((Float) obj8).floatValue();
                                str3.getClass();
                                OeH2scV0n.this.f6rOkeW();
                                boolean Ads_z4 = Ads_z;
                                final AdiWBdA adiWBdA2 = adiWBdA;
                                String str4 = str;
                                String str5 = str2;
                                if (Ads_z4) {
                                    adiWBdA2.getClass();
                                    str4.getClass();
                                    str5.getClass();
                                    adiWBdA2.whjgU(str4, str5, new Graphics_HFC7p(adiWBdA2, 8, str3));
                                } else {
                                    adiWBdA2.getClass();
                                    str4.getClass();
                                    str5.getClass();
                                    adiWBdA2.whjgU(str4, str5, new dLG4I() { // from class: IaPiD74
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj9) {
                                            fGWhN fgwhn4 = (fGWhN) obj9;
                                            fgwhn4.getClass();
                                            fGWhN f6rOkeW2 = fGWhN.f6rOkeW(fgwhn4, null, floatValue, floatValue2, floatValue3, null, null, null, 227);
                                            String str6 = fgwhn4.whjgU;
                                            AdiWBdA.this.getClass();
                                            return AdiWBdA.AAWjF6fH(f6rOkeW2, str6);
                                        }
                                    });
                                }
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS2.IlzY9q(obj2);
                    } else {
                        obj2 = NypfFTf4;
                        oeH2scV0n = oeH2scV0n2;
                        Ads_z = z2;
                    }
                    VqSO4Lt(Eubmlj9pJ, fgwhn3, Ads_z, z3, oeH2scV0n, (vcdmTr) obj2, a9wpCYS2, 0);
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    if (!(ygglq instanceof m4qo7DR)) {
                        throw lwH0w.UgSSdblux(-288705045, a9wpCYS2, false);
                    }
                    a9wpCYS2.rinpGNjq6(-358191226);
                    ListIterator listIterator3 = wcEWMG.f6rOkeW.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                        if (!l3yuamda63.hasNext()) {
                            obj3 = null;
                            break;
                        } else {
                            obj3 = l3yuamda63.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, ((m4qo7DR) ygglq).f6rOkeW)) {
                                break;
                            }
                        }
                    }
                    wrznDVW wrzndvw3 = (wrznDVW) obj3;
                    if (wrzndvw3 != null && (ecd0vo1o2 = wrzndvw3.VqSO4Lt) != null) {
                        fgwhn = ecd0vo1o2.ezDzCv6(((m4qo7DR) ygglq).whjgU);
                    }
                    fGWhN fgwhn4 = fgwhn;
                    if (fgwhn4 == null) {
                        a9wpCYS2.rinpGNjq6(-358109944);
                        HFMOOd6dn(gkvO8DQb, ygglq, a9wpCYS2, (i2 >> 3) & 14);
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(false);
                        d1j8kzvbl v1apS5 = a9wpCYS2.v1apS();
                        if (v1apS5 != null) {
                            final int i7 = 5;
                            v1apS5.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                                @Override // defpackage.HZG6iE9
                                public final Object invoke(Object obj42, Object obj5) {
                                    int i62 = i7;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    int i72 = i;
                                    GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                                    WcEWMG wcEWMG2 = wcEWMG;
                                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj42;
                                    ((Integer) obj5).intValue();
                                    switch (i62) {
                                        case 0:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                        case 1:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                        case 2:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                        case 3:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                        case 4:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                        default:
                                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    a9wpCYS2.rinpGNjq6(-288649171);
                    a9wpCYS2.VqSO4Lt(false);
                    EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n2, EffectDef_ahYTF0COw.ABtCvv(-676623684, new Graphics_bERKTYS2P(oeH2scV0n2, adiWBdA, ygglq, clntcv2m, 16), a9wpCYS2), null, EffectDef_ahYTF0COw.ABtCvv(-250069186, new CxhWm2f8(oeH2scV0n2, clntcv2m, 10, Ads_b), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(176485312, new EffectDef_ZiYWu(11, clntcv2m), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(-1757721087, new anaFe(clntcv2m, fgwhn4, Ads_b), a9wpCYS2), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102435888, 0, 16020);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                    gkvO8DQb2 = gkvO8DQb;
                    i3 = i;
                }
            }
        } else {
            gkvO8DQb2 = gkvO8DQb;
            i3 = i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS6 = a9wpCYS2.v1apS();
        if (v1apS6 != null) {
            final int Ads_i8 = 1;
            v1apS6.ul9uLJUM = new HZG6iE9() { // from class: azthn4hA
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj42, Object obj5) {
                    int i62 = Ads_i8;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i72 = i3;
                    GkvO8DQb gkvO8DQb3 = gkvO8DQb2;
                    WcEWMG wcEWMG2 = wcEWMG;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj42;
                    ((Integer) obj5).intValue();
                    switch (i62) {
                        case 0:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                        case 1:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                        case 2:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                        case 3:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                        case 4:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                        default:
                            EffectDef_a21.kYyJL6z(wcEWMG2, gkvO8DQb3, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(i72 | 1));
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    public static final void krCyMP(umLoksz umloksz, z30 z30Var, HZG6iE9 hZG6iE9) {
        umloksz.getClass();
        z30Var.getClass();
        S0zrp61M s0zrp61M = new S0zrp61M(z30Var, hZG6iE9, null, 21);
        wSDr76aBL xlf9p6c5u = new xlF9P6c5u(EffectDef_kg2B870dM.u7AVZt5(umloksz, eNIMli.ADIKda), true);
        xlf9p6c5u.nATouEU(Pi26iq7t.ETXmI, xlf9p6c5u, s0zrp61M);
    }

    public static final void l844Z(FfwSpBk ffwSpBk, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        xxxBs8 ezDzCv62;
        a9wpCYS.tGbU5au(2080741862);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(ffwSpBk) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        int i4 = 1;
        int i5 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            a9wpCYS.rinpGNjq6(-1881943916);
            if (ffwSpBk.AAWjF6fH()) {
                Skjdi skjdi = null;
                ezDzCv62 = androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.ezDzCv6(androidx.compose.foundation.text.contextmenu.modifier.MediaCodec_X5PRUel.whjgU(new inlxaV(ffwSpBk, skjdi, i5)), ffwSpBk.kYyJL6z, new inlxaV(ffwSpBk, skjdi, i4), new QlyeMVX8a(ffwSpBk, skjdi, i5), new RIdNLSu(ffwSpBk, i3));
            } else {
                ezDzCv62 = Ag92vGOx1.f6rOkeW;
            }
            EffectDef_Vc02bE4.whjgU(ezDzCv62, i5TUgJER, a9wpCYS, i2 & Token.DOT);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(ffwSpBk, i5TUgJER, i, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:10:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object lfEweIeJ(IGCTEN igcten, gLc475y7 glc475y7, NiMjmtpSR niMjmtpSR) {
        Dn8iYBUF dn8iYBUF;
        int i;
        cHVQD chvqd;
        int size;
        int i2;
        if (niMjmtpSR instanceof Dn8iYBUF) {
            dn8iYBUF = (Dn8iYBUF) niMjmtpSR;
            int i3 = dn8iYBUF.ETXmI;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dn8iYBUF.ETXmI = i3 - Integer.MIN_VALUE;
                Object obj = dn8iYBUF.QVd7WzeM;
                i = dn8iYBUF.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    List list = igcten.LyrUgTu.wG8XtF.f6rOkeW;
                    int size2 = list.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (((NwW454) list.get(i4)).ul9uLJUM) {
                            dn8iYBUF.ADIKda = igcten;
                            dn8iYBUF.AAWjF6fH = glc475y7;
                            dn8iYBUF.ETXmI = 1;
                            obj = igcten.whjgU(glc475y7, dn8iYBUF);
                            chvqd = cHVQD.ADIKda;
                            if (obj == chvqd) {
                            }
                            List list2 = ((X2nRp) obj).f6rOkeW;
                            size = list2.size();
                            i2 = 0;
                            while (i2 < size) {
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }
                    return RHta768t.f6rOkeW;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gLc475y7 glc475y72 = dn8iYBUF.AAWjF6fH;
                IGCTEN igcten2 = dn8iYBUF.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                glc475y7 = glc475y72;
                igcten = igcten2;
                List list22 = ((X2nRp) obj).f6rOkeW;
                size = list22.size();
                i2 = 0;
                while (i2 < size) {
                    if (((NwW454) list22.get(i2)).ul9uLJUM) {
                        dn8iYBUF.ADIKda = igcten;
                        dn8iYBUF.AAWjF6fH = glc475y7;
                        dn8iYBUF.ETXmI = 1;
                        obj = igcten.whjgU(glc475y7, dn8iYBUF);
                        chvqd = cHVQD.ADIKda;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                        List list222 = ((X2nRp) obj).f6rOkeW;
                        size = list222.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                    } else {
                        i2++;
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }
        dn8iYBUF = new Dn8iYBUF(niMjmtpSR);
        Object obj2 = dn8iYBUF.QVd7WzeM;
        i = dn8iYBUF.ETXmI;
        if (i != 0) {
        }
    }

    public static final Long nATouEU(p6aM5 p6am5, String str) {
        p6am5.getClass();
        if (str.equals("gradStart")) {
            return Long.valueOf(p6am5.ezDzCv6);
        }
        if (str.equals("gradEnd")) {
            return Long.valueOf(p6am5.ul9uLJUM);
        }
        return null;
    }

    public static final boolean nRQYckxJL(Map map, dLG4I dlg4i, xIoW1C xiow1c, ixiNe ixine, List list, dLG4I dlg4i2, long j, wrznDVW wrzndvw) {
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        m9fuUr m9fuur2 = m9fuur;
        W6rmK8c w6rmK8c = (W6rmK8c) dlg4i.invoke(wrzndvw);
        if (w6rmK8c == null) {
            w6rmK8c = EffectDef_p54LN8d.ABtCvv(wrzndvw, m9fuur2, xiow1c.f6rOkeW, xiow1c.whjgU, ixine, list, (ngElQn) dlg4i2.invoke(wrzndvw));
        }
        return w6rmK8c != null && w6rmK8c.f6rOkeW(j);
    }

    public static final void nccOKIk2y(int i, int i2, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z, boolean z2) {
        boolean z3;
        int i3;
        boolean Ads_z4;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1622373320);
        int i4 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z3 = z2;
        } else {
            z3 = z2;
            i3 = i4 | (a9wpCYS.pCMOplmOO(z3) ? 256 : Token.CATCH);
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z5 = i5 != 0 ? true : z3;
            long onAccentComposeColor = !z5 ? XcKdE5p6S.NypfFTf : Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.IexGxNR;
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(Ag92vGOx1.f6rOkeW, 28.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), (Ads_z && z5) ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), z5, null, null, oeH2scV0n, 14);
            boolean z6 = z5;
            int i6 = i3 & 14;
            boolean z7 = i6 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z7 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new kBLQA7O(str, 18);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, onAccentComposeColor, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, i6 | 1597440, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
            Ads_z4 = z6;
        } else {
            a9wpCYS.VIhQS3();
            Ads_z4 = z3;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new U7wxjT2(str, Ads_z, Ads_z4, oeH2scV0n, i, i2);
        }
    }

    public static final void nxY6Wnl(d5fsFvv1S d5fsfvv1s, int i, dLG4I dlg4i) {
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        int i2 = eYdkT.f6rOkeW;
        oL8HshFc ol8hshfc = new oL8HshFc();
        dlg4i.invoke(ol8hshfc);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, i, t6lqm57d, 1.0f, null, TimelineKeyframeEngine.ezDzCv6, 0, 0, 4.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(final List list, final LinkedHashMap linkedHashMap, final Set set, final float f, final long j, final xIoW1C xiow1c, ixiNe ixine, dLG4I dlg4i, final dLG4I dlg4i2, final Set set2, final dLG4I dlg4i3, final HZG6iE9 hZG6iE9, final GDlMcAC gDlMcAC, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final dLG4I dlg4i4, final OeH2scV0n oeH2scV0n, final vcdmTr vcdmtr, final xxxBs8 xxxbs8, HZG6iE9 hZG6iE94, final dLG4I dlg4i5, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        PoseTrack_I5TUgJER i5TUgJER2;
        final ixiNe ixine2;
        final dLG4I dlg4i6;
        final HZG6iE9 hZG6iE95;
        d1j8kzvbl v1apS;
        dLG4I dlg4i7;
        HZG6iE9 hZG6iE96;
        Object obj;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        bcOBOeMNL bcoboemnl8;
        bcOBOeMNL bcoboemnl9;
        bcOBOeMNL bcoboemnl10;
        bcOBOeMNL bcoboemnl11;
        bcOBOeMNL bcoboemnl12;
        bcOBOeMNL bcoboemnl13;
        Object obj2;
        ptLakm ptlakm;
        bcOBOeMNL bcoboemnl14;
        boolean HFMOOd6dn2;
        Object NypfFTf;
        int hashCode;
        dlg4i3.getClass();
        hZG6iE9.getClass();
        gDlMcAC.getClass();
        hZG6iE92.getClass();
        hZG6iE93.getClass();
        dlg4i4.getClass();
        a9wpCYS.tGbU5au(170465749);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(linkedHashMap) ? 32 : 16;
        }
        int i10 = i4;
        int i11 = i & 384;
        int i12 = Token.CATCH;
        if (i11 == 0) {
            i5 = i10 | (a9wpCYS.ADIKda(set) ? 256 : 128);
        } else {
            i5 = i10;
        }
        int i13 = i5;
        if ((i & 3072) == 0) {
            i13 |= a9wpCYS.ul9uLJUM(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i13 |= a9wpCYS.UgSSdblux(j) ? 16384 : 8192;
        }
        int i14 = i & 196608;
        int i15 = Parser.ARGC_LIMIT;
        if (i14 == 0) {
            i13 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 131072 : 65536;
        }
        int i16 = i3 & 64;
        if (i16 != 0) {
            i13 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i6 = 196608;
            i13 |= a9wpCYS.HFMOOd6dn(ixine) ? 1048576 : 524288;
            i7 = i3 & Token.CATCH;
            if (i7 == 0) {
                i13 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i13 |= a9wpCYS.ADIKda(dlg4i) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i13 |= a9wpCYS.ADIKda(dlg4i2) ? 67108864 : 33554432;
            }
            if ((i & 805306368) == 0) {
                i13 |= a9wpCYS.ADIKda(set2) ? 536870912 : 268435456;
            }
            if ((i2 & 6) != 0) {
                Ads_i8 = i2 | (a9wpCYS.ADIKda(dlg4i3) ? 4 : 2);
            } else {
                Ads_i8 = i2;
            }
            if ((i2 & 48) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (a9wpCYS.ADIKda(gDlMcAC)) {
                    i12 = 256;
                }
                Ads_i8 |= i12;
            }
            if ((i2 & 3072) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(hZG6iE92) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(hZG6iE93) ? 16384 : 8192;
            }
            if ((i2 & i6) == 0) {
                if (a9wpCYS.ADIKda(dlg4i4)) {
                    i15 = 131072;
                }
                Ads_i8 |= i15;
            }
            if ((i2 & 1572864) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(oeH2scV0n) ? 1048576 : 524288;
            }
            if ((i2 & 12582912) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(vcdmtr) ? 8388608 : 4194304;
            }
            if ((i2 & 100663296) == 0) {
                Ads_i8 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432;
            }
            UI_i9 = i3 & 524288;
            if (UI_i9 == 0) {
                Ads_i8 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                Ads_i8 |= a9wpCYS.ADIKda(hZG6iE94) ? 536870912 : 268435456;
            }
            if (a9wpCYS.EdgpIq(i13 & 1, ((i13 & 306783379) != 306783378 && (Ads_i8 & 306783379) == 306783378 && (('0' | (a9wpCYS.ADIKda(dlg4i5) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
                i5TUgJER2 = i5TUgJER;
                a9wpCYS.VIhQS3();
                ixine2 = ixine;
                dlg4i6 = dlg4i;
                hZG6iE95 = hZG6iE94;
            } else {
                ixiNe ixine3 = i16 != 0 ? ixiNe.ADIKda : ixine;
                Object obj3 = FIgRr.f6rOkeW;
                if (i7 != 0) {
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == obj3) {
                        NypfFTf2 = H7oSE.AAWjF6fH;
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    dlg4i7 = (dLG4I) NypfFTf2;
                } else {
                    dlg4i7 = dlg4i;
                }
                if (UI_i9 != 0) {
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (NypfFTf3 == obj3) {
                        NypfFTf3 = new EffectDef_bnwYWoiN(5, (byte) 0);
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    hZG6iE96 = (HZG6iE9) NypfFTf3;
                } else {
                    hZG6iE96 = hZG6iE94;
                }
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                if (NypfFTf4 == obj3) {
                    NypfFTf4 = new ptLakm();
                    a9wpCYS.IlzY9q(NypfFTf4);
                }
                ptLakm ptlakm2 = (ptLakm) NypfFTf4;
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(list, a9wpCYS);
                bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(linkedHashMap, a9wpCYS);
                bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(set, a9wpCYS);
                bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(set2, a9wpCYS);
                bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
                bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f), a9wpCYS);
                bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j), a9wpCYS);
                bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(xiow1c, a9wpCYS);
                bcOBOeMNL nxY6Wnl9 = EffectDef_lpDEzQ097.nxY6Wnl(ixine3, a9wpCYS);
                ixiNe ixine4 = ixine3;
                bcOBOeMNL nxY6Wnl10 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i7, a9wpCYS);
                bcOBOeMNL nxY6Wnl11 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
                bcOBOeMNL nxY6Wnl12 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE96, a9wpCYS);
                HZG6iE9 hZG6iE97 = hZG6iE96;
                dLG4I dlg4i8 = dlg4i7;
                bcOBOeMNL nxY6Wnl13 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i5, a9wpCYS);
                bcOBOeMNL nxY6Wnl14 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i3, a9wpCYS);
                bcOBOeMNL nxY6Wnl15 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS);
                bcOBOeMNL nxY6Wnl16 = EffectDef_lpDEzQ097.nxY6Wnl(gDlMcAC, a9wpCYS);
                bcOBOeMNL nxY6Wnl17 = EffectDef_lpDEzQ097.nxY6Wnl(vcdmtr, a9wpCYS);
                bcOBOeMNL nxY6Wnl18 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE92, a9wpCYS);
                bcOBOeMNL nxY6Wnl19 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE93, a9wpCYS);
                bcOBOeMNL nxY6Wnl20 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i4, a9wpCYS);
                xxxBs8 l844Z2 = xxxbs8.l844Z(K1RHrz.ezDzCv6);
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl6) | a9wpCYS.HFMOOd6dn(nxY6Wnl8) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl7) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(nxY6Wnl9) | a9wpCYS.HFMOOd6dn(nxY6Wnl10) | a9wpCYS.HFMOOd6dn(nxY6Wnl11) | a9wpCYS.HFMOOd6dn(nxY6Wnl12) | a9wpCYS.HFMOOd6dn(nxY6Wnl13) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl14);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf5 == obj3) {
                    obj = obj3;
                    NypfFTf5 = new PoseTrack_MgjDHG(rIs4oPKOG, nxY6Wnl6, nxY6Wnl8, nxY6Wnl, nxY6Wnl2, nxY6Wnl7, nxY6Wnl9, nxY6Wnl10, nxY6Wnl11, nxY6Wnl12, nxY6Wnl13, nxY6Wnl4, nxY6Wnl5, nxY6Wnl14);
                    bcoboemnl = nxY6Wnl6;
                    bcoboemnl2 = nxY6Wnl8;
                    bcoboemnl3 = nxY6Wnl;
                    bcoboemnl4 = nxY6Wnl2;
                    bcoboemnl5 = nxY6Wnl7;
                    bcoboemnl6 = nxY6Wnl9;
                    bcoboemnl7 = nxY6Wnl10;
                    bcoboemnl8 = nxY6Wnl11;
                    bcoboemnl9 = nxY6Wnl12;
                    bcoboemnl10 = nxY6Wnl13;
                    bcoboemnl11 = nxY6Wnl4;
                    bcoboemnl12 = nxY6Wnl5;
                    bcoboemnl13 = nxY6Wnl14;
                    a9wpCYS.IlzY9q(NypfFTf5);
                } else {
                    bcoboemnl8 = nxY6Wnl11;
                    bcoboemnl = nxY6Wnl6;
                    obj = obj3;
                    bcoboemnl9 = nxY6Wnl12;
                    bcoboemnl10 = nxY6Wnl13;
                    bcoboemnl7 = nxY6Wnl10;
                    bcoboemnl13 = nxY6Wnl14;
                    bcoboemnl5 = nxY6Wnl7;
                    bcoboemnl3 = nxY6Wnl;
                    bcoboemnl6 = nxY6Wnl9;
                    bcoboemnl12 = nxY6Wnl5;
                    bcoboemnl2 = nxY6Wnl8;
                    bcoboemnl11 = nxY6Wnl4;
                    bcoboemnl4 = nxY6Wnl2;
                }
                bcOBOeMNL bcoboemnl15 = bcoboemnl12;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(l844Z2, rHta768t, (PointerInputEventHandler) NypfFTf5);
                bcOBOeMNL bcoboemnl16 = bcoboemnl;
                bcOBOeMNL bcoboemnl17 = bcoboemnl10;
                boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl10) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl5) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(bcoboemnl6) | a9wpCYS.HFMOOd6dn(bcoboemnl7) | a9wpCYS.HFMOOd6dn(bcoboemnl8) | a9wpCYS.HFMOOd6dn(bcoboemnl11) | a9wpCYS.HFMOOd6dn(bcoboemnl9) | a9wpCYS.HFMOOd6dn(bcoboemnl15);
                bcOBOeMNL bcoboemnl18 = bcoboemnl13;
                boolean HFMOOd6dn5 = HFMOOd6dn4 | a9wpCYS.HFMOOd6dn(bcoboemnl18) | a9wpCYS.HFMOOd6dn(nxY6Wnl15) | a9wpCYS.HFMOOd6dn(nxY6Wnl18) | a9wpCYS.HFMOOd6dn(nxY6Wnl17) | a9wpCYS.HFMOOd6dn(nxY6Wnl16);
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn5) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (NypfFTf6 != obj2) {
                        ptlakm = ptlakm2;
                        bcoboemnl14 = bcoboemnl16;
                        xxxBs8 f6rOkeW3 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW2, rHta768t, (PointerInputEventHandler) NypfFTf6);
                        HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl19) | a9wpCYS.HFMOOd6dn(bcoboemnl14) | a9wpCYS.HFMOOd6dn(nxY6Wnl20);
                        NypfFTf = a9wpCYS.NypfFTf();
                        if (!HFMOOd6dn2 || NypfFTf == obj2) {
                            NypfFTf = new PoseTrack_qIPpr0vD(ptlakm, nxY6Wnl19, bcoboemnl14, nxY6Wnl20);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        xxxBs8 f6rOkeW4 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW3, rHta768t, (PointerInputEventHandler) NypfFTf);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW4);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.tbvUv();
                        } else {
                            a9wpCYS.ETXmI(oeH2scV0n2);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                        i5TUgJER2 = i5TUgJER;
                        lwH0w.O6GpiiET(6, i5TUgJER2, a9wpCYS, true);
                        ixine2 = ixine4;
                        hZG6iE95 = hZG6iE97;
                        dlg4i6 = dlg4i8;
                    }
                }
                NypfFTf6 = new PoseTrack_wzKhri(rIs4oPKOG, ptlakm2, bcoboemnl16, bcoboemnl2, nxY6Wnl3, bcoboemnl3, bcoboemnl17, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl7, bcoboemnl8, bcoboemnl11, bcoboemnl9, bcoboemnl15, bcoboemnl18, nxY6Wnl15, nxY6Wnl18, nxY6Wnl17, nxY6Wnl16);
                ptlakm = ptlakm2;
                bcoboemnl14 = bcoboemnl16;
                a9wpCYS.IlzY9q(NypfFTf6);
                xxxBs8 f6rOkeW32 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW2, rHta768t, (PointerInputEventHandler) NypfFTf6);
                HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl19) | a9wpCYS.HFMOOd6dn(bcoboemnl14) | a9wpCYS.HFMOOd6dn(nxY6Wnl20);
                NypfFTf = a9wpCYS.NypfFTf();
                if (!HFMOOd6dn2) {
                }
                NypfFTf = new PoseTrack_qIPpr0vD(ptlakm, nxY6Wnl19, bcoboemnl14, nxY6Wnl20);
                a9wpCYS.IlzY9q(NypfFTf);
                xxxBs8 f6rOkeW42 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW32, rHta768t, (PointerInputEventHandler) NypfFTf);
                BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW42);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n22 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM22);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (!a9wpCYS.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH2);
                i5TUgJER2 = i5TUgJER;
                lwH0w.O6GpiiET(6, i5TUgJER2, a9wpCYS, true);
                ixine2 = ixine4;
                hZG6iE95 = hZG6iE97;
                dlg4i6 = dlg4i8;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                final PoseTrack_I5TUgJER i5TUgJER3 = i5TUgJER2;
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: hBiaxAnt
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                        EffectDef_a21.pCMOplmOO(list, linkedHashMap, set, f, j, xiow1c, ixine2, dlg4i6, dlg4i2, set2, dlg4i3, hZG6iE9, gDlMcAC, hZG6iE92, hZG6iE93, dlg4i4, oeH2scV0n, vcdmtr, xxxbs8, hZG6iE95, dlg4i5, i5TUgJER3, (PoseTrack_A9wpCYS) obj4, YjE2wtb2, YjE2wtb22, i3);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        i6 = 196608;
        i7 = i3 & Token.CATCH;
        if (i7 == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((i2 & i6) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        UI_i9 = i3 & 524288;
        if (UI_i9 == 0) {
        }
        if (a9wpCYS.EdgpIq(i13 & 1, ((i13 & 306783379) != 306783378 && (Ads_i8 & 306783379) == 306783378 && (('0' | (a9wpCYS.ADIKda(dlg4i5) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final float qLct9R1Ik(String str, float f) {
        Float YjE2wtb2 = HmzFimK.YjE2wtb2(T2AXuk0.vnhhF08tq(FrFCZD.KGq6Kc274(str).toString(), ',', '.'));
        if (YjE2wtb2 != null) {
            if (Math.abs(YjE2wtb2.floatValue()) > Float.MAX_VALUE) {
                YjE2wtb2 = null;
            }
            if (YjE2wtb2 != null) {
                return YjE2wtb2.floatValue();
            }
        }
        return f;
    }

    public static final List rDKpR1(Graphics_eUIIUBuip euiiubuip, int i, int i2, ArrayList arrayList, qBgseOMd qbgseomd, int i3, int i4, int i5, dLG4I dlg4i) {
        int i6;
        qBgseOMd qbgseomd2;
        long j;
        long j2;
        int i7;
        Object obj;
        int Ads_i8;
        if (euiiubuip == null || arrayList.isEmpty() || (i6 = qbgseomd.whjgU) == 0) {
            return iSrlW8ZYG.ADIKda;
        }
        int UI_i9 = -1;
        if (i2 - i < 0 || i6 == 0) {
            qbgseomd2 = kgfsA7SX.f6rOkeW;
        } else {
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i6);
            int i10 = rinpGNjq6.ADIKda;
            int i11 = rinpGNjq6.AAWjF6fH;
            int i12 = -1;
            if (i10 <= i11) {
                while (qbgseomd.ezDzCv6(i10) <= i) {
                    i12 = qbgseomd.ezDzCv6(i10);
                    if (i10 == i11) {
                        break;
                    }
                    i10++;
                }
            }
            if (i12 == -1) {
                qbgseomd2 = kgfsA7SX.f6rOkeW;
            } else {
                qBgseOMd qbgseomd3 = kgfsA7SX.f6rOkeW;
                qbgseomd2 = new qBgseOMd(1);
                qbgseomd2.f6rOkeW(i12);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj2 = arrayList.get(i13);
            int index = ((djDXJgNn) obj2).getIndex();
            int[] iArr = qbgseomd.f6rOkeW;
            int i14 = qbgseomd.whjgU;
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    break;
                }
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
                i15++;
            }
        }
        int[] iArr2 = qbgseomd2.f6rOkeW;
        int i16 = qbgseomd2.whjgU;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            int size2 = arrayList.size();
            int i19 = 0;
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    i19 = UI_i9;
                    break;
                }
                Object obj3 = arrayList.get(i20);
                i20++;
                if (((djDXJgNn) obj3).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            djDXJgNn djdxjgnn = i19 == UI_i9 ? (djDXJgNn) dlg4i.invoke(Integer.valueOf(i18)) : (djDXJgNn) arrayList.remove(i19);
            int ezDzCv62 = djdxjgnn.ezDzCv6();
            if (i19 == UI_i9) {
                j = 4294967295L;
                i7 = Integer.MIN_VALUE;
            } else {
                long ADIKda2 = djdxjgnn.ADIKda(0);
                if (djdxjgnn.UgSSdblux()) {
                    j = 4294967295L;
                    j2 = ADIKda2 & 4294967295L;
                } else {
                    j = 4294967295L;
                    j2 = ADIKda2 >> 32;
                }
                i7 = (int) j2;
            }
            int size3 = arrayList3.size();
            int DataModel_i21 = 0;
            while (true) {
                if (DataModel_i21 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(DataModel_i21);
                if (((djDXJgNn) obj).getIndex() != i18) {
                    break;
                }
                DataModel_i21++;
            }
            djDXJgNn djdxjgnn2 = (djDXJgNn) obj;
            if (djdxjgnn2 != null) {
                long ADIKda3 = djdxjgnn2.ADIKda(0);
                Ads_i8 = (int) (djdxjgnn2.UgSSdblux() ? ADIKda3 & j : ADIKda3 >> 32);
            } else {
                Ads_i8 = Integer.MIN_VALUE;
            }
            int max = i7 == Integer.MIN_VALUE ? -i3 : Math.max(-i3, i7);
            if (Ads_i8 != Integer.MIN_VALUE) {
                max = Math.min(max, Ads_i8 - ezDzCv62);
            }
            djdxjgnn.HFMOOd6dn();
            djdxjgnn.pCMOplmOO(max, i4, i5);
            arrayList2.add(djdxjgnn);
            i17++;
            UI_i9 = -1;
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0212, code lost:
    
        if (r7.whjgU.isEmpty() == false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0280  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void rGxYDgGQl(final WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj;
        String str;
        List list;
        Object obj2;
        WcEWMG wcEWMG2 = wcEWMG;
        GkvO8DQb gkvO8DQb2 = gkvO8DQb;
        gkvO8DQb2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-556260223);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG2) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb2) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn2 = ((i2 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new AdiWBdA(wcEWMG2, gkvO8DQb2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            QoGMi UgSSdblux2 = wcEWMG2.UgSSdblux();
            wrznDVW wrzndvw2 = (wrznDVW) UgSSdblux2.whjgU.get(wrzndvw.f6rOkeW);
            wrznDVW wrzndvw3 = wrzndvw2 == null ? wrzndvw : wrzndvw2;
            ArrayList Nz1TwXGk = EffectDef_sTjtLM2WD.Nz1TwXGk(UgSSdblux2, wrzndvw3);
            final long HFMOOd6dn3 = wcEWMG2.UgSSdblux.HFMOOd6dn();
            final long longValue = ((Number) wcEWMG2.HFMOOd6dn.getValue()).longValue();
            boolean Ads_z = gkvO8DQb2.f6rOkeW() != null;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(Nz1TwXGk, 10));
            int size = Nz1TwXGk.size();
            int i3 = 0;
            while (true) {
                obj = null;
                if (i3 >= size) {
                    break;
                }
                int i4 = i3 + 1;
                DataModel_yluye yluyeVar = (DataModel_yluye) Nz1TwXGk.get(i3);
                final wrznDVW wrzndvw4 = (wrznDVW) yluyeVar.ADIKda;
                final fGWhN fgwhn = (fGWhN) yluyeVar.AAWjF6fH;
                adiWBdA.getClass();
                wrzndvw4.getClass();
                fgwhn.getClass();
                clntcv2m.getClass();
                final int i5 = 1;
                boolean z2 = !(gkvO8DQb2.f6rOkeW() != null);
                ArrayList arrayList2 = Nz1TwXGk;
                int i6 = size;
                clnTCv2M clntcv2m2 = clntcv2m;
                ArrayList arrayList3 = arrayList;
                wrznDVW wrzndvw5 = wrzndvw3;
                NEY1uf nEY1uf = new NEY1uf(clntcv2m.poCzwR(), z2, new LMY0lHDq(gkvO8DQb, fgwhn, wcEWMG2, wrzndvw3, wrzndvw4, clntcv2m2, 9));
                NEY1uf nEY1uf2 = new NEY1uf(clntcv2m2.Eubmlj9pJ(), z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i7 = i5;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i7) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                String QvjT5ll = clntcv2m2.QvjT5ll();
                final int i7 = 2;
                NEY1uf nEY1uf3 = new NEY1uf(QvjT5ll, z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = i7;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                final int Ads_i8 = 3;
                NEY1uf nEY1uf4 = new NEY1uf(v9PYFr2V.AAWjF6fH(clntcv2m2.V48VRQ(), "…"), z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = Ads_i8;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                String AAWjF6fH2 = v9PYFr2V.AAWjF6fH(clntcv2m2.tThc63z(), "…");
                final int UI_i9 = 4;
                NEY1uf nEY1uf5 = new NEY1uf(AAWjF6fH2, z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = UI_i9;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                final int i10 = 5;
                NEY1uf nEY1uf6 = new NEY1uf(clntcv2m2.SX8mqAeS(), z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = i10;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                NEY1uf nEY1uf7 = new NEY1uf(clntcv2m2.uJRPyCW(), z2, new UI_l9NrQ9(gkvO8DQb, wrzndvw5, wrzndvw4, fgwhn, 29));
                final int i11 = 6;
                NEY1uf nEY1uf8 = new NEY1uf(clntcv2m2.kKZASCM(), z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = i11;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                String bXdgPME = clntcv2m2.bXdgPME();
                final int i12 = 7;
                NEY1uf nEY1uf9 = new NEY1uf(bXdgPME, z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = i12;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                });
                AdiWBdA adiWBdA2 = adiWBdA;
                final int i13 = 0;
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(nEY1uf, nEY1uf2, nEY1uf3, nEY1uf4, nEY1uf5, nEY1uf6, nEY1uf7, nEY1uf8, nEY1uf9, new NEY1uf(clntcv2m2.HyZdy(), z2, new tvhOt(adiWBdA2, wrzndvw4, fgwhn, clntcv2m2, 0)), new NEY1uf(clntcv2m2.OAI0V4(), z2, new OeH2scV0n() { // from class: pRSgxFif
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i72 = i13;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        fGWhN fgwhn2 = fgwhn;
                        wrznDVW wrzndvw6 = wrzndvw4;
                        GkvO8DQb gkvO8DQb3 = gkvO8DQb;
                        switch (i72) {
                            case 0:
                                gkvO8DQb3.ezDzCv6(new m4qo7DR(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 1:
                                gkvO8DQb3.ezDzCv6(new IbWiuF7(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 2:
                                gkvO8DQb3.ezDzCv6(new GLV8770M(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 3:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, false));
                                break;
                            case 4:
                                gkvO8DQb3.whjgU(new NgkhN5LDo(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW, true));
                                break;
                            case 5:
                                gkvO8DQb3.pCMOplmOO.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            case 6:
                                gkvO8DQb3.AAWjF6fH.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                            default:
                                gkvO8DQb3.QVd7WzeM.setValue(new bBuM7W7Q(wrzndvw6.f6rOkeW, fgwhn2.f6rOkeW));
                                break;
                        }
                        return rHta768t;
                    }
                }));
                String BzHJ2 = clntcv2m2.BzHJ2();
                eLs9D els9d = fgwhn.pCMOplmOO;
                if (els9d != null) {
                    if (els9d.f6rOkeW) {
                    }
                }
                BzHJ2 = null;
                FibivntCh fibivntCh = wrzndvw5.qLct9R1Ik;
                if (fibivntCh != null && (list = fibivntCh.whjgU) != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((WnMok) obj2).f6rOkeW, fgwhn.f6rOkeW)) {
                                break;
                            }
                        }
                    }
                    WnMok wnMok = (WnMok) obj2;
                    if (wnMok != null) {
                        float f = wnMok.ezDzCv6;
                        float f2 = wnMok.whjgU;
                        str = clntcv2m2.yv9I8(PoseTrack_HQZUzW.efpUr(Math.min(f2, f)), PoseTrack_HQZUzW.efpUr(Math.max(f2, f)));
                        String RB9Whqf = BVWVeKmIb.RB9Whqf(vgE25n5N.krCyMP(new String[]{BzHJ2, str}), " · ", null, null, null, 62);
                        arrayList3.add(new ZBJonTSW(adiWBdA2, wcEWMG, wrzndvw4, fgwhn, EffectDef_t4HKSl2w.AAWjF6fH(clntcv2m2, fgwhn.whjgU), w1oFEcp8, RB9Whqf.length() != 0 ? null : RB9Whqf));
                        wcEWMG2 = wcEWMG;
                        adiWBdA = adiWBdA2;
                        wrzndvw3 = wrzndvw5;
                        gkvO8DQb2 = gkvO8DQb;
                        arrayList = arrayList3;
                        i3 = i4;
                        Nz1TwXGk = arrayList2;
                        clntcv2m = clntcv2m2;
                        size = i6;
                    }
                }
                str = null;
                String RB9Whqf2 = BVWVeKmIb.RB9Whqf(vgE25n5N.krCyMP(new String[]{BzHJ2, str}), " · ", null, null, null, 62);
                arrayList3.add(new ZBJonTSW(adiWBdA2, wcEWMG, wrzndvw4, fgwhn, EffectDef_t4HKSl2w.AAWjF6fH(clntcv2m2, fgwhn.whjgU), w1oFEcp8, RB9Whqf2.length() != 0 ? null : RB9Whqf2));
                wcEWMG2 = wcEWMG;
                adiWBdA = adiWBdA2;
                wrzndvw3 = wrzndvw5;
                gkvO8DQb2 = gkvO8DQb;
                arrayList = arrayList3;
                i3 = i4;
                Nz1TwXGk = arrayList2;
                clntcv2m = clntcv2m2;
                size = i6;
            }
            final ArrayList arrayList4 = Nz1TwXGk;
            final GkvO8DQb gkvO8DQb3 = gkvO8DQb2;
            final ArrayList arrayList5 = arrayList;
            final wrznDVW wrzndvw6 = wrzndvw3;
            final clnTCv2M clntcv2m3 = clntcv2m;
            final AdiWBdA adiWBdA3 = adiWBdA;
            int size2 = arrayList5.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size2) {
                    break;
                }
                Object obj3 = arrayList5.get(i14);
                i14++;
                if (EffectDef_kpF3wsvz.efpUr(((ZBJonTSW) obj3).ADIKda, (String) gkvO8DQb3.whjgU.getValue())) {
                    obj = obj3;
                    break;
                }
            }
            ZBJonTSW zBJonTSW = (ZBJonTSW) obj;
            if (zBJonTSW == null) {
                zBJonTSW = (ZBJonTSW) BVWVeKmIb.Jtx7w0m(arrayList5);
            }
            final ZBJonTSW zBJonTSW2 = zBJonTSW;
            final boolean z3 = Ads_z;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(1642795753, new Om5cyfA(0, HFMOOd6dn3, longValue, zBJonTSW2), a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1514084014, new GDlMcAC() { // from class: O55RbApb
                /* JADX WARN: Code restructure failed: missing block: B:38:0x02c8, code lost:
                
                    if (r10 == UI_r6) goto L51;
                 */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj4, Object obj5, Object obj6) {
                    ss1 ss1Var;
                    int i15;
                    Ag92vGOx1 ag92vGOx1;
                    ArrayList arrayList6;
                    boolean Ads_z4;
                    wrznDVW wrzndvw7;
                    GkvO8DQb gkvO8DQb4;
                    ZBJonTSW zBJonTSW3;
                    ZBJonTSW zBJonTSW4;
                    clnTCv2M clntcv2m4;
                    PoseTrack_JBDvxFC jBDvxFC;
                    final GkvO8DQb gkvO8DQb5;
                    Ag92vGOx1 ag92vGOx12;
                    int i16;
                    Rn7KVJ rn7KVJ;
                    wrznDVW wrzndvw8;
                    ZBJonTSW zBJonTSW5;
                    ZBJonTSW zBJonTSW6;
                    ArrayList arrayList7;
                    String str2;
                    WcEWMG wcEWMG3;
                    GkvO8DQb gkvO8DQb6;
                    clnTCv2M clntcv2m5;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    String str3;
                    clnTCv2M clntcv2m6;
                    wrznDVW wrzndvw9;
                    ss1 ss1Var2;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
                    ((PoseTrack_jmuqr) obj4).getClass();
                    boolean EdgpIq = a9wpCYS3.EdgpIq(intValue & 1, (intValue & 17) != 16);
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (!EdgpIq) {
                        a9wpCYS3.VIhQS3();
                        return rHta768t;
                    }
                    Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), 30.0f);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS3, 54);
                    int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, pCMOplmOO2);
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
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
                    clnTCv2M clntcv2m7 = clntcv2m3;
                    String EGcYD = clntcv2m7.EGcYD();
                    long j = XcKdE5p6S.IexGxNR;
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    PoseTrack_JBDvxFC jBDvxFC2 = PoseTrack_JBDvxFC.f6rOkeW;
                    xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(jBDvxFC2.ezDzCv6(ag92vGOx13, 1.0f, true), 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
                    final int i17 = 0;
                    AudioDecodeAAC_Merged.pCMOplmOO(EGcYD, qLct9R1Ik, j, kYyJL6z, zSYDwg6, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS3, 28032, 992);
                    PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                    ArrayList arrayList8 = arrayList5;
                    boolean isEmpty = arrayList8.isEmpty();
                    boolean z5 = z3;
                    final GkvO8DQb gkvO8DQb7 = gkvO8DQb3;
                    final wrznDVW wrzndvw10 = wrzndvw6;
                    ss1 ss1Var3 = FIgRr.f6rOkeW;
                    if (isEmpty) {
                        ss1Var = ss1Var3;
                        a9wpCYS4.rinpGNjq6(-1495783920);
                    } else {
                        a9wpCYS4.rinpGNjq6(-1490608842);
                        String OgsYTs = clntcv2m7.OgsYTs();
                        PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
                        boolean z6 = !z5;
                        boolean ADIKda2 = a9wpCYS4.ADIKda(gkvO8DQb7) | a9wpCYS4.ADIKda(wrzndvw10);
                        Object NypfFTf2 = a9wpCYS4.NypfFTf();
                        if (ADIKda2 || NypfFTf2 == ss1Var3) {
                            NypfFTf2 = new OeH2scV0n() { // from class: wOWzFwp
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i18 = i17;
                                    RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                    wrznDVW wrzndvw11 = wrzndvw10;
                                    GkvO8DQb gkvO8DQb8 = gkvO8DQb7;
                                    switch (i18) {
                                        case 0:
                                            gkvO8DQb8.ezDzCv6(new ipaM6mWzb(wrzndvw11.f6rOkeW));
                                            break;
                                        default:
                                            gkvO8DQb8.ezDzCv6(new ipaM6mWzb(wrzndvw11.f6rOkeW));
                                            break;
                                    }
                                    return rHta768t2;
                                }
                            };
                            a9wpCYS4.IlzY9q(NypfFTf2);
                        }
                        ss1Var = ss1Var3;
                        EffectDef_a21.LjzdkTaiR(OgsYTs, udFZ2CUi, z6, 0L, null, (OeH2scV0n) NypfFTf2, a9wpCYS4, 0, 24);
                    }
                    a9wpCYS4.VqSO4Lt(false);
                    a9wpCYS4.VqSO4Lt(true);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx13, 6.0f));
                    if (z5) {
                        a9wpCYS4.rinpGNjq6(331070203);
                        Ads_z4 = z5;
                        gkvO8DQb4 = gkvO8DQb7;
                        wrzndvw7 = wrzndvw10;
                        arrayList6 = arrayList8;
                        ag92vGOx1 = ag92vGOx13;
                        i15 = 325638228;
                        PoseTrack_SOH0xex.whjgU(clntcv2m7.C9ory9(), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx13, 4.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 6.0f, 2), XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(10), null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597872, 0, 262056);
                        a9wpCYS4 = a9wpCYS4;
                    } else {
                        i15 = 325638228;
                        ag92vGOx1 = ag92vGOx13;
                        arrayList6 = arrayList8;
                        Ads_z4 = z5;
                        wrzndvw7 = wrzndvw10;
                        gkvO8DQb4 = gkvO8DQb7;
                        a9wpCYS4.rinpGNjq6(325638228);
                    }
                    a9wpCYS4.VqSO4Lt(false);
                    if (arrayList6.isEmpty()) {
                        a9wpCYS4.rinpGNjq6(331332215);
                        Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                        PoseTrack_SOH0xex.whjgU(clntcv2m7.c0EfCcBwh(), MediaCodec_X5PRUel.K9OlLG(ag92vGOx14, 4.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 25008, 0, 262120);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.pCMOplmOO(ag92vGOx14, 10.0f));
                        xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
                        final int i18 = 1;
                        wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ2, a9wpCYS5, 6);
                        int hashCode2 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS5.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, UgSSdblux3);
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.w1oFEcp8) {
                            a9wpCYS5.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi2, yzolvGg2);
                        if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, b4nhmkOZi3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, hnbcH2);
                        String OgsYTs2 = clntcv2m7.OgsYTs();
                        PKZt48 udFZ2CUi2 = EffectDef_a21.udFZ2CUi();
                        boolean z7 = !Ads_z4;
                        xxxBs8 ezDzCv62 = jBDvxFC2.ezDzCv6(ag92vGOx14, 1.0f, true);
                        final GkvO8DQb gkvO8DQb8 = gkvO8DQb4;
                        final wrznDVW wrzndvw11 = wrzndvw7;
                        boolean ADIKda3 = a9wpCYS5.ADIKda(gkvO8DQb8) | a9wpCYS5.ADIKda(wrzndvw11);
                        Object NypfFTf3 = a9wpCYS5.NypfFTf();
                        if (ADIKda3) {
                            ss1Var2 = ss1Var;
                        } else {
                            ss1Var2 = ss1Var;
                        }
                        NypfFTf3 = new OeH2scV0n() { // from class: wOWzFwp
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i182 = i18;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                wrznDVW wrzndvw112 = wrzndvw11;
                                GkvO8DQb gkvO8DQb82 = gkvO8DQb8;
                                switch (i182) {
                                    case 0:
                                        gkvO8DQb82.ezDzCv6(new ipaM6mWzb(wrzndvw112.f6rOkeW));
                                        break;
                                    default:
                                        gkvO8DQb82.ezDzCv6(new ipaM6mWzb(wrzndvw112.f6rOkeW));
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS5.IlzY9q(NypfFTf3);
                        ss1 ss1Var4 = ss1Var2;
                        EffectDef_a21.LjzdkTaiR(OgsYTs2, udFZ2CUi2, z7, 0L, ezDzCv62, (OeH2scV0n) NypfFTf3, a9wpCYS5, 0, 8);
                        String SVgf9 = clntcv2m7.SVgf9();
                        PKZt48 pKZt48 = EffectDef_uz.qLct9R1Ik;
                        if (pKZt48 == null) {
                            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Face", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i19 = eYdkT.f6rOkeW;
                            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                            oL8HshFc HFMOOd6dn4 = x81uH1X.HFMOOd6dn(9.0f, 11.75f);
                            HFMOOd6dn4.l844Z(-0.69f, TimelineKeyframeEngine.ezDzCv6, -1.25f, 0.56f, -1.25f, 1.25f);
                            HFMOOd6dn4.ETXmI(0.56f, 1.25f, 1.25f, 1.25f);
                            HFMOOd6dn4.ETXmI(1.25f, -0.56f, 1.25f, -1.25f);
                            HFMOOd6dn4.ETXmI(-0.56f, -1.25f, -1.25f, -1.25f);
                            HFMOOd6dn4.ezDzCv6();
                            HFMOOd6dn4.AAWjF6fH(15.0f, 11.75f);
                            HFMOOd6dn4.l844Z(-0.69f, TimelineKeyframeEngine.ezDzCv6, -1.25f, 0.56f, -1.25f, 1.25f);
                            HFMOOd6dn4.ETXmI(0.56f, 1.25f, 1.25f, 1.25f);
                            HFMOOd6dn4.ETXmI(1.25f, -0.56f, 1.25f, -1.25f);
                            HFMOOd6dn4.ETXmI(-0.56f, -1.25f, -1.25f, -1.25f);
                            HFMOOd6dn4.ezDzCv6();
                            HFMOOd6dn4.AAWjF6fH(12.0f, 2.0f);
                            HFMOOd6dn4.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            HFMOOd6dn4.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
                            HFMOOd6dn4.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
                            HFMOOd6dn4.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
                            HFMOOd6dn4.ezDzCv6();
                            HFMOOd6dn4.AAWjF6fH(12.0f, 20.0f);
                            HFMOOd6dn4.l844Z(-4.41f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.59f, -8.0f, -8.0f);
                            HFMOOd6dn4.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.29f, 0.02f, -0.58f, 0.05f, -0.86f);
                            HFMOOd6dn4.l844Z(2.36f, -1.05f, 4.23f, -2.98f, 5.21f, -5.37f);
                            HFMOOd6dn4.ul9uLJUM(11.07f, 8.33f, 14.05f, 10.0f, 17.42f, 10.0f);
                            HFMOOd6dn4.l844Z(0.78f, TimelineKeyframeEngine.ezDzCv6, 1.53f, -0.09f, 2.25f, -0.26f);
                            HFMOOd6dn4.l844Z(0.21f, 0.71f, 0.33f, 1.47f, 0.33f, 2.26f);
                            HFMOOd6dn4.l844Z(TimelineKeyframeEngine.ezDzCv6, 4.41f, -3.59f, 8.0f, -8.0f, 8.0f);
                            HFMOOd6dn4.ezDzCv6();
                            d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn4.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                            pKZt48 = d5fsfvv1s.whjgU();
                            EffectDef_uz.qLct9R1Ik = pKZt48;
                        }
                        xxxBs8 ezDzCv63 = jBDvxFC2.ezDzCv6(ag92vGOx14, 1.0f, true);
                        AdiWBdA adiWBdA4 = adiWBdA3;
                        boolean ADIKda4 = a9wpCYS5.ADIKda(adiWBdA4) | a9wpCYS5.ADIKda(wrzndvw11) | a9wpCYS5.ADIKda(clntcv2m7);
                        Object NypfFTf4 = a9wpCYS5.NypfFTf();
                        if (ADIKda4 || NypfFTf4 == ss1Var4) {
                            NypfFTf4 = new GLRender_p0i3W26S(27, adiWBdA4, wrzndvw11, clntcv2m7);
                            a9wpCYS5.IlzY9q(NypfFTf4);
                        }
                        EffectDef_a21.LjzdkTaiR(SVgf9, pKZt48, z7, 0L, ezDzCv63, (OeH2scV0n) NypfFTf4, a9wpCYS5, 0, 8);
                        a9wpCYS5.VqSO4Lt(true);
                        a9wpCYS5.VqSO4Lt(false);
                        return rHta768t;
                    }
                    O55RbApb o55RbApb = this;
                    clnTCv2M clntcv2m8 = clntcv2m7;
                    ss1 ss1Var5 = ss1Var;
                    GkvO8DQb gkvO8DQb9 = gkvO8DQb4;
                    wrznDVW wrzndvw12 = wrzndvw7;
                    a9wpCYS4.rinpGNjq6(i15);
                    a9wpCYS4.VqSO4Lt(false);
                    WcEWMG wcEWMG4 = wcEWMG;
                    Rn7KVJ rn7KVJ3 = rn7KVJ2;
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS4;
                    PoseTrack_m6rBuRHqC.l844Z(wcEWMG4, gkvO8DQb9, wrzndvw12, arrayList4, a9wpCYS6, 0);
                    WcEWMG wcEWMG5 = wcEWMG4;
                    wrznDVW wrzndvw13 = wrzndvw12;
                    String str4 = wrzndvw13.f6rOkeW;
                    xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    float f3 = 6.0f;
                    boolean z8 = true;
                    uTZMx f6rOkeW4 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS6, 6);
                    int hashCode3 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, UgSSdblux4);
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi2, yzolvGg3);
                    if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS6, hashCode3, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi4, hnbcH3);
                    a9wpCYS6.rinpGNjq6(-1228615794);
                    int size3 = arrayList6.size();
                    int i20 = 0;
                    while (true) {
                        zBJonTSW3 = zBJonTSW2;
                        if (i20 >= size3) {
                            break;
                        }
                        ArrayList arrayList9 = arrayList6;
                        int DataModel_i21 = i20 + 1;
                        ZBJonTSW zBJonTSW7 = (ZBJonTSW) arrayList9.get(i20);
                        wrznDVW wrzndvw14 = zBJonTSW7.ezDzCv6;
                        String str5 = zBJonTSW7.ADIKda;
                        if (EffectDef_kpF3wsvz.efpUr(wrzndvw14.f6rOkeW, str4)) {
                            ag92vGOx12 = ag92vGOx1;
                            i16 = size3;
                            rn7KVJ = rn7KVJ3;
                            wrzndvw8 = wrzndvw13;
                            zBJonTSW5 = zBJonTSW3;
                            zBJonTSW6 = zBJonTSW7;
                            arrayList7 = arrayList9;
                            str2 = str5;
                            wcEWMG3 = wcEWMG5;
                            gkvO8DQb6 = gkvO8DQb9;
                            clntcv2m5 = clntcv2m8;
                            a9wpCYS2 = a9wpCYS6;
                            a9wpCYS2.rinpGNjq6(-1150996769);
                            a9wpCYS2.VqSO4Lt(false);
                            str3 = str4;
                        } else {
                            a9wpCYS6.rinpGNjq6(-1144200267);
                            wrznDVW wrzndvw15 = zBJonTSW7.ezDzCv6;
                            clnTCv2M clntcv2m9 = clntcv2m8;
                            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                            float f4 = f3;
                            clntcv2m5 = clntcv2m9;
                            Ag92vGOx1 ag92vGOx15 = ag92vGOx1;
                            gkvO8DQb6 = gkvO8DQb9;
                            zBJonTSW6 = zBJonTSW7;
                            i16 = size3;
                            ag92vGOx12 = ag92vGOx15;
                            zBJonTSW5 = zBJonTSW3;
                            wcEWMG3 = wcEWMG5;
                            wrzndvw8 = wrzndvw13;
                            arrayList7 = arrayList9;
                            str3 = wrzndvw15.f6rOkeW;
                            rn7KVJ = rn7KVJ3;
                            str2 = str5;
                            PoseTrack_SOH0xex.whjgU(clntcv2m9.YGS7NA(pE6DD.ul9uLJUM(wrzndvw15)), MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx15, 4.0f, f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS7, 1597872, 0, 262056);
                            a9wpCYS2 = a9wpCYS7;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.QsFrG(-1006730622, str2);
                        boolean efpUr = EffectDef_kpF3wsvz.efpUr(str2, zBJonTSW5 != null ? zBJonTSW5.ADIKda : null);
                        final GkvO8DQb gkvO8DQb10 = gkvO8DQb6;
                        final ZBJonTSW zBJonTSW8 = zBJonTSW6;
                        boolean ADIKda5 = a9wpCYS2.ADIKda(gkvO8DQb10) | a9wpCYS2.ADIKda(zBJonTSW8);
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        ss1 ss1Var6 = ss1Var5;
                        if (ADIKda5 || NypfFTf5 == ss1Var6) {
                            final int i22 = 0;
                            NypfFTf5 = new OeH2scV0n() { // from class: wM1RD
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i23 = i22;
                                    RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                    ZBJonTSW zBJonTSW9 = zBJonTSW8;
                                    GkvO8DQb gkvO8DQb11 = gkvO8DQb10;
                                    switch (i23) {
                                        case 0:
                                            gkvO8DQb11.l844Z(zBJonTSW9.pCMOplmOO);
                                            break;
                                        case 1:
                                            gkvO8DQb11.whjgU(new NgkhN5LDo(zBJonTSW9.ezDzCv6.f6rOkeW, zBJonTSW9.ul9uLJUM.f6rOkeW, false));
                                            break;
                                        default:
                                            gkvO8DQb11.whjgU(new NgkhN5LDo(zBJonTSW9.ezDzCv6.f6rOkeW, zBJonTSW9.ul9uLJUM.f6rOkeW, true));
                                            break;
                                    }
                                    return rHta768t2;
                                }
                            };
                            a9wpCYS2.IlzY9q(NypfFTf5);
                        }
                        OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf5;
                        WcEWMG wcEWMG6 = wcEWMG3;
                        wrznDVW wrzndvw16 = wrzndvw8;
                        clnTCv2M clntcv2m10 = clntcv2m5;
                        boolean ADIKda6 = a9wpCYS2.ADIKda(gkvO8DQb10) | a9wpCYS2.ADIKda(zBJonTSW8) | a9wpCYS2.ADIKda(wcEWMG6) | a9wpCYS2.ADIKda(wrzndvw16) | a9wpCYS2.ADIKda(clntcv2m10);
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (ADIKda6 || NypfFTf6 == ss1Var6) {
                            VxMCOPe4O vxMCOPe4O = new VxMCOPe4O(gkvO8DQb10, zBJonTSW8, wcEWMG6, wrzndvw16, clntcv2m10);
                            clntcv2m6 = clntcv2m10;
                            gkvO8DQb9 = gkvO8DQb10;
                            wcEWMG5 = wcEWMG6;
                            wrzndvw9 = wrzndvw16;
                            a9wpCYS2.IlzY9q(vxMCOPe4O);
                            NypfFTf6 = vxMCOPe4O;
                        } else {
                            wcEWMG5 = wcEWMG6;
                            gkvO8DQb9 = gkvO8DQb10;
                            clntcv2m6 = clntcv2m10;
                            wrzndvw9 = wrzndvw16;
                        }
                        PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS2;
                        EffectDef_a21.rj2oTU(zBJonTSW8, efpUr, HFMOOd6dn3, longValue, Ads_z4, oeH2scV0n2, (OeH2scV0n) NypfFTf6, a9wpCYS8, 0);
                        a9wpCYS8.VqSO4Lt(false);
                        size3 = i16;
                        a9wpCYS6 = a9wpCYS8;
                        ss1Var5 = ss1Var6;
                        clntcv2m8 = clntcv2m6;
                        o55RbApb = this;
                        wrzndvw13 = wrzndvw9;
                        i20 = DataModel_i21;
                        str4 = str3;
                        arrayList6 = arrayList7;
                        rn7KVJ3 = rn7KVJ;
                        ag92vGOx1 = ag92vGOx12;
                        f3 = 6.0f;
                        z8 = true;
                    }
                    Ag92vGOx1 ag92vGOx16 = ag92vGOx1;
                    Rn7KVJ rn7KVJ4 = rn7KVJ3;
                    wrznDVW wrzndvw17 = wrzndvw13;
                    PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS6;
                    WcEWMG wcEWMG7 = wcEWMG5;
                    GkvO8DQb gkvO8DQb11 = gkvO8DQb9;
                    clnTCv2M clntcv2m11 = clntcv2m8;
                    ss1 ss1Var7 = ss1Var5;
                    a9wpCYS9.VqSO4Lt(false);
                    final int i23 = 1;
                    a9wpCYS9.VqSO4Lt(true);
                    if (zBJonTSW3 == null) {
                        a9wpCYS9.rinpGNjq6(325638228);
                        a9wpCYS9.VqSO4Lt(false);
                        return rHta768t;
                    }
                    a9wpCYS9.rinpGNjq6(333519482);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS9, K1RHrz.pCMOplmOO(ag92vGOx16, 8.0f));
                    xxxBs8 UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx16, 1.0f);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ4, a9wpCYS9, 6);
                    int hashCode4 = Long.hashCode(a9wpCYS9.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS9.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS9, UgSSdblux5);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS9.WfEYtijf();
                    if (a9wpCYS9.w1oFEcp8) {
                        a9wpCYS9.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS9.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.UgSSdblux, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.l844Z, yzolvGg4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS9.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS9.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS9, hashCode4, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS9, aeKBw8qF.ul9uLJUM, hnbcH4);
                    String poCzwR = clntcv2m11.poCzwR();
                    PKZt48 wDcZsq = EffectDef_r20.wDcZsq();
                    boolean z9 = !Ads_z4;
                    long j2 = XcKdE5p6S.efpUr;
                    xxxBs8 ezDzCv64 = jBDvxFC2.ezDzCv6(ag92vGOx16, 1.0f, true);
                    boolean ADIKda7 = a9wpCYS9.ADIKda(wcEWMG7) | a9wpCYS9.ADIKda(gkvO8DQb11) | a9wpCYS9.ADIKda(wrzndvw17) | a9wpCYS9.ADIKda(zBJonTSW3) | a9wpCYS9.ADIKda(clntcv2m11);
                    Object NypfFTf7 = a9wpCYS9.NypfFTf();
                    if (ADIKda7 || NypfFTf7 == ss1Var7) {
                        zBJonTSW4 = zBJonTSW3;
                        clntcv2m4 = clntcv2m11;
                        jBDvxFC = jBDvxFC2;
                        VxMCOPe4O vxMCOPe4O2 = new VxMCOPe4O(wcEWMG7, gkvO8DQb11, wrzndvw17, zBJonTSW4, clntcv2m4);
                        gkvO8DQb5 = gkvO8DQb11;
                        a9wpCYS9.IlzY9q(vxMCOPe4O2);
                        NypfFTf7 = vxMCOPe4O2;
                    } else {
                        zBJonTSW4 = zBJonTSW3;
                        clntcv2m4 = clntcv2m11;
                        jBDvxFC = jBDvxFC2;
                        gkvO8DQb5 = gkvO8DQb11;
                    }
                    final ZBJonTSW zBJonTSW9 = zBJonTSW4;
                    EffectDef_a21.LjzdkTaiR(poCzwR, wDcZsq, z9, j2, ezDzCv64, (OeH2scV0n) NypfFTf7, a9wpCYS9, 3072, 0);
                    String V48VRQ = clntcv2m4.V48VRQ();
                    xxxBs8 ezDzCv65 = jBDvxFC.ezDzCv6(ag92vGOx16, 1.0f, true);
                    boolean ADIKda8 = a9wpCYS9.ADIKda(gkvO8DQb5) | a9wpCYS9.ADIKda(zBJonTSW9);
                    Object NypfFTf8 = a9wpCYS9.NypfFTf();
                    if (ADIKda8 || NypfFTf8 == ss1Var7) {
                        NypfFTf8 = new OeH2scV0n() { // from class: wM1RD
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i232 = i23;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                ZBJonTSW zBJonTSW92 = zBJonTSW9;
                                GkvO8DQb gkvO8DQb112 = gkvO8DQb5;
                                switch (i232) {
                                    case 0:
                                        gkvO8DQb112.l844Z(zBJonTSW92.pCMOplmOO);
                                        break;
                                    case 1:
                                        gkvO8DQb112.whjgU(new NgkhN5LDo(zBJonTSW92.ezDzCv6.f6rOkeW, zBJonTSW92.ul9uLJUM.f6rOkeW, false));
                                        break;
                                    default:
                                        gkvO8DQb112.whjgU(new NgkhN5LDo(zBJonTSW92.ezDzCv6.f6rOkeW, zBJonTSW92.ul9uLJUM.f6rOkeW, true));
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS9.IlzY9q(NypfFTf8);
                    }
                    EffectDef_a21.LjzdkTaiR(V48VRQ, null, z9, 0L, ezDzCv65, (OeH2scV0n) NypfFTf8, a9wpCYS9, 48, 8);
                    String tThc63z = clntcv2m4.tThc63z();
                    xxxBs8 ezDzCv66 = jBDvxFC.ezDzCv6(ag92vGOx16, 1.0f, true);
                    boolean ADIKda9 = a9wpCYS9.ADIKda(gkvO8DQb5) | a9wpCYS9.ADIKda(zBJonTSW9);
                    Object NypfFTf9 = a9wpCYS9.NypfFTf();
                    if (ADIKda9 || NypfFTf9 == ss1Var7) {
                        final int i24 = 2;
                        NypfFTf9 = new OeH2scV0n() { // from class: wM1RD
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i232 = i24;
                                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                                ZBJonTSW zBJonTSW92 = zBJonTSW9;
                                GkvO8DQb gkvO8DQb112 = gkvO8DQb5;
                                switch (i232) {
                                    case 0:
                                        gkvO8DQb112.l844Z(zBJonTSW92.pCMOplmOO);
                                        break;
                                    case 1:
                                        gkvO8DQb112.whjgU(new NgkhN5LDo(zBJonTSW92.ezDzCv6.f6rOkeW, zBJonTSW92.ul9uLJUM.f6rOkeW, false));
                                        break;
                                    default:
                                        gkvO8DQb112.whjgU(new NgkhN5LDo(zBJonTSW92.ezDzCv6.f6rOkeW, zBJonTSW92.ul9uLJUM.f6rOkeW, true));
                                        break;
                                }
                                return rHta768t2;
                            }
                        };
                        a9wpCYS9.IlzY9q(NypfFTf9);
                    }
                    EffectDef_a21.LjzdkTaiR(tThc63z, null, z9, 0L, ezDzCv66, (OeH2scV0n) NypfFTf9, a9wpCYS9, 48, 8);
                    a9wpCYS9.VqSO4Lt(true);
                    a9wpCYS9.VqSO4Lt(false);
                    return rHta768t;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i2 >> 9) & Token.DOT), 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wgEaXRp(wcEWMG, gkvO8DQb, wrzndvw, oeH2scV0n, xxxbs8, i, 0);
        }
    }

    public static final void rj2oTU(final ZBJonTSW zBJonTSW, final boolean Ads_z, final long j, final long j2, final boolean z2, final OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        ZBJonTSW zBJonTSW2;
        Object obj;
        final OeH2scV0n oeH2scV0n3;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        int i2;
        bcOBOeMNL bcoboemnl;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        ZBJonTSW zBJonTSW3;
        bcOBOeMNL bcoboemnl2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1630109130);
        int i3 = i | (a9wpCYS2.ADIKda(zBJonTSW) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH) | (a9wpCYS2.UgSSdblux(j2) ? 2048 : 1024) | (a9wpCYS2.pCMOplmOO(z2) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 1048576 : 524288);
        if (a9wpCYS2.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            keVpa rGxYDgGQl = EffectDef_sZJ9jWcP.rGxYDgGQl(zBJonTSW, clntcv2m);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi5);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, layoutWeightElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi5);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH2);
            String str = zBJonTSW.AAWjF6fH;
            final long j3 = j;
            int ETXmI = zBJonTSW.ETXmI(j3);
            int i4 = 458752 & i3;
            boolean ADIKda2 = ((i3 & 896) == 256) | ((i3 & Token.DOT) == 32) | (i4 == 131072) | a9wpCYS2.ADIKda(zBJonTSW);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf2 == ss1Var) {
                oeH2scV0n3 = oeH2scV0n;
                b4nhmkOZi = b4nhmkOZi5;
                i2 = ETXmI;
                bcoboemnl = bcoboemnl3;
                b4nhmkOZi2 = b4nhmkOZi4;
                obj = new dLG4I() { // from class: nrGCw
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj2) {
                        int intValue = ((Integer) obj2).intValue();
                        if (!Ads_z) {
                            oeH2scV0n3.f6rOkeW();
                        }
                        zBJonTSW.f6rOkeW(intValue, j3);
                        return RHta768t.f6rOkeW;
                    }
                };
                zBJonTSW3 = zBJonTSW;
                j3 = j3;
                a9wpCYS2.IlzY9q(obj);
            } else {
                oeH2scV0n3 = oeH2scV0n;
                obj = NypfFTf2;
                b4nhmkOZi = b4nhmkOZi5;
                i2 = ETXmI;
                bcoboemnl = bcoboemnl3;
                zBJonTSW3 = zBJonTSW;
                b4nhmkOZi2 = b4nhmkOZi4;
            }
            dLG4I dlg4i = (dLG4I) obj;
            yLL1s yll1s = zBJonTSW3.wZgCypW;
            boolean pCMOplmOO2 = zBJonTSW3.pCMOplmOO();
            bcOBOeMNL bcoboemnl4 = bcoboemnl;
            boolean VqSO4Lt = zBJonTSW3.VqSO4Lt(j3, j2);
            PoseTrack_XWtVkYo xWtVkYo = zBJonTSW3.K9OlLG;
            int i5 = zBJonTSW3.QVd7WzeM;
            boolean l844Z2 = zBJonTSW3.l844Z();
            boolean ADIKda3 = (i4 == 131072) | a9wpCYS2.ADIKda(zBJonTSW3);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new Billing_d7QC5z58(oeH2scV0n3, 21, zBJonTSW3);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
            PoseTrack_uQ1bq0.ul9uLJUM(str, i2, dlg4i, yll1s, Ads_z, pCMOplmOO2, VqSO4Lt, oeH2scV0n3, xWtVkYo, i5, false, null, l844Z2, false, (OeH2scV0n) NypfFTf3, rGxYDgGQl, a9wpCYS2, ((i3 << 9) & 57344) | ((i3 << 6) & 29360128), 0, 11264);
            a9wpCYS2.VqSO4Lt(true);
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 32.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), !z2, null, null, oeH2scV0n2, 14);
            boolean ADIKda4 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (ADIKda4 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new cjz9J6(2, clntcv2m);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            int i6 = 0;
            xxxBs8 f6rOkeW3 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn2, false, (dLG4I) NypfFTf4);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW3);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi7);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH3);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_r20.wDcZsq(), null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), z2 ? XcKdE5p6S.NypfFTf : XcKdE5p6S.efpUr, a9wpCYS, 432, 0);
            a9wpCYS.VqSO4Lt(true);
            BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi7);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH4);
            PKZt48 lfEweIeJ = EffectDef_merbN6e.lfEweIeJ();
            zBJonTSW2 = zBJonTSW;
            String str2 = zBJonTSW2.AAWjF6fH;
            long j4 = XcKdE5p6S.IexGxNR;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == ss1Var) {
                bcoboemnl2 = bcoboemnl4;
                NypfFTf5 = new UeIFbT8(bcoboemnl2, 23);
                a9wpCYS.IlzY9q(NypfFTf5);
            } else {
                bcoboemnl2 = bcoboemnl4;
            }
            EffectDef_p54LN8d.ezDzCv6(lfEweIeJ, str2, true, j4, 32.0f, (OeH2scV0n) NypfFTf5, a9wpCYS, 224640, 0);
            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
            String str3 = zBJonTSW2.HFMOOd6dn;
            if (str3 == null) {
                a9wpCYS3.rinpGNjq6(1495077609);
            } else {
                a9wpCYS3.rinpGNjq6(1495077610);
                PoseTrack_SOH0xex.whjgU(str3, MediaCodec_X5PRUel.ETXmI(BJ6if9D7.f6rOkeW.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.qLct9R1Ik), TimelineKeyframeEngine.ezDzCv6, 10.0f, 1), XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(8), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 24960, 24576, 245736);
                a9wpCYS3 = a9wpCYS;
            }
            a9wpCYS3.VqSO4Lt(false);
            boolean booleanValue = ((Boolean) bcoboemnl2.getValue()).booleanValue();
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == ss1Var) {
                NypfFTf6 = new UeIFbT8(bcoboemnl2, 24);
                a9wpCYS3.IlzY9q(NypfFTf6);
            }
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf6, null, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(1241652495, new PoseTrack_IHzAvp(rGxYDgGQl, bcoboemnl2, i6), a9wpCYS3), a9wpCYS, 48, 2044);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            zBJonTSW2 = zBJonTSW;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final ZBJonTSW zBJonTSW4 = zBJonTSW2;
            v1apS.ul9uLJUM = new HZG6iE9(Ads_z, j, j2, z2, oeH2scV0n, oeH2scV0n2, i) { // from class: hNMkWNkp
                public final /* synthetic */ boolean AAWjF6fH;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ OeH2scV0n LyrUgTu;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ OeH2scV0n wZgCypW;
                public final /* synthetic */ boolean yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_a21.rj2oTU(ZBJonTSW.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String tGbU5au(DIT5jm dIT5jm, clnTCv2M clntcv2m) {
        Object obj;
        String str;
        dIT5jm.getClass();
        clntcv2m.getClass();
        if (dIT5jm instanceof vXvSt) {
            List list = EffectDef_X5eGk7w.f6rOkeW;
            String str2 = ((vXvSt) dIT5jm).f6rOkeW;
            ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str2);
            return (whjgU2 == null || (str = whjgU2.whjgU) == null) ? str2 : str;
        }
        if (!(dIT5jm instanceof hk8TKCX)) {
            if (dIT5jm.equals(XDNimG.f6rOkeW)) {
                return clntcv2m.Cby0QUZ();
            }
            if (dIT5jm.equals(xp6ZNAK.f6rOkeW)) {
                return clntcv2m.Vim6uP3();
            }
            if (dIT5jm.equals(flwdoWR4j.f6rOkeW)) {
                return clntcv2m.Vn3sH();
            }
            if (dIT5jm.equals(r9oYcSiKY.f6rOkeW)) {
                return clntcv2m.xRu4xy();
            }
            if (dIT5jm.equals(ET5adrz6.f6rOkeW)) {
                return clntcv2m.QQyhf6dn();
            }
            Analytics_hLre3N.ADIKda();
            return null;
        }
        String str3 = ((hk8TKCX) dIT5jm).f6rOkeW;
        t1WXl4G t1wxl4g = t1WXl4G.whjgU;
        ObpsH pCMOplmOO2 = t1wxl4g.pCMOplmOO(str3);
        String str4 = pCMOplmOO2 != null ? pCMOplmOO2.whjgU : null;
        FwjSc l844Z2 = t1wxl4g.l844Z(str3);
        t1wxl4g.f6rOkeW.getClass();
        DataModel_yluye UgSSdblux2 = Timeline_EckHGY.UgSSdblux(str3);
        if (str4 == null) {
            if (l844Z2 != null) {
                Iterator it = l844Z2.ADIKda.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((SboVj) obj).whjgU, str3)) {
                        break;
                    }
                }
                SboVj sboVj = (SboVj) obj;
                if (sboVj != null) {
                    str4 = sboVj.ezDzCv6;
                    if (str4 == null) {
                        String str5 = UgSSdblux2 != null ? (String) UgSSdblux2.ADIKda : null;
                        if (str5 != null) {
                            str3 = str5;
                        }
                        return clntcv2m.LFT4GofUr(str3);
                    }
                }
            }
            str4 = null;
            if (str4 == null) {
            }
        }
        str3 = str4;
        return clntcv2m.LFT4GofUr(str3);
    }

    public static final void u7AVZt5(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(-1703549878);
        int i2 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            int i4 = i2 & Token.VAR;
            PoseTrack_ATPsxy9L.UgSSdblux(wcEWMG, gkvO8DQb, a9wpCYS, i4);
            EffectDef_swMCD5Wa.pCMOplmOO(wcEWMG, gkvO8DQb, a9wpCYS, i4);
            EffectDef_lpDEzQ097.ezDzCv6(wcEWMG, gkvO8DQb, a9wpCYS, i4);
            PoseTrack_m6rBuRHqC.ezDzCv6(wcEWMG, gkvO8DQb, a9wpCYS, i4);
            kYyJL6z(wcEWMG, gkvO8DQb, a9wpCYS, i4);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i3);
        }
    }

    public static final PKZt48 udFZ2CUi() {
        PKZt48 pKZt48 = HFMOOd6dn;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(19.0f, 13.0f);
        ol8hshfc.HFMOOd6dn(-6.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(-6.0f);
        ol8hshfc.UgSSdblux(5.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.yzolvGg(5.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        HFMOOd6dn = whjgU2;
        return whjgU2;
    }

    public static final void ul9uLJUM(final long j, final OeH2scV0n oeH2scV0n, boolean Ads_z, float f, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        boolean z2;
        int i3;
        float f2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-580052909);
        int i4 = i | (a9wpCYS.UgSSdblux(j) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z2 = Ads_z;
        } else {
            z2 = Ads_z;
            i3 = i4 | (a9wpCYS.pCMOplmOO(z2) ? 256 : Token.CATCH);
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            if (i5 != 0) {
                z2 = false;
            }
            boolean z3 = (j >>> 24) == 0;
            f2 = f;
            xxxBs8 LyrUgTu = AudioDecodeAAC_Merged.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, f2), kw71SC.whjgU(8.0f)), z3 ? XcKdE5p6S.O6GpiiET : Timeline_an1.ezDzCv6(4278190080L | j), EffectDef_vg0.l844Z), 2.0f, XcKdE5p6S.qLct9R1Ik, kw71SC.whjgU(8.0f)), z2 ? 0.45f : 1.0f);
            boolean Ads_z4 = (i3 & Token.DOT) == 32;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z4 || NypfFTf == ss1Var) {
                NypfFTf = new GLRender_yfKa3Cq9(3, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(LyrUgTu, false, null, null, (OeH2scV0n) NypfFTf, 15);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            if (z3) {
                a9wpCYS.rinpGNjq6(-748299071);
                FillElement fillElement = K1RHrz.ezDzCv6;
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = new KdoVZ(14);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf2, a9wpCYS, 54);
            } else {
                a9wpCYS.rinpGNjq6(-764379639);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            f2 = f;
            a9wpCYS.VIhQS3();
        }
        final boolean z5 = z2;
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final float f3 = f2;
            v1apS.ul9uLJUM = new HZG6iE9(j, oeH2scV0n, z5, f3, i, i2) { // from class: KhvfQ
                public final /* synthetic */ OeH2scV0n AAWjF6fH;
                public final /* synthetic */ long ADIKda;
                public final /* synthetic */ float ETXmI;
                public final /* synthetic */ boolean QVd7WzeM;
                public final /* synthetic */ int yzolvGg;

                {
                    this.yzolvGg = i2;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(3073);
                    EffectDef_a21.ul9uLJUM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, (PoseTrack_A9wpCYS) obj, YjE2wtb2, this.yzolvGg);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void v1apS(int i, PoseTrack_A9wpCYS a9wpCYS) {
        int i2;
        int i3;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-436338001);
        int i4 = 0;
        int i5 = 1;
        if (a9wpCYS2.EdgpIq(i & 1, i != 0)) {
            mJnreU mjnreu = (mJnreU) EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.HFMOOd6dn, a9wpCYS2).getValue();
            if (mjnreu == null) {
                d1j8kzvbl v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new kqX6QuKU(i, 28);
                    return;
                }
                return;
            }
            bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.ezDzCv6, a9wpCYS2);
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS2);
            bcOBOeMNL wZgCypW3 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.ul9uLJUM, a9wpCYS2);
            Context context = (Context) a9wpCYS2.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean z2 = mjnreu == mJnreU.ADIKda;
            boolean l844Z2 = a9wpCYS2.l844Z(mjnreu.ordinal());
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            Skjdi skjdi = null;
            if (l844Z2 || NypfFTf == ss1Var) {
                if (z2) {
                    context.getClass();
                    if (EffectDef_kpF3wsvz.efpUr(((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("pro_usage_notice_off", null), "1")) {
                        Ads_z = true;
                        NypfFTf = Boolean.valueOf(Ads_z);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                }
                Ads_z = false;
                NypfFTf = Boolean.valueOf(Ads_z);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            boolean booleanValue = ((Boolean) NypfFTf).booleanValue();
            if (((Boolean) wZgCypW2.getValue()).booleanValue() || ((List) wZgCypW.getValue()).isEmpty() || (z2 && (!((Boolean) wZgCypW3.getValue()).booleanValue() || booleanValue))) {
                a9wpCYS2.rinpGNjq6(1921464805);
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = new KIdWla(2, skjdi, i5);
                    a9wpCYS2.IlzY9q(NypfFTf2);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf2, mjnreu);
                a9wpCYS2.VqSO4Lt(false);
                d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new kqX6QuKU(i, 29);
                    return;
                }
                return;
            }
            a9wpCYS2.rinpGNjq6(1916296051);
            a9wpCYS2.VqSO4Lt(false);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new p92iyYP(12);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            i3 = 0;
            EffectDef_P7QN3tBz.f6rOkeW((OeH2scV0n) NypfFTf3, EffectDef_ahYTF0COw.ABtCvv(2082673511, new PoseTrack_Kdu3iXl5e(i4, clntcv2m), a9wpCYS2), null, EffectDef_ahYTF0COw.ABtCvv(-822999771, new PoseTrack_aDsHfHm5X(z2, context, clntcv2m, 6), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(566294243, new PoseTrack_Kdu3iXl5e(i5, clntcv2m), a9wpCYS2), EffectDef_ahYTF0COw.ABtCvv(1260941250, new PoseTrack_oVpAj6Kv4(clntcv2m, wZgCypW, 5), a9wpCYS2), null, 0L, 0L, 0L, 0L, null, a9wpCYS, 1772598, 0, 16276);
            a9wpCYS2 = a9wpCYS;
            i2 = i;
        } else {
            i2 = i;
            i3 = 0;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS2.v1apS();
        if (v1apS3 != null) {
            v1apS3.ul9uLJUM = new zYXev9(i2, i3);
        }
    }

    public static String vm8bbaTX(String str, String str2) {
        str.getClass();
        if (!FrFCZD.M2b6zB(str) && !FrFCZD.EdgpIq(str, ':') && !FrFCZD.M2b6zB(str2) && !FrFCZD.EdgpIq(str2, ':')) {
            return H6OWkXZ5h.rj2oTU("light:", str, ":", str2);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final float vnhhF08tq(int i, int i2, xIoW1C xiow1c) {
        xiow1c.getClass();
        return Math.min(i / xiow1c.f6rOkeW, i2 / xiow1c.whjgU);
    }

    public static final PKZt48 w1oFEcp8() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(6.0f, 19.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(8.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.yzolvGg(7.0f);
        HFMOOd6dn2.UgSSdblux(6.0f);
        HFMOOd6dn2.LyrUgTu(12.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 4.0f);
        HFMOOd6dn2.HFMOOd6dn(-3.5f);
        HFMOOd6dn2.ADIKda(-1.0f, -1.0f);
        HFMOOd6dn2.HFMOOd6dn(-5.0f);
        HFMOOd6dn2.ADIKda(-1.0f, 1.0f);
        HFMOOd6dn2.UgSSdblux(5.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(14.0f);
        HFMOOd6dn2.yzolvGg(4.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    public static final void wDcZsq(oL8HshFc ol8hshfc) {
        ol8hshfc.AAWjF6fH(11.562f, 3.266f);
        ol8hshfc.whjgU(0.5f, 0.5f, false, true, 0.876f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.pCMOplmOO(15.39f, 8.87f);
        ol8hshfc.whjgU(1.0f, 1.0f, false, false, 1.516f, 0.294f);
        ol8hshfc.pCMOplmOO(21.183f, 5.5f);
        ol8hshfc.whjgU(0.5f, 0.5f, false, true, 0.798f, 0.519f);
        ol8hshfc.ADIKda(-2.834f, 10.246f);
        ol8hshfc.whjgU(1.0f, 1.0f, false, true, -0.956f, 0.734f);
        ol8hshfc.UgSSdblux(5.81f);
        ol8hshfc.whjgU(1.0f, 1.0f, false, true, -0.957f, -0.734f);
        ol8hshfc.pCMOplmOO(2.02f, 6.02f);
        ol8hshfc.whjgU(0.5f, 0.5f, false, true, 0.798f, -0.519f);
        ol8hshfc.ADIKda(4.276f, 3.664f);
        ol8hshfc.whjgU(1.0f, 1.0f, false, false, 1.516f, -0.294f);
        ol8hshfc.ezDzCv6();
    }

    public static final W6rmK8c wG8XtF(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, wrznDVW wrzndvw, m9fuUr m9fuur) {
        W6rmK8c w6rmK8c = (W6rmK8c) ((dLG4I) bcoboemnl.getValue()).invoke(wrzndvw);
        return w6rmK8c == null ? EffectDef_p54LN8d.ABtCvv(wrzndvw, m9fuur, ((xIoW1C) bcoboemnl2.getValue()).f6rOkeW, ((xIoW1C) bcoboemnl2.getValue()).whjgU, (ixiNe) bcoboemnl3.getValue(), (List) bcoboemnl4.getValue(), (ngElQn) ((dLG4I) bcoboemnl5.getValue()).invoke(wrzndvw)) : w6rmK8c;
    }

    public static final void wZgCypW(final wrznDVW wrzndvw, final DiUbf diUbf, final List list, final Object obj, final dLG4I dlg4i, final long j, final long j2, final dLG4I dlg4i2, final dLG4I dlg4i3, final HZG6iE9 hZG6iE9, final dLG4I dlg4i4, final dLG4I dlg4i5, final OeH2scV0n oeH2scV0n, final int i, final dLG4I dlg4i6, final AssetMgmt_Yu0bm yu0bm, final boolean Ads_z, final DataModel_yluye yluyeVar, final Long l, final dLG4I dlg4i7, final dLG4I dlg4i8, final Cj5If cj5If, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final dLG4I dlg4i9, final dLG4I dlg4i10, final xIoW1C xiow1c, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        Object obj2;
        Object obj3;
        l7wYZH l7wyzh;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        hZG6iE9.getClass();
        dlg4i4.getClass();
        dlg4i5.getClass();
        oeH2scV0n.getClass();
        dlg4i6.getClass();
        yu0bm.getClass();
        dlg4i7.getClass();
        dlg4i8.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        oeH2scV0n4.getClass();
        dlg4i9.getClass();
        dlg4i10.getClass();
        a9wpCYS.tGbU5au(1481982412);
        int i3 = i2 | (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(diUbf) ? 32 : 16) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(obj) ? 2048 : 1024);
        boolean UgSSdblux2 = a9wpCYS.UgSSdblux(j);
        int i4 = Parser.ARGC_LIMIT;
        int i5 = i3 | (UgSSdblux2 ? 131072 : 65536) | (a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i2) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i3) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(hZG6iE9) ? 536870912 : 268435456);
        int i6 = 384 | (a9wpCYS.ADIKda(dlg4i4) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(dlg4i5) ? 32 : 16) | (a9wpCYS.l844Z(i) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i6) ? 16384 : 8192) | (a9wpCYS.pCMOplmOO(Ads_z) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(yluyeVar) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(l) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i7) ? (char) 0 : (char) 0);
        int i7 = (a9wpCYS.ADIKda(dlg4i8) ? 4 : 2) | (a9wpCYS.l844Z(cj5If == null ? -1 : cj5If.ordinal()) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n3) ? 2048 : 1024) | (a9wpCYS.ADIKda(oeH2scV0n4) ? 16384 : 8192);
        if (a9wpCYS.ADIKda(dlg4i9)) {
            i4 = 131072;
        }
        int Ads_i8 = i7 | i4 | (a9wpCYS.ADIKda(dlg4i10) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432);
        if (a9wpCYS.EdgpIq(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (Ads_i8 & 38347923) == 38347922) ? false : true)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Iterator it = wrzndvw.wZgCypW.iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it.next();
                Iterator it2 = it;
                if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj3).f6rOkeW, diUbf != null ? diUbf.whjgU : null)) {
                    break;
                } else {
                    it = it2;
                }
            }
            l7wYZH l7wyzh2 = (l7wYZH) obj3;
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    l7wyzh = l7wyzh2;
                    break;
                }
                Object next = it3.next();
                l7wyzh = l7wyzh2;
                if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) next).getKey(), obj)) {
                    obj2 = next;
                    break;
                }
                l7wyzh2 = l7wyzh;
            }
            String gYzyDbw = clntcv2m.gYzyDbw();
            ghKZKj3.sRotoModel = l7wyzh;
            ghKZKj3.sViewModel = yu0bm;
            final l7wYZH l7wyzh3 = l7wyzh;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(78429284, new ghKZKj3(i, j, j2, (DzgBfVgY) obj2), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-809152981, new PoseTrack_ujbvzdVE(clntcv2m, i, dlg4i6, 0), a9wpCYS), null, null, gYzyDbw, EffectDef_ahYTF0COw.ABtCvv(351320255, new GDlMcAC() { // from class: P5norDOHY
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj4, Object obj5, Object obj6) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    ((PoseTrack_jmuqr) obj4).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        int UI_i9 = i;
                        wrznDVW wrzndvw2 = wrzndvw;
                        if (wrzndvw2 != null) {
                            LayerStyleManager.setActiveEditorContext(wrzndvw2.f6rOkeW, j, wrzndvw2.ul9uLJUM instanceof dqe5KkZ);
                        }
                        xIoW1C xiow1c2 = xiow1c;
                        l7wYZH l7wyzh4 = l7wyzh3;
                        dLG4I dlg4i11 = dlg4i3;
                        HZG6iE9 hZG6iE92 = hZG6iE9;
                        Object obj7 = FIgRr.f6rOkeW;
                        if (UI_i9 != 0) {
                            clnTCv2M clntcv2m2 = clntcv2m;
                            I3SCFW i3scfw = null;
                            if (UI_i9 == 1) {
                                a9wpCYS2.rinpGNjq6(-652940581);
                                DiUbf diUbf2 = diUbf;
                                if (diUbf2 != null && l7wyzh4 != null) {
                                    i3scfw = Timeline_lw0.QsFrG(wrzndvw2, diUbf2, xiow1c2);
                                }
                                I3SCFW i3scfw2 = i3scfw;
                                if (l7wyzh4 != null && l7wyzh4.ul9uLJUM()) {
                                    a9wpCYS2.rinpGNjq6(-652790634);
                                    EffectDef_a21.ADIKda(clntcv2m2.cwCQ3M(), a9wpCYS2, 0);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else if (diUbf2 == null || l7wyzh4 == null || i3scfw2 == null) {
                                    a9wpCYS2.rinpGNjq6(-652648065);
                                    EffectDef_a21.ADIKda(clntcv2m2.U9NDJ(), a9wpCYS2, 0);
                                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i11);
                                    Object NypfFTf = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn2 || NypfFTf == obj7) {
                                        NypfFTf = new iQi7puyI(dlg4i11, 13);
                                        a9wpCYS2.IlzY9q(NypfFTf);
                                    }
                                    EffectDef_a21.whjgU((dLG4I) NypfFTf, a9wpCYS2, 0);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-652508565);
                                    boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(hZG6iE92) | a9wpCYS2.ADIKda(l7wyzh4);
                                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn3 || NypfFTf2 == obj7) {
                                        NypfFTf2 = new Vptu9Ri(hZG6iE92, l7wyzh4, 0);
                                        a9wpCYS2.IlzY9q(NypfFTf2);
                                    }
                                    EffectDef_p54LN8d.whjgU(i3scfw2, diUbf2, null, false, (dLG4I) NypfFTf2, a9wpCYS2, 0, 12);
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                                a9wpCYS2.VqSO4Lt(false);
                            } else if (UI_i9 != 3) {
                                a9wpCYS2.rinpGNjq6(-1683588365);
                                if (l7wyzh4 == null) {
                                    a9wpCYS2.rinpGNjq6(-651624352);
                                    EffectDef_a21.ADIKda(clntcv2m2.U9NDJ(), a9wpCYS2, 0);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-651540466);
                                    EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j, j2, null, 0, EffectDef_r20.whjgU, a9wpCYS2, 12582912, 96);
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                a9wpCYS2.rinpGNjq6(-1683607952);
                                PoseTrack_Khpuoz.ezDzCv6((l7wyzh4 == null || !l7wyzh4.ul9uLJUM()) ? null : l7wyzh4, Ads_z, cj5If, yu0bm, yluyeVar, l, dlg4i7, dlg4i8, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, dlg4i9, dlg4i10, a9wpCYS2, 0);
                                a9wpCYS2.VqSO4Lt(false);
                            }
                        } else {
                            a9wpCYS2.rinpGNjq6(-1683648872);
                            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i11);
                            dLG4I dlg4i12 = dlg4i6;
                            boolean HFMOOd6dn5 = HFMOOd6dn4 | a9wpCYS2.HFMOOd6dn(dlg4i12);
                            Object NypfFTf3 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn5 || NypfFTf3 == obj7) {
                                NypfFTf3 = new TQlw2bve4(dlg4i11, dlg4i12, 0);
                                a9wpCYS2.IlzY9q(NypfFTf3);
                            }
                            EffectDef_a21.LyrUgTu(wrzndvw2, xiow1c2, l7wyzh4, dlg4i2, (dLG4I) NypfFTf3, hZG6iE92, dlg4i4, dlg4i5, a9wpCYS2, 0);
                            a9wpCYS2.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100690950 | ((Ads_i8 >> 21) & Token.DOT), 100);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(diUbf, list, obj, dlg4i, j, j2, dlg4i2, dlg4i3, hZG6iE9, dlg4i4, dlg4i5, oeH2scV0n, i, dlg4i6, yu0bm, Ads_z, yluyeVar, l, dlg4i7, dlg4i8, cj5If, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, dlg4i9, dlg4i10, xiow1c, xxxbs8, i2) { // from class: KQ5MybNtf
                public final /* synthetic */ DiUbf AAWjF6fH;
                public final /* synthetic */ xxxBs8 BeCsUfuE;
                public final /* synthetic */ Object ETXmI;
                public final /* synthetic */ xIoW1C IexGxNR;
                public final /* synthetic */ OeH2scV0n JDp16;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ dLG4I LjzdkTaiR;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ dLG4I Nz1TwXGk;
                public final /* synthetic */ OeH2scV0n O6GpiiET;
                public final /* synthetic */ List QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ dLG4I YjE2wtb2;
                public final /* synthetic */ Long efpUr;
                public final /* synthetic */ dLG4I j8bBm6Bc;
                public final /* synthetic */ AssetMgmt_Yu0bm kYyJL6z;
                public final /* synthetic */ OeH2scV0n lfEweIeJ;
                public final /* synthetic */ DataModel_yluye nccOKIk2y;
                public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                public final /* synthetic */ OeH2scV0n rDKpR1;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ dLG4I rj2oTU;
                public final /* synthetic */ boolean u7AVZt5;
                public final /* synthetic */ int v1apS;
                public final /* synthetic */ Cj5If wDcZsq;
                public final /* synthetic */ dLG4I wG8XtF;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                    EffectDef_a21.wZgCypW(wrznDVW.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, (PoseTrack_A9wpCYS) obj4, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final void whjgU(dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1319405055);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(dlg4i) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 30.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(5.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO2);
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
            int i3 = i2;
            PKZt48 y5Wb1RRUB = EffectDef_wMIEmhTEE.y5Wb1RRUB();
            String FJ3zOE = clntcv2m.FJ3zOE();
            PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
            xxxBs8 ezDzCv62 = jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true);
            int i4 = i3 & 14;
            boolean Ads_z = i4 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                NypfFTf = new NDgmBkj(dlg4i, 21);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            f6rOkeW(y5Wb1RRUB, FJ3zOE, ezDzCv62, (OeH2scV0n) NypfFTf, a9wpCYS, 0);
            PKZt48 pKZt48 = EffectDef_z3JbSK.f6rOkeW;
            if (pKZt48 == null) {
                d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i5 = eYdkT.f6rOkeW;
                T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 2.0f);
                HFMOOd6dn2.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                HFMOOd6dn2.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
                HFMOOd6dn2.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
                HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
                HFMOOd6dn2.ezDzCv6();
                HFMOOd6dn2.AAWjF6fH(12.0f, 20.0f);
                HFMOOd6dn2.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.58f, -8.0f, -8.0f);
                HFMOOd6dn2.ETXmI(3.58f, -8.0f, 8.0f, -8.0f);
                HFMOOd6dn2.ETXmI(8.0f, 3.58f, 8.0f, 8.0f);
                HFMOOd6dn2.ETXmI(-3.58f, 8.0f, -8.0f, 8.0f);
                HFMOOd6dn2.ezDzCv6();
                d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                pKZt48 = d5fsfvv1s.whjgU();
                EffectDef_z3JbSK.f6rOkeW = pKZt48;
            }
            String OJjKHmD = clntcv2m.OJjKHmD();
            xxxBs8 ezDzCv63 = jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true);
            boolean z2 = i4 == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new NDgmBkj(dlg4i, 22);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            f6rOkeW(pKZt48, OJjKHmD, ezDzCv63, (OeH2scV0n) NypfFTf2, a9wpCYS, 0);
            PKZt48 vMWSEP5G = EffectDef_wMIEmhTEE.vMWSEP5G();
            String hwNJsX = clntcv2m.hwNJsX();
            xxxBs8 ezDzCv64 = jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true);
            boolean z3 = i4 == 4;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf3 == ss1Var) {
                NypfFTf3 = new NDgmBkj(dlg4i, 23);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            f6rOkeW(vMWSEP5G, hwNJsX, ezDzCv64, (OeH2scV0n) NypfFTf3, a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new MGM5q(dlg4i, i, 0);
        }
    }

    public static final void yzolvGg(wrznDVW wrzndvw, l7wYZH l7wyzh, xIoW1C xiow1c, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        jKjpnh jkjpnh = l7wyzh.l844Z;
        a9wpCYS2.tGbU5au(117286675);
        int i2 = (a9wpCYS2.ADIKda(wrzndvw) ? 4 : 2) | i | (a9wpCYS2.ADIKda(l7wyzh) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH;
        }
        int i3 = i2 | (a9wpCYS2.pCMOplmOO(Ads_z) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            long onAccentComposeColor = Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.IexGxNR;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 30.0f), kw71SC.whjgU(8.0f)), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 2.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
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
            long onAccentComposeColor2 = Ads_z ? ThemeColorManager.getOnAccentComposeColor() : jkjpnh == jKjpnh.NONE ? XcKdE5p6S.vnhhF08tq : FLGa5.l844Z;
            if (l7wyzh.ul9uLJUM()) {
                a9wpCYS2.rinpGNjq6(1004677667);
                xxxBs8 wZgCypW = K1RHrz.wZgCypW(ag92vGOx1, 26.0f);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
                a9wpCYS2.WfEYtijf();
                long j = onAccentComposeColor2;
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                z2 = true;
                PoseTrack_kDhNd.f6rOkeW(EffectDef_AzTh91e.u7AVZt5(), null, K1RHrz.wZgCypW(ag92vGOx1, 15.0f), j, a9wpCYS2, 432, 0);
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                long j2 = onAccentComposeColor2;
                z2 = true;
                a9wpCYS2.rinpGNjq6(1004984970);
                k2Ltq f6rOkeW3 = xiow1c == null ? wrzndvw.f6rOkeW() : wrzndvw.ul9uLJUM instanceof uPkbNEF ? new k2Ltq(xiow1c.f6rOkeW, xiow1c.whjgU) : wrzndvw.f6rOkeW();
                List list = l7wyzh.ezDzCv6;
                float whjgU2 = f6rOkeW3.whjgU();
                float f = whjgU2 < 1.0f ? 1.0f : whjgU2;
                float f6rOkeW4 = f6rOkeW3.f6rOkeW();
                EffectDef_p54LN8d.VqSO4Lt(new I3SCFW(list, f, f6rOkeW4 < 1.0f ? 1.0f : f6rOkeW4, 0L, 0L, l7wyzh.ul9uLJUM, (Map) null, (p6aM5) null, false, 984), K1RHrz.wZgCypW(ag92vGOx1, 26.0f), j2, a9wpCYS2, 48, 0);
                a9wpCYS2.VqSO4Lt(false);
            }
            String str = l7wyzh.whjgU;
            if (jkjpnh == jKjpnh.NONE && !Ads_z) {
                onAccentComposeColor = XcKdE5p6S.vnhhF08tq;
            }
            AudioDecodeAAC_Merged.pCMOplmOO(str, null, onAccentComposeColor, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(z2);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dFDrTw0(wrzndvw, l7wyzh, xiow1c, Ads_z, oeH2scV0n, i, 2);
        }
    }

    public l79ozV IexGxNR(Context context, Looper looper, t1 t1Var, Object obj, sm6AP4URp sm6ap4urp, sm6AP4URp sm6ap4urp2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public l79ozV Nz1TwXGk(Context context, Looper looper, t1 t1Var, Object obj, wYr1dHXGM wyr1dhxgm, nnNc7duRq nnnc7durq) {
        return IexGxNR(context, looper, t1Var, obj, (sm6AP4URp) wyr1dhxgm, (sm6AP4URp) nnnc7durq);
    }

    public abstract void oi1me3gJ(Graphics_hp hpVar);

    public abstract void rinpGNjq6(Throwable th);
}
