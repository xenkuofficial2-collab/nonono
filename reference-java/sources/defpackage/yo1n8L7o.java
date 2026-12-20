package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes2.dex */
public final class yo1n8L7o implements WfVAZebBs {
    public final XmlPullParserFactory ADIKda;
    public static final Pattern AAWjF6fH = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern QVd7WzeM = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern ETXmI = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern yzolvGg = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern LyrUgTu = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern wZgCypW = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern K9OlLG = Pattern.compile("^(\\d+) (\\d+)$");
    public static final WbeF1EFg0 VqSO4Lt = new WbeF1EFg0(30.0f, 1, 1);

    public yo1n8L7o() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.ADIKda = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            MLInfer_w0AmcI.yzolvGg("Couldn't create XmlPullParserFactory instance", e);
            throw null;
        }
    }

    public static VOwvWeb ezDzCv6(VOwvWeb vOwvWeb) {
        return vOwvWeb == null ? new VOwvWeb() : vOwvWeb;
    }

    public static long l844Z(String str, WbeF1EFg0 wbeF1EFg0) {
        double d;
        double d2;
        Matcher matcher = AAWjF6fH.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            long parseLong = Long.parseLong(group) * 3600;
            String group2 = matcher.group(2);
            group2.getClass();
            long parseLong2 = Long.parseLong(group2) * 60;
            String group3 = matcher.group(3);
            group3.getClass();
            double d3 = parseLong + parseLong2;
            double parseLong3 = Long.parseLong(group3);
            String group4 = matcher.group(4);
            double parseDouble = group4 != null ? Double.parseDouble(group4) : 0.0d;
            double d4 = d3 + parseLong3;
            return (long) ((d4 + parseDouble + (matcher.group(5) != null ? Long.parseLong(r12) / wbeF1EFg0.f6rOkeW : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r12) / wbeF1EFg0.whjgU) / wbeF1EFg0.f6rOkeW : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = QVd7WzeM.matcher(str);
        if (!matcher2.matches()) {
            throw new cE6K7n("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String group5 = matcher2.group(1);
        group5.getClass();
        double parseDouble2 = Double.parseDouble(group5);
        String group6 = matcher2.group(2);
        group6.getClass();
        int hashCode = group6.hashCode();
        if (hashCode == 102) {
            if (group6.equals("f")) {
                d = wbeF1EFg0.f6rOkeW;
                parseDouble2 /= d;
            }
            return (long) (parseDouble2 * 1000000.0d);
        }
        if (hashCode != 104) {
            if (hashCode != 109) {
                if (hashCode != 3494) {
                    if (hashCode == 115) {
                        group6.equals("s");
                    } else if (hashCode == 116 && group6.equals("t")) {
                        d = wbeF1EFg0.ezDzCv6;
                        parseDouble2 /= d;
                    }
                } else if (group6.equals("ms")) {
                    d = 1000.0d;
                    parseDouble2 /= d;
                }
            } else if (group6.equals("m")) {
                d2 = 60.0d;
                parseDouble2 *= d2;
            }
        } else if (group6.equals("h")) {
            d2 = 3600.0d;
            parseDouble2 *= d2;
        }
        return (long) (parseDouble2 * 1000000.0d);
    }

    public static Layout.Alignment ul9uLJUM(String str) {
        String tGbU5au = EffectDef_p54LN8d.tGbU5au(str);
        switch (tGbU5au.hashCode()) {
            case -1364013995:
                if (tGbU5au.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!tGbU5au.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!tGbU5au.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!tGbU5au.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!tGbU5au.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0354, code lost:
    
        if (r3.equals("text") != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0368, code lost:
    
        r0 = ezDzCv6(r0);
        r0.yzolvGg = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x035d, code lost:
    
        if (r3.equals("base") != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x039a, code lost:
    
        r0 = ezDzCv6(r0);
        r0.yzolvGg = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0366, code lost:
    
        if (r3.equals("textContainer") != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0398, code lost:
    
        if (r3.equals("baseContainer") != false) goto L188;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0227 A[Catch: cE6K7n -> 0x028f, TryCatch #1 {cE6K7n -> 0x028f, blocks: (B:103:0x01b6, B:106:0x01d1, B:107:0x01e3, B:109:0x01e9, B:111:0x01f0, B:120:0x0208, B:121:0x0221, B:123:0x0227, B:125:0x022f, B:128:0x0230, B:129:0x024d, B:133:0x0213, B:138:0x021f, B:141:0x024e, B:143:0x024f, B:144:0x026c, B:146:0x01d8, B:148:0x026d, B:149:0x028e), top: B:102:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static VOwvWeb whjgU(XmlPullParser xmlPullParser, VOwvWeb vOwvWeb) {
        Matcher matcher;
        String group;
        OD7J7uG5 oD7J7uG5;
        int i;
        u51 ETXmI2;
        int i2;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean Ads_z = false;
        VOwvWeb vOwvWeb2 = vOwvWeb;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            int i4 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.ADIKda = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                        continue;
                    }
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.O6GpiiET = attributeValue;
                    } else {
                        continue;
                    }
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.f6rOkeW = attributeValue;
                    } else {
                        continue;
                    }
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.wZgCypW = ul9uLJUM(attributeValue);
                    } else {
                        continue;
                    }
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.rGxYDgGQl = attributeValue;
                    } else {
                        continue;
                    }
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        String tGbU5au = EffectDef_p54LN8d.tGbU5au(attributeValue);
                        switch (tGbU5au.hashCode()) {
                            case -1461280213:
                                if (tGbU5au.equals("nounderline")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    Ads_z = false;
                                    vOwvWeb2.HFMOOd6dn = 0;
                                    break;
                                }
                                break;
                            case -1026963764:
                                if (tGbU5au.equals("underline")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    vOwvWeb2.HFMOOd6dn = 1;
                                    break;
                                }
                                break;
                            case 913457136:
                                if (tGbU5au.equals("nolinethrough")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    Ads_z = false;
                                    vOwvWeb2.UgSSdblux = 0;
                                    break;
                                }
                                break;
                            case 1679736913:
                                if (tGbU5au.equals("linethrough")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    vOwvWeb2.UgSSdblux = 1;
                                    break;
                                }
                                break;
                        }
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.pCMOplmOO = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id") && "style".equals(xmlPullParser.getName())) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.ETXmI = attributeValue;
                        break;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        String tGbU5au2 = EffectDef_p54LN8d.tGbU5au(attributeValue);
                        switch (tGbU5au2.hashCode()) {
                            case -618561360:
                                break;
                            case -410956671:
                                if (tGbU5au2.equals("container")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    vOwvWeb2.yzolvGg = 1;
                                    break;
                                }
                                break;
                            case -250518009:
                                if (tGbU5au2.equals("delimiter")) {
                                    vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                    vOwvWeb2.yzolvGg = 4;
                                    break;
                                }
                                break;
                            case -136074796:
                                break;
                            case 3016401:
                                break;
                            case 3556653:
                                break;
                        }
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        try {
                            vOwvWeb2.whjgU = c60.f6rOkeW(attributeValue, false);
                            vOwvWeb2.ezDzCv6 = true;
                            break;
                        } catch (IllegalArgumentException unused) {
                            cJndfciT.nccOKIk2y(attributeValue, "Failed parsing color value: ");
                            break;
                        }
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        VOwvWeb ezDzCv6 = ezDzCv6(vOwvWeb2);
                        Matcher matcher2 = yzolvGg.matcher(attributeValue);
                        float f = Float.MAX_VALUE;
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(1);
                                if (group2 == null) {
                                    throw null;
                                    break;
                                } else {
                                    f = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group2)));
                                }
                            } catch (NumberFormatException e) {
                                EffectDef_ZbzY8.ABtCvv("Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                            }
                        } else {
                            cJndfciT.nccOKIk2y(attributeValue, "Invalid value for shear: ");
                        }
                        ezDzCv6.rj2oTU = f;
                        vOwvWeb2 = ezDzCv6;
                        break;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        String tGbU5au3 = EffectDef_p54LN8d.tGbU5au(attributeValue);
                        int hashCode = tGbU5au3.hashCode();
                        if (hashCode == 96673) {
                            if (tGbU5au3.equals("all")) {
                                vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                vOwvWeb2.VqSO4Lt = 1;
                                break;
                            }
                        } else if (hashCode == 3387192 && tGbU5au3.equals("none")) {
                            vOwvWeb2 = ezDzCv6(vOwvWeb2);
                            Ads_z = false;
                            vOwvWeb2.VqSO4Lt = 0;
                        }
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        try {
                            vOwvWeb2 = ezDzCv6(vOwvWeb2);
                            String str = to0.f6rOkeW;
                            String[] split = attributeValue.split("\\s+", -1);
                            int length = split.length;
                            Pattern pattern = ETXmI;
                            if (length == 1) {
                                matcher = pattern.matcher(attributeValue);
                            } else {
                                if (length != 2) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 41);
                                    sb.append("Invalid number Ads_of entries for fontSize: ");
                                    sb.append(length);
                                    sb.append(".");
                                    throw new cE6K7n(sb.toString());
                                }
                                matcher = pattern.matcher(split[1]);
                                EffectDef_ZbzY8.EdgpIq("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                            }
                            if (!matcher.matches()) {
                                StringBuilder sb2 = new StringBuilder(attributeValue.length() + 36);
                                sb2.append("Invalid expression for fontSize: '");
                                sb2.append(attributeValue);
                                sb2.append("'.");
                                throw new cE6K7n(sb2.toString());
                            }
                            String group3 = matcher.group(3);
                            if (group3 == null) {
                                throw null;
                            }
                            int hashCode2 = group3.hashCode();
                            if (hashCode2 != 37) {
                                if (hashCode2 != 3240) {
                                    if (hashCode2 == 3592 && group3.equals("px")) {
                                        vOwvWeb2.AAWjF6fH = 1;
                                        group = matcher.group(1);
                                        if (group == null) {
                                            throw null;
                                        }
                                        vOwvWeb2.QVd7WzeM = Float.parseFloat(group);
                                        break;
                                    }
                                    StringBuilder sb3 = new StringBuilder(group3.length() + 30);
                                    sb3.append("Invalid unit for fontSize: '");
                                    sb3.append(group3);
                                    sb3.append("'.");
                                    throw new cE6K7n(sb3.toString());
                                }
                                if (!group3.equals("em")) {
                                    StringBuilder sb32 = new StringBuilder(group3.length() + 30);
                                    sb32.append("Invalid unit for fontSize: '");
                                    sb32.append(group3);
                                    sb32.append("'.");
                                    throw new cE6K7n(sb32.toString());
                                }
                                vOwvWeb2.AAWjF6fH = 2;
                                group = matcher.group(1);
                                if (group == null) {
                                }
                            } else {
                                if (!group3.equals("%")) {
                                    StringBuilder sb322 = new StringBuilder(group3.length() + 30);
                                    sb322.append("Invalid unit for fontSize: '");
                                    sb322.append(group3);
                                    sb322.append("'.");
                                    throw new cE6K7n(sb322.toString());
                                }
                                vOwvWeb2.AAWjF6fH = 3;
                                group = matcher.group(1);
                                if (group == null) {
                                }
                            }
                        } catch (cE6K7n unused2) {
                            cJndfciT.nccOKIk2y(attributeValue, "Failed parsing fontSize value: ");
                            break;
                        }
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        Pattern pattern2 = OD7J7uG5.ul9uLJUM;
                        if (attributeValue != null) {
                            String tGbU5au4 = EffectDef_p54LN8d.tGbU5au(attributeValue.trim());
                            if (!tGbU5au4.isEmpty()) {
                                String[] split2 = TextUtils.split(tGbU5au4, OD7J7uG5.ul9uLJUM);
                                int length2 = split2.length;
                                n41 O6GpiiET = length2 != 0 ? length2 != 1 ? n41.O6GpiiET(length2, (Object[]) split2.clone()) : new o41(split2[Ads_z ? 1 : 0]) : s51.qLct9R1Ik;
                                String str2 = (String) MediaCodec_L8WylxF6.JDp16(EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.pCMOplmOO, O6GpiiET), "outside");
                                int hashCode3 = str2.hashCode();
                                if (hashCode3 != -1106037339) {
                                    if (hashCode3 == 92734940 && str2.equals("after")) {
                                        i = 2;
                                        ETXmI2 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.l844Z, O6GpiiET);
                                        if (ETXmI2.isEmpty()) {
                                            String str3 = (String) new q41(ETXmI2, ETXmI2.ADIKda, ETXmI2.AAWjF6fH).next();
                                            if (str3.hashCode() == 3387192 && str3.equals("none")) {
                                                i2 = 0;
                                                i4 = 0;
                                                oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                                vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                                break;
                                            }
                                            i2 = 0;
                                            oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                            vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                        } else {
                                            u51 ETXmI3 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.HFMOOd6dn, O6GpiiET);
                                            u51 ETXmI4 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.UgSSdblux, O6GpiiET);
                                            if (!ETXmI3.isEmpty() || !ETXmI4.isEmpty()) {
                                                String str4 = (String) MediaCodec_L8WylxF6.JDp16(ETXmI3, "filled");
                                                i2 = (str4.hashCode() == 3417674 && str4.equals("open")) ? 2 : 1;
                                                String str5 = (String) MediaCodec_L8WylxF6.JDp16(ETXmI4, "circle");
                                                int hashCode4 = str5.hashCode();
                                                if (hashCode4 != -905816648) {
                                                    if (hashCode4 == 99657 && str5.equals("dot")) {
                                                        i4 = 2;
                                                        oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                                        vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                                    }
                                                    i4 = 1;
                                                    oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                                    vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                                } else {
                                                    if (str5.equals("sesame")) {
                                                        i4 = 3;
                                                        oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                                        vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                                    }
                                                    i4 = 1;
                                                    oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                                    vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                                }
                                            }
                                            i2 = 0;
                                            oD7J7uG5 = new OD7J7uG5(i4, i2, i);
                                            vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                                        }
                                    }
                                    i = 1;
                                    ETXmI2 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.l844Z, O6GpiiET);
                                    if (ETXmI2.isEmpty()) {
                                    }
                                } else {
                                    if (str2.equals("outside")) {
                                        i = -2;
                                        ETXmI2 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.l844Z, O6GpiiET);
                                        if (ETXmI2.isEmpty()) {
                                        }
                                    }
                                    i = 1;
                                    ETXmI2 = EffectDef_b7ZaW2Sr.ETXmI(OD7J7uG5.l844Z, O6GpiiET);
                                    if (ETXmI2.isEmpty()) {
                                    }
                                }
                            }
                        }
                        oD7J7uG5 = null;
                        vOwvWeb2.qLct9R1Ik = oD7J7uG5;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        String tGbU5au5 = EffectDef_p54LN8d.tGbU5au(attributeValue);
                        int hashCode5 = tGbU5au5.hashCode();
                        if (hashCode5 != -1392885889) {
                            if (hashCode5 == 92734940 && tGbU5au5.equals("after")) {
                                vOwvWeb2 = ezDzCv6(vOwvWeb2);
                                vOwvWeb2.LyrUgTu = 2;
                            }
                        } else if (tGbU5au5.equals("before")) {
                            vOwvWeb2 = ezDzCv6(vOwvWeb2);
                            vOwvWeb2.LyrUgTu = 1;
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        try {
                            vOwvWeb2.ul9uLJUM = c60.f6rOkeW(attributeValue, Ads_z);
                            vOwvWeb2.l844Z = true;
                        } catch (IllegalArgumentException unused3) {
                            cJndfciT.nccOKIk2y(attributeValue, "Failed parsing background value: ");
                        }
                    } else {
                        continue;
                    }
                case 1587328867:
                    if (attributeName.equals("displayAlign")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.v1apS = attributeValue;
                    } else {
                        continue;
                    }
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        vOwvWeb2 = ezDzCv6(vOwvWeb2);
                        vOwvWeb2.K9OlLG = ul9uLJUM(attributeValue);
                    } else {
                        continue;
                    }
                default:
            }
            Ads_z = false;
        }
        return vOwvWeb2;
    }

    @Override // defpackage.WfVAZebBs
    public final void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        EffectDef_naDfNLY.jFnKp(f6rOkeW(bArr, i, i2), dvnaz1rfe);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:254|255|256|257|(4:259|260|261|74)|330|331|(3:333|(4:335|(1:337)(1:365)|338|(1:340)(1:341))|366)(1:367)|342|(3:344|(1:346)(2:(2:360|(1:362))|363)|347)(1:364)|348|349|350|351|(3:353|(1:355)|356)) */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x051c, code lost:
    
        if (r2.equals("tblr") != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0527, code lost:
    
        r41 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0525, code lost:
    
        if (r2.equals("tb") != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x075f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:261:0x05e6. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f6 A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, TRY_LEAVE, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04a9 A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, TRY_LEAVE, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04f4 A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, TRY_LEAVE, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0190 A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ef A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, TRY_ENTER, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0294 A[Catch: IOException -> 0x07fe, XmlPullParserException -> 0x0807, LOOP:1: B:78:0x0294->B:95:0x059c, LOOP_START, PHI: r1 r2 r3 UI_r6 r7 r9 r10 r13 r15 r48
      0x0294: PHI (r1v32 java.lang.String) = (r1v10 java.lang.String), (r1v67 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r2v24 WbeF1EFg0) = (r2v11 WbeF1EFg0), (r2v68 WbeF1EFg0) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r3v37 java.lang.String) = (r3v1 java.lang.String), (r3v64 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r6v4 java.util.HashMap) = (r6v1 java.util.HashMap), (r6v30 java.util.HashMap) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r7v13 java.util.HashMap) = (r7v1 java.util.HashMap), (r7v26 java.util.HashMap) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r9v15 java.lang.String) = (r9v5 java.lang.String), (r9v24 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v17 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r13v13 java.lang.String) = (r13v10 java.lang.String), (r13v15 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r15v22 java.lang.String) = (r15v5 java.lang.String), (r15v24 java.lang.String) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r48v17 int) = (r48v1 int), (r48v18 int) binds: [B:77:0x0292, B:95:0x059c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #18 {IOException -> 0x07fe, XmlPullParserException -> 0x0807, blocks: (B:3:0x0008, B:6:0x005a, B:8:0x0069, B:11:0x0075, B:14:0x0083, B:16:0x008b, B:18:0x0095, B:20:0x009d, B:23:0x00b3, B:24:0x00ce, B:26:0x00d8, B:27:0x00dc, B:29:0x00e8, B:30:0x00ec, B:34:0x0183, B:39:0x01db, B:42:0x01ef, B:44:0x01f5, B:46:0x01ff, B:48:0x0207, B:50:0x020f, B:52:0x0217, B:54:0x021f, B:56:0x0225, B:58:0x022d, B:60:0x0235, B:62:0x023b, B:64:0x0241, B:66:0x0247, B:68:0x024f, B:71:0x0258, B:74:0x07e3, B:75:0x028c, B:78:0x0294, B:80:0x029d, B:82:0x02ae, B:84:0x02ba, B:85:0x02c6, B:87:0x02cc, B:89:0x02e0, B:91:0x02e6, B:93:0x058c, B:100:0x02bf, B:102:0x02f5, B:105:0x0301, B:109:0x0539, B:112:0x0322, B:114:0x032a, B:116:0x0332, B:118:0x033a, B:123:0x034e, B:127:0x0361, B:129:0x0367, B:131:0x0374, B:133:0x03dc, B:135:0x03e2, B:137:0x03e8, B:139:0x03f0, B:141:0x03f6, B:145:0x0405, B:147:0x040b, B:149:0x0418, B:150:0x048d, B:152:0x0495, B:154:0x049b, B:156:0x04a3, B:158:0x04a9, B:167:0x04ea, B:169:0x04f4, B:179:0x052c, B:191:0x0423, B:194:0x0424, B:195:0x0425, B:197:0x0432, B:200:0x043a, B:203:0x0448, B:205:0x044e, B:207:0x0459, B:209:0x046d, B:211:0x046e, B:212:0x046f, B:213:0x047c, B:216:0x037d, B:218:0x037e, B:219:0x037f, B:220:0x038c, B:223:0x0396, B:226:0x039f, B:228:0x03a5, B:230:0x03b0, B:232:0x03c0, B:234:0x03c1, B:235:0x03c2, B:236:0x03ca, B:240:0x054c, B:242:0x055c, B:244:0x0567, B:246:0x056d, B:247:0x0579, B:256:0x05b3, B:260:0x05d5, B:265:0x06d5, B:274:0x05f6, B:277:0x05ff, B:270:0x0760, B:290:0x0628, B:294:0x0633, B:295:0x0646, B:302:0x063a, B:310:0x067b, B:318:0x069d, B:321:0x06b6, B:324:0x06cd, B:333:0x06f9, B:337:0x0705, B:340:0x070c, B:346:0x071e, B:348:0x0731, B:351:0x073f, B:353:0x0744, B:355:0x0748, B:356:0x074f, B:360:0x0725, B:371:0x0190, B:373:0x019a, B:376:0x01a3, B:378:0x01a9, B:380:0x01b4, B:382:0x01bf, B:384:0x01c0, B:385:0x01c1, B:386:0x0108, B:388:0x0114, B:391:0x0120, B:394:0x0126, B:396:0x0133, B:405:0x0154, B:409:0x0158, B:410:0x016b, B:413:0x017b, B:418:0x0175, B:421:0x017a, B:432:0x0782, B:434:0x078e, B:435:0x0795, B:441:0x079c, B:444:0x07a0, B:446:0x07aa, B:448:0x07b4, B:449:0x07bc, B:452:0x07b9, B:456:0x07d5, B:461:0x07dd, B:467:0x07fd), top: B:2:0x0008, inners: #0, #1, #3, #5, #14 }] */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r47v1, types: [VOwvWeb, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Graphics_VfGLH9F f6rOkeW(byte[] bArr, int i, int i2) {
        String str;
        String str2;
        String str3;
        HashMap hashMap;
        ArrayDeque arrayDeque;
        WbeF1EFg0 wbeF1EFg0;
        Graphics_VfGLH9F vfGLH9F;
        int i3;
        ArrayDeque arrayDeque2;
        Graphics_VfGLH9F vfGLH9F2;
        int i4;
        tmR69jjw0 tmr69jjw0;
        WbeF1EFg0 wbeF1EFg02;
        WbeF1EFg0 wbeF1EFg03;
        WbeF1EFg0 wbeF1EFg04;
        WbeF1EFg0 wbeF1EFg05;
        int attributeCount;
        VOwvWeb whjgU;
        String str4;
        int i5;
        long j;
        long j2;
        long j3;
        String[] strArr;
        String str5;
        of5B0ly3q of5b0ly3q;
        of5B0ly3q of5b0ly3q2;
        long j4;
        long j5;
        int i6;
        Object obj;
        String str6;
        boolean Ads_z;
        String[] split;
        WbeF1EFg0 wbeF1EFg06;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String LjzdkTaiR;
        String str12;
        String str13;
        String str14;
        WbeF1EFg0 wbeF1EFg07;
        HashMap hashMap2;
        String str15;
        float f;
        float f2;
        DIQrVA dIQrVA;
        WbeF1EFg0 wbeF1EFg08;
        String LjzdkTaiR2;
        float f3;
        float f4;
        String LjzdkTaiR3;
        float f5;
        ?? r1;
        int i7;
        String LjzdkTaiR4;
        int Ads_i8;
        String LjzdkTaiR5;
        VOwvWeb vOwvWeb;
        String LjzdkTaiR6;
        VOwvWeb vOwvWeb2;
        float f6;
        VOwvWeb vOwvWeb3;
        String str16;
        String[] split2;
        float UI_f7;
        ?? r16;
        boolean z2;
        int UI_i9;
        WbeF1EFg0 wbeF1EFg09;
        ?? r17;
        String LjzdkTaiR7;
        String group;
        WbeF1EFg0 wbeF1EFg010;
        String str17 = "";
        String str18 = "http://www.w3.org/ns/ttml#parameter";
        String str19 = "Ignoring unsupported tag: ";
        try {
            XmlPullParser newPullParser = this.ADIKda.newPullParser();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            HashMap hashMap5 = new HashMap();
            hashMap4.put("", new DIQrVA("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            Object obj2 = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque3 = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            WbeF1EFg0 wbeF1EFg011 = VqSO4Lt;
            Graphics_VfGLH9F vfGLH9F3 = null;
            tmR69jjw0 tmr69jjw02 = null;
            WbeF1EFg0 wbeF1EFg012 = wbeF1EFg011;
            int i10 = 0;
            ?? r172 = 15;
            while (eventType != 1) {
                ?? r47 = obj2;
                of5B0ly3q of5b0ly3q3 = (of5B0ly3q) arrayDeque3.peek();
                int i11 = 0;
                if (i10 == 0) {
                    String name = newPullParser.getName();
                    str = str17;
                    if (eventType == 2) {
                        boolean equals = "tt".equals(name);
                        Pattern pattern = wZgCypW;
                        if (equals) {
                            String attributeValue = newPullParser.getAttributeValue(str18, "frameRate");
                            int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            vfGLH9F2 = vfGLH9F3;
                            String attributeValue2 = newPullParser.getAttributeValue(str18, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                i4 = i10;
                                String str20 = to0.f6rOkeW;
                                arrayDeque2 = arrayDeque3;
                                PoseTrack_ATPsxy9L.HyZdy("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(" ", -1).length == 2);
                                UI_f7 = Integer.parseInt(r13[0]) / Integer.parseInt(r13[1]);
                            } else {
                                arrayDeque2 = arrayDeque3;
                                i4 = i10;
                                UI_f7 = 1.0f;
                            }
                            int i12 = wbeF1EFg011.whjgU;
                            String attributeValue3 = newPullParser.getAttributeValue(str18, "subFrameRate");
                            if (attributeValue3 != null) {
                                i12 = Integer.parseInt(attributeValue3);
                            }
                            int i13 = wbeF1EFg011.ezDzCv6;
                            float f8 = UI_f7;
                            String attributeValue4 = newPullParser.getAttributeValue(str18, "tickRate");
                            if (attributeValue4 != null) {
                                i13 = Integer.parseInt(attributeValue4);
                            }
                            WbeF1EFg0 wbeF1EFg013 = new WbeF1EFg0(parseInt * f8, i12, i13);
                            String attributeValue5 = newPullParser.getAttributeValue(str18, "cellResolution");
                            if (attributeValue5 != null) {
                                Matcher matcher = K9OlLG.matcher(attributeValue5);
                                if (matcher.matches()) {
                                    str2 = str18;
                                    try {
                                        r16 = matcher.group(1);
                                        try {
                                        } catch (NumberFormatException unused) {
                                            EffectDef_ZbzY8.EdgpIq("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                            wbeF1EFg010 = r16;
                                            r17 = 15;
                                            wbeF1EFg09 = wbeF1EFg010;
                                            LjzdkTaiR7 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                                            if (LjzdkTaiR7 != null) {
                                            }
                                            tmr69jjw0 = r47;
                                            wbeF1EFg012 = wbeF1EFg09;
                                            wbeF1EFg02 = r17;
                                            WbeF1EFg0 wbeF1EFg014 = wbeF1EFg02;
                                            String str21 = "image";
                                            String str22 = "metadata";
                                            String str23 = "region";
                                            String str24 = "head";
                                            if (name.equals("tt")) {
                                            }
                                            wbeF1EFg03 = wbeF1EFg012;
                                            String str25 = "\\s+";
                                            if ("head".equals(name)) {
                                            }
                                            wbeF1EFg012 = wbeF1EFg04;
                                            tmr69jjw02 = tmr69jjw0;
                                            vfGLH9F3 = vfGLH9F2;
                                            i10 = i4;
                                            r172 = wbeF1EFg05;
                                            newPullParser.next();
                                            eventType = newPullParser.getEventType();
                                            arrayDeque3 = arrayDeque;
                                            hashMap5 = hashMap;
                                            str17 = str;
                                            str18 = str2;
                                            wbeF1EFg011 = wbeF1EFg0;
                                            str19 = str3;
                                            obj2 = null;
                                            r172 = r172;
                                        }
                                    } catch (NumberFormatException unused2) {
                                        r16 = wbeF1EFg013;
                                    }
                                    if (r16 == 0) {
                                        throw r47;
                                    }
                                    int parseInt2 = Integer.parseInt(r16);
                                    String group2 = matcher.group(2);
                                    if (group2 == null) {
                                        throw r47;
                                    }
                                    int parseInt3 = Integer.parseInt(group2);
                                    if (parseInt2 == 0) {
                                        z2 = false;
                                        UI_i9 = parseInt3;
                                    } else if (parseInt3 != 0) {
                                        UI_i9 = parseInt3;
                                        z2 = true;
                                    } else {
                                        UI_i9 = 0;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        wbeF1EFg09 = wbeF1EFg013;
                                        wbeF1EFg0 = wbeF1EFg011;
                                        r17 = UI_i9;
                                        LjzdkTaiR7 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                                        if (LjzdkTaiR7 != null) {
                                            Matcher matcher2 = pattern.matcher(LjzdkTaiR7);
                                            if (matcher2.matches()) {
                                                try {
                                                    group = matcher2.group(1);
                                                } catch (NumberFormatException unused3) {
                                                    EffectDef_ZbzY8.EdgpIq("Ignoring malformed tts extent: ".concat(LjzdkTaiR7));
                                                }
                                                if (group == null) {
                                                    throw r47;
                                                }
                                                int parseInt4 = Integer.parseInt(group);
                                                String group3 = matcher2.group(2);
                                                if (group3 == null) {
                                                    throw r47;
                                                }
                                                tmr69jjw0 = new tmR69jjw0(parseInt4, Integer.parseInt(group3), 4);
                                                wbeF1EFg012 = wbeF1EFg09;
                                                wbeF1EFg02 = r17;
                                            } else {
                                                EffectDef_ZbzY8.EdgpIq("Ignoring non-pixel tts extent: ".concat(LjzdkTaiR7));
                                            }
                                        }
                                        tmr69jjw0 = r47;
                                        wbeF1EFg012 = wbeF1EFg09;
                                        wbeF1EFg02 = r17;
                                    } else {
                                        r16 = wbeF1EFg013;
                                        try {
                                            throw new IllegalArgumentException(PoseTrack_uoUWWh.LjzdkTaiR("Invalid cell resolution %s %s", Integer.valueOf(parseInt2), Integer.valueOf(UI_i9)));
                                        } catch (NumberFormatException unused4) {
                                            wbeF1EFg0 = wbeF1EFg011;
                                            EffectDef_ZbzY8.EdgpIq("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                            wbeF1EFg010 = r16;
                                            r17 = 15;
                                            wbeF1EFg09 = wbeF1EFg010;
                                            LjzdkTaiR7 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                                            if (LjzdkTaiR7 != null) {
                                            }
                                            tmr69jjw0 = r47;
                                            wbeF1EFg012 = wbeF1EFg09;
                                            wbeF1EFg02 = r17;
                                            WbeF1EFg0 wbeF1EFg0142 = wbeF1EFg02;
                                            String str212 = "image";
                                            String str222 = "metadata";
                                            String str232 = "region";
                                            String str242 = "head";
                                            if (name.equals("tt")) {
                                            }
                                            wbeF1EFg03 = wbeF1EFg012;
                                            String str252 = "\\s+";
                                            if ("head".equals(name)) {
                                            }
                                            wbeF1EFg012 = wbeF1EFg04;
                                            tmr69jjw02 = tmr69jjw0;
                                            vfGLH9F3 = vfGLH9F2;
                                            i10 = i4;
                                            r172 = wbeF1EFg05;
                                            newPullParser.next();
                                            eventType = newPullParser.getEventType();
                                            arrayDeque3 = arrayDeque;
                                            hashMap5 = hashMap;
                                            str17 = str;
                                            str18 = str2;
                                            wbeF1EFg011 = wbeF1EFg0;
                                            str19 = str3;
                                            obj2 = null;
                                            r172 = r172;
                                        }
                                    }
                                } else {
                                    EffectDef_ZbzY8.EdgpIq("Ignoring malformed cell resolution: ".concat(attributeValue5));
                                }
                            }
                            str2 = str18;
                            wbeF1EFg010 = wbeF1EFg013;
                            wbeF1EFg0 = wbeF1EFg011;
                            r17 = 15;
                            wbeF1EFg09 = wbeF1EFg010;
                            LjzdkTaiR7 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                            if (LjzdkTaiR7 != null) {
                            }
                            tmr69jjw0 = r47;
                            wbeF1EFg012 = wbeF1EFg09;
                            wbeF1EFg02 = r17;
                        } else {
                            str2 = str18;
                            arrayDeque2 = arrayDeque3;
                            wbeF1EFg0 = wbeF1EFg011;
                            vfGLH9F2 = vfGLH9F3;
                            i4 = i10;
                            tmr69jjw0 = tmr69jjw02;
                            wbeF1EFg02 = r172;
                        }
                        WbeF1EFg0 wbeF1EFg01422 = wbeF1EFg02;
                        String str2122 = "image";
                        String str2222 = "metadata";
                        String str2322 = "region";
                        String str2422 = "head";
                        if (!name.equals("tt") || name.equals("head")) {
                            wbeF1EFg03 = wbeF1EFg012;
                        } else {
                            wbeF1EFg03 = wbeF1EFg012;
                            if (!name.equals("body") && !name.equals("div") && !name.equals("p") && !name.equals("span") && !name.equals("br") && !name.equals("style") && !name.equals("styling") && !name.equals("layout") && !name.equals("region") && !name.equals("metadata") && !name.equals("image") && !name.equals("data") && !name.equals("information")) {
                                String name2 = newPullParser.getName();
                                StringBuilder sb = new StringBuilder(String.valueOf(name2).length() + 26);
                                sb.append(str19);
                                sb.append(name2);
                                EffectDef_ZbzY8.UhKhm3qDn(sb.toString());
                                r172 = wbeF1EFg01422;
                                str3 = str19;
                                hashMap = hashMap5;
                                wbeF1EFg012 = wbeF1EFg03;
                                vfGLH9F3 = vfGLH9F2;
                                arrayDeque = arrayDeque2;
                                tmr69jjw02 = tmr69jjw0;
                                i10 = 1;
                                newPullParser.next();
                                eventType = newPullParser.getEventType();
                                arrayDeque3 = arrayDeque;
                                hashMap5 = hashMap;
                                str17 = str;
                                str18 = str2;
                                wbeF1EFg011 = wbeF1EFg0;
                                str19 = str3;
                                obj2 = null;
                                r172 = r172;
                            }
                        }
                        String str2522 = "\\s+";
                        if ("head".equals(name)) {
                            while (true) {
                                newPullParser.next();
                                if (EffectDef_GrA1D9F.v1apS(newPullParser, "style")) {
                                    String LjzdkTaiR8 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "style");
                                    str3 = str19;
                                    VOwvWeb whjgU2 = whjgU(newPullParser, new VOwvWeb());
                                    if (LjzdkTaiR8 != null) {
                                        String trim = LjzdkTaiR8.trim();
                                        str16 = str2422;
                                        if (trim.isEmpty()) {
                                            split2 = new String[i11];
                                        } else {
                                            String str26 = to0.f6rOkeW;
                                            split2 = trim.split(str2522, -1);
                                        }
                                        String[] strArr2 = split2;
                                        int i14 = 0;
                                        for (int length = split2.length; i14 < length; length = length) {
                                            whjgU2.ul9uLJUM((VOwvWeb) hashMap3.get(strArr2[i14]));
                                            i14++;
                                        }
                                    } else {
                                        str16 = str2422;
                                    }
                                    String l844Z = whjgU2.l844Z();
                                    if (l844Z != null) {
                                        hashMap3.put(l844Z, whjgU2);
                                    }
                                    str11 = str16;
                                    wbeF1EFg06 = wbeF1EFg01422;
                                    hashMap = hashMap5;
                                    str10 = str2122;
                                    str7 = str2222;
                                    str8 = str2322;
                                    str9 = str2522;
                                } else {
                                    String str27 = str2422;
                                    str3 = str19;
                                    if (EffectDef_GrA1D9F.v1apS(newPullParser, str2322)) {
                                        str8 = str2322;
                                        str9 = str2522;
                                        HashMap hashMap6 = hashMap5;
                                        String LjzdkTaiR9 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "id");
                                        if (LjzdkTaiR9 == null) {
                                            wbeF1EFg08 = wbeF1EFg01422;
                                            hashMap2 = hashMap4;
                                            str14 = str2122;
                                            str15 = str2222;
                                            dIQrVA = r47;
                                        } else {
                                            String LjzdkTaiR10 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "origin");
                                            if (LjzdkTaiR10 == null) {
                                                str12 = LjzdkTaiR10;
                                                String LjzdkTaiR11 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "style");
                                                if (LjzdkTaiR11 != null && (vOwvWeb3 = (VOwvWeb) hashMap3.get(LjzdkTaiR11)) != null) {
                                                    str13 = vOwvWeb3.f6rOkeW();
                                                    str14 = str2122;
                                                    Pattern pattern2 = LyrUgTu;
                                                    if (str13 == null) {
                                                        str15 = str2222;
                                                        Matcher matcher3 = pattern2.matcher(str13);
                                                        hashMap2 = hashMap4;
                                                        Matcher matcher4 = pattern.matcher(str13);
                                                        if (matcher3.matches()) {
                                                            wbeF1EFg07 = wbeF1EFg01422;
                                                            try {
                                                                String group4 = matcher3.group(1);
                                                                if (group4 == null) {
                                                                    throw r47;
                                                                }
                                                                f6 = Float.parseFloat(group4) / 100.0f;
                                                                String group5 = matcher3.group(2);
                                                                if (group5 == null) {
                                                                    throw r47;
                                                                }
                                                                f = Float.parseFloat(group5) / 100.0f;
                                                                f2 = f6;
                                                            } catch (NumberFormatException unused5) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with malformed origin: ".concat(str13));
                                                            }
                                                        } else {
                                                            wbeF1EFg07 = wbeF1EFg01422;
                                                            if (!matcher4.matches()) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with unsupported origin: ".concat(str13));
                                                            } else if (tmr69jjw0 == null) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with missing tts:extent: ".concat(str13));
                                                            } else {
                                                                try {
                                                                    String group6 = matcher4.group(1);
                                                                    if (group6 == null) {
                                                                        throw r47;
                                                                    }
                                                                    int parseInt5 = Integer.parseInt(group6);
                                                                    String group7 = matcher4.group(2);
                                                                    if (group7 == null) {
                                                                        throw r47;
                                                                    }
                                                                    f6 = parseInt5 / tmr69jjw0.whjgU;
                                                                    f = Integer.parseInt(group7) / tmr69jjw0.ezDzCv6;
                                                                    f2 = f6;
                                                                } catch (NumberFormatException unused6) {
                                                                    EffectDef_ZbzY8.EdgpIq("Ignoring region with malformed origin: ".concat(str13));
                                                                }
                                                            }
                                                            dIQrVA = r47;
                                                            wbeF1EFg08 = wbeF1EFg07;
                                                        }
                                                    } else {
                                                        wbeF1EFg07 = wbeF1EFg01422;
                                                        hashMap2 = hashMap4;
                                                        str15 = str2222;
                                                        f = 0.0f;
                                                        f2 = 0.0f;
                                                    }
                                                    LjzdkTaiR2 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                                                    if (LjzdkTaiR2 == null && (LjzdkTaiR6 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "style")) != null && (vOwvWeb2 = (VOwvWeb) hashMap3.get(LjzdkTaiR6)) != null) {
                                                        LjzdkTaiR2 = vOwvWeb2.whjgU();
                                                    }
                                                    if (LjzdkTaiR2 == null) {
                                                        Matcher matcher5 = pattern2.matcher(LjzdkTaiR2);
                                                        Matcher matcher6 = pattern.matcher(LjzdkTaiR2);
                                                        if (matcher5.matches()) {
                                                            try {
                                                                String group8 = matcher5.group(1);
                                                                if (group8 == null) {
                                                                    throw r47;
                                                                }
                                                                float parseFloat = Float.parseFloat(group8) / 100.0f;
                                                                String group9 = matcher5.group(2);
                                                                if (group9 == null) {
                                                                    throw r47;
                                                                }
                                                                f3 = parseFloat;
                                                                f4 = Float.parseFloat(group9) / 100.0f;
                                                            } catch (NumberFormatException unused7) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with malformed extent: ".concat(String.valueOf(str13)));
                                                            }
                                                        } else {
                                                            if (!matcher6.matches()) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with unsupported extent: ".concat(String.valueOf(str13)));
                                                            } else if (tmr69jjw0 == null) {
                                                                EffectDef_ZbzY8.EdgpIq("Ignoring region with missing tts:extent: ".concat(String.valueOf(str13)));
                                                            } else {
                                                                try {
                                                                    String group10 = matcher6.group(1);
                                                                    if (group10 == null) {
                                                                        throw r47;
                                                                    }
                                                                    int parseInt6 = Integer.parseInt(group10);
                                                                    String group11 = matcher6.group(2);
                                                                    if (group11 == null) {
                                                                        throw r47;
                                                                    }
                                                                    f4 = Integer.parseInt(group11) / tmr69jjw0.ezDzCv6;
                                                                    f3 = parseInt6 / tmr69jjw0.whjgU;
                                                                } catch (NumberFormatException unused8) {
                                                                    EffectDef_ZbzY8.EdgpIq("Ignoring region with malformed extent: ".concat(String.valueOf(str13)));
                                                                }
                                                            }
                                                            dIQrVA = r47;
                                                            wbeF1EFg08 = wbeF1EFg07;
                                                        }
                                                    } else {
                                                        f3 = 1.0f;
                                                        f4 = 1.0f;
                                                    }
                                                    LjzdkTaiR3 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "displayAlign");
                                                    if (LjzdkTaiR3 == null && (LjzdkTaiR5 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "style")) != null && (vOwvWeb = (VOwvWeb) hashMap3.get(LjzdkTaiR5)) != null) {
                                                        LjzdkTaiR3 = vOwvWeb.ezDzCv6();
                                                    }
                                                    if (LjzdkTaiR3 != null) {
                                                        String tGbU5au = EffectDef_p54LN8d.tGbU5au(LjzdkTaiR3);
                                                        int hashCode = tGbU5au.hashCode();
                                                        if (hashCode != -1364013995) {
                                                            if (hashCode == 92734940 && tGbU5au.equals("after")) {
                                                                f5 = f + f4;
                                                                r1 = wbeF1EFg07;
                                                                i7 = 2;
                                                                float Ads_f9 = 1.0f / (r1 == true ? 1.0f : 0.0f);
                                                                LjzdkTaiR4 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "writingMode");
                                                                if (LjzdkTaiR4 != null) {
                                                                    String tGbU5au2 = EffectDef_p54LN8d.tGbU5au(LjzdkTaiR4);
                                                                    int hashCode2 = tGbU5au2.hashCode();
                                                                    if (hashCode2 != 3694) {
                                                                        if (hashCode2 != 3553396) {
                                                                            if (hashCode2 == 3553576 && tGbU5au2.equals("tbrl")) {
                                                                                Ads_i8 = 1;
                                                                            }
                                                                        }
                                                                    }
                                                                    dIQrVA = new DIQrVA(LjzdkTaiR9, f2, f5, 0, i7, f3, f4, 1, Ads_f9, Ads_i8);
                                                                    wbeF1EFg08 = r1;
                                                                }
                                                                Ads_i8 = Integer.MIN_VALUE;
                                                                dIQrVA = new DIQrVA(LjzdkTaiR9, f2, f5, 0, i7, f3, f4, 1, Ads_f9, Ads_i8);
                                                                wbeF1EFg08 = r1;
                                                            }
                                                        } else if (tGbU5au.equals("center")) {
                                                            f5 = f + (f4 / 2.0f);
                                                            r1 = wbeF1EFg07;
                                                            i7 = 1;
                                                            float f92 = 1.0f / (r1 == true ? 1.0f : 0.0f);
                                                            LjzdkTaiR4 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "writingMode");
                                                            if (LjzdkTaiR4 != null) {
                                                            }
                                                            Ads_i8 = Integer.MIN_VALUE;
                                                            dIQrVA = new DIQrVA(LjzdkTaiR9, f2, f5, 0, i7, f3, f4, 1, f92, Ads_i8);
                                                            wbeF1EFg08 = r1;
                                                        }
                                                        newPullParser.next();
                                                        eventType = newPullParser.getEventType();
                                                        arrayDeque3 = arrayDeque;
                                                        hashMap5 = hashMap;
                                                        str17 = str;
                                                        str18 = str2;
                                                        wbeF1EFg011 = wbeF1EFg0;
                                                        str19 = str3;
                                                        obj2 = null;
                                                        r172 = r172;
                                                    }
                                                    f5 = f;
                                                    r1 = wbeF1EFg07;
                                                    i7 = 0;
                                                    float f922 = 1.0f / (r1 == true ? 1.0f : 0.0f);
                                                    LjzdkTaiR4 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "writingMode");
                                                    if (LjzdkTaiR4 != null) {
                                                    }
                                                    Ads_i8 = Integer.MIN_VALUE;
                                                    dIQrVA = new DIQrVA(LjzdkTaiR9, f2, f5, 0, i7, f3, f4, 1, f922, Ads_i8);
                                                    wbeF1EFg08 = r1;
                                                }
                                            } else {
                                                str12 = LjzdkTaiR10;
                                            }
                                            str13 = str12;
                                            str14 = str2122;
                                            Pattern pattern22 = LyrUgTu;
                                            if (str13 == null) {
                                            }
                                            LjzdkTaiR2 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "extent");
                                            if (LjzdkTaiR2 == null) {
                                                LjzdkTaiR2 = vOwvWeb2.whjgU();
                                            }
                                            if (LjzdkTaiR2 == null) {
                                            }
                                            LjzdkTaiR3 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "displayAlign");
                                            if (LjzdkTaiR3 == null) {
                                                LjzdkTaiR3 = vOwvWeb.ezDzCv6();
                                            }
                                            if (LjzdkTaiR3 != null) {
                                            }
                                            f5 = f;
                                            r1 = wbeF1EFg07;
                                            i7 = 0;
                                            float f9222 = 1.0f / (r1 == true ? 1.0f : 0.0f);
                                            LjzdkTaiR4 = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "writingMode");
                                            if (LjzdkTaiR4 != null) {
                                            }
                                            Ads_i8 = Integer.MIN_VALUE;
                                            dIQrVA = new DIQrVA(LjzdkTaiR9, f2, f5, 0, i7, f3, f4, 1, f9222, Ads_i8);
                                            wbeF1EFg08 = r1;
                                        }
                                        if (dIQrVA != null) {
                                            hashMap4 = hashMap2;
                                            hashMap4.put(dIQrVA.f6rOkeW, dIQrVA);
                                        } else {
                                            hashMap4 = hashMap2;
                                        }
                                        str11 = str27;
                                        hashMap = hashMap6;
                                        str10 = str14;
                                        str7 = str15;
                                        wbeF1EFg06 = wbeF1EFg08;
                                    } else {
                                        wbeF1EFg06 = wbeF1EFg01422;
                                        HashMap hashMap7 = hashMap5;
                                        String str28 = str2122;
                                        str7 = str2222;
                                        str8 = str2322;
                                        str9 = str2522;
                                        if (EffectDef_GrA1D9F.v1apS(newPullParser, str7)) {
                                            while (true) {
                                                newPullParser.next();
                                                str10 = str28;
                                                if (!EffectDef_GrA1D9F.v1apS(newPullParser, str10) || (LjzdkTaiR = EffectDef_GrA1D9F.LjzdkTaiR(newPullParser, "id")) == null) {
                                                    hashMap = hashMap7;
                                                } else {
                                                    hashMap = hashMap7;
                                                    hashMap.put(LjzdkTaiR, newPullParser.nextText());
                                                }
                                                if (!EffectDef_GrA1D9F.rGxYDgGQl(newPullParser, str7)) {
                                                    str28 = str10;
                                                    hashMap7 = hashMap;
                                                }
                                            }
                                        } else {
                                            hashMap = hashMap7;
                                            str10 = str28;
                                        }
                                        str11 = str27;
                                    }
                                }
                                if (EffectDef_GrA1D9F.rGxYDgGQl(newPullParser, str11)) {
                                    wbeF1EFg05 = wbeF1EFg06;
                                    wbeF1EFg04 = wbeF1EFg03;
                                    arrayDeque = arrayDeque2;
                                } else {
                                    str2222 = str7;
                                    str2122 = str10;
                                    hashMap5 = hashMap;
                                    str2322 = str8;
                                    str2522 = str9;
                                    i11 = 0;
                                    wbeF1EFg01422 = wbeF1EFg06;
                                    str2422 = str11;
                                    str19 = str3;
                                }
                            }
                        } else {
                            wbeF1EFg04 = wbeF1EFg01422;
                            str3 = str19;
                            hashMap = hashMap5;
                            Object obj3 = "region";
                            String str29 = "\\s+";
                            try {
                                whjgU = whjgU(newPullParser, r47);
                                str4 = str;
                                i5 = 0;
                                j = -9223372036854775807L;
                                j2 = -9223372036854775807L;
                                j3 = -9223372036854775807L;
                                strArr = null;
                                str5 = null;
                            } catch (cE6K7n e) {
                                e = e;
                            }
                            for (attributeCount = newPullParser.getAttributeCount(); i5 < attributeCount; attributeCount = i6) {
                                try {
                                    String attributeName = newPullParser.getAttributeName(i5);
                                    String attributeValue6 = newPullParser.getAttributeValue(i5);
                                    switch (attributeName.hashCode()) {
                                        case -934795532:
                                            i6 = attributeCount;
                                            wbeF1EFg05 = wbeF1EFg04;
                                            wbeF1EFg04 = wbeF1EFg03;
                                            obj = obj3;
                                            str6 = str29;
                                            if (attributeName.equals(obj) && hashMap4.containsKey(attributeValue6)) {
                                                str4 = attributeValue6;
                                            }
                                            try {
                                                i5++;
                                                obj3 = obj;
                                                wbeF1EFg03 = wbeF1EFg04;
                                                str29 = str6;
                                                wbeF1EFg04 = wbeF1EFg05;
                                            } catch (cE6K7n e2) {
                                                e = e2;
                                                arrayDeque = arrayDeque2;
                                                EffectDef_ZbzY8.ABtCvv("Suppressing parser error", e);
                                                wbeF1EFg012 = wbeF1EFg04;
                                                tmr69jjw02 = tmr69jjw0;
                                                vfGLH9F3 = vfGLH9F2;
                                                r172 = wbeF1EFg05;
                                                i10 = 1;
                                                newPullParser.next();
                                                eventType = newPullParser.getEventType();
                                                arrayDeque3 = arrayDeque;
                                                hashMap5 = hashMap;
                                                str17 = str;
                                                str18 = str2;
                                                wbeF1EFg011 = wbeF1EFg0;
                                                str19 = str3;
                                                obj2 = null;
                                                r172 = r172;
                                            }
                                            break;
                                        case 99841:
                                            i6 = attributeCount;
                                            wbeF1EFg05 = wbeF1EFg04;
                                            wbeF1EFg04 = wbeF1EFg03;
                                            str6 = str29;
                                            if (attributeName.equals("dur")) {
                                                j3 = l844Z(attributeValue6, wbeF1EFg04);
                                            }
                                            obj = obj3;
                                            i5++;
                                            obj3 = obj;
                                            wbeF1EFg03 = wbeF1EFg04;
                                            str29 = str6;
                                            wbeF1EFg04 = wbeF1EFg05;
                                        case 100571:
                                            i6 = attributeCount;
                                            wbeF1EFg05 = wbeF1EFg04;
                                            wbeF1EFg04 = wbeF1EFg03;
                                            str6 = str29;
                                            if (attributeName.equals("end")) {
                                                j = l844Z(attributeValue6, wbeF1EFg04);
                                            }
                                            obj = obj3;
                                            i5++;
                                            obj3 = obj;
                                            wbeF1EFg03 = wbeF1EFg04;
                                            str29 = str6;
                                            wbeF1EFg04 = wbeF1EFg05;
                                        case 93616297:
                                            i6 = attributeCount;
                                            str6 = str29;
                                            if (attributeName.equals("begin")) {
                                                WbeF1EFg0 wbeF1EFg015 = wbeF1EFg03;
                                                try {
                                                    j2 = l844Z(attributeValue6, wbeF1EFg015);
                                                    wbeF1EFg05 = wbeF1EFg04;
                                                    wbeF1EFg04 = wbeF1EFg015;
                                                    obj = obj3;
                                                    i5++;
                                                    obj3 = obj;
                                                    wbeF1EFg03 = wbeF1EFg04;
                                                    str29 = str6;
                                                    wbeF1EFg04 = wbeF1EFg05;
                                                } catch (cE6K7n e3) {
                                                    e = e3;
                                                    wbeF1EFg05 = wbeF1EFg04;
                                                    wbeF1EFg04 = wbeF1EFg015;
                                                    arrayDeque = arrayDeque2;
                                                    EffectDef_ZbzY8.ABtCvv("Suppressing parser error", e);
                                                    wbeF1EFg012 = wbeF1EFg04;
                                                    tmr69jjw02 = tmr69jjw0;
                                                    vfGLH9F3 = vfGLH9F2;
                                                    r172 = wbeF1EFg05;
                                                    i10 = 1;
                                                    newPullParser.next();
                                                    eventType = newPullParser.getEventType();
                                                    arrayDeque3 = arrayDeque;
                                                    hashMap5 = hashMap;
                                                    str17 = str;
                                                    str18 = str2;
                                                    wbeF1EFg011 = wbeF1EFg0;
                                                    str19 = str3;
                                                    obj2 = null;
                                                    r172 = r172;
                                                }
                                            } else {
                                                wbeF1EFg05 = wbeF1EFg04;
                                                wbeF1EFg04 = wbeF1EFg03;
                                                obj = obj3;
                                                i5++;
                                                obj3 = obj;
                                                wbeF1EFg03 = wbeF1EFg04;
                                                str29 = str6;
                                                wbeF1EFg04 = wbeF1EFg05;
                                            }
                                        case 109780401:
                                            if (attributeName.equals("style")) {
                                                try {
                                                    String trim2 = attributeValue6.trim();
                                                    if (trim2.isEmpty()) {
                                                        Ads_z = false;
                                                        try {
                                                            split = new String[0];
                                                            i6 = attributeCount;
                                                            str6 = str29;
                                                        } catch (cE6K7n e4) {
                                                            e = e4;
                                                            wbeF1EFg05 = wbeF1EFg04;
                                                            wbeF1EFg04 = wbeF1EFg03;
                                                            arrayDeque = arrayDeque2;
                                                            EffectDef_ZbzY8.ABtCvv("Suppressing parser error", e);
                                                            wbeF1EFg012 = wbeF1EFg04;
                                                            tmr69jjw02 = tmr69jjw0;
                                                            vfGLH9F3 = vfGLH9F2;
                                                            r172 = wbeF1EFg05;
                                                            i10 = 1;
                                                            newPullParser.next();
                                                            eventType = newPullParser.getEventType();
                                                            arrayDeque3 = arrayDeque;
                                                            hashMap5 = hashMap;
                                                            str17 = str;
                                                            str18 = str2;
                                                            wbeF1EFg011 = wbeF1EFg0;
                                                            str19 = str3;
                                                            obj2 = null;
                                                            r172 = r172;
                                                        }
                                                    } else {
                                                        Ads_z = false;
                                                        String str30 = to0.f6rOkeW;
                                                        i6 = attributeCount;
                                                        str6 = str29;
                                                        split = trim2.split(str6, -1);
                                                    }
                                                    wbeF1EFg05 = wbeF1EFg04;
                                                    if (split.length > 0) {
                                                        strArr = split;
                                                    }
                                                } catch (cE6K7n e5) {
                                                    e = e5;
                                                    Ads_z = false;
                                                }
                                            } else {
                                                i6 = attributeCount;
                                                str6 = str29;
                                                Ads_z = false;
                                                wbeF1EFg05 = wbeF1EFg04;
                                            }
                                            wbeF1EFg04 = wbeF1EFg03;
                                            obj = obj3;
                                            i5++;
                                            obj3 = obj;
                                            wbeF1EFg03 = wbeF1EFg04;
                                            str29 = str6;
                                            wbeF1EFg04 = wbeF1EFg05;
                                        case 1292595405:
                                            if (attributeName.equals("backgroundImage")) {
                                                try {
                                                    if (attributeValue6.startsWith("#")) {
                                                        i6 = attributeCount;
                                                        wbeF1EFg05 = wbeF1EFg04;
                                                        str5 = attributeValue6.substring(1);
                                                        wbeF1EFg04 = wbeF1EFg03;
                                                        obj = obj3;
                                                        str6 = str29;
                                                        i5++;
                                                        obj3 = obj;
                                                        wbeF1EFg03 = wbeF1EFg04;
                                                        str29 = str6;
                                                        wbeF1EFg04 = wbeF1EFg05;
                                                    }
                                                } catch (cE6K7n PoseTrack_e6) {
                                                    e = PoseTrack_e6;
                                                    wbeF1EFg05 = wbeF1EFg04;
                                                    wbeF1EFg04 = wbeF1EFg03;
                                                    arrayDeque = arrayDeque2;
                                                    EffectDef_ZbzY8.ABtCvv("Suppressing parser error", e);
                                                    wbeF1EFg012 = wbeF1EFg04;
                                                    tmr69jjw02 = tmr69jjw0;
                                                    vfGLH9F3 = vfGLH9F2;
                                                    r172 = wbeF1EFg05;
                                                    i10 = 1;
                                                    newPullParser.next();
                                                    eventType = newPullParser.getEventType();
                                                    arrayDeque3 = arrayDeque;
                                                    hashMap5 = hashMap;
                                                    str17 = str;
                                                    str18 = str2;
                                                    wbeF1EFg011 = wbeF1EFg0;
                                                    str19 = str3;
                                                    obj2 = null;
                                                    r172 = r172;
                                                }
                                            }
                                        default:
                                            i6 = attributeCount;
                                            wbeF1EFg05 = wbeF1EFg04;
                                            wbeF1EFg04 = wbeF1EFg03;
                                            obj = obj3;
                                            str6 = str29;
                                            i5++;
                                            obj3 = obj;
                                            wbeF1EFg03 = wbeF1EFg04;
                                            str29 = str6;
                                            wbeF1EFg04 = wbeF1EFg05;
                                    }
                                } catch (cE6K7n e7) {
                                    e = e7;
                                    wbeF1EFg05 = wbeF1EFg04;
                                    wbeF1EFg04 = wbeF1EFg03;
                                }
                                newPullParser.next();
                                eventType = newPullParser.getEventType();
                                arrayDeque3 = arrayDeque;
                                hashMap5 = hashMap;
                                str17 = str;
                                str18 = str2;
                                wbeF1EFg011 = wbeF1EFg0;
                                str19 = str3;
                                obj2 = null;
                                r172 = r172;
                            }
                            wbeF1EFg05 = wbeF1EFg04;
                            wbeF1EFg04 = wbeF1EFg03;
                            if (of5b0ly3q3 != null) {
                                of5b0ly3q = of5b0ly3q3;
                                long j6 = of5b0ly3q.ul9uLJUM;
                                if (j6 != -9223372036854775807L) {
                                    j2 = j2 != -9223372036854775807L ? j2 + j6 : j6;
                                    if (j != -9223372036854775807L) {
                                        j += j6;
                                    } else {
                                        of5b0ly3q2 = of5b0ly3q;
                                        j = -9223372036854775807L;
                                    }
                                }
                                of5b0ly3q2 = of5b0ly3q;
                            } else {
                                of5b0ly3q = of5b0ly3q3;
                                of5b0ly3q2 = null;
                            }
                            if (j == -9223372036854775807L) {
                                if (j3 != -9223372036854775807L) {
                                    j5 = j2 + j3;
                                } else {
                                    if (of5b0ly3q2 != null) {
                                        j5 = of5b0ly3q2.l844Z;
                                        if (j5 != -9223372036854775807L) {
                                        }
                                    }
                                    j4 = -9223372036854775807L;
                                }
                                j4 = j5;
                            } else {
                                j4 = j;
                            }
                            of5B0ly3q whjgU3 = of5B0ly3q.whjgU(newPullParser.getName(), j2, j4, whjgU, strArr, str4, str5, of5b0ly3q2);
                            arrayDeque = arrayDeque2;
                            arrayDeque.push(whjgU3);
                            if (of5b0ly3q != null) {
                                if (of5b0ly3q.yzolvGg == null) {
                                    of5b0ly3q.yzolvGg = new ArrayList();
                                }
                                of5b0ly3q.yzolvGg.add(whjgU3);
                            }
                        }
                        wbeF1EFg012 = wbeF1EFg04;
                        tmr69jjw02 = tmr69jjw0;
                        vfGLH9F3 = vfGLH9F2;
                        i10 = i4;
                        r172 = wbeF1EFg05;
                        newPullParser.next();
                        eventType = newPullParser.getEventType();
                        arrayDeque3 = arrayDeque;
                        hashMap5 = hashMap;
                        str17 = str;
                        str18 = str2;
                        wbeF1EFg011 = wbeF1EFg0;
                        str19 = str3;
                        obj2 = null;
                        r172 = r172;
                    } else {
                        str2 = str18;
                        str3 = str19;
                        hashMap = hashMap5;
                        arrayDeque = arrayDeque3;
                        wbeF1EFg0 = wbeF1EFg011;
                        vfGLH9F = vfGLH9F3;
                        i3 = i10;
                        if (eventType == 4) {
                            if (of5b0ly3q3 == null) {
                                throw null;
                            }
                            of5B0ly3q f6rOkeW = of5B0ly3q.f6rOkeW(newPullParser.getText());
                            if (of5b0ly3q3.yzolvGg == null) {
                                of5b0ly3q3.yzolvGg = new ArrayList();
                            }
                            of5b0ly3q3.yzolvGg.add(f6rOkeW);
                        } else if (eventType == 3) {
                            if (newPullParser.getName().equals("tt")) {
                                of5B0ly3q of5b0ly3q4 = (of5B0ly3q) arrayDeque.peek();
                                if (of5b0ly3q4 == null) {
                                    throw null;
                                }
                                vfGLH9F3 = new Graphics_VfGLH9F(of5b0ly3q4, hashMap3, hashMap4, hashMap);
                            } else {
                                vfGLH9F3 = vfGLH9F;
                            }
                            arrayDeque.pop();
                        }
                        vfGLH9F3 = vfGLH9F;
                    }
                } else {
                    str = str17;
                    str2 = str18;
                    str3 = str19;
                    hashMap = hashMap5;
                    arrayDeque = arrayDeque3;
                    wbeF1EFg0 = wbeF1EFg011;
                    vfGLH9F = vfGLH9F3;
                    i3 = i10;
                    if (eventType == 2) {
                        i10 = i3 + 1;
                    } else {
                        if (eventType == 3) {
                            i10 = i3 - 1;
                        }
                        vfGLH9F3 = vfGLH9F;
                    }
                    vfGLH9F3 = vfGLH9F;
                    newPullParser.next();
                    eventType = newPullParser.getEventType();
                    arrayDeque3 = arrayDeque;
                    hashMap5 = hashMap;
                    str17 = str;
                    str18 = str2;
                    wbeF1EFg011 = wbeF1EFg0;
                    str19 = str3;
                    obj2 = null;
                    r172 = r172;
                }
                i10 = i3;
                newPullParser.next();
                eventType = newPullParser.getEventType();
                arrayDeque3 = arrayDeque;
                hashMap5 = hashMap;
                str17 = str;
                str18 = str2;
                wbeF1EFg011 = wbeF1EFg0;
                str19 = str3;
                obj2 = null;
                r172 = r172;
            }
            Graphics_VfGLH9F vfGLH9F4 = vfGLH9F3;
            if (vfGLH9F4 != null) {
                return vfGLH9F4;
            }
            throw null;
        } catch (IOException e8) {
            throw new IllegalStateException("Unexpected error when reading input.", e8);
        } catch (XmlPullParserException e9) {
            throw new IllegalStateException("Unable to decode source", e9);
        }
    }
}
