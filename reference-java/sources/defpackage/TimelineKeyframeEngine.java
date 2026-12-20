package defpackage;

import android.graphics.Bitmap;
import android.graphics.DashPathEffect;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.MediaCodec_iPX7E8r;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.PickWhipManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class TimelineKeyframeEngine {
    public static final float f6rOkeW = 35.75f;
    public static final xTCUf4aI whjgU = new xTCUf4aI(new oDr12(25));
    public static final float ezDzCv6 = 108.0f;

    public static final float AAWjF6fH(int i, OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl) {
        float longValue = ((Number) oeH2scV0n.f6rOkeW()).longValue();
        Float f = (Float) bcoboemnl.getValue();
        if (f != null) {
            float floatValue = f.floatValue();
            float abs = Math.abs(floatValue - longValue);
            if (i < 1) {
                i = 1;
            }
            if (abs <= (1000.0f / i) + 1.0f) {
                return floatValue;
            }
        }
        return longValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(Set set, LinkedHashMap linkedHashMap, bcOBOeMNL bcoboemnl, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Map map, dLG4I dlg4i, Map map2, Set set2, Set set3, HZG6iE9 hZG6iE9, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, jAL4kp1Rj jal4kp1rj, List list, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, K77fg k77fg, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, List[] listArr, boolean[] zArr, String[] strArr, bcOBOeMNL bcoboemnl11, i54hsDt i54hsdt, bcOBOeMNL bcoboemnl12, bcOBOeMNL bcoboemnl13, DataModel_j7erPF j7erpf, DataModel_j7erPF j7erpf2, DataModel_j7erPF j7erpf3, MnRVUi mnRVUi, PoseTrack_A9wpCYS a9wpCYS) {
        String str;
        ss1 ss1Var;
        xxxBs8 xxxbs8;
        Ag92vGOx1 ag92vGOx1;
        String str2;
        tkGRjv tkgrjv;
        xxxBs8 xxxbs82;
        ss1 ss1Var2;
        tkGRjv tkgrjv2;
        xxxBs8 xxxbs83;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi4;
        Ag92vGOx1 ag92vGOx12;
        ss1 ss1Var3;
        String str3;
        MnRVUi mnRVUi2;
        int hashCode;
        KJ6awnFR5 kJ6awnFR52;
        PoseTrack_B4nhmkOZi b4nhmkOZi5;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        String str4 = mnRVUi.f6rOkeW;
        float whjgU2 = set.contains(str4) ? whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW) + 24 : 24.0f;
        zoc2E zoc2e = (zoc2E) linkedHashMap.get(str4);
        float f = ezDzCv6;
        float f2 = zoc2e != null ? zoc2e.ADIKda : 0.0f;
        de0C1i f6rOkeW2 = eg233.f6rOkeW(f2, null, lwH0w.ETXmI("vis_y_", str4), a9wpCYS2, 10);
        boolean contains = ((Set) bcoboemnl3.getValue()).contains(str4);
        Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
        xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), whjgU2);
        if (contains) {
            f = 1.0f;
        }
        xxxBs8 VqSO4Lt = EffectShapeDefinitions.VqSO4Lt(pCMOplmOO, f);
        boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(rIs4oPKOG) | a9wpCYS2.HFMOOd6dn(bcoboemnl2) | a9wpCYS2.HFMOOd6dn(bcoboemnl3) | a9wpCYS2.pCMOplmOO(contains) | a9wpCYS2.ul9uLJUM(f2) | a9wpCYS2.HFMOOd6dn(f6rOkeW2);
        Object NypfFTf = a9wpCYS2.NypfFTf();
        ss1 ss1Var4 = FIgRr.f6rOkeW;
        if (HFMOOd6dn || NypfFTf == ss1Var4) {
            str = str4;
            ss1Var = ss1Var4;
            xxxbs8 = VqSO4Lt;
            ag92vGOx1 = ag92vGOx13;
            VzG86Y6l vzG86Y6l = new VzG86Y6l(contains, f2, f6rOkeW2, bcoboemnl4, bcoboemnl, rIs4oPKOG, bcoboemnl2, bcoboemnl3, bcoboemnl5, 0);
            a9wpCYS2.IlzY9q(vzG86Y6l);
            NypfFTf = vzG86Y6l;
        } else {
            str = str4;
            ss1Var = ss1Var4;
            xxxbs8 = VqSO4Lt;
            ag92vGOx1 = ag92vGOx13;
        }
        xxxBs8 ul9uLJUM = MediaCodec_X5PRUel.ul9uLJUM(xxxbs8, (dLG4I) NypfFTf);
        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ul9uLJUM);
        msyZfDThs.whjgU.getClass();
        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR53);
        } else {
            a9wpCYS2.tbvUv();
        }
        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, ul9uLJUM2);
        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg);
        PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi8);
        }
        PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH);
        FillElement fillElement = K1RHrz.ezDzCv6;
        uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
        int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, fillElement);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR53);
        } else {
            a9wpCYS2.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, f6rOkeW3);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg2);
        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi8);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH2);
        boolean Ads_z = mnRVUi.yzolvGg == rMiNPd.GROUP;
        xxxBs8 attachRowBoundsModifier = PickWhipManager.attachRowBoundsModifier(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 24.0f), mnRVUi);
        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.LyrUgTu, false);
        int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, attachRowBoundsModifier);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR53);
        } else {
            a9wpCYS2.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, ul9uLJUM3);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg3);
        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi8);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH3);
        String str5 = str;
        Boolean bool = (Boolean) jal4kp1rj.get(str5);
        boolean booleanValue = bool != null ? bool.booleanValue() : true;
        boolean contains2 = list.contains(str5);
        boolean contains3 = ((Set) bcoboemnl6.getValue()).contains(str5);
        Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
        xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx14, 11.0f, ezDzCv6, ezDzCv6, ezDzCv6, 14), 18.0f), kw71SC.whjgU(4.0f));
        long j = XcKdE5p6S.QVd7WzeM;
        tkGRjv tkgrjv3 = EffectDef_vg0.l844Z;
        xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, tkgrjv3);
        if (contains2) {
            str2 = str5;
            tkgrjv = tkgrjv3;
            xxxbs82 = EffectDef_rFNUJbAal.K9OlLG(ag92vGOx14, 1.0f, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(4.0f));
        } else {
            str2 = str5;
            tkgrjv = tkgrjv3;
            xxxbs82 = ag92vGOx14;
        }
        xxxBs8 l844Z = whjgU3.l844Z(xxxbs82);
        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
        int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR53);
        } else {
            a9wpCYS2.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, f6rOkeW4);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg4);
        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi8);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH4);
        xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx14, 24.0f), 1.0f);
        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl7) | a9wpCYS2.HFMOOd6dn(bcoboemnl8) | a9wpCYS2.ADIKda(jal4kp1rj) | a9wpCYS2.ADIKda(k77fg) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.ADIKda(listArr) | a9wpCYS2.ADIKda(zArr) | a9wpCYS2.ADIKda(strArr) | a9wpCYS2.HFMOOd6dn(bcoboemnl11) | a9wpCYS2.HFMOOd6dn(i54hsdt) | a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(rIs4oPKOG) | a9wpCYS2.HFMOOd6dn(bcoboemnl2) | a9wpCYS2.ADIKda(mnRVUi);
        Object NypfFTf2 = a9wpCYS2.NypfFTf();
        if (HFMOOd6dn2) {
            ss1Var2 = ss1Var;
        } else {
            ss1Var2 = ss1Var;
            if (NypfFTf2 != ss1Var2) {
                tkgrjv2 = tkgrjv;
                xxxbs83 = ezDzCv62;
                b4nhmkOZi = b4nhmkOZi7;
                b4nhmkOZi2 = b4nhmkOZi9;
                b4nhmkOZi3 = b4nhmkOZi8;
                kJ6awnFR5 = kJ6awnFR53;
                b4nhmkOZi4 = b4nhmkOZi6;
                ag92vGOx12 = ag92vGOx14;
                ss1Var3 = ss1Var2;
                str3 = str2;
                mnRVUi2 = mnRVUi;
                String str6 = str3;
                xxxBs8 f6rOkeW5 = PoseTrack_xSvDYbMr.f6rOkeW(xxxbs83, str6, (PointerInputEventHandler) NypfFTf2);
                dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
                boolean z2 = false;
                BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW5);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    kJ6awnFR52 = kJ6awnFR5;
                    a9wpCYS2.tbvUv();
                } else {
                    kJ6awnFR52 = kJ6awnFR5;
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi10 = b4nhmkOZi4;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi10, ul9uLJUM4);
                PoseTrack_B4nhmkOZi b4nhmkOZi11 = b4nhmkOZi;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi11, yzolvGg5);
                if (a9wpCYS2.w1oFEcp8 && EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    b4nhmkOZi5 = b4nhmkOZi3;
                } else {
                    b4nhmkOZi5 = b4nhmkOZi3;
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi5);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi12 = b4nhmkOZi2;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi12, hnbcH5);
                Ag92vGOx1 ag92vGOx15 = ag92vGOx12;
                PoseTrack_kDhNd.f6rOkeW(!booleanValue ? EffectDef_b7.LjzdkTaiR() : EffectDef_QiFiuoIc.l844Z(), "Visibility", K1RHrz.wZgCypW(ag92vGOx15, 13.0f), !contains2 ? XcKdE5p6S.LjzdkTaiR : booleanValue ? FLGa5.l844Z : XcKdE5p6S.nxY6Wnl, a9wpCYS2, 432, 0);
                int i = 1;
                a9wpCYS2.VqSO4Lt(true);
                if (Ads_z) {
                    a9wpCYS2.rinpGNjq6(-1139366336);
                } else {
                    a9wpCYS2.rinpGNjq6(-953190535);
                    wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx15, 1.0f), 1.0f), XcKdE5p6S.rj2oTU, tkgrjv2), a9wpCYS2, 6);
                    xxxBs8 ezDzCv63 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx15, 18.0f), 1.0f);
                    boolean ADIKda = a9wpCYS2.ADIKda(mnRVUi2);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf3 == ss1Var3) {
                        NypfFTf3 = new PoseTrack_GHWJe(mnRVUi2, i, bcoboemnl6);
                        a9wpCYS2.IlzY9q(NypfFTf3);
                    }
                    xxxBs8 f6rOkeW6 = PoseTrack_xSvDYbMr.f6rOkeW(ezDzCv63, str6, (PointerInputEventHandler) NypfFTf3);
                    BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    int hashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW6);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi10, ul9uLJUM5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi11, yzolvGg6);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS2, hashCode6, b4nhmkOZi5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi12, hnbcH6);
                    PoseTrack_kDhNd.f6rOkeW(contains3 ? EffectDef_AzTh91e.YjE2wtb2() : EffectDef_kg2B870dM.VqSO4Lt(), "Toggle group", K1RHrz.wZgCypW(ag92vGOx15, 14.0f), XcKdE5p6S.wDcZsq, a9wpCYS2, 3504, 0);
                    a9wpCYS2.VqSO4Lt(true);
                    z2 = false;
                }
                a9wpCYS2.VqSO4Lt(z2);
                a9wpCYS2.VqSO4Lt(true);
                PickWhipManager.renderRowPickWhip(mnRVUi, a9wpCYS2);
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(true);
            }
        }
        tkgrjv2 = tkgrjv;
        xxxbs83 = ezDzCv62;
        b4nhmkOZi = b4nhmkOZi7;
        b4nhmkOZi2 = b4nhmkOZi9;
        b4nhmkOZi3 = b4nhmkOZi8;
        kJ6awnFR5 = kJ6awnFR53;
        b4nhmkOZi4 = b4nhmkOZi6;
        ag92vGOx12 = ag92vGOx14;
        ss1Var3 = ss1Var2;
        str3 = str2;
        NypfFTf2 = new PoseTrack_wzKhri(mnRVUi, jal4kp1rj, k77fg, listArr, zArr, strArr, bcoboemnl7, bcoboemnl8, bcoboemnl9, bcoboemnl10, bcoboemnl13, bcoboemnl11, i54hsdt, j7erpf, j7erpf2, j7erpf3, bcoboemnl, bcoboemnl12, rIs4oPKOG, bcoboemnl2);
        a9wpCYS2 = a9wpCYS;
        mnRVUi2 = mnRVUi;
        a9wpCYS2.IlzY9q(NypfFTf2);
        String str62 = str3;
        xxxBs8 f6rOkeW52 = PoseTrack_xSvDYbMr.f6rOkeW(xxxbs83, str62, (PointerInputEventHandler) NypfFTf2);
        dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.wZgCypW;
        boolean z22 = false;
        BrWb7v ul9uLJUM42 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
        hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh yzolvGg52 = a9wpCYS2.yzolvGg();
        xxxBs8 hnbcH52 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW52);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
        }
        PoseTrack_B4nhmkOZi b4nhmkOZi102 = b4nhmkOZi4;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi102, ul9uLJUM42);
        PoseTrack_B4nhmkOZi b4nhmkOZi112 = b4nhmkOZi;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi112, yzolvGg52);
        if (a9wpCYS2.w1oFEcp8) {
        }
        b4nhmkOZi5 = b4nhmkOZi3;
        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi5);
        PoseTrack_B4nhmkOZi b4nhmkOZi122 = b4nhmkOZi2;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi122, hnbcH52);
        Ag92vGOx1 ag92vGOx152 = ag92vGOx12;
        PoseTrack_kDhNd.f6rOkeW(!booleanValue ? EffectDef_b7.LjzdkTaiR() : EffectDef_QiFiuoIc.l844Z(), "Visibility", K1RHrz.wZgCypW(ag92vGOx152, 13.0f), !contains2 ? XcKdE5p6S.LjzdkTaiR : booleanValue ? FLGa5.l844Z : XcKdE5p6S.nxY6Wnl, a9wpCYS2, 432, 0);
        int i2 = 1;
        a9wpCYS2.VqSO4Lt(true);
        if (Ads_z) {
        }
        a9wpCYS2.VqSO4Lt(z22);
        a9wpCYS2.VqSO4Lt(true);
        PickWhipManager.renderRowPickWhip(mnRVUi, a9wpCYS2);
        a9wpCYS2.VqSO4Lt(true);
        a9wpCYS2.VqSO4Lt(true);
        a9wpCYS2.VqSO4Lt(true);
    }

    public static final void ETXmI(umLoksz umloksz, bcOBOeMNL bcoboemnl, OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl2) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl.getValue();
        Skjdi skjdi = null;
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.f6rOkeW(null);
        }
        bcoboemnl.setValue(EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new YxwFqnhGZ(oeH2scV0n, bcoboemnl2, skjdi, 23), 3));
    }

    public static final void HFMOOd6dn(Set set, LinkedHashMap linkedHashMap, bcOBOeMNL bcoboemnl, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Map map, dLG4I dlg4i, Map map2, Set set2, Set set3, HZG6iE9 hZG6iE9, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, MnRVUi mnRVUi, PoseTrack_A9wpCYS a9wpCYS) {
        float f;
        boolean Ads_z;
        String str = mnRVUi.f6rOkeW;
        boolean contains = set.contains(str);
        float whjgU2 = contains ? whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW) + 24 : 24.0f;
        zoc2E zoc2e = (zoc2E) linkedHashMap.get(str);
        float f2 = ezDzCv6;
        float f3 = zoc2e != null ? zoc2e.ADIKda : 0.0f;
        de0C1i f6rOkeW2 = eg233.f6rOkeW(f3, null, lwH0w.ETXmI("grab_y_", str), a9wpCYS, 10);
        boolean contains2 = ((Set) bcoboemnl3.getValue()).contains(str);
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), whjgU2);
        if (contains2) {
            f2 = 1.0f;
        }
        xxxBs8 VqSO4Lt = EffectShapeDefinitions.VqSO4Lt(pCMOplmOO, f2);
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.pCMOplmOO(contains2) | a9wpCYS.ul9uLJUM(f3) | a9wpCYS.HFMOOd6dn(f6rOkeW2);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (HFMOOd6dn || NypfFTf == obj) {
            f = 1.0f;
            NypfFTf = new VzG86Y6l(contains2, f3, f6rOkeW2, bcoboemnl4, bcoboemnl, rIs4oPKOG, bcoboemnl2, bcoboemnl3, bcoboemnl5, 2);
            a9wpCYS.IlzY9q(NypfFTf);
        } else {
            f = 1.0f;
        }
        xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(MediaCodec_X5PRUel.ul9uLJUM(VqSO4Lt, (dLG4I) NypfFTf), EffectDef_kpF3wsvz.efpUr(str, (String) bcoboemnl4.getValue()) ? FLGa5.ezDzCv6(FLGa5.l844Z, 0.08f) : FLGa5.ETXmI, EffectDef_vg0.l844Z);
        BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU3);
        msyZfDThs.whjgU.getClass();
        OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM);
        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg);
        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
        }
        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
        FillElement fillElement = K1RHrz.ezDzCv6;
        uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
        int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, fillElement);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
        xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, f), 24.0f);
        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
        int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO2);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW4);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi3);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH3);
        xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 1.0f);
        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
        int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ezDzCv62);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg4);
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi3);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH4);
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(str, (String) bcoboemnl4.getValue());
        xxxBs8 K9OlLG = K1RHrz.K9OlLG(ag92vGOx1, 16.0f, 10.0f);
        boolean pCMOplmOO3 = a9wpCYS.pCMOplmOO(efpUr);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (pCMOplmOO3 || NypfFTf2 == obj) {
            NypfFTf2 = new tWZdrgNAJ(11, efpUr);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wUzRf.f6rOkeW(K9OlLG, (dLG4I) NypfFTf2, a9wpCYS, 6);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(true);
        if (contains) {
            a9wpCYS.rinpGNjq6(-1022998478);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.pCMOplmOO(ag92vGOx1, whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW)));
            Ads_z = false;
        } else {
            Ads_z = false;
            a9wpCYS.rinpGNjq6(-1838977072);
        }
        a9wpCYS.VqSO4Lt(Ads_z);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(true);
    }

    public static final wGMl1V JDp16(String str, long j, long j2, long j3, boolean Ads_z, boolean z2) {
        str.getClass();
        if (!str.equals("time:remap") || !z2) {
            return Ads_z ? new wGMl1V(j, j2) : new wGMl1V(0L, j3);
        }
        long j4 = j2 - j;
        if (j4 < 1) {
            j4 = 1;
        }
        return new wGMl1V(0L, Math.max((j4 * 10) + j, j3));
    }

    public static final String K9OlLG(bcOBOeMNL bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static final boolean LjzdkTaiR(bcOBOeMNL bcoboemnl, float f, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl2, String str, int i, float f2) {
        zoc2E zoc2e;
        NjgezOm njgezOm = (NjgezOm) bcoboemnl.getValue();
        if (njgezOm == null || (zoc2e = (zoc2E) ((Map) bcoboemnl2.getValue()).get(str)) == null) {
            return false;
        }
        float f3 = zoc2e.ADIKda + 24.0f + (i * 24);
        if (Float.compare(f3, njgezOm.ezDzCv6) < 0 || Float.compare(f3, njgezOm.ul9uLJUM) >= 0) {
            return false;
        }
        float f4 = ezDzCv6;
        if (f > ezDzCv6) {
            f4 = (rIs4oPKOG.JYycKj(12.0f) / f) * 1000.0f;
        }
        return f2 >= ((float) njgezOm.f6rOkeW) - f4 && f2 <= ((float) njgezOm.whjgU) + f4;
    }

    public static final float LyrUgTu(long j, float f) {
        return (f * j) / 1000.0f;
    }

    public static final void O6GpiiET(String[] strArr, boolean[] zArr, List[] listArr, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, String str) {
        String str2 = (String) bcoboemnl.getValue();
        if (str2 == null || str == null || str.equals(strArr[0])) {
            return;
        }
        strArr[0] = str;
        boolean Ads_z = zArr[0];
        List list = listArr[0];
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        List list2 = (List) bcoboemnl2.getValue();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MnRVUi) it.next()).f6rOkeW);
        }
        int indexOf = arrayList.indexOf(str2);
        if (indexOf >= 0) {
            int indexOf2 = arrayList.indexOf(str);
            Integer valueOf = Integer.valueOf(indexOf2);
            if (indexOf2 < 0) {
                valueOf = null;
            }
            int intValue = valueOf != null ? valueOf.intValue() : indexOf;
            List subList = indexOf <= intValue ? arrayList.subList(indexOf, intValue + 1) : BVWVeKmIb.JYycKj(arrayList.subList(intValue, indexOf + 1));
            if (Ads_z) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : subList) {
                    if (!list.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                list = BVWVeKmIb.UwABhz(arrayList2, list);
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (!subList.contains((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                list = arrayList3;
            }
        }
        HZG6iE9 hZG6iE9 = (HZG6iE9) bcoboemnl3.getValue();
        if (!Ads_z) {
            str2 = null;
        }
        hZG6iE9.invoke(list, str2);
    }

    public static final float QVd7WzeM(DataModel_j7erPF j7erpf) {
        return j7erpf.HFMOOd6dn();
    }

    /* JADX WARN: Code restructure failed: missing block: B:478:0x1a83, code lost:
    
        if (r5 != false) goto L661;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0caa  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0d49  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0f79  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x183e  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x1a6d  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x1b40  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x1c01  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x1c86  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x1c6f  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x1cde  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0f60  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0cc0  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x05bd  */
    /* JADX WARN: Type inference failed for: r0v150, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r147v0, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r155v0, types: [HZG6iE9] */
    /* JADX WARN: Type inference failed for: r2v143, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v87, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v117, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v188, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r66v0 */
    /* JADX WARN: Type inference failed for: r66v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r66v2 */
    /* JADX WARN: Type inference failed for: r66v3 */
    /* JADX WARN: Type inference failed for: r66v4 */
    /* JADX WARN: Type inference failed for: r6v189 */
    /* JADX WARN: Type inference failed for: r6v190, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v191, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(String str, List list, Set set, bcOBOeMNL bcoboemnl, LinkedHashMap linkedHashMap, bcOBOeMNL bcoboemnl2, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, Map map, dLG4I dlg4i, Map map2, Set set2, Set set3, HZG6iE9 hZG6iE9, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, Map map3, String str2, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, final bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, final float f, bcOBOeMNL bcoboemnl11, dLG4I dlg4i2, bcOBOeMNL bcoboemnl12, final int i, bcOBOeMNL bcoboemnl13, float f2, bcOBOeMNL bcoboemnl14, Map map4, Set set4, bcOBOeMNL bcoboemnl15, final bcOBOeMNL bcoboemnl16, final bcOBOeMNL bcoboemnl17, long j, bcOBOeMNL bcoboemnl18, bcOBOeMNL bcoboemnl19, bcOBOeMNL bcoboemnl20, bcOBOeMNL bcoboemnl21, final float f3, final OeH2scV0n oeH2scV0n, final float f4, final bcOBOeMNL bcoboemnl22, Set set5, Set set6, bcOBOeMNL bcoboemnl23, dLG4I dlg4i3, bcOBOeMNL bcoboemnl24, bcOBOeMNL bcoboemnl25, VflyhM vflyhM, final DataModel_ku1nCC8J ku1ncc8j, final float f5, float f6, int i2, HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, dLG4I dlg4i4, dLG4I dlg4i5, dLG4I dlg4i6, HZG6iE9 hZG6iE94, HZG6iE9 hZG6iE95, bcOBOeMNL bcoboemnl26, final MnRVUi mnRVUi, PoseTrack_A9wpCYS a9wpCYS) {
        BJ6if9D7 bJ6if9D7;
        dJrprtRJ djrprtrj;
        dJrprtRJ djrprtrj2;
        Object obj;
        float UI_f7;
        float f8;
        dJrprtRJ djrprtrj3;
        float Ads_f9;
        xxxBs8 UgSSdblux;
        Ag92vGOx1 ag92vGOx1;
        String str3;
        boolean Ads_z;
        dJrprtRJ djrprtrj4;
        Object obj2;
        int i3;
        float f10;
        MnRVUi mnRVUi2;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj3;
        long VqSO4Lt;
        xxxBs8 whjgU2;
        xxxBs8 UgSSdblux2;
        long VqSO4Lt2;
        xxxBs8 whjgU3;
        ?? r5;
        Set set7;
        long j2;
        xxxBs8 whjgU4;
        long VqSO4Lt3;
        Float valueOf;
        boolean HFMOOd6dn;
        float f11;
        float f12;
        List list2;
        Object obj4;
        dJrprtRJ djrprtrj5;
        Float f13;
        Ag92vGOx1 ag92vGOx12;
        Object obj5;
        int hashCode;
        bcOBOeMNL bcoboemnl27;
        float f14;
        dJrprtRJ djrprtrj6;
        Set set8;
        float f15;
        Throwable th;
        Object obj6;
        char c;
        dJrprtRJ djrprtrj7;
        Ag92vGOx1 ag92vGOx13;
        BJ6if9D7 bJ6if9D72;
        float f16;
        int i4;
        xxxBs8 ezDzCv62;
        xxxBs8 whjgU5;
        PoseTrack_A9wpCYS a9wpCYS3;
        final float f17;
        Ag92vGOx1 ag92vGOx14;
        float f18;
        int i5;
        BJ6if9D7 bJ6if9D73;
        dJrprtRJ djrprtrj8;
        ?? r66;
        Object obj7;
        PoseTrack_A9wpCYS a9wpCYS4;
        String str4;
        final MnRVUi mnRVUi3;
        final wGMl1V ul9uLJUM;
        Object obj8;
        xxxBs8 xxxbs8;
        PoseTrack_A9wpCYS a9wpCYS5;
        Object obj9;
        Ag92vGOx1 ag92vGOx15;
        BJ6if9D7 bJ6if9D74;
        dJrprtRJ djrprtrj9;
        boolean l844Z;
        Object obj10;
        Object obj11;
        xxxBs8 xxxbs82;
        String str5;
        Float f19;
        Ag92vGOx1 ag92vGOx16;
        BJ6if9D7 bJ6if9D75;
        dJrprtRJ djrprtrj10;
        PoseTrack_A9wpCYS a9wpCYS6;
        MnRVUi mnRVUi4;
        float f20;
        Ag92vGOx1 ag92vGOx17;
        BJ6if9D7 bJ6if9D76;
        dJrprtRJ djrprtrj11;
        Object obj12;
        int i6;
        PoseTrack_A9wpCYS a9wpCYS7;
        xxxBs8 UgSSdblux3;
        xxxBs8 xxxbs83;
        bcOBOeMNL bcoboemnl28;
        int i7;
        DYomg81R dYomg81R;
        List list3;
        Ag92vGOx1 ag92vGOx18;
        QM13DLl5f qM13DLl5f;
        Object obj13;
        bcOBOeMNL bcoboemnl29;
        bcOBOeMNL bcoboemnl30;
        bcOBOeMNL bcoboemnl31;
        List list4;
        bcOBOeMNL bcoboemnl32;
        MnRVUi mnRVUi5;
        float f21;
        bcOBOeMNL bcoboemnl33;
        bcOBOeMNL bcoboemnl34;
        RIs4oPKOG rIs4oPKOG2;
        ArrayList arrayList;
        xxxBs8 xxxbs84;
        Object obj14;
        Object[] objArr;
        BJ6if9D7 bJ6if9D77;
        bcOBOeMNL bcoboemnl35;
        bcOBOeMNL bcoboemnl36;
        float f22;
        MnRVUi mnRVUi6;
        int Ads_i8;
        PoseTrack_A9wpCYS a9wpCYS8;
        xxxBs8 xxxbs85;
        bcOBOeMNL bcoboemnl37;
        OeH2scV0n oeH2scV0n2;
        final MnRVUi mnRVUi7;
        final String str6;
        Object obj15;
        Object z7J1k;
        xxxBs8 xxxbs86;
        int UI_i9;
        long VqSO4Lt4;
        bcOBOeMNL bcoboemnl38;
        Object obj16;
        final MnRVUi mnRVUi8;
        Ag92vGOx1 ag92vGOx19;
        dJrprtRJ djrprtrj12;
        final int i10;
        String str7;
        String str8;
        Object obj17;
        Object obj18;
        Object obj19;
        bcOBOeMNL bcoboemnl39;
        String H0meak;
        String str9;
        String str10;
        ArrayList arrayList2;
        keVpa kevpa;
        boolean z2;
        bcOBOeMNL bcoboemnl40;
        Object obj20;
        Map map5;
        final HZG6iE9 hZG6iE96;
        PoseTrack_gUo9vfan guo9vfan;
        final HZG6iE9 hZG6iE97;
        boolean z3;
        boolean Ads_z4;
        Object obj21;
        final int i11;
        Object NypfFTf;
        Object obj22;
        boolean BeCsUfuE;
        Object obj23;
        boolean BeCsUfuE2;
        boolean BeCsUfuE3;
        boolean BeCsUfuE4;
        Object obj24;
        final int i12;
        int i13;
        int size;
        boolean z5;
        Object obj25;
        Object obj26;
        dJrprtRJ djrprtrj13;
        Float f23;
        int i14;
        bcOBOeMNL bcoboemnl41;
        bcOBOeMNL bcoboemnl42;
        int i15;
        String pCMOplmOO;
        dJrprtRJ djrprtrj14;
        int i16;
        String HFMOOd6dn2;
        BJ6if9D7 bJ6if9D78;
        dJrprtRJ djrprtrj15;
        char c2;
        int i17;
        float f24;
        Object obj27;
        OeH2scV0n oeH2scV0n3;
        PoseTrack_A9wpCYS a9wpCYS9;
        String str11;
        ?? UI_r6;
        dJrprtRJ djrprtrj16 = DepthMeshTextureRenderer.K9OlLG;
        Ag92vGOx1 ag92vGOx110 = Ag92vGOx1.f6rOkeW;
        String str12 = mnRVUi.ETXmI;
        boolean z6 = mnRVUi.K9OlLG;
        BJ6if9D7 bJ6if9D79 = BJ6if9D7.f6rOkeW;
        dJrprtRJ djrprtrj17 = DepthMeshTextureRenderer.QVd7WzeM;
        dJrprtRJ djrprtrj18 = DepthMeshTextureRenderer.LyrUgTu;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        Object obj28 = FIgRr.f6rOkeW;
        Float valueOf2 = Float.valueOf(ezDzCv6);
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(str, mnRVUi.l844Z());
        boolean contains = list.contains(mnRVUi.l844Z());
        boolean contains2 = set.contains(mnRVUi.l844Z());
        boolean z7 = mnRVUi.yzolvGg == rMiNPd.GROUP;
        boolean contains3 = ((Set) bcoboemnl.getValue()).contains(mnRVUi.l844Z());
        if (contains2) {
            bJ6if9D7 = bJ6if9D79;
            djrprtrj = djrprtrj17;
            djrprtrj2 = djrprtrj18;
            obj = obj28;
            UI_f7 = 0.0f;
            f8 = whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.l844Z()) + 24;
        } else {
            bJ6if9D7 = bJ6if9D79;
            djrprtrj = djrprtrj17;
            djrprtrj2 = djrprtrj18;
            obj = obj28;
            UI_f7 = 0.0f;
            f8 = 24.0f;
        }
        zoc2E zoc2e = (zoc2E) linkedHashMap.get(mnRVUi.l844Z());
        if (zoc2e != null) {
            float ul9uLJUM2 = zoc2e.ul9uLJUM();
            djrprtrj3 = djrprtrj16;
            Ads_f9 = ul9uLJUM2;
        } else {
            djrprtrj3 = djrprtrj16;
            Ads_f9 = UI_f7;
        }
        de0C1i f6rOkeW2 = eg233.f6rOkeW(Ads_f9, null, lwH0w.ETXmI("track_y_", mnRVUi.l844Z()), a9wpCYS, 10);
        boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(mnRVUi.l844Z(), (String) bcoboemnl5.getValue());
        boolean contains4 = ((Set) bcoboemnl4.getValue()).contains(mnRVUi.f6rOkeW);
        UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx110, 1.0f);
        xxxBs8 VqSO4Lt5 = EffectShapeDefinitions.VqSO4Lt(K1RHrz.pCMOplmOO(UgSSdblux, f8), contains4 ? 1.0f : UI_f7);
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl4) | a9wpCYS.pCMOplmOO(contains4) | a9wpCYS.ul9uLJUM(Ads_f9) | a9wpCYS.HFMOOd6dn(f6rOkeW2);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf2 == obj) {
            ag92vGOx1 = ag92vGOx110;
            str3 = str12;
            Ads_z = z6;
            djrprtrj4 = djrprtrj3;
            obj2 = obj;
            i3 = 10;
            f10 = f2;
            mnRVUi2 = mnRVUi;
            PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS;
            VzG86Y6l vzG86Y6l = new VzG86Y6l(contains4, Ads_f9, f6rOkeW2, bcoboemnl5, bcoboemnl2, rIs4oPKOG, bcoboemnl3, bcoboemnl4, bcoboemnl6, 1);
            a9wpCYS10.IlzY9q(vzG86Y6l);
            obj3 = vzG86Y6l;
            a9wpCYS2 = a9wpCYS10;
        } else {
            f10 = f2;
            mnRVUi2 = mnRVUi;
            ag92vGOx1 = ag92vGOx110;
            str3 = str12;
            Ads_z = z6;
            djrprtrj4 = djrprtrj3;
            obj2 = obj;
            i3 = 10;
            a9wpCYS2 = a9wpCYS;
            obj3 = NypfFTf2;
        }
        xxxBs8 ul9uLJUM3 = MediaCodec_X5PRUel.ul9uLJUM(VqSO4Lt5, (dLG4I) obj3);
        if (efpUr2) {
            int i18 = FLGa5.LyrUgTu;
            VqSO4Lt = FLGa5.ezDzCv6(Model3D_ts1.qLct9R1Ik(), 0.08f);
        } else {
            int i19 = FLGa5.LyrUgTu;
            VqSO4Lt = Model3D_ts1.VqSO4Lt();
        }
        whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ul9uLJUM3, VqSO4Lt, EffectDef_vg0.l844Z);
        dJrprtRJ djrprtrj19 = djrprtrj;
        BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj19, false);
        int hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
        SLvc5Mh efpUr3 = a9wpCYS2.efpUr();
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
        KJ6awnFR5 QVd7WzeM = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
        if (a9wpCYS2.JDp16()) {
            a9wpCYS2.ETXmI(QVd7WzeM);
        } else {
            a9wpCYS2.tbvUv();
        }
        PoseTrack_B4nhmkOZi ADIKda = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM4, a9wpCYS2, efpUr3);
        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, ADIKda);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH);
        xxxBs8 l844Z2 = K1RHrz.l844Z(ag92vGOx1);
        uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
        int hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
        SLvc5Mh efpUr4 = a9wpCYS2.efpUr();
        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
        KJ6awnFR5 f6rOkeW4 = aeKBw8qF.f6rOkeW();
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.JDp16()) {
            a9wpCYS2.ETXmI(f6rOkeW4);
        } else {
            a9wpCYS2.tbvUv();
        }
        PoseTrack_B4nhmkOZi pCMOplmOO2 = H6OWkXZ5h.pCMOplmOO(a9wpCYS2, f6rOkeW3, a9wpCYS2, efpUr4);
        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, pCMOplmOO2);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH2);
        UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
        xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(UgSSdblux2, 24.0f);
        if (efpUr) {
            int i20 = FLGa5.LyrUgTu;
            VqSO4Lt2 = FLGa5.ezDzCv6(Model3D_ts1.qLct9R1Ik(), 0.02f);
        } else {
            int DataModel_i21 = FLGa5.LyrUgTu;
            VqSO4Lt2 = Model3D_ts1.VqSO4Lt();
        }
        whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO3, VqSO4Lt2, EffectDef_vg0.l844Z);
        dJrprtRJ djrprtrj20 = djrprtrj2;
        BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj20, false);
        int hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
        SLvc5Mh efpUr5 = a9wpCYS2.efpUr();
        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU3);
        KJ6awnFR5 f6rOkeW5 = aeKBw8qF.f6rOkeW();
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.JDp16()) {
            a9wpCYS2.ETXmI(f6rOkeW5);
        } else {
            a9wpCYS2.tbvUv();
        }
        PoseTrack_B4nhmkOZi ADIKda2 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM5, a9wpCYS2, efpUr5);
        if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, ADIKda2);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH3);
        boolean z8 = mnRVUi2.LyrUgTu != null;
        float LyrUgTu = LyrUgTu(mnRVUi2.UgSSdblux(), f10);
        float ul9uLJUM6 = ((zoc2E) EffectDef_p54LN8d.JDp16(zoc2E.f6rOkeW(LyrUgTu(mnRVUi2.ADIKda() - mnRVUi2.UgSSdblux(), f10)), zoc2E.f6rOkeW(UI_f7))).ul9uLJUM();
        Collection values = map.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            List list5 = (List) ((Map) it.next()).get(mnRVUi2.l844Z());
            if (list5 != null) {
                UI_r6 = new ArrayList(vughN.nRQYckxJL(list5, i3));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    UI_r6.add(Long.valueOf(((AXn6vn2N) it2.next()).AAWjF6fH));
                }
            } else {
                UI_r6 = isrlw8zyg;
            }
            kD6XDyk.rinpGNjq6(UI_r6, arrayList3);
        }
        List list6 = (List) map3.get(mnRVUi2.l844Z());
        if (list6 != null) {
            r5 = new ArrayList(vughN.nRQYckxJL(list6, i3));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                r5.add(Long.valueOf(((AXn6vn2N) it3.next()).AAWjF6fH));
            }
        } else {
            r5 = isrlw8zyg;
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.bZnQgG(BVWVeKmIb.UwABhz(r5, arrayList3)));
        if (str2 == null || !EffectDef_kpF3wsvz.efpUr(mnRVUi2.l844Z(), K9OlLG(bcoboemnl9))) {
            set7 = u3kuG.ADIKda;
        } else {
            List YjE2wtb2 = YjE2wtb2(str2);
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = YjE2wtb2.iterator();
            while (it4.hasNext()) {
                Map map6 = (Map) map.get((String) it4.next());
                List list7 = map6 != null ? (List) map6.get(mnRVUi2.l844Z()) : null;
                if (list7 == null) {
                    list7 = isrlw8zyg;
                }
                kD6XDyk.rinpGNjq6(list7, arrayList4);
            }
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, i3));
            int size2 = arrayList4.size();
            int i22 = 0;
            while (i22 < size2) {
                Object obj29 = arrayList4.get(i22);
                i22++;
                arrayList5.add(Long.valueOf(((AXn6vn2N) obj29).AAWjF6fH));
            }
            set7 = BVWVeKmIb.veVFw0SX(arrayList5);
        }
        Set set9 = set7;
        bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(kpJ6UDC, a9wpCYS2);
        bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(set9, a9wpCYS2);
        Object NypfFTf3 = a9wpCYS2.NypfFTf();
        Object obj30 = obj2;
        Object obj31 = NypfFTf3;
        if (NypfFTf3 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS2.IlzY9q(Nz1TwXGk);
            obj31 = Nz1TwXGk;
        }
        bcOBOeMNL bcoboemnl43 = (bcOBOeMNL) obj31;
        Object NypfFTf4 = a9wpCYS2.NypfFTf();
        Object obj32 = NypfFTf4;
        if (NypfFTf4 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk2 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
            a9wpCYS2.IlzY9q(Nz1TwXGk2);
            obj32 = Nz1TwXGk2;
        }
        bcOBOeMNL bcoboemnl44 = (bcOBOeMNL) obj32;
        Object NypfFTf5 = a9wpCYS2.NypfFTf();
        Object obj33 = NypfFTf5;
        if (NypfFTf5 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk3 = EffectDef_lpDEzQ097.Nz1TwXGk(0L);
            a9wpCYS2.IlzY9q(Nz1TwXGk3);
            obj33 = Nz1TwXGk3;
        }
        bcOBOeMNL bcoboemnl45 = (bcOBOeMNL) obj33;
        Object NypfFTf6 = a9wpCYS2.NypfFTf();
        Object obj34 = NypfFTf6;
        if (NypfFTf6 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk4 = EffectDef_lpDEzQ097.Nz1TwXGk(0L);
            a9wpCYS2.IlzY9q(Nz1TwXGk4);
            obj34 = Nz1TwXGk4;
        }
        bcOBOeMNL bcoboemnl46 = (bcOBOeMNL) obj34;
        Object NypfFTf7 = a9wpCYS2.NypfFTf();
        Object obj35 = NypfFTf7;
        if (NypfFTf7 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk5 = EffectDef_lpDEzQ097.Nz1TwXGk("all");
            a9wpCYS2.IlzY9q(Nz1TwXGk5);
            obj35 = Nz1TwXGk5;
        }
        bcOBOeMNL bcoboemnl47 = (bcOBOeMNL) obj35;
        Object NypfFTf8 = a9wpCYS2.NypfFTf();
        Object obj36 = NypfFTf8;
        if (NypfFTf8 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk6 = EffectDef_lpDEzQ097.Nz1TwXGk(0);
            a9wpCYS2.IlzY9q(Nz1TwXGk6);
            obj36 = Nz1TwXGk6;
        }
        bcOBOeMNL bcoboemnl48 = (bcOBOeMNL) obj36;
        Object NypfFTf9 = a9wpCYS2.NypfFTf();
        Object obj37 = NypfFTf9;
        if (NypfFTf9 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk7 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
            a9wpCYS2.IlzY9q(Nz1TwXGk7);
            obj37 = Nz1TwXGk7;
        }
        bcOBOeMNL bcoboemnl49 = (bcOBOeMNL) obj37;
        Object NypfFTf10 = a9wpCYS2.NypfFTf();
        Object obj38 = NypfFTf10;
        if (NypfFTf10 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk8 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
            a9wpCYS2.IlzY9q(Nz1TwXGk8);
            obj38 = Nz1TwXGk8;
        }
        bcOBOeMNL bcoboemnl50 = (bcOBOeMNL) obj38;
        Object NypfFTf11 = a9wpCYS2.NypfFTf();
        Object obj39 = NypfFTf11;
        if (NypfFTf11 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk9 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
            a9wpCYS2.IlzY9q(Nz1TwXGk9);
            obj39 = Nz1TwXGk9;
        }
        bcOBOeMNL bcoboemnl51 = (bcOBOeMNL) obj39;
        Object NypfFTf12 = a9wpCYS2.NypfFTf();
        Object obj40 = NypfFTf12;
        if (NypfFTf12 == obj30) {
            DataModel_V5wTnZ Nz1TwXGk10 = EffectDef_lpDEzQ097.Nz1TwXGk(0L);
            a9wpCYS2.IlzY9q(Nz1TwXGk10);
            obj40 = Nz1TwXGk10;
        }
        bcOBOeMNL bcoboemnl52 = (bcOBOeMNL) obj40;
        tjvwl whjgU6 = efpUr ? kw71SC.whjgU(UI_f7) : kw71SC.whjgU(4.0f);
        BJ6if9D7 bJ6if9D710 = bJ6if9D7;
        Ag92vGOx1 ag92vGOx111 = ag92vGOx1;
        xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(MediaCodec_X5PRUel.ETXmI(bJ6if9D710.f6rOkeW(ag92vGOx111, djrprtrj20), LyrUgTu, UI_f7, 2), ul9uLJUM6), 23.0f), whjgU6);
        if (!z7 || mnRVUi2.HFMOOd6dn()) {
            j2 = mnRVUi2.ezDzCv6;
        } else {
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            j2 = XcKdE5p6S.ul9uLJUM();
        }
        whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j2, EffectDef_vg0.l844Z);
        int i23 = FLGa5.LyrUgTu;
        xxxBs8 K9OlLG = EffectDef_rFNUJbAal.K9OlLG(whjgU4, 1.0f, Model3D_ts1.qLct9R1Ik(), whjgU6);
        float f25 = (efpUr2 || efpUr || contains) ? 2.0f : z7 ? 1.0f : ezDzCv6;
        if (!efpUr2) {
            if (efpUr) {
                VqSO4Lt3 = Model3D_ts1.qLct9R1Ik();
            } else if (!contains) {
                if (z7) {
                    DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                    VqSO4Lt3 = XcKdE5p6S.QVd7WzeM();
                } else {
                    VqSO4Lt3 = Model3D_ts1.VqSO4Lt();
                }
            }
            xxxBs8 K9OlLG2 = EffectDef_rFNUJbAal.K9OlLG(K9OlLG, f25, VqSO4Lt3, whjgU6);
            String l844Z3 = mnRVUi2.l844Z();
            valueOf = Float.valueOf(ul9uLJUM(bcoboemnl14));
            HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl7) | a9wpCYS2.HFMOOd6dn(bcoboemnl8) | a9wpCYS2.ADIKda(mnRVUi2) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ul9uLJUM(f) | a9wpCYS2.HFMOOd6dn(bcoboemnl11) | a9wpCYS2.HFMOOd6dn(dlg4i2);
            Object NypfFTf13 = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn || NypfFTf13 == obj30) {
                f11 = LyrUgTu;
                f12 = ul9uLJUM6;
                list2 = kpJ6UDC;
                obj4 = obj30;
                djrprtrj5 = djrprtrj20;
                f13 = valueOf;
                MnRVUi mnRVUi9 = mnRVUi2;
                ag92vGOx12 = ag92vGOx111;
                PoseTrack_cuvNvy cuvnvy = new PoseTrack_cuvNvy(mnRVUi9, nxY6Wnl, dlg4i2, bcoboemnl7, bcoboemnl8, bcoboemnl9, bcoboemnl10, f, bcoboemnl11);
                a9wpCYS2.IlzY9q(cuvnvy);
                obj5 = cuvnvy;
            } else {
                f11 = LyrUgTu;
                f12 = ul9uLJUM6;
                list2 = kpJ6UDC;
                obj4 = obj30;
                ag92vGOx12 = ag92vGOx111;
                djrprtrj5 = djrprtrj20;
                f13 = valueOf;
                obj5 = NypfFTf13;
            }
            xxxBs8 whjgU7 = PoseTrack_xSvDYbMr.whjgU(K9OlLG2, l844Z3, f13, (PointerInputEventHandler) obj5);
            BrWb7v ul9uLJUM7 = wu3fxQOM.ul9uLJUM(djrprtrj19, false);
            hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
            SLvc5Mh efpUr6 = a9wpCYS2.efpUr();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU7);
            KJ6awnFR5 QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
            if (a9wpCYS2.JDp16()) {
                a9wpCYS2.tbvUv();
            } else {
                a9wpCYS2.ETXmI(QVd7WzeM2);
            }
            PoseTrack_B4nhmkOZi ADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM7, a9wpCYS2, efpUr6);
            if (!a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, ADIKda3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH4);
            int i24 = 3;
            if (z7) {
                bcoboemnl27 = nxY6Wnl2;
                f14 = 6.0f;
                djrprtrj6 = djrprtrj19;
                Ag92vGOx1 ag92vGOx112 = ag92vGOx12;
                set8 = set9;
                f15 = 4.0f;
                th = null;
                a9wpCYS2.rinpGNjq6(82400531);
                xxxBs8 l844Z4 = K1RHrz.l844Z(ag92vGOx112);
                Object NypfFTf14 = a9wpCYS2.NypfFTf();
                obj6 = obj4;
                Object obj41 = NypfFTf14;
                if (NypfFTf14 == obj6) {
                    efpfma efpfmaVar = new efpfma(22);
                    a9wpCYS2.IlzY9q(efpfmaVar);
                    obj41 = efpfmaVar;
                }
                c = '6';
                EffectDef_wUzRf.f6rOkeW(l844Z4, (dLG4I) obj41, a9wpCYS2, 54);
                if (z8) {
                    a9wpCYS2.rinpGNjq6(83414417);
                    ag92vGOx13 = ag92vGOx112;
                    f16 = 3.0f;
                    ezDzCv62 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx13, 3.0f), 1.0f);
                    DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                    whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ezDzCv62, XcKdE5p6S.wDcZsq, EffectDef_vg0.l844Z);
                    djrprtrj7 = djrprtrj5;
                    bJ6if9D72 = bJ6if9D710;
                    wu3fxQOM.f6rOkeW(bJ6if9D72.f6rOkeW(whjgU5, djrprtrj7), a9wpCYS2, 0);
                    a9wpCYS2.O6GpiiET();
                    i4 = -35804949;
                } else {
                    djrprtrj7 = djrprtrj5;
                    ag92vGOx13 = ag92vGOx112;
                    bJ6if9D72 = bJ6if9D710;
                    f16 = 3.0f;
                    i4 = -35804949;
                    a9wpCYS2.rinpGNjq6(-35804949);
                    a9wpCYS2.O6GpiiET();
                }
                a9wpCYS2.O6GpiiET();
                a9wpCYS3 = a9wpCYS2;
            } else {
                a9wpCYS2.rinpGNjq6(80140755);
                xxxBs8 K9OlLG3 = MediaCodec_X5PRUel.K9OlLG(K1RHrz.l844Z(ag92vGOx12), 6.0f, ezDzCv6, 2);
                wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(i24, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                SLvc5Mh efpUr7 = a9wpCYS2.efpUr();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG3);
                KJ6awnFR5 f6rOkeW7 = aeKBw8qF.f6rOkeW();
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.JDp16()) {
                    a9wpCYS2.ETXmI(f6rOkeW7);
                } else {
                    a9wpCYS2.tbvUv();
                }
                PoseTrack_B4nhmkOZi AAWjF6fH = H6OWkXZ5h.AAWjF6fH(a9wpCYS2, f6rOkeW6, a9wpCYS2, efpUr7);
                if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, AAWjF6fH);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH5);
                PKZt48 f6rOkeW8 = Ads_z ? jW6AA4Gg.f6rOkeW() : contains3 ? EffectDef_yk.DeqBrqJkz() : EffectDef_dw.lfEweIeJ();
                if (Ads_z) {
                    a9wpCYS2.rinpGNjq6(933898493);
                    str11 = ((clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.whjgU())).tghk91g58();
                    a9wpCYS2.O6GpiiET();
                } else {
                    a9wpCYS2.rinpGNjq6(-1044828318);
                    a9wpCYS2.O6GpiiET();
                    str11 = "Group";
                }
                DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
                f14 = 6.0f;
                PoseTrack_kDhNd.f6rOkeW(f6rOkeW8, str11, K1RHrz.wZgCypW(ag92vGOx12, 10.0f), XcKdE5p6S.wDcZsq, a9wpCYS2, 3456, 0);
                String pCMOplmOO4 = mnRVUi.pCMOplmOO();
                long resolveLayerLabelComposeColor = ThemeColorManager.resolveLayerLabelComposeColor(mnRVUi.ezDzCv6, false);
                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(9);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
                Ag92vGOx1 ag92vGOx113 = ag92vGOx12;
                f15 = 4.0f;
                Object obj42 = obj4;
                set8 = set9;
                bcoboemnl27 = nxY6Wnl2;
                djrprtrj6 = djrprtrj19;
                PoseTrack_SOH0xex.whjgU(pCMOplmOO4, new LayoutWeightElement(1.0f, false), resolveLayerLabelComposeColor, kYyJL6z2, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 24960, 241576);
                PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS;
                if (((Set) bcoboemnl20.getValue()).contains(mnRVUi.l844Z())) {
                    a9wpCYS11.rinpGNjq6(-1113085499);
                    th = null;
                    EffectDef_vg0.QVd7WzeM(null, 11.0f, a9wpCYS11, 48, 1);
                } else {
                    th = null;
                    a9wpCYS11.rinpGNjq6(-1231044436);
                }
                a9wpCYS11.O6GpiiET();
                a9wpCYS11.rGxYDgGQl();
                a9wpCYS11.O6GpiiET();
                djrprtrj7 = djrprtrj5;
                ag92vGOx13 = ag92vGOx113;
                bJ6if9D72 = bJ6if9D710;
                obj6 = obj42;
                f16 = 3.0f;
                i4 = -35804949;
                c = '6';
                a9wpCYS3 = a9wpCYS11;
            }
            if (((Boolean) bcoboemnl21.getValue()).booleanValue()) {
                a9wpCYS3.rinpGNjq6(84640994);
                String f6rOkeW9 = mnRVUi.f6rOkeW();
                if (f6rOkeW9 == null) {
                    a9wpCYS3.rinpGNjq6(84644806);
                    a9wpCYS3.O6GpiiET();
                    i17 = i;
                    f24 = f3;
                    ag92vGOx14 = ag92vGOx13;
                    f18 = f16;
                    bJ6if9D73 = bJ6if9D72;
                    djrprtrj8 = djrprtrj7;
                    r66 = th;
                    obj27 = obj6;
                    a9wpCYS9 = a9wpCYS3;
                    oeH2scV0n3 = oeH2scV0n;
                } else {
                    a9wpCYS3.rinpGNjq6(84644807);
                    ThemeColorManager.recordWaveformTrackColor(f6rOkeW9, mnRVUi.ezDzCv6);
                    long UgSSdblux4 = mnRVUi.UgSSdblux();
                    long ADIKda4 = mnRVUi.ADIKda();
                    long ezDzCv63 = mnRVUi.ezDzCv6();
                    long whjgU8 = mnRVUi.whjgU();
                    boolean ul9uLJUM8 = a9wpCYS3.ul9uLJUM(f3) | a9wpCYS3.HFMOOd6dn(oeH2scV0n) | a9wpCYS3.l844Z(i) | a9wpCYS3.ul9uLJUM(f) | a9wpCYS3.ADIKda(mnRVUi) | a9wpCYS3.ul9uLJUM(f4);
                    Object NypfFTf15 = a9wpCYS3.NypfFTf();
                    if (ul9uLJUM8 || NypfFTf15 == obj6) {
                        ag92vGOx14 = ag92vGOx13;
                        final int i25 = 0;
                        bJ6if9D78 = bJ6if9D72;
                        djrprtrj15 = djrprtrj7;
                        f18 = 3.0f;
                        c2 = 384;
                        OeH2scV0n oeH2scV0n4 = new OeH2scV0n() { // from class: hp6qu
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i26 = i25;
                                bcOBOeMNL bcoboemnl53 = bcoboemnl22;
                                int i27 = i;
                                OeH2scV0n oeH2scV0n5 = oeH2scV0n;
                                float f26 = f;
                                float f27 = f3;
                                float f28 = f4;
                                MnRVUi mnRVUi10 = mnRVUi;
                                switch (i26) {
                                    case 0:
                                        float wZgCypW = (-TimelineKeyframeEngine.yzolvGg(f27, f26, oeH2scV0n5, i27, bcoboemnl53)) - TimelineKeyframeEngine.wZgCypW(mnRVUi10.ul9uLJUM, f26);
                                        return new PZx69Wt(wZgCypW, f28 + wZgCypW);
                                    default:
                                        float wZgCypW2 = (-TimelineKeyframeEngine.yzolvGg(f27, f26, oeH2scV0n5, i27, bcoboemnl53)) - TimelineKeyframeEngine.wZgCypW(mnRVUi10.ul9uLJUM, f26);
                                        return new PZx69Wt(wZgCypW2, f28 + wZgCypW2);
                                }
                            }
                        };
                        a9wpCYS3.IlzY9q(oeH2scV0n4);
                        NypfFTf15 = oeH2scV0n4;
                    } else {
                        ag92vGOx14 = ag92vGOx13;
                        bJ6if9D78 = bJ6if9D72;
                        djrprtrj15 = djrprtrj7;
                        c2 = 384;
                        f18 = 3.0f;
                    }
                    i17 = i;
                    f24 = f3;
                    obj27 = obj6;
                    PoseTrack_A9wpCYS a9wpCYS12 = a9wpCYS3;
                    djrprtrj8 = djrprtrj15;
                    bJ6if9D73 = bJ6if9D78;
                    r66 = null;
                    oeH2scV0n3 = oeH2scV0n;
                    EffectDef_q6Jrxn.f6rOkeW(f6rOkeW9, UgSSdblux4, ADIKda4, ezDzCv63, whjgU8, (OeH2scV0n) NypfFTf15, K1RHrz.l844Z(ag92vGOx14), a9wpCYS12, 1572864);
                    a9wpCYS9 = a9wpCYS12;
                    a9wpCYS9.O6GpiiET();
                }
                String AAWjF6fH2 = mnRVUi.AAWjF6fH();
                if (AAWjF6fH2 == null) {
                    a9wpCYS9.rinpGNjq6(85728597);
                    a9wpCYS9.O6GpiiET();
                    a9wpCYS4 = a9wpCYS9;
                } else {
                    a9wpCYS9.rinpGNjq6(85728598);
                    EffectDef_q6Jrxn.LyrUgTu(AAWjF6fH2, mnRVUi.UgSSdblux(), mnRVUi.ADIKda(), mnRVUi.QVd7WzeM(), K1RHrz.l844Z(ag92vGOx14), a9wpCYS, 24576);
                    a9wpCYS4 = a9wpCYS;
                    a9wpCYS4.O6GpiiET();
                }
                if (z7) {
                    f17 = f;
                    mnRVUi3 = mnRVUi;
                    str4 = str3;
                    obj7 = obj27;
                    i5 = -35804949;
                    a9wpCYS4.rinpGNjq6(-35804949);
                    a9wpCYS4.O6GpiiET();
                } else {
                    a9wpCYS4.rinpGNjq6(1526812420);
                    str4 = str3;
                    if (str4 == null) {
                        a9wpCYS4.rinpGNjq6(86544765);
                        a9wpCYS4.O6GpiiET();
                        f17 = f;
                        mnRVUi3 = mnRVUi;
                        obj7 = obj27;
                    } else {
                        a9wpCYS4.rinpGNjq6(86544766);
                        f17 = f;
                        mnRVUi3 = mnRVUi;
                        boolean ul9uLJUM9 = a9wpCYS4.ul9uLJUM(f24) | a9wpCYS4.HFMOOd6dn(oeH2scV0n3) | a9wpCYS4.l844Z(i17) | a9wpCYS4.ul9uLJUM(f17) | a9wpCYS4.ADIKda(mnRVUi3) | a9wpCYS4.ul9uLJUM(f4);
                        Object NypfFTf16 = a9wpCYS4.NypfFTf();
                        obj7 = obj27;
                        if (ul9uLJUM9 || NypfFTf16 == obj7) {
                            final int i26 = 1;
                            final int i27 = i17;
                            final float f26 = f24;
                            final OeH2scV0n oeH2scV0n5 = oeH2scV0n3;
                            OeH2scV0n oeH2scV0n6 = new OeH2scV0n() { // from class: hp6qu
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i262 = i26;
                                    bcOBOeMNL bcoboemnl53 = bcoboemnl22;
                                    int i272 = i27;
                                    OeH2scV0n oeH2scV0n52 = oeH2scV0n5;
                                    float f262 = f17;
                                    float f27 = f26;
                                    float f28 = f4;
                                    MnRVUi mnRVUi10 = mnRVUi3;
                                    switch (i262) {
                                        case 0:
                                            float wZgCypW = (-TimelineKeyframeEngine.yzolvGg(f27, f262, oeH2scV0n52, i272, bcoboemnl53)) - TimelineKeyframeEngine.wZgCypW(mnRVUi10.ul9uLJUM, f262);
                                            return new PZx69Wt(wZgCypW, f28 + wZgCypW);
                                        default:
                                            float wZgCypW2 = (-TimelineKeyframeEngine.yzolvGg(f27, f262, oeH2scV0n52, i272, bcoboemnl53)) - TimelineKeyframeEngine.wZgCypW(mnRVUi10.ul9uLJUM, f262);
                                            return new PZx69Wt(wZgCypW2, f28 + wZgCypW2);
                                    }
                                }
                            };
                            f17 = f17;
                            a9wpCYS4.IlzY9q(oeH2scV0n6);
                            NypfFTf16 = oeH2scV0n6;
                        }
                        rGxYDgGQl(str4, (OeH2scV0n) NypfFTf16, K1RHrz.l844Z(ag92vGOx14), a9wpCYS4, 384);
                        a9wpCYS4.O6GpiiET();
                    }
                    a9wpCYS4.O6GpiiET();
                    i5 = -35804949;
                }
            } else {
                f17 = f;
                ag92vGOx14 = ag92vGOx13;
                f18 = f16;
                i5 = i4;
                bJ6if9D73 = bJ6if9D72;
                djrprtrj8 = djrprtrj7;
                r66 = th;
                obj7 = obj6;
                a9wpCYS4 = a9wpCYS3;
                str4 = str3;
                mnRVUi3 = mnRVUi;
                a9wpCYS4.rinpGNjq6(i5);
            }
            a9wpCYS4.O6GpiiET();
            ul9uLJUM = mnRVUi3.ul9uLJUM();
            if (ul9uLJUM != null) {
                a9wpCYS4.rinpGNjq6(87814122);
            } else {
                a9wpCYS4.rinpGNjq6(87814123);
                final long ETXmI = ul9uLJUM.ETXmI() - mnRVUi3.UgSSdblux();
                if (ETXmI < 0) {
                    ETXmI = 0;
                }
                final long rDKpR1 = EffectDef_p54LN8d.rDKpR1(ul9uLJUM.yzolvGg() + 1, mnRVUi3.ADIKda());
                long ADIKda5 = mnRVUi3.ADIKda() - rDKpR1;
                if (ADIKda5 < 0) {
                    ADIKda5 = 0;
                }
                if (ETXmI > 0 || ADIKda5 > 0 || ul9uLJUM.isEmpty()) {
                    a9wpCYS4.rinpGNjq6(-605137289);
                    xxxBs8 l844Z5 = K1RHrz.l844Z(ag92vGOx14);
                    boolean ADIKda6 = a9wpCYS4.ADIKda(ul9uLJUM) | a9wpCYS4.UgSSdblux(ETXmI) | a9wpCYS4.ul9uLJUM(f17) | a9wpCYS4.UgSSdblux(ADIKda5) | a9wpCYS4.UgSSdblux(rDKpR1) | a9wpCYS4.ADIKda(mnRVUi3);
                    Object NypfFTf17 = a9wpCYS4.NypfFTf();
                    if (ADIKda6 || NypfFTf17 == obj7) {
                        xxxbs8 = l844Z5;
                        final float f27 = f17;
                        final long j3 = ADIKda5;
                        obj8 = new dLG4I() { // from class: PxELm
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj43) {
                                GH189hEdB gH189hEdB = (GH189hEdB) obj43;
                                gH189hEdB.getClass();
                                boolean isEmpty = wGMl1V.this.isEmpty();
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                if (isEmpty) {
                                    GH189hEdB.IexGxNR(gH189hEdB, XcKdE5p6S.UhKhm3qDn, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.VAR);
                                    return rHta768t;
                                }
                                long j4 = ETXmI;
                                float f28 = f27;
                                if (j4 > 0) {
                                    long j5 = XcKdE5p6S.UhKhm3qDn;
                                    float wZgCypW = TimelineKeyframeEngine.wZgCypW(j4, f28);
                                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                    GH189hEdB.IexGxNR(gH189hEdB, j5, 0L, (Float.floatToRawIntBits(wZgCypW) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, Token.DO);
                                }
                                if (j3 > 0) {
                                    float wZgCypW2 = TimelineKeyframeEngine.wZgCypW(rDKpR1 - mnRVUi.ul9uLJUM, f28);
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - wZgCypW2;
                                    float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                    GH189hEdB.IexGxNR(gH189hEdB, XcKdE5p6S.UhKhm3qDn, (Float.floatToRawIntBits(wZgCypW2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS4.IlzY9q(obj8);
                    } else {
                        obj8 = NypfFTf17;
                        xxxbs8 = l844Z5;
                    }
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) obj8, a9wpCYS4, 6);
                } else {
                    a9wpCYS4.rinpGNjq6(-729134065);
                }
                a9wpCYS4.O6GpiiET();
            }
            a9wpCYS4.O6GpiiET();
            if (z7) {
                a9wpCYS4.rinpGNjq6(89840314);
                if (T2AXuk0.w1oFEcp8(mnRVUi.l844Z(), "adj_")) {
                    List<HyAptSK> list8 = (List) map4.get(mnRVUi.l844Z());
                    if (list8 == null) {
                        list8 = isrlw8zyg;
                    }
                    i15 = 10;
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                    for (HyAptSK hyAptSK : list8) {
                        List list9 = EffectDef_X5eGk7w.f6rOkeW;
                        ObpsH whjgU9 = EffectDef_X5eGk7w.whjgU(hyAptSK.HFMOOd6dn());
                        if (whjgU9 == null || (HFMOOd6dn2 = whjgU9.whjgU) == null) {
                            HFMOOd6dn2 = hyAptSK.HFMOOd6dn();
                        }
                        arrayList6.add(HFMOOd6dn2);
                    }
                    pCMOplmOO = !arrayList6.isEmpty() ? cJndfciT.VqSO4Lt(mnRVUi.pCMOplmOO(), " (", BVWVeKmIb.RB9Whqf(arrayList6, ", ", null, null, null, 62), ")") : mnRVUi.pCMOplmOO();
                } else {
                    i15 = 10;
                    pCMOplmOO = mnRVUi.pCMOplmOO();
                }
                if (set5.contains(mnRVUi.l844Z())) {
                    pCMOplmOO = lwH0w.ETXmI("↳ ", pCMOplmOO);
                }
                boolean contains5 = set4.contains(mnRVUi.l844Z());
                boolean contains6 = ((Set) bcoboemnl20.getValue()).contains(mnRVUi.l844Z());
                float f28 = (contains5 ? 14.0f : ezDzCv6) + (contains6 ? 15.0f : ezDzCv6);
                boolean z9 = str4 != null;
                int i28 = FLGa5.LyrUgTu;
                boolean z10 = z9;
                long resolveLayerLabelComposeColor2 = ThemeColorManager.resolveLayerLabelComposeColor(mnRVUi.ezDzCv6, z10);
                long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(i15);
                ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                ZSYDwg6 UhKhm3qDn = EffectDef_ts0.UhKhm3qDn();
                Object obj43 = obj7;
                long kYyJL6z4 = EffectDef_swMCD5Wa.kYyJL6z(i15);
                Ag92vGOx1 ag92vGOx114 = ag92vGOx14;
                BJ6if9D7 bJ6if9D711 = bJ6if9D73;
                dJrprtRJ djrprtrj21 = djrprtrj8;
                djrprtrj9 = djrprtrj21;
                obj9 = obj43;
                PoseTrack_SOH0xex.whjgU(pCMOplmOO, MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D711.f6rOkeW(ag92vGOx114, djrprtrj21), z10 ? 35.75f : f14, ezDzCv6, f14 + f28, ezDzCv6, 10), resolveLayerLabelComposeColor2, kYyJL6z3, null, UhKhm3qDn, null, 0L, null, kYyJL6z4, 2, false, 1, 0, null, z10 ? wDcZsq() : UI_exqX7Ra.f6rOkeW(), a9wpCYS, 1597824, 25008, 108456);
                if (contains5) {
                    a9wpCYS.rinpGNjq6(92564811);
                    PKZt48 pKZt48 = (PKZt48) jW6AA4Gg.pCMOplmOO.getValue();
                    DataModel_V5wTnZ v5wTnZ5 = XcKdE5p6S.f6rOkeW;
                    djrprtrj14 = djrprtrj4;
                    ag92vGOx15 = ag92vGOx114;
                    bJ6if9D74 = bJ6if9D711;
                    PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D74.f6rOkeW(ag92vGOx15, djrprtrj14), ezDzCv6, ezDzCv6, 4.0f, ezDzCv6, 11), 10.0f), XcKdE5p6S.f6rOkeW(), a9wpCYS, 3120, 0);
                    a9wpCYS5 = a9wpCYS;
                    a9wpCYS5.O6GpiiET();
                    i16 = -35804949;
                } else {
                    a9wpCYS5 = a9wpCYS;
                    djrprtrj14 = djrprtrj4;
                    ag92vGOx15 = ag92vGOx114;
                    bJ6if9D74 = bJ6if9D711;
                    i16 = -35804949;
                    a9wpCYS5.rinpGNjq6(-35804949);
                    a9wpCYS5.O6GpiiET();
                }
                if (contains6) {
                    a9wpCYS5.rinpGNjq6(93048163);
                    EffectDef_vg0.QVd7WzeM(MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D74.f6rOkeW(ag92vGOx15, djrprtrj14), ezDzCv6, ezDzCv6, contains5 ? 18.0f : f15, ezDzCv6, 11), 11.0f, a9wpCYS5, 48, 0);
                } else {
                    a9wpCYS5.rinpGNjq6(i16);
                }
                a9wpCYS5.O6GpiiET();
            } else {
                a9wpCYS5 = a9wpCYS4;
                obj9 = obj7;
                ag92vGOx15 = ag92vGOx14;
                bJ6if9D74 = bJ6if9D73;
                djrprtrj9 = djrprtrj8;
                a9wpCYS5.rinpGNjq6(i5);
            }
            a9wpCYS5.O6GpiiET();
            dJrprtRJ djrprtrj22 = djrprtrj9;
            xxxBs8 l844Z6 = K1RHrz.l844Z(bJ6if9D74.f6rOkeW(ag92vGOx15, djrprtrj22));
            String l844Z7 = mnRVUi.l844Z();
            Float valueOf3 = Float.valueOf(ul9uLJUM(bcoboemnl14));
            bcOBOeMNL bcoboemnl53 = bcoboemnl27;
            l844Z = a9wpCYS5.l844Z(i) | a9wpCYS5.HFMOOd6dn(bcoboemnl9) | a9wpCYS5.ADIKda(mnRVUi) | a9wpCYS5.HFMOOd6dn(bcoboemnl10) | a9wpCYS5.HFMOOd6dn(bcoboemnl15) | a9wpCYS5.HFMOOd6dn(bcoboemnl53) | a9wpCYS5.ul9uLJUM(f) | a9wpCYS5.HFMOOd6dn(bcoboemnl16) | a9wpCYS5.HFMOOd6dn(bcoboemnl17) | a9wpCYS5.UgSSdblux(j) | a9wpCYS5.HFMOOd6dn(bcoboemnl18) | a9wpCYS5.HFMOOd6dn(bcoboemnl19);
            Object NypfFTf18 = a9wpCYS.NypfFTf();
            if (l844Z) {
                obj10 = obj9;
                if (NypfFTf18 != obj10) {
                    obj11 = obj10;
                    xxxbs82 = l844Z6;
                    str5 = l844Z7;
                    f19 = valueOf3;
                    ag92vGOx16 = ag92vGOx15;
                    bJ6if9D75 = bJ6if9D74;
                    djrprtrj10 = djrprtrj22;
                    a9wpCYS6 = a9wpCYS;
                    wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.whjgU(xxxbs82, str5, f19, (PointerInputEventHandler) NypfFTf18), a9wpCYS6, 0);
                    a9wpCYS6.rGxYDgGQl();
                    PoseTrack_A9wpCYS a9wpCYS13 = a9wpCYS6;
                    pCMOplmOO(f2, oeH2scV0n, i, bcoboemnl9, set6, f, bcoboemnl7, bcoboemnl8, bcoboemnl11, bcoboemnl23, bcoboemnl15, bcoboemnl16, bcoboemnl17, bcoboemnl10, j, bcoboemnl18, bcoboemnl19, bcoboemnl14, mnRVUi, list2, set8, a9wpCYS13);
                    PoseTrack_A9wpCYS a9wpCYS14 = a9wpCYS13;
                    if (efpUr) {
                        a9wpCYS14.rinpGNjq6(1085862399);
                        Object NypfFTf19 = a9wpCYS14.NypfFTf();
                        obj12 = obj11;
                        if (NypfFTf19 == obj12) {
                            NypfFTf19 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
                            a9wpCYS14.IlzY9q(NypfFTf19);
                        }
                        bcOBOeMNL bcoboemnl54 = (bcOBOeMNL) NypfFTf19;
                        Object NypfFTf20 = a9wpCYS14.NypfFTf();
                        if (NypfFTf20 == obj12) {
                            NypfFTf20 = EffectDef_lpDEzQ097.Nz1TwXGk(r66);
                            a9wpCYS14.IlzY9q(NypfFTf20);
                        }
                        bcOBOeMNL bcoboemnl55 = (bcOBOeMNL) NypfFTf20;
                        Ag92vGOx1 ag92vGOx115 = ag92vGOx16;
                        BJ6if9D7 bJ6if9D712 = bJ6if9D75;
                        dJrprtRJ djrprtrj23 = djrprtrj10;
                        bJ6if9D76 = bJ6if9D712;
                        xxxBs8 pCMOplmOO5 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(MediaCodec_X5PRUel.ETXmI(bJ6if9D712.f6rOkeW(ag92vGOx115, djrprtrj23), f11 - 14.0f, ezDzCv6, 2), 14.0f), 23.0f);
                        int i29 = FLGa5.LyrUgTu;
                        xxxBs8 whjgU10 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO5, Model3D_ts1.qLct9R1Ik(), kw71SC.ezDzCv6(7.0f, ezDzCv6, 6));
                        String l844Z8 = mnRVUi.l844Z();
                        Float valueOf4 = Float.valueOf(ul9uLJUM(bcoboemnl14));
                        boolean HFMOOd6dn4 = a9wpCYS14.HFMOOd6dn(bcoboemnl12) | a9wpCYS14.ADIKda(mnRVUi) | a9wpCYS14.HFMOOd6dn(bcoboemnl10) | a9wpCYS14.ul9uLJUM(f) | a9wpCYS14.l844Z(i) | a9wpCYS14.HFMOOd6dn(bcoboemnl13);
                        Object NypfFTf21 = a9wpCYS14.NypfFTf();
                        if (HFMOOd6dn4 || NypfFTf21 == obj12) {
                            djrprtrj13 = djrprtrj23;
                            f23 = valueOf4;
                            i14 = i;
                            bcoboemnl41 = bcoboemnl12;
                            bcoboemnl42 = bcoboemnl55;
                            Timeline_UJfEUEj0 uJfEUEj0 = new Timeline_UJfEUEj0(mnRVUi, bcoboemnl41, bcoboemnl42, bcoboemnl10, bcoboemnl54, f, i14, bcoboemnl13, 0);
                            a9wpCYS14.IlzY9q(uJfEUEj0);
                            NypfFTf21 = uJfEUEj0;
                        } else {
                            f23 = valueOf4;
                            djrprtrj13 = djrprtrj23;
                            i14 = i;
                            bcoboemnl41 = bcoboemnl12;
                            bcoboemnl42 = bcoboemnl55;
                        }
                        xxxBs8 whjgU11 = PoseTrack_xSvDYbMr.whjgU(whjgU10, l844Z8, f23, (PointerInputEventHandler) NypfFTf21);
                        dJrprtRJ djrprtrj24 = DepthMeshTextureRenderer.wZgCypW;
                        BrWb7v ul9uLJUM10 = wu3fxQOM.ul9uLJUM(djrprtrj24, false);
                        int hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS14));
                        SLvc5Mh efpUr8 = a9wpCYS14.efpUr();
                        xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS14, whjgU11);
                        bcOBOeMNL bcoboemnl56 = bcoboemnl42;
                        KJ6awnFR5 QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS14);
                        if (a9wpCYS14.JDp16()) {
                            a9wpCYS14.ETXmI(QVd7WzeM3);
                        } else {
                            a9wpCYS14.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda7 = H6OWkXZ5h.ADIKda(a9wpCYS14, ul9uLJUM10, a9wpCYS14, efpUr8);
                        if (a9wpCYS14.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS14.NypfFTf(), Integer.valueOf(hashCode6))) {
                            v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS14, hashCode6, ADIKda7);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS14, aeKBw8qF.whjgU(), hnbcH6);
                        xxxBs8 wZgCypW = K1RHrz.wZgCypW(ag92vGOx115, 5.0f);
                        Object NypfFTf22 = a9wpCYS14.NypfFTf();
                        if (NypfFTf22 == obj12) {
                            NypfFTf22 = new efpfma(23);
                            a9wpCYS14.IlzY9q(NypfFTf22);
                        }
                        EffectDef_wUzRf.f6rOkeW(wZgCypW, (dLG4I) NypfFTf22, a9wpCYS14, 54);
                        a9wpCYS14.rGxYDgGQl();
                        dJrprtRJ djrprtrj25 = djrprtrj13;
                        xxxBs8 whjgU12 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(MediaCodec_X5PRUel.ETXmI(bJ6if9D76.f6rOkeW(ag92vGOx115, djrprtrj25), f11 + f12, ezDzCv6, 2), 14.0f), 23.0f), Model3D_ts1.qLct9R1Ik(), kw71SC.ezDzCv6(ezDzCv6, 7.0f, 9));
                        String l844Z9 = mnRVUi.l844Z();
                        Float valueOf5 = Float.valueOf(ul9uLJUM(bcoboemnl14));
                        boolean HFMOOd6dn5 = a9wpCYS14.HFMOOd6dn(bcoboemnl41) | a9wpCYS14.ADIKda(mnRVUi) | a9wpCYS14.HFMOOd6dn(bcoboemnl10) | a9wpCYS14.ul9uLJUM(f) | a9wpCYS14.l844Z(i14) | a9wpCYS14.HFMOOd6dn(bcoboemnl13);
                        Object NypfFTf23 = a9wpCYS14.NypfFTf();
                        if (HFMOOd6dn5 || NypfFTf23 == obj12) {
                            djrprtrj11 = djrprtrj25;
                            Timeline_UJfEUEj0 uJfEUEj02 = new Timeline_UJfEUEj0(mnRVUi, bcoboemnl41, bcoboemnl56, bcoboemnl10, bcoboemnl54, f, i14, bcoboemnl13, 1);
                            mnRVUi4 = mnRVUi;
                            f20 = f;
                            a9wpCYS14.IlzY9q(uJfEUEj02);
                            NypfFTf23 = uJfEUEj02;
                        } else {
                            mnRVUi4 = mnRVUi;
                            djrprtrj11 = djrprtrj25;
                            f20 = f;
                        }
                        xxxBs8 whjgU13 = PoseTrack_xSvDYbMr.whjgU(whjgU12, l844Z9, valueOf5, (PointerInputEventHandler) NypfFTf23);
                        i6 = 0;
                        BrWb7v ul9uLJUM11 = wu3fxQOM.ul9uLJUM(djrprtrj24, false);
                        int hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS14));
                        SLvc5Mh efpUr9 = a9wpCYS14.efpUr();
                        xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS14, whjgU13);
                        KJ6awnFR5 f6rOkeW10 = aeKBw8qF.f6rOkeW();
                        a9wpCYS14.WfEYtijf();
                        if (a9wpCYS14.JDp16()) {
                            a9wpCYS14.ETXmI(f6rOkeW10);
                        } else {
                            a9wpCYS14.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda8 = H6OWkXZ5h.ADIKda(a9wpCYS14, ul9uLJUM11, a9wpCYS14, efpUr9);
                        if (a9wpCYS14.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS14.NypfFTf(), Integer.valueOf(hashCode7))) {
                            v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS14, hashCode7, ADIKda8);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS14, aeKBw8qF.whjgU(), hnbcH7);
                        ag92vGOx17 = ag92vGOx115;
                        xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx17, 5.0f);
                        Object NypfFTf24 = a9wpCYS14.NypfFTf();
                        if (NypfFTf24 == obj12) {
                            NypfFTf24 = new efpfma(24);
                            a9wpCYS14.IlzY9q(NypfFTf24);
                        }
                        EffectDef_wUzRf.f6rOkeW(wZgCypW2, (dLG4I) NypfFTf24, a9wpCYS14, 54);
                        a9wpCYS14.rGxYDgGQl();
                    } else {
                        mnRVUi4 = mnRVUi;
                        f20 = f;
                        ag92vGOx17 = ag92vGOx16;
                        bJ6if9D76 = bJ6if9D75;
                        djrprtrj11 = djrprtrj10;
                        obj12 = obj11;
                        i6 = 0;
                        a9wpCYS14.rinpGNjq6(944655601);
                    }
                    a9wpCYS14.O6GpiiET();
                    a9wpCYS14.rGxYDgGQl();
                    if (contains2) {
                        a9wpCYS14.rinpGNjq6(1147919777);
                        ArrayList ezDzCv64 = ezDzCv6(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi4.l844Z());
                        int size3 = ezDzCv64.size();
                        int i30 = i6;
                        int i31 = i30;
                        while (i31 < size3) {
                            Object obj44 = ezDzCv64.get(i31);
                            int i32 = i31 + 1;
                            int i33 = i30 + 1;
                            if (i30 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw r66;
                            }
                            DYomg81R dYomg81R2 = (DYomg81R) obj44;
                            final String str13 = dYomg81R2.whjgU;
                            List whjgU14 = dYomg81R2.whjgU();
                            a9wpCYS14.QsFrG(-1896345768, str13);
                            int i34 = i30;
                            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(whjgU14, a9wpCYS14);
                            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Integer.valueOf(i34), a9wpCYS14);
                            boolean HFMOOd6dn6 = a9wpCYS14.HFMOOd6dn(dYomg81R2.f6rOkeW());
                            Object NypfFTf25 = a9wpCYS14.NypfFTf();
                            ArrayList arrayList7 = ezDzCv64;
                            if (HFMOOd6dn6 || NypfFTf25 == obj12) {
                                String f6rOkeW11 = dYomg81R2.f6rOkeW();
                                DataModel_V5wTnZ v5wTnZ6 = XcKdE5p6S.f6rOkeW;
                                NypfFTf25 = VflyhM.f6rOkeW(vflyhM, f6rOkeW11, new k9aSAXlAz(XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(8), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
                                a9wpCYS14.IlzY9q(NypfFTf25);
                            }
                            QM13DLl5f qM13DLl5f2 = (QM13DLl5f) NypfFTf25;
                            Object NypfFTf26 = a9wpCYS14.NypfFTf();
                            if (NypfFTf26 == obj12) {
                                NypfFTf26 = new ArrayList();
                                a9wpCYS14.IlzY9q(NypfFTf26);
                            }
                            List list10 = (List) NypfFTf26;
                            Object NypfFTf27 = a9wpCYS14.NypfFTf();
                            if (NypfFTf27 == obj12) {
                                NypfFTf27 = EffectDef_lpDEzQ097.Nz1TwXGk(r66);
                                a9wpCYS14.IlzY9q(NypfFTf27);
                            }
                            bcOBOeMNL bcoboemnl57 = (bcOBOeMNL) NypfFTf27;
                            Object NypfFTf28 = a9wpCYS14.NypfFTf();
                            if (NypfFTf28 == obj12) {
                                NypfFTf28 = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf2);
                                a9wpCYS14.IlzY9q(NypfFTf28);
                            }
                            bcOBOeMNL bcoboemnl58 = (bcOBOeMNL) NypfFTf28;
                            String str14 = (String) dlg4i3.invoke(str13);
                            Object NypfFTf29 = a9wpCYS14.NypfFTf();
                            if (NypfFTf29 == obj12) {
                                NypfFTf29 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                a9wpCYS14.IlzY9q(NypfFTf29);
                            }
                            bcOBOeMNL bcoboemnl59 = (bcOBOeMNL) NypfFTf29;
                            int i35 = size3;
                            UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx17, 1.0f);
                            xxxBs8 pCMOplmOO6 = K1RHrz.pCMOplmOO(UgSSdblux3, 24.0f);
                            Object[] objArr2 = {mnRVUi4.l844Z(), str13, Float.valueOf(ul9uLJUM(bcoboemnl14))};
                            boolean HFMOOd6dn7 = a9wpCYS14.HFMOOd6dn(nxY6Wnl3) | a9wpCYS14.ul9uLJUM(f20) | a9wpCYS14.HFMOOd6dn(bcoboemnl24) | a9wpCYS14.HFMOOd6dn(bcoboemnl25) | a9wpCYS14.HFMOOd6dn(rIs4oPKOG) | a9wpCYS14.ADIKda(mnRVUi4) | a9wpCYS14.HFMOOd6dn(nxY6Wnl4) | a9wpCYS14.HFMOOd6dn(bcoboemnl23) | a9wpCYS14.HFMOOd6dn(str13);
                            Object NypfFTf30 = a9wpCYS14.NypfFTf();
                            if (HFMOOd6dn7 || NypfFTf30 == obj12) {
                                xxxbs83 = pCMOplmOO6;
                                bcoboemnl28 = bcoboemnl59;
                                i7 = i35;
                                dYomg81R = dYomg81R2;
                                list3 = whjgU14;
                                MnRVUi mnRVUi10 = mnRVUi4;
                                float f29 = f20;
                                ag92vGOx18 = ag92vGOx17;
                                qM13DLl5f = qM13DLl5f2;
                                obj13 = obj12;
                                bcoboemnl29 = bcoboemnl58;
                                bcoboemnl30 = bcoboemnl10;
                                bcoboemnl31 = bcoboemnl25;
                                list4 = list10;
                                NypfFTf30 = new PoseTrack_U4mDyNAu4(nxY6Wnl3, f29, mnRVUi10, nxY6Wnl4, ku1ncc8j, str13, bcoboemnl24, rIs4oPKOG, bcoboemnl31, bcoboemnl23);
                                bcoboemnl32 = nxY6Wnl3;
                                mnRVUi5 = mnRVUi10;
                                f21 = f29;
                                bcoboemnl33 = nxY6Wnl4;
                                bcoboemnl34 = bcoboemnl24;
                                str13 = str13;
                                rIs4oPKOG2 = rIs4oPKOG;
                                a9wpCYS14.IlzY9q(NypfFTf30);
                            } else {
                                xxxbs83 = pCMOplmOO6;
                                bcoboemnl28 = bcoboemnl59;
                                i7 = i35;
                                dYomg81R = dYomg81R2;
                                list3 = whjgU14;
                                f21 = f20;
                                ag92vGOx18 = ag92vGOx17;
                                qM13DLl5f = qM13DLl5f2;
                                obj13 = obj12;
                                bcoboemnl29 = bcoboemnl58;
                                bcoboemnl30 = bcoboemnl10;
                                bcoboemnl31 = bcoboemnl25;
                                bcoboemnl32 = nxY6Wnl3;
                                list4 = list10;
                                mnRVUi5 = mnRVUi4;
                                rIs4oPKOG2 = rIs4oPKOG;
                                bcoboemnl33 = nxY6Wnl4;
                                bcoboemnl34 = bcoboemnl24;
                            }
                            xxxBs8 ezDzCv65 = PoseTrack_xSvDYbMr.ezDzCv6(xxxbs83, objArr2, (PointerInputEventHandler) NypfFTf30);
                            Object[] objArr3 = {mnRVUi5.l844Z(), str13, Float.valueOf(ul9uLJUM(bcoboemnl14))};
                            boolean ADIKda9 = a9wpCYS14.ADIKda(list4) | a9wpCYS14.HFMOOd6dn(bcoboemnl32) | a9wpCYS14.ul9uLJUM(f21) | a9wpCYS14.HFMOOd6dn(bcoboemnl34) | a9wpCYS14.HFMOOd6dn(bcoboemnl31) | a9wpCYS14.HFMOOd6dn(rIs4oPKOG2) | a9wpCYS14.ADIKda(mnRVUi5) | a9wpCYS14.HFMOOd6dn(bcoboemnl33) | a9wpCYS14.HFMOOd6dn(str13) | a9wpCYS14.HFMOOd6dn(bcoboemnl30) | a9wpCYS14.l844Z(i) | a9wpCYS14.UgSSdblux(j) | a9wpCYS14.HFMOOd6dn(bcoboemnl18);
                            Object NypfFTf31 = a9wpCYS14.NypfFTf();
                            Object obj45 = obj13;
                            if (ADIKda9 || NypfFTf31 == obj45) {
                                arrayList = arrayList7;
                                xxxbs84 = ezDzCv65;
                                obj14 = obj45;
                                objArr = objArr3;
                                bJ6if9D77 = bJ6if9D76;
                                bcoboemnl35 = bcoboemnl28;
                                String str15 = str13;
                                NypfFTf31 = new PoseTrack_N9H5giK(list4, bcoboemnl32, f21, bcoboemnl34, mnRVUi, bcoboemnl33, ku1ncc8j, str15, bcoboemnl57, rIs4oPKOG2, bcoboemnl31, bcoboemnl29, bcoboemnl30, i, j, bcoboemnl18);
                                PoseTrack_A9wpCYS a9wpCYS15 = a9wpCYS;
                                bcoboemnl36 = bcoboemnl32;
                                f22 = f21;
                                mnRVUi6 = mnRVUi;
                                str13 = str15;
                                Ads_i8 = i;
                                a9wpCYS15.IlzY9q(NypfFTf31);
                                a9wpCYS8 = a9wpCYS15;
                            } else {
                                arrayList = arrayList7;
                                xxxbs84 = ezDzCv65;
                                obj14 = obj45;
                                bcoboemnl36 = bcoboemnl32;
                                f22 = f21;
                                objArr = objArr3;
                                Ads_i8 = i;
                                a9wpCYS8 = a9wpCYS14;
                                bJ6if9D77 = bJ6if9D76;
                                bcoboemnl35 = bcoboemnl28;
                                mnRVUi6 = mnRVUi;
                            }
                            xxxBs8 ezDzCv66 = PoseTrack_xSvDYbMr.ezDzCv6(xxxbs84, objArr, (PointerInputEventHandler) NypfFTf31);
                            dJrprtRJ djrprtrj26 = djrprtrj11;
                            BrWb7v ul9uLJUM12 = wu3fxQOM.ul9uLJUM(djrprtrj26, false);
                            int hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS8));
                            SLvc5Mh efpUr10 = a9wpCYS8.efpUr();
                            xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS8, ezDzCv66);
                            KJ6awnFR5 QVd7WzeM4 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS8);
                            if (a9wpCYS8.JDp16()) {
                                a9wpCYS8.ETXmI(QVd7WzeM4);
                            } else {
                                a9wpCYS8.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi ADIKda10 = H6OWkXZ5h.ADIKda(a9wpCYS8, ul9uLJUM12, a9wpCYS8, efpUr10);
                            if (a9wpCYS8.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS8.NypfFTf(), Integer.valueOf(hashCode8))) {
                                v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS8, hashCode8, ADIKda10);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS8, aeKBw8qF.whjgU(), hnbcH8);
                            xxxBs8 l844Z10 = K1RHrz.l844Z(ag92vGOx18);
                            Object NypfFTf32 = a9wpCYS8.NypfFTf();
                            int i36 = 25;
                            Object obj46 = obj14;
                            Object obj47 = NypfFTf32;
                            if (NypfFTf32 == obj46) {
                                efpfma efpfmaVar2 = new efpfma(i36);
                                a9wpCYS8.IlzY9q(efpfmaVar2);
                                obj47 = efpfmaVar2;
                            }
                            xxxBs8 f6rOkeW12 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z10, (dLG4I) obj47);
                            boolean ul9uLJUM13 = a9wpCYS8.ul9uLJUM(f5) | a9wpCYS8.HFMOOd6dn(oeH2scV0n) | a9wpCYS8.l844Z(Ads_i8) | a9wpCYS8.HFMOOd6dn(bcoboemnl17) | a9wpCYS8.ADIKda(mnRVUi6) | a9wpCYS8.HFMOOd6dn(bcoboemnl9) | a9wpCYS8.HFMOOd6dn(str13) | a9wpCYS8.HFMOOd6dn(bcoboemnl16) | a9wpCYS8.ADIKda(list3) | a9wpCYS8.ul9uLJUM(f22);
                            Object NypfFTf33 = a9wpCYS8.NypfFTf();
                            if (ul9uLJUM13 || NypfFTf33 == obj46) {
                                final MnRVUi mnRVUi11 = mnRVUi6;
                                xxxbs85 = f6rOkeW12;
                                bcoboemnl37 = bcoboemnl36;
                                final float f30 = f22;
                                obj12 = obj46;
                                final List list11 = list3;
                                final int i37 = Ads_i8;
                                dLG4I dlg4i7 = new dLG4I() { // from class: Q01efG
                                    @Override // defpackage.dLG4I
                                    public final Object invoke(Object obj48) {
                                        String str16;
                                        long j4;
                                        boolean z11;
                                        MnRVUi mnRVUi12 = mnRVUi11;
                                        String str17 = mnRVUi12.f6rOkeW;
                                        GH189hEdB gH189hEdB = (GH189hEdB) obj48;
                                        gH189hEdB.getClass();
                                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f;
                                        float JYycKj = gH189hEdB.JYycKj(f5);
                                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rGxYDgGQl, (Float.floatToRawIntBits(-JYycKj) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) + JYycKj) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                        float JYycKj2 = gH189hEdB.JYycKj(dU0AlgD.l844Z);
                                        long longValue = ((Number) oeH2scV0n.f6rOkeW()).longValue();
                                        int i38 = i37;
                                        boolean z12 = true;
                                        if (i38 < 1) {
                                            i38 = 1;
                                        }
                                        long j5 = 500 / i38;
                                        long j6 = j5 < 1 ? 1L : j5;
                                        String str18 = (String) bcoboemnl17.getValue();
                                        boolean efpUr11 = EffectDef_kpF3wsvz.efpUr(str17, (String) bcoboemnl9.getValue());
                                        String str19 = str13;
                                        boolean z13 = efpUr11 && (EffectDef_kpF3wsvz.efpUr(str19, (String) bcoboemnl16.getValue()) || (str18 != null && (EffectDef_kpF3wsvz.efpUr(str19, str18) || TimelineKeyframeEngine.YjE2wtb2(str18).contains(str19) || TimelineKeyframeEngine.YjE2wtb2(str19).contains(str18))));
                                        Iterator it5 = list11.iterator();
                                        while (it5.hasNext()) {
                                            long longValue2 = ((Number) it5.next()).longValue();
                                            boolean z14 = (longValue2 > mnRVUi12.l844Z || mnRVUi12.ul9uLJUM > longValue2) ? false : z12;
                                            float f31 = JYycKj2;
                                            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.wZgCypW(longValue2, f30)) << 32);
                                            long ezDzCv67 = z14 ? dU0AlgD.f6rOkeW : FLGa5.ezDzCv6(dU0AlgD.f6rOkeW, 0.4f);
                                            boolean contains7 = ku1ncc8j.contains(new DataModel_ghIqyIBc(str17, str19, Long.valueOf(longValue2)));
                                            if (z13 && z14 && Math.abs(longValue2 - longValue) <= j6) {
                                                str16 = str19;
                                                j4 = ezDzCv67;
                                                z11 = true;
                                            } else {
                                                str16 = str19;
                                                j4 = ezDzCv67;
                                                z11 = false;
                                            }
                                            JYycKj2 = f31;
                                            Timeline_an1.wG8XtF(gH189hEdB, floatToRawIntBits, JYycKj2, true, j4, 0L, z14, contains7, z11, 16);
                                            str19 = str16;
                                            z12 = true;
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                oeH2scV0n2 = oeH2scV0n;
                                Ads_i8 = i37;
                                mnRVUi7 = mnRVUi11;
                                str6 = str13;
                                f22 = f30;
                                a9wpCYS8.IlzY9q(dlg4i7);
                                obj15 = dlg4i7;
                            } else {
                                xxxbs85 = f6rOkeW12;
                                str6 = str13;
                                bcoboemnl37 = bcoboemnl36;
                                obj12 = obj46;
                                mnRVUi7 = mnRVUi6;
                                oeH2scV0n2 = oeH2scV0n;
                                obj15 = NypfFTf33;
                            }
                            EffectDef_wUzRf.f6rOkeW(xxxbs85, (dLG4I) obj15, a9wpCYS8, 6);
                            Ag92vGOx1 ag92vGOx116 = ag92vGOx18;
                            BJ6if9D7 bJ6if9D713 = bJ6if9D77;
                            xxxBs8 f6rOkeW13 = bJ6if9D713.f6rOkeW(ag92vGOx116, djrprtrj26);
                            boolean ul9uLJUM14 = a9wpCYS8.ul9uLJUM(f6) | a9wpCYS8.ul9uLJUM(f3) | a9wpCYS8.HFMOOd6dn(oeH2scV0n2) | a9wpCYS8.l844Z(Ads_i8) | a9wpCYS8.ul9uLJUM(f22);
                            Object NypfFTf34 = a9wpCYS8.NypfFTf();
                            if (ul9uLJUM14 || NypfFTf34 == obj12) {
                                int i38 = Ads_i8;
                                xxxbs86 = f6rOkeW13;
                                z7J1k = new Z7J1k(f6, f3, f22, oeH2scV0n2, i38, bcoboemnl22, 0);
                                UI_i9 = i38;
                                a9wpCYS8.IlzY9q(z7J1k);
                            } else {
                                xxxbs86 = f6rOkeW13;
                                z7J1k = NypfFTf34;
                                UI_i9 = Ads_i8;
                            }
                            QM13DLl5f qM13DLl5f3 = qM13DLl5f;
                            xxxBs8 rj2oTU = K1RHrz.rj2oTU(K1RHrz.pCMOplmOO(MediaCodec_X5PRUel.AAWjF6fH(xxxbs86, (dLG4I) z7J1k), 24.0f), rIs4oPKOG.UhKhm3qDn((int) (qM13DLl5f3.ezDzCv6 >> 32)) + 9.0f + 8.0f);
                            if (((Boolean) bcoboemnl35.getValue()).booleanValue()) {
                                int i39 = FLGa5.LyrUgTu;
                                VqSO4Lt4 = FLGa5.ezDzCv6(Model3D_ts1.qLct9R1Ik(), 0.14f);
                            } else {
                                int i40 = FLGa5.LyrUgTu;
                                VqSO4Lt4 = Model3D_ts1.VqSO4Lt();
                            }
                            xxxBs8 whjgU15 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(rj2oTU, VqSO4Lt4, kw71SC.whjgU(f18));
                            Object NypfFTf35 = a9wpCYS8.NypfFTf();
                            if (NypfFTf35 == obj12) {
                                bcoboemnl38 = bcoboemnl35;
                                PoseTrack_qV9PEI7 qv9pei7 = new PoseTrack_qV9PEI7(bcoboemnl38, 2);
                                a9wpCYS8.IlzY9q(qv9pei7);
                                obj16 = qv9pei7;
                            } else {
                                bcoboemnl38 = bcoboemnl35;
                                obj16 = NypfFTf35;
                            }
                            xxxBs8 f6rOkeW14 = PoseTrack_xSvDYbMr.f6rOkeW(whjgU15, str6, (PointerInputEventHandler) obj16);
                            dJrprtRJ djrprtrj27 = djrprtrj6;
                            BrWb7v ul9uLJUM15 = wu3fxQOM.ul9uLJUM(djrprtrj27, false);
                            int hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS8));
                            SLvc5Mh efpUr11 = a9wpCYS8.efpUr();
                            xxxBs8 hnbcH9 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS8, f6rOkeW14);
                            KJ6awnFR5 f6rOkeW15 = aeKBw8qF.f6rOkeW();
                            a9wpCYS8.WfEYtijf();
                            if (a9wpCYS8.JDp16()) {
                                a9wpCYS8.ETXmI(f6rOkeW15);
                            } else {
                                a9wpCYS8.tbvUv();
                            }
                            PoseTrack_B4nhmkOZi ADIKda11 = H6OWkXZ5h.ADIKda(a9wpCYS8, ul9uLJUM15, a9wpCYS8, efpUr11);
                            if (a9wpCYS8.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS8.NypfFTf(), Integer.valueOf(hashCode9))) {
                                v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS8, hashCode9, ADIKda11);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS8, aeKBw8qF.whjgU(), hnbcH9);
                            xxxBs8 l844Z11 = K1RHrz.l844Z(ag92vGOx116);
                            boolean ADIKda12 = a9wpCYS8.ADIKda(qM13DLl5f3);
                            Object NypfFTf36 = a9wpCYS8.NypfFTf();
                            Object obj48 = NypfFTf36;
                            if (ADIKda12 || NypfFTf36 == obj12) {
                                Graphics_EvuP78JL3 evuP78JL3 = new Graphics_EvuP78JL3(25, qM13DLl5f3);
                                a9wpCYS8.IlzY9q(evuP78JL3);
                                obj48 = evuP78JL3;
                            }
                            EffectDef_wUzRf.f6rOkeW(l844Z11, (dLG4I) obj48, a9wpCYS8, 6);
                            if (((Boolean) bcoboemnl38.getValue()).booleanValue()) {
                                a9wpCYS8.rinpGNjq6(581063704);
                                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS8.QVd7WzeM(PoseTrack_OiS52pa.whjgU());
                                ArrayList arrayList8 = new ArrayList();
                                Iterator it5 = ku1ncc8j.iterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) it5;
                                    if (!l3yuamda6.hasNext()) {
                                        break;
                                    }
                                    Object next = l3yuamda6.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((DataModel_ghIqyIBc) next).ADIKda, mnRVUi7.l844Z())) {
                                        arrayList8.add(next);
                                    }
                                }
                                final ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList8, 10));
                                int size4 = arrayList8.size();
                                int i41 = 0;
                                while (i41 < size4) {
                                    Object obj49 = arrayList8.get(i41);
                                    i41++;
                                    DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) obj49;
                                    arrayList9.add(new xb1SeqG(((Number) ghiqyibc.QVd7WzeM).longValue(), (String) ghiqyibc.ADIKda, (String) ghiqyibc.ul9uLJUM()));
                                    arrayList8 = arrayList8;
                                    size4 = size4;
                                    bJ6if9D713 = bJ6if9D713;
                                    ag92vGOx116 = ag92vGOx116;
                                }
                                ag92vGOx19 = ag92vGOx116;
                                bJ6if9D76 = bJ6if9D713;
                                Iterable iterable = (Iterable) bcoboemnl37.getValue();
                                final ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                                Iterator it6 = iterable.iterator();
                                while (it6.hasNext()) {
                                    arrayList10.add(new xb1SeqG(((Number) it6.next()).longValue(), mnRVUi7.l844Z(), str6));
                                }
                                boolean z11 = i2 > 0;
                                String str16 = dYomg81R.f6rOkeW() + " · " + mnRVUi7.pCMOplmOO();
                                a9wpCYS8.rinpGNjq6(-396869411);
                                keVpa yzolvGg = Timeline_xc1.yzolvGg();
                                OeH2scV0n oeH2scV0n7 = (OeH2scV0n) hZG6iE92.invoke(mnRVUi7.l844Z(), str6);
                                if (oeH2scV0n7 == null) {
                                    a9wpCYS8.rinpGNjq6(-51562497);
                                    a9wpCYS8.O6GpiiET();
                                    str7 = " · ";
                                    str8 = str16;
                                } else {
                                    str7 = " · ";
                                    a9wpCYS8.rinpGNjq6(-51562496);
                                    String pOZQrrMu5 = clntcv2m.pOZQrrMu5();
                                    PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
                                    boolean HFMOOd6dn8 = a9wpCYS8.HFMOOd6dn(oeH2scV0n7);
                                    Object NypfFTf37 = a9wpCYS8.NypfFTf();
                                    if (HFMOOd6dn8 || NypfFTf37 == obj12) {
                                        str8 = str16;
                                        CUr4r cUr4r = new CUr4r(21, oeH2scV0n7, bcoboemnl38);
                                        a9wpCYS8.IlzY9q(cUr4r);
                                        obj17 = cUr4r;
                                    } else {
                                        str8 = str16;
                                        obj17 = NypfFTf37;
                                    }
                                    yzolvGg.add(new pZSE20(pOZQrrMu5, udFZ2CUi, false, null, (OeH2scV0n) obj17, 28));
                                    a9wpCYS8.O6GpiiET();
                                }
                                String gELwJXF = clntcv2m.gELwJXF(arrayList9.size());
                                PKZt48 HyZdy = EffectDef_yk.HyZdy();
                                boolean z12 = !arrayList9.isEmpty();
                                String RWopa = arrayList9.isEmpty() ? clntcv2m.RWopa() : r66;
                                boolean HFMOOd6dn9 = a9wpCYS8.HFMOOd6dn(hZG6iE93) | a9wpCYS8.ADIKda(mnRVUi7) | a9wpCYS8.ADIKda(arrayList9);
                                Object NypfFTf38 = a9wpCYS8.NypfFTf();
                                if (HFMOOd6dn9 || NypfFTf38 == obj12) {
                                    final int i42 = 0;
                                    OeH2scV0n oeH2scV0n8 = new OeH2scV0n() { // from class: h9xgypw
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i43 = i42;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            ArrayList arrayList11 = arrayList9;
                                            MnRVUi mnRVUi12 = mnRVUi7;
                                            HZG6iE9 hZG6iE98 = hZG6iE93;
                                            switch (i43) {
                                                case 0:
                                                    hZG6iE98.invoke(mnRVUi12.f6rOkeW, arrayList11);
                                                    break;
                                                default:
                                                    hZG6iE98.invoke(mnRVUi12.f6rOkeW, arrayList11);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    a9wpCYS8.IlzY9q(oeH2scV0n8);
                                    obj18 = oeH2scV0n8;
                                } else {
                                    obj18 = NypfFTf38;
                                }
                                yzolvGg.add(new pZSE20(gELwJXF, HyZdy, z12, RWopa, (OeH2scV0n) obj18, 16));
                                String yQ9WjVhx = clntcv2m.yQ9WjVhx(arrayList10.size(), dYomg81R.f6rOkeW());
                                PKZt48 HyZdy2 = EffectDef_yk.HyZdy();
                                boolean HFMOOd6dn10 = a9wpCYS8.HFMOOd6dn(hZG6iE93) | a9wpCYS8.ADIKda(mnRVUi7) | a9wpCYS8.ADIKda(arrayList10);
                                Object NypfFTf39 = a9wpCYS8.NypfFTf();
                                if (HFMOOd6dn10 || NypfFTf39 == obj12) {
                                    final int i43 = 1;
                                    OeH2scV0n oeH2scV0n9 = new OeH2scV0n() { // from class: h9xgypw
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i432 = i43;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            ArrayList arrayList11 = arrayList10;
                                            MnRVUi mnRVUi12 = mnRVUi7;
                                            HZG6iE9 hZG6iE98 = hZG6iE93;
                                            switch (i432) {
                                                case 0:
                                                    hZG6iE98.invoke(mnRVUi12.f6rOkeW, arrayList11);
                                                    break;
                                                default:
                                                    hZG6iE98.invoke(mnRVUi12.f6rOkeW, arrayList11);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    };
                                    a9wpCYS8.IlzY9q(oeH2scV0n9);
                                    obj19 = oeH2scV0n9;
                                } else {
                                    obj19 = NypfFTf39;
                                }
                                yzolvGg.add(new pZSE20(yQ9WjVhx, HyZdy2, false, null, (OeH2scV0n) obj19, 28));
                                String aaN98VJ = clntcv2m.aaN98VJ(i2);
                                PKZt48 rDKpR12 = EffectDef_dw.rDKpR1();
                                if (z11) {
                                    bcoboemnl39 = bcoboemnl38;
                                    H0meak = clntcv2m.vhatE(mnRVUi7.pCMOplmOO(), rDKpR1(UI_i9, ((Number) oeH2scV0n.f6rOkeW()).longValue()).toString());
                                } else {
                                    bcoboemnl39 = bcoboemnl38;
                                    H0meak = clntcv2m.H0meak();
                                }
                                String str17 = H0meak;
                                boolean HFMOOd6dn11 = a9wpCYS8.HFMOOd6dn(dlg4i4) | a9wpCYS8.ADIKda(mnRVUi7) | a9wpCYS8.ADIKda(set2) | a9wpCYS8.ADIKda(set3);
                                Object NypfFTf40 = a9wpCYS8.NypfFTf();
                                if (HFMOOd6dn11 || NypfFTf40 == obj12) {
                                    str9 = str7;
                                    str10 = str8;
                                    arrayList2 = arrayList9;
                                    kevpa = yzolvGg;
                                    MnRVUi mnRVUi12 = mnRVUi7;
                                    djrprtrj12 = djrprtrj26;
                                    z2 = true;
                                    bcoboemnl40 = bcoboemnl39;
                                    GLRender_S7kOENk s7kOENk = new GLRender_S7kOENk(dlg4i4, mnRVUi12, ku1ncc8j, set2, set3, 7);
                                    mnRVUi8 = mnRVUi12;
                                    a9wpCYS8.IlzY9q(s7kOENk);
                                    obj20 = s7kOENk;
                                } else {
                                    str9 = str7;
                                    str10 = str8;
                                    arrayList2 = arrayList9;
                                    kevpa = yzolvGg;
                                    mnRVUi8 = mnRVUi7;
                                    djrprtrj12 = djrprtrj26;
                                    z2 = true;
                                    bcoboemnl40 = bcoboemnl39;
                                    obj20 = NypfFTf40;
                                }
                                kevpa.add(new pZSE20(aaN98VJ, rDKpR12, z11, str17, (OeH2scV0n) obj20, 16));
                                String Au3hwFUl8 = clntcv2m.Au3hwFUl8(arrayList2.size());
                                PKZt48 w1oFEcp8 = EffectDef_a21.w1oFEcp8();
                                boolean z13 = !arrayList2.isEmpty();
                                ArrayList arrayList11 = arrayList2;
                                boolean HFMOOd6dn12 = a9wpCYS8.HFMOOd6dn(dlg4i5) | a9wpCYS8.ADIKda(arrayList11) | a9wpCYS8.ADIKda(mnRVUi8);
                                Object NypfFTf41 = a9wpCYS8.NypfFTf();
                                if (HFMOOd6dn12 || NypfFTf41 == obj12) {
                                    NypfFTf41 = new UI_l9NrQ9(dlg4i5, arrayList11, ku1ncc8j, mnRVUi8, 20);
                                    a9wpCYS8.IlzY9q(NypfFTf41);
                                }
                                kevpa.add(new pZSE20(Au3hwFUl8, w1oFEcp8, z13, null, (OeH2scV0n) NypfFTf41, 24));
                                int i44 = 4;
                                if (str14 == null) {
                                    a9wpCYS8.rinpGNjq6(-48176801);
                                    a9wpCYS8.O6GpiiET();
                                } else {
                                    a9wpCYS8.rinpGNjq6(-48176800);
                                    PKZt48 pCMOplmOO7 = EffectDef_t4HKSl2w.pCMOplmOO();
                                    boolean HFMOOd6dn13 = a9wpCYS8.HFMOOd6dn(bcoboemnl26) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                    Object NypfFTf42 = a9wpCYS8.NypfFTf();
                                    Object obj50 = NypfFTf42;
                                    if (HFMOOd6dn13 || NypfFTf42 == obj12) {
                                        GLRender_p0i3W26S p0i3w26s = new GLRender_p0i3W26S(i44, mnRVUi8, str6, bcoboemnl26);
                                        a9wpCYS8.IlzY9q(p0i3w26s);
                                        obj50 = p0i3w26s;
                                    }
                                    kevpa.add(new pZSE20(str14, pCMOplmOO7, false, null, (OeH2scV0n) obj50, 12));
                                    a9wpCYS8.O6GpiiET();
                                }
                                PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) dlg4i6.invoke(mnRVUi8.l844Z());
                                if (guo9vfan2 == null || ModelVideoImportPipeline.rinpGNjq6(str6) == null) {
                                    map5 = map;
                                    hZG6iE96 = hZG6iE94;
                                    guo9vfan = guo9vfan2;
                                    hZG6iE97 = hZG6iE95;
                                    a9wpCYS8.rinpGNjq6(-219028371);
                                } else {
                                    a9wpCYS8.rinpGNjq6(-47463242);
                                    List<String> YjE2wtb22 = YjE2wtb2(str6);
                                    ArrayList arrayList12 = new ArrayList();
                                    for (String str18 : YjE2wtb22) {
                                        str18.getClass();
                                        List list12 = Model3D_mH4x0fxI.f6rOkeW;
                                        Iterator it7 = Model3D_mH4x0fxI.l844Z(guo9vfan2).iterator();
                                        while (true) {
                                            if (it7.hasNext()) {
                                                obj26 = it7.next();
                                                if (EffectDef_kpF3wsvz.efpUr(((byduVZTB) obj26).f6rOkeW, str18)) {
                                                    break;
                                                }
                                            } else {
                                                obj26 = r66;
                                                break;
                                            }
                                        }
                                        byduVZTB byduvztb = (byduVZTB) obj26;
                                        if (byduvztb != null) {
                                            arrayList12.add(byduvztb);
                                        }
                                    }
                                    if (arrayList12.isEmpty()) {
                                        map5 = map;
                                        hZG6iE96 = hZG6iE94;
                                        i12 = 0;
                                        i13 = -219028371;
                                    } else {
                                        if (!arrayList12.isEmpty()) {
                                            int size5 = arrayList12.size();
                                            int i45 = 0;
                                            while (i45 < size5) {
                                                Object obj51 = arrayList12.get(i45);
                                                i45++;
                                                if (((byduVZTB) obj51).whjgU()) {
                                                    map5 = map;
                                                    hZG6iE96 = hZG6iE94;
                                                    i13 = -219028371;
                                                    i12 = 0;
                                                }
                                            }
                                        }
                                        a9wpCYS8.rinpGNjq6(414121993);
                                        String PXcH4bbo = clntcv2m.PXcH4bbo();
                                        PKZt48 ezDzCv67 = EffectDef_QiFiuoIc.ezDzCv6();
                                        if (!YjE2wtb22.isEmpty()) {
                                            Iterator it8 = YjE2wtb22.iterator();
                                            while (it8.hasNext()) {
                                                map5 = map;
                                                Map map7 = (Map) map5.get((String) it8.next());
                                                Iterator it9 = it8;
                                                iSrlW8ZYG isrlw8zyg2 = map7 != null ? (List) map7.get(mnRVUi8.l844Z()) : r66;
                                                if (isrlw8zyg2 == null) {
                                                    isrlw8zyg2 = isrlw8zyg;
                                                }
                                                if (isrlw8zyg2.size() >= 2) {
                                                    hZG6iE96 = hZG6iE94;
                                                    z5 = z2;
                                                    break;
                                                }
                                                it8 = it9;
                                            }
                                        }
                                        map5 = map;
                                        hZG6iE96 = hZG6iE94;
                                        z5 = false;
                                        boolean HFMOOd6dn14 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                        Object NypfFTf43 = a9wpCYS8.NypfFTf();
                                        if (HFMOOd6dn14 || NypfFTf43 == obj12) {
                                            i12 = 0;
                                            OeH2scV0n oeH2scV0n10 = new OeH2scV0n() { // from class: HhIWv
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i46 = i12;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    String str19 = str6;
                                                    MnRVUi mnRVUi13 = mnRVUi8;
                                                    HZG6iE9 hZG6iE98 = hZG6iE96;
                                                    switch (i46) {
                                                        case 0:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 1:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 2:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 3:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 4:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 5:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 6:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 7:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        case 8:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                        default:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str19);
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS8.IlzY9q(oeH2scV0n10);
                                            obj25 = oeH2scV0n10;
                                        } else {
                                            i12 = 0;
                                            obj25 = NypfFTf43;
                                        }
                                        kevpa.add(new pZSE20(PXcH4bbo, ezDzCv67, z5, null, (OeH2scV0n) obj25, 8));
                                        a9wpCYS8.O6GpiiET();
                                        size = arrayList12.size();
                                        while (i12 < size) {
                                            Object obj52 = arrayList12.get(i12);
                                            i12++;
                                            int i46 = size;
                                            byduVZTB byduvztb2 = (byduVZTB) obj52;
                                            PoseTrack_gUo9vfan guo9vfan3 = guo9vfan2;
                                            ArrayList arrayList13 = arrayList12;
                                            String str19 = (String) hZG6iE9.invoke(mnRVUi8.l844Z(), byduvztb2.f6rOkeW());
                                            if (str19 == null) {
                                                str19 = "";
                                            }
                                            String ETXmI2 = v9PYFr2V.ETXmI(clntcv2m.qOF2OzAL(), str9, str19);
                                            PKZt48 wDcZsq = Timeline_lw0.wDcZsq();
                                            boolean HFMOOd6dn15 = a9wpCYS8.HFMOOd6dn(hZG6iE95) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(byduvztb2);
                                            Object NypfFTf44 = a9wpCYS8.NypfFTf();
                                            if (HFMOOd6dn15 || NypfFTf44 == obj12) {
                                                NypfFTf44 = new GLRender_p0i3W26S(5, hZG6iE95, mnRVUi8, byduvztb2);
                                                a9wpCYS8.IlzY9q(NypfFTf44);
                                            }
                                            kevpa.add(new pZSE20(ETXmI2, wDcZsq, false, null, (OeH2scV0n) NypfFTf44, 28));
                                            size = i46;
                                            guo9vfan2 = guo9vfan3;
                                            arrayList12 = arrayList13;
                                        }
                                        guo9vfan = guo9vfan2;
                                        hZG6iE97 = hZG6iE95;
                                    }
                                    a9wpCYS8.rinpGNjq6(i13);
                                    a9wpCYS8.O6GpiiET();
                                    size = arrayList12.size();
                                    while (i12 < size) {
                                    }
                                    guo9vfan = guo9vfan2;
                                    hZG6iE97 = hZG6iE95;
                                }
                                a9wpCYS8.O6GpiiET();
                                List IexGxNR = EffectDef_dw.IexGxNR(str6);
                                if (IexGxNR == null) {
                                    a9wpCYS8.rinpGNjq6(-45723461);
                                    a9wpCYS8.O6GpiiET();
                                    Ads_z4 = z2;
                                } else {
                                    a9wpCYS8.rinpGNjq6(-45723460);
                                    String PXcH4bbo2 = clntcv2m.PXcH4bbo();
                                    PKZt48 ezDzCv68 = EffectDef_QiFiuoIc.ezDzCv6();
                                    if (!IexGxNR.isEmpty()) {
                                        Iterator it10 = IexGxNR.iterator();
                                        while (it10.hasNext()) {
                                            Map map8 = (Map) map5.get((String) it10.next());
                                            iSrlW8ZYG isrlw8zyg3 = map8 != null ? (List) map8.get(mnRVUi8.l844Z()) : r66;
                                            if (isrlw8zyg3 == null) {
                                                isrlw8zyg3 = isrlw8zyg;
                                            }
                                            if (isrlw8zyg3.size() >= 2) {
                                                z3 = z2;
                                                break;
                                            }
                                        }
                                    }
                                    z3 = false;
                                    boolean HFMOOd6dn16 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                    Object NypfFTf45 = a9wpCYS8.NypfFTf();
                                    if (HFMOOd6dn16 || NypfFTf45 == obj12) {
                                        Ads_z4 = z2;
                                        final int i47 = Ads_z4 ? 1 : 0;
                                        OeH2scV0n oeH2scV0n11 = new OeH2scV0n() { // from class: HhIWv
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i462 = i47;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                String str192 = str6;
                                                MnRVUi mnRVUi13 = mnRVUi8;
                                                HZG6iE9 hZG6iE98 = hZG6iE96;
                                                switch (i462) {
                                                    case 0:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 1:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 2:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 3:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 4:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 5:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 6:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 7:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 8:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    default:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS8.IlzY9q(oeH2scV0n11);
                                        obj21 = oeH2scV0n11;
                                    } else {
                                        Ads_z4 = z2;
                                        obj21 = NypfFTf45;
                                    }
                                    kevpa.add(new pZSE20(PXcH4bbo2, ezDzCv68, z3, null, (OeH2scV0n) obj21, 8));
                                    String ETXmI3 = v9PYFr2V.ETXmI(clntcv2m.qOF2OzAL(), str9, dYomg81R.f6rOkeW());
                                    PKZt48 wDcZsq2 = Timeline_lw0.wDcZsq();
                                    boolean HFMOOd6dn17 = a9wpCYS8.HFMOOd6dn(hZG6iE97) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                    Object NypfFTf46 = a9wpCYS8.NypfFTf();
                                    Object obj53 = NypfFTf46;
                                    if (HFMOOd6dn17 || NypfFTf46 == obj12) {
                                        final int i48 = 2;
                                        OeH2scV0n oeH2scV0n12 = new OeH2scV0n() { // from class: HhIWv
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                int i462 = i48;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                String str192 = str6;
                                                MnRVUi mnRVUi13 = mnRVUi8;
                                                HZG6iE9 hZG6iE98 = hZG6iE97;
                                                switch (i462) {
                                                    case 0:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 1:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 2:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 3:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 4:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 5:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 6:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 7:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    case 8:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                    default:
                                                        hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS8.IlzY9q(oeH2scV0n12);
                                        obj53 = oeH2scV0n12;
                                    }
                                    kevpa.add(new pZSE20(ETXmI3, wDcZsq2, false, null, (OeH2scV0n) obj53, 28));
                                    a9wpCYS8.O6GpiiET();
                                }
                                if (T2AXuk0.w1oFEcp8(str6, "param:")) {
                                    BeCsUfuE4 = T2AXuk0.BeCsUfuE(str6, ":value", false);
                                    if (BeCsUfuE4) {
                                        a9wpCYS8.rinpGNjq6(414197619);
                                        String PXcH4bbo3 = clntcv2m.PXcH4bbo();
                                        PKZt48 ezDzCv69 = EffectDef_QiFiuoIc.ezDzCv6();
                                        Map map9 = (Map) map5.get(str6);
                                        iSrlW8ZYG isrlw8zyg4 = map9 != null ? (List) map9.get(mnRVUi8.l844Z()) : r66;
                                        if (isrlw8zyg4 == null) {
                                            isrlw8zyg4 = isrlw8zyg;
                                        }
                                        boolean z14 = isrlw8zyg4.size() >= 2 ? Ads_z4 : false;
                                        boolean HFMOOd6dn18 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                        Object NypfFTf47 = a9wpCYS8.NypfFTf();
                                        if (HFMOOd6dn18 || NypfFTf47 == obj12) {
                                            i11 = 3;
                                            OeH2scV0n oeH2scV0n13 = new OeH2scV0n() { // from class: HhIWv
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i462 = i11;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    String str192 = str6;
                                                    MnRVUi mnRVUi13 = mnRVUi8;
                                                    HZG6iE9 hZG6iE98 = hZG6iE96;
                                                    switch (i462) {
                                                        case 0:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 1:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 2:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 3:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 4:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 5:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 6:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 7:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 8:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        default:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS8.IlzY9q(oeH2scV0n13);
                                            obj24 = oeH2scV0n13;
                                        } else {
                                            i11 = 3;
                                            obj24 = NypfFTf47;
                                        }
                                        kevpa.add(new pZSE20(PXcH4bbo3, ezDzCv69, z14, null, (OeH2scV0n) obj24, 8));
                                        String ETXmI4 = v9PYFr2V.ETXmI(clntcv2m.qOF2OzAL(), str9, dYomg81R.f6rOkeW());
                                        PKZt48 wDcZsq3 = Timeline_lw0.wDcZsq();
                                        boolean HFMOOd6dn19 = a9wpCYS8.HFMOOd6dn(hZG6iE97) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                        Object NypfFTf48 = a9wpCYS8.NypfFTf();
                                        Object obj54 = NypfFTf48;
                                        if (HFMOOd6dn19 || NypfFTf48 == obj12) {
                                            final int i49 = 4;
                                            OeH2scV0n oeH2scV0n14 = new OeH2scV0n() { // from class: HhIWv
                                                @Override // defpackage.OeH2scV0n
                                                public final Object f6rOkeW() {
                                                    int i462 = i49;
                                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                                    String str192 = str6;
                                                    MnRVUi mnRVUi13 = mnRVUi8;
                                                    HZG6iE9 hZG6iE98 = hZG6iE97;
                                                    switch (i462) {
                                                        case 0:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 1:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 2:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 3:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 4:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 5:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 6:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 7:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        case 8:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                        default:
                                                            hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                            break;
                                                    }
                                                    return rHta768t;
                                                }
                                            };
                                            a9wpCYS8.IlzY9q(oeH2scV0n14);
                                            obj54 = oeH2scV0n14;
                                        }
                                        kevpa.add(new pZSE20(ETXmI4, wDcZsq3, false, null, (OeH2scV0n) obj54, 28));
                                        a9wpCYS8.O6GpiiET();
                                        if (T2AXuk0.w1oFEcp8(str6, "pin:")) {
                                            BeCsUfuE = T2AXuk0.BeCsUfuE(str6, ":front", false);
                                            if (!BeCsUfuE) {
                                                BeCsUfuE2 = T2AXuk0.BeCsUfuE(str6, ":rot", false);
                                                if (!BeCsUfuE2) {
                                                    BeCsUfuE3 = T2AXuk0.BeCsUfuE(str6, ":scale", false);
                                                }
                                            }
                                            a9wpCYS8.rinpGNjq6(414227859);
                                            String PXcH4bbo4 = clntcv2m.PXcH4bbo();
                                            PKZt48 ezDzCv610 = EffectDef_QiFiuoIc.ezDzCv6();
                                            Map map10 = (Map) map5.get(str6);
                                            iSrlW8ZYG isrlw8zyg5 = map10 != null ? (List) map10.get(mnRVUi8.l844Z()) : r66;
                                            if (isrlw8zyg5 == null) {
                                                isrlw8zyg5 = isrlw8zyg;
                                            }
                                            boolean z15 = isrlw8zyg5.size() >= 2 ? Ads_z4 : false;
                                            boolean HFMOOd6dn20 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                            Object NypfFTf49 = a9wpCYS8.NypfFTf();
                                            Object obj55 = NypfFTf49;
                                            if (HFMOOd6dn20 || NypfFTf49 == obj12) {
                                                final int i50 = 5;
                                                OeH2scV0n oeH2scV0n15 = new OeH2scV0n() { // from class: HhIWv
                                                    @Override // defpackage.OeH2scV0n
                                                    public final Object f6rOkeW() {
                                                        int i462 = i50;
                                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                                        String str192 = str6;
                                                        MnRVUi mnRVUi13 = mnRVUi8;
                                                        HZG6iE9 hZG6iE98 = hZG6iE96;
                                                        switch (i462) {
                                                            case 0:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 1:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 2:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 3:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 4:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 5:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 6:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 7:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 8:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            default:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                        }
                                                        return rHta768t;
                                                    }
                                                };
                                                a9wpCYS8.IlzY9q(oeH2scV0n15);
                                                obj55 = oeH2scV0n15;
                                            }
                                            kevpa.add(new pZSE20(PXcH4bbo4, ezDzCv610, z15, null, (OeH2scV0n) obj55, 8));
                                            String ETXmI5 = v9PYFr2V.ETXmI(clntcv2m.qOF2OzAL(), str9, dYomg81R.f6rOkeW());
                                            PKZt48 wDcZsq4 = Timeline_lw0.wDcZsq();
                                            boolean HFMOOd6dn21 = a9wpCYS8.HFMOOd6dn(hZG6iE97) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                            Object NypfFTf50 = a9wpCYS8.NypfFTf();
                                            if (HFMOOd6dn21 || NypfFTf50 == obj12) {
                                                final int DataModel_i51 = 6;
                                                OeH2scV0n oeH2scV0n16 = new OeH2scV0n() { // from class: HhIWv
                                                    @Override // defpackage.OeH2scV0n
                                                    public final Object f6rOkeW() {
                                                        int i462 = DataModel_i51;
                                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                                        String str192 = str6;
                                                        MnRVUi mnRVUi13 = mnRVUi8;
                                                        HZG6iE9 hZG6iE98 = hZG6iE97;
                                                        switch (i462) {
                                                            case 0:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 1:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 2:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 3:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 4:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 5:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 6:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 7:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            case 8:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                            default:
                                                                hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                break;
                                                        }
                                                        return rHta768t;
                                                    }
                                                };
                                                a9wpCYS8.IlzY9q(oeH2scV0n16);
                                                obj23 = oeH2scV0n16;
                                            } else {
                                                obj23 = NypfFTf50;
                                            }
                                            kevpa.add(new pZSE20(ETXmI5, wDcZsq4, false, null, (OeH2scV0n) obj23, 28));
                                            a9wpCYS8.O6GpiiET();
                                            if (guo9vfan == null && EffectDef_kpF3wsvz.efpUr(str6, "time:remap")) {
                                                a9wpCYS8.rinpGNjq6(414261875);
                                                String PXcH4bbo5 = clntcv2m.PXcH4bbo();
                                                PKZt48 ezDzCv611 = EffectDef_QiFiuoIc.ezDzCv6();
                                                Map map11 = (Map) map5.get(str6);
                                                iSrlW8ZYG isrlw8zyg6 = map11 != null ? (List) map11.get(mnRVUi8.l844Z()) : r66;
                                                if (isrlw8zyg6 == null) {
                                                    isrlw8zyg6 = isrlw8zyg;
                                                }
                                                boolean z16 = isrlw8zyg6.size() >= 2;
                                                boolean HFMOOd6dn22 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                                Object NypfFTf51 = a9wpCYS8.NypfFTf();
                                                Object obj56 = NypfFTf51;
                                                if (HFMOOd6dn22 || NypfFTf51 == obj12) {
                                                    final int UI_i52 = 7;
                                                    OeH2scV0n oeH2scV0n17 = new OeH2scV0n() { // from class: HhIWv
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i462 = UI_i52;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            String str192 = str6;
                                                            MnRVUi mnRVUi13 = mnRVUi8;
                                                            HZG6iE9 hZG6iE98 = hZG6iE96;
                                                            switch (i462) {
                                                                case 0:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 1:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 2:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 3:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 4:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 5:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 6:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 7:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 8:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                default:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS8.IlzY9q(oeH2scV0n17);
                                                    obj56 = oeH2scV0n17;
                                                }
                                                kevpa.add(new pZSE20(PXcH4bbo5, ezDzCv611, z16, null, (OeH2scV0n) obj56, 8));
                                                String ETXmI6 = v9PYFr2V.ETXmI(clntcv2m.qOF2OzAL(), str9, dYomg81R.f6rOkeW());
                                                PKZt48 wDcZsq5 = Timeline_lw0.wDcZsq();
                                                boolean HFMOOd6dn23 = a9wpCYS8.HFMOOd6dn(hZG6iE97) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                                Object NypfFTf52 = a9wpCYS8.NypfFTf();
                                                Object obj57 = NypfFTf52;
                                                if (HFMOOd6dn23 || NypfFTf52 == obj12) {
                                                    final int i53 = 8;
                                                    OeH2scV0n oeH2scV0n18 = new OeH2scV0n() { // from class: HhIWv
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i462 = i53;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            String str192 = str6;
                                                            MnRVUi mnRVUi13 = mnRVUi8;
                                                            HZG6iE9 hZG6iE98 = hZG6iE97;
                                                            switch (i462) {
                                                                case 0:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 1:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 2:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 3:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 4:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 5:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 6:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 7:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 8:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                default:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS8.IlzY9q(oeH2scV0n18);
                                                    obj57 = oeH2scV0n18;
                                                }
                                                kevpa.add(new pZSE20(ETXmI6, wDcZsq5, false, null, (OeH2scV0n) obj57, 28));
                                            } else {
                                                a9wpCYS8.rinpGNjq6(-219028371);
                                            }
                                            a9wpCYS8.O6GpiiET();
                                            if (cyeEwc3.f6rOkeW(str6) != null) {
                                                a9wpCYS8.rinpGNjq6(414294990);
                                                String PXcH4bbo6 = clntcv2m.PXcH4bbo();
                                                PKZt48 ezDzCv612 = EffectDef_QiFiuoIc.ezDzCv6();
                                                Map map12 = (Map) map5.get(str6);
                                                iSrlW8ZYG isrlw8zyg7 = map12 != null ? (List) map12.get(mnRVUi8.l844Z()) : r66;
                                                if (isrlw8zyg7 == null) {
                                                    isrlw8zyg7 = isrlw8zyg;
                                                }
                                                boolean z17 = isrlw8zyg7.size() >= 2;
                                                boolean HFMOOd6dn24 = a9wpCYS8.HFMOOd6dn(hZG6iE96) | a9wpCYS8.ADIKda(mnRVUi8) | a9wpCYS8.HFMOOd6dn(str6);
                                                Object NypfFTf53 = a9wpCYS8.NypfFTf();
                                                if (HFMOOd6dn24 || NypfFTf53 == obj12) {
                                                    i10 = 9;
                                                    OeH2scV0n oeH2scV0n19 = new OeH2scV0n() { // from class: HhIWv
                                                        @Override // defpackage.OeH2scV0n
                                                        public final Object f6rOkeW() {
                                                            int i462 = i10;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            String str192 = str6;
                                                            MnRVUi mnRVUi13 = mnRVUi8;
                                                            HZG6iE9 hZG6iE98 = hZG6iE96;
                                                            switch (i462) {
                                                                case 0:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 1:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 2:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 3:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 4:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 5:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 6:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 7:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                case 8:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                                default:
                                                                    hZG6iE98.invoke(mnRVUi13.f6rOkeW, str192);
                                                                    break;
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS8.IlzY9q(oeH2scV0n19);
                                                    obj22 = oeH2scV0n19;
                                                } else {
                                                    i10 = 9;
                                                    obj22 = NypfFTf53;
                                                }
                                                kevpa.add(new pZSE20(PXcH4bbo6, ezDzCv612, z17, null, (OeH2scV0n) obj22, 8));
                                            } else {
                                                i10 = 9;
                                                a9wpCYS8.rinpGNjq6(-219028371);
                                            }
                                            a9wpCYS8.O6GpiiET();
                                            keVpa AAWjF6fH3 = Timeline_xc1.AAWjF6fH(kevpa);
                                            a9wpCYS8.O6GpiiET();
                                            NypfFTf = a9wpCYS8.NypfFTf();
                                            Object obj58 = NypfFTf;
                                            if (NypfFTf == obj12) {
                                                c6RPsOJ c6rpsoj = new c6RPsOJ(bcoboemnl40, i11);
                                                a9wpCYS8.IlzY9q(c6rpsoj);
                                                obj58 = c6rpsoj;
                                            }
                                            EffectDef_b22.AAWjF6fH(str10, AAWjF6fH3, (OeH2scV0n) obj58, a9wpCYS8, 384);
                                        }
                                        a9wpCYS8.rinpGNjq6(-219028371);
                                        a9wpCYS8.O6GpiiET();
                                        if (guo9vfan == null) {
                                        }
                                        a9wpCYS8.rinpGNjq6(-219028371);
                                        a9wpCYS8.O6GpiiET();
                                        if (cyeEwc3.f6rOkeW(str6) != null) {
                                        }
                                        a9wpCYS8.O6GpiiET();
                                        keVpa AAWjF6fH32 = Timeline_xc1.AAWjF6fH(kevpa);
                                        a9wpCYS8.O6GpiiET();
                                        NypfFTf = a9wpCYS8.NypfFTf();
                                        Object obj582 = NypfFTf;
                                        if (NypfFTf == obj12) {
                                        }
                                        EffectDef_b22.AAWjF6fH(str10, AAWjF6fH32, (OeH2scV0n) obj582, a9wpCYS8, 384);
                                    }
                                }
                                i11 = 3;
                                a9wpCYS8.rinpGNjq6(-219028371);
                                a9wpCYS8.O6GpiiET();
                                if (T2AXuk0.w1oFEcp8(str6, "pin:")) {
                                }
                                a9wpCYS8.rinpGNjq6(-219028371);
                                a9wpCYS8.O6GpiiET();
                                if (guo9vfan == null) {
                                }
                                a9wpCYS8.rinpGNjq6(-219028371);
                                a9wpCYS8.O6GpiiET();
                                if (cyeEwc3.f6rOkeW(str6) != null) {
                                }
                                a9wpCYS8.O6GpiiET();
                                keVpa AAWjF6fH322 = Timeline_xc1.AAWjF6fH(kevpa);
                                a9wpCYS8.O6GpiiET();
                                NypfFTf = a9wpCYS8.NypfFTf();
                                Object obj5822 = NypfFTf;
                                if (NypfFTf == obj12) {
                                }
                                EffectDef_b22.AAWjF6fH(str10, AAWjF6fH322, (OeH2scV0n) obj5822, a9wpCYS8, 384);
                            } else {
                                mnRVUi8 = mnRVUi7;
                                ag92vGOx19 = ag92vGOx116;
                                bJ6if9D76 = bJ6if9D713;
                                djrprtrj12 = djrprtrj26;
                                i10 = 9;
                                a9wpCYS8.rinpGNjq6(414265445);
                            }
                            a9wpCYS8.O6GpiiET();
                            a9wpCYS8.rGxYDgGQl();
                            a9wpCYS8.rGxYDgGQl();
                            a9wpCYS8.rj2oTU();
                            f20 = f;
                            mnRVUi4 = mnRVUi8;
                            a9wpCYS14 = a9wpCYS8;
                            size3 = i7;
                            i30 = i33;
                            ezDzCv64 = arrayList;
                            djrprtrj11 = djrprtrj12;
                            djrprtrj6 = djrprtrj27;
                            ag92vGOx17 = ag92vGOx19;
                            i31 = i32;
                        }
                        a9wpCYS7 = a9wpCYS14;
                    } else {
                        a9wpCYS7 = a9wpCYS14;
                        a9wpCYS7.rinpGNjq6(998487191);
                    }
                    a9wpCYS7.O6GpiiET();
                    a9wpCYS7.rGxYDgGQl();
                    a9wpCYS7.rGxYDgGQl();
                }
            } else {
                obj10 = obj9;
            }
            obj11 = obj10;
            xxxbs82 = l844Z6;
            str5 = l844Z7;
            f19 = valueOf3;
            ag92vGOx16 = ag92vGOx15;
            bJ6if9D75 = bJ6if9D74;
            djrprtrj10 = djrprtrj22;
            NypfFTf18 = new PoseTrack_CBF5ETkcX(mnRVUi, bcoboemnl53, bcoboemnl9, bcoboemnl10, bcoboemnl15, f, bcoboemnl43, bcoboemnl16, bcoboemnl17, bcoboemnl47, bcoboemnl44, bcoboemnl45, bcoboemnl46, bcoboemnl48, bcoboemnl49, bcoboemnl50, bcoboemnl51, bcoboemnl52, j, i, bcoboemnl18, bcoboemnl19);
            a9wpCYS6 = a9wpCYS;
            a9wpCYS6.IlzY9q(NypfFTf18);
            wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.whjgU(xxxbs82, str5, f19, (PointerInputEventHandler) NypfFTf18), a9wpCYS6, 0);
            a9wpCYS6.rGxYDgGQl();
            PoseTrack_A9wpCYS a9wpCYS132 = a9wpCYS6;
            pCMOplmOO(f2, oeH2scV0n, i, bcoboemnl9, set6, f, bcoboemnl7, bcoboemnl8, bcoboemnl11, bcoboemnl23, bcoboemnl15, bcoboemnl16, bcoboemnl17, bcoboemnl10, j, bcoboemnl18, bcoboemnl19, bcoboemnl14, mnRVUi, list2, set8, a9wpCYS132);
            PoseTrack_A9wpCYS a9wpCYS142 = a9wpCYS132;
            if (efpUr) {
            }
            a9wpCYS142.O6GpiiET();
            a9wpCYS142.rGxYDgGQl();
            if (contains2) {
            }
            a9wpCYS7.O6GpiiET();
            a9wpCYS7.rGxYDgGQl();
            a9wpCYS7.rGxYDgGQl();
        }
        VqSO4Lt3 = FLGa5.l844Z;
        xxxBs8 K9OlLG22 = EffectDef_rFNUJbAal.K9OlLG(K9OlLG, f25, VqSO4Lt3, whjgU6);
        String l844Z32 = mnRVUi2.l844Z();
        valueOf = Float.valueOf(ul9uLJUM(bcoboemnl14));
        HFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl7) | a9wpCYS2.HFMOOd6dn(bcoboemnl8) | a9wpCYS2.ADIKda(mnRVUi2) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.ul9uLJUM(f) | a9wpCYS2.HFMOOd6dn(bcoboemnl11) | a9wpCYS2.HFMOOd6dn(dlg4i2);
        Object NypfFTf132 = a9wpCYS2.NypfFTf();
        if (HFMOOd6dn) {
        }
        f11 = LyrUgTu;
        f12 = ul9uLJUM6;
        list2 = kpJ6UDC;
        obj4 = obj30;
        djrprtrj5 = djrprtrj20;
        f13 = valueOf;
        MnRVUi mnRVUi92 = mnRVUi2;
        ag92vGOx12 = ag92vGOx111;
        PoseTrack_cuvNvy cuvnvy2 = new PoseTrack_cuvNvy(mnRVUi92, nxY6Wnl, dlg4i2, bcoboemnl7, bcoboemnl8, bcoboemnl9, bcoboemnl10, f, bcoboemnl11);
        a9wpCYS2.IlzY9q(cuvnvy2);
        obj5 = cuvnvy2;
        xxxBs8 whjgU72 = PoseTrack_xSvDYbMr.whjgU(K9OlLG22, l844Z32, f13, (PointerInputEventHandler) obj5);
        BrWb7v ul9uLJUM72 = wu3fxQOM.ul9uLJUM(djrprtrj19, false);
        hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
        SLvc5Mh efpUr62 = a9wpCYS2.efpUr();
        xxxBs8 hnbcH42 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU72);
        KJ6awnFR5 QVd7WzeM22 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
        if (a9wpCYS2.JDp16()) {
        }
        PoseTrack_B4nhmkOZi ADIKda32 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM72, a9wpCYS2, efpUr62);
        if (!a9wpCYS2.JDp16()) {
        }
        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, ADIKda32);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH42);
        int i242 = 3;
        if (z7) {
        }
        if (((Boolean) bcoboemnl21.getValue()).booleanValue()) {
        }
        a9wpCYS4.O6GpiiET();
        ul9uLJUM = mnRVUi3.ul9uLJUM();
        if (ul9uLJUM != null) {
        }
        a9wpCYS4.O6GpiiET();
        if (z7) {
        }
        a9wpCYS5.O6GpiiET();
        dJrprtRJ djrprtrj222 = djrprtrj9;
        xxxBs8 l844Z62 = K1RHrz.l844Z(bJ6if9D74.f6rOkeW(ag92vGOx15, djrprtrj222));
        String l844Z72 = mnRVUi.l844Z();
        Float valueOf32 = Float.valueOf(ul9uLJUM(bcoboemnl14));
        bcOBOeMNL bcoboemnl532 = bcoboemnl27;
        l844Z = a9wpCYS5.l844Z(i) | a9wpCYS5.HFMOOd6dn(bcoboemnl9) | a9wpCYS5.ADIKda(mnRVUi) | a9wpCYS5.HFMOOd6dn(bcoboemnl10) | a9wpCYS5.HFMOOd6dn(bcoboemnl15) | a9wpCYS5.HFMOOd6dn(bcoboemnl532) | a9wpCYS5.ul9uLJUM(f) | a9wpCYS5.HFMOOd6dn(bcoboemnl16) | a9wpCYS5.HFMOOd6dn(bcoboemnl17) | a9wpCYS5.UgSSdblux(j) | a9wpCYS5.HFMOOd6dn(bcoboemnl18) | a9wpCYS5.HFMOOd6dn(bcoboemnl19);
        Object NypfFTf182 = a9wpCYS.NypfFTf();
        if (l844Z) {
        }
        obj11 = obj10;
        xxxbs82 = l844Z62;
        str5 = l844Z72;
        f19 = valueOf32;
        ag92vGOx16 = ag92vGOx15;
        bJ6if9D75 = bJ6if9D74;
        djrprtrj10 = djrprtrj222;
        NypfFTf182 = new PoseTrack_CBF5ETkcX(mnRVUi, bcoboemnl532, bcoboemnl9, bcoboemnl10, bcoboemnl15, f, bcoboemnl43, bcoboemnl16, bcoboemnl17, bcoboemnl47, bcoboemnl44, bcoboemnl45, bcoboemnl46, bcoboemnl48, bcoboemnl49, bcoboemnl50, bcoboemnl51, bcoboemnl52, j, i, bcoboemnl18, bcoboemnl19);
        a9wpCYS6 = a9wpCYS;
        a9wpCYS6.IlzY9q(NypfFTf182);
        wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.whjgU(xxxbs82, str5, f19, (PointerInputEventHandler) NypfFTf182), a9wpCYS6, 0);
        a9wpCYS6.rGxYDgGQl();
        PoseTrack_A9wpCYS a9wpCYS1322 = a9wpCYS6;
        pCMOplmOO(f2, oeH2scV0n, i, bcoboemnl9, set6, f, bcoboemnl7, bcoboemnl8, bcoboemnl11, bcoboemnl23, bcoboemnl15, bcoboemnl16, bcoboemnl17, bcoboemnl10, j, bcoboemnl18, bcoboemnl19, bcoboemnl14, mnRVUi, list2, set8, a9wpCYS1322);
        PoseTrack_A9wpCYS a9wpCYS1422 = a9wpCYS1322;
        if (efpUr) {
        }
        a9wpCYS1422.O6GpiiET();
        a9wpCYS1422.rGxYDgGQl();
        if (contains2) {
        }
        a9wpCYS7.O6GpiiET();
        a9wpCYS7.rGxYDgGQl();
        a9wpCYS7.rGxYDgGQl();
    }

    public static final void VqSO4Lt(float f, bcOBOeMNL bcoboemnl) {
        bcoboemnl.setValue(Float.valueOf(f));
    }

    public static final List YjE2wtb2(String str) {
        str.getClass();
        hdYbi.QVd7WzeM.getClass();
        List rj2oTU = Model3D_ts1.rj2oTU(str);
        return rj2oTU == null ? Timeline_xc1.LjzdkTaiR(str) : rj2oTU;
    }

    public static final float efpUr(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_rDGEZzxE rdgezzxe) {
        int intValue = ((Number) ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW()).intValue();
        return rdgezzxe.HFMOOd6dn() - (intValue >= 0 ? Math.max(intValue, ((Number) bcoboemnl2.getValue()).floatValue()) : ((Number) bcoboemnl3.getValue()).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [HZG6iE9] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    public static final ArrayList ezDzCv6(Map map, dLG4I dlg4i, Map map2, Set set, Set set2, HZG6iE9 hZG6iE9, String str) {
        iSrlW8ZYG isrlw8zyg;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        if (set.contains(str)) {
            yzolvGg.add("kfPos*");
        }
        if (set2.contains(str)) {
            yzolvGg.add("kfRot*");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            isrlw8zyg = iSrlW8ZYG.ADIKda;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ?? r8 = (List) ((Map) entry.getValue()).get(str);
            if (r8 != 0) {
                isrlw8zyg = r8;
            }
            if (!isrlw8zyg.isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : keySet) {
            String str4 = (String) obj;
            OymPr oymPr = hdYbi.wG8XtF;
            if (oymPr == null || !oymPr.isEmpty()) {
                oymPr.getClass();
                BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                while (bkdhlj.hasNext()) {
                    if (((hdYbi) bkdhlj.next()).ADIKda.equals(str4)) {
                        break;
                    }
                }
            }
            arrayList2.add(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            hdYbi.QVd7WzeM.getClass();
            String v1apS = Model3D_ts1.v1apS((String) obj2);
            if (v1apS != null) {
                arrayList3.add(v1apS);
            }
        }
        yzolvGg.addAll(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)));
        keVpa AAWjF6fH = Timeline_xc1.AAWjF6fH(yzolvGg);
        ArrayList arrayList4 = new ArrayList();
        ListIterator listIterator = AAWjF6fH.listIterator(0);
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                break;
            }
            String str5 = (String) l3yuamda6.next();
            hdYbi.QVd7WzeM.getClass();
            List rj2oTU = Model3D_ts1.rj2oTU(str5);
            if (rj2oTU == null) {
                rj2oTU = isrlw8zyg;
            }
            kD6XDyk.rinpGNjq6(rj2oTU, arrayList4);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList4);
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            List list = null;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry2 = (Map.Entry) it2.next();
            String str6 = (String) entry2.getKey();
            Map map3 = (Map) entry2.getValue();
            if (!veVFw0SX.contains(str6)) {
                List list2 = (List) map3.get(str);
                if (list2 != null) {
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(Long.valueOf(((AXn6vn2N) it3.next()).AAWjF6fH));
                    }
                    list = BVWVeKmIb.kpJ6UDC(arrayList5);
                }
                if (list == null) {
                    list = isrlw8zyg;
                }
                if (!list.isEmpty() && (str3 = (String) hZG6iE9.invoke(str, str6)) != null) {
                    arrayList.add(new DYomg81R(str3, str6, list, false));
                }
            }
        }
        ListIterator listIterator2 = AAWjF6fH.listIterator(0);
        while (true) {
            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
            if (!l3yuamda62.hasNext()) {
                break;
            }
            String str7 = (String) l3yuamda62.next();
            hdYbi.QVd7WzeM.getClass();
            List rj2oTU2 = Model3D_ts1.rj2oTU(str7);
            if (rj2oTU2 == null) {
                rj2oTU2 = isrlw8zyg;
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = rj2oTU2.iterator();
            while (it4.hasNext()) {
                Map map4 = (Map) map.get((String) it4.next());
                List list3 = map4 != null ? (List) map4.get(str) : null;
                if (list3 == null) {
                    list3 = isrlw8zyg;
                }
                kD6XDyk.rinpGNjq6(list3, arrayList6);
            }
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
            int size2 = arrayList6.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList6.get(i2);
                i2++;
                arrayList7.add(Long.valueOf(((AXn6vn2N) obj3).AAWjF6fH));
            }
            List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList7)));
            if (!kpJ6UDC.isEmpty() && (str2 = (String) hZG6iE9.invoke(str, str7)) != null) {
                arrayList.add(new DYomg81R(str2, str7, kpJ6UDC, false));
            }
        }
        for (DataModel_yluye yluyeVar : (Iterable) dlg4i.invoke(str)) {
            String str8 = (String) yluyeVar.ADIKda;
            String str9 = (String) yluyeVar.AAWjF6fH;
            if (!arrayList.isEmpty()) {
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    if (EffectDef_kpF3wsvz.efpUr(((DYomg81R) obj4).whjgU, str8)) {
                        break;
                    }
                }
            }
            arrayList.add(new DYomg81R(str9, str8, isrlw8zyg, false));
        }
        List<UZ4YvC7S4> list4 = (List) map2.get(str);
        if (list4 != null) {
            for (UZ4YvC7S4 uZ4YvC7S4 : list4) {
                arrayList.add(new DYomg81R(uZ4YvC7S4.ezDzCv6, uZ4YvC7S4.ul9uLJUM, uZ4YvC7S4.l844Z, true));
            }
        }
        return arrayList;
    }

    public static final void f6rOkeW(final OeH2scV0n oeH2scV0n, final dLG4I dlg4i, final long j, final int i, final OeH2scV0n oeH2scV0n2, final OeH2scV0n oeH2scV0n3, final OeH2scV0n oeH2scV0n4, final List list, final dLG4I dlg4i2, final OeH2scV0n oeH2scV0n5, final float f, final OeH2scV0n oeH2scV0n6, final List list2, final dLG4I dlg4i3, final HZG6iE9 hZG6iE9, final boolean Ads_z, final List list3, final jAL4kp1Rj jal4kp1rj, final String str, final dLG4I dlg4i4, final Set set, final GDlMcAC gDlMcAC, final vcdmTr vcdmtr, final HZG6iE9 hZG6iE92, final kmkB5Mu2w kmkb5mu2w, final Map map, final Map map2, final HZG6iE9 hZG6iE93, final dLG4I dlg4i5, final HZG6iE9 hZG6iE94, final HZG6iE9 hZG6iE95, final HZG6iE9 hZG6iE96, final dLG4I dlg4i6, final Set set2, final Set set3, final dLG4I dlg4i7, final HZG6iE9 hZG6iE97, final int i2, final HZG6iE9 hZG6iE98, final dLG4I dlg4i8, final dLG4I dlg4i9, final dLG4I dlg4i10, final Map map3, final Map map4, final String str2, final Set set4, final String str3, final Set set5, final Set set6, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i3) {
        Object obj;
        boolean z2;
        Object obj2;
        List[] listArr;
        DataModel_j7erPF j7erpf;
        ArrayList arrayList;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        final ArrayList arrayList2;
        bcOBOeMNL bcoboemnl3;
        Object obj3;
        zoc2E zoc2e;
        boolean z3;
        xxxBs8 UgSSdblux;
        xxxBs8 whjgU2;
        oeH2scV0n.getClass();
        dlg4i.getClass();
        list3.getClass();
        dlg4i4.getClass();
        gDlMcAC.getClass();
        vcdmtr.getClass();
        a9wpCYS.tGbU5au(-2056250787);
        int i4 = i3 | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.UgSSdblux(j) ? 256 : 128) | (a9wpCYS.l844Z(i) ? 2048 : 1024) | (a9wpCYS.ADIKda(list) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i2) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(oeH2scV0n5) ? 536870912 : 268435456);
        Map map5 = map2;
        if (a9wpCYS.EdgpIq(i4 & 1, ((i4 & 306783379) == 306783378 && (((((((((('0' | (a9wpCYS.ul9uLJUM(f) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(list2) ? 256 : 128)) | (a9wpCYS.ADIKda(dlg4i3) ? 2048 : 1024)) | (a9wpCYS.ADIKda(hZG6iE9) ? 16384 : 8192)) | (a9wpCYS.pCMOplmOO(Ads_z) ? 131072 : 65536)) | (a9wpCYS.ADIKda(list3) ? 1048576 : 524288)) | (a9wpCYS.ADIKda(jal4kp1rj) ? 8388608 : 4194304)) | (a9wpCYS.HFMOOd6dn(str) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(dlg4i4) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((((a9wpCYS.ADIKda(set) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(gDlMcAC) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(vcdmtr) ? 256 : 128)) | (a9wpCYS.ADIKda(hZG6iE92) ? 2048 : 1024)) | (a9wpCYS.ADIKda(kmkb5mu2w) ? 16384 : 8192)) | (a9wpCYS.ADIKda(map) ? 131072 : 65536)) | (a9wpCYS.ADIKda(map5) ? 1048576 : 524288)) | (a9wpCYS.ADIKda(hZG6iE93) ? 8388608 : 4194304)) | (a9wpCYS.ADIKda(dlg4i5) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(hZG6iE94) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((((a9wpCYS.ADIKda(hZG6iE95) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(hZG6iE96) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(dlg4i6) ? 256 : 128)) | (a9wpCYS.ADIKda(set2) ? 2048 : 1024)) | (a9wpCYS.ADIKda(set3) ? 16384 : 8192)) | (a9wpCYS.ADIKda(dlg4i7) ? 131072 : 65536)) | (a9wpCYS.ADIKda(hZG6iE97) ? 1048576 : 524288)) | (a9wpCYS.l844Z(i2) ? 8388608 : 4194304)) | (a9wpCYS.ADIKda(hZG6iE98) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(dlg4i8) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && ((((((((((0 | (a9wpCYS.ADIKda(dlg4i9) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(dlg4i10) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(map3) ? (char) 256 : (char) 128)) | (a9wpCYS.ADIKda(map4) ? (char) 2048 : (char) 1024)) | (a9wpCYS.HFMOOd6dn(str2) ? (char) 16384 : (char) 8192)) | (a9wpCYS.ADIKda(set4) ? (char) 0 : (char) 0)) | (a9wpCYS.HFMOOd6dn(str3) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(set5) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(set6) ? (char) 0 : (char) 0)) & 306783379) == 306783378) ? false : true)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(list3, a9wpCYS);
            final bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(map5, a9wpCYS);
            final bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            final bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(vcdmtr, a9wpCYS);
            final bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE92, a9wpCYS);
            final bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(kmkb5mu2w, a9wpCYS);
            final bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(gDlMcAC, a9wpCYS);
            final bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(str, a9wpCYS);
            final bcOBOeMNL nxY6Wnl9 = EffectDef_lpDEzQ097.nxY6Wnl(set4, a9wpCYS);
            final bcOBOeMNL nxY6Wnl10 = EffectDef_lpDEzQ097.nxY6Wnl(str3, a9wpCYS);
            final bcOBOeMNL nxY6Wnl11 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i3, a9wpCYS);
            final bcOBOeMNL nxY6Wnl12 = EffectDef_lpDEzQ097.nxY6Wnl(str2, a9wpCYS);
            final bcOBOeMNL nxY6Wnl13 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE94, a9wpCYS);
            final bcOBOeMNL nxY6Wnl14 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i10, a9wpCYS);
            final bcOBOeMNL nxY6Wnl15 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(Ads_z), a9wpCYS);
            final bcOBOeMNL nxY6Wnl16 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i4, a9wpCYS);
            final bcOBOeMNL nxY6Wnl17 = EffectDef_lpDEzQ097.nxY6Wnl(list2, a9wpCYS);
            final bcOBOeMNL nxY6Wnl18 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            Object obj4 = FIgRr.f6rOkeW;
            if (NypfFTf == obj4) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj4) {
                z2 = true;
                List[] listArr2 = new List[1];
                a9wpCYS.IlzY9q(listArr2);
                obj = listArr2;
            } else {
                obj = NypfFTf2;
                z2 = true;
            }
            List[] listArr3 = (List[]) obj;
            boolean Ads_z4 = z2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj4) {
                boolean[] zArr = new boolean[2];
                zArr[0] = Ads_z4;
                zArr[Ads_z4 ? 1 : 0] = false;
                a9wpCYS.IlzY9q(zArr);
                obj2 = zArr;
            } else {
                obj2 = NypfFTf3;
            }
            final boolean[] zArr2 = (boolean[]) obj2;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj4) {
                listArr = listArr3;
                String[] strArr = new String[Ads_z4 ? 1 : 0];
                a9wpCYS.IlzY9q(strArr);
                NypfFTf4 = strArr;
            } else {
                listArr = listArr3;
            }
            final String[] strArr2 = (String[]) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            float f2 = ezDzCv6;
            if (NypfFTf5 == obj4) {
                NypfFTf5 = EffectDef_uz.Nz1TwXGk(ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) NypfFTf5;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == obj4) {
                NypfFTf6 = EffectDef_uz.Nz1TwXGk(ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            final DataModel_j7erPF j7erpf3 = (DataModel_j7erPF) NypfFTf6;
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            if (NypfFTf7 == obj4) {
                NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            final bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf7;
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (NypfFTf8 == obj4) {
                NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(ezDzCv6));
                a9wpCYS.IlzY9q(NypfFTf8);
            }
            final bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf8;
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            if (NypfFTf9 == obj4) {
                NypfFTf9 = EffectDef_uz.Nz1TwXGk(ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf9);
            }
            final DataModel_j7erPF j7erpf4 = (DataModel_j7erPF) NypfFTf9;
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            if (NypfFTf10 == obj4) {
                NypfFTf10 = EffectDef_uz.Nz1TwXGk(ezDzCv6);
                a9wpCYS.IlzY9q(NypfFTf10);
            }
            final DataModel_j7erPF j7erpf5 = (DataModel_j7erPF) NypfFTf10;
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            if (NypfFTf11 == obj4) {
                NypfFTf11 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf11);
            }
            final bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf11;
            Object NypfFTf12 = a9wpCYS.NypfFTf();
            if (NypfFTf12 == obj4) {
                j7erpf = j7erpf2;
                List[] listArr4 = new List[1];
                a9wpCYS.IlzY9q(listArr4);
                NypfFTf12 = listArr4;
            } else {
                j7erpf = j7erpf2;
            }
            List[] listArr5 = (List[]) NypfFTf12;
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            u3kuG u3kug = u3kuG.ADIKda;
            if (NypfFTf13 == obj4) {
                NypfFTf13 = EffectDef_lpDEzQ097.Nz1TwXGk(u3kug);
                a9wpCYS.IlzY9q(NypfFTf13);
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf13;
            Object NypfFTf14 = a9wpCYS.NypfFTf();
            if (NypfFTf14 == obj4) {
                NypfFTf14 = EffectDef_lpDEzQ097.Nz1TwXGk(u3kug);
                a9wpCYS.IlzY9q(NypfFTf14);
            }
            bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf14;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : list3) {
                List[] listArr6 = listArr5;
                if (((MnRVUi) obj5).yzolvGg == rMiNPd.GROUP) {
                    arrayList3.add(obj5);
                }
                listArr5 = listArr6;
            }
            final List[] listArr7 = listArr5;
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
            int size = arrayList3.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj6 = arrayList3.get(i5);
                i5++;
                arrayList4.add(((MnRVUi) obj6).l844Z());
                arrayList3 = arrayList3;
            }
            boolean ADIKda = a9wpCYS.ADIKda(arrayList4);
            Object NypfFTf15 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf15 == obj4) {
                NypfFTf15 = new Graphics_RyQn1YFc(arrayList4, bcoboemnl8, bcoboemnl9, skjdi, 17);
                arrayList = arrayList4;
                bcoboemnl = bcoboemnl8;
                a9wpCYS.IlzY9q(NypfFTf15);
            } else {
                arrayList = arrayList4;
                bcoboemnl = bcoboemnl8;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf15, arrayList);
            String whjgU3 = deh3ea1kw.whjgU();
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(whjgU3);
            Object NypfFTf16 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf16 == obj4) {
                bcoboemnl2 = nxY6Wnl;
                NypfFTf16 = new ZIMTdmA(whjgU3, bcoboemnl, null, 1);
                a9wpCYS.IlzY9q(NypfFTf16);
            } else {
                bcoboemnl2 = nxY6Wnl;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf16, whjgU3);
            Object NypfFTf17 = a9wpCYS.NypfFTf();
            if (NypfFTf17 == obj4) {
                NypfFTf17 = EffectDef_lpDEzQ097.j8bBm6Bc();
                a9wpCYS.IlzY9q(NypfFTf17);
            }
            final DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) NypfFTf17;
            Object NypfFTf18 = a9wpCYS.NypfFTf();
            if (NypfFTf18 == obj4) {
                NypfFTf18 = new YI9iFzkso(ku1ncc8j, null, 3);
                a9wpCYS.IlzY9q(NypfFTf18);
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(str, set, (HZG6iE9) NypfFTf18, a9wpCYS);
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                MnRVUi mnRVUi = (MnRVUi) it.next();
                arrayList5.add(new I4m96r(mnRVUi.l844Z(), mnRVUi.LyrUgTu));
                it = it;
                bcoboemnl = bcoboemnl;
            }
            final bcOBOeMNL bcoboemnl10 = bcoboemnl;
            HashSet ABtCvv = Timeline_lEaEuxc.ABtCvv(arrayList5, (Set) bcoboemnl10.getValue());
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Iterator it3 = it2;
                if (ABtCvv.contains(((MnRVUi) next).l844Z())) {
                    arrayList6.add(next);
                }
                it2 = it3;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(arrayList6, 10)), 16));
            int size2 = arrayList6.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj7 = arrayList6.get(i6);
                int i7 = i6 + 1;
                MnRVUi mnRVUi2 = (MnRVUi) obj7;
                int Ads_i8 = size2;
                DataModel_yluye LjzdkTaiR = MediaCodec_L8WylxF6.LjzdkTaiR(mnRVUi2.l844Z(), zoc2E.f6rOkeW(set.contains(mnRVUi2.l844Z()) ? whjgU(map5, dlg4i7, map4, set5, set6, hZG6iE93, mnRVUi2.l844Z()) + 24 : 24.0f));
                linkedHashMap.put(LjzdkTaiR.ezDzCv6(), LjzdkTaiR.ul9uLJUM());
                map5 = map2;
                size2 = Ads_i8;
                i6 = i7;
            }
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int UI_i9 = 0;
            float f3 = 0.0f;
            for (int size3 = arrayList6.size(); UI_i9 < size3; size3 = size3) {
                Object obj8 = arrayList6.get(UI_i9);
                UI_i9++;
                MnRVUi mnRVUi3 = (MnRVUi) obj8;
                linkedHashMap2.put(mnRVUi3.l844Z(), zoc2E.f6rOkeW(f3));
                f3 += ((zoc2E) P70L5.EdgpIq(mnRVUi3.l844Z(), linkedHashMap)).ul9uLJUM();
            }
            final bcOBOeMNL nxY6Wnl19 = EffectDef_lpDEzQ097.nxY6Wnl(linkedHashMap2, a9wpCYS);
            WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
            final float VqSO4Lt = EffectDef_merbN6e.VqSO4Lt(a9wpCYS) + new pEIzG(PoseTrack_SidGeT8.LyrUgTu(a9wpCYS).l844Z, (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).f6rOkeW();
            final float f4 = f + VqSO4Lt;
            a9wpCYS.rinpGNjq6(-371325444);
            int size4 = arrayList6.size();
            int i10 = 0;
            while (i10 < size4) {
                Object obj9 = arrayList6.get(i10);
                i10++;
                f2 = ((zoc2E) P70L5.EdgpIq(((MnRVUi) obj9).l844Z(), linkedHashMap)).ul9uLJUM() + f2;
            }
            zoc2E f6rOkeW2 = zoc2E.f6rOkeW(f2 + f4);
            zoc2E f6rOkeW3 = zoc2E.f6rOkeW(((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.ezDzCv6())).A05T2PMh(260000.0f));
            if (f6rOkeW2.compareTo(f6rOkeW3) > 0) {
                f6rOkeW2 = f6rOkeW3;
            }
            final float ul9uLJUM = f6rOkeW2.ul9uLJUM();
            a9wpCYS.O6GpiiET();
            final bcOBOeMNL nxY6Wnl20 = EffectDef_lpDEzQ097.nxY6Wnl(arrayList6, a9wpCYS);
            bcOBOeMNL nxY6Wnl21 = EffectDef_lpDEzQ097.nxY6Wnl(linkedHashMap, a9wpCYS);
            final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.ezDzCv6());
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn((String) bcoboemnl5.getValue()) | a9wpCYS.HFMOOd6dn(list3);
            Object NypfFTf19 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf19 == obj4) {
                String str4 = (String) bcoboemnl5.getValue();
                if (str4 != null) {
                    ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        ArrayList arrayList8 = arrayList6;
                        MnRVUi mnRVUi4 = (MnRVUi) it4.next();
                        arrayList7.add(new I4m96r(mnRVUi4.l844Z(), mnRVUi4.LyrUgTu));
                        nxY6Wnl21 = nxY6Wnl21;
                        it4 = it4;
                        arrayList6 = arrayList8;
                    }
                    arrayList2 = arrayList6;
                    bcoboemnl3 = nxY6Wnl21;
                    obj3 = Timeline_lEaEuxc.NypfFTf(str4, arrayList7);
                } else {
                    arrayList2 = arrayList6;
                    bcoboemnl3 = nxY6Wnl21;
                    obj3 = null;
                }
                if (obj3 == null) {
                    obj3 = u3kug;
                }
                a9wpCYS.IlzY9q(obj3);
                NypfFTf19 = obj3;
            } else {
                arrayList2 = arrayList6;
                bcoboemnl3 = nxY6Wnl21;
            }
            final bcOBOeMNL nxY6Wnl22 = EffectDef_lpDEzQ097.nxY6Wnl((Set) NypfFTf19, a9wpCYS);
            boolean z5 = Ads_z || !list2.isEmpty();
            final Float valueOf = (z5 || str == null || (zoc2e = (zoc2E) linkedHashMap2.get(str)) == null) ? null : Float.valueOf(rIs4oPKOG.JYycKj(zoc2e.ul9uLJUM()));
            Object NypfFTf20 = a9wpCYS.NypfFTf();
            if (NypfFTf20 == obj4) {
                NypfFTf20 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(60.0f));
                a9wpCYS.IlzY9q(NypfFTf20);
            }
            final bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf20;
            Object NypfFTf21 = a9wpCYS.NypfFTf();
            if (NypfFTf21 == obj4) {
                NypfFTf21 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf21);
            }
            final bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf21;
            Float valueOf2 = Float.valueOf(ul9uLJUM(bcoboemnl11));
            Object NypfFTf22 = a9wpCYS.NypfFTf();
            if (NypfFTf22 == obj4) {
                z3 = z5;
                NypfFTf22 = new CzVczO4a0(bcoboemnl12, null, 1);
                a9wpCYS.IlzY9q(NypfFTf22);
            } else {
                z3 = z5;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf22, valueOf2);
            UgSSdblux = K1RHrz.UgSSdblux(xxxbs8, 1.0f);
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(UgSSdblux, XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
            final boolean z6 = z3;
            final bcOBOeMNL bcoboemnl13 = bcoboemnl3;
            final bcOBOeMNL bcoboemnl14 = bcoboemnl2;
            final List[] listArr8 = listArr;
            final DataModel_j7erPF j7erpf6 = j7erpf;
            AudioDecodeAAC_Merged.f6rOkeW(whjgU2, null, EffectDef_ahYTF0COw.ABtCvv(-151124281, new GDlMcAC() { // from class: WzpfXCJ
                /* JADX WARN: Removed duplicated region for block: B:112:0x0891  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x08a2  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x0901 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:123:0x0951  */
                /* JADX WARN: Removed duplicated region for block: B:126:0x0962  */
                /* JADX WARN: Removed duplicated region for block: B:130:0x09a4  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x09b5  */
                /* JADX WARN: Removed duplicated region for block: B:137:0x09eb A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:140:0x0a66 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0aa2  */
                /* JADX WARN: Removed duplicated region for block: B:147:0x0acc  */
                /* JADX WARN: Removed duplicated region for block: B:150:0x0afd A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:154:0x0b35 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:158:0x0b8c A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:162:0x0bd8  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x0be9  */
                /* JADX WARN: Removed duplicated region for block: B:169:0x0c2b  */
                /* JADX WARN: Removed duplicated region for block: B:172:0x0c3c  */
                /* JADX WARN: Removed duplicated region for block: B:176:0x0c72 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:180:0x0cad A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:183:0x0cd6  */
                /* JADX WARN: Removed duplicated region for block: B:186:0x0ce7  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x0d24 A[LOOP:1: B:189:0x0d0d->B:191:0x0d24, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:192:0x0e97 A[EDGE_INSN: B:192:0x0e97->B:193:0x0e97 BREAK  A[LOOP:1: B:189:0x0d0d->B:191:0x0d24], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:195:0x0ec9  */
                /* JADX WARN: Removed duplicated region for block: B:199:0x0f40  */
                /* JADX WARN: Removed duplicated region for block: B:202:0x0f51  */
                /* JADX WARN: Removed duplicated region for block: B:206:0x0f8f  */
                /* JADX WARN: Removed duplicated region for block: B:209:0x0fa0  */
                /* JADX WARN: Removed duplicated region for block: B:213:0x0fc5 A[LOOP:2: B:212:0x0fc3->B:213:0x0fc5, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:217:0x10e0  */
                /* JADX WARN: Removed duplicated region for block: B:220:0x10f1  */
                /* JADX WARN: Removed duplicated region for block: B:224:0x113f  */
                /* JADX WARN: Removed duplicated region for block: B:229:0x11ac  */
                /* JADX WARN: Removed duplicated region for block: B:232:0x11bd  */
                /* JADX WARN: Removed duplicated region for block: B:236:0x11e2 A[LOOP:3: B:235:0x11e0->B:236:0x11e2, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:240:0x123b  */
                /* JADX WARN: Removed duplicated region for block: B:243:0x127a A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:249:0x11b0  */
                /* JADX WARN: Removed duplicated region for block: B:251:0x1152  */
                /* JADX WARN: Removed duplicated region for block: B:253:0x10e4  */
                /* JADX WARN: Removed duplicated region for block: B:255:0x0f93  */
                /* JADX WARN: Removed duplicated region for block: B:257:0x0f44  */
                /* JADX WARN: Removed duplicated region for block: B:258:0x0ed3  */
                /* JADX WARN: Removed duplicated region for block: B:260:0x0cda  */
                /* JADX WARN: Removed duplicated region for block: B:264:0x0c2f  */
                /* JADX WARN: Removed duplicated region for block: B:266:0x0bdc  */
                /* JADX WARN: Removed duplicated region for block: B:270:0x0ad7  */
                /* JADX WARN: Removed duplicated region for block: B:271:0x0aae  */
                /* JADX WARN: Removed duplicated region for block: B:275:0x09a8  */
                /* JADX WARN: Removed duplicated region for block: B:277:0x0955  */
                /* JADX WARN: Removed duplicated region for block: B:280:0x0895  */
                /* JADX WARN: Removed duplicated region for block: B:281:0x0674  */
                /* JADX WARN: Removed duplicated region for block: B:355:0x059c A[LOOP:10: B:353:0x0593->B:355:0x059c, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:360:0x05de A[LOOP:11: B:358:0x05d8->B:360:0x05de, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:366:0x04f0 A[LOOP:12: B:364:0x04ea->B:366:0x04f0, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:372:0x0438 A[LOOP:13: B:370:0x042f->B:372:0x0438, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:373:0x0452 A[EDGE_INSN: B:373:0x0452->B:374:0x0452 BREAK  A[LOOP:13: B:370:0x042f->B:372:0x0438], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:375:0x0394  */
                /* JADX WARN: Removed duplicated region for block: B:377:0x033b  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0337  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x038a  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x03a0  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x03b1  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x03c0  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x046b  */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj10, Object obj11, Object obj12) {
                    bcOBOeMNL bcoboemnl15;
                    DataModel_j7erPF j7erpf7;
                    DataModel_j7erPF j7erpf8;
                    Boolean bool;
                    Object qHyWBnem;
                    RIs4oPKOG rIs4oPKOG2;
                    bcOBOeMNL bcoboemnl16;
                    bcOBOeMNL bcoboemnl17;
                    DataModel_j7erPF j7erpf9;
                    bcOBOeMNL bcoboemnl18;
                    bcOBOeMNL bcoboemnl19;
                    bcOBOeMNL bcoboemnl20;
                    bcOBOeMNL bcoboemnl21;
                    List[] listArr9;
                    bcOBOeMNL bcoboemnl22;
                    bcOBOeMNL bcoboemnl23;
                    bcOBOeMNL bcoboemnl24;
                    bcOBOeMNL bcoboemnl25;
                    RIs4oPKOG rIs4oPKOG3;
                    Object aatgqb5;
                    boolean[] zArr3;
                    i54hsDt i54hsdt;
                    bcOBOeMNL bcoboemnl26;
                    DataModel_j7erPF j7erpf10;
                    DataModel_rDGEZzxE rdgezzxe;
                    DataModel_j7erPF j7erpf11;
                    String[] strArr3;
                    List[] listArr10;
                    bcOBOeMNL bcoboemnl27;
                    bcOBOeMNL bcoboemnl28;
                    bcOBOeMNL bcoboemnl29;
                    Long valueOf3;
                    List[] listArr11;
                    float f5;
                    boolean ul9uLJUM2;
                    Object NypfFTf23;
                    i54hsDt i54hsdt2;
                    DataModel_rDGEZzxE rdgezzxe2;
                    Object NypfFTf24;
                    Object obj13;
                    final bcOBOeMNL bcoboemnl30;
                    Object NypfFTf25;
                    Object NypfFTf26;
                    umLoksz umloksz;
                    Object NypfFTf27;
                    bcOBOeMNL bcoboemnl31;
                    int i11;
                    boolean l844Z;
                    Object NypfFTf28;
                    float f6;
                    k9aSAXlAz k9asaxlaz;
                    ArrayList arrayList9;
                    float UI_f7;
                    Iterator it5;
                    vga4y9f vga4y9fVar;
                    VflyhM vflyhM;
                    List list4;
                    List list5;
                    Iterator it6;
                    float f8;
                    boolean HFMOOd6dn3;
                    VflyhM vflyhM2;
                    umLoksz umloksz2;
                    Iterator it7;
                    List list6;
                    VflyhM vflyhM3;
                    Object obj14;
                    Map map6;
                    boolean HFMOOd6dn4;
                    Object NypfFTf29;
                    VflyhM vflyhM4;
                    RIs4oPKOG rIs4oPKOG4;
                    final Map map7;
                    Iterator it8;
                    Iterator it9;
                    int i12;
                    int i13;
                    boolean l844Z2;
                    Object NypfFTf30;
                    OeH2scV0n oeH2scV0n7;
                    int size5;
                    DataModel_ku1nCC8J ku1ncc8j2;
                    long j2;
                    long j3;
                    Set set7;
                    final de0C1i de0c1i;
                    LinkedHashMap linkedHashMap3;
                    VflyhM vflyhM5;
                    Map map8;
                    dLG4I dlg4i11;
                    Map map9;
                    Set set8;
                    Set set9;
                    HZG6iE9 hZG6iE99;
                    NjgezOm njgezOm;
                    HashMap hashMap;
                    Set set10;
                    LinkedHashMap linkedHashMap4;
                    VflyhM vflyhM6;
                    Map map10;
                    dLG4I dlg4i12;
                    Map map11;
                    Set set11;
                    Set set12;
                    HZG6iE9 hZG6iE910;
                    zoc2E zoc2e2;
                    zoc2E f6rOkeW4;
                    Ag92vGOx1 ag92vGOx1;
                    NjgezOm njgezOm2;
                    bcOBOeMNL bcoboemnl32;
                    bcOBOeMNL bcoboemnl33;
                    Set set13;
                    int hashCode;
                    xxxBs8 UgSSdblux2;
                    xxxBs8 whjgU4;
                    boolean HFMOOd6dn5;
                    Object NypfFTf31;
                    List list7;
                    float Ads_f9;
                    OeH2scV0n oeH2scV0n8;
                    int i14;
                    int hashCode2;
                    int hashCode3;
                    boolean ul9uLJUM3;
                    Object NypfFTf32;
                    xxxBs8 ezDzCv62;
                    boolean HFMOOd6dn6;
                    Object NypfFTf33;
                    float f10;
                    xxxBs8 UgSSdblux3;
                    Object NypfFTf34;
                    int i15;
                    Object NypfFTf35;
                    DataModel_j7erPF j7erpf12;
                    boolean HFMOOd6dn7;
                    Object NypfFTf36;
                    OeH2scV0n oeH2scV0n9;
                    bcOBOeMNL bcoboemnl34;
                    bcOBOeMNL bcoboemnl35;
                    bcOBOeMNL bcoboemnl36;
                    umLoksz umloksz3;
                    OeH2scV0n oeH2scV0n10;
                    DataModel_j7erPF j7erpf13;
                    RHta768t rHta768t;
                    boolean HFMOOd6dn8;
                    i54hsDt i54hsdt3;
                    Object NypfFTf37;
                    float f11;
                    int i16;
                    OeH2scV0n oeH2scV0n11;
                    bcOBOeMNL bcoboemnl37;
                    boolean HFMOOd6dn9;
                    Object NypfFTf38;
                    long j4;
                    OeH2scV0n oeH2scV0n12;
                    int i17;
                    int hashCode4;
                    int hashCode5;
                    boolean ul9uLJUM4;
                    Object NypfFTf39;
                    float f12;
                    float f13;
                    float f14;
                    float f15;
                    boolean ul9uLJUM5;
                    Object NypfFTf40;
                    int hashCode6;
                    ArrayList arrayList10;
                    int size6;
                    dJrprtRJ djrprtrj;
                    int i18;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    List list8;
                    float f16;
                    bcOBOeMNL bcoboemnl38;
                    OeH2scV0n oeH2scV0n13;
                    bcOBOeMNL bcoboemnl39;
                    bcOBOeMNL bcoboemnl40;
                    bcOBOeMNL bcoboemnl41;
                    bcOBOeMNL bcoboemnl42;
                    bcOBOeMNL bcoboemnl43;
                    xxxBs8 whjgU5;
                    int hashCode7;
                    int hashCode8;
                    int size7;
                    int i19;
                    PoseTrack_A9wpCYS a9wpCYS3;
                    xxxBs8 whjgU6;
                    int hashCode9;
                    xxxBs8 UgSSdblux4;
                    boolean HFMOOd6dn10;
                    Object obj15;
                    Ag92vGOx1 ag92vGOx12;
                    Set set14;
                    WzpfXCJ wzpfXCJ;
                    RIs4oPKOG rIs4oPKOG5;
                    bcOBOeMNL bcoboemnl44;
                    bcOBOeMNL bcoboemnl45;
                    bcOBOeMNL bcoboemnl46;
                    int hashCode10;
                    int size8;
                    int i20;
                    PoseTrack_A9wpCYS a9wpCYS4;
                    Object obj16;
                    Object NypfFTf41;
                    boolean HFMOOd6dn11;
                    Object NypfFTf42;
                    WzpfXCJ wzpfXCJ2 = this;
                    MediaCodec_iPX7E8r ipx7e8r = (MediaCodec_iPX7E8r) obj10;
                    PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj11;
                    int intValue = ((Integer) obj12).intValue();
                    dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.QVd7WzeM;
                    ipx7e8r.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS5.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    boolean EdgpIq = a9wpCYS5.EdgpIq(intValue & 1, (intValue & 19) != 18);
                    RHta768t rHta768t2 = RHta768t.f6rOkeW;
                    if (!EdgpIq) {
                        a9wpCYS5.VIhQS3();
                        return rHta768t2;
                    }
                    i54hsDt QVd7WzeM = PoseTrack_fr1.QVd7WzeM(a9wpCYS5);
                    Object NypfFTf43 = a9wpCYS5.NypfFTf();
                    Object obj17 = FIgRr.f6rOkeW;
                    if (NypfFTf43 == obj17) {
                        NypfFTf43 = EffectDef_uz.Nz1TwXGk(TimelineKeyframeEngine.ezDzCv6);
                        a9wpCYS5.IlzY9q(NypfFTf43);
                    }
                    DataModel_j7erPF j7erpf14 = (DataModel_j7erPF) NypfFTf43;
                    Object NypfFTf44 = a9wpCYS5.NypfFTf();
                    if (NypfFTf44 == obj17) {
                        NypfFTf44 = EffectDef_uz.Nz1TwXGk(TimelineKeyframeEngine.ezDzCv6);
                        a9wpCYS5.IlzY9q(NypfFTf44);
                    }
                    DataModel_j7erPF j7erpf15 = (DataModel_j7erPF) NypfFTf44;
                    Float valueOf4 = Float.valueOf(TimelineKeyframeEngine.QVd7WzeM(j7erpf15));
                    Object NypfFTf45 = a9wpCYS5.NypfFTf();
                    Skjdi skjdi2 = null;
                    if (NypfFTf45 == obj17) {
                        NypfFTf45 = new YxwFqnhGZ(j7erpf15, j7erpf14, skjdi2, 22);
                        a9wpCYS5.IlzY9q(NypfFTf45);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS5, (HZG6iE9) NypfFTf45, valueOf4);
                    Boolean valueOf5 = Boolean.valueOf(z6);
                    boolean HFMOOd6dn12 = a9wpCYS5.HFMOOd6dn(QVd7WzeM);
                    Object obj18 = valueOf;
                    boolean HFMOOd6dn13 = HFMOOd6dn12 | a9wpCYS5.HFMOOd6dn(obj18);
                    Object NypfFTf46 = a9wpCYS5.NypfFTf();
                    bcOBOeMNL bcoboemnl47 = bcoboemnl5;
                    if (HFMOOd6dn13 || NypfFTf46 == obj17) {
                        bcoboemnl15 = bcoboemnl47;
                        j7erpf7 = j7erpf15;
                        Object qenqfz4 = new PoseTrack_qenqFZ4(obj18, QVd7WzeM, bcoboemnl15, j7erpf14, j7erpf7, (Skjdi) null, 7);
                        j7erpf8 = j7erpf14;
                        a9wpCYS5.IlzY9q(qenqfz4);
                        NypfFTf46 = qenqfz4;
                    } else {
                        j7erpf8 = j7erpf14;
                        bcoboemnl15 = bcoboemnl47;
                        j7erpf7 = j7erpf15;
                    }
                    String str5 = str;
                    EffectDef_wMIEmhTEE.nxY6Wnl(str5, valueOf5, obj18, (HZG6iE9) NypfFTf46, a9wpCYS5);
                    Object NypfFTf47 = a9wpCYS5.NypfFTf();
                    if (NypfFTf47 == obj17) {
                        NypfFTf47 = EffectDef_FnJjO.AAWjF6fH(0);
                        a9wpCYS5.IlzY9q(NypfFTf47);
                    }
                    DataModel_rDGEZzxE rdgezzxe3 = (DataModel_rDGEZzxE) NypfFTf47;
                    boolean z7 = ((String) bcoboemnl15.getValue()) != null;
                    RIs4oPKOG rIs4oPKOG6 = rIs4oPKOG;
                    float JYycKj = rIs4oPKOG6.JYycKj(f4);
                    float JYycKj2 = rIs4oPKOG6.JYycKj(VqSO4Lt);
                    bcOBOeMNL nxY6Wnl23 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(JYycKj), a9wpCYS5);
                    bcOBOeMNL nxY6Wnl24 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(JYycKj2), a9wpCYS5);
                    bcOBOeMNL nxY6Wnl25 = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n6, a9wpCYS5);
                    Boolean valueOf6 = Boolean.valueOf(z7);
                    boolean pCMOplmOO = a9wpCYS5.pCMOplmOO(z7) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG6) | a9wpCYS5.HFMOOd6dn(nxY6Wnl25) | a9wpCYS5.HFMOOd6dn(nxY6Wnl24) | a9wpCYS5.HFMOOd6dn(nxY6Wnl23) | a9wpCYS5.HFMOOd6dn(QVd7WzeM);
                    bcOBOeMNL bcoboemnl48 = bcoboemnl14;
                    boolean HFMOOd6dn14 = pCMOplmOO | a9wpCYS5.HFMOOd6dn(bcoboemnl48);
                    List[] listArr12 = listArr7;
                    boolean ADIKda2 = HFMOOd6dn14 | a9wpCYS5.ADIKda(listArr12);
                    bcOBOeMNL bcoboemnl49 = nxY6Wnl20;
                    boolean HFMOOd6dn15 = ADIKda2 | a9wpCYS5.HFMOOd6dn(bcoboemnl49);
                    bcOBOeMNL bcoboemnl50 = bcoboemnl13;
                    boolean HFMOOd6dn16 = HFMOOd6dn15 | a9wpCYS5.HFMOOd6dn(bcoboemnl50);
                    bcOBOeMNL bcoboemnl51 = nxY6Wnl7;
                    boolean HFMOOd6dn17 = HFMOOd6dn16 | a9wpCYS5.HFMOOd6dn(bcoboemnl51);
                    Object NypfFTf48 = a9wpCYS5.NypfFTf();
                    String str6 = str5;
                    bcOBOeMNL bcoboemnl52 = bcoboemnl7;
                    DataModel_j7erPF j7erpf16 = j7erpf4;
                    bcOBOeMNL bcoboemnl53 = bcoboemnl6;
                    if (HFMOOd6dn17 || NypfFTf48 == obj17) {
                        bool = valueOf6;
                        DataModel_j7erPF j7erpf17 = j7erpf8;
                        DataModel_j7erPF j7erpf18 = j7erpf7;
                        qHyWBnem = new QHyWBnem(z7, rIs4oPKOG6, bcoboemnl15, bcoboemnl52, j7erpf16, nxY6Wnl25, nxY6Wnl24, nxY6Wnl23, rdgezzxe3, bcoboemnl53, QVd7WzeM, j7erpf17, j7erpf18, listArr12, bcoboemnl48, bcoboemnl49, bcoboemnl50, bcoboemnl51, null);
                        rIs4oPKOG2 = rIs4oPKOG6;
                        bcoboemnl16 = bcoboemnl15;
                        bcoboemnl17 = bcoboemnl52;
                        j7erpf9 = j7erpf16;
                        bcoboemnl18 = nxY6Wnl25;
                        bcoboemnl19 = nxY6Wnl24;
                        bcoboemnl20 = nxY6Wnl23;
                        bcoboemnl21 = bcoboemnl53;
                        QVd7WzeM = QVd7WzeM;
                        j7erpf7 = j7erpf18;
                        listArr9 = listArr12;
                        bcoboemnl22 = bcoboemnl48;
                        bcoboemnl23 = bcoboemnl49;
                        bcoboemnl24 = bcoboemnl50;
                        bcoboemnl25 = bcoboemnl51;
                        j7erpf8 = j7erpf17;
                        a9wpCYS5.IlzY9q(qHyWBnem);
                    } else {
                        qHyWBnem = NypfFTf48;
                        bool = valueOf6;
                        bcoboemnl21 = bcoboemnl53;
                        rIs4oPKOG2 = rIs4oPKOG6;
                        bcoboemnl20 = nxY6Wnl23;
                        bcoboemnl16 = bcoboemnl15;
                        j7erpf9 = j7erpf16;
                        bcoboemnl17 = bcoboemnl52;
                        bcoboemnl25 = bcoboemnl51;
                        bcoboemnl22 = bcoboemnl48;
                        listArr9 = listArr12;
                        bcoboemnl19 = nxY6Wnl24;
                        bcoboemnl18 = nxY6Wnl25;
                        bcoboemnl23 = bcoboemnl49;
                        bcoboemnl24 = bcoboemnl50;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS5, (HZG6iE9) qHyWBnem, bool);
                    bcOBOeMNL bcoboemnl54 = bcoboemnl4;
                    boolean z8 = ((String) bcoboemnl54.getValue()) != null;
                    Boolean valueOf7 = Boolean.valueOf(z8);
                    boolean pCMOplmOO2 = a9wpCYS5.pCMOplmOO(z8) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG2);
                    bcOBOeMNL bcoboemnl55 = bcoboemnl22;
                    boolean[] zArr4 = zArr2;
                    boolean ADIKda3 = pCMOplmOO2 | a9wpCYS5.ADIKda(zArr4) | a9wpCYS5.HFMOOd6dn(bcoboemnl18) | a9wpCYS5.HFMOOd6dn(bcoboemnl19) | a9wpCYS5.HFMOOd6dn(bcoboemnl20) | a9wpCYS5.HFMOOd6dn(QVd7WzeM);
                    bcOBOeMNL bcoboemnl56 = bcoboemnl20;
                    String[] strArr4 = strArr2;
                    boolean ADIKda4 = ADIKda3 | a9wpCYS5.ADIKda(strArr4);
                    List[] listArr13 = listArr8;
                    boolean ADIKda5 = ADIKda4 | a9wpCYS5.ADIKda(listArr13) | a9wpCYS5.HFMOOd6dn(bcoboemnl23);
                    bcOBOeMNL bcoboemnl57 = nxY6Wnl18;
                    boolean HFMOOd6dn18 = ADIKda5 | a9wpCYS5.HFMOOd6dn(bcoboemnl57) | a9wpCYS5.HFMOOd6dn(bcoboemnl24);
                    Object NypfFTf49 = a9wpCYS5.NypfFTf();
                    bcOBOeMNL bcoboemnl58 = bcoboemnl19;
                    DataModel_j7erPF j7erpf19 = j7erpf6;
                    if (HFMOOd6dn18 || NypfFTf49 == obj17) {
                        i54hsDt i54hsdt4 = QVd7WzeM;
                        rIs4oPKOG3 = rIs4oPKOG2;
                        DataModel_j7erPF j7erpf20 = j7erpf8;
                        bcOBOeMNL bcoboemnl59 = bcoboemnl23;
                        bcOBOeMNL bcoboemnl60 = bcoboemnl24;
                        aatgqb5 = new aaTGqb5(z8, rIs4oPKOG3, zArr4, i54hsdt4, bcoboemnl54, j7erpf19, bcoboemnl18, bcoboemnl58, bcoboemnl56, rdgezzxe3, j7erpf20, j7erpf7, bcoboemnl59, bcoboemnl60, strArr4, listArr13, bcoboemnl57, null);
                        zArr3 = zArr4;
                        i54hsdt = i54hsdt4;
                        bcoboemnl26 = bcoboemnl54;
                        j7erpf10 = j7erpf19;
                        rdgezzxe = rdgezzxe3;
                        j7erpf11 = j7erpf20;
                        strArr3 = strArr4;
                        listArr10 = listArr13;
                        bcoboemnl27 = bcoboemnl57;
                        bcoboemnl28 = bcoboemnl59;
                        bcoboemnl29 = bcoboemnl60;
                        a9wpCYS5.IlzY9q(aatgqb5);
                    } else {
                        aatgqb5 = NypfFTf49;
                        j7erpf10 = j7erpf19;
                        zArr3 = zArr4;
                        i54hsdt = QVd7WzeM;
                        bcoboemnl27 = bcoboemnl57;
                        rdgezzxe = rdgezzxe3;
                        strArr3 = strArr4;
                        listArr10 = listArr13;
                        bcoboemnl26 = bcoboemnl54;
                        j7erpf11 = j7erpf8;
                        bcoboemnl28 = bcoboemnl23;
                        bcoboemnl29 = bcoboemnl24;
                        rIs4oPKOG3 = rIs4oPKOG2;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS5, (HZG6iE9) aatgqb5, valueOf7);
                    VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS5);
                    float ezDzCv63 = ipx7e8r.ezDzCv6() / 2.0f;
                    Iterator it10 = list3.iterator();
                    if (it10.hasNext()) {
                        valueOf3 = Long.valueOf(((MnRVUi) it10.next()).ADIKda());
                        while (it10.hasNext()) {
                            Long valueOf8 = Long.valueOf(((MnRVUi) it10.next()).ADIKda());
                            if (valueOf3.compareTo(valueOf8) < 0) {
                                valueOf3 = valueOf8;
                            }
                        }
                    } else {
                        valueOf3 = null;
                    }
                    long longValue = valueOf3 != null ? valueOf3.longValue() : 0L;
                    long j5 = j;
                    long max = Math.max(j5, longValue);
                    float f6rOkeW5 = rIs4oPKOG3.f6rOkeW();
                    if (max <= 0 || f6rOkeW5 <= TimelineKeyframeEngine.ezDzCv6) {
                        listArr11 = listArr9;
                    } else {
                        listArr11 = listArr9;
                        float f17 = (200000.0f / f6rOkeW5) / (max / 1000.0f);
                        if (f17 <= 400.0f) {
                            f5 = f17;
                            bcOBOeMNL nxY6Wnl26 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f5), a9wpCYS5);
                            bcOBOeMNL bcoboemnl61 = bcoboemnl11;
                            float ul9uLJUM6 = TimelineKeyframeEngine.ul9uLJUM(bcoboemnl61);
                            float f18 = ul9uLJUM6 <= f5 ? f5 : ul9uLJUM6;
                            Float valueOf9 = Float.valueOf(f5);
                            ul9uLJUM2 = a9wpCYS5.ul9uLJUM(f5);
                            DataModel_j7erPF j7erpf21 = j7erpf11;
                            NypfFTf23 = a9wpCYS5.NypfFTf();
                            if (!ul9uLJUM2 || NypfFTf23 == obj17) {
                                i54hsdt2 = i54hsdt;
                                rdgezzxe2 = rdgezzxe;
                                NypfFTf23 = new f65mcqRT(f5, bcoboemnl61, null, 2);
                                a9wpCYS5.IlzY9q(NypfFTf23);
                            } else {
                                i54hsdt2 = i54hsdt;
                                rdgezzxe2 = rdgezzxe;
                            }
                            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS5, (HZG6iE9) NypfFTf23, valueOf9);
                            final float JYycKj3 = rIs4oPKOG3.JYycKj(f18);
                            float LyrUgTu = TimelineKeyframeEngine.LyrUgTu(max, f18);
                            float wZgCypW = TimelineKeyframeEngine.wZgCypW(max, JYycKj3);
                            float JYycKj4 = rIs4oPKOG3.JYycKj(ezDzCv63);
                            float f19 = JYycKj4 * 2.0f;
                            float YjE2wtb2 = EffectDef_p54LN8d.YjE2wtb2(wZgCypW - f19, TimelineKeyframeEngine.ezDzCv6) / 2.0f;
                            NypfFTf24 = a9wpCYS5.NypfFTf();
                            if (NypfFTf24 != obj17) {
                                obj13 = null;
                                NypfFTf24 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                                a9wpCYS5.IlzY9q(NypfFTf24);
                            } else {
                                obj13 = null;
                            }
                            bcoboemnl30 = (bcOBOeMNL) NypfFTf24;
                            NypfFTf25 = a9wpCYS5.NypfFTf();
                            if (NypfFTf25 == obj17) {
                                NypfFTf25 = EffectDef_lpDEzQ097.Nz1TwXGk(obj13);
                                a9wpCYS5.IlzY9q(NypfFTf25);
                            }
                            bcOBOeMNL bcoboemnl62 = (bcOBOeMNL) NypfFTf25;
                            NypfFTf26 = a9wpCYS5.NypfFTf();
                            if (NypfFTf26 == obj17) {
                                NypfFTf26 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS5);
                                a9wpCYS5.IlzY9q(NypfFTf26);
                            }
                            umloksz = (umLoksz) NypfFTf26;
                            NypfFTf27 = a9wpCYS5.NypfFTf();
                            if (NypfFTf27 == obj17) {
                                NypfFTf27 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                                a9wpCYS5.IlzY9q(NypfFTf27);
                            }
                            bcOBOeMNL bcoboemnl63 = (bcOBOeMNL) NypfFTf27;
                            float f20 = f19;
                            bcoboemnl31 = bcoboemnl61;
                            i11 = (int) (j5 / 1000);
                            l844Z = a9wpCYS5.l844Z(i11) | a9wpCYS5.HFMOOd6dn(kYyJL6z);
                            NypfFTf28 = a9wpCYS5.NypfFTf();
                            f6 = f18;
                            if (!l844Z || NypfFTf28 == obj17) {
                                k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(8), ZSYDwg6.yzolvGg, null, null, null, 0L, 0, 0L, null, 16777208);
                                yLL1s yll1s = new yLL1s(0, i11);
                                UI_f7 = ezDzCv63;
                                arrayList9 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                                it5 = yll1s.iterator();
                                while (true) {
                                    vga4y9fVar = (vga4y9f) it5;
                                    if (vga4y9fVar.hasNext()) {
                                        break;
                                    }
                                    arrayList9.add(VflyhM.f6rOkeW(kYyJL6z, String.valueOf(vga4y9fVar.nextInt()), k9asaxlaz, 0L, 1020));
                                }
                                vflyhM = kYyJL6z;
                                a9wpCYS5.IlzY9q(arrayList9);
                                NypfFTf28 = arrayList9;
                            } else {
                                UI_f7 = ezDzCv63;
                                vflyhM = kYyJL6z;
                            }
                            list4 = (List) NypfFTf28;
                            ArrayList arrayList11 = new ArrayList();
                            list5 = list;
                            it6 = list5.iterator();
                            while (it6.hasNext()) {
                                float f21 = f20;
                                String str7 = ((xG1gGP) it6.next()).whjgU;
                                if (FrFCZD.M2b6zB(str7)) {
                                    str7 = null;
                                }
                                if (str7 != null) {
                                    arrayList11.add(str7);
                                }
                                f20 = f21;
                            }
                            f8 = f20;
                            List bZnQgG = BVWVeKmIb.bZnQgG(arrayList11);
                            HFMOOd6dn3 = a9wpCYS5.HFMOOd6dn(bZnQgG) | a9wpCYS5.HFMOOd6dn(vflyhM);
                            vflyhM2 = vflyhM;
                            Object NypfFTf50 = a9wpCYS5.NypfFTf();
                            if (!HFMOOd6dn3 || NypfFTf50 == obj17) {
                                long ADIKda6 = XcKdE5p6S.ADIKda();
                                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(8);
                                ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
                                k9aSAXlAz k9asaxlaz2 = new k9aSAXlAz(ADIKda6, kYyJL6z2, EffectDef_ts0.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                                umloksz2 = umloksz;
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(bZnQgG, 10)), 16));
                                it7 = bZnQgG.iterator();
                                while (it7.hasNext()) {
                                    Object next2 = it7.next();
                                    linkedHashMap5.put(next2, VflyhM.f6rOkeW(vflyhM2, (String) next2, k9asaxlaz2, 0L, 1020));
                                    it7 = it7;
                                    list4 = list4;
                                }
                                list6 = list4;
                                vflyhM3 = vflyhM2;
                                a9wpCYS5.IlzY9q(linkedHashMap5);
                                obj14 = linkedHashMap5;
                            } else {
                                list6 = list4;
                                umloksz2 = umloksz;
                                vflyhM3 = vflyhM2;
                                obj14 = NypfFTf50;
                            }
                            map6 = (Map) obj14;
                            HFMOOd6dn4 = a9wpCYS5.HFMOOd6dn(bZnQgG) | a9wpCYS5.HFMOOd6dn(vflyhM3) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG3);
                            NypfFTf29 = a9wpCYS5.NypfFTf();
                            if (!HFMOOd6dn4 || NypfFTf29 == obj17) {
                                k9aSAXlAz k9asaxlaz3 = new k9aSAXlAz(XcKdE5p6S.ADIKda(), EffectDef_swMCD5Wa.kYyJL6z(9), ZSYDwg6.wZgCypW, null, null, null, 0L, 0, 0L, null, 16777208);
                                k9aSAXlAz k9asaxlaz4 = new k9aSAXlAz(XcKdE5p6S.ADIKda(), EffectDef_swMCD5Wa.kYyJL6z(9), EffectDef_ts0.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                                int tbvUv = rIs4oPKOG3.tbvUv(110.0f);
                                vflyhM4 = vflyhM3;
                                rIs4oPKOG4 = rIs4oPKOG3;
                                nAWvZYE nawvzye = new nAWvZYE('0', '9');
                                map7 = map6;
                                ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(nawvzye, 10));
                                it8 = nawvzye.iterator();
                                while (((OO6ss) it8).hasNext()) {
                                    arrayList12.add(VflyhM.f6rOkeW(vflyhM4, String.valueOf(((Pmd0mgK) it8).f6rOkeW()), k9asaxlaz3, 0L, 1020));
                                }
                                QM13DLl5f f6rOkeW6 = VflyhM.f6rOkeW(vflyhM4, ":", k9asaxlaz3, 0L, 1020);
                                LinkedHashMap linkedHashMap6 = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(bZnQgG, 10)), 16));
                                it9 = bZnQgG.iterator();
                                while (it9.hasNext()) {
                                    Object next3 = it9.next();
                                    linkedHashMap6.put(next3, VflyhM.f6rOkeW(vflyhM4, (String) next3, k9asaxlaz4, WbezOwy.whjgU(0, tbvUv, 0, 13), 968));
                                    it9 = it9;
                                    i11 = i11;
                                }
                                i12 = i11;
                                Object wfzqu = new wfZqu(arrayList12, f6rOkeW6, linkedHashMap6);
                                a9wpCYS5.IlzY9q(wfzqu);
                                NypfFTf29 = wfzqu;
                            } else {
                                vflyhM4 = vflyhM3;
                                map7 = map6;
                                i12 = i11;
                                rIs4oPKOG4 = rIs4oPKOG3;
                            }
                            final wfZqu wfzqu2 = (wfZqu) NypfFTf29;
                            boolean HFMOOd6dn19 = a9wpCYS5.HFMOOd6dn(list5);
                            i13 = i;
                            l844Z2 = HFMOOd6dn19 | a9wpCYS5.l844Z(i13);
                            NypfFTf30 = a9wpCYS5.NypfFTf();
                            oeH2scV0n7 = oeH2scV0n;
                            if (!l844Z2 || NypfFTf30 == obj17) {
                                NypfFTf30 = EffectDef_lpDEzQ097.rj2oTU(new tnOsXP9a(i13, oeH2scV0n7, list5, 0));
                                a9wpCYS5.IlzY9q(NypfFTf30);
                            }
                            de0C1i de0c1i2 = (de0C1i) NypfFTf30;
                            DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                            size5 = ku1ncc8j3.size();
                            Set set15 = set;
                            ku1ncc8j2 = ku1ncc8j3;
                            LinkedHashMap linkedHashMap7 = linkedHashMap2;
                            Map map12 = map2;
                            dLG4I dlg4i13 = dlg4i7;
                            Map map13 = map4;
                            Set set16 = set5;
                            Set set17 = set6;
                            HZG6iE9 hZG6iE911 = hZG6iE93;
                            if (size5 >= 2) {
                                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) ku1ncc8j2.iterator();
                                if (!l3yuamda6.hasNext()) {
                                    Analytics_hLre3N.yzolvGg();
                                    return null;
                                }
                                long longValue2 = ((Number) ((DataModel_ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                                loop4: while (true) {
                                    j2 = longValue2;
                                    while (l3yuamda6.hasNext()) {
                                        longValue2 = ((Number) ((DataModel_ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                                        if (j2 > longValue2) {
                                            break;
                                        }
                                    }
                                }
                                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) ku1ncc8j2.iterator();
                                if (!l3yuamda62.hasNext()) {
                                    Analytics_hLre3N.yzolvGg();
                                    return null;
                                }
                                long longValue3 = ((Number) ((DataModel_ghIqyIBc) l3yuamda62.next()).QVd7WzeM).longValue();
                                loop6: while (true) {
                                    j3 = longValue3;
                                    while (l3yuamda62.hasNext()) {
                                        longValue3 = ((Number) ((DataModel_ghIqyIBc) l3yuamda62.next()).QVd7WzeM).longValue();
                                        if (j3 < longValue3) {
                                            break;
                                        }
                                    }
                                }
                                if (j3 > j2) {
                                    HashMap hashMap2 = new HashMap();
                                    Iterator it11 = ku1ncc8j2.iterator();
                                    zoc2E zoc2e3 = null;
                                    zoc2E zoc2e4 = null;
                                    while (true) {
                                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) it11;
                                        if (!l3yuamda63.hasNext()) {
                                            break;
                                        }
                                        DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) l3yuamda63.next();
                                        Iterator it12 = it11;
                                        String str8 = (String) ghiqyibc.f6rOkeW();
                                        de0C1i de0c1i3 = de0c1i2;
                                        String str9 = (String) ghiqyibc.whjgU();
                                        if (!set15.contains(str8) || (zoc2e2 = (zoc2E) linkedHashMap7.get(str8)) == null) {
                                            hashMap = hashMap2;
                                            set10 = set15;
                                            linkedHashMap4 = linkedHashMap7;
                                            vflyhM6 = vflyhM4;
                                            map10 = map12;
                                            dlg4i12 = dlg4i13;
                                            map11 = map13;
                                            set11 = set16;
                                            set12 = set17;
                                            hZG6iE910 = hZG6iE911;
                                        } else {
                                            float ul9uLJUM7 = zoc2e2.ul9uLJUM();
                                            Object obj19 = hashMap2.get(str8);
                                            if (obj19 == null) {
                                                ArrayList ezDzCv64 = TimelineKeyframeEngine.ezDzCv6(map12, dlg4i13, map13, set16, set17, hZG6iE911, str8);
                                                set10 = set15;
                                                linkedHashMap4 = linkedHashMap7;
                                                vflyhM6 = vflyhM4;
                                                map10 = map12;
                                                dlg4i12 = dlg4i13;
                                                map11 = map13;
                                                set11 = set16;
                                                set12 = set17;
                                                hZG6iE910 = hZG6iE911;
                                                hashMap2.put(str8, ezDzCv64);
                                                obj19 = ezDzCv64;
                                            } else {
                                                set10 = set15;
                                                linkedHashMap4 = linkedHashMap7;
                                                vflyhM6 = vflyhM4;
                                                map10 = map12;
                                                dlg4i12 = dlg4i13;
                                                map11 = map13;
                                                set11 = set16;
                                                set12 = set17;
                                                hZG6iE910 = hZG6iE911;
                                            }
                                            Iterator it13 = ((List) obj19).iterator();
                                            int DataModel_i21 = 0;
                                            while (true) {
                                                if (!it13.hasNext()) {
                                                    hashMap = hashMap2;
                                                    DataModel_i21 = -1;
                                                    break;
                                                }
                                                hashMap = hashMap2;
                                                if (EffectDef_kpF3wsvz.efpUr(((DYomg81R) it13.next()).whjgU, str9)) {
                                                    break;
                                                }
                                                DataModel_i21++;
                                                hashMap2 = hashMap;
                                            }
                                            if (DataModel_i21 >= 0) {
                                                float f22 = ul9uLJUM7 + 24.0f + (DataModel_i21 * 24);
                                                zoc2E f6rOkeW7 = zoc2e3 != null ? zoc2E.f6rOkeW(zoc2E.f6rOkeW(((zoc2E) Timeline_vOY1MgJ.BeCsUfuE(zoc2E.f6rOkeW(zoc2e3.ul9uLJUM()), zoc2E.f6rOkeW(f22))).ul9uLJUM()).ul9uLJUM()) : zoc2E.f6rOkeW(f22);
                                                if (zoc2e4 != null) {
                                                    zoc2E f6rOkeW8 = zoc2E.f6rOkeW(zoc2e4.ul9uLJUM());
                                                    zoc2E f6rOkeW9 = zoc2E.f6rOkeW(f22 + 24.0f);
                                                    if (f6rOkeW8.compareTo(f6rOkeW9) < 0) {
                                                        f6rOkeW8 = f6rOkeW9;
                                                    }
                                                    f6rOkeW4 = zoc2E.f6rOkeW(zoc2E.f6rOkeW(f6rOkeW8.ul9uLJUM()).ul9uLJUM());
                                                } else {
                                                    f6rOkeW4 = zoc2E.f6rOkeW(f22 + 24.0f);
                                                }
                                                zoc2e4 = f6rOkeW4;
                                                zoc2e3 = f6rOkeW7;
                                            }
                                        }
                                        set17 = set12;
                                        hZG6iE911 = hZG6iE910;
                                        it11 = it12;
                                        hashMap2 = hashMap;
                                        set15 = set10;
                                        de0c1i2 = de0c1i3;
                                        map12 = map10;
                                        dlg4i13 = dlg4i12;
                                        map13 = map11;
                                        set16 = set11;
                                        linkedHashMap7 = linkedHashMap4;
                                        vflyhM4 = vflyhM6;
                                    }
                                    set7 = set15;
                                    de0c1i = de0c1i2;
                                    linkedHashMap3 = linkedHashMap7;
                                    vflyhM5 = vflyhM4;
                                    map8 = map12;
                                    dlg4i11 = dlg4i13;
                                    map9 = map13;
                                    set8 = set16;
                                    set9 = set17;
                                    hZG6iE99 = hZG6iE911;
                                    if (zoc2e3 != null && zoc2e4 != null) {
                                        njgezOm = new NjgezOm(j2, j3, zoc2e3.ul9uLJUM(), zoc2e4.ul9uLJUM());
                                        bcOBOeMNL nxY6Wnl27 = EffectDef_lpDEzQ097.nxY6Wnl(njgezOm, a9wpCYS5);
                                        bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                                        K77fg k77fg = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                                        ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                                        njgezOm2 = njgezOm;
                                        xxxBs8 l844Z3 = K1RHrz.l844Z(ag92vGOx1);
                                        bcoboemnl32 = nxY6Wnl27;
                                        bcoboemnl33 = wZgCypW2;
                                        set13 = set9;
                                        uTZMx f6rOkeW10 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS5, 0);
                                        hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, l844Z3);
                                        OeH2scV0n QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS5);
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(QVd7WzeM2);
                                        }
                                        PoseTrack_B4nhmkOZi pCMOplmOO3 = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, f6rOkeW10, a9wpCYS5, efpUr);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, pCMOplmOO3);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH);
                                        UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                                        whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(UgSSdblux2, 20.0f), XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
                                        Object[] objArr = {list5, Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31)), Long.valueOf(j5)};
                                        boolean ADIKda7 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(JYycKj4) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(JYycKj3);
                                        dLG4I dlg4i14 = dlg4i2;
                                        HFMOOd6dn5 = ADIKda7 | a9wpCYS5.HFMOOd6dn(dlg4i14);
                                        NypfFTf31 = a9wpCYS5.NypfFTf();
                                        if (!HFMOOd6dn5 || NypfFTf31 == obj17) {
                                            NypfFTf31 = new PoseTrack_Dt9EQlL(dlg4i14, list5, JYycKj3, JYycKj4, oeH2scV0n7, i13, bcoboemnl30);
                                            list7 = list5;
                                            Ads_f9 = JYycKj4;
                                            oeH2scV0n8 = oeH2scV0n7;
                                            i14 = i13;
                                            a9wpCYS5.IlzY9q(NypfFTf31);
                                        } else {
                                            Ads_f9 = JYycKj4;
                                            oeH2scV0n8 = oeH2scV0n7;
                                            i14 = i13;
                                            list7 = list5;
                                        }
                                        xxxBs8 ezDzCv65 = PoseTrack_xSvDYbMr.ezDzCv6(whjgU4, objArr, (PointerInputEventHandler) NypfFTf31);
                                        BrWb7v ul9uLJUM8 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                        hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr2 = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ezDzCv65);
                                        OeH2scV0n f6rOkeW11 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS5.WfEYtijf();
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(f6rOkeW11);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda8 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM8, a9wpCYS5, efpUr2);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode2))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, ADIKda8);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH2);
                                        xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                                        BrWb7v ul9uLJUM9 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                        hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr3 = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt5);
                                        OeH2scV0n f6rOkeW12 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS5.WfEYtijf();
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(f6rOkeW12);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda9 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM9, a9wpCYS5, efpUr3);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode3))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, ADIKda9);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH3);
                                        ul9uLJUM3 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(JYycKj3) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                                        NypfFTf32 = a9wpCYS5.NypfFTf();
                                        if (!ul9uLJUM3 || NypfFTf32 == obj17) {
                                            NypfFTf32 = new Z7J1k(YjE2wtb2, Ads_f9, JYycKj3, oeH2scV0n8, i14, bcoboemnl30, 1);
                                            a9wpCYS5.IlzY9q(NypfFTf32);
                                        }
                                        ezDzCv62 = K1RHrz.ezDzCv6(MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf32), 1.0f);
                                        xxxBs8 LyrUgTu2 = K1RHrz.LyrUgTu(ezDzCv62, LyrUgTu);
                                        final OeH2scV0n oeH2scV0n14 = oeH2scV0n2;
                                        boolean HFMOOd6dn20 = a9wpCYS5.HFMOOd6dn(oeH2scV0n14) | a9wpCYS5.ul9uLJUM(JYycKj3);
                                        final OeH2scV0n oeH2scV0n15 = oeH2scV0n3;
                                        boolean HFMOOd6dn21 = HFMOOd6dn20 | a9wpCYS5.HFMOOd6dn(oeH2scV0n15);
                                        final OeH2scV0n oeH2scV0n16 = oeH2scV0n4;
                                        HFMOOd6dn6 = HFMOOd6dn21 | a9wpCYS5.HFMOOd6dn(oeH2scV0n16) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i) | a9wpCYS5.ADIKda(map7);
                                        NypfFTf33 = a9wpCYS5.NypfFTf();
                                        if (!HFMOOd6dn6 || NypfFTf33 == obj17) {
                                            final List list9 = list7;
                                            final int i22 = i14;
                                            final int i23 = i12;
                                            final List list10 = list6;
                                            NypfFTf33 = new dLG4I() { // from class: lGdo9
                                                /* JADX WARN: Removed duplicated region for block: B:60:0x035d A[LOOP:1: B:40:0x0217->B:60:0x035d, LOOP_END] */
                                                /* JADX WARN: Removed duplicated region for block: B:61:0x0374 A[EDGE_INSN: B:61:0x0374->B:62:0x0374 BREAK  A[LOOP:1: B:40:0x0217->B:60:0x035d], SYNTHETIC] */
                                                @Override // defpackage.dLG4I
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final Object invoke(Object obj20) {
                                                    boolean z9;
                                                    float f23;
                                                    float f24;
                                                    float f25;
                                                    float f26;
                                                    float f27;
                                                    float f28;
                                                    float f29;
                                                    long j6;
                                                    float f30;
                                                    xG1gGP xg1ggp;
                                                    List list11;
                                                    float f31;
                                                    int i24;
                                                    int i25;
                                                    lGdo9 lgdo9 = this;
                                                    GH189hEdB gH189hEdB = (GH189hEdB) obj20;
                                                    gH189hEdB.getClass();
                                                    long j7 = 4294967295L;
                                                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                                    List<wGMl1V> list12 = (List) OeH2scV0n.this.f6rOkeW();
                                                    boolean isEmpty = list12.isEmpty();
                                                    float f32 = JYycKj3;
                                                    float f33 = 3.0f;
                                                    float f34 = 1000.0f;
                                                    float f35 = TimelineKeyframeEngine.ezDzCv6;
                                                    if (!isEmpty) {
                                                        float JYycKj5 = gH189hEdB.JYycKj(3.0f);
                                                        for (wGMl1V wgml1v : list12) {
                                                            float f36 = (wgml1v.ADIKda / f34) * f32;
                                                            float f37 = (wgml1v.AAWjF6fH / f34) * f32;
                                                            long resolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                                            long floatToRawIntBits = (Float.floatToRawIntBits(f35) & j7) | (Float.floatToRawIntBits(f36) << 32);
                                                            float f38 = f37 - f36;
                                                            if (f38 < 1.0f) {
                                                                f38 = 1.0f;
                                                            }
                                                            GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor, floatToRawIntBits, (Float.floatToRawIntBits(f38) << 32) | (Float.floatToRawIntBits(JYycKj5) & j7), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                            f33 = 3.0f;
                                                            f34 = 1000.0f;
                                                            f35 = 0.0f;
                                                            j7 = j7;
                                                        }
                                                    }
                                                    float f39 = f35;
                                                    long j8 = j7;
                                                    float f40 = f33;
                                                    float f41 = f34;
                                                    wGMl1V wgml1v2 = (wGMl1V) oeH2scV0n15.f6rOkeW();
                                                    if (wgml1v2 != null) {
                                                        long j9 = wgml1v2.AAWjF6fH;
                                                        float f42 = (wgml1v2.ADIKda / f41) * f32;
                                                        float f43 = (j9 / f41) * f32;
                                                        float f44 = f43 - f42;
                                                        if (f44 < 1.0f) {
                                                            f44 = 1.0f;
                                                        }
                                                        long resolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                                        f24 = f41;
                                                        f25 = intBitsToFloat;
                                                        z9 = 1065353216;
                                                        f23 = f40;
                                                        gH189hEdB = gH189hEdB;
                                                        f26 = 2.0f;
                                                        GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(resolveSliderAccentComposeColor2, 0.18f), (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f25) & j8) | (Float.floatToRawIntBits(f44) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                        float JYycKj6 = gH189hEdB.JYycKj(2.0f);
                                                        GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f25) & j8) | (Float.floatToRawIntBits(JYycKj6) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                        Long l = (Long) oeH2scV0n16.f6rOkeW();
                                                        Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                                        if (l2 != null) {
                                                            float max2 = Math.max(f42, (l2.longValue() / f24) * f32);
                                                            long ezDzCv66 = FLGa5.ezDzCv6(XcKdE5p6S.JDp16, 0.22f);
                                                            long floatToRawIntBits2 = (Float.floatToRawIntBits(max2) << 32) | (Float.floatToRawIntBits(f39) & j8);
                                                            float f45 = f43 - max2;
                                                            if (f45 < 1.0f) {
                                                                f45 = 1.0f;
                                                            }
                                                            GH189hEdB.IexGxNR(gH189hEdB, ezDzCv66, floatToRawIntBits2, (Float.floatToRawIntBits(f45) << 32) | (Float.floatToRawIntBits(f25) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                        }
                                                        GH189hEdB.IexGxNR(gH189hEdB, l2 != null ? XcKdE5p6S.JDp16 : resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f43 - JYycKj6) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(JYycKj6) << 32) | (Float.floatToRawIntBits(f25) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                    } else {
                                                        z9 = 1065353216;
                                                        f23 = f40;
                                                        f24 = f41;
                                                        f25 = intBitsToFloat;
                                                        f26 = 2.0f;
                                                    }
                                                    float f46 = f32;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rGxYDgGQl, (Float.floatToRawIntBits(f39) << 32) | (Float.floatToRawIntBits(f25) & j8), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(f25) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                    int i26 = i22;
                                                    int i27 = 1;
                                                    float f47 = f46 / (i26 < 1 ? 1 : i26);
                                                    int i28 = 0;
                                                    boolean z10 = f47 >= f23;
                                                    int i29 = i23;
                                                    if (i29 < 1 || i29 < 0) {
                                                        f27 = f46;
                                                        f28 = f26;
                                                        f29 = 4.0f;
                                                    } else {
                                                        while (true) {
                                                            float f48 = i28 * f46;
                                                            int i30 = i27;
                                                            int i31 = i28;
                                                            int i32 = i26;
                                                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f25) & j8), (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f25 - gH189hEdB.JYycKj(6.0f)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB, (QM13DLl5f) list10.get(i31), 0L, (Float.floatToRawIntBits(f48 - (((int) (r2.ezDzCv6 >> 32)) / 2)) << 32) | (Float.floatToRawIntBits(gH189hEdB.JYycKj(f26)) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                                            int i33 = i29;
                                                            if (i31 < i33) {
                                                                if (!z10) {
                                                                    f27 = f46;
                                                                    f28 = f26;
                                                                    f29 = 4.0f;
                                                                    i24 = i33;
                                                                    float f49 = f27 / 4.0f;
                                                                    int i34 = i30;
                                                                    while (i34 < 4) {
                                                                        float f50 = (i34 * f49) + f48;
                                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rj2oTU, (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f25) & j8), (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f25 - gH189hEdB.JYycKj(f23)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                                        i34++;
                                                                        f23 = 3.0f;
                                                                    }
                                                                    if (i31 != i24) {
                                                                        break;
                                                                    }
                                                                    i28 = i31 + 1;
                                                                    i29 = i24;
                                                                    i27 = i30;
                                                                    f46 = f27;
                                                                    i26 = i32;
                                                                    f23 = 3.0f;
                                                                    f26 = f28;
                                                                } else {
                                                                    int i35 = i30;
                                                                    while (true) {
                                                                        i25 = i32;
                                                                        if (i35 >= i25) {
                                                                            break;
                                                                        }
                                                                        float f51 = (i35 * f47) + f48;
                                                                        int i36 = i33;
                                                                        int i37 = i35;
                                                                        i32 = i25;
                                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f25) & j8), (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f25 - (i35 % (i25 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f))) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                                        i35 = i37 + 1;
                                                                        i33 = i36;
                                                                        f46 = f46;
                                                                        f26 = f26;
                                                                    }
                                                                    i32 = i25;
                                                                }
                                                            }
                                                            f27 = f46;
                                                            f28 = f26;
                                                            f29 = 4.0f;
                                                            i24 = i33;
                                                            if (i31 != i24) {
                                                            }
                                                        }
                                                    }
                                                    List list13 = list9;
                                                    if (!list13.isEmpty()) {
                                                        List<xG1gGP> pKfbhz1 = BVWVeKmIb.pKfbhz1(list13, new hmdnWs(3));
                                                        long j10 = XcKdE5p6S.lfEweIeJ;
                                                        float JYycKj7 = gH189hEdB.JYycKj(f29);
                                                        float JYycKj8 = gH189hEdB.JYycKj(3.0f);
                                                        float JYycKj9 = (gH189hEdB.JYycKj(12.0f) / f28) - gH189hEdB.JYycKj(1.0f);
                                                        xG1gGP xg1ggp2 = (xG1gGP) de0c1i.getValue();
                                                        for (xG1gGP xg1ggp3 : pKfbhz1) {
                                                            if (!EffectDef_kpF3wsvz.efpUr(xg1ggp3, xg1ggp2)) {
                                                                QM13DLl5f qM13DLl5f = (QM13DLl5f) map7.get(xg1ggp3.whjgU);
                                                                if (qM13DLl5f != null) {
                                                                    long j11 = qM13DLl5f.ezDzCv6;
                                                                    float f52 = f27;
                                                                    float ezDzCv67 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f24, f52, JYycKj9);
                                                                    float f53 = (int) (j11 >> 32);
                                                                    float JYycKj10 = JYycKj7 - gH189hEdB.JYycKj(f28);
                                                                    float JYycKj11 = gH189hEdB.JYycKj(f29) + ((int) (j11 & j8));
                                                                    list11 = list13;
                                                                    float JYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                                    long floatToRawIntBits3 = (Float.floatToRawIntBits(JYycKj12) << 32) | (Float.floatToRawIntBits(JYycKj12) & j8);
                                                                    f31 = f52;
                                                                    xg1ggp = xg1ggp2;
                                                                    f30 = JYycKj9;
                                                                    gH189hEdB = gH189hEdB;
                                                                    GH189hEdB.u7AVZt5(gH189hEdB, j10, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(JYycKj11) & j8) | (Float.floatToRawIntBits((JYycKj8 * 2.0f) + f53) << 32), floatToRawIntBits3, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                                    j6 = j10;
                                                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.QVd7WzeM, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj11) & j8), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(ezDzCv67 + JYycKj8) << 32) | (Float.floatToRawIntBits(JYycKj7) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                                                    JYycKj9 = f30;
                                                                    xg1ggp2 = xg1ggp;
                                                                    list13 = list11;
                                                                    f27 = f31;
                                                                    j10 = j6;
                                                                    f28 = 2.0f;
                                                                    f29 = 4.0f;
                                                                    f24 = 1000.0f;
                                                                    lgdo9 = this;
                                                                }
                                                            }
                                                            j6 = j10;
                                                            f30 = JYycKj9;
                                                            xg1ggp = xg1ggp2;
                                                            list11 = list13;
                                                            f31 = f27;
                                                            JYycKj9 = f30;
                                                            xg1ggp2 = xg1ggp;
                                                            list13 = list11;
                                                            f27 = f31;
                                                            j10 = j6;
                                                            f28 = 2.0f;
                                                            f29 = 4.0f;
                                                            f24 = 1000.0f;
                                                            lgdo9 = this;
                                                        }
                                                    }
                                                    List list14 = list13;
                                                    float f54 = f27;
                                                    if (!list14.isEmpty()) {
                                                        long j12 = XcKdE5p6S.lfEweIeJ;
                                                        Iterator it14 = list14.iterator();
                                                        while (it14.hasNext()) {
                                                            float f55 = (((xG1gGP) it14.next()).f6rOkeW / 1000.0f) * f54;
                                                            float JYycKj13 = gH189hEdB.JYycKj(1.5f);
                                                            GH189hEdB gH189hEdB2 = gH189hEdB;
                                                            long j13 = j12;
                                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, j13, (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f25) & j8), JYycKj13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                            j12 = j13;
                                                            float JYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                                            float JYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                                            OEaAD f6rOkeW13 = Z4fwu.f6rOkeW();
                                                            float f56 = JYycKj14 / 2.0f;
                                                            f6rOkeW13.AAWjF6fH(f55 - f56, f39);
                                                            f6rOkeW13.ADIKda(f56 + f55, f39);
                                                            f6rOkeW13.ADIKda(f55, JYycKj15);
                                                            f6rOkeW13.UgSSdblux();
                                                            GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW13, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                            gH189hEdB = gH189hEdB2;
                                                        }
                                                    }
                                                    return RHta768t.f6rOkeW;
                                                }
                                            };
                                            f10 = JYycKj3;
                                            a9wpCYS5.IlzY9q(NypfFTf33);
                                        } else {
                                            f10 = JYycKj3;
                                        }
                                        EffectDef_wUzRf.f6rOkeW(LyrUgTu2, (dLG4I) NypfFTf33, a9wpCYS5, 0);
                                        a9wpCYS5.rGxYDgGQl();
                                        a9wpCYS5.rGxYDgGQl();
                                        UgSSdblux3 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                                        NypfFTf34 = a9wpCYS5.NypfFTf();
                                        if (NypfFTf34 != obj17) {
                                            i15 = 4;
                                            NypfFTf34 = new fOPxr3O(rdgezzxe2, 4);
                                            a9wpCYS5.IlzY9q(NypfFTf34);
                                        } else {
                                            i15 = 4;
                                        }
                                        KeyflawUiKit.setTimelineViewportHeightPx(rdgezzxe2.HFMOOd6dn());
                                        i54hsDt i54hsdt5 = i54hsdt2;
                                        xxxBs8 K9OlLG = PoseTrack_fr1.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.ui.layout.MediaCodec_X5PRUel.l844Z(UgSSdblux3, (dLG4I) NypfFTf34)), i54hsdt5);
                                        NypfFTf35 = a9wpCYS5.NypfFTf();
                                        if (NypfFTf35 != obj17) {
                                            j7erpf12 = j7erpf21;
                                            NypfFTf35 = new RqU3d4l(j7erpf12, i15);
                                            a9wpCYS5.IlzY9q(NypfFTf35);
                                        } else {
                                            j7erpf12 = j7erpf21;
                                        }
                                        xxxBs8 AAWjF6fH = MediaCodec_X5PRUel.AAWjF6fH(K9OlLG, (dLG4I) NypfFTf35);
                                        HFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(nxY6Wnl26) | a9wpCYS5.ADIKda(umloksz2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                                        NypfFTf36 = a9wpCYS5.NypfFTf();
                                        oeH2scV0n9 = oeH2scV0n8;
                                        bcoboemnl34 = bcoboemnl12;
                                        if (!HFMOOd6dn7 || NypfFTf36 == obj17) {
                                            bcoboemnl35 = bcoboemnl34;
                                            NypfFTf36 = new PoseTrack_OXLWpvpDx(bcoboemnl62, nxY6Wnl26, bcoboemnl31, bcoboemnl35, umloksz2, oeH2scV0n9, bcoboemnl30);
                                            bcoboemnl36 = bcoboemnl62;
                                            umloksz3 = umloksz2;
                                            oeH2scV0n10 = oeH2scV0n9;
                                            a9wpCYS5.IlzY9q(NypfFTf36);
                                        } else {
                                            bcoboemnl35 = bcoboemnl34;
                                            bcoboemnl36 = bcoboemnl62;
                                            umloksz3 = umloksz2;
                                            oeH2scV0n10 = oeH2scV0n9;
                                        }
                                        j7erpf13 = j7erpf12;
                                        rHta768t = rHta768t2;
                                        xxxBs8 f6rOkeW13 = PoseTrack_xSvDYbMr.f6rOkeW(AAWjF6fH, rHta768t, (PointerInputEventHandler) NypfFTf36);
                                        bcOBOeMNL bcoboemnl64 = nxY6Wnl16;
                                        HFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl64);
                                        i54hsdt3 = i54hsdt5;
                                        NypfFTf37 = a9wpCYS5.NypfFTf();
                                        if (!HFMOOd6dn8 || NypfFTf37 == obj17) {
                                            f11 = LyrUgTu;
                                            NypfFTf37 = new PoseTrack_qV9PEI7(bcoboemnl64, 1);
                                            a9wpCYS5.IlzY9q(NypfFTf37);
                                        } else {
                                            f11 = LyrUgTu;
                                        }
                                        xxxBs8 f6rOkeW14 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW13, rHta768t, (PointerInputEventHandler) NypfFTf37);
                                        Long valueOf10 = Long.valueOf(j5);
                                        Float valueOf11 = Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31));
                                        i16 = i14;
                                        oeH2scV0n11 = oeH2scV0n10;
                                        boolean HFMOOd6dn22 = a9wpCYS5.HFMOOd6dn(oeH2scV0n10) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ADIKda(umloksz3) | a9wpCYS5.UgSSdblux(j5);
                                        bcoboemnl37 = bcoboemnl64;
                                        dLG4I dlg4i15 = dlg4i;
                                        HFMOOd6dn9 = HFMOOd6dn22 | a9wpCYS5.HFMOOd6dn(dlg4i15);
                                        NypfFTf38 = a9wpCYS5.NypfFTf();
                                        if (!HFMOOd6dn9 || NypfFTf38 == obj17) {
                                            j4 = j5;
                                            NypfFTf38 = new PoseTrack_y7uCuVbb(bcoboemnl36, oeH2scV0n11, i16, bcoboemnl30, bcoboemnl63, f10, j4, umloksz3, dlg4i15);
                                            oeH2scV0n12 = oeH2scV0n11;
                                            i17 = i16;
                                            a9wpCYS5.IlzY9q(NypfFTf38);
                                        } else {
                                            j4 = j5;
                                            oeH2scV0n12 = oeH2scV0n11;
                                            i17 = i16;
                                        }
                                        xxxBs8 whjgU7 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW14, valueOf10, valueOf11, (PointerInputEventHandler) NypfFTf38);
                                        BrWb7v ul9uLJUM10 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                        hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr4 = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, whjgU7);
                                        OeH2scV0n f6rOkeW15 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS5.WfEYtijf();
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(f6rOkeW15);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda10 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM10, a9wpCYS5, efpUr4);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode4))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, ADIKda10);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH4);
                                        xxxBs8 u7AVZt52 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                                        BrWb7v ul9uLJUM11 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                        hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr5 = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt52);
                                        OeH2scV0n f6rOkeW16 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS5.WfEYtijf();
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(f6rOkeW16);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda11 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM11, a9wpCYS5, efpUr5);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode5))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS5, hashCode5, ADIKda11);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH5);
                                        ul9uLJUM4 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n12) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                                        NypfFTf39 = a9wpCYS5.NypfFTf();
                                        if (!ul9uLJUM4 || NypfFTf39 == obj17) {
                                            f12 = Ads_f9;
                                            f13 = f10;
                                            f14 = YjE2wtb2;
                                            NypfFTf39 = new Z7J1k(f14, f12, f13, oeH2scV0n12, i17, bcoboemnl30, 2);
                                            a9wpCYS5.IlzY9q(NypfFTf39);
                                        } else {
                                            f12 = Ads_f9;
                                            f13 = f10;
                                            f14 = YjE2wtb2;
                                        }
                                        xxxBs8 AAWjF6fH2 = MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf39);
                                        float f23 = f11;
                                        boolean ul9uLJUM12 = a9wpCYS5.ul9uLJUM(f23);
                                        f15 = ul9uLJUM;
                                        ul9uLJUM5 = ul9uLJUM12 | a9wpCYS5.ul9uLJUM(f15);
                                        NypfFTf40 = a9wpCYS5.NypfFTf();
                                        if (!ul9uLJUM5 || NypfFTf40 == obj17) {
                                            NypfFTf40 = new PoseTrack_XwVwXF(f23, f15);
                                            a9wpCYS5.IlzY9q(NypfFTf40);
                                        }
                                        BrWb7v brWb7v = (BrWb7v) NypfFTf40;
                                        hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                        SLvc5Mh efpUr6 = a9wpCYS5.efpUr();
                                        xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, AAWjF6fH2);
                                        OeH2scV0n f6rOkeW17 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS5.WfEYtijf();
                                        if (a9wpCYS5.JDp16()) {
                                            a9wpCYS5.tbvUv();
                                        } else {
                                            a9wpCYS5.ETXmI(f6rOkeW17);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda12 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v, a9wpCYS5, efpUr6);
                                        if (!a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode6))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS5, hashCode6, ADIKda12);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH6);
                                        a9wpCYS5.rinpGNjq6(91875092);
                                        arrayList10 = arrayList2;
                                        size6 = arrayList10.size();
                                        djrprtrj = djrprtrj2;
                                        i18 = 0;
                                        a9wpCYS2 = a9wpCYS5;
                                        while (true) {
                                            list8 = list2;
                                            f16 = f15;
                                            bcoboemnl38 = bcoboemnl10;
                                            oeH2scV0n13 = oeH2scV0n12;
                                            bcoboemnl39 = nxY6Wnl22;
                                            bcoboemnl40 = nxY6Wnl15;
                                            bcoboemnl41 = nxY6Wnl11;
                                            bcoboemnl42 = nxY6Wnl8;
                                            bcoboemnl43 = nxY6Wnl19;
                                            if (i18 < size6) {
                                                break;
                                            }
                                            int i24 = i18 + 1;
                                            MnRVUi mnRVUi5 = (MnRVUi) arrayList10.get(i18);
                                            int i25 = size6;
                                            a9wpCYS2.QsFrG(53368520, mnRVUi5.l844Z());
                                            float f24 = f14;
                                            ArrayList arrayList13 = arrayList10;
                                            Object obj20 = obj17;
                                            Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
                                            bcOBOeMNL bcoboemnl65 = bcoboemnl28;
                                            List[] listArr14 = listArr11;
                                            float f25 = f6;
                                            Set set18 = set8;
                                            int i26 = i17;
                                            bcOBOeMNL bcoboemnl66 = bcoboemnl29;
                                            bcOBOeMNL bcoboemnl67 = bcoboemnl55;
                                            Set set19 = set7;
                                            bcOBOeMNL bcoboemnl68 = bcoboemnl37;
                                            bcOBOeMNL bcoboemnl69 = bcoboemnl33;
                                            Set set20 = set13;
                                            float f26 = UI_f7;
                                            VflyhM vflyhM7 = vflyhM5;
                                            dJrprtRJ djrprtrj3 = djrprtrj;
                                            RIs4oPKOG rIs4oPKOG7 = rIs4oPKOG4;
                                            LinkedHashMap linkedHashMap8 = linkedHashMap3;
                                            PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS2;
                                            dLG4I dlg4i16 = dlg4i11;
                                            Map map14 = map9;
                                            String str10 = str6;
                                            DataModel_ku1nCC8J ku1ncc8j4 = ku1ncc8j2;
                                            bcOBOeMNL bcoboemnl70 = bcoboemnl16;
                                            bcOBOeMNL bcoboemnl71 = bcoboemnl31;
                                            bcOBOeMNL bcoboemnl72 = bcoboemnl35;
                                            float f27 = f12;
                                            bcOBOeMNL bcoboemnl73 = bcoboemnl32;
                                            float f28 = f8;
                                            RHta768t rHta768t3 = rHta768t;
                                            Map map15 = map8;
                                            float f29 = f13;
                                            bcOBOeMNL bcoboemnl74 = bcoboemnl21;
                                            long j6 = j4;
                                            TimelineKeyframeEngine.UgSSdblux(str10, list8, set19, bcoboemnl38, linkedHashMap8, bcoboemnl65, rIs4oPKOG7, bcoboemnl66, bcoboemnl39, map15, dlg4i16, map14, set18, set20, hZG6iE99, bcoboemnl70, bcoboemnl74, map3, str2, bcoboemnl40, bcoboemnl41, bcoboemnl42, bcoboemnl67, f29, nxY6Wnl3, dlg4i4, nxY6Wnl2, i26, nxY6Wnl4, f25, bcoboemnl71, map, set2, nxY6Wnl9, nxY6Wnl10, nxY6Wnl12, j6, nxY6Wnl6, nxY6Wnl5, bcoboemnl69, bcoboemnl72, f27, oeH2scV0n13, f28, bcoboemnl30, set3, set4, bcoboemnl68, dlg4i5, bcoboemnl73, bcoboemnl43, vflyhM7, ku1ncc8j4, f26, f24, i2, hZG6iE97, hZG6iE98, dlg4i8, dlg4i9, dlg4i6, hZG6iE95, hZG6iE96, nxY6Wnl13, mnRVUi5, a9wpCYS6);
                                            set7 = set19;
                                            bcoboemnl29 = bcoboemnl66;
                                            dlg4i11 = dlg4i16;
                                            set8 = set18;
                                            f13 = f29;
                                            i17 = i26;
                                            j4 = j6;
                                            bcoboemnl37 = bcoboemnl68;
                                            bcoboemnl32 = bcoboemnl73;
                                            ku1ncc8j2 = ku1ncc8j4;
                                            UI_f7 = f26;
                                            f14 = f24;
                                            PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS6;
                                            linkedHashMap3 = linkedHashMap8;
                                            bcoboemnl28 = bcoboemnl65;
                                            f12 = f27;
                                            bcoboemnl35 = bcoboemnl72;
                                            bcoboemnl31 = bcoboemnl71;
                                            a9wpCYS7.rj2oTU();
                                            str6 = str10;
                                            map9 = map14;
                                            bcoboemnl16 = bcoboemnl70;
                                            rIs4oPKOG4 = rIs4oPKOG7;
                                            bcoboemnl21 = bcoboemnl74;
                                            bcoboemnl55 = bcoboemnl67;
                                            f6 = f25;
                                            f8 = f28;
                                            map8 = map15;
                                            oeH2scV0n12 = oeH2scV0n13;
                                            i54hsdt3 = i54hsdt3;
                                            j7erpf13 = j7erpf13;
                                            i18 = i24;
                                            size6 = i25;
                                            djrprtrj = djrprtrj3;
                                            f15 = f16;
                                            rHta768t = rHta768t3;
                                            de0c1i = de0c1i;
                                            listArr11 = listArr14;
                                            obj17 = obj20;
                                            ag92vGOx1 = ag92vGOx13;
                                            vflyhM5 = vflyhM7;
                                            hZG6iE99 = hZG6iE99;
                                            bcoboemnl33 = bcoboemnl69;
                                            set13 = set20;
                                            arrayList10 = arrayList13;
                                            a9wpCYS2 = a9wpCYS7;
                                        }
                                        ArrayList arrayList14 = arrayList10;
                                        dJrprtRJ djrprtrj4 = djrprtrj;
                                        Object obj21 = obj17;
                                        bcOBOeMNL bcoboemnl75 = bcoboemnl39;
                                        RHta768t rHta768t4 = rHta768t;
                                        Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                                        bcOBOeMNL bcoboemnl76 = bcoboemnl41;
                                        HZG6iE9 hZG6iE912 = hZG6iE99;
                                        List list11 = list8;
                                        List[] listArr15 = listArr11;
                                        bcOBOeMNL bcoboemnl77 = bcoboemnl16;
                                        float f30 = f6;
                                        bcOBOeMNL bcoboemnl78 = bcoboemnl55;
                                        i54hsDt i54hsdt6 = i54hsdt3;
                                        final de0C1i de0c1i4 = de0c1i;
                                        RIs4oPKOG rIs4oPKOG8 = rIs4oPKOG4;
                                        Map map16 = map8;
                                        Set set21 = set13;
                                        bcOBOeMNL bcoboemnl79 = bcoboemnl38;
                                        DataModel_j7erPF j7erpf22 = j7erpf13;
                                        a9wpCYS2.O6GpiiET();
                                        if (njgezOm2 != null) {
                                            a9wpCYS2.rinpGNjq6(-1446591319);
                                        } else {
                                            a9wpCYS2.rinpGNjq6(-1446591318);
                                            int i27 = i17;
                                            TimelineKeyframeEngine.l844Z(f13, f30, i27, bcoboemnl78, j4, nxY6Wnl14, bcoboemnl31, ku1ncc8j2, njgezOm2, a9wpCYS2);
                                            i17 = i27;
                                        }
                                        a9wpCYS2.O6GpiiET();
                                        a9wpCYS2.rGxYDgGQl();
                                        a9wpCYS2.rGxYDgGQl();
                                        float f31 = 54.0f;
                                        float f32 = f16;
                                        xxxBs8 pCMOplmOO4 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx14, PickWhipManager.getTimelineLeftGutterWidthDp()), f32);
                                        int i28 = FLGa5.LyrUgTu;
                                        whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO4, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                                        BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
                                        dJrprtRJ djrprtrj5 = djrprtrj4;
                                        xxxBs8 xxxbs82 = PickWhipManager.setupTimelineGutter(bJ6if9D7.f6rOkeW(whjgU5, djrprtrj5), i54hsdt6, arrayList14, a9wpCYS2);
                                        BrWb7v ul9uLJUM13 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                                        hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                        SLvc5Mh efpUr7 = a9wpCYS2.efpUr();
                                        xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs82);
                                        OeH2scV0n QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                                        if (a9wpCYS2.JDp16()) {
                                            a9wpCYS2.tbvUv();
                                        } else {
                                            a9wpCYS2.ETXmI(QVd7WzeM3);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda13 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM13, a9wpCYS2, efpUr7);
                                        if (!a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode7))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, ADIKda13);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH7);
                                        xxxBs8 l844Z4 = K1RHrz.l844Z(ag92vGOx14);
                                        BrWb7v ul9uLJUM14 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                                        hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                        SLvc5Mh efpUr8 = a9wpCYS2.efpUr();
                                        xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z4);
                                        OeH2scV0n f6rOkeW18 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS2.WfEYtijf();
                                        if (a9wpCYS2.JDp16()) {
                                            a9wpCYS2.tbvUv();
                                        } else {
                                            a9wpCYS2.ETXmI(f6rOkeW18);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda14 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM14, a9wpCYS2, efpUr8);
                                        if (!a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode8))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, ADIKda14);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH8);
                                        a9wpCYS2.rinpGNjq6(-134061114);
                                        size7 = arrayList14.size();
                                        i19 = 0;
                                        a9wpCYS3 = a9wpCYS2;
                                        while (i19 < size7) {
                                            int i29 = i19 + 1;
                                            MnRVUi mnRVUi6 = (MnRVUi) arrayList14.get(i19);
                                            a9wpCYS3.QsFrG(38688394, mnRVUi6.l844Z());
                                            jAL4kp1Rj jal4kp1rj2 = jal4kp1rj;
                                            bcOBOeMNL bcoboemnl80 = nxY6Wnl17;
                                            DataModel_j7erPF j7erpf23 = j7erpf3;
                                            float f33 = f31;
                                            float f34 = f32;
                                            BJ6if9D7 bJ6if9D72 = bJ6if9D7;
                                            dJrprtRJ djrprtrj6 = djrprtrj5;
                                            RIs4oPKOG rIs4oPKOG9 = rIs4oPKOG8;
                                            List list12 = list11;
                                            bcOBOeMNL bcoboemnl81 = bcoboemnl75;
                                            bcOBOeMNL bcoboemnl82 = bcoboemnl76;
                                            bcOBOeMNL bcoboemnl83 = bcoboemnl78;
                                            bcOBOeMNL bcoboemnl84 = bcoboemnl28;
                                            bcOBOeMNL bcoboemnl85 = bcoboemnl29;
                                            Set set22 = set7;
                                            bcOBOeMNL bcoboemnl86 = bcoboemnl21;
                                            boolean[] zArr5 = zArr3;
                                            String[] strArr5 = strArr3;
                                            List[] listArr16 = listArr10;
                                            bcOBOeMNL bcoboemnl87 = bcoboemnl27;
                                            i54hsDt i54hsdt7 = i54hsdt6;
                                            PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS3;
                                            TimelineKeyframeEngine.ADIKda(set22, linkedHashMap3, bcoboemnl84, rIs4oPKOG9, bcoboemnl85, bcoboemnl81, map16, dlg4i11, map9, set8, set21, hZG6iE912, bcoboemnl77, bcoboemnl86, jal4kp1rj2, list12, bcoboemnl79, bcoboemnl40, bcoboemnl82, k77fg, bcoboemnl80, bcoboemnl42, listArr16, zArr5, strArr5, bcoboemnl43, i54hsdt7, bcoboemnl87, bcoboemnl26, j7erpf22, j7erpf10, j7erpf23, mnRVUi6, a9wpCYS8);
                                            bcoboemnl76 = bcoboemnl82;
                                            PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS8;
                                            a9wpCYS9.rj2oTU();
                                            set7 = set22;
                                            i54hsdt6 = i54hsdt7;
                                            zArr3 = zArr5;
                                            list11 = list12;
                                            bcoboemnl21 = bcoboemnl86;
                                            strArr3 = strArr5;
                                            listArr10 = listArr16;
                                            bcoboemnl27 = bcoboemnl87;
                                            size7 = size7;
                                            bcoboemnl78 = bcoboemnl83;
                                            i17 = i17;
                                            oeH2scV0n13 = oeH2scV0n13;
                                            f31 = f33;
                                            bcoboemnl28 = bcoboemnl84;
                                            bcoboemnl79 = bcoboemnl79;
                                            bcoboemnl29 = bcoboemnl85;
                                            bcoboemnl75 = bcoboemnl81;
                                            rIs4oPKOG8 = rIs4oPKOG9;
                                            bcoboemnl77 = bcoboemnl77;
                                            i19 = i29;
                                            djrprtrj5 = djrprtrj6;
                                            f32 = f34;
                                            bJ6if9D7 = bJ6if9D72;
                                            wzpfXCJ2 = this;
                                            a9wpCYS3 = a9wpCYS9;
                                        }
                                        float f35 = f31;
                                        float f36 = f32;
                                        BJ6if9D7 bJ6if9D73 = bJ6if9D7;
                                        dJrprtRJ djrprtrj7 = djrprtrj5;
                                        final int i30 = i17;
                                        bcOBOeMNL bcoboemnl88 = bcoboemnl77;
                                        RIs4oPKOG rIs4oPKOG10 = rIs4oPKOG8;
                                        bcOBOeMNL bcoboemnl89 = bcoboemnl75;
                                        bcOBOeMNL bcoboemnl90 = bcoboemnl78;
                                        bcOBOeMNL bcoboemnl91 = bcoboemnl28;
                                        bcOBOeMNL bcoboemnl92 = bcoboemnl29;
                                        Set set23 = set7;
                                        bcOBOeMNL bcoboemnl93 = bcoboemnl21;
                                        final float f37 = f13;
                                        final OeH2scV0n oeH2scV0n17 = oeH2scV0n13;
                                        LinkedHashMap linkedHashMap9 = linkedHashMap3;
                                        i54hsDt i54hsdt8 = i54hsdt6;
                                        a9wpCYS3.O6GpiiET();
                                        a9wpCYS3.rGxYDgGQl();
                                        a9wpCYS3.rGxYDgGQl();
                                        xxxBs8 pCMOplmOO5 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx14, f35), f36);
                                        int i31 = FLGa5.LyrUgTu;
                                        whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO5, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                                        xxxBs8 f6rOkeW19 = bJ6if9D73.f6rOkeW(whjgU6, DepthMeshTextureRenderer.yzolvGg);
                                        BrWb7v ul9uLJUM15 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                                        hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                                        SLvc5Mh efpUr9 = a9wpCYS3.efpUr();
                                        xxxBs8 hnbcH9 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW19);
                                        OeH2scV0n QVd7WzeM4 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS3);
                                        if (a9wpCYS3.JDp16()) {
                                            a9wpCYS3.tbvUv();
                                        } else {
                                            a9wpCYS3.ETXmI(QVd7WzeM4);
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda15 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM15, a9wpCYS3, efpUr9);
                                        if (!a9wpCYS3.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode9))) {
                                            v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS3, hashCode9, ADIKda15);
                                        }
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH9);
                                        UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
                                        xxxBs8 pCMOplmOO6 = K1RHrz.pCMOplmOO(UgSSdblux4, f36);
                                        bcOBOeMNL bcoboemnl94 = bcoboemnl25;
                                        HFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG10) | a9wpCYS3.HFMOOd6dn(bcoboemnl91) | a9wpCYS3.HFMOOd6dn(bcoboemnl92) | a9wpCYS3.ADIKda(listArr15) | a9wpCYS3.HFMOOd6dn(i54hsdt8) | a9wpCYS3.HFMOOd6dn(bcoboemnl90) | a9wpCYS3.HFMOOd6dn(bcoboemnl94);
                                        Object NypfFTf51 = a9wpCYS3.NypfFTf();
                                        if (HFMOOd6dn10) {
                                            obj15 = obj21;
                                            if (NypfFTf51 != obj15) {
                                                ag92vGOx12 = ag92vGOx14;
                                                set14 = set23;
                                                bcoboemnl44 = bcoboemnl91;
                                                bcoboemnl45 = bcoboemnl92;
                                                rIs4oPKOG5 = rIs4oPKOG10;
                                                bcoboemnl46 = bcoboemnl88;
                                                wzpfXCJ = this;
                                                xxxBs8 f6rOkeW20 = PoseTrack_xSvDYbMr.f6rOkeW(pCMOplmOO6, rIs4oPKOG5, (PointerInputEventHandler) NypfFTf51);
                                                BrWb7v ul9uLJUM16 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                                                hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                                                SLvc5Mh efpUr10 = a9wpCYS3.efpUr();
                                                xxxBs8 hnbcH10 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW20);
                                                OeH2scV0n f6rOkeW21 = aeKBw8qF.f6rOkeW();
                                                a9wpCYS3.WfEYtijf();
                                                if (a9wpCYS3.JDp16()) {
                                                    a9wpCYS3.ETXmI(f6rOkeW21);
                                                } else {
                                                    a9wpCYS3.tbvUv();
                                                }
                                                PoseTrack_B4nhmkOZi ADIKda16 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM16, a9wpCYS3, efpUr10);
                                                if (!a9wpCYS3.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode10))) {
                                                    v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS3, hashCode10, ADIKda16);
                                                }
                                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH10);
                                                a9wpCYS3.rinpGNjq6(-1954085153);
                                                size8 = arrayList14.size();
                                                i20 = 0;
                                                a9wpCYS4 = a9wpCYS3;
                                                while (i20 < size8) {
                                                    MnRVUi mnRVUi7 = (MnRVUi) arrayList14.get(i20);
                                                    a9wpCYS4.QsFrG(-1781335645, mnRVUi7.l844Z());
                                                    PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS4;
                                                    RIs4oPKOG rIs4oPKOG11 = rIs4oPKOG5;
                                                    TimelineKeyframeEngine.HFMOOd6dn(set14, linkedHashMap9, bcoboemnl44, rIs4oPKOG11, bcoboemnl45, bcoboemnl89, map16, dlg4i11, map9, set8, set21, hZG6iE912, bcoboemnl46, bcoboemnl93, mnRVUi7, a9wpCYS10);
                                                    PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS10;
                                                    rIs4oPKOG5 = rIs4oPKOG11;
                                                    a9wpCYS11.rj2oTU();
                                                    obj15 = obj15;
                                                    i20++;
                                                    size8 = size8;
                                                    a9wpCYS4 = a9wpCYS11;
                                                }
                                                obj16 = obj15;
                                                a9wpCYS4.O6GpiiET();
                                                a9wpCYS4.rGxYDgGQl();
                                                a9wpCYS4.rGxYDgGQl();
                                                a9wpCYS4.rGxYDgGQl();
                                                a9wpCYS4.rGxYDgGQl();
                                                xxxBs8 l844Z5 = K1RHrz.l844Z(ag92vGOx12);
                                                NypfFTf41 = a9wpCYS4.NypfFTf();
                                                if (NypfFTf41 == obj16) {
                                                    NypfFTf41 = new efpfma(26);
                                                    a9wpCYS4.IlzY9q(NypfFTf41);
                                                }
                                                xxxBs8 f6rOkeW22 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z5, (dLG4I) NypfFTf41);
                                                boolean HFMOOd6dn23 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i30) | a9wpCYS4.HFMOOd6dn(de0c1i4) | a9wpCYS4.ADIKda(wfzqu2);
                                                final OeH2scV0n oeH2scV0n18 = oeH2scV0n5;
                                                HFMOOd6dn11 = HFMOOd6dn23 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18) | a9wpCYS4.ul9uLJUM(f37);
                                                NypfFTf42 = a9wpCYS4.NypfFTf();
                                                if (!HFMOOd6dn11 || NypfFTf42 == obj16) {
                                                    NypfFTf42 = new dLG4I() { // from class: aihgf
                                                        @Override // defpackage.dLG4I
                                                        public final Object invoke(Object obj22) {
                                                            long j7;
                                                            long j8;
                                                            ytMFren3v ytmfren3v;
                                                            QM13DLl5f qM13DLl5f;
                                                            GH189hEdB gH189hEdB = (GH189hEdB) obj22;
                                                            gH189hEdB.getClass();
                                                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                                            OeH2scV0n oeH2scV0n19 = OeH2scV0n.this;
                                                            long longValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                                            xG1gGP xg1ggp = (xG1gGP) de0c1i4.getValue();
                                                            int i32 = i30;
                                                            Analytics_xm rDKpR1 = TimelineKeyframeEngine.rDKpR1(i32, longValue4);
                                                            String str11 = (String) rDKpR1.AAWjF6fH;
                                                            Set set24 = (Set) rDKpR1.QVd7WzeM;
                                                            long j9 = xg1ggp != null ? XcKdE5p6S.lfEweIeJ : XcKdE5p6S.LjzdkTaiR;
                                                            long j10 = XcKdE5p6S.QVd7WzeM;
                                                            float JYycKj5 = gH189hEdB.JYycKj(6.0f);
                                                            float JYycKj6 = gH189hEdB.JYycKj(6.0f);
                                                            float JYycKj7 = gH189hEdB.JYycKj(4.0f);
                                                            float JYycKj8 = gH189hEdB.JYycKj(4.0f);
                                                            wfZqu wfzqu3 = wfzqu2;
                                                            QM13DLl5f qM13DLl5f2 = null;
                                                            if (xg1ggp != null) {
                                                                xG1gGP xg1ggp2 = !FrFCZD.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                                                if (xg1ggp2 != null) {
                                                                    qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                                                }
                                                            }
                                                            float length = str11.length();
                                                            float f38 = wfzqu3.ul9uLJUM;
                                                            QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                                            float f39 = wfzqu3.l844Z;
                                                            long j11 = qM13DLl5f3.ezDzCv6;
                                                            float size9 = (JYycKj5 * 2.0f) + (length * f38) + (((int) (j11 >> 32)) * set24.size());
                                                            if (xg1ggp != null) {
                                                                size9 += JYycKj6 + JYycKj7;
                                                            }
                                                            if (qM13DLl5f2 != null) {
                                                                size9 += gH189hEdB.JYycKj(1.0f) + (JYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                                            }
                                                            float JYycKj9 = gH189hEdB.JYycKj(4.0f) + f39;
                                                            float JYycKj10 = gH189hEdB.JYycKj(1.5f);
                                                            float JYycKj11 = gH189hEdB.JYycKj(1.5f);
                                                            float JYycKj12 = gH189hEdB.JYycKj(4.0f);
                                                            float f40 = JYycKj10 + JYycKj9;
                                                            long j12 = j9;
                                                            QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                                            Set set25 = set24;
                                                            QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                                            GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(f40) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                            long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj10 - JYycKj11) & 4294967295L) | (Float.floatToRawIntBits(r30 - JYycKj11) << 32);
                                                            float f41 = JYycKj11 * 2.0f;
                                                            float f42 = (JYycKj9 / 2.0f) + JYycKj11;
                                                            GH189hEdB.u7AVZt5(gH189hEdB, j10, floatToRawIntBits, (Float.floatToRawIntBits(r27 + f41) << 32) | (Float.floatToRawIntBits(f41 + JYycKj9) & 4294967295L), (Float.floatToRawIntBits(f42) & 4294967295L) | (Float.floatToRawIntBits(f42) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                            GH189hEdB.u7AVZt5(gH189hEdB, j12, (Float.floatToRawIntBits(JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(r30) << 32), (Float.floatToRawIntBits(JYycKj9) & 4294967295L) | (Float.floatToRawIntBits(r27) << 32), (Float.floatToRawIntBits(r36) & 4294967295L) | (Float.floatToRawIntBits(r36) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                            OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                                                            float f43 = f40 - 0.5f;
                                                            f6rOkeW23.AAWjF6fH(intBitsToFloat - JYycKj12, f43);
                                                            f6rOkeW23.ADIKda(intBitsToFloat + JYycKj12, f43);
                                                            f6rOkeW23.ADIKda(intBitsToFloat, f40 + JYycKj12);
                                                            f6rOkeW23.UgSSdblux();
                                                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW23, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                            long resolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                                            float f44 = (intBitsToFloat - (size9 / 2.0f)) + JYycKj5;
                                                            if (xg1ggp != null) {
                                                                float JYycKj13 = gH189hEdB.JYycKj(8.0f);
                                                                float nccOKIk2y = v9PYFr2V.nccOKIk2y(JYycKj9, JYycKj13, 2.0f, JYycKj10);
                                                                OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                                                                f6rOkeW24.AAWjF6fH(f44, nccOKIk2y);
                                                                float f45 = f44 + JYycKj6;
                                                                f6rOkeW24.ADIKda(f45, nccOKIk2y);
                                                                float f46 = nccOKIk2y + JYycKj13;
                                                                f6rOkeW24.ADIKda(f45, f46);
                                                                f6rOkeW24.ADIKda((JYycKj6 / 2.0f) + f44, (0.72f * JYycKj13) + nccOKIk2y);
                                                                f6rOkeW24.ADIKda(f44, f46);
                                                                f6rOkeW24.UgSSdblux();
                                                                j7 = resolveContrastComposeColor;
                                                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW24, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                                f44 = JYycKj6 + JYycKj7 + f44;
                                                            } else {
                                                                j7 = resolveContrastComposeColor;
                                                            }
                                                            float f47 = f44;
                                                            ytMFren3v ytmfren3v2 = ytMFren3v.f6rOkeW;
                                                            if (qM13DLl5f4 != null) {
                                                                long j13 = qM13DLl5f4.ezDzCv6;
                                                                gH189hEdB = gH189hEdB;
                                                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f4, j7, (Float.floatToRawIntBits(v9PYFr2V.nccOKIk2y(JYycKj9, (int) (j13 & 4294967295L), 2.0f, JYycKj10)) & 4294967295L) | (Float.floatToRawIntBits(f47) << 32), TimelineKeyframeEngine.ezDzCv6, ytmfren3v2, 0, 184);
                                                                long j14 = j7;
                                                                ytmfren3v = ytmfren3v2;
                                                                float JYycKj14 = gH189hEdB.JYycKj(3.5f);
                                                                j8 = j14;
                                                                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(j14, 0.35f), (Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj14) & 4294967295L), (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f)) << 32) | (Float.floatToRawIntBits(JYycKj9 - (JYycKj14 * 2.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                                f47 = f47 + ((int) (j13 >> 32)) + JYycKj8 + gH189hEdB.JYycKj(1.0f) + JYycKj8;
                                                            } else {
                                                                j8 = j7;
                                                                ytmfren3v = ytmfren3v2;
                                                            }
                                                            float nccOKIk2y2 = v9PYFr2V.nccOKIk2y(JYycKj9, f39, 2.0f, JYycKj10);
                                                            int i33 = 0;
                                                            int i34 = 0;
                                                            while (i33 < str11.length()) {
                                                                int i35 = i34 + 1;
                                                                QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                                                long floatToRawIntBits2 = Float.floatToRawIntBits(((f38 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + f47);
                                                                ytMFren3v ytmfren3v3 = ytmfren3v;
                                                                long j15 = j8;
                                                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f6, j15, (floatToRawIntBits2 << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                                f47 += f38;
                                                                Set set26 = set25;
                                                                if (set26.contains(Integer.valueOf(i34))) {
                                                                    qM13DLl5f = qM13DLl5f5;
                                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, j15, (Float.floatToRawIntBits(f47) << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                                    f47 += (int) (j11 >> 32);
                                                                } else {
                                                                    qM13DLl5f = qM13DLl5f5;
                                                                }
                                                                i33++;
                                                                qM13DLl5f5 = qM13DLl5f;
                                                                j8 = j15;
                                                                set25 = set26;
                                                                i34 = i35;
                                                                ytmfren3v = ytmfren3v3;
                                                            }
                                                            if (((Long) oeH2scV0n18.f6rOkeW()) != null) {
                                                                float longValue5 = (((r0.longValue() - TimelineKeyframeEngine.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl30)) / 1000.0f) * f37) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                                                float JYycKj15 = gH189hEdB.JYycKj(7.0f);
                                                                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj15;
                                                                if (intBitsToFloat2 < JYycKj15) {
                                                                    intBitsToFloat2 = JYycKj15;
                                                                }
                                                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(longValue5, JYycKj15, intBitsToFloat2);
                                                                long j16 = XcKdE5p6S.IexGxNR;
                                                                GH189hEdB gH189hEdB2 = gH189hEdB;
                                                                GH189hEdB.rGxYDgGQl(gH189hEdB2, j16, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                                                float JYycKj16 = gH189hEdB2.JYycKj(5.0f);
                                                                OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                                                                if (longValue5 < JYycKj15) {
                                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc - JYycKj16, JYycKj16);
                                                                } else if (longValue5 > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj15) {
                                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, JYycKj16);
                                                                } else {
                                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc - JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 1.4f);
                                                                }
                                                                f6rOkeW25.UgSSdblux();
                                                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW25, j16, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                            }
                                                            return RHta768t.f6rOkeW;
                                                        }
                                                    };
                                                    a9wpCYS4.IlzY9q(NypfFTf42);
                                                }
                                                EffectDef_wUzRf.f6rOkeW(f6rOkeW22, (dLG4I) NypfFTf42, a9wpCYS4, 6);
                                                return rHta768t4;
                                            }
                                        } else {
                                            obj15 = obj21;
                                        }
                                        ag92vGOx12 = ag92vGOx14;
                                        set14 = set23;
                                        wzpfXCJ = this;
                                        NypfFTf51 = new PoseTrack_fuwnNdoA(rIs4oPKOG10, listArr15, i54hsdt8, bcoboemnl91, bcoboemnl92, bcoboemnl93, j7erpf22, j7erpf9, j7erpf5, bcoboemnl17, bcoboemnl88, bcoboemnl90, bcoboemnl94);
                                        rIs4oPKOG5 = rIs4oPKOG10;
                                        bcoboemnl44 = bcoboemnl91;
                                        bcoboemnl45 = bcoboemnl92;
                                        bcoboemnl93 = bcoboemnl93;
                                        bcoboemnl46 = bcoboemnl88;
                                        a9wpCYS3.IlzY9q(NypfFTf51);
                                        xxxBs8 f6rOkeW202 = PoseTrack_xSvDYbMr.f6rOkeW(pCMOplmOO6, rIs4oPKOG5, (PointerInputEventHandler) NypfFTf51);
                                        BrWb7v ul9uLJUM162 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                                        hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                                        SLvc5Mh efpUr102 = a9wpCYS3.efpUr();
                                        xxxBs8 hnbcH102 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW202);
                                        OeH2scV0n f6rOkeW212 = aeKBw8qF.f6rOkeW();
                                        a9wpCYS3.WfEYtijf();
                                        if (a9wpCYS3.JDp16()) {
                                        }
                                        PoseTrack_B4nhmkOZi ADIKda162 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM162, a9wpCYS3, efpUr102);
                                        if (!a9wpCYS3.JDp16()) {
                                        }
                                        v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS3, hashCode10, ADIKda162);
                                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH102);
                                        a9wpCYS3.rinpGNjq6(-1954085153);
                                        size8 = arrayList14.size();
                                        i20 = 0;
                                        a9wpCYS4 = a9wpCYS3;
                                        while (i20 < size8) {
                                        }
                                        obj16 = obj15;
                                        a9wpCYS4.O6GpiiET();
                                        a9wpCYS4.rGxYDgGQl();
                                        a9wpCYS4.rGxYDgGQl();
                                        a9wpCYS4.rGxYDgGQl();
                                        a9wpCYS4.rGxYDgGQl();
                                        xxxBs8 l844Z52 = K1RHrz.l844Z(ag92vGOx12);
                                        NypfFTf41 = a9wpCYS4.NypfFTf();
                                        if (NypfFTf41 == obj16) {
                                        }
                                        xxxBs8 f6rOkeW222 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z52, (dLG4I) NypfFTf41);
                                        boolean HFMOOd6dn232 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i30) | a9wpCYS4.HFMOOd6dn(de0c1i4) | a9wpCYS4.ADIKda(wfzqu2);
                                        final OeH2scV0n oeH2scV0n182 = oeH2scV0n5;
                                        HFMOOd6dn11 = HFMOOd6dn232 | a9wpCYS4.HFMOOd6dn(oeH2scV0n182) | a9wpCYS4.ul9uLJUM(f37);
                                        NypfFTf42 = a9wpCYS4.NypfFTf();
                                        if (!HFMOOd6dn11) {
                                        }
                                        NypfFTf42 = new dLG4I() { // from class: aihgf
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj22) {
                                                long j7;
                                                long j8;
                                                ytMFren3v ytmfren3v;
                                                QM13DLl5f qM13DLl5f;
                                                GH189hEdB gH189hEdB = (GH189hEdB) obj22;
                                                gH189hEdB.getClass();
                                                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                                OeH2scV0n oeH2scV0n19 = OeH2scV0n.this;
                                                long longValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                                xG1gGP xg1ggp = (xG1gGP) de0c1i4.getValue();
                                                int i32 = i30;
                                                Analytics_xm rDKpR1 = TimelineKeyframeEngine.rDKpR1(i32, longValue4);
                                                String str11 = (String) rDKpR1.AAWjF6fH;
                                                Set set24 = (Set) rDKpR1.QVd7WzeM;
                                                long j9 = xg1ggp != null ? XcKdE5p6S.lfEweIeJ : XcKdE5p6S.LjzdkTaiR;
                                                long j10 = XcKdE5p6S.QVd7WzeM;
                                                float JYycKj5 = gH189hEdB.JYycKj(6.0f);
                                                float JYycKj6 = gH189hEdB.JYycKj(6.0f);
                                                float JYycKj7 = gH189hEdB.JYycKj(4.0f);
                                                float JYycKj8 = gH189hEdB.JYycKj(4.0f);
                                                wfZqu wfzqu3 = wfzqu2;
                                                QM13DLl5f qM13DLl5f2 = null;
                                                if (xg1ggp != null) {
                                                    xG1gGP xg1ggp2 = !FrFCZD.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                                    if (xg1ggp2 != null) {
                                                        qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                                    }
                                                }
                                                float length = str11.length();
                                                float f38 = wfzqu3.ul9uLJUM;
                                                QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                                float f39 = wfzqu3.l844Z;
                                                long j11 = qM13DLl5f3.ezDzCv6;
                                                float size9 = (JYycKj5 * 2.0f) + (length * f38) + (((int) (j11 >> 32)) * set24.size());
                                                if (xg1ggp != null) {
                                                    size9 += JYycKj6 + JYycKj7;
                                                }
                                                if (qM13DLl5f2 != null) {
                                                    size9 += gH189hEdB.JYycKj(1.0f) + (JYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                                }
                                                float JYycKj9 = gH189hEdB.JYycKj(4.0f) + f39;
                                                float JYycKj10 = gH189hEdB.JYycKj(1.5f);
                                                float JYycKj11 = gH189hEdB.JYycKj(1.5f);
                                                float JYycKj12 = gH189hEdB.JYycKj(4.0f);
                                                float f40 = JYycKj10 + JYycKj9;
                                                long j12 = j9;
                                                QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                                Set set25 = set24;
                                                QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(f40) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj10 - JYycKj11) & 4294967295L) | (Float.floatToRawIntBits(r30 - JYycKj11) << 32);
                                                float f41 = JYycKj11 * 2.0f;
                                                float f42 = (JYycKj9 / 2.0f) + JYycKj11;
                                                GH189hEdB.u7AVZt5(gH189hEdB, j10, floatToRawIntBits, (Float.floatToRawIntBits(r27 + f41) << 32) | (Float.floatToRawIntBits(f41 + JYycKj9) & 4294967295L), (Float.floatToRawIntBits(f42) & 4294967295L) | (Float.floatToRawIntBits(f42) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                GH189hEdB.u7AVZt5(gH189hEdB, j12, (Float.floatToRawIntBits(JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(r30) << 32), (Float.floatToRawIntBits(JYycKj9) & 4294967295L) | (Float.floatToRawIntBits(r27) << 32), (Float.floatToRawIntBits(r36) & 4294967295L) | (Float.floatToRawIntBits(r36) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                                                float f43 = f40 - 0.5f;
                                                f6rOkeW23.AAWjF6fH(intBitsToFloat - JYycKj12, f43);
                                                f6rOkeW23.ADIKda(intBitsToFloat + JYycKj12, f43);
                                                f6rOkeW23.ADIKda(intBitsToFloat, f40 + JYycKj12);
                                                f6rOkeW23.UgSSdblux();
                                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW23, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                long resolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                                float f44 = (intBitsToFloat - (size9 / 2.0f)) + JYycKj5;
                                                if (xg1ggp != null) {
                                                    float JYycKj13 = gH189hEdB.JYycKj(8.0f);
                                                    float nccOKIk2y = v9PYFr2V.nccOKIk2y(JYycKj9, JYycKj13, 2.0f, JYycKj10);
                                                    OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                                                    f6rOkeW24.AAWjF6fH(f44, nccOKIk2y);
                                                    float f45 = f44 + JYycKj6;
                                                    f6rOkeW24.ADIKda(f45, nccOKIk2y);
                                                    float f46 = nccOKIk2y + JYycKj13;
                                                    f6rOkeW24.ADIKda(f45, f46);
                                                    f6rOkeW24.ADIKda((JYycKj6 / 2.0f) + f44, (0.72f * JYycKj13) + nccOKIk2y);
                                                    f6rOkeW24.ADIKda(f44, f46);
                                                    f6rOkeW24.UgSSdblux();
                                                    j7 = resolveContrastComposeColor;
                                                    GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW24, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                    f44 = JYycKj6 + JYycKj7 + f44;
                                                } else {
                                                    j7 = resolveContrastComposeColor;
                                                }
                                                float f47 = f44;
                                                ytMFren3v ytmfren3v2 = ytMFren3v.f6rOkeW;
                                                if (qM13DLl5f4 != null) {
                                                    long j13 = qM13DLl5f4.ezDzCv6;
                                                    gH189hEdB = gH189hEdB;
                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f4, j7, (Float.floatToRawIntBits(v9PYFr2V.nccOKIk2y(JYycKj9, (int) (j13 & 4294967295L), 2.0f, JYycKj10)) & 4294967295L) | (Float.floatToRawIntBits(f47) << 32), TimelineKeyframeEngine.ezDzCv6, ytmfren3v2, 0, 184);
                                                    long j14 = j7;
                                                    ytmfren3v = ytmfren3v2;
                                                    float JYycKj14 = gH189hEdB.JYycKj(3.5f);
                                                    j8 = j14;
                                                    GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(j14, 0.35f), (Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj14) & 4294967295L), (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f)) << 32) | (Float.floatToRawIntBits(JYycKj9 - (JYycKj14 * 2.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                    f47 = f47 + ((int) (j13 >> 32)) + JYycKj8 + gH189hEdB.JYycKj(1.0f) + JYycKj8;
                                                } else {
                                                    j8 = j7;
                                                    ytmfren3v = ytmfren3v2;
                                                }
                                                float nccOKIk2y2 = v9PYFr2V.nccOKIk2y(JYycKj9, f39, 2.0f, JYycKj10);
                                                int i33 = 0;
                                                int i34 = 0;
                                                while (i33 < str11.length()) {
                                                    int i35 = i34 + 1;
                                                    QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                                    long floatToRawIntBits2 = Float.floatToRawIntBits(((f38 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + f47);
                                                    ytMFren3v ytmfren3v3 = ytmfren3v;
                                                    long j15 = j8;
                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f6, j15, (floatToRawIntBits2 << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                    f47 += f38;
                                                    Set set26 = set25;
                                                    if (set26.contains(Integer.valueOf(i34))) {
                                                        qM13DLl5f = qM13DLl5f5;
                                                        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, j15, (Float.floatToRawIntBits(f47) << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                        f47 += (int) (j11 >> 32);
                                                    } else {
                                                        qM13DLl5f = qM13DLl5f5;
                                                    }
                                                    i33++;
                                                    qM13DLl5f5 = qM13DLl5f;
                                                    j8 = j15;
                                                    set25 = set26;
                                                    i34 = i35;
                                                    ytmfren3v = ytmfren3v3;
                                                }
                                                if (((Long) oeH2scV0n182.f6rOkeW()) != null) {
                                                    float longValue5 = (((r0.longValue() - TimelineKeyframeEngine.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl30)) / 1000.0f) * f37) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                                    float JYycKj15 = gH189hEdB.JYycKj(7.0f);
                                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj15;
                                                    if (intBitsToFloat2 < JYycKj15) {
                                                        intBitsToFloat2 = JYycKj15;
                                                    }
                                                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(longValue5, JYycKj15, intBitsToFloat2);
                                                    long j16 = XcKdE5p6S.IexGxNR;
                                                    GH189hEdB gH189hEdB2 = gH189hEdB;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, j16, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                                    float JYycKj16 = gH189hEdB2.JYycKj(5.0f);
                                                    OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                                                    if (longValue5 < JYycKj15) {
                                                        f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc - JYycKj16, JYycKj16);
                                                    } else if (longValue5 > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj15) {
                                                        f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, JYycKj16);
                                                    } else {
                                                        f6rOkeW25.AAWjF6fH(j8bBm6Bc - JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                        f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 1.4f);
                                                    }
                                                    f6rOkeW25.UgSSdblux();
                                                    GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW25, j16, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                }
                                                return RHta768t.f6rOkeW;
                                            }
                                        };
                                        a9wpCYS4.IlzY9q(NypfFTf42);
                                        EffectDef_wUzRf.f6rOkeW(f6rOkeW222, (dLG4I) NypfFTf42, a9wpCYS4, 6);
                                        return rHta768t4;
                                    }
                                    njgezOm = null;
                                    bcOBOeMNL nxY6Wnl272 = EffectDef_lpDEzQ097.nxY6Wnl(njgezOm, a9wpCYS5);
                                    bcOBOeMNL wZgCypW22 = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                                    K77fg k77fg2 = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                                    ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                                    njgezOm2 = njgezOm;
                                    xxxBs8 l844Z32 = K1RHrz.l844Z(ag92vGOx1);
                                    bcoboemnl32 = nxY6Wnl272;
                                    bcoboemnl33 = wZgCypW22;
                                    set13 = set9;
                                    uTZMx f6rOkeW102 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS5, 0);
                                    hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr11 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH11 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, l844Z32);
                                    OeH2scV0n QVd7WzeM22 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS5);
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi pCMOplmOO32 = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, f6rOkeW102, a9wpCYS5, efpUr11);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, pCMOplmOO32);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH11);
                                    UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                                    whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(UgSSdblux2, 20.0f), XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
                                    Object[] objArr2 = {list5, Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31)), Long.valueOf(j5)};
                                    boolean ADIKda72 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(JYycKj4) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(JYycKj3);
                                    dLG4I dlg4i142 = dlg4i2;
                                    HFMOOd6dn5 = ADIKda72 | a9wpCYS5.HFMOOd6dn(dlg4i142);
                                    NypfFTf31 = a9wpCYS5.NypfFTf();
                                    if (HFMOOd6dn5) {
                                    }
                                    NypfFTf31 = new PoseTrack_Dt9EQlL(dlg4i142, list5, JYycKj3, JYycKj4, oeH2scV0n7, i13, bcoboemnl30);
                                    list7 = list5;
                                    Ads_f9 = JYycKj4;
                                    oeH2scV0n8 = oeH2scV0n7;
                                    i14 = i13;
                                    a9wpCYS5.IlzY9q(NypfFTf31);
                                    xxxBs8 ezDzCv652 = PoseTrack_xSvDYbMr.ezDzCv6(whjgU4, objArr2, (PointerInputEventHandler) NypfFTf31);
                                    BrWb7v ul9uLJUM82 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                    hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr22 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH22 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ezDzCv652);
                                    OeH2scV0n f6rOkeW112 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS5.WfEYtijf();
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda82 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM82, a9wpCYS5, efpUr22);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, ADIKda82);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH22);
                                    xxxBs8 u7AVZt53 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                                    BrWb7v ul9uLJUM92 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                    hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr32 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt53);
                                    OeH2scV0n f6rOkeW122 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS5.WfEYtijf();
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda92 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM92, a9wpCYS5, efpUr32);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, ADIKda92);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH32);
                                    ul9uLJUM3 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(JYycKj3) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                                    NypfFTf32 = a9wpCYS5.NypfFTf();
                                    if (!ul9uLJUM3) {
                                    }
                                    NypfFTf32 = new Z7J1k(YjE2wtb2, Ads_f9, JYycKj3, oeH2scV0n8, i14, bcoboemnl30, 1);
                                    a9wpCYS5.IlzY9q(NypfFTf32);
                                    ezDzCv62 = K1RHrz.ezDzCv6(MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf32), 1.0f);
                                    xxxBs8 LyrUgTu22 = K1RHrz.LyrUgTu(ezDzCv62, LyrUgTu);
                                    final OeH2scV0n oeH2scV0n142 = oeH2scV0n2;
                                    boolean HFMOOd6dn202 = a9wpCYS5.HFMOOd6dn(oeH2scV0n142) | a9wpCYS5.ul9uLJUM(JYycKj3);
                                    final OeH2scV0n oeH2scV0n152 = oeH2scV0n3;
                                    boolean HFMOOd6dn212 = HFMOOd6dn202 | a9wpCYS5.HFMOOd6dn(oeH2scV0n152);
                                    final OeH2scV0n oeH2scV0n162 = oeH2scV0n4;
                                    HFMOOd6dn6 = HFMOOd6dn212 | a9wpCYS5.HFMOOd6dn(oeH2scV0n162) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i) | a9wpCYS5.ADIKda(map7);
                                    NypfFTf33 = a9wpCYS5.NypfFTf();
                                    if (HFMOOd6dn6) {
                                    }
                                    final List list92 = list7;
                                    final int i222 = i14;
                                    final int i232 = i12;
                                    final List list102 = list6;
                                    NypfFTf33 = new dLG4I() { // from class: lGdo9
                                        /* JADX WARN: Removed duplicated region for block: B:60:0x035d A[LOOP:1: B:40:0x0217->B:60:0x035d, LOOP_END] */
                                        /* JADX WARN: Removed duplicated region for block: B:61:0x0374 A[EDGE_INSN: B:61:0x0374->B:62:0x0374 BREAK  A[LOOP:1: B:40:0x0217->B:60:0x035d], SYNTHETIC] */
                                        @Override // defpackage.dLG4I
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object invoke(Object obj202) {
                                            boolean z9;
                                            float f232;
                                            float f242;
                                            float f252;
                                            float f262;
                                            float f272;
                                            float f282;
                                            float f292;
                                            long j62;
                                            float f302;
                                            xG1gGP xg1ggp;
                                            List list112;
                                            float f312;
                                            int i242;
                                            int i252;
                                            lGdo9 lgdo9 = this;
                                            GH189hEdB gH189hEdB = (GH189hEdB) obj202;
                                            gH189hEdB.getClass();
                                            long j7 = 4294967295L;
                                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                            List<wGMl1V> list122 = (List) OeH2scV0n.this.f6rOkeW();
                                            boolean isEmpty = list122.isEmpty();
                                            float f322 = JYycKj3;
                                            float f332 = 3.0f;
                                            float f342 = 1000.0f;
                                            float f352 = TimelineKeyframeEngine.ezDzCv6;
                                            if (!isEmpty) {
                                                float JYycKj5 = gH189hEdB.JYycKj(3.0f);
                                                for (wGMl1V wgml1v : list122) {
                                                    float f362 = (wgml1v.ADIKda / f342) * f322;
                                                    float f372 = (wgml1v.AAWjF6fH / f342) * f322;
                                                    long resolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                                    long floatToRawIntBits = (Float.floatToRawIntBits(f352) & j7) | (Float.floatToRawIntBits(f362) << 32);
                                                    float f38 = f372 - f362;
                                                    if (f38 < 1.0f) {
                                                        f38 = 1.0f;
                                                    }
                                                    GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor, floatToRawIntBits, (Float.floatToRawIntBits(f38) << 32) | (Float.floatToRawIntBits(JYycKj5) & j7), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                    f332 = 3.0f;
                                                    f342 = 1000.0f;
                                                    f352 = 0.0f;
                                                    j7 = j7;
                                                }
                                            }
                                            float f39 = f352;
                                            long j8 = j7;
                                            float f40 = f332;
                                            float f41 = f342;
                                            wGMl1V wgml1v2 = (wGMl1V) oeH2scV0n152.f6rOkeW();
                                            if (wgml1v2 != null) {
                                                long j9 = wgml1v2.AAWjF6fH;
                                                float f42 = (wgml1v2.ADIKda / f41) * f322;
                                                float f43 = (j9 / f41) * f322;
                                                float f44 = f43 - f42;
                                                if (f44 < 1.0f) {
                                                    f44 = 1.0f;
                                                }
                                                long resolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                                f242 = f41;
                                                f252 = intBitsToFloat;
                                                z9 = 1065353216;
                                                f232 = f40;
                                                gH189hEdB = gH189hEdB;
                                                f262 = 2.0f;
                                                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(resolveSliderAccentComposeColor2, 0.18f), (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f252) & j8) | (Float.floatToRawIntBits(f44) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                float JYycKj6 = gH189hEdB.JYycKj(2.0f);
                                                GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f252) & j8) | (Float.floatToRawIntBits(JYycKj6) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                Long l = (Long) oeH2scV0n162.f6rOkeW();
                                                Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                                if (l2 != null) {
                                                    float max2 = Math.max(f42, (l2.longValue() / f242) * f322);
                                                    long ezDzCv66 = FLGa5.ezDzCv6(XcKdE5p6S.JDp16, 0.22f);
                                                    long floatToRawIntBits2 = (Float.floatToRawIntBits(max2) << 32) | (Float.floatToRawIntBits(f39) & j8);
                                                    float f45 = f43 - max2;
                                                    if (f45 < 1.0f) {
                                                        f45 = 1.0f;
                                                    }
                                                    GH189hEdB.IexGxNR(gH189hEdB, ezDzCv66, floatToRawIntBits2, (Float.floatToRawIntBits(f45) << 32) | (Float.floatToRawIntBits(f252) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                }
                                                GH189hEdB.IexGxNR(gH189hEdB, l2 != null ? XcKdE5p6S.JDp16 : resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f43 - JYycKj6) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(JYycKj6) << 32) | (Float.floatToRawIntBits(f252) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            } else {
                                                z9 = 1065353216;
                                                f232 = f40;
                                                f242 = f41;
                                                f252 = intBitsToFloat;
                                                f262 = 2.0f;
                                            }
                                            float f46 = f322;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rGxYDgGQl, (Float.floatToRawIntBits(f39) << 32) | (Float.floatToRawIntBits(f252) & j8), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(f252) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                            int i262 = i222;
                                            int i272 = 1;
                                            float f47 = f46 / (i262 < 1 ? 1 : i262);
                                            int i282 = 0;
                                            boolean z10 = f47 >= f232;
                                            int i292 = i232;
                                            if (i292 < 1 || i292 < 0) {
                                                f272 = f46;
                                                f282 = f262;
                                                f292 = 4.0f;
                                            } else {
                                                while (true) {
                                                    float f48 = i282 * f46;
                                                    int i302 = i272;
                                                    int i312 = i282;
                                                    int i32 = i262;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f252) & j8), (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f252 - gH189hEdB.JYycKj(6.0f)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, (QM13DLl5f) list102.get(i312), 0L, (Float.floatToRawIntBits(f48 - (((int) (r2.ezDzCv6 >> 32)) / 2)) << 32) | (Float.floatToRawIntBits(gH189hEdB.JYycKj(f262)) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                                    int i33 = i292;
                                                    if (i312 < i33) {
                                                        if (!z10) {
                                                            f272 = f46;
                                                            f282 = f262;
                                                            f292 = 4.0f;
                                                            i242 = i33;
                                                            float f49 = f272 / 4.0f;
                                                            int i34 = i302;
                                                            while (i34 < 4) {
                                                                float f50 = (i34 * f49) + f48;
                                                                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rj2oTU, (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f252) & j8), (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f252 - gH189hEdB.JYycKj(f232)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                                i34++;
                                                                f232 = 3.0f;
                                                            }
                                                            if (i312 != i242) {
                                                                break;
                                                            }
                                                            i282 = i312 + 1;
                                                            i292 = i242;
                                                            i272 = i302;
                                                            f46 = f272;
                                                            i262 = i32;
                                                            f232 = 3.0f;
                                                            f262 = f282;
                                                        } else {
                                                            int i35 = i302;
                                                            while (true) {
                                                                i252 = i32;
                                                                if (i35 >= i252) {
                                                                    break;
                                                                }
                                                                float f51 = (i35 * f47) + f48;
                                                                int i36 = i33;
                                                                int i37 = i35;
                                                                i32 = i252;
                                                                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f252) & j8), (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f252 - (i35 % (i252 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f))) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                                i35 = i37 + 1;
                                                                i33 = i36;
                                                                f46 = f46;
                                                                f262 = f262;
                                                            }
                                                            i32 = i252;
                                                        }
                                                    }
                                                    f272 = f46;
                                                    f282 = f262;
                                                    f292 = 4.0f;
                                                    i242 = i33;
                                                    if (i312 != i242) {
                                                    }
                                                }
                                            }
                                            List list13 = list92;
                                            if (!list13.isEmpty()) {
                                                List<xG1gGP> pKfbhz1 = BVWVeKmIb.pKfbhz1(list13, new hmdnWs(3));
                                                long j10 = XcKdE5p6S.lfEweIeJ;
                                                float JYycKj7 = gH189hEdB.JYycKj(f292);
                                                float JYycKj8 = gH189hEdB.JYycKj(3.0f);
                                                float JYycKj9 = (gH189hEdB.JYycKj(12.0f) / f282) - gH189hEdB.JYycKj(1.0f);
                                                xG1gGP xg1ggp2 = (xG1gGP) de0c1i.getValue();
                                                for (xG1gGP xg1ggp3 : pKfbhz1) {
                                                    if (!EffectDef_kpF3wsvz.efpUr(xg1ggp3, xg1ggp2)) {
                                                        QM13DLl5f qM13DLl5f = (QM13DLl5f) map7.get(xg1ggp3.whjgU);
                                                        if (qM13DLl5f != null) {
                                                            long j11 = qM13DLl5f.ezDzCv6;
                                                            float f52 = f272;
                                                            float ezDzCv67 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f242, f52, JYycKj9);
                                                            float f53 = (int) (j11 >> 32);
                                                            float JYycKj10 = JYycKj7 - gH189hEdB.JYycKj(f282);
                                                            float JYycKj11 = gH189hEdB.JYycKj(f292) + ((int) (j11 & j8));
                                                            list112 = list13;
                                                            float JYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                            long floatToRawIntBits3 = (Float.floatToRawIntBits(JYycKj12) << 32) | (Float.floatToRawIntBits(JYycKj12) & j8);
                                                            f312 = f52;
                                                            xg1ggp = xg1ggp2;
                                                            f302 = JYycKj9;
                                                            gH189hEdB = gH189hEdB;
                                                            GH189hEdB.u7AVZt5(gH189hEdB, j10, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(JYycKj11) & j8) | (Float.floatToRawIntBits((JYycKj8 * 2.0f) + f53) << 32), floatToRawIntBits3, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                            j62 = j10;
                                                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.QVd7WzeM, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj11) & j8), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(ezDzCv67 + JYycKj8) << 32) | (Float.floatToRawIntBits(JYycKj7) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                                            JYycKj9 = f302;
                                                            xg1ggp2 = xg1ggp;
                                                            list13 = list112;
                                                            f272 = f312;
                                                            j10 = j62;
                                                            f282 = 2.0f;
                                                            f292 = 4.0f;
                                                            f242 = 1000.0f;
                                                            lgdo9 = this;
                                                        }
                                                    }
                                                    j62 = j10;
                                                    f302 = JYycKj9;
                                                    xg1ggp = xg1ggp2;
                                                    list112 = list13;
                                                    f312 = f272;
                                                    JYycKj9 = f302;
                                                    xg1ggp2 = xg1ggp;
                                                    list13 = list112;
                                                    f272 = f312;
                                                    j10 = j62;
                                                    f282 = 2.0f;
                                                    f292 = 4.0f;
                                                    f242 = 1000.0f;
                                                    lgdo9 = this;
                                                }
                                            }
                                            List list14 = list13;
                                            float f54 = f272;
                                            if (!list14.isEmpty()) {
                                                long j12 = XcKdE5p6S.lfEweIeJ;
                                                Iterator it14 = list14.iterator();
                                                while (it14.hasNext()) {
                                                    float f55 = (((xG1gGP) it14.next()).f6rOkeW / 1000.0f) * f54;
                                                    float JYycKj13 = gH189hEdB.JYycKj(1.5f);
                                                    GH189hEdB gH189hEdB2 = gH189hEdB;
                                                    long j13 = j12;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, j13, (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f252) & j8), JYycKj13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                    j12 = j13;
                                                    float JYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                                    float JYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                                    OEaAD f6rOkeW132 = Z4fwu.f6rOkeW();
                                                    float f56 = JYycKj14 / 2.0f;
                                                    f6rOkeW132.AAWjF6fH(f55 - f56, f39);
                                                    f6rOkeW132.ADIKda(f56 + f55, f39);
                                                    f6rOkeW132.ADIKda(f55, JYycKj15);
                                                    f6rOkeW132.UgSSdblux();
                                                    GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW132, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                    gH189hEdB = gH189hEdB2;
                                                }
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    f10 = JYycKj3;
                                    a9wpCYS5.IlzY9q(NypfFTf33);
                                    EffectDef_wUzRf.f6rOkeW(LyrUgTu22, (dLG4I) NypfFTf33, a9wpCYS5, 0);
                                    a9wpCYS5.rGxYDgGQl();
                                    a9wpCYS5.rGxYDgGQl();
                                    UgSSdblux3 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                                    NypfFTf34 = a9wpCYS5.NypfFTf();
                                    if (NypfFTf34 != obj17) {
                                    }
                                    KeyflawUiKit.setTimelineViewportHeightPx(rdgezzxe2.HFMOOd6dn());
                                    i54hsDt i54hsdt52 = i54hsdt2;
                                    xxxBs8 K9OlLG2 = PoseTrack_fr1.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.ui.layout.MediaCodec_X5PRUel.l844Z(UgSSdblux3, (dLG4I) NypfFTf34)), i54hsdt52);
                                    NypfFTf35 = a9wpCYS5.NypfFTf();
                                    if (NypfFTf35 != obj17) {
                                    }
                                    xxxBs8 AAWjF6fH3 = MediaCodec_X5PRUel.AAWjF6fH(K9OlLG2, (dLG4I) NypfFTf35);
                                    HFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(nxY6Wnl26) | a9wpCYS5.ADIKda(umloksz2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                                    NypfFTf36 = a9wpCYS5.NypfFTf();
                                    oeH2scV0n9 = oeH2scV0n8;
                                    bcoboemnl34 = bcoboemnl12;
                                    if (HFMOOd6dn7) {
                                    }
                                    bcoboemnl35 = bcoboemnl34;
                                    NypfFTf36 = new PoseTrack_OXLWpvpDx(bcoboemnl62, nxY6Wnl26, bcoboemnl31, bcoboemnl35, umloksz2, oeH2scV0n9, bcoboemnl30);
                                    bcoboemnl36 = bcoboemnl62;
                                    umloksz3 = umloksz2;
                                    oeH2scV0n10 = oeH2scV0n9;
                                    a9wpCYS5.IlzY9q(NypfFTf36);
                                    j7erpf13 = j7erpf12;
                                    rHta768t = rHta768t2;
                                    xxxBs8 f6rOkeW132 = PoseTrack_xSvDYbMr.f6rOkeW(AAWjF6fH3, rHta768t, (PointerInputEventHandler) NypfFTf36);
                                    bcOBOeMNL bcoboemnl642 = nxY6Wnl16;
                                    HFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl642);
                                    i54hsdt3 = i54hsdt52;
                                    NypfFTf37 = a9wpCYS5.NypfFTf();
                                    if (HFMOOd6dn8) {
                                    }
                                    f11 = LyrUgTu;
                                    NypfFTf37 = new PoseTrack_qV9PEI7(bcoboemnl642, 1);
                                    a9wpCYS5.IlzY9q(NypfFTf37);
                                    xxxBs8 f6rOkeW142 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW132, rHta768t, (PointerInputEventHandler) NypfFTf37);
                                    Long valueOf102 = Long.valueOf(j5);
                                    Float valueOf112 = Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31));
                                    i16 = i14;
                                    oeH2scV0n11 = oeH2scV0n10;
                                    boolean HFMOOd6dn222 = a9wpCYS5.HFMOOd6dn(oeH2scV0n10) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ADIKda(umloksz3) | a9wpCYS5.UgSSdblux(j5);
                                    bcoboemnl37 = bcoboemnl642;
                                    dLG4I dlg4i152 = dlg4i;
                                    HFMOOd6dn9 = HFMOOd6dn222 | a9wpCYS5.HFMOOd6dn(dlg4i152);
                                    NypfFTf38 = a9wpCYS5.NypfFTf();
                                    if (HFMOOd6dn9) {
                                    }
                                    j4 = j5;
                                    NypfFTf38 = new PoseTrack_y7uCuVbb(bcoboemnl36, oeH2scV0n11, i16, bcoboemnl30, bcoboemnl63, f10, j4, umloksz3, dlg4i152);
                                    oeH2scV0n12 = oeH2scV0n11;
                                    i17 = i16;
                                    a9wpCYS5.IlzY9q(NypfFTf38);
                                    xxxBs8 whjgU72 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW142, valueOf102, valueOf112, (PointerInputEventHandler) NypfFTf38);
                                    BrWb7v ul9uLJUM102 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                    hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr42 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH42 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, whjgU72);
                                    OeH2scV0n f6rOkeW152 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS5.WfEYtijf();
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda102 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM102, a9wpCYS5, efpUr42);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, ADIKda102);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH42);
                                    xxxBs8 u7AVZt522 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                                    BrWb7v ul9uLJUM112 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                                    hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr52 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH52 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt522);
                                    OeH2scV0n f6rOkeW162 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS5.WfEYtijf();
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda112 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM112, a9wpCYS5, efpUr52);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS5, hashCode5, ADIKda112);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH52);
                                    ul9uLJUM4 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n12) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                                    NypfFTf39 = a9wpCYS5.NypfFTf();
                                    if (ul9uLJUM4) {
                                    }
                                    f12 = Ads_f9;
                                    f13 = f10;
                                    f14 = YjE2wtb2;
                                    NypfFTf39 = new Z7J1k(f14, f12, f13, oeH2scV0n12, i17, bcoboemnl30, 2);
                                    a9wpCYS5.IlzY9q(NypfFTf39);
                                    xxxBs8 AAWjF6fH22 = MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf39);
                                    float f232 = f11;
                                    boolean ul9uLJUM122 = a9wpCYS5.ul9uLJUM(f232);
                                    f15 = ul9uLJUM;
                                    ul9uLJUM5 = ul9uLJUM122 | a9wpCYS5.ul9uLJUM(f15);
                                    NypfFTf40 = a9wpCYS5.NypfFTf();
                                    if (!ul9uLJUM5) {
                                    }
                                    NypfFTf40 = new PoseTrack_XwVwXF(f232, f15);
                                    a9wpCYS5.IlzY9q(NypfFTf40);
                                    BrWb7v brWb7v2 = (BrWb7v) NypfFTf40;
                                    hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                                    SLvc5Mh efpUr62 = a9wpCYS5.efpUr();
                                    xxxBs8 hnbcH62 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, AAWjF6fH22);
                                    OeH2scV0n f6rOkeW172 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS5.WfEYtijf();
                                    if (a9wpCYS5.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda122 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v2, a9wpCYS5, efpUr62);
                                    if (!a9wpCYS5.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS5, hashCode6, ADIKda122);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH62);
                                    a9wpCYS5.rinpGNjq6(91875092);
                                    arrayList10 = arrayList2;
                                    size6 = arrayList10.size();
                                    djrprtrj = djrprtrj2;
                                    i18 = 0;
                                    a9wpCYS2 = a9wpCYS5;
                                    while (true) {
                                        list8 = list2;
                                        f16 = f15;
                                        bcoboemnl38 = bcoboemnl10;
                                        oeH2scV0n13 = oeH2scV0n12;
                                        bcoboemnl39 = nxY6Wnl22;
                                        bcoboemnl40 = nxY6Wnl15;
                                        bcoboemnl41 = nxY6Wnl11;
                                        bcoboemnl42 = nxY6Wnl8;
                                        bcoboemnl43 = nxY6Wnl19;
                                        if (i18 < size6) {
                                        }
                                        int i242 = i18 + 1;
                                        MnRVUi mnRVUi52 = (MnRVUi) arrayList10.get(i18);
                                        int i252 = size6;
                                        a9wpCYS2.QsFrG(53368520, mnRVUi52.l844Z());
                                        float f242 = f14;
                                        ArrayList arrayList132 = arrayList10;
                                        Object obj202 = obj17;
                                        Ag92vGOx1 ag92vGOx132 = ag92vGOx1;
                                        bcOBOeMNL bcoboemnl652 = bcoboemnl28;
                                        List[] listArr142 = listArr11;
                                        float f252 = f6;
                                        Set set182 = set8;
                                        int i262 = i17;
                                        bcOBOeMNL bcoboemnl662 = bcoboemnl29;
                                        bcOBOeMNL bcoboemnl672 = bcoboemnl55;
                                        Set set192 = set7;
                                        bcOBOeMNL bcoboemnl682 = bcoboemnl37;
                                        bcOBOeMNL bcoboemnl692 = bcoboemnl33;
                                        Set set202 = set13;
                                        float f262 = UI_f7;
                                        VflyhM vflyhM72 = vflyhM5;
                                        dJrprtRJ djrprtrj32 = djrprtrj;
                                        RIs4oPKOG rIs4oPKOG72 = rIs4oPKOG4;
                                        LinkedHashMap linkedHashMap82 = linkedHashMap3;
                                        PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS2;
                                        dLG4I dlg4i162 = dlg4i11;
                                        Map map142 = map9;
                                        String str102 = str6;
                                        DataModel_ku1nCC8J ku1ncc8j42 = ku1ncc8j2;
                                        bcOBOeMNL bcoboemnl702 = bcoboemnl16;
                                        bcOBOeMNL bcoboemnl712 = bcoboemnl31;
                                        bcOBOeMNL bcoboemnl722 = bcoboemnl35;
                                        float f272 = f12;
                                        bcOBOeMNL bcoboemnl732 = bcoboemnl32;
                                        float f282 = f8;
                                        RHta768t rHta768t32 = rHta768t;
                                        Map map152 = map8;
                                        float f292 = f13;
                                        bcOBOeMNL bcoboemnl742 = bcoboemnl21;
                                        long j62 = j4;
                                        TimelineKeyframeEngine.UgSSdblux(str102, list8, set192, bcoboemnl38, linkedHashMap82, bcoboemnl652, rIs4oPKOG72, bcoboemnl662, bcoboemnl39, map152, dlg4i162, map142, set182, set202, hZG6iE99, bcoboemnl702, bcoboemnl742, map3, str2, bcoboemnl40, bcoboemnl41, bcoboemnl42, bcoboemnl672, f292, nxY6Wnl3, dlg4i4, nxY6Wnl2, i262, nxY6Wnl4, f252, bcoboemnl712, map, set2, nxY6Wnl9, nxY6Wnl10, nxY6Wnl12, j62, nxY6Wnl6, nxY6Wnl5, bcoboemnl692, bcoboemnl722, f272, oeH2scV0n13, f282, bcoboemnl30, set3, set4, bcoboemnl682, dlg4i5, bcoboemnl732, bcoboemnl43, vflyhM72, ku1ncc8j42, f262, f242, i2, hZG6iE97, hZG6iE98, dlg4i8, dlg4i9, dlg4i6, hZG6iE95, hZG6iE96, nxY6Wnl13, mnRVUi52, a9wpCYS62);
                                        set7 = set192;
                                        bcoboemnl29 = bcoboemnl662;
                                        dlg4i11 = dlg4i162;
                                        set8 = set182;
                                        f13 = f292;
                                        i17 = i262;
                                        j4 = j62;
                                        bcoboemnl37 = bcoboemnl682;
                                        bcoboemnl32 = bcoboemnl732;
                                        ku1ncc8j2 = ku1ncc8j42;
                                        UI_f7 = f262;
                                        f14 = f242;
                                        PoseTrack_A9wpCYS a9wpCYS72 = a9wpCYS62;
                                        linkedHashMap3 = linkedHashMap82;
                                        bcoboemnl28 = bcoboemnl652;
                                        f12 = f272;
                                        bcoboemnl35 = bcoboemnl722;
                                        bcoboemnl31 = bcoboemnl712;
                                        a9wpCYS72.rj2oTU();
                                        str6 = str102;
                                        map9 = map142;
                                        bcoboemnl16 = bcoboemnl702;
                                        rIs4oPKOG4 = rIs4oPKOG72;
                                        bcoboemnl21 = bcoboemnl742;
                                        bcoboemnl55 = bcoboemnl672;
                                        f6 = f252;
                                        f8 = f282;
                                        map8 = map152;
                                        oeH2scV0n12 = oeH2scV0n13;
                                        i54hsdt3 = i54hsdt3;
                                        j7erpf13 = j7erpf13;
                                        i18 = i242;
                                        size6 = i252;
                                        djrprtrj = djrprtrj32;
                                        f15 = f16;
                                        rHta768t = rHta768t32;
                                        de0c1i = de0c1i;
                                        listArr11 = listArr142;
                                        obj17 = obj202;
                                        ag92vGOx1 = ag92vGOx132;
                                        vflyhM5 = vflyhM72;
                                        hZG6iE99 = hZG6iE99;
                                        bcoboemnl33 = bcoboemnl692;
                                        set13 = set202;
                                        arrayList10 = arrayList132;
                                        a9wpCYS2 = a9wpCYS72;
                                    }
                                    ArrayList arrayList142 = arrayList10;
                                    dJrprtRJ djrprtrj42 = djrprtrj;
                                    Object obj212 = obj17;
                                    bcOBOeMNL bcoboemnl752 = bcoboemnl39;
                                    RHta768t rHta768t42 = rHta768t;
                                    Ag92vGOx1 ag92vGOx142 = ag92vGOx1;
                                    bcOBOeMNL bcoboemnl762 = bcoboemnl41;
                                    HZG6iE9 hZG6iE9122 = hZG6iE99;
                                    List list112 = list8;
                                    List[] listArr152 = listArr11;
                                    bcOBOeMNL bcoboemnl772 = bcoboemnl16;
                                    float f302 = f6;
                                    bcOBOeMNL bcoboemnl782 = bcoboemnl55;
                                    i54hsDt i54hsdt62 = i54hsdt3;
                                    final de0C1i de0c1i42 = de0c1i;
                                    RIs4oPKOG rIs4oPKOG82 = rIs4oPKOG4;
                                    Map map162 = map8;
                                    Set set212 = set13;
                                    bcOBOeMNL bcoboemnl792 = bcoboemnl38;
                                    DataModel_j7erPF j7erpf222 = j7erpf13;
                                    a9wpCYS2.O6GpiiET();
                                    if (njgezOm2 != null) {
                                    }
                                    a9wpCYS2.O6GpiiET();
                                    a9wpCYS2.rGxYDgGQl();
                                    a9wpCYS2.rGxYDgGQl();
                                    float f312 = 54.0f;
                                    float f322 = f16;
                                    xxxBs8 pCMOplmOO42 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx142, PickWhipManager.getTimelineLeftGutterWidthDp()), f322);
                                    int i282 = FLGa5.LyrUgTu;
                                    whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO42, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                                    BJ6if9D7 bJ6if9D74 = BJ6if9D7.f6rOkeW;
                                    dJrprtRJ djrprtrj52 = djrprtrj42;
                                    xxxBs8 xxxbs822 = PickWhipManager.setupTimelineGutter(bJ6if9D74.f6rOkeW(whjgU5, djrprtrj52), i54hsdt62, arrayList142, a9wpCYS2);
                                    BrWb7v ul9uLJUM132 = wu3fxQOM.ul9uLJUM(djrprtrj52, false);
                                    hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                    SLvc5Mh efpUr72 = a9wpCYS2.efpUr();
                                    xxxBs8 hnbcH72 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs822);
                                    OeH2scV0n QVd7WzeM32 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                                    if (a9wpCYS2.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda132 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM132, a9wpCYS2, efpUr72);
                                    if (!a9wpCYS2.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, ADIKda132);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH72);
                                    xxxBs8 l844Z42 = K1RHrz.l844Z(ag92vGOx142);
                                    BrWb7v ul9uLJUM142 = wu3fxQOM.ul9uLJUM(djrprtrj52, false);
                                    hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                                    SLvc5Mh efpUr82 = a9wpCYS2.efpUr();
                                    xxxBs8 hnbcH82 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z42);
                                    OeH2scV0n f6rOkeW182 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS2.WfEYtijf();
                                    if (a9wpCYS2.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda142 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM142, a9wpCYS2, efpUr82);
                                    if (!a9wpCYS2.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, ADIKda142);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH82);
                                    a9wpCYS2.rinpGNjq6(-134061114);
                                    size7 = arrayList142.size();
                                    i19 = 0;
                                    a9wpCYS3 = a9wpCYS2;
                                    while (i19 < size7) {
                                    }
                                    float f352 = f312;
                                    float f362 = f322;
                                    BJ6if9D7 bJ6if9D732 = bJ6if9D74;
                                    dJrprtRJ djrprtrj72 = djrprtrj52;
                                    final int i302 = i17;
                                    bcOBOeMNL bcoboemnl882 = bcoboemnl772;
                                    RIs4oPKOG rIs4oPKOG102 = rIs4oPKOG82;
                                    bcOBOeMNL bcoboemnl892 = bcoboemnl752;
                                    bcOBOeMNL bcoboemnl902 = bcoboemnl782;
                                    bcOBOeMNL bcoboemnl912 = bcoboemnl28;
                                    bcOBOeMNL bcoboemnl922 = bcoboemnl29;
                                    Set set232 = set7;
                                    bcOBOeMNL bcoboemnl932 = bcoboemnl21;
                                    final float f372 = f13;
                                    final OeH2scV0n oeH2scV0n172 = oeH2scV0n13;
                                    LinkedHashMap linkedHashMap92 = linkedHashMap3;
                                    i54hsDt i54hsdt82 = i54hsdt62;
                                    a9wpCYS3.O6GpiiET();
                                    a9wpCYS3.rGxYDgGQl();
                                    a9wpCYS3.rGxYDgGQl();
                                    xxxBs8 pCMOplmOO52 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx142, f352), f362);
                                    int i312 = FLGa5.LyrUgTu;
                                    whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO52, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                                    xxxBs8 f6rOkeW192 = bJ6if9D732.f6rOkeW(whjgU6, DepthMeshTextureRenderer.yzolvGg);
                                    BrWb7v ul9uLJUM152 = wu3fxQOM.ul9uLJUM(djrprtrj72, false);
                                    hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                                    SLvc5Mh efpUr92 = a9wpCYS3.efpUr();
                                    xxxBs8 hnbcH92 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW192);
                                    OeH2scV0n QVd7WzeM42 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS3);
                                    if (a9wpCYS3.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda152 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM152, a9wpCYS3, efpUr92);
                                    if (!a9wpCYS3.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS3, hashCode9, ADIKda152);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH92);
                                    UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx142, 1.0f);
                                    xxxBs8 pCMOplmOO62 = K1RHrz.pCMOplmOO(UgSSdblux4, f362);
                                    bcOBOeMNL bcoboemnl942 = bcoboemnl25;
                                    HFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG102) | a9wpCYS3.HFMOOd6dn(bcoboemnl912) | a9wpCYS3.HFMOOd6dn(bcoboemnl922) | a9wpCYS3.ADIKda(listArr152) | a9wpCYS3.HFMOOd6dn(i54hsdt82) | a9wpCYS3.HFMOOd6dn(bcoboemnl902) | a9wpCYS3.HFMOOd6dn(bcoboemnl942);
                                    Object NypfFTf512 = a9wpCYS3.NypfFTf();
                                    if (HFMOOd6dn10) {
                                    }
                                    ag92vGOx12 = ag92vGOx142;
                                    set14 = set232;
                                    wzpfXCJ = this;
                                    NypfFTf512 = new PoseTrack_fuwnNdoA(rIs4oPKOG102, listArr152, i54hsdt82, bcoboemnl912, bcoboemnl922, bcoboemnl932, j7erpf222, j7erpf9, j7erpf5, bcoboemnl17, bcoboemnl882, bcoboemnl902, bcoboemnl942);
                                    rIs4oPKOG5 = rIs4oPKOG102;
                                    bcoboemnl44 = bcoboemnl912;
                                    bcoboemnl45 = bcoboemnl922;
                                    bcoboemnl932 = bcoboemnl932;
                                    bcoboemnl46 = bcoboemnl882;
                                    a9wpCYS3.IlzY9q(NypfFTf512);
                                    xxxBs8 f6rOkeW2022 = PoseTrack_xSvDYbMr.f6rOkeW(pCMOplmOO62, rIs4oPKOG5, (PointerInputEventHandler) NypfFTf512);
                                    BrWb7v ul9uLJUM1622 = wu3fxQOM.ul9uLJUM(djrprtrj72, false);
                                    hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                                    SLvc5Mh efpUr1022 = a9wpCYS3.efpUr();
                                    xxxBs8 hnbcH1022 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW2022);
                                    OeH2scV0n f6rOkeW2122 = aeKBw8qF.f6rOkeW();
                                    a9wpCYS3.WfEYtijf();
                                    if (a9wpCYS3.JDp16()) {
                                    }
                                    PoseTrack_B4nhmkOZi ADIKda1622 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM1622, a9wpCYS3, efpUr1022);
                                    if (!a9wpCYS3.JDp16()) {
                                    }
                                    v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS3, hashCode10, ADIKda1622);
                                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH1022);
                                    a9wpCYS3.rinpGNjq6(-1954085153);
                                    size8 = arrayList142.size();
                                    i20 = 0;
                                    a9wpCYS4 = a9wpCYS3;
                                    while (i20 < size8) {
                                    }
                                    obj16 = obj15;
                                    a9wpCYS4.O6GpiiET();
                                    a9wpCYS4.rGxYDgGQl();
                                    a9wpCYS4.rGxYDgGQl();
                                    a9wpCYS4.rGxYDgGQl();
                                    a9wpCYS4.rGxYDgGQl();
                                    xxxBs8 l844Z522 = K1RHrz.l844Z(ag92vGOx12);
                                    NypfFTf41 = a9wpCYS4.NypfFTf();
                                    if (NypfFTf41 == obj16) {
                                    }
                                    xxxBs8 f6rOkeW2222 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z522, (dLG4I) NypfFTf41);
                                    boolean HFMOOd6dn2322 = a9wpCYS4.HFMOOd6dn(oeH2scV0n172) | a9wpCYS4.l844Z(i302) | a9wpCYS4.HFMOOd6dn(de0c1i42) | a9wpCYS4.ADIKda(wfzqu2);
                                    final OeH2scV0n oeH2scV0n1822 = oeH2scV0n5;
                                    HFMOOd6dn11 = HFMOOd6dn2322 | a9wpCYS4.HFMOOd6dn(oeH2scV0n1822) | a9wpCYS4.ul9uLJUM(f372);
                                    NypfFTf42 = a9wpCYS4.NypfFTf();
                                    if (!HFMOOd6dn11) {
                                    }
                                    NypfFTf42 = new dLG4I() { // from class: aihgf
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj22) {
                                            long j7;
                                            long j8;
                                            ytMFren3v ytmfren3v;
                                            QM13DLl5f qM13DLl5f;
                                            GH189hEdB gH189hEdB = (GH189hEdB) obj22;
                                            gH189hEdB.getClass();
                                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                            OeH2scV0n oeH2scV0n19 = OeH2scV0n.this;
                                            long longValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                            xG1gGP xg1ggp = (xG1gGP) de0c1i42.getValue();
                                            int i32 = i302;
                                            Analytics_xm rDKpR1 = TimelineKeyframeEngine.rDKpR1(i32, longValue4);
                                            String str11 = (String) rDKpR1.AAWjF6fH;
                                            Set set24 = (Set) rDKpR1.QVd7WzeM;
                                            long j9 = xg1ggp != null ? XcKdE5p6S.lfEweIeJ : XcKdE5p6S.LjzdkTaiR;
                                            long j10 = XcKdE5p6S.QVd7WzeM;
                                            float JYycKj5 = gH189hEdB.JYycKj(6.0f);
                                            float JYycKj6 = gH189hEdB.JYycKj(6.0f);
                                            float JYycKj7 = gH189hEdB.JYycKj(4.0f);
                                            float JYycKj8 = gH189hEdB.JYycKj(4.0f);
                                            wfZqu wfzqu3 = wfzqu2;
                                            QM13DLl5f qM13DLl5f2 = null;
                                            if (xg1ggp != null) {
                                                xG1gGP xg1ggp2 = !FrFCZD.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                                if (xg1ggp2 != null) {
                                                    qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                                }
                                            }
                                            float length = str11.length();
                                            float f38 = wfzqu3.ul9uLJUM;
                                            QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                            float f39 = wfzqu3.l844Z;
                                            long j11 = qM13DLl5f3.ezDzCv6;
                                            float size9 = (JYycKj5 * 2.0f) + (length * f38) + (((int) (j11 >> 32)) * set24.size());
                                            if (xg1ggp != null) {
                                                size9 += JYycKj6 + JYycKj7;
                                            }
                                            if (qM13DLl5f2 != null) {
                                                size9 += gH189hEdB.JYycKj(1.0f) + (JYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                            }
                                            float JYycKj9 = gH189hEdB.JYycKj(4.0f) + f39;
                                            float JYycKj10 = gH189hEdB.JYycKj(1.5f);
                                            float JYycKj11 = gH189hEdB.JYycKj(1.5f);
                                            float JYycKj12 = gH189hEdB.JYycKj(4.0f);
                                            float f40 = JYycKj10 + JYycKj9;
                                            long j12 = j9;
                                            QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                            Set set25 = set24;
                                            QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(f40) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                            long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj10 - JYycKj11) & 4294967295L) | (Float.floatToRawIntBits(r30 - JYycKj11) << 32);
                                            float f41 = JYycKj11 * 2.0f;
                                            float f42 = (JYycKj9 / 2.0f) + JYycKj11;
                                            GH189hEdB.u7AVZt5(gH189hEdB, j10, floatToRawIntBits, (Float.floatToRawIntBits(r27 + f41) << 32) | (Float.floatToRawIntBits(f41 + JYycKj9) & 4294967295L), (Float.floatToRawIntBits(f42) & 4294967295L) | (Float.floatToRawIntBits(f42) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                            GH189hEdB.u7AVZt5(gH189hEdB, j12, (Float.floatToRawIntBits(JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(r30) << 32), (Float.floatToRawIntBits(JYycKj9) & 4294967295L) | (Float.floatToRawIntBits(r27) << 32), (Float.floatToRawIntBits(r36) & 4294967295L) | (Float.floatToRawIntBits(r36) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                            OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                                            float f43 = f40 - 0.5f;
                                            f6rOkeW23.AAWjF6fH(intBitsToFloat - JYycKj12, f43);
                                            f6rOkeW23.ADIKda(intBitsToFloat + JYycKj12, f43);
                                            f6rOkeW23.ADIKda(intBitsToFloat, f40 + JYycKj12);
                                            f6rOkeW23.UgSSdblux();
                                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW23, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                            long resolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                            float f44 = (intBitsToFloat - (size9 / 2.0f)) + JYycKj5;
                                            if (xg1ggp != null) {
                                                float JYycKj13 = gH189hEdB.JYycKj(8.0f);
                                                float nccOKIk2y = v9PYFr2V.nccOKIk2y(JYycKj9, JYycKj13, 2.0f, JYycKj10);
                                                OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                                                f6rOkeW24.AAWjF6fH(f44, nccOKIk2y);
                                                float f45 = f44 + JYycKj6;
                                                f6rOkeW24.ADIKda(f45, nccOKIk2y);
                                                float f46 = nccOKIk2y + JYycKj13;
                                                f6rOkeW24.ADIKda(f45, f46);
                                                f6rOkeW24.ADIKda((JYycKj6 / 2.0f) + f44, (0.72f * JYycKj13) + nccOKIk2y);
                                                f6rOkeW24.ADIKda(f44, f46);
                                                f6rOkeW24.UgSSdblux();
                                                j7 = resolveContrastComposeColor;
                                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW24, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                                f44 = JYycKj6 + JYycKj7 + f44;
                                            } else {
                                                j7 = resolveContrastComposeColor;
                                            }
                                            float f47 = f44;
                                            ytMFren3v ytmfren3v2 = ytMFren3v.f6rOkeW;
                                            if (qM13DLl5f4 != null) {
                                                long j13 = qM13DLl5f4.ezDzCv6;
                                                gH189hEdB = gH189hEdB;
                                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f4, j7, (Float.floatToRawIntBits(v9PYFr2V.nccOKIk2y(JYycKj9, (int) (j13 & 4294967295L), 2.0f, JYycKj10)) & 4294967295L) | (Float.floatToRawIntBits(f47) << 32), TimelineKeyframeEngine.ezDzCv6, ytmfren3v2, 0, 184);
                                                long j14 = j7;
                                                ytmfren3v = ytmfren3v2;
                                                float JYycKj14 = gH189hEdB.JYycKj(3.5f);
                                                j8 = j14;
                                                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(j14, 0.35f), (Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj14) & 4294967295L), (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f)) << 32) | (Float.floatToRawIntBits(JYycKj9 - (JYycKj14 * 2.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                f47 = f47 + ((int) (j13 >> 32)) + JYycKj8 + gH189hEdB.JYycKj(1.0f) + JYycKj8;
                                            } else {
                                                j8 = j7;
                                                ytmfren3v = ytmfren3v2;
                                            }
                                            float nccOKIk2y2 = v9PYFr2V.nccOKIk2y(JYycKj9, f39, 2.0f, JYycKj10);
                                            int i33 = 0;
                                            int i34 = 0;
                                            while (i33 < str11.length()) {
                                                int i35 = i34 + 1;
                                                QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                                long floatToRawIntBits2 = Float.floatToRawIntBits(((f38 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + f47);
                                                ytMFren3v ytmfren3v3 = ytmfren3v;
                                                long j15 = j8;
                                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f6, j15, (floatToRawIntBits2 << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                f47 += f38;
                                                Set set26 = set25;
                                                if (set26.contains(Integer.valueOf(i34))) {
                                                    qM13DLl5f = qM13DLl5f5;
                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, j15, (Float.floatToRawIntBits(f47) << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                                    f47 += (int) (j11 >> 32);
                                                } else {
                                                    qM13DLl5f = qM13DLl5f5;
                                                }
                                                i33++;
                                                qM13DLl5f5 = qM13DLl5f;
                                                j8 = j15;
                                                set25 = set26;
                                                i34 = i35;
                                                ytmfren3v = ytmfren3v3;
                                            }
                                            if (((Long) oeH2scV0n1822.f6rOkeW()) != null) {
                                                float longValue5 = (((r0.longValue() - TimelineKeyframeEngine.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl30)) / 1000.0f) * f372) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                                float JYycKj15 = gH189hEdB.JYycKj(7.0f);
                                                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj15;
                                                if (intBitsToFloat2 < JYycKj15) {
                                                    intBitsToFloat2 = JYycKj15;
                                                }
                                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(longValue5, JYycKj15, intBitsToFloat2);
                                                long j16 = XcKdE5p6S.IexGxNR;
                                                GH189hEdB gH189hEdB2 = gH189hEdB;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB2, j16, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                                float JYycKj16 = gH189hEdB2.JYycKj(5.0f);
                                                OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                                                if (longValue5 < JYycKj15) {
                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc - JYycKj16, JYycKj16);
                                                } else if (longValue5 > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj15) {
                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, JYycKj16);
                                                } else {
                                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc - JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 1.4f);
                                                }
                                                f6rOkeW25.UgSSdblux();
                                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW25, j16, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    a9wpCYS4.IlzY9q(NypfFTf42);
                                    EffectDef_wUzRf.f6rOkeW(f6rOkeW2222, (dLG4I) NypfFTf42, a9wpCYS4, 6);
                                    return rHta768t42;
                                }
                            }
                            set7 = set15;
                            de0c1i = de0c1i2;
                            linkedHashMap3 = linkedHashMap7;
                            vflyhM5 = vflyhM4;
                            map8 = map12;
                            dlg4i11 = dlg4i13;
                            map9 = map13;
                            set8 = set16;
                            set9 = set17;
                            hZG6iE99 = hZG6iE911;
                            njgezOm = null;
                            bcOBOeMNL nxY6Wnl2722 = EffectDef_lpDEzQ097.nxY6Wnl(njgezOm, a9wpCYS5);
                            bcOBOeMNL wZgCypW222 = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                            K77fg k77fg22 = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                            ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                            njgezOm2 = njgezOm;
                            xxxBs8 l844Z322 = K1RHrz.l844Z(ag92vGOx1);
                            bcoboemnl32 = nxY6Wnl2722;
                            bcoboemnl33 = wZgCypW222;
                            set13 = set9;
                            uTZMx f6rOkeW1022 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS5, 0);
                            hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr112 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH112 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, l844Z322);
                            OeH2scV0n QVd7WzeM222 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS5);
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi pCMOplmOO322 = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, f6rOkeW1022, a9wpCYS5, efpUr112);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, pCMOplmOO322);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH112);
                            UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                            whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(UgSSdblux2, 20.0f), XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
                            Object[] objArr22 = {list5, Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31)), Long.valueOf(j5)};
                            boolean ADIKda722 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(JYycKj4) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(JYycKj3);
                            dLG4I dlg4i1422 = dlg4i2;
                            HFMOOd6dn5 = ADIKda722 | a9wpCYS5.HFMOOd6dn(dlg4i1422);
                            NypfFTf31 = a9wpCYS5.NypfFTf();
                            if (HFMOOd6dn5) {
                            }
                            NypfFTf31 = new PoseTrack_Dt9EQlL(dlg4i1422, list5, JYycKj3, JYycKj4, oeH2scV0n7, i13, bcoboemnl30);
                            list7 = list5;
                            Ads_f9 = JYycKj4;
                            oeH2scV0n8 = oeH2scV0n7;
                            i14 = i13;
                            a9wpCYS5.IlzY9q(NypfFTf31);
                            xxxBs8 ezDzCv6522 = PoseTrack_xSvDYbMr.ezDzCv6(whjgU4, objArr22, (PointerInputEventHandler) NypfFTf31);
                            BrWb7v ul9uLJUM822 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                            hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr222 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ezDzCv6522);
                            OeH2scV0n f6rOkeW1122 = aeKBw8qF.f6rOkeW();
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda822 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM822, a9wpCYS5, efpUr222);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, ADIKda822);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH222);
                            xxxBs8 u7AVZt532 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                            BrWb7v ul9uLJUM922 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                            hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr322 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH322 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt532);
                            OeH2scV0n f6rOkeW1222 = aeKBw8qF.f6rOkeW();
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda922 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM922, a9wpCYS5, efpUr322);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, ADIKda922);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH322);
                            ul9uLJUM3 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(JYycKj3) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                            NypfFTf32 = a9wpCYS5.NypfFTf();
                            if (!ul9uLJUM3) {
                            }
                            NypfFTf32 = new Z7J1k(YjE2wtb2, Ads_f9, JYycKj3, oeH2scV0n8, i14, bcoboemnl30, 1);
                            a9wpCYS5.IlzY9q(NypfFTf32);
                            ezDzCv62 = K1RHrz.ezDzCv6(MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf32), 1.0f);
                            xxxBs8 LyrUgTu222 = K1RHrz.LyrUgTu(ezDzCv62, LyrUgTu);
                            final OeH2scV0n oeH2scV0n1422 = oeH2scV0n2;
                            boolean HFMOOd6dn2022 = a9wpCYS5.HFMOOd6dn(oeH2scV0n1422) | a9wpCYS5.ul9uLJUM(JYycKj3);
                            final OeH2scV0n oeH2scV0n1522 = oeH2scV0n3;
                            boolean HFMOOd6dn2122 = HFMOOd6dn2022 | a9wpCYS5.HFMOOd6dn(oeH2scV0n1522);
                            final OeH2scV0n oeH2scV0n1622 = oeH2scV0n4;
                            HFMOOd6dn6 = HFMOOd6dn2122 | a9wpCYS5.HFMOOd6dn(oeH2scV0n1622) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i) | a9wpCYS5.ADIKda(map7);
                            NypfFTf33 = a9wpCYS5.NypfFTf();
                            if (HFMOOd6dn6) {
                            }
                            final List list922 = list7;
                            final int i2222 = i14;
                            final int i2322 = i12;
                            final List list1022 = list6;
                            NypfFTf33 = new dLG4I() { // from class: lGdo9
                                /* JADX WARN: Removed duplicated region for block: B:60:0x035d A[LOOP:1: B:40:0x0217->B:60:0x035d, LOOP_END] */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0374 A[EDGE_INSN: B:61:0x0374->B:62:0x0374 BREAK  A[LOOP:1: B:40:0x0217->B:60:0x035d], SYNTHETIC] */
                                @Override // defpackage.dLG4I
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object invoke(Object obj2022) {
                                    boolean z9;
                                    float f2322;
                                    float f2422;
                                    float f2522;
                                    float f2622;
                                    float f2722;
                                    float f2822;
                                    float f2922;
                                    long j622;
                                    float f3022;
                                    xG1gGP xg1ggp;
                                    List list1122;
                                    float f3122;
                                    int i2422;
                                    int i2522;
                                    lGdo9 lgdo9 = this;
                                    GH189hEdB gH189hEdB = (GH189hEdB) obj2022;
                                    gH189hEdB.getClass();
                                    long j7 = 4294967295L;
                                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                    List<wGMl1V> list122 = (List) OeH2scV0n.this.f6rOkeW();
                                    boolean isEmpty = list122.isEmpty();
                                    float f3222 = JYycKj3;
                                    float f332 = 3.0f;
                                    float f342 = 1000.0f;
                                    float f3522 = TimelineKeyframeEngine.ezDzCv6;
                                    if (!isEmpty) {
                                        float JYycKj5 = gH189hEdB.JYycKj(3.0f);
                                        for (wGMl1V wgml1v : list122) {
                                            float f3622 = (wgml1v.ADIKda / f342) * f3222;
                                            float f3722 = (wgml1v.AAWjF6fH / f342) * f3222;
                                            long resolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                            long floatToRawIntBits = (Float.floatToRawIntBits(f3522) & j7) | (Float.floatToRawIntBits(f3622) << 32);
                                            float f38 = f3722 - f3622;
                                            if (f38 < 1.0f) {
                                                f38 = 1.0f;
                                            }
                                            GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor, floatToRawIntBits, (Float.floatToRawIntBits(f38) << 32) | (Float.floatToRawIntBits(JYycKj5) & j7), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            f332 = 3.0f;
                                            f342 = 1000.0f;
                                            f3522 = 0.0f;
                                            j7 = j7;
                                        }
                                    }
                                    float f39 = f3522;
                                    long j8 = j7;
                                    float f40 = f332;
                                    float f41 = f342;
                                    wGMl1V wgml1v2 = (wGMl1V) oeH2scV0n1522.f6rOkeW();
                                    if (wgml1v2 != null) {
                                        long j9 = wgml1v2.AAWjF6fH;
                                        float f42 = (wgml1v2.ADIKda / f41) * f3222;
                                        float f43 = (j9 / f41) * f3222;
                                        float f44 = f43 - f42;
                                        if (f44 < 1.0f) {
                                            f44 = 1.0f;
                                        }
                                        long resolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                        f2422 = f41;
                                        f2522 = intBitsToFloat;
                                        z9 = 1065353216;
                                        f2322 = f40;
                                        gH189hEdB = gH189hEdB;
                                        f2622 = 2.0f;
                                        GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(resolveSliderAccentComposeColor2, 0.18f), (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f2522) & j8) | (Float.floatToRawIntBits(f44) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        float JYycKj6 = gH189hEdB.JYycKj(2.0f);
                                        GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f2522) & j8) | (Float.floatToRawIntBits(JYycKj6) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        Long l = (Long) oeH2scV0n1622.f6rOkeW();
                                        Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                        if (l2 != null) {
                                            float max2 = Math.max(f42, (l2.longValue() / f2422) * f3222);
                                            long ezDzCv66 = FLGa5.ezDzCv6(XcKdE5p6S.JDp16, 0.22f);
                                            long floatToRawIntBits2 = (Float.floatToRawIntBits(max2) << 32) | (Float.floatToRawIntBits(f39) & j8);
                                            float f45 = f43 - max2;
                                            if (f45 < 1.0f) {
                                                f45 = 1.0f;
                                            }
                                            GH189hEdB.IexGxNR(gH189hEdB, ezDzCv66, floatToRawIntBits2, (Float.floatToRawIntBits(f45) << 32) | (Float.floatToRawIntBits(f2522) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        }
                                        GH189hEdB.IexGxNR(gH189hEdB, l2 != null ? XcKdE5p6S.JDp16 : resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f43 - JYycKj6) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(JYycKj6) << 32) | (Float.floatToRawIntBits(f2522) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    } else {
                                        z9 = 1065353216;
                                        f2322 = f40;
                                        f2422 = f41;
                                        f2522 = intBitsToFloat;
                                        f2622 = 2.0f;
                                    }
                                    float f46 = f3222;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rGxYDgGQl, (Float.floatToRawIntBits(f39) << 32) | (Float.floatToRawIntBits(f2522) & j8), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(f2522) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                    int i2622 = i2222;
                                    int i272 = 1;
                                    float f47 = f46 / (i2622 < 1 ? 1 : i2622);
                                    int i2822 = 0;
                                    boolean z10 = f47 >= f2322;
                                    int i292 = i2322;
                                    if (i292 < 1 || i292 < 0) {
                                        f2722 = f46;
                                        f2822 = f2622;
                                        f2922 = 4.0f;
                                    } else {
                                        while (true) {
                                            float f48 = i2822 * f46;
                                            int i3022 = i272;
                                            int i3122 = i2822;
                                            int i32 = i2622;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f2522) & j8), (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f2522 - gH189hEdB.JYycKj(6.0f)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB, (QM13DLl5f) list1022.get(i3122), 0L, (Float.floatToRawIntBits(f48 - (((int) (r2.ezDzCv6 >> 32)) / 2)) << 32) | (Float.floatToRawIntBits(gH189hEdB.JYycKj(f2622)) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                            int i33 = i292;
                                            if (i3122 < i33) {
                                                if (!z10) {
                                                    f2722 = f46;
                                                    f2822 = f2622;
                                                    f2922 = 4.0f;
                                                    i2422 = i33;
                                                    float f49 = f2722 / 4.0f;
                                                    int i34 = i3022;
                                                    while (i34 < 4) {
                                                        float f50 = (i34 * f49) + f48;
                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rj2oTU, (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f2522) & j8), (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f2522 - gH189hEdB.JYycKj(f2322)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                        i34++;
                                                        f2322 = 3.0f;
                                                    }
                                                    if (i3122 != i2422) {
                                                        break;
                                                    }
                                                    i2822 = i3122 + 1;
                                                    i292 = i2422;
                                                    i272 = i3022;
                                                    f46 = f2722;
                                                    i2622 = i32;
                                                    f2322 = 3.0f;
                                                    f2622 = f2822;
                                                } else {
                                                    int i35 = i3022;
                                                    while (true) {
                                                        i2522 = i32;
                                                        if (i35 >= i2522) {
                                                            break;
                                                        }
                                                        float f51 = (i35 * f47) + f48;
                                                        int i36 = i33;
                                                        int i37 = i35;
                                                        i32 = i2522;
                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f2522) & j8), (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f2522 - (i35 % (i2522 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f))) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                        i35 = i37 + 1;
                                                        i33 = i36;
                                                        f46 = f46;
                                                        f2622 = f2622;
                                                    }
                                                    i32 = i2522;
                                                }
                                            }
                                            f2722 = f46;
                                            f2822 = f2622;
                                            f2922 = 4.0f;
                                            i2422 = i33;
                                            if (i3122 != i2422) {
                                            }
                                        }
                                    }
                                    List list13 = list922;
                                    if (!list13.isEmpty()) {
                                        List<xG1gGP> pKfbhz1 = BVWVeKmIb.pKfbhz1(list13, new hmdnWs(3));
                                        long j10 = XcKdE5p6S.lfEweIeJ;
                                        float JYycKj7 = gH189hEdB.JYycKj(f2922);
                                        float JYycKj8 = gH189hEdB.JYycKj(3.0f);
                                        float JYycKj9 = (gH189hEdB.JYycKj(12.0f) / f2822) - gH189hEdB.JYycKj(1.0f);
                                        xG1gGP xg1ggp2 = (xG1gGP) de0c1i.getValue();
                                        for (xG1gGP xg1ggp3 : pKfbhz1) {
                                            if (!EffectDef_kpF3wsvz.efpUr(xg1ggp3, xg1ggp2)) {
                                                QM13DLl5f qM13DLl5f = (QM13DLl5f) map7.get(xg1ggp3.whjgU);
                                                if (qM13DLl5f != null) {
                                                    long j11 = qM13DLl5f.ezDzCv6;
                                                    float f52 = f2722;
                                                    float ezDzCv67 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f2422, f52, JYycKj9);
                                                    float f53 = (int) (j11 >> 32);
                                                    float JYycKj10 = JYycKj7 - gH189hEdB.JYycKj(f2822);
                                                    float JYycKj11 = gH189hEdB.JYycKj(f2922) + ((int) (j11 & j8));
                                                    list1122 = list13;
                                                    float JYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                    long floatToRawIntBits3 = (Float.floatToRawIntBits(JYycKj12) << 32) | (Float.floatToRawIntBits(JYycKj12) & j8);
                                                    f3122 = f52;
                                                    xg1ggp = xg1ggp2;
                                                    f3022 = JYycKj9;
                                                    gH189hEdB = gH189hEdB;
                                                    GH189hEdB.u7AVZt5(gH189hEdB, j10, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(JYycKj11) & j8) | (Float.floatToRawIntBits((JYycKj8 * 2.0f) + f53) << 32), floatToRawIntBits3, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                                    j622 = j10;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.QVd7WzeM, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj11) & j8), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(ezDzCv67 + JYycKj8) << 32) | (Float.floatToRawIntBits(JYycKj7) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                                    JYycKj9 = f3022;
                                                    xg1ggp2 = xg1ggp;
                                                    list13 = list1122;
                                                    f2722 = f3122;
                                                    j10 = j622;
                                                    f2822 = 2.0f;
                                                    f2922 = 4.0f;
                                                    f2422 = 1000.0f;
                                                    lgdo9 = this;
                                                }
                                            }
                                            j622 = j10;
                                            f3022 = JYycKj9;
                                            xg1ggp = xg1ggp2;
                                            list1122 = list13;
                                            f3122 = f2722;
                                            JYycKj9 = f3022;
                                            xg1ggp2 = xg1ggp;
                                            list13 = list1122;
                                            f2722 = f3122;
                                            j10 = j622;
                                            f2822 = 2.0f;
                                            f2922 = 4.0f;
                                            f2422 = 1000.0f;
                                            lgdo9 = this;
                                        }
                                    }
                                    List list14 = list13;
                                    float f54 = f2722;
                                    if (!list14.isEmpty()) {
                                        long j12 = XcKdE5p6S.lfEweIeJ;
                                        Iterator it14 = list14.iterator();
                                        while (it14.hasNext()) {
                                            float f55 = (((xG1gGP) it14.next()).f6rOkeW / 1000.0f) * f54;
                                            float JYycKj13 = gH189hEdB.JYycKj(1.5f);
                                            GH189hEdB gH189hEdB2 = gH189hEdB;
                                            long j13 = j12;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB2, j13, (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f2522) & j8), JYycKj13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                            j12 = j13;
                                            float JYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                            float JYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                            OEaAD f6rOkeW1322 = Z4fwu.f6rOkeW();
                                            float f56 = JYycKj14 / 2.0f;
                                            f6rOkeW1322.AAWjF6fH(f55 - f56, f39);
                                            f6rOkeW1322.ADIKda(f56 + f55, f39);
                                            f6rOkeW1322.ADIKda(f55, JYycKj15);
                                            f6rOkeW1322.UgSSdblux();
                                            GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW1322, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                            gH189hEdB = gH189hEdB2;
                                        }
                                    }
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            f10 = JYycKj3;
                            a9wpCYS5.IlzY9q(NypfFTf33);
                            EffectDef_wUzRf.f6rOkeW(LyrUgTu222, (dLG4I) NypfFTf33, a9wpCYS5, 0);
                            a9wpCYS5.rGxYDgGQl();
                            a9wpCYS5.rGxYDgGQl();
                            UgSSdblux3 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                            NypfFTf34 = a9wpCYS5.NypfFTf();
                            if (NypfFTf34 != obj17) {
                            }
                            KeyflawUiKit.setTimelineViewportHeightPx(rdgezzxe2.HFMOOd6dn());
                            i54hsDt i54hsdt522 = i54hsdt2;
                            xxxBs8 K9OlLG22 = PoseTrack_fr1.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.ui.layout.MediaCodec_X5PRUel.l844Z(UgSSdblux3, (dLG4I) NypfFTf34)), i54hsdt522);
                            NypfFTf35 = a9wpCYS5.NypfFTf();
                            if (NypfFTf35 != obj17) {
                            }
                            xxxBs8 AAWjF6fH32 = MediaCodec_X5PRUel.AAWjF6fH(K9OlLG22, (dLG4I) NypfFTf35);
                            HFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(nxY6Wnl26) | a9wpCYS5.ADIKda(umloksz2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                            NypfFTf36 = a9wpCYS5.NypfFTf();
                            oeH2scV0n9 = oeH2scV0n8;
                            bcoboemnl34 = bcoboemnl12;
                            if (HFMOOd6dn7) {
                            }
                            bcoboemnl35 = bcoboemnl34;
                            NypfFTf36 = new PoseTrack_OXLWpvpDx(bcoboemnl62, nxY6Wnl26, bcoboemnl31, bcoboemnl35, umloksz2, oeH2scV0n9, bcoboemnl30);
                            bcoboemnl36 = bcoboemnl62;
                            umloksz3 = umloksz2;
                            oeH2scV0n10 = oeH2scV0n9;
                            a9wpCYS5.IlzY9q(NypfFTf36);
                            j7erpf13 = j7erpf12;
                            rHta768t = rHta768t2;
                            xxxBs8 f6rOkeW1322 = PoseTrack_xSvDYbMr.f6rOkeW(AAWjF6fH32, rHta768t, (PointerInputEventHandler) NypfFTf36);
                            bcOBOeMNL bcoboemnl6422 = nxY6Wnl16;
                            HFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl6422);
                            i54hsdt3 = i54hsdt522;
                            NypfFTf37 = a9wpCYS5.NypfFTf();
                            if (HFMOOd6dn8) {
                            }
                            f11 = LyrUgTu;
                            NypfFTf37 = new PoseTrack_qV9PEI7(bcoboemnl6422, 1);
                            a9wpCYS5.IlzY9q(NypfFTf37);
                            xxxBs8 f6rOkeW1422 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW1322, rHta768t, (PointerInputEventHandler) NypfFTf37);
                            Long valueOf1022 = Long.valueOf(j5);
                            Float valueOf1122 = Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31));
                            i16 = i14;
                            oeH2scV0n11 = oeH2scV0n10;
                            boolean HFMOOd6dn2222 = a9wpCYS5.HFMOOd6dn(oeH2scV0n10) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ADIKda(umloksz3) | a9wpCYS5.UgSSdblux(j5);
                            bcoboemnl37 = bcoboemnl6422;
                            dLG4I dlg4i1522 = dlg4i;
                            HFMOOd6dn9 = HFMOOd6dn2222 | a9wpCYS5.HFMOOd6dn(dlg4i1522);
                            NypfFTf38 = a9wpCYS5.NypfFTf();
                            if (HFMOOd6dn9) {
                            }
                            j4 = j5;
                            NypfFTf38 = new PoseTrack_y7uCuVbb(bcoboemnl36, oeH2scV0n11, i16, bcoboemnl30, bcoboemnl63, f10, j4, umloksz3, dlg4i1522);
                            oeH2scV0n12 = oeH2scV0n11;
                            i17 = i16;
                            a9wpCYS5.IlzY9q(NypfFTf38);
                            xxxBs8 whjgU722 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW1422, valueOf1022, valueOf1122, (PointerInputEventHandler) NypfFTf38);
                            BrWb7v ul9uLJUM1022 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                            hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr422 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH422 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, whjgU722);
                            OeH2scV0n f6rOkeW1522 = aeKBw8qF.f6rOkeW();
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1022 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM1022, a9wpCYS5, efpUr422);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, ADIKda1022);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH422);
                            xxxBs8 u7AVZt5222 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                            BrWb7v ul9uLJUM1122 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                            hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr522 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH522 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt5222);
                            OeH2scV0n f6rOkeW1622 = aeKBw8qF.f6rOkeW();
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1122 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM1122, a9wpCYS5, efpUr522);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS5, hashCode5, ADIKda1122);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH522);
                            ul9uLJUM4 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n12) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ul9uLJUM(YjE2wtb2);
                            NypfFTf39 = a9wpCYS5.NypfFTf();
                            if (ul9uLJUM4) {
                            }
                            f12 = Ads_f9;
                            f13 = f10;
                            f14 = YjE2wtb2;
                            NypfFTf39 = new Z7J1k(f14, f12, f13, oeH2scV0n12, i17, bcoboemnl30, 2);
                            a9wpCYS5.IlzY9q(NypfFTf39);
                            xxxBs8 AAWjF6fH222 = MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf39);
                            float f2322 = f11;
                            boolean ul9uLJUM1222 = a9wpCYS5.ul9uLJUM(f2322);
                            f15 = ul9uLJUM;
                            ul9uLJUM5 = ul9uLJUM1222 | a9wpCYS5.ul9uLJUM(f15);
                            NypfFTf40 = a9wpCYS5.NypfFTf();
                            if (!ul9uLJUM5) {
                            }
                            NypfFTf40 = new PoseTrack_XwVwXF(f2322, f15);
                            a9wpCYS5.IlzY9q(NypfFTf40);
                            BrWb7v brWb7v22 = (BrWb7v) NypfFTf40;
                            hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                            SLvc5Mh efpUr622 = a9wpCYS5.efpUr();
                            xxxBs8 hnbcH622 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, AAWjF6fH222);
                            OeH2scV0n f6rOkeW1722 = aeKBw8qF.f6rOkeW();
                            a9wpCYS5.WfEYtijf();
                            if (a9wpCYS5.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1222 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v22, a9wpCYS5, efpUr622);
                            if (!a9wpCYS5.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS5, hashCode6, ADIKda1222);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH622);
                            a9wpCYS5.rinpGNjq6(91875092);
                            arrayList10 = arrayList2;
                            size6 = arrayList10.size();
                            djrprtrj = djrprtrj2;
                            i18 = 0;
                            a9wpCYS2 = a9wpCYS5;
                            while (true) {
                                list8 = list2;
                                f16 = f15;
                                bcoboemnl38 = bcoboemnl10;
                                oeH2scV0n13 = oeH2scV0n12;
                                bcoboemnl39 = nxY6Wnl22;
                                bcoboemnl40 = nxY6Wnl15;
                                bcoboemnl41 = nxY6Wnl11;
                                bcoboemnl42 = nxY6Wnl8;
                                bcoboemnl43 = nxY6Wnl19;
                                if (i18 < size6) {
                                }
                                int i2422 = i18 + 1;
                                MnRVUi mnRVUi522 = (MnRVUi) arrayList10.get(i18);
                                int i2522 = size6;
                                a9wpCYS2.QsFrG(53368520, mnRVUi522.l844Z());
                                float f2422 = f14;
                                ArrayList arrayList1322 = arrayList10;
                                Object obj2022 = obj17;
                                Ag92vGOx1 ag92vGOx1322 = ag92vGOx1;
                                bcOBOeMNL bcoboemnl6522 = bcoboemnl28;
                                List[] listArr1422 = listArr11;
                                float f2522 = f6;
                                Set set1822 = set8;
                                int i2622 = i17;
                                bcOBOeMNL bcoboemnl6622 = bcoboemnl29;
                                bcOBOeMNL bcoboemnl6722 = bcoboemnl55;
                                Set set1922 = set7;
                                bcOBOeMNL bcoboemnl6822 = bcoboemnl37;
                                bcOBOeMNL bcoboemnl6922 = bcoboemnl33;
                                Set set2022 = set13;
                                float f2622 = UI_f7;
                                VflyhM vflyhM722 = vflyhM5;
                                dJrprtRJ djrprtrj322 = djrprtrj;
                                RIs4oPKOG rIs4oPKOG722 = rIs4oPKOG4;
                                LinkedHashMap linkedHashMap822 = linkedHashMap3;
                                PoseTrack_A9wpCYS a9wpCYS622 = a9wpCYS2;
                                dLG4I dlg4i1622 = dlg4i11;
                                Map map1422 = map9;
                                String str1022 = str6;
                                DataModel_ku1nCC8J ku1ncc8j422 = ku1ncc8j2;
                                bcOBOeMNL bcoboemnl7022 = bcoboemnl16;
                                bcOBOeMNL bcoboemnl7122 = bcoboemnl31;
                                bcOBOeMNL bcoboemnl7222 = bcoboemnl35;
                                float f2722 = f12;
                                bcOBOeMNL bcoboemnl7322 = bcoboemnl32;
                                float f2822 = f8;
                                RHta768t rHta768t322 = rHta768t;
                                Map map1522 = map8;
                                float f2922 = f13;
                                bcOBOeMNL bcoboemnl7422 = bcoboemnl21;
                                long j622 = j4;
                                TimelineKeyframeEngine.UgSSdblux(str1022, list8, set1922, bcoboemnl38, linkedHashMap822, bcoboemnl6522, rIs4oPKOG722, bcoboemnl6622, bcoboemnl39, map1522, dlg4i1622, map1422, set1822, set2022, hZG6iE99, bcoboemnl7022, bcoboemnl7422, map3, str2, bcoboemnl40, bcoboemnl41, bcoboemnl42, bcoboemnl6722, f2922, nxY6Wnl3, dlg4i4, nxY6Wnl2, i2622, nxY6Wnl4, f2522, bcoboemnl7122, map, set2, nxY6Wnl9, nxY6Wnl10, nxY6Wnl12, j622, nxY6Wnl6, nxY6Wnl5, bcoboemnl6922, bcoboemnl7222, f2722, oeH2scV0n13, f2822, bcoboemnl30, set3, set4, bcoboemnl6822, dlg4i5, bcoboemnl7322, bcoboemnl43, vflyhM722, ku1ncc8j422, f2622, f2422, i2, hZG6iE97, hZG6iE98, dlg4i8, dlg4i9, dlg4i6, hZG6iE95, hZG6iE96, nxY6Wnl13, mnRVUi522, a9wpCYS622);
                                set7 = set1922;
                                bcoboemnl29 = bcoboemnl6622;
                                dlg4i11 = dlg4i1622;
                                set8 = set1822;
                                f13 = f2922;
                                i17 = i2622;
                                j4 = j622;
                                bcoboemnl37 = bcoboemnl6822;
                                bcoboemnl32 = bcoboemnl7322;
                                ku1ncc8j2 = ku1ncc8j422;
                                UI_f7 = f2622;
                                f14 = f2422;
                                PoseTrack_A9wpCYS a9wpCYS722 = a9wpCYS622;
                                linkedHashMap3 = linkedHashMap822;
                                bcoboemnl28 = bcoboemnl6522;
                                f12 = f2722;
                                bcoboemnl35 = bcoboemnl7222;
                                bcoboemnl31 = bcoboemnl7122;
                                a9wpCYS722.rj2oTU();
                                str6 = str1022;
                                map9 = map1422;
                                bcoboemnl16 = bcoboemnl7022;
                                rIs4oPKOG4 = rIs4oPKOG722;
                                bcoboemnl21 = bcoboemnl7422;
                                bcoboemnl55 = bcoboemnl6722;
                                f6 = f2522;
                                f8 = f2822;
                                map8 = map1522;
                                oeH2scV0n12 = oeH2scV0n13;
                                i54hsdt3 = i54hsdt3;
                                j7erpf13 = j7erpf13;
                                i18 = i2422;
                                size6 = i2522;
                                djrprtrj = djrprtrj322;
                                f15 = f16;
                                rHta768t = rHta768t322;
                                de0c1i = de0c1i;
                                listArr11 = listArr1422;
                                obj17 = obj2022;
                                ag92vGOx1 = ag92vGOx1322;
                                vflyhM5 = vflyhM722;
                                hZG6iE99 = hZG6iE99;
                                bcoboemnl33 = bcoboemnl6922;
                                set13 = set2022;
                                arrayList10 = arrayList1322;
                                a9wpCYS2 = a9wpCYS722;
                            }
                            ArrayList arrayList1422 = arrayList10;
                            dJrprtRJ djrprtrj422 = djrprtrj;
                            Object obj2122 = obj17;
                            bcOBOeMNL bcoboemnl7522 = bcoboemnl39;
                            RHta768t rHta768t422 = rHta768t;
                            Ag92vGOx1 ag92vGOx1422 = ag92vGOx1;
                            bcOBOeMNL bcoboemnl7622 = bcoboemnl41;
                            HZG6iE9 hZG6iE91222 = hZG6iE99;
                            List list1122 = list8;
                            List[] listArr1522 = listArr11;
                            bcOBOeMNL bcoboemnl7722 = bcoboemnl16;
                            float f3022 = f6;
                            bcOBOeMNL bcoboemnl7822 = bcoboemnl55;
                            i54hsDt i54hsdt622 = i54hsdt3;
                            final de0C1i de0c1i422 = de0c1i;
                            RIs4oPKOG rIs4oPKOG822 = rIs4oPKOG4;
                            Map map1622 = map8;
                            Set set2122 = set13;
                            bcOBOeMNL bcoboemnl7922 = bcoboemnl38;
                            DataModel_j7erPF j7erpf2222 = j7erpf13;
                            a9wpCYS2.O6GpiiET();
                            if (njgezOm2 != null) {
                            }
                            a9wpCYS2.O6GpiiET();
                            a9wpCYS2.rGxYDgGQl();
                            a9wpCYS2.rGxYDgGQl();
                            float f3122 = 54.0f;
                            float f3222 = f16;
                            xxxBs8 pCMOplmOO422 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1422, PickWhipManager.getTimelineLeftGutterWidthDp()), f3222);
                            int i2822 = FLGa5.LyrUgTu;
                            whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO422, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                            BJ6if9D7 bJ6if9D742 = BJ6if9D7.f6rOkeW;
                            dJrprtRJ djrprtrj522 = djrprtrj422;
                            xxxBs8 xxxbs8222 = PickWhipManager.setupTimelineGutter(bJ6if9D742.f6rOkeW(whjgU5, djrprtrj522), i54hsdt622, arrayList1422, a9wpCYS2);
                            BrWb7v ul9uLJUM1322 = wu3fxQOM.ul9uLJUM(djrprtrj522, false);
                            hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr722 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH722 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs8222);
                            OeH2scV0n QVd7WzeM322 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                            if (a9wpCYS2.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1322 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM1322, a9wpCYS2, efpUr722);
                            if (!a9wpCYS2.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, ADIKda1322);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH722);
                            xxxBs8 l844Z422 = K1RHrz.l844Z(ag92vGOx1422);
                            BrWb7v ul9uLJUM1422 = wu3fxQOM.ul9uLJUM(djrprtrj522, false);
                            hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                            SLvc5Mh efpUr822 = a9wpCYS2.efpUr();
                            xxxBs8 hnbcH822 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z422);
                            OeH2scV0n f6rOkeW1822 = aeKBw8qF.f6rOkeW();
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1422 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM1422, a9wpCYS2, efpUr822);
                            if (!a9wpCYS2.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, ADIKda1422);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH822);
                            a9wpCYS2.rinpGNjq6(-134061114);
                            size7 = arrayList1422.size();
                            i19 = 0;
                            a9wpCYS3 = a9wpCYS2;
                            while (i19 < size7) {
                            }
                            float f3522 = f3122;
                            float f3622 = f3222;
                            BJ6if9D7 bJ6if9D7322 = bJ6if9D742;
                            dJrprtRJ djrprtrj722 = djrprtrj522;
                            final int i3022 = i17;
                            bcOBOeMNL bcoboemnl8822 = bcoboemnl7722;
                            RIs4oPKOG rIs4oPKOG1022 = rIs4oPKOG822;
                            bcOBOeMNL bcoboemnl8922 = bcoboemnl7522;
                            bcOBOeMNL bcoboemnl9022 = bcoboemnl7822;
                            bcOBOeMNL bcoboemnl9122 = bcoboemnl28;
                            bcOBOeMNL bcoboemnl9222 = bcoboemnl29;
                            Set set2322 = set7;
                            bcOBOeMNL bcoboemnl9322 = bcoboemnl21;
                            final float f3722 = f13;
                            final OeH2scV0n oeH2scV0n1722 = oeH2scV0n13;
                            LinkedHashMap linkedHashMap922 = linkedHashMap3;
                            i54hsDt i54hsdt822 = i54hsdt622;
                            a9wpCYS3.O6GpiiET();
                            a9wpCYS3.rGxYDgGQl();
                            a9wpCYS3.rGxYDgGQl();
                            xxxBs8 pCMOplmOO522 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx1422, f3522), f3622);
                            int i3122 = FLGa5.LyrUgTu;
                            whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO522, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                            xxxBs8 f6rOkeW1922 = bJ6if9D7322.f6rOkeW(whjgU6, DepthMeshTextureRenderer.yzolvGg);
                            BrWb7v ul9uLJUM1522 = wu3fxQOM.ul9uLJUM(djrprtrj722, false);
                            hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                            SLvc5Mh efpUr922 = a9wpCYS3.efpUr();
                            xxxBs8 hnbcH922 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW1922);
                            OeH2scV0n QVd7WzeM422 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS3);
                            if (a9wpCYS3.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda1522 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM1522, a9wpCYS3, efpUr922);
                            if (!a9wpCYS3.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS3, hashCode9, ADIKda1522);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH922);
                            UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx1422, 1.0f);
                            xxxBs8 pCMOplmOO622 = K1RHrz.pCMOplmOO(UgSSdblux4, f3622);
                            bcOBOeMNL bcoboemnl9422 = bcoboemnl25;
                            HFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG1022) | a9wpCYS3.HFMOOd6dn(bcoboemnl9122) | a9wpCYS3.HFMOOd6dn(bcoboemnl9222) | a9wpCYS3.ADIKda(listArr1522) | a9wpCYS3.HFMOOd6dn(i54hsdt822) | a9wpCYS3.HFMOOd6dn(bcoboemnl9022) | a9wpCYS3.HFMOOd6dn(bcoboemnl9422);
                            Object NypfFTf5122 = a9wpCYS3.NypfFTf();
                            if (HFMOOd6dn10) {
                            }
                            ag92vGOx12 = ag92vGOx1422;
                            set14 = set2322;
                            wzpfXCJ = this;
                            NypfFTf5122 = new PoseTrack_fuwnNdoA(rIs4oPKOG1022, listArr1522, i54hsdt822, bcoboemnl9122, bcoboemnl9222, bcoboemnl9322, j7erpf2222, j7erpf9, j7erpf5, bcoboemnl17, bcoboemnl8822, bcoboemnl9022, bcoboemnl9422);
                            rIs4oPKOG5 = rIs4oPKOG1022;
                            bcoboemnl44 = bcoboemnl9122;
                            bcoboemnl45 = bcoboemnl9222;
                            bcoboemnl9322 = bcoboemnl9322;
                            bcoboemnl46 = bcoboemnl8822;
                            a9wpCYS3.IlzY9q(NypfFTf5122);
                            xxxBs8 f6rOkeW20222 = PoseTrack_xSvDYbMr.f6rOkeW(pCMOplmOO622, rIs4oPKOG5, (PointerInputEventHandler) NypfFTf5122);
                            BrWb7v ul9uLJUM16222 = wu3fxQOM.ul9uLJUM(djrprtrj722, false);
                            hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                            SLvc5Mh efpUr10222 = a9wpCYS3.efpUr();
                            xxxBs8 hnbcH10222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW20222);
                            OeH2scV0n f6rOkeW21222 = aeKBw8qF.f6rOkeW();
                            a9wpCYS3.WfEYtijf();
                            if (a9wpCYS3.JDp16()) {
                            }
                            PoseTrack_B4nhmkOZi ADIKda16222 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM16222, a9wpCYS3, efpUr10222);
                            if (!a9wpCYS3.JDp16()) {
                            }
                            v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS3, hashCode10, ADIKda16222);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH10222);
                            a9wpCYS3.rinpGNjq6(-1954085153);
                            size8 = arrayList1422.size();
                            i20 = 0;
                            a9wpCYS4 = a9wpCYS3;
                            while (i20 < size8) {
                            }
                            obj16 = obj15;
                            a9wpCYS4.O6GpiiET();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            xxxBs8 l844Z5222 = K1RHrz.l844Z(ag92vGOx12);
                            NypfFTf41 = a9wpCYS4.NypfFTf();
                            if (NypfFTf41 == obj16) {
                            }
                            xxxBs8 f6rOkeW22222 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z5222, (dLG4I) NypfFTf41);
                            boolean HFMOOd6dn23222 = a9wpCYS4.HFMOOd6dn(oeH2scV0n1722) | a9wpCYS4.l844Z(i3022) | a9wpCYS4.HFMOOd6dn(de0c1i422) | a9wpCYS4.ADIKda(wfzqu2);
                            final OeH2scV0n oeH2scV0n18222 = oeH2scV0n5;
                            HFMOOd6dn11 = HFMOOd6dn23222 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18222) | a9wpCYS4.ul9uLJUM(f3722);
                            NypfFTf42 = a9wpCYS4.NypfFTf();
                            if (!HFMOOd6dn11) {
                            }
                            NypfFTf42 = new dLG4I() { // from class: aihgf
                                @Override // defpackage.dLG4I
                                public final Object invoke(Object obj22) {
                                    long j7;
                                    long j8;
                                    ytMFren3v ytmfren3v;
                                    QM13DLl5f qM13DLl5f;
                                    GH189hEdB gH189hEdB = (GH189hEdB) obj22;
                                    gH189hEdB.getClass();
                                    float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                    OeH2scV0n oeH2scV0n19 = OeH2scV0n.this;
                                    long longValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                    xG1gGP xg1ggp = (xG1gGP) de0c1i422.getValue();
                                    int i32 = i3022;
                                    Analytics_xm rDKpR1 = TimelineKeyframeEngine.rDKpR1(i32, longValue4);
                                    String str11 = (String) rDKpR1.AAWjF6fH;
                                    Set set24 = (Set) rDKpR1.QVd7WzeM;
                                    long j9 = xg1ggp != null ? XcKdE5p6S.lfEweIeJ : XcKdE5p6S.LjzdkTaiR;
                                    long j10 = XcKdE5p6S.QVd7WzeM;
                                    float JYycKj5 = gH189hEdB.JYycKj(6.0f);
                                    float JYycKj6 = gH189hEdB.JYycKj(6.0f);
                                    float JYycKj7 = gH189hEdB.JYycKj(4.0f);
                                    float JYycKj8 = gH189hEdB.JYycKj(4.0f);
                                    wfZqu wfzqu3 = wfzqu2;
                                    QM13DLl5f qM13DLl5f2 = null;
                                    if (xg1ggp != null) {
                                        xG1gGP xg1ggp2 = !FrFCZD.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                        if (xg1ggp2 != null) {
                                            qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                        }
                                    }
                                    float length = str11.length();
                                    float f38 = wfzqu3.ul9uLJUM;
                                    QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                    float f39 = wfzqu3.l844Z;
                                    long j11 = qM13DLl5f3.ezDzCv6;
                                    float size9 = (JYycKj5 * 2.0f) + (length * f38) + (((int) (j11 >> 32)) * set24.size());
                                    if (xg1ggp != null) {
                                        size9 += JYycKj6 + JYycKj7;
                                    }
                                    if (qM13DLl5f2 != null) {
                                        size9 += gH189hEdB.JYycKj(1.0f) + (JYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                    }
                                    float JYycKj9 = gH189hEdB.JYycKj(4.0f) + f39;
                                    float JYycKj10 = gH189hEdB.JYycKj(1.5f);
                                    float JYycKj11 = gH189hEdB.JYycKj(1.5f);
                                    float JYycKj12 = gH189hEdB.JYycKj(4.0f);
                                    float f40 = JYycKj10 + JYycKj9;
                                    long j12 = j9;
                                    QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    Set set25 = set24;
                                    QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(f40) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj10 - JYycKj11) & 4294967295L) | (Float.floatToRawIntBits(r30 - JYycKj11) << 32);
                                    float f41 = JYycKj11 * 2.0f;
                                    float f42 = (JYycKj9 / 2.0f) + JYycKj11;
                                    GH189hEdB.u7AVZt5(gH189hEdB, j10, floatToRawIntBits, (Float.floatToRawIntBits(r27 + f41) << 32) | (Float.floatToRawIntBits(f41 + JYycKj9) & 4294967295L), (Float.floatToRawIntBits(f42) & 4294967295L) | (Float.floatToRawIntBits(f42) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                    GH189hEdB.u7AVZt5(gH189hEdB, j12, (Float.floatToRawIntBits(JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(r30) << 32), (Float.floatToRawIntBits(JYycKj9) & 4294967295L) | (Float.floatToRawIntBits(r27) << 32), (Float.floatToRawIntBits(r36) & 4294967295L) | (Float.floatToRawIntBits(r36) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                    OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                                    float f43 = f40 - 0.5f;
                                    f6rOkeW23.AAWjF6fH(intBitsToFloat - JYycKj12, f43);
                                    f6rOkeW23.ADIKda(intBitsToFloat + JYycKj12, f43);
                                    f6rOkeW23.ADIKda(intBitsToFloat, f40 + JYycKj12);
                                    f6rOkeW23.UgSSdblux();
                                    GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW23, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                    long resolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                    float f44 = (intBitsToFloat - (size9 / 2.0f)) + JYycKj5;
                                    if (xg1ggp != null) {
                                        float JYycKj13 = gH189hEdB.JYycKj(8.0f);
                                        float nccOKIk2y = v9PYFr2V.nccOKIk2y(JYycKj9, JYycKj13, 2.0f, JYycKj10);
                                        OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                                        f6rOkeW24.AAWjF6fH(f44, nccOKIk2y);
                                        float f45 = f44 + JYycKj6;
                                        f6rOkeW24.ADIKda(f45, nccOKIk2y);
                                        float f46 = nccOKIk2y + JYycKj13;
                                        f6rOkeW24.ADIKda(f45, f46);
                                        f6rOkeW24.ADIKda((JYycKj6 / 2.0f) + f44, (0.72f * JYycKj13) + nccOKIk2y);
                                        f6rOkeW24.ADIKda(f44, f46);
                                        f6rOkeW24.UgSSdblux();
                                        j7 = resolveContrastComposeColor;
                                        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW24, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                        f44 = JYycKj6 + JYycKj7 + f44;
                                    } else {
                                        j7 = resolveContrastComposeColor;
                                    }
                                    float f47 = f44;
                                    ytMFren3v ytmfren3v2 = ytMFren3v.f6rOkeW;
                                    if (qM13DLl5f4 != null) {
                                        long j13 = qM13DLl5f4.ezDzCv6;
                                        gH189hEdB = gH189hEdB;
                                        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f4, j7, (Float.floatToRawIntBits(v9PYFr2V.nccOKIk2y(JYycKj9, (int) (j13 & 4294967295L), 2.0f, JYycKj10)) & 4294967295L) | (Float.floatToRawIntBits(f47) << 32), TimelineKeyframeEngine.ezDzCv6, ytmfren3v2, 0, 184);
                                        long j14 = j7;
                                        ytmfren3v = ytmfren3v2;
                                        float JYycKj14 = gH189hEdB.JYycKj(3.5f);
                                        j8 = j14;
                                        GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(j14, 0.35f), (Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj14) & 4294967295L), (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f)) << 32) | (Float.floatToRawIntBits(JYycKj9 - (JYycKj14 * 2.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        f47 = f47 + ((int) (j13 >> 32)) + JYycKj8 + gH189hEdB.JYycKj(1.0f) + JYycKj8;
                                    } else {
                                        j8 = j7;
                                        ytmfren3v = ytmfren3v2;
                                    }
                                    float nccOKIk2y2 = v9PYFr2V.nccOKIk2y(JYycKj9, f39, 2.0f, JYycKj10);
                                    int i33 = 0;
                                    int i34 = 0;
                                    while (i33 < str11.length()) {
                                        int i35 = i34 + 1;
                                        QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                        long floatToRawIntBits2 = Float.floatToRawIntBits(((f38 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + f47);
                                        ytMFren3v ytmfren3v3 = ytmfren3v;
                                        long j15 = j8;
                                        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f6, j15, (floatToRawIntBits2 << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                        f47 += f38;
                                        Set set26 = set25;
                                        if (set26.contains(Integer.valueOf(i34))) {
                                            qM13DLl5f = qM13DLl5f5;
                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, j15, (Float.floatToRawIntBits(f47) << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                            f47 += (int) (j11 >> 32);
                                        } else {
                                            qM13DLl5f = qM13DLl5f5;
                                        }
                                        i33++;
                                        qM13DLl5f5 = qM13DLl5f;
                                        j8 = j15;
                                        set25 = set26;
                                        i34 = i35;
                                        ytmfren3v = ytmfren3v3;
                                    }
                                    if (((Long) oeH2scV0n18222.f6rOkeW()) != null) {
                                        float longValue5 = (((r0.longValue() - TimelineKeyframeEngine.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl30)) / 1000.0f) * f3722) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                        float JYycKj15 = gH189hEdB.JYycKj(7.0f);
                                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj15;
                                        if (intBitsToFloat2 < JYycKj15) {
                                            intBitsToFloat2 = JYycKj15;
                                        }
                                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(longValue5, JYycKj15, intBitsToFloat2);
                                        long j16 = XcKdE5p6S.IexGxNR;
                                        GH189hEdB gH189hEdB2 = gH189hEdB;
                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, j16, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                        float JYycKj16 = gH189hEdB2.JYycKj(5.0f);
                                        OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                                        if (longValue5 < JYycKj15) {
                                            f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                            f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                            f6rOkeW25.ADIKda(j8bBm6Bc - JYycKj16, JYycKj16);
                                        } else if (longValue5 > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj15) {
                                            f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                            f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                            f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, JYycKj16);
                                        } else {
                                            f6rOkeW25.AAWjF6fH(j8bBm6Bc - JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                            f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                            f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 1.4f);
                                        }
                                        f6rOkeW25.UgSSdblux();
                                        GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW25, j16, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                    }
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(NypfFTf42);
                            EffectDef_wUzRf.f6rOkeW(f6rOkeW22222, (dLG4I) NypfFTf42, a9wpCYS4, 6);
                            return rHta768t422;
                        }
                    }
                    f5 = 400.0f;
                    bcOBOeMNL nxY6Wnl262 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f5), a9wpCYS5);
                    bcOBOeMNL bcoboemnl612 = bcoboemnl11;
                    float ul9uLJUM62 = TimelineKeyframeEngine.ul9uLJUM(bcoboemnl612);
                    if (ul9uLJUM62 <= f5) {
                    }
                    Float valueOf92 = Float.valueOf(f5);
                    ul9uLJUM2 = a9wpCYS5.ul9uLJUM(f5);
                    DataModel_j7erPF j7erpf212 = j7erpf11;
                    NypfFTf23 = a9wpCYS5.NypfFTf();
                    if (ul9uLJUM2) {
                    }
                    i54hsdt2 = i54hsdt;
                    rdgezzxe2 = rdgezzxe;
                    NypfFTf23 = new f65mcqRT(f5, bcoboemnl612, null, 2);
                    a9wpCYS5.IlzY9q(NypfFTf23);
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS5, (HZG6iE9) NypfFTf23, valueOf92);
                    final float JYycKj32 = rIs4oPKOG3.JYycKj(f18);
                    float LyrUgTu3 = TimelineKeyframeEngine.LyrUgTu(max, f18);
                    float wZgCypW3 = TimelineKeyframeEngine.wZgCypW(max, JYycKj32);
                    float JYycKj42 = rIs4oPKOG3.JYycKj(ezDzCv63);
                    float f192 = JYycKj42 * 2.0f;
                    float YjE2wtb22 = EffectDef_p54LN8d.YjE2wtb2(wZgCypW3 - f192, TimelineKeyframeEngine.ezDzCv6) / 2.0f;
                    NypfFTf24 = a9wpCYS5.NypfFTf();
                    if (NypfFTf24 != obj17) {
                    }
                    bcoboemnl30 = (bcOBOeMNL) NypfFTf24;
                    NypfFTf25 = a9wpCYS5.NypfFTf();
                    if (NypfFTf25 == obj17) {
                    }
                    bcOBOeMNL bcoboemnl622 = (bcOBOeMNL) NypfFTf25;
                    NypfFTf26 = a9wpCYS5.NypfFTf();
                    if (NypfFTf26 == obj17) {
                    }
                    umloksz = (umLoksz) NypfFTf26;
                    NypfFTf27 = a9wpCYS5.NypfFTf();
                    if (NypfFTf27 == obj17) {
                    }
                    bcOBOeMNL bcoboemnl632 = (bcOBOeMNL) NypfFTf27;
                    float f202 = f192;
                    bcoboemnl31 = bcoboemnl612;
                    i11 = (int) (j5 / 1000);
                    l844Z = a9wpCYS5.l844Z(i11) | a9wpCYS5.HFMOOd6dn(kYyJL6z);
                    NypfFTf28 = a9wpCYS5.NypfFTf();
                    f6 = f18;
                    if (l844Z) {
                    }
                    k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(8), ZSYDwg6.yzolvGg, null, null, null, 0L, 0, 0L, null, 16777208);
                    yLL1s yll1s2 = new yLL1s(0, i11);
                    UI_f7 = ezDzCv63;
                    arrayList9 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
                    it5 = yll1s2.iterator();
                    while (true) {
                        vga4y9fVar = (vga4y9f) it5;
                        if (vga4y9fVar.hasNext()) {
                        }
                        arrayList9.add(VflyhM.f6rOkeW(kYyJL6z, String.valueOf(vga4y9fVar.nextInt()), k9asaxlaz, 0L, 1020));
                    }
                    vflyhM = kYyJL6z;
                    a9wpCYS5.IlzY9q(arrayList9);
                    NypfFTf28 = arrayList9;
                    list4 = (List) NypfFTf28;
                    ArrayList arrayList112 = new ArrayList();
                    list5 = list;
                    it6 = list5.iterator();
                    while (it6.hasNext()) {
                    }
                    f8 = f202;
                    List bZnQgG2 = BVWVeKmIb.bZnQgG(arrayList112);
                    HFMOOd6dn3 = a9wpCYS5.HFMOOd6dn(bZnQgG2) | a9wpCYS5.HFMOOd6dn(vflyhM);
                    vflyhM2 = vflyhM;
                    Object NypfFTf502 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn3) {
                    }
                    long ADIKda62 = XcKdE5p6S.ADIKda();
                    long kYyJL6z22 = EffectDef_swMCD5Wa.kYyJL6z(8);
                    ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                    k9aSAXlAz k9asaxlaz22 = new k9aSAXlAz(ADIKda62, kYyJL6z22, EffectDef_ts0.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                    umloksz2 = umloksz;
                    LinkedHashMap linkedHashMap52 = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(bZnQgG2, 10)), 16));
                    it7 = bZnQgG2.iterator();
                    while (it7.hasNext()) {
                    }
                    list6 = list4;
                    vflyhM3 = vflyhM2;
                    a9wpCYS5.IlzY9q(linkedHashMap52);
                    obj14 = linkedHashMap52;
                    map6 = (Map) obj14;
                    HFMOOd6dn4 = a9wpCYS5.HFMOOd6dn(bZnQgG2) | a9wpCYS5.HFMOOd6dn(vflyhM3) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG3);
                    NypfFTf29 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn4) {
                    }
                    k9aSAXlAz k9asaxlaz32 = new k9aSAXlAz(XcKdE5p6S.ADIKda(), EffectDef_swMCD5Wa.kYyJL6z(9), ZSYDwg6.wZgCypW, null, null, null, 0L, 0, 0L, null, 16777208);
                    k9aSAXlAz k9asaxlaz42 = new k9aSAXlAz(XcKdE5p6S.ADIKda(), EffectDef_swMCD5Wa.kYyJL6z(9), EffectDef_ts0.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                    int tbvUv2 = rIs4oPKOG3.tbvUv(110.0f);
                    vflyhM4 = vflyhM3;
                    rIs4oPKOG4 = rIs4oPKOG3;
                    nAWvZYE nawvzye2 = new nAWvZYE('0', '9');
                    map7 = map6;
                    ArrayList arrayList122 = new ArrayList(vughN.nRQYckxJL(nawvzye2, 10));
                    it8 = nawvzye2.iterator();
                    while (((OO6ss) it8).hasNext()) {
                    }
                    QM13DLl5f f6rOkeW62 = VflyhM.f6rOkeW(vflyhM4, ":", k9asaxlaz32, 0L, 1020);
                    LinkedHashMap linkedHashMap62 = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(bZnQgG2, 10)), 16));
                    it9 = bZnQgG2.iterator();
                    while (it9.hasNext()) {
                    }
                    i12 = i11;
                    Object wfzqu3 = new wfZqu(arrayList122, f6rOkeW62, linkedHashMap62);
                    a9wpCYS5.IlzY9q(wfzqu3);
                    NypfFTf29 = wfzqu3;
                    final wfZqu wfzqu22 = (wfZqu) NypfFTf29;
                    boolean HFMOOd6dn192 = a9wpCYS5.HFMOOd6dn(list5);
                    i13 = i;
                    l844Z2 = HFMOOd6dn192 | a9wpCYS5.l844Z(i13);
                    NypfFTf30 = a9wpCYS5.NypfFTf();
                    oeH2scV0n7 = oeH2scV0n;
                    if (!l844Z2) {
                    }
                    NypfFTf30 = EffectDef_lpDEzQ097.rj2oTU(new tnOsXP9a(i13, oeH2scV0n7, list5, 0));
                    a9wpCYS5.IlzY9q(NypfFTf30);
                    de0C1i de0c1i22 = (de0C1i) NypfFTf30;
                    DataModel_ku1nCC8J ku1ncc8j32 = ku1ncc8j;
                    size5 = ku1ncc8j32.size();
                    Set set152 = set;
                    ku1ncc8j2 = ku1ncc8j32;
                    LinkedHashMap linkedHashMap72 = linkedHashMap2;
                    Map map122 = map2;
                    dLG4I dlg4i132 = dlg4i7;
                    Map map132 = map4;
                    Set set162 = set5;
                    Set set172 = set6;
                    HZG6iE9 hZG6iE9112 = hZG6iE93;
                    if (size5 >= 2) {
                    }
                    set7 = set152;
                    de0c1i = de0c1i22;
                    linkedHashMap3 = linkedHashMap72;
                    vflyhM5 = vflyhM4;
                    map8 = map122;
                    dlg4i11 = dlg4i132;
                    map9 = map132;
                    set8 = set162;
                    set9 = set172;
                    hZG6iE99 = hZG6iE9112;
                    njgezOm = null;
                    bcOBOeMNL nxY6Wnl27222 = EffectDef_lpDEzQ097.nxY6Wnl(njgezOm, a9wpCYS5);
                    bcOBOeMNL wZgCypW2222 = EffectDef_lpDEzQ097.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                    K77fg k77fg222 = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                    ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    njgezOm2 = njgezOm;
                    xxxBs8 l844Z3222 = K1RHrz.l844Z(ag92vGOx1);
                    bcoboemnl32 = nxY6Wnl27222;
                    bcoboemnl33 = wZgCypW2222;
                    set13 = set9;
                    uTZMx f6rOkeW10222 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS5, 0);
                    hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr1122 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH1122 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, l844Z3222);
                    OeH2scV0n QVd7WzeM2222 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS5);
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO3222 = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, f6rOkeW10222, a9wpCYS5, efpUr1122);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS5, hashCode, pCMOplmOO3222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH1122);
                    UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(UgSSdblux2, 20.0f), XcKdE5p6S.ADIKda(), EffectDef_vg0.l844Z);
                    Object[] objArr222 = {list5, Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31)), Long.valueOf(j5)};
                    boolean ADIKda7222 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(JYycKj42) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(JYycKj32);
                    dLG4I dlg4i14222 = dlg4i2;
                    HFMOOd6dn5 = ADIKda7222 | a9wpCYS5.HFMOOd6dn(dlg4i14222);
                    NypfFTf31 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn5) {
                    }
                    NypfFTf31 = new PoseTrack_Dt9EQlL(dlg4i14222, list5, JYycKj32, JYycKj42, oeH2scV0n7, i13, bcoboemnl30);
                    list7 = list5;
                    Ads_f9 = JYycKj42;
                    oeH2scV0n8 = oeH2scV0n7;
                    i14 = i13;
                    a9wpCYS5.IlzY9q(NypfFTf31);
                    xxxBs8 ezDzCv65222 = PoseTrack_xSvDYbMr.ezDzCv6(whjgU4, objArr222, (PointerInputEventHandler) NypfFTf31);
                    BrWb7v ul9uLJUM8222 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr2222 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH2222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, ezDzCv65222);
                    OeH2scV0n f6rOkeW11222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda8222 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM8222, a9wpCYS5, efpUr2222);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, ADIKda8222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH2222);
                    xxxBs8 u7AVZt5322 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                    BrWb7v ul9uLJUM9222 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr3222 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH3222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt5322);
                    OeH2scV0n f6rOkeW12222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda9222 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM9222, a9wpCYS5, efpUr3222);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, ADIKda9222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH3222);
                    ul9uLJUM3 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(JYycKj32) | a9wpCYS5.ul9uLJUM(YjE2wtb22);
                    NypfFTf32 = a9wpCYS5.NypfFTf();
                    if (!ul9uLJUM3) {
                    }
                    NypfFTf32 = new Z7J1k(YjE2wtb22, Ads_f9, JYycKj32, oeH2scV0n8, i14, bcoboemnl30, 1);
                    a9wpCYS5.IlzY9q(NypfFTf32);
                    ezDzCv62 = K1RHrz.ezDzCv6(MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf32), 1.0f);
                    xxxBs8 LyrUgTu2222 = K1RHrz.LyrUgTu(ezDzCv62, LyrUgTu3);
                    final OeH2scV0n oeH2scV0n14222 = oeH2scV0n2;
                    boolean HFMOOd6dn20222 = a9wpCYS5.HFMOOd6dn(oeH2scV0n14222) | a9wpCYS5.ul9uLJUM(JYycKj32);
                    final OeH2scV0n oeH2scV0n15222 = oeH2scV0n3;
                    boolean HFMOOd6dn21222 = HFMOOd6dn20222 | a9wpCYS5.HFMOOd6dn(oeH2scV0n15222);
                    final OeH2scV0n oeH2scV0n16222 = oeH2scV0n4;
                    HFMOOd6dn6 = HFMOOd6dn21222 | a9wpCYS5.HFMOOd6dn(oeH2scV0n16222) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i) | a9wpCYS5.ADIKda(map7);
                    NypfFTf33 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn6) {
                    }
                    final List list9222 = list7;
                    final int i22222 = i14;
                    final int i23222 = i12;
                    final List list10222 = list6;
                    NypfFTf33 = new dLG4I() { // from class: lGdo9
                        /* JADX WARN: Removed duplicated region for block: B:60:0x035d A[LOOP:1: B:40:0x0217->B:60:0x035d, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x0374 A[EDGE_INSN: B:61:0x0374->B:62:0x0374 BREAK  A[LOOP:1: B:40:0x0217->B:60:0x035d], SYNTHETIC] */
                        @Override // defpackage.dLG4I
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj20222) {
                            boolean z9;
                            float f23222;
                            float f24222;
                            float f25222;
                            float f26222;
                            float f27222;
                            float f28222;
                            float f29222;
                            long j6222;
                            float f30222;
                            xG1gGP xg1ggp;
                            List list11222;
                            float f31222;
                            int i24222;
                            int i25222;
                            lGdo9 lgdo9 = this;
                            GH189hEdB gH189hEdB = (GH189hEdB) obj20222;
                            gH189hEdB.getClass();
                            long j7 = 4294967295L;
                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                            List<wGMl1V> list122 = (List) OeH2scV0n.this.f6rOkeW();
                            boolean isEmpty = list122.isEmpty();
                            float f32222 = JYycKj32;
                            float f332 = 3.0f;
                            float f342 = 1000.0f;
                            float f35222 = TimelineKeyframeEngine.ezDzCv6;
                            if (!isEmpty) {
                                float JYycKj5 = gH189hEdB.JYycKj(3.0f);
                                for (wGMl1V wgml1v : list122) {
                                    float f36222 = (wgml1v.ADIKda / f342) * f32222;
                                    float f37222 = (wgml1v.AAWjF6fH / f342) * f32222;
                                    long resolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                    long floatToRawIntBits = (Float.floatToRawIntBits(f35222) & j7) | (Float.floatToRawIntBits(f36222) << 32);
                                    float f38 = f37222 - f36222;
                                    if (f38 < 1.0f) {
                                        f38 = 1.0f;
                                    }
                                    GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor, floatToRawIntBits, (Float.floatToRawIntBits(f38) << 32) | (Float.floatToRawIntBits(JYycKj5) & j7), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    f332 = 3.0f;
                                    f342 = 1000.0f;
                                    f35222 = 0.0f;
                                    j7 = j7;
                                }
                            }
                            float f39 = f35222;
                            long j8 = j7;
                            float f40 = f332;
                            float f41 = f342;
                            wGMl1V wgml1v2 = (wGMl1V) oeH2scV0n15222.f6rOkeW();
                            if (wgml1v2 != null) {
                                long j9 = wgml1v2.AAWjF6fH;
                                float f42 = (wgml1v2.ADIKda / f41) * f32222;
                                float f43 = (j9 / f41) * f32222;
                                float f44 = f43 - f42;
                                if (f44 < 1.0f) {
                                    f44 = 1.0f;
                                }
                                long resolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(XcKdE5p6S.LjzdkTaiR);
                                f24222 = f41;
                                f25222 = intBitsToFloat;
                                z9 = 1065353216;
                                f23222 = f40;
                                gH189hEdB = gH189hEdB;
                                f26222 = 2.0f;
                                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(resolveSliderAccentComposeColor2, 0.18f), (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f25222) & j8) | (Float.floatToRawIntBits(f44) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                float JYycKj6 = gH189hEdB.JYycKj(2.0f);
                                GH189hEdB.IexGxNR(gH189hEdB, resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f39) & j8) | (Float.floatToRawIntBits(f42) << 32), (Float.floatToRawIntBits(f25222) & j8) | (Float.floatToRawIntBits(JYycKj6) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                Long l = (Long) oeH2scV0n16222.f6rOkeW();
                                Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                if (l2 != null) {
                                    float max2 = Math.max(f42, (l2.longValue() / f24222) * f32222);
                                    long ezDzCv66 = FLGa5.ezDzCv6(XcKdE5p6S.JDp16, 0.22f);
                                    long floatToRawIntBits2 = (Float.floatToRawIntBits(max2) << 32) | (Float.floatToRawIntBits(f39) & j8);
                                    float f45 = f43 - max2;
                                    if (f45 < 1.0f) {
                                        f45 = 1.0f;
                                    }
                                    GH189hEdB.IexGxNR(gH189hEdB, ezDzCv66, floatToRawIntBits2, (Float.floatToRawIntBits(f45) << 32) | (Float.floatToRawIntBits(f25222) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                }
                                GH189hEdB.IexGxNR(gH189hEdB, l2 != null ? XcKdE5p6S.JDp16 : resolveSliderAccentComposeColor2, (Float.floatToRawIntBits(f43 - JYycKj6) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(JYycKj6) << 32) | (Float.floatToRawIntBits(f25222) & j8), TimelineKeyframeEngine.ezDzCv6, null, 120);
                            } else {
                                z9 = 1065353216;
                                f23222 = f40;
                                f24222 = f41;
                                f25222 = intBitsToFloat;
                                f26222 = 2.0f;
                            }
                            float f46 = f32222;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rGxYDgGQl, (Float.floatToRawIntBits(f39) << 32) | (Float.floatToRawIntBits(f25222) & j8), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(f25222) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            int i26222 = i22222;
                            int i272 = 1;
                            float f47 = f46 / (i26222 < 1 ? 1 : i26222);
                            int i28222 = 0;
                            boolean z10 = f47 >= f23222;
                            int i292 = i23222;
                            if (i292 < 1 || i292 < 0) {
                                f27222 = f46;
                                f28222 = f26222;
                                f29222 = 4.0f;
                            } else {
                                while (true) {
                                    float f48 = i28222 * f46;
                                    int i30222 = i272;
                                    int i31222 = i28222;
                                    int i32 = i26222;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f25222) & j8), (Float.floatToRawIntBits(f48) << 32) | (Float.floatToRawIntBits(f25222 - gH189hEdB.JYycKj(6.0f)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, (QM13DLl5f) list10222.get(i31222), 0L, (Float.floatToRawIntBits(f48 - (((int) (r2.ezDzCv6 >> 32)) / 2)) << 32) | (Float.floatToRawIntBits(gH189hEdB.JYycKj(f26222)) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                    int i33 = i292;
                                    if (i31222 < i33) {
                                        if (!z10) {
                                            f27222 = f46;
                                            f28222 = f26222;
                                            f29222 = 4.0f;
                                            i24222 = i33;
                                            float f49 = f27222 / 4.0f;
                                            int i34 = i30222;
                                            while (i34 < 4) {
                                                float f50 = (i34 * f49) + f48;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.rj2oTU, (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f25222) & j8), (Float.floatToRawIntBits(f50) << 32) | (Float.floatToRawIntBits(f25222 - gH189hEdB.JYycKj(f23222)) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                i34++;
                                                f23222 = 3.0f;
                                            }
                                            if (i31222 != i24222) {
                                                break;
                                            }
                                            i28222 = i31222 + 1;
                                            i292 = i24222;
                                            i272 = i30222;
                                            f46 = f27222;
                                            i26222 = i32;
                                            f23222 = 3.0f;
                                            f26222 = f28222;
                                        } else {
                                            int i35 = i30222;
                                            while (true) {
                                                i25222 = i32;
                                                if (i35 >= i25222) {
                                                    break;
                                                }
                                                float f51 = (i35 * f47) + f48;
                                                int i36 = i33;
                                                int i37 = i35;
                                                i32 = i25222;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f25222) & j8), (Float.floatToRawIntBits(f51) << 32) | (Float.floatToRawIntBits(f25222 - (i35 % (i25222 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f))) & j8), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                                i35 = i37 + 1;
                                                i33 = i36;
                                                f46 = f46;
                                                f26222 = f26222;
                                            }
                                            i32 = i25222;
                                        }
                                    }
                                    f27222 = f46;
                                    f28222 = f26222;
                                    f29222 = 4.0f;
                                    i24222 = i33;
                                    if (i31222 != i24222) {
                                    }
                                }
                            }
                            List list13 = list9222;
                            if (!list13.isEmpty()) {
                                List<xG1gGP> pKfbhz1 = BVWVeKmIb.pKfbhz1(list13, new hmdnWs(3));
                                long j10 = XcKdE5p6S.lfEweIeJ;
                                float JYycKj7 = gH189hEdB.JYycKj(f29222);
                                float JYycKj8 = gH189hEdB.JYycKj(3.0f);
                                float JYycKj9 = (gH189hEdB.JYycKj(12.0f) / f28222) - gH189hEdB.JYycKj(1.0f);
                                xG1gGP xg1ggp2 = (xG1gGP) de0c1i.getValue();
                                for (xG1gGP xg1ggp3 : pKfbhz1) {
                                    if (!EffectDef_kpF3wsvz.efpUr(xg1ggp3, xg1ggp2)) {
                                        QM13DLl5f qM13DLl5f = (QM13DLl5f) map7.get(xg1ggp3.whjgU);
                                        if (qM13DLl5f != null) {
                                            long j11 = qM13DLl5f.ezDzCv6;
                                            float f52 = f27222;
                                            float ezDzCv67 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f24222, f52, JYycKj9);
                                            float f53 = (int) (j11 >> 32);
                                            float JYycKj10 = JYycKj7 - gH189hEdB.JYycKj(f28222);
                                            float JYycKj11 = gH189hEdB.JYycKj(f29222) + ((int) (j11 & j8));
                                            list11222 = list13;
                                            float JYycKj12 = gH189hEdB.JYycKj(2.0f);
                                            long floatToRawIntBits3 = (Float.floatToRawIntBits(JYycKj12) << 32) | (Float.floatToRawIntBits(JYycKj12) & j8);
                                            f31222 = f52;
                                            xg1ggp = xg1ggp2;
                                            f30222 = JYycKj9;
                                            gH189hEdB = gH189hEdB;
                                            GH189hEdB.u7AVZt5(gH189hEdB, j10, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(JYycKj11) & j8) | (Float.floatToRawIntBits((JYycKj8 * 2.0f) + f53) << 32), floatToRawIntBits3, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                            j6222 = j10;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.QVd7WzeM, (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10) & j8), (Float.floatToRawIntBits(ezDzCv67) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj11) & j8), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(ezDzCv67 + JYycKj8) << 32) | (Float.floatToRawIntBits(JYycKj7) & j8), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                            JYycKj9 = f30222;
                                            xg1ggp2 = xg1ggp;
                                            list13 = list11222;
                                            f27222 = f31222;
                                            j10 = j6222;
                                            f28222 = 2.0f;
                                            f29222 = 4.0f;
                                            f24222 = 1000.0f;
                                            lgdo9 = this;
                                        }
                                    }
                                    j6222 = j10;
                                    f30222 = JYycKj9;
                                    xg1ggp = xg1ggp2;
                                    list11222 = list13;
                                    f31222 = f27222;
                                    JYycKj9 = f30222;
                                    xg1ggp2 = xg1ggp;
                                    list13 = list11222;
                                    f27222 = f31222;
                                    j10 = j6222;
                                    f28222 = 2.0f;
                                    f29222 = 4.0f;
                                    f24222 = 1000.0f;
                                    lgdo9 = this;
                                }
                            }
                            List list14 = list13;
                            float f54 = f27222;
                            if (!list14.isEmpty()) {
                                long j12 = XcKdE5p6S.lfEweIeJ;
                                Iterator it14 = list14.iterator();
                                while (it14.hasNext()) {
                                    float f55 = (((xG1gGP) it14.next()).f6rOkeW / 1000.0f) * f54;
                                    float JYycKj13 = gH189hEdB.JYycKj(1.5f);
                                    GH189hEdB gH189hEdB2 = gH189hEdB;
                                    long j13 = j12;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB2, j13, (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f39) & j8), (Float.floatToRawIntBits(f55) << 32) | (Float.floatToRawIntBits(f25222) & j8), JYycKj13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    j12 = j13;
                                    float JYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                    float JYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                    OEaAD f6rOkeW13222 = Z4fwu.f6rOkeW();
                                    float f56 = JYycKj14 / 2.0f;
                                    f6rOkeW13222.AAWjF6fH(f55 - f56, f39);
                                    f6rOkeW13222.ADIKda(f56 + f55, f39);
                                    f6rOkeW13222.ADIKda(f55, JYycKj15);
                                    f6rOkeW13222.UgSSdblux();
                                    GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW13222, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                    gH189hEdB = gH189hEdB2;
                                }
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    f10 = JYycKj32;
                    a9wpCYS5.IlzY9q(NypfFTf33);
                    EffectDef_wUzRf.f6rOkeW(LyrUgTu2222, (dLG4I) NypfFTf33, a9wpCYS5, 0);
                    a9wpCYS5.rGxYDgGQl();
                    a9wpCYS5.rGxYDgGQl();
                    UgSSdblux3 = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                    NypfFTf34 = a9wpCYS5.NypfFTf();
                    if (NypfFTf34 != obj17) {
                    }
                    KeyflawUiKit.setTimelineViewportHeightPx(rdgezzxe2.HFMOOd6dn());
                    i54hsDt i54hsdt5222 = i54hsdt2;
                    xxxBs8 K9OlLG222 = PoseTrack_fr1.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.ui.layout.MediaCodec_X5PRUel.l844Z(UgSSdblux3, (dLG4I) NypfFTf34)), i54hsdt5222);
                    NypfFTf35 = a9wpCYS5.NypfFTf();
                    if (NypfFTf35 != obj17) {
                    }
                    xxxBs8 AAWjF6fH322 = MediaCodec_X5PRUel.AAWjF6fH(K9OlLG222, (dLG4I) NypfFTf35);
                    HFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(nxY6Wnl262) | a9wpCYS5.ADIKda(umloksz2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                    NypfFTf36 = a9wpCYS5.NypfFTf();
                    oeH2scV0n9 = oeH2scV0n8;
                    bcoboemnl34 = bcoboemnl12;
                    if (HFMOOd6dn7) {
                    }
                    bcoboemnl35 = bcoboemnl34;
                    NypfFTf36 = new PoseTrack_OXLWpvpDx(bcoboemnl622, nxY6Wnl262, bcoboemnl31, bcoboemnl35, umloksz2, oeH2scV0n9, bcoboemnl30);
                    bcoboemnl36 = bcoboemnl622;
                    umloksz3 = umloksz2;
                    oeH2scV0n10 = oeH2scV0n9;
                    a9wpCYS5.IlzY9q(NypfFTf36);
                    j7erpf13 = j7erpf12;
                    rHta768t = rHta768t2;
                    xxxBs8 f6rOkeW13222 = PoseTrack_xSvDYbMr.f6rOkeW(AAWjF6fH322, rHta768t, (PointerInputEventHandler) NypfFTf36);
                    bcOBOeMNL bcoboemnl64222 = nxY6Wnl16;
                    HFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl64222);
                    i54hsdt3 = i54hsdt5222;
                    NypfFTf37 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn8) {
                    }
                    f11 = LyrUgTu3;
                    NypfFTf37 = new PoseTrack_qV9PEI7(bcoboemnl64222, 1);
                    a9wpCYS5.IlzY9q(NypfFTf37);
                    xxxBs8 f6rOkeW14222 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW13222, rHta768t, (PointerInputEventHandler) NypfFTf37);
                    Long valueOf10222 = Long.valueOf(j5);
                    Float valueOf11222 = Float.valueOf(TimelineKeyframeEngine.ul9uLJUM(bcoboemnl31));
                    i16 = i14;
                    oeH2scV0n11 = oeH2scV0n10;
                    boolean HFMOOd6dn22222 = a9wpCYS5.HFMOOd6dn(oeH2scV0n10) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ADIKda(umloksz3) | a9wpCYS5.UgSSdblux(j5);
                    bcoboemnl37 = bcoboemnl64222;
                    dLG4I dlg4i15222 = dlg4i;
                    HFMOOd6dn9 = HFMOOd6dn22222 | a9wpCYS5.HFMOOd6dn(dlg4i15222);
                    NypfFTf38 = a9wpCYS5.NypfFTf();
                    if (HFMOOd6dn9) {
                    }
                    j4 = j5;
                    NypfFTf38 = new PoseTrack_y7uCuVbb(bcoboemnl36, oeH2scV0n11, i16, bcoboemnl30, bcoboemnl632, f10, j4, umloksz3, dlg4i15222);
                    oeH2scV0n12 = oeH2scV0n11;
                    i17 = i16;
                    a9wpCYS5.IlzY9q(NypfFTf38);
                    xxxBs8 whjgU7222 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW14222, valueOf10222, valueOf11222, (PointerInputEventHandler) NypfFTf38);
                    BrWb7v ul9uLJUM10222 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr4222 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH4222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, whjgU7222);
                    OeH2scV0n f6rOkeW15222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda10222 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM10222, a9wpCYS5, efpUr4222);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, ADIKda10222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH4222);
                    xxxBs8 u7AVZt52222 = EffectDef_dw.u7AVZt5(K1RHrz.l844Z(ag92vGOx1));
                    BrWb7v ul9uLJUM11222 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr5222 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH5222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, u7AVZt52222);
                    OeH2scV0n f6rOkeW16222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda11222 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM11222, a9wpCYS5, efpUr5222);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS5, hashCode5, ADIKda11222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH5222);
                    ul9uLJUM4 = a9wpCYS5.ul9uLJUM(Ads_f9) | a9wpCYS5.HFMOOd6dn(oeH2scV0n12) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(f10) | a9wpCYS5.ul9uLJUM(YjE2wtb22);
                    NypfFTf39 = a9wpCYS5.NypfFTf();
                    if (ul9uLJUM4) {
                    }
                    f12 = Ads_f9;
                    f13 = f10;
                    f14 = YjE2wtb22;
                    NypfFTf39 = new Z7J1k(f14, f12, f13, oeH2scV0n12, i17, bcoboemnl30, 2);
                    a9wpCYS5.IlzY9q(NypfFTf39);
                    xxxBs8 AAWjF6fH2222 = MediaCodec_X5PRUel.AAWjF6fH(ag92vGOx1, (dLG4I) NypfFTf39);
                    float f23222 = f11;
                    boolean ul9uLJUM12222 = a9wpCYS5.ul9uLJUM(f23222);
                    f15 = ul9uLJUM;
                    ul9uLJUM5 = ul9uLJUM12222 | a9wpCYS5.ul9uLJUM(f15);
                    NypfFTf40 = a9wpCYS5.NypfFTf();
                    if (!ul9uLJUM5) {
                    }
                    NypfFTf40 = new PoseTrack_XwVwXF(f23222, f15);
                    a9wpCYS5.IlzY9q(NypfFTf40);
                    BrWb7v brWb7v222 = (BrWb7v) NypfFTf40;
                    hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr6222 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH6222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, AAWjF6fH2222);
                    OeH2scV0n f6rOkeW17222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda12222 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v222, a9wpCYS5, efpUr6222);
                    if (!a9wpCYS5.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS5, hashCode6, ADIKda12222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH6222);
                    a9wpCYS5.rinpGNjq6(91875092);
                    arrayList10 = arrayList2;
                    size6 = arrayList10.size();
                    djrprtrj = djrprtrj2;
                    i18 = 0;
                    a9wpCYS2 = a9wpCYS5;
                    while (true) {
                        list8 = list2;
                        f16 = f15;
                        bcoboemnl38 = bcoboemnl10;
                        oeH2scV0n13 = oeH2scV0n12;
                        bcoboemnl39 = nxY6Wnl22;
                        bcoboemnl40 = nxY6Wnl15;
                        bcoboemnl41 = nxY6Wnl11;
                        bcoboemnl42 = nxY6Wnl8;
                        bcoboemnl43 = nxY6Wnl19;
                        if (i18 < size6) {
                        }
                        int i24222 = i18 + 1;
                        MnRVUi mnRVUi5222 = (MnRVUi) arrayList10.get(i18);
                        int i25222 = size6;
                        a9wpCYS2.QsFrG(53368520, mnRVUi5222.l844Z());
                        float f24222 = f14;
                        ArrayList arrayList13222 = arrayList10;
                        Object obj20222 = obj17;
                        Ag92vGOx1 ag92vGOx13222 = ag92vGOx1;
                        bcOBOeMNL bcoboemnl65222 = bcoboemnl28;
                        List[] listArr14222 = listArr11;
                        float f25222 = f6;
                        Set set18222 = set8;
                        int i26222 = i17;
                        bcOBOeMNL bcoboemnl66222 = bcoboemnl29;
                        bcOBOeMNL bcoboemnl67222 = bcoboemnl55;
                        Set set19222 = set7;
                        bcOBOeMNL bcoboemnl68222 = bcoboemnl37;
                        bcOBOeMNL bcoboemnl69222 = bcoboemnl33;
                        Set set20222 = set13;
                        float f26222 = UI_f7;
                        VflyhM vflyhM7222 = vflyhM5;
                        dJrprtRJ djrprtrj3222 = djrprtrj;
                        RIs4oPKOG rIs4oPKOG7222 = rIs4oPKOG4;
                        LinkedHashMap linkedHashMap8222 = linkedHashMap3;
                        PoseTrack_A9wpCYS a9wpCYS6222 = a9wpCYS2;
                        dLG4I dlg4i16222 = dlg4i11;
                        Map map14222 = map9;
                        String str10222 = str6;
                        DataModel_ku1nCC8J ku1ncc8j4222 = ku1ncc8j2;
                        bcOBOeMNL bcoboemnl70222 = bcoboemnl16;
                        bcOBOeMNL bcoboemnl71222 = bcoboemnl31;
                        bcOBOeMNL bcoboemnl72222 = bcoboemnl35;
                        float f27222 = f12;
                        bcOBOeMNL bcoboemnl73222 = bcoboemnl32;
                        float f28222 = f8;
                        RHta768t rHta768t3222 = rHta768t;
                        Map map15222 = map8;
                        float f29222 = f13;
                        bcOBOeMNL bcoboemnl74222 = bcoboemnl21;
                        long j6222 = j4;
                        TimelineKeyframeEngine.UgSSdblux(str10222, list8, set19222, bcoboemnl38, linkedHashMap8222, bcoboemnl65222, rIs4oPKOG7222, bcoboemnl66222, bcoboemnl39, map15222, dlg4i16222, map14222, set18222, set20222, hZG6iE99, bcoboemnl70222, bcoboemnl74222, map3, str2, bcoboemnl40, bcoboemnl41, bcoboemnl42, bcoboemnl67222, f29222, nxY6Wnl3, dlg4i4, nxY6Wnl2, i26222, nxY6Wnl4, f25222, bcoboemnl71222, map, set2, nxY6Wnl9, nxY6Wnl10, nxY6Wnl12, j6222, nxY6Wnl6, nxY6Wnl5, bcoboemnl69222, bcoboemnl72222, f27222, oeH2scV0n13, f28222, bcoboemnl30, set3, set4, bcoboemnl68222, dlg4i5, bcoboemnl73222, bcoboemnl43, vflyhM7222, ku1ncc8j4222, f26222, f24222, i2, hZG6iE97, hZG6iE98, dlg4i8, dlg4i9, dlg4i6, hZG6iE95, hZG6iE96, nxY6Wnl13, mnRVUi5222, a9wpCYS6222);
                        set7 = set19222;
                        bcoboemnl29 = bcoboemnl66222;
                        dlg4i11 = dlg4i16222;
                        set8 = set18222;
                        f13 = f29222;
                        i17 = i26222;
                        j4 = j6222;
                        bcoboemnl37 = bcoboemnl68222;
                        bcoboemnl32 = bcoboemnl73222;
                        ku1ncc8j2 = ku1ncc8j4222;
                        UI_f7 = f26222;
                        f14 = f24222;
                        PoseTrack_A9wpCYS a9wpCYS7222 = a9wpCYS6222;
                        linkedHashMap3 = linkedHashMap8222;
                        bcoboemnl28 = bcoboemnl65222;
                        f12 = f27222;
                        bcoboemnl35 = bcoboemnl72222;
                        bcoboemnl31 = bcoboemnl71222;
                        a9wpCYS7222.rj2oTU();
                        str6 = str10222;
                        map9 = map14222;
                        bcoboemnl16 = bcoboemnl70222;
                        rIs4oPKOG4 = rIs4oPKOG7222;
                        bcoboemnl21 = bcoboemnl74222;
                        bcoboemnl55 = bcoboemnl67222;
                        f6 = f25222;
                        f8 = f28222;
                        map8 = map15222;
                        oeH2scV0n12 = oeH2scV0n13;
                        i54hsdt3 = i54hsdt3;
                        j7erpf13 = j7erpf13;
                        i18 = i24222;
                        size6 = i25222;
                        djrprtrj = djrprtrj3222;
                        f15 = f16;
                        rHta768t = rHta768t3222;
                        de0c1i = de0c1i;
                        listArr11 = listArr14222;
                        obj17 = obj20222;
                        ag92vGOx1 = ag92vGOx13222;
                        vflyhM5 = vflyhM7222;
                        hZG6iE99 = hZG6iE99;
                        bcoboemnl33 = bcoboemnl69222;
                        set13 = set20222;
                        arrayList10 = arrayList13222;
                        a9wpCYS2 = a9wpCYS7222;
                    }
                    ArrayList arrayList14222 = arrayList10;
                    dJrprtRJ djrprtrj4222 = djrprtrj;
                    Object obj21222 = obj17;
                    bcOBOeMNL bcoboemnl75222 = bcoboemnl39;
                    RHta768t rHta768t4222 = rHta768t;
                    Ag92vGOx1 ag92vGOx14222 = ag92vGOx1;
                    bcOBOeMNL bcoboemnl76222 = bcoboemnl41;
                    HZG6iE9 hZG6iE912222 = hZG6iE99;
                    List list11222 = list8;
                    List[] listArr15222 = listArr11;
                    bcOBOeMNL bcoboemnl77222 = bcoboemnl16;
                    float f30222 = f6;
                    bcOBOeMNL bcoboemnl78222 = bcoboemnl55;
                    i54hsDt i54hsdt6222 = i54hsdt3;
                    final de0C1i de0c1i4222 = de0c1i;
                    RIs4oPKOG rIs4oPKOG8222 = rIs4oPKOG4;
                    Map map16222 = map8;
                    Set set21222 = set13;
                    bcOBOeMNL bcoboemnl79222 = bcoboemnl38;
                    DataModel_j7erPF j7erpf22222 = j7erpf13;
                    a9wpCYS2.O6GpiiET();
                    if (njgezOm2 != null) {
                    }
                    a9wpCYS2.O6GpiiET();
                    a9wpCYS2.rGxYDgGQl();
                    a9wpCYS2.rGxYDgGQl();
                    float f31222 = 54.0f;
                    float f32222 = f16;
                    xxxBs8 pCMOplmOO4222 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx14222, PickWhipManager.getTimelineLeftGutterWidthDp()), f32222);
                    int i28222 = FLGa5.LyrUgTu;
                    whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO4222, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                    BJ6if9D7 bJ6if9D7422 = BJ6if9D7.f6rOkeW;
                    dJrprtRJ djrprtrj5222 = djrprtrj4222;
                    xxxBs8 xxxbs82222 = PickWhipManager.setupTimelineGutter(bJ6if9D7422.f6rOkeW(whjgU5, djrprtrj5222), i54hsdt6222, arrayList14222, a9wpCYS2);
                    BrWb7v ul9uLJUM13222 = wu3fxQOM.ul9uLJUM(djrprtrj5222, false);
                    hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                    SLvc5Mh efpUr7222 = a9wpCYS2.efpUr();
                    xxxBs8 hnbcH7222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs82222);
                    OeH2scV0n QVd7WzeM3222 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS2);
                    if (a9wpCYS2.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda13222 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM13222, a9wpCYS2, efpUr7222);
                    if (!a9wpCYS2.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS2, hashCode7, ADIKda13222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH7222);
                    xxxBs8 l844Z4222 = K1RHrz.l844Z(ag92vGOx14222);
                    BrWb7v ul9uLJUM14222 = wu3fxQOM.ul9uLJUM(djrprtrj5222, false);
                    hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                    SLvc5Mh efpUr8222 = a9wpCYS2.efpUr();
                    xxxBs8 hnbcH8222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z4222);
                    OeH2scV0n f6rOkeW18222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda14222 = H6OWkXZ5h.ADIKda(a9wpCYS2, ul9uLJUM14222, a9wpCYS2, efpUr8222);
                    if (!a9wpCYS2.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS2, hashCode8, ADIKda14222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH8222);
                    a9wpCYS2.rinpGNjq6(-134061114);
                    size7 = arrayList14222.size();
                    i19 = 0;
                    a9wpCYS3 = a9wpCYS2;
                    while (i19 < size7) {
                    }
                    float f35222 = f31222;
                    float f36222 = f32222;
                    BJ6if9D7 bJ6if9D73222 = bJ6if9D7422;
                    dJrprtRJ djrprtrj7222 = djrprtrj5222;
                    final int i30222 = i17;
                    bcOBOeMNL bcoboemnl88222 = bcoboemnl77222;
                    RIs4oPKOG rIs4oPKOG10222 = rIs4oPKOG8222;
                    bcOBOeMNL bcoboemnl89222 = bcoboemnl75222;
                    bcOBOeMNL bcoboemnl90222 = bcoboemnl78222;
                    bcOBOeMNL bcoboemnl91222 = bcoboemnl28;
                    bcOBOeMNL bcoboemnl92222 = bcoboemnl29;
                    Set set23222 = set7;
                    bcOBOeMNL bcoboemnl93222 = bcoboemnl21;
                    final float f37222 = f13;
                    final OeH2scV0n oeH2scV0n17222 = oeH2scV0n13;
                    LinkedHashMap linkedHashMap9222 = linkedHashMap3;
                    i54hsDt i54hsdt8222 = i54hsdt6222;
                    a9wpCYS3.O6GpiiET();
                    a9wpCYS3.rGxYDgGQl();
                    a9wpCYS3.rGxYDgGQl();
                    xxxBs8 pCMOplmOO5222 = K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ag92vGOx14222, f35222), f36222);
                    int i31222 = FLGa5.LyrUgTu;
                    whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO5222, Model3D_ts1.VqSO4Lt(), EffectDef_vg0.l844Z);
                    xxxBs8 f6rOkeW19222 = bJ6if9D73222.f6rOkeW(whjgU6, DepthMeshTextureRenderer.yzolvGg);
                    BrWb7v ul9uLJUM15222 = wu3fxQOM.ul9uLJUM(djrprtrj7222, false);
                    hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                    SLvc5Mh efpUr9222 = a9wpCYS3.efpUr();
                    xxxBs8 hnbcH9222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW19222);
                    OeH2scV0n QVd7WzeM4222 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS3);
                    if (a9wpCYS3.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda15222 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM15222, a9wpCYS3, efpUr9222);
                    if (!a9wpCYS3.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS3, hashCode9, ADIKda15222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH9222);
                    UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx14222, 1.0f);
                    xxxBs8 pCMOplmOO6222 = K1RHrz.pCMOplmOO(UgSSdblux4, f36222);
                    bcOBOeMNL bcoboemnl94222 = bcoboemnl25;
                    HFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG10222) | a9wpCYS3.HFMOOd6dn(bcoboemnl91222) | a9wpCYS3.HFMOOd6dn(bcoboemnl92222) | a9wpCYS3.ADIKda(listArr15222) | a9wpCYS3.HFMOOd6dn(i54hsdt8222) | a9wpCYS3.HFMOOd6dn(bcoboemnl90222) | a9wpCYS3.HFMOOd6dn(bcoboemnl94222);
                    Object NypfFTf51222 = a9wpCYS3.NypfFTf();
                    if (HFMOOd6dn10) {
                    }
                    ag92vGOx12 = ag92vGOx14222;
                    set14 = set23222;
                    wzpfXCJ = this;
                    NypfFTf51222 = new PoseTrack_fuwnNdoA(rIs4oPKOG10222, listArr15222, i54hsdt8222, bcoboemnl91222, bcoboemnl92222, bcoboemnl93222, j7erpf22222, j7erpf9, j7erpf5, bcoboemnl17, bcoboemnl88222, bcoboemnl90222, bcoboemnl94222);
                    rIs4oPKOG5 = rIs4oPKOG10222;
                    bcoboemnl44 = bcoboemnl91222;
                    bcoboemnl45 = bcoboemnl92222;
                    bcoboemnl93222 = bcoboemnl93222;
                    bcoboemnl46 = bcoboemnl88222;
                    a9wpCYS3.IlzY9q(NypfFTf51222);
                    xxxBs8 f6rOkeW202222 = PoseTrack_xSvDYbMr.f6rOkeW(pCMOplmOO6222, rIs4oPKOG5, (PointerInputEventHandler) NypfFTf51222);
                    BrWb7v ul9uLJUM162222 = wu3fxQOM.ul9uLJUM(djrprtrj7222, false);
                    hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS3));
                    SLvc5Mh efpUr102222 = a9wpCYS3.efpUr();
                    xxxBs8 hnbcH102222 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, f6rOkeW202222);
                    OeH2scV0n f6rOkeW212222 = aeKBw8qF.f6rOkeW();
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.JDp16()) {
                    }
                    PoseTrack_B4nhmkOZi ADIKda162222 = H6OWkXZ5h.ADIKda(a9wpCYS3, ul9uLJUM162222, a9wpCYS3, efpUr102222);
                    if (!a9wpCYS3.JDp16()) {
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS3, hashCode10, ADIKda162222);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.whjgU(), hnbcH102222);
                    a9wpCYS3.rinpGNjq6(-1954085153);
                    size8 = arrayList14222.size();
                    i20 = 0;
                    a9wpCYS4 = a9wpCYS3;
                    while (i20 < size8) {
                    }
                    obj16 = obj15;
                    a9wpCYS4.O6GpiiET();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    xxxBs8 l844Z52222 = K1RHrz.l844Z(ag92vGOx12);
                    NypfFTf41 = a9wpCYS4.NypfFTf();
                    if (NypfFTf41 == obj16) {
                    }
                    xxxBs8 f6rOkeW222222 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(l844Z52222, (dLG4I) NypfFTf41);
                    boolean HFMOOd6dn232222 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17222) | a9wpCYS4.l844Z(i30222) | a9wpCYS4.HFMOOd6dn(de0c1i4222) | a9wpCYS4.ADIKda(wfzqu22);
                    final OeH2scV0n oeH2scV0n182222 = oeH2scV0n5;
                    HFMOOd6dn11 = HFMOOd6dn232222 | a9wpCYS4.HFMOOd6dn(oeH2scV0n182222) | a9wpCYS4.ul9uLJUM(f37222);
                    NypfFTf42 = a9wpCYS4.NypfFTf();
                    if (!HFMOOd6dn11) {
                    }
                    NypfFTf42 = new dLG4I() { // from class: aihgf
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj22) {
                            long j7;
                            long j8;
                            ytMFren3v ytmfren3v;
                            QM13DLl5f qM13DLl5f;
                            GH189hEdB gH189hEdB = (GH189hEdB) obj22;
                            gH189hEdB.getClass();
                            float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                            OeH2scV0n oeH2scV0n19 = OeH2scV0n.this;
                            long longValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                            xG1gGP xg1ggp = (xG1gGP) de0c1i4222.getValue();
                            int i32 = i30222;
                            Analytics_xm rDKpR1 = TimelineKeyframeEngine.rDKpR1(i32, longValue4);
                            String str11 = (String) rDKpR1.AAWjF6fH;
                            Set set24 = (Set) rDKpR1.QVd7WzeM;
                            long j9 = xg1ggp != null ? XcKdE5p6S.lfEweIeJ : XcKdE5p6S.LjzdkTaiR;
                            long j10 = XcKdE5p6S.QVd7WzeM;
                            float JYycKj5 = gH189hEdB.JYycKj(6.0f);
                            float JYycKj6 = gH189hEdB.JYycKj(6.0f);
                            float JYycKj7 = gH189hEdB.JYycKj(4.0f);
                            float JYycKj8 = gH189hEdB.JYycKj(4.0f);
                            wfZqu wfzqu32 = wfzqu22;
                            QM13DLl5f qM13DLl5f2 = null;
                            if (xg1ggp != null) {
                                xG1gGP xg1ggp2 = !FrFCZD.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                if (xg1ggp2 != null) {
                                    qM13DLl5f2 = (QM13DLl5f) wfzqu32.ezDzCv6.get(xg1ggp2.whjgU);
                                }
                            }
                            float length = str11.length();
                            float f38 = wfzqu32.ul9uLJUM;
                            QM13DLl5f qM13DLl5f3 = wfzqu32.whjgU;
                            float f39 = wfzqu32.l844Z;
                            long j11 = qM13DLl5f3.ezDzCv6;
                            float size9 = (JYycKj5 * 2.0f) + (length * f38) + (((int) (j11 >> 32)) * set24.size());
                            if (xg1ggp != null) {
                                size9 += JYycKj6 + JYycKj7;
                            }
                            if (qM13DLl5f2 != null) {
                                size9 += gH189hEdB.JYycKj(1.0f) + (JYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                            }
                            float JYycKj9 = gH189hEdB.JYycKj(4.0f) + f39;
                            float JYycKj10 = gH189hEdB.JYycKj(1.5f);
                            float JYycKj11 = gH189hEdB.JYycKj(1.5f);
                            float JYycKj12 = gH189hEdB.JYycKj(4.0f);
                            float f40 = JYycKj10 + JYycKj9;
                            long j12 = j9;
                            QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                            Set set25 = set24;
                            QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(f40) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj10 - JYycKj11) & 4294967295L) | (Float.floatToRawIntBits(r30 - JYycKj11) << 32);
                            float f41 = JYycKj11 * 2.0f;
                            float f42 = (JYycKj9 / 2.0f) + JYycKj11;
                            GH189hEdB.u7AVZt5(gH189hEdB, j10, floatToRawIntBits, (Float.floatToRawIntBits(r27 + f41) << 32) | (Float.floatToRawIntBits(f41 + JYycKj9) & 4294967295L), (Float.floatToRawIntBits(f42) & 4294967295L) | (Float.floatToRawIntBits(f42) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                            GH189hEdB.u7AVZt5(gH189hEdB, j12, (Float.floatToRawIntBits(JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(r30) << 32), (Float.floatToRawIntBits(JYycKj9) & 4294967295L) | (Float.floatToRawIntBits(r27) << 32), (Float.floatToRawIntBits(r36) & 4294967295L) | (Float.floatToRawIntBits(r36) << 32), null, TimelineKeyframeEngine.ezDzCv6, 240);
                            OEaAD f6rOkeW23 = Z4fwu.f6rOkeW();
                            float f43 = f40 - 0.5f;
                            f6rOkeW23.AAWjF6fH(intBitsToFloat - JYycKj12, f43);
                            f6rOkeW23.ADIKda(intBitsToFloat + JYycKj12, f43);
                            f6rOkeW23.ADIKda(intBitsToFloat, f40 + JYycKj12);
                            f6rOkeW23.UgSSdblux();
                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW23, j12, TimelineKeyframeEngine.ezDzCv6, null, 60);
                            long resolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                            float f44 = (intBitsToFloat - (size9 / 2.0f)) + JYycKj5;
                            if (xg1ggp != null) {
                                float JYycKj13 = gH189hEdB.JYycKj(8.0f);
                                float nccOKIk2y = v9PYFr2V.nccOKIk2y(JYycKj9, JYycKj13, 2.0f, JYycKj10);
                                OEaAD f6rOkeW24 = Z4fwu.f6rOkeW();
                                f6rOkeW24.AAWjF6fH(f44, nccOKIk2y);
                                float f45 = f44 + JYycKj6;
                                f6rOkeW24.ADIKda(f45, nccOKIk2y);
                                float f46 = nccOKIk2y + JYycKj13;
                                f6rOkeW24.ADIKda(f45, f46);
                                f6rOkeW24.ADIKda((JYycKj6 / 2.0f) + f44, (0.72f * JYycKj13) + nccOKIk2y);
                                f6rOkeW24.ADIKda(f44, f46);
                                f6rOkeW24.UgSSdblux();
                                j7 = resolveContrastComposeColor;
                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW24, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                f44 = JYycKj6 + JYycKj7 + f44;
                            } else {
                                j7 = resolveContrastComposeColor;
                            }
                            float f47 = f44;
                            ytMFren3v ytmfren3v2 = ytMFren3v.f6rOkeW;
                            if (qM13DLl5f4 != null) {
                                long j13 = qM13DLl5f4.ezDzCv6;
                                gH189hEdB = gH189hEdB;
                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f4, j7, (Float.floatToRawIntBits(v9PYFr2V.nccOKIk2y(JYycKj9, (int) (j13 & 4294967295L), 2.0f, JYycKj10)) & 4294967295L) | (Float.floatToRawIntBits(f47) << 32), TimelineKeyframeEngine.ezDzCv6, ytmfren3v2, 0, 184);
                                long j14 = j7;
                                ytmfren3v = ytmfren3v2;
                                float JYycKj14 = gH189hEdB.JYycKj(3.5f);
                                j8 = j14;
                                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(j14, 0.35f), (Float.floatToRawIntBits(r11) << 32) | (Float.floatToRawIntBits(JYycKj10 + JYycKj14) & 4294967295L), (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f)) << 32) | (Float.floatToRawIntBits(JYycKj9 - (JYycKj14 * 2.0f)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                f47 = f47 + ((int) (j13 >> 32)) + JYycKj8 + gH189hEdB.JYycKj(1.0f) + JYycKj8;
                            } else {
                                j8 = j7;
                                ytmfren3v = ytmfren3v2;
                            }
                            float nccOKIk2y2 = v9PYFr2V.nccOKIk2y(JYycKj9, f39, 2.0f, JYycKj10);
                            int i33 = 0;
                            int i34 = 0;
                            while (i33 < str11.length()) {
                                int i35 = i34 + 1;
                                QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu32.f6rOkeW.get(str11.charAt(i33) - '0');
                                long floatToRawIntBits2 = Float.floatToRawIntBits(((f38 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + f47);
                                ytMFren3v ytmfren3v3 = ytmfren3v;
                                long j15 = j8;
                                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f6, j15, (floatToRawIntBits2 << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                f47 += f38;
                                Set set26 = set25;
                                if (set26.contains(Integer.valueOf(i34))) {
                                    qM13DLl5f = qM13DLl5f5;
                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, j15, (Float.floatToRawIntBits(f47) << 32) | (Float.floatToRawIntBits(nccOKIk2y2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, ytmfren3v3, 0, 184);
                                    f47 += (int) (j11 >> 32);
                                } else {
                                    qM13DLl5f = qM13DLl5f5;
                                }
                                i33++;
                                qM13DLl5f5 = qM13DLl5f;
                                j8 = j15;
                                set25 = set26;
                                i34 = i35;
                                ytmfren3v = ytmfren3v3;
                            }
                            if (((Long) oeH2scV0n182222.f6rOkeW()) != null) {
                                float longValue5 = (((r0.longValue() - TimelineKeyframeEngine.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl30)) / 1000.0f) * f37222) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                float JYycKj15 = gH189hEdB.JYycKj(7.0f);
                                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj15;
                                if (intBitsToFloat2 < JYycKj15) {
                                    intBitsToFloat2 = JYycKj15;
                                }
                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(longValue5, JYycKj15, intBitsToFloat2);
                                long j16 = XcKdE5p6S.IexGxNR;
                                GH189hEdB gH189hEdB2 = gH189hEdB;
                                GH189hEdB.rGxYDgGQl(gH189hEdB2, j16, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                float JYycKj16 = gH189hEdB2.JYycKj(5.0f);
                                OEaAD f6rOkeW25 = Z4fwu.f6rOkeW();
                                if (longValue5 < JYycKj15) {
                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                    f6rOkeW25.ADIKda(j8bBm6Bc - JYycKj16, JYycKj16);
                                } else if (longValue5 > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj15) {
                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 2.0f);
                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, JYycKj16);
                                } else {
                                    f6rOkeW25.AAWjF6fH(j8bBm6Bc - JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW25.ADIKda(j8bBm6Bc + JYycKj16, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW25.ADIKda(j8bBm6Bc, JYycKj16 * 1.4f);
                                }
                                f6rOkeW25.UgSSdblux();
                                GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW25, j16, TimelineKeyframeEngine.ezDzCv6, null, 60);
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS4.IlzY9q(NypfFTf42);
                    EffectDef_wUzRf.f6rOkeW(f6rOkeW222222, (dLG4I) NypfFTf42, a9wpCYS4, 6);
                    return rHta768t4222;
                }
            }, a9wpCYS), a9wpCYS, 3072, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.l844Z(new HZG6iE9(dlg4i, j, i, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, list, dlg4i2, oeH2scV0n5, f, oeH2scV0n6, list2, dlg4i3, hZG6iE9, Ads_z, list3, jal4kp1rj, str, dlg4i4, set, gDlMcAC, vcdmtr, hZG6iE92, kmkb5mu2w, map, map2, hZG6iE93, dlg4i5, hZG6iE94, hZG6iE95, hZG6iE96, dlg4i6, set2, set3, dlg4i7, hZG6iE97, i2, hZG6iE98, dlg4i8, dlg4i9, dlg4i10, map3, map4, str2, set4, str3, set5, set6, xxxbs8, i3) { // from class: wviU0LZL
                public final /* synthetic */ dLG4I A05T2PMh;
                public final /* synthetic */ dLG4I AAWjF6fH;
                public final /* synthetic */ dLG4I ABtCvv;
                public final /* synthetic */ dLG4I BeCsUfuE;
                public final /* synthetic */ String CaRhJh1;
                public final /* synthetic */ HZG6iE9 DeqBrqJkz;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ HZG6iE9 EdgpIq;
                public final /* synthetic */ HZG6iE9 HyZdy;
                public final /* synthetic */ HZG6iE9 IexGxNR;
                public final /* synthetic */ vcdmTr JDp16;
                public final /* synthetic */ Map Je7HgT;
                public final /* synthetic */ List K9OlLG;
                public final /* synthetic */ HZG6iE9 LjzdkTaiR;
                public final /* synthetic */ OeH2scV0n LyrUgTu;
                public final /* synthetic */ dLG4I NypfFTf;
                public final /* synthetic */ Map Nz1TwXGk;
                public final /* synthetic */ List O6GpiiET;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ Set QsFrG;
                public final /* synthetic */ int UhKhm3qDn;
                public final /* synthetic */ dLG4I VIhQS3;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ Set YjE2wtb2;
                public final /* synthetic */ String efpUr;
                public final /* synthetic */ Map j8bBm6Bc;
                public final /* synthetic */ HZG6iE9 jFnKp;
                public final /* synthetic */ boolean kYyJL6z;
                public final /* synthetic */ kmkB5Mu2w lfEweIeJ;
                public final /* synthetic */ Map nRQYckxJL;
                public final /* synthetic */ jAL4kp1Rj nccOKIk2y;
                public final /* synthetic */ dLG4I nxY6Wnl;
                public final /* synthetic */ Set oi1me3gJ;
                public final /* synthetic */ OeH2scV0n qLct9R1Ik;
                public final /* synthetic */ HZG6iE9 rDKpR1;
                public final /* synthetic */ OeH2scV0n rGxYDgGQl;
                public final /* synthetic */ Set rinpGNjq6;
                public final /* synthetic */ float rj2oTU;
                public final /* synthetic */ xxxBs8 tGbU5au;
                public final /* synthetic */ List u7AVZt5;
                public final /* synthetic */ Set udFZ2CUi;
                public final /* synthetic */ dLG4I v1apS;
                public final /* synthetic */ String vm8bbaTX;
                public final /* synthetic */ Set vnhhF08tq;
                public final /* synthetic */ HZG6iE9 w1oFEcp8;
                public final /* synthetic */ GDlMcAC wDcZsq;
                public final /* synthetic */ dLG4I wG8XtF;
                public final /* synthetic */ OeH2scV0n wZgCypW;
                public final /* synthetic */ OeH2scV0n yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1794055);
                    TimelineKeyframeEngine.f6rOkeW(OeH2scV0n.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, (PoseTrack_A9wpCYS) obj10, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object kYyJL6z(OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl, ZoQjxgQI zoQjxgQI) {
        wBGV0ia wbgv0ia;
        int i;
        if (zoQjxgQI instanceof wBGV0ia) {
            wbgv0ia = (wBGV0ia) zoQjxgQI;
            int i2 = wbgv0ia.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wbgv0ia.QVd7WzeM = i2 - Integer.MIN_VALUE;
                wBGV0ia wbgv0ia2 = wbgv0ia;
                Object obj = wbgv0ia2.AAWjF6fH;
                i = wbgv0ia2.QVd7WzeM;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Float f = (Float) bcoboemnl.getValue();
                    if (f != null) {
                        float floatValue = f.floatValue();
                        float longValue = ((Number) oeH2scV0n.f6rOkeW()).longValue();
                        vMk1WY JYycKj = EffectDef_vg0.JYycKj(120, 6, null);
                        PoseTrack_xiegq xiegqVar = new PoseTrack_xiegq(bcoboemnl, 3);
                        wbgv0ia2.ADIKda = bcoboemnl;
                        wbgv0ia2.QVd7WzeM = 1;
                        Object v1apS = EffectDef_L2rF0s4.v1apS(floatValue, longValue, JYycKj, xiegqVar, wbgv0ia2, 4);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (v1apS == chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bcoboemnl = wbgv0ia2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                bcoboemnl.setValue(null);
                return rHta768t;
            }
        }
        wbgv0ia = new wBGV0ia(zoQjxgQI);
        wBGV0ia wbgv0ia22 = wbgv0ia;
        Object obj2 = wbgv0ia22.AAWjF6fH;
        i = wbgv0ia22.QVd7WzeM;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        if (i != 0) {
        }
        bcoboemnl.setValue(null);
        return rHta768t2;
    }

    public static final void l844Z(float f, float f2, int i, bcOBOeMNL bcoboemnl, long j, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_ku1nCC8J ku1ncc8j, NjgezOm njgezOm, PoseTrack_A9wpCYS a9wpCYS) {
        xxxBs8 xxxbs8;
        Object[] objArr;
        float f3 = f;
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(0);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        xxxBs8 ezDzCv62 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "kfSelectionBox");
        boolean ul9uLJUM = a9wpCYS.ul9uLJUM(f3) | a9wpCYS.HFMOOd6dn(njgezOm);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ul9uLJUM || NypfFTf2 == ss1Var) {
            NypfFTf2 = new PIA2h9l(njgezOm, f3, 2);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        xxxBs8 K9OlLG = K1RHrz.K9OlLG(MediaCodec_X5PRUel.ul9uLJUM(ezDzCv62, (dLG4I) NypfFTf2), LyrUgTu(njgezOm.whjgU - njgezOm.f6rOkeW, f2) + 64.0f, (njgezOm.ul9uLJUM - njgezOm.ezDzCv6) + 12.0f);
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
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (NypfFTf3 == ss1Var) {
            NypfFTf3 = new vQg7V(bcoboemnl4, 16);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        EffectDef_wUzRf.f6rOkeW(fillElement, (dLG4I) NypfFTf3, a9wpCYS, 54);
        a9wpCYS.rinpGNjq6(-1330389783);
        Iterator it = oq9Xze3p.w1oFEcp8(-1, 1).iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            xxxBs8 ezDzCv63 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(BJ6if9D7.f6rOkeW.f6rOkeW(ag92vGOx1, intValue < 0 ? DepthMeshTextureRenderer.LyrUgTu : DepthMeshTextureRenderer.K9OlLG), 23.0f), 1.0f);
            Object[] objArr2 = {Integer.valueOf(intValue), Float.valueOf(((Number) bcoboemnl3.getValue()).floatValue()), Integer.valueOf(i)};
            Iterator it2 = it;
            boolean l844Z = a9wpCYS.l844Z(intValue) | a9wpCYS.ul9uLJUM(f3) | a9wpCYS.l844Z(i) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.UgSSdblux(j) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (l844Z || NypfFTf4 == ss1Var) {
                xxxbs8 = ezDzCv63;
                objArr = objArr2;
                PoseTrack_TqtFD6N tqtFD6N = new PoseTrack_TqtFD6N(ku1ncc8j, intValue, bcoboemnl4, f3, i, j, bcoboemnl, bcoboemnl2);
                a9wpCYS.IlzY9q(tqtFD6N);
                NypfFTf4 = tqtFD6N;
            } else {
                xxxbs8 = ezDzCv63;
                objArr = objArr2;
            }
            wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.ezDzCv6(xxxbs8, objArr, (PointerInputEventHandler) NypfFTf4), a9wpCYS, 0);
            f3 = f;
            it = it2;
        }
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.VqSO4Lt(true);
    }

    public static final long nccOKIk2y(float f, int i) {
        float f2 = i;
        return ModelVideoImportPipeline.RJNeFuOXC((((float) Math.rint((f * f2) / 1000.0f)) * 1000.0f) / f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(float f, final OeH2scV0n oeH2scV0n, final int i, final bcOBOeMNL bcoboemnl, final Set set, final float f2, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9, long j, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, bcOBOeMNL bcoboemnl12, MnRVUi mnRVUi, final List list, final Set set2, PoseTrack_A9wpCYS a9wpCYS) {
        char c;
        List list2;
        bcOBOeMNL bcoboemnl13;
        float f3;
        int i2;
        Integer num;
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        Ag92vGOx1 ag92vGOx1;
        String str;
        char c2;
        float f4;
        String str2;
        float f5;
        boolean ul9uLJUM;
        bcOBOeMNL bcoboemnl14;
        Object px9qktk;
        float f6;
        float UI_f7;
        zoc2E zoc2e;
        zoc2E zoc2e2;
        xxxBs8 K9OlLG;
        Float valueOf;
        boolean HFMOOd6dn;
        xxxBs8 xxxbs8;
        Object oXLWpvpDx;
        Float f8;
        bcOBOeMNL bcoboemnl15;
        String str3;
        xxxBs8 whjgU2;
        Float valueOf2;
        bcOBOeMNL bcoboemnl16;
        boolean HFMOOd6dn2;
        Object NypfFTf;
        Float Ads_f9;
        xxxBs8 xxxbs82;
        String str4;
        float f10 = f;
        final MnRVUi mnRVUi2 = mnRVUi;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(set2, a9wpCYS);
        Object NypfFTf2 = a9wpCYS3.NypfFTf();
        Object obj2 = FIgRr.f6rOkeW;
        if (NypfFTf2 == obj2) {
            NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS3.IlzY9q(NypfFTf2);
        }
        bcOBOeMNL bcoboemnl17 = (bcOBOeMNL) NypfFTf2;
        long j2 = mnRVUi2.ul9uLJUM;
        String str5 = mnRVUi2.f6rOkeW;
        long j3 = mnRVUi2.l844Z;
        float LyrUgTu = LyrUgTu(j2, f10);
        bcOBOeMNL bcoboemnl18 = bcoboemnl17;
        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
        xxxBs8 ETXmI = MediaCodec_X5PRUel.ETXmI(ag92vGOx12, LyrUgTu, ezDzCv6, 2);
        zoc2E zoc2e3 = new zoc2E(LyrUgTu(j3 - j2, f10));
        zoc2E zoc2e4 = new zoc2E(ezDzCv6);
        if (zoc2e3.compareTo(zoc2e4) < 0) {
            zoc2e3 = zoc2e4;
        }
        xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(K1RHrz.pCMOplmOO(K1RHrz.rj2oTU(ETXmI, zoc2e3.ADIKda), 24.0f));
        bcOBOeMNL bcoboemnl19 = nxY6Wnl;
        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
        int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
        SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, u7AVZt5);
        msyZfDThs.whjgU.getClass();
        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
        a9wpCYS3.WfEYtijf();
        if (a9wpCYS3.w1oFEcp8) {
            a9wpCYS3.ETXmI(kJ6awnFR5);
        } else {
            a9wpCYS3.tbvUv();
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg);
        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
        FillElement fillElement = K1RHrz.ezDzCv6;
        Object NypfFTf3 = a9wpCYS3.NypfFTf();
        Object obj3 = obj2;
        if (NypfFTf3 == obj3) {
            NypfFTf3 = new efpfma(21);
            a9wpCYS3.IlzY9q(NypfFTf3);
        }
        xxxBs8 f6rOkeW2 = androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(fillElement, (dLG4I) NypfFTf3);
        boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(oeH2scV0n) | a9wpCYS3.l844Z(i) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.HFMOOd6dn(bcoboemnl) | a9wpCYS3.ADIKda(list) | a9wpCYS3.ADIKda(set2) | a9wpCYS3.ADIKda(set) | a9wpCYS3.ul9uLJUM(f2);
        Object NypfFTf4 = a9wpCYS3.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf4 == obj3) {
            c = 0;
            dLG4I dlg4i = new dLG4I() { // from class: EQc65x
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
                
                    if (r7.contains(java.lang.Long.valueOf(r7)) != false) goto L21;
                 */
                @Override // defpackage.dLG4I
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj4) {
                    MnRVUi mnRVUi3;
                    boolean Ads_z;
                    long j4;
                    boolean z2;
                    GH189hEdB gH189hEdB = (GH189hEdB) obj4;
                    gH189hEdB.getClass();
                    long longValue = ((Number) OeH2scV0n.this.f6rOkeW()).longValue();
                    int i4 = i;
                    boolean z3 = true;
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    long j5 = 500 / i4;
                    long j6 = j5 < 1 ? 1L : j5;
                    MnRVUi mnRVUi4 = mnRVUi2;
                    String str6 = mnRVUi4.f6rOkeW;
                    long j7 = mnRVUi4.ul9uLJUM;
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(str6, (String) bcoboemnl.getValue());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        long longValue2 = ((Number) it.next()).longValue();
                        if (longValue2 > mnRVUi4.l844Z || j7 > longValue2) {
                            mnRVUi3 = mnRVUi4;
                            Ads_z = z3;
                            j4 = j7;
                        } else {
                            if (efpUr) {
                                if (!set2.contains(Long.valueOf(longValue2))) {
                                }
                                z2 = z3;
                                float f11 = f2;
                                float wZgCypW = TimelineKeyframeEngine.wZgCypW(longValue2, f11) - TimelineKeyframeEngine.wZgCypW(j7, f11);
                                j4 = j7;
                                mnRVUi3 = mnRVUi4;
                                Ads_z = true;
                                Timeline_an1.wG8XtF(gH189hEdB, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(wZgCypW) << 32), gH189hEdB.JYycKj(dU0AlgD.ul9uLJUM), z2, 0L, 0L, true, false, !z2 && Math.abs(longValue2 - longValue) <= j6, 88);
                            }
                            z2 = false;
                            float f112 = f2;
                            float wZgCypW2 = TimelineKeyframeEngine.wZgCypW(longValue2, f112) - TimelineKeyframeEngine.wZgCypW(j7, f112);
                            j4 = j7;
                            mnRVUi3 = mnRVUi4;
                            Ads_z = true;
                            Timeline_an1.wG8XtF(gH189hEdB, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(wZgCypW2) << 32), gH189hEdB.JYycKj(dU0AlgD.ul9uLJUM), z2, 0L, 0L, true, false, !z2 && Math.abs(longValue2 - longValue) <= j6, 88);
                        }
                        j7 = j4;
                        mnRVUi4 = mnRVUi3;
                        z3 = Ads_z;
                    }
                    return RHta768t.f6rOkeW;
                }
            };
            list2 = list;
            bcoboemnl13 = bcoboemnl;
            f3 = f2;
            i2 = i;
            a9wpCYS3.IlzY9q(dlg4i);
            NypfFTf4 = dlg4i;
        } else {
            list2 = list;
            bcoboemnl13 = bcoboemnl;
            f3 = f2;
            i2 = i;
            c = 0;
        }
        EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf4, a9wpCYS3, 6);
        a9wpCYS3.rinpGNjq6(17800915);
        int i4 = 0;
        for (Object obj4 : list2) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            long longValue = ((Number) obj4).longValue();
            if ((longValue > j3 || j2 > longValue) && ((num = (Integer) bcoboemnl18.getValue()) == null || num.intValue() != i4)) {
                i3 = i5;
                a9wpCYS2 = a9wpCYS3;
                obj = obj3;
                ag92vGOx1 = ag92vGOx12;
                str = str5;
                c2 = c;
            } else {
                a9wpCYS3.QsFrG(195117184, Integer.valueOf(i4));
                bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(Long.valueOf(longValue), a9wpCYS3);
                if (i4 != 0) {
                    int i6 = i4 - 1;
                    if (((Number) list2.get(i6)).longValue() >= j2) {
                        f4 = ((zoc2E) Timeline_vOY1MgJ.BeCsUfuE(new zoc2E(14.0f), new zoc2E(LyrUgTu(longValue - ((Number) list2.get(i6)).longValue(), f10) / 2.0f))).ADIKda;
                        if (i4 != list.size() - 1 || ((Number) list.get(i5)).longValue() > j3) {
                            str2 = str5;
                            f5 = 14.0f;
                        } else {
                            str2 = str5;
                            f5 = ((zoc2E) Timeline_vOY1MgJ.BeCsUfuE(new zoc2E(14.0f), new zoc2E(LyrUgTu(((Number) list.get(i5)).longValue() - longValue, f10) / 2.0f))).ADIKda;
                        }
                        ul9uLJUM = a9wpCYS3.ul9uLJUM(f3) | a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.ul9uLJUM(f4);
                        Object NypfFTf5 = a9wpCYS3.NypfFTf();
                        if (!ul9uLJUM || NypfFTf5 == obj3) {
                            float f11 = f4;
                            bcoboemnl14 = nxY6Wnl2;
                            i3 = i5;
                            px9qktk = new px9QktK(bcoboemnl14, mnRVUi, f11, f3, 3);
                            mnRVUi2 = mnRVUi;
                            f6 = f11;
                            UI_f7 = f3;
                            a9wpCYS3.IlzY9q(px9qktk);
                        } else {
                            i3 = i5;
                            f6 = f4;
                            bcoboemnl14 = nxY6Wnl2;
                            px9qktk = NypfFTf5;
                            UI_f7 = f3;
                        }
                        xxxBs8 ul9uLJUM3 = MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx12, (dLG4I) px9qktk);
                        zoc2e = new zoc2E(f6 + f5);
                        zoc2e2 = new zoc2E(1.0f);
                        if (zoc2e.compareTo(zoc2e2) < 0) {
                            zoc2e = zoc2e2;
                        }
                        K9OlLG = K1RHrz.K9OlLG(ul9uLJUM3, zoc2e.ADIKda, 24.0f);
                        valueOf = Float.valueOf(((Number) bcoboemnl12.getValue()).floatValue());
                        HFMOOd6dn = a9wpCYS3.HFMOOd6dn(bcoboemnl2) | a9wpCYS3.HFMOOd6dn(bcoboemnl3) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.HFMOOd6dn(bcoboemnl13) | a9wpCYS3.HFMOOd6dn(bcoboemnl4) | a9wpCYS3.HFMOOd6dn(bcoboemnl14) | a9wpCYS3.HFMOOd6dn(bcoboemnl5);
                        Object NypfFTf6 = a9wpCYS3.NypfFTf();
                        if (!HFMOOd6dn || NypfFTf6 == obj3) {
                            xxxbs8 = K9OlLG;
                            bcOBOeMNL bcoboemnl20 = bcoboemnl14;
                            MnRVUi mnRVUi3 = mnRVUi2;
                            f8 = valueOf;
                            bcoboemnl15 = bcoboemnl13;
                            oXLWpvpDx = new PoseTrack_OXLWpvpDx(mnRVUi3, bcoboemnl20, bcoboemnl2, bcoboemnl3, bcoboemnl15, bcoboemnl4, bcoboemnl5);
                            mnRVUi2 = mnRVUi3;
                            bcoboemnl14 = bcoboemnl20;
                            a9wpCYS3.IlzY9q(oXLWpvpDx);
                        } else {
                            oXLWpvpDx = NypfFTf6;
                            xxxbs8 = K9OlLG;
                            f8 = valueOf;
                            bcoboemnl15 = bcoboemnl13;
                        }
                        str3 = str2;
                        whjgU2 = PoseTrack_xSvDYbMr.whjgU(xxxbs8, str3, f8, (PointerInputEventHandler) oXLWpvpDx);
                        valueOf2 = Float.valueOf(((Number) bcoboemnl12.getValue()).floatValue());
                        bcoboemnl16 = bcoboemnl19;
                        bcOBOeMNL bcoboemnl21 = bcoboemnl14;
                        HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(bcoboemnl10) | a9wpCYS3.l844Z(i4) | a9wpCYS3.HFMOOd6dn(bcoboemnl14) | a9wpCYS3.HFMOOd6dn(bcoboemnl6) | a9wpCYS3.HFMOOd6dn(bcoboemnl15) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.HFMOOd6dn(bcoboemnl16) | a9wpCYS3.HFMOOd6dn(bcoboemnl7) | a9wpCYS3.HFMOOd6dn(bcoboemnl8) | a9wpCYS3.HFMOOd6dn(bcoboemnl9) | a9wpCYS3.ul9uLJUM(UI_f7) | a9wpCYS3.UgSSdblux(j) | a9wpCYS3.l844Z(i2) | a9wpCYS3.HFMOOd6dn(bcoboemnl11);
                        NypfFTf = a9wpCYS3.NypfFTf();
                        if (!HFMOOd6dn2 || NypfFTf == obj3) {
                            Ads_f9 = valueOf2;
                            xxxbs82 = whjgU2;
                            str4 = str3;
                            a9wpCYS2 = a9wpCYS3;
                            obj = obj3;
                            ag92vGOx1 = ag92vGOx12;
                            c2 = 0;
                            bcOBOeMNL bcoboemnl22 = bcoboemnl15;
                            bcOBOeMNL bcoboemnl23 = bcoboemnl18;
                            NypfFTf = new PoseTrack_n5qjwOps(i4, bcoboemnl21, mnRVUi2, bcoboemnl16, bcoboemnl23, bcoboemnl6, bcoboemnl22, bcoboemnl7, bcoboemnl8, bcoboemnl9, UI_f7, j, i2, bcoboemnl10, bcoboemnl11);
                            bcoboemnl19 = bcoboemnl16;
                            bcoboemnl18 = bcoboemnl23;
                            a9wpCYS2.IlzY9q(NypfFTf);
                        } else {
                            Ads_f9 = valueOf2;
                            xxxbs82 = whjgU2;
                            str4 = str3;
                            bcoboemnl19 = bcoboemnl16;
                            a9wpCYS2 = a9wpCYS3;
                            obj = obj3;
                            ag92vGOx1 = ag92vGOx12;
                            c2 = 0;
                        }
                        str = str4;
                        wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.whjgU(xxxbs82, str, Ads_f9, (PointerInputEventHandler) NypfFTf), a9wpCYS2, 0);
                        a9wpCYS2.VqSO4Lt(false);
                    }
                }
                f4 = 14.0f;
                if (i4 != list.size() - 1) {
                }
                str2 = str5;
                f5 = 14.0f;
                ul9uLJUM = a9wpCYS3.ul9uLJUM(f3) | a9wpCYS3.HFMOOd6dn(nxY6Wnl2) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.ul9uLJUM(f4);
                Object NypfFTf52 = a9wpCYS3.NypfFTf();
                if (ul9uLJUM) {
                }
                float f112 = f4;
                bcoboemnl14 = nxY6Wnl2;
                i3 = i5;
                px9qktk = new px9QktK(bcoboemnl14, mnRVUi, f112, f3, 3);
                mnRVUi2 = mnRVUi;
                f6 = f112;
                UI_f7 = f3;
                a9wpCYS3.IlzY9q(px9qktk);
                xxxBs8 ul9uLJUM32 = MediaCodec_X5PRUel.ul9uLJUM(ag92vGOx12, (dLG4I) px9qktk);
                zoc2e = new zoc2E(f6 + f5);
                zoc2e2 = new zoc2E(1.0f);
                if (zoc2e.compareTo(zoc2e2) < 0) {
                }
                K9OlLG = K1RHrz.K9OlLG(ul9uLJUM32, zoc2e.ADIKda, 24.0f);
                valueOf = Float.valueOf(((Number) bcoboemnl12.getValue()).floatValue());
                HFMOOd6dn = a9wpCYS3.HFMOOd6dn(bcoboemnl2) | a9wpCYS3.HFMOOd6dn(bcoboemnl3) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.HFMOOd6dn(bcoboemnl13) | a9wpCYS3.HFMOOd6dn(bcoboemnl4) | a9wpCYS3.HFMOOd6dn(bcoboemnl14) | a9wpCYS3.HFMOOd6dn(bcoboemnl5);
                Object NypfFTf62 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn) {
                }
                xxxbs8 = K9OlLG;
                bcOBOeMNL bcoboemnl202 = bcoboemnl14;
                MnRVUi mnRVUi32 = mnRVUi2;
                f8 = valueOf;
                bcoboemnl15 = bcoboemnl13;
                oXLWpvpDx = new PoseTrack_OXLWpvpDx(mnRVUi32, bcoboemnl202, bcoboemnl2, bcoboemnl3, bcoboemnl15, bcoboemnl4, bcoboemnl5);
                mnRVUi2 = mnRVUi32;
                bcoboemnl14 = bcoboemnl202;
                a9wpCYS3.IlzY9q(oXLWpvpDx);
                str3 = str2;
                whjgU2 = PoseTrack_xSvDYbMr.whjgU(xxxbs8, str3, f8, (PointerInputEventHandler) oXLWpvpDx);
                valueOf2 = Float.valueOf(((Number) bcoboemnl12.getValue()).floatValue());
                bcoboemnl16 = bcoboemnl19;
                bcOBOeMNL bcoboemnl212 = bcoboemnl14;
                HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(bcoboemnl10) | a9wpCYS3.l844Z(i4) | a9wpCYS3.HFMOOd6dn(bcoboemnl14) | a9wpCYS3.HFMOOd6dn(bcoboemnl6) | a9wpCYS3.HFMOOd6dn(bcoboemnl15) | a9wpCYS3.ADIKda(mnRVUi2) | a9wpCYS3.HFMOOd6dn(bcoboemnl16) | a9wpCYS3.HFMOOd6dn(bcoboemnl7) | a9wpCYS3.HFMOOd6dn(bcoboemnl8) | a9wpCYS3.HFMOOd6dn(bcoboemnl9) | a9wpCYS3.ul9uLJUM(UI_f7) | a9wpCYS3.UgSSdblux(j) | a9wpCYS3.l844Z(i2) | a9wpCYS3.HFMOOd6dn(bcoboemnl11);
                NypfFTf = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn2) {
                }
                Ads_f9 = valueOf2;
                xxxbs82 = whjgU2;
                str4 = str3;
                a9wpCYS2 = a9wpCYS3;
                obj = obj3;
                ag92vGOx1 = ag92vGOx12;
                c2 = 0;
                bcOBOeMNL bcoboemnl222 = bcoboemnl15;
                bcOBOeMNL bcoboemnl232 = bcoboemnl18;
                NypfFTf = new PoseTrack_n5qjwOps(i4, bcoboemnl212, mnRVUi2, bcoboemnl16, bcoboemnl232, bcoboemnl6, bcoboemnl222, bcoboemnl7, bcoboemnl8, bcoboemnl9, UI_f7, j, i2, bcoboemnl10, bcoboemnl11);
                bcoboemnl19 = bcoboemnl16;
                bcoboemnl18 = bcoboemnl232;
                a9wpCYS2.IlzY9q(NypfFTf);
                str = str4;
                wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.whjgU(xxxbs82, str, Ads_f9, (PointerInputEventHandler) NypfFTf), a9wpCYS2, 0);
                a9wpCYS2.VqSO4Lt(false);
            }
            i2 = i;
            bcoboemnl13 = bcoboemnl;
            f3 = f2;
            mnRVUi2 = mnRVUi;
            list2 = list;
            a9wpCYS3 = a9wpCYS2;
            str5 = str;
            ag92vGOx12 = ag92vGOx1;
            obj3 = obj;
            i4 = i3;
            c = c2;
            f10 = f;
        }
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
        a9wpCYS4.VqSO4Lt(false);
        a9wpCYS4.VqSO4Lt(true);
    }

    public static final float qLct9R1Ik(bcOBOeMNL bcoboemnl, String str) {
        zoc2E zoc2e = (zoc2E) ((Map) bcoboemnl.getValue()).get(str);
        if (zoc2e != null) {
            return zoc2e.ADIKda;
        }
        return 24.0f;
    }

    public static final Analytics_xm rDKpR1(int i, long j) {
        if (i < 1) {
            i = 1;
        }
        if (j < 0) {
            j = 0;
        }
        long j2 = i;
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((j * j2) / 1000.0d);
        long j3 = RJNeFuOXC / j2;
        int max = Math.max(2, String.valueOf(i - 1).length());
        String ETXmI = v9PYFr2V.ETXmI(FrFCZD.RJNeFuOXC(2, String.valueOf(j3 / 60)), FrFCZD.RJNeFuOXC(2, String.valueOf(j3 % 60)), FrFCZD.RJNeFuOXC(max, String.valueOf(RJNeFuOXC % j2)));
        return new Analytics_xm(ETXmI, 8, MediaCodec_L8WylxF6.v1apS(Integer.valueOf((ETXmI.length() - max) - 3), Integer.valueOf((ETXmI.length() - max) - 1)));
    }

    public static final void rGxYDgGQl(final String str, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        String str2;
        final OeH2scV0n oeH2scV0n2;
        final xxxBs8 xxxbs82;
        final int i2;
        Graphics_Q4i0V2 q4i0V2;
        a9wpCYS.tGbU5au(-594262662);
        int i3 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            int i4 = 6;
            int i5 = (i3 & 14) ^ 6;
            boolean Ads_z = (i5 > 4 && a9wpCYS.HFMOOd6dn(str)) || (i3 & 6) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                ZiYF2Xle ziYF2Xle = Graphics_jYbosTTwe.f6rOkeW;
                synchronized (ziYF2Xle) {
                    q4i0V2 = (Graphics_Q4i0V2) ziYF2Xle.get(str);
                }
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(q4i0V2 != null ? q4i0V2.f6rOkeW : null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn = ((i5 > 4 && a9wpCYS.HFMOOd6dn(str)) || (i3 & 6) == 4) | a9wpCYS.HFMOOd6dn(bcoboemnl);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == FIgRr.f6rOkeW) {
                NypfFTf2 = new Graphics_SYh6MeMC(str, bcoboemnl, (Skjdi) null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, str);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn((Bitmap) bcoboemnl.getValue());
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == FIgRr.f6rOkeW) {
                Bitmap bitmap = (Bitmap) bcoboemnl.getValue();
                Object d1cbl = bitmap != null ? new Graphics_d1CbL(bitmap) : null;
                a9wpCYS.IlzY9q(d1cbl);
                NypfFTf3 = d1cbl;
            }
            Object obj = (Graphics_d1CbL) NypfFTf3;
            if (obj == null) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i6 = 0;
                    v1apS.ul9uLJUM = new HZG6iE9(str, oeH2scV0n, xxxbs8, i, i6) { // from class: O3pNC
                        public final /* synthetic */ String AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ xxxBs8 ETXmI;
                        public final /* synthetic */ OeH2scV0n QVd7WzeM;

                        {
                            this.ADIKda = i6;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            xxxBs8 xxxbs83 = this.ETXmI;
                            OeH2scV0n oeH2scV0n3 = this.QVd7WzeM;
                            String str3 = this.AAWjF6fH;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                            ((Integer) obj3).getClass();
                            switch (i7) {
                                case 0:
                                    TimelineKeyframeEngine.rGxYDgGQl(str3, oeH2scV0n3, xxxbs83, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(385));
                                    break;
                                default:
                                    TimelineKeyframeEngine.rGxYDgGQl(str3, oeH2scV0n3, xxxbs83, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(385));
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
            str2 = str;
            oeH2scV0n2 = oeH2scV0n;
            boolean z2 = false;
            i2 = i;
            boolean ADIKda = a9wpCYS.ADIKda(obj);
            if ((i3 & Token.DOT) == 32) {
                z2 = true;
            }
            boolean z3 = ADIKda | z2;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf4 == FIgRr.f6rOkeW) {
                NypfFTf4 = new Graphics_LOUczobE(obj, i4, oeH2scV0n2);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf4, a9wpCYS, 6);
        } else {
            str2 = str;
            oeH2scV0n2 = oeH2scV0n;
            xxxbs82 = xxxbs8;
            i2 = i;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final String str3 = str2;
            final int i7 = 1;
            v1apS2.ul9uLJUM = new HZG6iE9(str3, oeH2scV0n2, xxxbs82, i2, i7) { // from class: O3pNC
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ xxxBs8 ETXmI;
                public final /* synthetic */ OeH2scV0n QVd7WzeM;

                {
                    this.ADIKda = i7;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    int i72 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    xxxBs8 xxxbs83 = this.ETXmI;
                    OeH2scV0n oeH2scV0n3 = this.QVd7WzeM;
                    String str32 = this.AAWjF6fH;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    ((Integer) obj3).getClass();
                    switch (i72) {
                        case 0:
                            TimelineKeyframeEngine.rGxYDgGQl(str32, oeH2scV0n3, xxxbs83, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(385));
                            break;
                        default:
                            TimelineKeyframeEngine.rGxYDgGQl(str32, oeH2scV0n3, xxxbs83, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(385));
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    public static final long rj2oTU(RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, RIs4oPKOG rIs4oPKOG2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, boolean Ads_z, float f, float f2) {
        int tbvUv;
        if (Ads_z) {
            float JYycKj = rIs4oPKOG.JYycKj(f);
            String str = (String) bcoboemnl.getValue();
            float f3 = ezDzCv6;
            if (str != null) {
                float f4 = -1.0f;
                float f5 = 0.0f;
                float f6 = 0.0f;
                for (MnRVUi mnRVUi : (List) bcoboemnl2.getValue()) {
                    float JYycKj2 = rIs4oPKOG2.JYycKj(qLct9R1Ik(bcoboemnl3, mnRVUi.f6rOkeW));
                    if (((Set) bcoboemnl4.getValue()).contains(mnRVUi.f6rOkeW)) {
                        if (f4 < ezDzCv6) {
                            f4 = f5;
                        }
                        f6 = f5 + JYycKj2;
                    }
                    f5 += JYycKj2;
                }
                if (f4 >= ezDzCv6) {
                    f3 = EffectDef_p54LN8d.j8bBm6Bc(((Number) bcoboemnl5.getValue()).floatValue(), -f4, f5 - f6);
                }
            }
            tbvUv = ModelVideoImportPipeline.JYycKj(JYycKj + f3);
        } else {
            tbvUv = rIs4oPKOG.tbvUv(f2);
        }
        return tbvUv & 4294967295L;
    }

    public static final float u7AVZt5(i54hsDt i54hsdt, DataModel_j7erPF j7erpf, DataModel_j7erPF j7erpf2, float f) {
        float l844Z = i54hsdt.UgSSdblux.l844Z(f);
        float f2 = f - l844Z;
        float f3 = ezDzCv6;
        if (f2 >= ezDzCv6 || j7erpf.HFMOOd6dn() >= ezDzCv6) {
            return l844Z;
        }
        float HFMOOd6dn = j7erpf.HFMOOd6dn() - f2;
        if (HFMOOd6dn <= ezDzCv6) {
            f3 = HFMOOd6dn;
        }
        float HFMOOd6dn2 = (j7erpf.HFMOOd6dn() - f3) + l844Z;
        j7erpf.ADIKda(f3);
        j7erpf2.ADIKda(f3);
        return HFMOOd6dn2;
    }

    public static final float ul9uLJUM(bcOBOeMNL bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v1apS(List[] listArr, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, String str) {
        Object obj;
        String str2;
        Object obj2;
        MnRVUi mnRVUi;
        Object obj3;
        float f;
        float floatValue = ((Number) bcoboemnl.getValue()).floatValue();
        float f2 = ezDzCv6;
        if (floatValue == ezDzCv6 || ((List) bcoboemnl2.getValue()) == listArr[0]) {
            return;
        }
        boolean Ads_z = ((Number) bcoboemnl.getValue()).floatValue() > ezDzCv6;
        List<MnRVUi> list = (List) bcoboemnl2.getValue();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (MnRVUi mnRVUi2 : list) {
            arrayList.add(new I4m96r(mnRVUi2.f6rOkeW, mnRVUi2.LyrUgTu));
        }
        List list2 = (List) bcoboemnl3.getValue();
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(((MnRVUi) it.next()).f6rOkeW);
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj4 = arrayList.get(i2);
            i2++;
            if (EffectDef_kpF3wsvz.efpUr(((I4m96r) obj4).f6rOkeW, str)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            String str3 = ((I4m96r) arrayList.get(i)).whjgU;
            Iterator it2 = (Ads_z ? EffectDef_p54LN8d.rinpGNjq6(i + 1, arrayList.size()) : EffectDef_p54LN8d.udFZ2CUi(i - 1, 0)).iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it2;
                if (!vga4y9fVar.QVd7WzeM) {
                    obj = null;
                    break;
                }
                obj = vga4y9fVar.next();
                I4m96r i4m96r = (I4m96r) arrayList.get(((Number) obj).intValue());
                if (hashSet.contains(i4m96r.f6rOkeW) && (EffectDef_kpF3wsvz.efpUr(i4m96r.whjgU, str3) || (!Ads_z && EffectDef_kpF3wsvz.efpUr(i4m96r.f6rOkeW, str3)))) {
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num != null) {
                str2 = ((I4m96r) arrayList.get(num.intValue())).f6rOkeW;
                if (str2 != null) {
                    mnRVUi = null;
                } else {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj2 = it3.next();
                            if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj2).f6rOkeW, str2)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    mnRVUi = (MnRVUi) obj2;
                }
                if (mnRVUi != null) {
                    return;
                }
                String str4 = mnRVUi.f6rOkeW;
                List<MnRVUi> list3 = (List) bcoboemnl2.getValue();
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                for (MnRVUi mnRVUi3 : list3) {
                    arrayList2.add(new I4m96r(mnRVUi3.f6rOkeW, mnRVUi3.LyrUgTu));
                }
                LinkedHashSet NypfFTf = Timeline_lEaEuxc.NypfFTf(str4, arrayList2);
                Iterator it4 = ((List) bcoboemnl2.getValue()).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj3 = it4.next();
                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj3).f6rOkeW, str)) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                MnRVUi mnRVUi4 = (MnRVUi) obj3;
                if (EffectDef_kpF3wsvz.efpUr(mnRVUi4 != null ? mnRVUi4.LyrUgTu : null, str4)) {
                    f = qLct9R1Ik(bcoboemnl4, str4);
                } else {
                    List list4 = (List) bcoboemnl3.getValue();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : list4) {
                        if (NypfFTf.contains(((MnRVUi) obj5).f6rOkeW)) {
                            arrayList3.add(obj5);
                        }
                    }
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList3.get(i3);
                        i3++;
                        f2 += qLct9R1Ik(bcoboemnl4, ((MnRVUi) obj6).f6rOkeW);
                    }
                    f = f2;
                }
                float JYycKj = rIs4oPKOG.JYycKj(f / 2.0f);
                if (Ads_z) {
                    if (((Number) bcoboemnl.getValue()).floatValue() <= JYycKj) {
                        return;
                    }
                } else if (((Number) bcoboemnl.getValue()).floatValue() >= (-JYycKj)) {
                    return;
                }
                listArr[0] = (List) bcoboemnl2.getValue();
                if (((Boolean) ((GDlMcAC) bcoboemnl5.getValue()).whjgU(str, str4, Boolean.valueOf(Ads_z))).booleanValue()) {
                    float JYycKj2 = rIs4oPKOG.JYycKj(f);
                    float floatValue2 = ((Number) bcoboemnl.getValue()).floatValue();
                    if (Ads_z) {
                        JYycKj2 = -JYycKj2;
                    }
                    bcoboemnl.setValue(Float.valueOf(floatValue2 + JYycKj2));
                    return;
                }
                return;
            }
        }
        str2 = null;
        if (str2 != null) {
        }
        if (mnRVUi != null) {
        }
    }

    public static final k9aSAXlAz wDcZsq() {
        return (k9aSAXlAz) whjgU.getValue();
    }

    public static final String wG8XtF(bcOBOeMNL bcoboemnl, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl2, float f) {
        List<MnRVUi> list = (List) bcoboemnl.getValue();
        float f2 = ezDzCv6;
        for (MnRVUi mnRVUi : list) {
            f2 += rIs4oPKOG.JYycKj(qLct9R1Ik(bcoboemnl2, mnRVUi.f6rOkeW));
            if (f < f2) {
                return mnRVUi.f6rOkeW;
            }
        }
        MnRVUi mnRVUi2 = (MnRVUi) BVWVeKmIb.NrZbcH(list);
        if (mnRVUi2 != null) {
            return mnRVUi2.f6rOkeW;
        }
        return null;
    }

    public static final float wZgCypW(long j, float f) {
        return (j / 1000.0f) * f;
    }

    public static final int whjgU(Map map, dLG4I dlg4i, Map map2, Set set, Set set2, HZG6iE9 hZG6iE9, String str) {
        return ezDzCv6(map, dlg4i, map2, set, set2, hZG6iE9, str).size() * 24;
    }

    public static final float yzolvGg(float f, float f2, OeH2scV0n oeH2scV0n, int i, bcOBOeMNL bcoboemnl) {
        return f - ((AAWjF6fH(i, oeH2scV0n, bcoboemnl) / 1000.0f) * f2);
    }
}
