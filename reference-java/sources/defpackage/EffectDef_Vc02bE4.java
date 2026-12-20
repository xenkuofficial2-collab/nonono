package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract /* synthetic */ class EffectDef_Vc02bE4 {
    public static final PoseTrack_I5TUgJER AAWjF6fH;
    public static final PoseTrack_I5TUgJER ADIKda;
    public static final PoseTrack_I5TUgJER ETXmI;
    public static final PoseTrack_I5TUgJER HFMOOd6dn;
    public static final PoseTrack_I5TUgJER LyrUgTu;
    public static final PoseTrack_I5TUgJER QVd7WzeM;
    public static final PoseTrack_I5TUgJER UgSSdblux;
    public static final PoseTrack_I5TUgJER ezDzCv6;
    public static final PoseTrack_I5TUgJER l844Z;
    public static PKZt48 nccOKIk2y;
    public static final PoseTrack_I5TUgJER pCMOplmOO;
    public static PKZt48 u7AVZt5;
    public static final PoseTrack_I5TUgJER ul9uLJUM;
    public static final PoseTrack_I5TUgJER whjgU;
    public static final PoseTrack_I5TUgJER yzolvGg;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(4), false, -1312241614);
    public static final PoseTrack_I5TUgJER wZgCypW = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(5), false, 1951396397);
    public static final h7SNN K9OlLG = h7SNN.efpUr;
    public static final h7SNN VqSO4Lt = h7SNN.YjE2wtb2;
    public static final float qLct9R1Ik = 0.38f;
    public static final float rj2oTU = 6.0f;
    public static final float rGxYDgGQl = 1.0f;
    public static final byte[] O6GpiiET = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final nPYtsYGf v1apS = new nPYtsYGf(9);
    public static final a9 LjzdkTaiR = new a9(11);
    public static final ak0 kYyJL6z = new ak0(2);

    static {
        byte Ads_b = 0;
        whjgU = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(23, Ads_b), false, -1025739483);
        ezDzCv6 = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(24, Ads_b), false, 789244860);
        ul9uLJUM = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(25, Ads_b), false, -1777404732);
        l844Z = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(13, Ads_b), false, 552156772);
        UgSSdblux = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(14, Ads_b), false, -2067944947);
        HFMOOd6dn = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(15, Ads_b), false, -1695250397);
        pCMOplmOO = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(16, Ads_b), false, -1613096062);
        ADIKda = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(17, Ads_b), false, -1563601033);
        AAWjF6fH = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(18, Ads_b), false, 503302752);
        QVd7WzeM = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(19, Ads_b), false, 585457087);
        ETXmI = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(20, Ads_b), false, 667611422);
        yzolvGg = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(21, Ads_b), false, -1530941727);
        LyrUgTu = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(22, Ads_b), false, -1448787392);
    }

    public static DataModel_yluye A05T2PMh(int i, ArrayList arrayList, boolean Ads_z) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        kZy9MHOj kzy9mhoj = (kZy9MHOj) BVWVeKmIb.rhcemTaC(arrayList, i);
        if (kzy9mhoj == null) {
            return new DataModel_yluye(valueOf, valueOf);
        }
        kZy9MHOj kzy9mhoj2 = (kZy9MHOj) BVWVeKmIb.rhcemTaC(arrayList, Ads_z ? i + 1 : i - 1);
        return kzy9mhoj2 == null ? new DataModel_yluye(valueOf, valueOf) : new DataModel_yluye(Float.valueOf((kzy9mhoj2.whjgU - kzy9mhoj.whjgU) / 3.0f), Float.valueOf((kzy9mhoj2.ezDzCv6 - kzy9mhoj.ezDzCv6) / 3.0f));
    }

    public static n3SbmCd AAWjF6fH(PUehrk pUehrk) {
        if (pUehrk.ezDzCv6("redFloat") != null) {
            return new n3SbmCd(QVd7WzeM(pUehrk.ezDzCv6("redFloat"), 1.0d), QVd7WzeM(pUehrk.ezDzCv6("greenFloat"), 1.0d), QVd7WzeM(pUehrk.ezDzCv6("blueFloat"), 1.0d));
        }
        if (pUehrk.ezDzCv6("Rd  ") != null) {
            return new n3SbmCd(QVd7WzeM(pUehrk.ezDzCv6("Rd  "), 255.0d), QVd7WzeM(pUehrk.ezDzCv6("Grn "), 255.0d), QVd7WzeM(pUehrk.ezDzCv6("Bl  "), 255.0d));
        }
        if (pUehrk.ezDzCv6("Gry ") != null) {
            float QVd7WzeM2 = 1.0f - QVd7WzeM(pUehrk.ezDzCv6("Gry "), 100.0d);
            return new n3SbmCd(QVd7WzeM2, QVd7WzeM2, QVd7WzeM2);
        }
        if (pUehrk.ezDzCv6("Brgh") == null) {
            return n3SbmCd.ul9uLJUM;
        }
        Double ezDzCv62 = pUehrk.ezDzCv6("H   ");
        float doubleValue = (float) (ezDzCv62 != null ? ezDzCv62.doubleValue() : 0.0d);
        float QVd7WzeM3 = QVd7WzeM(pUehrk.ezDzCv6("Strt"), 100.0d);
        float QVd7WzeM4 = QVd7WzeM(pUehrk.ezDzCv6("Brgh"), 100.0d);
        int floor = (int) Math.floor(r1);
        float f = ((((doubleValue % 360.0f) + 360.0f) % 360.0f) / 60.0f) - floor;
        float f2 = (1.0f - QVd7WzeM3) * QVd7WzeM4;
        float whjgU2 = x81uH1X.whjgU(QVd7WzeM3, f, 1.0f, QVd7WzeM4);
        float f3 = (1.0f - ((1.0f - f) * QVd7WzeM3)) * QVd7WzeM4;
        return floor != 0 ? floor != 1 ? floor != 2 ? floor != 3 ? floor != 4 ? new n3SbmCd(QVd7WzeM4, f2, whjgU2) : new n3SbmCd(f3, f2, QVd7WzeM4) : new n3SbmCd(f2, whjgU2, QVd7WzeM4) : new n3SbmCd(f2, QVd7WzeM4, f3) : new n3SbmCd(whjgU2, QVd7WzeM4, f2) : new n3SbmCd(QVd7WzeM4, f3, f2);
    }

    public static final boolean ABtCvv(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof Graphics_x1Yof7A) {
            return ((Graphics_x1Yof7A) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static n3SbmCd ADIKda(PUehrk pUehrk) {
        PUehrk ul9uLJUM2 = pUehrk.ul9uLJUM("Clr ");
        return ul9uLJUM2 != null ? AAWjF6fH(ul9uLJUM2) : n3SbmCd.ul9uLJUM;
    }

    public static String BeCsUfuE(double d) {
        if (Math.abs(d) > Double.MAX_VALUE) {
            return "0";
        }
        String valueOf = (d != Math.floor(d) || Math.abs(d) >= 1.0E15d) ? String.valueOf(d) : String.valueOf((long) d);
        return T2AXuk0.w1oFEcp8(valueOf, "-") ? H6OWkXZ5h.VqSO4Lt("(", valueOf, ")") : valueOf;
    }

    public static Timeline_v0CDyjQf CaRhJh1(String str, HyAptSK hyAptSK, BiWD0 biWD0, N1fObMQ n1fObMQ, long j) {
        hyAptSK.getClass();
        n1fObMQ.getClass();
        List list = EffectDef_X5eGk7w.f6rOkeW;
        ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
        List<uPO8W> list2 = whjgU2 != null ? whjgU2.ul9uLJUM : null;
        if (list2 == null) {
            list2 = iSrlW8ZYG.ADIKda;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (uPO8W upo8w : list2) {
            String str2 = hyAptSK.f6rOkeW;
            String str3 = upo8w.f6rOkeW;
            StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str2, str3, "fx:", str2, ":");
            VqSO4Lt2.append(str3);
            String sb = VqSO4Lt2.toString();
            List ADIKda2 = biWD0.ADIKda(str, sb);
            if (ADIKda2.isEmpty()) {
                ADIKda2 = null;
            }
            if (ADIKda2 != null) {
                hashMap.put(str3, ADIKda2);
            }
            z55NQeg whjgU3 = n1fObMQ.whjgU(str, sb);
            if (whjgU3 != null) {
                hashMap2.put(str3, whjgU3);
            }
        }
        Timeline_v0CDyjQf v0cdyjqf = new Timeline_v0CDyjQf(hyAptSK, hashMap, hashMap2, j);
        KeyflawPresetEffectsHelper.onEffectClipCreated(v0cdyjqf, str, j);
        return v0cdyjqf;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:50:0x00fd. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x031b A[LOOP:0: B:28:0x0089->B:34:0x031b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GUl4V DeqBrqJkz(String str) {
        GUl4V gUl4V;
        GUl4V gUl4V2;
        Object obj;
        Double ETXmI2;
        v88DkvF dmcF5ROt;
        String LyrUgTu2;
        String LyrUgTu3;
        String LyrUgTu4;
        String str2;
        YDUwz yDUwz;
        Integer yzolvGg2;
        Integer yzolvGg3;
        Object obj2;
        String udFZ2CUi = T2AXuk0.udFZ2CUi(str, "\r\n", "\n");
        String RB9Whqf = FrFCZD.RB9Whqf(udFZ2CUi, '\n', udFZ2CUi);
        if (!RB9Whqf.startsWith("// kf-builder v1 ")) {
            return null;
        }
        String obj3 = FrFCZD.KGq6Kc274(FrFCZD.IlzY9q(RB9Whqf, "// kf-builder v1 ")).toString();
        obj3.getClass();
        String RB9Whqf2 = FrFCZD.RB9Whqf(obj3, '|', "");
        if (RB9Whqf2.startsWith("n=")) {
            Integer wDcZsq = IfHYK.wDcZsq(10, FrFCZD.IlzY9q(RB9Whqf2, "n="));
            if (wDcZsq != null) {
                int intValue = wDcZsq.intValue();
                int i = 1;
                if (1 > intValue || intValue >= 5) {
                    wDcZsq = null;
                }
                if (wDcZsq != null) {
                    int intValue2 = wDcZsq.intValue();
                    String Jtx7w0m = FrFCZD.Jtx7w0m(obj3, '|', obj3);
                    if (Jtx7w0m.length() == 0) {
                        gUl4V2 = new GUl4V(iSrlW8ZYG.ADIKda, intValue2);
                        gUl4V = null;
                    } else {
                        ?? r9 = 0;
                        List<String> vMWSEP5G = FrFCZD.vMWSEP5G(Jtx7w0m, new char[]{';'});
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(vMWSEP5G, 10));
                        for (String str3 : vMWSEP5G) {
                            String RB9Whqf3 = FrFCZD.RB9Whqf(str3, ':', "");
                            if (RB9Whqf3.length() != 0) {
                                String Jtx7w0m2 = FrFCZD.Jtx7w0m(str3, ':', str3);
                                HashMap hashMap = new HashMap();
                                if (Jtx7w0m2.length() > 0) {
                                    char[] cArr = new char[i];
                                    cArr[r9] = ',';
                                    for (String str4 : FrFCZD.vMWSEP5G(Jtx7w0m2, cArr)) {
                                        int rinpGNjq6 = FrFCZD.rinpGNjq6(str4, '=', r9, r9, 6);
                                        if (rinpGNjq6 > 0) {
                                            hashMap.put(str4.substring(r9, rinpGNjq6), str4.substring(rinpGNjq6 + 1));
                                        }
                                    }
                                }
                                Boolean QVd7WzeM2 = EffectDef_VVuLd.QVd7WzeM("on", hashMap);
                                if (QVd7WzeM2 != null) {
                                    boolean booleanValue = QVd7WzeM2.booleanValue();
                                    switch (RB9Whqf3.hashCode()) {
                                        case 110335:
                                            gUl4V = null;
                                            if (RB9Whqf3.equals("osc") && (ETXmI2 = EffectDef_VVuLd.ETXmI("a", hashMap)) != null) {
                                                double doubleValue = ETXmI2.doubleValue();
                                                Double ETXmI3 = EffectDef_VVuLd.ETXmI("f", hashMap);
                                                if (ETXmI3 != null) {
                                                    double doubleValue2 = ETXmI3.doubleValue();
                                                    Double ETXmI4 = EffectDef_VVuLd.ETXmI("ph", hashMap);
                                                    if (ETXmI4 != null) {
                                                        double doubleValue3 = ETXmI4.doubleValue();
                                                        Integer yzolvGg4 = EffectDef_VVuLd.yzolvGg("ax", hashMap);
                                                        if (yzolvGg4 != null) {
                                                            obj = new FukqocW5q(doubleValue, doubleValue2, doubleValue3, yzolvGg4.intValue(), booleanValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            obj = gUl4V;
                                            break;
                                        case 3321850:
                                            if (RB9Whqf3.equals("link")) {
                                                String str5 = (String) hashMap.get("src");
                                                if (str5 != null) {
                                                    int hashCode = str5.hashCode();
                                                    if (hashCode != 101) {
                                                        if (hashCode == 116 && str5.equals("t")) {
                                                            String LyrUgTu5 = EffectDef_VVuLd.LyrUgTu("g", hashMap);
                                                            if (LyrUgTu5 != null && (yzolvGg3 = EffectDef_VVuLd.yzolvGg("c", hashMap)) != null) {
                                                                dmcF5ROt = new fX7wcA(LyrUgTu5, yzolvGg3.intValue());
                                                                v88DkvF v88dkvf = dmcF5ROt;
                                                                LyrUgTu3 = EffectDef_VVuLd.LyrUgTu("id", hashMap);
                                                                if (LyrUgTu3 != null && (LyrUgTu4 = EffectDef_VVuLd.LyrUgTu("Ads_nm", hashMap)) != null) {
                                                                    gUl4V = null;
                                                                    str2 = (String) hashMap.get("md");
                                                                    if (str2 != null) {
                                                                        int hashCode2 = str2.hashCode();
                                                                        if (hashCode2 != 97) {
                                                                            if (hashCode2 == 114 && str2.equals("r")) {
                                                                                yDUwz = YDUwz.ADIKda;
                                                                                yzolvGg2 = EffectDef_VVuLd.yzolvGg("ax", hashMap);
                                                                                if (yzolvGg2 != null) {
                                                                                    int intValue3 = yzolvGg2.intValue();
                                                                                    Double ETXmI5 = EffectDef_VVuLd.ETXmI("mul", hashMap);
                                                                                    if (ETXmI5 != null) {
                                                                                        double doubleValue4 = ETXmI5.doubleValue();
                                                                                        Double ETXmI6 = EffectDef_VVuLd.ETXmI("off", hashMap);
                                                                                        if (ETXmI6 != null) {
                                                                                            double doubleValue5 = ETXmI6.doubleValue();
                                                                                            Boolean QVd7WzeM3 = EffectDef_VVuLd.QVd7WzeM("UI_rg", hashMap);
                                                                                            if (QVd7WzeM3 != null) {
                                                                                                boolean booleanValue2 = QVd7WzeM3.booleanValue();
                                                                                                Double ETXmI7 = EffectDef_VVuLd.ETXmI("i0", hashMap);
                                                                                                if (ETXmI7 != null) {
                                                                                                    double doubleValue6 = ETXmI7.doubleValue();
                                                                                                    Double ETXmI8 = EffectDef_VVuLd.ETXmI("i1", hashMap);
                                                                                                    if (ETXmI8 != null) {
                                                                                                        double doubleValue7 = ETXmI8.doubleValue();
                                                                                                        Double ETXmI9 = EffectDef_VVuLd.ETXmI("o0", hashMap);
                                                                                                        if (ETXmI9 != null) {
                                                                                                            double doubleValue8 = ETXmI9.doubleValue();
                                                                                                            Double ETXmI10 = EffectDef_VVuLd.ETXmI("o1", hashMap);
                                                                                                            if (ETXmI10 != null) {
                                                                                                                double doubleValue9 = ETXmI10.doubleValue();
                                                                                                                Boolean QVd7WzeM4 = EffectDef_VVuLd.QVd7WzeM("cl", hashMap);
                                                                                                                if (QVd7WzeM4 != null) {
                                                                                                                    boolean booleanValue3 = QVd7WzeM4.booleanValue();
                                                                                                                    Double ETXmI11 = EffectDef_VVuLd.ETXmI("dl", hashMap);
                                                                                                                    if (ETXmI11 != null) {
                                                                                                                        obj = new up247(LyrUgTu3, LyrUgTu4, v88dkvf, yDUwz, intValue3, doubleValue4, doubleValue5, booleanValue2, doubleValue6, doubleValue7, doubleValue8, doubleValue9, booleanValue3, ETXmI11.doubleValue(), booleanValue);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (str2.equals("a")) {
                                                                            yDUwz = YDUwz.AAWjF6fH;
                                                                            yzolvGg2 = EffectDef_VVuLd.yzolvGg("ax", hashMap);
                                                                            if (yzolvGg2 != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                    obj = gUl4V;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    } else if (str5.equals("e")) {
                                                        String LyrUgTu6 = EffectDef_VVuLd.LyrUgTu("fx", hashMap);
                                                        if (LyrUgTu6 != null && (LyrUgTu2 = EffectDef_VVuLd.LyrUgTu("p", hashMap)) != null) {
                                                            dmcF5ROt = new DmcF5ROt(LyrUgTu6, LyrUgTu2);
                                                            v88DkvF v88dkvf2 = dmcF5ROt;
                                                            LyrUgTu3 = EffectDef_VVuLd.LyrUgTu("id", hashMap);
                                                            if (LyrUgTu3 != null) {
                                                                gUl4V = null;
                                                                str2 = (String) hashMap.get("md");
                                                                if (str2 != null) {
                                                                }
                                                                obj = gUl4V;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            gUl4V = null;
                                            obj = gUl4V;
                                            break;
                                        case 3327652:
                                            if (RB9Whqf3.equals("loop")) {
                                                Iterator it = IcGbmWj0B.ETXmI.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        obj2 = it.next();
                                                        if (((IcGbmWj0B) obj2).ADIKda.equals(hashMap.get("k"))) {
                                                        }
                                                    } else {
                                                        obj2 = null;
                                                    }
                                                }
                                                IcGbmWj0B icGbmWj0B = (IcGbmWj0B) obj2;
                                                if (icGbmWj0B != null) {
                                                    obj = new M5E9jh(icGbmWj0B, booleanValue);
                                                    gUl4V = null;
                                                    break;
                                                }
                                            }
                                            gUl4V = null;
                                            obj = gUl4V;
                                            break;
                                        case 3540684:
                                            if (RB9Whqf3.equals("step")) {
                                                Double ETXmI12 = EffectDef_VVuLd.ETXmI("fps", hashMap);
                                                if (ETXmI12 != null) {
                                                    obj = new oKLLT(ETXmI12.doubleValue(), booleanValue);
                                                    gUl4V = null;
                                                    break;
                                                }
                                            }
                                            gUl4V = null;
                                            obj = gUl4V;
                                            break;
                                        case 104998682:
                                            if (RB9Whqf3.equals("noise")) {
                                                Double ETXmI13 = EffectDef_VVuLd.ETXmI("f", hashMap);
                                                if (ETXmI13 != null) {
                                                    double doubleValue10 = ETXmI13.doubleValue();
                                                    Double ETXmI14 = EffectDef_VVuLd.ETXmI("a", hashMap);
                                                    if (ETXmI14 != null) {
                                                        double doubleValue11 = ETXmI14.doubleValue();
                                                        Integer yzolvGg5 = EffectDef_VVuLd.yzolvGg("s", hashMap);
                                                        if (yzolvGg5 != null) {
                                                            int intValue4 = yzolvGg5.intValue();
                                                            Integer yzolvGg6 = EffectDef_VVuLd.yzolvGg("ax", hashMap);
                                                            if (yzolvGg6 != null) {
                                                                obj = new oOxiq(doubleValue10, doubleValue11, intValue4, yzolvGg6.intValue(), booleanValue);
                                                                gUl4V = null;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            gUl4V = null;
                                            obj = gUl4V;
                                            break;
                                        default:
                                            gUl4V = null;
                                            obj = gUl4V;
                                            break;
                                    }
                                    if (obj == null) {
                                        gUl4V2 = gUl4V;
                                    } else {
                                        arrayList.add(obj);
                                        i = 1;
                                        r9 = 0;
                                    }
                                }
                                gUl4V = null;
                                obj = gUl4V;
                                if (obj == null) {
                                }
                            }
                            gUl4V = null;
                            obj = null;
                            if (obj == null) {
                            }
                        }
                        gUl4V = null;
                        gUl4V2 = new GUl4V(arrayList, intValue2);
                    }
                }
            }
            gUl4V = null;
            gUl4V2 = gUl4V;
        } else {
            gUl4V = null;
            gUl4V2 = null;
        }
        return (gUl4V2 == null || gUl4V2.whjgU.isEmpty() || !EffectDef_kpF3wsvz.efpUr(FrFCZD.hRCPsn(v1apS(gUl4V2)).toString(), FrFCZD.hRCPsn(udFZ2CUi).toString())) ? gUl4V : gUl4V2;
    }

    public static int ETXmI(String str) {
        str.getClass();
        BeBZNROm.ETXmI.getClass();
        BeBZNROm ETXmI2 = as1.ETXmI(str);
        if (ETXmI2 != null) {
            return ETXmI2.QVd7WzeM.size();
        }
        List IexGxNR = EffectDef_dw.IexGxNR(str);
        if (IexGxNR != null) {
            return IexGxNR.size();
        }
        return 1;
    }

    public static String EdgpIq(String str, String str2) {
        str.getClass();
        str2.getClass();
        String VIhQS3 = VIhQS3(str2);
        String NrZbcH = FrFCZD.NrZbcH(str, '/', "");
        return NrZbcH.length() == 0 ? VIhQS3 : v9PYFr2V.ETXmI(NrZbcH, "/", VIhQS3);
    }

    public static void HFMOOd6dn(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.qLct9R1Ik("startIndex: ", ", endIndex: ", i, ", size: ", i2), i3);
        } else {
            if (i <= i2) {
                return;
            }
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("startIndex: ", i, " > endIndex: ", i2));
        }
    }

    public static float HyZdy(PUehrk pUehrk) {
        Double ezDzCv62 = pUehrk.ezDzCv6("Opct");
        float doubleValue = (float) ((ezDzCv62 != null ? ezDzCv62.doubleValue() : 100.0d) / 100.0d);
        Float valueOf = Float.valueOf(doubleValue);
        if (Math.abs(doubleValue) > Float.MAX_VALUE) {
            valueOf = null;
        }
        if (valueOf != null) {
            return EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        return 1.0f;
    }

    public static final void IexGxNR(ArrayList arrayList, int i, Float f, Float f2) {
        AXn6vn2N aXn6vn2N = (AXn6vn2N) arrayList.get(i);
        Float f3 = aXn6vn2N.qLct9R1Ik;
        Float f4 = aXn6vn2N.rj2oTU;
        if (EffectDef_kpF3wsvz.nccOKIk2y(f3, f) && EffectDef_kpF3wsvz.nccOKIk2y(f4, f2)) {
            if ((aXn6vn2N.qLct9R1Ik == null) == (f == null)) {
                if ((f4 == null) == (f2 == null)) {
                    return;
                }
            }
        }
        arrayList.set(i, AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, f, f2, 511));
    }

    public static float JDp16(PUehrk pUehrk, float f) {
        if (EffectDef_kpF3wsvz.efpUr(pUehrk.f6rOkeW("uglg"), Boolean.TRUE)) {
            return f;
        }
        Double ezDzCv62 = pUehrk.ezDzCv6("lagl");
        return (float) (ezDzCv62 != null ? ezDzCv62.doubleValue() : 120.0d);
    }

    public static final void Je7HgT(ArrayList arrayList, ArrayList arrayList2, int i, boolean Ads_z) {
        if (Ads_z) {
            int i2 = i + 1;
            Float f = ((AXn6vn2N) arrayList.get(i2)).qLct9R1Ik;
            if ((f != null ? f.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
                Float f2 = ((AXn6vn2N) arrayList2.get(i2)).qLct9R1Ik;
                if ((f2 != null ? f2.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
                    nRQYckxJL(arrayList, arrayList2, i2, (((AXn6vn2N) arrayList.get(i)).QVd7WzeM - ((AXn6vn2N) arrayList.get(i2)).QVd7WzeM) / 3.0f, (((AXn6vn2N) arrayList2.get(i)).QVd7WzeM - ((AXn6vn2N) arrayList2.get(i2)).QVd7WzeM) / 3.0f);
                    return;
                }
                return;
            }
            return;
        }
        int i3 = i - 1;
        Float f3 = ((AXn6vn2N) arrayList.get(i3)).rj2oTU;
        if ((f3 != null ? f3.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
            Float f4 = ((AXn6vn2N) arrayList2.get(i3)).rj2oTU;
            if ((f4 != null ? f4.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
                vm8bbaTX(arrayList, arrayList2, i3, (((AXn6vn2N) arrayList.get(i)).QVd7WzeM - ((AXn6vn2N) arrayList.get(i3)).QVd7WzeM) / 3.0f, (((AXn6vn2N) arrayList2.get(i)).QVd7WzeM - ((AXn6vn2N) arrayList2.get(i3)).QVd7WzeM) / 3.0f);
            }
        }
    }

    public static boolean K9OlLG(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean Ads_z = true;
        for (File file2 : listFiles) {
            Ads_z = K9OlLG(file2) && Ads_z;
        }
        return Ads_z;
    }

    public static final PKZt48 LjzdkTaiR() {
        PKZt48 pKZt48 = u7AVZt5;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ChevronLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(15.41f, 7.41f));
        arrayList.add(new U8a9StTwD(14.0f, 6.0f));
        arrayList.add(new uonzo3H5s(-6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(6.0f, 6.0f));
        arrayList.add(new uonzo3H5s(1.41f, -1.41f));
        arrayList.add(new U8a9StTwD(10.83f, 12.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        u7AVZt5 = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataModel_yluye LyrUgTu(Gs0LuPN gs0LuPN) {
        Gs0LuPN wZgCypW2;
        owCtUf LyrUgTu2;
        VGrjK205n vGrjK205n;
        Timeline_vJWZdu vjwzdu;
        long j;
        ArrayList arrayList;
        int size;
        int i;
        String str;
        String str2;
        Object qTFpCLH;
        if (!gs0LuPN.rj2oTU("kind", "preset").equals("preset") || (wZgCypW2 = gs0LuPN.wZgCypW("state")) == null) {
            return null;
        }
        DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
        Timeline_vJWZdu vjwzdu2 = (Timeline_vJWZdu) BVWVeKmIb.mGCpGuKJ(BBKhA.whjgU(Timeline_NnFHqt.UgSSdblux(wZgCypW2.toString(), 2.75f)));
        if (vjwzdu2 == null || vjwzdu2.f6rOkeW.ezDzCv6 == rMiNPd.AUDIO || (LyrUgTu2 = gs0LuPN.LyrUgTu("parts")) == null) {
            return null;
        }
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu2.f6rOkeW.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            try {
                qTFpCLH = oppTp4jub.valueOf(LyrUgTu2.ETXmI(vga4y9fVar.nextInt(), ""));
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            oppTp4jub opptp4jub = (oppTp4jub) qTFpCLH;
            if (opptp4jub != null) {
                arrayList2.add(opptp4jub);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((oppTp4jub) obj) != oppTp4jub.rj2oTU) {
                arrayList3.add(obj);
            }
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList3);
        Timeline_vJWZdu ezDzCv62 = dVzkvP7Oj.ezDzCv6(vjwzdu2, veVFw0SX);
        List list = ezDzCv62.l844Z;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            if (EffectDef_X5eGk7w.whjgU(((HyAptSK) obj2).whjgU) == null) {
                arrayList4.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        int size3 = arrayList4.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList4.get(i3);
            i3++;
            hashSet.add(((HyAptSK) obj3).f6rOkeW);
        }
        if (!hashSet.isEmpty()) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : list) {
                if (!hashSet.contains(((HyAptSK) obj4).f6rOkeW)) {
                    arrayList5.add(obj4);
                }
            }
            Map map = ezDzCv62.ezDzCv6;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                str3.getClass();
                if (str3.startsWith("fx:")) {
                    String IlzY9q = FrFCZD.IlzY9q(str3, "fx:");
                    str2 = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                } else {
                    str2 = null;
                }
                if (!BVWVeKmIb.IlzY9q(hashSet, str2)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map map2 = ezDzCv62.ul9uLJUM;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                String str4 = (String) entry2.getKey();
                str4.getClass();
                if (str4.startsWith("fx:")) {
                    String IlzY9q2 = FrFCZD.IlzY9q(str4, "fx:");
                    str = FrFCZD.RB9Whqf(IlzY9q2, ':', IlzY9q2);
                } else {
                    str = null;
                }
                if (!BVWVeKmIb.IlzY9q(hashSet, str)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            ezDzCv62 = Timeline_vJWZdu.f6rOkeW(ezDzCv62, null, linkedHashMap, linkedHashMap2, arrayList5, 4067);
        }
        List<HyAptSK> list3 = ezDzCv62.l844Z;
        Set set = veVFw0SX;
        if ((set instanceof Collection) && set.isEmpty()) {
            return null;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (dVzkvP7Oj.whjgU((oppTp4jub) it2.next(), ezDzCv62)) {
                owCtUf LyrUgTu3 = gs0LuPN.LyrUgTu("effects");
                yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu3 != null ? LyrUgTu3.f6rOkeW.size() : 0);
                ArrayList arrayList6 = new ArrayList();
                Iterator it3 = rinpGNjq62.iterator();
                while (true) {
                    vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                    if (!vga4y9fVar2.QVd7WzeM) {
                        break;
                    }
                    Object HFMOOd6dn2 = LyrUgTu3 != null ? LyrUgTu3.HFMOOd6dn(vga4y9fVar2.nextInt()) : null;
                    Gs0LuPN gs0LuPN2 = HFMOOd6dn2 instanceof Gs0LuPN ? (Gs0LuPN) HFMOOd6dn2 : null;
                    fgMV2wJO fgmv2wjo = gs0LuPN2 != null ? new fgMV2wJO(gs0LuPN2.rj2oTU("id", ""), FrFCZD.DVehOvVpO(60, gs0LuPN2.rj2oTU("name", ""))) : null;
                    if (fgmv2wjo != null) {
                        arrayList6.add(fgmv2wjo);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                int size4 = arrayList6.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj5 = arrayList6.get(i4);
                    i4++;
                    if (((fgMV2wJO) obj5).f6rOkeW.length() > 0) {
                        arrayList7.add(obj5);
                    }
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    hashSet2.add(((HyAptSK) it4.next()).whjgU);
                }
                ArrayList arrayList8 = new ArrayList();
                int size5 = arrayList7.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj6 = arrayList7.get(i5);
                    i5++;
                    fgMV2wJO fgmv2wjo2 = (fgMV2wJO) obj6;
                    if (!hashSet2.contains(fgmv2wjo2.f6rOkeW)) {
                        List list4 = EffectDef_X5eGk7w.f6rOkeW;
                        if (EffectDef_X5eGk7w.whjgU(fgmv2wjo2.f6rOkeW) == null) {
                            arrayList8.add(obj6);
                        }
                    }
                }
                String str5 = null;
                ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList8, 10));
                int size6 = arrayList8.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj7 = arrayList8.get(i6);
                    i6++;
                    fgMV2wJO fgmv2wjo3 = (fgMV2wJO) obj7;
                    String str6 = fgmv2wjo3.whjgU;
                    if (str6.length() == 0) {
                        str6 = fgmv2wjo3.f6rOkeW;
                    }
                    arrayList9.add(str6);
                }
                List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList9));
                Gs0LuPN wZgCypW3 = gs0LuPN.wZgCypW("font");
                if (wZgCypW3 != null) {
                    String rj2oTU2 = wZgCypW3.rj2oTU("id", "");
                    if (rj2oTU2.length() <= 0) {
                        rj2oTU2 = null;
                    }
                    vGrjK205n = rj2oTU2 != null ? new VGrjK205n(FrFCZD.DVehOvVpO(Context.VERSION_ES6, rj2oTU2), FrFCZD.DVehOvVpO(60, wZgCypW3.rj2oTU("name", rj2oTU2))) : null;
                } else {
                    vGrjK205n = null;
                }
                boolean QVd7WzeM2 = gs0LuPN.QVd7WzeM("animated", true);
                String rj2oTU3 = gs0LuPN.rj2oTU("id", "");
                if (rj2oTU3.length() > 0 && rj2oTU3.length() <= 64) {
                    str5 = rj2oTU3;
                }
                if (str5 == null) {
                    str5 = EffectDef_yk.UhKhm3qDn();
                }
                String str7 = str5;
                ArrayList arrayList10 = dVzkvP7Oj.f6rOkeW;
                String f6rOkeW2 = dVzkvP7Oj.f6rOkeW(gs0LuPN.rj2oTU("name", ""), ezDzCv62.f6rOkeW.whjgU);
                long VqSO4Lt2 = gs0LuPN.VqSO4Lt(0L, "sampleMs");
                if (QVd7WzeM2) {
                    ArrayList vm8bbaTX = vughN.vm8bbaTX(ezDzCv62.ezDzCv6.values());
                    ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(vm8bbaTX, 10));
                    int size7 = vm8bbaTX.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj8 = vm8bbaTX.get(i7);
                        i7++;
                        arrayList11.add(Long.valueOf(((AXn6vn2N) obj8).AAWjF6fH));
                        vm8bbaTX = vm8bbaTX;
                        size7 = size7;
                        ezDzCv62 = ezDzCv62;
                    }
                    vjwzdu = ezDzCv62;
                    if (!arrayList11.isEmpty()) {
                        j = ((Number) BVWVeKmIb.ZcicS(arrayList11)).longValue() - ((Number) BVWVeKmIb.jaf6vzc1U(arrayList11)).longValue();
                        long j2 = j;
                        long VqSO4Lt3 = gs0LuPN.VqSO4Lt(0L, "createdAt");
                        arrayList = new ArrayList();
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                            Object obj9 = arrayList7.get(i);
                            i++;
                            long j3 = VqSO4Lt3;
                            if (hashSet2.contains(((fgMV2wJO) obj9).f6rOkeW)) {
                                arrayList.add(obj9);
                            }
                            VqSO4Lt3 = j3;
                        }
                        long j4 = VqSO4Lt3;
                        if (arrayList.isEmpty()) {
                            arrayList = new ArrayList(vughN.nRQYckxJL(list3, 10));
                            for (HyAptSK hyAptSK : list3) {
                                arrayList.add(new fgMV2wJO(hyAptSK.whjgU, hyAptSK.ul9uLJUM()));
                            }
                        }
                        return new DataModel_yluye(new INj0gv(str7, f6rOkeW2, veVFw0SX, QVd7WzeM2, VqSO4Lt2, j2, j4, vjwzdu, arrayList, vGrjK205n), ChGta);
                    }
                } else {
                    vjwzdu = ezDzCv62;
                }
                j = 0;
                long j22 = j;
                long VqSO4Lt32 = gs0LuPN.VqSO4Lt(0L, "createdAt");
                arrayList = new ArrayList();
                size = arrayList7.size();
                i = 0;
                while (i < size) {
                }
                long j42 = VqSO4Lt32;
                if (arrayList.isEmpty()) {
                }
                return new DataModel_yluye(new INj0gv(str7, f6rOkeW2, veVFw0SX, QVd7WzeM2, VqSO4Lt2, j22, j42, vjwzdu, arrayList, vGrjK205n), ChGta);
            }
        }
        return null;
    }

    public static final void M2b6zB(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            Analytics_hLre3N.wZgCypW("colors must have length Ads_of at least 2 if colorStops Net_is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            Analytics_hLre3N.wZgCypW("colors and colorStops arguments must have equal length.");
        }
    }

    public static HyAptSK NypfFTf(String str, Timeline_v0CDyjQf v0cdyjqf, int i, LeA3oG leA3oG, BiWD0 biWD0, N1fObMQ n1fObMQ, long j, OeH2scV0n oeH2scV0n) {
        KeyflawPresetEffectsHelper.beginEffectClipMapping(str, v0cdyjqf, j);
        HyAptSK whjgU2 = HyAptSK.whjgU(v0cdyjqf.f6rOkeW, (String) oeH2scV0n.f6rOkeW(), false, null, null, null, 62);
        String str2 = whjgU2.f6rOkeW;
        leA3oG.whjgU(str, whjgU2, i);
        for (Map.Entry entry : v0cdyjqf.whjgU.entrySet()) {
            String str3 = (String) entry.getKey();
            List<AXn6vn2N> list = (List) entry.getValue();
            StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str2, str3, "fx:", str2, ":");
            VqSO4Lt2.append(str3);
            String sb = VqSO4Lt2.toString();
            list.getClass();
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (AXn6vn2N aXn6vn2N : list) {
                long mapEffectKeyframeTimestamp = KeyflawPresetEffectsHelper.mapEffectKeyframeTimestamp(aXn6vn2N.AAWjF6fH, j);
                arrayList.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, mapEffectKeyframeTimestamp < 0 ? 0L : mapEffectKeyframeTimestamp, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045));
            }
            biWD0.UgSSdblux(str, sb, arrayList);
        }
        for (Map.Entry entry2 : v0cdyjqf.ezDzCv6.entrySet()) {
            String str4 = (String) entry2.getKey();
            z55NQeg z55nqeg = (z55NQeg) entry2.getValue();
            StringBuilder VqSO4Lt3 = v9PYFr2V.VqSO4Lt(str2, str4, "fx:", str2, ":");
            VqSO4Lt3.append(str4);
            n1fObMQ.l844Z(str, VqSO4Lt3.toString(), z55nqeg);
        }
        HyAptSK UgSSdblux2 = leA3oG.UgSSdblux(str, str2);
        return UgSSdblux2 == null ? whjgU2 : UgSSdblux2;
    }

    public static mVr0MH Nz1TwXGk(List list, List list2) {
        if (!rDKpR1(list, list2)) {
            return new mVr0MH(list, list2);
        }
        ArrayList arrayList = new ArrayList(BVWVeKmIb.pKfbhz1(list, new H6eEapd(5)));
        ArrayList arrayList2 = new ArrayList(BVWVeKmIb.pKfbhz1(list2, new H6eEapd(6)));
        int size = arrayList.size() - 1;
        Float[] fArr = new Float[arrayList.size()];
        Float[] fArr2 = new Float[arrayList.size()];
        Float[] fArr3 = new Float[arrayList.size()];
        Float[] fArr4 = new Float[arrayList.size()];
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Float f = ((AXn6vn2N) arrayList.get(i2)).rj2oTU;
            float floatValue = f != null ? f.floatValue() : 0.0f;
            Float f2 = ((AXn6vn2N) arrayList2.get(i2)).rj2oTU;
            float floatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            int i3 = i2 + 1;
            Float f3 = ((AXn6vn2N) arrayList.get(i3)).qLct9R1Ik;
            float floatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = ((AXn6vn2N) arrayList2.get(i3)).qLct9R1Ik;
            float floatValue4 = f4 != null ? f4.floatValue() : 0.0f;
            if (floatValue != TimelineKeyframeEngine.ezDzCv6 || floatValue2 != TimelineKeyframeEngine.ezDzCv6 || floatValue3 != TimelineKeyframeEngine.ezDzCv6 || floatValue4 != TimelineKeyframeEngine.ezDzCv6) {
                fArr3[i2] = Float.valueOf(floatValue);
                fArr4[i2] = Float.valueOf(floatValue2);
                fArr[i3] = Float.valueOf(floatValue3);
                fArr2[i3] = Float.valueOf(floatValue4);
            }
            i2 = i3;
        }
        if (size >= 0) {
            while (true) {
                IexGxNR(arrayList, i, fArr[i], fArr3[i]);
                IexGxNR(arrayList2, i, fArr2[i], fArr4[i]);
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        return new mVr0MH(arrayList, arrayList2);
    }

    public static final float O6GpiiET(PUehrk pUehrk, String str) {
        Double ezDzCv62 = pUehrk.ezDzCv6(str);
        float doubleValue = (float) ((ezDzCv62 != null ? ezDzCv62.doubleValue() : 75.0d) / 100.0d);
        Float valueOf = Float.valueOf(doubleValue);
        if (Math.abs(doubleValue) > Float.MAX_VALUE) {
            valueOf = null;
        }
        if (valueOf != null) {
            return EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        return 0.75f;
    }

    public static final float QVd7WzeM(Double d, double d2) {
        Float valueOf = Float.valueOf((float) ((d != null ? d.doubleValue() : 0.0d) / d2));
        if (Math.abs(valueOf.floatValue()) > Float.MAX_VALUE) {
            valueOf = null;
        }
        return valueOf != null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static final String QsFrG(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final G47j96X UgSSdblux(View view, Graphics_x1Yof7A x1yof7a) {
        int[] iArr = EffectDef_lr.ul9uLJUM;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        x1yof7a.getLocationInWindow(iArr);
        float f = i - iArr[0];
        float f2 = i2 - iArr[1];
        return new G47j96X(f, f2, view.getWidth() + f, view.getHeight() + f2);
    }

    public static qUoEoaWS UhKhm3qDn(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            Analytics_hLre3N.ETXmI("Cannot read metadata.");
            return null;
        }
        duplicate.position(duplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j2 = duplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = duplicate.getInt();
                long j3 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    duplicate.position((int) (j3 + j));
                    qUoEoaWS quoeoaws = new qUoEoaWS();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    quoeoaws.ETXmI = duplicate;
                    quoeoaws.ADIKda = position;
                    int i6 = position - duplicate.getInt(position);
                    quoeoaws.AAWjF6fH = i6;
                    quoeoaws.QVd7WzeM = ((ByteBuffer) quoeoaws.ETXmI).getShort(i6);
                    return quoeoaws;
                }
            }
        }
        Analytics_hLre3N.ETXmI("Cannot read metadata.");
        return null;
    }

    public static String VIhQS3(String str) {
        str.getClass();
        String replace = str.replace('\\', '/');
        replace.getClass();
        if (!FrFCZD.M2b6zB(replace) && !FrFCZD.fOimT(replace, '/') && !FrFCZD.EdgpIq(replace, ':') && !FrFCZD.EdgpIq(replace, (char) 0)) {
            List<String> vMWSEP5G = FrFCZD.vMWSEP5G(replace, new char[]{'/'});
            if (!vMWSEP5G.isEmpty()) {
                for (String str2 : vMWSEP5G) {
                    if (!EffectDef_kpF3wsvz.efpUr(str2, "..") && str2.length() != 0 && !str2.equals(".")) {
                    }
                }
            }
            return replace;
        }
        throw new ryLm9ErVE(ODAl9zR2E.LyrUgTu, null, null, 6);
    }

    public static void VqSO4Lt(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            FUSQDn fUSQDn = (FUSQDn) obj;
            XHuvFl xHuvFl = new XHuvFl(fUSQDn);
            for (oOwmwT oowmwt : fUSQDn.whjgU) {
                boolean Ads_z = fUSQDn.l844Z == 0;
                zDVon zdvon = new zDVon(oowmwt, !Ads_z);
                if (!hashMap.containsKey(zdvon)) {
                    hashMap.put(zdvon, new HashSet());
                }
                Set set = (Set) hashMap.get(zdvon);
                if (!set.isEmpty() && Ads_z) {
                    throw new IllegalArgumentException("Multiple components provide " + oowmwt + ".");
                }
                set.add(xHuvFl);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (XHuvFl xHuvFl2 : (Set) it.next()) {
                for (CWnn3LT3 cWnn3LT3 : xHuvFl2.f6rOkeW.ezDzCv6) {
                    if (cWnn3LT3.ezDzCv6 == 0) {
                        Set<XHuvFl> set2 = (Set) hashMap.get(new zDVon(cWnn3LT3.f6rOkeW, cWnn3LT3.whjgU == 2));
                        if (set2 != null) {
                            for (XHuvFl xHuvFl3 : set2) {
                                xHuvFl2.whjgU.add(xHuvFl3);
                                xHuvFl3.ezDzCv6.add(xHuvFl2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            XHuvFl xHuvFl4 = (XHuvFl) it3.next();
            if (xHuvFl4.ezDzCv6.isEmpty()) {
                hashSet2.add(xHuvFl4);
            }
        }
        while (!hashSet2.isEmpty()) {
            XHuvFl xHuvFl5 = (XHuvFl) hashSet2.iterator().next();
            hashSet2.remove(xHuvFl5);
            i++;
            Iterator it4 = xHuvFl5.whjgU.iterator();
            while (it4.hasNext()) {
                XHuvFl xHuvFl6 = (XHuvFl) it4.next();
                xHuvFl6.ezDzCv6.remove(xHuvFl5);
                if (xHuvFl6.ezDzCv6.isEmpty()) {
                    hashSet2.add(xHuvFl6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            XHuvFl xHuvFl7 = (XHuvFl) it5.next();
            if (!xHuvFl7.ezDzCv6.isEmpty() && !xHuvFl7.whjgU.isEmpty()) {
                arrayList2.add(xHuvFl7.f6rOkeW);
            }
        }
        throw new kGm8R5("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()), 1);
    }

    public static void WfEYtijf(zCQXb zcqxb, BufferedOutputStream bufferedOutputStream) {
        int i = zcqxb.ezDzCv6;
        int i2 = zcqxb.ul9uLJUM;
        byte[] bArr = zcqxb.pCMOplmOO;
        int i3 = bArr != null ? 4 : 3;
        bufferedOutputStream.write(O6GpiiET);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeInt(i);
            dataOutputStream.writeInt(i2);
            dataOutputStream.writeByte(8);
            dataOutputStream.writeByte(bArr != null ? 6 : 2);
            int i4 = 0;
            dataOutputStream.writeByte(0);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeByte(0);
            dataOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            nATouEU(bufferedOutputStream, "IHDR", byteArray, byteArrayOutputStream.size());
            JmS9M7 jmS9M7 = new JmS9M7(bufferedOutputStream);
            Deflater deflater = new Deflater(4);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(jmS9M7, deflater, Parser.ARGC_LIMIT);
            int i5 = i * i3;
            try {
                byte[] bArr2 = new byte[i5];
                byte[] bArr3 = new byte[i5 + 1];
                int i6 = 0;
                while (i6 < i2) {
                    int i7 = i6 * i;
                    int Ads_i8 = i4;
                    int UI_i9 = Ads_i8;
                    while (Ads_i8 < i) {
                        int i10 = i4;
                        int i11 = i7 + Ads_i8;
                        bArr2[UI_i9] = zcqxb.l844Z[i11];
                        int i12 = i;
                        bArr2[UI_i9 + 1] = zcqxb.UgSSdblux[i11];
                        int i13 = UI_i9 + 3;
                        bArr2[UI_i9 + 2] = zcqxb.HFMOOd6dn[i11];
                        if (bArr != null) {
                            UI_i9 += 4;
                            bArr2[i13] = bArr[i11];
                        } else {
                            UI_i9 = i13;
                        }
                        Ads_i8++;
                        i4 = i10;
                        i = i12;
                    }
                    int i14 = i;
                    int i15 = i4;
                    bArr3[i15] = 1;
                    int i16 = i15;
                    while (i16 < i5) {
                        int i17 = i16 + 1;
                        bArr3[i17] = (byte) (bArr2[i16] - (i16 >= i3 ? bArr2[i16 - i3] : i15));
                        i16 = i17;
                    }
                    deflaterOutputStream.write(bArr3);
                    i6++;
                    i4 = i15;
                    i = i14;
                }
                deflaterOutputStream.finish();
                jmS9M7.f6rOkeW();
                deflaterOutputStream.close();
                deflater.end();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                new DataOutputStream(byteArrayOutputStream2).close();
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                byteArray2.getClass();
                nATouEU(bufferedOutputStream, "IEND", byteArray2, byteArrayOutputStream2.size());
                bufferedOutputStream.flush();
            } finally {
            }
        } finally {
        }
    }

    public static boolean YjE2wtb2(String str) {
        List vMWSEP5G = FrFCZD.vMWSEP5G(str, new char[]{'/'});
        String str2 = (String) BVWVeKmIb.Kw4VCW3(vMWSEP5G);
        return vMWSEP5G.contains("__MACOSX") || T2AXuk0.w1oFEcp8(str2, "._") || str2.equals(".DS_Store") || str2.equalsIgnoreCase("Thumbs.db") || str2.equalsIgnoreCase("desktop.ini");
    }

    public static final int efpUr(Gs0LuPN gs0LuPN, String str, Integer num) {
        str.getClass();
        if (!gs0LuPN.f6rOkeW.containsKey(str) && num != null) {
            return num.intValue();
        }
        Object f6rOkeW2 = gs0LuPN.f6rOkeW(str);
        Number number = f6rOkeW2 instanceof Number ? (Number) f6rOkeW2 : null;
        if (number == null) {
            throw new IllegalStateException(str.concat(" must be integer").toString());
        }
        double doubleValue = number.doubleValue();
        if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
            int i = (int) doubleValue;
            if (doubleValue == i) {
                return i;
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return 0;
    }

    public static float ezDzCv6(EdgeEffect edgeEffect, float f, float f2, RIs4oPKOG rIs4oPKOG) {
        float f3 = JrLrjMiS.f6rOkeW;
        double f6rOkeW2 = rIs4oPKOG.f6rOkeW() * 386.0878f * 160.0f * 0.84f;
        double d = JrLrjMiS.f6rOkeW * f6rOkeW2;
        float exp = (float) (Math.exp((JrLrjMiS.whjgU / JrLrjMiS.ezDzCv6) * Math.log((Math.abs(f) * 0.35f) / d)) * d);
        int i = Build.VERSION.SDK_INT;
        if (exp > (i >= 31 ? UI_tHwGk9.whjgU(edgeEffect) : 0.0f) * f2) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(f);
        if (i >= 31) {
            edgeEffect.onAbsorb(JYycKj);
            return f;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(JYycKj);
        }
        return f;
    }

    public static final void f6rOkeW(xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        xxxBs8 xxxbs82;
        PoseTrack_I5TUgJER i5TUgJER2;
        a9wpCYS.tGbU5au(790527681);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                DataModel_V5wTnZ v5wTnZ = new DataModel_V5wTnZ(null, DepthMeshTextureRenderer.lfEweIeJ);
                a9wpCYS.IlzY9q(v5wTnZ);
                NypfFTf = v5wTnZ;
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new UeIFbT8(bcoboemnl, 28);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf2;
            Eq1ja eq1ja = PoseTrack_nYRA3r.f6rOkeW;
            NI5BUy O6GpiiET2 = EffectDef_gFtJR2g0.O6GpiiET(hHi9mQZa.whjgU, a9wpCYS, 6);
            xxxbs82 = xxxbs8;
            i5TUgJER2 = i5TUgJER;
            EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{blasLsZbZ.whjgU.f6rOkeW(EffectDef_s4.tbvUv(oeH2scV0n, a9wpCYS, 2)), blasLsZbZ.f6rOkeW.f6rOkeW(O6GpiiET2)}, EffectDef_ahYTF0COw.ABtCvv(1070596993, new PoseTrack_EGpefQdRO(xxxbs82, bcoboemnl, i5TUgJER2, O6GpiiET2, oeH2scV0n), a9wpCYS), a9wpCYS, 56);
        } else {
            xxxbs82 = xxxbs8;
            i5TUgJER2 = i5TUgJER;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new LIGBr(xxxbs82, i5TUgJER2, i, 3);
        }
    }

    public static double[] j8bBm6Bc(double[] dArr, double[] dArr2) {
        double d = dArr[0];
        double d2 = dArr2[0];
        double d3 = dArr[1];
        double d4 = dArr2[3];
        double d5 = (d3 * d4) + (d * d2);
        double d6 = dArr2[1];
        double d7 = dArr2[4];
        double d8 = (d3 * d7) + (d * d6);
        double Ads_d9 = dArr2[2];
        double Graphics_d10 = dArr2[5];
        double UI_d11 = (d3 * Graphics_d10) + (d * Ads_d9) + dArr[2];
        double d12 = dArr[3];
        double d13 = dArr[4];
        return new double[]{d5, d8, UI_d11, (d4 * d13) + (d2 * d12), (d7 * d13) + (d6 * d12), (d13 * Graphics_d10) + (d12 * Ads_d9) + dArr[5]};
    }

    public static final int jFnKp(PoseTrack_LHyLa1wa lHyLa1wa, m2OfPOg7 m2ofpog7) {
        return (int) (m2ofpog7 == m2OfPOg7.ADIKda ? lHyLa1wa.wZgCypW & 4294967295L : lHyLa1wa.wZgCypW >> 32);
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = nccOKIk2y;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Compress", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = FLGa5.whjgU;
        T6lqm57d t6lqm57d = new T6lqm57d(j);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(8.0f, 19.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.ADIKda(-4.0f, -4.0f);
        ol8hshfc.ADIKda(-4.0f, 4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(16.0f, 4.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, -3.0f, 13.0f, 1.0f, -2.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.pCMOplmOO(8.0f, 4.0f);
        v9PYFr2V.LjzdkTaiR(ol8hshfc, 4.0f, 4.0f, 4.0f, -4.0f);
        ol8hshfc.AAWjF6fH(4.0f, 9.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        cJndfciT.kYyJL6z(ol8hshfc, 20.0f, 9.0f, 4.0f, 9.0f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        T6lqm57d t6lqm57d2 = new T6lqm57d(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(4.0f, 12.0f));
        arrayList.add(new HjjZ8(16.0f));
        arrayList.add(new pcf73e(2.0f));
        arrayList.add(new FLNiR1(4.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        nccOKIk2y = whjgU2;
        return whjgU2;
    }

    public static uPO8W l844Z() {
        return new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Output", null, 1, false, null, false, null, null, 32064);
    }

    public static final int[] lfEweIeJ(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = Timeline_an1.nRQYckxJL(((FLGa5) list.get(i)).f6rOkeW);
        }
        return iArr;
    }

    public static void nATouEU(BufferedOutputStream bufferedOutputStream, String str, byte[] bArr, int i) {
        byte[] bytes = str.getBytes(ePEtAg9.whjgU);
        bytes.getClass();
        DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);
        dataOutputStream.writeInt(i);
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.write(bArr, 0, i);
        CRC32 crc32 = new CRC32();
        crc32.update(bytes);
        crc32.update(bArr, 0, i);
        dataOutputStream.writeInt((int) crc32.getValue());
    }

    public static final void nRQYckxJL(ArrayList arrayList, ArrayList arrayList2, int i, float f, float f2) {
        arrayList.set(i, AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList.get(i), null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, Float.valueOf(f), null, 1535));
        arrayList2.set(i, AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList2.get(i), null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, Float.valueOf(f2), null, 1535));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List nccOKIk2y(float f) {
        boolean Ads_z = false;
        String str = null;
        uPO8W upo8w = new uPO8W("cellSize", "Cell Size", f, 0.005f, 5.0f, 1000.0f, null, "Grid", null, 1, false, null, Ads_z, str, null, 32064);
        uPO8W rj2oTU2 = Graphics_eUIIUBuip.rj2oTU("orientation", "Orientation", oq9Xze3p.w1oFEcp8("Pointy Top", "Flat Top"), 0, "Grid", 8);
        Object[] objArr = 0 == true ? 1 : 0;
        return oq9Xze3p.w1oFEcp8(upo8w, rj2oTU2, new uPO8W("gridAngle", "Grid Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, objArr, "Grid", null, 0, Ads_z, str, true, null, null, 28512), new uPO8W("offsetX", "Offset X", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 1000.0f, null, "Grid", null, 1, false, null, false, 0 == true ? 1 : 0, null, 32064), new uPO8W("offsetY", "Offset Y", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 1000.0f, null, "Grid", null, 1, false, null, false, 0 == true ? 1 : 0, null, 32064));
    }

    public static blLXY nxY6Wnl(byte[] bArr, float f) {
        byte Ads_b = 0;
        uJBfz2bD ujbfz2bd = new uJBfz2bD(new To5tjQ(bArr, Ads_b, Ads_b), bArr.length);
        ujbfz2bd.kYyJL6z();
        ujbfz2bd.kYyJL6z();
        PUehrk nATouEU = EffectDef_IbZHUkiv.nATouEU(ujbfz2bd, 0);
        if (EffectDef_kpF3wsvz.efpUr(nATouEU.f6rOkeW("masterFXSwitch"), Boolean.FALSE)) {
            return new blLXY(iSrlW8ZYG.ADIKda);
        }
        Double ezDzCv62 = nATouEU.ezDzCv6("Scl ");
        float doubleValue = (float) (ezDzCv62 != null ? ezDzCv62.doubleValue() : 100.0d);
        Float valueOf = Float.valueOf(doubleValue);
        if (doubleValue <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(doubleValue) > Float.MAX_VALUE) {
            valueOf = null;
        }
        float floatValue = (valueOf != null ? valueOf.floatValue() : 100.0f) / 100.0f;
        ArrayList arrayList = new ArrayList();
        rGxYDgGQl(nATouEU, arrayList, "SoFi", "solidFillMulti", new ToI0c9rWw(7));
        rGxYDgGQl(nATouEU, arrayList, "GrFl", "gradientFillMulti", new ToI0c9rWw(8));
        rGxYDgGQl(nATouEU, arrayList, "patternFill", null, new ToI0c9rWw(9));
        rGxYDgGQl(nATouEU, arrayList, "IrGl", null, new HlQXtZ6tK(floatValue, 15));
        rGxYDgGQl(nATouEU, arrayList, "IrSh", "innerShadowMulti", new CjvSq788t(f, floatValue, 2));
        rGxYDgGQl(nATouEU, arrayList, "ChFX", null, new HlQXtZ6tK(floatValue, 16));
        rGxYDgGQl(nATouEU, arrayList, "ebbl", null, new CjvSq788t(floatValue, f, 3));
        rGxYDgGQl(nATouEU, arrayList, "FrFX", "frameFXMulti", new HlQXtZ6tK(floatValue, 17));
        rGxYDgGQl(nATouEU, arrayList, "OrGl", null, new HlQXtZ6tK(floatValue, 18));
        rGxYDgGQl(nATouEU, arrayList, "DrSh", "dropShadowMulti", new CjvSq788t(f, floatValue, 4));
        return new blLXY(arrayList);
    }

    public static final Integer oi1me3gJ(int i) {
        if (i == 5) {
            return 33;
        }
        if (i == 6) {
            return 130;
        }
        if (i == 3) {
            return 17;
        }
        if (i == 4) {
            return 66;
        }
        if (i == 1) {
            return 2;
        }
        return i == 2 ? 1 : null;
    }

    public static void pCMOplmOO(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.qLct9R1Ik("fromIndex: ", ", toIndex: ", i, ", size: ", i2), i3);
        } else {
            if (i <= i2) {
                return;
            }
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("fromIndex: ", i, " > toIndex: ", i2));
        }
    }

    public static String qLct9R1Ik(long j, String str, ArrayList arrayList) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        gs0LuPN.v1apS("keyflow.presets", "format");
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("formatVersion", 1);
        linkedHashMap.put("minReaderVersion", 1);
        gs0LuPN.v1apS(str, "name");
        linkedHashMap.put("createdAt", Long.valueOf(j));
        owCtUf owctuf = new owCtUf();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            int i2 = i + 1;
            INj0gv iNj0gv = (INj0gv) obj;
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            gs0LuPN2.v1apS("preset", "kind");
            gs0LuPN2.v1apS(iNj0gv.f6rOkeW, "id");
            gs0LuPN2.v1apS(iNj0gv.whjgU, "name");
            owCtUf owctuf2 = new owCtUf();
            ArrayList arrayList2 = dVzkvP7Oj.f6rOkeW;
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                int i4 = size;
                int i5 = i2;
                if (iNj0gv.ezDzCv6.contains((oppTp4jub) obj2)) {
                    arrayList3.add(obj2);
                }
                size = i4;
                i2 = i5;
            }
            int i6 = size;
            int i7 = i2;
            int size3 = arrayList3.size();
            int Ads_i8 = 0;
            while (Ads_i8 < size3) {
                Object obj3 = arrayList3.get(Ads_i8);
                Ads_i8++;
                owctuf2.LyrUgTu(((oppTp4jub) obj3).name());
            }
            gs0LuPN2.v1apS(owctuf2, "parts");
            Boolean valueOf = Boolean.valueOf(iNj0gv.ul9uLJUM);
            LinkedHashMap linkedHashMap2 = gs0LuPN2.f6rOkeW;
            linkedHashMap2.put("animated", valueOf);
            linkedHashMap2.put("sampleMs", Long.valueOf(iNj0gv.l844Z));
            linkedHashMap2.put("durationMs", Long.valueOf(iNj0gv.UgSSdblux));
            linkedHashMap2.put("createdAt", Long.valueOf(iNj0gv.HFMOOd6dn));
            owCtUf owctuf3 = new owCtUf();
            for (fgMV2wJO fgmv2wjo : iNj0gv.ADIKda) {
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                gs0LuPN3.v1apS(fgmv2wjo.f6rOkeW, "id");
                gs0LuPN3.v1apS(fgmv2wjo.whjgU, "name");
                owctuf3.LyrUgTu(gs0LuPN3);
            }
            gs0LuPN2.v1apS(owctuf3, "effects");
            VGrjK205n vGrjK205n = iNj0gv.AAWjF6fH;
            if (vGrjK205n != null) {
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                gs0LuPN4.v1apS(vGrjK205n.f6rOkeW, "id");
                gs0LuPN4.v1apS(vGrjK205n.whjgU, "name");
                gs0LuPN2.v1apS(gs0LuPN4, "font");
            }
            DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
            List list = BBKhA.f6rOkeW;
            gs0LuPN2.v1apS(new Gs0LuPN(Timeline_NnFHqt.pCMOplmOO(BBKhA.ezDzCv6(Timeline_xc1.LjzdkTaiR(iNj0gv.pCMOplmOO)))), "state");
            owctuf.LyrUgTu(gs0LuPN2);
            size = i6;
            i = i7;
        }
        gs0LuPN.v1apS(owctuf, "items");
        return gs0LuPN.toString();
    }

    public static boolean rDKpR1(List list, List list2) {
        if (list.size() >= 2 && list.size() == list2.size()) {
            List pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new H6eEapd(3));
            List pKfbhz12 = BVWVeKmIb.pKfbhz1(list2, new H6eEapd(4));
            int size = pKfbhz1.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    int size2 = pKfbhz1.size();
                    for (int i2 = 1; i2 < size2; i2++) {
                        if (((AXn6vn2N) pKfbhz1.get(i2)).AAWjF6fH != ((AXn6vn2N) pKfbhz1.get(i2 - 1)).AAWjF6fH) {
                        }
                    }
                    return true;
                }
                if (((AXn6vn2N) pKfbhz1.get(i)).AAWjF6fH != ((AXn6vn2N) pKfbhz12.get(i)).AAWjF6fH) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [dLG4I] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void rGxYDgGQl(PUehrk pUehrk, ArrayList arrayList, String str, String str2, dLG4I dlg4i) {
        ArrayList arrayList2;
        ?? UhKhm3qDn;
        sUn1HSqz sun1hsqz;
        if (str2 != null) {
            Object obj = pUehrk.whjgU.get(str2);
            bS7MX bs7mx = obj instanceof bS7MX ? (bS7MX) obj : null;
            if (bs7mx != null) {
                arrayList2 = bs7mx.f6rOkeW;
                if (arrayList2 == null) {
                    UhKhm3qDn = new ArrayList();
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        BHBDtQ bHBDtQ = (BHBDtQ) obj2;
                        PUehrk pUehrk2 = bHBDtQ instanceof PUehrk ? (PUehrk) bHBDtQ : null;
                        if (pUehrk2 != null) {
                            UhKhm3qDn.add(pUehrk2);
                        }
                    }
                } else {
                    UhKhm3qDn = oq9Xze3p.UhKhm3qDn(pUehrk.ul9uLJUM(str));
                }
                for (PUehrk pUehrk3 : UhKhm3qDn) {
                    if (!EffectDef_kpF3wsvz.efpUr(pUehrk3.f6rOkeW("enab"), Boolean.FALSE) && (sun1hsqz = (sUn1HSqz) dlg4i.invoke(pUehrk3)) != null) {
                        arrayList.add(sun1hsqz);
                    }
                }
            }
        }
        arrayList2 = null;
        if (arrayList2 == null) {
        }
        while (r4.hasNext()) {
        }
    }

    public static uPO8W rinpGNjq6(float f, float f2, String str, String str2, String str3) {
        return new uPO8W(str, str2, f, TimelineKeyframeEngine.ezDzCv6, f2, 10000.0f, null, str3, null, 2, false, null, false, null, null, 32064);
    }

    public static String rj2oTU(String str) {
        str.getClass();
        String obj = FrFCZD.KGq6Kc274(str).toString();
        Pattern compile = Pattern.compile("[^\\p{L}\\p{N} _-]");
        compile.getClass();
        obj.getClass();
        String replaceAll = compile.matcher(obj).replaceAll(" ");
        replaceAll.getClass();
        Pattern compile2 = Pattern.compile("\\s+");
        compile2.getClass();
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
        replaceAll2.getClass();
        String DVehOvVpO = FrFCZD.DVehOvVpO(40, FrFCZD.KGq6Kc274(replaceAll2).toString());
        if (DVehOvVpO.length() == 0) {
            DVehOvVpO = "Presets";
        }
        return DVehOvVpO.concat(".kfpreset");
    }

    public static final dckJoht tGbU5au(int i) {
        if (i == 1) {
            return new dckJoht(2);
        }
        if (i == 2) {
            return new dckJoht(1);
        }
        if (i == 17) {
            return new dckJoht(3);
        }
        if (i == 33) {
            return new dckJoht(5);
        }
        if (i == 66) {
            return new dckJoht(4);
        }
        if (i != 130) {
            return null;
        }
        return new dckJoht(6);
    }

    public static float udFZ2CUi(PUehrk pUehrk, String str) {
        Double ezDzCv62 = pUehrk.ezDzCv6(str);
        float doubleValue = (float) ((ezDzCv62 != null ? ezDzCv62.doubleValue() : 0.0d) / 100.0d);
        Float valueOf = Float.valueOf(doubleValue);
        if (Math.abs(doubleValue) > Float.MAX_VALUE) {
            valueOf = null;
        }
        return valueOf != null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static void ul9uLJUM(int i, int i2, int i3, String str, StringBuilder sb, boolean Ads_z) {
        String rGxYDgGQl2;
        int i4 = i2;
        if (i3 == 1) {
            sb.append(H6OWkXZ5h.VqSO4Lt(Ads_z ? "v = " : "v = v + ", i > 1 ? str.concat("[0]") : str, ";\n"));
            return;
        }
        if (i4 < 0 || i4 >= i3) {
            i4 = -1;
        }
        if (i4 >= 0) {
            String QVd7WzeM2 = i > 1 ? x81uH1X.QVd7WzeM(str, "[", i4, "]") : str;
            sb.append("v = v.slice();\n");
            if (Ads_z) {
                rGxYDgGQl2 = "v[" + i4 + "] = " + QVd7WzeM2 + ";\n";
            } else {
                rGxYDgGQl2 = H6OWkXZ5h.rGxYDgGQl(QVd7WzeM2, ";\n", lwH0w.qLct9R1Ik("v[", "] = v[", i4, "] + ", i4));
            }
            sb.append(rGxYDgGQl2);
            return;
        }
        if (!Ads_z) {
            sb.append("v = add(v, ");
            sb.append(str);
            sb.append(");\n");
            return;
        }
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i3);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                sb.append("v = [");
                sb.append(BVWVeKmIb.RB9Whqf(arrayList, ", ", null, null, null, 62));
                sb.append("];\n");
                return;
            }
            int nextInt = vga4y9fVar.nextInt();
            arrayList.add(i == 1 ? str : nextInt < i ? x81uH1X.QVd7WzeM(str, "[", nextInt, "]") : lwH0w.ADIKda(nextInt, "v[", "]"));
        }
    }

    public static String v1apS(GUl4V gUl4V) {
        Object obj;
        Iterator it;
        boolean Ads_z;
        int i;
        double d;
        DataModel_ghIqyIBc ghiqyibc;
        String VqSO4Lt2;
        int i2;
        double d2;
        int i3;
        List list = gUl4V.whjgU;
        if (list.isEmpty()) {
            return "";
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(gUl4V.f6rOkeW, 1, 4);
        StringBuilder sb = new StringBuilder();
        sb.append("// kf-builder v1 ");
        sb.append("n=" + Nz1TwXGk + "|" + BVWVeKmIb.RB9Whqf(list, ";", null, null, new PoseTrack_ySJ5HDW(3), 30));
        sb.append('\n');
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            E4sIsMJ e4sIsMJ = (E4sIsMJ) obj;
            if ((e4sIsMJ instanceof oKLLT) && ((oKLLT) e4sIsMJ).whjgU) {
                break;
            }
        }
        oKLLT okllt = (oKLLT) obj;
        boolean z2 = okllt != null;
        if (okllt != null) {
            sb.append("posterizeTime(");
            double d3 = okllt.f6rOkeW;
            if (d3 < 0.1d) {
                d3 = 0.1d;
            }
            sb.append(BeCsUfuE(d3));
            sb.append(");\nvar v = valueAtTime(time);\n");
        } else {
            sb.append("var v = value;\n");
        }
        Iterator it3 = list.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            E4sIsMJ e4sIsMJ2 = (E4sIsMJ) next;
            if (e4sIsMJ2.f6rOkeW()) {
                String pCMOplmOO2 = lwH0w.pCMOplmOO(i5, "k");
                if (e4sIsMJ2 instanceof up247) {
                    up247 up247Var = (up247) e4sIsMJ2;
                    String str = up247Var.whjgU;
                    double d4 = up247Var.HFMOOd6dn;
                    double d5 = up247Var.UgSSdblux;
                    Ads_z = z2;
                    double d6 = up247Var.ETXmI;
                    int i6 = Nz1TwXGk;
                    double d7 = up247Var.AAWjF6fH;
                    it = it3;
                    double d8 = up247Var.QVd7WzeM;
                    double Ads_d9 = up247Var.ADIKda;
                    String VqSO4Lt3 = H6OWkXZ5h.VqSO4Lt("thisComp.layer(", wDcZsq(str), ")");
                    v88DkvF v88dkvf = up247Var.ezDzCv6;
                    if (v88dkvf instanceof fX7wcA) {
                        fX7wcA fx7wca = (fX7wcA) v88dkvf;
                        String str2 = fx7wca.f6rOkeW;
                        int i7 = -1;
                        int ETXmI2 = ETXmI(str2);
                        d = d7;
                        if (ETXmI2 > 1 && (i3 = fx7wca.whjgU) >= 0 && i3 < ETXmI2) {
                            i7 = i3;
                        }
                        String ETXmI3 = v9PYFr2V.ETXmI(VqSO4Lt3, ".", str2);
                        if (i7 >= 0) {
                            ETXmI2 = 1;
                        }
                        ghiqyibc = new DataModel_ghIqyIBc(ETXmI3, Integer.valueOf(ETXmI2), Integer.valueOf(i7));
                    } else {
                        d = d7;
                        if (!(v88dkvf instanceof DmcF5ROt)) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        DmcF5ROt dmcF5ROt = (DmcF5ROt) v88dkvf;
                        ghiqyibc = new DataModel_ghIqyIBc(VqSO4Lt3 + ".effect(" + wDcZsq(dmcF5ROt.f6rOkeW) + ")(" + wDcZsq(dmcF5ROt.whjgU) + ")", 1, -1);
                    }
                    String str3 = (String) ghiqyibc.ADIKda;
                    int intValue = ((Number) ghiqyibc.AAWjF6fH).intValue();
                    int intValue2 = ((Number) ghiqyibc.QVd7WzeM).intValue();
                    double Graphics_d10 = up247Var.LyrUgTu;
                    if (Graphics_d10 == 0.0d) {
                        VqSO4Lt2 = v9PYFr2V.AAWjF6fH(str3, Ads_z ? ".valueAtTime(time)" : ".value");
                    } else {
                        VqSO4Lt2 = cJndfciT.VqSO4Lt(str3, ".valueAtTime(time - ", BeCsUfuE(Graphics_d10), ")");
                    }
                    if (intValue2 >= 0) {
                        VqSO4Lt2 = x81uH1X.QVd7WzeM(VqSO4Lt2, "[", intValue2, "]");
                    }
                    if (intValue == 1) {
                        if (!up247Var.pCMOplmOO) {
                            i2 = intValue;
                            d2 = 1.0d;
                        } else if (up247Var.yzolvGg) {
                            String BeCsUfuE = BeCsUfuE(Ads_d9);
                            d2 = 1.0d;
                            String BeCsUfuE2 = BeCsUfuE(d);
                            String BeCsUfuE3 = BeCsUfuE(d8);
                            String BeCsUfuE4 = BeCsUfuE(d6);
                            i2 = intValue;
                            StringBuilder kYyJL6z2 = H6OWkXZ5h.kYyJL6z("linear(", VqSO4Lt2, ", ", BeCsUfuE, ", ");
                            x81uH1X.O6GpiiET(kYyJL6z2, BeCsUfuE2, ", ", BeCsUfuE3, ", ");
                            VqSO4Lt2 = H6OWkXZ5h.rGxYDgGQl(BeCsUfuE4, ")", kYyJL6z2);
                        } else {
                            i2 = intValue;
                            d2 = 1.0d;
                            VqSO4Lt2 = d == Ads_d9 ? BeCsUfuE(d8) : x81uH1X.wZgCypW(H6OWkXZ5h.kYyJL6z("(", BeCsUfuE(d8), " + (", VqSO4Lt2, " - "), BeCsUfuE(Ads_d9), ") * ", BeCsUfuE((d6 - d8) / (d - Ads_d9)), ")");
                        }
                        if (d5 != d2) {
                            VqSO4Lt2 = v9PYFr2V.ETXmI(VqSO4Lt2, " * ", BeCsUfuE(d5));
                        }
                        if (d4 != 0.0d) {
                            VqSO4Lt2 = v9PYFr2V.ETXmI(VqSO4Lt2, " + ", BeCsUfuE(d4));
                        }
                    } else {
                        i2 = intValue;
                        if (d5 != 1.0d) {
                            VqSO4Lt2 = cJndfciT.qLct9R1Ik("mul(", VqSO4Lt2, ", ", BeCsUfuE(d5), ")");
                        }
                        if (d4 != 0.0d) {
                            VqSO4Lt2 = cJndfciT.qLct9R1Ik("add(", VqSO4Lt2, ", ", BeCsUfuE(d4), ")");
                        }
                    }
                    x81uH1X.O6GpiiET(sb, "var ", pCMOplmOO2, " = ", VqSO4Lt2);
                    sb.append(";\n");
                    i = i6;
                    ul9uLJUM(i2, up247Var.l844Z, i, pCMOplmOO2, sb, up247Var.ul9uLJUM == YDUwz.ADIKda);
                } else {
                    it = it3;
                    Ads_z = z2;
                    if (e4sIsMJ2 instanceof oOxiq) {
                        sb.append("seedRandom(");
                        oOxiq ooxiq = (oOxiq) e4sIsMJ2;
                        sb.append(ooxiq.ezDzCv6);
                        sb.append(", false);\n");
                        sb.append("var ");
                        sb.append(pCMOplmOO2);
                        sb.append(" = sub(wiggle(");
                        sb.append(BeCsUfuE(ooxiq.f6rOkeW));
                        sb.append(", ");
                        sb.append(BeCsUfuE(ooxiq.whjgU));
                        sb.append("), value);\n");
                        ul9uLJUM(Nz1TwXGk, ooxiq.ul9uLJUM, Nz1TwXGk, pCMOplmOO2, sb, false);
                    } else if (e4sIsMJ2 instanceof FukqocW5q) {
                        sb.append("var ");
                        sb.append(pCMOplmOO2);
                        sb.append(" = ");
                        FukqocW5q fukqocW5q = (FukqocW5q) e4sIsMJ2;
                        sb.append(BeCsUfuE(fukqocW5q.f6rOkeW));
                        sb.append(" * Math.sin(2 * Math.PI * ");
                        sb.append(BeCsUfuE(fukqocW5q.whjgU));
                        sb.append(" * time + ");
                        sb.append(BeCsUfuE(fukqocW5q.ezDzCv6));
                        sb.append(" * Math.PI / 180);\n");
                        i = Nz1TwXGk;
                        ul9uLJUM(1, fukqocW5q.ul9uLJUM, i, pCMOplmOO2, sb, false);
                    } else if (e4sIsMJ2 instanceof M5E9jh) {
                        sb.append("var ");
                        sb.append(pCMOplmOO2);
                        sb.append(" = sub(loopOut(\"");
                        sb.append(((M5E9jh) e4sIsMJ2).f6rOkeW.ADIKda);
                        sb.append("\"), value);\n");
                        ul9uLJUM(Nz1TwXGk, -1, Nz1TwXGk, pCMOplmOO2, sb, false);
                    } else if (!(e4sIsMJ2 instanceof oKLLT)) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                }
                Nz1TwXGk = i;
            } else {
                it = it3;
                Ads_z = z2;
            }
            i4 = i5;
            z2 = Ads_z;
            it3 = it;
        }
        sb.append("return v;\n");
        return sb.toString();
    }

    public static final void vm8bbaTX(ArrayList arrayList, ArrayList arrayList2, int i, float f, float f2) {
        arrayList.set(i, AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList.get(i), null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, Float.valueOf(f), 1023));
        arrayList2.set(i, AXn6vn2N.f6rOkeW((AXn6vn2N) arrayList2.get(i), null, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, Float.valueOf(f2), 1023));
    }

    public static String vnhhF08tq(String str, String str2) {
        return "\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nuniform sampler2D uTexture;\nuniform mat3 uLayerToLocal;\nuniform mat3 uLocalToUv;\nuniform vec2 uTexelSize;\nvarying vec2 vTex;\n// CLAMP_TO_EDGE would smear the frame border into the cells; past the frame Net_is empty.\nvec4 hexRead(vec2 uv) {\n    return texture2D(uTexture, uv) * (step(0.0, uv.x) * step(uv.x, 1.0) * step(0.0, uv.y) * step(uv.y, 1.0));\n}\n".concat(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str.concat("\nvoid main() {\n    gl_FragColor = %FN%(vTex);\n}\n"), "%P%", "u"), "%FN%", str2), "%READ%", "hexRead"));
    }

    public static float w1oFEcp8(PUehrk pUehrk, String str) {
        Double ezDzCv62 = pUehrk.ezDzCv6(str);
        float doubleValue = (float) (ezDzCv62 != null ? ezDzCv62.doubleValue() : 0.0d);
        Float valueOf = Float.valueOf(doubleValue);
        if (Math.abs(doubleValue) > Float.MAX_VALUE) {
            valueOf = null;
        }
        return valueOf != null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 10000.0f) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static String wDcZsq(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt == 8232) {
                sb.append("\\u2028");
            } else if (charAt == 8233) {
                sb.append("\\u2029");
            } else if (charAt < ' ') {
                sb.append("\\u");
                EffectDef_ahYTF0COw.u7AVZt5(16);
                String num = Integer.toString(charAt, 16);
                num.getClass();
                sb.append(FrFCZD.RJNeFuOXC(4, num));
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static double[] wG8XtF(double[] dArr) {
        double d = (dArr[0] * dArr[4]) - (dArr[1] * dArr[3]);
        if (d == 0.0d || Math.abs(d) > Double.MAX_VALUE) {
            return null;
        }
        double d2 = dArr[4] / d;
        double d3 = (-dArr[1]) / d;
        double d4 = (-dArr[3]) / d;
        double d5 = dArr[0] / d;
        double d6 = dArr[2];
        double d7 = dArr[5];
        return new double[]{d2, d3, -((d3 * d7) + (d2 * d6)), d4, d5, -((d7 * d5) + (d6 * d4))};
    }

    public static w7gilKt wZgCypW(String str) {
        Object qTFpCLH;
        Object qTFpCLH2;
        DataModel_yluye yluyeVar;
        long length = str.length();
        Hr5Q6MWKd hr5Q6MWKd = Hr5Q6MWKd.QVd7WzeM;
        if (length > 4194304) {
            return new NuFyTHO(hr5Q6MWKd);
        }
        String obj = FrFCZD.vw9q9qHLp(str).toString();
        boolean w1oFEcp8 = T2AXuk0.w1oFEcp8(obj, "{");
        Hr5Q6MWKd hr5Q6MWKd2 = Hr5Q6MWKd.ADIKda;
        if (!w1oFEcp8) {
            return new NuFyTHO(hr5Q6MWKd2);
        }
        try {
            qTFpCLH = new Gs0LuPN(obj);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        Gs0LuPN gs0LuPN = (Gs0LuPN) qTFpCLH;
        Hr5Q6MWKd hr5Q6MWKd3 = Hr5Q6MWKd.ETXmI;
        if (gs0LuPN == null) {
            return new NuFyTHO(hr5Q6MWKd3);
        }
        if (!gs0LuPN.rj2oTU("format", "").equals("keyflow.presets")) {
            return new NuFyTHO(hr5Q6MWKd2);
        }
        if (gs0LuPN.yzolvGg(1, "minReaderVersion") > 1) {
            return new NuFyTHO(Hr5Q6MWKd.AAWjF6fH);
        }
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("items");
        if (LyrUgTu2 == null) {
            return new NuFyTHO(hr5Q6MWKd3);
        }
        ArrayList arrayList = LyrUgTu2.f6rOkeW;
        if (arrayList.size() > 500) {
            return new NuFyTHO(hr5Q6MWKd);
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object HFMOOd6dn2 = LyrUgTu2.HFMOOd6dn(i2);
            Gs0LuPN gs0LuPN2 = HFMOOd6dn2 instanceof Gs0LuPN ? (Gs0LuPN) HFMOOd6dn2 : null;
            if (gs0LuPN2 != null) {
                try {
                    qTFpCLH2 = LyrUgTu(gs0LuPN2);
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    qTFpCLH2 = null;
                }
                yluyeVar = (DataModel_yluye) qTFpCLH2;
            } else {
                yluyeVar = null;
            }
            if (yluyeVar == null) {
                i++;
            } else {
                Object obj2 = yluyeVar.AAWjF6fH;
                Object obj3 = yluyeVar.ADIKda;
                arrayList2.add(obj3);
                if (!((Collection) obj2).isEmpty()) {
                    linkedHashMap.put(((INj0gv) obj3).f6rOkeW, obj2);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = dVzkvP7Oj.f6rOkeW;
            return new vjAvwZuom(new AuVqhm3i(dVzkvP7Oj.f6rOkeW(gs0LuPN.rj2oTU("name", ""), ((INj0gv) BVWVeKmIb.K54fJgGL(arrayList2)).whjgU), arrayList2), i, linkedHashMap);
        }
        if (i <= 0) {
            hr5Q6MWKd3 = Hr5Q6MWKd.yzolvGg;
        }
        return new NuFyTHO(hr5Q6MWKd3);
    }

    public static final void whjgU(xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(155925518);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            boolean Ads_z = a9wpCYS.QVd7WzeM(blasLsZbZ.f6rOkeW) != null;
            boolean z2 = a9wpCYS.QVd7WzeM(blasLsZbZ.whjgU) != null;
            if (Ads_z && z2) {
                a9wpCYS.rinpGNjq6(-1977156178);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, true);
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
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                i5TUgJER.invoke(a9wpCYS, Integer.valueOf((i2 >> 3) & 14));
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(false);
            } else if (Ads_z) {
                a9wpCYS.rinpGNjq6(-1976965962);
                EffectDef_s4.wG8XtF(xxxbs8, i5TUgJER, a9wpCYS, i2 & Token.VAR);
                a9wpCYS.VqSO4Lt(false);
            } else if (z2) {
                a9wpCYS.rinpGNjq6(-1976815178);
                PoseTrack_nYRA3r.ul9uLJUM(xxxbs8, i5TUgJER, a9wpCYS, i2 & Token.VAR);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-1976684761);
                f6rOkeW(xxxbs8, i5TUgJER, a9wpCYS, i2 & Token.VAR);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new LIGBr(xxxbs8, i5TUgJER, i, i3);
        }
    }

    public static void yzolvGg(String str, String str2, Object obj) {
        if (Log.isLoggable("TRuntime.".concat(str), 3)) {
            String.format(str2, obj);
        }
    }

    public abstract xDn4fNikm u7AVZt5();
}
