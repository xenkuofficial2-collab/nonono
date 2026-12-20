package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.export.ExportCacheManager;
import com.google.mediapipe.proto.CalculatorProto;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_kg2B870dM {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static PKZt48 ETXmI;
    public static PKZt48 QVd7WzeM;
    public static PKZt48 pCMOplmOO;
    public static final ba1 ul9uLJUM;
    public static final ba1 whjgU;
    public static final EgQKZ f6rOkeW = EgQKZ.yzolvGg;
    public static j3Y7HY ezDzCv6 = new Analytics_js1(29);
    public static final int[] l844Z = {2002, 2000, 1920, 1601, 1600, CalculatorProto.CalculatorGraphConfig.OPTIONS_FIELD_NUMBER, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final MLInfer_p40 UgSSdblux = new MLInfer_p40(14);
    public static final ak0 HFMOOd6dn = new ak0(20);

    static {
        int i = 3;
        whjgU = new ba1("CLOSED", i);
        ul9uLJUM = new ba1("NO_VALUE", i);
    }

    public static final Object AAWjF6fH(sBrs9isV1 sbrs9isv1, OeH2scV0n oeH2scV0n, ZoQjxgQI zoQjxgQI) {
        Object obj;
        S5IhT oi1me3gJ;
        Object BeCsUfuE;
        wCoRN wcorn;
        if (((WPeoRG) sbrs9isv1).ADIKda.v1apS) {
            WPeoRG wPeoRG = (WPeoRG) sbrs9isv1;
            if (!wPeoRG.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG2 = wPeoRG.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(sbrs9isv1);
            loop0: while (true) {
                obj = null;
                if (tGbU5au == null) {
                    break;
                }
                if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 524288) != 0) {
                    while (wPeoRG2 != null) {
                        if ((wPeoRG2.QVd7WzeM & 524288) != 0) {
                            WPeoRG wPeoRG3 = wPeoRG2;
                            vu2EyTO vu2eyto = null;
                            while (wPeoRG3 != null) {
                                if (wPeoRG3 instanceof aj1jH7bH9) {
                                    obj = wPeoRG3;
                                    break loop0;
                                }
                                if ((wPeoRG3.QVd7WzeM & 524288) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                    int i = 0;
                                    for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                        if ((wPeoRG4.QVd7WzeM & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                wPeoRG3 = wPeoRG4;
                                            } else {
                                                if (vu2eyto == null) {
                                                    vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG3 != null) {
                                                    vu2eyto.ezDzCv6(wPeoRG3);
                                                    wPeoRG3 = null;
                                                }
                                                vu2eyto.ezDzCv6(wPeoRG4);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                            }
                        }
                        wPeoRG2 = wPeoRG2.yzolvGg;
                    }
                }
                tGbU5au = tGbU5au.O6GpiiET();
                wPeoRG2 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
            aj1jH7bH9 aj1jh7bh9 = (aj1jH7bH9) obj;
            if (aj1jh7bh9 != null && (BeCsUfuE = aj1jh7bh9.BeCsUfuE((oi1me3gJ = EffectDef_ts0.oi1me3gJ(sbrs9isv1)), new Ws0Rd(oeH2scV0n, 2, oi1me3gJ), zoQjxgQI)) == cHVQD.ADIKda) {
                return BeCsUfuE;
            }
        }
        return RHta768t.f6rOkeW;
    }

    public static void ABtCvv(tg0 tg0Var) {
        int pCMOplmOO2 = tg0Var.pCMOplmOO(6);
        if (pCMOplmOO2 < 2 || pCMOplmOO2 > 42) {
            throw y.whjgU(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(pCMOplmOO2)));
        }
        tg0Var.UgSSdblux(pCMOplmOO2 * 8);
    }

    public static float ADIKda(float f) {
        if (f <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
            return 1.0f;
        }
        return (float) Math.pow(2.0d, EffectDef_p54LN8d.j8bBm6Bc((float) Math.floor(ModelVideoImportPipeline.vm8bbaTX(f) + 0.01f), -6.0f, 6.0f));
    }

    public static File BeCsUfuE(File file, String str) {
        str.getClass();
        DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
        return new File(file, H6OWkXZ5h.VqSO4Lt("proj_", str, "_state.json"));
    }

    public static final PorterDuff.Mode DeqBrqJkz(int i) {
        return i == 0 ? PorterDuff.Mode.CLEAR : i == 1 ? PorterDuff.Mode.SRC : i == 2 ? PorterDuff.Mode.DST : i == 3 ? PorterDuff.Mode.SRC_OVER : i == 4 ? PorterDuff.Mode.DST_OVER : i == 5 ? PorterDuff.Mode.SRC_IN : i == 6 ? PorterDuff.Mode.DST_IN : i == 7 ? PorterDuff.Mode.SRC_OUT : i == 8 ? PorterDuff.Mode.DST_OUT : i == 9 ? PorterDuff.Mode.SRC_ATOP : i == 10 ? PorterDuff.Mode.DST_ATOP : i == 11 ? PorterDuff.Mode.XOR : i == 12 ? PorterDuff.Mode.ADD : i == 14 ? PorterDuff.Mode.SCREEN : i == 15 ? PorterDuff.Mode.OVERLAY : i == 16 ? PorterDuff.Mode.DARKEN : i == 17 ? PorterDuff.Mode.LIGHTEN : i == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static final URTwCe9Pt ETXmI(URTwCe9Pt uRTwCe9Pt, URTwCe9Pt uRTwCe9Pt2, boolean Ads_z) {
        Boolean bool = Boolean.FALSE;
        int i = 16;
        boolean booleanValue = ((Boolean) uRTwCe9Pt.AAWjF6fH(new EffectDef_XjXER(i), bool)).booleanValue();
        boolean booleanValue2 = ((Boolean) uRTwCe9Pt2.AAWjF6fH(new EffectDef_XjXER(i), bool)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return uRTwCe9Pt.rGxYDgGQl(uRTwCe9Pt2);
        }
        EffectDef_XjXER xjXER = new EffectDef_XjXER(17);
        eNIMli enimli = eNIMli.ADIKda;
        URTwCe9Pt uRTwCe9Pt3 = (URTwCe9Pt) uRTwCe9Pt.AAWjF6fH(xjXER, enimli);
        Object obj = uRTwCe9Pt2;
        if (booleanValue2) {
            obj = uRTwCe9Pt2.AAWjF6fH(new EffectDef_XjXER(18), enimli);
        }
        return uRTwCe9Pt3.rGxYDgGQl((URTwCe9Pt) obj);
    }

    public static void EdgpIq(tg0 tg0Var, kgHeKa6 kgheka6) {
        tg0Var.UgSSdblux(2);
        boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
        int pCMOplmOO2 = tg0Var.pCMOplmOO(8);
        for (int i = 0; i < pCMOplmOO2; i++) {
            tg0Var.UgSSdblux(2);
            if (tg0Var.HFMOOd6dn()) {
                tg0Var.UgSSdblux(5);
            }
            if (HFMOOd6dn2) {
                tg0Var.UgSSdblux(24);
            } else {
                if (tg0Var.HFMOOd6dn()) {
                    if (!tg0Var.HFMOOd6dn()) {
                        tg0Var.UgSSdblux(4);
                    }
                    kgheka6.ezDzCv6 = tg0Var.pCMOplmOO(6) + 1;
                }
                tg0Var.UgSSdblux(4);
            }
        }
        if (tg0Var.HFMOOd6dn()) {
            tg0Var.UgSSdblux(3);
            if (tg0Var.HFMOOd6dn()) {
                ABtCvv(tg0Var);
            }
        }
    }

    public static final long HFMOOd6dn(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, long j, float f) {
        long l844Z2 = l844Z(bcoboemnl, bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, j);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (l844Z2 >> 32)), f, Math.max(f, Float.intBitsToFloat((int) (j >> 32)) - f));
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (l844Z2 & 4294967295L)), f, Math.max(f, Float.intBitsToFloat((int) (j & 4294967295L)) - f));
        return (Float.floatToRawIntBits(j8bBm6Bc2) & 4294967295L) | (Float.floatToRawIntBits(j8bBm6Bc) << 32);
    }

    public static final ExtractedText HyZdy(TYxuuP tYxuuP) {
        ExtractedText extractedText = new ExtractedText();
        String str = tYxuuP.f6rOkeW.AAWjF6fH;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = tYxuuP.whjgU;
        extractedText.selectionStart = daAp3zg.UgSSdblux(j);
        extractedText.selectionEnd = daAp3zg.l844Z(j);
        extractedText.flags = !FrFCZD.EdgpIq(tYxuuP.f6rOkeW.AAWjF6fH, '\n') ? 1 : 0;
        return extractedText;
    }

    public static int IexGxNR(List list, Map map) {
        list.getClass();
        map.getClass();
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            int UgSSdblux2 = x81uH1X.UgSSdblux(wrzndvw.ADIKda, x81uH1X.UgSSdblux(wrzndvw.pCMOplmOO, (wrzndvw.ul9uLJUM.hashCode() + cJndfciT.ETXmI(i * 31, 31, wrzndvw.f6rOkeW)) * 31, 31), 31);
            String str = wrzndvw.AAWjF6fH;
            int hashCode = (EffectDef_kpF3wsvz.efpUr(map.get(wrzndvw.f6rOkeW), Boolean.FALSE) ? 1 : 0) + ((UgSSdblux2 + (str != null ? str.hashCode() : 0)) * 31);
            if (wrzndvw.ETXmI) {
                hashCode = (hashCode * 31) + 61;
            }
            i = hashCode;
        }
        return i;
    }

    public static PoseTrack_gUo9vfan JDp16(PoseTrack_gUo9vfan guo9vfan, Map map) {
        qkDvyY qkdvyy;
        guo9vfan.getClass();
        map.getClass();
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        if (bNCXrIt != null) {
            Float f = (Float) map.get("text:bevel");
            BNCXrIt f6rOkeW2 = BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f != null ? f.floatValue() : bNCXrIt.pCMOplmOO, null, null, 895);
            List list = Model3D_kWqxv.f6rOkeW;
            PoseTrack_gUo9vfan f6rOkeW3 = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, f6rOkeW2, null, null, null, null, null, null, null, null, 133955583);
            Float f2 = (Float) map.get("text:depth");
            return Model3D_kWqxv.pCMOplmOO(f6rOkeW3, f2 != null ? f2.floatValue() : f6rOkeW2.HFMOOd6dn);
        }
        vIMA6 vima6 = guo9vfan.v1apS;
        if (vima6 == null) {
            return guo9vfan;
        }
        qkDvyY qkdvyy2 = vima6.wZgCypW;
        float f3 = vima6.l844Z;
        float f4 = vima6.ul9uLJUM;
        Float f5 = (Float) map.get("shape:depth");
        float floatValue = f5 != null ? f5.floatValue() : f4;
        Float f6 = (Float) map.get("shape:bevel");
        float floatValue2 = f6 != null ? f6.floatValue() : f3;
        if (qkdvyy2 != null) {
            Float UI_f7 = (Float) map.get("shape:relief");
            qkdvyy = qkDvyY.f6rOkeW(qkdvyy2, null, TimelineKeyframeEngine.ezDzCv6, UI_f7 != null ? UI_f7.floatValue() : qkdvyy2.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, false, 55);
        } else {
            qkdvyy = null;
        }
        qkDvyY qkdvyy3 = qkdvyy;
        if (floatValue != f4 || floatValue2 != f3 || !EffectDef_kpF3wsvz.efpUr(qkdvyy3, qkdvyy2)) {
            vima6 = vIMA6.f6rOkeW(vima6, floatValue, floatValue2, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, qkdvyy3, 2044);
        }
        vIMA6 vima62 = vima6;
        return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, Timeline_an1.qLct9R1Ik(vima62), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, vima62, null, null, null, null, null, 132120567);
    }

    public static final lHFZAkfR K9OlLG(jS1gP9Y js1gp9y) {
        lHFZAkfR lhfzakfr;
        qjhlQy0 qjhlqy0;
        Skjdi skjdi;
        js1gp9y.getClass();
        Ads_rg0 rg0Var = js1gp9y.f6rOkeW;
        do {
            lHFZAkfR lhfzakfr2 = (lHFZAkfR) ((AtomicReference) rg0Var.AAWjF6fH).get();
            if (lhfzakfr2 != null) {
                return lhfzakfr2;
            }
            bEFdO whjgU2 = Graphics_ucfY3hUbt.whjgU();
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            qjhlqy0 = K7AczM5.f6rOkeW;
            lhfzakfr = new lHFZAkfR(js1gp9y, EffectDef_P7QN3tBz.IexGxNR(whjgU2, qjhlqy0.LyrUgTu));
            skjdi = null;
        } while (!lwH0w.u7AVZt5((AtomicReference) rg0Var.AAWjF6fH, null, lhfzakfr));
        EffectDef_kpF3wsvz.udFZ2CUi(lhfzakfr, qjhlqy0.LyrUgTu, null, new Graphics_Xh2PCzxk(lhfzakfr, skjdi, 16), 2);
        return lhfzakfr;
    }

    public static Timeline_CIEeezFy LjzdkTaiR(File file, String str, String str2, float f) {
        str.getClass();
        File BeCsUfuE = BeCsUfuE(file, str);
        Timeline_CIEeezFy cIEeezFy = (Timeline_CIEeezFy) EffectDef_AzTh91e.w1oFEcp8(BeCsUfuE, new HlQXtZ6tK(f, 13));
        if (cIEeezFy != null) {
            return cIEeezFy;
        }
        if (str2 == null) {
            return null;
        }
        DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
        Pattern compile = Pattern.compile("[^a-zA-Z0-9_\\- ]");
        compile.getClass();
        String replaceAll = compile.matcher(str2).replaceAll("_");
        replaceAll.getClass();
        File file2 = new File(file, replaceAll.concat("_state.json"));
        Timeline_CIEeezFy cIEeezFy2 = (Timeline_CIEeezFy) EffectDef_AzTh91e.w1oFEcp8(file2, new HlQXtZ6tK(f, 14));
        if (cIEeezFy2 == null) {
            return null;
        }
        DataModel_eQlr9C eqlr9c2 = Timeline_NnFHqt.f6rOkeW;
        if (EffectDef_AzTh91e.tGbU5au(BeCsUfuE, Timeline_NnFHqt.pCMOplmOO(cIEeezFy2))) {
            EffectDef_AzTh91e.qLct9R1Ik(file2);
        }
        return cIEeezFy2;
    }

    public static final PKZt48 LyrUgTu() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Category", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 2.0f));
        arrayList.add(new uonzo3H5s(-5.5f, 9.0f));
        arrayList.add(new HjjZ8(11.0f));
        t9lJdj t9ljdj = t9lJdj.ezDzCv6;
        arrayList.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new bLzE5q(17.5f, 17.5f));
        arrayList2.add(new EvZ61(-4.5f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(new UxZ06EB(4.5f, 4.5f, TimelineKeyframeEngine.ezDzCv6, true, true, 9.0f, TimelineKeyframeEngine.ezDzCv6));
        arrayList2.add(new UxZ06EB(4.5f, 4.5f, TimelineKeyframeEngine.ezDzCv6, true, true, -9.0f, TimelineKeyframeEngine.ezDzCv6));
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d3 = new T6lqm57d(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new bLzE5q(3.0f, 13.5f));
        arrayList3.add(new HjjZ8(8.0f));
        arrayList3.add(new pcf73e(8.0f));
        arrayList3.add(new FLNiR1(3.0f));
        arrayList3.add(t9ljdj);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r11 != 8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9ZOf8Kr8 NypfFTf(tg0 tg0Var) {
        int i;
        int i2;
        int pCMOplmOO2 = tg0Var.pCMOplmOO(16);
        int pCMOplmOO3 = tg0Var.pCMOplmOO(16);
        if (pCMOplmOO3 == 65535) {
            pCMOplmOO3 = tg0Var.pCMOplmOO(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = pCMOplmOO3 + i;
        if (pCMOplmOO2 == 44097) {
            i3 += 2;
        }
        if (tg0Var.pCMOplmOO(2) == 3) {
            do {
                tg0Var.pCMOplmOO(2);
            } while (tg0Var.HFMOOd6dn());
        }
        int pCMOplmOO4 = tg0Var.pCMOplmOO(10);
        if (tg0Var.HFMOOd6dn() && tg0Var.pCMOplmOO(3) > 0) {
            tg0Var.UgSSdblux(2);
        }
        int i4 = true != tg0Var.HFMOOd6dn() ? 44100 : 48000;
        int pCMOplmOO5 = tg0Var.pCMOplmOO(4);
        int[] iArr = l844Z;
        if (i4 == 44100 && pCMOplmOO5 == 13) {
            i2 = iArr[13];
        } else if (i4 != 48000 || pCMOplmOO5 >= 14) {
            i2 = 0;
        } else {
            int i5 = iArr[pCMOplmOO5];
            int i6 = pCMOplmOO4 % 5;
            if (i6 != 1) {
                if (i6 == 2) {
                    if (pCMOplmOO5 != 8) {
                    }
                    i2 = i5 + 1;
                } else if (i6 != 3) {
                    if (i6 == 4) {
                        if (pCMOplmOO5 != 3) {
                            if (pCMOplmOO5 != 8) {
                            }
                        }
                        i2 = i5 + 1;
                    }
                    i2 = i5;
                }
            }
            if (pCMOplmOO5 != 3) {
            }
            i2 = i5 + 1;
        }
        return new C9ZOf8Kr8(i4, i3, i2, false);
    }

    public static final float Nz1TwXGk(int i, int i2) {
        if (i == i2) {
            return 0.5f;
        }
        return EffectDef_p54LN8d.j8bBm6Bc((128 - i) / (i2 - i), TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }

    public static final AXn6vn2N O6GpiiET(long j, long j2, List list) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Math.abs(((AXn6vn2N) obj).AAWjF6fH - j2) <= j) {
                break;
            }
        }
        return (AXn6vn2N) obj;
    }

    public static final Object QVd7WzeM(LVYjUYW lVYjUYW, long j, HZG6iE9 hZG6iE9) {
        while (true) {
            if (lVYjUYW.l844Z >= j && !lVYjUYW.HFMOOd6dn()) {
                return lVYjUYW;
            }
            Object l844Z2 = lVYjUYW.l844Z();
            ba1 ba1Var = whjgU;
            if (l844Z2 == ba1Var) {
                return ba1Var;
            }
            LVYjUYW lVYjUYW2 = (LVYjUYW) ((Pi0ov) l844Z2);
            if (lVYjUYW2 == null) {
                lVYjUYW2 = (LVYjUYW) hZG6iE9.invoke(Long.valueOf(lVYjUYW.l844Z + 1), lVYjUYW);
                if (v9PYFr2V.u7AVZt5(Pi0ov.f6rOkeW, lVYjUYW, null, lVYjUYW2)) {
                    if (lVYjUYW.HFMOOd6dn()) {
                        lVYjUYW.pCMOplmOO();
                    }
                }
            }
            lVYjUYW = lVYjUYW2;
        }
    }

    public static final float UgSSdblux(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        return ((Number) bcoboemnl2.getValue()).floatValue() * Math.min(Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) / Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW & 4294967295L)));
    }

    public static void UhKhm3qDn(tg0 tg0Var, kgHeKa6 kgheka6) {
        int pCMOplmOO2 = tg0Var.pCMOplmOO(5);
        tg0Var.UgSSdblux(2);
        if (tg0Var.HFMOOd6dn()) {
            tg0Var.UgSSdblux(5);
        }
        if (pCMOplmOO2 >= 7 && pCMOplmOO2 <= 10) {
            tg0Var.l844Z();
        }
        if (tg0Var.HFMOOd6dn()) {
            int pCMOplmOO3 = tg0Var.pCMOplmOO(3);
            if (kgheka6.whjgU == -1 && pCMOplmOO2 >= 0 && pCMOplmOO2 <= 15 && (pCMOplmOO3 == 0 || pCMOplmOO3 == 1)) {
                kgheka6.whjgU = pCMOplmOO2;
            }
            if (tg0Var.HFMOOd6dn()) {
                ABtCvv(tg0Var);
            }
        }
    }

    public static final PKZt48 VqSO4Lt() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 8.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(1.41f, 1.41f));
        arrayList.add(new U8a9StTwD(12.0f, 10.83f));
        arrayList.add(new uonzo3H5s(4.59f, 4.58f));
        arrayList.add(new U8a9StTwD(18.0f, 14.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static final Float YjE2wtb2(Timeline_DK9QFO dk9qfo, String str, hykPaUvU hykpauvu, String str2, float f, float f2) {
        if (dk9qfo != null && dk9qfo.f6rOkeW(str, str2)) {
            return Float.valueOf(f2);
        }
        List UgSSdblux2 = hykpauvu.UgSSdblux(str, str2);
        if (UgSSdblux2.isEmpty()) {
            return null;
        }
        if (!UgSSdblux2.isEmpty()) {
            Iterator it = UgSSdblux2.iterator();
            while (it.hasNext()) {
                d24Zke d24zke = ((AXn6vn2N) it.next()).ETXmI;
                if (d24zke != d24Zke.LINEAR && d24zke != d24Zke.HOLD) {
                    return Float.valueOf(f2);
                }
            }
        }
        Iterator it2 = UgSSdblux2.iterator();
        if (!it2.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        float f3 = ((AXn6vn2N) it2.next()).QVd7WzeM;
        while (it2.hasNext()) {
            f3 = Math.max(f3, ((AXn6vn2N) it2.next()).QVd7WzeM);
        }
        return Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(Math.max(f, f3), TimelineKeyframeEngine.ezDzCv6, f2));
    }

    public static wrznDVW efpUr(wrznDVW wrzndvw, wrznDVW wrzndvw2, String str, DataModel_ghIqyIBc ghiqyibc) {
        str.getClass();
        String str2 = wrzndvw2.AAWjF6fH;
        boolean Ads_z = wrzndvw2.ETXmI;
        long j = wrzndvw2.pCMOplmOO;
        long j2 = wrzndvw2.ADIKda;
        k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
        m9fuUr m9fuur = wrzndvw.l844Z;
        m9fuur.getClass();
        return wrznDVW.whjgU(wrzndvw, null, str, null, null, m9fuUr.f6rOkeW(m9fuur, ((Number) ghiqyibc.ADIKda).floatValue() - (f6rOkeW2.whjgU() * m9fuur.HFMOOd6dn), ((Number) ghiqyibc.AAWjF6fH).floatValue() - (f6rOkeW2.f6rOkeW() * m9fuur.pCMOplmOO), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((Number) ghiqyibc.QVd7WzeM).floatValue(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1788), null, j, j2, str2, null, Ads_z, false, false, null, null, null, null, null, false, null, 2093165);
    }

    public static cTdogJy ezDzCv6(int i, int i2, cLucnww clucnww) {
        int i3 = (i2 & 1) != 0 ? 0 : 1;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i4 = i2 & 4;
        cLucnww clucnww2 = cLucnww.ADIKda;
        if (i4 != 0) {
            clucnww = clucnww2;
        }
        if (i < 0) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i3 <= 0 && i <= 0 && clucnww != clucnww2) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + clucnww).toString());
        }
        int i5 = i + i3;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        return new cTdogJy(i3, i5, clucnww);
    }

    public static final void f6rOkeW(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(967870519);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(xxxbs8) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 LyrUgTu = MediaCodec_X5PRUel.LyrUgTu(xxxbs8, 24.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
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
            i2 = 0;
            PoseTrack_SOH0xex.whjgU(clntcv2m.YhNIBo(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(K1RHrz.AAWjF6fH(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(18.0f)), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 36.0f, TimelineKeyframeEngine.ezDzCv6, 2), 16.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            PoseTrack_SOH0xex.whjgU(clntcv2m.fNGboM(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 0;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new jyMVRI(oeH2scV0n, xxxbs8, i, i2);
        }
    }

    public static final void j8bBm6Bc(ArrayList arrayList, float f, float f2, float f3, float f4) {
        arrayList.add(Float.valueOf(f));
        arrayList.add(Float.valueOf(f2));
        arrayList.add(Float.valueOf(f3));
        arrayList.add(Float.valueOf(f4));
    }

    public static final BlendMode jFnKp(int i) {
        BlendMode blendMode;
        BlendMode blendMode2;
        BlendMode blendMode3;
        BlendMode blendMode4;
        BlendMode blendMode5;
        BlendMode blendMode6;
        BlendMode blendMode7;
        BlendMode blendMode8;
        BlendMode blendMode9;
        BlendMode blendMode10;
        BlendMode blendMode11;
        BlendMode blendMode12;
        BlendMode blendMode13;
        BlendMode blendMode14;
        BlendMode blendMode15;
        BlendMode blendMode16;
        BlendMode blendMode17;
        BlendMode blendMode18;
        BlendMode blendMode19;
        BlendMode blendMode20;
        BlendMode blendMode21;
        BlendMode blendMode22;
        BlendMode blendMode23;
        BlendMode blendMode24;
        BlendMode blendMode25;
        BlendMode blendMode26;
        BlendMode blendMode27;
        BlendMode blendMode28;
        BlendMode blendMode29;
        BlendMode blendMode30;
        if (i == 0) {
            blendMode30 = BlendMode.CLEAR;
            return blendMode30;
        }
        if (i == 1) {
            blendMode29 = BlendMode.SRC;
            return blendMode29;
        }
        if (i == 2) {
            blendMode28 = BlendMode.DST;
            return blendMode28;
        }
        if (i == 3) {
            blendMode27 = BlendMode.SRC_OVER;
            return blendMode27;
        }
        if (i == 4) {
            blendMode26 = BlendMode.DST_OVER;
            return blendMode26;
        }
        if (i == 5) {
            blendMode25 = BlendMode.SRC_IN;
            return blendMode25;
        }
        if (i == 6) {
            blendMode24 = BlendMode.DST_IN;
            return blendMode24;
        }
        if (i == 7) {
            blendMode23 = BlendMode.SRC_OUT;
            return blendMode23;
        }
        if (i == 8) {
            blendMode22 = BlendMode.DST_OUT;
            return blendMode22;
        }
        if (i == 9) {
            blendMode21 = BlendMode.SRC_ATOP;
            return blendMode21;
        }
        if (i == 10) {
            blendMode20 = BlendMode.DST_ATOP;
            return blendMode20;
        }
        if (i == 11) {
            blendMode19 = BlendMode.XOR;
            return blendMode19;
        }
        if (i == 12) {
            blendMode18 = BlendMode.PLUS;
            return blendMode18;
        }
        if (i == 13) {
            blendMode17 = BlendMode.MODULATE;
            return blendMode17;
        }
        if (i == 14) {
            blendMode16 = BlendMode.SCREEN;
            return blendMode16;
        }
        if (i == 15) {
            blendMode15 = BlendMode.OVERLAY;
            return blendMode15;
        }
        if (i == 16) {
            blendMode14 = BlendMode.DARKEN;
            return blendMode14;
        }
        if (i == 17) {
            blendMode13 = BlendMode.LIGHTEN;
            return blendMode13;
        }
        if (i == 18) {
            blendMode12 = BlendMode.COLOR_DODGE;
            return blendMode12;
        }
        if (i == 19) {
            blendMode11 = BlendMode.COLOR_BURN;
            return blendMode11;
        }
        if (i == 20) {
            blendMode10 = BlendMode.HARD_LIGHT;
            return blendMode10;
        }
        if (i == 21) {
            blendMode9 = BlendMode.SOFT_LIGHT;
            return blendMode9;
        }
        if (i == 22) {
            blendMode8 = BlendMode.DIFFERENCE;
            return blendMode8;
        }
        if (i == 23) {
            blendMode7 = BlendMode.EXCLUSION;
            return blendMode7;
        }
        if (i == 24) {
            blendMode6 = BlendMode.MULTIPLY;
            return blendMode6;
        }
        if (i == 25) {
            blendMode5 = BlendMode.HUE;
            return blendMode5;
        }
        if (i == 26) {
            blendMode4 = BlendMode.SATURATION;
            return blendMode4;
        }
        if (i == 27) {
            blendMode3 = BlendMode.COLOR;
            return blendMode3;
        }
        if (i == 28) {
            blendMode2 = BlendMode.LUMINOSITY;
            return blendMode2;
        }
        blendMode = BlendMode.SRC_OVER;
        return blendMode;
    }

    public static oc864eBag kYyJL6z() {
        int i = 0;
        int i2 = 1;
        yLL1s yll1s = new yLL1s(0, 16, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            double d = 3.141592653589793d;
            double d2 = (nextInt * 3.141592653589793d) / 16.0d;
            yLL1s yll1s2 = new yLL1s(i, 32, i2);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
            Iterator it2 = yll1s2.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                if (vga4y9fVar2.QVd7WzeM) {
                    int nextInt2 = vga4y9fVar2.nextInt();
                    double d3 = ((nextInt2 * 2.0d) * d) / 32.0d;
                    float sin = (float) (Math.sin(d3) * Math.sin(d2));
                    float f = (float) (-Math.cos(d2));
                    float cos = (float) (Math.cos(d3) * Math.sin(d2));
                    arrayList2.add(new bLo1z0(new H2ruV((sin * 45.0f) + 50.0f, (f * 45.0f) + 50.0f, cos * 45.0f), new H2ruV(sin, f, cos), new H2ruV((float) Math.cos(d3), TimelineKeyframeEngine.ezDzCv6, (float) (-Math.sin(d3))), nextInt2 / 32.0f, nextInt / 16.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 16328));
                    arrayList = arrayList;
                    d = 3.141592653589793d;
                }
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
            i = 0;
            i2 = 1;
        }
        ArrayList arrayList3 = arrayList;
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        for (int i3 = 0; i3 < 16; i3++) {
            for (int i4 = 0; i4 < 32; i4++) {
                int i5 = (i3 * 33) + i4;
                int i6 = i5 + 1;
                int i7 = i5 + 33;
                int Ads_i8 = i5 + 34;
                if (i3 > 0) {
                    yzolvGg.addAll(oq9Xze3p.w1oFEcp8(Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7)));
                }
                if (i3 < 15) {
                    yzolvGg.addAll(oq9Xze3p.w1oFEcp8(Integer.valueOf(i7), Integer.valueOf(i6), Integer.valueOf(Ads_i8)));
                }
            }
        }
        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(Timeline_xc1.AAWjF6fH(yzolvGg));
        return new oc864eBag(arrayList3, VlVBNV4cW, Timeline_xc1.LjzdkTaiR(new WZGFILxZ1("sphere", 0, VlVBNV4cW.length, -1)));
    }

    public static final long l844Z(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, long j) {
        long ADIKda2 = GXIrryl0.ADIKda(GXIrryl0.pCMOplmOO(((GXIrryl0) bcoboemnl.getValue()).f6rOkeW, ((KOgPpo) bcoboemnl2.getValue()).pCMOplmOO()), UgSSdblux(j, bcoboemnl3, bcoboemnl4));
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(ADIKda2, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), ((GXIrryl0) bcoboemnl5.getValue()).f6rOkeW);
    }

    public static boolean lfEweIeJ(Context context, String str, Timeline_CIEeezFy cIEeezFy) {
        context.getClass();
        str.getClass();
        cIEeezFy.getClass();
        try {
            File filesDir = context.getFilesDir();
            filesDir.getClass();
            File BeCsUfuE = BeCsUfuE(filesDir, str);
            DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
            boolean tGbU5au = EffectDef_AzTh91e.tGbU5au(BeCsUfuE, Timeline_NnFHqt.pCMOplmOO(cIEeezFy));
            if (tGbU5au) {
                ExportCacheManager.onProjectSaved(str);
            }
            return tGbU5au;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final zqLCQF nccOKIk2y(LwZVNYDJ8 lwZVNYDJ8, Rm7UYhg rm7UYhg, PoseTrack_gUo9vfan guo9vfan, float f, float f2, float f3, long j) {
        rm7UYhg.getClass();
        guo9vfan.getClass();
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        DataModel_yluye nxY6Wnl = EffectDef_uz.nxY6Wnl(((Float.intBitsToFloat((int) (j >> 32)) / f2) * 2.0f) - 1.0f, 1.0f - ((Float.intBitsToFloat((int) (j & 4294967295L)) / f3) * 2.0f), EffectDef_b22.kYyJL6z(guo9vfan, rm7UYhg, f, f2, f3));
        if (nxY6Wnl == null) {
            return null;
        }
        return lwZVNYDJ8.f6rOkeW((H2ruV) nxY6Wnl.ADIKda, (H2ruV) nxY6Wnl.AAWjF6fH);
    }

    public static final BF4hSPBF nxY6Wnl(Skjdi skjdi, URTwCe9Pt uRTwCe9Pt, Object obj) {
        BF4hSPBF bF4hSPBF = null;
        if ((skjdi instanceof zTKH9M) && uRTwCe9Pt.O6GpiiET(Wn9LiN.QVd7WzeM) != null) {
            zTKH9M ztkh9m = (zTKH9M) skjdi;
            while (true) {
                if ((ztkh9m instanceof u2sUxbx) || (ztkh9m = ztkh9m.getCallerFrame()) == null) {
                    break;
                }
                if (ztkh9m instanceof BF4hSPBF) {
                    bF4hSPBF = (BF4hSPBF) ztkh9m;
                    break;
                }
            }
            if (bF4hSPBF != null) {
                bF4hSPBF.JYycKj(uRTwCe9Pt, obj);
            }
        }
        return bF4hSPBF;
    }

    public static final void pCMOplmOO(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static final PKZt48 qLct9R1Ik() {
        PKZt48 pKZt48 = ETXmI;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Flag", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(14.4f, 6.0f);
        ol8hshfc.pCMOplmOO(14.0f, 4.0f);
        ol8hshfc.UgSSdblux(5.0f);
        ol8hshfc.LyrUgTu(17.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-7.0f);
        ol8hshfc.HFMOOd6dn(5.6f);
        ol8hshfc.ADIKda(0.4f, 2.0f);
        ol8hshfc.HFMOOd6dn(7.0f);
        ol8hshfc.yzolvGg(6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ETXmI = whjgU2;
        return whjgU2;
    }

    public static final void rDKpR1(PoseTrack_fPHcPXCO fphcpxco, Skjdi skjdi, boolean Ads_z) {
        Object qLct9R1Ik = fphcpxco.qLct9R1Ik();
        Throwable ul9uLJUM2 = fphcpxco.ul9uLJUM(qLct9R1Ik);
        Object qTFpCLH = ul9uLJUM2 != null ? new DataModel_QTFpCLH(ul9uLJUM2) : fphcpxco.l844Z(qLct9R1Ik);
        if (!Ads_z) {
            skjdi.resumeWith(qTFpCLH);
            return;
        }
        skjdi.getClass();
        LpWftIoY lpWftIoY = (LpWftIoY) skjdi;
        ZoQjxgQI zoQjxgQI = lpWftIoY.yzolvGg;
        Object obj = lpWftIoY.wZgCypW;
        URTwCe9Pt context = zoQjxgQI.getContext();
        Object tGbU5au = EffectDef_dw.tGbU5au(context, obj);
        BF4hSPBF nxY6Wnl = tGbU5au != EffectDef_dw.yzolvGg ? nxY6Wnl(zoQjxgQI, context, tGbU5au) : null;
        try {
            zoQjxgQI.resumeWith(qTFpCLH);
            if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                EffectDef_dw.nRQYckxJL(context, tGbU5au);
            }
        } catch (Throwable th) {
            if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                EffectDef_dw.nRQYckxJL(context, tGbU5au);
            }
            throw th;
        }
    }

    public static final List rGxYDgGQl(BR5hKZl9 bR5hKZl9) {
        bR5hKZl9.getClass();
        if (bR5hKZl9 instanceof yNf4kkN) {
            return ((yNf4kkN) bR5hKZl9).LyrUgTu;
        }
        if (bR5hKZl9 instanceof uPkbNEF) {
            uPkbNEF upkbnef = (uPkbNEF) bR5hKZl9;
            if (upkbnef.f6rOkeW.rj2oTU != null) {
                return upkbnef.whjgU;
            }
        }
        return null;
    }

    public static float[] rj2oTU() {
        return EffectDef_vg0.HyZdy(new m9fuUr(-50.0f, -50.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2044), 100.0f, 100.0f);
    }

    public static final URTwCe9Pt u7AVZt5(umLoksz umloksz, URTwCe9Pt uRTwCe9Pt) {
        URTwCe9Pt ETXmI2 = ETXmI(umloksz.wZgCypW(), uRTwCe9Pt, true);
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        return (ETXmI2 == nYQxJsd || ETXmI2.O6GpiiET(DepthMeshTextureRenderer.nccOKIk2y) != null) ? ETXmI2 : ETXmI2.rGxYDgGQl(nYQxJsd);
    }

    public static final BR5hKZl9 udFZ2CUi(BR5hKZl9 bR5hKZl9, List list) {
        bR5hKZl9.getClass();
        list.getClass();
        if (bR5hKZl9 instanceof yNf4kkN) {
            return yNf4kkN.f6rOkeW((yNf4kkN) bR5hKZl9, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, list, null, null, null, null, null, null, null, 2088959);
        }
        if (!(bR5hKZl9 instanceof uPkbNEF)) {
            return bR5hKZl9;
        }
        uPkbNEF upkbnef = (uPkbNEF) bR5hKZl9;
        return upkbnef.f6rOkeW.rj2oTU != null ? uPkbNEF.f6rOkeW(upkbnef, null, list, 1) : upkbnef;
    }

    public static final void ul9uLJUM(final KOgPpo kOgPpo, final xIoW1C xiow1c, final float f, final long j, final xxxBs8 xxxbs8, final long j2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        float f2;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        int i3;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int i4;
        kOgPpo.getClass();
        Object obj7 = kOgPpo.whjgU;
        Object obj8 = kOgPpo.f6rOkeW;
        a9wpCYS.tGbU5au(107208188);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(kOgPpo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            f2 = f;
            i2 |= a9wpCYS.ul9uLJUM(f2) ? 256 : Token.CATCH;
        } else {
            f2 = f;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(kOgPpo, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(new gGXc3OEx((Float.floatToRawIntBits(xiow1c.f6rOkeW) << 32) | (Float.floatToRawIntBits(xiow1c.whjgU) & 4294967295L)), a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f2), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j), a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j2), a9wpCYS);
            float UgSSdblux2 = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            String hI510bb = ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).hI510bb(EffectDef_kpF3wsvz.efpUr(kOgPpo.ezDzCv6, "repeater_proximity") ? "Proximity point handle" : "Point Control handle");
            Object kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj8) | a9wpCYS.HFMOOd6dn(obj7);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj9 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj9) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            xxxBs8 l844Z2 = xxxbs8.l844Z(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(hI510bb);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj9) {
                obj = kYyJL6z;
                NypfFTf2 = new kBLQA7O(hI510bb, 20);
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                obj = kYyJL6z;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(l844Z2, false, (dLG4I) NypfFTf2);
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ul9uLJUM(UgSSdblux2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf3 == obj9) {
                i3 = 0;
                NypfFTf3 = new PoseTrack_wKC6Usl(UgSSdblux2, nxY6Wnl5, nxY6Wnl, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, bcoboemnl, 1);
                obj2 = nxY6Wnl5;
                obj3 = nxY6Wnl;
                obj4 = nxY6Wnl2;
                obj5 = nxY6Wnl3;
                obj6 = nxY6Wnl4;
                a9wpCYS.IlzY9q(NypfFTf3);
            } else {
                obj3 = nxY6Wnl;
                i3 = 0;
                obj4 = nxY6Wnl2;
                obj5 = nxY6Wnl3;
                obj6 = nxY6Wnl4;
                obj2 = nxY6Wnl5;
            }
            xxxBs8 whjgU2 = PoseTrack_xSvDYbMr.whjgU(f6rOkeW2, obj8, obj7, (PointerInputEventHandler) NypfFTf3);
            Object obj10 = obj;
            boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(obj2) | a9wpCYS.HFMOOd6dn(obj3) | a9wpCYS.HFMOOd6dn(obj4) | a9wpCYS.HFMOOd6dn(obj5) | a9wpCYS.HFMOOd6dn(obj6) | a9wpCYS.ADIKda(kOgPpo) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(obj10);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf4 == obj9) {
                a9wpCYS2 = a9wpCYS;
                i4 = i3;
                Object ug6F1ApM = new Graphics_Ug6F1ApM(kOgPpo, obj10, obj2, obj3, obj4, obj5, obj6, bcoboemnl, 5);
                a9wpCYS2.IlzY9q(ug6F1ApM);
                NypfFTf4 = ug6F1ApM;
            } else {
                a9wpCYS2 = a9wpCYS;
                i4 = i3;
            }
            EffectDef_wUzRf.f6rOkeW(whjgU2, (dLG4I) NypfFTf4, a9wpCYS2, i4);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: c8nEp9x
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    EffectDef_kg2B870dM.ul9uLJUM(KOgPpo.this, xiow1c, f, j, xxxbs8, j2, (PoseTrack_A9wpCYS) obj11, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1));
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Timeline_CIEeezFy v1apS(Context context, String str, String str2) {
        DataModel_yluye nRQYckxJL;
        DataModel_yluye EdgpIq;
        context.getClass();
        str.getClass();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        Resources resources = applicationContext.getResources();
        Timeline_CIEeezFy LjzdkTaiR = LjzdkTaiR(filesDir, str, str2, resources.getDisplayMetrics().density * resources.getConfiguration().fontScale);
        if (LjzdkTaiR == null) {
            return null;
        }
        List<wrznDVW> list = LjzdkTaiR.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        boolean Ads_z = false;
        for (wrznDVW wrzndvw : list) {
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            bDB2c bdb2c = bR5hKZl9 instanceof bDB2c ? (bDB2c) bR5hKZl9 : null;
            if (bdb2c != null) {
                String str3 = bdb2c.whjgU;
                int i = bdb2c.ezDzCv6;
                int i2 = bdb2c.ul9uLJUM;
                str3.getClass();
                QE5a2Fq QsFrG = EffectDef_vg0.QsFrG(str3);
                int i3 = QsFrG.f6rOkeW;
                if ((i3 == 90 || i3 == 270) && (nRQYckxJL = EffectDef_vg0.nRQYckxJL(str3)) != null) {
                    int intValue = ((Number) nRQYckxJL.ADIKda).intValue();
                    int intValue2 = ((Number) nRQYckxJL.AAWjF6fH).intValue();
                    if (i == intValue && i2 == intValue2) {
                        EdgpIq = EffectDef_vg0.EdgpIq(intValue, intValue2, QsFrG);
                        if (EdgpIq == null) {
                            int intValue3 = ((Number) EdgpIq.ADIKda).intValue();
                            int intValue4 = ((Number) EdgpIq.AAWjF6fH).intValue();
                            String str4 = bdb2c.f6rOkeW;
                            String str5 = bdb2c.l844Z;
                            str4.getClass();
                            str5.getClass();
                            wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, new bDB2c(str4, str3, intValue3, str5, intValue4), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                            Ads_z = true;
                        }
                    }
                }
                EdgpIq = null;
                if (EdgpIq == null) {
                }
            }
            arrayList.add(wrzndvw);
        }
        return Ads_z ? Timeline_CIEeezFy.f6rOkeW(LjzdkTaiR, arrayList, null, null, null, 268435454) : LjzdkTaiR;
    }

    public static float[] vnhhF08tq(oc864eBag oc864ebag) {
        ArrayList arrayList = oc864ebag.f6rOkeW;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bLo1z0 blo1z0 = (bLo1z0) obj;
            H2ruV h2ruV = blo1z0.ezDzCv6;
            H2ruV h2ruV2 = blo1z0.whjgU;
            H2ruV h2ruV3 = blo1z0.f6rOkeW;
            h2ruV.getClass();
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV3.f6rOkeW), Float.valueOf(h2ruV3.whjgU), Float.valueOf(h2ruV3.ezDzCv6), Float.valueOf(blo1z0.HFMOOd6dn), Float.valueOf(blo1z0.pCMOplmOO), Float.valueOf(blo1z0.ADIKda), Float.valueOf(blo1z0.AAWjF6fH), Float.valueOf(blo1z0.l844Z), Float.valueOf(blo1z0.UgSSdblux), Float.valueOf(blo1z0.QVd7WzeM), Float.valueOf(blo1z0.ETXmI), Float.valueOf(h2ruV2.f6rOkeW), Float.valueOf(h2ruV2.whjgU), Float.valueOf(h2ruV2.ezDzCv6), Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6), Float.valueOf(blo1z0.ul9uLJUM)), arrayList2);
        }
        return BVWVeKmIb.yAWRFT8N(arrayList2);
    }

    public static void w1oFEcp8(int i, xi0 xi0Var) {
        xi0Var.u7AVZt5(7);
        byte[] bArr = xi0Var.f6rOkeW;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static ArrayList wDcZsq(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(((TIe1hOChq) obj).f6rOkeW);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
            Iterator it = udFZ2CUi.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    arrayList2.add(new xDn4fNikm(i, vga4y9fVar.nextInt()));
                }
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
            i = i2;
        }
        return arrayList;
    }

    public static PoseTrack_gUo9vfan wG8XtF(PoseTrack_gUo9vfan guo9vfan, String str, long j, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo) {
        String str2;
        hykPaUvU hykpauvu2;
        Timeline_DK9QFO dk9qfo2;
        BNCXrIt bNCXrIt;
        vIMA6 vima6;
        BNCXrIt bNCXrIt2;
        BNCXrIt bNCXrIt3;
        vIMA6 vima62;
        vIMA6 f6rOkeW2;
        guo9vfan.getClass();
        vIMA6 vima63 = guo9vfan.v1apS;
        str.getClass();
        BNCXrIt bNCXrIt4 = guo9vfan.rj2oTU;
        if (bNCXrIt4 != null) {
            str2 = str;
            hykpauvu2 = hykpauvu;
            dk9qfo2 = dk9qfo;
            BNCXrIt f6rOkeW3 = BNCXrIt.f6rOkeW(bNCXrIt4, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, YjE2wtb2(dk9qfo, str, hykpauvu, "text:bevel", bNCXrIt4.pCMOplmOO, 0.06f), 511);
            bNCXrIt4 = bNCXrIt4;
            bNCXrIt = f6rOkeW3;
        } else {
            str2 = str;
            hykpauvu2 = hykpauvu;
            dk9qfo2 = dk9qfo;
            bNCXrIt = null;
        }
        if (vima63 != null) {
            float f = vima63.yzolvGg;
            float f2 = vima63.ETXmI;
            m9fuUr HyZdy = vima63.AAWjF6fH ? Timeline_t78RT.HyZdy(hykpauvu2, str2, j, dk9qfo2) : null;
            Timeline_DK9QFO dk9qfo3 = dk9qfo2;
            hykPaUvU hykpauvu3 = hykpauvu2;
            String str3 = str2;
            Float YjE2wtb2 = YjE2wtb2(dk9qfo3, str3, hykpauvu3, "shape:bevel", vima63.l844Z, Math.min(vima63.f6rOkeW, vima63.whjgU) * 0.06f);
            boolean Ads_z = true;
            if (hykpauvu3.UgSSdblux(str3, "shape:depth").isEmpty() && (dk9qfo3 == null || !dk9qfo3.f6rOkeW(str3, "shape:depth"))) {
                Ads_z = false;
            }
            float f3 = HyZdy != null ? HyZdy.HFMOOd6dn : f2;
            float f4 = HyZdy != null ? HyZdy.pCMOplmOO : f;
            if (EffectDef_kpF3wsvz.nccOKIk2y(YjE2wtb2, vima63.QVd7WzeM) && Ads_z == vima63.LyrUgTu && f3 == f2 && f4 == f) {
                vima6 = vima63;
                f6rOkeW2 = vima6;
                bNCXrIt2 = bNCXrIt4;
                bNCXrIt3 = bNCXrIt;
            } else {
                float f5 = f4;
                vima6 = vima63;
                bNCXrIt2 = bNCXrIt4;
                float f6 = f3;
                bNCXrIt3 = bNCXrIt;
                f6rOkeW2 = vIMA6.f6rOkeW(vima6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, false, YjE2wtb2, f6, f5, Ads_z, null, null, 0L, null, 3855);
            }
            vima62 = f6rOkeW2;
        } else {
            vima6 = vima63;
            bNCXrIt2 = bNCXrIt4;
            bNCXrIt3 = bNCXrIt;
            vima62 = null;
        }
        return (EffectDef_kpF3wsvz.efpUr(bNCXrIt3, bNCXrIt2) && EffectDef_kpF3wsvz.efpUr(vima62, vima6)) ? guo9vfan : PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, bNCXrIt3, null, null, vima62, null, null, null, null, null, 131858431);
    }

    public static final PKZt48 wZgCypW() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Colorize", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.71f, 5.63f);
        ol8hshfc.ADIKda(-2.34f, -2.34f);
        ol8hshfc.l844Z(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, TimelineKeyframeEngine.ezDzCv6);
        ol8hshfc.ADIKda(-3.12f, 3.12f);
        ol8hshfc.ADIKda(-1.93f, -1.91f);
        ol8hshfc.ADIKda(-1.41f, 1.41f);
        ol8hshfc.ADIKda(1.42f, 1.42f);
        ol8hshfc.pCMOplmOO(3.0f, 16.25f);
        ol8hshfc.yzolvGg(21.0f);
        ol8hshfc.HFMOOd6dn(4.75f);
        ol8hshfc.ADIKda(8.92f, -8.92f);
        ol8hshfc.ADIKda(1.42f, 1.42f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        ol8hshfc.ADIKda(-1.92f, -1.92f);
        ol8hshfc.ADIKda(3.12f, -3.12f);
        ol8hshfc.l844Z(0.4f, -0.4f, 0.4f, -1.03f, 0.01f, -1.42f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(6.92f, 19.0f);
        ol8hshfc.pCMOplmOO(5.0f, 17.08f);
        ol8hshfc.ADIKda(8.06f, -8.06f);
        ol8hshfc.ADIKda(1.92f, 1.92f);
        ol8hshfc.pCMOplmOO(6.92f, 19.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU2;
        return whjgU2;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void whjgU(defpackage.PoseTrack_gUo9vfan r53, defpackage.Rm7UYhg r54, defpackage.PoseTrack_GLtgT5Hin r55, float r56, defpackage.dLG4I r57, defpackage.xxxBs8 r58, defpackage.dLG4I r59, defpackage.lEQ2Qob UI_r60, defpackage.PoseTrack_A9wpCYS r61, int r62) {
        /*
            Method dump skipped, instructions count: 1167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_kg2B870dM.whjgU(PoseTrack_gUo9vfan, Rm7UYhg, PoseTrack_GLtgT5Hin, float, dLG4I, xxxBs8, dLG4I, lEQ2Qob, PoseTrack_A9wpCYS, int):void");
    }

    public static final nioH8zx yzolvGg(PvzoM pvzoM, URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        return ((i == 0 || i == -3) && clucnww == cLucnww.ADIKda) ? pvzoM : new FOYEDBk(pvzoM, uRTwCe9Pt, i, clucnww);
    }
}
