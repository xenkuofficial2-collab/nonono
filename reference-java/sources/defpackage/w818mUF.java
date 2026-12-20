package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class w818mUF {
    public static final Object CGCJaHsiIM(String str) {
        return new Rq51cP(str, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 254);
    }

    public static final void GKq38MfC(ArrayList arrayList) {
        try {
            EffectDef_X5eGk7w.f6rOkeW = arrayList;
        } catch (Throwable unused) {
        }
    }

    public static final Object GNJJJSAf(YcwJX2lV ycwJX2lV) {
        if (ycwJX2lV == null) {
            return null;
        }
        String str = ycwJX2lV.c3kDDFvK3;
        if ("BOOL".equalsIgnoreCase(str)) {
            String str2 = ycwJX2lV.GNJJJSAf;
            String str3 = ycwJX2lV.CGCJaHsiIM;
            float f = ycwJX2lV.VjuiSz15;
            String str4 = ycwJX2lV.IIZXRTC;
            String UHRdfFZU = UHRdfFZU(str2);
            float f2 = TimelineKeyframeEngine.ezDzCv6;
            if (f > TimelineKeyframeEngine.ezDzCv6) {
                f2 = 1.0f;
            }
            return new uPO8W(UHRdfFZU, str3, f2, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, wecL2D87.BOOL, str4, iSrlW8ZYG.ADIKda, 0, false, null, false, null, u3kuG.ADIKda);
        }
        ArrayList arrayList = ycwJX2lV.sJLpDVHI;
        if (!"CHOICE".equalsIgnoreCase(str) || arrayList == null || arrayList.size() < 2) {
            return gF9zmS4(ycwJX2lV.GNJJJSAf, ycwJX2lV.CGCJaHsiIM, ycwJX2lV.VjuiSz15, ycwJX2lV.UHRdfFZU, ycwJX2lV.gF9zmS4, ycwJX2lV.GKq38MfC, ycwJX2lV.IIZXRTC);
        }
        String str5 = ycwJX2lV.GNJJJSAf;
        String str6 = ycwJX2lV.CGCJaHsiIM;
        int i = (int) ycwJX2lV.VjuiSz15;
        String str7 = ycwJX2lV.IIZXRTC;
        String UHRdfFZU2 = UHRdfFZU(str5);
        if (arrayList.size() < 2) {
            return gF9zmS4(str5, str6, i, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, str7);
        }
        return new uPO8W(UHRdfFZU2, str6, MLInfer_YEM40JkT.UHRdfFZU(i, 0, r2), TimelineKeyframeEngine.ezDzCv6, arrayList.size() - 1, 1.0f, wecL2D87.CHOICE, str7, arrayList, 0, false, null, false, null, u3kuG.ADIKda);
    }

    public static String UHRdfFZU(String str) {
        if (str == null || str.length() < 2) {
            return str;
        }
        char charAt = str.charAt(0);
        if (charAt == 'u' || charAt == 'U') {
            char charAt2 = str.charAt(1);
            if (Character.isUpperCase(charAt2)) {
                char lowerCase = Character.toLowerCase(charAt2);
                String substring = str.substring(2);
                SpeIa36AK.UHRdfFZU(substring, "substring(...)");
                return lowerCase + substring;
            }
        }
        return str;
    }

    public static final Object VjuiSz15(String str, String str2, String str3, ArrayList arrayList, List list) {
        return new ObpsH(str, str2, str3, arrayList, list, null, LQieKsISC.ADIKda, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 134217632);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        if (r0 <= 0.3f) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        if (r0 <= 0.3f) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object gF9zmS4(String str, String str2, float f, float f2, float f3, float f4, String str3) {
        int i;
        String UHRdfFZU = UHRdfFZU(str);
        float abs = Math.abs(f3 - f2);
        float f5 = 1.0f;
        if (f4 <= TimelineKeyframeEngine.ezDzCv6 || f4 >= 1.0f) {
            if (f4 < 500.0f) {
                if (f4 >= 50.0f) {
                    if (abs > TimelineKeyframeEngine.ezDzCv6) {
                    }
                    i = 2;
                } else {
                    if (5.0f > f4 || f4 > 15.0f) {
                        if (abs > 0.3f) {
                            if (abs > 2.5f) {
                                if (abs > 25.0f) {
                                    i = 0;
                                }
                            }
                            i = 2;
                        }
                    }
                    i = 1;
                }
            }
            i = 3;
        } else {
            if (f4 > 0.005f) {
                if (f4 <= 0.05f) {
                    if (abs > TimelineKeyframeEngine.ezDzCv6) {
                    }
                    i = 2;
                }
                i = 1;
            }
            i = 3;
        }
        if (i == 1) {
            f5 = 10.0f;
        } else if (i == 2) {
            f5 = 100.0f;
        } else if (i == 3) {
            f5 = 1000.0f;
        }
        return new uPO8W(UHRdfFZU, str2, f, f2, f3, f5, wecL2D87.SCALAR, str3, iSrlW8ZYG.ADIKda, i, false, null, false, null, u3kuG.ADIKda);
    }
}
