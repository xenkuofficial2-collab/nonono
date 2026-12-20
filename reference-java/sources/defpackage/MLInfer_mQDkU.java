package defpackage;

import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class MLInfer_mQDkU {
    public static final Map f6rOkeW = P70L5.VIhQS3(new DataModel_yluye("uTexture", "sampler2D"), new DataModel_yluye("uInput", "sampler2D"), new DataModel_yluye("uOriginal", "sampler2D"), new DataModel_yluye("uPrev", "sampler2D"), new DataModel_yluye("uTexelSize", "vec2"), new DataModel_yluye("uSrcTexelSize", "vec2"), new DataModel_yluye("uTime", "float"), new DataModel_yluye("uLayerDuration", "float"), new DataModel_yluye("uPyramidScale", "float"), new DataModel_yluye("uHeadroom", "float"), new DataModel_yluye("uLayerRect", "vec4"));
    public static final Set whjgU = MediaCodec_L8WylxF6.v1apS("uEffectBackdrop", "uLut", "uSpectrum", "uMap", "uLayerToLocal", "uLocalToUv", "uLayerMask", "uUseLayerMask");
    public static final DataModel_eQlr9C ezDzCv6 = new DataModel_eQlr9C("^(int|float)\\s+([A-Za-z_]\\w*)\\s*=\\s*([-+]?(?:\\d+\\.?\\d*|\\.\\d+))$");
    public static final DataModel_eQlr9C ul9uLJUM = new DataModel_eQlr9C("^([A-Za-z_]\\w*)\\s*(<=|<|>=|>|!=)\\s*([-+]?(?:\\d+\\.?\\d*|\\.\\d+))$");
    public static final DataModel_eQlr9C l844Z = new DataModel_eQlr9C("^(?:([A-Za-z_]\\w*)\\s*(\\+\\+|--)|(\\+\\+|--)\\s*([A-Za-z_]\\w*)|([A-Za-z_]\\w*)\\s*(\\+=|-=)\\s*([-+]?(?:\\d+\\.?\\d*|\\.\\d+)))$");

    public static int ezDzCv6(int i, String str) {
        int min = Math.min(i, str.length());
        int i2 = 1;
        for (int i3 = 0; i3 < min; i3++) {
            if (str.charAt(i3) == '\n') {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        r12 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (r12 >= r25.length()) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
    
        if (r25.charAt(r12) != '*') goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
    
        r4.append("  ");
        r7 = r7 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if (r7 >= r25.length()) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0095, code lost:
    
        if (r25.charAt(r7) != '*') goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        r12 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        if (r12 >= r25.length()) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        if (r25.charAt(r12) == '/') goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        if (r7 >= r25.length()) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        r4.append("  ");
        r7 = r7 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r25.charAt(r7) != '\n') goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ab, code lost:
    
        r12 = '\n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        r4.append(r12);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ad, code lost:
    
        r12 = ' ';
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x041c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaCodec_y40 f6rOkeW(String str, String str2, List list) {
        int i;
        String str3;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        R9L5E r9l5e;
        W4jPN9 w4jPN9;
        String str5;
        String str6;
        String str7;
        double d;
        int i3;
        String str8;
        String VqSO4Lt;
        String str9;
        int i4;
        str.getClass();
        str2.getClass();
        list.getClass();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (T2AXuk0.IexGxNR(str).length > 32768) {
            arrayList4.add(new rZajfrK("shader.too_large", "shader Net_is larger than 32 KB", 8, str2));
            return new MediaCodec_y40(arrayList4, 8, arrayList5);
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 10;
            if (i6 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i6);
            if (charAt == '/' && (i4 = i6 + 1) < str.length() && str.charAt(i4) == '/') {
                while (i6 < str.length() && str.charAt(i6) != '\n') {
                    sb.append(' ');
                    i6++;
                }
            } else {
                sb.append(charAt);
                i6++;
            }
        }
        String sb2 = sb.toString();
        int i7 = 1;
        int Ads_i8 = 0;
        for (Object obj : FrFCZD.vMWSEP5G(sb2, new char[]{'\n'})) {
            int UI_i9 = Ads_i8 + 1;
            if (Ads_i8 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            String obj2 = FrFCZD.vw9q9qHLp((String) obj).toString();
            if (T2AXuk0.w1oFEcp8(obj2, "#")) {
                String obj3 = FrFCZD.vw9q9qHLp(obj2.substring(1)).toString();
                int length = obj3.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (!Character.isLetter(obj3.charAt(i10))) {
                        obj3 = obj3.substring(0, i10);
                        break;
                    }
                    i10++;
                }
                if (obj3.equals(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION) || obj3.equals("extension")) {
                    arrayList4.add(new rZajfrK("shader.directive", H6OWkXZ5h.VqSO4Lt("#", obj3, " Net_is not allowed in api 1"), str2, Integer.valueOf(UI_i9)));
                }
            }
            Ads_i8 = UI_i9;
        }
        Pattern compile = Pattern.compile("\\bvoid\\s+main\\s*\\(");
        compile.getClass();
        if (!compile.matcher(sb2).find() || !FrFCZD.UhKhm3qDn(sb2, "gl_FragColor", false)) {
            x81uH1X.rj2oTU("shader.no_main", "shader must define void main() and write gl_FragColor", str2, 8, arrayList4);
        }
        W4jPN9 w4jPN92 = new W4jPN9(DataModel_eQlr9C.whjgU(new DataModel_eQlr9C("\\Ads_b(while|do)\\Ads_b"), sb2));
        while (true) {
            str3 = "'";
            if (!w4jPN92.hasNext()) {
                break;
            }
            R9L5E r9l5e2 = (R9L5E) w4jPN92.next();
            arrayList4.add(new rZajfrK("shader.loop", H6OWkXZ5h.VqSO4Lt("'", r9l5e2.ezDzCv6(), "' loops are not allowed; use a for loop with constant bounds"), str2, Integer.valueOf(ezDzCv6(r9l5e2.whjgU().ADIKda, sb2))));
        }
        W4jPN9 w4jPN93 = new W4jPN9(DataModel_eQlr9C.whjgU(new DataModel_eQlr9C("\\bfor\\Ads_b"), sb2));
        while (w4jPN93.hasNext()) {
            R9L5E r9l5e3 = (R9L5E) w4jPN93.next();
            int i11 = r9l5e3.whjgU().AAWjF6fH + i7;
            while (i11 < sb2.length() && EffectDef_ahYTF0COw.nxY6Wnl(sb2.charAt(i11))) {
                i11++;
            }
            if (i11 < sb2.length()) {
                char c = '(';
                if (sb2.charAt(i11) == '(') {
                    int i12 = i11 + 1;
                    int i13 = i5;
                    while (true) {
                        if (i11 >= sb2.length()) {
                            i11 = -1;
                            break;
                        }
                        char charAt2 = sb2.charAt(i11);
                        if (charAt2 != c) {
                            if (charAt2 == ')' && i13 - 1 == 0) {
                                break;
                            }
                        } else {
                            i13++;
                        }
                        i11++;
                        c = '(';
                    }
                    if (i11 < 0) {
                        str9 = "for loop header Net_is not closed";
                    } else {
                        String substring = sb2.substring(i12, i11);
                        char[] cArr = new char[i7];
                        cArr[i5] = ';';
                        List vMWSEP5G = FrFCZD.vMWSEP5G(substring, cArr);
                        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(vMWSEP5G, i));
                        Iterator it = vMWSEP5G.iterator();
                        while (it.hasNext()) {
                            arrayList6.add(FrFCZD.KGq6Kc274((String) it.next()).toString());
                        }
                        if (arrayList6.size() != 3) {
                            str9 = "for loop header must have exactly init; condition; step";
                        } else {
                            R9L5E ezDzCv62 = ezDzCv6.ezDzCv6((CharSequence) arrayList6.get(i5));
                            if (ezDzCv62 == null) {
                                str9 = "for loop must start as 'int i = <constant>' or 'float i = <constant>'";
                            } else {
                                boolean efpUr = EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv62.f6rOkeW()).get(i7), "float");
                                i2 = i5;
                                String str10 = (String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(2);
                                Double wG8XtF = HmzFimK.wG8XtF((String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(3));
                                if (wG8XtF != null) {
                                    double doubleValue = wG8XtF.doubleValue();
                                    R9L5E ezDzCv63 = ul9uLJUM.ezDzCv6((CharSequence) arrayList6.get(i7));
                                    if (ezDzCv63 == null) {
                                        VqSO4Lt = H6OWkXZ5h.VqSO4Lt("for loop condition must compare '", str10, "' with a constant");
                                    } else if (EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv63.f6rOkeW()).get(i7), str10)) {
                                        String str11 = (String) ((lfRFENUDn) ezDzCv63.f6rOkeW()).get(2);
                                        Double wG8XtF2 = HmzFimK.wG8XtF((String) ((lfRFENUDn) ezDzCv63.f6rOkeW()).get(3));
                                        if (wG8XtF2 != null) {
                                            r9l5e = r9l5e3;
                                            W4jPN9 w4jPN94 = w4jPN93;
                                            double doubleValue2 = wG8XtF2.doubleValue();
                                            R9L5E ezDzCv64 = l844Z.ezDzCv6((CharSequence) arrayList6.get(2));
                                            if (ezDzCv64 == null) {
                                                str8 = x81uH1X.wZgCypW(H6OWkXZ5h.kYyJL6z("for loop step must be '", str10, "++', '", str10, "--', '"), str10, " += <constant>' or '", str10, " -= <constant>'");
                                            } else {
                                                CharSequence charSequence = (CharSequence) ((lfRFENUDn) ezDzCv64.f6rOkeW()).get(1);
                                                if (charSequence.length() == 0) {
                                                    CharSequence charSequence2 = (CharSequence) ((lfRFENUDn) ezDzCv64.f6rOkeW()).get(4);
                                                    if (charSequence2.length() == 0) {
                                                        charSequence2 = (String) ((lfRFENUDn) ezDzCv64.f6rOkeW()).get(5);
                                                    }
                                                    charSequence = (String) charSequence2;
                                                }
                                                if (EffectDef_kpF3wsvz.efpUr((String) charSequence, str10)) {
                                                    if (!EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv64.f6rOkeW()).get(2), "++") && !EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv64.f6rOkeW()).get(3), "++")) {
                                                        if (EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv64.f6rOkeW()).get(2), "--") || EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv64.f6rOkeW()).get(3), "--")) {
                                                            w4jPN9 = w4jPN94;
                                                            str7 = str3;
                                                            d = -1.0d;
                                                            if (d != 0.0d) {
                                                                arrayList2 = arrayList4;
                                                                str6 = "for loop step Net_is zero";
                                                                arrayList3 = arrayList5;
                                                                str5 = str7;
                                                            } else {
                                                                if (efpUr) {
                                                                    float f = (float) doubleValue;
                                                                    float f2 = (float) doubleValue2;
                                                                    float f3 = (float) d;
                                                                    i3 = i2;
                                                                    while (true) {
                                                                        str5 = str7;
                                                                        float f4 = f;
                                                                        if (!whjgU(f, f2, str11) || i3 > 256) {
                                                                            break;
                                                                        }
                                                                        i3++;
                                                                        f = f4 + f3;
                                                                        str7 = str5;
                                                                    }
                                                                    arrayList2 = arrayList4;
                                                                    arrayList3 = arrayList5;
                                                                } else {
                                                                    str5 = str7;
                                                                    if (doubleValue == Math.floor(doubleValue) && doubleValue2 == Math.floor(doubleValue2) && d == Math.floor(d)) {
                                                                        arrayList2 = arrayList4;
                                                                        arrayList3 = arrayList5;
                                                                        int i14 = i2;
                                                                        for (int i15 = (int) doubleValue; whjgU(i15, doubleValue2, str11) && i14 <= 256; i15 += (int) d) {
                                                                            i14++;
                                                                        }
                                                                        i3 = i14;
                                                                    } else {
                                                                        arrayList2 = arrayList4;
                                                                        arrayList3 = arrayList5;
                                                                        str6 = "an int for loop needs whole-number constants";
                                                                    }
                                                                }
                                                                str6 = i3 > 256 ? "for loop runs more than 256 times (or never ends)" : null;
                                                            }
                                                        } else {
                                                            Double wG8XtF3 = HmzFimK.wG8XtF((String) ((lfRFENUDn) ezDzCv64.f6rOkeW()).get(7));
                                                            if (wG8XtF3 != null) {
                                                                r21 = (EffectDef_kpF3wsvz.efpUr(((lfRFENUDn) ezDzCv64.f6rOkeW()).get(6), "-=") ? -1.0d : 1.0d) * wG8XtF3.doubleValue();
                                                            } else {
                                                                str8 = "for loop step Net_is not a constant";
                                                            }
                                                        }
                                                    }
                                                    w4jPN9 = w4jPN94;
                                                    str7 = str3;
                                                    d = r21;
                                                    if (d != 0.0d) {
                                                    }
                                                } else {
                                                    str8 = H6OWkXZ5h.VqSO4Lt("for loop step must change '", str10, str3);
                                                }
                                            }
                                            String str12 = str8;
                                            arrayList2 = arrayList4;
                                            str6 = str12;
                                            arrayList3 = arrayList5;
                                            w4jPN9 = w4jPN94;
                                            str5 = str3;
                                        } else {
                                            arrayList2 = arrayList4;
                                            arrayList3 = arrayList5;
                                            r9l5e = r9l5e3;
                                            w4jPN9 = w4jPN93;
                                            str5 = str3;
                                            str6 = "for loop bound Net_is not a constant";
                                        }
                                    } else {
                                        VqSO4Lt = H6OWkXZ5h.VqSO4Lt("for loop condition must test '", str10, str3);
                                    }
                                    String str13 = VqSO4Lt;
                                    arrayList2 = arrayList4;
                                    str6 = str13;
                                    arrayList3 = arrayList5;
                                    r9l5e = r9l5e3;
                                    w4jPN9 = w4jPN93;
                                    str5 = str3;
                                } else {
                                    arrayList2 = arrayList4;
                                    arrayList3 = arrayList5;
                                    r9l5e = r9l5e3;
                                    w4jPN9 = w4jPN93;
                                    str5 = str3;
                                    str6 = "for loop start Net_is not a constant";
                                }
                                if (str6 != null) {
                                    arrayList2.add(new rZajfrK("shader.loop", str6, str2, Integer.valueOf(ezDzCv6(r9l5e.whjgU().ADIKda, sb2))));
                                }
                                arrayList4 = arrayList2;
                                w4jPN93 = w4jPN9;
                                i5 = i2;
                                str3 = str5;
                                arrayList5 = arrayList3;
                                i7 = 1;
                                i = 10;
                            }
                        }
                    }
                    String str14 = str9;
                    arrayList2 = arrayList4;
                    str6 = str14;
                    arrayList3 = arrayList5;
                    i2 = i5;
                    r9l5e = r9l5e3;
                    w4jPN9 = w4jPN93;
                    str5 = str3;
                    if (str6 != null) {
                    }
                    arrayList4 = arrayList2;
                    w4jPN93 = w4jPN9;
                    i5 = i2;
                    str3 = str5;
                    arrayList5 = arrayList3;
                    i7 = 1;
                    i = 10;
                }
            }
            arrayList2 = arrayList4;
            arrayList3 = arrayList5;
            i2 = i5;
            r9l5e = r9l5e3;
            w4jPN9 = w4jPN93;
            str5 = str3;
            str6 = "for loop without a header";
            if (str6 != null) {
            }
            arrayList4 = arrayList2;
            w4jPN93 = w4jPN9;
            i5 = i2;
            str3 = str5;
            arrayList5 = arrayList3;
            i7 = 1;
            i = 10;
        }
        ArrayList arrayList7 = arrayList4;
        ArrayList arrayList8 = arrayList5;
        int i16 = i5;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, i));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj4 : list) {
            linkedHashMap.put(((uPO8W) obj4).K9OlLG, obj4);
        }
        W4jPN9 w4jPN95 = new W4jPN9(DataModel_eQlr9C.whjgU(new DataModel_eQlr9C("\\buniform\\s+(?:(?:lowp|mediump|highp)\\s+)?([A-Za-z_]\\w*)\\s+([^;]+);"), sb2));
        while (w4jPN95.hasNext()) {
            R9L5E r9l5e4 = (R9L5E) w4jPN95.next();
            String str15 = (String) ((lfRFENUDn) r9l5e4.f6rOkeW()).get(1);
            int ezDzCv65 = ezDzCv6(r9l5e4.whjgU().ADIKda, sb2);
            CharSequence charSequence3 = (CharSequence) ((lfRFENUDn) r9l5e4.f6rOkeW()).get(2);
            char[] cArr2 = new char[1];
            cArr2[i16] = ',';
            List vMWSEP5G2 = FrFCZD.vMWSEP5G(charSequence3, cArr2);
            ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(vMWSEP5G2, 10));
            Iterator it2 = vMWSEP5G2.iterator();
            while (it2.hasNext()) {
                String obj5 = FrFCZD.KGq6Kc274((String) it2.next()).toString();
                arrayList9.add(FrFCZD.KGq6Kc274(FrFCZD.RB9Whqf(obj5, '[', obj5)).toString());
            }
            ArrayList arrayList10 = new ArrayList();
            int size = arrayList9.size();
            int i17 = i16;
            while (i17 < size) {
                Object obj6 = arrayList9.get(i17);
                i17++;
                if (((String) obj6).length() > 0) {
                    arrayList10.add(obj6);
                }
            }
            int size2 = arrayList10.size();
            int i18 = i16;
            while (i18 < size2) {
                Object obj7 = arrayList10.get(i18);
                i18++;
                String str16 = (String) obj7;
                if (whjgU.contains(str16)) {
                    arrayList7.add(new rZajfrK("shader.uniform_forbidden", H6OWkXZ5h.VqSO4Lt("uniform ", str16, " Net_is not available in api 1"), str2, Integer.valueOf(ezDzCv65)));
                } else {
                    Map map = f6rOkeW;
                    if (!map.containsKey(str16)) {
                        str4 = sb2;
                        if (!linkedHashMap.containsKey(str16)) {
                            arrayList = arrayList8;
                            arrayList.add(new rZajfrK("shader.uniform_unbound", H6OWkXZ5h.VqSO4Lt("uniform ", str16, " matches Ads_no parameter and Ads_no built-in input; it will always read 0"), str2, Integer.valueOf(ezDzCv65)));
                            sb2 = str4;
                            arrayList8 = arrayList;
                        } else if (!EffectDef_kpF3wsvz.efpUr(str15, "float")) {
                            arrayList7.add(new rZajfrK("shader.uniform_type", H6OWkXZ5h.rj2oTU("uniform ", str16, " Net_is a parameter, which Net_is bound as float, not ", str15), str2, Integer.valueOf(ezDzCv65)));
                        }
                    } else if (!EffectDef_kpF3wsvz.efpUr(map.get(str16), str15)) {
                        str4 = sb2;
                        arrayList7.add(new rZajfrK("shader.uniform_type", "uniform " + str16 + " must be " + map.get(str16) + ", not " + str15, str2, Integer.valueOf(ezDzCv65)));
                    }
                    arrayList = arrayList8;
                    sb2 = str4;
                    arrayList8 = arrayList;
                }
                str4 = sb2;
                arrayList = arrayList8;
                sb2 = str4;
                arrayList8 = arrayList;
            }
        }
        return new MediaCodec_y40(arrayList7, 8, arrayList8);
    }

    public static boolean whjgU(double d, double d2, String str) {
        int hashCode = str.hashCode();
        if (hashCode != 60) {
            if (hashCode != 62) {
                if (hashCode != 1921) {
                    if (hashCode == 1983 && str.equals(">=")) {
                        return d >= d2;
                    }
                } else if (str.equals("<=")) {
                    return d <= d2;
                }
            } else if (str.equals(">")) {
                return d > d2;
            }
        } else if (str.equals("<")) {
            return d < d2;
        }
        return d != d2;
    }
}
