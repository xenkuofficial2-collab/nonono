package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_wQ9Vct4zY {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new DataModel_yluye(shc8cS.PERCENTAGE, "Percentage"), new DataModel_yluye(shc8cS.INDEX, "Index"));
    public static final List whjgU = oq9Xze3p.w1oFEcp8(new DataModel_yluye(YUcJTl.CHARACTERS, "Characters"), new DataModel_yluye(YUcJTl.CHARACTERS_EXCLUDING_SPACES, "Characters Excluding Spaces"), new DataModel_yluye(YUcJTl.WORDS, "Words"), new DataModel_yluye(YUcJTl.LINES, "Lines"));
    public static final List ezDzCv6 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(uWIsa4O.ADD, "Add"), new DataModel_yluye(uWIsa4O.SUBTRACT, "Subtract"), new DataModel_yluye(uWIsa4O.INTERSECT, "Intersect"), new DataModel_yluye(uWIsa4O.MIN, "Min"), new DataModel_yluye(uWIsa4O.MAX, "Max"), new DataModel_yluye(uWIsa4O.DIFFERENCE, "Difference"));
    public static final List ul9uLJUM = oq9Xze3p.w1oFEcp8(new DataModel_yluye(QnTFb4O.SQUARE, "Square"), new DataModel_yluye(QnTFb4O.RAMP_UP, "Ramp Up"), new DataModel_yluye(QnTFb4O.RAMP_DOWN, "Ramp Down"), new DataModel_yluye(QnTFb4O.TRIANGLE, "Triangle"), new DataModel_yluye(QnTFb4O.ROUND, "Round"), new DataModel_yluye(QnTFb4O.SMOOTH, "Smooth"));
    public static final List l844Z = oq9Xze3p.w1oFEcp8(new DataModel_yluye(IjaeLF.BEFORE_AND_AFTER, "Before & After"), new DataModel_yluye(IjaeLF.BEFORE, "Before"), new DataModel_yluye(IjaeLF.AFTER, "After"));
    public static final List UgSSdblux = oq9Xze3p.w1oFEcp8(new DataModel_yluye(dsyn3n.PER_CHARACTER, "Character"), new DataModel_yluye(dsyn3n.PER_WORD, "Word"), new DataModel_yluye(dsyn3n.PER_LINE, "Line"), new DataModel_yluye(dsyn3n.ALL, "All"));
    public static final float HFMOOd6dn = 150.0f;

    public static final long AAWjF6fH(Timeline_xsf5Ve8AE xsf5ve8ae, boolean Ads_z, long j) {
        xsf5ve8ae.getClass();
        List f6rOkeW2 = xsf5ve8ae.f6rOkeW(Ads_z ? WelpCxzvB.STROKE_COLOR : WelpCxzvB.FILL_COLOR);
        return QVd7WzeM(xsf5ve8ae, f6rOkeW2, j, 2) | (QVd7WzeM(xsf5ve8ae, f6rOkeW2, j, 0) << 16) | 4278190080L | (QVd7WzeM(xsf5ve8ae, f6rOkeW2, j, 1) << 8);
    }

    public static final Timeline_xsf5Ve8AE ADIKda(Timeline_xsf5Ve8AE xsf5ve8ae, boolean Ads_z, long j, long j2, long j3) {
        xsf5ve8ae.getClass();
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = xsf5ve8ae;
        int i = 0;
        for (Object obj : BVWVeKmIb.tDwmhV29(xsf5ve8ae.f6rOkeW(Ads_z ? WelpCxzvB.STROKE_COLOR : WelpCxzvB.FILL_COLOR), 3)) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            ixQaRVkBD ixqarvkbd = (ixQaRVkBD) obj;
            Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) eyVXRY.ADIKda;
            vrjPa5r vrjpa5r = new vrjPa5r(4, eyVXRY);
            nPYtsYGf npytsygf = new nPYtsYGf(11);
            Set set = DOQxh9.f6rOkeW;
            DOQxh9.ul9uLJUM(1, j3, vrjpa5r, npytsygf, ixqarvkbd, xsf5ve8ae2, iSrlW8ZYG.ADIKda).f6rOkeW((int) ((j >>> (16 - (i * 8))) & 255), j2);
            i = i2;
        }
        return (Timeline_xsf5Ve8AE) eyVXRY.ADIKda;
    }

    public static final String ETXmI(WelpCxzvB welpCxzvB) {
        welpCxzvB.getClass();
        switch (kdp7Bj.f6rOkeW[welpCxzvB.ordinal()]) {
            case 1:
                return "Anchor Point";
            case 2:
                return "Position";
            case 3:
                return "Scale";
            case 4:
                return "Skew";
            case 5:
                return "Rotation";
            case 6:
                return "Opacity";
            case 7:
                return "Fill Color";
            case 8:
                return "Fill HSB";
            case 9:
                return "Stroke Color";
            case 10:
                return "Stroke HSB";
            case 11:
                return "Character Offset";
            case 12:
                return "Blur";
            case 13:
                return "Tracking";
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static final void HFMOOd6dn(boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(846931972);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), false, null, null, oeH2scV0n, 15), TimelineKeyframeEngine.ezDzCv6, 4.0f, 1);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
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
            long j = XcKdE5p6S.nxY6Wnl;
            PoseTrack_SOH0xex.whjgU("Advanced", null, j, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597830, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            PoseTrack_kDhNd.f6rOkeW(Ads_z ? EffectDef_kg2B870dM.VqSO4Lt() : EffectDef_AzTh91e.YjE2wtb2(), null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), j, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IVpXi(Ads_z, oeH2scV0n, i, 2);
        }
    }

    public static final List LyrUgTu(final Timeline_xsf5Ve8AE xsf5ve8ae, final String str, final dLG4I dlg4i, clnTCv2M clntcv2m) {
        xsf5ve8ae.getClass();
        dlg4i.getClass();
        clntcv2m.getClass();
        ArrayList ezDzCv62 = xsf5ve8ae.HFMOOd6dn.ezDzCv6();
        int indexOf = ezDzCv62.indexOf(str);
        String v3ytl = clntcv2m.v3ytl(EffectDef_t4HKSl2w.l844Z(str));
        boolean Ads_z = false;
        Ads_z = false;
        final int i = Ads_z ? 1 : 0;
        final int i2 = 1;
        NEY1uf nEY1uf = new NEY1uf(v3ytl, true, new OeH2scV0n() { // from class: YP9tWU
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                OfhZnUJa f6rOkeW2;
                int i3 = i;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                String str2 = str;
                Timeline_xsf5Ve8AE xsf5ve8ae2 = xsf5ve8ae;
                dLG4I dlg4i2 = dlg4i;
                switch (i3) {
                    case 0:
                        xsf5ve8ae2.getClass();
                        String str3 = xsf5ve8ae2.f6rOkeW;
                        dsyn3n dsyn3nVar = dsyn3n.PER_CHARACTER;
                        zGxO7C zgxo7c = zGxO7C.EVO;
                        IjaeLF ijaeLF = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o2 = uWIsa4O.INTERSECT;
                        ijaeLF.getClass();
                        u3IbN2i.getClass();
                        shc8cs.getClass();
                        yUcJTl.getClass();
                        uwisa4o.getClass();
                        qnTFb4O.getClass();
                        uwisa4o2.getClass();
                        oq9Xze3p.w1oFEcp8(new All7tMVsF(0L, TimelineKeyframeEngine.ezDzCv6), new All7tMVsF(1000L, 1.0f));
                        str3.getClass();
                        dsyn3nVar.getClass();
                        zgxo7c.getClass();
                        Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae2;
                        for (ixQaRVkBD ixqarvkbd : MediaCodec_L8WylxF6.LyrUgTu(str2)) {
                            Timeline_xsf5Ve8AE AAWjF6fH = xsf5ve8ae3.AAWjF6fH(ixqarvkbd, iSrlW8ZYG.ADIKda);
                            float f = 100.0f;
                            switch (Av2RVuWm.f6rOkeW[ixqarvkbd.ordinal()]) {
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                    break;
                                case 2:
                                    f = 80.0f;
                                    continue;
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 18:
                                    break;
                                case 17:
                                    f = 2.0f;
                                    continue;
                                default:
                                    Float whjgU2 = ixqarvkbd.whjgU();
                                    if (whjgU2 != null) {
                                        f = whjgU2.floatValue();
                                        break;
                                    }
                                    break;
                            }
                            f = 0.0f;
                            xsf5ve8ae3 = AAWjF6fH.ADIKda(ixqarvkbd, f);
                        }
                        IjaeLF ijaeLF2 = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i2 = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs2 = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl2 = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o3 = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O2 = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o4 = uWIsa4O.INTERSECT;
                        ijaeLF2.getClass();
                        u3IbN2i2.getClass();
                        shc8cs2.getClass();
                        yUcJTl2.getClass();
                        uwisa4o3.getClass();
                        qnTFb4O2.getClass();
                        uwisa4o4.getClass();
                        OfhZnUJa ofhZnUJa = xsf5ve8ae3.HFMOOd6dn;
                        if (str2.equals("R1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, shc8cs2, yUcJTl2, uwisa4o3, qnTFb4O2, false, "", false, null, null, false, null, null, 129039);
                        } else if (str2.equals("W1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, uwisa4o4, yUcJTl2, false, null, null, 100351);
                        } else {
                            List list = ofhZnUJa.K9OlLG;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (!((QardIN) obj).whjgU().equals(str2)) {
                                    arrayList.add(obj);
                                }
                            }
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, arrayList, null, 98303);
                        }
                        OfhZnUJa ofhZnUJa2 = f6rOkeW2;
                        List list2 = ofhZnUJa2.VqSO4Lt;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (!EffectDef_kpF3wsvz.efpUr((String) obj2, str2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        dlg4i2.invoke(Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae3, null, null, null, false, false, OfhZnUJa.f6rOkeW(ofhZnUJa2, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, null, arrayList2, 65535), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535));
                        break;
                    case 1:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, -1));
                        break;
                    default:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, 1));
                        break;
                }
                return rHta768t;
            }
        });
        NEY1uf nEY1uf2 = new NEY1uf(clntcv2m.JDp16(), indexOf > 0, new OeH2scV0n() { // from class: YP9tWU
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                OfhZnUJa f6rOkeW2;
                int i3 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                String str2 = str;
                Timeline_xsf5Ve8AE xsf5ve8ae2 = xsf5ve8ae;
                dLG4I dlg4i2 = dlg4i;
                switch (i3) {
                    case 0:
                        xsf5ve8ae2.getClass();
                        String str3 = xsf5ve8ae2.f6rOkeW;
                        dsyn3n dsyn3nVar = dsyn3n.PER_CHARACTER;
                        zGxO7C zgxo7c = zGxO7C.EVO;
                        IjaeLF ijaeLF = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o2 = uWIsa4O.INTERSECT;
                        ijaeLF.getClass();
                        u3IbN2i.getClass();
                        shc8cs.getClass();
                        yUcJTl.getClass();
                        uwisa4o.getClass();
                        qnTFb4O.getClass();
                        uwisa4o2.getClass();
                        oq9Xze3p.w1oFEcp8(new All7tMVsF(0L, TimelineKeyframeEngine.ezDzCv6), new All7tMVsF(1000L, 1.0f));
                        str3.getClass();
                        dsyn3nVar.getClass();
                        zgxo7c.getClass();
                        Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae2;
                        for (ixQaRVkBD ixqarvkbd : MediaCodec_L8WylxF6.LyrUgTu(str2)) {
                            Timeline_xsf5Ve8AE AAWjF6fH = xsf5ve8ae3.AAWjF6fH(ixqarvkbd, iSrlW8ZYG.ADIKda);
                            float f = 100.0f;
                            switch (Av2RVuWm.f6rOkeW[ixqarvkbd.ordinal()]) {
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                    break;
                                case 2:
                                    f = 80.0f;
                                    continue;
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 18:
                                    break;
                                case 17:
                                    f = 2.0f;
                                    continue;
                                default:
                                    Float whjgU2 = ixqarvkbd.whjgU();
                                    if (whjgU2 != null) {
                                        f = whjgU2.floatValue();
                                        break;
                                    }
                                    break;
                            }
                            f = 0.0f;
                            xsf5ve8ae3 = AAWjF6fH.ADIKda(ixqarvkbd, f);
                        }
                        IjaeLF ijaeLF2 = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i2 = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs2 = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl2 = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o3 = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O2 = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o4 = uWIsa4O.INTERSECT;
                        ijaeLF2.getClass();
                        u3IbN2i2.getClass();
                        shc8cs2.getClass();
                        yUcJTl2.getClass();
                        uwisa4o3.getClass();
                        qnTFb4O2.getClass();
                        uwisa4o4.getClass();
                        OfhZnUJa ofhZnUJa = xsf5ve8ae3.HFMOOd6dn;
                        if (str2.equals("R1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, shc8cs2, yUcJTl2, uwisa4o3, qnTFb4O2, false, "", false, null, null, false, null, null, 129039);
                        } else if (str2.equals("W1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, uwisa4o4, yUcJTl2, false, null, null, 100351);
                        } else {
                            List list = ofhZnUJa.K9OlLG;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (!((QardIN) obj).whjgU().equals(str2)) {
                                    arrayList.add(obj);
                                }
                            }
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, arrayList, null, 98303);
                        }
                        OfhZnUJa ofhZnUJa2 = f6rOkeW2;
                        List list2 = ofhZnUJa2.VqSO4Lt;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (!EffectDef_kpF3wsvz.efpUr((String) obj2, str2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        dlg4i2.invoke(Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae3, null, null, null, false, false, OfhZnUJa.f6rOkeW(ofhZnUJa2, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, null, arrayList2, 65535), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535));
                        break;
                    case 1:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, -1));
                        break;
                    default:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, 1));
                        break;
                }
                return rHta768t;
            }
        });
        String TNCMbByD = clntcv2m.TNCMbByD();
        if (indexOf >= 0 && indexOf < ezDzCv62.size() - 1) {
            Ads_z = true;
        }
        final int i3 = 2;
        return oq9Xze3p.w1oFEcp8(nEY1uf, nEY1uf2, new NEY1uf(TNCMbByD, Ads_z, new OeH2scV0n() { // from class: YP9tWU
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                OfhZnUJa f6rOkeW2;
                int i32 = i3;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                String str2 = str;
                Timeline_xsf5Ve8AE xsf5ve8ae2 = xsf5ve8ae;
                dLG4I dlg4i2 = dlg4i;
                switch (i32) {
                    case 0:
                        xsf5ve8ae2.getClass();
                        String str3 = xsf5ve8ae2.f6rOkeW;
                        dsyn3n dsyn3nVar = dsyn3n.PER_CHARACTER;
                        zGxO7C zgxo7c = zGxO7C.EVO;
                        IjaeLF ijaeLF = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o2 = uWIsa4O.INTERSECT;
                        ijaeLF.getClass();
                        u3IbN2i.getClass();
                        shc8cs.getClass();
                        yUcJTl.getClass();
                        uwisa4o.getClass();
                        qnTFb4O.getClass();
                        uwisa4o2.getClass();
                        oq9Xze3p.w1oFEcp8(new All7tMVsF(0L, TimelineKeyframeEngine.ezDzCv6), new All7tMVsF(1000L, 1.0f));
                        str3.getClass();
                        dsyn3nVar.getClass();
                        zgxo7c.getClass();
                        Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae2;
                        for (ixQaRVkBD ixqarvkbd : MediaCodec_L8WylxF6.LyrUgTu(str2)) {
                            Timeline_xsf5Ve8AE AAWjF6fH = xsf5ve8ae3.AAWjF6fH(ixqarvkbd, iSrlW8ZYG.ADIKda);
                            float f = 100.0f;
                            switch (Av2RVuWm.f6rOkeW[ixqarvkbd.ordinal()]) {
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                    break;
                                case 2:
                                    f = 80.0f;
                                    continue;
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 18:
                                    break;
                                case 17:
                                    f = 2.0f;
                                    continue;
                                default:
                                    Float whjgU2 = ixqarvkbd.whjgU();
                                    if (whjgU2 != null) {
                                        f = whjgU2.floatValue();
                                        break;
                                    }
                                    break;
                            }
                            f = 0.0f;
                            xsf5ve8ae3 = AAWjF6fH.ADIKda(ixqarvkbd, f);
                        }
                        IjaeLF ijaeLF2 = IjaeLF.BEFORE_AND_AFTER;
                        U3IbN2i u3IbN2i2 = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        shc8cS shc8cs2 = shc8cS.PERCENTAGE;
                        YUcJTl yUcJTl2 = YUcJTl.CHARACTERS;
                        uWIsa4O uwisa4o3 = uWIsa4O.ADD;
                        QnTFb4O qnTFb4O2 = QnTFb4O.SQUARE;
                        uWIsa4O uwisa4o4 = uWIsa4O.INTERSECT;
                        ijaeLF2.getClass();
                        u3IbN2i2.getClass();
                        shc8cs2.getClass();
                        yUcJTl2.getClass();
                        uwisa4o3.getClass();
                        qnTFb4O2.getClass();
                        uwisa4o4.getClass();
                        OfhZnUJa ofhZnUJa = xsf5ve8ae3.HFMOOd6dn;
                        if (str2.equals("R1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, shc8cs2, yUcJTl2, uwisa4o3, qnTFb4O2, false, "", false, null, null, false, null, null, 129039);
                        } else if (str2.equals("W1")) {
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, uwisa4o4, yUcJTl2, false, null, null, 100351);
                        } else {
                            List list = ofhZnUJa.K9OlLG;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (!((QardIN) obj).whjgU().equals(str2)) {
                                    arrayList.add(obj);
                                }
                            }
                            f6rOkeW2 = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, arrayList, null, 98303);
                        }
                        OfhZnUJa ofhZnUJa2 = f6rOkeW2;
                        List list2 = ofhZnUJa2.VqSO4Lt;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (!EffectDef_kpF3wsvz.efpUr((String) obj2, str2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        dlg4i2.invoke(Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae3, null, null, null, false, false, OfhZnUJa.f6rOkeW(ofhZnUJa2, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, null, arrayList2, 65535), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535));
                        break;
                    case 1:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, -1));
                        break;
                    default:
                        dlg4i2.invoke(EffectDef_t4HKSl2w.K9OlLG(xsf5ve8ae2, str2, 1));
                        break;
                }
                return rHta768t;
            }
        }));
    }

    public static final long QVd7WzeM(Timeline_xsf5Ve8AE xsf5ve8ae, List list, long j, int i) {
        List list2 = o6XZn.f6rOkeW;
        return EffectDef_p54LN8d.Nz1TwXGk((int) o6XZn.l844Z(xsf5ve8ae, (ixQaRVkBD) list.get(i), j), 0, 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UgSSdblux(String str, String str2, String str3, float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str4;
        int i3;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS2;
        float f2;
        String str5;
        d1j8kzvbl v1apS;
        Object obj;
        boolean Ads_z;
        Object obj2;
        a9wpCYS.tGbU5au(1901788137);
        int i5 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i & 384) == 0) {
            str4 = str3;
            i5 |= a9wpCYS.HFMOOd6dn(str4) ? 256 : Token.CATCH;
            i3 = i2 & 8;
            if (i3 == 0) {
                i5 |= 3072;
            } else if ((i & 3072) == 0) {
                i5 |= a9wpCYS.ul9uLJUM(f) ? 2048 : 1024;
                i4 = (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | i5;
                byte Ads_b = 0;
                if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) != 9362)) {
                    String str6 = i6 != 0 ? "textIndex · textTotal · selectorValue" : str4;
                    float f3 = i3 != 0 ? 56.0f : f;
                    boolean z2 = (i4 & 14) == 4;
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    Object obj3 = FIgRr.f6rOkeW;
                    Object obj4 = NypfFTf;
                    if (z2 || NypfFTf == obj3) {
                        Object Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, str2));
                        a9wpCYS.IlzY9q(Nz1TwXGk);
                        obj4 = Nz1TwXGk;
                    }
                    bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                    if (!EffectDef_kpF3wsvz.efpUr(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH, str2) && ((TYxuuP) bcoboemnl.getValue()).ezDzCv6 == null) {
                        bcoboemnl.setValue(TYxuuP.whjgU((TYxuuP) bcoboemnl.getValue(), str2, 0L, 6));
                    }
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH);
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    Object obj5 = NypfFTf2;
                    if (HFMOOd6dn2 || NypfFTf2 == obj3) {
                        if (!FrFCZD.M2b6zB(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH)) {
                            xTCUf4aI xtcuf4ai = Qf2VXmZCY.f6rOkeW;
                            String str7 = ((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH;
                            str7.getClass();
                            nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) Qf2VXmZCY.f6rOkeW.getValue();
                            ConcurrentHashMap concurrentHashMap = nmrkhv7x2.ezDzCv6;
                            if (!FrFCZD.M2b6zB(str7)) {
                                Object obj6 = (String) concurrentHashMap.get(str7);
                                if (obj6 != null) {
                                    obj = obj6;
                                } else if (!nmrkhv7x2.whjgU.containsKey(str7)) {
                                    try {
                                        nmrkhv7x2.whjgU(str7);
                                    } catch (RhinoException e) {
                                        String ul9uLJUM2 = nmrKhv7X2.ul9uLJUM(e);
                                        concurrentHashMap.put(str7, ul9uLJUM2);
                                        obj = ul9uLJUM2;
                                    }
                                }
                                a9wpCYS.IlzY9q(obj);
                                obj5 = obj;
                            }
                        }
                        obj = null;
                        a9wpCYS.IlzY9q(obj);
                        obj5 = obj;
                    }
                    String str8 = (String) obj5;
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
                    msyZfDThs.whjgU.getClass();
                    OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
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
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    float f4 = f3;
                    PoseTrack_SOH0xex.whjgU("Amount Expression", null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597830, 0, 262058);
                    TYxuuP tYxuuP = (TYxuuP) bcoboemnl.getValue();
                    k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, lCFmWy0v.ETXmI, null, 0L, 0, 0L, null, 16777180);
                    T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
                    xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), f4, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.wZgCypW, kw71SC.whjgU(6.0f)), 10.0f, 8.0f);
                    boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | ((i4 & Token.DOT) == 32) | ((i4 & 57344) == 16384);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn3 || NypfFTf3 == obj3) {
                        Ads_z = true;
                        Object w8obxclly = new w8obxClLy(true ? 1 : 0, dlg4i, bcoboemnl, str2);
                        a9wpCYS.IlzY9q(w8obxclly);
                        obj2 = w8obxclly;
                    } else {
                        Ads_z = true;
                        obj2 = NypfFTf3;
                    }
                    boolean z3 = Ads_z;
                    ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) obj2, wZgCypW, false, k9asaxlaz, null, null, false, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS, 0, 24576, 49112);
                    PoseTrack_SOH0xex.whjgU(str8 == null ? str6 : str8, null, str8 != null ? XcKdE5p6S.YjE2wtb2 : XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262122);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(z3);
                    f2 = f4;
                    str5 = str6;
                } else {
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VIhQS3();
                    f2 = f;
                    str5 = str4;
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new dEegH(str, str2, str5, f2, dlg4i, i, i2);
                    return;
                }
                return;
            }
            i4 = (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | i5;
            byte b2 = 0;
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) != 9362)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS != null) {
            }
        }
        str4 = str3;
        i3 = i2 & 8;
        if (i3 == 0) {
        }
        i4 = (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | i5;
        byte EffectDef_b22 = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) != 9362)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
        }
    }

    public static final void ezDzCv6(dLG4I dlg4i, Timeline_xsf5Ve8AE xsf5ve8ae, String str, dLG4I dlg4i2) {
        dlg4i.invoke(EffectDef_t4HKSl2w.wZgCypW(xsf5ve8ae, str, dlg4i2));
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, clnTCv2M clntcv2m) {
        int i2;
        a9wpCYS.tGbU5au(497058014);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS.HFMOOd6dn(clntcv2m) : a9wpCYS.ADIKda(clntcv2m) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            EffectDef_dw.QVd7WzeM(oeH2scV0n, K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 0.62f), clntcv2m.zNSx0E(), EffectDef_a21.udFZ2CUi(), XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.kYyJL6z, ThemeColorManager.getOnAccentComposeColor(), 34.0f, 4.0f, 10.0f, EffectDef_swMCD5Wa.kYyJL6z(12), false, false, 14.0f, a9wpCYS, ((i2 >> 3) & 14) | 920346672, 3126, 4096);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(clntcv2m, oeH2scV0n, i, 21);
        }
    }

    public static final void l844Z(String str, List list, Object obj, List list2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        List list3;
        a9wpCYS.tGbU5au(1181211354);
        if ((i & 48) == 0) {
            i2 = (a9wpCYS.ADIKda(list) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(obj) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            list3 = list2;
            i3 |= a9wpCYS.ADIKda(list3) ? 2048 : 1024;
        } else {
            list3 = list2;
        }
        int i4 = i3 | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) != 9362)) {
            Iterator it = list.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                } else if (EffectDef_kpF3wsvz.efpUr(((DataModel_yluye) it.next()).ADIKda, obj)) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = i5 < 0 ? 0 : i5;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) ((DataModel_yluye) it2.next()).AAWjF6fH);
            }
            boolean ADIKda = a9wpCYS.ADIKda(list) | ((57344 & i4) == 16384);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Ubrh8(list, dlg4i);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            PoseTrack_uQ1bq0.ezDzCv6(str, i6, arrayList, (dLG4I) NypfFTf, false, false, false, null, false, false, null, list3, a9wpCYS, 6, (i4 >> 6) & Token.DOT, 2032);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Bg9QtG(str, list, obj, list2, dlg4i, i);
        }
    }

    public static final void pCMOplmOO(String str, boolean Ads_z, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-284871883);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PoseTrack_SOH0xex.whjgU(str, xxxbs8, ((FLGa5) fEI4tqi.f6rOkeW(Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rDKpR1, null, "ae_section_flash", a9wpCYS, 384, 10).getValue()).f6rOkeW, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597440 | ((i2 >> 3) & Token.DOT), 0, 262056);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new m6YU1MpE(i, 3, str, xxxbs8, Ads_z);
        }
    }

    public static final void ul9uLJUM(int i, ixQaRVkBD ixqarvkbd, dLG4I dlg4i, long j, long j2, Timeline_xsf5Ve8AE xsf5ve8ae, dLG4I dlg4i2, dLG4I dlg4i3, clnTCv2M clntcv2m, List list, int i2, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        boolean Ads_z;
        int i4 = (i3 & 2) != 0 ? i : i2;
        if (list.isEmpty()) {
            Ads_z = false;
            a9wpCYS.rinpGNjq6(767384064);
        } else {
            a9wpCYS.rinpGNjq6(1549186006);
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ixQaRVkBD ixqarvkbd2 = (ixQaRVkBD) it.next();
                arrayList.add(DOQxh9.ul9uLJUM(i4, j2, dlg4i2, dlg4i3, ixqarvkbd2, xsf5ve8ae, yzolvGg(xsf5ve8ae, ixqarvkbd2, dlg4i2, clntcv2m)));
            }
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(dlg4i) | a9wpCYS.l844Z(ixqarvkbd == null ? -1 : ixqarvkbd.ordinal());
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new syURw3(dlg4i, ixqarvkbd, 0);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Ads_z = false;
            EffectDef_rFNUJbAal.ul9uLJUM(arrayList, ixqarvkbd, (dLG4I) NypfFTf, j, j2, null, 4, null, a9wpCYS, 1572864, 160);
        }
        a9wpCYS.VqSO4Lt(Ads_z);
    }

    public static final Timeline_xsf5Ve8AE wZgCypW(Timeline_xsf5Ve8AE xsf5ve8ae, boolean Ads_z) {
        xsf5ve8ae.getClass();
        return (Ads_z && xsf5ve8ae.BeCsUfuE.isEmpty()) ? Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, xsf5ve8ae.qLct9R1Ik, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, true, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8650753, 65535) : Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Ads_z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8388609, 65535);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void whjgU(defpackage.Timeline_xsf5Ve8AE r88, long r89, long r91, defpackage.ixQaRVkBD r93, defpackage.dLG4I r94, defpackage.dLG4I r95, defpackage.dLG4I r96, defpackage.dLG4I r97, defpackage.OeH2scV0n r98, java.lang.String r99, defpackage.dLG4I r100, defpackage.OeH2scV0n r101, defpackage.PoseTrack_A9wpCYS r102, int r103, int r104) {
        /*
            Method dump skipped, instructions count: 3619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.PoseTrack_wQ9Vct4zY.whjgU(Timeline_xsf5Ve8AE, long, long, ixQaRVkBD, dLG4I, dLG4I, dLG4I, dLG4I, OeH2scV0n, java.lang.String, dLG4I, OeH2scV0n, PoseTrack_A9wpCYS, int, int):void");
    }

    public static final List yzolvGg(Timeline_xsf5Ve8AE xsf5ve8ae, ixQaRVkBD ixqarvkbd, dLG4I dlg4i, clnTCv2M clntcv2m) {
        Object obj;
        xsf5ve8ae.getClass();
        ixqarvkbd.getClass();
        dlg4i.getClass();
        clntcv2m.getClass();
        if (xsf5ve8ae.l844Z()) {
            String rGxYDgGQl = MediaCodec_L8WylxF6.rGxYDgGQl(ixqarvkbd);
            if (rGxYDgGQl != null) {
                return LyrUgTu(xsf5ve8ae, rGxYDgGQl, dlg4i, clntcv2m);
            }
            Iterator<E> it = WelpCxzvB.whjgU().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                WelpCxzvB welpCxzvB = (WelpCxzvB) obj;
                if (xsf5ve8ae.HFMOOd6dn.f6rOkeW.contains(welpCxzvB)) {
                    int i = kdp7Bj.f6rOkeW[welpCxzvB.ordinal()];
                    if ((i != 2 ? i != 3 ? i != 5 ? xsf5ve8ae.f6rOkeW(welpCxzvB) : oq9Xze3p.w1oFEcp8(ixQaRVkBD.FROM_ROTATION, ixQaRVkBD.FROM_ROT_X, ixQaRVkBD.FROM_ROT_Y) : oq9Xze3p.w1oFEcp8(ixQaRVkBD.FROM_SCALE, ixQaRVkBD.FROM_SCALE_Y) : oq9Xze3p.w1oFEcp8(ixQaRVkBD.FROM_POS_X, ixQaRVkBD.FROM_POS_Y, ixQaRVkBD.POS_Z)).contains(ixqarvkbd)) {
                        break;
                    }
                }
            }
            WelpCxzvB welpCxzvB2 = (WelpCxzvB) obj;
            if (welpCxzvB2 != null) {
                return Timeline_xc1.LjzdkTaiR(new NEY1uf(clntcv2m.v3ytl(ETXmI(welpCxzvB2)), true, new nSR5M(dlg4i, xsf5ve8ae, welpCxzvB2, 0)));
            }
        } else if (ixqarvkbd == ixQaRVkBD.FROM_SCALE || ixqarvkbd == ixQaRVkBD.FROM_SCALE_Y) {
            return Timeline_xc1.LjzdkTaiR(new NEY1uf(xsf5ve8ae.kYyJL6z ? clntcv2m.c2PS2zw() : clntcv2m.TPBS1O(), true, new x2dnb(dlg4i, xsf5ve8ae, 0)));
        }
        return iSrlW8ZYG.ADIKda;
    }
}
