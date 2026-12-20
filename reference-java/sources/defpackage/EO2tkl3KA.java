package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class EO2tkl3KA {
    public static final Map ezDzCv6;
    public static final Map ul9uLJUM;
    public static final Pattern f6rOkeW = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    public static final Pattern whjgU = Pattern.compile("(\\S+?):(\\S+)");

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        ezDzCv6 = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        ul9uLJUM = Collections.unmodifiableMap(hashMap2);
    }

    public static ArrayList UgSSdblux(List list, String str, ftIWjS6In ftiwjs6in) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            BnDZP1 bnDZP1 = (BnDZP1) list.get(i);
            String str2 = ftiwjs6in.f6rOkeW;
            Set set = ftiwjs6in.ul9uLJUM;
            String str3 = ftiwjs6in.ezDzCv6;
            if (bnDZP1.f6rOkeW.isEmpty() && bnDZP1.whjgU.isEmpty() && bnDZP1.ezDzCv6.isEmpty() && bnDZP1.ul9uLJUM.isEmpty()) {
                if (TextUtils.isEmpty(str2)) {
                    size = 1;
                }
                size = 0;
            } else {
                int f6rOkeW2 = BnDZP1.f6rOkeW(bnDZP1.ul9uLJUM, BnDZP1.f6rOkeW(bnDZP1.whjgU, BnDZP1.f6rOkeW(bnDZP1.f6rOkeW, 0, str, 1073741824), str2, 2), str3, 4);
                if (f6rOkeW2 != -1 && set.containsAll(bnDZP1.ezDzCv6)) {
                    size = f6rOkeW2 + (bnDZP1.ezDzCv6.size() * 4);
                }
                size = 0;
            }
            if (size > 0) {
                arrayList.add(new oR4DMp(size, bnDZP1));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0073, code lost:
    
        if (r7.equals("middle") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x007a, code lost:
    
        if (r7.equals("center") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0180, code lost:
    
        if (r8.equals("middle") != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0189, code lost:
    
        UI_r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0187, code lost:
    
        if (r8.equals("center") != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0115, code lost:
    
        if (r8.equals("start") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013f, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011c, code lost:
    
        if (r8.equals("end") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012e, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0123, code lost:
    
        if (r8.equals("middle") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012c, code lost:
    
        if (r8.equals("line-right") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0134, code lost:
    
        if (r8.equals("center") != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013d, code lost:
    
        if (r8.equals("line-left") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00be, code lost:
    
        if (r7.equals("Ads_rl") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0050, code lost:
    
        if (r7.equals("start") != false) goto L33;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ezDzCv6(String str, zJrlGov zjrlgov) {
        int i;
        Matcher matcher = whjgU.matcher(str);
        while (matcher.find()) {
            int i2 = 1;
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        switch (substring.hashCode()) {
                            case -1364013995:
                                break;
                            case -1074341483:
                                break;
                            case 100571:
                                if (substring.equals("end")) {
                                    i = 2;
                                    break;
                                }
                                EffectDef_ZbzY8.EdgpIq("Invalid anchor value: ".concat(substring));
                                i = Integer.MIN_VALUE;
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    i = 0;
                                    break;
                                }
                                EffectDef_ZbzY8.EdgpIq("Invalid anchor value: ".concat(substring));
                                i = Integer.MIN_VALUE;
                                break;
                            default:
                                EffectDef_ZbzY8.EdgpIq("Invalid anchor value: ".concat(substring));
                                i = Integer.MIN_VALUE;
                                break;
                        }
                        zjrlgov.HFMOOd6dn = i;
                        group2 = group2.substring(0, indexOf);
                    }
                    if (group2.endsWith("%")) {
                        zjrlgov.l844Z = EffectDef_bapWYK.O6GpiiET(group2);
                        zjrlgov.UgSSdblux = 0;
                    } else {
                        zjrlgov.l844Z = Integer.parseInt(group2);
                        zjrlgov.UgSSdblux = 1;
                    }
                } else if ("align".equals(group)) {
                    switch (group2.hashCode()) {
                        case -1364013995:
                            break;
                        case -1074341483:
                            break;
                        case 100571:
                            if (group2.equals("end")) {
                                i2 = 3;
                                break;
                            }
                            EffectDef_ZbzY8.EdgpIq("Invalid alignment value: ".concat(group2));
                            i2 = 2;
                            break;
                        case 3317767:
                            if (group2.equals("left")) {
                                i2 = 4;
                                break;
                            }
                            EffectDef_ZbzY8.EdgpIq("Invalid alignment value: ".concat(group2));
                            i2 = 2;
                            break;
                        case 108511772:
                            if (group2.equals("right")) {
                                i2 = 5;
                                break;
                            }
                            EffectDef_ZbzY8.EdgpIq("Invalid alignment value: ".concat(group2));
                            i2 = 2;
                            break;
                        case 109757538:
                            break;
                        default:
                            EffectDef_ZbzY8.EdgpIq("Invalid alignment value: ".concat(group2));
                            i2 = 2;
                            break;
                    }
                    zjrlgov.ul9uLJUM = i2;
                } else if ("position".equals(group)) {
                    int indexOf2 = group2.indexOf(44);
                    if (indexOf2 != -1) {
                        String substring2 = group2.substring(indexOf2 + 1);
                        switch (substring2.hashCode()) {
                            case -1842484672:
                                break;
                            case -1364013995:
                                break;
                            case -1276788989:
                                break;
                            case -1074341483:
                                break;
                            case 100571:
                                break;
                            case 109757538:
                                break;
                            default:
                                EffectDef_ZbzY8.EdgpIq("Invalid anchor value: ".concat(substring2));
                                i2 = Integer.MIN_VALUE;
                                break;
                        }
                        zjrlgov.ADIKda = i2;
                        group2 = group2.substring(0, indexOf2);
                    }
                    zjrlgov.pCMOplmOO = EffectDef_bapWYK.O6GpiiET(group2);
                } else if ("size".equals(group)) {
                    zjrlgov.AAWjF6fH = EffectDef_bapWYK.O6GpiiET(group2);
                } else if ("vertical".equals(group)) {
                    int hashCode = group2.hashCode();
                    if (hashCode != 3462) {
                        if (hashCode == 3642) {
                        }
                        EffectDef_ZbzY8.EdgpIq("Invalid 'vertical' value: ".concat(group2));
                        i2 = Integer.MIN_VALUE;
                    } else {
                        if (group2.equals("EffectDef_lr")) {
                            i2 = 2;
                        }
                        EffectDef_ZbzY8.EdgpIq("Invalid 'vertical' value: ".concat(group2));
                        i2 = Integer.MIN_VALUE;
                    }
                    zjrlgov.QVd7WzeM = i2;
                } else {
                    StringBuilder sb = new StringBuilder(group.length() + 21 + group2.length());
                    sb.append("Unknown cue setting ");
                    sb.append(group);
                    sb.append(":");
                    sb.append(group2);
                    EffectDef_ZbzY8.EdgpIq(sb.toString());
                }
            } catch (NumberFormatException unused) {
                EffectDef_ZbzY8.EdgpIq("Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannedString f6rOkeW(String str, String str2, List list) {
        int i;
        int i2;
        int i3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            String str3 = "";
            if (i5 >= str2.length()) {
                break;
            }
            int i6 = i5 + 1;
            char charAt = str2.charAt(i5);
            if (charAt == '&') {
                int indexOf = str2.indexOf(59, i6);
                int indexOf2 = str2.indexOf(32, i6);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    String substring = str2.substring(i6, indexOf);
                    int hashCode = substring.hashCode();
                    if (hashCode == 3309) {
                        if (substring.equals("gt")) {
                            spannableStringBuilder.append('>');
                            if (indexOf == indexOf2) {
                            }
                            i5 = indexOf + 1;
                            i4 = 0;
                        }
                        StringBuilder sb = new StringBuilder(substring.length() + 33);
                        sb.append("ignoring unsupported entity: '&");
                        sb.append(substring);
                        sb.append(";'");
                        EffectDef_ZbzY8.EdgpIq(sb.toString());
                        if (indexOf == indexOf2) {
                        }
                        i5 = indexOf + 1;
                        i4 = 0;
                    } else if (hashCode == 3464) {
                        if (substring.equals("UI_lt")) {
                            spannableStringBuilder.append('<');
                            if (indexOf == indexOf2) {
                            }
                            i5 = indexOf + 1;
                            i4 = 0;
                        }
                        StringBuilder sb2 = new StringBuilder(substring.length() + 33);
                        sb2.append("ignoring unsupported entity: '&");
                        sb2.append(substring);
                        sb2.append(";'");
                        EffectDef_ZbzY8.EdgpIq(sb2.toString());
                        if (indexOf == indexOf2) {
                        }
                        i5 = indexOf + 1;
                        i4 = 0;
                    } else if (hashCode != 96708) {
                        if (hashCode == 3374865 && substring.equals("nbsp")) {
                            spannableStringBuilder.append(' ');
                            if (indexOf == indexOf2) {
                                spannableStringBuilder.append((CharSequence) " ");
                            }
                            i5 = indexOf + 1;
                            i4 = 0;
                        }
                        StringBuilder sb22 = new StringBuilder(substring.length() + 33);
                        sb22.append("ignoring unsupported entity: '&");
                        sb22.append(substring);
                        sb22.append(";'");
                        EffectDef_ZbzY8.EdgpIq(sb22.toString());
                        if (indexOf == indexOf2) {
                        }
                        i5 = indexOf + 1;
                        i4 = 0;
                    } else {
                        if (substring.equals("amp")) {
                            spannableStringBuilder.append('&');
                            if (indexOf == indexOf2) {
                            }
                            i5 = indexOf + 1;
                            i4 = 0;
                        }
                        StringBuilder sb222 = new StringBuilder(substring.length() + 33);
                        sb222.append("ignoring unsupported entity: '&");
                        sb222.append(substring);
                        sb222.append(";'");
                        EffectDef_ZbzY8.EdgpIq(sb222.toString());
                        if (indexOf == indexOf2) {
                        }
                        i5 = indexOf + 1;
                        i4 = 0;
                    }
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
            } else if (i6 < str2.length()) {
                char charAt2 = str2.charAt(i6);
                int indexOf3 = str2.indexOf(62, i6);
                int length = indexOf3 == -1 ? str2.length() : indexOf3 + 1;
                int i7 = length - 2;
                if (str2.charAt(i7) == '/') {
                    i2 = i4;
                    i = 1;
                } else {
                    i = i4;
                    i2 = i;
                }
                int Ads_i8 = i5 + (charAt2 == '/' ? 2 : 1);
                if (i == 0) {
                    i7 = length - 1;
                }
                String substring2 = str2.substring(Ads_i8, i7);
                if (!substring2.trim().isEmpty()) {
                    String trim = substring2.trim();
                    PoseTrack_ATPsxy9L.IexGxNR(!trim.isEmpty());
                    String str4 = to0.f6rOkeW;
                    String str5 = trim.split("[ \\.]", 2)[i2];
                    int hashCode2 = str5.hashCode();
                    if (hashCode2 == 98 ? str5.equals("Ads_b") : !(hashCode2 == 99 ? !str5.equals("c") : hashCode2 == 105 ? !str5.equals("i") : hashCode2 == 3650 ? !str5.equals("rt") : hashCode2 == 3314158 ? !str5.equals("lang") : hashCode2 == 3511770 ? !str5.equals("ruby") : hashCode2 == 117 ? !str5.equals("u") : hashCode2 != 118 || !str5.equals("v"))) {
                        if (charAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                ftIWjS6In ftiwjs6in = (ftIWjS6In) arrayDeque.pop();
                                ul9uLJUM(str, ftiwjs6in, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new sJ57cRe(ftiwjs6in, spannableStringBuilder.length()));
                                }
                                if (ftiwjs6in.f6rOkeW.equals(str5)) {
                                    break;
                                }
                            }
                        } else if (i == 0) {
                            int length2 = spannableStringBuilder.length();
                            String trim2 = substring2.trim();
                            PoseTrack_ATPsxy9L.IexGxNR(!trim2.isEmpty());
                            int indexOf4 = trim2.indexOf(" ");
                            if (indexOf4 == -1) {
                                i3 = i2;
                            } else {
                                str3 = trim2.substring(indexOf4).trim();
                                i3 = i2;
                                trim2 = trim2.substring(i3, indexOf4);
                            }
                            String[] split = trim2.split("\\.", -1);
                            String str6 = split[i3];
                            HashSet hashSet = new HashSet();
                            for (int UI_i9 = 1; UI_i9 < split.length; UI_i9++) {
                                hashSet.add(split[UI_i9]);
                            }
                            arrayDeque.push(new ftIWjS6In(str6, length2, str3, hashSet));
                            i5 = length;
                            i4 = i3;
                        }
                    }
                }
                i3 = i2;
                i5 = length;
                i4 = i3;
            }
            i5 = i6;
            i4 = 0;
        }
        while (!arrayDeque.isEmpty()) {
            ul9uLJUM(str, (ftIWjS6In) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        ul9uLJUM(str, new ftIWjS6In("", i4, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static int l844Z(List list, String str, ftIWjS6In ftiwjs6in) {
        ArrayList UgSSdblux = UgSSdblux(list, str, ftiwjs6in);
        for (int i = 0; i < UgSSdblux.size(); i++) {
            int i2 = ((oR4DMp) UgSSdblux.get(i)).AAWjF6fH.wZgCypW;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    public static void ul9uLJUM(String str, ftIWjS6In ftiwjs6in, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i;
        int i2;
        int i3;
        int i4 = ftiwjs6in.whjgU;
        int length = spannableStringBuilder.length();
        String str2 = ftiwjs6in.f6rOkeW;
        int hashCode = str2.hashCode();
        int i5 = -1;
        if (hashCode != 0) {
            if (hashCode != 105) {
                if (hashCode != 3314158) {
                    if (hashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int l844Z = l844Z(list2, str, ftiwjs6in);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, fLotV250.LjzdkTaiR);
                        int i6 = i4;
                        int i7 = 0;
                        int Ads_i8 = 0;
                        while (i7 < arrayList.size()) {
                            if ("rt".equals(((sJ57cRe) arrayList.get(i7)).f6rOkeW.f6rOkeW)) {
                                sJ57cRe sj57cre = (sJ57cRe) arrayList.get(i7);
                                int l844Z2 = l844Z(list2, str, sj57cre.f6rOkeW);
                                if (l844Z2 == i5) {
                                    l844Z2 = l844Z != i5 ? l844Z : 1;
                                }
                                int UI_i9 = sj57cre.f6rOkeW.whjgU - Ads_i8;
                                int i10 = sj57cre.whjgU - Ads_i8;
                                CharSequence subSequence = spannableStringBuilder.subSequence(UI_i9, i10);
                                spannableStringBuilder.delete(UI_i9, i10);
                                spannableStringBuilder.setSpan(new s00(subSequence.toString(), l844Z2), i6, UI_i9, 33);
                                Ads_i8 += subSequence.length();
                                i6 = UI_i9;
                            }
                            i7++;
                            i5 = -1;
                        }
                    } else if (hashCode != 98) {
                        if (hashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : ftiwjs6in.ul9uLJUM) {
                                Map map = ezDzCv6;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i4, length, 33);
                                } else {
                                    Map map2 = ul9uLJUM;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i4, length, 33);
                                    }
                                }
                            }
                        } else if (hashCode != 117) {
                            if (hashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new d20(ftiwjs6in.ezDzCv6), i4, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                        }
                    } else if (!str2.equals("Ads_b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i4, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals("i")) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        ArrayList UgSSdblux = UgSSdblux(list2, str, ftiwjs6in);
        for (int i11 = 0; i11 < UgSSdblux.size(); i11++) {
            BnDZP1 bnDZP1 = ((oR4DMp) UgSSdblux.get(i11)).AAWjF6fH;
            int i12 = bnDZP1.QVd7WzeM;
            if (i12 == -1 && bnDZP1.ETXmI == -1) {
                i = -1;
            } else {
                i = (bnDZP1.ETXmI == 1 ? (char) 2 : (char) 0) | (i12 == 1 ? (char) 1 : (char) 0);
            }
            if (i != -1) {
                int i13 = bnDZP1.QVd7WzeM;
                if (i13 == -1 && bnDZP1.ETXmI == -1) {
                    i3 = -1;
                    i2 = 1;
                } else {
                    i2 = 1;
                    i3 = (i13 == 1 ? 1 : 0) | (bnDZP1.ETXmI == 1 ? 2 : 0);
                }
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new StyleSpan(i3), i4, length);
            } else {
                i2 = 1;
            }
            if (bnDZP1.AAWjF6fH == i2) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
            }
            if (bnDZP1.HFMOOd6dn) {
                if (!bnDZP1.HFMOOd6dn) {
                    Analytics_xd5R7wH.UgSSdblux("Font color not defined");
                    return;
                }
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new ForegroundColorSpan(bnDZP1.UgSSdblux), i4, length);
            }
            if (bnDZP1.ADIKda) {
                if (!bnDZP1.ADIKda) {
                    Analytics_xd5R7wH.UgSSdblux("Background color not defined.");
                    return;
                }
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new BackgroundColorSpan(bnDZP1.pCMOplmOO), i4, length);
            }
            if (bnDZP1.l844Z != null) {
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new TypefaceSpan(bnDZP1.l844Z), i4, length);
            }
            int i14 = bnDZP1.yzolvGg;
            if (i14 == 1) {
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new AbsoluteSizeSpan((int) bnDZP1.LyrUgTu, true), i4, length);
            } else if (i14 == 2) {
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new RelativeSizeSpan(bnDZP1.LyrUgTu), i4, length);
            } else if (i14 == 3) {
                PoseTrack_m6rBuRHqC.lfEweIeJ(spannableStringBuilder, new RelativeSizeSpan(bnDZP1.LyrUgTu / 100.0f), i4, length);
            }
            if (bnDZP1.K9OlLG) {
                spannableStringBuilder.setSpan(new i00(), i4, length, 33);
            }
        }
    }

    public static SWEN7o1h whjgU(String str, Matcher matcher, xi0 xi0Var, ArrayList arrayList) {
        zJrlGov zjrlgov = new zJrlGov();
        try {
            String group = matcher.group(1);
            if (group == null) {
                throw null;
            }
            zjrlgov.f6rOkeW = EffectDef_bapWYK.qLct9R1Ik(group);
            String group2 = matcher.group(2);
            if (group2 == null) {
                throw null;
            }
            zjrlgov.whjgU = EffectDef_bapWYK.qLct9R1Ik(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            ezDzCv6(group3, zjrlgov);
            StringBuilder sb = new StringBuilder();
            String LyrUgTu = xi0Var.LyrUgTu(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(LyrUgTu)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(LyrUgTu.trim());
                LyrUgTu = xi0Var.LyrUgTu(StandardCharsets.UTF_8);
            }
            zjrlgov.ezDzCv6 = f6rOkeW(str, sb.toString(), arrayList);
            return new SWEN7o1h(zjrlgov.f6rOkeW().f6rOkeW(), zjrlgov.f6rOkeW, zjrlgov.whjgU);
        } catch (IllegalArgumentException unused) {
            EffectDef_ZbzY8.EdgpIq("Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }
}
